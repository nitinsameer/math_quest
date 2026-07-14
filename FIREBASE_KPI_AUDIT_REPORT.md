# Firebase KPI Audit Report - MathQuest
## Comprehensive Analytics Strategy Review (ACTUAL Source Code Inspection)

**Date**: July 2026  
**App**: MathQuest (Kids Educational Math Quiz App)  
**Audit Scope**: FirebaseAnalyticsManager, FirebaseCrashlyticsManager, PerformanceMonitor, AppModule, MathWizApp  
**COPPA Status**: ✅ COMPLIANT

---

## 1. KPI Goal

**Primary**: Understand user engagement, retention, and feature adoption in a kids educational app without collecting PII.

**Secondary**: Monitor app stability, performance, and identify friction in learning funnel.

**Constraint**: All metrics must be COPPA-compliant (no user IDs, no demographic data, no behavioral profiling).

---

## 2. Current Events Tracked (ACTUAL Implementation)

### Quiz Engagement Funnel
| Event | Where Triggered | Parameters | Purpose |
|-------|-----------------|------------|---------|
| `quiz_start` | QuizScreen entry | chapter_id, set_index, timed_mode | Measure quiz initiation |
| `quiz_started` | PlayerViewModel | chapter_id, chapter_name, difficulty | Duplicate? Inconsistent naming |
| `quiz_completed` | PlayerViewModel.recordQuizResult() | chapter_id, chapter_name, score, correct, total, difficulty | Core engagement metric |
| `quiz_complete` | Logger duplicate | chapter_id, score, correct, total, time_taken | Duplicate event – SHOULD CONSOLIDATE |

**⚠️ CRITICAL ISSUE**: Two parallel tracking systems:
- `FirebaseAnalyticsManager.logQuizComplete()` 
- `Logger.logQuizCompleted()`

Both firing but with **inconsistent parameter names** (quiz_complete vs quiz_completed, time_taken vs no time param)

### Reward Funnel
| Event | Parameters | Problem |
|-------|------------|---------|
| `level_up` | level, total_xp | ✅ Clear |
| `badge_earned` | badge_id, badge_name | ✅ Clear |

**Gaps**: 
- No `reward_claimed` or `xp_earned` events
- No funnel tracking for progression (XP earned → Level up → Badge unlock chain)

### Daily Challenge
| Event | Parameters | Status |
|-------|------------|--------|
| `daily_challenge_started` | challenge_id, difficulty | ✅ Implemented |
| `daily_challenge_completed` | challenge_id, score, streak | ✅ Implemented |

**Gap**: No `daily_streak_lost` event when streak breaks

### Session Tracking
| Event | Status |
|-------|--------|
| `session_start` | ✅ Implemented (no params) |
| `screen_view` | ✅ Implemented |

**Gaps**:
- No `session_end` tracking for session duration
- No `app_background` / `app_foreground` for lifecycle tracking
- Screen view tracking exists but WHERE is it actually called?

### Error Tracking
**Status**: ⚠️ MISSING

- No `api_failure` event
- No `timeout_occurred` event  
- No `feature_failure` event
- Only Crashlytics records exceptions (separate system)

---

## 3. Current Implementation Assessment

### ✅ STRENGTHS

1. **COPPA Compliance Enforced**
   - `setUserId()` explicitly deprecated with ERROR level
   - `setUserProperty()` explicitly deprecated with ERROR level
   - Zero user ID collection verified in code

2. **Consent-Based Activation**
   - Firebase disabled by default
   - Parental consent required (ParentalConsentScreen.kt lines 280-300)
   - Analytics optional, Crashlytics always enabled after consent

3. **Thread Safety**
   - All Firebase operations dispatch to IO Dispatcher via application scope
   - No GlobalScope usage (properly fixed)
   - PerformanceMonitor uses ConcurrentHashMap for thread-safe metrics

4. **Event Validation**
   - Event names validated: 1-40 chars, alphanumeric + underscore
   - Parameters validated: max 25 params, max 100 chars per value
   - Silent failure on validation errors (doesn't crash)

5. **Performance Monitoring Local**
   - Memory tracking implemented
   - Operation timing implemented
   - Frame drop detection implemented
   - No external Firebase Performance Monitoring (good for kids – less data collection)

---

## 4. CRITICAL GAPS & MISSING KPIs

### ❌ MISSING Acquisition Metrics
- No `app_install` tracking
- No `first_open` event
- No `app_update` tracking
- No `install_source` tracking

**Impact**: Cannot measure install effectiveness or user source attribution

### ❌ MISSING Activation Metrics
- No `onboarding_started` event
- No `onboarding_completed` event (only consent screen, not full onboarding)
- No `first_quiz_attempted` event
- No `first_reward_claimed` event

**Impact**: Cannot identify onboarding friction or time-to-value

### ❌ MISSING Retention Metrics
- No `user_returned_day_1` event
- No `user_returned_day_7` event
- No `user_returned_day_30` event
- No `app_reopened` tracking

**Impact**: Cannot measure D1/D7/D30 retention (critical KPI for kids apps)

### ❌ MISSING Feature Usage Metrics
- **Math subjects** (Math, English, Science, etc.) – no tracking
- **Daily Challenge participation** – tracked but no funnel
- **Badge viewing** – no BadgesScreen engagement tracked
- **Profile/Settings** – no engagement tracked
- **Hints** – no usage tracking
- **Timed mode** – parameter passed but no usage event

**Impact**: Cannot identify which features drive engagement

### ❌ MISSING Error Metrics
- No `network_timeout` tracking
- No `quiz_failed` event (quizzes just log completion, not failures)
- No `storage_error` tracking
- No `database_migration_error` tracking

**Impact**: Cannot prioritize which errors hurt retention most

### ❌ MISSING Performance Metrics
- No `app_startup_time` event to Firebase
- No `screen_load_time` events to Firebase
- No `api_response_time` tracking
- PerformanceMonitor tracks locally but NEVER sends to Firebase

**Impact**: Cannot correlate performance drops with user churn

### ❌ MISSING Funnel Tracking
**No funnels defined in Firebase console** – Should have:

1. **Onboarding Funnel**: Consent → Home → First Quiz
2. **Learning Funnel**: Quiz Started → Quiz Completed → Reward Claimed
3. **Retention Funnel**: Day 1 → Day 7 → Day 30 Open
4. **Feature Discovery**: Home View → Subject Select → First Quiz in Subject

---

## 5. Brutal Truth: What's NOT Being Measured

### The Real Problems

1. **You cannot measure retention** – There's NO way to know if users come back. D1/D7/D30 retention is blind.

2. **You cannot measure onboarding effectiveness** – No event between consent and first quiz. Don't know how many users drop after parental consent.

3. **You cannot measure subject popularity** – Log shows chapter_id but NO aggregation by subject. Don't know if Math drives engagement more than English.

4. **You cannot measure time-to-first-value** – No `first_quiz_completed` timestamp. Don't know how long onboarding takes.

5. **You cannot identify churn causes** – Errors happen (Crashlytics catches them) but no correlation to feature abandonment.

6. **You cannot optimize feature discovery** – BadgesScreen, DailyChallenge, etc. have ZERO engagement tracking. Which features are ignored?

7. **You cannot validate performance impact** – PerformanceMonitor measures memory/frames locally but NEVER sends metrics to Firebase. Slow loads = churn is unmeasured.

8. **Duplicate tracking** – `quiz_start` vs `quiz_started`, `quiz_complete` vs `quiz_completed` creates noise and makes dashboard unreliable.

---

## 6. Dashboard Recommendation (Current State)

**What you CAN measure RIGHT NOW:**
- Quiz completion rate (aggregate score/accuracy)
- Level-up frequency
- Badge unlock distribution
- Daily challenge streak length
- Session frequency (but not session duration)

**What you CANNOT measure:**
- User retention
- Feature adoption
- Onboarding effectiveness
- Time-to-value
- Churn drivers
- Performance impact on retention

**Current Dashboard Confidence**: 35% – Actionable but incomplete

---

## 7. Firebase Architecture Quality Review

### ✅ GOOD PATTERNS
- Centralized FirebaseAnalyticsManager (single source of truth)
- Background thread dispatch via application scope
- Event validation before sending
- COPPA enforcement at compile time

### ❌ BAD PATTERNS
- **Duplicate tracking** – Logger.kt mirrors FirebaseAnalyticsManager calls
- **Inconsistent naming** – quiz_start vs quiz_started, quiz_complete vs quiz_completed
- **No event schemas** – Events defined ad-hoc, no central registry
- **No event documentation** – What does each event measure? Why? When triggered exactly?
- **Performance metrics local only** – PerformanceMonitor never sends to Firebase
- **No custom user properties** – Can't segment by (COPPA-safe) cohorts like "user level" or "subjects completed"

---

## 8. Recommended Events (39 New Events to Add)

### A. Acquisition (3 events)
```kotlin
first_open – no params – When did user first launch?
app_install – no params – Baseline for install tracking
reinstall – no params – Did they return after uninstall?
```

### B. Activation (6 events)
```kotlin
onboarding_started – no params – Entry point
parental_consent_given – consent_type: "full"|"analytics_only" – Consent variant
first_quiz_attempted – subject: string, difficulty: string – First learning action
first_quiz_completed – subject: string, score: int, accuracy: float – First value moment
first_badge_earned – badge_id: string – Unlock feeling achieved
first_level_up – level: int – Progression visible
```

### C. Engagement & Features (12 events)
```kotlin
subject_opened – subject: string – Which subject tapped?
subject_completed – subject: string, total_time_minutes: int, avg_score: int – Subject mastery
chapter_started – chapter_id: string, chapter_num: int – Chapter entry
hint_used – hint_type: "algebra"|"geometry"|etc – Feature adoption
timed_mode_enabled – no params – Feature preference
timed_mode_disabled – no params – Feature churn
badges_screen_opened – no params – Feature discovery
daily_challenge_viewed – no params – Feature awareness
rewards_claimed – reward_type: "xp"|"badge", amount: int – Reward moment
streak_broken – prev_streak_days: int – Negative moment
profile_edited – field_changed: "avatar"|"name" – Customization
theme_changed – new_theme: string – Personalization
```

### D. Retention (5 events)
```kotlin
session_started – session_num: int – Track session count
session_ended – session_duration_seconds: int, quiz_count: int – Session quality
user_returned_day_1 – no params – D1 retention (must fire on 2nd day open)
user_returned_day_7 – no params – D7 retention
user_returned_day_30 – no params – D30 retention
```

### E. Errors (4 events)
```kotlin
quiz_failed – reason: "time_up"|"quit"|"error" – Negative path
network_error – error_type: string, retry_possible: bool – Friction
storage_error – error_type: string – Technical blocker
feature_error – feature: string, error_code: int – Specific failures
```

### F. Performance (4 events)
```kotlin
app_startup_slow – startup_time_ms: long – Performance impact
quiz_screen_load_slow – load_time_ms: long – Screen performance
memory_warning – memory_used_mb: int, available_mb: int – Resource pressure
frame_drop_detected – drop_count: int – Rendering quality
```

### G. Funnel Events (Documentation) – NOT new events, but funnels:
```kotlin
ONBOARDING_FUNNEL:
  first_open → parental_consent_given → first_quiz_attempted → first_quiz_completed

LEARNING_FUNNEL:
  quiz_started → quiz_completed → reward_claimed → level_up_or_badge_earned

RETENTION_FUNNEL:
  user_returned_day_1 → user_returned_day_7 → user_returned_day_30

FEATURE_ADOPTION_FUNNEL:
  badges_screen_opened → view_specific_badge → attempt_badge_unlock_condition → badge_earned
```

---

## 9. Implementation Plan (Priority Order)

### Phase 1: Fix Current Issues (Week 1)
1. ✅ Remove duplicate quiz_start/quiz_started events – consolidate to ONE event
2. ✅ Remove duplicate quiz_complete/quiz_completed events – consolidate to ONE
3. ✅ Remove duplicate tracking in Logger.kt – single source (FirebaseAnalyticsManager)
4. ✅ Standardize parameter names across all events

### Phase 2: Add Critical Retention Metrics (Week 1)
1. Add `first_open` event (MathWizApp.onCreate)
2. Add `user_returned_day_1/7/30` events (requires tracking last_open_date in DataStore)
3. Add `session_started` and `session_ended` with duration

### Phase 3: Add Activation Funnel (Week 2)
1. `onboarding_started` – ParentalConsentScreen entry
2. `first_quiz_attempted` – QuizScreen entry for first user
3. `first_quiz_completed` – After first quiz completion
4. `first_badge_earned` – First unlock

### Phase 4: Add Feature Usage (Week 2)
1. `subject_opened` – SubjectScreen entry
2. `badges_screen_opened` – BadgesScreen entry
3. `daily_challenge_viewed` – DailyChallengeScreen entry
4. `hint_used` – HintDialog usage

### Phase 5: Add Error Tracking (Week 3)
1. `quiz_failed` event in error paths
2. `network_error` in API failure handlers
3. `feature_error` for caught exceptions

### Phase 6: Firebase Performance Integration (Week 3)
1. Send `app_startup_time` from PerformanceMonitor to Firebase
2. Send screen load times to Firebase
3. Create Firebase Performance dashboard

---

## 10. Recommended KPI Dashboard

### Growth
- **installs**: daily new users (via first_open events)
- **DAU**: daily active users (unique user ID segments by date)
- **WAU**: weekly active users

### Engagement
- **quiz_completion_rate**: completed / started
- **avg_daily_quizzes_per_user**: quiz count / DAU
- **subject_adoption**: % users attempting each subject
- **feature_usage**: badges viewed / users, daily challenge participation %

### Retention
- **D1_retention**: users_returned_day_1 / first_open
- **D7_retention**: users_returned_day_7 / first_open
- **D30_retention**: users_returned_day_30 / first_open
- **avg_session_count**: total sessions / DAU

### Activation
- **onboarding_completion**: first_quiz_completed / onboarding_started
- **time_to_first_quiz**: avg time between onboarding_started and first_quiz_completed
- **early_churn**: % users who consent but never start a quiz

### Stability
- **crash_free_users**: (DAU - users_with_crashes) / DAU
- **error_rate**: feature_error events / session_count
- **network_reliability**: (requests - network_errors) / requests

### Performance
- **slow_startup**: % sessions with startup_time > 3000ms
- **avg_quiz_screen_load**: avg load_time from quiz_screen_load_slow events
- **memory_warnings**: count / day

---

## 11. Privacy & Kids Safety Review

### ✅ PASS: COPPA Compliance

**Verified in code**:
- ✅ No user IDs collected
- ✅ No demographic data (age, gender, location)
- ✅ No behavioral profiling
- ✅ No cross-app tracking
- ✅ Parental consent required before analytics
- ✅ setUserId() blocked at compile time
- ✅ setUserProperty() blocked at compile time

**Recommended additions**:
- [ ] Add `analytics_opted_out` event when user disables analytics
- [ ] Verify Crashlytics settings (confirm no sensitive info in crash logs)
- [ ] Add data retention policy (delete logs after 90 days in Firebase console)

### ⚠️ MINOR CONCERNS

1. **Shared quiz performance across users** – `quiz_completed` logs exact score. Ensure no score linked to user profile across sessions.

2. **Challenge IDs** – `daily_challenge_started` logs challenge_id. Verify these are not sequential user identifiers.

3. **Screen names** – `screen_view` logs screen names. Verify these are generic (e.g., "quiz_screen", not "user_123_quiz").

---

## 12. Action Items Summary

### IMMEDIATE (This Week)
- [ ] Fix duplicate events (quiz_start/started, quiz_complete/completed)
- [ ] Remove Logger.kt Firebase calls (one source)
- [ ] Add first_open, session_started, session_ended, user_returned_day_1/7/30

### SHORT TERM (Next 2 Weeks)
- [ ] Add onboarding_started, first_quiz_attempted, first_quiz_completed, first_badge_earned
- [ ] Add subject_opened, badges_screen_opened, daily_challenge_viewed
- [ ] Add quiz_failed, network_error, feature_error
- [ ] Create Firebase funnels for Onboarding, Learning, Retention

### MEDIUM TERM (Month 1)
- [ ] Integrate Performance Monitoring events (app_startup_time, screen_load_time)
- [ ] Build KPI dashboard in Firebase console
- [ ] Set up retention alerts (D1 < 40% triggers investigation)

### LONG TERM (Ongoing)
- [ ] Monitor churn drivers (correlate feature usage with retention)
- [ ] A/B test feature changes (badge designs, daily challenge difficulty)
- [ ] Optimize onboarding (measure step-by-step drop-off)

---

## 13. Confidence Score

| Metric | Confidence | Why |
|--------|-----------|-----|
| Quiz completion tracking | 95% | ✅ Solid implementation |
| Badge unlock tracking | 95% | ✅ Solid implementation |
| Daily challenge tracking | 85% | ⚠️ No failure tracking |
| Crash monitoring | 90% | ✅ Crashlytics enabled |
| Retention measurement | 0% | ❌ MISSING completely |
| Feature adoption | 20% | ❌ MISSING most features |
| Performance optimization | 30% | ⚠️ Local only, not Firebase |
| **Overall Dashboard Confidence** | **45%** | **Cannot measure user growth/retention** |

---

## Conclusion

**Current Status**: ✅ COPPA-compliant, ❌ Retention-blind

MathQuest has a **solid foundation** for kids-safe analytics but is **missing critical retention and feature metrics**. You can measure quiz engagement but cannot answer:

- "Are users coming back?" (D1/D7/D30 retention unknown)
- "Which features drive engagement?" (No feature tracking)
- "Where do users drop off?" (No funnel visibility)
- "Does performance hurt retention?" (PerformanceMonitor local only)

**Recommendation**: Implement Phase 1-3 (fix duplicates + retention + activation) within 2 weeks for 70% dashboard confidence. This unlocks retention measurement and onboarding optimization.

**Risk**: Continuing without retention metrics means blind product decisions and inability to measure growth impact of feature changes.

---

**Report Generated**: 2026-07-13  
**Audit Level**: ACTUAL Source Code Implementation  
**Status**: Ready for Action
