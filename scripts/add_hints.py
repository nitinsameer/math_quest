"""
Per-question hint generator for MathWiz quiz JSON files.
Each question gets 3 hints derived from its own text, numbers, and answer.
"""
import json, os, re

def nums(text):
    return [int(x) for x in re.findall(r'\d+', text)]

# ── Math hint generators ──────────────────────────────────────────────────────

def hint_addition(q, ans):
    n = nums(q)
    if len(n) >= 2:
        a, b = n[0], n[1]
        tens_b = (b // 10) * 10
        ones_b = b % 10
        return [
            f"Start with the bigger number ({max(a,b)}) in your head.",
            f"Count up by {min(a,b)} from {max(a,b)}.",
            f"Break {b} into {tens_b} and {ones_b}: {a}+{tens_b}={a+tens_b}, then add {ones_b} more = {ans}."
        ]
    return [
        "Find the two numbers you need to add.",
        "Start with the bigger number and count up.",
        "Break the smaller number into tens and ones, add each part."
    ]

def hint_subtraction(q, ans):
    n = nums(q)
    if len(n) >= 2:
        a, b = n[0], n[1]
        return [
            f"Start with {a} and take away {b}.",
            f"Count backwards {b} steps from {a}.",
            f"Think: {a} - {(b//10)*10} = {a-(b//10)*10}, then subtract {b%10} more = {ans}."
        ]
    return [
        "Find the larger number — you will subtract from it.",
        "Count backwards from the larger number.",
        "Break the number being subtracted into tens and ones."
    ]

def hint_multiplication(q, ans):
    n = nums(q)
    if len(n) >= 2:
        a, b = n[0], n[1]
        return [
            f"Think of {a} groups with {b} in each group.",
            f"Use your {min(a,b)} times table: {min(a,b)} x {max(a,b)} = ?",
            f"Or add {b} a total of {a} times: {' + '.join([str(b)]*min(a,4))}{'...' if a>4 else ''} = {ans}."
        ]
    return [
        "Multiplication is repeated addition — think of equal groups.",
        "Use your times tables for the smaller number.",
        "Break one number into halves and double the result."
    ]

def hint_division(q, ans):
    n = nums(q)
    if len(n) >= 2:
        dividend, divisor = n[0], n[1]
        return [
            f"Share {dividend} equally into {divisor} groups.",
            f"Think: {divisor} x ? = {dividend}. What fits?",
            f"{divisor} x {ans} = {dividend}, so {dividend} / {divisor} = {ans}."
        ]
    return [
        "Division means sharing equally into groups.",
        "Think of multiplication backwards.",
        "Ask: what times the divisor gives the dividend?"
    ]

def hint_fraction(q, ans):
    n = nums(q)
    if "of" in q.lower() and len(n) >= 3:
        num, den, whole = n[0], n[1], n[2]
        return [
            f"First find 1/{den} of {whole}: divide {whole} by {den} = {whole//den}.",
            f"Now multiply that by {num}: {whole//den} x {num} = {ans}.",
            f"So {num}/{den} of {whole} = {ans}."
        ]
    if "+" in q:
        return [
            "To add fractions, the denominators must be the same.",
            "If denominators differ, find the LCM first.",
            f"Add the numerators once denominators match. Answer: {ans}."
        ]
    if "simplify" in q.lower():
        return [
            "Find a number that divides both top and bottom evenly.",
            "Keep dividing until no common factor remains.",
            f"The simplified form is {ans}."
        ]
    return [
        "The bottom number shows how many equal parts the whole is split into.",
        "The top number shows how many of those parts you take.",
        f"Divide by the denominator, then multiply by the numerator. Answer: {ans}."
    ]

def hint_place_value(q, ans):
    n = nums(q)
    ql = q.lower()
    place = "ones" if "ones" in ql else "tens" if "tens" in ql else "hundreds" if "hundreds" in ql else "thousands" if "thousands" in ql else ""
    # For "which number comes after/before" type questions
    if "after" in ql or "before" in ql or "successor" in ql or "predecessor" in ql:
        direction = "after" if ("after" in ql or "successor" in ql) else "before"
        if n:
            ref = n[0]
            return [
                f"Find the number that comes just {direction} {ref}.",
                f"Count {'up' if direction == 'after' else 'down'} by 1 from {ref}.",
                f"The number just {direction} {ref} is {ans}."
            ]
    if n and place:
        number = n[0]
        return [
            f"Look at the number {number}. Find the {place} position.",
            f"Count from the right: ones=last digit, tens=2nd from right, hundreds=3rd.",
            f"In {number}, the {place} digit is {ans}."
        ]
    if n:
        number = n[0]
        return [
            f"Look at the number {number} carefully.",
            "Count digit positions from the right: ones, tens, hundreds.",
            f"The answer is {ans}."
        ]
    return [
        "Count digit positions from the right: ones, tens, hundreds.",
        "The rightmost digit is always the ones place.",
        f"The answer is {ans}."
    ]

def hint_comparison(q, ans):
    n = nums(q)
    if len(n) >= 2:
        a, b = n[0], n[1]
        return [
            f"Compare {a} and {b} — which is bigger?",
            f"Both have {len(str(max(a,b)))} digits. Compare from the left.",
            f"{ans} is {'greater' if 'greater' in q.lower() or 'largest' in q.lower() else 'smaller'}."
        ]
    return [
        "Compare the number of digits first.",
        "If digit count is equal, compare from the leftmost digit.",
        f"The answer is {ans}."
    ]

def hint_time(q, ans):
    n = nums(q)
    if "minute" in q.lower() and len(n) >= 2:
        return [
            "Break the time into hours and minutes separately.",
            f"Add the minutes: if total >= 60, carry 1 hour.",
            f"The result is {ans}."
        ]
    if "hour" in q.lower() and len(n) >= 2:
        return [
            "Count the hours between the two times.",
            "Remember: 60 minutes = 1 hour.",
            f"The answer is {ans}."
        ]
    return [
        "Break the time into hours and minutes.",
        "Add or subtract each part separately.",
        f"The answer is {ans}."
    ]

def hint_money(q, ans):
    n = nums(q)
    if "change" in q.lower() and len(n) >= 2:
        paid = max(n)
        cost = min(n)
        return [
            f"You paid {paid} and the item costs {cost}.",
            f"Change = amount paid - cost = {paid} - {cost}.",
            f"Change = {ans}."
        ]
    if len(n) >= 2:
        price, qty = n[0], n[1]
        return [
            f"Find the price of one item: {price}.",
            f"Multiply by quantity: {price} x {qty}.",
            f"Total cost = {ans}."
        ]
    return [
        "Identify the price and quantity.",
        "Multiply price by quantity for total cost.",
        f"The answer is {ans}."
    ]

def hint_geometry(q, ans):
    n = nums(q)
    if "perimeter" in q.lower():
        if "square" in q.lower() and n:
            s = n[0]
            return [
                f"Perimeter = total distance around the shape.",
                f"A square has 4 equal sides of {s} cm each.",
                f"4 x {s} = {ans}."
            ]
        if "rectangle" in q.lower() and len(n) >= 2:
            l, w = n[0], n[1]
            return [
                f"Perimeter of a rectangle = 2 x (length + width).",
                f"Length = {l}, Width = {w}. Sum = {l+w}.",
                f"2 x {l+w} = {ans}."
            ]
    if "area" in q.lower():
        if "square" in q.lower() and n:
            s = n[0]
            return [
                f"Area = space inside the shape.",
                f"Area of a square = side x side = {s} x {s}.",
                f"{s} x {s} = {ans}."
            ]
        if "rectangle" in q.lower() and len(n) >= 2:
            l, w = n[0], n[1]
            return [
                f"Area of a rectangle = length x width.",
                f"Length = {l}, Width = {w}.",
                f"{l} x {w} = {ans}."
            ]
    return [
        "Identify the shape and what you need to find.",
        "Perimeter = add all sides. Area = length x width.",
        f"The answer is {ans}."
    ]

def hint_length(q, ans):
    n = nums(q)
    if "km" in q.lower() and n:
        return [
            "1 km = 1000 m. To convert km to m, multiply by 1000.",
            f"Calculate using the numbers in the question.",
            f"The answer is {ans}."
        ]
    if len(n) >= 2:
        return [
            "100 cm = 1 m. Convert to the same unit first.",
            f"Work with the numbers: {n[0]} and {n[1]}.",
            f"The answer is {ans}."
        ]
    return [
        "100 cm = 1 m, 1000 m = 1 km.",
        "Convert to the same unit before calculating.",
        f"The answer is {ans}."
    ]

def hint_weight(q, ans):
    n = nums(q)
    if len(n) >= 2:
        return [
            "1000 g = 1 kg. Convert to the same unit first.",
            f"Work with {n[0]} and {n[1]}.",
            f"The answer is {ans}."
        ]
    return [
        "1000 g = 1 kg.",
        "Convert everything to the same unit before calculating.",
        f"The answer is {ans}."
    ]

# ── English hint generators ───────────────────────────────────────────────────

def hint_english(q, ans, chapter_id):
    ql = q.lower()
    if "plural" in ql:
        word = re.search(r"plural of '(\w+)'", ql)
        w = word.group(1) if word else "the word"
        return [
            f"Think about how to make '{w}' mean more than one.",
            "Most words add -s. Words ending in -x, -ch, -sh, -s add -es.",
            f"The plural of '{w}' is {ans}."
        ]
    if "past tense" in ql:
        word = re.search(r"past tense of '(\w+)'", ql)
        w = word.group(1) if word else "the verb"
        return [
            f"Past tense means the action already happened.",
            f"Is '{w}' a regular verb (add -ed) or irregular (changes form)?",
            f"The past tense of '{w}' is {ans}."
        ]
    if "article" in ql or "___ " in q:
        next_word = re.search(r'___\s+(\w+)', q)
        nw = next_word.group(1).lower() if next_word else ""
        vowels = nw[0] in "aeiou" if nw else False
        return [
            "Articles are 'a', 'an', and 'the'.",
            f"Use 'an' before vowel sounds (a,e,i,o,u). '{nw}' starts with {'a vowel' if vowels else 'a consonant'}.",
            f"The correct article is '{ans}'."
        ]
    if "opposite" in ql:
        word = re.search(r"opposite of '(\w+)'", ql)
        w = word.group(1) if word else "the word"
        return [
            f"Think of a word that means the complete opposite of '{w}'.",
            "Opposites are also called antonyms.",
            f"The opposite of '{w}' is {ans}."
        ]
    if "synonym" in ql:
        word = re.search(r"synonym of '(\w+)'", ql)
        w = word.group(1) if word else "the word"
        return [
            f"A synonym means a word with the same or similar meaning as '{w}'.",
            f"Think of another word that could replace '{w}' in a sentence.",
            f"A synonym of '{w}' is {ans}."
        ]
    if "noun" in ql:
        return [
            "A noun is the name of a person, place, thing, or idea.",
            "Ask: can you put 'the' or 'a' before this word?",
            f"The answer is '{ans}'."
        ]
    if "verb" in ql:
        return [
            "A verb shows an action or a state of being.",
            "Ask: can this word describe what someone does?",
            f"The answer is '{ans}'."
        ]
    if "adjective" in ql:
        return [
            "An adjective describes or modifies a noun.",
            "Ask: does this word describe how something looks, feels, or is?",
            f"The answer is '{ans}'."
        ]
    if "tense" in ql or "continuous" in ql or "perfect" in ql:
        return [
            "Think about WHEN the action happens: past, present, or future.",
            "Present continuous = is/am/are + verb-ing. Past = verb-ed or irregular.",
            f"The correct tense form is: {ans}."
        ]
    return [
        "Read the question carefully and think about grammar rules.",
        "Eliminate the options that are clearly wrong.",
        f"The answer is '{ans}'."
    ]

# ── GK hint generators ────────────────────────────────────────────────────────

def hint_gk(q, ans, chapter_id):
    ql = q.lower()
    if "capital" in ql:
        country = re.search(r"capital of ([\w\s]+)\?", q, re.IGNORECASE)
        c = country.group(1).strip() if country else "the country"
        return [
            f"The capital is the official government city of {c}.",
            f"Think about the most important political city of {c}.",
            f"The capital of {c} is {ans}."
        ]
    if "national" in ql and ("bird" in ql or "animal" in ql or "flower" in ql or "tree" in ql):
        symbol = "bird" if "bird" in ql else "animal" if "animal" in ql else "flower" if "flower" in ql else "tree"
        return [
            f"India's national {symbol} is a well-known symbol of the country.",
            f"Think about which {symbol} is most associated with India.",
            f"India's national {symbol} is the {ans}."
        ]
    if "planet" in ql:
        return [
            "Our solar system has 8 planets orbiting the Sun.",
            "Order from Sun: Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.",
            f"The answer is {ans}."
        ]
    if "invented" in ql or "discovered" in ql:
        return [
            "Think about the time period and field of this invention.",
            "Eliminate options from the wrong era or field.",
            f"The answer is {ans}."
        ]
    if "largest" in ql or "smallest" in ql or "longest" in ql:
        return [
            "Think about geography and world records.",
            "Eliminate options that are clearly not the largest/smallest.",
            f"The answer is {ans}."
        ]
    return [
        "Think about what you know about this topic.",
        "Eliminate the clearly wrong options first.",
        f"The answer is {ans}."
    ]

# ── EVS hint generators ───────────────────────────────────────────────────────

def hint_evs(q, ans, chapter_id):
    ql = q.lower()
    if "photosynthesis" in ql or "plants make food" in ql:
        return [
            "Plants make their own food using sunlight, water, and carbon dioxide.",
            "The green pigment chlorophyll in leaves captures sunlight.",
            f"The process is called {ans}."
        ]
    if "herbivore" in ql or "carnivore" in ql or "omnivore" in ql or "eat only" in ql:
        return [
            "Think about what the animal eats.",
            "Herbivores eat plants, carnivores eat animals, omnivores eat both.",
            f"The answer is {ans}."
        ]
    if "vitamin" in ql:
        vit = re.search(r"vitamin\s+([a-zA-Z0-9]+)", q, re.IGNORECASE)
        v = vit.group(1).upper() if vit else ""
        return [
            f"Think about which disease or benefit is linked to Vitamin {v}.",
            "Vitamin C=scurvy, D=rickets, A=night blindness, B1=beriberi.",
            f"The answer is {ans}."
        ]
    if "disease" in ql or "caused by" in ql:
        return [
            "Think about the type of organism that causes this disease.",
            "Bacteria: typhoid, cholera. Virus: cold, flu. Protozoa: malaria.",
            f"The answer is {ans}."
        ]
    if "pollution" in ql or "environment" in ql:
        return [
            "Think about what harms the air, water, or soil.",
            "Renewable: solar, wind. Non-renewable: coal, petrol.",
            f"The answer is {ans}."
        ]
    if "renewable" in ql or "non-renewable" in ql:
        return [
            "Renewable resources can be replenished naturally.",
            "Solar, wind, and water are renewable. Coal and petrol are not.",
            f"The answer is {ans}."
        ]
    return [
        "Think about living things and their environment.",
        "Consider the relationship between plants, animals, and nature.",
        f"The answer is {ans}."
    ]

# ── Hindi hint generators ─────────────────────────────────────────────────────

def hint_hindi(q, ans, chapter_id):
    if "स्वर" in q or "swar" in q.lower():
        return [
            "स्वर वे वर्ण हैं जिन्हें बिना किसी अन्य वर्ण की सहायता के बोला जा सकता है।",
            "हिंदी में 11 स्वर हैं: अ, आ, इ, ई, उ, ऊ, ए, ऐ, ओ, औ, अं।",
            f"उत्तर है: {ans}।"
        ]
    if "व्यंजन" in q:
        return [
            "व्यंजन वे वर्ण हैं जिन्हें बोलने के लिए स्वर की सहायता लेनी पड़ती है।",
            "हिंदी में 33 व्यंजन हैं, जो 5-5 के वर्गों में हैं।",
            f"उत्तर है: {ans}।"
        ]
    if "संज्ञा" in q:
        return [
            "संज्ञा किसी व्यक्ति, स्थान, वस्तु या भाव के नाम को कहते हैं।",
            "राम, दिल्ली, किताब, प्रेम — ये सब संज्ञा के उदाहरण हैं।",
            f"उत्तर है: {ans}।"
        ]
    if "सर्वनाम" in q:
        return [
            "सर्वनाम वे शब्द हैं जो संज्ञा के स्थान पर प्रयोग होते हैं।",
            "मैं, तुम, वह, हम, आप — ये सर्वनाम हैं।",
            f"उत्तर है: {ans}।"
        ]
    if "विशेषण" in q:
        return [
            "विशेषण वे शब्द हैं जो संज्ञा की विशेषता बताते हैं।",
            "अच्छा, बड़ा, काला, सुंदर — ये विशेषण हैं।",
            f"उत्तर है: {ans}।"
        ]
    if "क्रिया" in q:
        return [
            "क्रिया वे शब्द हैं जो किसी काम या अवस्था को बताते हैं।",
            "खाना, पढ़ना, दौड़ना, सोना — ये क्रिया हैं।",
            f"उत्तर है: {ans}।"
        ]
    if "काल" in q:
        return [
            "काल क्रिया के होने के समय को बताता है।",
            "तीन काल: भूत (हो चुका), वर्तमान (हो रहा है), भविष्य (होगा)।",
            f"उत्तर है: {ans}।"
        ]
    if "वाक्य" in q:
        return [
            "वाक्य सार्थक शब्दों का ऐसा समूह है जो पूरा अर्थ देता है।",
            "वाक्य के दो अंग हैं: उद्देश्य (कर्ता) और विधेय (क्रिया + बाकी)।",
            f"उत्तर है: {ans}।"
        ]
    if "मात्रा" in q:
        return [
            "मात्रा स्वर का वह रूप है जो व्यंजन के साथ लगता है।",
            "आ की मात्रा = ा, इ की = ि, ई की = ी, उ की = ु।",
            f"उत्तर है: {ans}।"
        ]
    return [
        "प्रश्न को ध्यान से पढ़ें।",
        "व्याकरण के नियमों को याद करें।",
        f"उत्तर है: {ans}।"
    ]

# ── Computer hint generators ──────────────────────────────────────────────────

def hint_computer(q, ans, chapter_id):
    ql = q.lower()
    if "full form" in ql:
        abbr = re.search(r"full form of (\w+)", ql)
        a = abbr.group(1).upper() if abbr else ""
        return [
            f"Think about what each letter in '{a}' stands for.",
            f"'{a}' is a common computer/technology abbreviation.",
            f"The full form of {a} is: {ans}."
        ]
    if "input" in ql:
        return [
            "Input devices send data INTO the computer.",
            "Examples: keyboard, mouse, scanner, microphone.",
            f"The answer is {ans}."
        ]
    if "output" in ql:
        return [
            "Output devices show or produce results FROM the computer.",
            "Examples: monitor, printer, speaker.",
            f"The answer is {ans}."
        ]
    if "hardware" in ql:
        return [
            "Hardware = physical parts of the computer you can touch.",
            "Examples: monitor, keyboard, CPU, RAM.",
            f"The answer is {ans}."
        ]
    if "software" in ql:
        return [
            "Software = programs and applications that run on the computer.",
            "Examples: Windows, MS Word, games, browsers.",
            f"The answer is {ans}."
        ]
    if "internet" in ql or "www" in ql or "browser" in ql:
        return [
            "The internet is a global network connecting computers worldwide.",
            "WWW = World Wide Web. A browser is used to access websites.",
            f"The answer is {ans}."
        ]
    if "byte" in ql or "bit" in ql or "kb" in ql or "mb" in ql or "gb" in ql:
        return [
            "8 bits = 1 byte. 1024 bytes = 1 KB. 1024 KB = 1 MB.",
            "Memory units go: bit < byte < KB < MB < GB < TB.",
            f"The answer is {ans}."
        ]
    return [
        "Think about what you know about computers and technology.",
        "Consider the function or purpose of what is being asked.",
        f"The answer is {ans}."
    ]

# ── Dispatcher ────────────────────────────────────────────────────────────────

def make_hints(q_text, ans, chapter_id):
    ql = q_text.lower()
    cid = chapter_id.lower()

    # Math — check chapter ID first for unambiguous cases
    if cid == "add":
        return hint_addition(q_text, ans)
    if cid == "sub":
        return hint_subtraction(q_text, ans)
    if cid == "mul":
        return hint_multiplication(q_text, ans)
    if cid == "div":
        return hint_division(q_text, ans)
    if cid == "frac":
        return hint_fraction(q_text, ans)
    if cid == "num":
        if "greater" in ql or "smaller" in ql or "largest" in ql or "smallest" in ql:
            return hint_comparison(q_text, ans)
        return hint_place_value(q_text, ans)
    if cid == "time":
        return hint_time(q_text, ans)
    if cid == "money":
        return hint_money(q_text, ans)
    if cid == "shapes":
        return hint_geometry(q_text, ans)
    if cid == "len":
        return hint_length(q_text, ans)
    if cid == "wgt":
        return hint_weight(q_text, ans)

    # Math — detect by question content (for mixed/unknown chapters)
    if re.search(r'\d+\s*\+\s*\d+', q_text):
        return hint_addition(q_text, ans)
    if re.search(r'\d+\s*-\s*\d+', q_text):
        return hint_subtraction(q_text, ans)
    if re.search(r'\d+\s*[×x\*]\s*\d+', q_text):
        return hint_multiplication(q_text, ans)
    if re.search(r'\d+\s*[÷/]\s*\d+', q_text):
        return hint_division(q_text, ans)
    if "fraction" in ql or "simplify" in ql or re.search(r'\d+/\d+', q_text):
        return hint_fraction(q_text, ans)
    if "digit" in ql or "place value" in ql or "ones" in ql or "tens" in ql or "hundreds" in ql:
        return hint_place_value(q_text, ans)
    if "perimeter" in ql or "area" in ql:
        return hint_geometry(q_text, ans)

    # English
    if cid.startswith("eng_"):
        return hint_english(q_text, ans, cid)

    # GK
    if cid.startswith("gk_"):
        return hint_gk(q_text, ans, cid)

    # EVS
    if cid.startswith("evs_"):
        return hint_evs(q_text, ans, cid)

    # Hindi
    if cid.startswith("hindi_"):
        return hint_hindi(q_text, ans, cid)

    # Computer
    if cid.startswith("comp_"):
        return hint_computer(q_text, ans, cid)

    # Fallback
    return [
        "Read the question carefully and identify what is being asked.",
        "Eliminate the options that are clearly wrong.",
        f"The correct answer is: {ans}."
    ]

# ── Main ──────────────────────────────────────────────────────────────────────

assets = "app/src/main/assets/json"
total_q = 0

for fname in sorted(os.listdir(assets)):
    if not fname.endswith(".json"):
        continue
    path = os.path.join(assets, fname)
    with open(path, encoding="utf-8") as f:
        data = json.load(f)

    for chapter in data.get("chapters", []):
        cid = chapter.get("chapterId", "")
        for level in chapter.get("levels", []):
            for s in level.get("sets", []):
                for q in s.get("questions", []):
                    q["hints"] = make_hints(q["question"], q["correctAnswer"], cid)
                    total_q += 1

    with open(path, "w", encoding="utf-8") as f:
        json.dump(data, f, ensure_ascii=False, indent=2)
    print("Updated " + fname)

print("Done. " + str(total_q) + " questions updated with specific hints.")
