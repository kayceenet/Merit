package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 07
 * (Matrices, Determinants, Inverses, Cramer's Rule & 2D Linear Transformations).
 */
internal object MathTopic07MatricesPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Matrix Order Conformity, Row-by-Column Multiplication & Non-Commutativity",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "Given P = [[2, −1, 3], [0, 4, 1]] (2×3) and Q = [[1, 2], [−2, 0], [3, 1]] (3×2), state the orders of PQ and QP, and evaluate BOTH products (or explain if either fails).",
        steps =
          listOf(
            "Step 1 — Conformity Check: PQ matches inner 3 = 3 ⇒ order 2×2; QP matches inner 2 = 2 ⇒ order 3×3 (both valid, completely different sizes!).",
            "Step 2 — Evaluate PQ (Row of P dot Column of Q): Row1·Col1 = 2(1) + (−1)(−2) + 3(3) = 13; Row1·Col2 = 2(2) + (−1)(0) + 3(1) = 7.",
            "Step 3 — Finish Row 2 of PQ: Row2·Col1 = 0(1) + 4(−2) + 1(3) = −5; Row2·Col2 = 0(2) + 4(0) + 1(1) = 1 ⇒ PQ = [[13, 7], [−5, 1]].",
            "Step 4 — Evaluate QP (3×2 × 2×3 = 3×3): Row1 = [2, 7, 5], Row2 = [−4, 2, −6], Row3 = [6, 1, 10] — confirming PQ ≠ QP!",
          ),
        finalAnswer = "PQ = [[13, 7], [−5, 1]] (2×2)   |   QP = [[2, 7, 5], [−4, 2, −6], [6, 1, 10]] (3×3)",
        examinerTrap =
          "Never assume PQ and QP share the same shape, let alone equal entries — always write dimensions (m×n)(n×p) beside matrices first!",
      ),
      WorkedExample(
        title = "Singular Determinant Parameter & Determinant Scaling Law det(kA)",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) Find ALL values of x for which A = [[x, 3], [4, x − 1]] is singular. (b) If B is a 2×2 matrix with det(B) = 5, evaluate det(3B).",
        steps =
          listOf(
            "Step 1 (a) — Singular means determinant equals ZERO: det(A) = x(x − 1) − (3)(4) = 0.",
            "Step 2 (a) — Expand & factor: x² − x − 12 = 0 ⇒ (x − 4)(x + 3) = 0 ⇒ x = 4 or x = −3.",
            "Step 3 (b) — For an n×n matrix scaled by constant k, EACH of the n rows is multiplied by k ⇒ det(kB) = kⁿ · det(B).",
            "Step 4 (b) — Here n = 2 and k = 3: det(3B) = 3² × 5 = 9 × 5 = 45!",
          ),
        finalAnswer = "(a) x = 4 or x = −3   |   (b) det(3B) = 45",
        examinerTrap =
          "Forgetting kⁿ in det(3B) and writing 3 × 5 = 15 instead of 3² × 5 = 45 is one of JAMB's top determinant traps!",
      ),
      WorkedExample(
        title = "2×2 Matrix Inverse M⁻¹ & Solving Non-Commutative Equation MX = C",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "Given M = [[5, 3], [2, 2]] and C = [[7], [4]], (a) find M⁻¹, and (b) solve the matrix equation MX = C cleanly.",
        steps =
          listOf(
            "Step 1 (a) — Compute determinant: det(M) = (5 × 2) − (3 × 2) = 10 − 6 = 4 ≠ 0 (invertible!).",
            "Step 2 (a) — Swap main diagonal (5 ↔ 2) and flip signs on (−3, −2): M⁻¹ = (1/4)[[2, −3], [−2, 5]].",
            "Step 3 (b) — Pre-multiply BOTH sides on the LEFT by M⁻¹: X = M⁻¹ C (never C M⁻¹ — 2×1 × 2×2 wouldn't even conform!).",
            "Step 4 (b) — Compute X = (1/4)[[2(7) + (−3)(4)], [(−2)(7) + 5(4)]] = (1/4)[[2], [6]] = [[1/2], [3/2]].",
          ),
        finalAnswer = "M⁻¹ = (1/4)[[2, −3], [−2, 5]]   |   X = [[1/2], [3/2]]",
        examinerTrap =
          "Swapping b and c alongside their signs, OR dividing by 4 only on the top row instead of EVERY entry!",
      ),
      WorkedExample(
        title = "3×3 Determinant Cofactor Expansion & Cramer's Rule Simultaneous System",
        examSource = "WAEC Further Mathematics Worked Problem",
        problemStatement =
          "(a) Evaluate det(P) where P = [[2, −1, 3], [0, 4, 1], [1, 2, 0]]. (b) Use Cramer's Rule to solve 3x + 2y = 12 and 2x − y = 1.",
        steps =
          listOf(
            "Step 1 (a) — Expand Row 1 with alternating cofactor signs (+, −, +): +2·det([[4,1],[2,0]]) − (−1)·det([[0,1],[1,0]]) + 3·det([[0,4],[1,2]]).",
            "Step 2 (a) — Evaluate minors carefully: 2(0 − 2) + 1(0 − 1) + 3(0 − 4) = −4 − 1 − 12 = −17.",
            "Step 3 (b) — System determinants: D = det([[3, 2], [2, −1]]) = −3 − 4 = −7; D_x = det([[12, 2], [1, −1]]) = −12 − 2 = −14; D_y = det([[3, 12], [2, 1]]) = 3 − 24 = −21.",
            "Step 4 (b) — x = D_x / D = (−14)/(−7) = 2; y = D_y / D = (−21)/(−7) = 3!",
          ),
        finalAnswer = "(a) −17   |   (b) x = 2, y = 3",
        examinerTrap =
          "Forgetting the middle MINUS cofactor sign on a₁₂ = −1: −(−1) turns into +1, NOT −1!",
      ),
      WorkedExample(
        title = "Composite 2D Linear Transformation & Polygon Area Scaling",
        examSource = "JAMB / WAEC Linear Transformations Synthesis",
        problemStatement =
          "A triangle of area 5 cm² undergoes transformation R (90° anticlockwise rotation about the origin) FOLLOWED BY reflection S in the line y = x. Find (a) the single composite transformation matrix M, and (b) the area of the final image triangle.",
        steps =
          listOf(
            "Step 1 (a) — Build columns from images of (1, 0) and (0, 1): R sends (1,0)→(0,1) and (0,1)→(−1,0) ⇒ R = [[0, −1], [1, 0]].",
            "Step 2 (a) — Reflection S across y = x swaps coordinates: (1,0)→(0,1), (0,1)→(1,0) ⇒ S = [[0, 1], [1, 0]].",
            "Step 3 (a) — 'R followed by S' means S(R(v)) ⇒ S sits on the LEFT: M = S · R = [[0, 1], [1, 0]] [[0, −1], [1, 0]] = [[1, 0], [0, −1]] (reflection in the x-axis!).",
            "Step 4 (b) — det(M) = (1)(−1) − 0 = −1 ⇒ Area' = |det(M)| × Area = |−1| × 5 = 5 cm² (area preserved, orientation flipped).",
          ),
        finalAnswer = "(a) M = [[1, 0], [0, −1]]   |   (b) 5 cm²",
        examinerTrap =
          "Multiplying R · S instead of S · R gives [[−1, 0], [0, 1]] (y-axis reflection — wrong axis!), and forgetting |...| gives negative −5 cm²!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Let A = [[k, 2], [3, k − 1]] and B = [[4, 1], [2, 3]]. Answer three linked steps: (1) Find BOTH values of k making A singular, (2) Compute B⁻¹ cleanly and solve B · X = [[5], [5]], and (3) If a polygon of area 4 cm² is mapped by B, what is its image area?",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: Set ad − bc = k(k − 1) − 6 = 0 and factor the quadratic k² − k − 6 = 0.",
          "Hint 2: det(B) = 12 − 2 = 10 ⇒ B⁻¹ = (1/10)[[3, −1], [−2, 4]]; multiply X = B⁻¹ · [[5], [5]] from the LEFT!",
          "Hint 3: Area scale factor equals |det(B)| = 10!",
        ),
      expectedApproach =
        "Set det(A) = 0 for singular k → swap/negate/divide for B⁻¹ → pre-multiply X = B⁻¹C → scale area by |det(B)|.",
      completeSolution =
        "1. k² − k − 6 = (k − 3)(k + 2) = 0 ⇒ k = 3 or k = −2.\n" +
          "2. det(B) = 10; B⁻¹ = (1/10)[[3, −1], [−2, 4]] ⇒ X = (1/10)[[15 − 5], [−10 + 20]] = [[1], [1]].\n" +
          "3. Image Area = |det(B)| × 4 = 10 × 4 = 40 cm².",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "2D & 3D Graphics Engines in Mobile Animation & Surveying",
        industryDomain = "Computer Graphics, GIS & Drone Mapping",
        narrative =
          "Every zoom, rotation, and satellite map orthorectification transforms coordinates via 2×2 and 3×3 matrices M. Multiplying matrices in exact reverse order (M₂ · M₁) executes sequential camera moves without distorting vertices.",
        examConnection = "Directly mirrors JAMB/WAEC basis-column transformation matrices and area scale |det(M)|.",
      ),
      RealLifeScenario(
        title = "Electrical Mesh Currents & Bridge Truss Force Systems",
        industryDomain = "Civil & Electrical Engineering",
        narrative =
          "Kirchhoff's voltage loops across Nigerian substation grids produce 2×2 and 3×3 linear equations solved instantaneously by Cramer's Rule x_i = D_i / D whenever det(A) ≠ 0.",
        examConnection = "Matches X = A⁻¹B and Cramer's Rule simultaneous matrix systems.",
      ),
      RealLifeScenario(
        title = "Telecom Subscriber Churn & Markov Transition Matrices",
        industryDomain = "Data Analytics & Nigerian Telecom Operations",
        narrative =
          "Forecasting monthly customer retention vs switching between carriers uses transition matrices T where row-by-column products T · v predict next quarter's market share.",
        examConnection = "Reinforces row-by-column conformity and non-commutative matrix powers T².",
      ),
      RealLifeScenario(
        title = "Spreadsheet Cost-Allocation & Leontief Input–Output Models",
        industryDomain = "Economics & Industrial Planning",
        narrative =
          "Solving national refinery/power/transport supply requirements solves (I − A)X = D using matrix inverses (I − A)⁻¹ to check whether production output remains feasible (det ≠ 0).",
        examConnection = "Demonstrates why singular matrices (det = 0) represent redundant or unsolvable supply constraints.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "If A · X = B, then X = B · A⁻¹ (or simply A · B = B · A).",
        whyStudentsBelieveIt = "Treating matrix algebra identically to scalar division (3x = 12 ⇒ x = 12/3) where order never matters.",
        correctUnderstanding = "Matrix multiplication is NON-COMMUTATIVE! Multiplying both sides on the LEFT by A⁻¹ gives A⁻¹(AX) = A⁻¹B ⇒ X = A⁻¹B (NEVER BA⁻¹!). Similarly, (AB)⁻¹ = B⁻¹A⁻¹ reverses order!",
        avoidanceRule = "Always circle which side A sits on: if A is LEFT of X, put A⁻¹ on the LEFT of B!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "For a 2×2 matrix A, det(3A) equals 3 × det(A).",
        whyStudentsBelieveIt = "Distributing the scalar 3 once instead of factoring 3 out of EACH row separately.",
        correctUnderstanding = "Scaling matrix A by k multiplies ALL n rows by k, factoring kⁿ out of the determinant: det(kA) = kⁿ det(A)! Thus for 2×2 matrices det(3A) = 3² det(A) = 9 det(A); for 3×3 matrices det(3A) = 27 det(A)!",
        avoidanceRule = "Check matrix dimension n×n FIRST and raise scalar k to power n: det(kA) = kⁿ det(A)!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In a 3×3 determinant, every cofactor along Row 1 uses a '+' sign, or in a 2×2 inverse you swap b ↔ c too.",
        whyStudentsBelieveIt = "Overlooking checkerboard cofactor alternating signs (+, −, +) or confusing 2×2 transpose with adjugate.",
        correctUnderstanding = "Row 1 cofactor signs MUST alternate (+, −, +)! And in 2×2 adjugate [[d, −b], [−c, a]], swap ONLY main diagonal (a ↔ d); keep b and c in place and negate their signs!",
        avoidanceRule = "Write small (+, −, +) marks directly above Row 1 BEFORE touching any 3×3 minor!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "If transformation matrix M has det(M) = −4, then image area equals −4 times original area (or equals 4 regardless of which order transformations apply).",
        whyStudentsBelieveIt = "Plugging signed determinant directly into geometric area without absolute value bars.",
        correctUnderstanding = "Geometric Area is ALWAYS non-negative: Area' = |det(M)| × Area (so det = −4 quadruples area and reverses orientation via reflection!). Also 'P followed by Q' builds M = Q · P, NEVER P · Q!",
        avoidanceRule = "Wrap det(M) in |...| for Area, and place the SECOND transformation matrix on the LEFT!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Logistics Routing, Substructure Adjugate & Transform Area Audit",
      format = "Applied Matrix Computation & Linear Transformation Brief",
      nigerianScenario =
        "You are verifying spreadsheet matrix chain conformity for multi-warehouse stock dispatch, computing exact 2×2 adjugate inverses for structural force balancing, and checking 3×3 determinant sign expansions for engineering solvers.",
      stages =
        listOf(
          "Verify inner/outer product matrix conformity (m×n)(n×p) → (m×p) before launching batch multiplications.",
          "Compute exact det(A) and swap/negate/divide adjugates A⁻¹ cleanly.",
          "Apply alternating (+, −, +) cofactor signs across Row 1 for 3×3 determinant solvers.",
        ),
      rubricCriteria =
        listOf(
          "Correctly predicts product order (m×p) and spots incompatible products.",
          "Swaps ONLY main diagonal (a ↔ d) while negating off-diagonal (−b, −c).",
          "Preserves negative middle cofactor (−a₁₂) during 3×3 determinant evaluation.",
        ),
      modelResponse =
        "1. (2×3)(3×4) conforms across 3 → yields 2×4. 2. det([[5,3],[3,2]]) = 10 − 9 = 1 ⇒ A⁻¹ = [[2, −3], [−3, 5]]. 3. Middle Row 1 cofactor sign is strictly Minus (−).",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_07_1",
            criterionTitle = "Matrix Conformity Rule",
            prompt = "Matrix P is 2×3 and Matrix Q is 3×4. What dimension does product PQ carry?",
            options = listOf("2×4", "3×3", "4×2", "Undefined"),
            correctIndex = 0,
            feedback = "Inner dimensions (3 and 3) match, leaving outer dimensions 2×4.",
          ),
          ProjectVerificationTask(
            id = "vp_math_07_2",
            criterionTitle = "2×2 Adjugate & Inverse",
            prompt = "Compute the inverse of A = [[5, 3], [3, 2]].",
            options = listOf("[[2, −3], [−3, 5]]", "[[5, −3], [−3, 2]]", "[[−2, 3], [3, −5]]", "[[2, 3], [3, 5]]"),
            correctIndex = 0,
            feedback = "det(A) = 10 − 9 = 1; swap diagonal (2, 5) and negate off-diagonal (−3, −3).",
          ),
          ProjectVerificationTask(
            id = "vp_math_07_3",
            criterionTitle = "Determinant Row Expansion Sign",
            prompt = "When expanding a 3×3 determinant along Row 1 (a₁₁, a₁₂, a₁₃), which cofactor sign applies to the middle term a₁₂?",
            options = listOf("Plus (+)", "Minus (−)", "Zero", "Product a₁₂²"),
            correctIndex = 1,
            feedback = "Cofactor signs across Row 1 alternate strictly as (+, −, +).",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Topic 07 toolkit: Conformity (m×n)(n×p) → m×p, det(2×2) = ad − bc (singular = 0), det(kA) = kⁿ det(A), A⁻¹ = (1/det)[[d, −b], [−c, a]], (AB)⁻¹ = B⁻¹A⁻¹, 3×3 (+, −, +) cofactors, Cramer x = D_x/D, and Area' = |det(M)| × Area.",
      symbolLegend =
        listOf(
          "(m × n) × (n × p) = (m × p)   (AB ≠ BA in general; check inner match!)",
          "det([[a, b], [c, d]]) = ad − bc   (det = 0 ⇔ Singular / No Inverse)",
          "det(kA) = kⁿ · det(A),   det(AB) = det(A)·det(B),   det(A⁻¹) = 1/det(A)",
          "A⁻¹ = (1 / (ad − bc)) [[d, −b], [−c, a]]   |   (AB)⁻¹ = B⁻¹A⁻¹",
          "3×3 Row 1 Cofactor Signs: (+a₁₁, −a₁₂, +a₁₃)   |   Triangular det = ∏ diag",
          "T₁ followed by T₂ ⇒ Matrix M = M₂ · M₁   |   Area' = |det(M)| × Area",
        ),
      commonTraps =
        listOf(
          "Forgetting minus sign on negative entries in ad − bc or forgetting middle − cofactor in 3×3.",
          "Assuming det(kA) = k·det(A) instead of kⁿ·det(A) for n×n matrices.",
          "Solving AX = B as X = B A⁻¹ instead of pre-multiplying LEFT: X = A⁻¹ B.",
          "Multiplying P followed by Q as P·Q instead of Q·P, or dropping |...| on negative transformation area.",
        ),
      memoryAid =
        "ROWS into COLUMNS, SWAP main & NEGATE off, POWER kⁿ on det(kA), PLUS-MINUS-PLUS on 3×3, and SECOND transform goes LEFT!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_07_1",
        topic = "2×2 Determinant",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.8 (Determinants)",
        cognitiveLevel = "Recall",
        question = "Evaluate the determinant of [[4, −2], [3, 5]].",
        options = listOf("14", "26", "20", "−26"),
        correctIndex = 1,
        hint = "Compute ad − bc carefully watching the double negative −(−2 × 3).",
        stepByStepSolution = "det = (4 × 5) − (−2 × 3) = 20 − (−6) = 20 + 6 = 26.",
        optionExplanations =
          listOf(
            "Incorrect — subtracts 6 instead of adding: 20 − 6 = 14 (sign error on −bc!).",
            "Correct! Watch double negative: 20 − (−6) = 26!",
            "Incorrect — computes only primary product ad = 20 while dropping −bc.",
            "Incorrect — reverses subtraction order (bc − ad).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_2",
        topic = "Singular Matrix Condition",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Further Matrices",
        cognitiveLevel = "Application",
        question = "For what value of k is the matrix [[k, 6], [2, 3]] singular?",
        options = listOf("4", "9", "1", "12"),
        correctIndex = 0,
        hint = "A singular matrix has zero determinant: set 3k − 6(2) = 0.",
        stepByStepSolution = "3k − 12 = 0 ⇒ 3k = 12 ⇒ k = 4.",
        optionExplanations =
          listOf(
            "Correct! At k = 4, columns (4, 2) and (6, 3) are proportional so det = 12 − 12 = 0!",
            "Incorrect — matches k/2 = 3/6 backwards.",
            "Incorrect — solves k + 2 = 3 mistakenly.",
            "Incorrect — sets 3k = 12 and stops at 12 without dividing by 3.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_3",
        topic = "Row-by-Column Multiplication",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.8 (Matrix Products)",
        cognitiveLevel = "Application",
        question = "If A = [[2, 1], [0, 3]] and B = [[1, 4], [2, −1]], find the top-right entry of A × B.",
        options = listOf("7", "4", "8", "−3"),
        correctIndex = 0,
        hint = "Top-right sits in Row 1, Column 2 ⇒ dot Row 1 of A [2, 1] with Column 2 of B [4, −1].",
        stepByStepSolution = "(2 × 4) + (1 × −1) = 8 − 1 = 7.",
        optionExplanations =
          listOf(
            "Correct! Row 1 [2, 1] · Column 2 [4, −1] = 8 − 1 = 7!",
            "Incorrect — multiplies entrywise a₁₂ × b₁₂ = 1 × 4 = 4 (invalid entrywise rule!).",
            "Incorrect — drops the second product 1 × (−1) cleanly.",
            "Incorrect — evaluates bottom-right (Row 2 · Col 2 = 0(4) + 3(−1) = −3) instead of top-right.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_4",
        topic = "Determinant of Inverse Matrix",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Matrices",
        cognitiveLevel = "Comprehension",
        question = "Find the determinant of the inverse P⁻¹ when P = [[3, 1], [4, 2]].",
        options = listOf("2", "1/2", "−2", "1/10"),
        correctIndex = 1,
        hint = "Use det(P⁻¹) = 1 / det(P) (or compute P⁻¹ explicitly first).",
        stepByStepSolution = "det(P) = 3(2) − 1(4) = 6 − 4 = 2 ⇒ det(P⁻¹) = 1 / 2.",
        optionExplanations =
          listOf(
            "Incorrect — gives det(P) = 2 instead of det(P⁻¹) = 1 / det(P).",
            "Correct! Since P · P⁻¹ = I and det(I) = 1, det(P⁻¹) = 1 / det(P) = 1/2!",
            "Incorrect — negates det(P) instead of taking reciprocal.",
            "Incorrect — adds ad + bc = 10 in denominator.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_5",
        topic = "Matrix Addition Equation",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.8 (Matrix Equality)",
        cognitiveLevel = "Comprehension",
        question = "If [[x, 2], [3, y]] + [[1, −1], [2, 4]] = [[5, 1], [5, 7]], compute x + y.",
        options = listOf("7", "8", "6", "9"),
        correctIndex = 0,
        hint = "Equate matching positions: x + 1 = 5 and y + 4 = 7.",
        stepByStepSolution = "x = 4 and y = 3 ⇒ x + y = 4 + 3 = 7.",
        optionExplanations =
          listOf(
            "Correct! x = 4, y = 3 checks cleanly in all four positions, summing to 7!",
            "Incorrect — adds 5 + 3 or 4 + 4 carelessly.",
            "Incorrect — subtracts 1 in the wrong direction.",
            "Incorrect — equates x = 5, y = 4 ignoring left offsets.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_6",
        topic = "Triangular 3×3 Determinant",
        examType = "NECO",
        year = 2020,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO 3×3 Determinants",
        cognitiveLevel = "Comprehension",
        question = "Evaluate det [[1, 0, 2], [0, 3, 1], [0, 0, 4]].",
        options = listOf("12", "8", "24", "6"),
        correctIndex = 0,
        hint = "For any upper- or lower-triangular matrix, det equals the product of the main diagonal!",
        stepByStepSolution = "1 × 3 × 4 = 12 (verifiable via Row 1 expansion: 1(12 − 0) − 0 + 2(0 − 0) = 12).",
        optionExplanations =
          listOf(
            "Correct! Main diagonal entries 1 × 3 × 4 multiply directly to 12!",
            "Incorrect — adds 1 + 3 + 4 = 8 instead of multiplying diagonal entries.",
            "Incorrect — brings in off-diagonal entry 2 as a factor.",
            "Incorrect — miscomputes 3 × 4.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_7",
        topic = "Explicit 2×2 Inverse",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Further Matrices",
        cognitiveLevel = "Application",
        question = "Find the inverse matrix A⁻¹ for A = [[5, 2], [7, 3]].",
        options = listOf(
          "[[3, −2], [−7, 5]]",
          "[[5, −2], [−7, 3]]",
          "[[3, −7], [−2, 5]]",
          "[[−3, 2], [7, −5]]",
        ),
        correctIndex = 0,
        hint = "Check det = 15 − 14 = 1, swap main diagonal (5 ↔ 3), and negate off-diagonal (2, 7).",
        stepByStepSolution = "det(A) = 15 − 14 = 1 ⇒ A⁻¹ = (1/1)[[3, −2], [−7, 5]] = [[3, −2], [−7, 5]].",
        optionExplanations =
          listOf(
            "Correct! Multiplying [[5, 2], [7, 3]] [[3, −2], [−7, 5]] returns exact identity [[1, 0], [0, 1]]!",
            "Incorrect — forgets to swap main diagonal entries 5 and 3.",
            "Incorrect — transposes off-diagonal entries 2 and 7 instead of keeping them in place!",
            "Incorrect — divides by −1 instead of +1 (since 15 − 14 = +1).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_8",
        topic = "Determinant Scalar Power det(kA)",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.8 (Determinant Properties)",
        cognitiveLevel = "Analysis",
        question = "If P is a 2×2 matrix with det(P) = −4, find the value of det(3P).",
        options = listOf("−36", "−12", "36", "−108"),
        correctIndex = 0,
        hint = "Use det(kP) = kⁿ det(P) where matrix order is n = 2!",
        stepByStepSolution = "Because P has 2 rows each scaled by 3, det(3P) = 3² · det(P) = 9 × (−4) = −36.",
        optionExplanations =
          listOf(
            "Correct! 3² × (−4) = 9 × (−4) = −36!",
            "Incorrect — multiplies linearly 3 × (−4) = −12, forgetting scalar kⁿ exponent n = 2!",
            "Incorrect — drops the negative sign on det(P) = −4.",
            "Incorrect — applies cubic power 3³ = 27 (valid only for 3×3 matrices, NOT 2×2!).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_9",
        topic = "Cramer's Rule Simultaneous System",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Cramer's Rule",
        cognitiveLevel = "Application",
        question = "Using Cramer's Rule on the system 3x + 2y = 12 and 2x − y = 1, find the exact value of y.",
        options = listOf("3", "2", "−3", "7/3"),
        correctIndex = 0,
        hint = "Compute D = det([[3, 2], [2, −1]]) and replace Column 2 with [12, 1] for D_y!",
        stepByStepSolution = "D = −3 − 4 = −7; D_y = 3(1) − 12(2) = 3 − 24 = −21 ⇒ y = (−21)/(−7) = 3 (and x = 2).",
        optionExplanations =
          listOf(
            "Correct! D_y / D = (−21)/(−7) = +3 (check: 3(2) + 2(3) = 12 and 2(2) − 3 = 1)!",
            "Incorrect — solves for x = 2 instead of y = 3.",
            "Incorrect — misses minus sign on D = −7 when computing (−21) ÷ 7.",
            "Incorrect — divides D / D_y upside down (and reverses sign) instead of D_y / D.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_10",
        topic = "Full 3×3 Cofactor Expansion",
        examType = "NECO",
        year = 2023,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO 3×3 Determinants",
        cognitiveLevel = "Analysis",
        question = "Evaluate det [[2, −1, 3], [0, 4, 1], [1, 2, 0]].",
        options = listOf("−17", "−19", "17", "−9"),
        correctIndex = 0,
        hint = "Expand along Row 1 using cofactor signs (+, −, +): +2|4 1; 2 0| − (−1)|0 1; 1 0| + 3|0 4; 1 2|.",
        stepByStepSolution = "2(0 − 2) + 1(0 − 1) + 3(0 − 4) = −4 − 1 − 12 = −17.",
        optionExplanations =
          listOf(
            "Correct! Alternating (+, −, +) signs produce −4 − 1 − 12 = −17!",
            "Incorrect — misses the sign on the middle cofactor −(−1) = +1 (getting −4 + 1? or −2 − 1 − 16).",
            "Incorrect — flips overall determinant sign.",
            "Incorrect — computes minor 0 − 4 incorrectly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_11",
        topic = "Composite 2D Linear Transformation",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB / WAEC Linear Transformations",
        cognitiveLevel = "Analysis",
        question = "Find the single matrix M representing 90° anticlockwise rotation R = [[0, −1], [1, 0]] FOLLOWED BY reflection S = [[0, 1], [1, 0]] across line y = x.",
        options = listOf(
          "[[1, 0], [0, −1]]",
          "[[−1, 0], [0, 1]]",
          "[[0, −1], [−1, 0]]",
          "[[0, 1], [1, 0]]",
        ),
        correctIndex = 0,
        hint = "R acts FIRST, S acts SECOND ⇒ place second matrix on the LEFT: M = S × R!",
        stepByStepSolution = "S · R = [[0, 1], [1, 0]] [[0, −1], [1, 0]] = [[1, 0], [0, −1]] (net reflection in the x-axis!).",
        optionExplanations =
          listOf(
            "Correct! Check point (1, 0): rotates 90° to (0, 1), reflects across y = x back to (1, 0); check (0, 1) → (−1, 0) → (0, −1)!",
            "Incorrect — reverses matrix order to R · S instead of S · R!",
            "Incorrect — adds or mis-multiplies entries of S and R.",
            "Incorrect — copies S directly without applying rotation R first.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_07_12",
        topic = "Transformation Area Scaling Visual",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated schematic problem aligned with WAEC Linear Transformations",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.MATRIX_AREA_TRANSFORMATION,
        question =
          "In the schematic above, matrix M = [[2, 1], [0, 3]] maps the unit square (area 1) onto a parallelogram. If instead a triangle of area 7 cm² is mapped by matrix N = [[−1, 2], [3, −2]], what is the area of the transformed image triangle?",
        options = listOf("28 cm²", "−28 cm²", "4 cm²", "14 cm²"),
        correctIndex = 0,
        hint = "Compute det(N) = (−1)(−2) − (2)(3), take absolute value |det(N)|, and multiply by 7 cm²!",
        stepByStepSolution = "det(N) = (+2) − 6 = −4 ⇒ Area scale factor = |det(N)| = 4 ⇒ Image Area = 4 × 7 = 28 cm².",
        optionExplanations =
          listOf(
            "Correct! |det(N)| = |2 − 6| = 4 scales 7 cm² to 28 cm² cleanly!",
            "Incorrect — forgets absolute value bars |det(N)| (geometric area is never negative!).",
            "Incorrect — forgets to multiply area scale factor 4 by initial area 7 cm².",
            "Incorrect — computes det(N) as −2 (only ad) instead of 2 − 6 = −4.",
          ),
      ),
    )
}
