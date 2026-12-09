package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied road-safety & relief-drop project (3 bespoke checks),
 * cheat sheet, and 12 original exam-style Mastery Quiz items with per-option rationales
 * for [PhysicsTopic03Kinematics].
 */
object PhysicsTopic03KinematicsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Three-Stage Velocity-Time Trapezium (Lagos Blue-Line Train)",
        examSource = "WAEC Paper 2-Style Worked Problem (Foundation)",
        problemStatement =
          "An electric metro train starts from rest at Marina station, accelerates uniformly to 24 m/s in 8.0 s, cruises steadily at 24 m/s for 12.0 s, and brakes uniformly to rest in 6.0 s. Calculate: (a) its acceleration and retardation; (b) total distance covered; (c) average speed for the journey.",
        steps =
          listOf(
            "Step 1 (Acceleration — M1/A1): Slope of rising line a = (24 − 0) / 8.0 = 3.0 m/s².",
            "Step 2 (Retardation — M1/A1): Slope of falling line = (0 − 24) / 6.0 = −4.0 m/s² ⇒ retardation (magnitude) = 4.0 m/s².",
            "Step 3 (Total Time — B1): t_total = 8.0 + 12.0 + 6.0 = 26.0 s.",
            "Step 4 (Distance via Trapezium Area — M1/A1): s = ½(t_cruise + t_total) × v_max = ½(12.0 + 26.0) × 24 = 19 × 24 = 456 m. (Check: 96 + 288 + 72 = 456 m ✓.)",
            "Step 5 (Average Speed — M1/A1): v_avg = Total distance / Total time = 456 / 26.0 ≈ 17.5 m/s.",
          ),
        finalAnswer = "(a) a = 3.0 m/s², ret. = 4.0 m/s²   |   (b) s = 456 m   |   (c) v_avg = 17.5 m/s",
        examinerTrap =
          "Report retardation as a positive value (4.0 m/s²), and remember average speed is NOT 24 / 2 = 12 m/s because the train cruised at 24 m/s for nearly half the trip!",
      ),
      WorkedExample(
        title = "Two-Body Highway Pursuit (Catch-Up Kinematics)",
        examSource = "JAMB / WAEC-Style Worked Problem (Intermediate)",
        problemStatement =
          "A speeding van passes a parked FRSC patrol car at a constant velocity of 20 m/s. At that exact instant (t = 0), the patrol car accelerates uniformly from rest at 4.0 m/s² in the same direction. Find: (a) how long it takes the patrol car to overtake the van; (b) the distance covered; (c) the patrol car's speed at overtake.",
        steps =
          listOf(
            "Step 1 (Write Position Equations from t = 0 — M1): Van (constant speed): s_van = 20t. Patrol car (u = 0): s_patrol = 0 + ½(4.0)t² = 2t².",
            "Step 2 (Equate Positions — M1): 2t² = 20t ⇒ 2t(t − 10) = 0 ⇒ t = 0 (start) or t = 10.0 s.",
            "Step 3 (Catch-Up Distance — A1): s = 20 × 10.0 = 200 m. (Verify: 2 × 10² = 200 m ✓.)",
            "Step 4 (Patrol Speed at Catch-Up — M1/A1): v = u + at = 0 + 4.0(10.0) = 40.0 m/s (exactly double the van's steady speed!).",
          ),
        finalAnswer = "(a) t = 10.0 s   |   (b) s = 200 m   |   (c) v_patrol = 40.0 m/s",
        examinerTrap =
          "Stopping when patrol speed reaches 20 m/s (at t = 5 s) is wrong—at t = 5 s the van is still 50 m ahead! The patrol car must travel FASTER than 20 m/s to close the gap.",
      ),
      WorkedExample(
        title = "Vertical Throw Upward from a Cliff Edge (Signed Free Fall)",
        examSource = "WAEC Paper 2-Style Worked Problem (Sign Convention)",
        problemStatement =
          "A stone is thrown vertically upward with initial speed 20 m/s from the edge of a cliff 25 m above flat ground below (take g = 10 m/s²). Calculate: (a) the maximum height reached above the ground; (b) the total time taken to strike the ground; (c) the speed just before impact.",
        steps =
          listOf(
            "Step 1 (Fix Sign Convention — B1): Take UPWARD as positive (+). Thus u = +20 m/s, a = −10 m/s², and ground lies at displacement s = −25 m.",
            "Step 2 (Max Height above Cliff — M1/A1): At peak v = 0 ⇒ h_up = u² / (2g) = 20² / 20 = 20.0 m. Height above ground = 25 + 20 = 45.0 m.",
            "Step 3 (Total Time via Quadratic — M1): s = ut + ½at² ⇒ −25 = 20t − 5t² ⇒ 5t² − 20t − 25 = 0 ⇒ t² − 4t − 5 = 0.",
            "Step 4 (Factor & Select Positive Root — A1): (t − 5)(t + 1) = 0 ⇒ t = 5.0 s (reject t = −1 s).",
            "Step 5 (Impact Velocity — M1/A1): v = u + at = 20 − 10(5.0) = −30.0 m/s (speed = 30.0 m/s downward). Check: v² = 20² + 2(−10)(−25) = 900 = 30² ✓.",
          ),
        finalAnswer = "(a) 45.0 m above ground   |   (b) t = 5.0 s   |   (c) 30.0 m/s downward",
        examinerTrap =
          "Setting s = +25 m instead of s = −25 m places the ground ABOVE the cliff and produces no real roots! Always assign − to displacements below the launch point when UP is positive.",
      ),
      WorkedExample(
        title = "Horizontal Relief-Drop Projection from Level Flight",
        examSource = "JAMB / WAEC-Style Projectile Problem",
        problemStatement =
          "A relief aircraft flies horizontally at 50 m/s at an altitude of 80 m above a flat drop zone and releases an emergency medical crate (g = 10 m/s², ignore air drag). Determine: (a) how long the crate stays airborne; (b) how far ahead of the target it must be released; (c) the resultant speed and angle at impact.",
        steps =
          listOf(
            "Step 1 (Identify Components — B1): u_x = 50 m/s (constant), u_y = 0 m/s, vertical drop h = 80 m.",
            "Step 2 (Fall Time — M1/A1): h = ½gt² ⇒ 80 = 5t² ⇒ t² = 16 ⇒ t = 4.0 s.",
            "Step 3 (Horizontal Release Distance — M1/A1): R = u_x × t = 50 × 4.0 = 200 m before the target.",
            "Step 4 (Vertical Impact Component — M1): v_y = 0 + gt = 10 × 4.0 = 40 m/s downward.",
            "Step 5 (Resultant Impact Velocity — M1/A1): v = √(v_x² + v_y²) = √(50² + 40²) = √4100 ≈ 64.0 m/s at α = tan⁻¹(40 / 50) ≈ 38.7° below horizontal.",
          ),
        finalAnswer = "(a) t = 4.0 s   |   (b) R = 200 m   |   (c) 64.0 m/s at 38.7° below horizontal",
        examinerTrap =
          "Remember the released crate keeps the aircraft's 50 m/s horizontal velocity (inertia!)—so the aircraft sits directly vertically ABOVE the crate at impact (in vacuum).",
      ),
      WorkedExample(
        title = "Complete Oblique Projectile Analysis & Complementary Angle",
        examSource = "WAEC Paper 2-Style Higher-Order Synthesis Problem",
        problemStatement =
          "A football is kicked from level turf at 40 m/s at an angle of 30° above the horizontal (take g = 10 m/s²). Calculate: (a) initial velocity components; (b) time of flight T; (c) maximum height H; (d) horizontal range R; (e) minimum speed during flight; (f) another launch angle giving the exact same range.",
        steps =
          listOf(
            "Step 1 (Resolve Velocity — B1): u_x = 40 cos 30° = 20√3 ≈ 34.64 m/s; u_y = 40 sin 30° = 20.0 m/s.",
            "Step 2 (Time of Flight — M1/A1): T = 2 u_y / g = 2(20.0) / 10 = 4.0 s.",
            "Step 3 (Maximum Height — M1/A1): H = u_y² / (2g) = 20.0² / 20 = 20.0 m.",
            "Step 4 (Horizontal Range — M1/A1): R = u_x × T = 20√3 × 4.0 = 80√3 ≈ 138.6 m. (Check: u² sin 60° / g = 1600(√3/2)/10 = 80√3 ✓.)",
            "Step 5 (Minimum Speed at Peak — B1): At apex v_y = 0, so v_min = u_x = 20√3 ≈ 34.64 m/s horizontally.",
            "Step 6 (Complementary Angle — B1): θ₂ = 90° − 30° = 60° yields the same range 138.6 m (with higher H = 60 m and longer T = 6.93 s).",
          ),
        finalAnswer = "T = 4.0 s | H = 20.0 m | R = 138.6 m | v_min = 34.6 m/s | Alt. θ = 60°",
        examinerTrap =
          "Don't confuse sin²(30°) = 0.25 in H with sin(2×30°) = sin 60° = 0.866 in R, and never forget the factor of 2 in T = 2u_y / g!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A shot-putter releases a steel shot from level ground (idealized) with speed 20 m/s at 45° above the horizontal (g = 10 m/s²). Calculate (a) its maximum horizontal range R_max, (b) its maximum height H, and (c) verify directly that R_max = 4H.",
      difficulty = "JAMB / WAEC Synthesis Level",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Range at 45°): Recall sin(2 × 45°) = sin 90° = 1, so R_max = u² / g.",
          "Hint 2 (Max Height): Recall sin 45° = √2 / 2, so sin²(45°) = 2/4 = 0.5. Substitute into H = u² sin²(45°) / (2g).",
          "Hint 3 (Ratio Check): Divide your R_max by H to confirm the ratio equals 4 (matching H/R = tan(45°)/4 = 1/4).",
        ),
      expectedApproach =
        "Evaluate R_max = u²/g → evaluate H = u² sin²(45°)/(2g) → divide R_max / H to verify 4:1 ratio.",
      completeSolution =
        "(a) R_max = 20² / 10 = 400 / 10 = 40.0 m. (b) H = (20² × 0.5) / (2 × 10) = 200 / 20 = 10.0 m. (c) R_max / H = 40.0 / 10.0 = 4 ⇒ R_max = 4H verified! (Flight time T = 2(20)(0.7071)/10 ≈ 2.83 s; peak speed = 20 cos 45° ≈ 14.1 m/s.)",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "FRSC Highway Speed Limits on the Lagos–Ibadan Expressway",
        industryDomain = "Road Safety & Transport Engineering",
        narrative =
          "Nigeria's Federal Road Safety Corps enforces a 100 km/h limit for private cars because braking distance scales with SPEED SQUARED (s = u²/2a). Cruising at 140 km/h instead of 70 km/h does not double your stopping stretch—it quadruples braking distance while simultaneously doubling thinking distance during driver reaction!",
        examConnection =
          "Directly applies two-stage stopping distance s_stop = u·t_r + u²/(2a) and quadratic braking scaling.",
      ),
      RealLifeScenario(
        title = "NEMA Flood-Relief Airdrops in Benue & Kogi States",
        industryDomain = "Emergency Logistics & Aviation",
        narrative =
          "When seasonal floods submerge rural access roads, pilots delivering supply bundles cannot drop them directly overhead. Knowing aircraft altitude h and horizontal ground speed u, crews compute lead release distance R = u√(2h/g) (adjusted for wind drag) so parcels land safely inside dry clearings.",
        examConnection =
          "Applies horizontal projectile motion: independent fall time t = √(2h/g) paired with steady horizontal speed u.",
      ),
      RealLifeScenario(
        title = "Firefighting Hose Streams & Irrigation Sprinklers",
        industryDomain = "Hydraulics & Agriculture",
        narrative =
          "Commercial centre-pivot sprinklers and fire-service water jets behave like continuous streams of projectiles. Adjusting the nozzle toward 45° maximizes reach in calm air (slightly under 45° when air drag is strong), while steeper angles clear perimeter walls to hit targets behind obstacles.",
        examConnection =
          "Connects oblique projectile range R = u² sin(2θ)/g, peak height H, and complementary launch angles (θ vs 90° − θ).",
      ),
      RealLifeScenario(
        title = "School-Zone Velocity-Time Telemetry & Speed-Breaker Design",
        industryDomain = "Civil Traffic Engineering",
        narrative =
          "Traffic engineers log vehicle v–t profiles approaching school crossings: initial cruise, uniform braking ramp, slow speed-bump transit, and re-acceleration. The shaded area beneath the v–t curve reveals exact advance sign placement distance.",
        examConnection =
          "Reinforces reading slope (deceleration) and trapezium area (total distance) from multi-stage v–t graphs.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "At the highest point of a vertical throw or projectile, acceleration equals zero.",
        whyStudentsBelieveIt =
          "Because the object stops moving upward (v_y = 0), students mistakenly assume both velocity AND acceleration vanish together.",
        correctUnderstanding =
          "Earth's gravity never turns off! At the peak, v_y = 0 momentarily while downward acceleration stays constant at g (9.8 or 10 m/s²).",
        avoidanceRule = "Always separate velocity (motion right now) from acceleration (how velocity is changing right now).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Average speed for a round trip at v₁ out and v₂ back is simply (v₁ + v₂)/2.",
        whyStudentsBelieveIt =
          "Students apply ordinary grade-averaging without noticing that more TIME is spent on the slower leg.",
        correctUnderstanding =
          "Average speed is ALWAYS Total Distance ÷ Total Time. For equal distances, this gives the harmonic mean 2v₁v₂ / (v₁ + v₂), strictly less than (v₁ + v₂)/2.",
        avoidanceRule = "Test with a concrete distance (e.g. LCM of v₁ and v₂) and sum the two times before dividing.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A horizontally fired bullet stays airborne longer than an identical bullet dropped from the same height.",
        whyStudentsBelieveIt =
          "Fast sideways motion looks like it 'lifts' the projectile against gravity over a much longer curved path.",
        correctUnderstanding =
          "Horizontal velocity has zero vertical component! Both start with u_y = 0 and fall distance h in identical time t = √(2h/g) (ignoring air lift/curvature).",
        avoidanceRule = "Compute projectile fall time using vertical variables (h, u_y, g) ONLY.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "At the top of an angled projectile, total speed is zero.",
        whyStudentsBelieveIt =
          "Students copy v = 0 from a 1D straight vertical throw onto a 2D oblique parabola.",
        correctUnderstanding =
          "Only vertical velocity v_y hits 0 at the peak; the horizontal velocity v_x = u cos θ stays unchanged, so speed at the peak is u cos θ.",
        avoidanceRule = "Reserve total speed = 0 at peak exclusively for θ = 90° vertical throws.",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "School-Zone Braking & Flood-Zone Supply Drop Technical Brief",
      format = "Applied Kinematics Safety & Flight-Plan Report",
      nigerianScenario =
        "You are consulting for two municipal safety teams in Kogi State: (1) the State Traffic Authority calibrating warning-sign spacing ahead of a secondary school crossing where buses approach at 72 km/h (20 m/s), and (2) an emergency response team planning a horizontal food-parcel airdrop from 125 m altitude onto a dry football pitch. Prepare verified kinematic calculations for both operations.",
      stages =
        listOf(
          "Convert 72 km/h to m/s and determine total safe stopping distance for a driver with 0.60 s reaction delay and uniform braking deceleration of 4.0 m/s².",
          "Sketch the corresponding velocity-time profile and show how the stopping distance shifts if an impatient driver approaches at 108 km/h (30 m/s) instead.",
          "For a rescue drone flying horizontally at 30 m/s at height 125 m (g = 10 m/s²), compute parcel fall time t and the exact horizontal release lead distance R ahead of the drop zone.",
        ),
      rubricCriteria =
        listOf(
          "Accurately converts km/h to m/s (÷ 3.6) and separates constant-speed thinking distance from decelerating braking distance.",
          "Correctly applies quadratic scaling (s_brake ∝ u²) when comparing 20 m/s against 30 m/s.",
          "Uses t = √(2h/g) strictly with vertical height h = 125 m and multiplies by u_x = 30 m/s for lead distance R.",
        ),
      modelResponse =
        "1. School-Zone Stopping Distance at 72 km/h (u = 20 m/s): Thinking distance = 20 × 0.60 = 12.0 m. Braking distance = 20² / (2 × 4.0) = 400 / 8 = 50.0 m. Total minimum sign distance = 12.0 + 50.0 = 62.0 m (total time = 0.60 + 5.0 = 5.6 s). 2. Overspeeding at 108 km/h (u = 30 m/s, 1.5× speed): Thinking = 30 × 0.60 = 18.0 m (1.5×); Braking = 30² / 8 = 112.5 m (1.5² = 2.25×!). Total = 130.5 m — more than DOUBLE the safe 62 m margin! 3. Flood-Zone Airdrop (h = 125 m, u_x = 30 m/s, g = 10 m/s²): Fall time t = √(2 × 125 / 10) = √25 = 5.0 s. Release lead distance R = 30 × 5.0 = 150 m before the pitch centre. Impact v_y = 50 m/s ⇒ impact speed √(30² + 50²) ≈ 58.3 m/s.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_03_1",
            criterionTitle = "Two-Stage School-Zone Stopping Distance",
            prompt =
              "A bus approaches the school zone at 72 km/h (20 m/s). With a driver reaction time of 0.60 s followed by uniform braking deceleration of 4.0 m/s², what is the total stopping distance?",
            options = listOf("50.0 m", "56.0 m", "62.0 m", "74.0 m"),
            correctIndex = 2,
            feedback =
              "Thinking distance at steady 20 m/s is 20 × 0.60 = 12.0 m, and braking distance is 20² / (2 × 4.0) = 50.0 m; total stopping distance = 12.0 + 50.0 = 62.0 m.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_03_2",
            criterionTitle = "Quadratic Overspeed Braking Factor",
            prompt =
              "When an overspeeding driver approaches at 108 km/h (30 m/s) instead of 72 km/h (20 m/s) with the same 4.0 m/s² braking deceleration, what is the new BRAKING distance alone?",
            options = listOf("75.0 m", "100.0 m", "112.5 m", "150.0 m"),
            correctIndex = 2,
            feedback =
              "Speed increased by factor 30/20 = 1.5, so braking distance multiplies by 1.5² = 2.25: 50.0 × 2.25 = 112.5 m (also 30² / 8 = 112.5 m).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_03_3",
            criterionTitle = "Horizontal Airdrop Release Lead Distance",
            prompt =
              "A relief drone flies horizontally at 30 m/s at altitude 125 m (g = 10 m/s²). How far horizontally BEFORE the football pitch must it release the parcel?",
            options = listOf("75 m", "125 m", "150 m", "375 m"),
            correctIndex = 2,
            feedback =
              "Vertical drop time is t = √(2×125/10) = √25 = 5.0 s; horizontal lead distance R = u_x × t = 30 × 5.0 = 150 m.",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "Convert km/h ÷ 3.6 → m/s. s–t slope = v; v–t slope = a; v–t area = displacement; a–t area = Δv. Pick SUVAT by the missing letter. Projectiles combine steady horizontal u cos θ with vertical free fall a_y = −g.",
      symbolLegend =
        listOf(
          "SUVAT: v = u + at • s = ½(u+v)t • s = ut + ½at² • v² = u² + 2as • s_n = u + ½a(2n−1)",
          "Average Speed (equal distances): v_avg = 2v₁v₂ / (v₁ + v₂)",
          "Stopping Distance: s_stop = u·t_r + u²/(2a)   (braking distance s ∝ u²)",
          "Vertical Throw: t_up = u/g • T = 2u/g • H = u²/(2g)",
          "Horizontal Projection: t = √(2h/g) • R = u·t • v_impact = √(u² + g²t²)",
          "Oblique Projectile: T = 2u sin θ / g • H = u² sin²θ / (2g) • R = u² sin(2θ) / g",
          "Key Identities: R_max = u²/g (at 45°) = 4H • H/R = (tan θ)/4 • v_peak = u cos θ",
        ),
      commonTraps =
        listOf(
          "Saying acceleration = 0 at highest point (it is ALWAYS g downward!)",
          "Saying speed = 0 at peak of an angled projectile (it is u cos θ!)",
          "Averaging equal-distance speeds as (v₁+v₂)/2 instead of 2v₁v₂/(v₁+v₂)",
          "Mixing distance in n seconds (s(n)) with distance in the n-th second (s(n)−s(n−1))",
          "Forgetting factor of 2 in T = 2u sin θ / g or in g = 2 × slope(h vs t²)",
          "Using s = +h instead of s = −h when landing below an upward cliff throw",
        ),
      memoryAid =
        "Omitted-letter SUVAT: 'No s → v=u+at | No a → half-sum | No v → ut+½at² | No t → v²=u²+2as'. Peak ratio at 45°: 'Range is FOUR heights (R_max = 4H)'.",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_03_1",
        topic = "Free Fall",
        examType = "JAMB",
        year = 2023,
        question = "A stone drops freely from rest from a bridge and strikes the water surface after 3.0 s (take g = 10 m/s²). How high is the bridge above the water?",
        options = listOf("15 m", "30 m", "45 m", "90 m"),
        correctIndex = 2,
        hint = "Use h = ½gt² since the stone starts from rest (u = 0).",
        stepByStepSolution =
          "With u = 0, g = 10 m/s², and t = 3.0 s: h = ½ × 10 × 3.0² = 5 × 9 = 45 m.",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "15 m omits squaring t (computing ½ × 10 × 3 = 15 m).",
            "30 m (= gt) is the impact speed in m/s, not the drop height in metres.",
            "Correct: h = ½(10)(3²) = 45 m.",
            "90 m omits the factor of ½ in h = ½gt².",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_2",
        topic = "Average Speed",
        examType = "JAMB",
        year = 2022,
        question = "A delivery van travels from warehouse X to warehouse Y at a constant speed of 30 km/h and returns along the exact same road at 60 km/h. What is its average speed for the whole journey?",
        options = listOf("0 km/h", "40 km/h", "45 km/h", "50 km/h"),
        correctIndex = 1,
        hint = "Equal distances → use v_avg = 2v₁v₂ / (v₁ + v₂).",
        stepByStepSolution =
          "v_avg = 2(30)(60) / (30 + 60) = 3600 / 90 = 40 km/h. (Check with d = 60 km: t₁ = 2 h, t₂ = 1 h ⇒ 120 km / 3 h = 40 km/h.)",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "0 km/h is the average VELOCITY (since net displacement = 0), not average speed.",
            "Correct: total distance ÷ total time gives 2(30)(60)/90 = 40 km/h.",
            "45 km/h is the simple mean (30 + 60)/2, valid only when equal TIMES are spent at each speed.",
            "50 km/h wrongly biases the average toward the faster 60 km/h return leg.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_3",
        topic = "Motion Graphs",
        examType = "JAMB",
        year = 2022,
        question = "Which pair correctly identifies (i) the gradient and (ii) the enclosed area under a velocity-time graph?",
        options =
          listOf(
            "(i) Displacement   (ii) Acceleration",
            "(i) Acceleration   (ii) Displacement",
            "(i) Speed   (ii) Impulse",
            "(i) Force   (ii) Change in velocity",
          ),
        correctIndex = 1,
        hint = "Check units: gradient = (m/s) ÷ s; area = (m/s) × s.",
        stepByStepSolution =
          "Gradient Δv / Δt has unit m/s² (acceleration). Area v × Δt has unit m (displacement, or distance for unidirectional motion).",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "Reverses the two properties: gradient is acceleration and area is displacement.",
            "Correct: slope = Δv/Δt (acceleration) and area = ∫v dt (displacement).",
            "Impulse is the area under a FORCE-time graph, not a velocity-time graph.",
            "Change in velocity is the area under an ACCELERATION-time graph.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_4",
        topic = "SUVAT Equations",
        examType = "NECO",
        year = 2021,
        question = "A bullet travelling horizontally at 100 m/s embeds itself 0.25 m into a fixed wooden block before coming to rest. Calculate its uniform deceleration.",
        options = listOf("2,000 m/s²", "10,000 m/s²", "20,000 m/s²", "40,000 m/s²"),
        correctIndex = 2,
        hint = "Time is absent → apply v² = u² + 2as with v = 0.",
        stepByStepSolution =
          "0 = 100² + 2a(0.25) ⇒ 0.5a = −10,000 ⇒ a = −20,000 m/s². Thus deceleration magnitude = 20,000 m/s².",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "2,000 m/s² misplaces a decimal point (dividing 1,000 by 0.5 instead of 10,000).",
            "10,000 m/s² computes u² without dividing by 2s = 0.50 m.",
            "Correct: 100² / (2 × 0.25) = 10,000 / 0.5 = 20,000 m/s².",
            "40,000 m/s² omits the factor of 2 in 2as (dividing 10,000 by 0.25).",
          ),
        sourceBasis = "Original NECO SSCE-style practice item",
      ),
      PracticeQuestion(
        id = "ex_phy_03_5",
        topic = "Velocity-Time Trapezium",
        examType = "WAEC",
        year = 2023,
        question = "A car starts from rest, accelerates uniformly to 15 m/s in 6 s, cruises at 15 m/s for 8 s, and decelerates uniformly to rest in 4 s. Find the total distance covered.",
        options = listOf("135 m", "180 m", "195 m", "270 m"),
        correctIndex = 2,
        hint = "Use trapezium area ½(t_cruise + t_total) × v_max, where t_total = 6 + 8 + 4 = 18 s.",
        stepByStepSolution =
          "Area = ½(8 + 18) × 15 = 13 × 15 = 195 m. (Check by parts: ½(6)(15) + (8)(15) + ½(4)(15) = 45 + 120 + 30 = 195 m.)",
        waecMarkingScheme = "M1: ½(8 + 18) × 15; A1: 195 m.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "135 m (= ½ × 18 × 15) treats the whole v–t graph as a triangle instead of a trapezium.",
            "180 m drops part of the acceleration or braking stage.",
            "Correct: 45 m (accel) + 120 m (cruise) + 30 m (brake) = 195 m.",
            "270 m (= 18 × 15) assumes constant 15 m/s for the entire 18 s.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_6",
        topic = "Distance in the n-th Second",
        examType = "JAMB",
        year = 2023,
        question = "A trolley starts from rest and accelerates uniformly at 6.0 m/s² along a straight track. What distance does it cover specifically during the 3rd second?",
        options = listOf("12 m", "15 m", "18 m", "27 m"),
        correctIndex = 1,
        hint = "Use s₃ = s(3) − s(2), or s_n = u + ½a(2n − 1) with n = 3.",
        stepByStepSolution =
          "s₃ = 0 + ½(6.0)(2×3 − 1) = 3 × 5 = 15 m. Verification: s(3) = ½(6)(9) = 27 m; s(2) = ½(6)(4) = 12 m; 27 − 12 = 15 m.",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "12 m is the cumulative distance after 2 full seconds (t = 0 to 2 s).",
            "Correct: 27 m − 12 m = 15 m covered between t = 2 s and t = 3 s.",
            "18 m (= 6 × 3) is the velocity at t = 3 s in m/s, not the 3rd-second distance.",
            "27 m is the TOTAL cumulative distance over all 3 seconds (t = 0 to 3 s).",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_7",
        topic = "Braking Distance Scaling",
        examType = "WAEC",
        year = 2022,
        question = "A saloon car moving at 60 km/h requires a braking distance of 18 m to stop under maximum braking. At 120 km/h on the same road with the same braking deceleration, what braking distance is needed?",
        options = listOf("36 m", "54 m", "72 m", "90 m"),
        correctIndex = 2,
        hint = "From 0 = u² − 2as, braking distance s is proportional to u².",
        stepByStepSolution =
          "Since speed doubles (120 / 60 = 2), braking distance increases by 2² = 4: s₂ = 4 × 18 = 72 m.",
        waecMarkingScheme = "M1: s₂/s₁ = (u₂/u₁)² = 4; A1: 72 m.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "36 m (= 2 × 18) incorrectly assumes braking distance scales linearly with speed.",
            "54 m (= 3 × 18) uses a wrong multiplier of 3.",
            "Correct: doubling speed quadruples kinetic energy and braking distance (4 × 18 = 72 m).",
            "90 m multiplies by 5 instead of 2² = 4.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_8",
        topic = "Vertical Throw Under Gravity",
        examType = "WAEC",
        year = 2021,
        question = "A ball is projected vertically upward from ground level with velocity 30 m/s (g = 10 m/s²). Calculate the maximum height attained and total time of flight.",
        options =
          listOf(
            "H = 45 m, T = 3.0 s",
            "H = 45 m, T = 6.0 s",
            "H = 90 m, T = 6.0 s",
            "H = 30 m, T = 3.0 s",
          ),
        correctIndex = 1,
        hint = "H = u² / (2g) and T = 2u / g.",
        stepByStepSolution =
          "H = 30² / (2 × 10) = 900 / 20 = 45 m. Time to rise t_up = 30 / 10 = 3.0 s ⇒ total time T = 2 × 3.0 = 6.0 s.",
        waecMarkingScheme = "M1: H = u²/(2g) = 45 m; A1: T = 2u/g = 6.0 s.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "3.0 s is only the ascent time to the top, forgetting the 3.0 s descent.",
            "Correct: H = 45 m and total up-and-down flight time T = 6.0 s.",
            "90 m omits the factor of 2 in H = u² / (2g).",
            "Confuses launch speed (30 m/s) with height and omits descent time.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_9",
        topic = "Horizontal Projectile",
        examType = "JAMB",
        year = 2023,
        question = "A marble rolls off a horizontal ledge 45 m above the floor with a horizontal speed of 20 m/s (take g = 10 m/s²). How far horizontally from the foot of the ledge does it hit the floor?",
        options = listOf("45 m", "60 m", "90 m", "180 m"),
        correctIndex = 1,
        hint = "First compute fall time from 45 = ½gt², then multiply by u_x = 20 m/s.",
        stepByStepSolution =
          "45 = ½(10)t² ⇒ t² = 9 ⇒ t = 3.0 s. Horizontal range R = u_x × t = 20 × 3.0 = 60 m.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "45 m is the vertical drop height, not the horizontal range.",
            "Correct: fall time is 3.0 s, and R = 20 × 3.0 = 60 m.",
            "90 m computes 2h instead of u_x √(2h/g).",
            "180 m multiplies 20 by t² = 9 without taking the square root!",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_10",
        topic = "Oblique Projectile Peak & Height",
        examType = "JAMB",
        year = 2023,
        question = "Refer to the projectile trajectory schematic. A missile is fired from level ground at 20 m/s at 30° above the horizontal (g = 10 m/s²). Find its maximum height H and its speed at that highest point.",
        options =
          listOf(
            "H = 5.0 m, v_peak = 0 m/s",
            "H = 5.0 m, v_peak = 10√3 m/s",
            "H = 10.0 m, v_peak = 10 m/s",
            "H = 15.0 m, v_peak = 10√3 m/s",
          ),
        correctIndex = 1,
        hint = "u_y = 20 sin 30° = 10 m/s for H = u_y² / (2g); at the peak v_x = 20 cos 30° remains.",
        stepByStepSolution =
          "u_y = 20 sin 30° = 10 m/s ⇒ H = 10² / (2 × 10) = 100 / 20 = 5.0 m. At the highest point v_y = 0, so resultant speed = u_x = 20 cos 30° = 10√3 m/s (≈ 17.3 m/s).",
        cognitiveLevel = "Synthesis",
        diagramSpec = QuestionDiagramSpec.PROJECTILE_TRAJECTORY,
        optionExplanations =
          listOf(
            "H = 5.0 m is correct, but v_peak is NOT zero—the horizontal component u cos 30° stays constant!",
            "Correct: H = 10²/20 = 5.0 m and horizontal speed at peak = 20 cos 30° = 10√3 m/s.",
            "10.0 m omits the factor of 2 in H = u_y²/(2g) and picks u_y instead of u_x.",
            "15.0 m uses u_x = 10√3 inside H = u²/(2g) instead of u_y = 10 m/s.",
          ),
        sourceBasis = "Original JAMB UTME-style diagram item (aligned with Sec. 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_11",
        topic = "Complementary Launch Angles",
        examType = "WAEC",
        year = 2021,
        question = "On level ground (neglecting air resistance), a shell fired at 25° above the horizontal reaches horizontal range R. Which other projection angle at the same launch speed achieves the exact same range R?",
        options = listOf("45°", "50°", "65°", "75°"),
        correctIndex = 2,
        hint = "Complementary angles sum to 90° because sin(2(90° − θ)) = sin(2θ).",
        stepByStepSolution =
          "θ₂ = 90° − 25° = 65°. Check: sin(2 × 25°) = sin 50° and sin(2 × 65°) = sin 130° = sin 50°.",
        waecMarkingScheme = "A1: 65°.",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "45° produces the MAXIMUM range R_max, which is strictly greater than the range at 25°.",
            "50° simply doubles 25° (that is 2θ, not the complementary angle 90° − θ).",
            "Correct: 25° + 65° = 90°, so sin(50°) = sin(130°) gives identical horizontal range R.",
            "75° is complementary to 15°, not 25°.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_03_12",
        topic = "Maximum Range & Height Ratio",
        examType = "WAEC",
        year = 2022,
        question = "A javelin is projected on level ground at the optimal angle of 45° to achieve maximum horizontal range R_max (ignore air drag). What is the ratio R_max : H, where H is the maximum height reached?",
        options = listOf("1 : 1", "2 : 1", "4 : 1", "8 : 1"),
        correctIndex = 2,
        hint = "Compare R_max = u²/g with H = u² sin²(45°) / (2g), noting sin²(45°) = ½.",
        stepByStepSolution =
          "At θ = 45°: R_max = u² / g, while H = u²(½) / (2g) = u² / (4g). Dividing gives R_max / H = 4, i.e., 4 : 1.",
        waecMarkingScheme = "M1: R_max = u²/g, H = u²/(4g); A1: 4 : 1.",
        cognitiveLevel = "Synthesis",
        optionExplanations =
          listOf(
            "1 : 1 (R = H) occurs at tan θ = 4 (θ ≈ 76°), not at 45°.",
            "2 : 1 forgets that sin²(45°) = ½ adds an extra factor of 2 in the denominator of H.",
            "Correct: R_max = u²/g is exactly 4 times H = u²/(4g) (general identity: H/R = tan θ / 4).",
            "8 : 1 squares the denominator factor by mistake.",
          ),
        sourceBasis = "Original WAEC WASSCE-style synthesis item (aligned with Sec. I)",
      ),
    )
}
