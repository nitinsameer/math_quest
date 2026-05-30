package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.PlayerState
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class PlayerRepositoryTest {

    @Test
    fun `PlayerState initializes with default values`() {
        // Act
        val playerState = PlayerState()

        // Assert
        assertNotNull(playerState)
        assertEquals(0, playerState.totalXp)
        assertEquals(1, playerState.level)
    }

    @Test
    fun `PlayerState can store player name`() {
        // Act
        val playerState = PlayerState(playerName = "TestPlayer")

        // Assert
        assertEquals("TestPlayer", playerState.playerName)
    }

    @Test
    fun `PlayerState can store XP`() {
        // Act
        val playerState = PlayerState(totalXp = 500)

        // Assert
        assertEquals(500, playerState.totalXp)
    }

    @Test
    fun `PlayerState can store unlocked badges`() {
        // Act
        val playerState = PlayerState(
            unlockedBadges = listOf("badge1", "badge2", "badge3")
        )

        // Assert
        assertEquals(3, playerState.unlockedBadges.size)
        assertTrue(playerState.unlockedBadges.contains("badge1"))
    }

    @Test
    fun `PlayerState can track timed mode`() {
        // Act
        val playerState = PlayerState(timedModeEnabled = true)

        // Assert
        assertTrue(playerState.timedModeEnabled)
    }

    @Test
    fun `PlayerState can be copied with modifications`() {
        // Arrange
        val original = PlayerState(
            playerName = "Player1",
            totalXp = 100
        )

        // Act
        val modified = original.copy(totalXp = 200)

        // Assert
        assertEquals("Player1", modified.playerName)
        assertEquals(200, modified.totalXp)
    }

    @Test
    fun `PlayerState preserves all fields on copy`() {
        // Arrange
        val original = PlayerState(
            playerName = "TestPlayer",
            totalXp = 500,
            unlockedBadges = listOf("badge1"),
            timedModeEnabled = true
        )

        // Act
        val copy = original.copy()

        // Assert
        assertEquals(original.playerName, copy.playerName)
        assertEquals(original.totalXp, copy.totalXp)
        assertEquals(original.unlockedBadges, copy.unlockedBadges)
        assertEquals(original.timedModeEnabled, copy.timedModeEnabled)
    }

    @Test
    fun `PlayerState can track streak`() {
        // Act
        val playerState = PlayerState(streak = 7)

        // Assert
        assertEquals(7, playerState.streak)
    }

    @Test
    fun `PlayerState can track last play date`() {
        // Act
        val playerState = PlayerState(lastPlayDate = "2024-01-15")

        // Assert
        assertEquals("2024-01-15", playerState.lastPlayDate)
    }

    @Test
    fun `PlayerState can track multiple badge unlocks`() {
        // Arrange
        val badges = listOf(
            "first_steps",
            "quiz_master",
            "daily_warrior",
            "perfect_day",
            "unstoppable"
        )

        // Act
        val playerState = PlayerState(unlockedBadges = badges)

        // Assert
        assertEquals(5, playerState.unlockedBadges.size)
        assertTrue(playerState.unlockedBadges.contains("quiz_master"))
    }

    @Test
    fun `PlayerState can track player emoji`() {
        // Act
        val playerState = PlayerState(playerEmoji = "🐯")

        // Assert
        assertEquals("🐯", playerState.playerEmoji)
    }

    @Test
    fun `PlayerState tracks total correct answers`() {
        // Act
        val playerState = PlayerState(totalCorrect = 150)

        // Assert
        assertEquals(150, playerState.totalCorrect)
    }

    @Test
    fun `PlayerState tracks total questions`() {
        // Act
        val playerState = PlayerState(totalQuestions = 200)

        // Assert
        assertEquals(200, playerState.totalQuestions)
    }

    @Test
    fun `PlayerState calculates overall percentage`() {
        // Act
        val playerState = PlayerState(totalCorrect = 75, totalQuestions = 100)

        // Assert
        assertEquals(75, playerState.overallPct)
    }

    @Test
    fun `PlayerState tracks longest streak`() {
        // Act
        val playerState = PlayerState(longestStreak = 30)

        // Assert
        assertEquals(30, playerState.longestStreak)
    }

    @Test
    fun `PlayerState tracks total sets`() {
        // Act
        val playerState = PlayerState(totalSets = 50)

        // Assert
        assertEquals(50, playerState.totalSets)
    }
}
