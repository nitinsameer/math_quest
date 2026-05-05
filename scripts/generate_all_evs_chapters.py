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

# Initialize the EVS data structure
evs_data = {
    "subject": "Environmental Studies",
    "chapters": []
}

# Chapter 1: About Me (Already created in previous file)
# Chapter 2: My Family (Already created in previous file)

# Chapter 3: Fun With The Family
ch3_b1 = [
    create_question("What do families do together on weekends?", "Play games and have fun", ["Play games and have fun", "Fight always", "Stay apart", "Never talk"], ["Families enjoy spending time together.", "They do activities that make everyone happy.", "The answer is Play games and have fun."]),
    create_question("Which is a fun family activity?", "Picnic in the park", ["Picnic in the park", "Staying alone", "Being angry", "Ignoring each other"], ["It's an outdoor activity with food and games.", "Everyone sits together and enjoys nature.", "The answer is Picnic in the park."]),
    create_question("What should you do when playing with family?", "Share and take turns", ["Share and take turns", "Fight for toys", "Be selfish", "Never share"], ["Being kind makes games more fun.", "Everyone should get a chance to play.", "The answer is Share and take turns."]),
    create_question("Which festival do families celebrate together?", "All festivals", ["All festivals", "No festivals", "Only birthdays", "Only one festival"], ["Families celebrate many special days together.", "Festivals bring joy and togetherness.", "The answer is All festivals."]),
    create_question("What can you do to help during family cooking?", "Wash vegetables", ["Wash vegetables", "Make a mess", "Run away", "Complain"], ["Even small children can help in the kitchen.", "Washing vegetables is a safe and easy task.", "The answer is Wash vegetables."]),
    create_question("Where can families go for fun?", "Zoo, park, or beach", ["Zoo, park, or beach", "Nowhere", "Only home", "Only school"], ["There are many places for family outings.", "These places have fun activities for everyone.", "The answer is Zoo, park, or beach."]),
    create_question("What should you say when someone gives you a gift?", "Thank you", ["Thank you", "Nothing", "I don't like it", "Give me more"], ["It's polite to show gratitude.", "These words make people happy.", "The answer is Thank you."]),
    create_question("How can you make your grandparents happy?", "Spend time with them", ["Spend time with them", "Ignore them", "Be rude", "Stay away"], ["Grandparents love when you visit them.", "Talking and listening to their stories makes them happy.", "The answer is Spend time with them."]),
    create_question("What is a family game night?", "When family plays games together", ["When family plays games together", "When everyone sleeps", "When everyone fights", "When everyone is alone"], ["It's a special time for fun and bonding.", "Everyone plays board games or card games.", "The answer is When family plays games together."]),
    create_question("Why is it good to eat meals together?", "It brings family closer", ["It brings family closer", "It's not important", "It's boring", "It's a waste of time"], ["Sharing meals is a special family time.", "You can talk and share your day.", "The answer is It brings family closer."])
]

ch3_b2 = [
    create_question("What can you do on a family trip?", "See new places and learn", ["See new places and learn", "Stay home", "Be bored", "Complain always"], ["Trips are exciting adventures.", "You can learn about different places and people.", "The answer is See new places and learn."]),
    create_question("How should you behave during family gatherings?", "Be polite and respectful", ["Be polite and respectful", "Be rude", "Fight with cousins", "Ignore everyone"], ["Good behavior makes everyone happy.", "Respect your elders and be kind to others.", "The answer is Be polite and respectful."]),
    create_question("What is a family tradition?", "Something families do regularly", ["Something families do regularly", "A one-time thing", "Something boring", "Something bad"], ["It's a special custom passed down.", "Like celebrating birthdays or festivals in a certain way.", "The answer is Something families do regularly."]),
    create_question("What can you make for your parents?", "A greeting card", ["A greeting card", "A mess", "Trouble", "Nothing"], ["Handmade gifts show love and care.", "You can draw and write nice messages.", "The answer is A greeting card."]),
    create_question("Which activity helps family bond?", "Watching movies together", ["Watching movies together", "Everyone on different phones", "Staying in separate rooms", "Never talking"], ["Shared activities create memories.", "Everyone enjoys the movie and discusses it.", "The answer is Watching movies together."]),
    create_question("What should you do if your sibling is sad?", "Comfort and cheer them up", ["Comfort and cheer them up", "Laugh at them", "Ignore them", "Make them sadder"], ["Family members support each other.", "A hug or kind words can help.", "The answer is Comfort and cheer them up."]),
    create_question("What is a family photo album?", "A book with family pictures", ["A book with family pictures", "A story book", "A school book", "A coloring book"], ["It keeps memories of special moments.", "You can see how everyone has grown.", "The answer is A book with family pictures."]),
    create_question("How can you help plan a family party?", "Suggest games and decorations", ["Suggest games and decorations", "Do nothing", "Spoil the party", "Be unhelpful"], ["Everyone can contribute ideas.", "Your suggestions can make the party fun.", "The answer is Suggest games and decorations."]),
    create_question("What makes a family strong?", "Love and understanding", ["Love and understanding", "Fighting", "Anger", "Selfishness"], ["Caring for each other is important.", "When family members support one another.", "The answer is Love and understanding."]),
    create_question("Why should we respect family rules?", "They keep us safe and happy", ["They keep us safe and happy", "They are not important", "To break them", "They are silly"], ["Rules help the family function well.", "They protect us and teach good habits.", "The answer is They keep us safe and happy."])
]

ch3_pro1 = [
    create_question("What is quality time with family?", "Focused time without distractions", ["Focused time without distractions", "Time on phones", "Time alone", "Time fighting"], ["It means giving full attention to family.", "No TV, phones, or other distractions.", "The answer is Focused time without distractions."]),
    create_question("How can families create lasting memories?", "Through shared experiences", ["Through shared experiences", "By staying apart", "By not talking", "By being angry"], ["Doing things together creates bonds.", "These memories stay with us forever.", "The answer is Through shared experiences."]),
    create_question("What is the benefit of family storytelling?", "Passes down history and values", ["Passes down history and values", "Wastes time", "Is boring", "Has no benefit"], ["Stories teach us about our roots.", "We learn important lessons from them.", "The answer is Passes down history and values."]),
    create_question("How can you show appreciation to family?", "Express gratitude and help them", ["Express gratitude and help them", "Take them for granted", "Never thank them", "Be ungrateful"], ["Saying thank you and helping shows you care.", "Small gestures make a big difference.", "The answer is Express gratitude and help them."]),
    create_question("What is a family meeting?", "Time to discuss important matters", ["Time to discuss important matters", "Time to fight", "Time to ignore each other", "Time to sleep"], ["Everyone shares their thoughts and feelings.", "It helps solve problems together.", "The answer is Time to discuss important matters."]),
    create_question("Why is it important to have family rituals?", "They create a sense of belonging", ["They create a sense of belonging", "They are useless", "They are boring", "They waste time"], ["Rituals give structure and comfort.", "They make family members feel connected.", "The answer is They create a sense of belonging."]),
    create_question("How can families support each other's goals?", "Encourage and help each other", ["Encourage and help each other", "Discourage dreams", "Be jealous", "Not care"], ["Supporting each other builds confidence.", "Family encouragement helps us succeed.", "The answer is Encourage and help each other."]),
    create_question("What is the role of communication in families?", "It helps understand each other", ["It helps understand each other", "It's not needed", "It causes problems", "It's useless"], ["Talking openly prevents misunderstandings.", "Good communication strengthens relationships.", "The answer is It helps understand each other."]),
    create_question("How can families celebrate achievements?", "Acknowledge and praise them", ["Acknowledge and praise them", "Ignore them", "Be jealous", "Criticize them"], ["Celebrating success motivates everyone.", "It shows you're proud of each other.", "The answer is Acknowledge and praise them."]),
    create_question("What makes family time special?", "Being together with love", ["Being together with love", "Being on devices", "Being angry", "Being apart"], ["The presence and attention matter most.", "Love and care make ordinary moments special.", "The answer is Being together with love."])
]

ch3_pro2 = [
    create_question("How can families resolve conflicts peacefully?", "Listen and compromise", ["Listen and compromise", "Yell and fight", "Never talk", "Hold grudges"], ["Understanding each other's views helps.", "Finding middle ground solves problems.", "The answer is Listen and compromise."]),
    create_question("What is the importance of family traditions?", "They connect generations", ["They connect generations", "They are old-fashioned", "They are useless", "They should be stopped"], ["Traditions link past, present, and future.", "They give families a unique identity.", "The answer is They connect generations."]),
    create_question("How can you contribute to family happiness?", "Be positive and helpful", ["Be positive and helpful", "Be negative", "Complain always", "Be selfish"], ["Your attitude affects everyone.", "Helping and smiling spreads joy.", "The answer is Be positive and helpful."]),
    create_question("What is family bonding?", "Growing closer through activities", ["Growing closer through activities", "Growing apart", "Fighting more", "Ignoring each other"], ["Shared experiences strengthen relationships.", "It creates emotional connections.", "The answer is Growing closer through activities."]),
    create_question("Why should families have regular outings?", "To break routine and have fun", ["To break routine and have fun", "To waste money", "To get tired", "To fight more"], ["New experiences refresh everyone.", "They create happy memories together.", "The answer is To break routine and have fun."]),
    create_question("How can you make family dinners special?", "Share stories and listen", ["Share stories and listen", "Watch TV while eating", "Eat in separate rooms", "Not talk"], ["Conversation makes meals meaningful.", "Everyone feels valued when heard.", "The answer is Share stories and listen."]),
    create_question("What is the value of family game time?", "It teaches teamwork and fun", ["It teaches teamwork and fun", "It causes fights", "It's a waste", "It's boring"], ["Games teach important social skills.", "Laughing together strengthens bonds.", "The answer is It teaches teamwork and fun."]),
    create_question("How can families create a positive environment?", "Show love and respect", ["Show love and respect", "Be negative", "Criticize always", "Be angry"], ["Kindness and appreciation matter.", "A positive home makes everyone happy.", "The answer is Show love and respect."]),
    create_question("What role do children play in family fun?", "They bring joy and energy", ["They bring joy and energy", "They are a burden", "They spoil fun", "They don't matter"], ["Children's enthusiasm is contagious.", "Their ideas can make activities more fun.", "The answer is They bring joy and energy."]),
    create_question("Why is it important to unplug during family time?", "To focus on each other", ["To focus on each other", "It's not important", "Devices are more important", "To be bored"], ["Technology can distract from connections.", "Real conversations happen without screens.", "The answer is To focus on each other."])
]

chapter_3 = create_chapter(
    "evs_fun_with_family",
    "Fun With The Family",
    3,
    "🎉",
    "Family activities and bonding",
    "0xFF059669",
    "0xFFD1FAE5",
    [
        create_level("BEGINNER", [create_set(1, ch3_b1), create_set(2, ch3_b2)]),
        create_level("PRO", [create_set(1, ch3_pro1), create_set(2, ch3_pro2)])
    ]
)

# Read existing evs_complete.json
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    evs_data = json.load(f)

# Add chapter 3
evs_data['chapters'].append(chapter_3)

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(evs_data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 3: Fun With The Family")
print(f"✓ Total chapters now: {len(evs_data['chapters'])}")
print(f"✓ Total questions so far: {len(evs_data['chapters']) * 40}")
print("\nContinuing with remaining chapters...")
