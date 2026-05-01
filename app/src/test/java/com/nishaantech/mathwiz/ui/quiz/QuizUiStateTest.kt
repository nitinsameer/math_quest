package com.nishaantech.mathwiz.ui.quiz

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuizUiStateTest {

    @Test
    fun `QuizUiState has correct default values`() {
        // Arrange & Act
        val state = QuizUiState()

        // Assert
        assertEquals(0, state.currentIndex)
        assertEquals(10, state.totalQuestions)
        assertEquals("", state.questionText)
        assertFalse(state.isAnswered)
        assertFalse(state.isComplete)
        assertEquals(0, state.correctCount)
        assertEquals(0, state.timedBonusXp)
        assertFalse(state.timedModeActive)
        assertEquals(30, state.timeLeftSeconds)
    }

    @Test
    fun `QuizUiState can be copied with updates`() {
        // Arrange
        val state = QuizUiState()

        // Act
        val updated = state.copy(
            currentIndex = 1,
            isAnswered = true,
            correctCount = 1
        )

        // Assert
        assertEquals(1, updated.currentIndex)
        assertTrue(updated.isAnswered)
        assertEquals(1, updated.correctCount)
        // Original should be unchanged
        assertEquals(0, state.currentIndex)
        assertFalse(state.isAnswered)
    }

    @Test
    fun `QuizUiState with timed mode`() {
        // Arrange & Act
        val state = QuizUiState(timedModeActive = true)

        // Assert
        assertTrue(state.timedModeActive)
        assertEquals(30, state.timeLeftSeconds)
    }

    @Test
    fun `QuizUiState tracks correct answers`() {
        // Arrange & Act
        val state = QuizUiState(correctCount = 5)

        // Assert
        assertEquals(5, state.correctCount)
    }

    @Test
    fun `QuizUiState tracks bonus XP`() {
        // Arrange & Act
        val state = QuizUiState(timedBonusXp = 15)

        // Assert
        assertEquals(15, state.timedBonusXp)
    }

    @Test
    fun `QuizUiState tracks hint level`() {
        // Arrange & Act
        val state = QuizUiState(currentHintLevel = 2)

        // Assert
        assertEquals(2, state.currentHintLevel)
    }

    @Test
    fun `QuizUiState tracks hints remaining`() {
        // Arrange & Act
        val state = QuizUiState(hintsRemaining = 2)

        // Assert
        assertEquals(2, state.hintsRemaining)
    }

    @Test
    fun `QuizUiState can show hint dialog`() {
        // Arrange & Act
        val state = QuizUiState(showHintDialog = true)

        // Assert
        assertTrue(state.showHintDialog)
    }

    @Test
    fun `QuizUiState can show bonus popup`() {
        // Arrange & Act
        val state = QuizUiState(showBonusPopup = true, bonusPopupValue = 5)

        // Assert
        assertTrue(state.showBonusPopup)
        assertEquals(5, state.bonusPopupValue)
    }

    @Test
    fun `QuizUiState tracks time up`() {
        // Arrange & Act
        val state = QuizUiState(isTimeUp = true)

        // Assert
        assertTrue(state.isTimeUp)
    }

    @Test
    fun `QuizUiState tracks completion`() {
        // Arrange & Act
        val state = QuizUiState(isComplete = true)

        // Assert
        assertTrue(state.isComplete)
    }

    @Test
    fun `QuizUiState tracks selected answer`() {
        // Arrange & Act
        val state = QuizUiState(selectedAnswer = "Option A")

        // Assert
        assertEquals("Option A", state.selectedAnswer)
    }

    @Test
    fun `QuizUiState with all fields set`() {
        // Arrange & Act
        val state = QuizUiState(
            currentIndex = 3,
            totalQuestions = 10,
            questionText = "What is 2+2?",
            options = listOf("3", "4", "5", "6"),
            correctAnswer = "4",
            selectedAnswer = "4",
            isAnswered = true,
            correctCount = 3,
            isComplete = false,
            timedModeActive = true,
            timeLeftSeconds = 15,
            timedBonusXp = 10,
            showBonusPopup = false,
            bonusPopupValue = 0,
            isTimeUp = false,
            currentHintLevel = 1,
            showHintDialog = false,
            hintsRemaining = 2
        )

        // Assert
        assertEquals(3, state.currentIndex)
        assertEquals(10, state.totalQuestions)
        assertEquals("What is 2+2?", state.questionText)
        assertEquals(4, state.options.size)
        assertEquals("4", state.correctAnswer)
        assertEquals("4", state.selectedAnswer)
        assertTrue(state.isAnswered)
        assertEquals(3, state.correctCount)
        assertFalse(state.isComplete)
        assertTrue(state.timedModeActive)
        assertEquals(15, state.timeLeftSeconds)
        assertEquals(10, state.timedBonusXp)
        assertFalse(state.showBonusPopup)
        assertEquals(0, state.bonusPopupValue)
        assertFalse(state.isTimeUp)
        assertEquals(1, state.currentHintLevel)
        assertFalse(state.showHintDialog)
        assertEquals(2, state.hintsRemaining)
    }

    @Test
    fun `QuizUiState score calculation`() {
        // Arrange
        val state = QuizUiState(correctCount = 8, totalQuestions = 10)

        // Act
        val score = (state.correctCount * 100) / state.totalQuestions

        // Assert
        assertEquals(80, score)
    }

    @Test
    fun `QuizUiState perfect score`() {
        // Arrange
        val state = QuizUiState(correctCount = 10, totalQuestions = 10)

        // Act
        val score = (state.correctCount * 100) / state.totalQuestions

        // Assert
        assertEquals(100, score)
    }

    @Test
    fun `QuizUiState zero score`() {
        // Arrange
        val state = QuizUiState(correctCount = 0, totalQuestions = 10)

        // Act
        val score = (state.correctCount * 100) / state.totalQuestions

        // Assert
        assertEquals(0, score)
    }

    @Test
    fun `QuizUiState partial score`() {
        // Arrange
        val state = QuizUiState(correctCount = 7, totalQuestions = 10)

        // Act
        val score = (state.correctCount * 100) / state.totalQuestions

        // Assert
        assertEquals(70, score)
    }

    @Test
    fun `QuizUiState single correct`() {
        // Arrange
        val state = QuizUiState(correctCount = 1, totalQuestions = 10)

        // Act
        val score = (state.correctCount * 100) / state.totalQuestions

        // Assert
        assertEquals(10, score)
    }
}
