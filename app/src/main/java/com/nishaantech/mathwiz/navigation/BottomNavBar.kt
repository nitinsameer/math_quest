package com.nishaantech.mathwiz.navigation

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Purple
import com.nishaantech.mathwiz.ui.theme.TextSecondary

private data class NavItem(val route: String, val icon: String, val label: String)

private val NAV_ITEMS = listOf(
    NavItem(Screen.Home.route,     "🏠", "HOME"),
    NavItem(Screen.Progress.route, "📊", "PROGRESS"),
    NavItem(Screen.Profile.route,  "👤", "PROFILE"),
)

@Composable
fun BottomNavBar(
    currentRoute: String?,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    val density = LocalDensity.current
    val borderColor = Color(0xFFF0EAFB)
    val shadowColor = Purple.copy(alpha = 0.13f)

    Column(
        modifier = modifier
            .fillMaxWidth()
            // upward shadow: draw a gradient above the bar
            .drawBehind {
                val shadowHeight = with(density) { 24.dp.toPx() }
                for (i in 0..12) {
                    val fraction = i / 12f
                    drawLine(
                        color = shadowColor.copy(alpha = shadowColor.alpha * (1f - fraction)),
                        start = Offset(0f, -shadowHeight * fraction),
                        end = Offset(size.width, -shadowHeight * fraction),
                        strokeWidth = with(density) { 2.dp.toPx() },
                    )
                }
                // top border (drawn inside, on top of shadow)
                drawLine(
                    color = borderColor,
                    start = Offset(0f, 0f),
                    end = Offset(size.width, 0f),
                    strokeWidth = with(density) { 2.dp.toPx() },
                )
            }
            .background(Color.White),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
                .windowInsetsPadding(WindowInsets.navigationBars),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            NAV_ITEMS.forEach { item ->
                NavBarItem(
                    item = item,
                    isActive = currentRoute == item.route,
                    onClick = { onNavigate(item.route) },
                )
            }
        }
    }
}

@Composable
private fun NavBarItem(
    item: NavItem,
    isActive: Boolean,
    onClick: () -> Unit,
) {
    val density = LocalDensity.current

    val alpha by animateFloatAsState(
        targetValue = if (isActive) 1f else 0.4f,
        animationSpec = tween(durationMillis = 200),
        label = "navItemAlpha",
    )
    val translateY by animateFloatAsState(
        targetValue = if (isActive) with(density) { (-2).dp.toPx() } else 0f,
        animationSpec = tween(durationMillis = 200),
        label = "navItemTranslateY",
    )

    Column(
        modifier = Modifier
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .graphicsLayer {
                this.alpha = alpha
                this.translationY = translateY
            }
            .padding(horizontal = 20.dp, vertical = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(2.dp),
    ) {
        Text(
            text = item.icon,
            fontSize = 24.sp,
        )
        Text(
            text = item.label,
            fontSize = 9.sp,
            fontWeight = FontWeight.ExtraBold,
            fontFamily = NunitoFontFamily,
            letterSpacing = 0.5.sp,
            color = if (isActive) Purple else TextSecondary,
        )
    }
}
