package com.nishaantech.mathwiz.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.nishaantech.mathwiz.R

// Bundled fonts - guaranteed to work offline
// Display font - Baloo 2 (playful, rounded, perfect for headings)
val FredokaOneFontFamily = FontFamily(
    Font(R.font.baloo2_regular, FontWeight.Normal),
    Font(R.font.baloo2_medium, FontWeight.Medium),
    Font(R.font.baloo2_semibold, FontWeight.SemiBold),
    Font(R.font.baloo2_bold, FontWeight.Bold),
    Font(R.font.baloo2_extrabold, FontWeight.ExtraBold),
)

// Body font - Quicksand (clean, rounded, excellent readability)
val NunitoFontFamily = FontFamily(
    Font(R.font.quicksand_light, FontWeight.Light),
    Font(R.font.quicksand_regular, FontWeight.Normal),
    Font(R.font.quicksand_medium, FontWeight.Medium),
    Font(R.font.quicksand_semibold, FontWeight.SemiBold),
    Font(R.font.quicksand_bold, FontWeight.Bold),
)

val MathWizTypography = Typography(
    displayLarge   = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 72.sp, lineHeight = 80.sp, letterSpacing = (-0.25).sp),
    displayMedium  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 60.sp, lineHeight = 68.sp),
    displaySmall   = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 48.sp, lineHeight = 56.sp),
    headlineLarge  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 44.sp, lineHeight = 52.sp),
    headlineMedium = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 40.sp, lineHeight = 48.sp),
    headlineSmall  = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Normal, fontSize = 36.sp, lineHeight = 44.sp),
    titleLarge     = TextStyle(fontFamily = FredokaOneFontFamily, fontWeight = FontWeight.Bold,      fontSize = 32.sp, lineHeight = 40.sp),
    titleMedium    = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.SemiBold,  fontSize = 24.sp, lineHeight = 32.sp, letterSpacing = 0.15.sp),
    titleSmall     = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Medium,    fontSize = 22.sp, lineHeight = 28.sp, letterSpacing = 0.1.sp),
    bodyLarge      = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Normal,    fontSize = 20.sp, lineHeight = 28.sp, letterSpacing = 0.5.sp),
    bodyMedium     = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Normal,    fontSize = 18.sp, lineHeight = 26.sp, letterSpacing = 0.25.sp),
    bodySmall      = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Normal,    fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.4.sp),
    labelLarge     = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.SemiBold,  fontSize = 18.sp, lineHeight = 26.sp, letterSpacing = 0.1.sp),
    labelMedium    = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.SemiBold,  fontSize = 16.sp, lineHeight = 24.sp, letterSpacing = 0.5.sp),
    labelSmall     = TextStyle(fontFamily = NunitoFontFamily, fontWeight = FontWeight.Medium,    fontSize = 15.sp, lineHeight = 22.sp, letterSpacing = 0.5.sp),
)


