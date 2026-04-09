package com.nishaantech.englishquest.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val AppColorScheme = lightColorScheme(
    primary = OceanDeep,
    onPrimary = BgCard,
    primaryContainer = SkyBlue,
    secondary = GrassGreen,
    tertiary = PurpleFun,
    background = BgLight,
    surface = BgCard,
    onBackground = TextDark,
    onSurface = TextDark,
    error = CoralRed
)

@Composable
fun EnglishQuestTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = AppColorScheme,
        typography = Typography,
        content = content
    )
}
