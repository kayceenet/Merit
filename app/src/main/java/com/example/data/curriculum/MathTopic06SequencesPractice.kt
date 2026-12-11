package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 06
 * (Sequences AP & GP, Convergent Infinite Series, Sigma Notation & Binary Operations).
 */
internal object MathTopic06SequencesPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "AP Non-Adjacent Terms, Counting Inclusive Terms & Recovering Tₙ from Sₙ",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) The 4th and 9th terms of an Arithmetic Progression are 17 and 37 respectively. Find the first term a, common difference d, and how many terms exist from 17 up to 81 inclusive. (b) Another sequence has partial sum formula Sₙ = 3n² − n. Determine its 6th term T₆ cleanly.",
        steps =
          listOf(
            "Step 1 (a) — Use T₉ − T₄ = (9 − 4)d = 5d ⇒ 37 − 17 = 20 ⇒ d = 4.",
            "Step 2 (a) — Substitute into T₄ = a + 3d = 17 ⇒ a + 12 = 17 ⇒ a = 5.",
            "Step 3 (a) — Inclusive count from 17 to 81: n = ((L − First)/d) + 1 = ((81 − 17)/4) + 1 = (64/4) + 1 = 16 + 1 = 17 terms.",
            "Step 4 (b) — Recover any single term via Tₙ = Sₙ − Sₙ₋₁: S₆ = 3(36) − 6 = 102 and S₅ = 3(25) − 5 = 70 ⇒ T₆ = 102 − 70 = 32!",
          ),
        finalAnswer = "(a) a = 5, d = 4, 17 terms   |   (b) T₆ = 32",
        examinerTrap =
          "Forgetting the '+ 1' when counting inclusive terms (64/4 = 16 gaps means 17 fence posts!), or evaluating S₆ directly thinking it gives T₆!",
      ),
      WorkedExample(
        title = "GP Division Elimination, S∞ Convergence & Bouncing-Ball Distance",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) The 2nd and 5th terms of a GP are 6 and 48. Compute a and S₄. (b) A ball dropped vertically from 12 m rebounds to half its previous height on every bounce forever. Find the total distance travelled before coming to rest.",
        steps =
          listOf(
            "Step 1 (a) — Divide consecutive powers: T₅ / T₂ = (ar⁴)/(ar) = r³ = 48/6 = 8 ⇒ r = 2.",
            "Step 2 (a) — ar = 6 ⇒ 2a = 6 ⇒ a = 3. Since r > 1, S₄ = 3(2⁴ − 1)/(2 − 1) = 3(15) = 45.",
            "Step 3 (b) — Separate initial single drop (12 m DOWN) from infinite UP + DOWN rebound cycles: rebounds climb 6, 3, 1.5, ... (each travelled twice!).",
            "Step 4 (b) — Total = 12 + 2[6 / (1 − 1/2)] = 12 + 2(12) = 36 m.",
          ),
        finalAnswer = "(a) a = 3, S₄ = 45   |   (b) 36 m total distance",
        examinerTrap =
          "Computing only 12 / (1 − 1/2) = 24 m ignores that every rebound travels UP and back DOWN!",
      ),
      WorkedExample(
        title = "Mixed AP–GP Consecutive Bridge & Non-Zero-Start Sigma Notation",
        examSource = "WAEC / JAMB Synthesis Problem",
        problemStatement =
          "(a) Three distinct terms T₁, T₂, and T₅ of an Arithmetic Progression (with first term a = 2 and common difference d ≠ 0) form three consecutive terms of a Geometric Progression. Find d. (b) Evaluate ∑ from k = 3 to k = 8 of (4k − 5).",
        steps =
          listOf(
            "Step 1 (a) — Write the three AP terms in terms of a = 2 and d: T₁ = 2, T₂ = 2 + d, T₅ = 2 + 4d.",
            "Step 2 (a) — Apply GP ratio equality T₂² = T₁ · T₅ ⇒ (2 + d)² = 2(2 + 4d) ⇒ 4 + 4d + d² = 4 + 8d ⇒ d² − 4d = 0 ⇒ d(d − 4) = 0.",
            "Step 3 (a) — Since the terms are distinct (d ≠ 0), reject d = 0 and accept d = 4 (giving GP: 2, 6, 18 with r = 3).",
            "Step 4 (b) — Linear expression (4k − 5) is an AP! Count terms carefully: n = 8 − 3 + 1 = 6 terms; First (k = 3) = 7, Last (k = 8) = 27 ⇒ S = (6/2)(7 + 27) = 3(34) = 102.",
          ),
        finalAnswer = "(a) d = 4   |   (b) 102",
        examinerTrap =
          "In ∑ from k = 3 to 8, writing n = 8 − 3 = 5 drops a term! Always use Top − Bottom + 1 = 6.",
      ),
      WorkedExample(
        title = "Binary Operation (*) Closure, Commutativity, Associativity & Universal Identity/Inverse",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "The binary operation * is defined on ℝ by a * b = a + b − ab. (i) Test whether * is commutative and associative, (ii) determine the universal identity element e, and (iii) find the inverse of 3 and state which single real number has NO inverse.",
        steps =
          listOf(
            "Step 1 (i) — Swap operands: b * a = b + a − ba = a + b − ab = a * b ⇒ COMMUTATIVE. Check associative: (a*b)*c = (a+b−ab) + c − c(a+b−ab) = a+b+c − ab−ac−bc + abc, which is symmetric in a, b, c ⇒ ASSOCIATIVE!",
            "Step 2 (ii) — Solve a * e = a ⇒ a + e − ae = a ⇒ e(1 − a) = 0 for all a ⇒ e = 0 (independent of a!).",
            "Step 3 (iii) — Solve 3 * x = e = 0 ⇒ 3 + x − 3x = 0 ⇒ 3 − 2x = 0 ⇒ x = 3/2.",
            "Step 4 (iii) — In general a * a⁻¹ = 0 ⇒ a + a⁻¹(1 − a) = 0 ⇒ a⁻¹ = a/(a − 1). When a = 1, denominator (a − 1) = 0, so a = 1 has NO inverse under *!",
          ),
        finalAnswer = "Commutative & Associative | e = 0 | 3⁻¹ = 3/2 (1 has no inverse)",
        examinerTrap =
          "Never assume 0 or 1 is always the identity — ALWAYS solve a * e = a first! Under a * b = a + b + 3, e = −3!",
      ),
      WorkedExample(
        title = "Reading Commutativity, Identity & Solving Equations in a Cayley Table",
        examSource = "JAMB / WAEC Binary Table Worked Problem",
        problemStatement =
          "A binary operation * on S = {1, 2, 3} gives rows: 1*(1,2,3)=(3,1,2), 2*(1,2,3)=(1,2,3), and 3*(1,2,3)=(2,3,1) (shown in the question diagram). (a) Find the identity element e, (b) find the inverse of 3, and (c) solve (1 * x) * 3 = 1.",
        steps =
          listOf(
            "Step 1 (a) — Scan for a row and column that repeat header (1, 2, 3) unchanged: Row 2 reads (1, 2, 3) and Column 2 reads (1, 2, 3) ⇒ Identity e = 2!",
            "Step 2 (b) — Look in Row 3 for where identity e = 2 appears: 3 * 1 = 2 (and 1 * 3 = 2) ⇒ Inverse of 3 is 1!",
            "Step 3 (c) — Work from OUTSIDE in: What element u satisfies u * 3 = 1? Check Column 3 for entry '1': 3 * 3 = 1 ⇒ u = 3!",
            "Step 4 (c) — So 1 * x = 3. Check Row 1 for entry '3': 1 * 1 = 3 ⇒ x = 1!",
          ),
        finalAnswer = "(a) e = 2   |   (b) 3⁻¹ = 1   |   (c) x = 1",
        examinerTrap =
          "Confusing identity (row copying headers identically) with element '1' automatically!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Consider (1) a convergent GP with first term a = 6 and common ratio r = (x − 2) such that S∞ exists and equals 10, and (2) binary operation p * q = 2p + 2q − 3 on ℝ. Find: (a) the valid convergence interval for x, (b) exact value of x giving S∞ = 10, and (c) the universal identity element e under * and the inverse of 2 (or determine if none exists!).",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: GP convergence requires |r| < 1, i.e., −1 < x − 2 < 1.",
          "Hint 2: Plug S∞ = 6 / (1 − (x − 2)) = 10, solve for x, and verify x falls inside Step 1's valid interval!",
          "Hint 3: For p * q = 2p + 2q − 3, solve p * e = p ⇒ 2p + 2e − 3 = p ⇒ 2e = 3 − p. Does e turn out constant or dependent on p?!",
        ),
      expectedApproach =
        "Solve convergence inequality |x − 2| < 1 → equate S∞ = a/(1 − r) = 10 → test binary identity independence p * e = p to spot constant vs variable-dependent e.",
      completeSolution =
        "(a) −1 < x − 2 < 1 ⇒ 1 < x < 3.\n" +
          "(b) 6 / (3 − x) = 10 ⇒ 3 − x = 0.6 ⇒ x = 2.4 (valid inside 1 < x < 3!).\n" +
          "(c) Solving p * e = p yields 2p + 2e − 3 = p ⇒ e = (3 − p)/2, which depends on p! Therefore * has NO universal identity element (and hence no inverses!).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Civil Service & Tech Startup Salary Increments vs Compound Inflation",
        industryDomain = "Nigerian Payroll & Personal Finance",
        narrative =
          "Fixed annual step raises (+NGN 15,000/year) form an Arithmetic Progression summed with Sₙ = (n/2)[2a + (n − 1)d], whereas annual percentage raises or mutual-fund compounding (×1.12/year) form an exponential Geometric Progression.",
        examConnection = "Directly mirrors JAMB/WAEC cumulative salary Sₙ and asset depreciation GP problems.",
      ),
      RealLifeScenario(
        title = "Rebounding Sports Balls & Seismic Aftershock Energy Decay",
        industryDomain = "Physics & Civil Engineering",
        narrative =
          "Every rebound fraction r < 1 (such as a basketball bouncing to 60% of its drop height) generates a geometric series that converges cleanly to finite total distance H(1 + r)/(1 − r) rather than running to infinity.",
        examConnection = "Tests S∞ = a/(1 − r) alongside the mandatory 2× up-and-down rebound factor.",
      ),
      RealLifeScenario(
        title = "FinTech Hash Tables, Modular Clocks & Cryptographic Groups",
        industryDomain = "Computer Science & Digital Security",
        narrative =
          "Nigerian banking QR codes and ECC encryption operate over finite sets closed under modular binary operations (*) where every non-zero element has a predictable unique inverse in a Cayley group table.",
        examConnection = "Direct real-world blueprint for closure, identity e, and Cayley table inverses.",
      ),
      RealLifeScenario(
        title = "Reducing-Balance Vehicle & Generator Depreciation",
        industryDomain = "Logistics & Accounting Analytics",
        narrative =
          "A Lagos fleet generator losing 15% value each year keeps 85% (r = 0.85) annually: its N-th year value forms GP term ar^(n − 1) (watching carefully whether n = 1 represents start-of-year or after 1 year!).",
        examConnection = "Prevents off-by-one exponent mistakes between after-k-years (r^k) and k-th term (r^(k−1)).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "In any GP where T₅ = 48 and T₂ = 6, subtract T₅ − T₂ = 42 = 3r to find r.",
        whyStudentsBelieveIt = "Blending AP additive difference rule (T_p − T_q = (p − q)d) directly into Geometric Progressions.",
        correctUnderstanding = "AP terms step by ADDITION (+d), whereas GP terms step by MULTIPLICATION (×r): ALWAYS DIVIDE GP terms T₅ / T₂ = r³ = 8 ⇒ r = 2!",
        avoidanceRule = "Label 'AP → SUBTRACT' vs 'GP → DIVIDE' at the top of your margin before writing equations!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A ball dropped from H m rebounding fraction r forever covers total distance H / (1 − r).",
        whyStudentsBelieveIt = "Applying S∞ = a/(1 − r) blindly to H without sketching the bounce paths.",
        correctUnderstanding = "The first drop H travels DOWN once, while every subsequent bounce Hr, Hr², ... rises UP AND falls DOWN twice: Total = H + 2Hr/(1 − r) = H(1 + r)/(1 − r)!",
        avoidanceRule = "Draw 3 quick bounce arcs first and label '×1 first drop, ×2 all rebounds'!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The identity element e of ANY binary operation * is always 0 (or 1), and commutativity implies associativity automatically.",
        whyStudentsBelieveIt = "Generalizing ordinary addition (+, e = 0) and multiplication (×, e = 1) onto arbitrary formulas.",
        correctUnderstanding = "ALWAYS solve a * e = a to discover e (e.g., for x * y = x + y + 3, e = −3; for xy/2, e = 2!). Also test associativity independently: operations like (a + b)/2 are commutative yet NOT associative!",
        avoidanceRule = "Never guess e! Solve a * e = a cleanly and confirm e is constant and satisfies e * a = a.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Sigma sum ∑ from k = 3 to k = 8 has 8 − 3 = 5 terms.",
        whyStudentsBelieveIt = "Subtracting upper index minus lower index without realizing both endpoints are included.",
        correctUnderstanding = "Inclusive integer count from m to N is ALWAYS N − m + 1 (so 3, 4, 5, 6, 7, 8 contains 8 − 3 + 1 = 6 terms!).",
        avoidanceRule = "Always apply 'Top − Bottom + 1' for every Sigma interval and AP integer count!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Abuja Payroll Progression, Rebound Convergence & Binary Security Audit",
      format = "Applied Progressions & Algebraic Structure Report",
      nigerianScenario =
        "You are forecasting multi-year civil-service AP salary payroll budgets, modeling infinite geometric decay systems where |r| < 1 converges, and auditing custom binary checksum rules for universal identity elements.",
      stages =
        listOf(
          "Compute multi-year cumulative AP earnings via Sₙ = (n/2)[2a + (n − 1)d] without off-by-one step errors.",
          "Check |r| < 1 convergence and compute exact GP Sum to Infinity S∞ = a/(1 − r).",
          "Solve a * e = a carefully to verify identity element e across custom real-number operations.",
        ),
      rubricCriteria =
        listOf(
          "Uses (n − 1)d inside AP sums and distinguishes step increments clearly.",
          "Verifies |r| < 1 before evaluating S∞ = a/(1 − r).",
          "Solves a * e = a algebraically rather than assuming e = 0 or e = 1.",
        ),
      modelResponse =
        "1. S₄ = 2[2(120,000) + 3(15,000)] = NGN 570,000. 2. r = 1/3 < 1 ⇒ S∞ = 12/(1 − 1/3) = 18. 3. a + e + 3 = a ⇒ e = −3.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_06_1",
            criterionTitle = "AP Salary Step Summation",
            prompt =
              "An employee starts at NGN 120,000 in Year 1 and gains NGN 15,000 annually. What total cumulative salary is earned across 4 years?",
            options = listOf("NGN 510,000", "NGN 570,000", "NGN 600,000", "NGN 630,000"),
            correctIndex = 1,
            feedback = "S₄ = (4/2)[2(120,000) + 3(15,000)] = 2(285,000) = NGN 570,000.",
          ),
          ProjectVerificationTask(
            id = "vp_math_06_2",
            criterionTitle = "Convergent Infinite Geometric Sum",
            prompt = "Find sum to infinity of GP: 12, 4, 4/3, ...",
            options = listOf("16", "18", "24", "36"),
            correctIndex = 1,
            feedback = "a = 12, r = 1/3 (|r| < 1): S_∞ = 12 / (1 − 1/3) = 12 / (2/3) = 18.",
          ),
          ProjectVerificationTask(
            id = "vp_math_06_3",
            criterionTitle = "Binary Identity Element",
            prompt = "Under a * b = a + b + 3 over real numbers, find identity element e such that a * e = a.",
            options = listOf("0", "1", "−3", "3"),
            correctIndex = 2,
            feedback = "a + e + 3 = a solves cleanly to e = −3.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Topic 06 toolkit: AP (Tₙ = a + (n−1)d, Sₙ = n/2[2a + (n−1)d]), GP (Tₙ = ar^(n−1), S∞ = a/(1−r) if |r| < 1), Recovery (Tₙ = Sₙ − Sₙ₋₁), Inclusive Count (Top − Bottom + 1), and Binary Order (Identity a*e = a BEFORE Inverse a*x = e).",
      symbolLegend =
        listOf(
          "AP: d = T₂ − T₁ = (T_p − T_q)/(p − q),   T_n = a + (n − 1)d",
          "AP Sum: S_n = (n/2)(a + L) = (n/2)[2a + (n − 1)d]",
          "GP: r = T₂/T₁,   T_n = ar^(n−1),   S_n = a(1 − rⁿ)/(1 − r)",
          "GP Convergence: |r| < 1 (−1 < r < 1)  ⇒  S_∞ = a/(1 − r)",
          "Universal Recovery: T_n = S_n − S_{n−1}   (T₁ = S₁)  |  Count = N − m + 1",
          "Binary (*): Identity e solves a * e = a;  Inverse a⁻¹ solves a * a⁻¹ = e",
        ),
      commonTraps =
        listOf(
          "Subtracting GP terms instead of dividing (T_p/T_q = r^(p−q)), or dropping −r on even powers.",
          "Applying H/(1 − r) without doubling rebounds in bouncing-ball distance problems.",
          "Assuming e = 0 or e = 1 instead of solving a * e = a first, or assuming * is associative without checking!",
          "Forgetting '+ 1' when counting inclusive terms between two values or inside shifted ∑.",
        ),
      memoryAid =
        "AP SUBTRACTS, GP DIVIDES, Bounces DOUBLE after drop 1, Sigma ADDS 1, and Binary finds IDENTITY before INVERSE!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_06_1",
        topic = "AP Partial Sum",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.5 (AP Sum)",
        cognitiveLevel = "Application",
        question = "Find the sum of the first 10 terms of the AP: 3, 7, 11, ...",
        options = listOf("210", "190", "220", "185"),
        correctIndex = 0,
        hint = "Identify a = 3, d = 7 − 3 = 4, and n = 10, then plug into Sₙ = (n/2)[2a + (n − 1)d].",
        stepByStepSolution = "S₁₀ = (10/2)[2(3) + 9(4)] = 5(6 + 36) = 5 × 42 = 210.",
        optionExplanations =
          listOf(
            "Correct! S₁₀ = 5[6 + 36] = 210 (last term L = 3 + 9(4) = 39; 5 × (3 + 39) = 210).",
            "Incorrect — uses (n − 1) = 8 or drops one step of d inside 2a + (n − 1)d.",
            "Incorrect — replaces (n − 1) = 9 with n = 10 inside 2a + nd (5 × 44 = 220? 5(6+40) = 230, or mis-adds 6 + 38).",
            "Incorrect — miscomputes 5 × 42 as 185.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_2",
        topic = "GP Sum to Infinity",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Convergent GP)",
        cognitiveLevel = "Application",
        question = "Evaluate the sum to infinity of the geometric series 12 + 4 + 4/3 + ...",
        options = listOf("16", "18", "24", "36"),
        correctIndex = 1,
        hint = "Find ratio r = T₂/T₁ = 4/12 = 1/3, verify |r| < 1, then compute a / (1 − r).",
        stepByStepSolution = "a = 12, r = 1/3 ⇒ S∞ = 12 / (1 − 1/3) = 12 / (2/3) = 18.",
        optionExplanations =
          listOf(
            "Incorrect — stops at just the first two partial terms (12 + 4 = 16) rather than summing infinitely.",
            "Correct! Since |1/3| < 1, S∞ = 12 ÷ (2/3) = 12 × 3/2 = 18!",
            "Incorrect — multiplies 12 × 2 instead of dividing by 2/3.",
            "Incorrect — uses 1 − r = 1/3 instead of 2/3 (3 × 12 = 36).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_3",
        topic = "Three Consecutive AP Terms",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.5 (AP Condition)",
        cognitiveLevel = "Application",
        question = "If (x − 1), (2x + 1), and (5x − 1) are three consecutive terms of an AP, find x.",
        options = listOf("2", "3", "4", "1"),
        correctIndex = 0,
        hint = "Equate consecutive differences T₂ − T₁ = T₃ − T₂ (or use 2T₂ = T₁ + T₃).",
        stepByStepSolution =
          "(2x + 1) − (x − 1) = (5x − 1) − (2x + 1) ⇒ x + 2 = 3x − 2 ⇒ 2x = 4 ⇒ x = 2 (giving AP: 1, 5, 9).",
        optionExplanations =
          listOf(
            "Correct! Checking x = 2 produces terms 1, 5, 9 with constant difference +4!",
            "Incorrect — mis-expands −(x − 1) without flipping the sign on −1.",
            "Incorrect — drops the 2 factor on 2x = 4.",
            "Incorrect — tests x = 1 giving 0, 3, 4 (differences +3 and +1 are unequal!).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_4",
        topic = "Binary Identity Element",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Binary Operations",
        cognitiveLevel = "Comprehension",
        question = "Under the binary operation x * y = x + y + 3 on ℝ, find the identity element e.",
        options = listOf("0", "−3", "3", "−1"),
        correctIndex = 1,
        hint = "Set x * e = x and solve carefully for e.",
        stepByStepSolution = "x + e + 3 = x ⇒ e + 3 = 0 ⇒ e = −3 (check: x * (−3) = x − 3 + 3 = x).",
        optionExplanations =
          listOf(
            "Incorrect — guesses standard addition identity 0 (giving x * 0 = x + 3 ≠ x!).",
            "Correct! Subtracting x from both sides of x + e + 3 = x leaves e = −3!",
            "Incorrect — reads the +3 constant directly without moving it across '='.",
            "Incorrect — substitutes x = 1 incorrectly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_5",
        topic = "Binary Inverse After Identity",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.7 (Inverse Element)",
        cognitiveLevel = "Application",
        question = "If p * q = pq / 2 on non-zero real numbers, find the inverse of 5.",
        options = listOf("4/5", "2/5", "5/2", "1/5"),
        correctIndex = 0,
        hint = "First solve p * e = p to find e (it is NOT 1!), then solve 5 * x = e.",
        stepByStepSolution = "pe/2 = p ⇒ e = 2. Then 5 * x = 2 ⇒ 5x/2 = 2 ⇒ x = 4/5.",
        optionExplanations =
          listOf(
            "Correct! Identity is e = 2 (since p·2/2 = p), so 5x/2 = 2 gives x = 4/5!",
            "Incorrect — solves 5x/2 = 1 assuming multiplication identity e = 1 instead of e = 2!",
            "Incorrect — writes 5/2 instead of dividing by 5.",
            "Incorrect — uses ordinary reciprocal 1/5 without respecting the '/2' operation rule.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_6",
        topic = "Geometric Mean",
        examType = "NECO",
        year = 2021,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (GP Means)",
        cognitiveLevel = "Comprehension",
        question = "Insert one positive geometric mean between 4 and 36.",
        options = listOf("12", "16", "20", "18"),
        correctIndex = 0,
        hint = "For 4, m, 36 to be a GP, m/4 = 36/m ⇒ m² = 4 × 36.",
        stepByStepSolution = "m = √(4 × 36) = √144 = 12 (sequence 4, 12, 36 has r = 3).",
        optionExplanations =
          listOf(
            "Correct! 4 × 3 = 12 and 12 × 3 = 36, confirming geometric mean √144 = 12!",
            "Incorrect — miscomputes √(4 × 36) cleanly.",
            "Incorrect — calculates arithmetic mean (4 + 36)/2 = 20 instead of geometric mean!",
            "Incorrect — halves 36 directly instead of taking geometric root.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_7",
        topic = "Bouncing-Ball Infinite Distance",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.5 (Applied S∞)",
        cognitiveLevel = "Analysis",
        question = "A rubber ball is dropped from height 10 m and always rebounds to 3/5 (0.6) of its previous drop height. Calculate the total vertical distance it travels before resting.",
        options = listOf("40 m", "25 m", "30 m", "16 m"),
        correctIndex = 0,
        hint = "Count first drop 10 m ONCE, plus TWICE the infinite sum of rebound climbs 6 + 3.6 + ...",
        stepByStepSolution = "Distance = 10 + 2[6 / (1 − 0.6)] = 10 + 2(6 / 0.4) = 10 + 2(15) = 40 m.",
        optionExplanations =
          listOf(
            "Correct! 10 m initial drop + 2 × 15 m rebounds (up & down) = 40 m!",
            "Incorrect — computes only 10/(1 − 0.6) = 25 m, omitting the second trip of each rebound!",
            "Incorrect — forgets the 2× multiplier on rebounds while using 6/(1 − 0.6) + 15.",
            "Incorrect — adds only the initial drop and first bounce climb (10 + 6).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_8",
        topic = "Recovering Term from Partial Sum",
        examType = "WAEC",
        year = 2020,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Tₙ = Sₙ − Sₙ₋₁)",
        cognitiveLevel = "Analysis",
        question = "The sum of the first n terms of a sequence is Sₙ = 2n² + 3n. Find its 5th term T₅.",
        options = listOf("21", "65", "44", "17"),
        correctIndex = 0,
        hint = "Single term T₅ equals the jump from S₄ to S₅: compute S₅ − S₄!",
        stepByStepSolution = "S₅ = 2(25) + 15 = 65; S₄ = 2(16) + 12 = 44 ⇒ T₅ = 65 − 44 = 21.",
        optionExplanations =
          listOf(
            "Correct! S₅ − S₄ = 65 − 44 = 21 (check: AP starts T₁ = 5, d = 4 ⇒ T₅ = 5 + 4(4) = 21!).",
            "Incorrect — reports total cumulative sum S₅ = 65 instead of isolated term T₅!",
            "Incorrect — stops at computing S₄ = 44.",
            "Incorrect — evaluates T₄ (44 − 27 = 17) instead of T₅!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_9",
        topic = "Mixed AP–GP Bridge",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.5 (AP & GP Synthesis)",
        cognitiveLevel = "Analysis",
        question = "Terms T₁, T₂, and T₅ of a non-constant AP with first term a = 2 form three consecutive terms of a GP. Find the common difference d.",
        options = listOf("4", "2", "6", "−2"),
        correctIndex = 0,
        hint = "Express T₁ = 2, T₂ = 2 + d, T₅ = 2 + 4d, then set (2 + d)² = 2(2 + 4d) with d ≠ 0.",
        stepByStepSolution = "(2 + d)² = 4 + 8d ⇒ 4 + 4d + d² = 4 + 8d ⇒ d² − 4d = 0 ⇒ d = 4 (non-constant excludes d = 0).",
        optionExplanations =
          listOf(
            "Correct! d = 4 yields T₁ = 2, T₂ = 6, T₅ = 18 — a valid GP with r = 3!",
            "Incorrect — produces 2, 4, 10 (ratios 2 and 2.5 do NOT match!).",
            "Incorrect — produces 2, 8, 26 (ratios 4 and 3.25 fail!).",
            "Incorrect — mis-signs −4d as +4d when expanding (2 + d)².",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_10",
        topic = "Shifted Sigma Interval",
        examType = "NECO",
        year = 2022,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO (Sigma Notation)",
        cognitiveLevel = "Application",
        question = "Evaluate ∑ from k = 3 to k = 8 of (4k − 5).",
        options = listOf("102", "85", "114", "96"),
        correctIndex = 0,
        hint = "Count inclusive terms: n = 8 − 3 + 1 = 6; First (k=3) = 7, Last (k=8) = 27; multiply (n/2)(First + Last).",
        stepByStepSolution = "n = 6, First = 4(3) − 5 = 7, Last = 4(8) − 5 = 27 ⇒ S = (6/2)(7 + 27) = 3 × 34 = 102.",
        optionExplanations =
          listOf(
            "Correct! 7 + 11 + 15 + 19 + 23 + 27 totals exactly 3 × 34 = 102!",
            "Incorrect — uses wrong count n = 8 − 3 = 5 (5/2 × 34 = 85), dropping one term!",
            "Incorrect — starts at k = 1 instead of k = 3.",
            "Incorrect — forgets to subtract 5 on each term consistently.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_11",
        topic = "Binary Operation Universal Identity",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Binary Operations",
        cognitiveLevel = "Analysis",
        question = "Which binary operation on ℝ is BOTH commutative AND associative with a valid constant identity element?",
        options = listOf(
          "a * b = a + b + 4",
          "a * b = a − b",
          "a * b = (a + b)/2",
          "a * b = a + 2b",
        ),
        correctIndex = 0,
        hint = "Check swapping a ↔ b (commutativity) AND grouping (a * b) * c vs a * (b * c) (associativity).",
        stepByStepSolution =
          "a + b + 4 = b + a + 4 (comm.), (a+b+4)+c+4 = a+(b+c+4)+4 (assoc.), and e = −4 works for every a! Subtraction/2b fail commutativity, while average (a+b)/2 fails associativity.",
        optionExplanations =
          listOf(
            "Correct! Constant shift addition a + b + 4 preserves commutativity, associativity, and gives universal identity e = −4!",
            "Incorrect — subtraction is neither commutative (2 − 5 ≠ 5 − 2) nor associative ((8 − 4) − 2 ≠ 8 − (4 − 2)).",
            "Incorrect — arithmetic mean (a + b)/2 is commutative, yet FAILS associativity: ((2*4)*8) = 5.5 whereas (2*(4*8)) = 4!",
            "Incorrect — asymmetric weight a + 2b fails commutativity immediately (1*2 = 5 ≠ 2*1 = 4).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_06_12",
        topic = "Cayley Table Identity, Inverse & S∞ Visual",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated schematic problem aligned with WAEC Binary Tables & GP",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.GP_CONVERGENCE_AND_CAYLEY,
        question =
          "Using the GP convergence plot AND the Cayley (*) table over S = {1, 2, 3} shown above, what is the identity element e AND the solution x to (1 * x) * 3 = 1?",
        options = listOf(
          "e = 2 and x = 1",
          "e = 1 and x = 3",
          "e = 2 and x = 3",
          "e = 3 and x = 2",
        ),
        correctIndex = 0,
        hint = "Find the row/column matching (1, 2, 3) unchanged for e, then peel * 3 backwards from 1!",
        stepByStepSolution =
          "Row 2 & Column 2 repeat (1, 2, 3) unchanged ⇒ e = 2. To satisfy (1 * x) * 3 = 1, Column 3 gives 3 * 3 = 1 so 1 * x = 3; Row 1 gives 1 * 1 = 3 ⇒ x = 1.",
        optionExplanations =
          listOf(
            "Correct! Both Row 2/Col 2 verify e = 2, and (1 * 1) * 3 = 3 * 3 = 1 checks cleanly!",
            "Incorrect — assumes e = 1 automatically without checking which row leaves (1, 2, 3) invariant.",
            "Incorrect — finds e = 2 correctly, but solves (1 * x) = 3 backwards (note 1 * 3 = 2 ≠ 3).",
            "Incorrect — picks e = 3 (Row 3 is (2, 3, 1), NOT (1, 2, 3)!).",
          ),
      ),
    )
}
