package com.nishaantech.mathwiz.ui.badges

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.BG
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Purple
import com.nishaantech.mathwiz.ui.theme.TextPrimary
import com.nishaantech.mathwiz.ui.theme.TextSecondary

@Composable
fun BadgesScreen(onBack: () -> Unit) {
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()
    val unlockedIds = playerState.unlockedBadges.toSet()

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(BG)
            .statusBarsPadding(),
    ) {
        // Top bar
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .shadow(2.dp, RoundedCornerShape(12.dp), spotColor = Purple.copy(alpha = 0.1f))
                    .clip(RoundedCornerShape(12.dp))
                    .background(Color.White)
                    .border(2.dp, Color(0xFFE8E0F5), RoundedCornerShape(12.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onBack,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text("\u2039", style = TextStyle(fontSize = 22.sp, color = TextPrimary, fontWeight = FontWeight.Bold))
            }

            Spacer(Modifier.width(12.dp))

            Column {
                Text(
                    text = "\uD83C\uDFC5 My Badges",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 22.sp, color = TextPrimary),
                )
                Text(
                    text = "${unlockedIds.size} / ${BadgeDefinitions.ALL.size} unlocked",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = TextSecondary,
                    ),
                )
            }
        }

        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            items(BadgeDefinitions.ALL, key = { it.id }) { badge ->
                BadgeCard(badge = badge, unlocked = badge.id in unlockedIds)
            }
            item { Spacer(Modifier.height(24.dp)) }
            item { Spacer(Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun BadgeCard(badge: Badge, unlocked: Boolean) {
    val cardBg     = if (unlocked) Color(badge.bgHex)    else Color.White
    val borderColor = if (unlocked) Color(badge.colorHex) else Color(0xFFEDE7FF)
    val textColor  = if (unlocked) Color(badge.colorHex) else TextSecondary

    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .background(cardBg)
            .border(2.dp, borderColor, RoundedCornerShape(18.dp))
            .then(if (unlocked) Modifier.shadow(4.dp, RoundedCornerShape(18.dp), spotColor = Color(badge.colorHex).copy(0.12f)) else Modifier)
            .graphicsLayer { if (!unlocked) { alpha = 0.42f } }
            .padding(16.dp),
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.fillMaxWidth(),
        ) {
            Text(
                text = badge.icon,
                fontSize = 36.sp,
                modifier = Modifier.graphicsLayer { if (!unlocked) colorFilter = androidx.compose.ui.graphics.ColorFilter.colorMatrix(
                    androidx.compose.ui.graphics.ColorMatrix().apply { setToSaturation(0f) }
                ) },
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text = badge.name,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 13.sp,
                    color = if (unlocked) TextPrimary else TextSecondary,
                    textAlign = TextAlign.Center,
                ),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = if (unlocked) badge.desc else "???",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextSecondary,
                    textAlign = TextAlign.Center,
                    lineHeight = 14.sp,
                ),
            )
            if (unlocked) {
                Spacer(Modifier.height(6.dp))
                Text(
                    text = "UNLOCKED",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 9.sp,
                        fontWeight = FontWeight.Black,
                        color = textColor,
                        letterSpacing = 0.8.sp,
                    ),
                )
            }
        }
    }
}
