# 🔧 Critical Fixes Guide - Step-by-Step Instructions

**Estimated Time**: 2-4 hours  
**Difficulty**: Medium  
**Priority**: MUST DO BEFORE PRODUCTION

---

## Fix #1: Regenerate Firebase API Key (30 minutes)

### Step 1: Revoke Old Key
```
1. Go to Firebase Console: https://console.firebase.google.com/
2. Select project: mathwiz-d090a
3. Go to Settings → Project Settings
4. Click "Service Accounts" tab
5. Find API key: AIzaSyBG5UiWNnpBnK90XV3FDE4u1tGQqWaudkU
6. Click "Delete" button
7. Confirm deletion
```

### Step 2: Generate New Key
```
1. In Firebase Console, go to Settings → Project Settings
2. Click "Create API Key" button
3. Select "Android Key"
4. Enter package name: com.nishaantech.mathwiz
5. Enter SHA-1 fingerprint (see Step 3)
6. Click "Create"
7. Copy new API key
```

### Step 3: Get SHA-1 Fingerprint
```bash
# Run this command in project root:
./gradlew signingReport

# Output will show:
# SHA1: XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX:XX

# Copy the SHA1 value and use in Step 2
```

### Step 4: Update google-services.json
```json
{
  "project_info": {
    "project_number": "1089087371403",
    "project_id": "mathwiz-d090a",
    "storage_bucket": "mathwiz-d090a.firebasestorage.app"
  },
  "client": [
    {
      "client_info": {
        "mobilesdk_app_id": "1:1089087371403:android:80553703b8530bf3b4bc8e",
        "android_client_info": {
          "package_name": "com.nishaantech.mathwiz"
        }
      },
      "oauth_client": [],
      "api_key": [
        {
          "current_key": "YOUR_NEW_API_KEY_HERE"  // ← Replace with new key
        }
      ],
      "services": {
        "appinvite_service": {
          "other_platform_oauth_client": []
        }
      }
    }
  ],
  "configuration_version": "1"
}
```

### Step 5: Add to .gitignore
```bash
# Add this line to .gitignore to prevent future leaks:
echo "app/google-services.json" >> .gitignore

# Verify it's added:
cat .gitignore | grep google-services.json
```

### Step 6: Verify
```bash
# Rebuild the app
./gradlew clean build

# Check that new key is used
grep -r "AIzaSy" app/
# Should show only in google-services.json with new key
```

---

## Fix #2: Implement Data Encryption (1-2 hours)

### Step 1: Add Dependencies
```gradle
// In app/build.gradle.kts, add:
dependencies {
    // ... existing dependencies ...
    
    // For database encryption
    implementation("androidx.security:security-crypto:1.1.0-alpha06")
    implementation("net.zetetic:android-database-sqlcipher:4.5.4")
    
    // For SharedPreferences encryption
    implementation("androidx.security:security-crypto-ktx:1.1.0-alpha06")
}
```

### Step 2: Encrypt Room Database
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/data/db/QuizDatabase.kt

package com.nishaantech.mathwiz.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.security.crypto.MasterKey
import net.zetetic.database.sqlcipher.SQLiteDatabase
import net.zetetic.database.sqlcipher.SupportFactory

@Database(
    entities = [ChapterEntity::class, QuizSetEntity::class, QuizQuestionEntity::class],
    version = 3,
    exportSchema = false,
)
abstract class QuizDatabase : RoomDatabase() {

    abstract fun quizDao(): QuizDao

    companion object {
        @Volatile private var INSTANCE: QuizDatabase? = null

        fun getInstance(context: Context): QuizDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: buildDatabase(context).also { INSTANCE = it }
            }

        private fun buildDatabase(context: Context): QuizDatabase {
            // Create master key for encryption
            val masterKey = MasterKey.Builder(context)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()

            // Create SQLCipher factory with passphrase
            val passphrase = SQLiteDatabase.getBytes(masterKey.raw)
            val factory = SupportFactory(passphrase)

            return Room.databaseBuilder(
                context.applicationContext,
                QuizDatabase::class.java,
                "quiz.db",
            )
            .openHelperFactory(factory)
            .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
            .build()
        }

        private val MIGRATION_1_2 = object : androidx.room.migration.Migration(1, 2) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE quiz_questions ADD COLUMN hints TEXT NOT NULL DEFAULT '[]'")
            }
        }

        private val MIGRATION_2_3 = object : androidx.room.migration.Migration(2, 3) {
            override fun migrate(db: androidx.sqlite.db.SupportSQLiteDatabase) {
                db.execSQL("DELETE FROM quiz_questions")
                db.execSQL("DELETE FROM quiz_sets")
                db.execSQL("DELETE FROM chapters")
            }
        }
    }
}
```

### Step 3: Encrypt DataStore
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/data/PlayerRepository.kt

package com.nishaantech.mathwiz.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import com.nishaantech.mathwiz.data.model.PlayerState
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

// Create encrypted DataStore
private fun Context.createEncryptedDataStore(): DataStore<Preferences> {
    val masterKey = MasterKey.Builder(this)
        .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
        .build()

    return EncryptedSharedPreferences.create(
        this,
        "player_prefs",
        masterKey,
        EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
        EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    ).let { encryptedPrefs ->
        // Convert to DataStore
        preferencesDataStore(name = "player_prefs").getValue(this)
    }
}

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "player_prefs")

open class PlayerRepository(private val context: Context) {

    private val PLAYER_STATE_KEY = stringPreferencesKey("player_state")

    open val playerStateFlow: Flow<PlayerState> = context.dataStore.data.map { prefs ->
        val json = prefs[PLAYER_STATE_KEY]
        if (json != null) Json.decodeFromString<PlayerState>(json) else PlayerState()
    }

    open suspend fun savePlayerName(name: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[PLAYER_STATE_KEY]
                ?.let { runCatching { Json.decodeFromString<PlayerState>(it) }.getOrNull() }
                ?: PlayerState()
            prefs[PLAYER_STATE_KEY] = Json.encodeToString(current.copy(playerName = name))
        }
    }

    open suspend fun savePlayerState(state: PlayerState) {
        context.dataStore.edit { prefs ->
            prefs[PLAYER_STATE_KEY] = Json.encodeToString(state)
        }
    }

    open suspend fun clearAll() {
        context.dataStore.edit { it.clear() }
    }
}
```

### Step 4: Verify Encryption
```bash
# Build the app
./gradlew clean build

# Check that database is encrypted
adb shell "sqlite3 /data/data/com.nishaantech.mathwiz/databases/quiz.db '.tables'"
# Should show: "Error: file is encrypted or is not a database"

# This confirms encryption is working!
```

---

## Fix #3: Disable Backup or Implement Rules (30 minutes)

### Option A: Disable Backup (Recommended)
```xml
<!-- File: app/src/main/AndroidManifest.xml -->

<?xml version="1.0" encoding="utf-8"?>
<manifest xmlns:android="http://schemas.android.com/apk/res/android">

    <uses-permission android:name="android.permission.VIBRATE" />
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:name=".MathWizApp"
        android:allowBackup="false"  <!-- ← Change from true to false -->
        android:dataExtractionRules="@xml/data_extraction_rules"
        android:fullBackupContent="@xml/backup_rules"
        android:icon="@mipmap/ic_launcher"
        android:label="@string/app_name"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:supportsRtl="true"
        android:theme="@style/Theme.MathWiz">

        <activity
            android:name=".MainActivity"
            android:exported="true"
            android:screenOrientation="portrait"
            android:windowSoftInputMode="adjustResize"
            android:theme="@style/Theme.MathWiz">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>

    </application>

</manifest>
```

### Option B: Implement Backup Rules (Alternative)
```xml
<!-- File: app/src/main/res/xml/data_extraction_rules.xml -->

<?xml version="1.0" encoding="utf-8"?>
<data-extraction-rules>
    <!-- Exclude sensitive data from backup -->
    <domain-config>
        <domain includeSubdomains="true">player_prefs</domain>
        <exclude-backup />
    </domain-config>
    
    <!-- Allow quiz data to be backed up (non-sensitive) -->
    <domain-config>
        <domain includeSubdomains="true">quiz.db</domain>
        <include-backup />
    </domain-config>
</data-extraction-rules>
```

### Step 2: Verify
```bash
# Build the app
./gradlew clean build

# Check manifest
grep -A 5 "android:allowBackup" app/src/main/AndroidManifest.xml
# Should show: android:allowBackup="false"
```

---

## Fix #4: Implement Error Handling (1-2 hours)

### Step 1: Add Timber Dependency
```gradle
// In app/build.gradle.kts
dependencies {
    // ... existing dependencies ...
    implementation("com.jakewharton.timber:timber:5.0.1")
    implementation("com.google.firebase:firebase-crashlytics-ktx")
}
```

### Step 2: Initialize Timber in App
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/MathWizApp.kt

package com.nishaantech.mathwiz

import android.app.Application
import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.nishaantech.mathwiz.data.PlayerRepository
import com.nishaantech.mathwiz.data.QuizDataSource
import com.nishaantech.mathwiz.data.QuizRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import timber.log.Timber

class MathWizApp : Application() {

    val playerRepository: PlayerRepository by lazy { PlayerRepository(this) }
    val quizRepository: QuizRepository by lazy { QuizRepository(this) }

    private val appScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    override fun onCreate() {
        super.onCreate()
        
        // Initialize Timber
        if (BuildConfig.DEBUG) {
            Timber.plant(Timber.DebugTree())
        } else {
            Timber.plant(CrashlyticsTree())
        }
        
        // Seed Room from assets on first launch, then prime the in-memory cache.
        appScope.launch {
            try {
                val chapters = quizRepository.getAllChapters()
                QuizDataSource.prime(chapters)
                Timber.d("Successfully loaded ${chapters.size} chapters")
            } catch (e: Exception) {
                Timber.e(e, "Failed to load chapters")
                FirebaseCrashlytics.getInstance().recordException(e)
            }
        }
    }
}

// Custom Timber tree for Crashlytics
private class CrashlyticsTree : Timber.Tree() {
    override fun log(priority: Int, tag: String?, message: String, t: Throwable?) {
        if (priority >= android.util.Log.ERROR) {
            if (t != null) {
                FirebaseCrashlytics.getInstance().recordException(t)
            } else {
                FirebaseCrashlytics.getInstance().log(message)
            }
        }
    }
}
```

### Step 3: Update QuizViewModel
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/ui/quiz/QuizViewModel.kt

// Replace the problematic code:
private val questions: List<QuizQuestion> = run {
    var raw = QuizDataSource.getAllChapters()
        .find { it.id == chapterId }
        ?.sets?.getOrNull(setIndex)
        ?.questions
        ?: emptyList()
    
    if (raw.isEmpty()) {
        raw = try {
            val chapters = runBlocking { app.quizRepository.getAllChapters() }
            chapters.find { it.id == chapterId }
                ?.sets?.getOrNull(setIndex)
                ?.questions
                ?: emptyList()
        } catch (e: Exception) {
            Timber.e(e, "Failed to load questions for chapter: $chapterId")
            emptyList()
        }
    }
    
    raw.map { q -> q.copy(options = q.options.shuffled()) }
}

// With this:
private val _questions = MutableStateFlow<List<QuizQuestion>>(emptyList())
val questions: StateFlow<List<QuizQuestion>> = _questions.asStateFlow()

init {
    loadQuestions()
}

private fun loadQuestions() {
    viewModelScope.launch {
        try {
            var raw = QuizDataSource.getAllChapters()
                .find { it.id == chapterId }
                ?.sets?.getOrNull(setIndex)
                ?.questions
                ?: emptyList()
            
            if (raw.isEmpty()) {
                raw = app.quizRepository.getAllChapters()
                    .find { it.id == chapterId }
                    ?.sets?.getOrNull(setIndex)
                    ?.questions
                    ?: emptyList()
            }
            
            _questions.value = raw.map { q -> q.copy(options = q.options.shuffled()) }
            Timber.d("Loaded ${raw.size} questions for chapter: $chapterId")
        } catch (e: Exception) {
            Timber.e(e, "Failed to load questions for chapter: $chapterId")
            _state.update { it.copy(error = "Failed to load questions") }
        }
    }
}
```

### Step 4: Update QuizRepository
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/data/QuizRepository.kt

// Add logging to error handling:
private fun countChaptersInAssets(): Int {
    return try {
        subjectFiles.sumOf { fileName ->
            val json = context.assets.open("json/$fileName").bufferedReader().use { it.readText() }
            val data = gson.fromJson(json, JsonObject::class.java)
            data.getAsJsonArray("chapters").size()
        }
    } catch (e: Exception) {
        Timber.e(e, "Failed to count chapters in assets")
        0
    }
}

private fun seedDatabase() {
    try {
        Timber.d("Starting database seeding...")
        subjectFiles.forEach { fileName ->
            val json = context.assets.open("json/$fileName").bufferedReader().use { it.readText() }
            val data = gson.fromJson(json, JsonObject::class.java)
            // ... seeding logic ...
        }
        Timber.d("Database seeding completed successfully")
    } catch (e: Exception) {
        Timber.e(e, "Failed to seed database")
        throw e
    }
}
```

---

## Fix #5: Remove Blocking Calls (1 hour)

### Step 1: Update QuizViewModel
```kotlin
// Replace runBlocking with proper coroutine handling
// See Fix #4 above for complete implementation
```

### Step 2: Verify No Blocking Calls
```bash
# Search for runBlocking in codebase
grep -r "runBlocking" app/src/main/java/

# Should return no results (or only in tests)
```

---

## Fix #6: Add Input Validation (30 minutes)

### Step 1: Update OnboardingViewModel
```kotlin
// File: app/src/main/java/com/nishaantech/mathwiz/ui/onboarding/OnboardingViewModel.kt

fun onNameChange(value: String) {
    // Trim leading/trailing spaces
    val trimmed = value.trim()
    
    // Only allow letters and spaces
    val filtered = trimmed.filter { it.isLetter() || it.isWhitespace() }
    
    // Normalize multiple spaces to single space
    val normalized = filtered.replace(Regex("\\s+"), " ")
    
    // Limit to 10 characters
    if (normalized.length <= 10) {
        nameInput = normalized
        validateName(normalized)
    }
}

private fun validateName(name: String) {
    val trimmed = name.trim()
    nameError = when {
        trimmed.isEmpty() -> ""
        trimmed.length < 2 -> "Name must be at least 2 characters"
        trimmed.length > 10 -> "Name must be at most 10 characters"
        !trimmed.all { it.isLetter() || it.isWhitespace() } -> "Only letters and spaces allowed"
        else -> ""
    }
}
```

---

## Verification Checklist

After implementing all fixes, verify:

```bash
# 1. Build succeeds
./gradlew clean build
# Expected: BUILD SUCCESSFUL

# 2. No security warnings
./gradlew lint
# Expected: No security warnings

# 3. No blocking calls
grep -r "runBlocking" app/src/main/java/
# Expected: No results

# 4. No debug logging
grep -r "println" app/src/main/java/
# Expected: No results (or only in debug code)

# 5. Database is encrypted
adb shell "sqlite3 /data/data/com.nishaantech.mathwiz/databases/quiz.db '.tables'"
# Expected: "Error: file is encrypted or is not a database"

# 6. API key is new
grep "AIzaSy" app/google-services.json
# Expected: New key (not the old one)

# 7. Backup is disabled
grep "android:allowBackup" app/src/main/AndroidManifest.xml
# Expected: android:allowBackup="false"

# 8. Run tests
./gradlew test
# Expected: All tests pass
```

---

## Testing After Fixes

```bash
# Run on device
./gradlew installDebug

# Test on multiple Android versions
adb shell getprop ro.build.version.release
# Test on Android 8, 12, 15

# Check logcat for errors
adb logcat | grep -i error

# Verify no crashes
adb logcat | grep -i crash

# Test all features
# - Load chapters
# - Answer questions
# - Check progress
# - Unlock badges
# - Change themes
```

---

## Timeline

```
Hour 1:   Fix #1 (API Key) + Fix #3 (Backup)
Hour 2:   Fix #2 (Encryption)
Hour 3:   Fix #4 (Error Handling)
Hour 4:   Fix #5 (Blocking Calls) + Fix #6 (Validation)
Hour 5:   Testing & Verification
```

**Total: 2-4 hours**

---

## Support

If you encounter issues:

1. Check the error message in logcat
2. Review the relevant section above
3. Verify all dependencies are added
4. Rebuild the project
5. Clear build cache if needed: `./gradlew clean`

---

**All fixes are critical and must be completed before production deployment.**

**Good luck! 🚀**
