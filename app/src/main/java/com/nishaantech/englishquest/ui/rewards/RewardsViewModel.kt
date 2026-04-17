package com.nishaantech.englishquest.ui.rewards

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.data.RewardManager
import com.nishaantech.englishquest.data.RewardStorage
import com.nishaantech.englishquest.model.RewardProgress
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class RewardsUiState(
    val levelMilestones: List<RewardProgress> = emptyList(),
    val worldMasteryRewards: List<RewardProgress> = emptyList(),
    val totalEarned: Int = 0,
    val totalRewards: Int = 28,
    val isLoading: Boolean = true
)

class RewardsViewModel(context: Context? = null) : ViewModel() {

    private val rewardStorage = context?.let { RewardStorage(it) }
    private val rewardManager = rewardStorage?.let { RewardManager(it) }

    val uiState: StateFlow<RewardsUiState> = GameRepository.state
        .map { gs ->
            val worldProgress = gs.worldProgress.mapValues { (_, wp) ->
                wp.starsPerLevel.values.all { it > 0 }
            }

            val levelMilestones = rewardManager?.getRewardProgress(
                playerLevel = gs.playerLevel,
                worldProgress = worldProgress
            )?.filter { it.targetValue > 1 } ?: emptyList()

            val worldMasteryRewards = rewardManager?.getRewardProgress(
                playerLevel = gs.playerLevel,
                worldProgress = worldProgress
            )?.filter { it.targetValue == 1 } ?: emptyList()

            val totalEarned = rewardManager?.getTotalUnlockedRewards() ?: 0

            RewardsUiState(
                levelMilestones = levelMilestones,
                worldMasteryRewards = worldMasteryRewards,
                totalEarned = totalEarned,
                totalRewards = rewardManager?.getTotalRewards() ?: 28,
                isLoading = false
            )
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = RewardsUiState()
        )
}

class RewardsViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return RewardsViewModel(context) as T
    }
}
