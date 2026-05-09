# ✅ IMPLEMENTATION CHECKLIST - Google Play Compliance

**Status**: Ready to implement  
**Estimated Time**: 1-2 hours  
**Priority**: HIGH (before Google Play submission)

---

## 📋 TASKS

### Task 1: Fix External Privacy Policy Link ⚠️ MEDIUM PRIORITY

**Status**: Not started  
**Time**: 1-2 hours  
**Difficulty**: Medium

#### Option A: In-App WebView (RECOMMENDED)

- [ ] Add WebView dependency to `app/build.gradle.kts`
- [ ] Create `PrivacyPolicyScreen.kt` in `ui/privacy/` folder
- [ ] Add `PrivacyPolicy` route to `Screen.kt`
- [ ] Add composable to `NavGraph.kt`
- [ ] Update `ProfileScreen.kt` to accept `onPrivacyPolicyClick` callback
- [ ] Update `ProfileOptions` function to use callback
- [ ] Update NavGraph ProfileScreen call with new callback
- [ ] Test on physical device
- [ ] Verify no crashes
- [ ] Verify WebView loads correctly

**Files to Modify**:
1. `app/build.gradle.kts` - Add dependency
2. `app/src/main/java/com/nishaantech/mathwiz/ui/privacy/PrivacyPolicyScreen.kt` - Create new file
3. `app/src/main/java/com/nishaantech/mathwiz/navigation/Screen.kt` - Add route
4. `app/src/main/java/com/nishaantech/mathwiz/navigation/NavGraph.kt` - Add composable
5. `app/src/main/java/com/nishaantech/mathwiz/ui/profile/ProfileScreen.kt` - Update callbacks

#### Option B: Warning Dialog (SIMPLER)

- [ ] Update `ProfileScreen.kt` to add warning dialog state
- [ ] Add AlertDialog composable
- [ ] Update OptionRow click handler
- [ ] Test on physical device
- [ ] Verify dialog appears
- [ ] Verify "Continue" opens browser
- [ ] Verify "Cancel" closes dialog

**Files to Modify**:
1. `app/src/main/java/com/nishaantech/mathwiz/ui/profile/ProfileScreen.kt` - Add dialog

---

### Task 2: Create Comprehensive Privacy Policy 📄 HIGH PRIORITY

**Status**: Not started  
**Time**: 1-2 hours  
**Difficulty**: Low

- [ ] Create `PRIVACY_POLICY.md` in project root
- [ ] Cover all required sections:
  - [ ] What data is collected
  - [ ] How data is used
  - [ ] How data is protected
  - [ ] Parental rights
  - [ ] Data deletion process
  - [ ] Contact information
  - [ ] COPPA compliance statement
  - [ ] GDPR compliance statement
- [ ] Host on website or in-app
- [ ] Link from app
- [ ] Review for accuracy

**Template Sections**:
```
1. Introduction
2. Data We Collect
3. How We Use Data
4. Data Protection
5. Parental Rights
6. Data Deletion
7. Contact Information
8. COPPA Compliance
9. GDPR Compliance
10. Changes to Policy
```

---

### Task 3: Test Parental Consent Flow 🧪 HIGH PRIORITY

**Status**: Not started  
**Time**: 30 minutes  
**Difficulty**: Low

- [ ] Test on Android 26+ device
- [ ] Verify consent screen appears on first launch
- [ ] Verify all checkboxes work
- [ ] Verify "Proceed" button disabled until all required checkboxes checked
- [ ] Verify parent email validation
- [ ] Verify child age validation
- [ ] Verify analytics consent optional
- [ ] Verify data saved after consent
- [ ] Verify consent not asked again on subsequent launches
- [ ] Verify parent dashboard accessible

**Test Cases**:
1. First launch → Consent screen appears
2. Empty email → Error message
3. Invalid email → Error message
4. Valid email + age + privacy checked → Proceed enabled
5. Analytics unchecked → Still allowed to proceed
6. After consent → Home screen appears
7. Relaunch app → No consent screen

---

### Task 4: Test Data Deletion 🗑️ HIGH PRIORITY

**Status**: Not started  
**Time**: 30 minutes  
**Difficulty**: Low

- [ ] Navigate to Parent Dashboard
- [ ] Click "Reset Progress"
- [ ] Verify confirmation dialog appears
- [ ] Click "Reset" button
- [ ] Verify all data cleared:
  - [ ] Quiz scores reset to 0
  - [ ] XP reset to 0
  - [ ] Level reset to 1
  - [ ] Badges cleared
  - [ ] Streak reset to 0
- [ ] Verify app still functional after reset
- [ ] Verify can take quiz again

**Test Cases**:
1. Complete quiz → Scores saved
2. Open Parent Dashboard → Stats show
3. Click Reset → Confirmation dialog
4. Click Reset → Data cleared
5. Verify all stats reset to 0
6. Take quiz again → Works normally

---

### Task 5: Verify Permissions 🔐 HIGH PRIORITY

**Status**: Not started  
**Time**: 15 minutes  
**Difficulty**: Low

- [ ] Check AndroidManifest.xml
- [ ] Verify only VIBRATE permission declared
- [ ] Verify no INTERNET permission
- [ ] Verify no LOCATION permission
- [ ] Verify no CAMERA permission
- [ ] Verify no MICROPHONE permission
- [ ] Verify no CONTACTS permission
- [ ] Verify no STORAGE permission
- [ ] Test app on device
- [ ] Verify no permission prompts appear

**Verification**:
```bash
# Check permissions in manifest
grep -i "uses-permission" app/src/main/AndroidManifest.xml

# Should only show:
# <uses-permission android:name="android.permission.VIBRATE" />
```

---

### Task 6: Build Release APK/AAB 🏗️ HIGH PRIORITY

**Status**: Not started  
**Time**: 30 minutes  
**Difficulty**: Low

- [ ] Ensure ProGuard rules are correct
- [ ] Verify Gson data classes are preserved
- [ ] Build release APK for testing
- [ ] Build release AAB for Play Store
- [ ] Verify build succeeds
- [ ] Verify no warnings
- [ ] Test APK on physical device
- [ ] Verify JSON loading works
- [ ] Verify no crashes

**Build Commands**:
```bash
# Build release APK
./gradlew assembleRelease

# Build release AAB
./gradlew bundleRelease

# Verify APK
aapt dump badging app/build/outputs/apk/release/app-release.apk
```

---

### Task 7: Fill Google Play Data Safety Form 📋 HIGH PRIORITY

**Status**: Not started  
**Time**: 30 minutes  
**Difficulty**: Low

- [ ] Go to Google Play Console
- [ ] Select app
- [ ] Go to "Data Safety" section
- [ ] Fill out form:
  - [ ] Data collection: Player name, emoji, quiz scores
  - [ ] Data sharing: Not shared with third parties
  - [ ] Data retention: Until app uninstall or manual reset
  - [ ] Security: AES-256-GCM encryption
  - [ ] Parental consent: Required
  - [ ] Analytics: Disabled by default
  - [ ] Ads: None
  - [ ] Permissions: Only VIBRATE
- [ ] Review for accuracy
- [ ] Submit form

**Form Fields**:
```
1. Does your app collect or share personal data?
   → Yes (player name, email, age)

2. What data is collected?
   → Player name, emoji, quiz scores, parent email, child age

3. Is data shared with third parties?
   → No

4. How long is data retained?
   → Until app uninstall or manual reset

5. Is data encrypted?
   → Yes (AES-256-GCM)

6. Is parental consent required?
   → Yes

7. Are analytics enabled?
   → No (disabled by default)

8. Are ads shown?
   → No

9. What permissions are requested?
   → VIBRATE only
```

---

### Task 8: Set Target Audience 👶 HIGH PRIORITY

**Status**: Not started  
**Time**: 5 minutes  
**Difficulty**: Low

- [ ] Go to Google Play Console
- [ ] Select app
- [ ] Go to "App content" section
- [ ] Set target audience:
  - [ ] Select "Children" (under 13)
  - [ ] Confirm Families Policy compliance
  - [ ] Confirm COPPA compliance
  - [ ] Confirm no ads
  - [ ] Confirm no tracking
- [ ] Save changes

---

### Task 9: Final Testing 🧪 HIGH PRIORITY

**Status**: Not started  
**Time**: 1 hour  
**Difficulty**: Low

- [ ] Test on Android 26 device
- [ ] Test on Android 35 device
- [ ] Test on tablet
- [ ] Test on phone
- [ ] Verify all screens load
- [ ] Verify no crashes
- [ ] Verify no permission prompts
- [ ] Verify parental consent flow
- [ ] Verify quiz functionality
- [ ] Verify badge system
- [ ] Verify data deletion
- [ ] Verify theme switching
- [ ] Verify parent dashboard
- [ ] Verify privacy policy link
- [ ] Check battery usage
- [ ] Check memory usage
- [ ] Check network usage (should be 0)

**Test Devices**:
- [ ] Android 26 (minimum)
- [ ] Android 30 (mid-range)
- [ ] Android 35 (latest)

---

### Task 10: Submit to Google Play 🚀 HIGH PRIORITY

**Status**: Not started  
**Time**: 30 minutes  
**Difficulty**: Low

- [ ] Prepare release notes
- [ ] Upload AAB v7
- [ ] Fill out store listing:
  - [ ] Title
  - [ ] Short description
  - [ ] Full description
  - [ ] Screenshots
  - [ ] Feature graphic
  - [ ] Privacy policy URL
- [ ] Set pricing (free)
- [ ] Set target audience (children)
- [ ] Confirm compliance
- [ ] Submit for review
- [ ] Monitor review status

**Release Notes Template**:
```
Version 1.0.2 - Initial Release

Features:
- 7 subjects with 100+ chapters
- 114 badges to unlock
- Adaptive difficulty system
- Daily challenges
- XP and level system
- Parental controls
- Offline-first design
- AES-256 encryption

Improvements:
- Fixed JSON loading in release build
- Enhanced security
- Improved performance

Compliance:
- COPPA compliant
- GDPR compliant
- Google Play Families Policy compliant
```

---

## 📊 PROGRESS TRACKING

### Completion Status

| Task | Status | Time | Notes |
|------|--------|------|-------|
| 1. Fix Privacy Link | ⬜ Not Started | 1-2h | Choose Option A or B |
| 2. Create Privacy Policy | ⬜ Not Started | 1-2h | Required for submission |
| 3. Test Consent Flow | ⬜ Not Started | 30m | Critical for compliance |
| 4. Test Data Deletion | ⬜ Not Started | 30m | Required for COPPA |
| 5. Verify Permissions | ⬜ Not Started | 15m | Quick check |
| 6. Build Release | ⬜ Not Started | 30m | Test on device |
| 7. Fill Data Safety | ⬜ Not Started | 30m | Google Play requirement |
| 8. Set Target Audience | ⬜ Not Started | 5m | Google Play requirement |
| 9. Final Testing | ⬜ Not Started | 1h | Comprehensive testing |
| 10. Submit to Play | ⬜ Not Started | 30m | Final step |

**Total Time**: ~6-7 hours

---

## 🎯 PRIORITY ORDER

### Must Do (Before Submission)
1. ✅ Task 7: Fill Data Safety Form
2. ✅ Task 8: Set Target Audience
3. ✅ Task 2: Create Privacy Policy
4. ✅ Task 6: Build Release AAB
5. ✅ Task 9: Final Testing

### Should Do (Recommended)
6. ✅ Task 1: Fix Privacy Link (Option A recommended)
7. ✅ Task 3: Test Consent Flow
8. ✅ Task 4: Test Data Deletion

### Nice to Have
9. ✅ Task 5: Verify Permissions (quick check)
10. ✅ Task 10: Submit to Play (final step)

---

## 📝 NOTES

### For Option A (In-App WebView)
- More work but better UX
- Shows commitment to child safety
- Aligns with best practices
- Recommended for production

### For Option B (Warning Dialog)
- Simpler implementation
- Still compliant
- Faster to implement
- Good for MVP

### Privacy Policy
- Must be comprehensive
- Must cover COPPA/GDPR
- Must be accessible
- Must be accurate

### Testing
- Test on multiple devices
- Test on multiple Android versions
- Test all user flows
- Test edge cases

---

## ✅ SIGN-OFF

- [ ] All tasks completed
- [ ] All tests passed
- [ ] Privacy policy reviewed
- [ ] Data Safety form filled
- [ ] Ready for submission

---

**Last Updated**: May 5, 2026  
**Status**: Ready to implement  
**Next Step**: Choose Option A or B for privacy link fix
