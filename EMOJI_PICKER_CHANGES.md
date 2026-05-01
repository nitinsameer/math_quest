# Profile Emoji Picker Implementation

## Summary
Replaced the boy/girl selection on the onboarding screen with a customizable emoji picker. The selected emoji is now used throughout the app and can be changed from the profile screen.

## Changes Made

### 1. Data Model Updates

#### `PlayerState.kt`
- Added `profileEmoji: String = "😊"` field to store the user's selected profile emoji
- Default emoji is set to 😊 (smiling face)

#### `PlayerRepository.kt`
- Added `savePlayerProfile(name: String, emoji: String)` method to save both name and emoji together

### 2. Onboarding Screen Changes

#### `OnboardingViewModel.kt`
- Replaced `selectedGender` with `selectedEmoji` state
- Changed `setGender()` to `setEmoji()` method
- Updated `onConfirm()` to call `repo.savePlayerProfile()` instead of `savePlayerName()`
- Removed gender validation from `isNameValid()`

#### `OnboardingScreen.kt`
- Replaced boy/girl selection with an emoji picker grid
- Created `EmojiPickerGrid` composable with 25 curated emojis organized in 5x5 grid
- Replaced `GenderCard` with `EmojiCard` composable
- Emojis include: faces, animals, objects, and symbols

#### `Strings.kt`
- Changed `ONBOARDING_BOY_OR_GIRL` to `ONBOARDING_CHOOSE_EMOJI`

### 3. Profile Screen Updates

#### `ProfileScreen.kt`
- Updated profile hero to display `playerState.profileEmoji` instead of theme emoji
- Added clickable edit icon overlay on profile avatar
- Created `EditEmojiDialog` composable for changing emoji from profile screen
- Added `showEditEmojiDialog` state management

#### `PlayerViewModel.kt`
- Added `updateProfileEmoji(emoji: String)` method
- Updated `resetProgress()` to preserve both `playerName` and `profileEmoji`

#### `HomeViewModel.kt`
- Updated `resetProgress()` to preserve both `playerName` and `profileEmoji`

### 4. Navigation Bar Updates

#### `BottomNavBar.kt`
- Added `playerState` collection to access user's profile emoji
- Updated `NavBarItem` to accept `playerEmoji` parameter
- Profile tab now displays user's selected emoji instead of theme default

### 5. Home Screen Updates

#### `HomeScreen.kt`
- Added profile emoji display in header next to user's name
- Emoji appears in a circular badge with border matching theme accent color

## Emoji Selection

The app includes 25 carefully curated emojis organized into categories:

**Faces & Expressions:**
- 😊 😎 🤓 😇 🥳 🤩

**Animals:**
- 😺 🐶 🐼 🦊 🦁 🐯 🐸 🐙 🦄

**Objects & Symbols:**
- 🌟 ⚡ 🔥 🎨 🎮 ⚽ 🏀 🎸 🚀 🌈

## User Experience

1. **Onboarding:** Users select their profile emoji during initial setup
2. **Profile Screen:** Users can tap their avatar to change emoji anytime
3. **Navigation:** Selected emoji appears in the bottom navigation profile tab
4. **Home Screen:** Emoji displays in header next to user's name
5. **Persistence:** Emoji is preserved even when progress is reset

## Technical Notes

- All emoji changes are reactive and update immediately across the app
- Emoji is stored in DataStore preferences as part of PlayerState
- Default emoji (😊) is used for existing users who haven't selected one yet
- Build successful with no compilation errors or diagnostics issues
