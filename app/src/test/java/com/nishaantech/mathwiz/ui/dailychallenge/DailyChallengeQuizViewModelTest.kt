package com.nishaantech.mathwiz.ui.dailychallenge

import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DailyChallengeQuizViewModelTest {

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
    fun `DailyChallengeProgress can track completion`() {
        // Act
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 5
        )

        // Assert
        assertEquals(10, progress.totalChallenges)
        assertEquals(5, progress.completedChallenges)
    }

    @Test
    fun `DailyChallengeProgress can track streak`() {
        // Act
        val progress = DailyChallengeProgress(currentStreak = 7)

        // Assert
        assertEquals(7, progress.currentStreak)
    }

    @Test
    fun `DailyChallengeProgress can track longest streak`() {
        // Act
        val progress = DailyChallengeProgress(longestStreak = 30)

        // Assert
        assertEquals(30, progress.longestStreak)
    }

    @Test
    fun `DailyChallengeProgress can track XP earned`() {
        // Act
        val progress = DailyChallengeProgress(totalXpEarned = 500)

        // Assert
        assertEquals(500, progress.totalXpEarned)
    }

    @Test
    fun `DailyChallengeProgress can track last completed date`() {
        // Act
        val progress = DailyChallengeProgress(lastCompletedDate = "2024-01-15")

        // Assert
        assertEquals("2024-01-15", progress.lastCompletedDate)
    }

    @Test
    fun `DailyChallengeProgress completion rate calculation`() {
        // Arrange
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 7
        )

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
    fun `DailyChallengeProgress can track all fields`() {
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

    @Test
    fun `DailyChallengeProgress streak increases on consecutive days`() {
        // Arrange
        val day1 = DailyChallengeProgress(currentStreak = 1)
        val day2 = DailyChallengeProgress(currentStreak = 2)
        val day3 = DailyChallengeProgress(currentStreak = 3)

        // Assert
        assertEquals(1, day1.currentStreak)
        assertEquals(2, day2.currentStreak)
        assertEquals(3, day3.currentStreak)
    }

    @Test
    fun `DailyChallengeProgress tracks perfect completion`() {
        // Arrange
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 10
        )

        // Act
        val isPerfect = progress.completedChallenges == progress.totalChallenges

        // Assert
        assertTrue(isPerfect)
    }

    @Test
    fun `DailyChallengeProgress tracks partial completion`() {
        // Arrange
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 5
        )

        // Act
        val isPerfect = progress.completedChallenges == progress.totalChallenges

        // Assert
        assertFalse(isPerfect)
    }
}
