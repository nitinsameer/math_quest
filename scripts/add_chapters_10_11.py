# -*- coding: utf-8 -*-
"""
Adding Chapters 10-11 to EVS Complete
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

# CHAPTER 10: Useful Animals
ch10 = c("evs_useful_animals", "Useful Animals", 10, "🐄", "Animals that help us", [
    l("BEGINNER", [
        s(1, [
            q("Which animal gives us milk?", "Cow and buffalo", ["Cow and buffalo", "Dog", "Cat", "Lion"], ["They are farm animals.", "We drink their milk every day.", "The answer is Cow and buffalo."]),
            q("Which animal helps carry heavy loads?", "Horse, donkey, and camel", ["Horse, donkey, and camel", "Cat", "Rabbit", "Fish"], ["They are strong animals.", "People ride on them too.", "The answer is Horse, donkey, and camel."]),
            q("Which animal gives us wool?", "Sheep", ["Sheep", "Cow", "Dog", "Cat"], ["It has thick fluffy hair.", "We make warm clothes from its wool.", "The answer is Sheep."]),
            q("Which animal gives us eggs?", "Hen", ["Hen", "Cow", "Dog", "Cat"], ["It's a bird that lives on farms.", "We eat its eggs for breakfast.", "The answer is Hen."]),
            q("Which animal helps guard our house?", "Dog", ["Dog", "Cat", "Cow", "Hen"], ["It barks at strangers.", "It's called man's best friend.", "The answer is Dog."]),
            q("Which animal gives us honey?", "Bee", ["Bee", "Ant", "Butterfly", "Spider"], ["It's a small flying insect.", "It lives in a hive and makes sweet honey.", "The answer is Bee."]),
            q("Which animal helps catch mice?", "Cat", ["Cat", "Dog", "Cow", "Horse"], ["It says meow.", "It's a good hunter of small animals.", "The answer is Cat."]),
            q("Which animal gives us meat and eggs?", "Chicken", ["Chicken", "Cow", "Dog", "Cat"], ["It's a farm bird.", "We get both eggs and meat from it.", "The answer is Chicken."]),
            q("Which animal helps plow fields?", "Ox and buffalo", ["Ox and buffalo", "Cat", "Dog", "Rabbit"], ["They are very strong.", "Farmers use them to prepare land for crops.", "The answer is Ox and buffalo."]),
            q("Which animal gives us leather?", "Cow and buffalo", ["Cow and buffalo", "Hen", "Cat", "Dog"], ["Their skin is used after they die.", "We make shoes and bags from it.", "The answer is Cow and buffalo."])
        ]),
        s(2, [
            q("Which bird helps spread seeds?", "Birds like sparrows and parrots", ["Birds like sparrows and parrots", "Fish", "Snakes", "Frogs"], ["They eat fruits and drop seeds.", "This helps new plants grow.", "The answer is Birds like sparrows and parrots."]),
            q("Which animal gives us silk?", "Silkworm", ["Silkworm", "Spider", "Ant", "Bee"], ["It's a caterpillar that makes cocoons.", "We get silk thread from its cocoon.", "The answer is Silkworm."]),
            q("Which animal helps in fishing?", "Cormorant bird", ["Cormorant bird", "Cat", "Dog", "Cow"], ["It's a water bird.", "Some fishermen train it to catch fish.", "The answer is Cormorant bird."]),
            q("Which animal gives us pearls?", "Oyster", ["Oyster", "Fish", "Crab", "Octopus"], ["It lives in the sea inside a shell.", "Pearls form inside its shell.", "The answer is Oyster."]),
            q("Which insect helps pollinate flowers?", "Bees and butterflies", ["Bees and butterflies", "Ants", "Mosquitoes", "Flies"], ["They fly from flower to flower.", "They help plants make fruits and seeds.", "The answer is Bees and butterflies."]),
            q("Which animal helps make the soil fertile?", "Earthworm", ["Earthworm", "Snake", "Lizard", "Frog"], ["It lives underground.", "It makes tunnels that help air and water reach roots.", "The answer is Earthworm."]),
            q("Which animal is used for transportation in deserts?", "Camel", ["Camel", "Horse", "Elephant", "Cow"], ["It can go without water for days.", "Called the ship of the desert.", "The answer is Camel."]),
            q("Which animal is used for transportation in snow?", "Dog (sled dogs)", ["Dog (sled dogs)", "Cat", "Cow", "Hen"], ["Strong dogs pull sleds.", "Used in very cold places like Alaska.", "The answer is Dog (sled dogs)."]),
            q("Which animal helps in carrying goods in mountains?", "Yak and mule", ["Yak and mule", "Cat", "Dog", "Hen"], ["They can climb steep paths.", "Strong and sure-footed.", "The answer is Yak and mule."]),
            q("Why should we be kind to animals?", "They help us and feel pain too", ["They help us and feel pain too", "They are useless", "They don't matter", "No reason"], ["Animals give us so many things.", "They deserve our care and respect.", "The answer is They help us and feel pain too."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is animal husbandry?", "Raising and caring for farm animals", ["Raising and caring for farm animals", "Hunting animals", "Ignoring animals", "Harming animals"], ["Farmers keep cows, goats, chickens.", "Provides food and income.", "The answer is Raising and caring for farm animals."]),
            q("What is apiculture?", "Beekeeping for honey production", ["Beekeeping for honey production", "Fish farming", "Poultry farming", "Cattle rearing"], ["Keeping bees in special boxes.", "Collecting honey and beeswax.", "The answer is Beekeeping for honey production."]),
            q("What is sericulture?", "Silk production from silkworms", ["Silk production from silkworms", "Honey production", "Milk production", "Egg production"], ["Raising silkworms on mulberry leaves.", "Extracting silk from cocoons.", "The answer is Silk production from silkworms."]),
            q("What is pisciculture?", "Fish farming", ["Fish farming", "Beekeeping", "Poultry farming", "Cattle rearing"], ["Raising fish in ponds or tanks.", "Provides food and income.", "The answer is Fish farming."]),
            q("What is poultry farming?", "Raising birds like chickens for eggs and meat", ["Raising birds like chickens for eggs and meat", "Raising fish", "Raising bees", "Raising silkworms"], ["Large scale chicken and duck farming.", "Provides eggs and meat.", "The answer is Raising birds like chickens for eggs and meat."]),
            q("What is dairy farming?", "Raising animals for milk production", ["Raising animals for milk production", "Growing crops", "Fishing", "Beekeeping"], ["Keeping cows and buffaloes for milk.", "Milk is processed into various products.", "The answer is Raising animals for milk production."]),
            q("What are draught animals?", "Animals used for pulling or carrying loads", ["Animals used for pulling or carrying loads", "Pet animals", "Wild animals", "Sea animals"], ["Like oxen, horses, donkeys.", "Help in farming and transportation.", "The answer is Animals used for pulling or carrying loads."]),
            q("What is animal welfare?", "Ensuring animals are treated humanely", ["Ensuring animals are treated humanely", "Ignoring animals", "Harming animals", "Using animals cruelly"], ["Providing proper food, shelter, and care.", "Not causing unnecessary suffering.", "The answer is Ensuring animals are treated humanely."]),
            q("What are service animals?", "Animals trained to help people with disabilities", ["Animals trained to help people with disabilities", "Wild animals", "Farm animals", "Zoo animals"], ["Guide dogs for blind people.", "Therapy animals for emotional support.", "The answer is Animals trained to help people with disabilities."]),
            q("What is the importance of animals in ecosystem?", "They maintain balance in nature", ["They maintain balance in nature", "They have no importance", "They only harm", "They are useless"], ["Pollination, seed dispersal, pest control.", "Part of food chains and cycles.", "The answer is They maintain balance in nature."])
        ]),
        s(2, [
            q("What is selective breeding?", "Choosing animals with desired traits to reproduce", ["Choosing animals with desired traits to reproduce", "Random breeding", "No breeding", "Harmful breeding"], ["To get better milk, meat, or wool production.", "Improves quality over generations.", "The answer is Choosing animals with desired traits to reproduce."]),
            q("What is veterinary science?", "Medical care for animals", ["Medical care for animals", "Plant science", "Weather science", "Space science"], ["Veterinarians treat sick animals.", "Ensures animal health and welfare.", "The answer is Medical care for animals."]),
            q("What is organic farming with animals?", "Raising animals without chemicals or hormones", ["Raising animals without chemicals or hormones", "Using lots of chemicals", "Harming animals", "No farming"], ["Natural feed and living conditions.", "Healthier products for consumers.", "The answer is Raising animals without chemicals or hormones."]),
            q("What is animal migration?", "Seasonal movement of animals", ["Seasonal movement of animals", "Animals staying in one place", "Animals dying", "Animals sleeping"], ["Birds fly to warmer places in winter.", "Helps them find food and breed.", "The answer is Seasonal movement of animals."]),
            q("What is symbiosis?", "Relationship where both organisms benefit", ["Relationship where both organisms benefit", "One organism harms another", "No relationship", "Competition"], ["Like birds eating ticks off cattle.", "Both animals help each other.", "The answer is Relationship where both organisms benefit."]),
            q("What is animal conservation?", "Protecting animals from extinction", ["Protecting animals from extinction", "Killing animals", "Ignoring animals", "Harming habitats"], ["Saving endangered species.", "Protecting their natural habitats.", "The answer is Protecting animals from extinction."]),
            q("What is animal cruelty?", "Causing unnecessary suffering to animals", ["Causing unnecessary suffering to animals", "Caring for animals", "Loving animals", "Helping animals"], ["Beating, starving, or neglecting animals.", "It's wrong and often illegal.", "The answer is Causing unnecessary suffering to animals."]),
            q("What are working animals?", "Animals that perform tasks for humans", ["Animals that perform tasks for humans", "Lazy animals", "Wild animals", "Extinct animals"], ["Police dogs, farm animals, circus animals.", "Trained for specific jobs.", "The answer is Animals that perform tasks for humans."]),
            q("What is animal intelligence?", "Ability of animals to learn and solve problems", ["Ability of animals to learn and solve problems", "Animals being stupid", "Animals knowing nothing", "Animals sleeping"], ["Dolphins, elephants, dogs are very smart.", "Can be trained and understand commands.", "The answer is Ability of animals to learn and solve problems."]),
            q("Why is biodiversity of animals important?", "Variety ensures ecosystem stability", ["Variety ensures ecosystem stability", "It's not important", "Only one species needed", "Diversity is bad"], ["Different animals play different roles.", "Loss of one species affects others.", "The answer is Variety ensures ecosystem stability."])
        ])
    ])
])

# CHAPTER 11: Plant Kingdom
ch11 = c("evs_plant_kingdom", "Plant Kingdom", 11, "🌳", "World of plants", [
    l("BEGINNER", [
        s(1, [
            q("What do plants need to grow?", "Sunlight, water, air, and soil", ["Sunlight, water, air, and soil", "Only water", "Only sunlight", "Nothing"], ["They need all these things.", "Each one is important for growth.", "The answer is Sunlight, water, air, and soil."]),
            q("What part of plant grows underground?", "Roots", ["Roots", "Leaves", "Flowers", "Fruits"], ["They hold the plant in soil.", "They absorb water and nutrients.", "The answer is Roots."]),
            q("What part of plant makes food?", "Leaves", ["Leaves", "Roots", "Stem", "Flowers"], ["They are usually green.", "They use sunlight to make food.", "The answer is Leaves."]),
            q("What part of plant carries water?", "Stem", ["Stem", "Leaves", "Roots", "Flowers"], ["It connects roots to leaves.", "Water travels up through it.", "The answer is Stem."]),
            q("What part of plant becomes fruit?", "Flower", ["Flower", "Root", "Leaf", "Stem"], ["It's colorful and pretty.", "After pollination, it turns into fruit.", "The answer is Flower."]),
            q("What do we get from plants?", "Food, oxygen, wood, medicine", ["Food, oxygen, wood, medicine", "Nothing", "Only food", "Only oxygen"], ["Plants give us many things.", "We depend on them for survival.", "The answer is Food, oxygen, wood, medicine."]),
            q("Which plant gives us fruits?", "Mango, apple, banana trees", ["Mango, apple, banana trees", "Grass", "Cactus", "Fern"], ["They are fruit trees.", "We eat their delicious fruits.", "The answer is Mango, apple, banana trees."]),
            q("Which plant gives us vegetables?", "Tomato, potato, cabbage plants", ["Tomato, potato, cabbage plants", "Rose", "Sunflower", "Pine tree"], ["They are vegetable plants.", "We eat different parts of them.", "The answer is Tomato, potato, cabbage plants."]),
            q("What is a tree?", "A tall plant with woody stem", ["A tall plant with woody stem", "A small plant", "An animal", "A rock"], ["It has a thick trunk.", "It can live for many years.", "The answer is A tall plant with woody stem."]),
            q("What is a flower?", "Colorful part of plant for reproduction", ["Colorful part of plant for reproduction", "A root", "A stem", "A leaf"], ["It has petals and smells nice.", "Bees and butterflies visit it.", "The answer is Colorful part of plant for reproduction."])
        ]),
        s(2, [
            q("Why are plants important?", "They give oxygen and food", ["They give oxygen and food", "They are useless", "They harm us", "They do nothing"], ["We breathe the oxygen they make.", "We eat fruits and vegetables from them.", "The answer is They give oxygen and food."]),
            q("What is a seed?", "Baby plant inside a covering", ["Baby plant inside a covering", "A fruit", "A flower", "A leaf"], ["It can grow into a new plant.", "Found inside fruits.", "The answer is Baby plant inside a covering."]),
            q("What happens when you plant a seed?", "It grows into a plant", ["It grows into a plant", "Nothing happens", "It disappears", "It becomes a rock"], ["Give it water and sunlight.", "A small plant sprouts from it.", "The answer is It grows into a plant."]),
            q("What is a herb?", "Small plant with soft stem", ["Small plant with soft stem", "A big tree", "An animal", "A rock"], ["Like mint, basil, coriander.", "Used for cooking and medicine.", "The answer is Small plant with soft stem."]),
            q("What is a shrub?", "Medium-sized plant with many stems", ["Medium-sized plant with many stems", "A very tall tree", "A tiny plant", "An animal"], ["Like rose, hibiscus.", "Bigger than herbs, smaller than trees.", "The answer is Medium-sized plant with many stems."]),
            q("What is a creeper?", "Plant that grows along ground", ["Plant that grows along ground", "Plant that grows very tall", "An animal", "A rock"], ["Like pumpkin, watermelon.", "Its stem spreads on the soil.", "The answer is Plant that grows along ground."]),
            q("What is a climber?", "Plant that climbs up support", ["Plant that climbs up support", "Plant that grows down", "An animal", "A rock"], ["Like money plant, grapevine.", "Needs something to hold onto.", "The answer is Plant that climbs up support."]),
            q("What color are most leaves?", "Green", ["Green", "Red", "Blue", "Black"], ["They have chlorophyll.", "This green color helps make food.", "The answer is Green."]),
            q("What do plants give out at night?", "Carbon dioxide", ["Carbon dioxide", "Oxygen", "Water", "Food"], ["Opposite of daytime.", "That's why we shouldn't sleep under trees at night.", "The answer is Carbon dioxide."]),
            q("Why should we plant more trees?", "For clean air and environment", ["For clean air and environment", "To cut them down", "They are useless", "No reason"], ["Trees clean the air we breathe.", "They provide shade and homes for animals.", "The answer is For clean air and environment."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is photosynthesis?", "Process plants use to make food", ["Process plants use to make food", "Plant breathing", "Plant sleeping", "Plant dying"], ["Uses sunlight, water, and carbon dioxide.", "Produces glucose and oxygen.", "The answer is Process plants use to make food."]),
            q("What is chlorophyll?", "Green pigment in leaves", ["Green pigment in leaves", "A type of flower", "A root", "A fruit"], ["Captures sunlight for photosynthesis.", "Makes leaves green.", "The answer is Green pigment in leaves."]),
            q("What is pollination?", "Transfer of pollen from one flower to another", ["Transfer of pollen from one flower to another", "Watering plants", "Cutting plants", "Planting seeds"], ["Done by bees, butterflies, wind.", "Necessary for making fruits and seeds.", "The answer is Transfer of pollen from one flower to another."]),
            q("What is germination?", "Seed sprouting into a new plant", ["Seed sprouting into a new plant", "Flower blooming", "Fruit ripening", "Leaf falling"], ["Needs water, warmth, and air.", "First step in plant's life.", "The answer is Seed sprouting into a new plant."]),
            q("What are stomata?", "Tiny pores on leaves for gas exchange", ["Tiny pores on leaves for gas exchange", "Flowers", "Roots", "Seeds"], ["Too small to see without microscope.", "Let carbon dioxide in and oxygen out.", "The answer is Tiny pores on leaves for gas exchange."]),
            q("What is transpiration?", "Loss of water from leaves", ["Loss of water from leaves", "Making food", "Growing roots", "Flowering"], ["Water evaporates through stomata.", "Helps pull water up from roots.", "The answer is Loss of water from leaves."]),
            q("What are deciduous trees?", "Trees that shed leaves in autumn", ["Trees that shed leaves in autumn", "Trees that never lose leaves", "Trees without leaves", "Dead trees"], ["Like maple, oak.", "Grow new leaves in spring.", "The answer is Trees that shed leaves in autumn."]),
            q("What are evergreen trees?", "Trees that keep leaves all year", ["Trees that keep leaves all year", "Trees that lose all leaves", "Trees without leaves", "Dead trees"], ["Like pine, fir.", "Always look green.", "The answer is Trees that keep leaves all year."]),
            q("What is a cactus?", "Plant adapted to live in desert", ["Plant adapted to live in desert", "A water plant", "A tree", "An animal"], ["Has thick stem to store water.", "Spines instead of leaves.", "The answer is Plant adapted to live in desert."]),
            q("What are aquatic plants?", "Plants that grow in water", ["Plants that grow in water", "Plants in desert", "Plants on mountains", "Dead plants"], ["Like lotus, water lily.", "Adapted to live in ponds and rivers.", "The answer is Plants that grow in water."])
        ]),
        s(2, [
            q("What is the life cycle of a plant?", "Seed to plant to flower to fruit to seed", ["Seed to plant to flower to fruit to seed", "Only growing", "Only flowering", "Only dying"], ["It's a continuous cycle.", "New seeds start the cycle again.", "The answer is Seed to plant to flower to fruit to seed."]),
            q("What is vegetative propagation?", "Growing new plants from parts like stems or roots", ["Growing new plants from parts like stems or roots", "Growing from seeds only", "Plants dying", "Plants sleeping"], ["Like growing rose from cutting.", "Faster than growing from seeds.", "The answer is Growing new plants from parts like stems or roots."]),
            q("What are medicinal plants?", "Plants used to make medicine", ["Plants used to make medicine", "Poisonous plants", "Useless plants", "Dead plants"], ["Like neem, tulsi, aloe vera.", "Cure diseases and heal wounds.", "The answer is Plants used to make medicine."]),
            q("What is deforestation?", "Cutting down forests", ["Cutting down forests", "Planting trees", "Growing forests", "Protecting forests"], ["Destroys animal habitats.", "Causes environmental problems.", "The answer is Cutting down forests."]),
            q("What is afforestation?", "Planting trees to create forests", ["Planting trees to create forests", "Cutting trees", "Burning forests", "Ignoring forests"], ["Opposite of deforestation.", "Helps environment and wildlife.", "The answer is Planting trees to create forests."]),
            q("What are carnivorous plants?", "Plants that eat insects", ["Plants that eat insects", "Plants that eat only sunlight", "Plants that eat soil", "Plants that eat rocks"], ["Like Venus flytrap, pitcher plant.", "Trap and digest insects for nutrients.", "The answer is Plants that eat insects."]),
            q("What is a botanical garden?", "Place where many plant species are grown", ["Place where many plant species are grown", "A zoo", "A museum", "A school"], ["For research, education, and conservation.", "You can see rare and exotic plants.", "The answer is Place where many plant species are grown."]),
            q("What is plant tissue culture?", "Growing plants in laboratory", ["Growing plants in laboratory", "Growing in garden", "Growing in forest", "Not growing at all"], ["From small plant pieces in special medium.", "Used to produce many identical plants.", "The answer is Growing plants in laboratory."]),
            q("What are parasitic plants?", "Plants that live on other plants", ["Plants that live on other plants", "Independent plants", "Dead plants", "Helpful plants"], ["Like mistletoe.", "Take nutrients from host plant.", "The answer is Plants that live on other plants."]),
            q("Why is plant diversity important?", "Provides food, medicine, and ecosystem balance", ["Provides food, medicine, and ecosystem balance", "It's not important", "Only one plant needed", "Diversity is harmful"], ["Different plants have different uses.", "Supports various animals and insects.", "The answer is Provides food, medicine, and ecosystem balance."])
        ])
    ])
])

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Add chapters 10 and 11
data['chapters'].extend([ch10, ch11])

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 10: Useful Animals (40 questions)")
print(f"✓ Added Chapter 11: Plant Kingdom (40 questions)")
print(f"✓ Total chapters now: {len(data['chapters'])}")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])}/21 chapters ({len(data['chapters'])*100//21}%)")
print(f"\n🎉 Batch complete! Chapters 8-11 added successfully!")
print(f"📊 Remaining: {21 - len(data['chapters'])} chapters ({(21 - len(data['chapters'])) * 40} questions)")
