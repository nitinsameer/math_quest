package com.nishaantech.mathwiz.ui.quiz

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily

@Composable
fun TimerArc(
    timeLeft: Int,
    totalTime: Int = 30,
    modifier: Modifier = Modifier,
) {
    val fraction = (timeLeft.toFloat() / totalTime.toFloat()).coerceIn(0f, 1f)

    val arcColor by animateColorAsState(
        targetValue = when {
            timeLeft > 15 -> Color(0xFF6C35DE)
            timeLeft > 8  -> Color(0xFFF59E0B)
            else          -> Color(0xFFEF4444)
        },
        animationSpec = tween(300),
        label = "arcColor",
    )

    val scale by animateFloatAsState(
        targetValue = if (timeLeft in 1..7 && timeLeft % 2 == 0) 1.15f else 1f,
        animationSpec = spring(stiffness = Spring.StiffnessHigh),
        label = "arcScale",
    )

    Box(
        modifier = modifier.size(52.dp),
        contentAlignment = Alignment.Center,
    ) {
        Canvas(modifier = Modifier.fillMaxSize()) {
            val strokeWidth = 4.dp.toPx()
            val radius = (size.minDimension - strokeWidth) / 2f
            val center = Offset(size.width / 2f, size.height / 2f)

            drawCircle(
                color = Color(0xFFEDE7FF),
                radius = radius,
                style = Stroke(strokeWidth),
            )

            if (fraction > 0f) {
                drawArc(
                    color      = arcColor,
                    startAngle = -90f,
                    sweepAngle = 360f * fraction,
                    useCenter  = false,
                    style      = Stroke(strokeWidth, cap = StrokeCap.Round),
                    topLeft    = Offset(center.x - radius, center.y - radius),
                    size       = Size(radius * 2f, radius * 2f),
                )
            }
        }

        Text(
            text = timeLeft.toString(),
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,
                fontSize   = 15.sp,
                color      = arcColor,
            ),
            modifier = Modifier.scale(scale),
        )
    }
}


