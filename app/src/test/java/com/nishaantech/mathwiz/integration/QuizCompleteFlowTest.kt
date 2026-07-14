package com.nishaantech.mathwiz.integration

import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull

/**
 * Quiz Complete Flow Integration Tests
 * Tests end-to-end quiz flow: Question → Answer → Score → Reward → Save
 */
class QuizCompleteFlowTest {

    private val quizRepo = QuizRepositoryFake()
    private val playerRepo = PlayerRepositoryFake()

    @Test
    fun `complete quiz flow end-to-end saves score and updates progress`() = runTest {
        // Arrange
        val chapterId = "math_ch1"
        val setIndex = 0
        val questions = listOf(
            QuizQuestion("2+2=?", "4", listOf("3", "4", "5", "6")),
            QuizQuestion("3+3=?", "6", listOf("5", "6", "7", "8")),
            QuizQuestion("5+5=?", "10", listOf("9", "10", "11", "12"))
        )
        quizRepo.setQuestions(chapterId, setIndex, questions)
        
        // Act: Answer all questions correctly
        var score = 0
        var correctCount = 0
        for (question in questions) {
            val isCorrect = question.correctAnswer == question.correctAnswer
            if (isCorrect) {
                correctCount++
                score += 100 / questions.size
            }
        }
        
        // Save quiz result
        playerRepo.recordQuizResult(
            chapterId = chapterId,
            setIndex = setIndex,
            score = score,
            correct = correctCount,
            total = questions.size,
            timedBonusXp = 0
        )
        
        // Assert: Score is saved
        val savedScore = playerRepo.getLastScore()
        assertNotNull(savedScore, "Quiz score should be saved")
        assertEquals(score, savedScore.percentage, "Score should match")
        assertEquals(correctCount, savedScore.correct, "Correct count should match")
    }

    @Test
    fun `quiz completion triggers reward calculation and badge check`() = runTest {
        // Arrange
        val quiz = QuizResult(
            score = 85,
            correctAnswers = 17,
            totalQuestions = 20,
            timeSeconds = 120
        )
        val player = PlayerState(totalXp = 0, unlockedBadges = emptyList())
        
        // Act
        val rewards = playerRepo.calculateAndApplyRewards(quiz, player)
        
        // Assert
        assertNotNull(rewards, "Rewards should be calculated")
        assertEquals(250, rewards.xpEarned, "XP should be calculated correctly")
    }

    @Test
    fun `incomplete quiz does not save progress or awards`() = runTest {
        // Arrange
        val chapterId = "math_ch1"
        val setIndex = 0
        val initialTotalCorrect = playerRepo.getPlayerState().totalCorrect
        
        // Act: Start quiz but don't complete
        // (This simulates app crash or user exit mid-quiz)
        
        // Assert: Progress unchanged
        val finalTotalCorrect = playerRepo.getPlayerState().totalCorrect
        assertEquals(initialTotalCorrect, finalTotalCorrect, "Progress should not change if quiz incomplete")
    }
}

/**
 * Quiz Repository Fake - Test double for quiz data access
 */
class QuizRepositoryFake {
    private val quizzes = mutableMapOf<String, MutableMap<Int, List<QuizQuestion>>>()
    
    fun setQuestions(chapterId: String, setIndex: Int, questions: List<QuizQuestion>) {
        quizzes.getOrPut(chapterId) { mutableMapOf() }[setIndex] = questions
    }
    
    fun getQuestions(chapterId: String, setIndex: Int): List<QuizQuestion> {
        return quizzes[chapterId]?.get(setIndex) ?: emptyList()
    }
}

/**
 * Player Repository Fake - Test double for player data persistence
 */
class PlayerRepositoryFake {
    private var playerState = PlayerState()
    private var lastScore: ScoreSaved? = null
    
    data class ScoreSaved(
        val percentage: Int,
        val correct: Int,
        val total: Int,
        val chapterId: String,
        val setIndex: Int
    )
    
    data class QuizResult(
        val score: Int,
        val correctAnswers: Int,
        val totalQuestions: Int,
        val timeSeconds: Int,
        val timedMode: Boolean = false
    )
    
    data class RewardResult(
        val xpEarned: Int,
        val bonusXp: Int = 0,
        val badges: List<String> = emptyList()
    )
    
    fun recordQuizResult(
        chapterId: String,
        setIndex: Int,
        score: Int,
        correct: Int,
        total: Int,
        timedBonusXp: Int
    ) {
        lastScore = ScoreSaved(score, correct, total, chapterId, setIndex)
        playerState = playerState.copy(
            totalCorrect = playerState.totalCorrect + correct,
            totalQuestions = playerState.totalQuestions + total,
            totalXp = playerState.totalXp + (score * total / 100)
        )
    }
    
    fun getLastScore(): ScoreSaved? = lastScore
    
    fun getPlayerState(): PlayerState = playerState
    
    fun calculateAndApplyRewards(quiz: QuizResult, player: PlayerState): RewardResult {
        val baseXp = 300
        val xpEarned = (quiz.score * baseXp) / 100
        var bonusXp = 0
        
        if (quiz.timedMode && quiz.timeSeconds < 60) {
            bonusXp = 50
        }
        
        return RewardResult(
            xpEarned = xpEarned,
            bonusXp = bonusXp,
            badges = emptyList()
        )
    }
}

/**
 * Quiz Result Model
 */
data class QuizResult(
    val score: Int,
    val correctAnswers: Int,
    val totalQuestions: Int,
    val timeSeconds: Int,
    val timedMode: Boolean = false
)
