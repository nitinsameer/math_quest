package com.nishaantech.mathwiz.ui.theme

import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.graphics.Color

data class MathWizColors(
    val bg: Color,
    val cardSurface: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val border: Color,
    val borderSecondary: Color,
    val fieldBg: Color,
    val isDark: Boolean,
)

fun lightMathWizColors() = MathWizColors(
    bg              = Color(0xFFFFFBF4),
    cardSurface     = Color(0xFFFFFFFF),
    textPrimary     = Color(0xFF1A1240),
    textSecondary   = Color(0xFF64748B),
    textTertiary    = Color(0xFF94A3B8),
    border          = Color(0xFFEDE7FF),
    borderSecondary = Color(0xFFF0EAFB),
    fieldBg         = Color(0xFFF5F0FF),
    isDark          = false,
)

fun darkMathWizColors() = MathWizColors(
    bg              = Color(0xFF100E20),
    cardSurface     = Color(0xFF1E1A38),
    textPrimary     = Color(0xFFECE8FF),
    textSecondary   = Color(0xFF9090B0),
    textTertiary    = Color(0xFF606080),
    border          = Color(0xFF2D2858),
    borderSecondary = Color(0xFF231F4A),
    fieldBg         = Color(0xFF1A1640),
    isDark          = true,
)

val LocalMathWizColors = compositionLocalOf { lightMathWizColors() }
