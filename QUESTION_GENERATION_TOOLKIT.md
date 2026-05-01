# Question Generation Toolkit

## Complete System for Fixing Duplicate Questions

This toolkit provides everything you need to generate unique, differentiated questions for all subjects using AI assistance (ChatGPT, Claude, etc.).

---

## 📋 Quick Start Guide

### Step 1: Choose a Chapter
Pick any chapter from the duplicate sets report (see DUPLICATE_SETS_REPORT.md)

### Step 2: Use the AI Prompt Template
Copy the appropriate prompt from Section 3 below

### Step 3: Generate Questions
Paste into your AI tool (ChatGPT, Claude, etc.)

### Step 4: Validate & Insert
Use the validation checklist and insert into JSON

---

## 1️⃣ DIFFICULTY LEVEL DEFINITIONS

### BEGINNER Level (Sets 1 & 2)
**Target:** Grade 2 students, first exposure to topic

**Characteristics:**
- ✅ Simple, direct questions
- ✅ One-step thinking required
- ✅ Common, everyday vocabulary
- ✅ Obvious, clear-cut answers
- ✅ Familiar examples (home, school, daily life)
- ✅ "What is...?" "Which is...?" type questions

**Example Questions:**
```
❌ TOO HARD: "What protocol does HTTP use for secure data transmission?"
✅ JUST RIGHT: "What is a computer?"
✅ JUST RIGHT: "Which device do we use to type?"
```

### PRO Level (Sets 3 & 4)
**Target:** Grade 2 students with good understanding of basics

**Characteristics:**
- ✅ More complex questions
- ✅ Two-step thinking or connections
- ✅ Technical vocabulary (but age-appropriate)
- ✅ Requires understanding, not just memorization
- ✅ Application of concepts
- ✅ "Why...?" "How...?" "What happens if...?" questions

**Example Questions:**
```
❌ TOO EASY: "What is a computer?"
✅ JUST RIGHT: "What is the brain of the computer called?"
✅ JUST RIGHT: "Which device stores data permanently?"
✅ JUST RIGHT: "What happens when you press the power button?"
```

---

## 2️⃣ QUESTION STRUCTURE TEMPLATE

### Standard Format:
```json
{
  "question": "[Clear, age-appropriate question]",
  "correctAnswer": "[Exact correct answer]",
  "options": [
    "[Correct answer]",
    "[Plausible wrong answer 1]",
    "[Plausible wrong answer 2]",
    "[Plausible wrong answer 3]"
  ],
  "hints": [
    "[Hint 1: Vague clue about the topic]",
    "[Hint 2: More specific clue]",
    "[Hint 3: Almost gives away the answer]"
  ]
}
```

### Hints Guidelines:
- **Hint 1:** General topic/category clue
- **Hint 2:** Narrows down to specific concept
- **Hint 3:** "The answer is [correct answer]"

### Example:
```json
{
  "question": "What is the brain of the computer?",
  "correctAnswer": "CPU",
  "options": ["CPU", "Monitor", "Keyboard", "Mouse"],
  "hints": [
    "This part processes all instructions.",
    "It stands for Central Processing Unit.",
    "The answer is CPU."
  ]
}
```

---

## 3️⃣ AI PROMPT TEMPLATES

### 🔵 Template A: BEGINNER Set Generation

```
I need you to create 10 unique multiple-choice questions for Grade 2 students (7-8 years old).

TOPIC: [Chapter Name - e.g., "Introduction to Computers"]
DIFFICULTY: BEGINNER (very simple, first exposure to topic)
SET NUMBER: [1 or 2]

REQUIREMENTS:
1. Questions must be simple and direct
2. Use everyday vocabulary a 7-year-old understands
3. Each question should have 4 options (1 correct, 3 plausible wrong)
4. Include 3 progressive hints per question
5. Cover these concepts: [list 10 key concepts from the chapter]
6. Make sure questions are DIFFERENT from these existing questions: [paste existing Set 1 or Set 2 questions if generating the other set]

FORMAT (JSON):
{
  "question": "...",
  "correctAnswer": "...",
  "options": ["...", "...", "...", "..."],
  "hints": ["...", "...", "..."]
}

EXAMPLE OF GOOD BEGINNER QUESTION:
{
  "question": "What is a computer?",
  "correctAnswer": "Electronic machine",
  "options": ["Electronic machine", "Toy", "Book", "Pen"],
  "hints": [
    "A computer is an electronic device.",
    "It processes data and gives results.",
    "The answer is Electronic machine."
  ]
}

Please generate 10 questions following this format.
```

### 🔴 Template B: PRO Set Generation

```
I need you to create 10 unique multiple-choice questions for Grade 2 students (7-8 years old).

TOPIC: [Chapter Name - e.g., "Introduction to Computers"]
DIFFICULTY: PRO (more challenging, requires understanding)
SET NUMBER: [3 or 4]

REQUIREMENTS:
1. Questions should be more challenging than BEGINNER level
2. Require understanding and application, not just memorization
3. Use more technical vocabulary (but still age-appropriate)
4. Each question should have 4 options (1 correct, 3 plausible wrong)
5. Include 3 progressive hints per question
6. Cover these concepts: [list 10 key concepts from the chapter]
7. Make sure questions are DIFFERENT from these existing questions: [paste existing Set 3 or Set 4 questions if generating the other set]

FORMAT (JSON):
{
  "question": "...",
  "correctAnswer": "...",
  "options": ["...", "...", "...", "..."],
  "hints": ["...", "...", "..."]
}

EXAMPLE OF GOOD PRO QUESTION:
{
  "question": "What is the brain of the computer?",
  "correctAnswer": "CPU",
  "options": ["CPU", "Monitor", "Keyboard", "Mouse"],
  "hints": [
    "This part processes all instructions.",
    "It stands for Central Processing Unit.",
    "The answer is CPU."
  ]
}

Please generate 10 questions following this format.
```

### 🟢 Template C: Variation Generator (When You Have One Set)

```
I have 10 questions for a quiz. I need you to create 10 NEW questions on the same topics but with DIFFERENT phrasing, examples, and angles.

KEEP THE SAME:
- Difficulty level
- Topics covered
- Age appropriateness (Grade 2)

CHANGE:
- Question phrasing
- Examples used
- Specific focus/angle
- Options (different wrong answers)

EXISTING QUESTIONS:
[Paste the 10 questions from Set 1]

Please create 10 completely different questions covering the same concepts.
```

---

## 4️⃣ SUBJECT-SPECIFIC CONCEPT LISTS

### Computer Science Chapters

#### Chapter 1: Introduction to Computers
**Key Concepts (10):**
1. Definition of computer
2. Father of computers (Charles Babbage)
3. What computers do (process data)
4. Input devices (keyboard, mouse, scanner)
5. Output devices (monitor, printer, speaker)
6. CPU as brain of computer
7. CPU full form
8. Storage devices (hard disk)
9. Hardware definition
10. Software definition

#### Chapter 2: Parts of Computer
**Key Concepts (10):**
1. Monitor function
2. CPU full form and function
3. RAM (temporary storage)
4. RAM full form
5. Keyboard function
6. Mouse function
7. Printer function
8. Motherboard
9. ROM full form
10. Pen drive (portable storage)

#### Chapter 3: Uses of Computer
**Key Concepts (10):**
1. Computers in schools
2. Computers in hospitals
3. Computers in banks
4. Computers in offices
5. Computers for entertainment
6. Computers for communication
7. Computers for learning
8. Computers for drawing/painting
9. Computers for calculations
10. Computers in daily life

#### Chapter 4: Keyboard and its Keys
**Key Concepts (10):**
1. Keyboard definition
2. Alphabet keys
3. Number keys
4. Enter key function
5. Space bar function
6. Backspace key function
7. Shift key function
8. Caps Lock key function
9. Arrow keys function
10. Function keys

#### Chapter 5: Computer Mouse
**Key Concepts (10):**
1. Mouse definition
2. Left button function
3. Right button function
4. Scroll wheel function
5. Pointer/cursor
6. Single click
7. Double click
8. Drag and drop
9. Types of mouse (wired/wireless)
10. Mouse pad

#### Chapter 6: Starting and Shutting Down
**Key Concepts (10):**
1. Power button location
2. Starting computer steps
3. Login screen
4. Desktop
5. Shutting down properly
6. Restart function
7. Sleep mode
8. Why proper shutdown is important
9. Start menu
10. Icons on desktop

#### Chapter 7: Introduction to MS-Paint
**Key Concepts (10):**
1. MS-Paint definition
2. Opening MS-Paint
3. Drawing tools
4. Pencil tool
5. Brush tool
6. Eraser tool
7. Color palette
8. Fill tool
9. Shapes (rectangle, circle, line)
10. Saving a drawing

#### Chapter 8: Latest Developments in IT
**Key Concepts (10):**
1. Smartphones
2. Tablets
3. Internet
4. Email
5. Video calls
6. Online learning
7. Digital cameras
8. Smart TVs
9. Robots
10. Touch screens

### English Grammar Chapters

#### Chapter 1: Sentences
**Key Concepts (10):**
1. What is a sentence
2. Capital letter at start
3. Full stop at end
4. Telling sentences
5. Asking sentences (questions)
6. Exclamatory sentences
7. Command sentences
8. Subject in sentence
9. Predicate in sentence
10. Complete vs incomplete sentences

#### Chapter 2: Nouns
**Key Concepts (10):**
1. What is a noun
2. Naming words
3. Person nouns
4. Place nouns
5. Thing nouns
6. Animal nouns
7. Common nouns
8. Proper nouns (names)
9. Singular nouns
10. Plural nouns

#### Chapter 3: Articles
**Key Concepts (10):**
1. What are articles
2. 'A' usage
3. 'An' usage
4. 'The' usage
5. A before consonants
6. An before vowels
7. The for specific things
8. Articles with singular nouns
9. No article with plural
10. Common mistakes

[Continue for all chapters...]

---

## 5️⃣ VALIDATION CHECKLIST

Before inserting questions into JSON, verify:

### Content Quality:
- [ ] Question is clear and unambiguous
- [ ] Correct answer is definitely correct
- [ ] Wrong answers are plausible but clearly wrong
- [ ] No spelling or grammar errors
- [ ] Age-appropriate vocabulary (Grade 2)
- [ ] Tests the intended concept

### Difficulty Appropriateness:
- [ ] BEGINNER: Simple, direct, one-step thinking
- [ ] PRO: More complex, requires understanding
- [ ] Matches the difficulty of other questions in same set

### Uniqueness:
- [ ] Different from all other questions in all 4 sets
- [ ] Not just a rephrased version of existing question
- [ ] Uses different examples/context

### Hints Quality:
- [ ] Hint 1: General/vague clue
- [ ] Hint 2: More specific clue
- [ ] Hint 3: Almost reveals answer or states it directly
- [ ] Hints are helpful and progressive

### Technical Format:
- [ ] Valid JSON syntax
- [ ] Exactly 4 options
- [ ] Exactly 3 hints
- [ ] Correct answer appears in options array
- [ ] correctAnswer matches one option exactly

---

## 6️⃣ WORKFLOW EXAMPLE

### Example: Fixing Computer Chapter 1

**Step 1: Identify Current State**
- Chapter: Introduction to Computers
- Issue: All 4 sets have identical questions
- Need: 40 unique questions (10 per set)

**Step 2: Generate BEGINNER Set 1**
```
Use Template A with:
- TOPIC: "Introduction to Computers"
- SET NUMBER: 1
- CONCEPTS: [list from Section 4]
```

**Step 3: Generate BEGINNER Set 2**
```
Use Template A with:
- TOPIC: "Introduction to Computers"  
- SET NUMBER: 2
- CONCEPTS: [same list]
- DIFFERENT FROM: [paste Set 1 questions]
```

**Step 4: Generate PRO Set 3**
```
Use Template B with:
- TOPIC: "Introduction to Computers"
- SET NUMBER: 3
- CONCEPTS: [same list, but harder questions]
```

**Step 5: Generate PRO Set 4**
```
Use Template B with:
- TOPIC: "Introduction to Computers"
- SET NUMBER: 4
- CONCEPTS: [same list]
- DIFFERENT FROM: [paste Set 3 questions]
```

**Step 6: Validate All Questions**
Use checklist from Section 5

**Step 7: Insert into JSON**
Replace the duplicate questions in computer.json

---

## 7️⃣ BATCH PROCESSING TIPS

### For Maximum Efficiency:

1. **Do one subject at a time** (don't jump between subjects)

2. **Generate in batches:**
   - Generate all BEGINNER Set 1 questions for all chapters
   - Then all BEGINNER Set 2 questions
   - Then all PRO Set 3 questions
   - Finally all PRO Set 4 questions

3. **Use AI conversation memory:**
   - Keep the same chat session for a whole subject
   - AI will maintain consistency in style and difficulty

4. **Review in batches:**
   - Generate 5-10 sets
   - Review them all at once
   - Make corrections
   - Continue

5. **Track progress:**
   - Use the checklist below

---

## 8️⃣ PROGRESS TRACKER

### Computer (8 chapters, 32 sets, 320 questions)
- [ ] Ch1: Introduction to Computers (4 sets)
- [ ] Ch2: Parts of Computer (4 sets)
- [ ] Ch3: Uses of Computer (4 sets)
- [ ] Ch4: Keyboard and its Keys (4 sets)
- [ ] Ch5: Computer Mouse (4 sets)
- [ ] Ch6: Starting and Shutting Down (4 sets)
- [ ] Ch7: Introduction to MS-Paint (4 sets)
- [ ] Ch8: Latest Developments in IT (4 sets)

### English Grammar (13 chapters, 52 sets, 520 questions)
- [ ] Ch1: Sentences (4 sets)
- [ ] Ch2: Nouns (4 sets)
- [ ] Ch3: Articles (4 sets)
- [ ] Ch4: Pronouns (4 sets)
- [ ] Ch5: Adjectives (4 sets)
- [ ] Ch6: Verbs (4 sets)
- [ ] Ch7: Adverbs (4 sets)
- [ ] Ch8: Prepositions (4 sets)
- [ ] Ch9: Conjunctions (4 sets)
- [ ] Ch10: Punctuations (4 sets)
- [ ] Ch11: Vocabulary (4 sets)
- [ ] Ch12: Composition (4 sets)
- [ ] Ch13: Comprehension (4 sets)

### General Knowledge (15 chapters, 60 sets, 600 questions)
- [ ] Ch1: I Love My India (4 sets)
- [ ] Ch2: Famous Indian Monuments (4 sets)
- [ ] Ch3: Independence Day (4 sets)
- [ ] Ch4: Something Missing (4 sets)
- [ ] Ch5: Good Neighbours (4 sets)
- [ ] Ch6: Guess My Name (4 sets)
- [ ] Ch7: Land Animals (4 sets)
- [ ] Ch8: Plants That Help Us (4 sets)
- [ ] Ch9: A Bright Smile (4 sets)
- [ ] Ch10: I Love My Bicycle (4 sets)
- [ ] Ch11: Good Habits (4 sets)
- [ ] Ch12: Superfoods (4 sets)
- [ ] Ch13: Water Animals (4 sets)
- [ ] Ch14: Being Happy (4 sets)
- [ ] Ch15: Animated Movies (4 sets)

### Logical Reasoning (7 chapters, 28 sets, 280 questions)
- [ ] Ch1: Patterns and Sequences (4 sets)
- [ ] Ch2: Analogies (4 sets)
- [ ] Ch3: Classification (4 sets)
- [ ] Ch4: Coding-Decoding (4 sets)
- [ ] Ch5: Direction Sense (4 sets)
- [ ] Ch6: Blood Relations (4 sets)
- [ ] Ch7: Puzzles (4 sets)

### Hindi Grammar (13 chapters, 52 sets, 520 questions)
- [ ] Ch1: भाषा (Language) (4 sets)
- [ ] Ch2: मात्राएँ (Signs of Vowels) (4 sets)
- [ ] Ch3: संज्ञा (Noun) (4 sets)
- [ ] Ch4: लिंग (Gender) (4 sets)
- [ ] Ch5: वचन (Number) (4 sets)
- [ ] Ch6: सर्वनाम (Pronoun) (4 sets)
- [ ] Ch7: विशेषण (Adjective) (4 sets)
- [ ] Ch8: क्रिया (Verb) (4 sets)
- [ ] Ch9: विलोम शब्द (Antonyms) (4 sets)
- [ ] Ch10: अनेक शब्दों के लिए एक शब्द (4 sets)
- [ ] Ch11: समान अर्थ वाले शब्द (Synonyms) (4 sets)
- [ ] Ch12: दिन और महीने (Days and Months) (4 sets)
- [ ] Ch13: निबंध-लेखन (Essay Writing) (4 sets)

### Environmental Studies (19 chapters, 76 sets, 760 questions)
- [ ] Ch4: About Me (4 sets)
- [ ] Ch5: My Family (4 sets)
- [ ] Ch6: Fun With The Family (4 sets)
- [ ] Ch7: Growing Up (4 sets)
- [ ] Ch8: How Our Body Works (4 sets)
- [ ] Ch9: Food We Eat (4 sets)
- [ ] Ch10: We All Need Water (4 sets)
- [ ] Ch11: Houses We Live In (4 sets)
- [ ] Ch12: Sweet Home (4 sets)
- [ ] Ch13: People At Work (4 sets)
- [ ] Ch14: Our Festivals (4 sets)
- [ ] Ch15: Good Food Habits (4 sets)
- [ ] Ch16: Safety Habits (4 sets)
- [ ] Ch17: Seasons (4 sets)
- [ ] Ch18: The Clothes We Wear (4 sets)
- [ ] Ch19: Story Of Cloth-making (4 sets)
- [ ] Ch20: Means Of Transport (4 sets)
- [ ] Ch21: Locating A Place (4 sets)
- [ ] Ch22: Our Earth (4 sets)

---

## 9️⃣ ESTIMATED TIME

### Per Chapter: ~45-60 minutes
- Generate Set 1: 10 min
- Generate Set 2: 10 min
- Generate Set 3: 10 min
- Generate Set 4: 10 min
- Review & validate: 15 min
- Insert into JSON: 5 min

### Per Subject:
- **Computer:** 8 chapters × 1 hour = **8 hours**
- **English:** 13 chapters × 1 hour = **13 hours**
- **GK:** 15 chapters × 1 hour = **15 hours**
- **Reasoning:** 7 chapters × 1 hour = **7 hours**
- **Hindi:** 13 chapters × 1 hour = **13 hours**
- **EVS:** 19 chapters × 1 hour = **19 hours**

### **Total: ~75 hours** (about 2 weeks part-time or 1.5 weeks full-time)

---

## 🔟 TROUBLESHOOTING

### Issue: AI generates questions that are too hard
**Solution:** Add to prompt: "Remember, these are for 7-8 year old children. Use very simple language."

### Issue: AI generates duplicate questions
**Solution:** Always paste existing questions and explicitly say "Make sure these are COMPLETELY DIFFERENT"

### Issue: Wrong answers are too obviously wrong
**Solution:** Add to prompt: "Make wrong answers plausible - they should seem correct at first glance"

### Issue: Hints give away answer too quickly
**Solution:** Add to prompt: "Hint 1 should be vague, Hint 2 more specific, only Hint 3 should reveal the answer"

### Issue: Questions don't match difficulty level
**Solution:** Show AI examples of good BEGINNER vs PRO questions from math.json

---

## ✅ FINAL CHECKLIST

Before considering a subject "complete":

- [ ] All chapters have 4 unique sets
- [ ] BEGINNER sets are noticeably easier than PRO sets
- [ ] No duplicate questions across any sets
- [ ] All questions validated using checklist
- [ ] JSON syntax is valid (test with JSON validator)
- [ ] Spot-check 5-10 random questions for quality
- [ ] Test in app to ensure they load correctly

---

## 📞 SUPPORT

If you encounter issues:
1. Check the validation checklist
2. Review the examples in math.json
3. Adjust AI prompts based on troubleshooting section
4. Test small batches before doing entire subjects

Good luck! With this system, you should be able to complete all subjects efficiently while maintaining high quality.
