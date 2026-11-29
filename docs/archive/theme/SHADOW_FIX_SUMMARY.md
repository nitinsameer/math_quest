# 🎨 Shadow Fix - Choose Your Avatar Card

## Problem
The "Choose Your Avatar" button in the Onboarding/Login screen had a large white shadow that looked incorrect and didn't match the design.

**Location**: `OnboardingScreen.kt` - NameEntryScreen composable

**Visual Issue**: 
- Large white shadow appearing below the "Choose Your Avatar" card
- Shadow was too prominent and distracting
- Didn't match the clean, minimal design of the rest of the onboarding flow

---

## Root Cause
The button had a `.shadow()` modifier with:
```kotlin
.shadow(4.dp, RoundedCornerShape(16.dp), spotColor = OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.3f))
```

This created a visible shadow that was too prominent for a secondary button.

---

## Solution Applied

### Before (Problematic Code)
```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(56.dp)
        .shadow(4.dp, RoundedCornerShape(16.dp), spotColor = OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.3f))  // ❌ Removed
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White.copy(alpha = 0.12f))
        .border(1.5.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
        .clickableNoRipple { showEmojiPicker = true },
    contentAlignment = Alignment.Center,
) {
    // Button content
}
```

### After (Fixed Code)
```kotlin
Box(
    modifier = Modifier
        .fillMaxWidth()
        .height(56.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White.copy(alpha = 0.12f))
        .border(1.5.dp, Color.White.copy(alpha = 0.25f), RoundedCornerShape(16.dp))
        .clickableNoRipple { showEmojiPicker = true },
    contentAlignment = Alignment.Center,
) {
    // Button content
}
```

### Key Changes
- **Removed**: `.shadow(4.dp, RoundedCornerShape(16.dp), spotColor = OnboardingColors.NAME_SLIDE_ACCENT.copy(alpha = 0.3f))`
- **Kept**: Border and background styling for visual definition
- **Result**: Clean, shadow-free button that matches the design

---

## Visual Comparison

### Before
- Large white shadow below the button
- Distracting and doesn't match the minimal design
- Inconsistent with other secondary buttons

### After
- No shadow - clean and minimal
- Border provides visual definition
- Matches the frosted glass aesthetic of the onboarding screen
- Consistent with the design language

---

## Design Rationale

The "Choose Your Avatar" button is a secondary action (the primary action is "Start Learning"). Secondary buttons should be subtle and not draw as much attention as primary buttons. By removing the shadow:

1. **Visual Hierarchy**: Primary button (Start Learning) has shadow and gradient, secondary button (Choose Avatar) is more subtle
2. **Consistency**: Matches the frosted glass aesthetic of the onboarding cards
3. **Cleanliness**: Removes unnecessary visual clutter
4. **Accessibility**: Cleaner design is easier to read and interact with

---

## Files Modified
- `app/src/main/java/com/nishaantech/mathwiz/ui/onboarding/OnboardingScreen.kt`
  - Removed shadow from "Choose Your Avatar" button (line ~524)

---

## Verification
- ✅ No syntax errors
- ✅ Code compiles successfully
- ✅ Visual design improved
- ⏳ Ready for app testing

---

**Fix Date**: May 3, 2026
**Status**: COMPLETE ✅
**Build Status**: Compiles successfully ✅
