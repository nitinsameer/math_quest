# 🎨 BrightMinds UI/UX Overhaul Spec

**Target Audience**: Kids aged 3-8 years  
**App Name**: BrightMinds (was MathWiz)  
**Status**: In Progress  
**Priority**: CRITICAL

---

## 📋 Overview

Complete UI/UX redesign for a kids' learning app (ages 3-8). Focus on:
- **Centralized font system** with kid-friendly sizes
- **Dark, bold fonts** for all headings (matching subject headings)
- **Larger text** for better readability
- **Remove all back arrows** from Set Selection and Quiz screens
- **Consistent styling** across all screens
- **BrightMinds branding** (replace MathWiz)

---

## 🎯 Key Requirements

### 1. App Branding
- [ ] Replace "MathWiz" with "BrightMinds" everywhere
- [ ] Use BrightMinds logo on onboarding screen
- [ ] Update all references in code

### 2. Font System (Centralized)
**Font Families:**
- **Headings**: FredokaOne (Baloo 2) - Bold, ExtraBold
- **Body Text**: Nunito (Quicksand) - Normal, SemiBold, Bold

**Font Sizes for Kids (3-8 years):**
```
HIERARCHY:
├── Page Titles (Headings)
│   ├── Main heading: 32sp, FredokaOne, ExtraBold, Dark
│   └── Subheading: 24sp, FredokaOne, Bold, Dark
├── Section Headers
│   ├── Chapter name: 28sp, FredokaOne, Bold, Dark
│   ├── Set name: 26sp, FredokaOne, Bold, Dark
│   └── Difficulty label: 22sp, FredokaOne, Bold, Dark
├── Body Text
│   ├── Question text: 24sp, Nunito, SemiBold, Dark
│   ├── Answer options: 22sp, Nunito, Bold, Dark
│   ├── Descriptions: 18sp, Nunito, Normal, Medium
│   └── Labels: 16sp, Nunito, SemiBold, Medium
└── Small Text
    ├── Counters: 14sp, Nunito, Bold, Medium
    └── Hints: 14sp, Nunito, Normal, Medium
```

### 3. Color Scheme
**Text Colors:**
- **Dark Headings**: Use theme's textPrimary (dark color)
- **Medium Text**: Use theme's textSecond (medium gray)
- **Light Text**: Use theme's textMuted (light gray)
- **NO hardcoded colors** - all theme-aware

### 4. Screen-by-Screen Changes

#### **ONBOARDING SCREEN**
**Changes:**
- [ ] Replace "Math" + "Wiz" with "BrightMinds" (single color or split)
- [ ] Increase title font: 34sp → 40sp, ExtraBold
- [ ] Increase subtitle font: 15sp → 20sp, Bold
- [ ] Increase input field font: 22sp → 28sp, Bold
- [ ] Increase button text: 18sp → 24sp, Bold
- [ ] Make all text dark (textPrimary)
- [ ] Add BrightMinds logo image

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/onboarding/OnboardingScreen.kt`

---

#### **HOME SCREEN**
**Changes:**
- [ ] Welcome text: 14sp → 18sp, Bold
- [ ] Player name: 34sp → 40sp, ExtraBold, Dark
- [ ] Section headers: 12sp → 16sp, Bold, Dark
- [ ] Card titles: 18sp → 22sp, Bold, Dark
- [ ] Stat values: 18sp → 24sp, ExtraBold, Dark
- [ ] Stat labels: 10sp → 14sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/home/HomeScreen.kt`

---

#### **SUBJECT SCREEN**
**Changes:**
- [ ] Subject name: 26sp → 32sp, ExtraBold, Dark
- [ ] Chapter count: 13sp → 16sp, Bold, Dark
- [ ] AI Practice title: 18sp → 22sp, Bold, Dark
- [ ] AI Practice subtitle: 11sp → 14sp, Bold, Dark
- [ ] Chapter name: 17sp → 24sp, Bold, Dark (MATCH subject heading style)
- [ ] Chapter subtitle: 13sp → 16sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/subject/SubjectScreen.kt`

---

#### **CHAPTER DETAIL SCREEN**
**Changes:**
- [ ] Chapter name: 22sp → 28sp, ExtraBold, Dark
- [ ] Chapter metadata: 12sp → 14sp, Bold, Dark
- [ ] Difficulty label: 18sp → 24sp, Bold, Dark
- [ ] Difficulty subtitle: 14sp → 18sp, Bold, Dark
- [ ] Set card title: 18sp → 24sp, Bold, Dark
- [ ] Set card subtitle: 14sp → 16sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)
- [ ] **REMOVE back button** (or make it optional)

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/chapterdetail/ChapterDetailScreen.kt`

---

#### **SET SELECTION SCREEN** (Part of Chapter Detail)
**Changes:**
- [ ] Set number: 18sp → 26sp, ExtraBold, Dark
- [ ] Set label: 14sp → 18sp, Bold, Dark
- [ ] Progress text: 12sp → 14sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)
- [ ] **REMOVE back button**

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/chapterdetail/ChapterDetailScreen.kt`

---

#### **QUIZ/QUESTION SCREEN**
**Changes:**
- [ ] Set label: 18sp → 24sp, Bold, Dark
- [ ] Question counter: 12sp → 14sp, Bold, Dark
- [ ] Question text: 20sp → 28sp, Bold, Dark (LARGE for kids)
- [ ] Answer options: 16sp → 24sp, Bold, Dark (LARGE for kids)
- [ ] Timer: 14sp → 18sp, Bold, Dark
- [ ] Make all text dark (textPrimary)
- [ ] **REMOVE back arrow button** (keep quit dialog on back press)

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizScreen.kt`

---

#### **RESULTS SCREEN**
**Changes:**
- [ ] Result message: 30sp → 36sp, Bold, Dark
- [ ] Score display: 18sp → 28sp, ExtraBold, Dark
- [ ] Stat labels: 16sp → 20sp, Bold, Dark
- [ ] Stat values: 18sp → 24sp, ExtraBold, Dark
- [ ] Button text: 18sp → 24sp, Bold, Dark
- [ ] Make all headings dark (textPrimary)

**Files to Update:**
- `app/src/main/java/com/nishaantech/mathwiz/ui/result/ResultScreen.kt`

---

## 🎨 Font & Color Guidelines

### Font Weights
- **ExtraBold (900)**: Main titles, page headings
- **Bold (700)**: Section headers, chapter names, set names
- **SemiBold (600)**: Subheadings, labels
- **Normal (400)**: Body text, descriptions

### Color Usage
- **Dark (textPrimary)**: All headings, titles, main text
- **Medium (textSecond)**: Subtitles, secondary text
- **Light (textMuted)**: Hints, small text, disabled state

### Spacing
- **Large headings**: 32-40sp
- **Medium headings**: 24-28sp
- **Small headings**: 18-22sp
- **Body text**: 16-18sp
- **Small text**: 14-16sp

---

## 🔄 Back Button Removal

### Current State
- **Chapter Detail**: Has back button
- **Set Selection**: Part of Chapter Detail (has back button)
- **Quiz Screen**: Has back arrow button
- **Results Screen**: No back button (correct)

### Changes
- [ ] Remove back button from Chapter Detail screen
- [ ] Remove back arrow from Quiz screen
- [ ] Keep back handler (Android back press) for navigation
- [ ] Keep quit dialog on back press in Quiz

---

## 📱 Implementation Tasks

### Task 1: Update Type.kt (Font System)
- [ ] Create centralized font size constants
- [ ] Define typography styles for kids
- [ ] Update all TextStyle definitions

### Task 2: Update Onboarding Screen
- [ ] Change "MathWiz" to "BrightMinds"
- [ ] Increase all font sizes
- [ ] Make all text dark
- [ ] Add logo

### Task 3: Update Home Screen
- [ ] Increase all font sizes
- [ ] Make all headings dark
- [ ] Verify theme colors

### Task 4: Update Subject Screen
- [ ] Increase all font sizes
- [ ] Make chapter names match subject heading style
- [ ] Make all headings dark

### Task 5: Update Chapter Detail Screen
- [ ] Increase all font sizes
- [ ] Make all headings dark
- [ ] Remove back button

### Task 6: Update Quiz Screen
- [ ] Increase question text: 20sp → 28sp
- [ ] Increase answer options: 16sp → 24sp
- [ ] Remove back arrow button
- [ ] Make all text dark

### Task 7: Update Results Screen
- [ ] Increase all font sizes
- [ ] Make all headings dark
- [ ] Verify button styling

### Task 8: Update Theme Colors
- [ ] Verify all themes have dark textPrimary
- [ ] Ensure consistency across all themes

---

## ✅ Acceptance Criteria

### Font & Size
- [ ] All headings are 24sp or larger
- [ ] All body text is 16sp or larger
- [ ] All question text is 28sp
- [ ] All answer options are 24sp
- [ ] Consistent font family usage (FredokaOne for headings, Nunito for body)

### Colors
- [ ] All headings are dark (textPrimary)
- [ ] No hardcoded colors (all theme-aware)
- [ ] Consistent color usage across all screens

### Back Buttons
- [ ] No back button on Chapter Detail screen
- [ ] No back arrow on Quiz screen
- [ ] Back handler still works (Android back press)
- [ ] Quit dialog still appears on back press in Quiz

### Branding
- [ ] "MathWiz" replaced with "BrightMinds" everywhere
- [ ] Logo displayed on onboarding screen
- [ ] Consistent branding across all screens

### Testing
- [ ] All screens render without errors
- [ ] All text is readable on small screens
- [ ] All buttons are clickable
- [ ] Navigation works correctly
- [ ] Themes apply correctly

---

## 📊 Font Size Reference

| Element | Current | New | Font | Weight |
|---------|---------|-----|------|--------|
| Page Title | 34sp | 40sp | FredokaOne | ExtraBold |
| Section Header | 26sp | 32sp | FredokaOne | ExtraBold |
| Chapter Name | 17sp | 24sp | FredokaOne | Bold |
| Set Name | 18sp | 26sp | FredokaOne | Bold |
| Question Text | 20sp | 28sp | Nunito | Bold |
| Answer Options | 16sp | 24sp | Nunito | Bold |
| Body Text | 14sp | 18sp | Nunito | Normal |
| Small Text | 12sp | 14sp | Nunito | Bold |

---

## 🎯 Priority

1. **CRITICAL**: Font sizes (especially question text 28sp, answers 24sp)
2. **CRITICAL**: Dark headings (textPrimary)
3. **HIGH**: Remove back buttons
4. **HIGH**: BrightMinds branding
5. **MEDIUM**: Consistent styling across screens
6. **MEDIUM**: Theme verification

---

## 📝 Notes

- All changes must be theme-aware (no hardcoded colors)
- Font families are already correct (FredokaOne + Nunito)
- Focus on kids aged 3-8 (larger text, simpler UI)
- Test on small screens (4-5 inches)
- Verify readability on all themes

---

## 🚀 Next Steps

1. Create centralized font constants in Type.kt
2. Update each screen one by one
3. Test on device after each update
4. Verify all themes work correctly
5. Deploy to production

