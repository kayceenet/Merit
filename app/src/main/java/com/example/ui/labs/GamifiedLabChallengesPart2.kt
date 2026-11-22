package com.example.ui.labs

import com.example.data.curriculum.PracticalLabType
import kotlin.math.exp
import kotlin.math.roundToInt

internal object GamifiedLabChallengesPart2 {

  fun buildChemistryRounds(labType: PracticalLabType): List<GamifiedRound> =
    when (labType) {
      PracticalLabType.SEPARATION_ATOMIC_LAB ->
        listOf(
          console(
            id = "sa_1",
            title = "Close-Boiling Liquid Separator",
            scenario = "Separate fermented ethanol (b.p. 78°C) dissolved in water (b.p. 100°C) in one continuous setup.",
            objective = "Select the exact glassware assembly and governing physical property.",
            cALabel = "Separation Apparatus",
            cAOptions = listOf("Simple Distillation", "Fractional Distillation (Fractionating Column)", "Separating Funnel"),
            cBLabel = "Governing Property",
            cBOptions = listOf("Difference in Boiling Points", "Immiscible Density Layers"),
            cAIdx = 1,
            cBIdx = 0,
            preview = { a, b ->
              val app = listOf("Simple Distillation", "Fractional Distillation", "Separating Funnel")[a]
              val prop = if (b == 0) "Close Boiling Points (78°C vs 100°C)" else "Immiscible Densities"
              "Lab Bench Assembly: $app relying on $prop"
            },
            hint = "Miscible liquids differing by < 40°C require a fractionating column with glass beads.",
            explanation = "Fractional distillation condenses the higher-boiling water vapour repeatedly down the column while ethanol distils over at 78°C.",
          ),
          slider(
            id = "sa_2",
            title = "Bohr Valence Shell Builder",
            scenario = "An element has atomic number Z = 17 (Chlorine). Build its K, L, M shells step-by-step.",
            objective = "Dial the exact number of outer M-shell valence electrons in Chlorine (Z = 17).",
            p1Label = "M-Shell Valence Electrons",
            p1Unit = "e⁻",
            p1Range = 1f..8f,
            p1Init = 3f,
            outLabel = "Total Electrons (2+8+M)",
            outUnit = "e⁻",
            target = 17f,
            tol = 0.4f,
            gauge = 11f..18f,
            compute = { m, _ -> 2f + 8f + m.roundToInt() },
            hint = "K holds 2, L holds 8 → 17 − 10 = 7 outer valence electrons.",
            explanation = "Chlorine's configuration 2, 8, 7 puts 7 valence electrons in the M-shell (Group VII Halogen).",
          ),
          slider(
            id = "sa_3",
            title = "Paper Chromatography Rf Lock",
            scenario = "A green chlorophyll spot migrates 4.5 cm while the ethanol solvent front rises 6.0 cm.",
            objective = "Compute and dial the retention factor Rf = distance_dye / distance_solvent.",
            p1Label = "Retention Factor Rf",
            p1Unit = "",
            p1Range = 0.10f..1.00f,
            p1Init = 0.30f,
            outLabel = "Matched Dye Migration",
            outUnit = "cm",
            target = 4.50f,
            tol = 0.25f,
            gauge = 0.6f..6.0f,
            compute = { rf, _ -> rf * 6.0f },
            hint = "Rf = 4.5 / 6.0 = 0.75.",
            explanation = "Rf is always ≤ 1.0; 4.5 cm / 6.0 cm = 0.75 uniquely identifies the pigment.",
          ),
        )

      PracticalLabType.BONDING_PERIODIC_LAB ->
        listOf(
          slider(
            id = "bp_1",
            title = "Electronegativity Polarity Gate",
            scenario = "Compare Na (0.9) bonding with Cl (3.0) versus C (2.5) with H (2.1). Set ΔEN threshold for Ionic transfer.",
            objective = "Calculate ΔEN = EN(Cl) − EN(Na) for NaCl crystal formation.",
            p1Label = "Electronegativity Diff ΔEN",
            p1Unit = "",
            p1Range = 0.0f..3.0f,
            p1Init = 0.8f,
            outLabel = "Selected ΔEN",
            outUnit = "",
            target = 2.1f,
            tol = 0.15f,
            gauge = 0f..3f,
            compute = { d, _ -> d },
            hint = "3.0 − 0.9 = 2.1 (> 1.7 ionic threshold).",
            explanation = "ΔEN = 2.1 drives complete electron transfer from Na to Cl⁻, building an ionic lattice.",
          ),
          console(
            id = "bp_2",
            title = "Coordinate Dative Ammonia Bond",
            scenario = "NH₃ accepts a proton H⁺ to form ammonium ion NH₄⁺.",
            objective = "Identify the electron-pair donor mechanism and resulting bond geometry.",
            cALabel = "Electron Pair Source",
            cAOptions = listOf("Nitrogen lone pair donates BOTH electrons", "H⁺ supplies one electron"),
            cBLabel = "NH₄⁺ Ion Geometry",
            cBOptions = listOf("Tetrahedral (109.5°)", "Linear (180°)"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Bond Model: ${if (a == 0) "Dative N→H⁺ covalent" else "Broken proton"} | Shape: ${if (b == 0) "Tetrahedral" else "Linear"}"
            },
            hint = "H⁺ has an empty 1s orbital, so Nitrogen donates its unshared lone pair into NH₄⁺.",
            explanation = "Once formed, all four N–H bonds in tetrahedral NH₄⁺ are identical in length and strength.",
          ),
          console(
            id = "bp_3",
            title = "Periodic Group & Ionization Trend",
            scenario = "Track across Period 3 from Sodium (Na) to Argon (Ar).",
            objective = "Pair atomic radius progression with first ionization energy trend across a period.",
            cALabel = "Atomic Radius (Na → Cl)",
            cAOptions = listOf("Decreases across period", "Increases across period"),
            cBLabel = "1st Ionization Energy",
            cBOptions = listOf("Generally increases across period", "Drops to zero"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Period 3 Sweep: Radius ${if (a == 0) "shrinks" else "expands"} | IE ${if (b == 0) "rises" else "falls"}"
            },
            hint = "Higher effective nuclear charge pulls the same shell closer, tightening radius and raising IE.",
            explanation = "Increasing nuclear protons without extra inner shielding contracts Period 3 atoms and strengthens electron attraction.",
          ),
        )

      PracticalLabType.STOICHIOMETRY_MOLE_LAB ->
        listOf(
          slider(
            id = "cm_1",
            title = "Molarity Dilution Target",
            scenario = "Dilute 20 cm³ of 0.50 mol/dm³ NaOH up to final volume V₂ (cm³) to reach target concentration 0.10 mol/dm³.",
            objective = "Adjust final solution volume V₂ (cm³) using C₁V₁ = C₂V₂.",
            p1Label = "Final Volume V₂", p1Unit = "cm³", p1Range = 25f..150f, p1Init = 50f,
            outLabel = "Final Molarity", outUnit = "M", target = 0.10f, tol = 0.008f, gauge = 0.05f..0.40f,
            compute = { v2, _ -> (0.50f * 20f) / v2 },
            hint = "0.50 × 20 = 0.10 × V₂ → V₂ = 10 / 0.10.",
            explanation = "Diluting 20 cm³ to 100 cm³ brings molarity to 0.10 mol/dm³.",
          ),
          slider(
            id = "cm_2",
            title = "STP Gas Volume Reaction",
            scenario = "CaCO₃ decomposes: CaCO₃ → CaO + CO₂. Adjust mass of CaCO₃ (M = 100 g/mol) decomposed to liberate 5.60 dm³ CO₂ at STP (Vm = 22.4 dm³).",
            objective = "Dial mass m (g) of CaCO₃ required for 5.60 dm³ CO₂.",
            p1Label = "CaCO₃ Mass m", p1Unit = "g", p1Range = 5f..60f, p1Init = 40f,
            outLabel = "CO₂ Volume at STP", outUnit = "dm³", target = 5.60f, tol = 0.45f, gauge = 1f..14f,
            compute = { m, _ -> (m / 100f) * 22.4f },
            hint = "5.60 / 22.4 = 0.25 mol CaCO₃ → 0.25 × 100 g.",
            explanation = "25.0 g of CaCO₃ equals 0.25 mol, generating 0.25 × 22.4 = 5.60 dm³ CO₂.",
          ),
          slider(
            id = "cm_3",
            title = "Water Synthesis Limiting Match",
            scenario = "2H₂ + O₂ → 2H₂O. You have 4.0 mol H₂. Supply exact stoichiometric moles of O₂ so neither reactant stays in excess.",
            objective = "Tune O₂ moles for exact 2:1 stoichiometric consumption.",
            p1Label = "Oxygen Moles", p1Unit = "mol", p1Range = 0.5f..5.0f, p1Init = 3.5f,
            outLabel = "Excess O₂ Left", outUnit = "mol", target = 0.0f, tol = 0.15f, gauge = -2f..3f,
            compute = { o2, _ -> o2 - 2.0f },
            hint = "4 mol H₂ needs 4 / 2 = 2.0 mol O₂.",
            explanation = "4.0 mol H₂ reacts completely with 2.0 mol O₂ to produce 4.0 mol H₂O.",
          ),
        )

      PracticalLabType.GAS_LAW_PISTON ->
        listOf(
          slider(
            id = "gl_1",
            title = "Boyle's Piston Compression",
            scenario = "600 cm³ of N₂ sits at 1.0 atm (T constant). Compress volume until pressure rises cleanly to 3.0 atm.",
            objective = "Slide cylinder volume V₂ (cm³) to read P₂ = 3.0 atm.",
            p1Label = "Cylinder Volume V₂", p1Unit = "cm³", p1Range = 100f..600f, p1Init = 400f,
            outLabel = "Gas Pressure P₂", outUnit = "atm", target = 3.0f, tol = 0.18f, gauge = 1.0f..6.0f,
            compute = { v2, _ -> 600f / v2 },
            hint = "P₁V₁ = P₂V₂ → 1 × 600 = 3 × V₂.",
            explanation = "Compressing from 600 cm³ to 200 cm³ triples pressure to 3.0 atm.",
          ),
          slider(
            id = "gl_2",
            title = "Graham's Effusion Race",
            scenario = "Methane (CH₄, M = 16) is compared against SO₂ (M = 64). Find how many times faster CH₄ effuses than SO₂.",
            objective = "Set relative diffusion rate ratio r(CH₄)/r(SO₂).",
            p1Label = "Speed Ratio", p1Unit = "×", p1Range = 0.5f..4.0f, p1Init = 3.0f,
            outLabel = "Selected Ratio", outUnit = "×", target = 2.0f, tol = 0.15f, gauge = 0.5f..4.0f,
            compute = { r, _ -> r },
            hint = "r₁/r₂ = √(M₂/M₁) = √(64/16) = √4.",
            explanation = "Methane effuses 2.0× faster because it is 4× lighter than SO₂.",
          ),
          slider(
            id = "gl_3",
            title = "Ideal Gas Moles Counter",
            scenario = "At T = 300 K, P = 1 atm, 2 mol of ideal gas expands at fixed P = 1 atm. Dial moles n until V = nRT/P = 49.2 L (R = 0.082).",
            objective = "Tune gas moles n for 49.2 L.",
            p1Label = "Gas Amount n", p1Unit = "mol", p1Range = 0.5f..4.0f, p1Init = 1.0f,
            outLabel = "Gas Volume V", outUnit = "L", target = 49.2f, tol = 2.5f, gauge = 12f..99f,
            compute = { n, _ -> n * 0.082f * 300f },
            hint = "1 mol at 300 K, 1 atm occupies 24.6 L.",
            explanation = "2.0 mol occupies 2 × 24.6 = 49.2 L cleanly.",
          ),
        )

      PracticalLabType.TITRATION_PH ->
        listOf(
          slider(
            id = "tp_1",
            title = "Burette Endpoint Neutralizer",
            scenario = "25.0 cm³ of 0.10 M NaOH sits in the conical flask. Titrate 0.10 M H₂SO₄ (dibasic!) to the exact Methyl Orange equivalence endpoint.",
            objective = "Open burette tap to exact H₂SO₄ titre V_A (cm³).",
            p1Label = "Acid Titre V_A", p1Unit = "cm³", p1Range = 5.0f..35.0f, p1Init = 25.0f,
            outLabel = "Excess Base (+) / Acid (−)", outUnit = "mmol H⁺/OH⁻", target = 0.0f, tol = 0.15f, gauge = -3f..3f,
            compute = { va, _ -> 25f * 0.10f - 2f * va * 0.10f },
            hint = "2NaOH + H₂SO₄ → Na₂SO₄ + 2H₂O gives n_a/n_b = 1/2 → V_A = 12.5 cm³.",
            explanation = "Because H₂SO₄ supplies 2 H⁺ per molecule, 12.5 cm³ neutralizes 25.0 cm³ of equimolar NaOH.",
          ),
          slider(
            id = "tp_2",
            title = "Strong Acid pH Log Check",
            scenario = "Calculate and dial the exact pH of a 0.001 mol/dm³ HNO₃ solution.",
            objective = "Set pH meter to match [H⁺] = 10⁻³ M.",
            p1Label = "pH Scale", p1Unit = "pH", p1Range = 0.0f..7.0f, p1Init = 1.0f,
            outLabel = "Selected pH", outUnit = "pH", target = 3.0f, tol = 0.25f, gauge = 0f..7f,
            compute = { p, _ -> p },
            hint = "pH = −log₁₀(10⁻³) = 3.0.",
            explanation = "Complete ionization of 10⁻³ M HNO₃ gives pH 3.0.",
          ),
          console(
            id = "tp_3",
            title = "Indicator Endpoint Match",
            scenario = "Titrating weak CH₃COOH against strong NaOH gives an alkaline equivalence pH (~8.7).",
            objective = "Pick the sharp indicator and its acid→alkali colour change.",
            cALabel = "Indicator", cAOptions = listOf("Methyl Orange", "Phenolphthalein"),
            cBLabel = "Endpoint Shift", cBOptions = listOf("Red → Yellow", "Colourless → Pink"),
            cAIdx = 1, cBIdx = 1,
            preview = { a, b ->
              val ind = if (a == 0) "Methyl Orange" else "Phenolphthalein"
              val shift = if (b == 0) "Red → Yellow (pH 3.1–4.4)" else "Colourless → Pink (pH 8.3–10.0)"
              "Selected Setup: $ind switching $shift"
            },
            hint = "Strong base + weak acid equivalence sits above pH 8.0, matching Phenolphthalein.",
            explanation = "Phenolphthalein changes sharply from colourless to pink around pH 8.3–10.0.",
          ),
        )

      PracticalLabType.ENERGETICS_KINETICS_LAB ->
        listOf(
          console(
            id = "ek_1",
            title = "Haber Process Ammonia Shift",
            scenario = "N₂(g) + 3H₂(g) ⇌ 2NH₃(g), ΔH = −92 kJ/mol (4 gas mol → 2 gas mol).",
            objective = "Configure pressure and catalyst effects to maximize Ammonia yield rate safely.",
            cALabel = "Higher Total Pressure",
            cAOptions = listOf("Shifts equilibrium right to 2NH₃", "Shifts equilibrium left to N₂"),
            cBLabel = "Finely Divided Iron Catalyst",
            cBOptions = listOf("Lowers Ea for faster rate; ΔH unchanged", "Increases equilibrium yield to 100%"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Haber Control: ${if (a == 0) "Rightward NH₃ shift" else "Leftward"} | Catalyst: ${if (b == 0) "Lower Ea, same ΔH" else "Alters Keq"}"
            },
            hint = "Higher pressure favours fewer gas moles (right); catalysts never alter Kc or ΔH.",
            explanation = "Le Chatelier shifts 4 → 2 gas moles rightward under 200 atm while iron accelerates attainment of equilibrium.",
          ),
          slider(
            id = "ek_2",
            title = "Hess Neutralization Calorimeter",
            scenario = "React 50 cm³ of 1.0 M HCl with 50 cm³ of 1.0 M NaOH (total mass = 100 g, c = 4.2 J/g·K). Standard enthalpy = −57.3 kJ/mol.",
            objective = "Tune neutralization heat released Q (kJ) for 0.050 mol H₂O formed.",
            p1Label = "Heat Released Q",
            p1Unit = "kJ",
            p1Range = 1.0f..6.0f,
            p1Init = 1.4f,
            outLabel = "Molar Enthalpy Magnitude",
            outUnit = "kJ/mol",
            target = 57.3f,
            tol = 3.5f,
            gauge = 20f..120f,
            compute = { q, _ -> q / 0.050f },
            hint = "0.050 mol × 57.3 kJ/mol = 2.865 kJ.",
            explanation = "Q = 2.87 kJ per 0.05 mol gives ΔH_neut = −57.3 kJ/mol cleanly.",
          ),
          slider(
            id = "ek_3",
            title = "Arrhenius Catalyst Barrier Cut",
            scenario = "An uncatalyzed decomposition has Ea = 90 kJ/mol. MnO₂ catalyst lowers the peak by ΔEa = 52 kJ/mol.",
            objective = "Dial the catalyzed activation energy Ea(cat) in kJ/mol.",
            p1Label = "Catalyzed Ea",
            p1Unit = "kJ/mol",
            p1Range = 10f..90f,
            p1Init = 65f,
            outLabel = "Barrier Reduction ΔEa",
            outUnit = "kJ/mol",
            target = 52.0f,
            tol = 2.0f,
            gauge = 0f..80f,
            compute = { eaCat, _ -> 90f - eaCat },
            hint = "90 − Ea(cat) = 52 → Ea(cat) = 38 kJ/mol.",
            explanation = "Catalyst opens an alternate transition state at 38 kJ/mol without moving reactants or products.",
          ),
        )

      PracticalLabType.REDOX_ELECTROLYSIS_LAB ->
        listOf(
          slider(
            id = "re_1",
            title = "Faraday Copper Plater",
            scenario = "Plate Cu²⁺ (M = 64 g/mol, z = 2, F = 96500 C/mol) at I = 2.0 A. Adjust plating time t (s) until exact deposit reaches 0.64 g.",
            objective = "Run electrolysis current 2.0 A for time t (s) to deposit 0.64 g Cu.",
            p1Label = "Duration t", p1Unit = "s", p1Range = 300f..1500f, p1Init = 500f,
            outLabel = "Deposited Copper", outUnit = "g", target = 0.64f, tol = 0.04f, gauge = 0f..1.2f,
            compute = { t, _ -> (2.0f * t * 64f) / (2f * 96500f) },
            hint = "0.64 g is 0.01 mol Cu (0.02 F = 1930 C). At 2.0 A, t = 1930 / 2.",
            explanation = "Passing 2.0 A for 965 s delivers 1930 C (0.02 F), plating 0.01 mol = 0.64 g Cu.",
          ),
          console(
            id = "re_2",
            title = "Brine Anode Preferential Discharge",
            scenario = "Concentrated NaCl(aq) is electrolyzed using inert graphite electrodes.",
            objective = "Select the ion preferentially discharged at the Anode and the gas evolved.",
            cALabel = "Anode Reaction", cAOptions = listOf("4OH⁻ → 2H₂O + O₂ + 4e⁻", "2Cl⁻ → Cl₂ + 2e⁻"),
            cBLabel = "Cathode Gas", cBOptions = listOf("H₂ Gas", "Na Metal"),
            cAIdx = 1, cBIdx = 0,
            preview = { a, b ->
              val anode = if (a == 0) "O₂ evolved" else "Greenish-yellow Cl₂ evolved"
              val cath = if (b == 0) "H₂ gas evolved (leaving NaOH)" else "Sodium deposited"
              "Electrolytic Cell Output: Anode → $anode | Cathode → $cath"
            },
            hint = "High [Cl⁻] overrides OH⁻ at the anode, while H⁺ beats Na⁺ at the cathode.",
            explanation = "Concentrated brine yields Cl₂ at the anode and H₂ at the cathode, leaving NaOH(aq).",
          ),
          slider(
            id = "re_3",
            title = "Oxidation Number Auditor",
            scenario = "Determine the oxidation state of Chromium in dichromate ion Cr₂O₇²⁻.",
            objective = "Set the oxidation number of Cr (+2 to +7).",
            p1Label = "Cr Oxidation State", p1Unit = "+", p1Range = 1f..7f, p1Init = 3f,
            outLabel = "Ion Net Charge", outUnit = "", target = -2f, tol = 0.4f, gauge = -12f..2f,
            compute = { cr, _ -> 2f * cr.roundToInt() - 14f },
            hint = "2x + 7(−2) = −2 → 2x = +12.",
            explanation = "Each Cr sits at +6 (2(+6) − 14 = −2).",
          ),
        )

      PracticalLabType.INORGANIC_GASES_METALS_LAB ->
        listOf(
          console(
            id = "ig_1",
            title = "Ammonia Drying & Fountain Test",
            scenario = "Prepare dry Ammonia NH₃(g) by heating NH₄Cl with Ca(OH)₂ slaked lime.",
            objective = "Pick the ONLY safe alkaline drying agent for NH₃ and its collection method.",
            cALabel = "Safe Drying Agent",
            cAOptions = listOf("Quicklime (CaO)", "Conc. H₂SO₄"),
            cBLabel = "Collection Method",
            cBOptions = listOf("Upward Delivery (lighter than air)", "Downward Delivery"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              val dry = if (a == 0) "CaO (basic oxide — no reaction)" else "H₂SO₄ reacts to form (NH₄)₂SO₄!"
              val col = if (b == 0) "Upward delivery (vapour density 8.5 < 14.4)" else "Downward delivery"
              "Gas Train: $dry | $col"
            },
            hint = "Ammonia is alkaline so acidic H₂SO₄ or fused CaCl₂ react with it; only CaO dries NH₃ safely.",
            explanation = "Basic CaO dries NH₃ without reacting, and upward delivery traps the light NH₃ gas (MM 17 vs air 28.8).",
          ),
          console(
            id = "ig_2",
            title = "Hall-Héroult vs Blast Furnace",
            scenario = "Aluminium sits above Carbon in the activity series, whereas Iron sits below Carbon.",
            objective = "Match Aluminium (Al₂O₃) extraction with its required industrial process and additive.",
            cALabel = "Extraction Method for Al",
            cAOptions = listOf("Electrolysis of molten Al₂O₃ in Cryolite", "Coke Blast Furnace at 1200°C"),
            cBLabel = "Role of Cryolite (Na₃AlF₆)",
            cBOptions = listOf("Lowers m.p. from 2050°C to ~950°C", "Acts as oxidizing acid"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Smelter: ${if (a == 0) "Hall-Héroult Cell" else "Blast Furnace"} | Additive: ${if (b == 0) "Cryolite lowers m.p." else "Oxidizer"}"
            },
            hint = "Carbon cannot reduce Al₂O₃; molten Cryolite dissolves bauxite at ~950°C to conduct ions.",
            explanation = "Cryolite cuts energy cost dramatically by lowering the alumina electrolyte melting temperature.",
          ),
          console(
            id = "ig_3",
            title = "Contact Process Catalyst Check",
            scenario = "Convert SO₂ to SO₃ smoothly in industrial sulfuric acid manufacturing.",
            objective = "Choose the active catalyst and safe absorption step for SO₃.",
            cALabel = "Active Catalyst",
            cAOptions = listOf("Vanadium(V) Oxide (V₂O₅)", "Platinum Iron filings"),
            cBLabel = "SO₃ Absorption Medium",
            cBOptions = listOf("Conc. H₂SO₄ (forms Oleum H₂S₂O₇)", "Spray directly into cold water"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Reactor: ${if (a == 0) "V₂O₅ @ 450°C" else "Other"} | Absorber: ${if (b == 0) "Oleum intermediate" else "Corrosive acid mist"}"
            },
            hint = "Dissolving SO₃ straight into water explodes into uncontrollable sulfuric acid mist.",
            explanation = "V₂O₅ catalyzes 2SO₂ + O₂ ⇌ 2SO₃, which dissolves safely in 98% H₂SO₄ as oleum before dilution.",
          ),
        )

      PracticalLabType.ORGANIC_HYDROCARBON_LAB ->
        listOf(
          console(
            id = "oh_1",
            title = "Alkyne Terminal Test Bench",
            scenario = "Separate Ethane (C₂H₆), Ethene (C₂H₄), and Ethyne (C₂H₂) in unlabelled gas jars.",
            objective = "Select the single reagent that uniquely precipitates Ethyne without reacting with Ethene.",
            cALabel = "Diagnostic Reagent",
            cAOptions = listOf("Ammoniacal Copper(I) Chloride", "Bromine Water (Br₂/H₂O)"),
            cBLabel = "Positive Terminal Alkyne Sign",
            cBOptions = listOf("Brick-red Copper(I) dicarbide precipitate", "Both decolorize identically"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Reagent #${a + 1}: ${if (b == 0) "Brick-red Cu₂C₂ ppt confirms Ethyne" else "No unique alkyne ppt"}"
            },
            hint = "Both C₂H₄ and C₂H₂ decolorize Br₂ water, but only terminal alkynes form red Cu₂C₂ / white Ag₂C₂.",
            explanation = "Ethyne's acidic ≡C–H protons react with ammoniacal CuCl to yield a brick-red Cu₂C₂ precipitate.",
          ),
          slider(
            id = "oh_2",
            title = "Alkane / Alkene Formula Matcher",
            scenario = "Construct a saturated open-chain Alkane with n = 6 carbon atoms (Hexane).",
            objective = "Dial the exact Hydrogen count H using CₙH₂ₙ₊₂ for n = 6.",
            p1Label = "Hydrogen Count H",
            p1Unit = "atoms",
            p1Range = 6f..18f,
            p1Init = 8f,
            outLabel = "Degree of Unsaturation (0 = Alkane)",
            outUnit = "rings+π",
            target = 0f,
            tol = 0.4f,
            gauge = 0f..5f,
            compute = { h, _ -> (2f * 6f + 2f - h.roundToInt()) / 2f },
            hint = "2(6) + 2 = 14 hydrogens (C₆H₁₄).",
            explanation = "Hexane C₆H₁₄ follows general alkane formula CₙH₂ₙ₊₂ with zero π bonds.",
          ),
          console(
            id = "oh_3",
            title = "Esterification vs Saponification",
            scenario = "Prepare sweet-smelling Ethyl ethanoate in the school laboratory.",
            objective = "Pair correct organic reactants and dehydrating catalyst.",
            cALabel = "Reactant Pair",
            cAOptions = listOf("Ethanol + Ethanoic Acid", "Vegetable Oil + Hot NaOH"),
            cBLabel = "Catalyst & Aroma",
            cBOptions = listOf("Conc. H₂SO₄ → Fruity pear Ester", "Water bath → Hard soap"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Path: ${if (a == 0) "CH₃CH₂OH + CH₃COOH" else "Fat + Alkali"} → ${if (b == 0) "Ethyl ethanoate" else "Soap"}"
            },
            hint = "Conc. H₂SO₄ removes water reversibly in esterification; NaOH hydrolyzes fats into soap (saponification).",
            explanation = "Warming ethanol + ethanoic acid with conc. H₂SO₄ shifts equilibrium toward fruity ethyl ethanoate.",
          ),
        )

      PracticalLabType.QUALITATIVE_ANALYSIS_LAB ->
        listOf(
          console(
            id = "qa_1",
            title = "Copper(II) vs Zinc(II) Bench",
            scenario = "You are handed an unknown blue-green salt solution containing Cu²⁺.",
            objective = "Add aqueous ammonia NH₃(aq) in excess to observe the confirmatory complex colour.",
            cALabel = "Reagent Added", cAOptions = listOf("NaOH(aq) excess", "NH₃(aq) excess"),
            cBLabel = "Observed Result", cBOptions = listOf("Clear colourless soluble complex", "Deep royal-blue solution"),
            cAIdx = 1, cBIdx = 1,
            preview = { a, b ->
              val r = if (a == 0) "NaOH(aq) excess" else "NH₃(aq) excess"
              val res = if (b == 0) "Colourless zincate complex" else "Deep royal-blue [Cu(NH₃)₄]²⁺"
              "Test Tube Log: Added $r → $res"
            },
            hint = "Cu(OH)₂ stays insoluble in excess NaOH, but dissolves in excess NH₃ to deep blue.",
            explanation = "Excess NH₃(aq) forms tetraamminecopper(II), giving an unmistakable deep blue solution.",
          ),
          console(
            id = "qa_2",
            title = "Zinc vs Aluminium Differentiator",
            scenario = "Both Zn²⁺ and Al³⁺ give white precipitates soluble in excess NaOH. Differentiate Zn²⁺ cleanly.",
            objective = "Add excess NH₃(aq) and identify which cation dissolves completely.",
            cALabel = "Reagent", cAOptions = listOf("Excess NaOH(aq)", "Excess NH₃(aq)"),
            cBLabel = "Soluble Cation", cBOptions = listOf("Zn²⁺ dissolves; Al³⁺ stays insoluble", "Al³⁺ dissolves; Zn²⁺ stays insoluble"),
            cAIdx = 1, cBIdx = 0,
            preview = { a, b ->
              val r = if (a == 0) "Excess NaOH" else "Excess NH₃"
              val out = if (b == 0) "Zn²⁺ clears to [Zn(NH₃)₄]²⁺" else "Al³⁺ clears"
              "Analytical Result ($r): $out"
            },
            hint = "Both Al³⁺ and Pb²⁺ stay white insoluble in excess NH₃(aq), whereas Zn²⁺ dissolves.",
            explanation = "Zn²⁺ uniquely forms soluble [Zn(NH₃)₄]²⁺ in excess aqueous ammonia.",
          ),
          console(
            id = "qa_3",
            title = "Sulfate vs Carbonate Confirmation",
            scenario = "Distinguish SO₄²⁻ from CO₃²⁻ using Barium Chloride followed by dilute HCl.",
            objective = "Select the anion whose white Ba²⁺ precipitate stays insoluble in excess dilute HCl.",
            cALabel = "Test Reagent Pair", cAOptions = listOf("BaCl₂(aq) + dilute HCl", "AgNO₃(aq) + HNO₃"),
            cBLabel = "Acid-Insoluble White ppt", cBOptions = listOf("BaCO₃ (Carbonate)", "BaSO₄ (Sulfate)"),
            cAIdx = 0, cBIdx = 1,
            preview = { a, b ->
              val reg = if (a == 0) "BaCl₂ + dil. HCl" else "AgNO₃ + dil. HNO₃"
              val ppt = if (b == 0) "BaCO₃ effervesces & dissolves" else "BaSO₄ remains white insoluble"
              "Anion Bench ($reg): $ppt"
            },
            hint = "BaCO₃ dissolves with CO₂ fizzing in HCl; BaSO₄ does not.",
            explanation = "Insolubility of white BaSO₄ in dilute HCl confirms sulfate SO₄²⁻.",
          ),
        )

      else -> buildChemistryRounds(PracticalLabType.TITRATION_PH)
    }

  fun buildBiologyRounds(labType: PracticalLabType): List<GamifiedRound> =
    when (labType) {
      PracticalLabType.CELL_OSMOSIS_LAB ->
        listOf(
          slider(
            id = "co_1",
            title = "Osmosis Isotonic Equilibrium",
            scenario = "Potato strips have internal cell sap concentration 0.30 M sucrose. Tune bath molarity so net mass change Δm hits 0.0%.",
            objective = "Set external sucrose molarity (M) to isotonic zero net water flow.",
            p1Label = "Bath Concentration", p1Unit = "M", p1Range = 0.00f..0.70f, p1Init = 0.05f,
            outLabel = "Net Mass Change", outUnit = "%", target = 0.0f, tol = 2.0f, gauge = -20f..20f,
            compute = { c, _ -> (0.30f - c) * 40f },
            hint = "Zero net osmosis happens when bath molarity matches cell sap (0.30 M).",
            explanation = "At 0.30 M, water potentials inside and outside match—no plasmolysis or turgor swelling occurs.",
          ),
          slider(
            id = "co_2",
            title = "Microscope Actual Size Solver",
            scenario = "An onion cell image measures 45 mm under ×1000 magnification. Compute actual cell diameter in micrometres (μm).",
            objective = "Adjust ruler slider to actual size (μm).",
            p1Label = "Actual Diameter", p1Unit = "μm", p1Range = 10f..100f, p1Init = 20f,
            outLabel = "Selected Size", outUnit = "μm", target = 45f, tol = 2.5f, gauge = 10f..100f,
            compute = { u, _ -> u },
            hint = "Actual = (45 × 1000 μm) / 1000 magnification.",
            explanation = "45 mm = 45,000 μm; divided by ×1000 equals 45.0 μm.",
          ),
          console(
            id = "co_3",
            title = "Plant vs Animal Hypotonic Fate",
            scenario = "Red blood cells vs onion cells are dropped into pure distilled water.",
            objective = "Match each cell type's true osmotic outcome in hypotonic water.",
            cALabel = "Red Blood Cell", cAOptions = listOf("Haemolysis (Bursts)", "Plasmolysis (Shrinks)"),
            cBLabel = "Plant Cell", cBOptions = listOf("Bursts completely", "Becomes Turgid (Cell wall resists bursting)"),
            cAIdx = 0, cBIdx = 1,
            preview = { a, b ->
              val rbc = if (a == 0) "RBC swells & bursts (no cell wall)" else "RBC shrinks"
              val plt = if (b == 0) "Plant bursts" else "Plant stays rigid & turgid"
              "Microscope Chamber: $rbc | $plt"
            },
            hint = "Cellulose cell walls protect plant cells from bursting.",
            explanation = "Animal RBCs lack a cell wall and haemolyse in pure water, while plant cells become turgid.",
          ),
        )

      PracticalLabType.BIOENERGETICS_ENZYME_LAB ->
        listOf(
          slider(
            id = "be_1",
            title = "Human Amylase Optimum Lock",
            scenario = "Test starch digestion rate across temperature (°C) to lock peak enzyme activity without denaturing active sites.",
            objective = "Adjust incubation bath temperature (°C) to achieve peak Amylase velocity (≥ 95%).",
            p1Label = "Bath Temperature", p1Unit = "°C", p1Range = 5f..65f, p1Init = 15f,
            outLabel = "Reaction Rate", outUnit = "% max", target = 100f, tol = 6f, gauge = 0f..100f,
            compute = { t, _ ->
              if (t <= 37f) (100f * exp(-((t - 37f) * (t - 37f)) / 240f))
              else (100f * exp(-((t - 37f) * (t - 37f)) / 65f))
            },
            hint = "Mammalian digestive enzymes peak around body temperature (37°C).",
            explanation = "At 37°C collisions peak before hydrogen bonds fracture above 45°C.",
          ),
          slider(
            id = "be_2",
            title = "Gastric Pepsin pH Sweet-Spot",
            scenario = "Stomach protease Pepsin works best in strongly acidic gastric HCl.",
            objective = "Dial chamber pH to peak Pepsin proteolysis.",
            p1Label = "Chamber pH", p1Unit = "pH", p1Range = 1.0f..9.0f, p1Init = 7.0f,
            outLabel = "Pepsin Efficiency", outUnit = "%", target = 100f, tol = 8f, gauge = 0f..100f,
            compute = { ph, _ -> 100f * exp(-((ph - 2.0f) * (ph - 2.0f)) / 2.2f) },
            hint = "Pepsin operates optimally near pH 2.0 in the stomach.",
            explanation = "Optimal activity at pH 2.0 vs Alkaline Trypsin (~pH 8.5).",
          ),
          console(
            id = "be_3",
            title = "Limiting Factor Identifier",
            scenario = "A green pondweed receives bright light and excess water at 10°C; increasing light no longer speeds photosynthesis.",
            objective = "Identify the limiting factor and the gas bubble collected.",
            cALabel = "Limiting Factor", cAOptions = listOf("Temperature (enzyme kinetics)", "Nitrogen supply"),
            cBLabel = "Evolved Gas", cBOptions = listOf("CO₂", "Oxygen (O₂)"),
            cAIdx = 0, cBIdx = 1,
            preview = { a, b ->
              val lf = if (a == 0) "Cold 10°C slows Calvin enzymes" else "Nitrogen"
              val gas = if (b == 0) "CO₂" else "O₂ relights glowing splint"
              "Pondweed Bench: $lf → Evolves $gas"
            },
            hint = "Plateau under bright light at low temperature signals enzyme thermal limitation; photosynthesis liberates O₂.",
            explanation = "Temperature limits enzymatic dark-stage rate at 10°C while photolysis releases O₂.",
          ),
        )

      PracticalLabType.NUTRITION_TRANSPORT_LAB ->
        listOf(
          console(
            id = "nt_1",
            title = "Biochemical Food Test Bench",
            scenario = "An unlabelled food extract turns brick-red ONLY after acid boiling, neutralizing with NaHCO₃, and heating with Benedict's.",
            objective = "Identify the hidden macromolecule and compare it against Starch's Iodine colour.",
            cALabel = "Hidden Food Nutrient",
            cAOptions = listOf("Non-Reducing Sugar (Sucrose)", "Dietary Protein (Albumin)"),
            cBLabel = "Starch + Iodine Confirmation",
            cBOptions = listOf("Blue-Black colour", "Violet ring without heating"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Test Tube: ${if (a == 0) "Sucrose hydrolyzed to glucose + fructose" else "Protein"} | Starch → ${if (b == 0) "Blue-Black" else "Violet"}"
            },
            hint = "Sucrose does not reduce Cu²⁺ until dilute HCl splits its glycosidic link.",
            explanation = "Acid hydrolysis breaks sucrose into reducing monosaccharides, whereas starch directly forms a blue-black amylose-iodine complex.",
          ),
          console(
            id = "nt_2",
            title = "Double Cardiac Circulation Loop",
            scenario = "Trace oxygenated blood arriving from pulmonary capillaries into the mammalian heart.",
            objective = "Select the entry chamber and thick-walled systemic pumping chamber.",
            cALabel = "Enters From Pulmonary Vein",
            cAOptions = listOf("Left Atrium (LA)", "Right Atrium (RA)"),
            cBLabel = "Pumps Out Through Aorta",
            cBOptions = listOf("Left Ventricle (thickest myocardium)", "Right Ventricle"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Cardiac Path: Pulm Vein → ${if (a == 0) "LA" else "RA"} → ${if (b == 0) "LV → Aorta" else "RV"}"
            },
            hint = "Left side carries bright-red oxygenated blood; Left Ventricle generates highest systemic pressure.",
            explanation = "Pulmonary vein fills Left Atrium, passing through the bicuspid valve into the thick Left Ventricle.",
          ),
          console(
            id = "nt_3",
            title = "Xylem vs Phloem Ringing Experiment",
            scenario = "Bark (phloem) is ringed cleanly off a woody stem without cutting deep central xylem vessels.",
            objective = "Predict where swollen sugar accumulates and whether upper leaves still receive water.",
            cALabel = "Sugar Bulge Location",
            cAOptions = listOf("Swells ABOVE the ring", "Swells BELOW the ring"),
            cBLabel = "Leaf Water Supply",
            cBOptions = listOf("Leaves stay turgid (intact Xylem)", "Leaves wilt immediately"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Girdled Stem: Sugar accumulates ${if (a == 0) "above cut" else "below cut"} | Turgor: ${if (b == 0) "Maintained" else "Wilted"}"
            },
            hint = "Leaves synthesize sucrose above the ring, while inner xylem continues lifting mineral water.",
            explanation = "Blocking downward phloem translocation pools sucrose above the girdle while xylem still supplies transpiration.",
          ),
        )

      PracticalLabType.RESPIRATION_KIDNEY_LAB ->
        listOf(
          console(
            id = "rk_1",
            title = "Thoracic Inhalation Pressure Shift",
            scenario = "A runner takes a deep breath in across the alveolar surface.",
            objective = "Pair diaphragm contraction with intrapulmonary pressure direction.",
            cALabel = "Diaphragm & External Intercostals",
            cAOptions = listOf("Contract & flatten diaphragm; ribs swing up/out", "Relax diaphragm into tall dome"),
            cBLabel = "Thoracic Pressure vs Outside",
            cBOptions = listOf("Lung Volume ↑ → Pressure ↓ (air rushes in)", "Lung Volume ↓ → Pressure ↑"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Spirometer: ${if (a == 0) "Diaphragm flattens" else "Dome relaxes"} | ${if (b == 0) "Air drawn inward" else "Forced out"}"
            },
            hint = "Boyle's Law: expanding chest volume drops lung pressure below atmospheric pressure.",
            explanation = "Contraction enlarges thoracic capacity, dropping alveolar pressure so air rushes inwards.",
          ),
          console(
            id = "rk_2",
            title = "ADH Nephron Osmoregulation",
            scenario = "After trekking under midday harmattan heat without water, blood plasma osmolarity climbs.",
            objective = "Select pituitary ADH level and Collecting Duct permeability change.",
            cALabel = "Posterior Pituitary ADH",
            cAOptions = listOf("High ADH secretion", "ADH suppressed to zero"),
            cBLabel = "Collecting Duct Effect",
            cBOptions = listOf("Opens aquaporins → concentrated small urine", "Excretes large pale urine"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Nephron State: ${if (a == 0) "High ADH" else "Low ADH"} → ${if (b == 0) "Water reclaimed" else "Water lost"}"
            },
            hint = "ADH (Antidiuretic Hormone) conserves body water by making collecting ducts water-permeable.",
            explanation = "High ADH inserts water channels into collecting ducts, returning water to blood and concentrating urine.",
          ),
          slider(
            id = "rk_3",
            title = "Aerobic ATP Yield Audit",
            scenario = "Break down 2 molecules of glucose completely in aerobic mitochondria (38 ATP per glucose).",
            objective = "Dial total net aerobic ATP molecules synthesized from 2 glucose.",
            p1Label = "Total Aerobic ATP",
            p1Unit = "ATP",
            p1Range = 4f..100f,
            p1Init = 38f,
            outLabel = "Selected Yield",
            outUnit = "ATP",
            target = 76f,
            tol = 2f,
            gauge = 4f..100f,
            compute = { a, _ -> a.roundToInt().toFloat() },
            hint = "2 × 38 ATP (versus only 2 × 2 = 4 ATP anaerobically).",
            explanation = "Complete Krebs cycle + oxidative phosphorylation produces 38 ATP per glucose → 76 ATP total.",
          ),
        )

      PracticalLabType.NERVOUS_ENDOCRINE_LAB ->
        listOf(
          console(
            id = "ne_1",
            title = "Myopia vs Hypermetropia Optics",
            scenario = "A student can read a textbook sharply at 25 cm but distant chalkboard text blurs completely.",
            objective = "Diagnose where distant rays focus and select the correct spectacle lens.",
            cALabel = "Defect & Focal Error",
            cAOptions = listOf("Myopia — rays focus IN FRONT of retina", "Hypermetropia — focus behind retina"),
            cBLabel = "Corrective Lens",
            cBOptions = listOf("Concave (Diverging) Lens", "Convex (Converging) Lens"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Optometry Trace: ${if (a == 0) "Myopic eyeball" else "Hypermetropic"} + ${if (b == 0) "Concave lens shifts focus back" else "Convex"}"
            },
            hint = "Short-sighted eyes converge light too strongly in front of the retina; concave lenses diverge rays back onto the fovea.",
            explanation = "Diverging concave spectacles extend focal distance cleanly back onto the retina.",
          ),
          slider(
            id = "ne_2",
            title = "Blood Glucose Pancreatic Set-Point",
            scenario = "Following a heavy yam lunch, blood glucose spikes above normal (~90 mg/dL) to 140 mg/dL, triggering Insulin.",
            objective = "Tune target homeostatic fasting blood glucose set-point (mg/dL).",
            p1Label = "Normoglycaemic Set-Point",
            p1Unit = "mg/dL",
            p1Range = 40f..180f,
            p1Init = 145f,
            outLabel = "Deviation from 90 mg/dL",
            outUnit = "mg/dL",
            target = 0.0f,
            tol = 6.0f,
            gauge = -50f..90f,
            compute = { g, _ -> g - 90f },
            hint = "Normal fasting glucose is maintained near ~90 mg/dL via Insulin/Glucagon balance.",
            explanation = "Insulin stimulates liver glycogen storage until blood glucose returns to ~90 mg/dL.",
          ),
          console(
            id = "ne_3",
            title = "Reflex Arc Signal Relay",
            scenario = "Hand accidentally touches a hot pressing iron and withdraws before conscious pain.",
            objective = "Order the exact effector pathway across the spinal grey matter.",
            cALabel = "Central Synaptic Hub",
            cAOptions = listOf("Spinal Cord Interneuron (Relay)", "Cerebral Motor Cortex first"),
            cBLabel = "Motor Impulse Destination",
            cBOptions = listOf("Effector Biceps Muscle contracts", "Sensory Skin Thermoreceptor"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Reflex Loop: Receptor → Sensory → ${if (a == 0) "Spinal Cord" else "Brain"} → ${if (b == 0) "Muscle Pull" else "Skin"}"
            },
            hint = "Spinal reflexes bypass conscious cerebral delay for rapid protection.",
            explanation = "Sensory neuron → Dorsal root → Spinal Relay → Ventral Motor Neuron → Effector muscle.",
          ),
        )

      PracticalLabType.REPRODUCTION_FLOWER_LAB ->
        listOf(
          slider(
            id = "rf_1",
            title = "Menstrual Ovulation Peak Locator",
            scenario = "Track the 28-day human menstrual cycle from Day 1 bleeding through luteal stability.",
            objective = "Slide Cycle Day to locate the sharp Pituitary LH Surge triggering ovulation.",
            p1Label = "Cycle Day",
            p1Unit = "Day",
            p1Range = 1f..28f,
            p1Init = 6f,
            outLabel = "LH Surge Intensity",
            outUnit = "%",
            target = 100f,
            tol = 8f,
            gauge = 0f..100f,
            compute = { d, _ -> 100f * exp(-((d - 14f) * (d - 14f)) / 1.5f) },
            hint = "Ovulation peaks around Day 14 in a standard 28-day cycle.",
            explanation = "Oestrogen threshold triggers a sharp Day-14 LH spike rupturing the Graafian follicle.",
          ),
          console(
            id = "rf_2",
            title = "Angiosperm Double Fertilization",
            scenario = "Two haploid male nuclei travel down the pollen tube into the embryo sac.",
            objective = "Match the second male gamete fusion product and final ovule fate.",
            cALabel = "2nd Male Gamete + 2 Polar Nuclei",
            cAOptions = listOf("Triploid (3n) Endosperm Food Store", "Diploid (2n) Testa"),
            cBLabel = "Ovary Wall vs Ovule Fate",
            cBOptions = listOf("Ovary → Fruit | Ovule → Seed", "Ovary → Seed | Ovule → Fruit"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Embryo Sac: ${if (a == 0) "3n Endosperm formed" else "2n Testa"} | ${if (b == 0) "Ovary→Fruit, Ovule→Seed" else "Swapped"}"
            },
            hint = "One male gamete forms 2n zygote with the egg; the other joins 2 polar nuclei for 3n endosperm.",
            explanation = "Double fertilization is unique to flowering plants, yielding a 2n embryo plus 3n nutritive endosperm.",
          ),
          console(
            id = "rf_3",
            title = "Wind vs Insect Flower Adaptation",
            scenario = "Examine Guinea grass (maize) florets versus Hibiscus flowers.",
            objective = "Identify authentic wind-pollinated anther and stigma traits.",
            cALabel = "Wind-Pollinated Stigma",
            cAOptions = listOf("Large feathery exposed stigma", "Short sticky enclosed stigma"),
            cBLabel = "Wind-Pollinated Pollen",
            cBOptions = listOf("Light, dry & smooth in vast numbers", "Heavy spiky sticky grains"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Anemophily Audit: Stigma=${if (a == 0) "Feathery net" else "Sticky"} | Pollen=${if (b == 0) "Smooth light" else "Spiky"}"
            },
            hint = "Wind flowers skip bright petals and nectar, maximizing pollen drift with pendulous anthers and feathery stigmas.",
            explanation = "Feathery stigmas comb airborne lightweight pollen grains out of passing breezes.",
          ),
        )

      PracticalLabType.MENDELIAN_GENETICS ->
        listOf(
          slider(
            id = "mg_1",
            title = "Sickle-Cell Risk Calculator",
            scenario = "Both parents carry heterozygous genotype AS × AS. Calculate percentage probability of an SS offspring per pregnancy.",
            objective = "Set SS genetic probability (%).",
            p1Label = "Probability (%)", p1Unit = "%", p1Range = 0f..100f, p1Init = 50f,
            outLabel = "Punnett Outcome", outUnit = "%", target = 25f, tol = 2f, gauge = 0f..100f,
            compute = { p, _ -> p },
            hint = "Punnett square AS × AS gives 1 AA : 2 AS : 1 SS.",
            explanation = "1 out of 4 equal genotypes is SS (25%).",
          ),
          console(
            id = "mg_2",
            title = "Blood Group Co-Dominance Cross",
            scenario = "A father has Blood Group AB (IᴬIᴮ) and mother is Group O (ii).",
            objective = "Identify the possible phenotypes among their children.",
            cALabel = "Possible Offspring", cAOptions = listOf("Group A or Group B only", "Group AB or Group O"),
            cBLabel = "Dominance Mode", cBOptions = listOf("Iᴬ & Iᴮ co-dominant over recessive i", "O dominant over A"),
            cAIdx = 0, cBIdx = 0,
            preview = { a, b ->
              val kids = if (a == 0) "50% Iᴬi (A), 50% Iᴮi (B)" else "AB or O"
              val dom = if (b == 0) "Multiple alleles + Co-dominance" else "Recessive"
              "Genetic Forecast: $kids ($dom)"
            },
            hint = "Group AB parent cannot donate an 'i' allele, so neither Group O nor Group AB appears.",
            explanation = "Every child inherits either Iᴬ or Iᴮ from the AB parent and i from Group O → Group A or B.",
          ),
          slider(
            id = "mg_3",
            title = "Dihybrid Ratio Segment",
            scenario = "In Mendel's F₂ dihybrid cross (RrYy × RrYy), how many out of 16 offspring display BOTH dominant traits?",
            objective = "Dial dominant-dominant proportion out of 16.",
            p1Label = "Proportion (/16)", p1Unit = "/16", p1Range = 1f..16f, p1Init = 4f,
            outLabel = "Selected Count", outUnit = "/16", target = 9f, tol = 0.5f, gauge = 1f..16f,
            compute = { c, _ -> c.roundToInt().toFloat() },
            hint = "Classic Mendelian dihybrid ratio: 9 : 3 : 3 : 1.",
            explanation = "9/16 express both dominant traits.",
          ),
        )

      PracticalLabType.EVOLUTION_VARIATION_LAB ->
        listOf(
          console(
            id = "ev_1",
            title = "Continuous vs Discontinuous Trait",
            scenario = "Compare human height/weight distribution across a Nigerian secondary school versus ABO blood groups.",
            objective = "Classify the trait showing polygenic environmental bell-curve spread.",
            cALabel = "Continuous Variation Example",
            cAOptions = listOf("Height & Leaf Length (Bell Curve)", "ABO Blood Group & Tongue Rolling"),
            cBLabel = "Genetic Basis",
            cBOptions = listOf("Polygenic + Environmental modification", "Single gene discrete alleles"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Population Trait: ${if (a == 0) "Normal bell-curve gradient" else "Discrete bars"} (${if (b == 0) "Polygenic" else "Single locus"})"
            },
            hint = "Traits measurable on a continuous ruler with intermediates (height, mass) are polygenic.",
            explanation = "Continuous variation spans intermediates seamlessly; discontinuous traits fall cleanly into fixed classes.",
          ),
          console(
            id = "ev_2",
            title = "Industrial Melanism Selection",
            scenario = "Soot blackens tree bark across industrial districts where bird predators hunt Peppered Moths.",
            objective = "Predict which allele becomes positively selected and why.",
            cALabel = "Surviving Moth Morph",
            cAOptions = listOf("Dark Melanic Carbonaria morph", "Pale Typica morph"),
            cBLabel = "Darwinian Mechanism",
            cBOptions = listOf("Camouflage boosts survival & reproduction", "Moths intentionally mutate soot colour"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Forest Fitness: ${if (a == 0) "Dark moths survive predation" else "Pale moths"} | Rule: ${if (b == 0) "Natural Selection" else "Lamarckism"}"
            },
            hint = "Pre-existing dark variants evade birds better on dark bark and pass on more alleles.",
            explanation = "Natural selection changes population allele frequencies through differential survival—never by acquired intention.",
          ),
          console(
            id = "ev_3",
            title = "Insect Social Caste Division",
            scenario = "Observe termites inside a Nigerian savanna termitarium.",
            objective = "Match sterile wingless Soldier cast vs Queen reproductive role.",
            cALabel = "Heavy Mandible Cast",
            cAOptions = listOf("Soldiers (colony defence)", "Drones (nuptial flight)"),
            cBLabel = "Evidence of Common Ancestry",
            cBOptions = listOf("Pentadactyl Homologous Limbs", "Insect wing vs Bird wing (Analogous)"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Behaviour & Anatomy: ${if (a == 0) "Soldier defence" else "Drone"} | Evolution: ${if (b == 0) "Homologous common ancestor" else "Convergent"}"
            },
            hint = "Pentadactyl limbs across whale flippers, bat wings, and human hands demonstrate divergent evolution from a shared ancestor.",
            explanation = "Social caste specialization aids colony fitness while homologous bones trace shared vertebrate ancestry.",
          ),
        )

      PracticalLabType.ECOLOGY_ENERGY_PYRAMID ->
        listOf(
          slider(
            id = "ep_1",
            title = "Lindeman 10% Trophic Transfer",
            scenario = "Savannah grass stores 20,000 kJ. Apply realistic 10% ecological transfer up to Secondary Consumers (Level 3).",
            objective = "Calculate and dial available Secondary Consumer energy (kJ).",
            p1Label = "Level 3 Energy", p1Unit = "kJ", p1Range = 50f..2500f, p1Init = 1500f,
            outLabel = "Selected Energy", outUnit = "kJ", target = 200f, tol = 30f, gauge = 50f..2500f,
            compute = { e, _ -> e },
            hint = "20,000 → (10%) 2,000 (Herbivores) → (10%) Secondary Consumers.",
            explanation = "Two 10% transfers reduce 20,000 kJ → 2,000 kJ → 200 kJ.",
          ),
          console(
            id = "ep_2",
            title = "Nigerian Biome Xerophyte vs Mangrove",
            scenario = "Compare plants thriving in Niger Delta tidal swamps against dry Sahel Savanna dunes.",
            objective = "Pair Mangrove breathing roots with Sahel drought adaptation.",
            cALabel = "Niger Delta Mangrove Root",
            cAOptions = listOf("Pneumatophores (aerial breathing roots)", "Sunken thick taproots"),
            cBLabel = "Sahel Xerophyte Leaf",
            cBOptions = listOf("Reduced spines + thick waxy cuticle", "Broad thin drip-tip blade"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Biome Adaptation: Mangrove=${if (a == 0) "Pneumatophores" else "Taproot"} | Sahel=${if (b == 0) "Spines/Wax" else "Broad leaf"}"
            },
            hint = "Waterlogged anaerobic mud demands stilt roots/pneumatophores; arid Sahel cuts transpiration with spines.",
            explanation = "Mangrove pneumatophores absorb O₂ above anoxic mud while desert xerophytes seal moisture with thick cuticles.",
          ),
          slider(
            id = "ep_3",
            title = "Capture-Recapture Population Estimate",
            scenario = "Tag 40 tilapia in Lake Kainji (M). Next week catch 50 fish (C), finding 10 tagged (R). Estimate total population P = M×C/R.",
            objective = "Dial total estimated lake tilapia population P.",
            p1Label = "Estimated Population", p1Unit = "fish", p1Range = 50f..500f, p1Init = 100f,
            outLabel = "Lincoln Estimate", outUnit = "fish", target = 200f, tol = 12f, gauge = 50f..500f,
            compute = { p, _ -> p },
            hint = "P = (40 × 50) / 10.",
            explanation = "(40 × 50) / 10 = 200 tilapia.",
          ),
        )

      PracticalLabType.BIOGEOCHEMICAL_SOIL_LAB ->
        listOf(
          console(
            id = "bs_1",
            title = "Nitrogen Cycle Bacteria Specialist",
            scenario = "Track critical soil transformations inside cowpea legume nodules and drained aerated farmland.",
            objective = "Match Nitrogen Fixation vs Denitrification bacteria accurately.",
            cALabel = "Root Nodule Fixer (N₂ → NH₄⁺)",
            cAOptions = listOf("Rhizobium", "Pseudomonas"),
            cBLabel = "Nitrite → Nitrate Oxidizer (NO₂⁻ → NO₃⁻)",
            cBOptions = listOf("Nitrobacter", "Nitrosomonas"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              val f = if (a == 0) "Rhizobium (symbiotic legume nodule)" else "Pseudomonas (denitrifying waste)"
              val n = if (b == 0) "Nitrobacter (NO₂⁻ → NO₃⁻)" else "Nitrosomonas (NH₄⁺ → NO₂⁻)"
              "Soil Microbiome Trace: $f + $n"
            },
            hint = "Rhizobium fixes N₂ in legumes; Nitrosomonas makes nitrite, then Nitrobacter completes nitrate.",
            explanation = "Aerated soil favours Nitrosomonas → Nitrobacter to supply plant-absorbable NO₃⁻.",
          ),
          console(
            id = "bs_2",
            title = "Soil Porosity & Water Retention",
            scenario = "Test equal 100 g samples of Clay, Sand, and Loam in funnels poured with 100 cm³ water.",
            objective = "Identify which soil drains fastest (excess leaching) vs supports crop root aeration best.",
            cALabel = "Fastest Drainage & Leaching",
            cAOptions = listOf("Sandy soil (coarse air spaces)", "Clay soil (waterlogged)"),
            cBLabel = "Best Agricultural Crop Soil",
            cBOptions = listOf("Loam (balanced sand + clay + humus)", "Pure clay"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Funnel Test: Fastest=${if (a == 0) "Sand" else "Clay"} | Optimal Farm=${if (b == 0) "Loam" else "Clay"}"
            },
            hint = "Loam mixes fine water-holding clay/humus with coarse air pores for aerobic root respiration.",
            explanation = "Loam maintains both mineral retention and O₂ pockets needed for active mineral uptake.",
          ),
          console(
            id = "bs_3",
            title = "Public Health Vector Control",
            scenario = "Combat endemic Malaria and River Blindness / Sleeping Sickness across rural basins.",
            objective = "Pair Plasmodium malaria vector with its exact interruption control.",
            cALabel = "Malaria Vector",
            cAOptions = listOf("Female Anopheles Mosquito", "Tsetse Fly (Glossina)"),
            cBLabel = "Target Vector Elimination",
            cBOptions = listOf("Drain stagnant water & treated bed nets", "Antibiotic milk alone"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Epidemiology Log: ${if (a == 0) "Female Anopheles" else "Tsetse Fly"} | Action: ${if (b == 0) "Breeding habitat drainage + nets" else "Other"}"
            },
            hint = "Female Anopheles breeds in calm stagnant water; Tsetse transmits sleeping sickness Trypanosoma.",
            explanation = "Interrupting mosquito aquatic larvae alongside insecticide-treated nets breaks Plasmodium transmission.",
          ),
        )

      else -> buildBiologyRounds(PracticalLabType.CELL_OSMOSIS_LAB)
    }

  fun buildEnglishRounds(labType: PracticalLabType): List<GamifiedRound> =
    when (labType) {
      PracticalLabType.PARTS_CLAUSES_LAB ->
        listOf(
          console(
            id = "eng_pc_1",
            title = "Grammatical Clause Identifier",
            scenario = "Clause: '\"WHAT THE WITNESS CONFESSED\" stunned the entire courtroom.'",
            objective = "Determine the underlined clause class and its exact grammatical function.",
            cALabel = "Clause Class",
            cAOptions = listOf("Noun Clause", "Adjectival Clause"),
            cBLabel = "Syntactic Function",
            cBOptions = listOf("Subject of verb 'stunned'", "Object of preposition"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Parse Tree: ${if (a == 0) "Noun Clause ('IT' test works)" else "Adjectival"} → ${if (b == 0) "Subject of 'stunned'" else "Prep object"}"
            },
            hint = "Replace the entire clause with 'IT': 'IT stunned the entire courtroom' makes complete sense!",
            explanation = "Substituting cleanly with 'It' directly before the main verb proves it functions as a Noun Clause Subject.",
          ),
          console(
            id = "eng_pc_2",
            title = "Dangling Modifier Repair",
            scenario = "Faulty Sentence: 'Walking hurriedly to assembly, a puddle splashed Tunde's trousers.'",
            objective = "Identify why the participle modifier fails and choose the true corrected subject.",
            cALabel = "Grammatical Error",
            cAOptions = listOf("Dangling Participle (puddle wasn't walking)", "Tense sequence split"),
            cBLabel = "Required Main Subject",
            cBOptions = listOf("'Tunde' must follow the comma immediately", "'Assembly' must be plural"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Editor Mark: ${if (a == 0) "Dangling Modifier" else "Tense"} → ${if (b == 0) "Walking hurriedly..., Tunde stepped into a puddle" else "Keep puddle"}"
            },
            hint = "An opening participle phrase MUST immediately introduce the person performing the action.",
            explanation = "Placing 'Tunde' directly after the comma fixes the dangling modifier cleanly.",
          ),
          console(
            id = "eng_pc_3",
            title = "Word-Class Affix Shifter",
            scenario = "Track uncountable nouns vs pluralization and derivational suffixes (-ize, -tion, -ly).",
            objective = "Pair correct uncountable determiner with derivational verb form.",
            cALabel = "Uncountable Noun Quantifier",
            cAOptions = listOf("Much information / Pieces of equipment", "Many informations / Equipments"),
            cBLabel = "Verb Form from 'Modern'",
            cBOptions = listOf("Modernize (Verb)", "Modernity (Verb)"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Lexical Check: ${if (a == 0) "Much information ✓" else "Pluralized error ✗"} | ${if (b == 0) "Modernize (V)" else "Modernity (N)"}"
            },
            hint = "Information, advice, furniture, and equipment never take '-s'; '-ize' forms verbs while '-ity' forms abstract nouns.",
            explanation = "Use 'much information' / 'a piece of advice' and '-ize' for verbs in WAEC Lexis.",
          ),
        )

      PracticalLabType.SYNTAX_LEXIS_STUDIO ->
        listOf(
          console(
            id = "eng_sl_1",
            title = "Parenthetical vs Correlative Concord",
            scenario = "Sentence: 'The Principal, together with three vice-principals, ___ inspecting the lab.'",
            objective = "Locate the true governing subject and matching finite auxiliary verb.",
            cALabel = "True Head Subject",
            cAOptions = listOf("The Principal (singular before commas)", "The vice-principals (plural)"),
            cBLabel = "Agreeing Auxiliary",
            cBOptions = listOf("is / was", "are / were"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Concord Audit: Subject = ${if (a == 0) "The Principal" else "Vice-principals"} → Verb '${if (b == 0) "is" else "are"}'"
            },
            hint = "'Together with', 'as well as', and 'in addition to' are parenthetical and never compound the subject.",
            explanation = "Only 'and' compounds subjects cleanly; parenthetical phrases leave singular 'The Principal' in control of 'is'.",
          ),
          console(
            id = "eng_sl_2",
            title = "Semi-Negative Question Tag",
            scenario = "Sentence: 'Seldom had the committee disagreed over the budget, ___?'",
            objective = "Verify clause polarity and select the mandatory WAEC question tag.",
            cALabel = "Clause Polarity",
            cAOptions = listOf("Negative ('seldom' is semi-negative)", "Positive statement"),
            cBLabel = "Correct Question Tag",
            cBOptions = listOf("had it?", "hadn't it?"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { _, b ->
              "Tag Preview: '...over the budget, ${if (b == 0) "had it?" else "hadn't it?"}'"
            },
            hint = "Words like seldom, scarcely, rarely, hardly, and barely carry negative force → pair with POSITIVE tag!",
            explanation = "Because 'seldom' negates the statement, the inverted auxiliary 'had' stays positive: 'had it?'.",
          ),
          console(
            id = "eng_sl_3",
            title = "Subjunctive & Type-3 Inversion",
            scenario = "Sentence A: 'It is high time students ___ serious.'  |  Sentence B: '___ I seen him, I would have greeted him.'",
            objective = "Lock the required overdue past tense and conditional inversion marker.",
            cALabel = "'It is high time...' Verb",
            cAOptions = listOf("became / got (Past V₂ for overdue present)", "become / get (Present)"),
            cBLabel = "Inverted Type-3 Opening",
            cBOptions = listOf("Had I seen him...", "Was I seen him..."),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Syntax Lock: ${if (a == 0) "became (past form)" else "become"} | ${if (b == 0) "Had I seen" else "Was I seen"}"
            },
            hint = "'It is high time + subject' requires Past Simple; 'Had + S + V₃' replaces 'If S had + V₃'.",
            explanation = "Subjunctive 'became' signals overdue present action, while 'Had I seen' condenses Type-3 unreal past.",
          ),
        )

      PracticalLabType.LEXIS_IDIOMS_REGISTER_LAB ->
        listOf(
          console(
            id = "eng_li_1",
            title = "Courtroom vs Banking Register",
            scenario = "Fill legal cloze: 'The magistrate ___ the accused OF all charges after examining the forensic ___.'",
            objective = "Choose the idiomatic courtroom collocation and trial record noun.",
            cALabel = "Legal Preposition Verb",
            cAOptions = listOf("acquitted ... OF", "acquitted ... FROM"),
            cBLabel = "Trial Outcome Document",
            cBOptions = listOf("verdict / evidence", "dividend / overdraft"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Judicial Cloze: '${if (a == 0) "acquitted OF" else "acquitted FROM"}' + '${if (b == 0) "verdict" else "dividend"}'"
            },
            hint = "In WAEC English, one is always acquitted OF a charge (never from), and convicted OF.",
            explanation = "Judicial register uses 'acquitted of', 'arraigned before', and 'verdict' (unlike banking 'dividend/overdraft').",
          ),
          console(
            id = "eng_li_2",
            title = "Phrasal Verb Precision Switch",
            scenario = "Differentiate 'call off', 'put off', and 'take after' cleanly in JAMB Lexis.",
            objective = "Match 'postpone till next Friday' and 'resemble her grandmother'.",
            cALabel = "Postpone Until Later",
            cAOptions = listOf("put off", "call off (means cancel permanently)"),
            cBLabel = "Resemble an Older Relative",
            cBOptions = listOf("take after", "take over"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Phrasal Check: Postpone='${if (a == 0) "put off" else "call off"}' | Resemble='${if (b == 0) "take after" else "take over"}'"
            },
            hint = "'Call off' cancels completely (the match was called off due to flood); 'put off' delays to a later date.",
            explanation = "Exact phrasal distinctions ('put off' vs 'call off', 'take after' vs 'take up') appear every UTME sitting.",
          ),
          console(
            id = "eng_li_3",
            title = "Mandatory WAEC Prepositions",
            scenario = "Correct these two common Nigerian English collocation errors: 'congratulate ___' and 'prefer tea ___ coffee'.",
            objective = "Select the standard British-WAEC prepositions.",
            cALabel = "Congratulate + Prep",
            cAOptions = listOf("congratulate her ON her success", "congratulate her FOR her success"),
            cBLabel = "Prefer + Comparative Prep",
            cBOptions = listOf("prefer tea TO coffee", "prefer tea THAN coffee"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Collocation Std: ${if (a == 0) "congratulate ON ✓" else "congratulate FOR ✗"} | ${if (b == 0) "prefer TO ✓" else "prefer THAN ✗"}"
            },
            hint = "Always 'congratulate ON', 'prefer ... TO', 'comprise' (no 'of'), and 'discuss' (no 'about').",
            explanation = "Standard WAEC English enforces 'congratulate on' and 'prefer ... to' (never 'than').",
          ),
        )

      PracticalLabType.ORAL_ENGLISH_STRESS ->
        listOf(
          console(
            id = "eng_o_1",
            title = "Suffix Stress Locator",
            scenario = "Word: 'e-co-NO-mic' vs 'e-LEC-tri-cal'. Apply the -ic / -ical penultimate rule.",
            objective = "Select the stressed syllable index on 'pho-to-GRAPH-ic' and its part of speech shift.",
            cALabel = "Stressed Syllable ('pho-to-GRAPH-ic')", cAOptions = listOf("1st (PHO-to-graph-ic)", "3rd (pho-to-GRAPH-ic)"),
            cBLabel = "Noun vs Verb Stress ('CON-duct' / 'con-DUCT')", cBOptions = listOf("Noun = 1st | Verb = 2nd", "Noun = 2nd | Verb = 1st"),
            cAIdx = 1, cBIdx = 0,
            preview = { a, b ->
              val s1 = if (a == 0) "PHO-to-graph-ic" else "pho-to-GRAPH-ic"
              val nv = if (b == 0) "CON-duct (n.) / con-DUCT (v.)" else "Inverted"
              "Stress Studio Audio Pattern: $s1 | $nv"
            },
            hint = "Words ending in -ic pull primary stress directly onto the syllable before -ic.",
            explanation = "-ic forces penultimate stress (pho-to-GRAPH-ic), and two-syllable noun/verb pairs stress 1st for noun, 2nd for verb.",
          ),
          console(
            id = "eng_o_2",
            title = "JAMB Emphatic Contrast",
            scenario = "Target Sentence: 'ADA bought the BLUE dress yesterday.'",
            objective = "Select which interrogative question triggers contrast specifically on BLUE.",
            cALabel = "Targeted Focus", cAOptions = listOf("BLUE (adjective contrast)", "ADA (subject contrast)"),
            cBLabel = "Matching Question", cBOptions = listOf("Did Ada buy the RED dress yesterday?", "Did Chinedu buy the blue dress?"),
            cAIdx = 0, cBIdx = 0,
            preview = { a, b -> "Stress Focus = ${if (a == 0) "BLUE" else "ADA"} contrasted against Q${b + 1}" },
            hint = "The correct JAMB question contradicts ONLY the single capitalized word.",
            explanation = "'Did Ada buy the RED dress yesterday?' leaves every detail intact except the stressed adjective BLUE.",
          ),
          console(
            id = "eng_o_3",
            title = "-ation Penultimate Rule",
            scenario = "Test stress placement on 'e-du-CA-tion' and 're-con-ci-li-A-tion'.",
            objective = "Lock the syllable carrying primary stress in -tion / -sion nouns.",
            cALabel = "Stress Rule", cAOptions = listOf("2nd-to-last syllable (right before -tion)", "Always 1st syllable"),
            cBLabel = "Correct Output", cBOptions = listOf("e-du-CA-tion", "E-du-ca-tion"),
            cAIdx = 0, cBIdx = 0,
            preview = { _, b -> if (b == 0) "Primary Peak: -CA-tion" else "Primary Peak: E-" },
            hint = "English suffixes -tion, -sion, -ic always anchor stress immediately before the suffix.",
            explanation = "-tion places primary stress directly on the preceding syllable: e-du-CA-tion.",
          ),
        )

      PracticalLabType.PHONETICS_CONSONANTS_LAB ->
        listOf(
          console(
            id = "eng_ph_1",
            title = "Long /iː/ vs Short /ɪ/ Trap",
            scenario = "Spot deceptive English spellings across 'quay', 'women', 'police', and 'village'.",
            objective = "Match the word sharing long /iː/ with 'seat' and short /ɪ/ with 'sit'.",
            cALabel = "Matches /iː/ (seat)",
            cAOptions = listOf("quay / police / key", "women / busy"),
            cBLabel = "Matches /ɪ/ (sit)",
            cBOptions = listOf("women / village", "key / police"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "IPA Pair: /iː/=${if (a == 0) "quay/police ✓" else "women ✗"} | /ɪ/=${if (b == 0) "women/village ✓" else "key ✗"}"
            },
            hint = "Never trust 'o' or 'e' spelling blindly: 'women' = /wɪmɪn/ (short /ɪ/), whereas 'quay' = /kiː/ (long /iː/).",
            explanation = "'quay' & 'police' carry long /iː/, while 'women' & 'village' hold short /ɪ/.",
          ),
          console(
            id = "eng_ph_2",
            title = "Past Tense '-ed' Allomorph",
            scenario = "Listen closely to final consonants before adding '-ed': 'washed', 'wanted', 'begged'.",
            objective = "Select the true pronunciation of '-ed' after voiceless /ʃ/ ('wash') and alveolar /t/ ('want').",
            cALabel = "'washed' (-ed after voiceless /ʃ/)",
            cAOptions = listOf("Pronounced /t/ (/wɒʃt/)", "Pronounced /ɪd/"),
            cBLabel = "'wanted' (-ed after /t/)",
            cBOptions = listOf("Pronounced /ɪd/ (/wɒntɪd/)", "Pronounced /d/"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Allomorph Output: washed=${if (a == 0) "/t/" else "/ɪd/"} | wanted=${if (b == 0) "/ɪd/" else "/d/"}"
            },
            hint = "Voiceless p, k, f, s, ʃ, tʃ trigger /t/; ONLY /t/ or /d/ stems trigger an extra syllable /ɪd/.",
            explanation = "'washed' ends in /t/ (voiceless assimilation), while 'wanted' adds /ɪd/.",
          ),
          console(
            id = "eng_ph_3",
            title = "Silent Consonant Detector",
            scenario = "Audit JAMB/WAEC phonetic spoilers: 'subtle', 'psalm', 'sword', 'corps'.",
            objective = "Identify which letters stay completely silent in 'subtle' and 'corps' (military unit).",
            cALabel = "Silent Letter in 'subtle'",
            cAOptions = listOf("Silent 'b' (/sʌtl/)", "Silent 't'"),
            cBLabel = "'corps' (army unit) Sounds Like",
            cBOptions = listOf("/kɔː/ (like 'core' — p & s silent!)", "/kɔːps/ (like corpse)"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Phonetic Check: subtle=${if (a == 0) "no /b/" else "no /t/"} | corps=${if (b == 0) "/kɔː/" else "/kɔːps/"}"
            },
            hint = "'corps' (French military loanword) drops both p and s; 'subtle' drops b like 'debt' and 'doubt'.",
            explanation = "'subtle' pronounces /sʌtl/ (silent b) and military 'corps' is /kɔː/.",
          ),
        )

      PracticalLabType.COMPREHENSION_ESSAY_LAB ->
        listOf(
          console(
            id = "eng_ce_1",
            title = "WAEC Formal Letter Blueprint",
            scenario = "Write a letter to the Commissioner of Education urging better rural laboratory equipment.",
            objective = "Verify recipient address placement, title heading, and exact subscription sign-off.",
            cALabel = "Address Count & Salutation",
            cAOptions = listOf("2 Addresses (Top-right + Left) + 'Dear Sir,'", "1 Address + 'Dear Commissioner,'"),
            cBLabel = "Mandatory Sign-Off",
            cBOptions = listOf("'Yours faithfully,' + Signature + Full Name", "'Yours sincerely,' + First Name"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Script Format: ${if (a == 0) "2 Addrs + Formal Salutation" else "Informal format"} | ${if (b == 0) "Yours faithfully + Full Name" else "First name only"}"
            },
            hint = "Formal letters require BOTH writer and recipient addresses, a centered underlined heading, and 'Yours faithfully,' (no apostrophe!).",
            explanation = "Formal WAEC scripts deduct mechanical accuracy marks if recipient address, signature, or surname is omitted.",
          ),
          console(
            id = "eng_ce_2",
            title = "Summary Mindless-Lifting Penalty",
            scenario = "Passage sentence: 'Unregulated artisanal dredging erodes coastal mangrove nurseries and decimates local fish stocks.' Question: State TWO effects in two sentences.",
            objective = "Reject verbatim phrase-lifting and choose concise own-word grammatical sentences.",
            cALabel = "Full-Mark Own-Word Summary",
            cAOptions = listOf("1. Uncontrolled dredging destroys coastal mangrove habitats. 2. It also depletes nearby fish populations.", "Washing away coastal mangroves and decimating fish."),
            cBLabel = "Fatal WAEC Fragment Rule",
            cBOptions = listOf("Every summary point MUST be a full subject-verb sentence", "Verbless bullet fragments get full marks"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Marker Grade: ${if (a == 0) "5/5 Paraphrased Sentences" else "Half/Zero penalty for lifting"} | ${if (b == 0) "Valid S+V syntax" else "Fragment penalty"}"
            },
            hint = "Lifting whole clauses verbatim loses half marks; verbless fragments lose marks too.",
            explanation = "WAEC rewards crisp paraphrased complete sentences addressing strictly the number of points requested.",
          ),
          console(
            id = "eng_ce_3",
            title = "Inference & Tone Detector",
            scenario = "Author writes: 'Few citizens could suppress an ironic smile as the flood-relief committee met inside a waterlogged hall.'",
            objective = "Diagnose the author's dominant tone and rhetorical figure.",
            cALabel = "Dominant Writer Tone",
            cAOptions = listOf("Satirical / Ironic", "Jubilant / Eulogy"),
            cBLabel = "Comprehension Synonym Rule",
            cBOptions = listOf("Replacement MUST match exact tense & word class", "Any rough dictionary definition works"),
            cAIdx = 0,
            cBIdx = 0,
            preview = { a, b ->
              "Passage Audit: Tone=${if (a == 0) "Ironic contrast" else "Praise"} | Lexis=${if (b == 0) "Class + Tense matched" else "Unmatched"}"
            },
            hint = "A flood committee flooded out of its own hall highlights glaring situational irony.",
            explanation = "Recognizing tone ('ironic/satirical') and preserving exact part of speech in replacement questions locks full comprehension scores.",
          ),
        )

      else -> buildEnglishRounds(PracticalLabType.ORAL_ENGLISH_STRESS)
    }

  fun buildSocialScienceRounds(labType: PracticalLabType): List<GamifiedRound> =
    when (labType) {
      PracticalLabType.ECONOMICS_ELASTICITY_MARKET_LAB ->
        listOf(
          slider(
            id = "ec_1",
            title = "PED Revenue Sensitivity",
            scenario = "A sachet water price jumps by 20% while quantity demanded drops by 10%.",
            objective = "Calculate and dial Price Elasticity of Demand |PED|.",
            p1Label = "Magnitude |PED|", p1Unit = "", p1Range = 0.1f..2.5f, p1Init = 1.5f,
            outLabel = "Selected |PED|", outUnit = "", target = 0.50f, tol = 0.08f, gauge = 0.1f..2.5f,
            compute = { p, _ -> p },
            hint = "|PED| = 10% / 20% = 0.50 (Price Inelastic → Total Revenue rises).",
            explanation = "|PED| = 0.50 (< 1) means demand is inelastic, so price hikes raise Total Revenue.",
          ),
          slider(
            id = "ec_2",
            title = "Market Clearing Equilibrium",
            scenario = "Demand Qd = 100 − 2P and Supply Qs = 20 + 3P. Tune Price P (₦) to clear the market with zero surplus or shortage.",
            objective = "Dial market price P (₦) so Qd − Qs = 0.",
            p1Label = "Market Price P", p1Unit = "₦", p1Range = 4f..32f, p1Init = 8f,
            outLabel = "Excess Demand (Qd − Qs)", outUnit = "units", target = 0f, tol = 2.5f, gauge = -60f..60f,
            compute = { p, _ -> (100f - 2f * p) - (20f + 3f * p) },
            hint = "100 − 2P = 20 + 3P → 5P = 80 → P = ₦16.",
            explanation = "At P = ₦16, both Qd and Qs clear equally at 68 units.",
          ),
          slider(
            id = "ec_3",
            title = "Average Cost Optimizer",
            scenario = "Total Cost TC = ₦400 fixed + ₦30 × Q variable at output Q = 20 units.",
            objective = "Set Average Cost AC = TC / Q (₦/unit).",
            p1Label = "Average Cost AC", p1Unit = "₦", p1Range = 20f..80f, p1Init = 30f,
            outLabel = "Selected AC", outUnit = "₦", target = 50f, tol = 2.5f, gauge = 20f..80f,
            compute = { ac, _ -> ac },
            hint = "TC = 400 + 600 = ₦1,000 → AC = 1000 / 20.",
            explanation = "AC = AFC (20) + AVC (30) = ₦50 per unit.",
          ),
        )

      PracticalLabType.ECONOMICS_MACRO_POLICY_LAB ->
        listOf(
          slider(
            id = "emac_1",
            title = "CBN Credit Multiplier",
            scenario = "CBN sets Cash Reserve Ratio (CRR) r = 20% (0.20). Commercial banks receive ₦100M new deposits.",
            objective = "Dial total credit expansion capacity (₦ Millions) = 100 / r.",
            p1Label = "Credit Expansion", p1Unit = "₦M", p1Range = 100f..1000f, p1Init = 200f,
            outLabel = "Banking Capacity", outUnit = "₦M", target = 500f, tol = 25f, gauge = 100f..1000f,
            compute = { c, _ -> c },
            hint = "Multiplier k = 1 / 0.20 = 5 → 5 × ₦100M.",
            explanation = "A 20% reserve ratio produces a 5× multiplier (₦500M total deposits).",
          ),
          slider(
            id = "emac_2",
            title = "Keynesian Expenditure Multiplier",
            scenario = "With MPC = 0.80, government injects ₦50B new road infrastructure investment.",
            objective = "Dial resulting total National Income expansion ΔY (₦ Billion).",
            p1Label = "Income Gain ΔY", p1Unit = "₦B", p1Range = 50f..400f, p1Init = 100f,
            outLabel = "Selected ΔY", outUnit = "₦B", target = 250f, tol = 15f, gauge = 50f..400f,
            compute = { y, _ -> y },
            hint = "k = 1 / (1 − 0.80) = 5 → ΔY = 5 × 50.",
            explanation = "Multiplier 1/(1 − 0.80) = 5 amplifies ₦50B into ₦250B GDP expansion.",
          ),
          console(
            id = "emac_3",
            title = "Anti-Inflation CBN Policy Mix",
            scenario = "Demand-pull inflation spikes rapidly. Configure CBN monetary levers to contract excess liquidity.",
            objective = "Choose contractionary Monetary Policy Rate (MPR) and Open Market Operation actions.",
            cALabel = "CBN Interest Rate (MPR)", cAOptions = listOf("Raise MPR (tight credit)", "Slash MPR to 2%"),
            cBLabel = "Open Market Operations", cBOptions = listOf("Sell Treasury Bills to banks", "Buy back bills"),
            cAIdx = 0, cBIdx = 0,
            preview = { a, b ->
              "Policy Stance: ${if (a == 0) "Higher MPR" else "Cheap credit"} + ${if (b == 0) "Selling OMO drains bank liquidity" else "Printing liquidity"}"
            },
            hint = "Contractionary policy raises borrowing costs and sells bonds to absorb cash.",
            explanation = "Raising MPR and selling government securities dampens aggregate money supply.",
          ),
        )

      PracticalLabType.GOVERNMENT_ORGANS_FEDERALISM_LAB ->
        listOf(
          console(
            id = "gov_1",
            title = "1999 Legislative List Arbiter",
            scenario = "Sort policy powers cleanly across Nigeria's 1999 Federal Constitutional Lists.",
            objective = "Assign Currency/Defence vs Primary Education & Motor Parks to their constitutional tiers.",
            cALabel = "Currency, Defence & Aviation", cAOptions = listOf("Exclusive Legislative List", "Residual List"),
            cBLabel = "Primary Markets & Refuse Disposal", cBOptions = listOf("Exclusive Federal", "Fourth Schedule Local Government"),
            cAIdx = 0, cBIdx = 1,
            preview = { a, b -> "Constitutional Map: Tier A=${if (a == 0) "Exclusive" else "Residual"} | Tier B=${if (b == 0) "Federal" else "Local Govt"}" },
            hint = "Defence & currency sit strictly on the 68-item Exclusive List; markets & motor parks sit under Local Governments.",
            explanation = "The 1999 Constitution reserves national sovereignty items exclusively to the Federal Assembly.",
          ),
          console(
            id = "gov_2",
            title = "1963 vs 1979 System Switch",
            scenario = "Compare Nigeria's First Republic Westminster model (1963) vs Second Republic Executive model (1979).",
            objective = "Identify Head of State vs Executive accountability under the 1963 Parliamentary Republic.",
            cALabel = "1963 Power Split", cAOptions = listOf("Fused Cabinet + Ceremonial President", "Strict Separation of Powers"),
            cBLabel = "1963 Supreme Final Court", cBOptions = listOf("Privy Council in London", "Supreme Court of Nigeria"),
            cAIdx = 0, cBIdx = 1,
            preview = { a, b -> "1963 Republic Brief: ${if (a == 0) "Prime Minister + President" else "Presidential"} | Final Court: ${if (b == 1) "Supreme Court of Nigeria" else "Privy Council"}" },
            hint = "The 1963 Republican Constitution abolished appeals to the British Privy Council while keeping the parliamentary cabinet.",
            explanation = "Nigeria's 1963 Constitution made the Supreme Court final and separated Head of State (Azikiwe) from Head of Government (Balewa).",
          ),
          console(
            id = "gov_3",
            title = "Federalism Checks & Impeachment",
            scenario = "Maintain constitutional checks without violating Separation of Powers.",
            objective = "Pair Judicial Review with Executive Veto Override cleanly.",
            cALabel = "Strikes Down Unconstitutional Acts", cAOptions = listOf("Judiciary (Judicial Review)", "Civil Service"),
            cBLabel = "Overrides Presidential Veto", cBOptions = listOf("Simple majority", "2/3 Joint National Assembly Majority"),
            cAIdx = 0, cBIdx = 1,
            preview = { _, _ -> "Checks & Balances Engine Verified" },
            hint = "Only a two-thirds supermajority overrides a presidential veto under Section 58.",
            explanation = "Judicial review guards constitutional supremacy while a 2/3 legislative supermajority checks executive veto.",
          ),
        )

      else -> buildSocialScienceRounds(PracticalLabType.ECONOMICS_ELASTICITY_MARKET_LAB)
    }
}
