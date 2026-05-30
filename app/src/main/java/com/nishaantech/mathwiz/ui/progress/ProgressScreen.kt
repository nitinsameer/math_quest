package com.nishaantech.mathwiz.ui.progress

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import android.app.Activity
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import com.nishaantech.mathwiz.ui.theme.BottomNavClearance
import com.nishaantech.mathwiz.ui.theme.CornerRadius
import com.nishaantech.mathwiz.ui.theme.FontSizes
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LetterSpacing
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.ProgressBarHeight
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.Spacing
import com.nishaantech.mathwiz.util.Logger
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleDescription
import com.nishaantech.mathwiz.util.AccessibilityHelper.accessibleProgress
import kotlinx.coroutines.delay

@Composable
fun ProgressScreen(
    onChapterClick: (String) -> Unit,
    viewModel: ProgressViewModel = hiltViewModel()
) {
    val view = LocalView.current
    
    // ✅ Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("ProgressScreen")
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
    val chapters by viewModel.chapters.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    
    if (isLoading) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text(
                text = "Loading...",
                style = KidsTextStyles.bodyPrimary.copy(color = LocalAppTheme.current.colors.textSecond)
            )
        }
        return
    }
    
    val grouped = chapters.groupBy { it.subject }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .statusBarsPadding(),
    ) {
        // Sticky header
        ProgressHeader(chapters.size)

        // Scrollable content
        LazyColumn(
            modifier = Modifier.fillMaxSize()
        ) {
            grouped.forEach { (subject, subjectChapters) ->
                item {
                    Text(
                        text = subject.uppercase(),
                        modifier = Modifier.padding(start = 20.dp, end = 20.dp, top = 16.dp, bottom = 6.dp),
                        style = KidsTextStyles.sectionLabel.copy(color = LocalAppTheme.current.colors.textSecond),
                    )
                }
                itemsIndexed(subjectChapters, key = { _, ch -> ch.id }) { index, chapter ->
                    ProgressRow(
                        chapter = chapter,
                        playerState = playerState,
                        onClick = { onChapterClick(chapter.id) },
                        modifier = Modifier.padding(horizontal = 16.dp),
                        index = index,
                    )
                    Spacer(Modifier.height(10.dp))
                }
            }

            item { Spacer(Modifier.height(BottomNavClearance.SAFE.dp)) }
        }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun ProgressHeader(chapterCount: Int) {
    val theme = LocalAppTheme.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 12.dp),
    ) {
        Text(
            text = stringResource(R.string.progress_title),
            style = KidsTextStyles.screenTitle.copy(color = theme.colors.textPrimary),
        )
        Spacer(Modifier.height(Spacing.EXTRA_SMALL.dp))
        Text(
            text = stringResource(R.string.progress_track_chapters, chapterCount),
            style = KidsTextStyles.cardSubtitle.copy(color = theme.colors.textSecond),
        )
    }
}

// ── Progress Row ──────────────────────────────────────────────────────────────

@Composable
private fun ProgressRow(
    chapter: Chapter,
    playerState: PlayerState,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    index: Int = 0,
) {
    val theme = LocalAppTheme.current
    val chapterColor = Color(chapter.colorHex)

    val chapterProgress = playerState.chapterProgress[chapter.id] ?: emptyList()
    val doneSets = chapterProgress.filter { it.done }
    val setsCompleted = doneSets.size
    val avgScore = if (setsCompleted > 0) doneSets.sumOf { it.bestScore } / setsCompleted else 0
    val pct = setsCompleted * 25

    // Staggered slide-in from bottom
    val rowAlpha  = remember { Animatable(0f) }
    val rowOffset = remember { Animatable(30f) }
    LaunchedEffect(Unit) {
        delay((index * 60).toLong())
        rowAlpha.animateTo(1f, tween(280))
        rowOffset.animateTo(0f, tween(280, easing = FastOutSlowInEasing))
    }

    // Percentage count-up
    val animatedPct by animateIntAsState(
        targetValue = pct,
        animationSpec = tween(700, delayMillis = index * 60, easing = FastOutSlowInEasing),
        label = "pct_${chapter.id}",
    )

    val animatedFraction by animateFloatAsState(
        targetValue = setsCompleted / 4f,
        animationSpec = tween(600),
        label = "rowBar_${chapter.id}",
    )

    // Gold shimmer for 100% chapters
    val shimmerTransition = rememberInfiniteTransition(label = "shimmer_${chapter.id}")
    val shimmerAlpha by shimmerTransition.animateFloat(
        initialValue = 0.6f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "shimmerAlpha_${chapter.id}",
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .graphicsLayer { alpha = rowAlpha.value; translationY = rowOffset.value }
            .clip(RoundedCornerShape(18.dp))
            .background(theme.colors.bgCard)
            .border(2.dp, theme.colors.bgSecondary, RoundedCornerShape(18.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = LocalIndication.current,
                onClick = onClick,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Box(modifier = Modifier.width(44.dp), contentAlignment = Alignment.Center) {
            Text(text = chapter.icon, fontSize = 28.sp)
        }

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = chapter.name,
                style = KidsTextStyles.cardTitle.copy(color = theme.colors.textPrimary),
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = if (setsCompleted == 0) stringResource(R.string.progress_not_started)
                       else stringResource(R.string.progress_sets_avg, setsCompleted, avgScore),
                style = KidsTextStyles.progressSubtitle.copy(color = theme.colors.textSecond),
            )
            Spacer(Modifier.height(6.dp))
            Box(
                modifier = Modifier.fillMaxWidth().height(ProgressBarHeight.THIN.dp).clip(RoundedCornerShape(CornerRadius.SMALL.dp)).background(theme.colors.bgSecondary),
            ) {
                if (animatedFraction > 0f) {
                    val barBrush = if (pct == 100) {
                        Brush.horizontalGradient(listOf(
                            SemanticColors.ACCENT_GOLD.copy(alpha = shimmerAlpha),
                            chapterColor.copy(alpha = shimmerAlpha),
                        ))
                    } else {
                        Brush.horizontalGradient(listOf(chapterColor, chapterColor.copy(alpha = 0.6f)))
                    }
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedFraction)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(CornerRadius.SMALL.dp))
                            .background(barBrush),
                    )
                }
            }
        }

        Spacer(Modifier.width(12.dp))

        Text(
            text = "$animatedPct%",
            modifier = Modifier.widthIn(min = 42.dp),
            style = KidsTextStyles.bodySecondary.copy(
                color = if (pct == 100) SemanticColors.ACCENT_GOLD else chapterColor,
                textAlign = TextAlign.End,
            ),
        )
    }
}





