package com.nishaantech.mathwiz.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.model.Badge
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

val LocalPlayerViewModel = compositionLocalOf<PlayerViewModel> {
    error("PlayerViewModel not provided in composition")
}

class PlayerViewModel(private val repo: PlayerRepository) : ViewModel() {

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    val isDarkMode: StateFlow<Boolean> = repo.playerStateFlow
        .map { it.darkModeEnabled }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    // Becomes true after DataStore emits the first real value (not the default placeholder)
    val isStateReady: StateFlow<Boolean> = repo.playerStateFlow
        .map { true }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _streakEvent = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    val streakEvent: SharedFlow<Int> = _streakEvent.asSharedFlow()

    private val _badgeChannel = Channel<List<Badge>>(Channel.BUFFERED)
    val badgeEvent: Flow<List<Badge>> = _badgeChannel.receiveAsFlow()

    fun recordQuizResult(
        chapterId: String,
        setIndex: Int,
        score: Int,
        correctCount: Int,
        @Suppress("UNUSED_PARAMETER") totalQuestions: Int,
        timedBonusXp: Int = 0,
    ) {
        viewModelScope.launch {
            val withSet = playerState.value.withSetCompleted(chapterId, setIndex, score, correctCount)
            val withBonus = if (timedBonusXp > 0) withSet.copy(totalXp = withSet.totalXp + timedBonusXp) else withSet
            val (withStreak, isNewDay) = withBonus.withStreakUpdated()
            val (withBadges, newBadges) = checkAndApplyBadges(withStreak)
            repo.savePlayerState(withBadges)
            if (isNewDay) _streakEvent.emit(withStreak.streak)
            if (newBadges.isNotEmpty()) _badgeChannel.trySend(newBadges)
        }
    }

    fun setTimedMode(enabled: Boolean) {
        viewModelScope.launch {
            repo.savePlayerState(playerState.value.copy(timedModeEnabled = enabled))
        }
    }

    fun setDarkMode(enabled: Boolean, manual: Boolean = true) {
        viewModelScope.launch {
            repo.savePlayerState(playerState.value.copy(darkModeEnabled = enabled, darkModeManual = manual))
        }
    }

    fun resetProgress() {
        viewModelScope.launch {
            repo.savePlayerState(PlayerState(playerName = playerState.value.playerName))
        }
    }

    fun setPlayerName(name: String) {
        viewModelScope.launch {
            repo.savePlayerName(name)
        }
    }

    private fun checkAndApplyBadges(state: PlayerState): Pair<PlayerState, List<Badge>> {
        val newBadges = BadgeDefinitions.ALL.filter {
            it.id !in state.unlockedBadges && it.check(state)
        }
        return if (newBadges.isEmpty()) state to emptyList()
        else state.copy(unlockedBadges = state.unlockedBadges + newBadges.map { it.id }) to newBadges
    }

    companion object {
        fun factory(app: MathWizApp): ViewModelProvider.Factory = viewModelFactory {
            initializer { PlayerViewModel(app.playerRepository) }
        }
    }
}
