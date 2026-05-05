# -*- coding: utf-8 -*-
"""
Adding Chapters 12-15 to EVS Complete
Chapters: People At Work, Our Festivals, Good Food Habits, Safety Habits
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

# CHAPTER 12: People At Work
ch12 = c("evs_people_at_work", "People At Work", 12, "👷", "Different professions", [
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
            q("Who flies an airplane?", "Pilot", ["Pilot", "Driver", "Sailor", "Farmer"], ["They work in the sky.", "They take people to different countries.", "The answer is Pilot."]),
            q("Who builds houses?", "Mason or Builder", ["Mason or Builder", "Teacher", "Doctor", "Farmer"], ["They work with bricks and cement.", "They construct buildings.", "The answer is Mason or Builder."])
        ]),
        s(2, [
            q("Who sells things in a shop?", "Shopkeeper", ["Shopkeeper", "Teacher", "Doctor", "Farmer"], ["They work in stores.", "You buy things from them.", "The answer is Shopkeeper."]),
            q("Who repairs cars?", "Mechanic", ["Mechanic", "Doctor", "Teacher", "Chef"], ["They work in garages.", "They fix broken vehicles.", "The answer is Mechanic."]),
            q("Who cuts and styles hair?", "Barber or Hairdresser", ["Barber or Hairdresser", "Doctor", "Teacher", "Chef"], ["They work in salons.", "They make your hair look nice.", "The answer is Barber or Hairdresser."]),
            q("Who makes clothes?", "Tailor", ["Tailor", "Cobbler", "Carpenter", "Painter"], ["They use sewing machines.", "They stitch shirts and pants.", "The answer is Tailor."]),
            q("Who repairs shoes?", "Cobbler", ["Cobbler", "Tailor", "Carpenter", "Painter"], ["They work with leather.", "They fix your old shoes.", "The answer is Cobbler."]),
            q("Who makes furniture?", "Carpenter", ["Carpenter", "Mason", "Painter", "Tailor"], ["They work with wood.", "They make tables and chairs.", "The answer is Carpenter."]),
            q("Who paints walls and buildings?", "Painter", ["Painter", "Carpenter", "Mason", "Tailor"], ["They use brushes and colors.", "They make walls look beautiful.", "The answer is Painter."]),
            q("Who works in a library?", "Librarian", ["Librarian", "Teacher", "Doctor", "Chef"], ["They help you find books.", "They keep books organized.", "The answer is Librarian."]),
            q("Who takes care of sick animals?", "Veterinarian or Vet", ["Veterinarian or Vet", "Doctor", "Farmer", "Teacher"], ["They are animal doctors.", "They treat pets and farm animals.", "The answer is Veterinarian or Vet."]),
            q("Why do people work?", "To earn money and help others", ["To earn money and help others", "Just for fun", "No reason", "To waste time"], ["Work helps them buy things they need.", "Everyone's job is important.", "The answer is To earn money and help others."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is a profession?", "A job that requires special training", ["A job that requires special training", "Any hobby", "Playing games", "Sleeping"], ["Like doctor, engineer, lawyer.", "Needs education and skills.", "The answer is A job that requires special training."]),
            q("What is an engineer?", "Person who designs and builds things", ["Person who designs and builds things", "A doctor", "A teacher", "A farmer"], ["Makes bridges, machines, software.", "Uses science and math.", "The answer is Person who designs and builds things."]),
            q("What is an architect?", "Person who designs buildings", ["Person who designs buildings", "Person who builds buildings", "A painter", "A teacher"], ["Plans how buildings will look.", "Makes blueprints and drawings.", "The answer is Person who designs buildings."]),
            q("What is a scientist?", "Person who studies and discovers new things", ["Person who studies and discovers new things", "A shopkeeper", "A driver", "A chef"], ["Works in laboratories.", "Does experiments and research.", "The answer is Person who studies and discovers new things."]),
            q("What is a journalist?", "Person who reports news", ["Person who reports news", "A doctor", "A farmer", "A chef"], ["Works for newspapers or TV.", "Tells people what's happening in the world.", "The answer is Person who reports news."]),
            q("What is an accountant?", "Person who manages money and accounts", ["Person who manages money and accounts", "A doctor", "A teacher", "A driver"], ["Keeps track of income and expenses.", "Helps with taxes and budgets.", "The answer is Person who manages money and accounts."]),
            q("What is a lawyer?", "Person who practices law", ["Person who practices law", "A doctor", "A teacher", "A chef"], ["Represents people in court.", "Gives legal advice.", "The answer is Person who practices law."]),
            q("What is an entrepreneur?", "Person who starts their own business", ["Person who starts their own business", "An employee", "A student", "A retired person"], ["Takes risks to create something new.", "Becomes their own boss.", "The answer is Person who starts their own business."]),
            q("What is a civil servant?", "Person who works for government", ["Person who works for government", "A private employee", "A business owner", "A student"], ["Serves the public.", "Works in government offices.", "The answer is Person who works for government."]),
            q("What is job satisfaction?", "Feeling happy and fulfilled with your work", ["Feeling happy and fulfilled with your work", "Hating your job", "Being bored", "Not working"], ["When you enjoy what you do.", "Feeling your work is meaningful.", "The answer is Feeling happy and fulfilled with your work."])
        ]),
        s(2, [
            q("What is unemployment?", "When people don't have jobs", ["When people don't have jobs", "Having too many jobs", "Working too much", "Being lazy"], ["They want to work but can't find jobs.", "A serious economic problem.", "The answer is When people don't have jobs."]),
            q("What is a skill?", "Ability to do something well", ["Ability to do something well", "Not knowing anything", "Being lazy", "Sleeping"], ["Learned through practice and training.", "Makes you good at your job.", "The answer is Ability to do something well."]),
            q("What is vocational training?", "Learning specific job skills", ["Learning specific job skills", "General education", "Playing games", "Doing nothing"], ["Like plumbing, welding, cooking courses.", "Prepares you for a particular career.", "The answer is Learning specific job skills."]),
            q("What is teamwork?", "Working together to achieve a goal", ["Working together to achieve a goal", "Working alone always", "Fighting with others", "Not cooperating"], ["Everyone contributes their skills.", "Achieves more than working alone.", "The answer is Working together to achieve a goal."]),
            q("What is work-life balance?", "Managing time between work and personal life", ["Managing time between work and personal life", "Only working", "Only playing", "Never resting"], ["Time for job, family, and hobbies.", "Important for health and happiness.", "The answer is Managing time between work and personal life."]),
            q("What is minimum wage?", "Lowest amount employers can legally pay", ["Lowest amount employers can legally pay", "Maximum salary", "No payment", "Free work"], ["Protects workers from unfair pay.", "Set by government.", "The answer is Lowest amount employers can legally pay."]),
            q("What is a labor union?", "Organization that protects workers' rights", ["Organization that protects workers' rights", "A company", "A school", "A hospital"], ["Negotiates for better pay and conditions.", "Gives workers collective power.", "The answer is Organization that protects workers' rights."]),
            q("What is remote work?", "Working from home or anywhere", ["Working from home or anywhere", "Only working in office", "Not working", "Working on road"], ["Uses internet and computers.", "Became popular during pandemic.", "The answer is Working from home or anywhere."]),
            q("What is career development?", "Growing and advancing in your profession", ["Growing and advancing in your profession", "Staying in same position forever", "Quitting jobs", "Not learning"], ["Learning new skills and getting promotions.", "Planning your professional future.", "The answer is Growing and advancing in your profession."]),
            q("Why is every job important?", "All work contributes to society", ["All work contributes to society", "Only some jobs matter", "Most jobs are useless", "Work is not important"], ["From cleaning to teaching, all are needed.", "Everyone deserves respect for their work.", "The answer is All work contributes to society."])
        ])
    ])
])

# CHAPTER 13: Our Festivals
ch13 = c("evs_our_festivals", "Our Festivals", 13, "🎊", "Celebrating together", [
    l("BEGINNER", [
        s(1, [
            q("What is a festival?", "A special day of celebration", ["A special day of celebration", "A normal day", "A sad day", "A working day"], ["People celebrate with joy.", "There are special foods and activities.", "The answer is A special day of celebration."]),
            q("Which festival is called the festival of lights?", "Diwali", ["Diwali", "Holi", "Christmas", "Eid"], ["People light diyas and candles.", "Fireworks light up the sky.", "The answer is Diwali."]),
            q("Which festival is called the festival of colors?", "Holi", ["Holi", "Diwali", "Christmas", "Eid"], ["People throw colored powder.", "Everyone plays with colors and water.", "The answer is Holi."]),
            q("On which festival do we celebrate the birth of Jesus?", "Christmas", ["Christmas", "Diwali", "Holi", "Eid"], ["People decorate Christmas trees.", "Santa Claus brings gifts.", "The answer is Christmas."]),
            q("Which festival comes after Ramadan?", "Eid", ["Eid", "Diwali", "Holi", "Christmas"], ["Muslims celebrate after fasting.", "People wear new clothes and share sweets.", "The answer is Eid."]),
            q("What do we do on festivals?", "Celebrate, eat special food, meet family", ["Celebrate, eat special food, meet family", "Fight", "Stay alone", "Be sad"], ["It's a time of joy and togetherness.", "We enjoy with loved ones.", "The answer is Celebrate, eat special food, meet family."]),
            q("Which festival celebrates the victory of good over evil?", "Dussehra", ["Dussehra", "Holi", "Christmas", "New Year"], ["Celebrates Lord Rama's victory.", "Effigies of Ravana are burned.", "The answer is Dussehra."]),
            q("Which festival is the harvest festival?", "Pongal or Makar Sankranti", ["Pongal or Makar Sankranti", "Diwali", "Holi", "Christmas"], ["Farmers thank nature for good crops.", "Celebrated in January.", "The answer is Pongal or Makar Sankranti."]),
            q("What do we celebrate on Independence Day?", "Freedom of our country", ["Freedom of our country", "A birthday", "A wedding", "Nothing special"], ["India became free on August 15, 1947.", "We hoist the national flag.", "The answer is Freedom of our country."]),
            q("Why do we celebrate festivals?", "To spread joy and strengthen bonds", ["To spread joy and strengthen bonds", "To fight", "To be sad", "No reason"], ["Brings families and communities together.", "Keeps our traditions alive.", "The answer is To spread joy and strengthen bonds."])
        ]),
        s(2, [
            q("Which festival celebrates the birth of Lord Krishna?", "Janmashtami", ["Janmashtami", "Diwali", "Holi", "Christmas"], ["Celebrated in August.", "People fast and sing devotional songs.", "The answer is Janmashtami."]),
            q("Which festival celebrates the birth of Lord Ganesha?", "Ganesh Chaturthi", ["Ganesh Chaturthi", "Diwali", "Holi", "Dussehra"], ["Clay idols of Ganesha are worshipped.", "Celebrated for 10 days.", "The answer is Ganesh Chaturthi."]),
            q("What do we celebrate on Republic Day?", "Our Constitution came into effect", ["Our Constitution came into effect", "Independence", "A birthday", "Nothing"], ["Celebrated on January 26.", "Grand parade in Delhi.", "The answer is Our Constitution came into effect."]),
            q("Which festival celebrates the bond between brothers and sisters?", "Raksha Bandhan", ["Raksha Bandhan", "Diwali", "Holi", "Christmas"], ["Sisters tie rakhi on brothers' wrists.", "Brothers promise to protect sisters.", "The answer is Raksha Bandhan."]),
            q("What is Guru Nanak Jayanti?", "Birthday of Guru Nanak", ["Birthday of Guru Nanak", "A harvest festival", "A color festival", "A light festival"], ["Founder of Sikhism.", "Sikhs celebrate with prayers and processions.", "The answer is Birthday of Guru Nanak."]),
            q("What is Buddha Purnima?", "Birthday of Lord Buddha", ["Birthday of Lord Buddha", "A harvest festival", "A light festival", "A color festival"], ["Buddhists celebrate with prayers.", "Falls on a full moon day.", "The answer is Birthday of Lord Buddha."]),
            q("What is Mahavir Jayanti?", "Birthday of Lord Mahavira", ["Birthday of Lord Mahavira", "A harvest festival", "A light festival", "A color festival"], ["Founder of Jainism.", "Jains celebrate with prayers and charity.", "The answer is Birthday of Lord Mahavira."]),
            q("What do we do on New Year?", "Welcome the new year with celebrations", ["Welcome the new year with celebrations", "Sleep all day", "Be sad", "Nothing special"], ["People make resolutions.", "Celebrate with parties and fireworks.", "The answer is Welcome the new year with celebrations."]),
            q("What is Onam?", "Harvest festival of Kerala", ["Harvest festival of Kerala", "A light festival", "A color festival", "A winter festival"], ["People make flower carpets.", "Boat races and special feast.", "The answer is Harvest festival of Kerala."]),
            q("What should we do during festivals?", "Celebrate peacefully and include everyone", ["Celebrate peacefully and include everyone", "Fight with others", "Exclude people", "Be mean"], ["Respect all religions and traditions.", "Share joy with everyone.", "The answer is Celebrate peacefully and include everyone."])
        ])
    ]),
    l("PRO", [
        s(1, [
            q("What is the significance of festivals?", "Preserve culture and bring people together", ["Preserve culture and bring people together", "Waste time", "Create problems", "No significance"], ["Pass traditions to next generation.", "Strengthen social bonds.", "The answer is Preserve culture and bring people together."]),
            q("What is a secular festival?", "Festival celebrated by all religions", ["Festival celebrated by all religions", "Only religious festival", "No celebration", "A sad day"], ["Like Independence Day, Republic Day.", "Unites people beyond religion.", "The answer is Festival celebrated by all religions."]),
            q("What is a religious festival?", "Festival specific to a religion", ["Festival specific to a religion", "Celebrated by everyone", "Not a festival", "A working day"], ["Like Diwali for Hindus, Christmas for Christians.", "Based on religious beliefs and stories.", "The answer is Festival specific to a religion."]),
            q("What is cultural diversity in festivals?", "Different communities have different celebrations", ["Different communities have different celebrations", "Everyone celebrates same way", "No diversity", "Only one festival"], ["India has many religions and cultures.", "Each has unique festivals and traditions.", "The answer is Different communities have different celebrations."]),
            q("What is the importance of fasting during festivals?", "Spiritual purification and discipline", ["Spiritual purification and discipline", "To starve", "No importance", "To waste time"], ["Many religions practice fasting.", "Teaches self-control and devotion.", "The answer is Spiritual purification and discipline."]),
            q("What is a pilgrimage?", "Religious journey to holy places", ["Religious journey to holy places", "A vacation", "A business trip", "A school trip"], ["Like Hajj for Muslims, Kumbh for Hindus.", "Considered spiritually important.", "The answer is Religious journey to holy places."]),
            q("What is the environmental impact of festivals?", "Can cause pollution if not celebrated responsibly", ["Can cause pollution if not celebrated responsibly", "Always good for environment", "No impact", "Only positive effects"], ["Firecrackers pollute air.", "Plastic decorations harm nature.", "The answer is Can cause pollution if not celebrated responsibly."]),
            q("What are eco-friendly celebrations?", "Celebrating without harming environment", ["Celebrating without harming environment", "Using lots of plastic", "Polluting", "Wasting resources"], ["Using clay idols, avoiding firecrackers.", "Reducing waste and noise.", "The answer is Celebrating without harming environment."]),
            q("What is communal harmony?", "Different communities living peacefully together", ["Different communities living peacefully together", "Fighting between groups", "Separation", "Hatred"], ["Respecting all religions and cultures.", "Celebrating festivals together.", "The answer is Different communities living peacefully together."]),
            q("How do festivals promote unity?", "Bring people together beyond differences", ["Bring people together beyond differences", "Divide people", "Create conflicts", "Separate communities"], ["Shared celebrations create bonds.", "People forget differences and enjoy together.", "The answer is Bring people together beyond differences."])
        ]),
        s(2, [
            q("What is the origin of most festivals?", "Historical events, seasons, or religious stories", ["Historical events, seasons, or religious stories", "Random dates", "No origin", "Modern inventions"], ["Each festival has a story or reason.", "Passed down through generations.", "The answer is Historical events, seasons, or religious stories."]),
            q("What is a carnival?", "Public celebration with parades and entertainment", ["Public celebration with parades and entertainment", "A sad event", "A private party", "A working day"], ["Like Rio Carnival, Goa Carnival.", "Music, dance, and colorful costumes.", "The answer is Public celebration with parades and entertainment."]),
            q("What is the economic impact of festivals?", "Boosts business and employment", ["Boosts business and employment", "Harms economy", "No impact", "Only negative effects"], ["People buy new clothes, gifts, decorations.", "Creates jobs and increases sales.", "The answer is Boosts business and employment."]),
            q("What is a traditional ritual?", "Customary practice passed through generations", ["Customary practice passed through generations", "A new invention", "A random act", "No meaning"], ["Like lighting diyas, tying rakhi.", "Has cultural or religious significance.", "The answer is Customary practice passed through generations."]),
            q("What is interfaith celebration?", "People of different religions celebrating together", ["People of different religions celebrating together", "Only one religion celebrating", "No celebration", "Fighting"], ["Promotes understanding and respect.", "Shows unity in diversity.", "The answer is People of different religions celebrating together."]),
            q("What is the role of food in festivals?", "Special dishes mark celebrations and bring joy", ["Special dishes mark celebrations and bring joy", "No role", "Food is not important", "Only decoration"], ["Each festival has traditional foods.", "Sharing food strengthens bonds.", "The answer is Special dishes mark celebrations and bring joy."]),
            q("What is a folk festival?", "Celebration of local culture and traditions", ["Celebration of local culture and traditions", "A religious festival", "A national festival", "No celebration"], ["Like Bihu in Assam, Lohri in Punjab.", "Unique to specific regions.", "The answer is Celebration of local culture and traditions."]),
            q("What is the significance of music and dance in festivals?", "Express joy and preserve cultural heritage", ["Express joy and preserve cultural heritage", "No significance", "Just noise", "Waste of time"], ["Traditional songs and dances performed.", "Keeps art forms alive.", "The answer is Express joy and preserve cultural heritage."]),
            q("What is responsible celebration?", "Enjoying while being mindful of others and environment", ["Enjoying while being mindful of others and environment", "Doing whatever you want", "Harming others", "Polluting"], ["Keeping noise levels reasonable.", "Not wasting resources.", "The answer is Enjoying while being mindful of others and environment."]),
            q("How can we make festivals more inclusive?", "Invite and include people from all backgrounds", ["Invite and include people from all backgrounds", "Exclude others", "Celebrate alone", "Be discriminatory"], ["Share joy with neighbors and community.", "Respect and learn about different traditions.", "The answer is Invite and include people from all backgrounds."])
        ])
    ])
])

# Read current file
with open('app/src/main/assets/json/evs_complete.json', 'r', encoding='utf-8') as f:
    data = json.load(f)

# Add chapters 12 and 13
data['chapters'].extend([ch12, ch13])

# Save
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(data, f, ensure_ascii=False, indent=2)

print(f"✓ Added Chapter 12: People At Work (40 questions)")
print(f"✓ Added Chapter 13: Our Festivals (40 questions)")
print(f"✓ Total chapters now: {len(data['chapters'])}")
print(f"✓ Total questions: {len(data['chapters']) * 40}")
print(f"✓ Progress: {len(data['chapters'])}/21 chapters ({len(data['chapters'])*100//21}%)")
print("\nContinuing with chapters 14-15...")
