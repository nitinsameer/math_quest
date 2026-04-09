package com.nishaantech.englishquest.ui.home

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.englishquest.data.GameRepository
import com.nishaantech.englishquest.data.MusicManager
import com.nishaantech.englishquest.data.SoundSettings
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class HomeUiState(
    val playerName: String = "Explorer",
    val totalCoins: Int = 0,
    val totalStars: Int = 0,
    val totalXp: Int = 0,
    val playerLevel: Int = 1,
    val xpProgressInLevel: Float = 0f,
    val worldsUnlocked: Int = 1,
    val streakDays: Int = 0
)

class HomeViewModel : ViewModel() {

    /** Compose-observable music toggle. Survives recomposition; persisted via SoundSettings. */
    var isMusicOn by mutableStateOf(SoundSettings.isMusicEnabled)
        private set

    fun toggleMusic() {
        val next = !isMusicOn
        SoundSettings.isMusicEnabled = next
        isMusicOn = next
        if (next) MusicManager.start() else MusicManager.stop()
    }

    val uiState: StateFlow<HomeUiState> = GameRepository.state
        .map { gs ->
            HomeUiState(
                totalCoins        = gs.totalCoins,
                totalStars        = gs.totalStars,
                totalXp           = gs.totalXp,
                playerLevel       = gs.playerLevel,
                xpProgressInLevel = gs.xpProgressInLevel,
                worldsUnlocked    = gs.unlockedWorldIds.size,
                streakDays        = gs.streakDays
            )
        }
        .stateIn(
            scope        = viewModelScope,
            started      = SharingStarted.WhileSubscribed(5_000),
            initialValue = HomeUiState()
        )
}
