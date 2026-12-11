package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 12 (Electrostatics, Electric Fields & Capacitors).
 */
internal object PhysicsTopic12ElectrostaticsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Coulomb's Law, Distance Scaling & Finding a Zero-Field Null Point",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "Two point charges q₁ = +4.0 μC and q₂ = +16.0 μC are fixed 0.60 m apart in vacuum (k = 9.0 × 10⁹ N m² C⁻²). Calculate (a) the magnitude of the repulsive electric force between them, (b) the distance x from q₁ where the resultant electric field E is zero, and (c) the new repulsive force if their separation is doubled to 1.20 m.",
        steps =
          listOf(
            "Step 1 — Convert charges to Coulombs: q₁ = 4.0 × 10⁻⁶ C, q₂ = 16.0 × 10⁻⁶ C.",
            "Step 2 — (a) Coulomb's law (M1): F = k q₁ q₂ / r² = (9.0 × 10⁹ × 4.0 × 10⁻⁶ × 16.0 × 10⁻⁶) / (0.60)² = 0.576 / 0.36 = 1.60 N.",
            "Step 3 — (b) Because both charges are positive (like), their fields oppose along the line joining them. At null point distance x from q₁: k q₁ / x² = k q₂ / (0.60 − x)².",
            "Step 4 — Take square roots cleanly: √4.0 / x = √16.0 / (0.60 − x) ⇒ 2 / x = 4 / (0.60 − x) ⇒ 2(0.60 − x) = 4x ⇒ 1.20 = 6x ⇒ x = 0.20 m from q₁.",
            "Step 5 — (c) Inverse-square scaling: doubling distance multiplies r² by 2² = 4, so F_new = 1.60 / 4 = 0.40 N.",
          ),
        finalAnswer = "(a) 1.60 N  |  (b) x = 0.20 m from +4.0 μC  |  (c) 0.40 N",
        examinerTrap =
          "Forgetting to convert μC to C (10⁻⁶) or halving the force instead of dividing by 2² = 4 when distance doubles!",
      ),
      WorkedExample(
        title = "Point-Charge Field E, Potential V, Work Done & Electron Acceleration",
        examSource = "WAEC WASSCE-Style Worked Problem (Core)",
        problemStatement =
          "(a) A point charge Q = +5.0 μC sits in air (k = 9.0 × 10⁹ N m² C⁻²). Determine the electric field intensity E and electric potential V at a point 0.30 m away. (b) How much work is required to move a +2.0 μC charge from potential −40 V to +60 V? (c) Calculate the kinetic energy (in J) gained by an electron (e = 1.6 × 10⁻¹⁹ C) accelerated across 2,000 V.",
        steps =
          listOf(
            "Step 1 — (a) Field intensity (vector, 1/r²): E = k Q / r² = (9.0 × 10⁹ × 5.0 × 10⁻⁶) / (0.30)² = 4.5 × 10⁴ / 0.09 = 5.0 × 10⁵ N C⁻¹ (radially outward).",
            "Step 2 — Electric potential (scalar, 1/r): V = k Q / r = (9.0 × 10⁹ × 5.0 × 10⁻⁶) / 0.30 = 4.5 × 10⁴ / 0.30 = +1.5 × 10⁵ V.",
            "Step 3 — (b) Potential difference: ΔV = V_final − V_initial = +60 − (−40) = 100 V. Electrostatic work W = q ΔV = (2.0 × 10⁻⁶) × 100 = 2.0 × 10⁻⁴ J.",
            "Step 4 — (c) Kinetic energy gained: K.E. = e V = (1.6 × 10⁻¹⁹) × 2,000 = 3.2 × 10⁻¹⁶ J (= 2,000 eV).",
          ),
        finalAnswer = "(a) E = 5.0×10⁵ N/C, V = +1.5×10⁵ V  |  (b) 2.0×10⁻⁴ J  |  (c) 3.2×10⁻¹⁶ J",
        examinerTrap =
          "Using 1/r² for Potential V or subtracting 60 − 40 = 20 V instead of 60 − (−40) = 100 V!",
      ),
      WorkedExample(
        title = "Parallel-Plate Capacitor & Disconnected-Battery Dielectric Insertion",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core–Distinction)",
        problemStatement =
          "An air-filled parallel-plate capacitor has plates of area A = 0.040 m² separated by d = 2.0 mm (ε₀ = 8.85 × 10⁻¹² F m⁻¹). (a) Calculate its capacitance C₀ in air. (b) It is charged across a 100 V battery, find the stored charge Q₀. (c) The battery is now DISCONNECTED and a mica sheet (ε_r = 5.0) is slid completely between the plates. Find the new capacitance C, charge Q, and potential difference V.",
        steps =
          listOf(
            "Step 1 — Convert separation strictly to metres: d = 2.0 mm = 2.0 × 10⁻³ m.",
            "Step 2 — (a) Capacitance in air (M1): C₀ = ε₀ A / d = (8.85 × 10⁻¹² × 0.040) / (2.0 × 10⁻³) = 8.85 × 10⁻¹² × 20 = 1.77 × 10⁻¹⁰ F = 177 pF.",
            "Step 3 — (b) Initial charge at 100 V: Q₀ = C₀ V₀ = (1.77 × 10⁻¹⁰) × 100 = 1.77 × 10⁻⁸ C = 17.7 nC.",
            "Step 4 — (c) Inserting mica (ε_r = 5.0) multiplies capacitance 5×: C = ε_r C₀ = 5.0 × 177 = 885 pF.",
            "Step 5 — Because the battery was DISCONNECTED, charge stays locked at Q = Q₀ = 17.7 nC! Therefore new voltage V = Q / C = V₀ / ε_r = 100 / 5.0 = 20.0 V.",
          ),
        finalAnswer = "(a) 177 pF  |  (b) 17.7 nC  |  (c) C = 885 pF, Q = 17.7 nC, V = 20.0 V",
        examinerTrap =
          "Keeping V = 100 V after inserting the dielectric when the battery was explicitly DISCONNECTED!",
      ),
      WorkedExample(
        title = "Mixed Parallel–Series Capacitor Network & Individual Plate Voltages",
        examSource = "JAMB / WAEC Mixed Circuit Worked Problem",
        problemStatement =
          "Two 6.0 μF capacitors connected in PARALLEL are joined in SERIES with a single 4.0 μF capacitor across a 12 V DC supply. Calculate (a) total equivalent capacitance C_eq, (b) total charge Q drawn from the battery, (c) potential difference across the 4.0 μF capacitor and across each 6.0 μF capacitor, and (d) total stored energy U.",
        steps =
          listOf(
            "Step 1 — Collapse the parallel pair FIRST: C_p = 6.0 + 6.0 = 12.0 μF.",
            "Step 2 — (a) Combine C_p (12.0 μF) in SERIES with 4.0 μF: C_eq = (12.0 × 4.0) / (12.0 + 4.0) = 48.0 / 16.0 = 3.0 μF.",
            "Step 3 — (b) Total charge stored on series bank: Q_total = C_eq × V = 3.0 μF × 12 V = 36 μC.",
            "Step 4 — (c) Voltage across the 4.0 μF series capacitor: V_4 = Q_total / C_4 = 36 / 4.0 = 9.0 V. Remaining voltage across parallel branch: V_6 = 12 − 9.0 = 3.0 V (check: 36 / 12.0 = 3.0 V ✓; each 6 μF holds 18 μC!).",
            "Step 5 — (d) Total energy (convert μF → F!): U = ½ C_eq V² = 0.5 × (3.0 × 10⁻⁶) × 12² = 1.5 × 10⁻⁶ × 144 = 2.16 × 10⁻⁴ J (216 μJ).",
          ),
        finalAnswer = "C_eq = 3.0 μF  |  Q = 36 μC  |  V(4μF) = 9.0 V, V(6μF) = 3.0 V  |  U = 216 μJ",
        examinerTrap =
          "Using resistor rules (adding 12 + 4 for series or reciprocals for parallel) — remember capacitors follow the EXACT OPPOSITE combination laws!",
      ),
      WorkedExample(
        title = "Charge Sharing Between Two Capacitors & Spark Energy Loss",
        examSource = "WAEC WASSCE Paper 2 Distinction Problem",
        problemStatement =
          "A 6.0 μF capacitor is charged to 40 V, disconnected from the battery, and then wired in parallel across an initially uncharged 2.0 μF capacitor. Calculate (a) the initial energy U_i stored before connection, (b) the final common potential difference V_c across both capacitors, and (c) the final energy U_f and energy dissipated as heat/spark.",
        steps =
          listOf(
            "Step 1 — (a) Initial charge Q_total = C₁ V₁ = 6.0 μF × 40 V = 240 μC. Initial energy U_i = ½ C₁ V₁² = 0.5 × (6.0 × 10⁻⁶) × 40² = 4.80 × 10⁻³ J (4.80 mJ).",
            "Step 2 — (b) Connecting in parallel conserves total charge Q_total = 240 μC across combined capacitance C_total = C₁ + C₂ = 6.0 + 2.0 = 8.0 μF.",
            "Step 3 — Common final voltage (M1): V_c = Q_total / C_total = 240 μC / 8.0 μF = 30.0 V.",
            "Step 4 — (c) Final stored energy: U_f = ½ C_total V_c² = 0.5 × (8.0 × 10⁻⁶) × 30² = 4.0 × 10⁻⁶ × 900 = 3.60 × 10⁻³ J (3.60 mJ).",
            "Step 5 — Energy lost as heat and spark radiation: ΔU = U_i − U_f = 4.80 − 3.60 = 1.20 mJ (1.20 × 10⁻³ J).",
          ),
        finalAnswer = "(a) 4.80 mJ  |  (b) V_c = 30.0 V  |  (c) U_f = 3.60 mJ, lost = 1.20 mJ",
        examinerTrap =
          "Trying to conserve ENERGY instead of CHARGE during redistribution — charge is conserved, while 25% of energy turns into spark heat!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "In a Millikan-style electrostatic balance experiment, a microscopic charged oil droplet of mass 3.2 × 10⁻¹⁵ kg is suspended motionless in air halfway between two horizontal parallel metal plates 2.0 cm (0.020 m) apart maintained at a potential difference of 500 V (g = 10 m s⁻², e = 1.6 × 10⁻¹⁹ C). Calculate (a) the uniform electric field intensity E between the plates, (b) the net electric charge q on the droplet, and (c) the number of excess electrons n carried by the droplet.",
      difficulty = "WAEC Paper 2 Standard",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1: Convert plate gap d = 2.0 cm = 0.020 m strictly to metres, then apply E = V / d.",
          "Hint 2: Since the droplet hovers motionless, upward electric force qE equals downward gravitational weight mg ⇒ q = mg / E.",
          "Hint 3: Charge is quantized in steps of elementary charge e = 1.6 × 10⁻¹⁹ C, so integer excess electrons n = q / e.",
        ),
      expectedApproach =
        "Evaluate uniform plate field E = V/d in V m⁻¹, equate qE = mg to isolate q in Coulombs, and divide q by elementary electron charge e.",
      completeSolution =
        "(a) Uniform electric field E = V / d = 500 V / 0.020 m = 2.5 × 10⁴ V m⁻¹ (= 2.5 × 10⁴ N C⁻¹).\n" +
          "(b) Force equilibrium: q E = m g ⇒ q = (3.2 × 10⁻¹⁵ × 10) / (2.5 × 10⁴) = (3.2 × 10⁻¹⁴) / (2.5 × 10⁴) = 1.28 × 10⁻¹⁸ C.\n" +
          "(c) Excess electrons n = q / e = (1.28 × 10⁻¹⁸) / (1.6 × 10⁻¹⁹) = 8 excess electrons (upper plate must be positive to hold the negatively charged drop upward!).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Rooftop Lightning Conductors & Car Faraday Shields in Nigerian Rainstorms",
        industryDomain = "Civil Protection & Structural Engineering",
        narrative =
          "Across Nigeria's humid rainy season, towering thunderclouds build millions of volts above steel-framed towers in Lagos, Port Harcourt, and Abuja. Tall roofs fit thick copper strips ending in sharp pointed spikes wired deep into damp soil: by Action of Points, high charge density at the needle tips ionises air continuously to leak storm charge away, while the thick copper strip diverts any direct strike safely around walls into Earth. Similarly, passengers sitting inside a closed steel car stay shielded from lightning because free charges reside strictly on the outer metal shell (E_inside = 0).",
        examConnection =
          "Tests action of sharp points, thick low-resistance copper earthing, and Faraday cage hollow-conductor shielding (E = 0 inside).",
      ),
      RealLifeScenario(
        title = "Cement-Plant Electrostatic Precipitators & Fuel-Tanker Earthing Straps",
        industryDomain = "Industrial Manufacturing & Transport Safety",
        narrative =
          "Major Nigerian cement plants (Ewekoro, Obajana, Calabar) send hot kiln exhaust through electrostatic precipitators—high-voltage negative wires inside chimneys charge rising fly-ash dust particles, which then migrate onto grounded positive collector plates so clean air exits the stack! Conversely, petroleum tankers hauling PMS along expressways drag conductive metallic/rubber grounding straps so triboelectric charge generated by fuel sloshing never builds up to spark an explosion during depot off-loading.",
        examConnection =
          "Connects high-voltage air ionisation, Coulomb attraction on charged dust, and electrostatic earthing hazards.",
      ),
      RealLifeScenario(
        title = "Hospital Cardiac Defibrillators, Camera Xenon Flashes & Inverter Smoothing",
        industryDomain = "Medical Electronics & Power Systems",
        narrative =
          "A battery holds vast total energy yet cannot dump hundreds of Joules in two milliseconds. Cardiac defibrillators and studio camera flashes charge high-voltage capacitors via ½CV² over a couple of seconds, then discharge that electrostatic burst cleanly through low-resistance paddles or a xenon tube in milliseconds! Inside solar-inverter chargers across Nigerian homes, large electrolytic capacitors parallel-smooth pulsating rectified voltage into steady DC.",
        examConnection =
          "Illustrates energy equation U = ½CV², conversion of μF to F in Joules, and AC-pass / DC-smoothing capacitor behaviour.",
      ),
      RealLifeScenario(
        title = "Super-Fast Variable Air Capacitors & Touch-Screen Capacitance Sensing",
        industryDomain = "Telecommunications & Consumer Hardware",
        narrative =
          "Old AM/FM radios sweep cleanly across frequencies when turning the tuning knob rotates interlocking semicircular aluminium vanes inside air—changing effective plate overlap area A smoothly alters capacitance C = ε₀A/d to match incoming radio frequencies! Today's smartphone capacitive touchscreens pack microscopic grid capacitors whose local capacitance shifts instantaneously when your conductive fingertip disturbs the electric field.",
        examConnection =
          "Directly tests parallel-plate geometry dependence C = ε_r ε₀ A / d (adjusting overlap area A, spacing d, or dielectric ε_r).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Increasing the battery voltage V across a capacitor increases its capacitance C.",
        whyStudentsBelieveIt = "Seeing C = Q / V makes students think C changes inversely with V or proportionally with Q.",
        correctUnderstanding = "Just as resistance R = V / I stays constant for a wire, Capacitance C = Q / V is a fixed physical property of the plates' area A, separation d, and dielectric ε_r (C = ε_r ε₀ A / d)! Doubling V automatically doubles stored charge Q so their ratio Q / V stays EXACTLY equal to C.",
        avoidanceRule = "Q and V change together in lockstep; ONLY changing A, d, or dielectric ε_r alters C!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When a test body lowers the gold-leaf divergence of a charged electroscope, it MUST carry the opposite charge.",
        whyStudentsBelieveIt = "Assuming only opposite charges attract charge up toward the brass cap.",
        correctUnderstanding = "An uncharged metal conductor (or your earthed finger!) brought near the brass cap experiences induced opposite charge on its near face, which ALSO pulls charge up off the gold leaf and reduces divergence! Therefore, ONLY an INCREASE in divergence positively identifies the sign of a charge (proving same sign).",
        avoidanceRule = "INCREASE = Same sign (Conclusive!) • DECREASE = Opposite charge OR neutral conductor (Inconclusive!).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Capacitors in series add directly (C₁ + C₂) and parallel capacitors add by reciprocals (1/C₁ + 1/C₂), just like resistors.",
        whyStudentsBelieveIt = "Applying the familiar resistor rules blindly to capacitors.",
        correctUnderstanding = "Capacitors behave the EXACT OPPOSITE of resistors! Joining capacitors in PARALLEL widens total plate area so C_eq = C₁ + C₂ (larger than any single capacitor). Stacking capacitors in SERIES stretches effective plate separation so 1/C_eq = 1/C₁ + 1/C₂ (smaller than the smallest capacitor).",
        avoidanceRule = "Parallel Capacitors = DIRECT sum (C₁+C₂); Series Capacitors = RECIPROCAL (C₁C₂/[C₁+C₂]).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Inside a charged hollow metal sphere, BOTH electric field E and electric potential V equal zero.",
        whyStudentsBelieveIt = "Assuming V = 0 wherever E = 0.",
        correctUnderstanding = "Inside a charged hollow sphere of radius R, E = 0 everywhere (charges repel to the outer surface), so zero work is done moving a test charge from the surface into the centre. That means V inside stays CONSTANT at the exact non-zero surface potential V = kQ / R!",
        avoidanceRule = "Inside hollow charged sphere: E = 0, while V = kQ/R (constant & non-zero!).",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Cement-Plant Electrostatic Precipitator, Banked Capacitors & Lightning Audit",
      format = "Applied Electrostatics & High-Voltage Engineering Audit (3 Verified Checks)",
      nigerianScenario =
        "You are assisting the electrical safety and utilities engineering team at a Nigerian industrial plant verifying three systems: (1) sizing a parallel DC-bus capacitor bank for energy storage on a 100 V inverter line, (2) calculating electric field and deflecting force on charged kiln dust particles inside the chimney precipitator, and (3) specifying lightning protection and fuel-bay static-earthing controls.",
      stages =
        listOf(
          "Compute equivalent parallel capacitance C_eq and stored energy U across the 100 V DC bus.",
          "Determine uniform electric field E = V/d and Coulomb deflecting force F = qE inside the precipitator plates.",
          "Select compliant sharp-point copper lightning protection and tanker static-earthing controls.",
        ),
      rubricCriteria =
        listOf(
          "Correct application of parallel capacitor sum C_eq = C₁ + C₂ and ½CV² unit conversion (μF → F).",
          "Accurate calculation of uniform electric field E = V/d in V m⁻¹ and electrostatic force F = qE in Newtons.",
          "Sound explanation of Action of Sharp Points, low-resistance earthing, and spark prevention during fuel transfer.",
        ),
      modelResponse =
        "• Parallel Capacitor Bank: Joining 40 μF and 60 μF in parallel gives C_eq = 40 + 60 = 100 μF = 1.0 × 10⁻⁴ F. Across V = 100 V, stored energy U = ½ C_eq V² = 0.5 × (1.0 × 10⁻⁴) × 100² = 0.50 J.\n" +
          "• Precipitator Plates: Plate gap d = 0.050 m at 25 kV (25,000 V) produces uniform field E = 25,000 / 0.050 = 5.0 × 10⁵ V m⁻¹. On a dust grain carrying q = 4.0 × 10⁻¹⁸ C, deflecting force F = q E = (4.0 × 10⁻¹⁸) × (5.0 × 10⁵) = 2.0 × 10⁻¹² N.\n" +
          "• Lightning & Static Control: Mount sharp pointed copper spikes above the tallest stack connected by thick continuous copper ribbon to a buried earth pit (action of points + low-resistance earth path), and bond fuel tankers with conductive earthing clamps before pumping.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_12_1",
            criterionTitle = "Parallel DC-Bus Capacitor Bank Sizing",
            prompt =
              "Two smoothing capacitors rated at 40 μF and 60 μF are wired in PARALLEL across a 100 V DC bus. What are their effective capacitance C_eq and stored energy U?",
            options = listOf(
              "C_eq = 24 μF, U = 0.12 J",
              "C_eq = 100 μF, U = 0.50 J",
              "C_eq = 100 μF, U = 1.00 J",
              "C_eq = 50 μF, U = 0.25 J",
            ),
            correctIndex = 1,
            feedback = "Parallel capacitors add directly: C_eq = 40 + 60 = 100 μF (10⁻⁴ F), giving U = ½ × 10⁻⁴ × 100² = 0.50 J.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_12_2",
            criterionTitle = "Precipitator Electric Field & Dust Particle Force",
            prompt =
              "Inside the flue-gas precipitator, parallel plates 0.050 m (5.0 cm) apart are held at 25,000 V (25 kV). Calculate the uniform field E and the force F on a charged ash particle carrying 4.0 × 10⁻¹⁸ C.",
            options = listOf(
              "E = 5.0 × 10³ V m⁻¹, F = 2.0 × 10⁻¹⁴ N",
              "E = 5.0 × 10⁵ V m⁻¹, F = 2.0 × 10⁻¹² N",
              "E = 1.25 × 10³ V m⁻¹, F = 5.0 × 10⁻¹⁵ N",
              "E = 5.0 × 10⁵ V m⁻¹, F = 1.25 × 10²³ N",
            ),
            correctIndex = 1,
            feedback = "E = V / d = 25,000 / 0.050 = 5.0 × 10⁵ V m⁻¹, and electrostatic force F = q E = (4.0 × 10⁻¹⁸) × (5.0 × 10⁵) = 2.0 × 10⁻¹² N.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_12_3",
            criterionTitle = "Lightning Arrester & Tanker Static Control",
            prompt =
              "Which protection setup properly safeguards both the high-rise kiln tower from lightning strikes and fuel delivery tankers from static-spark explosions?",
            options = listOf(
              "Blunt rubber roof domes + painting fuel nozzles with insulating varnish",
              "Sharp pointed copper spikes on thick low-resistance copper earthing + bonding conductive earthing clamps to tankers before pumping",
              "Hanging glass insulators from the roof edge + replacing copper cables with nylon rope",
              "Removing all earth connections so static charge stays isolated inside the fuel pipes",
            ),
            correctIndex = 1,
            feedback = "Sharp copper spikes bleed off thundercloud fields via Action of Points with a low-resistance earth bypass, while bonding clamps safely drain triboelectric fuel charge.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Electric charge is conserved & quantized (Q = ±ne, electrons move). Induction gives OPPOSITE charge (remove earth BEFORE rod). Sharp points ionise air (lightning rods); hollow conductors shield interiors (E = 0, V = constant). Coulomb F & Field E decay as 1/r² (vectors); Potential V decays as 1/r (scalar). Capacitors combine OPPOSITE to resistors!",
      symbolLegend =
        listOf(
          "F = k q₁ q₂ / r² — Coulomb force (k = 9.0 × 10⁹ N m² C⁻² in vacuum)",
          "E = F / q = kQ / r² = V / d — Field intensity (N C⁻¹ ≡ V m⁻¹, vector)",
          "V = kQ / r — Electric potential (J C⁻¹ = Volt, scalar; Earth V = 0)",
          "W = q ΔV = ½ m v² — Electrostatic work (1 eV = 1.6 × 10⁻¹⁹ J)",
          "C = Q / V = ε_r ε₀ A / d — Capacitance (1 F = 1 C V⁻¹; ε₀ = 8.85 × 10⁻¹² F m⁻¹)",
          "Parallel: C_eq = C₁ + C₂ (same V)   |   Series: 1/C_eq = 1/C₁ + 1/C₂ (same Q)",
          "U = ½ Q V = ½ C V² = Q² / (2C) — Stored energy (Joules with C in Farads)",
        ),
      commonTraps =
        listOf(
          "During induction, ALWAYS remove the earth wire FIRST, then the inducing rod!",
          "Electroscope DECREASE is ambiguous (neutral conductor causes it too) — ONLY an INCREASE proves same sign!",
          "Halfway between +Q and −Q: V = 0, E ≠ 0. Halfway between +Q and +Q: E = 0, V ≠ 0!",
          "Battery CONNECTED locks V (use ½CV²); Battery DISCONNECTED locks Q (use Q²/2C)!",
          "Series capacitors share SAME Q (smallest C gets BIGGEST V!); Parallel shares SAME V.",
          "Convert μF → F (× 10⁻⁶), cm² → m² (× 10⁻⁴), mm → m (× 10⁻³) BEFORE substituting!",
        ),
      memoryAid =
        "E IS FORCES (1/r², Vector), V IS VOLTAGE/WORK (1/r, Scalar) • CAPACITORS FLIP RESISTORS (Parallel Adds!) • CONNECTED = V LOCKED, ISOLATED = Q LOCKED!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_12_1",
        topic = "Capacitors in Series",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question =
          "Two capacitors of capacitance 4.0 μF and 12.0 μF are connected in SERIES. Calculate their effective capacitance.",
        options = listOf("3.0 μF", "8.0 μF", "16.0 μF", "48.0 μF"),
        correctIndex = 0,
        hint = "Remember series capacitors add reciprocally: C_eq = (C₁ C₂) / (C₁ + C₂).",
        stepByStepSolution =
          "1/C_eq = 1/4.0 + 1/12.0 = (3 + 1)/12 = 4/12 = 1/3 ⇒ C_eq = 3.0 μF.",
        optionExplanations =
          listOf(
            "Correct — product over sum: (4.0 × 12.0) / (4.0 + 12.0) = 48 / 16 = 3.0 μF (smaller than 4.0 μF!).",
            "Incorrect — averages 4 and 12 instead of combining reciprocally.",
            "Incorrect — adds 4 + 12 = 16 μF, which is the PARALLEL capacitance (or series resistor rule!).",
            "Incorrect — multiplies 4 × 12 = 48 μF without dividing by (4 + 12).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 23 (Series Capacitors).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_2",
        topic = "Parallel-Plate Capacitor",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Comprehension",
        question =
          "Which adjustment INCREASES the capacitance of a parallel-plate air capacitor?",
        options =
          listOf(
            "Increasing the separation d between the plates",
            "Reducing the overlapping area A of the plates",
            "Inserting a glass dielectric slab between the plates",
            "Lowering the potential difference of the charging battery",
          ),
        correctIndex = 2,
        hint = "Inspect the geometry formula C = ε_r ε₀ A / d.",
        stepByStepSolution =
          "From C = ε_r ε₀ A / d, capacitance increases when overlapping area A rises, plate gap d shrinks, OR relative permittivity ε_r rises by inserting a dielectric such as glass (ε_r > 1).",
        waecMarkingScheme = "A1: Inserting a glass dielectric slab between the plates.",
        optionExplanations =
          listOf(
            "Incorrect — increasing d in the denominator REDUCES capacitance (C ∝ 1/d).",
            "Incorrect — shrinking overlapping area A REDUCES capacitance (C ∝ A).",
            "Correct — glass has ε_r > 1, multiplying capacitance C by factor ε_r.",
            "Incorrect — capacitance depends purely on geometry and dielectric, NEVER on supply voltage V.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Parallel-Plate Capacitance).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_3",
        topic = "Gold-Leaf Electroscope",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Comprehension",
        question =
          "A positively charged gold-leaf electroscope is used to test the charge on a rod brought close to (without touching) its brass cap. Which observation gives CONCLUSIVE proof that the rod is positively charged?",
        options =
          listOf(
            "The gold leaf collapses partially",
            "The gold leaf diverges EVEN FURTHER",
            "The gold leaf drops completely to zero",
            "Sparks jump from the brass cap to the floor",
          ),
        correctIndex = 1,
        hint = "Uncharged metal conductors ALSO cause partial collapse by induction!",
        stepByStepSolution =
          "A partial collapse can be caused by either an opposite (−) charge OR an uncharged conductor/hand near the cap. ONLY an INCREASE in leaf divergence (caused by repelling extra like charges down to the leaf) conclusively proves the rod carries the same (+) sign.",
        optionExplanations =
          listOf(
            "Incorrect — partial collapse is inconclusive because a neutral metal rod near the cap also reduces divergence.",
            "Correct — extra positive charge is repelled down into the leaf only when the approaching rod has the same (+) sign.",
            "Incorrect — complete collapse occurs on earthing/discharging or exact cancellation, not same-sign induction.",
            "Incorrect — excessive spark breakdown discharges the instrument rather than distinguishing polarity cleanly.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 22 (Gold-Leaf Electroscope).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_4",
        topic = "Uniform Electric Field",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Application",
        question =
          "Two parallel metal plates 0.020 m apart are maintained at a potential difference of 400 V. Calculate the magnitude of the uniform electric field strength between them.",
        options = listOf("8.0 V m⁻¹", "200 V m⁻¹", "800 V m⁻¹", "20,000 V m⁻¹"),
        correctIndex = 3,
        hint = "Between uniform parallel plates, E = V / d.",
        stepByStepSolution =
          "Electric field strength E = V / d = 400 V / 0.020 m = 20,000 V m⁻¹ (or 2.0 × 10⁴ N C⁻¹).",
        waecMarkingScheme = "M1: E = 400 / 0.020; A1: 20,000 V m⁻¹.",
        optionExplanations =
          listOf(
            "Incorrect — multiplies V × d (400 × 0.020 = 8.0) instead of dividing V / d.",
            "Incorrect — divides 400 / 2 = 200, missing the decimal place in 0.020 m.",
            "Incorrect — decimal-shift error when dividing by 0.020.",
            "Correct — E = 400 / 0.020 = 20,000 V m⁻¹.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Electric Field Strength).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_5",
        topic = "Capacitor Energy",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Application",
        question =
          "A 10 μF capacitor is fully charged across a 100 V DC source. Calculate the electrostatic energy stored inside it.",
        options = listOf("0.05 J", "0.10 J", "0.50 J", "50.0 J"),
        correctIndex = 0,
        hint = "Convert 10 μF = 10 × 10⁻⁶ F = 10⁻⁵ F and use U = ½ C V².",
        stepByStepSolution =
          "U = ½ C V² = 0.5 × (10 × 10⁻⁶ F) × (100 V)² = 0.5 × 10⁻⁵ × 10⁴ = 0.05 J.",
        optionExplanations =
          listOf(
            "Correct — ½ × (10 × 10⁻⁶) × 10,000 = 0.05 J.",
            "Incorrect — omits the ½ factor (computes CV² = 0.10 J, which is the work done by the battery!).",
            "Incorrect — shifts decimal by 10× during μF → F conversion.",
            "Incorrect — skips the 10⁻⁶ μF conversion or fails to square 100 V properly.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 23 (Energy Stored in Capacitors).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_6",
        topic = "Action of Sharp Points",
        examType = "NECO",
        year = 2021,
        cognitiveLevel = "Recall",
        question =
          "Pointed copper lightning conductors mounted on tall rooftops safeguard buildings primarily through:",
        options =
          listOf(
            "Electromagnetic induction",
            "Action of sharp points (corona discharge)",
            "Thermionic emission",
            "Eddy-current damping",
          ),
        correctIndex = 1,
        hint = "Charge crowds most intensely at pointed tips, ionising nearby air.",
        stepByStepSolution =
          "Sharp points generate huge surface charge density and intense local electric fields that ionise surrounding air (corona discharge / action of points), neutralising induced cloud charge quietly while thick copper strips route any direct strike to Earth.",
        optionExplanations =
          listOf(
            "Incorrect — electromagnetic induction governs generators and transformers, not static rooftop spikes.",
            "Correct — Action of sharp points (corona discharge) concentrates charge at tips and leaks ions harmlessly into air.",
            "Incorrect — thermionic emission is boil-off of electrons from hot filaments in vacuum tubes.",
            "Incorrect — eddy currents occur in moving conductors crossing magnetic fields.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned with SSCE Physics (Distribution of Charges & Lightning Rods).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_7",
        topic = "Coulomb's Law",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        question =
          "Two stationary point charges attract each other with an electrostatic force of 36 N when separated by distance d in air. If their separation is tripled to 3d while keeping both charges unchanged, what is the new force?",
        options = listOf("4.0 N", "12.0 N", "108 N", "324 N"),
        correctIndex = 0,
        hint = "Coulomb force obeys the inverse-square law F ∝ 1 / r².",
        stepByStepSolution =
          "Since F ∝ 1 / r², tripling distance (r → 3r) divides force by 3² = 9:\nF_new = 36 N / 9 = 4.0 N.",
        optionExplanations =
          listOf(
            "Correct — tripling separation reduces inverse-square force by factor 3² = 9: 36 / 9 = 4.0 N.",
            "Incorrect — assumes inverse-linear scaling (36 / 3 = 12 N) instead of inverse-square 1/r².",
            "Incorrect — multiplies instead of dividing (36 × 3 = 108 N).",
            "Incorrect — multiplies by 3² instead of dividing (36 × 9 = 324 N).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 22 (Coulomb's Inverse-Square Law).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_8",
        topic = "Mixed Capacitor Network",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Analysis",
        question =
          "In the circuit schematic, two 6 μF capacitors connected in parallel are wired in series with a 4 μF capacitor across a 12 V DC battery. Calculate (i) the total charge Q_total drawn from the battery and (ii) the potential difference across the 4 μF capacitor.",
        options =
          listOf(
            "Q_total = 36 μC, V_4μF = 9.0 V",
            "Q_total = 36 μC, V_4μF = 3.0 V",
            "Q_total = 48 μC, V_4μF = 12.0 V",
            "Q_total = 192 μC, V_4μF = 4.0 V",
          ),
        correctIndex = 0,
        hint = "First collapse 6 || 6 = 12 μF, then combine in series with 4 μF to get C_eq = 3.0 μF and Q = C_eq V!",
        stepByStepSolution =
          "Parallel pair: C_p = 6 + 6 = 12 μF.\nSeries combination with 4 μF: C_eq = (12 × 4)/(12 + 4) = 48/16 = 3.0 μF.\nTotal charge: Q_total = C_eq × V = 3.0 μF × 12 V = 36 μC.\nPotential difference across 4 μF: V_4 = Q_total / 4 μF = 36 / 4 = 9.0 V (leaving 3.0 V across the parallel 6 μF pair).",
        waecMarkingScheme = "M1: C_eq = 3.0 μF; A1: Q_total = 36 μC; A1: V_4μF = 9.0 V.",
        diagramSpec = QuestionDiagramSpec.CAPACITOR_MIXED_NETWORK,
        optionExplanations =
          listOf(
            "Correct — C_p = 12 μF ⇒ C_eq = 3.0 μF ⇒ Q = 36 μC ⇒ V_4μF = 36 / 4 = 9.0 V.",
            "Incorrect — 3.0 V is the p.d. across the parallel 6 μF branch (36 / 12 = 3.0 V), not the 4 μF capacitor!",
            "Incorrect — uses Q = C_4 × V = 48 μC directly, ignoring the voltage drop across the parallel branch.",
            "Incorrect — adds C_p + C_4 = 16 μF for the series step (16 × 12 = 192 μC).",
          ),
        sourceBasis = "Original WAEC WASSCE-style circuit diagram item aligned with WAEC Physics Sec. IV (Capacitor Networks).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_9",
        topic = "Isolated Capacitor Geometry",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Analysis",
        question =
          "An air-filled parallel-plate capacitor is charged to voltage V and then DISCONNECTED from the battery. If its plates are carefully pulled apart to TWICE their initial separation (2d), what happens to capacitance C and potential difference V?",
        options =
          listOf(
            "C doubles and V remains unchanged",
            "C halves and V doubles",
            "C halves and V halves",
            "C stays constant and V doubles",
          ),
        correctIndex = 1,
        hint = "Battery is DISCONNECTED, so charge Q is locked constant while C = ε₀ A / d halves!",
        stepByStepSolution =
          "Doubling plate separation d halves capacitance: C' = ε₀ A / (2d) = C / 2. Because the battery was disconnected, charge Q stays constant; thus V' = Q / C' = Q / (C/2) = 2V (potential difference doubles!).",
        optionExplanations =
          listOf(
            "Incorrect — V remains unchanged only when the battery stays CONNECTED, and widening d lowers C rather than doubling it.",
            "Correct — C ∝ 1/d halves when d doubles; locked charge Q then forces V = Q/C to double.",
            "Incorrect — halving both C and V would halve charge Q, impossible once isolated from the battery.",
            "Incorrect — capacitance C depends inversely on plate separation d and must decrease.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 23 (Isolated vs Connected Plate Changes).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_10",
        topic = "Hollow Charged Conductor",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Comprehension",
        question =
          "A hollow copper sphere of radius R carries a static charge +Q. At a point inside the sphere at distance R/2 from the centre, what are the electric field intensity E and electric potential V?",
        options =
          listOf(
            "E = 0 and V = 0",
            "E = 0 and V = kQ / R",
            "E = kQ / R² and V = 0",
            "E = 4kQ / R² and V = 2kQ / R",
          ),
        correctIndex = 1,
        hint = "All static charge resides on the outer surface R; moving a charge inside requires zero work.",
        stepByStepSolution =
          "Charge sits solely on the outer surface, so electric field E = 0 everywhere inside the hollow cavity. Because E = 0 inside, no work is needed to carry a test charge from the surface into the interior, keeping electric potential V CONSTANT inside at its surface value V = kQ / R.",
        waecMarkingScheme = "A1: E = 0, V = kQ / R.",
        optionExplanations =
          listOf(
            "Incorrect — E = 0 inside, but potential V stays equal to the non-zero surface potential kQ/R.",
            "Correct — interior electric field is zero (electrostatic shielding), so potential remains uniform at V = kQ/R.",
            "Incorrect — reverses E and V inside a hollow conductor.",
            "Incorrect — treats all outer surface charge as concentrated at the centre point even inside r < R.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Electric Potential Inside Conductors).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_11",
        topic = "Electrostatic Work",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question =
          "Calculate the work done in carrying a small charge of +3.0 μC from a point where electric potential is −10 V to another point at potential +40 V.",
        options =
          listOf(
            "9.0 × 10⁻⁵ J",
            "1.2 × 10⁻⁴ J",
            "1.5 × 10⁻⁴ J",
            "3.0 × 10⁻⁴ J",
          ),
        correctIndex = 2,
        hint = "Compute potential difference carefully: ΔV = (+40) − (−10).",
        stepByStepSolution =
          "Potential difference ΔV = V_B − V_A = 40 − (−10) = 50 V.\nElectrostatic work W = q ΔV = (3.0 × 10⁻⁶ C) × 50 V = 1.5 × 10⁻⁴ J.",
        optionExplanations =
          listOf(
            "Incorrect — computes ΔV = 40 − 10 = 30 V instead of 40 − (−10) = 50 V.",
            "Incorrect — multiplies by 40 V alone (3.0×10⁻⁶ × 40 = 1.2×10⁻⁴ J).",
            "Correct — ΔV = 50 V ⇒ W = 3.0×10⁻⁶ × 50 = 1.5 × 10⁻⁴ J.",
            "Incorrect — doubles the calculated work.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 22 (Potential Difference & Work W = qV).",
      ),
      PracticeQuestion(
        id = "ex_phy_12_12",
        topic = "Charge Sharing",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Analysis",
        question =
          "A 6.0 μF capacitor is charged to 20 V, disconnected from the supply, and joined in parallel across an uncharged 4.0 μF capacitor. What is the final common potential difference across the pair?",
        options = listOf("8.0 V", "10.0 V", "12.0 V", "20.0 V"),
        correctIndex = 2,
        hint = "Total charge Q = C₁ V₁ is conserved and shared over total capacitance (C₁ + C₂).",
        stepByStepSolution =
          "Total conserved charge Q = C₁ V₁ = 6.0 μF × 20 V = 120 μC.\nTotal parallel capacitance C_total = 6.0 + 4.0 = 10.0 μF.\nCommon potential difference V_common = Q / C_total = 120 μC / 10.0 μF = 12.0 V.",
        waecMarkingScheme = "M1: Q = 120 μC, C_total = 10.0 μF; A1: V_common = 12.0 V.",
        optionExplanations =
          listOf(
            "Incorrect — uses (4.0 × 20) / 10.0 = 8.0 V, computing initial charge on the uncharged 4 μF capacitor.",
            "Incorrect — simply halves 20 V to 10 V, valid only when both capacitors have equal capacitance.",
            "Correct — conserved charge 120 μC spreads over 10.0 μF, yielding 12.0 V.",
            "Incorrect — connecting an uncharged capacitor draws charge from the first capacitor, lowering voltage below 20 V.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Charge Sharing Between Capacitors).",
      ),
    )
}
