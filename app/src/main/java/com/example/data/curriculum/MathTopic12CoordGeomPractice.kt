package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 12
 * (Coordinate Geometry: Midpoints, Gradients, Section Ratios, Line Equations, Angles & Circles).
 */
internal object MathTopic12CoordGeomPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Distance, Missing Endpoint & Parallelogram 4th Vertex",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) The distance between P(−2, 3) and Q(4, k) is 10 units with k < 0. Find k. (b) Vertices P(1, 2), Q(5, 4), and R(7, 9) form three consecutive corners of parallelogram PQRS. Find vertex S.",
        steps =
          listOf(
            "Step 1 (a) — Square both sides of the distance formula: (4 − (−2))² + (k − 3)² = 10² ⇒ 6² + (k − 3)² = 100.",
            "Step 2 (a) — Isolate (k − 3)² = 100 − 36 = 64 ⇒ k − 3 = ±8 ⇒ k = 11 or k = −5. Because k < 0 is required, select k = −5.",
            "Step 3 (b) — Diagonals PR and QS of parallelogram PQRS share the SAME midpoint: (P + R)/2 = (Q + S)/2 ⇒ S = P + R − Q.",
            "Step 4 (b) — Substitute coordinates: S = (1 + 7 − 5, 2 + 9 − 4) = (3, 7).",
          ),
        finalAnswer = "(a) k = −5   |   (b) S(3, 7)",
        examinerTrap =
          "Accepting k = 11 without checking constraint k < 0, or computing S = P + Q − R instead of matching opposite diagonal P + R = Q + S!",
      ),
      WorkedExample(
        title = "Internal Ratio Division, Centroid & Right-Angle Slope Proof",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Point M divides segment A(−3, 8) to B(7, −2) internally in ratio 2 : 3. Find M. (b) Show whether triangle with vertices P(1, 1), Q(4, 5), and R(−3, 4) is right-angled at P.",
        steps =
          listOf(
            "Step 1 (a) — Cross-multiply far ratio weights (n = 3 stays on A, m = 2 on B): x_M = (3(−3) + 2(7)) / (2 + 3) = (−9 + 14) / 5 = 5 / 5 = 1.",
            "Step 2 (a) — Apply same cross weights to y: y_M = (3(8) + 2(−2)) / 5 = (24 − 4) / 5 = 20 / 5 = 4 ⇒ M(1, 4).",
            "Step 3 (b) — Compute slopes meeting at P: m_PQ = (5 − 1) / (4 − 1) = 4/3; m_PR = (4 − 1) / (−3 − 1) = 3 / (−4) = −3/4.",
            "Step 4 (b) — Multiply gradients: m_PQ × m_PR = (4/3)(−3/4) = −1 ⇒ PQ ⊥ PR, proving ∠QPR = 90°!",
          ),
        finalAnswer = "(a) M(1, 4)   |   (b) Yes, m_PQ · m_PR = −1 ⇒ ∠QPR = 90°",
        examinerTrap =
          "Assigning ratio weight m = 2 directly to A instead of far endpoint B (which gives false (3, 2)), or dropping the minus sign in (−3 − 1) = −4!",
      ),
      WorkedExample(
        title = "Perpendicular Bisector of AB & Linear Intersection",
        examSource = "WAEC WASSCE-Style Paper 2 Full Solution",
        problemStatement =
          "Find the equation of the perpendicular bisector of the line joining A(−1, 5) and B(5, 1), and find the coordinates where this bisector meets the line 2x + y = 14.",
        steps =
          listOf(
            "Step 1 — Compute Midpoint M of AB (so bisector passes through it): M = ((−1 + 5)/2, (5 + 1)/2) = (2, 3).",
            "Step 2 — Compute gradient m_AB = (1 − 5) / (5 − (−1)) = −4 / 6 = −2/3. Flip sign and fraction: perpendicular slope m_perp = +3/2.",
            "Step 3 — Build line through M(2, 3) with m = 3/2: y − 3 = (3/2)(x − 2) ⇒ 2y − 6 = 3x − 6 ⇒ 3x − 2y = 0 (or y = 1.5x).",
            "Step 4 — Substitute y = (3/2)x into 2x + y = 14: 2x + (3/2)x = 14 ⇒ (7/2)x = 14 ⇒ x = 4, then y = (3/2)(4) = 6 ⇒ (4, 6).",
          ),
        finalAnswer = "Bisector: 3x − 2y = 0   |   Intersection: (4, 6)",
        examinerTrap =
          "Building the perpendicular line through endpoint A(−1, 5) instead of Midpoint M(2, 3), or omitting the negative reciprocal flip!",
      ),
      WorkedExample(
        title = "Acute Angle Between Two Lines & Point-to-Line Distance",
        examSource = "JAMB / WAEC Coordinate Geometry Problem",
        problemStatement =
          "(a) Find the acute angle between lines y = √3 x + 2 and y = (1/√3) x − 4. (b) Find the perpendicular distance from point (4, −2) to the line 5x − 12y − 5 = 0.",
        steps =
          listOf(
            "Step 1 (a) — Read slopes directly: m₁ = √3 and m₂ = 1/√3.",
            "Step 2 (a) — Apply angle formula tan α = |(m₁ − m₂) / (1 + m₁m₂)| = |(√3 − 1/√3) / (1 + √3 · (1/√3))| = |(2/√3) / 2| = 1/√3 ⇒ α = 30°.",
            "Step 3 (b) — Substitute x₀ = 4, y₀ = −2 into d = |ax₀ + by₀ + c| / √(a² + b²): numerator = |5(4) − 12(−2) − 5| = |20 + 24 − 5| = 39.",
            "Step 4 (b) — Denominator √(5² + (−12)²) = √(25 + 144) = 13 ⇒ d = 39 / 13 = 3 units.",
          ),
        finalAnswer = "(a) 30°   |   (b) 3 units",
        examinerTrap =
          "Evaluating 5(4) − 12(−2) as 20 − 24 = −4 instead of 20 + 24 = +44 inside the perpendicular distance numerator!",
      ),
      WorkedExample(
        title = "Non-Unit Circle Equation, Tangent, Normal & External Tangent Length",
        examSource = "WAEC WASSCE-Style Paper 2 Circle Synthesis",
        problemStatement =
          "A circle has equation 2x² + 2y² − 8x + 12y − 24 = 0. (a) Find its centre C and radius r. (b) Verify point P(5, 1) lies on the circle and find the equation of the TANGENT at P. (c) Find the tangent length from external point Q(10, 3) to the circle.",
        steps =
          listOf(
            "Step 1 (a) — Divide EVERY term by 2 FIRST: x² + y² − 4x + 6y − 12 = 0. Here 2g = −4 ⇒ g = −2, 2f = 6 ⇒ f = 3, c = −12.",
            "Step 2 (a) — Centre C(−g, −f) = (2, −3); Radius r = √(g² + f² − c) = √((−2)² + 3² − (−12)) = √(4 + 9 + 12) = √25 = 5.",
            "Step 3 (b) — Check CP² = (5 − 2)² + (1 − (−3))² = 3² + 4² = 25 = r² ✓. Gradient of radius CP is m_CP = (1 − (−3)) / (5 − 2) = 4/3 ⇒ m_tan = −3/4. Line at P(5, 1): y − 1 = (−3/4)(x − 5) ⇒ 4y − 4 = −3x + 15 ⇒ 3x + 4y − 19 = 0.",
            "Step 4 (c) — Compute CQ² = (10 − 2)² + (3 − (−3))² = 8² + 6² = 100. Tangent length L = √(CQ² − r²) = √(100 − 25) = √75 = 5√3 units.",
          ),
        finalAnswer = "(a) C(2, −3), r = 5   |   (b) 3x + 4y − 19 = 0   |   (c) 5√3 units",
        examinerTrap =
          "Extracting centre directly as (4, −6) BEFORE dividing 2x² + 2y²... by 2, or forgetting to subtract r² inside L = √(CQ² − r²)!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A circle has equation 2x² + 2y² − 8x + 12y − 6 = 0. Find: (a) its exact centre C and radius r, (b) the gradient and equation of the line passing through C perpendicular to 3x + 2y = 5, and (c) check whether point K(5, 1) lies inside, on, or outside this circle.",
      difficulty = "JAMB / WAEC Integrated Line & Circle Task",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Always normalize leading coefficient to 1 first — divide every term by 2 to get x² + y² − 4x + 6y − 3 = 0.",
          "Hint 2: Halve & negate x, y coefficients for Centre C(2, −3), then r = √(2² + (−3)² − (−3)) = √16 = 4.",
          "Hint 3: Line 3x + 2y = 5 has slope m₁ = −3/2 ⇒ perpendicular slope m₂ = +2/3 through (2, −3). Compare CK² with r² = 16!",
        ),
      expectedApproach =
        "Divide by 2 → Centre & Radius → Rewrite line to extract slope & flip −1/m → Compare Euclidean distance squared CK² against r².",
      completeSolution =
        "(a) Divide by 2: x² + y² − 4x + 6y − 3 = 0 ⇒ Centre C(2, −3), radius r = √(4 + 9 + 3) = √16 = 4.\n" +
          "(b) 3x + 2y = 5 ⇒ y = (−3/2)x + 5/2 ⇒ m₁ = −3/2 ⇒ m_perp = +2/3. Line through (2, −3): y − (−3) = (2/3)(x − 2) ⇒ 3y + 9 = 2x − 4 ⇒ 2x − 3y − 13 = 0.\n" +
          "(c) Distance squared CK² = (5 − 2)² + (1 − (−3))² = 9 + 16 = 25 > r² (= 16), so K(5, 1) lies strictly OUTSIDE the circle.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Lagos Estate Survey Grids & Orthogonal Access Roads",
        industryDomain = "Urban Planning & Civil Surveying",
        narrative =
          "Estate surveyors staking rectangular plots in Lekki and Abuja map street intersections on Cartesian eastings/northings and enforce m₁m₂ = −1 before pouring corner kerbs so cross-streets meet at crisp 90°.",
        examConnection = "Directly mirrors perpendicular line equations, intersection solving, and perpendicular bisectors.",
      ),
      RealLifeScenario(
        title = "Dispatch Geofencing Circles & Telecom Mast Coverage",
        industryDomain = "Geolocation Logistics & Telecoms",
        narrative =
          "Logistics platforms evaluate (x − a)² + (y − b)² ≤ r² to detect instantly whether a rider sits inside, right on the edge of, or outside a 5 km Lagos hub geofence around tower (a, b).",
        examConnection = "Uses point-vs-circle inequality evaluation (d² vs r²) and Euclidean distance.",
      ),
      RealLifeScenario(
        title = "Highway Off-Ramp Tangent Alignment & Sightline Clearance",
        industryDomain = "Highway Design & Civil Engineering",
        narrative =
          "Civil engineers align straight expressway slip roads along exact circular curve tangents at touchpoint P so vehicles transition smoothly at 90° to the radius without abrupt steering kinks.",
        examConnection = "Applies radius-tangent perpendicularity (m_tan = −1 / m_CP) and external tangent length √(CQ² − r²).",
      ),
      RealLifeScenario(
        title = "Emergency Hospital Ambulance Weighted Relay Hubs",
        industryDomain = "Healthcare Operations & Routing",
        narrative =
          "State emergency dispatch places ambulance transfer points along straight highway corridors using internal ratio formula (nx₁+mx₂)/(m+n) so travel times split proportionally between rural and city clinics.",
        examConnection = "Models internal division in ratio m : n and perpendicular shortest distance from a village to a main road.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "The centre of 2x² + 2y² − 8x + 12y − 6 = 0 is (4, −6).",
        whyStudentsBelieveIt = "Students immediately apply 'halve and negate' (−8 → +4, +12 → −6) without checking whether x² and y² have coefficient 1.",
        correctUnderstanding = "General circle formula x² + y² + 2gx + 2fy + c = 0 strictly requires leading coefficient 1 on x² and y²! Divide by 2 first to get x² + y² − 4x + 6y − 3 = 0 ⇒ Centre (2, −3).",
        avoidanceRule = "ALWAYS divide by the coefficient of x² and y² BEFORE extracting (−g, −f) or computing √(g² + f² − c).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To divide segment AB in ratio m : n, multiply point A by m and point B by n.",
        whyStudentsBelieveIt = "The phrase 'A to B in ratio m : n' tempts students to pair the first letter A with the first number m.",
        correctUnderstanding = "Point P sits m parts from A and n parts from B, so as m grows larger, P pulls closer toward B — meaning B carries weight m and A carries weight n: P = (nA + mB)/(m + n).",
        avoidanceRule = "Always cross-multiply FAR endpoint weights: weight n × A + weight m × B, divided by (m + n).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A line perpendicular to y = 3x + 2 simply has gradient m₂ = −3 (or +1/3).",
        whyStudentsBelieveIt = "Students remember only ONE of the two operations needed — either negating the sign OR inverting the fraction.",
        correctUnderstanding = "Orthogonal product m₁ · m₂ = −1 requires BOTH flipping upside down AND reversing the sign: m = 3/1 becomes m₂ = −1/3 (check product: 3 × (−1/3) = −1!).",
        avoidanceRule = "Two checks every time: Flip fraction + Flip sign, then verify m₁ × m₂ = −1.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When computing gradient m = (y₂ − y₁)/(x₂ − x₁), point order does not matter between numerator and denominator.",
        whyStudentsBelieveIt = "Because Δx and Δy are squared in distance d = √(Δx² + Δy²), students mistakenly think point order is also free inside slope fractions.",
        correctUnderstanding = "Distance squares differences so order cancels, whereas Slope divides WITHOUT squaring: writing (y₂ − y₁)/(x₁ − x₂) flips the sign of m completely!",
        avoidanceRule = "Lock one leading point (Point 2 − Point 1) on BOTH top and bottom of the gradient fraction.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Estate Street Grid, Perpendicular Bisector & Tower Geofence Audit",
      format = "Applied Survey Grid, Orthogonal Road & Circle Boundary Verification",
      nigerianScenario =
        "You are assisting a civil surveying team laying out an access road network and a telecom coverage boundary around a new Lekki residential estate grid.",
      stages =
        listOf(
          "Stage 1 — Perpendicular Bisector Gradient: Determine midpoint and orthogonal slope separating two boundary beacons A and B.",
          "Stage 2 — Midpoint Verification: Verify exact halfway coordinates across signed Easting/Northing survey pins P and Q.",
          "Stage 3 — Telecom Coverage Circle: Normalize circle equation to read tower centre (h, k) and broadcast radius r cleanly.",
        ),
      rubricCriteria =
        listOf(
          "Applies m_AB = (y₂ − y₁)/(x₂ − x₁) with consistent subtraction order and takes negative reciprocal −1/m_AB.",
          "Computes midpoint ((x₁ + x₂)/2, (y₁ + y₂)/2) accurately with signed integers.",
          "Extracts (−g, −f) and √(g² + f² − c) accurately by completing the square on circle equations.",
        ),
      modelResponse =
        "Stage 1: Through A(2, 1) and B(6, 5), m_AB = (5 − 1)/(6 − 2) = +1, so perpendicular bisector gradient m_perp = −1/1 = −1.\n" +
          "Stage 2: Midpoint of P(−4, 7) and Q(8, −3) is ((−4 + 8)/2, (7 + (−3))/2) = (4/2, 4/2) = (2, 2).\n" +
          "Stage 3: Circle x² + y² − 6x + 4y − 12 = 0 completes to (x − 3)² + (y + 2)² = 12 + 9 + 4 = 25 ⇒ Centre (3, −2), Radius r = 5.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_12_1",
            criterionTitle = "Perpendicular Bisector Equation",
            prompt = "Points A(2, 1) and B(6, 5) mark street corners. Find the gradient of the perpendicular bisector of AB.",
            options = listOf("+1", "−1", "+2", "−1/2"),
            correctIndex = 1,
            feedback = "m_AB = (5 − 1)/(6 − 2) = +1; perpendicular negative reciprocal = −1.",
          ),
          ProjectVerificationTask(
            id = "vp_math_12_2",
            criterionTitle = "Point-to-Line Midpoint",
            prompt = "Find midpoint M along segment from P(−4, 7) to Q(8, −3).",
            options = listOf("(2, 2)", "(4, 4)", "(6, −5)", "(−6, 5)"),
            correctIndex = 0,
            feedback = "M = ((−4 + 8)/2, (7 − 3)/2) = (2, 2).",
          ),
          ProjectVerificationTask(
            id = "vp_math_12_3",
            criterionTitle = "Circle Centre & Radius Extraction",
            prompt = "Read centre (h, k) and radius r from x² + y² − 6x + 4y − 12 = 0.",
            options = listOf("(3, −2), r = 5", "(−3, 2), r = 5", "(3, −2), r = 25", "(6, −4), r = √12"),
            correctIndex = 0,
            feedback = "Complete squares: (x − 3)² + (y + 2)² = 12 + 9 + 4 = 25 → centre (3, −2), r = 5.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "d=√(Δx²+Δy²); Mid=((x₁+x₂)/2,(y₁+y₂)/2); Ratio P=(nA+mB)/(m+n); m₁=m₂(∥), m₁m₂=−1(⊥); tanα=|(m₁−m₂)/(1+m₁m₂)|; Circle (x−a)²+(y−b)²=r².",
      symbolLegend =
        listOf(
          "m = (y₂−y₁)/(x₂−x₁) = tan θ",
          "Dist(P to ax+by+c=0) = |ax₀+by₀+c|/√(a²+b²)",
          "x²+y²+2gx+2fy+c=0 ⇒ C(−g,−f), r=√(g²+f²−c)",
          "Tangent at (x₁,y₁) ⊥ Radius CP",
        ),
      commonTraps =
        listOf(
          "Extracting (−g, −f) BEFORE dividing 2x² + 2y²... by leading coefficient 2",
          "Reversing weights in internal ratio division (n stays on A, m on B!)",
          "Negating slope WITHOUT taking reciprocal (3 → −3 instead of −1/3)",
          "Building perpendicular bisector through endpoint A instead of Midpoint M",
        ),
      memoryAid = "Halve & Flip Sign for Centre; Flip Fraction & Sign for 90° Slope!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_12_1",
        topic = "Distance & Midpoint",
        examType = "JAMB",
        year = 2022,
        question = "Find the exact distance |AB| and midpoint M between points A(−2, 4) and B(4, −4).",
        options = listOf("d = 10, M(1, 0)", "d = 10, M(3, −4)", "d = √52, M(1, 0)", "d = 14, M(1, 0)"),
        correctIndex = 0,
        hint = "Δx = 4 − (−2) = 6 and Δy = −4 − 4 = −8; midpoint averages coordinates.",
        stepByStepSolution =
          "Distance d = √((4 − (−2))² + (−4 − 4)²) = √(6² + (−8)²) = √(36 + 64) = 10. Midpoint M = ((−2 + 4)/2, (4 + (−4))/2) = (1, 0).",
        optionExplanations =
          listOf(
            "Correct! d = √(6² + (−8)²) = 10 and Midpoint = ((−2+4)/2, (4−4)/2) = (1, 0).",
            "(3, −4) computes half the difference ((x₂−x₁)/2, (y₂−y₁)/2) instead of averaging sums.",
            "√52 miscalculates Δx as 4 − 2 = 2 instead of 4 − (−2) = 6.",
            "14 adds |Δx| + |Δy| = 6 + 8 directly instead of taking hypotenuse √(6² + 8²).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_2",
        topic = "Missing Endpoint from Midpoint",
        examType = "WAEC",
        year = 2023,
        question = "If M(3, −2) is the midpoint of the line joining P(1, 4) and Q(x, y), find the coordinates of Q.",
        options = listOf("(5, −8)", "(2, 1)", "(5, 0)", "(4, −6)"),
        correctIndex = 0,
        hint = "Set (1 + x)/2 = 3 and (4 + y)/2 = −2, or use Q = 2M − P.",
        stepByStepSolution = "(1 + x)/2 = 3 ⇒ x = 6 − 1 = 5; (4 + y)/2 = −2 ⇒ y = −4 − 4 = −8 ⇒ Q(5, −8).",
        optionExplanations =
          listOf(
            "Correct! 2(3) − 1 = 5 and 2(−2) − 4 = −8, giving Q(5, −8).",
            "(2, 1) wrongly finds the midpoint OF P(1,4) and M(3,−2) instead of treating M as the midpoint.",
            "(5, 0) computes 2(−2) + 4 = 0 by adding instead of subtracting +4.",
            "(4, −6) simply adds M + P or doubles M without subtracting P.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_3",
        topic = "Internal Ratio Division",
        examType = "JAMB",
        year = 2021,
        question = "Point R divides the segment joining A(2, −1) to B(7, 9) internally in the ratio 2 : 3. What are the coordinates of R?",
        options = listOf("(5, 5)", "(4, 3)", "(4.5, 4)", "(3, 4)"),
        correctIndex = 1,
        hint = "Cross-multiply far weights: n = 3 stays on A(2, −1) and m = 2 stays on B(7, 9), divided by (2 + 3) = 5!",
        stepByStepSolution =
          "x_R = (3(2) + 2(7)) / (2 + 3) = (6 + 14) / 5 = 20 / 5 = 4; y_R = (3(−1) + 2(9)) / 5 = (−3 + 18) / 5 = 15 / 5 = 3 ⇒ (4, 3).",
        optionExplanations =
          listOf(
            "(5, 5) swaps the weights — applying 2 to A and 3 to B ((4 + 21)/5 = 5)!",
            "Correct! R = ((3·2 + 2·7)/5, (3·(−1) + 2·9)/5) = (4, 3).",
            "(4.5, 4) computes the 1:1 midpoint of A and B instead of 2:3 ratio division.",
            "(3, 4) reverses the x and y coordinates of R.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_4",
        topic = "Collinear Points",
        examType = "NECO",
        year = 2021,
        question = "If points (1, 2), (3, 6), and (5, k) lie on the same straight line, find the value of k.",
        options = listOf("8", "9", "10", "12"),
        correctIndex = 2,
        hint = "Points are collinear when the gradient between the first pair equals the gradient between the second pair.",
        stepByStepSolution = "m = (6 − 2) / (3 − 1) = 4 / 2 = 2. Setting (k − 6) / (5 − 3) = 2 ⇒ k − 6 = 4 ⇒ k = 10.",
        optionExplanations =
          listOf(
            "8 adds +2 to y = 6 while x steps by +2, assuming slope 1 instead of slope 2.",
            "9 takes the average of 6 and 12 or miscomputes (k − 6)/2.",
            "Correct! Gradient m = 2 ⇒ y increases by 2×(5 − 3) = 4 from y = 6 to k = 10.",
            "12 multiplies y = 6 by 2 blindly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_5",
        topic = "Parallel Lines Parameter",
        examType = "JAMB",
        year = 2022,
        question = "If the straight lines kx − 3y + 1 = 0 and 4x − 2y + 5 = 0 are parallel, find the value of k.",
        options = listOf("6", "2", "−6", "3/2"),
        correctIndex = 0,
        hint = "Rewrite both into y = mx + c form first and equate their gradients (m₁ = m₂).",
        stepByStepSolution =
          "Line 1: 3y = kx + 1 ⇒ m₁ = k/3. Line 2: 2y = 4x + 5 ⇒ m₂ = 4/2 = 2. For parallel lines, k/3 = 2 ⇒ k = 6.",
        optionExplanations =
          listOf(
            "Correct! Slopes k/3 and 4/2 = 2 match when k = 6.",
            "2 equates k directly to m₂ = 2 without multiplying by 3.",
            "−6 flips a sign when transposing kx − 3y.",
            "3/2 uses perpendicular product (k/3)(2) = −1 without minus or solves k/3 = 1/2.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_6",
        topic = "Perpendicular Line Equation",
        examType = "WAEC",
        year = 2022,
        question = "Find the equation of the line passing through (2, −1) perpendicular to 2x + 3y = 6.",
        options = listOf("3x − 2y − 8 = 0", "2x + 3y − 1 = 0", "3x + 2y − 4 = 0", "3x − 2y + 8 = 0"),
        correctIndex = 0,
        hint = "Gradient of 2x + 3y = 6 is m₁ = −2/3; perpendicular gradient is m₂ = +3/2.",
        stepByStepSolution =
          "2x + 3y = 6 ⇒ y = (−2/3)x + 2 (m₁ = −2/3). Perpendicular m₂ = +3/2. Line through (2, −1): y − (−1) = (3/2)(x − 2) ⇒ 2y + 2 = 3x − 6 ⇒ 3x − 2y − 8 = 0.",
        optionExplanations =
          listOf(
            "Correct! m₂ = +3/2 through (2, −1) yields 2y + 2 = 3x − 6 ⇒ 3x − 2y − 8 = 0.",
            "2x + 3y − 1 = 0 is the PARALLEL line through (2, −1), not perpendicular!",
            "3x + 2y − 4 = 0 flips the fraction (3/2) without flipping its negative sign.",
            "3x − 2y + 8 = 0 subtracts (−1) incorrectly as y − 1 instead of y − (−1) = y + 1.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_7",
        topic = "Perpendicular Bisector",
        examType = "WAEC",
        year = 2023,
        question = "Find the equation of the perpendicular bisector of the line segment joining A(−2, 1) and B(4, 5).",
        options = listOf("3x + 2y − 9 = 0", "2x − 3y + 7 = 0", "3x + 2y + 4 = 0", "3x − 2y + 3 = 0"),
        correctIndex = 0,
        hint = "Compute BOTH the midpoint M of AB AND the negative reciprocal gradient −1/m_AB.",
        stepByStepSolution =
          "Midpoint M = ((−2 + 4)/2, (1 + 5)/2) = (1, 3). Gradient m_AB = (5 − 1)/(4 − (−2)) = 4/6 = 2/3 ⇒ m_perp = −3/2. Line through (1, 3): y − 3 = (−3/2)(x − 1) ⇒ 2y − 6 = −3x + 3 ⇒ 3x + 2y − 9 = 0.",
        optionExplanations =
          listOf(
            "Correct! Passes through Midpoint (1, 3) with m_perp = −3/2: 3(1) + 2(3) − 9 = 0.",
            "2x − 3y + 7 = 0 keeps gradient +2/3 (parallel to AB) instead of taking −1/m_AB = −3/2.",
            "3x + 2y + 4 = 0 runs perpendicular through endpoint A(−2, 1) instead of Midpoint (1, 3)!",
            "3x − 2y + 3 = 0 omits the minus sign on m_perp (taking +3/2).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_8",
        topic = "Angle Between Two Lines",
        examType = "JAMB",
        year = 2020,
        question = "Calculate the acute angle between the two straight lines y = √3 x − 2 and y = (1/√3) x + 4.",
        options = listOf("15°", "30°", "45°", "60°"),
        correctIndex = 1,
        hint = "Plug m₁ = √3 and m₂ = 1/√3 into tan α = |(m₁ − m₂) / (1 + m₁m₂)|.",
        stepByStepSolution =
          "tan α = |(√3 − 1/√3) / (1 + √3 · (1/√3))| = |((3 − 1)/√3) / (1 + 1)| = |(2/√3) / 2| = 1/√3 ⇒ α = 30°.",
        optionExplanations =
          listOf(
            "15° uses tan⁻¹(2 − √3) or subtracts wrong reference angles.",
            "Correct! tan α = (2/√3) / 2 = 1/√3, whose exact acute angle is 30°.",
            "45° corresponds to tan α = 1 rather than 1/√3.",
            "60° ignores the denominator (1 + m₁m₂ = 2) or flips numerator 2/√3 wrongly to √3.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_9",
        topic = "Point-to-Line Distance",
        examType = "WAEC",
        year = 2019,
        question = "Find the shortest perpendicular distance from the point (3, 1) to the straight line 4x + 3y + 5 = 0.",
        options = listOf("2 units", "4 units", "5 units", "20 units"),
        correctIndex = 1,
        hint = "Use d = |ax₀ + by₀ + c| / √(a² + b²) with a = 4, b = 3, c = 5.",
        stepByStepSolution =
          "d = |4(3) + 3(1) + 5| / √(4² + 3²) = |12 + 3 + 5| / √25 = 20 / 5 = 4 units.",
        optionExplanations =
          listOf(
            "2 units omits the constant +5 or mis-sums numerator.",
            "Correct! |12 + 3 + 5| / √(16 + 9) = 20 / 5 = 4 units.",
            "5 units uses the denominator √(4² + 3²) as the final distance.",
            "20 units forgets to divide the numerator by √(a² + b²) = 5!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_10",
        topic = "General Circle Equation",
        examType = "JAMB",
        year = 2023,
        question = "Find the centre and radius of the circle 3x² + 3y² − 12x + 18y − 36 = 0.",
        options = listOf("Centre (2, −3), r = 5", "Centre (6, −9), r = √153", "Centre (−2, 3), r = 5", "Centre (2, −3), r = √13"),
        correctIndex = 0,
        hint = "Divide the ENTIRE equation by 3 first so x² and y² have coefficient 1!",
        stepByStepSolution =
          "Dividing by 3 gives x² + y² − 4x + 6y − 12 = 0. So g = −2, f = 3, c = −12 ⇒ Centre (−g, −f) = (2, −3), and r = √((−2)² + 3² − (−12)) = √(4 + 9 + 12) = √25 = 5.",
        optionExplanations =
          listOf(
            "Correct! Normalizing by ÷3 gives x²+y²−4x+6y−12=0 ⇒ Centre (2, −3), r = √25 = 5.",
            "Centre (6, −9) skips dividing by 3 before halving −12 and +18!",
            "Centre (−2, 3) forgets to negate g and f.",
            "Radius √13 drops the −c = −(−12) = +12 term inside the square root.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_11",
        topic = "External Tangent Length",
        examType = "NECO",
        year = 2022,
        question = "Find the exact length of the tangent drawn from external point P(6, 9) to the circle x² + y² − 2x + 6y − 15 = 0.",
        options = listOf("5 units", "12 units", "13 units", "√194 units"),
        correctIndex = 1,
        hint = "Centre C(1, −3) and r² = 1² + (−3)² − (−15) = 25. Then use right triangle L = √(CP² − r²), or substitute (6, 9) directly into √S(x₀, y₀)!",
        stepByStepSolution =
          "Centre C = (1, −3) and r² = 1 + 9 + 15 = 25 (r = 5). Distance CP² = (6 − 1)² + (9 − (−3))² = 5² + 12² = 169. Tangent length L = √(169 − 25) = √144 = 12 units.",
        optionExplanations =
          listOf(
            "5 units is the radius r of the circle, not the external tangent segment.",
            "Correct! Right triangle CPR gives L = √(CP² − r²) = √(13² − 5²) = 12 units.",
            "13 units is the hypotenuse distance CP from centre to P before subtracting r²!",
            "√194 adds CP² + r² = 169 + 25 instead of subtracting r² = 25.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_12_12",
        topic = "Tangent Equation from Circle Diagram",
        examType = "WAEC",
        year = 2022,
        question = "The coordinate schematic shows a circle with centre C(2, −1) and radius r = 5 passing through boundary point P(5, 3). Find the equation of the tangent to the circle at P.",
        options = listOf("3x + 4y − 27 = 0", "4x − 3y − 11 = 0", "3x − 4y − 3 = 0", "3x + 4y − 2 = 0"),
        correctIndex = 0,
        hint = "First compute radius slope m_CP = (3 − (−1))/(5 − 2) = 4/3, then flip and negate for m_tan through P(5, 3).",
        stepByStepSolution =
          "Radius slope m_CP = (3 − (−1)) / (5 − 2) = 4/3. Because tangent ⊥ radius, m_tan = −3/4. Passing through P(5, 3): y − 3 = (−3/4)(x − 5) ⇒ 4y − 12 = −3x + 15 ⇒ 3x + 4y − 27 = 0.",
        diagramSpec = QuestionDiagramSpec.COORDINATE_CIRCLE_TANGENT_LINE,
        optionExplanations =
          listOf(
            "Correct! m_CP = 4/3 gives m_tan = −3/4 through P(5, 3) ⇒ 3x + 4y − 27 = 0.",
            "4x − 3y − 11 = 0 is the NORMAL line connecting C(2, −1) and P(5, 3), not the tangent!",
            "3x − 4y − 3 = 0 inverts m_CP without flipping to negative sign.",
            "3x + 4y − 2 = 0 puts the perpendicular line through Centre C(2, −1) instead of touchpoint P(5, 3).",
          ),
      ),
    )
}
