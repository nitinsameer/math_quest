package com.nishaantech.mathwiz.ui.theme

import androidx.compose.ui.graphics.Color
import org.junit.Assert.*
import org.junit.Test

/**
 * Unit tests for AppThemes
 * Tests theme definitions, colors, and theme retrieval
 */
class AppThemesTest {

    // ── Theme Retrieval Tests ─────────────────────────────────────────────

    @Test
    fun testGetThemeClassic() {
        val theme = AppThemes.getTheme(ThemeKey.CLASSIC)
        
        assertNotNull(theme)
        assertEquals(ThemeKey.CLASSIC, theme.key)
        assertEquals("Classic", theme.label)
        assertEquals("🧙", theme.emoji)
    }

    @Test
    fun testGetThemeSpace() {
        val theme = AppThemes.getTheme(ThemeKey.SPACE)
        
        assertNotNull(theme)
        assertEquals(ThemeKey.SPACE, theme.key)
        assertEquals("Space Galaxy", theme.label)
        assertEquals("🌌", theme.emoji)
    }

    @Test
    fun testGetThemeCartoonish() {
        val theme = AppThemes.getTheme(ThemeKey.CARTOONISH)
        
        assertNotNull(theme)
        assertEquals(ThemeKey.CARTOONISH, theme.key)
        assertEquals("Bright & Cartoonish", theme.label)
        assertEquals("☀️", theme.emoji)
    }

    @Test
    fun testGetThemeJungle() {
        val theme = AppThemes.getTheme(ThemeKey.JUNGLE)
        
        assertNotNull(theme)
        assertEquals(ThemeKey.JUNGLE, theme.key)
        assertEquals("Jungle Explorer", theme.label)
        assertEquals("🌿", theme.emoji)
    }

    @Test
    fun testGetThemeCandy() {
        val theme = AppThemes.getTheme(ThemeKey.CANDY)
        
        assertNotNull(theme)
        assertEquals(ThemeKey.CANDY, theme.key)
        assertEquals("Candy Shop", theme.label)
        assertEquals("🍭", theme.emoji)
    }

    @Test
    fun testGetAllThemes() {
        val themes = AppThemes.getAllThemes()
        
        assertEquals(5, themes.size)
        assertTrue(themes.any { it.key == ThemeKey.CLASSIC })
        assertTrue(themes.any { it.key == ThemeKey.SPACE })
        assertTrue(themes.any { it.key == ThemeKey.CARTOONISH })
        assertTrue(themes.any { it.key == ThemeKey.JUNGLE })
        assertTrue(themes.any { it.key == ThemeKey.CANDY })
    }

    // ── Classic Theme Tests ───────────────────────────────────────────────

    @Test
    fun testClassicThemeColors() {
        val theme = AppThemes.CLASSIC
        
        assertEquals(Color(0xFFFFFBF4), theme.colors.bgPrimary)
        assertEquals(Color(0xFF6C35DE), theme.colors.accentPrimary)
        assertEquals(Color(0xFFFF6B35), theme.colors.accentSecond)
        assertEquals(Color(0xFF1A1240), theme.colors.textPrimary)
    }

    @Test
    fun testClassicThemeRadii() {
        val theme = AppThemes.CLASSIC
        
        assertNotNull(theme.radii)
        assertTrue(theme.radii.card.value > 0)
        assertTrue(theme.radii.btn.value > 0)
        assertTrue(theme.radii.pill.value > 0)
    }

    @Test
    fun testClassicThemeNavEmojis() {
        val theme = AppThemes.CLASSIC
        
        assertNotNull(theme.navEmojis)
        assertEquals("🏠", theme.navEmojis.home)
        assertEquals("📊", theme.navEmojis.progress)
        assertEquals("👤", theme.navEmojis.profile)
    }

    @Test
    fun testClassicThemeSpecialFx() {
        val theme = AppThemes.CLASSIC
        
        assertEquals(SpecialFx.NONE, theme.specialFx)
    }

    @Test
    fun testClassicThemeStatTileColors() {
        val theme = AppThemes.CLASSIC
        
        assertNotNull(theme.statTileColors)
        assertNotNull(theme.statTileColors?.setsDone)
        assertNotNull(theme.statTileColors?.correct)
        assertNotNull(theme.statTileColors?.questions)
        assertNotNull(theme.statTileColors?.overall)
    }

    // ── Space Theme Tests ─────────────────────────────────────────────────

    @Test
    fun testSpaceThemeColors() {
        val theme = AppThemes.SPACE
        
        assertEquals(Color(0xFF0A0A2E), theme.colors.bgPrimary)
        assertEquals(Color(0xFF7C3AED), theme.colors.accentPrimary)
        assertEquals(Color(0xFFA78BFA), theme.colors.accentSecond)
        assertEquals(Color(0xFFE2E0FF), theme.colors.textPrimary)
    }

    @Test
    fun testSpaceThemeSpecialFx() {
        val theme = AppThemes.SPACE
        
        assertEquals(SpecialFx.STARS, theme.specialFx)
    }

    @Test
    fun testSpaceThemeNavEmojis() {
        val theme = AppThemes.SPACE
        
        assertEquals("👨‍🚀", theme.navEmojis.profile)
    }

    // ── Cartoonish Theme Tests ────────────────────────────────────────────

    @Test
    fun testCartoonishThemeColors() {
        val theme = AppThemes.CARTOONISH
        
        assertEquals(Color(0xFFFFF8E7), theme.colors.bgPrimary)
        assertEquals(Color(0xFF58CC02), theme.colors.accentPrimary)
        assertEquals(Color(0xFF1CB0F6), theme.colors.accentSecond)
        assertEquals(Color(0xFF3C3C3C), theme.colors.textPrimary)
    }

    @Test
    fun testCartoonishThemeRadii() {
        val theme = AppThemes.CARTOONISH
        
        // Cartoonish has larger radii
        assertTrue(theme.radii.card.value > AppThemes.CLASSIC.radii.card.value)
        assertTrue(theme.radii.pill.value > AppThemes.CLASSIC.radii.pill.value)
    }

    // ── Jungle Theme Tests ────────────────────────────────────────────────

    @Test
    fun testJungleThemeColors() {
        val theme = AppThemes.JUNGLE
        
        assertEquals(Color(0xFF1A2E1A), theme.colors.bgPrimary)
        assertEquals(Color(0xFF7DCA5A), theme.colors.accentPrimary)
        assertEquals(Color(0xFF5BC0DE), theme.colors.accentSecond)
        assertEquals(Color(0xFFE8F5E8), theme.colors.textPrimary)
    }

    @Test
    fun testJungleThemeSpecialFx() {
        val theme = AppThemes.JUNGLE
        
        assertEquals(SpecialFx.LEAVES, theme.specialFx)
    }

    // ── Candy Theme Tests ─────────────────────────────────────────────────

    @Test
    fun testCandyThemeColors() {
        val theme = AppThemes.CANDY
        
        assertEquals(Color(0xFFFFF0F8), theme.colors.bgPrimary)
        assertEquals(Color(0xFFFF69B4), theme.colors.accentPrimary)
        assertEquals(Color(0xFFFF9D00), theme.colors.accentSecond)
        assertEquals(Color(0xFFCC2277), theme.colors.textPrimary)
    }

    // ── Color Consistency Tests ───────────────────────────────────────────

    @Test
    fun testAllThemesHaveCompleteColorSet() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.colors.bgPrimary)
            assertNotNull(theme.colors.bgSecondary)
            assertNotNull(theme.colors.bgCard)
            assertNotNull(theme.colors.accentPrimary)
            assertNotNull(theme.colors.accentSecond)
            assertNotNull(theme.colors.textPrimary)
            assertNotNull(theme.colors.textSecond)
            assertNotNull(theme.colors.border)
        }
    }

    @Test
    fun testAllThemesHaveNavEmojis() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.navEmojis)
            assertTrue(theme.navEmojis.home.isNotEmpty())
            assertTrue(theme.navEmojis.progress.isNotEmpty())
            assertTrue(theme.navEmojis.profile.isNotEmpty())
        }
    }

    @Test
    fun testAllThemesHaveRadii() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.radii)
            assertTrue(theme.radii.card.value > 0)
            assertTrue(theme.radii.btn.value > 0)
            assertTrue(theme.radii.pill.value > 0)
        }
    }

    @Test
    fun testAllThemesHaveSpecialFx() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.specialFx)
        }
    }

    // ── Theme Data Structure Tests ────────────────────────────────────────

    @Test
    fun testThemeHasLabel() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.label)
            assertTrue(theme.label.isNotEmpty())
        }
    }

    @Test
    fun testThemeHasEmoji() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.emoji)
            assertTrue(theme.emoji.isNotEmpty())
        }
    }

    @Test
    fun testThemeHasSwatches() {
        AppThemes.getAllThemes().forEach { theme ->
            assertNotNull(theme.swatches)
            assertNotNull(theme.swatches.first)
            assertNotNull(theme.swatches.second)
            assertNotNull(theme.swatches.third)
        }
    }

    // ── Theme Key Enum Tests ──────────────────────────────────────────────

    @Test
    fun testThemeKeyValues() {
        val keys = ThemeKey.values()
        
        assertEquals(5, keys.size)
        assertTrue(keys.contains(ThemeKey.CLASSIC))
        assertTrue(keys.contains(ThemeKey.SPACE))
        assertTrue(keys.contains(ThemeKey.CARTOONISH))
        assertTrue(keys.contains(ThemeKey.JUNGLE))
        assertTrue(keys.contains(ThemeKey.CANDY))
    }

    // ── Special FX Enum Tests ─────────────────────────────────────────────

    @Test
    fun testSpecialFxValues() {
        val fxValues = SpecialFx.values()
        
        assertTrue(fxValues.contains(SpecialFx.STARS))
        assertTrue(fxValues.contains(SpecialFx.LEAVES))
        assertTrue(fxValues.contains(SpecialFx.NONE))
    }

    @Test
    fun testThemesUseSpecialFx() {
        val spaceTheme = AppThemes.SPACE
        val jungleTheme = AppThemes.JUNGLE
        val classicTheme = AppThemes.CLASSIC
        
        assertEquals(SpecialFx.STARS, spaceTheme.specialFx)
        assertEquals(SpecialFx.LEAVES, jungleTheme.specialFx)
        assertEquals(SpecialFx.NONE, classicTheme.specialFx)
    }

    // ── Color Contrast Tests ──────────────────────────────────────────────

    @Test
    fun testTextColorContrast() {
        AppThemes.getAllThemes().forEach { theme ->
            // Text primary should be different from background
            assertNotEquals(theme.colors.textPrimary, theme.colors.bgPrimary)
            assertNotEquals(theme.colors.textPrimary, theme.colors.bgCard)
        }
    }

    @Test
    fun testAccentColorDifference() {
        AppThemes.getAllThemes().forEach { theme ->
            // Primary and secondary accents should be different
            assertNotEquals(theme.colors.accentPrimary, theme.colors.accentSecond)
        }
    }

    // ── Theme Immutability Tests ──────────────────────────────────────────

    @Test
    fun testThemesAreImmutable() {
        val theme1 = AppThemes.CLASSIC
        val theme2 = AppThemes.CLASSIC
        
        // Should be the same object (singleton pattern)
        assertEquals(theme1, theme2)
    }

    @Test
    fun testGetThemeReturnsConsistentResults() {
        val theme1 = AppThemes.getTheme(ThemeKey.CLASSIC)
        val theme2 = AppThemes.getTheme(ThemeKey.CLASSIC)
        
        assertEquals(theme1, theme2)
    }

    // ── Nav Emoji Consistency Tests ───────────────────────────────────────

    @Test
    fun testNavEmojisAreUnique() {
        AppThemes.getAllThemes().forEach { theme ->
            val emojis = listOf(
                theme.navEmojis.home,
                theme.navEmojis.progress,
                theme.navEmojis.profile
            )
            
            // All emojis should be different
            assertEquals(3, emojis.toSet().size)
        }
    }

    // ── Stat Tile Colors Tests ────────────────────────────────────────────

    @Test
    fun testClassicHasStatTileColors() {
        val theme = AppThemes.CLASSIC
        
        assertNotNull(theme.statTileColors)
        val colors = theme.statTileColors!!
        
        assertNotNull(colors.setsDone)
        assertNotNull(colors.correct)
        assertNotNull(colors.questions)
        assertNotNull(colors.overall)
        assertNotNull(colors.setsDoneBg)
        assertNotNull(colors.correctBg)
        assertNotNull(colors.questionsBg)
        assertNotNull(colors.overallBg)
    }

    @Test
    fun testOtherThemesNoStatTileColors() {
        val spaceTheme = AppThemes.SPACE
        val candyTheme = AppThemes.CANDY
        
        assertNull(spaceTheme.statTileColors)
        assertNull(candyTheme.statTileColors)
    }

    // ── Theme Swatches Tests ──────────────────────────────────────────────

    @Test
    fun testThemeSwatchesAreHexColors() {
        AppThemes.getAllThemes().forEach { theme ->
            val (bg, accent, secondary) = theme.swatches
            
            // Should be valid hex color strings
            assertTrue(bg.startsWith("#"))
            assertTrue(accent.startsWith("#"))
            assertTrue(secondary.startsWith("#"))
            
            // Should be 7 characters (# + 6 hex digits)
            assertEquals(7, bg.length)
            assertEquals(7, accent.length)
            assertEquals(7, secondary.length)
        }
    }
}
