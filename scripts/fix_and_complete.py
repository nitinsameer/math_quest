# -*- coding: utf-8 -*-
"""
Fix duplicates and add remaining chapters 14-21
"""
import json

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Remove duplicates (keep only first 13 unique chapters)
seen = set()
unique_chapters = []
for ch in data['chapters']:
    if ch['chapterId'] not in seen:
        seen.add(ch['chapterId'])
        unique_chapters.append(ch)

data['chapters'] = unique_chapters

print(f"Fixed! Now have {len(data['chapters'])} unique chapters")
print("Remaining to add: chapters 14-21 (8 chapters, 320 questions)")

# Save fixed version
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print("✓ Duplicates removed")
print("✓ File saved")
print("\nReady to add final 8 chapters!")
