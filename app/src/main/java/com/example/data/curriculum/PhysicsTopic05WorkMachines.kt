package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 02, Topic 5:
 * Mechanical Work, Force-Displacement Graphs, Kinetic/Potential/Elastic Energy,
 * Work-Energy Theorem, Renewable & Non-Renewable Energy Sources, Conservation of Mechanical Energy,
 * Power & kWh Billing, Simple Machines (MA, VR, Efficiency), Three Lever Classes,
 * Pulleys, Inclined Planes, Screw Jack, Wheel-and-Axle, Gears, Hydraulic Press, and Law of a Machine.
 *
 * Syllabus basis: JAMB UTME Physics Sec. 3.1–3.4 & WAEC WASSCE Physics Sec. I / Paper 3.
 */
object PhysicsTopic05WorkMachines {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_05_work_machines",
      moduleId = "phys_mod_2",
      subjectId = "physics",
      title = "Work, Energy, Power & Simple Machines",
      durationMinutes = 46,
      syllabusTag = "JAMB Sec. 3.1–3.4 • WAEC Work, Energy & Machines",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 3.1–3.4 (Work, Energy, Power, Energy Conservation & Simple Machines)",
          waecSection = "WAEC WASSCE Physics Sec. I (Work, Energy & Power; Mechanical Advantage, Velocity Ratio & Efficiency of Simple Machines)",
          jambObjectives =
            listOf(
              "Define work, energy, and power; compute W = Fs cos θ including positive, zero, and negative work, and area under Force–Displacement graphs.",
              "Apply kinetic energy (½mv² = p²/2m), gravitational potential energy (mgh), elastic potential energy (½ke²), and the work–energy theorem.",
              "Classify renewable and non-renewable energy sources and apply conservation of mechanical energy with and without friction.",
              "Calculate average and instantaneous power (P = W/t = Fv), borehole pump output, motor efficiency, and convert between Joules, Watts, horsepower, and kWh.",
              "Compute MA, VR, and efficiency for levers (1st, 2nd, 3rd class), pulleys, inclined planes, wedges, screw jacks, wheel-and-axle, gears, and hydraulic presses.",
            ),
          waecObjectives =
            listOf(
              "Distinguish scientific work from everyday effort, and show graphically that work done by a varying force equals area under the F–s curve.",
              "State the principle of conservation of energy and trace energy transformations in falling bodies, pendulums, hydroelectric dams, and bouncing balls.",
              "State the effects of energy use on the environment and discuss renewable vs non-renewable sources in Nigeria.",
              "Define Mechanical Advantage, Velocity Ratio, and Efficiency; prove η = (MA / VR) × 100%, and explain why practical efficiency is always < 100%.",
              "Investigate the effect of friction and moving-block weight on efficiency, and interpret the Law of a Machine (E = aL + b) and η vs L graphs.",
            ),
          overlapSummary =
            "Both JAMB and WAEC rigorously test W = Fs cos θ (especially zero perpendicular work), PE ↔ KE conservation, P = mgh/t = Fv, kWh = 3.6 × 10⁶ J, all three lever classes, block-and-tackle pulleys, inclined plane VR = 1/sin θ, screw jack VR = 2πr/p, wheel-and-axle VR = R/r, gear VR = N_driven/N_driving, and η = (MA/VR) × 100%.",
          jambSpecificFocus =
            "High-speed ratio and trap items: KE scaling with v², KE = p²/(2m) for equal momentum, zero gravitational work when walking horizontally, hydraulic press VR = (D/d)² (not D/d!), self-locking screw jack, and effect of lubrication (raises MA & η, VR unchanged).",
          waecSpecificFocus =
            "Formal Paper 2 proof that η = MA/VR, full energy-loss accounting on rough slopes (mgh = ½mv² + f_k d), pulley effort including lower movable-block weight, lever class classification with labelled fulcrum/load/effort diagrams, and Law of a Machine (E = aL + b) graphs.",
          waecPracticalFocus =
            "Paper 3 practicals determine efficiency of an inclined plane or pulley system by measuring effort E for several loads L, plotting E against L (straight line E = aL + b) and η against L (rising curve approaching 1/(a·VR) < 100%), with spring-balance zero-error checks and parallel-pull precautions.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Section 3: Work, Energy, Power & Simple Machines",
              "Official WAEC WASSCE Physics Syllabus — Section I (Work, Energy, Power & Machines) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "SI units and metric prefixes (kW, MW, kJ, MJ) from Topic 1",
          "Vector resolution (F cos θ and mg sin θ on inclined ramps) from Topic 2",
          "Newton's Laws, friction (f_k = μ_k R), and moments from Topic 4",
        ),
      dependencySummary =
        "Energy conservation and work-energy methods often solve dynamics problems far faster than SUVAT or forces. Topic 5 also underpins SHM energy exchange (Topic 6), Hooke's law & Pascal's hydraulic press (Topic 7), calorimetry/heat (Topic 9), and electrical power P = IV (Topic 13).",
      learningOutcomes =
        listOf(
          "Calculate positive, zero, and negative mechanical work using W = Fs cos θ and extract work from Force–Displacement graphs.",
          "Apply KE = ½mv², PE = mgh, elastic energy ½ke², KE = p²/(2m), and the Work–Energy Theorem to numerical problems.",
          "Track energy transformations and energy losses due to friction in falling objects, pendulums, ramps, bouncing balls, and hydro dams.",
          "Compute average power, cruising power (P = Fv), water-pump power, efficiency, and kWh-to-Joule energy conversions.",
          "Distinguish 1st, 2nd, and 3rd class levers and explain why lubrication improves MA and η while leaving VR unchanged.",
          "Solve numerical problems across block-and-tackle pulleys (including lower block weight), rough inclined planes, screw jacks, wheel-and-axle, gears, and hydraulic presses.",
          "Derive limiting MA (1/a) and limiting efficiency from the empirical Law of a Machine (E = aL + b).",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Work (W)",
            definition = "The scalar dot product of force and the displacement in the direction of the force: W = Fs cos θ. SI unit: Joule (1 J = 1 N·m).",
            simpleMeaning = "Energy transferred whenever a force actually moves something along its own line of pull.",
            examUsage = "If θ = 90° (carrying a bucket horizontally) or s = 0 (pushing a solid wall), scientific work done is ZERO.",
          ),
          VocabularyEntry(
            term = "Work–Energy Theorem",
            definition = "The net work done by ALL external forces acting on a body equals its exact change in kinetic energy: W_net = ½mv² − ½mu².",
            simpleMeaning = "Net work either speeds an object up (+W) or slows it down (−W).",
            examUsage = "Fastest shortcut for hammer-nail penetration, bullet stopping inside wood, and braking force problems.",
          ),
          VocabularyEntry(
            term = "Power (P)",
            definition = "The time rate of doing work or transferring energy: P = W/t = ΔE/t = Fv (for steady motion). SI unit: Watt (1 W = 1 J/s).",
            simpleMeaning = "How FAST work gets done — two cranes lifting the same beam do equal work, but the faster crane has higher power.",
            examUsage = "Recall 1 horsepower (hp) ≈ 746 W and ALWAYS convert minutes/hours to seconds when calculating Watts!",
          ),
          VocabularyEntry(
            term = "Kilowatt-hour (kWh)",
            definition = "The commercial unit of electrical energy equal to the energy transferred by a 1 kW appliance running for 1 hour: 1 kWh = 3.6 × 10⁶ J (3.6 MJ).",
            simpleMeaning = "One 'unit' of electricity on a prepaid NEPA/DISCO meter — a measure of ENERGY, NOT power!",
            examUsage = "Classic JAMB trap: asking which of W, J/s, hp, and kWh is NOT a unit of power (answer: kWh!).",
          ),
          VocabularyEntry(
            term = "Mechanical Advantage (MA)",
            definition = "The ratio of the useful Load lifted by a machine to the Effort applied: MA = L / E (dimensionless).",
            simpleMeaning = "The real-world force multiplier — tells how many times stronger the machine makes your push.",
            examUsage = "Friction lowers MA; lubricating bearings or using a smoother ramp increases MA.",
          ),
          VocabularyEntry(
            term = "Velocity Ratio (VR)",
            definition = "The ratio of distance moved by the effort to the simultaneous distance moved by the load: VR = d_E / d_L (dimensionless).",
            simpleMeaning = "The geometric distance trade-off built into the machine's shape or ropes.",
            examUsage = "Depends STRICTLY on machine geometry — oiling a machine NEVER changes its VR!",
          ),
          VocabularyEntry(
            term = "Efficiency (η)",
            definition = "The percentage ratio of useful work output to total work input: η = (W_out / W_in) × 100% = (MA / VR) × 100%.",
            simpleMeaning = "What percentage of your effort actually lifts the load rather than heating up friction surfaces.",
            examUsage = "Always < 100% in every real machine. Only an imaginary frictionless, weightless ideal machine reaches 100%.",
          ),
          VocabularyEntry(
            term = "Screw Pitch (p)",
            definition = "The axial distance between two consecutive threads (crests) of a screw — equal to the vertical lift produced by ONE complete turn of the handle.",
            simpleMeaning = "How far the car rises each time you spin the jack handle all the way around once.",
            examUsage = "Make sure handle length r and pitch p are in the SAME unit (both cm or both mm) in VR = 2πr / p!",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic05WorkMachinesPractice.workedExamples,
      guidedPractice = PhysicsTopic05WorkMachinesPractice.guidedPractice,
      scenarios = PhysicsTopic05WorkMachinesPractice.scenarios,
      misconceptions = PhysicsTopic05WorkMachinesPractice.misconceptions,
      labType = PracticalLabType.TORQUE_MACHINES_LAB,
      labBrief =
        "Explore 3 interactive energy & machine benches: (1) Block-and-Tackle pulley rigging with moving-block weight & friction heat bars, (2) Roller-track PE + KE + Thermal energy conservation, and (3) Inclined plane, screw jack & hydraulic press VR explorer.",
      masteryProject = PhysicsTopic05WorkMachinesPractice.masteryProject,
      cheatSheet = PhysicsTopic05WorkMachinesPractice.cheatSheet,
      exercises = PhysicsTopic05WorkMachinesPractice.exercises,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // ── 1. MECHANICAL WORK & FORCE-DISPLACEMENT GRAPHS ───────────────────────
      ConceptBlock(
        heading = "Mechanical Work, Force-Distance Graphs & Machine Input",
        explanation =
          "In everyday speech, holding a heavy suitcase until your arm aches feels like 'hard work'. In Physics, **work (W)** is strictly done ONLY when a force causes a **displacement with a component parallel to the force**:\n\n" +
            "**W = F · s · cos θ**, where F is the constant force (N), s is the magnitude of displacement (m), and θ is the angle between the force vector and the displacement vector. Work is a **scalar** (no direction, though it can be positive, zero, or negative!). Its SI unit is the **Joule (J)**: **1 J = 1 N·m** — the work done when a force of 1 N moves its point of application through 1 m in the direction of the force.\n\n" +
            "**Three Sign Cases of Mechanical Work:**\n" +
            "• **Positive Work (0° ≤ θ < 90°):** Force aids motion and *adds* energy to the body (e.g. engine driving a car forward, gravity pulling a falling mango down).\n" +
            "• **Zero Work (F = 0, s = 0, OR θ = 90°):** Pushing against a rigid concrete wall (s = 0); carrying a 20 kg yam basket steadily along a level road (**gravity acts vertically down, motion is horizontal ⇒ θ = 90°, cos 90° = 0**!); centripetal force on a satellite orbiting Earth in a circle (force is always ⊥ to tangent velocity!).\n" +
            "• **Negative Work (90° < θ ≤ 180°):** Force opposes motion and *removes* mechanical energy (e.g. friction and air drag at θ = 180°, brakes slowing a bus, gravity acting on a ball thrown upward).\n\n" +
            "**Variable Force & Force–Displacement (F–s) Graphs:** When force changes with position (such as stretching a helical spring obeying Hooke's Law F = ke), work equals the **area enclosed between the F–s graph and the displacement axis**. For a linearly increasing spring force from 0 to F over extension e, the area is a triangle: **W = ½ F e = ½ k e²**!",
        keyFormula = "W = F s \\cos\\theta \\quad | \\quad W_{\\text{gravity}} = mgh \\quad | \\quad W_{\\text{spring}} = \\frac{1}{2}Fe = \\frac{1}{2}ke^2",
        keyDistinctions =
          listOf(
            "Gravitational work W = mgh is PATH-INDEPENDENT (conservative force): lifting 10 kg vertically 3 m straight up, up stairs, or up a smooth 12 m ramp all require the exact same 300 J against gravity!",
            "Frictional work W_f = f_k × d is PATH-DEPENDENT (non-conservative): a longer rough path wastes MORE mechanical energy into heat!",
            "Area under a Force–Displacement (F–s) graph = WORK (J). Contrast with Topic 4: area under a Force–Time (F–t) graph = IMPULSE (N·s)!",
            "Torque (N·m, vector, perpendicular d) vs Work (J, scalar, parallel s): NEVER express torque in Joules!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Man carries a heavy box horizontally across a room or holds it overhead motionless — ask for work done against gravity (answer: 0 J!).",
            "JAMB/WAEC Calculation: Force pulled at an angle (30°, 45°, 60°) dragging a crate horizontally — remember W = Fs cos θ, NOT sin θ!",
            "WAEC Objective: Calculate work done from a triangular or trapezoidal Force–Displacement graph.",
            "WAEC Paper 2 Theory: Distinguish work done by an upward lift against gravity vs work done against friction along an incline.",
          ),
        examTip =
          "Always verify the horizontal axis label on a force graph! F vs DISTANCE → Area is WORK (Joules). F vs TIME → Area is IMPULSE (N·s).",
        recap =
          "W = Fs cos θ (J). Zero work when s = 0 or θ = 90° (carrying horizontally / circular orbit). Variable force work = area under F–s graph (spring = ½Fe = ½ke²).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A porter drags a suitcase 10.0 m along a flat horizontal airport floor by pulling its strap with a constant force of 60 N angled at 60° above the horizontal. How much work does the porter's pulling force do?",
              options = listOf("0 J", "300 J", "520 J", "600 J"),
              correctIndex = 1,
              hint = "Only the horizontal force component F cos 60° acts along the 10.0 m displacement.",
              explanation = "W = F s cos θ = 60 × 10.0 × cos 60° = 600 × 0.5 = 300 J.",
              optionExplanations =
                listOf(
                  "0 J would apply only if the pull were strictly vertical (θ = 90°), not 60°.",
                  "Correct: W = 60 × 10.0 × 0.5 = 300 J.",
                  "520 J uses sin 60° (≈ 0.866), which is the vertical lifting component perpendicular to motion!",
                  "600 J ignores the 60° angle altogether (multiplying F × s as if horizontal).",
                ),
            ),
            MicroDrill(
              prompt = "A helical spring is stretched gradually from its natural length so that the applied force rises linearly from 0 N to 40 N as extension reaches 0.15 m. How much work is done stretching the spring?",
              options = listOf("1.5 J", "3.0 J", "6.0 J", "26.7 J"),
              correctIndex = 1,
              hint = "Force rises linearly from 0 to 40 N, so the F–s graph is a triangle (use AVERAGE force = ½F)!",
              explanation = "Work = area of F–e triangle = ½ × base × height = ½ × 0.15 × 40 = 3.0 J.",
              optionExplanations =
                listOf(
                  "1.5 J divides by 4 instead of 2.",
                  "Correct: variable spring force gives W = ½ F e = ½(40)(0.15) = 3.0 J.",
                  "6.0 J multiplies full final force 40 × 0.15 as if the force were constant from the start!",
                  "26.7 N/m comes from erroneously dividing 40 / 1.5 (actually k = 40/0.15 = 267 N/m).",
                ),
            ),
          ),
      ),

      // ── 2. FORMS OF ENERGY, KE, PE & WORK-ENERGY THEOREM ─────────────────────
      ConceptBlock(
        heading = "Gravitational, Elastic & Kinetic Energy in Machines",
        explanation =
          "**Energy** is the capacity or ability to do work (scalar, SI unit **Joule, J**). Energy appears in multiple interchangeable forms: *mechanical* (kinetic + potential), *thermal (heat)*, *chemical* (food, petrol, batteries), *electrical*, *radiant (light/solar)*, *sound*, and *nuclear*.\n\n" +
            "**Three Core Mechanical Energy Formulas:**\n" +
            "1. **Kinetic Energy (energy of motion):** **KE = ½ m v²**. Because v is squared, **doubling speed quadruples KE (×4)** and **tripling speed multiplies KE by 9**! Linking with momentum p = mv gives the vital JAMB shortcut: **KE = p² / (2m)** (and p = √(2m·KE)).\n" +
            "2. **Gravitational Potential Energy (energy of position):** **PE = m g h** (relative to a chosen zero reference level like ground or tabletop).\n" +
            "3. **Elastic Potential Energy (energy of deformation):** **E_e = ½ k e² = ½ F e** (stretched catapult, bowstring, wound clock spring, car shock absorber).\n\n" +
            "**The Work–Energy Theorem:** The total net work done on a body equals its exact change in kinetic energy: **W_net = F_net · s = ΔKE = ½ m v² − ½ m u²**. This solves bullet-in-wood, hammer-and-nail, and vehicle braking problems directly without ever solving for time t!\n\n" +
            "**Energy Sources & Sustainability (WAEC/JAMB Core):**\n" +
            "• **Renewable** (naturally replenished on human timescales): *hydroelectric* (Kainji, Jebba, Shiroro, Zungeru dams), *solar*, *wind*, *biomass/biogas*, *geothermal*, *tidal/wave*.\n" +
            "• **Non-Renewable** (finite geological reserves): *crude oil (petroleum)*, *natural gas*, *coal*, *nuclear fission fuels (uranium-235)*.\n" +
            "• **Environmental impacts:** Fossil-fuel combustion & gas flaring release CO₂/CH₄ (global warming & acid rain); excessive firewood harvesting drives deforestation & erosion; oil spills degrade Niger Delta ecosystems.",
        keyFormula = "KE = \\frac{1}{2}mv^2 = \\frac{p^2}{2m} \\quad | \\quad PE = mgh \\quad | \\quad W_{\\text{net}} = \\frac{1}{2}mv^2 - \\frac{1}{2}mu^2",
        keyDistinctions =
          listOf(
            "Equal Momentum (p₁ = p₂): since KE = p²/(2m), the LIGHTER object has the LARGER kinetic energy! (Ratio KE₁/KE₂ = m₂/m₁ — e.g. bullet vs recoiling rifle!)",
            "Equal Kinetic Energy (KE₁ = KE₂): since p = √(2m·KE), the HEAVIER object has the LARGER momentum!",
            "Nuclear fuel (uranium) is low-carbon during operation, yet still NON-RENEWABLE because uranium ore reserves are finite!",
            "Work–Energy Theorem applies to BOTH constant and varying forces, even along curved paths.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Two bodies of different masses share the SAME momentum — find ratio of their kinetic energies (invert mass ratio!).",
            "JAMB Objective: Speed increases by a factor (or percentage, e.g. doubled → ×4, halved → ×¼) — find new KE.",
            "WAEC/JAMB Calculation: Bullet of mass m at speed u embeds distance s into a wooden block — find average resisting force via F·s = ½mu².",
            "WAEC Paper 2 Theory: Classify energy sources as renewable vs non-renewable and state two environmental hazards of fossil-fuel combustion.",
          ),
        examTip =
          "For percentage traps like 'if momentum rises by 20% (×1.2), how does KE change?': square it! 1.2² = 1.44 → KE increases by 44%!",
        recap =
          "KE = ½mv² = p²/(2m), PE = mgh, E_e = ½ke². Net work = ΔKE. Distinguish renewable (solar, hydro, wind, biomass) from finite non-renewable (oil, gas, coal, uranium).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Object X (mass 2 kg) and Object Y (mass 8 kg) are moving along a track with the EXACT SAME linear momentum p. What is the ratio of their kinetic energies KE_X : KE_Y?",
              options = listOf("1 : 4", "1 : 2", "2 : 1", "4 : 1"),
              correctIndex = 3,
              hint = "Use KE = p² / (2m): when p is identical, KE is inversely proportional to mass m!",
              explanation = "KE = p²/(2m) ⇒ KE_X / KE_Y = m_Y / m_X = 8 / 2 = 4 : 1. The lighter body moves 4× faster, so ½(2)(4v)² = 16v² vs ½(8)(v)² = 4v².",
              optionExplanations =
                listOf(
                  "1 : 4 applies if they had the same SPEED, not the same momentum!",
                  "1 : 2 takes the square root of the wrong ratio.",
                  "2 : 1 takes √(8/2) instead of the direct inverse mass ratio m_Y / m_X.",
                  "Correct: for equal momentum, KE ∝ 1/m ⇒ KE_X : KE_Y = 8 : 2 = 4 : 1.",
                ),
            ),
            MicroDrill(
              prompt = "A 1,000 kg saloon car decelerates uniformly from 20 m/s to 10 m/s over a horizontal distance of 50 m. Using the Work–Energy Theorem, find the magnitude of the average net braking force.",
              options = listOf("1,000 N", "2,000 N", "3,000 N", "4,000 N"),
              correctIndex = 2,
              hint = "Compute KE_initial = ½(1,000)(20²) and KE_final = ½(1,000)(10²), subtract them, then divide by 50 m.",
              explanation = "KE_i = 500 × 400 = 200,000 J; KE_f = 500 × 100 = 50,000 J. Loss ΔKE = 150,000 J. Average force F = ΔKE / s = 150,000 / 50 = 3,000 N.",
              optionExplanations =
                listOf(
                  "1,000 N erroneously computes ½m(v − u)² / s = ½(1,000)(10²) / 50 — remember v² − u² ≠ (v − u)²!",
                  "2,000 N miscomputes ΔKE as 100,000 J.",
                  "Correct: ΔKE = 200 kJ − 50 kJ = 150 kJ; F = 150,000 / 50 = 3,000 N.",
                  "4,000 N assumes the car stopped completely (200,000 / 50 = 4,000 N), ignoring its remaining 10 m/s speed!",
                ),
            ),
          ),
      ),

      // ── 3. CONSERVATION OF MECHANICAL ENERGY ─────────────────────────────────
      ConceptBlock(
        heading = "Conservation of Mechanical Energy & Gravitational Transformations",
        explanation =
          "**Principle of Conservation of Energy:** Energy can neither be created nor destroyed; it can only be transformed from one form to another, while the total energy of an isolated system remains constant.\n\n" +
            "**Ideal Mechanical Energy Conservation (Zero Friction/Air Drag):**\n" +
            "**PE₁ + KE₁ = PE₂ + KE₂   ⇒   mgh₁ + ½mv₁² = mgh₂ + ½mv₂²**.\n" +
            "• **Free fall / smooth roller coaster / smooth ramp from rest (v₁ = 0):** mgh = ½mv² ⇒ **v = √(2gh)**. Mass m cancels out — a 50 kg boulder and a 2 kg trolley arrive at the bottom of a *frictionless* slope with the **exact same speed**, regardless of the curve's shape!\n" +
            "• **Mid-flight energy partition:** For an object dropped from total height H, when it sits at height y above the ground (having fallen distance H − y): **PE = mgy**, **KE = mg(H − y)**, and **PE + KE = mgH** at every instant! At the exact halfway height (y = H/2), **KE = PE**.\n" +
            "• **Simple Pendulum:** Extreme high points → maximum PE, zero KE (momentarily stops). Lowest equilibrium point → minimum PE, maximum KE (maximum speed v_max = √(2gh)).\n" +
            "• **Kainji / Shiroro Hydroelectric Dam:** Reservoir gravitational PE → kinetic energy of falling water in penstock pipes → rotational KE of turbines → electrical energy in generators (with minor heat/sound losses).\n\n" +
            "**Real-World Systems WITH Friction (Energy Accounting):** Total energy is STILL conserved, but mechanical energy drops by the work converted into **thermal energy (heat) & sound**:\n" +
            "• Sliding down rough slope: **mgh = ½mv² + f_k · d**.\n" +
            "• Bouncing ball dropped from h₁ rebounding to h₂ < h₁: **Energy lost on impact = mg(h₁ − h₂)**; fractional loss = (h₁ − h₂) / h₁.",
        keyFormula = "mgh_1 + \\frac{1}{2}mv_1^2 = mgh_2 + \\frac{1}{2}mv_2^2 \\quad | \\quad v = \\sqrt{2gh} \\quad | \\quad mgh = \\frac{1}{2}mv^2 + f_k d",
        keyDistinctions =
          listOf(
            "Height ABOVE ground (y) gives remaining PE = mgy; distance FALLEN from top (H − y) gives gained KE = mg(H − y)! Never mix these two!",
            "Total energy is ALWAYS conserved (even with friction); Mechanical energy (PE + KE) is conserved ONLY when friction/drag is negligible.",
            "On a smooth slope, arrival speed v = √(2gh) depends ONLY on vertical drop h, NOT on slope angle θ or ramp length l (though a steeper ramp arrives in LESS time!).",
            "When a stone is projected UPWARD, height where KE = PE is y = H_max / 2; height where KE = 3·PE is y = H_max / 4.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Stone dropped from height H — find KE and PE at a specific height y above the ground.",
            "JAMB/WAEC Objective: Trace the exact sequence of energy conversions in a hydroelectric dam, torchlight (chemical → electrical → light + heat), or petrol engine.",
            "WAEC Calculation: Child slides down a rough ramp arriving slower than √(2gh) — compute heat energy dissipated and average friction force f_k.",
            "JAMB Objective: Bouncing ball dropped from 2.0 m rebounds to 1.5 m — calculate % energy lost on impact (25%!).",
          ),
        examTip =
          "On a ball bounce or waterfall question, if asked for 'percentage of energy lost', mass m and g cancel completely: % lost = [(h₁ − h₂) / h₁] × 100%!",
        recap =
          "Ideal: PE + KE = constant ⇒ v = √(2gh). Real with friction: PE_lost = KE_gained + heat/sound (f_k d). Always separate height above ground from distance fallen!",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A 2.0 kg mango drops freely from rest from a branch 20 m above the ground (take g = 10 m/s², neglect air drag). At the instant it is 5.0 m ABOVE the ground, what is its kinetic energy?",
              options = listOf("100 J", "200 J", "300 J", "400 J"),
              correctIndex = 2,
              hint = "Total energy = mgh_top = 400 J. At 5.0 m above ground it has FALLEN 15 m!",
              explanation = "Total energy = 2.0 × 10 × 20 = 400 J. Remaining PE at 5.0 m = 2.0 × 10 × 5.0 = 100 J. Therefore KE = 400 − 100 = 300 J (also mg × distance fallen = 2×10×15 = 300 J).",
              optionExplanations =
                listOf(
                  "100 J is the REMAINING potential energy at 5.0 m above ground, NOT the kinetic energy!",
                  "200 J is the KE at the halfway mark (10 m above ground).",
                  "Correct: fallen 15 m ⇒ KE = 2.0 × 10 × 15 = 300 J (and PE = 100 J, total = 400 J).",
                  "400 J is the maximum KE right before striking the ground (h = 0 m).",
                ),
            ),
            MicroDrill(
              prompt = "A 4.0 kg box slides from rest down a rough curved chute of vertical height 5.0 m and reaches the bottom moving at 8.0 m/s (g = 10 m/s²). How much mechanical energy is converted into heat and sound by friction?",
              options = listOf("32 J", "72 J", "128 J", "200 J"),
              correctIndex = 1,
              hint = "Subtract KE at bottom (½mv²) from initial PE at top (mgh).",
              explanation = "PE_top = 4.0 × 10 × 5.0 = 200 J. KE_bottom = ½(4.0)(8.0²) = 2.0 × 64 = 128 J. Energy converted to heat/sound = 200 − 128 = 72 J.",
              optionExplanations =
                listOf(
                  "32 J forgets the square on v (or miscomputes 200 − 168).",
                  "Correct: W_friction = PE_top − KE_bottom = 200 − 128 = 72 J.",
                  "128 J is the remaining useful kinetic energy at the bottom, not the heat loss!",
                  "200 J is the total initial gravitational potential energy at the top.",
                ),
            ),
          ),
      ),

      // ── 4. MECHANICAL POWER, PUMP OUTPUT & KWH ───────────────────────────────
      ConceptBlock(
        heading = "Mechanical Power, Pump Output & Machine Rating",
        explanation =
          "**Power (P)** measures how *rapidly* work is performed or energy is transferred:\n\n" +
            "**P = W / t = ΔE / t** (scalar). Its SI unit is the **Watt (W)**, where **1 W = 1 J/s**. Larger practical units: **1 kW = 10³ W**, **1 MW = 10⁶ W**, and **1 horsepower (hp) ≈ 746 W** (750 W in rough estimates).\n\n" +
            "**Power & Velocity Formula (P = F v):** When a constant driving force F moves a vehicle along its line of motion through distance s in time t at steady speed v = s / t: **P = (F · s) / t = F v**. Crucial incline application: for a truck of mass m climbing a slope of angle θ at steady speed v against drag/friction f, the required tractive force is **F = f + mg sin θ**, so **P = (f + mg sin θ) v**! Because a car's engine power P is capped, shifting to a lower gear on steep hills reduces v to boost tractive force F = P / v.\n\n" +
            "**Water Pumps, Boreholes & Cranes:**\n" +
            "• Lifting mass m vertically through h in time t: **P_out = m g h / t**.\n" +
            "• Using volume flow rate V / t (remember water density ρ = 1,000 kg/m³, and **1 litre of water = 1 kg**!): **P_out = (ρ V g h) / t**.\n" +
            "• If water is ALSO ejected from a hose nozzle at speed v: **P_out = (m/t)(gh + ½v²)**.\n" +
            "• Accounting for motor/pump efficiency η: **η = (P_out / P_in) × 100% ⇒ P_in = P_out / (η/100)** (input power is always GREATER than useful output power!).\n\n" +
            "**The Kilowatt-Hour (kWh) Trap:** Electricity bills (NEPA / DISCO prepaid meters) charge for **ENERGY in kWh**, NOT power! Since Energy = Power × Time:\n" +
            "**1 kWh = 1,000 W × 3,600 s = 3,600,000 J = 3.6 × 10⁶ J (3.6 MJ)**.",
        keyFormula = "P = \\frac{W}{t} = \\frac{mgh}{t} = Fv \\quad | \\quad \\eta = \\frac{P_{\\text{out}}}{P_{\\text{in}}} \\times 100\\% \\quad | \\quad 1\\text{ kWh} = 3.6 \\times 10^6\\text{ J}",
        keyDistinctions =
          listOf(
            "Watt (W = J/s), kW, MW, hp are units of POWER. Joule (J), kJ, MJ, eV, and kWh (kilowatt-hour!) are units of ENERGY!",
            "P_in vs P_out: An 80% efficient motor rated at 2 kW electrical INPUT delivers only 1.6 kW useful mechanical OUTPUT. Conversely, to achieve 2 kW OUTPUT, you need 2 / 0.80 = 2.5 kW INPUT!",
            "Staircase power: use ONLY the VERTICAL height h = (number of steps × riser height per step), NOT the slanted length of the staircase!",
            "Time unit trap: always convert minutes (× 60) and hours (× 3,600) into SECONDS before dividing into Joules!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Identify which unit is NOT a unit of power (answer: kWh or N·m!).",
            "JAMB/WAEC Calculation: Student runs up n stairs of height h each in t seconds — compute power developed.",
            "WAEC Paper 2: Borehole pump lifts V litres per minute to an overhead tank with efficiency η — find input electrical power in kW.",
            "JAMB Objective: Car climbing a hill at steady speed v against resistance R — P = (R + mg sin θ)v.",
          ),
        examTip =
          "Water shortcut for WAEC/JAMB borehole problems: 1 litre of pure water has a mass of EXACTLY 1 kg (since 1 L = 10⁻³ m³ and ρ = 1,000 kg/m³)!",
        recap =
          "P = W/t = Fv (Watts). Pump output = mgh/t (convert minutes to seconds!). P_in = P_out / η. 1 kWh = 3.6 MJ is ENERGY, not power.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A prepaid electricity meter records that a household consumed 1.0 kWh of energy. Which of the following correctly describes 1.0 kWh?",
              options =
                listOf(
                  "A unit of power equal to 1,000 W",
                  "A unit of energy equal to 3.6 × 10³ J",
                  "A unit of power equal to 3.6 × 10⁶ W",
                  "A unit of energy equal to 3.6 × 10⁶ J",
                ),
              correctIndex = 3,
              hint = "Multiply 1 kilowatt (1,000 J/s) by 1 hour (3,600 s).",
              explanation = "1 kWh = Power × Time = ENERGY. Numerically, 1,000 W × 3,600 s = 3,600,000 J = 3.6 × 10⁶ J (3.6 MJ).",
              optionExplanations =
                listOf(
                  "1,000 W is 1 kW (power) — multiplying by hours turns power into ENERGY!",
                  "3.6 × 10³ J forgets the 'kilo' (1,000) factor, multiplying only 1 W × 3,600 s.",
                  "Wrong quantity: Watts measure power, not energy.",
                  "Correct: 1,000 J/s × 3,600 s = 3.6 × 10⁶ J of energy.",
                ),
            ),
            MicroDrill(
              prompt = "An 80% efficient electric borehole pump lifts 600 kg of water vertically through 20 m into an overhead tank every minute (g = 10 m/s²). What electrical INPUT power must be supplied to the pump?",
              options = listOf("1,600 W", "2,000 W", "2,500 W", "12,000 W"),
              correctIndex = 2,
              hint = "First convert 1 minute = 60 s to get P_out = mgh / t, then divide by efficiency 0.80!",
              explanation = "Useful output power P_out = (600 × 10 × 20) / 60 = 120,000 / 60 = 2,000 W. Since η = P_out / P_in = 0.80, P_in = 2,000 / 0.80 = 2,500 W (2.5 kW).",
              optionExplanations =
                listOf(
                  "1,600 W multiplies 2,000 × 0.80 instead of dividing — input power must be LARGER than useful output!",
                  "2,000 W is the useful mechanical OUTPUT power assuming 100% ideal efficiency.",
                  "Correct: P_out = 2,000 W ⇒ P_in = 2,000 / 0.80 = 2,500 W.",
                  "12,000 W divides by 10 instead of 60 s.",
                ),
            ),
          ),
      ),

      // ── 5. SIMPLE MACHINES: MA, VR, EFFICIENCY & LEVER CLASSES ───────────────
      ConceptBlock(
        heading = "Simple Machines: Mechanical Advantage, VR & Efficiency",
        explanation =
          "A **simple machine** is a mechanical device that enables a force (*Effort, E*) applied at one point to overcome a resisting force (*Load, L*) at another point more conveniently — either by **multiplying force**, **multiplying speed/distance**, or **changing direction** of pull. Crucially, by conservation of energy, **no machine can multiply WORK or ENERGY**: reducing effort E forces you to pull through a proportionally longer distance d_E!\n\n" +
            "**The Three Fundamental Machine Ratios (All Dimensionless!):**\n" +
            "1. **Mechanical Advantage (MA, Force Ratio):** **MA = Load / Effort = L / E**. Varies with friction and load size.\n" +
            "2. **Velocity Ratio (VR, Distance Ratio):** **VR = (distance moved by effort) / (distance moved by load) = d_E / d_L**. Determined **strictly by machine geometry** — independent of friction!\n" +
            "3. **Efficiency (η):** **η = (Work output / Work input) × 100% = (L · d_L) / (E · d_E) × 100% = (MA / VR) × 100%**.\n\n" +
            "• **Ideal (Theoretical) Machine:** Zero friction, massless moving parts ⇒ W_out = W_in ⇒ **η = 100%** and **MA = VR**.\n" +
            "• **Real (Practical) Machine:** Always has **η < 100%** and **MA < VR**, because part of the input effort work is wasted **(a) overcoming friction** between moving parts (turning into heat/sound) and **(b) lifting moving parts** of the machine itself (e.g. lower pulley block, ropes).\n\n" +
            "**The Three Classes of Levers (Mnemonic: F–L–E = 1–2–3 for what sits in the MIDDLE!):**\n" +
            "• **First-Class Lever (Fulcrum in the middle):** Effort — **F** — Load. Examples: *crowbar, claw hammer, see-saw, scissors, pliers, beam balance, tin snips*. MA can be > 1, = 1, or < 1 depending on fulcrum position.\n" +
            "• **Second-Class Lever (Load in the middle):** Fulcrum — **L** — Effort. Examples: *wheelbarrow, nutcracker, bottle opener, paper guillotine, rowing oar (water as fulcrum)*. Effort arm > Load arm ALWAYS ⇒ **MA > 1 (always a force multiplier!)**.\n" +
            "• **Third-Class Lever (Effort in the middle):** Fulcrum — **E** — Load. Examples: *human forearm (biceps), sugar/ice tongs, tweezers, fishing rod, broom, spade, stapler*. Effort arm < Load arm ALWAYS ⇒ **MA < 1 (speed / distance / precision multiplier!)**.",
        keyFormula = "MA = \\frac{L}{E} \\quad | \\quad VR = \\frac{d_E}{d_L} \\quad | \\quad \\eta = \\frac{MA}{VR} \\times 100\\% = \\frac{L}{E \\cdot VR} \\times 100\\%",
        keyDistinctions =
          listOf(
            "Oiling / lubricating a machine decreases friction ⇒ MA INCREASES, Efficiency η INCREASES, Effort E DECREASES, while VR STAYS COMPLETELY UNCHANGED!",
            "First-class (F middle): scissors/crowbar/pliers • Second-class (L middle): wheelbarrow/nutcracker/bottle opener • Third-class (E middle): forearm/tongs/tweezers!",
            "A 3rd-class lever (MA < 1) is NOT useless — it trades force for LARGE, FAST movement at the tip (like throwing a cricket ball or sweeping with a broom!).",
            "Watch out: Efficiency > 100% is physically IMPOSSIBLE (would violate conservation of energy!). If your exam calculation gives 125%, re-check whether you flipped MA and VR!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Classify everyday tools (e.g. sugar tongs, bottle opener, claw hammer, human forearm) into 1st, 2nd, or 3rd class levers.",
            "JAMB Objective: State what happens to VR, MA, and η when a rusty machine is greased (VR unchanged; MA and η rise!).",
            "WAEC Paper 2 Theory: Prove that Efficiency = (MA / VR) × 100% starting from Work Output / Work Input, and give two reasons why η < 100%.",
            "WAEC Objective: Identify why a machine with MA = 0.6 is still beneficial (magnifies distance/speed of load).",
          ),
        examTip =
          "Memorize '1–2–3 → F–L–E' (Fulcrum middle = 1st, Load middle = 2nd, Effort middle = 3rd)! For a bottle opener, the cap edge hooks the LOAD in the middle while the tip rests as Fulcrum → 2nd class!",
        recap =
          "MA = L/E (varies with friction), VR = d_E/d_L (fixed geometry), η = (MA/VR)×100% < 100%. Levers: 1-F, 2-L, 3-E in the middle.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A mechanic greases the rusty axle bearings of a block-and-tackle pulley system used to lift identical engine blocks. Which combination correctly describes the effect on VR, MA, and efficiency η?",
              options =
                listOf(
                  "VR increases, MA increases, η increases",
                  "VR decreases, MA increases, η increases",
                  "VR stays constant, MA increases, η increases",
                  "VR stays constant, MA decreases, η increases",
                ),
              correctIndex = 2,
              hint = "Did greasing the bearings change the number of rope segments supporting the load?",
              explanation = "Velocity Ratio depends purely on geometry (rope segments), so lubrication leaves VR unchanged. Less friction means a smaller effort E lifts the same load L, so both MA (= L/E) and η (= MA/VR × 100%) increase.",
              optionExplanations =
                listOf(
                  "Lubrication does not alter the machine's physical geometry or rope count, so VR cannot increase.",
                  "VR is strictly fixed by rope/wheel geometry and does not decrease when friction drops.",
                  "Correct: VR is unchanged; lower effort E raises both MA and efficiency η.",
                  "Smaller effort E makes MA = L/E LARGER, not smaller!",
                ),
            ),
            MicroDrill(
              prompt = "Which of the following everyday instruments operates as a THIRD-CLASS lever (effort located between the fulcrum and the load)?",
              options = listOf("Wheelbarrow", "Nutcracker", "Claw hammer", "Pair of sugar tongs"),
              correctIndex = 3,
              hint = "Use F–L–E (1–2–3): picture where your fingers squeeze on sugar tongs vs where the hinge and sugar cube are!",
              explanation = "On sugar tongs, the hinge (Fulcrum) is at the rear, your fingers press (Effort) in the middle, and the sugar cube (Load) sits at the front tip — classic 3rd-class lever (F–E–L).",
              optionExplanations =
                listOf(
                  "Wheelbarrow has the heavy sand Load between the front wheel (F) and handles (E) → 2nd-class lever.",
                  "Nutcracker has the nut (Load) between the front hinge (F) and your hand squeeze (E) → 2nd-class lever.",
                  "Claw hammer pulling a nail pivots on its curved head (Fulcrum) in the middle → 1st-class lever.",
                  "Correct: sugar tongs place the Effort in the middle between hinge (F) and cube (L) → 3rd-class lever.",
                ),
            ),
          ),
      ),

      // ── 6. PULLEY SYSTEMS, INCLINED PLANES & WEDGES ──────────────────────────
      ConceptBlock(
        heading = "Pulley Systems, Inclined Planes & Wedge Machines",
        explanation =
          "**1. Pulley Systems:**\n" +
            "• **Single Fixed Pulley:** 1 rope supports the load ⇒ **VR = 1**. Ideally E = L (no force boost!), used purely to change an awkward upward lift into a comfortable downward pull.\n" +
            "• **Single Movable Pulley:** 2 rope segments support the load ⇒ **VR = 2**. To raise load by h, effort must pull **2h**.\n" +
            "• **Block-and-Tackle System:** Upper fixed block + lower movable block connected by one continuous rope. **VR = n = total number of pulleys = number of rope segments supporting the lower movable block.** *(Careful: do NOT count the free effort strand if it pulls DOWNWARD; DO count it if the final strand pulls UPWARD!)*\n" +
            "• **Including Weight w of Lower Movable Block (frictionless):** Upward tensions support BOTH load L and lower block w: **n E = L + w ⇒ E = (L + w) / n**. Efficiency becomes **η = [L / (L + w)] × 100%**. Notice that as Load L grows MUCH larger than fixed dead weight w, efficiency **RISES toward 100%** (in real life with friction, rises toward a ceiling < 100%)!\n\n" +
            "**2. Inclined Plane (Loading Ramp):** Pushing a crate of weight L up a ramp of **slant length l** and **vertical height h** inclined at angle θ (sin θ = h / l):\n" +
            "• **VR = d_E / d_L = l / h = 1 / sin θ**.\n" +
            "• Smaller angle θ (gentler ramp) gives a **LARGER VR** and requires less effort E, at the expense of pushing farther.\n" +
            "• **Rough Incline Energy Balance:** Work input = E · l; Useful work output = L · h; **Work wasted against friction = E · l − L · h = f_k · l**! Thus **E = L sin θ + f_k = L(sin θ + μ_k cos θ)**, and **η = sin θ / (sin θ + μ_k cos θ) × 100%**.\n\n" +
            "**3. Wedge (Double Inclined Plane):** Used in axes, chisels, knives, and doorstops to split or hold materials: **VR = slant length / wedge thickness** (sharper thin blades have higher VR).",
        keyFormula = "VR_{\\text{pulley}} = n \\; \\left(E = \\frac{L+w}{n}\\right) \\quad | \\quad VR_{\\text{incline}} = \\frac{l}{h} = \\frac{1}{\\sin\\theta} \\quad | \\quad W_{\\text{friction}} = El - Lh",
        keyDistinctions =
          listOf(
            "Counting pulley ropes: count ONLY rope segments pulling UP on the lower movable block (the final downward effort strand only redirects tension!).",
            "Work wasted lifting a load h high on ANY machine: W_wasted = W_in − W_out = (E × VR × h) − (L × h).",
            "Inclined plane VR = 1 / sin θ (uses SLANT length l ÷ height h), NOT 1 / tan θ (horizontal base ÷ height)!",
            "Why does efficiency of a block-and-tackle INCREASE with heavier load? Because the fixed weight w of the lower block becomes a smaller fraction of total weight (L + w)!",
          ),
        examTestAngles =
          listOf(
            "JAMB/WAEC Classic: 4- or 5-pulley block-and-tackle lifting load L at efficiency η — find effort E or work wasted against friction.",
            "WAEC Paper 2: Frictionless pulley system with lower movable block weight w — compute E = (L+w)/n and efficiency η = L/(L+w) × 100%.",
            "JAMB Objective: Given ramp angle θ (e.g. 30° ⇒ VR = 2) or length l & height h, calculate effort E or friction force f_k.",
            "WAEC Objective: Draw a neat 5-pulley block-and-tackle (3 pulleys in upper fixed block, 2 in lower movable block, fixed end tied to hook on lower block!).",
          ),
        examTip =
          "Odd number of pulleys (e.g. n = 5)? Always put the EXTRA pulley in the UPPER fixed block (3 top, 2 bottom) and tie the rope's fixed end to the bottom block so the effort pulls conveniently downward!",
        recap =
          "Block-and-tackle VR = n supporting ropes; with lower block w: E = (L+w)/n. Inclined plane VR = l/h = 1/sin θ; friction loss = El − Lh.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A 4-pulley block-and-tackle system (VR = 4) has negligible axle friction, but its lower movable pulley block weighs 40 N. What downward effort E is needed to raise a 160 N load steadily, and what is its efficiency?",
              options =
                listOf(
                  "E = 40 N, η = 100%",
                  "E = 50 N, η = 80%",
                  "E = 50 N, η = 75%",
                  "E = 80 N, η = 50%",
                ),
              correctIndex = 1,
              hint = "The 4 upward rope tensions must support BOTH the 160 N load AND the 40 N movable block!",
              explanation = "Total weight lifted = L + w = 160 + 40 = 200 N. So 4E = 200 ⇒ E = 50 N. Useful MA = 160 / 50 = 3.2; η = (3.2 / 4) × 100% = 80% (or 160 / 200 = 80%).",
              optionExplanations =
                listOf(
                  "40 N ignores the 40 N dead weight of the lower movable block!",
                  "Correct: E = (160 + 40)/4 = 50 N, and η = L/(L+w) = 160/200 = 80%.",
                  "E = 50 N is right, but η = 160/200 = 80%, not 75% (which wrongly divides 120/160).",
                  "80 N divides total weight 200 N by 2.5 instead of 4.",
                ),
            ),
            MicroDrill(
              prompt = "A uniform plank 10.0 m long is propped against a truck bed 2.5 m above the ground to act as a rough inclined plane with 62.5% efficiency. What parallel effort force pushes a 500 N oil drum steadily up the plank?",
              options = listOf("125 N", "160 N", "200 N", "312.5 N"),
              correctIndex = 2,
              hint = "First find VR = l / h = 10.0 / 2.5, then MA = (η/100) × VR, then E = L / MA.",
              explanation = "VR = 10.0 / 2.5 = 4.0. MA = 0.625 × 4.0 = 2.5. Required effort E = Load / MA = 500 / 2.5 = 200 N.",
              optionExplanations =
                listOf(
                  "125 N is the IDEAL frictionless effort (500 / 4.0), ignoring the 62.5% efficiency!",
                  "160 N miscalculates MA as 3.125.",
                  "Correct: VR = 4.0 ⇒ MA = 2.5 ⇒ E = 500 / 2.5 = 200 N (friction = 75 N).",
                  "312.5 N multiplies 500 × 0.625 directly without dividing by VR = 4.",
                ),
            ),
          ),
      ),

      // ── 7. SCREW JACK, WHEEL-AXLE, GEARS, HYDRAULIC & LAW OF A MACHINE ───────
      ConceptBlock(
        heading = "Screw Jack, Wheel-Axle, Gears & Practical Machine Graphs",
        explanation =
          "Four more high-yield rotary and fluid simple machines complete the JAMB & WAEC syllabus — notice how EVERY VR formula is simply **d_E ÷ d_L for ONE complete cycle**:\n\n" +
            "1. **Wheel and Axle (Well Windlass / Brace-and-Bit / Steering Column):** Large wheel of radius R rigidly joined to coaxial cylinder (axle) of radius r. In 1 full turn, effort unwinds 2πR while load rope winds 2πr: **VR = 2πR / 2πr = R / r = D / d**.\n" +
            "2. **Screw Jack (Car Jack / Vice / Micrometer):** Handle (tommy bar) of radius r moves 2πr in 1 full turn while the screw lifts the car by one **pitch p** (distance between consecutive threads): **VR = 2πr / p**. Because r ≫ p, VR is enormous (often 200–600!), enabling one person to lift a 1.5-tonne car. Thread friction keeps **η typically < 50%**, which is deliberately desirable — it makes the jack **self-locking (non-reversible)** so the car cannot spin the handle backward and fall when you let go!\n" +
            "3. **Gear Wheels (Bicycle Chain / Car Gearbox / Clockwork):** Effort turns the **driving gear** (N₁ teeth); load attaches to the **driven gear** (N₂ teeth): **VR = N_driven / N_driving = ω_driving / ω_driven** (number of turns of driver per 1 turn of driven wheel).\n" +
            "4. **Hydraulic Press (Pascal's Principle):** Small pump piston (radius r, diameter d, area a) and large ram piston (radius R, diameter D, area A). Equal fluid volume displaced (a·d_E = A·d_L) gives **VR = A / a = (R / r)² = (D / d)²**!\n\n" +
            "**WAEC Paper 2/3 — The Law of a Machine (E = aL + b):** When you measure effort E for steadily increasing loads L on any real machine and plot **E (vertical) against L (horizontal)**, you get a straight line with a **positive y-intercept**:\n" +
            "• **E = a L + b**, where **b** = effort needed at zero load to overcome friction & dead weight, and **slope a = ΔE / ΔL**.\n" +
            "• Dividing by L: E/L = a + b/L. As load L becomes very large (b/L → 0), **limiting (maximum) MA = 1 / a**.\n" +
            "• Therefore, **limiting (maximum) efficiency η_max = [1 / (a · VR)] × 100%**! On an **η vs L graph**, efficiency starts at 0 (when L = 0), climbs rapidly, and flattens asymptotically below η_max < 100%.",
        keyFormula = "VR_{\\text{wheel}} = \\frac{R}{r} \\; | \\; VR_{\\text{screw}} = \\frac{2\\pi r}{p} \\; | \\; VR_{\\text{gear}} = \\frac{N_{\\text{driven}}}{N_{\\text{driving}}} \\; | \\; VR_{\\text{hyd}} = \\left(\\frac{R}{r}\\right)^2 \\; | \\; \\eta_{\\max} = \\frac{100\\%}{a \\cdot VR}",
        keyDistinctions =
          listOf(
            "Hydraulic press SQUARES the radius/diameter ratio: (R/r)²! Wheel-and-axle uses the LINEAR ratio: R/r! Never swap them!",
            "Screw jack pitch p vs length r: always convert mm → cm (or both to metres) before calculating VR = 2πr / p!",
            "Gear train: if driving gear is SMALLER than driven gear (e.g. climbing hill in 1st gear), VR > 1 (torque boosted, speed reduced). If driver is LARGER (bicycle high gear), VR < 1 (speed boosted!).",
            "WAEC Paper 3 precautions for machine experiments: (1) Zero the spring balance before loading; (2) Pull spring balance steadily parallel to the inclined plane / rope; (3) Tap the inclined board lightly or move at constant slow speed (not accelerating!) to read dynamic effort; (4) Avoid parallax error when reading the scale.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Screw jack VR = 2πr/p using π = 22/7 and radius chosen as a multiple of 7 (e.g. 21 cm, 35 cm, 42 cm)!",
            "JAMB Objective: Hydraulic press given piston diameters (e.g. 4 cm & 20 cm) — classic trap is answering 5 instead of 5² = 25!",
            "WAEC Objective: Why must a car screw jack have efficiency less than 50%? (So friction prevents it from unwinding / running backward under load — self-locking!)",
            "WAEC Paper 3 Practical: Given E = aL + b and VR, extract limiting MA = 1/a and limiting efficiency = 100% / (a × VR).",
          ),
        examTip =
          "Whenever a JAMB screw-jack problem gives handle length 14, 21, 28, 35, or 70 cm, plug in π = 22/7 immediately — the 7 cancels cleanly without a calculator!",
        recap =
          "Wheel-axle VR = R/r; Screw VR = 2πr/p (self-locking when η < 50%); Gears VR = N_driven/N_driving; Hydraulic VR = (R/r)². Law E = aL + b ⇒ MA_max = 1/a.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A hydraulic car lift has a small pump piston of diameter 4.0 cm and a large ram piston of diameter 20.0 cm. What is the Velocity Ratio (VR) of the hydraulic lift?",
              options = listOf("5", "10", "25", "100"),
              correctIndex = 2,
              hint = "Piston area is proportional to diameter SQUARED: VR = A / a = (D / d)²!",
              explanation = "Diameter ratio D / d = 20.0 / 4.0 = 5. Velocity Ratio = (D / d)² = 5² = 25 (when the small piston travels 25 cm down, the large piston rises 1 cm).",
              optionExplanations =
                listOf(
                  "5 is the linear diameter ratio D / d — that is for a wheel-and-axle, NOT a hydraulic press!",
                  "10 doubles the ratio instead of squaring it.",
                  "Correct: VR = (D / d)² = (20 / 4)² = 5² = 25.",
                  "100 squares 10 erroneously (mixing radius and diameter!).",
                ),
            ),
            MicroDrill(
              prompt = "In a WAEC Paper 3 practical on a 5-pulley machine (VR = 5), a graph of Effort E (N) against Load L (N) yields the straight line E = 0.25 L + 12. What is the limiting (maximum possible) efficiency of this machine at very large loads?",
              options = listOf("25%", "60%", "80%", "100%"),
              correctIndex = 2,
              hint = "Slope a = 0.25 ⇒ limiting MA = 1 / a. Then η_max = (MA_max / VR) × 100%.",
              explanation = "From E = aL + b, slope a = 0.25 ⇒ limiting MA = 1 / 0.25 = 4.0. With VR = 5, limiting efficiency η_max = (4.0 / 5) × 100% = 80%.",
              optionExplanations =
                listOf(
                  "25% reads slope 0.25 directly as a percentage instead of inverting to get MA_max = 4.",
                  "60% miscalculates 3 / 5.",
                  "Correct: MA_max = 1 / 0.25 = 4.0 ⇒ η_max = (4.0 / 5) × 100% = 80%.",
                  "100% is impossible for a real machine with slope a > 1/VR (= 0.20).",
                ),
            ),
          ),
      ),
    )
}
