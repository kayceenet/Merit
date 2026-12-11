package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 13
 * (Calculus: Limits, Differentiation, Optimization, Integration, Area & Kinematics).
 */
internal object MathTopic13CalculusPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Algebraic Limits & Rewriting Fractional Powers Before Differentiation",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) Evaluate lim(x → 2) (x² − 4) / (x² − x − 2). (b) Differentiate y = (x³ + 2√x) / x (x > 0) with respect to x.",
        steps =
          listOf(
            "Step 1 (a) — Direct substitution gives 0/0 (indeterminate, NOT dead!). Factor top and bottom: [(x − 2)(x + 2)] / [(x − 2)(x + 1)].",
            "Step 2 (a) — Cancel removable factor (x − 2) for x ≠ 2, then substitute x = 2: (2 + 2) / (2 + 1) = 4/3.",
            "Step 3 (b) — Split single-term denominator BEFORE differentiating: y = x³/x + 2x^(1/2)/x = x² + 2x^(−1/2).",
            "Step 4 (b) — Apply Power Rule term-by-term: dy/dx = 2x + 2(−½)x^(−3/2) = 2x − x^(−3/2) = 2x − 1/(x√x).",
          ),
        finalAnswer = "(a) 4/3   |   (b) 2x − x^(−3/2)",
        examinerTrap =
          "Declaring 0/0 limits 'Undefined' without factoring, or differentiating numerator and denominator separately without splitting / x first!",
      ),
      WorkedExample(
        title = "Chain, Product & Quotient Rules Combined",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "Differentiate with respect to x: (a) y = (3x − 1)⁵, (b) y = x² sin(3x), and (c) y = (2x + 1) / (x − 3).",
        steps =
          listOf(
            "Step 1 (a) — Chain Rule: outside power 5 drops to 4, multiplied by inner derivative d/dx(3x − 1) = 3 ⇒ dy/dx = 5(3x − 1)⁴ × 3 = 15(3x − 1)⁴.",
            "Step 2 (b) — Product Rule with u = x² (u' = 2x) and v = sin(3x) (v' = 3 cos(3x)): dy/dx = u'v + uv' = 2x sin(3x) + 3x² cos(3x).",
            "Step 3 (c) — Quotient Rule with u = 2x + 1 (u' = 2), v = x − 3 (v' = 1): dy/dx = [(x − 3)(2) − (2x + 1)(1)] / (x − 3)².",
            "Step 4 (c) — Expand numerator carefully: (2x − 6 − 2x − 1) / (x − 3)² = −7 / (x − 3)².",
          ),
        finalAnswer = "(a) 15(3x−1)⁴   |   (b) 2x sin(3x) + 3x² cos(3x)   |   (c) −7/(x−3)²",
        examinerTrap =
          "Dropping inner factor ×3 in sin(3x), or reversing Quotient Rule numerator to uv' − u'v (wrong sign!)!",
      ),
      WorkedExample(
        title = "Stationary Turning Points, Second-Derivative Classification & Tangents",
        examSource = "WAEC WASSCE-Style Paper 2 Turning-Point Synthesis",
        problemStatement =
          "Given the cubic curve y = x³ − 6x² + 9x + 2: (a) find and classify all stationary turning points, and (b) find the equation of the NORMAL at x = 4.",
        steps =
          listOf(
            "Step 1 (a) — Differentiate: dy/dx = 3x² − 12x + 9. Set equal to 0: 3(x² − 4x + 3) = 0 ⇒ 3(x − 1)(x − 3) = 0 ⇒ x = 1 or x = 3.",
            "Step 2 (a) — Second derivative: d²y/dx² = 6x − 12. At x = 1: y'' = 6(1) − 12 = −6 < 0 ⇒ Local MAXIMUM at (1, 1 − 6 + 9 + 2) = (1, 6).",
            "Step 3 (a) — At x = 3: y'' = 6(3) − 12 = +6 > 0 ⇒ Local MINIMUM at (3, 27 − 54 + 27 + 2) = (3, 2).",
            "Step 4 (b) — At x = 4: y = 64 − 96 + 36 + 2 = 6; m_tan = 3(16) − 48 + 9 = 9 ⇒ m_norm = −1/9. Normal line: y − 6 = (−1/9)(x − 4) ⇒ x + 9y − 58 = 0.",
          ),
        finalAnswer = "(a) Max (1, 6), Min (3, 2)   |   (b) x + 9y − 58 = 0",
        examinerTrap =
          "Confusing y'' < 0 with Minimum instead of Maximum, or using m_tan = 9 directly as the Normal slope!",
      ),
      WorkedExample(
        title = "Constrained Optimization: Perimeter Fencing & Open-Top Cylinder",
        examSource = "JAMB / WAEC Applied Optimization Problem",
        problemStatement =
          "(a) A rectangular poultry pen borders a straight brick wall on one side, leaving 3 sides to be built with 60 m of wire mesh. Find its maximum area. (b) Minimize steel surface area S = πr² + 2πrh of an open cylindrical water drum holding fixed volume V = 27π m³.",
        steps =
          listOf(
            "Step 1 (a) — Let side widths = x and wall-parallel length = L. Total wire 2x + L = 60 ⇒ L = 60 − 2x. Area A(x) = x(60 − 2x) = 60x − 2x².",
            "Step 2 (a) — Set dA/dx = 60 − 4x = 0 ⇒ x = 15 m, L = 30 m (check d²A/dx² = −4 < 0 Max!) ⇒ A_max = 15 × 30 = 450 m².",
            "Step 3 (b) — Constraint πr²h = 27π ⇒ h = 27/r². Substitute into open-top area S(r) = πr² + 2πr(27/r²) = πr² + 54πr⁻¹.",
            "Step 4 (b) — Set dS/dr = 2πr − 54πr⁻² = 0 ⇒ 2r³ = 54 ⇒ r³ = 27 ⇒ r = 3 m, so optimal height h = 27/9 = 3 m (d²S/dr² > 0 Min!).",
          ),
        finalAnswer = "(a) 450 m²   |   (b) r = 3 m, h = 3 m",
        examinerTrap =
          "Differentiating S(r, h) BEFORE replacing h with 27/r², or treating 3-sided wall fencing as 4-sided 2x + 2L = 60!",
      ),
      WorkedExample(
        title = "Area Between Curves & Rectilinear Velocity–Displacement Integrals",
        examSource = "WAEC WASSCE-Style Paper 2 Integral Calculus",
        problemStatement =
          "(a) Find the finite area enclosed between the parabola y = 4x − x² and the line y = x. (b) A shuttle decelerates with velocity v(t) = 6t − 3t² m/s from s(0) = 4 m. Find its displacement at t = 2 s.",
        steps =
          listOf(
            "Step 1 (a) — Find curve–line intersections: 4x − x² = x ⇒ x² − 3x = 0 ⇒ x(x − 3) = 0 ⇒ x = 0 and x = 3.",
            "Step 2 (a) — On [0, 3], parabola 4x − x² lies ABOVE line x (check x = 1: 3 > 1). Area = ∫₀³ [(4x − x²) − x] dx = ∫₀³ (3x − x²) dx.",
            "Step 3 (a) — Evaluate [ (3/2)x² − x³/3 ]₀³ = (27/2 − 27/3) − 0 = 13.5 − 9 = 4.5 (= 9/2) sq. units.",
            "Step 4 (b) — Integrate v(t) cleanly: s(t) = ∫(6t − 3t²) dt = 3t² − t³ + C. Initial condition s(0) = 4 ⇒ C = 4 ⇒ s(2) = 3(4) − 8 + 4 = 8 m.",
          ),
        finalAnswer = "(a) 9/2 (4.5) sq. units   |   (b) s(2) = 8 m",
        examinerTrap =
          "Integrating ONLY the parabola 4x − x² from 0 to 3 without subtracting the lower line y = x (which leaves the wedge triangle underneath)!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A particle moves along a straight track so that its displacement from origin O at time t seconds is s(t) = t³ − 6t² + 9t + 2 metres. Determine: (a) the times when the particle is momentarily at rest, (b) the acceleration at each turning instant to distinguish local maximum vs minimum displacement, and (c) the maximum displacement value.",
      difficulty = "JAMB / WAEC Kinematics & Second-Derivative Synthesis",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Momentarily at rest means instantaneous velocity v(t) = ds/dt = 0 ⇒ 3t² − 12t + 9 = 0.",
          "Hint 2: Divide by 3 to factor cleanly: t² − 4t + 3 = (t − 1)(t − 3) = 0 ⇒ t = 1 s or t = 3 s.",
          "Hint 3: Acceleration a(t) = d²s/dt² = 6t − 12. Check sign at t = 1 s (negative ⇒ local max!) vs t = 3 s (positive ⇒ local min!).",
        ),
      expectedApproach =
        "Differentiate s(t) → set v(t) = 0 → test sign of second derivative a(t) = dv/dt → substitute maximizing t back into s(t).",
      completeSolution =
        "(a) v(t) = ds/dt = 3t² − 12t + 9 = 0 ⇒ t² − 4t + 3 = 0 ⇒ t = 1 s and t = 3 s.\n" +
          "(b) a(t) = dv/dt = 6t − 12. At t = 1 s, a(1) = −6 m/s² (< 0 ⇒ Local Maximum displacement). At t = 3 s, a(3) = +6 m/s² (> 0 ⇒ Local Minimum displacement).\n" +
          "(c) Substitute t = 1 s into s(t): s(1) = 1³ − 6(1)² + 9(1) + 2 = 1 − 6 + 9 + 2 = 6 m.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Minimizing Aluminum Sheet in Tin-Can & Cylindrical Drum Factories",
        industryDomain = "Industrial Packaging & Manufacturing",
        narrative =
          "Beverage and drum fabricators hold constant volume V (e.g., 1,000 cm³ or 27π m³) and differentiate surface metal area dS/dr = 0 to find the exact diameter-to-height ratio (h = 2r closed; h = r open) that slashes sheet-metal waste.",
        examConnection = "Directly tests constrained volume substitution h = V/(πr²) before setting dS/dr = 0.",
      ),
      RealLifeScenario(
        title = "Kainji Reservoir Dam Flood-Inflow Volume Integration",
        industryDomain = "Hydrology & Civil Water Engineering",
        narrative =
          "Dam engineers log instantaneous river inflow rate R(t) in m³/s and compute the definite integral ∫ R(t) dt between two flood hours to predict exact total reservoir water volume rise without overflow.",
        examConnection = "Applies Fundamental Theorem F(b) − F(a) as cumulative area under a rate curve.",
      ),
      RealLifeScenario(
        title = "Braking Kinematics: Instantaneous Velocity & Stopping Distance",
        industryDomain = "Transport Physics & Road Safety",
        narrative =
          "Traffic crash analysts differentiate position telemetry s(t) to read velocity v = ds/dt and deceleration a = dv/dt, or integrate decaying speed curves forward to determine stopping distance before impact.",
        examConnection = "Models bidirectional calculus chain s(t) ↔ v(t) ↔ a(t) with initial condition +C.",
      ),
      RealLifeScenario(
        title = "E-Commerce Marginal Profit Maximization",
        industryDomain = "Quantitative Business & Economics",
        narrative =
          "Pricing analysts model profit Π(x) = Revenue(x) − Cost(x) and locate maximum monthly profit cleanly where marginal profit dΠ/dx = 0 (Marginal Revenue equals Marginal Cost) and d²Π/dx² < 0.",
        examConnection = "Tests turning-point maximization with negative second-derivative confirmation.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "A positive second derivative (d²y/dx² > 0) means Maximum because 'positive means larger'.",
        whyStudentsBelieveIt = "The word 'Maximum' feels intuitively associated with '+' while 'Minimum' feels associated with '−'.",
        correctUnderstanding = "Around a valley MINIMUM, slope changes from negative (downhill) through 0 to positive (uphill), so slope is INCREASING ⇒ d²y/dx² > 0! Conversely, over a hilltop MAXIMUM, slope drops from positive to negative ⇒ d²y/dx² < 0.",
        avoidanceRule = "Visual bowl check: (+) smiles like a U-shaped valley (Minimum); (−) frowns like a hill peak (Maximum).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Limits like lim(x → 2) (x² − 4)/(x − 2) are automatically Undefined because plugging x = 2 gives denominator 0.",
        whyStudentsBelieveIt = "Dividing by zero is invalid arithmetic, so candidates quit immediately instead of inspecting numerator 0/0 cancellation.",
        correctUnderstanding = "0/0 signals a removable hole (indeterminate form), NOT infinity! Factor (x − 2)(x + 2)/(x − 2) = x + 2 for x ≠ 2, giving finite limit 2 + 2 = 4.",
        avoidanceRule = "Whenever direct substitution outputs 0/0, ALWAYS factor or rationalize surds BEFORE plugging in x!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When integrating ∫₀³ (x² − 4) dx for total geometric area, one single definite integral handles everything.",
        whyStudentsBelieveIt = "Students assume definite integrals automatically measure positive unsigned geometric area everywhere.",
        correctUnderstanding = "Regions lying BELOW the x-axis evaluate NEGATIVE inside raw definite integrals, cancelling positive parts above the axis! Always split at x-intercepts (here x = 2) and sum absolute values.",
        avoidanceRule = "Check curve roots inside [a, b] first; split ∫ at every sign change and add positive areas separately.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "d/dx(cos kx) = +k sin kx, and Chain Rule differentiates only the outer bracket (ax + b)ⁿ.",
        whyStudentsBelieveIt = "Since d/dx(sin x) = +cos x has no minus sign and integration flips signs the opposite way, students mix up trig signs and skip ×k.",
        correctUnderstanding = "Remember 'C-derivs turn Negative': d/dx(cos kx) = −k sin kx; while d/dx[(ax+b)ⁿ] ALWAYS multiplies by inner derivative a!",
        avoidanceRule = "Say 'Minus on Cos Derivative!' and underline every inner coefficient k inside brackets or trig functions.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Open Cylindrical Drum Material Minimization & Displacement Telemetry Audit",
      format = "Applied Optimization, Second-Derivative Verification & Definite Kinematics Check",
      nigerianScenario =
        "You are assisting a packaging plant optimizing sheet aluminum on cylindrical drums while verifying telemetry speed–displacement integrals for factory conveyors.",
      stages =
        listOf(
          "Stage 1 — Sheet Metal Optimization Condition: Set up constrained area S(r) and apply first + second derivative optimality checks.",
          "Stage 2 — Second-Derivative Extremum Test: Classify stationary turning points cleanly without confusing negative curvature with minima.",
          "Stage 3 — Velocity-Time Definite Integration: Integrate velocity function v(t) across [0, 2 s] cleanly for conveyor travel.",
        ),
      rubricCriteria =
        listOf(
          "Applies dS/dr = 0 alongside d²S/dr² > 0 to prove minimum sheet area.",
          "Classifies d²y/dx² < 0 strictly as a concave-down Local Maximum.",
          "Divides each power term by (n + 1) when integrating polynomial velocity functions cleanly.",
        ),
      modelResponse =
        "Stage 1: Given S(r) = 2πr² + 2000/r, minimum metal requires setting dS/dr = 4πr − 2000/r² = 0 AND confirming d²S/dr² > 0.\n" +
          "Stage 2: On y = x³ − 12x, d²y/dx² = 6x evaluates at x = −2 to 6(−2) = −12 < 0 ⇒ concave-down Local Maximum.\n" +
          "Stage 3: Displacement ∫₀² (3t² + 2) dt = [t³ + 2t]₀² = (2³ + 4) − 0 = 12 m.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_13_1",
            criterionTitle = "Optimization Cylindrical Tin Check",
            prompt = "To minimize total aluminum surface area S(r) = 2πr² + 2000/r, what condition locates minimum radius r?",
            options =
              listOf(
                "Set dS/dr = 0 and verify d²S/dr² > 0",
                "Set S(r) = 0",
                "Differentiate volume twice",
                "Set r = 0",
              ),
            correctIndex = 0,
            feedback = "Stationary point dS/dr = 4πr − 2000/r² = 0 paired with positive second derivative guarantees minimum area.",
          ),
          ProjectVerificationTask(
            id = "vp_math_13_2",
            criterionTitle = "Second-Derivative Extremum Test",
            prompt = "For curve y = x³ − 12x, d²y/dx² = 6x. Classify stationary point at x = −2.",
            options =
              listOf(
                "Local Maximum because 6(−2) = −12 < 0",
                "Local Minimum because −2 < 0",
                "Point of inflection only",
                "Vertical asymptote",
              ),
            correctIndex = 0,
            feedback = "Negative second derivative (−12 < 0) proves concave-down peak (Local Maximum).",
          ),
          ProjectVerificationTask(
            id = "vp_math_13_3",
            criterionTitle = "Area Under Velocity-Time Curve",
            prompt = "Integrate v(t) = 3t² + 2 from t = 0 to t = 2 s to find total displacement.",
            options = listOf("8 m", "10 m", "12 m", "14 m"),
            correctIndex = 2,
            feedback = "∫[0,2] (3t² + 2) dt = [t³ + 2t]₀² = (8 + 4) − 0 = 12 m.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Diff: d/dx(axⁿ) = naxⁿ⁻¹ (const → 0); Chain f'(g)·g'; d/dx(cos kx) = −k sin kx; Max(y''<0)/Min(y''>0); Int: axⁿ⁺¹/(n+1) + C; Area ∫(Upper − Lower) dx.",
      symbolLegend =
        listOf(
          "0/0 limit ⇒ factor or rationalize!",
          "m_norm = −1 / m_tan; δy ≈ (dy/dx)δx",
          "∫ 1/x dx = ln|x| + C; +C from (x₁, y₁)",
          "s(t) → v = ds/dt → a = dv/dt (reverse: ∫)",
        ),
      commonTraps =
        listOf(
          "Thinking d²y/dx² > 0 is Max (wrong — (+) smiles = VALLEY MINIMUM!)",
          "Forgetting inner multiplier ×k inside Chain Rule (3x−1)⁵ or sin(3x)",
          "Not splitting definite integral where curve dips below the x-axis",
          "Dropping +C when integrating dy/dx or acceleration a(t)",
        ),
      memoryAid = "Power Down to Differentiate; Power Up & Divide to Integrate (+C); Bowl Up (+) = Minimum!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_13_1",
        topic = "Polynomial & Negative-Power Derivative",
        examType = "JAMB",
        year = 2022,
        question = "Find dy/dx if y = 3x⁴ − 2/x + 5 (for x ≠ 0).",
        options = listOf("12x³ + 2/x²", "12x³ − 2/x²", "12x³ + 2/x² + 5", "12x⁴ − 2"),
        correctIndex = 0,
        hint = "Rewrite −2/x as −2x⁻¹ before applying the Power Rule, and derivative of constant 5 is 0!",
        stepByStepSolution = "y = 3x⁴ − 2x⁻¹ + 5 ⇒ dy/dx = 12x³ − 2(−1)x⁻² + 0 = 12x³ + 2/x².",
        optionExplanations =
          listOf(
            "Correct! Differentiating −2x⁻¹ gives +2x⁻² = +2/x², and constant 5 vanishes.",
            "12x³ − 2/x² forgets that bringing down power −1 flips −2(−1) into +2.",
            "Leaving +5 forgets that the derivative of any standalone constant is 0.",
            "12x⁴ − 2 forgets to drop the power 4 → 3 and differentiates x⁻¹ incorrectly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_2",
        topic = "Algebraic Limit",
        examType = "WAEC",
        year = 2023,
        question = "Evaluate lim (x → 3) (x² − 9) / (x − 3).",
        options = listOf("0", "3", "6", "Undefined"),
        correctIndex = 2,
        hint = "Substituting x = 3 yields 0/0. Factor numerator (x − 3)(x + 3) and cancel before evaluating!",
        stepByStepSolution = "For x ≠ 3, (x² − 9)/(x − 3) = [(x − 3)(x + 3)]/(x − 3) = x + 3 ⇒ lim(x → 3)(x + 3) = 3 + 3 = 6.",
        optionExplanations =
          listOf(
            "0 comes from reading numerator 3² − 9 = 0 without checking denominator 0/0 cancellation.",
            "3 stops midway or drops the second 3 inside x + 3.",
            "Correct! Cancelling removable factor (x − 3) leaves x + 3 → 3 + 3 = 6.",
            "Undefined mistakes indeterminate 0/0 (removable hole) for a vertical asymptote.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_3",
        topic = "Definite Integral",
        examType = "JAMB",
        year = 2021,
        question = "Evaluate the definite integral ∫₁³ (2x + 1) dx.",
        options = listOf("8", "10", "12", "6"),
        correctIndex = 1,
        hint = "Antiderivative is F(x) = x² + x. Compute F(3) − F(1).",
        stepByStepSolution = "F(x) = [x² + x]₁³ = (3² + 3) − (1² + 1) = 12 − 2 = 10.",
        optionExplanations =
          listOf(
            "8 omits the +1 term or evaluates 3² − 1² = 8 without +x.",
            "Correct! F(3) = 12 and F(1) = 2 ⇒ 12 − 2 = 10.",
            "12 computes ONLY the upper limit F(3) without subtracting F(1) = 2!",
            "6 subtracts the integrands directly instead of integrating.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_4",
        topic = "Stationary Point Classification",
        examType = "JAMB",
        year = 2022,
        question = "Find the value of x for which the curve y = x³ − 12x + 5 has a LOCAL MINIMUM.",
        options = listOf("2", "−2", "4", "0"),
        correctIndex = 0,
        hint = "Set dy/dx = 3x² − 12 = 0 ⇒ x = ±2; minimum has POSITIVE second derivative d²y/dx² = 6x > 0!",
        stepByStepSolution = "dy/dx = 3x² − 12 = 0 ⇒ x² = 4 ⇒ x = ±2. d²y/dx² = 6x: at x = 2, y'' = +12 > 0 (Local Minimum!).",
        optionExplanations =
          listOf(
            "Correct! At x = 2, dy/dx = 0 and d²y/dx² = 6(2) = +12 > 0 (concave-up valley minimum).",
            "−2 gives d²y/dx² = −12 < 0, which is the LOCAL MAXIMUM turning point!",
            "4 sets x² = 4 without taking the square root.",
            "0 evaluates the inflection point where d²y/dx² = 0, not where dy/dx = 0.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_5",
        topic = "Trigonometric Chain Derivative",
        examType = "JAMB",
        year = 2023,
        question = "Differentiate y = cos(3x) with respect to x.",
        options = listOf("−3 sin(3x)", "3 sin(3x)", "−sin(3x)", "3 cos(3x)"),
        correctIndex = 0,
        hint = "Remember: d/dx(cos u) = −sin u · (du/dx). Multiply by the inner derivative 3!",
        stepByStepSolution = "Let u = 3x (du/dx = 3). dy/dx = −sin(3x) × 3 = −3 sin(3x).",
        optionExplanations =
          listOf(
            "Correct! Cosine derivative picks up a minus sign AND Chain Rule multiplies by 3.",
            "3 sin(3x) forgets the minus sign (confusing differentiation with integration!).",
            "−sin(3x) drops the mandatory inner Chain multiplier 3.",
            "3 cos(3x) fails to transform cosine into sine.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_6",
        topic = "Optimization Problem",
        examType = "NECO",
        year = 2022,
        question = "Two positive real numbers add up to 20. What is the maximum possible value of their product?",
        options = listOf("96", "100", "84", "64"),
        correctIndex = 1,
        hint = "Express second number as (20 − x), maximize P(x) = x(20 − x) = 20x − x² via dP/dx = 0.",
        stepByStepSolution = "P(x) = 20x − x² ⇒ dP/dx = 20 − 2x = 0 ⇒ x = 10. d²P/dx² = −2 < 0 (Max!). Both numbers equal 10 ⇒ Max product = 10 × 10 = 100.",
        optionExplanations =
          listOf(
            "96 (= 8 × 12) is not the symmetric peak where dP/dx = 0.",
            "Correct! P(x) = 20x − x² peaks at x = 10 with product 10 × 10 = 100.",
            "84 (= 6 × 14) gives a lower non-stationary product.",
            "64 (= 4 × 16) sits even further away from the vertex x = 10.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_7",
        topic = "Quotient Rule",
        examType = "WAEC",
        year = 2023,
        question = "Using the Quotient Rule, differentiate y = (x + 1) / (x − 1) (for x ≠ 1) with respect to x.",
        options = listOf("−2 / (x − 1)²", "+2 / (x − 1)²", "1 / (x − 1)²", "2x / (x − 1)²"),
        correctIndex = 0,
        hint = "Apply (v u' − u v') / v² with u = x + 1 (u' = 1) and v = x − 1 (v' = 1).",
        stepByStepSolution = "dy/dx = [(x − 1)(1) − (x + 1)(1)] / (x − 1)² = (x − 1 − x − 1) / (x − 1)² = −2 / (x − 1)².",
        optionExplanations =
          listOf(
            "Correct! Numerator simplifies (x − 1) − (x + 1) = −2 over (x − 1)².",
            "+2/(x − 1)² reverses the Quotient Rule subtraction into u v' − v u'!",
            "1/(x − 1)² omits subtracting the two constant terms properly.",
            "2x/(x − 1)² ADDS the numerator terms instead of subtracting them.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_8",
        topic = "Tangent Line Equation",
        examType = "JAMB",
        year = 2020,
        question = "Find the equation of the TANGENT to the curve y = x² − 3x + 5 at the point where x = 2.",
        options = listOf("y = x + 1", "y = x − 1", "y = −x + 5", "y = x + 3"),
        correctIndex = 0,
        hint = "Find BOTH y(2) = 3 and gradient m = dy/dx at x = 2, then plug into y − y₁ = m(x − x₁).",
        stepByStepSolution = "At x = 2, y = 2² − 3(2) + 5 = 3. dy/dx = 2x − 3 ⇒ at x = 2, m = 4 − 3 = 1. Tangent: y − 3 = 1(x − 2) ⇒ y = x + 1.",
        optionExplanations =
          listOf(
            "Correct! Curve passes through (2, 3) with tangent gradient 1 ⇒ y = x + 1.",
            "y = x − 1 flips sign when moving −3 to the right-hand side.",
            "y = −x + 5 is the NORMAL line through (2, 3) with slope −1!",
            "y = x + 3 plugs y₁ = 3 directly as the y-intercept c instead of solving c = 3 − 1(2) = 1.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_9",
        topic = "Small Percentage Approximation",
        examType = "WAEC",
        year = 2021,
        question = "The edge length s of a metal cube expands by 1.5% when heated. Using calculus δV ≈ (dV/ds) δs, find the approximate percentage increase in its volume V = s³.",
        options = listOf("1.5%", "3.0%", "4.5%", "6.0%"),
        correctIndex = 2,
        hint = "dV/ds = 3s², so δV / V ≈ (3s² δs) / s³ = 3 (δs / s)!",
        stepByStepSolution = "Since V = s³, dV/ds = 3s² ⇒ δV ≈ 3s² δs. Dividing by V = s³: (δV / V) × 100% ≈ 3 × (δs / s × 100%) = 3 × 1.5% = 4.5%.",
        optionExplanations =
          listOf(
            "1.5% is the linear edge increase, neglecting the cubic exponent 3.",
            "3.0% multiplies by 2 (which applies to surface area A = 6s², NOT volume V = s³!).",
            "Correct! Volumetric percentage error scales by exponent 3: 3 × 1.5% = 4.5%.",
            "6.0% multiplies by coefficient 6 instead of exponent 3.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_10",
        topic = "Indefinite Integral Constant +C",
        examType = "JAMB",
        year = 2022,
        question = "A curve has gradient dy/dx = 4x − 3 and passes through the point (1, 2). Find the equation of the curve.",
        options = listOf("y = 2x² − 3x + 3", "y = 2x² − 3x + 2", "y = 4x² − 3x + 1", "y = 2x² − 3x − 3"),
        correctIndex = 0,
        hint = "Integrate dy/dx first to get y = 2x² − 3x + C, then substitute x = 1, y = 2 to solve for C!",
        stepByStepSolution = "y = ∫(4x − 3) dx = 2x² − 3x + C. Plugging (1, 2): 2 = 2(1)² − 3(1) + C ⇒ 2 = −1 + C ⇒ C = 3 ⇒ y = 2x² − 3x + 3.",
        optionExplanations =
          listOf(
            "Correct! y = 2x² − 3x + C evaluated at (1, 2) gives C = 3.",
            "y = 2x² − 3x + 2 copies y = 2 directly as constant +C without plugging x = 1!",
            "4x² − 3x + 1 forgets to divide 4x² by the new power 2 during integration.",
            "−3 solves −1 + C = 2 wrongly by writing C = −1 − 2 = −3.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_11",
        topic = "Calculus Kinematics",
        examType = "NECO",
        year = 2021,
        question = "A trolley moves from origin O (s = 0 at t = 0) with velocity v(t) = 6t − t² m/s. Find its acceleration at t = 4 s and its displacement at t = 3 s.",
        options = listOf("a = −2 m/s², s = 18 m", "a = +2 m/s², s = 18 m", "a = −2 m/s², s = 9 m", "a = 8 m/s², s = 27 m"),
        correctIndex = 0,
        hint = "Differentiate v(t) for acceleration a = dv/dt, and integrate v(t) from 0 to 3 for displacement s!",
        stepByStepSolution = "a(t) = dv/dt = 6 − 2t ⇒ a(4) = 6 − 2(4) = −2 m/s². Displacement s(t) = ∫(6t − t²) dt = 3t² − t³/3 (+ 0 since s(0) = 0) ⇒ s(3) = 3(9) − 27/3 = 27 − 9 = 18 m.",
        optionExplanations =
          listOf(
            "Correct! a(4) = 6 − 8 = −2 m/s², and s(3) = 3(9) − 27/3 = 18 m.",
            "+2 m/s² reverses 6 − 8 into 8 − 6.",
            "s = 9 m computes velocity v(3) = 18 − 9 = 9 m/s instead of integrated displacement!",
            "a = 8 m/s² evaluates velocity v(4) = 24 − 16 = 8 instead of differentiating for acceleration.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_13_12",
        topic = "Area Enclosed Between Curve & Line",
        examType = "WAEC",
        year = 2023,
        question = "The graph shows the finite shaded region enclosed between the parabola y = 4x − x² and the straight line y = x from (0, 0) to (3, 3). Find the exact area of the shaded region.",
        options = listOf("4.5 sq. units", "6.0 sq. units", "9.0 sq. units", "3.0 sq. units"),
        correctIndex = 0,
        hint = "Area between two curves = ∫₀³ (Upper Curve − Lower Line) dx = ∫₀³ [(4x − x²) − x] dx.",
        stepByStepSolution = "Integrand = (4x − x²) − x = 3x − x². Area = ∫₀³ (3x − x²) dx = [ (3/2)x² − x³/3 ]₀³ = (27/2 − 27/3) − 0 = 13.5 − 9 = 4.5 (or 9/2) sq. units.",
        diagramSpec = QuestionDiagramSpec.CALCULUS_AREA_TANGENT_CURVE,
        optionExplanations =
          listOf(
            "Correct! ∫₀³ (3x − x²) dx = 13.5 − 9 = 4.5 square units.",
            "6.0 omits dividing x³ by 3 or uses wrong triangular wedge subtraction.",
            "9.0 integrates the parabola y = 4x − x² down to the x-axis ([2x² − x³/3]₀³ = 18 − 9 = 9) without subtracting the lower line y = x!",
            "3.0 computes only ½(3)(3) − something wrong or forgets x³/3.",
          ),
      ),
    )
}
