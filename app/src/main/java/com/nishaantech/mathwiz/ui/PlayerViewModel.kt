package com.nishaantech.mathwiz.ui

import androidx.compose.runtime.compositionLocalOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.util.FirebaseAnalyticsManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

val LocalPlayerViewModel = compositionLocalOf<PlayerViewModel> {
    error("PlayerViewModel not provided in composition")
}

/**
 * ViewModel for managing player state across the app.
 * 
 * ✅ Uses Hilt for dependency injection.
 * Dependencies are automatically injected by Hilt.
 */
@HiltViewModel
class PlayerViewModel @Inject constructor(
    private val repo: PlayerRepository,
    private val quizRepository: QuizRepository,
    private val dailyChallengeManager: DailyChallengeManager
) : ViewModel() {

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

    // NEW: Level up event - emits the new level when player levels up
    private val _levelUpEvent = MutableSharedFlow<Int>(extraBufferCapacity = 1, replay = 1)
    val levelUpEvent: SharedFlow<Int> = _levelUpEvent.asSharedFlow()

    fun recordQuizResult(
        chapterId: String,
        setIndex: Int,
        score: Int,
        correctCount: Int,
        @Suppress("UNUSED_PARAMETER") totalQuestions: Int,
        timedBonusXp: Int = 0,
    ) {
        viewModelScope.launch {
            // ✅ FIX: Load from repository instead of singleton
            val totalSets = quizRepository.getAllChapters()
                .find { it.id == chapterId }?.sets?.size ?: 4
            val withSet = playerState.value.withSetCompleted(chapterId, setIndex, score, correctCount, totalSets)
            val withBonus = if (timedBonusXp > 0) withSet.copy(totalXp = withSet.totalXp + timedBonusXp) else withSet
            val (withStreak, isNewDay) = withBonus.withStreakUpdated()
            // Bonus XP for maintaining streak: 5 XP per day, capped at 50 for 10+ day streaks
            val streakBonus = if (isNewDay) minOf(withStreak.streak * 5, 50) else 0
            val withStreakXp = if (streakBonus > 0) withStreak.copy(totalXp = withStreak.totalXp + streakBonus) else withStreak
            val (withBadges, newBadges) = checkAndApplyBadges(withStreakXp)
            
            // Track level up
            val oldLevel = playerState.value.level
            val newLevel = withBadges.level
            if (newLevel > oldLevel) {
                FirebaseAnalyticsManager.logLevelUp(newLevel, withBadges.totalXp)
                _levelUpEvent.emit(newLevel) // Emit level up event for UI
            }
            
            // Track badges earned
            newBadges.forEach { badge ->
                FirebaseAnalyticsManager.logBadgeEarned(badge.id, badge.name)
            }
            
            repo.savePlayerState(withBadges)
            if (isNewDay) _streakEvent.emit(withStreak.streak)
            if (newBadges.isNotEmpty()) _badgeEvent.emit(newBadges)
        }
    }

    fun recordDailyChallengeResult(
        score: Int,
        correctCount: Int,
        totalQuestions: Int,
    ) {
        viewModelScope.launch {
            // Get current progress
            val progress = dailyChallengeManager.getProgress()
            val currentState = playerState.value
            
            // Add XP for daily challenge (100 XP base)
            val dailyChallengeXp = 100
            val withXp = currentState.copy(totalXp = currentState.totalXp + dailyChallengeXp)
            
            // Check for daily challenge badges
            val newBadges = mutableListOf<Badge>()
            
            // Daily Warrior - 1st completion
            if (progress.completedChallenges == 1 && !currentState.unlockedBadges.contains("daily_warrior")) {
                newBadges.add(BadgeDefinitions.getAllBadges().find { it.id == "daily_warrior" }!!)
            }
            
            // Weekly Champion - 7 completions
            if (progress.completedChallenges == 7 && !currentState.unlockedBadges.contains("weekly_champion")) {
                newBadges.add(BadgeDefinitions.getAllBadges().find { it.id == "weekly_champion" }!!)
            }
            
            // Monthly Master - 30 completions
            if (progress.completedChallenges == 30 && !currentState.unlockedBadges.contains("monthly_master")) {
                newBadges.add(BadgeDefinitions.getAllBadges().find { it.id == "monthly_master" }!!)
            }
            
            // Perfect Day - 90%+ accuracy
            if (score >= 90 && !currentState.unlockedBadges.contains("perfect_day")) {
                newBadges.add(BadgeDefinitions.getAllBadges().find { it.id == "perfect_day" }!!)
            }
            
            // Unstoppable - 7-day streak
            if (progress.currentStreak == 7 && !currentState.unlockedBadges.contains("unstoppable")) {
                newBadges.add(BadgeDefinitions.getAllBadges().find { it.id == "unstoppable" }!!)
            }
            
            // Update state with new badges
            val updatedState = withXp.copy(
                unlockedBadges = withXp.unlockedBadges + newBadges.map { it.id }
            )
            
            // Track daily challenge completion
            FirebaseAnalyticsManager.logDailyChallengeCompleted(
                challengeId = "daily_challenge_${System.currentTimeMillis() / 86400000}",
                score = score,
                streak = progress.currentStreak
            )
            
            // Track badges earned
            newBadges.forEach { badge ->
                FirebaseAnalyticsManager.logBadgeEarned(badge.id, badge.name)
            }
            
            repo.savePlayerState(updatedState)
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
        val newBadges = mutableListOf<Badge>()
        var updatedState = state

        BadgeDefinitions.getAllBadges().forEach { badge ->
            if (state.unlockedBadges.contains(badge.id)) return@forEach

            val isUnlocked = when (badge.type) {
                BadgeType.CHAPTER_COMPLETION -> {
                    // Daily-challenge badges are handled separately in recordDailyChallengeResult
                    if (badge.id.startsWith("daily_") || badge.id == "weekly_champion" || badge.id == "monthly_master") {
                        false
                    } else {
                        checkChapterCompletion(state, badge)
                    }
                }
                BadgeType.SUBJECT_MASTERY    -> checkSubjectMastery(state, badge)
                BadgeType.LEVEL_MILESTONE    -> state.level >= badge.requiredLevel
                BadgeType.STREAK_ACHIEVEMENT -> {
                    // "unstoppable" is a daily-challenge streak — handled separately
                    if (badge.id == "unstoppable") false
                    else state.streak >= badge.requiredStreak
                }
                BadgeType.ACCURACY_EXPERT    -> checkAccuracyBadge(state, badge)
                BadgeType.PERFECT_SCORE      -> {
                    // "perfect_day" is a daily-challenge badge — handled separately
                    if (badge.id == "perfect_day") false
                    else checkPerfectScore(state, badge)
                }
                BadgeType.SPEED_DEMON        -> false
                BadgeType.CONSISTENCY_KING   -> false
            }

            if (isUnlocked) {
                newBadges.add(badge)
                updatedState = updatedState.copy(
                    unlockedBadges = updatedState.unlockedBadges + badge.id
                )
            }
        }

        return updatedState to newBadges
    }

    /**
     * Chapter badge unlock rule:
     *   - Player must have completed at least [badge.requiredMinSets] distinct sets in that chapter
     *     (a set is "done" when SetProgress.done == true)
     *   - The chapter's overall accuracy must be >= [badge.requiredAccuracy] %
     *
     * SPECIAL CASE: First Steps badges (chapter == null, subject != null)
     *   - Unlock when player completes ANY 1 set in that subject with >0% accuracy
     *
     * This prevents unlocking a badge from a single perfect set.
     * Example: requiredMinSets=2, requiredAccuracy=60
     *   → need 2+ sets done AND 60%+ accuracy across those sets
     */
    private fun checkChapterCompletion(state: PlayerState, badge: Badge): Boolean {
        val subject = badge.subject ?: return false

        // SPECIAL CASE: First Steps badges (subject-level, not chapter-specific)
        if (badge.chapter == null && badge.id.startsWith("first_")) {
            // Count total sets completed across ALL chapters in this subject
            val subjectPrefix = subject.name.lowercase()
            val totalSetsInSubject = state.chapterProgress.entries
                .filter { it.key.startsWith(subjectPrefix) }
                .sumOf { it.value.count { setProgress -> setProgress.done } }
            
            // Need at least 1 set completed
            if (totalSetsInSubject < badge.requiredMinSets) return false
            
            // Check if any chapter in this subject has >0% accuracy
            val hasAnyAccuracy = state.chapterAccuracy.entries
                .filter { it.key.startsWith(subjectPrefix) }
                .any { it.value.accuracyPercentage > 0 }
            
            return hasAnyAccuracy
        }

        // NORMAL CASE: Chapter-specific badges
        val chapter = badge.chapter ?: return false
        val chapterId = "${subject.name.lowercase()}_ch$chapter"

        // Count how many distinct sets have been completed (done == true) in this chapter
        val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0

        // Must meet the minimum set count
        if (completedSetCount < badge.requiredMinSets) return false

        // Also check accuracy if a threshold is set
        if (badge.requiredAccuracy > 0) {
            val accuracy = state.chapterAccuracy[chapterId] ?: return false
            if (accuracy.accuracyPercentage < badge.requiredAccuracy) return false
        }

        return true
    }

    /**
     * Subject mastery rule:
     *   - At least [badge.requiredSetsPercentage] % of the subject's chapters must each have
     *     >= 2 sets completed AND accuracy >= [badge.requiredAccuracy] %
     */
    private fun checkSubjectMastery(state: PlayerState, badge: Badge): Boolean {
        val subject      = badge.subject ?: return false
        val chapterCount = BadgeDefinitions.getChapterCount(subject)

        var completedChapters = 0
        for (ch in 1..chapterCount) {
            val chapterId = "${subject.name.lowercase()}_ch$ch"
            val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0
            if (completedSetCount < 2) continue
            val accuracy = state.chapterAccuracy[chapterId] ?: continue
            if (accuracy.accuracyPercentage >= badge.requiredAccuracy) {
                completedChapters++
            }
        }

        val requiredChapters = (chapterCount * badge.requiredSetsPercentage) / 100
        return completedChapters >= requiredChapters
    }

    /**
     * Accuracy badge rule:
     *   - Any chapter must have >= [badge.requiredMinSets] sets completed
     *   - AND that chapter's accuracy >= [badge.requiredAccuracy] %
     */
    private fun checkAccuracyBadge(state: PlayerState, badge: Badge): Boolean {
        state.chapterAccuracy.entries.forEach { (chapterId, accuracy) ->
            val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0
            if (completedSetCount >= badge.requiredMinSets &&
                accuracy.accuracyPercentage >= badge.requiredAccuracy) {
                return true
            }
        }
        return false
    }

    /**
     * Perfect score rule:
     *   - Any chapter must have >= [badge.requiredMinSets] sets completed with 100% accuracy
     */
    private fun checkPerfectScore(state: PlayerState, badge: Badge): Boolean {
        state.chapterAccuracy.entries.forEach { (chapterId, accuracy) ->
            val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0
            if (completedSetCount >= badge.requiredMinSets &&
                accuracy.accuracyPercentage == 100) {
                return true
            }
        }
        return false
    }
}


