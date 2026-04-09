package com.nishaantech.englishquest.ui.world

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.model.World
import com.nishaantech.englishquest.model.WorldData
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class WorldUiState(
    val worlds: List<World> = emptyList(),
    val totalCoins: Int = 0
)

class WorldViewModel : ViewModel() {

    val uiState: StateFlow<WorldUiState> = GameRepository.state
        .map { gameState ->
            val worlds = WorldData.all.map { world ->
                val wp = gameState.worldProgress[world.id]
                world.copy(
                    isUnlocked     = gameState.unlockedWorldIds.contains(world.id),
                    completedLevels = wp?.completedCount ?: 0,
                    starsEarned    = wp?.starsPerLevel?.values?.sum() ?: 0
                )
            }
            WorldUiState(
                worlds     = worlds,
                totalCoins = gameState.totalCoins
            )
        }
        .stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5_000),
            initialValue = WorldUiState(worlds = WorldData.all)
        )
}
