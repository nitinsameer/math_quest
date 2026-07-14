package com.nishaantech.mathwiz.integration

import com.nishaantech.mathwiz.data.model.PlayerState
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Offline Quiz Handler Tests
 * Tests offline quiz flow and sync-on-reconnect
 */
class OfflineQuizHandlerTest {

    private val offlineHandler = OfflineQuizHandler()
    private val playerRepo = PlayerRepositoryFake()

    @Test
    fun `quiz can be completed offline without network`() = runTest {
        // Arrange
        offlineHandler.setOnline(false)
        val quiz = QuizResult(score = 85, correctAnswers = 17, totalQuestions = 20, timeSeconds = 120)
        
        // Act
        val saved = offlineHandler.saveQuizResult(quiz, "math_ch1", 0)
        
        // Assert
        assertTrue(saved, "Quiz should save offline")
        assertTrue(offlineHandler.hasPendingSync(), "Should have pending sync")
    }

    @Test
    fun `offline quiz syncs when reconnected to internet`() = runTest {
        // Arrange
        offlineHandler.setOnline(false)
        val quiz = QuizResult(score = 85, correctAnswers = 17, totalQuestions = 20, timeSeconds = 120)
        offlineHandler.saveQuizResult(quiz, "math_ch1", 0)
        
        // Act: Reconnect
        offlineHandler.setOnline(true)
        val synced = offlineHandler.syncPendingQuizzes()
        
        // Assert
        assertTrue(synced, "Should sync when online")
        assertFalse(offlineHandler.hasPendingSync(), "Should clear pending sync after success")
    }
}

/**
 * Offline Quiz Handler - Fake implementation
 */
class OfflineQuizHandler {
    private var isOnline = true
    private val pendingQuizzes = mutableListOf<PendingQuiz>()
    
    data class PendingQuiz(
        val quiz: QuizResult,
        val chapterId: String,
        val setIndex: Int
    )
    
    fun setOnline(online: Boolean) {
        isOnline = online
    }
    
    fun saveQuizResult(quiz: QuizResult, chapterId: String, setIndex: Int): Boolean {
        return if (isOnline) {
            true // Would save to backend
        } else {
            pendingQuizzes.add(PendingQuiz(quiz, chapterId, setIndex))
            true // Saved locally
        }
    }
    
    fun hasPendingSync(): Boolean = pendingQuizzes.isNotEmpty()
    
    fun syncPendingQuizzes(): Boolean {
        if (!isOnline) return false
        // Sync all pending quizzes
        pendingQuizzes.clear()
        return true
    }
}
