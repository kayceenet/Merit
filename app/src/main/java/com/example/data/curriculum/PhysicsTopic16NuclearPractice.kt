package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 16 (Nuclear Physics: Radioactivity, Half-Life & Binding Energy).
 */
internal object PhysicsTopic16NuclearPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Remaining vs Decayed Mass & Radiocarbon Artifact Dating",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "(a) Cobalt-60 has a half-life T_½ = 5.3 years. Starting with a 64.0 g hospital radiotherapy pellet, calculate (i) the mass remaining undecayed and (ii) the mass decayed after 21.2 years. (b) Charcoal excavated from an ancient Nok iron-smelting furnace exhibits 1/8 of the specific Carbon-14 activity of living wood (T_½ = 5,730 years). Estimate the age of the charcoal.",
        steps =
          listOf(
            "Step 1 — (a) Find elapsed half-lives n = t / T_½ = 21.2 / 5.3 = 4 half-lives.",
            "Step 2 — Remaining undecayed mass (M1): N = N₀ (1/2)ⁿ = 64.0 × (1/2)⁴ = 64.0 / 16 = 4.0 g.",
            "Step 3 — Decayed mass: N_decayed = N₀ − N = 64.0 − 4.0 = 60.0 g.",
            "Step 4 — (b) Match remaining fraction to powers of 1/2: 1/8 = (1/2)³ ⇒ n = 3 half-lives elapsed ⇒ Age t = 3 × 5,730 = 17,190 years.",
          ),
        finalAnswer = "(a) 4.0 g remaining; 60.0 g decayed   |   (b) 17,190 years",
        examinerTrap =
          "Reporting the 4.0 g remaining mass when the question specifically asks for the mass THAT HAS DECAYED (60.0 g)!",
      ),
      WorkedExample(
        title = "Background Radiation Correction & Decay Constant λ",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core)",
        problemStatement =
          "A Geiger–Müller counter placed beside a newly prepared isotope sample initially registers 500 counts/min in a laboratory where the steady ambient background radiation is 20 counts/min. After 36 minutes, the meter reads 80 counts/min. Calculate (a) the true half-life T_½ of the isotope and (b) its decay constant λ in min⁻¹ and s⁻¹ (ln 2 ≈ 0.693).",
        steps =
          listOf(
            "Step 1 — Subtract constant 20 cpm background from BOTH readings BEFORE halving: Net initial R₀ = 500 − 20 = 480 cpm; Net final R(36) = 80 − 20 = 60 cpm.",
            "Step 2 — Find ratio R(36) / R₀ = 60 / 480 = 1/8 = (1/2)³ ⇒ n = 3 half-lives elapsed in 36 minutes.",
            "Step 3 — (a) Half-life T_½ = t / n = 36 / 3 = 12.0 minutes (= 720 s).",
            "Step 4 — (b) Decay constant λ = 0.693 / T_½ = 0.693 / 12.0 = 0.0578 min⁻¹, or 0.693 / 720 = 9.63 × 10⁻⁴ s⁻¹.",
          ),
        finalAnswer = "(a) T_½ = 12.0 min (720 s)   |   (b) λ = 0.0578 min⁻¹ (9.63 × 10⁻⁴ s⁻¹)",
        examinerTrap =
          "Dividing raw 500 → 80 directly without subtracting the 20 cpm ambient background first!",
      ),
      WorkedExample(
        title = "Balancing Natural Decay Series & Artificial Transmutation",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "(a) Uranium-238 (²³⁸₉₂U) decays through a natural chain into stable Lead-206 (²⁰⁶₈₂Pb) by emitting x alpha (α) particles and y beta-minus (β⁻) particles. Determine x and y. (b) Balance the bombardment equation: ⁷₃Li + ¹₁H → ⁴₂He + Q, identifying Q completely.",
        steps =
          listOf(
            "Step 1 — (a) Write overall conservation: ²³⁸₉₂U → ²⁰⁶₈₂Pb + x(⁴₂He) + y(⁰₋₁e).",
            "Step 2 — Solve x from top nucleon numbers A (since β⁻ has A = 0): 238 = 206 + 4x ⇒ 4x = 32 ⇒ x = 8 alpha particles.",
            "Step 3 — Solve y from bottom atomic numbers Z: 92 = 82 + 2(8) − 1(y) = 98 − y ⇒ y = 6 beta-minus particles.",
            "Step 4 — (b) Balance ⁷₃Li + ¹₁H: Left A = 7 + 1 = 8, Left Z = 3 + 1 = 4. Subtracting one ⁴₂He leaves Q with A = 8 − 4 = 4 and Z = 4 − 2 = 2 ⇒ Q is another Helium-4 nucleus (⁴₂He)!",
          ),
        finalAnswer = "(a) 8 α and 6 β⁻ particles   |   (b) Q = ⁴₂He (another alpha particle)",
        examinerTrap =
          "Adding +1y instead of subtracting −1y for negative β⁻ (⁰₋₁e) electrons when balancing bottom Z totals!",
      ),
      WorkedExample(
        title = "Binding Energy from Mass Defect (1 u ≡ 931.5 MeV) & Reactor Mass Loss",
        examSource = "WAEC / JAMB Application Worked Problem",
        problemStatement =
          "(a) A Deuteron (²₁H) nucleus has measured rest mass 2.01355 u, while a free proton weighs 1.00728 u and a free neutron weighs 1.00867 u (1 u = 931.5 MeV; 1 MeV = 1.60 × 10⁻¹³ J). Find its mass defect in u and binding energy per nucleon in MeV. (b) If a nuclear fission plant produces 900 MW electrical output at 30% thermal-to-electric efficiency, how much mass Δm disappears completely each second (c = 3.00 × 10⁸ m/s)?",
        steps =
          listOf(
            "Step 1 — (a) Sum free nucleon masses: m_parts = m_p + m_n = 1.00728 + 1.00867 = 2.01595 u.",
            "Step 2 — Mass defect Δm = 2.01595 − 2.01355 = 0.00240 u.",
            "Step 3 — Total Binding Energy BE = 0.00240 × 931.5 = 2.236 MeV. Since Deuteron has A = 2 nucleons, BE / A = 2.236 / 2 = 1.12 MeV/nucleon.",
            "Step 4 — (b) Required thermal power P_th = P_elec / η = 900 MW / 0.30 = 3,000 MW = 3.00 × 10⁹ J/s.",
            "Step 5 — Mass annihilated per second: Δm / t = P_th / c² = (3.00 × 10⁹) / (9.00 × 10¹⁶) = 3.33 × 10⁻⁸ kg/s (~33.3 μg every second!).",
          ),
        finalAnswer = "(a) Δm = 0.00240 u; BE/A = 1.12 MeV/nucleon   |   (b) 3.33 × 10⁻⁸ kg/s",
        examinerTrap =
          "Dividing total binding energy by proton number Z instead of total nucleon number A, or forgetting to divide electrical output by 0.30 efficiency to get total thermal energy!",
      ),
      WorkedExample(
        title = "Fission Neutron Balance, Initial Activity A = λN & Fusion Comparison",
        examSource = "Higher-Order Synthesis Worked Problem",
        problemStatement =
          "(a) Complete the U-235 thermal fission reaction and find neutron count k: ²³⁵₉₂U + ¹₀n → ¹⁴⁴₅₆Ba + ⁸⁹₃₆Kr + k(¹₀n). (b) How many radioactive atoms N exist in a pure Cobalt-60 hospital source whose current activity is A = 3.70 × 10¹⁰ Bq (1 Ci), given T_½ = 5.27 years ≈ 1.66 × 10⁸ s (ln 2 = 0.693)?",
        steps =
          listOf(
            "Step 1 — (a) Sum left nucleons: 235 + 1 = 236; protons: 92 + 0 = 92. Right daughters carry A = 144 + 89 = 233 and Z = 56 + 36 = 92.",
            "Step 2 — Remaining nucleons carried by free neutrons: k = 236 − 233 = 3 neutrons (¹₀n).",
            "Step 3 — (b) Compute decay constant λ = 0.693 / T_½ = 0.693 / (1.66 × 10⁸ s) = 4.17 × 10⁻⁹ s⁻¹.",
            "Step 4 — From activity law A = λ N: N = A / λ = (3.70 × 10¹⁰ s⁻¹) / (4.17 × 10⁻⁹ s⁻¹) = 8.87 × 10¹⁸ radioactive Co-60 atoms.",
          ),
        finalAnswer = "(a) k = 3 neutrons (¹₀n)   |   (b) λ = 4.17 × 10⁻⁹ s⁻¹; N = 8.87 × 10¹⁸ atoms",
        examinerTrap =
          "Leaving T_½ in years inside A = λN while Activity is in Becquerels (decays per SECOND)!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A hospital nuclear-leak pipeline tracer (Sodium-24, half-life T_½ = 15.0 hours) reads 510 counts/min on a GM detector placed in a trench with a steady ambient background count of 30 counts/min. (a) What total GM reading will the detector display 45.0 hours later? (b) Compute the decay constant λ of Sodium-24 in hours⁻¹.",
      difficulty = "WAEC Paper 2 / JAMB Standard",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1: Subtract the 30 counts/min background from 510 BEFORE applying half-life halving.",
          "Hint 2: Find n = 45.0 / 15.0 half-lives, halve the net initial sample activity n times, then add 30 counts/min background BACK to get total meter reading.",
          "Hint 3: Calculate λ = 0.693 / T_½ directly with T_½ = 15.0 hours.",
        ),
      expectedApproach =
        "Subtract background (510 − 30) → compute n = 45/15 = 3 half-lives → halve net count → restore +30 background → divide 0.693 by 15.0 h.",
      completeSolution =
        "(a) Initial net sample rate = 510 − 30 = 480 counts/min.\n" +
          "Number of half-lives elapsed n = 45.0 / 15.0 = 3 half-lives.\n" +
          "Net sample rate after 45 h = 480 × (1/2)³ = 480 / 8 = 60 counts/min.\n" +
          "Total GM detector reading = 60 + 30 = 90 counts/min.\n" +
          "(b) Decay constant λ = 0.693 / 15.0 = 0.0462 hour⁻¹.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Oncology Co-60 Radiotherapy & Tc-99m Diagnostic Imaging (ABUTH / LUTH)",
        industryDomain = "Nuclear Medicine & Oncology",
        narrative =
          "Teaching hospitals in Nigeria use shielded Cobalt-60 teletherapy units (γ photons, T_½ = 5.3 yr) to destroy deep malignant tumours while rotating beams around the tumour centre to spare skin, and short-lived Technetium-99m (T_½ = 6 h) pure-gamma tracers for organ imaging.",
        examConnection =
          "Explains why short-half-life pure γ emitters serve internal medical tracers while dense lead collimators and long-half-life γ sources handle external tumour treatment.",
      ),
      RealLifeScenario(
        title = "Nok Terracotta & Igbo-Ukwu Archaeological Carbon-14 Dating",
        industryDomain = "Archaeology & Cultural Heritage",
        narrative =
          "Archaeologists excavating ancient Nigerian smelting furnaces and Igbo-Ukwu bronze-casting wood residues measure the tiny surviving fraction of Carbon-14 (T_½ = 5,730 yr) after organism death to pinpoint historical dates up to ~50,000 years.",
        examConnection =
          "Direct real-world calculation applying (1/2)^n and explaining why non-living ancient rocks require Uranium-238 (4.5 billion yr) rather than Carbon-14.",
      ),
      RealLifeScenario(
        title = "CERD Ile-Ife & SHESTCO Abuja Nuclear Research and Industrial Gauges",
        industryDomain = "Research Reactors & Manufacturing QC",
        narrative =
          "Nigeria's NIRR-1 research reactor (Zaria) and nuclear science centres at Ile-Ife and Sheda apply neutron activation analysis to assay mineral ores cleanly, while local packaging plants deploy Strontium-90 β⁻ gauges to keep extruded plastic sheet thickness uniform.",
        examConnection =
          "Tests moderator vs control-rod materials, neutron activation equations (A + 1, Z unchanged before β decay), and β⁻ partial-absorption thickness control.",
      ),
      RealLifeScenario(
        title = "NNRA Radiation Protection, Personal Film Badges & Quarantine Food Sterilization",
        industryDomain = "Health Physics & Industrial Safety",
        narrative =
          "Under Nigerian Nuclear Regulatory Authority (NNRA) standards, radiographers wear clip-on film badge dosimeters (with aluminium/lead filters separating β vs γ exposure), store sources inside locked lead castles, maintain maximum distance with long tongs, and irradiate export spices/medical syringes with γ rays without making them radioactive.",
        examConnection =
          "Important distinction: gamma irradiation kills bacteria without inducing radioactivity in food or syringes, and ALARA rests on Time, Distance (1/d²), and Shielding.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Heating a radioactive sample to 1,000 °C or dissolving it in strong acid speeds up its half-life.",
        whyStudentsBelieveIt = "Students over-generalize collision-rate rules from chemical reactions to atomic nuclei.",
        correctUnderstanding = "Nuclear decay happens deep inside the positively charged nucleus (~10⁻¹⁵ m), completely shielded from thermal collisions, pressure, electric fields, or chemical reactions.",
        avoidanceRule = "Treat half-life T_½ and decay constant λ as strictly unalterable nuclear constants!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "To predict a GM counter reading later, divide the total initial meter reading directly by 2ⁿ even when ambient background count exists.",
        whyStudentsBelieveIt = "Students forget that part of every GM reading comes from room cosmic rays and building minerals rather than the isotope sample.",
        correctUnderstanding = "Background count rate from cosmic rays and concrete stays constant forever; only the net sample activity decays by (1/2)ⁿ.",
        avoidanceRule = "Subtract background FIRST, halve the sample net rate, then add background BACK if total GM reading is asked!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Beta-minus (β⁻) decay lowers atomic number Z by 1 because a particle leaves the nucleus.",
        whyStudentsBelieveIt = "Students assume losing any nuclear particle must decrease proton number Z just as alpha decay does.",
        correctUnderstanding = "Inside the nucleus, a neutral neutron converts into a proton (+1) + ejected electron (⁰₋₁e): nucleon total A stays unchanged while proton count Z INCREASES by +1!",
        avoidanceRule = "Always balance bottom charges explicitly: Z_parent = Z_daughter + (−1) ⇒ Z_daughter = Z_parent + 1!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Control rods slow neutrons down, while the moderator absorbs excess neutrons to shut down a nuclear reactor.",
        whyStudentsBelieveIt = "Students guess from the word 'moderate' that it cuts chain power, confusing slowing speed with removing neutrons.",
        correctUnderstanding = "Roles are strictly opposite: Graphite / heavy water (D₂O) is the MODERATOR that slows fast neutrons without absorbing them, while Boron / Cadmium CONTROL RODS absorb excess neutrons.",
        avoidanceRule = "Remember 'Control absorbs (Boron/Cadmium); Moderator slows (Graphite/D₂O)'!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Oncology Co-60 Bunker, Borehole Isotopes & Nuclear Energy Audit",
      format = "Health Physics & Nuclear Engineering Brief",
      nigerianScenario =
        "You are assisting a Nigerian university teaching hospital and radiation safety team auditing a Cobalt-60 radiotherapy source, checking groundwater Carbon-14 age, and verifying safe reactor shielding and decay chains.",
      stages =
        listOf(
          "Balance multi-step α and β⁻ transmutation equations and separate α/β/γ beams magnetically.",
          "Determine net GM counter readings using background subtraction and compute elapsed C-14 age.",
          "Compute nuclear mass-defect energy ΔE = Δmc² and distinguish moderator vs control rods cleanly.",
        ),
      rubricCriteria =
        listOf(
          "Conserves nucleon number A and atomic number Z across multi-step α/β⁻/γ chains without error.",
          "Subtracts constant background rate before applying (1/2)^n halving.",
          "Converts mass defect cleanly into Joules/MeV and states distinct roles of reactor moderator and control rods.",
        ),
      modelResponse =
        "Balancing Thorium-232 through 1 α and 1 β⁻ gives ²²⁸₈₉Ac (A = 228, Z = 89). A sample dropping to 12.5% C-14 spans 3 half-lives (3 × 5,730 = 17,190 years). A 0.02 kg mass defect liberates ΔE = 0.02 × 9.0 × 10¹⁶ = 1.8 × 10¹⁵ J; Boron/Cadmium rods absorb excess neutrons while Graphite slows them.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_16_1",
            criterionTitle = "Alpha & Beta Balancing Audit",
            prompt = "Thorium-232 (²³²₉₀Th) emits one alpha (⁴₂He) particle followed by one beta-minus (⁰₋₁e) particle. What are the final mass number A and atomic number Z of the daughter nucleus?",
            options = listOf(
              "A = 228, Z = 88",
              "A = 228, Z = 89",
              "A = 230, Z = 87",
              "A = 232, Z = 91",
            ),
            correctIndex = 1,
            feedback = "Alpha reduces A by 4 (232→228) and Z by 2 (90→88); beta-minus leaves A at 228 and increments Z by +1 to 89.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_16_2",
            criterionTitle = "Carbon-14 Groundwater & Charcoal Dating",
            prompt = "Ancient charcoal excavated from an iron-smelting site retains 12.5% (1/8) of living Carbon-14 activity (T_½ = 5,730 years). Estimate its age.",
            options = listOf(
              "5,730 years",
              "11,460 years",
              "17,190 years",
              "22,920 years",
            ),
            correctIndex = 2,
            feedback = "12.5% = 1/8 = (1/2)³ spans exactly 3 half-lives: 3 × 5,730 = 17,190 years.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_16_3",
            criterionTitle = "Mass Defect & Reactor Control Check",
            prompt = "A nuclear reaction exhibits total mass defect Δm = 0.020 kg (c = 3.0 × 10⁸ m/s). What energy is released, and which reactor component absorbs excess neutrons to lower chain power?",
            options = listOf(
              "1.8 × 10¹⁵ J; Boron or Cadmium control rods",
              "1.8 × 10¹⁵ J; Graphite moderator blocks",
              "6.0 × 10⁶ J; Boron or Cadmium control rods",
              "9.0 × 10¹⁶ J; Heavy water (D₂O) coolant",
            ),
            correctIndex = 0,
            feedback = "ΔE = Δmc² = 0.020 × 9.0 × 10¹⁶ = 1.8 × 10¹⁵ J, and Boron/Cadmium control rods absorb excess neutrons.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "α(−4A, −2Z); β⁻(0A, +1Z); γ(0A, 0Z); N = N₀(1/2)ⁿ = N₀e^(−λt); T_½ = 0.693/λ; ΔE = Δmc²; 1 u = 931.5 MeV.",
      symbolLegend =
        listOf(
          "α = ⁴₂He (paper stops, max ionizer)",
          "β⁻ = ⁰₋₁e (5 mm Al stops, fast e⁻)",
          "γ = Photon (thick Pb, zero bend)",
          "Decayed fraction = 1 − (1/2)ⁿ",
          "Subtract Background FIRST!",
          "BE/A peak: ⁵⁶Fe (~8.8 MeV/u)",
          "Moderator: Graphite/D₂O (slows n)",
          "Control Rod: Boron/Cd (absorbs n)",
        ),
      commonTraps =
        listOf(
          "Halving ambient background count alongside sample counts.",
          "Subtracting 1 instead of adding +1 to Z during β⁻ decay.",
          "Confusing decayed fraction with remaining fraction (1−(1/2)ⁿ vs (1/2)ⁿ).",
          "Swapping Moderator (slows neutrons) and Control Rods (absorbs neutrons).",
        ),
      memoryAid = "Top A only drops by 4 per α; β⁻ adds +1 to bottom Z! Always subtract background BEFORE halving!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_16_1",
        topic = "Nuclear Composition & Isotopes",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Nuclear Structure",
        question = "Why do two isotopes of Uranium, ²³⁵₉₂U and ²³⁸₉₂U, undergo identical chemical reactions yet differ sharply in nuclear fission behaviour and half-life?",
        options = listOf(
          "Both contain 92 protons and 92 outer electrons governing chemistry, while ²³⁸U carries 3 extra neutrons altering nuclear binding stability",
          "Both contain the same number of neutrons (143), while ²³⁸U has 3 extra protons",
          "Chemistry depends strictly on neutron count while radioactivity depends on outer electrons",
          "²³⁵U carries zero neutrons in its nucleus",
        ),
        correctIndex = 0,
        hint = "Chemical reactions involve orbital electrons (= Z), whereas nuclear stability depends on both Z and neutron count N = A − Z!",
        stepByStepSolution =
          "Both isotopes share Z = 92 protons and 92 orbital electrons (giving identical chemical bonding), whereas ²³⁵₉₂U has 143 neutrons and ²³⁸₉₂U has 146 neutrons (3 extra neutrons change nuclear stability).",
        optionExplanations =
          listOf(
            "Correct — equal Z (92 electrons/protons) fixes identical chemistry, while different neutron counts (143 vs 146) alter nuclear behaviour.",
            "Incorrect — isotopes share the same proton count Z = 92, never different proton counts.",
            "Incorrect — chemistry depends on outer electrons (= Z), and radioactivity depends on the nucleus!",
            "Incorrect — ²³⁵₉₂U has 235 − 92 = 143 neutrons.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_2",
        topic = "Field Deflection of α, β, γ",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Radioactivity",
        question = "A collimated mixed beam of α, β⁻, and γ rays enters perpendicularly into a uniform magnetic field pointing INTO the page. Which statement accurately describes all three paths?",
        options = listOf(
          "α bends sharply downward, β⁻ bends gently upward, and γ bends slowly downward",
          "α bends gently in one direction, β⁻ bends much more sharply in the OPPOSITE direction, and γ passes completely undeflected",
          "α and γ travel straight while only β⁻ deflects",
          "α and β⁻ bend identically in opposite directions because both carry equal charge-to-mass ratio",
        ),
        correctIndex = 1,
        hint = "Check charge signs (+2 vs −1 vs 0) and remember r = mv/(qB): α is ~7,300× heavier than an electron!",
        stepByStepSolution =
          "Because α (+2) and β⁻ (−1) carry opposite charges, magnetic Lorentz force pushes them in opposite curves. Since α is ~7,300× more massive than β⁻, α has a much larger radius (gentle bend) while light β⁻ curves sharply; uncharged γ goes straight.",
        waecMarkingScheme = "A1: Opposite curved deflections with sharper β⁻ curvature; γ completely undeflected.",
        optionExplanations =
          listOf(
            "Incorrect — heavy α always curves much more gently than tiny β⁻, and neutral γ never bends.",
            "Correct — opposite charges bend α and β⁻ in opposite senses, light β⁻ curves much tighter, and uncharged γ flies straight.",
            "Incorrect — charged α experiences Lorentz force F = qvB just as β⁻ does.",
            "Incorrect — charge-to-mass ratio of β⁻ is thousands of times greater than α's.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_3",
        topic = "Shielding & Ionizing Power",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Knowledge",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Radiation Properties",
        question = "Arrange α, β⁻, and γ radiations in INCREASING order of penetrating power through matter (lowest penetration first, highest last):",
        options = listOf(
          "γ < β⁻ < α",
          "β⁻ < α < γ",
          "α < β⁻ < γ",
          "α < γ < β⁻",
        ),
        correctIndex = 2,
        hint = "Which radiation stops at a thin sheet of paper vs 5 mm aluminium vs thick dense lead?",
        stepByStepSolution =
          "Ionizing power runs α > β⁻ > γ, so penetration runs in the exact reverse order: α (paper) < β⁻ (5 mm Al) < γ (thick Pb).",
        optionExplanations =
          listOf(
            "Incorrect — gives decreasing penetrating order (or increasing ionizing power order).",
            "Incorrect — β⁻ penetrates far deeper than α (which stops in paper).",
            "Correct — penetrating ability increases cleanly from α (paper) to β⁻ (aluminium) to γ (thick lead).",
            "Incorrect — γ photons are much more penetrating than β⁻ electrons.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_4",
        topic = "Natural Decay Balancing",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Decay Series",
        question = "When parent nucleus ²³⁸₉₂U transforms through several steps into daughter ²²⁶₈₈Ra, how many alpha (α) and beta-minus (β⁻) particles have been emitted?",
        options = listOf(
          "3 α and 2 β⁻",
          "3 α and 4 β⁻",
          "2 α and 3 β⁻",
          "6 α and 2 β⁻",
        ),
        correctIndex = 0,
        hint = "Use ΔA = 238 − 226 = 4x first, then check 92 = 88 + 2x − y!",
        stepByStepSolution =
          "Mass drop ΔA = 238 − 226 = 12 ⇒ alpha count x = 12 / 4 = 3 α.\n" +
            "Atomic number conservation: 92 = 88 + 2(3) − y = 94 − y ⇒ y = 2 β⁻.",
        waecMarkingScheme = "M1: 4x = 238 − 226 ⇒ x = 3; M1: 92 = 88 + 6 − y ⇒ A1: y = 2 (3 α, 2 β⁻).",
        optionExplanations =
          listOf(
            "Correct — 3 α removes 12 nucleons (238→226) and drops Z to 86; 2 β⁻ lifts Z from 86 to 88.",
            "Incorrect — 3 α + 4 β⁻ would end at Z = 92 − 6 + 4 = 90 (Th) instead of 88.",
            "Incorrect — 2 α only lowers mass by 8 (to 230, not 226).",
            "Incorrect — 6 α lowers mass by 24 (to 214).",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_5",
        topic = "Artificial Nuclear Reaction",
        examType = "JAMB",
        year = 2019,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Nuclear Equations",
        question = "In Chadwick's historic 1932 nuclear bombardment experiment:  ⁹₄Be + ⁴₂He → ¹²₆C + X, identify particle X.",
        options = listOf(
          "A proton (¹₁H)",
          "A free neutron (¹₀n)",
          "A beta-minus electron (⁰₋₁e)",
          "A gamma photon (⁰₀γ)",
        ),
        correctIndex = 1,
        hint = "Total A on left = 9 + 4 = 13; total Z on left = 4 + 2 = 6. Subtract ¹²₆C!",
        stepByStepSolution =
          "A conservation: 9 + 4 = 12 + A_X ⇒ A_X = 1. Z conservation: 4 + 2 = 6 + Z_X ⇒ Z_X = 0 ⇒ X is ¹₀n (free neutron).",
        optionExplanations =
          listOf(
            "Incorrect — proton ¹₁H yields Z = 6 + 1 = 7 ≠ 6.",
            "Correct — ¹₀n preserves A = 13 and Z = 6 cleanly.",
            "Incorrect — electron ⁰₋₁e gives A = 12 ≠ 13 and Z = 5 ≠ 6.",
            "Incorrect — γ leaves A = 12 rather than 13.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_6",
        topic = "Half-Life Graphical Analysis",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.HALF_LIFE_DECAY_CURVE,
        sourceBasis = "Original WAEC WASSCE-style graph practice aligned to Sec. V Decay Curves",
        question = "Use the decay curve below (zero ambient background) to determine (i) the isotope's half-life T_½, (ii) the predicted count rate at t = 24 hours, and (iii) the fraction that has DECAYED by t = 18 hours.",
        options = listOf(
          "T_½ = 6 hours; A(24 h) = 50 counts/min; decayed at 18 h = 7/8 (87.5%)",
          "T_½ = 12 hours; A(24 h) = 200 counts/min; decayed at 18 h = 1/8 (12.5%)",
          "T_½ = 6 hours; A(24 h) = 0 counts/min; decayed at 18 h = 7/8 (87.5%)",
          "T_½ = 6 hours; A(24 h) = 50 counts/min; decayed at 18 h = 1/8 (12.5%)",
        ),
        correctIndex = 0,
        hint = "Read time when 800 halves to 400 (t = 6 h); check 18 h = 3 half-lives (remaining 100/800 = 1/8); then halve 100 once more for t = 24 h!",
        stepByStepSolution =
          "Graph drops 800 → 400 in 6 h ⇒ T_½ = 6 hours.\n" +
            "At t = 24 h = 4 half-lives: A(24) = 800 × (1/2)⁴ = 50 counts/min.\n" +
            "At t = 18 h = 3 half-lives: 100/800 = 1/8 remains, so 1 − 1/8 = 7/8 (87.5%) has decayed!",
        waecMarkingScheme = "B1: T_½ = 6 h read from 800→400; A1: A(24 h) = 50 cpm; A1: 7/8 decayed.",
        optionExplanations =
          listOf(
            "Correct — T_½ = 6 h (800→400), A(24 h) = 50 cpm (4th half-life), and 7/8 has decayed by 18 h.",
            "Incorrect — reads quarter-life (800→200 at 12 h) instead of half-life.",
            "Incorrect — radioactive exponential decay halves 100 → 50 rather than hitting zero at 24 h.",
            "Incorrect — swaps remaining fraction (1/8) for decayed fraction (7/8) at 18 h.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_7",
        topic = "Background Count Correction",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Practical Count Rates",
        question = "A sample placed in front of a GM tube records 280 counts/s initially and drops to 70 counts/s after 40 minutes. If the steady ambient background count in the laboratory is 40 counts/s, calculate the sample's true half-life.",
        options = listOf(
          "10.0 minutes",
          "13.3 minutes",
          "20.0 minutes",
          "40.0 minutes",
        ),
        correctIndex = 1,
        hint = "Subtract 40 counts/s from BOTH 280 and 70 before taking the decay ratio!",
        stepByStepSolution =
          "Net initial rate = 280 − 40 = 240 counts/s.\n" +
            "Net final rate = 70 − 40 = 30 counts/s.\n" +
            "Ratio = 30 / 240 = 1/8 = (1/2)³ ⇒ n = 3 half-lives in 40 minutes ⇒ T_½ = 40 / 3 = 13.3 minutes.",
        optionExplanations =
          listOf(
            "Incorrect — uses arbitrary guessing instead of net ratio 240 → 30 (3 half-lives).",
            "Correct — subtracting 40 background gives 240 → 30 (factor of 8 = 2³), so T_½ = 40/3 = 13.3 min.",
            "Incorrect — forgets to subtract the 40 c/s background (280/70 = 4 = 2² gives 40/2 = 20 min trap!).",
            "Incorrect — treats 40 minutes as one single half-life.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_8",
        topic = "Decay Constant λ & Physical Immunity",
        examType = "JAMB",
        year = 2018,
        cognitiveLevel = "Application",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Decay Constant",
        question = "Polonium-214 has a very short half-life of T_½ = 2.0 × 10⁻⁴ s. Taking ln 2 ≈ 0.693, what is its decay constant λ, and what happens if the sample is cooled to 4 K in liquid helium?",
        options = listOf(
          "λ = 3,465 s⁻¹; decay constant λ remains completely unchanged at 4 K",
          "λ = 1.39 × 10⁻⁴ s⁻¹; cooling slows decay rate proportionally to Kelvin temperature",
          "λ = 3,465 s⁻¹; cooling halves the decay constant λ",
          "λ = 5,000 s⁻¹; cooling stops radioactivity completely",
        ),
        correctIndex = 0,
        hint = "λ = 0.693 / T_½, and check whether extreme cooling alters a nuclear decay constant!",
        stepByStepSolution =
          "λ = 0.693 / (2.0 × 10⁻⁴ s) = 3,465 s⁻¹ (≈ 3.47 × 10³ s⁻¹). Because nuclear decay is independent of temperature, λ remains unchanged at 4 K.",
        optionExplanations =
          listOf(
            "Correct — λ = 0.693 / 0.0002 = 3,465 s⁻¹, and cooling to 4 K leaves nuclear decay unchanged.",
            "Incorrect — multiplies 0.693 × T_½ instead of dividing, and wrongly assumes thermal dependence.",
            "Incorrect — temperature cannot slow down or halve any nuclear decay constant.",
            "Incorrect — divides 1 / T_½ instead of 0.693 / T_½.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_9",
        topic = "Mass Defect & ΔE = Δmc²",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Application",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Binding Energy",
        question = "In a nuclear reaction, total mass of reactants exceeds total mass of products by 5.0 × 10⁻⁴ kg. Taking c = 3.0 × 10⁸ m/s, calculate the liberated energy and identify why Helium-4 (BE/A = 7.1 MeV) is far more stable than Deuterium (BE/A = 1.1 MeV).",
        options = listOf(
          "4.5 × 10¹³ J; ⁴He has higher binding energy per nucleon so greater work per nucleon is needed to break it apart",
          "1.5 × 10⁵ J; ⁴He has smaller mass defect than Deuterium",
          "4.5 × 10¹⁶ J; Deuterium is more stable because its BE/A is lower",
          "4.5 × 10¹⁰ J; stability depends strictly on atomic mass A regardless of BE/A",
        ),
        correctIndex = 0,
        hint = "Square c carefully in ΔE = Δm c², and check higher vs lower BE/A!",
        stepByStepSolution =
          "ΔE = Δm c² = (5.0 × 10⁻⁴) × (3.0 × 10⁸)² = 5.0 × 10⁻⁴ × 9.0 × 10¹⁶ = 4.5 × 10¹³ J.\n" +
            "Higher binding energy per nucleon (7.1 vs 1.1 MeV/nucleon) means nucleons inside ⁴He sit in a much deeper energy well and are far tighter bound.",
        waecMarkingScheme = "M1: 5.0×10⁻⁴ × (3×10⁸)²; A1: 4.5×10¹³ J; B1: Higher BE/A means tighter nuclear binding.",
        optionExplanations =
          listOf(
            "Correct — ΔE = 4.5 × 10¹³ J and higher BE/A directly signifies stronger average nucleon binding.",
            "Incorrect — forgets to square speed of light c.",
            "Incorrect — misplaces power of 10 by 10³ and inverts the stability meaning of BE/A.",
            "Incorrect — shifts decimal power downward by 10³ and ignores BE/A.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_10",
        topic = "Nuclear Reactor Components",
        examType = "WAEC",
        year = 2019,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original WAEC WASSCE-style practice aligned to Sec. V Fission Reactors",
        question = "In a thermal Uranium-235 fission power reactor, contrast the exact functions and materials of the MODERATOR and the CONTROL RODS:",
        options = listOf(
          "Moderator (Boron/Cadmium) absorbs neutrons; Control Rods (Graphite/D₂O) slow fast neutrons",
          "Moderator (Graphite or Heavy Water D₂O) slows fast fission neutrons without absorbing them; Control Rods (Boron or Cadmium) absorb excess neutrons to regulate or halt the chain reaction",
          "Both Graphite and Cadmium cool the steam turbine directly",
          "Moderator converts neutrons into electrons while Control Rods shield workers outside the building",
        ),
        correctIndex = 1,
        hint = "Which one slows neutrons to thermal energy vs removes neutrons cleanly to throttle reactor power?",
        stepByStepSolution =
          "Graphite or Heavy Water (D₂O) moderator slows fast MeV neutrons down to ~0.025 eV thermal speeds so U-235 captures them cleanly. Boron or Cadmium control rods absorb neutrons to prevent supercritical escalation.",
        waecMarkingScheme = "B1: Graphite/D₂O moderator slows neutrons; B1: Boron/Cadmium control rods absorb excess neutrons.",
        optionExplanations =
          listOf(
            "Incorrect — reverses both the roles and the materials of Moderator and Control Rods.",
            "Correct — Moderator (Graphite/D₂O) thermalizes fast neutrons; Control Rods (Boron/Cadmium) absorb excess neutrons.",
            "Incorrect — water, CO₂ gas, or liquid sodium act as the heat-transfer coolant.",
            "Incorrect — dense concrete + steel/lead forms the outer biological shield.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_11",
        topic = "Fission vs Solar Fusion",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Comprehension",
        sourceBasis = "Original JAMB UTME-style practice aligned to Sec. 30 Fusion & Stars",
        question = "Solar energy radiating continuously from the Sun originates from thermonuclear fusion of Hydrogen into Helium. Why does this reaction require core temperatures around 1.5 × 10⁷ K?",
        options = listOf(
          "To boil Helium nuclei into radioactive Uranium atoms",
          "To give positively charged Hydrogen nuclei enough kinetic energy to overcome mutual electrostatic repulsion and come within Strong Nuclear Force range (~10⁻¹⁵ m)",
          "To slow down thermal neutrons before they strike Hydrogen",
          "Because Carbon-14 cannot decay below 10⁷ K",
        ),
        correctIndex = 1,
        hint = "Unlike neutral neutrons entering Uranium, protons/deuterons BOTH carry positive electric charge!",
        stepByStepSolution =
          "Since protons carry like (+1) charges, Coulomb repulsion pushes approaching nuclei apart. Core temperatures ~10⁷ K provide extreme kinetic energy enabling nuclei to collide within femtometre Strong Nuclear range and fuse.",
        optionExplanations =
          listOf(
            "Incorrect — Hydrogen fuses upward into Helium rather than turning into Uranium.",
            "Correct — extreme kinetic speeds at >10⁷ K overcome electrostatic proton–proton repulsion.",
            "Incorrect — Hydrogen fusion requires no neutrons or graphite moderator.",
            "Incorrect — Carbon-14 decay occurs steadily at room temperature.",
          ),
      ),
      PracticeQuestion(
        id = "ex_phy_16_12",
        topic = "Isotope Selection & Radiation Safety",
        examType = "NECO",
        year = 2022,
        cognitiveLevel = "Synthesis",
        sourceBasis = "Original NECO SSCE-style practice aligned to Sec. V Peaceful Nuclear Uses",
        question = "A Nigerian university hospital stores sealed Gamma syringes sterilized by Cobalt-60, uses Technetium-99m for liver scans, and employs Film Badge Dosimeters for staff. Which statement is scientifically ACCURATE across all three practices?",
        options = listOf(
          "Cobalt-60 gamma sterilization makes medical syringes slightly radioactive; Tc-99m must emit α particles for sharp liver scans; Film badges alarm loudly when limits exceed",
          "Cobalt-60 gamma sterilization kills microbes without making syringes radioactive; Tc-99m's short ~6 h half-life + pure γ minimizes internal organ dose; Film badges record cumulative staff exposure silently",
          "Technetium-99m needs a 5,000-year half-life so hospitals never restock; Film badges replace lead aprons as shielding",
          "Alpha sources handle sterilization inside thick metal shipping boxes while long forceps shorten distance",
        ),
        correctIndex = 1,
        hint = "Evaluate three separate claims: induced radioactivity after γ sterilization, ideal internal tracer emission/T_½, and active vs cumulative detector!",
        stepByStepSolution =
          "Gamma photons from Co-60 destroy microbial DNA cleanly WITHOUT making sterilized plastics/metals radioactive. Ideal internal medical tracers use short half-life pure γ emitters (like Tc-99m, 6 h) that exit safely. Film badges accumulate blackening silently to monitor personal monthly dose.",
        optionExplanations =
          listOf(
            "Incorrect — γ rays do not induce radioactivity in syringes, internal α burns cells, and film badges have no siren (GM counters beep).",
            "Correct — accurately summarizes Co-60 sterilization safety, Tc-99m tracer criteria, and cumulative film-badge dosimetry.",
            "Incorrect — a 5,000-year internal tracer would expose patients for life, and badges only measure—never block—radiation.",
            "Incorrect — α cannot penetrate thin packaging boxes, and long forceps INCREASE (never shorten!) distance.",
          ),
      ),
    )
}
