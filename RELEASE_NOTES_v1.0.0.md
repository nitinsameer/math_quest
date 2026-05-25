# MathQuest v1.0.0 - Release Notes

## Critical Fix: Data Loading Issue

### Problem
The release APK (v1.0.0) was failing to load chapters on fresh installs with error:
```
Failed to load data: Failed to seed any subjects! All 7 files failed to load.
```

### Root Cause
The issue was caused by **ProGuard/R8 obfuscation and resource shrinking** in the release build configuration:
1. **Obfuscation** was stripping the JSON data classes needed for Gson deserialization
2. **Resource shrinking** was potentially removing asset files
3. The combination made the app unable to parse JSON files from assets

### Solution Applied

#### 1. Disabled Minification & Resource Shrinking
**File: `app/build.gradle.kts`**
```gradle
release {
    isMinifyEnabled = false          // Disabled ProGuard/R8 obfuscation
    isShrinkResources = false        // Disabled resource shrinking
    ...
}
```

#### 2. Simplified ProGuard Rules
**File: `app/proguard-rules.pro`**
- Removed aggressive obfuscation settings
- Kept all data model classes completely intact
- Ensured Gson can access all fields for JSON deserialization
- Removed optimization passes that were causing issues

#### 3. Fixed Backup Configuration
**File: `app/src/main/res/xml/backup_rules.xml`**
- Fixed invalid backup rules that were causing lint errors
- Simplified to only include shared preferences

#### 4. Added Explicit Asset Configuration
**File: `app/build.gradle.kts`**
```gradle
sourceSets {
    getByName("main") {
        assets.srcDirs("src/main/assets")
    }
}
```

#### 5. Enhanced Error Logging
**File: `app/src/main/java/com/nishaantech/mathwiz/data/QuizRepository.kt`**
- Added detailed error messages showing which files failed
- Lists available assets in the directory
- Distinguishes between file-not-found vs. parsing errors

### What's Included in v1.0.0
✅ All 7 subject JSON files (Math, English, Hindi, EVS, GK, Computer, Reasoning)
✅ Complete chapter, set, and question data
✅ Database seeding on first launch
✅ Proper error handling and logging

### Installation Instructions
1. Uninstall the previous version from your device
2. Install `app-release-v1.0.0.apk`
3. Launch the app
4. Chapters should load successfully on the home screen

### Testing Checklist
- [ ] App launches without errors
- [ ] Home screen displays all 7 subjects
- [ ] Can navigate to each subject
- [ ] Can see chapters for each subject
- [ ] Can start a quiz
- [ ] Progress is saved correctly

### Build Configuration
- **Minification**: Disabled
- **Resource Shrinking**: Disabled
- **ProGuard**: Simplified rules (no aggressive obfuscation)
- **Target SDK**: 35
- **Min SDK**: 26
- **Version Code**: 10
- **Version Name**: 1.0.0

### Performance Notes
- APK size: ~14.4 MB (slightly larger due to disabled minification, but ensures stability)
- First launch will take 2-3 seconds for database seeding
- Subsequent launches are instant

### Future Improvements
Once this version is stable and working correctly, we can:
1. Re-enable minification with proper ProGuard rules
2. Optimize resource shrinking
3. Reduce APK size while maintaining functionality

---
**Build Date**: May 23, 2026
**Status**: Ready for Testing
