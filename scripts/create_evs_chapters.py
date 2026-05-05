import json

# Define all 21 EVS chapters with their details
chapters_data = {
    "subject": "Environmental Studies",
    "chapters": [
        {
            "chapterId": "evs_about_me",
            "chapterName": "About Me",
            "chapterNumber": 1,
            "icon": "👤",
            "subtitle": "Learning about myself and my body",
            "colorHex": "0xFFFF6B6B",
            "backgroundColorHex": "0xFFFFE0E0",
            "levels": [
                {
                    "level": "BEGINNER",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "How many eyes do you have?",
                                    "correctAnswer": "Two",
                                    "options": ["Two", "One", "Three", "Four"],
                                    "hints": ["Look at your face in a mirror.", "Count the parts you use to see.", "The answer is Two."]
                                },
                                {
                                    "question": "What do we use to hear sounds?",
                                    "correctAnswer": "Ears",
                                    "options": ["Ears", "Eyes", "Nose", "Mouth"],
                                    "hints": ["Think about the parts of your head.", "This part helps you listen to music.", "The answer is Ears."]
                                },
                                {
                                    "question": "How many hands do you have?",
                                    "correctAnswer": "Two",
                                    "options": ["Two", "One", "Three", "Four"],
                                    "hints": ["Look at your arms.", "Count the parts you use to hold things.", "The answer is Two."]
                                },
                                {
                                    "question": "What do we use to smell?",
                                    "correctAnswer": "Nose",
                                    "options": ["Nose", "Mouth", "Ears", "Eyes"],
                                    "hints": ["It's in the middle of your face.", "You use it to smell flowers.", "The answer is Nose."]
                                },
                                {
                                    "question": "How many legs do you have?",
                                    "correctAnswer": "Two",
                                    "options": ["Two", "One", "Three", "Four"],
                                    "hints": ["Look down at your body.", "You use them to walk and run.", "The answer is Two."]
                                },
                                {
                                    "question": "What do we use to taste food?",
                                    "correctAnswer": "Tongue",
                                    "options": ["Tongue", "Teeth", "Lips", "Mouth"],
                                    "hints": ["It's inside your mouth.", "It helps you know if food is sweet or salty.", "The answer is Tongue."]
                                },
                                {
                                    "question": "What do we use to touch things?",
                                    "correctAnswer": "Hands and skin",
                                    "options": ["Hands and skin", "Eyes", "Ears", "Nose"],
                                    "hints": ["You feel things with this.", "It covers your whole body.", "The answer is Hands and skin."]
                                },
                                {
                                    "question": "How many fingers do you have on one hand?",
                                    "correctAnswer": "Five",
                                    "options": ["Five", "Four", "Six", "Three"],
                                    "hints": ["Hold up your hand and count.", "It's the same as the number of toes on one foot.", "The answer is Five."]
                                },
                                {
                                    "question": "What is the hard part inside your mouth?",
                                    "correctAnswer": "Teeth",
                                    "options": ["Teeth", "Tongue", "Lips", "Gums"],
                                    "hints": ["You use them to chew food.", "They are white and hard.", "The answer is Teeth."]
                                },
                                {
                                    "question": "What do we use to see?",
                                    "correctAnswer": "Eyes",
                                    "options": ["Eyes", "Nose", "Ears", "Mouth"],
                                    "hints": ["They are on your face.", "You use them to look at things.", "The answer is Eyes."]
                                }
                            ]
                        }
                    ]
                },
                {
                    "level": "PRO",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "What is the biggest bone in your body?",
                                    "correctAnswer": "Femur (thighbone)",
                                    "options": ["Femur (thighbone)", "Spine", "Skull", "Ribs"],
                                    "hints": ["It's in your leg.", "It helps you walk and run.", "The answer is Femur (thighbone)."]
                                },
                                {
                                    "question": "How many bones does a baby have?",
                                    "correctAnswer": "About 300",
                                    "options": ["About 300", "About 206", "About 150", "About 400"],
                                    "hints": ["Babies have more bones than adults.", "Some bones join together as they grow.", "The answer is About 300."]
                                },
                                {
                                    "question": "What pumps blood around your body?",
                                    "correctAnswer": "Heart",
                                    "options": ["Heart", "Lungs", "Brain", "Stomach"],
                                    "hints": ["It's inside your chest.", "You can feel it beating.", "The answer is Heart."]
                                },
                                {
                                    "question": "What do we breathe in?",
                                    "correctAnswer": "Oxygen",
                                    "options": ["Oxygen", "Carbon dioxide", "Nitrogen", "Hydrogen"],
                                    "hints": ["It's in the air around us.", "Our body needs it to live.", "The answer is Oxygen."]
                                },
                                {
                                    "question": "What helps you think and remember?",
                                    "correctAnswer": "Brain",
                                    "options": ["Brain", "Heart", "Lungs", "Stomach"],
                                    "hints": ["It's inside your head.", "It controls everything you do.", "The answer is Brain."]
                                },
                                {
                                    "question": "How many senses do humans have?",
                                    "correctAnswer": "Five",
                                    "options": ["Five", "Four", "Six", "Three"],
                                    "hints": ["Sight, hearing, smell, taste, and touch.", "Count them on your fingers.", "The answer is Five."]
                                },
                                {
                                    "question": "What helps you digest food?",
                                    "correctAnswer": "Stomach",
                                    "options": ["Stomach", "Heart", "Brain", "Lungs"],
                                    "hints": ["It's below your chest.", "Food goes here after you eat.", "The answer is Stomach."]
                                },
                                {
                                    "question": "What carries blood around your body?",
                                    "correctAnswer": "Blood vessels",
                                    "options": ["Blood vessels", "Nerves", "Muscles", "Bones"],
                                    "hints": ["They are like tiny tubes.", "Blood flows through them.", "The answer is Blood vessels."]
                                },
                                {
                                    "question": "What helps you move?",
                                    "correctAnswer": "Muscles",
                                    "options": ["Muscles", "Bones", "Skin", "Hair"],
                                    "hints": ["They are under your skin.", "They help you run and jump.", "The answer is Muscles."]
                                },
                                {
                                    "question": "How many teeth does an adult have?",
                                    "correctAnswer": "32",
                                    "options": ["32", "20", "28", "40"],
                                    "hints": ["Count your teeth carefully.", "Adults have more than children.", "The answer is 32."]
                                }
                            ]
                        }
                    ]
                }
            ]
        },
        {
            "chapterId": "evs_my_family",
            "chapterName": "My Family",
            "chapterNumber": 2,
            "icon": "👨‍👩‍👧‍👦",
            "subtitle": "Family members and relationships",
            "colorHex": "0xFF4ECDC4",
            "backgroundColorHex": "0xFFE0F7F6",
            "levels": [
                {
                    "level": "BEGINNER",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "Who is your mother's mother?",
                                    "correctAnswer": "Grandmother",
                                    "options": ["Grandmother", "Aunt", "Sister", "Cousin"],
                                    "hints": ["She is older than your mother.", "She is your parent's parent.", "The answer is Grandmother."]
                                },
                                {
                                    "question": "Who is your father's son?",
                                    "correctAnswer": "Brother",
                                    "options": ["Brother", "Cousin", "Uncle", "Nephew"],
                                    "hints": ["He shares the same parents as you.", "He is a boy in your family.", "The answer is Brother."]
                                },
                                {
                                    "question": "Who is your mother's sister?",
                                    "correctAnswer": "Aunt",
                                    "options": ["Aunt", "Cousin", "Sister", "Grandmother"],
                                    "hints": ["She is your mother's sibling.", "She is not your mother.", "The answer is Aunt."]
                                },
                                {
                                    "question": "Who is your father's father?",
                                    "correctAnswer": "Grandfather",
                                    "options": ["Grandfather", "Uncle", "Brother", "Cousin"],
                                    "hints": ["He is older than your father.", "He is your parent's parent.", "The answer is Grandfather."]
                                },
                                {
                                    "question": "Who is your father's brother?",
                                    "correctAnswer": "Uncle",
                                    "options": ["Uncle", "Cousin", "Brother", "Nephew"],
                                    "hints": ["He is your father's sibling.", "He is a man in your family.", "The answer is Uncle."]
                                },
                                {
                                    "question": "Who is your aunt's daughter?",
                                    "correctAnswer": "Cousin",
                                    "options": ["Cousin", "Sister", "Niece", "Daughter"],
                                    "hints": ["She is your aunt's child.", "She is not your sister.", "The answer is Cousin."]
                                },
                                {
                                    "question": "Who is your mother's father?",
                                    "correctAnswer": "Grandfather",
                                    "options": ["Grandfather", "Uncle", "Father", "Cousin"],
                                    "hints": ["He is your mother's parent.", "He is older than your mother.", "The answer is Grandfather."]
                                },
                                {
                                    "question": "Who is your sister's brother?",
                                    "correctAnswer": "You or your brother",
                                    "options": ["You or your brother", "Your father", "Your uncle", "Your cousin"],
                                    "hints": ["He shares the same parents.", "He could be you.", "The answer is You or your brother."]
                                },
                                {
                                    "question": "Who is your uncle's son?",
                                    "correctAnswer": "Cousin",
                                    "options": ["Cousin", "Brother", "Nephew", "Son"],
                                    "hints": ["He is your uncle's child.", "He is not your brother.", "The answer is Cousin."]
                                },
                                {
                                    "question": "Who takes care of you at home?",
                                    "correctAnswer": "Parents",
                                    "options": ["Parents", "Teachers", "Friends", "Neighbors"],
                                    "hints": ["They are your mother and father.", "They love you and care for you.", "The answer is Parents."]
                                }
                            ]
                        }
                    ]
                },
                {
                    "level": "PRO",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "What is a family tree?",
                                    "correctAnswer": "A chart showing family relationships",
                                    "options": ["A chart showing family relationships", "A real tree", "A book about families", "A game"],
                                    "hints": ["It shows how family members are related.", "It looks like a tree with branches.", "The answer is A chart showing family relationships."]
                                },
                                {
                                    "question": "What do we call your mother's parents together?",
                                    "correctAnswer": "Maternal grandparents",
                                    "options": ["Maternal grandparents", "Paternal grandparents", "Ancestors", "Relatives"],
                                    "hints": ["They are on your mother's side.", "They are your grandparents.", "The answer is Maternal grandparents."]
                                },
                                {
                                    "question": "What do we call your father's parents together?",
                                    "correctAnswer": "Paternal grandparents",
                                    "options": ["Paternal grandparents", "Maternal grandparents", "Ancestors", "Relatives"],
                                    "hints": ["They are on your father's side.", "They are your grandparents.", "The answer is Paternal grandparents."]
                                },
                                {
                                    "question": "What is a sibling?",
                                    "correctAnswer": "Your brother or sister",
                                    "options": ["Your brother or sister", "Your cousin", "Your friend", "Your neighbor"],
                                    "hints": ["They share the same parents as you.", "You live in the same house.", "The answer is Your brother or sister."]
                                },
                                {
                                    "question": "What do we call all your relatives together?",
                                    "correctAnswer": "Family",
                                    "options": ["Family", "Tribe", "Clan", "Group"],
                                    "hints": ["They are all related to you.", "You share blood or marriage bonds.", "The answer is Family."]
                                },
                                {
                                    "question": "What is a generation?",
                                    "correctAnswer": "People born around the same time",
                                    "options": ["People born around the same time", "A type of family", "A family tree", "A relationship"],
                                    "hints": ["Your parents are one generation.", "You are another generation.", "The answer is People born around the same time."]
                                },
                                {
                                    "question": "What do we call your cousin's child?",
                                    "correctAnswer": "Second cousin",
                                    "options": ["Second cousin", "Nephew", "Niece", "Relative"],
                                    "hints": ["They are your cousin's child.", "They are not your direct cousin.", "The answer is Second cousin."]
                                },
                                {
                                    "question": "What is an ancestor?",
                                    "correctAnswer": "A family member from the past",
                                    "options": ["A family member from the past", "A living relative", "A friend", "A neighbor"],
                                    "hints": ["They lived before you were born.", "Your grandparents are your ancestors.", "The answer is A family member from the past."]
                                },
                                {
                                    "question": "What do we call your brother's or sister's child?",
                                    "correctAnswer": "Niece or nephew",
                                    "options": ["Niece or nephew", "Cousin", "Sibling", "Relative"],
                                    "hints": ["They are your sibling's child.", "They are not your child.", "The answer is Niece or nephew."]
                                },
                                {
                                    "question": "What is a nuclear family?",
                                    "correctAnswer": "Parents and their children",
                                    "options": ["Parents and their children", "Extended family", "All relatives", "A large family"],
                                    "hints": ["It's the smallest family unit.", "It includes mother, father, and kids.", "The answer is Parents and their children."]
                                }
                            ]
                        }
                    ]
                }
            ]
        },
        {
            "chapterId": "evs_fun_with_family",
            "chapterName": "Fun With The Family",
            "chapterNumber": 3,
            "icon": "🎉",
            "subtitle": "Family activities and bonding",
            "colorHex": "0xFFFFD93D",
            "backgroundColorHex": "0xFFFFF8DC",
            "levels": [
                {
                    "level": "BEGINNER",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "What is a good activity to do with your family?",
                                    "correctAnswer": "Playing together",
                                    "options": ["Playing together", "Fighting", "Ignoring each other", "Sleeping"],
                                    "hints": ["It makes everyone happy.", "You do it together.", "The answer is Playing together."]
                                },
                                {
                                    "question": "What meal do families eat together?",
                                    "correctAnswer": "Dinner",
                                    "options": ["Dinner", "Breakfast", "Lunch", "All of these"],
                                    "hints": ["It's usually in the evening.", "Everyone sits together.", "The answer is Dinner."]
                                },
                                {
                                    "question": "What do we do on holidays with family?",
                                    "correctAnswer": "Celebrate together",
                                    "options": ["Celebrate together", "Work alone", "Stay in bed", "Ignore each other"],
                                    "hints": ["It's a special time.", "Everyone is happy.", "The answer is Celebrate together."]
                                },
                                {
                                    "question": "What is a family game?",
                                    "correctAnswer": "A game played together",
                                    "options": ["A game played together", "A game played alone", "A game on TV", "A game at school"],
                                    "hints": ["Everyone participates.", "It's fun for all.", "The answer is A game played together."]
                                },
                                {
                                    "question": "What do families do on weekends?",
                                    "correctAnswer": "Spend time together",
                                    "options": ["Spend time together", "Work all day", "Sleep all day", "Go to school"],
                                    "hints": ["It's a day off.", "Everyone is home.", "The answer is Spend time together."]
                                },
                                {
                                    "question": "What is a family outing?",
                                    "correctAnswer": "Going somewhere together",
                                    "options": ["Going somewhere together", "Staying home", "Going alone", "Going to work"],
                                    "hints": ["Everyone goes together.", "It's outside the house.", "The answer is Going somewhere together."]
                                },
                                {
                                    "question": "What do we call a family gathering?",
                                    "correctAnswer": "A meeting of family members",
                                    "options": ["A meeting of family members", "A party", "A celebration", "A holiday"],
                                    "hints": ["Everyone comes together.", "It's a special occasion.", "The answer is A meeting of family members."]
                                },
                                {
                                    "question": "What is a good way to show love to family?",
                                    "correctAnswer": "Hugging and caring",
                                    "options": ["Hugging and caring", "Fighting", "Ignoring", "Being mean"],
                                    "hints": ["It shows affection.", "It makes people happy.", "The answer is Hugging and caring."]
                                },
                                {
                                    "question": "What do families do on picnics?",
                                    "correctAnswer": "Eat and play together",
                                    "options": ["Eat and play together", "Work", "Sleep", "Study"],
                                    "hints": ["It's outdoors.", "Everyone brings food.", "The answer is Eat and play together."]
                                },
                                {
                                    "question": "What is important in a family?",
                                    "correctAnswer": "Love and care",
                                    "options": ["Love and care", "Money", "Toys", "Clothes"],
                                    "hints": ["It's a feeling.", "It keeps families together.", "The answer is Love and care."]
                                }
                            ]
                        }
                    ]
                },
                {
                    "level": "PRO",
                    "sets": [
                        {
                            "setNumber": 1,
                            "questions": [
                                {
                                    "question": "What are family values?",
                                    "correctAnswer": "Beliefs and principles a family shares",
                                    "options": ["Beliefs and principles a family shares", "Money in the family", "Family possessions", "Family size"],
                                    "hints": ["They guide how families behave.", "They are passed down.", "The answer is Beliefs and principles a family shares."]
                                },
                                {
                                    "question": "What is family bonding?",
                                    "correctAnswer": "Strengthening relationships through activities",
                                    "options": ["Strengthening relationships through activities", "Spending money", "Buying gifts", "Going to school"],
                                    "hints": ["It brings family closer.", "It happens through time together.", "The answer is Strengthening relationships through activities."]
                                },
                                {
                                    "question": "What is a family tradition?",
                                    "correctAnswer": "Something done repeatedly by a family",
                                    "options": ["Something done repeatedly by a family", "A one-time event", "A holiday", "A celebration"],
                                    "hints": ["It happens regularly.", "It's unique to your family.", "The answer is Something done repeatedly by a family."]
                                },
                                {
                                    "question": "What is family communication?",
                                    "correctAnswer": "Talking and listening to each other",
                                    "options": ["Talking and listening to each other", "Ignoring each other", "Fighting", "Being silent"],
                                    "hints": ["It's important for understanding.", "Everyone participates.", "The answer is Talking and listening to each other."]
                                },
                                {
                                    "question": "What is a family responsibility?",
                                    "correctAnswer": "A duty each member has",
                                    "options": ["A duty each member has", "A game", "A celebration", "A holiday"],
                                    "hints": ["Everyone has one.", "It helps the family.", "The answer is A duty each member has."]
                                },
                                {
                                    "question": "What is family support?",
                                    "correctAnswer": "Helping each other through difficulties",
                                    "options": ["Helping each other through difficulties", "Ignoring problems", "Fighting", "Leaving"],
                                    "hints": ["It's emotional help.", "It's given during hard times.", "The answer is Helping each other through difficulties."]
                                },
                                {
                                    "question": "What is a family role?",
                                    "correctAnswer": "The part each member plays",
                                    "options": ["The part each member plays", "A game", "A job", "A hobby"],
                                    "hints": ["Everyone has one.", "It's their responsibility.", "The answer is The part each member plays."]
                                },
                                {
                                    "question": "What is family respect?",
                                    "correctAnswer": "Valuing and honoring family members",
                                    "options": ["Valuing and honoring family members", "Ignoring them", "Fighting with them", "Being mean"],
                                    "hints": ["It's important for harmony.", "It shows care.", "The answer is Valuing and honoring family members."]
                                },
                                {
                                    "question": "What is a family conflict?",
                                    "correctAnswer": "A disagreement between family members",
                                    "options": ["A disagreement between family members", "A celebration", "A game", "A holiday"],
                                    "hints": ["It happens sometimes.", "It needs to be resolved.", "The answer is A disagreement between family members."]
                                },
                                {
                                    "question": "What helps a family stay strong?",
                                    "correctAnswer": "Love, trust, and communication",
                                    "options": ["Love, trust, and communication", "Money", "Toys", "Clothes"],
                                    "hints": ["It's emotional.", "It's built over time.", "The answer is Love, trust, and communication."]
                                }
                            ]
                        }
                    ]
                }
            ]
        }
    ]
}

# Save to file
with open('app/src/main/assets/json/evs_complete.json', 'w', encoding='utf-8') as f:
    json.dump(chapters_data, f, indent=2, ensure_ascii=False)

print("EVS chapters file created successfully!")
