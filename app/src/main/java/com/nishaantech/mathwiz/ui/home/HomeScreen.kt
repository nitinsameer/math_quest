package com.nishaantech.mathwiz.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.spring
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
import androidx.compose.runtime.mutableIntStateOf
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
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.streakDateKey
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.data.AdaptiveDifficultyManager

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
    val theme = LocalAppTheme.current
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
                    color = theme.colors.textPrimary,
                )
            },
            text = {
                Text(
                    text = "Reset ALL progress? This cannot be undone.",
                    fontFamily = NunitoFontFamily,
                    fontWeight = FontWeight.SemiBold,
                    color = theme.colors.textSecond,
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
                        color = theme.colors.textSecond,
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
            item { WeakTopicsSection(chapters, playerState, onChapterClick) }
            item { ChapterShelf(chapters, playerState, onChapterClick) }
            item { Spacer(Modifier.height(100.dp)) }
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
    val theme = LocalAppTheme.current

    // Entrance: slide down + fade in
    val headerAlpha = remember { Animatable(0f) }
    val headerOffset = remember { Animatable(-24f) }
    LaunchedEffect(Unit) {
        headerAlpha.animateTo(1f, tween(400, easing = FastOutSlowInEasing))
    }
    LaunchedEffect(Unit) {
        headerOffset.animateTo(0f, tween(400, easing = FastOutSlowInEasing))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(theme.colors.bgHero)
            .graphicsLayer { alpha = headerAlpha.value; translationY = headerOffset.value }
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 20.dp),
    ) {
        Column {
            // Welcome text
            Text(
                text = "Welcome back, sweetie!",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White.copy(alpha = 0.85f),
                ),
            )
            Spacer(Modifier.height(2.dp))
            // Name + wave emoji
            Text(
                text = "Hi ${playerState.playerName}! \uD83D\uDC4B",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 34.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = Color.White,
                ),
            )
            Spacer(Modifier.height(14.dp))
            // XP + Level pills in a row
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                // XP pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color.White.copy(alpha = 0.22f))
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(text = "\u2B50", fontSize = 18.sp)
                    Text(
                        text = "${playerState.totalXp} XP",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                        ),
                    )
                }
                // Level pill
                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .background(Color.White.copy(alpha = 0.22f))
                        .padding(horizontal = 14.dp, vertical = 8.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(text = "\uD83D\uDE80", fontSize = 18.sp)
                    Text(
                        text = "Level ${playerState.level}",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Black,
                            color = Color.White,
                        ),
                    )
                }
            }
        }
    }
}

// ── Scoreboard Card ───────────────────────────────────────────────────────────

@Composable
private fun ScoreboardCard(playerState: PlayerState, onResetClick: () -> Unit) {
    val theme = LocalAppTheme.current

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .shadow(4.dp, RoundedCornerShape(22.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(22.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(22.dp))
            .padding(16.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            // Header row
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(text = "\uD83C\uDFC6", fontSize = 20.sp)
                Spacer(Modifier.size(8.dp))
                Text(
                    text = "My Scoreboard",
                    modifier = Modifier.weight(1f),
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 18.sp,
                        color = theme.colors.textPrimary,
                    ),
                )
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(30.dp))
                        .border(1.5.dp, theme.colors.border, RoundedCornerShape(30.dp))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onResetClick,
                        )
                        .padding(horizontal = 14.dp, vertical = 6.dp),
                ) {
                    Text(
                        text = "Reset",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = theme.colors.textSecond,
                        ),
                    )
                }
            }

            // Row 1
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ScoreTile(
                    label = "sets done",
                    value = "${playerState.totalSets}",
                    valueColor = theme.statTileColors?.setsDone ?: theme.colors.streakActive,
                    bgColor = theme.statTileColors?.setsDoneBg ?: theme.colors.bgSecondary,
                    modifier = Modifier.weight(1f),
                    animDelay = 0,
                )
                ScoreTile(
                    label = "correct",
                    value = "${playerState.totalCorrect}",
                    valueColor = theme.statTileColors?.correct ?: Color(0xFF22C55E),
                    bgColor = theme.statTileColors?.correctBg ?: theme.colors.bgSecondary,
                    modifier = Modifier.weight(1f),
                    animDelay = 80,
                )
            }

            // Row 2
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                ScoreTile(
                    label = "questions",
                    value = "${playerState.totalQuestions}",
                    valueColor = theme.statTileColors?.questions ?: theme.colors.accentPrimary,
                    bgColor = theme.statTileColors?.questionsBg ?: theme.colors.bgSecondary,
                    modifier = Modifier.weight(1f),
                    animDelay = 160,
                )
                ScoreTile(
                    label = "overall",
                    value = "${playerState.overallPct}%",
                    valueColor = theme.statTileColors?.overall ?: theme.colors.accentPrimary,
                    bgColor = theme.statTileColors?.overallBg ?: theme.colors.bgSecondary,
                    modifier = Modifier.weight(1f),
                    animDelay = 240,
                )
            }
        }
    }
}

@Composable
private fun ScoreTile(
    label: String,
    value: String,
    valueColor: Color,
    bgColor: Color,
    modifier: Modifier = Modifier,
    animDelay: Int = 0,
) {
    val theme = LocalAppTheme.current

    // Staggered slide-up entrance
    val tileAlpha = remember { Animatable(0f) }
    val tileOffset = remember { Animatable(30f) }
    LaunchedEffect(Unit) {
        delay(animDelay.toLong())
        tileAlpha.animateTo(1f, tween(320))
        tileOffset.animateTo(0f, tween(320, easing = FastOutSlowInEasing))
    }
    LaunchedEffect(Unit) {
        delay(animDelay.toLong())
        tileOffset.animateTo(0f, tween(320, easing = FastOutSlowInEasing))
    }

    // Number count-up: parse int from value string (strip %)
    val rawInt = value.trimEnd('%').toIntOrNull() ?: 0
    val animatedInt by animateIntAsState(
        targetValue = rawInt,
        animationSpec = tween(700, delayMillis = animDelay, easing = FastOutSlowInEasing),
        label = "countUp_$label",
    )
    val displayValue = if (value.endsWith('%')) "$animatedInt%" else "$animatedInt"

    Box(
        modifier = modifier
            .graphicsLayer { alpha = tileAlpha.value; translationY = tileOffset.value }
            .clip(RoundedCornerShape(14.dp))
            .background(bgColor)
            .border(1.5.dp, theme.colors.border, RoundedCornerShape(14.dp))
            .padding(vertical = 18.dp, horizontal = 12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = displayValue,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 36.sp,
                    color = valueColor,
                ),
            )
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.colors.textSecond,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

// ── Weak Topics Section ───────────────────────────────────────────────────────

@Composable
private fun WeakTopicsSection(
    chapters: List<Chapter>,
    playerState: PlayerState,
    onChapterClick: (String) -> Unit,
) {
    val theme = LocalAppTheme.current
    val weakTopics = AdaptiveDifficultyManager.getWeakTopics(playerState)
    if (weakTopics.isEmpty()) return

    val cardAlpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) { cardAlpha.animateTo(1f, tween(350)) }

    Column(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
            .graphicsLayer { alpha = cardAlpha.value },
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 10.dp),
        ) {
            Text("⚠️", fontSize = 16.sp)
            Spacer(Modifier.size(6.dp))
            Text(
                text = "NEEDS PRACTICE",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = Color(0xFFEF4444),
                    letterSpacing = 1.5.sp,
                ),
            )
            Spacer(Modifier.weight(1f))
            Text(
                text = "< 60% accuracy",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 10.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.colors.textSecond,
                ),
            )
        }

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            weakTopics.take(3).forEach { (chapterId, accuracy) ->
                val chapter = chapters.find { it.id == chapterId } ?: return@forEach
                WeakChapterRow(
                    chapter = chapter,
                    accuracy = accuracy,
                    onClick = { onChapterClick(chapter.subject) },
                )
            }
            if (weakTopics.size > 3) {
                Text(
                    text = "+${weakTopics.size - 3} more weak topics",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = theme.colors.textSecond,
                    ),
                    modifier = Modifier.padding(start = 4.dp, top = 2.dp),
                )
            }
        }
    }
}

@Composable
private fun WeakChapterRow(
    chapter: Chapter,
    accuracy: Int,
    onClick: () -> Unit,
) {
    val theme = LocalAppTheme.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(Color(0xFFEF4444).copy(alpha = 0.07f))
            .border(1.5.dp, Color(0xFFEF4444).copy(alpha = 0.3f), RoundedCornerShape(14.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = LocalIndication.current,
                onClick = onClick,
            )
            .padding(horizontal = 14.dp, vertical = 10.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(chapter.icon, fontSize = 22.sp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = chapter.name,
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = theme.colors.textPrimary),
                )
                Text(
                    text = chapter.subject,
                    style = TextStyle(fontFamily = NunitoFontFamily, fontSize = 13.sp, fontWeight = FontWeight.Bold, color = theme.colors.textSecond),
                )
            }
            // Accuracy pill
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(20.dp))
                    .background(Color(0xFFEF4444).copy(alpha = 0.15f))
                    .padding(horizontal = 10.dp, vertical = 4.dp),
            ) {
                Text(
                    text = "$accuracy%",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 13.sp, color = Color(0xFFEF4444)),
                )
            }
        }
    }
}

// ── Chapter Shelf ─────────────────────────────────────────────────────────────

private val subjectMeta = mapOf(
    "Mathematics"           to Pair("🔢", Color(0xFF6C35DE)),
    "English Grammar"       to Pair("📝", Color(0xFF10B981)),
    "General Knowledge"     to Pair("🌍", Color(0xFF0EA5E9)),
    "Environmental Studies" to Pair("🌱", Color(0xFF059669)),
    "Hindi Grammar"         to Pair("🇮🇳", Color(0xFFFF6B35)),
    "Computer"              to Pair("💻", Color(0xFF8B5CF6)),
)

@Composable
private fun ChapterShelf(
    chapters: List<Chapter>,
    playerState: PlayerState,
    onChapterClick: (String) -> Unit,
) {
    val theme = LocalAppTheme.current
    // Group chapters by subject, preserving insertion order
    val grouped = chapters.groupBy { it.subject }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 12.dp),
        ) {
            Text(text = "🪐", fontSize = 16.sp)
            Spacer(Modifier.size(6.dp))
            Text(
                text = "SUBJECTS",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Black,
                    color = theme.colors.textSecond,
                    letterSpacing = 1.5.sp,
                ),
            )
        }
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            grouped.entries.forEachIndexed { index, (subject, subjectChapters) ->
                SubjectCard(
                    subject = subject,
                    chapters = subjectChapters,
                    playerState = playerState,
                    onSubjectClick = { onChapterClick(subject) },
                    index = index,
                )
            }
        }
    }
}

@Composable
private fun SubjectCard(
    subject: String,
    chapters: List<Chapter>,
    playerState: PlayerState,
    onSubjectClick: () -> Unit,
    index: Int = 0,
) {
    val theme = LocalAppTheme.current
    val (icon, accentColor) = subjectMeta[subject] ?: Pair("📚", theme.colors.accentPrimary)

    val totalSets = chapters.sumOf { it.sets.size }
    val completedSets = chapters.sumOf { ch ->
        playerState.chapterProgress[ch.id]?.count { it.done } ?: 0
    }
    val completedChapters = chapters.count { ch ->
        val done = playerState.chapterProgress[ch.id]?.count { it.done } ?: 0
        done > 0
    }
    val weakCount = chapters.count { ch ->
        playerState.chapterAccuracy[ch.id]?.isWeakTopic == true
    }

    val cardAlpha = remember { Animatable(0f) }
    val cardOffset = remember { Animatable(40f) }
    LaunchedEffect(Unit) {
        delay((index * 80).toLong())
        cardAlpha.animateTo(1f, tween(300))
        cardOffset.animateTo(0f, tween(300, easing = FastOutSlowInEasing))
    }

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isPressed) 0.97f else 1f,
        animationSpec = tween(120),
        label = "subjectScale",
    )

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .graphicsLayer { scaleX = scale; scaleY = scale; alpha = cardAlpha.value; translationY = cardOffset.value }
            .shadow(4.dp, RoundedCornerShape(20.dp), spotColor = accentColor.copy(alpha = 0.15f))
            .clip(RoundedCornerShape(20.dp))
            .background(theme.colors.bgCard)
            .border(
                width = if (completedSets > 0) 2.dp else 1.dp,
                color = if (completedSets > 0) accentColor.copy(alpha = 0.5f) else theme.colors.bgSecondary,
                shape = RoundedCornerShape(20.dp),
            )
            .clickable(
                interactionSource = interactionSource,
                indication = LocalIndication.current,
                onClick = onSubjectClick,
            )
            .padding(horizontal = 16.dp, vertical = 16.dp),
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Subject icon
                Box(
                    modifier = Modifier
                        .size(56.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .background(accentColor.copy(alpha = 0.15f)),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(text = icon, fontSize = 30.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                    ) {
                        Text(
                            text = subject,
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = theme.colors.textPrimary,
                            ),
                        )
                        if (weakCount > 0) {
                            Box(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(20.dp))
                                    .background(Color(0xFFEF4444).copy(alpha = 0.12f))
                                    .padding(horizontal = 7.dp, vertical = 2.dp),
                            ) {
                                Text(
                                    text = "⚠️ $weakCount weak",
                                    style = TextStyle(
                                        fontFamily = NunitoFontFamily,
                                        fontSize = 10.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = Color(0xFFEF4444),
                                    ),
                                )
                            }
                        }
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${chapters.size} chapters  •  $totalSets sets",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = theme.colors.textSecond,
                        ),
                    )
                }

                // Arrow
                Text(
                    text = "›",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 26.sp,
                        color = accentColor,
                    ),
                )
            }

            // Progress bar + label
            if (totalSets > 0) {
                val progress = completedSets.toFloat() / totalSets
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(6.dp))
                            .background(theme.colors.bgSecondary),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .height(6.dp)
                                .clip(RoundedCornerShape(6.dp))
                                .background(accentColor),
                        )
                    }
                    Text(
                        text = if (completedSets == 0) "Not started"
                               else "$completedSets / $totalSets sets done  •  $completedChapters chapters started",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = theme.colors.textSecond,
                        ),
                    )
                }
            }
        }
    }
}

// ── Badge Preview Strip ───────────────────────────────────────────────────────

@Composable
private fun BadgePreviewStrip(playerState: PlayerState, onBadgesClick: () -> Unit) {
    val theme = LocalAppTheme.current
    val unlocked = playerState.unlockedBadges.toSet()
    val previewBadges = BadgeDefinitions.ALL.filter { it.id in unlocked }.takeLast(3)
    val total = BadgeDefinitions.ALL.size

    // Slide in from right
    val stripAlpha = remember { Animatable(0f) }
    val stripOffset = remember { Animatable(60f) }
    LaunchedEffect(Unit) {
        delay(200)
        stripAlpha.animateTo(1f, tween(350))
    }
    LaunchedEffect(Unit) {
        delay(200)
        stripOffset.animateTo(0f, tween(350, easing = FastOutSlowInEasing))
    }

    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(bottom = 16.dp)
            .fillMaxWidth()
            .graphicsLayer { alpha = stripAlpha.value; translationX = stripOffset.value }
            .shadow(3.dp, RoundedCornerShape(20.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(20.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.bgSecondary, RoundedCornerShape(20.dp))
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
                        fontFamily = FredokaOneFontFamily, fontSize = 16.sp, color = theme.colors.textPrimary,
                    ),
                )
                Text(
                    text = "${unlocked.size} / $total unlocked",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily, fontSize = 11.sp,
                        fontWeight = FontWeight.ExtraBold, color = theme.colors.textSecond,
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
                style = TextStyle(fontSize = 22.sp, color = theme.colors.textSecond, fontFamily = FredokaOneFontFamily),
            )
        }
    }
}

// ── Streak Card ───────────────────────────────────────────────────────────────

private val StreakOrange = Color(0xFFFF6B35)
private val StreakAmber  = Color(0xFFF59E0B)

@Composable
private fun StreakCard(playerState: PlayerState) {
    val theme = LocalAppTheme.current
    val streak = playerState.streak
    val alive  = streak > 0

    val streakIcon = when (theme.key) {
        com.nishaantech.mathwiz.ui.theme.ThemeKey.CANDY      -> "\uD83C\uDF69" // 🍩
        com.nishaantech.mathwiz.ui.theme.ThemeKey.JUNGLE     -> "\uD83C\uDF3F" // 🌿
        com.nishaantech.mathwiz.ui.theme.ThemeKey.CARTOONISH -> "\u26A1"       // ⚡
        else                                                  -> "\uD83D\uDD25" // 🔥
    }

    val flameTransition = rememberInfiniteTransition(label = "flame")
    val flameRotation by flameTransition.animateFloat(
        initialValue = -6f, targetValue = 6f,
        animationSpec = infiniteRepeatable(tween(900, easing = androidx.compose.animation.core.FastOutSlowInEasing), RepeatMode.Reverse),
        label = "flameRot",
    )
    val flameScale by flameTransition.animateFloat(
        initialValue = 1f, targetValue = 1.15f,
        animationSpec = infiniteRepeatable(tween(900, easing = androidx.compose.animation.core.FastOutSlowInEasing), RepeatMode.Reverse),
        label = "flameScl",
    )

    val label = when {
        streak == 0 -> "Play today to start your streak!"
        streak == 1 -> "Great start! Come back tomorrow!"
        streak >= 7 -> "Amazing! $streak days in a row! \uD83C\uDF1F"
        streak >= 3 -> "On fire! $streak days running!"
        else        -> "$streak days in a row! Keep going!"
    }

    val today       = streakDateKey()
    val dayOfWeek   = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_WEEK)
    val todaySlot   = (dayOfWeek - 2 + 7) % 7
    val playedToday = playerState.lastPlayDate == today
    val dayLabels   = listOf("M", "T", "W", "T", "F", "S", "S")

    // Use theme border color for streak card border
    Box(
        modifier = Modifier
            .padding(horizontal = 16.dp)
            .padding(top = 12.dp, bottom = 12.dp)
            .fillMaxWidth()
            .shadow(3.dp, RoundedCornerShape(20.dp), spotColor = theme.colors.accentPrimary.copy(alpha = 0.08f))
            .clip(RoundedCornerShape(20.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.border, RoundedCornerShape(20.dp))
            .padding(horizontal = 16.dp, vertical = 16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Streak icon — fixed 44dp container so animation never clips
            Box(
                modifier = Modifier.size(44.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = streakIcon,
                    fontSize = 34.sp,
                    modifier = Modifier.graphicsLayer {
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                        if (alive) {
                            rotationZ = flameRotation
                            scaleX    = flameScale
                            scaleY    = flameScale
                        } else {
                            alpha = 0.35f
                        }
                    },
                )
            }

            Column(modifier = Modifier.weight(1f)) {
                // Streak count + label
                Row(
                    verticalAlignment = Alignment.Bottom,
                    horizontalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    Text(
                        text = "$streak",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 22.sp,
                            color = StreakOrange,
                        ),
                    )
                    Text(
                        text = "day streak",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 13.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = theme.colors.textSecond,
                        ),
                        modifier = Modifier.padding(bottom = 2.dp),
                    )
                }
                Text(
                    text = label,
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = theme.colors.textSecond,
                    ),
                )
                Spacer(Modifier.height(12.dp))
                // Day dots
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    dayLabels.forEachIndexed { i, lbl ->
                        val daysBack = todaySlot - i
                        val isDone  = (i == todaySlot && playedToday) ||
                                      (i != todaySlot && daysBack in 1..streak)
                        val isToday = i == todaySlot && !playedToday
                        StreakDot(isDone = isDone, isToday = isToday, label = lbl, index = i)
                    }
                }
            }
        }
    }
}

@Composable
private fun StreakDot(isDone: Boolean, isToday: Boolean, label: String, index: Int = 0) {
    val theme = LocalAppTheme.current

    // Staggered fill-in
    val dotAlpha = remember { Animatable(0f) }
    val dotScale = remember { Animatable(0.5f) }
    LaunchedEffect(Unit) {
        delay((index * 50).toLong())
        dotAlpha.animateTo(1f, tween(200))
        dotScale.animateTo(1f, spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium))
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.graphicsLayer { alpha = dotAlpha.value; scaleX = dotScale.value; scaleY = dotScale.value },
    ) {
        Box(
            modifier = Modifier
                .size(30.dp)
                .clip(CircleShape)
                .then(when {
                    isDone  -> Modifier.background(Brush.linearGradient(listOf(StreakOrange, StreakAmber)))
                    isToday -> Modifier
                        .background(StreakOrange.copy(alpha = 0.12f))
                        .border(2.dp, StreakOrange, CircleShape)
                    else    -> Modifier
                        .background(theme.colors.bgSecondary)
                        .border(1.5.dp, theme.colors.border, CircleShape)
                }),
        )
        Text(
            text = label,
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 10.sp,
                fontWeight = FontWeight.Black,
                color = theme.colors.textSecond.copy(alpha = 0.7f),
                letterSpacing = 0.3.sp,
            ),
        )
    }
}



