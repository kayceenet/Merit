package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 05
 * (Quadratics, Sum/Product of Roots & Polynomial Theorems).
 */
internal object MathTopic05QuadraticsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Completing the Square, Vertex Minimum & Non-Monic Roots",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Express y = 2x² − 12x + 11 in the completed-square form a(x − h)² + k, stating its minimum value and axis of symmetry. (b) Solve 6x² − 7x − 3 = 0 completely.",
        steps =
          listOf(
            "Step 1 (a) — Factor a = 2 from x-terms ONLY: y = 2(x² − 6x) + 11.",
            "Step 2 (a) — Half of −6 is −3; add and subtract (−3)² = 9 INSIDE the bracket: y = 2[(x − 3)² − 9] + 11 = 2(x − 3)² − 18 + 11 = 2(x − 3)² − 7.",
            "Step 3 (a) — Minimum value is k = −7 occurring along symmetry axis x = 3.",
            "Step 4 (b) — Split middle term for ac = −18 (−9x + 2x = −7x): 6x² − 9x + 2x − 3 = 3x(2x − 3) + 1(2x − 3) = (3x + 1)(2x − 3) = 0 ⇒ x = −1/3 or 3/2.",
          ),
        finalAnswer = "(a) 2(x − 3)² − 7, min = −7 at x = 3   |   (b) x = −1/3, 3/2",
        examinerTrap =
          "Forgetting to multiply −9 by outer leading coefficient 2 when expanding 2[(x − 3)² − 9] (getting −9 + 11 = +2 instead of −18 + 11 = −7)!",
      ),
      WorkedExample(
        title = "Discriminant Tangent Line & Equal-Roots Parameter",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) Find BOTH values of k such that x² − kx + 9 = 0 has equal real roots. (b) Determine k for which the straight line y = 3x + k is strictly tangent to the curve y = x² + x + 5.",
        steps =
          listOf(
            "Step 1 (a) — Equal roots require Δ = b² − 4ac = 0 ⇒ (−k)² − 4(1)(9) = 0.",
            "Step 2 (a) — k² = 36 ⇒ k = +6 or k = −6 (±6).",
            "Step 3 (b) — Equate line and curve to locate intersections: x² + x + 5 = 3x + k ⇒ x² − 2x + (5 − k) = 0.",
            "Step 4 (b) — Tangency means one repeated intersection (Δ = 0): (−2)² − 4(1)(5 − k) = 0 ⇒ 4 − 20 + 4k = 0 ⇒ 4k = 16 ⇒ k = 4.",
          ),
        finalAnswer = "(a) k = ±6   |   (b) k = 4",
        examinerTrap =
          "Reporting only k = +6 from k² = 36 — both +6 and −6 produce repeated tangent roots (x − 3)² = 0 and (x + 3)² = 0!",
      ),
      WorkedExample(
        title = "Vieta Identities Without Solving Radicals (α² + β², α³ + β³, New Equations)",
        examSource = "JAMB / WAEC-Style Algebra Problem",
        problemStatement =
          "Given α and β are roots of 2x² − 6x + 5 = 0, compute (a) α² + β², (b) 1/α + 1/β, and (c) form a new integer-coefficient quadratic equation whose roots are (2α) and (2β).",
        steps =
          listOf(
            "Step 1 — Read coefficients carefully (a = 2, b = −6, c = 5): Sum α + β = −(−6)/2 = 3; Product αβ = 5/2.",
            "Step 2 (a) — α² + β² = (α + β)² − 2αβ = 3² − 2(5/2) = 9 − 5 = 4.",
            "Step 3 (b) — Combine over common denominator: 1/α + 1/β = (α + β)/(αβ) = 3 ÷ (5/2) = 6/5.",
            "Step 4 (c) — New Sum = 2(α + β) = 2(3) = 6; New Product = (2α)(2β) = 4αβ = 4(5/2) = 10 ⇒ x² − 6x + 10 = 0.",
          ),
        finalAnswer = "(a) 4   |   (b) 6/5   |   (c) x² − 6x + 10 = 0",
        examinerTrap =
          "Dividing by leading a = 2 is mandatory! Using α + β = 6 and αβ = 5 instead of 3 and 5/2 ruins every sub-question.",
      ),
      WorkedExample(
        title = "Factor Theorem Constants & Full Cubic Factorization",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "When P(x) = x³ + ax² + bx − 6 is divided by (x − 1), it leaves zero remainder, while dividing by (x + 2) leaves remainder −12. (a) Find constants a and b, and (b) factorize P(x) completely over real polynomials.",
        steps =
          listOf(
            "Step 1 (a) — Factor (x − 1) ⇒ P(1) = 0: 1 + a + b − 6 = 0 ⇒ a + b = 5 ...(1).",
            "Step 2 (a) — Remainder −12 from (x + 2) ⇒ P(−2) = −12: (−8) + 4a − 2b − 6 = −12 ⇒ 4a − 2b = 2 ⇒ 2a − b = 1 ...(2).",
            "Step 3 (a) — Add equations (1) and (2): 3a = 6 ⇒ a = 2, so b = 3 ⇒ P(x) = x³ + 2x² + 3x − 6.",
            "Step 4 (b) — Divide P(x) by known factor (x − 1) via synthetic division or coefficient matching: P(x) = (x − 1)(x² + 3x + 6). Checking discriminant Δ = 3² − 4(1)(6) = −15 < 0 confirms x² + 3x + 6 has no real roots, so (x − 1)(x² + 3x + 6) is completely factored over ℝ.",
          ),
        finalAnswer = "a = 2, b = 3   |   P(x) = (x − 1)(x² + 3x + 6)",
        examinerTrap =
          "Don't panic if Step 4's quadratic factor Q(x) has Δ = b² − 4ac < 0 — stop cleanly at (x − 1)(x² + 3x + 6) without forcing imaginary roots!",
      ),
      WorkedExample(
        title = "Graphical Quadratic Line Substitution & Mixed Circle–Line Intersection",
        examSource = "WAEC Paper 2 Graphical Algebra Synthesis",
        problemStatement =
          "(a) Suppose y = 2x² − 3x − 5 is already plotted on graph paper. What straight line y = mx + c must be superimposed on the SAME axes to solve 2x² − 5x − 2 = 0? (b) Solve algebraically: y = x + 1 and x² + y² = 25.",
        steps =
          listOf(
            "Step 1 (a) — Subtract the target equation (2x² − 5x − 2 = 0) from the plotted curve (y = 2x² − 3x − 5): y − 0 = (2x² − 2x²) + (−3x + 5x) + (−5 + 2) ⇒ y = 2x − 3.",
            "Step 2 (a) — Check equivalence: 2x² − 3x − 5 = 2x − 3 rearranges directly to 2x² − 5x − 2 = 0!",
            "Step 3 (b) — Substitute linear y = x + 1 into circle equation: x² + (x + 1)² = 25 ⇒ 2x² + 2x + 1 = 25 ⇒ 2x² + 2x − 24 = 0 ⇒ x² + x − 12 = 0.",
            "Step 4 (b) — Factor: (x + 4)(x − 3) = 0 ⇒ x = −4 (y = −3) and x = 3 (y = 4) → intersections (−4, −3) and (3, 4).",
          ),
        finalAnswer = "(a) Draw y = 2x − 3   |   (b) (−4, −3) and (3, 4)",
        examinerTrap =
          "Always rearrange the target equation so its x² coefficient matches the plotted curve BEFORE subtracting — and pair every x root with its exact y coordinate!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Let α and β be the roots of 2x² − 8x + 5 = 0, and let P(x) = x³ − 4x² + x + k leave remainder 12 when divided by (x − 3). Determine (1) α² + β², (2) the value of constant k, and (3) the quadratic equation whose roots are (α − 1) and (β − 1).",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: First read α + β = −(−8)/2 = 4 and αβ = 5/2. Then plug into (α + β)² − 2αβ.",
          "Hint 2: For Remainder Theorem on (x − 3), compute P(3) = 3³ − 4(3²) + 3 + k = 12.",
          "Hint 3: For new roots (α − 1, β − 1), New Sum = (α + β) − 2 = 2 and New Product = αβ − (α + β) + 1 = 5/2 − 4 + 1 = −1/2; clear denominator 2 cleanly!",
        ),
      expectedApproach =
        "Extract Vieta sum & product → evaluate symmetric square α² + β² → equate P(3) = 12 → construct transformed quadratic clearing fractional coefficients.",
      completeSolution =
        "1. α + β = 4, αβ = 5/2 ⇒ α² + β² = 16 − 5 = 11.\n" +
          "2. P(3) = 27 − 36 + 3 + k = −6 + k = 12 ⇒ k = 18.\n" +
          "3. New Sum = 2, New Product = −1/2 ⇒ x² − 2x − 1/2 = 0 ⇒ 2x² − 4x − 1 = 0.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Revenue & Ticket-Price Optimization in Nigerian Event Venues",
        industryDomain = "Business Economics & Pricing Analytics",
        narrative =
          "At National Theatre or Lekki concert venues, cutting price brings more buyers while charging too low cuts margin: revenue R(p) = −ap² + bp forms a downward parabola whose vertex p = b/(2a) pinpoints maximum profit.",
        examConnection = "Directly mirrors WAEC completing-the-square maximum/minimum value problems.",
      ),
      RealLifeScenario(
        title = "Parabolic Suspension Cables & Bridge Arch Clearances",
        industryDomain = "Civil Engineering (Lekki-Ikoyi & Niger Bridge)",
        narrative =
          "Bridge arch cables follow quadratic profiles y = a(x − h)² + k. Engineers check discriminant Δ = b² − 4ac against clearance lines y = mx + c to verify whether tall river vessels clear the arch without touching (Δ < 0!).",
        examConnection = "Models curve–line tangency (Δ = 0) and non-intersection safety margins (Δ < 0).",
      ),
      RealLifeScenario(
        title = "Projectile Ballistics & Vertical Throw Time-of-Flight",
        industryDomain = "Sports Science & Defense Ballistics",
        narrative =
          "Height h(t) = ut − ½gt² forms a quadratic in time t: solving two roots returns launch and landing instants, while its axis of symmetry t = u/g locates exact peak altitude in half a glance.",
        examConnection = "Unifies Physics kinematics SUVAT quadratics with Vieta sum of roots t₁ + t₂ = 2u/g!",
      ),
      RealLifeScenario(
        title = "Polynomial Error-Detection Checksums (CRC & Reed-Solomon)",
        industryDomain = "FinTech Payments & Digital Banking",
        narrative =
          "Every ATM PIN verification and QR payment stream uses polynomial division remainders P(x) mod G(x): Remainder Theorem tests P(a) = 0 to prove a transmitted packet suffered zero bit corruption.",
        examConnection = "Exact computational partner to Factor Theorem P(a) = 0 and remainder testing P(q/p).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "In ax² + bx + c = 0, α + β = −b and αβ = c (forgetting to divide by leading coefficient a), and α² + β² equals (α + β)².",
        whyStudentsBelieveIt = "Most starter textbook drills use monic x² + bx + c = 0 (where a = 1), hiding the division by a, and students distribute exponents across sums wrongly.",
        correctUnderstanding = "ALWAYS divide by leading coefficient a: α + β = −b/a and αβ = c/a. Always expand (α + β)² = α² + 2αβ + β², so α² + β² = (α + β)² − 2αβ!",
        avoidanceRule = "Circle the leading x² coefficient 'a' FIRST before writing α + β or αβ!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "If x² − kx + 9 = 0 has equal roots, then k = +6 only (dropping the minus root).",
        whyStudentsBelieveIt = "Habitually reading √36 as just +6 instead of solving the algebraic equation k² = 36.",
        correctUnderstanding = "Square roots of variables yield TWO algebraic solutions: k² = 36 gives k = ±6 (giving valid equations (x − 3)² = 0 and (x + 3)² = 0)!",
        avoidanceRule = "Whenever taking √(...) across an algebraic equation k² = N, immediately write ±√N unless positive k is explicitly specified!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When dividing P(x) by (x + 2), plug x = +2 into P(x); when dividing by (2x − 1), plug x = −1 or +1.",
        whyStudentsBelieveIt = "Memorizing the constant visible after x without setting the entire linear divisor equal to zero.",
        correctUnderstanding = "ALWAYS set the divisor equal to ZERO and solve for x: (x + 2) = 0 ⇒ plug x = −2; (2x − 1) = 0 ⇒ plug x = +1/2!",
        avoidanceRule = "Write 'divisor = 0 ⇒ x = ...' on the side before evaluating P(x)!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To solve 2x² − 5x − 2 = 0 from graph y = 2x² − 3x − 5, simply draw y = 2x² − 5x − 2.",
        whyStudentsBelieveIt = "Mistaking the straight line needed for graphical intersection with plotting an entire second parabola.",
        correctUnderstanding = "Subtracting (Target = 0) from (Plotted y = curve) cancels the 2x² term cleanly, leaving strictly a LINEAR straight line y = 2x − 3 to draw with a ruler!",
        avoidanceRule = "Always eliminate x² by subtracting Target Equation from Plotted Curve to expose y = mx + c!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Niger Bridge Clearance, Revenue Peak & Root Checksum Audit",
      format = "Applied Quadratic Optimization & Polynomial Verification Report",
      nigerianScenario =
        "You are auditing a parabolic arch clearance curve against shipping lane height lines (Δ = 0 tangent checks), optimizing venue profit without graphing software (Vieta identities), and running Factor/Remainder Theorem checksums on cubic engineering data.",
      stages =
        listOf(
          "Compute equal-root discriminant boundaries (k² − 4ac = 0) for structural arch tangent lines.",
          "Evaluate symmetric quadratic root sums (α² + β²) using Vieta ratios cleanly.",
          "Apply Remainder Theorem P(a) evaluations to verify cubic polynomial coefficients without long division.",
        ),
      rubricCriteria =
        listOf(
          "Divides correctly by leading a in α + β = −b/a and αβ = c/a.",
          "Applies ± signs accurately when solving k² = N unless restricted to positive parameters.",
          "Substitutes exact divisor zero x = q/p without sign reversals inside P(x).",
        ),
      modelResponse =
        "For 2x² − kx + 8 = 0 equal roots (positive k): k² = 64 ⇒ k = 8. For x² − 5x + 3 = 0: α² + β² = 25 − 6 = 19. Dividing x³ − 2x² + 4x − 5 by (x − 2) leaves P(2) = 8 − 8 + 8 − 5 = 3.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_05_1",
            criterionTitle = "Discriminant Equal-Root Condition",
            prompt = "For what positive k does 2x² − kx + 8 = 0 possess equal repeated roots?",
            options = listOf("4", "8", "16", "64"),
            correctIndex = 1,
            feedback = "Equal roots occur when Δ = b² − 4ac = (−k)² − 4(2)(8) = k² − 64 = 0 → k = 8.",
          ),
          ProjectVerificationTask(
            id = "vp_math_05_2",
            criterionTitle = "Symmetric Root Identity",
            prompt = "If α and β are roots of x² − 5x + 3 = 0, compute α² + β².",
            options = listOf("19", "22", "25", "31"),
            correctIndex = 0,
            feedback = "α + β = 5 and αβ = 3, so α² + β² = (α + β)² − 2αβ = 25 − 6 = 19.",
          ),
          ProjectVerificationTask(
            id = "vp_math_05_3",
            criterionTitle = "Remainder Theorem Application",
            prompt = "Find the remainder when P(x) = x³ − 2x² + 4x − 5 is divided by (x − 2).",
            options = listOf("−1", "3", "7", "11"),
            correctIndex = 1,
            feedback = "P(2) = 8 − 8 + 8 − 5 = 3.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Topic 05 toolkit: Δ = b² − 4ac (roots test), Vertex (h = −b/2a, k = P(h)), Vieta (α + β = −b/a, αβ = c/a), New eq x² − Sx + P = 0, Remainder P(q/p) for (px − q), and Linear Subtraction y = Curve − Target.",
      symbolLegend =
        listOf(
          "Δ = b² − 4ac   (>0 two real, =0 equal tangent, <0 none real)",
          "α + β = −b/a,   αβ = c/a   (ALWAYS divide by leading a!)",
          "α² + β² = (α + β)² − 2αβ,   (α − β)² = (α + β)² − 4αβ",
          "y = a(x − h)² + k   (Vertex (h, k), min if a > 0, max if a < 0)",
          "Remainder on P(x) ÷ (px − q) = P(q/p)   (Factor ⇔ Remainder = 0)",
          "Line for Graph Solve = (Plotted Curve) − (Equalized Target Equation)",
        ),
      commonTraps =
        listOf(
          "Dropping 'a' in α + β = −b/a or dropping minus sign on −b/a.",
          "Writing k = 6 instead of k = ±6 when solving k² = 36 unconstrained.",
          "Substituting +3 instead of −3 when divisor is (x + 3).",
          "Forgetting outer coefficient 'a' when pulling −h² out of a[(x − h)² − h²].",
        ),
      memoryAid =
        "DIVIDE by a, SUBTRACT 2αβ, SOLVE divisor = 0 for Remainder, and SUBTRACT equations to reveal your Graph Line!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_05_1",
        topic = "Equal Roots Condition",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.1 (Discriminant)",
        cognitiveLevel = "Application",
        question = "Find all real values of k such that x² − kx + 9 = 0 has equal roots.",
        options = listOf("±6", "±3", "9", "±18"),
        correctIndex = 0,
        hint = "Set discriminant b² − 4ac = 0 ⇒ k² − 36 = 0 and remember both + and − square roots.",
        stepByStepSolution = "(−k)² − 4(1)(9) = 0 ⇒ k² = 36 ⇒ k = +6 or −6 (±6).",
        optionExplanations =
          listOf(
            "Correct! k² = 36 admits both k = +6 ((x − 3)² = 0) and k = −6 ((x + 3)² = 0).",
            "Incorrect — 3 is √9 (the root value itself), not the linear coefficient k = 2×3.",
            "Incorrect — forgets to multiply 9 by 4 and take the square root.",
            "Incorrect — halves 36 to 18 instead of taking √36.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_2",
        topic = "Factor Theorem",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Factor Theorem)",
        cognitiveLevel = "Application",
        question = "If (x + 1) is an exact factor of P(x) = 2x³ + 3x² − ax + 4, find a.",
        options = listOf("−5", "5", "3", "−3"),
        correctIndex = 0,
        hint = "Set (x + 1) = 0 ⇒ x = −1, then solve P(−1) = 0 carefully tracking signs on odd powers and −a(−1).",
        stepByStepSolution =
          "P(−1) = 2(−1)³ + 3(−1)² − a(−1) + 4 = −2 + 3 + a + 4 = 5 + a = 0 ⇒ a = −5.",
        optionExplanations =
          listOf(
            "Correct! Watch −a(−1) = +a, giving −2 + 3 + a + 4 = 0 ⇒ a = −5!",
            "Incorrect — forgets that −a(−1) turns into +a (computing 5 − a = 0 ⇒ a = 5).",
            "Incorrect — substitutes x = +1 instead of x = −1.",
            "Incorrect — evaluates (−1)³ carelessly as +1.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_3",
        topic = "Constructing Equation from Roots",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.1 (Roots Construction)",
        cognitiveLevel = "Comprehension",
        question = "Form a quadratic equation whose roots are 3 and −4.",
        options = listOf("x² + x − 12 = 0", "x² − x − 12 = 0", "x² + x + 12 = 0", "x² − 7x + 12 = 0"),
        correctIndex = 0,
        hint = "Sum S = 3 + (−4) = −1 and Product P = (3)(−4) = −12; substitute into x² − Sx + P = 0.",
        stepByStepSolution =
          "x² − (−1)x + (−12) = x² + x − 12 = 0 (equivalently expand (x − 3)(x + 4) = 0).",
        optionExplanations =
          listOf(
            "Correct! Expanding (x − 3)(x + 4) = 0 directly produces x² + x − 12 = 0.",
            "Incorrect — swaps the linear sign (roots of x² − x − 12 = 0 are −3 and +4).",
            "Incorrect — reverses product sign on (3)(−4) = −12.",
            "Incorrect — treats both roots as positive (+3 and +4).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_4",
        topic = "Completed-Square Vertex",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Completing the Square)",
        cognitiveLevel = "Application",
        question = "Find the minimum value of y = x² − 6x + 11 and the value of x where it occurs.",
        options = listOf("Min = 2 at x = 3", "Min = 3 at x = 2", "Min = 11 at x = 0", "Min = −2 at x = 3"),
        correctIndex = 0,
        hint = "Complete the square: y = (x − 3)² − 9 + 11.",
        stepByStepSolution =
          "y = (x − 3)² + 2. Because (x − 3)² ≥ 0 always, minimum y = 2 occurs when x = 3.",
        optionExplanations =
          listOf(
            "Correct! y = (x − 3)² + 2 achieves lowest point (3, 2) where minimum y = 2 at x = 3.",
            "Incorrect — swaps the turning-point coordinates x = 3 and y = 2.",
            "Incorrect — reports the y-intercept (0, 11) instead of the vertex minimum.",
            "Incorrect — flips the subtraction −9 + 11 to −2.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_5",
        topic = "Non-Monic Remainder Theorem",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.1 (Remainder Theorem)",
        cognitiveLevel = "Application",
        question = "Find the remainder when 4x³ − 2x + 1 is divided by (2x − 1).",
        options = listOf("1/2", "1", "3/2", "0"),
        correctIndex = 0,
        hint = "Set 2x − 1 = 0 ⇒ x = 1/2, then compute P(1/2).",
        stepByStepSolution =
          "P(1/2) = 4(1/2)³ − 2(1/2) + 1 = 4(1/8) − 1 + 1 = 1/2.",
        optionExplanations =
          listOf(
            "Correct! Plugging x = 1/2 yields 4(1/8) − 1 + 1 = 1/2.",
            "Incorrect — forgets to cube 1/2 cleanly in 4(1/2)³ or drops −2(1/2) while keeping the constant +1.",
            "Incorrect — adds +1/2 + 1 cleanly while dropping −2(1/2).",
            "Incorrect — assumes (2x − 1) divides evenly without evaluating P(1/2).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_6",
        topic = "Reciprocal Vieta Sum",
        examType = "NECO",
        year = 2021,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (Roots of Quadratics)",
        cognitiveLevel = "Application",
        question = "If α and β are roots of 3x² + 9x − 2 = 0, compute 1/α + 1/β.",
        options = listOf("9/2", "−9/2", "3", "−2/9"),
        correctIndex = 0,
        hint = "Rewrite 1/α + 1/β = (α + β)/(αβ), dividing both −b and c by a = 3.",
        stepByStepSolution =
          "α + β = −9/3 = −3 and αβ = −2/3. Thus (1/α) + (1/β) = (−3) ÷ (−2/3) = +9/2.",
        optionExplanations =
          listOf(
            "Correct! Negative divided by negative becomes positive: (−3)/(−2/3) = +9/2.",
            "Incorrect — misses one of the minus signs inside α + β = −3 or αβ = −2/3.",
            "Incorrect — outputs only |α + β| = 3 without dividing by αβ.",
            "Incorrect — takes αβ / (α + β) upside down.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_7",
        topic = "Cubic Vieta Sum α³ + β³",
        examType = "JAMB",
        year = 2019,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.1 (Symmetric Identities)",
        cognitiveLevel = "Analysis",
        question = "If α and β are the roots of x² − 4x + 2 = 0, find the exact value of α³ + β³.",
        options = listOf("40", "64", "24", "48"),
        correctIndex = 0,
        hint = "Use α³ + β³ = (α + β)³ − 3αβ(α + β) with α + β = 4 and αβ = 2.",
        stepByStepSolution =
          "α + β = 4, αβ = 2 ⇒ α³ + β³ = 4³ − 3(2)(4) = 64 − 24 = 40.",
        optionExplanations =
          listOf(
            "Correct! Using (α + β)³ − 3αβ(α + β) = 64 − 24 gives 40 without ever expanding (2 ± √2)³!",
            "Incorrect — assumes α³ + β³ equals (α + β)³ = 4³ = 64 (missing middle −3αβ(α + β)).",
            "Incorrect — subtracts only 3αβ(α + β) = 24 as the answer itself.",
            "Incorrect — uses −2αβ(α + β) instead of −3αβ(α + β) (64 − 16 = 48).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_8",
        topic = "Equation With Shifted Roots",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Transformed Roots)",
        cognitiveLevel = "Analysis",
        question = "If α and β are roots of x² − 3x − 1 = 0, form the quadratic equation whose roots are (α + 2) and (β + 2).",
        options = listOf(
          "x² − 7x + 9 = 0",
          "x² − 7x + 3 = 0",
          "x² − 5x + 9 = 0",
          "x² + 7x + 9 = 0",
        ),
        correctIndex = 0,
        hint = "Compute New Sum = (α + β) + 4 and New Product = (α + 2)(β + 2) = αβ + 2(α + β) + 4.",
        stepByStepSolution =
          "α + β = 3, αβ = −1. New Sum = 3 + 4 = 7; New Prod = −1 + 2(3) + 4 = 9 ⇒ x² − 7x + 9 = 0.",
        optionExplanations =
          listOf(
            "Correct! Check via substitution x = u − 2: (u − 2)² − 3(u − 2) − 1 = u² − 7u + 9 = 0!",
            "Incorrect — computes New Product as αβ + 4 = −1 + 4 = 3, omitting the cross-term 2(α + β) = 6!",
            "Incorrect — adds only +2 to (α + β) instead of +2 + 2 = +4 for BOTH roots.",
            "Incorrect — gets +7x sign backwards in x² − (Sum)x + Prod = 0.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_9",
        topic = "Curve–Line Tangency Condition",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.1 (Curve-Line Intersection)",
        cognitiveLevel = "Analysis",
        question = "Find constant k so that the line y = 3x + k touches the parabola y = x² + x + 5 as a tangent.",
        options = listOf("k = 4", "k = 6", "k = −4", "k = 2"),
        correctIndex = 0,
        hint = "Equate x² + x + 5 = 3x + k to form a quadratic in x, then set discriminant Δ = 0.",
        stepByStepSolution =
          "x² − 2x + (5 − k) = 0. Tangency requires (−2)² − 4(1)(5 − k) = 0 ⇒ 4 − 20 + 4k = 0 ⇒ 4k = 16 ⇒ k = 4.",
        optionExplanations =
          listOf(
            "Correct! At k = 4, equation collapses to (x − 1)² = 0, touching once cleanly at (1, 7)!",
            "Incorrect — mis-collects +3x and +x as 4x instead of subtracting (x − 3x = −2x).",
            "Incorrect — reverses signs in 4 − 20 + 4k = 0.",
            "Incorrect — forgets to multiply (5 − k) by 4 inside b² − 4ac.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_10",
        topic = "Two-Factor Simultaneous Polynomial",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Polynomial Theorems)",
        cognitiveLevel = "Analysis",
        question = "Polynomial P(x) = x³ + px² + qx − 6 has (x − 1) as a factor and leaves remainder −12 when divided by (x + 2). Find (p, q).",
        options = listOf("(2, 3)", "(3, 2)", "(−2, 3)", "(2, −3)"),
        correctIndex = 0,
        hint = "Use P(1) = 0 and P(−2) = −12 to build two linear equations in p and q.",
        stepByStepSolution =
          "P(1) = 1 + p + q − 6 = 0 ⇒ p + q = 5. P(−2) = −8 + 4p − 2q − 6 = −12 ⇒ 4p − 2q = 2 ⇒ 2p − q = 1. Adding gives 3p = 6 ⇒ p = 2, q = 3.",
        optionExplanations =
          listOf(
            "Correct! Plugging p = 2, q = 3 gives P(1) = 1+2+3−6 = 0 and P(−2) = −8+8−6−6 = −12!",
            "Incorrect — reverses p and q values.",
            "Incorrect — mixes signs in −8 + 4p − 2q − 6 = −12.",
            "Incorrect — subtracts p + q = 5 inconsistently.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_11",
        topic = "Mixed Linear–Quadratic Intersection",
        examType = "NECO",
        year = 2022,
        sourceBasis = "Original NECO-calibrated question aligned with JAMB/WAEC (Simultaneous Curve-Line)",
        cognitiveLevel = "Application",
        question = "Determine the two intersection points of the line y = x + 1 and the circle x² + y² = 25.",
        options = listOf(
          "(−4, −3) and (3, 4)",
          "(−3, −4) and (4, 3)",
          "(0, 5) and (5, 0)",
          "(−4, 3) and (3, −4)",
        ),
        correctIndex = 0,
        hint = "Substitute y = x + 1 into x² + y² = 25, solve the resulting quadratic for x, then find matching y = x + 1.",
        stepByStepSolution =
          "x² + (x + 1)² = 25 ⇒ 2x² + 2x − 24 = 0 ⇒ (x + 4)(x − 3) = 0 ⇒ x = −4 (y = −3) or x = 3 (y = 4).",
        optionExplanations =
          listOf(
            "Correct! Both points satisfy y = x + 1 AND 3² + 4² = 25!",
            "Incorrect — swaps x and y (violating y = x + 1 since −4 ≠ −3 + 1).",
            "Incorrect — solves x² + y² = 25 at axes intercepts while ignoring y = x + 1.",
            "Incorrect — flips signs on y coordinates (violating both y = x + 1 and circle symmetry here).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_05_12",
        topic = "Graphical Quadratic Intersection Equation",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated graph problem aligned with WAEC Sec. B (Graphical Solutions)",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.PARABOLA_INTERSECTION_LINE,
        question =
          "In the plotted graph showing parabola y = x² − 2x − 3 alongside line y = 2x − 3 intersecting at (0, −3) and (4, 5), what quadratic equation do those intersection x-values solve, AND what is the parabola's vertex?",
        options = listOf(
          "x² − 4x = 0, with vertex (1, −4)",
          "x² − 3 = 0, with vertex (1, −4)",
          "x² − 4x = 0, with vertex (2, −3)",
          "x² − 2x − 6 = 0, with vertex (−1, 0)",
        ),
        correctIndex = 0,
        hint = "Equate the curve and line (x² − 2x − 3 = 2x − 3) to read the quadratic equation solved by their intersection.",
        stepByStepSolution =
          "Setting x² − 2x − 3 = 2x − 3 cancels −3 and moves 2x left, leaving x² − 4x = 0 (roots x = 0 and x = 4). Vertex sits midway between roots −1 and 3 at x = 1, y = −4.",
        optionExplanations =
          listOf(
            "Correct! Both visually (intersections at x = 0, 4 and turning point (1, −4)) and algebraically (x² − 4x = 0) match cleanly!",
            "Incorrect — adds 2x and −2x wrongly instead of subtracting 2x across the equals sign.",
            "Incorrect — identifies the equation correctly, but misreads vertex position as (2, −3) instead of (1, −4).",
            "Incorrect — adds −3 + (−3) = −6 instead of cancelling −3 across both sides.",
          ),
      ),
    )
}
