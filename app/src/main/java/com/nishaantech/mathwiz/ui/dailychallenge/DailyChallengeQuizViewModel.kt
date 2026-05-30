package com.nishaantech.mathwiz.ui.dailychallenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeQuestion
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch
import javax.inject.Inject

data class DailyChallengeQuizUiState(
    val challenge: DailyChallenge? = null,
    val currentQuestionIndex: Int = 0,
    val userAnswers: List<String> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String = "",
    val isCompleted: Boolean = false,
)

/**
 * ViewModel for the Daily Challenge Quiz screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 */
@HiltViewModel
class DailyChallengeQuizViewModel @Inject constructor(
    private val dailyChallengeManager: DailyChallengeManager,
    private val playerRepository: PlayerRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DailyChallengeQuizUiState())
    val uiState: StateFlow<DailyChallengeQuizUiState> = _uiState.asStateFlow()

    init {
        loadChallenge()
    }

    /**
     * Load today's daily challenge
     */
    private fun loadChallenge() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = "")

                val challenge = dailyChallengeManager.getTodayChallenge()
                
                if (challenge == null) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Failed to load daily challenge"
                    )
                    return@launch
                }
                
                if (challenge.isCompleted) {
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        errorMessage = "Challenge already completed"
                    )
                    return@launch
                }

                // Initialize user answers list
                val userAnswers = List(challenge.questions.size) { "" }

                _uiState.value = _uiState.value.copy(
                    challenge = challenge,
                    userAnswers = userAnswers,
                    isLoading = false,
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load challenge: ${e.message}"
                )
            }
        }
    }

    /**
     * Select an answer for the current question
     */
    fun selectAnswer(answer: String) {
        val currentState = _uiState.value
        val currentIndex = currentState.currentQuestionIndex
        
        // ✅ FIX #5: Validate answer before processing
        if (answer.isEmpty()) {
            com.nishaantech.mathwiz.util.Logger.warning("DailyChallengeQuizViewModel", "CRITICAL: Empty answer submitted")
            return
        }
        
        // Validate current index is within bounds
        if (currentIndex < 0 || currentIndex >= currentState.userAnswers.size) {
            com.nishaantech.mathwiz.util.Logger.error("DailyChallengeQuizViewModel", "CRITICAL: Invalid question index: $currentIndex")
            return
        }
        
        // Update user answers
        val updatedAnswers = currentState.userAnswers.toMutableList()
        updatedAnswers[currentIndex] = answer
        
        _uiState.value = currentState.copy(userAnswers = updatedAnswers)
        
    }

    /**
     * Move to next question
     */
    fun nextQuestion() {
        val currentState = _uiState.value
        val challenge = currentState.challenge ?: return
        
        if (currentState.currentQuestionIndex < challenge.questions.size - 1) {
            _uiState.value = currentState.copy(
                currentQuestionIndex = currentState.currentQuestionIndex + 1
            )
        }
    }

    /**
     * Move to previous question
     */
    fun previousQuestion() {
        val currentState = _uiState.value
        
        if (currentState.currentQuestionIndex > 0) {
            _uiState.value = currentState.copy(
                currentQuestionIndex = currentState.currentQuestionIndex - 1
            )
        }
    }

    /**
     * Complete the daily challenge
     */
    fun completeChallenge(onComplete: (score: Int, correct: Int, total: Int) -> Unit) {
        viewModelScope.launch {
            try {
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "🎯 completeChallenge() triggered")
                val currentState = _uiState.value
                val challenge = currentState.challenge ?: run {
                    com.nishaantech.mathwiz.util.Logger.error("DailyChallengeQuizViewModel", "❌ challenge is null — cannot complete")
                    return@launch
                }
                
                // Calculate score
                var correctCount = 0
                challenge.questions.forEachIndexed { index, question ->
                    if (currentState.userAnswers[index] == question.correctAnswer) {
                        correctCount++
                    }
                }
                
                val total = challenge.questions.size
                val score = (correctCount * 100) / total
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "📊 Score calculated: $score ($correctCount/$total correct)")
                
                // Save completion to manager with user answers
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "⏳ Calling dailyChallengeManager.completeDailyChallenge()...")
                dailyChallengeManager.completeDailyChallenge(
                    score = score,
                    correctAnswers = correctCount,
                    totalQuestions = total,
                    userAnswers = currentState.userAnswers
                )
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "✅ completeDailyChallenge() returned — awarding XP...")
                
                // ✅ FIX #3: Award XP to player with mutex protection to prevent race conditions
                // This ensures atomic read-modify-write of player state
                try {
                    playerRepository.awardXpForDailyChallenge(challenge.xpReward)
                    com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "🌟 XP awarded: +${challenge.xpReward}")
                } catch (xpError: Exception) {
                    com.nishaantech.mathwiz.util.Logger.error("DailyChallengeQuizViewModel", "⚠️ Error awarding XP (continuing anyway): ${xpError.message}", xpError)
                    // Continue anyway - don't block navigation
                }
                
                _uiState.value = currentState.copy(isCompleted = true)
                
                // ✅ FIX: Invoke callback IMMEDIATELY after state update
                // This ensures navigation fires without delay
                com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "🚀 Invoking onComplete($score, $correctCount, $total) — navigation should fire now")
                onComplete(score, correctCount, total)
                
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error("DailyChallengeQuizViewModel", "❌ Exception in completeChallenge: ${e.message}", e)
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to save challenge: ${e.message}"
                )
                // ✅ FIX: Still invoke callback even on error so navigation doesn't freeze
                // User should see results even if XP save failed
                val currentState = _uiState.value
                val challenge = currentState.challenge
                if (challenge != null) {
                    var correctCount = 0
                    currentState.userAnswers.forEachIndexed { index, answer ->
                        if (index < challenge.questions.size && answer == challenge.questions[index].correctAnswer) {
                            correctCount++
                        }
                    }
                    val total = challenge.questions.size
                    val score = (correctCount * 100) / total
                    com.nishaantech.mathwiz.util.Logger.debug("DailyChallengeQuizViewModel", "🚀 Invoking onComplete on error: $score, $correctCount, $total")
                    onComplete(score, correctCount, total)
                }
            }
        }
    }

    /**
     * Get current question
     */
    fun getCurrentQuestion(): DailyChallengeQuestion? {
        val currentState = _uiState.value
        val challenge = currentState.challenge ?: return null
        return challenge.questions.getOrNull(currentState.currentQuestionIndex)
    }

    /**
     * Get current answer
     */
    fun getCurrentAnswer(): String {
        val currentState = _uiState.value
        return currentState.userAnswers.getOrNull(currentState.currentQuestionIndex) ?: ""
    }

    /**
     * Check if all questions are answered
     */
    fun areAllQuestionsAnswered(): Boolean {
        val currentState = _uiState.value
        return currentState.userAnswers.all { it.isNotEmpty() }
    }
}
