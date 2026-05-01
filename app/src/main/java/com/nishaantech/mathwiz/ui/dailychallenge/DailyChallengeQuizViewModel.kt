package com.nishaantech.mathwiz.ui.dailychallenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeQuestion
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

data class DailyChallengeQuizUiState(
    val challenge: DailyChallenge? = null,
    val currentQuestionIndex: Int = 0,
    val userAnswers: List<String> = emptyList(),
    val isLoading: Boolean = true,
    val errorMessage: String = "",
    val isCompleted: Boolean = false,
)

class DailyChallengeQuizViewModel(
    private val dailyChallengeManager: DailyChallengeManager,
    private val playerRepository: PlayerRepository,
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
                val currentState = _uiState.value
                val challenge = currentState.challenge ?: return@launch
                
                // Calculate score
                var correctCount = 0
                challenge.questions.forEachIndexed { index, question ->
                    if (currentState.userAnswers[index] == question.correctAnswer) {
                        correctCount++
                    }
                }
                
                val total = challenge.questions.size
                val score = (correctCount * 100) / total
                
                // Save completion to manager
                dailyChallengeManager.completeDailyChallenge(score, correctCount, total)
                
                // Award XP to player by updating player state
                val playerState = playerRepository.playerStateFlow.first()
                val updatedPlayerState = playerState.copy(
                    totalXp = playerState.totalXp + challenge.xpReward
                )
                playerRepository.savePlayerState(updatedPlayerState)
                
                _uiState.value = currentState.copy(isCompleted = true)
                
                // Callback with results
                onComplete(score, correctCount, total)
                
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to save challenge: ${e.message}"
                )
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

    companion object {
        fun factory(app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                DailyChallengeQuizViewModel(
                    dailyChallengeManager = app.dailyChallengeManager,
                    playerRepository = app.playerRepository,
                )
            }
        }
    }
}
