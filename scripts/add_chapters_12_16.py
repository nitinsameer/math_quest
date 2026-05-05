# -*- coding: utf-8 -*-
"""
Adding Chapters 12-16 to EVS Complete
200 questions (5 chapters × 40 questions each)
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

print("Creating chapters 12-16...")

# CHAPTER 12: People At Work
ch12 = c("evs_people_work", "People At Work", 12, "👷", "Different professions", [
    l("BEGINNER", [
        s(1, [
            q("Who teaches children in school?", "Teacher", ["Teacher", "Doctor", "Farmer", "Driver"], ["They work in classrooms.", "They help you learn new things.", "The answer is Teacher."]),
            q("Who treats sick people?", "Doctor", ["Doctor", "Teacher", "Farmer", "Chef"], ["They work in hospitals.", "They give medicine to make you better.", "The answer is Doctor."]),
            q("Who grows crops and vegetables?", "Farmer", ["Farmer", "Doctor", "Teacher", "Pilot"], ["They work in fields.", "They give us food to eat.", "The answer is Farmer."]),
            q("Who drives a bus or car?", "Driver", ["Driver", "Pilot", "Sailor", "Teacher"], ["They take people from one place to another.", "They sit behind the steering wheel.", "The answer is Driver."]),
            q("Who cooks food in restaurants?", "Chef or Cook", ["Chef or Cook", "Doctor", "Teacher", "Farmer"], ["They work in kitchens.", "They make delicious meals.", "The answer is Chef or Cook."]),
            q("Who delivers letters and parcels?", "Postman", ["Postman", "Milkman", "Teacher", "Doctor"], ["They wear a uniform.", "They bring mail to your house.", "The answer is Postman."]),
            q("Who puts out fires?", "Firefighter", ["Firefighter", "Police", "Doctor", "Teacher"], ["They are very brave.", "They use water hoses to stop fires.", "The answer is Firefighter."]),
            q("Who keeps us safe from criminals?", "Police officer", ["Police officer", "Firefighter", "Doctor", "Teacher"], ["They wear a uniform and badge.", "They catch bad people.", "The answer is Police officer."]),
            q("Who flies an airplane?", "Pilot", ["Pilot", "Driver", "Sailor", "Farmer"], ["They work in the sky.", "They control planes.", "The answer is Pilot."]),
            q("Who builds houses?", "Mason or Builder", ["Mason or Builder", "Teacher", "Doctor", "Farmer"], ["They work with bricks and cement.", "They construct buildings.", "The answer is Mason or Builder."])
        ]),
        s(2, [
            q("Who cuts and styles hair?", "Barber or Hairdresser", ["Barber or Hairdresser", "Doctor", "Teacher", "Chef"], ["They work in salons.", "They use scissors and combs.", "The answer is Barber or Hairdresser."]),
            q("Who makes clothes?", "Tailor", ["Tailor", "Cobbler", "Carpenter", "Painter"], ["They use sewing machines.", "They stitch shirts and pants.", "The answer is Tailor."]),
            q("Who repairs shoes?", "Cobbler", ["Cobbler", "Tailor", "Carpenter", "Painter"], ["They work with leather.", "They fix broken footwear.", "The answer is Cobbler."]),
            q("Who makes furniture?", "Carpenter", ["Carpenter", "Mason", "Painter", "Tailor"], ["They work with wood.", "They make tables and chairs.", "The answer is Carpenter."]),
            q("Who paints walls and buildings?", "Painter", ["Painter", "Carpenter", "Mason", "Tailor"], ["They use brushes and colors.", "They make walls look beautiful.", "The answer is Painter."]),
            q("Who sells vegetables and fruits?", "Vendor or Shopkeeper", ["Vendor or Shopkeeper", "Farmer", "Doctor", "Teacher"], ["They have shops or carts.", "You buy groceries from them.", "The answer is Vendor or Shopkeeper."]),
            q("Who cleans streets and roads?", "Sweeper or Sanitation worker", ["Sweeper or Sanitation worker", "Driver", "Teacher", "Doctor"], ["They keep our city clean.", "They collect garbage.", "The answer is Sweeper or Sanitation worker."]),
            q("Who takes care of sick animals?", "Veterinarian", ["Veterinarian", "Doctor", "Farmer", "Teacher"], ["They are animal doctors.", "They treat pets and farm animals.", "The answer is Veterinarian."]),
            q("Who works in a library?", "Librarian", ["Librarian", "Teacher", "Doctor", "Chef"], ["They help you find books.", "They keep books organized.", "The answer is Librarian."]),
            q("Why are all workers important?", "Everyone's work helps society", ["Everyone's work helps society", "Only some are important", "Workers are not important", "No reason"], ["Every job is valuable.", "We need all kinds of workers.", "The answer is Everyone's work helps society."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is a profession?", "A job that requires special training", ["A job that requires special training", "Any random work", "Not working", "Playing"], ["Like doctors, engineers, lawyers.", "Need education and skills.", "The answer is A job that requires special training."]),
            q("What is an engineer?", "Person who designs and builds things", ["Person who designs and builds things", "A doctor", "A teacher", "A farmer"], ["Makes bridges, machines, software.", "Uses science and math.", "The answer is Person who designs and builds things."]),
            q("What is an architect?", "Person who designs buildings", ["Person who designs buildings", "Person who builds buildings", "A painter", "A teacher"], ["Plans how structures will look.", "Makes blueprints and drawings.", "The answer is Person who designs buildings."]),
            q("What is a journalist?", "Person who reports news", ["Person who reports news", "A teacher", "A doctor", "A farmer"], ["Works for newspapers or TV.", "Investigates and writes stories.", "The answer is Person who reports news."]),
            q("What is a scientist?", "Person who studies and researches", ["Person who studies and researches", "A shopkeeper", "A driver", "A chef"], ["Discovers new things.", "Works in laboratories.", "The answer is Person who studies and researches."]),
            q("What is an accountant?", "Person who manages money and accounts", ["Person who manages money and accounts", "A doctor", "A teacher", "A farmer"], ["Keeps financial records.", "Helps with taxes and budgets.", "The answer is Person who manages money and accounts."]),
            q("What is a lawyer?", "Person who practices law", ["Person who practices law", "A doctor", "A teacher", "A chef"], ["Represents people in court.", "Gives legal advice.", "The answer is Person who practices law."]),
            q("What is an entrepreneur?", "Person who starts their own business", ["Person who starts their own business", "An employee", "A student", "A retired person"], ["Takes risks to create something new.", "Manages their own company.", "The answer is Person who starts their own business."]),
            q("What is a pharmacist?", "Person who prepares and sells medicines", ["Person who prepares and sells medicines", "A doctor", "A nurse", "A teacher"], ["Works in a pharmacy.", "Knows about drugs and their uses.", "The answer is Person who prepares and sells medicines."]),
            q("What is a nurse?", "Person who assists doctors and cares for patients", ["Person who assists doctors and cares for patients", "A doctor", "A teacher", "A chef"], ["Works in hospitals and clinics.", "Gives injections and checks vitals.", "The answer is Person who assists doctors and cares for patients."])
        ]),
        s(2, [
            q("What is the difference between skilled and unskilled labor?", "Skilled needs training, unskilled doesn't", ["Skilled needs training, unskilled doesn't", "No difference", "Skilled is easier", "Unskilled is better"], ["Skilled: carpenter, electrician.", "Unskilled: helper, cleaner.", "The answer is Skilled needs training, unskilled doesn't."]),
            q("What is unemployment?", "When people can't find jobs", ["When people can't find jobs", "Having too many jobs", "Not wanting to work", "Being retired"], ["A serious economic problem.", "People want work but can't get it.", "The answer is When people can't find jobs."]),
            q("What is a salary?", "Money paid regularly for work", ["Money paid regularly for work", "Free money", "Borrowed money", "Stolen money"], ["Usually monthly payment.", "Compensation for your job.", "The answer is Money paid regularly for work."]),
            q("What is self-employment?", "Working for yourself", ["Working for yourself", "Working for a company", "Not working", "Being unemployed"], ["Running your own business.", "You are your own boss.", "The answer is Working for yourself."]),
            q("What is a trade union?", "Organization of workers for their rights", ["Organization of workers for their rights", "A shopping mall", "A school", "A hospital"], ["Protects workers' interests.", "Negotiates with employers.", "The answer is Organization of workers for their rights."]),
            q("What is work-life balance?", "Managing time between work and personal life", ["Managing time between work and personal life", "Only working", "Only relaxing", "Never working"], ["Important for health and happiness.", "Time for family, hobbies, and rest.", "The answer is Managing time between work and personal life."]),
            q("What is vocational training?", "Learning specific job skills", ["Learning specific job skills", "General education", "No training", "Playing games"], ["Like plumbing, welding, typing.", "Prepares you for specific careers.", "The answer is Learning specific job skills."]),
            q("What is dignity of labor?", "All honest work deserves respect", ["All honest work deserves respect", "Only some jobs are respectable", "Manual work is inferior", "Only office jobs matter"], ["No job is too small or unimportant.", "Every worker contributes to society.", "The answer is All honest work deserves respect."]),
            q("What is a freelancer?", "Person who works on projects independently", ["Person who works on projects independently", "A permanent employee", "An unemployed person", "A student"], ["Not tied to one employer.", "Works for multiple clients.", "The answer is Person who works on projects independently."]),
            q("Why is education important for careers?", "Opens more job opportunities", ["Opens more job opportunities", "Not important at all", "Only for teachers", "Wastes time"], ["Better education means better jobs.", "Helps develop skills and knowledge.", "The answer is Opens more job opportunities."])
        ])
    ])
])

# CHAPTER 13: Our Festivals
ch13 = c("evs_festivals", "Our Festivals", 13, "🎊", "Celebrating together", [
    l("BEGINNER", [
        s(1, [
            q("What is a festival?", "A special day of celebration", ["A special day of celebration", "A normal day", "A sad day", "A working day"], ["People celebrate with joy.", "There are special activities and food.", "The answer is A special day of celebration."]),
            q("Which festival is called the festival of lights?", "Diwali", ["Diwali", "Holi", "Christmas", "Eid"], ["People light diyas and candles.", "Fireworks light up the sky.", "The answer is Diwali."]),
            q("Which festival is called the festival of colors?", "Holi", ["Holi", "Diwali", "Christmas", "Eid"], ["People throw colored powder.", "Everyone plays with colors.", "The answer is Holi."]),
            q("On which festival do we celebrate the birth of Jesus?", "Christmas", ["Christmas", "Diwali", "Holi", "Eid"], ["Celebrated on December 25th.", "People decorate Christmas trees.", "The answer is Christmas."]),
            q("Which festival do Muslims celebrate after fasting?", "Eid", ["Eid", "Diwali", "Holi", "Christmas"], ["Comes after Ramadan.", "People wear new clothes and feast.", "The answer is Eid."]),
            q("What do we do on Independence Day?", "Celebrate our country's freedom", ["Celebrate our country's freedom", "Go to school", "Sleep all day", "Nothing special"], ["Flag hoisting ceremony.", "Remember freedom fighters.", "The answer is Celebrate our country's freedom."]),
            q("When is India's Independence Day?", "August 15", ["August 15", "January 26", "October 2", "December 25"], ["India became free in 1947.", "We hoist the national flag.", "The answer is August 15."]),
            q("When is India's Republic Day?", "January 26", ["January 26", "August 15", "October 2", "December 25"], ["India's Constitution came into effect.", "Big parade in Delhi.", "The answer is January 26."]),
            q("What do we celebrate on Raksha Bandhan?", "Brother-sister bond", ["Brother-sister bond", "Friendship", "Parents", "Teachers"], ["Sisters tie rakhi on brothers' wrists.", "Brothers promise to protect sisters.", "The answer is Brother-sister bond."]),
            q("Why do we celebrate festivals?", "To spread joy and togetherness", ["To spread joy and togetherness", "To waste time", "To fight", "No reason"], ["Brings families and communities together.", "Celebrates culture and traditions.", "The answer is To spread joy and togetherness."])
        ]),
        s(2, [
            q("What do we celebrate on Dussehra?", "Victory of good over evil", ["Victory of good over evil", "New Year", "Harvest", "Spring"], ["Lord Rama defeated Ravana.", "Effigies of Ravana are burned.", "The answer is Victory of good over evil."]),
            q("What is Guru Nanak Jayanti?", "Birthday of Guru Nanak", ["Birthday of Guru Nanak", "A harvest festival", "New Year", "Independence Day"], ["Founder of Sikhism.", "Celebrated by Sikhs.", "The answer is Birthday of Guru Nanak."]),
            q("What is Buddha Purnima?", "Birthday of Lord Buddha", ["Birthday of Lord Buddha", "A harvest festival", "New Year", "Independence Day"], ["Celebrated by Buddhists.", "Day of peace and meditation.", "The answer is Birthday of Lord Buddha."]),
            q("What is Mahavir Jayanti?", "Birthday of Lord Mahavira", ["Birthday of Lord Mahavira", "A harvest festival", "New Year", "Independence Day"], ["Founder of Jainism.", "Celebrated by Jains.", "The answer is Birthday of Lord Mahavira."]),
            q("What do we celebrate on Janmashtami?", "Birth of Lord Krishna", ["Birth of Lord Krishna", "Birth of Lord Rama", "New Year", "Harvest"], ["Krishna was born at midnight.", "People fast and sing devotional songs.", "The answer is Birth of Lord Krishna."]),
            q("What is Pongal?", "Harvest festival in South India", ["Harvest festival in South India", "Festival of lights", "Festival of colors", "New Year"], ["Celebrated in Tamil Nadu.", "Thanks to Sun God for good harvest.", "The answer is Harvest festival in South India."]),
            q("What is Baisakhi?", "Harvest festival in Punjab", ["Harvest festival in Punjab", "Festival of lights", "Festival of colors", "New Year"], ["Celebrated by farmers.", "Also marks Sikh New Year.", "The answer is Harvest festival in Punjab."]),
            q("What is Onam?", "Harvest festival in Kerala", ["Harvest festival in Kerala", "Festival of lights", "Festival of colors", "New Year"], ["Celebrated with boat races.", "People make flower carpets.", "The answer is Harvest festival in Kerala."]),
            q("What do we do on Gandhi Jayanti?", "Remember Mahatma Gandhi", ["Remember Mahatma Gandhi", "Celebrate harvest", "Play with colors", "Light diyas"], ["His birthday is October 2nd.", "Father of our nation.", "The answer is Remember Mahatma Gandhi."]),
            q("What should we do during festivals?", "Celebrate with everyone peacefully", ["Celebrate with everyone peacefully", "Fight with others", "Stay alone", "Be sad"], ["Include everyone in celebrations.", "Respect all religions and cultures.", "The answer is Celebrate with everyone peacefully."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is the significance of festivals?", "Preserve culture and bring unity", ["Preserve culture and bring unity", "Waste of time", "Only for fun", "No significance"], ["Pass traditions to next generation.", "Strengthen social bonds.", "The answer is Preserve culture and bring unity."]),
            q("What is a secular festival?", "Festival celebrated by all religions", ["Festival celebrated by all religions", "Only Hindu festival", "Only Muslim festival", "Only Christian festival"], ["Like Independence Day, Republic Day.", "Unites people beyond religion.", "The answer is Festival celebrated by all religions."]),
            q("What is a religious festival?", "Festival specific to a religion", ["Festival specific to a religion", "Celebrated by everyone", "Government holiday", "School event"], ["Like Diwali, Eid, Christmas.", "Based on religious beliefs.", "The answer is Festival specific to a religion."]),
            q("What is the importance of Diwali?", "Celebrates return of Lord Rama to Ayodhya", ["Celebrates return of Lord Rama to Ayodhya", "Just for fun", "No importance", "Only for sweets"], ["After defeating Ravana.", "Symbolizes victory of light over darkness.", "The answer is Celebrates return of Lord Rama to Ayodhya."]),
            q("What is the story behind Holi?", "Prahlad's devotion and Holika's defeat", ["Prahlad's devotion and Holika's defeat", "Just for playing", "No story", "Random festival"], ["Holika tried to burn Prahlad.", "God protected the devotee.", "The answer is Prahlad's devotion and Holika's defeat."]),
            q("What is Navratri?", "Nine nights of worshipping Goddess Durga", ["Nine nights of worshipping Goddess Durga", "One day festival", "Harvest festival", "New Year"], ["People fast and dance.", "Ends with Dussehra.", "The answer is Nine nights of worshipping Goddess Durga."]),
            q("What is Ramadan?", "Islamic month of fasting", ["Islamic month of fasting", "A festival", "A single day", "A celebration"], ["Muslims fast from dawn to dusk.", "Ends with Eid-ul-Fitr.", "The answer is Islamic month of fasting."]),
            q("What is Good Friday?", "Day Jesus was crucified", ["Day Jesus was crucified", "Day Jesus was born", "A happy festival", "Easter"], ["Observed by Christians.", "A solemn day of prayer.", "The answer is Day Jesus was crucified."]),
            q("What is Easter?", "Resurrection of Jesus Christ", ["Resurrection of Jesus Christ", "Birth of Jesus", "Death of Jesus", "Random festival"], ["Celebrated with eggs and bunnies.", "Symbolizes new life and hope.", "The answer is Resurrection of Jesus Christ."]),
            q("Why should we respect all festivals?", "India is diverse with many cultures", ["India is diverse with many cultures", "Only our festivals matter", "Others are wrong", "No reason"], ["Unity in diversity.", "All religions teach good values.", "The answer is India is diverse with many cultures."])
        ]),
        s(2, [
            q("What is a harvest festival?", "Celebration of crop gathering", ["Celebration of crop gathering", "Religious festival", "Political festival", "Random celebration"], ["Thanks for good yield.", "Different names in different states.", "The answer is Celebration of crop gathering."]),
            q("What is the significance of fasting?", "Spiritual discipline and self-control", ["Spiritual discipline and self-control", "To lose weight", "Punishment", "No significance"], ["Practiced in many religions.", "Purifies body and mind.", "The answer is Spiritual discipline and self-control."]),
            q("What is a pilgrimage?", "Journey to holy places", ["Journey to holy places", "A vacation", "A business trip", "A school trip"], ["Like Hajj, Kumbh Mela, Jerusalem.", "Important in many religions.", "The answer is Journey to holy places."]),
            q("What is communal harmony?", "Peaceful coexistence of all communities", ["Peaceful coexistence of all communities", "Fighting between groups", "Separation", "Discrimination"], ["Respecting all religions equally.", "Living together in peace.", "The answer is Peaceful coexistence of all communities."]),
            q("What is secularism?", "Equal respect for all religions", ["Equal respect for all religions", "No religion", "Only one religion", "Hating religion"], ["India is a secular country.", "Government treats all religions equally.", "The answer is Equal respect for all religions."]),
            q("What are national festivals?", "Festivals celebrated across the nation", ["Festivals celebrated across the nation", "Only religious festivals", "Only regional festivals", "Foreign festivals"], ["Independence Day, Republic Day, Gandhi Jayanti.", "Celebrated by all Indians.", "The answer is Festivals celebrated across the nation."]),
            q("What is cultural diversity?", "Variety of cultures in one place", ["Variety of cultures in one place", "Only one culture", "No culture", "Foreign culture"], ["India has many languages, religions, traditions.", "Our strength and beauty.", "The answer is Variety of cultures in one place."]),
            q("What is the role of festivals in society?", "Strengthen bonds and preserve heritage", ["Strengthen bonds and preserve heritage", "Waste time and money", "Create problems", "No role"], ["Bring people together.", "Pass culture to next generation.", "The answer is Strengthen bonds and preserve heritage."]),
            q("What is religious tolerance?", "Accepting and respecting other religions", ["Accepting and respecting other religions", "Forcing your religion on others", "Hating other religions", "Ignoring religion"], ["Essential for peace.", "Everyone has right to their beliefs.", "The answer is Accepting and respecting other religions."]),
            q("How do festivals promote unity?", "People celebrate together regardless of differences", ["People celebrate together regardless of differences", "They divide people", "They create conflicts", "They don't promote unity"], ["Shared joy and celebrations.", "Understanding each other's cultures.", "The answer is People celebrate together regardless of differences."])
        ])
    ])
])

# Read, add, and save
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

data['chapters'].extend([ch12, ch13])

with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 12: People At Work (40 questions)")
print(f"✓ Added Chapter 13: Our Festivals (40 questions)")
print(f"✓ Total chapters: {len(data['chapters'])}/21")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])*100//21}%")
print("\nContinuing with chapters 14-16...")
