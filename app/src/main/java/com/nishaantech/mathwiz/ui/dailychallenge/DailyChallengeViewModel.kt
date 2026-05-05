package com.nishaantech.mathwiz.ui.dailychallenge

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.DailyChallengeStats
import com.nishaantech.mathwiz.util.FirebaseAnalyticsManager
import com.nishaantech.mathwiz.util.Logger
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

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

/**
 * ViewModel for the Daily Challenge screen.
 * 
 * ✅ Uses Hilt for dependency injection.
 * ✅ Integrated logging for data operations
 */
@HiltViewModel
class DailyChallengeViewModel @Inject constructor(
    private val dailyChallengeManager: DailyChallengeManager
) : ViewModel() {

    private val _uiState = MutableStateFlow(DailyChallengeUiState())
    val uiState: StateFlow<DailyChallengeUiState> = _uiState.asStateFlow()

    init {
        // Log screen view
        FirebaseAnalyticsManager.logScreenView("daily_challenge_screen")
        loadDailyChallenge()
    }

    /**
     * Load today's daily challenge
     */
    private fun loadDailyChallenge() {
        viewModelScope.launch {
            try {
                _uiState.value = _uiState.value.copy(isLoading = true, errorMessage = "")

                // ✅ Log daily challenge loading
                val startTime = Logger.startTimer("DailyChallengeViewModel.loadDailyChallenge")

                val challenge = dailyChallengeManager.getTodayChallenge()
                val progress = dailyChallengeManager.getProgress()
                val stats = dailyChallengeManager.getStats()
                val isCompleted = dailyChallengeManager.isTodayChallengeCompleted()
                val (currentStreak, longestStreak) = dailyChallengeManager.getStreakStatus()

                Logger.info("DailyChallengeViewModel", "✅ Daily challenge loaded: ${challenge?.id}")
                Logger.info("DailyChallengeViewModel", "Streak: $currentStreak (longest: $longestStreak)")
                Logger.endTimer("DailyChallengeViewModel.loadDailyChallenge", startTime)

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
     * Retry loading daily challenge
     */
    fun retryLoadChallenge() {
        loadDailyChallenge()
    }

    /**
     * Refresh challenge state (called when returning to screen)
     */
    fun refreshChallenge() {
        loadDailyChallenge()
    }
}
