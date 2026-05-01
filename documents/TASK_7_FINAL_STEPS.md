# Task 7: Final Steps to Add Mascot Image

## 🎯 What's Done
✅ Layout optimized for single-page display
✅ All spacing reduced for compact fit
✅ Code prepared for image asset
✅ Placeholder emoji in place
✅ Zero compilation errors

## 📋 What's Needed
You need to provide the **BrightMinds mascot image file**.

---

## 🚀 Quick Steps (5 minutes)

### Step 1: Get Your Image Ready
- File format: PNG, JPG, or WebP
- Recommended size: **220×220 pixels** (will display at 110dp)
- Transparent background preferred
- Filename: `brightminds_mascot.png`

### Step 2: Add Image to Project
**Option A - Using Android Studio (Easiest)**:
1. Open Android Studio
2. Right-click on `app/src/main/res/drawable/` folder
3. Select "New" → "Image Asset"
4. Choose your mascot image file
5. Click "Next" → "Finish"

**Option B - Manual Copy**:
1. Copy your image file
2. Paste into: `app/src/main/res/drawable/`
3. Rename to: `brightminds_mascot.png`

**Directory path**:
```
app/src/main/res/drawable/brightminds_mascot.png
```

### Step 3: Uncomment Image Code
In `OnboardingScreen.kt`, find the NameEntryScreen function (around line 430).

**Find this code**:
```kotlin
Box(
    modifier = Modifier
        .size(110.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White.copy(alpha = 0.1f)),
    contentAlignment = Alignment.Center,
) {
    // Image asset - uncomment when added to resources
    // Image(
    //     painter = painterResource(id = R.drawable.brightminds_mascot),
    //     contentDescription = "BrightMinds Mascot",
    //     modifier = Modifier.fillMaxSize(),
    //     contentScale = ContentScale.Crop,
    // )
    
    // Placeholder emoji
    Text(
        text = "🧒",
        fontSize = 60.sp,
    )
}
```

**Replace with**:
```kotlin
Box(
    modifier = Modifier
        .size(110.dp)
        .clip(RoundedCornerShape(16.dp))
        .background(Color.White.copy(alpha = 0.1f)),
    contentAlignment = Alignment.Center,
) {
    Image(
        painter = painterResource(id = R.drawable.brightminds_mascot),
        contentDescription = "BrightMinds Mascot",
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
    )
}
```

### Step 4: Build & Test
```bash
./gradlew compileDebugKotlin
```

Then run the app and navigate to the onboarding screen.

---

## ✅ Verification Checklist

After adding the image:
- [ ] Image file exists at `app/src/main/res/drawable/brightminds_mascot.png`
- [ ] Image() composable is uncommented
- [ ] Build succeeds with zero errors
- [ ] App runs without crashes
- [ ] Mascot image displays on onboarding screen
- [ ] Image is rounded (16dp corners)
- [ ] Screen fits without scrolling
- [ ] "Start Learning" button is visible
- [ ] All text is readable

---

## 📸 Expected Result

**Before** (with emoji):
```
┌─────────────────────┐
│      🧒 (emoji)     │
│   BrightMinds       │
│   One last step!    │
│  ┌───────────────┐  │
│  │ What's name?  │  │
│  │ [input field] │  │
│  │ Boy | Girl    │  │
│  │ Start Learning│  │
│  └───────────────┘  │
│   ● ○ ○ ○ ○ ○      │
│   ← Back            │
└─────────────────────┘
```

**After** (with mascot image):
```
┌─────────────────────┐
│   [Mascot Image]    │
│   BrightMinds       │
│   One last step!    │
│  ┌───────────────┐  │
│  │ What's name?  │  │
│  │ [input field] │  │
│  │ Boy | Girl    │  │
│  │ Start Learning│  │
│  └───────────────┘  │
│   ● ○ ○ ○ ○ ○      │
│   ← Back            │
└─────────────────────┘
```

---

## 🆘 Troubleshooting

**Image not showing?**
- Verify file exists at `app/src/main/res/drawable/brightminds_mascot.png`
- Check filename matches exactly (case-sensitive)
- Rebuild the project: `./gradlew clean build`

**Build error: "R.drawable.brightminds_mascot not found"?**
- Image file not in correct directory
- Filename doesn't match
- Try: `./gradlew clean` then rebuild

**Image looks stretched/distorted?**
- Image size should be square (220×220px)
- ContentScale.Crop will crop to fit 110dp square
- Adjust image if needed

---

## 📝 Notes

- The layout is already optimized for single-page display
- All spacing has been reduced for compact fit
- The "Start Learning" button is now visible without scrolling
- Image will be displayed at 110dp × 110dp with 16dp rounded corners
- Image uses ContentScale.Crop to maintain aspect ratio

---

## ⏱️ Time Estimate
- Adding image: 2 minutes
- Uncommenting code: 1 minute
- Building & testing: 2 minutes
- **Total: ~5 minutes**

---

**Ready to add the image? Just provide the file and follow the steps above!**
