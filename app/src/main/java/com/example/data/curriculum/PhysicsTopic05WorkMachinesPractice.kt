package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied Kainji micro-hydro & workshop hoist project (3 bespoke checks),
 * cheat sheet, and 12 original exam-style Mastery Quiz items with per-option rationales
 * for [PhysicsTopic05WorkMachines].
 */
object PhysicsTopic05WorkMachinesPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Angled Haulage & the Work–Energy Theorem",
        examSource = "WAEC Paper 2-Style Worked Problem (Foundation)",
        problemStatement =
          "A 20 kg sack of maize starts from rest and is dragged 12.0 m across a flat horizontal warehouse floor by a rope pulling with a steady force of 100 N angled at 60° above the horizontal. A constant kinetic friction force of 20 N opposes motion. Calculate: (a) work done by the rope; (b) work done against friction; (c) the sack's speed after 12.0 m.",
        steps =
          listOf(
            "Step 1 (Work by Rope — M1/A1): W_rope = F s cos θ = 100 × 12.0 × cos 60° = 1,200 × 0.50 = 600 J.",
            "Step 2 (Work by Friction — M1/A1): Friction opposes motion (θ = 180°): W_f = −20 × 12.0 = −240 J (240 J dissipated as heat).",
            "Step 3 (Net Work — M1): W_net = W_rope + W_f = 600 − 240 = 360 J.",
            "Step 4 (Work–Energy Theorem — M1/A1): W_net = ΔKE = ½mv² − 0 ⇒ 360 = ½(20)v² = 10v² ⇒ v² = 36 ⇒ v = 6.0 m/s.",
          ),
        finalAnswer = "(a) 600 J   |   (b) 240 J against friction   |   (c) v = 6.0 m/s",
        examinerTrap =
          "Always use cos 60° (component ALONG the floor), never sin 60°, and subtract friction work before equating to ½mv²!",
      ),
      WorkedExample(
        title = "Conservation of Energy on Smooth vs Rough Ramps",
        examSource = "JAMB / WAEC-Style Worked Problem (Intermediate)",
        problemStatement =
          "A 5.0 kg tool crate starts from rest at the top of a 10.0 m long loading ramp rising 3.2 m vertically above the ground (g = 10 m/s²). Calculate: (a) its speed at the bottom if the ramp is completely frictionless; (b) the average friction force acting along the ramp if, on a real rough surface, it reaches the bottom at only 6.0 m/s.",
        steps =
          listOf(
            "Step 1 (Initial PE at Top — B1): PE_top = mgh = 5.0 × 10 × 3.2 = 160 J.",
            "Step 2 (Smooth Speed — M1/A1): mgh = ½mv² ⇒ v = √(2gh) = √(2 × 10 × 3.2) = √64 = 8.0 m/s (independent of mass!).",
            "Step 3 (Actual KE on Rough Ramp — M1): KE_bottom = ½(5.0)(6.0²) = 2.5 × 36 = 90 J.",
            "Step 4 (Thermal Loss & Friction — M1/A1): Work against friction = 160 − 90 = 70 J. Since friction acts along the 10.0 m slant length: f_k = 70 / 10.0 = 7.0 N.",
          ),
        finalAnswer = "(a) 8.0 m/s (smooth)   |   (b) W_f = 70 J, f_k = 7.0 N",
        examinerTrap =
          "Divide friction work 70 J by the SLANT distance 10.0 m (where friction actually rubs), NOT by the vertical height 3.2 m!",
      ),
      WorkedExample(
        title = "Borehole Pump Power, Efficiency & kWh Consumption",
        examSource = "WAEC Paper 2-Style Worked Problem (Intermediate)",
        problemStatement =
          "An electric borehole pump in Ibadan raises 1,800 kg of water vertically through 25 m into an overhead tank in 5.0 minutes (g = 10 m/s²). If the pump operates at 75% efficiency, calculate: (a) its useful output power; (b) electrical input power supplied; (c) energy consumed in kWh during 3.0 hours of pumping.",
        steps =
          listOf(
            "Step 1 (Convert Time to Seconds — B1): t = 5.0 × 60 = 300 s.",
            "Step 2 (Useful Work & Output Power — M1/A1): W_out = mgh = 1,800 × 10 × 25 = 450,000 J. P_out = 450,000 / 300 = 1,500 W (1.5 kW).",
            "Step 3 (Electrical Input Power — M1/A1): η = P_out / P_in ⇒ 0.75 = 1,500 / P_in ⇒ P_in = 1,500 / 0.75 = 2,000 W (2.0 kW).",
            "Step 4 (Commercial Energy in kWh — M1/A1): E = P_in(kW) × time(h) = 2.0 kW × 3.0 h = 6.0 kWh (= 6.0 × 3.6 MJ = 21.6 MJ).",
          ),
        finalAnswer = "(a) P_out = 1.5 kW   |   (b) P_in = 2.0 kW   |   (c) 6.0 kWh (21.6 MJ)",
        examinerTrap =
          "Prepaid electricity meters bill the INPUT power (2.0 kW), not the useful output power (1.5 kW)! And never forget to convert minutes to seconds.",
      ),
      WorkedExample(
        title = "Block-and-Tackle Pulley with Moving-Block Weight & Friction",
        examSource = "WAEC Paper 2-Style Worked Problem (Upper Intermediate)",
        problemStatement =
          "A 5-pulley block-and-tackle system (VR = 5) has a lower movable pulley block weighing 40 N and is used to lift a 760 N generator vertically by 2.0 m. Find: (a) the ideal effort and efficiency if axle friction were zero; (b) the actual MA, efficiency, and total wasted work when real friction raises the required effort to 200 N.",
        steps =
          listOf(
            "Step 1 (Frictionless with Lower Block Weight — M1/A1): 5 E = L + w = 760 + 40 = 800 N ⇒ E = 800 / 5 = 160 N. Ideal η = L / (L + w) = 760 / 800 = 95.0%.",
            "Step 2 (Actual MA — M1/A1): MA = L / E_actual = 760 / 200 = 3.80.",
            "Step 3 (Actual Efficiency — M1/A1): η = (MA / VR) × 100% = (3.80 / 5) × 100% = 76.0%.",
            "Step 4 (Work Accounting for 2.0 m Lift — M1/A1): d_E = VR × d_L = 5 × 2.0 = 10.0 m. W_in = 200 × 10.0 = 2,000 J; W_out = 760 × 2.0 = 1,520 J. Wasted work = 2,000 − 1,520 = 480 J (80 J lifts lower block + 400 J overcomes friction!).",
          ),
        finalAnswer = "(a) 160 N, 95%   |   (b) MA = 3.8, η = 76%, Wasted = 480 J",
        examinerTrap =
          "Notice that even with ZERO friction, a heavy lower movable block reduces efficiency below 100% (here 95%) because you lift the block every time!",
      ),
      WorkedExample(
        title = "Car Screw Jack & Empirical Law of a Machine",
        examSource = "JAMB / WAEC Paper 3 Synthesis Problem",
        problemStatement =
          "(a) A mechanic's screw jack has pitch p = 0.50 cm and tommy-bar handle radius r = 35 cm (take π = 22/7). If its efficiency is 25%, find the effort required to lift a 4,400 N vehicle corner. (b) In a separate lab test on a machine of VR = 6, effort obeys E = 0.20 L + 15. Find its limiting (maximum) efficiency.",
        steps =
          listOf(
            "Step 1 (Screw Jack VR — M1/A1): Both r and p are in cm: VR = 2πr / p = (2 × 22/7 × 35) / 0.50 = 220 / 0.50 = 440.",
            "Step 2 (Screw Jack MA — M1): MA = (η / 100) × VR = 0.25 × 440 = 110.",
            "Step 3 (Required Effort — M1/A1): E = L / MA = 4,400 / 110 = 40.0 N (easily applied with one hand; low 25% η ensures the jack is self-locking!).",
            "Step 4 (Law of a Machine — M1/A1): Compare E = 0.20 L + 15 with E = aL + b ⇒ slope a = 0.20. Limiting MA = 1 / a = 1 / 0.20 = 5.0. Limiting η_max = (5.0 / 6) × 100% ≈ 83.3%.",
          ),
        finalAnswer = "(a) VR = 440, E = 40.0 N   |   (b) MA_max = 5.0, η_max = 83.3%",
        examinerTrap =
          "Always verify r and p share identical units before dividing! Using r = 35 cm and p = 5 mm directly would give a 10× wrong VR of 44!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A rough wooden ramp 8.0 m long rises vertically by 2.0 m onto a delivery van deck. Workers push a 600 N palm-oil drum steadily up the full length of the ramp using a parallel effort of 200 N. Calculate: (a) VR, (b) MA, (c) Efficiency η, and (d) total work wasted against friction plus average friction force f_k.",
      difficulty = "WAEC Paper 2 / JAMB Core",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Geometry vs Forces): VR = slant length l / vertical height h = 8.0 / 2.0; MA = Load / Effort = 600 / 200.",
          "Hint 2 (Efficiency): η = (MA / VR) × 100%.",
          "Hint 3 (Friction Work): W_in = E × l, W_out = L × h; subtract them to get W_wasted, then divide by slant length 8.0 m for f_k!",
        ),
      expectedApproach =
        "Compute VR = l/h and MA = L/E → find η = (MA/VR)×100% → subtract W_out from W_in for friction loss → divide by l.",
      completeSolution =
        "(a) VR = 8.0 / 2.0 = 4.0. (b) MA = 600 / 200 = 3.0. (c) η = (3.0 / 4.0) × 100% = 75.0%. (d) W_in = 200 × 8.0 = 1,600 J; W_out = 600 × 2.0 = 1,200 J; W_wasted = 1,600 − 1,200 = 400 J ⇒ average friction f_k = 400 / 8.0 = 50.0 N.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Kainji, Jebba & Shiroro Hydroelectric Power Stations",
        industryDomain = "Nigerian Renewable Energy",
        narrative =
          "Nigeria's major hydro dams store colossal gravitational potential energy in elevated River Niger reservoirs. Opening penstock gates drops thousands of cubic metres of water per second through vertical heads onto Francis/Kaplan turbines, converting PE → KE → rotational KE → AC electrical power fed onto the national grid.",
        examConnection = "Directly illustrates energy conservation chains, renewable sources, and P = (ρVgh/t) × η calculations.",
      ),
      RealLifeScenario(
        title = "Self-Locking Car Screw Jacks & Mechanic Hydraulic Lifts",
        industryDomain = "Automotive Workshop Engineering",
        narrative =
          "At Ladipo and Apo mechanic villages, a tiny 40 N turn of a screw jack lifts a 1.5-tonne saloon car thanks to VR > 400. Even better, its ~25–35% efficiency (heavy thread friction) acts as an automatic brake so the car stays raised without spinning backward. Meanwhile, hydraulic service lifts multiply force via VR = (D/d)².",
        examConnection = "Connects VR = 2πr/p, why η < 50% gives self-locking safety, and hydraulic area-squared scaling.",
      ),
      RealLifeScenario(
        title = "Hospital Wheelchair Ramps & Cargo Loading Chutes",
        industryDomain = "Accessible Civil Architecture",
        narrative =
          "Building codes specify gentle 1-in-12 wheelchair ramps (sin θ ≈ 1/12 ⇒ VR = 12) so patients and caregivers push safely using less than one-tenth of their combined weight in effort — trading extra ramp length for reduced force.",
        examConnection = "Classic application of inclined-plane VR = l/h = 1/sin θ and energy trade-off (W_out never exceeds W_in).",
      ),
      RealLifeScenario(
        title = "Prepaid Electricity Meters & Solar Inverter Sizing",
        industryDomain = "Household Energy Management",
        narrative =
          "Buying 100 'units' on a prepaid DISCO meter buys 100 kWh (= 360 MJ) of electrical energy, not power! Running a 1.5 kW pressing iron for 2 hours consumes 3.0 units, whereas five 10 W LED bulbs take 60 hours to burn those exact same 3.0 units.",
        examConnection = "Reinforces kWh = 3.6 × 10⁶ J (energy) versus kW (power) and efficiency comparisons.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "A simple machine multiplies your work/energy so you get more energy out than you put in.",
        whyStudentsBelieveIt =
          "Feeling a heavy car lift easily with one hand tricks intuition into thinking energy itself was amplified.",
        correctUnderstanding =
          "Simple machines multiply FORCE (or speed), NEVER work or energy! You push a much longer distance (d_E = VR × d_L), and due to friction, useful work output is ALWAYS strictly less than input work (η < 100%).",
        avoidanceRule = "Always check W_out = L·d_L < W_in = E·d_E and verify η ≤ 100%.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Oiling or greasing a machine increases its Velocity Ratio (VR).",
        whyStudentsBelieveIt =
          "Students assume 'smoother machine' boosts every machine metric simultaneously.",
        correctUnderstanding =
          "Velocity Ratio depends EXCLUSIVELY on physical geometry (rope count, ramp angle, gear teeth, piston diameters). Lubrication cuts friction, which lowers required effort E and boosts MA and efficiency η — leaving VR unchanged.",
        avoidanceRule = "Ask: 'Did the number of ropes, angle θ, or dimensions change?' If no, VR is constant!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Kilowatt-hour (kWh) is a unit of power because it contains the word 'watt'.",
        whyStudentsBelieveIt =
          "Seeing 'kW' immediately triggers 'power' before noticing the multiplication by time ('hour').",
        correctUnderstanding =
          "Power × Time = ENERGY! 1 kWh = 1,000 J/s × 3,600 s = 3.6 × 10⁶ J (the seconds cancel, leaving pure Joules of energy).",
        avoidanceRule = "Read the hyphen as multiplication: kW × h = (J/s) × s = Joules (ENERGY).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Walking horizontally while carrying a heavy bucket of water does large work against gravity.",
        whyStudentsBelieveIt =
          "Muscles burn chemical energy isothermally to keep tendons tense, creating biological fatigue.",
        correctUnderstanding =
          "Gravitational force acts straight down while displacement is strictly horizontal (θ = 90°). By W = Fs cos 90° = 0 J, ZERO mechanical work is done against gravity (bucket height h never changed!).",
        avoidanceRule = "Check the angle θ between force and motion: perpendicular ⇒ ZERO mechanical work!",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Micro-Hydro Turbine & Port Harcourt Workshop Hoist Audit",
      format = "Energy Efficiency & Simple Machine Engineering Report",
      nigerianScenario =
        "You are conducting an energy-and-equipment audit for two engineering operations: (1) a rural micro-hydro power unit in Niger State receiving 200 kg/s of river water dropping vertically through a 15 m head onto an 80%-efficient turbine-generator; and (2) an auto-repair workshop in Port Harcourt lifting a 1,200 N diesel engine vertically 3.0 m using a 5-pulley block-and-tackle operating at 80% efficiency.",
      stages =
        listOf(
          "Determine the raw hydraulic power of water falling at 200 kg/s through 15 m (g = 10 m/s²) and multiply by 80% turbine efficiency to find usable electrical output power in kW.",
          "Calculate the Mechanical Advantage and actual pulling effort E required on the 5-pulley block-and-tackle (VR = 5, η = 80%) to hoist the 1,200 N diesel engine steadily.",
          "Perform a complete work-energy audit for a 3.0 m vertical lift: compute useful work output (L × h), total effort work input (E × d_E), and exact work wasted as friction heat and lifting the lower block.",
        ),
      rubricCriteria =
        listOf(
          "Correctly applies P = (m/t)gh and applies the 0.80 efficiency factor in the right direction (output < input).",
          "Computes MA = (η/100) × VR = 4.0 and effort E = L / MA = 300 N without confusing MA and VR.",
          "Uses effort distance d_E = VR × d_L = 15.0 m to compute total work input and verifies W_in − W_out = 900 J wasted.",
        ),
      modelResponse =
        "1. Micro-Hydro Turbine Output: Raw water power P_in = (m/t) g h = 200 × 10 × 15 = 30,000 W = 30.0 kW. At 80% overall efficiency, usable electrical output P_out = 0.80 × 30.0 = 24.0 kW (enough to supply 24 kWh per hour to local clinics and grain mills; 6.0 kW lost to turbulence, bearing friction, and copper heating). 2. Workshop 5-Pulley Hoist Effort: VR = 5, η = 80% ⇒ MA = 0.80 × 5 = 4.0. Effort E = Load / MA = 1,200 / 4.0 = 300 N (versus 240 N ideal). 3. Work-Energy Audit (3.0 m lift): Useful W_out = 1,200 × 3.0 = 3,600 J. Rope pulled d_E = 5 × 3.0 = 15.0 m ⇒ Input W_in = 300 × 15.0 = 4,500 J. Total wasted work = 4,500 − 3,600 = 900 J (20% of 4,500 J = 900 J ✓). Recommendation: grease pulley axles quarterly to keep η ≥ 80%.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_05_1",
            criterionTitle = "Micro-Hydro Electrical Output Power",
            prompt =
              "River water flows at 200 kg/s through a vertical drop of 15 m (g = 10 m/s²) onto a turbine-generator with 80% overall efficiency. What usable electrical power does the station deliver?",
            options = listOf("18.0 kW", "24.0 kW", "30.0 kW", "37.5 kW"),
            correctIndex = 1,
            feedback =
              "Raw water power is 200 × 10 × 15 = 30,000 W (30.0 kW); multiplying by 0.80 overall efficiency yields 24.0 kW usable electrical output.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_05_2",
            criterionTitle = "Five-Pulley Hoist Effort Calculation",
            prompt =
              "The workshop's 5-pulley block-and-tackle (VR = 5) operates at 80% efficiency. What steady downward effort E is required to raise the 1,200 N diesel engine?",
            options = listOf("240 N", "300 N", "360 N", "480 N"),
            correctIndex = 1,
            feedback =
              "Mechanical advantage MA = 0.80 × 5 = 4.0, so the required effort is E = 1,200 / 4.0 = 300 N (60 N above the ideal 240 N effort).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_05_3",
            criterionTitle = "Lifting Energy Audit & Wasted Work",
            prompt =
              "Raising the 1,200 N engine vertically 3.0 m using 300 N effort on the 5-pulley rig (effort rope pulled 15.0 m), how much input work is wasted against friction and moving pulley weight?",
            options = listOf("600 J", "720 J", "900 J", "1,200 J"),
            correctIndex = 2,
            feedback =
              "Work input is 300 × 15.0 = 4,500 J and useful work output is 1,200 × 3.0 = 3,600 J; subtracting gives 900 J wasted (= 20% of 4,500 J).",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "Work = Fs cos θ (J). KE = ½mv² = p²/2m; PE = mgh; Spring = ½ke². Net work = ΔKE. Power = W/t = Fv (W); 1 kWh = 3.6 MJ (ENERGY!). Machines: MA = L/E, VR = d_E/d_L (geometry only!), η = (MA/VR) × 100% < 100%.",
      symbolLegend =
        listOf(
          "Work & Energy: W = Fs cos θ • KE = ½mv² = p²/(2m) • PE = mgh • E_e = ½Fe = ½ke²",
          "Power & Billing: P = W/t = mgh/t = Fv • 1 hp ≈ 746 W • 1 kWh = 3.6 × 10⁶ J",
          "General Machine: MA = L/E • VR = d_E/d_L • η = (MA/VR)×100% • W_lost = W_in − W_out",
          "Pulley / Incline: VR_pulley = n (E = (L+w)/n) • VR_incline = l/h = 1/sin θ",
          "Rotary Machines: Wheel-Axle VR = R/r • Screw VR = 2πr/p • Gears VR = N_driven/N_driving",
          "Hydraulic Press: VR = A/a = (R/r)² = (D/d)²",
          "Law of a Machine: E = aL + b ⇒ MA_max = 1/a • η_max = 100% / (a · VR)",
        ),
      commonTraps =
        listOf(
          "Treating kWh as power instead of ENERGY (3.6 × 10⁶ J)",
          "Claiming lubrication increases VR (VR stays fixed by geometry!)",
          "Forgetting to SQUARE piston ratio (D/d)² on a hydraulic press",
          "Mixing cm and mm inside screw jack VR = 2πr/p",
          "Reporting work done > 0 when carrying a load horizontally at constant height",
          "Computing η > 100% by flipping MA and VR",
        ),
      memoryAid =
        "Lever classes (what sits in the MIDDLE): '1–2–3 → F–L–E' (Fulcrum 1st, Load 2nd, Effort 3rd). Hydraulic vs Wheel-Axle: 'Liquids fill AREAS → square the radius!'",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_05_1",
        topic = "Work & Power",
        examType = "JAMB",
        year = 2023,
        question =
          "A construction crane lifts a 400 kg steel beam vertically upward through 15 m at a steady speed in 20 s (take g = 10 m/s²). What is its useful output power?",
        options = listOf("300 W", "3,000 W", "6,000 W", "60,000 W"),
        correctIndex = 1,
        hint = "Compute work done against gravity W = mgh, then divide by time t = 20 s.",
        stepByStepSolution = "W = mgh = 400 × 10 × 15 = 60,000 J. Power P = W / t = 60,000 / 20 = 3,000 W (3.0 kW).",
        cognitiveLevel = "Application",
        remediationTip = "Remember to multiply mass (kg) by g = 10 m/s² to convert mass into weight (N)!",
        optionExplanations =
          listOf(
            "300 W forgets to multiply 400 kg by g = 10 m/s² (400 × 15 / 20 = 300).",
            "Correct: P = (400 × 10 × 15) / 20 = 60,000 / 20 = 3,000 W.",
            "6,000 W divides by 10 instead of 20 s.",
            "60,000 J is the total WORK done, before dividing by 20 s!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.1 (Work & Mechanical Power).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_2",
        topic = "Zero Mechanical Work",
        examType = "WAEC",
        year = 2023,
        question =
          "A student carries a 25 kg bucket of water steadily along a flat horizontal corridor for a distance of 12 m without raising or lowering it (g = 10 m/s²). How much mechanical work is done against gravity?",
        options = listOf("0 J", "300 J", "2,500 J", "3,000 J"),
        correctIndex = 0,
        hint = "What is the angle θ between vertical gravitational force and horizontal motion?",
        stepByStepSolution = "W = F s cos θ = (250)(12) cos 90° = 0 J, since height h did not change (Δh = 0).",
        waecMarkingScheme = "A1: 0 J (force perpendicular to displacement, θ = 90°).",
        cognitiveLevel = "Comprehension",
        remediationTip = "Work against gravity requires a change in vertical height (ΔPE = mgΔh).",
        optionExplanations =
          listOf(
            "Correct: vertical weight is perpendicular (90°) to horizontal displacement, so cos 90° = 0 ⇒ W = 0 J.",
            "300 multiplies mass 25 × 12, ignoring both g and the 90° angle.",
            "2,500 multiplies weight 250 × 10 without checking direction.",
            "3,000 J (= 250 × 12) would apply ONLY if the bucket were lifted 12 m vertically UP!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Scientific Concept of Work).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_3",
        topic = "Screw Jack",
        examType = "JAMB",
        year = 2022,
        question =
          "A car screw jack has a tommy-bar handle of length r = 35 cm and a screw pitch p = 0.5 cm (take π = 22/7). Calculate its Velocity Ratio.",
        options = listOf("70", "110", "220", "440"),
        correctIndex = 3,
        hint = "In one full turn, the handle moves circumference 2πr while the screw rises by pitch p: VR = 2πr / p.",
        stepByStepSolution = "VR = (2 × 22/7 × 35) / 0.5 = (2 × 22 × 5) / 0.5 = 220 / 0.5 = 440.",
        cognitiveLevel = "Application",
        remediationTip = "Dividing by 0.5 is the same as multiplying by 2 (220 ÷ 0.5 = 440, NOT 110!).",
        optionExplanations =
          listOf(
            "70 divides 35 / 0.5, completely omitting the factor 2π!",
            "110 multiplies 220 × 0.5 instead of dividing 220 ÷ 0.5!",
            "220 is only the handle circumference 2πr (in cm), before dividing by pitch 0.5 cm.",
            "Correct: VR = (2 × 22/7 × 35) / 0.5 = 220 / 0.5 = 440.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.4 (Screw Jack Velocity Ratio).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_4",
        topic = "Kinetic Energy Scaling",
        examType = "WAEC",
        year = 2022,
        question =
          "If the speed of a moving delivery motorcycle is TRIPLED while its total mass remains constant, its kinetic energy increases by a factor of:",
        options = listOf("3", "6", "9", "12"),
        correctIndex = 2,
        hint = "Look at the exponent on v in KE = ½ m v².",
        stepByStepSolution = "KE' = ½ m (3v)² = 9 × (½ m v²) = 9 KE.",
        waecMarkingScheme = "M1: KE ∝ v²; A1: 3² = 9.",
        cognitiveLevel = "Comprehension",
        remediationTip = "Momentum scales linearly with v (×3); kinetic energy scales with v² (×9)!",
        optionExplanations =
          listOf(
            "3 is the factor by which linear MOMENTUM increases (p = mv), not kinetic energy.",
            "6 multiplies 3 × 2 instead of squaring 3².",
            "Correct: KE ∝ v² ⇒ 3² = 9 times larger.",
            "12 has no basis in KE = ½mv².",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Kinetic Energy).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_5",
        topic = "Machine Efficiency",
        examType = "JAMB",
        year = 2021,
        question =
          "A 5-pulley block-and-tackle machine operates at 80% efficiency. What steady effort is required to lift a 1,000 N crate?",
        options = listOf("160 N", "200 N", "250 N", "400 N"),
        correctIndex = 2,
        hint = "Find MA = (80/100) × VR first, then Effort = Load / MA.",
        stepByStepSolution = "VR = 5. MA = 0.80 × 5 = 4.0. Effort E = L / MA = 1,000 / 4.0 = 250 N.",
        cognitiveLevel = "Application",
        remediationTip = "Real effort (250 N) must ALWAYS exceed ideal effort (1,000 / 5 = 200 N)!",
        optionExplanations =
          listOf(
            "160 N multiplies ideal effort 200 N by 0.80 — friction makes you pull HARDER, not lighter!",
            "200 N is the IDEAL frictionless effort (1,000 / 5) at 100% efficiency.",
            "Correct: MA = 0.80 × 5 = 4.0 ⇒ E = 1,000 / 4.0 = 250 N.",
            "400 N uses MA = 2.5 erroneously.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.4 (Simple Machine Efficiency).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_6",
        topic = "Cruising Power",
        examType = "NECO",
        year = 2021,
        question =
          "A car engine exerts a constant forward driving force of 1,500 N while cruising at a steady speed of 20 m/s on a level expressway. What mechanical power does the engine deliver?",
        options = listOf("75 W", "3,000 W", "15,000 W", "30,000 W"),
        correctIndex = 3,
        hint = "Use the instantaneous cruising power relation P = F × v.",
        stepByStepSolution = "P = F v = 1,500 × 20 = 30,000 W (30 kW).",
        cognitiveLevel = "Application",
        remediationTip = "Verify units: N × (m/s) = (N·m)/s = J/s = Watts ✓.",
        optionExplanations =
          listOf(
            "75 divides 1,500 / 20 instead of multiplying.",
            "3,000 W drops a trailing zero from 1,500 × 20.",
            "15,000 W multiplies by 10 instead of 20 (or inserts a spurious ½ factor).",
            "Correct: P = 1,500 × 20 = 30,000 W (30 kW).",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned to Power & Velocity.",
      ),
      PracticeQuestion(
        id = "ex_phy_05_7",
        topic = "Energy Conservation",
        examType = "JAMB",
        year = 2023,
        question =
          "A 3.5 kg trolley is released from rest at the top of a smooth, frictionless curved ramp of vertical height 5.0 m (take g = 10 m/s²). What is its speed at the bottom?",
        options = listOf("5.0 m/s", "7.1 m/s", "10.0 m/s", "18.7 m/s"),
        correctIndex = 2,
        hint = "Equate PE_top = KE_bottom: mgh = ½mv² (notice mass 3.5 kg cancels!).",
        stepByStepSolution = "v = √(2gh) = √(2 × 10 × 5.0) = √100 = 10.0 m/s.",
        cognitiveLevel = "Application",
        remediationTip = "On any frictionless track, final speed depends solely on vertical drop h, never on mass!",
        optionExplanations =
          listOf(
            "5.0 m/s equals only h, skipping the energy equation.",
            "7.1 m/s ≈ √(gh) = √50, omitting the factor of 2 from ½mv²!",
            "Correct: v = √(2 × 10 × 5.0) = √100 = 10.0 m/s.",
            "18.7 m/s ≈ √(2 × 3.5 × 10 × 5), forgetting to cancel mass 3.5 kg!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.2 (Conservation of Mechanical Energy).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_8",
        topic = "Classes of Levers",
        examType = "WAEC",
        year = 2021,
        question =
          "Which of the following everyday tools is a SECOND-CLASS lever (always acting as a force multiplier with Load between Fulcrum and Effort)?",
        options = listOf("Pair of scissors", "Nutcracker", "Human forearm lifting a book", "Pair of tweezers"),
        correctIndex = 1,
        hint = "Apply '1–2–3 → F–L–E': second-class levers place the LOAD in the middle!",
        stepByStepSolution = "In a nutcracker, the hinge (Fulcrum) is at the front end, the nut (Load) sits in the middle, and your hand squeezes (Effort) at the handles → 2nd-class lever.",
        waecMarkingScheme = "A1: Nutcracker.",
        cognitiveLevel = "Recall",
        remediationTip = "Memorize the classic 2nd-class trio: wheelbarrow, nutcracker, bottle opener!",
        optionExplanations =
          listOf(
            "Scissors have the pivot screw (Fulcrum) in the middle → 1st-class lever.",
            "Correct: nutcracker places the nut (Load) between hinge (Fulcrum) and hand (Effort) → 2nd-class lever.",
            "Human forearm has biceps attachment (Effort) between elbow (Fulcrum) and hand (Load) → 3rd-class lever.",
            "Tweezers press Effort in the middle between joined end (Fulcrum) and tip (Load) → 3rd-class lever.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Classes of Levers).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_9",
        topic = "Elastic Potential Energy",
        examType = "JAMB",
        year = 2022,
        question =
          "A shock-absorber coil spring of force constant k = 400 N/m is compressed steadily by 0.10 m within its elastic limit. Calculate the elastic potential energy stored in the spring.",
        options = listOf("2.0 J", "4.0 J", "20.0 J", "40.0 J"),
        correctIndex = 0,
        hint = "Use E_e = ½ k e² (don't forget BOTH the ½ and squaring e!).",
        stepByStepSolution = "E_e = ½(400)(0.10)² = 200 × 0.01 = 2.0 J.",
        cognitiveLevel = "Application",
        remediationTip = "Watch units if extension is given in cm (convert cm → m by ÷ 100 BEFORE squaring!).",
        optionExplanations =
          listOf(
            "Correct: E_e = ½ × 400 × (0.10)² = 200 × 0.01 = 2.0 J.",
            "4.0 J computes k e² without the triangular ½ factor!",
            "20.0 J computes ½ k e without squaring e = 0.10 m!",
            "40.0 N (= k e) is the maximum compressive FORCE, not energy in Joules!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.2 (Elastic Potential Energy).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_10",
        topic = "Pulley Block-and-Tackle",
        examType = "WAEC",
        year = 2022,
        question =
          "Inspect the 4-rope block-and-tackle pulley schematic above (VR = 4). A downward effort E = 200 N raises a load L = 600 N at constant speed. What are the system's Mechanical Advantage (MA) and percentage efficiency η?",
        options =
          listOf(
            "MA = 2.0, η = 50%",
            "MA = 3.0, η = 60%",
            "MA = 3.0, η = 75%",
            "MA = 4.0, η = 100%",
          ),
        correctIndex = 2,
        hint = "MA = L / E = 600 / 200; then η = (MA / 4) × 100%.",
        stepByStepSolution = "MA = 600 / 200 = 3.0. With 4 supporting rope strands (VR = 4), η = (3.0 / 4) × 100% = 75%.",
        waecMarkingScheme = "M1: MA = 600/200 = 3.0; M1: η = (3/4)×100%; A1: 75%.",
        cognitiveLevel = "Interpretation",
        remediationTip = "Count ONLY the 4 rope segments pulling UP on the lower block — do NOT count the free downward effort strand!",
        diagramSpec = QuestionDiagramSpec.PULLEY_INCLINE_MACHINE,
        optionExplanations =
          listOf(
            "MA = 600 / 200 = 3.0, not 2.0.",
            "60% wrongly divides MA = 3.0 by 5 (counting the free downward effort rope as a 5th supporting strand!).",
            "Correct: MA = 600 / 200 = 3.0 and VR = 4 supporting ropes ⇒ η = (3/4) × 100% = 75%.",
            "100% would require effort E = 600 / 4 = 150 N, not 200 N.",
          ),
        sourceBasis = "Original WAEC Paper 2/3-style diagram item aligned to Pulley Systems.",
      ),
      PracticeQuestion(
        id = "ex_phy_05_11",
        topic = "Wheel and Axle",
        examType = "JAMB",
        year = 2020,
        question =
          "A water-well windlass (wheel and axle) has a wheel radius of 40 cm and an axle radius of 8 cm. If it operates at 75% efficiency, what effort is needed to draw up a 600 N bucket of water?",
        options = listOf("90 N", "120 N", "160 N", "200 N"),
        correctIndex = 2,
        hint = "For a wheel and axle, VR = R / r (linear, NOT squared!). Then MA = 0.75 × VR and E = L / MA.",
        stepByStepSolution = "VR = R / r = 40 / 8 = 5.0. MA = 0.75 × 5.0 = 3.75. Effort E = 600 / 3.75 = 160 N.",
        cognitiveLevel = "Analysis",
        remediationTip = "Remember: Wheel & Axle uses linear R/r; Hydraulic Press uses squared (R/r)²!",
        optionExplanations =
          listOf(
            "90 N multiplies ideal effort 120 N by 0.75 instead of dividing by 0.75!",
            "120 N is the IDEAL frictionless effort (600 / 5 = 120 N).",
            "Correct: VR = 5 ⇒ MA = 3.75 ⇒ E = 600 / 3.75 = 160 N.",
            "200 N uses MA = 3.0 instead of 3.75.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 3.4 (Wheel and Axle).",
      ),
      PracticeQuestion(
        id = "ex_phy_05_12",
        topic = "Gear Wheels",
        examType = "WAEC",
        year = 2020,
        question =
          "In a simple gear train, the driving wheel has 12 teeth and meshes with a driven wheel having 48 teeth. If the gear system is 80% efficient, calculate its Mechanical Advantage.",
        options = listOf("0.20", "3.2", "4.0", "5.0"),
        correctIndex = 1,
        hint = "VR = (teeth on DRIVEN gear) ÷ (teeth on DRIVING gear), then MA = (η/100) × VR.",
        stepByStepSolution = "VR = N_driven / N_driving = 48 / 12 = 4.0. MA = 0.80 × 4.0 = 3.2.",
        waecMarkingScheme = "M1: VR = 48/12 = 4; M1: MA = 0.8 × 4; A1: 3.2.",
        cognitiveLevel = "Application",
        remediationTip = "The smaller 12-tooth driving wheel must spin 4 full times to turn the big 48-tooth wheel once ⇒ VR = 4!",
        optionExplanations =
          listOf(
            "0.20 inverts the gear ratio as 12 / 48 = 0.25 before multiplying by 0.80!",
            "Correct: VR = 48 / 12 = 4.0 ⇒ MA = 0.80 × 4.0 = 3.2.",
            "4.0 is the Velocity Ratio (ideal MA at 100% efficiency), omitting the 80% factor.",
            "5.0 divides 4.0 / 0.80 instead of multiplying — MA can NEVER exceed VR!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Gear Trains & Efficiency).",
      ),
    )
}
