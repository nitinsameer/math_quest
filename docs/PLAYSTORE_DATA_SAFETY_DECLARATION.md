# Play Store Data Safety Declaration

Use this template when filling out the "Data Safety" section in Play Console.

**Location**: Play Console → Your App → Policies → Data Safety

---

## PART 1: DATA YOU COLLECT

### Question: "What data does your app collect?"

**SELECT THESE (with ✅ checks)**:

- [x] **App activity**
  - App interactions (quiz completion, badge unlock, etc.)
  - User ID (OPTIONAL - only if user opts in for analytics)
  
- [x] **Device information**
  - Device model, OS version (for crash reporting only)
  
- [ ] **Approximate location**
  - NOT COLLECTED

- [ ] **Precise location**
  - NOT COLLECTED

- [ ] **Personal info**
  - NOT COLLECTED (no names, ages, emails stored)

- [ ] **Health/fitness**
  - NOT COLLECTED

- [ ] **Financial info**
  - NOT COLLECTED

- [ ] **Messages**
  - NOT COLLECTED

- [ ] **Photos/media**
  - NOT COLLECTED

- [ ] **Contacts**
  - NOT COLLECTED

- [ ] **Calendar**
  - NOT COLLECTED

- [ ] **SMS**
  - NOT COLLECTED

- [ ] **Call logs**
  - NOT COLLECTED

---

## PART 2: DATA USAGE

### For "App activity":
- **Purpose**: Crash monitoring, usage analytics (OPTIONAL)
- **Required for functionality**: Crash monitoring (required), Analytics (optional)
- **Retained for**: Up to 30 days (standard Firebase retention)
- **Shared with third parties**: Firebase only (Google)

### For "Device information":
- **Purpose**: Crash diagnostics, performance monitoring
- **Required for functionality**: Yes (for crash reports)
- **Retained for**: Up to 30 days (standard Firebase retention)
- **Shared with third parties**: Firebase only (Google)

---

## PART 3: DATA SECURITY

### Question: "Is all user data encrypted?"

**SELECT**: YES

**Details**:
- Data at rest: AES-256-GCM encryption
- Data in transit: HTTPS/TLS encryption
- Key management: Android Keystore (hardware-backed when available)
- Implementation: `androidx.security.crypto`

---

## PART 4: DATA DELETION

### Question: "Can users delete their data?"

**SELECT**: YES

**How**:
```
1. Open Settings on device
2. Go to Apps → BrightMinds → Storage
3. Select "Clear Storage" to delete all data
4. Or contact: [YOUR EMAIL]
```

**Implementation Path**: `app/src/main/java/com/nishaantech/mathwiz/util/ParentalControlsManager.kt:155`
- `requestDataDeletion()` method available
- Deletion timestamp tracked for compliance

---

## PART 5: PARENTAL CONSENT

### Question: "Is parental consent required?"

**SELECT**: YES

**Details**:
- **Target age**: 5-10 years
- **Consent requirement**: MANDATORY before any data collection
- **Consent method**: In-app checkbox requiring parental confirmation
- **Implementation**: `app/src/main/java/com/nishaantech/mathwiz/ui/onboarding/ParentalConsentScreen.kt`

**Screenshots to provide**:
1. App launch → Parental consent screen (required)
2. Consent checkboxes (2 required: parent confirmation + privacy policy acknowledgment)
3. Analytics opt-in (optional checkbox)
4. "I Agree" button (disabled until required boxes checked)

---

## PART 6: CONTENT RATING

### Question: "What is the content rating?"

**SELECT**: **Kids (5-10 years)**

**Reasoning**:
- All content is educational (math, science, language)
- No violence, sexual content, or profanity
- No ads, in-app purchases, or external links (except privacy policy)
- Age-appropriate difficulty levels
- Required parental consent

---

## PART 7: DATA RETENTION

### Firebase Analytics
- **Data retention**: 30 days (default Firebase setting)
- **Minimum retention**: Cannot be set below 14 days on Firebase
- **User opt-out**: Available via parental consent screen

### Crash Reporting (Crashlytics)
- **Data retention**: 30 days (default Firebase setting)
- **User opt-out**: Available via parental consent screen

### Player Progress (Local)
- **Data retention**: Until user deletes app or clears app storage
- **User can delete**: Via device settings → Apps → BrightMinds → Clear Storage

---

## PART 8: THIRD-PARTY SHARING

### Question: "Do you share data with third parties?"

**SELECT**: YES (for crash reporting only)

**Details**:
- **Firebase (Google)**: Crash reports, optional analytics
- **Others**: NONE

**Data NOT shared**:
- No ad networks
- No social platforms
- No data brokers
- No external analytics companies

---

## COMPLETE SUMMARY FOR PLAY CONSOLE

```
=== DATA SAFETY SUMMARY ===

App Name: BrightMinds
Target Age: Kids (5-10 years)
Data Collection: Minimal (crash reports + optional analytics)

DATA COLLECTED:
✅ App activity (crash reports, optional analytics)
✅ Device info (for crash diagnostics)
❌ Location
❌ Personal info
❌ Health data
❌ Financial data

DATA SECURITY:
✅ Encrypted at rest (AES-256-GCM)
✅ Encrypted in transit (HTTPS/TLS)
✅ Hardware-backed keystore

PARENTAL CONSENT:
✅ Required before data collection
✅ Implemented in-app
✅ COPPA compliant

DATA DELETION:
✅ User can delete via Settings → Clear Storage
✅ Contact: [YOUR EMAIL] for manual deletion

THIRD-PARTY SHARING:
✅ Firebase (Google) - crash reports + analytics only
❌ No other third parties
❌ No ad networks
❌ No social sharing

DATA RETENTION:
✅ Firebase: 30 days default
✅ Local: Until app uninstall
✅ User can delete anytime

CONTENT RATING:
✅ Kids (5-10 years)
✅ No ads, IAP, or external links
✅ Age-appropriate educational content
```

---

## LINKS FOR REFERENCE

### Firebase Privacy
- [Google Firebase Privacy & Security](https://firebase.google.com/support/privacy)
- Analytics: HIPAA compliant, GDPR compliant
- Crashlytics: Automatic opt-out for analytics, but crash reporting always enabled (safety)

### COPPA Compliance
- [FTC COPPA Rule](https://www.ftc.gov/business-guidance/privacy-security/coppa-rule)
- [Google Play Families Policy](https://support.google.com/googleplay/android-developer/answer/9285722)

### Screenshots to Prepare
1. **Parental Consent Screen** (required 2-3 screenshots showing)
   - Header: "Parent/Guardian Verification Required"
   - 2+ checkboxes (parental confirmation + privacy policy)
   - "I Agree" button
   
2. **Privacy Policy Access** (1 screenshot)
   - Settings/Profile → Privacy Policy link
   - Verify it opens external page with full policy

3. **Quiz Content** (1-2 screenshots)
   - Show educational content is age-appropriate
   - Math, science, language problems
   - Gamification (badges, XP, progress)

4. **Settings/Profile** (1 screenshot)
   - Shows where users can access privacy policy
   - Shows profile management options

---

## ADDITIONAL NOTES FOR REVIEWERS

When submitting to Play Store, add this to your "Store Listing Description":

```
🎓 PARENTAL CONSENT REQUIRED

BrightMinds requires parental verification before first use to ensure 
child safety and COPPA compliance.

🔒 PRIVACY FIRST
- No ads, in-app purchases, or external links
- All progress saved locally on device
- Optional analytics with parental consent
- AES-256-GCM encryption for all data
- No personal information collected

👨‍👩‍👧 SAFE FOR KIDS
- Designed for ages 5-10
- Educational content only
- Age-appropriate difficulty progression
- Monitored for safety and compliance

🚀 FEATURES
- 1000+ math problems across 8 subjects
- AI-powered hints and adaptive learning
- Daily challenges and achievements
- Gamification with badges and XP system
- Works 100% offline

Learn more: [PRIVACY POLICY LINK]
```

---

## FINAL CHECKLIST

Before submitting Data Safety declaration:

- [ ] All sections filled out
- [ ] Privacy policy URL verified and accessible
- [ ] Parental consent screenshots prepared
- [ ] Content rating set to "Kids (5-10 years)"
- [ ] Families category selected
- [ ] No ads/IAP/social features declared
- [ ] Encryption confirmed
- [ ] Data deletion method documented
- [ ] Third-party sharing limited to Firebase only
- [ ] Description includes parental consent notice

---

Generated: 2026-07-13
Play Store Data Safety Template v1.0
