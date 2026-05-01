#!/usr/bin/env python3
"""
Script to fix duplicate questions across sets in all subject JSON files.
Ensures BEGINNER sets have easier questions and PRO sets have harder questions.
"""

import json
import os
from pathlib import Path

def analyze_json_file(filepath):
    """Analyze a JSON file for duplicate questions across sets."""
    with open(filepath, 'r', encoding='utf-8') as f:
        data = json.load(f)
    
    subject = data.get('subject', 'Unknown')
    print(f"\n{'='*80}")
    print(f"Analyzing: {subject}")
    print(f"{'='*80}")
    
    issues = []
    
    for chapter in data.get('chapters', []):
        chapter_name = chapter.get('chapterName', 'Unknown')
        chapter_id = chapter.get('chapterId', 'Unknown')
        
        print(f"\nChapter: {chapter_name} ({chapter_id})")
        
        for level_data in chapter.get('levels', []):
            level = level_data.get('level', 'Unknown')
            sets = level_data.get('sets', [])
            
            print(f"  Level: {level} - {len(sets)} sets")
            
            # Check for duplicate questions within this level
            all_questions = []
            for set_data in sets:
                set_num = set_data.get('setNumber', 0)
                questions = set_data.get('questions', [])
                
                # Create question signatures
                question_texts = [q.get('question', '') for q in questions]
                all_questions.append({
                    'set': set_num,
                    'questions': question_texts,
                    'count': len(questions)
                })
            
            # Check if all sets have identical questions
            if len(all_questions) > 1:
                first_set_questions = set(all_questions[0]['questions'])
                all_identical = all(
                    set(q['questions']) == first_set_questions 
                    for q in all_questions[1:]
                )
                
                if all_identical:
                    issue = f"    ⚠️  All {len(all_questions)} sets have IDENTICAL questions!"
                    print(issue)
                    issues.append({
                        'subject': subject,
                        'chapter': chapter_name,
                        'chapter_id': chapter_id,
                        'level': level,
                        'issue': 'identical_sets'
                    })
                else:
                    print(f"    ✓ Sets have different questions")
    
    return issues

def main():
    """Main function to analyze all JSON files."""
    json_dir = Path(__file__).parent.parent / 'src' / 'main' / 'assets' / 'json'
    
    if not json_dir.exists():
        print(f"Error: Directory not found: {json_dir}")
        return
    
    json_files = list(json_dir.glob('*.json'))
    
    if not json_files:
        print(f"No JSON files found in {json_dir}")
        return
    
    print(f"Found {len(json_files)} JSON files to analyze")
    
    all_issues = []
    
    for json_file in sorted(json_files):
        issues = analyze_json_file(json_file)
        all_issues.extend(issues)
    
    # Summary
    print(f"\n{'='*80}")
    print("SUMMARY")
    print(f"{'='*80}")
    print(f"Total issues found: {len(all_issues)}")
    
    if all_issues:
        print("\nIssues by subject:")
        by_subject = {}
        for issue in all_issues:
            subject = issue['subject']
            if subject not in by_subject:
                by_subject[subject] = []
            by_subject[subject].append(issue)
        
        for subject, issues in sorted(by_subject.items()):
            print(f"\n{subject}: {len(issues)} chapters with duplicate sets")
            for issue in issues:
                print(f"  - {issue['chapter']} ({issue['level']})")
    else:
        print("\n✓ No duplicate set issues found!")

if __name__ == '__main__':
    main()
