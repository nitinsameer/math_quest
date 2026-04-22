package com.nishaantech.mathwiz.ui.result

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import kotlinx.coroutines.delay

private val AmberColor = Color(0xFFF59E0B)

@Composable
fun BonusXpCard(bonusXp: Int, modifier: Modifier = Modifier) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        delay(1200L)
        visible = true
    }

    AnimatedVisibility(
        visible = visible,
        modifier = modifier,
        enter = slideInVertically(tween(380)) { -it } + fadeIn(tween(380)),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(AmberColor.copy(alpha = 0.15f))
                .border(1.5.dp, AmberColor.copy(alpha = 0.30f), RoundedCornerShape(14.dp))
                .padding(horizontal = 16.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Text("\u26A1", fontSize = 20.sp)
                Text(
                    text = "Speed Bonus",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize   = 16.sp,
                        color      = AmberColor,
                    ),
                )
            }
            Text(
                text = "+$bonusXp XP",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize   = 16.sp,
                    color      = AmberColor,
                ),
            )
        }
    }
}


