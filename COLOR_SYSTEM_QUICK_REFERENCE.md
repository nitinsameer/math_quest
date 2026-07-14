# 🎨 MathQuest Color System — Quick Reference

## The 3-Minute Summary

**Problem:** App has solid centralized themes but uses 114 hardcoded badge colors + scattered component colors  
**Solution:** Centralize everything into themed color palettes  
**Benefit:** Premium-feeling, maintainable, fully theme-responsive color system

---

## Color Objects Reference

| Object | Purpose | Usage | Centralized? |
|--------|---------|-------|-------------|
| `SemanticColors` | Status feedback (success, error, warning) | Error messages, validation | ✅ YES |
| `ThemeColorPalettes` (5 themes) | Main UI colors per theme | Cards, buttons, text, backgrounds | ✅ YES |
| `BadgeColorPalette` | Badge background colors (114 colors) | Badge tiles, achievements | ✅ NEEDS FIX |
| `RewardColors` | Celebration screen colors | Level up, rewards, milestones | ✅ NEEDS FIX |
| `OnboardingColors` | Onboarding flow colors | Tutorial slides, consent screens | ✅ YES |
| `SubjectColors` | Subject identifiers (Math, English, etc.) | Subject badges, icons | ✅ YES |
| `AnimationColors` | Confetti, celebration animations | Festive effects | ✅ YES |
| `GradientColors` | Gradient start/end pairs | Banners, backgrounds | ✅ YES |

---

## How to Use (Right Way vs Wrong Way)

### ❌ WRONG: Hardcoded Color
```kotlin
Text("Hello", color = Color(0xFF6C35DE)) // Hardcoded purple
```

### ✅ RIGHT: Theme-Aware
```kotlin
val theme = LocalAppTheme.current
Text("Hello", color = theme.colors.textPrimary)
```

### ✅ RIGHT: Semantic Color
```kotlin
Box(
    modifier = Modifier.background(SemanticColors.SUCCESS)
)
```

### ✅ RIGHT: Badge Color
```kotlin
Badge(..., BadgeColorPalette.MATH_CH1, ...)
```

---

## What Each Phase Fixes

### Phase 1: Badge Colors ⚠️ (114 instances)
**Before:** `Color(0xFF6C35DE)` → **After:** `BadgeColorPalette.MATH_CH1`

### Phase 2: LevelUp Dialog ⚠️ (celebration colors)
**Before:** `Color(0xFFFFD700)` → **After:** `RewardColors.CELEBRATION_GOLD`

### Phase 3: Component Hardcodes ⚠️ (HintButton, QuizScreen)
**Before:** `Color(0xFFF59E0B)` → **After:** `theme.colors.accentPrimary`

### Phase 4: Documentation ✅ (team guidelines)
**Before:** No guidelines → **After:** COLOR_GUIDELINES.md + accessibility notes

---

## Five Themes at a Glance

| Theme | Emoji | Primary Accent | BG Color | Feel |
|-------|-------|----------------|----------|------|
| **Classic** | 🧙 | Purple `#6C35DE` | Cream `#FFFBF4` | Warm, academic |
| **Space** | 🌌 | Purple `#7C3AED` | Dark `#0A0A2E` | Magical, cosmic |
| **Cartoonish** | ☀️ | Green `#58CC02` | Light `#FFF8E7` | Bright, playful |
| **Jungle** | 🌿 | Green `#7DCA5A` | Dark `#1A2E1A` | Natural, adventurous |
| **Candy** | 🍭 | Pink `#FF69B4` | Light `#FFF0F8` | Playful, sweet |

**All colors MUST work on all 5 themes.**

---

## Color Safety Rules

### ⚠️ DO NOT:
- Hardcode `Color(0xFF...)` anywhere except Colors.kt
- Use the same color for different semantic meanings
- Apply colors without checking theme compatibility
- Ignore accessibility (contrast, color blindness)

### ✅ DO:
- Always import from `Colors.kt`
- Use theme-aware colors: `theme.colors.*`
- Use semantic colors for feedback: `SemanticColors.*`
- Test on all 5 themes before committing
- Document new colors with contrast ratios

---

## Common Color Tasks

### Task: Show a success message
```kotlin
Box(
    modifier = Modifier.background(SemanticColors.SUCCESS.copy(alpha = 0.1f))
) {
    Text("Well done!", color = SemanticColors.SUCCESS)
}
```

### Task: Create a button that matches the theme
```kotlin
val theme = LocalAppTheme.current
Button(
    modifier = Modifier.background(theme.colors.btnPrimary),
    colors = ButtonDefaults.buttonColors(containerColor = theme.colors.btnPrimary)
) {
    Text("Click me", color = theme.colors.btnText)
}
```

### Task: Add a themed card
```kotlin
val theme = LocalAppTheme.current
Card(
    colors = CardDefaults.cardColors(containerColor = theme.colors.bgCard),
    modifier = Modifier.border(1.dp, theme.colors.border, RoundedCornerShape(16.dp))
) {
    Text("Content", color = theme.colors.textPrimary)
}
```

### Task: Create a reward badge
```kotlin
Box(
    modifier = Modifier
        .background(BadgeColorPalette.MATH_CH1, RoundedCornerShape(16.dp))
        .padding(16.dp)
) {
    Text("⭐ Math Master", color = Color.White)
}
```

---

## Accessibility Checklist

Before shipping any colored UI:
- [ ] Text readable on theme backgrounds (4.5:1 contrast minimum)
- [ ] Works on all 5 themes (not just one)
- [ ] Color is not the only way to convey info (use icons/text too)
- [ ] Tested with small font sizes (9sp)
- [ ] No harsh or overstimulating colors

---

## Where to Find What

| Need | File | Object |
|------|------|--------|
| Success/error colors | Colors.kt | SemanticColors |
| Theme background | Colors.kt | ThemeColorPalettes |
| Theme accent | Colors.kt | ThemeColorPalettes |
| Badge color | Colors.kt | BadgeColorPalette |
| Celebration color | Colors.kt | RewardColors |
| Subject icon color | Colors.kt | SubjectColors |
| Confetti color | Colors.kt | AnimationColors |

---

## Import Statements

```kotlin
// Always import from theme
import com.nishaantech.mathwiz.ui.theme.Colors
import com.nishaantech.mathwiz.ui.theme.LocalAppTheme
import com.nishaantech.mathwiz.ui.theme.SemanticColors
import com.nishaantech.mathwiz.ui.theme.BadgeColorPalette
import com.nishaantech.mathwiz.ui.theme.RewardColors
```

---

## FAQ

**Q: Can I create my own color?**  
A: No. Always use Colors.kt. If you need a new color, add it to the appropriate object in Colors.kt.

**Q: What if a color doesn't work on one theme?**  
A: Test on all 5 themes during development. If it fails, choose a different color or document the limitation.

**Q: Can I use Color.Red or Color.Blue?**  
A: No. Always use theme tokens or semantic colors.

**Q: How do I handle dark/light mode?**  
A: MathQuest uses 5 custom themes (not system light/dark). All colors are pre-defined for each theme.

**Q: What about color animations?**  
A: Use AnimationColors for confetti, RewardColors for celebration effects, theme colors for UI transitions.

---

## Status: READY FOR IMPLEMENTATION

- ✅ BadgeColorPalette ready to add
- ✅ RewardColors ready to add  
- ✅ 3 components identified for color fixes
- ✅ All phases low-risk (references only, no logic changes)
- ✅ Documentation templates ready

**Next Step:** Start Phase 1 (badge centralization)

