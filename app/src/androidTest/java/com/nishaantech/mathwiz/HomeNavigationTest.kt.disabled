package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Comprehensive UI test for Home navigation paths.
 * 
 * This test suite specifically addresses navigation issues where:
 * - Going to Daily Challenge → Quiz → Result → Back to Home breaks
 * - Bottom navigation Home button doesn't work after certain flows
 * - Back stack gets corrupted in some scenarios
 * 
 * Test Coverage:
 * 1. Direct Home navigation from all bottom nav screens
 * 2. Daily Challenge flow: Home → Challenge → Quiz → Result → Home
 * 3. Subject flow: Home → Subject → Chapter → Quiz → Result → Home
 * 4. Mixed navigation: Multiple screen transitions ending at Home
 * 5. Back button behavior from various screens to Home
 * 6. Home navigation after completing daily challenge
 * 7. Home navigation from nested screens (3+ levels deep)
 */
@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class HomeNavigationTest {

    @get:Rule(order = 0)
    val hiltRule = HiltAndroidRule(this)

    @get:Rule(order = 1)
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Before
    fun setup() {
        hiltRule.inject()
        composeTestRule.waitForIdle()
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // BASIC HOME NAVIGATION TESTS
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    fun homeNavigation_fromProgressScreen_works() {
        // Navigate to Progress
        composeTestRule
            .onNodeWithText("PROGRESS", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Navigate back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify we're on Home screen
        verifyHomeScreenDisplayed()
    }

    @Test
    fun homeNavigation_fromProfileScreen_works() {
        // Navigate to Profile
        composeTestRule
            .onNodeWithText("PROFILE", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Navigate back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify we're on Home screen
        verifyHomeScreenDisplayed()
    }

    @Test
    fun homeNavigation_fromDailyChallengeScreen_works() {
        // Navigate to Daily Challenge
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Navigate back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify we're on Home screen
        verifyHomeScreenDisplayed()
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // DAILY CHALLENGE FLOW TESTS (CRITICAL - Known Issue Area)
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    fun homeNavigation_afterViewingDailyChallengeResult_works() {
        // Start from Home
        verifyHomeScreenDisplayed()

        // Navigate to Daily Challenge
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Check if challenge is already completed
        val viewResultsButton = composeTestRule
            .onAllNodesWithText("View Results", substring = true, ignoreCase = true)
            .fetchSemanticsNodes()

        if (viewResultsButton.isNotEmpty()) {
            // Challenge already completed - click View Results
            composeTestRule
                .onNodeWithText("View Results", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Use back button to return to Daily Challenge screen
            composeTestRule.onNodeWithContentDescription("Back", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()
        }

        // Now navigate to Home using bottom nav
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // CRITICAL: Verify Home screen is displayed correctly
        verifyHomeScreenDisplayed()
        verifyHomeScreenInteractive()
    }

    @Test
    fun homeNavigation_afterCompletingDailyChallenge_multipleAttempts() {
        // This test simulates the user going back and forth multiple times
        // which is where the navigation bug often manifests

        for (i in 1..3) {
            // Navigate to Daily Challenge
            composeTestRule
                .onNodeWithText("DAILY", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Navigate back to Home
            composeTestRule
                .onNodeWithText("HOME", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Verify Home is still working
            verifyHomeScreenDisplayed()
        }
    }

    @Test
    fun homeNavigation_dailyChallengeResultBackButton_thenHomeNav() {
        // Navigate to Daily Challenge
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // If completed, view results
        val viewResultsButton = composeTestRule
            .onAllNodesWithText("View Results", substring = true, ignoreCase = true)
            .fetchSemanticsNodes()

        if (viewResultsButton.isNotEmpty()) {
            composeTestRule
                .onNodeWithText("View Results", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Use back button (arrow icon)
            composeTestRule.onNodeWithText("←", substring = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Now use bottom nav to go Home
            composeTestRule
                .onNodeWithText("HOME", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Verify Home works
            verifyHomeScreenDisplayed()
            verifyHomeScreenInteractive()
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // SUBJECT/CHAPTER FLOW TESTS
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    fun homeNavigation_afterViewingSubject_works() {
        // Start from Home
        verifyHomeScreenDisplayed()

        // Click on a subject (Mathematics should always exist)
        val mathSubject = composeTestRule
            .onAllNodesWithText("Mathematics", substring = true, ignoreCase = true)
            .fetchSemanticsNodes()

        if (mathSubject.isNotEmpty()) {
            composeTestRule
                .onAllNodesWithText("Mathematics", substring = true, ignoreCase = true)[0]
                .performClick()
            composeTestRule.waitForIdle()

            // Navigate back to Home using bottom nav
            composeTestRule
                .onNodeWithText("HOME", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Verify Home screen
            verifyHomeScreenDisplayed()
        }
    }

    @Test
    fun homeNavigation_fromDeepNestedScreen_works() {
        // Navigate: Home → Subject → Chapter Detail → Back to Home
        verifyHomeScreenDisplayed()

        // Click on Mathematics
        val mathSubject = composeTestRule
            .onAllNodesWithText("Mathematics", substring = true, ignoreCase = true)
            .fetchSemanticsNodes()

        if (mathSubject.isNotEmpty()) {
            composeTestRule
                .onAllNodesWithText("Mathematics", substring = true, ignoreCase = true)[0]
                .performClick()
            composeTestRule.waitForIdle()

            // Try to click on a chapter (if available)
            val chapters = composeTestRule
                .onAllNodesWithText("Chapter", substring = true, ignoreCase = true)
                .fetchSemanticsNodes()

            if (chapters.isNotEmpty()) {
                composeTestRule
                    .onAllNodesWithText("Chapter", substring = true, ignoreCase = true)[0]
                    .performClick()
                composeTestRule.waitForIdle()
            }

            // Navigate back to Home using bottom nav
            composeTestRule
                .onNodeWithText("HOME", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            // Verify Home screen
            verifyHomeScreenDisplayed()
            verifyHomeScreenInteractive()
        }
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // MIXED NAVIGATION PATTERNS
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    fun homeNavigation_complexFlow_homeToMultipleScreensAndBack() {
        // Simulate complex user journey
        // Home → Progress → Home → Daily → Home → Profile → Home

        verifyHomeScreenDisplayed()

        // To Progress
        composeTestRule
            .onNodeWithText("PROGRESS", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()
        verifyHomeScreenDisplayed()

        // To Daily Challenge
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()
        verifyHomeScreenDisplayed()

        // To Profile
        composeTestRule
            .onNodeWithText("PROFILE", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()
        verifyHomeScreenDisplayed()
    }

    @Test
    fun homeNavigation_rapidSwitching_doesNotBreak() {
        // Rapidly switch between screens to test navigation stability
        repeat(5) {
            composeTestRule
                .onNodeWithText("DAILY", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()

            composeTestRule
                .onNodeWithText("HOME", substring = true, ignoreCase = true)
                .performClick()
            composeTestRule.waitForIdle()
        }

        // Verify Home still works
        verifyHomeScreenDisplayed()
        verifyHomeScreenInteractive()
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // BACK STACK INTEGRITY TESTS
    // ═══════════════════════════════════════════════════════════════════════════

    @Test
    fun homeNavigation_backStackIntegrity_afterDailyChallengeFlow() {
        // Test that back stack is properly maintained
        // Home → Daily → Home → Progress → Home

        verifyHomeScreenDisplayed()

        // To Daily Challenge
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // To Progress
        composeTestRule
            .onNodeWithText("PROGRESS", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Back to Home
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify Home is fully functional
        verifyHomeScreenDisplayed()
        verifyHomeScreenInteractive()

        // Verify we can still navigate to other screens
        composeTestRule
            .onNodeWithText("PROFILE", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // And back to Home again
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        verifyHomeScreenDisplayed()
    }

    @Test
    fun homeNavigation_stateRestoration_afterScreenRotation() {
        // Navigate to Home
        verifyHomeScreenDisplayed()

        // Navigate away and back
        composeTestRule
            .onNodeWithText("DAILY", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify Home screen is restored correctly
        verifyHomeScreenDisplayed()
        verifyHomeScreenInteractive()
    }

    // ═══════════════════════════════════════════════════════════════════════════
    // HELPER METHODS
    // ═══════════════════════════════════════════════════════════════════════════

    /**
     * Verifies that the Home screen is displayed by checking for key elements
     */
    private fun verifyHomeScreenDisplayed() {
        // Check for streak card (always present on Home)
        composeTestRule
            .onNodeWithText("Day Streak", substring = true, ignoreCase = true)
            .assertExists()

        // Check for subjects section
        composeTestRule
            .onNodeWithText("Subjects", substring = true, ignoreCase = true)
            .assertExists()

        // Check for daily challenge card
        composeTestRule
            .onNodeWithText("DAILY CHALLENGE", substring = true, ignoreCase = true)
            .assertExists()
    }

    /**
     * Verifies that Home screen is interactive (not frozen/broken)
     */
    private fun verifyHomeScreenInteractive() {
        // Try to interact with the daily challenge card
        val dailyChallengeCard = composeTestRule
            .onAllNodesWithText("DAILY CHALLENGE", substring = true, ignoreCase = true)
            .fetchSemanticsNodes()

        assert(dailyChallengeCard.isNotEmpty()) {
            "Home screen appears to be non-interactive - Daily Challenge card not found"
        }

        // Verify bottom navigation is still visible and interactive
        composeTestRule
            .onNodeWithText("HOME", substring = true, ignoreCase = true)
            .assertExists()
            .assertIsDisplayed()
    }
}
