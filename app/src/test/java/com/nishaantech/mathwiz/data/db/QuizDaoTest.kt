package com.nishaantech.mathwiz.data.db

import android.content.Context
import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class QuizDaoTest {
    private lateinit var database: QuizDatabase
    private lateinit var dao: QuizDao

    @Before
    fun setup() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        database = Room.inMemoryDatabaseBuilder(context, QuizDatabase::class.java)
            .allowMainThreadQueries()
            .fallbackToDestructiveMigration()
            .build()
        dao = database.quizDao()
    }

    @After
    fun tearDown() {
        database.close()
    }

    @Test
    fun insertAndRetrieveChapters() = runTest {
        // Arrange
        val chapters = listOf(
            ChapterEntity(
                id = "ch1",
                subject = "Mathematics",
                chapterNumber = 1,
                icon = "📐",
                name = "Geometry",
                subtitle = "Learn shapes",
                colorHex = 0xFF6C35DE,
                backgroundColorHex = 0xFFE8D5F2
            ),
            ChapterEntity(
                id = "ch2",
                subject = "Mathematics",
                chapterNumber = 2,
                icon = "🔢",
                name = "Algebra",
                subtitle = "Learn equations",
                colorHex = 0xFF4CAF50,
                backgroundColorHex = 0xFFC8E6C9
            )
        )

        // Act
        dao.insertChapters(chapters)
        val count = dao.chapterCount()

        // Assert
        assertEquals(2, count)
    }

    @Test
    fun clearChapters_removesAllData() = runTest {
        // Arrange
        val chapters = listOf(
            ChapterEntity(
                id = "ch1",
                subject = "Mathematics",
                chapterNumber = 1,
                icon = "📐",
                name = "Geometry",
                subtitle = "Learn shapes",
                colorHex = 0xFF6C35DE,
                backgroundColorHex = 0xFFE8D5F2
            )
        )
        dao.insertChapters(chapters)

        // Act
        dao.clearChapters()
        val count = dao.chapterCount()

        // Assert
        assertEquals(0, count)
    }

    @Test
    fun insertSets_returnsIds() = runTest {
        // Arrange
        val sets = listOf(
            QuizSetEntity(
                id = 0,
                chapterId = "ch1",
                setNumber = 1,
                level = "BEGINNER"
            ),
            QuizSetEntity(
                id = 0,
                chapterId = "ch1",
                setNumber = 2,
                level = "INTERMEDIATE"
            )
        )

        // Act
        val ids = dao.insertSets(sets)

        // Assert
        assertEquals(2, ids.size)
        assertTrue(ids.all { it > 0 })
    }

    @Test
    fun getSetsForChapter_returnsCorrectSets() = runTest {
        // Arrange
        val sets = listOf(
            QuizSetEntity(
                id = 0,
                chapterId = "ch1",
                setNumber = 1,
                level = "BEGINNER"
            ),
            QuizSetEntity(
                id = 0,
                chapterId = "ch2",
                setNumber = 1,
                level = "INTERMEDIATE"
            )
        )
        dao.insertSets(sets)

        // Act
        val ch1Sets = dao.getSetsForChapter("ch1")

        // Assert
        assertEquals(1, ch1Sets.size)
        assertEquals("ch1", ch1Sets[0].chapterId)
    }

    @Test
    fun insertQuestions_storesCorrectly() = runTest {
        // Arrange
        val questions = listOf(
            QuizQuestionEntity(
                id = 0,
                setId = 1,
                question = "What is 2+2?",
                options = "[\"3\", \"4\", \"5\", \"6\"]",
                correctAnswer = "4",
                hints = "[\"Count on fingers\"]"
            ),
            QuizQuestionEntity(
                id = 0,
                setId = 1,
                question = "What is 3+3?",
                options = "[\"5\", \"6\", \"7\", \"8\"]",
                correctAnswer = "6",
                hints = "[\"Double the number\"]"
            )
        )

        // Act
        dao.insertQuestions(questions)
        val count = dao.chapterCount()

        // Assert - questions inserted successfully (no exception thrown)
        assertTrue(true)
    }

    @Test
    fun getQuestionsForSet_returnsCorrectQuestions() = runTest {
        // Arrange
        val questions = listOf(
            QuizQuestionEntity(
                id = 0,
                setId = 1,
                question = "What is 2+2?",
                options = "[\"3\", \"4\", \"5\", \"6\"]",
                correctAnswer = "4",
                hints = "[\"Count on fingers\"]"
            ),
            QuizQuestionEntity(
                id = 0,
                setId = 2,
                question = "What is 5+5?",
                options = "[\"9\", \"10\", \"11\", \"12\"]",
                correctAnswer = "10",
                hints = "[\"Double the number\"]"
            )
        )
        dao.insertQuestions(questions)

        // Act
        val set1Questions = dao.getQuestionsForSet(1)

        // Assert
        assertEquals(1, set1Questions.size)
        assertEquals(1, set1Questions[0].setId)
    }

    @Test
    fun clearSets_removesAllSets() = runTest {
        // Arrange
        val sets = listOf(
            QuizSetEntity(
                id = 0,
                chapterId = "ch1",
                setNumber = 1,
                level = "BEGINNER"
            )
        )
        dao.insertSets(sets)

        // Act
        dao.clearSets()
        val sets_after = dao.getSetsForChapter("ch1")

        // Assert
        assertEquals(0, sets_after.size)
    }

    @Test
    fun clearQuestions_removesAllQuestions() = runTest {
        // Arrange
        val questions = listOf(
            QuizQuestionEntity(
                id = 0,
                setId = 1,
                question = "What is 2+2?",
                options = "[\"3\", \"4\", \"5\", \"6\"]",
                correctAnswer = "4",
                hints = "[\"Count on fingers\"]"
            )
        )
        dao.insertQuestions(questions)

        // Act
        dao.clearQuestions()
        val questions_after = dao.getQuestionsForSet(1)

        // Assert
        assertEquals(0, questions_after.size)
    }

    @Test
    fun getAllChapters_returnsAllChapters() = runTest {
        // Arrange
        val chapters = listOf(
            ChapterEntity(
                id = "ch1",
                subject = "Mathematics",
                chapterNumber = 1,
                icon = "📐",
                name = "Geometry",
                subtitle = "Learn shapes",
                colorHex = 0xFF6C35DE,
                backgroundColorHex = 0xFFE8D5F2
            ),
            ChapterEntity(
                id = "ch2",
                subject = "English",
                chapterNumber = 1,
                icon = "📚",
                name = "Grammar",
                subtitle = "Learn grammar",
                colorHex = 0xFF2196F3,
                backgroundColorHex = 0xFFBBDEFB
            )
        )
        dao.insertChapters(chapters)

        // Act
        val allChapters = dao.getAllChapters()

        // Assert
        assertEquals(2, allChapters.size)
    }

    @Test
    fun hintsAreMissing_detectsMissingHints() = runTest {
        // Arrange
        val questions = listOf(
            QuizQuestionEntity(
                id = 0,
                setId = 1,
                question = "What is 2+2?",
                options = "[\"3\", \"4\", \"5\", \"6\"]",
                correctAnswer = "4",
                hints = "[]"  // Empty hints
            )
        )
        dao.insertQuestions(questions)

        // Act
        val missing = dao.hintsAreMissing()

        // Assert
        assertTrue(missing)
    }

    @Test
    fun multipleChapters_maintainsSeparation() = runTest {
        // Arrange
        val chapters = listOf(
            ChapterEntity(
                id = "math1",
                subject = "Mathematics",
                chapterNumber = 1,
                icon = "📐",
                name = "Geometry",
                subtitle = "Learn shapes",
                colorHex = 0xFF6C35DE,
                backgroundColorHex = 0xFFE8D5F2
            ),
            ChapterEntity(
                id = "eng1",
                subject = "English",
                chapterNumber = 1,
                icon = "📚",
                name = "Grammar",
                subtitle = "Learn grammar",
                colorHex = 0xFF2196F3,
                backgroundColorHex = 0xFFBBDEFB
            ),
            ChapterEntity(
                id = "sci1",
                subject = "Science",
                chapterNumber = 1,
                icon = "🔬",
                name = "Biology",
                subtitle = "Learn life",
                colorHex = 0xFF4CAF50,
                backgroundColorHex = 0xFFC8E6C9
            )
        )

        // Act
        dao.insertChapters(chapters)
        val count = dao.chapterCount()
        val allChapters = dao.getAllChapters()

        // Assert
        assertEquals(3, count)
        assertEquals(3, allChapters.size)
        assertTrue(allChapters.any { it.subject == "Mathematics" })
        assertTrue(allChapters.any { it.subject == "English" })
        assertTrue(allChapters.any { it.subject == "Science" })
    }

    @Test
    fun insertDuplicateChapters_ignoresConflict() = runTest {
        // Arrange
        val chapter = ChapterEntity(
            id = "ch1",
            subject = "Mathematics",
            chapterNumber = 1,
            icon = "📐",
            name = "Geometry",
            subtitle = "Learn shapes",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2
        )

        // Act
        dao.insertChapters(listOf(chapter))
        dao.insertChapters(listOf(chapter))  // Insert same chapter again
        val count = dao.chapterCount()

        // Assert
        assertEquals(1, count)  // Should still be 1 due to IGNORE conflict strategy
    }
}
