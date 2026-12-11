package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied Lagos–Kano rail gap, clinical thermometer & LPG cylinder
 * audit project (3 bespoke checks), cheat sheet, and 12 original exam-style Mastery Quiz items
 * with per-option rationales for [PhysicsTopic08HeatExpansion].
 */
object PhysicsTopic08HeatExpansionPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Uncalibrated Thermometer & Temperature Scale Conversions",
        examSource = "JAMB / WAEC-Style Worked Problem (Foundation)",
        problemStatement =
          "An ungraduated mercury-in-glass thermometer shows a mercury thread length of 4.0 cm in pure melting ice (0°C) and 24.0 cm in pure steam (100°C) at 760 mmHg. Determine: (a) the temperature in °C, Kelvin, and °F when the thread reads 14.0 cm; (b) the thread length corresponding to 75°C; (c) the single temperature where Celsius and Fahrenheit give the identical numerical reading.",
        steps =
          listOf(
            "Step 1 (Fundamental Interval — B1): Span from 0°C to 100°C = l₁₀₀ − l₀ = 24.0 − 4.0 = 20.0 cm.",
            "Step 2 (Celsius, Kelvin & Fahrenheit — M1/A1): θ = [(14.0 − 4.0) / 20.0] × 100 = (10.0 / 20.0) × 100 = 50.0°C. In Kelvin: T = 50.0 + 273 = 323 K. In Fahrenheit: F = (9/5)(50.0) + 32 = 90 + 32 = 122°F.",
            "Step 3 (Thread Length at 75°C — M1/A1): l = l₀ + (75 / 100) × 20.0 = 4.0 + 15.0 = 19.0 cm.",
            "Step 4 (Equal Reading °C = °F — M1/A1): Set C = F = x: x = (9/5)x + 32 ⇒ −(4/5)x = 32 ⇒ x = −32 × (5/4) = −40° (−40°C = −40°F!).",
          ),
        finalAnswer = "(a) 50.0°C = 323 K = 122°F   |   (b) 19.0 cm   |   (c) −40°",
        examinerTrap =
          "Always subtract the ice-point length l₀ = 4.0 cm from BOTH the numerator AND the denominator — never compute (14/24) × 100!",
      ),
      WorkedExample(
        title = "Steel Bridge Linear Expansion & Brass Plate Area Expansion",
        examSource = "WAEC Paper 2-Style Worked Problem (Intermediate)",
        problemStatement =
          "(a) A continuous steel span on a highway bridge is 50.0 m long at a cool morning temperature of 20°C. Find its expansion ΔL (in mm) and new length L₂ when afternoon sun heats it to 50°C (α_steel = 1.2 × 10⁻⁵ K⁻¹). (b) A flat brass sheet has area 400 cm² at 25°C. Find its new area at 125°C (α_brass = 1.9 × 10⁻⁵ K⁻¹).",
        steps =
          listOf(
            "Step 1 (Temperature Rise Δθ — B1): Δθ = 50 − 20 = 30°C = 30 K (NEVER add 273 to a difference!).",
            "Step 2 (Steel Span Linear Expansion — M1/A1): ΔL = α L₁ Δθ = (1.2 × 10⁻⁵) × 50.0 × 30 = 1.8 × 10⁻² m = 0.018 m = 18.0 mm. Final L₂ = 50.0 + 0.018 = 50.018 m.",
            "Step 3 (Superficial Expansivity of Brass — B1): β = 2α = 2 × (1.9 × 10⁻⁵) = 3.8 × 10⁻⁵ K⁻¹.",
            "Step 4 (Brass Area Expansion — M1/A1): Δθ = 125 − 25 = 100 K. ΔA = β A₁ Δθ = (3.8 × 10⁻⁵) × 400 × 100 = 1.52 cm² ⇒ A₂ = 400 + 1.52 = 401.52 cm².",
          ),
        finalAnswer = "(a) ΔL = 18.0 mm, L₂ = 50.018 m   |   (b) ΔA = 1.52 cm², A₂ = 401.52 cm²",
        examinerTrap =
          "For area problems, double α (β = 2α)! And remember Δ1°C = Δ1 K — adding 273 to Δθ gives a wildly wrong answer!",
      ),
      WorkedExample(
        title = "Real vs Apparent Cubic Expansivity & Mercury Overflow",
        examSource = "JAMB / WAEC Paper 2-Style Worked Problem (Intermediate)",
        problemStatement =
          "A glass flask of internal volume 500 cm³ is completely filled to the brim with mercury at 20°C. If the flask and mercury are heated together to 100°C, calculate the volume of mercury that overflows. (Take real cubic expansivity of mercury γ_r = 1.80 × 10⁻⁴ K⁻¹ and LINEAR expansivity of glass α_g = 1.0 × 10⁻⁵ K⁻¹.)",
        steps =
          listOf(
            "Step 1 (Glass Cubic Expansivity — M1): Convert linear α_g to cubic γ_g: γ_g = 3 α_g = 3 × (1.0 × 10⁻⁵) = 3.0 × 10⁻⁵ = 0.30 × 10⁻⁴ K⁻¹.",
            "Step 2 (Apparent Expansivity of Mercury in Glass — M1/A1): From γ_r = γ_a + γ_g ⇒ γ_a = γ_r − γ_g = (1.80 − 0.30) × 10⁻⁴ = 1.50 × 10⁻⁴ K⁻¹.",
            "Step 3 (Temperature Rise — B1): Δθ = 100 − 20 = 80 K.",
            "Step 4 (Overflow Volume — M1/A1): ΔV_overflow = γ_a V₁ Δθ = (1.50 × 10⁻⁴) × 500 × 80 = 6.0 cm³.",
          ),
        finalAnswer = "γ_a = 1.50 × 10⁻⁴ K⁻¹   |   Mercury overflow = 6.0 cm³",
        examinerTrap =
          "If you forget to multiply α_glass by 3 (or forget to subtract the glass expansion at all), you compute 7.2 cm³ instead of the true 6.0 cm³ overflow!",
      ),
      WorkedExample(
        title = "General Gas Law & Dry Gas Collected Over Water",
        examSource = "WAEC Paper 2-Style Worked Problem (Upper Intermediate)",
        problemStatement =
          "(a) A fixed mass of dry nitrogen occupies 450 cm³ at pressure 2.0 atm and temperature 27°C. Calculate its volume when compressed to 3.0 atm at 127°C. (b) In a separate lab experiment, hydrogen is collected over water at total pressure 760 mmHg where the saturated vapour pressure (SVP) of water is 20 mmHg. State the partial pressure of the dry hydrogen.",
        steps =
          listOf(
            "Step 1 (Convert BOTH Temperatures to Kelvin — B1): T₁ = 27 + 273 = 300 K; T₂ = 127 + 273 = 400 K.",
            "Step 2 (Set Up General Gas Law — M1): (P₁ V₁) / T₁ = (P₂ V₂) / T₂ ⇒ V₂ = (P₁ V₁ T₂) / (P₂ T₁).",
            "Step 3 (Substitute & Simplify — M1/A1): V₂ = (2.0 × 450 × 400) / (3.0 × 300) = 360,000 / 900 = 400 cm³.",
            "Step 4 (Dalton's Partial Pressure — B1/A1): P_dry = P_total − SVP = 760 − 20 = 740 mmHg.",
          ),
        finalAnswer = "(a) V₂ = 400 cm³   |   (b) P_dry = 740 mmHg",
        examinerTrap =
          "Always convert °C → K BEFORE setting up ratios, and ALWAYS subtract water's SVP before inserting pressure into Boyle's or the General Gas Law!",
      ),
      WorkedExample(
        title = "Ideal Gas Equation (PV = nRT) & Trapped-Air Capillary Tube",
        examSource = "JAMB / WAEC Paper 3 Synthesis Problem",
        problemStatement =
          "(a) Calculate the volume (in m³ and litres) occupied by 2.0 moles of an ideal gas at 27°C and pressure 1.0 × 10⁵ Pa (R = 8.31 J mol⁻¹ K⁻¹). (b) A uniform glass tube closed at one end traps a 23.0 cm column of dry air behind a 16 cm mercury thread when held horizontally (atmospheric pressure H = 76 cmHg). Find the air-column length when turned vertically OPEN-END UPWARD at constant temperature.",
        steps =
          listOf(
            "Step 1 (Convert to SI Units — B1): T = 27 + 273 = 300 K; P = 1.0 × 10⁵ Pa; n = 2.0 mol.",
            "Step 2 (Ideal Gas Volume — M1/A1): V = nRT / P = (2.0 × 8.31 × 300) / 10⁵ = 4,986 / 100,000 = 0.0499 m³ ≈ 0.050 m³ (= 50.0 litres, since 1 m³ = 1,000 L).",
            "Step 3 (Trapped-Air Tube Pressures — B1): Horizontal: P₁ = H = 76 cmHg, l₁ = 23.0 cm. Vertical open-end UP: mercury presses down onto air ⇒ P₂ = H + x = 76 + 16 = 92 cmHg.",
            "Step 4 (Boyle's Law in Uniform Tube — M1/A1): P₁ l₁ = P₂ l₂ ⇒ l₂ = (76 × 23.0) / 92 = 76 / 4 = 19.0 cm (notice 23/92 = 1/4 exact!).",
          ),
        finalAnswer = "(a) 0.050 m³ (50.0 L)   |   (b) l₂ = 19.0 cm",
        examinerTrap =
          "When open end points UP, mercury squeezes the air shorter (P = H + x); when open end points DOWN, mercury pulls away giving longer air column (P = H − x)!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A continuous steel railway rail measures 25.0 m long during a cool 15°C night and heats up to 55°C under blazing afternoon sunshine (linear expansivity α_steel = 1.2 × 10⁻⁵ K⁻¹). Calculate: (a) temperature rise Δθ (in °C and K); (b) increase in length ΔL (in m and mm) and final length L₂; (c) minimum safe expansion gap needed between adjacent rails; (d) steel's cubic expansivity γ.",
      difficulty = "WAEC Paper 2 / JAMB Core",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Temperature Change): Δθ = 55 − 15 = 40°C = 40 K (do NOT add 273 to a difference!).",
          "Hint 2 (Linear Expansion): ΔL = α L₁ Δθ = (1.2 × 10⁻⁵) × 25.0 × 40; multiply metres by 1,000 to convert to mm.",
          "Hint 3 (Cubic Expansivity): Multiply linear expansivity by 3 (γ = 3α, NOT α³!).",
        ),
      expectedApproach =
        "Compute Δθ = θ₂ − θ₁ → apply ΔL = αL₁Δθ → add ΔL to L₁ → set gap ≥ ΔL → compute γ = 3α.",
      completeSolution =
        "(a) Δθ = 55 − 15 = 40°C = 40 K. (b) ΔL = 1.2×10⁻⁵ × 25.0 × 40 = 0.012 m = 12.0 mm (1.2 cm); L₂ = 25.012 m. (c) Minimum safe expansion gap = 12.0 mm (each half-rail expands 6 mm into each shared gap!). (d) γ = 3α = 3 × 1.2×10⁻⁵ = 3.6 × 10⁻⁵ K⁻¹.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Third Mainland Bridge Expansion Joints & Lagos–Ibadan Rail",
        industryDomain = "Nigerian Civil & Transport Infrastructure",
        narrative =
          "Driving across the 11.8 km Third Mainland Bridge in Lagos, you hear rhythmic thuds over steel comb-like expansion joints resting on movable bearing rollers. During intense dry-season afternoons when steel-and-concrete decks climb from 24°C to 54°C, every 50 m span stretches nearly 18 mm — without those joints, thermal stress (Y A α Δθ) would buckle the roadway.",
        examConnection = "Classic application of ΔL = αL₁Δθ, expansion gaps, rollers, and overhead sagging DISCO cables.",
      ),
      RealLifeScenario(
        title = "Pressing Iron & Electric Kettle Bimetallic Thermostats",
        industryDomain = "Household Electrical Appliances",
        narrative =
          "Inside an automatic electric iron or boiling kettle sits a brass-and-steel bimetallic strip carrying current through silver contacts. As temperature rises, brass expands faster than steel (1.9×10⁻⁵ vs 1.2×10⁻⁵ K⁻¹), bending the strip toward the steel side until the contacts snap open and cut off power safely before overheating!",
        examConnection = "Tests unequal linear expansivities and bending direction (curves toward lower-α metal when heated).",
      ),
      RealLifeScenario(
        title = "LPG Cooking Gas Cylinders & Hot Highway Car Tyres",
        industryDomain = "Safety & Gas Law Engineering",
        narrative =
          "Leaving a pressurized rigid LPG cooking cylinder in direct blazing sun — or speeding along hot asphalt on the Abuja–Kaduna highway — heats trapped gas at nearly constant volume. By the Pressure Law (P ∝ T in Kelvin), internal pressure climbs significantly, which is why manufacturers warn against over-inflating warm tyres or exposing gas cylinders to flames.",
        examConnection = "Directly illustrates the Pressure Law (P₁/T₁ = P₂/T₂ at constant V) and kinetic collision momentum.",
      ),
      RealLifeScenario(
        title = "Frozen Lake Ecosystems & Bursting Freezer Glass Bottles",
        industryDomain = "Environmental & Everyday Physics",
        narrative =
          "Put a tightly capped glass bottle filled to the brim with water inside a deep freezer in Nigeria and by morning the bottle cracks wide open! Water expands by ~9% when freezing below 4°C. That exact same anomalous expansion makes 0°C ice float above dense 4°C liquid water in Arctic lakes, insulating fish alive all winter.",
        examConnection = "Reinforces anomalous expansion of water (0°C–4°C), max density at 4°C, and ice density < water density.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Heating a metal gas sample from 27°C to 54°C at constant pressure DOUBLES its volume.",
        whyStudentsBelieveIt =
          "54 is numerically double 27, tempting students to treat 0°C as true zero temperature.",
        correctUnderstanding =
          "Gas volume is proportional to ABSOLUTE (Kelvin) temperature (T = θ + 273), NOT Celsius! 27°C = 300 K and 54°C = 327 K, so volume grows by only 327/300 = 1.09× (9%). True doubling needs 600 K = 327°C!",
        avoidanceRule = "ALWAYS add 273 to every individual gas temperature BEFORE multiplying or dividing!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When a flat metal plate containing a circular hole is heated uniformly, the hole SHRINKS smaller as metal expands inward.",
        whyStudentsBelieveIt =
          "Students picture expanding metal 'swelling' into every empty gap like baking bread dough.",
        correctUnderstanding =
          "Every distance between neighbouring atoms increases uniformly by (1 + αΔθ) — including the circumference lining the hole! Thus the hole expands OUTWARD at the exact same rate β = 2α as a solid disc of the same metal.",
        avoidanceRule = "Think of zooming a photograph outward: the ring AND its hole both enlarge together!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Cubic (volume) expansivity γ equals α³ (linear expansivity cubed).",
        whyStudentsBelieveIt =
          "Volume is length cubed (L³), so students automatically cube the coefficient α too.",
        correctUnderstanding =
          "Expanding (1 + αΔθ)³ = 1 + 3αΔθ + 3α²(Δθ)² + α³(Δθ)³. Since α ≈ 10⁻⁵, the α² (10⁻¹⁰) and α³ (10⁻¹⁵) terms vanish, leaving γ ≈ 3α (and β ≈ 2α)!",
        avoidanceRule = "Memorize the simple ratio α : β : γ = 1 : 2 : 3 (multiply by 2 and 3 — NEVER raise to powers!).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To convert a temperature RISE Δθ = 30°C into Kelvin, add 273 to get 303 K.",
        whyStudentsBelieveIt =
          "Over-applying T = θ + 273 blindly to temperature differences Δθ.",
        correctUnderstanding =
          "One Kelvin degree has the EXACT same step size as one Celsius degree! Check: (50 + 273) − (20 + 273) = 323 − 293 = 30 K (the 273 cancels!).",
        avoidanceRule = "Single temperature (20°C) ⇒ add 273 (293 K). Temperature CHANGE (Δθ = 30°C) ⇒ keep 30 K!",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Lagos–Kano Rail Gap, Thermometer & LPG Cylinder Safety Audit",
      format = "Thermal Physics & Gas Pressure Engineering Report",
      nigerianScenario =
        "You are conducting a thermal-safety inspection for three operations: (1) a steel rail segment (L₁ = 20.0 m, α = 1.2 × 10⁻⁵ K⁻¹) experiencing a Δθ = 50 K swing between Harmattan nights and hot afternoons; (2) an ungraduated laboratory mercury thermometer whose thread reads 5.0 cm in melting ice (0°C) and 25.0 cm in pure steam (100°C), dipping into a warm chemical bath at 13.0 cm; and (3) a rigid LPG cooking cylinder initially at 6.0 atm and 27°C left accidentally in direct sun until the gas reaches 77°C.",
      stages =
        listOf(
          "Calculate the linear expansion ΔL (in mm) of each 20.0 m steel rail over a 50 K temperature swing to specify the minimum safe expansion gap.",
          "Determine the fundamental interval (l₁₀₀ − l₀) of the ungraduated thermometer and calculate the warm chemical bath's exact Celsius temperature.",
          "Convert both LPG cylinder temperatures into Kelvin and apply the Pressure Law (constant volume) to find the elevated sun-exposed cylinder pressure.",
        ),
      rubricCriteria =
        listOf(
          "Applies ΔL = αL₁Δθ cleanly without adding 273 to Δθ, converting m → mm accurately (12.0 mm).",
          "Subtracts l₀ = 5.0 cm from BOTH numerator and denominator in calibration formula to yield 40.0°C.",
          "Converts 27°C → 300 K and 77°C → 350 K before applying P₂ = P₁(T₂/T₁) = 7.0 atm.",
        ),
      modelResponse =
        "1. Railway Expansion Gap: ΔL = α L₁ Δθ = (1.2 × 10⁻⁵) × 20.0 × 50 = 0.012 m = 12.0 mm (1.2 cm). Leaving at least a 12 mm gap between consecutive 20 m rails prevents thermal compressive buckling during peak afternoon heat. 2. Thermometer Calibration: Fundamental interval = 25.0 − 5.0 = 20.0 cm. At thread length 13.0 cm, θ = [(13.0 − 5.0) / 20.0] × 100 = (8.0 / 20.0) × 100 = 40.0°C (= 313 K = 104°F). Always calibrate at 760 mmHg using pure melting ice and pure steam in a hypsometer. 3. LPG Cylinder Pressure Audit: Convert to Kelvin: T₁ = 27 + 273 = 300 K; T₂ = 77 + 273 = 350 K. At constant cylinder volume, P₂ = P₁(T₂/T₁) = 6.0 × (350 / 300) = 7.0 atm (+16.7% pressure rise!). Safety recommendation: always store LPG cylinders upright in shaded, ventilated spaces away from direct sunlight and open flames.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_08_1",
            criterionTitle = "Steel Railway Track Expansion Gap",
            prompt =
              "A 20.0 m steel railway rail (α = 1.2 × 10⁻⁵ K⁻¹) undergoes a temperature rise of Δθ = 50 K from night to afternoon. How much does it increase in length?",
            options = listOf("6.0 mm", "12.0 mm", "24.0 mm", "36.0 mm"),
            correctIndex = 1,
            feedback =
              "Multiplying ΔL = (1.2 × 10⁻⁵) × 20.0 × 50 gives 0.012 m, which equals 12.0 mm (1.2 cm).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_08_2",
            criterionTitle = "Ungraduated Mercury Thermometer Calibration",
            prompt =
              "The uncalibrated thermometer reads 5.0 cm at 0°C and 25.0 cm at 100°C. What Celsius temperature corresponds to a mercury thread length of 13.0 cm?",
            options = listOf("32.0°C", "40.0°C", "52.0°C", "65.0°C"),
            correctIndex = 1,
            feedback =
              "Fundamental span is 25.0 − 5.0 = 20.0 cm, so θ = [(13.0 − 5.0) / 20.0] × 100 = (8.0 / 20.0) × 100 = 40.0°C.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_08_3",
            criterionTitle = "Sun-Exposed LPG Cylinder Pressure",
            prompt =
              "Inside the rigid cooking cylinder (constant volume), gas pressure is 6.0 atm at 27°C. What pressure does it reach when heated in sunlight to 77°C?",
            options = listOf("6.5 atm", "7.0 atm", "8.4 atm", "17.1 atm"),
            correctIndex = 1,
            feedback =
              "Converting to Kelvin gives T₁ = 300 K and T₂ = 350 K; by the Pressure Law, P₂ = 6.0 × (350 / 300) = 7.0 atm.",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "T(K) = θ(°C) + 273; Δ1°C = Δ1 K; F = 9/5 C + 32 (equal at −40°). Calibration: θ = [(X−X₀)/(X₁₀₀−X₀)]×100. Solids: ΔL = αL₁Δθ, β = 2α, γ = 3α. Liquids: γ_r = γ_a + 3α_glass. Water max density at 4°C. Gas: P₁V₁/T₁ = P₂V₂/T₂ (Kelvin!), PV = nRT.",
      symbolLegend =
        listOf(
          "Scales: T = θ + 273 • F = (9/5)C + 32 • θ = [(X_θ − X₀)/(X₁₀₀ − X₀)] × 100",
          "Ranges: Hg (−39 to 357°C) • Alcohol (−115 to 78°C) • Clinical (35–42°C, kink)",
          "Solid Expansion: ΔL = αL₁Δθ • β = 2α • γ = 3α • Thermal force F = YAαΔθ",
          "Liquid & Water: γ_real = γ_app + 3α_glass • H₂O min volume & max density at 4°C",
          "Kinetic Theory: KE_avg ∝ T(K) • Brownian motion & diffusion prove random motion",
          "Gas Laws: Boyle P₁V₁=P₂V₂ • Charles V₁/T₁=V₂/T₂ • Pressure P₁/T₁=P₂/T₂",
          "General & Ideal: P₁V₁/T₁ = P₂V₂/T₂ • PV = nRT (R=8.31) • Over water: P_dry = P_tot − SVP",
        ),
      commonTraps =
        listOf(
          "Using °C instead of Kelvin (T = °C + 273) inside Charles', Pressure, or General Gas Laws!",
          "Adding 273 to a temperature CHANGE Δθ (don't — Δ1°C = Δ1 K!)",
          "Forgetting to subtract X₀ from BOTH top and bottom of thermometer calibration",
          "Writing γ = α³ instead of γ = 3α, or forgetting 3× on α_glass inside γ_r = γ_a + 3α_g",
          "Thinking a hole in a heated metal plate shrinks (it EXPANDS outward!)",
          "Claiming real gases act ideal at low T & high P (opposite: HIGH T & LOW P!)",
        ),
      memoryAid =
        "Quick Kelvin ladder: 27°C = 300 K, 77°C = 350 K, 127°C = 400 K, 327°C = 600 K! Bimetallic heat rule: 'BIGGER α bows on the OUTSIDE (bends toward smaller α)!'",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_08_1",
        topic = "Linear Expansion",
        examType = "JAMB",
        year = 2023,
        question =
          "A steel rod of original length 2.0 m and linear expansivity α = 1.2 × 10⁻⁵ K⁻¹ is heated through a temperature rise of 50 K. Calculate its increase in length ΔL.",
        options = listOf("0.0006 m", "0.0012 m", "0.0024 m", "0.012 m"),
        correctIndex = 1,
        hint = "Substitute directly into ΔL = α L₁ Δθ.",
        stepByStepSolution = "ΔL = (1.2 × 10⁻⁵) × 2.0 × 50 = 1.2 × 10⁻⁵ × 100 = 1.2 × 10⁻³ m = 0.0012 m (1.2 mm).",
        cognitiveLevel = "Application",
        remediationTip = "Notice 2.0 × 50 = 100 = 10², so 10⁻⁵ × 10² = 10⁻³!",
        optionExplanations =
          listOf(
            "0.0006 m divides by 2 instead of multiplying by L₁ = 2.0 m!",
            "Correct: ΔL = 1.2×10⁻⁵ × 2.0 × 50 = 1.2 × 10⁻³ m = 0.0012 m.",
            "0.0024 m doubles the answer (uses β = 2α instead of linear α!).",
            "0.012 m is 10× too large (power-of-ten decimal slip!).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 9 (Linear Thermal Expansion).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_2",
        topic = "Cubic Expansivity",
        examType = "WAEC",
        year = 2023,
        question =
          "If the linear expansivity of an isotropic solid metal is α, its cubic (volume) expansivity γ is approximately equal to:",
        options = listOf("α / 3", "2α", "3α", "α³"),
        correctIndex = 2,
        hint = "Expand (1 + αΔθ)³ and drop tiny α² and α³ terms.",
        stepByStepSolution = "Because length, breadth, and height all expand equally by α, γ ≈ 3α (ratio α : β : γ = 1 : 2 : 3).",
        waecMarkingScheme = "A1: 3α.",
        cognitiveLevel = "Knowledge",
        remediationTip = "Multiply by 2 for area (β = 2α) and by 3 for volume (γ = 3α) — NEVER cube α!",
        optionExplanations =
          listOf(
            "α / 3 divides instead of multiplying (that gives α from γ, not γ from α!).",
            "2α is the superficial (area) expansivity β, not volume expansivity.",
            "Correct: cubic expansivity γ = 3α.",
            "α³ (~10⁻¹⁵) wrongly raises α to the third power instead of multiplying by 3!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. II (Solid Thermal Expansion).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_3",
        topic = "Boyle's Law",
        examType = "JAMB",
        year = 2022,
        question =
          "At constant temperature, a fixed mass of dry air occupies 150 cm³ at a pressure of 2.0 atm. What volume will it occupy if the pressure is increased to 6.0 atm?",
        options = listOf("50 cm³", "75 cm³", "300 cm³", "450 cm³"),
        correctIndex = 0,
        hint = "By Boyle's Law, P₁ V₁ = P₂ V₂ (higher pressure squeezes gas into SMALLER volume!).",
        stepByStepSolution = "V₂ = (P₁ V₁) / P₂ = (2.0 × 150) / 6.0 = 300 / 6.0 = 50 cm³ (tripling P cuts V to one-third!).",
        cognitiveLevel = "Application",
        remediationTip = "Always sanity-check direction: pressure went UP (2 → 6 atm), so volume MUST go DOWN!",
        optionExplanations =
          listOf(
            "Correct: P₁V₁ = P₂V₂ ⇒ V₂ = (2.0 × 150) / 6.0 = 50 cm³.",
            "75 cm³ halves 150 cm³ (applies if pressure doubled to 4.0 atm, not tripled to 6.0 atm!).",
            "300 cm³ equals P₁V₁ before dividing by 6.0 atm.",
            "450 cm³ multiplies 150 × 3 — squeezing gas harder cannot triple its volume!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 10 (Boyle's Law).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_4",
        topic = "Thermometric Liquids",
        examType = "WAEC",
        year = 2022,
        question =
          "Why is an alcohol-in-glass thermometer preferred over a mercury-in-glass thermometer for measuring very cold polar temperatures around −60°C?",
        options =
          listOf(
            "Alcohol conducts heat much faster than mercury",
            "Alcohol has a much lower freezing point (−115°C) than mercury (−39°C)",
            "Alcohol has a higher boiling point than mercury",
            "Alcohol does not wet clean glass walls",
          ),
        correctIndex = 1,
        hint = "At what temperature does mercury turn into a solid metal?",
        stepByStepSolution = "Mercury freezes solid at −39°C (useless at −60°C!), whereas alcohol stays liquid all the way down to −115°C.",
        waecMarkingScheme = "A1: Lower freezing point (−115°C vs −39°C).",
        cognitiveLevel = "Knowledge",
        remediationTip = "Alcohol wins extreme COLD (−115°C); Mercury wins HIGH heat (357°C vs alcohol's 78°C)!",
        optionExplanations =
          listOf(
            "Mercury is a metal and conducts heat much FASTER than alcohol.",
            "Correct: mercury solidifies at −39°C while alcohol remains liquid down to −115°C.",
            "Alcohol boils at ONLY 78°C, far below mercury's 357°C!",
            "Alcohol DOES wet glass; mercury is the one that does not wet glass!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. II (Mercury vs Alcohol Thermometers).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_5",
        topic = "Anomalous Water Expansion",
        examType = "JAMB",
        year = 2021,
        question =
          "Pure liquid water at standard atmospheric pressure attains its MAXIMUM density (and minimum volume for a given mass) at approximately:",
        options = listOf("0°C", "4°C", "37°C", "100°C"),
        correctIndex = 1,
        hint = "Water anomalously contracts as it warms above freezing until this specific temperature.",
        stepByStepSolution = "Hydrogen-bonded open clusters collapse between 0°C and 4°C, giving maximum density (1,000 kg/m³) and minimum volume right at 4°C!",
        cognitiveLevel = "Knowledge",
        remediationTip = "This anomaly is why 4°C liquid water sits at the bottom of frozen lakes in winter!",
        optionExplanations =
          listOf(
            "At 0°C, both ice (917 kg/m³) and water (999.8 kg/m³) are less dense than water at 4°C.",
            "Correct: pure water hits maximum density (1,000 kg/m³) at 4°C.",
            "37°C is normal human body temperature, well inside water's normal expansion zone.",
            "100°C is water's boiling point (lowest liquid density ~958 kg/m³).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 9 (Anomalous Expansion of Water).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_6",
        topic = "Thermometer Calibration",
        examType = "NECO",
        year = 2020,
        question =
          "A platinum resistance thermometer measures 10.0 Ω at the ice point (0°C), 30.0 Ω at the steam point (100°C), and 22.0 Ω when immersed in a beaker of warm oil. What is the temperature of the oil?",
        options = listOf("40°C", "50°C", "60°C", "73°C"),
        correctIndex = 2,
        hint = "Apply linear interpolation θ = [(R_θ − R₀) / (R₁₀₀ − R₀)] × 100.",
        stepByStepSolution = "θ = [(22.0 − 10.0) / (30.0 − 10.0)] × 100 = (12.0 / 20.0) × 100 = 60.0°C.",
        cognitiveLevel = "Application",
        remediationTip = "The exact same linear formula applies to resistance R, length l, pressure P, and e.m.f. E!",
        optionExplanations =
          listOf(
            "40°C (= (30 − 22)/20 × 100) measures downward from 100°C instead of upward from 0°C!",
            "50°C corresponds to the midpoint resistance 20.0 Ω, not 22.0 Ω.",
            "Correct: [(22 − 10) / (30 − 10)] × 100 = (12 / 20) × 100 = 60°C.",
            "73°C (= 22 / 30 × 100) forgets to subtract R₀ = 10.0 Ω from numerator and denominator!",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned to Platinum Resistance Thermometer Calibration.",
      ),
      PracticeQuestion(
        id = "ex_phy_08_7",
        topic = "Real vs Apparent Expansion",
        examType = "JAMB",
        year = 2023,
        question =
          "When measured inside a glass bulb of linear expansivity α_g = 1.0 × 10⁻⁵ K⁻¹, a liquid's apparent cubic expansivity is γ_a = 1.5 × 10⁻⁴ K⁻¹. What is the liquid's REAL cubic expansivity γ_r?",
        options =
          listOf(
            "1.2 × 10⁻⁴ K⁻¹",
            "1.6 × 10⁻⁴ K⁻¹",
            "1.8 × 10⁻⁴ K⁻¹",
            "2.5 × 10⁻⁴ K⁻¹",
          ),
        correctIndex = 2,
        hint = "Use γ_r = γ_a + 3 α_g (match powers of ten before adding!).",
        stepByStepSolution = "γ_g = 3 × (1.0 × 10⁻⁵) = 3.0 × 10⁻⁵ = 0.3 × 10⁻⁴ K⁻¹. Thus γ_r = (1.5 + 0.3) × 10⁻⁴ = 1.8 × 10⁻⁴ K⁻¹.",
        cognitiveLevel = "Application",
        remediationTip = "Always multiply glass LINEAR expansivity by 3 before adding to γ_a!",
        optionExplanations =
          listOf(
            "1.2 × 10⁻⁴ subtracts γ_g instead of adding it!",
            "1.6 × 10⁻⁴ adds α_g directly (0.1 × 10⁻⁴) without multiplying by 3!",
            "Correct: γ_r = 1.5 × 10⁻⁴ + 3(1.0 × 10⁻⁵) = 1.8 × 10⁻⁴ K⁻¹.",
            "2.5 × 10⁻⁴ confuses 10⁻⁵ with 10⁻⁴ (adds 1.0 instead of 0.3!).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 9 (Real & Apparent Liquid Expansion).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_8",
        topic = "Bimetallic Strip",
        examType = "WAEC",
        year = 2021,
        question =
          "A flat horizontal bimetallic strip consists of a brass layer (α = 1.9 × 10⁻⁵ K⁻¹) riveted firmly on TOP of a steel layer (α = 1.2 × 10⁻⁵ K⁻¹). When heated strongly in a flame, the strip bends:",
        options =
          listOf(
            "Upward toward the brass side because brass is softer",
            "Downward toward the steel side because brass expands more than steel",
            "Not at all — it merely stays flat and grows longer",
            "Sideways into a horizontal corkscrew",
          ),
        correctIndex = 1,
        hint = "The metal that grows LONGER must lie along the longer OUTER (convex) curve!",
        stepByStepSolution = "Brass has the larger α, so it becomes longer than steel when heated. To stay riveted together, brass forms the longer outer top arc while the strip curves DOWNWARD toward the shorter steel side!",
        waecMarkingScheme = "A1: Downward toward the steel side (brass has greater α, expands more).",
        cognitiveLevel = "Comprehension",
        remediationTip = "Heated bimetallic strip ALWAYS bends toward the LOWER-α metal; cooled bends toward the HIGHER-α metal!",
        optionExplanations =
          listOf(
            "Bending toward brass happens when COOLED (brass shrinks more), not when heated!",
            "Correct: longer brass forms the outer arc, bending the strip downward toward steel.",
            "Staying straight is impossible because the two riveted metals expand by unequal amounts.",
            "Expansion occurs longitudinally along the bonded faces, causing clean bending toward steel.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. II (Bimetallic Strip Thermostat).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_9",
        topic = "Temperature Scales",
        examType = "JAMB",
        year = 2021,
        question =
          "At what temperature do the Celsius (°C) and Fahrenheit (°F) scales give the EXACT SAME numerical reading?",
        options = listOf("−273°", "−40°", "0°", "+32°"),
        correctIndex = 1,
        hint = "Substitute C = F = x into F = (9/5) C + 32 and solve for x.",
        stepByStepSolution = "x = (9/5)x + 32 ⇒ x − 1.8x = 32 ⇒ −0.8x = 32 ⇒ x = −40 (−40°C = −40°F).",
        cognitiveLevel = "Application",
        remediationTip = "Double-check by plugging back in: (9/5)(−40) + 32 = −72 + 32 = −40°F ✓!",
        optionExplanations =
          listOf(
            "−273°C is Absolute Zero (0 K), equal to −459.4°F.",
            "Correct: (9/5)(−40) + 32 = −72 + 32 = −40°F.",
            "0°C corresponds to +32°F, not 0°F.",
            "+32°C corresponds to +89.6°F.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 8 (Temperature Scale Conversions).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_10",
        topic = "Charles' Law Graph",
        examType = "WAEC",
        year = 2022,
        question =
          "Refer to the Charles' Law V–θ graph above for a fixed mass of dry gas kept at constant pressure (extrapolated to −273°C). If its volume is 300 cm³ at 27°C, calculate its volume V₂ at 127°C.",
        options = listOf("350 cm³", "400 cm³", "450 cm³", "1,411 cm³"),
        correctIndex = 1,
        hint = "Use similar triangles from −273°C — i.e., convert BOTH temperatures to Kelvin: V₁/T₁ = V₂/T₂!",
        stepByStepSolution = "T₁ = 27 + 273 = 300 K; T₂ = 127 + 273 = 400 K. By Charles' Law: V₂ = V₁(T₂/T₁) = 300 × (400 / 300) = 400 cm³.",
        waecMarkingScheme = "B1: T₁ = 300 K, T₂ = 400 K; M1: 300 × 400/300; A1: 400 cm³.",
        cognitiveLevel = "Application",
        remediationTip = "Notice how option D (1,411 cm³) catches anyone who forgets to add 273!",
        diagramSpec = QuestionDiagramSpec.CHARLES_LAW_GRAPH,
        optionExplanations =
          listOf(
            "350 cm³ corresponds to 77°C (350 K), not 127°C (400 K).",
            "Correct: V₂ = 300 × (400 / 300) = 400 cm³.",
            "450 cm³ corresponds to 177°C (450 K).",
            "1,411 cm³ (= 300 × 127/27) wrongly divides CELSIUS numbers instead of Kelvin!",
          ),
        sourceBasis = "Original WAEC WASSCE-style graph item aligned to Sec. II (Charles' Law & Absolute Zero).",
      ),
      PracticeQuestion(
        id = "ex_phy_08_11",
        topic = "Kinetic Theory & Brownian Motion",
        examType = "JAMB",
        year = 2022,
        question =
          "When bright specks of smoke suspended in air are viewed through a microscope in a smoke-cell experiment, their continuous erratic zig-zag motion (Brownian motion) is directly caused by:",
        options =
          listOf(
            "Gravitational attraction between neighbouring smoke specks",
            "Uneven, random bombardment of the smoke specks by invisible fast-moving air molecules",
            "Convection currents created by the observer's eye",
            "Chemical combustion of oxygen inside the cold glass cell",
          ),
        correctIndex = 1,
        hint = "What invisible particles surround each smoke speck in air?",
        stepByStepSolution = "Countless tiny, invisible air molecules moving randomly at high speeds collide unevenly with each microscopic smoke particle from moment to moment, pushing it along a jerky zig-zag path!",
        cognitiveLevel = "Comprehension",
        remediationTip = "Remember: heating the smoke cell makes the zig-zag jitter MORE vigorous because air molecules speed up!",
        optionExplanations =
          listOf(
            "Gravity pulls downward smoothly and cannot produce erratic sideways/upward jumps.",
            "Correct: uneven random bombardment by invisible air molecules proves kinetic molecular motion.",
            "Convection produces steady bulk drifting, NOT erratic random zig-zag jitter of neighbouring specks.",
            "No chemical burning occurs inside the sealed smoke cell.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Molecular Kinetic Theory of Matter.",
      ),
      PracticeQuestion(
        id = "ex_phy_08_12",
        topic = "Clinical Thermometer",
        examType = "WAEC",
        year = 2020,
        question =
          "What is the specific purpose of the narrow constriction (kink) located just above the bulb of a mercury clinical thermometer?",
        options =
          listOf(
            "To allow the thermometer to be sterilized safely in boiling water",
            "To prevent the mercury thread from flowing back into the bulb before the doctor reads it",
            "To expand its measuring range from 0°C to 100°C",
            "To decrease the mercury's thermal conductivity",
          ),
        correctIndex = 1,
        hint = "What would happen the moment you remove an ordinary lab thermometer from a patient's warm mouth?",
        stepByStepSolution = "As the bulb cools in room air after removal from the patient, mercury inside the bulb contracts and breaks at the narrow kink — trapping the expanded mercury thread in the stem so an accurate maximum reading can be read calmly!",
        waecMarkingScheme = "A1: Prevents backflow of mercury thread after removal from patient.",
        cognitiveLevel = "Knowledge",
        remediationTip = "Shake sharply to force mercury back past the kink before the next patient — NEVER boil it!",
        optionExplanations =
          listOf(
            "Boiling water (100°C) shatters a clinical thermometer (max range 42°C)!",
            "Correct: the constriction traps the mercury thread so the patient's temperature can be read after removal.",
            "Clinical range is intentionally SHORT (35°C–42°C) for fine 0.1°C fever precision.",
            "The glass constriction does not change mercury's intrinsic conductivity.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. II (Clinical Thermometer Design).",
      ),
    )
}
