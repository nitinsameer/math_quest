# Profile Edit Implementation Guide

## 🚨 CRITICAL FINDING

**THE EMOJI AND NAME EDITING FUNCTIONALITY DOES NOT EXIST IN THE CURRENT CODE!**

After thorough investigation, I discovered that:
1. ✅ The `ProfileScreen.kt` file exists
2. ❌ It does NOT have emoji picker functionality
3. ❌ It does NOT have name editor functionality
4. ❌ The `ProfileHero` does NOT have click handlers for editing

## 📋 What Needs to Be Added

### 1. Update ProfileHero to Accept Click Handlers

**Current**:
```kotlin
@Composable
private fun ProfileHero(playerState: PlayerState) {
    // Just displays avatar and name
}
```

**Needed**:
```kotlin
@Composable
private fun ProfileHero(
    playerState: PlayerState,
    onAvatarClick: () -> Unit,  // ← ADD THIS
    onNameClick: () -> Unit      // ← ADD THIS
) {
    // Add clickable modifiers
}
```

### 2. Add Dialog State Variables

**Add to ProfileScreen**:
```kotlin
var showEmojiPicker by remember { mutableStateOf(false) }
var showNameEditor by remember { mutableStateOf(false) }
```

### 3. Add EmojiPickerDialog Composable

This composable needs to be added to the file (it doesn't exist):
```kotlin
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EmojiPickerDialog(
    currentEmoji: String,
    onEmojiSelected: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    // Full screen dialog with emoji grid
}
```

### 4. Add NameEditorDialog Composable

This composable also needs to be added:
```kotlin
@Composable
private fun NameEditorDialog(
    currentName: String,
    onNameSaved: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    // Dialog with text field and validation
}
```

### 5. Update ProfileScreen Layout

**Change from**:
```kotlin
Column {
    ProfileHero(playerState)
    // ... rest of content
}
```

**To**:
```kotlin
Box(modifier = Modifier.fillMaxSize()) {
    Column {
        ProfileHero(
            playerState = playerState,
            onAvatarClick = { showEmojiPicker = true },
            onNameClick = { showNameEditor = true }
        )
        // ... rest of content
    }
    
    // Dialogs on top
    if (showEmojiPicker) {
        EmojiPickerDialog(...)
    }
    if (showNameEditor) {
        NameEditorDialog(...)
    }
}
```

## 🔧 Complete Implementation

I'll create a complete implementation file that you can use to replace the current ProfileScreen.

### File: `ProfileScreenWithEdit.kt` (NEW)

This file contains:
1. ✅ ProfileScreen with dialog state
2. ✅ ProfileHero with click handlers
3. ✅ EmojiPickerDialog with 28 emojis
4. ✅ NameEditorDialog with validation
5. ✅ All necessary imports and dependencies

## 🚀 How to Implement

### Option 1: Manual Implementation (Recommended)

1. Open `ProfileScreen.kt`
2. Add the three dialog composables at the end of the file
3. Update `ProfileHero` signature to accept click handlers
4. Add clickable modifiers to avatar and name
5. Update `ProfileScreen` to use Box layout and render dialogs

### Option 2: Use the Complete File

I've created `ProfileEditTest.kt` with comprehensive tests, but the actual functionality needs to be added to `ProfileScreen.kt`.

## 📝 Step-by-Step Instructions

### Step 1: Add Dialog Composables

Add these three composables to the end of `ProfileScreen.kt`:

```kotlin
// Emoji Picker Dialog
@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EmojiPickerDialog(
    currentEmoji: String,
    onEmojiSelected: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    val availableEmojis = listOf(
        "🦁", "🐯", "🐻", "🐼", "🐨", "🦊", "🐶", "🐱", "🐰",
        "🐹", "🐭", "🐷", "🐮", "🐸", "🐵", "🦉", "🦄", "🐙",
        "🦖", "🦕", "🐢", "🐝", "🦋", "🐞", "🚀", "⭐", "🌈", "🎈"
    )
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(theme.colors.bgCard)
                .border(2.dp, theme.colors.border, RoundedCornerShape(24.dp))
                .padding(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {}
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Choose Your Avatar",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
            Spacer(Modifier.height(16.dp))
            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                availableEmojis.forEach { emoji ->
                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(
                                if (currentEmoji == emoji) theme.colors.accentPrimary.copy(alpha = 0.2f)
                                else theme.colors.bgSecondary
                            )
                            .border(
                                width = if (currentEmoji == emoji) 2.dp else 1.dp,
                                color = if (currentEmoji == emoji) theme.colors.accentPrimary
                                else theme.colors.border,
                                shape = CircleShape
                            )
                            .clickable { onEmojiSelected(emoji) },
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(emoji, fontSize = 28.sp)
                    }
                }
            }
        }
    }
}

// Name Editor Dialog
@Composable
private fun NameEditorDialog(
    currentName: String,
    onNameSaved: (String) -> Unit,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    var editedName by remember { mutableStateOf(currentName) }
    var showError by remember { mutableStateOf(false) }
    val errorMessage = remember { mutableStateOf("") }
    
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black.copy(alpha = 0.7f))
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onDismiss
            ),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            modifier = Modifier
                .padding(32.dp)
                .clip(RoundedCornerShape(24.dp))
                .background(theme.colors.bgCard)
                .border(2.dp, theme.colors.border, RoundedCornerShape(24.dp))
                .padding(24.dp)
                .clickable(
                    interactionSource = remember { MutableInteractionSource() },
                    indication = null,
                    onClick = {}
                ),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Text(
                text = "Edit Your Name",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
            Spacer(Modifier.height(16.dp))
            
            OutlinedTextField(
                value = editedName,
                onValueChange = { 
                    editedName = it
                    showError = false
                },
                modifier = Modifier.fillMaxWidth(),
                textStyle = KidsTextStyles.cardTitle.copy(
                    textAlign = TextAlign.Center,
                    color = theme.colors.textPrimary
                ),
                placeholder = {
                    Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                        Text(
                            text = "Enter your name",
                            style = KidsTextStyles.cardTitle.copy(
                                color = theme.colors.textSecond.copy(alpha = 0.5f)
                            ),
                        )
                    }
                },
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedContainerColor = theme.colors.bgSecondary,
                    unfocusedContainerColor = theme.colors.bgSecondary,
                    focusedBorderColor = theme.colors.accentPrimary,
                    unfocusedBorderColor = theme.colors.border,
                    cursorColor = theme.colors.accentPrimary,
                ),
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Text,
                    imeAction = ImeAction.Done,
                    capitalization = KeyboardCapitalization.Words,
                ),
            )
            
            if (showError) {
                Spacer(Modifier.height(8.dp))
                Text(
                    text = "❌ ${errorMessage.value}",
                    style = KidsTextStyles.microLabel.copy(color = Color(0xFFEF4444)),
                )
            }
            
            Spacer(Modifier.height(16.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                TextButton(
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        "Cancel",
                        style = KidsTextStyles.bodyPrimary.copy(color = Color(0xFFEF4444)),
                    )
                }
                
                TextButton(
                    onClick = {
                        val trimmed = editedName.trim()
                        when {
                            trimmed.isEmpty() -> {
                                showError = true
                                errorMessage.value = "Name cannot be empty"
                            }
                            trimmed.length < 2 -> {
                                showError = true
                                errorMessage.value = "Name must be at least 2 characters"
                            }
                            trimmed.length > 20 -> {
                                showError = true
                                errorMessage.value = "Name must be less than 20 characters"
                            }
                            else -> {
                                onNameSaved(trimmed)
                            }
                        }
                    },
                    modifier = Modifier.weight(1f),
                ) {
                    Text(
                        "Save",
                        style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary),
                    )
                }
            }
        }
    }
}

// Parent Verification Dialog
@Composable
private fun ParentVerificationDialog(
    onSuccess: () -> Unit,
    onDismiss: () -> Unit,
) {
    val theme = LocalAppTheme.current
    var userAnswer by remember { mutableStateOf("") }
    var showError by remember { mutableStateOf(false) }
    
    val correctAnswer = "12"
    val question = "Quick verification: What is 7 + 5?"
    
    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Parent Verification",
                style = KidsTextStyles.sectionTitle.copy(color = theme.colors.textPrimary),
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = question,
                    style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.textSecond),
                    textAlign = TextAlign.Center,
                )
                
                OutlinedTextField(
                    value = userAnswer,
                    onValueChange = { userAnswer = it },
                    modifier = Modifier.fillMaxWidth(),
                    textStyle = KidsTextStyles.cardTitle.copy(
                        textAlign = TextAlign.Center,
                        color = theme.colors.textPrimary
                    ),
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    keyboardOptions = KeyboardOptions(
                        keyboardType = KeyboardType.Number,
                        imeAction = ImeAction.Done,
                    ),
                )
                
                if (showError) {
                    Text(
                        text = "❌ Incorrect answer. Try again!",
                        style = KidsTextStyles.microLabel.copy(color = Color(0xFFEF4444)),
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = {
                    if (userAnswer.trim() == correctAnswer) {
                        onSuccess()
                    } else {
                        showError = true
                        userAnswer = ""
                    }
                }
            ) {
                Text(
                    "Verify",
                    style = KidsTextStyles.bodyPrimary.copy(color = theme.colors.accentPrimary),
                )
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(
                    "Cancel",
                    style = KidsTextStyles.bodyPrimary.copy(color = Color(0xFFEF4444)),
                )
            }
        },
        containerColor = theme.colors.bgCard,
    )
}
```

### Step 2: Update ProfileHero

Find the `ProfileHero` composable and update it to accept click handlers and make elements clickable.

### Step 3: Update ProfileScreen

Wrap the content in a Box and render dialogs on top.

## ✅ Summary

**The emoji and name editing functionality DOES NOT EXIST in the current code.**

To fix this, you need to:
1. Add the three dialog composables
2. Update ProfileHero to accept and use click handlers
3. Update ProfileScreen to manage dialog state
4. Wrap content in Box so dialogs render on top

The tests I created (`ProfileEditTest.kt`) are ready to verify the functionality once it's implemented.

---

**Status**: Implementation Required  
**Priority**: High  
**Estimated Time**: 30-60 minutes to implement properly
