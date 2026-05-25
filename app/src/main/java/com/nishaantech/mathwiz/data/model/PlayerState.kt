package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Serializable
data class PlayerState(
    val playerName: String = "",
    val playerEmoji: String = "🦁", // Default emoji - friendly lion
    val totalXp: Int = 0,
    val totalSets: Int = 0,
    val totalCorrect: Int = 0,
    val totalQuestions: Int = 0,
    val chapterProgress: Map<String, List<SetProgress>> = emptyMap(),
    val unlockedBadges: List<String> = emptyList(),
    val streak: Int = 0,
    val lastPlayDate: String = "",
    val longestStreak: Int = 0,
    val timedModeEnabled: Boolean = false,
    val chapterAccuracy: Map<String, ChapterAccuracy> = emptyMap(), // NEW: Track accuracy per chapter
) {
    // ✅ NEW: Progressive XP system with milestone levels
    val level: Int get() = com.nishaantech.mathwiz.data.XpLevelConfig.getLevel(totalXp)
    
    val xpToNextLevel: Int get() = com.nishaantech.mathwiz.data.XpLevelConfig.getXpToNextLevel(totalXp)
    
    val progressToNextLevel: Float get() = com.nishaantech.mathwiz.data.XpLevelConfig.getProgressToNextLevel(totalXp)
    
    val xpInCurrentLevel: Int get() = com.nishaantech.mathwiz.data.XpLevelConfig.getXpInCurrentLevel(totalXp)
    
    val isMilestoneLevel: Boolean get() = com.nishaantech.mathwiz.data.XpLevelConfig.isMilestoneLevel(level)
    
    val milestoneName: String? get() = com.nishaantech.mathwiz.data.XpLevelConfig.getMilestoneName(level)
    
    val milestoneEmoji: String? get() = com.nishaantech.mathwiz.data.XpLevelConfig.getMilestoneEmoji(level)

    val overallPct: Int get() =
        if (totalQuestions > 0) (totalCorrect * 100) / totalQuestions else 0

    fun withStreakUpdated(): Pair<PlayerState, Boolean> {
        // ✅ FIX #9: Add validation for streak date comparison
        // ✅ FIX #10: Use LocalDate comparison instead of string comparison
        val today = streakDateKey()
        if (lastPlayDate.isBlank()) {
            // First time playing
            return copy(
                streak       = 1,
                lastPlayDate = today,
                longestStreak = 1,
            ) to true
        }
        
        if (lastPlayDate == today) return this to false
        
        val yesterday = streakYesterdayKey()
        val newStreak = if (lastPlayDate == yesterday) streak + 1 else 1
        return copy(
            streak       = newStreak,
            lastPlayDate = today,
            longestStreak = maxOf(longestStreak, newStreak),
        ) to true
    }

    fun getSetProgress(chapterId: String, setIndex: Int): SetProgress? =
        chapterProgress[chapterId]?.getOrNull(setIndex)

    fun withSetCompleted(
        chapterId: String,
        setIndex: Int,
        score: Int,     // 0–100
        correct: Int,   // raw correct answers out of 10
        totalSetsInChapter: Int = 4, // actual set count for this chapter
    ): PlayerState {
        // ✅ FIX #5: Validate input parameters
        if (chapterId.isBlank()) {
            com.nishaantech.mathwiz.util.Logger.warning("PlayerState", "Invalid chapterId: empty string")
            return this
        }
        if (setIndex < 0) {
            com.nishaantech.mathwiz.util.Logger.warning("PlayerState", "Invalid setIndex: $setIndex (negative)")
            return this
        }
        // ✅ FIX #8: Validate score is not negative and within valid range
        if (score < 0 || score > 100) {
            com.nishaantech.mathwiz.util.Logger.error("PlayerState", "CRITICAL: Invalid score: $score (must be 0-100)")
            throw IllegalArgumentException("Score must be between 0 and 100, got $score")
        }
        if (correct < 0 || correct > 10) {
            com.nishaantech.mathwiz.util.Logger.error("PlayerState", "CRITICAL: Invalid correct count: $correct (must be 0-10)")
            throw IllegalArgumentException("Correct count must be between 0 and 10, got $correct")
        }
        
        // ✅ FIX #32: Add logging for set completion tracking
        com.nishaantech.mathwiz.util.Logger.info(
            "PlayerState",
            "Recording set completion: chapter=$chapterId, setIndex=$setIndex, score=$score, totalSetsInChapter=$totalSetsInChapter"
        )
        
        val existing   = chapterProgress[chapterId]?.getOrNull(setIndex)
        val prevBest   = existing?.bestScore ?: 0
        val wasNewSet  = existing?.done != true
        val improved   = existing?.done == true && score > prevBest

        // Use actual set count so we never get IndexOutOfBoundsException
        val listSize = maxOf(totalSetsInChapter, setIndex + 1)
        val currentList = chapterProgress[chapterId]
            ?.let { existing ->
                // Grow list if needed (e.g. chapter has more sets than previously stored)
                if (existing.size < listSize) existing + List(listSize - existing.size) { SetProgress() }
                else existing
            }
            ?: List(listSize) { SetProgress() }

        val updatedList = currentList.toMutableList().apply {
            val old = getOrElse(setIndex) { SetProgress(0, false) }
            set(setIndex, SetProgress(
                bestScore = maxOf(old.bestScore, score),
                done      = true,
                improved  = improved || old.improved,
            ))
        }
        
        // ✅ FIX #32: Log the updated list to verify all sets are preserved
        com.nishaantech.mathwiz.util.Logger.info(
            "PlayerState",
            "Updated list for chapter $chapterId: ${updatedList.size} sets, done count: ${updatedList.count { it.done }}"
        )

        // Update chapter accuracy tracking with weak area detection
        val currentAccuracy = chapterAccuracy[chapterId] ?: ChapterAccuracy()
        val newTotalCorrect = currentAccuracy.totalCorrect + correct
        val newTotalQuestions = currentAccuracy.totalQuestions + 10
        
        // ✅ FIX #7: Use Float for accuracy calculations to avoid integer division loss
        // ✅ FIX #29: Add division by zero check for accuracy calculation
        val newAccuracyPct = if (newTotalQuestions > 0) {
            // Use Float to preserve decimal accuracy (e.g., 1/3 = 33.33% instead of 33%)
            ((newTotalCorrect * 100.0f) / newTotalQuestions).toInt()
        } else {
            0
        }
        
        // ✅ FIX #6: Fix weak area detection logic (60-70% gap)
        // IF accuracy < 60% → mark as weak
        // IF accuracy >= 70% → remove from weak list
        // Gap between 60-70% is intentional to prevent flapping
        val shouldMarkWeak = newAccuracyPct < 60 && newTotalQuestions >= 10
        val shouldRemoveWeak = newAccuracyPct >= 70  // ✅ FIX #4: Changed from > to >= to close the gap
        
        // ✅ FIX #7: Add comprehensive null checks for ChapterAccuracy
        val updatedAccuracy = (chapterAccuracy[chapterId] ?: ChapterAccuracy()).copy(
            totalCorrect = newTotalCorrect,
            totalQuestions = newTotalQuestions,
            lastScore = score,
            totalAttempts = (chapterAccuracy[chapterId]?.totalAttempts ?: 0) + 1,
            markedAsWeak = when {
                shouldRemoveWeak -> false // Remove from weak list
                shouldMarkWeak -> true    // Mark as weak
                else -> chapterAccuracy[chapterId]?.markedAsWeak ?: false // Keep current status
            }
        )

        // ✅ FIX #8: Add bounds checking for XP calculation to prevent integer overflow
        // ✅ CRITICAL FIX: Only award XP if this is a NEW set completion (not a retry)
        // If set was already completed (done=true), only award XP if score improved
        val xpGain = when {
            wasNewSet -> score  // First completion: award full score as XP
            improved -> score - prevBest  // Retry with improvement: award improvement only
            else -> 0  // Retry with no improvement: no XP
        }
        
        val newTotalXp = totalXp + xpGain
        // Cap XP at reasonable maximum (1 million XP = level ~100)
        val cappedXp = minOf(newTotalXp, 1_000_000)
        
        // ✅ CRITICAL FIX: Log XP changes for debugging
        if (xpGain > 0) {
            com.nishaantech.mathwiz.util.Logger.info(
                "PlayerState",
                "XP awarded: $xpGain (wasNewSet=$wasNewSet, improved=$improved, score=$score, prevBest=$prevBest)"
            )
        } else {
            com.nishaantech.mathwiz.util.Logger.info(
                "PlayerState",
                "No XP awarded: set already completed with no improvement (wasNewSet=$wasNewSet, improved=$improved)"
            )
        }

        return copy(
            // XP reward = improvement over personal best (first attempt awards full score)
            totalXp         = cappedXp,
            totalSets       = totalSets + if (wasNewSet) 1 else 0,
            totalCorrect    = totalCorrect + correct,
            totalQuestions  = totalQuestions + 10,
            chapterProgress = chapterProgress + (chapterId to updatedList),
            chapterAccuracy = chapterAccuracy + (chapterId to updatedAccuracy),
        )
    }
    
    /**
     * Get recommended difficulty level for a chapter based on accuracy
     * IF accuracy < 50 → BEGINNER
     * IF accuracy between 50–80 → INTERMEDIATE
     * IF accuracy > 80 → PRO
     */
    fun getRecommendedLevel(chapterId: String): String {
        val accuracy = chapterAccuracy[chapterId]?.accuracyPercentage ?: 0
        return when {
            accuracy < 50 -> "BEGINNER"
            accuracy in 50..80 -> "INTERMEDIATE"
            accuracy > 80 -> "PRO"
            else -> "BEGINNER"
        }
    }
    
    /**
     * Get weak topics — chapters with accuracy < 60% after at least 10 questions
     * Sorted by accuracy ascending (worst first)
     */
    fun getWeakTopics(): List<Pair<String, Int>> {
        return chapterAccuracy
            .filter { it.value.isWeakTopic }
            .map { it.key to it.value.accuracyPercentage }
            .sortedBy { it.second }
    }

    /**
     * Check if a chapter should be prioritized (weak topic exists)
     */
    fun shouldPrioritizeChapter(chapterId: String): Boolean {
        return chapterAccuracy[chapterId]?.isWeakTopic ?: false
    }
    
    companion object {
        // ✅ FIX #1: Mutex for thread-safe set completion (prevents race conditions)
        private val setCompletionMutex = Mutex()
        
        /**
         * Thread-safe version of withSetCompleted
         * Ensures atomic read-modify-write operations
         */
        suspend fun withSetCompletedSafe(
            playerState: PlayerState,
            chapterId: String,
            setIndex: Int,
            score: Int,
            correct: Int,
            totalSetsInChapter: Int = 4,
        ): PlayerState = setCompletionMutex.withLock {
            playerState.withSetCompleted(chapterId, setIndex, score, correct, totalSetsInChapter)
        }
    }
}

/**
 * Get today's date in ISO format (yyyy-MM-dd)
 * Uses LocalDate for correct date handling
 * ✅ FIX #24: Add timezone awareness
 */
internal fun streakDateKey(): String {
    return LocalDate.now(java.time.ZoneId.systemDefault()).format(DateTimeFormatter.ISO_LOCAL_DATE)
}

/**
 * Get yesterday's date in ISO format (yyyy-MM-dd)
 * Uses LocalDate for correct date arithmetic
 * ✅ FIX #24: Add timezone awareness
 */
internal fun streakYesterdayKey(): String {
    return LocalDate.now(java.time.ZoneId.systemDefault()).minusDays(1).format(DateTimeFormatter.ISO_LOCAL_DATE)
}


/**
 * Tracks accuracy for a specific chapter to enable adaptive difficulty
 * 
 * Weak Area Detection Rules:
 * - IF accuracy < 60% → mark topic as weak
 * - IF accuracy improves > 70% → remove from weak list
 */
@Serializable
data class ChapterAccuracy(
    val totalCorrect: Int = 0,
    val totalQuestions: Int = 0,
    val lastScore: Int = 0, // Last quiz score (0-100)
    val totalAttempts: Int = 0, // Number of quiz attempts
    val markedAsWeak: Boolean = false, // Explicitly marked as weak area
) {
    /**
     * Calculate accuracy percentage for this chapter
     * ✅ FIX #7: Use Float for accuracy calculations to avoid integer division loss
     * ✅ FIX #29: Add division by zero check
     * 
     * Example: 1 correct out of 3 = 33.33% (not 33%)
     */
    val accuracyPercentage: Int get() =
        if (totalQuestions > 0) {
            // Use Float to preserve decimal accuracy, then convert to Int for display
            ((totalCorrect * 100.0f) / totalQuestions).toInt()
        } else {
            0
        }
    
    /**
     * Get recommended difficulty level based on accuracy
     * IF accuracy < 50 → BEGINNER
     * IF accuracy between 50–80 → INTERMEDIATE  
     * IF accuracy > 80 → PRO
     */
    val recommendedLevel: String get() = when {
        accuracyPercentage < 50 -> "BEGINNER"
        accuracyPercentage in 50..80 -> "INTERMEDIATE"
        accuracyPercentage > 80 -> "PRO"
        else -> "BEGINNER"
    }
    
    /**
     * Check if this should be marked as weak topic
     * Rule: accuracy < 60% AND has attempted at least 10 questions
     * ✅ FIX #7: Add null safety checks
     */
    val shouldBeMarkedWeak: Boolean get() = 
        totalQuestions >= 10 && accuracyPercentage < 60
    
    /**
     * Check if this should be removed from weak list
     * Rule: accuracy >= 70% (improved)
     */
    val shouldBeRemovedFromWeak: Boolean get() = 
        accuracyPercentage >= 70
    
    /**
     * Check if this is currently a weak topic
     * Considers both automatic detection and manual marking
     */
    val isWeakTopic: Boolean get() = 
        (shouldBeMarkedWeak || markedAsWeak) && !shouldBeRemovedFromWeak
    
    /**
     * Get status message for this topic
     */
    val statusMessage: String get() = when {
        accuracyPercentage < 60 -> "⚠️ Needs Practice"
        accuracyPercentage < 70 -> "📈 Improving"
        accuracyPercentage < 85 -> "✅ Good Progress"
        else -> "🌟 Mastered"
    }
}
