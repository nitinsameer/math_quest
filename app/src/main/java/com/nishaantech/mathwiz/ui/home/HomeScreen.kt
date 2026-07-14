package com.nishaantech.mathwiz.ui.home

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.LinearEasing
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
import androidx.compose.material3.Text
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.data.model.streakDateKey
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.ui.theme.AnimationColors
import com.nishaantech.mathwiz.ui.theme.BottomNavClearance
import com.nishaantech.mathwiz.ui.theme.ContentPadding
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LetterSpacing
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Opacity
import com.nishaantech.mathwiz.ui.theme.ProgressBarHeight
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.Spacing
import com.nishaantech.mathwiz.ui.theme.SubjectColors
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.util.Logger

@Composable
fun HomeScreen(
    onChapterClick: (String) -> Unit,
    onDailyChallengeClick: () -> Unit = {},
    onBadgesClick: () -> Unit = {}, 
    viewModel: HomeViewModel = hiltViewModel(),
) {
    val theme = LocalAppTheme.current
    val view = LocalView.current
    
    // ✅ Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("HomeScreen")
    }
    
    // ✅ PHASE 4: Track onboarding completion
    LaunchedEffect(Unit) {
        try {
            val playerRepo = dagger.hilt.android.EntryPointAccessors
                .fromApplication(view.context, com.nishaantech.mathwiz.di.RepositoryProvider::class.java)
                .playerRepository()
            
            if (!playerRepo.hasOnboardingCompleted()) {
                // Calculate time from onboarding start
                val startTime = playerRepo.getOnboardingStartTime()
                if (startTime > 0L) {
                    val timeFromStart = (System.currentTimeMillis() - startTime) / 1000 / 60 // Convert to minutes
                    com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent("onboarding_completed", mapOf(
                        "time_to_completion_minutes" to timeFromStart
                    ))
                }
                playerRepo.markOnboardingCompleted()
            }
        } catch (e: Exception) {
            Logger.trackError("HomeScreen", "Error tracking onboarding completion: ${e.message}", e)
        }
    }
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
            }
        }
    }

    val playerState by viewModel.playerState.collectAsState()
    val dailyChallenge by viewModel.dailyChallenge.collectAsState()
    val isChallengeCompleted by viewModel.isChallengeCompleted.collectAsState()
    
    // ✅ FIX: Collect loading and error states
    val chapters by viewModel.chapters.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    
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

    Box(Modifier.fillMaxSize()) {
        // ✅ FIX: Handle loading and error states
        when {
            isLoading -> {
                LoadingScreen()
            }
            error != null -> {
                ErrorScreen(
                    message = error ?: "Unknown error",
                    onRetry = { viewModel.retry() }
                )
            }
            else -> {
                Column(Modifier.fillMaxSize()) {
                    // Sticky header
                    HomeHeader(playerState)
                    
                    // Scrollable content
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxSize()
                    .weight(1f)
            ) {
                item { StreakCard(playerState) }
                item { 
                    DailyChallengeCard(
                        dailyChallenge = dailyChallenge,
                        isCompleted = isChallengeCompleted,
                        onClick = onDailyChallengeClick
                    )
                }
                item { ChapterShelf(chapters, playerState, onChapterClick) }
                item { Spacer(Modifier.height(BottomNavClearance.SAFE.dp)) }
            }
        }

        AnimatedVisibility(
            visible = toastMessage != null,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 24.dp),
            enter = slideInVertically(tween(380)) { -it } + fadeIn(tween(380)),
            exit  = slideOutVertically(tween(280)) { -it } + fadeOut(tween(200)),
        ) {
            Box(
                modifier = Modifier
                    .shadow(8.dp, RoundedCornerShape(24.dp), spotColor = AnimationColors.STREAK_ORANGE.copy(alpha = 0.4f))
                    .clip(RoundedCornerShape(24.dp))
                    .background(Brush.horizontalGradient(listOf(AnimationColors.STREAK_ORANGE, AnimationColors.STREAK_AMBER)))
                    .padding(horizontal = 22.dp, vertical = 14.dp),
            ) {
                Text(
                    text = toastMessage ?: "",
                    style = KidsTextStyles.buttonSecondary.copy(color = Color.White),
                )
            }
        }
            } // Close when else block
        } // Close when block
    } // Close Box
} // Close HomeScreen

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun HomeHeader(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    // ── Entrance animation ────────────────────────────────────────────────────
    val headerAlpha  = remember { Animatable(0f) }
    val headerOffset = remember { Animatable(-24f) }
    LaunchedEffect(Unit) {
        headerAlpha.animateTo(1f, tween(400, easing = FastOutSlowInEasing))
        headerOffset.animateTo(0f, tween(400, easing = FastOutSlowInEasing))
    }

    // ── Animated gradient shift ───────────────────────────────────────────────
    val gradientTransition = rememberInfiniteTransition(label = "homeGradient")
    val gradientOffset by gradientTransition.animateFloat(
        initialValue  = 0f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(tween(4000, easing = FastOutSlowInEasing), RepeatMode.Reverse),
        label         = "homeGradientShift",
    )

    // ── Sparkles ──────────────────────────────────────────────────────────────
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
        animationSpec = infiniteRepeatable(tween(2800, easing = androidx.compose.animation.core.LinearEasing)),
        label         = "homeSparkleTime",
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
                    start = androidx.compose.ui.geometry.Offset(0f, 0f),
                    end   = androidx.compose.ui.geometry.Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY),
                )
            )
            .graphicsLayer { alpha = headerAlpha.value; translationY = headerOffset.value }
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 20.dp),
    ) {
        // Sparkle canvas
        androidx.compose.foundation.Canvas(
            modifier = Modifier
                .matchParentSize()
                .graphicsLayer { alpha = 0.45f },
        ) {
            sparkleData.forEach { (rx, ry, phase) ->
                val a = ((kotlin.math.sin((sparkleTime + phase).toDouble()) * 0.5 + 0.5)).toFloat()
                val s = 0.5f + a * 0.5f
                val cx = rx * size.width
                val cy = ry * size.height
                drawCircle(color = Color.White.copy(alpha = a * 0.65f), radius = 2.2f * s, center = androidx.compose.ui.geometry.Offset(cx, cy))
                drawLine(color = Color.White.copy(alpha = a * 0.4f), start = androidx.compose.ui.geometry.Offset(cx - 5f * s, cy), end = androidx.compose.ui.geometry.Offset(cx + 5f * s, cy), strokeWidth = 1f)
                drawLine(color = Color.White.copy(alpha = a * 0.4f), start = androidx.compose.ui.geometry.Offset(cx, cy - 5f * s), end = androidx.compose.ui.geometry.Offset(cx, cy + 5f * s), strokeWidth = 1f)
            }
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            // Left: Welcome text + name + stats
            Column(modifier = Modifier.weight(1f)) {
                // Welcome text
                Text(
                    text = stringResource(R.string.home_welcome_back),
                    style = KidsTextStyles.greeting.copy(
                        color = Color.White.copy(alpha = Opacity.TEXT_ON_HERO),
                    ),
                )
                Spacer(Modifier.height(2.dp))
                // Name (without emoji)
                Text(
                    text = stringResource(R.string.home_hi_name, playerState.playerName),
                    style = KidsTextStyles.heroName.copy(color = Color.White),
                )
                Spacer(Modifier.height(10.dp))
                // XP · Level — compact single row
                Row(horizontalArrangement = Arrangement.spacedBy(Spacing.LARGE.dp)) {
                    StatChip(icon = "⭐", label = stringResource(R.string.home_chip_xp, playerState.totalXp))
                    StatChip(icon = "🚀", label = stringResource(R.string.home_chip_level, playerState.level))
                }
                
                // ✅ NEW: XP Progress bar to next level
                Spacer(Modifier.height(8.dp))
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    // Progress bar
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(3.dp))
                            .background(Color.White.copy(alpha = 0.2f)),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(playerState.progressToNextLevel)
                                .height(6.dp)
                                .clip(RoundedCornerShape(3.dp))
                                .background(Color.White),
                        )
                    }
                    // XP to next level text
                    Text(
                        text = "${playerState.xpToNextLevel} XP to Level ${playerState.level + 1}",
                        style = KidsTextStyles.caption.copy(color = Color.White.copy(alpha = 0.7f)),
                    )
                }
            }
            
            // Right: Animated profile avatar with shimmer ring
            HomeProfileAvatar(playerState)
        }
    }
}

// ── Scoreboard Card ───────────────────────────────────────────────────────────

// ── Home Profile Avatar — Animated with shimmer ring ────────────────────────

@Composable
private fun HomeProfileAvatar(playerState: PlayerState) {
    val theme = LocalAppTheme.current

    // ── Avatar entrance animation ─────────────────────────────────────────────
    val avatarScale = remember { Animatable(0.5f) }
    val avatarAlpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        avatarAlpha.animateTo(1f, tween(400, easing = FastOutSlowInEasing))
        avatarScale.animateTo(
            1f,
            spring(dampingRatio = Spring.DampingRatioMediumBouncy, stiffness = Spring.StiffnessMedium),
        )
    }

    // ── Shimmer ring animation ────────────────────────────────────────────────
    val shimmerTransition = rememberInfiniteTransition(label = "homeAvatarShimmer")
    val shimmerAlpha by shimmerTransition.animateFloat(
        initialValue  = 0.4f,
        targetValue   = 1f,
        animationSpec = infiniteRepeatable(tween(1200), RepeatMode.Reverse),
        label         = "homeAvatarShimmerAlpha",
    )

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(70.dp)
            .graphicsLayer { alpha = avatarAlpha.value },
    ) {
        // Shimmer ring canvas
        androidx.compose.foundation.Canvas(modifier = Modifier.matchParentSize()) {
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
                style  = Stroke(width = 2.5f),
            )
        }

        // Avatar circle with emoji — NOT editable (read-only display)
        Box(
            modifier = Modifier
                .size(60.dp)
                .graphicsLayer { scaleX = avatarScale.value; scaleY = avatarScale.value }
                .clip(CircleShape)
                .border(2.dp, Color.White.copy(alpha = 0.55f), CircleShape)
                .background(theme.colors.bgCard),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = playerState.playerEmoji, fontSize = 32.sp)
        }
    }
}

// ── Stat chip — shared by HomeHeader ─────────────────────────────────────────

@Composable
private fun StatChip(icon: String, label: String) {
    Row(
        modifier = Modifier
            .clip(RoundedCornerShape(CornerRadius.CIRCLE.dp))
            .background(Color.White.copy(alpha = 0.20f))
            .padding(horizontal = ContentPadding.CHIP_HORIZONTAL.dp, vertical = ContentPadding.CHIP_VERTICAL.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
    ) {
        Text(text = icon, fontSize = EmojiSizes.TINY.sp)
        Text(
            text = label,
            style = KidsTextStyles.chipText.copy(color = Color.White),
        )
    }
}

// ── Chapter Shelf ─────────────────────────────────────────────────────────────

@Composable
private fun ChapterShelf(
    chapters: List<Chapter>,
    playerState: PlayerState,
    onChapterClick: (String) -> Unit,
) {
    val theme = LocalAppTheme.current
    
    // ✅ Log chapter data for debugging
    LaunchedEffect(chapters) {
        Logger.info("ChapterShelf", "📊 Received ${chapters.size} chapters")
        if (chapters.isNotEmpty()) {
            chapters.groupBy { it.subject }.forEach { (subject, subjectChapters) ->
                Logger.info("ChapterShelf", "  📚 $subject: ${subjectChapters.size} chapters")
            }
        } else {
            Logger.trackError("ChapterShelf", "⚠️ No chapters received!", null)
        }
    }
    
    // Group chapters by subject, preserving insertion order
    val grouped = chapters.groupBy { it.subject }
    
    // ✅ Validate grouping
    if (grouped.isEmpty()) {
        Logger.trackError("ChapterShelf", "⚠️ Grouping resulted in empty map!", null)
        return
    }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(bottom = 12.dp),
        ) {
            Text(text = "🪐", fontSize = EmojiSizes.SMALL.sp)
            Spacer(Modifier.size(Spacing.MEDIUM.dp))
            Text(
                text = stringResource(R.string.home_subjects),
                style = KidsTextStyles.sectionLabel.copy(color = theme.colors.textSecond),
            )
        }
        
        // ✅ Log before rendering
        Logger.info("ChapterShelf", "🎨 Rendering ${grouped.size} subject groups")
        
        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            grouped.entries.forEachIndexed { index, (subject, subjectChapters) ->
                Logger.info("ChapterShelf", "  🎨 Rendering subject: $subject (${subjectChapters.size} chapters)")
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
    val subjectMeta = SubjectColors.byName[subject]
    val icon = subjectMeta?.icon ?: "📚"
    val accentColor = subjectMeta?.color ?: theme.colors.accentPrimary

    // ✅ Log subject card rendering
    LaunchedEffect(subject) {
        Logger.info("SubjectCard", "🎨 Rendering SubjectCard for: $subject")
        if (subjectMeta == null) {
            Logger.trackError("SubjectCard", "⚠️ Subject '$subject' not found in SubjectColors.byName", null)
            Logger.info("SubjectCard", "Available subjects: ${SubjectColors.byName.keys.joinToString(", ")}")
        }
    }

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
                    Text(text = icon, fontSize = EmojiSizes.SUBJECT_ICON.sp)
                }

                Column(modifier = Modifier.weight(1f)) {
                    // Subject name — no badge here, no wrapping risk
                    Text(
                        text = subject,
                        style = KidsTextStyles.cardTitle.copy(color = theme.colors.textPrimary),
                    )
                    Spacer(Modifier.height(2.dp))
                    // Subtitle line: chapters · sets  [· ⚠️ X weak if any]
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(Spacing.MEDIUM.dp),
                    ) {
                        Text(
                            text = stringResource(R.string.home_chapters_sets, chapters.size, totalSets),
                            style = KidsTextStyles.cardSubtitle.copy(color = theme.colors.textSecond),
                        )
                        if (weakCount > 0) {
                            Text(
                                text = "•",
                                style = KidsTextStyles.cardSubtitle.copy(color = theme.colors.textSecond),
                            )
                            Text(
                                text = stringResource(R.string.home_weak_label, weakCount),
                                style = KidsTextStyles.cardSubtitle.copy(
                                    color      = SemanticColors.ERROR,
                                    fontWeight = FontWeight.Bold,
                                ),
                            )
                        }
                    }
                }

                // Arrow
                Text(
                    text = "›",
                    style = KidsTextStyles.sectionTitle.copy(color = accentColor),
                )
            }

            // Progress bar + label
            if (totalSets > 0) {
                val progress = completedSets.toFloat() / totalSets
                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(ProgressBarHeight.THIN.dp)
                            .clip(RoundedCornerShape(CornerRadius.SMALL.dp))
                            .background(theme.colors.bgSecondary),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth(progress)
                                .height(ProgressBarHeight.THIN.dp)
                                .clip(RoundedCornerShape(CornerRadius.SMALL.dp))
                                .background(accentColor),
                        )
                    }
                    Text(
                        text = if (completedSets == 0) stringResource(R.string.home_not_started)
                               else stringResource(R.string.home_progress_label, completedSets, totalSets, completedChapters),
                        style = KidsTextStyles.caption.copy(color = theme.colors.textSecond),
                    )
                }
            }
        }
    }
}

// ── Streak Card ───────────────────────────────────────────────────────────────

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
                    fontSize = EmojiSizes.CARD_ICON.sp,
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
                    horizontalArrangement = Arrangement.spacedBy(Spacing.SMALL.dp),
                ) {
                    Text(
                        text = "$streak",
                        style = KidsTextStyles.streakCount.copy(color = AnimationColors.STREAK_ORANGE),
                    )
                    Text(
                        text = stringResource(R.string.streak_day),
                        style = KidsTextStyles.streakLabel.copy(color = theme.colors.textSecond),
                        modifier = Modifier.padding(bottom = 2.dp),
                    )
                }
                Text(
                    text = label,
                    style = KidsTextStyles.streakLabel.copy(color = theme.colors.textSecond),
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
                    isDone  -> Modifier.background(Brush.linearGradient(listOf(AnimationColors.STREAK_ORANGE, AnimationColors.STREAK_AMBER)))
                    isToday -> Modifier
                        .background(AnimationColors.STREAK_ORANGE.copy(alpha = 0.12f))
                        .border(2.dp, AnimationColors.STREAK_ORANGE, CircleShape)
                    else    -> Modifier
                        .background(theme.colors.bgSecondary)
                        .border(1.5.dp, theme.colors.border, CircleShape)
                }),
        )
        Text(
            text = label,
            style = KidsTextStyles.dayDotLabel.copy(
                color = theme.colors.textSecond.copy(alpha = Opacity.SECONDARY),
            ),
        )
    }
}




// ── Daily Challenge Card ──────────────────────────────────────────────────────

@Composable
private fun DailyChallengeCard(
    dailyChallenge: com.nishaantech.mathwiz.data.model.DailyChallenge?,
    isCompleted: Boolean,
    onClick: () -> Unit,
) {
    val theme = LocalAppTheme.current

    // Card entrance animation
    val cardAlpha = remember { Animatable(0f) }
    val cardOffset = remember { Animatable(30f) }
    LaunchedEffect(Unit) {
        delay(200)
        cardAlpha.animateTo(1f, tween(300))
        cardOffset.animateTo(0f, tween(300, easing = FastOutSlowInEasing))
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
            .graphicsLayer {
                alpha = cardAlpha.value
                translationY = cardOffset.value
            }
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(20.dp))
                .clip(RoundedCornerShape(20.dp))
                .background(
                    Brush.horizontalGradient(
                        colors = listOf(
                            theme.colors.accentPrimary,
                            theme.colors.accentSecond,
                        )
                    )
                )
                .clickable(onClick = onClick)
                .padding(20.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Text(
                            text = "🎯",
                            fontSize = 24.sp,
                        )
                        Text(
                            text = "DAILY CHALLENGE",
                            style = KidsTextStyles.microLabel.copy(
                                color = Color.White.copy(alpha = 0.85f),
                                letterSpacing = 1.2.sp,
                            ),
                        )
                    }

                    Spacer(Modifier.height(8.dp))

                    if (dailyChallenge != null) {
                        Text(
                            text = "Today's Mixed Challenge",
                            style = KidsTextStyles.cardTitle.copy(
                                color = Color.White,
                            ),
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = "${dailyChallenge.questionCount} Questions • All Subjects",
                            style = KidsTextStyles.microLabel.copy(
                                color = Color.White.copy(alpha = 0.75f),
                            ),
                        )
                    } else {
                        Text(
                            text = "Loading today's challenge...",
                            style = KidsTextStyles.caption.copy(
                                color = Color.White.copy(alpha = 0.75f),
                            ),
                        )
                    }

                    Spacer(Modifier.height(12.dp))

                    // Status chip
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(12.dp))
                            .background(
                                if (isCompleted) Color(0xFF10B981) // Green
                                else Color.White.copy(alpha = 0.2f)
                            )
                            .padding(horizontal = 12.dp, vertical = 6.dp)
                    ) {
                        Text(
                            text = if (isCompleted) "✓ Completed" else "Start Challenge",
                            style = KidsTextStyles.microLabel.copy(
                                color = Color.White,
                                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold,
                            ),
                        )
                    }
                }
            }
        }
    }
}


// ── Loading Screen ────────────────────────────────────────────────────────────

@Composable
private fun LoadingScreen() {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Animated loading emoji
            val infiniteTransition = rememberInfiniteTransition(label = "loading")
            val rotation by infiniteTransition.animateFloat(
                initialValue = 0f,
                targetValue = 360f,
                animationSpec = infiniteRepeatable(
                    animation = tween(1000, easing = LinearEasing),
                    repeatMode = RepeatMode.Restart
                ),
                label = "loadingRotation"
            )
            
            Text(
                text = "🎯",
                fontSize = 64.sp,
                modifier = Modifier.graphicsLayer { rotationZ = rotation }
            )
            
            Text(
                text = "Loading...",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        }
    }
}

// ── Error Screen ──────────────────────────────────────────────────────────────

@Composable
private fun ErrorScreen(
    message: String,
    onRetry: () -> Unit,
) {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier.padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(20.dp),
        ) {
            Text(
                text = "😕",
                fontSize = 80.sp,
            )
            
            Text(
                text = "Oops!",
                style = KidsTextStyles.heroName.copy(color = theme.colors.textPrimary),
            )
            
            Text(
                text = message,
                style = KidsTextStyles.bodySecondary.copy(
                    color = theme.colors.textSecond,
                    textAlign = TextAlign.Center
                ),
            )
            
            Spacer(Modifier.height(8.dp))
            
            // Retry button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(4.dp, RoundedCornerShape(16.dp))
                    .clip(RoundedCornerShape(16.dp))
                    .background(theme.colors.accentPrimary)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onRetry
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "Try Again",
                    style = KidsTextStyles.buttonPrimary.copy(color = Color.White),
                )
            }
        }
    }
}
