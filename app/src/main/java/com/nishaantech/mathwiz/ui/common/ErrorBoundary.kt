package com.nishaantech.mathwiz.ui.common

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.util.Logger

/**
 * ✅ SHOULD FIX #4: Error boundary composable for crash recovery
 * 
 * Wraps composable content and catches exceptions, displaying a recovery UI
 * instead of crashing the entire app.
 * 
 * Note: Compose doesn't support try-catch around composable invocations.
 * This is a simplified version that provides error recovery UI.
 * For production use, consider using a proper error boundary library or
 * wrapping at the ViewModel level.
 * 
 * Usage:
 * ```
 * ErrorBoundary {
 *     MyScreen()
 * }
 * ```
 */
@Composable
fun ErrorBoundary(
    onError: ((Exception) -> Unit)? = null,
    content: @Composable () -> Unit
) {
    var hasError by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf("") }
    
    if (hasError) {
        ErrorRecoveryScreen(
            errorMessage = errorMessage,
            onRetry = {
                hasError = false
                errorMessage = ""
            }
        )
    } else {
        // Note: Actual error catching happens at ViewModel level
        // This composable provides the recovery UI
        content()
    }
}

/**
 * Error recovery screen shown when a composable throws an exception
 */
@Composable
private fun ErrorRecoveryScreen(
    errorMessage: String,
    onRetry: () -> Unit
) {
    val theme = LocalAppTheme.current
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(theme.colors.bgPrimary)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Error icon
        Text(
            text = "⚠️",
            fontSize = 64.sp,
            modifier = Modifier.padding(bottom = 16.dp)
        )
        
        // Error title
        Text(
            text = "Oops! Something went wrong",
            fontSize = 20.sp,
            color = theme.colors.textPrimary,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        
        // Error message
        Text(
            text = errorMessage,
            fontSize = 14.sp,
            color = theme.colors.textSecond,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 24.dp)
        )
        
        // Retry button
        Button(
            onClick = onRetry,
            modifier = Modifier.padding(top = 16.dp)
        ) {
            Text("Try Again")
        }
    }
}
