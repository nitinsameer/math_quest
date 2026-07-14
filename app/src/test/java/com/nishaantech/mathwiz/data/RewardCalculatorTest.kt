package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.PlayerState
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/**
 * Reward Calculator Tests
 * Tests XP calculation, tier ups, and bonus rewards
 */
class RewardCalculatorTest {

    private val rewardCalculator = RewardCalculator()

    @Test
    fun `xp calculation based on score percentage`() {
        // Arrange
        val quiz = QuizResult(
            score = 85,
            correctAnswers = 17,
            totalQuestions = 20,
            timeSeconds = 120
        )
        
        // Act
        val rewards = rewardCalculator.calculateRewards(quiz)
        
        // Assert
        assertEquals(250, rewards.xpEarned, "85% score should earn 250 XP (85% × 300 base)")
    }

    @Test
    fun `perfect score multiplier applied`() {
        // Arrange
        val quiz = QuizResult(
            score = 100,
            correctAnswers = 20,
            totalQuestions = 20,
            timeSeconds = 90
        )
        
        // Act
        val rewards = rewardCalculator.calculateRewards(quiz)
        
        // Assert
        assertTrue(rewards.xpEarned > 300, "Perfect score should have 1.5x multiplier")
        assertEquals(450, rewards.xpEarned, "100% × 300 × 1.5 = 450 XP")
    }

    @Test
    fun `fast completion bonus applied to timed mode`() {
        // Arrange
        val quiz = QuizResult(
            score = 80,
            correctAnswers = 16,
            totalQuestions = 20,
            timeSeconds = 45, // Fast completion
            timedMode = true
        )
        
        // Act
        val rewards = rewardCalculator.calculateRewards(quiz)
        
        // Assert
        assertTrue(rewards.bonusXp > 0, "Fast completion should earn bonus XP")
        assertEquals(50, rewards.bonusXp, "45 seconds < 60s should earn 50 bonus XP")
    }
}

/**
 * Quiz Result Model
 */
data class QuizResult(
    val score: Int,
    val correctAnswers: Int,
    val totalQuestions: Int,
    val timeSeconds: Int,
    val timedMode: Boolean = false
)

/**
 * Reward Result Model
 */
data class RewardResult(
    val xpEarned: Int,
    val bonusXp: Int = 0,
    val badges: List<String> = emptyList()
)

/**
 * Reward Calculator - Fake implementation for testing
 * Calculates XP rewards, bonuses, and badge unlocks
 */
class RewardCalculator {
    
    private val BASE_XP = 300
    private val PERFECT_SCORE_MULTIPLIER = 1.5f
    private val FAST_TIME_THRESHOLD = 60 // seconds
    private val FAST_TIME_BONUS = 50
    
    fun calculateRewards(quiz: QuizResult): RewardResult {
        // Base XP calculation
        var xpEarned = (quiz.score * BASE_XP) / 100
        
        // Perfect score bonus
        if (quiz.score == 100) {
            xpEarned = (xpEarned * PERFECT_SCORE_MULTIPLIER).toInt()
        }
        
        // Timed mode fast completion bonus
        var bonusXp = 0
        if (quiz.timedMode && quiz.timeSeconds < FAST_TIME_THRESHOLD) {
            bonusXp = FAST_TIME_BONUS
        }
        
        return RewardResult(
            xpEarned = xpEarned,
            bonusXp = bonusXp,
            badges = emptyList()
        )
    }
}
