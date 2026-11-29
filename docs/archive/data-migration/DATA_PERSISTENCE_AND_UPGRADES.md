# Data Persistence & App Upgrades Strategy

## Current Architecture Analysis

### Storage Systems Overview

Your app currently uses **THREE** separate storage systems:

#### 1. **Room Database** (SQLite)
- **Purpose**: Quiz content (chapters, sets, questions)
- **Location**: `quiz.db` file
- **Technology**: Room ORM with SQLite
- **Persistence**: ✅ **Survives app updates**
- **Migration**: ✅ **Handled via Room migrations**
- **Current Version**: 5

**What's Stored:**
- Chapters (subjects)
- Quiz sets
- Questions with options and answers
- Hints
- Difficulty levels

**Migration Example:**
```kotlin
val MIGRATION_1_2 = object : Migration(1, 2) {
    override fun migrate(database: SupportSQLiteDatabase) {
        database.execSQL("ALTER TABLE quiz_questions ADD COLUMN hints TEXT NOT NULL DEFAULT '[]'")
    }
}
```

#### 2. **EncryptedSharedPreferences** (via EncryptedDataStoreManager)
- **Purpose**: Player progress and sensitive data
- **Location**: `encrypted_player_prefs` file
- **Technology**: Android Security library (AES-256-GCM)
- **Persistence**: ✅ **Survives app updates**
- **Migration**: ❌ **No built-in migration system**

**What's Stored:**
- Player name
- Player emoji
- Total XP
- Total sets completed
- Chapter progress (per chapter, per set)
- Unlocked badges
- Streak data
- Chapter accuracy
- Timed mode preference

**Storage Format:**
```json
{
  "encrypted_player_state": "{\"playerName\":\"John\",\"totalXp\":500,...}"
}
```

#### 3. **DataStore Preferences** (via ParentalControlsManager)
- **Purpose**: Consent and parental controls
- **Location**: `parental_controls.preferences_pb` file
- **Technology**: Jetpack DataStore
- **Persistence**: ✅ **Survives app updates**
- **Migration**: ⚠️ **Limited migration support**

**What's Stored:**
- Parental consent flag
- Consent timestamp
- Parent email
- Child age
- Analytics consent
- Time limits
- Restricted features

---

## App Update Scenarios

### Scenario 1: Adding New Subjects/Chapters (Version 6 → 7)

**Example**: Adding "Science" subject with 10 chapters

#### Current Behavior:
✅ **Works perfectly!** Here's why:

1. **Quiz content is in Room Database**
   - New chapters added via JSON seeding
   - Room migrations handle schema changes
   - Old data preserved

2. **Player progress is separate**
   - Stored in `PlayerState.chapterProgress` map
   - New chapters simply don't have entries yet
   - Old progress remains intact

**Migration Flow:**
```
Version 6 (Live)
├── Math: 10 chapters ✅
├── English: 10 chapters ✅
└── Player Progress:
    ├── math_ch1: [set1: done, set2: done]
    └── english_ch1: [set1: done]

↓ Update to Version 7

Version 7 (New)
├── Math: 10 chapters ✅ (preserved)
├── English: 10 chapters ✅ (preserved)
├── Science: 10 chapters 🆕 (new)
└── Player Progress:
    ├── math_ch1: [set1: done, set2: done] ✅ (preserved)
    ├── english_ch1: [set1: done] ✅ (preserved)
    └── science_ch1: [] 🆕 (empty, ready for new progress)
```

**Code Implementation:**
```kotlin
// QuizRepository.kt - Seeding new content
suspend fun seedDatabase() {
    val existingChapters = dao.getAllChapters()
    
    // Only seed if database is empty or new content available
    if (existingChapters.isEmpty() || hasNewContent()) {
        val chapters = loadChaptersFromJson()
        dao.insertChapters(chapters) // Room handles conflicts
    }
}

// PlayerState.kt - Progress map automatically handles new chapters
data class PlayerState(
    val chapterProgress: Map<String, List<SetProgress>> = emptyMap()
    // New chapters simply don't have entries yet
)
```

---

### Scenario 2: Adding Sets to Existing Chapters

**Example**: Math Chapter 1 had 4 sets, now has 6 sets

#### Current Behavior:
✅ **Works perfectly!** Here's why:

**Migration Flow:**
```
Version 6
└── math_ch1: 4 sets
    └── Player Progress: [set1: done, set2: done, set3: done, set4: done]

↓ Update to Version 7

Version 7
└── math_ch1: 6 sets (4 old + 2 new)
    └── Player Progress: [set1: done, set2: done, set3: done, set4: done, set5: empty, set6: empty]
```

**Code Implementation:**
```kotlin
// PlayerState.kt - withSetCompleted handles dynamic list growth
fun withSetCompleted(
    chapterId: String,
    setIndex: Int,
    score: Int,
    correct: Int,
    totalSetsInChapter: Int = 4, // ← This parameter handles new sets!
): PlayerState {
    val listSize = maxOf(totalSetsInChapter, setIndex + 1)
    val currentList = chapterProgress[chapterId]
        ?.let { existing ->
            // Grow list if needed (e.g. chapter has more sets than previously stored)
            if (existing.size < listSize) 
                existing + List(listSize - existing.size) { SetProgress() }
            else existing
        }
        ?: List(listSize) { SetProgress() }
    
    // Update progress...
}
```

---

### Scenario 3: Updating Question Content

**Example**: Fixing typos or updating questions in existing sets

#### Current Behavior:
✅ **Works perfectly!** Here's why:

1. **Questions stored in Room Database**
2. **Player progress only stores scores, not question content**
3. **Update questions without affecting progress**

**Migration Flow:**
```
Version 6
└── Question: "What is 2+2?" → Player answered correctly ✅

↓ Update to Version 7

Version 7
└── Question: "What is 2 + 2?" (fixed spacing) → Player's correct answer still recorded ✅
```

---

## Current Issues & Recommendations

### Issue 1: Dual Storage for Consent ❌

**Problem:**
- Consent saved to TWO places: `PlayerRepository` AND `ParentalControlsManager`
- Must keep both in sync
- Potential for bugs

**Recommendation: Consolidate to ONE system**

#### Option A: Use Only EncryptedSharedPreferences (Recommended)
```kotlin
// PlayerRepository.kt - Add consent methods
class PlayerRepository(
    private val context: Context,
    private val encryptedDataStoreManager: EncryptedDataStoreManager
) {
    private val CONSENT_GIVEN_KEY = "consent_given"
    private val CONSENT_TIMESTAMP_KEY = "consent_timestamp"
    private val ANALYTICS_CONSENT_KEY = "analytics_consent"
    
    suspend fun saveConsentGiven() {
        encryptedDataStoreManager.saveBoolean(CONSENT_GIVEN_KEY, true)
        encryptedDataStoreManager.saveLong(CONSENT_TIMESTAMP_KEY, System.currentTimeMillis())
    }
    
    val consentGivenFlow: Flow<Boolean> = flow {
        emit(encryptedDataStoreManager.getBoolean(CONSENT_GIVEN_KEY, false))
    }
}

// MainActivity.kt - Check consent from one place
val hasValidConsent = runBlocking {
    playerRepository.consentGivenFlow.first()
}
```

**Benefits:**
- ✅ Single source of truth
- ✅ All sensitive data encrypted
- ✅ Simpler architecture
- ✅ Survives app updates

**Migration Plan:**
1. Add consent methods to `PlayerRepository`
2. Update `MainActivity` to check `PlayerRepository` only
3. Migrate existing consent from `ParentalControlsManager` to `PlayerRepository` on first launch
4. Remove `ParentalControlsManager` (or keep only for parental dashboard features)

---

### Issue 2: No Version Tracking for Player Data ⚠️

**Problem:**
- Room Database has version tracking (currently v5)
- Player data (EncryptedSharedPreferences) has NO version tracking
- Can't migrate player data structure changes

**Recommendation: Add Version Tracking**

```kotlin
// PlayerState.kt - Add version field
@Serializable
data class PlayerState(
    val version: Int = CURRENT_VERSION, // ← Add this
    val playerName: String = "",
    val playerEmoji: String = "🦁",
    // ... rest of fields
) {
    companion object {
        const val CURRENT_VERSION = 2 // Increment when structure changes
    }
}

// PlayerRepository.kt - Handle migrations
private fun migratePlayerStateIfNeeded(state: PlayerState): PlayerState {
    var migratedState = state
    
    // Migrate from v1 to v2
    if (migratedState.version < 2) {
        migratedState = migrateV1ToV2(migratedState)
    }
    
    // Future migrations here...
    
    return migratedState
}

private fun migrateV1ToV2(state: PlayerState): PlayerState {
    // Example: Add new field with default value
    return state.copy(
        version = 2,
        // Add new fields or transform existing ones
    )
}
```

---

### Issue 3: No Backup/Restore Mechanism ⚠️

**Problem:**
- User uninstalls app → All progress lost
- User switches devices → Can't transfer progress
- No cloud backup

**Recommendation: Implement Backup Strategy**

#### Option A: Local Backup (Quick Win)
```kotlin
// BackupManager.kt
class BackupManager(private val context: Context) {
    
    suspend fun createBackup(): File {
        val backupData = BackupData(
            playerState = playerRepository.getCurrentState(),
            consentData = getConsentData(),
            timestamp = System.currentTimeMillis()
        )
        
        val json = Json.encodeToString(backupData)
        val file = File(context.getExternalFilesDir(null), "mathwiz_backup.json")
        file.writeText(json)
        
        return file
    }
    
    suspend fun restoreBackup(file: File) {
        val json = file.readText()
        val backupData = Json.decodeFromString<BackupData>(json)
        
        playerRepository.savePlayerState(backupData.playerState)
        // Restore consent...
    }
}
```

#### Option B: Cloud Backup (Better UX)
```kotlin
// Use Firebase Firestore or Google Drive API
class CloudBackupManager {
    
    suspend fun syncToCloud(userId: String) {
        val playerState = playerRepository.getCurrentState()
        
        firestore.collection("backups")
            .document(userId)
            .set(playerState)
    }
    
    suspend fun restoreFromCloud(userId: String) {
        val snapshot = firestore.collection("backups")
            .document(userId)
            .get()
            .await()
        
        val playerState = snapshot.toObject<PlayerState>()
        playerRepository.savePlayerState(playerState)
    }
}
```

---

## Recommended Architecture (Simplified)

### Single Storage System Approach

```
┌─────────────────────────────────────────────────────────┐
│                    Room Database                         │
│  ┌────────────────────────────────────────────────────┐ │
│  │ Quiz Content (Chapters, Sets, Questions)           │ │
│  │ - Versioned (currently v5)                         │ │
│  │ - Migrations handled by Room                       │ │
│  │ - Survives app updates ✅                          │ │
│  └────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│          EncryptedSharedPreferences                      │
│  ┌────────────────────────────────────────────────────┐ │
│  │ Player Data (Progress, Badges, Streaks)            │ │
│  │ - Encrypted (AES-256-GCM)                          │ │
│  │ - Versioned (add version field)                    │ │
│  │ - Survives app updates ✅                          │ │
│  │                                                     │ │
│  │ Consent Data (moved from ParentalControlsManager) │ │
│  │ - Parental consent                                 │ │
│  │ - Analytics consent                                │ │
│  │ - Consent timestamp                                │ │
│  └────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

**Benefits:**
- ✅ Two storage systems instead of three
- ✅ Clear separation: Quiz content vs Player data
- ✅ All sensitive data encrypted
- ✅ Single source of truth for consent
- ✅ Both survive app updates
- ✅ Easier to maintain and test

---

## Implementation Plan

### Phase 1: Add Version Tracking (1-2 hours)
1. Add `version` field to `PlayerState`
2. Implement `migratePlayerStateIfNeeded()` in `PlayerRepository`
3. Test with version bump

### Phase 2: Consolidate Consent Storage (2-3 hours)
1. Add consent methods to `PlayerRepository`
2. Create migration function to copy consent from `ParentalControlsManager`
3. Update `MainActivity` to check `PlayerRepository` only
4. Update `ParentalConsentScreen` to save to `PlayerRepository` only
5. Test consent persistence across app restarts

### Phase 3: Add Backup/Restore (4-6 hours)
1. Create `BackupManager` class
2. Add "Export Progress" button in Profile screen
3. Add "Import Progress" button in Profile screen
4. Test backup/restore flow

### Phase 4: Cloud Sync (Optional, 8-12 hours)
1. Set up Firebase Firestore
2. Create `CloudBackupManager`
3. Add auto-sync on app close
4. Add manual sync button
5. Handle conflicts (local vs cloud)

---

## Testing Checklist

### App Update Testing
- [ ] Install v6, create progress, update to v7 → Progress preserved
- [ ] Add new subject in v7 → Old subjects still work
- [ ] Add sets to existing chapter → Old sets preserved
- [ ] Update question content → Progress still valid
- [ ] Give consent in v6, update to v7 → Consent preserved

### Data Persistence Testing
- [ ] Complete quiz, kill app, restart → Progress saved
- [ ] Unlock badge, kill app, restart → Badge still unlocked
- [ ] Build streak, kill app, restart → Streak preserved
- [ ] Change name/emoji, kill app, restart → Changes saved

### Migration Testing
- [ ] Fresh install → No migration needed
- [ ] Upgrade from v1 → All migrations run in order
- [ ] Upgrade from v3 to v5 → Migrations 3→4→5 run

---

## Summary

### Current State: ✅ App Updates Work!
Your app **already handles updates well** for quiz content:
- Room Database with migrations ✅
- New subjects/chapters work ✅
- New sets work ✅
- Player progress preserved ✅

### Issues to Fix:
1. ❌ Dual consent storage (confusing, bug-prone)
2. ⚠️ No version tracking for player data
3. ⚠️ No backup/restore mechanism

### Recommended Actions:
1. **Immediate**: Consolidate consent to `PlayerRepository` (fixes current bug)
2. **Short-term**: Add version tracking to `PlayerState`
3. **Medium-term**: Implement local backup/restore
4. **Long-term**: Add cloud sync for cross-device support

Your architecture is solid! Just needs a few refinements to make it bulletproof. 🎯
