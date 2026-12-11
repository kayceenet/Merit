package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 14 (Magnetism, Electromagnetic Induction, Transformers & A.C. Circuits).
 */
internal object PhysicsTopic14EmAcPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Earth's Magnetic Field Components, Dip Angle & Lorentz Force",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "(a) At a geomagnetic station, Earth's horizontal flux density is B_H = 3.0 × 10⁻⁵ T and vertical component is B_V = 4.0 × 10⁻⁵ T downward. Calculate total Earth flux density B_E and dip angle δ (tan⁻¹(1.333) ≈ 53.1°). (b) A 0.50 m copper rod carrying 6.0 A sits at 30° to a uniform 0.40 T horizontal field. Find the magnetic force acting on the rod.",
        steps =
          listOf(
            "Step 1 — (a) Combine orthogonal field components by Pythagoras (M1): B_E = √(B_H² + B_V²) = √(3.0² + 4.0²) × 10⁻⁵ = 5.0 × 10⁻⁵ T.",
            "Step 2 — Dip angle δ from the horizontal: tan δ = B_V / B_H = 4.0 / 3.0 = 1.333 ⇒ δ = 53.1° below the horizontal.",
            "Step 3 — (b) Force on a current-carrying wire: F = B I L sin θ = 0.40 × 6.0 × 0.50 × sin(30°) = 0.40 × 6.0 × 0.50 × 0.50 = 0.60 N (direction given by Fleming's Left-Hand Rule).",
          ),
        finalAnswer = "(a) B_E = 5.0 × 10⁻⁵ T, δ = 53.1°   |   (b) F = 0.60 N",
        examinerTrap =
          "Inverting tan δ as B_H / B_V instead of B_V / B_H, or using cos 30° rather than sin 30° in F = BIL sin θ!",
      ),
      WorkedExample(
        title = "Faraday Electromagnetic Induction & Aircraft Wing Motional EMF",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "(a) A 500-turn flat coil experiences a uniform decrease in magnetic flux per turn from 0.040 Wb to 0.010 Wb in 0.050 s. Calculate the magnitude of induced EMF. (b) An aircraft of metal wingspan L = 30 m flies horizontally at 200 m/s across a region where Earth's vertical magnetic field component is B_V = 4.0 × 10⁻⁵ T. Find the EMF induced across its wingtips.",
        steps =
          listOf(
            "Step 1 — (a) Change in flux per turn: ΔΦ = 0.040 − 0.010 = 0.030 Wb.",
            "Step 2 — Faraday's law for N = 500 turns (M1): E = N ΔΦ / Δt = 500 × (0.030 / 0.050) = 500 × 0.60 = 300 V.",
            "Step 3 — (b) Wingtips sweep across vertical flux lines perpendicularly (θ = 90°, sin 90° = 1): E_wing = B_V L v = (4.0 × 10⁻⁵) × 30 × 200 = 0.24 V.",
          ),
        finalAnswer = "(a) E = 300 V   |   (b) E_wing = 0.24 V",
        examinerTrap =
          "Forgetting to multiply ΔΦ/Δt by coil turns N = 500, or dividing by 0.05 incorrectly!",
      ),
      WorkedExample(
        title = "Non-Ideal Transformer Efficiency (80%) & Primary Current",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core)",
        problemStatement =
          "A transformer connected to 240 V AC mains has 1,200 primary turns and steps down to feed a 12 V, 48 W floodlight at 80% efficiency. Determine (a) the number of secondary turns N_s, (b) the secondary output current I_s, and (c) the primary input current I_p.",
        steps =
          listOf(
            "Step 1 — (a) Ideal EMF ratio equals turns ratio: N_s / N_p = V_s / V_p ⇒ N_s = 1,200 × (12 / 240) = 60 turns.",
            "Step 2 — (b) Load current in secondary: I_s = P_out / V_s = 48 / 12 = 4.0 A.",
            "Step 3 — (c) Account for efficiency η = 80% = 0.80 BEFORE finding I_p (M1): P_in = P_out / η = 48 / 0.80 = 60 W.",
            "Step 4 — Primary current (A1): I_p = P_in / V_p = 60 / 240 = 0.25 A (Note: 4.0 × 12/240 = 0.20 A would be wrong because η ≠ 100%!).",
          ),
        finalAnswer = "N_s = 60 turns  |  I_s = 4.0 A  |  I_p = 0.25 A",
        examinerTrap =
          "Using ideal current ratio I_p / I_s = N_s / N_p when efficiency is 80%: real transformer losses increase primary current from 0.20 A to 0.25 A!",
      ),
      WorkedExample(
        title = "Series R–L–C AC Circuit: Reactance, Impedance, Voltages & True Power",
        examSource = "JAMB / WAEC Paper 2 Synthesis Worked Problem",
        problemStatement =
          "A resistor R = 30 Ω, inductor L = (0.50 / π) H, and capacitor C = (1,000 / π) μF are wired in series across a 200 V rms, 50 Hz AC mains supply. Calculate (a) inductive reactance X_L and capacitive reactance X_C, (b) total impedance Z, (c) rms current I and peak current I₀, (d) individual component voltages V_R, V_L, V_C, and (e) power factor cos φ and true power P.",
        steps =
          listOf(
            "Step 1 — (a) Angular frequency factor 2π f = 2π(50) = 100π rad/s. X_L = 2π f L = 100π × (0.50 / π) = 50 Ω. C = (1,000 / π) × 10⁻⁶ = 10⁻³ / π F ⇒ X_C = 1 / (100π × 10⁻³/π) = 1 / 0.10 = 10 Ω.",
            "Step 2 — (b) Net reactance = X_L − X_C = 50 − 10 = 40 Ω. Impedance Z = √(R² + (X_L − X_C)²) = √(30² + 40²) = 50 Ω.",
            "Step 3 — (c) I_rms = V_rms / Z = 200 / 50 = 4.0 A; Peak current I₀ = √2 I_rms = 4.0√2 ≈ 5.66 A.",
            "Step 4 — (d) V_R = 4.0 × 30 = 120 V; V_L = 4.0 × 50 = 200 V; V_C = 4.0 × 10 = 40 V (Phasor check: √(120² + (200 − 40)²) = √(120² + 160²) = 200 V ✓!).",
            "Step 5 — (e) Power factor cos φ = R / Z = 30 / 50 = 0.60; True power P = I² R = 4.0² × 30 = 480 W (Apparent = 200 × 4.0 = 800 VA).",
          ),
        finalAnswer = "X_L = 50 Ω, X_C = 10 Ω  |  Z = 50 Ω, I = 4.0 A  |  cos φ = 0.60, P = 480 W",
        examinerTrap =
          "Adding R + X_L + X_C arithmetically (90 Ω) or forgetting μF = 10⁻⁶ F when computing X_C!",
      ),
      WorkedExample(
        title = "RLC Resonance Frequency, Radio Tuning Scaling & Voltage Magnification",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Mastery)",
        problemStatement =
          "A radio tuning circuit has R = 15 Ω, L = (1.0 / π) H, and variable capacitor C tuned to (1.0 / π) μF across an induced 30 V rms carrier signal. Calculate (a) its resonant frequency f₀, (b) current at resonance and voltage across the capacitor at resonance, and (c) the new resonant frequency if C is increased fourfold to (4.0 / π) μF.",
        steps =
          listOf(
            "Step 1 — (a) Convert C = (1.0 / π) × 10⁻⁶ F. Compute LC = (1/π) × (10⁻⁶/π) = 10⁻⁶ / π², so √(LC) = 10⁻³ / π.",
            "Step 2 — Resonant frequency (M1): f₀ = 1 / (2π √(LC)) = 1 / [2π × (10⁻³/π)] = 1 / (2 × 10⁻³) = 500 Hz.",
            "Step 3 — (b) At resonance X_L = X_C, so Z_min = R = 15 Ω ⇒ I_max = V / R = 30 / 15 = 2.0 A. At 500 Hz, X_C = 1 / (2π × 500 × 10⁻⁶/π) = 1,000 Ω ⇒ V_C = I_max X_C = 2.0 × 1,000 = 2,000 V (exceeding supply 30 V by Q!).",
            "Step 4 — (c) Since f₀ ∝ 1 / √C, multiplying C by 4 cuts f₀ by √4 = 2 ⇒ f₀' = 500 / 2 = 250 Hz.",
          ),
        finalAnswer = "(a) f₀ = 500 Hz   |   (b) I_max = 2.0 A, V_C = 2,000 V   |   (c) f₀' = 250 Hz",
        examinerTrap =
          "Thinking R appears in f₀ = 1/(2π√LC) or forgetting the square root when C changes by 4×!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "Nigeria's Kainji hydro plant transmits P = 66 MW (6.6 × 10⁷ W) of electrical power over transmission cables of total resistance R_line = 5.0 Ω to an urban substation. Calculate (a) the line current and cable power lost as heat if transmitted at 33 kV (33,000 V), (b) the line current and cable power lost when stepped up tenfold to 330 kV (330,000 V), and (c) explain why the substation step-down transformers require laminated soft-iron cores.",
      difficulty = "WAEC Paper 2 / JAMB Grid Standard",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1: Compute line current from I = P / V carefully converting MW to Watts (6.6 × 10⁷ W) and kV to Volts.",
          "Hint 2: Cable resistive heat waste depends on line current squared: P_loss = I² R_line (do NOT use V²/R_line!).",
          "Hint 3: Stepping voltage up 10× lowers line current 10×, cutting heat loss by 10² = 100×; connect laminated core to eddy currents and soft iron to hysteresis loss.",
        ),
      expectedApproach =
        "Evaluate I and P_loss = I² R_line at 33 kV vs 330 kV, verify 100× drop in lost power, and cite both core design reasons.",
      completeSolution =
        "(a) At 33,000 V: I₁ = (6.6 × 10⁷) / 33,000 = 2,000 A. Cable heat loss P_loss1 = 2,000² × 5.0 = 20,000,000 W = 20.0 MW (~30.3% wasted as heat!).\n" +
          "(b) At 330,000 V: I₂ = (6.6 × 10⁷) / 330,000 = 200 A. Cable heat loss P_loss2 = 200² × 5.0 = 200,000 W = 0.20 MW (only 0.30% lost — a 100-fold reduction!).\n" +
          "(c) Substation transformers use thinly laminated iron sheets separated by insulating varnish to break up swirling eddy-current loops, and soft silicon-iron for its narrow hysteresis loop (easy domain reversal).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Kainji–Shiroro–Egbin 330 kV National Grid & Substation Transformers",
        industryDomain = "High-Voltage Power Engineering",
        narrative =
          "Transmission Company of Nigeria (TCN) power leaves Shiroro and Kainji hydroelectric dams through step-up transformers to 330 kV overland towers before stepping down to 132 kV, 33 kV, 11 kV, and 240 V street transformers—laminated in oil-cooled soft iron tanks.",
        examConnection =
          "Tests P_loss = (P/V)² R_line, laminated core (eddy currents), soft iron (hysteresis), thick windings (I²R copper), and why transformers require 50 Hz AC.",
      ),
      RealLifeScenario(
        title = "Tuning Lagos & Kano FM Radio Stations by Variable RLC Resonance",
        industryDomain = "Telecommunications & Consumer Electronics",
        narrative =
          "Rotating a radio tuner dial shifts plates of an air dielectric capacitor C inside an RLC circuit until f₀ = 1/(2π√LC) locks onto a single FM station's frequency (e.g., 95.1 MHz or 99.3 MHz), boosting desired signal voltage sharply while rejecting adjacent bands.",
        examConnection =
          "Directly tests X_L = X_C at resonance, Z_min = R, and inverse square-root scaling f₀ ∝ 1/√(LC).",
      ),
      RealLifeScenario(
        title = "Abuja & Lagos Compass Navigation Near the Magnetic Equator",
        industryDomain = "Geophysics & Aviation Navigation",
        narrative =
          "Because Nigeria sits close to Earth's magnetic equator (around 5°–13° N), survey compasses stay almost flat with very small angle of dip δ (~−5° to +10°) and large horizontal field B_H compared with high-latitude European airports where needles tilt steeply.",
        examConnection =
          "Reinforces B_H = B_E cos δ, B_V = B_E sin δ, tan δ = B_V / B_H, and declination vs geographic North.",
      ),
      RealLifeScenario(
        title = "Solar Inverter Transformers vs Phone Charger Bridge Circuits",
        industryDomain = "Backup Power & Microelectronics",
        narrative =
          "A 12 V or 24 V solar battery CANNOT drive a step-up transformer directly because steady DC creates zero changing magnetic flux. Pure-sine-wave inverters first chop 12 V DC into 50 Hz AC pulses using MOSFET switches before the transformer steps up to 240 V rms (~339 V peak)!",
        examConnection =
          "Exposes the classic DC-on-transformer misconception and distinguishes V_rms (240 V) from peak V₀ (339 V).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Transformers can step up steady 12 V car-battery DC into 240 V cleanly using V_s/V_p = N_s/N_p.",
        whyStudentsBelieveIt = "Students memorize V_s / V_p = N_s / N_p without checking Faraday's condition E = −N ΔΦ/Δt.",
        correctUnderstanding = "Steady DC creates constant core flux (ΔΦ/Δt = 0) after switch-on, so ZERO continuous EMF is induced in the secondary coil; furthermore, low copper DC resistance overheats the primary!",
        avoidanceRule = "Always check power source type first: steady DC → 0 V steady transformer output!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In a series R–L–C AC circuit, total impedance equals R + X_L + X_C and source voltage equals V_R + V_L + V_C.",
        whyStudentsBelieveIt = "Series DC resistors add arithmetically (R₁ + R₂), tempting identical addition in AC.",
        correctUnderstanding = "V_L leads I by +90° and V_C lags I by −90° (pointing 180° opposite each other and 90° from V_R), so they combine strictly by vector Pythagoras: Z = √(R² + (X_L − X_C)²) and V = √(V_R² + (V_L − V_C)²).",
        avoidanceRule = "Subtract |X_L − X_C| first, then take Pythagoras √(R² + (X_L − X_C)²).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Attraction proves an iron bar is a permanent magnet; laminated cores stop hysteresis loss.",
        whyStudentsBelieveIt = "Magnets attract iron nails strongly, and students swap the two main iron-core fixes.",
        correctUnderstanding = "An unmagnetised iron bar also attracts by temporary induction—ONLY REPULSION proves polarity. Core LAMINATION breaks up EDDY CURRENTS; choosing SOFT IRON reduces HYSTERESIS loss.",
        avoidanceRule = "Test = Repulsion. Lamination = Eddy currents. Soft iron = Hysteresis.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Even when transformer efficiency is 80%, secondary-to-primary current satisfies I_s / I_p = N_p / N_s.",
        whyStudentsBelieveIt = "Textbooks print V_s/V_p = N_s/N_p = I_p/I_s side-by-side under the ideal 100% assumption.",
        correctUnderstanding = "Voltage ratio V_s/V_p = N_s/N_p holds closely in real iron-core transformers, whereas current ratio requires power balance: η = (I_s V_s)/(I_p V_p), so real I_p is higher than ideal!",
        avoidanceRule = "Whenever efficiency η < 100%, find P_in = P_out / η before solving I_p = P_in / V_p.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Substation Step-Up Grid, Core Loss & FM RLC Tuner Verification Audit",
      format = "Power & RF Engineering Verification Report",
      nigerianScenario =
        "You are assisting a power-and-communications engineer auditing a new rural micro-hydro line (transmitting 22 MW along 10 Ω overhead cables) and tuning an emergency 500 Hz beacon receiver.",
      stages =
        listOf(
          "Compare cable heat loss I²R when transmitting 22 MW at 22 kV versus stepping up to 220 kV.",
          "Specify exact transformer core remedies for Eddy current heating and Hysteresis losses in the substation bank.",
          "Calculate series RLC impedance, power factor, and resonant capacitor shift for the receiver circuit.",
        ),
      rubricCriteria =
        listOf(
          "Computes line currents 1,000 A vs 100 A and proves 100× drop in I²R cable loss from 10 MW to 100 kW.",
          "Matches laminated insulated sheets strictly to Eddy currents and soft silicon-iron to Hysteresis.",
          "Applies Pythagorean Z = √(R² + (X_L − X_C)²) and inverse square-root f₀ ∝ 1/√(LC) accurately.",
        ),
      modelResponse =
        "At 22 kV, I = 22×10⁶ / 22,000 = 1,000 A causing I²R = 10 MW (45% waste!). Stepping up 10× to 220 kV drops I = 100 A and heat loss to 0.10 MW (0.45%). Substations use laminated insulated soft-iron cores to curb Eddy and Hysteresis losses.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_14_1",
            criterionTitle = "330 kV National Grid I²R Scaling",
            prompt = "A rural micro-hydro station transmits 22 MW through cables of total resistance 10 Ω. How much heat power P_loss is lost in the cables at 220 kV compared with transmitting at 22 kV?",
            options = listOf(
              "100 kW at 220 kV vs 10,000 kW (10 MW) at 22 kV — a 100-fold reduction",
              "1,000 kW at 220 kV vs 10,000 kW at 22 kV — a 10-fold reduction",
              "10,000 kW at 220 kV vs 100 kW at 22 kV because higher V heats wires more",
              "Zero kW at both voltages because AC flows back and forth with zero average",
            ),
            correctIndex = 0,
            feedback = "At 22 kV, I = 1,000 A gives 10 MW lost; stepping up 10× to 220 kV cuts I to 100 A, reducing I²R 100× down to 100 kW.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_14_2",
            criterionTitle = "Substation Transformer Efficiency & Core Design",
            prompt = "An 80%-efficient substation transformer receives 240 V mains and delivers 24 V at 10 A to an emergency heater bank. Why is its core laminated with thin varnished soft-iron sheets, and what steady primary current I_p does it draw?",
            options = listOf(
              "Laminations stop Eddy currents, soft iron cuts Hysteresis, and I_p = 1.25 A",
              "Laminations stop Hysteresis, soft iron cuts copper I²R, and I_p = 1.00 A",
              "Laminations block DC leakage, and I_p = 0.80 A",
              "Laminations boost voltage turns ratio, and I_p = 10.0 A",
            ),
            correctIndex = 0,
            feedback = "P_out = 24 × 10 = 240 W ⇒ P_in = 240 / 0.80 = 300 W ⇒ I_p = 300 / 240 = 1.25 A; laminations target Eddy currents while soft iron cuts Hysteresis.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_14_3",
            criterionTitle = "Beacon Receiver RLC Tuning Check",
            prompt = "In a beacon receiver with R = 12 Ω, X_L = 45 Ω, and X_C = 29 Ω across 40 V rms, what are total impedance Z, true power dissipated, and how must capacitance C change to double resonant frequency f₀?",
            options = listOf(
              "Z = 20 Ω, P = 48 W; reduce C to ¼ of its value",
              "Z = 86 Ω, P = 18.6 W; double C",
              "Z = 20 Ω, P = 80 W; quadruple C",
              "Z = 16 Ω, P = 100 W; halve C",
            ),
            correctIndex = 0,
            feedback = "Z = √(12² + (45−29)²) = √(144 + 256) = 20 Ω; I = 40/20 = 2.0 A ⇒ P = I²R = 4 × 12 = 48 W; doubling f₀ = 1/(2π√LC) requires C → C/4.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Earth dip tan δ = B_V/B_H; Force F = BIL sin θ & Bqv; Faraday E = −N ΔΦ/Δt; Transformer Vs/Vp = Ns/Np; Impedance Z = √(R² + (X_L − X_C)²); Resonance f₀ = 1/(2π√LC).",
      symbolLegend =
        listOf(
          "tan δ = B_V / B_H",
          "F = B I L sin θ",
          "r = m v / (q B)",
          "E = −N ΔΦ/Δt = Blv",
          "η = (I_s V_s)/(I_p V_p)",
          "V_rms = V₀ / √2",
          "X_L = 2πfL, X_C = 1/(2πfC)",
          "cos φ = R / Z; P = I²R",
        ),
      commonTraps =
        listOf(
          "Feeding steady DC to a transformer gives ZERO steady output.",
          "Assuming I_s/I_p = N_p/N_s when efficiency η < 100% (find P_in = P_out / η first!).",
          "Adding R + X_L + X_C directly instead of Z = √(R² + (X_L − X_C)²).",
          "Mixing Fleming Left Hand (Motor) with Right Hand (Generator), or Lamination (Eddy) with Soft Iron (Hysteresis).",
        ),
      memoryAid = "ELI the ICEman: L puts EMF before I; C puts I before EMF. At Resonance, X_L = X_C, Z = R min, Current MAX, cos φ = 1!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_14_1",
        topic = "Magnetism & Polarity Tests",
        examType = "JAMB",
        year = 2019,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 27 Magnet Polarity & Demagnetisation",
        question = "Which observation conclusively proves that an unknown metal bar is a permanent magnet, and which method best demagnetises a steel bar magnet?",
        options = listOf(
          "Attracting iron filings; placing it inside a steady DC coil",
          "Repelling one pole of a suspended compass needle; slowly withdrawing it from an AC solenoid aligned East–West",
          "Attracting both poles of a compass needle equally; hammering it while facing North–South",
          "Floating horizontally in water; attaching soft-iron keepers across its poles",
        ),
        correctIndex = 1,
        hint = "An unmagnetised iron bar also attracts either pole by induction; only REPULSION proves permanent poles! Steady DC magnetises, whereas alternating AC scrambles domains.",
        stepByStepSolution =
          "Repulsion occurs ONLY between like permanent poles, making it the sole conclusive test of magnetisation. Slowly withdrawing the bar from a coil carrying Alternating Current (AC) oriented East–West continuously reverses and shrinks domain alignment down to zero.",
        optionExplanations =
          listOf(
            "Incorrect — unmagnetised soft iron also attracts iron filings via induction, and steady DC magnetises steel further.",
            "Correct — repulsion proves permanent polarity, and AC solenoid withdrawal aligned East–West demagnetises steel cleanly.",
            "Incorrect — attracting both poles proves the rod is unmagnetised iron; North–South hammering magnetises along Earth's field.",
            "Incorrect — soft-iron keepers preserve magnetic strength rather than destroying it.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_2",
        topic = "Earth's Magnetic Field & Neutral Points",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. IV Earth Magnetism",
        question = "At a location where the angle of dip is 60°, Earth's horizontal magnetic component B_H is 2.0 × 10⁻⁵ T. Calculate Earth's total resultant magnetic flux density B_E at that spot (cos 60° = 0.50).",
        options = listOf(
          "1.0 × 10⁻⁵ T",
          "2.3 × 10⁻⁵ T",
          "4.0 × 10⁻⁵ T",
          "3.5 × 10⁻⁵ T",
        ),
        correctIndex = 2,
        hint = "Use B_H = B_E cos δ ⇒ B_E = B_H / cos 60°!",
        stepByStepSolution =
          "Since horizontal component B_H = B_E cos δ:\n" +
            "B_E = B_H / cos 60° = (2.0 × 10⁻⁵) / 0.50 = 4.0 × 10⁻⁵ T.",
        waecMarkingScheme = "M1: B_H = B_E cos 60° stated; A1: B_E = 4.0 × 10⁻⁵ T.",
        optionExplanations =
          listOf(
            "Incorrect — multiplies B_H × cos 60° instead of dividing B_H / cos 60°.",
            "Incorrect — divides by cos 30° (0.866) instead of cos 60° (0.50).",
            "Correct — B_E = (2.0 × 10⁻⁵) / cos 60° = 4.0 × 10⁻⁵ T.",
            "Incorrect — finds vertical component B_V = B_H tan 60° = 3.46 × 10⁻⁵ T instead of total resultant B_E.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_3",
        topic = "Magnetic Force on Current & Charges",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 27 Lorentz Force",
        question = "A 0.60 m straight wire carrying 5.0 A lies at 30° to a uniform 0.50 T magnetic field. Later, an electron enters the same field parallel to the flux lines. Find the force on the wire and on the electron respectively (sin 30° = 0.50).",
        options = listOf(
          "0.75 N on wire; 0 N on electron",
          "1.50 N on wire; 0 N on electron",
          "0.75 N on wire; circular deflection on electron",
          "1.30 N on wire; accelerated linearly on electron",
        ),
        correctIndex = 0,
        hint = "Apply F = B I L sin 30° for the wire, and check θ = 0° for F = B q v sin 0° when the electron travels PARALLEL to B!",
        stepByStepSolution =
          "Wire force F = B I L sin 30° = 0.50 × 5.0 × 0.60 × 0.50 = 0.75 N. Because the electron enters strictly PARALLEL to the magnetic field lines (θ = 0°), sin 0° = 0 ⇒ magnetic force F = Bqv sin 0° = 0 N.",
        optionExplanations =
          listOf(
            "Correct — F_wire = 0.50 × 5.0 × 0.60 × 0.50 = 0.75 N, and parallel motion (θ = 0°) gives zero magnetic force.",
            "Incorrect — omits sin 30° on the tilted wire.",
            "Incorrect — circular deflection occurs ONLY when v has a component perpendicular to B, never when parallel.",
            "Incorrect — uses cos 30° on the wire and assumes B accelerates parallel charges.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_4",
        topic = "Faraday & Lenz Induction",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. IV Electromagnetic Induction",
        question = "A 250-turn square coil of side 0.20 m is placed perpendicular to a uniform 0.80 T magnetic field and pulled completely out of the field in 0.40 s. Calculate the average induced EMF across the coil.",
        options = listOf("0.08 V", "8.0 V", "20 V", "40 V"),
        correctIndex = 2,
        hint = "Find coil area A = 0.20² = 0.040 m², initial flux Φ = B × A, and apply E = N ΔΦ / Δt!",
        stepByStepSolution =
          "Area A = 0.20 × 0.20 = 0.040 m².\n" +
            "Initial flux Φ₁ = B A = 0.80 × 0.040 = 0.032 Wb (ΔΦ = 0.032 Wb).\n" +
            "Average induced EMF: E = N ΔΦ / Δt = 250 × (0.032 / 0.40) = 250 × 0.080 = 20 V.",
        waecMarkingScheme = "M1: A = 0.040 m² and Φ = 0.032 Wb; M1: E = NΔΦ/Δt; A1: 20 V.",
        optionExplanations =
          listOf(
            "Incorrect — calculates ΔΦ/Δt for 1 turn only without multiplying by N = 250 turns.",
            "Incorrect — multiplies or leaves factor 0.20 instead of squaring side length A = 0.20².",
            "Correct — A = 0.04 m² ⇒ Φ = 0.032 Wb ⇒ E = 250 × 0.032 / 0.40 = 20 V.",
            "Incorrect — doubles the result (uses side length directly rather than squared area ÷ 0.40).",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_5",
        topic = "Transformers & DC Blocking",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 28 Transformers",
        question = "An 80%-efficient transformer steps down 240 V AC to 24 V to power a 24 V, 96 W heating element. If an operator later replaces the 240 V AC input with a steady 240 V DC bank, what are (i) the original AC primary current and (ii) the steady DC secondary voltage?",
        options = listOf(
          "(i) 0.40 A and (ii) 24 V",
          "(i) 0.50 A and (ii) 0 V",
          "(i) 0.50 A and (ii) 24 V",
          "(i) 4.0 A and (ii) 0 V",
        ),
        correctIndex = 1,
        hint = "Use P_in = P_out / 0.80 to find original AC I_p = P_in / 240; remember steady DC creates zero changing flux!",
        stepByStepSolution =
          "(i) P_in = 96 / 0.80 = 120 W ⇒ original AC primary current I_p = 120 / 240 = 0.50 A.\n" +
            "(ii) Steady DC keeps core magnetic flux constant (ΔΦ/Δt = 0), so zero steady voltage (0 V) is induced in the secondary.",
        optionExplanations =
          listOf(
            "Incorrect — ignores 80% efficiency (96/240 = 0.40 A) and falsely assumes steady DC transforms.",
            "Correct — P_in = 96 / 0.80 = 120 W gives I_p = 0.50 A on AC, while steady DC induces 0 V.",
            "Incorrect — correctly finds I_p = 0.50 A, then misses that steady DC fails Faraday induction.",
            "Incorrect — confuses secondary current I_s = 96/24 = 4.0 A with primary current I_p.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_6",
        topic = "Transformer Core Losses & Grid",
        examType = "WAEC",
        year = 2018,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. IV Power Transmission & Transformers",
        question = "A 50 MW power plant upgrades its overland 8 Ω transmission line from 50 kV to 250 kV. How do cable power losses change, and why are substation transformer cores made from thin insulated soft-iron strips?",
        options = listOf(
          "Heat loss drops by a factor of 25; thin insulated sheets suppress eddy currents while soft iron minimizes hysteresis loss",
          "Heat loss drops by a factor of 5; laminations stop hysteresis while soft iron eliminates copper resistance",
          "Heat loss rises by a factor of 25; laminations cool the windings via oil convection",
          "Heat loss stays constant because 50 MW power cannot be reduced; laminations prevent AC flux leakage",
        ),
        correctIndex = 0,
        hint = "P_loss = (P / V)² R: increasing V by 5× decreases I by 5×, so I²R drops by 5² = 25×!",
        stepByStepSolution =
          "At same transmitted power P = IV, increasing V 5× reduces line current I by 5×, slashing I²R line loss by 5² = 25×. Inside transformers, insulated laminations restrict circulating eddy current loops and soft iron reduces domain-flipping hysteresis heat.",
        waecMarkingScheme = "B1: Loss reduces by 5² = 25×; B1: Lamination curbs eddy currents & soft iron cuts hysteresis.",
        optionExplanations =
          listOf(
            "Correct — 5× voltage cuts current 5× (I²R drops 25×); laminations cut eddy currents and soft iron cuts hysteresis.",
            "Incorrect — forgets squaring current in I²R (5× instead of 25×) and reverses core material functions.",
            "Incorrect — higher transmission voltage reduces rather than increases cable I²R heating.",
            "Incorrect — stepping up voltage dramatically cuts transmission cable heat waste.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_7",
        topic = "AC Waveforms & Pure Reactances",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 29 A.C. Circuits",
        question = "An alternating current is described by I = 5√2 sin(100π t) amperes and drives a pure inductor L = (0.40 / π) H. Calculate the RMS current I_rms, frequency f, and inductive reactance X_L.",
        options = listOf(
          "I_rms = 7.07 A, f = 50 Hz, X_L = 40 Ω",
          "I_rms = 5.0 A, f = 50 Hz, X_L = 40 Ω",
          "I_rms = 5.0 A, f = 100 Hz, X_L = 80 Ω",
          "I_rms = 5.0 A, f = 50 Hz, X_L = 0.025 Ω",
        ),
        correctIndex = 1,
        hint = "I_rms = I₀ / √2; ω = 2π f = 100π; X_L = 2π f L!",
        stepByStepSolution =
          "I_rms = (5√2) / √2 = 5.0 A. From ω = 2πf = 100π ⇒ f = 50 Hz. Inductive reactance X_L = ω L = 100π × (0.40 / π) = 40 Ω.",
        optionExplanations =
          listOf(
            "Incorrect — prints peak amplitude I₀ = 5√2 = 7.07 A instead of I_rms = 5.0 A.",
            "Correct — I_rms = 5.0 A, f = 50 Hz, and X_L = 100π × (0.40/π) = 40 Ω.",
            "Incorrect — misreads ω = 100π as f = 100 Hz, doubling both f and X_L.",
            "Incorrect — computes reciprocal 1 / X_L instead of 2πfL.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_8",
        topic = "Series RLC Circuit Diagram",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Application",
        diagramSpec = QuestionDiagramSpec.RLC_SERIES_AC_CIRCUIT,
        sourceBasis = "Original WAEC WASSCE-style schematic practice aligned to Sec. IV Series RLC AC Circuits",
        question = "Refer to the series R–L–C schematic across 200 V rms (50 Hz) mains with R = 30 Ω, X_L = 50 Ω, and X_C = 10 Ω. Calculate total impedance Z, circuit current I_rms, and true power dissipated P.",
        options = listOf(
          "Z = 90 Ω, I_rms = 2.22 A, P = 444 W",
          "Z = 50 Ω, I_rms = 4.0 A, P = 800 W",
          "Z = 50 Ω, I_rms = 4.0 A, P = 480 W",
          "Z = 40 Ω, I_rms = 5.0 A, P = 750 W",
        ),
        correctIndex = 2,
        hint = "Subtract |X_L − X_C| = 50 − 10 = 40 Ω first; then Z = √(30² + 40²), I = 200 / Z, and True Power P = I² R (not V I!).",
        stepByStepSolution =
          "Net reactance = X_L − X_C = 50 − 10 = 40 Ω.\n" +
            "Impedance Z = √(30² + 40²) = √2,500 = 50 Ω.\n" +
            "RMS current I = V_rms / Z = 200 / 50 = 4.0 A.\n" +
            "True Power (dissipated in R only): P = I² R = 4.0² × 30 = 480 W (check: V I cos φ = 200 × 4 × 0.6 = 480 W).",
        waecMarkingScheme = "M1: Z = √(30² + (50−10)²) = 50 Ω; M1: I = 4.0 A; A1: P = 480 W.",
        optionExplanations =
          listOf(
            "Incorrect — sums R + X_L + X_C arithmetically as 90 Ω instead of vector Pythagoras.",
            "Incorrect — computes Apparent Power V I = 200 × 4 = 800 VA instead of True Power P = I²R = 480 W.",
            "Correct — Z = 50 Ω, I_rms = 4.0 A, and real power P = 4² × 30 = 480 W.",
            "Incorrect — forgets R = 30 Ω inside Z (takes net reactance 40 Ω alone as Z).",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_9",
        topic = "RLC Resonance & Tuning",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 29 Electrical Resonance",
        question = "A series RLC radio circuit contains L = (1.0 / π) H, C = (25 / π) μF, and R = 25 Ω across a 100 V rms signal. Find its resonant frequency f₀, and identify the power factor cos φ at resonance.",
        options = listOf(
          "f₀ = 50 Hz and cos φ = 0.0",
          "f₀ = 100 Hz and cos φ = 1.0",
          "f₀ = 100 Hz and cos φ = 0.50",
          "f₀ = 200 Hz and cos φ = 1.0",
        ),
        correctIndex = 1,
        hint = "Use f₀ = 1 / (2 π √(L C)) with C = (25/π) × 10⁻⁶ F; at resonance X_L = X_C so Z = R and cos φ = R / Z!",
        stepByStepSolution =
          "LC = (1/π) × (25 × 10⁻⁶ / π) = 25 × 10⁻⁶ / π² ⇒ √(LC) = 5 × 10⁻³ / π.\n" +
            "f₀ = 1 / [2π × (5 × 10⁻³ / π)] = 1 / 0.010 = 100 Hz. At resonance Z = R, so power factor cos φ = R / Z = 1.0.",
        optionExplanations =
          listOf(
            "Incorrect — drops factor of 2 in 2π√LC and confuses zero reactance with zero power factor.",
            "Correct — f₀ = 100 Hz and at resonance V and I are in phase giving cos φ = R/R = 1.0.",
            "Incorrect — cos φ equals 1.0 strictly at series resonance regardless of R = 25 Ω.",
            "Incorrect — doubles the resonant frequency erroneously.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_10",
        topic = "Phasor Meter Voltages & Phase Angle",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Analysis",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. IV AC Phasor Diagrams",
        question = "In a series R–L–C AC circuit fed by a 100 V rms supply, AC voltmeters read 60 V across the resistor R and 120 V across the inductor L. What must the voltmeter across capacitor C read (given X_L > X_C)?",
        options = listOf("40 V", "80 V", "20 V", "180 V"),
        correctIndex = 0,
        hint = "Apply the voltage phasor equation V_rms² = V_R² + (V_L − V_C)²! With V_rms = 100 V and V_R = 60 V, find (V_L − V_C) first!",
        stepByStepSolution =
          "From V_s² = V_R² + (V_L − V_C)²:\n" +
            "(100)² = (60)² + (120 − V_C)² ⇒ 10,000 − 3,600 = (120 − V_C)² ⇒ 6,400 = (120 − V_C)².\n" +
            "Taking positive root (since X_L > X_C): 120 − V_C = 80 V ⇒ V_C = 120 − 80 = 40 V.",
        waecMarkingScheme = "M1: V² = V_R² + (V_L − V_C)² ⇒ |V_L − V_C| = 80 V; A1: V_C = 40 V.",
        optionExplanations =
          listOf(
            "Correct — net reactive drop |V_L − V_C| = √(100² − 60²) = 80 V ⇒ 120 − V_C = 80 ⇒ V_C = 40 V.",
            "Incorrect — reports the net reactive voltage (V_L − V_C) = 80 V rather than solving for V_C itself!",
            "Incorrect — solves 100 + 60 − 120 or similar arithmetic error without Pythagoras.",
            "Incorrect — sums 60 + 120 = 180 V arithmetically.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_11",
        topic = "Cyclotron Path & Generator Structure",
        examType = "NECO",
        year = 2021,
        cognitiveLevel = "Analysis",
        sourceBasis = "Original NECO SSCE-style practice aligned to Magnetic Circular Motion & Dynamos",
        question = "What structural pair distinguishes an A.C. alternator from a D.C. generator, and how does doubling the speed v of a proton moving perpendicularly in a uniform magnetic field affect its circular path radius r?",
        options = listOf(
          "AC uses two slip rings while DC uses one split-ring commutator; circular radius r doubles",
          "AC uses one split-ring commutator while DC uses two slip rings; circular radius r halves",
          "Both use two slip rings; circular radius r quadruples because energy scales with v²",
          "AC uses soft-iron commutators while DC uses capacitors; circular radius r stays constant",
        ),
        correctIndex = 0,
        hint = "Slip rings preserve alternating coil polarity while a split-ring reverses every half-turn; radius satisfies B q v = m v² / r ⇒ r = m v / (q B)!",
        stepByStepSolution =
          "An AC alternator employs two continuous slip rings; a DC dynamo replaces them with a single split-ring commutator that reverses external leads every half revolution. Equating Lorentz and centripetal force gives r = m v / (q B), so doubling v directly doubles radius r.",
        optionExplanations =
          listOf(
            "Correct — slip rings output AC, split-ring commutator outputs DC, and r = mv/(qB) ∝ v doubles when v doubles.",
            "Incorrect — swaps AC vs DC commutators and inverts r ∝ v proportionality.",
            "Incorrect — ignores split-ring commutator and uses r ∝ v² wrongly.",
            "Incorrect — invents non-existent commutator hardware and ignores v scaling in r = mv/(qB).",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_14_12",
        topic = "EM Synthesis: Frequency & Reactance Shift",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Analysis",
        sourceBasis = "Original JAMB UTME-style synthesis combining AC Reactance & Resonance",
        question = "A lamp is wired in series with an inductor L across an AC source of frequency f, and separately a second lamp is wired in series with capacitor C. If supply frequency f is TRIPLED at fixed rms voltage, which lamp grows dimmer and by what factor does resonant frequency f₀ = 1/(2π√LC) change if BOTH L and C are halved?",
        options = listOf(
          "Capacitor lamp dims; f₀ halves",
          "Inductor lamp dims (X_L triples); f₀ doubles",
          "Both lamps brighten; f₀ doubles",
          "Inductor lamp dims; f₀ stays unchanged",
        ),
        correctIndex = 1,
        hint = "X_L = 2πfL rises when f rises (blocking I), whereas X_C = 1/(2πfC) falls! And halving BOTH L and C gives √(½ × ½) = ½ in the denominator of f₀!",
        stepByStepSolution =
          "Tripling f triples X_L = 2πfL, raising inductive impedance and dimming the inductor's lamp (while lowering X_C brightens the capacitor lamp). In f₀ = 1 / (2π√(L C)), replacing L → L/2 and C → C/2 multiplies denominator √(LC) by √(1/4) = 1/2, which DOUBLES f₀!",
        optionExplanations =
          listOf(
            "Incorrect — higher f lowers X_C (capacitor lamp brightens!), and halving both L and C increases f₀.",
            "Correct — higher f increases X_L = 2πfL so inductor lamp dims, and √(½·½) = ½ doubles f₀.",
            "Incorrect — inductor lamp dims because X_L opposes high-frequency current.",
            "Incorrect — halving both L and C doubles f₀ instead of cancelling out.",
          ),
      ),
    )
}
