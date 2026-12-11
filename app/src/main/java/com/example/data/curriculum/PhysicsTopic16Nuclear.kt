package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 16:
 * Nuclear Physics: Radioactivity, Half-Life & Binding Energy (Final Physics Module 05 lesson,
 * bringing Physics Specialization to 16 / 16 = 100% Complete).
 * Mapped explicitly to JAMB UTME Section 30 (Nuclear Physics) and WAEC WASSCE Section V.
 */
object PhysicsTopic16Nuclear {

  val lesson: Lesson =
    Lesson(
      id = "phys_16_nuclear",
      moduleId = "phys_mod_5",
      subjectId = "physics",
      title = "Nuclear Physics: Radioactivity, Half-Life & Binding Energy",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 30 • WAEC Sec. V Nuclear Physics & Radioactivity",
      prerequisites = listOf("phys_14_em_ac", "phys_15_quantum_electronics"),
      dependencySummary =
        "Applies eV ↔ Joule conversions, magnetic Lorentz deflection qvB (Topic 14), and Planck photons (Topic 15) inside atomic nuclei to analyze α/β/γ decay chains, half-life background correction, mass defect ΔE = Δmc², fission reactors, and solar fusion.",
      learningOutcomes =
        listOf(
          "Explain atomic nucleus composition (A, Z, N = A − Z), classify isotopes/isobars/isotones, and state why the strong nuclear force binds protons despite electrostatic repulsion.",
          "Contrast α, β⁻, β⁺, and γ radiations across charge, mass, ionizing power, shielding penetration, electric/magnetic field deflection, and detection devices.",
          "Balance natural radioactive decay chains (²³⁸U → ²⁰⁶Pb) and artificial nuclear transmutation reactions using nucleon (A) and charge (Z) conservation.",
          "Solve exponential decay N = N₀(1/2)ⁿ = N₀e^(−λt), relate decay constant λ = 0.693/T_½ and activity A = λN, and subtract background count rates properly.",
          "Calculate mass defect Δm, binding energy ΔE = Δmc² in Joules and MeV (1 u = 931.5 MeV), and explain stability from the binding-energy-per-nucleon curve.",
          "Distinguish controlled nuclear fission reactors (moderator, control rods, coolant, shield) from thermonuclear fusion powering the Sun, plus safe isotope applications.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 30 (Atomic & Nuclear Physics: Composition of the Nucleus, Radioactivity α/β/γ, Half-Life & Decay Constant, Nuclear Binding Energy, Fission, Fusion, Nigeria Energy & Medical Isotopes)",
          waecSection = "WAEC WASSCE Physics Sec. V (Atomic and Nuclear Physics: Isotopes, Natural & Artificial Radioactivity, Radiation Detectors, Half-Life Law, Mass-Energy Equivalence, Nuclear Reactors & Safety)",
          jambObjectives =
            listOf(
              "Identify constituents of the nucleus (protons, neutrons), define isotopes, and explain nuclear stability and spontaneous radioactive emission.",
              "Compare α, β, and γ radiations in terms of charge, mass, penetration, ionization power, and deflection in electric/magnetic fields.",
              "Balance nuclear equations for natural decay series and artificial bombardment, and solve half-life, decay constant λ, and background-count numerical problems.",
              "Apply Einstein's equation ΔE = Δmc² and binding energy concepts to distinguish nuclear fission (uranium thermal reactors) from thermonuclear fusion.",
              "State peaceful uses of radioisotopes in medicine, agriculture, archaeology (Carbon-14), and industry, plus radiation hazards and safety rules.",
            ),
          waecObjectives =
            listOf(
              "Explain ionizing effects of α, β, γ radiations and describe detection via Geiger–Müller (GM) tube, Wilson cloud chamber, and gold-leaf electroscope.",
              "Plot and interpret decay curves (Activity vs Time), determine half-life graphically, and account cleanly for constant background count rate.",
              "Distinguish clearly between Moderator (slowing neutrons) and Control Rods (absorbing excess neutrons) in a fission power reactor.",
              "Compute binding energy per nucleon using atomic mass units (1 u ≈ 931.5 MeV) and state radiation protection measures (shielding, distance, time).",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily test α/β⁻/γ properties & magnetic deflection, balancing decay equations to find emitted α and β⁻ particle counts, half-life remaining vs decayed fractions, background-count subtraction, ΔE = Δmc² calculations, and fission vs fusion distinctions.",
          jambSpecificFocus =
            "Fast calculation of number of α and β⁻ emissions from parent → daughter (²³⁸₉₂U → ²⁰⁶₈₂Pb), subtracting background count rate before halving, λ = 0.693/T_½, and swift ΔE = Δmc² powers-of-ten arithmetic.",
          waecSpecificFocus =
            "Structured Paper 2 definitions of half-life, mass defect, and binding energy; labelled nuclear reactor diagram functions (graphite/heavy water vs boron/cadmium); why chemical heat cannot speed up nuclear decay; and cloud-chamber track descriptions.",
          waecPracticalFocus =
            "WAEC Paper 3 & Laboratory Nuclear Data Analysis: Correcting Geiger–Müller count-rate tables by subtracting mean background count BEFORE computing half-lives or plotting log(A_net) vs t (slope = −λ); random statistical fluctuation precautions (long counting intervals, shielding source before reading background, handling sources with long tongs behind lead).",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Section 30: Nuclear Physics & Radioactivity)",
              "WAEC WASSCE Physics Syllabus (Section V: Atomic & Nuclear Physics)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Nuclear Physics)",
              "Nelkon, M. & Parker, P. — Advanced Level Physics (Radioactivity & Nuclear Energy)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Mass Number (A) & Atomic Number (Z)",
            definition = "Atomic number Z = number of protons (defines chemical element); Nucleon/Mass number A = protons + neutrons (Z + N). Neutron count N = A − Z.",
            simpleMeaning = "Top number A is total heavy nucleons; bottom number Z is proton count.",
            examUsage = "Both top A and bottom Z totals MUST stay equal on both sides of every nuclear arrow!",
          ),
          VocabularyEntry(
            term = "Isotopes, Isobars & Isotones",
            definition = "Isotopes have identical Z (protons) but different N/A (e.g. ¹²C, ¹⁴C); Isobars share the same A (different Z, e.g. ¹⁴C & ¹⁴N); Isotones share identical neutron count N.",
            simpleMeaning = "Isotopes = same chemical twin (same Z), different nuclear weight (different A).",
            examUsage = "Isotopes have identical chemical properties (same electron shell) but distinct radioactivity/half-lives!",
          ),
          VocabularyEntry(
            term = "Half-Life (T_½) & Decay Constant (λ)",
            definition = "Time taken for half of the radioactive nuclei present in any sample to disintegrate, related to decay probability per second λ by T_½ = (ln 2)/λ ≈ 0.693/λ.",
            simpleMeaning = "Fixed nuclear halving clock unaffected by temperature, pressure, or acid.",
            examUsage = "If T_½ is shorter, decay constant λ is LARGER (more active, faster decay)!",
          ),
          VocabularyEntry(
            term = "Background Radiation Count",
            definition = "Persistent ambient count rate recorded by a GM detector from cosmic rays, radon, soil/building rocks, and medical fallout even with no sample present.",
            simpleMeaning = "Room's permanent ambient click noise before you bring the radioactive rock near.",
            examUsage = "ALWAYS subtract background from total count FIRST, halve sample activity, then add background back!",
          ),
          VocabularyEntry(
            term = "Geiger–Müller (GM) Tube & Cloud Chamber",
            definition = "GM tube counts ionization avalanches inside low-pressure argon/halogen gas; Wilson Cloud Chamber condenses alcohol supersaturated vapour onto ion trails showing thick straight α, thin twisted β, and faint wispy γ tracks.",
            simpleMeaning = "Click-counter (GM tube) vs fog-trail camera (Cloud Chamber) revealing invisible rays.",
            examUsage = "α leaves thick straight tracks; β leaves thin irregular/deflected tracks!",
          ),
          VocabularyEntry(
            term = "Mass Defect (Δm) & Binding Energy",
            definition = "Difference between sum of free constituent nucleon masses and actual bound nucleus mass (Δm); equivalent energy ΔE = Δmc² needed to split a nucleus completely into separated nucleons.",
            simpleMeaning = "Missing mass converted into nuclear glue energy holding protons and neutrons tight.",
            examUsage = "Peak binding energy PER NUCLEON (~8.8 MeV at ⁵⁶Fe) marks maximum stability!",
          ),
          VocabularyEntry(
            term = "Moderator vs Control Rods",
            definition = "In a U-235 reactor, Moderator (graphite or heavy water D₂O) slows fast fission neutrons to thermal speed so fission continues; Control Rods (Boron or Cadmium) absorb excess neutrons to regulate or shut down chain reactions.",
            simpleMeaning = "Moderator = speed-bump slowing neutrons; Control Rod = brake sponge soaking up neutrons.",
            examUsage = "Never swap them! Removing control rods SPEEDS UP the reactor; removing moderator STOPS U-235 thermal fission.",
          ),
          VocabularyEntry(
            term = "Nuclear Fission vs Thermonuclear Fusion",
            definition = "Fission splits a heavy nucleus (²³⁵U) into two medium fragments + neutrons + energy; Fusion merges two light nuclei (²H + ³H → ⁴He + n) at >10⁷ K releasing even greater energy per kilogram.",
            simpleMeaning = "Fission = splitting heavy Uranium; Fusion = squeezing tiny Hydrogen nuclei like the Sun.",
            examUsage = "Fusion requires extreme temperature/pressure (~10⁷–10⁸ K) to overcome proton–proton Coulomb repulsion!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Nuclear Structure, Isotopes & the Strong Nuclear Force",
            explanation =
              "**Inside the Tiny Core**: Rutherford's alpha-scattering gold-foil experiment proved nearly 100% of an atom's mass and ALL positive charge sit inside a dense central **nucleus** (~`10⁻¹⁴ m`, 10,000× smaller than the `10⁻¹⁰ m` atom). A nuclide is written **`^A_Z X`**:\n" +
                "• **Atomic / Proton Number (`Z`)**: Number of protons (+1 charge each). Strictly defines the element's identity and chemical reactions.\n" +
                "• **Mass / Nucleon Number (`A`)**: Total **protons + neutrons (`A = Z + N`)** ⇒ Neutron count **`N = A − Z`**.\n" +
                "• **Nuclear Classification**:\n" +
                "  – **Isotopes**: Same `Z`, different `A` (e.g. `¹²₆C` stable vs `¹⁴₆C` radioactive; `²³⁵₉₂U` vs `²³⁸₉₂U`). Same electron shells ⇒ **identical chemical properties**, different mass & nuclear stability.\n" +
                "  – **Isobars**: Same `A`, different `Z` (e.g. `¹⁴₆C` & `¹⁴₇N`). **Isotones**: Same neutron count `N = A − Z` (e.g. `¹⁴₆C` & `¹⁶₈O`, both `N = 8`).\n\n" +
                "**Why Doesn't the Nucleus Explode?** Like-charged protons repel violently via long-range electrostatic repulsion (`F_e ∝ 1/r²`). Stability is rescued by the **Strong Nuclear Force** — an intensely attractive force acting identically between `p–p`, `p–n`, and `n–n` pairs, ONLY over tiny femtometre distances (`< 3 × 10⁻¹⁵ m`). Light stable nuclei stay near `N ≈ Z`; heavy nuclei (`Z > 20`) require **extra neutrons** (`N ≈ 1.5 Z` at Uranium) to dilute proton repulsion. Beyond **`Z = 82` (Lead)**, **every** element is naturally radioactive!",
            keyFormula = "^A_Z X:   N = A - Z   |   \\text{Isotopes: same } Z, \\text{ diff } A   |   r_{\\text{strong}} \\approx 10^{-15}\\text{ m}",
            examTip =
              "Isotopes react **identically in chemical equations** because chemical bonding depends only on outer electrons (`= Z`), whereas **radioactive stability** depends on the nucleus (`A` and `N/Z` ratio)!",
            mechanismWhyHow =
              "Why do heavy nuclei become unstable above Z = 82? Because electrostatic proton repulsion is long-range (every proton pushes EVERY other proton across the entire nucleus), whereas the Strong Nuclear Force saturates only across immediate nearest neighbours!",
            examIntelligence =
              "Classic JAMB/WAEC opening questions ask for proton/neutron/electron counts in ions or isotopes (e.g. `²³⁵₉₂U` has 92 protons, 143 neutrons), distinguish isotopes vs isobars, and explain why heavy nuclei need `N > Z`.",
            recap =
              "A = Z + N. Same Z = Isotopes (identical chemistry). Strong nuclear force beats Coulomb repulsion only at ~10⁻¹⁵ m. Heavy nuclei need extra neutrons; Z > 82 are unstable.",
            keyDistinctions =
              listOf(
                "Isotopes (same Z, identical chemistry, different density/radioactivity) vs Isobars (same A, completely different chemical properties).",
                "Electrostatic repulsion (long-range across entire nucleus) vs Strong Nuclear Force (short-range nearest-neighbour glue, charge-independent).",
                "Gold-foil thin-angle vs rare >90° backscatter proved the nucleus is tiny, massive, and positively charged.",
              ),
            examTestAngles =
              listOf(
                "Determine protons, neutrons, and electrons in a given nuclide `^A_Z X` (note: neutral atom electrons = Z).",
                "Explain why chemical heating, pressure, or combining Uranium into UF₆ cannot alter its radioactive decay rate.",
                "Identify which pair among 4 given nuclides represents isotopes vs isobars.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Compare the two nuclides ¹⁴₆C and ¹⁴₇N. How are these two nuclei classified relative to each other, and how do their neutron counts compare?",
                  options = listOf(
                    "Isotopes; both contain 8 neutrons",
                    "Isobars (same mass number A = 14); ¹⁴₆C has 8 neutrons while ¹⁴₇N has 7 neutrons",
                    "Isotones; both contain 7 protons",
                    "Isotopes; identical chemical properties",
                  ),
                  correctIndex = 1,
                  hint = "Compare top numbers (A) vs bottom numbers (Z), and subtract N = A − Z for each!",
                  explanation = "Both share identical mass number A = 14 with different proton numbers (Z = 6 vs 7), making them ISOBARS (different elements!). Neutron counts are 14 − 6 = 8 for Carbon-14 and 14 − 7 = 7 for Nitrogen-14.",
                  optionExplanations =
                    listOf(
                      "Incorrect — isotopes require identical atomic number Z, whereas Carbon (Z=6) and Nitrogen (Z=7) differ.",
                      "Correct — equal A = 14 with different Z makes them isobars, with N = 14−6 = 8 and N = 14−7 = 7 neutrons.",
                      "Incorrect — isotones must share equal neutron counts N, but 8 ≠ 7.",
                      "Incorrect — different Z means different electron shells and completely distinct chemical properties.",
                    ),
                ),
                MicroDrill(
                  prompt = "Why do stable heavy nuclei such as Gold (¹⁹⁷₇₉Au) and Lead (²⁰⁸₈₂Pb) contain significantly more neutrons than protons (N ≈ 1.5 Z)?",
                  options = listOf(
                    "Neutrons carry negative charge that neutralizes proton charge inside the nucleus",
                    "Extra neutrons add short-range Strong Nuclear attraction without adding long-range proton electrostatic repulsion",
                    "Extra neutrons orbit outside the nucleus alongside valence electrons",
                    "Protons slowly convert into alpha particles above Z = 20",
                  ),
                  correctIndex = 1,
                  hint = "How does a neutron participate in the Strong Force vs the Coulomb electric force?",
                  explanation = "Every proton added increases long-range Coulomb repulsion against all other protons in the nucleus. Neutrons are electrically neutral (zero Coulomb push) yet still pull strongly on neighbouring nucleons via the Strong Nuclear Force, stabilizing heavy nuclei.",
                  optionExplanations =
                    listOf(
                      "Incorrect — neutrons are electrically neutral (charge = 0), not negatively charged.",
                      "Correct — neutrons contribute Strong Nuclear binding glue without adding electrostatic repulsion.",
                      "Incorrect — neutrons reside tightly inside the central nucleus, never in electron shells.",
                      "Incorrect — alpha particles only emit during instability decay; extra neutrons actively preserve stability.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Properties, Field Deflection & Detection of α, β and γ Radiation",
            explanation =
              "Becquerel and Marie & Pierre Curie discovered spontaneous nuclear radiation (`α`, `β`, `γ`), sharply separated by electric/magnetic fields and shielding:\n\n" +
                "| Property | Alpha (`α = ⁴₂He`) | Beta (`β⁻ = ⁰₋₁e`) | Gamma (`γ`) |\n" +
                "|---|---|---|---|\n" +
                "| **Identity** | Helium-4 nucleus (`2p + 2n`) | Fast nuclear electron (`n → p + e⁻ + ν̄`) | High-frequency EM photon |\n" +
                "| **Mass & Charge** | Heavy (`4 u`), **`+2e`** | Light (`1/1840 u`), **`−1e`** | Zero rest mass, **`0` charge** |\n" +
                "| **Speed** | Slow (`~5–10% c`) | Fast (`up to ~95% c`) | Speed of light **`c = 3×10⁸ m/s`** |\n" +
                "| **Ionization Power** | **Highest** (strongest ionizer) | Moderate (~1/100 of α) | **Lowest** (weak indirect ionizer) |\n" +
                "| **Penetration / Shield** | Stopped by **paper / skin (~5 cm air)** | Stopped by **~5 mm Aluminium plate** | Needs **thick Lead (Pb) / concrete** |\n" +
                "| **E / B Field Deflection** | **Small curve** (heavy) toward **− plate** | **Large sharp curve** OPPOSITE α toward **+ plate** | **Undeflected** (straight!) |\n\n" +
                "**Detection Instruments**:\n" +
                "1. **Geiger–Müller (GM) Tube**: Low-pressure Argon + Bromine quench gas; ionizing ray triggers electron avalanche pulse across `~400 V` anode wire → digital scaler/ratemeter.\n" +
                "2. **Wilson Cloud Chamber**: Supersaturated alcohol vapour condenses along ion tracks (**α**: thick, straight, equal-length; **β**: thin, twisted/tortuous; **γ**: short wispy scattered recoil dots).\n" +
                "3. **Gold-Leaf Electroscope**: Ionized air discharges a charged electroscope rapidly (best for heavily ionizing α!). **Photographic film** blackens behind radiation (basis of **Film Badge Dosimeters**).",
            keyFormula = "\\text{Ionization: } \\alpha > \\beta > \\gamma   \\quad | \\quad   \\text{Penetration: } \\gamma > \\beta > \\alpha   \\quad | \\quad   r_B = \\frac{mv}{qB}",
            examTip =
              "Opposite directions, huge size difference! In magnetic field `B` into the page (`×`), **positive `α` bends slightly UP** (Fleming LHR), **light negative `β⁻` bends sharply DOWN**, and **neutral `γ` shoots dead STRAIGHT**!",
            mechanismWhyHow =
              "Why does α ionize 10,000× denser than γ yet stop in one sheet of paper? Because α moves relatively slowly with a +2 charge and large mass, colliding intensely with gas atoms and dumping ALL kinetic energy within millimetres!",
            examIntelligence =
              "Every single JAMB & WAEC paper checks penetration rankings, E/B-field deflection arrows, cloud chamber track identification, or matching an unknown source behind paper/Al/Pb absorbers!",
            recap =
              "α = ⁴₂He (+2, stops at paper, max ionization, small bend). β⁻ = ⁰₋₁e (−1, stops at 5 mm Al, large opposite bend). γ = EM photon (0 charge, needs thick lead, undeflected).",
            keyDistinctions =
              listOf(
                "Beta electron (⁰₋₁e) originates INSIDE the nucleus when a neutron turns into a proton + electron — NOT from outer orbital shells!",
                "Alpha is a massive +2 particle (small radius r = mv/qB? Careful: α mass is ~7300× electron mass so r_α >> r_β, hence α curves MUCH LESS sharply than light β⁻!).",
                "Gamma rays are uncharged high-energy photons like ultra-short X-rays, differing in origin (nuclear vs atomic/bremsstrahlung).",
              ),
            examTestAngles =
              listOf(
                "Deduce which radiations are present when counts drop from 500 → 300 (paper) → 120 (5 mm Al) → 20 (thick Pb, background!).",
                "Predict E-field or B-field trajectory sketches for α, β⁻, β⁺ (positron), and γ beams.",
                "Match detector (GM tube, Cloud Chamber, Electroscope) to its operating principle and track shape.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A GM counter facing an unknown mixed radioactive source reads 620 counts/min uncovered, 620 counts/min with a thin sheet of paper inserted, 180 counts/min with a 5 mm Aluminium plate inserted, and 25 counts/min (equal to background) with a thick Lead block. Which radiations does the source emit?",
                  options = listOf(
                    "Alpha (α) and Gamma (γ) only",
                    "Beta (β) and Gamma (γ) only",
                    "Alpha (α), Beta (β), and Gamma (γ)",
                    "Alpha (α) only",
                  ),
                  correctIndex = 1,
                  hint = "Did the sheet of paper drop the count at all? Which ray stopped at 5 mm Al, and which penetrated Al to be stopped by Lead?",
                  explanation = "Thin paper caused ZERO drop (620 → 620), proving α is ABSENT. Adding 5 mm Aluminium dropped the net count sharply (620 → 180), proving β is PRESENT. The remaining 180 above background (25) needed thick Lead to block, proving γ is also PRESENT.",
                  optionExplanations =
                    listOf(
                      "Incorrect — if α were present, thin paper would have immediately reduced the 620 counts/min reading.",
                      "Correct — zero paper drop rules out α; 5 mm Al stops β (620→180); thick Lead removes penetrating γ down to 25 cpm background.",
                      "Incorrect — α cannot pass through paper, yet 620 cpm passed unchanged.",
                      "Incorrect — α alone would drop straight to background (25 cpm) behind paper.",
                    ),
                ),
                MicroDrill(
                  prompt = "A narrow mixed beam of α, β⁻, and γ rays enters a uniform horizontal electric field pointing downward from the top positive (+) plate to the bottom negative (−) plate. How do the three rays separate?",
                  options = listOf(
                    "α curves strongly toward the top (+); β⁻ curves slightly toward the bottom (−); γ goes straight",
                    "α curves slightly toward the bottom (−); β⁻ curves sharply toward the top (+); γ travels straight",
                    "All three rays curve toward the negative (−) plate at different radii",
                    "α and β⁻ both curve toward the positive (+) plate because both carry kinetic energy",
                  ),
                  correctIndex = 1,
                  hint = "Opposite charges attract! Positive α moves toward − plate; light negative β⁻ pulls strongly toward + plate!",
                  explanation = "Positively charged α (+2) accelerates gently toward the negative bottom plate (large mass = small curvature). Light negative β⁻ (−1) accelerates sharply upward toward the positive top plate. Uncharged γ experiences zero electric force and travels straight.",
                  optionExplanations =
                    listOf(
                      "Incorrect — reverses charge signs (α is positive, β⁻ is negative) and swaps curvature magnitudes.",
                      "Correct — +α bends slightly toward −, light −β⁻ bends sharply toward +, and neutral γ stays undeflected.",
                      "Incorrect — negative β⁻ is attracted toward the positive plate, not the negative plate.",
                      "Incorrect — electric force F = qE pushes + and − charges in opposite directions.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Balancing Nuclear Equations, Decay Chains & Artificial Transmutation",
            explanation =
              "In EVERY nuclear reaction or spontaneous decay, two strict conservation laws hold across the arrow `→`:\n" +
                "1. **Conservation of Nucleon/Mass Number (`A`)**: `Σ A_left = Σ A_right` (top numbers match!).\n" +
                "2. **Conservation of Charge / Atomic Number (`Z`)**: `Σ Z_left = Σ Z_right` (bottom numbers match!).\n\n" +
                "**The 4 Fundamental Decay & Reaction Rules**:\n" +
                "• **Alpha (`α = ⁴₂He`) Decay**: `^A_Z X → ^{A−4}_{Z−2} Y + ⁴₂He` (`A` drops by **4**, `Z` drops by **2**).\n" +
                "• **Beta-Minus (`β⁻ = ⁰₋₁e`) Decay**: `n → p + ⁰₋₁e + ν̄` ⇒ `^A_Z X → ^A_{Z+1} Y + ⁰₋₁e` (`A` unchanged, `Z` **INCREASES by +1**!).\n" +
                "• **Gamma (`γ = ⁰₀γ`) Emission**: `^A_Z X* → ^A_Z X + γ` (nucleus relaxes from excited nuclear level; **both `A` and `Z` stay unchanged**).\n" +
                "• **Positron (`β⁺ = ⁰₊₁e`) / Neutron (`¹₀n`) / Proton (`¹₁H`) Bombardment**: Artificial transmutation! E.g. Rutherford (1919): `¹⁴₇N + ⁴₂He → ¹⁷₈O + ¹₁H`, or Chadwick neutron discovery: `⁹₄Be + ⁴₂He → ¹²₆C + ¹₀n`.\n\n" +
                "**Multi-Step Chain Shortcut (`²³⁸₉₂U → ²⁰⁶₈₂Pb + x(⁴₂He) + y(⁰₋₁e)`)**:\n" +
                "• Step 1: ONLY `α` changes mass `A`! So `4x = A_parent − A_daughter = 238 − 206 = 32` ⇒ **`x = 8` alpha particles**.\n" +
                "• Step 2: Balance charge `Z`: `92 = 82 + 2(8) − 1(y)` ⇒ `92 = 98 − y` ⇒ **`y = 6` beta-minus particles**!",
            keyFormula = "^A_Z X \\xrightarrow{x\\alpha,\\; y\\beta^-} \\;^{A-4x}_{Z-2x+y}Y + x\\,^4_2\\text{He} + y\\,^0_{-1}\\text{e}",
            examTip =
              "Notice `1 α + 2 β⁻` always lowers mass by 4 while restoring the exact SAME atomic number `Z` (`²³⁸₉₂U → ²³⁴₉₂U` — an isotope of the original element!). Always solve **`x` (alphas) from top `ΔA ÷ 4` FIRST**, then solve **`y` (betas) from bottom `Z`**!",
            mechanismWhyHow =
              "How can a nucleus shoot out a negative electron (β⁻) if no electrons live inside it? Via the Weak Nuclear Force: one neutron transforms into a proton (staying inside, raising Z by +1) + a fast electron (⁰₋₁e) + an antineutrino ejected at near light speed!",
            examIntelligence =
              "Guaranteed JAMB/WAEC marks: balancing multi-emission decay chains (`x α + y β⁻`), identifying bombarding neutron/alpha/proton products, and proving `1 α + 2 β⁻` produces an isotope of the parent.",
            recap =
              "Always balance top (A) and bottom (Z) totals across every nuclear arrow. Solve alphas x = ΔA/4 first, then betas y from Z conservation; γ leaves A and Z unchanged.",
            keyDistinctions =
              listOf(
                "β⁻ emission INCREASES Z by +1 (n → p + e⁻), whereas β⁺ (positron ⁰₊₁e) emission DECREASES Z by −1 (p → n + e⁺).",
                "Gamma ray emission changes energy state ONLY — never elemental identity Z or mass A.",
                "Free neutron symbol is ¹₀n (A=1, Z=0); Proton/Hydrogen is ¹₁H; Alpha is ⁴₂He.",
              ),
            examTestAngles =
              listOf(
                "Calculate numbers x and y of α and β⁻ particles emitted across a parent→daughter decay chain (e.g. ²³²₉₀Th → ²⁰⁸₈₂Pb).",
                "Identify missing particle X in an artificial bombardment equation such as ²⁷₁₃Al + ¹₀n → ²⁴₁₁Na + X (here ⁴₂He!).",
                "Spot which decay sequence transforms an element back into its own isotope (always 1 α paired with 2 β⁻).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Thorium-232 (²³²₉₀Th) undergoes a radioactive decay series ending at stable Lead-208 (²⁰⁸₈₂Pb). How many alpha (α) and beta-minus (β⁻) particles are emitted?",
                  options = listOf(
                    "6 α and 4 β⁻ particles",
                    "4 α and 6 β⁻ particles",
                    "6 α and 2 β⁻ particles",
                    "8 α and 4 β⁻ particles",
                  ),
                  correctIndex = 0,
                  hint = "Find alpha count x from ΔA = 232 − 208 first, then balance bottom charges 90 = 82 + 2x − y!",
                  explanation = "Mass drop ΔA = 232 − 208 = 24 ⇒ x = 24 / 4 = 6 α particles. Charge balance: 90 = 82 + 2(6) − y = 94 − y ⇒ y = 4 β⁻ particles.",
                  optionExplanations =
                    listOf(
                      "Correct — 6 α removes 24 nucleons (232→208) and drops Z to 78, so 4 β⁻ lift Z from 78 back to 82.",
                      "Incorrect — swaps the alpha and beta counts.",
                      "Incorrect — 6 α + 2 β⁻ would end at Z = 90 − 12 + 2 = 80 (Hg), not Lead (Z = 82).",
                      "Incorrect — 8 α would drop mass by 32 down to A = 200 rather than 208.",
                    ),
                ),
                MicroDrill(
                  prompt = "Identify the unknown product particle X in the artificial nuclear transmutation:  ²⁷₁₃Al + ¹₀n → ²⁴₁₁Na + X",
                  options = listOf(
                    "Proton (¹₁H)",
                    "Neutron (¹₀n)",
                    "Alpha particle (⁴₂He)",
                    "Beta-minus particle (⁰₋₁e)",
                  ),
                  correctIndex = 2,
                  hint = "Sum A on left (27+1=28) and Z on left (13+0=13), then subtract ²⁴₁₁Na!",
                  explanation = "Left totals: A = 27 + 1 = 28; Z = 13 + 0 = 13. Right already has A = 24 and Z = 11. Therefore X needs A = 28 − 24 = 4 and Z = 13 − 11 = 2, which is an Alpha particle (⁴₂He).",
                  optionExplanations =
                    listOf(
                      "Incorrect — ¹₁H gives A_right = 25 and Z_right = 12, violating both conservation laws.",
                      "Incorrect — ¹₀n gives A_right = 25 and Z_right = 11.",
                      "Correct — ⁴₂He completes 24+4 = 28 nucleons and 11+2 = 13 protons cleanly!",
                      "Incorrect — ⁰₋₁e leaves A = 24 ≠ 28 and Z = 10 ≠ 13.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Half-Life (T_½), Decay Constant (λ), Activity & Background Subtraction",
            explanation =
              "Radioactive decay of any single nucleus is strictly **spontaneous and random** (impossible to predict when one nucleus decays, completely unaffected by heat, pressure, electric fields, or chemical bonding). Yet for billions of nuclei, **Rate of decay (Activity `A`)** is strictly proportional to undecayed atoms **`N`** remaining:\n" +
                "  **`A = −dN/dt = λ N`**   (`SI Unit`: **1 Becquerel [Bq] = 1 decay/s**; `1 Curie ≈ 3.7 × 10¹⁰ Bq`).\n" +
                "Integrating gives the exponential law and the discrete **Half-Life (`T_½`)** formula:\n" +
                "  **`N = N₀ e^(−λt)`**   |   **`N = N₀ (1/2)^n`**   (where **`n = t / T_½`**)   |   **`T_½ = (ln 2) / λ ≈ 0.693 / λ`**.\n\n" +
                "**Three Critical Exam Traps**:\n" +
                "1. **Remaining vs Decayed**: Fraction **remaining** = `(1/2)^n`; fraction **decayed** = **`1 − (1/2)^n`**!\n" +
                "2. **Logarithmic Linearization**: Taking logs gives `ln A = ln A₀ − λ t` (straight-line graph of **`ln A vs t`** has slope **`−λ`**).\n" +
                "3. **Background Count Rate (`B`) Protocol**: If a GM counter reads total count `R_total` in a room with background `B`:\n" +
                "   • **Step A**: Subtract background FIRST: **`R_sample(0) = R_total(0) − B`**.\n" +
                "   • **Step B**: Decay ONLY the net sample activity: **`R_sample(t) = R_sample(0) × (1/2)^n`**.\n" +
                "   • **Step C**: Add background `B` BACK at the end if asked for the new **GM meter reading**: **`R_meter(t) = R_sample(t) + B`**!",
            keyFormula = "N = N_0 \\left(\\frac{1}{2}\\right)^{t/T_{1/2}} = N_0 e^{-\\lambda t}   |   \\lambda = \\frac{0.693}{T_{1/2}}   |   R_{\\text{net}} = R_{\\text{GM}} - R_{\\text{bg}}",
            examTip =
              "NEVER halve the room's background noise! Background `B` stays constant forever (`cosmic rays`), so subtract `B` at the start before halving, and add `B` back at the finish when predicting what the GM ratemeter displays!",
            mechanismWhyHow =
              "Why can boiling a Uranium rod at 2,000 °C or dissolving it in concentrated acid never alter its half-life? Because chemical heat (~0.1 eV) only shakes outer electrons, whereas nuclear stability barriers live 10,000× deeper inside the shielded core (~MeV scale)!",
            examIntelligence =
              "Topic 16's #1 numerical topic! Watch for exact integer half-life powers (`1/2, 1/4, 1/8, 1/16, 1/32, 1/64`), background-corrected GM rates, `λ = 0.693 / T_½` in `s⁻¹`, and reading `T_½` off a decay curve.",
            recap =
              "A = λN; T_½ = 0.693/λ. Remaining = N₀(1/2)ⁿ; Decayed = N₀ − N. Subtract ambient background BEFORE halving sample counts and add background back for GM meter totals.",
            keyDistinctions =
              listOf(
                "Mass/Count REMAINING ((1/2)^n) vs Mass/Count DECAYED (1 − (1/2)^n).",
                "Large decay constant λ corresponds to a SHORT half-life T_½ (intense rapid decay) and steep initial drop.",
                "Constant background radiation B must NEVER be halved alongside the sample activity.",
              ),
            examTestAngles =
              listOf(
                "Given remaining fraction (e.g. drops to 1/16 or 12.5% or decays by 7/8 in t minutes), deduce n then find T_½ = t/n.",
                "Subtract background count rate (e.g. 20 or 30 counts/min) before finding T_½ or predicting GM reading after 3 half-lives.",
                "Convert half-life in minutes/days into seconds to compute decay constant λ = 0.693 / T_½ in s⁻¹.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A GM counter measures 420 counts/min near a fresh isotope in a room whose steady background count rate is 20 counts/min. If the isotope's half-life is 10 hours, what will the GM counter read after 30 hours?",
                  options = listOf(
                    "52.5 counts/min",
                    "70 counts/min",
                    "50 counts/min",
                    "150 counts/min",
                  ),
                  correctIndex = 1,
                  hint = "Net sample at t=0 is 420 − 20 = 400 cpm. Halve 400 cpm across 30/10 = 3 half-lives, then add 20 back!",
                  explanation = "Net initial sample rate = 420 − 20 = 400 cpm. After n = 30/10 = 3 half-lives, net sample drops to 400 × (1/2)³ = 50 cpm. Adding constant background back gives GM meter reading = 50 + 20 = 70 counts/min.",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides raw 420 by 8 directly, wrongly halving the constant background radiation.",
                      "Correct — (420 − 20)/8 + 20 = 50 + 20 = 70 counts/min.",
                      "Incorrect — calculates net sample rate (50 cpm) but forgets to add the 20 cpm room background back.",
                      "Incorrect — halves the net sample only once across 30 hours instead of three times.",
                    ),
                ),
                MicroDrill(
                  prompt = "A radioactive nuclide has decay constant λ = 2.31 × 10⁻³ s⁻¹. Taking ln 2 ≈ 0.693, what is its half-life T_½, and what fraction of an original sample HAS DECAYED after 3 half-lives?",
                  options = listOf(
                    "T_½ = 300 s; fraction decayed = 1/8",
                    "T_½ = 300 s; fraction decayed = 7/8",
                    "T_½ = 333 s; fraction decayed = 7/8",
                    "T_½ = 160 s; fraction decayed = 3/4",
                  ),
                  correctIndex = 1,
                  hint = "T_½ = 0.693 / λ; fraction decayed = 1 − fraction remaining!",
                  explanation = "T_½ = 0.693 / (2.31 × 10⁻³) = 300 s (5 minutes). After 3 half-lives, (1/2)³ = 1/8 remains undecayed, so 1 − 1/8 = 7/8 has decayed.",
                  optionExplanations =
                    listOf(
                      "Incorrect — gives remaining fraction (1/8) rather than decayed fraction (7/8).",
                      "Correct — 0.693 / 0.00231 = 300 s and 1 − (1/2)³ = 7/8 decayed.",
                      "Incorrect — divides 1 instead of 0.693 by λ.",
                      "Incorrect — multiplies 0.693 × λ wrongly.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Mass Defect, Einstein's ΔE = Δmc² & Nuclear Binding Energy Curve",
            explanation =
              "**Where Does Nuclear Energy Come From?** Weigh two free protons and two free neutrons separately, then weigh one assembled Helium-4 nucleus (`⁴₂He`): the assembled nucleus weighs **LESS** than its individual parts! That missing mass is **Mass Defect (`Δm`)**:\n" +
                "  **`Δm = [Z m_p + (A − Z) m_n] − M_nucleus`**.\n" +
                "By Einstein's **Mass–Energy Equivalence**, missing mass converts directly into **Nuclear Binding Energy** (`c = 3.00 × 10⁸ m/s`):\n" +
                "  **`ΔE = Δm c²`**   (`Joules` when `Δm` in `kg`)   |   **`1 u = 1.6605 × 10⁻²⁷ kg ≡ 931.5 MeV`**   (`1 MeV = 1.60 × 10⁻¹³ J`).\n\n" +
                "**What Is Binding Energy & Why Does `BE / A` Matter?**\n" +
                "• **Binding Energy (`BE`)** is the work required to tear a nucleus completely apart into free separated nucleons (`higher BE/A = tighter, MORE stable nucleus`).\n" +
                "• Plotting **Binding Energy per Nucleon (`BE / A`)** vs Mass Number `A` peaks broadly near **Iron-56 (`⁵⁶Fe` at ~`8.8 MeV/nucleon`)**:\n" +
                "  – **Very light nuclei (`²H, ³H`)** lie low on the left slope ⇒ **Fusing** them climbs UP to `⁴He` (~7.1 MeV/nucleon), releasing huge energy!\n" +
                "  – **Very heavy nuclei (`²³⁵U, ²³⁹Pu`)** sag on the right slope (~7.6 MeV/nucleon) ⇒ **Splitting** them climbs UP to medium fragments (~8.5 MeV/nucleon), releasing ~`200 MeV` per fission!",
            keyFormula = "\\Delta E = \\Delta m\\,c^2   |   1\\text{ u} \\equiv 931.5\\text{ MeV}   |   \\text{Stability} \\propto \\frac{\\text{Binding Energy}}{A}",
            examTip =
              "Energy is released whenever products become **MORE tightly bound** (higher `BE/A`) and have **LESS total rest mass** than reactants (`Σ m_reactants > Σ m_products`, positive `Δm = m_reactants − m_products`)!",
            mechanismWhyHow =
              "How does a tiny 1 gram mass disappearance power an entire Nigerian city for days? Because c² = (3 × 10⁸)² = 9 × 10¹⁶ J/kg! Even 0.001 kg (1 g) yields 9 × 10¹³ J — equivalent to burning ~3,000 tonnes of coal!",
            examIntelligence =
              "JAMB & WAEC test `ΔE = Δmc²` directly in Joules (`c² = 9 × 10¹⁶`), `u → MeV` (`× 931.5` or `931`), and comparing `BE/A` (stability!) rather than total `BE` when ranking nuclei.",
            recap =
              "Mass defect Δm = Σm_parts − M_nucleus converts via ΔE = Δmc² (1 u ≈ 931.5 MeV). High BE/A (peaking at Iron-56) means greater stability; both fusion (left) and fission (right) move UP the curve.",
            keyDistinctions =
              listOf(
                "Total Binding Energy (largest for heavy U-238 simply due to 238 nucleons) vs Binding Energy PER Nucleon BE/A (peaks at Fe-56 — true measure of nuclear stability!).",
                "Exothermic nuclear reaction requires total product mass < total reactant mass (positive mass defect Δm lost as kinetic energy + γ photons).",
                "Converting eV → Joules (× 1.60×10⁻¹⁹) vs MeV → Joules (× 1.60×10⁻¹³).",
              ),
            examTestAngles =
              listOf(
                "Calculate ΔE = Δmc² in Joules given Δm in kg (or grams: divide by 1000 first!).",
                "Compute mass defect Δm in u from given proton, neutron, and nuclear masses, then convert to MeV.",
                "Identify why Iron-56 sits at the peak of the BE/A stability curve while U-235 fissions and Deuterium fuses.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "During a controlled nuclear reaction, total rest mass of the products is 0.0040 kg LESS than total rest mass of the reactants. How much energy is liberated (c = 3.0 × 10⁸ m/s)?",
                  options = listOf(
                    "1.2 × 10⁶ J",
                    "3.6 × 10¹⁴ J",
                    "3.6 × 10¹⁷ J",
                    "9.0 × 10¹³ J",
                  ),
                  correctIndex = 1,
                  hint = "Square c carefully first: (3.0 × 10⁸)² = 9.0 × 10¹⁶!",
                  explanation = "ΔE = Δm c² = 0.0040 × (3.0 × 10⁸)² = 4.0 × 10⁻³ × 9.0 × 10¹⁶ = 3.6 × 10¹⁴ J.",
                  optionExplanations =
                    listOf(
                      "Incorrect — forgets to square speed of light c in Δmc².",
                      "Correct — (4.0 × 10⁻³ kg) × (9.0 × 10¹⁶ m²/s²) = 3.6 × 10¹⁴ J.",
                      "Incorrect — shifts decimal power by 10³ too high.",
                      "Incorrect — computes energy for 0.001 kg instead of 0.004 kg.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which statement correctly links nuclear stability to the Binding Energy per Nucleon (BE / A) curve?",
                  options = listOf(
                    "Uranium-238 has the highest BE / A and is therefore the most stable nucleus",
                    "Medium nuclei around Iron-56 have the highest BE / A (~8.8 MeV/nucleon), so both fusing very light nuclei and splitting very heavy nuclei release energy",
                    "Total binding energy alone decides whether two nuclei fuse",
                    "Hydrogen-1 has a higher BE / A than Helium-4",
                  ),
                  correctIndex = 1,
                  hint = "Reactions release energy when moving UPWARD onto a higher BE / A stability plateau!",
                  explanation = "BE / A rises sharply from light nuclei to Helium-4, peaks around Iron-56 (~8.8 MeV/nucleon), then slopes downward to Uranium. Climbing upward from either end toward the Iron-56 peak releases binding energy.",
                  optionExplanations =
                    listOf(
                      "Incorrect — U-238 has large TOTAL BE (~1800 MeV) but lower BE/A (~7.6 MeV), making it fissile and radioactive.",
                      "Correct — peak BE/A near ⁵⁶Fe explains why both fusion of light H and fission of heavy U are exothermic.",
                      "Incorrect — stability per nucleon (BE/A), not raw nucleon count total BE, determines exothermic direction.",
                      "Incorrect — free ¹H has zero binding energy (0 MeV) compared to strongly bound ⁴He (~7.1 MeV/nucleon).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Nuclear Fission, Thermal Power Reactors & Thermonuclear Fusion",
            explanation =
              "**Controlled vs Uncontrolled Nuclear Fission**: When a slow **thermal neutron** (`¹₀n`) enters **Uranium-235 (`²³⁵₉₂U`)**, the nucleus elongates and splits into two lighter daughter nuclei + **2–3 fast neutrons + ~`200 MeV` energy**:\n" +
                "  `²³⁵₉₂U + ¹₀n → ¹⁴¹₅₆Ba + ⁹²₃₆Kr + 3 ¹₀n + Energy`.\n" +
                "If released neutrons trigger further fissions, a **Self-Sustaining Chain Reaction** occurs (requiring sample mass ≥ **Critical Mass** so neutrons don't escape out the surface before hitting another U-235 nucleus!).\n\n" +
                "**Inside a Nuclear Power Reactor (Controlled Fission)**:\n" +
                "1. **Fuel Rods**: Enriched `²³⁵₉₂U` or `²³⁹₉₄Pu` pellets.\n" +
                "2. **Moderator (Graphite or Heavy Water `D₂O`)**: Collides elastically with fast neutrons to **SLOW them down** into thermal neutrons (which U-235 captures 100× more efficiently!).\n" +
                "3. **Control Rods (Boron or Cadmium steel)**: Strong neutron **ABSORBERS**. Lowering them deeper soaks up extra neutrons to slow or scram (halt) the reactor; raising them boosts power.\n" +
                "4. **Coolant (`H₂O`, `CO₂`, or liquid `Na`)**: Carries core heat to steam turbines → electric generators.\n" +
                "5. **Biological Shield**: Thick reinforced concrete + steel/lead absorbing escaping neutrons and γ rays.\n\n" +
                "**Thermonuclear Fusion (Solar & Hydrogen Power)**: Joins two light positively charged nuclei, e.g. Deuterium + Tritium (`²₁H + ³₁H → ⁴₂He + ¹₀n + 17.6 MeV`). Requires **ultra-high plasma temperatures (`~10⁷–10⁸ K`)** and high confinement density so colliding nuclei overcome mutual **electrostatic repulsion** and touch within Strong Nuclear range (`~10⁻¹⁵ m`)!",
            keyFormula = "^{235}_{92}\\text{U} + \\,^1_0\\text{n} \\rightarrow \\;^{141}_{56}\\text{Ba} + \\,^{92}_{36}\\text{Kr} + 3\\,^1_0\\text{n}   \\quad | \\quad   ^2_1\\text{H} + \\,^3_1\\text{H} \\rightarrow \\,^4_2\\text{He} + \\,^1_0\\text{n}",
            examTip =
              "Memorize the strict reactor pair: **Moderator = SLOWS neutrons down** (`Graphite / Heavy Water`); **Control Rods = ABSORB neutrons** (`Boron / Cadmium`)! And for Fusion, remember it outputs **more energy per kg**, produces **little long-lived radioactive waste**, and fuels **stars/the Sun**!",
            mechanismWhyHow =
              "Why is a critical mass needed for a chain reaction? Small lumps have a huge surface-area-to-volume ratio, letting neutrons leak harmlessly out the edge before hitting another Uranium nucleus; above critical mass, >1 neutron per fission stays trapped inside to hit another core!",
            examIntelligence =
              "Frequently asked in JAMB/WAEC Paper 2: role of moderator vs control rods, why D–T fusion needs extreme temperatures (~10⁸ K), comparing fission vs fusion advantages, and calculating neutrons produced (`3` or `2`).",
            recap =
              "U-235 fission splits heavy nuclei above critical mass. Reactors use Graphite/D₂O Moderator to slow neutrons and Boron/Cadmium Control Rods to absorb excess neutrons. Solar Fusion joins H isotopes at ~10⁸ K.",
            keyDistinctions =
              listOf(
                "Moderator (Graphite / D₂O — slows fast neutrons WITHOUT absorbing them) vs Control Rods (Boron / Cadmium — absorbs neutrons to control chain rate).",
                "Fission (starts easily at room temperature with slow neutrons, creates radioactive daughter waste) vs Fusion (needs >10⁷ K plasma, cleaner waste, higher energy per kg).",
                "Critical mass (minimum mass sustaining 1:1 chain reaction) depends on density and shape (sphere has smallest surface leakage).",
              ),
            examTestAngles =
              listOf(
                "Identify correct materials and roles of Moderator, Control Rods, Coolant, and Biological Shield in a nuclear reactor.",
                "Explain why extreme temperature/pressure (~10⁷–10⁸ K) is essential for nuclear fusion on Earth or in the Sun.",
                "Find the number of released neutrons `k` in an incomplete U-235 fission equation.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "During routine operation of a U-235 thermal nuclear power reactor, sensor alarms show chain reaction power rising too fast. Which reactor component should operators insert DEEPER into the core, and which material slows fast neutrons cleanly?",
                  options = listOf(
                    "Insert Graphite moderator deeper; Cadmium slows neutrons",
                    "Insert Boron/Cadmium control rods deeper to absorb excess neutrons; Graphite or heavy water acts as moderator",
                    "Drain all heavy water to accelerate neutrons",
                    "Raise Boron rods completely out of the core to absorb more neutrons",
                  ),
                  correctIndex = 1,
                  hint = "Control = Neutron absorber (Boron/Cadmium); Moderator = Neutron speed-reducer (Graphite/Heavy water)!",
                  explanation = "Boron and Cadmium have huge neutron-capture cross-sections: pushing control rods deeper absorbs excess free neutrons and throttles power down safely. Graphite or heavy water (D₂O) serves as the moderator slowing fast neutrons to thermal energies.",
                  optionExplanations =
                    listOf(
                      "Incorrect — swaps the materials and functions of moderator and control rods.",
                      "Correct — Boron/Cadmium control rods absorb excess neutrons to lower power, while Graphite/D₂O moderates neutron speeds.",
                      "Incorrect — draining moderator/coolant removes heat transfer and thermalization risks meltdown.",
                      "Incorrect — pulling Boron rods OUT increases free neutrons and spikes reactor power even higher!",
                    ),
                ),
                MicroDrill(
                  prompt = "Why is sustained controlled nuclear FUSION of Deuterium and Tritium far more technically demanding to achieve inside Earth laboratories than U-235 nuclear FISSION?",
                  options = listOf(
                    "Fusion emits zero neutrons and requires heavy lead moderators",
                    "Positively charged hydrogen nuclei strongly repel electrostatically, requiring temperatures exceeding 10⁷ K and magnetic/inertial plasma confinement so nuclei approach within 10⁻¹⁵ m",
                    "Deuterium only undergoes fission below absolute zero",
                    "Fusion releases less energy per kilogram than Uranium fission",
                  ),
                  correctIndex = 1,
                  hint = "U-235 reacts with neutral neutrons (no Coulomb barrier!), whereas D⁺ and T⁺ are both positively charged!",
                  explanation = "Neutral neutrons slip effortlessly into U-235 at room temperature. In contrast, both Deuterium (²H⁺) and Tritium (³H⁺) carry +1 charge and repel via Coulomb's law; plasma temperatures >10⁷–10⁸ K give sufficient kinetic speed to tunnel within Strong Force range.",
                  optionExplanations =
                    listOf(
                      "Incorrect — D–T fusion actually emits a fast 14.1 MeV neutron and uses no graphite moderator.",
                      "Correct — overcoming +1/+1 electrostatic repulsion demands extreme >10⁷ K temperatures and plasma confinement.",
                      "Incorrect — fusion requires extreme heat, never sub-zero temperatures, and light H does not fission.",
                      "Incorrect — fusion delivers ~4× more energy per kilogram than fission.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Peaceful Uses of Radioisotopes & Ionizing Radiation Safety (ALARA)",
            explanation =
              "**Everyday Peaceful Radioisotopes** (*Match emitter type + half-life to the job!*):\n" +
                "1. **Medicine & Oncology**:\n" +
                "   – **Cobalt-60 (`⁶⁰Co`, `T_½ = 5.3 yr`)**: High-energy `γ` beam kills deep cancerous tumours precisely (radiotherapy) & sterilizes sealed syringes.\n" +
                "   – **Technetium-99m (`⁹⁹ᵐTc`, `T_½ = 6 h`)**: Pure `γ` medical organ tracer — short half-life clears rapidly so patient dose stays minimal!\n" +
                "   – **Iodine-131 (`¹³¹I`, `T_½ = 8 days`)**: Concentrates in the thyroid gland (`β + γ`) to diagnose/treat goitre & thyroid cancer.\n" +
                "2. **Archaeology & Geology**:\n" +
                "   – **Carbon-14 (`¹⁴C`, `T_½ = 5,730 yr`)**: Dates formerly living wood/bone/charcoal up to `~50,000 yr`. **Uranium-238 (`T_½ = 4.5 × 10⁹ yr`)** dates ancient igneous rocks & Earth's age.\n" +
                "3. **Industry, Engineering & Agriculture**:\n" +
                "   – **Beta (`β⁻`) Thickness Gauges (`⁹⁰Sr`)**: Monitors uniform sheet metal, paper, or plastic thickness (α won't penetrate metal; γ passes unchanged!).\n" +
                "   – **Sodium-24 (`²⁴Na`, `T_½ = 15 h`)**: Gamma water-tracer locating leaks in buried underground pipes. **Americium-241 (`α`)**: Household ionization smoke detectors.\n\n" +
                "**Radiation Hazards & ALARA Safety Rules**: Ionizing radiation damages cellular DNA, causing burns, cataracts, leukaemia, or genetic mutations. Protect handlers by:\n" +
                "• **Time** (minimize exposure duration), **Distance** (`inverse-square I ∝ 1/r²`; ALWAYS handle sources with long forceps/tongs, never bare fingers!), **Shielding** (lined lead boxes/aprons), **Personal Film Badge Dosimeters** (tracking cumulative exposure), and strict zero eating/smoking near open sources.",
            keyFormula = "I \\propto \\frac{1}{d^2}   |   \\text{Tracer Rule: } \\gamma\\text{-emitter + short } T_{1/2}   |   \\text{Sheet Gauge: } \\beta^-",
            examTip =
              "Notice WHY **alpha (`α`) must NEVER be used as an internal medical tracer** (massive ionization destroys organs inside the body!) and why **gamma (`γ`) fails as a thin-paper thickness gauge** (too penetrating; `β⁻` responds sensitively to sheet thickness changes)!",
            mechanismWhyHow =
              "Why is Cobalt-60 preferred for deep tumour radiotherapy whereas Technetium-99m is preferred for live kidney/heart diagnostic scanning? Radiotherapy needs intense external beams with years of source shelf-life (5.3 yr Co-60); internal imaging needs quick safe decay out of the patient's body within a day (6 h Tc-99m, pure γ, zero α/β internal burn)!",
            examIntelligence =
              "WAEC & JAMB love pairing isotope properties to applications (e.g. 'Which isotope property makes it ideal for medical imaging? Short half-life + γ emission') and testing safe laboratory handling protocols.",
            recap =
              "Medical imaging: short T_½ pure γ (Tc-99m). Tumour therapy: Co-60 γ. Archaeology: C-14 (5,730 yr). Rocks: U-238. Metal/paper thickness: β⁻ gauge. Safety: forceps (distance), short time, lead box, film badge.",
            keyDistinctions =
              listOf(
                "Internal diagnostic tracer (short T_½ hours, low-ionizing γ only) vs External tumour radiotherapy (Co-60 γ beam) vs Archaeological carbon dating (C-14, 5,730 yr).",
                "Thin metal/paper thickness control uses Beta (partially absorbed proportionately), NOT Alpha (totally blocked) or Gamma (barely absorbed).",
                "Film badge dosimeter monitors cumulative dose silently AFTER exposure, whereas a GM tube warns instantaneously in real time.",
              ),
            examTestAngles =
              listOf(
                "Select the best isotope (radiation type + half-life) for medical thyroid/organ tracing, pipeline leak detection, or plastic sheet thickness gauging.",
                "Explain why Carbon-14 cannot date dinosaur fossils or billion-year-old granite rocks (too short T_½ = 5,730 yr; zero living carbon in rock).",
                "State three personal laboratory precautions when handling radioactive sources (lead apron/container, long forceps, film badge, minimal time).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A nuclear medicine specialist needs an injectable radioisotope tracer to image a patient's kidney flow safely using an external gamma camera. Which combination of radiation type and half-life is ideal?",
                  options = listOf(
                    "Alpha emitter with half-life 4.5 × 10⁹ years",
                    "Pure gamma emitter with short half-life (~6 hours)",
                    "Alpha + Beta emitter with half-life 5,730 years",
                    "Beta-only emitter with half-life 50 years",
                  ),
                  correctIndex = 1,
                  hint = "It must escape the body cleanly to reach the external camera without heavily ionizing organs or lingering for weeks!",
                  explanation = "Pure gamma rays penetrate out of body tissues cleanly to the detector while causing minimal internal ionization damage, and a ~6-hour half-life ensures the patient's radioactivity decays away safely within 1–2 days.",
                  optionExplanations =
                    listOf(
                      "Incorrect — α causes devastating internal cell damage and cannot escape tissues to reach an external camera.",
                      "Correct — pure γ penetrates cleanly to the scanner and a short ~6 h half-life minimizes prolonged patient dose.",
                      "Incorrect — internal α/β destroys tissue and a 5,730 yr half-life keeps the patient dangerously radioactive for life.",
                      "Incorrect — β electrons mostly stop inside muscle tissue and 50 yr lingers far too long.",
                    ),
                ),
                MicroDrill(
                  prompt = "A Nigerian rolling mill manufactures thin aluminium foil sheets and installs an automated radiation thickness monitor on the conveyor line. Which radiation type should be selected, and what happens to the GM detector count if a foil batch accidentally rolls TOO THICK?",
                  options = listOf(
                    "Alpha radiation; detector count doubles",
                    "Beta (β⁻) radiation; thicker aluminium absorbs more β⁻ particles so GM count drops, signalling rollers to squeeze closer",
                    "Gamma radiation; gamma rays are 100% blocked by 0.2 mm aluminium foil",
                    "Alpha radiation; alpha penetrates 10 mm steel cleanly",
                  ),
                  correctIndex = 1,
                  hint = "Which radiation partially penetrates thin aluminium sheets so small thickness changes vary the transmitted count?",
                  explanation = "Beta (β⁻) particles have intermediate penetrating power matched directly to thin paper/plastic/aluminium foil: thicker foil absorbs more β⁻, dropping the detector count so automatic feedback tightens roller spacing.",
                  optionExplanations =
                    listOf(
                      "Incorrect — α is stopped completely by even ultra-thin paper or foil, giving zero signal.",
                      "Correct — β⁻ transmission varies sensitively with sheet thickness, dropping when foil grows too thick.",
                      "Incorrect — γ blasts almost unhindered through thin aluminium with too little sensitivity.",
                      "Incorrect — α travels only ~5 cm in air and cannot penetrate metal foil.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic16NuclearPractice.workedExamples,
      scenarios = PhysicsTopic16NuclearPractice.scenarios,
      misconceptions = PhysicsTopic16NuclearPractice.misconceptions,
      guidedPractice = PhysicsTopic16NuclearPractice.guidedPractice,
      masteryProject = PhysicsTopic16NuclearPractice.masteryProject,
      cheatSheet = PhysicsTopic16NuclearPractice.cheatSheet,
      labType = PracticalLabType.QUANTUM_NUCLEAR_LAB,
      labBrief =
        "Explore all three Nuclear Physics benches below: (1) Half-Life Exponential Curve & Background Counter, (2) α / β⁻ / γ Magnetic Deflection & Shielding Chamber, and (3) Fission/Fusion Mass-Defect Energy ΔE = Δmc² Simulator!",
      exercises = PhysicsTopic16NuclearPractice.exercises,
    )
}
