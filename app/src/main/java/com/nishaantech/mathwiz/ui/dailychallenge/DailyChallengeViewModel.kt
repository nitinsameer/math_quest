package com.nishaantech.mathwiz.ui.dailychallenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.DailyChallengeStats
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class DailyChallengeUiState(
    val todayChallenge: DailyChallenge? = null,
    val progress: DailyChallengeProgress = DailyChallengeProgress(),
    val stats: Map<String, DailyChallengeStats> = emptyMap(),
    val isLoading: Boolean = false,
    val errorMessage: String = "",
    val isChallengeCompleted: Boolean = false,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
)

class DailyChallengeViewModel(
    private val dailyChallengeManager: DailyChallengeManager,
) : ViewModel() {

    private val _uiState = MutableStateFlow(DailyChallengeUiState())
    val uiState: StateFlow<DailyChallengeUiState> = _uiState.asStateFlow()

    init {
        loadDailyChallenge()
    }

    /**
     * Load today's daily challenge
     */
    private fun loadDailyChallenge() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = "")

                val challenge = dailyChallengeManager.getTodayChallenge()
                val progress = dailyChallengeManager.getProgress()
                val stats = dailyChallengeManager.getStats()
                val isCompleted = dailyChallengeManager.isTodayChallengeCompleted()
                val (currentStreak, longestStreak) = dailyChallengeManager.getStreakStatus()

                _uiState.value = _uiState.value.copy(
                    todayChallenge = challenge,
                    progress = progress,
                    stats = stats,
                    isLoading = false,
                    isChallengeCompleted = isCompleted,
                    currentStreak = currentStreak,
                    longestStreak = longestStreak,
                )

            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    errorMessage = "Failed to load daily challenge. Please try again."
                )
            }
        }
    }

    /**
     * Complete today's daily challenge
     */
    fun completeDailyChallenge(score: Int, correctAnswers: Int, totalQuestions: Int) {
        viewModelScope.launch {
            try {
                dailyChallengeManager.completeDailyChallenge(score, correctAnswers, totalQuestions)
                
                // Reload state
                loadDailyChallenge()
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    errorMessage = "Failed to save challenge completion. Please try again."
                )
            }
        }
    }

    /**
     * Retry loading daily challenge
     */
    fun retryLoadChallenge() {
        loadDailyChallenge()
    }

    companion object {
        fun factory(app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer {
                DailyChallengeViewModel(
                    DailyChallengeManager(app, app.quizRepository)
                )
            }
        }
    }
}
