package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 08
 * (Parallel Lines, Triangles, Quadrilaterals, Polygons, Congruence & Similarity Scaling).
 */
internal object MathTopic08PolygonsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Parallel Transversals & Auxiliary 'Elbow' Parallel Line Construction",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Two parallel girders PQ and RS run horizontally rightward. A steel brace runs from P down to interior joint T and back to S, forming ∠QPT = 38° and ∠RST = 52°. Find ∠PTS. (b) Two co-interior angles between another pair of parallel tracks are (3x − 10)° and (2x + 40)°. Solve for x.",
        steps =
          listOf(
            "Step 1 (a) — Construct an auxiliary horizontal ray TX strictly parallel to both PQ and RS passing rightward through elbow vertex T.",
            "Step 2 (a) — Upper Z-pattern (PQ ∥ TX): alternate interior ∠PTX = ∠QPT = 38° (alt. ∠s, PQ ∥ TX).",
            "Step 3 (a) — Lower Z-pattern (TX ∥ RS): alternate interior ∠STX = ∠RST = 52° (alt. ∠s, TX ∥ RS) ⇒ total ∠PTS = 38° + 52° = 90°.",
            "Step 4 (b) — Co-interior C-angles between parallel rails are supplementary (= 180°): (3x − 10) + (2x + 40) = 180 ⇒ 5x + 30 = 180 ⇒ 5x = 150 ⇒ x = 30°.",
          ),
        finalAnswer = "(a) ∠PTS = 90°   |   (b) x = 30°",
        examinerTrap =
          "Attempting to subtract 52° − 38° without drawing the auxiliary parallel ray TX through T, or setting C-angles equal instead of summing to 180°!",
      ),
      WorkedExample(
        title = "Regular Polygon Ratio Shortcut, Irregular Angle Sum & Diagonal Count",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) Each interior angle of a regular polygon is FOUR times its exterior angle. Find its number of sides n, interior sum, and number of diagonals. (b) The interior angles of an irregular hexagon are (x + 10)°, (2x − 5)°, (2x + 15)°, (3x − 20)°, (x + 35)°, and (2x + 25)°. Find x.",
        steps =
          listOf(
            "Step 1 (a) — At any vertex, Interior + Exterior = 180°. Let exterior angle = e ⇒ 4e + e = 180° ⇒ 5e = 180° ⇒ e = 36°.",
            "Step 2 (a) — Number of sides n = 360° / 36° = 10 sides (Decagon). Interior sum = (10 − 2) × 180° = 1,440°; diagonals = 10(10 − 3)/2 = 35.",
            "Step 3 (b) — Hexagon total interior sum = (6 − 2) × 180° = 720°.",
            "Step 4 (b) — Add all six angles: (1 + 2 + 2 + 3 + 1 + 2)x + (10 − 5 + 15 − 20 + 35 + 25) = 11x + 60 = 720 ⇒ 11x = 660 ⇒ x = 60°.",
          ),
        finalAnswer = "(a) n = 10, Sum = 1,440°, Diagonals = 35   |   (b) x = 60°",
        examinerTrap =
          "Solving ((n−2)180)/n = 4(360/n) algebraically wastes precious UTME time — linear vertex sum (4e + e = 180°) takes 5 seconds!",
      ),
      WorkedExample(
        title = "Isosceles Exterior Angle Theorem & Triangle Inequality Integer Count",
        examSource = "JAMB / WAEC Core Triangle Geometry Problem",
        problemStatement =
          "(a) In ΔABC, side AB = AC and BC is produced to D so that exterior angle ∠ACD = 128°. Calculate vertex angle ∠BAC. (b) Two metal rods measure 7 cm and 11 cm. How many distinct integer lengths c can form a closed non-degenerate triangle?",
        steps =
          listOf(
            "Step 1 (a) — Angles on straight line BCD sum to 180°: interior base ∠ACB = 180° − 128° = 52°.",
            "Step 2 (a) — Base angles of isosceles ΔABC are equal: ∠ABC = ∠ACB = 52°. By Exterior Angle Theorem (∠ACD = ∠ABC + ∠BAC): ∠BAC = 128° − 52° = 76°.",
            "Step 3 (b) — Triangle Inequality restricts third side c strictly between difference and sum: |11 − 7| < c < 11 + 7 ⇒ 4 < c < 18.",
            "Step 4 (b) — Valid integer lengths run from c = 5 cm up to c = 17 cm inclusive: count = 17 − 5 + 1 = 13 triangles.",
          ),
        finalAnswer = "(a) ∠BAC = 76°   |   (b) 13 valid integer lengths",
        examinerTrap =
          "Includings boundary endpoints c = 4 or c = 18 fails: 7 + 4 = 11 lies flat on a zero-area straight line rather than forming a triangle!",
      ),
      WorkedExample(
        title = "Rhombus Diagonal Bisection & Step-by-Step Formal WAEC Angle Proof",
        examSource = "WAEC WASSCE-Style Paper 2 Proof Problem",
        problemStatement =
          "PQRS is a rhombus whose diagonals PR and QS intersect at O. Given ∠QPS = 64°, compute with explicit geometric reasons (a) ∠PQR, (b) ∠QPR, and (c) ∠PQO.",
        steps =
          listOf(
            "Step 1 (a) — Opposite sides PS ∥ QR in a rhombus: co-interior angles satisfy ∠PQR + ∠QPS = 180° (co-int. ∠s, PS ∥ QR) ⇒ ∠PQR = 180° − 64° = 116°.",
            "Step 2 (b) — Diagonals of a rhombus bisect every corner vertex angle: ∠QPR = ½ × ∠QPS = ½ × 64° = 32° (diagonal bisects corner angle of rhombus).",
            "Step 3 (c) — Diagonal QS bisects ∠PQR ⇒ ∠PQO = ½ × 116° = 58°. Cross-check ΔPQO: diagonals meet at ∠POQ = 90° (perpendicular diagonals of rhombus) ⇒ 32° + 58° + 90° = 180°.",
          ),
        finalAnswer = "(a) ∠PQR = 116°   |   (b) ∠QPR = 32°   |   (c) ∠PQO = 58°",
        examinerTrap =
          "Assuming a general parallelogram bisects corner angles (false — ONLY Rhombus and Square diagonals bisect interior corner angles!).",
      ),
      WorkedExample(
        title = "Nested Similar Triangle DE ∥ BC Trapezium Area & 2D–3D Similarity Scaling",
        examSource = "JAMB / WAEC Synthesis Worked Problem",
        problemStatement =
          "(a) In ΔABC, point D lies on AB and E on AC with DE ∥ BC, AD = 6 cm, DB = 3 cm, and DE = 8 cm. Find BC and Area(trapezium DBCE) if Area(ΔADE) = 28 cm². (b) Two similar cylindrical tanks have surface areas 18 m² and 50 m². If the smaller tank holds 540 L, find the larger capacity.",
        steps =
          listOf(
            "Step 1 (a) — Compare whole triangle ΔABC ~ ΔADE (AAA by corr. ∠s, DE ∥ BC): total side AB = AD + DB = 6 + 3 = 9 cm ⇒ linear scale k = AB/AD = 9/6 = 3/2.",
            "Step 2 (a) — Parallel base scales by full ratio k: BC = 8 × (3/2) = 12 cm. Area scales by k² = (3/2)² = 9/4 ⇒ Area(ΔABC) = 28 × (9/4) = 63 cm².",
            "Step 3 (a) — Trapezium DBCE = Whole − Top = 63 − 28 = 35 cm² (never scale DB directly as a similar triangle!).",
            "Step 4 (b) — From Surface Area ratio k² = 50/18 = 25/9, extract linear ratio first: k = √(25/9) = 5/3. Cube to get volume ratio k³ = 125/27 ⇒ Larger capacity = 540 × (125/27) = 20 × 125 = 2,500 L.",
          ),
        finalAnswer = "(a) BC = 12 cm, Area(DBCE) = 35 cm²   |   (b) 2,500 L",
        examinerTrap =
          "Two classic fatal traps: using segment ratio DB/AD = 3/6 instead of full AB/AD = 9/6 for base BC, and multiplying volume directly by area ratio 25/9 instead of taking √ to find k first!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A roof truss forms triangle ΔABC with horizontal tie DE ∥ BC (D on AB, E on AC) where AD = 4 cm, DB = 2 cm, and ΔADE has area 16 cm². Meanwhile, the main roof joint meets a regular 12-sided polygon flange. Solve three steps: (1) Find the ratio Area(ΔABC) : Area(ΔADE), (2) Find Area(trapezium DBCE), and (3) Compute ONE interior angle of the regular 12-sided flange.",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: Add segments AB = AD + DB = 4 + 2 = 6 cm first so k = AB / AD = 6/4 = 3/2; then square k².",
          "Hint 2: Multiply Area(ΔADE) by k² to get Area(ΔABC), then subtract Area(ΔADE) to isolate trapezium DBCE!",
          "Hint 3: For the regular 12-gon, compute Exterior = 360° / 12 = 30°, then Interior = 180° − 30°.",
        ),
      expectedApproach =
        "Compute full side AB → square k for total Area(ΔABC) → subtract ΔADE for DBCE → apply 180° − 360°/n for regular 12-gon.",
      completeSolution =
        "1. AB = 4 + 2 = 6 cm ⇒ k = 6/4 = 3/2 ⇒ Area(ΔABC) : Area(ΔADE) = k² = 9 : 4.\n" +
          "2. Area(ΔABC) = 16 × (9/4) = 36 cm² ⇒ Area(trapezium DBCE) = 36 − 16 = 20 cm².\n" +
          "3. Regular 12-gon: Exterior = 360°/12 = 30° ⇒ Interior = 180° − 30° = 150°.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Honeycomb Hexagons & Regular Ceramic Floor Tiling",
        industryDomain = "Architecture, Interior Design & Biology",
        narrative =
          "Bees construct regular hexagonal wax cells (120° interior angles) and builders lay equilateral triangles (60°), squares (90°), or hexagons (120°) because ONLY those three regular interior angles divide 360° evenly around a flat vertex with zero waste gaps.",
        examConnection = "Directly tests vertex tessellation condition (360° mod interior angle = 0) and polygon angle formulas.",
      ),
      RealLifeScenario(
        title = "Steel Roof Trusses, Warren Bridges & Third Mainland Girder Bracing",
        industryDomain = "Structural & Civil Engineering",
        narrative =
          "Unlike four-sided frames that shear sideways under wind load, triangles obey rigid SSS congruence so their shape cannot deform without stretching a steel strut—making triangulated trusses with parallel top/bottom chords standard across Nigerian bridges.",
        examConnection = "Connects SSS triangle rigidity, parallel transversal Z/F/C angles, and co-interior gusset plates.",
      ),
      RealLifeScenario(
        title = "Land Surveying, CAD Maps & Scale Architectural Models",
        industryDomain = "Surveying, GIS & Urban Planning",
        narrative =
          "When an Abuja estate plot on a 1 : 2,000 architectural plan measures 30 cm², engineers must square the linear factor (2,000² = 4,000,000) to calculate actual ground acreage accurately rather than multiplying linearly by 2,000.",
        examConnection = "Mirrors JAMB/WAEC k → k² area map scaling and similar right-triangle survey reductions.",
      ),
      RealLifeScenario(
        title = "Industrial Packaging & Cylindrical Drum Volume Scaling",
        industryDomain = "Manufacturing & Logistics",
        narrative =
          "Doubling every dimension of a plastic lubricant jerrycan doubles label height (k = 2), quadruples label plastic sheet area (k² = 4), and multiplies liquid storage volume eightfold (k³ = 8), directly governing shipping weight and material cost.",
        examConnection = "Reinforces simultaneous k, k², and k³ proportional scaling across 1D lengths, 2D areas, and 3D capacities.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "In ΔABC with parallel cut DE ∥ BC, base ratio DE/BC equals segment ratio AD/DB.",
        whyStudentsBelieveIt = "Confusing the Intercept Theorem side-segment ratio (AD/DB = AE/EC) with the triangle similarity base ratio.",
        correctUnderstanding = "Triangles ΔADE and ΔABC share vertex A! Therefore base DE/BC compares the SMALL triangle side AD against the WHOLE triangle side AB = AD + DB (never just the bottom leg DB!).",
        avoidanceRule = "Always write BOTH triangle names ΔADE ~ ΔABC before setting ratios: DE/BC = AD/(AD + DB)!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When a polygon exterior angle is given, dividing 360° by the INTERIOR angle gives the number of sides n.",
        whyStudentsBelieveIt = "Using the formula n = 360°/e blindly without checking whether the problem gave interior or exterior angle.",
        correctUnderstanding = "ONLY exterior angles of a convex polygon sum to 360°! Always convert interior → exterior via e = 180° − int FIRST, then compute n = 360° / e.",
        avoidanceRule = "Underline whether the given angle is INTERIOR or EXTERIOR before touching 360°!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "If two triangles share two sides and one non-included angle (SSA), or all three angles (AAA), they are congruent.",
        whyStudentsBelieveIt = "Assuming any three matching measurements force identical triangles.",
        correctUnderstanding = "AAA guarantees only SIMILARITY (zoomed shapes with scaled sides). SSA creates two distinct valid triangles (ambiguous case)! True congruence requires SSS, SAS (angle strictly BETWEEN the two sides), ASA/AAS, or RHS.",
        avoidanceRule = "Trace the vertex order: check that the angle in SAS sits strictly AT the meeting corner of both equal sides!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Doubling a solid's surface area ratio (or scaling linear sides by k) scales its volume by k (or k²).",
        whyStudentsBelieveIt = "Forgetting to match dimension power 1 (length k), 2 (area k²), and 3 (volume/mass k³), especially when bridging Area ↔ Volume.",
        correctUnderstanding = "Volume always cubes linear k (k³) while Area squares k (k²). When given an Area ratio A₁ : A₂, you MUST take square root √(A₁/A₂) = k FIRST before cubing k³ for Volume!",
        avoidanceRule = "Draw a 3-step ladder on rough work: Area (k²) → √ → Length (k) → cube → Volume (k³)!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Roof Truss, Parallel Girder Bracing & Tile Polygon Engineering Audit",
      format = "Structural Geometry & Polygon Angle Specification Brief",
      nigerianScenario =
        "You are verifying angular stability on an industrial warehouse steel roof truss: confirming parallel girder co-interior clearances, computing regular 12-sided flange joint angles, and certifying polygon interior/exterior design ratios before fabrication.",
      stages =
        listOf(
          "Compute regular polygon side counts and total interior sums cleanly via exterior angle e = 360° / n.",
          "Solve algebraic co-interior transversal brace equations between parallel roof girders.",
          "Translate interior-to-exterior angle design ratios directly into side counts n.",
        ),
      rubricCriteria =
        listOf(
          "Accurately converts exterior angle to polygon side count n and applies (n − 2) × 180°.",
          "Correctly sets co-interior C-angles between parallel girders equal to 180°.",
          "Uses linear vertex relationship (Int + Ext = 180°) on ratio problems without algebraic stalls.",
        ),
      modelResponse =
        "1. n = 360°/30° = 12 ⇒ Sum = (12−2)×180° = 1,800°. 2. Co-interior (2x+10)+(x+20)=180 ⇒ 3x=150 ⇒ x=50. 3. 5e+e=180° ⇒ e=30° ⇒ n=12.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_08_1",
            criterionTitle = "Regular Polygon Side Count",
            prompt = "An exterior angle of a regular roof-tile polygon measures 30°. Calculate total interior angle sum.",
            options = listOf("1,440°", "1,800°", "2,160°", "1,080°"),
            correctIndex = 1,
            feedback = "n = 360° / 30° = 12 sides; sum = (12 − 2) × 180° = 1,800°.",
          ),
          ProjectVerificationTask(
            id = "vp_math_08_2",
            criterionTitle = "Parallel Transversal Co-Interior Angle",
            prompt = "Two parallel girders crossed by a diagonal brace form consecutive interior (co-interior) angles (2x + 10)° and (x + 20)°. Find x.",
            options = listOf("30", "50", "60", "150"),
            correctIndex = 1,
            feedback = "Co-interior angles sum to 180°: 3x + 30 = 180 → 3x = 150 → x = 50.",
          ),
          ProjectVerificationTask(
            id = "vp_math_08_3",
            criterionTitle = "Polygon Interior Ratio",
            prompt = "Each interior angle of a regular polygon is 5 times its exterior angle. Find number of sides.",
            options = listOf("6", "10", "12", "15"),
            correctIndex = 2,
            feedback = "5e + e = 180° → e = 30° → n = 360° / 30° = 12.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Topic 08 toolkit: Parallel Z (Alt =) / F (Corr =) / C (Co-int = 180°), Triangle Ext = Opp₁ + Opp₂, |a−b| < c < a+b, Polygon Sum = (n−2)180°, Ext Sum = 360°, Diagonals = n(n−3)/2, Congruence (SSS/SAS/ASA/RHS), and Similarity k → Area k² → Volume k³.",
      symbolLegend =
        listOf(
          "Z = Alternate (Equal)   |   F = Corresponding (Equal)   |   C = Co-interior (Sum = 180°)",
          "Triangle: a + b > c,  Ext ∠ = Opp Int₁ + Opp Int₂,  Midpoint DE = ½BC (DE ∥ BC)",
          "Convex Polygon: Int Sum = (n − 2)×180° = (2n − 4) rt ∠s   |   All Ext ∠s Sum = 360°",
          "Regular n-gon: Ext = 360°/n,  Int = 180° − 360°/n,  Diagonals = n(n − 3)/2",
          "Congruence: SSS, SAS (included ∠), ASA/AAS, RHS  (AAA = similar ONLY; SSA invalid!)",
          "Similarity Ratio: Length k  ⇒  Area k²  ⇒  Volume k³   (DE ∥ BC ⇒ DE/BC = AD/(AD + DB))",
        ),
      commonTraps =
        listOf(
          "Using AD/DB instead of full AD/(AD + DB) for parallel base DE/BC inside ΔABC.",
          "Applying Area(DBCE) directly via similarity instead of subtracting Area(ΔABC) − Area(ΔADE).",
          "Solving n = 360°/Interior instead of finding Exterior = 180° − Interior first.",
          "Confusing diagonal bisection rules across quadrilaterals (ONLY Rhombus/Square bisect corner angles).",
        ),
      memoryAid =
        "Z-F-C on PARALLEL lines, EXTERIOR = 360°/n shortcut, MID-CUT needs FULL side (AD+DB), and √ Area before Cubing to Volume!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_08_1",
        topic = "Polygon Sides from Interior Sum",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.1 (Polygons)",
        cognitiveLevel = "Recall",
        question = "The sum of the interior angles of a convex polygon is 1,080°. Find the number of sides.",
        options = listOf("6", "7", "8", "9"),
        correctIndex = 2,
        hint = "Use Interior Sum = (n − 2) × 180° = 1,080°.",
        stepByStepSolution = "n − 2 = 1,080 / 180 = 6 ⇒ n = 6 + 2 = 8 sides (Octagon).",
        optionExplanations =
          listOf(
            "Incorrect — computes n − 2 = 6 and stops without adding back 2!",
            "Incorrect — arithmetic misdivision of 1,080 by 180.",
            "Correct! (8 − 2) × 180° = 6 × 180° = 1,080° cleanly!",
            "Incorrect — gives nonagon (sum 1,260°).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_2",
        topic = "Parallel Transversal Co-Interior Angles",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Plane Geometry",
        cognitiveLevel = "Application",
        question = "Two co-interior (allied) angles lying between parallel lines are (3x − 10)° and (2x + 40)°. Find x.",
        options = listOf("25°", "30°", "36°", "40°"),
        correctIndex = 1,
        hint = "Co-interior C-angles between parallel rails add to 180°.",
        stepByStepSolution = "(3x − 10) + (2x + 40) = 180 ⇒ 5x + 30 = 180 ⇒ 5x = 150 ⇒ x = 30°.",
        optionExplanations =
          listOf(
            "Incorrect — drops one negative sign and solves 5x = 125 mistakenly.",
            "Correct! Substituting x = 30° gives 80° + 100° = 180° cleanly!",
            "Incorrect — adds 30 instead of subtracting: 5x = 180 instead of 150.",
            "Incorrect — sets 3x + 2x = 200.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_3",
        topic = "Convex Polygon Exterior Sum",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.1 (Exterior Angles)",
        cognitiveLevel = "Comprehension",
        question = "The five exterior angles of an irregular pentagon are x°, 2x°, 2x°, 3x°, and 2x°. Find the value of x.",
        options = listOf("24°", "36°", "45°", "72°"),
        correctIndex = 1,
        hint = "The exterior angles of ANY convex polygon (whether regular or irregular) ALWAYS sum to 360°!",
        stepByStepSolution = "x + 2x + 2x + 3x + 2x = 10x = 360° ⇒ x = 36°.",
        optionExplanations =
          listOf(
            "Incorrect — divides 360 by 15 or confuses with interior sum formula.",
            "Correct! 10x = 360° gives x = 36° cleanly!",
            "Incorrect — divides 360 by 8 instead of 10.",
            "Incorrect — reports the largest single angle 2x = 72° (or divides 540° improperly).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_4",
        topic = "Regular Polygon Diagonals",
        examType = "NECO",
        year = 2022,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Polygon Geometry",
        cognitiveLevel = "Analysis",
        question = "Each interior angle of a regular polygon measures 144°. How many diagonals can be drawn inside this polygon?",
        options = listOf("35", "20", "45", "10"),
        correctIndex = 0,
        hint = "First find sides n via Exterior = 180° − 144° = 36° ⇒ n = 360°/36°; then apply diagonals = n(n − 3)/2!",
        stepByStepSolution = "e = 36° ⇒ n = 360°/36° = 10 (decagon) ⇒ Diagonals = 10(10 − 3)/2 = 70/2 = 35.",
        optionExplanations =
          listOf(
            "Correct! A decagon (n = 10) has 10(7)/2 = 35 diagonals!",
            "Incorrect — evaluates diagonals for an octagon (n = 8) instead of decagon.",
            "Incorrect — computes n(n − 1)/2 = 45 (includes the 10 outer sides alongside diagonals!).",
            "Incorrect — stops at the side count n = 10 without computing diagonals.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_5",
        topic = "Auxiliary Parallel Elbow Construction",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Parallel Transversals",
        cognitiveLevel = "Application",
        question = "Two horizontal parallel rails PQ and RS both extend rightward (Q east of P, S east of R). Point T lies strictly between the rails such that ∠QPT = 42° and ∠RST = 63° both open rightward toward Q and S. Calculate acute/obtuse interior angle ∠PTS.",
        options = listOf("105°", "75°", "21°", "255°"),
        correctIndex = 0,
        hint = "Draw an auxiliary horizontal line TX rightward parallel to PQ and RS and apply Z-alternate angles twice!",
        stepByStepSolution = "∠PTX = ∠QPT = 42° (alt. ∠s) and ∠STX = ∠RST = 63° (alt. ∠s) ⇒ ∠PTS = 42° + 63° = 105°.",
        optionExplanations =
          listOf(
            "Correct! Auxiliary line TX splits ∠PTS cleanly into two Z-angles summing to 42° + 63° = 105°!",
            "Incorrect — subtracts 105° from 180° needlessly.",
            "Incorrect — subtracts 63° − 42° = 21° instead of summing.",
            "Incorrect — gives the reflex exterior angle 360° − 105° = 255° instead of interior ∠PTS.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_6",
        topic = "Isosceles Exterior Angle",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.1 (Triangles)",
        cognitiveLevel = "Comprehension",
        question = "An exterior angle formed by producing the base of an isosceles triangle measures 118°. Find the size of the VERTEX angle.",
        options = listOf("56°", "62°", "64°", "118°"),
        correctIndex = 0,
        hint = "First find each inside base angle = 180° − 118°, double it for both base angles, and subtract from 180°!",
        stepByStepSolution = "Interior base angle = 180° − 118° = 62°. Vertex angle = 180° − 2(62°) = 180° − 124° = 56° (also check 118° − 62° = 56°).",
        optionExplanations =
          listOf(
            "Correct! Base angles are 62° each, leaving 180° − 124° = 56° at the vertex!",
            "Incorrect — stops after finding ONE base angle (62°) instead of the vertex angle.",
            "Incorrect — mis-subtracts 180° − 118° as 64° or misdoubles.",
            "Incorrect — copies exterior 118° directly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_7",
        topic = "Triangle Inequality Bound",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.1 (Triangle Sides)",
        cognitiveLevel = "Analysis",
        question = "Two sides of a triangle measure 6 cm and 10 cm. Which of the following lengths CANNOT be the third side?",
        options = listOf("4 cm", "5 cm", "12 cm", "15 cm"),
        correctIndex = 0,
        hint = "Apply |a − b| < c < a + b strictly (equality collapses the triangle flat!).",
        stepByStepSolution = "|10 − 6| < c < 10 + 6 ⇒ 4 < c < 16. At c = 4 cm, 6 + 4 = 10 fails strict inequality a + b > c.",
        optionExplanations =
          listOf(
            "Correct! 4 + 6 = 10 only stretches along a straight segment with zero area—NOT a valid triangle!",
            "Incorrect — 5 cm satisfies 4 < 5 < 16 cleanly (6 + 5 > 10).",
            "Incorrect — 12 cm satisfies 4 < 12 < 16 cleanly.",
            "Incorrect — 15 cm satisfies 4 < 15 < 16 cleanly (6 + 10 > 15).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_8",
        topic = "Quadrilateral Diagonal Symmetry",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Quadrilaterals",
        cognitiveLevel = "Comprehension",
        question = "Which quadrilateral ALWAYS has diagonals that bisect each other at 90° AND bisect all four interior corner angles, without forcing corner angles to be 90°?",
        options = listOf("Rhombus", "Rectangle", "Kite", "Parallelogram"),
        correctIndex = 0,
        hint = "Compare diagonal properties: Parallelogram bisects; Rectangle makes diagonals equal; Kite hits 90° but bisects only ONE diagonal.",
        stepByStepSolution = "A Rhombus has equal sides, perpendicular bisecting diagonals (90°), AND corner-angle bisection while corners remain acute/obtuse.",
        optionExplanations =
          listOf(
            "Correct! Rhombus diagonals cross at 90°, bisect each other, and bisect every corner vertex angle!",
            "Incorrect — Rectangle diagonals are equal and bisect each other, but do NOT cross at 90° or bisect corners (corners are forced 90°).",
            "Incorrect — Kite diagonals cross at 90°, yet only the main axis bisects the other diagonal (not mutual bisection!).",
            "Incorrect — General Parallelogram diagonals bisect each other, NOT at 90° and NOT bisecting vertex angles.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_9",
        topic = "Congruence vs Similarity Tests",
        examType = "NECO",
        year = 2023,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC Congruence Proofs",
        cognitiveLevel = "Analysis",
        question = "Triangles PQR and XYZ satisfy PQ = XY, QR = YZ, and ∠P = ∠X. Why does this NOT guarantee ΔPQR ≡ ΔXYZ?",
        options = listOf(
          "SSA (non-included angle) allows two distinct triangles",
          "AAA guarantees only scaled similarity, never congruence",
          "Right-angle RHS applies strictly to equilateral triangles",
          "Corresponding sides must always be strictly horizontal",
        ),
        correctIndex = 0,
        hint = "Notice ∠P lies opposite QR rather than BETWEEN equal sides PQ and QR!",
        stepByStepSolution = "Side-Side-Angle (SSA) lacks the included angle ∠Q = ∠Y required by SAS and permits an ambiguous acute/obtuse second triangle.",
        optionExplanations =
          listOf(
            "Correct! Because ∠P sits outside PQ and QR (SSA), the swinging side QR can meet PR at two distinct points!",
            "Incorrect — true about AAA, yet this prompt gave two sides and one angle (SSA), not three angles (AAA)!",
            "Incorrect — RHS requires a 90° angle, hypotenuse, and leg; it has nothing to do with equilateral triangles.",
            "Incorrect — congruence is completely invariant to rotation and orientation.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_10",
        topic = "Polygon Tessellation Condition",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.1 (Polygons)",
        cognitiveLevel = "Application",
        question = "Which regular polygon CANNOT tessellate (tile) a flat floor edge-to-edge by itself without leaving angular gaps?",
        options = listOf("Regular Pentagon", "Equilateral Triangle", "Square", "Regular Hexagon"),
        correctIndex = 0,
        hint = "Compute one interior angle of each shape and test whether 360° divides evenly by that angle!",
        stepByStepSolution = "Regular pentagon interior angle = 180° − 360°/5 = 108°. Since 360° ÷ 108° = 3.33... (leaves a 36° gap), pentagons cannot tile alone!",
        optionExplanations =
          listOf(
            "Correct! Three pentagons make 3 × 108° = 324° leaving an unfillable 36° wedge!",
            "Incorrect — 60° × 6 = 360° tiles seamlessly.",
            "Incorrect — 90° × 4 = 360° tiles seamlessly.",
            "Incorrect — 120° × 3 = 360° tiles seamlessly (honeycomb pattern).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_11",
        topic = "2D Area to 3D Volume Similarity Scaling",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Similarity Scaling",
        cognitiveLevel = "Analysis",
        question = "Two geometrically similar water bottles have curved surface areas in the ratio 9 : 25. If the smaller bottle holds 540 mL, find the capacity of the larger bottle.",
        options = listOf("2,500 mL", "1,500 mL", "900 mL", "3,000 mL"),
        correctIndex = 0,
        hint = "Surface Area ratio gives k² = 25/9 ⇒ take √ first to get linear k = 5/3, then CUBE k³ for volume!",
        stepByStepSolution = "k² = 25/9 ⇒ k = 5/3 ⇒ Volume ratio k³ = 125/27 ⇒ Larger capacity = 540 × (125/27) = 20 × 125 = 2,500 mL.",
        optionExplanations =
          listOf(
            "Correct! Extracting k = 5/3 then cubing to k³ = 125/27 scales 540 mL cleanly to 2,500 mL (2.5 L)!",
            "Incorrect — scales volume by area ratio k² = 25/9 (540 × 25/9 = 1,500 mL) instead of cubing k!",
            "Incorrect — scales volume by linear ratio k = 5/3 (540 × 5/3 = 900 mL)!",
            "Incorrect — mis-multiplies 540 × 125/27 arithmetically.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_08_12",
        topic = "Nested Parallel-Base Triangle & Trapezium Area Visual",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated schematic problem aligned with WAEC Similarity & Parallel Cuts",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.SIMILAR_TRIANGLE_PARALLEL_BASE,
        question =
          "In the diagram above, DE ∥ BC cuts triangle ABC with AD = 4 cm, DB = 2 cm, and DE = 6 cm. If Area(ΔADE) = 16 cm², calculate the area of trapezium DBCE.",
        options = listOf("20 cm²", "36 cm²", "24 cm²", "8 cm²"),
        correctIndex = 0,
        hint = "Find total side AB = 4 + 2 = 6 cm ⇒ k = AB/AD = 6/4 = 3/2 ⇒ compute Area(ΔABC) = 16 × k² and SUBTRACT Area(ΔADE)!",
        stepByStepSolution = "AB = 4 + 2 = 6 cm; ΔABC ~ ΔADE with k = 6/4 = 3/2 ⇒ Area(ΔABC) = 16 × (3/2)² = 16 × 9/4 = 36 cm² ⇒ Area(trapezium DBCE) = 36 − 16 = 20 cm².",
        optionExplanations =
          listOf(
            "Correct! Full triangle Area(ΔABC) = 36 cm², so subtracting top ΔADE (16 cm²) leaves trapezium DBCE = 20 cm²!",
            "Incorrect — reports the ENTIRE triangle Area(ΔABC) = 36 cm² without subtracting the upper 16 cm² triangle!",
            "Incorrect — scales area linearly by k = 3/2 (16 × 3/2 = 24 cm²) instead of k²!",
            "Incorrect — computes (DB/AD)² incorrectly or takes half of 16.",
          ),
      ),
    )
}
