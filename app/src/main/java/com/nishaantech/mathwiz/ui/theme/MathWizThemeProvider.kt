package com.nishaantech.mathwiz.ui.theme

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier

/**
 * CompositionLocal for accessing the current theme
 */
val LocalAppTheme = compositionLocalOf { AppThemes.CLASSIC }

/**
 * MathWizThemeProvider - Root theme provider that wraps the entire app
 * 
 * Provides:
 * - LocalAppTheme.current for accessing theme colors, radii, emojis
 * - Animated color transitions (300ms)
 * - Background effects (stars/leaves) based on theme
 * - Material3 typography integration
 */
@Composable
fun MathWizThemeProvider(
    theme: AppTheme,
    content: @Composable () -> Unit
) {
    val colors = theme.colors
    
    // Animate all colors for smooth 300ms transitions
    val animatedBgPrimary by animateColorAsState(
        targetValue = colors.bgPrimary,
        animationSpec = tween(300),
        label = "bgPrimary"
    )
    val animatedBgCard by animateColorAsState(
        targetValue = colors.bgCard,
        animationSpec = tween(300),
        label = "bgCard"
    )
    val animatedAccentPrimary by animateColorAsState(
        targetValue = colors.accentPrimary,
        animationSpec = tween(300),
        label = "accentPrimary"
    )
    val animatedTextPrimary by animateColorAsState(
        targetValue = colors.textPrimary,
        animationSpec = tween(300),
        label = "textPrimary"
    )
    
    // Create animated theme for smooth transitions
    val animatedTheme = theme.copy(
        colors = colors.copy(
            bgPrimary = animatedBgPrimary,
            bgCard = animatedBgCard,
            accentPrimary = animatedAccentPrimary,
            textPrimary = animatedTextPrimary,
        )
    )
    
    CompositionLocalProvider(LocalAppTheme provides animatedTheme) {
        MaterialTheme(
            typography = MathWizTypography,
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                // Render background effect based on theme
                AppBackground(specialFx = theme.specialFx)
                
                // App content
                content()
            }
        }
    }
}

/**
 * AppBackground - Renders special effects based on theme
 */
@Composable
private fun AppBackground(specialFx: SpecialFx) {
    when (specialFx) {
        SpecialFx.STARS -> StarFieldBackground()
        SpecialFx.LEAVES -> LeafFieldBackground()
        SpecialFx.NONE -> { /* No background effect */ }
    }
}


