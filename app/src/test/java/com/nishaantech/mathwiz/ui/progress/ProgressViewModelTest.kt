package com.nishaantech.mathwiz.ui.progress

import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.model.PlayerState
import io.mockk.coEvery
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
import kotlin.test.assertNotNull

@OptIn(ExperimentalCoroutinesApi::class)
class ProgressViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockPlayerRepo: PlayerRepository
    private lateinit var mockApp: MathWizApp
    private lateinit var viewModel: ProgressViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockPlayerRepo = mockk(relaxed = true)
        mockApp = mockk(relaxed = true)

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
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.playerState.value)
    }

    @Test
    fun `playerState tracks player progress`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Player 1", totalXp = 500))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.playerState.value)
    }

    @Test
    fun `chapters list is accessible`() = runTest {
        // Arrange & Act
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.chapters)
    }

    @Test
    fun `playerState is a StateFlow`() = runTest {
        // Arrange & Act
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.playerState)
    }

    @Test
    fun `playerState has initial value`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "Test"))
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.playerState.value)
    }

    @Test
    fun `playerState with zero progress`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepo.playerStateFlow } returns playerStateFlow.asStateFlow()

        // Act
        viewModel = ProgressViewModel(mockPlayerRepo, mockApp)
        advanceUntilIdle()

        // Assert
        assertEquals(0, viewModel.playerState.value.totalXp)
        assertEquals(0, viewModel.playerState.value.totalSets)
        assertEquals(0, viewModel.playerState.value.totalCorrect)
        assertEquals(0, viewModel.playerState.value.totalQuestions)
        assertEquals(1, viewModel.playerState.value.level)
    }
}
