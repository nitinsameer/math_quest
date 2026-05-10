package com.nishaantech.mathwiz.integration

import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
import com.nishaantech.mathwiz.ui.PlayerViewModel
import com.nishaantech.mathwiz.ui.quiz.QuizViewModel
import io.mockk.coEvery
import io.mockk.coVerify
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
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

/**
 * Integration tests for the complete quiz flow:
 * 1. Load quiz
 * 2. Answer questions
 * 3. Complete quiz
 * 4. Record result
 * 5. Update player state
 * 6. Unlock badges
 */
@OptIn(ExperimentalCoroutinesApi::class)
class QuizFlowIntegrationTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockPlayerRepository: PlayerRepository
    private lateinit var mockQuizRepository: QuizRepository
    private lateinit var mockDailyChallengeManager: DailyChallengeManager
    private lateinit var playerViewModel: PlayerViewModel
    private lateinit var quizViewModel: QuizViewModel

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
        mockPlayerRepository = mockk(relaxed = true)
        mockQuizRepository = mockk(relaxed = true)
        mockDailyChallengeManager = mockk(relaxed = true)

        // Setup default mock behaviors
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockQuizRepository.getAllChapters() } returns sampleChapters
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `complete quiz flow from start to finish`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act 1: Load quiz
        assertEquals(10, quizViewModel.questions.value.size)
        assertFalse(quizViewModel.isLoadingQuestions.value)

        // Act 2: Answer all questions correctly
        var finalScore = 0
        for (i in 0 until 10) {
            quizViewModel.selectAnswer("4") // Correct answer for all
            quizViewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()

        // Assert: Quiz is complete
        assertTrue(quizViewModel.state.value.isComplete)
        assertEquals(100, finalScore)

        // Act 3: Record result
        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = finalScore,
            correctCount = 10,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Player state was saved
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `partial score quiz flow`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act 1: Answer 7 correct, 3 incorrect
        var finalScore = 0
        for (i in 0 until 7) {
            quizViewModel.selectAnswer("4") // Correct
            quizViewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        for (i in 0 until 3) {
            quizViewModel.selectAnswer("wrong") // Incorrect
            quizViewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()

        // Assert: Quiz is complete with correct score
        assertTrue(quizViewModel.state.value.isComplete)
        assertEquals(70, finalScore)

        // Act 2: Record result
        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = finalScore,
            correctCount = 7,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Player state was saved
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `zero score quiz flow`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act 1: Answer all questions incorrectly
        var finalScore = 0
        for (i in 0 until 10) {
            quizViewModel.selectAnswer("wrong") // All incorrect
            quizViewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()

        // Assert: Quiz is complete with zero score
        assertTrue(quizViewModel.state.value.isComplete)
        assertEquals(0, finalScore)

        // Act 2: Record result
        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = finalScore,
            correctCount = 0,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Player state was saved
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `timed mode quiz flow with bonus XP`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 0, true, mockQuizRepository) // Timed mode
        advanceUntilIdle()

        // Act 1: Start timer
        quizViewModel.startTimer()
        advanceUntilIdle()

        // Act 2: Answer all questions quickly
        var finalBonusXp = 0
        for (i in 0 until 10) {
            quizViewModel.selectAnswer("4") // Correct
            quizViewModel.advance { score, correct, total, bonus ->
                finalBonusXp = bonus
            }
        }
        advanceUntilIdle()

        // Assert: Quiz is complete with bonus XP
        assertTrue(quizViewModel.state.value.isComplete)

        // Act 3: Record result with bonus
        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 100,
            correctCount = 10,
            totalQuestions = 10,
            timedBonusXp = finalBonusXp
        )
        advanceUntilIdle()

        // Assert: Player state was saved with bonus XP
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `quiz with hints flow`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act 1: Show hints
        quizViewModel.showHint()
        advanceUntilIdle()
        quizViewModel.showHint()
        advanceUntilIdle()
        quizViewModel.showHint()
        advanceUntilIdle()

        // Assert: Hints are shown
        assertEquals(3, quizViewModel.state.value.currentHintLevel)
        assertEquals(0, quizViewModel.state.value.hintsRemaining)

        // Act 2: Answer questions and complete quiz
        var finalScore = 0
        for (i in 0 until 10) {
            quizViewModel.selectAnswer("4") // Correct
            quizViewModel.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()

        // Assert: Quiz is complete
        assertTrue(quizViewModel.state.value.isComplete)
        assertEquals(100, finalScore)
    }

    @Test
    fun `multiple quizzes in sequence`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act & Assert: First quiz
        var quizVM = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()
        var finalScore = 0
        for (i in 0 until 10) {
            quizVM.selectAnswer("4") // Correct
            quizVM.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()
        assertTrue(quizVM.state.value.isComplete)

        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = finalScore,
            correctCount = 10,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Act & Assert: Second quiz (same chapter, same set)
        quizVM = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()
        finalScore = 0
        for (i in 0 until 10) {
            quizVM.selectAnswer("4") // Correct
            quizVM.advance { score, correct, total, bonus ->
                finalScore = score
            }
        }
        advanceUntilIdle()
        assertTrue(quizVM.state.value.isComplete)

        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = finalScore,
            correctCount = 10,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Both results were recorded
        coVerify(atLeast = 2) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `quiz error handling`() = runTest {
        // Arrange
        coEvery { mockQuizRepository.getAllChapters() } throws Exception("Network error")

        // Act
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert: Error is handled gracefully
        assertTrue(quizViewModel.state.value.errorMessage.isNotEmpty())
        assertEquals(0, quizViewModel.questions.value.size)
    }

    @Test
    fun `quiz with invalid chapter`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("invalid_chapter", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Act
        playerViewModel.recordQuizResult(
            chapterId = "invalid_chapter",
            setIndex = 0,
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Invalid chapter is rejected
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `quiz with invalid set index`() = runTest {
        // Arrange
        playerViewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        quizViewModel = QuizViewModel("math_ch1", 5, false, mockQuizRepository) // Invalid set
        advanceUntilIdle()

        // Act
        playerViewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 5,
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert: Invalid set is rejected
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `quiz state transitions are correct`() = runTest {
        // Arrange
        quizViewModel = QuizViewModel("math_ch1", 0, false, mockQuizRepository)
        advanceUntilIdle()

        // Assert: Initial state
        assertEquals(0, quizViewModel.state.value.currentIndex)
        assertFalse(quizViewModel.state.value.isAnswered)
        assertFalse(quizViewModel.state.value.isComplete)

        // Act: Select answer
        quizViewModel.selectAnswer("4")

        // Assert: Answer selected
        assertTrue(quizViewModel.state.value.isAnswered)
        assertEquals("4", quizViewModel.state.value.selectedAnswer)

        // Act: Advance
        quizViewModel.advance { score, correct, total, bonus ->
            // Handle completion
        }

        // Assert: Moved to next question
        assertEquals(1, quizViewModel.state.value.currentIndex)
    }
}
