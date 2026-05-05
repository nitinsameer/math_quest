package com.nishaantech.mathwiz.data.model

import androidx.compose.ui.graphics.Color

enum class BadgeType {
    CHAPTER_COMPLETION,      // Complete a chapter
    SUBJECT_MASTERY,         // Complete all chapters in a subject
    LEVEL_MILESTONE,         // Reach a certain level
    STREAK_ACHIEVEMENT,      // Maintain a streak
    ACCURACY_EXPERT,         // High accuracy in a chapter
    SPEED_DEMON,             // Complete chapter quickly
    PERFECT_SCORE,           // Get 100% in a chapter
    CONSISTENCY_KING         // Complete sets regularly
}

enum class Subject {
    MATHEMATICS,
    COMPUTER,
    ENGLISH_GRAMMAR,
    ENVIRONMENTAL_STUDIES,
    GENERAL_KNOWLEDGE,
    HINDI,
    LOGICAL_REASONING
}

data class Badge(
    val id: String,                          // Unique identifier
    val name: String,                        // Badge name
    val description: String,                 // What it does
    val unlockCondition: String,             // How to unlock (shown on card)
    val type: BadgeType,                     // Type of badge
    val subject: Subject?,                   // Subject (null for global badges)
    val chapter: Int?,                       // Chapter number (null for subject/level badges)
    val icon: String,                        // Icon emoji
    val iconResId: Int,                      // Icon resource
    val color: Color,                        // Badge color
    
    // LEVEL REQUIREMENTS
    val requiredLevel: Int = 1,              // Minimum level to unlock
    
    // COMPLETION REQUIREMENTS (for chapter/subject badges)
    val requiredSetsPercentage: Int = 0,     // Percentage of sets to complete (0-100%)
    val requiredMinSets: Int = 0,            // Minimum number of sets to complete
    
    // ACCURACY REQUIREMENTS (for accuracy badges)
    val requiredAccuracy: Int = 0,           // Minimum accuracy percentage (0-100%)
    
    // STREAK REQUIREMENTS (for streak badges)
    val requiredStreak: Int = 0,             // Number of days for streak
    
    // DAILY CHALLENGE REQUIREMENTS
    val requiredDailyChallenges: Int = 0,    // Number of daily challenges to complete
    
    // LEGACY FIELD (kept for backward compatibility, will be removed)
    @Deprecated("Use requiredSetsPercentage, requiredAccuracy, or requiredStreak instead")
    val requiredSetCompletion: Int = 0,      // DEPRECATED - use specific fields above
    
    val isUnlocked: Boolean = false,         // Current unlock status
    val unlockedAt: Long? = null             // Timestamp when unlocked
)
