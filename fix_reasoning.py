#!/usr/bin/env python3
"""Fix the reasoning-nw.json file"""

import re

# Read the file
with open('app/src/main/assets/json/reasoning-nw.json', 'r', encoding='utf-8') as f:
    content = f.read()

# Fix the duplicate closing at the end
# Remove the extra "  ]\n}"
content = re.sub(r'}\s+\]\s+}\s+\]\s+}$', '}\n  ]\n}', content)

# Write back
with open('app/src/main/assets/json/reasoning-nw.json', 'w', encoding='utf-8') as f:
    f.write(content)

print("✅ Fixed duplicate closing brackets")
