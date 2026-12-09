package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 01, Topic 2:
 * Scalars, Vectors, Parallelogram/Polygon Laws, Subtraction, Orthogonal & Inclined-Plane
 * Resolution, Multi-Vector Component Summation, Relative Velocity, Lami's Theorem,
 * and WAEC Paper 3 Force-Board Practical.
 *
 * Syllabus basis: JAMB UTME Physics Section 2 & WAEC WASSCE Physics Section I / Paper 3.
 */
object PhysicsTopic02Vectors {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_02_vectors",
      moduleId = "phys_mod_1",
      subjectId = "physics",
      title = "Scalars, Vectors & Force Resolution",
      durationMinutes = 38,
      syllabusTag = "JAMB Sec. 2 • WAEC Sec. I & Paper 3 Force Board",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 2 (Scalars, Vectors & Relative Velocity)",
          waecSection = "WAEC WASSCE Physics Sec. I (Scalars, Vectors, Resolution & Equilibrium)",
          jambObjectives =
            listOf(
              "Distinguish clearly between scalar and vector quantities and give authentic examples of each.",
              "Determine the resultant of two or more coplanar vectors by graphical (triangle, parallelogram, polygon) and analytical methods.",
              "Resolve a single vector into two mutually perpendicular components, including weight on an inclined plane.",
              "Apply vector subtraction to relative velocity (collinear, perpendicular, rain-umbrella, river-crossing, and crosswind problems).",
              "Determine the equilibrant of a system of concurrent forces and apply Lami's theorem to three-force equilibrium.",
            ),
          waecObjectives =
            listOf(
              "Define scalar and vector quantities with SI units and contrast algebraic addition against vector addition.",
              "Represent vectors accurately to scale using arrows, tail-to-head ordering, and three-figure bearings.",
              "State and apply the triangle, parallelogram, and polygon laws of vectors to compute magnitude and direction of resultants.",
              "Resolve forces horizontally, vertically, and parallel/perpendicular to inclined planes, and explain pulling vs pushing friction effects.",
              "Verify the parallelogram law of forces experimentally on a force board with proper parallax precautions.",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily test scalar/vector classification, the parallelogram cosine rule, horizontal/vertical resolution, inclined-plane components, relative velocity, and three-force equilibrium.",
          jambSpecificFocus =
            "Fast 40–60 s recognition of tricky scalars (pressure, electric current, work, energy), special equal-vector angles (60°, 90°, 120°), impossible resultant ranges, rebound velocity change, and river shortest-time vs shortest-path speed calculations.",
          waecSpecificFocus =
            "Full Paper 2 step-by-step component summation tables (ΣFx, ΣFy, quadrant bearing), labelled free-body diagrams on inclined planes, Lami's theorem tension derivations, and complete statements of vector laws.",
          waecPracticalFocus =
            "Paper 3 Force-Board experiment verifies the parallelogram/triangle law of forces using pulleys, slotted masses, and a plane mirror strip to avoid parallax; demands suitable scale selection covering over half the drawing sheet, neat diagonal measurement, and realistic precautions.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Scalars, Vectors & Relative Velocity",
              "Official WAEC WASSCE Physics Syllabus — Section I (Vectors & Concurrent Equilibrium) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all exercises are original exam-style practice items.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "SI units of length, mass, time, force, velocity, and acceleration (Topic 1)",
          "Pythagoras' theorem and basic right-triangle trigonometry (SOH-CAH-TOA)",
          "Special angles: sin/cos/tan of 0°, 30°, 45°, 60°, 90°, 120°, 150°, 180°",
          "Three-figure compass bearings (000° clockwise from North to 360°)",
        ),
      dependencySummary =
        "Vector resolution and addition power almost every later Physics topic: projectile trajectories, Newton's second law on slopes, static moments and torque, momentum collisions, electric field superposition, and magnetic Lorentz forces.",
      learningOutcomes =
        listOf(
          "Classify any JAMB/WAEC physical quantity accurately as a scalar or a vector, including subtle cases like pressure, electric current, and field intensity.",
          "Calculate the resultant magnitude and direction of two coplanar vectors at any angle using Pythagoras, cosine rule, sine rule, and equal-vector shortcuts.",
          "Subtract vectors accurately to compute change in velocity (rebounds and turns) and construct triangle/polygon scale diagrams.",
          "Resolve any angled vector into orthogonal components whether measured from horizontal, vertical, or an inclined plane.",
          "Combine three or more coplanar forces using signed component summation (ΣFx, ΣFy) and convert reference angles into exact three-figure bearings.",
          "Solve collinear and 2D relative velocity problems—including rain tilt, crosswinds, and river-crossing shortest time vs shortest path.",
          "Find equilibrants, solve three-force equilibrium via Lami's theorem, and describe the WAEC Paper 3 force-board experiment with valid precautions.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Scalar Quantity",
            definition = "A physical quantity completely specified by its numerical magnitude and appropriate unit, having no direction in space.",
            simpleMeaning = "A 'how much only' measurement—you add scalars like ordinary numbers (e.g. 2 kg + 3 kg = 5 kg).",
            examUsage = "Watch out for pressure, electric current, voltage, resistance, work, energy, and power—all are SCALARS.",
          ),
          VocabularyEntry(
            term = "Vector Quantity",
            definition = "A physical quantity completely specified by both magnitude (with unit) and a definite direction, obeying the parallelogram law of addition.",
            simpleMeaning = "A 'how much + which way' arrow quantity whose combined effect depends on the angle between arrows.",
            examUsage = "Displacement, velocity, acceleration, force, weight, momentum, impulse, torque (moment), and field strengths (g, E, B).",
          ),
          VocabularyEntry(
            term = "Resultant Vector (R)",
            definition = "A single vector that produces the exact same physical effect (magnitude and direction) as two or more vectors acting simultaneously.",
            simpleMeaning = "One replacement arrow that does the combined job of all the separate arrows together.",
            examUsage = "WAEC Paper 2 asks candidates to define 'resultant of two forces'—always mention 'single force with the same effect'.",
          ),
          VocabularyEntry(
            term = "Equilibrant Vector (E)",
            definition = "A single vector equal in magnitude to the resultant vector, acting along the same line of action, but in the exact opposite direction (180° reversed).",
            simpleMeaning = "The balancing force that cancels out the resultant to bring a body into equilibrium (R + E = 0).",
            examUsage = "To get the equilibrant bearing from a resultant bearing, add or subtract 180°.",
          ),
          VocabularyEntry(
            term = "Orthogonal Components",
            definition = "Two mutually perpendicular vectors (typically horizontal F_x and vertical F_y) whose vector sum equals a given single vector F.",
            simpleMeaning = "Splitting one diagonal arrow into one purely sideways part and one purely up/down part.",
            examUsage = "Adjacent side uses cosine; opposite side uses sine. Always check which axis the angle touches.",
          ),
          VocabularyEntry(
            term = "Polygon Law of Vectors",
            definition = "If several coplanar vectors acting at a point are represented in magnitude and direction by the sides of an open polygon taken in order, their resultant is the closing side drawn from the tail of the first vector to the head of the last.",
            simpleMeaning = "Chain arrows tail-to-head; the shortcut arrow from start to finish is the resultant.",
            examUsage = "If the polygon closes back on the start with arrows all in order, the resultant is ZERO (equilibrium).",
          ),
          VocabularyEntry(
            term = "Relative Velocity (v_AB)",
            definition = "The velocity of object A as measured by an observer moving with object B, defined mathematically by the vector difference v_AB = v_A − v_B.",
            simpleMeaning = "How fast and in what direction A appears to move when you pretend B is standing still.",
            examUsage = "Same direction: subtract speeds; opposite directions: add speeds; perpendicular: use Pythagoras.",
          ),
          VocabularyEntry(
            term = "Lami's Theorem",
            definition = "When three coplanar, concurrent, non-collinear forces hold a body in equilibrium, each force is proportional to the sine of the angle between the other two forces.",
            simpleMeaning = "P / sin(opposite angle) is the same ratio for all three balancing forces at a knot.",
            examUsage = "Check that the three opposite angles around the point sum to exactly 360° before computing.",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic02VectorsPractice.workedExamples,
      scenarios = PhysicsTopic02VectorsPractice.scenarios,
      labType = PracticalLabType.MEASUREMENT_VECTOR_LAB,
      labBrief =
        "Explore all three vector bench modes below: drag F₂ in the Parallelogram & Equilibrant Sandbox, toggle horizontal vs vertical reference axes in Resolution Mode, and test shortest-time vs shortest-path River Crossing!",
      exercises = PhysicsTopic02VectorsPractice.exercises,
      misconceptions = PhysicsTopic02VectorsPractice.misconceptions,
      guidedPractice = PhysicsTopic02VectorsPractice.guidedPractice,
      masteryProject = PhysicsTopic02VectorsPractice.masteryProject,
      cheatSheet = PhysicsTopic02VectorsPractice.cheatSheet,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // 1/7: Scalar vs Vector Quantities & Representation
      ConceptBlock(
        heading = "Scalar vs Vector Quantities & Representation",
        explanation =
          "In everyday speech, saying a bus went '50 km' leaves out where it ended up—it could be 50 km North toward Ibadan or back at the garage! Physics splits measurable quantities into two strict families. A scalar quantity has ONLY magnitude (size + unit) and follows ordinary arithmetic: mass (kg), distance (m), speed (m/s), time (s), temperature (K), density (kg/m³), volume (m³), pressure (Pa), work, energy (J), power (W), electric charge (C), potential difference (V), resistance (Ω), and electric current (A). A vector quantity requires BOTH magnitude and direction AND must obey the parallelogram law of vector addition: displacement (m), velocity (m/s), acceleration (m/s²), force and weight (N), linear momentum (kg·m/s), impulse (N·s), moment/torque (N·m), gravitational field strength (g), electric field intensity (E), and magnetic flux density (B). On paper, a vector is drawn as a straight arrow: its tail marks the starting point, its shaft length is scaled to the magnitude (e.g. 1 cm = 10 N), and its arrowhead points along the exact compass bearing (measured clockwise from North, 000° to 360°) or quadrant angle (e.g. N30°E).",
        keyFormula =
          "\\vec{A} = A_x\\hat{i} + A_y\\hat{j}   |   |\\vec{A}| = \\sqrt{A_x^2 + A_y^2}   |   -\\vec{A} = \\text{same length, } 180^{\\circ} \\text{ reversed}",
        mechanismWhyHow =
          "Merely having a direction inside a circuit does NOT automatically make a quantity a vector! Electric current flows from positive to negative, yet when two currents of 3 A and 4 A meet at a wire junction at ANY angle (30°, 90°, or 120°), the outgoing current is ALWAYS 7 A—never 5 A. Because it adds algebraically instead of by the parallelogram law, electric current is a scalar.",
        keyDistinctions =
          listOf(
            "Distance (scalar, total path length ≥ 0) vs Displacement (vector, shortest straight-line change from start to finish; zero for any closed round trip).",
            "Speed (scalar, distance/time) vs Velocity (vector, displacement/time). A car circling a roundabout at steady 40 km/h has constant speed but CHANGING velocity!",
            "Pressure (scalar: Pascal's principle transmits pressure equally in ALL directions) vs Force/Thrust (vector: acts in one specific direction).",
            "Work, Energy & Power (scalars: W = F·d cos θ is a dot product) vs Torque/Moment (vector: τ = F × d is a rotational cross product).",
            "Equal vectors share BOTH identical magnitude and identical parallel direction (even if drawn at different points on a page).",
            "Negative vector (−A) keeps the exact same magnitude as A but flips its direction by 180° (e.g. bearing 040° becomes 220°).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Pick the single list containing ONLY vectors (or ONLY scalars), deliberately slipping in pressure, electric current, energy, or distance as decoys.",
            "WAEC Objective: Compute total distance vs net displacement for an athlete running half a lap or one full lap on a circular track of radius r (half lap: distance = πr, displacement = 2r; full lap: distance = 2πr, displacement = 0).",
            "WAEC Paper 2 Theory: Define scalar and vector quantities, state two differences between distance and displacement, and list four examples of each.",
          ),
        examTip =
          "If a question asks why electric current or pressure is a scalar, write: 'It does not obey the parallelogram law of vector addition; it adds algebraically.'",
        recap =
          "Scalars = magnitude + unit (ordinary addition). Vectors = magnitude + unit + direction + parallelogram law.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which set contains ONLY vector quantities?",
              options =
                listOf(
                  "Force, Pressure, Acceleration",
                  "Impulse, Weight, Electric field intensity",
                  "Electric current, Momentum, Displacement",
                  "Work, Torque, Velocity",
                ),
              correctIndex = 1,
              hint = "Eliminate any option containing pressure, electric current, or work.",
              explanation = "Impulse (FΔt), weight (mg downward), and electric field intensity (F/q) all possess magnitude, unique direction, and obey vector addition.",
              optionExplanations =
                listOf(
                  "Pressure is a scalar (acts isotropically inside fluids), even though force and acceleration are vectors.",
                  "Impulse, weight, and electric field intensity are all genuine vector quantities.",
                  "Electric current adds algebraically at junctions (Kirchhoff's first law), so it is a scalar.",
                  "Work (J) is a scalar energy transfer, even though torque and velocity are vectors.",
                ),
            ),
            MicroDrill(
              prompt = "An athlete runs exactly halfway around a circular track of radius 70 m (take π = 22/7). What are the distance covered and the magnitude of net displacement?",
              options =
                listOf(
                  "Distance = 140 m, Displacement = 220 m",
                  "Distance = 220 m, Displacement = 0 m",
                  "Distance = 220 m, Displacement = 140 m",
                  "Distance = 440 m, Displacement = 140 m",
                ),
              correctIndex = 2,
              hint = "Half the circumference is πr; the straight line across the circle is the diameter 2r.",
              explanation = "Distance along the semicircle = πr = (22/7) × 70 = 220 m. Displacement is the straight diameter across = 2r = 140 m.",
              optionExplanations =
                listOf(
                  "Swaps the two definitions—distance along a curve can never be smaller than the straight-line displacement.",
                  "Zero displacement occurs only after a FULL lap returning to the starting point, not a half lap.",
                  "Correct: curved path length πr = 220 m and straight-line diameter 2r = 140 m.",
                  "440 m is the full circumference (2πr), double the distance run in a half lap.",
                ),
            ),
          ),
      ),

      // 2/7: Parallelogram Law & Resultant Vector Addition
      ConceptBlock(
        heading = "Parallelogram Law & Resultant Vector Addition",
        explanation =
          "Unlike scalars, two forces of 3 N and 4 N do NOT automatically sum to 7 N—their combined effect (resultant R) depends entirely on the angle θ between their tails. Five standard cases cover every JAMB and WAEC question: (1) Parallel / same direction (θ = 0°): forces reinforce fully to give the MAXIMUM resultant R_max = F₁ + F₂. (2) Anti-parallel / opposite directions (θ = 180°): forces oppose directly to give the MINIMUM resultant R_min = |F₁ − F₂| in the direction of the larger force. Therefore, ANY valid resultant of F₁ and F₂ MUST lie inside the closed interval |F₁ − F₂| ≤ R ≤ F₁ + F₂. (3) Perpendicular (θ = 90°): Pythagoras gives R = √(F₁² + F₂²) and direction tan α = F₂ / F₁ relative to F₁. (4) General angle θ (0° < θ < 180°): State the Parallelogram Law of Vectors — 'If two vectors acting simultaneously at a point are represented in magnitude and direction by the adjacent sides of a parallelogram drawn from that point, their resultant is represented by the diagonal drawn from the same point.' Using cosine geometry gives R = √(F₁² + F₂² + 2F₁F₂ cos θ), and direction angle α from F₁ satisfies tan α = (F₂ sin θ) / (F₁ + F₂ cos θ). (5) Equal vectors (F₁ = F₂ = F): R collapses to the rapid identity R = 2F cos(θ/2) bisecting the angle θ.",
        keyFormula =
          "R = \\sqrt{F_1^2 + F_2^2 + 2F_1 F_2 \\cos\\theta}   |   \\tan\\alpha = \\frac{F_2 \\sin\\theta}{F_1 + F_2 \\cos\\theta}   |   |F_1 - F_2| \\le R \\le F_1 + F_2",
        mechanismWhyHow =
          "Students often confuse the PLUS sign in the parallelogram law with the MINUS sign in the pure geometry cosine rule (c² = a² + b² − 2ab cos C). They are identical! When you slide F₂ from tail-to-tail (angle θ) to tail-to-head to complete the triangle, the interior triangle angle facing R is C = 180° − θ. Since cos(180° − θ) = −cos θ, subtracting 2F₁F₂(−cos θ) turns directly into +2F₁F₂ cos θ!",
        keyDistinctions =
          listOf(
            "Angle θ = angle between the two vector TAILS (both pointing away from the same vertex). If θ > 90° (obtuse), cos θ is negative, pulling R smaller than √(F₁² + F₂²).",
            "High-speed equal-vector table (F₁ = F₂ = F): θ = 0° → 2F; θ = 60° → F√3; θ = 90° → F√2; θ = 120° → F; θ = 180° → 0.",
            "Common JAMB/WAEC right-triangle triples: (3, 4, 5), (6, 8, 10), (5, 12, 13), (8, 15, 17), (7, 24, 25), (9, 12, 15).",
            "Resultant ALWAYS leans closer to the LARGER force: if F₁ > F₂, then α < θ/2.",
            "As angle θ increases continuously from 0° to 180°, the resultant magnitude R strictly DECREASES from F₁ + F₂ down to |F₁ − F₂|.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: 'Which value CANNOT be the resultant of forces F₁ and F₂?' — test |F₁ − F₂| ≤ R ≤ F₁ + F₂ in 5 seconds.",
            "JAMB Objective: Two forces with clean integer resultant at 60° or 120° (e.g. 3 N & 5 N at 60° → 7 N; 6 N & 10 N at 60° → 14 N; 5 N & 8 N at 120° → 7 N).",
            "WAEC Theory: State the Parallelogram Law of Forces verbatim, draw a labelled diagram showing θ and α, and compute both magnitude R and direction α.",
          ),
        examTip =
          "Memorize exact cosine signs: cos(60°) = +0.5, cos(90°) = 0, cos(120°) = −0.5, cos(180°) = −1.0. For equal vectors at 120°, R equals either force!",
        recap =
          "R ranges from |F₁ − F₂| (180°) to F₁ + F₂ (0°). Use +2F₁F₂ cos θ when θ is measured between vector tails.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Two concurrent forces of magnitude 7 N and 11 N act on a pin. Which of the following CANNOT be the magnitude of their resultant?",
              options = listOf("4 N", "10 N", "18 N", "2 N"),
              correctIndex = 3,
              hint = "Compute R_min = |11 − 7| and R_max = 11 + 7.",
              explanation = "The resultant must satisfy |11 − 7| ≤ R ≤ 11 + 7, i.e., 4 N ≤ R ≤ 18 N. Because 2 N is below the minimum (4 N), it is impossible.",
              optionExplanations =
                listOf(
                  "4 N IS possible when the forces act in exact opposite directions (θ = 180°: 11 − 7 = 4 N).",
                  "10 N lies comfortably between 4 N and 18 N, so an obtuse angle between 90° and 180° achieves it.",
                  "18 N IS possible when both forces act in the exact same direction (θ = 0°: 11 + 7 = 18 N).",
                  "2 N falls below R_min = 4 N, so no angle θ can ever yield a 2 N resultant.",
                ),
            ),
            MicroDrill(
              prompt = "Forces of 5 N and 8 N act away from a common point with an angle of 120° between them. Calculate the magnitude of their resultant.",
              options = listOf("7 N", "√129 N", "3 N", "13 N"),
              correctIndex = 0,
              hint = "Use R = √(F₁² + F₂² + 2F₁F₂ cos 120°) with cos 120° = −0.5.",
              explanation = "R = √(5² + 8² + 2(5)(8)(−0.5)) = √(25 + 64 − 40) = √49 = 7 N.",
              optionExplanations =
                listOf(
                  "Correct: 25 + 64 + 80(−0.5) = 89 − 40 = 49, and √49 = 7 N.",
                  "Uses +0.5 (forgetting that cos 120° is negative!), giving √(89 + 40) = √129 N.",
                  "Treats the angle as 180° (8 − 5 = 3 N) instead of 120°.",
                  "Adds magnitudes algebraically (5 + 8 = 13 N), which is only valid at θ = 0°.",
                ),
            ),
          ),
      ),

      // 3/7: Vector Subtraction, Velocity Change & Graphical Laws
      ConceptBlock(
        heading = "Vector Subtraction, Velocity Change & Graphical Laws",
        explanation =
          "Subtracting vector B from vector A simply means ADDING the reversed (negative) vector −B to A: mathematically, A − B = A + (−B). Reverse B's arrowhead by 180° without changing its length, then apply the standard triangle or parallelogram rule. Since reversing B replaces angle θ with (180° − θ) and cos(180° − θ) = −cos θ, the magnitude of the difference is |A − B| = √(A² + B² − 2AB cos θ). Vector subtraction appears constantly in JAMB and WAEC mechanics whenever a question asks for CHANGE IN VELOCITY (Δv = v_final − v_initial), average acceleration (a = Δv / t), or impulse (J = m Δv). For a ball hitting a rigid wall straight on at +u and rebounding backward at −v, Δv = (−v) − (+u) = −(v + u): the magnitude of velocity change is the SUM of speeds, NOT the difference! For graphical scale problems with three or more vectors, draw each vector consecutively tail-to-head at a chosen scale (e.g. 1 cm : 5 N) using a ruler and protractor—this is the Polygon Law of Vectors. The resultant is the single closing arrow drawn from the FIRST tail to the LAST head.",
        keyFormula =
          "\\vec{A} - \\vec{B} = \\vec{A} + (-\\vec{B})   |   |\\vec{A} - \\vec{B}| = \\sqrt{A^2 + B^2 - 2AB\\cos\\theta}   |   \\Delta\\vec{v} = \\vec{v}_f - \\vec{v}_i",
        mechanismWhyHow =
          "When a tennis ball reverses direction on impact, the wall must first brake its velocity down from +u to 0 (change = u), and THEN accelerate it backward from 0 to −v (additional change = v). Hence the total velocity change experienced by the ball is u + v directed away from the wall.",
        keyDistinctions =
          listOf(
            "Vector addition is commutative (A + B = B + A), but vector subtraction is NOT commutative: A − B = −(B − A) (same length, opposite direction).",
            "In a parallelogram with sides A and B drawn from one origin, the LONG diagonal (at acute θ) from the origin is A + B, while the OTHER diagonal joining the tips is A − B (pointing toward A's tip).",
            "Rebound along a straight line: Δv = v_f − v_i adds speeds (u + v); slowing down WITHOUT reversing subtracts speeds (u − v).",
            "Polygon Law closing arrow: start-tail → end-head = RESULTANT (R); end-head → start-tail (continuing the cycle) = EQUILIBRANT (E).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Find change in velocity or impulse when a body bounces elastically off a wall (trapping students who output 0 instead of 2v!).",
            "JAMB Objective: Car moving East at constant speed v turns 90° North — compute magnitude (v√2) and direction (North-West, bearing 315°) of Δv = v_N − v_E.",
            "WAEC Theory: Construct a neat tail-to-head triangle or polygon diagram to state both resultant and equilibrant clearly with arrowheads.",
          ),
        examTip =
          "Before subtracting collinear velocities, ALWAYS declare one direction positive (e.g. 'Take right as +'). Then write v_i and v_f with explicit signs before evaluating v_f − v_i!",
        recap =
          "To find A − B, flip B by 180° and add. Change in velocity is ALWAYS v_final − v_initial as vectors—never subtract speeds blindly on rebounds or turns.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A rubber ball strikes a vertical wall perpendicularly at 15 m/s to the right and rebounds straight back at 15 m/s to the left. What is the magnitude of its change in velocity?",
              options = listOf("0 m/s", "15 m/s", "30 m/s", "15√2 m/s"),
              correctIndex = 2,
              hint = "Take right as positive: v_i = +15 m/s, v_f = −15 m/s. Now compute |v_f − v_i|.",
              explanation = "Δv = v_f − v_i = (−15) − (+15) = −30 m/s. The magnitude of velocity change is 30 m/s directed away from the wall (to the left).",
              optionExplanations =
                listOf(
                  "0 m/s is the change in SPEED (scalar), NOT velocity (vector). Reversing direction requires a huge impulse!",
                  "15 m/s only brings the ball to rest against the wall without accelerating it back outward.",
                  "Correct: stopping (+15 → 0) adds 15 m/s and rebounding (0 → −15) adds another 15 m/s, giving 30 m/s.",
                  "15√2 m/s applies to a 90° turn, not a 180° head-on rebound.",
                ),
            ),
            MicroDrill(
              prompt = "A motorcycle travels due East at 10 m/s and smoothly rounds a corner to travel due North at 10 m/s. Find the magnitude and direction of its change in velocity (Δv = v_f − v_i).",
              options =
                listOf(
                  "0 m/s (no change)",
                  "10√2 m/s North-East",
                  "10√2 m/s North-West",
                  "20 m/s South-West",
                ),
              correctIndex = 2,
              hint = "Flip the initial East vector to get −v_i = 10 m/s West, then add it to v_f = 10 m/s North.",
              explanation = "Δv = v_f + (−v_i) = (10 m/s North) + (10 m/s West). Magnitude = √(10² + 10²) = 10√2 m/s directed halfway between North and West (North-West, 315°).",
              optionExplanations =
                listOf(
                  "Speed stayed constant at 10 m/s, but the direction changed by 90°, so velocity definitely changed.",
                  "North-East is the vector SUM (v_f + v_i), forgetting to reverse v_i before adding.",
                  "Correct: 10 m/s North combined with 10 m/s West points North-West with magnitude 10√2 m/s.",
                  "20 m/s is the scalar sum (10 + 10); perpendicular vectors combine via Pythagoras, not linear addition.",
                ),
            ),
          ),
      ),

      // 4/7: Orthogonal Vector Resolution & Inclined Planes
      ConceptBlock(
        heading = "Orthogonal Vector Resolution & Inclined Planes",
        explanation =
          "Resolution is the exact reverse of vector addition: breaking ONE diagonal vector F into two mutually perpendicular components whose combined effect reproduces F. When angle θ is measured from the HORIZONTAL axis, the right triangle formed has hypotenuse F, adjacent horizontal side F_x = F cos θ, and opposite vertical side F_y = F sin θ. Crucially, if the examiner gives angle φ measured from the VERTICAL axis instead, the adjacent side is vertical (F_y = F cos φ) and the opposite side is horizontal (F_x = F sin φ). This leads straight to one of the most tested applications in WAEC and JAMB: a block of weight W = mg resting on an inclined plane tilted at angle θ to the horizontal. Weight always acts vertically downward toward Earth's centre. By similar right triangles, the angle between the vertical weight vector W and the line PERPENDICULAR (normal) to the slope is also θ. Therefore, resolve W along the slope axis: parallel down-slope component W_∥ = mg sin θ (causes sliding) and perpendicular component into the slope W_⊥ = mg cos θ (balanced by normal reaction N = mg cos θ on an unloaded ramp).",
        keyFormula =
          "F_x = F\\cos\\theta,\\; F_y = F\\sin\\theta   |   \\text{Slope: } W_{\\parallel} = mg\\sin\\theta,\\; W_{\\perp} = mg\\cos\\theta",
        mechanismWhyHow =
          "Why is it easier to PULL a heavy lawnmower or wheelbarrow handle tilted upward at angle θ than to PUSH it downward at the same angle? When pulling upward, the vertical component F sin θ lifts slightly against gravity, lowering the normal reaction to N = mg − F sin θ and shrinking friction (f = μN). When pushing downward, F sin θ presses the wheels harder into the ground (N = mg + F sin θ), increasing friction!",
        keyDistinctions =
          listOf(
            "Universal SOH-CAH-TOA rule: the component TOUCHING (adjacent to) the given angle ALWAYS takes cosine; the component ACROSS (opposite) from it ALWAYS takes sine.",
            "Sanity check for any orthogonal split: F_x² + F_y² MUST equal F², and neither component can ever exceed F (since |cos θ| ≤ 1 and |sin θ| ≤ 1).",
            "Inclined plane sanity check at θ → 0° (flat floor): W_∥ = mg sin 0° = 0 (no sliding!), W_⊥ = mg cos 0° = mg (full weight on floor).",
            "Inclined plane sanity check at θ → 90° (vertical cliff): W_∥ = mg sin 90° = mg (free fall!), W_⊥ = mg cos 90° = 0 (zero wall push).",
            "A component at 90° to a vector is zero: a purely vertical gravitational force has ZERO horizontal component (mg cos 90° = 0).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Deliberately specify the angle 'to the vertical' (e.g. 60 N at 30° to the vertical) and ask for the horizontal component (60 sin 30° = 30 N).",
            "WAEC Objective & Paper 2: Calculate parallel down-slope force mg sin θ and normal reaction mg cos θ for a crate on a 30°, 45°, or 60° incline.",
            "WAEC Theory Essay: Explain with labelled vector diagrams why pulling a garden roller is easier than pushing it along rough horizontal ground.",
          ),
        examTip =
          "For inclined planes remember the rhyme: 'SIN slides down the incline!' (W_parallel = mg sin θ) and verify that at θ = 0° the sliding component vanishes.",
        recap =
          "Adjacent hugs cos; opposite takes sin. On a slope of angle θ, mg sin θ pulls down the plane and mg cos θ presses into the plane.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A guy-wire exerts a tension of 80 N on a pole at an angle of 30° to the VERTICAL. What is the horizontal component of this tension?",
              options = listOf("40√3 N", "40 N", "80 N", "40√2 N"),
              correctIndex = 1,
              hint = "The 30° angle touches the vertical axis, so the horizontal axis is OPPOSITE to 30°.",
              explanation = "Because 30° is measured from the vertical, the horizontal component is opposite: F_x = F sin 30° = 80 × 0.5 = 40 N (equivalently 80 cos 60° = 40 N).",
              optionExplanations =
                listOf(
                  "40√3 N (= 80 cos 30°) is the VERTICAL component hugging the 30° angle, not the horizontal component.",
                  "Correct: F_x = 80 sin 30° = 40 N (since the horizontal axis is opposite the vertical 30° angle).",
                  "80 N is the entire diagonal tension; a single angled component must be smaller than 80 N.",
                  "40√2 N would require an angle of 45° (sin 45° = √2 / 2), not 30°.",
                ),
            ),
            MicroDrill(
              prompt = "Why is it physically easier to pull a heavy suitcase with its handle angled upward at θ than to push it with the same force magnitude angled downward at θ on a rough floor?",
              options =
                listOf(
                  "Pulling doubles the horizontal component F cos θ",
                  "Pulling lowers the normal reaction N = mg − F sin θ, reducing frictional resistance",
                  "Pulling reduces the actual mass and gravitational weight mg of the suitcase",
                  "Pushing reverses the coefficient of friction μ to a negative value",
                ),
              correctIndex = 1,
              hint = "Compare the vertical equilibrium equation when F_y points upward vs downward.",
              explanation = "Both give the same forward pull F cos θ, but pulling's upward F sin θ relieves floor contact force (N = mg − F sin θ), reducing friction f = μN.",
              optionExplanations =
                listOf(
                  "The horizontal component magnitude is F cos θ in both pushing and pulling at the same angle θ.",
                  "Correct: upward F sin θ cuts normal reaction N, which directly lowers limiting friction f = μN.",
                  "Neither mass m nor true weight mg changes because you tilt the handle.",
                  "The coefficient of friction μ depends on surface materials and is always positive.",
                ),
            ),
          ),
      ),

      // 5/7: Multi-Vector Component Summation & Bearings
      ConceptBlock(
        heading = "Multi-Vector Component Summation & Bearings",
        explanation =
          "When three, four, or five coplanar forces pull on a joint simultaneously, the parallelogram formula becomes cumbersome and graphical drawings lose accuracy. The exact analytical method—component summation—solves ANY number of vectors in four disciplined steps. Step 1 (Axes & Signs): Assign horizontal East as +x (West as −x) and vertical North as +y (South as −y). Step 2 (Resolve every vector): Convert compass bearings (measured clockwise from North) into x and y components cleanly: for a three-figure bearing β, F_x = F sin β and F_y = F cos β! Alternatively, locate each arrow's quadrant and use its acute angle to the nearest axis with manual + or − signs. Step 3 (Algebraic sum): Sum all x-components separately to get ΣF_x, and all y-components separately to get ΣF_y. Step 4 (Recombine & find quadrant): Compute magnitude R = √((ΣF_x)² + (ΣF_y)²) and acute reference angle α = tan⁻¹(|ΣF_y / ΣF_x|) from the x-axis. Then assign the TRUE quadrant from the signs of (ΣF_x, ΣF_y): Q1 (+, +) → NE (bearing 90° − α); Q2 (−, +) → NW (bearing 270° + α); Q3 (−, −) → SW (bearing 270° − α); Q4 (+, −) → SE (bearing 90° + α).",
        keyFormula =
          "\\Sigma F_x = \\sum F_i\\cos\\theta_i   |   \\Sigma F_y = \\sum F_i\\sin\\theta_i   |   R = \\sqrt{(\\Sigma F_x)^2 + (\\Sigma F_y)^2}   |   \\alpha = \\tan^{-1}\\!\\left|\\frac{\\Sigma F_y}{\\Sigma F_x}\\right|",
        mechanismWhyHow =
          "Component summation works because vector addition is both associative and commutative, and orthogonal axes are completely independent: a force pulling North can never add to or cancel a force pulling East. Collapsing ten diagonal arrows into just two perpendicular totals (ΣF_x, ΣF_y) turns any messy network into a single right triangle.",
        keyDistinctions =
          listOf(
            "Standard maths angle θ is measured counter-clockwise from +x (East): x = F cos θ, y = F sin θ. Compass bearing β is measured CLOCKWISE from +y (North): x = F sin β, y = F cos β!",
            "Always drop minus signs when computing the acute reference angle α = tan⁻¹(|ΣF_y / ΣF_x|), THEN place α in the correct quadrant by sketching the signs of ΣF_x and ΣF_y.",
            "NEVER leave a WAEC answer as 'tan⁻¹(−1) = −45°' without stating the quadrant (e.g. 45° South of East = bearing 135°, or 45° North of West = bearing 315°).",
            "A closed-loop journey where Σx = 0 and Σy = 0 means zero resultant displacement (R = 0), while total distance is the positive sum of every leg.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Four cardinal forces (N, S, E, W) acting at a point — cancel opposite pairs first (E − W, N − S), then apply a Pythagorean triple!",
            "WAEC Paper 2 Theory: Present a neat 3-column component table (Force | x-component | y-component) for 3–5 angled forces and state R plus its exact bearing to 1 decimal place.",
            "WAEC Objective: Identify the bearing of a resultant when both ΣF_x and ΣF_y are negative (Quadrant 3: between 180° and 270°).",
          ),
        examTip =
          "Always sketch a tiny cross (+) showing the signs of ΣF_x and ΣF_y before writing your compass direction or bearing—that two-second sketch prevents 90° and 180° quadrant errors!",
        recap =
          "Build ΣF_x and ΣF_y with strict +/− signs, apply Pythagoras for R, find acute α, and read the quadrant from the sketch.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Four coplanar forces act on a ring: 20 N due East, 8 N due West, 14 N due North, and 9 N due South. What is the magnitude of the resultant force?",
              options = listOf("17 N", "13 N", "51 N", "7 N"),
              correctIndex = 1,
              hint = "Cancel opposite pairs first: ΣF_x = 20 − 8, ΣF_y = 14 − 9.",
              explanation = "Net East component ΣF_x = 20 − 8 = 12 N. Net North component ΣF_y = 14 − 9 = 5 N. Resultant R = √(12² + 5²) = √(144 + 25) = √169 = 13 N.",
              optionExplanations =
                listOf(
                  "17 N adds the two perpendicular components linearly (12 + 5 = 17 N) instead of applying Pythagoras.",
                  "Correct: (12, 5, 13) is a classic Pythagorean triple giving R = 13 N in the North-East quadrant.",
                  "51 N sums all four magnitudes (20 + 8 + 14 + 9) ignoring all opposing directions.",
                  "7 N subtracts perpendicular components (12 − 5 = 7 N), which is invalid for 90° vectors.",
                ),
            ),
            MicroDrill(
              prompt = "After resolving a set of forces, a student obtains ΣF_x = −6.0 N (West) and ΣF_y = −6.0 N (South). What is the three-figure compass bearing of the resultant?",
              options = listOf("045°", "135°", "225°", "315°"),
              correctIndex = 2,
              hint = "Both x and y are negative → South-West (Quadrant 3), halfway between 180° (South) and 270° (West).",
              explanation = "Acute angle α = tan⁻¹(6/6) = 45°. Since the resultant points West (−x) and South (−y), it lies in Quadrant 3 (South-West): bearing = 180° + 45° = 225°.",
              optionExplanations =
                listOf(
                  "045° is North-East (+x, +y)—what happens if you ignore both minus signs because (−6)/(−6) = +1!",
                  "135° is South-East (+x, −y), which has a positive East component.",
                  "Correct: equal West and South components yield exact South-West = 225°.",
                  "315° is North-West (−x, +y), which has a positive North component.",
                ),
            ),
          ),
      ),

      // 6/7: Relative Velocity, River Crossing & Crosswinds
      ConceptBlock(
        heading = "Relative Velocity, River Crossing & Crosswinds",
        explanation =
          "Motion is always judged relative to a reference frame. The velocity of body A relative to body B is the vector difference v_AB = v_A − v_B = v_A + (−v_B): mathematically, we apply −v_B to both objects to bring observer B to rest. For straight-line (collinear) motion: if two cars drive in the SAME direction, v_rel = |v_A − v_B| (overtaking appears slow); if driving in OPPOSITE directions, v_rel = v_A + v_B (approaching/separating appears fast). In two dimensions, relative velocity governs three classic JAMB/WAEC scenarios: (1) Rain & moving observer — vertical rain (v_r down) seen by a runner moving forward (v_m) has relative velocity v_rain,man = v_r − v_m, slanting backward toward the runner's face, so the umbrella must tilt FORWARD at tan θ = v_m / v_r from the vertical. (2) River-crossing (boat speed v_b in still water, downstream current v_c, width d) — to cross in the SHORTEST TIME, steer straight perpendicular to the bank: t_min = d / v_b, actual ground speed = √(v_b² + v_c²), and downstream drift = v_c · t_min. To follow the SHORTEST PATH (straight across, zero drift), steer UPSTREAM at angle θ to the perpendicular where sin θ = v_c / v_b (possible ONLY if v_b > v_c!); the crossing speed shrinks to v_⊥ = √(v_b² − v_c²), so crossing takes longer: t = d / √(v_b² − v_c²). (3) Aircraft in crosswind — true ground velocity = aircraft airspeed vector + wind velocity vector (v_g = v_air + v_wind).",
        keyFormula =
          "\\vec{v}_{AB} = \\vec{v}_A - \\vec{v}_B   |   t_{\\min} = \\frac{d}{v_b}   |   \\text{Straight across: } \\sin\\theta = \\frac{v_c}{v_b},\\; t = \\frac{d}{\\sqrt{v_b^2 - v_c^2}}",
        mechanismWhyHow =
          "Students are often surprised that downstream current NEVER changes shortest crossing time t_min = d / v_b! Why? Because the current acts purely parallel to the riverbanks (zero component across the width d). Steering upstream cancels drift, but sacrifices part of v_b against the river, dropping the across-river component from v_b to v_b cos θ = √(v_b² − v_c²).",
        keyDistinctions =
          listOf(
            "Order matters strictly: v_AB = v_A − v_B (A as seen by B) is the exact opposite of v_BA = v_B − v_A (B as seen by A).",
            "River crossing adds boat + current (v_ground = v_boat + v_current) because the water carries the boat. Comparing two independent cars subtracts (v_AB = v_A − v_B)!",
            "Shortest TIME → head perpendicular (90° to bank); boat drifts downstream. Shortest PATH → head upstream at sin θ = v_c / v_b; zero drift, LONGER time.",
            "If current v_c ≥ boat speed v_b, sin θ = v_c / v_b ≥ 1 has NO valid angle (< 90°): the boat CANNOT reach the point directly opposite!",
            "Umbrella tilt angle θ from VERTICAL satisfies tan θ = v_person / v_rain (check: if person stands still v_person = 0, θ = 0° straight up!).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Two trains/cars on parallel tracks (same direction vs opposite direction) — calculate relative speed or overtaking time t = (L₁ + L₂) / v_rel.",
            "JAMB/WAEC Objective: Compute shortest time vs straight-across time and upstream heading angle sin θ = v_c / v_b using triples like (3, 4, 5) or (6, 8, 10).",
            "WAEC Paper 2: Draw a labelled velocity triangle for an aeroplane flying due North in a crosswind from the West, determining heading bearing and ground speed.",
          ),
        examTip =
          "Watch the word 'FROM' in wind bearings! A 'wind blowing FROM the West' (westerly wind) pushes the aircraft TOWARD the East (+x)!",
        recap =
          "Independent observer: v_AB = v_A − v_B. Carried in river/wind: v_ground = v_craft + v_medium. Shortest time ≠ shortest path.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A swimmer whose speed in still water is 2.0 m/s wants to cross straight perpendicular to the banks of a river flowing at 1.0 m/s East (zero drift). At what angle upstream of North must she swim?",
              options =
                listOf(
                  "0° (straight North)",
                  "30° West of North",
                  "60° West of North",
                  "30° East of North",
                ),
              correctIndex = 1,
              hint = "Cancel the East current with the swimmer's West component: v_b sin θ = v_c.",
              explanation = "For zero drift, sin θ = v_c / v_b = 1.0 / 2.0 = 0.5 ⇒ θ = 30° upstream (West of North) so her West component (1.0 m/s) cancels the East current.",
              optionExplanations =
                listOf(
                  "Heading 0° straight North achieves shortest TIME, not shortest path—the current will sweep her downstream (East).",
                  "Correct: 2.0 sin 30° = 1.0 m/s West cancels the 1.0 m/s East current, sending her straight North.",
                  "60° uses cos θ = 0.5 instead of sin θ = 0.5; her West component (√3 ≈ 1.73 m/s) would over-correct upstream.",
                  "Swimming East of North adds to the East current, carrying her even farther downstream!",
                ),
            ),
            MicroDrill(
              prompt = "Rain falls vertically downward at 8.0 m/s relative to the ground. A cyclist rides horizontally forward at 8.0 m/s. At what angle to the vertical must the cyclist tilt a shield to block the rain?",
              options =
                listOf(
                  "0° (straight vertically upward)",
                  "30° forward from the vertical",
                  "45° forward from the vertical",
                  "45° backward from the vertical",
                ),
              correctIndex = 2,
              hint = "Use tan θ = v_cyclist / v_rain and check which direction the rain strikes relative to the moving cyclist.",
              explanation = "v_rain,cyclist = v_rain + (−v_cyclist) combines 8.0 m/s down with 8.0 m/s backward. tan θ = 8.0 / 8.0 = 1 ⇒ θ = 45°, striking from the front so the shield tilts 45° forward.",
              optionExplanations =
                listOf(
                  "0° only shields a stationary person (v_cyclist = 0).",
                  "30° gives tan 30° ≈ 0.577, whereas v_cyclist / v_rain = 1.0.",
                  "Correct: equal vertical rain and horizontal riding speeds give θ = tan⁻¹(1) = 45° tilted into the direction of motion.",
                  "Tilting backward opens your face straight into the incoming rain!",
                ),
            ),
          ),
      ),

      // 7/7: Equilibrant, Lami's Theorem & Force-Board Practical
      ConceptBlock(
        heading = "Equilibrant, Lami's Theorem & Force-Board Practical",
        explanation =
          "A particle acted on by coplanar concurrent forces (lines of action meeting at one single point) is in translational equilibrium when the vector sum of all forces is ZERO: ΣF_x = 0 and ΣF_y = 0. If two or more forces have a non-zero resultant R, equilibrium is restored by applying the EQUILIBRANT E — a single force equal in magnitude to R (|E| = |R|), acting along the same line, but opposite in direction (180° reversed: E = −R). When EXACTLY THREE concurrent non-collinear forces P, Q, and R hold a ring or knot in equilibrium, they form a closed Triangle of Forces taken in order, which immediately yields Lami's Theorem: P / sin α = Q / sin β = R / sin γ, where α is the angle between Q and R (opposite P), β is opposite Q, and γ is opposite R (with α + β + γ = 360°). A famous exam case is a weight W hanging from two symmetrical cords each inclined at angle θ to the horizontal: vertical equilibrium gives 2T sin θ = W ⇒ T = W / (2 sin θ). As θ approaches 0° (trying to pull the wire flat), sin θ → 0 so tension T → ∞ — a clothesline carrying weight can NEVER be pulled completely horizontal! In WAEC Paper 3 practicals, students verify the parallelogram law on a vertical force board using two frictionless pulleys, slotted masses (P, Q, and central weight W acting as equilibrant), drawing paper, and a plane mirror strip to trace string lines free of parallax.",
        keyFormula =
          "\\vec{E} = -\\vec{R}   |   \\frac{P}{\\sin\\alpha} = \\frac{Q}{\\sin\\beta} = \\frac{R}{\\sin\\gamma}   |   \\text{Symmetric cords: } T = \\frac{W}{2\\sin\\theta}",
        mechanismWhyHow =
          "Lami's theorem is simply the Sine Rule applied to the closed Triangle of Forces! When three balancing forces are drawn tail-to-head, the interior triangle angle opposite side P is (180° − α). Because sin(180° − α) = sin α identically for all angles, P / sin(180° − α) simplifies straight to P / sin α.",
        keyDistinctions =
          listOf(
            "Resultant R replaces the forces (produces net acceleration if unopposed); Equilibrant E cancels them (produces equilibrium, R + E = 0).",
            "In Lami's theorem, use the EXTERIOR angle BETWEEN the other two tail-to-tail forces (their sum MUST equal 360°), and ONLY apply when exactly THREE coplanar concurrent forces are in equilibrium.",
            "In asymmetric hanging cables supporting weight W, the STEEPER cable (larger angle to horizontal) ALWAYS carries the GREATER tension!",
            "Wait — in the WAEC Force-Board practical, the central hanging weight W is equal in magnitude and opposite in direction to the resultant R of P and Q (so W IS the experimental equilibrant).",
            "Standard WAEC Paper 3 precautions: (1) Tap the board gently / oil pulleys so friction is minimized; (2) Use a plane mirror strip to eliminate parallax when marking string positions; (3) Ensure hanging weights and strings clear the board/bench freely; (4) Choose a large scale covering >50% of the sheet.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given resultant R at bearing β, state the equilibrant bearing (β ± 180°).",
            "JAMB/WAEC Objective: Symmetrical wire/string tension T = W / (2 sin θ) — notice at θ = 30°, sin 30° = 0.5, so T = W (NOT W/2!).",
            "WAEC Paper 2 Theory: Find two unknown tensions T₁ and T₂ supporting a hanging traffic light/lamp using Lami's theorem or ΣF_x = 0, ΣF_y = 0.",
            "WAEC Paper 3 Practical: State two precautions taken during the force-board verification of the parallelogram law of forces.",
          ),
        examTip =
          "For symmetric hanging cords at 30° to the horizontal, T = W / (2 sin 30°) = W / 1 = W! Each string bears the ENTIRE weight—only vertical strings (θ = 90°) share half the weight (W/2) each.",
        recap =
          "Equilibrant = −Resultant. Three-force equilibrium satisfies Lami's theorem (P/sin α = Q/sin β = R/sin γ) and ΣF_x = ΣF_y = 0.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A 60 N picture frame hangs in equilibrium from a nail by two identical symmetrical cords, each inclined at 30° to the HORIZONTAL. What is the tension T in each cord?",
              options = listOf("30 N", "30√3 N", "60 N", "120 N"),
              correctIndex = 2,
              hint = "Balance vertical forces: upward T sin 30° + T sin 30° = 60 N.",
              explanation = "2T sin 30° = 60 N ⇒ 2T(0.5) = 60 N ⇒ T = 60 N in each cord! (Check by Lami: angle between the two cords is 120°, so T / sin 120° = 60 / sin 120° ⇒ T = 60 N.)",
              optionExplanations =
                listOf(
                  "30 N (= W/2) applies ONLY when both cords hang straight vertically (θ = 90°, sin 90° = 1).",
                  "30√3 N is the horizontal component T cos 30° inside each cord, not the total cord tension.",
                  "Correct: sin 30° = 0.5, so two cords each supply 0.5T vertically; together 2(0.5T) = T = 60 N.",
                  "120 N forgets there are TWO cords sharing the upward support (computing T sin 30° = 60 N).",
                ),
            ),
          ),
      ),
    )
}
