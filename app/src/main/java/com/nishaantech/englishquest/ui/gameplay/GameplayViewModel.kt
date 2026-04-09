package com.nishaantech.englishquest.ui.gameplay

import androidx.lifecycle.ViewModel
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.model.LevelConfigData
import com.nishaantech.englishquest.model.MiniGame
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class GamePhase { PLAYING, DONE }

data class GameplayUiState(
    val worldId: String = "",
    val levelIndex: Int = 0,
    val miniGame: MiniGame? = null,
    val errorMessage: String? = null,
    val phase: GamePhase = GamePhase.PLAYING,
    val starsEarned: Int = 0
)

class GameplayViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(GameplayUiState())
    val uiState: StateFlow<GameplayUiState> = _uiState.asStateFlow()

    fun load(worldId: String, levelIndex: Int) {
        val config = LevelConfigData.forLevel(worldId, levelIndex)
        _uiState.value = GameplayUiState(
            worldId    = worldId,
            levelIndex = levelIndex,
            miniGame   = config?.miniGame,
            errorMessage = if (config == null) "Level data not found. Please go back and try again." else null
        )
    }

    /**
     * Called by each mini-game composable when the player finishes.
     * Persists the result to [GameRepository] (which also computes coins/XP
     * and stores the [RewardSummary]), then transitions to [GamePhase.DONE]
     * to trigger navigation to the Result screen.
     */
    fun finishGame(stars: Int) {
        val state = _uiState.value
        GameRepository.completeLevel(state.worldId, state.levelIndex, stars)
        _uiState.value = state.copy(phase = GamePhase.DONE, starsEarned = stars)
    }
}
