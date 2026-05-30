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
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.compose.ui.res.stringResource
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.OnboardingColors
import com.nishaantech.mathwiz.util.Logger
import androidx.compose.runtime.LaunchedEffect

// ── Feature slide data ────────────────────────────────────────────────────────

private data class FeatureSlide(
    val emoji: String,
    val title: String,
    val subtitle: String,
    val bullets: List<Pair<String, String>>, // emoji + text
    val accentColor: Color,
    val bgColor: Color,
)

// ── Entry point ───────────────────────────────────────────────────────────────

@Composable
fun OnboardingScreen(
    onComplete: () -> Unit,
    viewModel: OnboardingViewModel = hiltViewModel()
) {
    val view = LocalView.current
    
    // ✅ Log screen view
    LaunchedEffect(Unit) {
        Logger.trackScreenView("OnboardingScreen")
    }
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            }
        }
    }

    // Initialize featureSlides inside composable to use stringResource
    val featureSlides = listOf(
        FeatureSlide(
            emoji    = "\uD83E\uDDE0",  // 🧠
            title    = stringResource(R.string.onboarding_slide1_title),
            subtitle = stringResource(R.string.onboarding_slide1_subtitle),
            bullets  = listOf(
                "\uD83D\uDCDA" to stringResource(R.string.onboarding_slide1_bullet1),
                "\u2753"       to stringResource(R.string.onboarding_slide1_bullet2),
                "\u23F1\uFE0F" to stringResource(R.string.onboarding_slide1_bullet3),
                "\u2B50"       to stringResource(R.string.onboarding_slide1_bullet4),
            ),
            accentColor = OnboardingColors.SLIDE_1_ACCENT,
            bgColor     = OnboardingColors.SLIDE_1_BG,
        ),
        FeatureSlide(
            emoji    = "\uD83E\uDD16",  // 🤖
            title    = stringResource(R.string.onboarding_slide2_title),
            subtitle = stringResource(R.string.onboarding_slide2_subtitle),
            bullets  = listOf(
                "\uD83D\uDCA1" to stringResource(R.string.onboarding_slide2_bullet1),
                "\uD83C\uDFAF" to stringResource(R.string.onboarding_slide2_bullet2),
                "\uD83D\uDCCA" to stringResource(R.string.onboarding_slide2_bullet3),
                "\uD83D\uDD13" to stringResource(R.string.onboarding_slide2_bullet4),
            ),
            accentColor = OnboardingColors.SLIDE_2_ACCENT,
            bgColor     = OnboardingColors.SLIDE_2_BG,
        ),
        FeatureSlide(
            emoji    = "\uD83D\uDD25",  // 🔥
            title    = stringResource(R.string.onboarding_slide3_title),
            subtitle = stringResource(R.string.onboarding_slide3_subtitle),
            bullets  = listOf(
                "\uD83D\uDD25" to stringResource(R.string.onboarding_slide3_bullet1),
                "\uD83C\uDFC5" to stringResource(R.string.onboarding_slide3_bullet2),
                "\uD83C\uDFC6" to stringResource(R.string.onboarding_slide3_bullet3),
                "\uD83C\uDF89" to stringResource(R.string.onboarding_slide3_bullet4),
            ),
            accentColor = OnboardingColors.SLIDE_3_ACCENT,
            bgColor     = OnboardingColors.SLIDE_3_BG,
        ),
        FeatureSlide(
            emoji    = "\uD83C\uDFA8",  // 🎨
            title    = stringResource(R.string.onboarding_slide4_title),
            subtitle = stringResource(R.string.onboarding_slide4_subtitle),
            bullets  = listOf(
                "\uD83E\uDDD9" to stringResource(R.string.onboarding_slide4_bullet1),
                "\uD83C\uDF0C" to stringResource(R.string.onboarding_slide4_bullet2),
                "\uD83C\uDF3F" to stringResource(R.string.onboarding_slide4_bullet3),
                "\uD83C\uDF6D" to stringResource(R.string.onboarding_slide4_bullet4),
            ),
            accentColor = OnboardingColors.SLIDE_4_ACCENT,
            bgColor     = OnboardingColors.SLIDE_4_BG,
        ),
    )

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
            text = stringResource(R.string.onboarding_skip),
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(20.dp)
                .clickableNoRipple(onSkip),
            style = KidsTextStyles.caption.copy(
                color = Color.White.copy(alpha = 0.55f)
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
                fontSize = EmojiSizes.RESULT_HERO.sp,
                modifier = Modifier.graphicsLayer {
                    transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                    rotationZ = wobble
                },
            )

            Spacer(Modifier.height(24.dp))

            // Title
            Text(
                text  = slide.title,
                style = KidsTextStyles.heroName.copy(
                    color = Color.White,
                    textAlign = TextAlign.Center
                ),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text  = slide.subtitle,
                style = KidsTextStyles.cardSubtitle.copy(
                    color = slide.accentColor,
                    textAlign = TextAlign.Center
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
                                Text(icon, fontSize = EmojiSizes.SMALL.sp)
                            }
                            Text(
                                text  = text,
                                style = KidsTextStyles.caption.copy(
                                    color = Color.White.copy(alpha = 0.90f)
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
                    text  = if (step == totalSteps - 2) stringResource(R.string.onboarding_lets_go) else stringResource(R.string.onboarding_next),
                    style = KidsTextStyles.buttonPrimary.copy(
                        color = Color.White,
                        letterSpacing = 0.3.sp
                    ),
                )
            }
        }
    }
}

// ── Name entry ────────────────────────────────────────────────────────────────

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
    var showEmojiPicker by remember { mutableStateOf(false) }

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
            .background(OnboardingColors.NAME_SLIDE_BG)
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
            // BrightMinds mascot with wobble
            Image(
                painter            = painterResource(R.drawable.brightminds_mascot),
                contentDescription = stringResource(R.string.onboarding_brightminds),
                contentScale       = ContentScale.Fit,
                modifier           = Modifier
                    .size(120.dp)
                    .graphicsLayer {
                        transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                        rotationZ = rotation
                    },
            )

            Spacer(Modifier.height(24.dp))

            // Title — white + accent yellow, same as feature slides
            Text(
                text = buildAnnotatedString {
                    withStyle(SpanStyle(color = Color.White)) { append("Bright") }
                    withStyle(SpanStyle(color = Color(0xFFFFE066))) { append("Minds") }
                },
                style = KidsTextStyles.heroName.copy(textAlign = TextAlign.Center),
            )
            Spacer(Modifier.height(6.dp))
            Text(
                text  = stringResource(R.string.onboarding_one_last_step),
                style = KidsTextStyles.cardSubtitle.copy(
                    color = OnboardingColors.NAME_SLIDE_ACCENT,
                    textAlign = TextAlign.Center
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
                        text  = stringResource(R.string.onboarding_whats_your_name),
                        style = KidsTextStyles.sectionTitle.copy(
                            color = Color.White,
                            textAlign = TextAlign.Center
                        ),
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text  = stringResource(R.string.onboarding_name_subtitle),
                        style = KidsTextStyles.caption.copy(
                            color = Color.White.copy(alpha = 0.65f),
                            textAlign = TextAlign.Center
                        ),
                    )
                    Spacer(Modifier.height(20.dp))
                    
                    // Name input and Emoji picker side by side
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        // Name input field (left side)
                        Column(modifier = Modifier.weight(1f)) {
                            OutlinedTextField(
                                value         = viewModel.nameInput,
                                onValueChange = viewModel::onNameChange,
                                modifier      = Modifier
                                    .fillMaxWidth()
                                    .height(56.dp),
                                textStyle     = KidsTextStyles.cardTitle.copy(
                                    textAlign = TextAlign.Center,
                                    color = Color.White
                                ),
                                placeholder = {
                                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                                        Text(
                                            text  = "Ishaan",
                                            style = KidsTextStyles.cardTitle.copy(
                                                color = Color.White.copy(alpha = 0.35f)
                                            ),
                                        )
                                    }
                                },
                                isError = viewModel.nameError.isNotEmpty(),
                                singleLine    = true,
                                shape         = RoundedCornerShape(14.dp),
                                colors        = OutlinedTextFieldDefaults.colors(
                                    focusedContainerColor   = Color.White.copy(alpha = 0.10f),
                                    unfocusedContainerColor = Color.White.copy(alpha = 0.06f),
                                    focusedBorderColor      = if (viewModel.nameError.isNotEmpty()) Color(0xFFEF4444) else OnboardingColors.NAME_SLIDE_ACCENT,
                                    unfocusedBorderColor    = if (viewModel.nameError.isNotEmpty()) Color(0xFFEF4444) else Color.White.copy(alpha = 0.20f),
                                    cursorColor             = OnboardingColors.NAME_SLIDE_ACCENT,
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
                            
                            // Error message
                            if (viewModel.nameError.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                Text(
                                    text = viewModel.nameError,
                                    style = KidsTextStyles.caption.copy(
                                        color = Color(0xFFEF4444)
                                    ),
                                )
                            }
                        }
                        
                        // Emoji picker button (right side)
                        Box(
                            modifier = Modifier
                                .size(56.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(Color.White.copy(alpha = 0.12f))
                                .border(1.5.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(14.dp))
                                .clickableNoRipple { showEmojiPicker = true },
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = viewModel.selectedEmoji,
                                fontSize = 28.sp,
                            )
                        }
                    }
                    
                    Spacer(Modifier.height(20.dp))
                    // Gradient button — same style as feature slide Next button
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .graphicsLayer { alpha = if (isEnabled && !viewModel.isLoading) 1f else 0.35f }
                            .shadow(
                                elevation = if (isEnabled && !viewModel.isLoading) 8.dp else 0.dp,
                                shape     = RoundedCornerShape(16.dp),
                                spotColor = OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.4f),
                            )
                            .clip(RoundedCornerShape(16.dp))
                            .background(
                                Brush.horizontalGradient(
                                    listOf(OnboardingColors.NAME_SLIDE_ACCENT, OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.75f))
                                )
                            )
                            .then(
                                if (isEnabled && !viewModel.isLoading) Modifier.clickableNoRipple {
                                    focusManager.clearFocus()
                                    viewModel.onConfirm(onComplete)
                                } else Modifier
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        if (viewModel.isLoading) {
                            // Loading indicator
                            val infiniteTransition = rememberInfiniteTransition(label = "loading")
                            val rotation by infiniteTransition.animateFloat(
                                initialValue = 0f,
                                targetValue = 360f,
                                animationSpec = infiniteRepeatable(tween(1000, easing = androidx.compose.animation.core.LinearEasing)),
                                label = "loadingRotation"
                            )
                            Box(
                                modifier = Modifier
                                    .size(24.dp)
                                    .border(2.dp, Color.White.copy(alpha = 0.3f), CircleShape)
                                    .border(2.dp, Color.White, CircleShape)
                                    .graphicsLayer {
                                        rotationZ = rotation
                                    }
                            )
                        } else {
                            Text(
                                text  = stringResource(R.string.onboarding_start_learning),
                                style = KidsTextStyles.buttonPrimary.copy(
                                    color = Color.White,
                                    letterSpacing = 0.3.sp
                                ),
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(28.dp))

            // Step dots
            StepDots(current = step, total = totalSteps, accentColor = OnboardingColors.NAME_SLIDE_ACCENT)

            Spacer(Modifier.height(20.dp))

            // Back link
            Text(
                text = stringResource(R.string.onboarding_back),
                modifier = Modifier.clickableNoRipple(onBack),
                style = KidsTextStyles.caption.copy(
                    color = Color.White.copy(alpha = 0.55f)
                ),
            )
        }
    }

    // Emoji picker dialog
    if (showEmojiPicker) {
        OnboardingEmojiPickerDialog(
            currentEmoji = viewModel.selectedEmoji,
            onEmojiSelected = { emoji ->
                viewModel.onEmojiChange(emoji)
            },
            onDismiss = { showEmojiPicker = false },
        )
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

// ── Emoji Picker Dialog ────────────────────────────────────────────────────────

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OnboardingEmojiPickerDialog(
    currentEmoji: String,
    onEmojiSelected: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val availableEmojis = listOf(
        "🦁", "🐯", "🐻", "🐼", "🐨", "🦊", "🐶", "🐱", "🐰",
        "🐹", "🐭", "🐷", "🐮", "🐸", "🐵", "🦉", "🦄", "🐙",
        "🦖", "🦕", "🐢", "🐝", "🦋", "🐞", "🚀", "⭐", "🌈", "🎈"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(OnboardingColors.NAME_SLIDE_BG)
                .border(2.dp, Color.White.copy(alpha = 0.2f), RoundedCornerShape(24.dp))
                .padding(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {} // Prevent dismiss when clicking inside
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Choose Your Avatar",
                style = KidsTextStyles.sectionTitle.copy(color = Color.White),
            )
            Spacer(Modifier.height(16.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                availableEmojis.forEach { emoji ->
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                if (currentEmoji == emoji) OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.3f)
                                else Color.White.copy(alpha = 0.10f)
                            )
                            .border(
                                width = if (currentEmoji == emoji) 2.dp else 1.dp,
                                color = if (currentEmoji == emoji) OnboardingColors.NAME_SLIDE_ACCENT
                                else Color.White.copy(alpha = 0.2f),
                                shape = CircleShape
                            )
                            .clickable(
                                interactionSource = remember { MutableInteractionSource() },
                                indication = null,
                                onClick = {
                                    onEmojiSelected(emoji)
                                    onDismiss()
                                }
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(emoji, fontSize = 28.sp)
                    }
                }
            }
        }
    }
}
