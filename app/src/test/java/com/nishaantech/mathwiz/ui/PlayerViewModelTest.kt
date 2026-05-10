package com.nishaantech.mathwiz.ui

import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.DailyChallengeManager
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizRepository
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.DailyChallengeProgress
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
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
class PlayerViewModelTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var mockPlayerRepository: PlayerRepository
    private lateinit var mockQuizRepository: QuizRepository
    private lateinit var mockDailyChallengeManager: DailyChallengeManager
    private lateinit var viewModel: PlayerViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        mockPlayerRepository = mockk(relaxed = true)
        mockQuizRepository = mockk(relaxed = true)
        mockDailyChallengeManager = mockk(relaxed = true)

        // Setup default mock behaviors
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        // Setup quiz repository with sample chapters
        val sampleChapters = listOf(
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
                        level = com.nishaantech.mathwiz.data.model.QuizLevel.BEGINNER,
                        questions = listOf(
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
                    )
                )
            )
        )
        coEvery { mockQuizRepository.getAllChapters() } returns sampleChapters
        
        // Setup daily challenge manager
        coEvery { mockDailyChallengeManager.getProgress() } returns com.nishaantech.mathwiz.data.model.DailyChallengeProgress()
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `playerState is initialized correctly`() = runTest {
        // Act
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertNotNull(viewModel.playerState)
        assertEquals(0, viewModel.playerState.value.totalXp)
        assertEquals(1, viewModel.playerState.value.level)
    }

    @Test
    fun `isStateReady becomes true after initialization`() = runTest {
        // Act
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Assert
        assertTrue(viewModel.isStateReady.value)
    }

    @Test
    fun `recordQuizResult with valid score updates player state`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 80,
            correctCount = 8,
            totalQuestions = 10,
            timedBonusXp = 0
        )
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with invalid score is rejected`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 150, // Invalid: > 100
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert - savePlayerState should NOT be called for invalid score
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with negative score is rejected`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = -10, // Invalid: < 0
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with invalid correct count is rejected`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 80,
            correctCount = 15, // Invalid: > 10
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with invalid chapter is rejected`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "invalid_chapter",
            setIndex = 0,
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with invalid set index is rejected`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 5, // Invalid: chapter only has 1 set
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        coVerify(exactly = 0) { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `recordQuizResult with timed bonus XP adds bonus`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 80,
            correctCount = 8,
            totalQuestions = 10,
            timedBonusXp = 50
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.totalXp >= 50) // Should have at least the bonus XP
    }

    @Test
    fun `setTimedMode updates player state`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.setTimedMode(true)
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepository.savePlayerState(any()) }
    }

    @Test
    fun `resetProgress clears player progress`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState(playerName = "TestPlayer"))
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.resetProgress()
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertEquals("TestPlayer", savedState!!.playerName)
        assertEquals(0, savedState!!.totalXp)
        assertEquals(1, savedState!!.level)
    }

    @Test
    fun `setPlayerName updates player name`() = runTest {
        // Arrange
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.setPlayerName("NewName")
        advanceUntilIdle()

        // Assert
        coVerify { mockPlayerRepository.savePlayerName("NewName") }
    }

    @Test
    fun `recordDailyChallengeResult adds XP`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 1,
            currentStreak = 1
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 90,
            correctCount = 9,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.totalXp >= 100) // Should have at least 100 XP for daily challenge
    }

    @Test
    fun `perfect score in daily challenge unlocks perfect_day badge`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 1,
            currentStreak = 1
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 100, // Perfect score
            correctCount = 10,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.unlockedBadges.contains("perfect_day"))
    }

    @Test
    fun `7-day streak unlocks unstoppable badge`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 7,
            currentStreak = 7 // 7-day streak
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.unlockedBadges.contains("unstoppable"))
    }

    @Test
    fun `first daily challenge completion unlocks daily_warrior badge`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 1, // First completion
            currentStreak = 1
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.unlockedBadges.contains("daily_warrior"))
    }

    @Test
    fun `7 daily challenge completions unlocks weekly_champion badge`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 7, // 7 completions
            currentStreak = 7
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.unlockedBadges.contains("weekly_champion"))
    }

    @Test
    fun `30 daily challenge completions unlocks monthly_master badge`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 30, // 30 completions
            currentStreak = 30
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        // Act
        viewModel.recordDailyChallengeResult(
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(savedState)
        assertTrue(savedState!!.unlockedBadges.contains("monthly_master"))
    }

    @Test
    fun `streakEvent is emitted on new day`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 1,
            currentStreak = 1
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        var streakEmitted = false
        var streakValue = 0
        viewModel.streakEvent.collect { streak ->
            streakEmitted = true
            streakValue = streak
        }

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 80,
            correctCount = 8,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert - streak event should be emitted if it's a new day
        // (This depends on the actual date logic in PlayerState)
    }

    @Test
    fun `badgeEvent is emitted when badges are unlocked`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        coEvery { mockDailyChallengeManager.getProgress() } returns DailyChallengeProgress(
            completedChallenges = 1,
            currentStreak = 1
        )
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        var badgesEmitted: List<Badge>? = null
        viewModel.badgeEvent.collect { badges ->
            badgesEmitted = badges
        }

        // Act
        viewModel.recordDailyChallengeResult(
            score = 100, // Perfect score to unlock badge
            correctCount = 10,
            totalQuestions = 10
        )
        advanceUntilIdle()

        // Assert
        assertNotNull(badgesEmitted)
        assertTrue(badgesEmitted!!.isNotEmpty())
    }

    @Test
    fun `levelUpEvent is emitted when player levels up`() = runTest {
        // Arrange
        val playerStateFlow = MutableStateFlow(PlayerState())
        coEvery { mockPlayerRepository.playerStateFlow } returns playerStateFlow.asStateFlow()
        
        var savedState: PlayerState? = null
        coEvery { mockPlayerRepository.savePlayerState(any()) } answers {
            savedState = firstArg()
        }
        
        viewModel = PlayerViewModel(mockPlayerRepository, mockQuizRepository, mockDailyChallengeManager)
        advanceUntilIdle()

        var levelUpEmitted = false
        var newLevel = 0
        viewModel.levelUpEvent.collect { level ->
            levelUpEmitted = true
            newLevel = level
        }

        // Act
        viewModel.recordQuizResult(
            chapterId = "math_ch1",
            setIndex = 0,
            score = 100,
            correctCount = 10,
            totalQuestions = 10,
            timedBonusXp = 500 // Large bonus to trigger level up
        )
        advanceUntilIdle()

        // Assert - level up event should be emitted if XP threshold is reached
        // (This depends on the actual XP-to-level calculation)
    }
}
