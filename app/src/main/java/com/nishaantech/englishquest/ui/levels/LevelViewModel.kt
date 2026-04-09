package com.nishaantech.englishquest.ui.levels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.model.Level
import com.nishaantech.englishquest.model.LevelData
import com.nishaantech.englishquest.model.World
import com.nishaantech.englishquest.model.WorldData
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach

data class LevelUiState(
    val world: World? = null,
    val levels: List<Level> = emptyList()
)

class LevelViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(LevelUiState())
    val uiState: StateFlow<LevelUiState> = _uiState.asStateFlow()

    private var currentWorldId: String = ""
    private var repoJob: Job? = null

    fun load(worldId: String) {
        currentWorldId = worldId

        // Observe repository so the level map refreshes whenever progress changes
        repoJob?.cancel()
        repoJob = GameRepository.state
            .onEach { gameState ->
                val wp = gameState.worldProgress[worldId]
                val baseLevels = LevelData.forWorld(worldId)

                val enrichedLevels = baseLevels.map { level ->
                    level.copy(
                        isUnlocked = wp?.unlockedLevelIndices?.contains(level.index) ?: (level.index == 0),
                        starsEarned = wp?.starsPerLevel?.getOrDefault(level.index, 0) ?: 0
                    )
                }

                _uiState.value = LevelUiState(
                    world = WorldData.findById(worldId),
                    levels = enrichedLevels
                )
            }
            .launchIn(viewModelScope)
    }
}
