package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 02, Topic 6:
 * Uniform Circular Motion, Banked Roads, Vertical Circles, Conical Pendulum,
 * Newton's Law of Universal Gravitation, Satellites & Escape Velocity,
 * Simple Harmonic Motion (SHM) Equations & Energy Exchange, Simple Pendulum,
 * Loaded Springs, Damping, Resonance & WAEC Paper 3 Pendulum Determination of g.
 *
 * Syllabus basis: JAMB UTME Physics Sec. 2.7–2.8 & Sec. 4 (Gravitation) +
 * WAEC WASSCE Physics Sec. I (Circular Motion, SHM & Gravitational Field) / Paper 3.
 */
object PhysicsTopic06ShmCircular {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_06_shm_circular",
      moduleId = "phys_mod_2",
      subjectId = "physics",
      title = "Simple Harmonic Motion (SHM) & Circular Motion",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 2.7–2.8 & 4 • WAEC SHM, Circular & Gravitation",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 2.7–2.8 & Sec. 4 (Circular Motion, SHM, Resonance & Gravitational Field)",
          waecSection = "WAEC WASSCE Physics Sec. I (Circular Motion, Simple Harmonic Motion, Forced Vibration & Universal Gravitation)",
          jambObjectives =
            listOf(
              "Convert between degrees, radians, revolutions per minute, angular velocity ω, frequency f, and period T; apply v = ωr, a_c = v²/r = ω²r, and F_c = mv²/r.",
              "Solve unbanked curve skidding (v_max = √(μgr)), banked curve (tan θ = v²/rg), conical pendulum, and vertical-circle tension problems.",
              "Apply Newton's Law of Universal Gravitation (F = Gm₁m₂/r²), field intensity (g = GM/r²), gravitational potential (V = −GM/r), orbital velocity, geostationary orbits, Kepler's 3rd law, and escape velocity (v_e = √(2gR)).",
              "Define SHM (a = −ω²x), interpret x = A sin(ωt), compute velocity v = ω√(A² − x²), v_max = ωA, a_max = ω²A, and PE/KE energy exchange.",
              "Calculate periods of simple pendulums (T = 2π√(L/g)) and loaded helical springs (T = 2π√(m/k)); explain damping, forced oscillations, and resonance.",
            ),
          waecObjectives =
            listOf(
              "Explain why a body moving at constant speed in a circle is accelerating and why centripetal force performs zero work.",
              "Distinguish universal gravitational constant G from local acceleration due to gravity g, and explain why g varies slightly from poles to equator.",
              "Derive the relationship between escape velocity and near-surface circular orbital speed (v_e = √2 v_orb) and state conditions for a geostationary parking orbit.",
              "Sketch and interpret displacement, velocity, acceleration, and PE/KE graphs for undamped SHM, showing phase differences (π/2 and π).",
              "Determine local g experimentally using a simple pendulum (plot T² against L; slope S = 4π²/g ⇒ g = 4π²/S) with Paper 3 timing and small-angle precautions.",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily test F_c = mv²/r, vertical-circle tensions, inverse-square gravitation, geostationary satellites, escape velocity, a = −ω²x, v_max = ωA, pendulum length scaling (L ∝ T²), mass independence of pendulums vs mass dependence of springs, and resonance.",
          jambSpecificFocus =
            "Fast numerical and conceptual traps: string-snap goes along TANGENT (not outward), loaded spring period unchanged on Moon (no g!), KE = PE occurs at x = A/√2 (NOT A/2!), PE = ¼E at x = A/2, altitude h = R means r = 2R (g drops to g/4!), and v_e = √2 v_orb.",
          waecSpecificFocus =
            "Formal definitions of SHM, radian, centripetal force, gravitational field strength, gravitational potential, escape velocity, and resonance; free-body diagrams for banked roads and vertical circles; full Paper 2 energy sketches and clock gain/loss explanations.",
          waecPracticalFocus =
            "Paper 3 simple pendulum (L measured from split cork to bob CENTRE; small angle θ ≤ 10°; time 20 oscillations twice and average to cut reaction error; plot T² vs L ⇒ g = 4π²/slope) and loaded spiral spring (plot T² vs m ⇒ k = 4π²/slope).",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Circular Motion, Simple Harmonic Motion & Gravitational Field",
              "Official WAEC WASSCE Physics Syllabus — Section I (Oscillations, Circular Motion & Gravitation) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "Trigonometry (sin, cos, tan) and vector resolution from Topic 2",
          "Newton's Second Law (F = ma) and static friction (f_L = μ_s R) from Topic 4",
          "Kinetic energy (½mv²), gravitational PE (mgh), and elastic energy (½ke²) from Topic 5",
        ),
      dependencySummary =
        "SHM is the exact mathematical engine behind Waves & Sound (Topic 10) and Alternating Current sine waves (Topic 14), while Newton's inverse-square gravitation mirrors Coulomb's electrostatic law (Topic 12) almost symbol for symbol.",
      learningOutcomes =
        listOf(
          "Compute angular velocity, period, frequency, centripetal acceleration, and centripetal force for uniform circular motion.",
          "Solve flat/banked highway curves, conical pendulum angles, and vertical-circle minimum/maximum tensions.",
          "Apply Newton's law of universal gravitation, altitude scaling of g, orbital speed, Kepler's 3rd law, geostationary orbit criteria, and escape velocity.",
          "Extract A, ω, f, T, v_max, a_max, and v(x) from SHM equations (x = A sin ωt) and straight-line a–x graphs.",
          "Calculate PE, KE, and total energy (½kA²) at any SHM displacement, including the x = A/√2 and x = A/2 milestones.",
          "Compare simple pendulum period (independent of mass, depends on L and g) against loaded helical spring period (depends on m and k, independent of g).",
          "Differentiate free, damped (light/critical/heavy), and forced vibrations, explain resonance, and compute g from Paper 3 T² vs L graph slope.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Radian (rad)",
            definition = "The plane angle subtended at the centre of a circle by an arc equal in length to the circle's radius: θ = s / r. One full circle = 2π rad = 360°.",
            simpleMeaning = "Physics' natural angle unit: 1 rad ≈ 57.3°, π rad = 180°.",
            examUsage = "Always express angular velocity ω in rad/s when using v = ωr or v_max = ωA!",
          ),
          VocabularyEntry(
            term = "Centripetal Force (F_c)",
            definition = "The net force directed radially inward toward the centre of a circle required to bend a moving object's path continuously: F_c = mv²/r = mω²r.",
            simpleMeaning = "The 'inward tether' keeping a turning body on its curve — supplied by tension, friction, or gravity.",
            examUsage = "Performs ZERO work because it always acts at 90° to the instantaneous tangential velocity!",
          ),
          VocabularyEntry(
            term = "Gravitational Field Intensity (g)",
            definition = "The gravitational force experienced per unit mass placed at a point: g = F / m = GM / r² (vector, N/kg = m/s²).",
            simpleMeaning = "Local strength of gravity — decreases inversely with distance SQUARED from Earth's centre.",
            examUsage = "Always measure r from the PLANET'S CENTRE (r = R + h), not from its surface!",
          ),
          VocabularyEntry(
            term = "Escape Velocity (v_e)",
            definition = "The minimum launch speed required for an unpowered projectile leaving a planet's surface to escape its gravitational pull completely (reaching infinity with zero speed): v_e = √(2GM/R) = √(2gR).",
            simpleMeaning = "For Earth, ≈ 11.2 km/s — completely independent of the rocket's mass!",
            examUsage = "Notice v_e = √2 × near-surface orbital velocity (≈ 1.414 × 7.9 km/s).",
          ),
          VocabularyEntry(
            term = "Simple Harmonic Motion (SHM)",
            definition = "Periodic to-and-fro motion of a body whose acceleration is directly proportional to its displacement from a fixed equilibrium point and always directed toward that point: a = −ω²x.",
            simpleMeaning = "The purest, smoothest rhythmic oscillation (sine wave back and forth).",
            examUsage = "Both conditions ('proportional to x' AND 'directed toward fixed centre') earn marks in WAEC Paper 2!",
          ),
          VocabularyEntry(
            term = "Amplitude (A)",
            definition = "The maximum displacement of an oscillating particle on either side of its equilibrium position (m).",
            simpleMeaning = "Half the total peak-to-peak distance covered in one swing.",
            examUsage = "If a piston moves 12 cm from one extreme to the other, its amplitude A is 6 cm (0.06 m), NOT 12 cm!",
          ),
          VocabularyEntry(
            term = "Critical Damping",
            definition = "The exact degree of resistive damping that returns a displaced system to equilibrium in the shortest possible time without overshooting or oscillating.",
            simpleMeaning = "Ideal car shock absorber behaviour — smooths a pothole in one clean drop with zero bounce.",
            examUsage = "Contrast with light damping (gradually shrinking bounces) and heavy/overdamping (very slow creep).",
          ),
          VocabularyEntry(
            term = "Resonance",
            definition = "A phenomenon in which an external periodic driving force matches a system's natural frequency (f_d = f_0), producing maximum energy transfer and a dramatic surge in amplitude.",
            simpleMeaning = "Pushing a playground swing at the exact rhythm it wants to swing.",
            examUsage = "Explains radio tuning, musical pipes, AND why soldiers break step on suspension bridges!",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic06ShmCircularPractice.workedExamples,
      guidedPractice = PhysicsTopic06ShmCircularPractice.guidedPractice,
      scenarios = PhysicsTopic06ShmCircularPractice.scenarios,
      misconceptions = PhysicsTopic06ShmCircularPractice.misconceptions,
      labType = PracticalLabType.SHM_FLUIDS_LAB,
      labBrief =
        "Explore 3 live oscillation & orbit benches: (1) Simple Pendulum with mass-independence test, Earth/Moon/Jupiter g & T² vs L graph, (2) Spring SHM phasor circle + sine wave + damping, and (3) Satellite orbit/escape & vertical circle tensions.",
      masteryProject = PhysicsTopic06ShmCircularPractice.masteryProject,
      cheatSheet = PhysicsTopic06ShmCircularPractice.cheatSheet,
      exercises = PhysicsTopic06ShmCircularPractice.exercises,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // ── 1. UNIFORM CIRCULAR MOTION & RADIANS ─────────────────────────────────
      ConceptBlock(
        heading = "Uniform Circular Motion, Radians & SHM Link",
        explanation =
          "When a body travels around a circle of radius r at **constant speed v**, its **velocity is NOT constant** because velocity is a vector whose *direction* bends inward at every instant! Therefore, uniform circular motion is **accelerated motion**.\n\n" +
            "**Angular Kinematics (Radian Measure):** Arc length s = rθ defines angle θ in **radians** (2π rad = 360°, π rad = 180°, 1 rad ≈ 57.3°). The **angular velocity ω** is the rate of sweep of angle:\n" +
            "• **ω = θ / t = 2π / T = 2π f** (SI unit: rad/s). Note: convert **rev/min (rpm)** to **Hz (rev/s)** by dividing by **60**!\n" +
            "• Differentiating s = rθ gives linear (tangential) speed: **v = ω r**.\n\n" +
            "**Centripetal Acceleration & Force:** At every instant, acceleration points **radially inward toward the centre of the circle** (perpendicular to tangential velocity v):\n" +
            "• **a_c = v² / r = ω² r = v ω**.\n" +
            "• By Newton's Second Law, a net inward **Centripetal Force** is required: **F_c = m a_c = m v² / r = m ω² r**.\n" +
            "Crucial understanding: Centripetal force is **NOT a separate new force** — it is a *role* played by real forces (string tension for a whirled stone, gravitational pull for satellites, tyre friction on a flat roundabout, or normal reaction component on a banked track).\n\n" +
            "**String-Snap Reality & Zero Work:** If the string suddenly breaks, Newton's First Law applies: the stone shoots straight along the **tangent** at the release point (NOT radially outward!). Because F_c is always at 90° to displacement, **centripetal force does ZERO work** (W = F_c s cos 90° = 0 J) — speed and kinetic energy stay constant!\n\n" +
            "**Deep Link to SHM:** Shine a lamp from the side onto a peg rotating at uniform angular velocity ω around a circle of radius A. Its shadow oscillating up and down on a screen moves in **exact Simple Harmonic Motion** (y = A sin ωt)!",
        keyFormula = "\\omega = \\frac{2\\pi}{T} = 2\\pi f \\quad | \\quad v = \\omega r \\quad | \\quad a_c = \\frac{v^2}{r} = \\omega^2 r \\quad | \\quad F_c = \\frac{mv^2}{r} = m\\omega^2 r",
        keyDistinctions =
          listOf(
            "Constant SPEED (scalar) vs Changing VELOCITY (vector): uniform circular motion has constant |v| and constant KE, yet non-zero inward acceleration a_c!",
            "Centripetal (real inward force keeping body on curve) vs Centrifugal (fictitious apparent outward 'feel' inside a spinning reference frame — caused by inertia wanting to go straight along a tangent!).",
            "RPM conversion trap: f (Hz) = rpm ÷ 60; then ω = 2πf = (2π × rpm) / 60.",
            "On a spinning turntable/fan blade, ALL points share the SAME angular velocity ω, while outer points have LARGER linear speed v = ωr!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Convert revolutions per minute (rpm) to angular speed ω in rad/s and linear speed v = ωr.",
            "JAMB Objective: Ask what happens to a whirled stone the instant the string snaps (flies along the TANGENT!).",
            "WAEC Objective: Ask how much work centripetal force performs during one complete circular revolution (0 J!).",
            "WAEC Paper 2 Theory: Explain why a satellite in uniform circular orbit at constant speed is nevertheless accelerating.",
          ),
        examTip =
          "Whenever a question scales radius r with v fixed, F_c = mv²/r (F_c ∝ 1/r). With ω fixed (same turntable!), F_c = mω²r (F_c ∝ r). Check which one stays constant!",
        recap =
          "ω = 2πf = 2π/T, v = ωr, F_c = mv²/r = mω²r radially inward. Zero work done. Snap string → flies along tangent. Shadow of circular motion = SHM!",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A ceiling fan rotates steadily at 120 revolutions per minute (rpm). What is its angular velocity ω in rad/s?",
              options = listOf("2π rad/s", "4π rad/s", "120π rad/s", "240π rad/s"),
              correctIndex = 1,
              hint = "First convert 120 rev/min to revolutions per SECOND (Hz) by dividing by 60, then multiply by 2π.",
              explanation = "Frequency f = 120 / 60 = 2.0 Hz (2 rev/s). Angular velocity ω = 2πf = 2π(2.0) = 4π rad/s (≈ 12.6 rad/s).",
              optionExplanations =
                listOf(
                  "2π rad/s corresponds to 1 rev/s (60 rpm), forgetting to multiply by 2.",
                  "Correct: f = 120/60 = 2 Hz ⇒ ω = 2π(2) = 4π rad/s.",
                  "120π rad/s forgets to divide by 60 seconds and omits the factor of 2.",
                  "240π rad/s multiplies 2π × 120 without converting minutes to seconds!",
                ),
            ),
            MicroDrill(
              prompt = "A boy whirls a rubber stopper tied to a string in a horizontal circle overhead at constant speed. If the string suddenly snaps, which path does the stopper immediately follow (viewed from above)?",
              options =
                listOf(
                  "Radially straight outward away from the boy's hand",
                  "In a straight line along the tangent at the point of release",
                  "Spiralling inward toward the boy's hand",
                  "Continuing around the exact same circular path",
                ),
              correctIndex = 1,
              hint = "Apply Newton's First Law: once inward tension vanishes, velocity keeps its instantaneous direction!",
              explanation = "At every point on the circle, instantaneous velocity points along the tangent. Removing the inward centripetal tension lets inertia carry the stopper straight along that tangent.",
              optionExplanations =
                listOf(
                  "Common misconception! No real force pulls the stopper radially outward when the string breaks.",
                  "Correct: without centripetal force, Newton's 1st Law keeps the stopper moving straight along the tangent.",
                  "Inward pull vanished when the string broke, so it cannot spiral inward.",
                  "A circular path requires a continuous inward net force; once broken, turning stops instantly.",
                ),
            ),
          ),
      ),

      // ── 2. BANKED ROADS, VERTICAL CIRCLES & CONICAL PENDULUM ─────────────────
      ConceptBlock(
        heading = "Banked Roads, Vertical Circles & Conical Pendulum",
        explanation =
          "JAMB and WAEC test four classic real-world configurations where Newton's Second Law supplies the inward centripetal force mv²/r:\n\n" +
            "**1. Flat (Unbanked) Circular Road:** Static sideways tyre friction provides F_c. At the maximum speed before skidding outward: f_L = μ_s mg = m v² / r ⇒ **v_max = √(μ_s g r)**. Notice **mass m cancels** (when dry tyres share equal μ_s) — wet/oily roads slash μ_s and dramatically lower safe cornering speed!\n\n" +
            "**2. Smooth Banked Highway / Railway Curve (Angle θ):** Tilting the outer edge of the road upward leans the normal reaction R inward:\n" +
            "• Vertical equilibrium: **R cos θ = mg**.\n" +
            "• Horizontal centripetal component: **R sin θ = m v² / r**.\n" +
            "• Dividing eliminates R and m: **tan θ = v² / (r g)** ⇒ design speed **v = √(r g tan θ)** (no friction required!).\n\n" +
            "**3. Conical Pendulum (String Length L, Half-Angle θ):** A bob sweeps a horizontal circle of radius r = L sin θ at constant speed. Exactly like a banked road, T cos θ = mg and T sin θ = m v² / r ⇒ **tan θ = v² / (r g)**, and period **T = 2π √(L cos θ / g)**.\n\n" +
            "**4. Motion in a Vertical Circle (Stone on String / Bucket of Water / Roller-Coaster Loop):** Here gravity helps at the TOP and fights at the BOTTOM!\n" +
            "• **At the BOTTOM (lowest point):** Tension pulls UP, weight pulls DOWN ⇒ T_bot − mg = m v² / r ⇒ **T_bottom = mg + m v² / r** *(MAXIMUM tension — string is MOST likely to snap at the bottom!)*\n" +
            "• **At the TOP (highest point):** Both T and mg pull DOWN toward the centre ⇒ T_top + mg = m v² / r ⇒ **T_top = m v² / r − mg** *(MINIMUM tension)*.\n" +
            "• **Critical minimum speed at TOP** so string stays just taut (or water does not spill from an inverted bucket): set T_top = 0 ⇒ **v_min = √(g r)**!",
        keyFormula = "v_{\\text{flat}} = \\sqrt{\\mu_s g r} \\; | \\; \\tan\\theta = \\frac{v^2}{rg} \\; | \\; T_{\\text{bot}} = mg + \\frac{mv^2}{r} \\; | \\; T_{\\text{top}} = \\frac{mv^2}{r} - mg \\; (v_{\\min} = \\sqrt{gr})",
        keyDistinctions =
          listOf(
            "Vertical circle breaking point: string ALWAYS feels GREATEST tension at the LOWEST point (weight adds to mv²/r) and LEAST tension at the HIGHEST point!",
            "Why doesn't water fall out of a fast upside-down whirled bucket? At v ≥ √(gr), gravity provides only part (or all) of the downward centripetal force required to keep the water turning in a circle — the bucket floor pushes downward too!",
            "Over a convex hump-back bridge of radius r: mg − R = mv²/r ⇒ car loses contact ('flies off') when R = 0, i.e. v = √(gr)!",
            "Centrifuge / washing-machine spin dryer: wet fabric gets inward normal force from the perforated drum wall; water droplets pass straight through the holes along tangents!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Compute max safe speed on a flat curve (v = √(μgr)) or banking angle tan θ = v²/(rg).",
            "WAEC/JAMB Objective: Identify where a string whirling a stone in a vertical circle is most likely to snap (lowest point!).",
            "WAEC Calculation: Calculate string tension at both top and bottom of a vertical loop, and minimum top speed √(gr).",
            "WAEC Theory: Explain why highways and railway curves are banked (outer edge raised so component of normal reaction R sin θ provides centripetal force, reducing tyre/rail skidding).",
          ),
        examTip =
          "In a vertical loop, check sign by asking: 'Does weight mg point TOWARD the centre or AWAY from it?' At the top it helps (points inward → subtract from mv²/r); at the bottom it opposes (points outward → add to mv²/r)!",
        recap =
          "Flat curve v_max = √(μgr); banked curve & conical pendulum tan θ = v²/(rg). Vertical loop: max tension at BOTTOM (mg + mv²/r), min top speed v_min = √(gr).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A vehicle travels around a flat, unbanked circular bend of radius 80 m where the coefficient of static friction between tyres and dry asphalt is 0.50 (take g = 10 m/s²). What is the maximum speed before it begins to skid outward?",
              options = listOf("14.1 m/s", "20.0 m/s", "28.3 m/s", "40.0 m/s"),
              correctIndex = 1,
              hint = "Equate limiting static friction μ_s mg to centripetal force mv²/r and cancel mass m.",
              explanation = "v_max = √(μ_s g r) = √(0.50 × 10 × 80) = √400 = 20.0 m/s (72 km/h).",
              optionExplanations =
                listOf(
                  "14.1 m/s = √200, erroneously dividing by 2 an extra time.",
                  "Correct: √(0.50 × 10 × 80) = √400 = 20.0 m/s.",
                  "28.3 m/s = √(gr) = √800, forgetting to multiply by μ_s = 0.50!",
                  "40.0 m/s computes μ_s × r without taking the square root of μ_s g r.",
                ),
            ),
            MicroDrill(
              prompt = "A 0.50 kg stone attached to a 1.0 m cord is whirled in a vertical circle. At the exact LOWEST point of its path, its speed is 4.0 m/s (take g = 10 m/s²). What is the tension in the cord at that instant?",
              options = listOf("3.0 N", "5.0 N", "8.0 N", "13.0 N"),
              correctIndex = 3,
              hint = "At the bottom, upward tension must support weight mg AND provide upward centripetal force mv²/r!",
              explanation = "Weight mg = 0.50 × 10 = 5.0 N. Centripetal requirement mv²/r = 0.50(4.0²)/1.0 = 8.0 N. Thus T_bottom = 5.0 + 8.0 = 13.0 N.",
              optionExplanations =
                listOf(
                  "3.0 N (= 8.0 − 5.0) is the tension at the HIGHEST point (top), NOT the lowest point!",
                  "5.0 N (= mg) ignores the centripetal force needed to curve upward.",
                  "8.0 N (= mv²/r) is the net centripetal force, forgetting to add downward weight mg.",
                  "Correct: T_bottom = mg + mv²/r = 5.0 + 8.0 = 13.0 N (maximum tension point).",
                ),
            ),
          ),
      ),

      // ── 3. UNIVERSAL GRAVITATION, SATELLITES & ESCAPE VELOCITY ───────────────
      ConceptBlock(
        heading = "Newton's Universal Gravitation, Satellites & Escape Velocity",
        explanation =
          "**Newton's Law of Universal Gravitation:** Every two particles of masses m₁ and m₂ in the universe attract each other with a force directly proportional to the product of their masses and inversely proportional to the square of the distance r between their centres:\n\n" +
            "**F = G m₁ m₂ / r²**, where **G = 6.67 × 10⁻¹¹ N·m²/kg²** (Universal Gravitational Constant — identical everywhere in the cosmos!).\n\n" +
            "**Gravitational Field Intensity (g) & Potential (V):**\n" +
            "• **g = F / m = G M / r²** (vector, N/kg = m/s²). At Earth's surface (r = R): **g₀ = GM / R² ⇒ GM = g₀ R²** (hugely useful shortcut when G and M are not given!). At altitude h above Earth's surface (r = R + h): **g_h = g₀ [R / (R + h)]²**.\n" +
            "• **Why g is slightly greater at the Poles (~9.83 m/s²) than the Equator (~9.78 m/s²):** (1) Earth is an *oblate spheroid* flattened at the poles (smaller polar radius R); (2) Earth's rotation requires part of gravity at the equator to supply centripetal force.\n" +
            "• **Gravitational Potential (V):** Work done per unit mass bringing a test mass from infinity to a point: **V = −GM / r** (scalar, J/kg, **always negative** because gravity is attractive and V = 0 at infinity!). Gravitational PE: **U = −GMm / r**.\n\n" +
            "**Circular Satellite Orbits, Kepler's 3rd Law & NigComSat-1R:** Equating gravitational pull to centripetal force gives **GMm / r² = mv² / r**:\n" +
            "• **Orbital speed:** **v_orb = √(GM / r)** (near surface, r ≈ R: **v_orb = √(g₀ R) ≈ 7.9–8.0 km/s**). Notice **higher orbits move SLOWER!**\n" +
            "• **Kepler's Third Law (Harmonic Law):** Substituting v = 2πr / T gives **T² = (4π² / GM) r³ ⇒ T² ∝ r³**.\n" +
            "• **Geostationary (Parking) Orbit** (e.g. Nigeria's **NigComSat-1R** telecom satellite): stays fixed over one point on the equator because (1) **period T = 24 hours**, (2) **equatorial circular orbit**, (3) rotates **West → East** (same sense as Earth), at altitude **≈ 36,000 km**.\n\n" +
            "**Escape Velocity (v_e):** Minimum launch speed to escape a planet completely (½mv_e² = GMm/R): **v_e = √(2GM / R) = √(2 g₀ R) = √2 · v_orb ≈ 11.2 km/s** for Earth (**independent of spacecraft mass!**).",
        keyFormula = "F = \\frac{Gm_1 m_2}{r^2} \\; | \\; g = \\frac{GM}{r^2} \\; | \\; V = -\\frac{GM}{r} \\; | \\; v_{\\text{orb}} = \\sqrt{\\frac{GM}{r}} \\; | \\; v_e = \\sqrt{\\frac{2GM}{R}} = \\sqrt{2gR}",
        keyDistinctions =
          listOf(
            "Universal constant G (scalar, 6.67×10⁻¹¹ N·m²/kg², constant everywhere) vs Local field g (vector, ~9.8 m/s², varies with planet mass, altitude & latitude!).",
            "Altitude trap: 'height h = R above Earth's surface' means distance from Earth's CENTRE is r = R + R = 2R ⇒ g drops to g₀ / 2² = g₀ / 4 (NOT g₀ / 2!).",
            "Astronauts inside the ISS float ('weightless') NOT because gravity is zero (g ≈ 8.7 m/s² up there!), but because both astronaut and station are in continuous FREE FALL around Earth (normal contact reaction R = 0)!",
            "Escape velocity v_e = √(2gR) is √2 (≈ 1.414) times near-surface circular orbital speed v_orb = √(gR).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Inverse-square ratio — if distance doubles (×2), force quarters (÷4); if distance halves (÷2), force quadruples (×4)!",
            "JAMB/WAEC Calculation: Find g at altitude h = R or h = 2R above Earth's surface, or escape velocity from g and R using √(2gR).",
            "WAEC Objective: Why gravitational potential V = −GM/r carries a negative sign (attractive field, zero defined at infinity).",
            "WAEC Paper 2 Theory: State 3 conditions for a geostationary satellite and explain two Nigerian uses of NigComSat-1R (broadband, DTH TV, navigation/telemedicine).",
          ),
        examTip =
          "Whenever a JAMB/WAEC problem gives g and R WITHOUT G and M, swap GM → gR² immediately! That turns v_orb = √(GM/R) into √(gR) and v_e into √(2gR)!",
        recap =
          "F = Gm₁m₂/r², g = GM/r², V = −GM/r. Kepler: T² ∝ r³. Geostationary: 24 h, equatorial, W→E (~36,000 km). Escape speed v_e = √(2gR) = √2 v_orb.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Acceleration due to gravity at Earth's surface (radius R) is 10.0 m/s². What is its value at an altitude h = R ABOVE Earth's surface?",
              options = listOf("2.5 m/s²", "5.0 m/s²", "10.0 m/s²", "20.0 m/s²"),
              correctIndex = 0,
              hint = "Measure distance r from Earth's CENTRE: r = R + h = R + R = 2R!",
              explanation = "At altitude h = R, distance from centre is r = 2R. By the inverse-square law, g_h = g₀ (R / 2R)² = 10.0 / 4 = 2.5 m/s².",
              optionExplanations =
                listOf(
                  "Correct: r = 2R ⇒ g drops by factor 2² = 4: 10.0 / 4 = 2.5 m/s².",
                  "5.0 m/s² divides by 2 instead of squaring 2² = 4!",
                  "10.0 m/s² ignores that gravitational field weakens with altitude.",
                  "20.0 m/s² wrongly increases gravity as you move farther from Earth.",
                ),
            ),
            MicroDrill(
              prompt = "Take Earth's surface gravity g = 10 m/s² and radius R = 6.4 × 10⁶ m. What is the escape velocity v_e of a rocket launched from Earth's surface?",
              options = listOf("4.0 km/s", "8.0 km/s", "11.3 km/s", "16.0 km/s"),
              correctIndex = 2,
              hint = "First compute √(gR) = √(64 × 10⁶) = 8.0 km/s, then multiply by √2 ≈ 1.414!",
              explanation = "v_e = √(2gR) = √(2 × 10 × 6.4 × 10⁶) = √(2 × 64 × 10⁶) = 8,000√2 ≈ 11,314 m/s ≈ 11.3 km/s.",
              optionExplanations =
                listOf(
                  "4.0 km/s halves the orbital speed erroneously.",
                  "8.0 km/s (= √(gR)) is the near-surface circular ORBITAL speed, missing the factor √2!",
                  "Correct: v_e = √(2gR) = 8.0√2 ≈ 11.3 km/s.",
                  "16.0 km/s multiplies orbital speed by 2 instead of √2!",
                ),
            ),
          ),
      ),

      // ── 4. DEFINING EQUATION & KINEMATICS OF SHM ─────────────────────────────
      ConceptBlock(
        heading = "Defining Equation & Equations of Simple Harmonic Motion (SHM)",
        explanation =
          "**Simple Harmonic Motion (SHM)** is periodic to-and-fro motion of a particle whose **acceleration a is directly proportional to its displacement x from a fixed equilibrium point and is always directed toward that point**:\n\n" +
            "**a = −ω² x**   (and restoring force **F = ma = −mω² x = −k x**).\n" +
            "The **minus sign (−)** is physically mandatory: when displacement x is positive (to the right), acceleration a is negative (pulls left back toward centre); when x is negative (left), a is positive (pulls right!). Plotting **a against x** yields a **straight line through the origin with negative gradient −ω²**.\n\n" +
            "**Instantaneous Equations (Amplitude A, Angular Frequency ω = 2πf = 2π/T):**\n" +
            "• **Displacement vs Time:** **x = A sin(ωt)** (if starting from equilibrium x = 0 at t = 0) or **x = A cos(ωt)** (if released from extreme x = +A at t = 0). General form: **x = A sin(ωt + φ)**.\n" +
            "• **Velocity vs Displacement:** **v = ±ω √(A² − x²)**.\n" +
            "  – At **equilibrium centre (x = 0):** speed is **MAXIMUM ⇒ v_max = ω A**; acceleration is **ZERO (a = 0)**!\n" +
            "  – At **extreme amplitudes (x = ±A):** velocity is **ZERO (v = 0)**; acceleration is **MAXIMUM ⇒ |a_max| = ω² A**!\n\n" +
            "**Phase Relationships:** Velocity **leads** displacement by **π/2 rad (90°, ¼ period)** — when x is zero, v peaks! Acceleration is **π rad (180°, ½ period) out of phase (antiphase)** with displacement — when x = +A, a = −ω²A!",
        keyFormula = "a = -\\omega^2 x \\quad | \\quad x = A\\sin(\\omega t) \\quad | \\quad v = \\pm\\omega\\sqrt{A^2 - x^2} \\quad | \\quad v_{\\max} = \\omega A, \\; a_{\\max} = \\omega^2 A",
        keyDistinctions =
          listOf(
            "Peak-to-peak distance = 2A (so if total path from left extreme to right extreme is 10 cm, amplitude A = 5 cm = 0.05 m!).",
            "Total distance travelled in ONE complete oscillation = 4A (0 → +A → 0 → −A → 0), while net displacement = 0!",
            "Units trap: always convert amplitude A from cm to m before computing v_max (m/s) or a_max (m/s²).",
            "Slope of an a vs x graph = −ω² (NOT −ω!) — take √(|slope|) to get ω, then divide by 2π for frequency f!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given x = 0.08 sin(20πt), read off A, ω, f, T, v_max, and a_max in seconds!",
            "JAMB/WAEC Calculation: Find velocity at an intermediate position x (often a 3–4–5 Pythagorean triple like A = 5 cm, x = 3 cm ⇒ √(25−9) = 4 cm!).",
            "WAEC Objective: Identify the straight-line a–x graph passing through the origin with negative slope.",
            "WAEC Paper 2 Theory: Compare displacement, velocity, and acceleration at equilibrium centre vs extreme ends.",
          ),
        examTip =
          "Match x = A sin(ωt) term-by-term! The number BEFORE 'sin' is Amplitude A; the number multiplying 't' INSIDE 'sin' is ω (= 2πf)!",
        recap =
          "a = −ω²x defines SHM. At x = 0: v = ωA (max), a = 0. At x = ±A: v = 0, |a| = ω²A (max). Intermediate speed: v = ω√(A² − x²).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "The displacement of a particle executing SHM is given by x = 0.08 sin(20π t), where x is in metres and t is in seconds. What are its amplitude A and frequency f?",
              options =
                listOf(
                  "A = 0.08 m, f = 10 Hz",
                  "A = 0.08 m, f = 20 Hz",
                  "A = 0.04 m, f = 10 Hz",
                  "A = 0.16 m, f = 20π Hz",
                ),
              correctIndex = 0,
              hint = "Compare directly with x = A sin(2π f t)!",
              explanation = "Matching x = 0.08 sin(20π t) with A sin(2π f t): A = 0.08 m, and 2π f = 20π ⇒ f = 10 Hz (period T = 0.10 s).",
              optionExplanations =
                listOf(
                  "Correct: A = 0.08 m and ω = 20π = 2πf ⇒ f = 10 Hz.",
                  "20 Hz forgets to divide 20π by 2π (20 is 2f, not f!).",
                  "0.04 m unnecessarily halves the amplitude already written as 0.08 m.",
                  "0.16 m is the peak-to-peak sweep (2A), and 20π is angular frequency ω in rad/s, not Hz.",
                ),
            ),
            MicroDrill(
              prompt = "A particle executes SHM with amplitude A = 5.0 cm and angular frequency ω = 4.0 rad/s. What is its speed when its displacement from equilibrium is x = 3.0 cm?",
              options = listOf("8.0 cm/s", "12.0 cm/s", "16.0 cm/s", "20.0 cm/s"),
              correctIndex = 2,
              hint = "Use v = ω √(A² − x²) — spot the 3–4–5 right triangle!",
              explanation = "v = 4.0 √(5.0² − 3.0²) = 4.0 √(25 − 9) = 4.0 √16 = 4.0 × 4.0 = 16.0 cm/s (0.16 m/s).",
              optionExplanations =
                listOf(
                  "8.0 cm/s subtracts 5 − 3 = 2 without squaring (4 × 2 = 8)!",
                  "12.0 cm/s computes ω × x = 4 × 3 instead of ω √(A² − x²).",
                  "Correct: 4.0 × √(25 − 9) = 4.0 × 4.0 = 16.0 cm/s.",
                  "20.0 cm/s (= ωA = 4 × 5) is the MAXIMUM speed at the centre x = 0, not at x = 3 cm.",
                ),
            ),
          ),
      ),

      // ── 5. ENERGY EXCHANGE & GRAPHS IN SHM ───────────────────────────────────
      ConceptBlock(
        heading = "Energy Exchange & Graphs in Simple Harmonic Motion (SHM)",
        explanation =
          "In an ideal undamped SHM oscillator (pendulum or mass-spring), energy continuously sloshes back and forth between **potential energy (PE)** and **kinetic energy (KE)** while **total mechanical energy E stays strictly constant**:\n\n" +
            "• **Potential Energy at displacement x:** **PE = ½ k x² = ½ m ω² x²** (U-shaped parabola: 0 at centre x = 0, max **½ k A²** at extremes ±A).\n" +
            "• **Kinetic Energy at displacement x:** **KE = ½ m v² = ½ m ω² (A² − x²)** (inverted parabola: max **½ m ω² A²** at centre x = 0, 0 at extremes ±A).\n" +
            "• **Total Mechanical Energy:** **E_total = PE + KE = ½ k A² = ½ m ω² A² = ½ m v_max²** (**constant horizontal line** across −A ≤ x ≤ +A!).\n\n" +
            "**Three Crucial Energy Ratios Tested in JAMB & WAEC:**\n" +
            "1. **Amplitude Scaling:** Since E_total ∝ A², **doubling amplitude quadruples (×4) total energy**; halving amplitude quarters it (÷4)! Likewise with frequency: E_total ∝ f².\n" +
            "2. **At Half Amplitude (x = A/2):** PE = ½k(A/2)² = **¼ E_total (25%)**, leaving KE = **¾ E_total (75%)**! Ratio KE : PE = **3 : 1**!\n" +
            "3. **Where KE = PE (50% / 50% split):** ½kx² = ½(½kA²) ⇒ x² = A²/2 ⇒ **x = ±A / √2 ≈ ±0.707 A** *(NOT A/2!)*.\n\n" +
            "**Energy Frequency Trap:** During ONE complete SHM cycle (period T, frequency f), the bob passes through the centre TWICE (KE peaks twice) and visits the two extremes ±A (PE peaks twice). Therefore, **PE and KE oscillate at frequency 2f (period T/2)**!",
        keyFormula = "PE = \\frac{1}{2}m\\omega^2 x^2 \\; | \\; KE = \\frac{1}{2}m\\omega^2(A^2 - x^2) \\; | \\; E_{\\text{total}} = \\frac{1}{2}kA^2 = \\frac{1}{2}m\\omega^2 A^2",
        keyDistinctions =
          listOf(
            "Where KE = PE: x = ±A/√2 (≈ 0.707 A), NOT x = A/2! At x = A/2, PE is only ¼ E_total and KE is ¾ E_total.",
            "Energy-vs-displacement graph: PE is upward parabola, KE is downward parabola, E_total is a flat horizontal line touching both peaks.",
            "Frequency of displacement/velocity = f; frequency of KE or PE oscillation = 2f (since sin²(ωt) = ½[1 − cos(2ωt)]!).",
            "On a real swinging pendulum with air drag, the flat E_total line slowly drops downward as mechanical energy turns into heat.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: If amplitude of SHM is doubled (or tripled), by what factor does total energy change? (4× or 9×!)",
            "JAMB Higher-Order: Fraction of total energy that is kinetic (or potential) at x = A/2 (¾ KE, ¼ PE!).",
            "JAMB Conceptual: Displacement at which KE = PE (A/√2!).",
            "WAEC Paper 2 Theory: Sketch PE, KE, and Total Energy against displacement x from −A to +A on the same labelled axes.",
          ),
        examTip =
          "Instant fraction shortcut: PE / E_total = (x / A)²! Plug x/A = ½ → PE = (½)² = ¼ (25%), so KE = 1 − ¼ = ¾ (75%). Plug x/A = 3/5 → PE = 9/25, KE = 16/25!",
        recap =
          "E_total = ½kA² = ½mω²A² (constant, ∝ A²). PE/E = (x/A)². At x = A/2: 25% PE, 75% KE. Equal split (KE = PE) at x = A/√2. Energy frequency = 2f.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A mass-spring oscillator performs undamped SHM with total mechanical energy 12 J. If its amplitude A is DOUBLED without changing the mass or spring constant, what is its new total energy?",
              options = listOf("6 J", "24 J", "36 J", "48 J"),
              correctIndex = 3,
              hint = "Check how total energy E = ½ k A² scales with amplitude A.",
              explanation = "Since E_total = ½ k A² ∝ A², doubling A multiplies total energy by 2² = 4: E_new = 4 × 12 = 48 J.",
              optionExplanations =
                listOf(
                  "6 J halves the energy instead of quadrupling it.",
                  "24 J scales linearly (×2), forgetting that A is SQUARED in ½kA²!",
                  "36 J multiplies by 3 instead of 2² = 4.",
                  "Correct: E ∝ A² ⇒ 2² × 12 = 48 J.",
                ),
            ),
            MicroDrill(
              prompt = "At what displacement x from equilibrium is the kinetic energy of a simple harmonic oscillator (amplitude A) exactly EQUAL to its potential energy?",
              options = listOf("x = 0", "x = ±A / 2", "x = ±A / √2", "x = ±A"),
              correctIndex = 2,
              hint = "Set PE / E_total = (x / A)² = ½ and solve for x!",
              explanation = "KE = PE means PE = ½ E_total ⇒ ½kx² = ½(½kA²) ⇒ x² = A²/2 ⇒ x = ±A / √2 ≈ ±0.707 A.",
              optionExplanations =
                listOf(
                  "At x = 0 (centre), 100% of energy is kinetic and PE = 0.",
                  "Classic trap! At x = ±A/2, PE = (½)² E = ¼ E (25%) while KE = ¾ E (75%) — NOT equal!",
                  "Correct: (A/√2)² = A²/2 gives 50% PE and 50% KE.",
                  "At x = ±A (extremes), 100% of energy is potential and KE = 0.",
                ),
            ),
          ),
      ),

      // ── 6. SIMPLE PENDULUM & LOADED HELICAL SPRING ───────────────────────────
      ConceptBlock(
        heading = "Simple Pendulum, Loaded Spring & Oscillating SHM Systems",
        explanation =
          "Compare the two flagship JAMB & WAEC SHM oscillators side-by-side — examiners LOVE contrasting what affects each period!\n\n" +
            "**1. Simple Pendulum (valid for small angular amplitude θ ≤ 10°, where sin θ ≈ θ):**\n" +
            "• **T = 2π √(L / g)**   and   **f = (1 / 2π) √(g / L)**.\n" +
            "• Depends ONLY on effective length **L** (pivot to centre of bob!) and local gravity **g**.\n" +
            "• **INDEPENDENT of bob mass m**, bob material, and small amplitude!\n" +
            "• **Length scaling:** T ∝ √L ⇒ **L ∝ T²** (double T → 4× L; triple T → 9× L!).\n" +
            "• **Pendulum Clocks:** A *seconds pendulum* has **T = 2.0 s** (1 s per half-swing, L ≈ 0.994 m ≈ 1.0 m). Taking a pendulum clock to the **Moon** or a **high mountain** lowers g ⇒ T INCREASES ⇒ clock ticks slower (**LOSES time!**). In **hot weather**, thermal expansion lengthens a metal pendulum rod L ⇒ T increases ⇒ clock **LOSES time!** (Cold weather shrinks L → clock runs FAST / gains time!).\n\n" +
            "**2. Loaded Helical (Spiral) Spring (horizontal OR vertical!):**\n" +
            "• **T = 2π √(m / k)**   and   **ω = √(k / m)**, where k is spring force constant (N/m).\n" +
            "• **Static Extension Shortcut:** When mass m hangs quietly at rest, mg = ke ⇒ m/k = e/g ⇒ **T = 2π √(e / g)**!\n" +
            "• **DOES depend on mass m** (T ∝ √m; quadruple mass → double T!), and is **INDEPENDENT of local gravity g** — a loaded spring oscillates with the **EXACT SAME period on the Moon** (and inside the ISS!) because m and k do not change!\n" +
            "• **Spring Combinations:** Two springs side-by-side (**parallel**): **k_eff = k₁ + k₂** (stiffer → shorter T). End-to-end (**series**): **1/k_eff = 1/k₁ + 1/k₂** (softer → longer T).\n\n" +
            "**3. Other Classic SHM Systems:** Liquid oscillating in a U-tube, weighted test tube/hydrometer bobbing in water, prongs of a struck tuning fork, vibrating guitar string element, torsional wire pendulum.",
        keyFormula = "T_{\\text{pend}} = 2\\pi\\sqrt{\\frac{L}{g}} \\;\\; (L \\propto T^2) \\quad | \\quad T_{\\text{spring}} = 2\\pi\\sqrt{\\frac{m}{k}} = 2\\pi\\sqrt{\\frac{e}{g}}",
        keyDistinctions =
          listOf(
            "Simple Pendulum: mass m does NOT affect T; gravity g DOES affect T (on Moon where g_M = g/6, T_M = √6 T_E ≈ 2.45× slower!).",
            "Loaded Spring: mass m DOES affect T (T ∝ √m); gravity g does NOT affect T (same period on Earth, Moon, or in space!).",
            "Pendulum inside a lift: accelerating UP (+a) gives effective g_eff = g + a (shorter T, faster swing!). Accelerating DOWN (−a) gives g_eff = g − a (longer T, slower!). Free fall (a = g) ⇒ g_eff = 0 ⇒ stops oscillating (T → ∞)!",
            "Real vertical spring with own mass m_s: add ⅓ m_s to load mass (effective mass m + m_s/3), explaining small negative x-intercept in Paper 3 T² vs m graphs!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Take a simple pendulum AND a loaded spring to the Moon — pendulum period increases (×√6), spring period stays UNCHANGED!",
            "JAMB Objective: Given T₁ at length L₁, compute new length L₂ needed to double or triple period (L ∝ T²).",
            "WAEC Calculation: Given mass m hung on a spring extends it by e = 10 cm, compute oscillation period using T = 2π√(e/g)!",
            "WAEC Theory: Explain why a brass-rod pendulum clock loses time on a hot afternoon in Maiduguri.",
          ),
        examTip =
          "Memorize the 'Clock-Period Opposite Rule': LONGER period T means each tick takes MORE seconds → the clock runs SLOW (LOSES time)!",
        recap =
          "Pendulum T = 2π√(L/g) (no m; slows on Moon or when heated). Spring T = 2π√(m/k) = 2π√(e/g) (depends on m; unchanged on Moon!).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A mass suspended from a light helical spring oscillates vertically with a period of 1.8 s on Earth. If the EXACT same apparatus is taken to the Moon (where g is 1/6th of Earth's), what will its new period of oscillation be?",
              options = listOf("0.30 s", "0.73 s", "1.8 s", "4.4 s"),
              correctIndex = 2,
              hint = "Check whether acceleration due to gravity g appears in T = 2π√(m / k)!",
              explanation = "A spring's period T = 2π√(m/k) depends ONLY on inertial mass m and spring stiffness k — neither changes on the Moon! (Only its equilibrium rest extension e shrinks to e/6, so e/g stays identical!) Thus T remains 1.8 s.",
              optionExplanations =
                listOf(
                  "0.30 s divides 1.8 by 6 erroneously.",
                  "0.73 s divides 1.8 by √6 erroneously.",
                  "Correct: m and k are intrinsic properties independent of g, so T remains 1.8 s on the Moon!",
                  "4.4 s (= 1.8 × √6) would apply to a SIMPLE PENDULUM, NOT a loaded helical spring!",
                ),
            ),
            MicroDrill(
              prompt = "A 0.40 kg mass attached to a horizontal spring of force constant k = 160 N/m oscillates on a frictionless air track. What is its angular frequency ω and period T?",
              options =
                listOf(
                  "ω = 20 rad/s, T = 0.1π s",
                  "ω = 400 rad/s, T = 0.005π s",
                  "ω = 0.05 rad/s, T = 40π s",
                  "ω = 10 rad/s, T = 0.2π s",
                ),
              correctIndex = 0,
              hint = "Recall ω = √(k / m) and T = 2π / ω.",
              explanation = "k / m = 160 / 0.40 = 400 s⁻² ⇒ ω = √400 = 20 rad/s. Period T = 2π / ω = 2π / 20 = 0.1π s (≈ 0.314 s).",
              optionExplanations =
                listOf(
                  "Correct: ω = √(160 / 0.40) = √400 = 20 rad/s; T = 2π / 20 = 0.1π s.",
                  "400 is ω² (= k/m), forgetting to take the square root!",
                  "Inverts the ratio as √(m/k) = 1/20 = 0.05 s/rad instead of √(k/m).",
                  "10 rad/s miscomputes √400 as 10 instead of 20.",
                ),
            ),
          ),
      ),

      // ── 7. DAMPING, RESONANCE & WAEC PAPER 3 PENDULUM PRACTICAL ──────────────
      ConceptBlock(
        heading = "Damped Oscillations, Resonance & Practical Pendulum g",
        explanation =
          "**1. Free, Damped & Forced Oscillations:**\n" +
            "• **Free (Natural) Oscillation:** System vibrates at its own **natural frequency f₀** after an initial displacement with no ongoing external push.\n" +
            "• **Damped Oscillation:** Real resistive forces (air drag, bearing friction, viscous oil) continuously drain mechanical energy into heat, so **amplitude decays exponentially** with time:\n" +
            "  – *Light (under-) damping:* swings back and forth many times with shrinking amplitude (pendulum in air).\n" +
            "  – *Critical damping:* returns to rest in the **shortest possible time with NO overshoot** (car shock absorbers, moving-coil voltmeter needles, automatic door closers).\n" +
            "  – *Heavy (over-) damping:* creeps slowly back to equilibrium without oscillating (pendulum immersed in thick honey/engine oil).\n" +
            "• **Forced Vibration & Resonance:** Applying a continuous periodic driving force of frequency **f_d** forces the system to oscillate at f_d. When **f_d = f₀**, **Resonance** occurs — amplitude spikes sharply due to maximum power transfer! *(Adding damping lowers and flattens the resonance peak.)*\n" +
            "  – **Useful resonance:** Tuning radio/TV receivers (LC circuit), microwave ovens heating water molecules, MRI medical imaging, musical organ pipes/guitar soundboards.\n" +
            "  – **Destructive resonance:** Soldiers marching in step across suspension bridges (must **break step**!), wind gusts collapsing bridges (Tacoma Narrows, 1940), earthquakes matching building natural frequencies, shattering glass with a matching musical pitch.\n\n" +
            "**2. WAEC Paper 3 Simple Pendulum Practical (Measuring g):**\n" +
            "• Measure effective length **L = l_thread + r_bob** from the bottom edge of the **split cork** clamp to the **centre** of the spherical bob (measure bob diameter with vernier caliper!).\n" +
            "• Displace through a **small angle (θ ≤ 10°)** in ONE vertical plane (avoid conical/elliptical swirling!).\n" +
            "• Time **20 complete oscillations** (from equilibrium centre using a fiducial pin — speed is fastest there, sharpest timing!) twice (t₁, t₂). Mean t = (t₁ + t₂)/2; **T = t / 20** (slashes human reaction-time error 20-fold!).\n" +
            "• Squaring T = 2π√(L/g) gives **T² = (4π² / g) L**. Plot **T² (s²) on vertical axis vs L (m) on horizontal axis** → straight line through origin with **slope S = ΔT² / ΔL = 4π² / g ⇒ g = 4π² / S**!\n" +
            "• *Common WAEC twist:* If L is in **cm**, convert L to metres (÷ 100) before dividing, OR divide g (cm/s²) by 100 to obtain **m/s²** (~9.8 m/s²).",
        keyFormula = "f_{\\text{drive}} = f_0 \\; (\\text{Resonance}) \\quad | \\quad T^2 = \\left(\\frac{4\\pi^2}{g}\\right) L \\implies g = \\frac{4\\pi^2}{\\text{Slope } S}",
        keyDistinctions =
          listOf(
            "Timing 20 oscillations instead of 1 does NOT remove reaction error completely — it REDUCES fractional error in single period T by a factor of 20!",
            "Counting rule for Paper 3: say 'ZERO' (not 'ONE'!) as you click START when the bob crosses the centre marker; click STOP on '20'!",
            "Axis-swap alert: if L (vertical) is plotted against T² (horizontal), then slope = g / (4π²) ⇒ g = 4π² × slope (multiply instead of divide!).",
            "Paper 3 pendulum precautions (past tense!): (1) Avoided air draughts/switched off fans; (2) Ensured small angle of swing (θ ≤ 10°); (3) Avoided conical oscillations (kept swing in one vertical plane); (4) Avoided parallax error when reading metre rule and stopwatch; (5) Counted from zero and repeated timing for each length.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Why soldiers are ordered to break step when crossing a suspension bridge (prevent destructive resonance when marching frequency matches bridge's natural frequency).",
            "WAEC Objective: Match damping type (critical damping) to car shock absorbers / galvanometer pointers.",
            "WAEC Paper 3 Practical: Given a T² vs L slope S (e.g. 4.0 s²/m), compute g = 4π² / S and check consistent 2–3 d.p. tabulation!",
            "JAMB Objective: Effect of increasing damping on a resonance curve (peak amplitude drops and curve broadens).",
          ),
        examTip =
          "Memorize the handy WAEC Paper 3 sanity check: on Earth (g ≈ 9.81 m/s², 4π² ≈ 39.48), the slope of T² (s²) vs L (m) is ALWAYS right around 4.0 s²/m!",
        recap =
          "Critical damping stops bounce fastest. Resonance peaks when f_drive = f₀. Paper 3 pendulum: small angle, time 20 swings, plot T² vs L ⇒ g = 4π²/slope.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Why are marching soldiers instructed to 'break step' (walk out of unison) when crossing a long metal suspension bridge?",
              options =
                listOf(
                  "To reduce their total combined weight acting on the bridge cables",
                  "To prevent forced resonance that would cause dangerously large vibration amplitudes",
                  "To eliminate static friction between their boots and the bridge deck",
                  "To increase the natural frequency of the metal bridge",
                ),
              correctIndex = 1,
              hint = "What happens if rhythmic footsteps apply a periodic driving frequency equal to the bridge's natural frequency f₀?",
              explanation = "Synchronized marching supplies a strong periodic driving force. If its frequency matches the bridge's natural frequency f₀, resonance causes extreme oscillation amplitudes that can fracture or collapse the bridge.",
              optionExplanations =
                listOf(
                  "Breaking step does not change the soldiers' total mass or gravitational weight.",
                  "Correct: unsynchronized footsteps avoid matching the bridge's natural frequency and prevent destructive resonance.",
                  "Friction is needed for walking and is unrelated to breaking step.",
                  "Natural frequency depends on the bridge's mass and stiffness, not on marching synchronization.",
                ),
            ),
            MicroDrill(
              prompt = "In a WAEC Paper 3 simple pendulum experiment, a student plots T² (s²) on the vertical axis against length L (m) on the horizontal axis and obtains a straight-line slope of 4.00 s²/m. Taking π² = 9.87, calculate her experimental value of g.",
              options = listOf("2.47 m/s²", "4.94 m/s²", "9.87 m/s²", "19.74 m/s²"),
              correctIndex = 2,
              hint = "Compare T² = (4π² / g) L with y = S x, so g = 4π² / S.",
              explanation = "Slope S = 4π² / g = 4.00 s²/m ⇒ g = (4 × 9.87) / 4.00 = 9.87 m/s².",
              optionExplanations =
                listOf(
                  "2.47 m/s² divides π² by 4.00, forgetting the factor of 4 in (2π)² = 4π²!",
                  "4.94 m/s² uses 2π² instead of 4π² (forgetting to square the 2 in 2π!).",
                  "Correct: g = 4π² / S = 4(9.87) / 4.00 = 9.87 m/s².",
                  "19.74 m/s² doubles the correct value erroneously.",
                ),
            ),
          ),
      ),
    )
}
