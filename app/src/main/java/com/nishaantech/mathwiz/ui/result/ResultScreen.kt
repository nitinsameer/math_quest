package com.nishaantech.mathwiz.ui.result

import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.withInfiniteAnimationFrameMillis
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.nishaantech.mathwiz.data.model.Badge
import com.nishaantech.mathwiz.ui.LocalPlayerViewModel
import kotlinx.coroutines.delay
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.platform.LocalView
import kotlin.random.Random
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.compose.material3.MaterialTheme
import com.nishaantech.mathwiz.data.SoundManager
import com.nishaantech.mathwiz.ui.theme.appGradient
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Purple

@Composable
fun ResultScreen(
    score: Int,
    correct: Int,
    total: Int,
    timedBonusXp: Int = 0,
    timedModeActive: Boolean = false,
    onReplay: () -> Unit,
    onBackToChapter: () -> Unit,
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    val stars = when {
        score >= 90 -> 3
        score >= 60 -> 2
        score >= 30 -> 1
        else        -> 0
    }

    val playerVm = LocalPlayerViewModel.current
    var currentBadge by remember { mutableStateOf<Badge?>(null) }
    LaunchedEffect(Unit) {
        if (score >= 50) SoundManager.playComplete()
        playerVm.badgeEvent.collect { badges ->
            badges.forEach { badge ->
                currentBadge = badge
                delay(3200)
                currentBadge = null
                delay(200)
            }
        }
    }

    val emoji = when {
        score >= 80 -> "\uD83C\uDF89"
        score >= 50 -> "\uD83D\uDE0A"
        else        -> "\uD83D\uDCAA"
    }
    val message = when {
        score >= 90 -> "Outstanding!"
        score >= 70 -> "Great job!"
        score >= 50 -> "Good effort!"
        else        -> "Keep practising!"
    }

    Box(Modifier.fillMaxSize()) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState()),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Spacer(Modifier.height(40.dp))

        // Emoji
        Text(text = emoji, fontSize = 80.sp)

        Spacer(Modifier.height(12.dp))

        // Message
        Text(
            text = message,
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize = 30.sp,
                color = MaterialTheme.colorScheme.onBackground,
                textAlign = TextAlign.Center,
            ),
        )

        Spacer(Modifier.height(24.dp))

        // Score card
        Box(
            modifier = Modifier
                .padding(horizontal = 32.dp)
                .fillMaxWidth()
                .shadow(8.dp, RoundedCornerShape(28.dp), spotColor = Purple.copy(alpha = 0.12f))
                .clip(RoundedCornerShape(28.dp))
                .background(MaterialTheme.colorScheme.surface)
                .padding(28.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {

                // Big score
                Text(
                    text = "$score%",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 72.sp,
                        color = Purple,
                    ),
                )
                Text(
                    text = "Score",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )

                Spacer(Modifier.height(16.dp))

                // Stars
                Text(
                    text = "\u2605".repeat(stars) + "\u2606".repeat(3 - stars),
                    style = TextStyle(fontSize = 32.sp, color = Color(0xFFF59E0B), letterSpacing = 4.sp),
                )

                Spacer(Modifier.height(16.dp))

                // Correct / Total row
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                ) {
                    StatChip(value = "$correct", label = "CORRECT", bg = Color(0xFFDCFCE7), color = Color(0xFF16A34A))
                    StatChip(value = "${total - correct}", label = "WRONG", bg = Color(0xFFFEE2E2), color = Color(0xFFDC2626))
                    StatChip(value = "$total", label = "TOTAL", bg = Color(0xFFEDE7FF), color = Purple)
                }
            }
        }

        if (timedModeActive && timedBonusXp > 0) {
            Spacer(Modifier.height(16.dp))
            BonusXpCard(
                bonusXp  = timedBonusXp,
                modifier = Modifier.padding(horizontal = 32.dp),
            )
        }

        Spacer(Modifier.height(32.dp))

        // Buttons
        Column(
            modifier = Modifier.padding(horizontal = 24.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // Replay — outlined
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .border(2.dp, Purple, RoundedCornerShape(16.dp))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onReplay,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "\uD83D\uDD04  Play Again",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = Purple),
                )
            }

            // Back to chapter — gradient
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .shadow(6.dp, RoundedCornerShape(16.dp), spotColor = Purple.copy(alpha = 0.3f))
                    .clip(RoundedCornerShape(16.dp))
                    .background(appGradient())
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = onBackToChapter,
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "\uD83D\uDCDA  Back to Chapter",
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = Color.White),
                )
            }
        }

        Spacer(Modifier.height(32.dp))
    }

    if (stars >= 2) ConfettiOverlay()

    AnimatedVisibility(
        visible = currentBadge != null,
        modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp),
        enter = slideInVertically(tween(380)) { it / 2 } + fadeIn(tween(380)),
        exit  = slideOutVertically(tween(280)) { it / 2 } + fadeOut(tween(200)),
    ) {
        currentBadge?.let { BadgeToastCard(it) }
    }
    } // Box
}

@Composable
private fun BadgeToastCard(badge: Badge) {
    Box(
        modifier = Modifier
            .padding(horizontal = 24.dp)
            .shadow(12.dp, RoundedCornerShape(24.dp), spotColor = Color(badge.colorHex).copy(alpha = 0.25f))
            .clip(RoundedCornerShape(24.dp))
            .background(MaterialTheme.colorScheme.surface)
            .border(2.dp, Color(badge.colorHex).copy(alpha = 0.4f), RoundedCornerShape(24.dp))
            .padding(horizontal = 24.dp, vertical = 16.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            Text(badge.icon, fontSize = 40.sp)
            Column {
                Text(
                    text = "BADGE UNLOCKED",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily, fontSize = 9.sp,
                        fontWeight = FontWeight.Black, color = Color(badge.colorHex),
                        letterSpacing = 1.sp,
                    ),
                )
                Text(
                    text = badge.name,
                    style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 18.sp, color = MaterialTheme.colorScheme.onBackground),
                )
                Text(
                    text = badge.desc,
                    style = TextStyle(
                        fontFamily = NunitoFontFamily, fontSize = 11.sp,
                        fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    ),
                )
            }
        }
    }
}

@Composable
private fun StatChip(value: String, label: String, bg: Color, color: Color) {
    Column(
        modifier = Modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .padding(horizontal = 16.dp, vertical = 10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = value,
            style = TextStyle(fontFamily = FredokaOneFontFamily, fontSize = 24.sp, color = color),
        )
        Text(
            text = label,
            style = TextStyle(
                fontFamily = NunitoFontFamily, fontSize = 9.sp,
                fontWeight = FontWeight.Black, color = Color(0xFF94A3B8),
                letterSpacing = 0.8.sp,
            ),
        )
    }
}

// ── Confetti ───────────────────────────────────────────────────────────────────

private data class ConfettiParticle(
    val startX: Float,
    val phaseY: Float,
    val speedY: Float,
    val driftX: Float,
    val rotSpeed: Float,
    val initRot: Float,
    val halfW: Float,
    val halfH: Float,
    val color: Color,
    val isRect: Boolean,
)

private val ConfettiColors = listOf(
    Color(0xFF7C3AED), Color(0xFFF97316), Color(0xFF22C55E),
    Color(0xFFF59E0B), Color(0xFFEC4899), Color(0xFF3B82F6),
    Color(0xFFFF6B6B), Color(0xFF4ECDC4),
)

@Composable
private fun ConfettiOverlay() {
    val particles = remember {
        val rng = Random(42)
        List(90) { i ->
            val sz = rng.nextFloat() * 10f + 7f
            ConfettiParticle(
                startX   = rng.nextFloat(),
                phaseY   = rng.nextFloat(),
                speedY   = rng.nextFloat() * 0.00035f + 0.00020f,
                driftX   = (rng.nextFloat() - 0.5f) * 0.00012f,
                rotSpeed = (rng.nextFloat() - 0.5f) * 0.30f,
                initRot  = rng.nextFloat() * 360f,
                halfW    = sz,
                halfH    = sz * 0.45f,
                color    = ConfettiColors[i % ConfettiColors.size],
                isRect   = rng.nextBoolean(),
            )
        }
    }

    var frameMs by remember { mutableStateOf(0L) }
    LaunchedEffect(Unit) {
        while (true) {
            withInfiniteAnimationFrameMillis { frameMs = it }
        }
    }

    val t = frameMs
    Canvas(modifier = Modifier.fillMaxSize()) {
        particles.forEach { p ->
            val rawY  = (p.phaseY + t * p.speedY) % 1.2f
            val yNorm = rawY - 0.1f
            val xNorm = ((p.startX + t * p.driftX) % 1f + 1f) % 1f
            val alpha = when {
                yNorm < 0.05f -> (yNorm + 0.1f) / 0.15f
                yNorm > 0.85f -> (1.1f - yNorm) / 0.25f
                else          -> 1f
            }.coerceIn(0f, 1f)
            if (alpha <= 0f) return@forEach

            withTransform({
                translate(xNorm * size.width, yNorm * size.height)
                rotate(p.initRot + t * p.rotSpeed)
            }) {
                val col = p.color.copy(alpha = alpha * 0.85f)
                if (p.isRect) {
                    drawRect(col, topLeft = Offset(-p.halfW, -p.halfH), size = Size(p.halfW * 2f, p.halfH * 2f))
                } else {
                    drawCircle(col, radius = p.halfH * 1.2f, center = Offset.Zero)
                }
            }
        }
    }
}
