package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.QuizLevel

/**
 * Manages adaptive difficulty recommendations based on player performance
 * 
 * Adaptive Difficulty Rules:
 * - IF accuracy < 50 → BEGINNER
 * - IF accuracy between 50–80 → INTERMEDIATE
 * - IF accuracy > 80 → PRO
 * 
 * Weak Area Detection Rules:
 * - IF accuracy < 60% → mark topic as weak
 * - IF accuracy improves > 70% → remove from weak list
 * - IF weak topic exists → prioritize that topic
 * - ELSE → continue normal flow
 */
object AdaptiveDifficultyManager {
    
    /**
     * Get recommended quiz level for a chapter based on player's accuracy
     */
    fun getRecommendedLevel(playerState: PlayerState, chapterId: String): QuizLevel {
        val accuracy = playerState.chapterAccuracy[chapterId]
        
        // If no data yet, start with BEGINNER
        if (accuracy == null || accuracy.totalQuestions == 0) {
            return QuizLevel.BEGINNER
        }
        
        val accuracyPct = accuracy.accuracyPercentage
        
        return when {
            accuracyPct < 50 -> QuizLevel.BEGINNER
            accuracyPct in 50..80 -> QuizLevel.INTERMEDIATE
            accuracyPct > 80 -> QuizLevel.PRO
            else -> QuizLevel.BEGINNER
        }
    }
    
    /**
     * Get recommended level as string
     */
    fun getRecommendedLevelString(playerState: PlayerState, chapterId: String): String {
        return getRecommendedLevel(playerState, chapterId).name
    }
    
    /**
     * Get all weak topics (chapters with accuracy < 60%)
     * Returns list of (chapterId, accuracyPercentage) sorted by accuracy (lowest first)
     * 
     * Weak Area Detection:
     * - Accuracy < 60% → marked as weak
     * - Accuracy > 70% → removed from weak list
     */
    fun getWeakTopics(playerState: PlayerState): List<Pair<String, Int>> {
        return playerState.chapterAccuracy
            .filter { it.value.isWeakTopic }
            .map { it.key to it.value.accuracyPercentage }
            .sortedBy { it.second }
    }
    
    /**
     * Check if a chapter should be prioritized (is a weak topic)
     * Weak topic criteria: accuracy < 60% and at least 10 questions attempted
     */
    fun shouldPrioritizeChapter(playerState: PlayerState, chapterId: String): Boolean {
        return playerState.chapterAccuracy[chapterId]?.isWeakTopic ?: false
    }
    
    /**
     * Check if a chapter has improved and should be removed from weak list
     * Improvement criteria: accuracy > 70%
     */
    fun hasImproved(playerState: PlayerState, chapterId: String): Boolean {
        return playerState.chapterAccuracy[chapterId]?.shouldBeRemovedFromWeak ?: false
    }
    
    /**
     * Get weak area status for a chapter
     */
    fun getWeakAreaStatus(playerState: PlayerState, chapterId: String): WeakAreaStatus {
        val accuracy = playerState.chapterAccuracy[chapterId]
        
        if (accuracy == null || accuracy.totalQuestions < 10) {
            return WeakAreaStatus.INSUFFICIENT_DATA
        }
        
        val accuracyPct = accuracy.accuracyPercentage
        
        return when {
            accuracyPct < 60 -> WeakAreaStatus.WEAK
            accuracyPct < 70 -> WeakAreaStatus.IMPROVING
            accuracyPct < 85 -> WeakAreaStatus.GOOD
            else -> WeakAreaStatus.MASTERED
        }
    }
    
    /**
     * Get next recommended chapter to practice
     * Priority: weak topics first, then continue normal flow
     */
    fun getNextRecommendedChapter(
        playerState: PlayerState,
        allChapterIds: List<String>
    ): String? {
        // First, check for weak topics
        val weakTopics = getWeakTopics(playerState)
        if (weakTopics.isNotEmpty()) {
            return weakTopics.first().first
        }
        
        // Otherwise, find first incomplete chapter
        return allChapterIds.firstOrNull { chapterId ->
            val progress = playerState.chapterProgress[chapterId]
            progress == null || progress.any { !it.done }
        }
    }
    
    /**
     * Get sets filtered by recommended difficulty level
     * Returns indices of sets that match the recommended level
     */
    fun getRecommendedSets(
        playerState: PlayerState,
        chapterId: String,
        allSetsCount: Int
    ): List<Int> {
        val recommendedLevel = getRecommendedLevel(playerState, chapterId)
        
        // Assuming sets are organized as:
        // Sets 1-2: BEGINNER
        // Sets 3-4: INTERMEDIATE  
        // Sets 5-6: PRO
        // (This may vary based on your actual data structure)
        
        return when (recommendedLevel) {
            QuizLevel.BEGINNER -> listOf(0, 1) // First 2 sets
            QuizLevel.INTERMEDIATE -> listOf(2, 3) // Middle 2 sets
            QuizLevel.PRO -> listOf(4, 5) // Last 2 sets
        }.filter { it < allSetsCount }
    }
    
    /**
     * Get difficulty badge/indicator for UI
     */
    fun getDifficultyBadge(playerState: PlayerState, chapterId: String): String {
        val level = getRecommendedLevel(playerState, chapterId)
        return when (level) {
            QuizLevel.BEGINNER -> "🟢 Beginner"
            QuizLevel.INTERMEDIATE -> "🟡 Intermediate"
            QuizLevel.PRO -> "🔴 Pro"
        }
    }
    
    /**
     * Get accuracy color for UI (red for weak, yellow for medium, green for strong)
     */
    fun getAccuracyColor(accuracyPercentage: Int): Long {
        return when {
            accuracyPercentage < 50 -> 0xFFEF4444L // Red
            accuracyPercentage < 80 -> 0xFFF59E0BL // Yellow
            else -> 0xFF10B981L // Green
        }
    }
    
    /**
     * Get performance message based on accuracy
     * Updated thresholds: < 60% weak, > 70% improved
     */
    fun getPerformanceMessage(accuracyPercentage: Int): String {
        return when {
            accuracyPercentage < 40 -> "Keep practicing! You'll improve with time. 💪"
            accuracyPercentage < 60 -> "Good effort! This topic needs more practice. 📚"
            accuracyPercentage < 70 -> "Nice work! You're improving steadily. 📈"
            accuracyPercentage < 85 -> "Great job! You're doing really well. ⭐"
            else -> "Excellent! You've mastered this topic! 🌟"
        }
    }
    
    /**
     * Get detailed status message with improvement tracking
     */
    fun getDetailedStatusMessage(playerState: PlayerState, chapterId: String): String {
        val accuracy = playerState.chapterAccuracy[chapterId]
        
        if (accuracy == null || accuracy.totalQuestions == 0) {
            return "Start practicing to track your progress!"
        }
        
        val accuracyPct = accuracy.accuracyPercentage
        val attempts = accuracy.totalAttempts
        
        return when {
            accuracyPct < 60 -> "⚠️ Weak area detected. Practice more to improve! (${attempts} attempts)"
            accuracyPct < 70 -> "📈 You're improving! Keep going to master this topic. (${attempts} attempts)"
            accuracyPct < 85 -> "✅ Good progress! You're on the right track. (${attempts} attempts)"
            else -> "🌟 Excellent! You've mastered this topic! (${attempts} attempts)"
        }
    }
}

/**
 * Enum representing weak area status
 */
enum class WeakAreaStatus {
    INSUFFICIENT_DATA,  // Less than 10 questions attempted
    WEAK,              // Accuracy < 60%
    IMPROVING,         // Accuracy 60-70%
    GOOD,              // Accuracy 70-85%
    MASTERED           // Accuracy > 85%
}
