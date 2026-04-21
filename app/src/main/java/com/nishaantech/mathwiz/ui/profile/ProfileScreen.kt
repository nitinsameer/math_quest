package com.nishaantech.mathwiz.ui.profile

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import com.nishaantech.mathwiz.ui.theme.appGradient
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Orange
import com.nishaantech.mathwiz.ui.theme.Purple

@Composable
fun ProfileScreen(onBadgesClick: () -> Unit) {
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()
    val isDark by playerVm.isDarkMode.collectAsState()
    var showResetDialog by remember { mutableStateOf(false) }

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
                Text("Reset Progress?", fontFamily = FredokaOneFontFamily, fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onBackground)
            },
            text = {
                Text(
                    "This will erase all your quiz scores, XP, and badges. This cannot be undone.",
                    fontFamily = NunitoFontFamily, fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            },
            confirmButton = {
                TextButton(onClick = { playerVm.resetProgress(); showResetDialog = false }) {
                    Text("Reset", color = Color(0xFFEF4444), fontFamily = NunitoFontFamily, fontWeight = FontWeight.ExtraBold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel", color = Purple, fontFamily = NunitoFontFamily, fontWeight = FontWeight.Bold)
                }
            },
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
    ) {
        ProfileHero(playerState)
        Spacer(Modifier.height(20.dp))
        ProfileStats(playerState)
        Spacer(Modifier.height(16.dp))
        ProfileOptions(
            badgeCount    = playerState.unlockedBadges.size,
            isDarkMode    = isDark,
            onBadgesClick = onBadgesClick,
            onResetClick  = { showResetDialog = true },
            onDarkToggle  = { playerVm.setDarkMode(!isDark) },
        )
        Spacer(Modifier.height(32.dp))
    }
}

// ── Hero ──────────────────────────────────────────────────────────────────────

@Composable
private fun ProfileHero(playerState: PlayerState) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(appGradient()),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            modifier = Modifier.padding(vertical = 30.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(84.dp)
                    .clip(CircleShape)
                    .background(Color.White.copy(alpha = 0.2f))
                    .border(3.dp, Color.White.copy(alpha = 0.45f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = playerState.playerName.firstOrNull()?.uppercaseChar()?.toString() ?: "?",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 36.sp, color = Color.White),
                )
            }
            Spacer(Modifier.height(12.dp))
            Text(
                text = playerState.playerName.ifBlank { "Wizard" },
                style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 26.sp, color = Color.White),
            )
            Text(
                text = "Grade 2 \u00B7 Math Wizard \u2728",
                style = TextStyle(
                    fontFamily = NunitoFontFamily, fontSize = 13.sp,
                    fontWeight = FontWeight.ExtraBold, color = Color.White.copy(alpha = 0.75f),
                ),
            )
        }
    }
}

// ── Stats Grid ────────────────────────────────────────────────────────────────

@Composable
private fun ProfileStats(playerState: PlayerState) {
    val stats = listOf(
        Triple("⭐", "${playerState.totalXp}", "Total XP")         to Purple,
        Triple("✅", "${playerState.totalCorrect}", "Correct Answers") to Color(0xFF16A34A),
        Triple("⚡", "${playerState.totalSets}", "Sets Finished")   to Orange,
        Triple("🔥", "${playerState.longestStreak} days", "Best Streak") to Color(0xFFFF6B35),
    )

    Column(modifier = Modifier.padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
        stats.chunked(2).forEach { row ->
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                row.forEach { (triple, color) ->
                    val (icon, value, label) = triple
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .shadow(2.dp, RoundedCornerShape(18.dp), spotColor = color.copy(0.1f))
                            .clip(RoundedCornerShape(18.dp))
                            .background(MaterialTheme.colorScheme.surface)
                            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(18.dp))
                            .padding(18.dp),
                    ) {
                        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(text = icon, fontSize = 22.sp)
                            Text(
                                text = value,
                                style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 26.sp, color = color),
                            )
                            Text(
                                text = label,
                                style = TextStyle(
                                    fontFamily = NunitoFontFamily, fontSize = 11.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                ),
                            )
                        }
                    }
                }
                if (row.size == 1) Spacer(Modifier.weight(1f))
            }
        }
    }
}

// ── Options ───────────────────────────────────────────────────────────────────

@Composable
private fun ProfileOptions(
    badgeCount: Int,
    isDarkMode: Boolean,
    onBadgesClick: () -> Unit,
    onResetClick: () -> Unit,
    onDarkToggle: () -> Unit,
) {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        OptionRow(
            icon = "\uD83C\uDFC5",
            label = "My Badges",
            trailingContent = {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Purple)
                        .padding(horizontal = 10.dp, vertical = 3.dp),
                ) {
                    Text(
                        text = "$badgeCount",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily, fontSize = 12.sp, color = Color.White,
                        ),
                    )
                }
            },
            onClick = onBadgesClick,
        )
        DarkModeToggleCard(isDark = isDarkMode, onToggle = onDarkToggle)
        OptionRow(
            icon = "\uD83D\uDDD1\uFE0F",
            label = "Reset All Progress",
            trailingContent = null,
            onClick = onResetClick,
        )
    }
}

@Composable
private fun DarkModeToggleCard(isDark: Boolean, onToggle: () -> Unit) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onToggle,
            )
            .padding(horizontal = 18.dp, vertical = 14.dp),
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
                Crossfade(targetState = isDark, label = "darkIcon") { dark ->
                    Text(text = if (dark) "\u2600\uFE0F" else "\uD83C\uDF19", fontSize = 22.sp)
                }
                Column {
                    Text(
                        text = "Dark Mode",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize   = 15.sp,
                            color      = MaterialTheme.colorScheme.onBackground,
                        ),
                    )
                    Text(
                        text = "Easy on the eyes at night",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize   = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color      = MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                    )
                }
            }
            DarkModeSwitch(isEnabled = isDark, onToggle = onToggle)
        }
    }
}

@Composable
private fun DarkModeSwitch(isEnabled: Boolean, onToggle: () -> Unit) {
    val thumbOffset by animateFloatAsState(
        targetValue   = if (isEnabled) 25f else 3f,
        animationSpec = spring(stiffness = 500f),
        label         = "darkSwitchThumb",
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

@Composable
private fun OptionRow(
    icon: String,
    label: String,
    trailingContent: (@Composable () -> Unit)?,
    onClick: () -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(16.dp))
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
                fontFamily = NunitoFontFamily, fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
            ),
        )
        trailingContent?.invoke()
        Text(
            text = "\u203A",
            style = TextStyle(fontSize = 20.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = FredokaOneFontFamily),
        )
    }
}
