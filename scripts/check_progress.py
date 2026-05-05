import json

with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

print(f"Total chapters: {len(data['chapters'])}")
for i, ch in enumerate(data['chapters'], 1):
    print(f"{i}. {ch['chapterName']}")
