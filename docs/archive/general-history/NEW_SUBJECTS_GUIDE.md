# New Subjects to Add to MathWiz

## Summary
Add 5 new subjects with 2 beginner and 2 pro level sets each (10 questions per set):
1. English Grammar
2. General Knowledge (GK)
3. Environmental Studies (EVS)
4. Hindi Grammar
5. Computer

## Instructions
Add the following code to `QuizDataSource.kt` before the closing `}` brace at the end of the file.

## Code to Add

```kotlin
    // ── Chapter 12 · English Grammar ─────────────────────────────────────────

    private fun chapter12EnglishGrammar() = Chapter(
        id = "eng", icon = "📝", name = "English Grammar",
        subtitle = "Parts of speech, tenses, sentences",
        colorHex = 0xFF10B981L, backgroundColorHex = 0xFFD1FAE5L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch12s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch12s2()),
            QuizSet(3, QuizLevel.PRO,      ch12s3()),
            QuizSet(4, QuizLevel.PRO,      ch12s4()),
        ),
    )

    private fun ch12s1() = listOf(
        qq("Which is a NOUN?", "Book", "Run", "Happy", "Quickly"),
        qq("Which is a VERB?", "Jump", "Table", "Beautiful", "Slowly"),
        qq("Which is an ADJECTIVE?", "Beautiful", "Run", "Book", "Quickly"),
        qq("Plural of 'child'?", "Children", "Childs", "Childes", "Childrens"),
        qq("Which is correct?", "I am happy", "I is happy", "I are happy", "I be happy"),
        qq("Opposite of 'hot'?", "Cold", "Warm", "Cool", "Heat"),
        qq("Which is a PRONOUN?", "She", "Book", "Run", "Happy"),
        qq("Past tense of 'go'?", "Went", "Goed", "Gone", "Going"),
        qq("Which sentence is correct?", "She is a teacher", "She are a teacher", "She am a teacher", "She be a teacher"),
        qq("Which is an ADVERB?", "Quickly", "Quick", "Book", "Happy"),
    )

    private fun ch12s2() = listOf(
        qq("Which article is correct: ___ apple?", "An", "A", "The", "No article"),
        qq("Plural of 'mouse'?", "Mice", "Mouses", "Mices", "Mousies"),
        qq("Which is a PREPOSITION?", "On", "Run", "Happy", "Book"),
        qq("Past tense of 'eat'?", "Ate", "Eated", "Eaten", "Eating"),
        qq("Which is correct?", "They are playing", "They is playing", "They am playing", "They be playing"),
        qq("Opposite of 'big'?", "Small", "Large", "Huge", "Tiny"),
        qq("Which is a CONJUNCTION?", "And", "Run", "Happy", "Book"),
        qq("Future tense: I ___ go tomorrow.", "Will", "Am", "Was", "Have"),
        qq("Which is correct?", "He has two books", "He have two books", "He haves two books", "He having two books"),
        qq("Synonym of 'happy'?", "Joyful", "Sad", "Angry", "Tired"),
    )

    private fun ch12s3() = listOf(
        qq("Which is in PAST CONTINUOUS tense?", "I was reading", "I read", "I am reading", "I will read"),
        qq("Identify the SUBJECT: The cat drinks milk.", "The cat", "Drinks", "Milk", "The"),
        qq("Which is PASSIVE voice?", "The ball was kicked by him", "He kicked the ball", "He kicks the ball", "He will kick the ball"),
        qq("Comparative form of 'good'?", "Better", "Gooder", "Best", "More good"),
        qq("Which is a COMPOUND sentence?", "I ran and he walked", "I ran", "He walked", "Running fast"),
        qq("Identify the OBJECT: She reads books.", "Books", "She", "Reads", "She reads"),
        qq("Which is PRESENT PERFECT tense?", "I have eaten", "I eat", "I ate", "I am eating"),
        qq("Superlative form of 'bad'?", "Worst", "Badder", "Baddest", "More bad"),
        qq("Which is an INTERJECTION?", "Wow!", "Run", "Happy", "Book"),
        qq("Which is INDIRECT speech?", "He said that he was tired", "He said I am tired", "He says I am tired", "He is tired"),
    )

    private fun ch12s4() = listOf(
        qq("Identify the CLAUSE: When it rains, I stay home.", "When it rains", "I stay", "Home", "Rains"),
        qq("Which is FUTURE CONTINUOUS tense?", "I will be studying", "I study", "I studied", "I have studied"),
        qq("Which is a COMPLEX sentence?", "Although it rained, we played", "It rained", "We played", "Raining hard"),
        qq("Identify the ADVERB: She sings beautifully.", "Beautifully", "She", "Sings", "She sings"),
        qq("Which is PAST PERFECT tense?", "I had finished", "I finish", "I finished", "I am finishing"),
        qq("Which is ACTIVE voice?", "The teacher teaches students", "Students are taught by teacher", "Students were taught", "Being taught"),
        qq("Identify the ADJECTIVE CLAUSE: The book that I read was good.", "That I read", "The book", "Was good", "I read"),
        qq("Which is a GERUND?", "Swimming is fun", "I swim", "Swam yesterday", "Will swim"),
        qq("Which shows POSSESSION?", "John's book", "John book", "Book of John", "Johns book"),
        qq("Which is CONDITIONAL sentence?", "If it rains, I will stay home", "It rains", "I stay home", "Raining now"),
    )

    // ── Chapter 13 · General Knowledge ──────────────────────────────────────

    private fun chapter13GeneralKnowledge() = Chapter(
        id = "gk", icon = "🌍", name = "General Knowledge",
        subtitle = "World, India, science, history",
        colorHex = 0xFF0EA5E9L, backgroundColorHex = 0xFFE0F2FEL,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch13s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch13s2()),
            QuizSet(3, QuizLevel.PRO,      ch13s3()),
            QuizSet(4, QuizLevel.PRO,      ch13s4()),
        ),
    )

    private fun ch13s1() = listOf(
        qq("Capital of India?", "New Delhi", "Mumbai", "Kolkata", "Chennai"),
        qq("How many days in a week?", "7", "5", "6", "8"),
        qq("National bird of India?", "Peacock", "Parrot", "Eagle", "Sparrow"),
        qq("How many colors in a rainbow?", "7", "5", "6", "8"),
        qq("Largest planet in solar system?", "Jupiter", "Earth", "Mars", "Saturn"),
        qq("National animal of India?", "Tiger", "Lion", "Elephant", "Leopard"),
        qq("How many continents are there?", "7", "5", "6", "8"),
        qq("Which is the hottest planet?", "Venus", "Mercury", "Mars", "Jupiter"),
        qq("National flower of India?", "Lotus", "Rose", "Sunflower", "Jasmine"),
        qq("How many months in a year?", "12", "10", "11", "13"),
    )

    private fun ch13s2() = listOf(
        qq("Who is known as Father of Nation in India?", "Mahatma Gandhi", "Nehru", "Subhash Bose", "Bhagat Singh"),
        qq("Largest ocean in the world?", "Pacific", "Atlantic", "Indian", "Arctic"),
        qq("National game of India?", "Hockey", "Cricket", "Football", "Kabaddi"),
        qq("How many states in India?", "28", "25", "29", "30"),
        qq("Smallest planet in solar system?", "Mercury", "Mars", "Venus", "Pluto"),
        qq("National anthem of India?", "Jana Gana Mana", "Vande Mataram", "Saare Jahan Se Achha", "Jai Hind"),
        qq("Longest river in India?", "Ganga", "Yamuna", "Brahmaputra", "Godavari"),
        qq("How many planets in solar system?", "8", "7", "9", "10"),
        qq("First Prime Minister of India?", "Jawaharlal Nehru", "Mahatma Gandhi", "Sardar Patel", "Indira Gandhi"),
        qq("Tallest mountain in the world?", "Mount Everest", "K2", "Kanchenjunga", "Nanda Devi"),
    )

    private fun ch13s3() = listOf(
        qq("Who invented the telephone?", "Alexander Graham Bell", "Thomas Edison", "Nikola Tesla", "Benjamin Franklin"),
        qq("Currency of Japan?", "Yen", "Yuan", "Won", "Rupee"),
        qq("Which gas do plants absorb?", "Carbon dioxide", "Oxygen", "Nitrogen", "Hydrogen"),
        qq("Who wrote 'Romeo and Juliet'?", "William Shakespeare", "Charles Dickens", "Mark Twain", "Jane Austen"),
        qq("Largest desert in the world?", "Sahara", "Gobi", "Arabian", "Thar"),
        qq("Who discovered gravity?", "Isaac Newton", "Albert Einstein", "Galileo", "Archimedes"),
        qq("Capital of France?", "Paris", "London", "Berlin", "Rome"),
        qq("Which organ pumps blood?", "Heart", "Lungs", "Liver", "Kidney"),
        qq("Who painted Mona Lisa?", "Leonardo da Vinci", "Michelangelo", "Picasso", "Van Gogh"),
        qq("Fastest land animal?", "Cheetah", "Lion", "Tiger", "Leopard"),
    )

    private fun ch13s4() = listOf(
        qq("Who invented the light bulb?", "Thomas Edison", "Nikola Tesla", "Benjamin Franklin", "Alexander Bell"),
        qq("Which is the smallest bone in human body?", "Stapes (in ear)", "Finger bone", "Toe bone", "Nose bone"),
        qq("Who wrote the Indian National Anthem?", "Rabindranath Tagore", "Bankim Chandra", "Sarojini Naidu", "Subhash Bose"),
        qq("Which planet is known as Red Planet?", "Mars", "Venus", "Jupiter", "Saturn"),
        qq("Who was the first woman Prime Minister of India?", "Indira Gandhi", "Pratibha Patil", "Sarojini Naidu", "Sonia Gandhi"),
        qq("Which is the longest river in the world?", "Nile", "Amazon", "Ganga", "Yangtze"),
        qq("Who discovered America?", "Christopher Columbus", "Vasco da Gama", "Marco Polo", "Ferdinand Magellan"),
        qq("Which is the largest country by area?", "Russia", "Canada", "China", "USA"),
        qq("Who invented the computer?", "Charles Babbage", "Alan Turing", "Bill Gates", "Steve Jobs"),
        qq("Which is the smallest country in the world?", "Vatican City", "Monaco", "San Marino", "Liechtenstein"),
    )

    // ── Chapter 14 · Environmental Studies (EVS) ────────────────────────────

    private fun chapter14EVS() = Chapter(
        id = "evs", icon = "🌱", name = "Environmental Studies",
        subtitle = "Nature, animals, plants, environment",
        colorHex = 0xFF059669L, backgroundColorHex = 0xFFD1FAE5L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch14s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch14s2()),
            QuizSet(3, QuizLevel.PRO,      ch14s3()),
            QuizSet(4, QuizLevel.PRO,      ch14s4()),
        ),
    )

    private fun ch14s1() = listOf(
        qq("Which gives us milk?", "Cow", "Hen", "Goat", "Horse"),
        qq("Which is a water animal?", "Fish", "Dog", "Cat", "Cow"),
        qq("Which is a bird?", "Parrot", "Dog", "Cat", "Fish"),
        qq("Which tree gives us coconut?", "Coconut tree", "Mango tree", "Banana tree", "Apple tree"),
        qq("Which is a wild animal?", "Lion", "Cow", "Dog", "Cat"),
        qq("Which gives us eggs?", "Hen", "Cow", "Goat", "Horse"),
        qq("Which is a pet animal?", "Dog", "Lion", "Tiger", "Bear"),
        qq("Which is a vegetable?", "Tomato", "Apple", "Mango", "Banana"),
        qq("Which is a fruit?", "Apple", "Potato", "Onion", "Carrot"),
        qq("Which is an insect?", "Butterfly", "Sparrow", "Fish", "Frog"),
    )

    private fun ch14s2() = listOf(
        qq("Which season comes after summer?", "Monsoon", "Winter", "Spring", "Autumn"),
        qq("Which is the largest land animal?", "Elephant", "Lion", "Tiger", "Bear"),
        qq("Which gas do we breathe in?", "Oxygen", "Carbon dioxide", "Nitrogen", "Hydrogen"),
        qq("Which is a root vegetable?", "Carrot", "Tomato", "Brinjal", "Capsicum"),
        qq("Which animal is called ship of the desert?", "Camel", "Horse", "Elephant", "Donkey"),
        qq("Which is a water source?", "River", "Mountain", "Desert", "Forest"),
        qq("Which is a natural disaster?", "Earthquake", "Rain", "Wind", "Cloud"),
        qq("Which is a renewable energy source?", "Solar energy", "Coal", "Petrol", "Diesel"),
        qq("Which is the king of jungle?", "Lion", "Tiger", "Elephant", "Bear"),
        qq("Which part of plant makes food?", "Leaves", "Roots", "Stem", "Flowers"),
    )

    private fun ch14s3() = listOf(
        qq("Which is the process by which plants make food?", "Photosynthesis", "Respiration", "Digestion", "Absorption"),
        qq("Which layer protects Earth from harmful rays?", "Ozone layer", "Atmosphere", "Stratosphere", "Troposphere"),
        qq("Which is a greenhouse gas?", "Carbon dioxide", "Oxygen", "Nitrogen", "Hydrogen"),
        qq("Which is an endangered animal?", "Tiger", "Dog", "Cat", "Cow"),
        qq("Which is a biodegradable waste?", "Food waste", "Plastic", "Glass", "Metal"),
        qq("Which is the main source of energy for Earth?", "Sun", "Moon", "Stars", "Wind"),
        qq("Which is a carnivorous animal?", "Lion", "Cow", "Goat", "Deer"),
        qq("Which is a herbivorous animal?", "Cow", "Lion", "Tiger", "Leopard"),
        qq("Which is the largest rainforest?", "Amazon", "Congo", "Sundarbans", "Taiga"),
        qq("Which is a water pollutant?", "Industrial waste", "Rain", "River", "Lake"),
    )

    private fun ch14s4() = listOf(
        qq("Which is the process of water cycle?", "Evaporation, Condensation, Precipitation", "Only Evaporation", "Only Rain", "Only Clouds"),
        qq("Which is a non-renewable resource?", "Coal", "Solar energy", "Wind energy", "Water"),
        qq("Which is the main cause of global warming?", "Greenhouse gases", "Rain", "Wind", "Clouds"),
        qq("Which is an omnivorous animal?", "Bear", "Cow", "Lion", "Deer"),
        qq("Which is the largest coral reef?", "Great Barrier Reef", "Red Sea Reef", "Caribbean Reef", "Indian Reef"),
        qq("Which is a method of soil conservation?", "Terrace farming", "Deforestation", "Overgrazing", "Mining"),
        qq("Which is the main component of air?", "Nitrogen", "Oxygen", "Carbon dioxide", "Hydrogen"),
        qq("Which is a migratory bird?", "Siberian Crane", "Sparrow", "Crow", "Pigeon"),
        qq("Which is the process of converting waste into useful products?", "Recycling", "Burning", "Dumping", "Burying"),
        qq("Which is the main cause of deforestation?", "Cutting trees for agriculture", "Planting trees", "Rain", "Wind"),
    )

    // ── Chapter 15 · Hindi Grammar ──────────────────────────────────────────

    private fun chapter15HindiGrammar() = Chapter(
        id = "hin", icon = "🔤", name = "Hindi Grammar",
        subtitle = "Vyakaran, shabd, vakya",
        colorHex = 0xFFFF6B35L, backgroundColorHex = 0xFFFFE5D9L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch15s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch15s2()),
            QuizSet(3, QuizLevel.PRO,      ch15s3()),
            QuizSet(4, QuizLevel.PRO,      ch15s4()),
        ),
    )

    private fun ch15s1() = listOf(
        qq("Hindi mein kitne swar hain?", "11", "10", "12", "13"),
        qq("Hindi mein kitne vyanjan hain?", "33", "30", "35", "40"),
        qq("'Ladka' ka bahuvachan?", "Ladke", "Ladkon", "Ladkiyan", "Ladki"),
        qq("'Kitab' ka paryayvachi?", "Pustak", "Kagaz", "Pen", "Bag"),
        qq("'Bada' ka viloam?", "Chota", "Mota", "Patla", "Lamba"),
        qq("Sangya kise kahte hain?", "Naam", "Kriya", "Visheshan", "Sarvanam"),
        qq("'Main' kaun sa sarvanam hai?", "Purush vachak", "Nij vachak", "Sambandh vachak", "Prashn vachak"),
        qq("'Aur' kaun sa shabd hai?", "Yojak", "Sangya", "Kriya", "Visheshan"),
        qq("'Sundar' kaun sa shabd hai?", "Visheshan", "Sangya", "Kriya", "Sarvanam"),
        qq("'Khana' kaun sa shabd hai?", "Kriya", "Sangya", "Visheshan", "Sarvanam"),
    )

    private fun ch15s2() = listOf(
        qq("'Ghar' ka bahuvachan?", "Ghar", "Gharon", "Ghare", "Ghariya"),
        qq("'Achha' ka stri ling?", "Achhi", "Achhe", "Achha", "Achchan"),
        qq("'Raja' ka stri ling?", "Rani", "Rajkumari", "Maharani", "Rajmata"),
        qq("'Dhire' ka viloam?", "Tez", "Dheere", "Aaram se", "Jaldi"),
        qq("'Raat' ka paryayvachi?", "Ratri", "Din", "Shaam", "Subah"),
        qq("'Wah!' kaun sa shabd hai?", "Vismayadi bodhak", "Sangya", "Kriya", "Visheshan"),
        qq("'Mera' kaun sa sarvanam hai?", "Sambandh vachak", "Purush vachak", "Nij vachak", "Prashn vachak"),
        qq("'Kaun' kaun sa sarvanam hai?", "Prashn vachak", "Purush vachak", "Nij vachak", "Sambandh vachak"),
        qq("'Phool' ka bahuvachan?", "Phool", "Phoolon", "Phoole", "Phooliya"),
        qq("'Kala' ka stri ling?", "Kali", "Kale", "Kala", "Kalan"),
    )

    private fun ch15s3() = listOf(
        qq("'Bhavishya kaal' ka udaharan?", "Main kal jaunga", "Main ja raha hun", "Main gaya", "Main jata hun"),
        qq("'Vartaman kaal' ka udaharan?", "Main ja raha hun", "Main jaunga", "Main gaya", "Main gaya tha"),
        qq("'Bhoot kaal' ka udaharan?", "Main gaya", "Main jaunga", "Main ja raha hun", "Main jata hun"),
        qq("'Samuchay bodhak' ka udaharan?", "Aur", "Kyunki", "Lekin", "Parantu"),
        qq("'Karan vachak' ka udaharan?", "Kyunki", "Aur", "Ya", "Tatha"),
        qq("'Kriya visheshan' ka udaharan?", "Dhire", "Sundar", "Ladka", "Khana"),
        qq("'Jativachak sangya' ka udaharan?", "Ladka", "Ram", "Delhi", "Ganga"),
        qq("'Vyaktivachak sangya' ka udaharan?", "Ram", "Ladka", "Shahar", "Nadi"),
        qq("'Bhavvachak sangya' ka udaharan?", "Khushi", "Ladka", "Ram", "Delhi"),
        qq("'Samuhvachak sangya' ka udaharan?", "Janta", "Ladka", "Ram", "Khushi"),
    )

    private fun ch15s4() = listOf(
        qq("'Kartri vachya' ka udaharan?", "Ram khana khata hai", "Ram se khana khaya jata hai", "Ram ko khana khana hai", "Ram ne khana khaya"),
        qq("'Karmani vachya' ka udaharan?", "Ram se khana khaya jata hai", "Ram khana khata hai", "Ram khana khayega", "Ram khana kha raha hai"),
        qq("'Anekarthi shabd' ka udaharan?", "Kal (yesterday/tomorrow)", "Aaj", "Kal", "Parson"),
        qq("'Yuglam shabd' ka udaharan?", "Roti-kapda", "Roti", "Kapda", "Makaan"),
        qq("'Muhavara' ka udaharan?", "Aankhon mein dhool jhonkna", "Aankhon mein dekh", "Dhool jhonkna", "Aankhon se dekhna"),
        qq("'Lokokti' ka udaharan?", "Jaisi karni waisi bharni", "Karni hai", "Bharni hai", "Jaisa karega"),
        qq("'Sandhi' ka udaharan?", "Vidyalaya = Vidya + Alaya", "Vidya", "Alaya", "Vidyarthi"),
        qq("'Samas' ka udaharan?", "Rajkumar = Raja ka kumar", "Raja", "Kumar", "Rajkumari"),
        qq("'Upsarg' ka udaharan?", "Pra-gati", "Gati", "Pragati", "Gaman"),
        qq("'Pratyay' ka udaharan?", "Sundar-ta", "Sundar", "Sundarta", "Sunder"),
    )

    // ── Chapter 16 · Computer ───────────────────────────────────────────────

    private fun chapter16Computer() = Chapter(
        id = "comp", icon = "💻", name = "Computer",
        subtitle = "Hardware, software, internet, basics",
        colorHex = 0xFF6366F1L, backgroundColorHex = 0xFFE0E7FFL,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch16s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch16s2()),
            QuizSet(3, QuizLevel.PRO,      ch16s3()),
            QuizSet(4, QuizLevel.PRO,      ch16s4()),
        ),
    )

    private fun ch16s1() = listOf(
        qq("Which is an input device?", "Keyboard", "Monitor", "Printer", "Speaker"),
        qq("Which is an output device?", "Monitor", "Keyboard", "Mouse", "Scanner"),
        qq("Brain of computer?", "CPU", "Monitor", "Keyboard", "Mouse"),
        qq("Full form of CPU?", "Central Processing Unit", "Computer Processing Unit", "Central Program Unit", "Computer Program Unit"),
        qq("Which is a storage device?", "Hard disk", "Monitor", "Keyboard", "Mouse"),
        qq("Which key is used to delete?", "Delete", "Enter", "Shift", "Ctrl"),
        qq("Which is a pointing device?", "Mouse", "Monitor", "Printer", "Speaker"),
        qq("Full form of RAM?", "Random Access Memory", "Read Access Memory", "Random Application Memory", "Read Application Memory"),
        qq("Which is used to type?", "Keyboard", "Monitor", "Mouse", "Printer"),
        qq("Which is used to print?", "Printer", "Monitor", "Keyboard", "Mouse"),
    )

    private fun ch16s2() = listOf(
        qq("Full form of ROM?", "Read Only Memory", "Random Only Memory", "Read Output Memory", "Random Output Memory"),
        qq("Which is an operating system?", "Windows", "MS Word", "Paint", "Calculator"),
        qq("Which is a web browser?", "Chrome", "MS Word", "Paint", "Calculator"),
        qq("Full form of WWW?", "World Wide Web", "World Web Wide", "Wide World Web", "Web World Wide"),
        qq("Which is used to search on internet?", "Google", "MS Word", "Paint", "Calculator"),
        qq("Which is a social media?", "Facebook", "MS Word", "Paint", "Calculator"),
        qq("Full form of USB?", "Universal Serial Bus", "Universal System Bus", "United Serial Bus", "United System Bus"),
        qq("Which is an email service?", "Gmail", "MS Word", "Paint", "Calculator"),
        qq("Which key is used to save?", "Ctrl + S", "Ctrl + C", "Ctrl + V", "Ctrl + X"),
        qq("Which key is used to copy?", "Ctrl + C", "Ctrl + S", "Ctrl + V", "Ctrl + X"),
    )

    private fun ch16s3() = listOf(
        qq("Which is a programming language?", "Python", "MS Word", "Windows", "Chrome"),
        qq("Full form of HTML?", "HyperText Markup Language", "HyperText Making Language", "HighText Markup Language", "HighText Making Language"),
        qq("Which is a database software?", "MySQL", "MS Word", "Paint", "Calculator"),
        qq("Full form of PDF?", "Portable Document Format", "Portable Data Format", "Personal Document Format", "Personal Data Format"),
        qq("Which is an antivirus?", "Norton", "MS Word", "Paint", "Calculator"),
        qq("Full form of URL?", "Uniform Resource Locator", "Universal Resource Locator", "Uniform Reference Locator", "Universal Reference Locator"),
        qq("Which is a video calling app?", "Zoom", "MS Word", "Paint", "Calculator"),
        qq("Full form of LAN?", "Local Area Network", "Large Area Network", "Long Area Network", "Limited Area Network"),
        qq("Which is a cloud storage?", "Google Drive", "MS Word", "Paint", "Calculator"),
        qq("Full form of AI?", "Artificial Intelligence", "Automatic Intelligence", "Advanced Intelligence", "Applied Intelligence"),
    )

    private fun ch16s4() = listOf(
        qq("Which is a computer virus?", "Trojan", "Windows", "MS Word", "Chrome"),
        qq("Full form of HTTP?", "HyperText Transfer Protocol", "HyperText Transport Protocol", "HighText Transfer Protocol", "HighText Transport Protocol"),
        qq("Which is a spreadsheet software?", "MS Excel", "MS Word", "Paint", "Calculator"),
        qq("Full form of IP?", "Internet Protocol", "Internal Protocol", "Internet Program", "Internal Program"),
        qq("Which is a presentation software?", "MS PowerPoint", "MS Word", "Paint", "Calculator"),
        qq("Full form of VPN?", "Virtual Private Network", "Virtual Public Network", "Visual Private Network", "Visual Public Network"),
        qq("Which is a video editing software?", "Adobe Premiere", "MS Word", "Paint", "Calculator"),
        qq("Full form of GUI?", "Graphical User Interface", "General User Interface", "Graphical Utility Interface", "General Utility Interface"),
        qq("Which is a compression format?", "ZIP", "EXE", "TXT", "DOC"),
        qq("Full form of IoT?", "Internet of Things", "Internet of Technology", "Internal of Things", "Internal of Technology"),
    )
```

## Next Steps
1. Open `app/src/main/java/com/nishaantech/mathwiz/data/QuizDataSource.kt`
2. Scroll to the end of the file (before the closing `}`)
3. Add all the code above
4. Save the file
5. Build and run the app

The app will now have 16 chapters total:
- 11 Mathematics chapters (existing)
- 5 New subject chapters (English Grammar, GK, EVS, Hindi Grammar, Computer)

Each new subject has:
- 2 Beginner level sets (10 questions each)
- 2 Pro level sets (10 questions each)
- Total: 40 questions per subject
- Grand total: 200 new questions across 5 subjects
