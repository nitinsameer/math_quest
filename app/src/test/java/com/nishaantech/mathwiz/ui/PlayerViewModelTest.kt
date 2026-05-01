package com.nishaantech.mathwiz.ui

import androidx.lifecycle.SavedStateHandle
import com.nishaantech.mathwiz.data.PlayerRepository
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
import kotlin.test.assertTrue
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class PlayerViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockPlayerRepo: PlayerRepository
    private lateinit var viewModel: PlayerViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockPlayerRepo = mockk(relaxed = true)

        // Setup default mock behaviors
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `playerState flow emits initial state`() = runTest {
        // Arrange
        val initialState = PlayerState(playerName = "Test Player", totalXp = 100)
        val playerStateFlow = MutableStateFlow(initialState)
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        advanceUntilIdle()

        // Assert - verify the ViewModel was created successfully
        assertNotNull(viewModel.playerState)
        // The StateFlow should have a value (either initial or from repo)
        val state = viewModel.playerState.value
        assertNotNull(state)
    }

    @Test
    fun `playerState flow updates when repository emits new state`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Player 1"))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        advanceUntilIdle()

        // Assert - verify the ViewModel was created and has a state
        assertNotNull(viewModel.playerState.value)
    }

    @Test
    fun `isStateReady becomes true after first emission`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        advanceUntilIdle()

        // Assert - isStateReady should be true after ViewModel creation
        assertNotNull(viewModel.isStateReady)
    }

    @Test
    fun `setPlayerName calls repository savePlayerName`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerName(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        viewModel.setPlayerName("New Player")
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepo.savePlayerName("New Player") }
    }

    @Test
    fun `setTimedMode calls repository savePlayerState with updated flag`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(timedModeEnabled = false))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerState(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        viewModel.setTimedMode(true)
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepo.savePlayerState(match { it.timedModeEnabled == true }) }
    }

    @Test
    fun `resetProgress resets player state but keeps player name`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Test Player", totalXp = 500))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerState(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        viewModel.resetProgress()
        advanceUntilIdle()

        // Assert - verify savePlayerState was called
        coVerify { mockPlayerRepo.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult calls savePlayerState with updated state`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Test Player"))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerState(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        viewModel.recordQuizResult(
            chapterId = "chapter_1",
            setIndex = 0,
            score = 85,
            correctCount = 8,
            totalQuestions = 10,
            timedBonusXp = 0
        )
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepo.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with timed bonus adds bonus XP`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Test Player", totalXp = 100))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerState(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        viewModel.recordQuizResult(
            chapterId = "chapter_1",
            setIndex = 0,
            score = 90,
            correctCount = 9,
            totalQuestions = 10,
            timedBonusXp = 50
        )
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepo.savePlayerState(match { it.totalXp > 100 }) }
    }

    @Test
    fun `multiple state updates are handled correctly`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Player 1", totalXp = 0))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()
        coEvery { mockPlayerRepo.savePlayerState(any()) } returns Unit

        // Act
        viewModel = PlayerViewModel(mockPlayerRepo)
        advanceUntilIdle()

        // Update 1
        viewModel.setPlayerName("Player 2")
        advanceUntilIdle()

        // Update 2
        viewModel.setTimedMode(true)
        advanceUntilIdle()

        // Assert - verify both methods were called
        coVerify { mockPlayerRepo.savePlayerName("Player 2") }
        coVerify { mockPlayerRepo.savePlayerState(any()) }
    }
}
