package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 12:
 * Electrostatics, Electric Fields & Capacitors.
 * Opens Module 04 (Electrostatics, Capacitors & Current Electricity).
 * Aligned with JAMB UTME (Section 22 Electrostatics & Section 23 Capacitors) and
 * WAEC WASSCE (Section IV: Electric Fields — Electrostatics & Capacitance).
 */
object PhysicsTopic12Electrostatics {

  val lesson: Lesson =
    Lesson(
      id = "phys_12_electrostatics_capacitors",
      moduleId = "phys_mod_4",
      subjectId = "physics",
      title = "Electrostatics, Electric Fields & Capacitors",
      durationMinutes = 42,
      syllabusTag = "JAMB Sec. 22–23 • WAEC Sec. IV Electrostatics, Electric Potential & Capacitors",
      prerequisites = listOf("phys_01_units", "phys_04_newton_equilibrium", "phys_05_work_machines"),
      dependencySummary =
        "Extends vector force superposition (Topic 02), equilibrium balance (Topic 04), and conservative potential work (Topic 05) to Coulomb's inverse-square law, electric fields, electric potential, dielectrics, and capacitor energy storage.",
      learningOutcomes =
        listOf(
          "Explain charging by friction, contact, and electrostatic induction, and interpret gold-leaf electroscope divergence tests conclusively.",
          "Describe charge distribution on hollow/pointed conductors, action of points, lightning conductors, electrostatic shielding, and industrial uses.",
          "Apply Coulomb's law (F = kq₁q₂/r²), sketch electric field patterns, compute field intensity (E = F/q = kQ/r² = V/d), and locate null points.",
          "Calculate electric potential (V = kQ/r), electrostatic work (W = qΔV), electronvolt energy (eV), and explain equipotential surfaces.",
          "Calculate parallel-plate capacitance (C = ε_r ε₀ A / d), analyse dielectric insertion, and distinguish battery-connected vs isolated plate changes.",
          "Reduce series, parallel, and mixed capacitor networks, compute charge sharing, and evaluate stored energy (U = ½CV² = ½QV = Q²/2C).",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 22 (Electrostatics: Charging, Electroscope, Coulomb's Law, Field & Potential) & Sec. 23 (Capacitors, Dielectrics & Energy)",
          waecSection = "WAEC WASSCE Physics Sec. IV (Electric Fields: Coulomb's Law, Field Intensity, Potential, Capacitance, Combinations & Energy)",
          jambObjectives =
            listOf(
              "Explain existence of positive/negative charges, charging by friction, induction, and contact, and identify charge sign using a gold-leaf electroscope.",
              "Describe charge distribution on conductors, action of sharp points, lightning conductors, Faraday's ice-pail experiment, and electrostatic hazards.",
              "Apply Coulomb's law and superposition to point charges, compute electric field intensity E and electric potential V, and identify equipotential surfaces.",
              "Determine parallel-plate capacitance with and without dielectrics (C = ε₀ ε_r A / d) and evaluate series/parallel/mixed networks.",
              "Calculate energy stored in capacitors (½QV = ½CV² = Q²/2C), common potential after charge sharing, and practical uses of capacitors.",
            ),
          waecObjectives =
            listOf(
              "Define Coulomb's law, electric field intensity E, electric potential V, potential difference, equipotential surface, and capacitance C (Farad).",
              "Sketch neat electric field lines around isolated charges, unlike dipoles, equal like charges (with neutral point), and parallel charged plates.",
              "Distinguish vector electric field E (∝ 1/r²) from scalar electric potential V (∝ 1/r), and compare electrostatic vs gravitational fields.",
              "Derive equivalent capacitance for capacitors in series and in parallel, explain dielectric function, and compare battery-connected vs isolated changes.",
            ),
          overlapSummary =
            "Both syllabuses heavily test gold-leaf electroscope tests, action of points / lightning rods, inverse-square Coulomb's law, null point position, E = V/d for parallel plates, W = qV, C = εA/d, opposite series/parallel rules to resistors, and energy U = ½CV².",
          jambSpecificFocus =
            "Rapid ratio scaling (r → 2r ⇒ F/4; plate area/spacing tweaks), connected-vs-isolated capacitor traps, mixed network p.d. division, charge sharing energy loss, and null-point algebra.",
          waecSpecificFocus =
            "Precise definitions of E (force per unit positive test charge), V (work per unit charge from infinity), C (ratio Q/V), neatly drawn field patterns with arrows never crossing, step-by-step induction diagrams (including earthing), and derivations of series/parallel capacitance.",
          waecPracticalFocus =
            "WAEC Paper 2/3 Electrostatics & Capacitor Investigations: gold-leaf electroscope step-by-step induction/earthing precautions (touching cap briefly with finger while inducing rod stays nearby; keep apparatus bone-dry), RC slow-discharge / capacitor charging V–t verification, and Q vs V gradient = C.",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Section 22: Electrostatics & Section 23: Capacitors)",
              "WAEC WASSCE Physics Syllabus (Section IV: Electric Fields & Capacitance)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Electrostatics & Capacitors)",
              "Abbott, A. F. — Ordinary Level Physics & Nelkon, M. — Principles of Physics (Electrostatics)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Electrostatic Induction",
            definition = "Redistribution and charging of an insulated conductor by holding a charged body nearby and momentarily earthing the conductor—giving it a permanent charge of OPPOSITE sign without touching.",
            simpleMeaning = "Charging from a distance via earthing to get the opposite charge.",
            examUsage = "Always remove the earth connection BEFORE withdrawing the inducing charged rod!",
          ),
          VocabularyEntry(
            term = "Gold-Leaf Electroscope",
            definition = "An electrostatic instrument with an insulated metal rod and thin gold leaf that diverges when charged by mutual repulsion of like charges.",
            simpleMeaning = "Static-charge detector whose gold foil leaf lifts open when charged.",
            examUsage = "Only an INCREASE in divergence proves the test body has the SAME sign as the electroscope!",
          ),
          VocabularyEntry(
            term = "Action of Points (Corona Discharge)",
            definition = "Intense concentration of charge at sharp pointed tips creates an electric field strong enough to ionise surrounding air, leaking charge steadily via electric wind.",
            simpleMeaning = "Sharp metal needles spray off static charge into air silently.",
            examUsage = "Governing principle of rooftop lightning rods and Van de Graaff comb collectors.",
          ),
          VocabularyEntry(
            term = "Electric Field Intensity (E)",
            definition = "The electrostatic force experienced per unit positive test charge placed at a point (E = F / q = kQ / r² = V / d), a vector measured in N C⁻¹ or V m⁻¹.",
            simpleMeaning = "How hard a 1 C positive charge gets pushed at that spot.",
            examUsage = "Vector quantity! Equals zero inside any hollow charged conductor and at null points.",
          ),
          VocabularyEntry(
            term = "Electric Potential (V)",
            definition = "The work done per unit positive charge in bringing a small test charge from infinity to that point (V = W / q = kQ / r), a scalar measured in Volts (J C⁻¹).",
            simpleMeaning = "Electrostatic energy height (pressure) per coulomb; Earth is 0 V.",
            examUsage = "Scalar quantity: add + and − signs directly! Constant everywhere inside a charged sphere.",
          ),
          VocabularyEntry(
            term = "Equipotential Surface",
            definition = "Any surface where every point shares the exact same electric potential V, so zero work (W = qΔV = 0) is done moving a charge along it.",
            simpleMeaning = "A contour surface of equal voltage requiring zero work to walk along.",
            examUsage = "Always cuts electric field lines at 90° (perpendicular).",
          ),
          VocabularyEntry(
            term = "Capacitance (C) & Farad (F)",
            definition = "Ratio of electric charge stored on either plate to the potential difference across them (C = Q / V), measured in Farads (1 F = 1 C V⁻¹).",
            simpleMeaning = "Charge stored per volt of push—depends on plate geometry & dielectric, not Q or V.",
            examUsage = "Parallel capacitors add directly (C₁ + C₂); series capacitors add reciprocally (1/C₁ + 1/C₂)!",
          ),
          VocabularyEntry(
            term = "Dielectric (ε_r)",
            definition = "An insulating material (air, paper, mica, glass, ceramic) placed between capacitor plates whose molecular dipoles weaken the internal field, raising capacitance by factor ε_r.",
            simpleMeaning = "Insulating spacer that boosts how much charge a capacitor can hold per volt.",
            examUsage = "Increases C = ε_r ε₀ A / d and raises breakdown voltage rating.",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Electric Charge, Charging Methods & Gold-Leaf Electroscope",
            explanation =
              "All matter contains atoms built from positively charged **protons** (+e), neutral **neutrons**, and negatively charged **electrons** (−e), where elementary charge `e = 1.6 × 10⁻¹⁹ C`. Electric charge is strictly **conserved** (never created from nothing, only transferred—mostly mobile electrons in solids!) and **quantized** (`Q = n e`). **Fundamental Law of Electrostatics**: **Like charges repel; unlike charges attract**.\n\n" +
                "**Three Methods of Charging**:\n" +
                "1. **Friction (Rubbing — Insulators)**: Rubbing transfers outer electrons cleanly between dissimilar insulators. Classic pairs: **glass rubbed with silk** loses electrons → glass becomes **(+)**, silk **(−)**; **ebonite or polythene rubbed with fur/wool** gains electrons → ebonite/polythene becomes **(−)**, fur **(+)**.\n" +
                "2. **Contact / Conduction**: Touching a charged body onto an insulated neutral conductor transfers charge directly so BOTH end up sharing the **SAME sign**.\n" +
                "3. **Electrostatic Induction (No Direct Contact)**: Hold a negatively charged rod near an insulated neutral sphere → free electrons are pushed to the far side, leaving the near side **(+)**. While the rod stays fixed, **earth the far side briefly** (touch with finger) so repelled electrons drain to Earth. **CRITICAL ORDER**: Remove your finger (earth connection) **FIRST**, then remove the inducing rod! The sphere stays permanently **(+)** — **OPPOSITE** to the inducing rod! (Similarly, touching two insulated spheres A & B while holding a `−` rod near A and separating them BEFORE removing the rod charges A `(+)` and B `(−)` equally.)\n\n" +
                "**The Gold-Leaf Electroscope**: Brass cap on top, insulating collar, brass stem carrying a thin hinged gold leaf inside a grounded metal-windowed case (prevents external drafts & shields fields).\n" +
                "• **Testing Polarity (EXAM FAVOURITE!)**: Charge the electroscope first with a KNOWN sign (say `+`). Bring the unknown body near the cap (without touching): if the leaf divergence **INCREASES**, the unknown charge is **definitely the SAME sign (`+`)**! Why is a *decrease* NOT conclusive for opposite charge? Because bringing an **uncharged neutral conductor** (or your earthed hand) also attracts opposite bound charge to the cap and lowers the leaf divergence!\n" +
                "• **Conductor vs Insulator**: Touching the cap of a charged electroscope with a **copper rod or damp string** collapses the leaf immediately (charge leaks away through conductor); a **dry plastic/ebonite/glass rod** keeps the leaf open.",
            keyFormula = "Q = \\pm n e \\quad (e = 1.6 \\times 10^{-19}\\text{ C})",
            examTip =
              "**ONLY an INCREASE in leaf divergence** conclusively identifies the sign of an unknown charge on a pre-charged gold-leaf electroscope! During induction, ALWAYS break the **earth wire BEFORE** removing the inducing rod!",
            mechanismWhyHow =
              "Why does a neutral paper scrap jump toward BOTH `+` and `−` charged plastic combs? The comb induces opposite charge on the near face of the paper and pushes like charge to the far face; because the near face is closer (`F ∝ 1/r²`), attractive force always beats repulsive force!",
            examIntelligence =
              "Expect sequential induction ordering questions in JAMB/WAEC: (1) bring rod near, (2) earth conductor, (3) remove earth, (4) remove rod. Swapping steps (3) and (4) lets all charge drain back so the conductor ends neutral!",
            recap =
              "Q = ±ne (electrons move). Friction: Glass(+) with silk; Ebonite/Polythene(−) with fur. Contact gives SAME sign; Induction + earthing gives OPPOSITE sign. Only INCREASE in electroscope divergence proves same sign.",
            keyDistinctions =
              listOf(
                "Contact (same sign as charger) vs Electrostatic Induction (OPPOSITE sign to inducing rod).",
                "Electroscope divergence INCREASES (conclusive same sign) vs DECREASES (ambiguous: opposite charge OR uncharged conductor/earthing).",
                "Conductor (immediate collapse when touching charged cap) vs Insulator (no collapse).",
                "Charge conservation: glass loses electrons to silk (+glass, −silk); polythene steals electrons from fur (−polythene, +fur).",
              ),
            examTestAngles =
              listOf(
                "Identify why leaf divergence falls when an uncharged metal body or hand approaches a charged electroscope.",
                "Sequence the exact 4 steps for charging a metal sphere positively or negatively by induction.",
                "Predict final charges on two touching metal spheres A and B separated while a charged rod is held nearby.",
                "Identify glass-with-silk (+) vs ebonite/polythene-with-fur (−) charge polarities.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A student charges a gold-leaf electroscope negatively and slowly brings an unknown object X near the brass cap without touching. The gold leaf diverges EVEN FURTHER. What can be concluded definitely?",
                  options = listOf(
                    "Object X carries a net positive charge",
                    "Object X carries a net negative charge",
                    "Object X is uncharged and made of metal",
                    "Object X is an insulator carrying no net charge",
                  ),
                  correctIndex = 1,
                  hint = "A neutral conductor or opposite charge reduces divergence by pulling charge to the cap. Only repulsion drives more electrons down to the leaf.",
                  explanation = "Because the leaf rises higher, extra negative charge was repelled down from the cap into the stem and leaf — proving X carries the SAME (negative) charge!",
                  optionExplanations =
                    listOf(
                      "Incorrect — a positively charged object would pull electrons up to the cap, causing the leaves to partially collapse (decrease).",
                      "Correct — repulsion drives additional electrons down to the leaf, increasing divergence and conclusively proving X is negative.",
                      "Incorrect — an uncharged metal conductor suffers induced opposite charge and also reduces leaf divergence slightly.",
                      "Incorrect — an uncharged insulator induces virtually zero divergence change and cannot push extra electrons into the leaf.",
                    ),
                ),
                MicroDrill(
                  prompt = "To charge an insulated neutral brass sphere NEGATIVELY by induction using a positively charged glass rod, what is the correct final order of the last two steps?",
                  options = listOf(
                    "Remove the positively charged glass rod first, then remove the earth connection",
                    "Remove the earth connection first, then withdraw the positively charged glass rod",
                    "Touch the sphere directly with the glass rod, then remove the earth connection",
                    "Keep both rod and earth attached while transferring to a wooden bench",
                  ),
                  correctIndex = 1,
                  hint = "If you take the attracting rod away while the earth path is still connected, the bound negative charge rushes back out to Earth!",
                  explanation = "Earthing with the + rod held nearby draws electrons up onto the sphere. Breaking the earth path FIRST traps those excess electrons; then removing the + rod lets them spread uniformly as a net negative charge.",
                  optionExplanations =
                    listOf(
                      "Incorrect — withdrawing the + rod first releases the bound electrons to escape back down the still-connected earth wire, leaving the sphere neutral!",
                      "Correct — disconnecting earth BEFORE removing the inducing rod traps the induced negative charge permanently on the sphere.",
                      "Incorrect — touching directly with the glass rod transfers positive charge by contact rather than induction.",
                      "Incorrect — keeping both connected keeps the system grounded until disconnected; step order between earth removal and rod removal is decisive.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Charge Distribution, Action of Points, Lightning Rods & Shielding",
            explanation =
              "Static charges on an insulated conductor push away from one another until electrostatic equilibrium is reached:\n" +
                "1. **Hollow Conductors & Faraday's Ice-Pail Experiment**: Charge always migrates to the **OUTSIDE surface** of any hollow conductor! Inside a closed hollow conductor, electric charge = **0** and electric field **`E = 0`** everywhere — which is why coaxial cables, metal car roofs in thunderstorms, and sensitive electronics housings provide **electrostatic shielding (Faraday cage)**.\n" +
                "2. **Curvature Effect (Shape Matters!)**: Surface charge density **`σ = Q / A`** is uniform ONLY on a **perfect sphere**. On a pear-shaped or irregular conductor, charge crowds most densely at the **sharpest pointed tip** (smallest radius of curvature `r`) and least on flat sides!\n\n" +
                "**Action of Sharp Points & Electric Wind**: Around a needle-sharp charged point, dense charge creates an intense electric field that rips electrons off nearby air molecules (**air ionisation / corona discharge**). Opposite ions are pulled to neutralise the tip while like-charged air ions blast outward as a tangible breeze (**electric wind** — strong enough to blow a candle flame sideways!).\n\n" +
                "**Rooftop Lightning Conductors (How They Protect Buildings)**:\n" +
                "A thick copper strip connects pointed metal spikes above the highest roof peak directly to a buried copper plate in damp soil. When a negatively charged storm cloud passes overhead, it induces intense `+` charge on the spikes. Two protective actions occur:\n" +
                "• **Preventive leak**: Sharp points spray upward streams of `+` ions that steadily neutralise the cloud's base and drain induced charge quietly into Earth.\n" +
                "• **Safe bypass**: Even if a lightning bolt strikes directly, the thick low-resistance copper ribbon channels massive current straight to Earth without passing through concrete walls.\n\n" +
                "**Industrial Applications & Safety Hazards**: Electrostatic **flue-dust precipitators** (cement plants), electrostatic **spray painting** (paint droplets repel & coat wrapped metal evenly), and **photocopiers/laser printers** vs petrol-tanker trailing earthing straps & operating-theatre antistatic floors (preventing spark ignition of fuel/anaesthetic vapours!).",
            keyFormula = "\\sigma = \\frac{Q}{A}   \\quad (\\sigma_{\\text{sharp point}} \\gg \\sigma_{\\text{flat surface}}; \\; E_{\\text{inside hollow}} = 0)",
            examTip =
              "Charge stays on the **OUTER surface** of a hollow conductor (`E_inside = 0`). Pointed tips pack the highest charge density and produce **corona discharge / electric wind**!",
            mechanismWhyHow =
              "Why do petrol tankers drag a conductive strap or why must aircraft be earthed before refuelling? Flowing fuel friction builds thousands of volts of static charge on insulated rubber tyres; a sudden spark near petrol vapour triggers an explosion unless grounded!",
            examIntelligence =
              "WAEC theory frequently asks students to sketch a pear-shaped charged conductor with `+` density greatest at the pointed nose and explain how a lightning rod works (via action of points + low-resistance earthing).",
            recap =
              "Charge sits outside hollow conductors (E_inside = 0, Faraday shielding). Sharp points give huge σ → air ionisation (electric wind). Lightning rods use sharp tips + thick copper earth path.",
            keyDistinctions =
              listOf(
                "Spherical conductor (uniform σ all round) vs Pear-shaped/pointed conductor (highest σ at pointed tip).",
                "Outside surface of hollow conductor (carries all Q) vs Interior cavity (Q_inside = 0, E_inside = 0).",
                "Beneficial corona (lightning rod, precipitator) vs Unwanted corona/sparks (high-voltage power-line hiss/loss, fuel sparks).",
              ),
            examTestAngles =
              listOf(
                "Identify why lightning conductors end in sharp spikes connected by thick copper to wet soil.",
                "State where static charge settles on a hollow metal sphere or inside a Faraday cage.",
                "Interpret candle-flame deflection near a Van de Graaff needle as electric wind (corona discharge).",
                "Connect electrostatic dust precipitators, photocopiers, and fuel-tanker earthing to static principles.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A positively charged hollow copper sphere holds +8 μC while resting on an insulating stand. Where do the excess positive charges reside, and what is the electric field strength inside the hollow cavity?",
                  options = listOf(
                    "Uniformly throughout the copper volume; field inside increases outward",
                    "Solely on the inner wall; field inside is maximum at the centre",
                    "Solely on the outer surface; electric field inside the cavity is zero",
                    "Evenly split 50/50 between inner and outer surfaces; field inside equals kQ/R²",
                  ),
                  correctIndex = 2,
                  hint = "Recall Faraday's ice-pail experiment and mutual repulsion of free charges in a conductor.",
                  explanation = "Like charges push as far apart as possible onto the outer surface, leaving zero excess charge and zero electric field everywhere inside the empty cavity.",
                  optionExplanations =
                    listOf(
                      "Incorrect — in static equilibrium no excess charge remains inside solid or hollow metal.",
                      "Incorrect — unless an isolated charge sits suspended inside the cavity, no charge resides on the inner wall.",
                      "Correct — 100% of excess static charge spreads over the outer surface and E_inside = 0 (electrostatic shielding).",
                      "Incorrect — charges do not split 50/50; they move completely to the outer surface.",
                    ),
                ),
                MicroDrill(
                  prompt = "Why are lightning conductors topped with sharp metal spikes rather than smooth round balls?",
                  options = listOf(
                    "Sharp points increase electrical resistance so lightning energy turns into harmless heat at the roof",
                    "Charge concentrates intensely at sharp points, ionising surrounding air to leak charge safely",
                    "Sharp spikes attract wooden splinters away from the cloud",
                    "Round balls reflect positive charges back up into the atmosphere via total internal reflection",
                  ),
                  correctIndex = 1,
                  hint = "Think about surface charge density σ = Q/A as curvature radius gets very small.",
                  explanation = "Sharp points concentrate electric charge density and field strength dramatically (action of points), ionising nearby air into an electric wind that continuously discharges the roof–cloud gap.",
                  optionExplanations =
                    listOf(
                      "Incorrect — lightning conductors use thick copper for ULTRA-LOW resistance, never high resistance!",
                      "Correct — high charge density at sharp points ionises air (corona discharge), bleeding off static buildup safely.",
                      "Incorrect — lightning conductors operate electrically on air ions, not mechanical debris.",
                      "Incorrect — Total Internal Reflection is an optical light-wave phenomenon, completely unrelated to sharp-point discharge.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Coulomb's Law, Electric Field Lines & Field Intensity (E)",
            explanation =
              "**Coulomb's Inverse-Square Law**: The electrostatic force between two stationary point charges `q₁` and `q₂` separated by distance `r` is directly proportional to the product of the charges and inversely proportional to the square of their separation:\n" +
                "• **`F = (k q₁ q₂) / r² = q₁ q₂ / (4π ε₀ ε_r r²)`**, where in vacuum/air (`ε_r = 1`), `k = 1/(4π ε₀) ≈ 9.0 × 10⁹ N m² C⁻²` and `ε₀ = 8.85 × 10⁻¹² F m⁻¹`.\n" +
                "• **Proportionality Scaling**: Doubling distance (`2r`) cuts force to **¼ `F`**; halving distance (`r/2`) multiplies force by **4×**; submerging charges in oil/water of dielectric `ε_r` divides force by **`ε_r`**!\n\n" +
                "**Electric Field Intensity (`E`)**: Force per unit positive test charge placed at a point (**vector**, units `N C⁻¹ ≡ V m⁻¹`, pointing in the direction a **positive** test charge would accelerate):\n" +
                "• General: **`E = F / q`** (so force on charge `q` is `F = q E` — opposite to `E` for an electron/negative charge!).\n" +
                "• Point charge `Q`: **`E = k Q / r²`**.\n" +
                "• **Uniform field** between parallel plates separation `d` across potential difference `V`: **`E = V / d`** (constant everywhere between the plates!).\n" +
                "• **Balancing a Charged Drop (Millikan Principle)**: Suspended oil drop of mass `m` and charge `q` between horizontal plates: **`q E = m g`** ⇒ `q (V / d) = m g`!\n\n" +
                "**Electric Field Lines & Null (Neutral) Points**:\n" +
                "• Lines start on `+`, end on `−`, **NEVER cross** (if they crossed, one point would have two net force directions — impossible!), and meet conductors at **90°**.\n" +
                "• **Null Point (`E_net = 0`)**: Between **two LIKE charges** `q₁` and `q₂` separated by `d`, the zero-field null point lies **BETWEEN them, closer to the SMALLER charge**: `k q₁ / x² = k q₂ / (d − x)²` ⇒ `√q₁ / x = √q₂ / (d − x)`. For two **UNLIKE charges** of unequal size, any null point lies **OUTSIDE** the pair, on the side of the smaller charge!",
            keyFormula = "F = \\frac{k q_1 q_2}{r^2}   |   E = \\frac{F}{q} = \\frac{kQ}{r^2} = \\frac{V}{d}",
            examTip =
              "Notice `1 N C⁻¹ = 1 V m⁻¹`! Between TWO LIKE charges `q₁` and `q₂`, `E_net = 0` sits **closer to the smaller magnitude charge** (take square roots: `x/(d−x) = √(q₁/q₂)` — no ugly quadratics needed!).",
            mechanismWhyHow =
              "Electric field lines are imaginary visual maps invented by Faraday: wherever lines crowd tightly together (near a point charge or sharp tip), `E` is fierce; between wide flat parallel plates, lines run evenly spaced and parallel so `E = V/d` stays perfectly uniform!",
            examIntelligence =
              "Remember both units of `E` (`N C⁻¹` and `V m⁻¹`) frequently appear together in JAMB equivalence MCQs, plus `F = qE` with `e = 1.6 × 10⁻¹⁹ C` on electrons or suspended drops!",
            recap =
              "F = kq₁q₂/r² (drops by 1/r²). E = F/q = kQ/r² (vector, N/C = V/m). Parallel plates: E = V/d; equilibrium qV/d = mg. Field lines never intersect; null point between like charges sits closer to weaker charge.",
            keyDistinctions =
              listOf(
                "Like charges (+, +): null point BETWEEN them (at midpoint if equal, closer to smaller if unequal).",
                "Unlike charges (+, − dipole): NO null point between them (fields add in same direction!); only outside near weaker charge if magnitudes differ.",
                "Positive charge in E (accelerated WITH E) vs Electron / negative charge in E (accelerated OPPOSITE to E).",
                "Electrostatic F = kq₁q₂/r² (can attract OR repel; ~10³⁹× stronger for protons) vs Gravitational F = Gm₁m₂/r² (always attracts).",
              ),
            examTestAngles =
              listOf(
                "Calculate new Coulomb force when distance and/or charge values scale by factors of 2 or 3.",
                "Solve Millikan-style suspended drop equilibrium: qV/d = mg.",
                "Find the exact distance x from q₁ where net electric field intensity E = 0 between two like charges.",
                "Identify why two electric field lines can never intersect each other.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Two small spheres carrying charges +1.0 μC and +9.0 μC are fixed 0.40 m apart in vacuum. How far from the +1.0 μC charge along the line joining them is the resultant electric field E equal to zero?",
                  options = listOf("0.04 m", "0.10 m", "0.20 m", "0.30 m"),
                  correctIndex = 1,
                  hint = "Null point lies between the two like charges at x where 1/x² = 9/(0.40 − x)². Take square roots of both sides!",
                  explanation = "Taking square roots: 1 / x = 3 / (0.40 − x) ⇒ 3x = 0.40 − x ⇒ 4x = 0.40 ⇒ x = 0.10 m from the weaker +1.0 μC charge.",
                  optionExplanations =
                    listOf(
                      "Incorrect — computes 0.40 / (1 + 9) = 0.04 m, forgetting that E obeys an INVERSE-SQUARE (1/x²) law rather than 1/x!",
                      "Correct — √1 / x = √9 / (0.40 − x) gives 3x = 0.40 − x ⇒ x = 0.10 m (3× closer to the weaker +1 μC charge).",
                      "Incorrect — 0.20 m is the geometric midpoint, where E = 0 only if both charges are equal!",
                      "Incorrect — 0.30 m is the distance measured from the STRONGER +9.0 μC charge, whereas the question asks distance from +1.0 μC.",
                    ),
                ),
                MicroDrill(
                  prompt = "A tiny oil droplet of mass 3.2 × 10⁻¹⁵ kg is held stationary between horizontal plates 0.010 m (1.0 cm) apart across a p.d. of 1,000 V (g = 10 m s⁻²). What is the net charge on the droplet?",
                  options = listOf(
                    "1.6 × 10⁻¹⁹ C",
                    "3.2 × 10⁻¹⁹ C",
                    "6.4 × 10⁻¹⁹ C",
                    "3.2 × 10⁻¹⁵ C",
                  ),
                  correctIndex = 1,
                  hint = "Uniform field E = V / d = 1,000 / 0.010 = 10⁵ V m⁻¹; equate upward electric force qE = downward weight mg.",
                  explanation = "E = V/d = 1,000 / 0.010 = 1.0 × 10⁵ V m⁻¹. Weight mg = (3.2 × 10⁻¹⁵)(10) = 3.2 × 10⁻¹⁴ N. Thus q = mg / E = (3.2 × 10⁻¹⁴) / 10⁵ = 3.2 × 10⁻¹⁹ C (= 2e).",
                  optionExplanations =
                    listOf(
                      "Incorrect — equals 1e, which provides only half the weight (1.6 × 10⁻¹⁴ N).",
                      "Correct — q = mgd / V = (3.2 × 10⁻¹⁵ × 10 × 0.010) / 1,000 = 3.2 × 10⁻¹⁹ C (two elementary charges!).",
                      "Incorrect — doubles the calculated charge.",
                      "Incorrect — forgets to divide by electric field E = 10⁵ V m⁻¹ after multiplying by g.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Electric Potential (V), Work Done (W = qΔV) & Equipotentials",
            explanation =
              "Whereas electric field `E` tells us the **vector force** per coulomb (`N C⁻¹`), **Electric Potential (`V`)** tells us the **scalar energy** per coulomb (`J C⁻¹ = Volt`):\n" +
                "• **Absolute Electric Potential (`V`)**: Work done per unit positive charge bringing a small test charge slowly from **infinity (`V_∞ = 0`)** to that point: **`V = k Q / r`**. Note two crucial contrasts with `E = k Q / r²`:\n" +
                "  1. `V` decays as **`1/r`** (not `1/r²`!).\n" +
                "  2. `V` is a **SCALAR** — positive charges produce `+V`, negative charges produce `−V`, and total potential is simply their **algebraic sum** (`V_net = V₁ + V₂`). Example: halfway between `+Q` and `−Q` (dipole), `V = 0`, even though `E ≠ 0`! Conversely, midway between `+Q` and `+Q`, `E = 0`, even though `V = 2 kQ / r ≠ 0`!\n\n" +
                "**Hollow Charged Sphere Profile (Classic Graph!)**: Inside a conducting sphere of radius `R` carrying charge `+Q`, `E = 0` everywhere inside (`r < R`), so no work is needed to carry a test charge around the interior! Therefore electric potential `V` is **CONSTANT** inside (`V = kQ / R`, matching the surface) and falls as `1/r` outside (`r ≥ R`). **Earth** acts as a vast zero-potential reference (`V_Earth = 0`).\n\n" +
                "**Work Done, Potential Difference & Electronvolt (eV)**:\n" +
                "• Moving charge `q` from potential `V_A` to `V_B` requires electrostatic work **`W = q (V_B − V_A) = q ΔV`** (path-independent because the electrostatic field is conservative!).\n" +
                "• Accelerating a particle of charge `q` and mass `m` from rest through voltage `V` converts electrostatic PE to kinetic energy: **`½ m v² = q V`** ⇒ `v = √(2 q V / m)`.\n" +
                "• **Electronvolt (`eV`)**: Energy gained by one electron crossing `1 V`: **`1 eV = 1.6 × 10⁻¹⁹ J`**.\n\n" +
                "**Equipotential Surfaces**: Any surface joining points at the same potential `V`. Moving ANY charge along an equipotential requires **ZERO net work** (`W = q × 0 = 0`), which proves equipotentials must ALWAYS intersect electric field lines at **90°** (concentric spheres around a point charge; flat planes parallel to capacitor plates).",
            keyFormula = "V = \\frac{kQ}{r}   |   W = q\\Delta V   |   \\frac{1}{2} m v^2 = e V   |   1\\text{ eV} = 1.6 \\times 10^{-19}\\text{ J}",
            examTip =
              "Remember the classic dipole vs like-pair symmetry trap! Halfway between `+Q` and `−Q`: **`V = 0`**, **`E ≠ 0`**. Halfway between `+Q` and `+Q`: **`E = 0`**, **`V ≠ 0`**! Always carry `+/−` signs into scalar `V`!",
            mechanismWhyHow =
              "Think of electric potential `V` as elevation on a hill and field `E` as slope steepness (`E = −ΔV/Δx`)! A flat plateau inside a charged metal sphere has high elevation (`V = kQ/R`) yet zero slope (`E = 0`); walking along an equipotential contour line stays at constant elevation so `W = 0`!",
            examIntelligence =
              "JAMB often asks candidates to compute `W = q ΔV` between two given potentials (e.g. `−10 V` to `+30 V` gives `ΔV = 40 V`, NOT `20 V`!) or find `E` inside vs `V` inside a charged hollow sphere.",
            recap =
              "V = kQ/r (scalar, decays 1/r; Earth V=0). Inside charged sphere: E = 0, V = constant kQ/R. Work W = qΔV (zero along equipotentials; field lines ⊥ equipotentials). ½mv² = eV.",
            keyDistinctions =
              listOf(
                "Electric Field E = kQ/r² (vector, 1/r², zero inside charged sphere) vs Potential V = kQ/r (scalar, 1/r, constant kQ/R inside charged sphere).",
                "Dipole midpoint (+Q, −Q): V = 0 but E points strongly toward −Q.",
                "Equal like midpoint (+Q, +Q): E = 0 (null point) but V = 2kQ/r (twice potential of one charge!).",
                "Work along equipotential: always W = 0 because ΔV = 0 and force qE acts 90° to displacement.",
              ),
            examTestAngles =
              listOf(
                "Compute work done moving charge q from −15 V to +25 V (ΔV = 40 V) or along an equipotential (0 J).",
                "Find net scalar potential V from both positive and negative point charges using V = kQ/r.",
                "Identify E = 0 and V = constant (kQ/R) inside a hollow conducting sphere.",
                "Compute electron kinetic energy in Joules and speed v from accelerating potential V via ½mv² = eV.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "At the exact midpoint between two equal and opposite point charges +Q and −Q, which statement about the resultant electric field E and electric potential V is TRUE?",
                  options = listOf(
                    "Both E = 0 and V = 0",
                    "E = 0, while V is non-zero and positive",
                    "V = 0, while E is non-zero pointing toward −Q",
                    "Neither E nor V equals zero",
                  ),
                  correctIndex = 2,
                  hint = "V is a scalar (add +kQ/r and −kQ/r), whereas E is a vector (field from +Q pushes toward −Q, and field from −Q ALSO pulls toward −Q!).",
                  explanation = "Scalar potentials cancel algebraically: V = kQ/r + k(−Q)/r = 0. Vector fields point in the SAME direction (away from +Q and toward −Q), so they reinforce cleanly to E = 2kQ/r² ≠ 0!",
                  optionExplanations =
                    listOf(
                      "Incorrect — field vectors from +Q and −Q point in the same direction between the charges, so they add rather than cancel.",
                      "Incorrect — reverses scalar and vector behaviour (E = 0, V ≠ 0 happens at the midpoint of two EQUAL LIKE charges +Q and +Q).",
                      "Correct — algebraic scalar sum V = +V₁ − V₁ = 0, while both E vectors reinforce pointing from +Q toward −Q.",
                      "Incorrect — opposite equal potentials at equal distance always sum to zero.",
                    ),
                ),
                MicroDrill(
                  prompt = "How much work is done in moving a charge of +4.0 μC from a point at potential −20 V to another point at potential +30 V?",
                  options = listOf("4.0 × 10⁻⁵ J", "2.0 × 10⁻⁴ J", "8.0 × 10⁻⁵ J", "1.2 × 10⁻⁴ J"),
                  correctIndex = 1,
                  hint = "Pay strict attention to the minus sign: ΔV = V_final − V_initial = (+30) − (−20)!",
                  explanation = "Potential difference ΔV = +30 − (−20) = 50 V. Work W = q ΔV = (4.0 × 10⁻⁶ C) × 50 V = 2.0 × 10⁻⁴ J.",
                  optionExplanations =
                    listOf(
                      "Incorrect — subtracts magnitudes erroneously (30 − 20 = 10 V ⇒ 4.0×10⁻⁵ J) instead of (+30) − (−20).",
                      "Correct — ΔV = 30 − (−20) = 50 V ⇒ W = 4.0×10⁻⁶ × 50 = 2.0 × 10⁻⁴ J.",
                      "Incorrect — uses initial voltage |−20| = 20 V only (4×10⁻⁶ × 20 = 8×10⁻⁵ J).",
                      "Incorrect — uses final voltage 30 V only (4×10⁻⁶ × 30 = 1.2×10⁻⁴ J).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Parallel-Plate Capacitors, Dielectrics & Battery-Trap Analysis",
            explanation =
              "A **capacitor** is a component designed to store electric charge and electrostatic field energy between two conducting plates separated by an insulator (**dielectric**).\n" +
                "• **Capacitance (`C`)**: Defined as **`C = Q / V`**, where `+Q` sits on the positive plate, `−Q` on the negative plate, and `V` is the p.d. between them. SI unit is the **Farad (`1 F = 1 C V⁻¹`)**; typical electronics use `μF` (`10⁻⁶ F`), `nF` (`10⁻⁹ F`), and `pF` (`10⁻¹² F`). A graph of charge `Q` (y-axis) against `V` (x-axis) is a straight line through the origin with **slope `= C`**.\n" +
                "• **Parallel-Plate Geometry Formula**: **`C = (ε_r ε₀ A) / d`**, where `A` is overlapping plate area (`m²`), `d` is plate separation (`m`), `ε₀ = 8.85 × 10⁻¹² F m⁻¹`, and `ε_r` (`= ε / ε₀ ≥ 1`) is the **relative permittivity (dielectric constant)** (`ε_r = 1.0` for vacuum/air, `~3.5` paper, `~6` mica/glass, `~80` pure water).\n\n" +
                "**How a Dielectric Increases Capacitance**: When a dielectric slab slides between charged plates, its polar molecules twist to align slightly against the applied field. That internal dipole field partially opposes the main field → **`E` drops** → p.d. `V = E d` drops for the same stored charge `Q` → **`C = Q / V` increases by factor `ε_r`** (and breakdown voltage tolerance also rises!).\n\n" +
                "**THE #1 JAMB/WAEC CAPACITOR TRAP — Connected vs Disconnected Battery**:\n" +
                "1. **Battery Stays CONNECTED (`V` is LOCKED constant!)**:\n" +
                "   • Pull plates apart (`d ↑`): `C ↓` ⇒ **`Q = CV ↓`** (charge flows back to battery!), **`E = V/d ↓`**, **`U = ½CV² ↓`**.\n" +
                "   • Slide dielectric in (`ε_r ↑`): **`C ↑`** by `ε_r` ⇒ **`Q ↑`** (extra charge drawn from battery!), `E = V/d` unchanged, **`U ↑`**.\n" +
                "2. **Battery Charged & DISCONNECTED (`Q` is LOCKED constant!)**:\n" +
                "   • Pull plates apart (`d ↑`): `C ↓` ⇒ **`V = Q/C ↑`**! Surprise result: **`E = Q / (ε₀ A)` stays UNCHANGED** (independent of `d`!), while stored energy **`U = Q² / (2C) ↑`** (from the mechanical work YOU did pulling attracting plates apart!).\n" +
                "   • Slide dielectric in (`ε_r ↑`): **`C ↑`** by `ε_r` ⇒ **`V = Q/C ↓`**, **`E ↓`**, **`U = Q²/(2C) ↓`** (slab is pulled inward by electric force!).",
            keyFormula = "C = \\frac{Q}{V} = \\frac{\\varepsilon_r \\varepsilon_0 A}{d}   \\quad (1\\text{ F} = 1\\text{ C V}^{-1})",
            examTip =
              "Before answering ANY 'what happens when plates move apart / dielectric enters?' MCQ, circle ONE word first: **CONNECTED** (`V` constant → use `U = ½CV²`) OR **DISCONNECTED** (`Q` constant → use `U = Q²/2C`)!",
            mechanismWhyHow =
              "Does doubling the battery voltage `V` across a capacitor double its capacitance `C`? **NO!** Doubling `V` doubles stored charge `Q`, leaving ratio `C = Q / V` strictly UNCHANGED—just as doubling voltage across an Ohmic resistor leaves resistance `R = V / I` unchanged!",
            examIntelligence =
              "Watch plate area unit traps: `1 cm² = 10⁻⁴ m²` (NOT `10⁻² m²`!), and separation `1 mm = 10⁻³ m`. Also remember air/vacuum permittivity `ε₀ = 8.85 × 10⁻¹² F m⁻¹`.",
            recap =
              "C = Q/V = ε_r ε₀ A / d. Increasing A or dielectric ε_r raises C; increasing d lowers C. Connected battery locks V; disconnected battery locks Q (so U = Q²/2C rises if plates pulled apart!).",
            keyDistinctions =
              listOf(
                "What determines C (Geometry A, d & dielectric ε_r) vs What does NOT alter C (applied V or Q).",
                "Battery CONNECTED (V fixed: Q = CV & U = ½CV² scale directly with C) vs Battery DISCONNECTED (Q fixed: V = Q/C & U = Q²/2C scale inversely with C).",
                "Pulling isolated plates apart (d ↑): C ↓, V ↑, E stays constant, U ↑.",
              ),
            examTestAngles =
              listOf(
                "Compute parallel-plate capacitance given A (cm²), d (mm), ε₀, and dielectric ε_r.",
                "Predict changes in C, Q, V, E, and U when inserting a dielectric or widening plate gap d with battery connected vs disconnected.",
                "Calculate capacitance from the slope of a Q vs V graph.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A parallel-plate air capacitor has plates of area A = 200 cm² (0.020 m²) separated by d = 1.77 mm (1.77 × 10⁻³ m). Taking ε₀ = 8.85 × 10⁻¹² F m⁻¹, find its capacitance.",
                  options = listOf("10 pF", "100 pF", "1,000 pF", "100 μF"),
                  correctIndex = 1,
                  hint = "Convert A to m² and d to m carefully in C = ε₀ A / d (note 8.85 / 1.77 = 5.0!).",
                  explanation = "C = (8.85 × 10⁻¹² × 2.0 × 10⁻²) / (1.77 × 10⁻³) = (5.0 × 2.0) × 10⁻¹¹ = 1.0 × 10⁻¹⁰ F = 100 pF.",
                  optionExplanations =
                    listOf(
                      "Incorrect — off by one power of ten (10⁻¹¹ F = 10 pF).",
                      "Correct — (8.85/1.77) × 2 × 10⁻¹¹ = 1.0 × 10⁻¹⁰ F = 100 × 10⁻¹² F = 100 pF.",
                      "Incorrect — off by one power of ten upward (1 nF).",
                      "Incorrect — confuses picofarads (10⁻¹²) with microfarads (10⁻⁶).",
                    ),
                ),
                MicroDrill(
                  prompt = "An air capacitor is charged by a 12 V battery and then DISCONNECTED cleanly from the battery. A glass dielectric slab (ε_r = 4) is now slid completely between the plates. What happens to capacitance C and potential difference V?",
                  options = listOf(
                    "C increases 4× and V stays fixed at 12 V",
                    "C stays fixed and V drops to 3 V",
                    "C increases 4× and V drops to 3 V",
                    "C drops to one-quarter and V rises to 48 V",
                  ),
                  correctIndex = 2,
                  hint = "Battery is DISCONNECTED, so charge Q is trapped on the plates (Q = constant) while C multiplies by ε_r = 4!",
                  explanation = "Inserting glass multiplies capacitance 4× (C' = 4C). Since the battery is disconnected, charge Q stays locked; therefore V' = Q / C' = V / 4 = 12 / 4 = 3.0 V!",
                  optionExplanations =
                    listOf(
                      "Incorrect — V remains 12 V only if the battery stays CONNECTED!",
                      "Incorrect — dielectric permittivity ALWAYS increases C by ε_r.",
                      "Correct — C rises 4× and trapped charge Q forces V = Q/C to fall fourfold from 12 V to 3 V.",
                      "Incorrect — glass has ε_r > 1, so it raises C rather than lowering it.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Capacitor Combinations (Series, Parallel, Mixed) & Charge Sharing",
            explanation =
              "Notice immediately that capacitor combination formulas are the **EXACT OPPOSITE** of resistor formulas!\n\n" +
                "1. **Capacitors in PARALLEL**: All left plates join together (`+` terminal) and all right plates join together (`−` terminal), so every capacitor experiences the **SAME potential difference `V`**, while total charge splits across branches (`Q_total = Q₁ + Q₂ + ...`):\n" +
                "   • **`C_eq = C₁ + C₂ + C₃ + ...`** (effective area adds up, so `C_eq` is **ALWAYS LARGER** than the largest single capacitor!).\n" +
                "   • Charge divides **directly proportional to C**: `Q₁ = C₁ V`, `Q₂ = C₂ V` (bigger capacitor holds more charge!).\n\n" +
                "2. **Capacitors in SERIES**: Connected end-to-end along one chain, electrostatic induction forces **EXACTLY THE SAME magnitude of charge `Q`** onto every capacitor in the chain (`Q₁ = Q₂ = Q_total`), while voltages add (`V_total = V₁ + V₂ + ...`):\n" +
                "   • **`1 / C_eq = 1 / C₁ + 1 / C₂ + 1 / C₃ + ...`** (for two: **`C_eq = (C₁ C₂) / (C₁ + C₂)`** — effective gap adds up, so `C_eq` is **ALWAYS SMALLER** than the smallest capacitor!).\n" +
                "   • Voltage divides **inversely proportional to C**: `V₁ = Q / C₁`, `V₂ = Q / C₂` — so the **SMALLER capacitor carries the LARGER share of voltage**! (Two unequal capacitors in series across high voltage can puncture the smaller one first!)\n\n" +
                "3. **Mixed Networks Method**: First collapse an inner parallel or series cluster → find `C_eq` → compute `Q_total = C_eq V` → trace back (`V_series = Q/C`, `V_parallel` shared).\n\n" +
                "4. **Charge Sharing Between Two Capacitors**: Suppose capacitor `C₁` charged to `V₁` (`Q₁ = C₁ V₁`) is disconnected and wired **in parallel** to an uncharged capacitor `C₂` (`Q₂ = 0`). Total charge is **conserved** (`Q_total = Q₁`), redistributing across total parallel capacitance `(C₁ + C₂)` until both reach a common final potential:\n" +
                "   • **`V_common = (C₁ V₁ + C₂ V₂) / (C₁ + C₂)`** (if uncharged `C₂`, `V₂ = 0`; if connected opposite-to-opposite, subtract charges!). Total energy after sharing is **STRICTLY LESS** than before (lost as spark heat & electromagnetic radiation in the wires).",
            keyFormula = "C_{\\text{parallel}} = C_1 + C_2   |   \\frac{1}{C_{\\text{series}}} = \\frac{1}{C_1} + \\frac{1}{C_2}   |   V_{\\text{common}} = \\frac{C_1 V_1 + C_2 V_2}{C_1 + C_2}",
            examTip =
              "Series capacitors ALWAYS share **identical charge Q** (smallest C gets biggest V!); Parallel capacitors ALWAYS share **identical voltage V** (biggest C gets biggest Q!). Whenever two capacitors share charge, total energy **ALWAYS drops**!",
            mechanismWhyHow =
              "Why do capacitors add like springs/conductances instead of resistors? Adding a capacitor in parallel widens the effective plate area (`A_total = A₁ + A₂` ⇒ `C ↑`), whereas stacking capacitors in series stacks their dielectric gaps (`d_total = d₁ + d₂` ⇒ `C ↓`)!",
            examIntelligence =
              "JAMB often traps hasty students into using `4 + 12 = 16 μF` for series capacitors instead of `(4×12)/(4+12) = 3 μF`, or asking for the p.d. across JUST ONE capacitor in a mixed series–parallel circuit.",
            recap =
              "Parallel: C_eq = C₁ + C₂ (same V, Q ∝ C). Series: 1/C_eq = 1/C₁ + 1/C₂ (same Q, V ∝ 1/C). Charge sharing conserves Q (V_common = Q_total / (C₁ + C₂)) while losing some energy as heat/sparks.",
            keyDistinctions =
              listOf(
                "Parallel capacitors (C_eq = C₁ + C₂, same V, Q splits directly with C) vs Parallel resistors (1/R_eq = 1/R₁ + 1/R₂).",
                "Series capacitors (1/C_eq = 1/C₁ + 1/C₂, same Q, V splits inversely with C) vs Series resistors (R_eq = R₁ + R₂).",
                "Charge sharing between C₁ and C₂: total charge Q is CONSERVED, total energy U DECREASES.",
              ),
            examTestAngles =
              listOf(
                "Reduce a 3-capacitor mixed series–parallel circuit to C_eq, total charge Q, and branch voltage.",
                "Identify which capacitor in a series chain holds the largest potential difference (smallest C!).",
                "Compute common potential V_final and energy lost when connecting a charged capacitor to an uncharged one.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 2.0 μF capacitor and a 6.0 μF capacitor are connected in SERIES across a 16 V DC supply. What is the potential difference across the 2.0 μF capacitor?",
                  options = listOf("4.0 V", "8.0 V", "12.0 V", "16.0 V"),
                  correctIndex = 2,
                  hint = "Series capacitors share identical Q = C_eq × V (with C_eq = (2×6)/(2+6) = 1.5 μF). Then V₁ = Q / C₁!",
                  explanation = "C_eq = (2.0 × 6.0) / (2.0 + 6.0) = 12 / 8 = 1.5 μF ⇒ Q = 1.5 μF × 16 V = 24 μC on BOTH capacitors. Hence V₁ = 24 μC / 2.0 μF = 12.0 V (leaving 4.0 V on the 6.0 μF capacitor; check: 12 + 4 = 16 V ✓!).",
                  optionExplanations =
                    listOf(
                      "Incorrect — 4.0 V is the p.d. across the larger 6.0 μF capacitor, not the smaller 2.0 μF capacitor!",
                      "Incorrect — splits 16 V equally (8 V each), which happens only when C₁ = C₂.",
                      "Correct — smaller series capacitor carries the larger share of voltage: V₁ = 24 μC / 2.0 μF = 12.0 V.",
                      "Incorrect — 16.0 V is the full supply voltage; voltage splits across series components.",
                    ),
                ),
                MicroDrill(
                  prompt = "A 4.0 μF capacitor is charged to 30 V, disconnected from the supply, and connected across an uncharged 2.0 μF capacitor. What is the common final potential difference across both?",
                  options = listOf("10 V", "15 V", "20 V", "30 V"),
                  correctIndex = 2,
                  hint = "Conserve total charge Q = C₁ V₁ and divide by total parallel capacitance (C₁ + C₂).",
                  explanation = "Initial charge Q = 4.0 μF × 30 V = 120 μC. Total parallel capacitance = 4.0 + 2.0 = 6.0 μF. Final common voltage V_common = 120 μC / 6.0 μF = 20 V!",
                  optionExplanations =
                    listOf(
                      "Incorrect — computes (2.0 × 30) / 6.0 = 10 V, weighting by the wrong capacitor.",
                      "Incorrect — simply halves 30 V to 15 V, which happens only when C₁ = C₂.",
                      "Correct — Q = 120 μC conserved across C_total = 6.0 μF ⇒ V = 120 / 6.0 = 20 V.",
                      "Incorrect — connecting an uncharged capacitor draws charge away from the 4 μF capacitor, lowering voltage below 30 V.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Capacitor Energy Storage, Charging/Discharging & Real Applications",
            explanation =
              "**Energy Stored in a Charged Capacitor**: As charge builds up from `0` to `Q`, the potential difference across the plates rises linearly from `0` to `V`. Therefore the average voltage during charging is **`½ V`**, matching the area of the triangle under the `V` vs `Q` graph:\n" +
                "• **`U = ½ Q V = ½ C V² = Q² / (2C)`** (in **Joules** when `C` is in Farads, `Q` in Coulombs, `V` in Volts).\n" +
                "• **Why Only 50% of Battery Work Is Stored**: When a constant-voltage battery `V` pushes total charge `Q` onto a capacitor, the battery expends chemical work **`W_battery = Q V`**. Exactly half (**`½ Q V`**) settles cleanly inside the electric field between the plates, while the remaining **50% (`½ Q V`)** is dissipated as heat in the wires and internal resistance during charging!\n\n" +
                "**Choosing the Right Energy Formula Quickly**:\n" +
                "• Know `C` and `V` (or `V` held constant) → use **`U = ½ C V²`**.\n" +
                "• Know `Q` and `C` (or battery disconnected so `Q` constant) → use **`U = Q² / (2C)`**.\n" +
                "• Know `Q` and `V` directly → use **`U = ½ Q V`**.\n\n" +
                "**Charging/Discharging Time Constant (`τ = R C`) & Practical Devices**:\n" +
                "• Capacitors **block steady DC** once fully charged (open circuit for DC) yet **conduct alternating current (AC)** continuously by charging and reversing each half-cycle.\n" +
                "• Through series resistor `R`, voltage charges/discharges exponentially over time constant `τ = R C` (seconds): large `R` or `C` gives slow timing/smoothing; low `R` dumps all `½ C V²` energy in milliseconds!\n" +
                "• **Key Real-World Uses**: **Camera xenon flash units**, hospital **cardiac defibrillators**, **radio/TV LC tuning** (rotating variable air-capacitor plates adjusts overlap `A` ⇒ adjusts `C` ⇒ tunes resonant frequency), **DC power-supply smoothing** after rectifiers, and **ignition points spark suppression**.",
            keyFormula = "U = \\frac{1}{2} Q V = \\frac{1}{2} C V^2 = \\frac{Q^2}{2C}   |   \\tau = R C",
            examTip =
              "Never leave capacitance in **`μF` (`10⁻⁶ F`)** when calculating energy in **Joules**! Doubling the voltage across a fixed capacitor multiplies stored energy by **`2² = 4×`**, NOT 2×! And don't forget the **`½`** factor!",
            mechanismWhyHow =
              "A lithium battery stores lots of total energy (`mAh`), yet chemically leaks it out slowly; a capacitor stores less total energy, yet holds it purely electrostatically and can dump 100% of that `½CV²` burst in less than a millisecond to fire a defibrillator or strobe lamp!",
            examIntelligence =
              "Expect energy-ratio MCQs ('charging a capacitor doubles its p.d. from V to 2V ⇒ energy becomes 4U') and practical device identification (tuning radios by changing plate overlap area `A`, DC smoothing, camera flash).",
            recap =
              "U = ½QV = ½CV² = Q²/2C (always in Farads/Joules; 50% of battery QV work becomes heat). Capacitors block steady DC, pass AC, and power camera flashes, defibrillators, radio tuners, and DC smoothers.",
            keyDistinctions =
              listOf(
                "Work done BY battery (W = Q V) vs Energy stored IN capacitor (U = ½ Q V — always half of QV!).",
                "Energy proportional to V² at constant C (U = ½CV²) vs Energy proportional to Q² at constant C (U = Q²/2C).",
                "Capacitor in steady DC circuit (blocks current once charged, acts like open switch) vs AC circuit (alternately charges & discharges, passing current).",
              ),
            examTestAngles =
              listOf(
                "Calculate stored energy U in Joules or μJ after converting μF to F properly.",
                "Predict factor of change in U when V doubles (4×) or when plates move while Q is fixed.",
                "Contrast work supplied by battery (QV) with energy stored in the capacitor (½QV).",
                "Identify how rotating a variable air capacitor tunes radio stations (changes overlap area A).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 20 μF capacitor is charged cleanly to 200 V. Calculate the electrostatic energy stored inside the capacitor.",
                  options = listOf("0.04 J", "0.20 J", "0.40 J", "4.0 J"),
                  correctIndex = 2,
                  hint = "Convert 20 μF = 20 × 10⁻⁶ F = 2.0 × 10⁻⁵ F and use U = ½ C V² (not ½ C V!).",
                  explanation = "U = ½ C V² = 0.5 × (20 × 10⁻⁶ F) × (200 V)² = (1.0 × 10⁻⁵) × 40,000 = 0.40 J.",
                  optionExplanations =
                    listOf(
                      "Incorrect — drops a zero during power-of-ten conversion (0.04 J instead of 0.40 J).",
                      "Incorrect — omits a factor of 2 or uses wrong capacitance power.",
                      "Correct — ½ × 20×10⁻⁶ × 40,000 = 0.40 J.",
                      "Incorrect — uses 20 × 10⁻⁵ instead of 20 × 10⁻⁶ (or forgets 200² = 4×10⁴).",
                    ),
                ),
                MicroDrill(
                  prompt = "A 12 V battery transfers a total charge of 4.0 × 10⁻³ C while charging an initially empty capacitor to 12 V. How much chemical energy did the battery supply, and how much is stored in the capacitor?",
                  options = listOf(
                    "Battery supplied 48 mJ; capacitor stored 48 mJ",
                    "Battery supplied 48 mJ; capacitor stored 24 mJ",
                    "Battery supplied 24 mJ; capacitor stored 12 mJ",
                    "Battery supplied 96 mJ; capacitor stored 48 mJ",
                  ),
                  correctIndex = 1,
                  hint = "Battery supplies W = Q V at full 12 V, while average capacitor p.d. during charging is ½ V!",
                  explanation = "Battery work W = Q V = (4.0 × 10⁻³) × 12 = 48 × 10⁻³ J = 48 mJ. Stored capacitor energy U = ½ Q V = 24 mJ (with the remaining 24 mJ lost as heat in connecting wires).",
                  optionExplanations =
                    listOf(
                      "Incorrect — ignores the 50% resistive heat loss during constant-voltage charging.",
                      "Correct — W_battery = QV = 48 mJ, while capacitor energy U = ½QV = 24 mJ.",
                      "Incorrect — halves the battery work QV = 48 mJ down to 24 mJ erroneously.",
                      "Incorrect — doubles both energy values beyond QV.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic12ElectrostaticsPractice.workedExamples,
      scenarios = PhysicsTopic12ElectrostaticsPractice.scenarios,
      misconceptions = PhysicsTopic12ElectrostaticsPractice.misconceptions,
      guidedPractice = PhysicsTopic12ElectrostaticsPractice.guidedPractice,
      masteryProject = PhysicsTopic12ElectrostaticsPractice.masteryProject,
      cheatSheet = PhysicsTopic12ElectrostaticsPractice.cheatSheet,
      labType = PracticalLabType.ELECTROSTATIC_CAPACITOR_LAB,
      labBrief =
        "Explore all three electrostatics & capacitor modes below: (1) Series vs Parallel Capacitor Bench (live Q, V split & energy share), (2) Parallel-Plate Dielectric & Connected-vs-Isolated Battery Trap Lab, and (3) Coulomb's Law & Point-Charge Null Point Visualizer.",
      exercises = PhysicsTopic12ElectrostaticsPractice.exercises,
    )
}
