package com.nishaantech.mathwiz.ui.dailychallenge

import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.model.DailyChallenge
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.DailyChallengeStats
import io.mockk.coEvery
import io.mockk.coVerify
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
class DailyChallengeViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockDailyChallengeManager: DailyChallengeManager
    private lateinit var viewModel: DailyChallengeViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockDailyChallengeManager = mockk(relaxed = true)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `uiState has correct default values`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        val state = viewModel.uiState.value
        assertNotNull(state)
        assertFalse(state.isLoading)
    }

    @Test
    fun `uiState is a StateFlow`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.uiState)
    }

    @Test
    fun `loadDailyChallenge sets isLoading to false after completion`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertFalse(viewModel.uiState.value.isLoading)
    }

    @Test
    fun `completeDailyChallenge calls manager method`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)
        coEvery { mockDailyChallengeManager.completeDailyChallenge(any(), any(), any()) } returns Unit

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()
        viewModel.completeDailyChallenge(85, 8, 10)
        advanceUntilIdle()

        // Assert
        coVerify { mockDailyChallengeManager.completeDailyChallenge(85, 8, 10) }
    }

    @Test
    fun `retryLoadChallenge reloads challenge`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()
        viewModel.retryLoadChallenge()
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.uiState.value)
    }

    @Test
    fun `uiState tracks current streak`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(5, 10)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertEquals(5, viewModel.uiState.value.currentStreak)
        assertEquals(10, viewModel.uiState.value.longestStreak)
    }

    @Test
    fun `uiState tracks challenge completion status`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns true
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.uiState.value.isChallengeCompleted)
    }

    @Test
    fun `uiState tracks progress`() = runTest {
        // Arrange
        val progress = DailyChallengeProgress(
            totalChallenges = 10,
            completedChallenges = 8,
            currentStreak = 3
        )
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns progress
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertEquals(progress, viewModel.uiState.value.progress)
    }

    @Test
    fun `uiState tracks stats`() = runTest {
        // Arrange
        val stats = mapOf("math" to DailyChallengeStats(subject = "math", completedCount = 5))
        coEvery { mockDailyChallengeManager.getTodayChallenge() } returns null
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns stats
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertEquals(stats, viewModel.uiState.value.stats)
    }

    @Test
    fun `error message is set on exception`() = runTest {
        // Arrange
        coEvery { mockDailyChallengeManager.getTodayChallenge() } throws Exception("Network error")
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress()
        coEvery { mockDailyChallengeManager.getStats() } returns emptyMap()
        coEvery { mockDailyChallengeManager.isTodayChallengeCompleted() } returns false
        coEvery { mockDailyChallengeManager.getStreakStatus() } returns Pair(0, 0)

        // Act
        viewModel = DailyChallengeViewModel(mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.uiState.value.errorMessage.isNotEmpty())
    }
}
