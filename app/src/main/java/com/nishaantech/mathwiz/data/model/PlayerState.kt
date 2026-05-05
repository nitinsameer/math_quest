package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable
import java.util.Calendar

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
        val today = streakDateKey()
        if (lastPlayDate == today) return this to false
        val newStreak = if (lastPlayDate == streakYesterdayKey()) streak + 1 else 1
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

        // Update chapter accuracy tracking with weak area detection
        val currentAccuracy = chapterAccuracy[chapterId] ?: ChapterAccuracy()
        val newTotalCorrect = currentAccuracy.totalCorrect + correct
        val newTotalQuestions = currentAccuracy.totalQuestions + 10
        val newAccuracyPct = (newTotalCorrect * 100) / newTotalQuestions
        
        // Apply weak area detection rules:
        // IF accuracy < 60% → mark as weak
        // IF accuracy > 70% → remove from weak list
        val shouldMarkWeak = newAccuracyPct < 60 && newTotalQuestions >= 10
        val shouldRemoveWeak = newAccuracyPct > 70
        
        val updatedAccuracy = currentAccuracy.copy(
            totalCorrect = newTotalCorrect,
            totalQuestions = newTotalQuestions,
            lastScore = score,
            totalAttempts = currentAccuracy.totalAttempts + 1,
            markedAsWeak = when {
                shouldRemoveWeak -> false // Remove from weak list
                shouldMarkWeak -> true    // Mark as weak
                else -> currentAccuracy.markedAsWeak // Keep current status
            }
        )

        return copy(
            // XP reward = improvement over personal best (first attempt awards full score)
            totalXp         = totalXp + maxOf(0, score - prevBest),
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
}

internal fun streakDateKey(): String {
    val c = Calendar.getInstance()
    return "${c.get(Calendar.YEAR)}-${c.get(Calendar.MONTH)}-${c.get(Calendar.DAY_OF_MONTH)}"
}

internal fun streakYesterdayKey(): String {
    val c = Calendar.getInstance()
    c.add(Calendar.DAY_OF_MONTH, -1)
    return "${c.get(Calendar.YEAR)}-${c.get(Calendar.MONTH)}-${c.get(Calendar.DAY_OF_MONTH)}"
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
     */
    val accuracyPercentage: Int get() =
        if (totalQuestions > 0) (totalCorrect * 100) / totalQuestions else 0
    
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
     */
    val shouldBeMarkedWeak: Boolean get() = 
        accuracyPercentage < 60 && totalQuestions >= 10
    
    /**
     * Check if this should be removed from weak list
     * Rule: accuracy > 70% (improved)
     */
    val shouldBeRemovedFromWeak: Boolean get() = 
        accuracyPercentage > 70
    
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
