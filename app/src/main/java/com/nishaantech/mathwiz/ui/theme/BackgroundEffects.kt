package com.nishaantech.mathwiz.ui.theme

import androidx.compose.animation.core.*
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.sp
import androidx.compose.ui.zIndex
import kotlin.math.sin
import kotlin.random.Random

/**
 * StarFieldBackground - Twinkling stars for Space Galaxy theme
 * 40 randomly positioned white dots with pulsing opacity animation
 */
@Composable
fun StarFieldBackground() {
    val stars = remember {
        List(40) {
            Star(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                size = Random.nextFloat() * 2f + 1f,
                delay = Random.nextInt(2000)
            )
        }
    }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .zIndex(-1f)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            stars.forEachIndexed { index, star ->
                // Simple pulsing animation based on time
                val time = System.currentTimeMillis() / 2000f
                val phase = (time + (star.delay / 2000f)) % 1f
                val alpha = (sin(phase * Math.PI * 2) * 0.5 + 0.5).toFloat()
                
                drawCircle(
                    color = Color.White.copy(alpha = alpha * 0.8f),
                    radius = star.size,
                    center = Offset(
                        x = star.x * size.width,
                        y = star.y * size.height
                    )
                )
            }
        }
    }
}

private data class Star(
    val x: Float,
    val y: Float,
    val size: Float,
    val delay: Int
)

/**
 * LeafFieldBackground - Floating leaves for Jungle Explorer theme
 * 20 leaf emojis at random positions with gentle swaying rotation
 */
@Composable
fun LeafFieldBackground() {
    val leaves = remember {
        List(20) {
            Leaf(
                x = Random.nextFloat(),
                y = Random.nextFloat(),
                emoji = listOf("🍃", "🌿", "🍀").random(),
                delay = Random.nextInt(3000)
            )
        }
    }
    
    val textMeasurer = rememberTextMeasurer()
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .zIndex(-1f)
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            leaves.forEachIndexed { index, leaf ->
                // Simple swaying rotation based on time
                val time = System.currentTimeMillis() / 3000f
                val rotation = sin(time * Math.PI * 2).toFloat() * 15f
                
                val textLayoutResult = textMeasurer.measure(
                    text = leaf.emoji,
                    style = TextStyle(fontSize = 24.sp)
                )
                
                val position = Offset(
                    x = leaf.x * size.width,
                    y = leaf.y * size.height
                )
                
                rotate(
                    degrees = rotation,
                    pivot = position
                ) {
                    drawText(
                        textLayoutResult = textLayoutResult,
                        topLeft = position,
                        alpha = 0.3f
                    )
                }
            }
        }
    }
}

private data class Leaf(
    val x: Float,
    val y: Float,
    val emoji: String,
    val delay: Int
)


