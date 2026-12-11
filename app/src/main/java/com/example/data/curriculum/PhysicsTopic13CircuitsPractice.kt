package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 13 (Current Electricity, Internal Resistance, Meters & Electrolysis/Gas Conduction).
 */
internal object PhysicsTopic13CircuitsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Wire Resistivity, Diameter Scaling vs Stretched-Wire Volume Conservation",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "A uniform constantan wire of length L = 2.0 m and cross-sectional area A = 5.0 × 10⁻⁷ m² has resistivity ρ = 5.0 × 10⁻⁷ Ω m. Determine (a) its resistance R₀, (b) the resistance of another constantan wire of the SAME length (2.0 m) but TWICE the diameter, and (c) the new resistance if the original wire itself is stretched uniformly to DOUBLE its length (4.0 m) at constant volume.",
        steps =
          listOf(
            "Step 1 — (a) Resistance formula (M1): R₀ = (ρ L) / A = (5.0 × 10⁻⁷ × 2.0) / (5.0 × 10⁻⁷) = 2.0 Ω.",
            "Step 2 — (b) Cross-sectional area A = π d² / 4. Another wire with 2× diameter has 2² = 4× larger area at the same L, so R_new = R₀ / 4 = 2.0 / 4 = 0.50 Ω.",
            "Step 3 — (c) Stretching the SAME piece of wire keeps volume (V = A L) constant, so doubling length (L' = 2L) halves its area (A' = A/2).",
            "Step 4 — Therefore R_stretched = n² R₀ = 2² × 2.0 = 4 × 2.0 = 8.0 Ω (Notice resistivity ρ remains strictly 5.0 × 10⁻⁷ Ω m!).",
          ),
        finalAnswer = "(a) 2.0 Ω  |  (b) 0.50 Ω  |  (c) 8.0 Ω (ρ unchanged)",
        examinerTrap =
          "Treating wire stretching like cutting/adding another wire: doubling diameter cuts R to ¼, whereas STRETCHING to double length multiplies R by 4×!",
      ),
      WorkedExample(
        title = "Mixed Circuit with Cell Internal Resistance & Branch Currents",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "A cell of EMF E = 15.0 V and internal resistance r = 1.0 Ω is connected to a 2.0 Ω resistor in series with a parallel combination of 6.0 Ω and 3.0 Ω resistors. Calculate (a) total external resistance R_ext, (b) main current I drawn from the cell, (c) terminal p.d. V and lost volts Ir, and (d) branch currents in the 6.0 Ω and 3.0 Ω resistors.",
        steps =
          listOf(
            "Step 1 — (a) Collapse the parallel pair first: R_p = (6.0 × 3.0) / (6.0 + 3.0) = 18.0 / 9.0 = 2.0 Ω.",
            "Step 2 — Add the 2.0 Ω series resistor: R_ext = 2.0 + 2.0 = 4.0 Ω.",
            "Step 3 — (b) Main circuit current (M1): I = E / (R_ext + r) = 15.0 / (4.0 + 1.0) = 15.0 / 5.0 = 3.0 A.",
            "Step 4 — (c) Terminal p.d.: V = I R_ext = 3.0 × 4.0 = 12.0 V; Lost volts = I r = 3.0 × 1.0 = 3.0 V (check: 12.0 + 3.0 = 15.0 V ✓!).",
            "Step 5 — (d) Voltage across parallel pair: V_p = I R_p = 3.0 × 2.0 = 6.0 V. Thus I_6Ω = 6.0 / 6.0 = 1.0 A and I_3Ω = 6.0 / 3.0 = 2.0 A (sum = 3.0 A ✓!).",
          ),
        finalAnswer = "R_ext = 4.0 Ω  |  I = 3.0 A  |  V = 12.0 V (lost 3.0 V)  |  I_6Ω = 1.0 A, I_3Ω = 2.0 A",
        examinerTrap =
          "Forgetting internal resistance r = 1.0 Ω (giving 15 / 4 = 3.75 A), or taking I = 3.0 A through both parallel branches without splitting!",
      ),
      WorkedExample(
        title = "Potentiometer EMF Comparison, Internal Resistance & Metre Bridge",
        examSource = "WAEC WASSCE Paper 2 / Paper 3 Worked Problem",
        problemStatement =
          "(a) On a 100 cm potentiometer, a standard 1.50 V cell balances at l₁ = 60.0 cm and an unknown cell balances at l₂ = 80.0 cm. Find EMF E₂. When the 1.50 V cell is shunted with a 5.0 Ω resistor, its balance length drops to 50.0 cm—find its internal resistance r. (b) In a metre bridge, unknown resistor X (left gap) balances against 15.0 Ω (right gap) at 40.0 cm from the left end. Find X.",
        steps =
          listOf(
            "Step 1 — (a) Potentiometer EMF ratio: E₂ / E₁ = l₂ / l₁ ⇒ E₂ = 1.50 × (80.0 / 60.0) = 2.00 V.",
            "Step 2 — Cell internal resistance from open/closed balance lengths (M1): r = R (l_open − l_closed) / l_closed = 5.0 × (60.0 − 50.0) / 50.0 = 5.0 × (10.0 / 50.0) = 1.00 Ω.",
            "Step 3 — (b) Balanced metre bridge (100 cm wire): X / R = l / (100 − l) ⇒ X / 15.0 = 40.0 / (100 − 40.0) = 40 / 60 = 2/3.",
            "Step 4 — Solve for X (A1): X = 15.0 × (2/3) = 10.0 Ω.",
          ),
        finalAnswer = "(a) E₂ = 2.00 V, r = 1.00 Ω   |   (b) X = 10.0 Ω",
        examinerTrap =
          "Dividing by l_open (60 cm) instead of l_closed (50 cm) in r = R(l₁ − l₂)/l₂, or forgetting (100 − l) on the right arm of a metre bridge!",
      ),
      WorkedExample(
        title = "Converting a Galvanometer into an Ammeter (Shunt) & Voltmeter (Multiplier)",
        examSource = "JAMB UTME-Style Comprehensive Worked Problem",
        problemStatement =
          "A moving-coil galvanometer has internal coil resistance R_g = 20 Ω and reaches full-scale deflection at current I_g = 10 mA (0.010 A). Calculate the value and connection method of the resistor needed to convert it into (a) an AMMETER reading up to 5.01 A, and (b) a VOLTMETER reading up to 10.0 V.",
        steps =
          listOf(
            "Step 1 — Convert coil full-scale current to Amperes: I_g = 10 mA = 10 × 10⁻³ A = 0.010 A. Full-scale coil voltage = I_g R_g = 0.010 × 20 = 0.20 V.",
            "Step 2 — (a) Ammeter SHUNT in PARALLEL carries excess current I_shunt = I − I_g = 5.01 − 0.010 = 5.00 A.",
            "Step 3 — Equal p.d. across shunt and coil (M1): R_s = (I_g R_g) / (I − I_g) = 0.20 / 5.00 = 0.040 Ω connected IN PARALLEL.",
            "Step 4 — (b) Voltmeter MULTIPLIER in SERIES limits current at 10.0 V to 0.010 A: total required resistance R_total = V / I_g = 10.0 / 0.010 = 1,000 Ω.",
            "Step 5 — Subtract coil resistance R_g (A1): R_m = 1,000 − 20 = 980 Ω connected IN SERIES.",
          ),
        finalAnswer = "(a) R_s = 0.040 Ω in PARALLEL   |   (b) R_m = 980 Ω in SERIES",
        examinerTrap =
          "Forgetting to subtract coil resistance R_g from V/I_g for the multiplier (1,000 Ω vs 980 Ω), or swapping series vs parallel connections!",
      ),
      WorkedExample(
        title = "kWh Utility Tariff, Fuse Selection & Faraday's Electrolysis Law",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Synthesis)",
        problemStatement =
          "(a) A Lagos household operates three 60 W bulbs for 5 h/day, one 2,400 W kettle for 0.5 h/day, and a 1,000 W freezer for 8 h/day over 10 days. At ₦60 per kWh, find the electricity bill and pick the safest standard fuse (3 A, 5 A, 10 A, 13 A, 30 A) for the kettle on 240 V mains. (b) How long would a steady 2.0 A current take to plate 3.36 g of silver (Z = 1.12 × 10⁻³ g C⁻¹) onto a spoon, and which electrode is the spoon?",
        steps =
          listOf(
            "Step 1 — (a) Convert power to kW daily: Bulbs = (3 × 60)/1000 × 5 = 0.18 × 5 = 0.90 kWh; Kettle = 2.4 kW × 0.5 = 1.20 kWh; Freezer = 1.0 kW × 8 = 8.00 kWh.",
            "Step 2 — Total over 10 days: Daily = 0.90 + 1.20 + 8.00 = 10.10 kWh ⇒ 10-day energy = 101 kWh. Bill = 101 × ₦60 = ₦6,060.",
            "Step 3 — Kettle normal current I = P / V = 2,400 / 240 = 10.0 A ⇒ choose the next standard fuse ABOVE 10 A: 13 A (wired strictly in the LIVE wire!).",
            "Step 4 — (b) From Faraday's 1st law m = Z I t: t = m / (Z I) = 3.36 / (1.12 × 10⁻³ × 2.0) = 3.36 / (2.24 × 10⁻³) = 1,500 s (= 25 minutes).",
            "Step 5 — Positive Ag⁺ ions migrate to the negative plate, so the spoon MUST be connected as the CATHODE (−).",
          ),
        finalAnswer = "(a) 101 kWh, ₦6,060, 13 A fuse   |   (b) t = 1,500 s (25 min), spoon = CATHODE",
        examinerTrap =
          "Picking a 10 A fuse for an appliance drawing exactly 10 A (switching surges blow it!), or putting the electroplating spoon on the anode where it dissolves!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "An electrical substation transmits P = 200 kW (2.0 × 10⁵ W) of steady electrical power to a rural estate through overhead aluminium cables of total loop resistance R_cable = 4.0 Ω. Calculate (a) the line current and cable power lost as Joule heat (I² R_cable) if transmitted at 2,000 V, (b) the new line current and cable power lost when stepped up tenfold to 20,000 V (20 kV), and (c) the percentage of power lost at 20 kV compared with 2,000 V.",
      difficulty = "WAEC Paper 2 Standard",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1: Find line current first from I = P / V (remember P = 200 kW = 200,000 W).",
          "Hint 2: Cable heating power loss depends ONLY on line current and cable resistance: P_loss = I² R_cable (never use V²/R_cable where V is line voltage!).",
          "Hint 3: Stepping voltage up 10× cuts current to 1/10, which cuts I²R heating by 10² = 100×!",
        ),
      expectedApproach =
        "Compute I = P/V at both 2 kV and 20 kV, apply P_loss = I² R_cable rather than V²/R, and divide P_loss by total transmitted power 200 kW.",
      completeSolution =
        "(a) At 2,000 V: line current I₁ = 200,000 / 2,000 = 100 A. Cable heat loss P_loss1 = I₁² R = 100² × 4.0 = 40,000 W = 40.0 kW (wasting 40/200 = 20.0% of generated power!).\n" +
          "(b) At 20,000 V: line current I₂ = 200,000 / 20,000 = 10.0 A. Cable heat loss P_loss2 = 10.0² × 4.0 = 400 W = 0.40 kW.\n" +
          "(c) At 20 kV only (0.40 / 200) × 100% = 0.20% is lost — a 100-fold reduction in copper heat waste from a 10× voltage step-up!",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Prepaid DISCO Smart Meters, 3-Pin Plug Safety & 330 kV National Grid",
        industryDomain = "Residential Wiring & Power Transmission",
        narrative =
          "Every prepaid DISCO electricity meter in Nigerian homes counts Energy in kilowatt-hours (kWh = kW × h, 1 kWh = 3.6 MJ)—NOT instantaneous power! Inside your apartment, wall sockets and lights run in parallel at ~230 V so turning off a bedroom lamp never disconnects the freezer. Every 3-pin plug routes the fused switch strictly through the LIVE (brown) pin, while the Earth (green/yellow) pin bonds metal kettle housings cleanly to soil so a loose wire immediately trips the MCB/fuse instead of shocking the user.",
        examConnection =
          "Directly maps to JAMB Sec. 24 domestic parallel wiring, fuse selection (P/V), live-wire switch placement, and kWh utility bills.",
      ),
      RealLifeScenario(
        title = "Car Starter Lead–Acid Accumulators vs Torch Dry Leclanché Cells",
        industryDomain = "Automotive & Backup Power Systems",
        narrative =
          "Twelve-volt petrol/diesel car batteries contain six 2.0 V lead–acid secondary cells in series with ultra-low internal resistance (r ≈ 0.01 Ω), enabling ~250 A cranking bursts with barely 2.5 V lost volts—and technicians verify state-of-charge with a hydrometer measuring H₂SO₄ specific gravity (~1.26 charged vs 1.15 flat). By contrast, dry Leclanché cells (using MnO₂ paste to prevent hydrogen polarisation) have much higher r and cannot safely be recharged.",
        examConnection =
          "Covers primary vs secondary cell chemistry, polarisation/local action fixes, internal resistance E = V + Ir, and rechargeable accumulators.",
      ),
      RealLifeScenario(
        title = "Null-Point Potentiometers & Metre Bridges in WAEC Physics Laboratories",
        industryDomain = "Precision Instrumentation & Metrology",
        narrative =
          "When calibrating precision reference cells, measuring EMF with an ordinary moving-coil voltmeter always reads slightly low (V = E − Ir) because the meter itself steals small current through the battery's internal resistance. Using a slide-wire potentiometer balanced at null deflection ensures zero current leaves the test cell (I = 0 ⇒ V_measured = true E), while a metre bridge gives 4-significant-figure resistance values independent of supply fluctuations.",
        examConnection =
          "Explains why potentiometers beat voltmeters (I = 0, infinite effective resistance) and derives X/R = l/(100−l) & r = R(l₁−l₂)/l₂.",
      ),
      RealLifeScenario(
        title = "Chrome/Silver Electroplating Workshops & Neon Advertising Discharge Tubes",
        industryDomain = "Electrochemical Finishing & Gas Lighting",
        narrative =
          "Inside metalwork workshops across Nnewi, Aba, and Lagos, mechanics electroplate rusted car bumpers and trophy cups by suspending the cleaned object as the CATHODE (−) inside a metal-salt bath facing a pure plating-metal ANODE (+), controlling layer thickness precisely via Faraday's law m = Z I t. Overhead along busy avenues, sealed neon and mercury-fluorescent glass tubes glow continuously once low internal gas pressure lets moderate high voltage trigger ionisation cascades!",
        examConnection =
          "Unifies JAMB Sec. 26 conduction through liquids (electrolysis, Faraday's laws, electroplating cathode) and gases (low-pressure discharge).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "A 100 W, 240 V bulb ALWAYS shines brighter than a 40 W, 240 V bulb, even when wired in series.",
        whyStudentsBelieveIt = "Assuming higher wattage label permanently means higher brightness regardless of circuit topology.",
        correctUnderstanding = "Rated wattage is specified at full 240 V parallel connection, meaning R_40 = 240²/40 = 1,440 Ω is MORE than twice R_100 = 240²/100 = 576 Ω! In PARALLEL (same V), P = V²/R makes 100 W brighter; in SERIES (same current I), P = I²R makes the higher-resistance 40 W bulb shine much BRIGHTER!",
        avoidanceRule = "Check topology first: Parallel (same V) → 100 W brighter; Series (same I) → 40 W (higher R) brighter!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Stretching a copper wire to double its length simply doubles its resistance (2R).",
        whyStudentsBelieveIt = "Plugging L → 2L into R = ρL/A while forgetting that cross-sectional area A shrinks simultaneously.",
        correctUnderstanding = "Metal volume V_vol = A × L stays constant when stretching! Doubling L squeezes cross-sectional area to A/2, so R' = ρ(2L)/(A/2) = 4 (ρL/A) = 4R. Only when taking a SECOND thicker/equal-area wire of double length does resistance merely double.",
        avoidanceRule = "Same area, double L → 2R. STRETCHED to n× length → n² R!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A good digital/moving-coil voltmeter measures the exact same true EMF as a potentiometer.",
        whyStudentsBelieveIt = "Assuming voltmeters draw zero current from a battery.",
        correctUnderstanding = "Every ordinary voltmeter draws a small operating current I through the battery's internal resistance r, forcing its reading V = E − Ir strictly below E. Only a balanced potentiometer draws ZERO current at null deflection, yielding exact open-circuit EMF E.",
        avoidanceRule = "Voltmeter reads V = E − Ir (< E); Null Potentiometer draws I = 0 → reads exact E!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A kilowatt-hour (kWh) is a unit of electrical power consumed per hour.",
        whyStudentsBelieveIt = "Seeing 'kW' inside 'kWh' and misreading 'kilowatt-hour' as 'kilowatts per hour'.",
        correctUnderstanding = "Kilowatt-HOUR means Power (kW) MULTIPLIED by Time (hours)—Power × Time = ENERGY! Specifically 1 kWh = 1,000 J s⁻¹ × 3,600 s = 3.6 × 10⁶ J (3.6 MJ). Utility DISCOs bill you for total energy in kWh.",
        avoidanceRule = "kW = Power (J/s) • kWh = Power × Time = ENERGY (3.6 MJ)!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Estate Microgrid Meter Calibration, Utility Billing & Electroplating Audit",
      format = "Applied Electrical & Electrochemical Systems Audit (3 Verified Checks)",
      nigerianScenario =
        "You are commissioned by an engineering workshop in Nnewi to sign off three technical calculations: (1) sizing a parallel shunt resistor to convert a workshop panel galvanometer (R_g = 24 Ω, I_g = 25 mA) into a 3.025 A solar-charge ammeter, (2) auditing the 30-day utility energy bill of a freezer and borehole pump at ₦65/kWh, and (3) configuring a copper electroplating bath cleanly using Faraday's first law.",
      stages =
        listOf(
          "Calculate the exact parallel shunt resistor R_s required to expand the galvanometer to 3.025 A.",
          "Compute 30-day kWh energy consumption and naira tariff for mixed estate loads.",
          "Specify electrode polarity (cathode vs anode) and copper mass deposited via m = Z I t.",
        ),
      rubricCriteria =
        listOf(
          "Accurate mA → A unit conversion and shunt formula R_s = (I_g R_g)/(I − I_g) connected in parallel.",
          "Proper kW × hours conversion summed across both appliances before multiplying by 30 days and tariff.",
          "Correct assignment of plated brass handle as CATHODE (−) and accurate mass calculation in grams.",
        ),
      modelResponse =
        "• Ammeter Shunt Conversion: Convert I_g = 25 mA = 0.025 A. Coil p.d. = 0.025 × 24 = 0.60 V. Shunt bypasses I − I_g = 3.025 − 0.025 = 3.00 A ⇒ R_s = 0.60 / 3.00 = 0.20 Ω wired IN PARALLEL.\n" +
          "• 30-Day Utility Bill: Freezer (1.5 kW × 6 h = 9.0 kWh/day) + Pump (0.50 kW × 2 h = 1.0 kWh/day) = 10.0 kWh/day ⇒ 30 days = 300 kWh ⇒ Total cost = 300 × ₦65 = ₦19,500.\n" +
          "• Copper Electroplating: Connect the brass handle as the CATHODE (−) so Cu²⁺ cations deposit onto it. Passing I = 3.0 A for 1,000 s supplies Q = 3,000 C ⇒ m = Z Q = (3.3 × 10⁻⁴ g C⁻¹) × 3,000 C = 0.99 g of copper.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_13_1",
            criterionTitle = "Panel Galvanometer to Ammeter Shunt Sizing",
            prompt =
              "A workshop galvanometer (R_g = 24 Ω, full-scale I_g = 25 mA = 0.025 A) must measure DC solar currents up to 3.025 A. What shunt resistor value and connection are required?",
            options = listOf(
              "0.20 Ω wired in series",
              "0.20 Ω wired in parallel",
              "0.020 Ω wired in parallel",
              "120 Ω wired in series",
            ),
            correctIndex = 1,
            feedback = "Parallel shunt R_s = (I_g R_g)/(I − I_g) = (0.025 × 24) / (3.025 − 0.025) = 0.60 / 3.00 = 0.20 Ω in parallel.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_13_2",
            criterionTitle = "30-Day Estate Energy & Prepaid Tariff Audit",
            prompt =
              "The workshop runs a 1,500 W freezer for 6 hours/day and a 500 W borehole pump for 2 hours/day over 30 days at ₦65 per kWh. Calculate total energy consumed and the 30-day bill.",
            options = listOf(
              "270 kWh, ₦17,550",
              "300 kWh, ₦19,500",
              "330 kWh, ₦21,450",
              "600 kWh, ₦39,000",
            ),
            correctIndex = 1,
            feedback = "Daily energy = (1.5 × 6) + (0.5 × 2) = 9.0 + 1.0 = 10.0 kWh/day ⇒ 30 days = 300 kWh ⇒ 300 × ₦65 = ₦19,500.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_13_3",
            criterionTitle = "Copper Electroplating Electrode & Mass Verification",
            prompt =
              "During copper plating (Z_Cu = 3.3 × 10⁻⁴ g C⁻¹) at a steady 3.0 A current for 1,000 s, which electrode holds the brass door handle and what mass of copper deposits on it?",
            options = listOf(
              "Anode (+); 0.99 g deposited",
              "Cathode (−); 0.99 g deposited",
              "Cathode (−); 0.33 g deposited",
              "Anode (+); 3.30 g deposited",
            ),
            correctIndex = 1,
            feedback = "Positive Cu²⁺ ions migrate to the CATHODE (−), plating m = Z I t = (3.3 × 10⁻⁴) × 3.0 × 1,000 = 0.99 g onto the handle.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Current I = Q/t = nAve. Simple cell: MnO₂ cures Polarisation, Hg cures Local Action. Resistance R = ρL/A (stretching n× ⇒ n²R). Circuit: E = I(R+r) = V + Ir. Null Potentiometer draws I = 0 (reads true E). Ammeter = low parallel Shunt; Voltmeter = high series Multiplier. Electrolytes carry ions (m = ZIt); 1 kWh = 3.6 MJ.",
      symbolLegend =
        listOf(
          "I = Q/t = n A v_d e — Current (A); 1 A = 1 C s⁻¹",
          "R = ρ L / A — Wire resistance (Ω); ρ in Ω m (stretched n× ⇒ n²R)",
          "E = I(R + r) = V + I r — Battery EMF (V), terminal p.d. (V), lost volts (Ir)",
          "X / R = l / (100 − l) — Metre bridge; E₁/E₂ = l₁/l₂ & r = R(l₁ − l₂)/l₂ (Potentiometer)",
          "R_s = I_g R_g / (I − I_g) [Parallel]  |  R_m = (V / I_g) − R_g [Series]",
          "P = I V = I² R = V² / R — Power (W); Energy kWh = (W/1000) × h",
          "m = Z I t — Faraday's 1st law of electrolysis (object plated = CATHODE)",
        ),
      commonTraps =
        listOf(
          "MnO₂ fixes Polarisation (H₂); Mercury amalgamation fixes Local Action (zinc impurities)!",
          "2× diameter same-L wire cuts R to ¼; STRETCHING wire 2× multiplies R by 4×!",
          "Reversed cell in N-cell series bank loses 2E from EMF, while internal resistance stays Nr!",
          "In SERIES across mains, the 40 W bulb (higher R = V²/P) glows BRIGHTER than the 100 W bulb!",
          "Voltmeter multiplier R_m = (V/I_g) − R_g (don't forget to subtract R_g!).",
          "Convert minutes to SECONDS before plugging t into m = Z I t!",
        ),
      memoryAid =
        "SHUNT = LOW & PARALLEL (Ammeter) • MULTIPLIER = HIGH & SERIES (Voltmeter) • STRETCH n× → n²R • CAT-ions go to CATHODE!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_13_1",
        topic = "Resistors in Parallel",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        question =
          "Resistors of 6.0 Ω and 3.0 Ω are connected in PARALLEL. Calculate their equivalent resistance.",
        options = listOf("2.0 Ω", "4.5 Ω", "9.0 Ω", "18.0 Ω"),
        correctIndex = 0,
        hint = "Use product over sum: R_eq = (R₁ R₂) / (R₁ + R₂).",
        stepByStepSolution =
          "1/R_eq = 1/6.0 + 1/3.0 = (1 + 2)/6 = 3/6 = 1/2 ⇒ R_eq = 2.0 Ω.",
        optionExplanations =
          listOf(
            "Correct — (6.0 × 3.0) / (6.0 + 3.0) = 18 / 9 = 2.0 Ω (always smaller than the smallest 3.0 Ω resistor!).",
            "Incorrect — averages 6 and 3 instead of summing reciprocals.",
            "Incorrect — adds 6 + 3 = 9.0 Ω, which is the SERIES combination!",
            "Incorrect — multiplies 6 × 3 = 18 Ω without dividing by (6 + 3).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Parallel Resistor Networks).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_2",
        topic = "Galvanometer Conversion",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Recall",
        question =
          "To convert a sensitive moving-coil galvanometer into an AMMETER capable of measuring large currents safely, one connects a:",
        options =
          listOf(
            "High resistance in series",
            "Low shunt resistance in parallel",
            "Capacitor in parallel",
            "Fuse wire in series",
          ),
        correctIndex = 1,
        hint = "Excess current must bypass the delicate moving coil while keeping meter resistance tiny.",
        stepByStepSolution =
          "A very low-resistance shunt connected IN PARALLEL with the galvanometer diverts most of the circuit current safely around the coil while keeping total ammeter resistance near zero.",
        waecMarkingScheme = "A1: Low resistance (shunt) connected in parallel.",
        optionExplanations =
          listOf(
            "Incorrect — a high resistance in series converts a galvanometer into a VOLTMETER, not an ammeter!",
            "Correct — a low-value shunt in parallel bypasses excess current cleanly around the coil.",
            "Incorrect — a capacitor blocks steady DC rather than shunting current linearly.",
            "Incorrect — a fuse breaks the circuit on overload instead of scaling measurement range.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Ammeter Shunts).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_3",
        topic = "Resistivity & Diameter",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question =
          "A copper wire has a resistance of 8.0 Ω. What is the resistance of another copper wire of the SAME length but TWICE the diameter?",
        options = listOf("2.0 Ω", "4.0 Ω", "16.0 Ω", "32.0 Ω"),
        correctIndex = 0,
        hint = "Resistance R = ρ L / A = 4 ρ L / (π d²), so R ∝ 1 / d².",
        stepByStepSolution =
          "Since cross-sectional area A = π d² / 4, doubling the diameter (2d) multiplies area by 2² = 4.\nAt fixed length and resistivity, R_new = 8.0 / 4 = 2.0 Ω.",
        optionExplanations =
          listOf(
            "Correct — doubling diameter quadruples area A, dividing resistance by 4: 8.0 / 4 = 2.0 Ω.",
            "Incorrect — assumes inverse-linear scaling (8.0 / 2 = 4.0 Ω) instead of inverse-square area πd²/4.",
            "Incorrect — multiplies by 2 instead of dividing by 4.",
            "Incorrect — multiplies by 4 (32 Ω corresponds to halving the diameter, not doubling it).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Factors Affecting Resistance).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_4",
        topic = "Stretched Wire Resistance",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Analysis",
        question =
          "A uniform resistance wire of resistance 2.0 Ω is drawn out (stretched uniformly) until its length becomes THREE TIMES its original length without any loss of metal. What is its new resistance?",
        options = listOf("6.0 Ω", "9.0 Ω", "18.0 Ω", "0.67 Ω"),
        correctIndex = 2,
        hint = "Stretching conserves volume (A' L' = A L), so tripling L cuts area A to A/3: R' = n² R!",
        stepByStepSolution =
          "At constant volume, L' = 3L forces cross-sectional area A' = A/3.\nThus R' = ρ (3L) / (A/3) = 9 (ρL/A) = 9 × 2.0 = 18.0 Ω.",
        waecMarkingScheme = "M1: A' = A/3 so R' = n²R; A1: 18.0 Ω.",
        optionExplanations =
          listOf(
            "Incorrect — multiplies only by length factor 3 (3 × 2.0 = 6.0 Ω), ignoring area narrowing.",
            "Incorrect — gives scaling factor n² = 9 without multiplying by initial resistance R = 2.0 Ω.",
            "Correct — stretching by n = 3× multiplies resistance by 3² = 9: 9 × 2.0 = 18.0 Ω.",
            "Incorrect — divides 2.0 / 3 instead of scaling up.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. IV (Resistivity & Wire Drawing).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_5",
        topic = "Potentiometer",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Comprehension",
        question =
          "Why is a balanced potentiometer strictly more accurate than a high-resistance voltmeter when measuring the EMF of a primary cell?",
        options =
          listOf(
            "It draws ZERO current from the cell at null balance point",
            "It converts direct current into alternating current internally",
            "It automatically compensates for room temperature changes",
            "It eliminates the cell's chemical reaction permanently",
          ),
        correctIndex = 0,
        hint = "Recall V = E − I r: what must I equal so measured V equals true E?",
        stepByStepSolution =
          "At the null balance point, zero galvanometer deflection means ZERO current flows from the test cell (I = 0). Hence lost volts I r = 0, so the potentiometer measures the exact true open-circuit EMF E.",
        optionExplanations =
          listOf(
            "Correct — zero current drawn at balance gives zero lost volts (Ir = 0), yielding true EMF E.",
            "Incorrect — a potentiometer is strictly a DC null-comparison instrument.",
            "Incorrect — it does not regulate temperature; it eliminates terminal-voltage drop Ir.",
            "Incorrect — it preserves the cell's normal open-circuit chemistry.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Potentiometer Advantage).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_6",
        topic = "Domestic Fuse Safety",
        examType = "NECO",
        year = 2020,
        cognitiveLevel = "Application",
        question =
          "An electric boiling kettle rated at 2,400 W operates on 240 V AC mains. Which standard fuse rating fitted into the live pin of its 3-pin plug is safest and most suitable?",
        options = listOf("5 A", "10 A", "13 A", "30 A"),
        correctIndex = 2,
        hint = "Calculate steady load current I = P / V first, then choose the standard fuse rating just ABOVE I.",
        stepByStepSolution =
          "Normal running current I = P / V = 2,400 W / 240 V = 10.0 A. A 10 A fuse runs right on its melting threshold and may blow during harmless switch-on surges, whereas a 30 A fuse allows dangerously high fault currents. Therefore pick 13 A.",
        optionExplanations =
          listOf(
            "Incorrect — 5 A is below the normal 10 A operating current and will blow immediately.",
            "Incorrect — 10 A equals the exact normal running current and risks nuisance blowing.",
            "Correct — 13 A is the standard UK/Nigerian plug fuse rating just above the 10.0 A steady load.",
            "Incorrect — 30 A is dangerously oversized for a flexible 10 A kettle cord (risks overheating/fire before blowing).",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned with SSCE Physics (Domestic Wiring & Fuses).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_7",
        topic = "Primary Cell Defects",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Recall",
        question =
          "In a dry Leclanché cell, manganese(IV) oxide (MnO₂) is mixed around the positive carbon electrode specifically to prevent:",
        options =
          listOf(
            "Local action on the zinc casing",
            "Polarisation caused by hydrogen bubbles",
            "Evaporation of ammonium chloride",
            "Short-circuiting between carbon and brass cap",
          ),
        correctIndex = 1,
        hint = "MnO₂ acts as an oxidising depolariser turning H₂ into water.",
        stepByStepSolution =
          "Hydrogen gas formed during discharge insulates the positive carbon rod (polarisation). Manganese(IV) oxide oxidises hydrogen directly to water, eliminating polarisation (whereas mercury amalgamation prevents local action on zinc).",
        optionExplanations =
          listOf(
            "Incorrect — local action on the zinc negative electrode is prevented by amalgamating zinc with mercury.",
            "Correct — MnO₂ is the chemical depolariser removing hydrogen bubbles to stop polarisation.",
            "Incorrect — bitumen/wax sealing limits paste drying, not MnO₂.",
            "Incorrect — an insulating washer separates the brass cap/collar mechanically.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Simple & Leclanché Cells).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_8",
        topic = "Circuit with Internal Resistance",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Analysis",
        question =
          "In the circuit diagram, a battery of EMF 15 V and internal resistance r = 1.0 Ω feeds a 2.0 Ω series resistor joined to a parallel branch (6.0 Ω || 3.0 Ω). Calculate the total current I drawn from the cell and the terminal potential difference V.",
        options =
          listOf(
            "I = 3.0 A, V = 12.0 V",
            "I = 3.75 A, V = 15.0 V",
            "I = 1.25 A, V = 13.75 V",
            "I = 3.0 A, V = 3.0 V",
          ),
        correctIndex = 0,
        hint = "Reduce 6.0 || 3.0 = 2.0 Ω first ⇒ R_ext = 4.0 Ω. Then divide 15 V by (R_ext + r) = 5.0 Ω!",
        stepByStepSolution =
          "Parallel branch: R_p = (6.0 × 3.0)/(6.0 + 3.0) = 2.0 Ω.\nExternal resistance: R_ext = 2.0 + 2.0 = 4.0 Ω.\nTotal current: I = E / (R_ext + r) = 15 / (4.0 + 1.0) = 3.0 A.\nTerminal p.d.: V = I R_ext = 3.0 × 4.0 = 12.0 V (with 3.0 V lost volts inside r).",
        waecMarkingScheme = "M1: R_ext = 4.0 Ω; A1: I = 3.0 A; A1: V = 12.0 V.",
        diagramSpec = QuestionDiagramSpec.CIRCUIT_INTERNAL_RESISTANCE,
        optionExplanations =
          listOf(
            "Correct — R_ext = 4.0 Ω ⇒ I = 15 / (4 + 1) = 3.0 A ⇒ terminal V = 3.0 × 4.0 = 12.0 V.",
            "Incorrect — omits internal resistance r = 1.0 Ω (computes 15 / 4 = 3.75 A and V = E).",
            "Incorrect — adds 6 + 3 + 2 + 1 = 12 Ω linearly as if all resistors were in series!",
            "Incorrect — reports lost volts Ir = 3.0 V instead of external terminal voltage V = 12.0 V.",
          ),
        sourceBasis = "Original WAEC WASSCE-style circuit diagram item aligned with WAEC Physics Sec. IV (DC Circuits & EMF).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_9",
        topic = "Voltmeter Multiplier",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        question =
          "A galvanometer of internal coil resistance R_g = 20 Ω gives full-scale deflection for a current of 10 mA (0.010 A). What series multiplier resistance R_m is required to convert it into a voltmeter reading up to 5.0 V?",
        options = listOf("480 Ω", "500 Ω", "520 Ω", "0.04 Ω"),
        correctIndex = 0,
        hint = "Find total required resistance V / I_g = 5.0 / 0.010, then subtract R_g = 20 Ω.",
        stepByStepSolution =
          "Total series resistance needed at 5.0 V: R_total = V / I_g = 5.0 / 0.010 = 500 Ω.\nSubtract coil resistance: R_m = 500 − 20 = 480 Ω wired IN SERIES.",
        optionExplanations =
          listOf(
            "Correct — R_m = (5.0 / 0.010) − 20 = 500 − 20 = 480 Ω in series.",
            "Incorrect — forgets to subtract coil resistance R_g = 20 Ω from total resistance 500 Ω!",
            "Incorrect — adds R_g = 20 Ω onto 500 Ω instead of subtracting.",
            "Incorrect — calculates a parallel ammeter shunt order of magnitude instead of a series multiplier.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Voltmeter Conversion).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_10",
        topic = "Faraday's Laws of Electrolysis",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Application",
        question =
          "A steady current of 2.0 A is passed through a copper(II) sulphate voltameter for 1,000 s. Taking the electrochemical equivalent of copper as Z = 3.3 × 10⁻⁴ g C⁻¹, calculate the mass of copper deposited on the cathode.",
        options = listOf("0.165 g", "0.33 g", "0.66 g", "1.65 g"),
        correctIndex = 2,
        hint = "Apply Faraday's 1st law: m = Z I t.",
        stepByStepSolution =
          "Total electric charge passed: Q = I t = 2.0 A × 1,000 s = 2,000 C.\nMass deposited: m = Z Q = (3.3 × 10⁻⁴ g C⁻¹) × 2,000 C = 0.66 g.",
        waecMarkingScheme = "M1: m = ZIt = (3.3×10⁻⁴)(2.0)(1,000); A1: 0.66 g.",
        optionExplanations =
          listOf(
            "Incorrect — divides by 4 instead of multiplying cleanly.",
            "Incorrect — omits the I = 2.0 A current factor (computes 3.3×10⁻⁴ × 1,000 = 0.33 g).",
            "Correct — m = 3.3×10⁻⁴ × 2.0 × 1,000 = 0.66 g deposited on the cathode.",
            "Incorrect — multiplies 3.3 / 2 erroneously.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with JAMB Sec. 26 & WAEC Electrolysis.",
      ),
      PracticeQuestion(
        id = "ex_phy_13_11",
        topic = "Electrical Power & Bulbs",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Analysis",
        question =
          "Two filament lamps rated '40 W, 240 V' and '100 W, 240 V' are connected IN SERIES across a 240 V mains supply. Which statement accurately describes their behaviour?",
        options =
          listOf(
            "The 100 W bulb glows brighter because it always consumes 100 W",
            "The 40 W bulb glows brighter because it has a higher resistance and dissipates more I²R power",
            "Both bulbs shine with equal brightness because they share equal voltage",
            "Both bulbs shine at full rated brightness (total 140 W)",
          ),
        correctIndex = 1,
        hint = "Use R = V²/P first to find which bulb has greater resistance, then apply P = I²R for SERIES connection!",
        stepByStepSolution =
          "Since R = V_rated² / P_rated, R_40W = 240²/40 = 1,440 Ω while R_100W = 240²/100 = 576 Ω.\nWired IN SERIES, identical current I flows through both, so actual power P = I²R makes the higher-resistance 40 W bulb dissipate 2.5× more power and glow BRIGHTER!",
        optionExplanations =
          listOf(
            "Incorrect — a bulb delivers its rated 100 W ONLY when connected across a full 240 V parallel supply!",
            "Correct — R_40W > R_100W, and in series (same I) P = I²R makes the 40 W bulb dissipate more power and shine brighter.",
            "Incorrect — equal current produces unequal voltage drops (I R) and unequal power outputs.",
            "Incorrect — series connection lowers total power to 240²/(1440+576) ≈ 28.6 W, well below 140 W.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 24 (Electrical Power & Series Lamps).",
      ),
      PracticeQuestion(
        id = "ex_phy_13_12",
        topic = "Potentiometer Internal Resistance",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Analysis",
        question =
          "A cell balances against l₁ = 80.0 cm of a uniform potentiometer wire on open circuit. When a 6.0 Ω standard resistor is connected directly across the cell terminals, the balance length drops to l₂ = 60.0 cm. Find the cell's internal resistance r.",
        options = listOf("1.5 Ω", "2.0 Ω", "4.5 Ω", "18.0 Ω"),
        correctIndex = 1,
        hint = "Use r = R (l₁ − l₂) / l₂.",
        stepByStepSolution =
          "Since E ∝ l₁ and terminal V ∝ l₂:\nr = R (l₁ − l₂) / l₂ = 6.0 × (80.0 − 60.0) / 60.0 = 6.0 × (20.0 / 60.0) = 6.0 × (1/3) = 2.0 Ω.",
        waecMarkingScheme = "M1: r = 6.0 × (80 − 60) / 60; A1: 2.0 Ω.",
        optionExplanations =
          listOf(
            "Incorrect — divides by open length l₁ = 80 cm instead of closed length l₂ = 60 cm (6 × 20/80 = 1.5 Ω).",
            "Correct — r = 6.0 × (80.0 − 60.0) / 60.0 = 2.0 Ω.",
            "Incorrect — computes R × (l₂ / l₁) = 6 × 60/80 = 4.5 Ω.",
            "Incorrect — uses R × l₂ / (l₁ − l₂) = 6 × 60/20 = 18.0 Ω (inverting the ratio!).",
          ),
        sourceBasis = "Original WAEC WASSCE-style practical item aligned with WAEC Paper 2/3 (Potentiometer Internal Resistance).",
      ),
    )
}
