# -*- coding: utf-8 -*-
"""
Adding Chapters 8-11 to EVS Complete
Each chapter: 2 levels × 2 sets × 10 questions = 40 questions
Total: 160 questions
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

# CHAPTER 8: Houses We Live In
ch8 = c("evs_houses", "Houses We Live In", 8, "🏠", "Different types of homes", [
    l("BEGINNER", [
        s(1, [
            q("What is a house?", "A place where we live", ["A place where we live", "A vehicle", "A toy", "A food"], ["It protects us from weather.", "Your family stays here.", "The answer is A place where we live."]),
            q("What are houses made of?", "Bricks, wood, cement, etc.", ["Bricks, wood, cement, etc.", "Only paper", "Only cloth", "Only plastic"], ["Different materials are used.", "They make houses strong.", "The answer is Bricks, wood, cement, etc."]),
            q("Why do we need houses?", "For shelter and safety", ["For shelter and safety", "Just for fun", "No reason", "To waste money"], ["They protect from rain, sun, and cold.", "They keep us safe.", "The answer is For shelter and safety."]),
            q("What is a hut?", "A small simple house", ["A small simple house", "A big palace", "A vehicle", "A shop"], ["Made of mud, straw, or leaves.", "Common in villages.", "The answer is A small simple house."]),
            q("What is an apartment?", "A flat in a building", ["A flat in a building", "A separate house", "A hut", "A tent"], ["Many families live in one building.", "Common in cities.", "The answer is A flat in a building."]),
            q("What is a bungalow?", "A single-story house", ["A single-story house", "A tall building", "A hut", "A tent"], ["All rooms are on one floor.", "Has a garden around it.", "The answer is A single-story house."]),
            q("What is a tent?", "A temporary shelter made of cloth", ["A temporary shelter made of cloth", "A permanent house", "A building", "A vehicle"], ["Can be set up and taken down easily.", "Used for camping.", "The answer is A temporary shelter made of cloth."]),
            q("What is an igloo?", "A house made of ice blocks", ["A house made of ice blocks", "A wooden house", "A brick house", "A tent"], ["Found in very cold places.", "Keeps people warm inside.", "The answer is A house made of ice blocks."]),
            q("What is a houseboat?", "A house on water", ["A house on water", "A house on land", "A car", "A plane"], ["Floats on rivers or lakes.", "People live and travel in it.", "The answer is A house on water."]),
            q("What rooms are in a house?", "Bedroom, kitchen, bathroom, etc.", ["Bedroom, kitchen, bathroom, etc.", "Only one room", "No rooms", "Only bathroom"], ["Different rooms for different purposes.", "Each room has a special use.", "The answer is Bedroom, kitchen, bathroom, etc."])
        ]),
        s(2, [
            q("What do we do in a bedroom?", "Sleep and rest", ["Sleep and rest", "Cook food", "Take bath", "Park car"], ["It has a bed.", "You go here at night.", "The answer is Sleep and rest."]),
            q("What do we do in a kitchen?", "Cook and prepare food", ["Cook and prepare food", "Sleep", "Take bath", "Watch TV"], ["It has a stove and utensils.", "Food is made here.", "The answer is Cook and prepare food."]),
            q("What do we do in a bathroom?", "Take bath and brush teeth", ["Take bath and brush teeth", "Cook food", "Sleep", "Study"], ["It has water and soap.", "You clean yourself here.", "The answer is Take bath and brush teeth."]),
            q("What is a living room?", "Room where family sits together", ["Room where family sits together", "Room for cooking", "Room for sleeping", "Room for bathing"], ["Has sofa and TV.", "Family relaxes here.", "The answer is Room where family sits together."]),
            q("What is a stilt house?", "House on wooden poles", ["House on wooden poles", "House underground", "House in tree", "House on wheels"], ["Built above ground or water.", "Protects from floods and animals.", "The answer is House on wooden poles."]),
            q("What is a caravan?", "A moving house on wheels", ["A moving house on wheels", "A fixed house", "A boat", "A plane"], ["Like a van you can live in.", "Travels from place to place.", "The answer is A moving house on wheels."]),
            q("Why do houses in cold places have sloping roofs?", "So snow slides off", ["So snow slides off", "For decoration", "No reason", "To collect snow"], ["Flat roofs would collect heavy snow.", "Sloping helps snow fall down.", "The answer is So snow slides off."]),
            q("Why do houses in hot places have thick walls?", "To keep inside cool", ["To keep inside cool", "To make them heavy", "No reason", "To waste material"], ["Thick walls block heat.", "Keeps rooms comfortable.", "The answer is To keep inside cool."]),
            q("What is a window?", "Opening in wall for light and air", ["Opening in wall for light and air", "A door", "A roof", "A floor"], ["You can see outside through it.", "Sunlight comes in.", "The answer is Opening in wall for light and air."]),
            q("What is a door?", "Opening to enter or exit", ["Opening to enter or exit", "A window", "A wall", "A roof"], ["You walk through it.", "Can be opened and closed.", "The answer is Opening to enter or exit."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is architecture?", "Art and science of designing buildings", ["Art and science of designing buildings", "Painting pictures", "Writing books", "Singing songs"], ["Architects plan how buildings look.", "They make them beautiful and functional.", "The answer is Art and science of designing buildings."]),
            q("What is a foundation?", "Base of a building underground", ["Base of a building underground", "The roof", "The walls", "The windows"], ["It supports the whole structure.", "Must be strong and deep.", "The answer is Base of a building underground."]),
            q("What are load-bearing walls?", "Walls that support the building weight", ["Walls that support the building weight", "Decorative walls", "Thin walls", "Temporary walls"], ["They carry the load of roof and floors.", "Cannot be removed easily.", "The answer is Walls that support the building weight."]),
            q("What is ventilation?", "Flow of fresh air in house", ["Flow of fresh air in house", "Decoration", "Painting", "Furniture"], ["Windows and vents provide it.", "Keeps air fresh and healthy.", "The answer is Flow of fresh air in house."]),
            q("What is insulation?", "Material that prevents heat transfer", ["Material that prevents heat transfer", "Decoration", "Paint", "Furniture"], ["Keeps house warm in winter, cool in summer.", "Saves energy.", "The answer is Material that prevents heat transfer."]),
            q("What are eco-friendly houses?", "Houses that don't harm environment", ["Houses that don't harm environment", "Very expensive houses", "Very big houses", "Very old houses"], ["Use solar panels, rainwater harvesting.", "Made with sustainable materials.", "The answer is Houses that don't harm environment."]),
            q("What is a skyscraper?", "Very tall building", ["Very tall building", "A small hut", "A tent", "A boat"], ["Has many floors.", "Common in big cities.", "The answer is Very tall building."]),
            q("What is a basement?", "Room below ground level", ["Room below ground level", "Room on roof", "Room in middle", "Room outside"], ["Usually used for storage.", "Stays cool naturally.", "The answer is Room below ground level."]),
            q("What is an attic?", "Space just below the roof", ["Space just below the roof", "Space underground", "Space in middle", "Space outside"], ["Often used for storage.", "Can be converted to a room.", "The answer is Space just below the roof."]),
            q("What is a balcony?", "Platform outside upper floor", ["Platform outside upper floor", "A room inside", "Underground space", "A type of roof"], ["You can stand and enjoy view.", "Has railing for safety.", "The answer is Platform outside upper floor."])
        ]),
        s(2, [
            q("What is urban housing?", "Houses in cities and towns", ["Houses in cities and towns", "Houses in villages", "Houses in forests", "Houses in deserts"], ["Usually apartments and flats.", "Close together due to space limits.", "The answer is Houses in cities and towns."]),
            q("What is rural housing?", "Houses in villages and countryside", ["Houses in villages and countryside", "Houses in cities", "Houses in malls", "Houses in offices"], ["Usually separate houses with land.", "More space around them.", "The answer is Houses in villages and countryside."]),
            q("What is a duplex?", "House with two floors", ["House with two floors", "House with one floor", "House with ten floors", "A tent"], ["Family lives on both levels.", "Connected by internal stairs.", "The answer is House with two floors."]),
            q("What is a penthouse?", "Luxury apartment on top floor", ["Luxury apartment on top floor", "Basement apartment", "Ground floor house", "A hut"], ["Has best views.", "Usually most expensive.", "The answer is Luxury apartment on top floor."]),
            q("What is a courtyard?", "Open space in middle of house", ["Open space in middle of house", "A room", "A roof", "A door"], ["Brings light and air inside.", "Common in traditional houses.", "The answer is Open space in middle of house."]),
            q("What is a veranda?", "Covered platform along outside of house", ["Covered platform along outside of house", "A room inside", "A basement", "A roof"], ["Good place to sit outside.", "Protected from sun and rain.", "The answer is Covered platform along outside of house."]),
            q("What is a garage?", "Place to park vehicles", ["Place to park vehicles", "Place to cook", "Place to sleep", "Place to bathe"], ["Attached to or near house.", "Protects car from weather.", "The answer is Place to park vehicles."]),
            q("What is a chimney?", "Pipe to let smoke out", ["Pipe to let smoke out", "A window", "A door", "A wall"], ["Found in houses with fireplace.", "Smoke goes up and out.", "The answer is Pipe to let smoke out."]),
            q("What are building materials?", "Materials used to construct houses", ["Materials used to construct houses", "Food items", "Clothes", "Toys"], ["Like bricks, cement, wood, steel.", "Must be strong and durable.", "The answer is Materials used to construct houses."]),
            q("Why is proper drainage important?", "To remove wastewater safely", ["To remove wastewater safely", "For decoration", "No reason", "To waste water"], ["Prevents flooding and diseases.", "Keeps house clean and dry.", "The answer is To remove wastewater safely."])
        ])
    ])
])

# CHAPTER 9: Sweet Home
ch9 = c("evs_sweet_home", "Sweet Home", 9, "🏡", "Making our home beautiful", [
    l("BEGINNER", [
        s(1, [
            q("What makes a house a home?", "Love and care of family", ["Love and care of family", "Only furniture", "Only paint", "Only size"], ["It's not just a building.", "Family makes it special.", "The answer is Love and care of family."]),
            q("How can you keep your home clean?", "By not littering and cleaning regularly", ["By not littering and cleaning regularly", "By making it dirty", "By throwing garbage everywhere", "By never cleaning"], ["Put things in their place.", "Clean up after yourself.", "The answer is By not littering and cleaning regularly."]),
            q("What should you do with your toys after playing?", "Put them back in their place", ["Put them back in their place", "Leave them scattered", "Throw them away", "Break them"], ["Keeps room tidy.", "Easy to find next time.", "The answer is Put them back in their place."]),
            q("Why should we have plants at home?", "They make air fresh and look beautiful", ["They make air fresh and look beautiful", "They make mess", "They are useless", "They take space"], ["Plants give oxygen.", "They make home look green.", "The answer is They make air fresh and look beautiful."]),
            q("What is furniture?", "Things like chairs, tables, beds", ["Things like chairs, tables, beds", "Food items", "Clothes", "Toys"], ["We use them daily.", "They make home comfortable.", "The answer is Things like chairs, tables, beds."]),
            q("Why should we switch off lights when not needed?", "To save electricity", ["To save electricity", "To waste energy", "No reason", "To make it dark"], ["Saves money and energy.", "Good for environment.", "The answer is To save electricity."]),
            q("What should you do if something breaks at home?", "Tell parents to fix it", ["Tell parents to fix it", "Hide it", "Break more things", "Ignore it"], ["Broken things can be dangerous.", "Adults can repair or replace them.", "The answer is Tell parents to fix it."]),
            q("How can you help keep your home tidy?", "Keep your room organized", ["Keep your room organized", "Make more mess", "Never clean", "Throw things around"], ["Put clothes in cupboard.", "Keep books on shelf.", "The answer is Keep your room organized."]),
            q("What makes a home comfortable?", "Clean, organized, and loving environment", ["Clean, organized, and loving environment", "Dirty and messy", "Fighting always", "No furniture"], ["When everything is in place.", "When family is happy together.", "The answer is Clean, organized, and loving environment."]),
            q("Why should we respect our home?", "It protects and shelters us", ["It protects and shelters us", "It's not important", "No reason", "To waste it"], ["It keeps us safe and comfortable.", "We should take care of it.", "The answer is It protects and shelters us."])
        ]),
        s(2, [
            q("What is decoration?", "Making home look beautiful", ["Making home look beautiful", "Making it dirty", "Breaking things", "Wasting money"], ["Using colors, pictures, and ornaments.", "Makes home pleasant.", "The answer is Making home look beautiful."]),
            q("Why should we open windows in morning?", "To let fresh air and sunlight in", ["To let fresh air and sunlight in", "To let mosquitoes in", "To make it cold", "No reason"], ["Fresh air is healthy.", "Sunlight kills germs.", "The answer is To let fresh air and sunlight in."]),
            q("What should you do before entering home?", "Remove shoes or clean them", ["Remove shoes or clean them", "Walk with dirty shoes", "Make floor dirty", "Never clean shoes"], ["Keeps floor clean.", "Prevents bringing dirt inside.", "The answer is Remove shoes or clean them."]),
            q("How can you make your room beautiful?", "Keep it clean and decorate nicely", ["Keep it clean and decorate nicely", "Make it messy", "Break things", "Never organize"], ["Arrange things properly.", "Add some colorful items.", "The answer is Keep it clean and decorate nicely."]),
            q("What is a family photo?", "Picture of family members together", ["Picture of family members together", "A painting", "A mirror", "A window"], ["Shows happy memories.", "Displayed on walls.", "The answer is Picture of family members together."]),
            q("Why should we not waste water at home?", "Water is precious and limited", ["Water is precious and limited", "Water is unlimited", "No reason", "To waste it"], ["Many people don't have enough water.", "We should use it carefully.", "The answer is Water is precious and limited."]),
            q("What should you do with old newspapers?", "Recycle or reuse them", ["Recycle or reuse them", "Throw on floor", "Burn them inside", "Waste them"], ["Can be used for many purposes.", "Recycling helps environment.", "The answer is Recycle or reuse them."]),
            q("How can you help in keeping kitchen clean?", "Put dishes in sink after eating", ["Put dishes in sink after eating", "Leave dishes on table", "Make more mess", "Never help"], ["Small help makes big difference.", "Shows responsibility.", "The answer is Put dishes in sink after eating."]),
            q("What is a welcome mat?", "Mat at door to clean shoes", ["Mat at door to clean shoes", "A bed", "A table", "A chair"], ["Wipe your feet on it.", "Keeps dirt outside.", "The answer is Mat at door to clean shoes."]),
            q("Why is it good to have a study area at home?", "To focus on homework and learning", ["To focus on homework and learning", "To play games", "To watch TV", "To sleep"], ["Quiet place helps concentration.", "All study materials in one place.", "The answer is To focus on homework and learning."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is interior design?", "Art of decorating inside of house", ["Art of decorating inside of house", "Building houses", "Painting outside", "Gardening"], ["Makes spaces beautiful and functional.", "Chooses colors, furniture, and layout.", "The answer is Art of decorating inside of house."]),
            q("What is home maintenance?", "Regular care and repair of house", ["Regular care and repair of house", "Breaking things", "Ignoring problems", "Never fixing anything"], ["Prevents bigger problems later.", "Keeps home in good condition.", "The answer is Regular care and repair of house."]),
            q("What is energy conservation at home?", "Using electricity and resources wisely", ["Using electricity and resources wisely", "Wasting all energy", "Never turning off lights", "Using maximum power"], ["Turn off appliances when not in use.", "Use energy-efficient devices.", "The answer is Using electricity and resources wisely."]),
            q("What is a home garden?", "Growing plants at home", ["Growing plants at home", "A park", "A shop", "A school"], ["Can grow flowers or vegetables.", "Makes home beautiful and provides fresh produce.", "The answer is Growing plants at home."]),
            q("What is waste segregation?", "Separating different types of waste", ["Separating different types of waste", "Mixing all waste", "Not throwing waste", "Burning waste"], ["Wet waste, dry waste, recyclables separately.", "Helps in proper disposal and recycling.", "The answer is Separating different types of waste."]),
            q("What is a fire extinguisher?", "Device to put out small fires", ["Device to put out small fires", "A decoration", "A toy", "A light"], ["Important safety equipment.", "Should be kept in accessible place.", "The answer is Device to put out small fires."]),
            q("What is home security?", "Keeping home safe from intruders", ["Keeping home safe from intruders", "Leaving doors open", "No locks", "Inviting strangers"], ["Lock doors and windows.", "Be careful about who enters.", "The answer is Keeping home safe from intruders."]),
            q("What is a first aid kit?", "Box with medical supplies for emergencies", ["Box with medical supplies for emergencies", "A toy box", "A tool box", "A lunch box"], ["Has bandages, medicines, antiseptic.", "Every home should have one.", "The answer is Box with medical supplies for emergencies."]),
            q("What is home insurance?", "Protection against damage or loss", ["Protection against damage or loss", "A decoration", "A game", "A food"], ["Helps financially if house is damaged.", "Covers theft, fire, natural disasters.", "The answer is Protection against damage or loss."]),
            q("What is a smart home?", "Home with automated technology", ["Home with automated technology", "A very intelligent house", "A school", "A library"], ["Lights, temperature controlled by devices.", "Makes life more convenient.", "The answer is Home with automated technology."])
        ]),
        s(2, [
            q("What is feng shui?", "Ancient art of arranging spaces harmoniously", ["Ancient art of arranging spaces harmoniously", "A type of food", "A game", "A sport"], ["Believes arrangement affects energy flow.", "Aims to create balance and positivity.", "The answer is Ancient art of arranging spaces harmoniously."]),
            q("What is minimalism in home design?", "Living with less, keeping only essentials", ["Living with less, keeping only essentials", "Having too many things", "Never cleaning", "Hoarding items"], ["Simple, clutter-free spaces.", "Focus on quality over quantity.", "The answer is Living with less, keeping only essentials."]),
            q("What is a carbon footprint of a home?", "Amount of greenhouse gases it produces", ["Amount of greenhouse gases it produces", "Footprints on floor", "Size of house", "Number of rooms"], ["From electricity, heating, and appliances.", "Reducing it helps environment.", "The answer is Amount of greenhouse gases it produces."]),
            q("What is home automation?", "Using technology to control home functions", ["Using technology to control home functions", "Manual work", "No technology", "Old methods"], ["Control lights, temperature, security remotely.", "Makes home more efficient.", "The answer is Using technology to control home functions."]),
            q("What is upcycling?", "Creating new items from old materials", ["Creating new items from old materials", "Throwing things away", "Buying new things", "Wasting materials"], ["Old bottles become vases.", "Reduces waste creatively.", "The answer is Creating new items from old materials."]),
            q("What is a home emergency plan?", "Plan for what to do in emergencies", ["Plan for what to do in emergencies", "A party plan", "A game plan", "A study plan"], ["Know exits, meeting points, emergency numbers.", "Practice fire drills.", "The answer is Plan for what to do in emergencies."]),
            q("What is natural lighting?", "Using sunlight instead of electric lights", ["Using sunlight instead of electric lights", "Artificial lights", "No light", "Candles only"], ["Windows and skylights bring sunlight.", "Saves energy and is healthier.", "The answer is Using sunlight instead of electric lights."]),
            q("What is a compost bin?", "Container for making compost from waste", ["Container for making compost from waste", "A trash can", "A toy box", "A water tank"], ["Kitchen waste becomes fertilizer.", "Good for garden and environment.", "The answer is Container for making compost from waste."]),
            q("What is home organization?", "System for arranging and storing things", ["System for arranging and storing things", "Making mess", "Random placement", "No system"], ["Everything has its place.", "Easy to find what you need.", "The answer is System for arranging and storing things."]),
            q("What makes a home sustainable?", "Using eco-friendly practices and materials", ["Using eco-friendly practices and materials", "Wasting resources", "Polluting environment", "Using harmful chemicals"], ["Solar panels, rainwater harvesting, recycling.", "Reduces environmental impact.", "The answer is Using eco-friendly practices and materials."])
        ])
    ])
])

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Add chapters 8 and 9
data['chapters'].extend([ch8, ch9])

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 8: Houses We Live In (40 questions)")
print(f"✓ Added Chapter 9: Sweet Home (40 questions)")
print(f"✓ Total chapters now: {len(data['chapters'])}")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])}/21 chapters ({len(data['chapters'])*100//21}%)")
print("\nContinuing with chapters 10-11...")
