package com.nishaantech.mathwiz.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import kotlinx.coroutines.delay

/**
 * Level Up Celebration Dialog
 * 
 * Shows an animated celebration when player levels up
 * - Theme-aware colors
 * - Animated star badge
 * - Confetti-like sparkles
 * - Ribbon banner
 */
@Composable
fun LevelUpDialog(
    level: Int,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    // Auto-dismiss after 3 seconds
    LaunchedEffect(Unit) {
        delay(3000)
        onDismiss()
    }

    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(
            dismissOnBackPress = true,
            dismissOnClickOutside = true,
            usePlatformDefaultWidth = false
        )
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.7f)),
            contentAlignment = Alignment.Center
        ) {
            LevelUpContent(level = level)
        }
    }
}

@Composable
private fun LevelUpContent(level: Int) {
    val infiniteTransition = rememberInfiniteTransition(label = "infinite")
    
    // Rotating rays animation
    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f,
        targetValue = 360f,
        animationSpec = infiniteRepeatable(
            animation = tween(20000, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "rotation"
    )

    // Pulsing scale animation
    val scale by infiniteTransition.animateFloat(
        initialValue = 0.95f,
        targetValue = 1.05f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "scale"
    )

    // Entry animation
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        visible = true
    }

    val entryScale by animateFloatAsState(
        targetValue = if (visible) 1f else 0.3f,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "entry"
    )

    val entryAlpha by animateFloatAsState(
        targetValue = if (visible) 1f else 0f,
        animationSpec = tween(300),
        label = "alpha"
    )

    Box(
        modifier = Modifier
            .scale(entryScale)
            .alpha(entryAlpha),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            // Rotating rays background
            Box(
                modifier = Modifier
                    .size(300.dp)
                    .rotate(rotation),
                contentAlignment = Alignment.Center
            ) {
                RaysBackground()
            }

            // Main content on top of rays
            Box(
                modifier = Modifier.offset(y = (-150).dp),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    // "LEVEL UP!" ribbon banner
                    RibbonBanner()

                    Spacer(modifier = Modifier.height(8.dp))

                    // Star badge with level number
                    Box(
                        modifier = Modifier.scale(scale),
                        contentAlignment = Alignment.Center
                    ) {
                        StarBadge(level = level)
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // "CONGRATULATIONS!" text
                    Text(
                        text = "CONGRATULATIONS!",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = Color(0xFFFFD700), // Gold
                        style = MaterialTheme.typography.headlineLarge.copy(
                            shadow = androidx.compose.ui.graphics.Shadow(
                                color = Color.Black.copy(alpha = 0.5f),
                                offset = androidx.compose.ui.geometry.Offset(2f, 2f),
                                blurRadius = 4f
                            )
                        )
                    )
                }
            }
        }
    }
}

@Composable
private fun RibbonBanner() {
    Box(
        modifier = Modifier
            .width(400.dp)
            .height(80.dp)
            .background(
                brush = Brush.horizontalGradient(
                    colors = listOf(
                        Color(0xFF9C27B0), // Purple
                        Color(0xFF7B1FA2),
                        Color(0xFF9C27B0)
                    )
                ),
                shape = RoundedCornerShape(8.dp)
            ),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "LEVEL UP!",
            fontSize = 48.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFFFFEB3B), // Yellow
            letterSpacing = 4.sp,
            style = MaterialTheme.typography.headlineLarge.copy(
                shadow = androidx.compose.ui.graphics.Shadow(
                    color = Color.Black.copy(alpha = 0.7f),
                    offset = androidx.compose.ui.geometry.Offset(3f, 3f),
                    blurRadius = 6f
                )
            )
        )
    }
}

@Composable
private fun StarBadge(level: Int) {
    Box(
        contentAlignment = Alignment.Center
    ) {
        // Outer glow
        Box(
            modifier = Modifier
                .size(220.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFD700).copy(alpha = 0.3f),
                            Color.Transparent
                        )
                    )
                )
        )

        // Golden star background
        Box(
            modifier = Modifier
                .size(180.dp)
                .background(
                    brush = Brush.radialGradient(
                        colors = listOf(
                            Color(0xFFFFEB3B), // Bright yellow
                            Color(0xFFFFD700), // Gold
                            Color(0xFFFFA000)  // Dark gold
                        )
                    ),
                    shape = StarShape()
                ),
            contentAlignment = Alignment.Center
        ) {
            // Inner star highlight
            Box(
                modifier = Modifier
                    .size(140.dp)
                    .background(
                        brush = Brush.radialGradient(
                            colors = listOf(
                                Color(0xFFFFFDE7).copy(alpha = 0.8f),
                                Color.Transparent
                            )
                        )
                    )
            )
        }

        // Level number
        Text(
            text = level.toString(),
            fontSize = 72.sp,
            fontWeight = FontWeight.Black,
            color = Color(0xFF7B1FA2), // Purple
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.displayLarge.copy(
                shadow = androidx.compose.ui.graphics.Shadow(
                    color = Color.White.copy(alpha = 0.5f),
                    offset = androidx.compose.ui.geometry.Offset(0f, 0f),
                    blurRadius = 8f
                )
            )
        )

        // Laurel wreaths (decorative)
        Row(
            modifier = Modifier
                .offset(y = 60.dp)
                .width(200.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(text = "🌿", fontSize = 40.sp)
            Text(text = "🌿", fontSize = 40.sp)
        }
    }
}

@Composable
private fun RaysBackground() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                brush = Brush.radialGradient(
                    colors = listOf(
                        Color(0xFF7B1FA2).copy(alpha = 0.6f), // Purple
                        Color(0xFF4A148C).copy(alpha = 0.4f), // Dark purple
                        Color.Transparent
                    )
                )
            )
    )
}

/**
 * Custom star shape for the badge
 */
private fun StarShape() = RoundedCornerShape(50)

/**
 * Preview-friendly wrapper
 */
@Composable
fun LevelUpDialogPreview() {
    MaterialTheme {
        LevelUpDialog(
            level = 15,
            onDismiss = {}
        )
    }
}
