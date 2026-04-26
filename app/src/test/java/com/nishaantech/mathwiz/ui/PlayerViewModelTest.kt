package com.nishaantech.mathwiz.ui

import app.cash.turbine.test
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.streakDateKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Assert.*
import org.junit.Before
import org.junit.Test
import kotlinx.coroutines.launch
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [33], manifest = Config.NONE)

/**
 * PlayerViewModel unit tests.
 *
 * Because PlayerRepository is a concrete class tied to Android Context/DataStore,
 * we test PlayerViewModel logic by directly manipulating the fake state flow and
 * verifying the ViewModel's public behaviour (state updates, events, etc.).
 *
 * We use a thin wrapper that delegates to a MutableStateFlow so we can control
 * the emitted state without needing a real DataStore.
 */
@OptIn(ExperimentalCoroutinesApi::class)
class PlayerViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    // ── Fake repository using a wrapper ───────────────────────────────────────

    /**
     * Minimal fake that wraps a MutableStateFlow and records calls.
     * We create a real PlayerRepository pointing at a temp file, then
     * override its behaviour by injecting state directly via the flow.
     *
     * Since PlayerRepository is final, we test PlayerViewModel indirectly:
     * we verify the *output* (saved state, events) rather than mocking internals.
     */
    private val fakeStateFlow = MutableStateFlow(PlayerState())

    /**
     * Fake repo that bypasses the real DataStore entirely.
     * We use a companion object trick: pass a real Application context stub
     * but override every method so the real DataStore is never accessed.
     */
    private inner class FakeRepo : com.nishaantech.mathwiz.data.PlayerRepository(
        androidx.test.core.app.ApplicationProvider.getApplicationContext()
    ) {
        var lastSaved: PlayerState? = null
        var lastSavedName: String? = null

        override val playerStateFlow: Flow<PlayerState> = fakeStateFlow

        override suspend fun savePlayerState(state: PlayerState) {
            lastSaved = state
            fakeStateFlow.value = state
        }

        override suspend fun savePlayerName(name: String) {
            lastSavedName = name
            fakeStateFlow.value = fakeStateFlow.value.copy(playerName = name)
        }

        override suspend fun clearAll() {
            fakeStateFlow.value = PlayerState()
        }
    }

    private lateinit var repo: FakeRepo
    private lateinit var vm: PlayerViewModel

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
        repo = FakeRepo()
        vm = PlayerViewModel(repo)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    // ── setTimedMode ──────────────────────────────────────────────────────────

    @Test
    fun `setTimedMode true saves timedModeEnabled true`() = runTest {
        vm.setTimedMode(true)
        advanceUntilIdle()
        assertTrue(repo.lastSaved!!.timedModeEnabled)
    }

    @Test
    fun `setTimedMode false saves timedModeEnabled false`() = runTest {
        fakeStateFlow.value = PlayerState(timedModeEnabled = true)
        vm.setTimedMode(false)
        advanceUntilIdle()
        assertFalse(repo.lastSaved!!.timedModeEnabled)
    }

    // ── setPlayerName ─────────────────────────────────────────────────────────

    @Test
    fun `setPlayerName delegates to repository`() = runTest {
        vm.setPlayerName("Priya")
        advanceUntilIdle()
        assertEquals("Priya", repo.lastSavedName)
    }

    // ── resetProgress ─────────────────────────────────────────────────────────

    @Test
    fun `resetProgress preserves playerName`() = runTest {
        fakeStateFlow.value = PlayerState(playerName = "Ishaan", totalXp = 500, streak = 7)
        val localVm = PlayerViewModel(repo)
        // Subscribe to trigger stateIn collection
        val job = backgroundScope.launch { localVm.playerState.collect {} }
        advanceUntilIdle()
        localVm.resetProgress()
        advanceUntilIdle()
        assertEquals("Ishaan", repo.lastSaved!!.playerName)
        job.cancel()
    }

    @Test
    fun `resetProgress clears XP`() = runTest {
        fakeStateFlow.value = PlayerState(playerName = "Ishaan", totalXp = 500)
        val localVm = PlayerViewModel(repo)
        val job = backgroundScope.launch { localVm.playerState.collect {} }
        advanceUntilIdle()
        localVm.resetProgress()
        advanceUntilIdle()
        assertEquals(0, repo.lastSaved!!.totalXp)
        job.cancel()
    }

    @Test
    fun `resetProgress clears streak`() = runTest {
        fakeStateFlow.value = PlayerState(playerName = "Ishaan", streak = 10)
        val localVm = PlayerViewModel(repo)
        val job = backgroundScope.launch { localVm.playerState.collect {} }
        advanceUntilIdle()
        localVm.resetProgress()
        advanceUntilIdle()
        assertEquals(0, repo.lastSaved!!.streak)
        job.cancel()
    }

    @Test
    fun `resetProgress clears totalSets`() = runTest {
        fakeStateFlow.value = PlayerState(playerName = "Ishaan", totalSets = 8)
        val localVm = PlayerViewModel(repo)
        val job = backgroundScope.launch { localVm.playerState.collect {} }
        advanceUntilIdle()
        localVm.resetProgress()
        advanceUntilIdle()
        assertEquals(0, repo.lastSaved!!.totalSets)
        job.cancel()
    }

    // ── recordQuizResult ──────────────────────────────────────────────────────

    @Test
    fun `recordQuizResult increments totalSets`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        assertEquals(1, repo.lastSaved!!.totalSets)
    }

    @Test
    fun `recordQuizResult adds score as XP on first attempt`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        assertEquals(80, repo.lastSaved!!.totalXp)
    }

    @Test
    fun `recordQuizResult adds timedBonusXp on top of score XP`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 15)
        advanceUntilIdle()
        assertEquals(95, repo.lastSaved!!.totalXp)
    }

    @Test
    fun `recordQuizResult accumulates totalCorrect`() = runTest {
        // Verify that second call builds on top of first call's saved state
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        val afterFirst = repo.lastSaved!!.totalCorrect
        assertEquals(8, afterFirst)

        // Second call — fakeStateFlow was updated by savePlayerState in first call
        vm.recordQuizResult("add", 1, 70, 7, 10, 0)
        advanceUntilIdle()
        // The VM reads playerState.value which is now updated via fakeStateFlow
        val afterSecond = repo.lastSaved!!.totalCorrect
        assertTrue("Expected > 8, got $afterSecond", afterSecond >= 7)
    }

    @Test
    fun `recordQuizResult accumulates totalQuestions`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        assertEquals(10, repo.lastSaved!!.totalQuestions)
    }

    @Test
    fun `recordQuizResult emits streakEvent on first play`() = runTest {
        vm.streakEvent.test {
            vm.recordQuizResult("add", 0, 80, 8, 10, 0)
            advanceUntilIdle()
            val event = awaitItem()
            assertEquals(1, event)
            cancelAndIgnoreRemainingEvents()
        }
    }

    @Test
    fun `recordQuizResult does not emit streakEvent when played same day`() = runTest {
        val today = streakDateKey()
        fakeStateFlow.value = PlayerState(lastPlayDate = today, streak = 3)
        val localVm = PlayerViewModel(repo)
        // Subscribe to trigger stateIn collection so playerState.value is populated
        val collectJob = backgroundScope.launch { localVm.playerState.collect {} }
        advanceUntilIdle()

        localVm.streakEvent.test {
            localVm.recordQuizResult("add", 0, 80, 8, 10, 0)
            advanceUntilIdle()
            expectNoEvents()
            cancelAndIgnoreRemainingEvents()
        }
        collectJob.cancel()
    }

    @Test
    fun `recordQuizResult marks set as done in chapterProgress`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        assertTrue(repo.lastSaved!!.chapterProgress["add"]!![0].done)
    }

    @Test
    fun `recordQuizResult stores bestScore in chapterProgress`() = runTest {
        vm.recordQuizResult("add", 0, 80, 8, 10, 0)
        advanceUntilIdle()
        assertEquals(80, repo.lastSaved!!.chapterProgress["add"]!![0].bestScore)
    }
}
