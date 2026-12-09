package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 01, Topic 4:
 * Newton's Three Laws of Motion, Linear Momentum & Impulse, Apparent Weight in Lifts,
 * Connected Pulleys, Conservation of Momentum & Collisions, Solid Friction & Inclined Planes,
 * Moments, Couples, Uniform/Two-Support Beams, Centre of Gravity, Stability & Paper 3 Practical.
 *
 * Syllabus basis: JAMB UTME Physics Sec. 2.4–2.6 (Dynamics, Friction & Equilibrium) &
 * WAEC WASSCE Physics Sec. I (Forces, Momentum & Equilibrium of Rigid Bodies) / Paper 3.
 */
object PhysicsTopic04Newton {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_04_newton_equilibrium",
      moduleId = "phys_mod_1",
      subjectId = "physics",
      title = "Newton's Laws, Momentum & Equilibrium",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 2.4–2.6 • WAEC Forces, Momentum & Moments",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 2.4–2.6 (Newton's Laws, Linear Momentum, Solid Friction & Equilibrium of Forces)",
          waecSection = "WAEC WASSCE Physics Sec. I (Motion & Force, Conservation of Momentum, Friction, Moments, Centre of Gravity & Stability)",
          jambObjectives =
            listOf(
              "Distinguish contact from field forces, interpret Newton's first law (inertia), and explain mass as the quantitative measure of inertia.",
              "Apply Newton's second law (F = ma = Δp/t), compute impulse and rebound force from velocity changes or force-time graphs, and solve apparent-weight lift problems.",
              "Identify true Newton's third-law action-reaction pairs, solve connected pulley (Atwood) systems, and apply conservation of linear momentum to elastic/inelastic collisions, recoil, and rocket propulsion.",
              "Differentiate static, limiting, and kinetic solid friction; compute μ = f/R and acceleration on smooth and rough inclined planes.",
              "Apply both conditions of rigid-body equilibrium (ΣF = 0 and ΣCW = ΣACW), calculate torque of a couple, solve single-pivot and two-support beam problems, and classify stable, unstable, and neutral equilibrium.",
            ),
          waecObjectives =
            listOf(
              "State Newton's three laws of motion clearly and deduce the conservation of linear momentum from the second and third laws.",
              "Distinguish between elastic and inelastic collisions in terms of momentum conservation and kinetic energy conservation.",
              "State the laws of solid friction, define coefficient of static and dynamic friction, describe methods of reducing friction, and explain angle of repose (tan θ = μ_s).",
              "Define moment of a force and a couple, verify the Principle of Moments, and solve numerical problems involving uniform and non-uniform metre rules and overhanging beams.",
              "Determine the centre of gravity of regular bodies and irregular laminae (plumb-line experiment) and link base width and C.G. height to stability.",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily examine F = ma, rebound impulse, momentum conservation in sticky collisions and gun recoil, apparent weight in lifts, friction on inclined planes, Principle of Moments on uniform metre rules, couples, and the three states of equilibrium.",
          jambSpecificFocus =
            "Rapid quantitative traps: rebound velocity reversal (Δp = 2mu), self-adjusting static friction below limiting value (f_s = F_applied < μ_s R), couple lever arm = diameter (not radius), tipping condition (far support reaction = 0), and constant-velocity net force = 0.",
          waecSpecificFocus =
            "Formal definitions of Newton's laws, impulse, couple, and C.G.; full Paper 2 step-by-step momentum derivations and kinetic energy loss comparisons; free-body diagrams for inclined planes and lifts; two-support bridge reactions with clear moment pivots.",
          waecPracticalFocus =
            "Paper 3 routinely tests balancing a uniform metre rule on a knife-edge (first locate natural C.G. G without loads, then balance known/unknown masses to plot d₂ vs 1/m₂ or y vs x and extract rule mass M_r from slope/intercept), inclined-plane friction, and irregular lamina plumb-line C.G. location with standard precautions.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Dynamics, Linear Momentum, Friction & Equilibrium",
              "Official WAEC WASSCE Physics Syllabus — Section I (Forces, Momentum, Equilibrium & Stability) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "SI units and derived force/momentum dimensions: 1 N = 1 kg·m/s² (Topic 1)",
          "Resolving weight W into parallel (mg sin θ) and perpendicular (mg cos θ) components on slopes (Topic 2)",
          "Signed velocity, acceleration, and area under graphs from Kinematics (Topic 3)",
        ),
      dependencySummary =
        "Topic 4 bridges Kinematics (HOW bodies move) with Dynamics (WHY forces change motion). Newton's laws, friction, and moments feed directly into Work, Energy & Simple Machines (Topic 5), Circular Motion & SHM (Topic 6), and Fluid Upthrust / Equilibrium (Topic 7).",
      learningOutcomes =
        listOf(
          "Distinguish contact and field forces and explain everyday inertia phenomena using Newton's First Law.",
          "Compute net force, impulse, rebound impact force, F–t graph area, and apparent weight inside accelerating or decelerating lifts.",
          "Separate true action-reaction pairs (acting on different bodies) from balanced equilibrium forces (acting on the same body).",
          "Solve Atwood pulley tension/acceleration and 1D elastic, inelastic, and recoil momentum problems, including kinetic energy loss.",
          "Apply static (self-adjusting), limiting, and kinetic friction equations to horizontal floors and inclined planes, including tan θ_c = μ_s.",
          "Calculate moments of perpendicular and angled forces, couple torque (F × d), uniform metre-rule weights, and two-support beam reactions including tipping limits.",
          "Determine centre of gravity (regular solids and irregular lamina plumb-line method), classify equilibrium states, and evaluate Paper 3 moments graph slopes.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Inertia",
            definition = "The natural reluctance of a body to change its state of rest or of uniform motion in a straight line unless acted upon by a net external force.",
            simpleMeaning = "How 'stubborn' an object is against starting, stopping, or turning — measured strictly by its mass.",
            examUsage = "A stationary lorry has greater inertia than a moving bicycle because mass (not speed!) governs inertia.",
          ),
          VocabularyEntry(
            term = "Linear Momentum (p)",
            definition = "The product of a body's mass and its velocity: p = mv. It is a vector pointing in the exact direction of velocity.",
            simpleMeaning = "'Quantity of motion' — how hard it is to stop a moving object.",
            examUsage = "Always assign + and − signs in head-on collisions and rebounds; SI unit is kg·m/s (equivalent to N·s).",
          ),
          VocabularyEntry(
            term = "Impulse (J)",
            definition = "The product of average net force and the time interval during which it acts: J = FΔt = m(v − u) = change in momentum.",
            simpleMeaning = "The total 'kick' delivered during a short impact; equals the area under a Force–Time graph.",
            examUsage = "Airbags keep Δp the same while lengthening Δt, slashing average force F on passengers.",
          ),
          VocabularyEntry(
            term = "Elastic vs Inelastic Collision",
            definition = "In an isolated system, linear momentum is conserved in BOTH; kinetic energy is conserved ONLY in a perfectly elastic collision.",
            simpleMeaning = "Sticky crashes lose K.E. to heat, sound, and bent metal, yet total momentum stays unchanged.",
            examUsage = "Never equate ½m₁u₁² + ½m₂u₂² = ½(m₁+m₂)v² when two bodies coalesce (stick together)!",
          ),
          VocabularyEntry(
            term = "Limiting Static Friction (f_L)",
            definition = "The maximum value of static frictional force reached at the exact instant a body is on the verge of sliding: f_L = μ_s R.",
            simpleMeaning = "The ceiling that static friction hits just before an object breaks loose and starts sliding.",
            examUsage = "If applied push F < f_L, the actual friction force equals F (not f_L!). Once moving, friction drops to kinetic f_k = μ_k R.",
          ),
          VocabularyEntry(
            term = "Moment of a Force (Torque)",
            definition = "The turning effect of a force about a fixed pivot, equal to the product of the force and the perpendicular distance from the pivot to its line of action: τ = F d_⊥.",
            simpleMeaning = "Leverage — pushing farther from a hinge gives a bigger twist for the same force.",
            examUsage = "SI unit is N·m (never write Joules for torque, because torque is a vector cross product, not energy).",
          ),
          VocabularyEntry(
            term = "Couple",
            definition = "A pair of equal, opposite, parallel forces whose lines of action do not coincide, producing pure rotation with zero net translational force.",
            simpleMeaning = "Two hands turning a steering wheel or twisting a tap from opposite sides.",
            examUsage = "Torque of a couple = ONE force × perpendicular distance between the two forces (diameter for a wheel!).",
          ),
          VocabularyEntry(
            term = "Centre of Gravity (C.G.)",
            definition = "The single point through which the resultant weight of a body appears to act regardless of the body's orientation.",
            simpleMeaning = "The exact balance point of an object — can lie outside the solid material (e.g. hollow ring or L-bracket).",
            examUsage = "For a uniform metre rule, C.G. sits at the 50.0 cm mark; lower C.G. and wider base maximise stability.",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic04NewtonPractice.workedExamples,
      guidedPractice = PhysicsTopic04NewtonPractice.guidedPractice,
      scenarios = PhysicsTopic04NewtonPractice.scenarios,
      misconceptions = PhysicsTopic04NewtonPractice.misconceptions,
      labType = PracticalLabType.TORQUE_MACHINES_LAB,
      labBrief =
        "Explore 3 live mechanics benches: (1) balance a uniform 100 cm metre rule with rule weight toggle, (2) crash trolleys in sticky vs elastic collisions tracking p and K.E., and (3) tilt a rough ramp past its critical angle of repose.",
      masteryProject = PhysicsTopic04NewtonPractice.masteryProject,
      cheatSheet = PhysicsTopic04NewtonPractice.cheatSheet,
      exercises = PhysicsTopic04NewtonPractice.exercises,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // ── 1. NEWTON'S FIRST LAW & INERTIA ──────────────────────────────────────
      ConceptBlock(
        heading = "Newton's First Law, Inertia & Static Force Equilibrium",
        explanation =
          "A force is any push or pull capable of changing a body's state of rest, uniform motion, direction, or shape. Forces fall into two fundamental families: **contact forces** (physical touching: normal reaction R, tension T, friction f, push/pull, air drag, upthrust) and **field (non-contact) forces** acting across empty space (gravitational weight W = mg, electrostatic force, magnetic force).\n\n" +
            "**Newton's First Law (Law of Inertia):** Every body continues in its state of rest, or of uniform motion in a straight line, unless compelled to change that state by an unbalanced (net) external force. Mathematically: ΣF = 0 ⇔ a = 0 ⇔ velocity is constant (either v = 0 *static equilibrium* or v = constant ≠ 0 *dynamic equilibrium*).\n\n" +
            "**Inertia and Mass:** Inertia is the intrinsic tendency of matter to resist any change in velocity. **Mass** (scalar, kg) is the exact quantitative measure of inertia — double the mass means double the resistance to acceleration. Notice that everyday examples confirm inertia: when a Lagos BRT bus brakes abruptly, standing passengers pitch forward because their upper bodies tend to keep moving at the bus's previous forward velocity; when a bus accelerates sharply from rest, passengers lurch backward; jerking a smooth card off a cup leaves a coin dropping straight into the cup; seatbelts supply the restraining external force needed to decelerate passengers safely with the car.",
        keyFormula = "\\Sigma \\vec{F} = 0 \\iff \\vec{a} = 0 \\iff \\vec{v} = \\text{constant} \\quad | \\quad W = mg",
        keyDistinctions =
          listOf(
            "Static equilibrium (v = 0, a = 0) vs Dynamic equilibrium (v = constant ≠ 0, a = 0): BOTH have zero net force (ΣF = 0)!",
            "Contact forces (friction, tension, normal reaction, viscous drag) require physical touch; Field forces (gravity, electric, magnetic) act across a vacuum.",
            "Inertia depends ONLY on mass (kg), NOT on velocity, speed, volume, or gravity — a 10 kg rock has the exact same inertia on the Moon as on Earth, even though its weight is 1/6th.",
            "Free-Body Diagram (FBD) rule: isolate ONE body and draw ONLY the external forces acting ON that body (never forces it exerts on other objects).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Ask for the net force on a car/aircraft cruising at high CONSTANT velocity (trap: multiplying m × v; true answer is 0 N!).",
            "JAMB Objective: Compare inertia of two objects with different masses and speeds (always pick the larger mass, even if stationary!).",
            "WAEC Paper 2 Theory: State Newton's first law accurately (must include BOTH 'rest' AND 'uniform motion in a straight line' plus 'net/external force').",
            "WAEC Objective: Explain why a dust-beaten carpet cleans itself or why seatbelts prevent windscreen impact using inertia.",
          ),
        examTip =
          "Never confuse 'moving fast' with 'has a net force'! An aircraft flying straight at a steady 900 km/h has thrust = drag and lift = weight, so net force = 0 N.",
        recap =
          "Newton's 1st Law defines inertia and equilibrium: ΣF = 0 means constant velocity (zero or nonzero). Mass alone measures inertia.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which of the following objects possesses the GREATEST inertia?",
              options =
                listOf(
                  "A 0.05 kg bullet flying horizontally at 600 m/s",
                  "A 2.0 kg football kicked at 25 m/s",
                  "A 15 kg bicycle coasting downhill at 8 m/s",
                  "A 40 kg bag of rice lying motionless on a shop floor",
                ),
              correctIndex = 3,
              hint = "Ask which physical quantity alone measures inertia: velocity, momentum, or mass?",
              explanation = "Inertia is strictly determined by mass, completely independent of speed. The 40 kg bag of rice has the largest mass, hence the greatest resistance to any change in motion.",
              optionExplanations =
                listOf(
                  "High speed gives the bullet kinetic energy and 30 kg·m/s momentum, but its tiny 0.05 kg mass gives it minimal inertia.",
                  "Momentum is 50 kg·m/s, yet mass is only 2.0 kg — much easier to accelerate than 40 kg.",
                  "15 kg is the largest moving mass listed, still less than half the 40 kg bag's mass.",
                  "Correct: inertia depends solely on mass, and 40 kg is the greatest mass here even at rest.",
                ),
            ),
            MicroDrill(
              prompt = "A 1,500 kg commercial bus cruises straight along a flat highway at a constant velocity of 20 m/s while its engine delivers a forward driving force of 3,200 N. What is the NET horizontal force acting on the bus?",
              options = listOf("0 N", "3,200 N", "15,000 N", "30,000 N"),
              correctIndex = 0,
              hint = "Read the key phrase 'constant velocity' and apply Newton's First Law.",
              explanation = "Constant velocity in a straight line means zero acceleration (a = 0). By Newton's First Law, resistive forces (air drag + rolling friction) exactly balance the 3,200 N driving thrust, so ΣF = 0 N.",
              optionExplanations =
                listOf(
                  "Correct: constant velocity ⇒ a = 0 ⇒ ΣF = ma = 0 N (driving thrust equals total drag).",
                  "3,200 N is only the forward engine force — it ignores the equal opposite 3,200 N air/road resistance.",
                  "15,000 N is the bus's downward weight (mg = 1,500 × 10), which is vertical and balanced by the road reaction.",
                  "30,000 kg·m/s is the bus's linear momentum (mv), not a force in Newtons!",
                ),
            ),
          ),
      ),

      // ── 2. NEWTON'S SECOND LAW, MOMENTUM, IMPULSE & LIFTS ────────────────────
      ConceptBlock(
        heading = "Newton's Second Law, Linear Momentum, Impulse & Lifts",
        explanation =
          "**Linear Momentum (p)** is the product of mass and velocity: p = mv (vector, SI unit kg·m/s = N·s). **Newton's Second Law** states that the rate of change of linear momentum of a body is directly proportional to the applied net force and takes place in the direction of that force:\n\n" +
            "F = Δp / Δt = (mv − mu) / t = m(v − u) / t = ma (for constant mass m). This defines the **Newton (1 N)**: the net force that accelerates a mass of 1 kg at 1 m/s².\n\n" +
            "**Impulse (J) & Force–Time Graphs:** Multiplying both sides by Δt gives **Impulse J = FΔt = m(v − u) = Δp**. On any Force–Time (F–t) graph (rectangular, triangular, or curved), the **area under the curve equals the impulse (total momentum change)**. Crucial safety application: in a car crash, the passenger's momentum change Δp = m(0 − u) is fixed by initial speed. Crumple zones, airbags, padded boxing gloves, catching a cricket ball by pulling your hands back, and bending your knees when landing all **increase contact time Δt**, thereby **reducing the average impact force F = Δp / Δt**.\n\n" +
            "**Rebound Sign Trap:** Momentum is a vector! If a ball hits a wall at +u and *stops* (v = 0), |Δp| = mu. If it *rebounds* backward at speed v (so velocity is −v), Δp = m(−v − u) = −m(u + v) — you **ADD** the speeds! For a perfectly elastic perpendicular rebound (v = −u), |Δp| = 2mu (DOUBLE the stopping impulse!).\n\n" +
            "**Apparent Weight inside a Lift (Elevator):** A bathroom scale measures the upward normal reaction R it exerts on a person of mass m (true weight mg downward):\n" +
            "• At rest OR moving at constant velocity (up or down): a = 0 ⇒ **R = mg** (normal weight).\n" +
            "• Accelerating UPWARD (+a) OR moving downward & braking (slowing down): **R = m(g + a)** (feels heavier!).\n" +
            "• Accelerating DOWNWARD (−a) OR moving upward & braking (slowing down): **R = m(g − a)** (feels lighter!).\n" +
            "• Cable snaps (free fall, a = g downward): **R = m(g − g) = 0** (apparent weightlessness!).",
        keyFormula = "F = \\frac{m(v - u)}{t} = ma \\quad | \\quad J = F\\Delta t = \\Delta p \\quad | \\quad R_{\\text{lift}} = m(g \\pm a)",
        keyDistinctions =
          listOf(
            "Same Δp, different Δt: airbags/crumple zones do NOT change total impulse Δp (if initial and final velocities match); they extend Δt to lower peak force F.",
            "Stopping vs Rebounding: stopping gives |Δp| = mu; bouncing back at equal speed gives |Δp| = 2mu (twice the impulse and twice the force for the same Δt!).",
            "Lift direction vs acceleration direction: going UP while SLOWING DOWN has downward acceleration ⇒ R = m(g − a) (lighter!). Going DOWN while SLOWING DOWN has upward acceleration ⇒ R = m(g + a) (heavier!).",
            "Continuous fluid/sand jet (variable mass): F = (Δm/Δt) × v for water stopping on a wall (or 2(Δm/Δt)v if rebounding directly backward).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Ball hits wall and bounces straight back — catch students who subtract (u − v) instead of adding (u + v)!",
            "JAMB/WAEC Objective: Calculate impulse from a triangular Force–Time graph (Area = ½ × base × F_peak).",
            "WAEC Paper 2 Theory: Find spring-scale reading in a lift across 3 phases (accelerating up, cruising, decelerating up) or explain why R = 0 in free fall.",
            "WAEC Objective: Explain why a cricketer draws hands backward while catching a fast ball (increases stopping time t, lowering impulsive force F).",
          ),
        examTip =
          "For lifts, ignore whether the lift is moving UP or DOWN — ask ONLY which way the ACCELERATION arrow points! Acceleration UP → m(g + a); Acceleration DOWN → m(g − a).",
        recap =
          "F = Δp/t = ma; Impulse = FΔt = area under F–t graph. Add speeds on perpendicular rebound. Lift scale reads R = m(g + a) for upward acceleration and m(g − a) for downward acceleration.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A 0.20 kg tennis ball travels horizontally at 15 m/s, strikes a concrete wall perpendicularly, and rebounds straight back at 10 m/s. If contact lasts 0.05 s, what is the magnitude of the average force exerted by the wall on the ball?",
              options = listOf("20 N", "40 N", "60 N", "100 N"),
              correctIndex = 3,
              hint = "Assign +15 m/s to the initial direction, so the rebound velocity is −10 m/s!",
              explanation = "Δp = m(v − u) = 0.20(−10 − 15) = 0.20(−25) = −5.0 kg·m/s. Average force magnitude |F| = |Δp| / t = 5.0 / 0.05 = 100 N.",
              optionExplanations =
                listOf(
                  "20 N uses (15 − 10) = 5 m/s instead of reversing the rebound sign: 0.20 × 5 / 0.05 = 20 N (classic rebound trap!).",
                  "40 N computes only the rebound part 0.20 × 10 / 0.05, ignoring stopping the incoming 15 m/s motion.",
                  "60 N computes only the stopping force 0.20 × 15 / 0.05, forgetting the ball also bounced back at 10 m/s.",
                  "Correct: opposite directions give |Δv| = 15 + 10 = 25 m/s ⇒ F = 0.20 × 25 / 0.05 = 100 N.",
                ),
            ),
            MicroDrill(
              prompt = "A 60 kg passenger stands on a calibrated weighing scale inside a lift that is accelerating DOWNWARD at 2.0 m/s² (take g = 10 m/s²). What force does the scale read?",
              options = listOf("120 N", "480 N", "600 N", "720 N"),
              correctIndex = 1,
              hint = "Downward acceleration means net downward force mg − R = ma.",
              explanation = "Resolving downward: mg − R = ma ⇒ R = m(g − a) = 60(10 − 2.0) = 60 × 8.0 = 480 N (passenger feels lighter).",
              optionExplanations =
                listOf(
                  "120 N is the NET unbalanced force ma = 60 × 2.0, not the upward normal reaction R.",
                  "Correct: R = m(g − a) = 60 × 8.0 = 480 N.",
                  "600 N (= mg) would only read if the lift were stationary or moving at constant velocity.",
                  "720 N (= m(g + a)) applies when acceleration is UPWARD (accelerating up or braking while descending).",
                ),
            ),
          ),
      ),

      // ── 3. NEWTON'S THIRD LAW, PULLEYS & MOMENTUM CONSERVATION ───────────────
      ConceptBlock(
        heading = "Newton's Third Law, Pulleys & Momentum Conservation",
        explanation =
          "**Newton's Third Law:** To every action force, there is an equal and opposite reaction force: F_{A on B} = −F_{B on A}. Every true third-law pair satisfies **four strict tests**: (1) equal magnitude, (2) exact opposite direction, (3) same fundamental type of force (e.g. both gravitational, or both contact normal), and (4) **act on TWO DIFFERENT bodies**. Because they act on different objects, action and reaction forces **never cancel each other out**!\n\n" +
            "**Connected Bodies & Atwood's Machine (Smooth Pulley):** When two masses m₁ and m₂ (with m₂ > m₁) hang over a light frictionless pulley by an inextensible string, both share the same acceleration magnitude a and uniform string tension T:\n" +
            "• For rising m₁: T − m₁g = m₁a. For falling m₂: m₂g − T = m₂a.\n" +
            "• Adding eliminates T: **(m₂ − m₁)g = (m₁ + m₂)a ⇒ a = (m₂ − m₁)g / (m₁ + m₂)**.\n" +
            "• Substituting back yields **T = 2 m₁ m₂ g / (m₁ + m₂)** (notice m₁g < T < m₂g always!).\n\n" +
            "**Conservation of Linear Momentum (Derived from 2nd & 3rd Laws):** When body A collides with body B in an **isolated (closed) system** (zero net external force), during contact time t, Newton's 3rd law gives F_{AB} = −F_{BA}. Multiplying by t gives equal and opposite impulses: m₁(v₁ − u₁) = −m₂(v₂ − u₂), which rearranges to **m₁u₁ + m₂u₂ = m₁v₁ + m₂v₂**.\n\n" +
            "**Three Collision & Explosion Cases:**\n" +
            "1. **Perfectly Elastic:** Both momentum AND kinetic energy are conserved (ideal gas atoms, near-elastic billiard balls).\n" +
            "2. **Inelastic / Perfectly Inelastic (Coalescing):** Momentum IS conserved; kinetic energy is **NOT** conserved (part converts into heat, sound, light, and permanent deformation). When bodies stick together: **m₁u₁ + m₂u₂ = (m₁ + m₂)v**.\n" +
            "3. **Explosions, Recoil & Rockets:** Initial momentum is zero: **0 = m₁v₁ + m₂v₂ ⇒ v_recoil = −(m_bullet / m_rifle) v_bullet**. Rockets work in empty space (no air to 'push against'!) because expelling hot exhaust gas backward produces an equal forward thrust on the rocket.",
        keyFormula = "m_1 u_1 + m_2 u_2 = m_1 v_1 + m_2 v_2 \\quad | \\quad a = \\frac{(m_2 - m_1)g}{m_1 + m_2}, \\; T = \\frac{2m_1 m_2 g}{m_1 + m_2}",
        keyDistinctions =
          listOf(
            "Book on table: weight W (Earth pulling book down) and normal force R (table pushing book up) are BALANCED forces on the SAME body — NOT a 3rd-law pair! The reaction to Earth pulling book down is the book pulling Earth UP.",
            "Elastic collision: p conserved AND K.E. conserved. Inelastic collision: p conserved, K.E. DECREASES (ΔK.E. = K.E._before − K.E._after > 0).",
            "Explosion/gun recoil: total momentum stays ZERO (opposite signs cancel), while total K.E. INCREASES (sourced from chemical energy of gunpowder!).",
            "Smaller mass in a recoil gets the MUCH larger speed AND larger share of kinetic energy (since K.E. = p² / 2m and both share equal |p|!).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Identify the true Newton's 3rd-law reaction pair to a book's weight (classic trap is picking normal reaction R!).",
            "JAMB/WAEC Calculation: Head-on sticky collision where bodies move in OPPOSITE directions (requires negative velocity for one body!).",
            "WAEC Paper 2 Theory: Prove conservation of linear momentum from Newton's 2nd and 3rd laws, and compute % kinetic energy lost in an inelastic crash.",
            "JAMB Objective: Explain how a rocket accelerates in the vacuum of space (momentum conservation / 3rd law with expelled exhaust gases — NOT pushing on air!).",
          ),
        examTip =
          "In a gun recoil, the bullet and rifle receive EQUAL and OPPOSITE momenta — NOT equal kinetic energies! The lighter bullet carries almost all the K.E. because K.E. = p²/(2m).",
        recap =
          "Action–reaction pairs act on TWO different bodies. In any isolated system, Σp_before = Σp_after always; K.E. is conserved only in elastic collisions.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A Physics textbook rests motionless on a horizontal wooden desk. According to Newton's Third Law, what is the exact reaction force to the Earth's downward gravitational pull (weight) on the textbook?",
              options =
                listOf(
                  "The upward normal contact force exerted by the desk on the textbook",
                  "The downward contact push exerted by the textbook on the desk",
                  "The upward gravitational pull exerted by the textbook on the Earth",
                  "The static friction force preventing the textbook from sliding",
                ),
              correctIndex = 2,
              hint = "Swap the two interacting objects ('Earth on textbook' → 'textbook on Earth') and keep the SAME force type!",
              explanation = "Newton's 3rd-law pairs always swap agent/receiver and share the same interaction type: 'Earth pulls textbook gravitationally down' pairs with 'textbook pulls Earth gravitationally up'.",
              optionExplanations =
                listOf(
                  "The upward normal force acts on the SAME body (the textbook) and is a contact force, not gravitational — it merely balances weight under the 1st Law.",
                  "The textbook's downward push on the desk pairs with the desk's upward normal force on the textbook, not with gravity.",
                  "Correct: equal magnitude, opposite direction, same gravitational type, acting on the two different bodies (Earth and textbook).",
                  "On a horizontal desk with no sideways push, static friction is zero and perpendicular to weight.",
                ),
            ),
            MicroDrill(
              prompt = "A 3.0 kg trolley moving East at 6.0 m/s collides head-on with a 2.0 kg trolley moving West at 4.0 m/s on a frictionless track. If they stick together on impact, what is their common velocity immediately afterward?",
              options = listOf("2.0 m/s East", "2.0 m/s West", "5.2 m/s East", "10.0 m/s East"),
              correctIndex = 0,
              hint = "Take East as positive (+), so West velocity is −4.0 m/s, then divide net momentum by total mass 5.0 kg.",
              explanation = "Total p_before = (3.0 × +6.0) + (2.0 × −4.0) = +18.0 − 8.0 = +10.0 kg·m/s. Combined mass = 5.0 kg ⇒ v = +10.0 / 5.0 = +2.0 m/s (East).",
              optionExplanations =
                listOf(
                  "Correct: (+18 − 8) / (3 + 2) = +10 / 5 = +2.0 m/s East.",
                  "The sign is positive (+10 > 0) because the eastward trolley carries greater momentum (18 vs 8 kg·m/s).",
                  "5.2 m/s adds the momenta (+18 + 8 = 26 ÷ 5), ignoring that the trolleys travelled in OPPOSITE directions!",
                  "10.0 kg·m/s is the total net momentum before dividing by the combined mass of 5.0 kg.",
                ),
            ),
          ),
      ),

      // ── 4. SOLID FRICTION & INCLINED PLANES ──────────────────────────────────
      ConceptBlock(
        heading = "Solid Friction & Inclined-Plane Force Equilibrium",
        explanation =
          "**Solid Friction** is a tangential contact force that opposes relative sliding (or the tendency to slide) between two dry surfaces in contact. Microscopically, even polished metal surfaces have tiny peaks (*asperities*) that interlock and form cold-welded molecular bonds.\n\n" +
            "**Three Regimes of Solid Friction:**\n" +
            "1. **Static Friction (f_s):** Acts when a body is at rest under a sideways pull. It is **self-adjusting** — it exactly equals the applied pull up to a ceiling: **0 ≤ f_s ≤ μ_s R**.\n" +
            "2. **Limiting Static Friction (f_L):** The peak static friction right on the verge of motion: **f_L = μ_s R**.\n" +
            "3. **Kinetic / Dynamic Friction (f_k):** Acts once sliding begins: **f_k = μ_k R**. For the same pair of surfaces, **μ_k < μ_s** always (it is harder to *start* pushing a stalled car than to *keep* it moving!).\n\n" +
            "**Laws of Solid Friction:** (1) Opposes relative motion between surfaces; (2) Depends on the nature/roughness of the two surfaces; (3) Is directly proportional to the normal reaction R (f = μR); (4) Is **independent of the apparent area of contact** (for the same normal reaction); (5) Kinetic friction is approximately independent of low sliding speed.\n\n" +
            "**Rough Inclined Plane at Angle θ:** For a mass m on a slope inclined at θ to the horizontal, weight mg resolves into **mg sin θ** parallel down the slope and **mg cos θ** perpendicular into the slope, giving **R = mg cos θ** (so f_L = μ_s mg cos θ, NOT μ_s mg!).\n" +
            "• **Angle of Repose / Friction (θ_c):** Tilt a ramp slowly until the block *just* begins to slide. Then mg sin θ_c = μ_s mg cos θ_c ⇒ **μ_s = tan θ_c** (mass cancels out!).\n" +
            "• **Sliding down a rough slope:** Net force = mg sin θ − μ_k mg cos θ ⇒ **a = g(sin θ − μ_k cos θ)**.\n\n" +
            "**Advantages** (walking, tyres gripping road, brakes, nails/screws holding, match lighting) vs **Disadvantages** (wear and tear, wasted heat energy, lowered machine efficiency). **Reducing friction:** lubrication (oil/grease film), ball/roller bearings (sliding → rolling), streamlining (for fluids), air cushions, smoothing/polishing (note: ultra-polishing metals can increase molecular adhesion!).",
        keyFormula = "f_L = \\mu_s R, \\; f_k = \\mu_k R \\; (\\mu_k < \\mu_s) \\quad | \\quad \\mu_s = \\tan\\theta_c \\quad | \\quad a = g(\\sin\\theta - \\mu_k\\cos\\theta)",
        keyDistinctions =
          listOf(
            "Static friction f_s is SELF-ADJUSTING (equals F_applied whenever F_applied < f_L). Only use f_L = μ_s R at the instant motion is ABOUT to begin!",
            "Normal reaction R = mg ONLY on a flat horizontal surface with horizontal pulls. On a slope at angle θ, R = mg cos θ. If pulled upward at angle α, R = mg − F sin α (less friction — easier to pull a suitcase than push it!).",
            "Dry solid friction is independent of apparent contact area (a brick flat vs on edge has same f_L = μ_s mg!), whereas fluid viscosity depends on speed and surface area.",
            "Coefficient of friction μ = f / R is strictly DIMENSIONLESS (no unit!) because it divides Newtons by Newtons.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Give F_applied smaller than μ_s R and ask for the actual friction force acting (trap: reporting μ_s R instead of F_applied!).",
            "JAMB/WAEC Objective: Why is it easier to pull a lawnmower than push it at the same angle to the horizontal? (Pulling reduces R = mg − F sin α, lowering friction!).",
            "WAEC Calculation: Given critical angle θ where a block just slides, compute μ_s = tan θ — independent of block mass.",
            "WAEC Paper 2 Theory: State four laws of solid friction and distinguish static from dynamic friction (with sketch of f vs F_applied showing peak drop from f_L to f_k).",
          ),
        examTip =
          "Always check FIRST whether the applied force beats f_L = μ_s R! If F_applied ≤ f_L, the object stays at rest (a = 0) and friction = F_applied — NOT μ_s R!",
        recap =
          "Self-adjusting static friction peaks at f_L = μ_s R, then drops to kinetic f_k = μ_k R. On an incline, R = mg cos θ and tipping-into-slide angle satisfies μ_s = tan θ_c.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A 10 kg wooden crate rests on a rough horizontal concrete floor (μ_s = 0.40, μ_k = 0.30, g = 10 m/s²). A worker pulls it horizontally with a steady force of 25 N. What is the magnitude of the friction force acting on the crate?",
              options = listOf("25 N", "30 N", "40 N", "100 N"),
              correctIndex = 0,
              hint = "Compute the limiting friction f_L = μ_s R first and compare it with the 25 N pull.",
              explanation = "Normal reaction R = mg = 100 N. Limiting static friction f_L = 0.40 × 100 = 40 N. Because the 25 N pull is LESS than 40 N, the crate remains stationary, and self-adjusting static friction matches the pull: f_s = 25 N.",
              optionExplanations =
                listOf(
                  "Correct: 25 N < f_L (40 N), so the crate stays at rest and static friction exactly balances the 25 N pull.",
                  "30 N (= μ_k R) only acts once the crate is already sliding; it has not broken loose yet!",
                  "40 N (= μ_s R) is the MAXIMUM possible static friction — if 40 N pushed back against 25 N, the crate would accelerate backward!",
                  "100 N is the vertical normal reaction R (= mg), not the horizontal friction force.",
                ),
            ),
            MicroDrill(
              prompt = "A uniform wooden block placed on a hinged plank just begins to slide downward when the plank reaches an angle of 30° to the horizontal. What is the coefficient of limiting static friction μ_s between block and plank?",
              options = listOf("0.50", "0.58", "0.87", "1.73"),
              correctIndex = 1,
              hint = "At the instant of slipping, mg sin θ = μ_s mg cos θ.",
              explanation = "Dividing mg sin 30° = μ_s mg cos 30° by mg cos 30° gives μ_s = tan 30° = 1/√3 ≈ 0.577 ≈ 0.58.",
              optionExplanations =
                listOf(
                  "0.50 equals sin 30°, forgetting that normal reaction also shrinks by cos 30°!",
                  "Correct: μ_s = tan 30° = 0.500 / 0.866 ≈ 0.58.",
                  "0.87 equals cos 30°, not tan 30°.",
                  "1.73 equals cot 30° (= cos 30° / sin 30°), inverting the fraction.",
                ),
            ),
          ),
      ),

      // ── 5. MOMENTS, COUPLES & ROTATIONAL EQUILIBRIUM ─────────────────────────
      ConceptBlock(
        heading = "Moment of a Force, Couples & Rotational Equilibrium",
        explanation =
          "A force can both push a body sideways (*translation*) and twist it around an axis (*rotation*). The **Moment of a Force (Torque, τ)** about a pivot O measures its turning effect:\n\n" +
            "**τ = F × d_⊥**, where d_⊥ is the **perpendicular distance** from pivot O to the *line of action* of the force. If a force F acts at distance r from the pivot at an angle θ to the lever arm, resolve perpendicularly: **τ = F r sin θ**. Note: if the line of action passes *directly through* the pivot (d_⊥ = 0 or θ = 0°/180°), the moment is **zero**! That is why door handles sit as far as possible from hinges and mechanics use long spanners for rusted wheel nuts.\n\n" +
            "**SI Unit Distinction:** Moment has units **N·m** (Newton-metre). Although work/energy also equals force × distance, **never call torque 'Joules'** — work multiplies *parallel* force and displacement (scalar dot product), whereas torque multiplies *perpendicular* force and lever arm (vector cross product).\n\n" +
            "**Two Necessary & Sufficient Conditions for Rigid-Body Equilibrium:**\n" +
            "1. **Translational Equilibrium:** Net force is zero (ΣF_x = 0 and ΣF_y = 0; for parallel vertical forces, **Sum of Upward Forces = Sum of Downward Forces**).\n" +
            "2. **Rotational Equilibrium (Principle of Moments):** Sum of clockwise moments equals sum of anticlockwise moments about **ANY** chosen pivot point (**Στ_CW = Στ_ACW**).\n\n" +
            "**Couple (Pure Rotation):** Two equal, opposite, parallel forces whose lines of action are separated by perpendicular distance d form a **couple** (examples: turning a car steering wheel, twisting a water tap, turning a screwdriver or corkscrew). Notice ΣF = F − F = 0 (cannot cause linear acceleration!), yet it produces a non-zero turning torque: **τ_couple = F × d** (ONE force × perpendicular gap between the two forces). Remarkably, a couple's torque is **identical about every point in the plane** and cannot be balanced by a single force — only by an equal opposite couple!",
        keyFormula = "\\tau = F d_{\\perp} = F r \\sin\\theta \\quad | \\quad \\tau_{\\text{couple}} = F \\times d_{\\text{sep}} \\quad | \\quad \\Sigma\\tau_{\\text{CW}} = \\Sigma\\tau_{\\text{ACW}}",
        keyDistinctions =
          listOf(
            "Single-force moment τ = F × (distance to pivot) depends on pivot choice; Couple torque τ = F × (distance between the two forces) is INDEPENDENT of pivot choice!",
            "Steering wheel / valve wheel trap: distance d between two opposite rim forces is the DIAMETER (2r), NOT the radius r! Multiplying F × 2r already accounts for BOTH forces (F·r + F·r = 2Fr).",
            "Do NOT double-count a couple as 2F × d! It is ONE force F times full separation d.",
            "Torque (N·m, vector, perpendicular d) vs Work (J = N·m, scalar, parallel d): same base dimensions [ML²T⁻²], completely different physical meaning.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Force applied at angle θ (e.g. 30°) to a spanner or rod — students forget sin θ!",
            "JAMB/WAEC Objective: Calculate couple torque on a wheel when given the RADIUS r (must double r to diameter d = 2r!).",
            "WAEC Paper 2 Theory: Define a couple, give 3 everyday examples, and state the two conditions for equilibrium of a rigid body under parallel coplanar forces.",
            "JAMB Conceptual: Ask whether a single force can balance a couple (NO — only another equal and opposite couple!).",
          ),
        examTip =
          "For a wheel turned by two opposite rim forces F with radius r: sum both moments about the centre = F·r + F·r = F(2r) = F × diameter. You'll never double-count or halve it!",
        recap =
          "Torque τ = F r sin θ (N·m). Full equilibrium needs BOTH ΣF = 0 and ΣCW = ΣACW. Couple torque = ONE force × perpendicular separation (diameter on a wheel).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A mechanic pulls the end of a 0.50 m spanner with a force of 40 N directed at 30° to the spanner shaft. What is the magnitude of the turning moment about the nut?",
              options = listOf("10.0 N·m", "17.3 N·m", "20.0 N·m", "40.0 N·m"),
              correctIndex = 0,
              hint = "Only the component perpendicular to the spanner (F sin 30°) turns the nut!",
              explanation = "τ = F r sin θ = 40 × 0.50 × sin 30° = 20 × 0.5 = 10.0 N·m.",
              optionExplanations =
                listOf(
                  "Correct: perpendicular force is 40 sin 30° = 20 N; moment = 20 × 0.50 = 10.0 N·m.",
                  "17.3 N·m uses cos 30° (parallel component along the shaft, which tries to pull the spanner off the nut rather than turn it!).",
                  "20.0 N·m ignores the 30° angle, assuming the pull is fully perpendicular (90°).",
                  "40.0 N·m divides by 0.50 instead of multiplying, or omits both 0.50 and sin 30°.",
                ),
            ),
            MicroDrill(
              prompt = "A driver grips opposite edges of a circular steering wheel of RADIUS 0.20 m and applies two equal, opposite tangential forces of 25 N each to turn a corner. What is the torque of the couple produced?",
              options = listOf("5.0 N·m", "10.0 N·m", "20.0 N·m", "25.0 N·m"),
              correctIndex = 1,
              hint = "The perpendicular distance between opposite edges of a circle is the DIAMETER (2r), not the radius!",
              explanation = "Diameter d = 2 × 0.20 = 0.40 m. Couple torque τ = F × d = 25 × 0.40 = 10.0 N·m. (Equivalently, about the centre: 25(0.20) + 25(0.20) = 10.0 N·m.)",
              optionExplanations =
                listOf(
                  "5.0 N·m uses radius 0.20 m instead of full separation diameter 0.40 m — counting only ONE hand!",
                  "Correct: τ = F × diameter = 25 × 0.40 = 10.0 N·m.",
                  "20.0 N·m double-counts the forces as (2F) × d = 50 × 0.40 = 20 N·m!",
                  "25.0 N is just the magnitude of one applied force, not a moment in N·m.",
                ),
            ),
          ),
      ),

      // ── 6. UNIFORM BEAMS, METRE RULES & TWO-SUPPORT EQUILIBRIUM ──────────────
      ConceptBlock(
        heading = "Uniform Beams, Metre Rules & Two-Support Equilibrium",
        explanation =
          "Solving beam and metre-rule problems systematically guarantees full marks in both JAMB objectives and WAEC Paper 2 structured questions.\n\n" +
            "**Uniform vs Non-Uniform Beams:**\n" +
            "• A **uniform** rod or metre rule (length 100 cm) has identical cross-section and density throughout, so its own weight W acts strictly at its **geometric midpoint (50.0 cm mark)**.\n" +
            "• A **non-uniform** rod (e.g. tapered log, baseball bat) has its weight acting at its stated centre of gravity (closer to the heavier end).\n" +
            "• A **light** rod means its own weight is negligible (W ≈ 0).\n\n" +
            "**Golden Lever-Arm Rule:** Always compute every distance **FROM THE CHOSEN PIVOT**: d = |x_force − x_pivot|. Never plug raw ruler readings (like 10 cm or 85 cm) directly into F × d unless the pivot happens to be at 0 cm!\n\n" +
            "**Four-Step Method for Two-Support Bridges & Planks (Supports A and B):**\n" +
            "1. Sketch the horizontal line showing length, **all downward weights** (including the beam's own weight at midpoint!), and **both upward support reactions R_A and R_B**.\n" +
            "2. **Choose support A as your pivot** — this makes R_A's moment ZERO (d = 0), instantly isolating R_B from ΣCW = ΣACW!\n" +
            "3. Use vertical force balance **R_A + R_B = ΣW_down** to find R_A.\n" +
            "4. *(Quick WAEC self-check)*: Take moments about B to verify R_A matches!\n\n" +
            "**On the Point of Tilting / Tipping (Overhanging Beam):** Suppose a plank rests on piers P and Q with an overhang past Q. As a heavy load walks out beyond Q toward the far tip, R_Q increases while R_P decreases. At the exact instant the plank is **about to lift off P and tilt about Q**, the contact force at the far support drops to zero: **R_P = 0**! Take moments directly about Q (ignoring R_P = 0) to find the maximum safe load or overhang distance.",
        keyFormula = "d = |x_{\\text{force}} - x_{\\text{pivot}}| \\quad | \\quad R_A + R_B = \\Sigma W_{\\text{down}} \\quad | \\quad \\text{Tipping about } Q \\implies R_P = 0",
        keyDistinctions =
          listOf(
            "Single knife-edge pivot: R = sum of ALL hanging loads PLUS the rule's own weight W_rule (students often forget to add W_rule!).",
            "Units shortcut on balance equations: cm cancels cm on both sides of F₁ d₁ = F₂ d₂, saving conversion time — BUT when reporting a single torque in SI N·m, you MUST convert cm → m (÷ 100)!",
            "Light beam (ignore beam weight) vs Uniform beam (MUST include W at midpoint L/2!). Read the first adjective carefully!",
            "Just about to tilt about pivot Q ⇒ R_P = 0 AND R_Q bears 100% of the total downward weight!",
          ),
        examTestAngles =
          listOf(
            "JAMB/WAEC Classic: Uniform 100 cm metre rule balanced off-centre with one hanging mass — find rule weight W and knife-edge reaction R.",
            "WAEC Paper 2: Non-uniform girder balanced at two different points or supported by two vertical ropes T₁ and T₂ — find both tensions.",
            "JAMB Higher-Order: Uniform plank overhanging a trestle — find how far beyond the trestle a painter can walk before the plank tips (set far R = 0).",
            "JAMB Trap: Shifting the pivot point or adding an extra mass — forgetting to include the rule's own weight at 50 cm!",
          ),
        examTip =
          "Always place your imaginary pivot right ON TOP of an unknown reaction force (R_A or T₁). That multiplies the unwanted unknown by 0 and solves the other unknown in one line!",
        recap =
          "Put uniform weight W at midpoint L/2. Measure every lever arm from the pivot (|x − x_p|). On two supports, take moments about one support to eliminate its reaction; at tipping, the far support reaction is 0.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A uniform 100 cm metre rule balances horizontally on a knife-edge placed at the 35 cm mark when a 30 N load is suspended at the 10 cm mark. What is the weight W of the metre rule?",
              options = listOf("8.6 N", "20 N", "50 N", "75 N"),
              correctIndex = 2,
              hint = "Measure BOTH distances from the 35 cm knife-edge: load is at 10 cm (25 cm left), rule weight is at 50 cm (15 cm right).",
              explanation = "ACW moment = 30 × (35 − 10) = 30 × 25 = 750 N·cm. CW moment (rule weight at 50 cm) = W × (50 − 35) = 15 W. Equating: 15 W = 750 ⇒ W = 50 N. (Pivot reaction R = 30 + 50 = 80 N.)",
              optionExplanations =
                listOf(
                  "8.6 N uses raw ruler readings 30 × 10 = 35 W instead of distances from the 35 cm pivot!",
                  "20 N uses raw 10 cm for the load (30 × 10 = 15 W), forgetting the load is 25 cm from the pivot.",
                  "Correct: 30 × 25 = W × 15 ⇒ W = 750 / 15 = 50 N.",
                  "75 N places the rule's weight at the 45 cm mark (10 cm away) instead of the 50 cm midpoint (15 cm away).",
                ),
            ),
            MicroDrill(
              prompt = "A uniform 4.0 m bridge plank weighing 200 N rests on two supports A (at 0 m) and B (at 4.0 m). A 400 N boy stands 1.0 m from support A. What are the upward reactions R_A and R_B?",
              options =
                listOf(
                  "R_A = 200 N, R_B = 400 N",
                  "R_A = 300 N, R_B = 300 N",
                  "R_A = 400 N, R_B = 200 N",
                  "R_A = 500 N, R_B = 100 N",
                ),
              correctIndex = 2,
              hint = "Take moments about A (0 m): plank weight acts at 2.0 m, boy acts at 1.0 m, and R_B pushes up at 4.0 m.",
              explanation = "Moments about A: R_B × 4.0 = 200(2.0) + 400(1.0) = 400 + 400 = 800 ⇒ R_B = 200 N. Vertical balance: R_A = (200 + 400) − 200 = 400 N. Notice R_A > R_B because the boy stands closer to A!",
              optionExplanations =
                listOf(
                  "Swaps R_A and R_B — the support CLOSER to the boy (A) must carry the LARGER load!",
                  "300 N each would only hold if the boy stood right at the 2.0 m midpoint.",
                  "Correct: R_B = (400 + 400)/4 = 200 N and R_A = 600 − 200 = 400 N.",
                  "500 N / 100 N ignores the plank's own 200 N weight (400 × 1 / 4 = 100 N for R_B) and adds 200 N entirely to A.",
                ),
            ),
          ),
      ),

      // ── 7. CENTRE OF GRAVITY, STABILITY & WAEC PAPER 3 PRACTICAL ─────────────
      ConceptBlock(
        heading = "Centre of Gravity, Stability & Practical Moments",
        explanation =
          "The **Centre of Gravity (C.G.)** of a body is the point through which its resultant gravitational weight acts for all orientations. (In a uniform gravitational field it coincides with the *centre of mass*.) For uniform regular shapes:\n" +
            "• Rod: midpoint (L/2) • Rectangle/square/parallelogram: intersection of diagonals • Circle/sphere/cylinder: geometric centre • **Hollow ring / doughnut / boomerang:** geometric centre (**OUTSIDE the solid material!**) • **Triangle:** intersection of medians (centroid, **h/3** above base) • **Solid cone / pyramid:** along axis at **h/4** above base (hollow cone: **h/3**).\n\n" +
            "**Irregular Lamina (Plumb-Line Experiment):** Punch 3 small well-spaced pinholes near the edge of a flat cardboard lamina. Suspend it freely from hole A on a horizontal pin so it swings smoothly and comes to rest. Hang a weighted plumb-line from the same pin and mark the vertical line on the card. Repeat for holes B and C. All lines intersect at ONE point — the **Centre of Gravity** (the third line checks accuracy!).\n\n" +
            "**Three States of Equilibrium (Displace Slightly & Watch C.G. Height!):**\n" +
            "1. **Stable Equilibrium:** On slight tilt, **C.G. RISES**, creating a *restoring moment* that returns the body to its original position (cone on circular base, marble at bottom of bowl, low racing car).\n" +
            "2. **Unstable Equilibrium:** On slight tilt, **C.G. FALLS**, creating a *toppling moment* that flips the body farther away (cone balanced on sharp apex, marble atop inverted bowl, broom upright on fingertip).\n" +
            "3. **Neutral Equilibrium:** On slight roll/shift, **C.G. height STAYS CONSTANT**, so no net moment arises and it stays in its new position (cone lying on slant curved side, sphere or cylinder on a flat horizontal table).\n\n" +
            "**Stability & Toppling:** Stability increases with **(1) a LOWER C.G.** and **(2) a WIDER base area**. A tilted body topples the exact instant the vertical line dropped from its C.G. falls **OUTSIDE** its supporting base edge.\n\n" +
            "**WAEC Paper 3 Metre-Rule Practical:** First balance the bare rule alone to record its true natural balance point **G** (often 49.6–50.4 cm due to wear, NOT blindly assumed 50.0 cm!). Next pivot at a fixed mark P (distance a = |G − P|), hang variable mass m at distance d on the opposite side until horizontal: **m · d = M_r · a**. Plot **d against 1/m** → straight line through origin with **slope S = M_r · a ⇒ M_r = S / a**! (Or shift known mass m to various x and read new balance point y to extract M_r from slope/intercept.) Always tabulate to consistent decimal places, shield from draughts/fans, avoid parallax when reading scale marks, use a sharp level knife-edge, and use light inextensible thread loops.",
        keyFormula = "m \\cdot d = M_r \\cdot a \\implies d = (M_r a)\\left(\\frac{1}{m}\\right), \\; \\text{Slope } S = M_r a \\implies M_r = \\frac{S}{a}",
        keyDistinctions =
          listOf(
            "Stable (C.G. rises, returns) vs Unstable (C.G. falls, topples) vs Neutral (C.G. level, stays put) — always link to C.G. height change!",
            "Solid cone C.G. = h/4 from base; Triangular lamina C.G. = h/3 from base; Hollow ring C.G. = empty centre outside the metal!",
            "Double-decker buses pass tilt tests with heavy engines low and passengers seated downstairs first; loading tall luggage on a bus roof raises C.G. and causes dangerous cornering rollovers.",
            "WAEC Paper 3 precautions (state in past tense 'I avoided...' or 'I ensured...'): (1) Avoided parallax error by reading ruler marks vertically at eye level; (2) Avoided air draughts by switching off fans/closing windows; (3) Ensured knife-edge was horizontal and loads hung freely without touching the bench; (4) Noted natural C.G. G before attaching masses.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Identify the state of equilibrium of a cone on its base (stable), apex (unstable), or curved side (neutral), or where a ring's C.G. lies.",
            "JAMB/WAEC Objective: Two factors determining stability (low C.G. + wide base) — applied to Bunsen burners, tripod stands, racing cars, and cargo lorries.",
            "WAEC Paper 2 Theory: Describe the plumb-line experiment to locate the C.G. of an irregularly shaped lamina (include why a 3rd hole is used!).",
            "WAEC Paper 3 Practical: Given slope S of d vs 1/m graph and pivot offset a = |G − P|, compute the rule's mass M_r = S / a (watch kg vs g and m vs cm consistency!).",
          ),
        examTip =
          "In WAEC Paper 3, remember to state the 3rd plumb-line pinhole is used 'as a check for accuracy', and record ruler balance points to 1 decimal place in cm (e.g. 49.8 cm, 32.0 cm)!",
        recap =
          "Stable: C.G. rises. Unstable: C.G. falls. Neutral: C.G. unchanged. Low C.G. + wide base = high stability. Paper 3 metre rule: locate G first, verify md = M_r a.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A solid metallic cone is placed sideways on its curved slant surface on a flat horizontal laboratory bench and given a gentle sideways nudge. Its centre of gravity neither rises nor falls as it rolls. What type of equilibrium is this?",
              options =
                listOf(
                  "Stable equilibrium",
                  "Unstable equilibrium",
                  "Neutral equilibrium",
                  "Dynamic rotational instability",
                ),
              correctIndex = 2,
              hint = "Check how the vertical height of the C.G. changes as the cone rolls gently on its side.",
              explanation = "Rolling a cone sideways on a flat table keeps its centre of gravity at the exact same vertical height above the bench, producing zero restoring or toppling moment — the hallmark of neutral equilibrium.",
              optionExplanations =
                listOf(
                  "Stable equilibrium (C.G. rises when tilted) applies when the cone stands on its flat circular base.",
                  "Unstable equilibrium (C.G. falls when tilted) applies when the cone is precariously balanced on its sharp apex.",
                  "Correct: constant C.G. height during slight displacement defines neutral equilibrium.",
                  "Not a recognised state of static equilibrium in JAMB/WAEC syllabuses.",
                ),
            ),
            MicroDrill(
              prompt = "In a WAEC Paper 3 moments practical, a uniform metre rule (natural balance point G = 50.0 cm) is pivoted at the 30.0 cm mark. Variable masses m (in g) hang at distance d (in cm) on the left to restore horizontal balance. A graph of d (cm) against 1/m (g⁻¹) has a straight-line slope of 2,000 g·cm. What is the mass M_r of the metre rule?",
              options = listOf("40 g", "66.7 g", "100 g", "400 g"),
              correctIndex = 2,
              hint = "Distance from pivot 30.0 cm to natural C.G. 50.0 cm is a = 20.0 cm. From m·d = M_r·a, slope = M_r·a.",
              explanation = "Balance equation: m · d = M_r × (50.0 − 30.0) = 20 M_r ⇒ d = (20 M_r)(1/m). Thus slope S = 20 M_r = 2,000 ⇒ M_r = 2,000 / 20 = 100 g.",
              optionExplanations =
                listOf(
                  "40 g divides 2,000 by 50 cm (the raw C.G. mark) instead of the 20 cm distance from the 30 cm pivot!",
                  "66.7 g divides 2,000 by 30 cm (the pivot mark) instead of a = 50 − 30 = 20 cm.",
                  "Correct: a = 50.0 − 30.0 = 20.0 cm, so M_r = slope / a = 2,000 / 20 = 100 g.",
                  "400 g divides by 5 or misplaces a factor of 4.",
                ),
            ),
          ),
      ),
    )
}
