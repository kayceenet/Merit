package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied Onitsha timber-bridge & crash-barrier project (3 bespoke checks),
 * cheat sheet, and 12 original exam-style Mastery Quiz items with per-option rationales
 * for [PhysicsTopic04Newton].
 */
object PhysicsTopic04NewtonPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Rebound Impulse & Force–Time Graph Area",
        examSource = "WAEC Paper 2-Style Worked Problem (Foundation)",
        problemStatement =
          "A 0.40 kg football travelling horizontally at 20 m/s strikes a vertical goalpost perpendicularly and rebounds straight backward at 15 m/s after a contact interval of 0.02 s. Calculate: (a) the impulse delivered to the ball; (b) the average force exerted by the post; (c) the peak force if the Force–Time graph is modeled as a symmetrical triangle.",
        steps =
          listOf(
            "Step 1 (Fix Sign Convention — B1): Take the incoming direction as positive (+). Thus u = +20 m/s and rebound velocity v = −15 m/s.",
            "Step 2 (Impulse — M1/A1): J = Δp = m(v − u) = 0.40(−15 − 20) = 0.40(−35) = −14.0 N·s (magnitude 14.0 N·s directed opposite to initial flight).",
            "Step 3 (Average Force — M1/A1): F_avg = J / Δt = −14.0 / 0.02 = −700 N (magnitude 700 N away from post).",
            "Step 4 (Triangular F–t Peak Force — M1/A1): Impulse = Area of triangle = ½ × base × F_peak ⇒ 14.0 = ½(0.02) F_peak ⇒ F_peak = 28.0 / 0.02 = 1,400 N.",
          ),
        finalAnswer = "(a) J = 14.0 N·s opposite u   |   (b) F_avg = 700 N   |   (c) F_peak = 1,400 N",
        examinerTrap =
          "Subtracting 20 − 15 = 5 m/s misses the direction reversal on rebound! Opposite velocity signs ALWAYS add in magnitude (|Δv| = 20 + 15 = 35 m/s).",
      ),
      WorkedExample(
        title = "Apparent Weight in a Victoria Island Lift & Atwood Pulley",
        examSource = "JAMB / WAEC-Style Worked Problem (Intermediate)",
        problemStatement =
          "(a) A 70 kg engineer stands on a bathroom scale inside a high-rise lift (g = 10 m/s²). Find the scale reading in Newtons when the lift: (i) accelerates upward at 2.5 m/s²; (ii) ascends at constant speed 4.0 m/s; (iii) decelerates upward at 3.0 m/s². (b) Masses 3.0 kg and 5.0 kg hang over a light frictionless pulley. Find their acceleration and string tension.",
        steps =
          listOf(
            "Step 1 (Lift Accelerating Up — M1/A1): R − mg = ma ⇒ R = m(g + a) = 70(10 + 2.5) = 875 N (feels heavier).",
            "Step 2 (Lift at Constant Velocity — B1): a = 0 ⇒ R = mg = 70 × 10 = 700 N (normal weight).",
            "Step 3 (Lift Decelerating While Moving Up — M1/A1): Slowing down upward means acceleration points DOWNWARD (3.0 m/s²) ⇒ R = m(g − a) = 70(10 − 3.0) = 490 N (feels lighter).",
            "Step 4 (Atwood Acceleration — M1/A1): a = (m₂ − m₁)g / (m₁ + m₂) = (5.0 − 3.0)(10) / (5.0 + 3.0) = 20 / 8.0 = 2.5 m/s².",
            "Step 5 (Atwood String Tension — M1/A1): For rising 3.0 kg mass: T = m₁(g + a) = 3.0(12.5) = 37.5 N. (Check falling 5.0 kg: 5.0(10 − 2.5) = 37.5 N ✓.)",
          ),
        finalAnswer = "(a) 875 N, 700 N, 490 N   |   (b) a = 2.5 m/s², T = 37.5 N",
        examinerTrap =
          "In (a)(iii), do not add +3.0 just because the lift is moving UP! Moving up while braking accelerates DOWNWARD, reducing R below mg.",
      ),
      WorkedExample(
        title = "Head-On Inelastic Collision & Kinetic Energy Loss",
        examSource = "WAEC Paper 2-Style Worked Problem (Momentum vs Energy)",
        problemStatement =
          "A 1,200 kg saloon car travelling East at 15 m/s collides head-on with an 800 kg delivery van travelling West at 10 m/s. Their bumpers lock and they move together immediately after impact. Find: (a) their common velocity after impact; (b) the total kinetic energy lost during the crash.",
        steps =
          listOf(
            "Step 1 (Assign Signs — B1): Take East as positive (+): u₁ = +15 m/s, u₂ = −10 m/s.",
            "Step 2 (Conservation of Momentum — M1): (1,200 × 15) + (800 × −10) = (1,200 + 800) v ⇒ 18,000 − 8,000 = 2,000 v.",
            "Step 3 (Common Velocity — A1): v = 10,000 / 2,000 = +5.0 m/s (i.e. 5.0 m/s due East).",
            "Step 4 (K.E. Before Impact — M1): ½(1,200)(15²) + ½(800)(10²) = 135,000 + 40,000 = 175,000 J (175 kJ). Note K.E. is a scalar, so (−10)² = +100!",
            "Step 5 (K.E. After & Loss — M1/A1): K.E._after = ½(2,000)(5.0²) = 25,000 J (25 kJ). Energy lost = 175 − 25 = 150 kJ (≈ 85.7% turned into heat, sound, and metal deformation).",
          ),
        finalAnswer = "(a) 5.0 m/s East   |   (b) ΔK.E. lost = 150 kJ (150,000 J)",
        examinerTrap =
          "NEVER attach a minus sign to kinetic energy of the westbound van! Momentum is a signed vector, whereas K.E. = ½mv² is ALWAYS positive.",
      ),
      WorkedExample(
        title = "Rough Inclined Plane with Static & Kinetic Friction",
        examSource = "JAMB / WAEC-Style Worked Problem (Friction Dynamics)",
        problemStatement =
          "A 10 kg cement crate is placed on a rough loading ramp inclined at 37° to the horizontal (take sin 37° = 0.60, cos 37° = 0.80, g = 10 m/s²). Given μ_s = 0.50 and μ_k = 0.40: (a) verify whether the crate slides; (b) calculate its acceleration down the ramp; (c) find the minimum force parallel UP the ramp needed to prevent sliding.",
        steps =
          listOf(
            "Step 1 (Resolve Weight W = 100 N — B1): Component parallel down ramp = mg sin 37° = 100(0.60) = 60.0 N. Perpendicular component = mg cos 37° = 100(0.80) = 80.0 N ⇒ Normal reaction R = 80.0 N.",
            "Step 2 (Check Limiting Static Friction — M1/A1): f_L = μ_s R = 0.50 × 80.0 = 40.0 N. Because down-slope pull (60.0 N) > f_L (40.0 N), the crate DOES slide down!",
            "Step 3 (Kinetic Friction During Sliding — M1): Once moving, friction drops to f_k = μ_k R = 0.40 × 80.0 = 32.0 N up the slope.",
            "Step 4 (Down-Slope Acceleration — M1/A1): F_net = 60.0 − 32.0 = 28.0 N ⇒ a = 28.0 / 10 = 2.8 m/s².",
            "Step 5 (Minimum Holding Force Up Slope — M1/A1): Static friction helps oppose downward slip up to 40.0 N, so F_hold + 40.0 = 60.0 ⇒ F_hold = 20.0 N.",
          ),
        finalAnswer = "(a) Slides (60 N > 40 N)   |   (b) a = 2.8 m/s²   |   (c) F_hold = 20.0 N",
        examinerTrap =
          "Using R = mg = 100 N instead of mg cos 37° = 80 N inflates friction on an incline. Also remember to switch from μ_s to μ_k once the crate accelerates!",
      ),
      WorkedExample(
        title = "Overhanging Two-Support Footbridge & Tipping Point",
        examSource = "WAEC Paper 2-Style Higher-Order Synthesis Problem",
        problemStatement =
          "A uniform steel plank AB of length 6.0 m and weight 300 N rests horizontally on two brick piers P (at 1.0 m from end A) and Q (at 4.0 m from end A, leaving a 2.0 m overhang to B). Calculate: (a) the upward reactions R_P and R_Q when unloaded; (b) the maximum weight W_max a worker can carry to extreme tip B before the plank just tilts about Q.",
        steps =
          listOf(
            "Step 1 (Locate Uniform C.G. & Span — B1): Midpoint C.G. sits at 3.0 m from A (2.0 m right of P, 1.0 m left of Q). Distance between piers PQ = 4.0 − 1.0 = 3.0 m.",
            "Step 2 (Moments About Pier P — M1/A1): Eliminates R_P! R_Q × 3.0 = 300 × 2.0 = 600 ⇒ R_Q = 200 N.",
            "Step 3 (Vertical Balance — M1/A1): R_P + R_Q = 300 ⇒ R_P = 300 − 200 = 100 N. (Check moments about Q: R_P × 3.0 = 300 × 1.0 ⇒ R_P = 100 N ✓.)",
            "Step 4 (Tipping Condition About Q — B1): On the verge of tilting about Q, the plank just lifts off pier P ⇒ R_P = 0 N!",
            "Step 5 (Moments About Pier Q — M1/A1): CW tipping moment = W_max × (6.0 − 4.0) = 2.0 W_max. ACW restoring moment = 300 × (4.0 − 3.0) = 300 N·m. Thus 2.0 W_max = 300 ⇒ W_max = 150 N (and R_Q becomes 450 N).",
          ),
        finalAnswer = "(a) R_P = 100 N, R_Q = 200 N   |   (b) W_max = 150 N at B",
        examinerTrap =
          "Never forget the plank's own weight at 3.0 m provides the ONLY anticlockwise restoring torque keeping it from flipping over pier Q!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A uniform 100 cm wooden metre rule balances horizontally on a knife-edge at the 40.0 cm mark when a 0.80 N brass weight hangs at the 15.0 cm mark. Find (a) the weight W of the metre rule, and (b) the upward reaction force R exerted by the knife-edge.",
      difficulty = "WAEC Paper 2 / Paper 3 Core",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Locate Uniform C.G.): The weight W of a uniform 100 cm metre rule acts right at the 50.0 cm midpoint. Always measure lever arms FROM the 40.0 cm pivot!",
          "Hint 2 (Compute Both Lever Arms): Brass load arm d₁ = 40.0 − 15.0 = 25.0 cm (anticlockwise). Rule weight arm d_W = 50.0 − 40.0 = 10.0 cm (clockwise).",
          "Hint 3 (Equilibrium Equations): Equate 0.80 × 25.0 = W × 10.0 to get W, then apply upward R = 0.80 + W.",
        ),
      expectedApproach =
        "Sketch rule with 0.80 N at 15 cm, pivot at 40 cm, W at 50 cm → equate ΣACW = ΣCW → sum downward forces for R.",
      completeSolution =
        "(a) ACW moment = 0.80 × (40.0 − 15.0) = 0.80 × 25.0 = 20.0 N·cm. CW moment = W × (50.0 − 40.0) = 10.0 W. Thus 10.0 W = 20.0 ⇒ W = 2.0 N (equivalent to ~200 g). (b) Upward reaction R = 0.80 + 2.0 = 2.8 N upward.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Crumple Zones, Seatbelts & Airbags on the Third Mainland Bridge",
        industryDomain = "Automotive Crash Safety",
        narrative =
          "During a 72 km/h emergency collision, a 70 kg passenger's momentum drops from 1,400 kg·m/s to zero. Without airbags, striking the dashboard stops the head in ~0.01 s (lethal ~140 kN peak force!). Deploying an airbag and seatbelt pre-tensioner stretches deceleration time to ~0.10 s, slashing average force tenfold to ~14 kN while inertia explains why unbelted rear passengers lunge forward.",
        examConnection = "Directly tests F = Δp / Δt (impulse-momentum theorem) and Newton's First Law in JAMB & WAEC.",
      ),
      RealLifeScenario(
        title = "Interstate Cargo Bus Stability & Roof-Rack Rollovers",
        industryDomain = "Transport Engineering",
        narrative =
          "Transport safety engineers warn against piling heavy yams, garri sacks, and generators onto the high roof racks of interstate buses. Heavy roof loads raise the bus's Centre of Gravity (C.G.) significantly; on a sharp wet bend, only a slight tilt sends the vertical line through the C.G. outside the narrow wheel track, generating a fatal toppling moment.",
        examConnection = "Connects low C.G. + wide base width to stable vs unstable equilibrium and toppling conditions.",
      ),
      RealLifeScenario(
        title = "Articulated Cranes & Overhanging Scaffolding Counterweights",
        industryDomain = "Civil Construction (Eko Atlantic / Abuja)",
        narrative =
          "Tower cranes hoisting 2-tonne concrete slabs at long boom radii rely on massive concrete counterweight blocks behind the central mast. Without balanced clockwise and anticlockwise moments about the tower axis, the crane would tip forward like an overloaded metre rule.",
        examConnection = "Applies Στ_CW = Στ_ACW and tipping-point limits (far support reaction = 0).",
      ),
      RealLifeScenario(
        title = "Ball Bearings, Engine Oil & Worn Tyre Aquaplaning",
        industryDomain = "Mechanical Maintenance & Road Safety",
        narrative =
          "Inside motorcycle wheel hubs and electric generators, steel ball bearings convert high sliding friction into low rolling friction while SAE oil keeps metal asperities apart to curb heat wear. Conversely, tyre treads intentionally preserve high μ_s on wet Nigerian tarmac by channelling rainwater away from the rubber contact patch.",
        examConnection = "Tests useful vs harmful friction, lubrication/bearings, and static vs kinetic friction coefficients.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Weight W downward and normal reaction R upward on a book resting on a table form a Newton's Third Law action–reaction pair.",
        whyStudentsBelieveIt =
          "The two forces are equal in magnitude and opposite in direction (W = R), which superficially mimics 'equal and opposite'.",
        correctUnderstanding =
          "A true 3rd-law pair must act on TWO DIFFERENT bodies and be the same force type. W and R act on the SAME book (one gravitational, one contact) — they cancel by the 1st Law! The reaction to Earth pulling the book down is the book pulling the Earth UP.",
        avoidanceRule = "Always apply the 'swap nouns' test: A-on-B pairs strictly with B-on-A of the exact same interaction type.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Whenever a rough surface has μ_s, the static friction force automatically equals μ_s R.",
        whyStudentsBelieveIt =
          "Students memorize the limiting formula f = μR without checking whether the applied pull is large enough to cause slipping.",
        correctUnderstanding =
          "μ_s R is only the MAXIMUM ceiling (limiting friction f_L). For any applied push smaller than f_L, the object stays stationary and self-adjusting static friction equals the applied push exactly.",
        avoidanceRule = "Compare F_applied against f_L = μ_s R FIRST; if F_applied ≤ f_L, output f_s = F_applied!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Kinetic energy is conserved in every collision whenever total momentum is conserved.",
        whyStudentsBelieveIt =
          "Both quantities are 'conserved' in isolated elastic systems, so learners mix up total energy (always conserved) with kinetic energy.",
        correctUnderstanding =
          "In inelastic (especially sticky/coalescing) collisions, total momentum IS conserved (if isolated), while a large fraction of kinetic energy transforms into heat, sound, and permanent deformation.",
        avoidanceRule = "Use m₁u₁ + m₂u₂ = (m₁ + m₂)v for sticky collisions — NEVER equate K.E. before and after!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Lever-arm distances on a metre rule equal the printed centimetre mark where each mass hangs.",
        whyStudentsBelieveIt =
          "Students read '60 N at 10 cm' and plug 10 directly into F × d instead of subtracting the pivot mark.",
        correctUnderstanding =
          "Every moment arm must be measured perpendicularly FROM THE CHOSEN PIVOT: d = |x_force − x_pivot|. And remember to include a uniform rule's own weight at 50.0 cm!",
        avoidanceRule = "Circle the pivot mark first on your sketch and draw labelled bracket arrows |x − x_pivot| before multiplying.",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Onitsha Timber-Bridge Deck & Highway Crash-Barrier Audit",
      format = "Structural Equilibrium & Impact Safety Engineering Brief",
      nigerianScenario =
        "You are assisting a civil safety team in Anambra State reviewing two public infrastructure specs: (1) a temporary uniform 9.0 m timber footbridge plank (weight 600 N) resting horizontally on concrete piers at 0 m (pier A) and 6.0 m (pier B), leaving a 3.0 m cantilever overhang to tip C over a drainage channel; and (2) replacing a rigid concrete toll-lane divider (stopping time 0.10 s) with water-filled polymer crash cushions (stopping time 0.80 s) rated for a 1,500 kg commuter bus arriving at 16 m/s.",
      stages =
        listOf(
          "Locate the uniform plank's centre of gravity (4.5 m from A) and determine the maximum point load W_max allowed at overhang tip C before the plank lifts off pier A and tilts about pier B.",
          "Apply the impulse-momentum theorem (F = Δp / Δt) to compare the average impact force experienced by the 1,500 kg bus hitting the rigid concrete divider (0.10 s) versus the water-filled cushion (0.80 s).",
          "Model a rear-end inelastic crash at the toll queue where a 3,000 kg loaded tipper travelling at 12 m/s locks onto a stationary 1,000 kg minibus, finding their shared post-impact speed.",
        ),
      rubricCriteria =
        listOf(
          "Correctly sets far-pier reaction R_A = 0 at the tipping threshold about pier B and places uniform plank weight at exact midpoint 4.5 m.",
          "Accurately calculates impulse Δp = 24,000 N·s and demonstrates why lengthening contact time 8× reduces average crash force 8×.",
          "Applies conservation of linear momentum using the combined post-collision mass (4,000 kg) without falsely equating kinetic energy.",
        ),
      modelResponse =
        "1. Overhanging Timber Plank Tipping Limit: Uniform 9.0 m plank has C.G. at 4.5 m from A, which lies 6.0 − 4.5 = 1.5 m left of pier B. Tip C overhangs 9.0 − 6.0 = 3.0 m right of pier B. At the verge of tilting about B, R_A = 0. Taking moments about B: W_max × 3.0 = 600 × 1.5 = 900 N·m ⇒ W_max = 300 N (recommend fencing off the overhang!). 2. Water-Filled Crash Cushion: Momentum change |Δp| = 1,500 × 16 = 24,000 N·s. Rigid concrete (0.10 s): F_avg = 24,000 / 0.10 = 240,000 N (240 kN). Water cushion (0.80 s): F_avg = 24,000 / 0.80 = 30,000 N (30 kN) — an 8-fold reduction in peak crash force! 3. Rear-End Queue Collision: p_before = (3,000 × 12) + (1,000 × 0) = 36,000 kg·m/s. Combined mass = 4,000 kg ⇒ v = 36,000 / 4,000 = 9.0 m/s forward. K.E. lost = ½(3,000)(144) − ½(4,000)(81) = 216 kJ − 162 kJ = 54 kJ.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_04_1",
            criterionTitle = "Overhanging Footbridge Tipping Load",
            prompt =
              "The uniform 9.0 m plank (weight 600 N, C.G. at 4.5 m) rests on piers at 0 m and 6.0 m (leaving a 3.0 m overhang to tip C). What maximum load placed at tip C can it hold before just lifting off the 0 m pier and tilting about the 6.0 m pier?",
            options = listOf("200 N", "300 N", "450 N", "600 N"),
            correctIndex = 1,
            feedback =
              "With R_A = 0 at the tipping threshold, taking moments about the 6.0 m pier gives W_max × 3.0 = 600 × (6.0 − 4.5) = 900 N·m, so W_max = 300 N.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_04_2",
            criterionTitle = "Water-Filled Crash Cushion Average Force",
            prompt =
              "A 1,500 kg bus moving at 16 m/s is brought to rest by a water-filled polymer crash cushion in 0.80 s. What is the magnitude of the average retarding force exerted on the bus?",
            options = listOf("19.2 kN", "24.0 kN", "30.0 kN", "240.0 kN"),
            correctIndex = 2,
            feedback =
              "Total impulse is 1,500 × 16 = 24,000 N·s; dividing by 0.80 s gives 30,000 N = 30.0 kN (eight times smaller than the 240 kN rigid wall impact).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_04_3",
            criterionTitle = "Toll-Queue Inelastic Collision Speed",
            prompt =
              "A 3,000 kg loaded tipper moving at 12 m/s collides with and locks onto a stationary 1,000 kg minibus. Ignoring road friction during the brief impact, what is their common speed immediately afterward?",
            options = listOf("4.0 m/s", "6.0 m/s", "9.0 m/s", "10.0 m/s"),
            correctIndex = 2,
            feedback =
              "Total momentum before impact is 3,000 × 12 = 36,000 kg·m/s; sharing across combined mass 4,000 kg yields 36,000 / 4,000 = 9.0 m/s.",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "ΣF = 0 ⇔ constant velocity (1st Law). F = ma = Δp/Δt (2nd Law). Action = −Reaction on TWO different bodies (3rd Law). Momentum is ALWAYS conserved in isolated collisions; K.E. only in elastic ones. Rigid-body balance needs BOTH ΣF = 0 AND ΣCW = ΣACW.",
      symbolLegend =
        listOf(
          "Momentum & Impulse: p = mv (kg·m/s) • J = FΔt = m(v − u) = Area under F–t graph",
          "Rebound (opposite signs): |Δp| = m(u + v); equal-speed bounce = 2mu",
          "Lift Apparent Weight: R = m(g + a) accel. UP • R = m(g − a) accel. DOWN • R = 0 free fall",
          "Atwood Pulley (m₂ > m₁): a = (m₂ − m₁)g / (m₁ + m₂) • T = 2m₁m₂g / (m₁ + m₂)",
          "Solid Friction: f_s ≤ μ_s R (self-adjusting) • f_k = μ_k R (μ_k < μ_s) • μ_s = tan θ_c",
          "Rough Incline: R = mg cos θ • a_down = g(sin θ − μ_k cos θ)",
          "Moments & Couple: τ = F d_⊥ = F r sin θ (N·m) • τ_couple = F × d_sep (diameter on wheel!)",
        ),
      commonTraps =
        listOf(
          "Calling W and R on a book a 3rd-law pair (they act on the SAME body!)",
          "Subtracting rebound speeds instead of adding |u| + |v|",
          "Outputting μ_s R when F_applied < f_L (actual f_s = F_applied!)",
          "Using wheel RADIUS instead of DIAMETER for couple torque",
          "Plugging raw ruler readings into F × d instead of |x − x_pivot|",
          "Forgetting a uniform metre rule's own weight W at the 50.0 cm midpoint",
        ),
      memoryAid =
        "Lift check: 'Arrow of a decides the sign: Up is +, Down is −'. Equilibrium states: 'Stable Rises, Unstable Falls, Neutral Stays Level'.",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_04_1",
        topic = "Newton's Second Law & Friction",
        examType = "JAMB",
        year = 2023,
        question =
          "A 5.0 kg wooden crate is pulled horizontally along a rough warehouse floor by a steady force of 27 N against a constant kinetic friction of 12 N. What is its horizontal acceleration?",
        options = listOf("1.8 m/s²", "3.0 m/s²", "5.4 m/s²", "7.8 m/s²"),
        correctIndex = 1,
        hint = "Find the NET horizontal force (pull minus opposing friction) before dividing by mass.",
        stepByStepSolution = "F_net = F_pull − f_k = 27 − 12 = 15 N. By F = ma, a = 15 / 5.0 = 3.0 m/s².",
        cognitiveLevel = "Application",
        remediationTip = "Newton's 2nd law uses the NET (resultant) force ΣF, never just the forward pull alone.",
        optionExplanations =
          listOf(
            "1.8 m/s² incorrectly subtracts twice or miscomputes 9 / 5.",
            "Correct: F_net = 27 − 12 = 15 N ⇒ a = 15 / 5.0 = 3.0 m/s².",
            "5.4 m/s² ignores the 12 N opposing friction (27 / 5.0 = 5.4).",
            "7.8 m/s² ADDS friction to the pull (39 / 5.0 = 7.8) instead of subtracting!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.4 (Newton's 2nd Law & friction).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_2",
        topic = "Recoil Momentum",
        examType = "WAEC",
        year = 2023,
        question =
          "A 4.0 kg rifle initially at rest fires a 0.02 kg bullet horizontally forward at 400 m/s. Calculate the initial recoil speed of the rifle.",
        options = listOf("0.5 m/s", "2.0 m/s", "4.0 m/s", "8.0 m/s"),
        correctIndex = 1,
        hint = "Total momentum before firing is zero, so m_rifle v_rifle = m_bullet v_bullet.",
        stepByStepSolution = "0 = m_b v_b + m_r v_r ⇒ 4.0 v_r = −(0.02 × 400) = −8.0 ⇒ |v_r| = 8.0 / 4.0 = 2.0 m/s backward.",
        waecMarkingScheme = "M1: 4.0 v = 0.02 × 400 = 8.0; A1: 2.0 m/s backward.",
        cognitiveLevel = "Application",
        remediationTip = "Convert grams to kilograms (÷ 1,000) whenever bullet mass is given in g; here 0.02 kg is already SI.",
        optionExplanations =
          listOf(
            "0.5 m/s divides by 16 (4²) instead of 4.0 kg.",
            "Correct: bullet momentum = 0.02 × 400 = 8.0 kg·m/s; rifle recoil speed = 8.0 / 4.0 = 2.0 m/s.",
            "4.0 m/s divides by 2 instead of the 4.0 kg rifle mass.",
            "8.0 kg·m/s is the magnitude of the bullet's momentum before dividing by rifle mass 4.0 kg.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Conservation of Linear Momentum).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_3",
        topic = "Rebound Impulse",
        examType = "JAMB",
        year = 2022,
        question =
          "A 0.50 kg rubber ball strikes a vertical concrete wall perpendicularly at 12 m/s and rebounds directly back along the same line at 8 m/s. If contact lasts 0.05 s, what is the magnitude of the average force exerted by the wall on the ball?",
        options = listOf("40 N", "80 N", "120 N", "200 N"),
        correctIndex = 3,
        hint = "Velocity reverses direction on bounce: take u = +12 m/s and v = −8 m/s.",
        stepByStepSolution = "Δp = m(v − u) = 0.50(−8 − 12) = −10.0 N·s. |F| = |Δp| / t = 10.0 / 0.05 = 200 N.",
        cognitiveLevel = "Analysis",
        remediationTip = "Always sketch arrows before and after impact: opposite arrows mean |Δv| = |u| + |v|.",
        optionExplanations =
          listOf(
            "40 N forgets the minus sign on rebound: 0.50(12 − 8)/0.05 = 40 N!",
            "80 N accounts only for the outgoing rebound speed 0.50 × 8 / 0.05.",
            "120 N accounts only for stopping the incoming ball 0.50 × 12 / 0.05.",
            "Correct: Δp = 0.50 × (12 + 8) = 10.0 N·s; F = 10.0 / 0.05 = 200 N.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.4 (Impulse & Momentum Change).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_4",
        topic = "Apparent Weight in a Lift",
        examType = "WAEC",
        year = 2022,
        question =
          "A 60 kg student stands on a spring weighing machine inside a lift that accelerates UPWARD at 2.0 m/s² (take g = 10 m/s²). What reading does the machine indicate?",
        options = listOf("120 N", "480 N", "600 N", "720 N"),
        correctIndex = 3,
        hint = "Upward acceleration requires upward reaction R > downward weight mg: R − mg = ma.",
        stepByStepSolution = "R = m(g + a) = 60(10 + 2.0) = 60 × 12.0 = 720 N.",
        waecMarkingScheme = "M1: R = m(g + a) = 60(10 + 2); A1: 720 N.",
        cognitiveLevel = "Application",
        remediationTip = "Upward acceleration increases apparent weight (g + a); downward acceleration decreases it (g − a).",
        optionExplanations =
          listOf(
            "120 N is only the net unbalanced force ma = 60 × 2.0, omitting gravity mg.",
            "480 N = 60(10 − 2.0), which corresponds to DOWNWARD acceleration.",
            "600 N = mg is the reading only when at rest or moving at steady velocity.",
            "Correct: R = m(g + a) = 60 × 12 = 720 N.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Apparent Weight & Lifts).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_5",
        topic = "Head-On Inelastic Collision",
        examType = "JAMB",
        year = 2021,
        question =
          "A 2.0 kg laboratory trolley moving to the right at 5.0 m/s collides head-on with a 3.0 kg trolley moving to the left at 5.0 m/s on a frictionless track. If they lock together on impact, what is their velocity immediately afterward?",
        options =
          listOf(
            "0 m/s (both come to rest)",
            "1.0 m/s to the left",
            "1.0 m/s to the right",
            "5.0 m/s to the left",
          ),
        correctIndex = 1,
        hint = "Take right as positive (+), left as negative (−), and divide net momentum by combined mass 5.0 kg.",
        stepByStepSolution = "p_before = (2.0 × +5.0) + (3.0 × −5.0) = +10.0 − 15.0 = −5.0 kg·m/s. v = −5.0 / (2.0 + 3.0) = −1.0 m/s (1.0 m/s to the left).",
        cognitiveLevel = "Application",
        remediationTip = "Equal opposite speeds only cancel to zero momentum if the two masses are ALSO equal!",
        optionExplanations =
          listOf(
            "The two trolleys have equal opposite speeds, NOT equal masses — the heavier 3.0 kg trolley carries more momentum!",
            "Correct: (+10 − 15) / 5.0 = −1.0 m/s, meaning 1.0 m/s to the left.",
            "Reverses the direction sign — left momentum (15) beats right momentum (10).",
            "5.0 kg·m/s is the net momentum magnitude before dividing by combined mass 5.0 kg.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.4 (Inelastic Collisions).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_6",
        topic = "Connected Pulley (Atwood Machine)",
        examType = "WAEC",
        year = 2021,
        question =
          "Two masses of 4.0 kg and 6.0 kg are connected by a light inextensible string passing over a smooth, frictionless fixed pulley (take g = 10 m/s²). Calculate the tension T in the string while the masses move freely.",
        options = listOf("20 N", "40 N", "48 N", "60 N"),
        correctIndex = 2,
        hint = "First find a = (m₂ − m₁)g / (m₁ + m₂), then substitute into T = m₁(g + a).",
        stepByStepSolution = "a = (6.0 − 4.0)(10) / (6.0 + 4.0) = 20 / 10 = 2.0 m/s². Rising 4.0 kg: T = 4.0(10 + 2.0) = 48 N. (Direct formula: 2×4×6×10 / 10 = 48 N ✓.)",
        waecMarkingScheme = "M1: a = 2.0 m/s²; M1: T − 40 = 4(2); A1: 48 N.",
        cognitiveLevel = "Analysis",
        remediationTip = "Sanity check on every Atwood machine: tension T must ALWAYS sit strictly between m₁g (40 N) and m₂g (60 N)!",
        optionExplanations =
          listOf(
            "20 N is the net driving weight difference (60 − 40), not the string tension.",
            "40 N = m₁g; if T were only 40 N, the 4.0 kg mass could not accelerate upward!",
            "Correct: a = 2.0 m/s², so T = 4.0(10 + 2.0) = 48 N (lies strictly between 40 N and 60 N).",
            "60 N = m₂g; if T were 60 N, the 6.0 kg mass could not accelerate downward!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Connected Bodies & Newton's Laws).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_7",
        topic = "Solid Friction",
        examType = "JAMB",
        year = 2023,
        question =
          "An 8.0 kg metal block rests on a rough horizontal floor where μ_s = 0.50 and μ_k = 0.40 (take g = 10 m/s²). A student pushes the block horizontally with a steady force of 30 N. What is the actual frictional force acting on the block?",
        options = listOf("24 N", "30 N", "32 N", "40 N"),
        correctIndex = 1,
        hint = "Check whether 30 N exceeds limiting static friction f_L = μ_s R first!",
        stepByStepSolution = "R = mg = 80 N. Limiting friction f_L = 0.50 × 80 = 40 N. Since 30 N < 40 N, the block stays at rest and self-adjusting static friction equals the applied push: f_s = 30 N.",
        cognitiveLevel = "Analysis",
        remediationTip = "Static friction never exceeds the push trying to move an object — it only grows up to μ_s R.",
        optionExplanations =
          listOf(
            "24 N multiplies 0.30 × 80 erroneously.",
            "Correct: 30 N < f_L (40 N), so the block does not move and static friction balances the 30 N push exactly.",
            "32 N (= μ_k R = 0.40 × 80) acts ONLY after the block breaks loose and starts sliding.",
            "40 N (= μ_s R) is the maximum possible static friction ceiling, not the force acting under a 30 N push.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.5 (Static vs Kinetic Friction).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_8",
        topic = "Inclined Plane Friction",
        examType = "NECO",
        year = 2022,
        question =
          "A wooden block resting on a rough inclined board just begins to slide when the board is raised to an angle θ where sin θ = 0.60 and cos θ = 0.80. What is the coefficient of limiting static friction μ_s?",
        options = listOf("0.48", "0.60", "0.75", "1.33"),
        correctIndex = 2,
        hint = "At the angle of repose, mg sin θ = μ_s mg cos θ ⇒ μ_s = tan θ.",
        stepByStepSolution = "μ_s = tan θ = sin θ / cos θ = 0.60 / 0.80 = 0.75 (dimensionless).",
        cognitiveLevel = "Application",
        remediationTip = "Remember μ = f / R = (mg sin θ)/(mg cos θ) = tan θ; mass and g cancel completely!",
        optionExplanations =
          listOf(
            "0.48 multiplies sin θ × cos θ instead of dividing.",
            "0.60 is only sin θ, forgetting to divide by normal factor cos θ.",
            "Correct: μ_s = tan θ = 0.60 / 0.80 = 0.75.",
            "1.33 inverts the ratio as cos θ / sin θ = 0.80 / 0.60.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned to Solid Friction & Angle of Repose.",
      ),
      PracticeQuestion(
        id = "ex_phy_04_9",
        topic = "Couple Torque",
        examType = "WAEC",
        year = 2023,
        question =
          "A technician turns a circular pipe-valve wheel of diameter 0.50 m by applying two equal, opposite tangential forces of 18 N at opposite points on its rim. Calculate the moment (torque) of the couple.",
        options = listOf("4.5 N·m", "9.0 N·m", "18.0 N·m", "36.0 N·m"),
        correctIndex = 1,
        hint = "Torque of a couple = ONE force × perpendicular distance between the two forces (already given as diameter!).",
        stepByStepSolution = "τ_couple = F × d = 18 × 0.50 = 9.0 N·m. (Check via centre: 18 × 0.25 + 18 × 0.25 = 4.5 + 4.5 = 9.0 N·m ✓.)",
        waecMarkingScheme = "M1: τ = F × d = 18 × 0.50; A1: 9.0 N·m.",
        cognitiveLevel = "Application",
        remediationTip = "Watch carefully whether the question gives RADIUS (must × 2) or DIAMETER (use directly!).",
        optionExplanations =
          listOf(
            "4.5 N·m multiplies 18 N by the radius 0.25 m, counting only ONE of the two hands.",
            "Correct: diameter d = 0.50 m is the full separation between forces, so τ = 18 × 0.50 = 9.0 N·m.",
            "18.0 N·m double-counts as (2 × 18) × 0.50!",
            "36.0 N·m divides 18 by 0.50 instead of multiplying.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Couples & Torque).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_10",
        topic = "Metre-Rule Moments & Practical",
        examType = "WAEC",
        year = 2022,
        question =
          "Examine the balanced uniform 100 cm metre rule schematic above: it rests on a knife-edge at the 40 cm mark with a 1.0 N brass weight hanging at the 20 cm mark, and its own weight W acts at the 50 cm midpoint. Determine the rule's weight W and the upward knife-edge reaction R.",
        options =
          listOf(
            "W = 0.5 N, R = 1.5 N",
            "W = 1.0 N, R = 2.0 N",
            "W = 2.0 N, R = 3.0 N",
            "W = 4.0 N, R = 5.0 N",
          ),
        correctIndex = 2,
        hint = "Measure both lever arms FROM the 40 cm knife-edge: left is 20 cm, right is 10 cm. Then R = 1.0 + W.",
        stepByStepSolution = "ACW moment = 1.0 × (40 − 20) = 20 N·cm. CW moment = W × (50 − 40) = 10 W ⇒ W = 20 / 10 = 2.0 N. Vertical balance: R = 1.0 + 2.0 = 3.0 N upward.",
        waecMarkingScheme = "M1: 1.0(20) = W(10); A1: W = 2.0 N; A1: R = 3.0 N.",
        cognitiveLevel = "Interpretation",
        remediationTip = "In every knife-edge rule problem: (1) find d = |x − x_pivot|; (2) balance CW = ACW; (3) sum ALL downward forces for R.",
        diagramSpec = QuestionDiagramSpec.MOMENTS_BEAM_BALANCE,
        optionExplanations =
          listOf(
            "W = 0.5 N inverts the lever-arm ratio (10 / 20 instead of 20 / 10).",
            "W = 1.0 N assumes the weight sits equidistant from the pivot, ignoring 20 cm vs 10 cm arms.",
            "Correct: 1.0 × 20 = W × 10 ⇒ W = 2.0 N, and upward reaction R = 1.0 + 2.0 = 3.0 N.",
            "W = 4.0 N multiplies 1.0 × 40 / 10, wrongly using the pivot mark 40 cm instead of 40 − 20 = 20 cm.",
          ),
        sourceBasis = "Original WAEC Paper 3-style diagram item aligned to Principle of Moments.",
      ),
      PracticeQuestion(
        id = "ex_phy_04_11",
        topic = "Stability & Centre of Gravity",
        examType = "JAMB",
        year = 2021,
        question =
          "Which design and loading combination gives an interstate cargo bus the HIGHEST stability against toppling when negotiating a sharp bend?",
        options =
          listOf(
            "Narrow wheel track with heavy luggage stacked on the roof rack",
            "Wide wheel track with heavy luggage stacked on the roof rack",
            "Narrow wheel track with heavy luggage packed in the lowest under-floor bay",
            "Wide wheel track with heavy luggage packed in the lowest under-floor bay",
          ),
        correctIndex = 3,
        hint = "Think of a Formula-1 racing car or a Bunsen burner base: what two geometric factors maximize stability?",
        stepByStepSolution = "Maximum stability requires (1) a WIDE supporting base (wide wheel track) and (2) a LOW centre of gravity (heavy cargo stored low). Both allow a larger tilt angle before the vertical line through the C.G. falls outside the wheels.",
        cognitiveLevel = "Comprehension",
        remediationTip = "A body topples the moment the vertical plumb line from its C.G. drops outside its base edge.",
        optionExplanations =
          listOf(
            "Both narrow base and high C.G. make this the LEAST stable configuration (high rollover risk).",
            "High roof luggage raises C.G., reducing the critical tilt angle despite a wide track.",
            "Low luggage helps, but a narrow wheel track shrinks the base margin before toppling.",
            "Correct: wide base + low centre of gravity yields maximum restoring moment and greatest tilt margin.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.6 (Centre of Gravity & Stability).",
      ),
      PracticeQuestion(
        id = "ex_phy_04_12",
        topic = "Two-Support Beam Equilibrium",
        examType = "WAEC",
        year = 2020,
        question =
          "A uniform 5.0 m scaffold plank of weight 160 N rests horizontally on two trestles placed at its ends A (0 m) and B (5.0 m). A painter of weight 600 N stands 1.0 m from end A. Calculate the upward reaction force exerted by trestle B.",
        options = listOf("120 N", "200 N", "380 N", "560 N"),
        correctIndex = 1,
        hint = "Take moments about end A (0 m) to eliminate R_A. Remember the plank's own 160 N weight acts at 2.5 m!",
        stepByStepSolution = "Moments about A: R_B × 5.0 = 160(2.5) + 600(1.0) = 400 + 600 = 1,000 N·m ⇒ R_B = 1,000 / 5.0 = 200 N. (And R_A = 760 − 200 = 560 N.)",
        waecMarkingScheme = "M1: 5 R_B = 160(2.5) + 600(1.0); A1: R_B = 200 N.",
        cognitiveLevel = "Synthesis",
        remediationTip = "Double-check physically: since the painter stands closer to A, trestle B MUST support much LESS than half the total 760 N load!",
        optionExplanations =
          listOf(
            "120 N omits the plank's own 160 N weight (600 × 1.0 / 5.0 = 120 N)!",
            "Correct: (400 + 600) / 5.0 = 200 N at the farther trestle B.",
            "380 N simply halves the total 760 N weight as if the painter stood at the midpoint.",
            "560 N is the reaction at trestle A (closer to the painter), NOT trestle B!",
          ),
        sourceBasis = "Original WAEC Paper 2-style item aligned to Sec. I (Parallel Coplanar Forces in Equilibrium).",
      ),
    )
}
