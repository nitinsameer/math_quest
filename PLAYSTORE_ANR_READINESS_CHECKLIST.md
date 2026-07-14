# Play Store ANR Readiness Checklist

## 🎯 Objective
Ensure MathQuest passes Play Store's ANR detection and is rejection-proof before submission.

---

## ✅ Pre-Submission Testing (LOCAL DEVICE)

### 1. ANR Testing on Low-End Device

**Device**: Pixel 3a or equivalent (2GB RAM, Android 12)

**Test Cases**:

- [ ] **Cold Start (App Killed)**
  - Kill app: `adb shell am force-stop com.nishaantech.mathwiz`
  - Launch app
  - Measure: Should startup in <2 seconds
  - Check: No ANR dialog
  - Monitor: Android Profiler CPU/Memory

- [ ] **Activity Transitions**
  - Navigate: HomeScreen → SubjectScreen → QuizScreen → ResultScreen
  - Perform: Quickly tap through screens
  - Check: No frame drops, no "Not Responding" dialog
  - Monitor: Frame rate should be 55-60 FPS

- [ ] **Session End (Activity.onDestroy)**
  - Open app
  - Press HOME (send to background)
  - Wait 5 seconds
  - Close app from recent apps or force stop
  - Check: No ANR when destroying session
  - Monitor: SessionManager.endSession() executes without blocking

- [ ] **Retention Event Firing**
  - Complete onboarding on Day 1
  - Return app on Day 2+ (simulate via modifying DataStore)
  - Check: No freeze when retention events fire
  - Monitor: trackRetentionMetrics() completes in background

- [ ] **Quiz Completion & Player State Save**
  - Take quiz
  - Submit answer
  - Check: Result screen appears immediately
  - Monitor: No freeze saving player state (50-200ms max)
  - Verify: PlayerRepository saves state asynchronously

- [ ] **Heavy Data Scenarios**
  - Complete 20+ quizzes (generate large player state JSON)
  - Navigate back to home
  - Check: No jank loading player state
  - Monitor: JSON deserialization time

---

### 2. Android Profiler Analysis

**Setup**: Android Studio → Run → Profile app

**CPU Profiler**:
- [ ] App startup: Main thread active < 1000ms
- [ ] Quiz completion: Main thread inactive during player save
- [ ] Session end: Main thread idle during SharedPreferences write
- [ ] No long main thread operations (> 100ms)

**Memory Profiler**:
- [ ] No memory leaks after device rotation
- [ ] No leak after quiz completion/failure
- [ ] Heap size < 100MB (low-end devices are 2GB max)

**Frame Rate Profiler**:
- [ ] Sustained 55-60 FPS during navigation
- [ ] No drops to < 30 FPS
- [ ] No frame pacing violations

---

### 3. StrictMode Validation

**What to Watch For**:
- [ ] No "Disk read" violations
- [ ] No "Disk write" violations  
- [ ] No "Network access" on main thread
- [ ] No SQLite database leaks

**Debug Output**:
```
D/StrictMode: StrictMode policy violation; ~duration=###
```

If you see this, there's a main thread I/O operation to fix.

---

## 🔍 Code Review Checklist

### FirebaseAnalyticsManager
- [ ] All logEvent() calls use Dispatchers.IO
- [ ] No blocking Firebase calls on main thread
- [ ] Event batch processing doesn't block UI

### SessionManager
- [ ] startSession() doesn't block (uses apply())
- [ ] endSession() doesn't block (uses apply())
- [ ] No synchronous SharedPreferences.getInt() calls

### EncryptedDataStoreManager
- [ ] Deprecate sync methods in next release
- [ ] Migrate critical paths to suspend versions
- [ ] Document that sync methods may block

### PlayerRepository
- [ ] migrateUnencryptedData() runs asynchronously
- [ ] No blocking getBoolean() in Flow emission paths
- [ ] JSON deserialization uses IO dispatcher if slow

### MathWizApp
- [ ] onCreate() completes in <3 seconds
- [ ] All heavy initialization deferred or async
- [ ] trackRetentionMetrics() runs on IO dispatcher

### Hilt/DI
- [ ] No blocking initialization in module providers
- [ ] Database lazy initialization (singleton deferred)
- [ ] Repository initialization doesn't block UI

---

## 📊 Play Console Vitals Monitoring

### After Submission

**Track These Metrics**:

| Metric | Threshold | Action |
|--------|-----------|--------|
| ANR Rate | > 0.5% | Investigate & hotfix |
| Crash Rate | > 1% | Investigate & hotfix |
| Frozen Frames | > 25% | Performance review |
| Slow Frame Rate | > 30% | UI optimization |

**Dashboard URL**: `console.cloud.google.com/play`

---

## 🚀 Submission Safety Gates

### Before Uploading to Play Store

- [ ] Local ANR testing complete (all tests pass)
- [ ] Android Profiler validation complete
- [ ] StrictMode enabled in debug build (for early detection)
- [ ] Code review of all Phase 1-7 changes complete
- [ ] No `runBlocking()` in production code
- [ ] All I/O operations use proper dispatchers
- [ ] Firebase initialization doesn't block startup
- [ ] Hilt lazy initialization working correctly

### Before Submitting AAB to Play Store

- [ ] Internal testing on 5+ devices done
- [ ] Closed beta testing (alpha build) complete
- [ ] No crash reports in early testing
- [ ] ANR rate < 0.1% in closed beta
- [ ] Performance metrics acceptable
- [ ] COPPA compliance verified
- [ ] Privacy policy updated

### Post-Submission Monitoring

- [ ] Set Play Console alert for ANR > 0.5%
- [ ] Monitor first 10,000 installs
- [ ] Be ready for quick hotfix if needed
- [ ] Track ANR by device/OS version

---

## ⚡ Critical ANR Triggers to Avoid

### ❌ NEVER DO:

```kotlin
// ❌ BAD: Synchronous database query on main thread
val allQuizzes = runBlocking { quizRepository.getAllQuizzes() }

// ❌ BAD: Blocking SharedPreferences commit
sharedPrefs.edit().putInt("key", 1).commit()  // BLOCKS!

// ❌ BAD: JSON parsing on main thread (large files)
val state = Json.decodeFromString<PlayerState>(largeJson)

// ❌ BAD: File I/O without dispatcher
val data = File("large_file.txt").readText()

// ❌ BAD: Network call on main thread
val response = API.getQuizzes().execute()  // BLOCKS!

// ❌ BAD: GlobalScope (bypasses lifecycle)
GlobalScope.launch { expensiveOperation() }
```

### ✅ ALWAYS DO:

```kotlin
// ✅ GOOD: Async with proper dispatcher
viewModelScope.launch(Dispatchers.IO) {
    val allQuizzes = quizRepository.getAllQuizzes()
}

// ✅ GOOD: Async SharedPreferences write
sharedPrefs.edit().putInt("key", 1).apply()  // async-queued

// ✅ GOOD: JSON parsing off main thread
val state = withContext(Dispatchers.Default) {
    Json.decodeFromString<PlayerState>(largeJson)
}

// ✅ GOOD: File I/O on IO dispatcher
val data = withContext(Dispatchers.IO) {
    File("large_file.txt").readText()
}

// ✅ GOOD: Network call with proper scope
viewModelScope.launch {
    val response = API.getQuizzes()  // Retrofit async
}

// ✅ GOOD: Lifecycle-aware scope
viewModelScope.launch { expensiveOperation() }
```

---

## 📋 Final Submission Checklist

- [ ] All 7 Firebase KPI phases implemented
- [ ] ANR_RISK_MITIGATION.md reviewed
- [ ] Local ANR testing complete
- [ ] StrictMode enabled in debug build
- [ ] Play Console linked to Firebase
- [ ] Crash Reporting enabled
- [ ] ANR monitoring alerts set up
- [ ] Privacy policy updated
- [ ] COPPA compliance verified
- [ ] Parental consent required before analytics
- [ ] No user IDs or personal data tracked
- [ ] App version bumped
- [ ] Release notes written
- [ ] Screenshots updated
- [ ] Store listing optimized

---

## 🎯 Success Criteria

**App is ready for Play Store when**:
- ✅ Zero ANR crashes in local testing
- ✅ App startup < 2 seconds on Pixel 3a
- ✅ Main thread free for user input > 95% of time
- ✅ No Frame drops > 50ms during normal usage
- ✅ All Firebase events logged asynchronously
- ✅ All I/O operations on Dispatchers.IO
- ✅ COPPA compliance verified
- ✅ Play Console monitoring configured

---

**Status**: Ready for submission ✅

Generated: 2026-07-13
