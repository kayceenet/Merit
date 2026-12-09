package com.example.data.curriculum

/**
 * Progressively challenging worked examples, guided practice, Nigerian/industry context,
 * misconception diagnostics, cheat sheet, applied QC project, and 12 original exam-style
 * Mastery Quiz items (each with per-option right/wrong rationales) for [PhysicsTopic01Units].
 */
object PhysicsTopic01UnitsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Compound Unit Conversions: Speed & Rectangular Block Density",
        examSource = "JAMB / WAEC-Style Worked Problem (Foundation)",
        problemStatement =
          "(a) Convert 72 km/h to m/s. (b) A steel block measuring 4.0 cm × 2.5 cm × 2.0 cm has mass 156 g. Calculate its density in (i) g/cm³ and (ii) kg/m³.",
        steps =
          listOf(
            "Step 1 (Speed — M1): Replace 1 km with 1000 m and 1 h with 3600 s: 72 km/h = (72 × 1000 m) / 3600 s = 72 / 3.6 = 20 m/s.",
            "Step 2 (Volume in cm³ — M1): V = l × b × h = 4.0 × 2.5 × 2.0 = 20.0 cm³.",
            "Step 3 (Density in g/cm³ — A1): ρ = m / V = 156 g / 20.0 cm³ = 7.8 g/cm³.",
            "Step 4 (Density in kg/m³ — M1/A1): Method A: multiply by 1000 → 7.8 × 1000 = 7800 kg/m³. Method B (direct SI): m = 0.156 kg, V = 20.0 × 10⁻⁶ m³ = 2.0 × 10⁻⁵ m³ → ρ = 0.156 / (2.0 × 10⁻⁵) = 7800 kg/m³.",
          ),
        finalAnswer = "(a) 20 m/s   |   (b)(i) 7.8 g/cm³   (ii) 7.8 × 10³ kg/m³",
        examinerTrap =
          "Dividing 20 cm³ by 100 instead of 10⁶ gives the wrong volume in m³! Always cube the linear conversion (1 cm³ = 10⁻⁶ m³).",
      ),
      WorkedExample(
        title = "Vernier Caliper Reading with Negative Zero Error",
        examSource = "JAMB UTME-Style Worked Problem (Practical)",
        problemStatement =
          "When the jaws of a vernier caliper (least count 0.01 cm) are closed, it shows a negative zero error of −0.03 cm. When gripping a brass cylinder, the zero of the vernier scale lies just past 3.4 cm on the main scale, and the 7th vernier division coincides with a main-scale mark. Determine the true diameter.",
        steps =
          listOf(
            "Step 1 (Main Scale Reading): MSR = 3.4 cm (mark immediately to the left of the vernier zero).",
            "Step 2 (Vernier Scale Contribution): VSR = 7 × 0.01 cm = 0.07 cm.",
            "Step 3 (Observed Reading): Observed = 3.4 + 0.07 = 3.47 cm.",
            "Step 4 (Signed Zero-Error Correction): True = Observed − (Signed Zero Error) = 3.47 − (−0.03) = 3.47 + 0.03 = 3.50 cm.",
          ),
        finalAnswer = "3.50 cm (recorded to 2 decimal places)",
        examinerTrap =
          "Do not write '3.5 cm' in WAEC Paper 3—a vernier caliper resolves to 0.01 cm, so keep the trailing zero (3.50 cm). Also never subtract 0.03 blindly!",
      ),
      WorkedExample(
        title = "Micrometer Screw Gauge with Half-mm Mark & Positive Zero Error",
        examSource = "WAEC WASSCE-Style Worked Problem (Practical)",
        problemStatement =
          "A micrometer screw gauge has pitch 0.5 mm, 50 circular thimble divisions, and a positive zero error of +0.04 mm. While measuring a bolt shaft, the 4 mm mark and one half-millimetre mark past it are visible on the sleeve, and the 28th thimble division aligns with the datum line. Calculate the true shaft diameter in (a) mm and (b) SI metres.",
        steps =
          listOf(
            "Step 1 (Least Count — B1): LC = Pitch / Divisions = 0.5 mm / 50 = 0.01 mm.",
            "Step 2 (Sleeve Reading — B1): 4 mm + visible half-mark = 4.5 mm.",
            "Step 3 (Observed Reading — M1): Observed = 4.5 + (28 × 0.01) = 4.5 + 0.28 = 4.78 mm.",
            "Step 4 (Subtract Positive Zero Error — M1/A1): True = 4.78 − (+0.04) = 4.74 mm.",
            "Step 5 (SI Conversion — A1): 4.74 mm = 4.74 × 10⁻³ m (or 0.00474 m).",
          ),
        finalAnswer = "(a) 4.74 mm   |   (b) 4.74 × 10⁻³ m",
        examinerTrap =
          "Missing the half-millimetre graduation yields 4.24 mm instead of 4.74 mm—off by a full 0.50 mm!",
      ),
      WorkedExample(
        title = "Dimensions of Universal Gravitational Constant G & Homogeneity Check",
        examSource = "WAEC Paper 2-Style Worked Problem (Theory)",
        problemStatement =
          "(a) Using Newton's law of gravitation F = G m₁ m₂ / r², deduce the dimensional formula and SI base unit of G. (b) Verify whether s = ut + ½at² is dimensionally homogeneous.",
        steps =
          listOf(
            "Step 1 (Rearrange for G — M1): G = F r² / (m₁ m₂).",
            "Step 2 (Substitute Base Dimensions — M1): [F] = M L T⁻², [r²] = L², [m₁ m₂] = M².",
            "Step 3 (Simplify Indices — A1): [G] = (M L T⁻² · L²) / M² = M¹⁻² L¹⁺² T⁻² = M⁻¹ L³ T⁻².",
            "Step 4 (SI Base Unit — A1): m³·kg⁻¹·s⁻² (equivalently N·m²·kg⁻²).",
            "Step 5 (Homogeneity Check — M1/A1): LHS: [s] = L. RHS term 1: [ut] = (L T⁻¹)(T) = L. RHS term 2: [½at²] = (1)(L T⁻²)(T²) = L. All three terms share dimension L → equation is dimensionally homogeneous.",
          ),
        finalAnswer = "(a) [G] = M⁻¹ L³ T⁻²; unit m³·kg⁻¹·s⁻²   |   (b) Homogeneous (every term is [L])",
        examinerTrap =
          "Never add L + L = 2L when checking dimensions! Each additive term is evaluated separately and compared to LHS.",
      ),
      WorkedExample(
        title = "Deriving Pendulum Period Formula & Propagating Density Uncertainty",
        examSource = "WAEC / JAMB Higher-Order Synthesis Problem",
        problemStatement =
          "(a) Suppose the period T of a simple pendulum depends on length l and acceleration due to gravity g as T = k lˣ gʸ (k dimensionless). Use dimensions to find x and y. (b) A cylinder's density is found from ρ = m / (π r² h). If % errors in m, r, and h are 2.0%, 1.5%, and 1.0%, calculate the maximum % error in ρ.",
        steps =
          listOf(
            "Step 1 (Set up dimensional equation — M1): [T] = [l]ˣ [g]ʸ ⇒ M⁰ L⁰ T¹ = Lˣ (L T⁻²)ʸ = Lˣ⁺ʸ T⁻²ʸ.",
            "Step 2 (Equate Time exponents — M1): 1 = −2y ⇒ y = −½.",
            "Step 3 (Equate Length exponents — M1/A1): x + y = 0 ⇒ x = −y = +½. Hence T = k l^(1/2) g^(−1/2) = k √(l / g).",
            "Step 4 (Propagate % Uncertainty — M1): Drop constant π. Every exponent contributes positively: %Δρ = %Δm + 2(%Δr) + %Δh.",
            "Step 5 (Evaluate — A1): %Δρ = 2.0% + 2(1.5%) + 1.0% = 2.0% + 3.0% + 1.0% = 6.0%.",
          ),
        finalAnswer = "(a) x = +½, y = −½ → T = k√(l/g)   |   (b) Maximum % error in ρ = 6.0%",
        examinerTrap =
          "Subtracting 2(1.5%) + 1.0% because r² and h sit in the denominator is wrong—uncertainties ALWAYS ADD for worst-case bounds!",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A student closes a micrometer screw gauge completely and observes that the circular zero mark lies 4 divisions below the datum line (positive zero error of +0.04 mm). She then clamps a copper wire gently with the ratchet stop: the sleeve reads 2.5 mm and thimble division 18 aligns with the datum line. Find the true wire diameter in (a) mm and (b) SI metres in standard form.",
      difficulty = "JAMB / WAEC Synthesis Level",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1 (Observed Reading): Compute Observed = Sleeve Reading + (Thimble Division × 0.01 mm). Remember the 2.5 mm already includes the half-millimetre mark.",
          "Hint 2 (Zero-Error Correction): Apply True = Observed − (Signed Zero Error). Since the error is +0.04 mm, subtract 0.04 mm.",
          "Hint 3 (SI Standard Form): Convert mm to m by multiplying by 10⁻³ (dividing by 1000).",
        ),
      expectedApproach =
        "Observed reading → subtract signed zero error (+0.04 mm) → convert mm to SI metres using 1 mm = 10⁻³ m.",
      completeSolution =
        "(a) Observed = 2.5 mm + (18 × 0.01 mm) = 2.68 mm. True diameter = 2.68 − (+0.04) = 2.64 mm. (b) In SI metres: 2.64 × 10⁻³ m (or 0.00264 m). Note how the 0.01 mm uncertainty is roughly ±0.4% of 2.64 mm—far better than a metre rule (±38%!).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "SON Calibration & Cable-Gauge Safety in Nigerian Manufacturing",
        industryDomain = "Electrical Engineering & Standards",
        narrative =
          "Electrical cable plants in Ikeja, Nnewi, and Onitsha check every copper conductor batch with micrometer screw gauges. Since wire resistance R = ρL / (πd²/4) varies inversely with diameter squared (d²), even a 0.08 mm undersized conductor raises heat dissipation (I²R), melts PVC insulation, and triggers building fires. The Standards Organisation of Nigeria (SON) also enforces calibrated mass and volume seals on market scales and petrol dispensers.",
        examConnection =
          "Connects micrometer least count (0.01 mm), percentage error amplification in d² (2× error), and why coherent SI base standards protect consumers.",
      ),
      RealLifeScenario(
        title = "Machining Engine Pistons to 0.01 mm Tolerance",
        industryDomain = "Automotive Engineering",
        narrative =
          "Inside a four-stroke petrol engine, aluminium pistons expand when combustion temperatures soar. Mechanics use external micrometers for piston skirts and internal bore gauges/vernier inside jaws for cylinder sleeves so the oil clearance stays around 0.03–0.05 mm—too tight seizes the engine; too loose leaks compression and burns oil.",
        examConnection =
          "Illustrates choosing internal vs external caliper jaws and why 0.01 mm precision beats a 1 mm steel rule.",
      ),
      RealLifeScenario(
        title = "Mars Climate Orbiter — The $125 Million Unit-Conversion Failure",
        industryDomain = "Aerospace Engineering",
        narrative =
          "In 1999, NASA lost the Mars Climate Orbiter because one ground software team output thruster impulse in imperial pound-seconds (lbf·s) while the spacecraft navigation code expected SI newton-seconds (N·s)—a factor of 4.45 discrepancy. The probe dipped too low into the Martian atmosphere and disintegrated.",
        examConnection =
          "Demonstrates why dimensional homogeneity and strict SI base-unit coherence (kg, m, s) are mandatory before combining formulas.",
      ),
      RealLifeScenario(
        title = "Clinical Mass Dosing & Oil-Pipeline Flow Metering",
        industryDomain = "Healthcare & Energy",
        narrative =
          "Hospital pharmacists rely on calibrated digital analytical balances (milligram resolution, 10⁻⁶ kg) so paediatric antibiotic doses match patient body mass accurately. Meanwhile, custody-transfer flow meters at Port Harcourt and Warri terminals convert litres (dm³) to standard cubic metres (1 m³ = 1000 L) corrected for temperature.",
        examConnection =
          "Reinforces metric prefix conversion (mg → g → kg; cm³ → dm³ → m³) and distinguishing precision from accuracy.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Zero error is always subtracted blindly as a positive number.",
        whyStudentsBelieveIt = "Students memorize 'subtract zero error' but drop the minus sign when the zero error is negative.",
        correctUnderstanding = "True Reading = Observed − (Signed Zero Error). If e₀ = −0.03 mm, then Observed − (−0.03) = Observed + 0.03 mm.",
        avoidanceRule = "Always write parentheses around signed zero error before simplifying.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Mass and Weight mean the same thing and are both measured in kilograms.",
        whyStudentsBelieveIt = "Everyday conversation says 'I weigh 65 kg' and bathroom scales are calibrated in kg for Earth's gravity.",
        correctUnderstanding = "Mass (kg) is fundamental scalar amount of matter measured by a beam balance; Weight (W = mg, N) is a derived gravitational vector force measured by a spring balance.",
        avoidanceRule = "Whenever gravity g is involved, you are working with Weight (N), never Mass (kg).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "If an equation is dimensionally correct, it must be physically true.",
        whyStudentsBelieveIt = "Students confuse 'necessary condition' with 'sufficient condition'.",
        correctUnderstanding = "Dimensional analysis ignores pure dimensionless constants. Both s = ut + ½at² and s = ut + 9at² are dimensionally homogeneous, yet only the first is physically correct.",
        avoidanceRule = "Remember: invalid dimensions ⇒ definitely false; valid dimensions ⇒ still verify numerical constants.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In percentage error for a fraction (e.g. ρ = m/V), you subtract the denominator's percentage error.",
        whyStudentsBelieveIt = "Students mimic index laws (a/b → subtract exponents) rather than worst-case uncertainty bounds.",
        correctUnderstanding = "Errors compound in the worst case (+Δm with −ΔV), so fractional and percentage errors ALWAYS ADD: %Δρ = %Δm + %ΔV.",
        avoidanceRule = "Replace every negative exponent with its absolute value |n| when propagating percentage errors.",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "Nigerian Electrical Workshop Quality-Control Instrument Protocol",
      format = "Applied Physics Field Audit & Technical SOP",
      nigerianScenario =
        "An electrical contracting workshop in Kano receives copper conductor spools labelled 1.50 mm nominal diameter (density ρ = 8.96 × 10³ kg/m³). Substandard undersized reels have caused circuit overheating on site. Design an apprentice Standard Operating Procedure (SOP) using standard secondary-school laboratory instruments to accept or reject incoming reels.",
      stages =
        listOf(
          "Specify the exact measuring instrument and least count required for wire diameter (d), sample length (L), and sample mass (m).",
          "Draft a 3-point closed-jaw zero-error inspection and perpendicular diameter averaging routine (0° and 90° rotated) to eliminate both systematic offset and random ovalness.",
          "Apply the volume relation V = πd²L/4 and density ρ = 4m/(πd²L), verify dimensional consistency, and compute worst-case percentage uncertainty in ρ.",
        ),
      rubricCriteria =
        listOf(
          "Assigns micrometer screw gauge (0.01 mm) for diameter, steel rule/tape (1 mm) for length, and digital/chemical balance (0.1 g) for mass.",
          "Correctly applies True = Observed − (±e₀) and gently clamps via ratchet stop across perpendicular axes.",
          "Verifies [πd²L/4] = L³ and [ρ] = M L⁻³, and correctly weights diameter percentage error by factor 2 (%Δρ = %Δm + 2%Δd + %ΔL).",
        ),
      modelResponse =
        "1. Instruments: Micrometer screw gauge (LC = 0.01 mm) for d; metre rule (LC = 1 mm) for L = 1.000 m; digital balance (LC = 0.1 g) for m. 2. Zero-Error & Sampling: Clean anvil/spindle, close with ratchet stop, record signed zero error e₀. Clamp wire via ratchet stop at 3 distinct positions along the metre sample, taking two perpendicular readings at each point (6 readings total) to eliminate ovalness. True diameter d = mean(Observed) − (e₀). 3. Dimensional & Uncertainty Audit: Constants 4 and π are dimensionless, so [V] = [d²L] = L³ and [ρ] = [m/V] = M L⁻³. Maximum uncertainty %Δρ = %Δm + 2(%Δd) + %ΔL. Accept spool only if d = 1.50 ± 0.02 mm and ρ matches 8.96 × 10³ kg/m³ within experimental uncertainty.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_01_1",
            criterionTitle = "Instrument Selection & Least Count",
            prompt =
              "You need to verify the 1.50 mm diameter of incoming copper wire reels in Kano. Which instrument set provides the exact required precision?",
            options =
              listOf(
                "Metre rule (1 mm) for wire diameter and spring balance for mass",
                "Micrometer screw gauge (0.01 mm) for wire diameter, steel rule (1 mm) for length, and digital/beam balance (0.1 g) for mass",
                "Vernier caliper (0.1 mm) alone without checking zero error",
                "Clinical thermometer and measuring cylinder by water displacement",
              ),
            correctIndex = 1,
            feedback =
              "A 1.50 mm wire requires a micrometer screw gauge (0.01 mm least count) to resolve hundredths of a millimetre accurately; a beam/digital balance measures mass while a spring balance measures weight.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_01_2",
            criterionTitle = "Signed Zero-Error Calculation",
            prompt =
              "Before measuring, the closed micrometer reads −0.02 mm (negative zero error). With the copper wire clamped using the ratchet stop, the observed mean reading is 1.48 mm. What is the true wire diameter?",
            options = listOf("1.46 mm", "1.48 mm", "1.50 mm", "1.52 mm"),
            correctIndex = 2,
            feedback =
              "True Reading = Observed − (Signed Zero Error) = 1.48 − (−0.02) = 1.50 mm. Subtracting a negative offset adds its magnitude.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_01_3",
            criterionTitle = "Dimensional Consistency & Uncertainty Audit",
            prompt =
              "For copper density ρ = 4m / (π d² L), confirm the SI dimensions of ρ and the factor multiplying %Δd when computing maximum percentage error in ρ.",
            options =
              listOf(
                "[ρ] = M L⁻² and factor 1 × %Δd",
                "[ρ] = M L⁻³ and factor 2 × %Δd",
                "[ρ] = M L³ and factor 2 × %Δd",
                "[ρ] = M L⁻³ and subtract 2 × %Δd",
              ),
            correctIndex = 1,
            feedback =
              "Dimensionless constants 4 and π drop out, giving [m/(d²L)] = M L⁻³; diameter squared contributes +2 × %Δd (errors always add in worst-case propagation).",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "7 SI base units build all derived units. Always convert to kg, m, s before substituting. True Reading = Observed − (±e₀). Add weighted % uncertainties for products/quotients/powers. Dimensional homogeneity tests validity but cannot reveal pure constants (½, 2π).",
      symbolLegend =
        listOf(
          "Base SI: m (length, L) • kg (mass, M) • s (time, T) • A (current, I) • K (temp, Θ) • mol (amount) • cd (luminous intensity)",
          "Prefixes: p (10⁻¹²) • n (10⁻⁹) • μ (10⁻⁶) • m (10⁻³) • c (10⁻²) • d (10⁻¹) • k (10³) • M (10⁶) • G (10⁹) • T (10¹²)",
          "Quick Conversions: 1 cm² = 10⁻⁴ m² • 1 cm³ = 10⁻⁶ m³ • 1 L = 10⁻³ m³ • g/cm³ × 1000 = kg/m³ • km/h ÷ 3.6 = m/s",
          "Least Counts: Metre rule = 0.1 cm (1 mm) • Vernier = 0.01 cm (0.1 mm) • Micrometer = 0.001 cm (0.01 mm)",
          "Key Dimensions: [F]=MLT⁻² • [W/E/τ]=ML²T⁻² • [P]=ML²T⁻³ • [Pressure/Stress/E]=ML⁻¹T⁻² • [G]=M⁻¹L³T⁻² • [η]=ML⁻¹T⁻¹",
        ),
      commonTraps =
        listOf(
          "Forgetting negative zero error ADDS: True = Observed − (−e₀) = Observed + |e₀|",
          "Missing the 0.5 mm half-mark on a micrometer sleeve track",
          "Mixing Mass (kg, beam balance, invariant) with Weight (N, spring balance, varies with g)",
          "Counting 11 ticker-tape dots as 11 spaces instead of 10 spaces (10 × 0.02 s = 0.20 s)",
          "Subtracting denominator errors instead of adding |exponent| × %error",
          "Assuming a dimensionally valid equation has the right numerical constant",
        ),
      memoryAid =
        "7 Base Units — 'L-M-T-A-K-Mol-Cd': Length (m), Mass (kg), Time (s), Ampere (A), Kelvin (K), Mole (mol), Candela (cd).",
    )

  /**
   * 12 original exam-standard practice questions (never falsely claimed as verbatim official past papers).
   * Spans Direct Knowledge, Conversion, Practical Scale Reading (with Canvas diagram), Error Propagation,
   * Significant Figures, Dimensional Derivation, and Limitations.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_01_1",
        topic = "Fundamental vs Derived Quantities",
        examType = "JAMB",
        year = 2023,
        question = "Which set contains ONLY fundamental SI physical quantities?",
        options =
          listOf(
            "Mass, Force, Time",
            "Length, Mass, Electric current",
            "Velocity, Time, Temperature",
            "Work, Pressure, Length",
          ),
        correctIndex = 1,
        hint = "Force, velocity, work, and pressure are all derived quantities.",
        stepByStepSolution =
          "The seven SI base quantities are length (m), mass (kg), time (s), electric current (A), thermodynamic temperature (K), amount of substance (mol), and luminous intensity (cd). Only option B contains exclusively base quantities.",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "Force (F = ma, unit N) is derived from mass, length, and time.",
            "Length (m), mass (kg), and electric current (A) are all official SI fundamental quantities.",
            "Velocity (displacement/time, m/s) is a derived quantity.",
            "Both work (J) and pressure (Pa) are derived quantities.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 1.1)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_2",
        topic = "Measuring Instruments",
        examType = "WAEC",
        year = 2023,
        question = "A technician needs to measure the diameter of a thin copper fuse wire (≈ 0.65 mm) to two decimal places in millimetres. Which instrument is most appropriate?",
        options =
          listOf(
            "Metre rule",
            "Vernier caliper",
            "Micrometer screw gauge",
            "Spring balance",
          ),
        correctIndex = 2,
        hint = "Match 0.01 mm precision (two decimal places in mm) to the instrument's least count.",
        stepByStepSolution =
          "A metre rule resolves to 1 mm, a vernier caliper to 0.1 mm (0.01 cm), and a micrometer screw gauge to 0.01 mm (0.001 cm). Hence the micrometer screw gauge is required.",
        waecMarkingScheme = "A1: Micrometer screw gauge (least count = 0.01 mm).",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "A metre rule has least count 1 mm—larger than the entire wire diameter (0.65 mm).",
            "A standard vernier caliper resolves to 0.1 mm (1 d.p. in mm), not 0.01 mm.",
            "A micrometer screw gauge resolves to 0.01 mm (0.001 cm), matching the required precision.",
            "A spring balance measures weight (force in N), not length.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I & Paper 3)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_3",
        topic = "Dimensions of Energy",
        examType = "JAMB",
        year = 2023,
        question = "What is the dimensional formula of kinetic energy, given by E_k = ½ m v²?",
        options = listOf("M L T⁻²", "M L² T⁻²", "M L⁻¹ T⁻²", "M L² T⁻³"),
        correctIndex = 1,
        hint = "Drop the dimensionless fraction ½ and substitute [m] = M and [v] = L T⁻¹.",
        stepByStepSolution =
          "[E_k] = [½][m][v]² = (1) · M · (L T⁻¹)² = M · L² · T⁻² = M L² T⁻².",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "M L T⁻² is the dimension of force (ma), forgetting to square length L inside v².",
            "Squaring [v] = L T⁻¹ gives L² T⁻², multiplying by M yields M L² T⁻².",
            "M L⁻¹ T⁻² is pressure or stress (Force / Area), not energy.",
            "M L² T⁻³ is power (Energy / Time), having an extra T⁻¹ factor.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 1.3)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_4",
        topic = "Derived SI Units",
        examType = "WAEC",
        year = 2022,
        question = "The SI unit of linear momentum (kg·m·s⁻¹) is equivalent to which combination of named units?",
        options = listOf("N·m", "N·s", "J·m⁻¹", "W·s"),
        correctIndex = 1,
        hint = "Recall the impulse-momentum theorem: Impulse = F × Δt = Δ(mv).",
        stepByStepSolution =
          "Since 1 N = 1 kg·m·s⁻², multiplying by s gives 1 N·s = (kg·m·s⁻²)·s = kg·m·s⁻¹.",
        waecMarkingScheme = "M1: 1 N = kg·m·s⁻²; A1: N·s.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "N·m = kg·m²·s⁻² = J (unit of work or torque), not momentum.",
            "N·s = (kg·m·s⁻²)·s = kg·m·s⁻¹, exact match for momentum and impulse.",
            "J·m⁻¹ = (N·m)/m = N (unit of force), not momentum.",
            "W·s = (J/s)·s = J (unit of energy), not momentum.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_5",
        topic = "Vernier Scale & Zero Error",
        examType = "JAMB",
        year = 2022,
        question = "A vernier caliper with a negative zero error of −0.02 cm reads 3.14 cm across a brass block. What is the true width of the block?",
        options = listOf("3.12 cm", "3.14 cm", "3.16 cm", "3.18 cm"),
        correctIndex = 2,
        hint = "Apply True = Observed − (Signed Zero Error) carefully keeping the minus sign.",
        stepByStepSolution =
          "True Reading = 3.14 − (−0.02) = 3.14 + 0.02 = 3.16 cm.",
        diagramSpec = QuestionDiagramSpec.VERNIER_MICROMETER_SCALE,
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Subtracts 0.02 cm as if the zero error were positive (+0.02 cm).",
            "Leaves the observed reading uncorrected.",
            "Correctly subtracts a negative offset: 3.14 − (−0.02) = 3.16 cm.",
            "Adds 0.04 cm (double the stated zero error).",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 1.2)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_6",
        topic = "Identical Dimension Pairs",
        examType = "NECO",
        year = 2023,
        question = "Which pair of physical quantities shares the exact same dimensional formula M L² T⁻²?",
        options =
          listOf(
            "Power and Force",
            "Work and Torque (Moment)",
            "Pressure and Impulse",
            "Acceleration and Velocity",
          ),
        correctIndex = 1,
        hint = "Both quantities are defined as Force multiplied by Distance.",
        stepByStepSolution =
          "Work = F·d and Torque = F·r⊥. Both yield (M L T⁻²)(L) = M L² T⁻² (even though Work is a scalar and Torque is a vector).",
        waecMarkingScheme = "A1: Work and Torque (both M L² T⁻²).",
        cognitiveLevel = "Foundational",
        optionExplanations =
          listOf(
            "Power is M L² T⁻³ whereas Force is M L T⁻².",
            "Both Work (J) and Torque (N·m) have dimensions M L² T⁻².",
            "Pressure is M L⁻¹ T⁻² whereas Impulse is M L T⁻¹.",
            "Acceleration is L T⁻² whereas Velocity is L T⁻¹.",
          ),
        sourceBasis = "Original NECO SSCE-style practice item (aligned with Measurement & Dimensions)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_7",
        topic = "Compound Unit Conversions",
        examType = "JAMB",
        year = 2023,
        question = "Mercury has a density of 13.6 g/cm³. Express this density in SI units (kg/m³).",
        options =
          listOf(
            "1.36 × 10⁻² kg/m³",
            "1.36 × 10² kg/m³",
            "1.36 × 10³ kg/m³",
            "1.36 × 10⁴ kg/m³",
          ),
        correctIndex = 3,
        hint = "Multiply g/cm³ by 1000 (10³) to convert to kg/m³, then rewrite in standard form.",
        stepByStepSolution =
          "13.6 g/cm³ = 13.6 × (10⁻³ kg) / (10⁻⁶ m³) = 13.6 × 10³ kg/m³ = 13,600 kg/m³ = 1.36 × 10⁴ kg/m³.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Divides by 1000 instead of multiplying by 1000.",
            "Multiplies by 10 only—forgets to cube the cm → m conversion.",
            "Drops a power of 10 when shifting 13.6 × 10³ into standard form (should be 1.36 × 10⁴).",
            "13.6 × 1000 = 13,600 = 1.36 × 10⁴ kg/m³.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 1.1)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_8",
        topic = "Micrometer Screw Gauge",
        examType = "WAEC",
        year = 2023,
        question = "A micrometer screw gauge has pitch 0.5 mm, 50 thimble divisions, and zero error +0.03 mm. On a metal sheet the sleeve reads 2.5 mm and the 34th thimble mark aligns with the datum line. Find the true sheet thickness.",
        options = listOf("2.31 mm", "2.81 mm", "2.84 mm", "2.87 mm"),
        correctIndex = 1,
        hint = "Observed = 2.5 + (34 × 0.01); subtract the positive zero error +0.03 mm.",
        stepByStepSolution =
          "Least count = 0.5 / 50 = 0.01 mm. Observed = 2.5 + 0.34 = 2.84 mm. True thickness = 2.84 − (+0.03) = 2.81 mm.",
        waecMarkingScheme = "M1: 2.5 + 0.34 = 2.84 mm; M1: 2.84 − 0.03; A1: 2.81 mm.",
        cognitiveLevel = "Application",
        optionExplanations =
          listOf(
            "Misses the 0.5 mm half-mark on the sleeve (computes 2.0 + 0.34 − 0.03 = 2.31 mm).",
            "Correctly computes Observed = 2.84 mm and subtracts +0.03 mm → 2.81 mm.",
            "Gives the uncorrected observed reading (2.84 mm) without removing zero error.",
            "Adds 0.03 mm instead of subtracting a positive zero error.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Paper 3 Practical)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_9",
        topic = "Uncertainty Propagation",
        examType = "JAMB",
        year = 2023,
        question = "The acceleration due to gravity g is determined from a pendulum using g = 4π² l / T². If the maximum percentage errors in length l and period T are 1.0% and 2.0% respectively, what is the maximum percentage error in g?",
        options = listOf("3.0%", "4.0%", "5.0%", "6.0%"),
        correctIndex = 2,
        hint = "Constants 4π² carry zero error. Add %Δl + 2(%ΔT).",
        stepByStepSolution =
          "For g = 4π² l¹ T⁻², maximum fractional uncertainty is Δg/g = Δl/l + 2(ΔT/T). Hence %Δg = 1.0% + 2(2.0%) = 5.0%.",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "Adds 1.0% + 2.0% directly, forgetting to multiply T's error by its exponent 2.",
            "Computes 2(2.0%) = 4.0%, leaving out the 1.0% error in length l.",
            "Correctly adds 1.0% + 2(2.0%) = 5.0% (denominator exponents add positively).",
            "Multiplies (1.0% + 2.0%) × 2 instead of squaring only T.",
          ),
        sourceBasis = "Original JAMB UTME-style practice item (aligned with Sec. 1.2 Errors)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_10",
        topic = "Mass, Weight & Balances",
        examType = "WAEC",
        year = 2022,
        question = "Which statement correctly compares a beam balance and a spring balance carried from Lagos (near the equator) to the North Pole where g is slightly larger?",
        options =
          listOf(
            "Both balances record a higher reading at the North Pole.",
            "The beam balance records the same mass, while the spring balance records a slightly larger weight.",
            "The spring balance records the same weight, while the beam balance records a smaller mass.",
            "Both balances record the exact same reading because inertia is unchanged.",
          ),
        correctIndex = 1,
        hint = "Gravity acts on both pans of a beam balance, but pulls directly against a spring's stiffness in a spring balance.",
        stepByStepSolution =
          "A beam balance compares mg on both pans so g cancels out (reading stays constant = mass). A spring balance measures force W = mg = ke, so a larger g at the pole stretches the spring slightly more.",
        waecMarkingScheme = "B1: Beam balance measures mass (invariant); B1: Spring balance measures weight (∝ g).",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "Gravity increases equally on both the object and standard weights of a beam balance, so its reading does not change.",
            "Beam balance reading cancels g (measures invariant mass); spring balance measures W = mg, which rises with g.",
            "Reverses the operating principles of the two balances.",
            "Inertia (mass) is constant, but spring extension responds to gravitational force W = mg.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Sec. I Mass vs Weight)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_11",
        topic = "Dimensional Homogeneity",
        examType = "JAMB",
        year = 2023,
        question = "In the van der Waals gas equation (P + a/V²)(V − b) = RT, where P is pressure and V is volume, what are the dimensions of the constant a?",
        options =
          listOf(
            "M L⁻¹ T⁻²",
            "M L² T⁻²",
            "M L⁵ T⁻²",
            "M L⁻⁷ T⁻²",
          ),
        correctIndex = 2,
        hint = "By dimensional homogeneity, the term a/V² must have the same dimensions as pressure P.",
        stepByStepSolution =
          "Since a/V² is added to P, [a/V²] = [P] = M L⁻¹ T⁻². Thus [a] = [P][V²] = (M L⁻¹ T⁻²)(L³)² = (M L⁻¹ T⁻²)(L⁶) = M L⁵ T⁻².",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "Gives [P] itself without multiplying by [V²] = L⁶.",
            "Multiplies [P] by [V] = L³ once instead of [V²] = L⁶.",
            "[a] = (M L⁻¹ T⁻²)(L⁶) = M L⁻¹⁺⁶ T⁻² = M L⁵ T⁻².",
            "Divides [P] by [V²] instead of multiplying (L⁻¹⁻⁶ = L⁻⁷).",
          ),
        sourceBasis = "Original JAMB UTME-style higher-order item (aligned with Sec. 1.3)",
      ),
      PracticeQuestion(
        id = "ex_phy_01_12",
        topic = "Experimental Errors & Limitations",
        examType = "WAEC",
        year = 2023,
        question = "A student records five repeated diameters of a wire with a micrometer that has an uncorrected +0.08 mm zero error: 2.18, 2.18, 2.19, 2.18, and 2.17 mm (true diameter = 2.10 mm). These measurements are best described as:",
        options =
          listOf(
            "Both accurate and precise",
            "Accurate but not precise",
            "Precise but not accurate",
            "Neither accurate nor precise",
          ),
        correctIndex = 2,
        hint = "Compare how tightly the 5 readings cluster (precision) against how close their mean (2.18 mm) is to the true value (2.10 mm).",
        stepByStepSolution =
          "The readings cluster tightly within ±0.01 mm (high precision), yet their mean (2.18 mm) is systematically shifted +0.08 mm above the true 2.10 mm value due to uncorrected zero error (poor accuracy).",
        waecMarkingScheme = "A1: Precise (tight clustering) but not accurate (systematic offset from 2.10 mm).",
        cognitiveLevel = "Analysis",
        optionExplanations =
          listOf(
            "They are NOT accurate because their mean (2.18 mm) is displaced by +0.08 mm from 2.10 mm.",
            "Accuracy is poor due to the zero error, whereas precision is actually high.",
            "Tight grouping (2.17–2.19 mm) shows high precision; the +0.08 mm shift shows poor accuracy.",
            "The small scatter (±0.01 mm) demonstrates high precision, so 'not precise' is wrong.",
          ),
        sourceBasis = "Original WAEC WASSCE-style practice item (aligned with Error Analysis)",
      ),
    )
}
