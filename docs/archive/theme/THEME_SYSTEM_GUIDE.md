# Math Wiz Theme System Guide

## Overview

The Math Wiz app now features a comprehensive theme management system that allows users to switch between 4 distinct visual themes instantly. All theme changes are purely frontend - no backend, API, or business logic modifications.

## Available Themes

### 1. **Space Galaxy Adventure** (Default)
- **Colors**: Deep navy backgrounds (#0a0a2e), purple accents (#7c3aed), soft highlights (#a78bfa)
- **Special Feature**: Animated twinkling star background
- **Emojis**: 🚀 🪐 ⭐ 🌌 🌟 🛸
- **Vibe**: Cosmic, mysterious, adventurous

### 2. **Bright & Cartoonish**
- **Colors**: White surfaces, Duolingo-style green (#58cc02), blue accents (#1cb0f6), orange streaks (#f5a623)
- **Special Feature**: High contrast, bold and chunky design
- **Emojis**: 🏠 📊 👤 🔥 🏆 📝
- **Vibe**: Energetic, playful, motivating

### 3. **Jungle Explorer**
- **Colors**: Dark forest backgrounds (#1a2e1a), lime green accents (#7dca5a), earthy borders (#3a5c3a)
- **Special Feature**: Nature-inspired palette
- **Emojis**: 🌴 🦁 🌿 🦎 🏝️ 🐍
- **Vibe**: Natural, adventurous, organic

### 4. **Candy Shop**
- **Colors**: Soft pink backgrounds (#fff0f8), hot pink accents (#ff69b4), pastel borders (#ffd6ec)
- **Special Feature**: Sweet, dessert-inspired colors
- **Emojis**: 🍭 🍰 🍬 🍩 🧁 🍪
- **Vibe**: Sweet, fun, delightful

## Architecture

### Core Components

#### 1. **ThemeConfig.kt**
Defines the theme data structure and all 4 theme configurations:
- `AppTheme` enum: Theme identifiers
- `ThemeColors`: All color values for a theme
- `ThemeEmojis`: Emoji sets per theme
- `ThemeConfig`: Complete theme configuration
- `ThemeConfigs` object: Houses all theme definitions

#### 2. **ThemeManager.kt**
Handles theme persistence using DataStore:
- Saves selected theme to `mathwiz_theme` preference
- Provides `Flow<AppTheme>` for reactive theme updates
- Defaults to `SPACE_GALAXY` theme

#### 3. **Theme.kt**
Main theme provider with Material3 integration:
- `MathWizTheme` composable wraps entire app
- Converts theme colors to Material3 ColorScheme
- Provides `LocalThemeConfig` and `LocalThemeEmojis` composition locals
- Includes 300ms animated color transitions for smooth theme switching
- Conditionally renders StarField for Space Galaxy theme

#### 4. **ThemePicker.kt**
User-facing theme selection UI:
- 2×2 grid of theme preview tiles
- Each tile shows: theme name, color swatches, emoji, checkmark if selected
- Instant theme switching on tap
- Animated scale effect on selection
- Highlighted border for active theme

#### 5. **StarField.kt**
Animated background for Space Galaxy theme:
- Renders 40 stars with random positions and sizes (1-3px)
- Staggered twinkle animation (1500ms duration)
- Alpha ranges from 0.3 to 1.0 for subtle effect
- Positioned behind all content (z-index: 0)

#### 6. **ThemeUtils.kt**
Theme-aware utility functions:
- `appGradient()`: Creates gradients from theme colors
- `chapterBackground()`: Adjusts opacity based on theme brightness
- `Color.luminance()`: Calculates color brightness

### Integration Points

#### MainActivity.kt
```kotlin
val themeManager = ThemeManager(this)
val currentTheme by themeManager.currentTheme.collectAsState(initial = AppTheme.SPACE_GALAXY)

MathWizTheme(appTheme = currentTheme) {
    // App content
}
```

#### ProfileScreen.kt
```kotlin
val themeManager = remember { ThemeManager(context) }
val currentTheme by themeManager.currentTheme.collectAsState(initial = AppTheme.SPACE_GALAXY)
val coroutineScope = rememberCoroutineScope()

ThemePicker(
    currentTheme = currentTheme,
    onThemeSelected = { newTheme ->
        coroutineScope.launch {
            themeManager.setTheme(newTheme)
        }
    },
)
```

## Theme Color Variables

Each theme defines these color properties:

### Backgrounds
- `bgPrimary`: Main app background
- `bgSecondary`: Secondary surfaces
- `bgCard`: Card/container backgrounds
- `bgHero`: Hero section backgrounds

### Accents
- `accentPrimary`: Primary brand color
- `accentSecondary`: Secondary accent color

### Text
- `textPrimary`: Main text color
- `textSecondary`: Secondary text
- `textMuted`: Muted/hint text

### UI Elements
- `border`: Border colors
- `streak`: Streak indicator color
- `progressFill`: Progress bar fill
- `navBg`: Navigation background
- `navActive`: Active navigation item
- `btnPrimary`: Primary button color
- `btnText`: Button text color

### Status Colors
- `success`: Success state color
- `error`: Error state color
- `warning`: Warning state color

## Smooth Transitions

Theme switching includes 300ms animated transitions for:
- Background colors
- Text colors
- Accent colors
- Surface colors

This creates a smooth, CSS-like transition effect when switching themes.

## Usage in Components

### Accessing Theme Colors
```kotlin
@Composable
fun MyComponent() {
    val themeConfig = LocalThemeConfig.current
    val colors = themeConfig.colors
    
    Box(
        modifier = Modifier.background(colors.bgCard)
    ) {
        Text(
            text = "Hello",
            color = colors.textPrimary
        )
    }
}
```

### Accessing Theme Emojis
```kotlin
@Composable
fun MyComponent() {
    val emojis = LocalThemeEmojis.current
    
    Text(text = emojis.home) // Shows theme-specific emoji
}
```

### Using Material3 Colors
```kotlin
@Composable
fun MyComponent() {
    // Material3 colors are automatically mapped from theme
    Box(
        modifier = Modifier.background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = "Hello",
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}
```

## Persistence

- Theme selection is saved to DataStore under key `selected_theme`
- Persists across app restarts
- Defaults to Space Galaxy if no preference is saved
- Uses Kotlin Flow for reactive updates

## Performance Considerations

1. **StarField Optimization**: Uses a single infinite transition for all stars
2. **Color Animations**: Only animates key colors to minimize recomposition
3. **Theme Config**: Immutable data structures prevent unnecessary recalculations
4. **Composition Locals**: Efficient theme propagation without prop drilling

## Future Enhancements

Potential additions (not implemented):
- Custom theme creation
- Theme scheduling (auto-switch based on time)
- More theme options
- Per-screen theme overrides
- Theme import/export

## Testing the Theme System

1. Open the app
2. Navigate to Profile screen (bottom navigation)
3. Scroll to "Choose Your Theme" section
4. Tap any theme tile to switch instantly
5. Navigate through different screens to see theme applied everywhere
6. Restart app to verify theme persistence

## Constraints Followed

✅ **Frontend Only**: No backend, API, or data model changes
✅ **No Logic Changes**: Business logic, navigation, and calculations untouched
✅ **Pure Visual**: Only colors, emojis, and visual effects modified
✅ **Instant Switching**: One tap = immediate theme change
✅ **Smooth Transitions**: 300ms animated color transitions
✅ **Persistent**: Theme saved and restored across sessions
✅ **Material3 Integration**: Seamless integration with existing Material Design

## File Summary

### New Files
- `ThemePicker.kt`: Theme selection UI component

### Modified Files
- `ThemeConfig.kt`: Already existed, defines all 4 themes
- `ThemeManager.kt`: Already existed, handles persistence
- `Theme.kt`: Added color animations for smooth transitions
- `ThemeUtils.kt`: Updated to use theme system
- `StarField.kt`: Optimized animation performance
- `MainActivity.kt`: Integrated theme provider
- `ProfileScreen.kt`: Added ThemePicker component

### Unchanged
- All data models, repositories, ViewModels
- Navigation structure
- Business logic (XP, badges, scoring)
- API/backend integration
- Quiz functionality
- Authentication/user management
