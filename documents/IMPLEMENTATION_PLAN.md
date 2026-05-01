# Implementation Plan: Multi-Subject Quiz System

## ✅ Completed

### 1. Updated QuizLevel Enum
- Added `INTERMEDIATE` level to `QuizLevel` enum
- Now supports: BEGINNER, INTERMEDIATE, PRO

### 2. Created English Grammar JSON Files (3 chapters)
- ✅ `english_chapter_01_parts_of_speech.json` - 60 questions (3 levels × 2 sets × 10 questions)
- ✅ `english_chapter_02_tenses_sentences.json` - 60 questions
- ✅ `english_chapter_03_grammar_basics.json` - 60 questions

**Total English Grammar: 180 questions**

## 📋 Current Structure

### Mathematics (Kotlin - Keep as is)
- 11 chapters
- 2 levels per chapter (BEGINNER, PRO)
- 2 sets per level
- 10 questions per set
- **Total: 440 questions**

### Other Subjects (JSON - New Structure)
Each subject will have:
- Multiple chapters (3-4 chapters per subject)
- 3 levels per chapter (BEGINNER, INTERMEDIATE, PRO)
- 2 sets per level
- 10 questions per set
- **60 questions per chapter**

## 🎯 Remaining Work

### Step 1: Create Remaining JSON Files

#### General Knowledge (3 chapters)
1. ⏳ `gk_chapter_01_india_world.json`
2. ⏳ `gk_chapter_02_science_nature.json`
3. ⏳ `gk_chapter_03_famous_people.json`

#### Environmental Studies/EVS (3 chapters)
1. ⏳ `evs_chapter_01_animals_plants.json`
2. ⏳ `evs_chapter_02_environment.json`
3. ⏳ `evs_chapter_03_natural_resources.json`

#### Hindi Grammar (3 chapters)
1. ⏳ `hindi_chapter_01_varn_shabd.json`
2. ⏳ `hindi_chapter_02_sangya_sarvanam.json`
3. ⏳ `hindi_chapter_03_kriya_visheshan.json`

#### Computer (2 chapters)
1. ⏳ `computer_chapter_01_basics.json`
2. ⏳ `computer_chapter_02_internet.json`

### Step 2: Create JSON Loader Utility

Create `JsonQuizLoader.kt` to:
- Read JSON files from `res/raw/`
- Parse JSON into Chapter objects
- Handle errors gracefully

### Step 3: Update QuizDataSource

Modify `QuizDataSource.kt` to:
- Keep existing Math chapters (Kotlin)
- Load other subjects from JSON files
- Combine both sources in `getAllChapters()`

## 📊 Final Statistics

### Mathematics (Kotlin)
- 11 chapters × 40 questions = **440 questions**

### English Grammar (JSON)
- 3 chapters × 60 questions = **180 questions**

### General Knowledge (JSON)
- 3 chapters × 60 questions = **180 questions**

### EVS (JSON)
- 3 chapters × 60 questions = **180 questions**

### Hindi Grammar (JSON)
- 3 chapters × 60 questions = **180 questions**

### Computer (JSON)
- 2 chapters × 60 questions = **120 questions**

**Grand Total: 1,280 questions across all subjects**

## 🔧 Technical Implementation

### JSON Structure
```json
{
  "subject": "Subject Name",
  "chapterId": "unique_id",
  "chapterName": "Chapter Name",
  "chapterNumber": 1,
  "icon": "📝",
  "subtitle": "Description",
  "colorHex": "0xFF10B981",
  "backgroundColorHex": "0xFFD1FAE5",
  "levels": [
    {
      "level": "BEGINNER",
      "sets": [
        {
          "setNumber": 1,
          "questions": [ /* 10 questions */ ]
        },
        {
          "setNumber": 2,
          "questions": [ /* 10 questions */ ]
        }
      ]
    },
    {
      "level": "INTERMEDIATE",
      "sets": [ /* 2 sets with 10 questions each */ ]
    },
    {
      "level": "PRO",
      "sets": [ /* 2 sets with 10 questions each */ ]
    }
  ]
}
```

### Kotlin Data Classes Needed
```kotlin
data class JsonChapterData(
    val subject: String,
    val chapterId: String,
    val chapterName: String,
    val chapterNumber: Int,
    val icon: String,
    val subtitle: String,
    val colorHex: String,
    val backgroundColorHex: String,
    val levels: List<JsonLevelData>
)

data class JsonLevelData(
    val level: String,
    val sets: List<JsonSetData>
)

data class JsonSetData(
    val setNumber: Int,
    val questions: List<JsonQuestionData>
)

data class JsonQuestionData(
    val question: String,
    val correctAnswer: String,
    val options: List<String>
)
```

## 🚀 Next Steps

1. **Option A**: I can create all remaining JSON files (11 more chapters)
2. **Option B**: I can create the JSON loader and integration code first
3. **Option C**: I can do both - complete all JSON files and provide integration code

Which would you like me to proceed with?
