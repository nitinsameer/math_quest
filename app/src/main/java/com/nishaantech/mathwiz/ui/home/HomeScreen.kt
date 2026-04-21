package com.nishaantech.mathwiz.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import android.app.Activity
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.LocalIndication
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.BadgeDefinitions
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.streakDateKey
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Orange
import com.nishaantech.mathwiz.ui.theme.Purple

@Composable
fun HomeScreen(
    onChapterClick: (String) -> Unit,
    onBadgesClick: () -> Unit = {},
    viewModel: HomeViewModel = viewModel(
        factory = HomeViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp
        )
    ),
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    val playerState by viewModel.playerState.collectAsState()
    val chapters = viewModel.chapters
    var showResetDialog by remember { mutableStateOf(false) }

    val playerVm = LocalPlayerViewModel.current
    var toastMessage by remember { mutableStateOf<String?>(null) }
    LaunchedEffect(Unit) {
        playerVm.streakEvent.collect { days ->
            toastMessage = when (days) {
                1  -> "Day 1! \uD83D\uDD25 Streak started!"
                3  -> "3-day streak! \uD83D\uDD25\uD83D\uDD25\uD83D\uDD25"
                7  -> "7 days! You're on FIRE! \uD83D\uDD25"
                14 -> "2 weeks! Legend! \uD83C\uDFC6"
                30 -> "30 days! Wizard Master! \uD83E\uDDD9"
                else -> "$days-day streak! \uD83D\uDD25"
            }
            delay(2800)
            toastMessage = null
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = {
                Text(
                    text = "Reset Progress",
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 20.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                )
            },
            text = {
                Text(
                    text = "Reset ALL progress? This cannot be undone.",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.resetProgress()
                    showResetDialog = false
                }) {
                    Text(
                        text = "Yes, Reset",
                        color = Color(0xFFEF4444),
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.ExtraBold,
                    )
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text(
                        text = "Cancel",
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.Bold,
                    )
                }
            },
        )
    }

    Box(Modifier.fillMaxSize()) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {
            item { HomeHeader(playerState) }
            item { StreakCard(playerState) }
            item { ScoreboardCard(playerState, onResetClick = { showResetDialog = true }) }
            item { BadgePreviewStrip(playerState, onBadgesClick) }
            item { ChapterShelf(chapters, playerState, onChapterClick) }
            item { Spacer(Modifier.height(16.dp)) }
        }

        AnimatedVisibility(
            visible = toastMessage != null,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 24.dp),
            enter = slideInVertically(tween(380)) { -it } + fadeIn(tween(380)),
            exit  = slideOutVertically(tween(280)) { -it } + fadeOut(tween(200)),
        ) {
            Box(
                modifier = Modifier
                    .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = Color(0xFFFF6B35).copy(alpha = 0.4f))
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.horizontalGradient(listOf(Color(0xFFFF6B35), Color(0xFFF59E0B))))
                    .padding(horizontal = 22.dp, vertical = 14.dp),
            ) {
                Text(
                    text = toastMessage ?: "",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 18.sp,
                        color = Color.White,
                    ),
                )
            }
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun HomeHeader(playerState: PlayerState) {
    val pulseTransition = rememberInfiniteTransition(label = "xpPulse")
    val pulseScale by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.8f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "dotScale",
    )
    val pulseAlpha by pulseTransition.animateFloat(
        initialValue = 1f,
        targetValue = 0.5f,
        animationSpec = infiniteRepeatable(tween(1500), RepeatMode.Reverse),
        label = "dotAlpha",
    )

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 18.dp, start = 20.dp, end = 20.dp, bottom = 8.dp),
    ) {
        Text(
            text = "Welcome back,",
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
        )

        Text(
            text = buildAnnotatedString {
                append("Hi ")
                withStyle(SpanStyle(color = Purple)) { append(playerState.playerName) }
                append("! \uD83D\uDC4B")
            },
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.onBackground,
            ),
        )

        Spacer(Modifier.height(10.dp))

        // XP pill
        Row(
            modifier = Modifier
                .clip(RoundedCornerShape(30.dp))
                .background(MaterialTheme.colorScheme.surfaceVariant)
                .padding(horizontal = 14.dp, vertical = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(7.dp),
        ) {
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .graphicsLayer { scaleX = pulseScale; scaleY = pulseScale; alpha = pulseAlpha }
                    .clip(CircleShape)
                    .background(Purple),
            )
            Text(
                text = "\u2B50 ${playerState.totalXp} XP \u00B7 Level ${playerState.level}",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Black,
                    color = Purple,
                ),
            )
        }
    }
}

// ── Scoreboard Card ───────────────────────────────────────────────────────────

@Composable
private fun ScoreboardCard(playerState: PlayerState, onResetClick: () -> Unit) {
    val animatedProgress by animateFloatAsState(
        targetValue = (playerState.overallPct / 100f).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 900),
        label = "progressBar",
    )

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 20.dp)
            .shadow(
                elevation = 8.dp,
                shape = RoundedCornerShape(22.dp),
                spotColor = Purple.copy(alpha = 0.13f),
                ambientColor = Purple.copy(alpha = 0.06f),
            )
            .clip(RoundedCornerShape(22.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(22.dp))
            .padding(20.dp),
    ) {
        Column {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "\uD83C\uDFC6", fontSize = 22.sp)
                Spacer(Modifier.size(8.dp))
                Text(
                    text = "My Scoreboard",
                    modifier = Modifier.weight(1f),
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 18.sp,
                        color = MaterialTheme.colorScheme.onBackground,
                    ),
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .border(2.dp, Color(0xFFE2D9F3), RoundedCornerShape(30.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onResetClick,
                        )
                        .padding(horizontal = 12.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = "Reset",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // 4-tile grid
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(2.dp),
            ) {
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    ScoreTile(
                        label = "SETS\nDONE",
                        value = "${playerState.totalSets}",
                        bg = Color(0xFFFDE8E8),
                        valueColor = Color(0xFFDC2626),
                    )
                    ScoreTile(
                        label = "QUESTIONS",
                        value = "${playerState.totalQuestions}",
                        bg = Color(0xFFDBEAFE),
                        valueColor = Color(0xFF2563EB),
                    )
                }
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(2.dp),
                ) {
                    ScoreTile(
                        label = "CORRECT",
                        value = "${playerState.totalCorrect}",
                        bg = Color(0xFFDCFCE7),
                        valueColor = Color(0xFF16A34A),
                    )
                    ScoreTile(
                        label = "OVERALL %",
                        value = "${playerState.overallPct}%",
                        bg = MaterialTheme.colorScheme.surfaceVariant,
                        valueColor = Purple,
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Progress bar
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(8.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(animatedProgress)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(8.dp))
                        .background(
                            Brush.horizontalGradient(listOf(Purple, Orange))
                        ),
                )
            }

            Spacer(Modifier.height(10.dp))

            // Hint text
            Text(
                text = if (playerState.totalSets == 0) {
                    "Start your first quiz to see your stats! \uD83D\uDE80"
                } else {
                    "${playerState.totalCorrect} correct out of ${playerState.totalQuestions} \u2014 keep it up! \uD83C\uDF1F"
                },
                modifier = Modifier.fillMaxWidth(),
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

@Composable
private fun ScoreTile(label: String, value: String, bg: Color, valueColor: Color) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .padding(top = 13.dp, bottom = 11.dp, start = 5.dp, end = 5.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = value,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 24.sp,
                    color = valueColor,
                ),
            )
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 8.sp,
                    fontWeight = FontWeight.Black,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    letterSpacing = 0.8.sp,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

// ── Chapter Shelf ─────────────────────────────────────────────────────────────

@Composable
private fun ChapterShelf(
    chapters: List<Chapter>,
    playerState: PlayerState,
    onChapterClick: (String) -> Unit,
) {
    Column {
        Text(
            text = "\uD83D\uDCDA ALL 11 CHAPTERS",
            modifier = Modifier.padding(start = 20.dp, end = 20.dp, bottom = 12.dp),
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 11.sp,
                fontWeight = FontWeight.Black,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                letterSpacing = 1.5.sp,
            ),
        )
        val listState = rememberLazyListState()
        LazyRow(
            state = listState,
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            items(chapters, key = { it.id }) { chapter ->
                ChapterCard(chapter, playerState, onChapterClick)
            }
        }
    }
}

@Composable
private fun ChapterCard(
    chapter: Chapter,
    playerState: PlayerState,
    onChapterClick: (String) -> Unit,
) {
    val chapterColor = Color(chapter.colorHex)
    val chapterBg = Color(chapter.backgroundColorHex)
    val setsCompleted = playerState.chapterProgress[chapter.id]?.count { it.done } ?: 0

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.95f else 1f,
        animationSpec = tween(120),
        label = "cardScale",
    )

    Box(
        modifier = Modifier
            .widthIn(min = 150.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clip(RoundedCornerShape(20.dp))
            .background(chapterBg)
            .then(
                if (setsCompleted > 0)
                    Modifier.border(2.5.dp, chapterColor, RoundedCornerShape(20.dp))
                else Modifier
            )
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = { onChapterClick(chapter.id) },
            ),
    ) {
        Column(
            modifier = Modifier.padding(
                top = 18.dp,
                start = 14.dp,
                end = 14.dp,
                bottom = 17.dp,
            ),
        ) {
            Text(text = chapter.icon, fontSize = 34.sp)
            Spacer(Modifier.height(8.dp))
            Text(
                text = chapter.name,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                ),
            )
            Spacer(Modifier.height(3.dp))
            Text(
                text = chapter.subtitle,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = "\u2605".repeat(setsCompleted) + "\u2606".repeat(4 - setsCompleted),
                style = TextStyle(
                    fontSize = 12.sp,
                    letterSpacing = 2.sp,
                    color = chapterColor,
                ),
            )
        }

        // Bottom progress strip
        if (setsCompleted > 0) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomStart)
                    .fillMaxWidth(setsCompleted / 4f)
                    .height(3.dp)
                    .background(chapterColor),
            )
        }
    }
}

// ── Badge Preview Strip ───────────────────────────────────────────────────────

@Composable
private fun BadgePreviewStrip(playerState: PlayerState, onBadgesClick: () -> Unit) {
    val unlocked = playerState.unlockedBadges.toSet()
    val previewBadges = BadgeDefinitions.ALL.filter { it.id in unlocked }.takeLast(3)
    val total = BadgeDefinitions.ALL.size

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(20.dp), spotColor = Purple.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onBadgesClick,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Text(
                text = "\uD83C\uDFC5",
                fontSize = 22.sp,
            )
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "My Badges",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily, fontSize = 16.sp, color = MaterialTheme.colorScheme.onBackground,
                    ),
                )
                Text(
                    text = "${unlocked.size} / $total unlocked",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily, fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )
            }
            if (previewBadges.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    previewBadges.forEach { badge ->
                        Text(badge.icon, fontSize = 20.sp)
                    }
                }
            }
            Text(
                text = "\u203A",
                style = TextStyle(fontSize = 22.sp, color = MaterialTheme.colorScheme.onSurfaceVariant, fontFamily = FredokaOneFontFamily),
            )
        }
    }
}

// ── Streak Card ───────────────────────────────────────────────────────────────

private val StreakOrange = Color(0xFFFF6B35)
private val StreakAmber  = Color(0xFFF59E0B)

@Composable
private fun StreakCard(playerState: PlayerState) {
    val streak = playerState.streak
    val alive  = streak > 0

    val flameTransition = rememberInfiniteTransition(label = "flame")
    val flameRotation by flameTransition.animateFloat(
        initialValue = -3f, targetValue = 3f,
        animationSpec = infiniteRepeatable(tween(1800), RepeatMode.Reverse),
        label = "flameRot",
    )
    val flameScale by flameTransition.animateFloat(
        initialValue = 1f, targetValue = 1.12f,
        animationSpec = infiniteRepeatable(tween(1800), RepeatMode.Reverse),
        label = "flameScl",
    )

    val label = when {
        streak == 0 -> "Play today to start your streak!"
        streak == 1 -> "Great start! Come back tomorrow!"
        streak >= 7 -> "Amazing! $streak days in a row! \uD83C\uDF1F"
        streak >= 3 -> "On fire! $streak days running!"
        else        -> "$streak days in a row! Keep going!"
    }

    val today     = streakDateKey()
    val dayOfWeek = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK)
    val todaySlot = (dayOfWeek - 2 + 7) % 7   // Mon=0 … Sun=6
    val playedToday = playerState.lastPlayDate == today
    val dayLabels = listOf("M", "T", "W", "T", "F", "S", "S")

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = StreakOrange.copy(alpha = 0.10f))
            .clip(RoundedCornerShape(20.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, StreakOrange.copy(alpha = 0.15f), RoundedCornerShape(20.dp))
            .padding(16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(
                text = "\uD83D\uDD25",
                fontSize = 32.sp,
                modifier = Modifier.graphicsLayer {
                    if (alive) {
                        rotationZ = flameRotation
                        scaleX = flameScale; scaleY = flameScale
                    } else {
                        alpha = 0.35f
                    }
                },
            )

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Text(
                        text = "$streak",
                        style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 22.sp, color = StreakOrange),
                    )
                    Text(
                        text = "day streak",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily, fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold, color = MaterialTheme.colorScheme.onSurfaceVariant,
                        ),
                        modifier = Modifier.padding(bottom = 2.dp),
                    )
                }
                Text(
                    text = label,
                    style = TextStyle(
                        fontFamily = NunitoFontFamily, fontSize = 11.sp,
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )
                Spacer(Modifier.height(10.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    dayLabels.forEachIndexed { i, lbl ->
                        val daysBack = todaySlot - i
                        val isDone  = (i == todaySlot && playedToday) ||
                                      (i != todaySlot && daysBack in 1..streak)
                        val isToday = i == todaySlot && !playedToday
                        StreakDot(isDone = isDone, isToday = isToday, label = lbl)
                    }
                }
            }
        }
    }
}

@Composable
private fun StreakDot(isDone: Boolean, isToday: Boolean, label: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(3.dp),
    ) {
        Box(
            modifier = Modifier
                .size(26.dp)
                .clip(CircleShape)
                .then(when {
                    isDone  -> Modifier.background(Brush.linearGradient(listOf(StreakOrange, StreakAmber)))
                    isToday -> Modifier
                        .background(StreakOrange.copy(alpha = 0.15f))
                        .border(2.dp, StreakOrange, CircleShape)
                    else    -> Modifier
                        .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                        .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, CircleShape)
                }),
            contentAlignment = Alignment.Center,
        ) {
            if (isDone) Text("\uD83D\uDD25", fontSize = 11.sp)
        }
        Text(
            text = label,
            style = TextStyle(
                fontFamily = NunitoFontFamily, fontSize = 9.sp,
                fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f),
                letterSpacing = 0.5.sp,
            ),
        )
    }
}
