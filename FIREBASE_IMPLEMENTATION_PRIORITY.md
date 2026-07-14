# Firebase KPI Implementation Priority Guide

## Quick Reference: What to Fix First

### 🔴 CRITICAL (This Week)

#### 1. Remove Duplicate Events
**Files**: 
- `FirebaseAnalyticsManager.kt`
- `Logger.kt`

**Problem**: Two systems tracking same events with different names
- `quiz_start` vs `quiz_started`  
- `quiz_complete` vs `quiz_completed`
- Both fire from PlayerViewModel but with inconsistent parameters

**Fix**:
```kotlin
// DELETE from Logger.kt:
- FirebaseAnalyticsManager.logQuizStart()
- FirebaseAnalyticsManager.logQuizCompleted()
- FirebaseAnalyticsManager.logDailyChallengeStarted()
- FirebaseAnalyticsManager.logDailyChallengeCompleted()

// KEEP in FirebaseAnalyticsManager.kt (source of truth)
- logQuizStart(chapterId, setIndex, timedMode)
- logQuizComplete(chapterId, score, correct, total, timeTaken)
- logDailyChallengeStarted(challengeId, difficulty)
- logDailyChallengeCompleted(challengeId, score, streak)
```

**Impact**: Single event stream, cleaner dashboards, 2 hours work

---

#### 2. Add Retention Foundation Events
**File**: `PlayerRepository.kt` or `MathWizApp.kt`

**Events to add**:
```kotlin
// In MathWizApp.onCreate() - when app launches
FirebaseAnalyticsManager.logEvent("first_open", mapOf(
    "app_version" to BuildConfig.VERSION_NAME
))

// Track last_open_date to DataStore
playerRepo.saveLastOpenDate(System.currentTimeMillis())

// Check if > 1 day since last open
if (daysSinceLastOpen == 1) FirebaseAnalyticsManager.logEvent("user_returned_day_1")
if (daysSinceLastOpen == 7) FirebaseAnalyticsManager.logEvent("user_returned_day_7")
if (daysSinceLastOpen == 30) FirebaseAnalyticsManager.logEvent("user_returned_day_30")
```

**Impact**: Enables D1/D7/D30 retention tracking (critical metric), 3 hours work

---

#### 3. Session Tracking
**File**: `MathWizApp.kt`

**Current**: Only `logSessionStart()` exists

**Add**:
```kotlin
// app/src/main/java/com/nishaantech/mathwiz/util/SessionManager.kt (NEW)
object SessionManager {
    private var sessionStartTime: Long = 0
    private var sessionQuizCount: Int = 0
    
    fun startSession() {
        sessionStartTime = System.currentTimeMillis()
        sessionQuizCount = 0
        FirebaseAnalyticsManager.logEvent("session_started", mapOf(
            "session_num" to (SharedPrefs.getSessionCount() + 1)
        ))
    }
    
    fun endSession() {
        val duration = (System.currentTimeMillis() - sessionStartTime) / 1000
        FirebaseAnalyticsManager.logEvent("session_ended", mapOf(
            "session_duration_seconds" to duration,
            "quiz_count" to sessionQuizCount
        ))
        SharedPrefs.incrementSessionCount()
    }
    
    fun incrementQuizCount() {
        sessionQuizCount++
    }
}
```

**Hook in**:
- `MathWizApp.onCreate()` → `SessionManager.startSession()`
- `MathWizApp.onTerminate()` → `SessionManager.endSession()`
- `PlayerViewModel.recordQuizResult()` → `SessionManager.incrementQuizCount()`

**Impact**: Measures session quality, identifies power users, 4 hours work

---

### 🟠 HIGH PRIORITY (Week 1-2)

#### 4. Onboarding Funnel Events
**File**: `ParentalConsentScreen.kt`

**Add**:
```kotlin
// At screen entry
FirebaseAnalyticsManager.logEvent("onboarding_started", mapOf(
    "source" to "parental_consent_screen"
))

// After consent
FirebaseAnalyticsManager.logEvent("parental_consent_given", mapOf(
    "consent_type" to if (analyticsChecked) "full" else "crashlytics_only"
))

// AFTER user reaches home screen (new event)
FirebaseAnalyticsManager.logEvent("onboarding_completed", mapOf(
    "time_to_completion_minutes" to timeFromStart
))
```

**Track in HomeScreen**:
```kotlin
// First time user arrives at home
if (!SharedPrefs.getHasCompletedOnboarding()) {
    val timeFromAppStart = (System.currentTimeMillis() - appStartTime) / 1000 / 60
    FirebaseAnalyticsManager.logEvent("onboarding_completed", mapOf(
        "time_to_completion_minutes" to timeFromAppStart
    ))
    SharedPrefs.setHasCompletedOnboarding(true)
}
```

**Impact**: Measures onboarding friction, identifies drop-off step, 3 hours work

---

#### 5. Feature Engagement Tracking
**Files**: Multiple screen files

**Subject Selection** – `SubjectScreen.kt`:
```kotlin
fun onSubjectClicked(subject: Subject) {
    FirebaseAnalyticsManager.logEvent("subject_opened", mapOf(
        "subject" to subject.name,
        "subject_id" to subject.id
    ))
    // ... navigate to chapters
}
```

**Badges Screen** – `BadgesScreen.kt`:
```kotlin
@Composable
fun BadgesScreen(...) {
    LaunchedEffect(Unit) {
        FirebaseAnalyticsManager.logEvent("badges_screen_opened")
    }
    // ...
}
```

**Daily Challenge** – `DailyChallengeScreen.kt`:
```kotlin
@Composable
fun DailyChallengeScreen(...) {
    LaunchedEffect(Unit) {
        FirebaseAnalyticsManager.logEvent("daily_challenge_viewed")
    }
    // ...
}
```

**Hint Usage** – `HintDialog.kt`:
```kotlin
fun onHintRequested(hintType: String) {
    FirebaseAnalyticsManager.logEvent("hint_used", mapOf(
        "hint_type" to hintType
    ))
    // ... show hint
}
```

**Impact**: Measures feature adoption, identifies which features drive engagement, 5 hours work

---

#### 6. Error Tracking
**File**: `PlayerViewModel.kt` + Error handlers

**Add**:
```kotlin
// Quiz failure paths
try {
    recordQuizResult(...)
} catch (e: TimeoutException) {
    FirebaseAnalyticsManager.logEvent("quiz_failed", mapOf(
        "reason" to "timeout",
        "error_code" to "TIMEOUT_001"
    ))
} catch (e: NetworkException) {
    FirebaseAnalyticsManager.logEvent("network_error", mapOf(
        "error_type" to "quiz_sync",
        "retry_possible" to true
    ))
}
```

**Impact**: Correlates errors with churn, identifies top crashes, 3 hours work

---

### 🟡 MEDIUM PRIORITY (Week 3+)

#### 7. Performance Event Integration
**File**: `PerformanceMonitor.kt`

**Current**: Tracks locally only

**Change**:
```kotlin
// Send startup time to Firebase
fun onAppStartupComplete(startupTimeMs: Long) {
    if (startupTimeMs > 3000) {
        FirebaseAnalyticsManager.logEvent("app_startup_slow", mapOf(
            "startup_time_ms" to startupTimeMs
        ))
    }
}

// Send screen load times
fun onScreenLoadComplete(screenName: String, loadTimeMs: Long) {
    if (loadTimeMs > 1000) {
        FirebaseAnalyticsManager.logEvent("screen_load_slow", mapOf(
            "screen_name" to screenName,
            "load_time_ms" to loadTimeMs
        ))
    }
}
```

**Impact**: Correlates performance with retention, optimizes critical paths, 4 hours work

---

## Implementation Roadmap

```
Week 1:
├─ Day 1-2: Fix duplicate events (quiz_start/start, quiz_complete/completed)
├─ Day 2-3: Add retention events (first_open, returned_day_1/7/30, session tracking)
└─ Day 4-5: Add onboarding funnel tracking

Week 2:
├─ Day 1-2: Add feature engagement (subject_opened, badges_screen_opened, etc.)
├─ Day 2-3: Add error tracking
└─ Day 4-5: Test all events, verify Firebase dashboard

Week 3+:
├─ Day 1-2: Performance event integration
├─ Day 2-3: Build dashboards and funnels
└─ Day 4-5: Set up alerts and monitoring
```

---

## Testing Checklist

### Phase 1: Events Fire Correctly
- [ ] Quiz event fires when quiz completed
- [ ] Badge event fires when badge earned
- [ ] Daily challenge event fires when completed
- [ ] first_open fires on app launch
- [ ] session_started fires on app resume
- [ ] session_ended fires on app pause

### Phase 2: Dashboard Validation
- [ ] Quiz completion appears in Firebase console
- [ ] Badge unlocks aggregated correctly
- [ ] Session duration calculates correctly
- [ ] Retention events fire on day 1/7/30

### Phase 3: COPPA Compliance
- [ ] No user_id in any event
- [ ] No personal data in parameters
- [ ] Analytics respects consent toggle
- [ ] Crashlytics still enabled after consent

---

## Estimated Timeline & ROI

| Phase | Hours | Benefit | ROI |
|-------|-------|---------|-----|
| Phase 1 (Fix duplicates) | 2 | Cleaner data | 10x |
| Phase 2 (Retention) | 3 | D1/D7/D30 tracking | Critical |
| Phase 3 (Onboarding) | 3 | Churn identification | High |
| Phase 4 (Features) | 5 | Feature optimization | High |
| Phase 5 (Errors) | 3 | Root cause analysis | Medium |
| Phase 6 (Performance) | 4 | Performance optimization | Medium |
| **TOTAL** | **20** | **Full KPI System** | **Transformative** |

---

## Success Criteria

**After Implementation**:
- ✅ D1/D7/D30 retention measurable
- ✅ Onboarding completion rate < 3 minutes visible
- ✅ Top 3 features by engagement identified
- ✅ Error-to-churn correlation detected
- ✅ Performance impact on retention shown
- ✅ Dashboard confidence: 85% (up from 45%)

---

**Next Steps**: Start with Phase 1 (fix duplicates) this week.
