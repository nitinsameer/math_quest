package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for onboarding flow.
 * 
 * Verifies:
 * 1. Onboarding slides are shown
 * 2. User can navigate through slides
 * 3. User can skip to consent
 * 4. Name entry works correctly
 */
@RunWith(AndroidJUnit4::class)
class OnboardingFlowTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    @Test
    fun onboarding_canNavigateThroughSlides() {
        // Wait for first slide
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule
                .onAllNodesWithText("BrightMinds", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }

        // Verify "Next" button exists
        composeTestRule
            .onNodeWithText("Next", substring = true)
            .assertExists()

        // Click through slides
        repeat(3) {
            composeTestRule
                .onNodeWithText("Next", substring = true)
                .performClick()
            
            // Wait for animation
            composeTestRule.waitForIdle()
        }

        // Last slide should show "Get Started"
        composeTestRule
            .onNodeWithText("Get Started", substring = true)
            .assertExists()
    }

    @Test
    fun onboarding_canSkipToConsent() {
        // Wait for onboarding
        composeTestRule.waitUntil(timeoutMillis = 5000) {
            composeTestRule
                .onAllNodesWithText("Skip", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }

        // Click skip
        composeTestRule
            .onNodeWithText("Skip", substring = true)
            .performClick()

        // Should navigate to consent screen
        composeTestRule.waitUntil(timeoutMillis = 3000) {
            composeTestRule
                .onAllNodesWithText("Parent / Guardian", substring = true)
                .fetchSemanticsNodes().isNotEmpty()
        }
    }

    @Test
    fun nameEntry_requiresValidName() {
        // Navigate to name entry (after consent)
        // This test assumes consent is already given
        
        // TODO: Implement after consent flow is completed
        // 1. Give consent
        // 2. Navigate to name entry
        // 3. Test name validation
        // 4. Test emoji selection
    }
}
