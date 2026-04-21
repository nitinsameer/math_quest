package com.nishaantech.mathwiz.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    background       = BG,
    surface          = CardSurface,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    primary          = Purple,
    onPrimary        = Color.White,
    secondary        = Orange,
    onSecondary      = Color.White,
    tertiary         = Green,
    onTertiary       = Color.White,
    outline          = Color(0xFFEDE7FF),
    surfaceVariant   = Color(0xFFF0EAFB),
    onSurfaceVariant = TextSecondary,
    error            = Red,
    onError          = Color.White,
)

private val DarkColorScheme = darkColorScheme(
    background       = DarkBg,
    surface          = DarkCard,
    onBackground     = DarkText,
    onSurface        = DarkText,
    primary          = Purple,
    onPrimary        = Color.White,
    secondary        = Orange,
    onSecondary      = Color.White,
    tertiary         = Green,
    onTertiary       = Color.White,
    outline          = DarkCardBorder,
    surfaceVariant   = Color(0xFF241850),
    onSurfaceVariant = DarkTextMuted,
    error            = Red,
    onError          = Color.White,
)

@Composable
fun MathWizTheme(darkTheme: Boolean, content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme,
        typography  = MathWizTypography,
        content     = content,
    )
}
