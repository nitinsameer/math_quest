package com.nishaantech.mathwiz.ui.dailychallenge

import com.nishaantech.mathwiz.data.model.DailyChallenge
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNull
import kotlin.test.assertTrue

class DailyChallengeQuizUiStateTest {

    @Test
    fun `DailyChallengeQuizUiState has correct default values`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState()

        // Assert
        assertNull(state.challenge)
        assertEquals(0, state.currentQuestionIndex)
        assertEquals(0, state.userAnswers.size)
        assertTrue(state.isLoading)
        assertEquals("", state.errorMessage)
        assertFalse(state.isCompleted)
    }

    @Test
    fun `DailyChallengeQuizUiState can be copied with updates`() {
        // Arrange
        val state = DailyChallengeQuizUiState()

        // Act
        val updated = state.copy(
            currentQuestionIndex = 1,
            isLoading = false,
            userAnswers = listOf("A", "B", "C")
        )

        // Assert
        assertEquals(1, updated.currentQuestionIndex)
        assertFalse(updated.isLoading)
        assertEquals(3, updated.userAnswers.size)
        // Original should be unchanged
        assertEquals(0, state.currentQuestionIndex)
        assertTrue(state.isLoading)
    }

    @Test
    fun `DailyChallengeQuizUiState tracks current question index`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState(currentQuestionIndex = 3)

        // Assert
        assertEquals(3, state.currentQuestionIndex)
    }

    @Test
    fun `DailyChallengeQuizUiState tracks user answers`() {
        // Arrange
        val answers = listOf("A", "B", "C", "D")

        // Act
        val state = DailyChallengeQuizUiState(userAnswers = answers)

        // Assert
        assertEquals(4, state.userAnswers.size)
        assertEquals("A", state.userAnswers[0])
        assertEquals("D", state.userAnswers[3])
    }

    @Test
    fun `DailyChallengeQuizUiState tracks loading state`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState(isLoading = false)

        // Assert
        assertFalse(state.isLoading)
    }

    @Test
    fun `DailyChallengeQuizUiState tracks error messages`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState(errorMessage = "Failed to load challenge")

        // Assert
        assertEquals("Failed to load challenge", state.errorMessage)
    }

    @Test
    fun `DailyChallengeQuizUiState tracks completion`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState(isCompleted = true)

        // Assert
        assertTrue(state.isCompleted)
    }

    @Test
    fun `DailyChallengeQuizUiState with all fields set`() {
        // Arrange & Act
        val state = DailyChallengeQuizUiState(
            challenge = null,
            currentQuestionIndex = 2,
            userAnswers = listOf("A", "B", "C"),
            isLoading = false,
            errorMessage = "",
            isCompleted = false
        )

        // Assert
        assertNull(state.challenge)
        assertEquals(2, state.currentQuestionIndex)
        assertEquals(3, state.userAnswers.size)
        assertFalse(state.isLoading)
        assertEquals("", state.errorMessage)
        assertFalse(state.isCompleted)
    }

    @Test
    fun `DailyChallengeQuizUiState loading then success`() {
        // Arrange
        val state1 = DailyChallengeQuizUiState(isLoading = true)

        // Act
        val state2 = state1.copy(
            isLoading = false,
            userAnswers = listOf("A", "B", "C", "D", "E")
        )

        // Assert
        assertTrue(state1.isLoading)
        assertFalse(state2.isLoading)
        assertEquals(5, state2.userAnswers.size)
    }

    @Test
    fun `DailyChallengeQuizUiState loading then error`() {
        // Arrange
        val state1 = DailyChallengeQuizUiState(isLoading = true)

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
    fun `DailyChallengeQuizUiState question progression`() {
        // Arrange
        val state1 = DailyChallengeQuizUiState(currentQuestionIndex = 0)

        // Act
        val state2 = state1.copy(currentQuestionIndex = 1)
        val state3 = state2.copy(currentQuestionIndex = 2)
        val state4 = state3.copy(currentQuestionIndex = 3)

        // Assert
        assertEquals(0, state1.currentQuestionIndex)
        assertEquals(1, state2.currentQuestionIndex)
        assertEquals(2, state3.currentQuestionIndex)
        assertEquals(3, state4.currentQuestionIndex)
    }

    @Test
    fun `DailyChallengeQuizUiState answer tracking`() {
        // Arrange
        val state1 = DailyChallengeQuizUiState(userAnswers = listOf("", "", "", ""))

        // Act
        val answers = state1.userAnswers.toMutableList()
        answers[0] = "A"
        answers[1] = "B"
        val state2 = state1.copy(userAnswers = answers)

        // Assert
        assertEquals("", state1.userAnswers[0])
        assertEquals("A", state2.userAnswers[0])
        assertEquals("B", state2.userAnswers[1])
        assertEquals("", state2.userAnswers[2])
    }

    @Test
    fun `DailyChallengeQuizUiState completion flow`() {
        // Arrange
        val state1 = DailyChallengeQuizUiState(
            isLoading = true,
            isCompleted = false
        )

        // Act
        val state2 = state1.copy(isLoading = false)
        val state3 = state2.copy(isCompleted = true)

        // Assert
        assertTrue(state1.isLoading)
        assertFalse(state1.isCompleted)
        assertFalse(state2.isLoading)
        assertFalse(state2.isCompleted)
        assertFalse(state3.isLoading)
        assertTrue(state3.isCompleted)
    }
}
