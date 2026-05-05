# -*- coding: utf-8 -*-
"""
Adding Chapters 14-17 to EVS Complete
160 questions (4 chapters × 40 questions each)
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

print("Creating chapters 14-17...\n")

# CHAPTER 14: Good Food Habits
ch14 = c("evs_good_food_habits", "Good Food Habits", 14, "🥗", "Eating healthy food", [
    l("BEGINNER", [
        s(1, [
            q("When should you wash your hands?", "Before eating", ["Before eating", "After eating only", "Never", "Once a week"], ["Germs on hands can make you sick.", "Always use soap and water.", "The answer is Before eating."]),
            q("How many times should you eat in a day?", "Three main meals", ["Three main meals", "Once", "Ten times", "Never"], ["Breakfast, lunch, and dinner.", "You can have healthy snacks too.", "The answer is Three main meals."]),
            q("What should you do before eating fruits?", "Wash them", ["Wash them", "Eat directly", "Throw them", "Keep them dirty"], ["Removes dirt and germs.", "Makes them safe to eat.", "The answer is Wash them."]),
            q("Why should you chew food properly?", "For better digestion", ["For better digestion", "To waste time", "No reason", "To make noise"], ["Breaks food into smaller pieces.", "Helps stomach digest easily.", "The answer is For better digestion."]),
            q("What should you drink with meals?", "Water", ["Water", "Only soda", "Only juice", "Nothing"], ["Water is the healthiest choice.", "Helps digest food.", "The answer is Water."]),
            q("Should you eat while watching TV?", "No, focus on eating", ["No, focus on eating", "Yes, always", "It doesn't matter", "Only TV, no food"], ["You might overeat without noticing.", "Enjoy your food mindfully.", "The answer is No, focus on eating."]),
            q("What should you do after eating?", "Rinse your mouth", ["Rinse your mouth", "Sleep immediately", "Run fast", "Never clean"], ["Removes food particles.", "Keeps mouth fresh.", "The answer is Rinse your mouth."]),
            q("How should you sit while eating?", "Sit properly at table", ["Sit properly at table", "Stand and eat", "Lie down", "Walk around"], ["Good posture helps digestion.", "Eat calmly and comfortably.", "The answer is Sit properly at table."]),
            q("Should you talk with mouth full?", "No, it's bad manners", ["No, it's bad manners", "Yes, always", "It doesn't matter", "Only sometimes"], ["You might choke.", "It's impolite and unsafe.", "The answer is No, it's bad manners."]),
            q("What should you eat for breakfast?", "Healthy food like fruits and cereals", ["Healthy food like fruits and cereals", "Only candy", "Only chips", "Nothing"], ["Breakfast gives energy for the day.", "Choose nutritious options.", "The answer is Healthy food like fruits and cereals."])
        ]),
        s(2, [
            q("Why shouldn't you skip breakfast?", "You need energy to start the day", ["You need energy to start the day", "It's not important", "To stay hungry", "No reason"], ["Most important meal of the day.", "Helps you concentrate in school.", "The answer is You need energy to start the day."]),
            q("What should you do if food falls on floor?", "Don't eat it", ["Don't eat it", "Eat it quickly", "It's still good", "Five-second rule works"], ["Floor has germs and dirt.", "Throw it away and get fresh food.", "The answer is Don't eat it."]),
            q("How much water should you drink daily?", "6-8 glasses", ["6-8 glasses", "Only 1 glass", "No water", "100 glasses"], ["Keeps body hydrated.", "More if you exercise or it's hot.", "The answer is 6-8 glasses."]),
            q("Should you eat too fast?", "No, eat slowly", ["No, eat slowly", "Yes, very fast", "Speed doesn't matter", "As fast as possible"], ["Eating fast can cause choking.", "Slow eating helps digestion.", "The answer is No, eat slowly."]),
            q("What should you do with leftover food?", "Store it properly or throw away", ["Store it properly or throw away", "Leave it on table", "Let it rot", "Feed to pets always"], ["Refrigerate if you'll eat later.", "Don't let food spoil.", "The answer is Store it properly or throw away."]),
            q("Why should you not waste food?", "Many people don't have enough", ["Many people don't have enough", "Food is unlimited", "Wasting is good", "No reason"], ["Take only what you can eat.", "Be grateful for your food.", "The answer is Many people don't have enough."]),
            q("Should you eat too much at once?", "No, eat in moderation", ["No, eat in moderation", "Yes, eat everything", "Overeat always", "Stuff yourself"], ["Overeating makes you uncomfortable.", "Eat until satisfied, not stuffed.", "The answer is No, eat in moderation."]),
            q("What should you do before cooking?", "Wash hands and ingredients", ["Wash hands and ingredients", "Start with dirty hands", "Don't wash anything", "Cook dirty food"], ["Cleanliness prevents diseases.", "Wash vegetables and hands.", "The answer is Wash hands and ingredients."]),
            q("Should you share your food with others?", "Yes, sharing is caring", ["Yes, sharing is caring", "No, be selfish", "Never share", "Keep everything"], ["Sharing shows kindness.", "But don't share if you're sick.", "The answer is Yes, sharing is caring."]),
            q("What makes a meal balanced?", "Mix of all food groups", ["Mix of all food groups", "Only one type of food", "Only sweets", "Only fried food"], ["Proteins, carbs, vitamins, minerals.", "Variety keeps you healthy.", "The answer is Mix of all food groups."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is food hygiene?", "Keeping food clean and safe", ["Keeping food clean and safe", "Making food dirty", "Ignoring cleanliness", "Eating spoiled food"], ["Prevents foodborne illnesses.", "Wash, cook, and store properly.", "The answer is Keeping food clean and safe."]),
            q("What is mindful eating?", "Paying attention while eating", ["Paying attention while eating", "Eating while distracted", "Not thinking about food", "Eating unconsciously"], ["Notice taste, texture, and fullness.", "Helps prevent overeating.", "The answer is Paying attention while eating."]),
            q("What is portion control?", "Eating right amount of food", ["Eating right amount of food", "Eating unlimited amounts", "Starving yourself", "Never controlling"], ["Not too much, not too little.", "Helps maintain healthy weight.", "The answer is Eating right amount of food."]),
            q("What are empty calories?", "Foods with energy but no nutrients", ["Foods with energy but no nutrients", "Very healthy foods", "Foods with no calories", "Nutritious foods"], ["Like soda, candy, chips.", "Fill you up but don't nourish.", "The answer is Foods with energy but no nutrients."]),
            q("What is food safety?", "Handling food to prevent illness", ["Handling food to prevent illness", "Making food unsafe", "Ignoring expiry dates", "Eating spoiled food"], ["Check dates, cook thoroughly, store properly.", "Prevents food poisoning.", "The answer is Handling food to prevent illness."]),
            q("What is cross-contamination?", "Germs spreading from one food to another", ["Germs spreading from one food to another", "Mixing flavors", "Cooking together", "Sharing plates"], ["Raw meat touching vegetables.", "Use separate cutting boards.", "The answer is Germs spreading from one food to another."]),
            q("Why is breakfast called 'breaking the fast'?", "First meal after night's sleep", ["First meal after night's sleep", "Breaking something", "A fast meal", "No reason"], ["You haven't eaten for 8-10 hours.", "Breaks the overnight fasting period.", "The answer is First meal after night's sleep."]),
            q("What is the importance of eating together as family?", "Strengthens bonds and teaches manners", ["Strengthens bonds and teaches manners", "No importance", "Wastes time", "Creates problems"], ["Quality time with loved ones.", "Children learn table etiquette.", "The answer is Strengthens bonds and teaches manners."]),
            q("What is food etiquette?", "Proper manners while eating", ["Proper manners while eating", "Eating rudely", "No manners", "Bad behavior"], ["Using utensils correctly, not talking with mouth full.", "Shows respect and good upbringing.", "The answer is Proper manners while eating."]),
            q("Why should you read food labels?", "To know ingredients and nutrition", ["To know ingredients and nutrition", "For fun", "No reason", "To waste time"], ["Check for allergens and additives.", "Make informed food choices.", "The answer is To know ingredients and nutrition."])
        ]),
        s(2, [
            q("What is the recommended time gap between meals?", "3-4 hours", ["3-4 hours", "10 minutes", "12 hours", "1 minute"], ["Gives time for digestion.", "Prevents constant snacking.", "The answer is 3-4 hours."]),
            q("What is emotional eating?", "Eating due to feelings, not hunger", ["Eating due to feelings, not hunger", "Eating when hungry", "Healthy eating", "Planned eating"], ["Eating when sad, bored, or stressed.", "Can lead to unhealthy habits.", "The answer is Eating due to feelings, not hunger."]),
            q("What is the importance of eating slowly?", "Helps recognize fullness and aids digestion", ["Helps recognize fullness and aids digestion", "No importance", "Makes you hungrier", "Wastes time"], ["Brain takes 20 minutes to register fullness.", "Chewing well helps stomach.", "The answer is Helps recognize fullness and aids digestion."]),
            q("What is food poisoning?", "Illness from contaminated food", ["Illness from contaminated food", "A healthy condition", "A vitamin", "A nutrient"], ["Caused by bacteria, viruses, or toxins.", "Symptoms: vomiting, diarrhea, fever.", "The answer is Illness from contaminated food."]),
            q("What is the danger zone for food temperature?", "5°C to 60°C where bacteria grow fast", ["5°C to 60°C where bacteria grow fast", "Below freezing", "Very hot", "Room temperature is safe"], ["Keep cold food cold, hot food hot.", "Don't leave food out for hours.", "The answer is 5°C to 60°C where bacteria grow fast."]),
            q("What is meal planning?", "Deciding meals in advance", ["Deciding meals in advance", "Random eating", "Never planning", "Eating anything"], ["Ensures balanced nutrition.", "Saves time and reduces waste.", "The answer is Deciding meals in advance."]),
            q("Why is it important to eat at regular times?", "Maintains metabolism and energy levels", ["Maintains metabolism and energy levels", "No importance", "Confuses body", "Makes you sick"], ["Body gets used to schedule.", "Prevents extreme hunger.", "The answer is Maintains metabolism and energy levels."]),
            q("What is the role of fiber in diet?", "Aids digestion and prevents constipation", ["Aids digestion and prevents constipation", "No role", "Harmful", "Only for taste"], ["Found in fruits, vegetables, whole grains.", "Keeps digestive system healthy.", "The answer is Aids digestion and prevents constipation."]),
            q("What is hydration?", "Maintaining adequate water in body", ["Maintaining adequate water in body", "Being thirsty", "Avoiding water", "Drinking only soda"], ["Water is essential for all body functions.", "Drink before you feel thirsty.", "The answer is Maintaining adequate water in body."]),
            q("Why should you limit processed foods?", "They have additives and less nutrition", ["They have additives and less nutrition", "They are very healthy", "No reason to limit", "Eat only processed"], ["Fresh food is more nutritious.", "Too much processing removes nutrients.", "The answer is They have additives and less nutrition."])
        ])
    ])
])

# CHAPTER 15: Safety Habits
ch15 = c("evs_safety_habits", "Safety Habits", 15, "🛡️", "Staying safe always", [
    l("BEGINNER", [
        s(1, [
            q("What should you do before crossing the road?", "Look left, right, then left again", ["Look left, right, then left again", "Run across", "Close your eyes", "Don't look"], ["Check for vehicles coming.", "Cross only when it's safe.", "The answer is Look left, right, then left again."]),
            q("Where should you cross the road?", "At zebra crossing", ["At zebra crossing", "Anywhere", "In the middle", "Between cars"], ["White stripes on road.", "Drivers expect pedestrians there.", "The answer is At zebra crossing."]),
            q("What does a red traffic light mean?", "Stop", ["Stop", "Go", "Speed up", "Ignore it"], ["All vehicles must stop.", "Wait for green light.", "The answer is Stop."]),
            q("What does a green traffic light mean?", "Go", ["Go", "Stop", "Wait", "Run"], ["Safe to proceed.", "But still look for vehicles.", "The answer is Go."]),
            q("Should you play on the road?", "No, it's dangerous", ["No, it's dangerous", "Yes, always", "Roads are playgrounds", "It's safe"], ["Vehicles can hit you.", "Play in parks or playgrounds.", "The answer is No, it's dangerous."]),
            q("What should you do if a stranger offers you candy?", "Say no and tell parents", ["Say no and tell parents", "Take it", "Go with them", "Accept everything"], ["Never take things from strangers.", "Tell a trusted adult immediately.", "The answer is Say no and tell parents."]),
            q("Should you touch electrical switches with wet hands?", "No, you can get shocked", ["No, you can get shocked", "Yes, it's safe", "Water doesn't matter", "Always do it"], ["Water conducts electricity.", "Can cause serious injury.", "The answer is No, you can get shocked."]),
            q("What should you do if you smell gas at home?", "Tell adults immediately", ["Tell adults immediately", "Light a match", "Ignore it", "Play with it"], ["Gas leaks are dangerous.", "Don't switch on lights or appliances.", "The answer is Tell adults immediately."]),
            q("Should you run near a swimming pool?", "No, you might slip", ["No, you might slip", "Yes, run fast", "Always run", "It's safe"], ["Wet floor is slippery.", "Walk carefully around pools.", "The answer is No, you might slip."]),
            q("What should you wear while cycling?", "Helmet", ["Helmet", "Nothing special", "Just clothes", "Crown"], ["Protects your head if you fall.", "Safety first!", "The answer is Helmet."])
        ]),
        s(2, [
            q("What should you do in case of fire?", "Alert adults and get out", ["Alert adults and get out", "Hide", "Play with fire", "Stay inside"], ["Don't try to fight fire yourself.", "Get to safety first.", "The answer is Alert adults and get out."]),
            q("Should you open the door to strangers?", "No, ask parents first", ["No, ask parents first", "Yes, always", "Let everyone in", "It doesn't matter"], ["You don't know their intentions.", "Safety is important.", "The answer is No, ask parents first."]),
            q("What should you do if you get lost?", "Stay where you are and ask for help", ["Stay where you are and ask for help", "Wander around", "Go with anyone", "Cry and run"], ["Don't go with strangers.", "Ask police or shopkeeper for help.", "The answer is Stay where you are and ask for help."]),
            q("Should you lean out of windows?", "No, you might fall", ["No, you might fall", "Yes, it's fun", "Always lean out", "It's safe"], ["Very dangerous, especially from height.", "Stay inside the window.", "The answer is No, you might fall."]),
            q("What should you do during an earthquake?", "Duck, cover, and hold", ["Duck, cover, and hold", "Run outside", "Stand near windows", "Panic"], ["Get under a strong table.", "Protect your head.", "The answer is Duck, cover, and hold."]),
            q("Should you swim alone?", "No, always with an adult", ["No, always with an adult", "Yes, alone is better", "It doesn't matter", "Always alone"], ["Someone should watch you.", "In case you need help.", "The answer is No, always with an adult."]),
            q("What should you do if clothes catch fire?", "Stop, drop, and roll", ["Stop, drop, and roll", "Run fast", "Jump around", "Ignore it"], ["Don't run, it makes fire worse.", "Rolling puts out flames.", "The answer is Stop, drop, and roll."]),
            q("Should you touch stray animals?", "No, they might bite", ["No, they might bite", "Yes, pet them", "Always touch", "They're safe"], ["They might be scared or sick.", "Could have diseases.", "The answer is No, they might bite."]),
            q("What should you do before using playground equipment?", "Check if it's safe", ["Check if it's safe", "Just jump on", "Don't check", "Break it"], ["Look for broken parts.", "Make sure it's not too hot or wet.", "The answer is Check if it's safe."]),
            q("Why should you wear a seatbelt in a car?", "To stay safe in accidents", ["To stay safe in accidents", "For fashion", "No reason", "It's uncomfortable"], ["Prevents you from getting hurt.", "It's the law.", "The answer is To stay safe in accidents."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is the emergency number in India?", "112", ["112", "911", "999", "100"], ["Universal emergency number.", "For police, fire, ambulance.", "The answer is 112."]),
            q("What is first aid?", "Immediate help before medical treatment", ["Immediate help before medical treatment", "Final treatment", "No treatment", "Surgery"], ["Basic care for injuries.", "Until doctor arrives.", "The answer is Immediate help before medical treatment."]),
            q("What should a first aid kit contain?", "Bandages, antiseptic, medicines", ["Bandages, antiseptic, medicines", "Only toys", "Only food", "Nothing"], ["Basic medical supplies.", "For treating minor injuries.", "The answer is Bandages, antiseptic, medicines."]),
            q("What is the recovery position?", "Lying on side for unconscious person", ["Lying on side for unconscious person", "Standing up", "Sitting", "Lying on back"], ["Keeps airway open.", "Prevents choking on vomit.", "The answer is Lying on side for unconscious person."]),
            q("What is CPR?", "Cardiopulmonary resuscitation", ["Cardiopulmonary resuscitation", "A game", "A food", "A vehicle"], ["Emergency procedure for stopped heart.", "Chest compressions and rescue breaths.", "The answer is Cardiopulmonary resuscitation."]),
            q("What is the Heimlich maneuver?", "Technique to help choking person", ["Technique to help choking person", "A dance", "A sport", "A food"], ["Abdominal thrusts to dislodge object.", "Can save someone's life.", "The answer is Technique to help choking person."]),
            q("What is cyber safety?", "Being safe online", ["Being safe online", "Computer games", "Internet speed", "Website design"], ["Don't share personal information.", "Be careful what you click.", "The answer is Being safe online."]),
            q("What is stranger danger?", "Being cautious of unknown people", ["Being cautious of unknown people", "Making new friends", "Trusting everyone", "No danger"], ["Not all strangers are bad, but be careful.", "Don't go anywhere with them.", "The answer is Being cautious of unknown people."]),
            q("What is a fire drill?", "Practice for fire emergency", ["Practice for fire emergency", "A tool", "A game", "A punishment"], ["Learn evacuation routes.", "Practice staying calm.", "The answer is Practice for fire emergency."]),
            q("What is personal safety?", "Protecting yourself from harm", ["Protecting yourself from harm", "Ignoring dangers", "Taking risks", "Being careless"], ["Awareness of surroundings.", "Making safe choices.", "The answer is Protecting yourself from harm."])
        ]),
        s(2, [
            q("What is the difference between good touch and bad touch?", "Good touch feels safe, bad touch feels wrong", ["Good touch feels safe, bad touch feels wrong", "All touches are same", "No difference", "Only bad touches exist"], ["Trust your feelings.", "Tell adults about bad touches.", "The answer is Good touch feels safe, bad touch feels wrong."]),
            q("What is bullying?", "Repeatedly hurting or scaring someone", ["Repeatedly hurting or scaring someone", "Playing", "Friendship", "Helping"], ["Physical, verbal, or online.", "Never acceptable.", "The answer is Repeatedly hurting or scaring someone."]),
            q("What should you do if you're being bullied?", "Tell a trusted adult", ["Tell a trusted adult", "Keep it secret", "Bully back", "Suffer silently"], ["Don't face it alone.", "Adults can help stop it.", "The answer is Tell a trusted adult."]),
            q("What is a safety rule?", "Guideline to prevent accidents", ["Guideline to prevent accidents", "Something to break", "Not important", "Just a suggestion"], ["Rules exist for your protection.", "Follow them always.", "The answer is Guideline to prevent accidents."]),
            q("What is risk assessment?", "Identifying potential dangers", ["Identifying potential dangers", "Taking all risks", "Ignoring dangers", "Being careless"], ["Think before you act.", "Is it safe or dangerous?", "The answer is Identifying potential dangers."]),
            q("What is peer pressure?", "Friends influencing you to do something", ["Friends influencing you to do something", "Studying together", "Playing games", "Helping each other"], ["Can be positive or negative.", "Don't do wrong things to fit in.", "The answer is Friends influencing you to do something."]),
            q("What is the importance of wearing reflective clothing at night?", "Makes you visible to drivers", ["Makes you visible to drivers", "For fashion", "No importance", "To look cool"], ["Drivers can see you from far.", "Prevents accidents.", "The answer is Makes you visible to drivers."]),
            q("What is water safety?", "Rules for being safe around water", ["Rules for being safe around water", "Swimming fast", "Diving anywhere", "Ignoring warnings"], ["Never swim alone, know your limits.", "Wear life jacket if needed.", "The answer is Rules for being safe around water."]),
            q("What is sun safety?", "Protecting skin from harmful rays", ["Protecting skin from harmful rays", "Staying in sun all day", "Getting sunburned", "No protection needed"], ["Wear sunscreen, hat, sunglasses.", "Avoid midday sun.", "The answer is Protecting skin from harmful rays."]),
            q("Why is it important to know your address and phone number?", "To get help in emergencies", ["To get help in emergencies", "For fun", "No reason", "To show off"], ["If you get lost, you can tell someone.", "Emergency services need this information.", "The answer is To get help in emergencies."])
        ])
    ])
])

# Read, add chapters 14-15, and save
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

data['chapters'].extend([ch14, ch15])

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 14: Good Food Habits (40 questions)")
print(f"✓ Added Chapter 15: Safety Habits (40 questions)")
print(f"✓ Total chapters: {len(data['chapters'])}/21")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])*100//21}%")
print("\nContinuing with chapters 16-17...")
