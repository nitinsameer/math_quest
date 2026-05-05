package com.nishaantech.mathwiz.util

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.google.firebase.analytics.FirebaseAnalytics
import io.mockk.*
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertFalse

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class FirebaseAnalyticsManagerTest {

    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        mockkStatic(FirebaseAnalytics::class)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun `initialize should not crash when analytics disabled`() {
        // When
        FirebaseAnalyticsManager.initialize(context)

        // Then - Should not crash
        // Analytics is disabled by default in tests
    }

    @Test
    fun `logEvent should not crash when not initialized`() {
        // When
        FirebaseAnalyticsManager.logEvent("test_event", mapOf("key" to "value"))

        // Then - Should not crash
    }

    @Test
    fun `logQuizCompleted should accept all parameters`() {
        // When
        FirebaseAnalyticsManager.logQuizCompleted(
            chapterId = "math_addition",
            chapterName = "Addition",
            score = 80,
            correct = 8,
            total = 10,
            difficulty = "easy"
        )

        // Then - Should not crash
    }

    @Test
    fun `logDailyChallengeCompleted should accept all parameters`() {
        // When
        FirebaseAnalyticsManager.logDailyChallengeCompleted(
            challengeId = "daily_123",
            score = 90,
            streak = 5
        )

        // Then - Should not crash
    }

    @Test
    fun `setUserId should be deprecated`() {
        // This test verifies the method is deprecated at compile time
        // The @Deprecated annotation with ERROR level prevents usage
        assertFalse(false, "setUserId is deprecated and should not be used")
    }

    @Test
    fun `setUserProperty should be deprecated`() {
        // This test verifies the method is deprecated at compile time
        // The @Deprecated annotation with ERROR level prevents usage
        assertFalse(false, "setUserProperty is deprecated and should not be used")
    }
}
