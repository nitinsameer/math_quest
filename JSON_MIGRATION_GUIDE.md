# JSON Migration Guide

## ✅ Completed Changes

### 1. Updated Code Structure
- ✅ Added `INTERMEDIATE` level to `QuizLevel` enum
- ✅ Created `JsonQuizLoader.kt` - Loads chapters from JSON files
- ✅ Simplified `QuizDataSource.kt` - Now only loads from JSON (removed all hardcoded data)

### 2. Created Sample JSON Files
- ✅ `math_chapter_01_numbers.json` - Math Chapter 1 (2 levels: BEGINNER, PRO)
- ✅ `english_chapter_01_parts_of_speech.json` - English Chapter 1 (3 levels)
- ✅ `english_chapter_02_tenses_sentences.json` - English Chapter 2 (3 levels)
- ✅ `english_chapter_03_grammar_basics.json` - English Chapter 3 (3 levels)

## 📋 JSON File Naming Convention

**Format**: `{subject}_chapter_{number}_{name}.json`

**Examples**:
- `math_chapter_01_numbers.json`
- `math_chapter_02_addition.json`
- `english_chapter_01_parts_of_speech.json`
- `gk_chapter_01_india_world.json`
- `evs_chapter_01_animals_plants.json`
- `hindi_chapter_01_varn_shabd.json`
- `computer_chapter_01_basics.json`

## 📊 Required JSON Files

### Mathematics (11 chapters - 2 levels each)
1. ✅ `math_chapter_01_numbers.json`
2. ⏳ `math_chapter_02_addition.json`
3. ⏳ `math_chapter_03_subtraction.json`
4. ⏳ `math_chapter_04_multiplication.json`
5. ⏳ `math_chapter_05_division.json`
6. ⏳ `math_chapter_06_fractions.json`
7. ⏳ `math_chapter_07_length.json`
8. ⏳ `math_chapter_08_weight_capacity.json`
9. ⏳ `math_chapter_09_time.json`
10. ⏳ `math_chapter_10_money.json`
11. ⏳ `math_chapter_11_shapes.json`

### English Grammar (3 chapters - 3 levels each)
1. ✅ `english_chapter_01_parts_of_speech.json`
2. ✅ `english_chapter_02_tenses_sentences.json`
3. ✅ `english_chapter_03_grammar_basics.json`

### General Knowledge (3 chapters - 3 levels each)
1. ⏳ `gk_chapter_01_india_world.json`
2. ⏳ `gk_chapter_02_science_nature.json`
3. ⏳ `gk_chapter_03_famous_people.json`

### Environmental Studies (3 chapters - 3 levels each)
1. ⏳ `evs_chapter_01_animals_plants.json`
2. ⏳ `evs_chapter_02_environment.json`
3. ⏳ `evs_chapter_03_natural_resources.json`

### Hindi Grammar (3 chapters - 3 levels each)
1. ⏳ `hindi_chapter_01_varn_shabd.json`
2. ⏳ `hindi_chapter_02_sangya_sarvanam.json`
3. ⏳ `hindi_chapter_03_kriya_visheshan.json`

### Computer (2 chapters - 3 levels each)
1. ⏳ `computer_chapter_01_basics.json`
2. ⏳ `computer_chapter_02_internet.json`

## 📝 JSON Structure Template

```json
{
  "subject": "Subject Name",
  "chapterId": "unique_id",
  "chapterName": "Chapter Name",
  "chapterNumber": 1,
  "icon": "📝",
  "subtitle": "Short description",
  "colorHex": "0xFF10B981",
  "backgroundColorHex": "0xFFD1FAE5",
  "levels": [
    {
      "level": "BEGINNER",
      "sets": [
        {
          "setNumber": 1,
          "questions": [
            {
              "question": "Question text?",
              "correctAnswer": "Correct answer",
              "options": ["Option1", "Option2", "Option3", "Option4"]
            }
            // ... 10 questions total
          ]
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

## 🎨 Color Codes by Subject

### Mathematics
- colorHex: `0xFF6C35DE` (Purple)
- backgroundColorHex: `0xFFEDE7FF` (Light Purple)

### English Grammar
- colorHex: `0xFF10B981` (Green)
- backgroundColorHex: `0xFFD1FAE5` (Light Green)

### General Knowledge
- colorHex: `0xFF0EA5E9` (Blue)
- backgroundColorHex: `0xFFE0F2FE` (Light Blue)

### Environmental Studies (EVS)
- colorHex: `0xFF059669` (Teal)
- backgroundColorHex: `0xFFD1FAE5` (Light Teal)

### Hindi Grammar
- colorHex: `0xFFFF6B35` (Orange)
- backgroundColorHex: `0xFFFFE5D9` (Light Orange)

### Computer
- colorHex: `0xFF8B5CF6` (Violet)
- backgroundColorHex: `0xFFEDE7FF` (Light Violet)

## 🔧 How to Use

### 1. Place JSON files in `app/src/main/res/raw/`

### 2. The app will automatically load them
```kotlin
// In your ViewModel or Repository
val chapters = QuizDataSource.getAllChapters(context)
```

### 3. Clear cache if needed (after updating JSON files)
```kotlin
QuizDataSource.clearCache()
val updatedChapters = QuizDataSource.getAllChapters(context)
```

## 🚀 Next Steps

### Option 1: Manual Creation
Create each JSON file manually using the template above and data from the old `QuizDataSource.kt`

### Option 2: Automated Conversion
I can create a script to convert the existing Kotlin data to JSON format

### Option 3: Hybrid Approach
- I create the remaining Math chapters (10 more)
- You create the other subject chapters based on NCERT Class 2 curriculum

## 📦 Dependencies

Make sure you have Gson in your `build.gradle`:

```gradle
dependencies {
    implementation 'com.google.code.gson:gson:2.10.1'
}
```

## ⚠️ Important Notes

1. **File Naming**: Must follow the pattern `{subject}_chapter_{number}_{name}.json`
2. **Location**: All JSON files must be in `app/src/main/res/raw/`
3. **Format**: Must be valid JSON (use a JSON validator)
4. **Options**: Must always have exactly 4 options (including the correct answer)
5. **Questions**: Each set must have exactly 10 questions

## 🐛 Troubleshooting

### App crashes on startup
- Check if all JSON files are valid JSON format
- Verify colorHex values start with `0x` not `#`
- Ensure all required fields are present

### Chapters not loading
- Check file naming convention
- Verify files are in `res/raw/` folder
- Clear cache: `QuizDataSource.clearCache()`

### Questions not displaying correctly
- Verify each set has exactly 10 questions
- Check that options array has exactly 4 items
- Ensure correctAnswer matches one of the options
