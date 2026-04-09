package com.nishaantech.englishquest.ui.gameplay.games

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.animateColorAsState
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.MiniGame
import com.nishaantech.englishquest.ui.common.UiConstants
import com.nishaantech.englishquest.ui.common.SparkleEffect
import com.nishaantech.englishquest.ui.common.shakeOnTrigger
import com.nishaantech.englishquest.ui.theme.CoralRed
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark

private enum class TapPhase { PLAYING, CHECKING }

@Composable
fun TapChooseGame(
    game: MiniGame.TapChoose,
    onComplete: (stars: Int) -> Unit
) {
    var selected by remember { mutableStateOf(emptySet<String>()) }
    var phase    by remember { mutableStateOf(TapPhase.PLAYING) }
    var stars    by remember { mutableStateOf(0) }

    // Sound: play correct / wrong once when answer is revealed
    LaunchedEffect(phase) {
        if (phase == TapPhase.CHECKING) {
            if (stars > 0) SoundManager.playCorrect() else SoundManager.playWrong()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(horizontal = 20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(8.dp))

        // Prompt card
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(28.dp))
                .background(Brush.linearGradient(listOf(Color(0xFF1A237E).copy(0.9f), Color(0xFF283593).copy(0.9f))))
                .border(2.dp, Color.White.copy(0.25f), RoundedCornerShape(28.dp))
                .padding(vertical = 24.dp, horizontal = 20.dp),
            contentAlignment = Alignment.Center
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("🧠", fontSize = 48.sp)
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text       = game.prompt,
                    fontSize   = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color      = Color.White,
                    textAlign  = TextAlign.Center,
                    lineHeight = 30.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Hint chip
        Row(
            verticalAlignment   = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
            modifier = Modifier
                .clip(RoundedCornerShape(20.dp))
                .background(Color.White.copy(0.12f))
                .padding(horizontal = 18.dp, vertical = 9.dp)
        ) {
            Text("👆", fontSize = 17.sp)
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text       = stringResource(R.string.tap_choose_hint),
                fontSize   = 15.sp,
                fontWeight = FontWeight.SemiBold,
                color      = Color.White.copy(0.9f)
            )
        }

        Spacer(modifier = Modifier.height(18.dp))

        // Options grid (safe for malformed content; renders up to 6 options as 2 columns)
        val options = game.options.take(6)
        val rows = options.chunked(2)
        Column(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.fillMaxWidth()) {
            rows.forEach { row ->
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    row.forEach { word ->
                        OptionTile(
                            word = word,
                            isSelected = word in selected,
                            phase = phase,
                            isCorrect = word in game.answers,
                            onToggle = { selected = selected.toggle(it) },
                            modifier = Modifier.weight(1f)
                        )
                    }
                    if (row.size == 1) Spacer(modifier = Modifier.weight(1f))
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        // Feedback banner
        if (phase == TapPhase.CHECKING) {
            TapFeedbackBanner(stars = stars)
            Spacer(modifier = Modifier.height(14.dp))
        }

        // Action button
        val btnInteraction = remember { MutableInteractionSource() }
        val isBtnPressed   by btnInteraction.collectIsPressedAsState()
        val btnScale       by animateFloatAsState(
            targetValue   = if (isBtnPressed) 0.93f else 1f,
            animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
            label         = "checkBtnScale"
        )
        Button(
            onClick = {
                when (phase) {
                    TapPhase.PLAYING -> {
                        stars = calculateStars(selected, game.answers)
                        phase = TapPhase.CHECKING
                    }
                    TapPhase.CHECKING -> onComplete(stars)
                }
            },
            enabled           = (phase == TapPhase.CHECKING) || (selected.isNotEmpty() && options.isNotEmpty()),
            interactionSource = btnInteraction,
            modifier          = Modifier.scale(btnScale).fillMaxWidth().height(UiConstants.Buttons.PrimaryHeight),
            shape    = RoundedCornerShape(33.dp),
            colors   = ButtonDefaults.buttonColors(
                containerColor         = if (phase == TapPhase.PLAYING) SunshineYellow else GrassGreen,
                contentColor           = if (phase == TapPhase.PLAYING) TextDark else Color.White,
                disabledContainerColor = Color.White.copy(0.15f),
                disabledContentColor   = Color.White.copy(0.35f)
            ),
            elevation = ButtonDefaults.buttonElevation(8.dp)
        ) {
            Text(
                text          = if (phase == TapPhase.PLAYING)
                    stringResource(R.string.action_check)
                else
                    stringResource(R.string.action_continue),
                fontSize      = 19.sp,
                fontWeight    = FontWeight.ExtraBold,
                letterSpacing = 1.sp
            )
        }

        Spacer(modifier = Modifier.height(22.dp))
    }
}

@Composable
private fun OptionTile(
    word: String,
    isSelected: Boolean,
    phase: TapPhase,
    isCorrect: Boolean,
    onToggle: (String) -> Unit,
    modifier: Modifier
) {
    val isChecking = phase == TapPhase.CHECKING

    // Colours
    val bgColor by animateColorAsState(
        targetValue = when {
            isChecking && isCorrect                -> GrassGreen
            isChecking && isSelected && !isCorrect -> CoralRed
            isSelected                             -> SunshineYellow
            else                                   -> Color.White.copy(0.1f)
        },
        animationSpec = tween(UiConstants.Anim.TileColorMs), label = "tileBg"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            isChecking && isCorrect                -> GrassGreen
            isChecking && isSelected && !isCorrect -> CoralRed
            isSelected                             -> SunshineYellow
            else                                   -> Color.White.copy(0.2f)
        },
        animationSpec = tween(UiConstants.Anim.TileColorMs), label = "tileBorder"
    )
    val textColor = when {
        isChecking && (isCorrect || (isSelected && !isCorrect)) -> Color.White
        isSelected                                              -> TextDark
        else                                                    -> Color.White
    }

    // Scale: selected swell + press squeeze
    val tileInteraction = remember { MutableInteractionSource() }
    val isTilePressed   by tileInteraction.collectIsPressedAsState()
    val selectedScale   by animateFloatAsState(
        targetValue   = if (isSelected && !isChecking) 1.06f else 1f,
        animationSpec = tween(140), label = "tileScale"
    )
    val pressScale by animateFloatAsState(
        targetValue   = if (isTilePressed && !isChecking) 0.93f else 1f,
        animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
        label         = "tilePress"
    )

    val cd = stringResource(
        R.string.cd_tap_choose_tile,
        word,
        if (isSelected) stringResource(R.string.cd_selected) else stringResource(R.string.cd_not_selected)
    )

    Box(
        modifier = modifier
            .shakeOnTrigger(trigger = isChecking && isSelected && !isCorrect)
            .scale(selectedScale * pressScale)
            .height(90.dp)
            .clip(RoundedCornerShape(24.dp))
            .background(bgColor)
            .border(3.dp, borderColor, RoundedCornerShape(24.dp))
            .semantics { contentDescription = cd }
            .clickable(
                interactionSource = tileInteraction,
                indication        = null,
                enabled           = !isChecking
            ) { onToggle(word) },
        contentAlignment = Alignment.Center
    ) {
        Text(word, fontSize = 22.sp, fontWeight = FontWeight.ExtraBold, color = textColor)

        // Correct answer sparkle burst
        SparkleEffect(trigger = isChecking && isCorrect)

        // Result badge (✓ / ✗)
        if (isChecking && (isCorrect || isSelected)) {
            Box(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(6.dp)
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(if (isCorrect) Color(0xFF1B5E20) else Color(0xFFB71C1C)),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = if (isCorrect) Icons.Filled.Check else Icons.Filled.Close,
                    contentDescription = null,
                    tint = Color.White,
                    modifier = Modifier.size(16.dp)
                )
            }
        }
    }
}

@Composable
private fun TapFeedbackBanner(stars: Int) {
    val isCorrect = stars > 0
    val headline  = when (stars) {
        3 -> stringResource(R.string.tap_choose_feedback_3_title)
        2 -> stringResource(R.string.tap_choose_feedback_2_title)
        1 -> stringResource(R.string.tap_choose_feedback_1_title)
        else -> stringResource(R.string.tap_choose_feedback_0_title)
    }
    val subtext   = when (stars) {
        3 -> stringResource(R.string.tap_choose_feedback_3_sub)
        2 -> stringResource(R.string.tap_choose_feedback_2_sub)
        1 -> stringResource(R.string.tap_choose_feedback_1_sub)
        else -> stringResource(R.string.tap_choose_feedback_0_sub)
    }
    val gradient  = if (isCorrect) listOf(Color(0xFF1B5E20), Color(0xFF388E3C)) else listOf(Color(0xFFB71C1C), Color(0xFFE53935))

    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    AnimatedVisibility(
        visible = visible,
        enter   = slideInVertically(spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium)) { it } + fadeIn(tween(200))
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(24.dp))
                .background(Brush.linearGradient(gradient))
                .border(2.dp, Color.White.copy(0.35f), RoundedCornerShape(24.dp))
                .padding(horizontal = 20.dp, vertical = 16.dp)
        ) {
            Column(
                modifier              = Modifier.fillMaxWidth(),
                horizontalAlignment   = Alignment.CenterHorizontally,
                verticalArrangement   = Arrangement.spacedBy(5.dp)
            ) {
                Text(headline, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color.White, textAlign = TextAlign.Center)
                Text(subtext,  fontSize = 15.sp, fontWeight = FontWeight.Medium,    color = Color.White.copy(0.82f), textAlign = TextAlign.Center)
                Spacer(Modifier.height(2.dp))
                Row(horizontalArrangement = Arrangement.Center) {
                    repeat(3) { i -> Text(if (i < stars) "⭐" else "☆", fontSize = 22.sp) }
                }
            }
        }
    }
}

private fun calculateStars(selected: Set<String>, correct: Set<String>): Int {
    val correctPicked = selected.intersect(correct).size
    val wrongPicked   = (selected - correct).size
    return when {
        correctPicked == correct.size && wrongPicked == 0 -> 3
        correctPicked == correct.size                     -> 2
        correctPicked > 0                                 -> 1
        else                                              -> 0
    }
}

private fun Set<String>.toggle(item: String) = if (item in this) this - item else this + item
