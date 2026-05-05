package com.nishaantech.mathwiz.ui.profile

import android.app.Activity
import android.content.Intent
import android.net.Uri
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
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import com.nishaantech.mathwiz.ui.theme.*
import com.nishaantech.mathwiz.util.Logger

@Composable
fun ProfileScreen(
    onBadgesClick: () -> Unit,
    onParentDashboardClick: () -> Unit,
    themeViewModel: ThemeViewModel,
) {
    val playerVm = LocalPlayerViewModel.current
    val playerState by playerVm.playerState.collectAsState()
    val currentTheme by themeViewModel.activeTheme.collectAsState()
    var showEmojiPicker by remember { mutableStateOf(false) }
    var showNameEditor by remember { mutableStateOf(false) }
    val theme = LocalAppTheme.current

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    Box(modifier = Modifier.fillMaxSize()) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(theme.colors.bgPrimary)
                .statusBarsPadding()
                .verticalScroll(rememberScrollState()),
        ) {
            ProfileHero(
                playerState = playerState,
                onAvatarClick = { showEmojiPicker = true },
                onNameClick = { showNameEditor = true }
            )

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
            onParentDashboardClick = onParentDashboardClick,
        )

        Spacer(Modifier.height(32.dp))
    }
    
    // Dialogs rendered on top
    if (showEmojiPicker) {
        val scope = rememberCoroutineScope()
        val context = LocalContext.current
        EmojiPickerDialog(
            currentEmoji = playerState.playerEmoji,
            onEmojiSelected = { emoji ->
                scope.launch {
                    val repo = dagger.hilt.android.EntryPointAccessors.fromApplication(
                        context.applicationContext,
                        com.nishaantech.mathwiz.di.RepositoryEntryPoint::class.java
                    ).playerRepository()
                    repo.savePlayerEmoji(emoji)
                }
                showEmojiPicker = false
            },
            onDismiss = { showEmojiPicker = false }
        )
    }
    
    if (showNameEditor) {
        NameEditorDialog(
            currentName = playerState.playerName,
            onNameSaved = { name ->
                playerVm.setPlayerName(name)
                showNameEditor = false
            },
            onDismiss = { showNameEditor = false }
        )
    }
    }  // Close Box
}  // Close ProfileScreen

// ── Hero ──────────────────────────────────────────────────────────────────────

@Composable
private fun ProfileHero(
    playerState: PlayerState,
    onAvatarClick: () -> Unit,
    onNameClick: () -> Unit
) {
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
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onNameClick
                    )
                ) {
                    Text(
                        text  = playerState.playerName.ifBlank { "Wizard" },
                        style = KidsTextStyles.screenTitle.copy(
                            color = Color.White,
                        ),
                    )
                    Text(
                        text = "✏️",
                        fontSize = 16.sp,
                        modifier = Modifier.offset(y = (-2).dp)
                    )
                }
                Spacer(Modifier.height(6.dp))
                Text(
                    text  = "Grade 2 \u00B7 Bright Minds \uD83E\uDDD9",
                    style = KidsTextStyles.microLabel.copy(
                        color = Color.White.copy(alpha = 0.75f),
                    ),
                )
                Spacer(Modifier.height(10.dp))
                // XP · Level · Streak chips — same style as HomeHeader StatChip
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ProfileStatChip(icon = "⭐", label = "${playerState.totalXp} XP")
                    ProfileStatChip(icon = "🚀", label = "Lv ${playerState.level}")
                    ProfileStatChip(icon = "🔥", label = "${playerState.longestStreak}d best")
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
                        .background(theme.colors.bgCard)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onAvatarClick
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = playerState.playerEmoji.ifBlank { "🧙" },
                        fontSize = 36.sp
                    )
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
    onParentDashboardClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val context = LocalContext.current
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

        // Parent Dashboard row
        OptionRow(
            icon  = "👨‍👩‍👧",
            label = "Parent Dashboard",
            trailingContent = null,
            onClick = onParentDashboardClick,
            index   = 1,
        )

        // Privacy Policy row
        OptionRow(
            icon  = "🔒",
            label = "Privacy Policy",
            trailingContent = null,
            onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://nitinsameer.github.io/math-wizard/"))
                context.startActivity(intent)
            },
            index   = 2,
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


// ── Emoji Picker Dialog ───────────────────────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EmojiPickerDialog(
    currentEmoji: String,
    onEmojiSelected: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val availableEmojis = listOf(
        "🦁", "🐯", "🐻", "🐼", "🐨", "🦊", "🐶", "🐱", "🐰",
        "🐹", "🐭", "🐷", "🐮", "🐸", "🐵", "🦉", "🦄", "🐙",
        "🦖", "🦕", "🐢", "🐝", "🦋", "🐞", "🚀", "⭐", "🌈", "🎈"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(theme.colors.bgCard)
                .border(2.dp, theme.colors.border, RoundedCornerShape(24.dp))
                .padding(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {}
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Choose Your Avatar",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
            Spacer(Modifier.height(16.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                availableEmojis.forEach { emoji ->
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                if (currentEmoji == emoji) theme.colors.accentPrimary.copy(alpha = 0.2f)
                                else theme.colors.bgSecondary
                            )
                            .border(
                                width = if (currentEmoji == emoji) 2.dp else 1.dp,
                                color = if (currentEmoji == emoji) theme.colors.accentPrimary
                                else theme.colors.border,
                                shape = CircleShape
                            )
                            .clickable { onEmojiSelected(emoji) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(emoji, fontSize = 28.sp)
                    }
                }
            }
        }
    }
}

// ── Name Editor Dialog ────────────────────────────────────────────────────────

@Composable
private fun NameEditorDialog(
    currentName: String,
    onNameSaved: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    var editedName by remember { mutableStateOf(currentName) }
    var showError by remember { mutableStateOf(false) }
    val errorMessage = remember { mutableStateOf("") }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(theme.colors.bgCard)
                .border(2.dp, theme.colors.border, RoundedCornerShape(24.dp))
                .padding(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {}
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Edit Your Name",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
            Spacer(Modifier.height(16.dp))
            
            OutlinedTextField(
                value = editedName,
                onValueChange = { 
                    if (it.length <= 8) {
                        editedName = it
                        showError = false
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                textStyle = KidsTextStyles.cardTitle.copy(
                    textAlign = TextAlign.Center,
                    color = theme.colors.textPrimary
                ),
                placeholder = {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Enter your name",
                            style = KidsTextStyles.cardTitle.copy(
                                color = theme.colors.textSecond.copy(alpha = 0.5f)
                            ),
                        )
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = theme.colors.bgSecondary,
                    unfocusedContainerColor = theme.colors.bgSecondary,
                    focusedBorderColor = theme.colors.accentPrimary,
                    unfocusedBorderColor = theme.colors.border,
                    cursorColor = theme.colors.accentPrimary,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done,
                    capitalization = KeyboardCapitalization.Words,
                ),
            )
            
            if (showError) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "❌ ${errorMessage.value}",
                    style = KidsTextStyles.microLabel.copy(color = Color(0xFFEF4444)),
                )
            }
            
            Spacer(Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        "Cancel",
                        style = KidsTextStyles.bodyPrimary.copy(color = Color(0xFFEF4444)),
                    )
                }
                
                TextButton(
                    onClick = {
                        val trimmed = editedName.trim()
                        when {
                            trimmed.isEmpty() -> {
                                showError = true
                                errorMessage.value = "Name cannot be empty"
                            }
                            trimmed.length < 2 -> {
                                showError = true
                                errorMessage.value = "Name must be at least 2 characters"
                            }
                            trimmed.length > 8 -> {
                                showError = true
                                errorMessage.value = "Name must be 8 characters or less"
                            }
                            !trimmed.matches(Regex("^[a-zA-Z0-9\\s\\-']+$")) -> {
                                showError = true
                                errorMessage.value = "Only letters, numbers, spaces, and hyphens allowed"
                            }
                            else -> {
                                onNameSaved(trimmed)
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        "Save",
                        style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary),
                    )
                }
            }
        }
    }
}
