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
import com.nishaantech.mathwiz.data.QuizDataSource
import com.nishaantech.mathwiz.data.model.Badge
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

val LocalPlayerViewModel = compositionLocalOf<PlayerViewModel> {
    error("PlayerViewModel not provided in composition")
}

class PlayerViewModel(private val repo: PlayerRepository) : ViewModel() {

    val playerState: StateFlow<PlayerState> = repo.playerStateFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), PlayerState())

    // Becomes true after DataStore emits the first real value (not the default placeholder)
    val isStateReady: StateFlow<Boolean> = repo.playerStateFlow
        .map { true }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _streakEvent = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    val streakEvent: SharedFlow<Int> = _streakEvent.asSharedFlow()

    // replay=1 so ResultScreen always gets the badge even if it subscribes slightly late
    private val _badgeEvent = MutableSharedFlow<List<Badge>>(extraBufferCapacity = 4, replay = 1)
    val badgeEvent: SharedFlow<List<Badge>> = _badgeEvent.asSharedFlow()

    fun recordQuizResult(
        chapterId: String,
        setIndex: Int,
        score: Int,
        correctCount: Int,
        @Suppress("UNUSED_PARAMETER") totalQuestions: Int,
        timedBonusXp: Int = 0,
    ) {
        viewModelScope.launch {
            val totalSets = QuizDataSource.getAllChapters()
                .find { it.id == chapterId }?.sets?.size ?: 4
            val withSet = playerState.value.withSetCompleted(chapterId, setIndex, score, correctCount, totalSets)
            val withBonus = if (timedBonusXp > 0) withSet.copy(totalXp = withSet.totalXp + timedBonusXp) else withSet
            val (withStreak, isNewDay) = withBonus.withStreakUpdated()
            // Bonus XP for maintaining streak: 5 XP per day, capped at 50 for 10+ day streaks
            val streakBonus = if (isNewDay) minOf(withStreak.streak * 5, 50) else 0
            val withStreakXp = if (streakBonus > 0) withStreak.copy(totalXp = withStreak.totalXp + streakBonus) else withStreak
            val (withBadges, newBadges) = checkAndApplyBadges(withStreakXp)
            repo.savePlayerState(withBadges)
            if (isNewDay) _streakEvent.emit(withStreak.streak)
            if (newBadges.isNotEmpty()) _badgeEvent.emit(newBadges)
        }
    }

    fun setTimedMode(enabled: Boolean) {
        viewModelScope.launch {
            repo.savePlayerState(playerState.value.copy(timedModeEnabled = enabled))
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


