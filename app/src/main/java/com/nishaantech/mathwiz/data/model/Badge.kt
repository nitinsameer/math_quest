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
    HINDI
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
    val requiredLevel: Int = 1,              // Minimum level to unlock
    val requiredSetCompletion: Int = 0,      // Number of sets to complete (0-100%)
    val isUnlocked: Boolean = false,         // Current unlock status
    val unlockedAt: Long? = null             // Timestamp when unlocked
)
