package com.nishaantech.mathwiz.ui.onboarding

import android.app.Activity
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.composed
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
import androidx.compose.ui.platform.LocalView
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
import androidx.core.view.WindowCompat
import androidx.lifecycle.viewmodel.compose.viewModel
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.ui.theme.FredokaOneFontFamily
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.NunitoFontFamily

// ── Feature slide data ────────────────────────────────────────────────────────

private data class FeatureSlide(
    val emoji: String,
    val title: String,
    val subtitle: String,
    val bullets: List<Pair<String, String>>, // emoji + text
    val accentColor: Color,
    val bgColor: Color,
)

private val AccentYellow = Color(0xFFFFE066)
private val FieldHint    = Color(0xFFC4B5FD)

private val featureSlides = listOf(
    FeatureSlide(
        emoji    = "\uD83E\uDDE0",  // 🧠
        title    = "Smart Quizzes",
        subtitle = "Learn maths the fun way",
        bullets  = listOf(
            "\uD83D\uDCDA" to "11 chapters covering Grade 2 maths",
            "\u2753"       to "10 questions per set, 4 sets per chapter",
            "\u23F1\uFE0F" to "Timed mode for bonus XP",
            "\u2B50"       to "Earn XP and level up as you go",
        ),
        accentColor = Color(0xFF7C3AED),
        bgColor     = Color(0xFF12124A),
    ),
    FeatureSlide(
        emoji    = "\uD83E\uDD16",  // 🤖
        title    = "AI-Powered Help",
        subtitle = "Never get stuck again",
        bullets  = listOf(
            "\uD83D\uDCA1" to "3-level progressive hints per question",
            "\uD83C\uDFAF" to "AI generates unlimited practice questions",
            "\uD83D\uDCCA" to "Adapts to Easy, Medium and Hard difficulty",
            "\uD83D\uDD13" to "All AI features work offline — no internet needed",
        ),
        accentColor = Color(0xFF06B6D4),
        bgColor     = Color(0xFF0C2340),
    ),
    FeatureSlide(
        emoji    = "\uD83D\uDD25",  // 🔥
        title    = "Streaks & Badges",
        subtitle = "Stay motivated every day",
        bullets  = listOf(
            "\uD83D\uDD25" to "Daily streak keeps you coming back",
            "\uD83C\uDFC5" to "21 badges to unlock across all chapters",
            "\uD83C\uDFC6" to "Scoreboard tracks your overall progress",
            "\uD83C\uDF89" to "Confetti celebration when you ace a set",
        ),
        accentColor = Color(0xFFFF6B35),
        bgColor     = Color(0xFF2A1000),
    ),
    FeatureSlide(
        emoji    = "\uD83C\uDFA8",  // 🎨
        title    = "5 Themes",
        subtitle = "Make it yours",
        bullets  = listOf(
            "\uD83E\uDDD9" to "Classic — warm purple, the original look",
            "\uD83C\uDF0C" to "Space Galaxy — dark stars and twinkling effects",
            "\uD83C\uDF3F" to "Jungle Explorer — dark green with floating leaves",
            "\uD83C\uDF6D" to "Candy Shop — soft pink and sweet vibes",
        ),
        accentColor = Color(0xFFFF69B4),
        bgColor     = Color(0xFF2A0A1A),
    ),
)

// ── Entry point ───────────────────────────────────────────────────────────────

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

    // step 0..3 = feature slides, step 4 = name entry
    var step by remember { mutableIntStateOf(0) }
    val totalSteps = featureSlides.size + 1 // 4 slides + name

    AnimatedContent(
        targetState = step,
        transitionSpec = {
            if (targetState > initialState) {
                slideInHorizontally(tween(320)) { it } + fadeIn(tween(320)) togetherWith
                    slideOutHorizontally(tween(280)) { -it / 3 } + fadeOut(tween(200))
            } else {
                slideInHorizontally(tween(320)) { -it } + fadeIn(tween(320)) togetherWith
                    slideOutHorizontally(tween(280)) { it / 3 } + fadeOut(tween(200))
            }
        },
        label = "onboardingStep",
    ) { currentStep ->
        if (currentStep < featureSlides.size) {
            FeatureSlideScreen(
                slide      = featureSlides[currentStep],
                step       = currentStep,
                totalSteps = totalSteps,
                onNext     = { step++ },
                onSkip     = { step = featureSlides.size },
            )
        } else {
            NameEntryScreen(
                viewModel  = viewModel,
                step       = currentStep,
                totalSteps = totalSteps,
                onBack     = { step-- },
                onComplete = onComplete,
            )
        }
    }
}

// ── Feature slide ─────────────────────────────────────────────────────────────

@Composable
private fun FeatureSlideScreen(
    slide: FeatureSlide,
    step: Int,
    totalSteps: Int,
    onNext: () -> Unit,
    onSkip: () -> Unit,
) {
    val theme = LocalAppTheme.current

    // Wobble animation for the big emoji
    val infiniteTransition = rememberInfiniteTransition(label = "emoji")
    val wobble by infiniteTransition.animateFloat(
        initialValue = -6f, targetValue = 6f,
        animationSpec = infiniteRepeatable(
            tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse
        ),
        label = "wobble",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(slide.bgColor)
            .drawBehind {
                val dotColor = Color.White.copy(alpha = 0.03f)
                val spacing  = 44.dp.toPx()
                val r        = 2.dp.toPx()
                var x = spacing / 2
                while (x < size.width) {
                    var y = spacing / 2
                    while (y < size.height) {
                        drawCircle(dotColor, r, Offset(x, y))
                        y += spacing
                    }
                    x += spacing
                }
            }
            .systemBarsPadding(),
    ) {
        // Skip button top-right
        Text(
            text = "Skip",
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp)
                .clickableNoRipple(onSkip),
            style = TextStyle(
                fontFamily = NunitoFontFamily,
                fontSize   = 14.sp,
                fontWeight = FontWeight.Bold,
                color      = Color.White.copy(alpha = 0.55f),
            ),
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 28.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            // Big emoji
            Text(
                text     = slide.emoji,
                fontSize = 80.sp,
                modifier = Modifier.graphicsLayer {
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                    rotationZ = wobble
                },
            )

            Spacer(Modifier.height(24.dp))

            // Title
            Text(
                text  = slide.title,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize   = 34.sp,
                    color      = Color.White,
                    textAlign  = TextAlign.Center,
                ),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text  = slide.subtitle,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize   = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color      = slide.accentColor,
                    textAlign  = TextAlign.Center,
                ),
            )

            Spacer(Modifier.height(28.dp))

            // Feature bullets card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.07f))
                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))
                    .padding(20.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(14.dp)) {
                    slide.bullets.forEach { (icon, text) ->
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(36.dp)
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(slide.accentColor.copy(alpha = 0.18f)),
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(icon, fontSize = 18.sp)
                            }
                            Text(
                                text  = text,
                                style = TextStyle(
                                    fontFamily = NunitoFontFamily,
                                    fontSize   = 14.sp,
                                    fontWeight = FontWeight.SemiBold,
                                    color      = Color.White.copy(alpha = 0.90f),
                                ),
                                modifier = Modifier.weight(1f),
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(36.dp))

            // Dot indicators
            StepDots(current = step, total = totalSteps, accentColor = slide.accentColor)

            Spacer(Modifier.height(24.dp))

            // Next button
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .shadow(8.dp, RoundedCornerShape(16.dp), spotColor = slide.accentColor.copy(alpha = 0.4f))
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(slide.accentColor, slide.accentColor.copy(alpha = 0.75f))
                        )
                    )
                    .clickableNoRipple(onNext),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text  = if (step == featureSlides.size - 1) "Let's go! \uD83D\uDE80" else "Next \u2192",
                    style = TextStyle(
                        fontFamily    = FredokaOneFontFamily,
                        fontSize      = 20.sp,
                        color         = Color.White,
                        letterSpacing = 0.3.sp,
                    ),
                )
            }
        }
    }
}

// ── Name entry ────────────────────────────────────────────────────────────────

// Last slide accent color — used to keep visual continuity with the slides
private val NameSlideAccent = Color(0xFFFF69B4)  // same as themes slide
private val NameSlideBg     = Color(0xFF1A0A14)  // dark, matching themes slide

@Composable
private fun NameEntryScreen(
    viewModel: OnboardingViewModel,
    step: Int,
    totalSteps: Int,
    onBack: () -> Unit,
    onComplete: () -> Unit,
) {
    val focusManager = LocalFocusManager.current
    val isEnabled = viewModel.nameInput.trim().length >= 2

    // Wobble — same as feature slides
    val infiniteTransition = rememberInfiniteTransition(label = "wizard")
    val rotation by infiniteTransition.animateFloat(
        initialValue = -6f, targetValue = 6f,
        animationSpec = infiniteRepeatable(
            tween(1800, easing = FastOutSlowInEasing), RepeatMode.Reverse
        ),
        label = "wizardRotation",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(NameSlideBg)
            // Same dot pattern as feature slides
            .drawBehind {
                val dotColor = Color.White.copy(alpha = 0.03f)
                val spacing  = 44.dp.toPx()
                val r        = 2.dp.toPx()
                var x = spacing / 2
                while (x < size.width) {
                    var y = spacing / 2
                    while (y < size.height) {
                        drawCircle(dotColor, r, Offset(x, y))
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
            // Wizard emoji with wobble — same style as feature slide emojis
            Text(
                text     = "\uD83E\uDDD9",
                fontSize = 80.sp,
                modifier = Modifier.graphicsLayer {
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                    rotationZ = rotation
                },
            )

            Spacer(Modifier.height(24.dp))

            // Title — white + accent yellow, same as feature slides
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White)) { append("Math") }
                    withStyle(SpanStyle(color = AccentYellow)) { append("Wiz") }
                },
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize   = 34.sp,
                    textAlign  = TextAlign.Center,
                ),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text  = "One last step!",
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize   = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color      = NameSlideAccent,
                    textAlign  = TextAlign.Center,
                ),
            )

            Spacer(Modifier.height(28.dp))

            // Frosted glass card — same style as feature bullet card
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.07f))
                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))
                    .padding(24.dp),
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text  = "What's your name?",
                        style = TextStyle(
                            fontFamily = FredokaOneFontFamily,
                            fontSize   = 24.sp,
                            color      = Color.White,
                            textAlign  = TextAlign.Center,
                        ),
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text  = "Enter your name to start your math adventure!",
                        style = TextStyle(
                            fontFamily = NunitoFontFamily,
                            fontSize   = 14.sp,
                            fontWeight = FontWeight.SemiBold,
                            color      = Color.White.copy(alpha = 0.65f),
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
                            color      = Color.White,
                        ),
                        placeholder = {
                            Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                Text(
                                    text  = "Your name here...",
                                    style = TextStyle(
                                        fontFamily = FredokaOneFontFamily,
                                        fontSize   = 22.sp,
                                        color      = Color.White.copy(alpha = 0.35f),
                                    ),
                                )
                            }
                        },
                        singleLine    = true,
                        shape         = RoundedCornerShape(14.dp),
                        colors        = OutlinedTextFieldDefaults.colors(
                            focusedContainerColor   = Color.White.copy(alpha = 0.10f),
                            unfocusedContainerColor = Color.White.copy(alpha = 0.06f),
                            focusedBorderColor      = NameSlideAccent,
                            unfocusedBorderColor    = Color.White.copy(alpha = 0.20f),
                            cursorColor             = NameSlideAccent,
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
                    // Gradient button — same style as feature slide Next button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .graphicsLayer { alpha = if (isEnabled) 1f else 0.35f }
                            .shadow(
                                elevation = if (isEnabled) 8.dp else 0.dp,
                                shape     = RoundedCornerShape(16.dp),
                                spotColor = NameSlideAccent.copy(alpha = 0.4f),
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(NameSlideAccent, NameSlideAccent.copy(alpha = 0.75f))
                                )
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
                            text  = "Start Learning! \uD83D\uDE80",
                            style = TextStyle(
                                fontFamily    = FredokaOneFontFamily,
                                fontSize      = 20.sp,
                                color         = Color.White,
                                letterSpacing = 0.3.sp,
                            ),
                        )
                    }
                }
            }

            Spacer(Modifier.height(28.dp))

            // Step dots
            StepDots(current = step, total = totalSteps, accentColor = NameSlideAccent)

            Spacer(Modifier.height(20.dp))

            // Back link
            Text(
                text = "\u2190 Back",
                modifier = Modifier.clickableNoRipple(onBack),
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize   = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color      = Color.White.copy(alpha = 0.55f),
                ),
            )
        }
    }
}

// ── Step dots ─────────────────────────────────────────────────────────────────

@Composable
private fun StepDots(current: Int, total: Int, accentColor: Color) {
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        repeat(total) { i ->
            val isActive = i == current
            val width by animateFloatAsState(
                targetValue   = if (isActive) 24f else 8f,
                animationSpec = spring(stiffness = Spring.StiffnessMedium),
                label         = "dotWidth$i",
            )
            Box(
                modifier = Modifier
                    .height(8.dp)
                    .width(width.dp)
                    .clip(CircleShape)
                    .background(
                        if (isActive) accentColor
                        else Color.White.copy(alpha = 0.30f)
                    ),
            )
        }
    }
}

// ── Helpers ───────────────────────────────────────────────────────────────────

private fun Modifier.clickableNoRipple(onClick: () -> Unit): Modifier = composed {
    clickable(
        interactionSource = remember { MutableInteractionSource() },
        indication        = null,
        onClick           = onClick,
    )
}
