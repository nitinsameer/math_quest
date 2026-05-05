#!/usr/bin/env python3
"""
Validation script for reasoning-nw.json
Checks for:
1. JSON syntax errors
2. Missing required fields
3. Duplicate chapter IDs
4. Duplicate question text
5. Consistent structure
"""

import json
import sys
from collections import defaultdict

def validate_reasoning_json(filepath):
    """Validate the reasoning JSON file"""
    
    print("=" * 80)
    print("REASONING-NW.JSON VALIDATION REPORT")
    print("=" * 80)
    print()
    
    errors = []
    warnings = []
    
    # Try to load JSON
    try:
        with open(filepath, 'r', encoding='utf-8') as f:
            data = json.load(f)
        print("✅ JSON syntax is VALID")
    except json.JSONDecodeError as e:
        print(f"❌ JSON SYNTAX ERROR: {e}")
        print(f"   Line {e.lineno}, Column {e.colno}")
        print(f"   Position: {e.pos}")
        errors.append(f"JSON syntax error at line {e.lineno}")
        return errors, warnings
    except Exception as e:
        print(f"❌ ERROR reading file: {e}")
        errors.append(str(e))
        return errors, warnings
    
    print()
    
    # Check root structure
    if 'subject' not in data:
        errors.append("Missing 'subject' field at root level")
    else:
        print(f"📚 Subject: {data['subject']}")
    
    if 'chapters' not in data:
        errors.append("Missing 'chapters' array at root level")
        return errors, warnings
    
    chapters = data['chapters']
    print(f"📖 Total Chapters: {len(chapters)}")
    print()
    
    # Track chapter IDs and numbers
    chapter_ids = set()
    chapter_numbers = set()
    duplicate_questions = defaultdict(list)
    
    # Required fields for chapters
    required_chapter_fields = ['chapterId', 'chapterName', 'chapterNumber', 'icon', 'subtitle', 'colorHex', 'backgroundColorHex', 'levels']
    
    # Validate each chapter
    for idx, chapter in enumerate(chapters, 1):
        chapter_id = chapter.get('chapterId', f'UNKNOWN_{idx}')
        chapter_name = chapter.get('chapterName', 'UNKNOWN')
        
        print(f"Chapter {idx}: {chapter_name} ({chapter_id})")
        print("-" * 80)
        
        # Check required fields
        missing_fields = [field for field in required_chapter_fields if field not in chapter]
        if missing_fields:
            error_msg = f"Chapter '{chapter_name}' missing fields: {', '.join(missing_fields)}"
            errors.append(error_msg)
            print(f"  ❌ {error_msg}")
        
        # Check for duplicate chapter IDs
        if chapter_id in chapter_ids:
            error_msg = f"Duplicate chapter ID: {chapter_id}"
            errors.append(error_msg)
            print(f"  ❌ {error_msg}")
        else:
            chapter_ids.add(chapter_id)
        
        # Check for duplicate chapter numbers
        chapter_num = chapter.get('chapterNumber')
        if chapter_num in chapter_numbers:
            warning_msg = f"Duplicate chapter number: {chapter_num}"
            warnings.append(warning_msg)
            print(f"  ⚠️  {warning_msg}")
        else:
            chapter_numbers.add(chapter_num)
        
        # Validate levels
        if 'levels' not in chapter:
            continue
        
        levels = chapter['levels']
        print(f"  Levels: {len(levels)}")
        
        total_questions = 0
        for level in levels:
            level_name = level.get('level', 'UNKNOWN')
            sets = level.get('sets', [])
            
            for set_data in sets:
                set_num = set_data.get('setNumber', '?')
                questions = set_data.get('questions', [])
                total_questions += len(questions)
                
                # Check each question
                for q_idx, question in enumerate(questions, 1):
                    # Check required question fields
                    required_q_fields = ['question', 'correctAnswer', 'options', 'hints']
                    missing_q_fields = [field for field in required_q_fields if field not in question]
                    
                    if missing_q_fields:
                        error_msg = f"Question {q_idx} in Set {set_num} ({level_name}) missing: {', '.join(missing_q_fields)}"
                        errors.append(error_msg)
                    
                    # Check for duplicate questions
                    q_text = question.get('question', '')
                    if q_text:
                        duplicate_questions[q_text].append(f"{chapter_name} - {level_name} - Set {set_num}")
                    
                    # Validate options
                    options = question.get('options', [])
                    correct_answer = question.get('correctAnswer', '')
                    
                    if correct_answer and correct_answer not in options:
                        error_msg = f"Correct answer '{correct_answer}' not in options for question: {q_text[:50]}..."
                        errors.append(error_msg)
                    
                    if len(options) != 4:
                        warning_msg = f"Question has {len(options)} options (expected 4): {q_text[:50]}..."
                        warnings.append(warning_msg)
                    
                    # Validate hints
                    hints = question.get('hints', [])
                    if len(hints) != 3:
                        warning_msg = f"Question has {len(hints)} hints (expected 3): {q_text[:50]}..."
                        warnings.append(warning_msg)
        
        print(f"  Total Questions: {total_questions}")
        print()
    
    # Check for duplicate questions across chapters
    print()
    print("=" * 80)
    print("DUPLICATE QUESTIONS CHECK")
    print("=" * 80)
    duplicates_found = False
    for q_text, locations in duplicate_questions.items():
        if len(locations) > 1:
            duplicates_found = True
            warning_msg = f"Duplicate question found in {len(locations)} places: '{q_text[:60]}...'"
            warnings.append(warning_msg)
            print(f"⚠️  {warning_msg}")
            for loc in locations:
                print(f"    - {loc}")
    
    if not duplicates_found:
        print("✅ No duplicate questions found")
    
    print()
    print("=" * 80)
    print("VALIDATION SUMMARY")
    print("=" * 80)
    print(f"Total Chapters: {len(chapters)}")
    print(f"Errors: {len(errors)}")
    print(f"Warnings: {len(warnings)}")
    print()
    
    if errors:
        print("❌ ERRORS FOUND:")
        for error in errors[:10]:  # Show first 10 errors
            print(f"  - {error}")
        if len(errors) > 10:
            print(f"  ... and {len(errors) - 10} more errors")
    else:
        print("✅ NO ERRORS FOUND")
    
    print()
    
    if warnings:
        print("⚠️  WARNINGS:")
        for warning in warnings[:10]:  # Show first 10 warnings
            print(f"  - {warning}")
        if len(warnings) > 10:
            print(f"  ... and {len(warnings) - 10} more warnings")
    else:
        print("✅ NO WARNINGS")
    
    print()
    print("=" * 80)
    
    return errors, warnings

if __name__ == "__main__":
    filepath = "app/src/main/assets/json/reasoning-nw.json"
    errors, warnings = validate_reasoning_json(filepath)
    
    # Exit with error code if errors found
    sys.exit(1 if errors else 0)
