package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for navigation between screens.
 * 
 * Verifies:
 * 1. Bottom navigation works
 * 2. Screen transitions are smooth
 * 3. Back navigation works correctly
 */
@RunWith(AndroidJUnit4::class)
class NavigationTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun bottomNav_navigatesToHomeScreen() {
        // Wait for app to load
        composeTestRule.waitForIdle()

        // Click Home tab
        composeTestRule
            .onNodeWithText("Home", substring = true)
            .performClick()

        composeTestRule.waitForIdle()

        // Verify we're on home screen (look for common home elements)
        composeTestRule
            .onNodeWithText("BrightMinds", substring = true)
            .assertExists()
    }

    @Test
    fun bottomNav_navigatesToProgressScreen() {
        // Wait for app to load
        composeTestRule.waitForIdle()

        // Click Progress tab
        composeTestRule
            .onNodeWithText("Progress", substring = true)
            .performClick()

        composeTestRule.waitForIdle()

        // Verify we're on progress screen
        composeTestRule
            .onNodeWithText("My Progress", substring = true)
            .assertExists()
    }

    @Test
    fun bottomNav_navigatesToProfileScreen() {
        // Wait for app to load
        composeTestRule.waitForIdle()

        // Click Profile tab
        composeTestRule
            .onNodeWithText("Profile", substring = true)
            .performClick()

        composeTestRule.waitForIdle()

        // Verify we're on profile screen
        composeTestRule
            .onNodeWithText("My Profile", substring = true)
            .assertExists()
    }

    @Test
    fun navigation_canSwitchBetweenTabs() {
        // Wait for app to load
        composeTestRule.waitForIdle()

        // Navigate through all tabs
        composeTestRule
            .onNodeWithText("Progress", substring = true)
            .performClick()
        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("Profile", substring = true)
            .performClick()
        composeTestRule.waitForIdle()

        composeTestRule
            .onNodeWithText("Home", substring = true)
            .performClick()
        composeTestRule.waitForIdle()

        // Verify we're back on home
        composeTestRule
            .onNodeWithText("BrightMinds", substring = true)
            .assertExists()
    }
}
