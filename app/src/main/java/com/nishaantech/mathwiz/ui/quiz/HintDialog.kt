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
 * Hint Dialog - Shows progressive hints for quiz questions
 */
@Composable
fun HintDialog(
    question: QuizQuestion,
    hintLevel: Int,
    onDismiss: () -> Unit,
    onNextHint: () -> Unit
) {
    val theme = LocalAppTheme.current
    val hint = HintGenerator.getHint(question, hintLevel)
    val hasMoreHints = hintLevel < 3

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

                // Title
                Text(
                    text = "Hint ${hintLevel}/3",
                    style = TextStyle(
                        fontFamily = FredokaOneFontFamily,
                        fontSize = 22.sp,
                        color = theme.colors.accentPrimary
                    )
                )

                Spacer(Modifier.height(8.dp))

                // Hint level indicator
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

                // Hint text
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

                // Buttons
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    // Close button
                    OutlinedButton(
                        onClick = onDismiss,
                        modifier = Modifier.weight(1f),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = theme.colors.accentPrimary
                        )
                    ) {
                        Text(
                            "Close",
                            fontFamily = NunitoFontFamily,
                            fontWeight = FontWeight.Bold
                        )
                    }

                    // Next hint button
                    if (hasMoreHints) {
                        Button(
                            onClick = {
                                onDismiss()
                                onNextHint()
                            },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = theme.colors.accentPrimary
                            )
                        ) {
                            Text(
                                "Next Hint",
                                fontFamily = NunitoFontFamily,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }

                // Warning for last hint
                if (hintLevel == 3) {
                    Spacer(Modifier.height(12.dp))
                    Text(
                        text = "This was the last hint!",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = theme.colors.textSecond
                        )
                    )
                }
            }
        }
    }
}

/**
 * Hint Button - Shows on quiz screen when answer is wrong
 */
@Composable
fun HintButton(
    onClick: () -> Unit,
    hintLevel: Int,
    modifier: Modifier = Modifier
) {
    Button(
        onClick = onClick,
        modifier = modifier,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color(0xFFF59E0B)
        ),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text("💡", fontSize = 18.sp)
            Text(
                text = if (hintLevel == 0) "Get Hint" else "Next Hint ($hintLevel/3)",
                fontFamily = NunitoFontFamily,
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp
            )
        }
    }
}


