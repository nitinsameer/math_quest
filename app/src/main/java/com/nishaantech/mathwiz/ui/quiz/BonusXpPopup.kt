package com.nishaantech.mathwiz.ui.quiz

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily

@Composable
fun BonusXpPopup(value: Int, modifier: Modifier = Modifier) {
    Text(
        text = "+$value XP ⚡",
        style = TextStyle(
            fontFamily = FredokaOneFontFamily,
            fontSize   = 18.sp,
            color      = Color(0xFFF59E0B),
            shadow     = Shadow(
                color      = Color(0xFFF59E0B).copy(alpha = 0.55f),
                offset     = Offset.Zero,
                blurRadius = 10f,
            ),
        ),
        modifier = modifier.padding(8.dp),
    )
}


