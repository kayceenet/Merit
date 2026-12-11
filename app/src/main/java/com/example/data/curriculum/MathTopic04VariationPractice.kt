package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 04
 * (Variation, Change of Subject, Simultaneous Equations & Inequalities).
 */
internal object MathTopic04VariationPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Formula Transposition When Target Variable Appears Twice & Radicals",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Make x the subject of y = (3x + 2) / (x − 5). (b) Make pendulum length L the subject of T = 2π √(L / g).",
        steps =
          listOf(
            "Step 1 (a) — Clear the denominator: y(x − 5) = 3x + 2 ⇒ xy − 5y = 3x + 2.",
            "Step 2 (a) — Move ALL x-terms to the left and non-x terms to the right: xy − 3x = 5y + 2.",
            "Step 3 (a) — Factor out x cleanly: x(y − 3) = 5y + 2 ⇒ x = (5y + 2) / (y − 3), valid for y ≠ 3.",
            "Step 4 (b) — Isolate the radical first: T / (2π) = √(L / g). Square both sides: T² / (4π²) = L / g ⇒ L = gT² / (4π²).",
          ),
        finalAnswer = "(a) x = (5y + 2) / (y − 3)   |   (b) L = gT² / (4π²)",
        examinerTrap =
          "Never leave x on BOTH sides of your final answer (e.g. x = (xy − 2)/3 fails!) — always collect all x terms onto one side and factor!",
      ),
      WorkedExample(
        title = "Joint Variation & Percentage Scaling Trap",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "P varies directly as Q and inversely as √R. When Q = 6 and R = 9, P = 8. (a) Find P when Q = 10 and R = 25. (b) By what percentage does P change if Q increases by 20% and R decreases by 36%?",
        steps =
          listOf(
            "Step 1 (a) — Translate sentence to single-constant law: P = kQ / √R.",
            "Step 2 (a) — Find k using initial state: 8 = 6k / √9 = 6k / 3 = 2k ⇒ k = 4 ⇒ P = 4Q / √R.",
            "Step 3 (a) — Substitute Q = 10, R = 25: P = 4(10) / √25 = 40 / 5 = 8.",
            "Step 4 (b) — Use multiplier ratios (k cancels!): Q_new = 1.20Q and R_new = (1 − 0.36)R = 0.64R ⇒ √R_new = 0.80√R. New ratio = 1.20 / 0.80 = 1.50 ⇒ P increases by 50%.",
          ),
        finalAnswer = "(a) P = 8   |   (b) +50% increase",
        examinerTrap =
          "In percentage variation questions, never add or subtract percentages directly (+20% + 36% = 56% is WRONG!); always multiply decimal scale factors inside √R!",
      ),
      WorkedExample(
        title = "Two-Constant Partial Variation System (Event Catering Tariff)",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "The catering bill C (in ₦1,000s) is partly constant and partly varies directly as the number of guests n. When n = 10, C = 45 (₦45,000), and when n = 25, C = 90 (₦90,000). Find (a) the connection equation, (b) cost for 40 guests, and (c) max guests possible on a ₦180,000 budget.",
        steps =
          listOf(
            "Step 1 (a) — Partial variation uses TWO constants: C = a + bn (a = fixed setup cost, b = rate per plate).",
            "Step 2 (a) — Substitute pairs: 45 = a + 10b ...(1) and 90 = a + 25b ...(2).",
            "Step 3 (a) — Subtract (1) from (2): 15b = 45 ⇒ b = 3. Put b = 3 into (1): a = 45 − 30 = 15 ⇒ C = 15 + 3n (i.e., ₦15,000 + ₦3,000n).",
            "Step 4 (b & c) — At n = 40: C = 15 + 3(40) = 135 (₦135,000). Budget check: 15 + 3n ≤ 180 ⇒ 3n ≤ 165 ⇒ n ≤ 55 guests.",
          ),
        finalAnswer = "(a) C = 15 + 3n   |   (b) ₦135,000   |   (c) 55 guests max",
        examinerTrap =
          "Partial variation NEVER has a single proportional ratio (45/10 = 4.5 ≠ 90/25 = 3.6); always write C = a + bn with TWO constants!",
      ),
      WorkedExample(
        title = "Reciprocal Simultaneous Equations & Two-Digit Word Problem",
        examSource = "JAMB / WAEC-Style Algebra Problem",
        problemStatement =
          "(a) Solve simultaneously: 4/x + 9/y = 5 and 6/x − 6/y = 1 (x, y ≠ 0). (b) A two-digit number has digit sum 9; reversing its digits increases the number by 27. Find the original number.",
        steps =
          listOf(
            "Step 1 (a) — Let p = 1/x and q = 1/y. System becomes 4p + 9q = 5 ...(1) and 6p − 6q = 1 ...(2).",
            "Step 2 (a) — Multiply (1) by 2 and (2) by 3 to eliminate q: 8p + 18q = 10 and 18p − 18q = 3. Add: 26p = 13 ⇒ p = 1/2 ⇒ x = 2.",
            "Step 3 (a) — Plug p = 1/2 into (2): 6(1/2) − 6q = 1 ⇒ 3 − 6q = 1 ⇒ 6q = 2 ⇒ q = 1/3 ⇒ y = 3.",
            "Step 4 (b) — Let tens = t, units = u. Value = 10t + u. Given t + u = 9, and (10u + t) − (10t + u) = 27 ⇒ 9(u − t) = 27 ⇒ u − t = 3. Adding equations: 2u = 12 ⇒ u = 6, t = 3 ⇒ number is 36.",
          ),
        finalAnswer = "(a) x = 2, y = 3   |   (b) 36",
        examinerTrap =
          "Forgetting to flip p = 1/2 back to x = 2 (reporting x = 1/2 instead!), and writing 2-digit number value as t + u instead of 10t + u!",
      ),
      WorkedExample(
        title = "Compound Negative-Flip Inequalities, Quadratic Intervals & Linear Programming",
        examSource = "WAEC WASSCE-Style Paper 2 Synthesis Problem",
        problemStatement =
          "(a) Solve −4 < 5 − 3x ≤ 14. (b) Solve (2x − 1)(x + 3) ≤ 0. (c) Maximize profit P = 300x + 500y over feasible vertices O(0,0), A(0,6), B(4,4), C(8,0).",
        steps =
          listOf(
            "Step 1 (a) — Subtract 5 across all three parts: −9 < −3x ≤ 9.",
            "Step 2 (a) — Divide across by −3 and FLIP BOTH inequality signs: 3 > x ≥ −3 ⇒ written neatly as −3 ≤ x < 3.",
            "Step 3 (b) — Critical roots are x = −3 and x = 1/2. Since leading coefficient +2 > 0 and sign is '≤ 0', x lies BETWEEN the roots: −3 ≤ x ≤ 1/2.",
            "Step 4 (c) — Test all polygon corners in P = 300x + 500y: P(O)=0; P(A)=3,000; P(B)=1,200+2,000=3,200; P(C)=2,400. Maximum P = 3,200 at B(4, 4).",
          ),
        finalAnswer = "(a) −3 ≤ x < 3   |   (b) −3 ≤ x ≤ 1/2   |   (c) Max P = 3,200 at B(4, 4)",
        examinerTrap =
          "Forgetting to flip BOTH '<' and '≤' when dividing a compound inequality by −3, or missing the interior vertex B(4,4) on Linear Programming graphs!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A workshop's daily power bill E (₦) is partly constant (DISCO standing fee a) and partly proportional to units consumed u. A 20-unit day costs ₦2,500 and a 50-unit day costs ₦4,900. (1) Find the formula E(u), and (2) find the integer values of x satisfying the safety threshold 2x² − 5x − 3 ≤ 0.",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: Set E = a + bu and write simultaneous equations 2500 = a + 20b and 4900 = a + 50b; subtract to isolate 30b = 2400.",
          "Hint 2: For 2x² − 5x − 3 ≤ 0, split the middle term (−5x = −6x + x) to factor into (2x + 1)(x − 3) ≤ 0.",
          "Hint 3: Since '≤ 0' traps x between −1/2 and 3 inclusive, list every integer inside [−0.5, 3] (watch whether 0 counts!).",
        ),
      expectedApproach =
        "Solve simultaneous partial variation system for standing charge a & rate b → factor quadratic inequality → extract bounded interval & count valid integers.",
      completeSolution =
        "1. Subtracting gives 30b = 2400 ⇒ b = 80 (₦80/unit), a = 2500 − 1600 = 900 (₦900 fixed charge) ⇒ E = 900 + 80u.\n" +
          "2. (2x + 1)(x − 3) ≤ 0 gives −1/2 ≤ x ≤ 3. Valid integers are {0, 1, 2, 3}.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Ride-Hailing Fares & Prepaid DISCO Standing Charges",
        industryDomain = "Nigerian Urban Transport & Utilities",
        narrative =
          "Bolt/Uber fares in Lagos and Abuja follow exact Partial Variation: Total Fare F = Flag-fall Base a + (Distance Rate b × km) + Time Factor. Even for a 0 km cancel/base fee, the fixed constant a remains non-zero.",
        examConnection = "Directly models C = a + bn where two data trips determine fixed base fee a and variable rate b simultaneously.",
      ),
      RealLifeScenario(
        title = "Alaba Electrical Cable Resistance & Cross-Section Sizing",
        industryDomain = "Electrical Engineering & Construction",
        narrative =
          "Cable resistance R = ρL / A = 4ρL / (πd²) obeys joint variation: R varies directly as length L and inversely as diameter squared d². Cutting cable thickness in half multiplies heat resistance 4× — the exact reason undersized wiring sparks!",
        examConnection = "Classic JAMB/WAEC joint variation & percentage-scaling word problems.",
      ),
      RealLifeScenario(
        title = "Onitsha Bakery & Aba Garment Linear Programming Optimization",
        industryDomain = "Operations Research & Small Manufacturing",
        narrative =
          "A garment factory with 80 m of Ankara fabric and 48 machine-hours uses two-variable linear inequalities to map feasible trousers (x) and shirts (y), then tests polygon corners to maximize daily Naira profit.",
        examConnection = "Foundation of WAEC Paper 2 graphing of inequalities and feasible region corner optimization.",
      ),
      RealLifeScenario(
        title = "Bridge Tolerance Bounds & Exchange-Rate Safety Bands",
        industryDomain = "Civil Engineering & FinTech Risk",
        narrative =
          "Structural steel bolts and CBN corridor bands specify acceptable deviations via modulus inequalities |d − 25.0| ≤ 0.2 mm, ensuring components sit strictly inside safe upper and lower limits.",
        examConnection = "Translates directly to |ax + b| ≤ c compound intervals (−c ≤ ax + b ≤ c).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "'Partial variation y varies partly as x' means y/x is always constant, so one point pair suffices.",
        whyStudentsBelieveIt = "Students confuse Partial Variation with Direct Variation y = kx because both sound linear at first glance.",
        correctUnderstanding = "Partial variation ALWAYS includes TWO unknown constants (e.g., y = a + bx or y = ax + b/x). Because of constant offset a, ratios y/x change with x — you MUST collect two equations and solve simultaneously!",
        avoidanceRule = "Underline 'partly' IMMEDIATELY and write TWO unknown constants (a + bX) before reading the numbers!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When solving −3x ≤ 12, divide by −3 just like an equation to get x ≤ −4.",
        whyStudentsBelieveIt = "Habitual equation balancing forgets that negative scaling reflects order across zero on the number line.",
        correctUnderstanding = "Dividing or multiplying an inequality by ANY NEGATIVE NUMBER multiplies values across zero and FLIPS the inequality direction: −3x ≤ 12 ⇒ x ≥ −4!",
        avoidanceRule = "Circle minus coefficients before dividing and test one number inside your final set back in the original!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To solve (x − 2)(x − 5) > 0, split into x > 2 and x > 5 (or write 5 < x < 2).",
        whyStudentsBelieveIt = "Mechanical carrying of the '>' symbol into each individual linear bracket instead of checking product signs.",
        correctUnderstanding = "Greater than zero means the product of both brackets is POSITIVE (either both + or both −), sending x OUTSIDE the roots: x < 2 OR x > 5 — two separate outer rays, never a single bounded middle segment!",
        avoidanceRule = "Ensure x² coefficient is +1 first, sketch U-curve roots r₁ < r₂, then use '< 0 ⇒ Between' and '> 0 ⇒ Outside'!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "For rational inequality (x − 4)/(x + 1) ≤ 0, simply multiply both sides by (x + 1) to get x − 4 ≤ 0.",
        whyStudentsBelieveIt = "Standard cross-multiplication used in equalities without noticing that (x + 1) changes sign across x = −1.",
        correctUnderstanding = "Fatal error! Because (x + 1) is NEGATIVE whenever x < −1, multiplying destroys the sign direction. Plot both critical roots (−1 ALWAYS open, 4 closed) on a number-line sign chart instead!",
        avoidanceRule = "NEVER multiply an inequality by a denominator containing x; keep a rational sign chart and exclude denominator roots!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Logistics Dispatch, Cable Sizing & Profit Polygon Audit",
      format = "Applied Variation, Safety Threshold & Linear Programming Audit",
      nigerianScenario =
        "You are an operations analyst for an Ikeja dispatch hub calibrating courier tariff pricing (partial variation), auditing inverter wire safety (joint inverse-square scaling), and optimizing two-product production profit under warehouse Linear Programming constraints.",
      stages =
        listOf(
          "Calibrate the joint constant P = km/r² and partial variation base tariff from dual field quotes.",
          "Enforce strict negative-divisor flips across compound and safety threshold inequalities.",
          "Evaluate feasible polygon vertices O(0,0), A(0,6), B(4,4), C(8,0) to identify the profit-maximizing mix.",
        ),
      rubricCriteria =
        listOf(
          "Exact symbolic constant k and two-constant system solution without mixing direct vs partial rules.",
          "Zero negative-flip or root-interval direction errors.",
          "Verified corner-point comparison showing arithmetic profit checks at every vertex.",
        ),
      modelResponse =
        "Verified outputs: P = 8m/r², negative-flip bound 7 − 3x ≥ 19 ⇒ x ≤ −4, and maximum feasible corner profit ₦3,200 at (4, 4).",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_04_1",
            criterionTitle = "Joint Direct & Inverse Constant",
            prompt =
              "Force P varies directly as m and inversely as r². If P = 12 when m = 6, r = 2, write the law connecting P, m, and r.",
            options = listOf("P = 8m / r²", "P = 2m / r²", "P = 4m / r", "P = 48m / r²"),
            correctIndex = 0,
            feedback = "k = Pr² / m = (12 × 4) / 6 = 8, giving P = 8m / r².",
          ),
          ProjectVerificationTask(
            id = "vp_math_04_2",
            criterionTitle = "Negative Inequality Reversal",
            prompt = "Solve 7 − 3x ≥ 19 correctly.",
            options = listOf("x ≥ −4", "x ≤ −4", "x ≤ 4", "x ≥ 4"),
            correctIndex = 1,
            feedback = "−3x ≥ 12 → dividing by −3 reverses ≥ to ≤: x ≤ −4.",
          ),
          ProjectVerificationTask(
            id = "vp_math_04_3",
            criterionTitle = "Linear Programming Corner Test",
            prompt =
              "A shop maximizes profit P = 300x + 500y at feasible polygon vertices (0, 6), (4, 4), and (8, 0). Which production bundle wins?",
            options = listOf("(0, 6) yielding 3,000", "(4, 4) yielding 3,200", "(8, 0) yielding 2,400", "Equal profit everywhere"),
            correctIndex = 1,
            feedback = "P(0,6) = 3000; P(4,4) = 1200 + 2000 = 3200 (maximum); P(8,0) = 2400.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Mastery checklist for Topic 04: formula transposition (collect all target x and factor), Direct (y=kx), Inverse (y=k/x), Joint (y=kx/z), Partial (y=a+bx), reciprocal simultaneous systems (p=1/x), negative-flip inequalities, sign charts, and Linear Programming corner vertices.",
      symbolLegend =
        listOf(
          "y ∝ xⁿ  ⇔  y = kxⁿ   (Direct multiplier y_new = scaleⁿ · y_old)",
          "y = a + bx   (Partial variation: TWO constants a base + b variable)",
          "−a·x < b  ⇔  x > −b/a   (Dividing by negative FLIPS direction!)",
          "(x − r₁)(x − r₂) < 0   ⇔   r₁ < x < r₂ (Between roots)",
          "(x − r₁)(x − r₂) > 0   ⇔   x < r₁ or x > r₂ (Outside wings)",
          "|x − c| < r   ⇔   c − r < x < c + r (Modulus band)",
        ),
      commonTraps =
        listOf(
          "Forgetting to divide BOTH inequality directions or forgetting to flip '<' when dividing by a negative.",
          "Cross-multiplying by an unknown denominator (x + 1) inside an inequality instead of testing intervals.",
          "Leaving the target variable inside the right-hand denominator during Change of Subject.",
          "Using single-constant ratio y₁/x₁ = y₂/x₂ on Partial Variation problems.",
        ),
      memoryAid =
        "FLIP on Negative, PEEL on Partial (two constants!), TEST Origin for Half-Planes, and CORNER-CHECK Profit Polygons!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_04_1",
        topic = "Inverse Square Variation",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.3 (Variation)",
        cognitiveLevel = "Application",
        question = "Variable y varies inversely as x². If y = 3 when x = 2, find y when x = 6.",
        options = listOf("1/3", "1", "9", "1/9"),
        correctIndex = 0,
        hint = "Write y = k / x², solve k = 3 × 2² = 12, then substitute x = 6.",
        stepByStepSolution =
          "y = k / x² ⇒ k = 3 × 2² = 12. When x = 6, y = 12 / 6² = 12 / 36 = 1/3.",
        optionExplanations =
          listOf(
            "Correct! k = 12 gives y = 12 / 36 = 1/3 (scaling x by 3× drops 1/x² by factor 9×!).",
            "Incorrect — 1 treats variation as simple linear inverse y = k/x (6/2 = 3, 3/3 = 1).",
            "Incorrect — 9 multiplies directly by 3² instead of dividing.",
            "Incorrect — 1/9 forgets the constant k = 12 (computing 1/3² instead of 3/3²).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_2",
        topic = "Linear Inequality Negative Flip",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Inequalities)",
        cognitiveLevel = "Application",
        question = "Find the range of values of x satisfying 5 − 2x > 11.",
        options = listOf("x < −3", "x > −3", "x < 3", "x > 8"),
        correctIndex = 0,
        hint = "Subtract 5 first (−2x > 6), then divide by −2 while FLIPPING '>' to '<'.",
        stepByStepSolution =
          "5 − 2x > 11 ⇒ −2x > 6 ⇒ dividing both sides by −2 flips sign to x < −3.",
        optionExplanations =
          listOf(
            "Correct! Dividing −2x > 6 by −2 flips '>' to '<', giving x < −3 (check x = −4: 5 − (−8) = 13 > 11!).",
            "Incorrect — forgets to flip '>' to '<' when dividing by −2!",
            "Incorrect — drops the negative sign on 6 ÷ (−2).",
            "Incorrect — adds 5 instead of subtracting 5 on the right-hand side (11 + 5 = 16, 16 ÷ 2 = 8).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_3",
        topic = "Two-Constant Partial Variation",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Partial Variation)",
        cognitiveLevel = "Application",
        question = "C is partly constant and partly varies as n. When n = 10, C = 45; when n = 20, C = 75. Find C when n = 30.",
        options = listOf("95", "105", "110", "120"),
        correctIndex = 1,
        hint = "Use C = a + bn: solve 45 = a + 10b and 75 = a + 20b simultaneously first.",
        stepByStepSolution =
          "Subtracting equations yields 10b = 30 ⇒ b = 3 ⇒ a = 45 − 30 = 15. Thus C(30) = 15 + 3(30) = 105.",
        optionExplanations =
          listOf(
            "Incorrect — miscalculates constant offset a after finding b = 3.",
            "Correct! Equal steps of Δn = +10 always add ΔC = +30 (45 → 75 → 105), matching C = 15 + 3n!",
            "Incorrect — arithmetic slip adding 15 + 90.",
            "Incorrect — incorrectly extrapolates using doubled 60 + 60 without subtracting constant a.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_4",
        topic = "Quadratic Inequality Intervals",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.4 (Quadratic Inequalities)",
        cognitiveLevel = "Application",
        question = "Find the set of real values of x satisfying 2x² − 5x − 3 > 0.",
        options = listOf("x < −1/2 or x > 3", "−1/2 < x < 3", "x < −3 or x > 1/2", "x > 3"),
        correctIndex = 0,
        hint = "Factor as (2x + 1)(x − 3) > 0: roots are −1/2 and 3, and '> 0' means OUTSIDE the roots.",
        stepByStepSolution =
          "2x² − 5x − 3 = (2x + 1)(x − 3) > 0. Roots are −1/2 and 3; since > 0 keeps positive wings outside the parabola U, x < −1/2 or x > 3.",
        optionExplanations =
          listOf(
            "Correct! Test x = 0: 0 − 0 − 3 = −3 (NOT > 0), confirming solution lies OUTSIDE [−1/2, 3] → x < −1/2 or x > 3.",
            "Incorrect — selects the INSIDE interval, which solves < 0 instead of > 0!",
            "Incorrect — flips root signs during factorization (2x − 1)(x + 3).",
            "Incorrect — drops the entire negative wing x < −1/2 (e.g., x = −2 yields 8 + 10 − 3 = 15 > 0!).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_5",
        topic = "Simultaneous Linear Equations",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.5 (Simultaneous Equations)",
        cognitiveLevel = "Comprehension",
        question = "If 3x + 2y = 12 and x − y = 4, evaluate x + y.",
        options = listOf("4", "6", "8", "2"),
        correctIndex = 0,
        hint = "Multiply the second equation by 2 (2x − 2y = 8) and add to eliminate y cleanly.",
        stepByStepSolution =
          "Adding (3x + 2y = 12) + (2x − 2y = 8) gives 5x = 20 ⇒ x = 4, so y = 4 − 4 = 0 ⇒ x + y = 4.",
        optionExplanations =
          listOf(
            "Correct! x = 4 and y = 0 satisfy both equations, so x + y = 4 + 0 = 4.",
            "Incorrect — guesses x = 4, y = 2 without checking 3(4) + 2(2) = 16 ≠ 12.",
            "Incorrect — doubles x = 4 erroneously.",
            "Incorrect — confuses x − y with x + y or mis-adds 12 + 8.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_6",
        topic = "Change of Subject With Radicals",
        examType = "NECO",
        year = 2023,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (Formula Transposition)",
        cognitiveLevel = "Comprehension",
        question = "Make positive radius r the subject of cone volume formula V = (1/3)πr²h.",
        options = listOf("√(3V / πh)", "3V / πh", "√(V / 3πh)", "√(πh / 3V)"),
        correctIndex = 0,
        hint = "Multiply both sides by 3 first to clear the 1/3, divide by πh, then take the positive square root.",
        stepByStepSolution =
          "3V = πr²h ⇒ r² = 3V / (πh) ⇒ taking square root gives r = √(3V / πh).",
        optionExplanations =
          listOf(
            "Correct! Clearing 1/3 gives 3V, dividing by πh isolates r², and square-rooting gives √(3V / πh).",
            "Incorrect — solves for r² instead of r (forgot the final square root!).",
            "Incorrect — divides by 3 instead of multiplying by 3 to clear 1/3.",
            "Incorrect — inverts the fraction upside down.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_7",
        topic = "Joint Variation Ratio Scaling",
        examType = "JAMB",
        year = 2019,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.3 (Joint Variation)",
        cognitiveLevel = "Analysis",
        question = "Electrical resistance R varies directly as wire length L and inversely as diameter squared d². If L is doubled and d is halved, R changes by what factor?",
        options = listOf("8× larger", "4× larger", "2× larger", "1/2× smaller"),
        correctIndex = 0,
        hint = "Write R = kL/d² and substitute scaling factors: L_new = 2L and d_new = (1/2)d.",
        stepByStepSolution =
          "R_new / R_old = (2) / (1/2)² = 2 / (1/4) = 2 × 4 = 8 times larger.",
        optionExplanations =
          listOf(
            "Correct! Doubling numerator (×2) and squaring the halved denominator ((1/2)² = 1/4 → ×4) multiplies R by 2 × 4 = 8×!",
            "Incorrect — accounts only for (1/2)² = 1/4 while ignoring the doubled length L.",
            "Incorrect — only applies the 2× length increase while neglecting the denominator's inverse-square scaling.",
            "Incorrect — applies linear direct scaling L/d wrongly inverted.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_8",
        topic = "Reciprocal Simultaneous System",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Simultaneous Equations)",
        cognitiveLevel = "Application",
        question = "Solve the system: 3/x + 4/y = 5 and 6/x − 2/y = 5 (for x, y ≠ 0).",
        options = listOf("x = 1, y = 2", "x = 1, y = 1/2", "x = 2, y = 1", "x = 3, y = 4"),
        correctIndex = 0,
        hint = "Substitute p = 1/x and q = 1/y so equations become linear: 3p + 4q = 5 and 6p − 2q = 5. Invert back at the end!",
        stepByStepSolution =
          "Multiply second equation by 2: 12p − 4q = 10. Adding to 3p + 4q = 5 gives 15p = 15 ⇒ p = 1 ⇒ x = 1. Then 4q = 2 ⇒ q = 1/2 ⇒ y = 2.",
        optionExplanations =
          listOf(
            "Correct! Check directly: 3/1 + 4/2 = 3 + 2 = 5 and 6/1 − 2/2 = 6 − 1 = 5!",
            "Incorrect — forgets to invert q = 1/y back to y = 1/q (reporting q = 1/2 directly as y).",
            "Incorrect — swaps the values of x and y.",
            "Incorrect — tests 3/3 + 4/4 = 2 ≠ 5.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_9",
        topic = "Compound Inequality Integers",
        examType = "NECO",
        year = 2021,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (Inequalities)",
        cognitiveLevel = "Application",
        question = "How many integers x satisfy the compound inequality −3 ≤ 1 − 2x < 7?",
        options = listOf("5 integers", "4 integers", "6 integers", "3 integers"),
        correctIndex = 0,
        hint = "Subtract 1 across (−4 ≤ −2x < 6), divide by −2 AND flip both signs, then count integers in the resulting interval.",
        stepByStepSolution =
          "−4 ≤ −2x < 6 ⇒ dividing by −2 gives 2 ≥ x > −3, i.e., −3 < x ≤ 2. Valid integers: {−2, −1, 0, 1, 2} = 5 integers.",
        optionExplanations =
          listOf(
            "Correct! Valid integers strictly > −3 up to 2 inclusive are −2, −1, 0, 1, 2 — exactly 5 integers.",
            "Incorrect — forgets that 0 is an integer or accidentally excludes endpoint x = 2 despite '≤'.",
            "Incorrect — wrongly includes −3 even though the strict boundary reads x > −3.",
            "Incorrect — fails to flip signs consistently across both ends of the compound inequality.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_10",
        topic = "Change of Subject (Repeated Variable)",
        examType = "WAEC",
        year = 2020,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Change of Subject)",
        cognitiveLevel = "Application",
        question = "Express x in terms of y given y = (2x + 1) / (x − 3).",
        options = listOf(
          "(3y + 1) / (y − 2)",
          "(3y − 1) / (y + 2)",
          "(y − 3) / (2y + 1)",
          "(2y + 1) / (y − 3)",
        ),
        correctIndex = 0,
        hint = "Cross-multiply y(x − 3) = 2x + 1, pull all x-terms to one side, and factor x out!",
        stepByStepSolution =
          "xy − 3y = 2x + 1 ⇒ xy − 2x = 3y + 1 ⇒ x(y − 2) = 3y + 1 ⇒ x = (3y + 1)/(y − 2).",
        optionExplanations =
          listOf(
            "Correct! Gathering x terms yields x(y − 2) = 3y + 1 ⇒ x = (3y + 1) / (y − 2).",
            "Incorrect — reverses both −3y and +2x signs during transposition.",
            "Incorrect — takes the algebraic reciprocal instead of isolating x.",
            "Incorrect — forgets to swap roles of 2 and 3 while clearing the denominator.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_11",
        topic = "Modulus Inequality",
        examType = "JAMB",
        year = 2018,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.4 (Absolute Inequalities)",
        cognitiveLevel = "Analysis",
        question = "Solve the modulus inequality |2x − 1| > 5.",
        options = listOf(
          "x < −2 or x > 3",
          "−2 < x < 3",
          "x < −3 or x > 2",
          "x > 3",
        ),
        correctIndex = 0,
        hint = "A distance > 5 splits into TWO rays: either 2x − 1 < −5 OR 2x − 1 > 5.",
        stepByStepSolution =
          "2x − 1 < −5 ⇒ 2x < −4 ⇒ x < −2; OR 2x − 1 > 5 ⇒ 2x > 6 ⇒ x > 3. Combined: x < −2 or x > 3.",
        optionExplanations =
          listOf(
            "Correct! Check x = −3: |−6 − 1| = 7 > 5; check x = 4: |8 − 1| = 7 > 5; check x = 0: |−1| = 1 ≯ 5.",
            "Incorrect — solves |2x − 1| < 5 instead of > 5.",
            "Incorrect — mixes up signs on the solved bounds −2 and +3.",
            "Incorrect — omits the entire negative ray 2x − 1 < −5.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_04_12",
        topic = "Linear Programming Corner Optimization",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated graph problem aligned with WAEC Sec. B (Linear Programming)",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.LINEAR_PROGRAMMING_FEASIBLE,
        question =
          "The shaded feasible region is bounded by x + y ≤ 8, x + 2y ≤ 12, x ≥ 0, and y ≥ 0 with corner vertices O(0,0), A(0,6), B(4,4), and C(8,0). Find the MAXIMUM value of P = 300x + 500y.",
        options = listOf(
          "₦3,200 at B(4, 4)",
          "₦3,000 at A(0, 6)",
          "₦2,400 at C(8, 0)",
          "₦3,600 at (4, 4)",
        ),
        correctIndex = 0,
        hint = "Evaluate P = 300x + 500y directly at all four feasible corners O, A, B, and C and pick the largest.",
        stepByStepSolution =
          "P(0,0) = 0; P(0,6) = 3,000; P(4,4) = 300(4) + 500(4) = 1,200 + 2,000 = 3,200; P(8,0) = 2,400. Maximum is ₦3,200 at B(4, 4).",
        optionExplanations =
          listOf(
            "Correct! Evaluating the objective function at every corner proves B(4, 4) delivers 1,200 + 2,000 = ₦3,200 maximum.",
            "Incorrect — A(0, 6) yields ₦3,000, which is ₦200 below interior corner B(4, 4).",
            "Incorrect — C(8, 0) yields ₦2,400 (even lower!).",
            "Incorrect — picks the right winning vertex B(4, 4) but mis-adds 1,200 + 2,000 as 3,600.",
          ),
      ),
    )
}
