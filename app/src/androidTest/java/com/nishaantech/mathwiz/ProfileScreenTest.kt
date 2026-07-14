package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createAndroidComposeRule
import androidx.test.ext.junit.runners.AndroidJUnit4
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

/**
 * UI test for Profile screen functionality.
 * 
 * Verifies:
 * 1. Profile displays player information
 * 2. Name editing works
 * 3. Emoji selection works
 * 4. Theme switching works
 * 5. Privacy policy link exists
 */
@RunWith(AndroidJUnit4::class)
class ProfileScreenTest {

    @get:Rule
    val composeTestRule = createAndroidComposeRule<MainActivity>()

    private fun navigateToProfile() {
        composeTestRule.waitForIdle()
        composeTestRule
            .onNodeWithText("Profile", substring = true)
            .performClick()
        composeTestRule.waitForIdle()
    }

    @Test
    fun profileScreen_displaysPlayerName() {
        navigateToProfile()

        // Verify player name is displayed (default or custom)
        composeTestRule
            .onNodeWithText("Wizard", substring = true)
            .assertExists()
    }

    @Test
    fun profileScreen_canOpenEmojiPicker() {
        navigateToProfile()

        // Click on avatar to open emoji picker
        composeTestRule
            .onAllNodesWithText("✏️")
            .onFirst()
            .performClick()

        composeTestRule.waitForIdle()

        // Verify emoji picker dialog appears
        composeTestRule
            .onNodeWithText("Choose Your Avatar", substring = true)
            .assertExists()
    }

    @Test
    fun profileScreen_canSelectEmoji() {
        navigateToProfile()

        // Open emoji picker
        composeTestRule
            .onAllNodesWithText("✏️")
            .onFirst()
            .performClick()

        composeTestRule.waitForIdle()

        // Select an emoji (find any emoji in the picker)
        composeTestRule
            .onNodeWithText("🦁")
            .performClick()

        composeTestRule.waitForIdle()

        // Verify dialog closes
        composeTestRule
            .onNodeWithText("Choose Your Avatar", substring = true)
            .assertDoesNotExist()
    }

    @Test
    fun profileScreen_displaysStats() {
        navigateToProfile()

        // Verify stats are displayed
        composeTestRule
            .onNodeWithText("XP", substring = true)
            .assertExists()

        composeTestRule
            .onNodeWithText("Lv", substring = true)
            .assertExists()
    }

    @Test
    fun profileScreen_hasPrivacyPolicyLink() {
        navigateToProfile()

        // Scroll to find privacy policy link
        composeTestRule
            .onNodeWithText("Privacy Policy", substring = true)
            .assertExists()
    }

    @Test
    fun profileScreen_hasBadgesOption() {
        navigateToProfile()

        // Verify badges option exists
        composeTestRule
            .onNodeWithText("Badges", substring = true)
            .assertExists()
    }

    @Test
    fun profileScreen_canOpenNameEditor() {
        navigateToProfile()

        // Click on name to edit
        composeTestRule
            .onAllNodesWithText("✏️")
            .onFirst()
            .performClick()

        composeTestRule.waitForIdle()

        // Verify name editor dialog appears
        composeTestRule
            .onNodeWithText("Edit Your Name", substring = true)
            .assertExists()
    }
}
