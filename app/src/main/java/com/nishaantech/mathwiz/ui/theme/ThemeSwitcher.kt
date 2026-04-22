package com.nishaantech.mathwiz.ui.theme

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * ThemeSwitcher - 2x2 grid of theme tiles for Profile screen
 * 
 * Each tile shows:
 * - Theme emoji
 * - Theme name
 * - Three color swatches
 * 
 * Active tile has highlighted border with theme's accent color
 * Tapping instantly switches theme with 300ms animated transition
 */
@Composable
fun ThemeSwitcher(
    currentTheme: AppTheme,
    onThemeSelected: (ThemeKey) -> Unit,
    modifier: Modifier = Modifier
) {
    val theme = LocalAppTheme.current
    
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(theme.radii.card))
            .background(theme.colors.bgCard)
            .border(
                width = 2.dp,
                color = theme.colors.border,
                shape = RoundedCornerShape(theme.radii.card)
            )
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "Choose your theme",
            fontSize = 18.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = FredokaOneFontFamily,
            color = theme.colors.textPrimary
        )
        
        // Row 1 — Classic + Space
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ThemeTile(
                theme = AppThemes.CLASSIC,
                isActive = currentTheme.key == ThemeKey.CLASSIC,
                onClick = { onThemeSelected(ThemeKey.CLASSIC) },
                modifier = Modifier.weight(1f)
            )
            ThemeTile(
                theme = AppThemes.SPACE,
                isActive = currentTheme.key == ThemeKey.SPACE,
                onClick = { onThemeSelected(ThemeKey.SPACE) },
                modifier = Modifier.weight(1f)
            )
        }
        // Row 2 — Cartoonish + Jungle + Candy
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ThemeTile(
                theme = AppThemes.CARTOONISH,
                isActive = currentTheme.key == ThemeKey.CARTOONISH,
                onClick = { onThemeSelected(ThemeKey.CARTOONISH) },
                modifier = Modifier.weight(1f)
            )
            ThemeTile(
                theme = AppThemes.JUNGLE,
                isActive = currentTheme.key == ThemeKey.JUNGLE,
                onClick = { onThemeSelected(ThemeKey.JUNGLE) },
                modifier = Modifier.weight(1f)
            )
            ThemeTile(
                theme = AppThemes.CANDY,
                isActive = currentTheme.key == ThemeKey.CANDY,
                onClick = { onThemeSelected(ThemeKey.CANDY) },
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun ThemeTile(
    theme: AppTheme,
    isActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val currentTheme = LocalAppTheme.current
    val borderColor = if (isActive) theme.colors.accentPrimary else currentTheme.colors.border
    val borderWidth = if (isActive) 3.dp else 1.dp

    // Active tile: pulsing border glow
    val pulseTransition = rememberInfiniteTransition(label = "tilePulse")
    val pulseAlpha by pulseTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulseAlpha",
    )
    val activeBorderColor = if (isActive) theme.colors.accentPrimary.copy(alpha = pulseAlpha) else currentTheme.colors.border

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(currentTheme.colors.bgSecondary)
            .border(
                width = borderWidth,
                color = activeBorderColor,
                shape = RoundedCornerShape(12.dp)
            )
            .clickable(onClick = onClick)
            .padding(12.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        // Color preview block instead of emoji (avoids font rendering issues)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(36.dp)
                .clip(RoundedCornerShape(8.dp))
                .background(
                    Brush.horizontalGradient(
                        listOf(
                            Color(android.graphics.Color.parseColor(theme.swatches.first)),
                            Color(android.graphics.Color.parseColor(theme.swatches.second)),
                        )
                    )
                )
                .then(
                    if (isActive) Modifier.border(2.dp, theme.colors.accentPrimary, RoundedCornerShape(8.dp))
                    else Modifier
                ),
            contentAlignment = Alignment.Center,
        ) {
            if (isActive) {
                Text(
                    text = "✓",
                    fontSize = 16.sp,
                    color = Color.White,
                    fontFamily = FredokaOneFontFamily,
                )
            }
        }

        // Theme name
        Text(
            text = theme.label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = NunitoFontFamily,
            color = currentTheme.colors.textPrimary,
            maxLines = 1,
        )

        // Color swatches
        Row(
            horizontalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            ColorSwatch(color = Color(android.graphics.Color.parseColor(theme.swatches.first)))
            ColorSwatch(color = Color(android.graphics.Color.parseColor(theme.swatches.second)))
            ColorSwatch(color = Color(android.graphics.Color.parseColor(theme.swatches.third)))
        }
    }
}

@Composable
private fun ColorSwatch(color: Color) {
    Box(
        modifier = Modifier
            .size(20.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(color)
            .border(
                width = 1.dp,
                color = Color.Black.copy(alpha = 0.1f),
                shape = RoundedCornerShape(4.dp)
            )
    )
}


