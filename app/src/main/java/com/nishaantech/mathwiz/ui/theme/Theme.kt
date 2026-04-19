package com.nishaantech.mathwiz.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val ColorScheme = lightColorScheme(
    primary            = Purple,
    onPrimary          = Color.White,
    primaryContainer   = PurpleLight,
    onPrimaryContainer = TextPrimary,
    secondary          = Orange,
    onSecondary        = Color.White,
    tertiary           = Blue,
    onTertiary         = Color.White,
    background         = BG,
    onBackground       = TextPrimary,
    surface            = CardSurface,
    onSurface          = TextPrimary,
    surfaceVariant     = PurpleLight,
    onSurfaceVariant   = TextSecondary,
    error              = Red,
    onError            = Color.White,
    outline            = TextTertiary,
)

@Composable
fun MathWizTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ColorScheme,
        typography  = MathWizTypography,
        content     = content,
    )
}
