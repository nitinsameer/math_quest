package com.nishaantech.mathwiz.data.model

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

class ChapterTest {

    @Test
    fun `chapter creation with all fields`() {
        // Arrange & Act
        val chapter = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition basics",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )

        // Assert
        assertEquals("chapter_1", chapter.id)
        assertEquals("Mathematics", chapter.subject)
        assertEquals("🔢", chapter.icon)
        assertEquals("Addition", chapter.name)
        assertEquals("Learn addition basics", chapter.subtitle)
        assertEquals(0xFF6C35DEL, chapter.colorHex)
        assertEquals(0xFFEDE7FFL, chapter.backgroundColorHex)
        assertTrue(chapter.sets.isEmpty())
    }

    @Test
    fun `chapter with sets`() {
        // Arrange
        val sets = listOf(
            QuizSet(setNumber = 1, level = QuizLevel.BEGINNER, questions = emptyList()),
            QuizSet(setNumber = 2, level = QuizLevel.INTERMEDIATE, questions = emptyList())
        )

        // Act
        val chapter = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = sets
        )

        // Assert
        assertEquals(2, chapter.sets.size)
        assertEquals(QuizLevel.BEGINNER, chapter.sets[0].level)
        assertEquals(QuizLevel.INTERMEDIATE, chapter.sets[1].level)
    }

    @Test
    fun `chapter equality`() {
        // Arrange
        val chapter1 = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )
        val chapter2 = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )

        // Assert
        assertEquals(chapter1, chapter2)
    }

    @Test
    fun `chapter with different subjects`() {
        // Arrange & Act
        val mathChapter = Chapter(
            id = "math_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )
        val englishChapter = Chapter(
            id = "english_1",
            subject = "English",
            icon = "📝",
            name = "Verbs",
            subtitle = "Learn verbs",
            colorHex = 0xFF10B981L,
            backgroundColorHex = 0xFFD1FAE5L,
            sets = emptyList()
        )

        // Assert
        assertEquals("Mathematics", mathChapter.subject)
        assertEquals("English", englishChapter.subject)
    }

    @Test
    fun `chapter icon is preserved`() {
        // Arrange & Act
        val chapter = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )

        // Assert
        assertEquals("🔢", chapter.icon)
    }

    @Test
    fun `chapter colors are valid hex values`() {
        // Arrange & Act
        val chapter = Chapter(
            id = "chapter_1",
            subject = "Mathematics",
            icon = "🔢",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DEL,
            backgroundColorHex = 0xFFEDE7FFL,
            sets = emptyList()
        )

        // Assert
        assertTrue(chapter.colorHex > 0)
        assertTrue(chapter.backgroundColorHex > 0)
    }
}
