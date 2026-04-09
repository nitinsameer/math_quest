package com.nishaantech.englishquest.ui.common

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.math.cos
import kotlin.math.sin
import kotlin.random.Random

// ── Shake modifier ────────────────────────────────────────────────────────────

/**
 * Horizontally shakes the composable once each time [trigger] flips to true.
 * Attach before other layout modifiers so the shake does not affect siblings.
 */
@Composable
fun Modifier.shakeOnTrigger(trigger: Boolean): Modifier {
    val offsetX = remember { Animatable(0f) }
    LaunchedEffect(trigger) {
        if (!trigger) return@LaunchedEffect
        for (target in listOf(14f, -14f, 10f, -10f, 6f, -6f, 0f)) {
            offsetX.animateTo(target, tween(55, easing = LinearEasing))
        }
    }
    return this.offset(x = offsetX.value.dp)
}

// ── Sparkle effect ────────────────────────────────────────────────────────────

/**
 * Eight colored dots that radiate outward from the center once [trigger] becomes true.
 *
 * Declared as a [BoxScope] extension so it can use [Modifier.matchParentSize], which
 * correctly overlays the parent Box without disturbing sibling measurements.
 * Call it as the last child inside a `Box { }` block.
 */
@Composable
fun BoxScope.SparkleEffect(trigger: Boolean) {
    val progress = remember { Animatable(0f) }
    val alpha    = remember { Animatable(0f) }

    LaunchedEffect(trigger) {
        if (!trigger) return@LaunchedEffect
        progress.snapTo(0f)
        alpha.snapTo(1f)
        launch { progress.animateTo(1f, tween(480)) }
        delay(180)
        alpha.animateTo(0f, tween(300))
    }

    val sparkColors = listOf(
        Color(0xFFFFD600), Color(0xFF66BB6A), Color(0xFF29B6F6), Color.White,
        Color(0xFFFFD600), Color(0xFF66BB6A), Color(0xFF29B6F6), Color.White
    )

    // matchParentSize() fills exactly the parent Box without affecting its size measurement.
    Box(
        modifier         = Modifier.matchParentSize(),
        contentAlignment = Alignment.Center
    ) {
        sparkColors.forEachIndexed { i, color ->
            val rad  = Math.toRadians(i * 45.0)
            val dist = progress.value * 44f
            val x    = (cos(rad) * dist).toFloat()
            val y    = (sin(rad) * dist).toFloat()
            Box(
                modifier = Modifier
                    .size(8.dp)
                    .offset(x = x.dp, y = y.dp)
                    .alpha(alpha.value)
                    .clip(CircleShape)
                    .background(color)
            )
        }
    }
}

// ── Floating coins ────────────────────────────────────────────────────────────

/**
 * Floating 🪙 coins that rise up and fade away.
 * Intended for the Result screen when coins are earned.
 */
@Composable
fun FloatingCoinsLayer(coinsEarned: Int) {
    if (coinsEarned <= 0) return
    val count = (coinsEarned / 5 + 2).coerceAtMost(8)
    val coins = remember(coinsEarned) {
        List(count) {
            Triple(
                Random.nextFloat() * 0.72f + 0.1f,          // x fraction of screen width
                (Random.nextFloat() * 500f + 700f).toInt(), // duration ms
                Random.nextInt(0, 1000)                     // start delay ms
            )
        }
    }
    Box(modifier = Modifier.fillMaxSize()) {
        coins.forEach { (x, dur, del) -> FloatingCoin(x, dur, del) }
    }
}

@Composable
private fun FloatingCoin(xFraction: Float, durationMs: Int, delayMs: Int) {
    val y     = remember { Animatable(0.82f) }
    val alpha = remember { Animatable(0f) }
    LaunchedEffect(Unit) {
        delay(delayMs.toLong())
        launch { y.animateTo(0.08f, tween(durationMs, easing = LinearEasing)) }
        launch {
            alpha.animateTo(1f, tween(200))
            delay((durationMs - 500L).coerceAtLeast(100))
            alpha.animateTo(0f, tween(500))
        }
    }
    Box(
        modifier = Modifier
            .fillMaxSize()
            .offset(x = (xFraction * 360).dp, y = (y.value * 820).dp)
    ) {
        Text("🪙", fontSize = 22.sp, modifier = Modifier.alpha(alpha.value))
    }
}

// ── Celebration burst ─────────────────────────────────────────────────────────

/**
 * A radial glow that expands from the screen center and fades on level completion.
 * Shown for any result with stars ≥ 1; colour changes with performance.
 */
@Composable
fun CelebrationBurstLayer(stars: Int) {
    if (stars <= 0) return
    val scale = remember { Animatable(0.1f) }
    val alpha = remember { Animatable(0.85f) }
    LaunchedEffect(Unit) {
        launch { scale.animateTo(3.6f, tween(720)) }
        launch {
            delay(80)
            alpha.animateTo(0f, tween(640))
        }
    }
    val burstColor = when (stars) {
        3    -> Color(0xFFFFD600)
        2    -> Color(0xFF29B6F6)
        else -> Color(0xFF66BB6A)
    }
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Box(
            modifier = Modifier
                .size(160.dp)
                .scale(scale.value)
                .alpha(alpha.value)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        listOf(Color.White.copy(0.95f), burstColor.copy(0.5f), Color.Transparent)
                    )
                )
        )
    }
}
