package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 13:
 * Current Electricity, Internal Resistance, Meters & Conduction in Liquids/Gases.
 * Closes the Electrolysis / Conduction through Liquids & Gases syllabus gap against
 * JAMB UTME (Sections 24 & 26) and WAEC WASSCE (Section IV: Current Electricity & Electrolysis).
 */
object PhysicsTopic13Circuits {

  val lesson: Lesson =
    Lesson(
      id = "phys_13_circuits_emf",
      moduleId = "phys_mod_4",
      subjectId = "physics",
      title = "Current Electricity, Internal Resistance & Meters",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 24 & 26 • WAEC Sec. IV Current Electricity, Meters & Electrolysis",
      prerequisites = listOf("phys_01_units", "phys_12_electrostatics_capacitors"),
      dependencySummary =
        "Extends charge Q, potential difference V, and electrostatic work W = qV (Topic 12) to steady DC current, primary/secondary cells, Ohm's law, internal resistance, bridge/potentiometer null circuits, meter conversions, kWh billing, and Faraday's laws of electrolysis.",
      learningOutcomes =
        listOf(
          "Relate electric current to charge and drift velocity (I = Q/t = nAve), distinguish EMF from terminal p.d., and compare primary cells vs secondary accumulators.",
          "Apply Ohm's law, distinguish ohmic vs non-ohmic I–V curves, calculate resistivity R = ρL/A (including wire-stretching n²R), and explain temperature effects.",
          "Solve series/parallel/mixed resistor networks, potential dividers, and internal resistance E = I(R + r), including Paper 3 V–I and 1/I–R graphs.",
          "Balance Wheatstone and metre bridges (X/R = l/(100−l)) and explain why null-point potentiometers measure true EMF superiorly.",
          "Calculate shunt resistance R_s (ammeter) and multiplier resistance R_m (voltmeter) to convert sensitive moving-coil galvanometers.",
          "Compute electrical energy/power (P = IV = I²R = V²/R), size domestic 3-pin plug fuses, calculate kWh electricity bills, and apply Faraday's laws of electrolysis plus low-pressure gas conduction.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 24 (Current Electricity: Cells, Ohm's Law, Resistance, Internal Resistance, Bridges, Potentiometer, Meters & Electrical Energy) & Sec. 26 (Conduction Through Liquids & Gases)",
          waecSection = "WAEC WASSCE Physics Sec. IV (Current Electricity, Direct Current Circuits, Electrolysis & Discharge Tubes) + Paper 3 Practical",
          jambObjectives =
            listOf(
              "Compare simple voltaic, Leclanché, Daniell, and lead-acid cells (polarisation, local action, depolariser, amalgamation) and distinguish EMF from terminal p.d.",
              "Apply Ohm's law, resistivity R = ρL/A, wire stretching ratios, series/parallel networks, and cell internal resistance E = I(R + r).",
              "Solve Wheatstone bridge, metre bridge, and potentiometer problems; calculate ammeter shunts and voltmeter multipliers.",
              "Evaluate electrical energy, power, transmission losses (I²R), fuse ratings, and DISCO kWh electricity tariffs.",
              "Apply Faraday's 1st & 2nd laws of electrolysis (m = ZIt), describe electroplating & voltameters, and explain conduction in low-pressure gas discharge tubes.",
            ),
          waecObjectives =
            listOf(
              "Define current (Ampere), EMF, terminal p.d., lost volts, resistivity, electrochemical equivalent (ECE), and non-ohmic conductors with labelled I–V curves.",
              "Draw circuit diagrams for Ohm's law, internal resistance determination, metre bridge, potentiometer comparison (E₁/E₂ & r), and galvanometer conversions.",
              "Distinguish metallic electronic conduction from electrolytic ionic conduction and gaseous ionisation in discharge tubes.",
              "Explain domestic wiring ring/parallel circuits, earthing safety, high-voltage AC power transmission efficiency, and bulb brightness comparisons.",
            ),
          overlapSummary =
            "Both syllabuses heavily examine simple-cell defects (polarisation vs local action), resistivity scaling, series/parallel resistors with internal resistance E = I(R+r), potentiometer zero-current advantage, shunt/multiplier meter conversions, kWh utility billing, fuse sizing, and Faraday's laws of electrolysis.",
          jambSpecificFocus =
            "Fast calculation ratios (doubling wire length by stretching gives 4R!), series vs parallel bulb power comparisons, fuse sizing (P/V), kWh tariffs, Faraday m = ZIt & copper–silver equivalent proportions, and shunt/multiplier calculations.",
          waecSpecificFocus =
            "Precise definitions of EMF vs p.d., neat labelled circuit schematics (including protective series resistors & rheostats), simple cell defects & remedies, non-ohmic I–V sketches (filament bulb, diode, electrolyte), and Paper 2 derivations of series/parallel resistors and potentiometer formulas.",
          waecPracticalFocus =
            "WAEC Paper 3 Electricity Practicals: (1) Potentiometer EMF & internal resistance (check jockey makes clean tap, open key between readings to prevent heating & battery run-down, balance near middle 30–70 cm), (2) Metre bridge (reverse X & R to cancel end errors), (3) Ohm's law & EMF graph (V vs I gives slope = −r, intercept = E; or R vs 1/I gives intercept = −r). Always verify zero error on ammeter/voltmeter and clean wire terminals with sandpaper!",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 24 & 26: Current Electricity & Conduction in Liquids/Gases)",
              "WAEC WASSCE Physics Syllabus (Section IV: Current Electricity, Electrolysis & Paper 3 Practical Guide)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Current Electricity & Electrolysis)",
              "Abbott, A. F. — Ordinary Level Physics & Nelkon, M. — Principles of Physics (DC Circuits)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Electromotive Force (EMF, E)",
            definition = "Total chemical/mechanical energy converted into electrical energy per unit coulomb pushed completely round the entire circuit (both internal cell and external load), equal to open-circuit p.d.",
            simpleMeaning = "Full open-circuit voltage pump rating of a cell before current drops it.",
            examUsage = "Measured accurately by a potentiometer (draws I = 0); always E = V + Ir.",
          ),
          VocabularyEntry(
            term = "Lost Volts (Ir) & Internal Resistance (r)",
            definition = "Opposing chemical/electrolyte resistance r inside a cell itself that wastes voltage Ir internally whenever current I flows, making terminal p.d. V = E − Ir smaller than EMF.",
            simpleMeaning = "Internal friction inside a battery that steals part of its voltage under load.",
            examUsage = "On V vs I graph, y-intercept = E and magnitude of negative slope = r!",
          ),
          VocabularyEntry(
            term = "Polarisation & Local Action",
            definition = "Two simple voltaic cell defects: Polarisation is hydrogen bubbles insulating the copper plate (cured by depolariser MnO₂); Local Action is zinc corrosion from impurities (cured by amalgamating zinc with mercury).",
            simpleMeaning = "Gas choking the + electrode vs chemical fizz eating the − zinc plate.",
            examUsage = "Depolariser (MnO₂) fixes polarisation; Amalgamation (mercury) fixes local action!",
          ),
          VocabularyEntry(
            term = "Resistivity (ρ)",
            definition = "Material-dependent electrical resistance per unit length and cross-sectional area (ρ = R A / L), measured in ohm-metres (Ω m); independent of wire length or thickness.",
            simpleMeaning = "Inherent electrical 'stickiness' of a substance (silver/copper low, nichrome high).",
            examUsage = "Does NOT change if you cut or stretch a copper wire at fixed temperature!",
          ),
          VocabularyEntry(
            term = "Potentiometer",
            definition = "A null-deflection uniform slide-wire instrument that balances an unknown EMF against a variable fraction of a driver voltage while drawing ZERO current at balance.",
            simpleMeaning = "Slide-wire precision voltage comparer that steals zero current from the test cell.",
            examUsage = "E₁ / E₂ = l₁ / l₂ and internal resistance r = R(l₁ − l₂)/l₂.",
          ),
          VocabularyEntry(
            term = "Shunt & Multiplier",
            definition = "A Shunt is a very low resistor wired in PARALLEL with a galvanometer to build an ammeter; a Multiplier is a very high resistor wired in SERIES to build a voltmeter.",
            simpleMeaning = "Shunt bypasses big current around coil; Multiplier holds back big voltage.",
            examUsage = "R_s = (I_g R_g)/(I − I_g) parallel   |   R_m = (V / I_g) − R_g series.",
          ),
          VocabularyEntry(
            term = "Kilowatt-Hour (kWh)",
            definition = "Commercial unit of electrical energy equal to running a 1,000 W (1 kW) appliance steadily for 1 hour (3,600 s), equal to 3.6 × 10⁶ J (3.6 MJ).",
            simpleMeaning = "One utility billing 'unit' on a prepaid DISCO electricity meter.",
            examUsage = "kWh = (Watts / 1,000) × Hours. It measures ENERGY, NEVER power!",
          ),
          VocabularyEntry(
            term = "Electrochemical Equivalent (Z)",
            definition = "Mass of an element liberated or deposited at an electrode during electrolysis when 1 Coulomb (1 A for 1 s) passes through the electrolyte (Z = m / It, unit kg C⁻¹ or g C⁻¹).",
            simpleMeaning = "Grams of copper or silver plated onto the cathode per coulomb of charge.",
            examUsage = "Faraday's 1st Law: m = Z I t.",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Electric Current, Drift Velocity, EMF & Primary vs Secondary Cells",
            explanation =
              "**Electric Current (`I`)** is the rate of flow of electric charge past a cross-section: **`I = Q / t`** (`1 Ampere = 1 C s⁻¹`), related to free-electron number density `n`, cross-section `A`, and drift speed `v_d` by **`I = n A v_d e`** (`~0.1 mm s⁻¹` in copper wires even though the electric field propagates near light speed!). By historical convention, current arrow points from `+` to `−`, **OPPOSITE** to electron flow (`− → +`).\n\n" +
                "**EMF (`E`) vs Terminal Potential Difference (`V`)**:\n" +
                "• **EMF (`E`)**: Total work done per coulomb driving charge around the **complete** circuit (`E = V + I r`), equal to terminal voltage ONLY on **open circuit (`I = 0`)**.\n" +
                "• **Terminal p.d. (`V`)**: Work done per coulomb driving current across the **external** load (`V = I R`). During normal discharge `V < E`; while RECHARGING an accumulator, charging p.d. **`V_charge = E + I r > E`**!\n\n" +
                "**Simple Voltaic, Dry Leclanché & Secondary Accumulator Cells**:\n" +
                "• **Simple Cell (Zn in dilute H₂SO₄ with Cu plate, `E ≈ 1.0 V`)** suffers TWO fatal defects: (1) **Polarisation** (hydrogen gas bubbles cling to the copper anode, insulating it & creating a reverse back-EMF — remedied mechanically by brushing OR chemically using a **depolariser** like potassium dichromate or **manganese(IV) oxide `MnO₂`** in a **Leclanché cell**, `E ≈ 1.5 V`!); (2) **Local Action** (carbon/iron impurities inside commercial zinc form tiny short-circuited mini-cells that eat zinc even on open circuit — cured by **amalgamating** the zinc with a shiny coat of **mercury**!).\n" +
                "• **Primary Cells** (Voltaic, Daniell `1.1 V`, dry/wet Leclanché `1.5 V`): irreversible chemistry, high `r`, discarded when spent. **Secondary Cells / Accumulators** (Lead–Acid `2.0 V/cell` — `PbO₂ (+)` / `Pb (−)` in `H₂SO₄`, `S.G. ≈ 1.25–1.28`; Nickel–Iron NiFe `1.2 V`; Lithium-ion): **reversible** chemical reactions, ultra-low internal resistance `r`, deliver huge starter currents!",
            keyFormula = "I = \\frac{Q}{t} = n A v_d e   |   E = V + I r   |   V_{\\text{charge}} = E + I r",
            examTip =
              "**MnO₂ fixes Polarisation** (eats hydrogen bubbles in Leclanché cells); **Mercury Amalgamation fixes Local Action** (seals zinc impurities)! Never swap those two remedies!",
            mechanismWhyHow =
              "Notice why a car uses a Lead–Acid battery (`r ≈ 0.01 Ω`) instead of eight 1.5 V torch cells in series (`r ≈ 4 Ω`): torch cells also total 12 V, yet their internal resistance limits max short-circuit current to `12/4 = 3 A` — far below the 200 A needed to crank a car starter motor!",
            examIntelligence =
              "WAEC frequently tests why lead-acid state-of-charge is checked with a **hydrometer** (acid specific gravity falls toward 1.15 when discharged and rises back to ~1.25–1.28 when fully charged)!",
            recap =
              "I = Q/t = nAve (conventional +→−). Primary cells cannot be recharged cleanly: Polarisation fixed by MnO₂ depolariser; Local Action fixed by Hg amalgamation. Secondary lead-acid cells have very low r.",
            keyDistinctions =
              listOf(
                "Polarisation (H₂ bubbles on Cu → cured by MnO₂ / K₂Cr₂O₇ depolariser) vs Local Action (Zn impurities corroded → cured by mercury amalgamation).",
                "Primary cells (Leclanché/Daniell — irreversible, higher r) vs Secondary accumulators (Lead-acid / NiFe / Li-ion — reversible, very low r).",
                "Discharging cell (V = E − Ir < E) vs Charging accumulator (V_terminal = E + Ir > E).",
              ),
            examTestAngles =
              listOf(
                "Compute charge Q = It or total number of electrons N = It / e flowing past a cross-section.",
                "Match simple-cell defects (polarisation vs local action) to their exact chemical remedies.",
                "Distinguish EMF from terminal p.d. and calculate terminal voltage when recharging an accumulator.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a simple voltaic cell, hydrogen gas bubbles collecting on the copper plate raise internal resistance and reduce output EMF. What is this defect called, and what substance removes it in a dry Leclanché cell?",
                  options = listOf(
                    "Local action — removed by amalgamating copper with mercury",
                    "Polarisation — removed by manganese(IV) oxide (MnO₂)",
                    "Polarisation — removed by mercury amalgamation",
                    "Local action — removed by ammonium chloride paste",
                  ),
                  correctIndex = 1,
                  hint = "Hydrogen bubbles cause 'polarisation'; an oxidising depolariser turns H₂ into harmless water.",
                  explanation = "Polarisation is caused by hydrogen gas coating the positive plate; manganese(IV) oxide (MnO₂) acts as an oxidising depolariser converting hydrogen into water.",
                  optionExplanations =
                    listOf(
                      "Incorrect — local action occurs on the zinc plate due to metallic impurities, cured by amalgamating zinc (not copper).",
                      "Correct — hydrogen bubble buildup is Polarisation, eliminated by MnO₂ depolariser in a Leclanché cell.",
                      "Incorrect — mercury amalgamation fixes local action on zinc, NOT polarisation!",
                      "Incorrect — NH₄Cl serves as the Leclanché electrolyte, whereas MnO₂ serves as the depolariser.",
                    ),
                ),
                MicroDrill(
                  prompt = "A steady current of 3.2 A flows through a copper wire for 5.0 seconds. Taking elementary charge e = 1.6 × 10⁻¹⁹ C, how many electrons pass a cross-section of the wire during this time?",
                  options = listOf(
                    "1.0 × 10¹⁹",
                    "2.0 × 10¹⁹",
                    "1.0 × 10²⁰",
                    "1.6 × 10²⁰",
                  ),
                  correctIndex = 2,
                  hint = "First compute Q = I × t = 3.2 × 5.0 = 16 C, then divide by e = 1.6 × 10⁻¹⁹ C!",
                  explanation = "Total charge Q = I t = 3.2 × 5.0 = 16.0 C. Number of electrons N = Q / e = 16.0 / (1.6 × 10⁻¹⁹) = 1.0 × 10²⁰ electrons.",
                  optionExplanations =
                    listOf(
                      "Incorrect — power-of-ten slip (uses Q = 1.6 C instead of 16.0 C).",
                      "Incorrect — divides I = 3.2 A by e without multiplying by time t = 5.0 s.",
                      "Correct — Q = 3.2 × 5.0 = 16 C ⇒ N = 16 / (1.6 × 10⁻¹⁹) = 1.0 × 10²⁰ electrons.",
                      "Incorrect — multiplies or keeps residual factor 1.6 instead of cancelling 16 / 1.6 = 10.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Ohm's Law, Non-Ohmic Graphs, Resistivity & Wire Stretching",
            explanation =
              "**Ohm's Law**: The electric current `I` flowing through a metallic conductor is directly proportional to the potential difference `V` across its ends, provided **temperature and all other physical conditions stay CONSTANT**: **`V = I R`** (`R = V / I`, in **Ohms Ω**). Notice **`R` is constant ONLY for Ohmic conductors** (constant-temperature copper/eureka wires, CuSO₄ with Cu electrodes → straight line through origin on `I–V` or `V–I` graph!).\n" +
                "**Non-Ohmic Conductors** (do NOT obey constant `V/I` proportionality): **filament bulb** (`I–V` bends flatter as rising `T` increases `R`), **semiconductor p–n diode** (zero current in reverse, steep turn-on in forward), **dilute H₂SO₄ voltameter** (stays zero until overcoming ~1.7 V back-EMF), **NTC thermistor**, and **neon gas lamp**.\n\n" +
                "**Factors Determining Resistance (`R`) of a Wire**:\n" +
                "• Directly proportional to length `L`, inversely proportional to cross-sectional area `A = π r² = π d² / 4`:\n" +
                "  **`R = (ρ L) / A = (4 ρ L) / (π d²)`**, where **`ρ`** (`rho`, unit **`Ω m`**) is **electrical resistivity** (and conductivity `σ = 1 / ρ`, unit `Ω⁻¹ m⁻¹`).\n" +
                "• **TWO CLASSIC DIAMETER & STRETCHING TRAPS (GUARANTEED JAMB EXAMINER FAVOURITES!)**:\n" +
                "  1. *Two separate wires of SAME material & SAME length, one with TWICE the diameter (`2d`)*: `A` multiplies by `2² = 4` ⇒ resistance drops to **`R / 4`**!\n" +
                "  2. *STRETCHING / drawing a single wire cleanly to `n` times its original length (`L' = n L`) without losing volume*: volume `V_vol = A L` stays constant, so `A` MUST shrink to **`A / n`** ⇒ **`R' = ρ(nL)/(A/n) = n² R`**! Stretch to **2× length ⇒ 4× resistance**; stretch to **3× length ⇒ 9× resistance**!\n\n" +
                "**Effect of Temperature**: Metals/alloys get **MORE resistive** as temperature climbs (`R_θ = R₀(1 + αθ)` — vibrating lattice ions scatter electrons harder!); **carbon, semiconductors & electrolytes** get **LESS resistive** as heat frees extra charge carriers!",
            keyFormula = "V = I R   |   R = \\frac{\\rho L}{A} = \\frac{4 \\rho L}{\\pi d^2}   |   R_{\\text{stretched}} = n^2 R_0",
            examTip =
              "Be careful! On an `I` (y-axis) vs `V` (x-axis) graph, slope = `I/V = 1/R` (NOT `R`!). Only on a `V` (y) vs `I` (x) graph is slope = `R`! And if a wire is **STRETCHED** `n×`, resistance scales by **`n²`**!",
            mechanismWhyHow =
              "Why does stretching copper make it 4× more resistive instead of 2×? Because pulling the wire twice as long SIMULTANEOUSLY squeezes its cross-section down to half area so total copper volume remains identical—giving `2 / (½) = 4×` resistance!",
            examIntelligence =
              "Contrast temperature trends carefully in JAMB: heating a **copper wire** INCREASES `R`, whereas heating a **silicon thermistor or salt electrolyte** DECREASES `R`!",
            recap =
              "V = IR at constant T. Ohmic = straight line through origin; Bulb/Diode/Electrolyte = non-ohmic. R = ρL/A (ρ in Ω m). Doubling diameter cuts R to ¼; stretching wire n× multiplies R by n². Heat raises metal R, lowers semiconductor R.",
            keyDistinctions =
              listOf(
                "Ohmic (metal at fixed T, Cu/CuSO₄) vs Non-ohmic (filament bulb, diode, thermistor, acid voltameter).",
                "Slope of V vs I (= R) vs Slope of I vs V (= 1/R).",
                "Separate wire of 2× diameter & same L (R → R/4) vs Single wire STRETCHED to 2× length (R → 4R).",
                "Resistance R (depends on L, A, material, T) vs Resistivity ρ (depends ONLY on material & T).",
              ),
            examTestAngles =
              listOf(
                "Compute resistivity ρ = RA/L (Watch unit conversions: mm² → ×10⁻⁶ m²!).",
                "Compare resistances when stretching a wire or doubling diameter at fixed length.",
                "Identify correct I–V sketches for filament lamp, diode, and Ohmic wire.",
                "Predict how heating affects copper vs carbon/semiconductor/electrolyte resistance.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A uniform nichrome wire of resistance 5.0 Ω is drawn uniformly through a die until its length is TRIPLED (3L) while keeping its total volume and temperature unchanged. What is its new resistance?",
                  options = listOf("15.0 Ω", "45.0 Ω", "1.67 Ω", "0.56 Ω"),
                  correctIndex = 1,
                  hint = "Constant volume A' L' = A L means tripling length shrinks area to A/3, so R' = n² R!",
                  explanation = "Stretching the wire to 3L forces its cross-sectional area down to A/3. Thus R' = ρ(3L)/(A/3) = 9 (ρL/A) = 9 × 5.0 = 45.0 Ω.",
                  optionExplanations =
                    listOf(
                      "Incorrect — multiplies 3 × 5.0 = 15 Ω, forgetting that stretching also narrows cross-sectional area A to A/3.",
                      "Correct — stretching n = 3× scales resistance by n² = 9: 9 × 5.0 = 45.0 Ω.",
                      "Incorrect — divides 5.0 / 3 instead of scaling up.",
                      "Incorrect — divides by 9 instead of multiplying by 9.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which statement correctly contrasts how a steady temperature rise affects a pure copper wire versus a semiconductor thermistor?",
                  options = listOf(
                    "Both decrease in resistance cleanly",
                    "Copper decreases in resistance; thermistor increases",
                    "Copper increases in resistance; thermistor decreases",
                    "Both stay strictly constant if Ohm's law holds",
                  ),
                  correctIndex = 2,
                  hint = "Lattice vibrations impede metals when heated, whereas thermal energy frees extra charge carriers inside semiconductors.",
                  explanation = "Heating copper intensifies lattice vibrations that scatter electrons more frequently, raising R. Heating an NTC semiconductor thermistor liberates many more electron–hole pairs, sharply lowering R.",
                  optionExplanations =
                    listOf(
                      "Incorrect — metallic conductors like copper always increase in resistance when heated.",
                      "Incorrect — swaps the temperature behaviour of metals and semiconductors.",
                      "Correct — metals have positive temperature coefficient (R ↑ with T); intrinsic semiconductors have negative temperature coefficient (R ↓ with T).",
                      "Incorrect — Ohm's law explicitly assumes constant temperature; resistance is not temperature-independent.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Resistor Networks, Internal Resistance (E = I(R+r)) & Power Transfer",
            explanation =
              "**Resistor Combinations**:\n" +
                "• **Series** (same current `I`, voltages divide directly `V₁/V₂ = R₁/R₂`): **`R_eq = R₁ + R₂ + R₃`** (larger than largest). **Potential Divider**: across `R₂` in series with `R₁`: **`V₂ = V_in × R₂ / (R₁ + R₂)`**.\n" +
                "• **Parallel** (same voltage `V`, currents divide inversely `I₁/I₂ = R₂/R₁`): **`1/R_eq = 1/R₁ + 1/R₂`** (for two: **`R_eq = (R₁ R₂) / (R₁ + R₂)`**, smaller than smallest; for `n` identical resistors `R` in parallel: `R_eq = R / n`).\n\n" +
                "**Real Cell with Internal Resistance (`r`)**:\n" +
                "• Total resistance `= R_ext + r`, so total current **`I = E / (R_ext + r)`** ⇒ **`E = I R_ext + I r = V + I r`**.\n" +
                "• **Two-Experiment Simultaneous Trick**: When unknown `E` and `r` feed load `R₁` giving `I₁` and load `R₂` giving `I₂`, simply write **`E = I₁(R₁ + r) = I₂(R₂ + r)`** and solve directly!\n" +
                "• **Cells in Series vs Parallel**: `n` cells `(E, r)` in **series aiding** give `nE` and `nr` (watch if ONE cell is accidentally **reversed**: net EMF drops by `2E` while `nr` STILL ADDS — `r_total = nr`!). Identical cells in **parallel** keep EMF = `E` while internal resistance shrinks to **`r / n`**!\n" +
                "• **Maximum Power Transfer & Paper 3 Graphs**: Power delivered to load `P = I² R_ext = E² R / (R + r)²` reaches its **MAXIMUM** (`E² / 4r`, at 50% efficiency!) when **`R_ext = r`**. Plotting `V` (y) vs `I` (x) gives slope `= −r`, y-intercept `= E`; plotting `1/I` (y) vs `R` (x) gives slope `= 1/E`, y-intercept `= r/E`.",
            keyFormula = "E = I(R + r) = V + I r   |   V_{\\text{div}} = V_{\\text{in}}\\frac{R_2}{R_1+R_2}   |   P_{\\max}\\text{ at } R = r",
            examTip =
              "If one cell out of `N` identical cells in series is put in BACKWARDS, subtract **2E** (not 1E!) from `N E` — because it both stops adding `+E` AND opposes by `−E` — while **total internal resistance `N r` STILL ADDS!**",
            mechanismWhyHow =
              "Why does total internal resistance still add when a battery is wired backwards? Current still pushes physically through the chemicals of that reversed cell—you pay the `Ir` resistance toll even though its chemical reaction fights the flow!",
            examIntelligence =
              "For parallel resistors (`6 Ω || 3 Ω = 2 Ω`), current splits in inverse ratio (`I_3Ω` gets `6/(6+3) = ⅔` of total current while `I_6Ω` gets `⅓`!).",
            recap =
              "Series resistors add (same I); Parallel adds reciprocally (same V, inverse I split). E = I(R+r) = V + Ir; reversed series cell costs 2E while r adds; max load power occurs at R = r.",
            keyDistinctions =
              listOf(
                "Series resistors (R_eq = R₁+R₂, V divides as R) vs Parallel resistors (1/R_eq = 1/R₁+1/R₂, I divides as 1/R).",
                "Open-circuit terminal p.d. (I = 0 ⇒ V = E) vs Short-circuit current (R = 0 ⇒ V = 0, I_max = E/r).",
                "Identical cells in series (nE, nr) vs Identical cells in parallel (E, r/n).",
              ),
            examTestAngles =
              listOf(
                "Solve mixed series–parallel resistor loops including cell internal resistance r.",
                "Find E and r from two (I, R) or (V, I) pairs or a straight-line V vs I graph.",
                "Compute net EMF of 4 cells in series with one cell connected in opposition (4 − 2 = 2 cells' EMF, r = 4r).",
                "Identify maximum external power condition R_ext = r.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A battery supplies 0.60 A through a 4.0 Ω resistor, and 0.40 A through a 7.0 Ω resistor when the first resistor is replaced. Calculate its EMF E and internal resistance r.",
                  options = listOf(
                    "E = 3.0 V, r = 1.0 Ω",
                    "E = 3.6 V, r = 2.0 Ω",
                    "E = 2.4 V, r = 0.5 Ω",
                    "E = 4.0 V, r = 2.0 Ω",
                  ),
                  correctIndex = 1,
                  hint = "Equate E = I₁(R₁ + r) = I₂(R₂ + r): 0.60(4.0 + r) = 0.40(7.0 + r).",
                  explanation = "0.6(4 + r) = 0.4(7 + r) ⇒ 2.4 + 0.6r = 2.8 + 0.4r ⇒ 0.2r = 0.4 ⇒ r = 2.0 Ω. Then E = 0.6(4.0 + 2.0) = 3.6 V (check: 0.4 × 9.0 = 3.6 V ✓!).",
                  optionExplanations =
                    listOf(
                      "Incorrect — gives E / (4 + 1) = 0.60 A, yet 3.0 / (7 + 1) = 0.375 A (fails second reading).",
                      "Correct — both circuits match cleanly: 3.6 / (4 + 2) = 0.60 A and 3.6 / (7 + 2) = 0.40 A.",
                      "Incorrect — ignores internal resistance on first reading (2.4 / 4.0 = 0.60 A).",
                      "Incorrect — algebra slip when expanding simultaneous brackets.",
                    ),
                ),
                MicroDrill(
                  prompt = "Four identical cells, each of EMF 1.5 V and internal resistance 0.5 Ω, are wired in SERIES, except ONE cell is accidentally connected in opposition (reversed). What are the net EMF and total internal resistance of the bank?",
                  options = listOf(
                    "EMF = 4.5 V, r = 1.0 Ω",
                    "EMF = 3.0 V, r = 2.0 Ω",
                    "EMF = 3.0 V, r = 1.0 Ω",
                    "EMF = 4.5 V, r = 2.0 Ω",
                  ),
                  correctIndex = 1,
                  hint = "Three forward (+1.5 V) minus one reversed (−1.5 V) = net 2 × 1.5 V; internal resistances ALWAYS add regardless of polarity!",
                  explanation = "Net EMF = (3 × 1.5) − 1.5 = 3.0 V. All four internal resistors oppose current, so r_total = 4 × 0.5 = 2.0 Ω!",
                  optionExplanations =
                    listOf(
                      "Incorrect — drops only 1.5 V instead of subtracting the reversed cell (−1.5 V), and fails to add all 4 internal resistances.",
                      "Correct — net EMF = 4.5 − 1.5 = 3.0 V, while all four internal resistances add to 4 × 0.5 = 2.0 Ω.",
                      "Incorrect — incorrectly subtracts the reversed cell's internal resistance too.",
                      "Incorrect — treats the reversed cell as dead (0 V) rather than actively opposing (−1.5 V).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Wheatstone Bridge, Metre Bridge & Null-Deflection Potentiometer",
            explanation =
              "**Wheatstone Bridge**: Four resistors (`P, Q, R, S`) arranged in a diamond loop with battery across one diagonal and sensitive centre-zero galvanometer `G` across the middle. When `G` reads **ZERO (null balance)**, both middle junctions sit at equal potential so:\n" +
                "• **`P / Q = R / S`** (equivalently `P S = Q R`). Completely **independent** of supply voltage and galvanometer resistance! Switching positions of battery and galvanometer preserves balance.\n\n" +
                "**Metre Bridge (Slide-Wire Wheatstone Bridge)**: Replaces two arms with a 100 cm uniform resistance wire stretched over a metre rule (`X` in left gap, known standard `R` in right gap). Sliding jockey to balance point `l` cm from left (`100 − l` cm on right) gives:\n" +
                "• **`X / R = l / (100 − l)`** ⇒ **`X = R × l / (100 − l)`**.\n" +
                "• **Paper 3 Precautions**: choose known `R` so balance point `l` falls between **30 cm and 70 cm** (minimises end & scale percentage errors), tap jockey gently (never scrape uniform wire!), and interchange `X` & `R` to average away contact/end resistance errors.\n\n" +
                "**Potentiometer (`V = k l`)**: A steady driver battery pushes constant current through a 100 cm (or longer) uniform high-resistivity wire `AB`, making p.d. strictly proportional to length (`V ∝ l`). At null deflection, the test cell draws **ZERO current (`I = 0`)**:\n" +
                "• **Why Potentiometer > Voltmeter for EMF**: Even a good moving-coil voltmeter draws tiny current `I`, making it read `V = E − I r < E`. A balanced potentiometer draws **`I = 0`**, so lost volts `I r = 0` and it measures the **EXACT true EMF `E`** (acts like a voltmeter of infinite resistance!)!\n" +
                "• **Two Standard Formulas**: Comparing EMFs **`E₁ / E₂ = l₁ / l₂`**; measuring cell internal resistance **`r = R (l₁ − l₂) / l₂`** (where `l₁` is open-key balance length ∝ `E`, and `l₂` is closed-key balance length ∝ `V` across external `R`!).",
            keyFormula = "\\frac{X}{R} = \\frac{l}{100 - l}   |   \\frac{E_1}{E_2} = \\frac{l_1}{l_2}   |   r = R\\left(\\frac{l_1 - l_2}{l_2}\\right)",
            examTip =
              "For a potentiometer to balance ANY test cell of EMF `E_test`, the **driver battery EMF `E_driver` MUST be strictly GREATER than `E_test`**, and BOTH positive terminals MUST join at the **same zero end A**!",
            mechanismWhyHow =
              "If a potentiometer wire gives NO balance point (galvanometer kicks the SAME way at both ends 0 cm and 100 cm), there are only two causes in WAEC exams: either the test cell's polarity is connected **backwards** (+ to −), OR the **driver cell voltage is weaker** than the test cell!",
            examIntelligence =
              "Memorise the internal resistance balance ratio derivation for WAEC Paper 2: `E/V = (R+r)/R = l₁/l₂` ⇒ `1 + r/R = l₁/l₂` ⇒ `r = R(l₁ − l₂)/l₂`!",
            recap =
              "Wheatstone/Metre Bridge: X/R = l/(100−l) at null. Potentiometer: V ∝ l; draws ZERO current at balance so reads true E (better than voltmeter!). E₁/E₂ = l₁/l₂; r = R(l₁ − l₂)/l₂.",
            keyDistinctions =
              listOf(
                "Metre bridge (compares unknown R via fixed-span 100 cm wire, X/R = l/[100−l]) vs Potentiometer (compares Voltages/EMFs via V = kl at zero current).",
                "Voltmeter (draws finite current, reads V = E − Ir) vs Balanced Potentiometer (draws zero current, reads true E).",
                "Single direction kick at both ends of potentiometer (check reversed polarity OR weak driver cell < test EMF).",
              ),
            examTestAngles =
              listOf(
                "Compute unknown X (and detect if X and R are later swapped or shunted!) on a metre bridge.",
                "Explain why a potentiometer measures true EMF more accurately than a moving-coil voltmeter.",
                "Calculate cell internal resistance r from open/closed potentiometer balance lengths l₁ and l₂.",
                "Diagnose why a potentiometer fails to achieve a balance point.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a metre bridge experiment, unknown resistor X is placed in the left gap and a standard 12 Ω resistor in the right gap. Null balance occurs at 40.0 cm from the left end. What is the value of X?",
                  options = listOf("8.0 Ω", "12.0 Ω", "18.0 Ω", "30.0 Ω"),
                  correctIndex = 0,
                  hint = "Apply X / R = l / (100 − l) with l = 40.0 cm and (100 − l) = 60.0 cm.",
                  explanation = "X / 12 = 40.0 / (100 − 40.0) = 40 / 60 = 2/3 ⇒ X = 12 × (2/3) = 8.0 Ω.",
                  optionExplanations =
                    listOf(
                      "Correct — X = 12 × (40 / 60) = 8.0 Ω.",
                      "Incorrect — equal balance 12 Ω occurs only at the 50.0 cm midpoint.",
                      "Incorrect — inverts the length ratio: 12 × (60 / 40) = 18.0 Ω (valid if X were in the RIGHT gap!).",
                      "Incorrect — divides 12 by 0.40 without using (100 − l).",
                    ),
                ),
                MicroDrill(
                  prompt = "A test cell balances at l₁ = 75.0 cm on a potentiometer when its key is OPEN, and at l₂ = 60.0 cm when shunted across a 4.0 Ω resistor. Find the internal resistance r of the cell.",
                  options = listOf("0.80 Ω", "1.00 Ω", "1.25 Ω", "3.20 Ω"),
                  correctIndex = 1,
                  hint = "Substitute directly into r = R (l₁ − l₂) / l₂!",
                  explanation = "r = R (l₁ − l₂) / l₂ = 4.0 × (75.0 − 60.0) / 60.0 = 4.0 × (15.0 / 60.0) = 4.0 × 0.25 = 1.00 Ω.",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides by open length l₁ = 75 cm instead of closed length l₂ = 60 cm (4 × 15/75 = 0.80 Ω).",
                      "Correct — r = 4.0 × (75 − 60) / 60 = 1.00 Ω.",
                      "Incorrect — computes l₁ / l₂ = 75 / 60 = 1.25 without subtracting 1 or multiplying by R = 4.0 Ω.",
                      "Incorrect — uses R × (l₂ / l₁) directly.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Converting Galvanometers: Shunts, Multipliers & Kirchhoff's Laws",
            explanation =
              "A moving-coil galvanometer deflects linearly with tiny current (`I_g`, typically milliamperes) through its delicate copper coil of resistance `R_g`:\n\n" +
                "1. **Galvanometer → AMMETER (Measures LARGE Current `I`)**: Wire a **VERY LOW resistance SHUNT (`R_s`) IN PARALLEL** across the coil so nearly all current `(I − I_g)` bypasses the delicate coil safely while ONLY `I_g` passes through it!\n" +
                "   • Same p.d. across coil and shunt: **`I_g R_g = (I − I_g) R_s`** ⇒ **`R_s = (I_g R_g) / (I − I_g)`**.\n" +
                "   • Connected **IN SERIES** in circuits; an ideal ammeter has **ZERO resistance** so it adds no voltage drop.\n\n" +
                "2. **Galvanometer → VOLTMETER (Measures LARGE Voltage `V`)**: Wire a **VERY HIGH resistance MULTIPLIER (`R_m`) IN SERIES** with the coil to limit circuit current at full-scale voltage `V` strictly down to `I_g`!\n" +
                "   • Total series resistance `= R_g + R_m = V / I_g` ⇒ **`R_m = (V / I_g) − R_g`**.\n" +
                "   • Connected **IN PARALLEL** across loads; an ideal voltmeter has **INFINITE resistance** so it draws zero branch current.\n\n" +
                "**Kirchhoff's Two Circuit Laws (Multi-Loop Safety Check)**:\n" +
                "• **Kirchhoff's Current Law (1st Law — Conservation of Charge)**: At any junction, sum of currents entering equals sum leaving (**`Σ I_in = Σ I_out`**).\n" +
                "• **Kirchhoff's Voltage Law (2nd Law — Conservation of Energy)**: Round any closed loop, algebraic sum of EMFs equals sum of potential drops (**`Σ E = Σ I R`**).",
            keyFormula = "R_s = \\frac{I_g R_g}{I - I_g}\\text{ (Parallel)}   |   R_m = \\frac{V}{I_g} - R_g\\text{ (Series)}",
            examTip =
              "Notice the neat double duality: **AMMETER** = low **SHUNT** in **PARALLEL**, then wired in **SERIES** with load. **VOLTMETER** = high **MULTIPLIER** in **SERIES**, then wired in **PARALLEL** across load! Always convert `mA` to `A` (`× 10⁻³`)!",
            mechanismWhyHow =
              "Why does hooking a sensitive galvanometer of `R_g = 20 Ω` without a shunt across a 5 A circuit burn it instantly? At `I = 5 A`, current exceeds `I_g` (say 10 mA) by 500× (`I²R` heat jumps **250,000×**)! Adding `R_s ≈ 0.04 Ω` in parallel safely diverts 4.99 A around the coil.",
            examIntelligence =
              "Nearly every JAMB & WAEC paper includes either a numerical shunt/multiplier calculation (`I_g R_g = (I − I_g) R_s` or `V = I_g(R_g + R_m)`) OR asks why an ideal ammeter has zero resistance while an ideal voltmeter has infinite resistance.",
            recap =
              "Ammeter: tiny Shunt R_s = I_g R_g / (I − I_g) in PARALLEL. Voltmeter: huge Multiplier R_m = (V/I_g) − R_g in SERIES. Kirchhoff 1st = charge conservation (junctions); 2nd = energy conservation (loops).",
            keyDistinctions =
              listOf(
                "Shunt (very LOW resistance in PARALLEL with coil → Ammeter) vs Multiplier (very HIGH resistance in SERIES with coil → Voltmeter).",
                "Ideal Ammeter (R = 0, wired in series) vs Ideal Voltmeter (R = ∞, wired in parallel).",
                "Kirchhoff 1st Law (charge conservation at nodes) vs Kirchhoff 2nd Law (energy conservation around closed loops).",
              ),
            examTestAngles =
              listOf(
                "Calculate exact shunt resistance R_s in Ω to expand a milliammeter to an ammeter (1 A–10 A).",
                "Calculate exact series multiplier R_m in Ω to convert a galvanometer into a 5 V–50 V voltmeter.",
                "Apply Kirchhoff's junction law ΣI_in = ΣI_out at multi-branch circuit nodes.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A galvanometer of internal coil resistance R_g = 15 Ω gives full-scale deflection at I_g = 20 mA (0.020 A). What resistor must be connected, and how, to convert it into an ammeter reading up to 5.02 A?",
                  options = listOf(
                    "0.060 Ω in parallel (shunt)",
                    "0.060 Ω in series (multiplier)",
                    "235 Ω in series (multiplier)",
                    "3.75 Ω in parallel (shunt)",
                  ),
                  correctIndex = 0,
                  hint = "Shunt bypasses excess current I − I_g = 5.02 − 0.02 = 5.00 A in PARALLEL: R_s = (I_g R_g) / (I − I_g).",
                  explanation = "Coil p.d. at full scale = I_g R_g = 0.020 × 15 = 0.30 V. Shunt current = 5.02 − 0.020 = 5.00 A. Required parallel shunt R_s = 0.30 / 5.00 = 0.060 Ω.",
                  optionExplanations =
                    listOf(
                      "Correct — parallel shunt R_s = (0.020 × 15) / (5.02 − 0.02) = 0.30 / 5.00 = 0.060 Ω.",
                      "Incorrect — an ammeter resistor MUST go in PARALLEL, never series (series would increase total resistance and ruin the circuit!).",
                      "Incorrect — 235 Ω in series converts this meter into a 5.0 V voltmeter, not a 5 A ammeter!",
                      "Incorrect — divides R_g / I wrongly without scaling by I_g.",
                    ),
                ),
                MicroDrill(
                  prompt = "The same galvanometer (R_g = 15 Ω, I_g = 20 mA = 0.020 A) is now to be converted into a voltmeter measuring up to 10.0 V. What multiplier resistance R_m is needed in series?",
                  options = listOf("485 Ω", "500 Ω", "515 Ω", "185 Ω"),
                  correctIndex = 0,
                  hint = "Find total required resistance V / I_g = 10.0 / 0.020 = 500 Ω, then subtract coil resistance R_g!",
                  explanation = "Total resistance required at 10.0 V for 0.020 A is R_total = V / I_g = 10.0 / 0.020 = 500 Ω. Subtract R_g = 15 Ω: series multiplier R_m = 500 − 15 = 485 Ω.",
                  optionExplanations =
                    listOf(
                      "Correct — total series resistance 500 Ω minus coil resistance 15 Ω leaves R_m = 485 Ω.",
                      "Incorrect — 500 Ω is the TOTAL voltmeter resistance (R_m + R_g), forgetting to subtract the 15 Ω coil!",
                      "Incorrect — adds 15 Ω to 500 Ω instead of subtracting.",
                      "Incorrect — power-of-ten / arithmetic error in dividing 10.0 / 0.020.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Electrical Power, Bulb Brightness, Safety Fuses & kWh Utility Bills",
            explanation =
              "**Electrical Energy & Power Equations**:\n" +
                "• Work / Heat dissipated: **`W = Q V = I V t = I² R t = (V² / R) t`** (Joules).\n" +
                "• Power: **`P = W / t = I V = I² R = V² / R`** (Watts, `1 W = 1 J s⁻¹`).\n\n" +
                "**CLASSIC BULB BRIGHTNESS & TRANSMISSION LOSS TRAPS**:\n" +
                "1. **Series vs Parallel Bulbs (`100 W, 240 V` vs `40 W, 240 V`)**: First notice from `R = V_rated² / P_rated` that a `40 W` bulb has **HIGHER resistance** (`240²/40 = 1,440 Ω`) than a `100 W` bulb (`240²/100 = 576 Ω`)! In **PARALLEL (normal house mains, same `V`)**, `P = V²/R` so the **`100 W` bulb shines BRIGHTER**. If wired **IN SERIES (same current `I`)**, **`P = I² R`** — so the **`40 W` (higher-`R`) bulb steals more voltage and shines BRIGHTER!**\n" +
                "2. **High-Voltage Grid Transmission**: Stepping up voltage `k×` cuts line current to `I / k` for the same delivered power, cutting line heating **`P_loss = I² R_line` by `k²`**!\n\n" +
                "**Domestic Wiring, Fuses & Utility Meter Billing**:\n" +
                "• Houses wire lamps/sockets in **PARALLEL** at 230–240 V (independent switches + full voltage). **3-Pin Plug**: **Live (Brown, 230 V)** holds BOTH the fuse and ON/OFF switch (never in Neutral, or the casing stays live even switched off!); **Neutral (Blue, ~0 V)** completes return path; **Earth (Green/Yellow)** connects metal kettle/fridge body to ground so an accidental live-wire touch causes huge surge current that blows the fuse immediately!\n" +
                "• **Fuse Selection**: Calculate normal running current `I = P / V`, then select the standard cartridge fuse (`3 A, 5 A, 10 A, 13 A, 30 A`) slightly **ABOVE** `I`.\n" +
                "• **DISCO Prepaid Tariff Billing**: **`Energy (kWh) = (Watts / 1,000) × Hours`**, Cost = `kWh × Price/kWh`. Note **`1 kWh = 1,000 W × 3,600 s = 3.6 × 10⁶ J (3.6 MJ)`**!",
            keyFormula = "P = IV = I^2R = \\frac{V^2}{R}   |   \\text{kWh} = \\frac{\\text{W}}{1000} \\times \\text{h} = 3.6\\text{ MJ}",
            examTip =
              "**PARALLEL mains**: higher-wattage rated bulb (100 W, lower `R`) glows brighter! **SERIES chain**: LOWER-wattage rated bulb (40 W, HIGHER `R`) glows brighter! And **fuses & switches** ALWAYS sit on the **LIVE wire**!",
            mechanismWhyHow =
              "Why does Nigeria's 330 kV national grid step Kainji/Egbin generator voltages so high before crossing hundreds of kilometres to substations? Doubling line voltage 10× cuts transmission `I²R` copper heat loss 100-fold!",
            examIntelligence =
              "Watch kWh billing unit traps: total watts of ALL appliances summed (`4 × 60 W + 1,500 W`), divided by 1,000, multiplied by hours/day × number of days × ₦ tariff!",
            recap =
              "P = IV = I²R = V²/R. 40 W bulb has HIGHER R than 100 W bulb (glows brighter in series; 100 W brighter in parallel). Switches/fuses sit in LIVE wire. Choose fuse just above P/V. 1 kWh = 3.6 MJ.",
            keyDistinctions =
              listOf(
                "Parallel bulbs (same V ⇒ P = V²/R ⇒ higher-wattage rating brighter) vs Series bulbs (same I ⇒ P = I²R ⇒ lower-wattage rating brighter).",
                "Switch/Fuse placement (strictly LIVE brown wire) vs Earth safety wire (green/yellow bonded to metal chassis).",
                "kW (rate of power, 1,000 J/s) vs kWh (total energy unit = 3.6 × 10⁶ J).",
              ),
            examTestAngles =
              listOf(
                "Calculate monthly electricity bill in ₦ for mixed lamps/heaters/AC units at given tariff.",
                "Pick safest fuse rating (3 A, 5 A, 13 A, 30 A) from appliance wattage and mains voltage.",
                "Identify which rated bulb glows brighter when wired in series vs in parallel.",
                "Compute grid power loss P_loss = I²R_cable from transmitted power P_load and line voltage V.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 60 W, 240 V lamp and a 120 W, 240 V lamp are connected in SERIES across a 240 V supply. Which lamp has the higher resistance, and which glows brighter in this series connection?",
                  options = listOf(
                    "The 120 W lamp has higher resistance and glows brighter",
                    "The 60 W lamp has higher resistance and glows brighter",
                    "The 60 W lamp has higher resistance, but the 120 W lamp glows brighter",
                    "Both dissipate identical power because they carry equal current",
                  ),
                  correctIndex = 1,
                  hint = "First compare R = V²/P for each rated lamp; then in SERIES (same I), use P = I² R!",
                  explanation = "From R = V²/P: R_60 = 240²/60 = 960 Ω while R_120 = 240²/120 = 480 Ω, so the 60 W lamp has TWICE the resistance! In series both carry identical current I, so P = I²R makes the higher-resistance 60 W lamp dissipate twice as much power and glow BRIGHTER!",
                  optionExplanations =
                    listOf(
                      "Incorrect — higher rated wattage means LOWER resistance (R = V²/P), and lower R dissipates LESS power in series!",
                      "Correct — 60 W bulb has 960 Ω vs 480 Ω; in series (same I), P = I²R makes the 60 W bulb twice as bright!",
                      "Incorrect — correctly identifies R_60 > R_120, then forgets series current uses P = I²R.",
                      "Incorrect — equal current I gives unequal power I²R whenever resistances differ.",
                    ),
                ),
                MicroDrill(
                  prompt = "An apartment runs a 1,500 W deep freezer for 8 hours/day and five 20 W LED bulbs for 6 hours/day over 10 days. At ₦50 per kWh, what is the total electricity bill?",
                  options = listOf("₦6,000", "₦6,300", "₦6,600", "₦7,200"),
                  correctIndex = 1,
                  hint = "Compute kWh separately: Freezer = 1.5 kW × 8 h/d; LEDs = (5 × 20 = 100 W = 0.10 kW) × 6 h/d. Sum daily kWh × 10 days × ₦50!",
                  explanation = "Daily freezer = 1.5 kW × 8 h = 12.0 kWh. Daily LEDs = (5 × 0.020 kW) × 6 h = 0.60 kWh. Total daily = 12.6 kWh ⇒ 10-day energy = 126 kWh. Total bill = 126 × ₦50 = ₦6,300.",
                  optionExplanations =
                    listOf(
                      "Incorrect — includes only the deep freezer (120 kWh × ₦50 = ₦6,000), ignoring the 5 LED bulbs.",
                      "Correct — 10 × (12.0 + 0.6) = 126 kWh × ₦50 = ₦6,300.",
                      "Incorrect — miscalculates 5 × 20 W as 200 W (daily 1.2 kWh LEDs ⇒ 132 kWh).",
                      "Incorrect — multiplies LEDs for 12 hours instead of 6 hours.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Conduction Through Liquids (Electrolysis) & Gases (Discharge Tubes)",
            explanation =
              "**How Different States of Matter Conduct Electricity**:\n" +
                "• **Metals** conduct via **free electrons** (no chemical change; resistance rises with `T`).\n" +
                "• **Liquids / Electrolytes** (molten ionic salts, dilute acids, alkalis, aqueous salts such as `CuSO₄`, `AgNO₃`, acidified water) conduct via mobile **positive Cations** (drift to the negative **CATHODE**) and **negative Anions** (drift to the positive **ANODE**), always causing **chemical decomposition (electrolysis)**! Pure distilled water, kerosene, sugar solution, and ethanol are **non-electrolytes**. Resistance of electrolytes *decreases* as temperature rises (ions move faster).\n\n" +
                "**Faraday's Two Laws of Electrolysis**:\n" +
                "1. **First Law**: Mass `m` of an element liberated or deposited at an electrode is directly proportional to total electric charge `Q = I t` passed:\n" +
                "   **`m = Z Q = Z I t`**, where **`Z`** (`kg C⁻¹` or `g C⁻¹`) is the substance's **Electrochemical Equivalent (ECE)**.\n" +
                "2. **Second Law**: When the **SAME quantity of charge `Q`** flows through different electrolytes wired in series, masses deposited are directly proportional to their chemical equivalents (**`Molar mass / Valency`**): `m₁ / m₂ = (M₁ / z₁) / (M₂ / z₂)` (`1 Faraday = 96,500 C` liberates `1 mol / z`).\n" +
                "• **Industrial Applications**: **Electroplating** (always connect object to be plated as **CATHODE**, and pure plating metal e.g. Ag/Cu/Cr as **ANODE**!), copper **electro-refining**, aluminium extraction, and **copper voltameter** calibration of ammeters (`I = m / (Z t)`).\n\n" +
                "**Conduction Through Gases (Low-Pressure Discharge Tubes)**: Normal air at 760 mmHg is an insulator because heavy gas molecules collide too frequently for stray ions to gain ionising speed. Pumping gas down to **low pressure (`~10 → 0.01 mmHg`)** inside a glass tube with ~3 kV–10 kV enables **collision ionisation** → glowing positive column (**Neon signs**, sodium streetlamps, mercury/phosphor **fluorescent tubes**), **Crookes dark space**, and at ultra-low pressure (`< 0.001 mmHg`), **cathode rays** (fast electron beams casting sharp shadows & deflected by magnetic/electric fields!).",
            keyFormula = "m = Z Q = Z I t   |   \\frac{m_1}{m_2} = \\frac{M_1 / z_1}{M_2 / z_2}   \\quad (1\\text{ F} \\approx 96,500\\text{ C})",
            examTip =
              "**P-A-N-I-C** isn't needed—just remember for **ELECTROLYSIS & ELECTROPLATING**: **CAT**ions go to the **CATHODE (`−`)**, and the object to be plated is **ALWAYS the CATHODE** so positive metal ions deposit cleanly onto it! And in gases, **LOW pressure + HIGH voltage** enables conduction!",
            mechanismWhyHow =
              "Why do electrons not cause visible chemical breakdown inside a copper wire while ions do inside copper(II) sulphate? In copper metal, stationary `Cu²⁺` lattice ions pass electrons along cleanly like relay runners; in aqueous `CuSO₄`, whole `Cu²⁺` ions physically swim across the bath and plate as fresh solid copper onto the cathode!",
            examIntelligence =
              "Closes the JAMB Sec. 26 Conduction through Liquids & Gases syllabus slot completely: expect `m = Z I t` calculations, identifying charge carriers in metals/electrolytes/gases, cathode electroplating setup, and why low pressure is essential in gas discharge tubes!",
            recap =
              "Electrolytes conduct via cations (+→cathode) & anions (−→anode). Faraday 1st Law: m = ZIt (electroplating puts object on CATHODE). Gases require low pressure + high voltage to ionise (neon/fluorescent lamps & cathode rays).",
            keyDistinctions =
              listOf(
                "Charge carriers: Metals (free electrons only) vs Electrolytes (+ cations & − anions, chemical decomposition) vs Ionised Gases (+ ions & free electrons).",
                "Electroplating connections: Object to be plated = CATHODE (−) vs Dissolving pure plating bar = ANODE (+).",
                "Voltaic cell (chemical energy → electricity) vs Electrolytic voltameter (electricity → chemical deposition).",
                "Low-pressure discharge (glow lamps via collision ionisation) vs Atmospheric pressure gas (requires huge lightning/spark breakdown fields).",
              ),
            examTestAngles =
              listOf(
                "Compute mass deposited m = Z I t or calibrate steady current I = m / (Z t) with a voltameter.",
                "Identify which electrode holds the spoon/key during silver/copper electroplating.",
                "Contrast charge carriers in copper wire, aqueous CuSO₄, and low-pressure neon tube.",
                "Explain why reducing gas pressure lowers the breakdown voltage needed for continuous discharge glow.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A steady current of 2.5 A flows through a copper(II) sulphate voltameter for 20 minutes (1,200 s). Taking the electrochemical equivalent of copper as Z = 3.3 × 10⁻⁴ g C⁻¹, calculate the mass of copper deposited on the cathode.",
                  options = listOf("0.165 g", "0.990 g", "1.98 g", "0.0165 g"),
                  correctIndex = 1,
                  hint = "Convert 20 minutes strictly to seconds (1,200 s), find Q = I t, and multiply by Z!",
                  explanation = "Charge Q = I t = 2.5 A × 1,200 s = 3,000 C. Deposited mass m = Z Q = (3.3 × 10⁻⁴ g C⁻¹) × 3,000 C = 0.990 g.",
                  optionExplanations =
                    listOf(
                      "Incorrect — drops factor of 6 (uses incorrect time conversion).",
                      "Correct — Q = 2.5 × 1,200 = 3,000 C ⇒ m = 3.3×10⁻⁴ × 3,000 = 0.990 g.",
                      "Incorrect — doubles the calculated mass.",
                      "Incorrect — plugs t = 20 minutes directly into m = Z I t without converting to 1,200 seconds!",
                    ),
                ),
                MicroDrill(
                  prompt = "Why must a glass discharge tube (such as a neon advertising sign) be evacuated to LOW gas pressure before continuous electrical conduction glows brightly at moderate high voltage?",
                  options = listOf(
                    "Reducing pressure eliminates positive ions completely so only heat travels",
                    "Low pressure lengthens free path between collisions so electrons gain enough kinetic energy to ionise gas atoms",
                    "Gas at atmospheric pressure turns into a superconducting solid at room temperature",
                    "Evacuation converts gas molecules directly into copper metal filaments",
                  ),
                  correctIndex = 1,
                  hint = "At 1 atm, stray ions collide too soon before accelerating enough to knock electrons off gas atoms!",
                  explanation = "Lowering gas pressure increases the mean free path between molecules, letting stray electrons accelerate over a longer distance between collisions until they strike gas atoms fast enough to trigger sustained avalanche ionisation.",
                  optionExplanations =
                    listOf(
                      "Incorrect — gas conduction actively depends on generating BOTH positive ions and free electrons via collision ionisation.",
                      "Correct — longer mean free path at low pressure lets electrons gain the ionisation energy needed to sustain a luminous glow discharge.",
                      "Incorrect — atmospheric air remains an insulator up to ~30 kV/cm and never turns superconducting.",
                      "Incorrect — evacuation removes excess air molecules without altering chemical elements into metal filaments.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic13CircuitsPractice.workedExamples,
      scenarios = PhysicsTopic13CircuitsPractice.scenarios,
      misconceptions = PhysicsTopic13CircuitsPractice.misconceptions,
      guidedPractice = PhysicsTopic13CircuitsPractice.guidedPractice,
      masteryProject = PhysicsTopic13CircuitsPractice.masteryProject,
      cheatSheet = PhysicsTopic13CircuitsPractice.cheatSheet,
      labType = PracticalLabType.OHMS_CIRCUIT,
      labBrief =
        "Investigate all three current electricity benches below: (1) Series / Parallel DC & Internal Resistance Circuit (live schematic & lost volts), (2) Galvanometer Shunt / Multiplier & 100 cm Metre Bridge Null Bench, and (3) Faraday Electrolysis Tank (m = ZIt) & Prepaid kWh Utility Bill Calculator!",
      exercises = PhysicsTopic13CircuitsPractice.exercises,
    )
}
