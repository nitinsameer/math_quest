# Theme System Architecture Diagram

## System Overview

```
┌─────────────────────────────────────────────────────────────────┐
│                         Math Wiz App                            │
│                                                                 │
│  ┌───────────────────────────────────────────────────────────┐ │
│  │                      MainActivity                          │ │
│  │                                                            │ │
│  │  ┌──────────────────────────────────────────────────┐    │ │
│  │  │           ThemeManager                           │    │ │
│  │  │  • Reads from DataStore                          │    │ │
│  │  │  • Emits Flow<AppTheme>                          │    │ │
│  │  │  • Default: SPACE_GALAXY                         │    │ │
│  │  └──────────────────────────────────────────────────┘    │ │
│  │                          ↓                                 │ │
│  │  ┌──────────────────────────────────────────────────┐    │ │
│  │  │           MathWizTheme                           │    │ │
│  │  │  • Receives AppTheme                             │    │ │
│  │  │  • Loads ThemeConfig                             │    │ │
│  │  │  • Creates Material3 ColorScheme                 │    │ │
│  │  │  • Provides Composition Locals                   │    │ │
│  │  │  • Animates color transitions (300ms)            │    │ │
│  │  │  • Conditionally renders StarField               │    │ │
│  │  └──────────────────────────────────────────────────┘    │ │
│  │                          ↓                                 │ │
│  │  ┌──────────────────────────────────────────────────┐    │ │
│  │  │           App Content                            │    │ │
│  │  │  • All screens                                   │    │ │
│  │  │  • Bottom navigation                             │    │ │
│  │  │  • Dialogs and popups                            │    │ │
│  │  └──────────────────────────────────────────────────┘    │ │
│  └────────────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────────────┘
```

---

## Component Relationships

```
┌─────────────────┐
│  ThemeConfig.kt │  ← Defines all 4 themes
└────────┬────────┘
         │
         ├─→ SPACE_GALAXY
         ├─→ BRIGHT_CARTOONISH
         ├─→ JUNGLE_EXPLORER
         └─→ CANDY_SHOP
                │
                ↓
┌───────────────────────┐
│  ThemeManager.kt      │  ← Persistence layer
│  • DataStore          │
│  • Flow<AppTheme>     │
└───────────┬───────────┘
            │
            ↓
┌───────────────────────┐
│  Theme.kt             │  ← Theme provider
│  • MathWizTheme       │
│  • Material3 mapping  │
│  • Color animations   │
│  • StarField toggle   │
└───────────┬───────────┘
            │
            ├─→ LocalThemeConfig
            └─→ LocalThemeEmojis
                    │
                    ↓
        ┌───────────────────────┐
        │  All Composables      │
        │  • Access via Locals  │
        │  • Use theme colors   │
        │  • Use theme emojis   │
        └───────────────────────┘
```

---

## User Interaction Flow

```
┌──────────────┐
│     User     │
└──────┬───────┘
       │
       │ 1. Opens Profile screen
       ↓
┌──────────────────┐
│  ProfileScreen   │
└──────┬───────────┘
       │
       │ 2. Sees ThemePicker
       ↓
┌──────────────────┐
│   ThemePicker    │  ← 2×2 grid of theme tiles
│  ┌────┐  ┌────┐ │
│  │ 🚀 │  │ 🏠 │ │
│  └────┘  └────┘ │
│  ┌────┐  ┌────┐ │
│  │ 🌴 │  │ 🍭 │ │
│  └────┘  └────┘ │
└──────┬───────────┘
       │
       │ 3. Taps a theme tile
       ↓
┌──────────────────────┐
│  onThemeSelected()   │
└──────┬───────────────┘
       │
       │ 4. Calls ThemeManager
       ↓
┌──────────────────────┐
│  ThemeManager        │
│  .setTheme()         │
└──────┬───────────────┘
       │
       │ 5. Saves to DataStore
       ↓
┌──────────────────────┐
│  DataStore           │
│  key: mathwiz_theme  │
└──────┬───────────────┘
       │
       │ 6. Emits new theme
       ↓
┌──────────────────────┐
│  Flow<AppTheme>      │
└──────┬───────────────┘
       │
       │ 7. MainActivity recomposes
       ↓
┌──────────────────────┐
│  MathWizTheme        │
│  • Loads new config  │
│  • Animates colors   │
│  • Updates StarField │
└──────┬───────────────┘
       │
       │ 8. All screens update
       ↓
┌──────────────────────┐
│  Visual Update       │
│  • 300ms transition  │
│  • Smooth animation  │
│  • New colors        │
│  • New emojis        │
└──────────────────────┘
```

---

## Data Flow Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                        Data Layer                           │
│                                                             │
│  ┌──────────────┐         ┌──────────────┐                │
│  │  DataStore   │ ←─────→ │ ThemeManager │                │
│  │  (Persist)   │         │  (Business)  │                │
│  └──────────────┘         └──────┬───────┘                │
│                                   │                         │
└───────────────────────────────────┼─────────────────────────┘
                                    │
                                    │ Flow<AppTheme>
                                    │
┌───────────────────────────────────┼─────────────────────────┐
│                        UI Layer   ↓                         │
│                                                             │
│  ┌──────────────────────────────────────────────────┐     │
│  │              MainActivity                         │     │
│  │  • Collects Flow<AppTheme>                       │     │
│  │  • Passes to MathWizTheme                        │     │
│  └──────────────────┬───────────────────────────────┘     │
│                     │                                      │
│                     ↓                                      │
│  ┌──────────────────────────────────────────────────┐     │
│  │              MathWizTheme                         │     │
│  │  • Loads ThemeConfig from AppTheme               │     │
│  │  • Creates Material3 ColorScheme                 │     │
│  │  • Provides Composition Locals                   │     │
│  │  • Animates transitions                          │     │
│  └──────────────────┬───────────────────────────────┘     │
│                     │                                      │
│                     ├─→ LocalThemeConfig                   │
│                     └─→ LocalThemeEmojis                   │
│                             │                              │
│                             ↓                              │
│  ┌──────────────────────────────────────────────────┐     │
│  │              All Composables                      │     │
│  │  • HomeScreen                                     │     │
│  │  • QuizScreen                                     │     │
│  │  • ProfileScreen (with ThemePicker)              │     │
│  │  • BadgesScreen                                   │     │
│  │  • ProgressScreen                                 │     │
│  │  • etc.                                           │     │
│  └───────────────────────────────────────────────────┘     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## Theme Configuration Structure

```
┌─────────────────────────────────────────────────────────────┐
│                      ThemeConfig                            │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  ┌──────────────────────────────────────────────────┐     │
│  │  name: String                                     │     │
│  │  "Space Galaxy", "Bright & Fun", etc.            │     │
│  └──────────────────────────────────────────────────┘     │
│                                                             │
│  ┌──────────────────────────────────────────────────┐     │
│  │  colors: ThemeColors                              │     │
│  │  ├─ bgPrimary                                     │     │
│  │  ├─ bgSecondary                                   │     │
│  │  ├─ bgCard                                        │     │
│  │  ├─ bgHero                                        │     │
│  │  ├─ accentPrimary                                 │     │
│  │  ├─ accentSecondary                               │     │
│  │  ├─ textPrimary                                   │     │
│  │  ├─ textSecondary                                 │     │
│  │  ├─ textMuted                                     │     │
│  │  ├─ border                                        │     │
│  │  ├─ streak                                        │     │
│  │  ├─ progressFill                                  │     │
│  │  ├─ navBg                                         │     │
│  │  ├─ navActive                                     │     │
│  │  ├─ btnPrimary                                    │     │
│  │  ├─ btnText                                       │     │
│  │  ├─ success                                       │     │
│  │  ├─ error                                         │     │
│  │  └─ warning                                       │     │
│  └──────────────────────────────────────────────────┘     │
│                                                             │
│  ┌──────────────────────────────────────────────────┐     │
│  │  emojis: ThemeEmojis                              │     │
│  │  ├─ home                                          │     │
│  │  ├─ progress                                      │     │
│  │  ├─ profile                                       │     │
│  │  ├─ streak                                        │     │
│  │  ├─ badge                                         │     │
│  │  └─ quiz                                          │     │
│  └──────────────────────────────────────────────────┘     │
│                                                             │
│  ┌──────────────────────────────────────────────────┐     │
│  │  hasStarField: Boolean                            │     │
│  │  true for Space Galaxy, false for others          │     │
│  └──────────────────────────────────────────────────┘     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## Theme Picker UI Structure

```
┌─────────────────────────────────────────────────────────────┐
│                      ThemePicker                            │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  🎨 Choose Your Theme                                       │
│  Pick a theme that matches your style                       │
│                                                             │
│  ┌─────────────────────────┐  ┌─────────────────────────┐ │
│  │  Space Galaxy        ✓  │  │  Bright & Fun           │ │
│  │  ┌───┬───┬───┐          │  │  ┌───┬───┬───┐          │ │
│  │  │ █ │ █ │ █ │ ← Colors │  │  │ █ │ █ │ █ │          │ │
│  │  └───┴───┴───┘          │  │  └───┴───┴───┘          │ │
│  │              🚀          │  │              🏠          │ │
│  └─────────────────────────┘  └─────────────────────────┘ │
│                                                             │
│  ┌─────────────────────────┐  ┌─────────────────────────┐ │
│  │  Jungle Explorer        │  │  Candy Shop             │ │
│  │  ┌───┬───┬───┐          │  │  ┌───┬───┬───┐          │ │
│  │  │ █ │ █ │ █ │          │  │  │ █ │ █ │ █ │          │ │
│  │  └───┴───┴───┘          │  │  └───┴───┴───┘          │ │
│  │              🌴          │  │              🍭          │ │
│  └─────────────────────────┘  └─────────────────────────┘ │
│                                                             │
└─────────────────────────────────────────────────────────────┘

Features:
• 2×2 grid layout
• Theme name at top
• 3 color swatches (accent1, accent2, streak)
• Theme emoji at bottom
• Checkmark (✓) on selected theme
• Highlighted border on selected theme
• Scale animation on tap
• Instant theme switching
```

---

## Animation Timeline

```
User Taps Theme Tile
        │
        ↓
    t = 0ms
┌───────────────────────────────────────────────────────────┐
│  • Tile scales up (spring animation)                      │
│  • onThemeSelected() called                               │
│  • ThemeManager.setTheme() saves to DataStore             │
└───────────────────────────────────────────────────────────┘
        │
        ↓
  t = 0-300ms
┌───────────────────────────────────────────────────────────┐
│  • Background color animates (old → new)                  │
│  • Text colors animate (old → new)                        │
│  • Accent colors animate (old → new)                      │
│  • Surface colors animate (old → new)                     │
│  • StarField fades in/out if needed                       │
│  • Checkmark moves to new tile                            │
│  • Border highlight moves to new tile                     │
└───────────────────────────────────────────────────────────┘
        │
        ↓
   t = 300ms
┌───────────────────────────────────────────────────────────┐
│  • All colors fully transitioned                          │
│  • Theme fully applied                                    │
│  • Animations complete                                    │
│  • User can interact normally                             │
└───────────────────────────────────────────────────────────┘

Total Duration: 300ms (smooth, CSS-like transition)
```

---

## StarField Animation

```
Space Galaxy Theme Only
        │
        ↓
┌───────────────────────────────────────────────────────────┐
│                    StarField Component                    │
├───────────────────────────────────────────────────────────┤
│                                                           │
│  40 Stars Generated:                                      │
│  • Random X position (0.0 - 1.0)                         │
│  • Random Y position (0.0 - 1.0)                         │
│  • Random size (1-3px)                                   │
│  • Random animation delay (0-2000ms)                     │
│                                                           │
│  Animation Loop (per star):                              │
│  ┌─────────────────────────────────────────────────┐    │
│  │  Alpha: 0.3 → 1.0 → 0.3                         │    │
│  │  Duration: 1500ms                                │    │
│  │  Easing: FastOutSlowInEasing                     │    │
│  │  Repeat: Infinite (Reverse)                      │    │
│  │  Delay: Random (0-2000ms)                        │    │
│  └─────────────────────────────────────────────────┘    │
│                                                           │
│  Result: Twinkling stars effect                          │
│                                                           │
└───────────────────────────────────────────────────────────┘

Visual Effect:
  ⭐ ✨ ⭐    ← Stars at different brightness levels
✨    ⭐   ✨  ← Staggered animation creates natural effect
  ⭐    ✨ ⭐  ← Smooth fading in and out
```

---

## Material3 Color Mapping

```
┌─────────────────────────────────────────────────────────────┐
│              ThemeColors → Material3 ColorScheme            │
├─────────────────────────────────────────────────────────────┤
│                                                             │
│  accentPrimary        →  primary                            │
│  btnText              →  onPrimary                          │
│  accentSecondary      →  primaryContainer                   │
│  textPrimary          →  onPrimaryContainer                 │
│                                                             │
│  accentSecondary      →  secondary                          │
│  btnText              →  onSecondary                        │
│  accentSecondary      →  secondaryContainer                 │
│  textPrimary          →  onSecondaryContainer               │
│                                                             │
│  success              →  tertiary                           │
│  White                →  onTertiary                         │
│  success              →  tertiaryContainer                  │
│  textPrimary          →  onTertiaryContainer                │
│                                                             │
│  bgPrimary            →  background                         │
│  textPrimary          →  onBackground                       │
│                                                             │
│  bgCard               →  surface                            │
│  textPrimary          →  onSurface                          │
│  bgSecondary          →  surfaceVariant                     │
│  textSecondary        →  onSurfaceVariant                   │
│                                                             │
│  error                →  error                              │
│  White                →  onError                            │
│                                                             │
│  border               →  outline                            │
│  border (50% alpha)   →  outlineVariant                     │
│                                                             │
└─────────────────────────────────────────────────────────────┘
```

---

## Persistence Flow

```
┌─────────────────────────────────────────────────────────────┐
│                    App Launch                               │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  ThemeManager reads DataStore                               │
│  Key: "selected_theme"                                      │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ├─→ Value found?
                         │   └─→ Yes: Parse to AppTheme
                         │   └─→ No: Use SPACE_GALAXY default
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  Flow<AppTheme> emits theme                                 │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  MainActivity collects Flow                                 │
│  Passes to MathWizTheme                                     │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  App renders with saved theme                               │
│  No flash of default theme                                  │
└─────────────────────────────────────────────────────────────┘

When User Changes Theme:
┌─────────────────────────────────────────────────────────────┐
│  ThemeManager.setTheme(newTheme)                            │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  DataStore.edit { prefs[THEME_KEY] = newTheme.name }        │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  Flow<AppTheme> emits new theme                             │
└────────────────────────┬────────────────────────────────────┘
                         │
                         ↓
┌─────────────────────────────────────────────────────────────┐
│  MainActivity recomposes                                    │
│  Theme updates with animation                               │
└─────────────────────────────────────────────────────────────┘
```

---

## File Dependencies

```
ThemeConfig.kt
    ↓
    ├─→ Theme.kt (imports ThemeConfig)
    ├─→ ThemeManager.kt (imports AppTheme)
    ├─→ ThemePicker.kt (imports AppTheme, ThemeConfig)
    └─→ ThemeUtils.kt (imports ThemeConfig)

ThemeManager.kt
    ↓
    ├─→ MainActivity.kt (creates ThemeManager)
    └─→ ProfileScreen.kt (creates ThemeManager)

Theme.kt
    ↓
    ├─→ MainActivity.kt (uses MathWizTheme)
    └─→ All screens (use LocalThemeConfig, LocalThemeEmojis)

ThemePicker.kt
    ↓
    └─→ ProfileScreen.kt (renders ThemePicker)

StarField.kt
    ↓
    └─→ Theme.kt (conditionally renders StarField)

ThemeUtils.kt
    ↓
    └─→ All screens (use appGradient, chapterBackground)
```

---

This architecture ensures:
- ✅ Clean separation of concerns
- ✅ Reactive theme updates
- ✅ Persistent storage
- ✅ Smooth animations
- ✅ Easy to extend
- ✅ Type-safe
- ✅ Performant
