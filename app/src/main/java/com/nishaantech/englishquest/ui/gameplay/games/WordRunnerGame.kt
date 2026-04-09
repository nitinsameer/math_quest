package com.nishaantech.englishquest.ui.gameplay.games

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.MiniGame
import com.nishaantech.englishquest.ui.common.UiConstants
import com.nishaantech.englishquest.ui.theme.CoralRed
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark
import kotlinx.coroutines.delay

private enum class RunnerPhase { PLAYING, FEEDBACK, DONE }
private enum class FeedbackKind { GOOD_CATCH, BAD_CATCH, MISS, DODGE }

private const val WORD_DURATION_MS = UiConstants.WordRunner.WordDurationMs

@Composable
fun WordRunnerGame(
    game: MiniGame.WordRunner,
    onComplete: (stars: Int) -> Unit
) {
    val allWords  = remember { (game.correct + game.distractors).shuffled() }
    val totalWords = allWords.size

    var wordIndex    by remember { mutableIntStateOf(0) }
    var lives        by remember { mutableIntStateOf(3) }
    var caught       by remember { mutableIntStateOf(0) }          // correctly caught correct words
    var timerProgress by remember { mutableFloatStateOf(1f) }
    var phase        by remember { mutableStateOf(RunnerPhase.PLAYING) }
    var feedback     by remember { mutableStateOf<FeedbackKind?>(null) }

    val currentWord  = allWords.getOrNull(wordIndex) ?: ""
    val isCorrectWord = currentWord in game.correct

    // Countdown timer per word
    LaunchedEffect(wordIndex, phase) {
        if (phase != RunnerPhase.PLAYING) return@LaunchedEffect
        timerProgress = 1f
        val steps = 50
        val stepDelay = WORD_DURATION_MS / steps
        repeat(steps) {
            delay(stepDelay)
            timerProgress -= 1f / steps
        }
        // Time expired — treat as skip
        if (phase == RunnerPhase.PLAYING) {
            feedback = if (isCorrectWord) FeedbackKind.MISS else FeedbackKind.DODGE
            if (isCorrectWord) lives = (lives - 1).coerceAtLeast(0)
            phase = RunnerPhase.FEEDBACK
        }
    }

    // Auto-advance after feedback
    LaunchedEffect(phase) {
        if (phase != RunnerPhase.FEEDBACK) return@LaunchedEffect
        delay(UiConstants.Anim.FeedbackAutoAdvanceMs)
        val nextIndex = wordIndex + 1
        if (nextIndex >= totalWords || lives == 0) {
            phase = RunnerPhase.DONE
        } else {
            wordIndex = nextIndex
            feedback  = null
            phase     = RunnerPhase.PLAYING
        }
    }

    // Sound: play on feedback events
    LaunchedEffect(feedback) {
        when (feedback) {
            FeedbackKind.GOOD_CATCH -> SoundManager.playCorrect()
            FeedbackKind.BAD_CATCH,
            FeedbackKind.MISS       -> SoundManager.playWrong()
            else                    -> Unit
        }
    }

    // Game over → compute stars
    LaunchedEffect(phase) {
        if (phase != RunnerPhase.DONE) return@LaunchedEffect
        delay(200)
        val stars = when {
            caught == game.correct.size && lives == 3 -> 3
            caught == game.correct.size || lives >= 2  -> 2
            caught > 0                                 -> 1
            else                                       -> 0
        }
        onComplete(stars)
    }

    val animProgress by animateFloatAsState(
        targetValue   = timerProgress.coerceIn(0f, 1f),
        animationSpec = tween(100), label = "timer"
    )

    val timerColor = when {
        timerProgress > 0.5f -> GrassGreen
        timerProgress > 0.25f -> SunshineYellow
        else                  -> CoralRed
    }

    val feedbackBg by animateColorAsState(
        targetValue = when (feedback) {
            FeedbackKind.GOOD_CATCH -> GrassGreen.copy(0.35f)
            FeedbackKind.BAD_CATCH  -> CoralRed.copy(0.35f)
            FeedbackKind.MISS       -> CoralRed.copy(0.2f)
            FeedbackKind.DODGE      -> GrassGreen.copy(0.15f)
            null                    -> Color.Transparent
        },
        animationSpec = tween(200), label = "feedbackBg"
    )

    // Accessibility: announce feedback changes
    val feedbackAnnouncement = when (feedback) {
        FeedbackKind.GOOD_CATCH -> stringResource(R.string.announce_good_catch)
        FeedbackKind.BAD_CATCH  -> stringResource(R.string.announce_bad_catch)
        FeedbackKind.MISS       -> stringResource(R.string.announce_miss)
        FeedbackKind.DODGE      -> stringResource(R.string.announce_dodge)
        null                    -> ""
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(feedbackBg)
            .padding(horizontal = 20.dp)
    ) {
        // Live region node for screen readers
        if (feedbackAnnouncement.isNotBlank()) {
            Box(
                modifier = Modifier.semantics {
                    liveRegion = LiveRegionMode.Polite
                    contentDescription = feedbackAnnouncement
                }
            )
        }

        Column(
            modifier            = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // Prompt
            Text(
                text       = game.prompt,
                fontSize   = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color      = Color.White,
                textAlign  = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(16.dp))

            // Lives + caught
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                Row {
                    repeat(3) { i ->
                        Icon(
                            imageVector = if (i < lives) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                            contentDescription = null,
                            tint = if (i < lives) CoralRed else Color.White.copy(0.35f),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                }
                Text(
                    text       = stringResource(R.string.word_runner_caught_progress, caught, game.correct.size),
                    fontSize   = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color      = Color.White
                )
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Big word card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f)
                    .clip(RoundedCornerShape(32.dp))
                    .background(Brush.linearGradient(listOf(Color(0xFF1A237E).copy(0.95f), Color(0xFF283593).copy(0.95f))))
                    .border(2.5.dp, Color.White.copy(0.3f), RoundedCornerShape(32.dp)),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    when (feedback) {
                        FeedbackKind.GOOD_CATCH -> Text("✅", fontSize = 64.sp)
                        FeedbackKind.BAD_CATCH  -> Text("❌", fontSize = 64.sp)
                        FeedbackKind.MISS       -> Text("💨", fontSize = 64.sp)
                        FeedbackKind.DODGE      -> Text("😎", fontSize = 64.sp)
                        null -> {
                            Text(
                                text       = currentWord,
                                fontSize   = 42.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color      = Color.White,
                                textAlign  = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text  = stringResource(R.string.word_runner_word_progress, wordIndex + 1, totalWords),
                                fontSize = 14.sp,
                                color = Color.White.copy(0.55f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Countdown bar
            LinearProgressIndicator(
                progress      = { animProgress },
                modifier      = Modifier.fillMaxWidth().height(10.dp).clip(RoundedCornerShape(5.dp)),
                color         = timerColor,
                trackColor    = Color.White.copy(0.15f),
                strokeCap     = StrokeCap.Round
            )

            Spacer(modifier = Modifier.height(20.dp))

            // CATCH / SKIP buttons
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // SKIP
                val skipCd = stringResource(R.string.cd_word_runner_skip)
                val catchCd = stringResource(R.string.cd_word_runner_catch)

                Button(
                    onClick = {
                        if (phase != RunnerPhase.PLAYING) return@Button
                        feedback = if (isCorrectWord) FeedbackKind.MISS else FeedbackKind.DODGE
                        if (isCorrectWord) lives = (lives - 1).coerceAtLeast(0)
                        phase = RunnerPhase.FEEDBACK
                    },
                    enabled  = phase == RunnerPhase.PLAYING,
                    modifier = Modifier
                        .weight(1f)
                        .height(UiConstants.Buttons.RunnerActionHeight)
                        .semantics { contentDescription = skipCd },
                    shape    = RoundedCornerShape(34.dp),
                    colors   = ButtonDefaults.buttonColors(
                        containerColor         = Color.White.copy(0.2f),
                        contentColor           = Color.White,
                        disabledContainerColor = Color.White.copy(0.08f),
                        disabledContentColor   = Color.White.copy(0.3f)
                    )
                ) {
                    Text(stringResource(R.string.word_runner_skip), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.5.sp)
                }

                // CATCH
                Button(
                    onClick = {
                        if (phase != RunnerPhase.PLAYING) return@Button
                        if (isCorrectWord) {
                            caught++
                            feedback = FeedbackKind.GOOD_CATCH
                        } else {
                            lives    = (lives - 1).coerceAtLeast(0)
                            feedback = FeedbackKind.BAD_CATCH
                        }
                        phase = RunnerPhase.FEEDBACK
                    },
                    enabled  = phase == RunnerPhase.PLAYING,
                    modifier = Modifier
                        .weight(1f)
                        .height(UiConstants.Buttons.RunnerActionHeight)
                        .semantics { contentDescription = catchCd },
                    shape    = RoundedCornerShape(34.dp),
                    colors   = ButtonDefaults.buttonColors(
                        containerColor         = SunshineYellow,
                        contentColor           = TextDark,
                        disabledContainerColor = Color.White.copy(0.08f),
                        disabledContentColor   = Color.White.copy(0.3f)
                    )
                ) {
                    Text(stringResource(R.string.word_runner_catch), fontSize = 18.sp, fontWeight = FontWeight.ExtraBold, letterSpacing = 0.5.sp)
                }
            }

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}
