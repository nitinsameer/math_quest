package com.nishaantech.mathwiz.util

import android.content.Context
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.test.core.app.ApplicationProvider
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import java.io.File
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

@OptIn(ExperimentalCoroutinesApi::class)
class ParentalControlsManagerTest {
    private val testDispatcher = StandardTestDispatcher()
    private lateinit var manager: ParentalControlsManager
    private lateinit var context: Context

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        context = ApplicationProvider.getApplicationContext()
        manager = ParentalControlsManager(context)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `ParentalControlsManager is initialized`() = runTest {
        // Assert
        assertNotNull(manager)
    }

    @Test
    fun `saveParentalConsent stores consent data`() = runTest {
        // Act
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Assert
        val hasConsent = manager.hasParentalConsent().first()
        assertTrue(hasConsent)
    }

    @Test
    fun `hasParentalConsent returns false initially`() = runTest {
        // Act
        val hasConsent = manager.hasParentalConsent().first()

        // Assert
        assertFalse(hasConsent)
    }

    @Test
    fun `getParentEmail returns stored email`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val email = manager.getParentEmail().first()

        // Assert
        assertEquals("parent@example.com", email)
    }

    @Test
    fun `getChildAge returns stored age`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val age = manager.getChildAge().first()

        // Assert
        assertEquals(8, age)
    }

    @Test
    fun `hasAnalyticsConsent returns stored value`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val analyticsConsent = manager.hasAnalyticsConsent().first()

        // Assert
        assertTrue(analyticsConsent)
    }

    @Test
    fun `setDailyTimeLimit stores limit`() = runTest {
        // Act
        manager.setDailyTimeLimit(3600000)  // 1 hour
        advanceUntilIdle()

        // Assert
        val limit = manager.getDailyTimeLimit().first()
        assertEquals(3600000, limit)
    }

    @Test
    fun `getDailyTimeLimit returns default when not set`() = runTest {
        // Act
        val limit = manager.getDailyTimeLimit().first()

        // Assert
        assertEquals(Long.MAX_VALUE, limit)
    }

    @Test
    fun `setSessionTimeLimit stores limit`() = runTest {
        // Act
        manager.setSessionTimeLimit(1800000)  // 30 minutes
        advanceUntilIdle()

        // Assert
        val limit = manager.getSessionTimeLimit().first()
        assertEquals(1800000, limit)
    }

    @Test
    fun `getSessionTimeLimit returns default when not set`() = runTest {
        // Act
        val limit = manager.getSessionTimeLimit().first()

        // Assert
        assertEquals(Long.MAX_VALUE, limit)
    }

    @Test
    fun `restrictFeatures stores restricted features`() = runTest {
        // Act
        manager.restrictFeatures(listOf("social_sharing", "in_app_purchases"))
        advanceUntilIdle()

        // Assert
        val restricted = manager.getRestrictedFeatures().first()
        assertEquals(2, restricted.size)
        assertTrue(restricted.contains("social_sharing"))
        assertTrue(restricted.contains("in_app_purchases"))
    }

    @Test
    fun `getRestrictedFeatures returns empty list when not set`() = runTest {
        // Act
        val restricted = manager.getRestrictedFeatures().first()

        // Assert
        assertEquals(0, restricted.size)
    }

    @Test
    fun `isFeatureRestricted returns true for restricted feature`() = runTest {
        // Arrange
        manager.restrictFeatures(listOf("social_sharing"))
        advanceUntilIdle()

        // Act
        val isRestricted = manager.isFeatureRestricted("social_sharing").first()

        // Assert
        assertTrue(isRestricted)
    }

    @Test
    fun `isFeatureRestricted returns false for unrestricted feature`() = runTest {
        // Arrange
        manager.restrictFeatures(listOf("social_sharing"))
        advanceUntilIdle()

        // Act
        val isRestricted = manager.isFeatureRestricted("in_app_purchases").first()

        // Assert
        assertFalse(isRestricted)
    }

    @Test
    fun `requestDataDeletion sets deletion flag`() = runTest {
        // Act
        manager.requestDataDeletion()
        advanceUntilIdle()

        // Assert
        val isDeletionRequested = manager.isDataDeletionRequested().first()
        assertTrue(isDeletionRequested)
    }

    @Test
    fun `isDataDeletionRequested returns false initially`() = runTest {
        // Act
        val isDeletionRequested = manager.isDataDeletionRequested().first()

        // Assert
        assertFalse(isDeletionRequested)
    }

    @Test
    fun `getDataDeletionTimestamp returns timestamp after deletion request`() = runTest {
        // Arrange
        val beforeRequest = System.currentTimeMillis()
        manager.requestDataDeletion()
        advanceUntilIdle()
        val afterRequest = System.currentTimeMillis()

        // Act
        val timestamp = manager.getDataDeletionTimestamp().first()

        // Assert
        assertTrue(timestamp >= beforeRequest && timestamp <= afterRequest)
    }

    @Test
    fun `clearAllConsent removes all data`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        manager.clearAllConsent()
        advanceUntilIdle()

        // Assert
        val hasConsent = manager.hasParentalConsent().first()
        assertFalse(hasConsent)
    }

    @Test
    fun `isConsentStillValid returns false when no consent`() = runTest {
        // Act
        val isValid = manager.isConsentStillValid().first()

        // Assert
        assertFalse(isValid)
    }

    @Test
    fun `isConsentStillValid returns true for recent consent`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val isValid = manager.isConsentStillValid().first()

        // Assert
        assertTrue(isValid)
    }

    @Test
    fun `isAgeAppropriate returns true for age 6-10`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val isAppropriate = manager.isAgeAppropriate().first()

        // Assert
        assertTrue(isAppropriate)
    }

    @Test
    fun `isAgeAppropriate returns false for age outside 6-10`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 15,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val isAppropriate = manager.isAgeAppropriate().first()

        // Assert
        assertFalse(isAppropriate)
    }

    @Test
    fun `getComplianceStatus returns correct status`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Act
        val status = manager.getComplianceStatus().first()

        // Assert
        assertTrue(status.hasConsent)
        assertTrue(status.consentValid)
        assertTrue(status.ageAppropriate)
        assertTrue(status.analyticsConsent)
        assertFalse(status.dataDeletionRequested)
    }

    @Test
    fun `getComplianceStatus reflects data deletion request`() = runTest {
        // Arrange
        manager.saveParentalConsent(
            parentEmail = "parent@example.com",
            childAge = 8,
            analyticsConsent = true
        )
        advanceUntilIdle()
        manager.requestDataDeletion()
        advanceUntilIdle()

        // Act
        val status = manager.getComplianceStatus().first()

        // Assert
        assertTrue(status.dataDeletionRequested)
    }

    @Test
    fun `multiple consent updates work correctly`() = runTest {
        // Arrange & Act
        manager.saveParentalConsent(
            parentEmail = "parent1@example.com",
            childAge = 7,
            analyticsConsent = false
        )
        advanceUntilIdle()

        manager.saveParentalConsent(
            parentEmail = "parent2@example.com",
            childAge = 9,
            analyticsConsent = true
        )
        advanceUntilIdle()

        // Assert
        val email = manager.getParentEmail().first()
        val age = manager.getChildAge().first()
        val analyticsConsent = manager.hasAnalyticsConsent().first()

        assertEquals("parent2@example.com", email)
        assertEquals(9, age)
        assertTrue(analyticsConsent)
    }

    @Test
    fun `feature restrictions can be updated`() = runTest {
        // Arrange
        manager.restrictFeatures(listOf("social_sharing"))
        advanceUntilIdle()

        // Act
        manager.restrictFeatures(listOf("social_sharing", "in_app_purchases", "ads"))
        advanceUntilIdle()

        // Assert
        val restricted = manager.getRestrictedFeatures().first()
        assertEquals(3, restricted.size)
    }
}
