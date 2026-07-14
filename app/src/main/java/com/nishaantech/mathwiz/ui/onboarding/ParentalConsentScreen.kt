package com.nishaantech.mathwiz.ui.onboarding

import android.app.Activity
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowCompat
import com.google.firebase.analytics.FirebaseAnalytics
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.nishaantech.mathwiz.MathWizApp
import com.nishaantech.mathwiz.R
import com.nishaantech.mathwiz.ui.theme.EmojiSizes
import com.nishaantech.mathwiz.ui.theme.KidsTextStyles
import com.nishaantech.mathwiz.ui.theme.OnboardingColors
import kotlinx.coroutines.launch

@Composable
fun ParentalConsentScreen(
    onConsentGiven: () -> Unit,
) {
    val context = LocalContext.current
    val scope   = rememberCoroutineScope()
    val repo    = remember {
        dagger.hilt.android.EntryPointAccessors.fromApplication(
            context.applicationContext,
            com.nishaantech.mathwiz.di.RepositoryEntryPoint::class.java
        ).playerRepository()
    }

    var parentChecked    by remember { mutableStateOf(false) }
    var privacyChecked   by remember { mutableStateOf(false) }
    var analyticsChecked by remember { mutableStateOf(false) }

    val canProceed = parentChecked && privacyChecked

    // Status bar dark
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window
            if (window != null) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = false
            }
        }
    }
    
    // ✅ PHASE 4: Track onboarding funnel - onboarding_started
    SideEffect {
        com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent("onboarding_started", mapOf(
            "source" to "parental_consent_screen"
        ))
    }

    // Subtle mascot wobble
    val infiniteTransition = rememberInfiniteTransition(label = "mascot")
    val wobble by infiniteTransition.animateFloat(
        initialValue = -4f,
        targetValue = 4f,
        animationSpec = infiniteRepeatable(
            tween(2000, easing = FastOutSlowInEasing),
            RepeatMode.Reverse
        ),
        label = "wobble",
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(OnboardingColors.CONSENT_BG)
            // Same dot-grid pattern as onboarding slides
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
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 28.dp)
                .padding(top = 24.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            // ── Top Section: Logo and Title ──
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                // ── Mascot ──
                Image(
                    painter            = painterResource(R.drawable.brightminds_mascot),
                    contentDescription = stringResource(R.string.onboarding_brightminds),
                    contentScale       = ContentScale.Fit,
                    modifier           = Modifier
                        .size(100.dp)
                        .graphicsLayer {
                            transformOrigin = androidx.compose.ui.graphics.TransformOrigin.Center
                            rotationZ = wobble
                        },
                )

                Spacer(Modifier.height(16.dp))

                // ── BrightMinds Branding ──
                Text(
                    text = buildAnnotatedString {
                        withStyle(SpanStyle(color = Color.White)) { append("Bright") }
                        withStyle(SpanStyle(color = Color(0xFFFFE066))) { append("Minds") }
                    },
                    style = KidsTextStyles.heroName.copy(textAlign = TextAlign.Center),
                )

                Spacer(Modifier.height(12.dp))

                // ── Title ──
                Text(
                    text = buildAnnotatedString {
                        val parts = stringResource(R.string.consent_parent_guardian).split(" / ")
                        withStyle(SpanStyle(color = Color.White)) { append(parts[0]) }
                        withStyle(SpanStyle(color = Color(0xFFFFE066))) { append(" / ${parts[1]}") }
                    },
                    style = KidsTextStyles.heroName.copy(textAlign = TextAlign.Center, fontSize = 24.sp),
                )
                Spacer(Modifier.height(6.dp))
                Text(
                    text  = stringResource(R.string.consent_required_title),
                    style = KidsTextStyles.cardSubtitle.copy(
                        color = Color(0xFF9F67FF),
                        textAlign = TextAlign.Center
                    ),
                )
            }

            Spacer(Modifier.height(20.dp))

            // ── Info card ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.07f))
                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))
                    .padding(16.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    InfoRow(icon = "👧", text = stringResource(R.string.consent_info_age))
                    InfoRow(icon = "🔒", text = stringResource(R.string.consent_info_data))
                    InfoRow(icon = "📱", text = stringResource(R.string.consent_info_ads))
                    InfoRow(icon = "🌐", text = stringResource(R.string.consent_info_offline))
                }
            }

            Spacer(Modifier.height(16.dp))

            // ── Consent checkboxes ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .background(Color.White.copy(alpha = 0.07f))
                    .border(1.dp, Color.White.copy(alpha = 0.12f), RoundedCornerShape(24.dp))
                    .padding(16.dp),
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ConsentCheckRow(
                        checked   = parentChecked,
                        onChecked = { parentChecked = it },
                        label     = stringResource(R.string.consent_parent_check),
                        required  = true,
                    )

                    ConsentCheckRow(
                        checked   = privacyChecked,
                        onChecked = { privacyChecked = it },
                        label     = stringResource(R.string.consent_privacy_check),
                        required  = true,
                    )

                    ConsentCheckRow(
                        checked   = analyticsChecked,
                        onChecked = { analyticsChecked = it },
                        label     = stringResource(R.string.consent_analytics_check),
                        required  = false,
                    )
                }
            }

            Spacer(Modifier.height(8.dp))

            // Required fields note
            Text(
                text  = stringResource(R.string.consent_required_note),
                style = KidsTextStyles.microLabel.copy(
                    color = Color.White.copy(alpha = 0.40f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 4.dp),
            )

            Spacer(Modifier.height(20.dp))

            // ── Agree button ──
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .graphicsLayer { alpha = if (canProceed) 1f else 0.35f }
                    .shadow(
                        elevation = if (canProceed) 8.dp else 0.dp,
                        shape     = RoundedCornerShape(16.dp),
                        spotColor = OnboardingColors.CONSENT_ACCENT.copy(alpha = 0.4f),
                    )
                    .clip(RoundedCornerShape(16.dp))
                    .background(
                        Brush.horizontalGradient(
                            listOf(OnboardingColors.CONSENT_ACCENT, Color(0xFF9F67FF))
                        )
                    )
                    .then(
                        if (canProceed) Modifier.clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication        = null,
                        ) {
                            scope.launch {
                                // ✅ PHASE 4: Track onboarding funnel
                                com.nishaantech.mathwiz.util.FirebaseAnalyticsManager.logEvent(
                                    "parental_consent_given",
                                    mapOf(
                                        "consent_type" to if (analyticsChecked) "full" else "crashlytics_only"
                                    )
                                )
                                
                                // Save onboarding start time
                                repo.saveOnboardingStartTime()
                                
                                // Save parental consent to PlayerRepository (single source of truth)
                                repo.saveConsentGiven()

                                // Save analytics consent separately
                                repo.saveAnalyticsConsent(analyticsChecked)

                                // ✅ Enable Firebase Analytics if consent was given
                                if (analyticsChecked) {
                                    val analytics = FirebaseAnalytics.getInstance(context)
                                    analytics.setAnalyticsCollectionEnabled(true)
                                    com.nishaantech.mathwiz.util.Logger.info("ParentalConsentScreen", "✅ Firebase Analytics enabled with consent")
                                }

                                // ✅ Enable Firebase Crashlytics (always enabled after consent for crash monitoring)
                                val crashlytics = FirebaseCrashlytics.getInstance()
                                crashlytics.setCrashlyticsCollectionEnabled(true)
                                com.nishaantech.mathwiz.util.Logger.info("ParentalConsentScreen", "✅ Firebase Crashlytics enabled")

                                onConsentGiven()
                            }
                        } else Modifier
                    ),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text  = stringResource(R.string.consent_i_agree),
                    style = KidsTextStyles.buttonPrimary.copy(
                        color = Color.White,
                        letterSpacing = 0.3.sp
                    ),
                )
            }

            Spacer(Modifier.height(16.dp))

            // Fine print
            Text(
                text      = stringResource(R.string.consent_agree_disclaimer),
                style     = KidsTextStyles.finePrint.copy(
                    color = Color.White.copy(alpha = 0.35f),
                    textAlign = TextAlign.Center
                ),
                modifier  = Modifier.fillMaxWidth(),
            )
        }
    }
}

// ── Sub-composables ──

@Composable
private fun InfoRow(icon: String, text: String) {
    Row(
        verticalAlignment    = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Box(
            modifier = Modifier
                .size(36.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(OnboardingColors.CONSENT_ACCENT.copy(alpha = 0.18f)),
            contentAlignment = Alignment.Center,
        ) {
            Text(icon, fontSize = EmojiSizes.SMALL.sp)
        }
        Text(
            text     = text,
            modifier = Modifier.weight(1f),
            style    = KidsTextStyles.microLabel.copy(
                color = Color.White.copy(alpha = 0.85f)
            ),
        )
    }
}

@Composable
private fun ConsentCheckRow(
    checked: Boolean,
    onChecked: (Boolean) -> Unit,
    label: String,
    required: Boolean,
) {
    Row(
        verticalAlignment    = Alignment.Top,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier             = Modifier
            .fillMaxWidth()
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication        = null,
            ) { onChecked(!checked) },
    ) {
        // Minimum touch target size of 48dp for accessibility
        Box(
            modifier = Modifier.size(48.dp),
            contentAlignment = Alignment.Center
        ) {
            Checkbox(
                checked      = checked,
                onCheckedChange = onChecked,
                colors       = CheckboxDefaults.colors(
                    checkedColor   = OnboardingColors.CONSENT_ACCENT,
                    uncheckedColor = Color.White.copy(alpha = 0.40f),
                    checkmarkColor = Color.White,
                ),
                modifier = Modifier.size(24.dp),
            )
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text  = buildAnnotatedString {
                    append(label)
                    if (required) {
                        withStyle(SpanStyle(color = Color(0xFFFF6B6B))) { append(" *") }
                    }
                },
                style = KidsTextStyles.microLabel.copy(
                    color = Color.White.copy(alpha = 0.85f)
                ),
            )
        }
    }
}
