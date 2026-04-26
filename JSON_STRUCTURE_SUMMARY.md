# Quiz JSON Structure Summary

## Structure Format
Each subject has multiple chapters, and each chapter has:
- **3 Levels**: Beginner, Intermediate, Pro
- **2 Sets per level**
- **10 Questions per set**

Total per chapter: 3 levels × 2 sets × 10 questions = **60 questions**

## Created Files

### English Grammar (3 chapters - COMPLETE)
1. ✅ `english_chapter_01_parts_of_speech.json` - Parts of Speech (Nouns, Verbs, Adjectives)
2. ✅ `english_chapter_02_tenses_sentences.json` - Tenses & Sentences (Past, Present, Future)
3. ✅ `english_chapter_03_grammar_basics.json` - Grammar Basics (Articles, Plurals, Opposites)

### General Knowledge (3 chapters - TO BE CREATED)
1. ⏳ `gk_chapter_01_india_world.json` - India & World
2. ⏳ `gk_chapter_02_science_nature.json` - Science & Nature
3. ⏳ `gk_chapter_03_famous_people.json` - Famous People & Inventions

### Environmental Studies/EVS (3 chapters - TO BE CREATED)
1. ⏳ `evs_chapter_01_animals_plants.json` - Animals & Plants
2. ⏳ `evs_chapter_02_environment.json` - Our Environment
3. ⏳ `evs_chapter_03_natural_resources.json` - Natural Resources

### Hindi Grammar (3 chapters - TO BE CREATED)
1. ⏳ `hindi_chapter_01_varn_shabd.json` - Varn & Shabd
2. ⏳ `hindi_chapter_02_sangya_sarvanam.json` - Sangya & Sarvanam
3. ⏳ `hindi_chapter_03_kriya_visheshan.json` - Kriya & Visheshan

### Computer (2 chapters - TO BE CREATED)
1. ⏳ `computer_chapter_01_basics.json` - Computer Basics
2. ⏳ `computer_chapter_02_internet.json` - Internet & Applications

## JSON File Structure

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

## Next Steps

1. Create remaining JSON files for:
   - General Knowledge (3 chapters)
   - EVS (3 chapters)
   - Hindi Grammar (3 chapters)
   - Computer (2 chapters)

2. Update QuizDataSource.kt to load JSON files from assets

3. Create data models to parse JSON structure

4. Update UI to support 3 levels (Beginner, Intermediate, Pro)
