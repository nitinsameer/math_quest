package com.nishaantech.mathwiz.ui.progress

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import android.app.Activity
import androidx.compose.foundation.LocalIndication
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.SideEffect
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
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
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.PlayerState
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily

@Composable
fun ProgressScreen(
    onChapterClick: (String) -> Unit,
    viewModel: ProgressViewModel = viewModel(
        factory = ProgressViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp,
        ),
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

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        item { ProgressHeader() }

        items(chapters, key = { it.id }) { chapter ->
            ProgressRow(
                chapter = chapter,
                playerState = playerState,
                onClick = { onChapterClick(chapter.id) },
                modifier = Modifier.padding(horizontal = 16.dp),
            )
            Spacer(Modifier.height(10.dp))
        }

        item { Spacer(Modifier.height(8.dp)) }
    }
}

// ── Header ────────────────────────────────────────────────────────────────────

@Composable
private fun ProgressHeader() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(start = 20.dp, end = 20.dp, top = 20.dp, bottom = 12.dp),
    ) {
        Text(
            text = "\uD83D\uDCCA My Progress",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 26.sp,
                color = MaterialTheme.colorScheme.onBackground,
            ),
        )
        Spacer(Modifier.height(2.dp))
        Text(
            text = "Track all 11 chapters",
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
            ),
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
) {
    val chapterColor = Color(chapter.colorHex)

    val chapterProgress = playerState.chapterProgress[chapter.id] ?: emptyList()
    val doneSets = chapterProgress.filter { it.done }
    val setsCompleted = doneSets.size
    val avgScore = if (setsCompleted > 0) doneSets.sumOf { it.bestScore } / setsCompleted else 0
    val pct = setsCompleted * 25

    val animatedFraction by animateFloatAsState(
        targetValue = setsCompleted / 4f,
        animationSpec = tween(600),
        label = "rowBar_${chapter.id}",
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(18.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(18.dp))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = LocalIndication.current,
                onClick = onClick,
            )
            .padding(horizontal = 16.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Icon
        Box(
            modifier = Modifier.width(44.dp),
            contentAlignment = Alignment.Center,
        ) {
            Text(text = chapter.icon, fontSize = 28.sp)
        }

        // Info column
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = chapter.name,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onBackground,
                ),
            )
            Spacer(Modifier.height(2.dp))
            Text(
                text = if (setsCompleted == 0) {
                    "Not started"
                } else {
                    "$setsCompleted/4 sets \u00B7 avg $avgScore%"
                },
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                ),
            )
            Spacer(Modifier.height(6.dp))
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(5.dp)
                    .clip(RoundedCornerShape(5.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
            ) {
                if (animatedFraction > 0f) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth(animatedFraction)
                            .fillMaxHeight()
                            .clip(RoundedCornerShape(5.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(chapterColor, chapterColor.copy(alpha = 0.6f))
                                )
                            ),
                    )
                }
            }
        }

        Spacer(Modifier.width(12.dp))

        // Percentage
        Text(
            text = "$pct%",
            modifier = Modifier.widthIn(min = 42.dp),
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 16.sp,
                color = chapterColor,
                textAlign = TextAlign.End,
            ),
        )
    }
}
