package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian/industry context,
 * misconception diagnostics, applied cargo-rigging project (3 bespoke checks), cheat sheet,
 * and 12 original exam-style Mastery Quiz items with per-option rationales for [PhysicsTopic02Vectors].
 */
object PhysicsTopic02VectorsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Parallelogram Law at an Acute Angle (Magnitude & Direction)",
        examSource = "JAMB / WAEC-Style Worked Problem (Foundation)",
        problemStatement =
          "Two tugboats pull a barge away from a jetty using cables exerting forces F₁ = 6.0 N and F₂ = 10.0 N (scale model) with an angle of 60° between their lines of action. Calculate (a) the magnitude of the resultant force R and (b) the angle α that R makes with the 6.0 N force.",
        steps =
          listOf(
            "Step 1 (Parallelogram Cosine Rule — M1): Since 60° is the angle between vector tails, use R = √(F₁² + F₂² + 2F₁F₂ cos θ).",
            "Step 2 (Substitute Values — M1): R = √(6.0² + 10.0² + 2(6.0)(10.0) cos 60°). Recall cos 60° = 0.5.",
            "Step 3 (Evaluate Magnitude — A1): R = √(36 + 100 + 60) = √196 = 14.0 N.",
            "Step 4 (Direction Angle α from F₁ — M1): tan α = (F₂ sin θ) / (F₁ + F₂ cos θ) = (10.0 sin 60°) / (6.0 + 10.0 cos 60°) = (10 × 0.8660) / (6 + 5) = 8.660 / 11 = 0.7873.",
            "Step 5 (Inverse Tangent — A1): α = tan⁻¹(0.7873) ≈ 38.2° from the 6.0 N force (notice α > 30°, so R leans closer to the larger 10.0 N force!).",
          ),
        finalAnswer = "(a) R = 14.0 N   |   (b) α = 38.2° from the 6.0 N force",
        examinerTrap =
          "Using −2F₁F₂ cos 60° gives √76 ≈ 8.72 N, which is the vector DIFFERENCE |F₁ − F₂|, not the resultant! Use + when θ is measured between tails.",
      ),
      WorkedExample(
        title = "Inclined Plane Resolution & Angle-to-Vertical Trap",
        examSource = "WAEC WASSCE-Style Worked Problem (Intermediate)",
        problemStatement =
          "(a) A wooden crate of weight 80 N rests on a smooth ramp inclined at 30° to the horizontal. Resolve its weight into components parallel and perpendicular to the ramp. (b) A separate rope pulls an anchor with 100 N at 30° to the VERTICAL. Find its horizontal and vertical components.",
        steps =
          listOf(
            "Step 1 (Parallel down-slope weight — M1/A1): W_∥ = W sin 30° = 80 × 0.5 = 40.0 N acting down the slope.",
            "Step 2 (Perpendicular into-slope weight — M1/A1): W_⊥ = W cos 30° = 80 × (√3 / 2) = 40√3 ≈ 69.3 N into the plane (balanced by normal reaction N = 69.3 N).",
            "Step 3 (Sanity check): √(40² + (40√3)²) = √(1600 + 4800) = √6400 = 80 N ✓.",
            "Step 4 (Angle measured from vertical — M1/A1): For the 100 N rope at 30° to vertical, vertical is ADJACENT: F_y = 100 cos 30° = 50√3 ≈ 86.6 N. Horizontal is OPPOSITE: F_x = 100 sin 30° = 50.0 N.",
          ),
        finalAnswer = "(a) W_∥ = 40.0 N, W_⊥ = 69.3 N   |   (b) F_x = 50.0 N, F_y = 86.6 N",
        examinerTrap =
          "Never assume 'F_x is always F cos θ'! When the angle touches the vertical axis, cos belongs to F_y and sin belongs to F_x.",
      ),
      WorkedExample(
        title = "Three Coplanar Forces via Signed Component Summation & Bearing",
        examSource = "WAEC Paper 2-Style Worked Problem (Analytical Table)",
        problemStatement =
          "Three coplanar concurrent forces act at a steel ring: F₁ = 20 N at 60° North of East, F₂ = 16 N due West, and F₃ = 12 N due South. Determine the magnitude and three-figure compass bearing of (a) their resultant R and (b) their equilibrant E.",
        steps =
          listOf(
            "Step 1 (Define Axes — B1): Take East as +x (West as −x) and North as +y (South as −y).",
            "Step 2 (Resolve Each Force — M1): F₁: x = +20 cos 60° = +10.00 N, y = +20 sin 60° = +17.32 N. F₂: x = −16.00 N, y = 0.00 N. F₃: x = 0.00 N, y = −12.00 N.",
            "Step 3 (Sum Components — M1): ΣF_x = +10.00 − 16.00 + 0 = −6.00 N (West). ΣF_y = +17.32 + 0 − 12.00 = +5.32 N (North).",
            "Step 4 (Magnitude — M1/A1): R = √((−6.00)² + (5.32)²) = √(36.00 + 28.30) = √64.30 ≈ 8.02 N.",
            "Step 5 (Quadrant & Bearing — M1/A1): Acute angle α = tan⁻¹(5.32 / 6.00) = 41.6° North of West (Quadrant 2: −x, +y). Bearing of R = 270° + 41.6° = 311.6° (≈ 312°).",
            "Step 6 (Equilibrant — A1): Same magnitude 8.02 N, opposite direction: 311.6° − 180° = 131.6° (≈ 132°, South-East).",
          ),
        finalAnswer = "(a) R = 8.02 N on bearing 312°   |   (b) E = 8.02 N on bearing 132°",
        examinerTrap =
          "Computing tan⁻¹(5.32 / −6.00) = −41.6° on a calculator without checking Quadrant 2 tricks students into reporting 132° (which is the equilibrant, 180° wrong!).",
      ),
      WorkedExample(
        title = "River Niger Ferry: Shortest Time vs Shortest Path",
        examSource = "JAMB / WAEC-Style Relative Velocity Problem",
        problemStatement =
          "A ferry whose speed in still water is 5.0 m/s crosses a 240 m wide stretch of river flowing due East at 3.0 m/s. Find: (a) the shortest possible crossing time and the downstream drift; (b) the upstream heading angle and crossing time if the captain sails directly North to the opposite jetty (zero drift).",
        steps =
          listOf(
            "Step 1 (Shortest Time — M1/A1): Steer directly perpendicular (due North) across the width d = 240 m. t_min = d / v_b = 240 / 5.0 = 48.0 s.",
            "Step 2 (Downstream Drift — M1/A1): Current sweeps the ferry East during those 48.0 s: drift x = v_c × t_min = 3.0 × 48.0 = 144 m East. (Actual ground speed = √(5² + 3²) = √34 ≈ 5.83 m/s.)",
            "Step 3 (Shortest Path Check — B1): Since v_b (5.0) > v_c (3.0), direct straight-across crossing IS possible.",
            "Step 4 (Upstream Heading Angle — M1/A1): sin θ = v_c / v_b = 3.0 / 5.0 = 0.60 ⇒ θ = 36.9° West of North (compass bearing 360° − 36.9° = 323.1°).",
            "Step 5 (Straight-Across Time — M1/A1): Net North crossing speed v_⊥ = √(v_b² − v_c²) = √(25 − 9) = √16 = 4.0 m/s. Time t = 240 / 4.0 = 60.0 s.",
          ),
        finalAnswer = "(a) t_min = 48.0 s, drift = 144 m East   |   (b) 36.9° W of N (323°), t = 60.0 s",
        examinerTrap =
          "Do NOT divide 240 m by √34 (5.83 m/s) in part (a)! The distance 240 m is purely perpendicular to the banks, so divide ONLY by the perpendicular velocity component (5.0 m/s).",
      ),
      WorkedExample(
        title = "Asymmetric Hanging Streetlamp: Lami's Theorem vs Resolution",
        examSource = "WAEC Paper 2-Style Higher-Order Synthesis Problem",
        problemStatement =
          "A 100 N streetlamp is held in equilibrium above a road by two light cables meeting at a ring. Cable A rises at 30° above the left horizontal, while Cable B rises at 60° above the right horizontal. Calculate the tensions T_A and T_B using Lami's theorem and verify by orthogonal resolution.",
        steps =
          listOf(
            "Step 1 (Angles Opposite Each Force — M1): Between T_A and T_B (opposite W): 180° − (30° + 60°) = 90°. Between T_B and vertical W (opposite T_A): 60° + 90° = 150°. Between T_A and vertical W (opposite T_B): 30° + 90° = 120°.",
            "Step 2 (360° Sum Check — B1): 90° + 150° + 120° = 360° ✓.",
            "Step 3 (Apply Lami's Theorem — M1): T_A / sin 150° = T_B / sin 120° = 100 / sin 90° = 100 N.",
            "Step 4 (Solve Tensions — A1): T_A = 100 × sin 150° = 100 × 0.5 = 50.0 N. T_B = 100 × sin 120° = 100 × (√3 / 2) = 50√3 ≈ 86.6 N.",
            "Step 5 (Verify by Resolution): ΣF_x = T_B cos 60° − T_A cos 30° = 50√3(0.5) − 50(√3/2) = 0 ✓. ΣF_y = T_B sin 60° + T_A sin 30° = 75.0 + 25.0 = 100.0 N = W ✓.",
          ),
        finalAnswer = "T_A = 50.0 N   |   T_B = 50√3 N (≈ 86.6 N)",
        examinerTrap =
          "Mixing which angle is opposite which tension assigns the larger tension to the flatter cable! Always check: the STEEPER cable (60° vs 30°) carries the larger share of the weight.",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A delivery drone flies in still air at 13.0 m/s. To travel strictly due North between two depots 600 m apart while a steady crosswind blows FROM the West at 5.0 m/s, find (a) the angle West of North the drone must point, (b) its actual ground speed due North, and (c) the flight time.",
      difficulty = "JAMB / WAEC Synthesis Level",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1 (Wind Direction): A wind blowing FROM the West pushes the drone TOWARD the East (+5.0 m/s). So the drone's airspeed must include a −5.0 m/s (West) component to cancel it.",
          "Hint 2 (Heading & Speed): Set 13.0 sin θ = 5.0 for angle θ West of North, and apply Pythagoras for the North component v_N = √(13² − 5²).",
          "Hint 3 (Time): Divide the pure North distance (600 m) by the net North ground speed v_N.",
        ),
      expectedApproach =
        "Identify wind vector as +5.0 m/s East → balance horizontal component (13 sin θ = 5) → compute vertical ground speed (12 m/s, 5-12-13 triple) → compute t = 600 / 12.",
      completeSolution =
        "(a) Wind pushes East at 5.0 m/s, so sin θ = 5.0 / 13.0 ≈ 0.3846 ⇒ θ ≈ 22.6° West of North (bearing 337.4°). (b) Ground speed due North: v_N = √(13² − 5²) = √(169 − 25) = √144 = 12.0 m/s. (c) Flight time: t = 600 / 12.0 = 50.0 s.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Crosswind Approaches at Murtala Muhammed Airport, Lagos",
        industryDomain = "Aviation & Navigation",
        narrative =
          "During coastal squalls in Lagos, pilots approaching runway 18R face strong sideways crosswinds. They 'crab' the aircraft nose upwind by angle θ = sin⁻¹(v_wind / v_air) so the vector sum of thrust velocity and wind velocity runs strictly down the runway centreline.",
        examConnection =
          "Identical velocity-triangle geometry used in JAMB & WAEC shortest-path river-crossing and aircraft heading questions.",
      ),
      RealLifeScenario(
        title = "Stay-Cable Force Resolution on the Lekki–Ikoyi Link Bridge",
        industryDomain = "Civil & Structural Engineering",
        narrative =
          "Each angled steel cable radiating from the central pylon of the Lekki–Ikoyi Link Bridge holds up the road deck via its vertical tension component T sin θ, while its horizontal component T cos θ compresses the bridge deck toward the pylon—balanced symmetrically by opposing cables so ΣF_x = 0.",
        examConnection =
          "Directly applies orthogonal force resolution (T cos θ, T sin θ) and concurrent equilibrium (ΣF_x = 0, ΣF_y = 0).",
      ),
      RealLifeScenario(
        title = "Motorized Ferries Crossing the Niger–Benue Confluence at Lokoja",
        industryDomain = "Marine Transport",
        narrative =
          "In peak rainy season, fast downstream currents at Lokoja push small boats hundreds of metres off course. Experienced boat captains judge whether their engine speed exceeds the current (v_b > v_c) and angle the bow upstream to dock directly at the opposite ramp without drifting past.",
        examConnection =
          "Tests the distinction between shortest crossing time (t_min = d / v_b) and shortest straight-line path (sin θ = v_c / v_b).",
      ),
      RealLifeScenario(
        title = "Two-Legged Crane Slings at Apapa Port Container Terminal",
        industryDomain = "Industrial Lifting & Safety",
        narrative =
          "Rigging crews know a vital vector safety law: lowering the sling angle θ to the horizontal from 60° down to 15° does NOT keep cable tension safe—since T = W / (2 sin θ), tension jumps from 0.58 W to nearly 1.93 W, snapping undersized chains!",
        examConnection =
          "Illustrates symmetric hanging-cord tension T = W / (2 sin θ) and why flat horizontal cables experience dangerously huge tension.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Electric current and pressure have direction, so they are vector quantities.",
        whyStudentsBelieveIt =
          "Arrows on circuit diagrams show current flow from + to −, and hydraulic pressure acts on pistons in a chosen direction.",
        correctUnderstanding =
          "A true vector MUST obey the parallelogram law of addition. Two currents of 3 A and 4 A entering a junction at 90° always yield 7 A (never 5 A), and fluid pressure acts equally in every direction at a depth. Both are SCALARS.",
        avoidanceRule = "Check the parallelogram test: if 3 + 4 at 90° gives 7 instead of 5, the quantity is a scalar.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Horizontal component is always F cos θ and vertical component is always F sin θ.",
        whyStudentsBelieveIt =
          "Textbook introductory examples almost always draw angle θ touching the horizontal axis.",
        correctUnderstanding =
          "If an exam specifies '40 N at 30° to the vertical', the vertical side is adjacent (F cos 30°) and the horizontal side is opposite (F sin 30°).",
        avoidanceRule = "Always trace which axis the angle touches: ADJACENT hugs cosine; OPPOSITE swings sine.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A ball rebounding at the same speed v has zero change in velocity (v − v = 0).",
        whyStudentsBelieveIt =
          "Students subtract scalar speeds instead of signed velocity vectors before and after impact.",
        correctUnderstanding =
          "Because direction flips 180°, v_i = +v and v_f = −v, so Δv = v_f − v_i = (−v) − (+v) = −2v (magnitude 2v away from the wall).",
        avoidanceRule = "Declare one positive direction (+ right) and write explicit signs before computing v_f − v_i.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In the shortest-path river crossing, the river current doesn't slow down the crossing.",
        whyStudentsBelieveIt =
          "Students confuse shortest-time crossing (head straight North, t_min = d/v_b) with zero-drift straight-across crossing.",
        correctUnderstanding =
          "Steering upstream spends part of v_b fighting the current, reducing perpendicular speed to √(v_b² − v_c²), so shortest path takes LONGER than shortest time (and is impossible if v_c ≥ v_b).",
        avoidanceRule = "Divide width d strictly by the perpendicular velocity component across the banks (v_b or √(v_b² − v_c²)).",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Apapa Port Crane-Sling Rigging & Load Safety Audit",
      format = "Applied Physics Rigging Audit & Navigation Plan",
      nigerianScenario =
        "You are a junior safety engineer at a Lagos cargo yard preparing to hoist a 12,000 N (12 kN) transformer crate using two symmetrical steel slings rated at a maximum safe working load of 10 kN each. Meanwhile, a tug must steer a barge directly across a 180 m channel against a cross-current. Produce a complete vector audit preventing cable failure and docking drift.",
      stages =
        listOf(
          "Using T = W / (2 sin θ), compare sling tension at θ = 60°, 45°, 30°, and 20° to the horizontal, and identify the minimum safe angle θ_min where T ≤ 10 kN.",
          "Compute the resultant and equilibrant three-figure bearing when two stabilizing taglines pull at F₁ = 300 N due East and F₂ = 400 N due North.",
          "For a barge with still-water speed 5.0 m/s crossing a 180 m channel with 3.0 m/s cross-current, report both shortest crossing time and straight-across (zero-drift) time.",
        ),
      rubricCriteria =
        listOf(
          "Applies vertical equilibrium 2T sin θ = W accurately to show tension rises steeply as sling angle flattens.",
          "Finds correct resultant (500 N) and reverses bearing by 180° for the equilibrant.",
          "Correctly distinguishes perpendicular speed v_b (shortest time) from √(v_b² − v_c²) (shortest path).",
        ),
      modelResponse =
        "1. Sling Tension Audit (W = 12 kN, max T = 10 kN): At 60° → T = 12 / (2 × 0.866) = 6.93 kN (SAFE); at 45° → T = 8.49 kN (SAFE); at 30° → T = 12 / (2 × 0.5) = 12.0 kN (UNSAFE — exceeds 10 kN limit!). Minimum safe angle: sin θ_min = 12 / (2 × 10) = 0.60 ⇒ θ_min = 36.9° above horizontal. 2. Tagline Resultant & Equilibrant: R = √(300² + 400²) = 500 N at tan⁻¹(300/400) = 36.9° East of North (bearing 037°). Equilibrant E = 500 N on bearing 037° + 180° = 217° (South-West). 3. Barge Crossing (d = 180 m): Shortest time = 180 / 5.0 = 36.0 s (drift = 3.0 × 36 = 108 m). Direct straight-across: angle upstream sin θ = 3/5 = 0.60 (36.9°), v_⊥ = √(25 − 9) = 4.0 m/s, time = 180 / 4.0 = 45.0 s.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_02_1",
            criterionTitle = "Symmetric Crane-Sling Tension Check",
            prompt =
              "The 12 kN transformer is suspended symmetrically from two steel slings rated at 10 kN each. What is the tension in EACH sling if the riggers flatten the sling angle to 30° above the horizontal?",
            options =
              listOf(
                "6.0 kN — SAFE inside the 10 kN rating",
                "12.0 kN — UNSAFE because it exceeds the 10 kN rating",
                "6√3 kN (10.4 kN) — using cosine instead of sine",
                "24.0 kN — forgetting there are two slings",
              ),
            correctIndex = 1,
            feedback =
              "From vertical equilibrium 2T sin 30° = 12 kN, sin 30° = 0.5 gives T = 12.0 kN per sling, exceeding the 10 kN safe limit! Minimum safe angle is sin⁻¹(0.60) = 36.9°.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_02_2",
            criterionTitle = "Tagline Resultant & Equilibrant Bearing",
            prompt =
              "Two stabilizing taglines pull simultaneously with 300 N due East and 400 N due North (giving a resultant of 500 N on bearing 037°). What equilibrant holds the crate stationary horizontally?",
            options =
              listOf(
                "700 N on bearing 037°",
                "500 N on bearing 037°",
                "500 N on bearing 143°",
                "500 N on bearing 217°",
              ),
            correctIndex = 3,
            feedback =
              "The equilibrant matches the resultant magnitude (500 N) and reverses its bearing by exactly 180°: 037° + 180° = 217° (South-West).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_02_3",
            criterionTitle = "Direct Channel Crossing Speed & Time",
            prompt =
              "A barge (still-water speed 5.0 m/s) steers upstream to cross straight across a 180 m channel flowing at 3.0 m/s with zero drift. How long does this straight-across trip take?",
            options =
              listOf(
                "36.0 s (same as shortest time)",
                "45.0 s (using v_⊥ = 4.0 m/s)",
                "60.0 s (dividing by current speed 3.0 m/s)",
                "22.5 s (adding 5.0 + 3.0 = 8.0 m/s)",
              ),
            correctIndex = 1,
            feedback =
              "To cancel the 3.0 m/s current, net across-channel speed drops to √(5² − 3²) = 4.0 m/s, giving t = 180 / 4.0 = 45.0 s (9 s slower than shortest-time drift crossing).",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "Scalars obey ordinary algebra; vectors require direction AND the parallelogram law. Use R = √(F₁² + F₂² + 2F₁F₂ cos θ) for tails at θ, resolve adjacent with cos / opposite with sin, sum ΣF_x and ΣF_y with strict signs, and reverse bearing by 180° for the equilibrant.",
      symbolLegend =
        listOf(
          "Tricky Scalars: Distance, Speed, Mass, Pressure, Work, Energy, Power, Electric current, Voltage, Resistance",
          "Key Vectors: Displacement, Velocity, Acceleration, Force, Weight, Momentum, Impulse, Torque, g, E, B",
          "Resultant Bounds: R_min = |F₁ − F₂| (180°) ≤ R ≤ F₁ + F₂ = R_max (0°)",
          "Equal Vectors (F₁ = F₂ = F): 0°→2F • 60°→F√3 • 90°→F√2 • 120°→F • 180°→0",
          "Inclined Plane (angle θ): Down-slope W_∥ = mg sin θ • Normal W_⊥ = mg cos θ",
          "River Crossing: Shortest time t_min = d/v_b • Shortest path sin θ = v_c/v_b, t = d/√(v_b² − v_c²)",
          "Lami's Theorem: P/sin α = Q/sin β = R/sin γ (α + β + γ = 360°)",
        ),
      commonTraps =
        listOf(
          "Calling pressure or electric current a vector (both are SCALARS!)",
          "Using −2F₁F₂ cos θ instead of +2F₁F₂ cos θ when θ is between vector tails",
          "Forgetting cos(120°) = −0.5 is NEGATIVE",
          "Blindly using F cos θ for horizontal when the angle is measured from the VERTICAL",
          "Writing Δv = 0 instead of 2v for a head-on elastic rebound",
          "Forgetting symmetric cords at 30° carry T = W (not W/2) each",
        ),
      memoryAid =
        "Slope rhyme: 'SIN slides down the incline!' • Bearing flip for Equilibrant: '± 180°' • Adjacent hugs COS, opposite swings SIN.",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Spans Classification, Pythagoras, Equal Vectors, Resultant Range, Vertical-Angle Resolution,
   * General Cosine Law, Compass Bearing Diagram, Rebound Velocity Change, Inclined Plane,
   * River Crossing, Lami's Theorem Tension, and Equilibrant / Practical Precautions.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_02_1",
        topic = "Scalars vs Vectors",
        examType = "JAMB",
        year = 2023,
        question = "Which of the following pairs consists ONLY of vector quantities?",
        options =
          listOf(
            "Pressure and Mass",
            "Displacement and Linear momentum",
            "Energy and Weight",
            "Electric current and Temperature",
          ),
        correctIndex = 1,
        hint = "Both quantities must possess magnitude, a unique direction, and obey the parallelogram law.",
        stepByStepSolution =
          "Displacement (change in position in a specified direction) and linear momentum (p = mv) are both vectors. Pressure, mass, energy, electric current, and temperature are all scalars.",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "Both pressure (acts equally in all directions in a fluid) and mass are scalars.",
            "Both displacement and momentum (p = mv) carry magnitude and direction and obey vector addition.",
            "Weight (mg) is a vector, but energy (J) is a scalar quantity.",
            "Both electric current (adds algebraically at junctions) and temperature are scalars.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_2",
        topic = "Perpendicular Vector Addition",
        examType = "WAEC",
        year = 2023,
        question = "Two forces of 5 N and 12 N act simultaneously at right angles (90°) on a steel pin. Calculate the magnitude of their resultant force.",
        options = listOf("7 N", "13 N", "17 N", "60 N"),
        correctIndex = 1,
        hint = "At 90°, apply Pythagoras: R = √(F₁² + F₂²).",
        stepByStepSolution =
          "Since θ = 90° and cos 90° = 0: R = √(5² + 12²) = √(25 + 144) = √169 = 13 N.",
        waecMarkingScheme = "M1: R = √(5² + 12²); A1: 13 N.",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "7 N (= 12 − 5) is the minimum resultant obtained at 180°, not 90°.",
            "Correct: √(25 + 144) = √169 = 13 N (classic 5-12-13 Pythagorean triple).",
            "17 N (= 5 + 12) is the maximum resultant obtained when parallel at 0°.",
            "60 N multiplies the two magnitudes (5 × 12), which is dimensionally wrong (N²).",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_3",
        topic = "Equal Vectors at Special Angles",
        examType = "JAMB",
        year = 2022,
        question = "Two equal forces of 10 N each act away from a point with an angle of 120° between them. What is the magnitude of their resultant?",
        options = listOf("0 N", "10 N", "10√2 N", "10√3 N"),
        correctIndex = 1,
        hint = "Apply R = √(F² + F² + 2F² cos 120°) with cos 120° = −0.5.",
        stepByStepSolution =
          "R = √(10² + 10² + 2(10)(10)(−0.5)) = √(100 + 100 − 100) = √100 = 10 N. Shortcut: R = 2F cos(120°/2) = 2(10) cos 60° = 10 N.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "0 N occurs only when two equal forces oppose completely at 180°.",
            "Correct: two equal vectors inclined at 120° always yield a resultant equal to either vector (10 N).",
            "10√2 N is the resultant of two equal 10 N forces at 90°, not 120°.",
            "10√3 N is the resultant of two equal 10 N forces at 60°, where cos 60° = +0.5.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_4",
        topic = "Resultant Bounds",
        examType = "JAMB",
        year = 2023,
        question = "Two forces of 9 N and 6 N act simultaneously on a body. Which of the following values CANNOT be the magnitude of their resultant?",
        options = listOf("3 N", "10 N", "15 N", "18 N"),
        correctIndex = 3,
        hint = "Any valid resultant must satisfy |F₁ − F₂| ≤ R ≤ F₁ + F₂.",
        stepByStepSolution =
          "Minimum resultant R_min = 9 − 6 = 3 N (at 180°). Maximum resultant R_max = 9 + 6 = 15 N (at 0°). Every value in [3 N, 15 N] is achievable, so 18 N is impossible.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "3 N is valid when the forces oppose at 180° (9 − 6 = 3 N).",
            "10 N falls inside [3 N, 15 N] and occurs at an angle near 97°.",
            "15 N is valid when both forces pull in the exact same direction at 0° (9 + 6 = 15 N).",
            "Correct choice: 18 N exceeds the maximum possible sum (15 N) and can never be produced.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_5",
        topic = "Orthogonal Resolution (Vertical Reference)",
        examType = "WAEC",
        year = 2022,
        question = "A cable pulls a crane hook with a force of 40 N inclined at 30° to the VERTICAL. Calculate the horizontal component of the force.",
        options = listOf("20 N", "20√3 N", "20√2 N", "40 N"),
        correctIndex = 0,
        hint = "Since 30° is measured from the vertical, the horizontal component is opposite to 30°.",
        stepByStepSolution =
          "Because the 30° angle touches the vertical axis, the horizontal side is opposite: F_x = F sin 30° = 40 × 0.5 = 20 N (equivalently 40 cos 60° = 20 N).",
        waecMarkingScheme = "M1: F_x = 40 sin 30°; A1: 20 N.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Correct: F_x = 40 sin 30° = 20 N because the 30° angle is measured from the vertical.",
            "20√3 N (= 40 cos 30°) is the VERTICAL component adjacent to 30°, not the horizontal component.",
            "20√2 N corresponds to a 45° angle rather than 30°.",
            "40 N is the entire force magnitude (possible only if the cable pulled completely horizontally).",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_6",
        topic = "General Parallelogram Cosine Law",
        examType = "JAMB",
        year = 2021,
        question = "Two forces of 3 N and 5 N act at a point with an angle of 60° between their tails. Find the magnitude of their resultant.",
        options = listOf("√19 N", "√34 N", "7 N", "8 N"),
        correctIndex = 2,
        hint = "Use R = √(3² + 5² + 2(3)(5) cos 60°).",
        stepByStepSolution =
          "R = √(9 + 25 + 2(3)(5)(0.5)) = √(9 + 25 + 15) = √49 = 7 N.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "√19 N uses a MINUS sign (34 − 15 = 19), which gives |F₁ − F₂| instead of the resultant sum.",
            "√34 N drops the 2F₁F₂ cos 60° term as if the forces were at 90°.",
            "Correct: √(9 + 25 + 15) = √49 = 7 N.",
            "8 N (= 3 + 5) assumes the angle is 0° instead of 60°.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_7",
        topic = "Displacement & Three-Figure Bearing",
        examType = "WAEC",
        year = 2023,
        question = "Refer to the compass triangle schematic. A surveyor walks 6.0 km due North from camp O and then 8.0 km due East to point P. What is the surveyor's resultant displacement from O? (tan 53° ≈ 1.33)",
        options =
          listOf(
            "14.0 km on bearing 045°",
            "10.0 km on bearing 037°",
            "10.0 km on bearing 053°",
            "2.0 km on bearing 090°",
          ),
        correctIndex = 2,
        hint = "Find the hypotenuse √(6² + 8²), then measure the bearing clockwise FROM North: tan θ = East / North.",
        stepByStepSolution =
          "Magnitude R = √(6.0² + 8.0²) = √(36 + 64) = 10.0 km. For the bearing clockwise from North: opposite = 8.0 km (East), adjacent = 6.0 km (North) ⇒ tan θ = 8/6 = 1.333 ⇒ θ ≈ 53° (bearing 053°).",
        waecMarkingScheme = "M1: R = √(6²+8²) = 10 km; M1: tan θ = 8/6; A1: 053°.",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.BEARING_COMPASS_TRIANGLE,
        optionExplanations =
          listOf(
            "14.0 km (= 6 + 8) is the total DISTANCE walked, not the straight-line displacement.",
            "037° computes tan⁻¹(6/8) = 37°, which is the angle measured from EAST rather than clockwise from North!",
            "Correct: hypotenuse is 10.0 km (6-8-10 triple) and clockwise angle from North is tan⁻¹(8/6) = 053°.",
            "2.0 km (= 8 − 6) subtracts perpendicular legs, which is invalid.",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_8",
        topic = "Vector Subtraction & Change in Velocity",
        examType = "JAMB",
        year = 2022,
        question = "A football travelling horizontally at 12 m/s strikes a goalpost head-on and rebounds straight back along the same line at 8 m/s. Calculate the magnitude of the ball's change in velocity.",
        options = listOf("4 m/s", "10 m/s", "20 m/s", "√208 m/s"),
        correctIndex = 2,
        hint = "Take the initial direction as positive: v_i = +12 m/s, v_f = −8 m/s. Compute |v_f − v_i|.",
        stepByStepSolution =
          "Δv = v_f − v_i = (−8) − (+12) = −20 m/s. Thus the magnitude of velocity change is 20 m/s directed backward along the rebound path.",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "4 m/s (= 12 − 8) ignores the sign reversal on rebound and gives only the change in scalar speed.",
            "10 m/s averages the two speeds ((12 + 8)/2), which is not Δv.",
            "Correct: (−8) − (+12) = −20 m/s, so |Δv| = 20 m/s.",
            "√208 m/s (= √(12² + 8²)) applies to a 90° deflection, not a 180° rebound.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_9",
        topic = "Inclined Plane Resolution",
        examType = "WAEC",
        year = 2021,
        question = "A block of weight 60 N rests on a smooth plane inclined at 30° to the horizontal. What force acting parallel to and UP the plane is just required to hold the block stationary?",
        options = listOf("30 N", "30√3 N", "60 N", "120 N"),
        correctIndex = 0,
        hint = "Balance the parallel down-slope component of weight: W_∥ = W sin θ.",
        stepByStepSolution =
          "The component of weight pulling the block down the smooth slope is W_∥ = W sin 30° = 60 × 0.5 = 30 N. Therefore an equal force of 30 N acting up the plane holds it in equilibrium.",
        waecMarkingScheme = "M1: W sin 30° = 60 × 0.5; A1: 30 N.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Correct: down-slope weight component is 60 sin 30° = 30 N, so 30 N up the plane balances it.",
            "30√3 N (= 60 cos 30°) is the perpendicular component balanced by the normal reaction of the ramp.",
            "60 N would be needed to lift the block straight vertically (θ = 90°).",
            "120 N divides by sin 30° instead of multiplying (60 / 0.5).",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_10",
        topic = "Relative Velocity & River Crossing",
        examType = "JAMB",
        year = 2023,
        question = "A motorboat of speed 10 m/s in still water crosses a 160 m wide river flowing at 6 m/s by steering upstream so that its actual path is straight perpendicular to the banks. How long does the crossing take?",
        options = listOf("10 s", "16 s", "20 s", "40 s"),
        correctIndex = 2,
        hint = "For a straight-across path, the perpendicular crossing speed is v_⊥ = √(v_b² − v_c²).",
        stepByStepSolution =
          "Part of the boat's speed cancels the 6 m/s current. Net speed straight across: v_⊥ = √(10² − 6²) = √(100 − 36) = √64 = 8 m/s. Time t = d / v_⊥ = 160 / 8 = 20 s.",
        cognitiveLevel = "Synthesis",
        optionExplanations =
          listOf(
            "10 s divides 160 by (10 + 6 = 16 m/s), which is downstream speed parallel to the bank, not across.",
            "16 s (= 160 / 10) is the SHORTEST TIME achieved by drifting downstream, not crossing straight across.",
            "Correct: net perpendicular speed is √(10² − 6²) = 8 m/s, giving t = 160 / 8 = 20 s.",
            "40 s divides 160 by (10 − 6 = 4 m/s), which applies to sailing straight upstream against the current.",
          ),
        sourceBasis = "Original JAMB UTME-style synthesis item (aligned with Sec. 2)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_11",
        topic = "Lami's Theorem & Three-Force Equilibrium",
        examType = "WAEC",
        year = 2022,
        question = "A 120 N signboard hangs in equilibrium from two identical light wires, each inclined at 30° above the horizontal. What is the tension in EACH wire?",
        options = listOf("60 N", "60√3 N", "120 N", "240 N"),
        correctIndex = 2,
        hint = "Use vertical equilibrium: 2T sin 30° = W.",
        stepByStepSolution =
          "Vertical equilibrium gives T sin 30° + T sin 30° = 120 N ⇒ 2T(0.5) = 120 N ⇒ T = 120 N in each wire.",
        waecMarkingScheme = "M1: 2T sin 30° = 120; A1: T = 120 N.",
        cognitiveLevel = "Synthesis",
        optionExplanations =
          listOf(
            "60 N (= W/2) holds only when both wires hang straight vertically (θ = 90°).",
            "60√3 N is the horizontal inward component (T cos 30°), not the total tension along the wire.",
            "Correct: at 30° to horizontal, 2T(0.5) = T = 120 N.",
            "240 N omits the factor of 2 for the two symmetric wires (computing T sin 30° = 120 N).",
          ),
        sourceBasis = "Original WAEC WASSCE-style synthesis item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_02_12",
        topic = "Equilibrant & Force-Board Practical",
        examType = "NECO",
        year = 2021,
        question = "The resultant of two concurrent forces on a force board is 15 N acting on a bearing of 060°. Which statement gives the correct equilibrant and a valid experimental precaution?",
        options =
          listOf(
            "15 N on bearing 060°; press the hanging weights firmly against the board",
            "15 N on bearing 240°; use a plane mirror strip behind each string to eliminate parallax",
            "15 N on bearing 150°; pick the smallest possible scale (e.g. 1 cm = 15 N)",
            "30 N on bearing 240°; tie rough knots over the pulleys to stop motion",
          ),
        correctIndex = 1,
        hint = "Equilibrant has the same magnitude and bearing reversed by 180° (060° + 180°).",
        stepByStepSolution =
          "The equilibrant cancels the resultant: same magnitude (15 N) and opposite direction (060° + 180° = 240°). Placing a plane mirror strip under each string so the string hides its own image eliminates parallax error while marking lines on the force board.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Bearing 060° doubles the resultant instead of cancelling it, and weights touching the board add friction error.",
            "Correct: bearing 060° + 180° = 240° with magnitude 15 N, and the mirror strip accurately eliminates parallax.",
            "Bearing 150° is rotated only 90° (not 180°), and tiny scales magnify ruler measurement error.",
            "Doubling magnitude to 30 N breaks equilibrium, and pulley friction ruins verification of the parallelogram law.",
          ),
        sourceBasis = "Original NECO/WAEC Paper 3-style practical item",
      ),
    )
}
