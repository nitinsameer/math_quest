package com.nishaantech.mathwiz.ui.quiz

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import com.nishaantech.mathwiz.ai.HintGenerator
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
/**
 * Hint Dialog - Shows progressive hints for quiz questions (ONE at a time)
 * Each hint closes after viewing, and hint count decrements
 */
@Composable
fun HintDialog(
    question: QuizQuestion,
    hintLevel: Int,
    hintsRemaining: Int,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val hint = HintGenerator.getHint(question, hintLevel)
    
    // ✅ PHASE 5: Track hint usage
    androidx.compose.runtime.LaunchedEffect(hintLevel) {
        com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent("hint_used", mapOf(
            "hint_level" to hintLevel
        ))
    }

    Dialog(onDismissRequest = onDismiss) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(
                containerColor = theme.colors.bgCard
            ),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Icon
                Text(
                    text = "💡",
                    fontSize = 48.sp,
                    modifier = Modifier.padding(bottom = 16.dp)
                )

                // Title with hint count
                Text(
                    text = "Hint $hintLevel/3",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 22.sp,
                        color = theme.colors.accentPrimary
                    )
                )

                Spacer(Modifier.height(4.dp))

                // Remaining hints indicator
                Text(
                    text = "($hintsRemaining remaining)",
                    style = TextStyle(
                        fontFamily = NunitoFontFamily,
                        fontSize = 12.sp,
                        color = theme.colors.textSecond
                    )
                )

                Spacer(Modifier.height(12.dp))

                // Hint level indicator (visual dots)
                Row(
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    modifier = Modifier.padding(bottom = 16.dp)
                ) {
                    repeat(3) { index ->
                        Box(
                            modifier = Modifier
                                .size(8.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(
                                    if (index < hintLevel) theme.colors.accentPrimary else Color.LightGray
                                )
                        )
                    }
                }

                // Hint text - ONLY CURRENT HINT
                if (hint != null) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(12.dp))
                            .background(theme.colors.accentPrimary.copy(alpha = 0.1f))
                            .padding(16.dp)
                    ) {
                        Text(
                            text = "${hint.visual ?: ""} ${hint.text}".trim(),
                            style = TextStyle(
                                fontFamily = NunitoFontFamily,
                                fontSize = 15.sp,
                                fontWeight = FontWeight.SemiBold,
                                color = theme.colors.textPrimary,
                                textAlign = TextAlign.Center
                            ),
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                // Single button: "Got it" - closes dialog
                Button(
                    onClick = onDismiss,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = theme.colors.accentPrimary
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Text(
                        "Got it!",
                        fontFamily = FredokaOneFontFamily,
                        fontWeight = FontWeight.Bold,
                        fontSize = 16.sp
                    )
                }

                // Warning when no more hints
                if (hintsRemaining == 0) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "⚠️ No more hints available!",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 12.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFEF4444)
                        )
                    )
                }
            }
        }
    }
}

/**
 * Hint Button - Shows on quiz screen when answer is wrong
 * Displays remaining hints count
 */
@Composable
fun HintButton(
    onClick: () -> Unit,
    hintsRemaining: Int,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        enabled = hintsRemaining > 0,  // Disable when no hints left
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFF59E0B),
            disabledContainerColor = Color(0xFFCCCCCC)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("💡", fontSize = 18.sp)
            Text(
                text = if (hintsRemaining > 0) 
                    "Hint (${3 - hintsRemaining + 1}/3)" 
                else 
                    "No hints left",
                fontFamily = NunitoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}


