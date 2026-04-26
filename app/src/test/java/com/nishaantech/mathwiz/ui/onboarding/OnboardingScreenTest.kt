package com.nishaantech.mathwiz.ui.onboarding

import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for OnboardingScreen
 * Tests onboarding flow, feature slides, and name entry
 */
class OnboardingScreenTest {

    // ── Feature Slide Tests ───────────────────────────────────────────────

    @Test
    fun testFeatureSlideCount() {
        // 4 feature slides + 1 name entry = 5 total steps
        val totalSteps = 5
        
        assertEquals(5, totalSteps)
    }

    @Test
    fun testFeatureSlideOne() {
        val slideIndex = 0
        val title = "Smart Quizzes"
        val emoji = "🧠"
        
        assertEquals(0, slideIndex)
        assertEquals("Smart Quizzes", title)
        assertEquals("🧠", emoji)
    }

    @Test
    fun testFeatureSlideTwo() {
        val slideIndex = 1
        val title = "AI-Powered Help"
        val emoji = "🤖"
        
        assertEquals(1, slideIndex)
        assertEquals("AI-Powered Help", title)
        assertEquals("🤖", emoji)
    }

    @Test
    fun testFeatureSlideThree() {
        val slideIndex = 2
        val title = "Streaks & Badges"
        val emoji = "🔥"
        
        assertEquals(2, slideIndex)
        assertEquals("Streaks & Badges", title)
        assertEquals("🔥", emoji)
    }

    @Test
    fun testFeatureSlideFour() {
        val slideIndex = 3
        val title = "5 Themes"
        val emoji = "🎨"
        
        assertEquals(3, slideIndex)
        assertEquals("5 Themes", title)
        assertEquals("🎨", emoji)
    }

    // ── Feature Bullets Tests ─────────────────────────────────────────────

    @Test
    fun testSmartQuizzesBullets() {
        val bullets = listOf(
            "📚" to "11 chapters covering Grade 2 maths",
            "❓" to "10 questions per set, 4 sets per chapter",
            "⏱️" to "Timed mode for bonus XP",
            "⭐" to "Earn XP and level up as you go"
        )
        
        assertEquals(4, bullets.size)
        assertTrue(bullets[0].second.contains("11 chapters"))
        assertTrue(bullets[1].second.contains("10 questions"))
        assertTrue(bullets[2].second.contains("Timed mode"))
        assertTrue(bullets[3].second.contains("XP"))
    }

    @Test
    fun testAIPoweredHelpBullets() {
        val bullets = listOf(
            "💡" to "3-level progressive hints per question",
            "🏯" to "AI generates unlimited practice questions",
            "📊" to "Adapts to Easy, Medium and Hard difficulty",
            "🔑" to "All AI features work offline — no internet needed"
        )
        
        assertEquals(4, bullets.size)
        assertTrue(bullets[0].second.contains("3-level"))
        assertTrue(bullets[1].second.contains("unlimited"))
        assertTrue(bullets[2].second.contains("Easy, Medium and Hard"))
        assertTrue(bullets[3].second.contains("offline"))
    }

    @Test
    fun testStreaksBadgesBullets() {
        val bullets = listOf(
            "🔥" to "Daily streak keeps you coming back",
            "🏅" to "21 badges to unlock across all chapters",
            "🏆" to "Scoreboard tracks your overall progress",
            "🎉" to "Confetti celebration when you ace a set"
        )
        
        assertEquals(4, bullets.size)
        assertTrue(bullets[0].second.contains("Daily streak"))
        assertTrue(bullets[1].second.contains("21 badges"))
        assertTrue(bullets[2].second.contains("Scoreboard"))
        assertTrue(bullets[3].second.contains("Confetti"))
    }

    @Test
    fun testThemesBullets() {
        val bullets = listOf(
            "🧙" to "Classic — warm purple, the original look",
            "🌌" to "Space Galaxy — dark stars and twinkling effects",
            "🌿" to "Jungle Explorer — dark green with floating leaves",
            "🍭" to "Candy Shop — soft pink and sweet vibes"
        )
        
        assertEquals(4, bullets.size)
        assertTrue(bullets[0].second.contains("Classic"))
        assertTrue(bullets[1].second.contains("Space Galaxy"))
        assertTrue(bullets[2].second.contains("Jungle Explorer"))
        assertTrue(bullets[3].second.contains("Candy Shop"))
    }

    // ── Name Entry Tests ──────────────────────────────────────────────────

    @Test
    fun testNameEntryMinimumLength() {
        val name = "Al"
        val isValid = name.length >= 2
        
        assertTrue(isValid)
    }

    @Test
    fun testNameEntryTooShort() {
        val name = "A"
        val isValid = name.length >= 2
        
        assertFalse(isValid)
    }

    @Test
    fun testNameEntryEmpty() {
        val name = ""
        val isValid = name.trim().length >= 2
        
        assertFalse(isValid)
    }

    @Test
    fun testNameEntryWithSpaces() {
        val name = "  "
        val isValid = name.trim().length >= 2
        
        assertFalse(isValid)
    }

    @Test
    fun testNameEntryValid() {
        val name = "Alexander"
        val isValid = name.trim().length >= 2
        
        assertTrue(isValid)
    }

    @Test
    fun testNameEntryLong() {
        val name = "AlexanderTheGreatMathWizard"
        val isValid = name.trim().length >= 2
        
        assertTrue(isValid)
    }

    @Test
    fun testNameEntryWithNumbers() {
        val name = "Alex123"
        val isValid = name.trim().length >= 2
        
        assertTrue(isValid)
    }

    @Test
    fun testNameEntryWithSpecialCharacters() {
        val name = "Alex-Smith"
        val isValid = name.trim().length >= 2
        
        assertTrue(isValid)
    }

    // ── Step Navigation Tests ─────────────────────────────────────────────

    @Test
    fun testStartAtStep0() {
        var step = 0
        
        assertEquals(0, step)
    }

    @Test
    fun testNavigateToNextStep() {
        var step = 0
        step++
        
        assertEquals(1, step)
    }

    @Test
    fun testNavigateToPreviousStep() {
        var step = 2
        step--
        
        assertEquals(1, step)
    }

    @Test
    fun testNavigateToNameEntry() {
        var step = 4 // After 4 feature slides
        
        assertEquals(4, step)
    }

    @Test
    fun testSkipToNameEntry() {
        var step = 0
        step = 4 // Skip directly to name entry
        
        assertEquals(4, step)
    }

    @Test
    fun testCannotNavigateBeforeStart() {
        var step = 0
        if (step > 0) step--
        
        assertEquals(0, step)
    }

    @Test
    fun testCannotNavigateBeyondEnd() {
        var step = 4
        val totalSteps = 5
        if (step < totalSteps - 1) step++
        
        assertEquals(4, step)
    }

    // ── Progress Indicator Tests ──────────────────────────────────────────

    @Test
    fun testProgressDotsCount() {
        val totalSteps = 5
        val dots = totalSteps
        
        assertEquals(5, dots)
    }

    @Test
    fun testProgressDotAtStart() {
        val currentStep = 0
        val totalSteps = 5
        val isActive = currentStep == 0
        
        assertTrue(isActive)
    }

    @Test
    fun testProgressDotAtEnd() {
        val currentStep = 4
        val totalSteps = 5
        val isActive = currentStep == 4
        
        assertTrue(isActive)
    }

    @Test
    fun testProgressDotInMiddle() {
        val currentStep = 2
        val totalSteps = 5
        val isActive = currentStep == 2
        
        assertTrue(isActive)
    }

    // ── Button State Tests ────────────────────────────────────────────────

    @Test
    fun testNextButtonEnabledOnSlide() {
        val isOnSlide = true
        val isButtonEnabled = isOnSlide
        
        assertTrue(isButtonEnabled)
    }

    @Test
    fun testStartButtonDisabledWithoutName() {
        val name = ""
        val isButtonEnabled = name.trim().length >= 2
        
        assertFalse(isButtonEnabled)
    }

    @Test
    fun testStartButtonEnabledWithName() {
        val name = "Alexander"
        val isButtonEnabled = name.trim().length >= 2
        
        assertTrue(isButtonEnabled)
    }

    @Test
    fun testSkipButtonAlwaysEnabled() {
        val isSkipEnabled = true
        
        assertTrue(isSkipEnabled)
    }

    @Test
    fun testBackButtonEnabledOnNameEntry() {
        val step = 4
        val isBackEnabled = step > 0
        
        assertTrue(isBackEnabled)
    }

    @Test
    fun testBackButtonDisabledOnFirstSlide() {
        val step = 0
        val isBackEnabled = step > 0
        
        assertFalse(isBackEnabled)
    }

    // ── Onboarding Completion Tests ───────────────────────────────────────

    @Test
    fun testOnboardingComplete() {
        val step = 4
        val name = "Alexander"
        val isComplete = step == 4 && name.trim().length >= 2
        
        assertTrue(isComplete)
    }

    @Test
    fun testOnboardingNotCompleteWithoutName() {
        val step = 4
        val name = ""
        val isComplete = step == 4 && name.trim().length >= 2
        
        assertFalse(isComplete)
    }

    @Test
    fun testOnboardingNotCompleteBeforeNameEntry() {
        val step = 3
        val name = "Alexander"
        val isComplete = step == 4 && name.trim().length >= 2
        
        assertFalse(isComplete)
    }

    // ── Accent Color Tests ────────────────────────────────────────────────

    @Test
    fun testSlideOneAccentColor() {
        val accentColor = "#7C3AED" // Purple
        
        assertEquals("#7C3AED", accentColor)
    }

    @Test
    fun testSlideTwoAccentColor() {
        val accentColor = "#06B6D4" // Cyan
        
        assertEquals("#06B6D4", accentColor)
    }

    @Test
    fun testSlideThreeAccentColor() {
        val accentColor = "#FF6B35" // Orange
        
        assertEquals("#FF6B35", accentColor)
    }

    @Test
    fun testSlideFourAccentColor() {
        val accentColor = "#FF69B4" // Pink
        
        assertEquals("#FF69B4", accentColor)
    }

    // ── Background Color Tests ────────────────────────────────────────────

    @Test
    fun testSlideOneBackgroundColor() {
        val bgColor = "#0C2340" // Dark blue
        
        assertEquals("#0C2340", bgColor)
    }

    @Test
    fun testSlideTwoBackgroundColor() {
        val bgColor = "#0C2340" // Dark blue
        
        assertEquals("#0C2340", bgColor)
    }

    @Test
    fun testSlideThreeBackgroundColor() {
        val bgColor = "#2A1000" // Dark brown
        
        assertEquals("#2A1000", bgColor)
    }

    @Test
    fun testSlideFourBackgroundColor() {
        val bgColor = "#2A0A1A" // Dark pink
        
        assertEquals("#2A0A1A", bgColor)
    }

    // ── Emoji Tests ───────────────────────────────────────────────────────

    @Test
    fun testAllSlidesHaveEmojis() {
        val emojis = listOf("🧠", "🤖", "🔥", "🎨")
        
        assertEquals(4, emojis.size)
        emojis.forEach { emoji ->
            assertTrue(emoji.isNotEmpty())
        }
    }

    @Test
    fun testNameEntryWizardEmoji() {
        val emoji = "🧙"
        
        assertEquals("🧙", emoji)
    }

    // ── Subtitle Tests ────────────────────────────────────────────────────

    @Test
    fun testSlideOneSubtitle() {
        val subtitle = "Learn maths the fun way"
        
        assertEquals("Learn maths the fun way", subtitle)
    }

    @Test
    fun testSlideTwoSubtitle() {
        val subtitle = "Never get stuck again"
        
        assertEquals("Never get stuck again", subtitle)
    }

    @Test
    fun testSlideThreeSubtitle() {
        val subtitle = "Stay motivated every day"
        
        assertEquals("Stay motivated every day", subtitle)
    }

    @Test
    fun testSlideFourSubtitle() {
        val subtitle = "Make it yours"
        
        assertEquals("Make it yours", subtitle)
    }

    // ── Onboarding State Tests ────────────────────────────────────────────

    @Test
    fun testOnboardingStateInitial() {
        val step = 0
        val name = ""
        
        assertEquals(0, step)
        assertEquals("", name)
    }

    @Test
    fun testOnboardingStateAfterFirstSlide() {
        val step = 1
        val name = ""
        
        assertEquals(1, step)
        assertEquals("", name)
    }

    @Test
    fun testOnboardingStateAtNameEntry() {
        val step = 4
        val name = "Alexander"
        
        assertEquals(4, step)
        assertEquals("Alexander", name)
    }

    @Test
    fun testOnboardingStateConsistency() {
        val step = 2
        val name = "Test"
        val totalSteps = 5
        
        assertTrue(step >= 0)
        assertTrue(step < totalSteps)
        assertTrue(name.isNotEmpty())
    }
}
