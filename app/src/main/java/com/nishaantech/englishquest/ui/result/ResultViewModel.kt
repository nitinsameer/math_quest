package com.nishaantech.englishquest.ui.result

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.data.RewardSummary
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class ResultUiState(
    val reward: RewardSummary? = null,
    val totalXp: Int = 0,
    val playerLevel: Int = 1,
    val xpProgressInLevel: Float = 0f
)

class ResultViewModel : ViewModel() {

    val uiState: StateFlow<ResultUiState> = GameRepository.state
        .map { gs ->
            ResultUiState(
                reward             = gs.lastReward,
                totalXp            = gs.totalXp,
                playerLevel        = gs.playerLevel,
                xpProgressInLevel  = gs.xpProgressInLevel
            )
        }
        .stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5_000),
            initialValue = ResultUiState()
        )

    /** Call once all animations have played so the summary isn't shown again. */
    fun consumeReward() = GameRepository.clearLastReward()
}
