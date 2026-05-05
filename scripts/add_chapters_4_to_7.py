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

# Chapter 4: Growing Up
ch4_b1 = [
    create_question("What happens as you grow up?", "You become taller and stronger", ["You become taller and stronger", "You become smaller", "Nothing changes", "You stay the same"], ["Look at your old photos.", "You can reach higher shelves now than before.", "The answer is You become taller and stronger."]),
    create_question("What do babies do most of the time?", "Sleep and drink milk", ["Sleep and drink milk", "Go to school", "Play sports", "Drive cars"], ["Babies are very small and need lots of rest.", "They can't eat solid food yet.", "The answer is Sleep and drink milk."]),
    create_question("When do your milk teeth fall out?", "When you are around 6-7 years old", ["When you are around 6-7 years old", "Never", "When you are 20", "When you are 1 year old"], ["It happens when you start going to school.", "New permanent teeth grow in their place.", "The answer is When you are around 6-7 years old."]),
    create_question("What can you do now that you couldn't as a baby?", "Walk, talk, and eat by yourself", ["Walk, talk, and eat by yourself", "Nothing new", "Only sleep", "Only cry"], ["Babies need help with everything.", "You've learned many skills as you grew.", "The answer is Walk, talk, and eat by yourself."]),
    create_question("Who takes care of babies?", "Parents and family", ["Parents and family", "Babies take care of themselves", "Nobody", "Only doctors"], ["Babies can't do anything alone.", "They need love and care all the time.", "The answer is Parents and family."]),
    create_question("What should you eat to grow healthy?", "Nutritious food like fruits and vegetables", ["Nutritious food like fruits and vegetables", "Only candy", "Only chips", "Only ice cream"], ["Healthy food gives you energy and strength.", "Fruits and vegetables have vitamins.", "The answer is Nutritious food like fruits and vegetables."]),
    create_question("How do you learn new things?", "By practicing and trying", ["By practicing and trying", "By sleeping only", "By not doing anything", "By giving up"], ["The more you practice, the better you get.", "Everyone makes mistakes while learning.", "The answer is By practicing and trying."]),
    create_question("What changes in your body as you grow?", "You get taller and heavier", ["You get taller and heavier", "You get smaller", "Nothing changes", "You lose body parts"], ["Your clothes become tight as you grow.", "You need bigger shoes every year.", "The answer is You get taller and heavier."]),
    create_question("Why is sleep important for growing children?", "It helps body grow and rest", ["It helps body grow and rest", "It's not important", "It makes you lazy", "It stops growth"], ["Your body repairs itself while you sleep.", "Children need more sleep than adults.", "The answer is It helps body grow and rest."]),
    create_question("What is a milestone in growing up?", "An important achievement", ["An important achievement", "A stone on the road", "A type of food", "A game"], ["Like learning to walk or read.", "It shows you're developing well.", "The answer is An important achievement."])
]

ch4_b2 = [
    create_question("At what age do children start walking?", "Around 1 year old", ["Around 1 year old", "At birth", "At 10 years", "At 20 years"], ["Babies crawl first, then stand, then walk.", "It happens when they are toddlers.", "The answer is Around 1 year old."]),
    create_question("What do you need to grow strong bones?", "Milk and calcium-rich food", ["Milk and calcium-rich food", "Only water", "Only bread", "Only sweets"], ["Dairy products are good for bones.", "Calcium makes bones strong.", "The answer is Milk and calcium-rich food."]),
    create_question("How do you become independent?", "By learning to do things yourself", ["By learning to do things yourself", "By always asking for help", "By never trying", "By staying dependent"], ["Start with small tasks like tying shoelaces.", "Practice makes you confident.", "The answer is By learning to do things yourself."]),
    create_question("What happens to your voice as you grow?", "It may change and become different", ["It may change and become different", "It stays exactly the same", "It disappears", "It becomes silent"], ["Boys' voices especially change during teenage.", "Everyone's voice matures over time.", "The answer is It may change and become different."]),
    create_question("Why do you need to exercise?", "To stay fit and healthy", ["To stay fit and healthy", "To become lazy", "To get sick", "To waste time"], ["Exercise makes your muscles strong.", "It keeps your heart healthy too.", "The answer is To stay fit and healthy."]),
    create_question("What is puberty?", "When your body starts changing to adult", ["When your body starts changing to adult", "A type of disease", "A kind of food", "A game"], ["It happens during teenage years.", "Your body prepares to become an adult.", "The answer is When your body starts changing to adult."]),
    create_question("How can you track your growth?", "Measure height and weight regularly", ["Measure height and weight regularly", "Never measure", "Only guess", "It can't be tracked"], ["Parents mark your height on the wall.", "Doctors check your growth at checkups.", "The answer is Measure height and weight regularly."]),
    create_question("What responsibilities increase as you grow?", "Homework, chores, and self-care", ["Homework, chores, and self-care", "Nothing increases", "Only playing", "Only sleeping"], ["Older children help more at home.", "You learn to take care of yourself.", "The answer is Homework, chores, and self-care."]),
    create_question("Why do children need vaccinations?", "To protect from diseases", ["To protect from diseases", "To make them sick", "For no reason", "To hurt them"], ["Vaccines help your body fight germs.", "They keep you safe from serious illnesses.", "The answer is To protect from diseases."]),
    create_question("What emotional changes happen while growing?", "You understand feelings better", ["You understand feelings better", "No changes", "You become emotionless", "You forget everything"], ["You learn to control your emotions.", "You become more mature in thinking.", "The answer is You understand feelings better."])
]

ch4_pro1 = [
    create_question("What are the stages of human life?", "Infancy, childhood, adolescence, adulthood, old age", ["Infancy, childhood, adolescence, adulthood, old age", "Only childhood", "Only adulthood", "Only two stages"], ["Life has many phases from birth to old age.", "Each stage has different characteristics.", "The answer is Infancy, childhood, adolescence, adulthood, old age."]),
    create_question("What is adolescence?", "The teenage years between childhood and adulthood", ["The teenage years between childhood and adulthood", "Being a baby", "Being very old", "Being an adult"], ["It's when you're around 10-19 years old.", "Many physical and emotional changes happen.", "The answer is The teenage years between childhood and adulthood."]),
    create_question("Why do growth rates differ among children?", "Genetics and nutrition affect growth", ["Genetics and nutrition affect growth", "All children grow exactly the same", "Growth is random", "It doesn't differ"], ["Some children are naturally taller due to parents' height.", "Good food helps you reach your potential.", "The answer is Genetics and nutrition affect growth."]),
    create_question("What is the growth spurt?", "Rapid increase in height during puberty", ["Rapid increase in height during puberty", "Stopping growth", "Shrinking in size", "Staying the same"], ["Teenagers suddenly grow much taller.", "It happens because of hormones.", "The answer is Rapid increase in height during puberty."]),
    create_question("How does the brain develop as you grow?", "It forms more connections and learns", ["It forms more connections and learns", "It stops working", "It gets smaller", "It doesn't change"], ["Your brain is like a muscle that gets stronger.", "Learning new things creates brain pathways.", "The answer is It forms more connections and learns."]),
    create_question("What role do hormones play in growth?", "They control body changes and development", ["They control body changes and development", "They do nothing", "They stop growth", "They are harmful"], ["Growth hormone helps you get taller.", "Other hormones cause puberty changes.", "The answer is They control body changes and development."]),
    create_question("Why is proper nutrition critical during growth?", "Body needs nutrients to develop properly", ["Body needs nutrients to develop properly", "Nutrition doesn't matter", "Any food is fine", "You don't need food"], ["Proteins help build muscles and tissues.", "Vitamins and minerals support all body functions.", "The answer is Body needs nutrients to develop properly."]),
    create_question("What is motor skill development?", "Learning to control body movements", ["Learning to control body movements", "Learning to read", "Learning math", "Learning languages"], ["Fine motor skills are small movements like writing.", "Gross motor skills are big movements like running.", "The answer is Learning to control body movements."]),
    create_question("How does social development occur?", "Through interactions with others", ["Through interactions with others", "By staying alone", "By avoiding people", "It doesn't occur"], ["Playing with friends teaches cooperation.", "You learn social rules and empathy.", "The answer is Through interactions with others."]),
    create_question("What is cognitive development?", "Growth in thinking and understanding", ["Growth in thinking and understanding", "Physical growth only", "No development", "Getting weaker"], ["Your ability to solve problems improves.", "You can think more logically as you grow.", "The answer is Growth in thinking and understanding."])
]

ch4_pro2 = [
    create_question("What factors influence healthy growth?", "Genetics, nutrition, exercise, and sleep", ["Genetics, nutrition, exercise, and sleep", "Only genetics", "Only food", "Nothing influences it"], ["Many things work together for good health.", "You can control some factors like diet and exercise.", "The answer is Genetics, nutrition, exercise, and sleep."]),
    create_question("Why do permanent teeth replace milk teeth?", "Milk teeth are too small for growing jaw", ["Milk teeth are too small for growing jaw", "For no reason", "Milk teeth are bad", "It's a mistake"], ["Your jaw gets bigger as you grow.", "Permanent teeth are larger and stronger.", "The answer is Milk teeth are too small for growing jaw."]),
    create_question("What is emotional maturity?", "Ability to handle feelings responsibly", ["Ability to handle feelings responsibly", "Being emotionless", "Always crying", "Never feeling anything"], ["Mature people control their reactions.", "They understand and express emotions well.", "The answer is Ability to handle feelings responsibly."]),
    create_question("How does language development progress?", "From sounds to words to sentences", ["From sounds to words to sentences", "Suddenly knowing everything", "Never learning to talk", "Backwards"], ["Babies coo, then say words, then make sentences.", "Practice and listening help you learn.", "The answer is From sounds to words to sentences."]),
    create_question("What is the importance of play in development?", "It teaches skills and creativity", ["It teaches skills and creativity", "It's just wasting time", "It has no importance", "It's only for fun"], ["Play helps develop imagination.", "You learn problem-solving through games.", "The answer is It teaches skills and creativity."]),
    create_question("Why do growth charts exist?", "To track if child is developing normally", ["To track if child is developing normally", "To compare and compete", "To make children feel bad", "For no reason"], ["Doctors use them to check health.", "They show if growth is on track.", "The answer is To track if child is developing normally."]),
    create_question("What is self-esteem and why does it matter?", "How you feel about yourself; affects confidence", ["How you feel about yourself; affects confidence", "Not important", "Only for adults", "A type of food"], ["Good self-esteem helps you try new things.", "It affects your happiness and success.", "The answer is How you feel about yourself; affects confidence."]),
    create_question("How do peer relationships change with age?", "Friends become more important", ["Friends become more important", "They become less important", "No change", "You stop having friends"], ["Teenagers especially value friendships.", "You learn from friends and share experiences.", "The answer is Friends become more important."]),
    create_question("What is the role of curiosity in learning?", "It motivates you to explore and discover", ["It motivates you to explore and discover", "It's bad", "It should be stopped", "It has no role"], ["Curious children ask questions and learn more.", "Wondering 'why' leads to knowledge.", "The answer is It motivates you to explore and discover."]),
    create_question("Why is it important to accept your growth pace?", "Everyone develops at their own rate", ["Everyone develops at their own rate", "You should worry constantly", "You should compare always", "It's not important"], ["Some children grow faster, some slower.", "Both are normal and healthy.", "The answer is Everyone develops at their own rate."])
]

chapter_4 = create_chapter(
    "evs_growing_up",
    "Growing Up",
    4,
    "🌱",
    "Changes as we grow",
    "0xFF059669",
    "0xFFD1FAE5",
    [
        create_level("BEGINNER", [create_set(1, ch4_b1), create_set(2, ch4_b2)]),
        create_level("PRO", [create_set(1, ch4_pro1), create_set(2, ch4_pro2)])
    ]
)

# Chapter 5: How Our Body Works
ch5_b1 = [
    create_question("What does your heart do?", "Pumps blood through your body", ["Pumps blood through your body", "Helps you think", "Digests food", "Helps you breathe"], ["It beats all day and night.", "You can feel it beating in your chest.", "The answer is Pumps blood through your body."]),
    create_question("What do lungs do?", "Help you breathe air", ["Help you breathe air", "Digest food", "Pump blood", "Help you see"], ["You have two lungs in your chest.", "They take in oxygen and remove carbon dioxide.", "The answer is Help you breathe air."]),
    create_question("What does your stomach do?", "Breaks down food", ["Breaks down food", "Pumps blood", "Helps you breathe", "Helps you think"], ["Food goes here after you swallow.", "It mixes food with special juices.", "The answer is Breaks down food."]),
    create_question("What do bones do?", "Give shape and support to body", ["Give shape and support to body", "Help you digest", "Help you breathe", "Make you think"], ["They are hard and strong.", "They protect your organs inside.", "The answer is Give shape and support to body."]),
    create_question("What do muscles do?", "Help you move", ["Help you move", "Help you think", "Help you see", "Help you hear"], ["They pull on bones to create movement.", "You have muscles all over your body.", "The answer is Help you move."]),
    create_question("What does your brain do?", "Controls everything in your body", ["Controls everything in your body", "Only helps you walk", "Only helps you eat", "Does nothing"], ["It's like a computer inside your head.", "It helps you think, feel, and move.", "The answer is Controls everything in your body."]),
    create_question("What does blood do?", "Carries oxygen and nutrients", ["Carries oxygen and nutrients", "Only makes you red", "Does nothing", "Only stays in heart"], ["It travels through your whole body.", "It brings food and oxygen to all parts.", "The answer is Carries oxygen and nutrients."]),
    create_question("What do kidneys do?", "Clean waste from blood", ["Clean waste from blood", "Pump blood", "Digest food", "Help you breathe"], ["You have two kidneys.", "They make urine to remove waste.", "The answer is Clean waste from blood."]),
    create_question("What does your skin do?", "Protects your body", ["Protects your body", "Only gives color", "Does nothing", "Only grows hair"], ["It covers you completely.", "It keeps germs out and water in.", "The answer is Protects your body."]),
    create_question("What do nerves do?", "Send messages to brain", ["Send messages to brain", "Pump blood", "Digest food", "Make bones"], ["They are like wires in your body.", "They tell your brain what you feel and see.", "The answer is Send messages to brain."])
]

ch5_b2 = [
    create_question("How many chambers does the heart have?", "Four", ["Four", "Two", "Six", "Eight"], ["Two on top and two on bottom.", "They work together to pump blood.", "The answer is Four."]),
    create_question("What is the largest organ inside your body?", "Liver", ["Liver", "Heart", "Stomach", "Brain"], ["It's on the right side of your belly.", "It helps clean your blood and digest food.", "The answer is Liver."]),
    create_question("What connects bones together?", "Joints", ["Joints", "Muscles", "Skin", "Blood"], ["They let you bend and move.", "Your elbow and knee are examples.", "The answer is Joints."]),
    create_question("What protects your brain?", "Skull", ["Skull", "Skin", "Hair", "Muscles"], ["It's the hard bone around your head.", "It keeps your brain safe from injury.", "The answer is Skull."]),
    create_question("What is the windpipe called?", "Trachea", ["Trachea", "Esophagus", "Artery", "Vein"], ["Air goes through it to your lungs.", "It's in your throat.", "The answer is Trachea."]),
    create_question("What is the food pipe called?", "Esophagus", ["Esophagus", "Trachea", "Intestine", "Stomach"], ["Food travels through it to your stomach.", "It's next to your windpipe.", "The answer is Esophagus."]),
    create_question("What do white blood cells do?", "Fight germs and infections", ["Fight germs and infections", "Carry oxygen", "Digest food", "Make bones"], ["They are like soldiers in your body.", "They protect you from getting sick.", "The answer is Fight germs and infections."]),
    create_question("What do red blood cells do?", "Carry oxygen", ["Carry oxygen", "Fight germs", "Digest food", "Send messages"], ["They make blood red in color.", "They take oxygen from lungs to body parts.", "The answer is Carry oxygen."]),
    create_question("What is your backbone called?", "Spine or vertebral column", ["Spine or vertebral column", "Skull", "Rib", "Pelvis"], ["It runs down the middle of your back.", "It protects your spinal cord.", "The answer is Spine or vertebral column."]),
    create_question("What do ribs protect?", "Heart and lungs", ["Heart and lungs", "Stomach", "Brain", "Legs"], ["They are bones in your chest.", "They form a cage around important organs.", "The answer is Heart and lungs."])
]

ch5_pro1 = [
    create_question("What is the circulatory system?", "System that moves blood through body", ["System that moves blood through body", "System that digests food", "System that helps breathe", "System that makes bones"], ["It includes heart, blood, and blood vessels.", "It delivers oxygen and nutrients everywhere.", "The answer is System that moves blood through body."]),
    create_question("What is the respiratory system?", "System that helps you breathe", ["System that helps you breathe", "System that digests food", "System that pumps blood", "System that makes you think"], ["It includes nose, windpipe, and lungs.", "It brings oxygen in and removes carbon dioxide.", "The answer is System that helps you breathe."]),
    create_question("What is the digestive system?", "System that breaks down food", ["System that breaks down food", "System that pumps blood", "System that helps breathe", "System that sends messages"], ["It includes mouth, stomach, and intestines.", "It turns food into energy your body can use.", "The answer is System that breaks down food."]),
    create_question("What is the nervous system?", "System that controls body with brain and nerves", ["System that controls body with brain and nerves", "System that pumps blood", "System that digests food", "System that makes bones"], ["It includes brain, spinal cord, and nerves.", "It sends signals very fast throughout body.", "The answer is System that controls body with brain and nerves."]),
    create_question("What is the skeletal system?", "All the bones in your body", ["All the bones in your body", "All the muscles", "All the organs", "All the blood"], ["It gives your body structure and shape.", "It protects organs and helps you move.", "The answer is All the bones in your body."]),
    create_question("What is the muscular system?", "All the muscles that help you move", ["All the muscles that help you move", "All the bones", "All the organs", "All the nerves"], ["You have over 600 muscles.", "They work with bones to create movement.", "The answer is All the muscles that help you move."]),
    create_question("What are arteries?", "Blood vessels that carry blood from heart", ["Blood vessels that carry blood from heart", "Blood vessels that carry blood to heart", "Bones", "Muscles"], ["They carry oxygen-rich blood.", "They have thick walls to handle pressure.", "The answer is Blood vessels that carry blood from heart."]),
    create_question("What are veins?", "Blood vessels that carry blood to heart", ["Blood vessels that carry blood to heart", "Blood vessels that carry blood from heart", "Bones", "Nerves"], ["They carry blood back to the heart.", "They have valves to prevent backflow.", "The answer is Blood vessels that carry blood to heart."]),
    create_question("What is the function of small intestine?", "Absorbs nutrients from food", ["Absorbs nutrients from food", "Pumps blood", "Helps breathe", "Sends messages"], ["It's a long tube in your belly.", "Most digestion and absorption happens here.", "The answer is Absorbs nutrients from food."]),
    create_question("What is the function of large intestine?", "Absorbs water and forms waste", ["Absorbs water and forms waste", "Digests all food", "Pumps blood", "Helps breathe"], ["It's shorter but wider than small intestine.", "It prepares waste to leave the body.", "The answer is Absorbs water and forms waste."])
]

ch5_pro2 = [
    create_question("What is the diaphragm?", "Muscle that helps you breathe", ["Muscle that helps you breathe", "A bone", "An organ", "A blood vessel"], ["It's below your lungs.", "It moves down when you breathe in.", "The answer is Muscle that helps you breathe."]),
    create_question("What are antibodies?", "Proteins that fight specific germs", ["Proteins that fight specific germs", "Red blood cells", "Bones", "Muscles"], ["Your body makes them when you're sick.", "They remember germs to fight them faster next time.", "The answer is Proteins that fight specific germs."]),
    create_question("What is the function of liver?", "Filters blood and makes bile", ["Filters blood and makes bile", "Pumps blood", "Helps breathe", "Sends messages"], ["It's the largest internal organ.", "It does over 500 different jobs.", "The answer is Filters blood and makes bile."]),
    create_question("What is the function of pancreas?", "Makes insulin and digestive juices", ["Makes insulin and digestive juices", "Pumps blood", "Filters blood", "Stores urine"], ["It's near your stomach.", "Insulin helps control blood sugar.", "The answer is Makes insulin and digestive juices."]),
    create_question("What are reflexes?", "Automatic body responses", ["Automatic body responses", "Voluntary movements", "Thoughts", "Emotions"], ["Like pulling hand away from hot object.", "Your body reacts before you think.", "The answer is Automatic body responses."]),
    create_question("What is the spinal cord?", "Bundle of nerves in backbone", ["Bundle of nerves in backbone", "A bone", "A muscle", "An organ"], ["It connects brain to rest of body.", "It's protected by your spine.", "The answer is Bundle of nerves in backbone."]),
    create_question("What are capillaries?", "Tiny blood vessels connecting arteries and veins", ["Tiny blood vessels connecting arteries and veins", "Large blood vessels", "Bones", "Muscles"], ["They are very thin.", "Exchange of oxygen and nutrients happens here.", "The answer is Tiny blood vessels connecting arteries and veins."]),
    create_question("What is metabolism?", "Chemical processes that create energy", ["Chemical processes that create energy", "Breathing", "Thinking", "Moving"], ["It converts food into energy.", "It happens in all your cells.", "The answer is Chemical processes that create energy."]),
    create_question("What are enzymes?", "Proteins that speed up digestion", ["Proteins that speed up digestion", "Blood cells", "Bones", "Muscles"], ["They break down food into smaller pieces.", "Different enzymes work on different foods.", "The answer is Proteins that speed up digestion."]),
    create_question("What is homeostasis?", "Body maintaining stable internal conditions", ["Body maintaining stable internal conditions", "Getting sick", "Growing taller", "Sleeping"], ["Like keeping temperature at 37°C.", "Your body works to stay balanced.", "The answer is Body maintaining stable internal conditions."])
]

chapter_5 = create_chapter(
    "evs_body_works",
    "How Our Body Works",
    5,
    "💪",
    "Understanding our body parts",
    "0xFF059669",
    "0xFFD1FAE5",
    [
        create_level("BEGINNER", [create_set(1, ch5_b1), create_set(2, ch5_b2)]),
        create_level("PRO", [create_set(1, ch5_pro1), create_set(2, ch5_pro2)])
    ]
)

# Read existing file and add chapters
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    evs_data = json.load(f)

evs_data['chapters'].extend([chapter_4, chapter_5])

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(evs_data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 4: Growing Up")
print(f"✓ Added Chapter 5: How Our Body Works")
print(f"✓ Total chapters now: {len(evs_data['chapters'])}")
print(f"✓ Total questions: {len(evs_data['chapters']) * 40}")
