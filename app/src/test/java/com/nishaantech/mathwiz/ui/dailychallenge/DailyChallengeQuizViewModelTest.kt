package com.nishaantech.mathwiz.ui.dailychallenge

import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeQuestion
import com.nishaantech.mathwiz.data.model.PlayerState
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

@OptIn(ExperimentalCoroutinesApi::class)
class DailyChallengeQuizViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockDailyChallengeManager: DailyChallengeManager
    private lateinit var mockPlayerRepository: PlayerRepository
    private lateinit var viewModel: DailyChallengeQuizViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockDailyChallengeManager = mockk(relaxed = true)
        mockPlayerRepository = mockk(relaxed = true)

        // Setup default mock behaviors
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `uiState has correct default values`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value
        assertNotNull(state)
        assertEquals(0, state.currentQuestionIndex)
        assertFalse(state.isCompleted)
    }

    @Test
    fun `uiState is a StateFlow`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.uiState)
    }

    @Test
    fun `selectAnswer updates user answers`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1"),
            DailyChallengeQuestion("Q2", "B", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.selectAnswer("A")
        advanceUntilIdle()

        // Assert
        assertEquals("A", viewModel.uiState.value.userAnswers[0])
    }

    @Test
    fun `nextQuestion advances to next question`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1"),
            DailyChallengeQuestion("Q2", "B", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.nextQuestion()
        advanceUntilIdle()

        // Assert
        assertEquals(1, viewModel.uiState.value.currentQuestionIndex)
    }

    @Test
    fun `previousQuestion goes to previous question`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1"),
            DailyChallengeQuestion("Q2", "B", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.nextQuestion()
        advanceUntilIdle()
        viewModel.previousQuestion()
        advanceUntilIdle()

        // Assert
        assertEquals(0, viewModel.uiState.value.currentQuestionIndex)
    }

    @Test
    fun `getCurrentQuestion returns current question`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        val question = viewModel.getCurrentQuestion()

        // Assert
        assertNotNull(question)
        assertEquals("Q1", question?.question)
    }

    @Test
    fun `getCurrentAnswer returns current answer`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.selectAnswer("A")
        advanceUntilIdle()
        val answer = viewModel.getCurrentAnswer()

        // Assert
        assertEquals("A", answer)
    }

    @Test
    fun `areAllQuestionsAnswered returns false when not all answered`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1"),
            DailyChallengeQuestion("Q2", "B", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.selectAnswer("A")
        advanceUntilIdle()

        // Assert
        assertFalse(viewModel.areAllQuestionsAnswered())
    }

    @Test
    fun `areAllQuestionsAnswered returns true when all answered`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1"),
            DailyChallengeQuestion("Q2", "B", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.selectAnswer("A")
        advanceUntilIdle()
        viewModel.nextQuestion()
        advanceUntilIdle()
        viewModel.selectAnswer("B")
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.areAllQuestionsAnswered())
    }

    @Test
    fun `completeChallenge calls manager method`() = runTest {
        // Arrange
        val questions = listOf(
            DailyChallengeQuestion("Q1", "A", listOf("A", "B", "C"), subject = "math", chapterId = "ch1")
        )
        val challenge = DailyChallenge(id = "test", date = "2026-05-01", questions = questions, xpReward = 100)
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns challenge
        coEvery { mockDailyChallengeManager.completeDailyChallenge(any(), any(), any()) } returns Unit
        coEvery { mockPlayerRepository.savePlayerState(any()) } returns Unit

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()
        viewModel.selectAnswer("A")
        advanceUntilIdle()
        
        var onCompleteCalled = false
        viewModel.completeChallenge { _, _, _ -> onCompleteCalled = true }
        advanceUntilIdle()

        // Assert
        coVerify { mockDailyChallengeManager.completeDailyChallenge(any(), any(), any()) }
    }

    @Test
    fun `error message is set on exception`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } throws Exception("Network error")

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.uiState.value.errorMessage.isNotEmpty())
    }

    @Test
    fun `uiState tracks loading state`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null

        // Act
        viewModel = DailyChallengeQuizViewModel(mockDailyChallengeManager, mockPlayerRepository)
        advanceUntilIdle()

        // Assert
        assertFalse(viewModel.uiState.value.isLoading)
    }
}
