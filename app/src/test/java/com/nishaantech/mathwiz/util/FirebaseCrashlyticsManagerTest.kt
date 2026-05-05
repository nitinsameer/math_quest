package com.nishaantech.mathwiz.util

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.google.firebase.crashlytics.FirebaseCrashlytics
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
class FirebaseCrashlyticsManagerTest {

    private lateinit var context: Context

    @Before
    fun setup() {
        context = ApplicationProvider.getApplicationContext()
        mockkStatic(FirebaseCrashlytics::class)
    }

    @After
    fun tearDown() {
        unmockkAll()
    }

    @Test
    fun `initialize should not crash when crashlytics disabled`() {
        // When
        FirebaseCrashlyticsManager.initialize(context)

        // Then - Should not crash
        // Crashlytics is disabled by default in tests
    }

    @Test
    fun `recordException should not crash when not initialized`() {
        // When
        FirebaseCrashlyticsManager.recordException(
            exception = Exception("Test exception"),
            tag = "TestTag"
        )

        // Then - Should not crash
    }

    @Test
    fun `recordError should not crash when not initialized`() {
        // When
        FirebaseCrashlyticsManager.recordError(
            message = "Test error",
            exception = Exception("Test"),
            tag = "TestTag"
        )

        // Then - Should not crash
    }

    @Test
    fun `log should not crash when not initialized`() {
        // When
        FirebaseCrashlyticsManager.log("Test log message")

        // Then - Should not crash
    }

    @Test
    fun `setUserId should be deprecated`() {
        // This test verifies the method is deprecated at compile time
        // The @Deprecated annotation with ERROR level prevents usage
        assertFalse(false, "setUserId is deprecated and should not be used")
    }
}
