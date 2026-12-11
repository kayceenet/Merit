package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 15 (Photoelectric Effect, Bohr Atom, X-Rays & Semiconductors / Logic Gates).
 */
internal object PhysicsTopic15QuantumPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Photoelectric Photon Energy, Maximum Kinetic Energy & Stopping Potential",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "Ultraviolet light of wavelength λ = 250 nm (2.50 × 10⁻⁷ m) strikes a potassium surface whose work function is Φ = 2.30 eV. Taking h = 6.63 × 10⁻³⁴ J s, c = 3.00 × 10⁸ m/s, and e = 1.60 × 10⁻¹⁹ C, calculate (a) incident photon energy in eV, (b) maximum photoelectron kinetic energy KE_max in Joules and eV, and (c) the stopping potential V_s.",
        steps =
          listOf(
            "Step 1 — (a) Compute photon energy in Joules: E = h c / λ = (6.63 × 10⁻³⁴ × 3.00 × 10⁸) / (2.50 × 10⁻⁷) = (1.989 × 10⁻²⁵) / (2.50 × 10⁻⁷) = 7.956 × 10⁻¹⁹ J.",
            "Step 2 — Convert E to eV (dividing by e = 1.60 × 10⁻¹⁹): E = 7.956 / 1.60 ≈ 4.97 eV.",
            "Step 3 — (b) Apply Einstein's equation (M1): KE_max = E − Φ = 4.97 − 2.30 = 2.67 eV. In Joules: 2.67 × 1.60 × 10⁻¹⁹ = 4.27 × 10⁻¹⁹ J.",
            "Step 4 — (c) Since e V_s = KE_max = 2.67 eV, stopping voltage V_s = 2.67 V directly!",
          ),
        finalAnswer = "(a) 4.97 eV   |   (b) 2.67 eV (4.27 × 10⁻¹⁹ J)   |   (c) V_s = 2.67 V",
        examinerTrap =
          "Mixing Joules and electron-volts directly in hf − Φ without multiplying or dividing by 1.60 × 10⁻¹⁹!",
      ),
      WorkedExample(
        title = "Bohr Atomic Transition Frequency & De Broglie Electron Wavelength",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "(a) An electron in a hydrogen-like atom jumps from excited energy level E₃ = −1.51 eV down to E₂ = −3.40 eV. Find the emitted photon's energy in Joules and its frequency f. (b) Find the De Broglie wavelength of an electron accelerated from rest through 100 V (v ≈ 5.93 × 10⁶ m/s, m_e = 9.11 × 10⁻³¹ kg, h = 6.63 × 10⁻³⁴ J s, e = 1.60 × 10⁻¹⁹ C).",
        steps =
          listOf(
            "Step 1 — (a) Energy released ΔE = E₃ − E₂ = (−1.51) − (−3.40) = +1.89 eV.",
            "Step 2 — Convert ΔE to Joules: ΔE = 1.89 × 1.60 × 10⁻¹⁹ = 3.024 × 10⁻¹⁹ J.",
            "Step 3 — Frequency f = ΔE / h = (3.024 × 10⁻¹⁹) / (6.63 × 10⁻³⁴) = 4.56 × 10¹⁴ Hz (red Balmer H-α line!).",
            "Step 4 — (b) De Broglie wavelength: λ_dB = h / (m v) = (6.63 × 10⁻³⁴) / (9.11 × 10⁻³¹ × 5.93 × 10⁶) = (6.63 × 10⁻³⁴) / (5.40 × 10⁻²⁴) = 1.23 × 10⁻¹⁰ m (= 0.123 nm).",
          ),
        finalAnswer = "(a) f = 4.56 × 10¹⁴ Hz   |   (b) λ_dB = 1.23 × 10⁻¹⁰ m",
        examinerTrap =
          "Adding negative energy levels (−1.51 + −3.40) instead of subtracting E_upper − E_lower!",
      ),
      WorkedExample(
        title = "Coolidge Hospital X-Ray Tube Cutoff Wavelength & Power Dissipation",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core)",
        problemStatement =
          "A medical X-ray tube operates at an anode potential V = 40 kV (4.0 × 10⁴ V) with a steady electron tube current of 10 mA (0.010 A). Assuming 99% of electrical input turns into heat at the tungsten target, determine (a) total electrical input power and rate of heat production in Watts, and (b) maximum X-ray frequency f_max and minimum wavelength λ_min (h = 6.63 × 10⁻³⁴ J s, c = 3.00 × 10⁸ m/s, e = 1.60 × 10⁻¹⁹ C).",
        steps =
          listOf(
            "Step 1 — (a) Input electrical power P_in = V I = 40,000 × 0.010 = 400 W. Rate of target heating = 0.99 × 400 = 396 W (hence copper cooling fins!).",
            "Step 2 — (b) Maximum kinetic energy e V converts completely into a single photon: h f_max = e V = (1.60 × 10⁻¹⁹) × (4.0 × 10⁴) = 6.40 × 10⁻¹⁵ J.",
            "Step 3 — Maximum frequency: f_max = (6.40 × 10⁻¹⁵) / (6.63 × 10⁻³⁴) = 9.65 × 10¹⁸ Hz.",
            "Step 4 — Cutoff wavelength: λ_min = c / f_max = (3.00 × 10⁸) / (9.65 × 10¹⁸) = 3.11 × 10⁻¹¹ m.",
          ),
        finalAnswer = "P_heat = 396 W  |  f_max = 9.65 × 10¹⁸ Hz  |  λ_min = 3.11 × 10⁻¹¹ m",
        examinerTrap =
          "Using filament heater voltage (6–12 V) instead of the high anode accelerating voltage (40 kV) in eV = hc/λ_min!",
      ),
      WorkedExample(
        title = "Diode Rectifier Load Current & NPN Transistor Current Gain",
        examSource = "JAMB / WAEC Synthesis Worked Problem",
        problemStatement =
          "(a) A 6.0 V DC cell is connected in series with a silicon diode (0.7 V forward drop) and a 106 Ω resistor in Forward Bias. Find the circuit current. What becomes of the current if the diode terminals are reversed? (b) An NPN silicon transistor has Base current I_B = 50 μA and current gain β = 120. Calculate its Collector current I_C and Emitter current I_E.",
        steps =
          listOf(
            "Step 1 — (a) Forward bias: effective voltage pushing current through resistor = 6.0 − 0.7 = 5.3 V.",
            "Step 2 — Forward current I = V_R / R = 5.3 / 106 = 0.050 A (= 50 mA).",
            "Step 3 — When diode terminals are reversed (Reverse Bias), the depletion layer widens and ideal reverse current drops to ZERO (0 mA)!",
            "Step 4 — (b) Convert I_B = 50 μA = 0.050 mA. Collector current I_C = β I_B = 120 × 0.050 = 6.00 mA.",
            "Step 5 — Emitter current I_E = I_B + I_C = 0.050 + 6.00 = 6.05 mA.",
          ),
        finalAnswer = "(a) 50 mA forward, 0 mA reverse   |   (b) I_C = 6.00 mA, I_E = 6.05 mA",
        examinerTrap =
          "Forgetting to subtract the 0.7 V silicon knee voltage in forward bias, or swapping I_E and I_C (I_E is always slightly larger than I_C because I_E = I_B + I_C)!",
      ),
      WorkedExample(
        title = "Cascaded Digital Logic Gate Truth Table Evaluation",
        examSource = "JAMB / WAEC Introductory Electronics Worked Problem (Mastery)",
        problemStatement =
          "In a digital security circuit, input A connects directly to an AND gate's first pin, while input B passes through a NOT gate into the AND gate's second pin to produce intermediate signal X = A · B̄. Finally, X and a master override pin C (held at C = 1) enter an OR gate to give output Y = X + C, OR compare against a second branch driving Y₂ = NOT(X) when C is absent. Construct the 4-row truth table for X = A · B̄ and Y₂ = NOT(A · B̄) across (A, B) = (0,0), (0,1), (1,0), (1,1).",
        steps =
          listOf(
            "Step 1 — Invert B first (B̄): B=0 → 1; B=1 → 0.",
            "Step 2 — Evaluate X = A AND B̄ row by row:\n  • (0,0): A=0, B̄=1 ⇒ X = 0 · 1 = 0\n  • (0,1): A=0, B̄=0 ⇒ X = 0 · 0 = 0\n  • (1,0): A=1, B̄=1 ⇒ X = 1 · 1 = 1\n  • (1,1): A=1, B̄=0 ⇒ X = 1 · 0 = 0",
            "Step 3 — Evaluate Y₂ = NOT(X) by flipping each row: (1, 1, 0, 1).",
            "Step 4 — Notice X = 1 ONLY when A = 1 AND B = 0 (classic fire/water level or unlock-without-fault condition), while Y = X + 1 = 1 always when override C = 1!",
          ),
        finalAnswer = "X (A·B̄) = (0, 0, 1, 0)  |  Y₂ = (1, 1, 0, 1)",
        examinerTrap =
          "Evaluating AND(A, B) first and inverting the result instead of inverting B BEFORE it enters the AND gate!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Light of frequency f = 9.0 × 10¹⁴ Hz strikes a clean sodium plate whose work function is Φ = 2.40 eV. Taking h = 6.60 × 10⁻³⁴ J s and e = 1.60 × 10⁻¹⁹ C, calculate (a) incident photon energy in Joules and eV, (b) maximum photoelectron kinetic energy KE_max in eV and stopping potential V_s, and (c) the threshold frequency f₀ of sodium.",
      difficulty = "WAEC Paper 2 / JAMB Standard",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1: Compute E = h f in Joules first, then divide by 1.60 × 10⁻¹⁹ to express E in eV.",
          "Hint 2: Apply KE_max = E(eV) − Φ(eV), and read V_s numerically equal to KE_max(eV).",
          "Hint 3: Convert Φ = 2.40 eV to Joules (2.40 × 1.60 × 10⁻¹⁹) before dividing by Planck's constant h to find f₀ = Φ / h.",
        ),
      expectedApproach =
        "Evaluate hf in J → convert to eV → subtract 2.40 eV → find V_s → solve f₀ = Φ(J) / h.",
      completeSolution =
        "(a) E = h f = 6.60 × 10⁻³⁴ × 9.0 × 10¹⁴ = 5.94 × 10⁻¹⁹ J. In eV: 5.94 / 1.60 = 3.71 eV.\n" +
          "(b) KE_max = 3.71 − 2.40 = 1.31 eV (= 2.10 × 10⁻¹⁹ J); therefore stopping potential V_s = 1.31 V.\n" +
          "(c) Φ in Joules = 2.40 × 1.60 × 10⁻¹⁹ = 3.84 × 10⁻¹⁹ J ⇒ Threshold frequency f₀ = Φ / h = (3.84 × 10⁻¹⁹) / (6.60 × 10⁻³⁴) = 5.82 × 10¹⁴ Hz.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Primary-Health Solar Rooftops & Photovoltaic p–n Junctions",
        industryDomain = "Renewable Energy & Optoelectronics",
        narrative =
          "Across rural Nigerian clinics, silicon solar panels capture photons exceeding Silicon's 1.1 eV band gap inside large p–n junctions, driving free electron–hole separation straight into 12 V / 24 V battery banks without any moving generator coils.",
        examConnection =
          "Links quantum photon absorption (hf > E_g) directly to p–n junction semiconductors.",
      ),
      RealLifeScenario(
        title = "Phone Chargers: Step-Down Transformer → 4-Diode Bridge → Smoothing Capacitor",
        industryDomain = "Consumer Power Electronics",
        narrative =
          "Every USB charger plugged into a 240 V Nigerian socket steps AC down, passes it through a 4-diode full-wave bridge turning negative waves positive (100 Hz ripple), filters peaks using a parallel capacitor, and locks steady 5.0 V DC with a Zener/feedback circuit.",
        examConnection =
          "Directly tested in WAEC rectification waveforms & capacitor filtering questions.",
      ),
      RealLifeScenario(
        title = "Hospital X-Ray Diagnostics & Steel Pipeline Inspection",
        industryDomain = "Medical Imaging & Non-Destructive Testing",
        narrative =
          "Radiologists at teaching hospitals raise anode voltage (60–100 kV) when imaging dense bone or fractures (increasing X-ray hardness / shorter λ_min), whereas raising filament current brightens soft-tissue radiographs without over-hardening the beam.",
        examConnection =
          "Separates X-ray hardness (anode kV) from intensity (filament current) plus λ_min = hc/(eV).",
      ),
      RealLifeScenario(
        title = "Automatic Dusk-to-Dawn Streetlights & Digital Elevator Interlocks",
        industryDomain = "Embedded Control & Automation",
        narrative =
          "Solar streetlamps along Nigerian highways pair a Light-Dependent Resistor (LDR) voltage divider with an NPN transistor switch so lamps switch ON automatically at sunset, while industrial machines use AND/NAND logic gates to prevent start-up unless every safety guard closes.",
        examConnection =
          "Tests transistor switching action and Boolean evaluation of AND, OR, NOT, NAND, NOR, XOR gates.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Shining brighter red light onto zinc will eventually accumulate enough heat to eject photoelectrons.",
        whyStudentsBelieveIt = "Classical wave energy builds continuously with brightness/intensity.",
        correctUnderstanding = "One photon hits one electron individually. If single-photon energy hf < Work Function Φ (f < f₀), even blindingly bright intensity ejects ZERO electrons!",
        avoidanceRule = "Always check f ≥ f₀ (λ ≤ λ₀) BEFORE checking intensity!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "An n-type silicon crystal has a net negative charge because it contains extra free electrons.",
        whyStudentsBelieveIt = "Students hear 'n for negative' and ignore nuclear charges inside the added donor atoms.",
        correctUnderstanding = "Adding Group V Phosphorus brings an extra proton in the nucleus matching every donated 5th electron—both n-type and p-type bars stay 100% electrically NEUTRAL.",
        avoidanceRule = "'n' and 'p' name ONLY the majority mobile carriers, never net bar charge!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Increasing X-ray tube filament current produces more penetrating ('harder') X-rays.",
        whyStudentsBelieveIt = "Students assume higher tube power always yields stronger, deeper X-rays.",
        correctUnderstanding = "Filament current heats the cathode to control electron COUNT (X-ray Intensity); ONLY anode accelerating voltage (kV) controls electron impact energy and X-ray HARDNESS (λ_min = hc/eV).",
        avoidanceRule = "Filament = Quantity (Intensity); Anode Voltage = Quality (Hardness).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "An XOR gate behaves identically to an OR gate whenever both inputs A and B equal 1.",
        whyStudentsBelieveIt = "Students confuse 'at least one input HIGH' (inclusive OR) with 'exclusively one input HIGH' (XOR).",
        correctUnderstanding = "Standard OR outputs 1 for (1, 1), whereas Exclusive-OR (XOR, A ⊕ B) outputs 1 ONLY when inputs differ and outputs 0 when A = 1 and B = 1.",
        avoidanceRule = "Check row (1, 1): OR → 1, XOR → 0, NAND → 0, AND → 1!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Clinic X-Ray Safety, Charger Rectifier & Digital Interlock Verification",
      format = "Biomedical & Electronics Audit Report",
      nigerianScenario =
        "You are verifying three engineering modules for a district clinic: a 50 kV X-ray unit, a 5 V bridge-rectifier backup charger, and a two-sensor generator transfer logic interlock.",
      stages =
        listOf(
          "Determine minimum X-ray wavelength λ_min at 50 kV and identify filament vs anode adjustments.",
          "Specify full-wave bridge ripple frequency, smoothing capacitor connection, and Zener biasing.",
          "Verify BJT transistor current conservation and evaluate an emergency NAND/NOT gate interlock.",
        ),
      rubricCriteria =
        listOf(
          "Computes λ_min = hc/(eV) cleanly in metres and distinguishes intensity vs hardness.",
          "Explains 50 Hz → 100 Hz ripple doubling, parallel smoothing capacitor, and reverse-biased Zener.",
          "Solves I_E = I_B + I_C accurately and traces cascaded binary inputs without error.",
        ),
      modelResponse =
        "At 50 kV, λ_min = (6.63×10⁻³⁴ × 3×10⁸)/(1.6×10⁻¹⁹ × 50,000) = 2.49×10⁻¹¹ m (hardness raised by kV). The 4-diode bridge doubles 50 Hz ripple to 100 Hz, smoothed by a parallel capacitor and stabilized by a reverse-biased Zener diode.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_15_1",
            criterionTitle = "Radiology X-Ray Anode Cutoff Check",
            prompt = "A diagnostic X-ray unit runs at 50 kV anode voltage. To make the X-ray beam MORE PENETRATING (harder) for dense femur imaging without raising exposure blur, which adjustment is needed and what is λ_min (h = 6.63×10⁻³⁴ J s, c = 3×10⁸ m/s, e = 1.60×10⁻¹⁹ C)?",
            options = listOf(
              "Increase anode accelerating voltage above 50 kV; λ_min = 2.49 × 10⁻¹¹ m at 50 kV",
              "Increase filament heating current; λ_min = 2.49 × 10⁻¹¹ m at 50 kV",
              "Increase anode accelerating voltage; λ_min = 2.49 × 10⁻⁹ m at 50 kV",
              "Switch filament to reverse bias; λ_min = 6.63 × 10⁻¹¹ m at 50 kV",
            ),
            correctIndex = 0,
            feedback = "Higher anode kV boosts electron kinetic energy eV = hc/λ_min to harden X-rays; at 50 kV, λ_min = 2.49 × 10⁻¹¹ m.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_15_2",
            criterionTitle = "50 Hz Full-Wave Charger Rectifier Audit",
            prompt = "Inside a 50 Hz AC-to-DC medical monitor power supply, which diode rectifier stage produces a 100 Hz pulsating output, and how are the smoothing capacitor and Zener regulator wired?",
            options = listOf(
              "4-diode full-wave bridge; capacitor IN PARALLEL with load; Zener diode REVERSE-biased",
              "Single diode half-wave; capacitor IN SERIES with load; Zener diode FORWARD-biased",
              "4-diode full-wave bridge; capacitor IN SERIES with load; Zener diode FORWARD-biased",
              "Two diodes in reverse bias; capacitor in parallel; LED as stabilizer",
            ),
            correctIndex = 0,
            feedback = "A 4-diode bridge doubles 50 Hz to 100 Hz ripple; a parallel capacitor bridges troughs and a reverse-biased Zener clamps steady DC.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_15_3",
            criterionTitle = "Digital Transfer Switch Interlock Verification",
            prompt = "A clinic generator controller has Mains-Live A = 1 and Inverter-Ready B = 0. Input A enters a NOT gate while B enters a 2-input NOR gate alongside Ā. What is the NOT output Ā and final NOR output Y?",
            options = listOf(
              "Ā = 0 and final NOR output Y = 1",
              "Ā = 0 and final NOR output Y = 0",
              "Ā = 1 and final NOR output Y = 0",
              "Ā = 1 and final NOR output Y = 1",
            ),
            correctIndex = 0,
            feedback = "A = 1 becomes Ā = 0 after NOT; then NOR receives (0, 0) and outputs Y = NOT(0 + 0) = 1 cleanly!",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "hf = Φ + KE_max = Φ + eV_s; ΔE = E_u − E_l = hc/λ; eV_tube = hc/λ_min; λ_dB = h/mv; I_E = I_B + I_C; NAND = NOT(A·B).",
      symbolLegend =
        listOf(
          "1 eV = 1.60 × 10⁻¹⁹ J",
          "f₀ = Φ / h (KE_max vs f x-int.)",
          "n-type: Group V (P, As → e⁻)",
          "p-type: Group III (B, In → holes)",
          "Si knee ≈ 0.7 V; Bridge f_out = 2f",
          "β = I_C / I_B; I_E = I_B + I_C",
          "AND: 0,0,0,1 | NAND: 1,1,1,0",
          "NOR: 1,0,0,0 | XOR: 0,1,1,0",
        ),
      commonTraps =
        listOf(
          "Thinking higher brightness raises KE_max (it ONLY raises current above f₀!).",
          "Calling n-type or p-type crystals negatively/positively charged overall (strictly neutral!).",
          "Confusing X-ray Filament Current (Intensity) with Anode Voltage (Hardness/λ_min).",
          "Mixing XOR (0 at 1,1) with OR (1 at 1,1), or forgetting 0.7 V silicon diode knee.",
        ),
      memoryAid = "Photon Frequency = Kinetic Energy; Brightness = Count. Group V gives Electrons (n); Group III leaves Holes (p)!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_15_1",
        topic = "Photoelectric Laws",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Photoelectric Effect",
        question = "Monochromatic blue light above a metal's threshold frequency f₀ ejects electrons with stopping potential V_s. If the light intensity is TRIPLED without changing wavelength, what happens to photoelectric current and V_s?",
        options = listOf(
          "Both photoelectric current and V_s triple",
          "Photoelectric current triples, while V_s remains constant",
          "Photoelectric current stays constant, while V_s triples",
          "Emission stops completely due to photon crowding",
        ),
        correctIndex = 1,
        hint = "Intensity changes how MANY photons strike per second; single-photon energy hf depends ONLY on wavelength/frequency!",
        stepByStepSolution =
          "Tripling intensity delivers 3× more photons per second, tripling emitted electrons per second (photocurrent). Because frequency f and hf are unchanged, KE_max = hf − Φ and stopping potential V_s stay strictly constant.",
        optionExplanations =
          listOf(
            "Incorrect — V_s depends on frequency f, never intensity.",
            "Correct — triple photon rate triples photocurrent while leaving single-photon energy hf and V_s constant.",
            "Incorrect — reverses the roles of intensity and frequency.",
            "Incorrect — higher intensity above threshold boosts rather than halts emission.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_2",
        topic = "Photoelectric Calculation",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Photoelectric Equation",
        question = "Photons of energy 5.4 eV fall on a cesium surface of work function 2.1 eV. Calculate the stopping potential V_s and express maximum photoelectron kinetic energy in Joules (e = 1.60 × 10⁻¹⁹ C).",
        options = listOf(
          "V_s = 3.3 V and KE_max = 5.28 × 10⁻¹⁹ J",
          "V_s = 7.5 V and KE_max = 1.20 × 10⁻¹⁸ J",
          "V_s = 3.3 V and KE_max = 3.30 × 10⁻¹⁹ J",
          "V_s = 2.1 V and KE_max = 3.36 × 10⁻¹⁹ J",
        ),
        correctIndex = 0,
        hint = "Find KE_max = E − Φ in eV first, read V_s directly, then multiply eV by 1.60 × 10⁻¹⁹!",
        stepByStepSolution =
          "KE_max = hf − Φ = 5.4 − 2.1 = 3.3 eV ⇒ Stopping potential V_s = 3.3 V.\n" +
            "Convert KE_max to Joules: 3.3 × 1.60 × 10⁻¹⁹ = 5.28 × 10⁻¹⁹ J.",
        waecMarkingScheme = "M1: KE_max = 5.4 − 2.1 = 3.3 eV ⇒ V_s = 3.3 V; A1: 5.28 × 10⁻¹⁹ J.",
        optionExplanations =
          listOf(
            "Correct — KE_max = 3.3 eV gives V_s = 3.3 V and 3.3 × 1.60 × 10⁻¹⁹ = 5.28 × 10⁻¹⁹ J.",
            "Incorrect — adds 5.4 + 2.1 instead of subtracting work function Φ.",
            "Incorrect — fails to multiply 3.3 eV by 1.60 × 10⁻¹⁹ when converting to Joules.",
            "Incorrect — uses work function Φ directly instead of excess kinetic energy.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_3",
        topic = "Bohr Transitions & Spectra",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Atomic Spectra",
        question = "An electron in an excited atom makes a downward transition from E₃ = −1.5 eV to E₁ = −13.6 eV, emitting a photon. Calculate the photon energy in Joules and state how many total distinct emission lines exist among n = 1, 2, 3, 4.",
        options = listOf(
          "1.94 × 10⁻¹⁸ J; 4 lines",
          "1.94 × 10⁻¹⁸ J; 6 lines",
          "2.42 × 10⁻¹⁸ J; 6 lines",
          "1.21 × 10⁻¹⁸ J; 8 lines",
        ),
        correctIndex = 1,
        hint = "ΔE = (−1.5) − (−13.6) = 12.1 eV (multiply by 1.60 × 10⁻¹⁹); total lines for n levels = n(n − 1) / 2!",
        stepByStepSolution =
          "ΔE = (−1.5) − (−13.6) = 12.1 eV = 12.1 × 1.60 × 10⁻¹⁹ = 1.936 × 10⁻¹⁸ ≈ 1.94 × 10⁻¹⁸ J.\n" +
            "Among 4 levels (n = 4): distinct downward pairs = n(n − 1)/2 = 4(3)/2 = 6 spectral lines.",
        optionExplanations =
          listOf(
            "Incorrect — ΔE is right, but n = 4 allows 4×3/2 = 6 transitions rather than 4.",
            "Correct — 12.1 × 1.60 × 10⁻¹⁹ = 1.94 × 10⁻¹⁸ J and 4(3)/2 = 6 distinct lines.",
            "Incorrect — adds magnitudes 13.6 + 1.5 = 15.1 eV instead of subtracting.",
            "Incorrect — uses inaccurate eV value and wrong transition count.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_4",
        topic = "X-Rays & Target Controls",
        examType = "WAEC",
        year = 2019,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V X-Ray Tube",
        question = "In a Coolidge X-ray tube, which parameter controls the PENETRATING POWER (hardness) of the emitted X-rays, and why is the tungsten target mounted on a thick oil- or water-cooled copper anode?",
        options = listOf(
          "Filament current; tungsten melts below 200 °C so copper supports it mechanically",
          "Anode accelerating high voltage (kV); over 99% of electron kinetic energy turns into target heat",
          "Target thickness; copper converts soft X-rays into cathode rays",
          "Tube air pressure; water absorbs harmful gamma photons",
        ),
        correctIndex = 1,
        hint = "Anode kV determines maximum photon energy hf_max = eV; almost all electron stopping energy heats the target!",
        stepByStepSolution =
          "Raising the anode accelerating potential V increases maximum electron energy eV = hc/λ_min, shrinking λ_min and boosting X-ray hardness/penetration. Over 99% of incident electron energy dissipates as heat in the tungsten target, so high-conductivity water-cooled copper removes heat rapidly.",
        waecMarkingScheme = "B1: Anode accelerating voltage; B1: ~99% energy becomes heat so copper removes it.",
        optionExplanations =
          listOf(
            "Incorrect — filament current controls intensity (quantity), and tungsten melts above 3,400 °C.",
            "Correct — anode kV controls hardness (λ_min), and copper cooling dissipates the ~99% heat waste.",
            "Incorrect — copper conducts heat away rather than converting radiation types.",
            "Incorrect — Coolidge tubes are highly evacuated.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_5",
        topic = "De Broglie & Thermionic CRO",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Wave-Particle Duality",
        question = "A proton and an alpha particle (⁴₂He, roughly 4× proton mass) move at the SAME speed v. What is the ratio λ_proton / λ_alpha of their De Broglie wavelengths?",
        options = listOf("1 : 4", "4 : 1", "2 : 1", "1 : 1"),
        correctIndex = 1,
        hint = "Use λ = h / (m v): at identical speed v, wavelength λ is INVERSELY proportional to mass m!",
        stepByStepSolution =
          "Since λ = h / (m v) and speed v is equal, λ_p / λ_α = m_α / m_p = 4 / 1 = 4 : 1.",
        optionExplanations =
          listOf(
            "Incorrect — writes ratio m_p / m_α directly instead of inverting λ ∝ 1/m.",
            "Correct — lighter proton (¼ alpha mass) at equal speed has 4× longer De Broglie wavelength (4 : 1).",
            "Incorrect — takes unnecessary square root (no equal kinetic-energy constraint was given).",
            "Incorrect — identical speeds give unequal wavelengths when masses differ.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_6",
        topic = "Semiconductor Doping",
        examType = "JAMB",
        year = 2018,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 31 Semiconductor Doping",
        question = "To produce a P-TYPE extrinsic semiconductor from pure Germanium (Group IV), a manufacturer adds trace impurities from Group III (such as Boron or Indium). What are its majority carriers, and what happens to a pure semiconductor's resistance when warmed?",
        options = listOf(
          "Majority carriers are electrons; resistance rises when warmed",
          "Majority carriers are positive holes; resistance drops when warmed",
          "Majority carriers are positive holes; resistance rises when warmed",
          "Equal electrons and holes; net bar charge turns positive",
        ),
        correctIndex = 1,
        hint = "Trivalent Group III atoms have 3 valence electrons, leaving an electron vacancy (Hole); semiconductors have a NEGATIVE temperature coefficient!",
        stepByStepSolution =
          "Group III acceptors create electron-deficiency holes as majority carriers (p-type). Raising temperature breaks more covalent bonds, multiplying electron–hole pairs so semiconductor resistance DROPS sharply.",
        optionExplanations =
          listOf(
            "Incorrect — electrons are majority in Group V n-type silicon, and rising resistance is metallic behaviour.",
            "Correct — Group III doping gives p-type majority holes, and warming lowers semiconductor resistance.",
            "Incorrect — semiconductors drop (not rise) in resistance as temperature climbs.",
            "Incorrect — doped semiconductors remain neutral overall and p-type holes outnumber electrons.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_7",
        topic = "p-n Diode & Rectification",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Rectification",
        question = "A 50 Hz AC mains voltage is fed through a 4-diode full-wave bridge rectifier into a 500 Ω resistor. What are the output ripple frequency and the effect of placing a large electrolytic capacitor in parallel across the 500 Ω load?",
        options = listOf(
          "50 Hz; parallel capacitor turns output to zero",
          "100 Hz; parallel capacitor smooths pulsating DC ripples cleanly",
          "100 Hz; parallel capacitor doubles peak AC negative swings",
          "25 Hz; parallel capacitor converts DC back into sine AC",
        ),
        correctIndex = 1,
        hint = "A full-wave bridge flips negative halves upright, producing 2 positive humps per cycle!",
        stepByStepSolution =
          "Full-wave rectification folds negative half-cycles upward so two positive peaks occur per 50 Hz period, doubling ripple frequency to 100 Hz. Wiring a capacitor in parallel stores charge at crests and feeds the load during dips, flattening DC ripple.",
        waecMarkingScheme = "B1: Output frequency = 100 Hz; B1: Parallel capacitor reduces/smooths ripple.",
        optionExplanations =
          listOf(
            "Incorrect — 50 Hz is half-wave output, and a parallel filter capacitor stabilizes rather than zeros DC.",
            "Correct — full-wave bridge outputs 100 Hz pulses which a parallel capacitor smooths toward steady DC.",
            "Incorrect — rectifiers eliminate negative swings cleanly.",
            "Incorrect — rectification doubles frequency rather than halving it.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_8",
        topic = "Photoelectric Graph Analysis",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.PHOTOELECTRIC_THRESHOLD_GRAPH,
        sourceBasis = "Original WAEC WASSCE-style graphical practice aligned to KE_max vs Frequency",
        question = "Use the plotted photoelectric graph for Metal A showing threshold frequency f₀ = 5.0 × 10¹⁴ Hz and KE_max = 2.07 eV at f = 10.0 × 10¹⁴ Hz. What is Metal A's work function Φ, and how would a second Metal B with higher work function compare on this same grid?",
        options = listOf(
          "Φ = 2.07 eV; Metal B line is parallel (same slope h) shifted RIGHT to a higher f₀",
          "Φ = 4.14 eV; Metal B line has a steeper slope because Φ is larger",
          "Φ = 2.07 eV; Metal B line passes through the origin (0, 0) with steeper slope",
          "Φ = 1.04 eV; Metal B line shifts UPWARD above Metal A",
        ),
        correctIndex = 0,
        hint = "At f = 2 f₀ = 10.0 × 10¹⁴ Hz, notice KE_max = h(2f₀) − h f₀ = h f₀ = Φ! And every line follows y = h x − Φ with identical universal slope h!",
        stepByStepSolution =
          "From KE_max = h f − Φ: since f = 10.0 × 10¹⁴ Hz = 2 f₀ gives KE_max = 2.07 eV, we have h(2 f₀) − h f₀ = h f₀ = Φ = 2.07 eV!\n" +
            "Because slope = Planck's constant h is universal for all metals, Metal B (higher Φ) gives a strictly PARALLEL straight line shifted right (larger x-intercept f₀ and lower y-intercept −Φ).",
        waecMarkingScheme = "M1: Read f₀ = 5.0×10¹⁴ Hz ⇒ Φ = 2.07 eV; A1: Parallel line shifted right (same slope h).",
        optionExplanations =
          listOf(
            "Correct — at 2 f₀, KE_max equals Φ = 2.07 eV, and every metal plots with universal slope h shifted to its own f₀.",
            "Incorrect — slope h is universal so another metal NEVER has a steeper slope!",
            "Incorrect — non-zero work function means threshold f₀ > 0 so the line never starts at (0, 0).",
            "Incorrect — higher work function shifts the x-intercept right (and y-intercept further negative), never upward.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_9",
        topic = "BJT Transistors",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 31 Transistors",
        question = "An NPN silicon transistor in Common-Emitter active amplification conducts Collector current I_C = 7.20 mA when Base current I_B = 60 μA (0.060 mA). Calculate current gain β and Emitter current I_E.",
        options = listOf(
          "β = 120 and I_E = 7.14 mA",
          "β = 120 and I_E = 7.26 mA",
          "β = 12 and I_E = 7.26 mA",
          "β = 0.0083 and I_E = 7.20 mA",
        ),
        correctIndex = 1,
        hint = "Keep units aligned in mA (60 μA = 0.060 mA): β = I_C / I_B and I_E = I_B + I_C!",
        stepByStepSolution =
          "Convert I_B = 60 μA = 0.060 mA.\n" +
            "Current gain β = I_C / I_B = 7.20 / 0.060 = 120.\n" +
            "Emitter current I_E = I_B + I_C = 0.060 + 7.20 = 7.26 mA.",
        optionExplanations =
          listOf(
            "Incorrect — subtracts I_C − I_B rather than adding I_E = I_B + I_C.",
            "Correct — β = 7.20 / 0.060 = 120 and I_E = 7.20 + 0.060 = 7.26 mA.",
            "Incorrect — drops a factor of 10 converting 60 μA to mA.",
            "Incorrect — computes reciprocal I_B / I_C instead of collector-to-base gain β.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_10",
        topic = "Digital Logic Gates",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 31 Digital Logic Gates",
        question = "What single output is produced when inputs (A = 1, B = 1) are applied separately to (i) a NAND gate, (ii) a NOR gate, and (iii) an XOR gate?",
        options = listOf(
          "(i) 0, (ii) 0, (iii) 0",
          "(i) 1, (ii) 0, (iii) 1",
          "(i) 0, (ii) 1, (iii) 0",
          "(i) 1, (ii) 1, (iii) 1",
        ),
        correctIndex = 0,
        hint = "Recall: AND(1,1)=1 ⇒ NAND=0; OR(1,1)=1 ⇒ NOR=0; XOR outputs 1 ONLY when inputs DIFFER!",
        stepByStepSolution =
          "(i) NAND(1, 1) = NOT(1 · 1) = NOT(1) = 0.\n" +
            "(ii) NOR(1, 1) = NOT(1 + 1) = NOT(1) = 0.\n" +
            "(iii) XOR(1, 1) = 0 (since A and B are identical rather than opposite).",
        optionExplanations =
          listOf(
            "Correct — for inputs (1, 1), NAND = 0, NOR = 0, and XOR = 0!",
            "Incorrect — applies AND/OR values without inversion or confuses XOR with OR.",
            "Incorrect — NOR(1, 1) equals 0 rather than 1.",
            "Incorrect — treats all three gates as active high at (1, 1).",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_11",
        topic = "Cascaded Logic Circuits",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Analysis",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Combinational Logic Gates",
        question = "Two binary inputs A = 0 and B = 1 enter a digital network: A passes through a NOT gate, and the inverted output Ā feeds alongside B into a 2-input NAND gate to yield output Y. Which pair gives Ā and final output Y?",
        options = listOf(
          "Ā = 1 and Y = 1",
          "Ā = 1 and Y = 0",
          "Ā = 0 and Y = 1",
          "Ā = 0 and Y = 0",
        ),
        correctIndex = 1,
        hint = "Invert A = 0 first to get Ā = 1; then evaluate NAND(Ā, B) = NOT(1 · 1)!",
        stepByStepSolution =
          "Step 1: NOT(A = 0) gives Ā = 1.\n" +
            "Step 2: NAND receives pins (Ā = 1, B = 1) ⇒ AND(1, 1) = 1 ⇒ inverted output Y = 0.",
        waecMarkingScheme = "M1: Ā = 1 correctly derived; A1: NAND(1, 1) = 0.",
        optionExplanations =
          listOf(
            "Incorrect — stops at AND(1, 1) = 1 without applying the NAND inversion bubble!",
            "Correct — Ā = 1, then NAND(1, 1) = 0.",
            "Incorrect — NOT(0) must invert to 1, not remain 0.",
            "Incorrect — evaluates both NOT and NAND wrongly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_15_12",
        topic = "Quantum & Electronics Synthesis",
        examType = "NECO",
        year = 2021,
        cognitiveLevel = "Analysis",
        sourceBasis = "Original NECO SSCE-style synthesis linking X-Ray Cutoff & Rectifier Hardware",
        question = "A medical technician wishes to double the maximum frequency f_max of X-rays emitted from a tube while keeping a backup 5 V controller steady. Which change doubles f_max, and which single pair of components converts an AND gate or builds a NOT gate alone?",
        options = listOf(
          "Double anode accelerating voltage V; wiring both inputs of a NAND gate together creates a NOT gate",
          "Double filament heater current; wiring both inputs of an AND gate together creates a NOT gate",
          "Double tube current; an OR gate with inputs tied creates a NOT gate",
          "Halve anode accelerating voltage V; a Zener diode creates an AND gate",
        ),
        correctIndex = 0,
        hint = "In h f_max = e V, frequency scales linearly with anode voltage V; check NAND(A, A) = NOT(A · A) = Ā!",
        stepByStepSolution =
          "Since f_max = (e / h) V, doubling anode accelerating voltage V directly doubles f_max (raising hardness). In digital logic, tying both inputs of a Universal NAND gate to A produces NOT(A · A) = Ā (a NOT inverter!).",
        optionExplanations =
          listOf(
            "Correct — doubling anode kV doubles f_max = eV/h, and tying both inputs of a universal NAND gate builds NOT.",
            "Incorrect — filament current controls intensity (never f_max), and AND(A, A) gives A rather than Ā.",
            "Incorrect — OR(A, A) gives A without inverting.",
            "Incorrect — halving anode voltage halves f_max, and a Zener diode is a single-device voltage regulator.",
          ),
      ),
    )
}
