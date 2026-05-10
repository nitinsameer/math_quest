package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.ChapterAccuracy
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.QuizLevel
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class AdaptiveDifficultyManagerTest {

    @Test
    fun `getRecommendedLevel returns BEGINNER for low accuracy`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val level = AdaptiveDifficultyManager.getRecommendedLevel(playerState, "ch1")

        // Assert
        assertEquals(QuizLevel.BEGINNER, level)
    }

    @Test
    fun `getRecommendedLevel returns INTERMEDIATE for medium accuracy`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 6,
                    totalQuestions = 10,
                    lastScore = 60,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val level = AdaptiveDifficultyManager.getRecommendedLevel(playerState, "ch1")

        // Assert
        assertEquals(QuizLevel.INTERMEDIATE, level)
    }

    @Test
    fun `getRecommendedLevel returns PRO for high accuracy`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 9,
                    totalQuestions = 10,
                    lastScore = 90,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val level = AdaptiveDifficultyManager.getRecommendedLevel(playerState, "ch1")

        // Assert
        assertEquals(QuizLevel.PRO, level)
    }

    @Test
    fun `getRecommendedLevel returns BEGINNER for no data`() {
        // Arrange
        val playerState = PlayerState(chapterAccuracy = emptyMap())

        // Act
        val level = AdaptiveDifficultyManager.getRecommendedLevel(playerState, "ch1")

        // Assert
        assertEquals(QuizLevel.BEGINNER, level)
    }

    @Test
    fun `getWeakTopics returns chapters with accuracy below 60%`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 2,
                    markedAsWeak = true
                ),
                "ch2" to ChapterAccuracy(
                    totalCorrect = 8,
                    totalQuestions = 10,
                    lastScore = 80,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val weakTopics = AdaptiveDifficultyManager.getWeakTopics(playerState)

        // Assert
        assertEquals(1, weakTopics.size)
        assertEquals("ch1", weakTopics[0].first)
    }

    @Test
    fun `shouldPrioritizeChapter returns true for weak topics`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 2,
                    markedAsWeak = true
                )
            )
        )

        // Act
        val shouldPrioritize = AdaptiveDifficultyManager.shouldPrioritizeChapter(playerState, "ch1")

        // Assert
        assertTrue(shouldPrioritize)
    }

    @Test
    fun `shouldPrioritizeChapter returns false for strong topics`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 9,
                    totalQuestions = 10,
                    lastScore = 90,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val shouldPrioritize = AdaptiveDifficultyManager.shouldPrioritizeChapter(playerState, "ch1")

        // Assert
        assertFalse(shouldPrioritize)
    }

    @Test
    fun `hasImproved returns true for accuracy above 70%`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 8,
                    totalQuestions = 10,
                    lastScore = 80,
                    totalAttempts = 2,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val hasImproved = AdaptiveDifficultyManager.hasImproved(playerState, "ch1")

        // Assert
        assertTrue(hasImproved)
    }

    @Test
    fun `getWeakAreaStatus returns WEAK for low accuracy`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 2,
                    markedAsWeak = true
                )
            )
        )

        // Act
        val status = AdaptiveDifficultyManager.getWeakAreaStatus(playerState, "ch1")

        // Assert
        assertEquals(WeakAreaStatus.WEAK, status)
    }

    @Test
    fun `getWeakAreaStatus returns MASTERED for high accuracy`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 9,
                    totalQuestions = 10,
                    lastScore = 90,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val status = AdaptiveDifficultyManager.getWeakAreaStatus(playerState, "ch1")

        // Assert
        assertEquals(WeakAreaStatus.MASTERED, status)
    }

    @Test
    fun `getNextRecommendedChapter prioritizes weak topics`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 2,
                    markedAsWeak = true
                ),
                "ch2" to ChapterAccuracy(
                    totalCorrect = 9,
                    totalQuestions = 10,
                    lastScore = 90,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val nextChapter = AdaptiveDifficultyManager.getNextRecommendedChapter(
            playerState,
            listOf("ch1", "ch2", "ch3")
        )

        // Assert
        assertEquals("ch1", nextChapter)
    }

    @Test
    fun `getDifficultyBadge returns correct badge for BEGINNER`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val badge = AdaptiveDifficultyManager.getDifficultyBadge(playerState, "ch1")

        // Assert
        assertTrue(badge.contains("Beginner"))
    }

    @Test
    fun `getAccuracyColor returns red for low accuracy`() {
        // Act
        val color = AdaptiveDifficultyManager.getAccuracyColor(30)

        // Assert
        assertEquals(0xFFEF4444L, color)
    }

    @Test
    fun `getAccuracyColor returns yellow for medium accuracy`() {
        // Act
        val color = AdaptiveDifficultyManager.getAccuracyColor(70)

        // Assert
        assertEquals(0xFFF59E0BL, color)
    }

    @Test
    fun `getAccuracyColor returns green for high accuracy`() {
        // Act
        val color = AdaptiveDifficultyManager.getAccuracyColor(90)

        // Assert
        assertEquals(0xFF10B981L, color)
    }

    @Test
    fun `getPerformanceMessage returns appropriate message for low accuracy`() {
        // Act
        val message = AdaptiveDifficultyManager.getPerformanceMessage(30)

        // Assert
        assertTrue(message.contains("Keep practicing"))
    }

    @Test
    fun `getPerformanceMessage returns appropriate message for high accuracy`() {
        // Act
        val message = AdaptiveDifficultyManager.getPerformanceMessage(90)

        // Assert
        assertTrue(message.contains("Excellent"))
    }

    @Test
    fun `getDetailedStatusMessage returns appropriate message for weak area`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 3,
                    totalQuestions = 10,
                    lastScore = 30,
                    totalAttempts = 2,
                    markedAsWeak = true
                )
            )
        )

        // Act
        val message = AdaptiveDifficultyManager.getDetailedStatusMessage(playerState, "ch1")

        // Assert
        assertTrue(message.contains("Weak area"))
    }

    @Test
    fun `getDetailedStatusMessage returns appropriate message for mastered topic`() {
        // Arrange
        val playerState = PlayerState(
            chapterAccuracy = mapOf(
                "ch1" to ChapterAccuracy(
                    totalCorrect = 9,
                    totalQuestions = 10,
                    lastScore = 90,
                    totalAttempts = 1,
                    markedAsWeak = false
                )
            )
        )

        // Act
        val message = AdaptiveDifficultyManager.getDetailedStatusMessage(playerState, "ch1")

        // Assert
        assertTrue(message.contains("mastered"))
    }
}
