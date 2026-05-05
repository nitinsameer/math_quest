package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.nishaantech.mathwiz.data.db.QuizDao
import com.nishaantech.mathwiz.data.db.QuizDatabase
import io.mockk.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.runTest
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class QuizRepositoryTest {

    private lateinit var repository: QuizRepository
    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        repository = QuizRepository(context)
    }

    @After
    fun tearDown() {
        // Clean up database
        QuizDatabase.getInstance(context).close()
    }

    @Test
    fun `getAllChapters should return chapters after seeding`() = runTest {
        // When
        val chapters = repository.getAllChapters()

        // Then
        assertTrue(chapters.isNotEmpty(), "Chapters should not be empty after seeding")
        assertTrue(chapters.size >= 7, "Should have at least 7 subjects")
    }

    @Test
    fun `getAllChapters should include all subjects`() = runTest {
        // When
        val chapters = repository.getAllChapters()

        // Then
        val subjects = chapters.map { it.subject }.distinct()
        assertTrue(subjects.contains("Mathematics"))
        assertTrue(subjects.contains("English Grammar"))
        assertTrue(subjects.contains("Hindi Grammar"))
        assertTrue(subjects.contains("Environmental Studies"))
        assertTrue(subjects.contains("General Knowledge"))
        assertTrue(subjects.contains("Computer"))
        assertTrue(subjects.contains("Logical Reasoning"))
    }

    @Test
    fun `chapters should have valid structure`() = runTest {
        // When
        val chapters = repository.getAllChapters()

        // Then
        chapters.forEach { chapter ->
            assertNotNull(chapter.id, "Chapter ID should not be null")
            assertNotNull(chapter.name, "Chapter name should not be null")
            assertNotNull(chapter.subject, "Chapter subject should not be null")
            assertTrue(chapter.sets.isNotEmpty(), "Chapter should have sets")
            
            chapter.sets.forEach { set ->
                assertTrue(set.questions.isNotEmpty(), "Set should have questions")
                
                set.questions.forEach { question ->
                    assertNotNull(question.question, "Question text should not be null")
                    assertNotNull(question.correctAnswer, "Correct answer should not be null")
                    assertEquals(4, question.options.size, "Should have 4 options")
                    assertTrue(
                        question.options.contains(question.correctAnswer),
                        "Options should contain correct answer"
                    )
                }
            }
        }
    }

    @Test
    fun `questions should have hints`() = runTest {
        // When
        val chapters = repository.getAllChapters()

        // Then
        var questionsWithHints = 0
        chapters.forEach { chapter ->
            chapter.sets.forEach { set ->
                set.questions.forEach { question ->
                    if (question.hints.isNotEmpty()) {
                        questionsWithHints++
                    }
                }
            }
        }
        
        assertTrue(questionsWithHints > 0, "At least some questions should have hints")
    }

    @Test
    fun `getAllChapters should cache data after first load`() = runTest {
        // Given - First load
        val firstLoad = repository.getAllChapters()

        // When - Second load (should be from cache/database)
        val secondLoad = repository.getAllChapters()

        // Then
        assertEquals(firstLoad.size, secondLoad.size)
        assertEquals(firstLoad.first().id, secondLoad.first().id)
    }

    @Test
    fun `chapters should have different difficulty levels`() = runTest {
        // When
        val chapters = repository.getAllChapters()

        // Then
        val hasEasy = chapters.any { chapter ->
            chapter.sets.any { it.level.name == "EASY" }
        }
        val hasMedium = chapters.any { chapter ->
            chapter.sets.any { it.level.name == "MEDIUM" }
        }
        val hasHard = chapters.any { chapter ->
            chapter.sets.any { it.level.name == "HARD" }
        }

        assertTrue(hasEasy, "Should have EASY level questions")
        assertTrue(hasMedium, "Should have MEDIUM level questions")
        assertTrue(hasHard, "Should have HARD level questions")
    }

    @Test
    fun `math chapter should have addition questions`() = runTest {
        // When
        val chapters = repository.getAllChapters()
        val mathChapters = chapters.filter { it.subject == "Mathematics" }

        // Then
        assertTrue(mathChapters.isNotEmpty(), "Should have math chapters")
        
        val hasAddition = mathChapters.any { 
            it.name.contains("Addition", ignoreCase = true) 
        }
        assertTrue(hasAddition, "Should have addition chapter")
    }
}
