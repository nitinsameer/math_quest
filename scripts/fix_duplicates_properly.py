import json

with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

print("Current chapters:")
for i, ch in enumerate(data['chapters'], 1):
    print(f"{i}. {ch['chapterName']} (ID: {ch['chapterId']}, Num: {ch['chapterNumber']})")

# Keep only chapters with chapterNumber 1-13
data['chapters'] = [ch for ch in data['chapters'] if ch['chapterNumber'] <= 13]

# Remove duplicates by chapterNumber
seen_numbers = set()
unique = []
for ch in data['chapters']:
    if ch['chapterNumber'] not in seen_numbers:
        seen_numbers.add(ch['chapterNumber'])
        unique.append(ch)

data['chapters'] = sorted(unique, key=lambda x: x['chapterNumber'])

print(f"\nAfter cleanup: {len(data['chapters'])} chapters")
for i, ch in enumerate(data['chapters'], 1):
    print(f"{i}. {ch['chapterName']}")

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print("\n✓ Fixed and saved!")
