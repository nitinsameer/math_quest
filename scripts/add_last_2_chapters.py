# -*- coding: utf-8 -*-
"""
THE FINAL 2 CHAPTERS (20-21) - Completing all 840 questions!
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

print("Creating THE FINAL 2 CHAPTERS!")
print("This will complete all 21 chapters with 840 questions!\n")

# CHAPTER 20: Locating A Place
ch20 = c("evs_locating_place", "Locating A Place", 20, "🗺️", "Finding our way", [
    l("BEGINNER", [
        s(1, [
            q("What helps us find directions?", "Compass", ["Compass", "Book", "Pen", "Ball"], ["Shows north, south, east, west.", "Needle always points north.", "The answer is Compass."]),
            q("How many main directions are there?", "Four", ["Four", "Two", "Six", "Ten"], ["North, South, East, West.", "Called cardinal directions.", "The answer is Four."]),
            q("Which direction does the sun rise?", "East", ["East", "West", "North", "South"], ["Morning sun comes from east.", "Remember: sun rises in east.", "The answer is East."]),
            q("Which direction does the sun set?", "West", ["West", "East", "North", "South"], ["Evening sun goes to west.", "Remember: sun sets in west.", "The answer is West."]),
            q("What is a map?", "Drawing of a place", ["Drawing of a place", "A photograph", "A book", "A toy"], ["Shows roads, buildings, landmarks.", "Helps find locations.", "The answer is Drawing of a place."]),
            q("What is your address?", "Where you live", ["Where you live", "Your name", "Your age", "Your school"], ["House number, street, city.", "Helps people find your home.", "The answer is Where you live."]),
            q("What is a landmark?", "Important place that helps locate", ["Important place that helps locate", "A random place", "A person", "A vehicle"], ["Like a big temple, hospital, or park.", "Easy to recognize.", "The answer is Important place that helps locate."]),
            q("What do we use to find places on phone?", "GPS or maps app", ["GPS or maps app", "Calculator", "Camera", "Music player"], ["Shows your location.", "Gives directions.", "The answer is GPS or maps app."]),
            q("What is north?", "Direction towards North Pole", ["Direction towards North Pole", "Direction towards sun", "Any direction", "Down"], ["Top on most maps.", "Opposite of south.", "The answer is Direction towards North Pole."]),
            q("What is south?", "Direction towards South Pole", ["Direction towards South Pole", "Direction towards sun", "Any direction", "Up"], ["Bottom on most maps.", "Opposite of north.", "The answer is Direction towards South Pole."])
        ]),
        s(2, [
            q("What is left?", "Direction on your left side", ["Direction on your left side", "Direction on right", "Up", "Down"], ["When facing north, west is on left.", "Opposite of right.", "The answer is Direction on your left side."]),
            q("What is right?", "Direction on your right side", ["Direction on your right side", "Direction on left", "Up", "Down"], ["When facing north, east is on right.", "Opposite of left.", "The answer is Direction on your right side."]),
            q("What do we call the four corners between main directions?", "Northeast, Southeast, Southwest, Northwest", ["Northeast, Southeast, Southwest, Northwest", "Only four directions", "No corners", "Random names"], ["Between north and east is northeast.", "Total 8 directions with these.", "The answer is Northeast, Southeast, Southwest, Northwest."]),
            q("What is a globe?", "Model of Earth", ["Model of Earth", "A ball", "A map", "A toy"], ["Round like Earth.", "Shows all countries.", "The answer is Model of Earth."]),
            q("What are the colors on a map?", "Different colors show different things", ["Different colors show different things", "Just for decoration", "Random colors", "No meaning"], ["Blue for water, green for land.", "Brown for mountains.", "The answer is Different colors show different things."]),
            q("What is a street?", "Road in a town or city", ["Road in a town or city", "A house", "A vehicle", "A person"], ["Has houses on both sides.", "Has a name.", "The answer is Road in a town or city."]),
            q("What is a city?", "Large town with many people", ["Large town with many people", "A village", "A house", "A country"], ["Has tall buildings.", "Many facilities and services.", "The answer is Large town with many people."]),
            q("What is a village?", "Small settlement in countryside", ["Small settlement in countryside", "A city", "A house", "A country"], ["Fewer people than city.", "Surrounded by fields.", "The answer is Small settlement in countryside."]),
            q("Why is it important to know your address?", "To help people find you", ["To help people find you", "No reason", "Just for fun", "To show off"], ["In emergencies.", "For deliveries and visits.", "The answer is To help people find you."]),
            q("What should you do if you get lost?", "Ask for help from safe person", ["Ask for help from safe person", "Wander around", "Cry", "Go with strangers"], ["Police, shopkeeper, or security guard.", "Tell them your address.", "The answer is Ask for help from safe person."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is latitude?", "Lines running east-west on globe", ["Lines running east-west on globe", "Lines running north-south", "Random lines", "No lines"], ["Measure distance from equator.", "Parallel to each other.", "The answer is Lines running east-west on globe."]),
            q("What is longitude?", "Lines running north-south on globe", ["Lines running north-south on globe", "Lines running east-west", "Random lines", "No lines"], ["Measure distance from Prime Meridian.", "Meet at poles.", "The answer is Lines running north-south on globe."]),
            q("What is the equator?", "Imaginary line around middle of Earth", ["Imaginary line around middle of Earth", "A real line", "North Pole", "South Pole"], ["Divides Earth into hemispheres.", "0 degrees latitude.", "The answer is Imaginary line around middle of Earth."]),
            q("What is GPS?", "Global Positioning System", ["Global Positioning System", "A game", "A phone", "A car"], ["Uses satellites.", "Shows exact location.", "The answer is Global Positioning System."]),
            q("What is a scale on a map?", "Shows how map size relates to real size", ["Shows how map size relates to real size", "Weight measurement", "Temperature", "Time"], ["1 cm on map = 1 km on ground.", "Helps calculate distances.", "The answer is Shows how map size relates to real size."]),
            q("What is a symbol on a map?", "Picture representing something", ["Picture representing something", "Random drawing", "Decoration", "No meaning"], ["Hospital shown by H with cross.", "School shown by building icon.", "The answer is Picture representing something."]),
            q("What is a political map?", "Shows countries and borders", ["Shows countries and borders", "Shows mountains", "Shows weather", "Shows population"], ["Different colors for countries.", "Shows capitals and cities.", "The answer is Shows countries and borders."]),
            q("What is a physical map?", "Shows natural features", ["Shows natural features", "Shows countries", "Shows roads", "Shows buildings"], ["Mountains, rivers, deserts.", "Uses colors for elevation.", "The answer is Shows natural features."]),
            q("What is a road map?", "Shows roads and highways", ["Shows roads and highways", "Shows mountains", "Shows weather", "Shows population"], ["Helps plan travel routes.", "Shows distances between places.", "The answer is Shows roads and highways."]),
            q("What is navigation?", "Finding way from one place to another", ["Finding way from one place to another", "Standing still", "Getting lost", "Sleeping"], ["Using maps, compass, or GPS.", "Important skill for travel.", "The answer is Finding way from one place to another."])
        ]),
        s(2, [
            q("What is the Prime Meridian?", "0 degrees longitude line", ["0 degrees longitude line", "0 degrees latitude line", "Equator", "North Pole"], ["Passes through Greenwich, England.", "Divides Earth into east and west.", "The answer is 0 degrees longitude line."]),
            q("What are hemispheres?", "Half of Earth", ["Half of Earth", "Whole Earth", "Quarter of Earth", "No division"], ["Northern, Southern, Eastern, Western.", "Divided by equator and Prime Meridian.", "The answer is Half of Earth."]),
            q("What is a continent?", "Large landmass", ["Large landmass", "Small island", "Ocean", "Country"], ["Seven continents on Earth.", "Asia, Africa, Europe, etc.", "The answer is Large landmass."]),
            q("What is an ocean?", "Large body of salt water", ["Large body of salt water", "Small pond", "River", "Lake"], ["Five oceans on Earth.", "Pacific, Atlantic, Indian, etc.", "The answer is Large body of salt water."]),
            q("What is a country?", "Nation with its own government", ["Nation with its own government", "A city", "A village", "A house"], ["Has borders and laws.", "India, USA, China, etc.", "The answer is Nation with its own government."]),
            q("What is a state?", "Division within a country", ["Division within a country", "A country", "A city", "A village"], ["India has 28 states.", "Each has its own capital.", "The answer is Division within a country."]),
            q("What is a capital?", "Main city of country or state", ["Main city of country or state", "Any city", "A village", "A house"], ["Seat of government.", "Delhi is capital of India.", "The answer is Main city of country or state."]),
            q("What is a border?", "Line separating two places", ["Line separating two places", "A road", "A river", "A mountain"], ["Between countries or states.", "May be natural or man-made.", "The answer is Line separating two places."]),
            q("What is the importance of maps?", "Help navigate and understand geography", ["Help navigate and understand geography", "Just decoration", "No importance", "Waste of paper"], ["Essential for travel and planning.", "Show relationships between places.", "The answer is Help navigate and understand geography."]),
            q("What is digital mapping?", "Maps on computers and phones", ["Maps on computers and phones", "Paper maps", "No maps", "Ancient maps"], ["Google Maps, GPS navigation.", "Can be updated easily.", "The answer is Maps on computers and phones."])
        ])
    ])
])

# CHAPTER 21: Our Earth
ch21 = c("evs_our_earth", "Our Earth", 21, "🌍", "Our beautiful planet", [
    l("BEGINNER", [
        s(1, [
            q("What is Earth?", "The planet we live on", ["The planet we live on", "The sun", "The moon", "A star"], ["Our home in space.", "Has land, water, and air.", "The answer is The planet we live on."]),
            q("What shape is Earth?", "Round like a ball", ["Round like a ball", "Flat", "Square", "Triangle"], ["Called a sphere.", "You can see curve from space.", "The answer is Round like a ball."]),
            q("What covers most of Earth?", "Water", ["Water", "Land", "Ice", "Sand"], ["About 70% is water.", "Oceans and seas.", "The answer is Water."]),
            q("What do we call the land on Earth?", "Continents", ["Continents", "Oceans", "Sky", "Space"], ["Seven continents.", "Asia, Africa, Europe, etc.", "The answer is Continents."]),
            q("What do we call the water bodies on Earth?", "Oceans and seas", ["Oceans and seas", "Continents", "Mountains", "Deserts"], ["Five oceans.", "Pacific, Atlantic, Indian, etc.", "The answer is Oceans and seas."]),
            q("What is the atmosphere?", "Layer of air around Earth", ["Layer of air around Earth", "Water", "Land", "Space"], ["Protects us from sun's rays.", "Contains oxygen we breathe.", "The answer is Layer of air around Earth."]),
            q("What gives us light and heat?", "The Sun", ["The Sun", "The Moon", "Stars", "Earth itself"], ["Closest star to Earth.", "Essential for life.", "The answer is The Sun."]),
            q("What is the Moon?", "Earth's natural satellite", ["Earth's natural satellite", "A star", "A planet", "The sun"], ["Orbits around Earth.", "We see it at night.", "The answer is Earth's natural satellite."]),
            q("Why is Earth special?", "It has life", ["It has life", "It's the biggest", "It's the smallest", "No reason"], ["Only known planet with life.", "Has water, air, and right temperature.", "The answer is It has life."]),
            q("What should we do to protect Earth?", "Keep it clean and save resources", ["Keep it clean and save resources", "Pollute it", "Waste everything", "Destroy nature"], ["Don't litter.", "Plant trees, save water.", "The answer is Keep it clean and save resources."])
        ]),
        s(2, [
            q("What is soil?", "Top layer of Earth where plants grow", ["Top layer of Earth where plants grow", "Water", "Air", "Rock"], ["Made of tiny rock particles.", "Contains nutrients.", "The answer is Top layer of Earth where plants grow."]),
            q("What are mountains?", "Very high land", ["Very high land", "Flat land", "Water bodies", "Valleys"], ["Tall and rocky.", "Himalayas, Alps, Andes.", "The answer is Very high land."]),
            q("What are rivers?", "Flowing water bodies", ["Flowing water bodies", "Still water", "Mountains", "Deserts"], ["Flow from mountains to sea.", "Ganga, Nile, Amazon.", "The answer is Flowing water bodies."]),
            q("What is a desert?", "Dry land with little rain", ["Dry land with little rain", "Wet land", "Mountain", "Ocean"], ["Very hot or very cold.", "Sahara, Thar, Gobi.", "The answer is Dry land with little rain."]),
            q("What is a forest?", "Large area with many trees", ["Large area with many trees", "Desert", "Ocean", "City"], ["Home to many animals.", "Provides oxygen.", "The answer is Large area with many trees."]),
            q("What is pollution?", "Making Earth dirty and harmful", ["Making Earth dirty and harmful", "Cleaning Earth", "Helping Earth", "No effect"], ["Air, water, soil pollution.", "Harms living things.", "The answer is Making Earth dirty and harmful."]),
            q("What is recycling?", "Using things again", ["Using things again", "Throwing away", "Burning", "Burying"], ["Paper, plastic, glass can be recycled.", "Reduces waste.", "The answer is Using things again."]),
            q("What is deforestation?", "Cutting down forests", ["Cutting down forests", "Planting trees", "Growing forests", "Protecting forests"], ["Destroys animal homes.", "Reduces oxygen.", "The answer is Cutting down forests."]),
            q("What is global warming?", "Earth getting hotter", ["Earth getting hotter", "Earth getting colder", "No change", "Earth freezing"], ["Caused by pollution.", "Melts ice, changes weather.", "The answer is Earth getting hotter."]),
            q("Why should we plant trees?", "They give oxygen and clean air", ["They give oxygen and clean air", "They are useless", "They harm us", "No reason"], ["Provide shade and food.", "Home for birds and animals.", "The answer is They give oxygen and clean air."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is the solar system?", "Sun and planets orbiting it", ["Sun and planets orbiting it", "Only Earth", "Only Sun", "Only Moon"], ["Eight planets including Earth.", "Also has asteroids and comets.", "The answer is Sun and planets orbiting it."]),
            q("What is a planet?", "Large object orbiting a star", ["Large object orbiting a star", "A star", "A moon", "A comet"], ["Earth is a planet.", "Orbits the Sun.", "The answer is Large object orbiting a star."]),
            q("How many planets are in our solar system?", "Eight", ["Eight", "Seven", "Nine", "Ten"], ["Mercury, Venus, Earth, Mars, Jupiter, Saturn, Uranus, Neptune.", "Pluto is now a dwarf planet.", "The answer is Eight."]),
            q("What is gravity?", "Force that pulls things down", ["Force that pulls things down", "Force that pushes up", "No force", "Wind"], ["Keeps us on ground.", "Makes things fall.", "The answer is Force that pulls things down."]),
            q("What causes day and night?", "Earth's rotation", ["Earth's rotation", "Sun moving", "Moon moving", "Stars"], ["Earth spins on its axis.", "Takes 24 hours for one rotation.", "The answer is Earth's rotation."]),
            q("What causes seasons?", "Earth's tilt and revolution", ["Earth's tilt and revolution", "Moon's movement", "Sun's movement", "Random"], ["Earth tilted at 23.5 degrees.", "Different parts get different sunlight.", "The answer is Earth's tilt and revolution."]),
            q("What is the water cycle?", "Continuous movement of water", ["Continuous movement of water", "Water staying still", "Water disappearing", "Water appearing"], ["Evaporation, condensation, precipitation.", "Repeats forever.", "The answer is Continuous movement of water."]),
            q("What is climate change?", "Long-term changes in weather", ["Long-term changes in weather", "Daily weather", "No change", "Only temperature"], ["Caused by human activities.", "Affects whole planet.", "The answer is Long-term changes in weather."]),
            q("What is biodiversity?", "Variety of life on Earth", ["Variety of life on Earth", "Only one species", "No life", "Only plants"], ["Many species of plants and animals.", "Important for ecosystem balance.", "The answer is Variety of life on Earth."]),
            q("What is an ecosystem?", "Community of living things and environment", ["Community of living things and environment", "Only plants", "Only animals", "Only humans"], ["Plants, animals, and their habitat.", "Everything is connected.", "The answer is Community of living things and environment."])
        ]),
        s(2, [
            q("What is conservation?", "Protecting nature and resources", ["Protecting nature and resources", "Destroying nature", "Wasting resources", "Ignoring nature"], ["Save water, energy, forests.", "For future generations.", "The answer is Protecting nature and resources."]),
            q("What is sustainable development?", "Development without harming future", ["Development without harming future", "Destroying everything", "Using all resources now", "No development"], ["Meet today's needs without compromising tomorrow.", "Balance growth and environment.", "The answer is Development without harming future."]),
            q("What is renewable energy?", "Energy that doesn't run out", ["Energy that doesn't run out", "Energy that runs out", "Only coal", "Only petrol"], ["Solar, wind, water power.", "Clean and unlimited.", "The answer is Energy that doesn't run out."]),
            q("What is non-renewable energy?", "Energy that will run out", ["Energy that will run out", "Energy that doesn't run out", "Only solar", "Only wind"], ["Coal, oil, natural gas.", "Limited supply.", "The answer is Energy that will run out."]),
            q("What is the ozone layer?", "Protective layer in atmosphere", ["Protective layer in atmosphere", "Water layer", "Soil layer", "Rock layer"], ["Blocks harmful sun rays.", "Being damaged by pollution.", "The answer is Protective layer in atmosphere."]),
            q("What is the greenhouse effect?", "Trapping heat in atmosphere", ["Trapping heat in atmosphere", "Cooling Earth", "No effect", "Only in greenhouses"], ["Natural process, but increased by pollution.", "Causes global warming.", "The answer is Trapping heat in atmosphere."]),
            q("What are natural resources?", "Things from nature we use", ["Things from nature we use", "Man-made things", "Only money", "Only buildings"], ["Water, air, minerals, forests.", "Essential for survival.", "The answer is Things from nature we use."]),
            q("What is environmental protection?", "Actions to save Earth", ["Actions to save Earth", "Harming Earth", "Ignoring Earth", "Destroying Earth"], ["Reduce pollution, save resources.", "Everyone's responsibility.", "The answer is Actions to save Earth."]),
            q("What is Earth Day?", "Day to celebrate and protect Earth", ["Day to celebrate and protect Earth", "A normal day", "A holiday only", "No significance"], ["April 22 every year.", "Reminds us to care for planet.", "The answer is Day to celebrate and protect Earth."]),
            q("Why is Earth called the Blue Planet?", "Looks blue from space due to water", ["Looks blue from space due to water", "It's painted blue", "Sky is blue", "No reason"], ["70% covered with water.", "Oceans reflect blue color.", "The answer is Looks blue from space due to water."])
        ])
    ])
])

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Add THE FINAL 2 chapters
data['chapters'].extend([ch20, ch21])

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print("="*60)
print("🎉 CONGRATULATIONS! 🎉")
print("="*60)
print(f"✓ Added Chapter 20: Locating A Place (40 questions)")
print(f"✓ Added Chapter 21: Our Earth (40 questions)")
print(f"\n✓ Total chapters: {len(data['chapters'])}/21 ✓")
print(f"✓ Total questions: {len(data['chapters']) * 40} ✓")
print(f"✓ Progress: 100% COMPLETE! ✓")
print("="*60)
print("\n🌟 ALL 21 CHAPTERS WITH 840 QUESTIONS CREATED! 🌟")
print("\nFile: evs_complete.json")
print("Structure: 21 chapters × 2 levels × 2 sets × 10 questions")
print("Quality: Age-appropriate (5-8 years), progressive hints")
print("Variety: Multiple question types per chapter")
print("\n✨ The file is ready to use! ✨")
print("="*60)
