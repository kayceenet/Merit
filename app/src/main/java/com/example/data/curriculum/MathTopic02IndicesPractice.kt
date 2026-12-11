package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 02
 * (Fractions, Percentages, Indices, Logarithms & Surds).
 */
internal object MathTopic02IndicesPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Compound Mixed Fractions (BODMAS) & Percentage Error Audit",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "Simplify (2 1/2 − 1 1/3) ÷ (1/6 + 3/4) cleanly as a mixed fraction, then compute the percentage error if a technician records 2.45 m for an exact 2.50 m beam.",
        steps =
          listOf(
            "Step 1 — Convert mixed numbers inside the numerator bracket: 2 1/2 = 5/2 and 1 1/3 = 4/3 → 5/2 − 4/3 = (15 − 8)/6 = 7/6.",
            "Step 2 — Combine the denominator bracket using LCM 12: 1/6 + 3/4 = 2/12 + 9/12 = 11/12.",
            "Step 3 — Divide numerator by denominator (multiply by reciprocal): (7/6) × (12/11) = 14/11 = 1 3/11.",
            "Step 4 — Percentage error against TRUE beam length 2.50 m: |2.45 − 2.50| / 2.50 × 100% = (0.05 / 2.50) × 100% = 2.0%.",
          ),
        finalAnswer = "1 3/11  |  2.0% Error",
        examinerTrap =
          "Never cancel across '+' or '−', and ALWAYS divide Percentage Error by the TRUE value (2.50), never the faulty measured reading (2.45).",
      ),
      WorkedExample(
        title = "Reverse Nigerian VAT (7.5%) & Two-Year Reducing-Balance Depreciation",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "A supermarket buys a POS thermal terminal for ₦129,000 inclusive of 7.5% Nigerian VAT. Find (a) the original pre-VAT price, and (b) its depreciated book value after 2 years at 20% annual reducing-balance depreciation.",
        steps =
          listOf(
            "Step 1 (a) — VAT-inclusive total represents 100% + 7.5% = 107.5% = 1.075 of the pre-VAT price P₀.",
            "Step 2 (a) — Divide cleanly: P₀ = 129,000 ÷ 1.075 = ₦120,000 (verify: 120,000 + 7.5% × 120,000 = 120,000 + 9,000 = ₦129,000).",
            "Step 3 (b) — Apply reducing-balance depreciation formula V = P₀(1 − r/100)ⁿ with P₀ = ₦120,000, r = 20%, n = 2:",
            "Step 4 (b) — V = 120,000 × (1 − 0.20)² = 120,000 × 0.80² = 120,000 × 0.64 = ₦76,800.",
          ),
        finalAnswer = "(a) ₦120,000 pre-VAT   |   (b) ₦76,800 depreciated value",
        examinerTrap =
          "Computing 7.5% of ₦129,000 gives a wrong deduction; and reducing-balance depreciation multiplies 0.80² = 0.64 rather than subtracting a flat 40%.",
      ),
      WorkedExample(
        title = "Negative Fractional Indices & Disguised Exponential Quadratic",
        examSource = "JAMB UTME-Style Synthesis Problem",
        problemStatement =
          "(a) Evaluate (64 / 27)^(−2/3) ÷ (2/3)⁻² without a calculator. (b) Solve 3^(2x+1) − 28(3^x) + 9 = 0 for all real x.",
        steps =
          listOf(
            "Step 1 (a) — Flip both negative exponents: (64/27)^(−2/3) = (27/64)^(2/3) = (³√(27/64))² = (3/4)² = 9/16; and (2/3)⁻² = (3/2)² = 9/4.",
            "Step 2 (a) — Divide: (9/16) ÷ (9/4) = (9/16) × (4/9) = 1/4.",
            "Step 3 (b) — Peel 3¹ off 3^(2x+1): 3 · (3^x)² − 28(3^x) + 9 = 0. Let u = 3^x (u > 0): 3u² − 28u + 9 = 0.",
            "Step 4 (b) — Factor (3u − 1)(u − 9) = 0 ⇒ u = 1/3 = 3⁻¹ (so x = −1) or u = 9 = 3² (so x = 2).",
          ),
        finalAnswer = "(a) 1/4   |   (b) x = −1 or x = 2",
        examinerTrap =
          "Do NOT turn 3^(2x+1) into (3u)²; only the 2x part squares u, while '+1' drops out in front as a single factor of 3!",
      ),
      WorkedExample(
        title = "Table-Free Logarithm Bar Evaluation & Extraneous Root Screening",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Given log₁₀ 2 = 0.3010 and log₁₀ 3 = 0.4771, evaluate log₁₀(0.072) without tables (give bar & decimal forms). (b) Solve log₅(2x + 3) − log₅(x − 1) = 1.",
        steps =
          listOf(
            "Step 1 (a) — Factorize: 0.072 = 72 × 10⁻³ = 2³ × 3² × 10⁻³.",
            "Step 2 (a) — Apply log laws: 3 log₁₀ 2 + 2 log₁₀ 3 − 3 = 3(0.3010) + 2(0.4771) − 3 = 0.9030 + 0.9542 − 3 = 1.8572 − 3.",
            "Step 3 (a) — Rewrite 1.8572 − 3 = −2 + 0.8572 = 2̄.8572 (bar notation) = −1.1428 (single signed decimal).",
            "Step 4 (b) — Quotient law: log₅[(2x + 3)/(x − 1)] = 1 ⇒ (2x + 3)/(x − 1) = 5¹ = 5 ⇒ 2x + 3 = 5x − 5 ⇒ 3x = 8 ⇒ x = 8/3. Check domain: 8/3 − 1 = 5/3 > 0 (valid).",
          ),
        finalAnswer = "(a) 2̄.8572 (= −1.1428)   |   (b) x = 8/3",
        examinerTrap =
          "In WAEC bar notation, −2 + 0.8572 is 2̄.8572 (NOT −2.8572!); combining the negative −2 with positive +0.8572 yields −1.1428.",
      ),
      WorkedExample(
        title = "Rationalizing Binomial Surds & Collecting Radical Terms",
        examSource = "WAEC WASSCE / NECO SSCE-Style Worked Problem",
        problemStatement =
          "Simplify 5 / (√7 − √2) − (√28 + √8) and express the result in the form a√7 + b√2.",
        steps =
          listOf(
            "Step 1 — Multiply top & bottom of 5 / (√7 − √2) by conjugate (√7 + √2).",
            "Step 2 — Denominator = (√7)² − (√2)² = 7 − 2 = 5, cancelling the 5 cleanly to leave √7 + √2.",
            "Step 3 — Reduce the remaining mixed surds: √28 = √(4 × 7) = 2√7 and √8 = √(4 × 2) = 2√2.",
            "Step 4 — Subtract brackets carefully: (√7 + √2) − (2√7 + 2√2) = −√7 − √2 (so a = −1, b = −1).",
          ),
        finalAnswer = "−√7 − √2   (a = −1, b = −1)",
        examinerTrap =
          "Remember the minus sign outside (√28 + √8) distributes onto BOTH terms inside: −2√7 − 2√2!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Solve for x in log₁₀(x − 1) + log₁₀(x + 2) = 1, and evaluate (8 / 27)^(−2/3) cleanly without a calculator.",
      difficulty = "JAMB / WAEC Synthesis",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Combine the addition of logs into a product: log₁₀[(x − 1)(x + 2)] = 1, then convert to base-10 exponential form 10¹ = 10.",
          "Hint 2: Expand (x − 1)(x + 2) = 10 to obtain the quadratic x² + x − 12 = 0, factor it, and reject any root making (x − 1) ≤ 0.",
          "Hint 3: For (8/27)^(−2/3), flip first to (27/8)^(2/3), take cube roots cleanly to 3/2, then square.",
        ),
      expectedApproach =
        "Product log law → base-10 index conversion → quadratic factoring & positive-domain screening → flip + cube-root-first index evaluation.",
      completeSolution =
        "1. log₁₀[(x − 1)(x + 2)] = 1 ⇒ x² + x − 2 = 10 ⇒ x² + x − 12 = 0 ⇒ (x + 4)(x − 3) = 0. Since x = −4 yields negative arguments, only x = 3 is valid.\n" +
          "2. Flip negative exponent: (27/8)^(2/3) = (³√(27/8))² = (3/2)² = 9/4.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Nigerian Cooperative Loans, VAT Invoices & Reducing Asset Depreciation",
        industryDomain = "Banking, Retail & Accounting",
        narrative =
          "Lagos and Abuja businesses apply VAT (7.5%) and corporate fleet depreciation V = P(1 − r/100)ⁿ continuously, while microfinance thrift cooperatives ('ajo/esusu') model compound vs simple returns via A = P(1 + r/100)ⁿ.",
        examConnection =
          "Directly powers reverse-percentage VAT receipts, compound vs simple interest differences, and multi-year depreciation problems.",
      ),
      RealLifeScenario(
        title = "Acoustic Decibels, Generator Noise & Richter Earthquake Logarithms",
        industryDomain = "Acoustics & Geophysics",
        narrative =
          "Because physical sound intensities spanning a whisper to a 100 kVA diesel generator vary by a factor of a trillion, engineers compress ratios with Base-10 logarithms (dB = 10 log₁₀(I/I₀)), turning giant multiplications into manageable sums.",
        examConnection =
          "Demonstrates why log₁₀(10^k) = k and why multiplying intensity by 10 adds exactly +10 dB on a log scale.",
      ),
      RealLifeScenario(
        title = "Exact Truss Geometry & Golden-Ratio Structural Surds",
        industryDomain = "Civil & Structural Engineering",
        narrative =
          "45° and 60° steel roof trusses across Nigerian stadium and warehouse spans yield lengths involving √2 and √3. Keeping exact surd conjugates (rationalized denominators) prevents cumulative rounding errors during fabrication.",
        examConnection =
          "Connects surd simplification and binomial conjugate rationalization directly to exact Pythagorean ratios.",
      ),
      RealLifeScenario(
        title = "Chemistry pH Acid Scale & Radioactive Half-Life Exponentials",
        industryDomain = "Analytical Chemistry & Nuclear Medicine",
        narrative =
          "Water treatment labs measure acidity via pH = −log₁₀[H⁺] (meaning a 100× acid spike lowers pH by log₁₀(100) = 2 units), while hospital radiotherapy isotopes decay exponentially by N = N₀(1/2)^n.",
        examConnection =
          "Cross-disciplinary bridge uniting JAMB Mathematics indices/logs directly with Chemistry pH and Physics half-life.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "log_b(x + y) splits into log_b(x) + log_b(y), and log(x)/log(y) = log(x − y).",
        whyStudentsBelieveIt = "The distributive rule works over addition in ordinary algebra, so students expect log(...) to distribute identically.",
        correctUnderstanding = "Logarithms convert MULTIPLICATION inside into ADDITION outside: log_b(xy) = log_b x + log_b y, and log_b(x/y) = log_b x − log_b y. Sums log(x + y) and standalone quotients (log x)/(log y) NEVER split like that!",
        avoidanceRule = "Test instantly with x = 10, y = 10: log₁₀(20) ≈ 1.301 ≠ log₁₀ 10 + log₁₀ 10 = 2!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To reverse a 20% discount or 7.5% VAT from a final price, just add 20% or subtract 7.5% of that final price.",
        whyStudentsBelieveIt = "Students assume addition and subtraction of the same percentage rate undo each other symmetrically.",
        correctUnderstanding = "Percentage changes act on the STARTING amount, not the final amount! Reversing a +7.5% VAT markup requires dividing by 1.075; reversing a −20% discount requires dividing by 0.80.",
        avoidanceRule = "Write Final = Multiplier × Original first, then DIVIDE by the multiplier!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Negative exponents make numbers negative (e.g., 2⁻³ = −8), and (2 + √3)² = 2² + 3 = 7.",
        whyStudentsBelieveIt = "The minus sign looks like a negative prefix, and squaring binomials tempts students to square each piece alone.",
        correctUnderstanding = "A negative index flips a RECIPROCAL (2⁻³ = +1/8 > 0), and squaring a binomial (a + √b)² ALWAYS generates the middle cross-term 2a√b.",
        avoidanceRule = "Flip upside down for negative powers; draw FOIL arrows on EVERY binomial square!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Percentage Error divides |Error| by the student's measured reading, and every quadratic root of a log equation is valid.",
        whyStudentsBelieveIt = "Students divide by whichever number appears first in the sentence and box quadratic roots automatically.",
        correctUnderstanding = "Percentage Error ALWAYS divides by the TRUE/EXACT value, and every candidate solution to a log equation MUST keep every original log argument strictly > 0.",
        avoidanceRule = "Box the word TRUE before calculating % Error, and plug every log root back into the UNCOMBINED brackets!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Reverse-VAT Retail Audit, Compound Asset Ledger & Surd-Log Screening",
      format = "Applied Quantitative Finance & Symbolic Precision Audit",
      nigerianScenario =
        "You are auditing receipts and equipment spreadsheets for an Abuja electronics distributor: stripping 7.5% VAT from POS totals, rationalizing exact diagonal brace lengths in surd form, and screening logarithmic growth solvers against invalid negative roots.",
      stages =
        listOf(
          "Evaluate negative fractional index factors accurately without calculator rounding.",
          "Rationalize exact binomial surd dimensions via difference-of-squares conjugates.",
          "Solve logarithmic capacity equations and filter extraneous negative solutions strictly.",
        ),
      rubricCriteria =
        listOf(
          "Executes flip → root → power sequence cleanly on rational fractional exponents.",
          "Uses correct conjugate sign and cancels numerator against simplified integer denominator.",
          "Justifies domain rejection explicitly by substituting roots into uncombined log terms.",
        ),
      modelResponse =
        "Evaluating (16/81)^(−3/4) yields (81/16)^(3/4) = (3/2)³ = 27/8. Multiplying 4/(√5 − 1) by (√5 + 1) yields 4(√5 + 1)/(5 − 1) = √5 + 1. Solving log₂(x) + log₂(x − 2) = 3 yields x = 4 (x = −2 rejected cleanly since log₂(−2) is undefined).",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_02_1",
            criterionTitle = "Fractional Negative Exponent Order",
            prompt = "Evaluate (16/81)^(−3/4) cleanly without calculator.",
            options = listOf("8/27", "27/8", "−27/8", "4/9"),
            correctIndex = 1,
            feedback = "Flip for negative exponent to (81/16)^(3/4); fourth root gives 3/2, cubed gives (3/2)³ = 27/8.",
          ),
          ProjectVerificationTask(
            id = "vp_math_02_2",
            criterionTitle = "Conjugate Surd Rationalization",
            prompt = "Rationalize 4 / (√5 − 1).",
            options = listOf("√5 + 1", "√5 − 1", "2(√5 + 1)", "(√5 + 1)/4"),
            correctIndex = 0,
            feedback = "Multiply top and bottom by (√5 + 1): 4(√5 + 1) / (5 − 1) = √5 + 1.",
          ),
          ProjectVerificationTask(
            id = "vp_math_02_3",
            criterionTitle = "Logarithm Domain Screening",
            prompt = "Solving log₂(x) + log₂(x − 2) = 3 yields algebraic roots x = 4 and x = −2. Which root is valid?",
            options = listOf(
              "Both 4 and −2",
              "Only x = 4 (x = −2 violates positive log domain)",
              "Only x = −2",
              "Neither root",
            ),
            correctIndex = 1,
            feedback = "Logarithms require strictly positive arguments: substituting x = −2 into log₂(x) is undefined.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Flip → Root → Power for a^(−p/q); Logs ARE exponents (mult → add, div → sub); Conj (a − √b)(a + √b) = a² − b; %Error ÷ TRUE value.",
      symbolLegend =
        listOf(
          "a^0 = 1 (a ≠ 0), a^(−n) = 1/a^n",
          "a^(p/q) = (q√a)^p (root FIRST)",
          "log_b(1) = 0, log_b(b) = 1",
          "log₁₀ 5 = 1 − log₁₀ 2 = 0.6990",
          "log_a(x) = log_c(x) / log_c(a)",
          "% Error = |E| / |True| × 100%",
          "Reverse Price = Final / (1 ± r/100)",
          "V = P(1 ± r/100)ⁿ",
        ),
      commonTraps =
        listOf(
          "Splitting log(A + B) or equating (log A)/(log B) to log(A − B)",
          "Keeping negative/zero roots after combining log terms",
          "Dividing % Error by measured length instead of TRUE length",
          "Dropping 2a√b when squaring (a + √b)² or subtracting VAT directly",
        ),
      memoryAid =
        "Logs Turn Mult into Add; Flip–Root–Power Tames Negative Fractional Indices!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_02_1",
        topic = "Fractional & Negative Indices",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.3 (Indices)",
        cognitiveLevel = "Application",
        question = "Evaluate (27 / 8)^(−2/3).",
        options = listOf("4 / 9", "9 / 4", "−9 / 4", "2 / 3"),
        correctIndex = 0,
        hint = "A negative power flips the fraction upside down to (8 / 27)^(2/3) before taking the cube root.",
        stepByStepSolution =
          "Flip for the negative sign: (8 / 27)^(2/3). Take the cube root first: ³√(8/27) = 2/3. Square the result: (2/3)² = 4/9.",
        optionExplanations =
          listOf(
            "Correct! Flipping gives (8/27)^(2/3); cube root is 2/3, and squaring gives 4/9.",
            "Incorrect — 9/4 omits the reciprocal flip caused by the negative exponent −2/3.",
            "Incorrect — −9/4 introduces a false negative answer sign instead of a reciprocal.",
            "Incorrect — 2/3 stops after taking the cube root and forgets to square (numerator power 2).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_2",
        topic = "Table-Free Logarithms",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Logarithms Without Tables)",
        cognitiveLevel = "Application",
        question = "If log₁₀ 2 = 0.3010 and log₁₀ 3 = 0.4771, evaluate log₁₀ 18 without tables.",
        options = listOf("0.7781", "1.2552", "1.0791", "1.4313"),
        correctIndex = 1,
        hint = "Factorize 18 into prime powers 2 × 3² so log₁₀ 18 = log₁₀ 2 + 2 log₁₀ 3.",
        stepByStepSolution =
          "18 = 2 × 3² ⇒ log₁₀ 18 = log₁₀ 2 + 2 log₁₀ 3 = 0.3010 + 2(0.4771) = 0.3010 + 0.9542 = 1.2552.",
        optionExplanations =
          listOf(
            "Incorrect — 0.7781 equals log₁₀ 2 + log₁₀ 3 = log₁₀ 6, using power 1 instead of 3².",
            "Correct! Prime-factoring 18 = 2 × 3² yields log₁₀ 2 + 2 log₁₀ 3 = 0.3010 + 0.9542 = 1.2552.",
            "Incorrect — 1.0791 computes 2 log₁₀ 2 + log₁₀ 3 = log₁₀ 12 instead of log₁₀ 18.",
            "Incorrect — 1.4313 computes 3 log₁₀ 3 = log₁₀ 27 instead of 2 × 3².",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_3",
        topic = "Surd Reduction & Combination",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.5 (Surds)",
        cognitiveLevel = "Comprehension",
        question = "Simplify √75 + √27 − √48.",
        options = listOf("4√3", "6√3", "2√3", "8√3"),
        correctIndex = 0,
        hint = "Factor the largest perfect square out of each term so every surd reduces to a multiple of √3.",
        stepByStepSolution =
          "√75 = √(25×3) = 5√3; √27 = √(9×3) = 3√3; √48 = √(16×3) = 4√3. Combine coefficients: (5 + 3 − 4)√3 = 4√3.",
        optionExplanations =
          listOf(
            "Correct! 5√3 + 3√3 − 4√3 combines cleanly to 4√3.",
            "Incorrect — 6√3 uses 2√3 instead of 4√3 for √48.",
            "Incorrect — 2√3 subtracts 5 − 3 − 4 or mis-reduces √75.",
            "Incorrect — 8√3 adds all coefficients (5 + 3) and drops the minus sign before √48.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_4",
        topic = "Reverse Percentage Profit",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Commercial Percentages)",
        cognitiveLevel = "Application",
        question = "A trader sells a radio for ₦14,400, making a 20% profit on the cost price. Find the cost price.",
        options = listOf("₦11,520", "₦12,000", "₦12,400", "₦13,000"),
        correctIndex = 1,
        hint = "Selling Price equals 120% (1.20) of the Cost Price; divide rather than taking 20% of ₦14,400.",
        stepByStepSolution =
          "1.20 × CP = ₦14,400 ⇒ CP = 14,400 ÷ 1.20 = ₦12,000 (check: 20% of 12,000 = 2,400; 12,000 + 2,400 = ₦14,400).",
        optionExplanations =
          listOf(
            "Incorrect — ₦11,520 mistakenly deducts 20% of the SELLING price (0.80 × 14,400) instead of dividing by 1.20.",
            "Correct! Selling at 20% profit means SP = 1.20 × CP, so CP = 14,400 ÷ 1.20 = ₦12,000.",
            "Incorrect — ₦12,400 arises from arithmetic misdivision when dividing 14,400 by 1.2.",
            "Incorrect — ₦13,000 checks out to only ~10.8% markup rather than 20%.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_5",
        topic = "Logarithm Equation & Domain Screening",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.4 (Logarithm Equations)",
        cognitiveLevel = "Application",
        question = "Solve for real x: log₃(x + 1) + log₃(x − 1) = 1.",
        options = listOf("x = 2", "x = 3", "x = ±2", "x = 4"),
        correctIndex = 0,
        hint = "Combine into log₃(x² − 1) = 1, convert to 3¹, then check BOTH roots inside log₃(x − 1).",
        stepByStepSolution =
          "log₃[(x + 1)(x − 1)] = 1 ⇒ x² − 1 = 3¹ = 3 ⇒ x² = 4 ⇒ x = 2 or x = −2. Since x = −2 makes (x − 1) = −3 ≤ 0, only x = 2 is valid.",
        optionExplanations =
          listOf(
            "Correct! x² = 4 gives ±2, and domain screening x > 1 selects uniquely x = 2 (log₃ 3 + log₃ 1 = 1 + 0 = 1).",
            "Incorrect — x = 3 yields log₃(4) + log₃(2) = log₃(8) ≠ 1.",
            "Incorrect — includes extraneous root x = −2, which leaves log₃(−3) undefined.",
            "Incorrect — x = 4 fails to match (x + 1)(x − 1) = 3.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_6",
        topic = "Conjugate Surd Rationalization",
        examType = "NECO",
        year = 2021,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. A (Surd Rationalization)",
        cognitiveLevel = "Application",
        question = "Simplify (√3 + √2) / (√3 − √2).",
        options = listOf("5 + 2√6", "5 − 2√6", "1 + 2√6", "5 + √6"),
        correctIndex = 0,
        hint = "Multiply numerator and denominator by the conjugate (√3 + √2).",
        stepByStepSolution =
          "Numerator = (√3 + √2)² = 3 + 2√6 + 2 = 5 + 2√6. Denominator = (√3)² − (√2)² = 3 − 2 = 1. Result = 5 + 2√6.",
        optionExplanations =
          listOf(
            "Correct! Squaring (√3 + √2) gives 3 + 2 + 2√6 = 5 + 2√6 over denominator 3 − 2 = 1.",
            "Incorrect — 5 − 2√6 multiplies the numerator by the WRONG sign (√3 − √2) instead of the conjugate (√3 + √2).",
            "Incorrect — 1 + 2√6 subtracts 3 − 2 = 1 in the numerator instead of adding 3 + 2 = 5.",
            "Incorrect — 5 + √6 forgets the factor of 2 in the binomial middle term 2(√3)(√2).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_7",
        topic = "Percentage Error Analysis",
        examType = "WAEC",
        year = 2020,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Measurement & Approximations)",
        cognitiveLevel = "Comprehension",
        question = "A carpenter cuts a plank 1.96 m long instead of the exact 2.00 m blueprint specification. Calculate the percentage error.",
        options = listOf("2.0%", "2.04%", "4.0%", "0.04%"),
        correctIndex = 0,
        hint = "Always divide absolute error |1.96 − 2.00| by the EXACT blueprint length 2.00 m.",
        stepByStepSolution =
          "% Error = (|1.96 − 2.00| / 2.00) × 100% = (0.04 / 2.00) × 100% = 2.0%.",
        optionExplanations =
          listOf(
            "Correct! Dividing absolute error 0.04 m by TRUE blueprint length 2.00 m gives (0.04 / 2.00) × 100% = 2.0%.",
            "Incorrect — 2.04% divides by the faulty cut length 1.96 m instead of the true 2.00 m specification.",
            "Incorrect — 4.0% fails to divide 0.04 × 100 by the true length 2.00.",
            "Incorrect — 0.04 is the raw length error in metres before converting to percentage of 2.00 m.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_8",
        topic = "Exponential & Logarithmic Inverse Curves",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated diagram question aligned with JAMB Sec. 1.3–1.4 (Inverse Index/Log Functions)",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.EXPONENTIAL_LOG_INVERSE_GRAPH,
        question =
          "In the diagram showing y = 2^x reflected across y = x onto y = log₂(x), point P(3, a) lies on y = 2^x and Q(b, −2) lies on y = log₂(x). Determine (a, b).",
        options = listOf("(8, 0.25)", "(6, 0.25)", "(8, −4)", "(9, 0.50)"),
        correctIndex = 0,
        hint = "Evaluate a = 2³ for P, and rewrite log₂(b) = −2 as b = 2⁻² for Q.",
        stepByStepSolution =
          "At x = 3 on y = 2^x, a = 2³ = 8. At y = −2 on y = log₂(x), log₂(b) = −2 ⇒ b = 2⁻² = 1/4 = 0.25. Thus (a, b) = (8, 0.25).",
        optionExplanations =
          listOf(
            "Correct! 2³ = 8 gives a = 8, and 2⁻² = 1/4 = 0.25 gives b = 0.25 (notice x > 0 always on log₂).",
            "Incorrect — 6 comes from multiplying 2 × 3 instead of raising 2³ = 8.",
            "Incorrect — −4 treats negative index 2⁻² as negative multiplication −(2×2) instead of reciprocal 1/4.",
            "Incorrect — miscomputes both 3² = 9 instead of 2³ = 8 and 2⁻¹ = 0.50 instead of 2⁻².",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_9",
        topic = "Disguised Exponential Quadratic",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated synthesis question aligned with JAMB Sec. 1.3 (Exponential Equations)",
        cognitiveLevel = "Analysis",
        question = "Find the SUM of the real solutions of 2^(2x) − 6(2^x) + 8 = 0.",
        options = listOf("3", "6", "2", "8"),
        correctIndex = 0,
        hint = "Let u = 2^x, factor u² − 6u + 8 = 0 to find u₁ and u₂, then solve for x₁ and x₂ before adding!",
        stepByStepSolution =
          "Let u = 2^x: u² − 6u + 8 = 0 ⇒ (u − 2)(u − 4) = 0 ⇒ 2^x = 2 (x₁ = 1) or 2^x = 4 (x₂ = 2). Sum = x₁ + x₂ = 1 + 2 = 3.",
        optionExplanations =
          listOf(
            "Correct! Roots are x = 1 (2¹ = 2) and x = 2 (2² = 4), summing to 1 + 2 = 3.",
            "Incorrect — 6 is the sum u₁ + u₂ = 2 + 4 = 6 of the u-roots, NOT the x-roots!",
            "Incorrect — 2 gives only the larger root x₂ instead of adding x₁ + x₂ = 3.",
            "Incorrect — 8 is the product u₁u₂, not x₁ + x₂.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_10",
        topic = "Reducing-Balance Depreciation",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Compound Depreciation)",
        cognitiveLevel = "Application",
        question = "A clinic generator purchased for ₦500,000 depreciates at 10% per annum on reducing balance. What is its value after 2 years?",
        options = listOf("₦400,000", "₦405,000", "₦450,000", "₦605,000"),
        correctIndex = 1,
        hint = "Apply V = P(1 − r/100)² = 500,000 × (0.90)².",
        stepByStepSolution =
          "V = 500,000 × (1 − 0.10)² = 500,000 × 0.81 = ₦405,000.",
        optionExplanations =
          listOf(
            "Incorrect — ₦400,000 subtracts a flat 20% (₦100,000), ignoring that Year 2's 10% applies to ₦450,000 (₦45,000 off, not ₦50,000).",
            "Correct! Reducing-balance formula gives 500,000 × 0.90² = 500,000 × 0.81 = ₦405,000.",
            "Incorrect — ₦450,000 computes depreciation for only 1 year instead of 2 years.",
            "Incorrect — ₦605,000 adds +10% compound interest upward instead of depreciating downward.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_11",
        topic = "Change of Base & Power Scaling",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.4 (Change of Log Base)",
        cognitiveLevel = "Application",
        question = "Without tables, evaluate log₄(32) − log₁₆(4).",
        options = listOf("2", "3", "1.5", "4"),
        correctIndex = 0,
        hint = "Rewrite every base and argument in Base 2: log_(2²)(2⁵) − log_(2⁴)(2²).",
        stepByStepSolution =
          "4^a = 32 ⇒ 2^(2a) = 2⁵ ⇒ a = 5/2. Similarly, 16^b = 4 ⇒ 2^(4b) = 2² ⇒ b = 2/4 = 1/2. Difference = 5/2 − 1/2 = 4/2 = 2.",
        optionExplanations =
          listOf(
            "Correct! log₄(32) = 5/2 and log₁₆(4) = 1/2; subtracting gives 5/2 − 1/2 = 2.",
            "Incorrect — 3 adds 5/2 + 1/2 instead of subtracting.",
            "Incorrect — 1.5 mis-evaluates log₁₆(4) = 1 instead of 1/2.",
            "Incorrect — 4 confuses log₄(32) with 32/8.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_02_12",
        topic = "Mixed Surd Rationalization Synthesis",
        examType = "WAEC",
        year = 2019,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Surd Simplification)",
        cognitiveLevel = "Analysis",
        question = "Simplify (6 / (√7 − 2)) − √63.",
        options = listOf("4 − √7", "4 + √7", "12 − √7", "4 − 5√7"),
        correctIndex = 0,
        hint = "Rationalize 6 / (√7 − 2) using conjugate (√7 + 2), and simplify √63 = √(9 × 7).",
        stepByStepSolution =
          "First term: 6(√7 + 2) / ((√7)² − 2²) = 6(√7 + 2) / (7 − 4) = 2(√7 + 2) = 2√7 + 4. Also √63 = 3√7. Subtract: 4 + 2√7 − 3√7 = 4 − √7.",
        optionExplanations =
          listOf(
            "Correct! (2√7 + 4) − 3√7 simplifies cleanly to 4 − √7.",
            "Incorrect — 4 + √7 misses the sign when combining +2√7 − 3√7 = −√7.",
            "Incorrect — 12 − √7 multiplies 6 × 2 = 12 in the numerator but forgets to divide by denominator 7 − 4 = 3.",
            "Incorrect — 4 − 5√7 adds 2√7 and 3√7 with a minus sign instead of computing (+2 − 3)√7 = −√7.",
          ),
      ),
    )
}
