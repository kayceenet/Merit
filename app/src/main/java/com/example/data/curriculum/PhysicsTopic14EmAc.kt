package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 14:
 * Magnetism, Electromagnetic Induction, Transformers & A.C. Circuits.
 * Closes the Magnetism & Earth's Magnetic Field syllabus gap against
 * JAMB UTME (Sections 27–29) and WAEC WASSCE (Section IV).
 */
object PhysicsTopic14EmAc {

  val lesson: Lesson =
    Lesson(
      id = "phys_14_em_ac",
      moduleId = "phys_mod_5",
      subjectId = "physics",
      title = "Magnetism, Induction, Transformers & A.C. Circuits",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 27–29 • WAEC Sec. IV Magnetism, Induction, Transformers & A.C.",
      prerequisites = listOf("phys_02_vectors", "phys_13_circuits_emf"),
      dependencySummary =
        "Connects steady current I and electrical power P = I²R (Topic 13) with magnetic fields, electromagnetic induction, AC/DC generators, national-grid transformers, and vector RLC AC resonance.",
      learningOutcomes =
        listOf(
          "Classify magnetic materials (soft iron vs hard steel), apply magnetisation/demagnetisation methods, and resolve Earth's magnetic declination and dip angle (tan δ = B_V / B_H).",
          "Determine magnetic field patterns around currents (Right-Hand Grip), compute magnetic forces (F = BIL sin θ and F = Bqv sin θ), and trace DC motor torque and cyclotron orbits.",
          "State and apply Faraday's law (E = −N ΔΦ/Δt; E = Blv sin θ) and Lenz's law (conservation of energy), and distinguish AC slip-ring generators from DC split-ring commutators.",
          "Solve ideal and non-ideal transformer ratios (V_s/V_p = N_s/N_p; η = I_s V_s / I_p V_p), explain why DC fails, identify all 4 core loss remedies, and quantify 330 kV I²R grid savings.",
          "Relate peak and RMS AC quantities (V_rms = V₀/√2), explain inductive (X_L = 2πfL) vs capacitive (X_C = 1/(2πfC)) reactances, and solve series RLC phasor impedance Z = √(R² + (X_L − X_C)²).",
          "Calculate series RLC resonance frequency f₀ = 1/(2π√LC), power factor cos φ = R/Z, and true vs apparent AC power (P = V_rms I_rms cos φ).",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 27 (Magnets & Magnetic Fields + Earth's Magnetism), Sec. 28 (Electromagnetic Induction, Generators, Inductors & Transformers) & Sec. 29 (Simple A.C. Circuits)",
          waecSection = "WAEC WASSCE Physics Sec. IV (Magnetic Fields, Electromagnetic Induction, Transformers & A.C. Circuits) + Paper 3 Neutral-Point Plotting",
          jambObjectives =
            listOf(
              "Distinguish natural/artificial magnets, permanent steel vs soft iron, magnetisation/demagnetisation, and Earth's declination, dip angle δ, and bar-magnet neutral points.",
              "Calculate magnetic force on a current-carrying wire (F = BIL sin θ) and moving charge (F = Bqv sin θ, cyclotron radius r = mv/qB) plus parallel-conductor forces.",
              "Apply Faraday's and Lenz's laws to coil flux changes and straight-rod motional EMF (E = Blv), and compare AC vs DC generators.",
              "Solve transformer turn ratios with non-100% efficiency and justify 132–330 kV national-grid step-up transmission.",
              "Compute V_rms, X_L, X_C, RLC series impedance Z, current I, voltage drops V_R/V_L/V_C, power factor cos φ, true power, and resonance frequency f₀.",
            ),
          waecObjectives =
            listOf(
              "Draw magnetic flux lines for bar magnets (including axial/equatorial neutral points), straight wires, solenoids, and two parallel conductors.",
              "State Faraday's two laws, Lenz's law (linking to energy conservation), and Fleming's Left-Hand vs Right-Hand rules clearly.",
              "List the four energy losses inside practical transformers (eddy currents, hysteresis, copper I²R, flux leakage) with exact design remedies.",
              "Sketch AC vs DC waveforms, explain RMS equivalent heating value, sketch RLC phasor triangles, and interpret resonance I–f graphs.",
            ),
          overlapSummary =
            "Both JAMB and WAEC test repulsion as the sole sure test of magnet polarity, soft iron vs hard steel uses, Earth's dip angle and neutral points, F = BIL / Bqv calculations, Lenz's law energy conservation, transformer efficiency with 4 core losses, 330 kV grid I²R savings, V₀ = √2 V_rms, Pythagorean impedance Z, true power P = I²R, and resonance f₀ = 1/(2π√LC).",
          jambSpecificFocus =
            "Rapid numerical scaling: F = BIL sin θ (note 0 N along field lines!), r = mv/(qB), transformer I_p when efficiency < 100%, grid loss ratio (10× V ⇒ 1/100 loss), Pythagoras triangles (3-4-5, 6-8-10, 5-12-13) for Z, and doubling L & C halving f₀.",
          waecSpecificFocus =
            "Paper 2 prose accuracy: domain-theory magnetisation steps, plotting compass tracing of neutral points, labelled AC slip-ring vs DC split-ring commutators, all 4 transformer energy losses & fixes, and graphical derivation of RLC phasor impedance.",
          waecPracticalFocus =
            "WAEC Paper 3 Magnetism Practicals: (1) Plotting Earth's horizontal field + bar magnet lines using a small plotting compass: align paper away from steel bench legs/wires, mark pencil dots gently, and locate symmetric neutral points (on the axial line when magnet N-pole points South, OR on the equatorial bisector flanks when N-pole points North). (2) Tangent galvanometer / deflection magnetometer: keep connecting leads twisted to cancel stray loop fields.",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 27, 28 & 29: Magnetism, Electromagnetic Induction & A.C. Circuits)",
              "WAEC WASSCE Physics Syllabus (Section IV: Magnetism, Electromagnetism, Transformers & A.C. Circuits)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Electromagnetism & Alternating Current)",
              "Nelkon, M. & Parker, P. — Advanced Level Physics (Magnetic Fields & AC Phasor Analysis)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Magnetic Flux Density (B) & Flux (Φ)",
            definition = "Flux density B (Tesla, T = Wb m⁻² = N A⁻¹ m⁻¹) measures field strength perpendicular to area; total magnetic flux Φ = B A cos θ (Weber, Wb) counts field lines cutting area A.",
            simpleMeaning = "B is how tightly packed magnetic field lines are; Φ is total lines passing through a loop.",
            examUsage = "Max flux when field lines cut perpendicular to coil plane (angle with normal θ = 0°!).",
          ),
          VocabularyEntry(
            term = "Angle of Dip (δ) & Declination",
            definition = "Angle of Dip (Inclination δ) is the angle Earth's total magnetic field vector makes with the horizontal (tan δ = B_V / B_H). Magnetic Declination is the horizontal angle between True Geographic North and Magnetic North.",
            simpleMeaning = "Dip = vertical tilt of a freely suspended needle; Declination = compass horizontal offset.",
            examUsage = "Dip δ = 0° at the magnetic equator and 90° at the magnetic poles!",
          ),
          VocabularyEntry(
            term = "Faraday's Law & Lenz's Law",
            definition = "Faraday: Magnitude of induced EMF equals rate of change of magnetic flux linkage (E = −N ΔΦ/Δt). Lenz: Induced current always produces a magnetic effect opposing the change creating it.",
            simpleMeaning = "Changing flux sparks voltage; nature fights every magnetic change to protect energy balance.",
            examUsage = "Lenz's Law is direct proof of Conservation of Energy!",
          ),
          VocabularyEntry(
            term = "Eddy Currents",
            definition = "Swirling loops of induced electric current set up inside solid bulk conductors exposed to changing magnetic flux, causing Joule heating (I²R) or electromagnetic damping.",
            simpleMeaning = "Circulating electrical whirlpools inside solid metal cores that waste heat or brake motion.",
            examUsage = "Minimized in transformers/motors by laminating the iron core with insulating varnish!",
          ),
          VocabularyEntry(
            term = "RMS Value (V_rms / I_rms)",
            definition = "Root-Mean-Square alternating value: the steady DC voltage or current that dissipates heat at the exact same average rate in a resistor as the AC wave (V_rms = V₀ / √2 ≈ 0.707 V₀).",
            simpleMeaning = "True 'effective working DC equivalent' of an oscillating AC voltage.",
            examUsage = "Nigeria's 240 V socket is V_rms; peak voltage reaches V₀ = 240 × √2 ≈ 339 V!",
          ),
          VocabularyEntry(
            term = "Inductive (X_L) & Capacitive (X_C) Reactance",
            definition = "Opposition offered to sinusoidal AC by an inductor (X_L = 2πfL, rising with frequency) or a capacitor (X_C = 1/(2πfC), falling with frequency), both measured in Ohms (Ω).",
            simpleMeaning = "Frequency-dependent AC opposition from coils (chokes high f) and capacitors (passes high f).",
            examUsage = "Inductor voltage leads I by 90° (ELI); Capacitor current leads V by 90° (ICE).",
          ),
          VocabularyEntry(
            term = "Impedance (Z) & Power Factor (cos φ)",
            definition = "Total opposition in a series RLC circuit combining resistance and net reactance orthogonally (Z = √(R² + (X_L − X_C)²)). Power factor cos φ = R / Z scales apparent VA into true Watts.",
            simpleMeaning = "Net Pythagorean AC obstacle (Z) and phase-alignment score (cos φ).",
            examUsage = "Only R dissipates true power P = I²R = V_rms I_rms cos φ; ideal L and C consume ZERO average power!",
          ),
          VocabularyEntry(
            term = "Electrical Resonance (f₀)",
            definition = "Condition in a series RLC circuit when inductive reactance equals capacitive reactance (X_L = X_C) at frequency f₀ = 1 / (2π√(LC)), making impedance minimum (Z = R) and current maximum.",
            simpleMeaning = "Exact tuning pitch where coil and capacitor opposite pushes cancel completely.",
            examUsage = "Used to select a single FM/AM station inside radio tuners!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 (CLOSES MAGNETISM & EARTH'S MAGNETIC FIELD GAP!) ─────────
          ConceptBlock(
            heading = "Magnetism, Domain Theory, Magnetisation & Earth's Magnetic Field",
            explanation =
              "**Fundamentals & Classification**: Every magnet has two inseparable poles (**North** and **South**); cutting a magnet in half always creates two complete N–S dipoles. **Like poles repel; unlike poles attract.** Because an unmagnetised iron bar also attracts either pole by magnetic induction, **REPULSION is the ONLY conclusive test for magnetism/polarity!**\n" +
                "• **Magnetic Materials**: **Ferromagnetic** metals contain microscopic aligned dipole groups called **magnetic domains** (iron, steel, nickel, cobalt, ferrites). **Soft Iron** magnetises easily and loses magnetism instantly when the field stops (**temporary magnets**: electromagnets, electric bells, transformer cores, relay armatures, **magnetic shielding/keepers**). **Hard Steel** resists magnetising and holds domain alignment strongly (**permanent magnets**: loudspeaker/compass/bar magnets). **Paramagnetic** (aluminium, platinum, O₂) attract weakly; **Diamagnetic** (copper, bismuth, water) repel slightly.\n\n" +
                "**Magnetisation & Demagnetisation**:\n" +
                "• *Magnetisation*: (1) **Electrical method** (best/strongest — place steel inside a solenoid carrying **steady DC**, polarity fixed by Right-Hand Grip rule); (2) **Single / Divided Touch** stroking with a permanent magnet; (3) **Hammering** while aligned along the magnetic North–South meridian.\n" +
                "• *Demagnetisation*: Scramble domain alignment by (1) Slowly withdrawing the magnet from a solenoid carrying **Alternating Current (AC)** pointing East–West; (2) **Heating** above its Curie temperature (`~770 °C` for iron) until red hot; (3) **Dropping or hammering** while aligned **East–West**.\n\n" +
                "**Earth's Magnetic Field & Neutral Points**: Earth acts like a giant tilted bar magnet with a Magnetic South pole sitting near Geographic North (that's why a compass's N-pole points North!).\n" +
                "• **Angle of Declination (θ)**: Horizontal angle between **True Geographic North** and **Magnetic North**.\n" +
                "• **Angle of Dip / Inclination (δ)**: Vertical angle made by a freely suspended dip needle with the horizontal: **`B_H = B_E cos δ`**, **`B_V = B_E sin δ`**, **`tan δ = B_V / B_H`**, **`B_E = √(B_H² + B_V²)`**. At the **magnetic equator**, `δ = 0°` (`B_V = 0`, needle flat horizontal); at the **magnetic poles**, `δ = 90°` (`B_H = 0`, needle strictly vertical!).\n" +
                "• **Neutral Points (Net B = 0)**: Points where the bar magnet's horizontal field cancels Earth's horizontal field `B_H`:\n" +
                "  1. Bar magnet N-pole pointing **North** (`N → N`): **Two neutral points lie on the EQUATORIAL perpendicular bisector flanks** (East & West sides).\n" +
                "  2. Bar magnet N-pole pointing **South** (`N → S`): **Two neutral points lie along the AXIAL line** (ahead of N-pole & behind S-pole).",
            keyFormula = "B_E = \\sqrt{B_H^2 + B_V^2}   |   \\tan\\delta = \\frac{B_V}{B_H}   |   B_H = B_E\\cos\\delta",
            examTip =
              "Classic JAMB/WAEC trap: If a magnet's **N-pole points Geographic NORTH**, the neutral points sit on the **EAST–WEST flanks (equatorial line)**; if its **N-pole points SOUTH**, neutral points lie along the **NORTH–SOUTH axis**! And **AC coil withdrawal** demagnetises cleanly, whereas **DC coil** magnetises!",
            mechanismWhyHow =
              "Why does placing soft iron keepers across a horseshoe magnet preserve it? Keepers complete a closed loop of magnetic flux through low-reluctance iron so free poles do not push backwards against internal domains and self-demagnetise!",
            examIntelligence =
              "Closes the JAMB Sec. 27 & WAEC Magnetism + Earth's Magnetic Field syllabus gap completely: test-for-polarity (repulsion), soft iron vs steel, AC vs DC coil rules, `tan δ = B_V / B_H`, equator vs pole dip `δ`, and axial vs equatorial neutral-point geometry.",
            recap =
              "Repulsion = sole sure test. Soft iron = temporary (cores/keepers); Hard steel = permanent. DC solenoid magnetises; AC solenoid withdrawal + East–West hammering/heating demagnetises. tan δ = B_V / B_H; neutral points are equatorial when N→N, axial when N→S.",
            keyDistinctions =
              listOf(
                "Repulsion (proves both bars are permanently magnetised) vs Attraction (occurs even with unmagnetised soft iron by induction).",
                "Soft iron (high permeability, low retentivity → temporary electromagnet/transformer cores) vs Hard steel (high retentivity → permanent magnets).",
                "Angle of Declination (horizontal compass azimuth error vs true North) vs Angle of Dip δ (vertical tilt tan δ = B_V/B_H).",
                "N-pole pointing North (equatorial neutral points) vs N-pole pointing South (axial neutral points).",
              ),
            examTestAngles =
              listOf(
                "Identify which test conclusively proves an iron rod is already a magnet (repulsion of at least one end).",
                "Distinguish methods/orientations that demagnetise (AC solenoid, E–W hammering, red heat) vs magnetise (DC solenoid).",
                "Calculate resultant Earth field B_E or dip angle δ from horizontal B_H and vertical B_V components.",
                "Predict exact positions of neutral points when a bar magnet lies in the magnetic meridian.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "At a survey site in northern Nigeria, Earth's horizontal magnetic flux density is B_H = 3.0 × 10⁻⁵ T and the vertical component is B_V = 4.0 × 10⁻⁵ T. What is the magnitude of the total Earth magnetic field B_E and the relation for dip angle δ?",
                  options = listOf(
                    "B_E = 5.0 × 10⁻⁵ T and tan δ = 3/4",
                    "B_E = 5.0 × 10⁻⁵ T and tan δ = 4/3",
                    "B_E = 7.0 × 10⁻⁵ T and tan δ = 4/3",
                    "B_E = 1.0 × 10⁻⁵ T and cos δ = 4/5",
                  ),
                  correctIndex = 1,
                  hint = "B_H and B_V are perpendicular components: apply Pythagoras B_E = √(B_H² + B_V²) and remember dip δ is measured from the HORIZONTAL (tan δ = opposite / adjacent = B_V / B_H)!",
                  explanation = "Since B_H and B_V are orthogonal, B_E = √(3.0² + 4.0²) × 10⁻⁵ = 5.0 × 10⁻⁵ T. Because dip angle δ is measured downward from the horizontal, tan δ = B_V / B_H = 4.0 / 3.0 = 4/3 (δ ≈ 53.1°).",
                  optionExplanations =
                    listOf(
                      "Incorrect — computes tan δ inverted as B_H / B_V instead of B_V / B_H.",
                      "Correct — 3-4-5 right triangle gives B_E = 5.0 × 10⁻⁵ T and tan δ = B_V / B_H = 4/3.",
                      "Incorrect — adds orthogonal field components arithmetically (3 + 4 = 7) instead of vector Pythagoras.",
                      "Incorrect — subtracts components instead of combining vectors at 90°.",
                    ),
                ),
                MicroDrill(
                  prompt = "A student places a bar magnet flat on drawing paper inside Earth's magnetic meridian with its North pole pointing toward Geographic NORTH. Where will the two magnetic neutral points (B_net = 0) appear?",
                  options = listOf(
                    "Both along the magnet's North–South axial line outside the two ends",
                    "Both symmetrically on the East and West sides along the perpendicular bisector (equatorial line)",
                    "Only at the geometric centre inside the magnet",
                    "There are no neutral points unless an AC coil surrounds the paper",
                  ),
                  correctIndex = 1,
                  hint = "A magnet's field lines leave its N-pole and loop back to its S-pole OUTSIDE the magnet pointing Southward along its flanks—cancelling Earth's Northward B_H!",
                  explanation = "Along the side flanks (equatorial perpendicular bisector), a bar magnet's external field lines travel from N to S—pointing Geographic SOUTH, directly opposite Earth's horizontal field B_H (which points Geographic NORTH). Thus exact cancellation occurs at two symmetric points on the East–West flanks!",
                  optionExplanations =
                    listOf(
                      "Incorrect — axial neutral points occur only when the magnet's N-pole points Geographic SOUTH.",
                      "Correct — when N points North, external side-flank flux points South to oppose Earth's Northward B_H symmetrically.",
                      "Incorrect — inside the magnet B is strongest; neutral points lie outside on the paper.",
                      "Incorrect — neutral points always form where magnet flux opposes Earth's horizontal component.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Magnetic Fields of Electric Currents & Lorentz Force (F = BIL, F = Bqv)",
            explanation =
              "**Fields Created by Currents (Oersted's Discovery)**:\n" +
                "• **Straight Wire**: Concentric circular field lines; **Maxwell's Right-Hand Grip Rule** — grip wire with right thumb pointing along conventional current `I`, curled fingers show magnetic field **B** direction. (`B = μ₀ I / (2π r)` — weakens inversely with distance `r`).\n" +
                "• **Solenoid**: Uniform strong internal field lines like a bar magnet (`B ∝ n I` where `n` = turns per metre, boosted hugely by inserting a **soft iron core**). **Polarity Rule**: looking end-on at a coil face, current flowing **Anti-clockwise = NORTH pole** (arrows form `'N'`), **Clockwise = SOUTH pole** (arrows form `'S'`).\n" +
                "• **Parallel Conductors**: Wires carrying current in the **SAME direction ATTRACT**; currents in **OPPOSITE directions REPEL**! (Wait: remember electric charges of the same sign repel, while parallel currents in the same direction *attract* — this force defines the **Ampere**!).\n\n" +
                "**Force on Moving Charges & Wires (Motor Principle)**:\n" +
                "• **Current-carrying wire**: **`F = B I L sin θ`** (zero force when wire runs *parallel* to B, `θ = 0°` or `180°`; maximum `BIL` when *perpendicular*, `θ = 90°`). Use **Fleming's Left-Hand (Motor) Rule**: Thu**m**b = **M**otion/Force, **F**irst finger = **F**ield (`N → S`), **Se**cond finger = **C**urrent (`+ → −`).\n" +
                "• **Moving Charge (Lorentz Force)**: **`F = B q v sin θ`**. Because magnetic force stays strictly perpendicular to velocity `v`, **a steady magnetic field NEVER changes a particle's speed or kinetic energy** (does ZERO work!) — it bends the particle into a **uniform circle** of radius **`r = m v / (q B)`** (`Bqv = mv²/r`).\n" +
                "• **DC Electric Motor & Moving-Coil Galvanometer**: Opposite sides of a rectangular coil experience a turning couple `τ = B A N I cos θ`. In a **DC motor**, a **split-ring commutator** reverses coil current every half-turn so torque stays one-way; in a **moving-coil galvanometer**, radial curved poles + soft-iron core give linear scale deflection `θ ∝ I`.",
            keyFormula = "F = B I L \\sin\\theta   |   F = B q v \\sin\\theta   |   r = \\frac{m v}{q B}",
            examTip =
              "Keep **Fleming's Left-Hand Rule** for **MOTORS** (current supplied → force produced) and **Right-Hand Rule** for **GENERATORS** (motion supplied → current induced). Also NEVER confuse *parallel same-direction currents* (**ATTRACT**) with *same-sign static charges* (**REPEL**)!",
            mechanismWhyHow =
              "Why do two parallel wires carrying same-direction currents pull together? Between the wires, their circular magnetic fields point in opposite directions and partly cancel (weak field), whereas outside both wires they reinforce (strong field)—elastic field lines squeeze the wires inward!",
            examIntelligence =
              "Standard JAMB calculations use `F = BIL sin θ` (checking `sin 30° = 0.5` or `θ = 0° ⇒ 0 N`), cyclotron radius `r = mv/(qB)` for alpha vs proton vs electron, parallel wire attraction/repulsion, and radial poles in moving-coil meters.",
            recap =
              "Right-Hand Grip maps current fields; Left-Hand Fleming gives motor force F = BIL sin θ; Right-Hand gives generator current. Parallel currents: Like Attract, Unlike Repel. Steady B does zero work on charge q (circular radius r = mv/qB).",
            keyDistinctions =
              listOf(
                "Fleming's Left-Hand Rule (Motor: electrical input → mechanical force) vs Fleming's Right-Hand Rule (Generator: mechanical motion → induced current).",
                "Parallel currents: SAME direction = Attract (unlike static charges!) vs OPPOSITE directions = Repel.",
                "Angle θ = 0° (wire parallel to B ⇒ F = 0 N!) vs θ = 90° (wire perpendicular to B ⇒ F_max = BIL).",
                "Steady Magnetic Field B on moving charge (deflects trajectory perpendicularly, speed & KE stay constant) vs Electric Field E (accelerates speed & changes KE).",
              ),
            examTestAngles =
              listOf(
                "Calculate F = B I L sin θ when angle is 0°, 30°, or 90°, or find flux density B from F/(IL).",
                "Identify clockwise (S) vs anti-clockwise (N) solenoid end polarity.",
                "Predict whether two parallel DC busbars attract or repel.",
                "Explain circular deflection r = mv/(qB) and constant kinetic energy in uniform B-field.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A straight copper conductor of length 0.80 m carries a steady current of 5.0 A at an angle of 30° to a uniform 0.40 T magnetic field. What magnetic force acts on the conductor?",
                  options = listOf("0.80 N", "1.39 N", "1.60 N", "0.00 N"),
                  correctIndex = 0,
                  hint = "Apply F = B I L sin θ with θ = 30° (sin 30° = 0.5)!",
                  explanation = "F = B I L sin 30° = 0.40 × 5.0 × 0.80 × 0.50 = 0.80 N.",
                  optionExplanations =
                    listOf(
                      "Correct — 0.40 × 5.0 × 0.80 × 0.5 = 0.80 N.",
                      "Incorrect — uses cos 30° (0.866) instead of sin 30° (0.50) from F = BIL sin θ.",
                      "Incorrect — omits sin 30° altogether (computes full perpendicular force 1.60 N).",
                      "Incorrect — force is only zero when wire runs parallel to B (θ = 0° or 180°).",
                    ),
                ),
                MicroDrill(
                  prompt = "Two long parallel copper busbars inside a substation are mounted 5 cm apart and carry large steady DC currents flowing in the SAME direction. What mechanical force acts between them, and how does a proton entering perpendicular to a uniform B-field move?",
                  options = listOf(
                    "Busbars repel each other; the proton accelerates linearly along B at increasing speed",
                    "Busbars attract each other; the proton follows a circular path at constant speed",
                    "Busbars exert zero force; the proton stops dead immediately",
                    "Busbars attract each other; the proton slows to rest by Lenz heating",
                  ),
                  correctIndex = 1,
                  hint = "Opposite magnetic fields between same-direction wires weaken B in the gap causing attraction; magnetic force F = Bqv always stays 90° to v!",
                  explanation = "Parallel conductors carrying currents in the SAME direction ATTRACT (weakened B between them). On a proton perpendicular to uniform B, Lorentz force Bqv acts strictly radially as centripetal force, curving it into a circle at constant kinetic energy/speed.",
                  optionExplanations =
                    listOf(
                      "Incorrect — reverses parallel-current rule (same-direction currents attract!) and ignores perpendicular Lorentz deflection.",
                      "Correct — like parallel currents attract, and perpendicular F = Bqv produces uniform circular motion at constant speed.",
                      "Incorrect — current-carrying wires interact strongly and moving charges feel F = Bqv.",
                      "Incorrect — steady B does zero mechanical work on the proton so speed remains unchanged.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Electromagnetic Induction: Faraday's Law, Lenz's Law & Generators",
            explanation =
              "**How Motion Creates Electricity**: Merely holding a strong magnet stationary inside a coil produces **ZERO** current! An EMF is induced **ONLY while magnetic flux linkage (`N Φ = N B A cos θ`) is actively changing** (moving the magnet, rotating the coil, or varying current in a nearby coil).\n" +
                "• **Faraday's Law**: Induced EMF magnitude is directly proportional to the rate of change of magnetic flux linkage:\n" +
                "  **`E = −N ΔΦ / Δt = −N Δ(B A cos θ) / Δt`**.\n" +
                "• **Motional EMF (Straight Rod Sweeping Field)**: **`E = B l v sin θ`** (derived from `ΔΦ/Δt = B (l v Δt) / Δt`). Example: an aircraft wingtips' metal span cutting Earth's vertical magnetic field `B_V` develops p.d. `B_V l v`!\n" +
                "• **Lenz's Law & Energy Conservation**: The minus sign (`−`) in Faraday's law represents **Lenz's Law**: the direction of any induced EMF/current **always opposes the change producing it**. Push a magnet's N-pole *into* a coil → that coil face becomes a **North pole** to push back! Pull the N-pole *out* → that coil face turns **South** to pull it back! You must therefore do mechanical work against that opposing force—that mechanical work converts cleanly into electrical energy (**Conservation of Energy**!).\n" +
                "• **AC Generator vs DC Generator**: Rotating a coil of `N` turns and area `A` at angular speed `ω = 2πf` inside uniform field `B` generates sinusoidal AC via **two continuous SLIP RINGS**: **`e = N B A ω sin(ω t) = E₀ sin(ω t)`** (note: peak EMF `E₀ = N B A ω` occurs when the coil plane lies **PARALLEL** to B lines—maximum flux *cutting* rate even though instantaneous flux Φ is zero!). Replacing slip rings with a **split-ring commutator** flips external connections every half-cycle, converting the output into pulsating one-way **DC**.\n" +
                "• **Motor Back EMF**: As a spinning DC motor cuts flux lines, it acts simultaneously as a generator producing a **Back EMF (`E_b`)** opposing supply `V`: **`V − E_b = I_a R_a`**. That's why motors draw huge starting surge current (`E_b = 0` when jammed/starting) and smaller steady current once spinning fast!",
            keyFormula = "E = -N\\frac{\\Delta\\Phi}{\\Delta t}   |   E = B l v \\sin\\theta   |   E_0 = N B A \\omega   |   V - E_{\\text{back}} = I_a R_a",
            examTip =
              "Students constantly mix up **max flux vs max EMF** in a rotating generator coil: when the coil plane is **PARALLEL** to field lines (`Φ = 0`), its wires cut across B at **90°** so **induced EMF is MAXIMUM (`E₀`)**! When coil plane is **PERPENDICULAR** (`Φ = max`), wires slide along B so **EMF = 0**!",
            mechanismWhyHow =
              "What happens if you drop a strong bar magnet down a thick copper tube vs a plastic tube? Falling through copper induces circular **Eddy currents** inside the copper walls; by Lenz's law, those currents oppose the magnet's motion downward, slowing it dramatically to gentle terminal descent!",
            examIntelligence =
              "Both JAMB and WAEC test `E = N ΔΦ/Δt`, `E = Blv`, Lenz's law polarity on entering/leaving coils, AC slip-rings vs DC split-ring commutators, why eddy currents slow moving aluminium/copper discs, and why a stalled motor burns out (`E_back = 0`).",
            recap =
              "Induction requires CHANGING flux: E = −N ΔΦ/Δt and E = Blv. Lenz's law enforces energy conservation. AC alternator uses 2 slip rings (e = E₀ sin ωt, E₀ max when coil is parallel to B); DC dynamo uses 1 split-ring commutator. Back EMF limits running motor current.",
            keyDistinctions =
              listOf(
                "Flux maximum (coil perpendicular to B ⇒ E = 0) vs Induced EMF maximum (coil parallel to B ⇒ dΦ/dt = maximum).",
                "AC Generator (2 full continuous slip rings + carbon brushes) vs DC Generator / Motor (1 split-ring commutator).",
                "Stalled DC motor (E_back = 0 ⇒ huge destructive current I = V/R_a) vs Free-running motor (E_back ≈ V ⇒ small current).",
                "Fleming's Right-Hand Rule (Generator polarity) vs Lenz's Law (Solenoid approach/withdrawal pole polarity).",
              ),
            examTestAngles =
              listOf(
                "Compute average induced EMF from coil flux change ΔΦ in time Δt or conductor speed v across B.",
                "Predict clockwise/anti-clockwise induced current when pushing or pulling a magnet pole near a coil.",
                "Identify structural difference between AC and DC dynamos (slip rings vs split-ring commutator).",
                "Explain why eddy-current electromagnetic braking damps a swinging copper pendulum immediately.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 400-turn flat rectangular coil of area 0.025 m² sits perpendicular to a 0.60 T magnetic field. The field is smoothly reduced to zero in 0.15 s. What average EMF is induced across the coil?",
                  options = listOf("40 V", "6.0 V", "0.10 V", "160 V"),
                  correctIndex = 0,
                  hint = "Find flux per turn Φ₁ = B × A first; then calculate E = N (Φ₁ − 0) / Δt!",
                  explanation = "Initial flux per turn Φ₁ = B A = 0.60 × 0.025 = 0.015 Wb. With Φ₂ = 0 in Δt = 0.15 s: E = N ΔΦ / Δt = 400 × (0.015 / 0.15) = 400 × 0.10 = 40.0 V.",
                  optionExplanations =
                    listOf(
                      "Correct — Φ = 0.015 Wb and N ΔΦ / Δt = 400 × 0.015 / 0.15 = 40 V.",
                      "Incorrect — omits turns N = 400 properly or misplaces decimal by dividing by 1.5.",
                      "Incorrect — calculates ΔΦ / Δt for a single turn only (forgets × 400 turns!).",
                      "Incorrect — multiplies or divides incorrectly by 0.25 instead of 0.15 s.",
                    ),
                ),
                MicroDrill(
                  prompt = "When the South pole of a strong bar magnet is pulled rapidly AWAY from the front face of a closed stationary coil, what magnetic polarity develops on that front coil face, and what law explains it?",
                  options = listOf(
                    "South pole develops (to repel) — Ohm's law",
                    "North pole develops (to attract & oppose the withdrawal) — Lenz's law",
                    "No pole forms because leaving magnets reduce flux to zero",
                    "North pole develops (to push the magnet away faster) — Joule's law",
                  ),
                  correctIndex = 1,
                  hint = "By Lenz's law, the coil opposes whatever you do: since you are pulling the South pole AWAY, the coil tries to pull it BACK!",
                  explanation = "Lenz's law states that induced current opposes the change producing it. Pulling a South pole away triggers an opposite **North pole** on the near coil face to attract the retreating South pole and oppose separation, upholding Conservation of Energy.",
                  optionExplanations =
                    listOf(
                      "Incorrect — creating a South pole would repel and accelerate the retreating magnet for free, violating energy conservation.",
                      "Correct — opposing the retreating S-pole creates an attractive N-pole on the front face by Lenz's law.",
                      "Incorrect — decreasing flux ΔΦ/Δt < 0 induces just as strong an EMF as increasing flux.",
                      "Incorrect — N attracts S rather than pushing it away, and Joule's law concerns heat I²Rt.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Transformers, Core Energy Losses & High-Voltage Grid Transmission",
            explanation =
              "**Mutual Induction & Transformer Equations**: A transformer transfers AC electrical energy from a **Primary coil (`N_p` turns)** to a **Secondary coil (`N_s` turns)** linked magnetically through a **laminated soft-iron core**. Because mutual induction depends on *changing* magnetic flux (`E = −N dΦ/dt`), **a transformer ONLY works on Alternating Current (AC) or pulsing DC—connecting steady battery DC induces ZERO steady output and risks overheating the low-resistance primary coil!**\n" +
                "• **Turns & Voltage Ratio**: **`V_s / V_p = N_s / N_p`**.\n" +
                "  - **Step-Up (`N_s > N_p`)**: boosts Voltage UP (`V_s > V_p`), drops Current DOWN (`I_s < I_p`).\n" +
                "  - **Step-Down (`N_s < N_p`)**: drops Voltage DOWN (`V_s < V_p`), boosts Current UP (`I_s > I_p`).\n" +
                "• **Ideal vs Non-Ideal Efficiency (`η`)**:\n" +
                "  - **100% Ideal ONLY**: `P_out = P_in ⇒ V_s I_s = V_p I_p ⇒ I_s / I_p = N_p / N_s`.\n" +
                "  - **Real Transformer (`η < 100%`)**: **`η = (P_out / P_in) × 100% = (I_s V_s) / (I_p V_p) × 100%`**. Solve `P_in = P_out / η`, then compute `I_p = P_in / V_p` (**NEVER** assume `I_s / I_p = N_p / N_s` when `η < 100%`!).\n\n" +
                "**The 4 WAEC Core Losses & Exact Engineering Remedies**:\n" +
                "1. **Eddy Current Heating**: swirling currents in the iron core → fixed by **laminating** the core into thin sheets separated by insulating varnish.\n" +
                "2. **Hysteresis Loss**: energy wasted flipping magnetic domains 50 times/second → fixed by using **soft iron** (narrow hysteresis loop).\n" +
                "3. **Copper (Joule `I²R`) Heating**: coil resistance loss → fixed by winding coils with **thick low-resistance copper wire**.\n" +
                "4. **Magnetic Flux Leakage**: field lines escaping air gaps → fixed by winding primary and secondary **tightly on top of each other on a closed E/shell core**.\n\n" +
                "**High-Voltage Power Transmission**: Transmitting power `P = V I` across long lines of cable resistance `R_c` loses heat **`P_loss = I² R_c = (P / V)² R_c`**. Stepping transmission voltage UP `10×` cuts current `I` by `10×` and slashes cable heat waste by **`10² = 100×`**!",
            keyFormula = "\\frac{V_s}{V_p} = \\frac{N_s}{N_p}   |   \\eta = \\frac{I_s V_s}{I_p V_p}\\times 100\\%   |   P_{\\text{loss}} = I^2 R_{\\text{cable}} = \\left(\\frac{P}{V}\\right)^2 R_{\\text{cable}}",
            examTip =
              "Two favourite traps: (1) If efficiency `η = 80%`, `I_s / I_p` is **NOT** `N_p / N_s`! Find `P_in = P_out / 0.80` first, then `I_p = P_in / V_p`. (2) Why laminate? To cut **eddy currents** — NOT hysteresis (that's soft iron)!",
            mechanismWhyHow =
              "Why are transformers bulky and absent inside DC battery packs unless paired with an inverter? Steady DC keeps core flux constant after initial switch-on (`dΦ/dt = 0`), so no secondary EMF induces; an inverter must rapidly switch DC back and forth into AC first!",
            examIntelligence =
              "High-yield WAEC Paper 2 & JAMB topic: every exam tests laminated core vs soft iron vs thick copper, non-ideal transformer current `I_p`, DC input output = 0 V, and `I²R` grid step-up calculations.",
            recap =
              "Transformers need changing AC (zero output on steady DC). Vs/Vp = Ns/Np; always compute real current via η = P_out/P_in. Fixes: Laminations→Eddy, Soft iron→Hysteresis, Thick wire→Copper I²R, Closed concentric coils→Flux leakage. High-V grid slashes I²R.",
            keyDistinctions =
              listOf(
                "Ideal transformer (Is/Ip = Np/Ns holds) vs Non-ideal transformer η < 100% (must use η = IsVs / IpVp!).",
                "Core lamination (stops Eddy currents) vs Soft iron core (cuts Hysteresis loss) vs Thick copper wire (cuts I²R winding loss).",
                "Grid line power loss (P_loss = I²R_cable, NOT V²/R_cable where V is line voltage!).",
              ),
            examTestAngles =
              listOf(
                "Calculate primary current I_p for an 80–90% efficient step-down transformer feeding a known bulb/heater.",
                "Match each of the 4 transformer energy losses cleanly to its exact engineering fix.",
                "Explain why feeding 12 V steady DC into a step-up transformer yields 0 V at the secondary.",
                "Compute percentage power loss saved by stepping transmission voltage from 11 kV to 330 kV.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 240 V to 12 V step-down transformer has an efficiency of 80% and supplies a 12 V, 48 W floodlight continuously. What steady current flows in the 240 V primary coil?",
                  options = listOf("0.20 A", "0.25 A", "4.0 A", "5.0 A"),
                  correctIndex = 1,
                  hint = "Find input power P_in = P_out / 0.80 first (never assume Is/Ip = Np/Ns when η < 100%!), then calculate I_p = P_in / V_p!",
                  explanation = "Output power P_out = 48 W. Because efficiency η = 0.80, primary input power P_in = 48 / 0.80 = 60 W. Therefore primary current I_p = P_in / V_p = 60 / 240 = 0.25 A.",
                  optionExplanations =
                    listOf(
                      "Incorrect — assumes 100% ideal efficiency (48 / 240 = 0.20 A), ignoring the 20% core/winding loss!",
                      "Correct — P_in = 48 / 0.80 = 60 W ⇒ I_p = 60 / 240 = 0.25 A.",
                      "Incorrect — calculates the SECONDARY current I_s = 48 / 12 = 4.0 A instead of primary I_p.",
                      "Incorrect — applies 4.0 / 0.80 wrongly to secondary current.",
                    ),
                ),
                MicroDrill(
                  prompt = "Why do electrical transformer engineers build the iron core out of thin insulated silicon-steel sheets pressed together instead of one solid forged iron block?",
                  options = listOf(
                    "To lower copper resistance in the secondary windings",
                    "To eliminate magnetic hysteresis completely",
                    "To increase electrical resistance across the core and break up circulating eddy currents",
                    "To convert alternating current smoothly into steady DC",
                  ),
                  correctIndex = 2,
                  hint = "Induced EMF drives swirling loops inside bulk iron unless thin varnished insulation slices block the loop paths!",
                  explanation = "Laminating the core into thin varnished sheets interrupts large closed conducting paths across the iron block, drastically raising cross-core resistance and curbing circulating Eddy current I²R heat losses.",
                  optionExplanations =
                    listOf(
                      "Incorrect — copper I²R heating occurs in the wire windings and is fixed using thicker copper wire, not core sheets.",
                      "Incorrect — hysteresis is minimized by choosing soft ferromagnetic iron/silicon-steel, not by slicing.",
                      "Correct — thin insulated laminations confine and shrink swirling Eddy current loops.",
                      "Incorrect — transformers remain strictly AC devices; diodes rectify AC to DC.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "A.C. Waveforms, RMS Values & Pure R, L, C Reactance (ELI the ICEman)",
            explanation =
              "**Alternating Waveforms (`V = V₀ sin ωt`)**: Unlike flat DC, Nigerian mains voltage reverses polarity 100 times per second (**frequency `f = 50 Hz`**, period `T = 1/50 = 0.020 s`, angular frequency `ω = 2πf = 100π rad/s`).\n" +
                "• **Root-Mean-Square (`V_rms`, `I_rms`)**: Because average sinusoidal voltage over one cycle is zero, AC meters read the **RMS value** — the steady DC value yielding identical thermal power (`P = I_rms² R`):\n" +
                "  **`V_rms = V₀ / √2 ≈ 0.707 V₀`**   and   **`I_rms = I₀ / √2`**  ⇒  **`V₀ = √2 V_rms ≈ 1.414 V_rms`**.\n" +
                "  So a standard `240 V` domestic socket reaches peak voltage `240 × √2 ≈ 339 V` twice every cycle!\n\n" +
                "**How Pure R, Pure L, and Pure C Respond to AC (`I = I₀ sin ωt`)**:\n" +
                "1. **Pure Resistor (`R`)**: `V_R` and `I` rise and fall **IN PHASE (`φ = 0°`)**. Opposition `R` is independent of frequency `f`; average power dissipated = `I_rms² R`.\n" +
                "2. **Pure Inductor (`L`, Henries H)**: Opposes changing current by self-induction (`e = −L dI/dt`), making **Voltage `V_L` LEAD Current `I` by 90° (`π/2` rad)** (**ELI**: `E` before `I` with `L`). **Inductive Reactance**:\n" +
                "   **`X_L = ω L = 2 π f L`** (in Ohms). At **DC (`f = 0`)**, `X_L = 0 Ω` (passes DC easily); as **`f` rises, `X_L` increases linearly** (chokes high frequencies!).\n" +
                "3. **Pure Capacitor (`C`, Farads F)**: Plates must build charge before voltage climbs, making **Current `I` LEAD Voltage `V_C` by 90° (`π/2` rad)** (**ICE**: `I` before `E` with `C`). **Capacitive Reactance**:\n" +
                "   **`X_C = 1 / (ω C) = 1 / (2 π f C)`** (in Ohms). At **DC (`f = 0`)**, `X_C = ∞` (blocks steady DC completely!); as **`f` rises, `X_C` drops hyperbolically** (passes high frequencies easily!).\n" +
                "• **Zero Average Power in Ideal L and C**: Because `V` and `I` sit 90° out of phase (`cos 90° = 0`), a pure inductor or capacitor swaps energy back and forth with the source each quarter-cycle and wastes **ZERO average heat power**!",
            keyFormula = "V_{\\text{rms}} = \\frac{V_0}{\\sqrt{2}}   |   X_L = 2\\pi f L   |   X_C = \\frac{1}{2\\pi f C}",
            examTip =
              "Use **`ELI the ICEman`** to never miss a phase question: **L** → **E** (EMF) leads **I** by 90°; **C** → **I** leads **E** by 90°. And remember **`X_C` needs capacitance strictly in FARADS** — `1 μF = 10⁻⁶ F`!",
            mechanismWhyHow =
              "Why does a capacitor block steady DC completely yet let an AC lamp connected in series glow continuously? Even though electrons never jump across the dielectric gap, AC surges charge onto one plate and off the other 100 times per second, driving continuous oscillating current through the bulb!",
            examIntelligence =
              "JAMB regularly asks students to extract `V₀`, `f`, and `V_rms` directly from an equation like `V = 200√2 sin(100π t)`, compute `X_L` or `X_C` in `Ω`, and predict brightness changes when frequency rises in a coil-or-capacitor series lamp circuit.",
            recap =
              "V_rms = V₀/√2; ω = 2πf. R: in phase. Inductor (X_L = 2πfL): V leads I by 90°, passes DC, blocks high f. Capacitor (X_C = 1/2πfC): I leads V by 90°, blocks DC, passes high f. Ideal L and C dissipate ZERO average power.",
            keyDistinctions =
              listOf(
                "Peak amplitude V₀ (maximum crest value) vs RMS value V₀/√2 (meter reading & power calculation value).",
                "Inductive reactance X_L ∝ f (increases linearly with frequency) vs Capacitive reactance X_C ∝ 1/f (falls as frequency rises).",
                "DC passage: Pure Inductor passes DC easily (X_L = 0) vs Capacitor blocks steady DC completely (X_C = ∞).",
                "Phase shift: Resistor 0° vs Inductor (V leads I by 90°) vs Capacitor (I leads V by 90°).",
              ),
            examTestAngles =
              listOf(
                "Extract f, ω, V₀, and V_rms directly from V = V₀ sin(ωt) equations.",
                "Calculate X_L = 2πfL or X_C = 1/(2πfC) keeping mH = 10⁻³ H and μF = 10⁻⁶ F.",
                "Predict whether a bulb in series with L vs C grows brighter or dimmer when supply frequency f increases.",
                "State average power dissipated in a pure inductor or pure capacitor (strictly 0 W!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An alternating voltage supplied to a heater is given by V = 200√2 sin(100π t) volts. What are its frequency f and RMS voltage V_rms?",
                  options = listOf(
                    "f = 100 Hz and V_rms = 282.8 V",
                    "f = 50 Hz and V_rms = 200 V",
                    "f = 50 Hz and V_rms = 282.8 V",
                    "f = 100π Hz and V_rms = 200 V",
                  ),
                  correctIndex = 1,
                  hint = "Match against V = V₀ sin(2π f t): set 2π f = 100π and divide peak V₀ = 200√2 by √2!",
                  explanation = "Comparing V = 200√2 sin(100π t) with V₀ sin(2πft): ω = 2πf = 100π ⇒ f = 50 Hz, and V_rms = V₀ / √2 = (200√2) / √2 = 200 V.",
                  optionExplanations =
                    listOf(
                      "Incorrect — omits the 2 factor in ω = 2πf (100π / 2π = 50 Hz, not 100 Hz) and reads V₀ instead of V_rms.",
                      "Correct — 2πf = 100π gives f = 50 Hz, and (200√2)/√2 gives V_rms = 200 V.",
                      "Incorrect — finds f = 50 Hz correctly but leaves V₀ = 282.8 V without dividing by √2.",
                      "Incorrect — treats angular frequency ω = 100π rad/s as frequency in Hertz.",
                    ),
                ),
                MicroDrill(
                  prompt = "An incandescent lamp is wired in series with a pure capacitor C across a variable-frequency AC generator keeping peak voltage constant. If you DOUBLE the AC frequency f (at moderate reactance), what happens to X_C and lamp brightness?",
                  options = listOf(
                    "X_C doubles and the lamp dims",
                    "X_C halves and the lamp glows brighter",
                    "X_C stays unchanged because capacitance C is constant",
                    "X_C becomes infinite so the lamp turns off completely",
                  ),
                  correctIndex = 1,
                  hint = "Recall X_C = 1 / (2 π f C): higher frequency lets plates charge and discharge twice as rapidly!",
                  explanation = "Because X_C = 1 / (2πfC) is inversely proportional to frequency f, doubling f HALVES the capacitive reactance X_C, decreasing total circuit impedance and driving MORE current through the lamp so it glows brighter.",
                  optionExplanations =
                    listOf(
                      "Incorrect — describes an inductor (X_L = 2πfL), not a capacitor!",
                      "Correct — doubling f halves X_C = 1/(2πfC), lowering opposition and boosting current.",
                      "Incorrect — C stays constant, NOT its AC reactance X_C = 1/(2πfC).",
                      "Incorrect — X_C → ∞ only as f → 0 (DC), never as f rises.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Series R–L–C Impedance (Z), Phasor Triangle & AC Power Factor",
            explanation =
              "**Why Voltages in Series AC Do NOT Add Arithmetically**: In a series R–L–C loop, the same current `I` flows through all three parts, but `V_L` points **+90° UP** (`+y`), `V_C` points **−90° DOWN** (`−y`), and `V_R` points **0° RIGHT** (`+x`). Because `V_L` and `V_C` point in *exact opposite directions*, they subtract (`V_L − V_C`) first, then add to `V_R` by **Pythagoras**:\n" +
                "• **Source Voltage**: **`V_rms = √(V_R² + (V_L − V_C)²)`**  (This explains why AC voltmeters across R, L, and C can read 120 V, 200 V, 40 V individually—totalling 360 V—across just a 200 V source!)\n" +
                "• **Impedance (`Z`)**: Dividing through by `I` yields the fundamental **Impedance Triangle**:\n" +
                "  **`Z = √(R² + (X_L − X_C)²)`**   and   **`I_rms = V_rms / Z`**.\n" +
                "• **Phase Angle (`φ`)**: **`tan φ = (X_L − X_C) / R = (V_L − V_C) / V_R`** and **`cos φ = R / Z = V_R / V_rms`**.\n" +
                "  - If `X_L > X_C`: circuit is *inductive* (Source voltage **leads** current by `+φ`).\n" +
                "  - If `X_C > X_L`: circuit is *capacitive* (Current **leads** source voltage).\n\n" +
                "**True Power vs Apparent Power & Power Factor (`cos φ`)**:\n" +
                "• **Apparent Power (`S`)** = `V_rms × I_rms` (measured in **Volt-Amperes, VA**).\n" +
                "• **True / Average Power (`P`)** = **`I_rms² R = V_rms I_rms cos φ`** (measured in **Watts, W**).\n" +
                "• **Power Factor = `cos φ = R / Z = True Power (W) / Apparent Power (VA)`** (ranges `0` to `1`). Factories full of inductive motors draw large wasteful current at poor power factor (`cos φ ≈ 0.6`), so utility companies install **parallel power-factor correction capacitors** to push `cos φ → 1` and reduce `I²R` supply losses!",
            keyFormula = "Z = \\sqrt{R^2 + (X_L - X_C)^2}   |   \\cos\\phi = \\frac{R}{Z}   |   P = I^2 R = V_{\\text{rms}} I_{\\text{rms}} \\cos\\phi",
            examTip =
              "To compute true power in any RLC circuit, **`P = I² R`** is ultra-fast because **ONLY the resistor `R` consumes energy**! Always subtract `|X_L − X_C|` BEFORE squaring with `R`!",
            mechanismWhyHow =
              "How can a multimeter read 200 V across an inductor and 120 V across a resistor while plugged into a 200 V wall supply? Those two voltages never peak at the same instant—when `V_R` hits its crest, `V_L` is crossing zero, so their vector sum √(V_R² + V_L²) obeys Kirchhoff at every instant!",
            examIntelligence =
              "Every single JAMB/WAEC AC circuit problem builds on 3-4-5, 6-8-10, 5-12-13, or 8-15-17 Pythagorean impedance triangles, `I = V/Z`, `V_R = I R`, `V_L = I X_L`, and `cos φ = R/Z` or `P = I² R`.",
            recap =
              "Pythagoras governs AC: Z = √(R² + (X_L−X_C)²) and V = √(V_R² + (V_L−V_C)²). Power factor cos φ = R/Z. True power P = I²R = V I cos φ (Watts), distinct from Apparent power V I (VA).",
            keyDistinctions =
              listOf(
                "Arithmetic addition (DC series R₁+R₂) vs Orthogonal Pythagorean vector addition √(R² + (X_L − X_C)²).",
                "True Power P = V I cos φ = I²R (Watts — heat/work actually done) vs Apparent Power S = V I (VA — grid capacity drawn).",
                "X_L > X_C (Inductive, voltage leads current) vs X_C > X_L (Capacitive, current leads voltage).",
              ),
            examTestAngles =
              listOf(
                "Find net Z, I_rms, V_R, V_L, V_C, cos φ, and true power P given R, X_L, X_C, and V_rms.",
                "Deduce unknown V_R or V_C given total supply voltage V and the other two meter readings via V² = V_R² + (V_L − V_C)².",
                "Calculate power factor cos φ from R/Z or P/(VI).",
                "Identify why inductors + capacitors cancel rather than adding directly.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 30 Ω resistor, an inductor of reactance 70 Ω, and a capacitor of reactance 30 Ω are wired in series across a 250 V rms AC supply. Calculate the total Impedance Z and the True Power dissipated.",
                  options = listOf(
                    "Z = 50 Ω and P = 750 W",
                    "Z = 130 Ω and P = 1,250 W",
                    "Z = 50 Ω and P = 1,250 W",
                    "Z = 40 Ω and P = 750 W",
                  ),
                  correctIndex = 0,
                  hint = "Net reactance = X_L − X_C = 70 − 30 = 40 Ω; Z = √(30² + 40²); I = 250 / Z; True Power P = I² R (not I² Z!).",
                  explanation = "Net reactance = 70 − 30 = 40 Ω ⇒ Z = √(30² + 40²) = 50 Ω. Current I = 250 / 50 = 5.0 A. Only R dissipates real power: P = I² R = 5.0² × 30 = 750 W (apparent power is 250 × 5 = 1,250 VA!).",
                  optionExplanations =
                    listOf(
                      "Correct — Z = 50 Ω gives I = 5.0 A, and True Power P = 5² × 30 = 750 W.",
                      "Incorrect — adds R + X_L + X_C arithmetically to get 130 Ω and mixes up VA with Watts.",
                      "Incorrect — computes Apparent Power V I = 250 × 5 = 1,250 VA instead of True Power I²R = 750 W!",
                      "Incorrect — reports net reactance (40 Ω) as total impedance Z.",
                    ),
                ),
                MicroDrill(
                  prompt = "In a series R–C circuit (no inductor) across a 100 V rms supply, the voltmeter across the resistor reads 60 V. What must the voltmeter across the capacitor read?",
                  options = listOf("40 V", "80 V", "100 V", "160 V"),
                  correctIndex = 1,
                  hint = "Remember V_R and V_C sit 90° apart: V_rms² = V_R² + V_C², NOT V_R + V_C!",
                  explanation = "From V_s² = V_R² + V_C²: V_C = √(100² − 60²) = √(10,000 − 3,600) = √6,400 = 80 V (classic 60–80–100 right triangle!).",
                  optionExplanations =
                    listOf(
                      "Incorrect — subtracts 100 − 60 arithmetically as if it were a DC circuit.",
                      "Correct — V_C = √(100² − 60²) = 80 V by AC phasor Pythagoras.",
                      "Incorrect — V_C could only equal 100 V if V_R were zero.",
                      "Incorrect — adds 100 + 60 arithmetically.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Series RLC Resonance (f₀ = 1 / 2π√LC), Tuning & Q-Factor",
            explanation =
              "**Achieving Resonance (`X_L = X_C`)**: Since `X_L = 2πfL` climbs with frequency while `X_C = 1/(2πfC)` drops with frequency, at one exact frequency **`f₀`** the two reactances become strictly **EQUAL** (`X_L = X_C`). Setting `2π f₀ L = 1 / (2π f₀ C)` gives **Resonant Frequency**:\n" +
                "  **`f₀ = 1 / (2 π √(L C))`**.\n\n" +
                "**Six Golden Properties at Series Resonance**:\n" +
                "1. Net reactance `(X_L − X_C) = 0` (`V_L` and `V_C` are equal in size and opposite in phase, cancelling completely).\n" +
                "2. Total impedance drops to its absolute **MINIMUM**: **`Z_min = R`**.\n" +
                "3. Circuit current rockets to its sharpest **MAXIMUM**: **`I_max = V_rms / R`**.\n" +
                "4. Supply voltage and current sit **strictly IN PHASE (`φ = 0°`)**, giving **Unity Power Factor (`cos φ = 1.0`)**.\n" +
                "5. All power supplied becomes real heat/signal **`P = V_rms² / R`**, yet individual coil/capacitor voltages **`V_L = V_C = I_max X_L` can exceed supply `V_rms` by `Q` times** (**Voltage Magnification**, `Q = (1/R)√(L/C)` — sharper tuning peak when `R` is small!).\n" +
                "6. **Tuning Scale Laws**: Since `f₀ ∝ 1 / √(L C)`: doubling BOTH `L` and `C` cuts `f₀` in **HALF** (`1/√4 = ½`); quadrupling `C` alone also halves `f₀`!\n\n" +
                "**Practical Applications — Radio Tuners vs Tank Circuits**: Turning a car/home FM radio dial varies capacitor `C` inside an RLC front-end until its `f₀` matches the target broadcast station (say `95.1 MHz` in Lagos), boosting that single carrier to huge current while suppressing neighbouring frequencies. Conversely, a **Parallel LC tank** exhibits *maximum impedance* and *minimum line current* at `f₀` (acting as a wave-trap filter!).",
            keyFormula = "f_0 = \\frac{1}{2\\pi\\sqrt{L C}}   |   X_L = X_C   |   Z_{\\min} = R   |   I_{\\max} = \\frac{V_{\\text{rms}}}{R}",
            examTip =
              "Whenever a question says **'a series RLC circuit draws MAXIMUM current'**, **'power factor is 1.0'**, or **'voltage and current are in phase'**, immediately unlock **Resonance**: **`X_L = X_C`**, **`Z = R`**, and **`f₀ = 1 / (2π√LC)`**!",
            mechanismWhyHow =
              "How can a radio antenna pick up thousands of FM stations simultaneously yet your speaker plays only one? All stations induce tiny currents in the antenna, but only the station whose frequency matches the tuner's `f₀ = 1/(2π√LC)` experiences zero net reactance (`X_L − X_C = 0`), producing a massive resonant voltage signal!",
            examIntelligence =
              "Both JAMB and WAEC love testing how changing `L`, `C`, or `R` shifts `f₀` (`R` NEVER shifts `f₀`, only peak height `I_max = V/R` and sharpness!), plus `f₀ = 1/(2π√LC)` arithmetic and FM radio tuning.",
            recap =
              "At Series Resonance: X_L = X_C, Z_min = R, I_max = V/R, φ = 0°, cos φ = 1.0, and f₀ = 1/(2π√LC). Resistance R changes peak height/sharpness, NOT resonance frequency f₀!",
            keyDistinctions =
              listOf(
                "Series RLC resonance (Z = MINIMUM = R, Current = MAXIMUM, cos φ = 1) vs Parallel LC resonance (Z = MAXIMUM, Line Current = MINIMUM).",
                "Shifting resonance frequency f₀ (depends ONLY on L and C!) vs Changing peak sharpness/height (depends on R!).",
                "Individual V_L and V_C at resonance (equal, opposite, can exceed supply V_s!) vs Vector sum (V_L − V_C = 0!).",
              ),
            examTestAngles =
              listOf(
                "Compute f₀ = 1/(2π√LC) cleanly using mH/H and μF/F values.",
                "Predict factor by which f₀ changes when L or C is doubled or quadrupled (1/√(k_L k_C)).",
                "Recognize that doubling R halves maximum resonant current I_max without shifting f₀.",
                "Explain radio station selection via variable tuning capacitance C.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A series RLC radio circuit contains a coil L = (1 / π) H and capacitor C = (25 / π) μF connected to a 120 V rms variable-frequency oscillator with R = 20 Ω. Calculate its resonant frequency f₀ and maximum resonant current I_max.",
                  options = listOf(
                    "f₀ = 50 Hz and I_max = 6.0 A",
                    "f₀ = 100 Hz and I_max = 6.0 A",
                    "f₀ = 100 Hz and I_max = 1.2 A",
                    "f₀ = 200 Hz and I_max = 12.0 A",
                  ),
                  correctIndex = 1,
                  hint = "Convert C = (25/π) × 10⁻⁶ F, multiply L C = (25 × 10⁻⁶) / π², take square root, and apply f₀ = 1 / (2π√LC); at resonance Z = R!",
                  explanation = "LC = (1/π) × (25 × 10⁻⁶ / π) = 25 × 10⁻⁶ / π², so √(LC) = (5 × 10⁻³)/π. Thus f₀ = 1 / [2π × (5 × 10⁻³/π)] = 1 / 0.010 = 100 Hz. At resonance Z = R = 20 Ω, giving I_max = 120 / 20 = 6.0 A.",
                  optionExplanations =
                    listOf(
                      "Incorrect — omits a factor of 2 in 2π × 5×10⁻³ = 0.010 s⁻¹ (1/0.01 = 100 Hz, not 50 Hz).",
                      "Correct — √LC = 5×10⁻³/π gives f₀ = 100 Hz, and I_max = V/R = 120/20 = 6.0 A.",
                      "Incorrect — adds or misuses reactance at resonance instead of setting Z_min = R = 20 Ω.",
                      "Incorrect — doubles both resonant frequency and current erroneously.",
                    ),
                ),
                MicroDrill(
                  prompt = "An engineer adjusts a series RLC tuning circuit in two independent ways: first quadrupling capacitance (4C), and second doubling series resistance (2R) while restoring original C. What happens to resonant frequency f₀ in each case?",
                  options = listOf(
                    "Quadrupling C cuts f₀ to ¼; doubling R cuts f₀ in half",
                    "Quadrupling C halves f₀; doubling R leaves f₀ completely unchanged (only lowering peak current)",
                    "Quadrupling C doubles f₀; doubling R doubles f₀",
                    "Neither C nor R changes f₀",
                  ),
                  correctIndex = 1,
                  hint = "Check f₀ = 1 / (2 π √(L C)): notice C sits under a SQUARE ROOT, and R does not appear in the formula at all!",
                  explanation = "Since f₀ ∝ 1/√(L C), replacing C by 4C scales f₀ by 1/√4 = 1/2 (halved). Resistance R does NOT appear in f₀ = 1/(2π√LC), so doubling R keeps f₀ strictly unchanged while halving maximum current I_max = V/R and broadening the peak.",
                  optionExplanations =
                    listOf(
                      "Incorrect — forgets the square root on C and wrongly assumes R shifts f₀.",
                      "Correct — f₀ ∝ 1/√C halves when C is 4×, and R affects damping/height only, never f₀.",
                      "Incorrect — larger C lowers resonant frequency (1/√C), never increases it.",
                      "Incorrect — changing C directly shifts resonant tuning frequency.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic14EmAcPractice.workedExamples,
      scenarios = PhysicsTopic14EmAcPractice.scenarios,
      misconceptions = PhysicsTopic14EmAcPractice.misconceptions,
      guidedPractice = PhysicsTopic14EmAcPractice.guidedPractice,
      masteryProject = PhysicsTopic14EmAcPractice.masteryProject,
      cheatSheet = PhysicsTopic14EmAcPractice.cheatSheet,
      labType = PracticalLabType.EM_TRANSFORMER_AC_LAB,
      labBrief =
        "Investigate all three electromagnetism & AC benches below: (1) Step-Up/Step-Down Transformer (Ideal vs 80% Efficiency & turns ratio), (2) Series RLC AC Phasor Triangle & Resonance Tuning Curve (f₀ = 1/2π√LC), and (3) Magnetic Wire Force (F = BIL sin θ) & Earth's Magnetic Dip Compass (tan δ = B_V / B_H)!",
      exercises = PhysicsTopic14EmAcPractice.exercises,
    )
}
