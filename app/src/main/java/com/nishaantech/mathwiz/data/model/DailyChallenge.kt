package com.nishaantech.mathwiz.data.model

import kotlinx.serialization.Serializable
import java.time.LocalDate

/**
 * Represents a single question in the daily challenge
 */
@Serializable
data class DailyChallengeQuestion(
    val question: String,
    val correctAnswer: String,
    val options: List<String>,
    val hints: List<String> = emptyList(),
    val subject: String,        // Track which subject this question is from
    val chapterId: String,      // Track which chapter this question is from
    val userAnswer: String = "", // Store user's answer for review
)

/**
 * Represents a daily challenge with mixed questions from all subjects
 */
@Serializable
data class DailyChallenge(
    val id: String,                    // Unique ID: "challenge_${date}"
    val date: String,                  // Date in format: yyyy-MM-dd
    val questions: List<DailyChallengeQuestion> = emptyList(), // Mixed questions
    val questionCount: Int = 10,       // Number of questions (default 10)
    val isCompleted: Boolean = false,  // Whether user completed it
    val score: Int = 0,                // Score if completed (0-100)
    val correctAnswers: Int = 0,       // Number of correct answers
    val xpReward: Int = 100,           // XP reward for completing (increased from 50)
    val createdAt: Long = System.currentTimeMillis(),
)

/**
 * Daily challenge progress tracking
 */
@Serializable
data class DailyChallengeProgress(
    val totalChallenges: Int = 0,      // Total challenges generated
    val completedChallenges: Int = 0,  // Challenges completed
    val currentStreak: Int = 0,        // Consecutive days completed
    val longestStreak: Int = 0,        // Longest streak ever
    val totalXpEarned: Int = 0,        // Total XP from challenges
    val lastCompletedDate: String = "", // Last date challenge was completed
)

/**
 * Daily challenge statistics
 */
@Serializable
data class DailyChallengeStats(
    val subject: String,
    val completedCount: Int = 0,
    val totalAttempts: Int = 0,
    val averageScore: Float = 0f,
    val lastAttemptDate: String = "",
)
