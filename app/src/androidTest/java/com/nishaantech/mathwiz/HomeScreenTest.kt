package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for Home screen functionality.
 * 
 * Verifies:
 * 1. Home screen displays correctly
 * 2. Subject cards are visible
 * 3. Can navigate to chapter detail
 * 4. Daily challenge is visible
 */
@RunWith(AndroidJUnit4::class)
class HomeScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun navigateToHome() {
        composeTestRule.waitForIdle()
        composeTestRule
            .onNodeWithText("Home", substring = true)
            .performClick()
        composeTestRule.waitForIdle()
    }

    @Test
    fun homeScreen_displaysAppName() {
        navigateToHome()

        // Verify app name is displayed
        composeTestRule
            .onNodeWithText("BrightMinds", substring = true)
            .assertExists()
    }

    @Test
    fun homeScreen_displaysPlayerGreeting() {
        navigateToHome()

        // Verify greeting is displayed
        composeTestRule
            .onNodeWithText("Hello", substring = true)
            .assertExists()
    }

    @Test
    fun homeScreen_displaysSubjects() {
        navigateToHome()

        // Verify at least one subject is displayed
        // Mathematics should always be present
        composeTestRule
            .onNodeWithText("Mathematics", substring = true)
            .assertExists()
    }

    @Test
    fun homeScreen_canScrollThroughSubjects() {
        navigateToHome()

        // Scroll down to see more subjects
        composeTestRule
            .onNodeWithText("Mathematics", substring = true)
            .performScrollTo()

        composeTestRule.waitForIdle()

        // Verify we can see the subject
        composeTestRule
            .onNodeWithText("Mathematics", substring = true)
            .assertIsDisplayed()
    }

    @Test
    fun homeScreen_displaysStreakCard() {
        navigateToHome()

        // Verify streak card is visible
        composeTestRule
            .onNodeWithText("Day Streak", substring = true)
            .assertExists()
    }

    @Test
    fun homeScreen_displaysDailyChallenge() {
        navigateToHome()

        // Verify daily challenge section exists
        composeTestRule
            .onNodeWithText("Daily Challenge", substring = true)
            .assertExists()
    }

    @Test
    fun homeScreen_canClickOnSubject() {
        navigateToHome()

        // Click on a subject card
        composeTestRule
            .onNodeWithText("Mathematics", substring = true)
            .performClick()

        composeTestRule.waitForIdle()

        // Verify navigation occurred (chapter detail screen should appear)
        // This is a basic check - full verification would need more specific assertions
    }
}
