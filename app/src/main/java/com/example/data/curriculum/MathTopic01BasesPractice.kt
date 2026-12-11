package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Mathematics Topic 01 (Number Bases & Modular Arithmetic).
 */
internal object MathTopic01BasesPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Mixed Bicimal Binary Conversion (Whole + Fractional Parts)",
        examSource = "JAMB UTME-Style Worked Problem (Foundation)",
        problemStatement =
          "(a) Convert 45.625₁₀ completely to Binary (Base 2). (b) Convert binary 1011.101₂ back to Base 10 and Octal (Base 8).",
        steps =
          listOf(
            "Step 1 — (a) Convert integer 45₁₀ by repeated division by 2 (read remainders bottom-up): 45÷2=22 r1, 22÷2=11 r0, 11÷2=5 r1, 5÷2=2 r1, 2÷2=1 r0, 1÷2=0 r1 ⇒ 101101₂.",
            "Step 2 — Convert fraction 0.625₁₀ by repeated multiplication by 2 (read peeled integers top-down): 0.625×2 = 1.25 (1), 0.25×2 = 0.50 (0), 0.50×2 = 1.00 (1) ⇒ .101₂. Combined: 101101.101₂.",
            "Step 3 — (b) Expand 1011.101₂ in Base 10: 1(8)+0(4)+1(2)+1(1) + 1(1/2)+0(1/4)+1(1/8) = 11 + 0.625 = 11.625₁₀.",
            "Step 4 — Group outward in 3s from the dot for Octal: 001 | 011 . 101 ⇒ 13.5₈.",
          ),
        finalAnswer = "(a) 101101.101₂   |   (b) 11.625₁₀ and 13.5₈",
        examinerTrap =
          "Reading whole remainders top-down or fractional integer digits bottom-up reverses bits and corrupts both ends!",
      ),
      WorkedExample(
        title = "Direct Non-Decimal Subtraction & Multiplication (Base 5 & Base 2)",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core)",
        problemStatement =
          "(a) Evaluate 412₅ − 143₅ directly in Base 5 without converting the whole problem first. (b) Compute 1101₂ × 101₂ directly in Base 2.",
        steps =
          listOf(
            "Step 1 — (a) Align columns in Base 5 (412₅ − 143₅): Units 2 < 3 → borrow 1 from 5s column (leaves 0), adding +5 to units: (5 + 2) − 3 = 4.",
            "Step 2 — Fives column: 0 < 4 → borrow 1 from 25s column (leaves 3), adding +5 to 5s: (5 + 0) − 4 = 1.",
            "Step 3 — 25s column: 3 − 1 = 2 ⇒ 214₅. (Verify in Base 10: 107 − 48 = 59 = 2(25)+1(5)+4).",
            "Step 4 — (b) Binary multiply 1101₂ × 101₂: Row 1 (1 × 1101₂) = 1101₂; Row 2 (100₂ × 1101₂) = 110100₂; Sum = 110100₂ + 1101₂ = 1000001₂ (= 13 × 5 = 65₁₀).",
          ),
        finalAnswer = "(a) 214₅   |   (b) 1000001₂",
        examinerTrap =
          "Borrowing +10 instead of +5 inside Base 5, or failing to shift partial multiplication rows cleanly left by 2 columns for the '100₂' bit!",
      ),
      WorkedExample(
        title = "Unknown-Base Quadratic Equations & Root Screening",
        examSource = "JAMB / WAEC Core Synthesis Problem",
        problemStatement =
          "Solve for the valid integer base b given 123_b + 13_b = 76₁₀, and separately find base n such that 11_n × 14_n = 70₁₀.",
        steps =
          listOf(
            "Step 1 — Expand 123_b + 13_b: (b² + 2b + 3) + (b + 3) = 76 ⇒ b² + 3b + 6 = 76 ⇒ b² + 3b − 70 = 0.",
            "Step 2 — Factor cleanly: (b − 7)(b + 10) = 0 ⇒ b = 7 (discard negative root b = −10; verify 7 > max digit 3).",
            "Step 3 — Expand 11_n × 14_n: (n + 1)(n + 4) = 70 ⇒ n² + 5n + 4 = 70 ⇒ n² + 5n − 66 = 0.",
            "Step 4 — Factor: (n − 6)(n + 11) = 0 ⇒ n = 6 (discard −11; verify 6 > max digit 4).",
          ),
        finalAnswer = "b = 7   |   n = 6",
        examinerTrap =
          "Always verify that your chosen positive root exceeds EVERY digit printed in the original numeral!",
      ),
      WorkedExample(
        title = "Compound Modular Arithmetic, Negative Modulos & Large Power Cycles",
        examSource = "WAEC WASSCE-Style Worked Problem (Application)",
        problemStatement =
          "Evaluate each to its least non-negative residue: (a) (37 − 85) (mod 9), (b) 19 × 25 × 14 (mod 6), and (c) 5³⁴ (mod 7).",
        steps =
          listOf(
            "Step 1 — (a) Compute 37 − 85 = −48. Add multiples of 9: −48 + 6(9) = −48 + 54 = 6 (mod 9). (Or reduce first: 37 ≡ 1, 85 ≡ 4 ⇒ 1 − 4 = −3 ≡ 6 mod 9!).",
            "Step 2 — (b) Reduce EVERY factor mod 6 first: 19 ≡ 1, 25 ≡ 1, 14 ≡ 2. Product = 1 × 1 × 2 = 2 (mod 6).",
            "Step 3 — (c) Test small powers of 5 mod 7: 5¹ ≡ 5; 5² = 25 ≡ 4; 5³ = 5×4 = 20 ≡ 6 ≡ −1 (mod 7) ⇒ 5⁶ = (5³)² ≡ (−1)² = 1 (mod 7)!",
            "Step 4 — Split exponent 34 by 6: 34 = 6(5) + 4, so 5³⁴ = (5⁶)⁵ × 5⁴ ≡ 1⁵ × (5² × 5²) ≡ 4 × 4 = 16 ≡ 2 (mod 7).",
          ),
        finalAnswer = "(a) 6 (mod 9)   |   (b) 2 (mod 6)   |   (c) 2 (mod 7)",
        examinerTrap =
          "Reporting −3 as a final mod-9 answer instead of shifting by +9 to +6!",
      ),
      WorkedExample(
        title = "Solving Linear Congruences & Composite-Modulus Multiple Roots",
        examSource = "Higher-Order Synthesis Worked Problem",
        problemStatement =
          "(a) Solve 5x + 3 ≡ 2 (mod 7) for least positive x. (b) Find ALL solutions in the set {0, 1, 2, 3, 4, 5} satisfying 4x ≡ 2 (mod 6).",
        steps =
          listOf(
            "Step 1 — (a) Subtract 3 from both sides: 5x ≡ −1 ≡ 6 (mod 7).",
            "Step 2 — Add multiples of 7 to 6 until divisible by 5 (6 + 14 = 20): 5x ≡ 20 (mod 7) ⇒ x ≡ 4 (mod 7). Check: 5(4)+3 = 23 = 3(7)+2.",
            "Step 3 — (b) Notice gcd(4, 6) = 2 > 1, so divide coefficient, RHS, AND modulus by 2: 2x ≡ 1 (mod 3) ⇒ 2x ≡ 4 ⇒ x ≡ 2 (mod 3).",
            "Step 4 — Lift solutions from mod 3 back into mod 6 ({0..5}): x = 2 and x = 2 + 3 = 5! Check both: 4(2)=8 ≡ 2 (mod 6) and 4(5)=20 ≡ 2 (mod 6).",
          ),
        finalAnswer = "(a) x = 4   |   (b) x = 2 or x = 5 (two roots in mod 6)",
        examinerTrap =
          "Missing the second solution x = 5 in composite mod 6 when gcd(coefficient, modulus) = 2!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Convert 234₅ into Base 2 (Binary) via Base 10, find the valid integer base x such that 23_x + 14_x = 40₁₀, and solve the congruence 4x ≡ 5 (mod 7) for least positive x.",
      difficulty = "JAMB / WAEC Core Standard",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1: Expand 234₅ = 2(25) + 3(5) + 4(1) into Base 10, then divide repeatedly by 2 reading remainders bottom-up.",
          "Hint 2: Expand (2x + 3) + (x + 4) = 40 and confirm x exceeds largest digit 4.",
          "Hint 3: For 4x ≡ 5 (mod 7), step 5 upward by multiples of 7 (5, 12, 19, 26...) until 4 divides evenly!",
        ),
      expectedApproach =
        "Expand Base 5 → Base 10 → Binary bottom-up; solve linear polynomial for base x; add modulus multiples for linear congruence.",
      completeSolution =
        "1. 234₅ = 50 + 15 + 4 = 69₁₀. Dividing 69 by 2 repeatedly: 64 + 4 + 1 = 1000101₂.\n" +
          "2. (2x + 3) + (x + 4) = 40 ⇒ 3x + 7 = 40 ⇒ 3x = 33 ⇒ x = 11 (valid since 11 > 4).\n" +
          "3. 5 + 7 = 12 (divisible by 4!) ⇒ 4x ≡ 12 (mod 7) ⇒ x = 3 (Check: 4×3 = 12 = 7 + 5).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Traditional 4-Day Market Cycles (Eke–Orie–Afọ–Nkwo) in Nigeria",
        industryDomain = "Cultural Calendar & Logistics",
        narrative =
          "Across southeastern and central Nigerian communities, traditional four-day market weeks cycle endlessly Modulo 4. Transport unions and agro-traders calculate future market openings exactly by reducing elapsed days modulo 4.",
        examConnection = "Direct model for JAMB/WAEC modular rotation and weekday word problems.",
      ),
      RealLifeScenario(
        title = "Fintech Banking, BVN Check Digits & Mobile RSA Encryption",
        industryDomain = "Nigerian FinTech & Cybersecurity",
        narrative =
          "Every POS transaction and mobile banking app in Lagos relies on modular arithmetic mod prime numbers (a^e mod p) and binary/hexadecimal UTF-8 registers so attackers cannot reverse encrypted PINs.",
        examConnection = "Motivates power-cycling remainders (a^k mod n) and fast 4-bit Hex groupings.",
      ),
      RealLifeScenario(
        title = "Network Subnetting, IPv4 Octets & MAC Hex Addresses",
        industryDomain = "Telecommunications & IT Infrastructure",
        narrative =
          "Telecom network engineers group 32-bit binary IP addresses into four 8-bit octets and represent hardware MAC addresses in concise pairs of Hexadecimal digits (0–9, A–F) using direct 4-bit mapping.",
        examConnection = "Direct application of Base 2 ↔ Base 8 ↔ Base 16 conversions without Base 10.",
      ),
      RealLifeScenario(
        title = "Hospital Nurse Shift Rosters & Transformer Maintenance Clocks",
        industryDomain = "Operations & Shift Scheduling",
        narrative =
          "Ward duty boards and substation oil-check cycles operate on repeating 7-day or 12-hour modular clocks, ensuring shifts wrap seamlessly across months using (Start + Days) mod cycle length.",
        examConnection = "WAEC Paper 2 structured word problems applying modular addition and inverses.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Base-5 numbers can include the digit '5', such as 153₅ or 25₅.",
        whyStudentsBelieveIt = "Students confuse base value 5 with maximum allowable single digit, forgetting that Base 10 stops at 9.",
        correctUnderstanding = "Every base b permits ONLY digits 0 through (b − 1). Base 5 uses {0, 1, 2, 3, 4} exclusively; five bundles immediately become 10₅.",
        avoidanceRule = "Always check that base x > max(digit) before solving or accepting any root!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When borrowing from the next column during Base-5 subtraction (41₅ − 23₅), you add 10 to the right column.",
        whyStudentsBelieveIt = "Habit from decimal primary-school subtraction makes students add 10 mechanically.",
        correctUnderstanding = "Borrowing 1 unit from the b-column adds exactly b (so +5 in Base 5, +2 in Binary, +8 in Octal) to the column on its right.",
        avoidanceRule = "Say 'Borrow +b!' aloud—e.g. (5 + 1) − 3 = 3 in Base 5!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The modulo value of −17 (mod 5) is −2.",
        whyStudentsBelieveIt = "Dividing 17 by 5 leaves remainder 2, so students simply stick a minus sign in front.",
        correctUnderstanding = "Standard least non-negative residues MUST belong to {0, 1, ..., n − 1}. Add multiples of 5 upward: −17 + 4(5) = +3 (mod 5).",
        avoidanceRule = "Never finish a mod problem with a negative remainder — keep adding +n until 0 ≤ r < n!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Both integer and fractional parts read remainders bottom-up during Base-10 conversion.",
        whyStudentsBelieveIt = "Students learn 'bottom-up' for integers and blindly reuse the arrow on decimals after the point.",
        correctUnderstanding = "Integer division reads remainders BOTTOM-UP (↑), whereas fractional multiplication peels whole digits TOP-DOWN (↓).",
        avoidanceRule = "Whole ÷ b → ↑ Bottom-Up; Fraction × b → ↓ Top-Down!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Digital Transit Display & 4-Day Clinic Shift Modulo Scheduler",
      format = "Applied Number Systems & Scheduling Audit",
      nigerianScenario =
        "You are calibrating a digital BRT passenger counter in Lagos (converting decimal passenger tallies into Binary and Hexadecimal registers) and building a 7-day hospital duty & 4-day market shuttle schedule modulo 4 and modulo 7.",
      stages =
        listOf(
          "Convert Base-10 tallies and bicimal fractions accurately into Binary and Hexadecimal registers.",
          "Audit unknown-base sensor codes using polynomial expansion and strict max-digit screening.",
          "Compute multi-week clinic shift rotations and linear schedules using modular arithmetic.",
        ),
      rubricCriteria =
        listOf(
          "Converts whole and fractional numbers without reversing remainder arrows.",
          "Verifies digit bounds 0 ≤ d < b cleanly before accepting base roots.",
          "Reports all modular residues strictly inside {0, 1, ..., n − 1}.",
        ),
      modelResponse =
        "Converting 45₁₀ gives 101101₂ (2D₁₆). Duty Day 52 after Tuesday (Day 0) gives 52 ≡ 3 (mod 7) → Friday. Any valid base b for 23_b = 19₁₀ must exceed max digit 3, solving cleanly to b = 8.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_01_1",
            criterionTitle = "Binary Register & Hex Verification",
            prompt = "A Lagos BRT passenger counter displays 45 passengers in Base 10. Express 45₁₀ cleanly in Binary (Base 2) and Hexadecimal (Base 16).",
            options = listOf(
              "101100₂ and 2C₁₆",
              "101101₂ and 2D₁₆",
              "110101₂ and 35₁₆",
              "100111₂ and 27₁₆",
            ),
            correctIndex = 1,
            feedback = "45 = 32 + 8 + 4 + 1 = 101101₂; grouping into 4 bits 0010 | 1101 yields 2D₁₆.",
          ),
          ProjectVerificationTask(
            id = "vp_math_01_2",
            criterionTitle = "Seven-Day Modular Shift Schedule",
            prompt = "A ward roster rotates every 7 days (mod 7). If Duty Day 0 falls on Tuesday, which weekday corresponds to Duty Day 52?",
            options = listOf(
              "Tuesday",
              "Wednesday",
              "Friday",
              "Saturday",
            ),
            correctIndex = 2,
            feedback = "52 = 7 × 7 + 3 ≡ 3 (mod 7); advancing 3 weekdays past Tuesday (Wed, Thu, Fri) lands on Friday.",
          ),
          ProjectVerificationTask(
            id = "vp_math_01_3",
            criterionTitle = "Unknown Base Digit-Bound Check",
            prompt = "While solving 23_b = 19₁₀ for a sensor calibration register, why are b = 2 and b = 3 impossible regardless of algebra, and what is the true base b?",
            options = listOf(
              "Bases under 4 are disallowed in JAMB questions; true b = 6",
              "In base b every digit must be strictly less than b (digit '3' requires b ≥ 4); solving 2b + 3 = 19 yields b = 8",
              "Odd decimal totals never convert to bases below 5; true b = 9",
              "Base 2 is reserved strictly for fractional numbers; true b = 7",
            ),
            correctIndex = 1,
            feedback = "Base-b place notation permits digits 0 through (b − 1) only; expanding 2b + 3 = 19 solves cleanly to b = 8.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Expand ∑ d_i b^i (dot left: b⁰,b¹,b²; right: b⁻¹,b⁻²); Whole ÷ b (↑) vs Fraction × b (↓); a ≡ r (mod n) with 0 ≤ r < n.",
      symbolLegend =
        listOf(
          "Valid digits: 0 ≤ digit < b",
          "Hex: A=10, B=11, C=12, D=13, E=14, F=15",
          "3 binary bits ↔ 1 Octal (2³)",
          "4 binary bits ↔ 1 Hex (2⁴)",
          "Borrow 1 column left = +b",
          "Reduce mod n BEFORE × or +",
          "Negative mod: add +kn until ≥ 0",
          "ax ≡ b (mod n): add +kn to b til a|b",
        ),
      commonTraps =
        listOf(
          "Reading whole-number division remainders top-down instead of bottom-up.",
          "Borrowing +10 instead of +b during non-decimal column subtraction.",
          "Reporting negative modular remainders like −3 instead of shifting by +n.",
          "Accepting base root x ≤ largest printed digit (or keeping negative root).",
        ),
      memoryAid = "Whole ÷ Base = Bottom-Up ↑; Fraction × Base = Top-Down ↓; Borrow adds Base b; Negative Mod adds Modulus n!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_01_1",
        topic = "Decimal ↔ Binary Fractions",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Number Bases",
        question = "Convert the mixed decimal number 21.625₁₀ completely into Binary (Base 2).",
        options = listOf(
          "10101.101₂",
          "10101.011₂",
          "11001.101₂",
          "10110.101₂",
        ),
        correctIndex = 0,
        hint = "Whole: 21 = 16 + 4 + 1; Fraction: 0.625 = 1/2 + 1/8 = 0.50 + 0.125!",
        stepByStepSolution =
          "Integer: 21 = 16 + 4 + 1 = 10101₂.\n" +
            "Fraction: 0.625×2 = 1.25 (1); 0.25×2 = 0.50 (0); 0.50×2 = 1.00 (1) ⇒ .101₂.\n" +
            "Result: 10101.101₂.",
        optionExplanations =
          listOf(
            "Correct — 10101₂ = 21 and .101₂ = 0.5 + 0.125 = 0.625.",
            "Incorrect — .011₂ evaluates to 0.375 instead of 0.625 (reads fractional bits backwards).",
            "Incorrect — 11001₂ evaluates to 16 + 8 + 1 = 25 rather than 21.",
            "Incorrect — 10110₂ evaluates to 22 (even), whereas 21 is odd (must end in 1).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_2",
        topic = "Unknown Base Equation",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. A Number Bases",
        question = "Find the positive integer base y such that 121_y = 64₁₀.",
        options = listOf(
          "6",
          "7",
          "8",
          "9",
        ),
        correctIndex = 1,
        hint = "Expand y² + 2y + 1 = 64 and notice LHS equals (y + 1)²!",
        stepByStepSolution =
          "1(y²) + 2(y) + 1 = 64 ⇒ (y + 1)² = 64 ⇒ y + 1 = 8 (positive base) ⇒ y = 7.",
        waecMarkingScheme = "M1: y² + 2y + 1 = 64 ⇒ (y + 1)² = 64; A1: y = 7.",
        optionExplanations =
          listOf(
            "Incorrect — 121₆ = 36 + 12 + 1 = 49 ≠ 64.",
            "Correct — (7 + 1)² = 8² = 64, and max digit 2 < 7 cleanly.",
            "Incorrect — forgets the +1 when taking √64 = 8 (y + 1 = 8, not y = 8).",
            "Incorrect — 121₉ = 81 + 18 + 1 = 100 ≠ 64.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_3",
        topic = "Base-5 Multiplication",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. A Operations in Bases",
        question = "Evaluate 32₅ × 24₅ directly in Base 5.",
        options = listOf(
          "1343₅",
          "1403₅",
          "1423₅",
          "1243₅",
        ),
        correctIndex = 2,
        hint = "Partial products: 4 × 32₅ = 233₅ and 20₅ × 32₅ = 1140₅; verify via 17₁₀ × 14₁₀ = 238₁₀!",
        stepByStepSolution =
          "Row 1 (4 × 32₅): 4×2=8 = 1(5)+3; 4×3+1=13 = 2(5)+3 ⇒ 233₅.\n" +
            "Row 2 (20₅ × 32₅): 2×2=4; 2×3=6 = 1(5)+1 ⇒ 1140₅.\n" +
            "Sum 1140₅ + 233₅: units 3, fives 4+3=7=1(5)+2, 25s 1+2+1=4, 125s 1 ⇒ 1423₅ (= 238₁₀).",
        waecMarkingScheme = "M1: Partial products 233₅ and 1140₅; A1: 1423₅.",
        optionExplanations =
          listOf(
            "Incorrect — omits carry from the fives column.",
            "Incorrect — writes 0 instead of remainder 2 from 7 = 1(5) + 2.",
            "Correct — 1140₅ + 233₅ sums cleanly to 1423₅ (= 17 × 14 = 238₁₀).",
            "Incorrect — miscalculates higher-place carry addition.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_4",
        topic = "Binary Long Division",
        examType = "JAMB",
        year = 2019,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Binary Division",
        question = "Divide 110110₂ by 110₂ and express the quotient in Base 2.",
        options = listOf(
          "1000₂",
          "1001₂",
          "1010₂",
          "1100₂",
        ),
        correctIndex = 1,
        hint = "Use binary long division (or check 110110₂ = 54₁₀ divided by 110₂ = 6₁₀ = 9₁₀)!",
        stepByStepSolution =
          "110₂ goes into first three bits 110₂ once (1), remainder 0. Bring down 1 (<110₂ → 0), bring down 1 (<110₂ → 0), bring down 0 (110₂ goes once → 1). Quotient = 1001₂ (= 54 ÷ 6 = 9₁₀).",
        optionExplanations =
          listOf(
            "Incorrect — 1000₂ = 8, leaving 110 × 1000 = 110000₂ instead of 110110₂.",
            "Correct — 110₂ × 1001₂ = 110000₂ + 110₂ = 110110₂ (54 ÷ 6 = 9 = 1001₂).",
            "Incorrect — 1010₂ = 10, giving product 60 rather than 54.",
            "Incorrect — 1100₂ = 12, giving product 72 rather than 54.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_5",
        topic = "Binary ↔ Octal ↔ Hex",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Base Grouping",
        question = "Express the 8-bit binary register 11101010₂ in BOTH Octal (Base 8) and Hexadecimal (Base 16).",
        options = listOf(
          "352₈ and EA₁₆",
          "352₈ and DA₁₆",
          "722₈ and EA₁₆",
          "253₈ and AE₁₆",
        ),
        correctIndex = 0,
        hint = "Group from right in 3s for Octal (011 | 101 | 010) and in 4s for Hex (1110 | 1010)!",
        stepByStepSolution =
          "Octal triples (right-to-left): 011(=3) | 101(=5) | 010(=2) ⇒ 352₈.\n" +
            "Hex nibbles: 1110(=14=E) | 1010(=10=A) ⇒ EA₁₆.",
        optionExplanations =
          listOf(
            "Correct — 011|101|010 = 352₈ and 1110|1010 = EA₁₆.",
            "Incorrect — 1110₂ equals 14 (E), whereas D equals 13 (1101₂).",
            "Incorrect — groups left-to-right wrongly (111 | 010 | 10).",
            "Incorrect — reverses digit order of both Octal and Hex conversions.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_6",
        topic = "Cross-Base Conversion",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. A Base Conversion",
        question = "Convert 342₆ cleanly to Base 4.",
        options = listOf(
          "1332₄",
          "2002₄",
          "2012₄",
          "2102₄",
        ),
        correctIndex = 2,
        hint = "Bridge through Base 10: 3(36) + 4(6) + 2 = 134₁₀, then divide 134 repeatedly by 4 reading remainders bottom-up!",
        stepByStepSolution =
          "342₆ = 3(36) + 4(6) + 2 = 108 + 24 + 2 = 134₁₀.\n" +
            "Repeatedly divide by 4: 134÷4 = 33 r2; 33÷4 = 8 r1; 8÷4 = 2 r0; 2÷4 = 0 r2.\n" +
            "Read remainders bottom-up: 2012₄.",
        waecMarkingScheme = "M1: 342₆ = 134₁₀; M1: ÷ 4 remainders; A1: 2012₄.",
        optionExplanations =
          listOf(
            "Incorrect — 1(64)+3(16)+3(4)+2 = 126₁₀ ≠ 134₁₀.",
            "Incorrect — drops remainder 1 in the 4s column (128 + 2 = 130).",
            "Correct — 2(64) + 0(16) + 1(4) + 2 = 134₁₀ = 342₆.",
            "Incorrect — swaps the 16s and 4s remainders (reads remainders wrongly).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_7",
        topic = "Non-Decimal Subtraction",
        examType = "JAMB",
        year = 2018,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Base Operations",
        question = "Find the difference 402₅ − 143₅ in Base 5.",
        options = listOf(
          "201₅",
          "204₅",
          "259₅",
          "304₅",
        ),
        correctIndex = 1,
        hint = "When borrowing across 0 in Base 5, '4' drops to 3, middle '0' receives 5 then lends 1 (becomes 4), and units receive +5 (5+2 = 7)!",
        stepByStepSolution =
          "Units: (5 + 2) − 3 = 4; Middle 5s: 4 − 4 = 0; 25s: 3 − 1 = 2 ⇒ 204₅. (Check: 102 − 48 = 54 = 2×25 + 4).",
        optionExplanations =
          listOf(
            "Incorrect — subtracts units downward (3 − 2 = 1) without borrowing.",
            "Correct — chained Base-5 borrow yields 204₅ (= 54₁₀).",
            "Incorrect — borrows +10 and prints illegal digit '9' inside Base 5!",
            "Incorrect — fails to reduce leading '4' down to '3' after lending across the zero.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_8",
        topic = "Negative Modular Residue",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Modular Arithmetic",
        question = "Evaluate (15 − 62) (mod 8) as a least non-negative residue.",
        options = listOf(
          "1",
          "−7",
          "7",
          "3",
        ),
        correctIndex = 0,
        hint = "15 − 62 = −47. Add multiples of 8 (like 48) OR reduce 15 ≡ 7 and 62 ≡ 6 (mod 8) first!",
        stepByStepSolution =
          "15 − 62 = −47. Adding 6 × 8 = 48 gives −47 + 48 = +1 (mod 8).\n" +
            "Shortcut: 15 ≡ 7 and 62 ≡ 6 (mod 8) ⇒ 7 − 6 = 1 (mod 8).",
        optionExplanations =
          listOf(
            "Correct — −47 + 48 = 1 lies cleanly inside {0, 1, ..., 7}.",
            "Incorrect — −47 mod 8 left as negative −7 violates least non-negative convention 0 ≤ r < 8.",
            "Incorrect — takes positive 47 mod 8 = 7 without preserving the negative sign before shifting!",
            "Incorrect — miscomputes 62 mod 8 as 4 instead of 6.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_9",
        topic = "Cayley Table & Modular Inverse",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.MODULAR_CLOCK_CAYLEY_WHEEL,
        sourceBasis = "Original WAEC WASSCE-style diagram practice aligned to Sec. A Modular Tables",
        question = "Refer to the Modulo-5 Clock Wheel and partial multiplication table (⊗₅) below. Determine the missing table entries p = (2 ⊗₅ 3) and q = (3 ⊗₅ 4), AND state the multiplicative inverse of 4 modulo 5.",
        options = listOf(
          "p = 6, q = 2, and inverse of 4 is 1",
          "p = 1, q = 3, and inverse of 4 is 2",
          "p = 1, q = 2, and inverse of 4 is 4",
          "p = 4, q = 2, and inverse of 4 is 3",
        ),
        correctIndex = 2,
        hint = "Reduce 2×3=6 and 3×4=12 modulo 5, then scan Row '4' in the table to see which column gives '1'!",
        stepByStepSolution =
          "p = (2 × 3) mod 5 = 6 mod 5 = 1.\n" +
            "q = (3 × 4) mod 5 = 12 mod 5 = 2.\n" +
            "In Row 4, entry '1' sits under column 4 (4 × 4 = 16 ≡ 1 mod 5), so 4⁻¹ = 4!",
        waecMarkingScheme = "B1: p = 1; B1: q = 2; B1: 4⁻¹ = 4.",
        optionExplanations =
          listOf(
            "Incorrect — 6 is outside mod-5 residue set {0..4}, and 4×1 = 4 ≠ 1.",
            "Incorrect — 3 × 4 = 12 leaves remainder 2 (not 3) modulo 5.",
            "Correct — p = 1, q = 2, and 4 ⊗₅ 4 = 1 makes 4 self-inverse modulo 5!",
            "Incorrect — misreads row 2 col 3 and takes additive inverse instead of multiplicative inverse.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_10",
        topic = "Modular Power Cycling",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 1.1 Modular Powers",
        question = "Find the remainder when 3²² is divided by 5.",
        options = listOf(
          "1",
          "2",
          "3",
          "4",
        ),
        correctIndex = 3,
        hint = "Compute small powers of 3 mod 5: 3¹≡3, 3²≡4, 3³≡2, 3⁴≡1! Then divide 22 by cycle length 4!",
        stepByStepSolution =
          "Cycle of powers of 3 (mod 5) has period 4 because 3⁴ = 81 ≡ 1 (mod 5).\n" +
            "Split 22 = 4(5) + 2 ⇒ 3²² = (3⁴)⁵ × 3² ≡ 1⁵ × 9 ≡ 4 (mod 5).",
        optionExplanations =
          listOf(
            "Incorrect — remainder 1 occurs at multiples of 4 (such as 3²⁰ or 3²⁴), not 3²².",
            "Incorrect — remainder 2 occurs at exponents ≡ 3 (mod 4), not ≡ 2.",
            "Incorrect — remainder 3 occurs at exponents ≡ 1 (mod 4).",
            "Correct — 22 ≡ 2 (mod 4) puts 3²² ≡ 3² = 9 ≡ 4 (mod 5).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_11",
        topic = "Linear Congruences & Composite Mod",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Synthesis",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. A Modular Equations",
        question = "(i) Find the least positive integer x solving 5x + 1 ≡ 3 (mod 7). (ii) Which complete set of residues in {0, 1, 2, 3, 4, 5} satisfies 3x ≡ 3 (mod 6)?",
        options = listOf(
          "x = 6 for mod 7; truth set {1, 3, 5} for mod 6",
          "x = 2 for mod 7; truth set {1} only for mod 6",
          "x = 6 for mod 7; truth set {1} only for mod 6",
          "x = 4 for mod 7; truth set {0, 2, 4} for mod 6",
        ),
        correctIndex = 0,
        hint = "For (i): 5x ≡ 2 ≡ 2 + 28 = 30 (mod 7). For (ii): gcd(3, 6) = 3 divides everything giving x ≡ 1 (mod 2)!",
        stepByStepSolution =
          "(i) 5x ≡ 3 − 1 = 2 (mod 7). Stepping 2 + 4(7) = 30 (divisible by 5) gives 5x ≡ 30 ⇒ x = 6.\n" +
            "(ii) Divide 3x ≡ 3 (mod 6) throughout by gcd(3, 6) = 3: x ≡ 1 (mod 2) ⇒ all odd residues {1, 3, 5} in mod 6 satisfy 3(1)=3, 3(3)=9≡3, 3(5)=15≡3!",
        waecMarkingScheme = "M1/A1: x = 6 (mod 7); B2: complete set {1, 3, 5} in mod 6.",
        optionExplanations =
          listOf(
            "Correct — 5(6)+1 = 31 ≡ 3 (mod 7) and dividing by gcd(3,6)=3 yields odd residues {1, 3, 5}.",
            "Incorrect — 5(2)+1 = 11 ≡ 4 ≠ 3 (mod 7) and drops roots 3 and 5 in mod 6.",
            "Incorrect — misses x = 3 and x = 5 because it divides mod 6 by 3 without keeping multiple solutions mod 6.",
            "Incorrect — 3(0)=0 ≠ 3 and 5(4)+1=21 ≡ 0 (mod 7).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_01_12",
        topic = "Cyclical Rotation & Common Error",
        examType = "NECO",
        year = 2023,
        cognitiveLevel = "Synthesis",
        sourceBasis = "Original NECO SSCE-style practice aligned to Sec. A Modular Applications",
        question = "A four-day agro-market cycle runs 0 = Eke, 1 = Orie, 2 = Afọ, 3 = Nkwo. A borehole pump was commissioned on Afọ (2). On which day falls EXACTLY 57 days later, and what mistake causes a student to pick Orie (1)?",
        options = listOf(
          "Eke (0); the student divided 57 by 7 instead of 4",
          "Nkwo (3); the student evaluated 57 mod 4 = 1 directly instead of adding the starting offset 2 first",
          "Orie (1); 57 mod 4 = 1 determines the day regardless of start day",
          "Afọ (2); 57 is an exact multiple of 4",
        ),
        correctIndex = 1,
        hint = "Evaluate (Start + Elapsed) mod 4 = (2 + 57) mod 4, then check what 57 mod 4 alone equals!",
        stepByStepSolution =
          "(2 + 57) = 59 = 14(4) + 3 ≡ 3 (mod 4), which corresponds to Nkwo.\n" +
            "Picking Orie (1) results from calculating 57 = 14(4) + 1 ≡ 1 (mod 4) without adding the Afọ starting index (2)!",
        optionExplanations =
          listOf(
            "Incorrect — (2 + 57) = 59 leaves remainder 3 (Nkwo), not 0 (Eke).",
            "Correct — (2 + 57) = 59 ≡ 3 (Nkwo), whereas forgetting start offset 2 gives 57 ≡ 1 (Orie).",
            "Incorrect — ignores the non-zero starting index (2 = Afọ).",
            "Incorrect — 57 is odd, so it can never be divisible by even modulus 4.",
          ),
      ),
    )
}
