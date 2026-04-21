package com.nishaantech.mathwiz.ui.practice

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.ai.QuestionGenerator
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Purple

/**
 * Practice Mode Screen - Demonstrates AI-generated questions
 * Allows students to practice with unlimited questions
 */
@Composable
fun PracticeModeScreen(
    chapterId: String,
    chapterName: String,
    onBack: () -> Unit
) {
    var difficulty by remember { mutableStateOf(QuestionGenerator.Difficulty.EASY) }
    var currentQuestionIndex by remember { mutableStateOf(0) }
    var questions by remember { mutableStateOf(
        QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
    ) }
    var selectedAnswer by remember { mutableStateOf<String?>(null) }
    var isAnswered by remember { mutableStateOf(false) }
    var correctCount by remember { mutableStateOf(0) }

    val currentQuestion = questions.getOrNull(currentQuestionIndex)

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(16.dp)
    ) {
        // Header
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(onClick = onBack) {
                Text("← Back", fontFamily = NunitoFontFamily, fontWeight = FontWeight.Bold)
            }
            Spacer(Modifier.weight(1f))
            Text(
                text = "Practice Mode",
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 20.sp,
                    color = Purple
                )
            )
        }

        Spacer(Modifier.height(8.dp))

        // Chapter name
        Text(
            text = chapterName,
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground
            )
        )

        Spacer(Modifier.height(16.dp))

        // Difficulty selector
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DifficultyChip(
                label = "Easy",
                isSelected = difficulty == QuestionGenerator.Difficulty.EASY,
                onClick = {
                    difficulty = QuestionGenerator.Difficulty.EASY
                    currentQuestionIndex = 0
                    questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
                    selectedAnswer = null
                    isAnswered = false
                    correctCount = 0
                }
            )
            DifficultyChip(
                label = "Medium",
                isSelected = difficulty == QuestionGenerator.Difficulty.MEDIUM,
                onClick = {
                    difficulty = QuestionGenerator.Difficulty.MEDIUM
                    currentQuestionIndex = 0
                    questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
                    selectedAnswer = null
                    isAnswered = false
                    correctCount = 0
                }
            )
            DifficultyChip(
                label = "Hard",
                isSelected = difficulty == QuestionGenerator.Difficulty.HARD,
                onClick = {
                    difficulty = QuestionGenerator.Difficulty.HARD
                    currentQuestionIndex = 0
                    questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
                    selectedAnswer = null
                    isAnswered = false
                    correctCount = 0
                }
            )
        }

        Spacer(Modifier.height(24.dp))

        // Progress
        Text(
            text = "Question ${currentQuestionIndex + 1} of ${questions.size}",
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        )

        Spacer(Modifier.height(8.dp))

        // Score
        Text(
            text = "Score: $correctCount / ${currentQuestionIndex + if (isAnswered) 1 else 0}",
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 14.sp,
                fontWeight = FontWeight.Bold,
                color = Purple
            )
        )

        Spacer(Modifier.height(24.dp))

        // Question card
        if (currentQuestion != null) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 24.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                ),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp)
                ) {
                    Text(
                        text = currentQuestion.question,
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize = 18.sp,
                            color = MaterialTheme.colorScheme.onBackground,
                            textAlign = TextAlign.Center
                        ),
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Options
            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                currentQuestion.options.forEach { option ->
                    OptionButton(
                        text = option,
                        isSelected = selectedAnswer == option,
                        isCorrect = isAnswered && option == currentQuestion.correctAnswer,
                        isWrong = isAnswered && selectedAnswer == option && option != currentQuestion.correctAnswer,
                        enabled = !isAnswered,
                        onClick = {
                            if (!isAnswered) {
                                selectedAnswer = option
                                isAnswered = true
                                if (option == currentQuestion.correctAnswer) {
                                    correctCount++
                                }
                            }
                        }
                    )
                }
            }

            Spacer(Modifier.height(24.dp))

            // Next button
            if (isAnswered) {
                Button(
                    onClick = {
                        if (currentQuestionIndex < questions.size - 1) {
                            currentQuestionIndex++
                            selectedAnswer = null
                            isAnswered = false
                        } else {
                            // Generate new set
                            currentQuestionIndex = 0
                            questions = QuestionGenerator.generateQuestionSet(chapterId, difficulty, 10)
                            selectedAnswer = null
                            isAnswered = false
                            correctCount = 0
                        }
                    },
                    modifier = Modifier.fillMaxWidth(),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Purple
                    )
                ) {
                    Text(
                        text = if (currentQuestionIndex < questions.size - 1) "Next Question" else "New Set",
                        fontFamily = NunitoFontFamily,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        Spacer(Modifier.weight(1f))

        // Info banner
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(Purple.copy(alpha = 0.1f))
                .padding(12.dp)
        ) {
            Text(
                text = "🤖 AI-Generated Questions • Unlimited Practice • No Internet Required",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = Purple,
                    textAlign = TextAlign.Center
                ),
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
private fun DifficultyChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Purple else MaterialTheme.colorScheme.surfaceVariant)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize = 13.sp,
                fontWeight = FontWeight.Bold,
                color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurfaceVariant
            )
        )
    }
}

@Composable
private fun OptionButton(
    text: String,
    isSelected: Boolean,
    isCorrect: Boolean,
    isWrong: Boolean,
    enabled: Boolean,
    onClick: () -> Unit
) {
    val backgroundColor = when {
        isCorrect -> Color(0xFF22C55E).copy(alpha = 0.2f)
        isWrong -> Color(0xFFEF4444).copy(alpha = 0.2f)
        isSelected -> Purple.copy(alpha = 0.1f)
        else -> MaterialTheme.colorScheme.surface
    }

    val borderColor = when {
        isCorrect -> Color(0xFF22C55E)
        isWrong -> Color(0xFFEF4444)
        isSelected -> Purple
        else -> MaterialTheme.colorScheme.surfaceVariant
    }

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(backgroundColor)
            .border(2.dp, borderColor, RoundedCornerShape(12.dp))
            .clickable(enabled = enabled, onClick = onClick)
            .padding(16.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = text,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onBackground
                ),
                modifier = Modifier.weight(1f)
            )
            if (isCorrect) {
                Text("✓", fontSize = 20.sp, color = Color(0xFF22C55E))
            } else if (isWrong) {
                Text("✗", fontSize = 20.sp, color = Color(0xFFEF4444))
            }
        }
    }
}
