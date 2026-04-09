package com.nishaantech.englishquest.ui.gameplay.games

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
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
import androidx.compose.ui.graphics.Color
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
import com.nishaantech.englishquest.ui.common.UiConstants
import com.nishaantech.englishquest.ui.theme.CoralRed
import com.nishaantech.englishquest.ui.theme.GrassGreen
import com.nishaantech.englishquest.ui.theme.SunshineYellow
import com.nishaantech.englishquest.ui.theme.TextDark
import kotlinx.coroutines.delay

private data class CardState(
    val id: Int,
    val text: String,
    val pairId: Int,
    val isFlipped: Boolean  = false,
    val isMatched: Boolean  = false,
    val isMismatch: Boolean = false      // brief red flash before flipping back
)

@Composable
fun MatchPairsGame(
    game: MiniGame.MatchPairs,
    onComplete: (stars: Int) -> Unit
) {
    // Build 8 cards from 4 pairs, shuffle once
    val initial = remember {
        game.pairs.flatMapIndexed { pairIdx, (left, right) ->
            listOf(
                CardState(id = pairIdx * 2,     text = left,  pairId = pairIdx),
                CardState(id = pairIdx * 2 + 1, text = right, pairId = pairIdx)
            )
        }.shuffled()
    }

    var cards      by remember { mutableStateOf(initial) }
    var firstId    by remember { mutableStateOf<Int?>(null) }
    var isChecking by remember { mutableStateOf(false) }
    var mismatches by remember { mutableIntStateOf(0) }

    val matchedCount = cards.count { it.isMatched }
    val totalPairs   = game.pairs.size

    // Sound: correct on each match, wrong on each mismatch
    LaunchedEffect(matchedCount) {
        if (matchedCount > 0) SoundManager.playCorrect()
    }
    LaunchedEffect(mismatches) {
        if (mismatches > 0) SoundManager.playWrong()
    }

    // When all pairs matched, compute stars and finish
    LaunchedEffect(matchedCount) {
        if (matchedCount < totalPairs * 2) return@LaunchedEffect
        delay(600)
        val stars = when {
            mismatches == 0 -> 3
            mismatches <= 2 -> 2
            else            -> 1
        }
        onComplete(stars)
    }

    fun onCardTap(card: CardState) {
        if (isChecking || card.isMatched || card.isFlipped) return

        val first = firstId
        if (first == null) {
            // First tap — flip and remember
            firstId = card.id
            cards   = cards.map { if (it.id == card.id) it.copy(isFlipped = true) else it }
            return
        }

        if (first == card.id) return   // same card tapped twice

        // Second tap — flip and check
        isChecking = true
        cards      = cards.map { if (it.id == card.id) it.copy(isFlipped = true) else it }

        val firstCard  = cards.first { it.id == first }
        val secondCard = card.copy(isFlipped = true)

        if (firstCard.pairId == secondCard.pairId) {
            // Match!
            cards   = cards.map { if (it.pairId == firstCard.pairId) it.copy(isMatched = true) else it }
            firstId    = null
            isChecking = false
        } else {
            // No match — flash red then flip back
            mismatches++
            cards = cards.map {
                if (it.id == first || it.id == secondCard.id) it.copy(isMismatch = true) else it
            }
        }
    }

    // Handle the mismatch flip-back with delay
    LaunchedEffect(mismatches) {
        val mismatchIds = cards.filter { it.isMismatch }.map { it.id }
        if (mismatchIds.isEmpty()) return@LaunchedEffect
        delay(UiConstants.Anim.FeedbackAutoAdvanceMs)
        cards = cards.map {
            if (it.id in mismatchIds) it.copy(isFlipped = false, isMismatch = false) else it
        }
        firstId    = null
        isChecking = false
    }

    Column(
        modifier            = Modifier.fillMaxSize().padding(horizontal = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(6.dp))

        // Prompt
        Text(
            text       = game.prompt,
            fontSize   = 20.sp,
            fontWeight = FontWeight.ExtraBold,
            color      = Color.White,
            textAlign  = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        // Stats row
        Row(
            modifier              = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text       = stringResource(R.string.match_pairs_matched, matchedCount, totalPairs * 2),
                fontSize   = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color      = GrassGreen
            )
            Text(
                text       = stringResource(R.string.match_pairs_mismatches, mismatches),
                fontSize   = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color      = if (mismatches > 0) CoralRed else Color.White.copy(0.5f)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Card grid — 4 columns, 2 rows
        LazyVerticalGrid(
            columns             = GridCells.Fixed(4),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalArrangement   = Arrangement.spacedBy(10.dp),
            modifier            = Modifier.fillMaxWidth()
        ) {
            items(cards, key = { it.id }) { card ->
                MatchCard(
                    card    = card,
                    onTap   = { onCardTap(card) }
                )
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        // Hint
        Text(
            text       = stringResource(R.string.match_pairs_hint),
            fontSize   = 14.sp,
            color      = Color.White.copy(0.55f),
            fontWeight = FontWeight.Medium,
            textAlign  = TextAlign.Center
        )
    }
}

@Composable
private fun MatchCard(card: CardState, onTap: () -> Unit) {
    val cd = if (card.isFlipped || card.isMatched) {
        stringResource(R.string.cd_match_card, card.text)
    } else {
        stringResource(R.string.cd_match_card_hidden)
    }
    val bgColor by animateColorAsState(
        targetValue = when {
            card.isMatched   -> GrassGreen
            card.isMismatch  -> CoralRed
            card.isFlipped   -> SunshineYellow
            else             -> Color(0xFF1E3A5F)
        },
        animationSpec = tween(UiConstants.Anim.CardColorMs), label = "cardBg_${card.id}"
    )
    val borderColor by animateColorAsState(
        targetValue = when {
            card.isMatched  -> GrassGreen
            card.isMismatch -> CoralRed
            card.isFlipped  -> SunshineYellow
            else            -> Color.White.copy(0.2f)
        },
        animationSpec = tween(UiConstants.Anim.CardColorMs), label = "cardBorder_${card.id}"
    )

    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .clip(RoundedCornerShape(16.dp))
            .background(bgColor)
            .border(2.dp, borderColor, RoundedCornerShape(16.dp))
            .semantics {
                contentDescription = cd
                role = Role.Button
            }
            .clickable(enabled = !card.isMatched, onClick = onTap),
        contentAlignment = Alignment.Center
    ) {
        Crossfade(targetState = card.isFlipped || card.isMatched, animationSpec = tween(250), label = "flip_${card.id}") { revealed ->
            if (revealed) {
                Text(
                    text       = card.text,
                    fontSize   = 13.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color      = if (card.isMatched) Color.White else TextDark,
                    textAlign  = TextAlign.Center,
                    modifier   = Modifier.padding(4.dp),
                    maxLines   = 2
                )
            } else {
                Text(stringResource(R.string.match_pairs_hidden), fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Color.White.copy(0.5f))
            }
        }
    }
}
