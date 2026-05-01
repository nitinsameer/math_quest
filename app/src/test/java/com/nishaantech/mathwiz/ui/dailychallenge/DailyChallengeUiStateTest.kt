package com.nishaantech.mathwiz.ui.dailychallenge

import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.DailyChallengeStats
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class DailyChallengeUiStateTest {

    @Test
    fun `DailyChallengeUiState has correct default values`() {
        // Arrange & Act
        val state = DailyChallengeUiState()

        // Assert
        assertEquals(null, state.todayChallenge)
        assertNotNull(state.progress)
        assertNotNull(state.stats)
        assertFalse(state.isLoading)
        assertEquals("", state.errorMessage)
        assertFalse(state.isChallengeCompleted)
        assertEquals(0, state.currentStreak)
        assertEquals(0, state.longestStreak)
    }

    @Test
    fun `DailyChallengeUiState can be copied with updates`() {
        // Arrange
        val state = DailyChallengeUiState()

        // Act
        val updated = state.copy(
            isLoading = true,
            currentStreak = 5,
            longestStreak = 10
        )

        // Assert
        assertTrue(updated.isLoading)
        assertEquals(5, updated.currentStreak)
        assertEquals(10, updated.longestStreak)
        // Original should be unchanged
        assertFalse(state.isLoading)
        assertEquals(0, state.currentStreak)
    }

    @Test
    fun `DailyChallengeUiState tracks loading state`() {
        // Arrange & Act
        val state = DailyChallengeUiState(isLoading = true)

        // Assert
        assertTrue(state.isLoading)
    }

    @Test
    fun `DailyChallengeUiState tracks error messages`() {
        // Arrange & Act
        val state = DailyChallengeUiState(errorMessage = "Failed to load challenge")

        // Assert
        assertEquals("Failed to load challenge", state.errorMessage)
    }

    @Test
    fun `DailyChallengeUiState tracks challenge completion`() {
        // Arrange & Act
        val state = DailyChallengeUiState(isChallengeCompleted = true)

        // Assert
        assertTrue(state.isChallengeCompleted)
    }

    @Test
    fun `DailyChallengeUiState tracks current streak`() {
        // Arrange & Act
        val state = DailyChallengeUiState(currentStreak = 7)

        // Assert
        assertEquals(7, state.currentStreak)
    }

    @Test
    fun `DailyChallengeUiState tracks longest streak`() {
        // Arrange & Act
        val state = DailyChallengeUiState(longestStreak = 15)

        // Assert
        assertEquals(15, state.longestStreak)
    }

    @Test
    fun `DailyChallengeUiState tracks progress`() {
        // Arrange
        val progress = DailyChallengeProgress()

        // Act
        val state = DailyChallengeUiState(progress = progress)

        // Assert
        assertEquals(progress, state.progress)
    }

    @Test
    fun `DailyChallengeUiState tracks stats`() {
        // Arrange
        val stats = mapOf("math" to DailyChallengeStats(subject = "math"))

        // Act
        val state = DailyChallengeUiState(stats = stats)

        // Assert
        assertEquals(1, state.stats.size)
    }

    @Test
    fun `DailyChallengeUiState with all fields set`() {
        // Arrange & Act
        val state = DailyChallengeUiState(
            todayChallenge = null,
            progress = DailyChallengeProgress(),
            stats = emptyMap(),
            isLoading = false,
            errorMessage = "",
            isChallengeCompleted = true,
            currentStreak = 5,
            longestStreak = 10
        )

        // Assert
        assertEquals(null, state.todayChallenge)
        assertFalse(state.isLoading)
        assertEquals("", state.errorMessage)
        assertTrue(state.isChallengeCompleted)
        assertEquals(5, state.currentStreak)
        assertEquals(10, state.longestStreak)
    }

    @Test
    fun `DailyChallengeUiState loading then success`() {
        // Arrange
        val state1 = DailyChallengeUiState(isLoading = true)

        // Act
        val state2 = state1.copy(
            isLoading = false,
            isChallengeCompleted = false,
            currentStreak = 3
        )

        // Assert
        assertTrue(state1.isLoading)
        assertFalse(state2.isLoading)
        assertEquals(3, state2.currentStreak)
    }

    @Test
    fun `DailyChallengeUiState loading then error`() {
        // Arrange
        val state1 = DailyChallengeUiState(isLoading = true)

        // Act
        val state2 = state1.copy(
            isLoading = false,
            errorMessage = "Network error"
        )

        // Assert
        assertTrue(state1.isLoading)
        assertFalse(state2.isLoading)
        assertEquals("Network error", state2.errorMessage)
    }

    @Test
    fun `DailyChallengeUiState streak progression`() {
        // Arrange
        val state1 = DailyChallengeUiState(currentStreak = 0, longestStreak = 0)

        // Act
        val state2 = state1.copy(currentStreak = 1)
        val state3 = state2.copy(currentStreak = 2, longestStreak = 2)
        val state4 = state3.copy(currentStreak = 3, longestStreak = 3)

        // Assert
        assertEquals(0, state1.currentStreak)
        assertEquals(1, state2.currentStreak)
        assertEquals(2, state3.currentStreak)
        assertEquals(3, state4.currentStreak)
        assertEquals(3, state4.longestStreak)
    }
}
