package com.nishaantech.mathwiz.ui.profile

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.*

@Composable
fun ProfileScreen(
    onBadgesClick: () -> Unit,
    themeViewModel: ThemeViewModel,
) {
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()
    val currentTheme by themeViewModel.activeTheme.collectAsState()
    var showResetDialog by remember { mutableStateOf(false) }
    val theme = LocalAppTheme.current

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    "Reset Progress?",
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 20.sp,
                    color = theme.colors.textPrimary
                )
            },
            text = {
                Text(
                    "This will erase all your quiz scores, XP, and badges. This cannot be undone.",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    color = theme.colors.textSecond,
                )
            },
            confirmButton = {
                TextButton(onClick = { playerVm.resetProgress(); showResetDialog = false }) {
                    Text(
                        "Reset",
                        color = Color(0xFFEF4444),
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(
                        "Cancel",
                        color = theme.colors.accentPrimary,
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            },
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        ProfileHero(playerState)
        Spacer(Modifier.height(20.dp))
        ProfileStats(playerState)
        Spacer(Modifier.height(16.dp))
        
        // Theme Switcher Section
        Column(modifier = Modifier.padding(horizontal = 16.dp)) {
            ThemeSwitcher(
                currentTheme = currentTheme,
                onThemeSelected = { themeKey ->
                    themeViewModel.setTheme(themeKey)
                },
            )
        }
        
        Spacer(Modifier.height(16.dp))
        ProfileOptions(
            badgeCount    = playerState.unlockedBadges.size,
            onBadgesClick = onBadgesClick,
            onResetClick  = { showResetDialog = true },
        )
        Spacer(Modifier.height(32.dp))
    }
}

// -- Hero ----------------------------------------------------------------------

@Composable
private fun ProfileHero(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    // Avatar spring bounce
    val avatarScale = remember { Animatable(0.5f) }
    val nameAlpha   = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        avatarScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
        delay(150)
        nameAlpha.animateTo(1f, tween(300))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(theme.colors.bgHero),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 30.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .graphicsLayer { scaleX = avatarScale.value; scaleY = avatarScale.value }
                    .clip(CircleShape)
                    .border(4.dp, theme.colors.accentPrimary, CircleShape)
                    .background(theme.colors.bgCard),
                contentAlignment = Alignment.Center,
            ) {
                Text(text = theme.navEmojis.profile, fontSize = 48.sp)
            }
            Spacer(Modifier.height(16.dp))
            Text(
                text = playerState.playerName.ifBlank { "Wizard" },
                modifier = Modifier.graphicsLayer { alpha = nameAlpha.value },
                style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 28.sp, color = Color.White),
            )
            Text(
                text = "Grade 2 \u00B7 Bright Minds \uD83E\uDDD9",
                modifier = Modifier.graphicsLayer { alpha = nameAlpha.value },
                style = TextStyle(
                    fontFamily = NunitoFontFamily, fontSize = 14.sp,
                    fontWeight = FontWeight.ExtraBold, color = theme.colors.textSecond,
                ),
            )
        }
    }
}

// -- Stats Grid ----------------------------------------------------------------

@Composable
private fun ProfileStats(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    val stats = listOf(
        Triple("⭐", playerState.totalXp, "Total XP") to theme.colors.streakActive,
        Triple("✅", playerState.totalCorrect, "Correct answers") to theme.colors.accentPrimary,
        Triple("📚", playerState.totalSets, "Sets finished") to theme.colors.accentSecond,
        Triple("🔥", playerState.longestStreak, "Best streak") to theme.colors.streakActive,
    )

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        stats.chunked(2).forEachIndexed { rowIdx, row ->
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                row.forEachIndexed { colIdx, (triple, color) ->
                    val (icon, rawValue, label) = triple
                    val globalIdx = rowIdx * 2 + colIdx

                    // Card flip entrance
                    val flipAngle = remember { Animatable(90f) }
                    val cardAlpha = remember { Animatable(0f) }
                    LaunchedEffect(Unit) {
                        delay((globalIdx * 120).toLong())
                        cardAlpha.animateTo(1f, tween(200))
                        flipAngle.animateTo(0f, tween(350, easing = FastOutSlowInEasing))
                    }

                    // Number count-up
                    val animatedValue by animateIntAsState(
                        targetValue = rawValue,
                        animationSpec = tween(700, delayMillis = globalIdx * 120, easing = FastOutSlowInEasing),
                        label = "statCount_$label",
                    )

                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .graphicsLayer {
                                alpha = cardAlpha.value
                                rotationY = flipAngle.value
                                cameraDistance = 8f * density
                            }
                            .clip(RoundedCornerShape(theme.radii.card))
                            .background(theme.colors.bgCard)
                            .border(2.dp, theme.colors.border, RoundedCornerShape(theme.radii.card))
                            .padding(20.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = "$animatedValue",
                                style = TextStyle(
                                    fontFamily = FredokaOneFontFamily,
                                    fontSize = 32.sp,
                                    color = theme.colors.statVal,
                                ),
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(4.dp),
                            ) {
                                Text(text = icon, fontSize = 14.sp)
                                Text(
                                    text = label,
                                    style = TextStyle(
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 12.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = theme.colors.textSecond,
                                    ),
                                )
                            }
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

// -- Options -------------------------------------------------------------------

@Composable
private fun ProfileOptions(
    badgeCount: Int,
    onBadgesClick: () -> Unit,
    onResetClick: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        OptionRow(
            icon = "🏅",
            label = "My Badges",
            trailingContent = {
                val theme = LocalAppTheme.current
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(theme.radii.pill))
                        .background(theme.colors.accentPrimary)
                        .padding(horizontal = 10.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = "$badgeCount",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 12.sp,
                            color = theme.colors.btnText,
                        ),
                    )
                }
            },
            onClick = onBadgesClick,
            index = 0,
        )
        OptionRow(
            icon = "🗑️",
            label = "Reset All Progress",
            trailingContent = null,
            onClick = onResetClick,
            index = 1,
        )
    }
}

@Composable
private fun OptionRow(
    icon: String,
    label: String,
    trailingContent: (@Composable () -> Unit)?,
    onClick: () -> Unit,
    index: Int = 0,
) {
    val theme = LocalAppTheme.current

    // Staggered slide from right
    val rowAlpha  = remember { Animatable(0f) }
    val rowOffset = remember { Animatable(40f) }
    LaunchedEffect(Unit) {
        delay((index * 80).toLong())
        rowAlpha.animateTo(1f, tween(280))
        rowOffset.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = rowAlpha.value; translationX = rowOffset.value }
            .clip(RoundedCornerShape(theme.radii.card))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(theme.radii.card))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick,
            )
            .padding(horizontal = 18.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(text = icon, fontSize = 19.sp)
        Text(
            text = label,
            modifier = Modifier.weight(1f),
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = theme.colors.textPrimary,
            ),
        )
        trailingContent?.invoke()
        Text(
            text = "\u203A",
            style = TextStyle(
                fontSize = 20.sp,
                color = theme.colors.textSecond,
                fontFamily = FredokaOneFontFamily
            ),
        )
    }
}


