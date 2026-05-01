# 🎨 UI/UX Fixes Implementation Guide

**Priority**: HIGH  
**Estimated Time**: 6-8 hours  
**Status**: Ready for Implementation

---

## Issue #1: Login Page - Add Gender Selection (Boy/Girl)

### Current State
- Only name input field
- No gender selection

### Required Changes
```kotlin
// In OnboardingViewModel.kt - ALREADY ADDED
var selectedGender by mutableStateOf<String?>(null)
    private set

fun setGender(gender: String) {
    selectedGender = gender
}

fun isNameValid(): Boolean {
    val trimmed = nameInput.trim()
    return trimmed.length in 2..10 && 
           trimmed.all { it.isLetter() || it.isWhitespace() } && 
           selectedGender != null  // Gender must be selected
}
```

### UI Implementation
Add this after the name input field in NameEntryScreen:

```kotlin
// Gender Selection - Boy (Left) and Girl (Right)
Spacer(Modifier.height(20.dp))
Text(
    text  = "Choose your avatar:",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontSize   = 16.sp,
        color      = Color.White,
        fontWeight = FontWeight.Bold,
    ),
)
Spacer(Modifier.height(12.dp))

Row(
    modifier = Modifier
        .fillMaxWidth()
        .height(120.dp),
    horizontalArrangement = Arrangement.spacedBy(16.dp),
) {
    // Boy - Left
    GenderCard(
        emoji = "👦",
        label = "Boy",
        isSelected = viewModel.selectedGender == "boy",
        onClick = { viewModel.setGender("boy") },
        modifier = Modifier.weight(1f),
    )
    
    // Girl - Right
    GenderCard(
        emoji = "👧",
        label = "Girl",
        isSelected = viewModel.selectedGender == "girl",
        onClick = { viewModel.setGender("girl") },
        modifier = Modifier.weight(1f),
    )
}
```

### GenderCard Composable
```kotlin
@Composable
private fun GenderCard(
    emoji: String,
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                if (isSelected) NameSlideAccent.copy(alpha = 0.3f)
                else Color.White.copy(alpha = 0.08f)
            )
            .border(
                width = 2.dp,
                color = if (isSelected) NameSlideAccent else Color.White.copy(alpha = 0.2f),
                shape = RoundedCornerShape(16.dp)
            )
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            )
            .padding(12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = emoji,
                fontSize = 48.sp,
            )
            Spacer(Modifier.height(8.dp))
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,
                    fontSize = 14.sp,
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                ),
            )
        }
    }
}
```

---

## Issue #2: Home Screen - My Scorecard Layout

### Current State
- Numbers only, scattered layout
- Wrong font (not FredokaOne)
- No logos/icons

### Required Changes
```kotlin
// Replace the scorecard section with:
Box(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(20.dp))
        .background(theme.colors.cardBg)
        .border(1.dp, theme.colors.borderColor, RoundedCornerShape(20.dp))
        .padding(20.dp),
) {
    Column {
        // Title
        Text(
            text = "My Scorecard",
            style = TextStyle(
                fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = theme.colors.textPrimary,
            ),
        )
        
        Spacer(Modifier.height(16.dp))
        
        // All stats in one row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            // XP
            ScoreStatItem(
                icon = "⭐",
                label = "XP",
                value = playerState.totalXp.toString(),
                modifier = Modifier.weight(1f),
            )
            
            // Level
            ScoreStatItem(
                icon = "🎯",
                label = "Level",
                value = playerState.level.toString(),
                modifier = Modifier.weight(1f),
            )
            
            // Sets Done
            ScoreStatItem(
                icon = "✅",
                label = "Sets",
                value = playerState.totalSets.toString(),
                modifier = Modifier.weight(1f),
            )
            
            // Accuracy
            ScoreStatItem(
                icon = "🎯",
                label = "Accuracy",
                value = "${playerState.overallPct}%",
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
private fun ScoreStatItem(
    icon: String,
    label: String,
    value: String,
    modifier: Modifier = Modifier,
) {
    Box(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(Color.White.copy(alpha = 0.05f))
            .border(1.dp, Color.White.copy(alpha = 0.1f), RoundedCornerShape(12.dp))
            .padding(12.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Text(
                text = icon,
                fontSize = 24.sp,
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = label,
                style = TextStyle(
                    fontFamily = NunitoFontFamily,
                    fontSize = 11.sp,
                    color = Color.White.copy(alpha = 0.6f),
                ),
            )
            Spacer(Modifier.height(4.dp))
            Text(
                text = value,
                style = TextStyle(
                    fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                ),
            )
        }
    }
}
```

---

## Issue #3: Home Screen - Welcome Message Font

### Current State
- Using wrong font (Nunito instead of FredokaOne)

### Fix
```kotlin
// Find the welcome message and change:
Text(
    text = "Welcome, ${playerState.playerName}!",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CHANGE THIS
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)
```

---

## Issue #4: Home Screen - Daily Streak Font

### Current State
- Wrong font

### Fix
```kotlin
// Find daily streak section and update:
Text(
    text = "🔥 ${playerState.streak} Day Streak",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CHANGE THIS
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Color(0xFFFF6B35),
    ),
)
```

---

## Issue #5: My Badges - Font Correction + Global Badges

### Current State
- Wrong font
- Missing global badges (first set done in any subject)

### Font Fix
```kotlin
// In BadgesScreen.kt, update all badge titles:
Text(
    text = badge.name,
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CHANGE THIS
        fontSize = 14.sp,
        fontWeight = FontWeight.Bold,
        color = Color.White,
    ),
)
```

### Add Global Badges
```kotlin
// In BadgeDefinitions.kt, add new global badges:
private val globalBadges = listOf(
    Badge(
        "first_set_any", 
        "First Step", 
        "Complete your first set in any subject",
        "Complete your first set in any subject",
        BadgeType.GLOBAL_ACHIEVEMENT,
        null,
        null,
        "🎬",
        android.R.drawable.ic_dialog_info,
        Color(0xFF3B82F6),
        requiredSetCompletion = 1
    ),
    Badge(
        "all_subjects_started",
        "Explorer",
        "Start a set in all subjects",
        "Start a set in all subjects",
        BadgeType.GLOBAL_ACHIEVEMENT,
        null,
        null,
        "🗺️",
        android.R.drawable.ic_dialog_info,
        Color(0xFF8B5CF6),
        requiredSetCompletion = 1
    ),
    Badge(
        "100_sets_done",
        "Centurion",
        "Complete 100 sets",
        "Complete 100 sets",
        BadgeType.GLOBAL_ACHIEVEMENT,
        null,
        null,
        "💯",
        android.R.drawable.ic_dialog_info,
        Color(0xFFEC4899),
        requiredSetCompletion = 100
    ),
)
```

---

## Issue #6: Computer Subject Screen - Remove Back Button + Animate Icons

### Current State
- Has back button at top
- Icons not animated
- Wrong fonts

### Remove Back Button
```kotlin
// In SubjectScreen.kt, remove or comment out:
// TopBar(onBack = onBack)  // ← REMOVE THIS

// Instead, just show the subject header
```

### Animate Icons
```kotlin
// Add animation to chapter icons:
@Composable
private fun AnimatedChapterIcon(
    icon: String,
    modifier: Modifier = Modifier,
) {
    val infiniteTransition = rememberInfiniteTransition(label = "icon")
    val scale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue = 1.1f,
        animationSpec = infiniteRepeatable(
            animation = tween(1000, easing = FastOutSlowInEasing),
            repeatMode = RepeatMode.Reverse,
        ),
        label = "scale",
    )
    
    Text(
        text = icon,
        fontSize = 40.sp,
        modifier = modifier.graphicsLayer {
            scaleX = scale
            scaleY = scale
        },
    )
}
```

### Fix Fonts
```kotlin
// Update chapter heading:
Text(
    text = chapter.name,
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 22.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)

// Update chapter subtitle:
Text(
    text = chapter.subtitle,
    style = TextStyle(
        fontFamily = NunitoFontFamily,  // ← CORRECT FONT
        fontSize = 14.sp,
        color = theme.colors.textSecond,
    ),
)
```

---

## Issue #7: Computer Chapter Screen - Font Correction

### Current State
- Wrong fonts for chapter heading and subheading

### Fix
```kotlin
// Chapter heading
Text(
    text = chapter.name,
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)

// Chapter subheading
Text(
    text = chapter.subtitle,
    style = TextStyle(
        fontFamily = NunitoFontFamily,  // ← CORRECT FONT
        fontSize = 14.sp,
        color = theme.colors.textSecond,
    ),
)
```

---

## Issue #8: Set Progress Bug - First Set Marked Done But Removed on 2nd Set

### Current State
- First set shows as done
- When 2nd set is completed, 1st set loses done status

### Root Cause
Likely in `PlayerState.withSetCompleted()` - list size mismatch

### Fix
```kotlin
// In PlayerState.kt, update withSetCompleted:
fun withSetCompleted(
    chapterId: String,
    setIndex: Int,
    score: Int,
    correct: Int,
    totalSetsInChapter: Int = 4,
): PlayerState {
    val existing = chapterProgress[chapterId]?.getOrNull(setIndex)
    val prevBest = existing?.bestScore ?: 0
    val wasNewSet = existing?.done != true
    val improved = existing?.done == true && score > prevBest

    // IMPORTANT: Use actual set count to prevent list shrinking
    val listSize = maxOf(totalSetsInChapter, setIndex + 1)
    val currentList = chapterProgress[chapterId]
        ?.let { existing ->
            // Grow list if needed, NEVER shrink
            if (existing.size < listSize) {
                existing + List(listSize - existing.size) { SetProgress() }
            } else {
                existing  // Keep existing list as-is
            }
        }
        ?: List(listSize) { SetProgress() }

    val updatedList = currentList.toMutableList().apply {
        val old = getOrElse(setIndex) { SetProgress(0, false) }
        set(setIndex, SetProgress(
            bestScore = maxOf(old.bestScore, score),
            done = true,  // ← ALWAYS mark as done
            improved = improved || old.improved,
        ))
    }

    val newProgress = chapterProgress.toMutableMap().apply {
        put(chapterId, updatedList)
    }

    // ... rest of the function
    return copy(chapterProgress = newProgress)
}
```

---

## Issue #9: Quiz Performance Screen - Font + Padding + Timed Mode

### Current State
- Wrong fonts
- Incorrect padding
- Timed mode is just text (no functionality)

### Font Fix
```kotlin
// Performance title
Text(
    text = "Performance",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 20.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)

// Performance stats
Text(
    text = "Accuracy: ${score}%",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)
```

### Padding Fix
```kotlin
// Add proper padding around performance section:
Box(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(16.dp))
        .background(theme.colors.cardBg)
        .padding(20.dp),  // ← PROPER PADDING
) {
    // Content
}
```

### Timed Mode Fix
```kotlin
// Make timed mode functional:
Row(
    modifier = Modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .background(
            if (timedModeEnabled) Color(0xFF3B82F6).copy(alpha = 0.2f)
            else Color.White.copy(alpha = 0.05f)
        )
        .border(
            1.dp,
            if (timedModeEnabled) Color(0xFF3B82F6)
            else Color.White.copy(alpha = 0.1f),
            RoundedCornerShape(12.dp)
        )
        .clickable { /* Toggle timed mode */ }
        .padding(12.dp),
    horizontalArrangement = Arrangement.SpaceBetween,
    verticalAlignment = Alignment.CenterVertically,
) {
    Text(
        text = "⏱️ Timed Mode",
        style = TextStyle(
            fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White,
        ),
    )
    
    // Toggle switch
    Box(
        modifier = Modifier
            .size(40.dp)
            .clip(CircleShape)
            .background(
                if (timedModeEnabled) Color(0xFF3B82F6)
                else Color.White.copy(alpha = 0.2f)
            ),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = if (timedModeEnabled) "✓" else "○",
            color = Color.White,
            fontSize = 20.sp,
        )
    }
}
```

---

## Issue #10: Result Screen - Dark Theme Consistency

### Current State
- Result screen has dark theme even in light themes
- Inconsistent with other screens

### Fix
```kotlin
// In ResultScreen, ensure it uses theme colors:
Box(
    modifier = Modifier
        .fillMaxSize()
        .background(theme.colors.bgPrimary)  // ← USE THEME COLOR
        .statusBarsPadding(),
) {
    // Content
}

// All text should use theme colors:
Text(
    text = "Quiz Complete!",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,  // ← USE THEME COLOR
    ),
)
```

---

## Issue #11: AI Mode - Remove Back Button + Font Correction

### Current State
- Has back button
- Wrong fonts

### Remove Back Button
```kotlin
// In PracticeModeScreen.kt, remove:
// TopBar(onBack = onBack)  // ← REMOVE THIS
```

### Fix Fonts
```kotlin
// AI Mode title
Text(
    text = "AI Practice Mode",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 24.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)

// Difficulty selector
Text(
    text = "Select Difficulty",
    style = TextStyle(
        fontFamily = FredokaOneFontFamily,  // ← CORRECT FONT
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = theme.colors.textPrimary,
    ),
)
```

---

## Implementation Checklist

- [ ] Issue #1: Add gender selection to login
- [ ] Issue #2: Update scorecard layout with logos
- [ ] Issue #3: Fix welcome message font
- [ ] Issue #4: Fix daily streak font
- [ ] Issue #5: Fix badges font + add global badges
- [ ] Issue #6: Remove back button + animate icons in subject screen
- [ ] Issue #7: Fix fonts in chapter screen
- [ ] Issue #8: Fix set progress bug
- [ ] Issue #9: Fix performance screen fonts + padding + timed mode
- [ ] Issue #10: Fix result screen theme consistency
- [ ] Issue #11: Remove back button + fix fonts in AI mode

---

## Testing Checklist

After implementing all fixes:

- [ ] Test login with gender selection
- [ ] Verify scorecard displays all stats in one row
- [ ] Check all fonts are FredokaOne where required
- [ ] Verify icons animate smoothly
- [ ] Test set progress preservation
- [ ] Verify timed mode functionality
- [ ] Check result screen theme consistency
- [ ] Test all screens in different themes

---

**Total Estimated Time**: 6-8 hours  
**Priority**: HIGH  
**Status**: Ready for Implementation
