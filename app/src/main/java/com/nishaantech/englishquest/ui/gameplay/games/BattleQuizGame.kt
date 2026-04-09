package com.nishaantech.englishquest.ui.gameplay.games

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.englishquest.R
import com.nishaantech.englishquest.data.SoundManager
import com.nishaantech.englishquest.model.MiniGame
import com.nishaantech.englishquest.ui.common.SparkleEffect
import com.nishaantech.englishquest.ui.common.shakeOnTrigger
import com.nishaantech.englishquest.ui.theme.CoralRed
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark
import kotlinx.coroutines.delay

private enum class BattleState { WAITING, HIT, MISS, DONE }

@Composable
fun BattleQuizGame(
    game: MiniGame.BattleQuiz,
    onComplete: (stars: Int) -> Unit
) {
    val maxHp         = game.rounds.size      // e.g. 3
    var currentRound  by remember { mutableIntStateOf(0) }
    var playerHp      by remember { mutableIntStateOf(maxHp) }
    var botHp         by remember { mutableIntStateOf(maxHp) }
    var correctCount  by remember { mutableIntStateOf(0) }
    var battleState   by remember { mutableStateOf(BattleState.WAITING) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }

    val round = game.rounds.getOrNull(currentRound)

    // Sound: correct on HIT, wrong on MISS
    LaunchedEffect(battleState) {
        when (battleState) {
            BattleState.HIT  -> SoundManager.playCorrect()
            BattleState.MISS -> SoundManager.playWrong()
            else             -> Unit
        }
    }

    // Auto-advance after HIT or MISS
    LaunchedEffect(battleState) {
        if (battleState != BattleState.HIT && battleState != BattleState.MISS) return@LaunchedEffect
        delay(1300)
        val nextRound = currentRound + 1
        if (nextRound >= game.rounds.size || playerHp == 0 || botHp == 0) {
            battleState = BattleState.DONE
        } else {
            currentRound   = nextRound
            selectedAnswer = null
            battleState    = BattleState.WAITING
        }
    }

    LaunchedEffect(battleState) {
        if (battleState != BattleState.DONE) return@LaunchedEffect
        delay(300)
        onComplete(correctCount)
    }

    val playerHpFraction by animateFloatAsState(
        targetValue   = playerHp.toFloat() / maxHp,
        animationSpec = tween(500), label = "playerHp"
    )
    val botHpFraction by animateFloatAsState(
        targetValue   = botHp.toFloat() / maxHp,
        animationSpec = tween(500), label = "botHp"
    )

    Box(modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp)) {
        Column(
            modifier            = Modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(8.dp))

            // HP bars row
            Row(
                modifier              = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment     = Alignment.CenterVertically
            ) {
                // Player
                Column(modifier = Modifier.weight(1f)) {
                    Text(stringResource(R.string.battle_you), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress      = { playerHpFraction },
                        modifier      = Modifier.fillMaxWidth().height(14.dp).clip(RoundedCornerShape(7.dp)),
                        color         = GrassGreen,
                        trackColor    = Color.White.copy(0.15f),
                        strokeCap     = StrokeCap.Round
                    )
                    Text("$playerHp / $maxHp ❤️", fontSize = 12.sp, color = Color.White.copy(0.7f))
                }

                // VS badge
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(SunshineYellow)
                        .padding(horizontal = 6.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(stringResource(R.string.battle_vs), fontSize = 14.sp, fontWeight = FontWeight.ExtraBold, color = TextDark)
                }

                // Bot
                Column(modifier = Modifier.weight(1f), horizontalAlignment = Alignment.End) {
                    Text(stringResource(R.string.battle_bot), fontSize = 13.sp, fontWeight = FontWeight.Bold, color = Color.White)
                    Spacer(modifier = Modifier.height(4.dp))
                    LinearProgressIndicator(
                        progress      = { botHpFraction },
                        modifier      = Modifier.fillMaxWidth().height(14.dp).clip(RoundedCornerShape(7.dp)),
                        color         = CoralRed,
                        trackColor    = Color.White.copy(0.15f),
                        strokeCap     = StrokeCap.Round
                    )
                    Text("$botHp / $maxHp 🛡️", fontSize = 12.sp, color = Color.White.copy(0.7f))
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Round indicator
            Text(
                text       = stringResource(R.string.battle_round, currentRound + 1, game.rounds.size),
                fontSize   = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color      = SunshineYellow
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Battle feedback flash
            val flashColor by animateColorAsState(
                targetValue = when (battleState) {
                    BattleState.HIT  -> GrassGreen.copy(0.25f)
                    BattleState.MISS -> CoralRed.copy(0.25f)
                    else             -> Color.Transparent
                },
                animationSpec = tween(200), label = "flash"
            )

            // Question card — shakes on MISS, sparkles on HIT
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shakeOnTrigger(trigger = battleState == BattleState.MISS)
                    .clip(RoundedCornerShape(24.dp))
                    .background(
                        Brush.linearGradient(
                            if (battleState == BattleState.DONE) listOf(Color(0xFF4A148C), Color(0xFF6A1B9A))
                            else listOf(Color(0xFF1A237E).copy(0.9f), Color(0xFF283593).copy(0.9f))
                        )
                    )
                    .border(2.dp, flashColor.takeIf { it != Color.Transparent } ?: Color.White.copy(0.2f), RoundedCornerShape(24.dp))
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                when (battleState) {
                    BattleState.HIT -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("⚔️", fontSize = 56.sp)
                        Text(stringResource(R.string.battle_hit), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = GrassGreen)
                        Text(stringResource(R.string.battle_hit_sub), fontSize = 15.sp, color = Color.White.copy(0.8f))
                    }
                    BattleState.MISS -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("💥", fontSize = 56.sp)
                        Text(stringResource(R.string.battle_ouch), fontSize = 32.sp, fontWeight = FontWeight.ExtraBold, color = CoralRed)
                        Text(stringResource(R.string.battle_ouch_sub), fontSize = 15.sp, color = Color.White.copy(0.8f))
                    }
                    BattleState.DONE -> Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (correctCount == maxHp) "🏆" else if (correctCount > 0) "⚔️" else "😵", fontSize = 56.sp)
                        Text(
                            text       = if (correctCount == maxHp) stringResource(R.string.battle_victory)
                            else if (correctCount > 0) stringResource(R.string.battle_good_fight)
                            else stringResource(R.string.battle_defeated),
                            fontSize   = 28.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color      = Color.White
                        )
                        Spacer(Modifier.height(6.dp))
                        Row(horizontalArrangement = Arrangement.Center) {
                            repeat(3) { i -> Text(if (i < correctCount) "⭐" else "☆", fontSize = 22.sp) }
                        }
                    }
                    BattleState.WAITING -> round?.let { r ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text("🧠", fontSize = 44.sp)
                            Spacer(Modifier.height(10.dp))
                            Text(
                                text       = r.question,
                                fontSize   = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color      = Color.White,
                                textAlign  = TextAlign.Center,
                                lineHeight = 28.sp
                            )
                        }
                    }
                }
                // Sparkle overlaid on the card via BoxScope — only plays while HIT is shown.
                // Re-enters composition each time battleState becomes HIT, so it plays fresh.
                SparkleEffect(trigger = battleState == BattleState.HIT)
            }

            Spacer(modifier = Modifier.height(20.dp))

            // Option buttons (only in WAITING state)
            if (battleState == BattleState.WAITING && round != null) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    round.options.forEach { option ->
                        val isSelected = option == selectedAnswer
                        val isCorrect  = option == round.answer
                        val isLocked   = selectedAnswer != null

                        val optionCd = stringResource(
                            R.string.cd_battle_option,
                            option,
                            if (isSelected) stringResource(R.string.cd_option_selected) else stringResource(R.string.cd_option_not_selected),
                            when {
                                !isLocked -> ""
                                isCorrect -> stringResource(R.string.cd_option_correct)
                                isSelected && !isCorrect -> stringResource(R.string.cd_option_incorrect)
                                else -> stringResource(R.string.cd_option_locked)
                            }
                        ).trim().trimEnd('.')

                        val btnColor by animateColorAsState(
                            targetValue = when {
                                selectedAnswer != null && isCorrect  -> GrassGreen
                                selectedAnswer != null && isSelected -> CoralRed
                                isSelected                           -> SunshineYellow
                                else                                 -> Color.White.copy(0.14f)
                            },
                            animationSpec = tween(250), label = "btn_$option"
                        )

                        // Press-bounce interaction
                        val optionInteraction = remember(option) { MutableInteractionSource() }
                        val isOptPressed      by optionInteraction.collectIsPressedAsState()
                        val optScale          by animateFloatAsState(
                            targetValue   = if (isOptPressed) 0.93f else 1f,
                            animationSpec = spring(Spring.DampingRatioMediumBouncy, Spring.StiffnessMedium),
                            label         = "optScale_$option"
                        )

                        Box(
                            modifier = Modifier
                                .scale(optScale)
                                .fillMaxWidth()
                                .height(62.dp)
                                .clip(RoundedCornerShape(16.dp))
                                .background(btnColor)
                                .border(
                                    2.dp,
                                    if (isSelected || (selectedAnswer != null && isCorrect)) Color.White.copy(0.6f) else Color.White.copy(0.2f),
                                    RoundedCornerShape(16.dp)
                                )
                                .semantics {
                                    contentDescription = optionCd
                                    role = Role.Button
                                }
                                .clickable(
                                    interactionSource = optionInteraction,
                                    indication        = null,
                                    enabled           = selectedAnswer == null
                                ) {
                                    selectedAnswer = option
                                    if (isCorrect) {
                                        correctCount++
                                        botHp = (botHp - 1).coerceAtLeast(0)
                                        battleState = BattleState.HIT
                                    } else {
                                        playerHp    = (playerHp - 1).coerceAtLeast(0)
                                        battleState = BattleState.MISS
                                    }
                                },
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text       = option,
                                fontSize   = 20.sp,
                                fontWeight = FontWeight.ExtraBold,
                                color      = Color.White  // always white; removed dead if/else
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}
