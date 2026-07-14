package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.Subject
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Badge Unlock Manager Tests
 * Tests badge earning conditions, timing, and edge cases
 */
class BadgeUnlockManagerTest {

    private val badgeManager = BadgeUnlockManager()

    @Test
    fun `badge unlocks when single condition met`() {
        // Arrange
        val player = PlayerState(totalXp = 1000)
        
        // Act
        val unlockedBadges = badgeManager.checkAndUnlock(player)
        
        // Assert
        assertTrue(unlockedBadges.contains("milestone_1000_xp"), "Should unlock 1000 XP milestone")
    }

    @Test
    fun `duplicate unlock prevented for already unlocked badge`() {
        // Arrange
        val player = PlayerState(
            totalXp = 1000,
            unlockedBadges = listOf("milestone_1000_xp")
        )
        
        // Act
        val result = badgeManager.checkAndUnlock(player)
        
        // Assert
        assertEquals(1, result.size, "Should not create duplicate badge unlock")
        assertTrue(result.contains("milestone_1000_xp"))
    }

    @Test
    fun `streak badge unlocks at correct threshold`() {
        // Arrange
        val player = PlayerState(streak = 7) // 7-day streak
        
        // Act
        val badges = badgeManager.checkAndUnlock(player)
        
        // Assert
        assertTrue(badges.contains("week_warrior"), "Should unlock 7-day streak badge")
    }

    @Test
    fun `perfect day badge unlocks with 100 percent accuracy`() {
        // Arrange
        val player = PlayerState(
            totalCorrect = 10,
            totalQuestions = 10,
            streak = 1
        )
        
        // Act
        val badges = badgeManager.checkAndUnlock(player)
        
        // Assert
        assertTrue(badges.contains("perfect_day"), "Should unlock perfect day badge at 100% accuracy")
    }

    @Test
    fun `multiple badges unlock simultaneously`() {
        // Arrange
        val player = PlayerState(
            totalXp = 1000,
            streak = 7,
            totalCorrect = 10,
            totalQuestions = 10,
            unlockedBadges = emptyList()
        )
        
        // Act
        val badges = badgeManager.checkAndUnlock(player)
        
        // Assert
        assertTrue(badges.size > 1, "Should unlock multiple badges at once")
        assertTrue(badges.contains("milestone_1000_xp"))
        assertTrue(badges.contains("week_warrior"))
        assertTrue(badges.contains("perfect_day"))
    }
}

/**
 * Badge Unlock Manager - Fake implementation for testing
 * In production, this would be part of the real badge system
 */
class BadgeUnlockManager {
    
    fun checkAndUnlock(player: PlayerState): List<String> {
        val newBadges = mutableListOf<String>()
        
        // XP milestones
        if (player.totalXp >= 1000 && !player.unlockedBadges.contains("milestone_1000_xp")) {
            newBadges.add("milestone_1000_xp")
        }
        
        // Streak badges
        if (player.streak >= 7 && !player.unlockedBadges.contains("week_warrior")) {
            newBadges.add("week_warrior")
        }
        
        // Perfect day (100% accuracy)
        if (player.totalQuestions > 0 && 
            player.totalCorrect == player.totalQuestions &&
            !player.unlockedBadges.contains("perfect_day")) {
            newBadges.add("perfect_day")
        }
        
        return newBadges
    }
}
