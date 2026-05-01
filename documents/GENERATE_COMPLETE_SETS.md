# Generate Complete Sets for All Subjects

## Current Situation

You mentioned that all subjects should have complete sets, but the current JSON files only have:
- **Mathematics**: 4 sets per chapter ✅ (Complete)
- **All Others**: 1 set per chapter ❌ (Incomplete)

## Two Possible Scenarios

### Scenario 1: You Have Complete JSON Files Elsewhere
If you have complete JSON files with all 4 sets per chapter:
1. Copy them to `app/src/main/assets/json/`
2. Replace the incomplete files
3. Remove the temporary filter from HomeViewModel
4. Deploy

### Scenario 2: JSON Files Need to Be Generated
If the complete JSON files don't exist yet:
1. Use the script below to generate them
2. Or manually add the missing sets to each JSON file

---

## How to Complete the JSON Files

### Option A: Manually Add Missing Sets

For each subject (English, Computer, GK, EVS, Hindi, Reasoning):

1. **Add PRO level** to each chapter
2. **Add Set 2** to BEGINNER level
3. **Create 10 questions** for each new set

**Example Structure**:
```json
{
  "subject": "Computer",
  "chapters": [
    {
      "chapterId": "comp_ch01",
      "chapterName": "Introduction to Computers",
      "levels": [
        {
          "level": "BEGINNER",
          "sets": [
            {
              "setNumber": 1,
              "questions": [...]  // Already exists
            },
            {
              "setNumber": 2,
              "questions": [...]  // ADD THIS
            }
          ]
        },
        {
          "level": "PRO",
          "sets": [
            {
              "setNumber": 3,
              "questions": [...]  // ADD THIS
            },
            {
              "setNumber": 4,
              "questions": [...]  // ADD THIS
            }
          ]
        }
      ]
    }
  ]
}
```

### Option B: Use Python Script to Generate

Create a Python script to duplicate and modify existing sets:

```python
import json
import os

def complete_subject_json(filename):
    with open(f'app/src/main/assets/json/{filename}', 'r') as f:
        data = json.load(f)
    
    for chapter in data['chapters']:
        levels = chapter['levels']
        
        # Ensure BEGINNER has 2 sets
        beginner = next((l for l in levels if l['level'] == 'BEGINNER'), None)
        if beginner and len(beginner['sets']) == 1:
            # Duplicate Set 1 as Set 2
            set2 = {
                'setNumber': 2,
                'questions': beginner['sets'][0]['questions']
            }
            beginner['sets'].append(set2)
        
        # Add PRO level if missing
        pro = next((l for l in levels if l['level'] == 'PRO'), None)
        if not pro:
            pro = {
                'level': 'PRO',
                'sets': [
                    {
                        'setNumber': 3,
                        'questions': beginner['sets'][0]['questions']
                    },
                    {
                        'setNumber': 4,
                        'questions': beginner['sets'][0]['questions']
                    }
                ]
            }
            levels.append(pro)
    
    with open(f'app/src/main/assets/json/{filename}', 'w') as f:
        json.dump(data, f, indent=2)

# Complete all subjects
subjects = ['english.json', 'computer.json', 'gk.json', 'evs.json', 'hindi.json', 'reasoning.json']
for subject in subjects:
    complete_subject_json(subject)
    print(f"Completed {subject}")
```

---

## What You Need to Do

### If You Have Complete JSON Files:
1. **Locate the complete JSON files**
2. **Copy them to** `app/src/main/assets/json/`
3. **Remove the temporary filter** from HomeViewModel.kt:
   ```kotlin
   // Remove this line:
   val complete = fresh.filter { it.sets.size == 4 }
   
   // Change back to:
   _chapters.value = fresh
   ```
4. **Deploy the app**

### If You Need to Generate Complete Sets:
1. **Choose Option A or B** above
2. **Generate the missing sets**
3. **Validate the JSON structure**
4. **Remove the temporary filter** from HomeViewModel.kt
5. **Deploy the app**

### If You Want to Keep the Temporary Filter:
1. **Keep the filter as is**
2. **Only Mathematics will be visible**
3. **Deploy with limited subjects**
4. **Complete other subjects later**

---

## Questions for You

1. **Do you have complete JSON files** with all 4 sets per chapter for all subjects?
2. **Where are they located** if they exist?
3. **Should I generate the missing sets** by duplicating existing ones?
4. **Or should we keep the temporary filter** and only show Mathematics?

Please clarify so I can proceed with the correct approach.

