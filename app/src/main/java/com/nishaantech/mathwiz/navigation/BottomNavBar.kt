package com.nishaantech.mathwiz.navigation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily

private data class NavItem(
    val route: String,
    val emojiKey: String,
    val label: String,
)

private val NAV_ITEMS = listOf(
    NavItem(Screen.Home.route, "home", "HOME"),
    NavItem(Screen.DailyChallenge.route, "challenge", "DAILY"),
    NavItem(Screen.Progress.route, "progress", "PROGRESS"),
    NavItem(Screen.Profile.route, "profile", "PROFILE"),
)

@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(theme.colors.bgCard)
                .shadow(
                    elevation = 12.dp,
                    shape = RoundedCornerShape(28.dp),
                    ambientColor = theme.colors.accentPrimary.copy(alpha = 0.15f),
                    spotColor = theme.colors.accentPrimary.copy(alpha = 0.2f),
                )
                .padding(vertical = 12.dp, horizontal = 8.dp),
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(0.dp),
            ) {
                NAV_ITEMS.forEachIndexed { index, item ->
                    NavBarItem(
                        item = item,
                        isActive = currentRoute == item.route,
                        onClick = { onNavigate(item.route) },
                        playerEmoji = playerState.playerEmoji,
                        modifier = Modifier.weight(1f),
                        index = index,
                        theme = theme,
                    )
                }
            }
        }
    }
}

@Composable
private fun NavBarItem(
    item: NavItem,
    isActive: Boolean,
    onClick: () -> Unit,
    playerEmoji: String,
    modifier: Modifier = Modifier,
    index: Int = 0,
    theme: com.nishaantech.mathwiz.ui.theme.AppTheme,
) {
    // Get emoji from theme's navEmojis, but use player emoji for profile
    val emoji = when (item.emojiKey) {
        "home"      -> theme.navEmojis.home
        "challenge" -> theme.navEmojis.challenge
        "progress"  -> theme.navEmojis.progress
        "profile"   -> playerEmoji
        else        -> item.emojiKey
    }

    // Create theme-aware gradient colors based on index
    val iconBgStart: Color
    val iconBgEnd: Color
    when (index) {
        0 -> {
            iconBgStart = theme.colors.accentPrimary
            iconBgEnd = theme.colors.accentPrimary.copy(alpha = 0.7f)
        }
        1 -> {
            iconBgStart = theme.colors.accentPrimary.copy(alpha = 0.8f)
            iconBgEnd = theme.colors.accentPrimary.copy(alpha = 0.5f)
        }
        2 -> {
            iconBgStart = theme.colors.accentPrimary.copy(alpha = 0.6f)
            iconBgEnd = theme.colors.accentPrimary.copy(alpha = 0.3f)
        }
        else -> {
            iconBgStart = theme.colors.accentPrimary.copy(alpha = 0.7f)
            iconBgEnd = theme.colors.accentPrimary.copy(alpha = 0.4f)
        }
    }

    // Animations
    val scale by animateFloatAsState(
        targetValue = if (isActive) 1.1f else 1f,
        animationSpec = tween(durationMillis = 300),
        label = "navItemScale",
    )
    
    val alpha by animateFloatAsState(
        targetValue = if (isActive) 1f else 0.7f,
        animationSpec = tween(durationMillis = 300),
        label = "navItemAlpha",
    )

    Column(
        modifier = modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .graphicsLayer {
                this.alpha = alpha
            }
            .padding(horizontal = 4.dp, vertical = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
    ) {
        // Icon with gradient background
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(iconBgStart, iconBgEnd),
                        start = Offset(0f, 0f),
                        end = Offset(56f, 56f),
                    ),
                    shape = RoundedCornerShape(16.dp),
                )
                .shadow(
                    elevation = if (isActive) 8.dp else 4.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = iconBgStart.copy(alpha = 0.3f),
                    spotColor = iconBgStart.copy(alpha = 0.2f),
                )
                .graphicsLayer {
                    this.scaleX = scale
                    this.scaleY = scale
                },
            contentAlignment = Alignment.Center,
        ) {
            Text(
                text = emoji,
                fontSize = 28.sp,
            )
        }
        
        Spacer(Modifier.height(6.dp))
        
        // Label
        Text(
            text = item.label,
            fontSize = 11.sp,
            fontWeight = FontWeight.Bold,
            fontFamily = NunitoFontFamily,
            color = theme.colors.textPrimary,
        )
    }
}
