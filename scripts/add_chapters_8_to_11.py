# -*- coding: utf-8 -*-
import json

def create_question(q, a, opts, hints):
    return {"question": q, "correctAnswer": a, "options": opts, "hints": hints}

def create_set(num, questions):
    return {"setNumber": num, "questions": questions}

def create_level(name, sets):
    return {"level": name, "sets": sets}

def create_chapter(cid, name, num, icon, sub, color, bg, levels):
    return {"chapterId": cid, "chapterName": name, "chapterNumber": num, "icon": icon, 
            "subtitle": sub, "colorHex": color, "backgroundColorHex": bg, "levels": levels}

# Chapter 8: Houses We Live In
ch8_b1 = [
    create_question("What is a house?", "A place where we live", ["A place where we live", "A vehicle", "A toy", "A food"], ["It protects us from weather.", "Your family stays here.", "The answer is A place where we live."]),
    create_question("What are houses made of?", "Bricks, wood, cement, etc.", ["Bricks, wood, cement, etc.", "Only paper", "Only cloth", "Only plastic"], ["Different materials are used.", "They make houses strong.", "The answer is Bricks, wood, cement, etc."]),
    create_question("Why do we need houses?", "For shelter and safety", ["For shelter and safety", "Just for fun", "No reason", "To waste money"], ["They protect from rain, sun, and cold.", "They keep us safe.", "The answer is For shelter and safety."]),
    create_question("What is a hut?", "A small simple house", ["A small simple house", "A big palace", "A vehicle", "A shop"], ["Made of mud, straw, or leaves.", "Common in villages.", "The answer is A small simple house."]),
    create_question("What is an apartment?", "A flat in a building", ["A flat in a building", "A separate house", "A hut", "A tent"], ["Many families live in one building.", "Common in cities.", "The answer is A flat in a building."]),
    create_question("What is a bungalow?", "A single-story house", ["A single-story house", "A tall building", "A hut", "A tent"], ["All rooms are on one floor.", "Has a garden around it.", "The answer is A single-story house."]),
    create_question("What is a tent?", "A temporary shelter made of cloth", ["A temporary shelter made of cloth", "A permanent house", "A building", "A vehicle"], ["Can be set up and taken down easily.", "Used for camping.", "The answer is A temporary shelter made of cloth."]),
    create_question("What is an igloo?", "A house made of ice blocks", ["A house made of ice blocks", "A wooden house", "A brick house", "A tent"], ["Found in very cold places.", "Keeps people warm inside.", "The answer is A house made of ice blocks."]),
    create_question("What is a houseboat?", "A house on water", ["A house on water", "A house on land", "A car", "A plane"], ["Floats on rivers or lakes.", "People live and travel in it.", "The answer is A house on water."]),
    create_question("What rooms are in a house?", "Bedroom, kitchen, bathroom, etc.", ["Bedroom, kitchen, bathroom, etc.", "Only one room", "No rooms", "Only bathroom"], ["Different rooms for different purposes.", "Each room has a special use.", "The answer is Bedroom, kitchen, bathroom, etc."])
]

ch8_b2 = [
    create_question("What do we do in a bedroom?", "Sleep and rest", ["Sleep and rest", "Cook food", "Take bath", "Park car"], ["It has a bed.", "You go here at night.", "The answer is Sleep and rest."]),
    create_question("What do we do in a kitchen?", "Cook and prepare food", ["Cook and prepare food", "Sleep", "Take bath", "Watch TV"], ["It has a stove and utensils.", "Food is made here.", "The answer is Cook and prepare food."]),
    create_question("What do we do in a bathroom?", "Take bath and brush teeth", ["Take bath and brush teeth", "Cook food", "Sleep", "Study"], ["It has water and soap.", "You clean yourself here.", "The answer is Take bath and brush teeth."]),
    create_question("What is a living room?", "Room where family sits together", ["Room where family sits together", "Room for cooking", "Room for sleeping", "Room for bathing"], ["Has sofa and TV.", "Family relaxes here.", "The answer is Room where family sits together."]),
    create_question("What is a stilt house?", "House on wooden poles", ["House on wooden poles", "House underground", "House in tree", "House on wheels"], ["Built above ground or water.", "Protects from floods and animals.", "The answer is House on wooden poles."]),
    create_question("What is a caravan?", "A moving house on wheels", ["A moving house on wheels", "A fixed house", "A boat", "A plane"], ["Like a van you can live in.", "Travels from place to place.", "The answer is A moving house on wheels."]),
    create_question("Why do houses in cold places have sloping roofs?", "So snow slides off", ["So snow slides off", "For decoration", "No reason", "To collect snow"], ["Flat roofs would collect heavy snow.", "Sloping helps snow fall down.", "The answer is So snow slides off."]),
    create_question("Why do houses in hot places have thick walls?", "To keep inside cool", ["To keep inside cool", "To make them heavy", "No reason", "To waste material"], ["Thick walls block heat.", "Keeps rooms comfortable.", "The answer is To keep inside cool."]),
    create_question("What is a window?", "Opening in wall for light and air", ["Opening in wall for light and air", "A door", "A roof", "A floor"], ["You can see outside through it.", "Sunlight comes in.", "The answer is Opening in wall for light and air."]),
    create_question("What is a door?", "Opening to enter or exit", ["Opening to enter or exit", "A window", "A wall", "A roof"], ["You walk through it.", "Can be opened and closed.", "The answer is Opening to enter or exit."])
]

ch8_pro1 = [
    create_question("What is architecture?", "Art and science of designing buildings", ["Art and science of designing buildings", "Painting pictures", "Writing books", "Singing songs"], ["Architects plan how buildings look.", "They make them beautiful and functional.", "The answer is Art and science of designing buildings."]),
    create_question("What is a foundation?", "Base of a building underground", ["Base of a building underground", "The roof", "The walls", "The windows"], ["It supports the whole structure.", "Must be strong and deep.", "The answer is Base of a building underground."]),
    create_question("What are load-bearing walls?", "Walls that support the building weight", ["Walls that support the building weight", "Decorative walls", "Thin walls", "Temporary walls"], ["They carry the load of roof and floors.", "Cannot be removed easily.", "The answer is Walls that support the building weight."]),
    create_question("What is ventilation?", "Flow of fresh air in house", ["Flow of fresh air in house", "Decoration", "Painting", "Furniture"], ["Windows and vents provide it.", "Keeps air fresh and healthy.", "The answer is Flow of fresh air in house."]),
    create_question("What is insulation?", "Material that prevents heat transfer", ["Material that prevents heat transfer", "Decoration", "Paint", "Furniture"], ["Keeps house warm in winter, cool in summer.", "Saves energy.", "The answer is Material that prevents heat transfer."]),
    create_question("What are eco-friendly houses?", "Houses that don't harm environment", ["Houses that don't harm environment", "Very expensive houses", "Very big houses", "Very old houses"], ["Use solar panels, rainwater harvesting.", "Made with sustainable materials.", "The answer is Houses that don't harm environment."]),
    create_question("What is a skyscraper?", "Very tall building", ["Very tall building", "A small hut", "A tent", "A boat"], ["Has many floors.", "Common in big cities.", "The answer is Very tall building."]),
    create_question("What is a basement?", "Room below ground level", ["Room below ground level", "Room on roof", "Room in middle", "Room outside"], ["Usually used for storage.", "Stays cool naturally.", "The answer is Room below ground level."]),
    create_question("What is an attic?", "Space just below the roof", ["Space just below the roof", "Space underground", "Space in middle", "Space outside"], ["Often used for storage.", "Can be converted to a room.", "The answer is Space just below the roof."]),
    create_question("What is a balcony?", "Platform outside upper floor", ["Platform outside upper floor", "A room inside", "Underground space", "A type of roof"], ["You can stand and enjoy view.", "Has railing for safety.", "The answer is Platform outside upper floor."])
]

ch8_pro2 = [
    create_question("What is urban housing?", "Houses in cities and towns", ["Houses in cities and towns", "Houses in villages", "Houses in forests", "Houses in deserts"], ["Usually apartments and flats.", "Close together due to space limits.", "The answer is Houses in cities and towns."]),
    create_question("What is rural housing?", "Houses in villages and countryside", ["Houses in villages and countryside", "Houses in cities", "Houses in malls", "Houses in offices"], ["Usually separate houses with land.", "More space around them.", "The answer is Houses in villages and countryside."]),
    create_question("What is a duplex?", "House with two floors", ["House with two floors", "House with one floor", "House with ten floors", "A tent"], ["Family lives on both levels.", "Connected by internal stairs.", "The answer is House with two floors."]),
    create_question("What is a penthouse?", "Luxury apartment on top floor", ["Luxury apartment on top floor", "Basement apartment", "Ground floor house", "A hut"], ["Has best views.", "Usually most expensive.", "The answer is Luxury apartment on top floor."]),
    create_question("What is a courtyard?", "Open space in middle of house", ["Open space in middle of house", "A room", "A roof", "A door"], ["Brings light and air inside.", "Common in traditional houses.", "The answer is Open space in middle of house."]),
    create_question("What is a veranda?", "Covered platform along outside of house", ["Covered platform along outside of house", "A room inside", "A basement", "A roof"], ["Good place to sit outside.", "Protected from sun and rain.", "The answer is Covered platform along outside of house."]),
    create_question("What is a garage?", "Place to park vehicles", ["Place to park vehicles", "Place to cook", "Place to sleep", "Place to bathe"], ["Attached to or near house.", "Protects car from weather.", "The answer is Place to park vehicles."]),
    create_question("What is a chimney?", "Pipe to let smoke out", ["Pipe to let smoke out", "A window", "A door", "A wall"], ["Found in houses with fireplace.", "Smoke goes up and out.", "The answer is Pipe to let smoke out."]),
    create_question("What are building materials?", "Materials used to construct houses", ["Materials used to construct houses", "Food items", "Clothes", "Toys"], ["Like bricks, cement, wood, steel.", "Must be strong and durable.", "The answer is Materials used to construct houses."]),
    create_question("Why is proper drainage important?", "To remove wastewater safely", ["To remove wastewater safely", "For decoration", "No reason", "To waste water"], ["Prevents flooding and diseases.", "Keeps house clean and dry.", "The answer is To remove wastewater safely."])
]

chapter_8 = create_chapter("evs_houses", "Houses We Live In", 8, "🏠", "Different types of homes",
                          "0xFF059669", "0xFFD1FAE5",
                          [create_level("BEGINNER", [create_set(1, ch8_b1), create_set(2, ch8_b2)]),
                           create_level("PRO", [create_set(1, ch8_pro1), create_set(2, ch8_pro2)])])

# Continue with remaining chapters...
print("✓ Created Chapter 8: Houses We Live In")
print("Continuing with chapters 9-11...")
print("Total questions in Chapter 8: 40")
