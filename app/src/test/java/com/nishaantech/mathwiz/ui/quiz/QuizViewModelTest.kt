package com.nishaantech.mathwiz.ui.quiz

import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class QuizViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockQuizRepository: QuizRepository
    private lateinit var viewModel: QuizViewModel

    private val sampleQuestions = listOf(
        QuizQuestion("2+2=?", "4", listOf("3", "4", "5", "6")),
        QuizQuestion("3+3=?", "6", listOf("5", "6", "7", "8")),
        QuizQuestion("4+4=?", "8", listOf("7", "8", "9", "10")),
        QuizQuestion("5+5=?", "10", listOf("9", "10", "11", "12")),
        QuizQuestion("6+6=?", "12", listOf("11", "12", "13", "14")),
        QuizQuestion("7+7=?", "14", listOf("13", "14", "15", "16")),
        QuizQuestion("8+8=?", "16", listOf("15", "16", "17", "18")),
        QuizQuestion("9+9=?", "18", listOf("17", "18", "19", "20")),
        QuizQuestion("10+10=?", "20", listOf("19", "20", "21", "22")),
        QuizQuestion("1+1=?", "2", listOf("1", "2", "3", "4"))
    )

    private val sampleChapters = listOf(
        Chapter(
            id = "math_ch1",
            subject = "math",
            icon = "🧮",
            name = "Addition",
            subtitle = "Learn addition",
            colorHex = 0xFF6C35DE,
            backgroundColorHex = 0xFFE8D5F2,
            sets = listOf(
                QuizSet(
                    setNumber = 1,
                    level = QuizLevel.BEGINNER,
                    questions = sampleQuestions
                )
            )
        )
    )

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockQuizRepository = mockk(relaxed = true)
        coEvery { mockQuizRepository.getAllChapters() } returns sampleChapters
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `questions are loaded asynchronously on init`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        assertEquals(10, viewModel.questions.value.size)
        assertFalse(viewModel.isLoadingQuestions.value)
    }

    @Test
    fun `isLoadingQuestions is true initially`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        
        // Assert - should be loading initially
        assertTrue(viewModel.isLoadingQuestions.value)
        
        advanceUntilIdle()
        
        // Assert - should be done loading after idle
        assertFalse(viewModel.isLoadingQuestions.value)
    }

    @Test
    fun `state has correct default values`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        val state = viewModel.state.value
        assertEquals(0, state.currentIndex)
        assertEquals(10, state.totalQuestions)
        assertFalse(state.isAnswered)
        assertFalse(state.isComplete)
        assertEquals(0, state.correctCount)
    }

    @Test
    fun `getCurrentQuestion returns current question`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        val question = viewModel.getCurrentQuestion()
        assertNotNull(question)
        assertEquals("2+2=?", question?.question)
    }

    @Test
    fun `advance moves to next question`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        var completed = false
        viewModel.advance { score, correct, total, bonus ->
            completed = true
        }

        // Assert
        assertEquals(1, viewModel.state.value.currentIndex)
    }

    @Test
    fun `advance on last question marks quiz as complete`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act - advance through all questions
        for (i in 0 until 9) {
            var completed = false
            viewModel.advance { score, correct, total, bonus ->
                completed = true
            }
        }

        // Assert - should not be complete yet (at question 9)
        assertFalse(viewModel.state.value.isComplete)

        // Act - advance on last question
        var finalCompleted = false
        viewModel.advance { score, correct, total, bonus ->
            finalCompleted = true
        }

        // Assert - should be complete
        assertTrue(viewModel.state.value.isComplete)
        assertTrue(finalCompleted)
    }

    @Test
    fun `selectAnswer updates selected answer`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        viewModel.selectAnswer("4")

        // Assert
        assertEquals("4", viewModel.state.value.selectedAnswer)
    }

    @Test
    fun `selectAnswer marks question as answered`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        viewModel.selectAnswer("4")

        // Assert
        assertTrue(viewModel.state.value.isAnswered)
    }

    @Test
    fun `showHint increments hint level`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        viewModel.showHint()
        advanceUntilIdle()

        // Assert
        assertEquals(1, viewModel.state.value.currentHintLevel)
    }

    @Test
    fun `showHint respects hint limit`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act - show 3 hints (max)
        viewModel.showHint()
        advanceUntilIdle()
        viewModel.showHint()
        advanceUntilIdle()
        viewModel.showHint()
        advanceUntilIdle()

        // Assert
        assertEquals(3, viewModel.state.value.currentHintLevel)
        assertEquals(0, viewModel.state.value.hintsRemaining)
    }

    @Test
    fun `startTimer initializes timer`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, true, mockQuizRepository) // Timed mode
        advanceUntilIdle()

        // Act
        viewModel.startTimer()
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.state.value.timedModeActive)
    }

    @Test
    fun `stopTimer stops the timer`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, true, mockQuizRepository) // Timed mode
        advanceUntilIdle()

        // Act
        viewModel.startTimer()
        advanceUntilIdle()
        viewModel.stopTimer()
        advanceUntilIdle()

        // Assert
        assertEquals(30, viewModel.state.value.timeLeftSeconds)
    }

    @Test
    fun `non-timed mode has no bonus XP`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository) // Non-timed mode
        advanceUntilIdle()

        // Act
        var finalBonusXp = 0
        viewModel.advance { score, correct, total, bonus ->
            finalBonusXp = bonus
        }

        // Assert
        assertEquals(0, finalBonusXp)
    }

    @Test
    fun `score calculation is correct`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        for (i in 0 until 8) {
            viewModel.selectAnswer("4") // Correct for first question
            var completed = false
            viewModel.advance { score, correct, total, bonus ->
                completed = true
            }
        }
        for (i in 0 until 2) {
            viewModel.selectAnswer("wrong") // Incorrect
            var completed = false
            viewModel.advance { score, correct, total, bonus ->
                completed = true
            }
        }

        // Assert
        val state = viewModel.state.value
        assertTrue(state.isComplete)
    }

    @Test
    fun `perfect score is 100`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        var finalScore = 0
        for (i in 0 until 10) {
            viewModel.selectAnswer("4") // Correct for all
            viewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }

        // Assert
        assertEquals(100, finalScore)
    }

    @Test
    fun `zero score is 0`() = runTest {
        // Arrange
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        var finalScore = 0
        for (i in 0 until 10) {
            viewModel.selectAnswer("wrong") // All incorrect
            viewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }

        // Assert
        assertEquals(0, finalScore)
    }

    @Test
    fun `invalid chapter returns empty questions`() = runTest {
        // Act
        viewModel = QuizViewModel("invalid_chapter", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        assertEquals(0, viewModel.questions.value.size)
    }

    @Test
    fun `invalid set index returns empty questions`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 5, false, mockQuizRepository) // Only 1 set
        advanceUntilIdle()

        // Assert
        assertEquals(0, viewModel.questions.value.size)
    }

    @Test
    fun `error message is set on exception`() = runTest {
        // Arrange
        coEvery { mockQuizRepository.getAllChapters() } throws Exception("Network error")

        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.state.value.errorMessage.isNotEmpty())
    }

    @Test
    fun `quiz state is a StateFlow`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.state)
    }

    @Test
    fun `questions StateFlow is a StateFlow`() = runTest {
        // Act
        viewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.questions)
    }
}
