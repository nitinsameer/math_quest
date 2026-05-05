# -*- coding: utf-8 -*-
import json

def create_question(question, answer, options, hints):
    return {"question": question, "correctAnswer": answer, "options": options, "hints": hints}

def create_set(set_number, questions):
    return {"setNumber": set_number, "questions": questions}

def create_level(level_name, sets):
    return {"level": level_name, "sets": sets}

def create_chapter(chapter_id, chapter_name, chapter_number, icon, subtitle, color_hex, bg_color_hex, levels):
    return {
        "chapterId": chapter_id,
        "chapterName": chapter_name,
        "chapterNumber": chapter_number,
        "icon": icon,
        "subtitle": subtitle,
        "colorHex": color_hex,
        "backgroundColorHex": bg_color_hex,
        "levels": levels
    }

# Chapter 6: Food We Eat
ch6_b1 = [
    create_question("Which food gives us energy?", "Carbohydrates like rice and bread", ["Carbohydrates like rice and bread", "Only water", "Only air", "Stones"], ["These foods make you feel full.", "They give you power to play and study.", "The answer is Carbohydrates like rice and bread."]),
    create_question("Which food helps build strong muscles?", "Proteins like eggs and dal", ["Proteins like eggs and dal", "Only sweets", "Only water", "Only fruits"], ["Bodybuilders eat lots of this.", "It helps repair your body.", "The answer is Proteins like eggs and dal."]),
    create_question("Which food keeps you healthy?", "Fruits and vegetables", ["Fruits and vegetables", "Only chips", "Only candy", "Only soda"], ["They have vitamins and minerals.", "They come in many colors.", "The answer is Fruits and vegetables."]),
    create_question("What should you drink to stay hydrated?", "Water", ["Water", "Only soda", "Only juice", "Only milk"], ["Your body needs it every day.", "It has no color, taste, or smell.", "The answer is Water."]),
    create_question("Which food is good for your bones?", "Milk and dairy products", ["Milk and dairy products", "Only bread", "Only rice", "Only sweets"], ["They have calcium.", "Cheese and yogurt are examples.", "The answer is Milk and dairy products."]),
    create_question("What should you do before eating?", "Wash your hands", ["Wash your hands", "Play with dirt", "Touch garbage", "Never wash"], ["Germs on hands can make you sick.", "Use soap and water.", "The answer is Wash your hands."]),
    create_question("How many meals should you eat daily?", "Three main meals", ["Three main meals", "Only one", "Ten meals", "No meals"], ["Breakfast, lunch, and dinner.", "You can have healthy snacks too.", "The answer is Three main meals."]),
    create_question("Which is a healthy snack?", "Fresh fruits", ["Fresh fruits", "Chips", "Candy", "Soda"], ["It's natural and nutritious.", "Apples, bananas, and oranges are examples.", "The answer is Fresh fruits."]),
    create_question("Why should you eat breakfast?", "It gives energy for the day", ["It gives energy for the day", "It's not important", "To waste time", "To feel sleepy"], ["It's the first meal after sleeping.", "It helps you concentrate in school.", "The answer is It gives energy for the day."]),
    create_question("What are junk foods?", "Foods with little nutrition", ["Foods with little nutrition", "Very healthy foods", "Fruits and vegetables", "Home-cooked meals"], ["Like chips, candy, and fast food.", "They taste good but aren't healthy.", "The answer is Foods with little nutrition."])
]

ch6_b2 = [
    create_question("Which vitamin do we get from sunlight?", "Vitamin D", ["Vitamin D", "Vitamin A", "Vitamin C", "Vitamin B"], ["It helps your bones grow strong.", "Your skin makes it when sun shines on you.", "The answer is Vitamin D."]),
    create_question("Which fruit is rich in Vitamin C?", "Orange", ["Orange", "Banana", "Apple", "Grapes"], ["It's citrus and tangy.", "It helps fight colds.", "The answer is Orange."]),
    create_question("What happens if you eat too many sweets?", "Tooth decay and health problems", ["Tooth decay and health problems", "You become healthier", "Nothing happens", "You grow taller"], ["Sugar is bad for teeth.", "Too much can cause diseases.", "The answer is Tooth decay and health problems."]),
    create_question("Which food group includes rice and wheat?", "Cereals or grains", ["Cereals or grains", "Fruits", "Vegetables", "Dairy"], ["They are staple foods.", "Bread, pasta, and roti are made from them.", "The answer is Cereals or grains."]),
    create_question("Why should we eat colorful vegetables?", "Different colors have different nutrients", ["Different colors have different nutrients", "They look pretty only", "No reason", "They taste bad"], ["Red, green, yellow vegetables are all good.", "Each color provides different vitamins.", "The answer is Different colors have different nutrients."]),
    create_question("What is a balanced diet?", "Eating all types of food in right amounts", ["Eating all types of food in right amounts", "Eating only one food", "Not eating anything", "Eating only sweets"], ["It includes proteins, carbs, fats, vitamins.", "Your body needs variety.", "The answer is Eating all types of food in right amounts."]),
    create_question("Which food helps you see better in dark?", "Carrots (Vitamin A)", ["Carrots (Vitamin A)", "Bread", "Rice", "Sweets"], ["They are orange colored.", "They have Vitamin A for eyes.", "The answer is Carrots (Vitamin A)."]),
    create_question("Why is fiber important?", "Helps digestion", ["Helps digestion", "Makes you sick", "Has no use", "Stops growth"], ["It's in fruits, vegetables, and whole grains.", "It keeps your stomach healthy.", "The answer is Helps digestion."]),
    create_question("What should you avoid eating too much?", "Salt and sugar", ["Salt and sugar", "Fruits", "Vegetables", "Water"], ["Too much can cause health problems.", "Use them in moderation.", "The answer is Salt and sugar."]),
    create_question("Why should food be cooked properly?", "To kill germs and make it safe", ["To kill germs and make it safe", "To waste time", "To make it taste bad", "No reason"], ["Heat kills harmful bacteria.", "It also makes food easier to digest.", "The answer is To kill germs and make it safe."])
]

ch6_pro1 = [
    create_question("What are the main food groups?", "Carbohydrates, proteins, fats, vitamins, minerals", ["Carbohydrates, proteins, fats, vitamins, minerals", "Only sweets", "Only one type", "Only junk food"], ["Each group has a specific function.", "A balanced diet includes all groups.", "The answer is Carbohydrates, proteins, fats, vitamins, minerals."]),
    create_question("What is malnutrition?", "Not getting enough proper nutrition", ["Not getting enough proper nutrition", "Eating too much", "Being very healthy", "Exercising a lot"], ["It can cause weakness and diseases.", "Both too little and wrong food cause it.", "The answer is Not getting enough proper nutrition."]),
    create_question("What are essential amino acids?", "Building blocks of protein body can't make", ["Building blocks of protein body can't make", "Types of carbohydrates", "Types of fats", "Types of vitamins"], ["You must get them from food.", "They help build and repair tissues.", "The answer is Building blocks of protein body can't make."]),
    create_question("What is the function of fats in diet?", "Provide energy and help absorb vitamins", ["Provide energy and help absorb vitamins", "Only make you sick", "Have no function", "Only taste good"], ["Healthy fats are important.", "They protect organs and keep you warm.", "The answer is Provide energy and help absorb vitamins."]),
    create_question("What are antioxidants?", "Substances that protect cells from damage", ["Substances that protect cells from damage", "Harmful chemicals", "Types of germs", "Types of diseases"], ["Found in colorful fruits and vegetables.", "They fight harmful molecules in body.", "The answer is Substances that protect cells from damage."]),
    create_question("What is food preservation?", "Methods to keep food fresh longer", ["Methods to keep food fresh longer", "Wasting food", "Making food bad", "Throwing food away"], ["Like refrigeration, drying, or canning.", "It prevents spoilage and waste.", "The answer is Methods to keep food fresh longer."]),
    create_question("What is food poisoning?", "Illness from eating contaminated food", ["Illness from eating contaminated food", "A healthy condition", "A type of nutrition", "A cooking method"], ["Caused by bacteria or toxins in food.", "Symptoms include stomach pain and vomiting.", "The answer is Illness from eating contaminated food."]),
    create_question("What are probiotics?", "Good bacteria that help digestion", ["Good bacteria that help digestion", "Bad germs", "Types of vitamins", "Types of minerals"], ["Found in yogurt and fermented foods.", "They keep your gut healthy.", "The answer is Good bacteria that help digestion."]),
    create_question("What is the glycemic index?", "How quickly food raises blood sugar", ["How quickly food raises blood sugar", "How food tastes", "How food looks", "How food smells"], ["Low GI foods are better for steady energy.", "High GI foods cause quick sugar spikes.", "The answer is How quickly food raises blood sugar."]),
    create_question("Why is breakfast called the most important meal?", "It breaks overnight fast and fuels body", ["It breaks overnight fast and fuels body", "It's not important", "It's just a tradition", "No special reason"], ["Your body needs energy after sleeping.", "It improves concentration and performance.", "The answer is It breaks overnight fast and fuels body."])
]

ch6_pro2 = [
    create_question("What are micronutrients?", "Vitamins and minerals needed in small amounts", ["Vitamins and minerals needed in small amounts", "Large food portions", "Types of proteins", "Types of carbohydrates"], ["Though needed in tiny amounts, they're essential.", "Deficiency can cause serious problems.", "The answer is Vitamins and minerals needed in small amounts."]),
    create_question("What is anemia?", "Lack of iron causing low red blood cells", ["Lack of iron causing low red blood cells", "Too much energy", "A type of food", "A cooking method"], ["Makes you feel tired and weak.", "Eating iron-rich foods helps prevent it.", "The answer is Lack of iron causing low red blood cells."]),
    create_question("What are trans fats?", "Unhealthy fats that should be avoided", ["Unhealthy fats that should be avoided", "Very healthy fats", "Types of proteins", "Types of vitamins"], ["Found in fried and processed foods.", "They increase risk of heart disease.", "The answer is Unhealthy fats that should be avoided."]),
    create_question("What is the food pyramid?", "Guide showing how much of each food to eat", ["Guide showing how much of each food to eat", "A building", "A game", "A toy"], ["Base has foods to eat most.", "Top has foods to eat least.", "The answer is Guide showing how much of each food to eat."]),
    create_question("What are empty calories?", "Foods with energy but no nutrients", ["Foods with energy but no nutrients", "Very nutritious foods", "Foods with no calories", "Healthy foods"], ["Like soda and candy.", "They fill you up but don't nourish you.", "The answer is Foods with energy but no nutrients."]),
    create_question("What is lactose intolerance?", "Inability to digest milk sugar", ["Inability to digest milk sugar", "Loving milk", "A type of allergy", "A disease"], ["Causes stomach problems after drinking milk.", "Some people lack the enzyme to break down lactose.", "The answer is Inability to digest milk sugar."]),
    create_question("What are whole grains?", "Grains with all parts intact", ["Grains with all parts intact", "Broken grains", "White flour", "Processed grains"], ["Like brown rice and whole wheat.", "They have more fiber and nutrients.", "The answer is Grains with all parts intact."]),
    create_question("What is portion control?", "Eating the right amount of food", ["Eating the right amount of food", "Eating as much as possible", "Never eating", "Wasting food"], ["Not too much, not too little.", "It helps maintain healthy weight.", "The answer is Eating the right amount of food."]),
    create_question("What are food allergies?", "Immune system reacting to certain foods", ["Immune system reacting to certain foods", "Liking all foods", "Disliking some foods", "A cooking method"], ["Common ones are nuts, eggs, and shellfish.", "Can cause serious reactions.", "The answer is Immune system reacting to certain foods."]),
    create_question("Why is chewing food important?", "Breaks down food and aids digestion", ["Breaks down food and aids digestion", "Makes eating slower only", "Has no purpose", "Makes food taste bad"], ["Saliva starts digestion in mouth.", "Smaller pieces are easier for stomach.", "The answer is Breaks down food and aids digestion."])
]

chapter_6 = create_chapter(
    "evs_food_we_eat",
    "Food We Eat",
    6,
    "🍎",
    "Healthy eating habits",
    "0xFF059669",
    "0xFFD1FAE5",
    [
        create_level("BEGINNER", [create_set(1, ch6_b1), create_set(2, ch6_b2)]),
        create_level("PRO", [create_set(1, ch6_pro1), create_set(2, ch6_pro2)])
    ]
)

# Chapter 7: We All Need Water
ch7_b1 = [
    create_question("Why do we need water?", "To stay alive and healthy", ["To stay alive and healthy", "Just for fun", "It's not needed", "Only for plants"], ["Your body is mostly made of water.", "You can't live more than few days without it.", "The answer is To stay alive and healthy."]),
    create_question("How much of Earth is covered with water?", "About 70%", ["About 70%", "10%", "50%", "90%"], ["Most of Earth looks blue from space.", "But most of it is salty ocean water.", "The answer is About 70%."]),
    create_question("Which water is safe to drink?", "Clean, fresh water", ["Clean, fresh water", "Dirty water", "Sea water", "Pond water"], ["It should be clear and pure.", "Boiling or filtering makes it safe.", "The answer is Clean, fresh water."]),
    create_question("What are the sources of water?", "Rivers, lakes, wells, rain", ["Rivers, lakes, wells, rain", "Only clouds", "Only ocean", "Only ice"], ["We get water from many places.", "Some is on surface, some underground.", "The answer is Rivers, lakes, wells, rain."]),
    create_question("Why should we save water?", "It's limited and precious", ["It's limited and precious", "It's unlimited", "It's not important", "To waste it"], ["Fresh water is becoming scarce.", "Many people don't have enough.", "The answer is It's limited and precious."]),
    create_question("What happens if you don't drink enough water?", "You get dehydrated", ["You get dehydrated", "Nothing happens", "You become stronger", "You grow taller"], ["You feel thirsty, tired, and dizzy.", "Your body needs water to work properly.", "The answer is You get dehydrated."]),
    create_question("How can you save water at home?", "Turn off taps when not needed", ["Turn off taps when not needed", "Keep taps running", "Waste water", "Never use water"], ["Don't let water run while brushing teeth.", "Fix leaking taps quickly.", "The answer is Turn off taps when not needed."]),
    create_question("What is rainwater?", "Water that falls from clouds", ["Water that falls from clouds", "Water from tap", "Water from well", "Water from river"], ["It's fresh and pure.", "It fills rivers, lakes, and groundwater.", "The answer is Water that falls from clouds."]),
    create_question("Why can't we drink sea water?", "It's too salty", ["It's too salty", "It's too sweet", "It's too cold", "It's too hot"], ["Salt water makes you more thirsty.", "It can make you sick.", "The answer is It's too salty."]),
    create_question("What do plants need water for?", "To grow and make food", ["To grow and make food", "Just for fun", "They don't need it", "To look pretty"], ["They absorb it through roots.", "Water helps carry nutrients.", "The answer is To grow and make food."])
]

ch7_b2 = [
    create_question("What is the water cycle?", "How water moves in nature", ["How water moves in nature", "A bicycle", "A game", "A toy"], ["Water evaporates, forms clouds, and rains.", "It keeps repeating forever.", "The answer is How water moves in nature."]),
    create_question("What is evaporation?", "Water turning into vapor", ["Water turning into vapor", "Water freezing", "Water boiling", "Water flowing"], ["Sun heats water and it goes into air.", "You can't see water vapor.", "The answer is Water turning into vapor."]),
    create_question("What are clouds made of?", "Tiny water droplets", ["Tiny water droplets", "Cotton", "Smoke", "Dust"], ["Water vapor cools and forms droplets.", "They float in the sky.", "The answer is Tiny water droplets."]),
    create_question("What is groundwater?", "Water stored underground", ["Water stored underground", "Water in clouds", "Water in ocean", "Water in rivers"], ["It's in spaces between rocks and soil.", "Wells tap into this water.", "The answer is Water stored underground."]),
    create_question("How can we purify water?", "Boiling, filtering, or treating", ["Boiling, filtering, or treating", "Making it dirty", "Adding mud", "Never cleaning"], ["Boiling kills germs.", "Filters remove impurities.", "The answer is Boiling, filtering, or treating."]),
    create_question("What is a drought?", "Long period without rain", ["Long period without rain", "Too much rain", "Normal weather", "A type of cloud"], ["Land becomes dry and cracked.", "Crops fail and water becomes scarce.", "The answer is Long period without rain."]),
    create_question("What is a flood?", "Too much water covering land", ["Too much water covering land", "No water", "Normal water level", "A type of rain"], ["Happens when it rains too much.", "Rivers overflow their banks.", "The answer is Too much water covering land."]),
    create_question("Why is water called universal solvent?", "It dissolves many substances", ["It dissolves many substances", "It's found everywhere", "It's colorless", "It's tasteless"], ["Sugar, salt dissolve in water.", "It can carry nutrients and waste.", "The answer is It dissolves many substances."]),
    create_question("What are the three states of water?", "Solid (ice), liquid (water), gas (vapor)", ["Solid (ice), liquid (water), gas (vapor)", "Only liquid", "Only solid", "Only gas"], ["Ice is frozen water.", "Steam is water vapor.", "The answer is Solid (ice), liquid (water), gas (vapor)."]),
    create_question("How much water should you drink daily?", "About 6-8 glasses", ["About 6-8 glasses", "Only 1 glass", "No water", "100 glasses"], ["Your body needs regular water intake.", "More if you exercise or it's hot.", "The answer is About 6-8 glasses."])
]

ch7_pro1 = [
    create_question("What is water pollution?", "Contamination of water bodies", ["Contamination of water bodies", "Clean water", "Pure water", "Healthy water"], ["Caused by waste, chemicals, and sewage.", "Makes water unsafe for use.", "The answer is Contamination of water bodies."]),
    create_question("What is the water table?", "Level of groundwater below surface", ["Level of groundwater below surface", "A furniture", "A type of table", "A game"], ["It rises and falls with rain and use.", "Wells must reach below this level.", "The answer is Level of groundwater below surface."]),
    create_question("What is desalination?", "Removing salt from sea water", ["Removing salt from sea water", "Adding salt to water", "Cleaning water", "Boiling water"], ["Makes sea water drinkable.", "It's expensive but useful in dry areas.", "The answer is Removing salt from sea water."]),
    create_question("What is condensation?", "Water vapor turning back to liquid", ["Water vapor turning back to liquid", "Water evaporating", "Water freezing", "Water melting"], ["Happens when vapor cools down.", "You see it as dew or on cold glass.", "The answer is Water vapor turning back to liquid."]),
    create_question("What is precipitation?", "Water falling from sky as rain, snow, etc.", ["Water falling from sky as rain, snow, etc.", "Water evaporating", "Water flowing", "Water freezing"], ["Includes rain, snow, sleet, and hail.", "It's part of the water cycle.", "The answer is Water falling from sky as rain, snow, etc."]),
    create_question("What are aquifers?", "Underground layers holding water", ["Underground layers holding water", "Types of fish", "Types of clouds", "Types of rain"], ["They are like underground reservoirs.", "Important source of fresh water.", "The answer is Underground layers holding water."]),
    create_question("What is water conservation?", "Using water wisely and not wasting", ["Using water wisely and not wasting", "Wasting water", "Polluting water", "Ignoring water"], ["Everyone should practice it.", "Small actions make big difference.", "The answer is Using water wisely and not wasting."]),
    create_question("What is hard water?", "Water with high mineral content", ["Water with high mineral content", "Frozen water", "Very cold water", "Difficult to get water"], ["Has calcium and magnesium.", "Doesn't lather easily with soap.", "The answer is Water with high mineral content."]),
    create_question("What is soft water?", "Water with low mineral content", ["Water with low mineral content", "Liquid water", "Warm water", "Easy to get water"], ["Lathers easily with soap.", "Better for washing.", "The answer is Water with low mineral content."]),
    create_question("What is a watershed?", "Area where water drains to same place", ["Area where water drains to same place", "A place to wash", "A type of dam", "A water tank"], ["All rain in this area flows to one river or lake.", "It's like a water collection zone.", "The answer is Area where water drains to same place."])
]

ch7_pro2 = [
    create_question("What is eutrophication?", "Excess nutrients causing algae growth", ["Excess nutrients causing algae growth", "Water purification", "Water conservation", "Water evaporation"], ["Happens when fertilizers enter water.", "Algae use up oxygen, killing fish.", "The answer is Excess nutrients causing algae growth."]),
    create_question("What is the hydrological cycle?", "Continuous movement of water on Earth", ["Continuous movement of water on Earth", "A type of bicycle", "A water pump", "A water filter"], ["Also called the water cycle.", "Involves evaporation, condensation, precipitation.", "The answer is Continuous movement of water on Earth."]),
    create_question("What are wetlands?", "Areas where land is covered with water", ["Areas where land is covered with water", "Dry deserts", "Mountain tops", "Cities"], ["Like swamps, marshes, and bogs.", "Important for biodiversity and water filtration.", "The answer is Areas where land is covered with water."]),
    create_question("What is water scarcity?", "Lack of sufficient water resources", ["Lack of sufficient water resources", "Too much water", "Normal water supply", "Water everywhere"], ["Affects billions of people worldwide.", "Caused by overuse, pollution, and climate change.", "The answer is Lack of sufficient water resources."]),
    create_question("What is rainwater harvesting?", "Collecting and storing rainwater", ["Collecting and storing rainwater", "Wasting rainwater", "Polluting rainwater", "Ignoring rainwater"], ["Can be used for various purposes.", "Reduces dependence on other sources.", "The answer is Collecting and storing rainwater."]),
    create_question("What is a dam?", "Barrier built across river to store water", ["Barrier built across river to store water", "A type of fish", "A water animal", "A water plant"], ["Creates a reservoir behind it.", "Used for water supply and electricity.", "The answer is Barrier built across river to store water."]),
    create_question("What is irrigation?", "Supplying water to crops", ["Supplying water to crops", "Drinking water", "Wasting water", "Polluting water"], ["Helps grow food in dry areas.", "Uses canals, sprinklers, or drip systems.", "The answer is Supplying water to crops."]),
    create_question("What is the importance of water in body?", "Regulates temperature, transports nutrients", ["Regulates temperature, transports nutrients", "Only for drinking", "No importance", "Only for washing"], ["About 60% of your body is water.", "Every cell needs water to function.", "The answer is Regulates temperature, transports nutrients."]),
    create_question("What is water footprint?", "Total water used to produce goods", ["Total water used to produce goods", "Footprint in water", "A water mark", "A water stain"], ["Everything we use requires water to make.", "Reducing it helps conserve water.", "The answer is Total water used to produce goods."]),
    create_question("What are the effects of water pollution?", "Harms health, kills aquatic life, damages ecosystem", ["Harms health, kills aquatic life, damages ecosystem", "Makes water better", "No effects", "Helps environment"], ["Contaminated water spreads diseases.", "Pollutants poison fish and plants.", "The answer is Harms health, kills aquatic life, damages ecosystem."])
]

chapter_7 = create_chapter(
    "evs_need_water",
    "We All Need Water",
    7,
    "💧",
    "Importance of water",
    "0xFF059669",
    "0xFFD1FAE5",
    [
        create_level("BEGINNER", [create_set(1, ch7_b1), create_set(2, ch7_b2)]),
        create_level("PRO", [create_set(1, ch7_pro1), create_set(2, ch7_pro2)])
    ]
)

# Read existing file and add chapters
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    evs_data = json.load(f)

evs_data['chapters'].extend([chapter_6, chapter_7])

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(evs_data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 6: Food We Eat")
print(f"✓ Added Chapter 7: We All Need Water")
print(f"✓ Total chapters now: {len(evs_data['chapters'])}")
print(f"✓ Total questions: {len(evs_data['chapters']) * 40}")
print(f"✓ Progress: {len(evs_data['chapters'])}/21 chapters complete ({len(evs_data['chapters'])*100//21}%)")
