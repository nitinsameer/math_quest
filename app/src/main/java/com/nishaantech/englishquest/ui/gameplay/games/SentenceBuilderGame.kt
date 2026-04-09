package com.nishaantech.englishquest.ui.gameplay.games

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.MiniGame
import com.nishaantech.englishquest.ui.common.UiConstants
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark
import kotlin.math.abs

private enum class BuildPhase { PLAYING, CHECKING }

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SentenceBuilderGame(
    game: MiniGame.SentenceBuilder,
    onComplete: (stars: Int) -> Unit
) {
    // Shuffle once when the game loads
    val shuffled = remember { game.sentence.shuffled() }

    var bank    by remember { mutableStateOf(shuffled) }        // words not yet placed
    var built   by remember { mutableStateOf(emptyList<String>()) }  // placed in order
    var phase   by remember { mutableStateOf(BuildPhase.PLAYING) }
    var stars   by remember { mutableStateOf(0) }

    // Sound: play correct / wrong once when answer is revealed
    LaunchedEffect(phase) {
        if (phase == BuildPhase.CHECKING) {
            if (stars > 0) SoundManager.playCorrect() else SoundManager.playWrong()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 18.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        // Prompt card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF1A237E).copy(0.9f), Color(0xFF4A148C).copy(0.9f))))
                .border(2.dp, Color.White.copy(0.25f), RoundedCornerShape(24.dp))
                .padding(vertical = 18.dp, horizontal = 18.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🧩", fontSize = 40.sp)
                Spacer(modifier = Modifier.height(8.dp))
                Text(game.prompt, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, textAlign = TextAlign.Center)
            }
        }

        Spacer(modifier = Modifier.height(14.dp))

        // Built sentence area
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Color.White.copy(0.1f))
                .border(1.5.dp, Color.White.copy(0.3f), RoundedCornerShape(18.dp))
                .padding(12.dp)
        ) {
            if (built.isEmpty()) {
                Text(
                    text       = stringResource(R.string.sentence_builder_placeholder),
                    fontSize   = 14.sp,
                    color      = Color.White.copy(0.5f),
                    fontWeight = FontWeight.Medium,
                    modifier   = Modifier.align(Alignment.Center),
                    textAlign  = TextAlign.Center
                )
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalArrangement   = Arrangement.spacedBy(6.dp)
                ) {
                    built.forEach { word ->
                        WordChip(
                            word     = word,
                            isPlaced = true,
                            enabled  = phase == BuildPhase.PLAYING,
                            onClick  = {
                                built = built - word
                                bank  = bank + word
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Text(
            text       = stringResource(R.string.sentence_builder_remove_hint),
            fontSize   = 12.sp,
            color      = Color.White.copy(0.5f),
            fontWeight = FontWeight.Normal
        )

        Spacer(modifier = Modifier.height(14.dp))

        // Word bank label
        Text(stringResource(R.string.sentence_builder_word_bank), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = SunshineYellow)
        Spacer(modifier = Modifier.height(8.dp))

        // Word bank chips
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(18.dp))
                .background(Color.White.copy(0.07f))
                .border(1.dp, Color.White.copy(0.18f), RoundedCornerShape(18.dp))
                .padding(12.dp)
        ) {
            if (bank.isEmpty()) {
                Text(
                    stringResource(R.string.sentence_builder_all_words_placed),
                    fontSize = 14.sp,
                    color = GrassGreen,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.align(Alignment.Center)
                )
            } else {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement   = Arrangement.spacedBy(8.dp)
                ) {
                    bank.forEach { word ->
                        WordChip(
                            word     = word,
                            isPlaced = false,
                            enabled  = phase == BuildPhase.PLAYING,
                            onClick  = {
                                bank  = bank - word
                                built = built + word
                            }
                        )
                    }
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Feedback
        if (phase == BuildPhase.CHECKING) {
            BuildFeedbackBanner(stars = stars, correct = game.sentence, built = built)
            Spacer(modifier = Modifier.height(12.dp))
        }

        // Action button with press-bounce
        val btnInteraction = remember { MutableInteractionSource() }
        val isBtnPressed   by btnInteraction.collectIsPressedAsState()
        val btnScale       by animateFloatAsState(
            targetValue   = if (isBtnPressed) 0.93f else 1f,
            animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
            label         = "buildBtnScale"
        )
        Button(
            onClick = {
                when (phase) {
                    BuildPhase.PLAYING -> {
                        stars = scoreSentence(built, game.sentence)
                        phase = BuildPhase.CHECKING
                    }
                    BuildPhase.CHECKING -> onComplete(stars)
                }
            },
            enabled           = phase == BuildPhase.CHECKING || built.isNotEmpty(),
            interactionSource = btnInteraction,
            modifier          = Modifier.scale(btnScale).fillMaxWidth().height(UiConstants.Buttons.PrimaryHeight),
            shape    = RoundedCornerShape(32.dp),
            colors   = ButtonDefaults.buttonColors(
                containerColor         = if (phase == BuildPhase.PLAYING) SunshineYellow else GrassGreen,
                contentColor           = if (phase == BuildPhase.PLAYING) TextDark else Color.White,
                disabledContainerColor = Color.White.copy(0.15f),
                disabledContentColor   = Color.White.copy(0.35f)
            ),
            elevation = ButtonDefaults.buttonElevation(8.dp)
        ) {
            Text(
                text          = if (phase == BuildPhase.PLAYING)
                    stringResource(R.string.action_check)
                else
                    stringResource(R.string.action_continue),
                fontSize      = 18.sp,
                fontWeight    = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(20.dp))
    }
}

@Composable
private fun WordChip(
    word: String,
    isPlaced: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val cd = stringResource(
        R.string.cd_sentence_chip,
        word,
        if (isPlaced) stringResource(R.string.cd_sentence_chip_in_sentence) else stringResource(R.string.cd_sentence_chip_in_bank),
        if (isPlaced) stringResource(R.string.cd_sentence_chip_action_remove) else stringResource(R.string.cd_sentence_chip_action_add)
    )
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(if (isPlaced) SunshineYellow.copy(0.85f) else Color.White.copy(0.18f))
            .border(2.dp, if (isPlaced) SunshineYellow else Color.White.copy(0.35f), RoundedCornerShape(14.dp))
            .semantics { contentDescription = cd }
            .clickable(enabled = enabled, onClick = onClick)
            .padding(horizontal = 14.dp, vertical = 9.dp)
            .widthIn(min = 36.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text       = word,
            fontSize   = 16.sp,
            fontWeight = FontWeight.Bold,
            color      = if (isPlaced) TextDark else Color.White
        )
    }
}

@Composable
private fun BuildFeedbackBanner(stars: Int, correct: List<String>, built: List<String>) {
    val headline = when (stars) {
        3 -> stringResource(R.string.sentence_builder_feedback_3_title)
        2 -> stringResource(R.string.sentence_builder_feedback_2_title)
        1 -> stringResource(R.string.sentence_builder_feedback_1_title)
        else -> stringResource(R.string.sentence_builder_feedback_0_title)
    }
    val subtext  = "\"${correct.joinToString(" ")}\""
    val gradient = when {
        stars == 3 -> listOf(Color(0xFF1B5E20), Color(0xFF388E3C))
        stars > 0  -> listOf(Color(0xFF0D47A1), Color(0xFF1565C0))
        else       -> listOf(Color(0xFFB71C1C), Color(0xFFE53935))
    }

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter   = slideInVertically(spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium)) { it } + fadeIn(tween(200))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(20.dp))
                .background(Brush.linearGradient(gradient))
                .border(2.dp, Color.White.copy(0.3f), RoundedCornerShape(20.dp))
                .padding(14.dp)
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                Text(headline, fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, textAlign = TextAlign.Center)
                Spacer(Modifier.height(4.dp))
                Text(subtext, fontSize = 13.sp, color = Color.White.copy(0.8f), textAlign = TextAlign.Center)
                Spacer(Modifier.height(6.dp))
                Row(horizontalArrangement = Arrangement.Center) {
                    repeat(3) { i -> Text(if (i < stars) "⭐" else "☆", fontSize = 22.sp) }
                }
            }
        }
    }
}

private fun scoreSentence(built: List<String>, correct: List<String>): Int {
    if (built.isEmpty()) return 0
    val matches  = built.zip(correct).count { (a, b) -> a == b }
    val penalty  = abs(built.size - correct.size)
    val wrong    = (correct.size - matches) + penalty
    return when {
        wrong == 0 -> 3
        wrong <= 1 -> 2
        matches > 0 -> 1
        else        -> 0
    }
}
