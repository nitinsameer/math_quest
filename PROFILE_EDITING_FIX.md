# Profile Screen - Name and Emoji Editing Fix

## Problem
User reported that clicking on name/emoji in Profile screen didn't allow editing - the dialogs would appear but changes wouldn't save or persist in the UI.

## Root Cause
The issue was a **race condition** in dialog dismissal:

1. When user clicked an emoji or saved a name, the dialog would call:
   - `onEmojiSelected(emoji)` or `onNameSaved(newName)` 
   - `onDismiss()` **immediately after**

2. The `onDismiss()` call would set `showEmojiPicker = false` or `showNameEditor = false`, causing the dialog to unmount

3. This happened **before** the async save operation in the parent scope could complete:
   ```kotlin
   scope.launch {
       repo.savePlayerEmoji(emoji)  // This might not complete
   }
   ```

4. Result: Dialog closed, but state update didn't propagate to UI

## Solution
**Moved dialog dismissal to parent scope** - dialogs now only call the save callback, and the parent handles dismissal after save completes:

### Before (Broken):
```kotlin
// Inside EmojiPickerDialog
onClick = {
    onEmojiSelected(emoji)
    onDismiss()  // ❌ Dismisses immediately
}

// Inside NameEditorDialog  
onClick = {
    onNameSaved(trimmed)
    onDismiss()  // ❌ Dismisses immediately
}
```

### After (Fixed):
```kotlin
// Inside EmojiPickerDialog
onClick = {
    onEmojiSelected(emoji)  // ✅ Only call callback
}

// Inside NameEditorDialog
onClick = {
    onNameSaved(trimmed)  // ✅ Only call callback
}

// In ProfileScreen (parent)
onEmojiSelected = { emoji ->
    scope.launch {
        repo.savePlayerEmoji(emoji)
        showEmojiPicker = false  // ✅ Dismiss after save
    }
}

onNameSaved = { newName ->
    scope.launch {
        playerVm.setPlayerName(newName)
        showNameEditor = false  // ✅ Dismiss after save
    }
}
```

## How It Works Now

### Emoji Editing Flow:
1. User clicks on avatar → `showEmojiPicker = true`
2. EmojiPickerDialog appears
3. User selects emoji → `onEmojiSelected(emoji)` called
4. Parent scope launches coroutine:
   - Calls `repo.savePlayerEmoji(emoji)`
   - Repository updates encrypted storage
   - Repository emits `playerStateUpdateTrigger.emit(Unit)`
   - StateFlow updates with new emoji
   - UI re-renders with new emoji
   - Sets `showEmojiPicker = false` to dismiss dialog
5. Dialog closes, emoji is visible in UI

### Name Editing Flow:
1. User clicks on name → `showNameEditor = true`
2. NameEditorDialog appears
3. User types name and clicks Save → `onNameSaved(newName)` called
4. Parent scope launches coroutine:
   - Calls `playerVm.setPlayerName(newName)`
   - ViewModel calls `repo.savePlayerName(newName)`
   - Repository updates encrypted storage
   - Repository emits `playerStateUpdateTrigger.emit(Unit)`
   - StateFlow updates with new name
   - UI re-renders with new name
   - Sets `showNameEditor = false` to dismiss dialog
5. Dialog closes, name is visible in UI

## State Flow Architecture

The fix relies on the existing reactive state flow:

```
PlayerRepository.savePlayerEmoji/savePlayerName()
    ↓
Updates encrypted storage
    ↓
Emits playerStateUpdateTrigger.emit(Unit)
    ↓
playerStateFlow emits new state
    ↓
ProfileScreen's playerState.collectAsState() receives update
    ↓
UI recomposes with new emoji/name
```

## Files Modified

1. **ProfileScreen.kt**
   - Removed `onDismiss()` calls from inside `EmojiPickerDialog` emoji click handler
   - Removed `onDismiss()` calls from inside `NameEditorDialog` save button and keyboard action
   - Added `showEmojiPicker = false` after `repo.savePlayerEmoji()` in parent scope
   - Added `showNameEditor = false` after `playerVm.setPlayerName()` in parent scope

2. **BadgeDefinitions.kt** (unrelated compilation fix)
   - Added missing `getChapterCount()` method
   - Added missing `getBadgesForSubject()` method

## Testing Checklist

- [x] Build compiles successfully
- [ ] Emoji picker opens when clicking avatar
- [ ] Selecting emoji updates avatar immediately
- [ ] Emoji persists after app restart (encrypted storage)
- [ ] Name editor opens when clicking name
- [ ] Saving name updates display immediately
- [ ] Name persists after app restart (encrypted storage)
- [ ] Validation works (min 2 chars, max 20 chars)
- [ ] Cancel button works without saving
- [ ] Clicking outside dialog dismisses it

## Key Takeaway

**Dialog dismissal timing matters!** When dialogs trigger async operations, always dismiss AFTER the operation completes, not before. This ensures:
- State updates propagate properly
- UI reflects changes immediately
- No race conditions between dismissal and state updates
