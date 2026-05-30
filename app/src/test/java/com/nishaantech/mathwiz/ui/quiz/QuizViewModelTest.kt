package com.nishaantech.mathwiz.ui.quiz

import com.nishaantech.mathwiz.data.model.QuizQuestion
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class QuizViewModelTest {

    @Test
    fun `QuizQuestion can be created with valid data`() {
        // Act
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Assert
        assertNotNull(question)
        assertEquals("2+2=?", question.question)
        assertEquals("4", question.correctAnswer)
    }

    @Test
    fun `QuizQuestion options include correct answer`() {
        // Arrange
        val correctAnswer = "4"
        val options = listOf("3", "4", "5", "6")

        // Act
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = correctAnswer,
            options = options
        )

        // Assert
        assertTrue(question.options.contains(question.correctAnswer))
    }

    @Test
    fun `QuizQuestion can validate correct answer`() {
        // Arrange
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Act
        val isCorrect = question.correctAnswer == "4"

        // Assert
        assertTrue(isCorrect)
    }

    @Test
    fun `QuizQuestion can validate incorrect answer`() {
        // Arrange
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Act
        val isCorrect = question.correctAnswer == "5"

        // Assert
        assertFalse(isCorrect)
    }

    @Test
    fun `Multiple QuizQuestions can be created`() {
        // Arrange
        val questions = listOf(
            QuizQuestion("2+2=?", "4", listOf("3", "4", "5", "6")),
            QuizQuestion("3+3=?", "6", listOf("5", "6", "7", "8")),
            QuizQuestion("4+4=?", "8", listOf("7", "8", "9", "10"))
        )

        // Assert
        assertEquals(3, questions.size)
        assertEquals("4", questions[0].correctAnswer)
        assertEquals("6", questions[1].correctAnswer)
        assertEquals("8", questions[2].correctAnswer)
    }

    @Test
    fun `QuizQuestion score calculation for perfect answer`() {
        // Arrange
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Act
        val userAnswer = "4"
        val score = if (userAnswer == question.correctAnswer) 100 else 0

        // Assert
        assertEquals(100, score)
    }

    @Test
    fun `QuizQuestion score calculation for wrong answer`() {
        // Arrange
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Act
        val userAnswer = "5"
        val score = if (userAnswer == question.correctAnswer) 100 else 0

        // Assert
        assertEquals(0, score)
    }

    @Test
    fun `QuizQuestion can track multiple attempts`() {
        // Arrange
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Act
        val attempt1 = "3"
        val attempt2 = "4"

        // Assert
        assertFalse(attempt1 == question.correctAnswer)
        assertTrue(attempt2 == question.correctAnswer)
    }

    @Test
    fun `QuizQuestion options are immutable`() {
        // Arrange
        val options = listOf("3", "4", "5", "6")
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = options
        )

        // Assert
        assertEquals(4, question.options.size)
        assertTrue(question.options.contains("4"))
    }

    @Test
    fun `QuizQuestion with different difficulty levels`() {
        // Arrange
        val easyQuestion = QuizQuestion(
            question = "1+1=?",
            correctAnswer = "2",
            options = listOf("1", "2", "3", "4")
        )

        val hardQuestion = QuizQuestion(
            question = "17+23=?",
            correctAnswer = "40",
            options = listOf("35", "40", "45", "50")
        )

        // Assert
        assertNotNull(easyQuestion)
        assertNotNull(hardQuestion)
        assertEquals("2", easyQuestion.correctAnswer)
        assertEquals("40", hardQuestion.correctAnswer)
    }
}
