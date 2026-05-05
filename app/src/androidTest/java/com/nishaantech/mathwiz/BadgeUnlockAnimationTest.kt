package com.nishaantech.mathwiz

import androidx.compose.ui.test.*
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.graphics.Color
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.BadgeType
import com.nishaantech.mathwiz.ui.components.BadgeUnlockAnimation
import com.nishaantech.mathwiz.ui.theme.MathWizTheme
import kotlinx.coroutines.test.runTest
import org.junit.Rule
import org.junit.Test

/**
 * Instrumented tests for BadgeUnlockAnimation component
 * 
 * Tests cover:
 * - Badge display when not null
 * - Hidden state when badge is null
 * - Auto-dismiss after delay
 * - Correct badge information display
 * - Accessibility support
 */
class BadgeUnlockAnimationTest {
    
    @get:Rule
    val composeTestRule = createComposeRule()
    
    private val testBadge = Badge(
        id = "test_badge",
        name = "Test Badge",
        description = "Test Description",
        unlockCondition = "Test Condition",
        type = BadgeType.LEVEL_MILESTONE,
        subject = null,
        chapter = null,
        icon = "🏆",
        iconResId = 0,
        color = Color.Blue,
        requiredLevel = 5,
        requiredStreak = 0,
        requiredMinSets = 0,
        requiredAccuracy = 0,
        requiredSetsPercentage = 0
    )
    
    @Test
    fun badgeUnlockAnimation_showsWhenBadgeNotNull() {
        var dismissCalled = false
        
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = { dismissCalled = false }
                )
            }
        }
        
        // Wait for animation to appear
        composeTestRule.waitForIdle()
        
        // Verify badge content is displayed
        composeTestRule.onNodeWithText("Test Badge").assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Description").assertIsDisplayed()
    }
    
    @Test
    fun badgeUnlockAnimation_hidesWhenBadgeNull() {
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = null,
                    onDismiss = {}
                )
            }
        }
        
        // Wait for any animations
        composeTestRule.waitForIdle()
        
        // Verify nothing is displayed
        composeTestRule.onNodeWithText("Test Badge").assertDoesNotExist()
    }
    
    @Test
    fun badgeUnlockAnimation_callsOnDismissAfterDelay() {
        var dismissCalled = false
        
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = { dismissCalled = true }
                )
            }
        }
        
        // Wait for auto-dismiss (3.5 seconds)
        composeTestRule.mainClock.autoAdvance = true
        composeTestRule.mainClock.advanceTimeBy(3500)
        composeTestRule.waitForIdle()
        
        // Verify dismiss was called
        assert(dismissCalled) { "onDismiss should be called after 3.5 seconds" }
    }
    
    @Test
    fun badgeUnlockAnimation_displaysCorrectBadgeInfo() {
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = {}
                )
            }
        }
        
        // Wait for animation
        composeTestRule.waitForIdle()
        
        // Verify all badge information is displayed
        composeTestRule.onNodeWithText("🏆").assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Badge").assertIsDisplayed()
        composeTestRule.onNodeWithText("Test Description").assertIsDisplayed()
        
        // Verify "BADGE UNLOCKED" header is displayed
        composeTestRule.onNodeWithText("🎉 BADGE UNLOCKED 🎉").assertIsDisplayed()
    }
    
    @Test
    fun badgeUnlockAnimation_hasAccessibilitySupport() {
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = {}
                )
            }
        }
        
        // Wait for animation
        composeTestRule.waitForIdle()
        
        // Verify root node is displayed
        composeTestRule.onRoot().assertIsDisplayed()
        
        // Verify accessibility announcement exists
        // The announcement should contain badge name and description
        composeTestRule.onNode(
            hasContentDescription("Badge unlocked: Test Badge. Test Description")
        ).assertExists()
    }
    
    @Test
    fun badgeUnlockAnimation_displaysCelebrationMessage() {
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = {}
                )
            }
        }
        
        // Wait for animation and celebration message to appear
        composeTestRule.mainClock.advanceTimeBy(300)
        composeTestRule.waitForIdle()
        
        // Verify at least one celebration message is displayed
        val celebrationMessages = listOf(
            "You did it! 🌟",
            "Amazing work! 🎊",
            "Fantastic! 🎉",
            "You're a star! ⭐",
            "Incredible! 🚀",
            "Well done! 🏆"
        )
        
        var foundMessage = false
        celebrationMessages.forEach { message ->
            try {
                composeTestRule.onNodeWithText(message).assertExists()
                foundMessage = true
            } catch (e: AssertionError) {
                // Message not found, try next
            }
        }
        
        assert(foundMessage) { "At least one celebration message should be displayed" }
    }
    
    @Test
    fun badgeUnlockAnimation_survivesConfigurationChange() {
        var dismissCalled = false
        
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = { dismissCalled = true }
                )
            }
        }
        
        // Wait for animation to appear
        composeTestRule.waitForIdle()
        
        // Verify badge is displayed
        composeTestRule.onNodeWithText("Test Badge").assertIsDisplayed()
        
        // Simulate configuration change by recreating content
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = testBadge,
                    onDismiss = { dismissCalled = true }
                )
            }
        }
        
        // Verify badge is still displayed after recreation
        composeTestRule.onNodeWithText("Test Badge").assertIsDisplayed()
    }
    
    @Test
    fun badgeUnlockAnimation_differentBadgesShowDifferentContent() {
        val badge1 = testBadge.copy(
            id = "badge1",
            name = "First Badge",
            description = "First Description",
            icon = "⭐"
        )
        
        val badge2 = testBadge.copy(
            id = "badge2",
            name = "Second Badge",
            description = "Second Description",
            icon = "🎯"
        )
        
        // Show first badge
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = badge1,
                    onDismiss = {}
                )
            }
        }
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("First Badge").assertIsDisplayed()
        composeTestRule.onNodeWithText("⭐").assertIsDisplayed()
        
        // Show second badge
        composeTestRule.setContent {
            MathWizTheme {
                BadgeUnlockAnimation(
                    badge = badge2,
                    onDismiss = {}
                )
            }
        }
        
        composeTestRule.waitForIdle()
        composeTestRule.onNodeWithText("Second Badge").assertIsDisplayed()
        composeTestRule.onNodeWithText("🎯").assertIsDisplayed()
    }
}
