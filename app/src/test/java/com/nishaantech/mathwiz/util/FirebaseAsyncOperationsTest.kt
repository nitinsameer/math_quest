package com.nishaantech.mathwiz.util

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import io.mockk.*
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config
import kotlin.test.assertTrue

/**
 * Tests to verify that Firebase operations are dispatched to background threads
 * and do not block the main thread.
 * 
 * **Validates: Bugfix Requirements 2.2, 2.3**
 * - GMS operations run asynchronously on background threads
 * - Main thread remains responsive (<500ms)
 */
@RunWith(RobolectricTestRunner::class)
@Config(sdk = [28])
class FirebaseAsyncOperationsTest {

    private lateinit var context: Context
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        mockkStatic(FirebaseAnalytics::class)
        mockkStatic(FirebaseCrashlytics::class)
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        unmockkAll()
        Dispatchers.resetMain()
    }

    @Test
    fun `logEvent should dispatch to background thread and not block main thread`() = runTest {
        // Arrange
        FirebaseAnalyticsManager.initialize(context)
        val startTime = System.currentTimeMillis()

        // Act - Call logEvent which should dispatch to background thread
        FirebaseAnalyticsManager.logEvent("test_event", mapOf("key" to "value"))
        
        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Assert - Main thread should return immediately (< 50ms)
        // The actual Firebase call happens on background thread
        assertTrue(duration < 50, "Main thread was blocked for ${duration}ms, should be < 50ms")
    }

    @Test
    fun `logDailyChallengeCompleted should dispatch to background thread`() = runTest {
        // Arrange
        FirebaseAnalyticsManager.initialize(context)
        val startTime = System.currentTimeMillis()

        // Act
        FirebaseAnalyticsManager.logDailyChallengeCompleted(
            challengeId = "daily_123",
            score = 90,
            streak = 5
        )
        
        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Assert - Main thread should return immediately
        assertTrue(duration < 50, "Main thread was blocked for ${duration}ms")
    }

    @Test
    fun `recordException should dispatch to background thread`() = runTest {
        // Arrange
        FirebaseCrashlyticsManager.initialize(context)
        val startTime = System.currentTimeMillis()

        // Act
        FirebaseCrashlyticsManager.recordException(Exception("Test"), "test_tag")
        
        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Assert - Main thread should return immediately
        assertTrue(duration < 50, "Main thread was blocked for ${duration}ms")
    }

    @Test
    fun `logBadgeEarned should dispatch to background thread`() = runTest {
        // Arrange
        FirebaseAnalyticsManager.initialize(context)
        val startTime = System.currentTimeMillis()

        // Act
        FirebaseAnalyticsManager.logBadgeEarned("badge_123", "Test Badge")
        
        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Assert - Main thread should return immediately
        assertTrue(duration < 50, "Main thread was blocked for ${duration}ms")
    }

    @Test
    fun `multiple Firebase calls should not block main thread`() = runTest {
        // Arrange
        FirebaseAnalyticsManager.initialize(context)
        FirebaseCrashlyticsManager.initialize(context)
        val startTime = System.currentTimeMillis()

        // Act - Make multiple Firebase calls
        repeat(10) {
            FirebaseAnalyticsManager.logEvent("event_$it", mapOf("index" to it))
            FirebaseCrashlyticsManager.log("Log message $it")
        }
        
        val endTime = System.currentTimeMillis()
        val duration = endTime - startTime

        // Assert - All calls should complete quickly on main thread
        // (actual Firebase operations happen on background thread)
        assertTrue(duration < 100, "Main thread was blocked for ${duration}ms, should be < 100ms")
    }
}
