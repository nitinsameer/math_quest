# Guide to Fixing Duplicate Question Sets

## Problem
All sets within the same difficulty level have identical questions, and BEGINNER/PRO levels aren't properly differentiated.

## Solution Strategy

### Difficulty Level Guidelines

#### BEGINNER Level (Sets 1 & 2)
- **Simple, direct questions**
- **Single-step thinking**
- **Common, everyday examples**
- **Clear, obvious answers**
- **Basic vocabulary**

Example:
- ❌ "What protocol does HTTP use for secure communication?"
- ✅ "What is a computer?"

#### PRO Level (Sets 3 & 4)
- **More complex questions**
- **Multi-step thinking**
- **Technical details**
- **Requires deeper understanding**
- **Advanced vocabulary**

Example:
- ❌ "What is a computer?"
- ✅ "Which part of the computer processes all instructions?"

### Creating Unique Sets

#### Within Same Level (Set 1 vs Set 2)
Keep difficulty same, but vary:
1. **Question phrasing**
2. **Examples used**
3. **Focus/angle of question**
4. **Order of topics**

#### Example: BEGINNER Set 1 vs Set 2

**Set 1, Question 1:**
```json
{
  "question": "What is a computer?",
  "correctAnswer": "Electronic machine",
  "options": ["Electronic machine", "Toy", "Book", "Pen"]
}
```

**Set 2, Question 1:**
```json
{
  "question": "A computer is a type of ___?",
  "correctAnswer": "Electronic device",
  "options": ["Electronic device", "Furniture", "Clothing", "Food"]
}
```

### Question Variation Techniques

#### 1. Rephrase the Question
- "What is X?" → "X is a type of ___?"
- "Which device does Y?" → "What does device X do?"
- "Who invented X?" → "X was invented by ___?"

#### 2. Change Examples
- "Keyboard, Mouse, Scanner" → "Webcam, Microphone, Joystick"
- "Monitor, Printer, Speaker" → "Projector, Headphones, Display"

#### 3. Change Focus
- "What is input device?" → "Which of these is NOT an input device?"
- "Name an output device" → "What type of device is a printer?"

#### 4. Different Aspects
- "What does CPU stand for?" → "What is the brain of computer?"
- "What is RAM?" → "Which memory is temporary?"

## Step-by-Step Process

### For Each Chapter:

1. **Identify Core Concepts** (10 main topics)
2. **Create Question Pool** (20-40 questions covering all concepts)
3. **Distribute Questions:**
   - BEGINNER Set 1: 10 easiest questions
   - BEGINNER Set 2: 10 easy questions (different from Set 1)
   - PRO Set 3: 10 harder questions
   - PRO Set 4: 10 hard questions (different from Set 3)

### Quality Checklist:
- [ ] No duplicate questions across all 4 sets
- [ ] BEGINNER questions are simpler than PRO
- [ ] Each set tests all major concepts
- [ ] All options are plausible
- [ ] Hints are progressive (vague → specific → answer)
- [ ] Age-appropriate language (Grade 2)
- [ ] Correct grammar and spelling

## Tools & Resources

### Use Mathematics JSON as Reference
The `math.json` file has properly differentiated questions. Study it for patterns.

### Question Generation Prompts (for AI assistance)
```
Create 10 BEGINNER level questions about [TOPIC] for Grade 2 students.
Questions should be simple, direct, and use everyday language.
Format: Multiple choice with 4 options and 3 progressive hints.
```

```
Create 10 PRO level questions about [TOPIC] for Grade 2 students.
Questions should be more challenging, requiring deeper understanding.
Format: Multiple choice with 4 options and 3 progressive hints.
```

## Estimated Time

### Per Chapter:
- Research/Planning: 15 minutes
- Create question pool: 30 minutes
- Write 40 unique questions: 2 hours
- Review and refine: 30 minutes
- **Total: ~3-3.5 hours per chapter**

### Per Subject:
- Computer (8 chapters): ~24-28 hours
- English (13 chapters): ~39-45 hours
- GK (15 chapters): ~45-52 hours
- Reasoning (7 chapters): ~21-24 hours
- Hindi (13 chapters): ~39-45 hours
- EVS (19 chapters): ~57-66 hours

### Total Project:
- **~225-260 hours** (6-7 weeks full-time)
- **OR ~2-3 months part-time**

## Recommendation

Start with **Computer subject** (smallest, most manageable):
1. Fix one chapter completely as proof of concept
2. Review and refine the approach
3. Apply to remaining 7 chapters
4. Move to next subject

This iterative approach ensures quality and allows for process improvements.
