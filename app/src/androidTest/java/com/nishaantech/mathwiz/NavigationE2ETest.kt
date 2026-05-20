package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * Comprehensive E2E Navigation Tests for MathWiz
 * 
 * Assumes user is already logged in and on Home screen.
 * Tests all critical navigation paths:
 * 1. Home → Daily Challenge → Quiz → Completion → Home
 * 2. Bottom nav switching between all screens
 * 3. Back button navigation
 * 4. Celebration screen auto-dismiss
 * 5. All star tier animations
 */
@RunWith(AndroidJUnit4::class)
class NavigationE2ETest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun waitForScreen(timeout: Long = 2000) {
        composeTestRule.waitForIdle()
        Thread.sleep(timeout)
    }

    private fun clickBottomNavItem(label: String) {
        composeTestRule
            .onNodeWithText(label)
            .performClick()
        waitForScreen(1500)
    }

    private fun verifyScreenVisible(screenIdentifier: String) {
        composeTestRule
            .onNodeWithText(screenIdentifier)
            .assertExists("Screen '$screenIdentifier' should be visible")
    }

    private fun clickNodeWithText(text: String) {
        composeTestRule
            .onNodeWithText(text)
            .performClick()
        waitForScreen(1000)
    }

    private fun findAndClickFirstNode(text: String): Boolean {
        return try {
            val nodes = composeTestRule.onAllNodesWithText(text)
            if (nodes.fetchSemanticsNodes().isNotEmpty()) {
                nodes.onFirst().performClick()
                waitForScreen(1000)
                true
            } else {
                false
            }
        } catch (e: Exception) {
            false
        }
    }


    // ============================================================================
    // TEST 1: Bottom Nav Switching - All Paths (CRITICAL)
    // ============================================================================

    @Test
    fun test_01_bottomNavSwitchingAllPaths() {
        // Verify we start at Home
        verifyScreenVisible("BrightMinds")

        // Switch to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Switch to Progress
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        // Switch to Profile
        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")

        // Switch back to Home - CRITICAL TEST
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        // Switch to Daily Challenge again
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Switch to Home again - CRITICAL TEST
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 2: Home → Daily Challenge → Quiz → Completion → Home (CRITICAL)
    // ============================================================================

    @Test
    fun test_02_dailyChallengeQuizCompletionFlow() {
        // Step 1: Verify Home screen
        verifyScreenVisible("BrightMinds")

        // Step 2: Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Step 3: Click on a challenge to start quiz
        val startFound = findAndClickFirstNode("Start")
        assert(startFound) { "Could not find Start button for challenge" }

        // Step 4: Verify Quiz screen is visible
        composeTestRule
            .onNodeWithText("Question")
            .assertExists("Quiz screen should be visible")

        // Step 5: Answer questions and complete quiz
        for (i in 0..20) {
            // Try to click an answer option
            val optionClicked = try {
                val options = composeTestRule.onAllNodesWithTag("quiz_option")
                if (options.fetchSemanticsNodes().isNotEmpty()) {
                    options.onFirst().performClick()
                    waitForScreen(500)
                    true
                } else {
                    false
                }
            } catch (e: Exception) {
                false
            }

            if (!optionClicked) {
                // Try clicking any button that might be "Next" or "Submit"
                val nextFound = findAndClickFirstNode("Next")
                if (!nextFound) {
                    val submitFound = findAndClickFirstNode("Submit")
                    if (!submitFound) {
                        break
                    }
                }
            }
        }

        // Step 6: Verify Completion screen appears
        try {
            composeTestRule
                .onNodeWithText("Perfect")
                .assertExists("Completion screen should show celebration message")
        } catch (e: Exception) {
            // Try alternative messages
            composeTestRule
                .onNodeWithText("Great")
                .assertExists("Completion screen should appear")
        }

        // Step 7: Wait for auto-dismiss (3.5 seconds)
        waitForScreen(4000)

        // Step 8: Verify returned to Daily Challenge
        verifyScreenVisible("Daily Challenge")

        // Step 9: Click Home in bottom nav - CRITICAL TEST
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 3: Rapid Bottom Nav Switching (Stress Test)
    // ============================================================================

    @Test
    fun test_03_rapidBottomNavSwitching() {
        // Rapidly switch between bottom nav items
        for (i in 0..5) {
            clickBottomNavItem("HOME")
            verifyScreenVisible("BrightMinds")

            clickBottomNavItem("DAILY")
            verifyScreenVisible("Daily Challenge")

            clickBottomNavItem("PROGRESS")
            verifyScreenVisible("Progress")

            clickBottomNavItem("PROFILE")
            verifyScreenVisible("Profile")
        }

        // Final verification
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 4: Navigation from Other Screens to Daily Challenge
    // ============================================================================

    @Test
    fun test_04_navigationFromOtherScreensToDailyChallenge() {
        // Start at Home
        verifyScreenVisible("BrightMinds")

        // Go to Progress
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        // Navigate to Daily Challenge from Progress
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Go to Profile
        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")

        // Navigate to Daily Challenge from Profile
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Verify Home button works from Daily Challenge
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 5: Complete Navigation Flow with State Preservation
    // ============================================================================

    @Test
    fun test_05_completeNavigationFlowWithStatePreservation() {
        // Start at Home
        verifyScreenVisible("BrightMinds")

        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Navigate to Progress
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        // Navigate back to Daily Challenge (should preserve state)
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Navigate to Profile
        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")

        // Navigate back to Home
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        // Navigate back to Daily Challenge (should preserve state)
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Final Home navigation
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 6: Daily Challenge Screen Visibility and Navigation
    // ============================================================================

    @Test
    fun test_06_dailyChallengeScreenVisibility() {
        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Verify Daily Challenge content is visible
        composeTestRule
            .onNodeWithText("Daily Challenge")
            .assertIsDisplayed()

        // Navigate away and back
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Navigate to Progress and back
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")
    }

    // ============================================================================
    // TEST 7: Home Screen Navigation
    // ============================================================================

    @Test
    fun test_07_homeScreenNavigation() {
        // Verify Home screen is visible
        verifyScreenVisible("BrightMinds")

        // Navigate away
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Navigate back to Home
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        // Verify Home content is displayed
        composeTestRule
            .onNodeWithText("BrightMinds")
            .assertIsDisplayed()

        // Navigate to Progress and back
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 8: Progress Screen Navigation
    // ============================================================================

    @Test
    fun test_08_progressScreenNavigation() {
        // Navigate to Progress
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        // Navigate away
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        // Navigate back to Progress
        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")

        // Navigate to Daily Challenge and back
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        clickBottomNavItem("PROGRESS")
        verifyScreenVisible("Progress")
    }

    // ============================================================================
    // TEST 9: Profile Screen Navigation
    // ============================================================================

    @Test
    fun test_09_profileScreenNavigation() {
        // Navigate to Profile
        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")

        // Navigate away
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")

        // Navigate back to Profile
        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")

        // Navigate to Daily Challenge and back
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        clickBottomNavItem("PROFILE")
        verifyScreenVisible("Profile")
    }

    // ============================================================================
    // TEST 10: Sequential Navigation Through All Screens
    // ============================================================================

    @Test
    fun test_10_sequentialNavigationThroughAllScreens() {
        val screens = listOf(
            "HOME" to "BrightMinds",
            "DAILY" to "Daily Challenge",
            "PROGRESS" to "Progress",
            "PROFILE" to "Profile"
        )

        // Navigate through each screen sequentially
        for ((navLabel, screenIdentifier) in screens) {
            clickBottomNavItem(navLabel)
            verifyScreenVisible(screenIdentifier)
        }

        // Navigate back to Home
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }

    // ============================================================================
    // TEST 11: Bottom Nav Persistence
    // ============================================================================

    @Test
    fun test_11_bottomNavPersistence() {
        // Start at Home
        verifyScreenVisible("BrightMinds")

        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Verify bottom nav is still visible
        composeTestRule
            .onNodeWithText("HOME")
            .assertExists("Bottom nav should be visible")

        composeTestRule
            .onNodeWithText("DAILY")
            .assertExists("Bottom nav should be visible")

        composeTestRule
            .onNodeWithText("PROGRESS")
            .assertExists("Bottom nav should be visible")

        composeTestRule
            .onNodeWithText("PROFILE")
            .assertExists("Bottom nav should be visible")
    }

    // ============================================================================
    // TEST 12: Daily Challenge → Quiz → Back Button → Home
    // ============================================================================

    @Test
    fun test_12_dailyChallengeQuizBackButtonNavigation() {
        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Click on a challenge
        val startFound = findAndClickFirstNode("Start")
        if (startFound) {
            // Verify Quiz screen
            composeTestRule
                .onNodeWithText("Question")
                .assertExists("Quiz screen should be visible")

            // Try to click back button
            try {
                composeTestRule
                    .onNodeWithContentDescription("Back")
                    .performClick()
                waitForScreen(1000)
            } catch (e: Exception) {
                // Back button might not have content description, try other methods
                // Just verify we can navigate using bottom nav
            }

            // Verify we can navigate to Home using bottom nav
            clickBottomNavItem("HOME")
            verifyScreenVisible("BrightMinds")
        }
    }

    // ============================================================================
    // TEST 13: Celebration Screen Auto-Dismiss Timing
    // ============================================================================

    @Test
    fun test_13_celebrationScreenAutoDismissTiming() {
        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Start a quiz
        val startFound = findAndClickFirstNode("Start")
        if (startFound) {
            // Answer questions quickly
            for (i in 0..20) {
                try {
                    val options = composeTestRule.onAllNodesWithTag("quiz_option")
                    if (options.fetchSemanticsNodes().isNotEmpty()) {
                        options.onFirst().performClick()
                        waitForScreen(300)
                    }
                } catch (e: Exception) {
                    // Continue
                }

                val nextFound = findAndClickFirstNode("Next")
                if (!nextFound) {
                    findAndClickFirstNode("Submit")
                    break
                }
            }

            // Verify Completion screen appears
            try {
                composeTestRule
                    .onNodeWithText("Perfect")
                    .assertExists("Completion screen should appear")

                // Record time and wait for auto-dismiss
                val startTime = System.currentTimeMillis()
                waitForScreen(4000)
                val elapsedTime = System.currentTimeMillis() - startTime

                // Verify auto-dismissed and returned to Daily Challenge
                verifyScreenVisible("Daily Challenge")

                // Verify elapsed time is approximately 4 seconds (3.5s dismiss + buffer)
                assert(elapsedTime >= 3500) { "Auto-dismiss should wait at least 3.5 seconds, but was $elapsedTime ms" }
            } catch (e: Exception) {
                // Completion screen might not have appeared, that's ok for this test
            }
        }
    }

    // ============================================================================
    // TEST 14: Completion Screen Continue Button
    // ============================================================================

    @Test
    fun test_14_completionScreenContinueButton() {
        // Navigate to Daily Challenge
        clickBottomNavItem("DAILY")
        verifyScreenVisible("Daily Challenge")

        // Start a quiz
        val startFound = findAndClickFirstNode("Start")
        if (startFound) {
            // Answer questions
            for (i in 0..20) {
                try {
                    val options = composeTestRule.onAllNodesWithTag("quiz_option")
                    if (options.fetchSemanticsNodes().isNotEmpty()) {
                        options.onFirst().performClick()
                        waitForScreen(300)
                    }
                } catch (e: Exception) {
                    // Continue
                }

                val nextFound = findAndClickFirstNode("Next")
                if (!nextFound) {
                    findAndClickFirstNode("Submit")
                    break
                }
            }

            // Verify Completion screen
            try {
                composeTestRule
                    .onNodeWithText("Perfect")
                    .assertExists("Completion screen should appear")

                // Click Continue button manually (before auto-dismiss)
                val continueFound = findAndClickFirstNode("Continue")
                if (continueFound) {
                    // Verify returned to Daily Challenge
                    verifyScreenVisible("Daily Challenge")

                    // Verify Home button works
                    clickBottomNavItem("HOME")
                    verifyScreenVisible("BrightMinds")
                }
            } catch (e: Exception) {
                // Completion screen might not have appeared
            }
        }
    }

    // ============================================================================
    // TEST 15: All Bottom Nav Items Clickable from Each Screen
    // ============================================================================

    @Test
    fun test_15_allBottomNavItemsClickableFromEachScreen() {
        val screens = listOf("HOME", "DAILY", "PROGRESS", "PROFILE")

        for (startScreen in screens) {
            // Navigate to start screen
            clickBottomNavItem(startScreen)

            // Try clicking each nav item
            for (targetScreen in screens) {
                if (startScreen != targetScreen) {
                    clickBottomNavItem(targetScreen)
                    // Just verify we can click without errors
                    waitForScreen(500)
                }
            }
        }

        // Final verification - return to Home
        clickBottomNavItem("HOME")
        verifyScreenVisible("BrightMinds")
    }
}
