package com.nishaantech.mathwiz.ui.chapterdetail

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Purple

@Composable
fun TimedModeToggleCard(
    isEnabled: Boolean,
    onToggle: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .shadow(2.dp, RoundedCornerShape(16.dp), spotColor = Purple.copy(alpha = 0.06f))
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.weight(1f),
            ) {
                Text("\u23F1\uFE0F", fontSize = 22.sp)
                Column {
                    Text(
                        text = "Timed Mode",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize   = 15.sp,
                            color      = MaterialTheme.colorScheme.onBackground,
                        ),
                    )
                    Text(
                        text = "30s per question \u00B7 Bonus XP for speed",
                        style = TextStyle(
                            fontFamily  = NunitoFontFamily,
                            fontSize    = 11.sp,
                            fontWeight  = FontWeight.Bold,
                            color       = MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                    )
                }
            }

            TimedModeSwitch(isEnabled = isEnabled, onToggle = onToggle)
        }
    }
}

@Composable
private fun TimedModeSwitch(isEnabled: Boolean, onToggle: () -> Unit) {
    val thumbOffset by animateFloatAsState(
        targetValue    = if (isEnabled) 25f else 3f,
        animationSpec  = spring(stiffness = 500f),
        label          = "switchThumb",
    )

    Box(
        modifier = Modifier
            .width(50.dp)
            .height(28.dp)
            .clip(RoundedCornerShape(14.dp))
            .background(if (isEnabled) Purple else MaterialTheme.colorScheme.surfaceVariant)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication        = null,
                onClick           = onToggle,
            ),
    ) {
        Box(
            modifier = Modifier
                .offset(x = thumbOffset.dp, y = 3.dp)
                .size(22.dp)
                .clip(CircleShape)
                .background(Color.White),
        )
    }
}
