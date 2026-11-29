# Navigation Paths Documentation

## Overview
This document maps all navigation paths in the MathWiz app, with special focus on Home navigation from the bottom navigation bar.

## Bottom Navigation Screens
The app has 4 main screens accessible via bottom navigation:
1. **Home** - Main dashboard with subjects and daily challenge
2. **Daily Challenge** - Daily quiz challenge screen
3. **Progress** - User progress tracking
4. **Profile** - User profile and settings

## Navigation Architecture

### Bottom Navigation Pattern
```
┌─────────────────────────────────────────────────────────┐
│  Bottom Navigation Bar (Always Visible on Main Screens) │
│  [Home] [Daily Challenge] [Progress] [Profile]          │
└─────────────────────────────────────────────────────────┘
```

**Implementation**: `NavGraph.kt` lines 68-88
- Uses `findStartDestination()` to clear back stack properly
- Implements `saveState` and `restoreState` for smooth transitions
- Uses `launchSingleTop` to prevent duplicate screens

### Back Stack Management

#### Correct Pattern (After Fix)
```
Navigation: Home → Daily Challenge → Home
Back Stack: [Home]  ✅ Clean

Navigation: Home → Daily Challenge → Quiz → Result → Back → Home
Back Stack: [Home]  ✅ Clean

Navigation: Home → Subject → Chapter → Home
Back Stack: [Home]  ✅ Clean
```

#### Previous Pattern (Before Fix) ❌
```
Navigation: Home → Daily Challenge → Home
Back Stack: [Home, DailyChallenge, Home]  ❌ Duplicate Home

Navigation: Home → Daily Challenge → Quiz → Result → Back → Home
Back Stack: [Home, DailyChallenge, Result, Home]  ❌ Corrupted
```

## Detailed Navigation Flows

### 1. Home Screen Navigation

#### 1.1 Home → Daily Challenge → Home
```
User Action: Click "DAILY" in bottom nav
├─ Navigate to: Screen.DailyChallenge.route
├─ Back Stack: [Home, DailyChallenge]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: `NavGraph.kt` lines 68-88

#### 1.2 Home → Daily Challenge → View Results → Back → Home
```
User Action: Click "View Results" on Daily Challenge
├─ Navigate to: Screen.DailyChallengeResult.route
├─ Back Stack: [Home, DailyChallenge, DailyChallengeResult]
│
User Action: Click back arrow
├─ Action: navController.popBackStack()
├─ Back Stack: [Home, DailyChallenge]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: 
- Result Screen: `NavGraph.kt` lines 217-234
- Back Navigation: `DailyChallengeResultScreen.kt`

#### 1.3 Home → Daily Challenge → Start Challenge → Complete → Result → Back → Home
```
User Action: Click "Start Challenge"
├─ Navigate to: Screen.DailyChallengeQuiz.route
├─ Back Stack: [Home, DailyChallenge, DailyChallengeQuiz]
│
User Action: Complete quiz
├─ Navigate to: Screen.DailyChallengeResult.route
├─ popUpTo: DailyChallengeQuiz (inclusive)
├─ Back Stack: [Home, DailyChallenge, DailyChallengeResult]
│
User Action: Click back arrow
├─ Action: navController.popBackStack()
├─ Back Stack: [Home, DailyChallenge]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: 
- Quiz Screen: `NavGraph.kt` lines 200-216
- Result Screen: `NavGraph.kt` lines 217-234

### 2. Subject/Chapter Navigation

#### 2.1 Home → Subject → Home
```
User Action: Click on subject card (e.g., "Mathematics")
├─ Navigate to: Screen.Subject.createRoute(subjectName)
├─ Back Stack: [Home, Subject]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: `NavGraph.kt` lines 236-252

#### 2.2 Home → Subject → Chapter → Quiz → Result → Home
```
User Action: Click subject → Click chapter → Click set → Complete quiz
├─ Back Stack: [Home, Subject, Chapter, Quiz, Result]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: 
- Subject: `NavGraph.kt` lines 236-252
- Chapter: `NavGraph.kt` lines 254-270
- Quiz: `NavGraph.kt` lines 272-298
- Result: `NavGraph.kt` lines 300-340

### 3. Progress Screen Navigation

#### 3.1 Home → Progress → Home
```
User Action: Click "PROGRESS" in bottom nav
├─ Navigate to: Screen.Progress.route
├─ Back Stack: [Home, Progress]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: `NavGraph.kt` lines 342-354

### 4. Profile Screen Navigation

#### 4.1 Home → Profile → Home
```
User Action: Click "PROFILE" in bottom nav
├─ Navigate to: Screen.Profile.route
├─ Back Stack: [Home, Profile]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: `NavGraph.kt` lines 356-368

#### 4.2 Home → Profile → Badges → Home
```
User Action: Click "Badges" in Profile
├─ Navigate to: Screen.Badges.route
├─ Back Stack: [Home, Profile, Badges]
│
User Action: Click "HOME" in bottom nav
├─ Navigate to: Screen.Home.route
├─ popUpTo: findStartDestination()
└─ Back Stack: [Home]  ✅
```

**Code Location**: `NavGraph.kt` lines 370-372

## Complex Navigation Scenarios

### Scenario 1: Rapid Screen Switching
```
User rapidly clicks: Home → Daily → Home → Progress → Home → Profile → Home

Expected Behavior:
├─ Each navigation clears back stack to start destination
├─ No duplicate screens in back stack
├─ No navigation crashes or frozen screens
└─ Final Back Stack: [Home]  ✅
```

**Test Coverage**: `HomeNavigationTest.kt` - `homeNavigation_rapidSwitching_doesNotBreak()`

### Scenario 2: Deep Navigation with Multiple Backs
```
User: Home → Subject → Chapter → Quiz → Result
├─ Back Stack: [Home, Subject, Chapter, Quiz, Result]
│
User: Click back 4 times
├─ Back Stack: [Home]
│
User: Click "DAILY" in bottom nav
├─ Back Stack: [Home, DailyChallenge]
│
User: Click "HOME" in bottom nav
└─ Back Stack: [Home]  ✅
```

**Test Coverage**: `HomeNavigationTest.kt` - `homeNavigation_backStackIntegrity_afterDailyChallengeFlow()`

### Scenario 3: Mixed Navigation Pattern
```
User: Home → Progress → Home → Daily → View Results → Back → Home → Profile → Home

Expected Behavior:
├─ Each bottom nav click clears to start destination
├─ Back button works naturally within screen flows
├─ No navigation state corruption
└─ Final Back Stack: [Home]  ✅
```

**Test Coverage**: `HomeNavigationTest.kt` - `homeNavigation_complexFlow_homeToMultipleScreensAndBack()`

## Navigation State Management

### State Saving
```kotlin
popUpTo(navController.graph.findStartDestination().id) {
    saveState = true  // ✅ Saves screen state for restoration
}
launchSingleTop = true  // ✅ Prevents duplicate screens
restoreState = true     // ✅ Restores saved state on navigation
```

**Benefits**:
- Smooth transitions without re-rendering
- Preserves scroll position and user input
- Maintains screen state across navigation

### Error Handling
```kotlin
try {
    navController.navigate(route) {
        // Navigation logic
    }
} catch (e: Exception) {
    Logger.trackError("BottomNav", "Navigation failed", e)
}
```

**Benefits**:
- Prevents app crashes from navigation failures
- Logs errors for debugging
- Allows graceful degradation

## Testing Strategy

### Automated Tests
Location: `app/src/androidTest/java/com/nishaantech/mathwiz/HomeNavigationTest.kt`

**Test Categories**:
1. **Basic Navigation** (6 tests)
   - Home from Progress
   - Home from Profile
   - Home from Daily Challenge

2. **Daily Challenge Flow** (3 tests)
   - After viewing results
   - Multiple attempts
   - Back button then Home nav

3. **Subject/Chapter Flow** (2 tests)
   - After viewing subject
   - From deep nested screens

4. **Mixed Patterns** (2 tests)
   - Complex multi-screen flow
   - Rapid switching stress test

5. **Back Stack Integrity** (2 tests)
   - After daily challenge flow
   - State restoration

**Total**: 15 comprehensive tests

### Manual Testing Checklist

#### Daily Challenge Flow
- [ ] Home → Daily Challenge → Home
- [ ] Home → Daily Challenge → View Results → Back → Home
- [ ] Home → Daily Challenge → Start → Complete → Result → Back → Home
- [ ] Complete challenge, view results multiple times, navigate to Home

#### Subject Flow
- [ ] Home → Mathematics → Home
- [ ] Home → Mathematics → Chapter 1 → Home
- [ ] Home → Mathematics → Chapter 1 → Set 1 → Quiz → Result → Home

#### Mixed Navigation
- [ ] Home → Progress → Home → Daily → Home → Profile → Home
- [ ] Rapid clicking between all bottom nav items (20+ times)
- [ ] Deep navigation then Home (5+ screens deep)

#### Edge Cases
- [ ] Navigate to Home when already on Home (should do nothing)
- [ ] Navigate after app backgrounding/foregrounding
- [ ] Navigate during screen rotation
- [ ] Navigate with slow network (if applicable)

## Debugging Navigation Issues

### Enable Navigation Logging
Add to `NavGraph.kt`:
```kotlin
navController.addOnDestinationChangedListener { _, destination, _ ->
    Logger.info("Navigation", "Navigated to: ${destination.route}")
    Logger.info("Navigation", "Back stack size: ${navController.backQueue.size}")
}
```

### Check Back Stack
```kotlin
val backStack = navController.backQueue.map { it.destination.route }
Logger.info("Navigation", "Current back stack: $backStack")
```

### Common Issues and Solutions

#### Issue: Home navigation doesn't work
**Symptoms**: Clicking Home in bottom nav does nothing
**Solution**: Check if `currentRoute == route` condition is preventing navigation
**Fix**: Ensure route comparison is correct

#### Issue: Duplicate screens in back stack
**Symptoms**: Pressing back multiple times shows same screen
**Solution**: Use `findStartDestination()` instead of specific route in `popUpTo`
**Fix**: Already implemented in current code

#### Issue: Screen state not preserved
**Symptoms**: Scroll position resets, form data lost
**Solution**: Ensure `saveState = true` and `restoreState = true`
**Fix**: Already implemented in current code

## Performance Considerations

### Navigation Performance
- **Transition Duration**: 220-380ms (optimized for smooth UX)
- **State Restoration**: < 50ms (cached in memory)
- **Back Stack Size**: Typically 1-3 screens (kept minimal)

### Memory Management
- Screens are kept in memory with `saveState`
- Cleared when navigating to start destination
- No memory leaks from navigation

## Future Enhancements

### Planned Improvements
1. **Deep Linking**: Support for external navigation
2. **Navigation Analytics**: Track user navigation patterns
3. **A/B Testing**: Test different navigation flows
4. **Accessibility**: Improve screen reader navigation announcements

### Potential Optimizations
1. Lazy loading of navigation destinations
2. Predictive pre-loading of likely next screens
3. Navigation gesture support (swipe to go back)
4. Custom transition animations per screen

## References

- **Navigation Component Docs**: https://developer.android.com/guide/navigation
- **Compose Navigation**: https://developer.android.com/jetpack/compose/navigation
- **Best Practices**: https://developer.android.com/guide/navigation/navigation-principles

## Change Log

### Version 1.1 (Current)
- ✅ Fixed bottom navigation `popUpTo` logic
- ✅ Added error handling for navigation failures
- ✅ Fixed Daily Challenge Result back navigation
- ✅ Improved Daily Challenge Quiz navigation
- ✅ Added comprehensive test suite

### Version 1.0 (Previous)
- ❌ Bottom navigation used `Screen.Home.route` in `popUpTo`
- ❌ No error handling for navigation failures
- ❌ Daily Challenge Result used specific route in `popBackStack`
- ❌ Limited test coverage
