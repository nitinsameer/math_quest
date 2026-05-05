package com.nishaantech.mathwiz.ui.theme

import androidx.compose.ui.graphics.Color

// ═══════════════════════════════════════════════════════════════════════════════
// CENTRALIZED COLOR CONSTANTS
// ═══════════════════════════════════════════════════════════════════════════════

// SEMANTIC COLORS - Use these instead of hardcoded colors
object SemanticColors {
    // Status Colors
    val SUCCESS = Color(0xFF22C55E)      // Green - Correct answers, success states
    val ERROR = Color(0xFFEF4444)        // Red - Wrong answers, errors, warnings
    val WARNING = Color(0xFFFBBF24)      // Amber - Warnings, caution
    val INFO = Color(0xFF60A5FA)         // Blue - Information, neutral
    
    // Accent Colors
    val ACCENT_GOLD = Color(0xFFFFD700)  // Gold - Daily challenges, special
    val ACCENT_ORANGE = Color(0xFFFFA500) // Orange - Highlights
    
    // Neutral Colors
    val TRANSPARENT_WHITE_12 = Color.White.copy(alpha = 0.12f)
    val TRANSPARENT_WHITE_08 = Color.White.copy(alpha = 0.08f)
    val TRANSPARENT_WHITE_25 = Color.White.copy(alpha = 0.25f)
    val TRANSPARENT_WHITE_22 = Color.White.copy(alpha = 0.22f)
}

// THEME-SPECIFIC COLORS
object ThemeColorPalettes {
    // SPACE THEME
    object Space {
        val BG_PRIMARY = Color(0xFF0A0A2E)
        val BG_CARD = Color(0xFF1A1A4D)
        val ACCENT_PRIMARY = Color(0xFF7C3AED)
        val ACCENT_SECONDARY = Color(0xFFA78BFA)
        val TEXT_PRIMARY = Color(0xFFE2E0FF)
        val TEXT_SECONDARY = Color(0xFFB8B5D6)
        val BORDER = Color(0xFF3A3A9A)
        val SCOREBOARD_BG = Color(0xFF1E1E5A)
        val SCOREBOARD_BORDER = Color(0xFF7C3AED).copy(alpha = 0.5f)
        val CARD_BG = Color(0xFF12124A)
        val CARD_BORDER = Color(0xFF3A3A9A).copy(alpha = 0.4f)
        val TITLE_COLOR = Color(0xFFC4B5FD)
        val SETS_COLOR = Color(0xFFF59E0B)
        val CORRECT_COLOR = Color(0xFF10B981)
        val QUESTIONS_COLOR = Color(0xFF60A5FA)
        val OVERALL_COLOR = Color(0xFFEC4899)
    }
    
    // JUNGLE THEME
    object Jungle {
        val BG_PRIMARY = Color(0xFF1A2E1A)
        val BG_CARD = Color(0xFF2A4A2A)
        val ACCENT_PRIMARY = Color(0xFF7DCA5A)
        val ACCENT_SECONDARY = Color(0xFF5BC0DE)
        val TEXT_PRIMARY = Color(0xFFE8F5E8)
        val TEXT_SECONDARY = Color(0xFFC8E6C9)
        val BORDER = Color(0xFF4ADE80)
        val SCOREBOARD_BG = Color(0xFF1B3A2F)
        val SCOREBOARD_BORDER = Color(0xFF4ADE80)
        val CARD_BG = Color(0xFF0F2419).copy(alpha = 0.6f)
        val CARD_BORDER = Color(0xFF4ADE80).copy(alpha = 0.3f)
        val TITLE_COLOR = Color(0xFF86EFAC)
        val SETS_COLOR = Color(0xFFFBBF24)
        val CORRECT_COLOR = Color(0xFF4ADE80)
        val QUESTIONS_COLOR = Color(0xFF60A5FA)
        val OVERALL_COLOR = Color(0xFFFBBF24)
    }
    
    // CANDY THEME
    object Candy {
        val BG_PRIMARY = Color(0xFFFFF0F8)
        val BG_CARD = Color(0xFFFFF9E6)
        val ACCENT_PRIMARY = Color(0xFFFF69B4)
        val ACCENT_SECONDARY = Color(0xFFFF9D00)
        val TEXT_PRIMARY = Color(0xFFCC2277)
        val TEXT_SECONDARY = Color(0xFFE85BA8)
        val BORDER = Color(0xFFEC4899)
        val SCOREBOARD_BG = Color(0xFFFCE7F3)
        val SCOREBOARD_BORDER = Color(0xFFEC4899)
        val CARD_BG = Color(0xFFFFF0F9)
        val CARD_BORDER = Color(0xFFF9A8D4).copy(alpha = 0.4f)
        val TITLE_COLOR = Color(0xFFEC4899)
        val SETS_COLOR = Color(0xFFF59E0B)
        val CORRECT_COLOR = Color(0xFF10B981)
        val QUESTIONS_COLOR = Color(0xFFEC4899)
        val OVERALL_COLOR = Color(0xFFEC4899)
    }
    
    // CARTOONISH THEME
    object Cartoonish {
        val BG_PRIMARY = Color(0xFFFFF8E7)
        val BG_CARD = Color(0xFFFFF9E6)
        val ACCENT_PRIMARY = Color(0xFF58CC02)
        val ACCENT_SECONDARY = Color(0xFF1CB0F6)
        val TEXT_PRIMARY = Color(0xFF3C3C3C)
        val TEXT_SECONDARY = Color(0xFF666666)
        val BORDER = Color(0xFF58CC02).copy(alpha = 0.3f)
        val SCOREBOARD_BG = Color(0xFFFFFBF4)
        val SCOREBOARD_BORDER = Color(0xFF58CC02).copy(alpha = 0.3f)
        val CARD_BG = Color(0xFFFFF9E6)
        val CARD_BORDER = Color(0xFFE9D5FF).copy(alpha = 0.4f)
        val TITLE_COLOR = Color(0xFF3B82F6)
        val SETS_COLOR = Color(0xFFF59E0B)
        val CORRECT_COLOR = Color(0xFF10B981)
        val QUESTIONS_COLOR = Color(0xFF3B82F6)
        val OVERALL_COLOR = Color(0xFFEC4899)
    }
    
    // CLASSIC THEME
    object Classic {
        val BG_PRIMARY = Color(0xFFFFFBF4)
        val BG_CARD = Color(0xFFFFF9E6)
        val ACCENT_PRIMARY = Color(0xFF6C35DE)
        val ACCENT_SECONDARY = Color(0xFFFF6B35)
        val TEXT_PRIMARY = Color(0xFF1A1240)
        val TEXT_SECONDARY = Color(0xFF6B5B95)
        val BORDER = Color(0xFFE5D9F2)
    }
}

// ONBOARDING FEATURE SLIDE COLORS
object OnboardingColors {
    // Slide 1 - Space Theme
    val SLIDE_1_ACCENT = Color(0xFF7C3AED)
    val SLIDE_1_BG = Color(0xFF12124A)
    
    // Slide 2 - Offline
    val SLIDE_2_ACCENT = Color(0xFF06B6D4)
    val SLIDE_2_BG = Color(0xFF0C2340)
    
    // Slide 3 - Celebration
    val SLIDE_3_ACCENT = Color(0xFFFF6B35)
    val SLIDE_3_BG = Color(0xFF2A1000)
    
    // Slide 4 - Themes
    val SLIDE_4_ACCENT = Color(0xFFFF69B4)
    val SLIDE_4_BG = Color(0xFF2A0A1A)
    
    // Consent Screen
    val CONSENT_BG = Color(0xFF12124A)
    val CONSENT_ACCENT = Color(0xFF7C3AED)
    
    // Name Entry Screen
    val NAME_SLIDE_ACCENT = Color(0xFFFF69B4)
    val NAME_SLIDE_BG = Color(0xFF1A0A14)
}

// STREAK & ANIMATION COLORS
object AnimationColors {
    val STREAK_ORANGE = Color(0xFFFF6B35)
    val STREAK_AMBER = Color(0xFFF59E0B)
    val CONFETTI_PURPLE = Color(0xFF7C3AED)
    val CONFETTI_ORANGE = Color(0xFFF97316)
    val CONFETTI_GREEN = Color(0xFF22C55E)
    val CONFETTI_YELLOW = Color(0xFFF59E0B)
    val CONFETTI_PINK = Color(0xFFEC4899)
    val CONFETTI_BLUE = Color(0xFF3B82F6)
    val CONFETTI_RED = Color(0xFFFF6B6B)
    val CONFETTI_CYAN = Color(0xFF4ECDC4)
}

// GRADIENT COLORS
object GradientColors {
    val DAILY_CHALLENGE_START = Color(0xFFFFD700).copy(alpha = 0.08f)
    val DAILY_CHALLENGE_END = Color(0xFFFFA500).copy(alpha = 0.05f)
    val STREAK_GRADIENT_START = Color(0xFFFF6B35)
    val STREAK_GRADIENT_END = Color(0xFFF59E0B)
}

// SUBJECT COLORS & ICONS
// Used in HomeScreen, SubjectScreen, PracticeModeScreen
object SubjectColors {
    data class SubjectMeta(val icon: String, val color: Color)
    
    val MATHEMATICS = SubjectMeta("🔢", Color(0xFF6C35DE))
    val ENGLISH_GRAMMAR = SubjectMeta("📝", Color(0xFF10B981))
    val GENERAL_KNOWLEDGE = SubjectMeta("🌍", Color(0xFF0EA5E9))
    val ENVIRONMENTAL_STUDIES = SubjectMeta("🌱", Color(0xFF059669))
    val HINDI_GRAMMAR = SubjectMeta("🇮🇳", Color(0xFFFF6B35))
    val COMPUTER = SubjectMeta("💻", Color(0xFF8B5CF6))
    val LOGICAL_REASONING = SubjectMeta("🧠", Color(0xFFF59E0B))
    
    // Map for easy lookup by subject name
    val byName = mapOf(
        "Mathematics" to MATHEMATICS,
        "English Grammar" to ENGLISH_GRAMMAR,
        "General Knowledge" to GENERAL_KNOWLEDGE,
        "Environmental Studies" to ENVIRONMENTAL_STUDIES,
        "Hindi Grammar" to HINDI_GRAMMAR,
        "Computer" to COMPUTER,
        "Logical Reasoning" to LOGICAL_REASONING,
    )
}
