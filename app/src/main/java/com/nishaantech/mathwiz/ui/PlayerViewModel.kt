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
import com.nishaantech.mathwiz.data.model.Subject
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
import kotlinx.coroutines.sync.Mutex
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

    // ✅ FIX #1: Expose consent status to UI
    val consentGiven: StateFlow<Boolean> = repo.consentGivenFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), false)

    private val _streakEvent = MutableSharedFlow<Int>(extraBufferCapacity = 1)
    val streakEvent: SharedFlow<Int> = _streakEvent.asSharedFlow()

    // replay=1 so ResultScreen always gets the badge even if it subscribes slightly late
    private val _badgeEvent = MutableSharedFlow<List<Badge>>(extraBufferCapacity = 4, replay = 1)
    val badgeEvent: SharedFlow<List<Badge>> = _badgeEvent.asSharedFlow()

    // NEW: Level up event - emits the new level when player levels up
    private val _levelUpEvent = MutableSharedFlow<Int>(extraBufferCapacity = 1, replay = 1)
    val levelUpEvent: SharedFlow<Int> = _levelUpEvent.asSharedFlow()
    
    // ✅ FIX #31: Add caching for badge checking to improve performance
    private var badgeCheckCache: Map<String, Boolean> = emptyMap()
    private var lastCachedPlayerState: PlayerState? = null
    
    // ✅ FIX #36: Add mutex to prevent duplicate badge awards from rapid quiz completions
    // This serializes badge checking and state updates to prevent race conditions
    private val badgeCheckMutex = Mutex()

    fun recordQuizResult(
        chapterId: String,
        setIndex: Int,
        score: Int,
        correctCount: Int,
        @Suppress("UNUSED_PARAMETER") totalQuestions: Int,
        timedBonusXp: Int = 0,
    ) {
        viewModelScope.launch {
            // ✅ FIX #36: Use mutex to serialize badge checking and prevent race conditions
            // This ensures only one quiz result is processed at a time, preventing duplicate badges
            badgeCheckMutex.lock()
            try {
                // ✅ FIX #32: Validate set index before recording
                val chapter = quizRepository.getAllChapters().find { it.id == chapterId }
                if (chapter == null) {
                    com.nishaantech.mathwiz.util.Logger.warning("PlayerViewModel", "Chapter not found: $chapterId")
                    return@launch
                }
                
                if (setIndex < 0 || setIndex >= chapter.sets.size) {
                    com.nishaantech.mathwiz.util.Logger.warning(
                        "PlayerViewModel",
                        "Invalid setIndex: $setIndex for chapter $chapterId with ${chapter.sets.size} sets"
                    )
                    return@launch
                }
                
                // ✅ FIX #8: Validate score and correct count before recording
                if (score < 0 || score > 100) {
                    com.nishaantech.mathwiz.util.Logger.error("PlayerViewModel", "CRITICAL: Invalid score: $score (must be 0-100)")
                    return@launch
                }
                if (correctCount < 0 || correctCount > 10) {
                    com.nishaantech.mathwiz.util.Logger.error("PlayerViewModel", "CRITICAL: Invalid correct count: $correctCount (must be 0-10)")
                    return@launch
                }
                
                // ✅ FIX #1: Use thread-safe version to prevent race conditions
                val totalSets = chapter.sets.size
                val withSet = com.nishaantech.mathwiz.data.model.PlayerState.withSetCompletedSafe(
                    playerState.value,
                    chapterId,
                    setIndex,
                    score,
                    correctCount,
                    totalSets
                )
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
            } catch (e: IllegalArgumentException) {
                // ✅ FIX #8: Handle validation errors from withSetCompletedSafe
                com.nishaantech.mathwiz.util.Logger.error("PlayerViewModel", "Validation error recording quiz result: ${e.message}", e)
                com.nishaantech.mathwiz.util.Logger.trackError("PlayerViewModel", "Invalid quiz data: ${e.message}", e)
            } catch (e: Exception) {
                // ✅ FIX #3: Proper error handling instead of silent failures
                com.nishaantech.mathwiz.util.Logger.error("PlayerViewModel", "Error recording quiz result", e)
                com.nishaantech.mathwiz.util.Logger.trackError("PlayerViewModel", "Quiz result recording failed: ${e.message}", e)
            } finally {
                // ✅ FIX #36: Always release the mutex to prevent deadlock
                badgeCheckMutex.unlock()
            }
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
            
            // ✅ SYNC: Update PlayerState with daily challenge streak
            // This ensures home screen shows the daily challenge streak
            val withSyncedStreak = withXp.copy(
                streak = progress.currentStreak,
                longestStreak = maxOf(withXp.longestStreak, progress.currentStreak)
            )
            
            // Check for daily challenge badges
            val newBadges = mutableListOf<Badge>()
            
            // ✅ FIX #30: Add null safety checks for badge lookup
            // Daily Warrior - 1st completion
            if (progress.completedChallenges == 1 && !currentState.unlockedBadges.contains("daily_warrior")) {
                BadgeDefinitions.getAllBadges().find { it.id == "daily_warrior" }?.let {
                    newBadges.add(it)
                }
            }
            
            // Weekly Champion - 7 completions
            if (progress.completedChallenges == 7 && !currentState.unlockedBadges.contains("weekly_champion")) {
                BadgeDefinitions.getAllBadges().find { it.id == "weekly_champion" }?.let {
                    newBadges.add(it)
                }
            }
            
            // Monthly Master - 30 completions
            if (progress.completedChallenges == 30 && !currentState.unlockedBadges.contains("monthly_master")) {
                BadgeDefinitions.getAllBadges().find { it.id == "monthly_master" }?.let {
                    newBadges.add(it)
                }
            }
            
            // Perfect Day - 90%+ accuracy
            if (score >= 90 && !currentState.unlockedBadges.contains("perfect_day")) {
                BadgeDefinitions.getAllBadges().find { it.id == "perfect_day" }?.let {
                    newBadges.add(it)
                }
            }
            
            // Unstoppable - 7-day streak
            if (progress.currentStreak == 7 && !currentState.unlockedBadges.contains("unstoppable")) {
                BadgeDefinitions.getAllBadges().find { it.id == "unstoppable" }?.let {
                    newBadges.add(it)
                }
            }
            
            // Update state with new badges and synced streak
            val updatedState = withSyncedStreak.copy(
                unlockedBadges = withSyncedStreak.unlockedBadges + newBadges.map { it.id }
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
        // ✅ FIX: Optimistic update - update state immediately for instant UI feedback
        val currentState = playerState.value
        
        // ✅ FIX #33: Log state before and after to detect corruption
        com.nishaantech.mathwiz.util.Logger.info(
            "PlayerViewModel",
            "setTimedMode: enabled=$enabled, currentChapterProgress=${currentState.chapterProgress.size} chapters"
        )
        
        val updatedState = currentState.copy(timedModeEnabled = enabled)
        
        // ✅ FIX #33: Verify state was properly copied
        if (updatedState.chapterProgress != currentState.chapterProgress) {
            com.nishaantech.mathwiz.util.Logger.warning(
                "PlayerViewModel",
                "State corruption detected: chapterProgress changed during copy!"
            )
        }
        
        // Update repository's internal cache immediately
        repo.updatePlayerStateCache(updatedState)
        
        // Then persist to DataStore in background
        viewModelScope.launch {
            try {
                repo.savePlayerState(updatedState)
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerViewModel",
                    "Timer mode saved successfully: enabled=$enabled"
                )
            } catch (e: Exception) {
                // If save fails, revert to previous state
                repo.updatePlayerStateCache(currentState)
                com.nishaantech.mathwiz.util.Logger.error(
                    "PlayerViewModel",
                    "Failed to save timed mode: ${e.message}",
                    e
                )
            }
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

    // ✅ FIX: Add setPlayerEmoji to properly update emoji through ViewModel
    // This ensures the UI gets notified through the proper reactive flow
    fun setPlayerEmoji(emoji: String) {
        viewModelScope.launch {
            repo.savePlayerEmoji(emoji)
        }
    }

    // ✅ FIX #1: Save parental consent
    fun saveConsentGiven(analyticsConsent: Boolean = false) {
        viewModelScope.launch {
            try {
                repo.saveConsentGiven()
                repo.saveAnalyticsConsent(analyticsConsent)
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerViewModel",
                    "Parental consent saved: analytics=$analyticsConsent"
                )
            } catch (e: Exception) {
                com.nishaantech.mathwiz.util.Logger.error(
                    "PlayerViewModel",
                    "Error saving consent: ${e.message}",
                    e
                )
            }
        }
    }

    private fun checkAndApplyBadges(state: PlayerState): Pair<PlayerState, List<Badge>> {
        // ✅ FIX #31: Use cache if player state hasn't changed
        if (lastCachedPlayerState == state && badgeCheckCache.isNotEmpty()) {
            val newBadges = mutableListOf<Badge>()
            BadgeDefinitions.getAllBadges().forEach { badge ->
                if (state.unlockedBadges.contains(badge.id)) return@forEach
                if (badgeCheckCache[badge.id] == true) {
                    newBadges.add(badge)
                }
            }
            return state.copy(unlockedBadges = state.unlockedBadges + newBadges.map { it.id }) to newBadges
        }
        
        val newBadges = mutableListOf<Badge>()
        var updatedState = state

        BadgeDefinitions.getAllBadges().forEach { badge ->
            // ✅ FIX #34: Check against UPDATED state, not original state
            // This prevents awarding the same badge multiple times in one check cycle
            if (updatedState.unlockedBadges.contains(badge.id)) return@forEach

            val isUnlocked = when (badge.type) {
                BadgeType.CHAPTER_COMPLETION -> {
                    // Daily-challenge badges are handled separately in recordDailyChallengeResult
                    if (badge.id.startsWith("daily_") || badge.id == "weekly_champion" || badge.id == "monthly_master") {
                        false
                    } else {
                        // ✅ FIX #34: Pass updatedState to ensure we check against current state
                        checkChapterCompletion(updatedState, badge)
                    }
                }
                BadgeType.SUBJECT_MASTERY    -> checkSubjectMastery(updatedState, badge)
                BadgeType.LEVEL_MILESTONE    -> updatedState.level >= badge.requiredLevel
                BadgeType.STREAK_ACHIEVEMENT -> {
                    // "unstoppable" is a daily-challenge streak — handled separately
                    if (badge.id == "unstoppable") false
                    else updatedState.streak >= badge.requiredStreak
                }
                BadgeType.ACCURACY_EXPERT    -> checkAccuracyBadge(updatedState, badge)
                BadgeType.PERFECT_SCORE      -> {
                    // "perfect_day" is a daily-challenge badge — handled separately
                    if (badge.id == "perfect_day") false
                    else checkPerfectScore(updatedState, badge)
                }
                BadgeType.SPEED_DEMON        -> false
                BadgeType.CONSISTENCY_KING   -> false
            }

            if (isUnlocked) {
                newBadges.add(badge)
                updatedState = updatedState.copy(
                    unlockedBadges = updatedState.unlockedBadges + badge.id
                )
                // ✅ FIX: Log badge unlock for debugging
                com.nishaantech.mathwiz.util.Logger.info(
                    "PlayerViewModel",
                    "🎉 BADGE UNLOCKED: ${badge.id} - ${badge.name}"
                )
            }
        }
        
        // ✅ FIX #31: Update cache
        lastCachedPlayerState = state
        badgeCheckCache = BadgeDefinitions.getAllBadges().associate { badge ->
            badge.id to newBadges.any { it.id == badge.id }
        }

        return updatedState to newBadges
    }

    /**
     * Get the chapter ID prefix for a subject based on actual JSON structure
     * Maps Subject enum to the actual chapter ID prefixes used in the JSON files
     * ✅ FIX #11: Fix Math subject prefix (should be empty string, not "math_")
     * ✅ FIX #35: Math chapters use custom IDs (num, add, sub, mul, div, etc.), not "ch1", "ch2"
     */
    private fun getChapterIdPrefixForSubject(subject: Subject): String {
        return when (subject) {
            Subject.MATHEMATICS -> ""  // Math chapters: "num", "add", "sub", "mul", "div", etc. (custom IDs, no prefix)
            Subject.COMPUTER -> "comp_ch"  // Computer chapters: "comp_ch01", "comp_ch02", etc.
            Subject.ENGLISH_GRAMMAR -> "eng_"
            Subject.ENVIRONMENTAL_STUDIES -> "evs_"
            Subject.GENERAL_KNOWLEDGE -> "gk_"
            Subject.HINDI -> "hindi_"
            Subject.LOGICAL_REASONING -> "reason_"
        }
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
            // For Math, check if ANY Math chapter has been started
            // For other subjects, check if ANY chapter with the subject prefix has been started
            val hasAnyProgress = if (subject == Subject.MATHEMATICS) {
                // Math chapters: num, add, sub, mul, div, frac, len, wgt, time, money, shapes
                val mathChapterIds = listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes")
                state.chapterProgress.keys.any { it in mathChapterIds }
            } else {
                val chapterIdPrefix = getChapterIdPrefixForSubject(subject)
                state.chapterProgress.keys.any { it.startsWith(chapterIdPrefix) }
            }
            
            if (!hasAnyProgress) return false
            
            // Check if any chapter in this subject has >0% accuracy
            val hasAnyAccuracy = if (subject == Subject.MATHEMATICS) {
                val mathChapterIds = listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes")
                state.chapterAccuracy.entries
                    .filter { it.key in mathChapterIds }
                    .any { it.value.accuracyPercentage > 0 }
            } else {
                val chapterIdPrefix = getChapterIdPrefixForSubject(subject)
                state.chapterAccuracy.entries
                    .filter { it.key.startsWith(chapterIdPrefix) }
                    .any { it.value.accuracyPercentage > 0 }
            }
            
            com.nishaantech.mathwiz.util.Logger.info(
                "PlayerViewModel",
                "First Steps badge check: ${badge.id}, subject=$subject, hasAnyAccuracy=$hasAnyAccuracy"
            )
            
            return hasAnyAccuracy
        }

        // NORMAL CASE: Chapter-specific badges
        val chapter = badge.chapter ?: return false
        
        // Build the correct chapter ID based on subject
        val chapterId = if (subject == Subject.MATHEMATICS) {
            // Math chapters use custom IDs: num, add, sub, mul, div, frac, len, wgt, time, money, shapes
            val mathChapterIds = listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes")
            if (chapter in 1..mathChapterIds.size) mathChapterIds[chapter - 1] else return false
        } else {
            // Other subjects use prefix + "ch" + number
            val chapterIdPrefix = getChapterIdPrefixForSubject(subject)
            "${chapterIdPrefix}ch${chapter.toString().padStart(2, '0')}"
        }

        // Count how many distinct sets have been completed (done == true) in this chapter
        val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0

        // Must meet the minimum set count
        if (completedSetCount < badge.requiredMinSets) return false

        // Also check accuracy if a threshold is set
        if (badge.requiredAccuracy > 0) {
            val accuracy = state.chapterAccuracy[chapterId] ?: return false
            if (accuracy.accuracyPercentage < badge.requiredAccuracy) return false
        }

        com.nishaantech.mathwiz.util.Logger.info(
            "PlayerViewModel",
            "Chapter badge check: ${badge.id}, chapter=$chapterId, completedSets=$completedSetCount, accuracy=${state.chapterAccuracy[chapterId]?.accuracyPercentage ?: 0}"
        )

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
        
        if (subject == Subject.MATHEMATICS) {
            // Math chapters use custom IDs: num, add, sub, mul, div, frac, len, wgt, time, money, shapes
            val mathChapterIds = listOf("num", "add", "sub", "mul", "div", "frac", "len", "wgt", "time", "money", "shapes")
            for (chapterId in mathChapterIds.take(chapterCount)) {
                val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0
                if (completedSetCount < 2) continue
                val accuracy = state.chapterAccuracy[chapterId] ?: continue
                if (accuracy.accuracyPercentage >= badge.requiredAccuracy) {
                    completedChapters++
                }
            }
        } else {
            // Other subjects use prefix + "ch" + number
            val chapterIdPrefix = getChapterIdPrefixForSubject(subject)
            for (ch in 1..chapterCount) {
                val chapterId = "${chapterIdPrefix}ch${ch.toString().padStart(2, '0')}"
                val completedSetCount = state.chapterProgress[chapterId]?.count { it.done } ?: 0
                if (completedSetCount < 2) continue
                val accuracy = state.chapterAccuracy[chapterId] ?: continue
                if (accuracy.accuracyPercentage >= badge.requiredAccuracy) {
                    completedChapters++
                }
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


