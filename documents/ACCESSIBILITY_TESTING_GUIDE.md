# MathWiz Accessibility Testing Guide

## Overview
This guide provides comprehensive instructions for testing the MathWiz app's accessibility features to ensure WCAG 2.1 AA compliance.

---

## 1. Screen Reader Testing (TalkBack)

### Setup
1. Go to **Settings > Accessibility > TalkBack**
2. Enable TalkBack
3. Complete the TalkBack tutorial if first time
4. Return to MathWiz app

### Testing Procedure

#### QuizScreen
**Objective**: Verify all quiz elements are announced correctly

1. **Navigate to Quiz**
   - [ ] Screen reader announces "Quiz Screen"
   - [ ] Announces "Set 1, Question 1 of 10"
   - [ ] Announces progress bar with percentage

2. **Test Question Display**
   - [ ] Question text is announced clearly
   - [ ] Swipe right to navigate to next element
   - [ ] All question content is accessible

3. **Test Answer Options**
   - [ ] Each option is announced as "Option: [text]"
   - [ ] Options are in logical order
   - [ ] Double-tap to select an option
   - [ ] After selection, announces "Correct answer: [text]" or "Wrong answer: [text]"

4. **Test Error Messages**
   - [ ] Rate limit error is announced
   - [ ] Error message is clear and actionable
   - [ ] Error is announced before options

5. **Test Progress Tracking**
   - [ ] Progress bar announces "Quiz progress: X% complete (Y of Z)"
   - [ ] Score pill announces "Score: X of Y"
   - [ ] Timer announces remaining time (if timed mode)

#### HomeScreen
**Objective**: Verify home screen navigation is accessible

1. **Navigate to Home**
   - [ ] Screen reader announces "Home Screen"
   - [ ] Player name and level are announced
   - [ ] Streak information is announced

2. **Test Chapter List**
   - [ ] Each chapter is announced with title
   - [ ] Chapter progress is announced
   - [ ] Double-tap to navigate to chapter

3. **Test Daily Challenge**
   - [ ] Daily challenge card is announced
   - [ ] Challenge status (completed/pending) is announced
   - [ ] Double-tap to start challenge

#### OnboardingScreen
**Objective**: Verify onboarding flow is accessible

1. **Navigate to Onboarding**
   - [ ] Screen reader announces "Onboarding Screen"
   - [ ] Slide number is announced (e.g., "Slide 1 of 3")

2. **Test Slide Content**
   - [ ] Slide title is announced
   - [ ] Slide description is announced
   - [ ] Bullet points are announced in order

3. **Test Navigation**
   - [ ] Next button is announced
   - [ ] Previous button is announced
   - [ ] Swipe gestures work for navigation

4. **Test Name Input**
   - [ ] Input field is announced as "Name input field"
   - [ ] Placeholder text is announced
   - [ ] Validation errors are announced

#### ProfileScreen
**Objective**: Verify profile screen is accessible

1. **Navigate to Profile**
   - [ ] Screen reader announces "Profile Screen"
   - [ ] Player profile information is announced

2. **Test Profile Elements**
   - [ ] Profile icon is announced
   - [ ] Player name is announced
   - [ ] Level and XP are announced
   - [ ] All buttons are announced with their purpose

---

## 2. Touch Target Testing

### Objective
Verify all interactive elements meet WCAG 2.1 AA minimum size of 48dp x 48dp

### Testing Procedure

1. **Use Android Developer Tools**
   - Enable "Show layout bounds" in Developer Options
   - Navigate through app
   - Verify all buttons are at least 48dp x 48dp

2. **Manual Testing**
   - [ ] Back button is easily tappable
   - [ ] Quiz options are easily tappable
   - [ ] Navigation buttons are easily tappable
   - [ ] All interactive elements have adequate spacing

3. **Edge Cases**
   - [ ] Small text buttons have adequate touch targets
   - [ ] Icon-only buttons are large enough
   - [ ] Buttons near edges are not cut off

---

## 3. Color Contrast Testing

### Objective
Verify text and interactive elements meet WCAG AA standards:
- Normal text: 4.5:1 contrast ratio
- Large text (18pt+): 3:1 contrast ratio

### Testing Procedure

1. **Use Contrast Checker Tool**
   - Download "Contrast Ratio" app from Play Store
   - Test each color combination in the app
   - Verify ratios meet standards

2. **Manual Testing**
   - [ ] Primary text on background: sufficient contrast
   - [ ] Secondary text on background: sufficient contrast
   - [ ] Error messages: sufficient contrast (red on light background)
   - [ ] Success messages: sufficient contrast (green on light background)
   - [ ] Buttons: sufficient contrast
   - [ ] Links: sufficient contrast

3. **Theme Testing**
   - [ ] Light theme meets contrast standards
   - [ ] Dark theme meets contrast standards
   - [ ] All color combinations tested

### Color Combinations to Test
- Text on primary background
- Text on secondary background
- Text on card background
- Error text on error background
- Success text on success background
- Button text on button background
- Link text on background

---

## 4. Keyboard Navigation Testing

### Objective
Verify app is fully navigable using keyboard only

### Testing Procedure

1. **Setup**
   - Connect Bluetooth keyboard to device
   - Or use Android Emulator keyboard

2. **Navigation Testing**
   - [ ] Tab key moves focus to next element
   - [ ] Shift+Tab moves focus to previous element
   - [ ] Focus order is logical (left-to-right, top-to-bottom)
   - [ ] Focus is visible (highlighted)

3. **Interaction Testing**
   - [ ] Enter/Space activates buttons
   - [ ] Arrow keys navigate lists
   - [ ] Escape closes dialogs
   - [ ] No keyboard traps (can always move focus away)

4. **Screen-Specific Testing**
   - [ ] QuizScreen: Tab through all options, Enter to select
   - [ ] HomeScreen: Tab through chapters, Enter to open
   - [ ] OnboardingScreen: Tab through slides, Enter to continue
   - [ ] ProfileScreen: Tab through all elements

---

## 5. Text Scaling Testing

### Objective
Verify app works with large text enabled

### Testing Procedure

1. **Enable Large Text**
   - Go to **Settings > Accessibility > Display > Font size**
   - Set to "Large" or "Extra Large"

2. **Visual Testing**
   - [ ] All text is readable
   - [ ] Layout doesn't break
   - [ ] No text is cut off
   - [ ] Buttons remain tappable
   - [ ] No overlapping elements

3. **Screen-Specific Testing**
   - [ ] QuizScreen: Question and options readable
   - [ ] HomeScreen: Chapter titles and descriptions readable
   - [ ] OnboardingScreen: All text readable
   - [ ] ProfileScreen: All profile info readable

4. **Extreme Scaling**
   - Set font size to maximum
   - Verify app still functions
   - Check for layout issues

---

## 6. Focus Indicator Testing

### Objective
Verify focus indicators are visible and clear

### Testing Procedure

1. **Enable Focus Indicators**
   - Go to **Settings > Accessibility > Display > High contrast text**
   - Enable if available

2. **Visual Testing**
   - [ ] Focus indicator is visible on all interactive elements
   - [ ] Focus indicator has sufficient contrast
   - [ ] Focus indicator is not obscured by other elements
   - [ ] Focus indicator clearly shows which element is focused

3. **Keyboard Navigation**
   - Use Tab key to navigate
   - Verify focus indicator moves with focus
   - Verify focus indicator is always visible

---

## 7. Color Blindness Testing

### Objective
Verify app is usable by people with color blindness

### Testing Procedure

1. **Use Color Blindness Simulator**
   - Download "Color Blindness Simulator" app
   - Test app with different color blindness types:
     - Protanopia (red-blind)
     - Deuteranopia (green-blind)
     - Tritanopia (blue-blind)

2. **Visual Testing**
   - [ ] Correct/wrong answers not distinguished by color alone
   - [ ] Status indicators use icons + color
   - [ ] Error messages use text + color
   - [ ] All information is conveyed without relying on color

3. **Specific Elements**
   - [ ] Quiz options: use checkmark/X + color
   - [ ] Progress bar: use text label + color
   - [ ] Status badges: use icon + color + text

---

## 8. Accessibility Audit

### Using AccessibilityHelper

1. **Run Accessibility Audit**
   ```kotlin
   val audit = AccessibilityHelper.generateAccessibilityAudit(context)
   AccessibilityHelper.logAccessibilityAudit(context)
   ```

2. **Check Results**
   - [ ] Accessibility enabled
   - [ ] Touch exploration enabled
   - [ ] Screen reader enabled
   - [ ] Large text enabled
   - [ ] Enabled accessibility services listed

3. **Review Logs**
   - Check Logcat for accessibility audit results
   - Verify all services are detected correctly

---

## 9. Automated Testing

### Using Accessibility Scanner

1. **Install Accessibility Scanner**
   - Download from Google Play Store
   - Open MathWiz app

2. **Run Scan**
   - Open Accessibility Scanner
   - Tap "Scan this screen"
   - Review results

3. **Address Issues**
   - [ ] Fix any critical issues
   - [ ] Fix any warnings
   - [ ] Document any false positives

---

## 10. Testing Checklist

### Pre-Testing
- [ ] Device running Android 8.0+
- [ ] TalkBack installed and enabled
- [ ] Accessibility Scanner installed
- [ ] Contrast checker app installed
- [ ] Color blindness simulator installed

### Screen Reader Testing
- [ ] QuizScreen fully accessible
- [ ] HomeScreen fully accessible
- [ ] OnboardingScreen fully accessible
- [ ] ProfileScreen fully accessible
- [ ] ProgressScreen fully accessible
- [ ] BadgesScreen fully accessible
- [ ] DailyChallengeScreen fully accessible
- [ ] ResultScreen fully accessible

### Touch Target Testing
- [ ] All buttons ≥ 48dp x 48dp
- [ ] Adequate spacing between elements
- [ ] No overlapping touch targets

### Color Contrast Testing
- [ ] All text meets 4.5:1 ratio
- [ ] Large text meets 3:1 ratio
- [ ] Error messages have sufficient contrast
- [ ] Success messages have sufficient contrast

### Keyboard Navigation Testing
- [ ] Tab navigation works
- [ ] Shift+Tab navigation works
- [ ] Focus order is logical
- [ ] No keyboard traps
- [ ] Focus indicators visible

### Text Scaling Testing
- [ ] Large text enabled works
- [ ] Extra large text enabled works
- [ ] No layout breaks
- [ ] All text readable

### Color Blindness Testing
- [ ] Protanopia (red-blind) usable
- [ ] Deuteranopia (green-blind) usable
- [ ] Tritanopia (blue-blind) usable
- [ ] Information not color-dependent

### Accessibility Audit
- [ ] Audit runs without errors
- [ ] All services detected
- [ ] No critical issues
- [ ] Warnings addressed

---

## 11. Known Issues & Workarounds

### Issue: TalkBack not announcing custom composables
**Workaround**: Use `Modifier.semantics { contentDescription = "..." }`

### Issue: Focus not visible on some elements
**Workaround**: Add custom focus indicator using `Modifier.focusable()`

### Issue: Large text breaks layout
**Workaround**: Use `maxLines` and `overflow = TextOverflow.Ellipsis`

---

## 12. Resources

### WCAG 2.1 Guidelines
- https://www.w3.org/WAI/WCAG21/quickref/

### Android Accessibility
- https://developer.android.com/guide/topics/ui/accessibility

### Jetpack Compose Accessibility
- https://developer.android.com/jetpack/compose/accessibility

### Testing Tools
- TalkBack: Built-in Android screen reader
- Accessibility Scanner: Google Play Store
- Contrast Ratio: Play Store
- Color Blindness Simulator: Play Store

---

## 13. Reporting Issues

When reporting accessibility issues, include:
1. Device model and Android version
2. Accessibility feature being tested
3. Steps to reproduce
4. Expected behavior
5. Actual behavior
6. Screenshots/videos if applicable

---

## 14. Sign-Off

**Tested By**: ___________________
**Date**: ___________________
**WCAG 2.1 AA Compliant**: [ ] Yes [ ] No

**Notes**:
_________________________________________________________________
_________________________________________________________________
_________________________________________________________________

---

**Last Updated**: May 3, 2026
**Version**: 1.0
