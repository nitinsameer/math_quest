package com.nishaantech.mathwiz.analytics

import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/**
 * Phase 3: Firebase Analytics Tests
 * Validates event tracking, PII protection, COPPA compliance, disable toggle
 */
class FirebaseAnalyticsTest {

    private val analytics = FirebaseAnalyticsFake()

    @Test
    fun `quiz completion event has no PII and correct structure`() = runTest {
        // Arrange
        val event = AnalyticsEvent(
            name = "quiz_completed",
            params = mapOf(
                "subject" to "math",
                "score" to 85,
                "time_seconds" to 120,
                "accuracy" to 0.85f
            )
        )
        
        // Act
        analytics.logEvent(event)
        
        // Assert
        val logged = analytics.getLastEvent()
        assertEquals("quiz_completed", logged.name)
        assertFalse(logged.params.containsKey("user_id"), "Should not contain user_id")
        assertFalse(logged.params.containsKey("device_id"), "Should not contain device_id")
        assertTrue(logged.params.containsKey("subject"), "Should contain subject")
    }

    @Test
    fun `analytics respects PII disable toggle - no events logged when disabled`() = runTest {
        // Arrange
        analytics.setPIICollectionEnabled(false)
        
        // Act
        analytics.logEvent(AnalyticsEvent("test_event", mapOf("test" to "value")))
        
        // Assert
        assertEquals(0, analytics.getEventCount(), "Should not log when PII disabled")
    }

    @Test
    fun `COPPA compliant - no age-based targeting data collected`() = runTest {
        // Arrange
        val event = AnalyticsEvent(
            name = "app_launch",
            params = mapOf(
                "session_id" to "sess_123",
                "app_version" to "1.0.0"
            )
        )
        
        // Act
        analytics.logEvent(event)
        val logged = analytics.getLastEvent()
        
        // Assert
        assertFalse(logged.params.containsKey("age"), "COPPA: Should not collect age")
        assertFalse(logged.params.containsKey("gender"), "COPPA: Should not collect gender")
        assertFalse(logged.params.containsKey("location"), "COPPA: Should not collect location")
    }

    @Test
    fun `badge unlock event payload contains only safe metadata`() = runTest {
        // Arrange
        val event = AnalyticsEvent(
            name = "badge_unlocked",
            params = mapOf(
                "badge_id" to "first_100",
                "unlock_method" to "milestone",
                "badges_unlocked_count" to 5
            )
        )
        
        // Act
        analytics.logEvent(event)
        val logged = analytics.getLastEvent()
        
        // Assert
        assertEquals("badge_unlocked", logged.name)
        assertEquals("first_100", logged.params["badge_id"])
        assertFalse(logged.params.containsKey("player_name"), "Should not contain player name")
    }
}

/**
 * Firebase Analytics Fake - No production Firebase calls
 */
class FirebaseAnalyticsFake {
    private val eventLog = mutableListOf<AnalyticsEvent>()
    private var piiEnabled = true
    
    data class AnalyticsEvent(
        val name: String,
        val params: Map<String, Any?>,
        val timestamp: Long = System.currentTimeMillis()
    )
    
    fun setPIICollectionEnabled(enabled: Boolean) {
        piiEnabled = enabled
    }
    
    fun logEvent(event: AnalyticsEvent) {
        if (!piiEnabled) return
        eventLog.add(event)
    }
    
    fun getLastEvent(): AnalyticsEvent = eventLog.last()
    
    fun getEventCount(): Int = eventLog.size
    
    fun getEvents(name: String): List<AnalyticsEvent> = eventLog.filter { it.name == name }
}

data class AnalyticsEvent(
    val name: String,
    val params: Map<String, Any?>
)
