package com.nishaantech.mathwiz.data.model

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuizQuestionTest {

    @Test
    fun `quiz question creation with all fields`() {
        // Arrange & Act
        val question = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = listOf("Think about pairs")
        )

        // Assert
        assertEquals("What is 2 + 2?", question.question)
        assertEquals("4", question.correctAnswer)
        assertEquals(4, question.options.size)
        assertEquals(1, question.hints.size)
    }

    @Test
    fun `quiz question with empty hints`() {
        // Arrange & Act
        val question = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = emptyList()
        )

        // Assert
        assertTrue(question.hints.isEmpty())
    }

    @Test
    fun `correct answer is in options`() {
        // Arrange
        val correctAnswer = "4"
        val options = listOf("2", "3", "4", "5")

        // Act
        val question = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = correctAnswer,
            options = options,
            hints = emptyList()
        )

        // Assert
        assertTrue(question.options.contains(question.correctAnswer))
    }

    @Test
    fun `question text is preserved`() {
        // Arrange
        val questionText = "What is the capital of France?"

        // Act
        val question = QuizQuestion(
            question = questionText,
            correctAnswer = "Paris",
            options = listOf("London", "Paris", "Berlin", "Madrid"),
            hints = emptyList()
        )

        // Assert
        assertEquals(questionText, question.question)
    }

    @Test
    fun `options list has correct size`() {
        // Arrange & Act
        val question = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = emptyList()
        )

        // Assert
        assertEquals(4, question.options.size)
    }

    @Test
    fun `hints are optional`() {
        // Arrange & Act
        val questionWithHints = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = listOf("Count on fingers")
        )
        val questionWithoutHints = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = emptyList()
        )

        // Assert
        assertTrue(questionWithHints.hints.isNotEmpty())
        assertTrue(questionWithoutHints.hints.isEmpty())
    }

    @Test
    fun `question equality`() {
        // Arrange
        val question1 = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = emptyList()
        )
        val question2 = QuizQuestion(
            question = "What is 2 + 2?",
            correctAnswer = "4",
            options = listOf("2", "3", "4", "5"),
            hints = emptyList()
        )

        // Assert
        assertEquals(question1, question2)
    }
}
