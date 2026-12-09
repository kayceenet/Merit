package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 01, Topic 3:
 * Types of Motion, Rectilinear Kinematics, Motion Graphs (s-t, v-t, a-t),
 * SUVAT Equations, Braking & Multi-Stage Motion, Free Fall under Gravity,
 * Horizontal & Oblique Projectiles, and Paper 3 Determination of g.
 *
 * Syllabus basis: JAMB UTME Physics Section 3 & WAEC WASSCE Physics Section I / Paper 3.
 */
object PhysicsTopic03Kinematics {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_03_kinematics",
      moduleId = "phys_mod_1",
      subjectId = "physics",
      title = "Motion Graphs, SUVAT Equations & Projectiles",
      durationMinutes = 42,
      syllabusTag = "JAMB Sec. 3 • WAEC Sec. I Kinematics & Projectiles",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 3 (Motion, Equations of Motion & Projectiles)",
          waecSection = "WAEC WASSCE Physics Sec. I (Rectilinear Acceleration, Free Fall & Projectiles)",
          jambObjectives =
            listOf(
              "Classify types of motion (random, translational, rotational, oscillatory, relative) and identify contact vs field causes of motion.",
              "Interpret and sketch displacement-time, velocity-time, and acceleration-time graphs, linking slope and area to kinematic quantities.",
              "Derive and apply the four equations of uniformly accelerated rectilinear motion (SUVAT), including distance in the n-th second.",
              "Solve stopping-distance, two-body pursuit, and vertical free-fall problems under uniform gravitational acceleration g.",
              "Resolve horizontal and oblique projectile motions to compute time of flight, maximum height, range, peak speed, and complementary angles.",
            ),
          waecObjectives =
            listOf(
              "Distinguish speed from velocity, uniform from non-uniform acceleration, and deceleration from negative velocity.",
              "Compute total distance and average speed from multi-stage trapezium velocity-time graphs.",
              "Derive v = u + at, s = ut + ½at², and v² = u² + 2as graphically from a velocity-time trapezium.",
              "Apply signed equations of motion to bodies dropped or thrown vertically upward (including from elevated heights).",
              "Determine acceleration due to gravity g experimentally via free-fall timing (h vs t²) or ticker-tape timer strip analysis.",
            ),
          overlapSummary =
            "Both JAMB and WAEC extensively test v-t graph slopes/areas, all four SUVAT equations, free fall (g = 9.8 or 10 m/s²), horizontal cliff projection, and oblique projectile formulas (T, H, R, 45° max range, complementary angles).",
          jambSpecificFocus =
            "High-speed numerical shortcuts: equal-distance harmonic average speed, n-th second distance, quadratic braking scaling (s ∝ u²), peak acceleration = g (not 0), peak speed = u cos θ, and R_max = 4H.",
          waecSpecificFocus =
            "Full Paper 2 graphical derivations of SUVAT equations, neat labelled 3-stage trapezium sketches showing acceleration/cruise/retardation, signed vertical throws from cliffs, and projectile impact velocity (magnitude + angle).",
          waecPracticalFocus =
            "Paper 3 uses ticker-tape timers (50 Hz → 1 tick = 0.02 s) and free-fall drop experiments (plot h against t²; slope S = ½g ⇒ g = 2S) with tabulated 3 s.f. values, vertical release precautions, and repeated timing to cut human reaction error.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Section 3: Motion & Projectiles",
              "Official WAEC WASSCE Physics Syllabus — Section I (Kinematics & Projectiles) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "SI unit conversions, especially km/h ↔ m/s (divide by 3.6) and ticker-tape intervals (Topic 1)",
          "Orthogonal vector resolution: u_x = u cos θ and u_y = u sin θ (Topic 2)",
          "Solving linear and quadratic equations and computing triangle/trapezium areas",
        ),
      dependencySummary =
        "Kinematics describes HOW objects move before Newton's Laws (Topic 4) explain WHY forces change motion. Projectile motion directly combines Topic 2 resolution with Topic 3 free fall, and sets up circular motion, SHM, and work-energy theorems.",
      learningOutcomes =
        listOf(
          "Classify everyday and microscopic systems into random, translational, rotational, oscillatory, or combined motion.",
          "Compute true average speed (total distance ÷ total time), including equal-distance harmonic mean traps.",
          "Extract velocity, acceleration, displacement, distance, and velocity change from s-t, v-t, and a-t graphs.",
          "Derive and select the exact SUVAT equation by spotting the omitted variable, and calculate distance during the n-th second.",
          "Calculate total stopping distance (reaction + braking), apply quadratic speed scaling (s ∝ u²), and solve two-body overtaking problems.",
          "Apply strict sign conventions to free fall, vertical throws from ground or cliffs, and distinguish v = 0 at peak from a = −g.",
          "Compute time of flight, peak height, range, peak speed, impact speed, and complementary angles for horizontal and oblique projectiles.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Translational (Rectilinear) Motion",
            definition = "Motion in which every point of a rigid body shifts simultaneously through the same displacement along parallel paths (straight line if rectilinear).",
            simpleMeaning = "Whole object sliding or travelling from A to B without spinning.",
            examUsage = "Distinguish from rotational (spinning fan) and combined motion (a rolling car wheel translates AND rotates!).",
          ),
          VocabularyEntry(
            term = "Average Speed vs Average Velocity",
            definition = "Average speed = total path distance ÷ total time (scalar); average velocity = net displacement ÷ total time (vector).",
            simpleMeaning = "For a round trip returning home, average speed > 0, but average velocity = 0!",
            examUsage = "Never average two speeds as (v₁ + v₂)/2 unless the TIME intervals are equal.",
          ),
          VocabularyEntry(
            term = "Uniform Acceleration (a)",
            definition = "Constant rate of change of velocity with time: velocity increases (or decreases) by equal amounts in equal successive time intervals.",
            simpleMeaning = "Steady speed-up per second (e.g. +3 m/s every single second → 3 m/s²).",
            examUsage = "SUVAT equations ONLY hold when acceleration is constant along a straight line.",
          ),
          VocabularyEntry(
            term = "Retardation (Deceleration)",
            definition = "Negative acceleration directed opposite to a body's velocity, causing its speed to decrease.",
            simpleMeaning = "Braking rate—state as a POSITIVE number when asked for 'deceleration' (e.g. a = −4 m/s² ⇒ deceleration = 4 m/s²).",
            examUsage = "Writing 'deceleration = −4 m/s²' creates a double negative that can cost an A1 mark.",
          ),
          VocabularyEntry(
            term = "Stopping Distance",
            definition = "Total distance travelled by a vehicle from the instant a hazard is noticed until it comes to complete rest: thinking distance (u·t_r) + braking distance (u²/2a).",
            simpleMeaning = "Distance covered while your brain reacts + distance covered while brakes grip.",
            examUsage = "Thinking distance grows linearly with u; braking distance grows with u² (4× when speed doubles!).",
          ),
          VocabularyEntry(
            term = "Free Fall",
            definition = "Motion of a body under the sole influence of gravity, with air resistance and buoyancy completely neglected.",
            simpleMeaning = "Falling in a vacuum where a feather and a hammer hit the floor together at g ≈ 9.8 m/s².",
            examUsage = "Even an object thrown straight UPWARD is in free fall once it leaves your hand (a = −g throughout!).",
          ),
          VocabularyEntry(
            term = "Projectile & Trajectory",
            definition = "A body launched into space near Earth's surface moving thereafter solely under gravity along a curved path called its trajectory (a parabola in vacuum).",
            simpleMeaning = "Anything thrown, kicked, or fired coasting through gravity with constant sideways speed.",
            examUsage = "Horizontal acceleration a_x = 0; vertical acceleration a_y = −g.",
          ),
          VocabularyEntry(
            term = "Range (R) & Time of Flight (T)",
            definition = "Time of flight T is the total time elapsed from launch until landing; horizontal range R is the total horizontal displacement covered during T.",
            simpleMeaning = "T = how long it stays airborne; R = how far sideways it lands.",
            examUsage = "On level ground, R peaks at θ = 45° (R_max = u²/g), and complementary angles (θ and 90° − θ) share identical R.",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic03KinematicsPractice.workedExamples,
      scenarios = PhysicsTopic03KinematicsPractice.scenarios,
      labType = PracticalLabType.PROJECTILE_KINEMATICS,
      labBrief =
        "Explore all three interactive benches below: aim projectiles and toggle the complementary angle (90° − θ) overlay, adjust a 3-stage Velocity-Time trapezium graph, or test simultaneous free fall vs horizontal cliff launch!",
      exercises = PhysicsTopic03KinematicsPractice.exercises,
      misconceptions = PhysicsTopic03KinematicsPractice.misconceptions,
      guidedPractice = PhysicsTopic03KinematicsPractice.guidedPractice,
      masteryProject = PhysicsTopic03KinematicsPractice.masteryProject,
      cheatSheet = PhysicsTopic03KinematicsPractice.cheatSheet,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // 1/7: Types of Motion & Core Kinematic Quantities
      ConceptBlock(
        heading = "Types of Motion & Core Kinematic Quantities",
        explanation =
          "Kinematics is the branch of mechanics that describes motion in terms of position, time, velocity, and acceleration without yet asking about mass or forces. Official JAMB and WAEC syllabuses classify motion into four core categories: (1) Random (irregular/disordered) motion — unpredictable zigzag paths with no fixed direction, e.g. Brownian motion of smoke particles in air or pollen grains in water; (2) Translational (linear/rectilinear) motion — an entire body shifts from one place to another along a straight or curved path, e.g. a car driving straight down the Lagos–Ibadan Expressway; (3) Rotational (circular) motion — points move in concentric circles about a fixed axis, e.g. ceiling fan blades or Earth spinning on its axis; (4) Oscillatory (vibratory) motion — repeated to-and-fro motion about a fixed equilibrium position, e.g. a simple pendulum bob, vibrating guitar string, or car shock absorber. Motion is caused by forces, divided into contact forces (push, pull, friction, tension, reaction) and non-contact field forces (gravitational, electric, magnetic). Quantitatively, speed = distance / time (scalar), velocity = displacement / time (vector), and acceleration a = (v − u) / t (vector, SI unit m·s⁻²).",
        keyFormula =
          "v_{\\text{avg}} = \\frac{\\text{Total Distance}}{\\text{Total Time}}   |   \\text{Equal distances: } v_{\\text{avg}} = \\frac{2 v_1 v_2}{v_1 + v_2}   |   a = \\frac{v - u}{t}",
        mechanismWhyHow =
          "Why is the average speed for driving 60 km at 40 km/h and returning 60 km at 60 km/h NOT 50 km/h? Because you spend MORE TIME driving at the slower speed (60/40 = 1.5 h) than at the faster speed (60/60 = 1.0 h)! Total distance = 120 km and total time = 2.5 h, giving 120 / 2.5 = 48 km/h. Time always weights the slower leg more heavily.",
        keyDistinctions =
          listOf(
            "Combined motion: a rolling bicycle/car wheel executes BOTH translational motion (moving down the road) AND rotational motion (spinning about its axle).",
            "Equal-TIME split: average speed = arithmetic mean (v₁ + v₂)/2. Equal-DISTANCE split: average speed = harmonic mean 2v₁v₂ / (v₁ + v₂) — always strictly LESS than (v₁ + v₂)/2 when v₁ ≠ v₂!",
            "Uniform velocity requires BOTH constant speed AND unchanged straight-line direction. A satellite in circular orbit at steady speed is ACCELERATING because its direction turns continuously.",
            "Instantaneous speed is what a car's speedometer reads at one exact moment (lim Δs/Δt as Δt → 0); average speed smooths over the entire trip.",
            "Negative acceleration does NOT always mean slowing down: if a car already moves in the −x direction (v < 0) and a < 0, it SPEEDS UP backward!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Match a real system (rolling tyre, smoke particle, prongs of a tuning fork, screw entering wood) to its exact motion type.",
            "JAMB Objective: Classic two-leg equal-distance journey asking for average speed (planting (v₁+v₂)/2 as decoy A!).",
            "WAEC Paper 2 Theory: Define uniform acceleration and distinguish clearly between average speed and average velocity for a round trip.",
          ),
        examTip =
          "Whenever a journey gives two speeds over equal distances WITHOUT giving the distance, plug in the harmonic mean 2v₁v₂/(v₁+v₂) OR pick a convenient distance (like the LCM of v₁ and v₂) to double-check in 10 seconds!",
        recap =
          "4 motion types: Random, Translational, Rotational, Oscillatory (rolling = combined). Always compute average speed as Total Distance ÷ Total Time.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which of the following executes BOTH rotational and translational motion simultaneously?",
              options =
                listOf(
                  "The blades of a stationary ceiling fan",
                  "Smoke particles observed under a microscope",
                  "A car tyre rolling without slipping along a straight road",
                  "A simple pendulum swinging through a small arc",
                ),
              correctIndex = 2,
              hint = "Look for an object that spins about its own axis while its centre moves forward through space.",
              explanation = "A rolling tyre rotates about its axle while its axle translates forward along the highway—a classic combined motion.",
              optionExplanations =
                listOf(
                  "A stationary ceiling fan's blades execute pure rotational motion (their hub does not translate).",
                  "Smoke particles perform random (Brownian) motion due to uneven air-molecule collisions.",
                  "Correct: rolling combines rotation around the axle with linear translation down the road.",
                  "A swinging pendulum executes oscillatory (to-and-fro periodic) motion about its lowest point.",
                ),
            ),
            MicroDrill(
              prompt = "A commuter bus drives from town A to town B at a steady 40 km/h and returns along the same route at a steady 60 km/h. What is its average speed for the entire round trip?",
              options = listOf("0 km/h", "48 km/h", "50 km/h", "52 km/h"),
              correctIndex = 1,
              hint = "The distances are equal (not the times!). Use v_avg = 2v₁v₂ / (v₁ + v₂).",
              explanation = "v_avg = 2(40)(60) / (40 + 60) = 4800 / 100 = 48 km/h. (Check with d = 120 km: t₁ = 3 h, t₂ = 2 h, total = 240/5 = 48 km/h.)",
              optionExplanations =
                listOf(
                  "0 km/h is the average VELOCITY (net displacement = 0), NOT the average speed!",
                  "Correct: the bus spends more time at 40 km/h, pulling the true average below 50 km/h to 48 km/h.",
                  "50 km/h is the simple arithmetic mean (40 + 60)/2, valid ONLY if equal TIMES were spent at each speed.",
                  "52 km/h incorrectly weights the faster leg more heavily than the slower leg.",
                ),
            ),
          ),
      ),

      // 2/7: Displacement-Time & Velocity-Time Motion Graphs
      ConceptBlock(
        heading = "Displacement-Time & Velocity-Time Motion Graphs",
        explanation =
          "Motion graphs let physicists inspect an entire multi-stage journey at a single glance. Three graph pairs govern every JAMB and WAEC exam: (1) Displacement-time (s–t) graph — the GRADIENT (slope = Δs/Δt) equals VELOCITY. A horizontal flat line means the body is AT REST (v = 0). A straight upward-sloping line means constant positive velocity; a straight downward-sloping line means constant velocity returning toward the origin. A curve bending upward (gradient growing steeper) indicates ACCELERATION; a curve flattening out indicates DECELERATION. Area under an s–t graph has NO physical meaning in kinematics. (2) Velocity-time (v–t) graph — the GRADIENT (slope = Δv/Δt) equals ACCELERATION, and the AREA enclosed between the graph and the time axis equals DISPLACEMENT (total distance adds positive magnitudes of areas above and below the axis). A horizontal line above zero means UNIFORM VELOCITY (NOT at rest—the object is cruising!). A straight line rising from the origin represents uniform acceleration from rest. (3) Acceleration-time (a–t) graph — the AREA enclosed under the curve equals CHANGE IN VELOCITY (Δv = v − u).",
        keyFormula =
          "\\text{Trapezium Area: } s = \\frac{1}{2}(t_{\\text{cruise}} + t_{\\text{total}})\\,v_{\\max}   |   \\text{Slope}_{s\\text{-}t} = v   |   \\text{Slope}_{v\\text{-}t} = a",
        mechanismWhyHow =
          "Check the units whenever you forget whether to differentiate (slope) or integrate (area)! On a v–t graph, slope divides vertical by horizontal: (m/s) ÷ s = m/s² (acceleration!). Area multiplies vertical by horizontal: (m/s) × s = m (displacement!). On an a–t graph, area gives (m/s²) × s = m/s (change in velocity!).",
        keyDistinctions =
          listOf(
            "Horizontal line on s–t graph = AT REST (v = 0). Horizontal line on v–t graph (at v ≠ 0) = CONSTANT VELOCITY (a = 0, moving steadily!).",
            "On a v–t graph crossing below the time axis (v < 0), the body has REVERSED direction! Net displacement = Area_above − Area_below; Total distance = Area_above + Area_below.",
            "For a classic 3-stage trapezium (accelerate t₁, cruise t₂, brake t₃) to peak v_max: total base = t₁ + t₂ + t₃, top parallel side = t₂, height = v_max.",
            "Steeper straight line on a v–t graph = greater magnitude of acceleration (if rising) or greater deceleration (if falling).",
            "A sharp corner pointing downward on a v–t graph at v = 0 occurs when an object pauses instantaneously and reverses, e.g. a ball bouncing!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Identify what the slope or area of an s–t, v–t, or a–t graph represents (often including distractors like 'impulse' or 'momentum'—watch axis labels!).",
            "WAEC Paper 2 Theory: Sketch a labelled v–t trapezium from a word problem, then compute (i) acceleration, (ii) retardation, (iii) total distance, and (iv) average speed.",
            "JAMB/WAEC Objective: Given a v–t graph with one triangle above zero and one below zero, contrast net displacement against total distance.",
          ),
        examTip =
          "ALWAYS read the vertical axis label first! A flat line at y = 10 means 'stopped 10 m away' on an s–t graph, 'cruising at 10 m/s' on a v–t graph, and 'accelerating at 10 m/s²' on an a–t graph!",
        recap =
          "s–t slope = v. v–t slope = a, v–t area = displacement (trapezium = ½(top + bottom)×height). a–t area = Δv.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A body starts from rest, accelerates uniformly to 20 m/s in 4 s, maintains 20 m/s for 6 s, and decelerates uniformly to rest in 5 s. Using the v–t trapezium, what is the total distance travelled?",
              options = listOf("150 m", "210 m", "300 m", "180 m"),
              correctIndex = 1,
              hint = "Trapezium parallel sides are t_cruise = 6 s and t_total = 4 + 6 + 5 = 15 s, with height v_max = 20 m/s.",
              explanation = "Area = ½(a + b)h = ½(6 + 15) × 20 = 21 × 10 = 210 m. (Check by pieces: ½(4)(20) + (6)(20) + ½(5)(20) = 40 + 120 + 50 = 210 m.)",
              optionExplanations =
                listOf(
                  "150 m uses ½ × 15 × 20 (treating the entire journey as a triangle and ignoring the 6 s cruise!).",
                  "Correct: triangle 1 (40 m) + rectangle (120 m) + triangle 2 (50 m) = 210 m.",
                  "300 m multiplies 15 × 20 as if the body travelled at 20 m/s for the entire 15 s.",
                  "180 m omits part of the acceleration or braking triangle.",
                ),
            ),
            MicroDrill(
              prompt = "On a velocity-time (v–t) graph, what does a straight HORIZONTAL line located at v = +12 m/s represent?",
              options =
                listOf(
                  "The body is stationary at position 12 m",
                  "The body accelerates uniformly at 12 m/s²",
                  "The body moves with constant velocity of 12 m/s (zero acceleration)",
                  "The body moves backward toward the starting point",
                ),
              correctIndex = 2,
              hint = "Check both the y-value (velocity) and the slope (acceleration) of a horizontal line at v = +12 m/s.",
              explanation = "The slope is zero (a = 0), while velocity remains fixed at +12 m/s—so the body covers 12 m every second at constant velocity.",
              optionExplanations =
                listOf(
                  "A stationary body corresponds to a horizontal line on a DISPLACEMENT-time graph, or v = 0 on a v–t graph.",
                  "Constant acceleration of 12 m/s² would be a horizontal line on an ACCELERATION-time graph, not a v–t graph.",
                  "Correct: zero gradient means a = 0, and constant ordinate +12 m/s means uniform forward velocity.",
                  "Moving backward requires a NEGATIVE velocity (line lying below the time axis).",
                ),
            ),
          ),
      ),

      // 3/7: Kinematic Equations of Uniformly Accelerated Motion (SUVAT)
      ConceptBlock(
        heading = "Kinematic Equations of Uniformly Accelerated Motion (SUVAT)",
        explanation =
          "When an object moves along a straight line with CONSTANT acceleration a, we link five variables—s (displacement), u (initial velocity), v (final velocity), a (acceleration), and t (time)—using four foundational equations derived directly from a velocity-time trapezium rising from u to v over time t. (1) From gradient a = (v − u)/t ⇒ v = u + at [omits s]. (2) From trapezium area ⇒ s = ½(u + v)t [omits a]. (3) Substitute v = u + at into (2): s = ½(u + u + at)t ⇒ s = ut + ½at² [omits v]. (4) Eliminate t = (v − u)/a in (2): s = (v + u)(v − u)/(2a) ⇒ v² = u² + 2as [omits t]. A fifth high-yield formula for JAMB calculates the distance travelled specifically DURING the n-th second (between t = n − 1 and t = n): s_n = s(n) − s(n − 1) = u + ½a(2n − 1). When selecting which SUVAT formula to use in an exam, list the three KNOWN variables and the one TARGET variable—the SINGLE omitted letter immediately dictates the exact equation!",
        keyFormula =
          "v = u + at   |   s = \\frac{u+v}{2}t   |   s = ut + \\frac{1}{2}at^2   |   v^2 = u^2 + 2as   |   s_n = u + \\frac{a}{2}(2n - 1)",
        mechanismWhyHow =
          "Every single SUVAT equation breaks down if acceleration varies with time! Why? Because the area under a curved v–t graph is no longer a straight-edged trapezium, so average velocity is no longer ½(u + v). Notice also Galileo's odd-number law: starting from rest (u = 0), distances covered in successive 1-second intervals follow s₁ : s₂ : s₃ : s₄ = 1 : 3 : 5 : 7!",
        keyDistinctions =
          listOf(
            "Omission selection key: no s → v = u + at • no a → s = ½(u+v)t • no v → s = ut + ½at² • no t → v² = u² + 2as.",
            "Read English keywords into numbers: 'starts from rest' → u = 0; 'comes to rest / stops' → v = 0; 'constant/uniform velocity' → a = 0; 'retards/decelerates at 4 m/s²' → a = −4 m/s².",
            "Distinguish 'distance in 4 seconds' (total s(4) = ut + ½a(4²)) from 'distance in the 4TH second' (only between t = 3 s and t = 4 s: s₄ = s(4) − s(3) = u + ½a(7))!",
            "Always convert km/h to m/s (÷ 3.6) and minutes to seconds (× 60) BEFORE plugging values into SUVAT!",
          ),
        examTestAngles =
          listOf(
            "WAEC Paper 2 Theory: 'From a labelled velocity-time graph, derive s = ut + ½at² and v² = u² + 2as' (classic 6-mark question).",
            "JAMB Objective: Compute acceleration or stopping distance using v² = u² + 2as when NO time t is supplied (e.g. bullet piercing a wood block).",
            "JAMB Objective: Find the distance covered specifically during the n-th second (or ratio of distances in 1st, 2nd, 3rd seconds from rest = 1 : 3 : 5).",
          ),
        examTip =
          "Never mix s_n with total s! If a problem says 'during the 4th second', check both ways: s₄ = u + ½a(2n−1) AND s(4) − s(3) must match identically.",
        recap =
          "SUVAT works ONLY for uniform straight-line acceleration. Spot the missing variable out of (s, u, v, a, t) to pick the right formula in 2 seconds.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A particle starts from rest and accelerates uniformly at 4.0 m/s². What distance does it cover specifically DURING the 4th second of motion?",
              options = listOf("32 m", "18 m", "14 m", "16 m"),
              correctIndex = 2,
              hint = "Compute s₄ = s(4) − s(3), or apply s_n = u + ½a(2n − 1) with n = 4.",
              explanation = "Using s_n = 0 + ½(4.0)(2×4 − 1) = 2 × 7 = 14 m. Verification: s(4) = ½(4)(16) = 32 m; s(3) = ½(4)(9) = 18 m; 32 − 18 = 14 m.",
              optionExplanations =
                listOf(
                  "32 m is the TOTAL cumulative distance over all 4 seconds (t = 0 to 4 s), not just the 4th second.",
                  "18 m is the total cumulative distance covered during the first 3 seconds (t = 0 to 3 s).",
                  "Correct: s(4) − s(3) = 32 − 18 = 14 m (matches Galileo's 1:3:5:7 ratio: 2, 6, 10, 14 m!).",
                  "16 m (= 4 × 4) is the speed v at t = 4 s in m/s, not the distance in the 4th second.",
                ),
            ),
            MicroDrill(
              prompt = "A train accelerates uniformly at 3.0 m/s² from an initial velocity of 10 m/s to a final velocity of 20 m/s. How far does it travel during this acceleration?",
              options = listOf("16.7 m", "33.3 m", "50.0 m", "100.0 m"),
              correctIndex = 2,
              hint = "Time t is omitted → pick v² = u² + 2as.",
              explanation = "20² = 10² + 2(3.0)s ⇒ 400 − 100 = 6s ⇒ s = 300 / 6 = 50.0 m.",
              optionExplanations =
                listOf(
                  "16.7 m uses (20 − 10)² / 6 = 100/6 (remember v² − u² ≠ (v − u)²!).",
                  "33.3 m incorrectly computes (v − u)² / a = 100 / 3, both mis-squaring and dropping the factor of 2.",
                  "Correct: (400 − 100) / (2 × 3) = 300 / 6 = 50.0 m.",
                  "100.0 m forgets the factor of 2 in the denominator (300 / 3 = 100 m).",
                ),
            ),
          ),
      ),

      // 4/7: Braking Distance, Reaction Time & Multi-Stage Kinematics
      ConceptBlock(
        heading = "Braking Distance, Reaction Time & Multi-Stage Kinematics",
        explanation =
          "Real road journeys and JAMB/WAEC word problems rarely consist of just one single equation—they combine stages sequentially or track two moving objects simultaneously. For emergency vehicle braking, total STOPPING DISTANCE splits into two physically separate stages: (1) Thinking (reaction) distance s_think = u · t_r — during the driver's reaction delay t_r (typically 0.4–0.8 s before the brakes engage), the car continues moving at UNCHANGED speed u (a = 0). Fatigue, mobile phones, and alcohol lengthen t_r. (2) Braking distance s_brake = u² / (2a_brake) — found from 0 = u² − 2a_brake s_brake once brakes lock in uniform deceleration. Wet roads, worn tyres, and overloaded cargo shrink a_brake and lengthen s_brake. Crucially, s_think ∝ u (linear), whereas s_brake ∝ u² (quadratic!): doubling speed doubles reaction distance but QUADRUPLES braking distance! In two-body pursuit / overtaking problems (e.g. a patrol car accelerating from rest chasing a speeding van), write position equations x_A(t) and x_B(t) measured from the SAME origin and clock zero, then solve x_A(t) = x_B(t).",
        keyFormula =
          "s_{\\text{stop}} = u\\,t_r + \\frac{u^2}{2 a_{\\text{brake}}}   |   \\frac{s_2}{s_1} = \\left(\\frac{u_2}{u_1}\\right)^2   |   \\text{Catch-up: } x_A(t) = x_B(t)",
        mechanismWhyHow =
          "Why does braking distance quadruple when speed doubles? From work-energy physics (Topic 5), kinetic energy is ½mu², which depends on speed SQUARED. A constant braking friction force F removes energy via W = F·s, so doubling u gives 4× the kinetic energy requiring 4× the stopping distance!",
        keyDistinctions =
          listOf(
            "Thinking distance depends on speed u and driver alertness/reaction time t_r — NOT on road wetness or brake condition!",
            "Braking distance depends on u², road-tyre friction (wet/dry), brake quality, slope, and mass/load — NOT on driver reaction time!",
            "Total stopping time = t_r + (u / a_brake): do NOT forget to add t_r when asked for total time to stop.",
            "Pursuit insight: when car B starts from rest with uniform acceleration a to catch car A moving past at steady speed u, B catches A at t = 2u/a, moving at speed v_B = 2u (exactly DOUBLE car A's speed!).",
            "Head-on meeting of two cars initially separated by D: set s_A(t) + s_B(t) = D (their distances ADD to close the gap).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: 'A car moving at speed u stops in distance d. With identical braking force, what distance does it need at speed 2u (or 3u)?' → 4d (or 9d)!",
            "WAEC Theory: Two-part braking problem including a 0.5 s reaction delay before deceleration starts.",
            "WAEC/JAMB Objective: Overtaking/pursuit problem setting ut = ½at² to find catch-up time and distance.",
          ),
        examTip =
          "Split every multi-stage problem into Stage 1 (constant speed) and Stage 2 (deceleration) cleanly! Never feed the reaction time t_r into the deceleration equation.",
        recap =
          "s_stop = u·t_r + u²/(2a). Doubling speed multiplies braking distance by 4×. For catch-up, equate x_A(t) = x_B(t) from the same starting point.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A driver cruising at 20 m/s spots a roadblock, reacts after 0.50 s, and then brakes uniformly at 5.0 m/s² to a stop. What is the TOTAL stopping distance?",
              options = listOf("40 m", "45 m", "50 m", "60 m"),
              correctIndex = 2,
              hint = "Compute thinking distance (u × t_r) and braking distance (u² / 2a) separately, then add them.",
              explanation = "Thinking distance = 20 × 0.50 = 10 m. Braking distance = 20² / (2 × 5.0) = 400 / 10 = 40 m. Total stopping distance = 10 + 40 = 50 m.",
              optionExplanations =
                listOf(
                  "40 m is ONLY the braking distance—it omits the 10 m travelled during the 0.50 s reaction delay!",
                  "45 m miscalculates thinking distance as ½ × 20 × 0.50 = 5 m (speed is constant during reaction time, not decelerating!).",
                  "Correct: 10 m (reaction at constant 20 m/s) + 40 m (uniform braking) = 50 m.",
                  "60 m adds 20 m (assuming a 1.0 s reaction time instead of 0.50 s).",
                ),
            ),
            MicroDrill(
              prompt = "On a dry highway, a bus travelling at 15 m/s requires a braking distance of 12 m to stop. Assuming the same constant braking deceleration, what braking distance is required at 30 m/s?",
              options = listOf("24 m", "36 m", "48 m", "60 m"),
              correctIndex = 2,
              hint = "Since braking distance s = u² / (2a), compare (30 / 15)².",
              explanation = "Speed doubles (30 / 15 = 2), so braking distance scales by 2² = 4: s₂ = 4 × 12 = 48 m.",
              optionExplanations =
                listOf(
                  "24 m (= 2 × 12) assumes linear scaling (s ∝ u), forgetting velocity is SQUARED in v² = u² + 2as.",
                  "36 m (= 3 × 12) uses an incorrect factor of 3.",
                  "Correct: s₂ = s₁ × (u₂/u₁)² = 12 × 2² = 48 m.",
                  "60 m overestimates by scaling by factor 5 instead of 4.",
                ),
            ),
          ),
      ),

      // 5/7: Vertical Free Fall & Kinematic Motion Under Gravity
      ConceptBlock(
        heading = "Vertical Free Fall & Kinematic Motion Under Gravity",
        explanation =
          "Near Earth's surface, when air resistance is negligible, every freely falling body—heavy stone or light coin—accelerates vertically downward at the EXACT SAME rate g ≈ 9.8 m/s² (frequently approximated as 10 m/s² in JAMB/WAEC; always use the exact value printed in the question!). Galileo demonstrated this principle, confirmed in the laboratory by the Guinea-and-Feather tube experiment: in air, the coin lands first only because air drag strongly opposes the wide, light feather; once evacuated to vacuum, both strike the bottom simultaneously. Simply replace a with ±g in SUVAT using ONE consistent sign convention for the entire calculation. For a body DROPPED from rest (take downward as +, u = 0, a = +g): v = gt, h = ½gt², v² = 2gh. For a body THROWN STRAIGHT UPWARD (take upward as +, a = −g): v = u − gt, s = ut − ½gt², v² = u² − 2gs. At maximum height, instantaneous velocity v = 0, yielding time to peak t_up = u / g and maximum height H = u² / (2g). By symmetry on level ground, t_down = t_up, total flight time T = 2u / g, and the body returns past the thrower's hand at speed u downward (v = −u). If thrown upward from a cliff of height h, land level is s = −h below the start point!",
        keyFormula =
          "\\text{Drop: } h = \\frac{1}{2}gt^2,\\; v = \\sqrt{2gh}   |   \\text{Upward throw: } H = \\frac{u^2}{2g},\\; t_{\\text{up}} = \\frac{u}{g},\\; T = \\frac{2u}{g}",
        mechanismWhyHow =
          "Why don't heavier objects fall faster in vacuum? From F = ma and weight W = mg, the acceleration is a = W / m = (mg) / m = g! Although a 10 kg rock feels 10× more gravitational pull than a 1 kg rock, it also has 10× more inertia (resistance to acceleration)—the masses cancel out completely!",
        keyDistinctions =
          listOf(
            "At the exact highest point of an upward throw: velocity v = 0, BUT acceleration is STILL g (9.8 or 10 m/s²) DOWNWARD! If a were also 0, the ball would float frozen in mid-air forever!",
            "Total distance travelled in a round upward-and-down trip = 2H; net displacement back to the hand = 0.",
            "In real air (non-vacuum), fluid drag grows with speed until upward (drag + upthrust) balances weight mg: net force becomes 0, acceleration drops to 0, and the falling drop/parachutist reaches constant TERMINAL VELOCITY.",
            "Cliff sign rule (taking UP as +): initial u > 0, acceleration a = −g, points above cliff have s > 0, and hitting the ground h metres BELOW cliff uses s = −h.",
            "Never swap g = 9.8 and g = 10 mid-problem; check the instruction line at the start of the question.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Trick conceptual question asking for the acceleration of a stone at the highest point of its upward flight (always g downward, NOT zero!).",
            "JAMB Objective: Guinea-and-feather tube comparison (in air vs evacuated vacuum) explaining role of air resistance.",
            "WAEC Paper 2 Theory: Object projected straight upward from a tower/bridge of height h — solve the quadratic −h = ut − ½gt² for total time to ground.",
          ),
        examTip =
          "When asked for speed at HALF the maximum height, resist saying u/2! Since v² = u² − 2g(H/2) = u² − u²/2 = u²/2, the speed at H/2 is u/√2 ≈ 0.707u!",
        recap =
          "All masses share identical g in vacuum. Fix one + direction. At maximum height, v = 0 while a = g downward remains unchanged.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A cricket ball is thrown vertically upward into the air (neglecting air resistance, take g = 10 m/s²). At the exact instant it reaches its highest point, what are its velocity and acceleration?",
              options =
                listOf(
                  "Velocity = 0 m/s, Acceleration = 0 m/s²",
                  "Velocity = 0 m/s, Acceleration = 10 m/s² downward",
                  "Velocity = 10 m/s upward, Acceleration = 0 m/s²",
                  "Velocity = 0 m/s, Acceleration = 10 m/s² upward",
                ),
              correctIndex = 1,
              hint = "Gravity never switches off at the top of a throw!",
              explanation = "The ball momentarily stops reversing direction (v = 0), while Earth's gravity still acts downward continuously (a = 10 m/s² downward).",
              optionExplanations =
                listOf(
                  "If acceleration were 0 when v = 0, the ball would hover motionless in mid-air and never fall back!",
                  "Correct: instantaneous velocity is zero, and downward gravitational acceleration stays constant at 10 m/s².",
                  "At the peak the ball has finished rising, so velocity cannot be 10 m/s upward.",
                  "Gravitational acceleration always points downward toward Earth's centre, never upward.",
                ),
            ),
            MicroDrill(
              prompt = "An arrow is shot straight upward from the ground at 25 m/s (g = 10 m/s²). Calculate the maximum height reached and the total time before it returns to the ground.",
              options =
                listOf(
                  "H = 31.25 m, T = 2.5 s",
                  "H = 62.5 m, T = 5.0 s",
                  "H = 31.25 m, T = 5.0 s",
                  "H = 12.5 m, T = 2.5 s",
                ),
              correctIndex = 2,
              hint = "H = u² / (2g) and total time T = 2u / g (up AND down).",
              explanation = "H = 25² / (2 × 10) = 625 / 20 = 31.25 m. Time up t_up = 25 / 10 = 2.5 s; total time T = 2 × 2.5 = 5.0 s.",
              optionExplanations =
                listOf(
                  "2.5 s is ONLY the time to reach the peak (t_up), omitting the 2.5 s fall back to ground.",
                  "62.5 m omits the factor of 2 in the denominator of H = u² / (2g).",
                  "Correct: H = 625/20 = 31.25 m and total symmetric flight time T = 2(2.5) = 5.0 s.",
                  "Divides 25 by 2 instead of squaring u in H = u² / (2g).",
                ),
            ),
          ),
      ),

      // 6/7: Horizontal & Angled Projectile Motion Principles
      ConceptBlock(
        heading = "Horizontal & Angled Projectile Motion Principles",
        explanation =
          "A projectile moves simultaneously along TWO completely independent perpendicular directions (Galileo's principle of superposition): (1) HORIZONTAL axis (x): ignoring air resistance, NO horizontal force acts (a_x = 0). Hence horizontal velocity stays CONSTANT throughout the entire flight: v_x = u_x = u cos θ, and horizontal distance x = (u cos θ)t. (2) VERTICAL axis (y): gravity pulls steadily downward (a_y = −g), obeying standard free-fall equations: v_y = u sin θ − gt, y = (u sin θ)t − ½gt², and v_y² = (u sin θ)² − 2gy. Case A — Horizontal Projection from a height h (θ = 0°, e.g. ball rolling off a table or relief parcel dropped from a level aircraft): u_x = u and u_y = 0! Therefore fall time t = √(2h/g) depends ONLY on height h (completely independent of u!), horizontal distance travelled is R = u√(2h/g), and resultant impact speed combines both perpendicular components: v = √(u² + (gt)²). Case B — Oblique Projection from level ground (angle θ above horizontal): setting y = 0 gives total Time of Flight T = (2u sin θ)/g; setting v_y = 0 gives Maximum Height H = (u² sin² θ)/(2g); multiplying u_x × T with identity 2 sin θ cos θ = sin(2θ) yields Horizontal Range R = (u² sin 2θ)/g.",
        keyFormula =
          "T = \\frac{2u\\sin\\theta}{g}   |   H = \\frac{u^2\\sin^2\\theta}{2g}   |   R = \\frac{u^2\\sin(2\\theta)}{g}   |   \\text{Horiz. drop: } t = \\sqrt{\\frac{2h}{g}},\\; R = u\\,t",
        mechanismWhyHow =
          "Eliminating time t = x / (u cos θ) inside y = (u sin θ)t − ½gt² produces y = x tan θ − [g / (2u² cos² θ)] x². Because this has the exact quadratic form y = ax − bx² (with b > 0), the path of EVERY ideal projectile near Earth is mathematically a smooth, downward-opening parabola!",
        keyDistinctions =
          listOf(
            "Horizontal speed NEVER changes (v_x = u cos θ); ONLY vertical velocity v_y varies linearly with time (v_y = u sin θ − gt).",
            "Do NOT substitute a_x = g into x = u_x t! Gravity never alters horizontal velocity.",
            "In horizontal projection from height h, a fast cannonball and a dropped marble released at the same height hit flat ground at the EXACT SAME INSTANT (same t = √(2h/g)).",
            "Watch square placement: H uses (sin θ)² = sin² θ, whereas R uses sin(2θ)! Example at 30°: sin²(30°) = 0.25, while sin(60°) ≈ 0.866.",
            "Instantaneous speed at ANY time t is ALWAYS the vector resultant v = √(v_x² + v_y²), tilted at α = tan⁻¹(v_y / v_x) to the horizontal.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Horizontal release from a table/cliff/plane — find fall time t = √(2h/g) and horizontal range R = u·t.",
            "JAMB/WAEC Objective: Conceptual comparison of dropped stone vs horizontally fired stone from identical height.",
            "WAEC Paper 2 Theory: Oblique launch (given u and θ) — compute T, H, R, and resultant impact velocity after a given time t.",
          ),
        examTip =
          "ALWAYS write u_x = u cos θ and u_y = u sin θ on line 1 before touching any projectile formula! Splitting components makes every formula simple and prevents sin/cos swaps.",
        recap =
          "Projectiles = constant horizontal velocity (u cos θ) + vertical free fall (−g). Horizontal fall time depends ONLY on height h.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "From the top of a 20 m tall tower over flat ground, Ball A is dropped from rest at the exact instant identical Ball B is fired horizontally at 40 m/s (ignore air resistance). Which statement is true?",
              options =
                listOf(
                  "Ball A hits the ground first because it travels a shorter straight path",
                  "Ball B hits the ground first because of its greater speed",
                  "Both balls hit the ground at the exact same instant (t = 2.0 s)",
                  "Ball B stays in the air twice as long as Ball A",
                ),
              correctIndex = 2,
              hint = "Compare the initial VERTICAL velocity u_y and vertical acceleration a_y of both balls.",
              explanation = "Both balls start with u_y = 0 and share the same vertical drop h = 20 m under g = 10 m/s², so both land at t = √(2×20/10) = 2.0 s! Ball B simply lands 80 m away horizontally.",
              optionExplanations =
                listOf(
                  "Although Ball B travels a longer curved path, its extra distance is purely horizontal at steady 40 m/s—vertical motion is untouched.",
                  "Horizontal speed does not boost downward acceleration; gravity still pulls both at g.",
                  "Correct: vertical and horizontal motions are strictly independent, so both take t = √(2h/g) = 2.0 s.",
                  "Horizontal launch adds zero upward velocity (u_y = 0), so flight time is unchanged.",
                ),
            ),
            MicroDrill(
              prompt = "A stone is thrown horizontally at 15 m/s from a vertical cliff 20 m above a calm lake (g = 10 m/s²). How far horizontally from the base of the cliff does it splash?",
              options = listOf("15 m", "30 m", "45 m", "60 m"),
              correctIndex = 1,
              hint = "Find fall time first from h = ½gt², then multiply by horizontal speed u.",
              explanation = "20 = ½(10)t² ⇒ t² = 4 ⇒ t = 2.0 s. Horizontal range R = u × t = 15 × 2.0 = 30 m.",
              optionExplanations =
                listOf(
                  "15 m uses t = 1.0 s instead of solving t = √(2h/g) = 2.0 s.",
                  "Correct: t = √(40/10) = 2.0 s, giving R = 15 × 2.0 = 30 m.",
                  "45 m multiplies by t = 3.0 s (which corresponds to a 45 m cliff, not 20 m).",
                  "60 m multiplies by t² = 4 instead of taking the square root t = 2 s!",
                ),
            ),
          ),
      ),

      // 7/7: Projectile Peak, Complementary Angles & Practical g
      ConceptBlock(
        heading = "Projectile Peak, Complementary Angles & Practical g",
        explanation =
          "Four high-scoring JAMB & WAEC principles wrap up kinematics and practical work. (1) At the MAXIMUM HEIGHT (peak) of an oblique projectile: vertical velocity v_y = 0, BUT the projectile is STILL moving horizontally at v_peak = u cos θ! That is its MINIMUM speed and MINIMUM kinetic energy (KE_peak = ½m(u cos θ)² = KE₀ cos² θ) along the trajectory, while acceleration remains g strictly downward—meaning velocity and acceleration are momentarily PERPENDICULAR (90°) at the peak! (2) Maximum Range: since R = (u² sin 2θ)/g and sin(2θ) reaches its peak of +1 when 2θ = 90°, maximum range occurs at θ = 45°, giving R_max = u²/g. Substituting θ = 45° into H gives H = u²/(4g), yielding the classic exam identity R_max = 4H (and for ANY angle θ, H / R = (tan θ) / 4!). (3) Complementary launch angles (θ₁ + θ₂ = 90°, e.g. 20° & 70°, or 30° & 60°): fired at the same speed u, both produce the EXACT SAME horizontal range R because sin(2(90° − θ)) = sin(180° − 2θ) = sin(2θ). However, the steeper angle flies HIGHER (larger H) and stays airborne LONGER (larger T). Real air resistance lowers both H and R and tilts the optimal angle slightly below 45°. (4) WAEC Paper 3 Practical for g: dropping a steel ball via an electromagnet timer records height h against fall time t. From h = ½gt², plotting h (vertical) against t² (horizontal) produces a straight line through the origin with slope S = ½g, so g = 2S!",
        keyFormula =
          "R_{\\max} = \\frac{u^2}{g} \\;(\\theta = 45^{\\circ})   |   \\frac{H}{R} = \\frac{\\tan\\theta}{4}   |   v_{\\text{peak}} = u\\cos\\theta   |   \\text{Graph } h \\text{ vs } t^2:\\; g = 2\\times\\text{slope}",
        mechanismWhyHow =
          "Proof of H / R = (tan θ) / 4: divide H = (u² sin² θ)/(2g) by R = (2u² sin θ cos θ)/g. Cancel u², g, and one sin θ to get (sin θ) / (4 cos θ) = (tan θ) / 4! Plug in θ = 45° (tan 45° = 1) → H/R = 1/4 ⇒ R_max = 4H. Plug in H = R → tan θ = 4 ⇒ θ ≈ 76°!",
        keyDistinctions =
          listOf(
            "Oblique peak (0° < θ < 90°): v_peak = u cos θ ≠ 0. Straight vertical throw (θ = 90°): v_peak = u cos 90° = 0.",
            "Complementary pair (θ vs 90° − θ): SAME range R, SAME launch/landing speed u, DIFFERENT H (ratio tan² θ) and DIFFERENT T (ratio tan θ).",
            "Ticker-tape timer (50 Hz AC mains): 1 dot-space (tick) = 1/50 = 0.02 s; a 10-tick strip spans 0.20 s (has 11 dots!). Pasting consecutive strips builds a v–t histogram whose top-edge slope gives acceleration a.",
            "Free-fall Paper 3 precautions: (1) Repeat timing 3× per height and average to reduce random error; (2) Avoid draughts/air currents; (3) Release ball cleanly from rest without initial push; (4) Avoid parallax when reading height h on the metre rule.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Ask for speed (or kinetic energy!) at the highest point of an angled projectile — trap option is 0!",
            "JAMB Objective: Angle where horizontal range equals maximum height (R = H ⇒ tan θ = 4 ⇒ θ = 76°), or R_max = 4H ratio.",
            "WAEC Objective: Identify the complementary partner angle giving the same range (90° − θ).",
            "WAEC Paper 3 Practical: Given slope S of an h vs t² graph, compute g = 2S (watch out: if t² is plotted on the vertical axis against h, then slope = 2/g ⇒ g = 2/S!).",
          ),
        examTip =
          "Check which axis carries h and which carries t² in Paper 3! If h is vertical: slope = g/2 ⇒ g = 2×slope. If t² is vertical: slope = 2/g ⇒ g = 2÷slope!",
        recap =
          "Peak speed = u cos θ (⊥ to g). Max range at 45° = u²/g = 4H. Complementary angles (sum = 90°) share equal R. Plot h vs t² for g = 2×slope.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A projectile is launched from level ground with initial speed 40 m/s at 60° above the horizontal (neglect air drag). What is its speed at the exact highest point of its trajectory?",
              options = listOf("0 m/s", "20 m/s", "20√3 m/s", "40 m/s"),
              correctIndex = 1,
              hint = "At the peak, v_y = 0, leaving only the constant horizontal component u cos θ.",
              explanation = "v_peak = u_x = 40 cos 60° = 40 × 0.5 = 20 m/s directed horizontally forward.",
              optionExplanations =
                listOf(
                  "0 m/s is ONLY the vertical velocity component v_y—the projectile keeps gliding horizontally!",
                  "Correct: v_peak = u cos 60° = 40(0.5) = 20 m/s (minimum speed during flight).",
                  "20√3 m/s (= 40 sin 60°) is the INITIAL vertical velocity u_y, which decreases to zero at the peak.",
                  "40 m/s is the launch/landing speed, combining both u_x and u_y.",
                ),
            ),
            MicroDrill(
              prompt = "In a WAEC Paper 3 free-fall experiment, a student plots drop height h (m) on the vertical axis against t² (s²) on the horizontal axis and obtains a straight-line slope of 4.9 m/s². What is her experimental value of g?",
              options = listOf("2.45 m/s²", "4.9 m/s²", "9.8 m/s²", "19.6 m/s²"),
              correctIndex = 2,
              hint = "Compare h = (½g) t² directly with y = m x.",
              explanation = "In h = ½g · t², the gradient m = h / t² equals ½g. Hence g = 2 × slope = 2 × 4.9 = 9.8 m/s².",
              optionExplanations =
                listOf(
                  "2.45 m/s² divides the slope by 2 instead of multiplying by 2.",
                  "4.9 m/s² equals ½g, forgetting the factor of ½ in h = ½gt².",
                  "Correct: slope = ½g ⇒ g = 2 × 4.9 = 9.8 m/s².",
                  "19.6 m/s² multiplies the slope by 4 instead of 2.",
                ),
            ),
          ),
      ),
    )
}
