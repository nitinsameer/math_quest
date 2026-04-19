package com.nishaantech.mathwiz.data

import com.nishaantech.mathwiz.data.model.Chapter
import com.nishaantech.mathwiz.data.model.QuizLevel
import com.nishaantech.mathwiz.data.model.QuizQuestion
import com.nishaantech.mathwiz.data.model.QuizSet

object QuizDataSource {

    private fun qq(q: String, a: String, w1: String, w2: String, w3: String) =
        QuizQuestion(question = q, correctAnswer = a, options = listOf(a, w1, w2, w3))

    fun getAllChapters(): List<Chapter> = listOf(
        chapter01Numbers(),
        chapter02Addition(),
        chapter03Subtraction(),
        chapter04Multiplication(),
        chapter05Division(),
        chapter06Fractions(),
        chapter07Length(),
        chapter08WeightCapacity(),
        chapter09Time(),
        chapter10Money(),
        chapter11Shapes(),
    )

    // ── Chapter 1 · Numbers up to 1000 ──────────────────────────────────────

    private fun chapter01Numbers() = Chapter(
        id = "num", icon = "🔢", name = "Numbers up to 1000",
        subtitle = "Counting, place value, ordering",
        colorHex = 0xFF6C35DEL, backgroundColorHex = 0xFFEDE7FFL,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch01s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch01s2()),
            QuizSet(3, QuizLevel.PRO,      ch01s3()),
            QuizSet(4, QuizLevel.PRO,      ch01s4()),
        ),
    )

    private fun ch01s1() = listOf(
        qq("Which number comes just AFTER 299?", "300", "298", "301", "310"),
        qq("What is the TENS digit in 473?", "7", "4", "3", "0"),
        qq("Which number is 100 MORE than 456?", "556", "356", "446", "466"),
        qq("Write in numerals: Five hundred and twelve", "512", "521", "152", "215"),
        qq("Count by 5s: 35, 40, 45, ___?", "50", "48", "55", "42"),
        qq("How many TENS are in 80?", "8", "80", "18", "6"),
        qq("What is the ONES digit in 638?", "8", "6", "3", "68"),
        qq("Which is GREATER: 409 or 490?", "490", "409", "Equal", "Cannot say"),
        qq("What is 7 hundreds + 0 tens + 5 ones?", "705", "750", "507", "570"),
        qq("Count by 10s: 560, 570, 580, ___?", "590", "585", "600", "595"),
    )

    private fun ch01s2() = listOf(
        qq("Which number is EVEN?", "346", "237", "519", "881"),
        qq("Which number is ODD?", "761", "344", "620", "808"),
        qq("Round 374 to the nearest HUNDRED.", "400", "300", "370", "380"),
        qq("What comes BEFORE 700?", "699", "701", "698", "710"),
        qq("Write in words: 205", "Two hundred and five", "Two hundred and fifty", "Twenty five", "Two hundred fifty one"),
        qq("What is 10 LESS than 530?", "520", "540", "430", "519"),
        qq("Which is SMALLEST? 802, 208, 820, 280", "208", "802", "820", "280"),
        qq("How many HUNDREDS in 900?", "9", "90", "900", "19"),
        qq("What is 400 + 60 + 3?", "463", "436", "643", "346"),
        qq("Count by 2s: 96, 98, 100, ___?", "102", "101", "104", "110"),
    )

    private fun ch01s3() = listOf(
        qq("What is the PLACE VALUE of 6 in 632?", "600", "6", "60", "6000"),
        qq("Which number has 3 in the hundreds place? 318, 381, 831, 183", "318", "381", "831", "183"),
        qq("What is 200 LESS than 875?", "675", "1075", "865", "575"),
        qq("Round 748 to nearest HUNDRED.", "700", "800", "750", "740"),
        qq("Which is LARGEST? 967, 976, 769, 796", "976", "967", "796", "769"),
        qq("What is 50 tens equal to?", "500", "50", "5000", "5"),
        qq("999 is how many more than 900?", "99", "999", "9", "90"),
        qq("Count by 100s: 400, 500, 600, ___?", "700", "650", "800", "750"),
        qq("What is the successor of 699?", "700", "698", "701", "699"),
        qq("Which pair adds to exactly 1000? 450+450 or 600+400 or 350+550?", "600+400", "450+450", "350+550", "All equal"),
    )

    private fun ch01s4() = listOf(
        qq("Arrange ASCENDING: 531, 315, 513, 135", "135,315,513,531", "531,513,315,135", "315,135,531,513", "135,513,315,531"),
        qq("What is the DIFFERENCE between the greatest and smallest 3-digit numbers?", "899", "900", "800", "998"),
        qq("Which number is halfway between 600 and 700?", "650", "640", "660", "625"),
        qq("The digit 9 in 957 has value…?", "900", "9", "90", "9000"),
        qq("Write 4 hundreds, 7 tens, 0 ones as a number.", "470", "407", "740", "704"),
        qq("What is 10 more than 10 less than 500?", "500", "490", "510", "480"),
        qq("Skip count BACKWARDS by 50: 900, 850, 800, ___?", "750", "700", "800", "760"),
        qq("Which three-digit number uses digits 2, 8, 5 and is GREATEST?", "852", "582", "825", "528"),
        qq("How many 2-digit numbers are there altogether?", "90", "89", "91", "99"),
        qq("999 rounds to which hundred?", "1000", "900", "990", "950"),
    )

    // ── Chapter 2 · Addition ─────────────────────────────────────────────────

    private fun chapter02Addition() = Chapter(
        id = "add", icon = "➕", name = "Addition",
        subtitle = "Adding numbers, word problems",
        colorHex = 0xFF22C55EL, backgroundColorHex = 0xFFDCFCE7L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch02s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch02s2()),
            QuizSet(3, QuizLevel.PRO,      ch02s3()),
            QuizSet(4, QuizLevel.PRO,      ch02s4()),
        ),
    )

    // Set 1 — hardcoded from the random generator (rnd 5–35 + rnd 5–35)
    private fun ch02s1() = listOf(
        qq("12 + 23 = ?", "35", "25", "45", "31"),
        qq("18 + 14 = ?", "32", "22", "42", "28"),
        qq("27 + 9 = ?",  "36", "26", "46", "32"),
        qq("16 + 22 = ?", "38", "28", "48", "34"),
        qq("33 + 8 = ?",  "41", "31", "51", "37"),
        qq("7 + 28 = ?",  "35", "30", "40", "25"),
        qq("25 + 13 = ?", "38", "32", "48", "34"),
        qq("30 + 19 = ?", "49", "39", "59", "45"),
        qq("14 + 21 = ?", "35", "29", "45", "31"),
        qq("6 + 34 = ?",  "40", "30", "50", "36"),
    )

    private fun ch02s2() = listOf(
        qq("Aryan has 26 marbles. His sister gives him 17 more. How many now?", "43", "35", "39", "47"),
        qq("48 + 35 = ?", "83", "73", "93", "80"),
        qq("A class has 32 boys and 29 girls. Total students?", "61", "51", "71", "59"),
        qq("57 + 26 = ?", "83", "79", "93", "81"),
        qq("Missing number: 44 + ___ = 70", "26", "16", "36", "24"),
        qq("A bookshelf has 38 red books and 45 blue books. Total?", "83", "73", "93", "85"),
        qq("69 + 14 = ?", "83", "79", "93", "75"),
        qq("Neel scored 47 in round 1 and 36 in round 2. Total score?", "83", "77", "87", "81"),
        qq("Missing number: ___ + 29 = 60", "31", "21", "41", "29"),
        qq("73 + 19 = ?", "92", "82", "102", "90"),
    )

    // Set 3 — hardcoded from the random generator (rnd 100–450 + rnd 100–450)
    private fun ch02s3() = listOf(
        qq("123 + 245 = ?", "368", "328", "408", "258"),
        qq("187 + 214 = ?", "401", "391", "411", "361"),
        qq("267 + 199 = ?", "466", "426", "506", "446"),
        qq("316 + 228 = ?", "544", "504", "584", "524"),
        qq("143 + 389 = ?", "532", "492", "572", "442"),
        qq("275 + 318 = ?", "593", "553", "633", "503"),
        qq("212 + 399 = ?", "611", "571", "651", "521"),
        qq("234 + 357 = ?", "591", "551", "631", "461"),
        qq("418 + 265 = ?", "683", "643", "723", "593"),
        qq("350 + 225 = ?", "575", "535", "615", "475"),
    )

    private fun ch02s4() = listOf(
        qq("247 + 384 = ?", "631", "621", "641", "531"),
        qq("A zoo had 418 animals. 265 new animals arrived. Total?", "683", "673", "693", "583"),
        qq("What must be added to 367 to make 600?", "233", "223", "243", "333"),
        qq("538 + 294 = ?", "832", "822", "842", "932"),
        qq("Three friends earned ₹240, ₹185, and ₹310. Total earnings?", "735", "725", "745", "635"),
        qq("Missing: ___ + 347 = 900", "553", "543", "563", "453"),
        qq("456 + 289 = ?", "745", "735", "755", "645"),
        qq("999 + 1 = ?", "1000", "999", "1001", "1010"),
        qq("175 + 325 + 200 = ?", "700", "690", "710", "600"),
        qq("A factory made 467 toys Monday and 389 Tuesday. Grand total?", "856", "846", "866", "756"),
    )

    // ── Chapter 3 · Subtraction ──────────────────────────────────────────────

    private fun chapter03Subtraction() = Chapter(
        id = "sub", icon = "➖", name = "Subtraction",
        subtitle = "Subtracting, differences",
        colorHex = 0xFF3B82F6L, backgroundColorHex = 0xFFDBEAFEL,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch03s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch03s2()),
            QuizSet(3, QuizLevel.PRO,      ch03s3()),
            QuizSet(4, QuizLevel.PRO,      ch03s4()),
        ),
    )

    // Set 1 — hardcoded from random generator
    private fun ch03s1() = listOf(
        qq("34 - 12 = ?", "22", "12", "32", "18"),
        qq("41 - 17 = ?", "24", "14", "34", "20"),
        qq("38 - 13 = ?", "25", "15", "35", "21"),
        qq("46 - 19 = ?", "27", "17", "37", "23"),
        qq("52 - 24 = ?", "28", "18", "38", "32"),
        qq("29 - 7 = ?",  "22", "15", "30", "18"),
        qq("47 - 22 = ?", "25", "15", "35", "29"),
        qq("33 - 14 = ?", "19", "9",  "29", "23"),
        qq("48 - 25 = ?", "23", "13", "33", "27"),
        qq("37 - 18 = ?", "19", "9",  "29", "25"),
    )

    private fun ch03s2() = listOf(
        qq("Priya had 72 stickers. She gave away 35. How many left?", "37", "27", "47", "32"),
        qq("83 - 48 = ?", "35", "25", "45", "37"),
        qq("A farm had 90 chickens. A fox took 37. How many remain?", "53", "43", "63", "55"),
        qq("76 - 29 = ?", "47", "37", "57", "43"),
        qq("Missing: 80 - ___ = 32", "48", "38", "58", "42"),
        qq("Ravi saved ₹95 and spent ₹58. Savings left?", "37", "27", "47", "33"),
        qq("61 - 27 = ?", "34", "24", "44", "31"),
        qq("A bag had 84 marbles. 47 were lost. Remaining?", "37", "27", "47", "40"),
        qq("Missing: ___ - 28 = 45", "73", "63", "83", "71"),
        qq("95 - 58 = ?", "37", "27", "47", "40"),
    )

    // Set 3 — hardcoded from random generator
    private fun ch03s3() = listOf(
        qq("456 - 123 = ?", "333", "293", "373", "323"),
        qq("587 - 214 = ?", "373", "333", "413", "363"),
        qq("634 - 267 = ?", "367", "327", "407", "357"),
        qq("742 - 318 = ?", "424", "384", "464", "414"),
        qq("523 - 189 = ?", "334", "294", "374", "324"),
        qq("815 - 375 = ?", "440", "400", "480", "430"),
        qq("692 - 298 = ?", "394", "354", "434", "384"),
        qq("534 - 212 = ?", "322", "282", "362", "312"),
        qq("763 - 349 = ?", "414", "374", "454", "404"),
        qq("847 - 415 = ?", "432", "392", "472", "422"),
    )

    private fun ch03s4() = listOf(
        qq("700 - 358 = ?", "342", "332", "352", "442"),
        qq("A reservoir held 925 litres. 467 litres were used. Left?", "458", "448", "468", "558"),
        qq("1000 - 647 = ?", "353", "343", "363", "453"),
        qq("Subtract 279 from 500.", "221", "211", "231", "321"),
        qq("876 - 398 = ?", "478", "468", "488", "578"),
        qq("Missing: 800 - ___ = 263", "537", "527", "547", "437"),
        qq("A school had 742 books. Donated 385. Books remaining?", "357", "347", "367", "457"),
        qq("Difference between 1000 and 486?", "514", "504", "524", "614"),
        qq("963 - 477 = ?", "486", "476", "496", "586"),
        qq("Missing: ___ - 364 = 418", "782", "772", "792", "682"),
    )

    // ── Chapter 4 · Multiplication ───────────────────────────────────────────

    private fun chapter04Multiplication() = Chapter(
        id = "mul", icon = "✖️", name = "Multiplication",
        subtitle = "Times tables, groups of",
        colorHex = 0xFFF97316L, backgroundColorHex = 0xFFFEF3C7L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch04s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch04s2()),
            QuizSet(3, QuizLevel.PRO,      ch04s3()),
            QuizSet(4, QuizLevel.PRO,      ch04s4()),
        ),
    )

    // Set 1 — hardcoded from random generator (tables 2–5)
    private fun ch04s1() = listOf(
        qq("2 × 7 = ?", "14", "12", "16", "18"),
        qq("3 × 6 = ?", "18", "15", "21", "12"),
        qq("4 × 7 = ?", "28", "24", "32", "20"),
        qq("5 × 6 = ?", "30", "25", "35", "20"),
        qq("2 × 9 = ?", "18", "16", "20", "14"),
        qq("3 × 8 = ?", "24", "21", "27", "16"),
        qq("4 × 5 = ?", "20", "16", "24", "15"),
        qq("5 × 9 = ?", "45", "40", "50", "35"),
        qq("2 × 6 = ?", "12", "10", "14", "8"),
        qq("3 × 7 = ?", "21", "18", "24", "14"),
    )

    private fun ch04s2() = listOf(
        qq("4 boxes, 6 crayons in each. Total crayons?", "24", "20", "28", "18"),
        qq("3 × 9 = ?", "27", "24", "30", "21"),
        qq("5 jars, 7 candies each. Total candies?", "35", "30", "40", "25"),
        qq("2 × 11 = ?", "22", "20", "24", "12"),
        qq("A spider has 8 legs. How many legs do 4 spiders have?", "32", "28", "36", "40"),
        qq("4 × 8 = ?", "32", "28", "36", "24"),
        qq("3 trays, 10 eggs each. Total eggs?", "30", "20", "33", "27"),
        qq("5 × 8 = ?", "40", "35", "45", "30"),
        qq("9 flower pots, 2 flowers each. Total flowers?", "18", "12", "24", "16"),
        qq("4 × 5 = ?", "20", "15", "25", "16"),
    )

    // Set 3 — hardcoded from random generator (tables 6–9)
    private fun ch04s3() = listOf(
        qq("6 × 4 = ?", "24", "18", "30", "20"),
        qq("7 × 5 = ?", "35", "28", "42", "30"),
        qq("8 × 6 = ?", "48", "40", "56", "42"),
        qq("9 × 4 = ?", "36", "27", "45", "32"),
        qq("6 × 7 = ?", "42", "36", "48", "35"),
        qq("7 × 8 = ?", "56", "49", "63", "48"),
        qq("8 × 9 = ?", "72", "64", "80", "63"),
        qq("9 × 6 = ?", "54", "45", "63", "48"),
        qq("6 × 9 = ?", "54", "48", "60", "45"),
        qq("7 × 7 = ?", "49", "42", "56", "63"),
    )

    private fun ch04s4() = listOf(
        qq("7 × 8 = ?", "56", "54", "58", "63"),
        qq("A carton holds 12 bottles. 8 cartons = ? bottles", "96", "84", "108", "88"),
        qq("9 × 7 = ?", "63", "54", "72", "56"),
        qq("6 rows of 9 chairs. Total chairs?", "54", "48", "60", "63"),
        qq("8 × 8 = ?", "64", "56", "72", "60"),
        qq("Multiply 11 by 9.", "99", "88", "108", "90"),
        qq("7 × 7 = ?", "49", "42", "56", "48"),
        qq("12 packets, 8 biscuits each. Total biscuits?", "96", "84", "108", "100"),
        qq("6 × 8 = ?", "48", "42", "54", "40"),
        qq("9 × 9 = ?", "81", "72", "90", "80"),
    )

    // ── Chapter 5 · Division ─────────────────────────────────────────────────

    private fun chapter05Division() = Chapter(
        id = "div", icon = "➗", name = "Division",
        subtitle = "Sharing equally, grouping",
        colorHex = 0xFFEC4899L, backgroundColorHex = 0xFFFCE7F3L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch05s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch05s2()),
            QuizSet(3, QuizLevel.PRO,      ch05s3()),
            QuizSet(4, QuizLevel.PRO,      ch05s4()),
        ),
    )

    // Set 1 — hardcoded from random generator (divisors 2–5)
    private fun ch05s1() = listOf(
        qq("8 ÷ 2 = ?",  "4",  "2", "6",  "3"),
        qq("12 ÷ 3 = ?", "4",  "3", "5",  "6"),
        qq("20 ÷ 4 = ?", "5",  "4", "6",  "8"),
        qq("25 ÷ 5 = ?", "5",  "4", "6",  "3"),
        qq("14 ÷ 2 = ?", "7",  "5", "9",  "6"),
        qq("18 ÷ 3 = ?", "6",  "4", "8",  "9"),
        qq("16 ÷ 4 = ?", "4",  "3", "5",  "8"),
        qq("30 ÷ 5 = ?", "6",  "4", "8",  "5"),
        qq("10 ÷ 2 = ?", "5",  "3", "7",  "4"),
        qq("21 ÷ 3 = ?", "7",  "5", "9",  "6"),
    )

    private fun ch05s2() = listOf(
        qq("Share 30 sweets equally among 5 friends. Each gets?", "6", "5", "7", "4"),
        qq("24 ÷ 4 = ?", "6", "4", "8", "5"),
        qq("Arrange 36 chairs into 4 equal rows. Each row has?", "9", "8", "10", "7"),
        qq("18 ÷ 2 = ?", "9", "8", "10", "6"),
        qq("Put 32 apples into bags of 8. How many bags?", "4", "3", "5", "6"),
        qq("35 ÷ 5 = ?", "7", "6", "8", "5"),
        qq("20 students form equal teams of 4. How many teams?", "5", "4", "6", "8"),
        qq("27 ÷ 3 = ?", "9", "8", "10", "6"),
        qq("42 books shared equally on 7 shelves. Each shelf gets?", "6", "5", "7", "4"),
        qq("28 ÷ 4 = ?", "7", "6", "8", "5"),
    )

    // Set 3 — hardcoded from random generator (divisors 6–9)
    private fun ch05s3() = listOf(
        qq("24 ÷ 6 = ?", "4",  "3", "5",  "6"),
        qq("42 ÷ 7 = ?", "6",  "5", "7",  "4"),
        qq("48 ÷ 8 = ?", "6",  "5", "7",  "4"),
        qq("54 ÷ 9 = ?", "6",  "5", "7",  "4"),
        qq("36 ÷ 6 = ?", "6",  "5", "7",  "4"),
        qq("56 ÷ 7 = ?", "8",  "7", "9",  "6"),
        qq("64 ÷ 8 = ?", "8",  "7", "9",  "6"),
        qq("63 ÷ 9 = ?", "7",  "6", "8",  "5"),
        qq("60 ÷ 6 = ?", "10", "8", "12", "9"),
        qq("70 ÷ 7 = ?", "10", "8", "12", "9"),
    )

    private fun ch05s4() = listOf(
        qq("72 ÷ 8 = ?", "9", "8", "10", "6"),
        qq("6 friends share ₹96 equally. Each gets?", "16", "14", "18", "12"),
        qq("63 ÷ 7 = ?", "9", "8", "10", "6"),
        qq("108 eggs in trays of 9. Number of trays?", "12", "10", "14", "11"),
        qq("56 ÷ 7 = ?", "8", "7", "9", "6"),
        qq("Divide 120 by 8.", "15", "12", "18", "10"),
        qq("81 ÷ 9 = ?", "9", "8", "10", "7"),
        qq("A rope 84 cm cut into 7 equal pieces. Each piece (cm)?", "12", "10", "14", "11"),
        qq("48 ÷ 6 = ?", "8", "7", "9", "6"),
        qq("110 ÷ 11 = ?", "10", "9", "11", "12"),
    )

    // ── Chapter 6 · Fractions ────────────────────────────────────────────────

    private fun chapter06Fractions() = Chapter(
        id = "frac", icon = "🍕", name = "Fractions",
        subtitle = "Halves, thirds, quarters",
        colorHex = 0xFFF59E0BL, backgroundColorHex = 0xFFFEF9C3L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch06s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch06s2()),
            QuizSet(3, QuizLevel.PRO,      ch06s3()),
            QuizSet(4, QuizLevel.PRO,      ch06s4()),
        ),
    )

    private fun ch06s1() = listOf(
        qq("What fraction means 1 out of 2 equal parts?", "1/2", "1/3", "1/4", "2/3"),
        qq("Bottom number of a fraction is called?", "Denominator", "Numerator", "Whole", "Quotient"),
        qq("How many HALVES make 1 whole?", "2", "1", "3", "4"),
        qq("Pizza cut into 4 equal slices. You eat 1. Fraction eaten?", "1/4", "1/2", "2/4", "3/4"),
        qq("Which is BIGGER: 1/2 or 1/3?", "1/2", "1/3", "They are equal", "Cannot say"),
        qq("3 equal parts of a shape. One shaded part = ?", "1/3", "1/2", "2/3", "3/1"),
        qq("Top number of a fraction is called?", "Numerator", "Denominator", "Whole", "Divisor"),
        qq("How many QUARTERS make 1 whole?", "4", "2", "3", "6"),
        qq("1/2 of 8 = ?", "4", "2", "6", "8"),
        qq("A bar is split into 3 equal parts. 2 are shaded. Fraction shaded?", "2/3", "1/3", "3/2", "2/4"),
    )

    private fun ch06s2() = listOf(
        qq("1/2 of 16 = ?", "8", "4", "12", "6"),
        qq("Which fraction EQUALS 1/2?", "2/4", "2/3", "3/4", "1/3"),
        qq("1/4 of 20 = ?", "5", "4", "10", "8"),
        qq("4 children share a cake equally. Each child gets?", "1/4", "1/2", "1/3", "4/1"),
        qq("How many thirds make a whole?", "3", "2", "4", "6"),
        qq("Which is SMALLEST: 1/2, 1/3, or 1/4?", "1/4", "1/2", "1/3", "All equal"),
        qq("Is 2/2 the same as 1 whole?", "Yes", "No", "Sometimes", "Not always"),
        qq("1/2 of 18 = ?", "9", "6", "12", "3"),
        qq("A shape has 5 parts. 2 are shaded. Fraction shaded?", "2/5", "2/3", "3/5", "1/5"),
        qq("1/3 of 15 = ?", "5", "3", "9", "6"),
    )

    private fun ch06s3() = listOf(
        qq("3/4 of 20 = ?", "15", "10", "5", "12"),
        qq("Which is GREATER: 3/5 or 2/3?", "2/3", "3/5", "Equal", "Cannot say"),
        qq("2/3 of 24 = ?", "16", "8", "12", "18"),
        qq("1/4 of 40 = ?", "10", "8", "5", "15"),
        qq("Arrange smallest to largest: 1/4, 1/2, 1/3", "1/4, 1/3, 1/2", "1/2, 1/3, 1/4", "1/3, 1/4, 1/2", "1/4, 1/2, 1/3"),
        qq("A ribbon is 36 cm. 2/3 is used. How much used?", "24 cm", "12 cm", "18 cm", "30 cm"),
        qq("What fraction of 30 is 10?", "1/3", "1/2", "1/5", "1/10"),
        qq("3/4 of 32 = ?", "24", "8", "16", "28"),
        qq("4/5 of 25 = ?", "20", "15", "10", "22"),
        qq("A class of 35: 1/5 are absent. How many absent?", "7", "5", "10", "6"),
    )

    private fun ch06s4() = listOf(
        qq("What fraction of 60 is 15?", "1/4", "1/2", "1/3", "1/6"),
        qq("Simplify 6/9 to lowest form.", "2/3", "3/4", "1/3", "6/9"),
        qq("5/6 of 48 = ?", "40", "30", "35", "45"),
        qq("A class of 40: 3/8 are boys. How many boys?", "15", "10", "20", "12"),
        qq("Which is less than half: 3/8 or 5/8?", "3/8", "5/8", "Both", "Neither"),
        qq("3/4 of 100 = ?", "75", "50", "60", "80"),
        qq("Asha ate 5/12 of a cake. Fraction remaining?", "7/12", "5/12", "6/12", "4/12"),
        qq("How many eighths equal 3/4?", "6", "4", "8", "3"),
        qq("2/5 of 45 = ?", "18", "9", "27", "15"),
        qq("Which fraction is closest to 1 whole: 7/8, 3/4, or 5/6?", "7/8", "3/4", "5/6", "All same"),
    )

    // ── Chapter 7 · Measurement: Length ─────────────────────────────────────

    private fun chapter07Length() = Chapter(
        id = "len", icon = "📏", name = "Measurement: Length",
        subtitle = "Metres, centimetres, perimeter",
        colorHex = 0xFF14B8A6L, backgroundColorHex = 0xFFCCFBF1L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch07s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch07s2()),
            QuizSet(3, QuizLevel.PRO,      ch07s3()),
            QuizSet(4, QuizLevel.PRO,      ch07s4()),
        ),
    )

    private fun ch07s1() = listOf(
        qq("How many centimetres in 1 metre?", "100", "10", "50", "1000"),
        qq("Which is LONGER: 3 m or 250 cm?", "3 m", "250 cm", "They are equal", "Cannot say"),
        qq("Pencil = 12 cm. Pen = 18 cm. Difference?", "6 cm", "4 cm", "8 cm", "3 cm"),
        qq("1 m 35 cm = how many cm?", "135", "13", "103", "1035"),
        qq("How many mm in 1 cm?", "10", "5", "100", "1000"),
        qq("Book is 25 cm long. 4 books end-to-end = ?", "100 cm", "75 cm", "125 cm", "80 cm"),
        qq("Which is SHORTER: 65 cm or 1 m?", "65 cm", "1 m", "Equal", "Neither"),
        qq("Best unit to measure a road?", "km", "mm", "cm", "m"),
        qq("Rope 5 m. Cut off 180 cm. Remaining (cm)?", "320 cm", "380 cm", "280 cm", "500 cm"),
        qq("Half of 1 metre = how many cm?", "50", "25", "100", "75"),
    )

    private fun ch07s2() = listOf(
        qq("Longest: 190 cm, 2 m, or 175 cm?", "2 m", "190 cm", "175 cm", "All same"),
        qq("4 m 20 cm in cm?", "420", "42", "402", "4020"),
        qq("Ribbon A: 85 cm. Ribbon B: 1 m 40 cm. Total (cm)?", "225 cm", "215 cm", "235 cm", "185 cm"),
        qq("1 km = how many metres?", "1000", "100", "500", "10000"),
        qq("Wall 6 m. Painted 3 m 75 cm. Unpainted (cm)?", "225 cm", "175 cm", "325 cm", "250 cm"),
        qq("3 pencils each 15 cm. Total length?", "45 cm", "30 cm", "60 cm", "40 cm"),
        qq("Convert 2.5 m to cm.", "250", "25", "2500", "205"),
        qq("Path is 800 m. Walked 480 m. Remaining (m)?", "320", "480", "280", "400"),
        qq("Desk 110 cm. Chair 60 cm. How much taller is desk (cm)?", "50", "40", "70", "60"),
        qq("Which is greater: 85 mm or 9 cm?", "9 cm", "85 mm", "Equal", "Cannot say"),
    )

    private fun ch07s3() = listOf(
        qq("Perimeter of square garden, side = 22 m?", "88 m", "66 m", "44 m", "110 m"),
        qq("Convert 4 km 300 m to metres.", "4300", "430", "43000", "4030"),
        qq("Pole A: 2 m 60 cm. Pole B: 1 m 85 cm. Together?", "4 m 45 cm", "3 m 45 cm", "4 m 55 cm", "5 m"),
        qq("A field is 240 m long. 3/4 is fenced. Fenced length?", "180 m", "60 m", "120 m", "200 m"),
        qq("5 m 20 cm - 2 m 65 cm = ?", "2 m 55 cm", "3 m 55 cm", "2 m 65 cm", "3 m"),
        qq("Which is 1.75 m in cm?", "175", "17.5", "1750", "105"),
        qq("A bookshelf is 3 m. Each book = 5 cm wide. Max books?", "60", "30", "50", "75"),
        qq("Road A: 4 km 200 m. Road B: 2 km 900 m. Total?", "7 km 100 m", "6 km 100 m", "7 km 200 m", "7 km"),
        qq("Tower is 60 m. 1/4 is painted. Painted height?", "15 m", "12 m", "20 m", "10 m"),
        qq("3 m 90 cm + 2 m 40 cm = ?", "6 m 30 cm", "5 m 30 cm", "6 m 40 cm", "7 m"),
    )

    private fun ch07s4() = listOf(
        qq("Rectangle 35 m × 25 m. Perimeter?", "120 m", "60 m", "875 m", "100 m"),
        qq("Rod 4 m 20 cm. Cut into 6 equal pieces. Each (cm)?", "70", "60", "80", "42"),
        qq("From home to school: 750 m. Daily round trips × 5 school days = ?", "7500 m", "3750 m", "1500 m", "5000 m"),
        qq("Longest: 3.2 km, 3100 m, 3 km 500 m?", "3 km 500 m", "3.2 km", "3100 m", "All equal"),
        qq("Square perimeter = 72 cm. Side = ?", "18 cm", "12 cm", "24 cm", "36 cm"),
        qq("5 km 400 m in metres?", "5400", "540", "54000", "5040"),
        qq("3 m 15 cm - 1 m 60 cm = ?", "1 m 55 cm", "2 m 55 cm", "1 m 45 cm", "2 m"),
        qq("Ribbon 4 m. Used 3/4. Remaining (cm)?", "100", "75", "125", "300"),
        qq("How many 30 cm pieces from a 2 m 10 cm rope?", "7", "6", "8", "5"),
        qq("A race is 1 km. You have run 640 m. Left (m)?", "360", "460", "260", "440"),
    )

    // ── Chapter 8 · Weight & Capacity ───────────────────────────────────────

    private fun chapter08WeightCapacity() = Chapter(
        id = "wt", icon = "⚖️", name = "Weight & Capacity",
        subtitle = "Kg, grams, litres, ml",
        colorHex = 0xFF8B5CF6L, backgroundColorHex = 0xFFEDE7FFL,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch08s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch08s2()),
            QuizSet(3, QuizLevel.PRO,      ch08s3()),
            QuizSet(4, QuizLevel.PRO,      ch08s4()),
        ),
    )

    private fun ch08s1() = listOf(
        qq("Grams in 1 kilogram?", "1000", "100", "500", "10000"),
        qq("Which is HEAVIER: 600 g or 1 kg?", "1 kg", "600 g", "Equal", "Cannot say"),
        qq("Millilitres in 1 litre?", "1000", "100", "500", "10000"),
        qq("Best unit to measure water in a spoon?", "ml", "litre", "kg", "g"),
        qq("Bag weighs 3 kg 200 g. In grams?", "3200", "320", "32000", "3020"),
        qq("Which holds MORE: a bucket or a glass?", "Bucket", "Glass", "Equal", "Cannot say"),
        qq("5 kg sacks of flour. 3 sacks = ?", "15 kg", "8 kg", "10 kg", "20 kg"),
        qq("Bottle: 1 litre 500 ml. Used 600 ml. Left?", "900 ml", "800 ml", "1100 ml", "1000 ml"),
        qq("Which is LIGHTER: 900 g or 1 kg?", "900 g", "1 kg", "Equal", "Cannot say"),
        qq("Pumpkin 2 kg + cabbage 750 g = total weight?", "2 kg 750 g", "2 kg 75 g", "2750 kg", "3 kg"),
    )

    private fun ch08s2() = listOf(
        qq("4 bags of 500 g each. Total?", "2 kg", "1.5 kg", "2.5 kg", "1 kg"),
        qq("Tank: 5 litres. 2 litres 400 ml used. Left?", "2 l 600 ml", "3 l 400 ml", "2 l 400 ml", "3 l"),
        qq("Cat weighs 4 kg 300 g. Dog weighs 9 kg 100 g. Difference?", "4 kg 800 g", "5 kg 200 g", "4 kg 200 g", "5 kg"),
        qq("How many 500 ml cups fill a 2 litre jug?", "4", "2", "3", "8"),
        qq("Rice: started with 8 kg, used 3 kg 500 g. Left?", "4 kg 500 g", "3 kg 500 g", "5 kg", "4 kg"),
        qq("Bucket holds 15 litres. Using 3 litres/day. Days it lasts?", "5", "3", "8", "15"),
        qq("5 tins of 800 g each. Total (kg)?", "4 kg", "4.5 kg", "3.5 kg", "5 kg"),
        qq("Apples 1 kg 400 g + oranges 900 g = total?", "2 kg 300 g", "1 kg 400 g", "2 kg 400 g", "3 kg"),
        qq("Mango juice 2 l 500 ml. Orange juice 1 l 800 ml. Together?", "4 l 300 ml", "3 l 300 ml", "4 l 800 ml", "4 l"),
        qq("Fill 5 bottles of 400 ml from a 3 l container. Left (ml)?", "1000", "800", "2000", "1200"),
    )

    private fun ch08s3() = listOf(
        qq("Convert 4 kg 650 g to grams.", "4650", "465", "46500", "4065"),
        qq("6 l 200 ml - 3 l 700 ml = ?", "2 l 500 ml", "3 l 500 ml", "2 l 700 ml", "3 l"),
        qq("7 parcels of 1 kg 300 g each. Total (kg and g)?", "9 kg 100 g", "8 kg 100 g", "9 kg 300 g", "10 kg"),
        qq("Divide 5 l 400 ml equally into 6 containers. Each (ml)?", "900", "800", "1000", "600"),
        qq("Lightest: 2 kg 5 g, 2050 g, or 2 kg 50 g?", "2 kg 5 g", "2050 g", "2 kg 50 g", "All equal"),
        qq("4 bottles of 1 l 750 ml each. Total (litres)?", "7 l", "6 l 750 ml", "7 l 500 ml", "8 l"),
        qq("12 eggs weigh 720 g total. 1 egg weighs?", "60 g", "72 g", "80 g", "50 g"),
        qq("Heaviest: 3100 g, 3 kg 10 g, or 3 kg 100 g?", "3 kg 100 g", "3100 g", "3 kg 10 g", "All equal"),
        qq("Pool: 40 litres. Filled 3/4. Litres in pool?", "30", "10", "20", "32"),
        qq("Convert 3.8 litres to ml.", "3800", "380", "38000", "3080"),
    )

    private fun ch08s4() = listOf(
        qq("8 apples weigh 1 kg 600 g. Each apple (g)?", "200", "150", "250", "175"),
        qq("4 kg 400 g ÷ 4 = ?", "1 kg 100 g", "1 kg", "900 g", "1 kg 200 g"),
        qq("Lorry: 620 kg + 485 kg + 315 kg. Total (kg)?", "1420", "1320", "1520", "1400"),
        qq("Pot A: 3 kg 100 g. Pot B: 2 kg 600 g. Combined, minus 1 kg?", "4 kg 700 g", "5 kg 700 g", "4 kg 300 g", "3 kg 700 g"),
        qq("Which is 1/5 of 5 kg 500 g?", "1 kg 100 g", "1 kg", "900 g", "1 kg 200 g"),
        qq("Monkey eats 350 g of fruit per day. Fruit for 1 week (g)?", "2450", "2100", "2800", "3500"),
        qq("Convert 4.25 litres to ml.", "4250", "425", "42500", "4025"),
        qq("Goat 22 kg, piglet 8 kg 700 g. Difference?", "13 kg 300 g", "13 kg", "14 kg", "12 kg 300 g"),
        qq("Tank 1200 l. Pump removes 80 l/min. Litres after 5 min?", "800", "600", "1000", "400"),
        qq("6 kg 300 g shared equally by 7 students. Each gets (g)?", "900", "800", "1000", "700"),
    )

    // ── Chapter 9 · Time ─────────────────────────────────────────────────────

    private fun chapter09Time() = Chapter(
        id = "time", icon = "🕐", name = "Time",
        subtitle = "Clocks, calendars, duration",
        colorHex = 0xFFEF4444L, backgroundColorHex = 0xFFFEE2E2L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch09s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch09s2()),
            QuizSet(3, QuizLevel.PRO,      ch09s3()),
            QuizSet(4, QuizLevel.PRO,      ch09s4()),
        ),
    )

    private fun ch09s1() = listOf(
        qq("Minutes in 1 hour?", "60", "30", "45", "90"),
        qq("Hours in 1 day?", "24", "12", "48", "36"),
        qq("Days in 1 week?", "7", "5", "6", "8"),
        qq("Months in 1 year?", "12", "10", "11", "13"),
        qq("30 minutes after 4:00 = ?", "4:30", "4:00", "5:00", "3:30"),
        qq("Seconds in 1 minute?", "60", "30", "100", "50"),
        qq("Day after Wednesday?", "Thursday", "Tuesday", "Friday", "Monday"),
        qq("February has (usually)?", "28 days", "30 days", "29 days", "31 days"),
        qq("Month after October?", "November", "September", "December", "August"),
        qq("Days in 1 non-leap year?", "365", "360", "364", "366"),
    )

    private fun ch09s2() = listOf(
        qq("School: 8:15 AM to 2:45 PM. Duration?", "6 h 30 min", "6 h", "5 h 30 min", "7 h"),
        qq("Sleep at 9:30 PM, wake at 6:30 AM. Hours slept?", "9", "8", "10", "7"),
        qq("Party starts 3:20 PM, lasts 2 h 10 min. Ends at?", "5:30 PM", "5:20 PM", "5:40 PM", "4:30 PM"),
        qq("Minutes in 3 hours?", "180", "120", "150", "240"),
        qq("Which month has 30 days?", "April", "January", "March", "December"),
        qq("Cooking starts 5:10 PM, done in 1 h 25 min. Done at?", "6:35 PM", "6:25 PM", "7:10 PM", "6:00 PM"),
        qq("30 minutes before 2:00 PM = ?", "1:30 PM", "2:30 PM", "1:00 PM", "2:00 PM"),
        qq("Weeks in a year?", "52", "48", "50", "54"),
        qq("Ran 40 min morning + 25 min evening. Total (min)?", "65", "55", "75", "60"),
        qq("1 hour after 11:30 PM = ?", "12:30 AM", "12:30 PM", "11:30 AM", "1:30 AM"),
    )

    private fun ch09s3() = listOf(
        qq("Train departs 8:50 AM, journey = 4 h 20 min. Arrives?", "1:10 PM", "12:10 PM", "1:20 PM", "12:50 PM"),
        qq("Minutes from 9:40 AM to 11:15 AM?", "95", "75", "85", "105"),
        qq("Movie starts 5:05 PM, runs 2 h 45 min. Ends?", "7:50 PM", "7:45 PM", "8:05 PM", "8:50 PM"),
        qq("Hours from Tuesday 10 AM to Thursday 10 AM?", "48", "24", "36", "72"),
        qq("Work 7 h/day, 5 days/week. Total hours in 3 weeks?", "105", "70", "35", "140"),
        qq("Clock shows 5:55. Time 15 min later?", "6:10", "6:00", "6:05", "6:15"),
        qq("Leap year days?", "366", "364", "365", "367"),
        qq("Buses every 15 min from 7:00 AM. When is 4th bus?", "7:45 AM", "7:30 AM", "8:00 AM", "7:15 AM"),
        qq("August 28 + 7 days = ?", "September 4", "August 35", "September 3", "September 7"),
        qq("11:45 PM + 30 min = ?", "12:15 AM", "12:15 PM", "11:75 PM", "12:45 AM"),
    )

    private fun ch09s4() = listOf(
        qq("Flight: 16:45. Lands after 6 h 30 min. Landing time?", "23:15", "22:15", "23:45", "22:45"),
        qq("Minutes from 8:25 AM to 11:00 AM?", "155", "145", "165", "135"),
        qq("Born in 2016. Age in 2026?", "10", "8", "9", "12"),
        qq("Candle: 1 cm every 40 min. 10 cm candle lasts?", "400 min", "40 min", "100 min", "1000 min"),
        qq("2024 was a leap year. Year after next leap year?", "2028", "2025", "2026", "2030"),
        qq("Exam: 9:30-11:30 AM, then 1:00-2:30 PM. Total exam time?", "3 h 30 min", "4 h", "3 h", "4 h 30 min"),
        qq("How many minutes in 2 days?", "2880", "1440", "720", "3600"),
        qq("Project: 2 weeks 5 days. Started Monday. Ends on?", "Friday", "Wednesday", "Thursday", "Saturday"),
        qq("Minutes between 3:40 PM and 5:05 PM?", "85", "75", "95", "65"),
        qq("Days from March 20 to April 20?", "31", "28", "30", "32"),
    )

    // ── Chapter 10 · Money ───────────────────────────────────────────────────

    private fun chapter10Money() = Chapter(
        id = "mon", icon = "💰", name = "Money",
        subtitle = "Rupees, paise, change",
        colorHex = 0xFFF59E0BL, backgroundColorHex = 0xFFFEF3C7L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch10s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch10s2()),
            QuizSet(3, QuizLevel.PRO,      ch10s3()),
            QuizSet(4, QuizLevel.PRO,      ch10s4()),
        ),
    )

    private fun ch10s1() = listOf(
        qq("Paise in 1 rupee?", "100", "10", "50", "1000"),
        qq("Pen costs ₹8. Buy 4. Total?", "₹32", "₹24", "₹40", "₹28"),
        qq("Have ₹50. Buy item for ₹33. Change?", "₹17", "₹13", "₹23", "₹15"),
        qq("3 notebooks at ₹15 each. Total?", "₹45", "₹30", "₹60", "₹40"),
        qq("Lollipop ₹4. How many with ₹20?", "5", "4", "6", "8"),
        qq("₹34 + ₹28 = ?", "₹62", "₹52", "₹72", "₹58"),
        qq("Eraser ₹6, pencil ₹9. Together?", "₹15", "₹12", "₹18", "₹14"),
        qq("₹100 note. Spend ₹67. Change?", "₹33", "₹43", "₹23", "₹37"),
        qq("How many 50 paise coins = ₹3?", "6", "3", "10", "4"),
        qq("Which coin has greater value: ₹5 or 50 paise?", "₹5", "50 paise", "Equal", "Cannot say"),
    )

    private fun ch10s2() = listOf(
        qq("Book ₹45 + ruler ₹12 + pen ₹18. Total?", "₹75", "₹65", "₹85", "₹70"),
        qq("Save ₹15 each day. Save in 10 days?", "₹150", "₹100", "₹130", "₹200"),
        qq("Ball costs ₹95. Saved ₹70. More needed?", "₹25", "₹15", "₹35", "₹20"),
        qq("6 muffins at ₹12 each. Total?", "₹72", "₹60", "₹84", "₹68"),
        qq("₹250 - ₹85 food - ₹60 transport. Left?", "₹105", "₹95", "₹115", "₹100"),
        qq("4 friends share ₹180 equally. Each gets?", "₹45", "₹35", "₹55", "₹40"),
        qq("3 apples ₹7 each + 2 bananas ₹5 each. Total?", "₹31", "₹27", "₹35", "₹29"),
        qq("Pocket money ₹60/week. 5 weeks total?", "₹300", "₹250", "₹350", "₹280"),
        qq("Auto fare ₹12 each way. 4 days. Total fare?", "₹96", "₹48", "₹84", "₹100"),
        qq("Dozen eggs ₹60. Cost of 1 egg?", "₹5", "₹4", "₹6", "₹10"),
    )

    private fun ch10s3() = listOf(
        qq("Bat ₹380 + ball ₹95 + kit bag ₹225. Total?", "₹700", "₹650", "₹750", "₹680"),
        qq("Paid ₹1000 for goods costing ₹734. Change?", "₹266", "₹256", "₹276", "₹366"),
        qq("18 pens cost ₹126. Cost of 1 pen?", "₹7", "₹6", "₹8", "₹9"),
        qq("₹1200 shared among 6 people. Each gets?", "₹200", "₹150", "₹250", "₹180"),
        qq("Train ₹25 + metro ₹40 + bus ₹15. Total fare?", "₹80", "₹70", "₹90", "₹75"),
        qq("Rice ₹50/kg. Buy 3.5 kg. Cost?", "₹175", "₹150", "₹200", "₹165"),
        qq("Save ₹300/month for 8 months. Total?", "₹2400", "₹2000", "₹2800", "₹2100"),
        qq("Bought pen ₹55, sold for ₹75. Profit?", "₹20", "₹15", "₹25", "₹30"),
        qq("Price ₹600 after 20% discount. Original price?", "₹750", "₹700", "₹800", "₹650"),
        qq("4 toffees cost ₹6. Cost of 12 toffees?", "₹18", "₹12", "₹24", "₹16"),
    )

    private fun ch10s4() = listOf(
        qq("Water bill ₹280/month. Annual total?", "₹3360", "₹2800", "₹4000", "₹3080"),
        qq("Sell 50 items at ₹35 each. Total sales?", "₹1750", "₹1500", "₹2000", "₹1650"),
        qq("8 pens ₹9 each + 5 notebooks ₹18 each. Total?", "₹162", "₹142", "₹182", "₹152"),
        qq("Buy 12 at ₹15 each + 8 at ₹22 each. Total?", "₹356", "₹316", "₹396", "₹336"),
        qq("₹600. Spend ₹240. Give 1/3 of rest to brother. Brother gets?", "₹120", "₹80", "₹160", "₹100"),
        qq("₹12/day for 25 days + ₹18/day for 15 days. Total?", "₹570", "₹530", "₹610", "₹550"),
        qq("Invested ₹8000. Got back ₹9500. Profit?", "₹1500", "₹500", "₹2500", "₹1000"),
        qq("Salary ₹12000. Spend ₹7800. Monthly savings?", "₹4200", "₹3800", "₹4500", "₹4000"),
        qq("5 friends share cost of ₹875 equally. Each pays?", "₹175", "₹150", "₹200", "₹180"),
        qq("Veg cost ₹58 + ₹37 + ₹45. Change from ₹200?", "₹60", "₹50", "₹70", "₹80"),
    )

    // ── Chapter 11 · Shapes & Geometry ──────────────────────────────────────

    private fun chapter11Shapes() = Chapter(
        id = "shp", icon = "🔷", name = "Shapes & Geometry",
        subtitle = "2D, 3D, area, perimeter",
        colorHex = 0xFFEC4899L, backgroundColorHex = 0xFFFCE7F3L,
        sets = listOf(
            QuizSet(1, QuizLevel.BEGINNER, ch11s1()),
            QuizSet(2, QuizLevel.BEGINNER, ch11s2()),
            QuizSet(3, QuizLevel.PRO,      ch11s3()),
            QuizSet(4, QuizLevel.PRO,      ch11s4()),
        ),
    )

    private fun ch11s1() = listOf(
        qq("How many sides does a triangle have?", "3", "2", "4", "5"),
        qq("How many corners does a square have?", "4", "2", "3", "6"),
        qq("Which shape has NO corners?", "Circle", "Square", "Triangle", "Rectangle"),
        qq("How many sides does a hexagon have?", "6", "5", "7", "8"),
        qq("Shape of a dice?", "Cube", "Sphere", "Cylinder", "Cone"),
        qq("What is a ball shape called in 3D?", "Sphere", "Cube", "Cylinder", "Cone"),
        qq("How many faces does a cube have?", "6", "4", "8", "12"),
        qq("Shape of a soup can?", "Cylinder", "Cube", "Cone", "Sphere"),
        qq("How many sides does a pentagon have?", "5", "4", "6", "8"),
        qq("Which shape has 4 equal sides?", "Square", "Rectangle", "Triangle", "Circle"),
    )

    private fun ch11s2() = listOf(
        qq("Edges of a cube?", "12", "6", "8", "10"),
        qq("Vertices of a cube?", "8", "4", "6", "12"),
        qq("Shape of a birthday hat?", "Cone", "Cylinder", "Pyramid", "Cube"),
        qq("Rectangle has how many pairs of equal sides?", "2", "1", "3", "4"),
        qq("Which 3D shape has a circular base and a point?", "Cone", "Cylinder", "Pyramid", "Sphere"),
        qq("How many flat faces does a cylinder have?", "2", "1", "3", "0"),
        qq("How many sides does an octagon have?", "8", "6", "7", "9"),
        qq("Faces of a triangular prism?", "5", "3", "4", "6"),
        qq("Lines of symmetry in a square?", "4", "1", "2", "8"),
        qq("Which 3D shape has NO flat faces?", "Sphere", "Cube", "Cone", "Cylinder"),
    )

    private fun ch11s3() = listOf(
        qq("Perimeter of square, side = 9 cm?", "36 cm", "27 cm", "18 cm", "45 cm"),
        qq("Perimeter of rectangle 10 cm × 6 cm?", "32 cm", "30 cm", "16 cm", "28 cm"),
        qq("Area of rectangle 7 cm × 5 cm?", "35 sq cm", "30 sq cm", "12 sq cm", "24 sq cm"),
        qq("Area of square, side = 8 cm?", "64 sq cm", "32 sq cm", "16 sq cm", "48 sq cm"),
        qq("Vertices of a triangular prism?", "6", "3", "5", "9"),
        qq("Edges of a triangular prism?", "9", "6", "12", "8"),
        qq("Lines of symmetry in a circle?", "Infinite", "1", "4", "0"),
        qq("A shape with 6 faces all rectangles?", "Cuboid", "Cube", "Prism", "Cylinder"),
        qq("How many right angles in a rectangle?", "4", "2", "3", "1"),
        qq("Perimeter of equilateral triangle, side = 11 cm?", "33 cm", "22 cm", "44 cm", "11 cm"),
    )

    private fun ch11s4() = listOf(
        qq("Rectangle: perimeter = 40 cm, length = 12 cm. Width?", "8 cm", "6 cm", "10 cm", "14 cm"),
        qq("Floor 8 cm × 9 cm. 1×1 cm tiles needed?", "72", "56", "80", "64"),
        qq("Regular hexagon side = 8 cm. Perimeter?", "48 cm", "40 cm", "56 cm", "32 cm"),
        qq("Square area = 81 sq cm. Side length?", "9 cm", "8 cm", "7 cm", "6 cm"),
        qq("Total edges: cube + triangular prism?", "21", "18", "24", "15"),
        qq("Rectangle 14 cm × 8 cm. Double length only. New perimeter?", "60 cm", "80 cm", "44 cm", "48 cm"),
        qq("Bigger area: 9×7 or 8×8?", "8×8", "9×7", "Equal", "Cannot say"),
        qq("Square garden perimeter = 80 m. Area?", "400 sq m", "800 sq m", "1600 sq m", "200 sq m"),
        qq("Triangles formed inside a hexagon from centre?", "6", "3", "4", "8"),
        qq("Shape: 4 sides, opposite sides equal & parallel, no right angles?", "Parallelogram", "Rectangle", "Square", "Rhombus"),
    )
}
