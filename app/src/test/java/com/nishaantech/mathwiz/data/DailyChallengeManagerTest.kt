package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DailyChallengeManagerTest {

    @Test
    fun `DailyChallengeProgress initializes with default values`() {
        // Act
        val progress = DailyChallengeProgress()

        // Assert
        assertNotNull(progress)
        assertEquals(0, progress.totalChallenges)
        assertEquals(0, progress.completedChallenges)
    }

    @Test
    fun `DailyChallengeProgress can be created with custom values`() {
        // Act
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 5,
            currentStreak = 3
        )

        // Assert
        assertNotNull(progress)
        assertEquals(10, progress.totalChallenges)
        assertEquals(5, progress.completedChallenges)
        assertEquals(3, progress.currentStreak)
    }

    @Test
    fun `DailyChallengeProgress tracks completion status`() {
        // Arrange
        val progress = DailyChallengeProgress(completedChallenges = 5)

        // Assert
        assertEquals(5, progress.completedChallenges)
    }

    @Test
    fun `DailyChallengeProgress can track multiple attempts`() {
        // Arrange
        val progress1 = DailyChallengeProgress(totalChallenges = 10, completedChallenges = 8)
        val progress2 = DailyChallengeProgress(totalChallenges = 10, completedChallenges = 9)

        // Assert
        assertEquals(8, progress1.completedChallenges)
        assertEquals(9, progress2.completedChallenges)
    }

    @Test
    fun `DailyChallengeProgress tracks current streak`() {
        // Arrange
        val progress = DailyChallengeProgress(currentStreak = 7)

        // Assert
        assertEquals(7, progress.currentStreak)
    }

    @Test
    fun `DailyChallengeProgress tracks longest streak`() {
        // Arrange
        val progress = DailyChallengeProgress(longestStreak = 30)

        // Assert
        assertEquals(30, progress.longestStreak)
    }

    @Test
    fun `DailyChallengeProgress tracks total XP earned`() {
        // Arrange
        val progress = DailyChallengeProgress(totalXpEarned = 500)

        // Assert
        assertEquals(500, progress.totalXpEarned)
    }

    @Test
    fun `DailyChallengeProgress tracks last completed date`() {
        // Arrange
        val progress = DailyChallengeProgress(lastCompletedDate = "2024-01-15")

        // Assert
        assertEquals("2024-01-15", progress.lastCompletedDate)
    }

    @Test
    fun `DailyChallengeProgress completion rate calculation`() {
        // Arrange
        val progress = DailyChallengeProgress(totalChallenges = 10, completedChallenges = 7)

        // Act
        val completionRate = if (progress.totalChallenges > 0) {
            (progress.completedChallenges * 100) / progress.totalChallenges
        } else {
            0
        }

        // Assert
        assertEquals(70, completionRate)
    }

    @Test
    fun `DailyChallengeProgress can track all fields together`() {
        // Arrange
        val progress = DailyChallengeProgress(
            totalChallenges = 30,
            completedChallenges = 25,
            currentStreak = 5,
            longestStreak = 15,
            totalXpEarned = 1000,
            lastCompletedDate = "2024-01-15"
        )

        // Assert
        assertEquals(30, progress.totalChallenges)
        assertEquals(25, progress.completedChallenges)
        assertEquals(5, progress.currentStreak)
        assertEquals(15, progress.longestStreak)
        assertEquals(1000, progress.totalXpEarned)
        assertEquals("2024-01-15", progress.lastCompletedDate)
    }
}
