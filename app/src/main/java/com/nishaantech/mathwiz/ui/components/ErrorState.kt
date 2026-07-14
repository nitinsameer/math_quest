package com.nishaantech.mathwiz.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.*

/**
 * Error state composable for displaying errors with retry option
 */
@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    
    // ✅ PHASE 6: Track feature errors
    androidx.compose.runtime.LaunchedEffect(message) {
        if (message.isNotEmpty()) {
            com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent("feature_error", mapOf(
                "error_message" to message,
                "error_code" to "UI_ERROR"
            ))
        }
    }
    
    AnimatedVisibility(
        visible = message.isNotEmpty(),
        enter = fadeIn(),
        exit = fadeOut(),
    ) {
        Box(
            modifier = modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(Color(0xFFFEE2E2))
                .border(1.5.dp, Color(0xFFDC2626), RoundedCornerShape(14.dp))
                .padding(16.dp),
        ) {
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                // Error header
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                ) {
                    Text(
                        text = "⚠️",
                        fontSize = 20.sp,
                    )
                    Text(
                        text = ErrorMessages.SOMETHING_WENT_WRONG,
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFDC2626),
                        ),
                        modifier = Modifier.weight(1f),
                    )
                }
                
                // Error message
                Text(
                    text = message,
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = Color(0xFF991B1B),
                        textAlign = TextAlign.Start,
                    ),
                )
                
                // Retry button
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(40.dp)
                        .clip(RoundedCornerShape(10.dp))
                        .background(Color(0xFFDC2626))
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                            onClick = onRetry,
                        ),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = "🔄 Retry",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                        ),
                    )
                }
            }
        }
    }
}

/**
 * Loading state composable
 */
@Composable
fun LoadingState(
    message: String = "Loading...",
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(theme.colors.bgCard)
            .border(1.5.dp, theme.colors.border, RoundedCornerShape(14.dp))
            .padding(16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = "⏳",
                fontSize = 20.sp,
            )
            Text(
                text = message,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = theme.colors.textSecond,
                ),
            )
        }
    }
}

/**
 * Empty state composable
 */
@Composable
fun EmptyState(
    icon: String = "📭",
    title: String = "No data",
    message: String = "There's nothing to show here",
    modifier: Modifier = Modifier,
) {
    val theme = LocalAppTheme.current
    
    Box(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(14.dp))
            .background(theme.colors.bgCard)
            .border(1.5.dp, theme.colors.border, RoundedCornerShape(14.dp))
            .padding(24.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = icon,
                fontSize = 40.sp,
            )
            Text(
                text = title,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = theme.colors.textPrimary,
                ),
            )
            Text(
                text = message,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = theme.colors.textSecond,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}
