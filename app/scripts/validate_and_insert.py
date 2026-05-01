#!/usr/bin/env python3
"""
Validation and insertion tool for generated questions.
Helps ensure quality and correct JSON structure.
"""

import json
import sys
from pathlib import Path
from typing import List, Dict, Any

class QuestionValidator:
    """Validates question structure and content."""
    
    def __init__(self):
        self.errors = []
        self.warnings = []
    
    def validate_question(self, question: Dict[str, Any], set_num: int, q_num: int) -> bool:
        """Validate a single question."""
        prefix = f"Set {set_num}, Q{q_num}"
        is_valid = True
        
        # Check required fields
        required_fields = ['question', 'correctAnswer', 'options', 'hints']
        for field in required_fields:
            if field not in question:
                self.errors.append(f"{prefix}: Missing required field '{field}'")
                is_valid = False
        
        if not is_valid:
            return False
        
        # Validate question text
        q_text = question['question']
        if not q_text or len(q_text.strip()) < 5:
            self.errors.append(f"{prefix}: Question text too short")
            is_valid = False
        
        if not q_text.endswith('?') and not any(q_text.endswith(p) for p in ['.', '!', '___']):
            self.warnings.append(f"{prefix}: Question should end with punctuation")
        
        # Validate options
        options = question['options']
        if not isinstance(options, list):
            self.errors.append(f"{prefix}: Options must be a list")
            is_valid = False
        elif len(options) != 4:
            self.errors.append(f"{prefix}: Must have exactly 4 options, found {len(options)}")
            is_valid = False
        else:
            # Check for empty options
            for i, opt in enumerate(options):
                if not opt or len(str(opt).strip()) == 0:
                    self.errors.append(f"{prefix}: Option {i+1} is empty")
                    is_valid = False
            
            # Check for duplicate options
            if len(options) != len(set(options)):
                self.warnings.append(f"{prefix}: Duplicate options found")
        
        # Validate correct answer
        correct = question['correctAnswer']
        if correct not in options:
            self.errors.append(f"{prefix}: Correct answer '{correct}' not in options")
            is_valid = False
        
        # Validate hints
        hints = question['hints']
        if not isinstance(hints, list):
            self.errors.append(f"{prefix}: Hints must be a list")
            is_valid = False
        elif len(hints) != 3:
            self.errors.append(f"{prefix}: Must have exactly 3 hints, found {len(hints)}")
            is_valid = False
        else:
            for i, hint in enumerate(hints):
                if not hint or len(str(hint).strip()) < 5:
                    self.errors.append(f"{prefix}: Hint {i+1} is too short or empty")
                    is_valid = False
        
        return is_valid
    
    def validate_set(self, questions: List[Dict], set_num: int) -> bool:
        """Validate a set of questions."""
        if len(questions) != 10:
            self.errors.append(f"Set {set_num}: Must have exactly 10 questions, found {len(questions)}")
            return False
        
        all_valid = True
        question_texts = []
        
        for i, question in enumerate(questions, 1):
            if not self.validate_question(question, set_num, i):
                all_valid = False
            
            # Check for duplicate questions within set
            q_text = question.get('question', '').lower().strip()
            if q_text in question_texts:
                self.warnings.append(f"Set {set_num}: Duplicate question detected")
            question_texts.append(q_text)
        
        return all_valid
    
    def check_uniqueness_across_sets(self, all_sets: List[List[Dict]]) -> None:
        """Check that questions are unique across all sets."""
        all_questions = []
        
        for set_num, questions in enumerate(all_sets, 1):
            for q in questions:
                q_text = q.get('question', '').lower().strip()
                if q_text in all_questions:
                    self.warnings.append(
                        f"Set {set_num}: Question appears in another set: '{q_text[:50]}...'"
                    )
                all_questions.append(q_text)
    
    def print_report(self) -> bool:
        """Print validation report."""
        print("\n" + "="*80)
        print("VALIDATION REPORT")
        print("="*80)
        
        if self.errors:
            print(f"\n❌ ERRORS ({len(self.errors)}):")
            for error in self.errors:
                print(f"  • {error}")
        
        if self.warnings:
            print(f"\n⚠️  WARNINGS ({len(self.warnings)}):")
            for warning in self.warnings:
                print(f"  • {warning}")
        
        if not self.errors and not self.warnings:
            print("\n✅ All validations passed!")
            return True
        elif not self.errors:
            print("\n✅ No errors found (warnings can be ignored)")
            return True
        else:
            print(f"\n❌ Found {len(self.errors)} errors that must be fixed")
            return False


def validate_json_file(filepath: Path) -> bool:
    """Validate an entire JSON file."""
    print(f"\nValidating: {filepath.name}")
    print("-" * 80)
    
    try:
        with open(filepath, 'r', encoding='utf-8') as f:
            data = json.load(f)
    except json.JSONDecodeError as e:
        print(f"❌ Invalid JSON: {e}")
        return False
    except Exception as e:
        print(f"❌ Error reading file: {e}")
        return False
    
    validator = QuestionValidator()
    
    for chapter in data.get('chapters', []):
        chapter_name = chapter.get('chapterName', 'Unknown')
        print(f"\nChapter: {chapter_name}")
        
        for level_data in chapter.get('levels', []):
            level = level_data.get('level', 'Unknown')
            sets = level_data.get('sets', [])
            
            print(f"  Level: {level}")
            
            all_sets_questions = []
            for set_data in sets:
                set_num = set_data.get('setNumber', 0)
                questions = set_data.get('questions', [])
                
                validator.validate_set(questions, set_num)
                all_sets_questions.append(questions)
            
            # Check uniqueness across sets in this level
            validator.check_uniqueness_across_sets(all_sets_questions)
    
    return validator.print_report()


def insert_questions_interactive():
    """Interactive mode to insert generated questions."""
    print("\n" + "="*80)
    print("INTERACTIVE QUESTION INSERTION")
    print("="*80)
    
    print("\nThis tool helps you insert AI-generated questions into JSON files.")
    print("\nSteps:")
    print("1. Generate questions using AI (see QUESTION_GENERATION_TOOLKIT.md)")
    print("2. Copy the JSON output from AI")
    print("3. Paste here when prompted")
    print("4. Tool will validate and show you where to insert")
    
    print("\n" + "-"*80)
    input("Press Enter to continue...")
    
    # Get subject
    subjects = {
        '1': 'computer.json',
        '2': 'english.json',
        '3': 'evs.json',
        '4': 'gk.json',
        '5': 'hindi.json',
        '6': 'math.json',
        '7': 'reasoning.json'
    }
    
    print("\nSelect subject:")
    for key, value in subjects.items():
        print(f"  {key}. {value}")
    
    choice = input("\nEnter number: ").strip()
    if choice not in subjects:
        print("Invalid choice")
        return
    
    json_file = subjects[choice]
    json_path = Path(__file__).parent.parent / 'src' / 'main' / 'assets' / 'json' / json_file
    
    if not json_path.exists():
        print(f"File not found: {json_path}")
        return
    
    # Load existing data
    with open(json_path, 'r', encoding='utf-8') as f:
        data = json.load(f)
    
    # Show chapters
    print(f"\nChapters in {json_file}:")
    for i, chapter in enumerate(data['chapters'], 1):
        print(f"  {i}. {chapter['chapterName']}")
    
    chapter_num = int(input("\nEnter chapter number: ").strip()) - 1
    if chapter_num < 0 or chapter_num >= len(data['chapters']):
        print("Invalid chapter number")
        return
    
    chapter = data['chapters'][chapter_num]
    
    # Show levels
    print(f"\nLevels in {chapter['chapterName']}:")
    for i, level in enumerate(chapter['levels'], 1):
        print(f"  {i}. {level['level']}")
    
    level_num = int(input("\nEnter level number: ").strip()) - 1
    if level_num < 0 or level_num >= len(chapter['levels']):
        print("Invalid level number")
        return
    
    level = chapter['levels'][level_num]
    
    # Show sets
    print(f"\nSets in {level['level']}:")
    for i, s in enumerate(level['sets'], 1):
        print(f"  {i}. Set {s['setNumber']} ({len(s['questions'])} questions)")
    
    set_num = int(input("\nEnter set number to replace: ").strip()) - 1
    if set_num < 0 or set_num >= len(level['sets']):
        print("Invalid set number")
        return
    
    # Get new questions
    print("\nPaste the JSON array of 10 questions (then press Enter twice):")
    print("Format: [{question1}, {question2}, ...]")
    print()
    
    lines = []
    while True:
        line = input()
        if not line and lines:
            break
        lines.append(line)
    
    questions_json = '\n'.join(lines)
    
    try:
        new_questions = json.loads(questions_json)
    except json.JSONDecodeError as e:
        print(f"\n❌ Invalid JSON: {e}")
        return
    
    # Validate
    validator = QuestionValidator()
    if not validator.validate_set(new_questions, set_num + 1):
        validator.print_report()
        print("\n❌ Validation failed. Please fix errors and try again.")
        return
    
    # Confirm
    print("\n" + "="*80)
    print("READY TO INSERT")
    print("="*80)
    print(f"File: {json_file}")
    print(f"Chapter: {chapter['chapterName']}")
    print(f"Level: {level['level']}")
    print(f"Set: {set_num + 1}")
    print(f"Questions: {len(new_questions)}")
    
    confirm = input("\nProceed with insertion? (yes/no): ").strip().lower()
    if confirm != 'yes':
        print("Cancelled")
        return
    
    # Insert
    level['sets'][set_num]['questions'] = new_questions
    
    # Save
    backup_path = json_path.with_suffix('.json.backup')
    print(f"\nCreating backup: {backup_path.name}")
    with open(backup_path, 'w', encoding='utf-8') as f:
        json.dump(data, f, indent=2, ensure_ascii=False)
    
    print(f"Saving updated file: {json_path.name}")
    with open(json_path, 'w', encoding='utf-8') as f:
        json.dump(data, f, indent=2, ensure_ascii=False)
    
    print("\n✅ Questions inserted successfully!")
    print(f"Backup saved to: {backup_path}")


def main():
    """Main entry point."""
    if len(sys.argv) > 1:
        # Validate mode
        json_path = Path(sys.argv[1])
        if not json_path.exists():
            print(f"File not found: {json_path}")
            sys.exit(1)
        
        success = validate_json_file(json_path)
        sys.exit(0 if success else 1)
    else:
        # Interactive mode
        print("\nQuestion Validation & Insertion Tool")
        print("="*80)
        print("\nModes:")
        print("1. Validate existing JSON file")
        print("2. Insert new questions interactively")
        
        choice = input("\nSelect mode (1 or 2): ").strip()
        
        if choice == '1':
            json_dir = Path(__file__).parent.parent / 'src' / 'main' / 'assets' / 'json'
            json_files = list(json_dir.glob('*.json'))
            
            print("\nAvailable files:")
            for i, f in enumerate(json_files, 1):
                print(f"  {i}. {f.name}")
            
            file_num = int(input("\nEnter file number: ").strip()) - 1
            if 0 <= file_num < len(json_files):
                validate_json_file(json_files[file_num])
            else:
                print("Invalid file number")
        
        elif choice == '2':
            insert_questions_interactive()
        
        else:
            print("Invalid choice")


if __name__ == '__main__':
    main()
