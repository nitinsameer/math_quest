package com.nishaantech.mathwiz.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color

@Composable
fun appGradient(): Brush {
    val isDark = MaterialTheme.colorScheme.background == DarkBg
    return if (isDark) Brush.linearGradient(
        colors = listOf(Color(0xFF3D1A8C), Color(0xFF5B2DB5), Color(0xFFC45020)),
        start  = Offset(0f, 0f),
        end    = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    ) else Brush.linearGradient(
        colors = listOf(Color(0xFF6C35DE), Color(0xFF9B59F5), Color(0xFFFF6B35)),
        start  = Offset(0f, 0f),
        end    = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
    )
}

@Composable
fun chapterBackground(colorHex: Long): Color {
    val base = Color(colorHex)
    return if (MaterialTheme.colorScheme.background == DarkBg)
        base.copy(alpha = 0.20f)
    else
        base.copy(alpha = 0.10f)
}
