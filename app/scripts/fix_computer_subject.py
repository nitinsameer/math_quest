#!/usr/bin/env python3
"""
Fix Computer subject by creating unique questions for each set.
Strategy: Use existing questions as base, create variations for different sets.
"""

import json
from pathlib import Path

# This will be a template - you'll need to manually create the variations
# or use AI assistance to generate them

def create_computer_questions():
    """
    Create unique question sets for Computer subject.
    Each chapter will have:
    - BEGINNER Level: Set 1 (easy), Set 2 (easy but different)
    - PRO Level: Set 3 (harder), Set 4 (harder but different)
    """
    
    # Load existing computer.json
    json_path = Path(__file__).parent.parent / 'src' / 'main' / 'assets' / 'json' / 'computer.json'
    
    with open(json_path, 'r', encoding='utf-8') as f:
        data = json.load(f)
    
    print("Current structure:")
    print(f"Subject: {data['subject']}")
    print(f"Chapters: {len(data['chapters'])}")
    
    for chapter in data['chapters']:
        print(f"\n{chapter['chapterName']}:")
        for level in chapter['levels']:
            print(f"  {level['level']}: {len(level['sets'])} sets")
            for s in level['sets']:
                print(f"    Set {s['setNumber']}: {len(s['questions'])} questions")

if __name__ == '__main__':
    create_computer_questions()
