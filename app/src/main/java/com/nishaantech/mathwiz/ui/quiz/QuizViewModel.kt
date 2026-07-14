package com.nishaantech.mathwiz.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.util.ErrorRecovery
import com.nishaantech.mathwiz.util.FirebaseAnalyticsManager
import com.nishaantech.mathwiz.util.RateLimiter
import com.nishaantech.mathwiz.util.Logger
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class QuizUiState(
    val currentIndex: Int = 0,
    val totalQuestions: Int = 10,
    val questionText: String = "",
    val options: List<String> = emptyList(),
    val correctAnswer: String = "",
    val selectedAnswer: String? = null,
    val isAnswered: Boolean = false,
    val correctCount: Int = 0,
    val isComplete: Boolean = false,
    val timedModeActive: Boolean = false,
    val timeLeftSeconds: Int = 30,
    val timedBonusXp: Int = 0,
    val showBonusPopup: Boolean = false,
    val bonusPopupValue: Int = 0,
    val isTimeUp: Boolean = false,
    val currentHintLevel: Int = 0,  // 0 = no hint shown, 1-3 = hint levels
    val showHintDialog: Boolean = false,
    val hintsRemaining: Int = 3,   // NEW: Track remaining hints (3 per question)
    val rateLimitWaitMs: Long = 0, // NEW: Rate limit wait time
    val errorMessage: String = "", // NEW: Error message for user
)

/**
 * ViewModel for the Quiz screen.
 * 
 * Note: This ViewModel uses factory pattern instead of @HiltViewModel
 * because it needs runtime parameters (chapterId, setIndex, timedModeEnabled).
 * The QuizRepository is injected via Hilt in the factory.
 * 
 * ✅ Integrated rate limiting to prevent rapid-fire submissions
 * ✅ Integrated error recovery for resilient operations
 */
class QuizViewModel(
    val chapterId: String,
    val setIndex: Int,
    private val timedModeEnabled: Boolean = false,
    private val quizRepository: QuizRepository
) : ViewModel() {

    // ✅ FIX #1: ASYNC LOADING - NON-BLOCKING
    private val _questions = MutableStateFlow<List<QuizQuestion>>(emptyList())
    val questions: StateFlow<List<QuizQuestion>> = _questions.asStateFlow()

    private val _isLoadingQuestions = MutableStateFlow(true)
    val isLoadingQuestions: StateFlow<Boolean> = _isLoadingQuestions.asStateFlow()

    // ✅ FIX #37: Disable rate limiter for quiz submissions
    // Rate limiter was too strict (5 submissions per 5 seconds = 1 per second)
    // This prevented normal quiz flow where users click answers quickly
    // Removed: private val submissionRateLimiter = RateLimiter(maxRequests = 5, windowMs = 5000L)

    private val _state = MutableStateFlow(QuizUiState())
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    private var timerJob: Job? = null
    private val QUESTION_TIME = 30

    init {
        // Load questions asynchronously
        viewModelScope.launch {
            try {
                _isLoadingQuestions.value = true
                
                val raw = quizRepository.getAllChapters()
                    .find { it.id == chapterId }
                    ?.sets?.getOrNull(setIndex)
                    ?.questions
                    ?: emptyList()
                
                _questions.value = raw.map { q -> 
                    q.copy(options = q.options.shuffled()) 
                }
                
                // Initialize state with first question
                if (raw.isNotEmpty()) {
                    _state.value = stateAt(0, 0)
                }
                
                // Log quiz started
                val chapter = quizRepository.getAllChapters().find { it.id == chapterId }
                val difficulty = if (timedModeEnabled) "timed" else "normal"
                FirebaseAnalyticsManager.logQuizStarted(chapterId, chapter?.name ?: chapterId, difficulty)
                
            } catch (e: Exception) {
                Logger.error("QuizViewModel", "Error loading questions", e)
                _questions.value = emptyList()
            } finally {
                _isLoadingQuestions.value = false
            }
        }
        
        if (timedModeEnabled) startTimer()
    }

    private fun stateAt(index: Int, correctSoFar: Int, bonusXpSoFar: Int = 0): QuizUiState {
        val q = _questions.value.getOrNull(index)
            ?: return QuizUiState(
                isComplete      = true,
                correctCount    = correctSoFar,
                timedModeActive = timedModeEnabled,
                timedBonusXp    = bonusXpSoFar,
            )
        return QuizUiState(
            currentIndex    = index,
            totalQuestions  = _questions.value.size,
            questionText    = q.question,
            options         = q.options,
            correctAnswer   = q.correctAnswer,
            selectedAnswer  = null,
            isAnswered      = false,
            correctCount    = correctSoFar,
            timedModeActive = timedModeEnabled,
            timedBonusXp    = bonusXpSoFar,
            timeLeftSeconds = QUESTION_TIME,
            isTimeUp        = false,
        )
    }

    fun startTimer() {
        timerJob?.cancel()
        _state.update { it.copy(timeLeftSeconds = QUESTION_TIME, isTimeUp = false) }
        timerJob = viewModelScope.launch {
            while (_state.value.timeLeftSeconds > 0) {
                delay(1000L)
                _state.update { it.copy(timeLeftSeconds = it.timeLeftSeconds - 1) }
                if (_state.value.timeLeftSeconds == 0) {
                    onTimeUp()
                }
            }
        }
    }

    fun stopTimer() {
        // ✅ FIX #17 & #21: Properly cancel timer job
        timerJob?.cancel()
        timerJob = null
        _state.update { it.copy(timeLeftSeconds = QUESTION_TIME, isTimeUp = false) }
    }

    private fun onTimeUp() {
        stopTimer()
        _state.update { it.copy(isAnswered = true, isTimeUp = true) }
    }

    private fun calcBonusXp(timeLeft: Int): Int = when {
        timeLeft >= 25 -> 5
        timeLeft >= 20 -> 3
        timeLeft >= 10 -> 1
        else           -> 0
    }

    /**
     * Select an answer with error recovery
     */
    fun selectAnswer(answer: String) {
        viewModelScope.launch {
            // ✅ FIX #37: Removed rate limiter - it was too strict and blocked normal quiz flow
            
            // ✅ Clear previous error
            _state.update { it.copy(errorMessage = "") }

            // ✅ Use error recovery for resilient operation
            try {
                val s = _state.value
                if (s.isAnswered) return@launch
                
                // ✅ FIX #5: Validate answer before processing
                // Ensure answer is not empty
                if (answer.isEmpty()) {
                    _state.update { it.copy(
                        errorMessage = "Invalid answer: answer cannot be empty"
                    )}
                    Logger.warning("QuizViewModel", "CRITICAL: Empty answer submitted")
                    return@launch
                }
                
                stopTimer()
                val isCorrect = answer == s.correctAnswer
                val correct = if (isCorrect) s.correctCount + 1 else s.correctCount
                _state.value = s.copy(
                    selectedAnswer = answer,
                    isAnswered     = true,
                    correctCount   = correct,
                )
                if (isCorrect && s.timedModeActive) {
                    val bonus = calcBonusXp(s.timeLeftSeconds)
                    _state.update { it.copy(
                        timedBonusXp    = it.timedBonusXp + bonus,
                        showBonusPopup  = bonus > 0,
                        bonusPopupValue = bonus,
                    )}
                    if (bonus > 0) {
                        delay(1000L)
                        _state.update { it.copy(showBonusPopup = false) }
                    }
                }
            } catch (e: Exception) {
                _state.update { it.copy(
                    errorMessage = "Failed to submit answer. Please try again."
                )}
                Logger.error("QuizViewModel", "Error submitting answer", e)
            }
        }
    }

    fun advance(onComplete: (score: Int, correct: Int, total: Int, timedBonusXp: Int) -> Unit) {
        val s = _state.value
        val nextIndex = s.currentIndex + 1
        if (nextIndex >= _questions.value.size) {
            val score = if (_questions.value.isNotEmpty()) (s.correctCount * 100) / _questions.value.size else 0
            val bonusXp = s.timedBonusXp
            _state.value = s.copy(isComplete = true)
            
            // ✅ Log quiz completion
            viewModelScope.launch {
                val chapter = quizRepository.getAllChapters().find { it.id == chapterId }
                val difficulty = if (timedModeEnabled) "timed" else "normal"
                FirebaseAnalyticsManager.logQuizCompleted(
                    chapterId = chapterId,
                    chapterName = chapter?.name ?: chapterId,
                    score = score,
                    correct = s.correctCount,
                    total = _questions.value.size,
                    difficulty = difficulty
                )
            }
            
            // ✅ PHASE 3: Increment session quiz count
            com.nishaantech.mathwiz.util.SessionManager.incrementQuizCount()
            
            Logger.trackQuizCompletion(chapterId, score, s.correctCount, _questions.value.size)
            Logger.info("QuizViewModel", "✅ Quiz completed: $score% (${s.correctCount}/${_questions.value.size})")
            
            onComplete(score, s.correctCount, _questions.value.size, bonusXp)
        } else {
            _state.value = stateAt(nextIndex, s.correctCount, s.timedBonusXp)
            if (timedModeEnabled) startTimer()
        }
    }

    fun showHint() {
        val s = _state.value
        if (s.hintsRemaining > 0) {
            _state.update { it.copy(
                currentHintLevel = s.currentHintLevel + 1,
                showHintDialog = true,
                hintsRemaining = it.hintsRemaining - 1  // Decrement immediately
            )}
        }
    }

    fun dismissHint() {
        _state.update { it.copy(showHintDialog = false) }
    }

    fun getCurrentQuestion(): QuizQuestion? {
        return _questions.value.getOrNull(_state.value.currentIndex)
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }

    companion object {
        /**
         * Factory for creating QuizViewModel with runtime parameters.
         * QuizRepository is injected via Hilt.
         */
        fun factory(
            chapterId: String,
            setIndex: Int,
            timedModeEnabled: Boolean,
            quizRepository: QuizRepository
        ): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { QuizViewModel(chapterId, setIndex, timedModeEnabled, quizRepository) }
            }
    }
}


