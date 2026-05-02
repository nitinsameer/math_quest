package com.nishaantech.mathwiz.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Theme Key enum - 5 themes, no system/auto option
 */
enum class ThemeKey {
    CLASSIC,
    SPACE,
    CARTOONISH,
    JUNGLE,
    CANDY
}

/**
 * Special effects enum for background animations
 */
enum class SpecialFx {
    STARS,
    LEAVES,
    NONE
}

/**
 * Navigation emoji set per theme
 */
data class NavEmojis(
    val home: String,
    val challenge: String,
    val progress: String,
    val profile: String,
)

/**
 * Complete color token set for a theme
 */
data class ThemeColors(
    val bgPrimary: Color,
    val bgSecondary: Color,
    val bgCard: Color,
    val bgHero: Color,
    val accentPrimary: Color,
    val accentSecond: Color,
    val textPrimary: Color,
    val textSecond: Color,
    val textMuted: Color,
    val border: Color,
    val streakActive: Color,
    val progressFill: Color,
    val navBg: Color,
    val navActive: Color,
    val navInactive: Color,
    val btnPrimary: Color,
    val btnText: Color,
    val correctAnswer: Color,
    val wrongAnswer: Color,
    val badgeUnlocked: Color,
    val badgeLocked: Color,
    val statVal: Color,
)

/**
 * Border radii values per theme
 */
data class ThemeRadii(
    val card: Dp,
    val btn: Dp,
    val pill: Dp,
)

/**
 * Optional per-tile stat colors (used by Classic theme for coloured tiles)
 * If null, all tiles use statVal color
 */
data class StatTileColors(
    val setsDone: Color,
    val correct: Color,
    val questions: Color,
    val overall: Color,
    val setsDoneBg: Color,
    val correctBg: Color,
    val questionsBg: Color,
    val overallBg: Color,
)

/**
 * Complete theme definition
 */
data class AppTheme(
    val key: ThemeKey,
    val label: String,
    val emoji: String,
    val swatches: Triple<String, String, String>,
    val colors: ThemeColors,
    val radii: ThemeRadii,
    val navEmojis: NavEmojis,
    val specialFx: SpecialFx,
    val statTileColors: StatTileColors? = null,
)

/**
 * All 5 themes as immutable hardcoded objects
 */
object AppThemes {

    /**
     * Theme 0: Classic MathWiz (DEFAULT) — warm cream, purple accent, coloured stat tiles
     */
    val CLASSIC = AppTheme(
        key = ThemeKey.CLASSIC,
        label = "Classic",
        emoji = "🧙",
        swatches = Triple("#fffbf4", "#6c35de", "#ff6b35"),
        colors = ThemeColors(
            bgPrimary    = Color(0xFFFFFBF4),
            bgSecondary  = Color(0xFFF3EEFF),
            bgCard       = Color(0xFFFFFFFF),
            bgHero       = Color(0xFF6C35DE),
            accentPrimary  = Color(0xFF6C35DE),
            accentSecond   = Color(0xFFFF6B35),
            textPrimary  = Color(0xFF1A1240),
            textSecond   = Color(0xFF64748B),
            textMuted    = Color(0xFF94A3B8),
            border       = Color(0xFFE8E0FF),
            streakActive = Color(0xFFFF6B35),
            progressFill = Color(0xFF6C35DE),
            navBg        = Color(0xFFFFFFFF),
            navActive    = Color(0xFF6C35DE),
            navInactive  = Color(0xFF94A3B8),
            btnPrimary   = Color(0xFF6C35DE),
            btnText      = Color(0xFFFFFFFF),
            correctAnswer = Color(0xFFDCFCE7),
            wrongAnswer   = Color(0xFFFEE2E2),
            badgeUnlocked = Color(0xFFEDE7FF),
            badgeLocked   = Color(0xFFF5F5F5),
            statVal      = Color(0xFF6C35DE),
        ),
        radii = ThemeRadii(
            card = 16.dp,
            btn  = 14.dp,
            pill = 20.dp,
        ),
        navEmojis = NavEmojis(
            home      = "\uD83C\uDFE0",
            challenge = "\uD83C\uDFAF",
            progress  = "\uD83D\uDCCA",
            profile   = "\uD83D\uDC64",
        ),
        specialFx = SpecialFx.NONE,
        statTileColors = StatTileColors(
            setsDone    = Color(0xFFEF4444),
            correct     = Color(0xFF22C55E),
            questions   = Color(0xFF3B82F6),
            overall     = Color(0xFF6C35DE),
            setsDoneBg  = Color(0xFFFEE2E2),
            correctBg   = Color(0xFFDCFCE7),
            questionsBg = Color(0xFFDBEAFE),
            overallBg   = Color(0xFFEDE7FF),
        ),
    )
    /**
     * Theme 1: Space Galaxy Adventure
     */
    val SPACE = AppTheme(
        key = ThemeKey.SPACE,
        label = "Space Galaxy",
        emoji = "🌌",
        swatches = Triple("#0a0a2e", "#7c3aed", "#e2e0ff"),
        colors = ThemeColors(
            bgPrimary = Color(0xFF0A0A2E),
            bgSecondary = Color(0xFF12124A),
            bgCard = Color(0xFF1E1E5A),
            bgHero = Color(0xFF12124A),
            accentPrimary = Color(0xFF7C3AED),
            accentSecond = Color(0xFFA78BFA),
            textPrimary = Color(0xFFE2E0FF),
            textSecond = Color(0xFFC4B5FD),
            textMuted = Color(0xFF6666AA),
            border = Color(0xFF2A2A6E),
            streakActive = Color(0xFFF59E0B),
            progressFill = Color(0xFF7C3AED),
            navBg = Color(0xFF12124A),
            navActive = Color(0xFFA78BFA),
            navInactive = Color(0xFF6666CC),
            btnPrimary = Color(0xFF7C3AED),
            btnText = Color(0xFFEDE9FE),
            correctAnswer = Color(0xFF064E3B),
            wrongAnswer = Color(0xFF450A0A),
            badgeUnlocked = Color(0xFF1E1055),
            badgeLocked = Color(0xFF141440),
            statVal = Color(0xFFA78BFA),
        ),
        radii = ThemeRadii(
            card = 16.dp,
            btn = 14.dp,
            pill = 20.dp,
        ),
        navEmojis = NavEmojis(
            home      = "🏠",
            challenge = "🎯",
            progress  = "📊",
            profile   = "👨‍🚀",
        ),
        specialFx = SpecialFx.STARS,
    )
    
    /**
     * Theme 2: Bright & Cartoonish
     */
    val CARTOONISH = AppTheme(
        key = ThemeKey.CARTOONISH,
        label = "Bright & Cartoonish",
        emoji = "☀️",
        swatches = Triple("#fff8e7", "#58cc02", "#1cb0f6"),
        colors = ThemeColors(
            bgPrimary = Color(0xFFFFF8E7),
            bgSecondary = Color(0xFFFFFFFF),
            bgCard = Color(0xFFFFFFFF),
            bgHero = Color(0xFF58CC02),
            accentPrimary = Color(0xFF58CC02),
            accentSecond = Color(0xFF1CB0F6),
            textPrimary = Color(0xFF3C3C3C),
            textSecond = Color(0xFF3C3C3C),
            textMuted = Color(0xFFAFAFAF),
            border = Color(0xFFE5E5E5),
            streakActive = Color(0xFFF5A623),
            progressFill = Color(0xFF58CC02),
            navBg = Color(0xFFFFFFFF),
            navActive = Color(0xFFF5A623),
            navInactive = Color(0xFFCCCCCC),
            btnPrimary = Color(0xFF58CC02),
            btnText = Color(0xFFFFFFFF),
            correctAnswer = Color(0xFFD4EDDA),
            wrongAnswer = Color(0xFFF8D7DA),
            badgeUnlocked = Color(0xFFFFF3CD),
            badgeLocked = Color(0xFFF5F5F5),
            statVal = Color(0xFF58CC02),
        ),
        radii = ThemeRadii(
            card = 18.dp,
            btn = 16.dp,
            pill = 24.dp,
        ),
        navEmojis = NavEmojis(
            home      = "🏠",
            challenge = "🎯",
            progress  = "📊",
            profile   = "👤",
        ),
        specialFx = SpecialFx.NONE,
    )
    
    /**
     * Theme 3: Jungle Explorer
     */
    val JUNGLE = AppTheme(
        key = ThemeKey.JUNGLE,
        label = "Jungle Explorer",
        emoji = "🌿",
        swatches = Triple("#1a2e1a", "#7dca5a", "#3a5c3a"),
        colors = ThemeColors(
            bgPrimary = Color(0xFF1A2E1A),
            bgSecondary = Color(0xFF243824),
            bgCard = Color(0xFF243824),
            bgHero = Color(0xFF2D4A2D),
            accentPrimary = Color(0xFF7DCA5A),
            accentSecond = Color(0xFF5BC0DE),
            textPrimary = Color(0xFFE8F5E8),
            textSecond = Color(0xFFC8E8C8),
            textMuted = Color(0xFF5A8A5A),
            border = Color(0xFF3A5C3A),
            streakActive = Color(0xFF7DCA5A),
            progressFill = Color(0xFF7DCA5A),
            navBg = Color(0xFF142014),
            navActive = Color(0xFF7DCA5A),
            navInactive = Color(0xFF4A7C4A),
            btnPrimary = Color(0xFF7DCA5A),
            btnText = Color(0xFF1A2E1A),
            correctAnswer = Color(0xFF1A3A1A),
            wrongAnswer = Color(0xFF3A1A1A),
            badgeUnlocked = Color(0xFF1E3A1A),
            badgeLocked = Color(0xFF1A2E1A),
            statVal = Color(0xFF7DCA5A),
        ),
        radii = ThemeRadii(
            card = 14.dp,
            btn = 14.dp,
            pill = 20.dp,
        ),
        navEmojis = NavEmojis(
            home      = "🏠",
            challenge = "🎯",
            progress  = "📊",
            profile   = "🦁",
        ),
        specialFx = SpecialFx.LEAVES,
    )
    
    /**
     * Theme 4: Candy Shop
     */
    val CANDY = AppTheme(
        key = ThemeKey.CANDY,
        label = "Candy Shop",
        emoji = "🍭",
        swatches = Triple("#fff0f8", "#ff69b4", "#ffd6ec"),
        colors = ThemeColors(
            bgPrimary = Color(0xFFFFF0F8),
            bgSecondary = Color(0xFFFFFFFF),
            bgCard = Color(0xFFFFFFFF),
            bgHero = Color(0xFFFF69B4),
            accentPrimary = Color(0xFFFF69B4),
            accentSecond = Color(0xFFFF9D00),
            textPrimary = Color(0xFFCC2277),
            textSecond = Color(0xFFCC2277),
            textMuted = Color(0xFFFFB3D9),
            border = Color(0xFFFFD6EC),
            streakActive = Color(0xFFFF69B4),
            progressFill = Color(0xFFFF69B4),
            navBg = Color(0xFFFFFFFF),
            navActive = Color(0xFFFF69B4),
            navInactive = Color(0xFFFFB3D9),
            btnPrimary = Color(0xFFFF69B4),
            btnText = Color(0xFFFFFFFF),
            correctAnswer = Color(0xFFD4F5E9),
            wrongAnswer = Color(0xFFFDE8E8),
            badgeUnlocked = Color(0xFFFFF0F8),
            badgeLocked = Color(0xFFFAFAFA),
            statVal = Color(0xFFFF69B4),
        ),
        radii = ThemeRadii(
            card = 18.dp,
            btn = 16.dp,
            pill = 24.dp,
        ),
        navEmojis = NavEmojis(
            home      = "🏠",
            challenge = "🎯",
            progress  = "📊",
            profile   = "🍰",
        ),
        specialFx = SpecialFx.NONE,
    )
    
    /**
     * Get theme by key
     */
    fun getTheme(key: ThemeKey): AppTheme {
        return when (key) {
            ThemeKey.CLASSIC     -> CLASSIC
            ThemeKey.SPACE       -> SPACE
            ThemeKey.CARTOONISH  -> CARTOONISH
            ThemeKey.JUNGLE      -> JUNGLE
            ThemeKey.CANDY       -> CANDY
        }
    }

    /**
     * Get all themes as a list
     */
    fun getAllThemes(): List<AppTheme> {
        return listOf(CLASSIC, SPACE, CARTOONISH, JUNGLE, CANDY)
    }
}


