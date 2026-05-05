# -*- coding: utf-8 -*-
"""
Adding Chapters 16-17
80 questions (2 chapters × 40 questions each)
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

# CHAPTER 16: Seasons
ch16 = c("evs_seasons", "Seasons", 16, "🌦️", "Different weather patterns", [
    l("BEGINNER", [
        s(1, [
            q("How many main seasons are there in India?", "Three - Summer, Monsoon, Winter", ["Three - Summer, Monsoon, Winter", "Two", "Five", "Ten"], ["Some places have four seasons.", "India mainly has three.", "The answer is Three - Summer, Monsoon, Winter."]),
            q("Which season is the hottest?", "Summer", ["Summer", "Winter", "Monsoon", "Spring"], ["Sun is very strong.", "Temperature is highest.", "The answer is Summer."]),
            q("Which season is the coldest?", "Winter", ["Winter", "Summer", "Monsoon", "Spring"], ["Temperature drops.", "You need warm clothes.", "The answer is Winter."]),
            q("In which season does it rain a lot?", "Monsoon", ["Monsoon", "Summer", "Winter", "Spring"], ["Heavy rainfall.", "Clouds bring rain.", "The answer is Monsoon."]),
            q("What do we wear in summer?", "Light, cotton clothes", ["Light, cotton clothes", "Heavy woolen clothes", "Raincoats", "Nothing"], ["Keeps you cool.", "Absorbs sweat.", "The answer is Light, cotton clothes."]),
            q("What do we wear in winter?", "Warm, woolen clothes", ["Warm, woolen clothes", "Light cotton clothes", "Swimsuits", "Nothing"], ["Keeps you warm.", "Protects from cold.", "The answer is Warm, woolen clothes."]),
            q("What do we use in monsoon?", "Umbrella and raincoat", ["Umbrella and raincoat", "Sunglasses", "Woolen cap", "Nothing"], ["Protects from rain.", "Keeps you dry.", "The answer is Umbrella and raincoat."]),
            q("Which season is good for flying kites?", "Spring and early monsoon", ["Spring and early monsoon", "Winter only", "Never", "All seasons equally"], ["Wind is perfect.", "Clear skies.", "The answer is Spring and early monsoon."]),
            q("In which season do many flowers bloom?", "Spring", ["Spring", "Winter", "Summer", "Monsoon"], ["Weather is pleasant.", "Nature comes alive.", "The answer is Spring."]),
            q("What happens to trees in autumn?", "Leaves fall down", ["Leaves fall down", "Leaves grow", "Nothing happens", "Trees die"], ["Leaves change color.", "Trees prepare for winter.", "The answer is Leaves fall down."])
        ]),
        s(2, [
            q("Which season comes after summer?", "Monsoon", ["Monsoon", "Winter", "Spring", "Autumn"], ["Rains cool down the heat.", "Usually starts in June.", "The answer is Monsoon."]),
            q("Which season comes after winter?", "Spring", ["Spring", "Summer", "Monsoon", "Autumn"], ["Weather becomes pleasant.", "Flowers start blooming.", "The answer is Spring."]),
            q("What do we drink more in summer?", "Water and cold drinks", ["Water and cold drinks", "Hot tea", "Nothing", "Soup"], ["Body needs more water.", "Helps stay cool.", "The answer is Water and cold drinks."]),
            q("What do we drink more in winter?", "Hot drinks like tea", ["Hot drinks like tea", "Cold water", "Ice cream", "Juice"], ["Keeps body warm.", "Feels comforting.", "The answer is Hot drinks like tea."]),
            q("Which fruits are common in summer?", "Mango, watermelon", ["Mango, watermelon", "Apple, orange", "Grapes", "All fruits"], ["Juicy and refreshing.", "Help cool the body.", "The answer is Mango, watermelon."]),
            q("Which vegetables grow well in winter?", "Carrot, cabbage, peas", ["Carrot, cabbage, peas", "Cucumber, tomato", "Pumpkin", "All vegetables"], ["Cool weather vegetables.", "Taste better in winter.", "The answer is Carrot, cabbage, peas."]),
            q("What should you do in very hot weather?", "Stay in shade, drink water", ["Stay in shade, drink water", "Play in sun all day", "Don't drink water", "Wear heavy clothes"], ["Avoid heat stroke.", "Keep body cool.", "The answer is Stay in shade, drink water."]),
            q("What should you do in very cold weather?", "Wear warm clothes, stay warm", ["Wear warm clothes, stay warm", "Wear light clothes", "Stay outside", "Don't cover yourself"], ["Prevent getting sick.", "Keep body temperature normal.", "The answer is Wear warm clothes, stay warm."]),
            q("Why do we need different clothes for different seasons?", "To suit the weather", ["To suit the weather", "For fashion only", "No reason", "To waste money"], ["Comfort and health.", "Right clothes for right weather.", "The answer is To suit the weather."]),
            q("Which season is best for picnics?", "Spring and winter", ["Spring and winter", "Summer", "Monsoon", "Never"], ["Weather is pleasant.", "Not too hot or rainy.", "The answer is Spring and winter."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What causes seasons?", "Earth's tilt and revolution around sun", ["Earth's tilt and revolution around sun", "Moon's movement", "Stars", "Random"], ["Earth is tilted at 23.5 degrees.", "Different parts get different sunlight.", "The answer is Earth's tilt and revolution around sun."]),
            q("What is the summer solstice?", "Longest day of the year", ["Longest day of the year", "Shortest day", "Equal day and night", "No special day"], ["Around June 21 in Northern Hemisphere.", "Sun is highest in sky.", "The answer is Longest day of the year."]),
            q("What is the winter solstice?", "Shortest day of the year", ["Shortest day of the year", "Longest day", "Equal day and night", "No special day"], ["Around December 21 in Northern Hemisphere.", "Sun is lowest in sky.", "The answer is Shortest day of the year."]),
            q("What is an equinox?", "Day and night are equal", ["Day and night are equal", "Longest day", "Shortest day", "No special day"], ["Happens twice a year.", "Around March 21 and September 23.", "The answer is Day and night are equal."]),
            q("What is climate?", "Average weather over long time", ["Average weather over long time", "Today's weather", "Tomorrow's weather", "No weather"], ["Pattern over years.", "Different from daily weather.", "The answer is Average weather over long time."]),
            q("What is weather?", "Atmospheric conditions at a time", ["Atmospheric conditions at a time", "Climate", "Season", "Temperature only"], ["Can change daily or hourly.", "Includes temperature, rain, wind.", "The answer is Atmospheric conditions at a time."]),
            q("What is humidity?", "Amount of moisture in air", ["Amount of moisture in air", "Temperature", "Wind speed", "Rainfall"], ["High in monsoon.", "Makes you feel sticky.", "The answer is Amount of moisture in air."]),
            q("What is a monsoon?", "Seasonal wind bringing rain", ["Seasonal wind bringing rain", "A storm", "A season", "A cloud"], ["Changes direction with seasons.", "Brings heavy rainfall to India.", "The answer is Seasonal wind bringing rain."]),
            q("What is drought?", "Long period without rain", ["Long period without rain", "Too much rain", "Normal weather", "A season"], ["Causes water scarcity.", "Crops fail.", "The answer is Long period without rain."]),
            q("What is a heat wave?", "Period of unusually hot weather", ["Period of unusually hot weather", "Normal summer", "Cold weather", "Rainy weather"], ["Temperature much higher than normal.", "Can be dangerous to health.", "The answer is Period of unusually hot weather."])
        ]),
        s(2, [
            q("What are the six seasons in Hindu calendar?", "Vasant, Grishma, Varsha, Sharad, Hemant, Shishir", ["Vasant, Grishma, Varsha, Sharad, Hemant, Shishir", "Only four", "Only two", "Ten seasons"], ["Spring, Summer, Monsoon, Autumn, Pre-winter, Winter.", "Traditional Indian classification.", "The answer is Vasant, Grishma, Varsha, Sharad, Hemant, Shishir."]),
            q("What is the greenhouse effect?", "Trapping of heat in atmosphere", ["Trapping of heat in atmosphere", "Cooling of Earth", "No effect", "Plant growth"], ["Gases trap sun's heat.", "Causes global warming.", "The answer is Trapping of heat in atmosphere."]),
            q("What is global warming?", "Increase in Earth's temperature", ["Increase in Earth's temperature", "Decrease in temperature", "No change", "Only local warming"], ["Caused by greenhouse gases.", "Affects climate patterns.", "The answer is Increase in Earth's temperature."]),
            q("What is climate change?", "Long-term changes in weather patterns", ["Long-term changes in weather patterns", "Daily weather changes", "No changes", "Only temperature change"], ["Affects seasons, rainfall, temperature.", "Caused by human activities and natural factors.", "The answer is Long-term changes in weather patterns."]),
            q("What is precipitation?", "Water falling from sky", ["Water falling from sky", "Evaporation", "Condensation", "Wind"], ["Rain, snow, sleet, hail.", "Part of water cycle.", "The answer is Water falling from sky."]),
            q("What is a cyclone?", "Violent rotating storm", ["Violent rotating storm", "Light rain", "Normal wind", "Sunshine"], ["Strong winds and heavy rain.", "Can cause destruction.", "The answer is Violent rotating storm."]),
            q("What is fog?", "Cloud at ground level", ["Cloud at ground level", "Rain", "Snow", "Wind"], ["Tiny water droplets in air.", "Reduces visibility.", "The answer is Cloud at ground level."]),
            q("What is dew?", "Water droplets on surfaces in morning", ["Water droplets on surfaces in morning", "Rain", "Snow", "Ice"], ["Forms when air cools at night.", "Water vapor condenses.", "The answer is Water droplets on surfaces in morning."]),
            q("What is frost?", "Ice crystals on surfaces", ["Ice crystals on surfaces", "Snow", "Rain", "Dew"], ["Forms when temperature drops below freezing.", "Common in winter mornings.", "The answer is Ice crystals on surfaces."]),
            q("Why are seasons important?", "Affect agriculture, festivals, and life", ["Affect agriculture, festivals, and life", "No importance", "Only for fun", "Just weather"], ["Farmers plan crops by seasons.", "Cultural celebrations linked to seasons.", "The answer is Affect agriculture, festivals, and life."])
        ])
    ])
])

# CHAPTER 17: The Clothes We Wear
ch17 = c("evs_clothes_wear", "The Clothes We Wear", 17, "👕", "Dressing for occasions", [
    l("BEGINNER", [
        s(1, [
            q("Why do we wear clothes?", "Protection, modesty, and comfort", ["Protection, modesty, and comfort", "Just for fun", "No reason", "To waste money"], ["Protects from weather.", "Covers our body.", "The answer is Protection, modesty, and comfort."]),
            q("What do we wear in summer?", "Light, cotton clothes", ["Light, cotton clothes", "Heavy woolen clothes", "Raincoats", "Leather jackets"], ["Keeps us cool.", "Absorbs sweat.", "The answer is Light, cotton clothes."]),
            q("What do we wear in winter?", "Warm, woolen clothes", ["Warm, woolen clothes", "Light cotton clothes", "Swimsuits", "Shorts"], ["Keeps us warm.", "Protects from cold.", "The answer is Warm, woolen clothes."]),
            q("What do we wear when it rains?", "Raincoat", ["Raincoat", "Woolen sweater", "Silk dress", "Nothing special"], ["Keeps us dry.", "Water doesn't soak through.", "The answer is Raincoat."]),
            q("What do we wear on our feet?", "Shoes or sandals", ["Shoes or sandals", "Gloves", "Hat", "Scarf"], ["Protects feet.", "Comfortable for walking.", "The answer is Shoes or sandals."]),
            q("What do we wear on our head in summer?", "Cap or hat", ["Cap or hat", "Woolen cap", "Nothing", "Helmet always"], ["Protects from sun.", "Prevents heat stroke.", "The answer is Cap or hat."]),
            q("What do we wear to school?", "School uniform", ["School uniform", "Party dress", "Pajamas", "Anything"], ["Same dress for all students.", "Shows you belong to the school.", "The answer is School uniform."]),
            q("What do we wear to a party?", "Nice, clean clothes", ["Nice, clean clothes", "Dirty clothes", "Torn clothes", "Uniform"], ["Look presentable.", "Suit the occasion.", "The answer is Nice, clean clothes."]),
            q("What do we wear while sleeping?", "Comfortable nightclothes", ["Comfortable nightclothes", "School uniform", "Tight clothes", "Shoes"], ["Loose and soft.", "Helps sleep well.", "The answer is Comfortable nightclothes."]),
            q("Why should we keep our clothes clean?", "For hygiene and good appearance", ["For hygiene and good appearance", "No reason", "To waste water", "Dirty is better"], ["Prevents diseases.", "Looks good and smells fresh.", "The answer is For hygiene and good appearance."])
        ]),
        s(2, [
            q("What is a traditional Indian dress for women?", "Saree or salwar kameez", ["Saree or salwar kameez", "Jeans", "Skirt", "Shorts"], ["Worn for centuries.", "Part of our culture.", "The answer is Saree or salwar kameez."]),
            q("What is a traditional Indian dress for men?", "Kurta pajama or dhoti", ["Kurta pajama or dhoti", "Suit", "Jeans", "Shorts"], ["Comfortable and traditional.", "Worn on special occasions.", "The answer is Kurta pajama or dhoti."]),
            q("What do doctors wear?", "White coat", ["White coat", "Colorful dress", "Uniform with badge", "Casual clothes"], ["Shows they are medical professionals.", "Keeps clothes clean.", "The answer is White coat."]),
            q("What do police officers wear?", "Khaki uniform", ["Khaki uniform", "Casual clothes", "White coat", "Colorful dress"], ["Easy to identify.", "Shows authority.", "The answer is Khaki uniform."]),
            q("What do we wear while swimming?", "Swimsuit", ["Swimsuit", "Regular clothes", "Woolen clothes", "Formal dress"], ["Designed for water.", "Dries quickly.", "The answer is Swimsuit."]),
            q("What do we wear while exercising?", "Sports clothes", ["Sports clothes", "Formal dress", "Heavy clothes", "Tight jeans"], ["Comfortable and flexible.", "Allows free movement.", "The answer is Sports clothes."]),
            q("What should you do with dirty clothes?", "Wash them", ["Wash them", "Wear them again", "Throw them away", "Keep them dirty"], ["Removes dirt and germs.", "Makes them fresh again.", "The answer is Wash them."]),
            q("What should you do with torn clothes?", "Mend or stitch them", ["Mend or stitch them", "Throw immediately", "Wear as is", "Burn them"], ["Can be repaired.", "Don't waste clothes.", "The answer is Mend or stitch them."]),
            q("What should you do with old clothes you don't wear?", "Donate to needy people", ["Donate to needy people", "Throw in garbage", "Burn them", "Hoard them"], ["Helps others.", "Reduces waste.", "The answer is Donate to needy people."]),
            q("Why do different professions have different uniforms?", "Easy identification and safety", ["Easy identification and safety", "For fashion", "No reason", "To waste money"], ["You know who they are.", "Some uniforms protect from hazards.", "The answer is Easy identification and safety."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What are natural fibers?", "Fibers from plants and animals", ["Fibers from plants and animals", "Man-made fibers", "Plastic fibers", "Metal fibers"], ["Cotton, wool, silk, jute.", "Found in nature.", "The answer is Fibers from plants and animals."]),
            q("What are synthetic fibers?", "Man-made fibers", ["Man-made fibers", "Natural fibers", "Plant fibers", "Animal fibers"], ["Polyester, nylon, rayon.", "Made in factories.", "The answer is Man-made fibers."]),
            q("What is cotton?", "Plant fiber from cotton plant", ["Plant fiber from cotton plant", "Animal fiber", "Synthetic fiber", "Metal"], ["Soft and breathable.", "Most common natural fiber.", "The answer is Plant fiber from cotton plant."]),
            q("What is wool?", "Animal fiber from sheep", ["Animal fiber from sheep", "Plant fiber", "Synthetic fiber", "Cotton"], ["Keeps you warm.", "Obtained by shearing sheep.", "The answer is Animal fiber from sheep."]),
            q("What is silk?", "Fiber from silkworm cocoon", ["Fiber from silkworm cocoon", "Plant fiber", "Synthetic fiber", "Wool"], ["Smooth and shiny.", "Expensive and luxurious.", "The answer is Fiber from silkworm cocoon."]),
            q("What is the purpose of fashion?", "Expression and cultural identity", ["Expression and cultural identity", "Only showing off", "Wasting money", "No purpose"], ["Shows personality and style.", "Reflects culture and trends.", "The answer is Expression and cultural identity."]),
            q("What is sustainable fashion?", "Eco-friendly clothing practices", ["Eco-friendly clothing practices", "Buying lots of clothes", "Wasting clothes", "Fast fashion"], ["Reduces environmental impact.", "Uses organic materials, fair trade.", "The answer is Eco-friendly clothing practices."]),
            q("What is fast fashion?", "Cheap, trendy clothes produced quickly", ["Cheap, trendy clothes produced quickly", "Sustainable fashion", "Traditional clothes", "Expensive fashion"], ["Changes rapidly with trends.", "Often poor quality and wasteful.", "The answer is Cheap, trendy clothes produced quickly."]),
            q("What is a textile?", "Fabric or cloth", ["Fabric or cloth", "A tool", "A machine", "A color"], ["Made by weaving or knitting fibers.", "Used to make clothes.", "The answer is Fabric or cloth."]),
            q("What is weaving?", "Interlacing threads to make fabric", ["Interlacing threads to make fabric", "Cutting cloth", "Dyeing cloth", "Sewing clothes"], ["Done on a loom.", "Creates woven textiles.", "The answer is Interlacing threads to make fabric."])
        ]),
        s(2, [
            q("What is knitting?", "Interlocking loops of yarn", ["Interlocking loops of yarn", "Weaving", "Cutting", "Dyeing"], ["Uses needles.", "Makes stretchy fabric.", "The answer is Interlocking loops of yarn."]),
            q("What is dyeing?", "Adding color to fabric", ["Adding color to fabric", "Cutting fabric", "Sewing fabric", "Washing fabric"], ["Uses natural or chemical dyes.", "Makes clothes colorful.", "The answer is Adding color to fabric."]),
            q("What is embroidery?", "Decorating fabric with needle and thread", ["Decorating fabric with needle and thread", "Cutting fabric", "Dyeing fabric", "Washing fabric"], ["Creates beautiful patterns.", "Traditional art form.", "The answer is Decorating fabric with needle and thread."]),
            q("What is the difference between formal and casual wear?", "Formal is for official occasions, casual for everyday", ["Formal is for official occasions, casual for everyday", "No difference", "Formal is cheaper", "Casual is expensive"], ["Formal: suits, dresses. Casual: jeans, t-shirts.", "Depends on the situation.", "The answer is Formal is for official occasions, casual for everyday."]),
            q("What is cultural clothing?", "Traditional dress of a community", ["Traditional dress of a community", "Modern fashion", "Uniform", "Sportswear"], ["Reflects heritage and identity.", "Different for different cultures.", "The answer is Traditional dress of a community."]),
            q("What is the importance of appropriate dressing?", "Shows respect and suits the occasion", ["Shows respect and suits the occasion", "Not important", "Only for fashion", "To show off"], ["Right clothes for right place.", "Comfort and social norms.", "The answer is Shows respect and suits the occasion."]),
            q("What is clothing etiquette?", "Social rules about what to wear", ["Social rules about what to wear", "Fashion trends", "Personal choice only", "No rules"], ["Dress codes for different settings.", "Cultural and social expectations.", "The answer is Social rules about what to wear."]),
            q("What is the environmental impact of clothing?", "Production uses water, energy, causes pollution", ["Production uses water, energy, causes pollution", "No impact", "Only positive impact", "Helps environment"], ["Cotton farming uses lots of water.", "Synthetic fibers from petroleum.", "The answer is Production uses water, energy, causes pollution."]),
            q("What is upcycling clothes?", "Creating new items from old clothes", ["Creating new items from old clothes", "Throwing away", "Buying new", "Burning old clothes"], ["Reduces waste creatively.", "Old jeans become bags.", "The answer is Creating new items from old clothes."]),
            q("Why is it important to respect different clothing choices?", "Diversity and personal freedom", ["Diversity and personal freedom", "Everyone should dress same", "Only one style is right", "No respect needed"], ["People have different cultures and preferences.", "Tolerance and acceptance.", "The answer is Diversity and personal freedom."])
        ])
    ])
])

# Read, add, and save
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

data['chapters'].extend([ch16, ch17])

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 16: Seasons (40 questions)")
print(f"✓ Added Chapter 17: The Clothes We Wear (40 questions)")
print(f"✓ Total chapters: {len(data['chapters'])}/21")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])*100//21}%")
print(f"\n🎉 Batch 1 complete! Chapters 14-17 added!")
print(f"📊 Remaining: {21 - len(data['chapters'])} chapters")
