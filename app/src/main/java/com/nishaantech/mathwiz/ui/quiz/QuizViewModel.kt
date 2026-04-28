package com.nishaantech.mathwiz.ui.quiz

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.QuizDataSource
import com.nishaantech.mathwiz.data.model.QuizQuestion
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
)

class QuizViewModel(
    val chapterId: String,
    val setIndex: Int,
    private val timedModeEnabled: Boolean = false,
    private val app: MathWizApp,
) : ViewModel() {

    private val questions: List<QuizQuestion> = run {
        val raw = QuizDataSource.getAllChapters()
            .find { it.id == chapterId }
            ?.sets?.getOrNull(setIndex)
            ?.questions
            ?: emptyList()
        raw.map { q -> q.copy(options = q.options.shuffled()) }
    }

    private val _state = MutableStateFlow(stateAt(0, 0))
    val state: StateFlow<QuizUiState> = _state.asStateFlow()

    private var timerJob: Job? = null
    private val QUESTION_TIME = 30

    init {
        if (timedModeEnabled) startTimer()
    }

    private fun stateAt(index: Int, correctSoFar: Int, bonusXpSoFar: Int = 0): QuizUiState {
        val q = questions.getOrNull(index)
            ?: return QuizUiState(
                isComplete      = true,
                correctCount    = correctSoFar,
                timedModeActive = timedModeEnabled,
                timedBonusXp    = bonusXpSoFar,
            )
        return QuizUiState(
            currentIndex    = index,
            totalQuestions  = questions.size,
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
        timerJob?.cancel()
        timerJob = null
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

    fun selectAnswer(answer: String) {
        val s = _state.value
        if (s.isAnswered) return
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
                viewModelScope.launch {
                    delay(1000L)
                    _state.update { it.copy(showBonusPopup = false) }
                }
            }
        }
    }

    fun advance(onComplete: (score: Int, correct: Int, total: Int, timedBonusXp: Int) -> Unit) {
        val s = _state.value
        val nextIndex = s.currentIndex + 1
        if (nextIndex >= questions.size) {
            val score = (s.correctCount * 100) / questions.size
            val bonusXp = s.timedBonusXp
            _state.value = s.copy(isComplete = true)
            onComplete(score, s.correctCount, questions.size, bonusXp)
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
        return questions.getOrNull(_state.value.currentIndex)
    }

    override fun onCleared() {
        super.onCleared()
        stopTimer()
    }

    companion object {
        fun factory(
            chapterId: String,
            setIndex: Int,
            timedModeEnabled: Boolean,
            app: MathWizApp,
        ): ViewModelProvider.Factory =
            viewModelFactory {
                initializer { QuizViewModel(chapterId, setIndex, timedModeEnabled, app) }
            }
    }
}


