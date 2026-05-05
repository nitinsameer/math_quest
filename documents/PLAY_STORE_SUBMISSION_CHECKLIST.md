# Google Play Store Submission Checklist - Kids App

## 🚨 CRITICAL - Must Complete Before Submission

### ✅ Privacy & Compliance (COMPLETED)
- [x] Analytics/Crashlytics NOT initialized before consent
- [x] ENABLE_ANALYTICS = false by default in release builds
- [x] Consent is persisted and enforced
- [x] setUserId() methods deprecated/disabled
- [x] INTERNET permission removed (app is fully offline)
- [x] Touch targets >= 48dp for interactive elements
- [x] Database seeding on background thread

### ⚠️ Privacy & Compliance (IN PROGRESS)
- [ ] Privacy Policy URL accessible: https://nitinsameer.github.io/math-wizard/
  - [ ] Verify URL is live and loads correctly
  - [ ] Ensure privacy policy covers all data practices
  - [ ] Include contact information
  - [ ] Specify data retention policies
  - [ ] Explain parental rights

### 📋 Data Safety Form (REQUIRED)
Complete in Play Console before submission:

#### Data Collection
- [ ] **Does your app collect or share user data?**
  - Answer: NO (if truly offline with no analytics)
  - OR: YES (if analytics enabled with consent)

#### If YES to data collection:
- [ ] **Data types collected:**
  - [ ] App activity (quiz scores, progress) - stored locally only
  - [ ] Device identifiers - NONE
  - [ ] Personal info - NONE (only first name, stored locally)
  
- [ ] **Data usage:**
  - [ ] App functionality only
  - [ ] NOT shared with third parties
  - [ ] NOT used for advertising
  
- [ ] **Data security:**
  - [ ] Data encrypted in transit - N/A (offline)
  - [ ] Data encrypted at rest - YES (AES-256-GCM)
  - [ ] Users can request deletion - YES (reset button)

#### Families Policy Requirements
- [ ] **Target age group:** 5-12 years
- [ ] **COPPA compliance:** YES
- [ ] **Ads:** NONE
- [ ] **In-app purchases:** NONE
- [ ] **External links:** Privacy policy only (with parental gate)
- [ ] **User-generated content:** NONE
- [ ] **Social features:** NONE

### 🧪 Testing (IN PROGRESS)
- [x] Unit tests for repositories (PlayerRepository, QuizRepository)
- [x] UI tests created for:
  - [x] Onboarding flow (basic)
  - [x] Consent flow (critical)
  - [x] Accessibility (basic)
  - [x] Quiz flow (skeleton)
- [ ] Run all tests and verify they pass
- [ ] Manual testing on multiple devices
- [ ] Test on Android 8.0 (minSdk 26) and Android 14 (targetSdk 35)

### 🎨 Store Listing
- [ ] **App name:** BrightMinds (or MathWiz)
- [ ] **Short description:** (50 chars)
- [ ] **Full description:** (4000 chars)
  - [ ] Mention age appropriateness
  - [ ] Highlight offline functionality
  - [ ] Emphasize no ads, no in-app purchases
  - [ ] Mention parental controls
- [ ] **Screenshots:** (minimum 2, recommended 8)
  - [ ] Phone screenshots (1080x1920 or higher)
  - [ ] Tablet screenshots (optional but recommended)
  - [ ] Feature graphic (1024x500)
- [ ] **App icon:** 512x512 PNG
- [ ] **Category:** Education
- [ ] **Content rating:** Apply for rating (ESRB, PEGI, etc.)

### 📱 App Content
- [ ] **Content rating questionnaire:**
  - Complete in Play Console
  - Answer all questions honestly
  - Should receive "Everyone" or "3+" rating
  
- [ ] **Target audience:**
  - [ ] Select "Children" as target audience
  - [ ] Specify age range: 5-12
  - [ ] Confirm app meets Families Policy

### 🔒 Security & Quality
- [ ] **App signing:**
  - [ ] Release keystore configured
  - [ ] Keystore backed up securely
  - [ ] Play App Signing enabled
  
- [ ] **ProGuard/R8:**
  - [x] Enabled in release build
  - [ ] Test release build thoroughly
  - [ ] Verify no crashes from obfuscation
  
- [ ] **Permissions:**
  - [x] VIBRATE only (for haptic feedback)
  - [x] INTERNET removed
  - [ ] Justify all permissions in store listing

### 📊 Analytics & Monitoring (OPTIONAL)
- [ ] If enabling analytics:
  - [ ] Only after explicit parental consent
  - [ ] No personal data collected
  - [ ] No device identifiers
  - [ ] Anonymous usage data only
  - [ ] Clearly explained in privacy policy

### 🚀 Pre-Launch
- [ ] **Internal testing:**
  - [ ] Upload to internal testing track
  - [ ] Test with 5+ testers
  - [ ] Collect feedback
  - [ ] Fix critical issues
  
- [ ] **Closed testing (optional):**
  - [ ] Invite parents and teachers
  - [ ] Test with target age group
  - [ ] Verify educational value
  
- [ ] **Pre-launch report:**
  - [ ] Review automated test results
  - [ ] Fix any crashes or ANRs
  - [ ] Verify on all supported devices

### 📝 Legal & Compliance
- [ ] **Privacy policy:**
  - [x] URL: https://nitinsameer.github.io/math-wizard/
  - [ ] Verify it's accessible
  - [ ] Covers all data practices
  - [ ] Includes contact information
  - [ ] Explains parental rights
  
- [ ] **Terms of service:** (optional but recommended)
  
- [ ] **Contact information:**
  - [ ] Email address for support
  - [ ] Email address for privacy inquiries
  - [ ] Response time commitment

### 🎯 Families Policy Compliance
- [ ] **No inappropriate content:**
  - [x] No violence
  - [x] No sexual content
  - [x] No profanity
  - [x] No scary content
  - [x] No gambling
  
- [ ] **No misleading content:**
  - [x] Accurate app description
  - [x] Accurate screenshots
  - [x] No false claims
  
- [ ] **No unauthorized data collection:**
  - [x] No personal data without consent
  - [x] No location tracking
  - [x] No camera/microphone access
  - [x] No contacts access

### 🔍 Final Checks
- [ ] Test on fresh install (clear app data)
- [ ] Verify consent flow works correctly
- [ ] Verify analytics NOT initialized without consent
- [ ] Test offline functionality (airplane mode)
- [ ] Verify all UI text is appropriate for kids
- [ ] Check for any external links (should have parental gate)
- [ ] Verify no crashes on startup
- [ ] Test on low-end devices
- [ ] Test on tablets
- [ ] Verify accessibility features work

## 📞 Support & Contact
- **Developer Email:** [Your email]
- **Privacy Email:** [Your email]
- **Support Website:** [Your website]

## 🎉 Ready for Submission?
Once all items are checked:
1. Build release APK/AAB
2. Upload to Play Console
3. Complete all forms
4. Submit for review
5. Monitor for policy violations
6. Respond to review feedback within 7 days

## ⚠️ Common Rejection Reasons
- Missing or inadequate privacy policy
- Data collection without proper disclosure
- Inappropriate content for kids
- Misleading app description or screenshots
- Missing content rating
- Incomplete Data Safety form
- Analytics initialized before consent
- Personal data collection without parental consent

## 📚 Resources
- [Google Play Families Policy](https://support.google.com/googleplay/android-developer/answer/9893335)
- [COPPA Compliance](https://www.ftc.gov/business-guidance/resources/complying-coppa-frequently-asked-questions)
- [Data Safety Form Guide](https://support.google.com/googleplay/android-developer/answer/10787469)
- [Kids Apps Best Practices](https://developer.android.com/distribute/best-practices/develop/kids-apps)
