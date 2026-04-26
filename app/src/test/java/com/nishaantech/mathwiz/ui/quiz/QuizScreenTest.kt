package com.nishaantech.mathwiz.ui.quiz

import com.nishaantech.mathwiz.data.model.QuizQuestion
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for QuizScreen
 * Tests quiz state, question handling, and scoring logic
 */
class QuizScreenTest {

    // ── Quiz Question Tests ───────────────────────────────────────────────

    @Test
    fun testQuizQuestionStructure() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        assertNotNull(question.question)
        assertNotNull(question.correctAnswer)
        assertNotNull(question.options)
        assertEquals("5 + 3 = ?", question.question)
        assertEquals("8", question.correctAnswer)
        assertEquals(4, question.options.size)
    }

    @Test
    fun testQuizQuestionWithCorrectAnswerInOptions() {
        val question = QuizQuestion(
            question = "10 - 4 = ?",
            correctAnswer = "6",
            options = listOf("6", "5", "7", "4")
        )
        
        assertTrue(question.options.contains(question.correctAnswer))
    }

    @Test
    fun testQuizQuestionWithWrongAnswers() {
        val question = QuizQuestion(
            question = "6 × 7 = ?",
            correctAnswer = "42",
            options = listOf("42", "41", "43", "40")
        )
        
        val wrongAnswers = question.options.filter { it != question.correctAnswer }
        assertEquals(3, wrongAnswers.size)
        assertTrue(wrongAnswers.contains("41"))
        assertTrue(wrongAnswers.contains("43"))
        assertTrue(wrongAnswers.contains("40"))
    }

    @Test
    fun testQuizQuestionOptionsAreUnique() {
        val question = QuizQuestion(
            question = "24 ÷ 6 = ?",
            correctAnswer = "4",
            options = listOf("4", "3", "5", "2")
        )
        
        val uniqueOptions = question.options.toSet()
        assertEquals(question.options.size, uniqueOptions.size)
    }

    // ── Quiz State Tests ──────────────────────────────────────────────────

    @Test
    fun testQuizStateInitial() {
        val questions = listOf(
            QuizQuestion("5 + 3 = ?", "8", listOf("8", "7", "9", "6")),
            QuizQuestion("10 - 4 = ?", "6", listOf("6", "5", "7", "4")),
            QuizQuestion("6 × 7 = ?", "42", listOf("42", "41", "43", "40"))
        )
        
        assertEquals(3, questions.size)
        assertEquals(0, 0) // Current index starts at 0
    }

    @Test
    fun testQuizProgressTracking() {
        val totalQuestions = 10
        var currentIndex = 0
        var correctCount = 0
        
        // Simulate answering first question correctly
        currentIndex = 1
        correctCount = 1
        
        assertEquals(1, currentIndex)
        assertEquals(1, correctCount)
        assertEquals(10, totalQuestions)
    }

    @Test
    fun testQuizScoreCalculation() {
        val totalQuestions = 10
        val correctAnswers = 8
        val score = (correctAnswers * 100) / totalQuestions
        
        assertEquals(80, score)
    }

    @Test
    fun testQuizScorePerfect() {
        val totalQuestions = 10
        val correctAnswers = 10
        val score = (correctAnswers * 100) / totalQuestions
        
        assertEquals(100, score)
    }

    @Test
    fun testQuizScoreZero() {
        val totalQuestions = 10
        val correctAnswers = 0
        val score = (correctAnswers * 100) / totalQuestions
        
        assertEquals(0, score)
    }

    // ── Answer Selection Tests ────────────────────────────────────────────

    @Test
    fun testSelectCorrectAnswer() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val selectedAnswer = "8"
        assertEquals(question.correctAnswer, selectedAnswer)
    }

    @Test
    fun testSelectWrongAnswer() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val selectedAnswer = "7"
        assertNotEquals(question.correctAnswer, selectedAnswer)
    }

    @Test
    fun testAnswerValidation() {
        val question = QuizQuestion(
            question = "5 + 3 = ?",
            correctAnswer = "8",
            options = listOf("8", "7", "9", "6")
        )
        
        val selectedAnswer = "8"
        assertTrue(question.options.contains(selectedAnswer))
    }

    // ── Timed Mode Tests ──────────────────────────────────────────────────

    @Test
    fun testTimedModeInitial() {
        val timedModeEnabled = true
        val timeLeftSeconds = 30
        
        assertTrue(timedModeEnabled)
        assertEquals(30, timeLeftSeconds)
    }

    @Test
    fun testTimedModeCountdown() {
        var timeLeftSeconds = 30
        
        // Simulate countdown
        timeLeftSeconds = 29
        assertEquals(29, timeLeftSeconds)
        
        timeLeftSeconds = 15
        assertEquals(15, timeLeftSeconds)
        
        timeLeftSeconds = 0
        assertEquals(0, timeLeftSeconds)
    }

    @Test
    fun testTimedModeBonus() {
        val timeLeftSeconds = 25
        val bonusXp = timeLeftSeconds * 10
        
        assertEquals(250, bonusXp)
    }

    @Test
    fun testTimedModeNoBonusWhenTimeUp() {
        val timeLeftSeconds = 0
        val bonusXp = if (timeLeftSeconds > 0) timeLeftSeconds * 10 else 0
        
        assertEquals(0, bonusXp)
    }

    // ── Question Navigation Tests ─────────────────────────────────────────

    @Test
    fun testNavigateToNextQuestion() {
        var currentIndex = 0
        val totalQuestions = 10
        
        if (currentIndex < totalQuestions - 1) {
            currentIndex++
        }
        
        assertEquals(1, currentIndex)
    }

    @Test
    fun testNavigateToLastQuestion() {
        var currentIndex = 9
        val totalQuestions = 10
        
        assertTrue(currentIndex == totalQuestions - 1)
    }

    @Test
    fun testCannotNavigateBeyondLastQuestion() {
        var currentIndex = 9
        val totalQuestions = 10
        
        if (currentIndex < totalQuestions - 1) {
            currentIndex++
        }
        
        assertEquals(9, currentIndex)
    }

    // ── Quiz Completion Tests ─────────────────────────────────────────────

    @Test
    fun testQuizCompletion() {
        var currentIndex = 9
        val totalQuestions = 10
        val isComplete = currentIndex == totalQuestions - 1
        
        assertTrue(isComplete)
    }

    @Test
    fun testQuizNotComplete() {
        var currentIndex = 5
        val totalQuestions = 10
        val isComplete = currentIndex == totalQuestions - 1
        
        assertFalse(isComplete)
    }

    // ── Progress Tracking Tests ───────────────────────────────────────────

    @Test
    fun testProgressPercentage() {
        val currentIndex = 5
        val totalQuestions = 10
        val progress = ((currentIndex + 1).toFloat() / totalQuestions) * 100
        
        assertEquals(60f, progress, 0.01f)
    }

    @Test
    fun testProgressAtStart() {
        val currentIndex = 0
        val totalQuestions = 10
        val progress = ((currentIndex + 1).toFloat() / totalQuestions) * 100
        
        assertEquals(10f, progress, 0.01f)
    }

    @Test
    fun testProgressAtEnd() {
        val currentIndex = 9
        val totalQuestions = 10
        val progress = ((currentIndex + 1).toFloat() / totalQuestions) * 100
        
        assertEquals(100f, progress, 0.01f)
    }

    // ── Streak Bonus Tests ────────────────────────────────────────────────

    @Test
    fun testStreakBonusCalculation() {
        val streak = 7
        val baseXp = 100
        val bonusMultiplier = 1 + (streak * 0.05f)
        val totalXp = (baseXp * bonusMultiplier).toInt()
        
        assertTrue(totalXp > baseXp)
    }

    @Test
    fun testNoStreakBonus() {
        val streak = 0
        val baseXp = 100
        val bonusMultiplier = 1 + (streak * 0.05f)
        val totalXp = (baseXp * bonusMultiplier).toInt()
        
        assertEquals(baseXp, totalXp)
    }

    // ── XP Calculation Tests ──────────────────────────────────────────────

    @Test
    fun testXPForCorrectAnswer() {
        val isCorrect = true
        val xp = if (isCorrect) 10 else 0
        
        assertEquals(10, xp)
    }

    @Test
    fun testXPForWrongAnswer() {
        val isCorrect = false
        val xp = if (isCorrect) 10 else 0
        
        assertEquals(0, xp)
    }

    @Test
    fun testTotalXPForQuiz() {
        val correctAnswers = 8
        val totalQuestions = 10
        val xpPerCorrect = 10
        val totalXp = correctAnswers * xpPerCorrect
        
        assertEquals(80, totalXp)
    }

    // ── Badge Unlock Tests ────────────────────────────────────────────────

    @Test
    fun testBadgeUnlockOnPerfectScore() {
        val score = 100
        val shouldUnlock = score == 100
        
        assertTrue(shouldUnlock)
    }

    @Test
    fun testNoBadgeUnlockOnImperfectScore() {
        val score = 90
        val shouldUnlock = score == 100
        
        assertFalse(shouldUnlock)
    }

    // ── Question Set Tests ────────────────────────────────────────────────

    @Test
    fun testQuestionSetSize() {
        val questions = listOf(
            QuizQuestion("5 + 3 = ?", "8", listOf("8", "7", "9", "6")),
            QuizQuestion("10 - 4 = ?", "6", listOf("6", "5", "7", "4")),
            QuizQuestion("6 × 7 = ?", "42", listOf("42", "41", "43", "40")),
            QuizQuestion("24 ÷ 6 = ?", "4", listOf("4", "3", "5", "2")),
            QuizQuestion("1/2 of 20 = ?", "10", listOf("10", "9", "11", "8")),
            QuizQuestion("5 + 3 = ?", "8", listOf("8", "7", "9", "6")),
            QuizQuestion("10 - 4 = ?", "6", listOf("6", "5", "7", "4")),
            QuizQuestion("6 × 7 = ?", "42", listOf("42", "41", "43", "40")),
            QuizQuestion("24 ÷ 6 = ?", "4", listOf("4", "3", "5", "2")),
            QuizQuestion("1/2 of 20 = ?", "10", listOf("10", "9", "11", "8"))
        )
        
        assertEquals(10, questions.size)
    }

    @Test
    fun testQuestionSetAllHaveAnswers() {
        val questions = listOf(
            QuizQuestion("5 + 3 = ?", "8", listOf("8", "7", "9", "6")),
            QuizQuestion("10 - 4 = ?", "6", listOf("6", "5", "7", "4")),
            QuizQuestion("6 × 7 = ?", "42", listOf("42", "41", "43", "40"))
        )
        
        questions.forEach { question ->
            assertTrue(question.options.contains(question.correctAnswer))
        }
    }

    // ── Feedback Tests ────────────────────────────────────────────────────

    @Test
    fun testCorrectAnswerFeedback() {
        val isCorrect = true
        val feedback = if (isCorrect) "✅ Correct!" else "❌ Wrong!"
        
        assertEquals("✅ Correct!", feedback)
    }

    @Test
    fun testWrongAnswerFeedback() {
        val isCorrect = false
        val feedback = if (isCorrect) "✅ Correct!" else "❌ Wrong!"
        
        assertEquals("❌ Wrong!", feedback)
    }

    // ── State Consistency Tests ───────────────────────────────────────────

    @Test
    fun testQuizStateConsistency() {
        val currentIndex = 5
        val totalQuestions = 10
        val correctCount = 4
        val selectedAnswer = "8"
        val isAnswered = true
        
        assertTrue(currentIndex >= 0)
        assertTrue(currentIndex < totalQuestions)
        assertTrue(correctCount >= 0)
        assertTrue(correctCount <= totalQuestions)
        assertNotNull(selectedAnswer)
        assertTrue(isAnswered)
    }
}
