#!/usr/bin/env python3
import json

try:
    with open('app/src/main/assets/json/reasoning-nw.json', 'r', encoding='utf-8') as f:
        content = f.read()
        
    # Try to parse
    data = json.loads(content)
    print("JSON is valid!")
    print(f"Chapters: {len(data['chapters'])}")
    
except json.JSONDecodeError as e:
    print(f"JSON Error at line {e.lineno}, column {e.colno}")
    print(f"Position: {e.pos}")
    print(f"Message: {e.msg}")
    
    # Show context
    lines = content.split('\n')
    start = max(0, e.lineno - 3)
    end = min(len(lines), e.lineno + 2)
    
    print("\nContext:")
    for i in range(start, end):
        marker = " >>> " if i == e.lineno - 1 else "     "
        print(f"{marker}{i+1:4d}: {lines[i]}")
