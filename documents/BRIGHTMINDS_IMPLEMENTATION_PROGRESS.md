# 🎨 BrightMinds UI Overhaul - Implementation Progress

**Date**: April 30, 2026  
**Status**: IN PROGRESS  
**Target Audience**: Kids aged 3-8 years

---

## ✅ COMPLETED

### 1. Centralized Font System (Type.kt)
- [x] Created font size constants for kids (3-8 years)
- [x] Updated Typography with new sizes:
  - Page titles: 40sp (was 72sp)
  - Section headers: 32sp (was 60sp)
  - Chapter names: 28sp (was 48sp)
  - Set names: 26sp (was 44sp)
  - Difficulty labels: 24sp (was 40sp)
  - Question text: 28sp (was 20sp) - LARGE for kids
  - Answer options: 24sp (was 16sp) - LARGE for kids
  - Body text: 18sp (was 20sp)
  - Labels: 14sp (was 15sp)
- [x] Updated font weights (ExtraBold for headings, Bold for subheadings)

### 2. Onboarding Screen (OnboardingScreen.kt)
- [x] Changed "Math" + "Wiz" to "BrightMinds" (single color, white)
- [x] Increased title font: 34sp → 40sp, ExtraBold
- [x] Increased subtitle font: 15sp → 20sp, Bold
- [x] Increased "What's your name?" font: 24sp → 28sp, Bold
- [x] Increased input field font: 22sp → 28sp, Bold
- [x] Increased gender selection font: 18sp → 24sp, Bold
- [x] Increased button text font: 20sp → 24sp, Bold
- [x] All text is dark (White for onboarding theme)
- [x] No compilation errors

---

## 🔄 IN PROGRESS / TODO

### 3. Home Screen (HomeScreen.kt)
**Changes Needed:**
- [ ] Welcome text: 14sp → 18sp, Bold, Dark
- [ ] Player name: 34sp → 40sp, ExtraBold, Dark
- [ ] Section headers: 12sp → 16sp, Bold, Dark
- [ ] Card titles: 18sp → 22sp, Bold, Dark
- [ ] Stat values: 18sp → 24sp, ExtraBold, Dark
- [ ] Stat labels: 10sp → 14sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**File**: `app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeScreen.kt`

---

### 4. Subject Screen (SubjectScreen.kt)
**Changes Needed:**
- [ ] Subject name: 26sp → 32sp, ExtraBold, Dark
- [ ] Chapter count: 13sp → 16sp, Bold, Dark
- [ ] AI Practice title: 18sp → 22sp, Bold, Dark
- [ ] AI Practice subtitle: 11sp → 14sp, Bold, Dark
- [ ] Chapter name: 17sp → 24sp, Bold, Dark (MATCH subject heading style)
- [ ] Chapter subtitle: 13sp → 16sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**File**: `app/src/main/java/com/nishaantech/mathwiz/ui/subject/SubjectScreen.kt`

---

### 5. Chapter Detail Screen (ChapterDetailScreen.kt)
**Changes Needed:**
- [ ] Chapter name: 22sp → 28sp, ExtraBold, Dark
- [ ] Chapter metadata: 12sp → 14sp, Bold, Dark
- [ ] Difficulty label: 18sp → 24sp, Bold, Dark
- [ ] Difficulty subtitle: 14sp → 18sp, Bold, Dark
- [ ] Set card title: 18sp → 24sp, Bold, Dark
- [ ] Set card subtitle: 14sp → 16sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)
- [ ] **REMOVE back button** (or make it optional)

**File**: `app/src/main/java/com/nishaantech/mathwiz/ui/chapterdetail/ChapterDetailScreen.kt`

---

### 6. Quiz/Question Screen (QuizScreen.kt)
**Changes Needed:**
- [ ] Set label: 18sp → 24sp, Bold, Dark
- [ ] Question counter: 12sp → 14sp, Bold, Dark
- [ ] Question text: 20sp → 28sp, Bold, Dark (LARGE for kids)
- [ ] Answer options: 16sp → 24sp, Bold, Dark (LARGE for kids)
- [ ] Timer: 14sp → 18sp, Bold, Dark
- [ ] Make all text dark (textPrimary)
- [ ] **REMOVE back arrow button** (keep quit dialog on back press)

**File**: `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizScreen.kt`

---

### 7. Results Screen (ResultScreen.kt)
**Changes Needed:**
- [ ] Result message: 30sp → 36sp, Bold, Dark
- [ ] Score display: 18sp → 28sp, ExtraBold, Dark
- [ ] Stat labels: 16sp → 20sp, Bold, Dark
- [ ] Stat values: 18sp → 24sp, ExtraBold, Dark
- [ ] Button text: 18sp → 24sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**File**: `app/src/main/java/com/nishaantech/mathwiz/ui/result/ResultScreen.kt`

---

## 📋 Implementation Checklist

### Font Sizes
- [x] Type.kt - Centralized constants created
- [ ] HomeScreen.kt - Update all font sizes
- [ ] SubjectScreen.kt - Update all font sizes
- [ ] ChapterDetailScreen.kt - Update all font sizes
- [ ] QuizScreen.kt - Update question/answer sizes (CRITICAL)
- [ ] ResultScreen.kt - Update all font sizes

### Colors (Dark Headings)
- [x] Type.kt - Typography updated with proper weights
- [ ] HomeScreen.kt - Verify dark headings
- [ ] SubjectScreen.kt - Verify dark headings
- [ ] ChapterDetailScreen.kt - Verify dark headings
- [ ] QuizScreen.kt - Verify dark headings
- [ ] ResultScreen.kt - Verify dark headings

### Back Button Removal
- [ ] ChapterDetailScreen.kt - Remove back button
- [ ] QuizScreen.kt - Remove back arrow button

### Branding
- [x] OnboardingScreen.kt - "MathWiz" → "BrightMinds"
- [ ] Verify no other "MathWiz" references in UI

### Testing
- [ ] All screens compile without errors
- [ ] All text is readable on small screens
- [ ] All buttons are clickable
- [ ] Navigation works correctly
- [ ] Themes apply correctly

---

## 🎯 Priority Order

1. **CRITICAL**: QuizScreen.kt (question 28sp, answers 24sp)
2. **CRITICAL**: ChapterDetailScreen.kt (remove back button)
3. **HIGH**: HomeScreen.kt (dark headings, larger fonts)
4. **HIGH**: SubjectScreen.kt (chapter names match subject style)
5. **MEDIUM**: ResultScreen.kt (larger fonts)

---

## 📊 Font Size Summary

| Screen | Element | Current | New | Font | Weight |
|--------|---------|---------|-----|------|--------|
| **Onboarding** | Title | 34sp | 40sp | FredokaOne | ExtraBold |
| **Onboarding** | Subtitle | 15sp | 20sp | Nunito | Bold |
| **Onboarding** | Input | 22sp | 28sp | FredokaOne | Bold |
| **Onboarding** | Button | 20sp | 24sp | FredokaOne | Bold |
| **Home** | Player name | 34sp | 40sp | FredokaOne | ExtraBold |
| **Home** | Section header | 12sp | 16sp | Nunito | Bold |
| **Home** | Card title | 18sp | 22sp | FredokaOne | Bold |
| **Home** | Stat value | 18sp | 24sp | FredokaOne | ExtraBold |
| **Subject** | Subject name | 26sp | 32sp | FredokaOne | ExtraBold |
| **Subject** | Chapter name | 17sp | 24sp | FredokaOne | Bold |
| **Chapter** | Chapter name | 22sp | 28sp | FredokaOne | ExtraBold |
| **Chapter** | Set name | 18sp | 24sp | FredokaOne | Bold |
| **Quiz** | Question | 20sp | 28sp | Nunito | Bold |
| **Quiz** | Answer | 16sp | 24sp | Nunito | Bold |
| **Results** | Message | 30sp | 36sp | FredokaOne | Bold |
| **Results** | Score | 18sp | 28sp | FredokaOne | ExtraBold |

---

## 🔧 Implementation Notes

### Font Constants Available
```kotlin
FONT_SIZE_PAGE_TITLE = 40
FONT_SIZE_SECTION_HEADER = 32
FONT_SIZE_CHAPTER_NAME = 28
FONT_SIZE_SET_NAME = 26
FONT_SIZE_DIFFICULTY_LABEL = 24
FONT_SIZE_QUESTION = 28
FONT_SIZE_ANSWER = 24
FONT_SIZE_TIMER = 18
FONT_SIZE_BODY_LARGE = 18
FONT_SIZE_BODY_MEDIUM = 16
FONT_SIZE_LABEL = 14
FONT_SIZE_SMALL = 12
FONT_SIZE_SUBTITLE = 20
FONT_SIZE_SECONDARY = 16
```

### Color Usage
- **Dark Headings**: Use `theme.colors.textPrimary`
- **Medium Text**: Use `theme.colors.textSecond`
- **Light Text**: Use `theme.colors.textMuted`
- **NO hardcoded colors** - all theme-aware

### Back Button Removal
- ChapterDetailScreen: Remove `TopBar` back button or make it optional
- QuizScreen: Remove back arrow button (keep back handler for quit dialog)

---

## 🚀 Next Steps

1. Update HomeScreen.kt with new font sizes and dark headings
2. Update SubjectScreen.kt with new font sizes and dark headings
3. Update ChapterDetailScreen.kt with new font sizes and remove back button
4. Update QuizScreen.kt with LARGE question/answer sizes and remove back arrow
5. Update ResultScreen.kt with new font sizes
6. Test all screens on device
7. Verify all themes work correctly
8. Deploy to production

---

## 📝 Notes

- All font constants are defined in Type.kt
- Use `FONT_SIZE_*` constants instead of hardcoded values
- All colors must be theme-aware (use `theme.colors.*`)
- Test on small screens (4-5 inches) for readability
- Verify all themes (Classic, Space, Cartoonish, Jungle, Candy) work correctly

---

**Status**: ✅ Onboarding complete, 6 screens remaining  
**Estimated Time**: 2-3 hours for all screens  
**Priority**: CRITICAL - Kids need larger, darker text

