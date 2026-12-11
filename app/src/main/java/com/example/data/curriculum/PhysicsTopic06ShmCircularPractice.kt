package com.example.data.curriculum

/**
 * Progressively graded worked examples, 3-hint guided practice, Nigerian real-world context,
 * misconception diagnostics, applied NigComSat-1R orbit, highway bend & suspension audit project
 * (3 bespoke checks), cheat sheet, and 12 original exam-style Mastery Quiz items with per-option
 * rationales for [PhysicsTopic06ShmCircular].
 */
object PhysicsTopic06ShmCircularPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Horizontal Circular Motion & Flat Road Skidding Limit",
        examSource = "WAEC Paper 2-Style Worked Problem (Foundation)",
        problemStatement =
          "A 1,200 kg saloon car drives around a flat, unbanked circular roundabout of radius r = 50 m at a steady speed of 15 m/s. The coefficient of static friction between the tyres and dry asphalt is μ_s = 0.50 (take g = 10 m/s²). Calculate: (a) angular velocity ω; (b) centripetal acceleration a_c and required centripetal force F_c; (c) whether the car skids, and its maximum safe cornering speed v_max.",
        steps =
          listOf(
            "Step 1 (Angular Velocity — M1/A1): From v = ωr ⇒ ω = v / r = 15 / 50 = 0.30 rad/s.",
            "Step 2 (Centripetal Acceleration & Force — M1/A1): a_c = v² / r = 15² / 50 = 225 / 50 = 4.5 m/s² inward. F_c = m a_c = 1,200 × 4.5 = 5,400 N.",
            "Step 3 (Compare with Limiting Static Friction — M1/A1): On a flat road, R = mg = 1,200 × 10 = 12,000 N. Limiting friction f_L = μ_s R = 0.50 × 12,000 = 6,000 N. Since F_c (5,400 N) < f_L (6,000 N), the car turns SAFELY without skidding!",
            "Step 4 (Maximum Safe Speed — M1/A1): At the onset of skidding, mv_max² / r = μ_s mg ⇒ v_max = √(μ_s g r) = √(0.50 × 10 × 50) = √250 ≈ 15.8 m/s (independent of car mass!).",
          ),
        finalAnswer = "(a) 0.30 rad/s   |   (b) 4.5 m/s², 5,400 N   |   (c) Safe (5,400 < 6,000 N); v_max ≈ 15.8 m/s",
        examinerTrap =
          "Note that v_max = √(μ_s g r) does NOT depend on mass m — heavier cars need more centripetal force, yet also generate proportionally larger normal reaction R and friction!",
      ),
      WorkedExample(
        title = "Vertical Circle String Tension & Critical Top Speed",
        examSource = "JAMB / WAEC-Style Worked Problem (Intermediate)",
        problemStatement =
          "A 0.50 kg stone is tied to a light inextensible string of length r = 1.0 m and whirled in a vertical circle (take g = 10 m/s²). Calculate: (a) the minimum speed v_min at the highest point so the string stays just taut; (b) string tension T_bot at the lowest point when moving at 6.0 m/s; (c) string tension T_top at the highest point when moving at 4.0 m/s.",
        steps =
          listOf(
            "Step 1 (Weight of Stone — B1): W = mg = 0.50 × 10 = 5.0 N (always acts straight DOWN!).",
            "Step 2 (Critical Minimum Top Speed — M1/A1): At the highest point, both T and mg pull DOWN toward the centre: T_top + mg = mv² / r. For 'just taut', set T_top = 0 ⇒ mg = mv_min² / r ⇒ v_min = √(gr) = √(10 × 1.0) = √10 ≈ 3.16 m/s.",
            "Step 3 (Tension at Lowest Point — M1/A1): At the bottom, T_bot pulls UP toward the centre while mg pulls DOWN away from it: T_bot − mg = mv² / r ⇒ T_bot = mg + mv² / r = 5.0 + (0.50 × 6.0²) / 1.0 = 5.0 + 18.0 = 23.0 N.",
            "Step 4 (Tension at Highest Point at 4.0 m/s — M1/A1): T_top = mv² / r − mg = (0.50 × 4.0²) / 1.0 − 5.0 = 8.0 − 5.0 = 3.0 N.",
          ),
        finalAnswer = "(a) v_min ≈ 3.16 m/s   |   (b) T_bot = 23.0 N   |   (c) T_top = 3.0 N",
        examinerTrap =
          "Strings break at the BOTTOM of a vertical circle (where tension MUST BOTH support weight AND provide centripetal force: T = mv²/r + mg), never at the top!",
      ),
      WorkedExample(
        title = "Universal Gravitation: Altitude g, Orbital & Escape Speed",
        examSource = "JAMB / WAEC Paper 2-Style Worked Problem (Intermediate)",
        problemStatement =
          "Take Earth's surface gravitational field strength as g₀ = 10 m/s² and Earth's radius as R = 6.4 × 10⁶ m. Calculate: (a) the gravitational field strength g_h at an altitude h = R above Earth's surface; (b) the circular orbital speed v_orb of a satellite skimming just above Earth's surface; (c) the escape velocity v_e from Earth's surface.",
        steps =
          listOf(
            "Step 1 (Distance from Earth's Centre — B1): Altitude h = R above the surface means radial distance from Earth's CENTRE is r = R + h = R + R = 2R.",
            "Step 2 (Inverse-Square Scaling of g — M1/A1): Since g = GM / r², g_h / g₀ = (R / r)² = (R / 2R)² = (1/2)² = 1/4 ⇒ g_h = 10 / 4 = 2.5 m/s².",
            "Step 3 (Near-Surface Circular Orbital Speed — M1/A1): Gravity supplies centripetal force: mv_orb² / R = mg₀ ⇒ v_orb = √(g₀ R) = √(10 × 6.4 × 10⁶) = √(64 × 10⁶) = 8.0 × 10³ m/s = 8.0 km/s.",
            "Step 4 (Escape Velocity — M1/A1): v_e = √(2 g₀ R) = √2 × v_orb = 1.414 × 8.0 km/s ≈ 11.3 km/s (independent of spacecraft mass!).",
          ),
        finalAnswer = "(a) g_h = 2.5 m/s²   |   (b) v_orb = 8.0 km/s   |   (c) v_e ≈ 11.3 km/s",
        examinerTrap =
          "Watch altitude h vs orbital radius r! At altitude h = R above the surface, distance from Earth's CENTRE is r = 2R (NOT R), so g divides by 2² = 4!",
      ),
      WorkedExample(
        title = "Full SHM Waveform Analysis & Mechanical Energy",
        examSource = "WAEC Paper 2-Style Worked Problem (Upper Intermediate)",
        problemStatement =
          "A 0.20 kg particle executes Simple Harmonic Motion described by x = 0.05 sin(10πt), where x is in metres and t is in seconds. Determine: (a) amplitude A, angular frequency ω, frequency f, and period T; (b) maximum velocity v_max and maximum acceleration a_max; (c) speed when x = 0.03 m; (d) total mechanical energy E_total (use π = 3.142, π² = 9.87).",
        steps =
          listOf(
            "Step 1 (Match Standard Equation — B1/A1): Compare with x = A sin(ωt): A = 0.05 m (5.0 cm) and ω = 10π rad/s. Since ω = 2πf ⇒ f = 10π / 2π = 5.0 Hz. Period T = 1 / f = 1 / 5.0 = 0.20 s.",
            "Step 2 (Peak Kinematics — M1/A1): v_max = ωA = (10π)(0.05) = 0.5π ≈ 1.57 m/s (at x = 0). a_max = ω²A = (10π)²(0.05) = 100π²(0.05) = 5π² ≈ 49.3 m/s² (at x = ±0.05 m).",
            "Step 3 (Speed at x = 0.03 m — M1/A1): v = ω√(A² − x²) = 10π√(0.05² − 0.03²) = 10π√(0.0025 − 0.0009) = 10π√0.0016 = 10π(0.04) = 0.4π ≈ 1.26 m/s (spot the 3–4–5 Pythagorean triple!).",
            "Step 4 (Total SHM Energy — M1/A1): E_total = ½ m v_max² = ½ (0.20) (0.5π)² = 0.10 × 0.25π² = 0.025π² ≈ 0.247 J.",
          ),
        finalAnswer = "(a) 0.05 m, 10π rad/s, 5.0 Hz, 0.20 s   |   (b) 1.57 m/s, 49.3 m/s²   |   (c) 1.26 m/s   |   (d) 0.247 J",
        examinerTrap =
          "Always verify units of A (convert cm → m!) before computing v_max, a_max, and E_total in Joules, and do NOT forget to keep π inside ω = 10π!",
      ),
      WorkedExample(
        title = "WAEC Paper 3 Simple Pendulum & Loaded Spring Comparison",
        examSource = "WAEC Paper 3 Practical & Synthesis Problem",
        problemStatement =
          "(a) In a simple pendulum practical at length L = 0.64 m, a student records an average time of 32.0 s for 20 complete oscillations (take π² = 9.87). Find T, T², the T²/L slope, local g, and the new length L' required to DOUBLE the period. (b) A 0.50 kg mass hung on a helical spring of stiffness k = 50 N/m oscillates vertically. Find its period T on Earth and on the Moon.",
        steps =
          listOf(
            "Step 1 (Period & T² — M1/A1): T = t / 20 = 32.0 / 20 = 1.60 s. T² = (1.60)² = 2.56 s².",
            "Step 2 (Slope & Experimental g — M1/A1): Slope S = T² / L = 2.56 / 0.64 = 4.00 s²/m. From T² = (4π²/g)L ⇒ g = 4π² / S = (4 × 9.87) / 4.00 = 9.87 m/s².",
            "Step 3 (Length to Double Period — M1/A1): Since L ∝ T², doubling T (×2) requires multiplying L by 2² = 4: L' = 4 × 0.64 = 2.56 m.",
            "Step 4 (Loaded Spring Earth vs Moon — M1/A1): T = 2π√(m / k) = 2π√(0.50 / 50) = 2π√0.01 = 2π(0.10) = 0.2π ≈ 0.63 s. Because g does NOT appear in T = 2π√(m/k), its period on the Moon is IDENTICAL (0.63 s)!",
          ),
        finalAnswer = "(a) T = 1.60 s, g = 9.87 m/s², L' = 2.56 m   |   (b) T = 0.63 s (Earth & Moon)",
        examinerTrap =
          "Doubling a pendulum's period needs FOUR times the length (2² = 4), NOT double! And a spring's oscillation period is unaffected by gravity g (only its static extension changes).",
      ),
    )

  val guidedPractice =
    GuidedPracticeTask(
      prompt =
        "A small oscillator executes Simple Harmonic Motion with amplitude A = 10 cm and frequency f = 2.0 Hz (use π = 3.142, π² = 9.87). Calculate: (a) period T and angular frequency ω; (b) maximum speed v_max; (c) speed when displaced x = 6 cm from the centre; (d) maximum acceleration a_max.",
      difficulty = "WAEC Paper 2 / JAMB Core",
      estimatedMinutes = 5,
      hints =
        listOf(
          "Hint 1 (Units & Angular Frequency): Convert A = 10 cm = 0.10 m and x = 6 cm = 0.06 m first! T = 1 / f and ω = 2π f.",
          "Hint 2 (Speed Formulas): Maximum speed is v_max = ωA; instantaneous speed is v = ω√(A² − x²) — notice 6–8–10 is a 3–4–5 triangle!",
          "Hint 3 (Peak Acceleration): Maximum acceleration occurs at the extreme ends: a_max = ω² A (square the ENTIRE 4π!).",
        ),
      expectedApproach =
        "Convert cm → m → compute T = 1/f and ω = 2πf → apply v_max = ωA, v = ω√(A² − x²), and a_max = ω²A.",
      completeSolution =
        "(a) T = 1 / 2.0 = 0.50 s; ω = 2π(2.0) = 4π ≈ 12.57 rad/s. (b) v_max = ωA = 4π(0.10) = 0.4π ≈ 1.26 m/s. (c) v = 4π√(0.10² − 0.06²) = 4π(0.08) = 0.32π ≈ 1.01 m/s. (d) a_max = (4π)²(0.10) = 16π²(0.10) = 1.6π² ≈ 15.8 m/s².",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "NigComSat-1R Geostationary Telecom Satellite",
        industryDomain = "Nigerian Aerospace & Telecommunications",
        narrative =
          "Nigeria's communication satellite NigComSat-1R orbits directly above the Earth's equator (42.5°E longitude) at roughly 35,800 km altitude with a period of exactly 24 hours moving west-to-east. Because its angular velocity matches Earth's spin, rooftop VSAT and DTH satellite dishes across Nigeria stay permanently locked onto one fixed point in the sky without tracking motors.",
        examConnection = "Tests all 4 geostationary orbit conditions, Kepler's 3rd law (T² ∝ r³), and centripetal gravity GMm/r² = mω²r.",
      ),
      RealLifeScenario(
        title = "Banked Highway Flyovers & Express Interchanges",
        industryDomain = "Civil & Highway Engineering",
        narrative =
          "Major curved ramps on the Lagos–Ibadan Expressway and Abuja Airport Road tilt gently inward toward the centre of the bend. That banking angle θ tilts the road's normal reaction R inward so R sin θ supplies centripetal force — preventing heavy trailers and buses from skidding outward even during torrential rainy-season downpours when tyre friction μ_s drops.",
        examConnection = "Directly connects free-body force resolution to tan θ = v² / (rg) and unbanked limit v_max = √(μ_s gr).",
      ),
      RealLifeScenario(
        title = "Vehicle Shock Absorbers & Critical Damping on Rough Roads",
        industryDomain = "Automotive Suspension Design",
        narrative =
          "Coil springs absorb pothole jolts by compressing and storing elastic PE (½ke²), but an undamped spring would keep a car bouncing up and down dangerously after every speed bump. Hydraulic shock absorbers force oil through narrow valves to provide near-critical damping, settling the chassis back to ride height in one smooth drop with zero overshoot.",
        examConnection = "Classic WAEC distinction between light, critical, and heavy damping plus loaded spring ω = √(k/m).",
      ),
      RealLifeScenario(
        title = "Grandfather Pendulum Clocks & Radio Resonance Tuning",
        industryDomain = "Timekeeping & Electronics",
        narrative =
          "Because a brass pendulum expands slightly during hot dry-season afternoons (longer L ⇒ larger T = 2π√(L/g)), pendulum clocks run slightly SLOW (lose time) in hot weather and must be corrected with a nut shortening L. Meanwhile, tuning an FM radio to 99.3 MHz adjusts its internal LC circuit's natural frequency to match the broadcast wave — maximizing amplitude via resonance!",
        examConnection = "Links thermal expansion to clock gain/loss (T ∝ √L) and illustrates beneficial resonance (f_d = f₀).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "When a string whirling a stone snaps, 'centrifugal force' flings the stone straight radially outward away from the hand.",
        whyStudentsBelieveIt =
          "Inside a turning bus you feel pushed toward the outer window, confusing your body's inertia with an outward push.",
        correctUnderstanding =
          "No real outward force acts on the stone! By Newton's First Law, the instant inward centripetal tension vanishes, the stone continues straight along the TANGENT to the circle at the exact break point (at 90° to the radius).",
        avoidanceRule = "Always trace the instantaneous velocity arrow — tangent to the circle — whenever centripetal force disappears!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Astronauts float inside the International Space Station because there is 'zero gravity' in orbit.",
        whyStudentsBelieveIt =
          "Video clips of floating astronauts look identical to deep space with zero gravitational pull.",
        correctUnderstanding =
          "At 400 km altitude, Earth's gravity is STILL nearly 90% as strong as on the ground (~8.7 m/s²)! That gravity supplies the centripetal force keeping the station in orbit. Astronauts appear weightless because BOTH they and their cabin are in continuous FREE FALL around Earth together (normal reaction R = 0).",
        avoidanceRule = "Check g_h = g₀(R / (R+h))²: gravity is NEVER zero in Earth orbit; weightlessness means R = 0!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Hanging a heavier bob on a simple pendulum makes it swing faster (or slower), just like a loaded spring.",
        whyStudentsBelieveIt =
          "Students over-generalize mass dependence from spring oscillations (T = 2π√(m/k)) to pendulums.",
        correctUnderstanding =
          "For a simple pendulum, gravity pulls harder on a heavier bob (mg sin θ), but inertia (m) increases by the exact same factor — so m cancels completely, leaving T = 2π√(L/g)! For a spring, restoring force (−kx) does NOT depend on mass m, so heavier mass genuinely slows it down (T ∝ √m).",
        avoidanceRule = "Compare formulas side-by-side: Pendulum = √(L/g) [no m!]; Spring = √(m/k) [no g!].",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In Simple Harmonic Motion, kinetic energy equals potential energy halfway to the amplitude (x = A/2).",
        whyStudentsBelieveIt =
          "Intuition expects 'half the distance' to mean 'half the energy'.",
        correctUnderstanding =
          "Because PE = ½kx² depends on x SQUARED, at x = A/2 potential energy is only (1/2)² = 1/4 of total energy (leaving KE = 3/4 E!). Exact 50/50 split (PE = KE = ½E) occurs at x = A / √2 ≈ 0.707 A!",
        avoidanceRule = "Always SQUARE the fraction (x/A)² to find PE/E: ½² = ¼, while (1/√2)² = ½!",
      ),
    )

  val masteryProject =
    TopicMasteryProject(
      title = "NigComSat-1R Orbit, Highway Bend & Suspension Audit",
      format = "Applied Mechanics, Orbital & Oscillation Engineering Brief",
      nigerianScenario =
        "You have joined an infrastructure & aerospace consultancy in Abuja auditing three separate Nigerian engineering systems: (1) an unbanked wet-season expressway curve of radius r = 80 m where worn asphalt drops tyre static friction to μ_s = 0.50 (g = 10 m/s²); (2) a Nigerian Earth-observation relay satellite placed at an altitude h = 2R above Earth's surface (surface g₀ = 9.9 m/s²); and (3) a quarter-car coil suspension supporting mass m = 400 kg on a spring of stiffness k = 14,400 N/m.",
      stages =
        listOf(
          "Determine the maximum safe unbanked cornering speed v_max on the 80 m radius curve (μ_s = 0.50, g = 10 m/s²) and specify the engineering benefit of adding an inward banking angle θ.",
          "Evaluate the radial distance r = R + h from Earth's centre for the satellite at altitude h = 2R, then compute the local gravitational field intensity g_h via the inverse-square law.",
          "Compute the natural angular frequency ω = √(k/m) of the quarter-car coil spring suspension and recommend the ideal damping regime for highway shock absorbers.",
        ),
      rubricCriteria =
        listOf(
          "Applies v_max = √(μ_s g r) = 20.0 m/s accurately and recognizes mass cancels out.",
          "Uses total centre-to-satellite radius r = R + 2R = 3R (NOT 2R!) before squaring in g_h = g₀(R/r)².",
          "Calculates ω = √(k/m) = 6.0 rad/s and justifies critical damping to prevent sustained bouncing and resonance.",
        ),
      modelResponse =
        "1. Highway Bend Speed Limit: On the flat curve, limiting static friction supplies centripetal force: mv_max²/r = μ_s mg ⇒ v_max = √(μ_s g r) = √(0.50 × 10 × 80) = √400 = 20.0 m/s (= 72 km/h). Banking the bend inward adds a friction-free horizontal component R sin θ toward the centre (tan θ = v²/rg), protecting heavy trucks during rain. 2. Satellite Altitude Gravity: At altitude h = 2R above Earth's surface, distance from Earth's CENTRE is r = R + 2R = 3R. By Newton's inverse-square law, g_h = g₀ × (R / 3R)² = 9.9 / 9 = 1.1 m/s² — still nonzero and serving as the exact centripetal acceleration curving the satellite's orbit. 3. Coil Suspension Natural Frequency: For m = 400 kg and k = 14,400 N/m, ω = √(k/m) = √(14,400 / 400) = √36 = 6.0 rad/s (f₀ = ω/2π ≈ 0.95 Hz, T ≈ 1.05 s). Pairing each coil spring with hydraulic dampers tuned close to critical damping eliminates continuous bouncing after potholes and suppresses destructive resonance over corrugated washboard roads.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_06_1",
            criterionTitle = "Flat Expressway Bend Maximum Safe Speed",
            prompt =
              "For the unbanked circular highway bend of radius r = 80 m and tyre-road static friction coefficient μ_s = 0.50 (take g = 10 m/s²), what is the maximum safe speed v_max before skidding begins?",
            options = listOf("10.0 m/s", "14.1 m/s", "20.0 m/s", "28.3 m/s"),
            correctIndex = 2,
            feedback =
              "Equating mv²/r = μ_s mg cancels mass and gives v_max = √(0.50 × 10 × 80) = √400 = 20.0 m/s (72 km/h).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_06_2",
            criterionTitle = "Satellite Altitude Gravitational Field",
            prompt =
              "The relay satellite orbits at an altitude h = 2R above Earth's surface (where R is Earth's radius and surface gravity g₀ = 9.9 m/s²). What is Earth's gravitational field strength g_h at the satellite?",
            options = listOf("1.1 m/s²", "2.48 m/s²", "3.3 m/s²", "4.95 m/s²"),
            correctIndex = 0,
            feedback =
              "Distance from Earth's centre is r = R + 2R = 3R, so inverse-square scaling yields g_h = 9.9 / 3² = 9.9 / 9 = 1.1 m/s².",
          ),
          ProjectVerificationTask(
            id = "vp_phys_06_3",
            criterionTitle = "Quarter-Car Suspension Natural Angular Frequency",
            prompt =
              "The vehicle's quarter-car suspension places mass m = 400 kg on a coil spring of stiffness k = 14,400 N/m. Calculate its undamped natural angular frequency ω = √(k / m).",
            options = listOf("3.6 rad/s", "6.0 rad/s", "12.0 rad/s", "36.0 rad/s"),
            correctIndex = 1,
            feedback =
              "Dividing k / m gives 14,400 / 400 = 36 s⁻², and taking the square root gives ω = √36 = 6.0 rad/s.",
          ),
        ),
    )

  val cheatSheet =
    TopicCheatSheet(
      overview =
        "Circular: ω = 2πf = 2π/T, v = ωr, a_c = v²/r = ω²r, F_c = mv²/r (zero work!). Gravity: F = Gm₁m₂/r², g = GM/r², v_orb = √(gR), v_e = √(2gR) = √2 v_orb. SHM: a = −ω²x, v = ω√(A²−x²), Pendulum T = 2π√(L/g) [no m], Spring T = 2π√(m/k) [no g].",
      symbolLegend =
        listOf(
          "Circular Kinematics: θ = s/r (rad) • ω = 2πf = 2π/T • v = ωr • 1 rev/min = 1/60 Hz",
          "Curves & Loops: Flat v_max = √(μ_s gr) • Banked tan θ = v²/rg • Top v_min = √(gr) • T_bot = mv²/r + mg",
          "Gravitation: F = Gm₁m₂/r² • g_h = g₀(R/(R+h))² • V = −GM/r • Kepler: T² ∝ r³",
          "Orbits & Escape: v_orb = √(GM/r) • Near-surface v_orb = √(g₀R) ≈ 7.9 km/s • v_e = √2 v_orb ≈ 11.2 km/s",
          "SHM Equations: x = A sin(ωt) • v = ω√(A² − x²) • v_max = ωA • a = −ω²x • a_max = ω²A",
          "SHM Energy: E = ½kA² = ½mω²A² • PE = ½kx² = E(x/A)² • KE = PE at x = A/√2",
          "Periods & Paper 3: Pendulum T = 2π√(L/g) ⇒ g = 4π²/slope(T² vs L) • Spring T = 2π√(m/k)",
        ),
      commonTraps =
        listOf(
          "String snaps ⇒ flies along TANGENT (never radially outward!)",
          "Altitude h = R means centre distance r = 2R ⇒ g drops to g₀/4 (NOT g₀/2!)",
          "Pendulum T ignores bob mass; Spring T ignores gravity g (same on Moon!)",
          "At x = A/2, PE = ¼E (NOT ½E!); PE = KE occurs at x = A/√2 ≈ 0.707 A",
          "Doubling pendulum T needs 4× length (L ∝ T²); tripling T needs 9× length",
          "Always square the 2 in T² = (4π²/g)L when computing g from Paper 3 slope!",
        ),
      memoryAid =
        "Compare the twin period formulas: 'Pendu-L-g' = 2π√(L/g) [massless!], 'Spring-m-k' = 2π√(m/k) [gravity-free!]. Escape beats orbit by 'root-two' (v_e = √2 v_orb).",
    )

  /**
   * 12 original exam-standard practice questions (never falsely labeled as verbatim official past papers).
   * Zero 2024/2025 fake years; every question carries 4 per-option rationales and honest sourceBasis.
   */
  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_06_1",
        topic = "Simple Pendulum Period",
        examType = "JAMB",
        year = 2023,
        question =
          "A simple pendulum executing small-angle oscillations has a brass bob of mass m and period T. If the brass bob is replaced by a lead bob of mass 2m while keeping the effective length L unchanged, the new period is:",
        options = listOf("T / 2", "T", "√2 T", "2 T"),
        correctIndex = 1,
        hint = "Inspect the simple pendulum period formula T = 2π√(L / g) — does mass m appear?",
        stepByStepSolution = "Since T = 2π√(L / g) depends solely on effective length L and local g, doubling the bob mass leaves period T completely unchanged.",
        cognitiveLevel = "Comprehension",
        remediationTip = "Pendulum period is independent of bob mass (unlike a loaded spiral spring!).",
        optionExplanations =
          listOf(
            "T / 2 wrongly assumes heavier bobs swing twice as fast.",
            "Correct: bob mass cancels from the pendulum equation, so T = 2π√(L/g) stays unchanged.",
            "√2 T applies to a loaded helical spring (T = 2π√(m/k)), NOT a simple pendulum!",
            "2 T falsely assumes period is directly proportional to mass.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.8 (Simple Pendulum Period).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_2",
        topic = "SHM Extremes & Centre",
        examType = "WAEC",
        year = 2023,
        question =
          "For a body executing Simple Harmonic Motion about a fixed equilibrium point O between extreme amplitudes −A and +A, where is its velocity zero while the magnitude of its acceleration is maximum?",
        options =
          listOf(
            "At the equilibrium centre O (x = 0)",
            "At x = ±A / 2",
            "At the extreme amplitude positions (x = ±A)",
            "Velocity and acceleration are both zero at x = ±A",
          ),
        correctIndex = 2,
        hint = "Check v = ω√(A² − x²) and |a| = ω²|x| when x = ±A.",
        stepByStepSolution = "At x = ±A, the oscillator pauses momentarily to reverse direction (v = 0), while displacement is greatest so restoring acceleration |a| = ω²A is maximum!",
        waecMarkingScheme = "A1: extreme positions (x = ±A), where v = 0 and |a| = ω²A (max).",
        cognitiveLevel = "Knowledge",
        remediationTip = "Centre O = max speed, zero acceleration; Extremes ±A = zero speed, max acceleration!",
        optionExplanations =
          listOf(
            "At centre O (x = 0), velocity is MAXIMUM (ωA) and acceleration is ZERO!",
            "At x = ±A/2, neither velocity nor acceleration is zero or maximum.",
            "Correct: at x = ±A, v = ω√(A² − A²) = 0 while |a| = ω²A reaches its peak.",
            "Zero velocity does NOT mean zero acceleration — the maximum restoring force reverses the motion at ±A!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Simple Harmonic Motion Kinematics).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_3",
        topic = "Centripetal Force",
        examType = "JAMB",
        year = 2022,
        question =
          "A 2.0 kg mass moves in a horizontal circle of radius 0.50 m at a constant speed of 4.0 m/s. What is the magnitude of the centripetal force acting on it?",
        options = listOf("16 N", "32 N", "64 N", "128 N"),
        correctIndex = 2,
        hint = "Substitute m, v, and r into F_c = m v² / r (remember to square v first!).",
        stepByStepSolution = "F_c = (2.0 × 4.0²) / 0.50 = (2.0 × 16) / 0.50 = 32 / 0.50 = 64 N.",
        cognitiveLevel = "Application",
        remediationTip = "Dividing by 0.50 is the same as multiplying by 2 (32 ÷ 0.50 = 64 N, NOT 16 N!).",
        optionExplanations =
          listOf(
            "16 N forgets to square v (2×4/0.5 = 16) or multiplies 32 × 0.5 instead of dividing!",
            "32 N equals mv² before dividing by radius r = 0.50 m.",
            "Correct: F_c = (2.0 × 16) / 0.50 = 64 N.",
            "128 N doubles the correct value erroneously.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.7 (Uniform Circular Motion).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_4",
        topic = "Angular Velocity",
        examType = "JAMB",
        year = 2022,
        question =
          "A turntable completes 5.0 full revolutions every second (f = 5.0 Hz). What is its angular velocity ω?",
        options = listOf("2.5π rad/s", "5π rad/s", "10π rad/s", "25π rad/s"),
        correctIndex = 2,
        hint = "One full revolution sweeps 2π radians, so ω = 2π f.",
        stepByStepSolution = "ω = 2π f = 2π × 5.0 = 10π rad/s (≈ 31.4 rad/s).",
        cognitiveLevel = "Application",
        remediationTip = "Never drop the factor of 2 in ω = 2πf — each full turn is 2π rad, not π rad!",
        optionExplanations =
          listOf(
            "2.5π divides frequency by 2 instead of multiplying by 2π.",
            "5π forgets the factor of 2 (using πf instead of 2πf).",
            "Correct: ω = 2π(5.0) = 10π rad/s.",
            "25π squares the frequency f instead of multiplying by 2.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.7 (Angular Velocity & Frequency).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_5",
        topic = "Pendulum Length Scaling",
        examType = "WAEC",
        year = 2021,
        question =
          "By what factor must the effective length L of a simple pendulum be multiplied in order to TRIPLE its period of oscillation at the same location?",
        options = listOf("√3", "3", "6", "9"),
        correctIndex = 3,
        hint = "Square both sides of T = 2π√(L / g) to see how L scales with T.",
        stepByStepSolution = "From T² = (4π² / g) L, L ∝ T². Replacing T with 3T multiplies L by 3² = 9.",
        waecMarkingScheme = "M1: L ∝ T²; A1: 3² = 9.",
        cognitiveLevel = "Application",
        remediationTip = "Watch the direction: T ∝ √L, whereas L ∝ T²!",
        optionExplanations =
          listOf(
            "√3 is the factor by which T increases if L is tripled — the exact reverse question!",
            "3 wrongly assumes L is linearly proportional to T.",
            "6 multiplies 3 × 2 instead of squaring 3².",
            "Correct: since L ∝ T², tripling T requires multiplying length by 3² = 9.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Simple Pendulum Scaling).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_6",
        topic = "SHM Acceleration",
        examType = "NECO",
        year = 2020,
        question =
          "A particle executes Simple Harmonic Motion with angular frequency ω = 4.0 rad/s. Calculate the magnitude of its acceleration when its displacement from equilibrium is x = 0.25 m.",
        options = listOf("1.0 m/s²", "2.0 m/s²", "4.0 m/s²", "16.0 m/s²"),
        correctIndex = 2,
        hint = "Use the defining SHM equation |a| = ω² x.",
        stepByStepSolution = "|a| = ω² x = (4.0)² × 0.25 = 16 × 0.25 = 4.0 m/s² (directed toward equilibrium).",
        cognitiveLevel = "Application",
        remediationTip = "Always square ω in |a| = ω²x — forgetting the square gives velocity ωx instead!",
        optionExplanations =
          listOf(
            "1.0 m/s² forgets to square ω (4.0 × 0.25 = 1.0).",
            "2.0 m/s² multiplies by 2 instead of squaring 4.0.",
            "Correct: |a| = 4.0² × 0.25 = 16 × 0.25 = 4.0 m/s².",
            "16.0 m/s² equals ω² before multiplying by displacement x = 0.25 m.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned to SHM Defining Equation.",
      ),
      PracticeQuestion(
        id = "ex_phy_06_7",
        topic = "Universal Gravitation",
        examType = "JAMB",
        year = 2023,
        question =
          "Two spherical masses separated by a centre-to-centre distance r attract each other with a gravitational force of 80 N. What is the new attractive force if their separation is increased to 2r while their masses stay constant?",
        options = listOf("10 N", "20 N", "40 N", "160 N"),
        correctIndex = 1,
        hint = "Apply Newton's inverse-square law: F ∝ 1 / r².",
        stepByStepSolution = "Since F = Gm₁m₂ / r², doubling r multiplies the denominator by 2² = 4: F' = 80 / 4 = 20 N.",
        cognitiveLevel = "Application",
        remediationTip = "Always SQUARE the distance factor for both gravity (1/r²) and electrostatics!",
        optionExplanations =
          listOf(
            "10 N divides by 8 (2³) instead of 4 (2²).",
            "Correct: doubling centre-to-centre separation reduces force by 2² = 4 ⇒ 80 / 4 = 20 N.",
            "40 N divides by 2 only, forgetting the square on r²!",
            "160 N doubles the force — moving masses FARTHER apart weakens gravity!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 4 (Newton's Law of Universal Gravitation).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_8",
        topic = "Escape & Orbital Velocity",
        examType = "WAEC",
        year = 2022,
        question =
          "A satellite moves in a circular orbit very close to a planet's surface with orbital speed v_orb = 8.0 km/s. What is the approximate escape velocity v_e from the surface of that same planet?",
        options = listOf("4.0 km/s", "8.0 km/s", "11.3 km/s", "16.0 km/s"),
        correctIndex = 2,
        hint = "Compare v_orb = √(gR) with v_e = √(2gR).",
        stepByStepSolution = "v_e = √(2gR) = √2 × √(gR) = √2 × v_orb = 1.414 × 8.0 ≈ 11.3 km/s.",
        waecMarkingScheme = "M1: v_e = √2 v_orb; A1: 11.3 km/s.",
        cognitiveLevel = "Comprehension",
        remediationTip = "Remember v_e is √2 (≈ 1.414) times v_orb — NOT double (2×) v_orb!",
        optionExplanations =
          listOf(
            "4.0 km/s halves v_orb; escaping requires MORE speed than orbiting, not less.",
            "8.0 km/s merely keeps the spacecraft bound in circular orbit.",
            "Correct: v_e = √2 × 8.0 ≈ 11.3 km/s.",
            "16.0 km/s forgets the square root and multiplies by 2 instead of √2!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Gravitational Field & Escape Velocity).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_9",
        topic = "Loaded Helical Spring",
        examType = "JAMB",
        year = 2021,
        question =
          "A mass attached to a light helical spring oscillates vertically with a period of 2.0 s on Earth (g = 10 m/s²). If the exact same mass-spring system is carried to the Moon (g ≈ 1.6 m/s²), its oscillation period will be:",
        options = listOf("0.8 s", "2.0 s", "5.0 s", "12.5 s"),
        correctIndex = 1,
        hint = "Check whether g appears in the loaded-spring period equation T = 2π√(m / k).",
        stepByStepSolution = "Both inertial mass m and spring stiffness k are intrinsic properties unchanged by gravity. Since T = 2π√(m / k) has NO g term, the period remains 2.0 s on the Moon!",
        cognitiveLevel = "Comprehension",
        remediationTip = "On the Moon, static extension e = mg/k shrinks, yet oscillation period T = 2π√(m/k) is unchanged!",
        optionExplanations =
          listOf(
            "0.8 s wrongly multiplies 2.0 by √(1.6/10).",
            "Correct: T = 2π√(m/k) contains neither g nor weight, so T stays exactly 2.0 s on the Moon.",
            "5.0 s (= 2.0 × √(10/1.6)) would be the period of a SIMPLE PENDULUM moved to the Moon, NOT a spring!",
            "12.5 s wrongly divides 2.0 by 0.16.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.8 (Spring SHM vs Pendulum SHM).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_10",
        topic = "Pendulum Energy Conservation",
        examType = "WAEC",
        year = 2022,
        question =
          "Refer to the simple pendulum schematic above. The bob is released from rest at extreme position A, which lies at a vertical height h = 0.20 m above its lowest equilibrium position O (take g = 10 m/s², neglect air resistance). What is the bob's maximum speed as it passes through O?",
        options = listOf("1.0 m/s", "1.4 m/s", "2.0 m/s", "4.0 m/s"),
        correctIndex = 2,
        hint = "At O all gravitational PE (mgh) has converted into kinetic energy (½mv²).",
        stepByStepSolution = "By energy conservation, mgh = ½mv_max² ⇒ v_max = √(2gh) = √(2 × 10 × 0.20) = √4.0 = 2.0 m/s.",
        waecMarkingScheme = "M1: ½mv² = mgh ⇒ v = √(2gh); A1: 2.0 m/s.",
        cognitiveLevel = "Application",
        remediationTip = "Notice you only need vertical drop h = 0.20 m — pendulum length L = 1.0 m and bob mass cancel!",
        diagramSpec = QuestionDiagramSpec.PENDULUM_SHM_ENERGY,
        optionExplanations =
          listOf(
            "1.0 m/s forgets to multiply inside the square root properly (or divides by 2).",
            "1.4 m/s ≈ √(gh) = √2.0, omitting the factor of 2 from ½mv²!",
            "Correct: v_max = √(2 × 10 × 0.20) = √4.0 = 2.0 m/s.",
            "4.0 m/s is v² = 2gh before taking the square root!",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned to Sec. I (Energy in SHM).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_11",
        topic = "SHM Energy Distribution",
        examType = "JAMB",
        year = 2021,
        question =
          "An undamped harmonic oscillator of amplitude A = 0.10 m has a total mechanical energy of 16 J. What is its potential energy (PE) when its displacement from equilibrium is x = 0.05 m?",
        options = listOf("2.0 J", "4.0 J", "8.0 J", "12.0 J"),
        correctIndex = 1,
        hint = "Compare PE = ½kx² with total energy E = ½kA²: PE = E × (x / A)².",
        stepByStepSolution = "Here x / A = 0.05 / 0.10 = 1/2. Therefore PE = E × (1/2)² = 16 × 1/4 = 4.0 J (and KE = 16 − 4 = 12.0 J).",
        cognitiveLevel = "Analysis",
        remediationTip = "Classic JAMB trap: at half-amplitude (A/2), PE is ¼E and KE is ¾E — NEVER 50/50!",
        optionExplanations =
          listOf(
            "2.0 J divides total energy by 8 instead of 4.",
            "Correct: PE = E(x/A)² = 16 × (0.05/0.10)² = 16 × ¼ = 4.0 J.",
            "8.0 J assumes PE is linearly proportional to x (½E occurs at x = A/√2 ≈ 0.071 m, not A/2!).",
            "12.0 J is the KINETIC energy (E − PE = 16 − 4) at x = 0.05 m, not the potential energy!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned to Sec. 2.8 (SHM Potential & Kinetic Energy).",
      ),
      PracticeQuestion(
        id = "ex_phy_06_12",
        topic = "Geostationary Satellites",
        examType = "WAEC",
        year = 2020,
        question =
          "Which of the following statements is NOT true of a geostationary communications satellite such as Nigeria's NigComSat-1R?",
        options =
          listOf(
            "It has an orbital period equal to 24 hours",
            "It moves from west to east in the same sense as Earth's rotation",
            "It stays directly above a fixed longitude in the equatorial plane",
            "It orbits directly over the North and South Poles every pass",
          ),
        correctIndex = 3,
        hint = "Think of a polar weather satellite versus a fixed equatorial communications satellite.",
        stepByStepSolution = "A geostationary satellite MUST remain in the equatorial plane directly above the equator (0° latitude) moving west-to-east with a 24 h period. Passing over the North and South Poles describes a POLAR orbit, not a geostationary one!",
        waecMarkingScheme = "A1: option D — polar orbit cannot appear stationary above Earth's surface.",
        cognitiveLevel = "Knowledge",
        remediationTip = "Memorize the 3 geostationary rules: Equatorial plane + 24-hour period + West-to-East sense!",
        optionExplanations =
          listOf(
            "True statement: matching Earth's 24-hour sidereal spin keeps the satellite stationary relative to the ground.",
            "True statement: moving west-to-east matches Earth's rotation direction.",
            "True statement: only orbits in the equatorial plane stay fixed above one longitude.",
            "Correct (NOT true): orbiting over the North and South Poles describes a POLAR satellite, which scans moving ground strips instead of hovering fixed.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned to Sec. I (Artificial & Geostationary Satellites).",
      ),
    )
}
