package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class QuizRepositoryTest {

    @Test
    fun `Chapter can be created with valid data`() {
        // Act
        val chapter = Chapter(
            id = "math_ch1",
            subject = "math",
            icon = "🧮",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = emptyList()
        )

        // Assert
        assertNotNull(chapter)
        assertEquals("math_ch1", chapter.id)
        assertEquals("math", chapter.subject)
        assertEquals("Addition", chapter.name)
    }

    @Test
    fun `QuizSet can be created with questions`() {
        // Arrange
        val questions = listOf(
            QuizQuestion("2+2=?", "4", listOf("3", "4", "5", "6")),
            QuizQuestion("3+3=?", "6", listOf("5", "6", "7", "8"))
        )

        // Act
        val quizSet = QuizSet(
            setNumber = 1,
            level = QuizLevel.BEGINNER,
            questions = questions
        )

        // Assert
        assertNotNull(quizSet)
        assertEquals(1, quizSet.setNumber)
        assertEquals(2, quizSet.questions.size)
    }

    @Test
    fun `QuizQuestion stores correct answer`() {
        // Act
        val question = QuizQuestion(
            question = "2+2=?",
            correctAnswer = "4",
            options = listOf("3", "4", "5", "6")
        )

        // Assert
        assertEquals("4", question.correctAnswer)
        assertTrue(question.options.contains("4"))
    }

    @Test
    fun `Chapter with multiple sets is valid`() {
        // Arrange
        val sets = listOf(
            QuizSet(setNumber = 1, level = QuizLevel.BEGINNER, questions = emptyList()),
            QuizSet(setNumber = 2, level = QuizLevel.INTERMEDIATE, questions = emptyList()),
            QuizSet(setNumber = 3, level = QuizLevel.PRO, questions = emptyList())
        )

        // Act
        val chapter = Chapter(
            id = "math_ch1",
            subject = "math",
            icon = "🧮",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = sets
        )

        // Assert
        assertEquals(3, chapter.sets.size)
    }

    @Test
    fun `QuizLevel enum has expected values`() {
        // Assert
        assertNotNull(QuizLevel.BEGINNER)
        assertNotNull(QuizLevel.INTERMEDIATE)
        assertNotNull(QuizLevel.PRO)
    }

    @Test
    fun `Multiple chapters can be created`() {
        // Act
        val chapter1 = Chapter(
            id = "math_ch1",
            subject = "math",
            icon = "🧮",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = emptyList()
        )

        val chapter2 = Chapter(
            id = "math_ch2",
            subject = "math",
            icon = "➖",
            name = "Subtraction",
            subtitle = "Learn subtraction",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = emptyList()
        )

        // Assert
        assertEquals("math_ch1", chapter1.id)
        assertEquals("math_ch2", chapter2.id)
        assertEquals("Addition", chapter1.name)
        assertEquals("Subtraction", chapter2.name)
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
    fun `Chapter data is preserved on copy`() {
        // Arrange
        val original = Chapter(
            id = "math_ch1",
            subject = "math",
            icon = "🧮",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = emptyList()
        )

        // Act
        val copy = original.copy()

        // Assert
        assertEquals(original.id, copy.id)
        assertEquals(original.name, copy.name)
        assertEquals(original.subject, copy.subject)
    }
}
