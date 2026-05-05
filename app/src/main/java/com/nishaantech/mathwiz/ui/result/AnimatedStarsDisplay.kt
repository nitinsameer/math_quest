package com.nishaantech.mathwiz.ui.result

import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Fill
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import kotlinx.coroutines.delay
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.PI

@Composable
fun AnimatedStarsDisplay(
    stars: Int,
    totalXp: Int,
    modifier: Modifier = Modifier
) {
    val theme = LocalAppTheme.current
    
    Column(
        modifier = modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        // 3 Big Beautiful Stars
        Row(
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(3) { index ->
                AnimatedStar(
                    isFilled = index < stars,
                    delay = index * 300L,
                    modifier = Modifier.size(100.dp)
                )
            }
        }

        Spacer(Modifier.height(32.dp))

        // XP Earned Display
        XpEarnedDisplay(totalXp = totalXp)
    }
}

@Composable
private fun AnimatedStar(
    isFilled: Boolean,
    delay: Long,
    modifier: Modifier = Modifier
) {
    val theme = LocalAppTheme.current
    
    // Animation values
    val scale = remember { Animatable(0f) }
    val fillProgress = remember { Animatable(0f) }
    
    LaunchedEffect(isFilled) {
        delay(delay)
        // Pop in animation
        scale.animateTo(
            targetValue = 1f,
            animationSpec = spring(
                dampingRatio = Spring.DampingRatioMediumBouncy,
                stiffness = Spring.StiffnessLow
            )
        )
        // Fill animation
        if (isFilled) {
            fillProgress.animateTo(
                targetValue = 1f,
                animationSpec = tween(800, easing = FastOutSlowInEasing)
            )
        }
    }
    
    Box(modifier = modifier, contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val centerX = size.width / 2
            val centerY = size.height / 2
            val radius = size.minDimension / 2.5f
            
            // Create star path
            val starPath = Path().apply {
                val points = 5
                val outerRadius = radius
                val innerRadius = radius * 0.4f
                
                for (i in 0 until points * 2) {
                    val angle = (i * PI / points - PI / 2).toFloat()
                    val r = if (i % 2 == 0) outerRadius else innerRadius
                    val x = centerX + r * cos(angle)
                    val y = centerY + r * sin(angle)
                    
                    if (i == 0) moveTo(x, y)
                    else lineTo(x, y)
                }
                close()
            }
            
            // Apply scale and draw
            scale(scale.value, Offset(centerX, centerY)) {
                // Draw shadow/glow
                if (isFilled) {
                    drawPath(
                        path = starPath,
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFFA500).copy(alpha = 0.3f),
                                Color.Transparent
                            ),
                            center = Offset(centerX, centerY),
                            radius = radius * 1.5f
                        )
                    )
                }
                
                // Draw filled portion (gradient fill)
                if (fillProgress.value > 0f) {
                    drawPath(
                        path = starPath,
                        brush = Brush.verticalGradient(
                            colors = listOf(
                                Color(0xFFFFD700), // Gold
                                Color(0xFFFFA500), // Orange
                            ),
                            startY = centerY - radius * (1 - fillProgress.value),
                            endY = centerY + radius
                        ),
                        style = Fill
                    )
                }
                
                // Draw outline
                drawPath(
                    path = starPath,
                    color = if (isFilled) Color(0xFFFFD700) else Color.Gray.copy(alpha = 0.3f),
                    style = Stroke(width = 4f)
                )
            }
        }
    }
}

@Composable
private fun XpEarnedDisplay(totalXp: Int) {
    val theme = LocalAppTheme.current
    
    // Animate XP count up
    val animatedXp by animateFloatAsState(
        targetValue = totalXp.toFloat(),
        animationSpec = tween(1500, delayMillis = 900, easing = FastOutSlowInEasing),
        label = "xpCountUp"
    )
    
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = "XP EARNED",
            style = KidsTextStyles.microLabel.copy(
                color = theme.colors.textSecond,
                letterSpacing = 1.5.sp
            )
        )
        
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(
                text = "⭐",
                fontSize = 32.sp
            )
            Text(
                text = "+${animatedXp.toInt()}",
                style = KidsTextStyles.heroName.copy(
                    color = Color(0xFFFFD700),
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}
