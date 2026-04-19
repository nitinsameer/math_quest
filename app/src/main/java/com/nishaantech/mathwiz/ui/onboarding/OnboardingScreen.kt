package com.nishaantech.mathwiz.ui.onboarding

import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import android.app.Activity
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.composed
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily
import com.nishaantech.mathwiz.ui.theme.Orange
import com.nishaantech.mathwiz.ui.theme.Purple

private val PurpleMid   = Color(0xFF9B59F5)
private val AccentYellow = Color(0xFFFFE066)
private val FieldBg     = Color(0xFFF5F0FF)
private val FieldHint   = Color(0xFFC4B5FD)

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    viewModel: OnboardingViewModel = viewModel(
        factory = OnboardingViewModel.factory(
            LocalContext.current.applicationContext as MathWizApp
        )
    ),
) {
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
        }
    }

    val focusManager = LocalFocusManager.current
    val isEnabled = viewModel.nameInput.trim().length >= 2

    val bgBrush = Brush.linearGradient(
        colorStops = arrayOf(
            0.00f to Purple,
            0.55f to PurpleMid,
            1.00f to Orange,
        ),
        start = Offset(0f, Float.POSITIVE_INFINITY),
        end   = Offset(Float.POSITIVE_INFINITY, 0f),
    )

    val infiniteTransition = rememberInfiniteTransition(label = "wizard")
    val rotation by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue  = 4f,
        animationSpec = infiniteRepeatable(
            animation  = tween(durationMillis = 2500, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "wizardRotation",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgBrush)
            .drawBehind {
                // Cross / plus pattern overlay at 4% white opacity
                val crossColor = Color.White.copy(alpha = 0.04f)
                val spacing = 40.dp.toPx()
                val armLen  = 8.dp.toPx()
                val stroke  = 1.5.dp.toPx()
                var x = spacing / 2
                while (x < size.width) {
                    var y = spacing / 2
                    while (y < size.height) {
                        drawLine(crossColor, Offset(x - armLen, y), Offset(x + armLen, y), stroke, StrokeCap.Round)
                        drawLine(crossColor, Offset(x, y - armLen), Offset(x, y + armLen), stroke, StrokeCap.Round)
                        y += spacing
                    }
                    x += spacing
                }
            }
            .systemBarsPadding()
            .imePadding(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {

            // Wizard emoji with wobble
            Text(
                text     = "🧙",
                fontSize = 88.sp,
                modifier = Modifier
                    .size(120.dp)
                    .graphicsLayer { rotationZ = rotation },
            )

            Spacer(Modifier.height(16.dp))

            // Title
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White)) { append("Math") }
                    withStyle(SpanStyle(color = AccentYellow)) { append("Wiz") }
 //                   withStyle(SpanStyle(color = Color.White)) { append("\nGrade 2") }
                },
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize   = 44.sp,
                    fontWeight = FontWeight.Normal,
                    lineHeight = 52.sp,
                    textAlign  = TextAlign.Center,
                ),
            )

            Spacer(Modifier.height(40.dp))

            // Card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .shadow(
                        elevation  = 24.dp,
                        shape      = RoundedCornerShape(28.dp),
                        spotColor  = Purple.copy(alpha = 0.38f),
                        ambientColor = Purple.copy(alpha = 0.12f),
                    )
                    .clip(RoundedCornerShape(28.dp))
                    .background(Color.White)
                    .padding(horizontal = 24.dp, vertical = 32.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {

                    Text(
                        text  = "What's your name?",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize   = 24.sp,
                            color      = Color(0xFF1A1240),
                            textAlign  = TextAlign.Center,
                        ),
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text  = "Enter your name to start your math adventure!",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize   = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color      = Color(0xFF64748B),
                            textAlign  = TextAlign.Center,
                        ),
                    )

                    Spacer(Modifier.height(20.dp))

                    OutlinedTextField(
                        value         = viewModel.nameInput,
                        onValueChange = viewModel::onNameChange,
                        modifier      = Modifier.fillMaxWidth(),
                        textStyle     = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize   = 22.sp,
                            textAlign  = TextAlign.Center,
                            color      = Color(0xFF1A1240),
                        ),
                        placeholder = {
                            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Text(
                                    text  = "Your name here...",
                                    style = TextStyle(
                                        fontFamily = FredokaOneFontFamily,
                                        fontSize   = 22.sp,
                                        color      = FieldHint,
                                    ),
                                )
                            }
                        },
                        singleLine    = true,
                        shape         = RoundedCornerShape(16.dp),
                        colors        = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor   = FieldBg,
                            unfocusedContainerColor = FieldBg,
                            focusedBorderColor      = Purple,
                            unfocusedBorderColor    = Color.Transparent,
                            cursorColor             = Purple,
                        ),
                        keyboardOptions = KeyboardOptions(
                            capitalization = KeyboardCapitalization.Words,
                            imeAction      = ImeAction.Done,
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                focusManager.clearFocus()
                                viewModel.onConfirm(onComplete)
                            },
                        ),
                    )

                    Spacer(Modifier.height(20.dp))

                    // Gradient button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .graphicsLayer { alpha = if (isEnabled) 1f else 0.35f }
                            .shadow(
                                elevation    = if (isEnabled) 8.dp else 0.dp,
                                shape        = RoundedCornerShape(16.dp),
                                spotColor    = Purple.copy(alpha = 0.38f),
                                ambientColor = Purple.copy(alpha = 0.12f),
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.horizontalGradient(listOf(Purple, PurpleMid))
                            )
                            .then(
                                if (isEnabled) Modifier.clickableNoRipple {
                                    focusManager.clearFocus()
                                    viewModel.onConfirm(onComplete)
                                } else Modifier
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text  = "Start Learning! 🚀",
                            style = TextStyle(
                                fontFamily = FredokaOneFontFamily,
                                fontSize   = 20.sp,
                                color      = Color.White,
                                letterSpacing = 0.3.sp,
                            ),
                        )
                    }
                }
            }
        }
    }
}

private fun Modifier.clickableNoRipple(onClick: () -> Unit): Modifier = composed {
    clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication = null,
        onClick = onClick,
    )
}
