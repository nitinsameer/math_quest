# Chapter Loading Troubleshooting Guide

## Issue: Chapters Not Loading for Subjects

### Root Causes & Solutions

#### 1. **Database Not Seeded (First Launch)**
**Symptom:** Empty chapter list on first app launch

**Solution:**
- The app automatically seeds the database on first launch
- Check Logcat for messages like: `✅ Loaded X chapters`
- If you see errors, check the logs for specific JSON parsing issues

**Debug Steps:**
```
1. Open Logcat in Android Studio
2. Filter by: "QuizRepository"
3. Look for:
   - "Current chapter count in DB: 0" → Database is empty
   - "Seeding database..." → Seeding in progress
   - "✅ Seeded math.json (X chapters)" → Success
   - "Failed to seed" → Error during seeding
```

---

#### 2. **JSON File Parsing Error**
**Symptom:** Error message in logs like "Failed to parse JSON"

**Possible Causes:**
- Malformed JSON syntax
- Missing required fields in JSON
- Incorrect field names

**Solution:**
```kotlin
// Check JSON structure matches this format:
{
  "subject": "Subject Name",
  "chapters": [
    {
      "chapterId": "unique_id",
      "chapterName": "Chapter Name",
      "chapterNumber": 1,
      "icon": "emoji",
      "subtitle": "Subtitle",
      "colorHex": "0xFFRRGGBB",
      "backgroundColorHex": "0xFFRRGGBB",
      "levels": [
        {
          "level": "BEGINNER|INTERMEDIATE|ADVANCED",
          "sets": [
            {
              "setNumber": 1,
              "questions": [
                {
                  "question": "Question text",
                  "correctAnswer": "Answer",
                  "options": ["Option1", "Option2", "Option3", "Option4"],
                  "hints": ["Hint1", "Hint2", "Hint3"]
                }
              ]
            }
          ]
        }
      ]
    }
  ]
}
```

**Validation:**
- Use an online JSON validator: https://jsonlint.com/
- Ensure all required fields are present
- Check for trailing commas (common error)

---

#### 3. **Database Migration Issue**
**Symptom:** Chapters loaded before but now missing after app update

**Solution:**
- The app automatically re-seeds if hints are missing (migration detection)
- Check Logcat for migration messages:
  ```
  "Migration 1→2: Added hints column"
  "Migration 2→3: Added difficulty level"
  ```

**Manual Fix:**
```kotlin
// Clear app data and reinstall:
1. Settings → Apps → MathWiz → Storage → Clear Data
2. Uninstall and reinstall the app
3. App will re-seed on first launch
```

---

#### 4. **Asset File Missing**
**Symptom:** Error like "File not found: json/math.json"

**Solution:**
- Verify all JSON files exist in: `app/src/main/assets/json/`
- Required files:
  - math.json
  - english.json
  - hindi.json
  - evs.json
  - gk.json
  - computer.json
  - reasoning.json

**Check:**
```bash
# In Android Studio, verify files exist:
app/src/main/assets/json/
├── math.json
├── english.json
├── hindi.json
├── evs.json
├── gk.json
├── computer.json
└── reasoning.json
```

---

#### 5. **Null Pointer Exception During Parsing**
**Symptom:** Crash or error during JSON parsing

**Solution:**
- Ensure all fields have values (no null values in JSON)
- Check for empty arrays or missing nested objects

**Example of Invalid JSON:**
```json
{
  "subject": "Math",
  "chapters": [
    {
      "chapterId": "ch1",
      "chapterName": null,  // ❌ INVALID: null value
      "levels": []  // ❌ INVALID: empty levels
    }
  ]
}
```

---

#### 6. **Color Hex Format Error**
**Symptom:** Chapters load but colors are wrong or default

**Solution:**
- Ensure hex colors are in correct format: `0xFFRRGGBB`
- First 2 digits (FF) = alpha (opacity)
- Next 6 digits = RGB color

**Valid Examples:**
```json
"colorHex": "0xFF6C35DE",           // ✅ Purple
"backgroundColorHex": "0xFFEDE7FF"  // ✅ Light purple
```

**Invalid Examples:**
```json
"colorHex": "#6C35DE",              // ❌ Missing 0xFF prefix
"colorHex": "6C35DE",               // ❌ Missing 0x prefix
"colorHex": "0x6C35DE"              // ❌ Missing alpha (FF)
```

---

### Debugging Steps

#### Step 1: Check Logcat Output
```
1. Open Android Studio
2. View → Tool Windows → Logcat
3. Filter by "QuizRepository" or "HomeViewModel"
4. Look for these key messages:

✅ SUCCESS:
- "Current chapter count in DB: 7"
- "Seeding database..."
- "✅ Seeded math.json (X chapters)"
- "✅ Retrieved X chapters from database"

❌ ERRORS:
- "Failed to seed"
- "Failed to parse JSON"
- "Failed to load data"
```

#### Step 2: Check Database State
```kotlin
// Add this temporary debug code to HomeViewModel:
viewModelScope.launch {
    val chapters = quizRepository.getAllChapters()
    Logger.info("DEBUG", "Total chapters: ${chapters.size}")
    chapters.forEach { ch ->
        Logger.info("DEBUG", "Subject: ${ch.subject}, Chapter: ${ch.name}, Sets: ${ch.sets.size}")
    }
}
```

#### Step 3: Verify JSON Files
```bash
# Check file sizes (should not be empty):
ls -lh app/src/main/assets/json/

# Validate JSON syntax:
# Use online validator or: python -m json.tool file.json
```

#### Step 4: Clear and Rebuild
```bash
# In Android Studio:
1. Build → Clean Project
2. Build → Rebuild Project
3. Run → Run 'app'

# Or from terminal:
./gradlew clean build
```

---

### Common Error Messages & Solutions

| Error | Cause | Solution |
|-------|-------|----------|
| `Failed to parse JSON for math.json: null result` | JSON parsing failed | Validate JSON syntax |
| `File not found: json/math.json` | Asset file missing | Add file to assets/json/ |
| `Current chapter count in DB: 0` | Database not seeded | Wait for seeding or clear data |
| `No chapters found in database` | Seeding failed silently | Check logs for errors |
| `QuizLevel.valueOf(...)` exception | Invalid level name | Ensure level is BEGINNER/INTERMEDIATE/ADVANCED |

---

### Performance Optimization

The app uses optimized single-query loading:
- **Before:** 4,000+ database queries (100 chapters × 4 sets × 10 questions)
- **After:** 1 query with JOINs
- **Speed improvement:** 90%+ faster

If chapters load slowly:
1. Check device storage space
2. Ensure device has sufficient RAM
3. Check for background processes consuming resources

---

### Testing Checklist

- [ ] All 7 JSON files present in `app/src/main/assets/json/`
- [ ] JSON files have valid syntax (use jsonlint.com)
- [ ] All required fields present in JSON
- [ ] Color hex values in correct format (0xFFRRGGBB)
- [ ] Level names are BEGINNER/INTERMEDIATE/ADVANCED
- [ ] No null values in JSON
- [ ] Database version is 5
- [ ] All migrations applied successfully
- [ ] Logcat shows "✅ Loaded X chapters"
- [ ] HomeScreen displays chapters grouped by subject

---

### Still Having Issues?

1. **Check Logcat** for specific error messages
2. **Clear app data** and reinstall
3. **Verify JSON files** using online validator
4. **Check device storage** (at least 50MB free)
5. **Update Android Studio** to latest version
6. **Check for typos** in JSON field names

---

### Recent Improvements (v2.0)

✅ Added comprehensive logging to QuizRepository
✅ Better error messages with stack traces
✅ Automatic database re-seeding on migration
✅ Optimized single-query loading (90% faster)
✅ Proper error handling in HomeViewModel
✅ Loading/error states in UI

---

### Contact Support

If issues persist:
1. Share Logcat output (filter by "QuizRepository")
2. Share JSON file structure
3. Describe when issue occurs (first launch, after update, etc.)
4. Include device info (Android version, device model)
