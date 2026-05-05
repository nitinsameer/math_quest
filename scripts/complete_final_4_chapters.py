# -*- coding: utf-8 -*-
"""
FINAL 4 Chapters (18-21) - Completing EVS with 840 total questions!
"""
import json

def q(question, answer, options, hints):
    return {"question": question, "correctAnswer": answer, "options": options, "hints": hints}

def s(num, questions):
    return {"setNumber": num, "questions": questions}

def l(name, sets):
    return {"level": name, "sets": sets}

def c(cid, name, num, icon, sub, levels):
    return {"chapterId": cid, "chapterName": name, "chapterNumber": num, "icon": icon,
            "subtitle": sub, "colorHex": "0xFF059669", "backgroundColorHex": "0xFFD1FAE5", "levels": levels}

print("Creating FINAL 4 chapters (18-21)...")
print("This will complete all 840 questions!\n")

# CHAPTER 18: Story Of Cloth-making
ch18 = c("evs_cloth_making", "Story Of Cloth-making", 18, "🧵", "How clothes are made", [
    l("BEGINNER", [
        s(1, [
            q("What is the first step in making cloth?", "Getting fiber", ["Getting fiber", "Sewing", "Dyeing", "Wearing"], ["From plants or animals.", "Like cotton from cotton plant.", "The answer is Getting fiber."]),
            q("Where does cotton come from?", "Cotton plant", ["Cotton plant", "Sheep", "Silkworm", "Trees"], ["White fluffy balls on plant.", "Grows in fields.", "The answer is Cotton plant."]),
            q("Where does wool come from?", "Sheep", ["Sheep", "Cotton plant", "Silkworm", "Trees"], ["Hair of sheep.", "Sheared and cleaned.", "The answer is Sheep."]),
            q("Where does silk come from?", "Silkworm", ["Silkworm", "Sheep", "Cotton plant", "Spider"], ["From cocoon of silkworm.", "Very soft and shiny.", "The answer is Silkworm."]),
            q("What is spinning?", "Making thread from fiber", ["Making thread from fiber", "Making cloth", "Dyeing", "Cutting"], ["Twisting fibers together.", "Creates yarn or thread.", "The answer is Making thread from fiber."]),
            q("What is weaving?", "Making cloth from thread", ["Making cloth from thread", "Making thread", "Dyeing", "Cutting"], ["Interlacing threads.", "Done on a loom.", "The answer is Making cloth from thread."]),
            q("What is a loom?", "Machine for weaving", ["Machine for weaving", "Spinning wheel", "Sewing machine", "Cutting tool"], ["Holds threads in place.", "Weaves them into fabric.", "The answer is Machine for weaving."]),
            q("What do we use to sew clothes?", "Needle and thread", ["Needle and thread", "Hammer and nail", "Glue", "Tape"], ["Needle has a hole for thread.", "Stitches pieces together.", "The answer is Needle and thread."]),
            q("Who makes clothes?", "Tailor", ["Tailor", "Doctor", "Teacher", "Farmer"], ["Uses sewing machine.", "Stitches fabric into clothes.", "The answer is Tailor."]),
            q("What is a sewing machine?", "Machine that stitches fabric", ["Machine that stitches fabric", "Washing machine", "Weaving machine", "Cutting machine"], ["Faster than hand sewing.", "Uses needle and thread.", "The answer is Machine that stitches fabric."])
        ]),
        s(2, [
            q("What happens after cloth is made?", "It is dyed and printed", ["It is dyed and printed", "Thrown away", "Buried", "Nothing"], ["Colors are added.", "Patterns are printed.", "The answer is It is dyed and printed."]),
            q("What is dyeing?", "Adding color to cloth", ["Adding color to cloth", "Cutting cloth", "Sewing cloth", "Washing cloth"], ["Makes cloth colorful.", "Uses dyes.", "The answer is Adding color to cloth."]),
            q("What is printing on cloth?", "Adding designs and patterns", ["Adding designs and patterns", "Cutting cloth", "Sewing cloth", "Washing cloth"], ["Creates beautiful patterns.", "Uses blocks or screens.", "The answer is Adding designs and patterns."]),
            q("What is a button?", "Small disc to fasten clothes", ["Small disc to fasten clothes", "A decoration only", "A toy", "A tool"], ["Goes through buttonhole.", "Keeps clothes closed.", "The answer is Small disc to fasten clothes."]),
            q("What is a zipper?", "Device to fasten clothes", ["Device to fasten clothes", "A decoration", "A toy", "A button"], ["Has teeth that lock together.", "Opens and closes easily.", "The answer is Device to fasten clothes."]),
            q("What is embroidery?", "Decorating cloth with stitches", ["Decorating cloth with stitches", "Cutting cloth", "Dyeing cloth", "Washing cloth"], ["Uses colorful threads.", "Creates beautiful designs.", "The answer is Decorating cloth with stitches."]),
            q("What is a pattern in tailoring?", "Template for cutting cloth", ["Template for cutting cloth", "A design", "A color", "A thread"], ["Shows shape of garment pieces.", "Tailor cuts cloth following it.", "The answer is Template for cutting cloth."]),
            q("What do we call the person who spins thread?", "Spinner", ["Spinner", "Weaver", "Tailor", "Dyer"], ["Uses spinning wheel or machine.", "Makes yarn from fiber.", "The answer is Spinner."]),
            q("What do we call the person who weaves cloth?", "Weaver", ["Weaver", "Spinner", "Tailor", "Dyer"], ["Works on a loom.", "Creates fabric from yarn.", "The answer is Weaver."]),
            q("Why is cloth-making important?", "Provides clothes we need", ["Provides clothes we need", "Not important", "Just for fun", "Wastes time"], ["Everyone needs clothes.", "Provides jobs to many people.", "The answer is Provides clothes we need."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is ginning?", "Separating cotton fiber from seeds", ["Separating cotton fiber from seeds", "Spinning", "Weaving", "Dyeing"], ["First step in cotton processing.", "Done by ginning machine.", "The answer is Separating cotton fiber from seeds."]),
            q("What is carding?", "Combing and straightening fibers", ["Combing and straightening fibers", "Spinning", "Weaving", "Dyeing"], ["Removes impurities.", "Aligns fibers for spinning.", "The answer is Combing and straightening fibers."]),
            q("What is sericulture?", "Rearing silkworms for silk", ["Rearing silkworms for silk", "Growing cotton", "Shearing sheep", "Making synthetic fiber"], ["Silkworms fed on mulberry leaves.", "Cocoons are collected for silk.", "The answer is Rearing silkworms for silk."]),
            q("What is the difference between handloom and powerloom?", "Handloom is manual, powerloom is electric", ["Handloom is manual, powerloom is electric", "No difference", "Handloom is faster", "Powerloom is manual"], ["Handloom: traditional, slower, artistic.", "Powerloom: modern, faster, uniform.", "The answer is Handloom is manual, powerloom is electric."]),
            q("What are synthetic fibers?", "Man-made fibers from chemicals", ["Man-made fibers from chemicals", "Natural fibers", "Plant fibers", "Animal fibers"], ["Polyester, nylon, rayon.", "Made in factories from petroleum.", "The answer is Man-made fibers from chemicals."]),
            q("What is the textile industry?", "Industry that produces fabrics and clothes", ["Industry that produces fabrics and clothes", "Food industry", "Car industry", "Construction industry"], ["Includes spinning, weaving, dyeing, tailoring.", "Major employment provider.", "The answer is Industry that produces fabrics and clothes."]),
            q("What is block printing?", "Printing using carved wooden blocks", ["Printing using carved wooden blocks", "Machine printing", "Hand painting", "Digital printing"], ["Traditional Indian art.", "Each color needs separate block.", "The answer is Printing using carved wooden blocks."]),
            q("What is screen printing?", "Printing using mesh screens", ["Printing using mesh screens", "Block printing", "Hand painting", "Digital printing"], ["Ink passes through screen.", "Can print multiple colors.", "The answer is Printing using mesh screens."]),
            q("What is tie and dye?", "Dyeing technique creating patterns", ["Dyeing technique creating patterns", "Plain dyeing", "Printing", "Embroidery"], ["Cloth is tied before dyeing.", "Creates unique patterns.", "The answer is Dyeing technique creating patterns."]),
            q("What is batik?", "Wax-resist dyeing technique", ["Wax-resist dyeing technique", "Plain dyeing", "Printing", "Embroidery"], ["Wax applied to cloth.", "Dye doesn't color waxed areas.", "The answer is Wax-resist dyeing technique."])
        ]),
        s(2, [
            q("What is the history of Indian textiles?", "Ancient tradition, world-famous", ["Ancient tradition, world-famous", "Recent development", "No history", "Copied from others"], ["Muslin, silk, cotton famous worldwide.", "Exported since ancient times.", "The answer is Ancient tradition, world-famous."]),
            q("What is khadi?", "Hand-spun and hand-woven cloth", ["Hand-spun and hand-woven cloth", "Machine-made cloth", "Synthetic cloth", "Imported cloth"], ["Promoted by Mahatma Gandhi.", "Symbol of self-reliance.", "The answer is Hand-spun and hand-woven cloth."]),
            q("What is the environmental impact of textile industry?", "Uses water, energy, causes pollution", ["Uses water, energy, causes pollution", "No impact", "Only positive impact", "Helps environment"], ["Dyeing pollutes water.", "Cotton farming uses pesticides.", "The answer is Uses water, energy, causes pollution."]),
            q("What is organic cotton?", "Cotton grown without chemicals", ["Cotton grown without chemicals", "Regular cotton", "Synthetic fiber", "Wool"], ["No pesticides or fertilizers.", "Better for environment and health.", "The answer is Cotton grown without chemicals."]),
            q("What is fair trade in textiles?", "Ensuring fair wages for workers", ["Ensuring fair wages for workers", "Cheap labor", "Exploitation", "No rules"], ["Workers get proper payment.", "Safe working conditions.", "The answer is Ensuring fair wages for workers."]),
            q("What is the role of technology in cloth-making?", "Faster production and new materials", ["Faster production and new materials", "No role", "Makes it slower", "Only traditional methods"], ["Automated machines.", "Development of synthetic fibers.", "The answer is Faster production and new materials."]),
            q("What is fabric finishing?", "Final treatments to improve cloth", ["Final treatments to improve cloth", "Starting process", "Cutting cloth", "Sewing cloth"], ["Makes cloth softer, wrinkle-free, waterproof.", "Enhances properties.", "The answer is Final treatments to improve cloth."]),
            q("What is the difference between woven and knitted fabric?", "Woven interlaces, knitted loops", ["Woven interlaces, knitted loops", "No difference", "Woven loops", "Knitted interlaces"], ["Woven: less stretchy, more stable.", "Knitted: stretchy, flexible.", "The answer is Woven interlaces, knitted loops."]),
            q("What is sustainable fashion in cloth-making?", "Eco-friendly production methods", ["Eco-friendly production methods", "Wasteful production", "Cheap production", "Fast production"], ["Recycled materials, less water.", "Fair labor practices.", "The answer is Eco-friendly production methods."]),
            q("Why should we value handmade textiles?", "Preserves tradition and supports artisans", ["Preserves tradition and supports artisans", "They are worthless", "Machine-made is better", "No reason"], ["Unique and artistic.", "Provides livelihood to craftspeople.", "The answer is Preserves tradition and supports artisans."])
        ])
    ])
])

# CHAPTER 19: Means Of Transport
ch19 = c("evs_transport", "Means Of Transport", 19, "🚗", "Ways to travel", [
    l("BEGINNER", [
        s(1, [
            q("What are the three types of transport?", "Land, water, air", ["Land, water, air", "Only land", "Only water", "Only air"], ["Different ways to travel.", "Each has its vehicles.", "The answer is Land, water, air."]),
            q("Which vehicle runs on roads?", "Car, bus, truck", ["Car, bus, truck", "Ship", "Airplane", "Boat"], ["Have wheels.", "Use roads and highways.", "The answer is Car, bus, truck."]),
            q("Which vehicle travels on water?", "Ship, boat", ["Ship, boat", "Car", "Airplane", "Train"], ["Float on water.", "Used in rivers and seas.", "The answer is Ship, boat."]),
            q("Which vehicle flies in the sky?", "Airplane, helicopter", ["Airplane, helicopter", "Car", "Ship", "Train"], ["Have wings or rotors.", "Travel through air.", "The answer is Airplane, helicopter."]),
            q("What do we call a vehicle that runs on tracks?", "Train", ["Train", "Car", "Bus", "Airplane"], ["Runs on railway tracks.", "Has many compartments.", "The answer is Train."]),
            q("What is a bicycle?", "Two-wheeled vehicle you pedal", ["Two-wheeled vehicle you pedal", "Four-wheeled vehicle", "A boat", "An airplane"], ["Powered by your legs.", "Good for short distances.", "The answer is Two-wheeled vehicle you pedal."]),
            q("What is a motorcycle?", "Two-wheeled vehicle with engine", ["Two-wheeled vehicle with engine", "Four-wheeled vehicle", "A boat", "An airplane"], ["Faster than bicycle.", "Uses petrol.", "The answer is Two-wheeled vehicle with engine."]),
            q("What is a bus?", "Large vehicle for many passengers", ["Large vehicle for many passengers", "Small car", "A boat", "An airplane"], ["Can carry 30-50 people.", "Used for public transport.", "The answer is Large vehicle for many passengers."]),
            q("What is an ambulance?", "Vehicle for sick people", ["Vehicle for sick people", "School bus", "Delivery truck", "Police car"], ["Takes patients to hospital.", "Has medical equipment.", "The answer is Vehicle for sick people."]),
            q("What is a fire truck?", "Vehicle to fight fires", ["Vehicle to fight fires", "Ambulance", "School bus", "Delivery truck"], ["Carries water and firefighters.", "Has ladders and hoses.", "The answer is Vehicle to fight fires."])
        ]),
        s(2, [
            q("Why do we need transport?", "To travel from one place to another", ["To travel from one place to another", "Just for fun", "No reason", "To waste fuel"], ["Saves time and energy.", "Connects distant places.", "The answer is To travel from one place to another."]),
            q("Which is the fastest means of transport?", "Airplane", ["Airplane", "Car", "Bicycle", "Boat"], ["Flies high and fast.", "Can cross oceans quickly.", "The answer is Airplane."]),
            q("Which is the slowest means of transport?", "Walking or bicycle", ["Walking or bicycle", "Airplane", "Train", "Car"], ["Uses your own energy.", "Good for short distances.", "The answer is Walking or bicycle."]),
            q("What fuel do most vehicles use?", "Petrol or diesel", ["Petrol or diesel", "Water", "Air", "Food"], ["Made from petroleum.", "Gives energy to engine.", "The answer is Petrol or diesel."]),
            q("What is a traffic signal?", "Lights that control traffic", ["Lights that control traffic", "A decoration", "A toy", "A building"], ["Red, yellow, green lights.", "Tells when to stop and go.", "The answer is Lights that control traffic."]),
            q("What is a zebra crossing?", "Marked path to cross road", ["Marked path to cross road", "A zoo", "An animal", "A vehicle"], ["White stripes on road.", "Safe place for pedestrians.", "The answer is Marked path to cross road."]),
            q("What should you do before crossing the road?", "Look both ways", ["Look both ways", "Run across", "Close eyes", "Don't look"], ["Check for vehicles.", "Cross when safe.", "The answer is Look both ways."]),
            q("What is a helmet?", "Protective gear for head", ["Protective gear for head", "A hat", "A toy", "A decoration"], ["Worn while riding bike.", "Protects in accidents.", "The answer is Protective gear for head."]),
            q("What is a seatbelt?", "Safety strap in vehicles", ["Safety strap in vehicles", "A belt for pants", "A rope", "A decoration"], ["Keeps you secure.", "Prevents injury in accidents.", "The answer is Safety strap in vehicles."]),
            q("Why should we follow traffic rules?", "For safety", ["For safety", "To waste time", "No reason", "To trouble others"], ["Prevents accidents.", "Keeps everyone safe.", "The answer is For safety."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is public transport?", "Transport used by general public", ["Transport used by general public", "Private cars", "Personal vehicles", "Only taxis"], ["Buses, trains, metros.", "Shared by many people.", "The answer is Transport used by general public."]),
            q("What is private transport?", "Personal vehicles", ["Personal vehicles", "Public buses", "Trains", "Shared vehicles"], ["Own car, bike, bicycle.", "Used by owner only.", "The answer is Personal vehicles."]),
            q("What is the advantage of public transport?", "Cheaper and reduces traffic", ["Cheaper and reduces traffic", "More expensive", "Increases pollution", "Slower always"], ["Less vehicles on road.", "Environment-friendly.", "The answer is Cheaper and reduces traffic."]),
            q("What is a metro train?", "Underground or elevated train", ["Underground or elevated train", "Regular train", "A bus", "A car"], ["Runs in cities.", "Fast and frequent.", "The answer is Underground or elevated train."]),
            q("What is a monorail?", "Train running on single rail", ["Train running on single rail", "Regular train", "A bus", "A car"], ["Elevated track.", "Used in some cities.", "The answer is Train running on single rail."]),
            q("What is an electric vehicle?", "Vehicle powered by electricity", ["Vehicle powered by electricity", "Petrol vehicle", "Diesel vehicle", "Manual vehicle"], ["Uses battery.", "No pollution from exhaust.", "The answer is Vehicle powered by electricity."]),
            q("What is pollution from vehicles?", "Harmful gases released", ["Harmful gases released", "Clean air", "Good smell", "No effect"], ["Carbon monoxide, smoke.", "Harms health and environment.", "The answer is Harmful gases released."]),
            q("What is carpooling?", "Sharing car with others", ["Sharing car with others", "Driving alone", "Buying many cars", "Racing cars"], ["Reduces number of vehicles.", "Saves fuel and money.", "The answer is Sharing car with others."]),
            q("What is a traffic jam?", "Long line of stopped vehicles", ["Long line of stopped vehicles", "Fast-moving traffic", "Empty road", "One vehicle"], ["Too many vehicles on road.", "Causes delay.", "The answer is Long line of stopped vehicles."]),
            q("What is a highway?", "Wide road for fast travel", ["Wide road for fast travel", "Narrow lane", "Railway track", "River"], ["Connects cities.", "Multiple lanes.", "The answer is Wide road for fast travel."])
        ]),
        s(2, [
            q("What is the history of transport?", "From animals to modern vehicles", ["From animals to modern vehicles", "Always had cars", "No history", "Recent invention"], ["Started with walking, then animals.", "Wheel invented, then engines.", "The answer is From animals to modern vehicles."]),
            q("What is the importance of railways?", "Carries many people and goods", ["Carries many people and goods", "Not important", "Only for fun", "Wastes money"], ["Connects whole country.", "Cheaper than air travel.", "The answer is Carries many people and goods."]),
            q("What is the importance of airways?", "Fastest long-distance travel", ["Fastest long-distance travel", "Slowest travel", "Not important", "Only for goods"], ["Connects countries quickly.", "Essential for international travel.", "The answer is Fastest long-distance travel."]),
            q("What is the importance of waterways?", "Carries heavy goods cheaply", ["Carries heavy goods cheaply", "Only for tourism", "Not important", "Most expensive"], ["Ships carry large cargo.", "Important for trade.", "The answer is Carries heavy goods cheaply."]),
            q("What is sustainable transport?", "Eco-friendly ways of travel", ["Eco-friendly ways of travel", "Polluting transport", "Expensive transport", "Slow transport"], ["Walking, cycling, electric vehicles.", "Reduces environmental impact.", "The answer is Eco-friendly ways of travel."]),
            q("What is the future of transport?", "Electric, autonomous, hyperloop", ["Electric, autonomous, hyperloop", "Same as now", "Going backwards", "No future"], ["Self-driving cars.", "High-speed trains.", "The answer is Electric, autonomous, hyperloop."]),
            q("What is road safety?", "Rules and practices for safe travel", ["Rules and practices for safe travel", "Driving dangerously", "Ignoring rules", "No safety"], ["Traffic signals, speed limits.", "Protects lives.", "The answer is Rules and practices for safe travel."]),
            q("What is the role of traffic police?", "Manage traffic and enforce rules", ["Manage traffic and enforce rules", "Create traffic jams", "No role", "Only give fines"], ["Direct vehicles.", "Ensure safety.", "The answer is Manage traffic and enforce rules."]),
            q("What is a driving license?", "Permission to drive vehicles", ["Permission to drive vehicles", "A decoration", "Not needed", "Just a card"], ["Proves you know traffic rules.", "Legal requirement.", "The answer is Permission to drive vehicles."]),
            q("Why is transport important for economy?", "Moves goods and people for trade", ["Moves goods and people for trade", "Not important", "Only wastes money", "No economic role"], ["Connects markets.", "Enables business.", "The answer is Moves goods and people for trade."])
        ])
    ])
])

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Add chapters 18-19
data['chapters'].extend([ch18, ch19])

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 18: Story Of Cloth-making (40 questions)")
print(f"✓ Added Chapter 19: Means Of Transport (40 questions)")
print(f"✓ Total chapters: {len(data['chapters'])}/21")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])*100//21}%")
print(f"\n📊 Just 2 more chapters to go!")
