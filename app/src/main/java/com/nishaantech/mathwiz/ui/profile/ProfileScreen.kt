package com.nishaantech.mathwiz.ui.profile

import android.app.Activity
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.BadgeDefinitions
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
                    style = KidsTextStyles.buttonPrimary.copy(color = theme.colors.textPrimary),
                )
            },
            text = {
                Text(
                    "This will erase all your quiz scores, XP, and badges. This cannot be undone.",
                    style = KidsTextStyles.bodySecondary.copy(color = theme.colors.textSecond),
                )
            },
            confirmButton = {
                TextButton(onClick = { playerVm.resetProgress(); showResetDialog = false }) {
                    Text(
                        "Reset",
                        style = KidsTextStyles.bodyPrimary.copy(color = Color(0xFFEF4444)),
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(
                        "Cancel",
                        style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary),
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

        // ── 1×4 Scoreboard ────────────────────────────────────────────────────
        ScoreboardRow(playerState)

        Spacer(Modifier.height(16.dp))

        // ── Theme chips ───────────────────────────────────────────────────────
        ThemeChips(
            currentTheme     = currentTheme,
            onThemeSelected  = { themeViewModel.setTheme(it) },
        )

        Spacer(Modifier.height(16.dp))

        // ── Options ───────────────────────────────────────────────────────────
        ProfileOptions(
            badgeCount    = playerState.unlockedBadges.size,
            onBadgesClick = onBadgesClick,
            onResetClick  = { showResetDialog = true },
        )

        Spacer(Modifier.height(32.dp))
    }
}

// ── Hero ──────────────────────────────────────────────────────────────────────

@Composable
private fun ProfileHero(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    // ── Avatar entrance ───────────────────────────────────────────────────────
    val avatarScale = remember { Animatable(0.5f) }
    val contentAlpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        contentAlpha.animateTo(1f, tween(400, easing = FastOutSlowInEasing))
        avatarScale.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        )
    }

    // ── Animated gradient (same as HomeHeader) ────────────────────────────────
    val gradientTransition = rememberInfiniteTransition(label = "profileGradient")
    val gradientOffset by gradientTransition.animateFloat(
        initialValue  = 0f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(tween(4000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label         = "profileGradientShift",
    )

    // ── Shimmer ring ──────────────────────────────────────────────────────────
    val shimmerAlpha by gradientTransition.animateFloat(
        initialValue  = 0.4f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
        label         = "profileShimmerAlpha",
    )

    // ── Sparkles (same as HomeHeader) ─────────────────────────────────────────
    val sparkleData = remember {
        List(10) { i ->
            Triple(
                (i * 0.1f + 0.05f) % 1f,
                (i * 0.19f + 0.05f) % 0.9f,
                i * 0.31f,
            )
        }
    }
    val sparkleTime by gradientTransition.animateFloat(
        initialValue  = 0f,
        targetValue   = (2 * Math.PI).toFloat(),
        animationSpec = infiniteRepeatable(tween(2800, easing = LinearEasing)),
        label         = "profileSparkleTime",
    )

    val accent1  = theme.colors.accentPrimary
    val accent2  = theme.colors.accentSecond
    val heroBase = theme.colors.bgHero

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                Brush.linearGradient(
                    colors = listOf(
                        lerp(accent1, heroBase, gradientOffset * 0.35f),
                        lerp(accent2, accent1, 0.3f + gradientOffset * 0.4f),
                        lerp(heroBase, accent2, gradientOffset * 0.5f),
                    ),
                    start = Offset(0f, 0f),
                    end   = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
                )
            )
            .graphicsLayer { alpha = contentAlpha.value }
            // Same padding as HomeHeader
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 20.dp),
    ) {
        // Sparkle canvas
        Canvas(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer { alpha = 0.45f },
        ) {
            sparkleData.forEach { (rx, ry, phase) ->
                val a = ((kotlin.math.sin((sparkleTime + phase).toDouble()) * 0.5 + 0.5)).toFloat()
                val s = 0.5f + a * 0.5f
                val cx = rx * size.width
                val cy = ry * size.height
                drawCircle(color = Color.White.copy(alpha = a * 0.65f), radius = 2.2f * s, center = Offset(cx, cy))
                drawLine(color = Color.White.copy(alpha = a * 0.4f), start = Offset(cx - 5f * s, cy), end = Offset(cx + 5f * s, cy), strokeWidth = 1f)
                drawLine(color = Color.White.copy(alpha = a * 0.4f), start = Offset(cx, cy - 5f * s), end = Offset(cx, cy + 5f * s), strokeWidth = 1f)
            }
        }

        // Content row: text left, avatar right — mirrors HomeHeader layout
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            // Left: name + subtitle + chips
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text  = "My Profile",
                    style = KidsTextStyles.microLabel.copy(
                        color = Color.White.copy(alpha = 0.85f),
                    ),
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    text  = playerState.playerName.ifBlank { "Wizard" },
                    style = KidsTextStyles.screenTitle.copy(
                        color = Color.White,
                    ),
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text  = "Grade 2 \u00B7 Bright Minds \uD83E\uDDD9",
                    style = KidsTextStyles.microLabel.copy(
                        color = Color.White.copy(alpha = 0.75f),
                    ),
                )
                Spacer(Modifier.height(10.dp))
                // XP · Level chips — same style as HomeHeader StatChip
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProfileStatChip(icon = "⭐", label = "${playerState.totalXp} XP")
                    ProfileStatChip(icon = "🚀", label = "Lv ${playerState.level}")
                }
            }

            // Right: avatar with shimmer ring
            Box(
                contentAlignment = Alignment.Center,
                modifier = Modifier.size(80.dp),
            ) {
                Canvas(modifier = Modifier.matchParentSize()) {
                    val r = size.minDimension / 2f
                    drawCircle(
                        brush = Brush.sweepGradient(
                            colors = listOf(
                                Color.White.copy(alpha = shimmerAlpha),
                                Color.White.copy(alpha = 0.05f),
                                Color.White.copy(alpha = shimmerAlpha * 0.6f),
                                Color.White.copy(alpha = 0.05f),
                                Color.White.copy(alpha = shimmerAlpha),
                            ),
                        ),
                        radius = r,
                        style  = Stroke(width = 3f),
                    )
                }
                Box(
                    modifier = Modifier
                        .size(70.dp)
                        .graphicsLayer { scaleX = avatarScale.value; scaleY = avatarScale.value }
                        .clip(CircleShape)
                        .border(2.5.dp, Color.White.copy(alpha = 0.55f), CircleShape)
                        .background(theme.colors.bgCard),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = theme.navEmojis.profile, fontSize = 36.sp)
                }
            }
        }
    }
}

@Composable
private fun ProfileStatChip(icon: String, label: String) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(Color.White.copy(alpha = 0.20f))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        Text(text = icon, fontSize = 13.sp)
        Text(
            text  = label,
            style = KidsTextStyles.microLabel.copy(
                color = Color.White,
            ),
        )
    }
}

// ── 1×4 Scoreboard row ────────────────────────────────────────────────────────

@Composable
private fun ScoreboardRow(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    val tiles = listOf(
        ScoreTileData(
            icon       = "📚",
            rawValue   = playerState.totalSets,
            label      = "sets done",
            valueColor = theme.statTileColors?.setsDone ?: theme.colors.streakActive,
            bgColor    = theme.statTileColors?.setsDoneBg ?: theme.colors.bgSecondary,
        ),
        ScoreTileData(
            icon       = "✅",
            rawValue   = playerState.totalCorrect,
            label      = "correct",
            valueColor = theme.statTileColors?.correct ?: Color(0xFF22C55E),
            bgColor    = theme.statTileColors?.correctBg ?: theme.colors.bgSecondary,
        ),
        ScoreTileData(
            icon       = "❓",
            rawValue   = playerState.totalQuestions,
            label      = "questions",
            valueColor = theme.statTileColors?.questions ?: theme.colors.accentPrimary,
            bgColor    = theme.statTileColors?.questionsBg ?: theme.colors.bgSecondary,
        ),
        ScoreTileData(
            icon       = "🎯",
            rawValue   = playerState.overallPct,
            label      = "overall %",
            valueColor = theme.statTileColors?.overall ?: theme.colors.accentPrimary,
            bgColor    = theme.statTileColors?.overallBg ?: theme.colors.bgSecondary,
            suffix     = "%",
        ),
    )

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        // Section label
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(bottom = 4.dp),
        ) {
            Text("🏆", fontSize = 14.sp)
            Text(
                text = "MY SCOREBOARD",
                style = KidsTextStyles.microLabel.copy(
                    color = theme.colors.textSecond,
                    letterSpacing = 1.5.sp,
                ),
            )
        }

        // Single row of 4 tiles
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            tiles.forEachIndexed { idx, tile ->
                ScoreTile(
                    data      = tile,
                    animDelay = idx * 80,
                    modifier  = Modifier.weight(1f),
                )
            }
        }
    }
}

private data class ScoreTileData(
    val icon: String,
    val rawValue: Int,
    val label: String,
    val valueColor: Color,
    val bgColor: Color,
    val suffix: String = "",
)

@Composable
private fun ScoreTile(
    data: ScoreTileData,
    animDelay: Int,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current

    val tileAlpha  = remember { Animatable(0f) }
    val tileOffset = remember { Animatable(24f) }
    LaunchedEffect(Unit) {
        delay(animDelay.toLong())
        tileAlpha.animateTo(1f, tween(280))
        tileOffset.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
    }

    val animatedValue by animateIntAsState(
        targetValue   = data.rawValue,
        animationSpec = tween(700, delayMillis = animDelay, easing = FastOutSlowInEasing),
        label         = "score_${data.label}",
    )

    Box(
        modifier = modifier
            .graphicsLayer { alpha = tileAlpha.value; translationY = tileOffset.value }
            .shadow(2.dp, RoundedCornerShape(14.dp))
            .clip(RoundedCornerShape(14.dp))
            .background(data.bgColor)
            .border(1.5.dp, theme.colors.border, RoundedCornerShape(14.dp))
            .padding(vertical = 14.dp, horizontal = 6.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(3.dp),
        ) {
            Text(data.icon, fontSize = 16.sp)
            Text(
                text  = "$animatedValue${data.suffix}",
                style = KidsTextStyles.cardTitle.copy(
                    color = data.valueColor,
                ),
            )
            Text(
                text  = data.label,
                style = KidsTextStyles.microLabel.copy(
                    color = theme.colors.textSecond,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

// ── Theme chips ───────────────────────────────────────────────────────────────

// Streak icon per theme — same mapping as StreakCard in HomeScreen
private fun streakIconForTheme(key: ThemeKey): String = when (key) {
    ThemeKey.CANDY      -> "🍩"
    ThemeKey.JUNGLE     -> "🌿"
    ThemeKey.CARTOONISH -> "⚡"
    else                -> "🔥"
}

@Composable
private fun ThemeChips(
    currentTheme: AppTheme,
    onThemeSelected: (ThemeKey) -> Unit,
) {
    val theme = LocalAppTheme.current

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // Section label
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.padding(bottom = 2.dp),
        ) {
            Text("🎨", fontSize = 14.sp)
            Text(
                text = "CHOOSE YOUR THEME",
                style = KidsTextStyles.microLabel.copy(
                    color = theme.colors.textSecond,
                    letterSpacing = 1.5.sp,
                ),
            )
        }

        // Chips — wrap into two rows: 3 + 2
        val allThemes = AppThemes.getAllThemes()
        val rows = listOf(allThemes.take(3), allThemes.drop(3))

        rows.forEach { rowThemes ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                rowThemes.forEach { t ->
                    ThemeChip(
                        appTheme    = t,
                        isActive    = currentTheme.key == t.key,
                        onClick     = { onThemeSelected(t.key) },
                        modifier    = Modifier.weight(1f),
                    )
                }
                // Pad last row if fewer than 3
                repeat(3 - rowThemes.size) {
                    Spacer(Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ThemeChip(
    appTheme: AppTheme,
    isActive: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val currentTheme = LocalAppTheme.current

    // Pulsing border when active
    val pulseTransition = rememberInfiniteTransition(label = "chipPulse_${appTheme.key}")
    val pulseAlpha by pulseTransition.animateFloat(
        initialValue = 0.55f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "chipPulseAlpha",
    )

    val borderColor = if (isActive)
        appTheme.colors.accentPrimary.copy(alpha = pulseAlpha)
    else
        currentTheme.colors.border
    val borderWidth = if (isActive) 2.5.dp else 1.dp

    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(
                if (isActive) appTheme.colors.accentPrimary.copy(alpha = 0.12f)
                else currentTheme.colors.bgCard
            )
            .border(borderWidth, borderColor, RoundedCornerShape(14.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication        = null,
                onClick           = onClick,
            )
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        // Streak icon for this theme (the one shown on the daily streak card)
        Text(
            text     = streakIconForTheme(appTheme.key),
            fontSize = 22.sp,
        )
        // Theme emoji
        Text(
            text     = appTheme.emoji,
            fontSize = 16.sp,
        )
        // Theme name
        Text(
            text  = appTheme.label,
            style = KidsTextStyles.microLabel.copy(
                fontWeight = if (isActive) FontWeight.Bold else FontWeight.SemiBold,
                color      = if (isActive) appTheme.colors.accentPrimary
                             else currentTheme.colors.textSecond,
                textAlign  = TextAlign.Center,
            ),
            maxLines = 2,
        )
        // Active tick
        if (isActive) {
            Text(
                text  = "✓",
                style = KidsTextStyles.microLabel.copy(
                    color = appTheme.colors.accentPrimary,
                ),
            )
        }
    }
}

// ── Options ───────────────────────────────────────────────────────────────────

@Composable
private fun ProfileOptions(
    badgeCount: Int,
    onBadgesClick: () -> Unit,
    onResetClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val unlocked = badgeCount
    val total    = BadgeDefinitions.ALL.size

    Column(
        modifier = Modifier.padding(horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        // My Badges row — shows count chip + recent badge previews
        OptionRow(
            icon  = "🏅",
            label = "My Badges",
            trailingContent = {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text  = "$unlocked / $total",
                        style = KidsTextStyles.microLabel.copy(
                            color = theme.colors.textSecond,
                        ),
                    )
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(theme.radii.pill))
                            .background(theme.colors.accentPrimary)
                            .padding(horizontal = 10.dp, vertical = 3.dp),
                    ) {
                        Text(
                            text  = "$unlocked",
                            style = KidsTextStyles.microLabel.copy(
                                color = theme.colors.btnText,
                            ),
                        )
                    }
                }
            },
            onClick = onBadgesClick,
            index   = 0,
        )

        // Reset row
        OptionRow(
            icon  = "🗑️",
            label = "Reset All Progress",
            trailingContent = null,
            onClick = onResetClick,
            index   = 1,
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
                indication        = null,
                onClick           = onClick,
            )
            .padding(horizontal = 18.dp, vertical = 15.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Text(text = icon, fontSize = 19.sp)
        Text(
            text     = label,
            modifier = Modifier.weight(1f),
            style    = KidsTextStyles.caption.copy(
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )
        trailingContent?.invoke()
        Text(
            text  = "\u203A",
            style = KidsTextStyles.buttonPrimary.copy(
                color = theme.colors.textSecond,
            ),
        )
    }
}
