package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 10 (Waves, Standing Harmonics, Sound & Resonance).
 */
internal object PhysicsTopic10WavesSoundPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Extracting All Parameters from a Progressive Wave Equation",
        examSource = "WAEC WASSCE-Style Worked Problem (Foundation)",
        problemStatement =
          "A transverse progressive wave travelling along a rope is represented by y = 0.05 sin(20πt − 0.4πx), where y and x are in metres and t is in seconds. Determine (a) amplitude A, (b) frequency f and period T, (c) wavelength λ, (d) wave speed v and travel direction, and (e) phase difference between two points 1.25 m apart.",
        steps =
          listOf(
            "Step 1 — Write the standard form directly above: y = A sin(2πft − 2πx / λ).",
            "Step 2 — (a) Match amplitude: A = 0.05 m (5.0 cm).",
            "Step 3 — (b) Match coefficient of t (M1): 2πf = 20π ⇒ f = 10 Hz. Period T = 1 / f = 1 / 10 = 0.10 s.",
            "Step 4 — (c) Match coefficient of x (M1): 2π / λ = 0.4π ⇒ λ = 2 / 0.4 = 5.0 m.",
            "Step 5 — (d) Wave speed v = f λ = 10 × 5.0 = 50 m s⁻¹ (quick JAMB check: ω/k = 20π / 0.4π = 50 m s⁻¹). Opposite signs (t minus x) mean travel in the +x (positive) direction.",
            "Step 6 — (e) Phase difference φ = (2π / λ) Δx = (2π / 5.0) × 1.25 = π / 2 rad (90°).",
          ),
        finalAnswer = "A = 0.05 m | f = 10 Hz (T = 0.10 s) | λ = 5.0 m | v = 50 m s⁻¹ (+x) | φ = π/2 rad",
        examinerTrap =
          "Equating 0.4π directly to λ instead of 2π/λ, or forgetting that opposite signs (−) signify positive +x propagation!",
      ),
      WorkedExample(
        title = "Sonar Depth, Two-Cliff Echoes & Temperature Scaling of Sound",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem",
        problemStatement =
          "(a) A research vessel sends an ultrasound sonar pulse vertically downward and receives the seabed echo 0.80 s later (v_sea = 1,500 m s⁻¹). Find the ocean depth. (b) A hiker between two parallel vertical cliffs claps once and hears echoes after 1.2 s and 1.8 s (v_air = 340 m s⁻¹). Find the cliff separation. (c) If sound speed in dry air is 330 m s⁻¹ at 0°C, at what Celsius temperature does it double to 660 m s⁻¹?",
        steps =
          listOf(
            "Step 1 — (a) Sonar makes a round trip (down + up): d = (v × t) / 2 = (1,500 × 0.80) / 2 = 1,200 / 2 = 600 m.",
            "Step 2 — (b) Total distance between cliffs D = d₁ + d₂ = v(t₁ + t₂) / 2 = 340 × (1.2 + 1.8) / 2 = 340 × 1.5 = 510 m.",
            "Step 3 — (c) Speed of sound in gas obeys v ∝ √T with T strictly in KELVIN! T₁ = 0 + 273 = 273 K.",
            "Step 4 — (v₂ / v₁)² = T₂ / T₁ ⇒ (660 / 330)² = 2² = 4 ⇒ T₂ = 4 × 273 = 1,092 K.",
            "Step 5 — Convert back to Celsius (A1): θ₂ = 1,092 − 273 = 819°C.",
          ),
        finalAnswer = "(a) 600 m   |   (b) 510 m   |   (c) 819°C (1,092 K)",
        examinerTrap =
          "Doubling Celsius temperature instead of Kelvin in part (c), or forgetting to divide echo time by 2!",
      ),
      WorkedExample(
        title = "Sonometer Stretched Wire: Wave Speed, Fundamental & Overtones",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "A uniform steel sonometer wire of length 0.50 m and total mass 2.0 g is stretched under a tension of 160 N. Calculate (a) its mass per unit length μ, (b) the speed of transverse waves along the wire, and (c) its fundamental frequency, first overtone, and second overtone.",
        steps =
          listOf(
            "Step 1 — Convert total mass strictly to kilograms: m = 2.0 g = 2.0 × 10⁻³ kg.",
            "Step 2 — (a) Linear mass density μ = m / L = (2.0 × 10⁻³) / 0.50 = 4.0 × 10⁻³ kg m⁻¹.",
            "Step 3 — (b) Transverse wave speed (M1): v = √(T / μ) = √(160 / 4.0 × 10⁻³) = √(40,000) = 200 m s⁻¹.",
            "Step 4 — (c) Fundamental frequency (1st harmonic): f₀ = v / (2L) = 200 / (2 × 0.50) = 200 / 1.0 = 200 Hz.",
            "Step 5 — Stretched string produces all integer harmonics: 1st overtone (2nd harmonic) = 2 × 200 = 400 Hz; 2nd overtone (3rd harmonic) = 3 × 200 = 600 Hz.",
          ),
        finalAnswer = "μ = 4.0 × 10⁻³ kg m⁻¹ | v = 200 m s⁻¹ | f₀ = 200 Hz, f₁ = 400 Hz, f₂ = 600 Hz",
        examinerTrap =
          "Plugging total mass 2.0 g directly into √(T/m) instead of dividing by wire length L and converting grams to kg!",
      ),
      WorkedExample(
        title = "Closed vs Open Organ Pipe Harmonics Comparison",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "A pipe closed at one end is 0.25 m long and air transmits sound at 340 m s⁻¹ (neglect end correction). Find (a) its fundamental frequency, first overtone, and second overtone, and (b) the length and first overtone of an OPEN pipe emitting the exact same fundamental frequency.",
        steps =
          listOf(
            "Step 1 — (a) Closed pipe fundamental: f₀ = v / (4L_c) = 340 / (4 × 0.25) = 340 / 1.0 = 340 Hz.",
            "Step 2 — Closed pipe emits ODD harmonics only (1, 3, 5...): 1st overtone (3rd harmonic) = 3 × 340 = 1,020 Hz; 2nd overtone (5th harmonic) = 5 × 340 = 1,700 Hz.",
            "Step 3 — (b) For open pipe fundamental = 340 Hz: f₀ = v / (2L_o) ⇒ L_o = 340 / (2 × 340) = 0.50 m (confirming L_o = 2 L_c!).",
            "Step 4 — Open pipe emits ALL harmonics: its 1st overtone (2nd harmonic) = 2 × 340 = 680 Hz.",
          ),
        finalAnswer = "(a) 340 Hz, 1,020 Hz, 1,700 Hz   |   (b) L_o = 0.50 m, 1st overtone = 680 Hz",
        examinerTrap =
          "Multiplying a closed pipe's f₀ by 2 for its first overtone! Always verify open (1, 2, 3...) vs closed (1, 3, 5...).",
      ),
      WorkedExample(
        title = "WAEC Paper 3 Resonance Tube: Speed of Sound & End Correction",
        examSource = "WAEC WASSCE Paper 2 / Paper 3 Distinction Problem",
        problemStatement =
          "In a resonance tube experiment using a 425 Hz tuning fork, the first loudest resonance occurs when the air column length is 18.5 cm and the second resonance occurs at 58.5 cm. Calculate (a) the wavelength of sound, (b) the speed of sound in the laboratory air, (c) the end correction c, and (d) the approximate internal diameter of the tube (c ≈ 0.3 d).",
        steps =
          listOf(
            "Step 1 — Write both resonance equations: l₁ + c = λ / 4  (eq. 1)  and  l₂ + c = 3λ / 4  (eq. 2).",
            "Step 2 — (a) Subtract (eq. 1) from (eq. 2) to eliminate c: l₂ − l₁ = λ / 2 = 58.5 − 18.5 = 40.0 cm = 0.40 m ⇒ λ = 2 × 0.40 = 0.80 m.",
            "Step 3 — (b) Speed of sound: v = f λ = 425 × 0.80 = 340 m s⁻¹.",
            "Step 4 — (c) End correction: c = (l₂ − 3 l₁) / 2 = (58.5 − 3 × 18.5) / 2 = (58.5 − 55.5) / 2 = 3.0 / 2 = 1.5 cm. Verify: l₁ + c = 20.0 cm = 80/4 cm ✓ and l₂ + c = 60.0 cm = 3 × 20 cm ✓!",
            "Step 5 — (d) Approximate internal diameter: d ≈ c / 0.3 = 1.5 / 0.3 = 5.0 cm.",
          ),
        finalAnswer = "λ = 0.80 m | v = 340 m s⁻¹ | c = 1.5 cm | d ≈ 5.0 cm",
        examinerTrap =
          "Using v = 4 f l₁ = 4 × 425 × 0.185 = 314.5 m s⁻¹, which ignores the 1.5 cm end correction and introduces a 7.5% error!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A uniform acoustic guitar string of vibrating length 0.60 m emits a fundamental note of 250 Hz when stretched under a tension of 36 N. Calculate (a) the speed of transverse waves on the string, (b) the linear mass density μ of the string (in kg m⁻¹ and g m⁻¹), and (c) the new tension required to tune the SAME vibrating length up to 375 Hz.",
      difficulty = "WAEC Paper 2 Standard",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1: For the fundamental mode of a string fixed at both ends, λ₁ = 2L. Then wave speed v = f₀ λ₁ = 2 L f₀.",
          "Hint 2: Rearrange v = √(T / μ) by squaring both sides to isolate μ = T / v² (remember 1 kg m⁻¹ = 1,000 g m⁻¹).",
          "Hint 3: For part (c), length and μ are unchanged so f ∝ √T ⇒ T₂ / T₁ = (f₂ / f₁)².",
        ),
      expectedApproach =
        "Compute v₁ = 2 L f₀, square to find μ = T₁ / v₁², and scale tension quadratically via T₂ = T₁ (f₂ / f₁)².",
      completeSolution =
        "(a) Fundamental wavelength λ₁ = 2L = 2 × 0.60 = 1.20 m. Wave speed v₁ = f₀ λ₁ = 250 × 1.20 = 300 m s⁻¹.\n" +
          "(b) Linear mass density μ = T₁ / v₁² = 36 / (300)² = 36 / 90,000 = 4.0 × 10⁻⁴ kg m⁻¹ (= 0.40 g m⁻¹).\n" +
          "(c) Since f ∝ √T at fixed L and μ: T₂ = T₁ × (f₂ / f₁)² = 36 × (375 / 250)² = 36 × (3 / 2)² = 36 × (9 / 4) = 81 N.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Ship Sonar Bathymetry & Hospital Prenatal Ultrasound",
        industryDomain = "Marine Navigation & Healthcare",
        narrative =
          "Dredging survey vessels along the Lagos channel and Niger Delta estuaries transmit ultrasound pulses (> 20 kHz) straight into seawater (v ≈ 1,500 m s⁻¹) and time returning echoes to map silt bars safely using d = vt/2. Inside maternity wards across Nigeria, diagnostic ultrasound probes bounce megahertz longitudinal waves off foetal tissue boundaries without ionising X-ray radiation—and Doppler ultrasound even measures foetal heartbeat and arterial blood speed!",
        examConnection =
          "Connects ultrasonic frequency range (> 20 kHz), round-trip echo formula d = vt/2, reflection at density boundaries, and the Doppler effect.",
      ),
      RealLifeScenario(
        title = "Nigerian Musical Heritage: Talking Drum, Kakaki, Goje & Acoustic Guitar",
        industryDomain = "Acoustics & Cultural Engineering",
        narrative =
          "Every traditional Nigerian instrument embodies standing-wave physics! Squeezing the leather tension cords of a Yoruba talking drum (gangan) increases membrane tension T, raising pitch smoothly to mimic tonal speech. The long brass Hausa kakaki functions as a wind-column harmonic resonator; the single-string goje relies on f ∝ (1/L)√(T/μ) amplified by its hollow calabash resonance chamber (forced vibrations).",
        examConnection =
          "Maps directly to WAEC classification of musical instruments (wind, stringed, percussion), Mersenne's laws, forced vibration boxes, and timbre/overtones.",
      ),
      RealLifeScenario(
        title = "Acoustic Engineering of Lecture Theatres & Worship Auditoriums",
        industryDomain = "Architectural Acoustics",
        narrative =
          "Bare plastered concrete auditoriums suffer severe reverberation where overlapping wall reflections smear spoken words into an unintelligible roar. Acoustical engineers install perforated ceiling tiles, heavy fabric drapes, wooden diffusers, carpets, and cushioned chairs—absorbing excess sound energy so reverberation time drops into the crisp ~0.8–1.2 s speech zone (notice also why an empty hall echoes far louder than one packed with students!).",
        examConnection =
          "Frequently asked in WAEC Paper 2 distinguishing echo from reverberation and listing three practical ways to reduce reverberation.",
      ),
      RealLifeScenario(
        title = "Polaroid Sunglasses on Sunlit Highways & Night-Time Sound Carry",
        industryDomain = "Optics, Transport Safety & Meteorology",
        narrative =
          "Sunlight reflecting off rain-slicked expressways or lagoon water becomes strongly horizontally plane-polarized, creating harsh blinding glare. Drivers wear Polaroid sunglasses with vertically oriented transmission axes to block that horizontal glare cleanly while letting useful vertical components through. Meanwhile, along quiet rural stretches after dusk, cool air settles near the ground beneath warmer air aloft—refracting distant town sounds and vehicle horns downward so they carry kilometres farther at night than at noon.",
        examConnection =
          "Illustrates polarization by reflection (exclusive to transverse waves) and atmospheric refraction of longitudinal sound waves.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Waves carry water or air particles permanently forward from the source to the receiver.",
        whyStudentsBelieveIt = "Seeing ocean breakers crash on a beach or hearing loud wind makes motion look like bulk travel.",
        correctUnderstanding = "A travelling wave transfers ENERGY and momentum forward, while each medium particle merely oscillates back and forth about its fixed mean position (like a floating cork bobbing up and down).",
        avoidanceRule = "Energy travels at v = fλ; medium particles stay oscillating locally around equilibrium.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Sound travels slower in solids than in air, or travels faster when air pressure increases at constant temperature.",
        whyStudentsBelieveIt = "Assuming thick solid walls 'block' sound and denser high-pressure air pushes waves faster.",
        correctUnderstanding = "Walls reflect most airborne sound at the air–wall boundary, yet sound INSIDE solid steel travels ~15× faster (~5,000 m/s) than in air (~340 m/s) due to huge elastic stiffness. In air at constant T, doubling P doubles ρ too, so v = √(γP/ρ) stays UNCHANGED!",
        avoidanceRule = "Remember: v_solid > v_liquid > v_gas; in air, v depends on √T(K) and humidity—NOT pressure!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "When a wave refracts into a slower medium (deep → shallow water), its frequency drops.",
        whyStudentsBelieveIt = "Confusing v = fλ so students shrink both f and λ when v drops.",
        correctUnderstanding = "Frequency f is set solely by the vibrating source and NEVER changes during reflection, refraction, or diffraction. When speed v drops, wavelength λ drops in the exact same proportion (λ₁/λ₂ = v₁/v₂).",
        avoidanceRule = "Lock f constant across every boundary; let λ follow v!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The first overtone of a closed organ pipe is 2f₀ (twice the fundamental).",
        whyStudentsBelieveIt = "Over-generalising the open-pipe / stretched-string rule (1st overtone = 2f₀) to closed pipes.",
        correctUnderstanding = "Because a closed pipe requires a Node at one end and an Antinode at the other, ALL even harmonics are physically impossible! Its harmonics are f₀, 3f₀, 5f₀... so its 1st overtone is the 3rd harmonic (3f₀)!",
        avoidanceRule = "Closed pipe → ODD only (1, 3, 5...); Open pipe & String → ALL (1, 2, 3...).",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Port Sonar Survey, Auditorium Acoustics & Speed-of-Sound Audit",
      format = "Applied Acoustics & Hydrographic Investigation (3 Verified Checks)",
      nigerianScenario =
        "You are supporting a coastal engineering team evaluating three acoustic deliverables around Lagos: (1) a sonar bathymetry depth reading in the Tin Can Island shipping channel, (2) a laboratory resonance-tube check calibrating the speed of sound and pipe end correction in warm ambient air, and (3) an acoustic retrofit plan eliminating muddy reverberation inside a 600-seat university lecture hall.",
      stages =
        listOf(
          "Compute true channel water depth from the round-trip ultrasonic sonar echo time.",
          "Calculate local speed of sound v and tube end correction c from two successive resonance-tube lengths.",
          "Specify sound-absorbing architectural treatments to curb excessive reverberation without muting the lecturer.",
        ),
      rubricCriteria =
        listOf(
          "Correct factor-of-2 round-trip division in sonar depth measurement (d = vt/2).",
          "Accurate elimination of end correction via two-resonance subtraction v = 2f(l₂ − l₁) and calculation of c = (l₂ − 3l₁)/2.",
          "Clear distinction between echo and reverberation plus scientifically valid acoustic absorption measures.",
        ),
      modelResponse =
        "• Channel Sonar Depth: Echo return time t = 0.032 s in seawater (v = 1,500 m s⁻¹). Depth d = (v × t) / 2 = (1,500 × 0.032) / 2 = 48.0 / 2 = 24.0 m — deep enough for Panamax cargo vessels.\n" +
          "• Lab Resonance Tube: With f = 500 Hz, l₁ = 16.2 cm, l₂ = 50.6 cm: l₂ − l₁ = 34.4 cm = 0.344 m ⇒ λ = 0.688 m ⇒ v = fλ = 500 × 0.688 = 344 m s⁻¹ (matching warm ~22°C lab air). End correction c = (50.6 − 3 × 16.2) / 2 = (50.6 − 48.6) / 2 = 1.0 cm.\n" +
          "• Auditorium Retrofit: Bare concrete creates prolonged overlapping reflections (reverberation). Lining rear/side walls with perforated acoustic panels, heavy curtains, carpeting aisles, and fitting upholstered seats absorbs excess acoustic energy, restoring crisp speech clarity.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_10_1",
            criterionTitle = "Port Channel Sonar Depth",
            prompt =
              "A hydrographic vessel emits a 40 kHz sonar pulse vertically downward in seawater (v = 1,500 m s⁻¹) and detects the seabed echo 0.032 s later. What is the channel depth?",
            options = listOf("12.0 m", "24.0 m", "48.0 m", "96.0 m"),
            correctIndex = 1,
            feedback = "Round-trip path 2d = 1,500 × 0.032 = 48.0 m, so channel depth d = 48.0 / 2 = 24.0 m.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_10_2",
            criterionTitle = "Resonance Tube Calibration & End Correction",
            prompt =
              "Using a 500 Hz tuning fork in the warm Lagos lab, resonance occurs at l₁ = 16.2 cm and l₂ = 50.6 cm. Determine the calibrated speed of sound v and tube end correction c.",
            options = listOf(
              "v = 324 m s⁻¹, c = 0.0 cm",
              "v = 344 m s⁻¹, c = 1.0 cm",
              "v = 344 m s⁻¹, c = 2.0 cm",
              "v = 172 m s⁻¹, c = 1.0 cm",
            ),
            correctIndex = 1,
            feedback = "v = 2f(l₂ − l₁) = 2 × 500 × (0.506 − 0.162) = 344 m s⁻¹; end correction c = (50.6 − 3 × 16.2) / 2 = 1.0 cm.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_10_3",
            criterionTitle = "Lecture Hall Reverberation Mitigation",
            prompt =
              "Speech inside a bare concrete 600-seat hall sounds booming and garbled because repeated reflections blend together. Which retrofit properly fixes the acoustic defect?",
            options = listOf(
              "Polishing concrete walls with glossy marble tiles to speed up reflections",
              "Adding perforated acoustic ceiling tiles, heavy wall drapes, aisle carpets, and upholstered seats to absorb excess sound",
              "Removing all doors and installing metal mirror sheets along the back wall",
              "Raising the loudspeaker frequency into the ultrasonic range (> 25 kHz)",
            ),
            correctIndex = 1,
            feedback = "Soft porous materials dissipate acoustic wave energy as tiny amounts of heat, reducing overlapping reflections (reverberation) and clarifying speech.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Waves transport energy without moving the medium permanently (v = fλ). Progressive equation y = A sin(ωt ± kx) captures space & time; frequency f NEVER changes on reflection, refraction, or diffraction. Only transverse waves polarize. Closed pipes allow odd harmonics (v/4L); open pipes and strings allow all harmonics (v/2L).",
      symbolLegend =
        listOf(
          "v = fλ — Wave speed (m s⁻¹); f in Hz, λ in m, T = 1/f (s)",
          "ω = 2πf (rad s⁻¹), k = 2π/λ (rad m⁻¹) ⇒ v = ω / k",
          "φ = (2π/λ)Δx — Phase difference in radians (360°Δx/λ in degrees)",
          "I = P / (4πr²) — Sound intensity (W m⁻²); I ∝ A² and I ∝ 1/r²",
          "f_beat = |f₁ − f₂| — Beats per second (wax lowers f; filing raises f)",
          "μ = m / L — Linear mass density of wire (kg m⁻¹); f_n = (n/2L)√(T/μ)",
          "c ≈ 0.3 d — Pipe end correction; v = 2f(l₂ − l₁), c = (l₂ − 3l₁)/2",
        ),
      commonTraps =
        listOf(
          "n consecutive crests span (n − 1)λ; n consecutive nodes span (n − 1)(λ/2)!",
          "Opposite signs in (ωt − kx) mean +x travel; same signs (ωt + kx) mean −x travel.",
          "Sound speed in air is INDEPENDENT of pressure at constant T, and scales with √T in KELVIN!",
          "Echo uses d = vt/2 (round trip); thunder after lightning uses d = vt (one way).",
          "Closed pipe 1st overtone = 3f₀ (NOT 2f₀!); open pipe & string 1st overtone = 2f₀.",
          "Sound CANNOT be polarized because it is longitudinal!",
        ),
      memoryAid =
        "P-F, L-A, Q-O (Pitch→Freq, Loudness→Amp, Quality→Overtones) • CLOSED = ODD (1,3,5) • OPEN = ALL (1,2,3) • WAX WEIGHS DOWN (f ↓), FILE FLIES UP (f ↑)!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_10_1",
        topic = "Wave Equation",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question = "An FM radio station in Lagos broadcasts at 100 MHz (1.0 × 10⁸ Hz). Taking the speed of electromagnetic waves as 3.0 × 10⁸ m s⁻¹, calculate the wavelength of the signal.",
        options = listOf("0.33 m", "3.0 m", "30 m", "300 m"),
        correctIndex = 1,
        hint = "Rearrange c = f λ to solve for λ = c / f.",
        stepByStepSolution =
          "λ = c / f = (3.0 × 10⁸) / (1.0 × 10⁸) = 3.0 m.",
        optionExplanations =
          listOf(
            "Incorrect — inverts the formula (f / c = 1/3 = 0.33 m).",
            "Correct — (3.0 × 10⁸) ÷ (1.0 × 10⁸) = 3.0 m.",
            "Incorrect — power-of-ten slip (uses 10⁷ Hz instead of 10⁸ Hz).",
            "Incorrect — power-of-ten slip (uses 10⁶ Hz = 1 MHz instead of 100 MHz).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 14 (v = fλ & EM waves).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_2",
        topic = "Polarization",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Recall",
        question = "Which wave property definitively distinguishes transverse waves (such as light) from longitudinal waves (such as sound in air)?",
        options = listOf("Reflection", "Refraction", "Polarization", "Diffraction"),
        correctIndex = 2,
        hint = "Think which process restricts sideways vibrations to a single perpendicular plane.",
        stepByStepSolution =
          "Both transverse and longitudinal waves undergo reflection, refraction, diffraction, and interference. ONLY transverse waves can be plane-polarized because their vibrations occur perpendicular to the direction of propagation.",
        waecMarkingScheme = "A1: Polarization.",
        optionExplanations =
          listOf(
            "Incorrect — both light (mirrors) and sound (echoes) reflect cleanly.",
            "Incorrect — both light (lenses) and sound (day/night air layers) undergo refraction.",
            "Correct — polarization is exclusive to transverse waves; longitudinal waves vibrate parallel to travel and cannot be polarized.",
            "Incorrect — both sound (bending around doorways) and light (narrow slits) diffract.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. III (Properties of waves).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_3",
        topic = "Echoes & Reflection",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        question = "A boy claps loudly near a tall rock cliff and hears the echo 1.5 s later. If the speed of sound in air is 340 m s⁻¹, how far is the boy from the cliff?",
        options = listOf("255 m", "340 m", "510 m", "1,020 m"),
        correctIndex = 0,
        hint = "Echo time 1.5 s covers BOTH to the cliff and back (2d = vt).",
        stepByStepSolution =
          "d = (v × t) / 2 = (340 × 1.5) / 2 = 510 / 2 = 255 m.",
        optionExplanations =
          listOf(
            "Correct — total round-trip distance is 510 m, so one-way distance to the cliff is 255 m.",
            "Incorrect — corresponds to an echo time of 2.0 s, not 1.5 s.",
            "Incorrect — forgets to divide by 2 (gives the round-trip distance 2d = 510 m).",
            "Incorrect — multiplies by 2 instead of dividing by 2 (340 × 1.5 × 2 = 1,020 m).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 16 (Echoes).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_4",
        topic = "Beats",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question = "Two tuning forks of frequencies 256 Hz and 260 Hz are struck simultaneously. How many beats are heard each second?",
        options = listOf("2", "4", "258", "516"),
        correctIndex = 1,
        hint = "Beat frequency equals the absolute difference |f₁ − f₂|.",
        stepByStepSolution =
          "f_beat = |f₂ − f₁| = |260 − 256| = 4 beats per second (4 Hz).",
        optionExplanations =
          listOf(
            "Incorrect — divides the difference by 2 (4 / 2 = 2).",
            "Correct — beat frequency is |260 − 256| = 4 beats per second.",
            "Incorrect — 258 Hz is the average carrier pitch heard, NOT the beat frequency.",
            "Incorrect — adds the two frequencies (256 + 260 = 516) instead of subtracting.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 16 (Acoustic beats).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_5",
        topic = "Open vs Closed Pipes",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Application",
        question = "An open organ pipe and a closed organ pipe emit the EXACT same fundamental frequency in the same room (neglect end correction). What is the ratio of open pipe length to closed pipe length (L_open : L_closed)?",
        options = listOf("1 : 2", "2 : 1", "1 : 4", "4 : 1"),
        correctIndex = 1,
        hint = "Equate f₀(open) = v / (2 L_open) with f₀(closed) = v / (4 L_closed).",
        stepByStepSolution =
          "v / (2 L_open) = v / (4 L_closed) ⇒ 2 L_open = 4 L_closed ⇒ L_open / L_closed = 4 / 2 = 2 : 1.",
        waecMarkingScheme = "M1: v/(2Lo) = v/(4Lc); A1: L_open : L_closed = 2 : 1.",
        optionExplanations =
          listOf(
            "Incorrect — reverses the ratio (gives L_closed : L_open = 1 : 2).",
            "Correct — the open pipe must be TWICE as long as the closed pipe to fit λ/2 vs λ/4 for the same λ.",
            "Incorrect — confuses the factor 4 in closed-pipe denominator without cancelling 2.",
            "Incorrect — forgets the factor of 2 in the open pipe's v/(2L_open).",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. III (Air columns in pipes).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_6",
        topic = "Speed of Sound in Media",
        examType = "NECO",
        year = 2020,
        cognitiveLevel = "Recall",
        question = "In which of the following media does a sound wave travel FASTEST at room temperature?",
        options = listOf("Outer-space vacuum", "Dry air", "Fresh water", "Solid steel rail"),
        correctIndex = 3,
        hint = "Compare elastic stiffness (bulk/Young's modulus) across solids, liquids, and gases.",
        stepByStepSolution =
          "Sound speed follows v_solid > v_liquid > v_gas. A stiff steel rail transmits sound at ~5,000 m s⁻¹, compared with ~1,500 m s⁻¹ in water and ~340 m s⁻¹ in dry air (0 m s⁻¹ in vacuum).",
        optionExplanations =
          listOf(
            "Incorrect — sound is a mechanical wave and CANNOT travel through vacuum at all (0 m s⁻¹).",
            "Incorrect — gases are highly compressible with weak intermolecular coupling, giving the slowest sound speed (~340 m s⁻¹).",
            "Incorrect — liquids (~1,500 m s⁻¹) are faster than air, yet significantly slower than stiff steel solids.",
            "Correct — closely packed atoms with huge elastic modulus make steel carry sound fastest (~5,000 m s⁻¹).",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned with SSCE Acoustics (Speed of sound in media).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_7",
        topic = "Progressive Wave Equation",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Analysis",
        question = "A progressive wave is given by y = 2 sin(100πt − 2πx), where x is in metres and t is in seconds. What is the speed and travel direction of the wave?",
        options = listOf(
          "25 m s⁻¹ in the +x direction",
          "50 m s⁻¹ in the +x direction",
          "50 m s⁻¹ in the −x direction",
          "200 m s⁻¹ in the +x direction",
        ),
        correctIndex = 1,
        hint = "Use v = ω / k = (coeff of t) ÷ (coeff of x), and check the sign between t and x.",
        stepByStepSolution =
          "Comparing with y = A sin(ωt − kx): ω = 100π rad s⁻¹ (so f = 50 Hz) and k = 2π rad m⁻¹ (so λ = 1.0 m). Speed v = ω / k = 100π / 2π = 50 m s⁻¹. Opposite signs between t and x (−) mean propagation in the +x direction.",
        optionExplanations =
          listOf(
            "Incorrect — divides by an extra factor of 2 (gives 25 m s⁻¹).",
            "Correct — v = 100π / 2π = 50 m s⁻¹ (or fλ = 50 × 1.0 = 50 m s⁻¹), travelling in +x.",
            "Incorrect — right speed, wrong direction trap! Minus sign in (ωt − kx) moves in +x, NOT −x.",
            "Incorrect — multiplies 100 × 2 = 200 instead of dividing ω by k.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 14 (Wave equations).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_8",
        topic = "Wave Refraction",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Comprehension",
        question = "When plane water waves in a ripple tank travel from a DEEP region into a SHALLOW region, what happens to their frequency f, speed v, and wavelength λ?",
        options = listOf(
          "f decreases, v decreases, and λ stays constant",
          "f stays constant, v decreases, and λ decreases",
          "f stays constant, v increases, and λ increases",
          "f, v, and λ all decrease simultaneously",
        ),
        correctIndex = 1,
        hint = "Frequency is controlled exclusively by the vibrating dipper (source).",
        stepByStepSolution =
          "Entering shallow water slows water waves down (v decreases). Because source frequency f remains strictly constant across the boundary, v = fλ requires wavelength λ to decrease proportionally.",
        waecMarkingScheme = "A1: f unchanged; v and λ both decrease.",
        optionExplanations =
          listOf(
            "Incorrect — frequency NEVER changes during refraction; λ shrinks instead.",
            "Correct — f stays locked to the source while both v and λ decrease in shallow water.",
            "Incorrect — describes waves moving from shallow → deep water, the reverse direction.",
            "Incorrect — if both f and λ decreased while v stayed linked by v = fλ, speed would drop twice as fast; f never changes!",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. III (Ripple tank refraction).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_9",
        topic = "Sonometer & Stretched Strings",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Application",
        question = "A stretched sonometer wire emits a fundamental note of 240 Hz under a tension of 16 N. If the tension is increased to 36 N while keeping the vibrating length fixed, what is the new fundamental frequency?",
        options = listOf("160 Hz", "300 Hz", "360 Hz", "540 Hz"),
        correctIndex = 2,
        hint = "Apply Mersenne's Law of Tension: f ∝ √T (NOT linear T!).",
        stepByStepSolution =
          "f₂ / f₁ = √(T₂ / T₁) ⇒ f₂ = 240 × √(36 / 16) = 240 × (6 / 4) = 240 × 1.5 = 360 Hz.",
        optionExplanations =
          listOf(
            "Incorrect — inverts the square-root ratio: 240 × (4 / 6) = 160 Hz (tighter tension raises pitch!).",
            "Incorrect — adds an arbitrary 60 Hz instead of taking the square-root ratio.",
            "Correct — 240 × √(36/16) = 240 × 1.5 = 360 Hz.",
            "Incorrect — scales linearly with tension: 240 × (36 / 16) = 540 Hz, forgetting the square root!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 16 (Vibrations in strings).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_10",
        topic = "Standing Waves in Closed Pipes",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.STANDING_WAVE_PIPE,
        question = "The schematic above shows a closed organ pipe of length L = 0.75 m vibrating in its FIRST OVERTONE (3rd harmonic, N–A–N–A). If the speed of sound in air is 330 m s⁻¹, determine the wavelength λ and frequency f of the note emitted.",
        options = listOf(
          "λ = 3.00 m, f = 110 Hz",
          "λ = 1.50 m, f = 220 Hz",
          "λ = 1.00 m, f = 330 Hz",
          "λ = 0.75 m, f = 440 Hz",
        ),
        correctIndex = 2,
        hint = "Count quarter-wavelengths from closed end (N) to open end (A): L = 3λ/4 = 0.75 m.",
        stepByStepSolution =
          "From the schematic, the closed pipe holds three quarter-wavelength segments (N→A→N→A): L = 3λ / 4 = 0.75 m ⇒ λ = (4 × 0.75) / 3 = 1.00 m.\nFrequency f = v / λ = 330 / 1.00 = 330 Hz (check: fundamental f₀ = 330 / (4 × 0.75) = 110 Hz, so 1st overtone = 3f₀ = 330 Hz ✓).",
        waecMarkingScheme = "M1: 3λ/4 = 0.75 m; A1: λ = 1.00 m; M1/A1: f = 330/1.00 = 330 Hz.",
        optionExplanations =
          listOf(
            "Incorrect — computes the FUNDAMENTAL mode (L = λ/4 ⇒ λ = 3.00 m, f₀ = 110 Hz), not the shown 1st overtone!",
            "Incorrect — applies the forbidden even 2nd harmonic (2f₀ = 220 Hz) of an open pipe.",
            "Correct — 3λ/4 = 0.75 m gives λ = 1.00 m and f = 330 / 1.00 = 330 Hz (3rd harmonic).",
            "Incorrect — assumes one full wavelength fits inside the pipe (L = λ = 0.75 m, 4th harmonic).",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned with WAEC Sec. III (Stationary waves in pipes).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_11",
        topic = "Beats & Tuning Fork Loading",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Analysis",
        question = "An unknown tuning fork X yields 5 beats per second when sounded with a 320 Hz standard fork. When a tiny piece of wax is attached to a prong of fork X, the beat rate INCREASES to 7 beats per second. What was the original frequency of fork X?",
        options = listOf("313 Hz", "315 Hz", "325 Hz", "327 Hz"),
        correctIndex = 1,
        hint = "Wax adds mass and LOWERS frequency. Which candidate (315 or 325 Hz) moves FARTHER from 320 Hz when lowered?",
        stepByStepSolution =
          "Initially f_X = 320 ± 5 = 315 Hz or 325 Hz. Attaching wax increases prong mass and LOWERS f_X. If f_X were 325 Hz, lowering it (e.g., to 323 Hz) would REDUCE beats to 3/s. Lowering 315 Hz (to 313 Hz) widens its gap from 320 Hz to |320 − 313| = 7 beats/s! Therefore original f_X = 315 Hz.",
        optionExplanations =
          listOf(
            "Incorrect — 313 Hz is the lowered frequency AFTER adding wax, not the original frequency of X.",
            "Correct — lowering 315 Hz to 313 Hz with wax increases the beat frequency from 5 Hz to 7 Hz.",
            "Incorrect — lowering 325 Hz with wax moves it closer to 320 Hz, decreasing beats instead of increasing them.",
            "Incorrect — 327 Hz would only occur if a 325 Hz fork were FILED (raised), not waxed.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 16 (Beats wax-loading method).",
      ),
      PracticeQuestion(
        id = "ex_phy_10_12",
        topic = "WAEC Paper 3 Resonance Tube",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Synthesis",
        question = "In a Paper 3 resonance tube experiment using a 500 Hz tuning fork, the 1st and 2nd loudest resonances occur at air-column lengths l₁ = 15.5 cm and l₂ = 49.5 cm respectively. What is the end correction c of the tube?",
        options = listOf("0.5 cm", "1.0 cm", "1.5 cm", "3.0 cm"),
        correctIndex = 2,
        hint = "Use l₁ + c = λ/4 and l₂ + c = 3λ/4 ⇒ c = (l₂ − 3 l₁) / 2.",
        stepByStepSolution =
          "Eliminating λ: 3(l₁ + c) = l₂ + c ⇒ 2c = l₂ − 3 l₁ ⇒ c = (49.5 − 3 × 15.5) / 2 = (49.5 − 46.5) / 2 = 3.0 / 2 = 1.5 cm.\nCheck: λ/2 = 49.5 − 15.5 = 34.0 cm ⇒ λ/4 = 17.0 cm = 15.5 + 1.5 cm ✓ (and v = 2 × 500 × 0.34 = 340 m s⁻¹).",
        waecMarkingScheme = "M1: c = (l₂ − 3l₁)/2; A1: c = 1.5 cm.",
        optionExplanations =
          listOf(
            "Incorrect — arithmetic miscalculation of (49.5 − 46.5) / 2.",
            "Incorrect — underestimates by subtracting 47.5 instead of 3 × 15.5 = 46.5.",
            "Correct — (49.5 − 46.5) / 2 = 1.5 cm, making effective first length 17.0 cm (= λ/4).",
            "Incorrect — forgets to divide 2c = 3.0 cm by 2!",
          ),
        sourceBasis = "Original WAEC Paper 3-style item aligned with WAEC Practical Resonance Tube analysis.",
      ),
    )
}
