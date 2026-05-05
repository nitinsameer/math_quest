#!/usr/bin/env python3
"""Check bracket balance in JSON"""

with open('app/src/main/assets/json/reasoning-nw.json', 'r', encoding='utf-8') as f:
    lines = f.readlines()

stack = []
for i, line in enumerate(lines, 1):
    for char in line:
        if char == '{':
            stack.append(('{', i))
        elif char == '[':
            stack.append(('[', i))
        elif char == '}':
            if not stack or stack[-1][0] != '{':
                print(f"Line {i}: Unmatched '}}' - stack: {stack[-5:] if len(stack) > 5 else stack}")
                break
            stack.pop()
        elif char == ']':
            if not stack or stack[-1][0] != '[':
                print(f"Line {i}: Unmatched ']' - stack: {stack[-5:] if len(stack) > 5 else stack}")
                break
            stack.pop()
    
    # Show stack at key lines
    if i in [637, 638, 639, 640, 670, 671, 672, 673, 674, 675]:
        print(f"Line {i}: stack depth = {len(stack)}, last 3 = {stack[-3:] if len(stack) >= 3 else stack}")

if stack:
    print(f"\nUnclosed brackets: {len(stack)}")
    for bracket, line_num in stack[-10:]:
        print(f"  {bracket} opened at line {line_num}")
else:
    print("\nAll brackets balanced!")
