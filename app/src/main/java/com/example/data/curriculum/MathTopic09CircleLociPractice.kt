package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 09
 * (Circle Theorems, Chord Symmetry, Tangents, Alternate Segment, Intersecting Chords & Loci).
 */
internal object MathTopic09CircleLociPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Distance Between Parallel Chords (Same Side vs Opposite Sides of O)",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "A circle of radius 13 cm contains two parallel chords AB = 24 cm and CD = 10 cm. Find the perpendicular distance between chords AB and CD when they lie on (a) OPPOSITE sides of the centre O, and (b) the SAME side of O.",
        steps =
          listOf(
            "Step 1 — Perpendicular from centre O bisects each chord: half-chord AM = 24/2 = 12 cm and half-chord CN = 10/2 = 5 cm.",
            "Step 2 — Apply Pythagoras to each right triangle: OM = √(13² − 12²) = √(169 − 144) = 5 cm; ON = √(13² − 5²) = √(169 − 25) = 12 cm.",
            "Step 3 (a) — Opposite sides of centre O: perpendicular distance = OM + ON = 5 + 12 = 17 cm.",
            "Step 4 (b) — Same side of centre O: perpendicular distance = |ON − OM| = 12 − 5 = 7 cm.",
          ),
        finalAnswer = "(a) 17 cm (opposite sides)   |   (b) 7 cm (same side)",
        examinerTrap =
          "Forgetting to halve 24 cm and 10 cm first, OR giving ONLY 17 cm when the question asks for 'same side' or 'two possible distances'!",
      ),
      WorkedExample(
        title = "Reflex Centre Angle vs Major Arc + Cyclic Quadrilateral Chain",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "Points P, Q, R, and S lie consecutively around a circle with centre O. If minor ∠QOS = 116° and QP = PS, find with explicit reasons (a) ∠QRS (on major arc) and (b) ∠QPS, and (c) ∠PQS.",
        steps =
          listOf(
            "Step 1 (a) — R sits on the major arc subtended by minor central ∠QOS: ∠QRS = ½ × 116° = 58° (∠ at centre = 2 × ∠ at circ.).",
            "Step 2 (b) — PQRS is a cyclic quadrilateral, so opposite angles add to 180°: ∠QPS = 180° − 58° = 122° (opp. ∠s of cyclic quad.). Note: 2 × 122° = 244° equals reflex ∠QOS = 360° − 116°!",
            "Step 3 (c) — Because QP = PS, ΔQPS is isosceles: ∠PQS = (180° − 122°)/2 = 29° (base ∠s of isos. Δ).",
          ),
        finalAnswer = "(a) ∠QRS = 58°   |   (b) ∠QPS = 122°   |   (c) ∠PQS = 29°",
        examinerTrap =
          "Halving minor 116° directly to get ∠QPS on the MINOR arc instead of checking that P sits on the opposite arc from R!",
      ),
      WorkedExample(
        title = "Tangent Kite (TA = TB), Radius 90° & Cyclic Exterior Angle",
        examSource = "JAMB / WAEC Core Circle Tangent Problem",
        problemStatement =
          "Tangents TA and TB from external point T touch a circle of centre O and radius 5 cm at A and B. If OT = 13 cm, find (a) tangent length TA, and (b) if ∠ATB = 46°, calculate circumference angle ∠ACB on the major arc AB.",
        steps =
          listOf(
            "Step 1 (a) — Radius meets tangent at 90°: ∠OAT = 90° ⇒ TA = √(OT² − OA²) = √(13² − 5²) = √144 = 12 cm (and TB = TA = 12 cm!).",
            "Step 2 (b) — In quadrilateral OATB, ∠OAT + ∠OBT = 90° + 90° = 180°, making OATB cyclic! Therefore ∠AOB = 180° − 46° = 134°.",
            "Step 3 (b) — Circumference angle on major arc AB = ½ × ∠AOB = ½ × 134° = 67°.",
          ),
        finalAnswer = "(a) TA = 12 cm   |   (b) ∠ACB = 67°",
        examinerTrap =
          "Treating chord AB as diameter or forgetting that ∠AOB + ∠ATB ALWAYS sums to 180° in a two-tangent kite!",
      ),
      WorkedExample(
        title = "Alternate Segment Theorem & External Tangent–Secant Power (PT² = PA · PB)",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Straight line XAY is tangent at A to circle ABC with ∠CAX = 52° and ∠BAY = 71°. Calculate ∠ACB and ∠ABC. (b) From external point P, tangent PT = 6 cm and secant PAB cuts the circle with PA = 4 cm. Find chord length AB.",
        steps =
          listOf(
            "Step 1 (a) — By Alternate Segment Theorem, tangent–chord angle ∠CAX equals opposite circumference angle ∠ABC = 52°, and ∠BAY equals opposite angle ∠ACB = 71°.",
            "Step 2 (a) — Verify vertex angle inside ΔABC: ∠BAC = 180° − 52° − 71° = 57° (matches straight tangent 180° − 52° − 71° = 57°!).",
            "Step 3 (b) — Apply Tangent–Secant Theorem using WHOLE secant PB = PA + AB: PT² = PA · PB ⇒ 6² = 4 · (4 + AB).",
            "Step 4 (b) — 36 = 16 + 4·AB ⇒ 4·AB = 20 ⇒ AB = 5 cm.",
          ),
        finalAnswer = "(a) ∠ACB = 71°, ∠ABC = 52°   |   (b) AB = 5 cm",
        examinerTrap =
          "Setting PT² = PA · AB (internal segment instead of WHOLE secant PB = PA + AB) returns false AB = 9 cm!",
      ),
      WorkedExample(
        title = "Compound Geometric Loci Intersection & Ruler-Compass Angle Construction",
        examSource = "JAMB / WAEC Loci & Constructions Synthesis",
        problemStatement =
          "(a) Describe the exact region of points P inside ΔABC that lie BOTH nearer to side AB than side AC AND at most 3 cm from vertex A. (b) Explain how to construct a 75° angle at corner A using ONLY a pair of compasses and unmarked straightedge.",
        steps =
          listOf(
            "Step 1 (a) — Points equidistant from intersecting rays AB and AC form the ANGLE BISECTOR of ∠BAC; staying strictly 'nearer to AB' restricts P to the half-wedge between ray AB and the bisector.",
            "Step 2 (a) — Points at distance ≤ 3 cm from fixed point A lie INSIDE OR ON the circle centred at A with radius 3 cm. Intersecting both inside ΔABC shades a circular sector bounded by AB, the angle bisector of ∠BAC, and radius arc r = 3 cm.",
            "Step 3 (b) — To construct 75° without a protractor, split 75° = 60° + 15° (or half of 60° + 90° = 150°): construct 60° equilateral arc first, construct 90° perpendicular at A, and bisect the 30° wedge between 60° and 90° cleanly to hit 60° + 15° = 75°!",
          ),
        finalAnswer = "(a) Sector between AB and bisector of ∠A within r ≤ 3 cm   |   (b) Bisect between 60° and 90° arcs",
        examinerTrap =
          "Confusing equidistant from two POINTS (Perpendicular bisector) with equidistant from two LINES (Angle bisector)!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Points A, B, C, D lie on a circle with centre O, and tangent TB touches the circle at B. Chord BD cuts AC inside the circle at X with AX = 6 cm, XC = 4 cm, and BX = 3 cm. Given minor ∠AOB = 104° and tangent-chord ∠DBT = 56° (with D opposite to A across chord BC), solve: (1) Major-arc angle ∠ACB, (2) Segment length XD, and (3) Diameter/Radius Theorem reason when AB passes through centre O.",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 9,
      hints =
        listOf(
          "Hint 1: ∠ACB sits on the major circumference opposite minor ∠AOB = 104° ⇒ halve 104°!",
          "Hint 2: Internal Intersecting Chords satisfy AX · XC = BX · XD (NOT addition!).",
          "Hint 3: Any chord passing through centre O is a DIAMETER, forcing its opposite circumference angle = 90° (angle in a semicircle).",
        ),
      expectedApproach =
        "Halve central ∠AOB for ∠ACB → equate chord products AX·XC = BX·XD → state Semicircle 90° theorem clearly.",
      completeSolution =
        "1. ∠ACB = ½ × 104° = 52° (∠ at centre = 2 × ∠ at circ.).\n" +
          "2. 6 × 4 = 3 × XD ⇒ XD = 24 / 3 = 8 cm.\n" +
          "3. If chord AB is a diameter passing through O, ∠ACB = 90° (angle in a semicircle).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Telecom Cell-Tower Triangulation & GNSS Geo-Fencing Loci",
        industryDomain = "Telecommunications & Satellite Navigation",
        narrative =
          "Pinpointing a mobile phone across Lagos or Abuja intersects circular distance loci (|PT| = r) from multiple base transceiver stations, while balancing equal-signal handover boundaries along perpendicular bisectors (|PA| = |PB|) between neighboring masts.",
        examConnection = "Demonstrates real-world intersection of circular distance loci and perpendicular bisectors.",
      ),
      RealLifeScenario(
        title = "Satellite Horizon Tangent Distance & Microwave Relay Sightlines",
        industryDomain = "Aerospace & Broadcast Engineering",
        narrative =
          "Because a grazing line-of-sight beam touches curved Earth tangentially at 90° to the radius (∠OPT = 90°), broadcast engineers calculate exact horizon reach PT = √((R + h)² − R²) using tangent-radius right triangles and Tangent–Secant power.",
        examConnection = "Directly mirrors JAMB/WAEC tangent-radius Pythagoras (OT² = r² + PT²) and external tangent equality TA = TB.",
      ),
      RealLifeScenario(
        title = "Sports Stadium Sightline Arcs & Semicircle Framing Cameras",
        industryDomain = "Architecture & Optical Design",
        narrative =
          "Seats arranged along a circular arc behind a goalposts chord always share the exact same viewing angle (Angles in the Same Segment Theorem), giving uniform perspective regardless of seat position along the curved tier.",
        examConnection = "Illustrates why angles subtended by chord AB stay equal everywhere along the same circular segment.",
      ),
      RealLifeScenario(
        title = "Mechanical Pipe Flanges, Spur Gears & Circular Cam Machining",
        industryDomain = "Mechanical & Structural Fabrication",
        narrative =
          "Locating the unknown centre of a broken cylindrical flange uses two arbitrary chords' perpendicular bisectors intersecting cleanly at O—directly applying the Perpendicular Bisector of a Chord Theorem in machine workshops.",
        examConnection = "Connects perpendicular bisector from centre O, half-chord Pythagoras, and compass-ruler constructions.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Angle at centre ∠AOB is ALWAYS twice ∠ACB regardless of whether C sits on the minor or major arc.",
        whyStudentsBelieveIt = "Applying 'Centre = 2 × Circumference' blindly without checking WHICH arc faces the central angle!",
        correctUnderstanding = "Central angle and circumference angle MUST face the SAME arc side! Thus MINOR ∠AOB pairs with MAJOR-arc ∠ACB; conversely, MINOR-arc ∠ADB pairs with REFLEX ∠AOB (= 360° − minor ∠AOB)!",
        avoidanceRule = "Highlight the exact arc AB first and place your arrows pointing from O and C onto that SAME shaded arc!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In external secants PAB and PCD (or tangent PT), PA · AB = PC · CD (multiplying inner segment by outside segment).",
        whyStudentsBelieveIt = "Confusing internal chord crossing (AX · XB = CX · XD) with external secant intersections.",
        correctUnderstanding = "External Secant / Tangent–Secant theorem ALWAYS multiplies the OUTSIDE length by the ENTIRE FULL length back to the far circle cut: PA · PB = PC · PD and PT² = PA · PB (where PB = PA + AB)!",
        avoidanceRule = "Anchor every measurement back to external point P: P-to-Near × P-to-FAR (never Near × Chord)! ",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Every 4-sided shape inside or overlapping a circle obeys Opposite Angles = 180° (even when one vertex sits at centre O!).",
        whyStudentsBelieveIt = "Seeing 4 vertices (such as O, A, C, B) and calling OACB a cyclic quadrilateral.",
        correctUnderstanding = "A quadrilateral is CYCLIC if and ONLY if ALL FOUR vertices sit strictly ON the circumference! If vertex O sits at the centre, OACB is a dart/arrowhead, NOT cyclic (unless ∠A + ∠B = 180°, as in tangent kite OATB where 90° + 90° = 180°!).",
        avoidanceRule = "Touch each of the 4 corners and check it sits ON the circular rim BEFORE applying Opposites = 180°!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Equidistant from two intersecting lines AB and AC is a perpendicular bisector.",
        whyStudentsBelieveIt = "Mixing up point-pair symmetry with line-pair symmetry under exam pressure.",
        correctUnderstanding = "Two FIXED POINTS A, B ⇒ Perpendicular Bisector of AB! Two CROSSING LINES AB, AC ⇒ Angle Bisector(s) of ∠BAC!",
        avoidanceRule = "Match nouns cleanly: '2 POINTS → Perpendicular Bisector'; '2 LINES → Angle Bisector'!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Abuja Borehole Siting Loci, Tangent Sightline & Major-Arc Verification",
      format = "Circle Geometry & Engineering Loci Specification Brief",
      nigerianScenario =
        "You are auditing angular sightlines on circular turbine rings using reflex vs minor central arcs, verifying tangent–chord stresses via the Alternate Segment Theorem, and locating equidistant pump sites between two fixed community boreholes.",
      stages =
        listOf(
          "Distinguish minor central arcs against major circumference vertices to prevent 2× reflex halving traps.",
          "Apply Tangent–Chord Alternate Segment equalities around perimeter contact joints.",
          "Select exact standard geometric loci for fixed point-pair vs line-pair distance constraints.",
        ),
      rubricCriteria =
        listOf(
          "Correctly pairs major-arc circumference vertex with half the minor central angle (and reflex for minor arc).",
          "Identifies opposite-segment inscribed angle equal to tangent-chord angle without taking 90°−θ wrongly.",
          "Distinguishes Perpendicular Bisector (2 fixed points) from Circle (1 point) and Angle Bisector (2 lines).",
        ),
      modelResponse =
        "1. Major arc ∠ACB = 110°/2 = 55°. 2. Alternate segment ∠ = ∠QPT = 64°. 3. Equidistant from two fixed boreholes A, B = Perpendicular bisector of segment AB.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_09_1",
            criterionTitle = "Centre vs Circumference Reflex Guardrail",
            prompt = "Points A, B, C lie on a circle with centre O such that minor ∠AOB = 110°. If C lies on the MAJOR arc AB, find ∠ACB.",
            options = listOf("55°", "110°", "125°", "220°"),
            correctIndex = 0,
            feedback = "Point C on major arc subtends half the minor centre angle: 110° / 2 = 55°.",
          ),
          ProjectVerificationTask(
            id = "vp_math_09_2",
            criterionTitle = "Alternate Segment Chord Tangent",
            prompt = "Tangent PT touches a circle at P with chord PQ making ∠QPT = 64°. Find the circumference angle subtended by PQ in the opposite segment.",
            options = listOf("26°", "64°", "116°", "128°"),
            correctIndex = 1,
            feedback = "By the Alternate Segment Theorem, angle between tangent and chord equals the angle in the alternate segment (64°).",
          ),
          ProjectVerificationTask(
            id = "vp_math_09_3",
            criterionTitle = "Equidistant Locus Selection",
            prompt = "Which geometric locus locates every point equidistant from TWO fixed water boreholes A and B?",
            options = listOf("Circle centred at A", "Perpendicular bisector of segment AB", "Angle bisector at A", "Tangent through B"),
            correctIndex = 1,
            feedback = "The perpendicular bisector of AB contains all points satisfying PA = PB.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Topic 09 toolkit: Perp from O bisects chord (r² = d² + (L/2)²), Centre = 2×Circumference (arc check!), Semicircle = 90°, Same Segment equal, Cyclic Opp = 180° & Ext = Opp Int, Tangent ⊥ Radius (TA = TB), Alt. Segment, Chords AX·XB = CX·XD, Secants PA·PB = PC·PD = PT², and 4 Loci.",
      symbolLegend =
        listOf(
          "Chord Bisection: d = √(r² − (L/2)²)   |   Parallel Chords Gap: d₁ + d₂ (opp) vs |d₁ − d₂| (same)",
          "Angle at Centre O = 2 × ∠ at Circumference   |   Diameter Angle in Semicircle = 90°",
          "Cyclic Quad: ∠A + ∠C = 180°   |   Exterior ∠ at C = Opposite Interior ∠A",
          "Tangents: ∠OAT = 90°,  TA = TB,  Tangent Kite ∠AOB + ∠ATB = 180°",
          "Power of Point: Crossing AX·XB = CX·XD   |   External Secants PA·PB = PC·PD = PT²",
          "Loci: 1 Pt→Circle • 2 Pts→Perp Bisector • 2 Lines→Angle Bisector • 1 Line→Parallel Rails",
        ),
      commonTraps =
        listOf(
          "Halving minor central angle instead of reflex central angle (360° − minor) when vertex sits on minor arc.",
          "Using PA · AB instead of WHOLE secant PA · (PA + AB) in external Tangent–Secant PT² = PA · PB!",
          "Treating arrow quad OACB (with centre O) as cyclic instead of circumference-only corners.",
          "Mixing up Perpendicular Bisector (equidistant from 2 points) with Angle Bisector (2 lines).",
        ),
      memoryAid =
        "CENTRE = 2×RIM (check same arc!), DIAMETER = 90°, CYCLIC OPP = 180°, TANGENT = 90° & EQUAL LENGTHS, SECANT = NEAR × WHOLE!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_09_1",
        topic = "Reflex Central Angle Guard",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.2 (Circle Theorems)",
        cognitiveLevel = "Comprehension",
        question = "Points P, Q, R lie on a circle with centre O such that minor-arc circumference angle ∠PQR = 110°. Find the obtuse (minor) central angle ∠POR.",
        options = listOf("140°", "220°", "55°", "110°"),
        correctIndex = 0,
        hint = "∠PQR = 110° is on the MINOR arc PR, so its matching central angle is REFLEX ∠POR = 2 × 110° = 220°; subtract from 360° for minor ∠POR!",
        stepByStepSolution = "Reflex ∠POR = 2 × 110° = 220° (∠ at centre = 2 × ∠ at circ.) ⇒ Minor obtuse ∠POR = 360° − 220° = 140°.",
        optionExplanations =
          listOf(
            "Correct! Reflex ∠POR = 220° subtends minor arc PR, leaving obtuse central ∠POR = 360° − 220° = 140°!",
            "Incorrect — reports reflex ∠POR = 220° instead of minor obtuse ∠POR!",
            "Incorrect — halves 110° instead of doubling (direction flipped!).",
            "Incorrect — assumes central angle equals circumference angle.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_2",
        topic = "Diameter Semicircle & Isosceles Radii",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Circle Geometry",
        cognitiveLevel = "Application",
        question = "AB is a diameter of circle centre O and point C lies on the circumference. If ∠CAB = 38°, find ∠CBA.",
        options = listOf("52°", "38°", "62°", "90°"),
        correctIndex = 0,
        hint = "Diameter AB forces ∠ACB = 90° (angle in a semicircle)!",
        stepByStepSolution = "∠ACB = 90° ⇒ ∠CBA = 180° − 90° − 38° = 52°.",
        optionExplanations =
          listOf(
            "Correct! Angle in semicircle ∠ACB = 90°, so 90° − 38° = 52° cleanly!",
            "Incorrect — sets ∠CBA = ∠CAB assuming AC = BC without evidence.",
            "Incorrect — arithmetic slip subtracting 90 + 38 from 180.",
            "Incorrect — reports semicircle right angle ∠ACB = 90° instead of ∠CBA.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_3",
        topic = "Two Parallel Chords Distance",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.2 (Chords)",
        cognitiveLevel = "Analysis",
        question = "Two parallel chords of lengths 16 cm and 12 cm lie on OPPOSITE sides of the centre of a circle of radius 10 cm. Find the perpendicular distance between the chords.",
        options = listOf("14 cm", "2 cm", "28 cm", "12 cm"),
        correctIndex = 0,
        hint = "Halve both chords (8 cm, 6 cm), find each distance from centre via Pythagoras r = 10 cm, and ADD them since chords sit on OPPOSITE sides!",
        stepByStepSolution = "d₁ = √(10² − 8²) = 6 cm; d₂ = √(10² − 6²) = 8 cm. Opposite sides ⇒ distance = 6 + 8 = 14 cm.",
        optionExplanations =
          listOf(
            "Correct! Centre distances 6 cm and 8 cm add on opposite sides to give 14 cm!",
            "Incorrect — subtracts 8 − 6 = 2 cm (true ONLY when both chords sit on the SAME side of O!).",
            "Incorrect — forgets to halve chord lengths or doubles 14 cm.",
            "Incorrect — reports only one chord length.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_4",
        topic = "Tangent Kite Angle Property",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Tangents to a Circle",
        cognitiveLevel = "Application",
        question = "Tangents TA and TB from external point T touch circle centre O at A and B. If ∠ATB = 54°, find ∠OAB inside triangle OAB.",
        options = listOf("27°", "54°", "63°", "126°"),
        correctIndex = 0,
        hint = "First find central ∠AOB = 180° − 54° = 126°, then use isosceles ΔOAB (OA = OB = r) to solve base ∠OAB!",
        stepByStepSolution = "In tangent kite OATB, ∠AOB = 180° − 54° = 126°. Since OA = OB, ∠OAB = (180° − 126°)/2 = 54°/2 = 27°!",
        optionExplanations =
          listOf(
            "Correct! ∠AOB = 126° inside isosceles ΔOAB gives ∠OAB = (180° − 126°)/2 = 27° (= ½∠ATB)!",
            "Incorrect — forgets to divide 54° by 2 for base angle ∠OAB.",
            "Incorrect — takes ½ × ∠AOB = 63° (which equals circumference angle ∠ACB, NOT ∠OAB!).",
            "Incorrect — reports central ∠AOB = 126° instead of ∠OAB.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_5",
        topic = "Cyclic Quad Exterior Angle",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.2 (Cyclic Quadrilaterals)",
        cognitiveLevel = "Recall",
        question = "PQRS is a cyclic quadrilateral in which ∠P = 78° and side QR is extended straight to E. Find the exterior angle ∠SRE.",
        options = listOf("78°", "102°", "156°", "90°"),
        correctIndex = 0,
        hint = "Exterior angle of ANY cyclic quadrilateral equals its OPPOSITE interior angle directly!",
        stepByStepSolution = "∠SRQ = 180° − 78° = 102° (opp. ∠s cyclic) ⇒ exterior ∠SRE = 180° − 102° = 78°.",
        optionExplanations =
          listOf(
            "Correct! Exterior angle at R equals opposite interior ∠P = 78° immediately!",
            "Incorrect — computes interior ∠SRQ = 102° rather than exterior ∠SRE.",
            "Incorrect — doubles ∠P = 156° mistakenly.",
            "Incorrect — assumes diameter angle.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_6",
        topic = "Tangent–Secant Power Theorem",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Intersecting Chords & Secants",
        cognitiveLevel = "Analysis",
        question = "From external point P, tangent PT measures 12 cm and secant PAB cuts the circle at A and B with external segment PA = 8 cm. Find chord length AB.",
        options = listOf("10 cm", "18 cm", "14 cm", "6 cm"),
        correctIndex = 0,
        hint = "Apply PT² = PA · PB where PB = PA + AB is the FULL length from P to far rim B!",
        stepByStepSolution = "12² = 8 · (8 + AB) ⇒ 144 = 64 + 8·AB ⇒ 8·AB = 80 ⇒ AB = 10 cm.",
        optionExplanations =
          listOf(
            "Correct! Whole secant PB = 144/8 = 18 cm, so inside chord AB = 18 − 8 = 10 cm!",
            "Incorrect — reports the ENTIRE secant length PB = 18 cm without subtracting PA = 8 cm!",
            "Incorrect — arithmetic slip solving 8·AB = 80.",
            "Incorrect — subtracts 12 − 8 falsely or uses ratio.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_7",
        topic = "Internal Intersecting Chords",
        examType = "NECO",
        year = 2021,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Circle Theorems",
        cognitiveLevel = "Application",
        question = "Chords AB and CD intersect inside a circle at X. If AX = 9 cm, XB = 4 cm, and CD = 15 cm, what are the lengths of CX and XD (take CX < XD)?",
        options = listOf("3 cm and 12 cm", "5 cm and 10 cm", "6 cm and 9 cm", "4 cm and 11 cm"),
        correctIndex = 0,
        hint = "Segments satisfy CX + XD = 15 AND product CX · XD = AX · XB = 36!",
        stepByStepSolution = "Product = 9 × 4 = 36 and Sum = 15 ⇒ x(15 − x) = 36 ⇒ x² − 15x + 36 = (x − 3)(x − 12) = 0 ⇒ 3 cm and 12 cm.",
        optionExplanations =
          listOf(
            "Correct! Check: 3 + 12 = 15 cm AND 3 × 12 = 36 = 9 × 4!",
            "Incorrect — sums to 15, yet product 5 × 10 = 50 ≠ 36!",
            "Incorrect — sums to 15, yet product 6 × 9 = 54 ≠ 36!",
            "Incorrect — sums to 15, yet product 4 × 11 = 44 ≠ 36!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_8",
        topic = "Two-Line Angle Bisector Locus",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.2 (Loci)",
        cognitiveLevel = "Recall",
        question = "What is the locus of a point P moving in a plane so that it remains strictly equidistant from TWO intersecting straight roads AB and AC?",
        options = listOf(
          "The bisector(s) of the angles between AB and AC",
          "The perpendicular bisector of segment BC",
          "A circle centred at intersection A",
          "Two lines parallel to AB and AC",
        ),
        correctIndex = 0,
        hint = "Distinguish fixed POINTS (perpendicular bisector) from intersecting LINES!",
        stepByStepSolution = "Any point equidistant from two crossing lines AB and AC lies strictly on the angle bisector(s) of ∠BAC.",
        optionExplanations =
          listOf(
            "Correct! Points equidistant from two crossing lines ALWAYS trace the angle bisectors!",
            "Incorrect — perpendicular bisector applies to two fixed POINTS, not intersecting lines.",
            "Incorrect — a circle maintains fixed distance from ONE single point A.",
            "Incorrect — parallel lines keep fixed distance from ONE straight line.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_9",
        topic = "Compass & Straightedge 75° Construction",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Geometric Constructions",
        cognitiveLevel = "Comprehension",
        question = "Using only a pair of compasses and an unmarked ruler, how is a 75° angle standardly constructed at vertex A?",
        options = listOf(
          "Construct 60° and 90° at A, then bisect the 30° angle between them",
          "Construct 90° and halve it twice cleanly",
          "Construct an equilateral 60° arc and double it",
          "Draw 120° and subtract 30° by folding",
        ),
        correctIndex = 0,
        hint = "75° = 60° + 15° = 60° + ½(90° − 60°)!",
        stepByStepSolution = "Bisecting the 30° gap between standard compass angles 60° and 90° adds 15° onto 60° to construct exact 75°.",
        optionExplanations =
          listOf(
            "Correct! 60° + ½(30°) = 60° + 15° = 75° cleanly using compasses alone!",
            "Incorrect — halving 90° twice gives 22.5°, not 75°.",
            "Incorrect — doubling 60° constructs 120°.",
            "Incorrect — 120° − 30° = 90°, not 75°.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_10",
        topic = "Compound Loci Bounded Region",
        examType = "JAMB",
        year = 2023,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 3.2 (Compound Loci)",
        cognitiveLevel = "Analysis",
        question = "In rectangle ABCD (AB = 8 cm, BC = 6 cm), point P moves inside ABCD such that AP ≤ 5 cm AND P lies strictly closer to B than to A. Which two geometric boundaries enclose region P?",
        options = listOf(
          "Inside or on circle (A, 5 cm) AND on the B-side of the perpendicular bisector of AB",
          "Outside circle (A, 5 cm) AND on the A-side of the perpendicular bisector of AB",
          "Inside circle (B, 5 cm) AND along the angle bisector of ∠ABC",
          "Between two lines parallel to BC spaced 5 cm apart",
        ),
        correctIndex = 0,
        hint = "The perpendicular bisector of AB separates points equidistant at 4 cm from A and B; combining with circle (A, 5 cm) selects the crescent region between 4 cm and 5 cm from A!",
        stepByStepSolution = "AP ≤ 5 cm keeps P inside or on circle centred at A (radius 5 cm); closer to B than A puts P on the B-side of the perpendicular bisector of AB (at 4 cm from A).",
        optionExplanations =
          listOf(
            "Correct! Intersection forms the crescent lens between the perpendicular bisector (x = 4 cm) and circle arc AP = 5 cm inside ABCD!",
            "Incorrect — flips BOTH inequalities backwards (gives AP > 5 cm and closer to A!).",
            "Incorrect — centres circle at B instead of A and replaces segment bisector with angle bisector.",
            "Incorrect — parallel lines describe distance from a line, not distance from point A or point-pair AB.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_11",
        topic = "Cyclic Quad & Same-Segment Chain",
        examType = "NECO",
        year = 2022,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC Circle Geometry",
        cognitiveLevel = "Analysis",
        question = "In cyclic quadrilateral PQRS, diagonals PR and QS intersect inside the circle with ∠QPR = 34°, ∠RPS = 46°, and ∠PRS = 42°. Calculate ∠PSQ.",
        options = listOf("58°", "42°", "80°", "100°"),
        correctIndex = 0,
        hint = "First sum ∠QPS = 34° + 46°, find opposite cyclic angle ∠QRS = 180° − ∠QPS, subtract ∠PRS = 42° to get ∠PRQ, then apply Same Segment on chord PQ!",
        stepByStepSolution = "∠QPS = 34° + 46° = 80° ⇒ opposite ∠QRS = 180° − 80° = 100° ⇒ ∠PRQ = 100° − 42° = 58° ⇒ ∠PSQ = ∠PRQ = 58° (same segment on chord PQ).",
        optionExplanations =
          listOf(
            "Correct! Opposite cyclic angle ∠QRS = 100° gives ∠PRQ = 58°, matching ∠PSQ on chord PQ!",
            "Incorrect — matches ∠PRS = 42° (which equals ∠PQS on chord PS, NOT ∠PSQ on chord PQ!).",
            "Incorrect — stops after computing ∠QPS = 80°.",
            "Incorrect — stops after finding total opposite angle ∠QRS = 100° without subtracting 42°.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_09_12",
        topic = "Alternate Segment Visual Diagram",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated schematic problem aligned with WAEC Alternate Segment Theorem",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.ALTERNATE_SEGMENT_AND_SECANT,
        question =
          "In the diagram above, straight line T–P–Y is tangent to the circle PQR at P, ∠QPY = 68°, and ∠PQR = 54°. Calculate the angle ∠QPR.",
        options = listOf("58°", "68°", "62°", "122°"),
        correctIndex = 0,
        hint = "Apply Alternate Segment Theorem to find ∠PRQ = ∠QPY = 68°, then sum angles inside ΔPQR = 180°!",
        stepByStepSolution = "By Alternate Segment Theorem, ∠PRQ = ∠QPY = 68° (and ∠RPT = ∠PQR = 54°). Therefore ∠QPR = 180° − (68° + 54°) = 180° − 122° = 58°.",
        optionExplanations =
          listOf(
            "Correct! Alternate segment gives ∠PRQ = 68°, leaving ∠QPR = 180° − 68° − 54° = 58° inside ΔPQR!",
            "Incorrect — copies tangent-chord ∠QPY = 68° directly as ∠QPR instead of opposite ∠PRQ!",
            "Incorrect — mis-subtracts 180° − 122° arithmetically as 62°.",
            "Incorrect — adds 68° + 54° = 122° without subtracting from 180°!",
          ),
      ),
    )
}
