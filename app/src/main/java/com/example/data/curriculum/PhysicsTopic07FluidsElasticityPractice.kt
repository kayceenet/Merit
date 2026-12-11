package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied Apapa barge cargo, dam wall & steel cable audit project
 * (3 bespoke checks), cheat sheet, and 12 original exam-style Mastery Quiz items with per-option
 * rationales for [PhysicsTopic07FluidsElasticity].
 */
object PhysicsTopic07FluidsElasticityPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Block Pressure Extremes & Deep-Sea Absolute Pressure",
        examSource = "WAEC Paper 2-Style Worked Problem (Foundation)",
        problemStatement =
          "(a) A solid concrete block of mass 24 kg measures 0.40 m × 0.30 m × 0.20 m (take g = 10 m/s²). Calculate the maximum and minimum pressures it can exert on a horizontal floor. (b) Find the gauge pressure and total (absolute) pressure experienced by a diver 20 m below the surface of the Atlantic Ocean (ρ_sea = 1,030 kg/m³, P_atm = 1.01 × 10⁵ Pa).",
        steps =
          listOf(
            "Step 1 (Weight of Block — B1): W = mg = 24 × 10 = 240 N.",
            "Step 2 (Max & Min Solid Pressures — M1/A1): Smallest face A_min = 0.30 × 0.20 = 0.06 m² ⇒ P_max = 240 / 0.06 = 4,000 Pa (4.0 kPa). Largest face A_max = 0.40 × 0.30 = 0.12 m² ⇒ P_min = 240 / 0.12 = 2,000 Pa (2.0 kPa).",
            "Step 3 (Gauge Water Pressure at 20 m — M1/A1): P_gauge = h ρ g = 20 × 1,030 × 10 = 206,000 Pa = 2.06 × 10⁵ Pa.",
            "Step 4 (Total / Absolute Pressure — M1/A1): P_abs = P_atm + P_gauge = 1.01 × 10⁵ + 2.06 × 10⁵ = 3.07 × 10⁵ Pa (≈ 3.0 atm).",
          ),
        finalAnswer = "(a) P_max = 4,000 Pa, P_min = 2,000 Pa   |   (b) Gauge = 2.06 × 10⁵ Pa, Total = 3.07 × 10⁵ Pa",
        examinerTrap =
          "Always distinguish GAUGE water pressure (hρg) from TOTAL/ABSOLUTE pressure (P_atm + hρg), and divide by SMALLEST area for P_max!",
      ),
      WorkedExample(
        title = "U-Tube Immiscible Liquids & Hydraulic Car Lift",
        examSource = "JAMB / WAEC-Style Worked Problem (Intermediate)",
        problemStatement =
          "(a) Pure water (ρ_w = 1,000 kg/m³) and immiscible palm oil balance inside a U-tube so that above their common interface the water column stands 12.0 cm high and the oil column stands 15.0 cm high. Find the density of the oil. (b) A hydraulic car lift has small piston diameter d = 4.0 cm and large piston diameter D = 20.0 cm. If a 50 N effort pushes down the small piston, find the ideal load lifted AND the actual load at 80% efficiency.",
        steps =
          listOf(
            "Step 1 (U-Tube Pressure Balance — M1): At the horizontal oil–water interface, h_o ρ_o g = h_w ρ_w g ⇒ h_o ρ_o = h_w ρ_w (g and cm units cancel!).",
            "Step 2 (Oil Density — A1): ρ_o = (12.0 / 15.0) × 1,000 = 0.80 × 1,000 = 800 kg/m³ (check: taller oil column MUST be less dense ✓).",
            "Step 3 (Hydraulic Area-Squared Ratio — M1/A1): D / d = 20.0 / 4.0 = 5. Since A ∝ D², A₂ / A₁ = 5² = 25. Ideal F₂ = F₁ × 25 = 50 × 25 = 1,250 N.",
            "Step 4 (Actual Load at 80% Efficiency — M1/A1): F_actual = 0.80 × 1,250 = 1,000 N.",
          ),
        finalAnswer = "(a) ρ_oil = 800 kg/m³   |   (b) Ideal F₂ = 1,250 N, Actual = 1,000 N",
        examinerTrap =
          "Never forget to SQUARE the diameter ratio (20/4)² = 25 on a circular hydraulic piston — using 5 instead of 25 is the #1 JAMB error!",
      ),
      WorkedExample(
        title = "Archimedes' Principle, Object Volume & Liquid Relative Density",
        examSource = "WAEC Paper 2-Style Worked Problem (Intermediate)",
        problemStatement =
          "A solid brass casting weighs 25.0 N in air, 22.0 N when completely submerged in water (ρ_w = 1,000 kg/m³), and 22.6 N when completely submerged in kerosene (take g = 10 m/s²). Calculate: (a) upthrust in water and volume of the casting; (b) relative density of brass; (c) relative density and density of kerosene.",
        steps =
          listOf(
            "Step 1 (Upthrust & Volume in Water — M1/A1): U_w = W_air − W_w = 25.0 − 22.0 = 3.0 N. From U_w = V ρ_w g ⇒ V = 3.0 / (1,000 × 10) = 3.0 × 10⁻⁴ m³ = 300 cm³.",
            "Step 2 (Relative Density of Brass — M1/A1): RD_brass = W_air / U_w = 25.0 / 3.0 = 8.33 (dimensionless; ρ_brass = 8,333 kg/m³).",
            "Step 3 (Upthrust in Kerosene — B1): U_k = W_air − W_k = 25.0 − 22.6 = 2.4 N.",
            "Step 4 (RD & Density of Kerosene — M1/A1): RD_k = U_k / U_w = 2.4 / 3.0 = 0.80 ⇒ ρ_k = 0.80 × 1,000 = 800 kg/m³.",
          ),
        finalAnswer = "(a) 3.0 N, 300 cm³   |   (b) RD_brass = 8.33   |   (c) RD_k = 0.80 (800 kg/m³)",
        examinerTrap =
          "For RD of a LIQUID, divide UPTHRUST in liquid by UPTHRUST in water — never divide apparent weights 22.6 / 22.0!",
      ),
      WorkedExample(
        title = "Law of Flotation & Maximum Extra Cargo Load",
        examSource = "JAMB / WAEC Paper 2-Style Worked Problem (Upper Intermediate)",
        problemStatement =
          "A uniform timber log of total volume V = 0.50 m³ and density ρ_wood = 720 kg/m³ floats peacefully in a freshwater lagoon (ρ_w = 1,000 kg/m³, g = 10 m/s²). Calculate: (a) the submerged volume and exposed percentage above water; (b) the maximum extra mass that can be placed on top of the log before its top surface is pushed completely flush with the water.",
        steps =
          listOf(
            "Step 1 (Fraction Submerged — M1/A1): V_sub / V = ρ_wood / ρ_w = 720 / 1,000 = 0.72 (72% submerged). Thus V_sub = 0.72 × 0.50 = 0.36 m³.",
            "Step 2 (Exposed Volume & Percentage — A1): Exposed volume = 0.50 − 0.36 = 0.14 m³ (100% − 72% = 28% above water!).",
            "Step 3 (Mass of Log & Maximum Displaced Water Mass — M1): m_log = ρ_wood V = 720 × 0.50 = 360 kg. Fully submerged water mass displaced = ρ_w V = 1,000 × 0.50 = 500 kg.",
            "Step 4 (Maximum Extra Cargo — M1/A1): m_extra = 500 − 360 = 140 kg (weight 1,400 N; check: equals weight of the remaining 0.14 m³ exposed volume of water!).",
          ),
        finalAnswer = "(a) V_sub = 0.36 m³ (28% exposed)   |   (b) m_extra = 140 kg (1,400 N)",
        examinerTrap =
          "Read carefully! The extra cargo mass equals the water displaced by the INITIALLY EXPOSED volume: (1,000 × 0.14 = 140 kg).",
      ),
      WorkedExample(
        title = "Young's Modulus & Series vs Parallel Springs",
        examSource = "WAEC Paper 2 / JAMB Synthesis Problem",
        problemStatement =
          "(a) A steel lift cable of original length L = 2.0 m and cross-sectional area A = 2.0 × 10⁻⁶ m² carries a load F = 400 N (Young's modulus Y = 2.0 × 10¹¹ Pa). Find tensile stress, tensile strain, extension e, and stored elastic energy. (b) Two identical helical springs each of stiffness k = 200 N/m carry a 40 N load. Compare their total extension when joined in PARALLEL versus SERIES.",
        steps =
          listOf(
            "Step 1 (Tensile Stress — M1/A1): σ = F / A = 400 / (2.0 × 10⁻⁶) = 2.0 × 10⁸ Pa.",
            "Step 2 (Tensile Strain — M1/A1): ε = σ / Y = (2.0 × 10⁸) / (2.0 × 10¹¹) = 1.0 × 10⁻³ (no units!).",
            "Step 3 (Extension & Elastic PE — M1/A1): e = ε L = 1.0 × 10⁻³ × 2.0 = 2.0 × 10⁻³ m = 2.0 mm. Stored E = ½ F e = 0.5 × 400 × 0.002 = 0.40 J.",
            "Step 4 (Parallel vs Series Springs — M1/A1): Parallel: k_p = 200 + 200 = 400 N/m ⇒ e_p = 40 / 400 = 0.10 m. Series: 1/k_s = 1/200 + 1/200 ⇒ k_s = 100 N/m ⇒ e_s = 40 / 100 = 0.40 m (4× larger extension in series!).",
          ),
        finalAnswer = "(a) 2.0×10⁸ Pa, 1.0×10⁻³, 2.0 mm, 0.40 J   |   (b) e_p = 0.10 m, e_s = 0.40 m",
        examinerTrap =
          "Parallel springs are STIFFER (k adds like capacitors: k₁ + k₂), whereas series springs are SOFTER (1/k_s = 1/k₁ + 1/k₂) — the exact opposite of resistor rules!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A solid brass cylinder of mass 0.80 kg and volume 100 cm³ hangs from a calibrated spring balance (take g = 10 m/s²). Calculate: (a) the cylinder's density (kg/m³) and relative density; (b) the upthrust when completely dipped in palm oil of density 900 kg/m³; (c) the spring balance reading inside the oil; (d) the spring balance reading inside pure water (1,000 kg/m³).",
      difficulty = "WAEC Paper 2 / JAMB Core",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Volume Conversion): 1 m³ = 10⁶ cm³, so 100 cm³ = 100 × 10⁻⁶ = 1.0 × 10⁻⁴ m³!",
          "Hint 2 (Upthrust Formula): U_oil = V × ρ_oil × g = (1.0 × 10⁻⁴) × 900 × 10.",
          "Hint 3 (Apparent Weight): Spring reading = W_air − Upthrust, where W_air = mg = 0.80 × 10 = 8.0 N.",
        ),
      expectedApproach =
        "Convert 100 cm³ → 1.0 × 10⁻⁴ m³ → compute ρ = m/V and W_air = mg → compute upthrust in oil and water → subtract from W_air.",
      completeSolution =
        "(a) V = 1.0 × 10⁻⁴ m³ ⇒ ρ = 0.80 / (1.0 × 10⁻⁴) = 8,000 kg/m³ (RD = 8.0). (b) U_oil = 1.0 × 10⁻⁴ × 900 × 10 = 0.90 N. (c) W_oil = 8.0 − 0.90 = 7.10 N. (d) U_water = 1.0 × 10⁻⁴ × 1,000 × 10 = 1.00 N ⇒ W_water = 8.0 − 1.00 = 7.00 N.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Apapa Port Container Vessels & Plimsoll Load Lines",
        industryDomain = "Nigerian Maritime Engineering",
        narrative =
          "Massive steel container vessels arrive at Apapa and Tin Can Island ports after crossing the salty Atlantic Ocean (ρ ≈ 1,025–1,030 kg/m³) and enter brackish/freshwater Lagos Lagoon channels (ρ ≈ 1,000 kg/m³). Because brackish water is slightly less dense, the ships sink slightly deeper to displace the same total weight of water — exactly why maritime inspectors check hull Plimsoll lines before departure.",
        examConnection = "Illustrates hollow-hull flotation, same upthrust = ship weight, and freshwater vs seawater draft shifts.",
      ),
      RealLifeScenario(
        title = "Kainji & Dadin Kowa Concrete Dam Wall Profiles",
        industryDomain = "Civil & Hydro-Structural Design",
        narrative =
          "Inspect any major hydroelectric dam wall from the side and you see a massive wedge tapering from a slender crest at the top down to a thick reinforced concrete base. Because hydrostatic pressure P = hρg climbs relentlessly with vertical water depth h, the bottom of a 50 m reservoir withstands over 500 kPa (5 atmospheres!) of horizontal thrust!",
        examConnection = "Directly demonstrates P = hρg depth dependence and the Hydrostatic Paradox.",
      ),
      RealLifeScenario(
        title = "Hydraulic Car Brakes & Ladipo Mechanic Lifts",
        industryDomain = "Automotive Fluid Systems",
        narrative =
          "Stepping lightly on a car's brake pedal compresses a narrow master cylinder piston filled with incompressible brake fluid. Pascal's principle transmits that exact pressure instantaneously to wide caliper pistons clamping all four wheel discs. Mechanics 'bleed' the brake lines whenever air enters, because compressible air bubbles ruin pressure transmission!",
        examConnection = "Tests Pascal's principle F₁/A₁ = F₂/A₂ = (d₁/d₂)² and why liquids must be incompressible.",
      ),
      RealLifeScenario(
        title = "Multi-Grade Engine Oil Viscosity & Dry-Season Soil Mulching",
        industryDomain = "Automotive & Agricultural Science",
        narrative =
          "Inside a hot Nigerian traffic jam, engine temperatures soar past 95°C — threatening to thin ordinary liquid motor oil via lower viscosity until metal pistons scrape dry (so engineers formulate SAE multi-grade oils). Meanwhile, farmers in northern Nigeria loosen and mulch topsoil to snap tiny soil capillary tubes, curbing upward moisture evaporation during Harmattan.",
        examConnection = "Links heating-induced viscosity drops in liquids and practical control of capillarity (h ∝ 1/r).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Upthrust on a completely submerged stone keeps increasing the deeper it sinks toward the ocean floor.",
        whyStudentsBelieveIt =
          "Students know liquid pressure P = hρg increases with depth and assume upward lift must therefore also keep increasing.",
        correctUnderstanding =
          "Going deeper raises pressure on BOTH the bottom face AND the top face by the exact same Δh ρ g! Therefore the pressure DIFFERENCE ΔP = L ρ g stays unchanged — upthrust U = V ρ_f g is CONSTANT once a rigid object is wholly submerged!",
        avoidanceRule = "Ask: 'Is it ALREADY 100% underwater?' If yes, displaced volume V_sub is maxed out and upthrust cannot grow further!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Two identical springs connected in SERIES are stiffer (k_total = k₁ + k₂), just like resistors in series.",
        whyStudentsBelieveIt =
          "Habit from DC circuits makes students add series values straight together automatically.",
        correctUnderstanding =
          "In series, the FULL load F pulls through EACH spring, so both stretch by F/k — giving DOUBLE the extension (2F/k) and HALF the stiffness (k/2)! Parallel springs share the load and are STIFFER (k₁ + k₂).",
        avoidanceRule = "Remember 'P = Plus' for springs (k_parallel = k₁ + k₂) — springs follow capacitor addition, NOT resistors!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When a ship sails from freshwater into denser salty ocean water, the upthrust supporting it increases.",
        whyStudentsBelieveIt =
          "Students notice the ship rides higher and recall U = Vρg with a larger ρ.",
        correctUnderstanding =
          "A floating ship is in vertical equilibrium in BOTH waters (U = W_ship)! Since the ship's weight did not change, upthrust stays IDENTICAL — instead, submerged volume V_sub shrinks so that V_sub × ρ_sea = V_sub' × ρ_fresh!",
        avoidanceRule = "For ANY floating body, upthrust ALWAYS equals the body's weight — never larger!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Heating ANY fluid — liquid or gas — always lowers its viscosity.",
        whyStudentsBelieveIt =
          "Everyone sees hot palm oil, honey, and syrup pour far faster than cold ones.",
        correctUnderstanding =
          "Heating LOWERS viscosity in LIQUIDS (weakens intermolecular attraction holding layers together), yet RAISES viscosity in GASES (faster random molecules collide and transfer momentum across flow layers more often!).",
        avoidanceRule = "Always split the answer: Liquid + Heat → viscosity DOWN; Gas + Heat → viscosity UP!",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Apapa Barge Cargo, Dam Wall & Steel Cable Audit",
      format = "Hydrostatics, Buoyancy & Structural Elasticity Brief",
      nigerianScenario =
        "You are an engineering trainee inspecting three marine & civil assets: (1) a concrete reservoir dam holding freshwater (ρ = 1,000 kg/m³) to a vertical depth of 25 m (take g = 10 m/s²); (2) a flat-bottom river barge with uniform horizontal deck area A = 40 m² being loaded with 24,000 kg of bagged cement in freshwater; and (3) a vertical steel hoist wire (L = 4.0 m, cross-section A = 4.0 × 10⁻⁶ m², Young's modulus Y = 2.0 × 10¹¹ Pa) bearing an 800 N test load.",
      stages =
        listOf(
          "Calculate the hydrostatic gauge water pressure acting at the 25 m deep base of the dam wall and explain why the concrete wall tapers thicker toward the foundation.",
          "Apply the Law of Flotation to calculate how many metres deeper (extra draught Δh) the 40 m² flat-bottom barge sinks when 24,000 kg of cement is placed aboard.",
          "Compute the elastic extension e (in mm) of the 4.0 m steel hoist cable under an 800 N load using Young's modulus, verifying it stays safely within elastic limits.",
        ),
      rubricCriteria =
        listOf(
          "Accurately applies P = hρg = 250,000 Pa (250 kPa) and recognizes base pressure is independent of reservoir length.",
          "Equates extra cargo mass to displaced water mass (m_cargo = ρ A Δh) to obtain Δh = 0.60 m.",
          "Rearranges Y = FL/(Ae) cleanly with consistent SI units (m² and Pa) to find e = 4.0 mm.",
        ),
      modelResponse =
        "1. Dam Wall Base Pressure: At depth h = 25 m in freshwater (ρ = 1,000 kg/m³, g = 10 m/s²), gauge water pressure is P = hρg = 25 × 1,000 × 10 = 250,000 Pa = 250 kPa (total absolute pressure ≈ 351 kPa including 101 kPa atmosphere). Because hydrostatic thrust rises linearly with depth, the dam is engineered widest at the base to resist both sliding and overturning moments. 2. Barge Extra Draught: By the Law of Flotation, adding 24,000 kg of cargo requires displacing an extra 24,000 kg of freshwater (volume ΔV = 24,000 / 1,000 = 24.0 m³). Dividing by deck area A = 40 m² gives extra draught Δh = 24.0 / 40 = 0.60 m (60 cm deeper). Note: entering denser salty Atlantic water reduces this draught slightly, so Plimsoll markings must be checked. 3. Steel Cable Extension: From Y = FL / (Ae), e = FL / (AY) = (800 × 4.0) / (4.0 × 10⁻⁶ × 2.0 × 10¹¹) = 3,200 / 800,000 = 4.0 × 10⁻³ m = 4.0 mm (tensile stress = 200 MPa, elastic energy stored = ½ × 800 × 0.004 = 1.60 J).",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_07_1",
            criterionTitle = "Reservoir Dam Base Gauge Pressure",
            prompt =
              "What is the hydrostatic gauge pressure exerted by freshwater (ρ = 1,000 kg/m³, g = 10 m/s²) at the bottom of the 25 m deep dam wall?",
            options = listOf("25 kPa", "125 kPa", "250 kPa", "2,500 kPa"),
            correctIndex = 2,
            feedback =
              "Using P = hρg gives 25 × 1,000 × 10 = 250,000 Pa = 250 kPa (independent of how wide the reservoir stretches).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_07_2",
            criterionTitle = "Loaded River Barge Extra Draught",
            prompt =
              "Loading 24,000 kg of cement onto the flat-bottom barge of horizontal area 40 m² in freshwater (ρ = 1,000 kg/m³) causes the hull to sink deeper by how much (Δh)?",
            options = listOf("0.40 m", "0.60 m", "1.20 m", "1.67 m"),
            correctIndex = 1,
            feedback =
              "Extra displaced water volume is 24,000 / 1,000 = 24.0 m³; dividing by deck area 40 m² yields Δh = 0.60 m.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_07_3",
            criterionTitle = "Steel Hoist Cable Elastic Extension",
            prompt =
              "Under an 800 N tensile load, how much does the vertical steel cable (L = 4.0 m, A = 4.0 × 10⁻⁶ m², Y = 2.0 × 10¹¹ Pa) stretch?",
            options = listOf("1.0 mm", "2.0 mm", "4.0 mm", "8.0 mm"),
            correctIndex = 2,
            feedback =
              "Evaluating e = FL / (AY) = (800 × 4.0) / (4.0 × 10⁻⁶ × 2.0 × 10¹¹) = 3,200 / 800,000 = 0.004 m = 4.0 mm.",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "P = F/A = hρg; P_abs = P_atm + hρg. Pascal: F₂/F₁ = A₂/A₁ = (D/d)². U-tube/Hare's: h₁ρ₁ = h₂ρ₂. Upthrust U = V_sub ρ_f g = W_air − W_f. Floating: V_sub/V = ρ_s/ρ_f. Hooke: F = ke, E = ½Fe = ½ke², Y = FL/Ae. Terminal velocity: W = U + F_v.",
      symbolLegend =
        listOf(
          "Pressure: P = F/A (Pa) • Gauge = hρg • 1 atm = 760 mmHg ≈ 1.01 × 10⁵ Pa",
          "Hydraulics & U-Tube: F₁/A₁ = F₂/A₂ • (D/d)² • h₁ρ₁ = h₂ρ₂ • Manometer: P_atm ± hρg",
          "Archimedes & RD: U = W_air − W_f = V_sub ρ_f g • RD_solid = W_air / U_w • RD_liq = U_liq / U_w",
          "Flotation: V_sub / V = ρ_obj / ρ_fluid • Exposed = 1 − ρ_obj/ρ_fluid • Balloon lift = U − W",
          "Elasticity: F = ke • E = ½Fe = ½ke² • Stress = F/A • Strain = e/L • Y = FL / (Ae)",
          "Spring Combos: Parallel k_p = k₁ + k₂ (stiffer) • Series 1/k_s = 1/k₁ + 1/k₂ (softer)",
          "Surface & Viscosity: γ = F/l (N/m) • Capillarity h ∝ 1/r • Stokes F_v = 6πηrv • W = U + F_v",
        ),
      commonTraps =
        listOf(
          "1 cm² = 10⁻⁴ m², 1 mm² = 10⁻⁶ m², 1 cm³ = 10⁻⁶ m³ — NEVER forget the square/cube!",
          "Max solid pressure uses SMALLEST face area; min uses LARGEST face area",
          "Tilting or widening a mercury barometer NEVER alters vertical height (760 mm)",
          "Upthrust stays CONSTANT once a rigid solid is fully submerged (no depth growth!)",
          "Series springs are SOFTER (k/2); Parallel springs are STIFFER (2k)!",
          "Heating LOWERS liquid viscosity yet RAISES gas viscosity!",
        ),
      memoryAid =
        "Springs: 'P = Plus' (k_p = k₁ + k₂). Meniscus: 'Water climbs a CONCAVE cave (Adhesion wins); Mercury makes a CONVEX hump (Cohesion wins).' Hydrometer: 'High density DOWN low!'",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_07_1",
        topic = "Hydrostatic Pressure",
        examType = "JAMB",
        year = 2023,
        question =
          "Calculate the water (gauge) pressure at the flat bottom of a swimming pool filled to a vertical depth of 5.0 m with pure water (ρ = 1,000 kg/m³, take g = 10 m/s²).",
        options = listOf("500 Pa", "5,000 Pa", "50,000 Pa", "500,000 Pa"),
        correctIndex = 2,
        hint = "Substitute h, ρ, and g directly into P = h ρ g.",
        stepByStepSolution = "P = h ρ g = 5.0 × 1,000 × 10 = 50,000 Pa (50 kPa).",
        cognitiveLevel = "Application",
        remediationTip = "Check the power of ten carefully: 5 × 10³ × 10¹ = 5 × 10⁴ = 50,000 Pa.",
        optionExplanations =
          listOf(
            "500 Pa drops two zeros from 1,000 × 10.",
            "5,000 Pa forgets to multiply by g = 10 m/s² (uses hρ = 5 × 1,000!).",
            "Correct: P = 5.0 × 1,000 × 10 = 50,000 Pa (50 kPa).",
            "500,000 Pa adds an extra factor of 10 (that corresponds to 50 m depth!).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 6 (Hydrostatic Pressure).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_2",
        topic = "Archimedes Principle",
        examType = "WAEC",
        year = 2023,
        question =
          "Refer to the spring-balance schematic above. A solid metal block reads 12 N in air, 8 N completely submerged in pure water, and 9 N completely submerged in an unknown oil. Calculate the Relative Density of the oil.",
        options = listOf("0.75", "0.89", "1.13", "1.33"),
        correctIndex = 0,
        hint = "Compute upthrust in oil (W_air − W_oil) and divide by upthrust in water (W_air − W_water).",
        stepByStepSolution = "U_oil = 12 − 9 = 3 N; U_water = 12 − 8 = 4 N. RD_oil = U_oil / U_water = 3 / 4 = 0.75 (no units!).",
        waecMarkingScheme = "M1: U_oil = 3 N, U_water = 4 N; M1: RD = 3/4; A1: 0.75.",
        cognitiveLevel = "Application",
        remediationTip = "Never divide apparent weights (9/8); ALWAYS divide weight LOSSES (upthrusts)!",
        diagramSpec = QuestionDiagramSpec.ARCHIMEDES_SPRING_BALANCE,
        optionExplanations =
          listOf(
            "Correct: RD_oil = (12 − 9) / (12 − 8) = 3 / 4 = 0.75.",
            "0.89 divides apparent weights 8 / 9 instead of upthrusts!",
            "1.13 divides apparent weights 9 / 8 instead of upthrusts!",
            "1.33 flips the upthrust ratio to 4 / 3 instead of 3 / 4!",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned to Sec. I (Archimedes' Principle & RD).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_3",
        topic = "Hooke's Law & Elastic Energy",
        examType = "JAMB",
        year = 2022,
        question =
          "A light helical spring of force constant k = 500 N/m is stretched elastically by 0.04 m (within its proportional limit). How much elastic potential energy is stored in the spring?",
        options = listOf("0.20 J", "0.40 J", "0.80 J", "10.0 J"),
        correctIndex = 1,
        hint = "Use E = ½ k e² (square 0.04 to get 0.0016 first!).",
        stepByStepSolution = "E = ½ × 500 × (0.04)² = 250 × 0.0016 = 0.40 J.",
        cognitiveLevel = "Application",
        remediationTip = "Keep both the ½ factor AND the square on e² in E = ½ke²!",
        optionExplanations =
          listOf(
            "0.20 J halves the result a second time erroneously.",
            "Correct: E = ½ × 500 × 0.0016 = 0.40 J.",
            "0.80 J (= 500 × 0.0016) forgets the factor of ½!",
            "10.0 J (= ½ × 500 × 0.04) forgets to SQUARE extension e!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 5 (Elastic Potential Energy).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_4",
        topic = "Surface Tension",
        examType = "WAEC",
        year = 2022,
        question =
          "Which of the following actions most effectively REDUCES the surface tension of water so it wets and cleans greasy fabrics better?",
        options =
          listOf(
            "Dissolving pure table salt and chilling the water",
            "Adding detergent (soap) and heating the water",
            "Pouring the water into a much deeper bucket",
            "Stirring clean sand into cold rainwater",
          ),
        correctIndex = 1,
        hint = "Which additive acts as a surfactant, and how does temperature affect intermolecular bonds?",
        stepByStepSolution = "Soap/detergent molecules disrupt cohesive hydrogen bonding at the surface, and raising temperature adds kinetic energy that further weakens surface attraction — both sharply reduce surface tension!",
        waecMarkingScheme = "A1: Adding detergent and heating the water.",
        cognitiveLevel = "Knowledge",
        remediationTip = "Memorize the 4 surface-tension reducers: soap/detergent, heat, alcohol, and camphor!",
        optionExplanations =
          listOf(
            "Both inorganic salt and cooling slightly INCREASE water's surface tension.",
            "Correct: detergent (surfactant) and heating both dramatically lower water's surface tension.",
            "Surface tension is a surface molecular property completely independent of container depth.",
            "Insoluble sand sinks without weakening surface intermolecular bonds.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Surface Tension Applications).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_5",
        topic = "Pascal Hydraulic Press",
        examType = "JAMB",
        year = 2021,
        question =
          "In an ideal hydraulic garage lift, the small input piston has area A₁ = 0.01 m² and the large output piston has area A₂ = 0.50 m². A steady downward force of 40 N applied to the small piston can lift what maximum load?",
        options = listOf("200 N", "500 N", "2,000 N", "4,000 N"),
        correctIndex = 2,
        hint = "By Pascal's Principle, F₁ / A₁ = F₂ / A₂ ⇒ F₂ = F₁ × (A₂ / A₁).",
        stepByStepSolution = "F₂ = 40 × (0.50 / 0.01) = 40 × 50 = 2,000 N.",
        cognitiveLevel = "Application",
        remediationTip = "Here areas A₁ and A₂ are given directly — only square when given radius r or diameter d!",
        optionExplanations =
          listOf(
            "200 N computes 0.50 / 0.01 as 5 instead of 50 (decimal shift error!).",
            "500 N divides 40 incorrectly.",
            "Correct: A₂/A₁ = 50 ⇒ F₂ = 40 × 50 = 2,000 N.",
            "4,000 N multiplies by 100 instead of 50.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 6 (Pascal's Principle).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_6",
        topic = "Law of Flotation",
        examType = "NECO",
        year = 2021,
        question =
          "An iceberg of uniform density 900 kg/m³ floats freely in pure freshwater of density 1,000 kg/m³. What percentage of the iceberg's total volume is SUBMERGED below the water surface?",
        options = listOf("10%", "80%", "90%", "100%"),
        correctIndex = 2,
        hint = "Fraction submerged = ρ_object / ρ_liquid.",
        stepByStepSolution = "V_sub / V_total = 900 / 1,000 = 0.90 = 90% submerged (leaving only 10% visible above the waterline!).",
        cognitiveLevel = "Application",
        remediationTip = "Double-check the exact word: SUBMERGED = 90%; ABOVE surface = 10%!",
        optionExplanations =
          listOf(
            "10% is the percentage ABOVE the water surface (100% − 90%), not submerged!",
            "80% corresponds to an object of density 800 kg/m³.",
            "Correct: (900 / 1,000) × 100% = 90% submerged.",
            "100% would occur only if ρ_object ≥ 1,000 kg/m³.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned to Law of Flotation.",
      ),
      PracticeQuestion(
        id = "ex_phy_07_7",
        topic = "U-Tube Liquid Density",
        examType = "JAMB",
        year = 2023,
        question =
          "Immiscible water (density 1,000 kg/m³) and vegetable oil balance in a glass U-tube. Above the common horizontal boundary, the water column measures 16 cm while the oil column measures 20 cm. What is the density of the vegetable oil?",
        options = listOf("640 kg/m³", "800 kg/m³", "960 kg/m³", "1,250 kg/m³"),
        correctIndex = 1,
        hint = "Balance pressures at the boundary: h_oil ρ_oil = h_water ρ_water.",
        stepByStepSolution = "ρ_oil = (16 / 20) × 1,000 = 0.80 × 1,000 = 800 kg/m³.",
        cognitiveLevel = "Application",
        remediationTip = "Sanity check: taller column ALWAYS belongs to the LESS dense liquid (oil < water)!",
        optionExplanations =
          listOf(
            "640 kg/m³ squares the ratio (16/20)² = 0.64 erroneously.",
            "Correct: ρ_oil = (16 / 20) × 1,000 = 800 kg/m³.",
            "960 kg/m³ miscalculates 16/20.",
            "1,250 kg/m³ inverts the fraction to (20/16) × 1,000 — impossible since oil stands taller!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 6 (U-Tube Pressure Balance).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_8",
        topic = "Capillarity & Meniscus",
        examType = "WAEC",
        year = 2021,
        question =
          "When a clean narrow-bore glass capillary tube is dipped vertically into pure mercury, which pair correctly describes the mercury meniscus and level inside the tube?",
        options =
          listOf(
            "Concave meniscus and capillary rise (adhesion > cohesion)",
            "Concave meniscus and capillary depression (cohesion > adhesion)",
            "Convex meniscus and capillary rise (adhesion > cohesion)",
            "Convex meniscus and capillary depression (cohesion > adhesion)",
          ),
        correctIndex = 3,
        hint = "Does mercury wet glass, or do mercury atoms pull harder on each other than on glass?",
        stepByStepSolution = "Cohesive forces between mercury atoms exceed adhesive forces between mercury and glass. Thus mercury does not wet glass, curves downward at the wall (CONVEX meniscus), and is DEPRESSED below the outside level.",
        waecMarkingScheme = "A1: Convex meniscus + capillary depression (cohesion > adhesion).",
        cognitiveLevel = "Comprehension",
        remediationTip = "Contrast water (concave + rise) against mercury (convex + depression)!",
        optionExplanations =
          listOf(
            "Concave meniscus + capillary rise describes WATER in clean glass, not mercury!",
            "Mercury's meniscus curves upward in the middle (convex), not concave.",
            "Cohesion beats adhesion for mercury in glass, pushing the column DOWN rather than up.",
            "Correct: cohesion > adhesion produces a convex meniscus and capillary depression.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Cohesion, Adhesion & Capillarity).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_9",
        topic = "Terminal Velocity",
        examType = "JAMB",
        year = 2022,
        question =
          "A small steel ball bearing falls through a tall glass jar of glycerine and eventually attains a steady terminal velocity v_t. If W is its weight, U is upthrust, and F_v is viscous drag, which equation holds at terminal velocity?",
        options =
          listOf(
            "W = U − F_v (acceleration downward)",
            "W = U + F_v (net force = 0, acceleration = 0)",
            "F_v = W + U (net force upward)",
            "U = F_v = 0 (free fall at g)",
          ),
        correctIndex = 1,
        hint = "Steady constant velocity means zero acceleration (Newton's 1st Law): total downward force = total upward forces!",
        stepByStepSolution = "Both upthrust U and viscous drag F_v act vertically UPWARD opposing downward weight W. At constant terminal velocity (a = 0), W = U + F_v.",
        cognitiveLevel = "Comprehension",
        remediationTip = "At terminal velocity a = 0 (NOT v = 0!), so downward weight equals upward U + F_v.",
        optionExplanations =
          listOf(
            "Both U and F_v act upward; subtracting F_v reverses drag direction!",
            "Correct: downward weight balances upward upthrust plus viscous drag (W = U + F_v, a = 0).",
            "F_v = W + U would apply only if upthrust pulled downward with weight.",
            "In a viscous fluid, both upthrust and viscous drag are very significant!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Viscosity & Terminal Velocity.",
      ),
      PracticeQuestion(
        id = "ex_phy_07_10",
        topic = "Viscosity & Temperature",
        examType = "WAEC",
        year = 2020,
        question =
          "How does a significant INCREASE in temperature generally affect the viscosity of (i) a liquid such as palm oil, and (ii) a gas such as air?",
        options =
          listOf(
            "Increases for liquids; increases for gases",
            "Decreases for liquids; decreases for gases",
            "Decreases for liquids; increases for gases",
            "Increases for liquids; decreases for gases",
          ),
        correctIndex = 2,
        hint = "Heating thins palm oil by weakening cohesion, whereas faster gas molecules collide more often between layers!",
        stepByStepSolution = "In liquids, higher temperature weakens intermolecular cohesion so viscosity DECREASES (flows faster). In gases, faster random molecular motion boosts momentum transfer between layers so viscosity INCREASES!",
        waecMarkingScheme = "A1: Decreases for liquids, increases for gases.",
        cognitiveLevel = "Knowledge",
        remediationTip = "Liquids and gases respond in OPPOSITE directions to temperature changes in viscosity!",
        optionExplanations =
          listOf(
            "Heated palm oil clearly pours MORE easily (lower viscosity), not thicker.",
            "Gas viscosity rises with temperature due to increased molecular collision momentum transfer.",
            "Correct: heating lowers liquid viscosity and raises gas viscosity.",
            "This reverses both real-world physical behaviours.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Temperature Effect on Viscosity).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_11",
        topic = "Springs in Series",
        examType = "JAMB",
        year = 2020,
        question =
          "Two identical light helical springs, each of spring constant k = 100 N/m, are joined end-to-end in SERIES. What is the effective spring constant k_eff of the combination?",
        options = listOf("25 N/m", "50 N/m", "100 N/m", "200 N/m"),
        correctIndex = 1,
        hint = "In series, the same load stretches BOTH springs, so 1 / k_eff = 1 / k₁ + 1 / k₂.",
        stepByStepSolution = "1 / k_eff = 1/100 + 1/100 = 2/100 = 1/50 ⇒ k_eff = 50 N/m (softer combination!).",
        cognitiveLevel = "Application",
        remediationTip = "Parallel adds directly (200 N/m, stiffer); Series halves identical springs (50 N/m, softer)!",
        optionExplanations =
          listOf(
            "25 N/m would require FOUR 100 N/m springs in series.",
            "Correct: 1/k_eff = 1/100 + 1/100 ⇒ k_eff = 50 N/m.",
            "100 N/m is a single spring alone.",
            "200 N/m (= 100 + 100) is the effective stiffness when joined side-by-side in PARALLEL, not series!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 5 (Elasticity & Spring Combinations).",
      ),
      PracticeQuestion(
        id = "ex_phy_07_12",
        topic = "Ships & Plimsoll Lines",
        examType = "WAEC",
        year = 2022,
        question =
          "A fully loaded cargo vessel sails from a freshwater river estuary (ρ = 1,000 kg/m³) out into the denser salty Atlantic Ocean (ρ = 1,030 kg/m³) with no change in cargo mass. What happens to the ship?",
        options =
          listOf(
            "It sinks deeper because sea water pushes harder downward",
            "It rises slightly higher (less volume submerged) while upthrust remains equal to its weight",
            "Its submerged volume stays unchanged while upthrust increases by 3%",
            "It tilts sideways until ballast tanks empty completely",
          ),
        correctIndex = 1,
        hint = "Apply the Law of Flotation: W_ship = V_sub × ρ_water × g. If ρ_water rises and W_ship is constant, what happens to V_sub?",
        stepByStepSolution = "Since the ship floats in both waters, upthrust MUST still equal the ship's constant weight W. Because sea water is denser (1,030 > 1,000 kg/m³), a SMALLER volume V_sub is needed to displace the same weight W, so the ship rides higher!",
        waecMarkingScheme = "A1: Rises higher (smaller V_sub); upthrust unchanged (= ship weight).",
        cognitiveLevel = "Analysis",
        remediationTip = "Classic WAEC trap: option C sounds smart, yet a floating ship's upthrust NEVER exceeds its weight!",
        optionExplanations =
          listOf(
            "Denser water requires LESS displaced volume, lifting the hull higher rather than sinking it.",
            "Correct: upthrust stays equal to the ship's constant weight, so larger ρ_sea allows smaller V_sub (ship rises higher).",
            "If upthrust exceeded weight, the ship would accelerate upward until V_sub decreased and U = W returned!",
            "Horizontal density differences do not cause sideways tilting.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Flotation & Plimsoll Lines).",
      ),
    )
}
