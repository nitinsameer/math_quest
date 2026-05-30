package com.nishaantech.mathwiz.ui.common

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.AppThemes

/**
 * ✅ SHOULD FIX #3: Offline mode indicator
 * 
 * Shows a banner when the app is offline, indicating that cached data is being used.
 * This helps users understand why certain features may not be available.
 * 
 * Usage:
 * ```
 * OfflineIndicator(isOnline = isOnline)
 * ```
 */
@Composable
fun OfflineIndicator(
    isOnline: Boolean,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = !isOnline,
        enter = fadeIn(),
        exit = fadeOut(),
        modifier = modifier
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(
                    color = Color(0xFFFFA500).copy(alpha = 0.15f),
                    shape = RoundedCornerShape(8.dp)
                )
                .padding(12.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "📡 Offline Mode - Using cached data",
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = Color(0xFFCC8800),
                modifier = Modifier.padding(horizontal = 8.dp)
            )
        }
    }
}
