package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 10:
 * Waves, Standing Harmonics, Sound & Resonance.
 * Aligned with official JAMB UTME (Sections 14–16: Waves, Propagation & Sound Waves)
 * and WAEC WASSCE (Section III: Waves & Sound + Paper 3 Sonometer & Resonance Tube Practicals).
 */
object PhysicsTopic10WavesSound {

  val lesson: Lesson =
    Lesson(
      id = "phys_10_waves_sound",
      moduleId = "phys_mod_3",
      subjectId = "physics",
      title = "Waves, Standing Harmonics, Sound & Resonance",
      durationMinutes = 42,
      syllabusTag = "JAMB Sec. 14–16 • WAEC Sec. III Waves, Harmonics, Sound & Resonance",
      prerequisites = listOf("phys_01_units", "phys_06_shm_circular", "phys_08_heat_expansion"),
      dependencySummary =
        "Builds on SI units & standard form (Topic 1), simple harmonic oscillations ω = 2πf and resonance (Topic 6), and absolute Kelvin temperature T for sound speed scaling v ∝ √T (Topic 8).",
      learningOutcomes =
        listOf(
          "Classify waves as mechanical vs electromagnetic, transverse vs longitudinal, and progressive vs stationary, and apply v = fλ accurately.",
          "Extract amplitude, frequency, period, wavelength, speed, direction, and phase difference φ = 2πΔx/λ from progressive wave equations and displacement graphs.",
          "Explain reflection, refraction (frequency constant!), diffraction, coherent interference, and polarization (exclusive to transverse waves).",
          "Account for the speed of sound across solids, liquids, gases, temperature, humidity, and pressure independence; solve single- and two-cliff echo, sonar, and reverberation problems.",
          "Relate pitch, loudness/intensity (I ∝ A², I ∝ 1/r²), and quality (timbre) to physical wave properties, solve beat-frequency wax/filing problems, and apply the Doppler effect.",
          "Derive and calculate stationary-wave harmonics in stretched strings (f = (1/2L)√(T/μ)), closed pipes (odd harmonics), open pipes (all harmonics), and resonance-tube end corrections.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 14 (Production & Propagation of Waves), Sec. 15 (Classification & Properties) & Sec. 16 (Sound Waves & Characteristics)",
          waecSection = "WAEC WASSCE Physics Sec. III (Waves, Properties, Sound Waves, Vibrations in Strings & Air Columns) + Paper 3 Practical",
          jambObjectives =
            listOf(
              "Interpret wave motion, wavefronts, crests/troughs, compressions/rarefactions, and compute v = fλ = λ/T.",
              "Represent and interpret y = A sin(ωt ± kx) and calculate phase difference φ = (2π/λ)Δx.",
              "Distinguish reflection, refraction, diffraction, interference (constructive vs destructive), and polarization (Polaroids).",
              "Explain factors affecting speed of sound in air, echoes, sonar/ultrasound, and reverberation.",
              "Relate pitch, loudness, and quality to frequency, amplitude, and overtones; calculate beat frequency and wax-loading shifts.",
              "Apply Mersenne's laws for stretched strings and compute harmonics in closed/open pipes and resonance tubes.",
            ),
          waecObjectives =
            listOf(
              "Differentiate mechanical vs electromagnetic, transverse vs longitudinal, and progressive vs stationary waves.",
              "Describe ripple-tank demonstrations of reflection, refraction, diffraction, and interference.",
              "Describe the bell-jar vacuum experiment for sound and explain why sound travels farther at night.",
              "Derive fundamental and overtone frequencies for strings, closed pipes, and open pipes, including end correction.",
              "Classify musical instruments (wind, stringed, percussion) and explain resonance & forced vibrations.",
            ),
          overlapSummary =
            "Both boards rigorously examine v = fλ, the progressive wave equation y = A sin(2πft − 2πx/λ), polarization as the transverse wave test, echo d = vt/2, pitch/loudness/quality, beats, sonometer scaling, and closed vs open organ pipe harmonics.",
          jambSpecificFocus =
            "Fast algebraic extraction from sine wave equations, crest/node counting traps (5 crests = 4λ; 5 nodes = 2λ), pressure independence of sound speed in air, beat wax/filing logic, and open-vs-closed pipe overtone ratios.",
          waecSpecificFocus =
            "Clear comparative tables (progressive vs stationary, transverse vs longitudinal), labelled ripple-tank and standing-wave pipe sketches showing N and A, bell-jar diagram, and full resonance-tube derivation eliminating end correction c.",
          waecPracticalFocus =
            "WAEC Paper 3 Sonometer (f vs 1/L linear plot at fixed T, paper rider jumping off at resonance) and Resonance Tube (1st & 2nd air-column lengths l₁, l₂ with same tuning fork; v = 2f(l₂ − l₁); c = (l₂ − 3l₁)/2; meniscus parallax & non-touching tuning fork precautions).",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 14–16: Waves, Properties & Sound Waves)",
              "WAEC WASSCE Physics Syllabus (Section III: Waves & Acoustics + Paper 3 Practical Guide)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Wave Motion & Sound chapters)",
              "Abbott, A. F. — Ordinary Level Physics & Nelkon, M. — Principles of Physics (Waves, Interference & Acoustics)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Wavefront",
            definition = "An imaginary line or surface joining all adjacent points on a wave that are oscillating in the exact same phase (e.g., all along the same crest).",
            simpleMeaning = "The moving ridge line of a wave—always perpendicular to the direction of travel (ray).",
            examUsage = "Point source emits circular/spherical wavefronts; straight dipper or distant Sun gives plane wavefronts.",
          ),
          VocabularyEntry(
            term = "Wavelength (λ)",
            definition = "The shortest distance between two successive points on a wave that are in phase (e.g., crest-to-crest, trough-to-trough, or compression-to-compression).",
            simpleMeaning = "Length of one complete wave cycle in metres.",
            examUsage = "Counting trap: n consecutive crests span (n − 1) wavelengths, NOT n wavelengths!",
          ),
          VocabularyEntry(
            term = "Phase Difference (φ)",
            definition = "The fractional cycle lead or lag between two vibrating points, expressed as an angle in radians (φ = 2πΔx/λ) or degrees (360°Δx/λ).",
            simpleMeaning = "How far 'out of step' two oscillating points are.",
            examUsage = "In phase: Δx = nλ (0, 2π). Anti-phase: Δx = (n + ½)λ (π = 180°). Quarter-wave: λ/4 (π/2 = 90°).",
          ),
          VocabularyEntry(
            term = "Polarization",
            definition = "The process of restricting the vibrations of a transverse wave to a single plane perpendicular to the direction of propagation.",
            simpleMeaning = "Filtering sideways wave shakes down to one flat direction (like vertical fence slats).",
            examUsage = "The definitive diagnostic test for TRANSVERSE waves—longitudinal sound waves CANNOT be polarized!",
          ),
          VocabularyEntry(
            term = "Reverberation",
            definition = "The prolonged persistence of sound inside an enclosed hall caused by multiple rapid overlapping reflections after the original source stops.",
            simpleMeaning = "Boomy, blurred echo-wash in an empty concrete room.",
            examUsage = "Excessive reverberation ruins speech clarity; reduced by acoustic tiles, heavy curtains, carpets, and soft seats.",
          ),
          VocabularyEntry(
            term = "Timbre (Quality)",
            definition = "The characteristic of a musical note that distinguishes instruments playing the exact same pitch and loudness, determined by the number and relative intensities of overtones (harmonics).",
            simpleMeaning = "The unique 'voiceprint' or waveform texture of an instrument.",
            examUsage = "Never confuse with pitch (frequency) or loudness (amplitude)!",
          ),
          VocabularyEntry(
            term = "Node (N) & Antinode (A)",
            definition = "In a stationary wave, a node is a point of permanent zero displacement (destructive interference) and an antinode is a point of maximum amplitude (constructive interference).",
            simpleMeaning = "Nodes stay frozen dead still; antinodes swing widest.",
            examUsage = "Distance N→N = λ/2, A→A = λ/2, and N→A = λ/4.",
          ),
          VocabularyEntry(
            term = "End Correction (c)",
            definition = "The small distance just beyond the open rim of a pipe where the true displacement antinode actually forms (c ≈ 0.3 d for internal diameter d).",
            simpleMeaning = "Air vibrates slightly outside the pipe mouth, making the pipe act slightly longer.",
            examUsage = "Eliminated cleanly in Paper 3 by subtracting: l₂ − l₁ = λ/2; calculated via c = (l₂ − 3l₁)/2.",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Production, Propagation & Classification of Waves",
            explanation =
              "Drop a pebble into a calm pond: circular ripples race outward, lifting a floating cork up and down without pushing the cork to the bank. A **wave** is a travelling disturbance that transfers **energy and momentum** from one point to another **without any permanent net displacement of the medium itself**.\n\n" +
                "Physicists classify waves along three independent axes:\n" +
                "1. **Medium Requirement**:\n" +
                "   • **Mechanical Waves** strictly require a material elastic medium (solid, liquid, or gas) to propagate — e.g., sound waves, water ripples, waves on stretched ropes/strings, and seismic earthquake waves. Zero travel in vacuum.\n" +
                "   • **Electromagnetic (EM) Waves** consist of oscillating electric and magnetic fields perpendicular to each other and to propagation; they require **NO material medium** and all travel in vacuum at c = 3.0 × 10⁸ m s⁻¹ (ordered from longest λ / lowest f to shortest λ / highest f: **Radio → Microwave → Infrared → Visible → Ultraviolet → X-rays → Gamma rays**).\n\n" +
                "2. **Direction of Particle Vibration**:\n" +
                "   • **Transverse Waves**: particles oscillate **perpendicular (90°)** to the direction of wave travel, forming alternating **crests** (peaks) and **troughs** (valleys). Examples: ALL electromagnetic waves, water surface waves, waves on plucked strings, seismic S-waves.\n" +
                "   • **Longitudinal Waves**: particles oscillate **parallel (back-and-forth)** along the direction of wave travel, forming alternating high-pressure **compressions** and low-pressure **rarefactions**. Examples: sound waves in air/water, push-pull slinky coil waves, seismic P-waves.\n\n" +
                "3. **Energy Transport Profile**:\n" +
                "   • **Progressive (Travelling) Waves** carry energy continuously forward; every particle eventually reaches the same maximum amplitude A, and adjacent particles are out of phase.\n" +
                "   • **Stationary (Standing) Waves** confine energy within loops between fixed **nodes** (zero amplitude) and **antinodes** (max amplitude); all particles inside one loop vibrate in phase.\n\n" +
                "Core Wave Equation: In one period T (= 1/f), a wave advances by exactly one wavelength λ. Therefore **v = λ / T = f λ** (m s⁻¹). Note: a wave's **frequency f is fixed solely by the vibrating source**—changing medium changes v and λ, NEVER f!",
            keyFormula = "v = f \\lambda = \\frac{\\lambda}{T} \\quad|\\quad T = \\frac{1}{f} \\quad|\\quad c_{\\text{EM}} = 3.0 \\times 10^8\\text{ m s}^{-1}",
            examTip =
              "Classic JAMB fence-post trap: 'The distance from the 1st crest to the 5th crest is 2.4 m.' There are ONLY (5 − 1) = 4 wavelengths between them, so λ = 2.4 / 4 = 0.60 m—NOT 2.4 / 5!",
            mechanismWhyHow =
              "In a mechanical wave, inertia and elasticity pass energy down the line: displacing one particle pulls its neighbour via intermolecular bonds (restoring force), which overshoots equilibrium due to inertia and pulls the next neighbour.",
            examIntelligence =
              "Every single electromagnetic wave—from FM radio to gamma rays—is **transverse** and moves at **3.0 × 10⁸ m s⁻¹ in vacuum**. Never fall for a distractor asking 'which moves faster in vacuum: radio waves or X-rays?'—they share the exact same speed!",
            recap =
              "Mechanical needs a medium; EM needs none (c = 3×10⁸ m/s). Transverse = 90° (crests/troughs); Longitudinal = parallel (compressions/rarefactions). Always use v = fλ and remember n consecutive crests span (n − 1)λ.",
            keyDistinctions =
              listOf(
                "Mechanical (sound, water, rope — need medium) vs Electromagnetic (radio to gamma — travel through vacuum at c).",
                "Transverse (vibration ⊥ travel, can be polarized) vs Longitudinal (vibration ∥ travel, cannot be polarized).",
                "Progressive wave (transfers energy outward, equal amplitude everywhere) vs Stationary wave (traps energy in loops, amplitude varies 0 to A).",
                "Distance between n consecutive crests (or compressions) = (n − 1)λ; distance from crest to adjacent trough = λ/2.",
              ),
            examTestAngles =
              listOf(
                "Compute wave speed v when given the distance across n consecutive crests and total time or frequency.",
                "Identify which wave in a list is longitudinal (sound / ultrasound) or non-mechanical (radio / IR / X-ray).",
                "Convert MHz (10⁶ Hz), kHz (10³ Hz), and nm (10⁻⁹ m) cleanly inside c = fλ.",
                "Tabulate three differences between progressive and stationary waves (WAEC Paper 2 favourite).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a ripple tank vibrating at 10 Hz, the distance measured from the 1st crest to the 5th consecutive crest is 2.4 m. Calculate the speed of the water waves.",
                  options = listOf("4.8 m s⁻¹", "6.0 m s⁻¹", "12.0 m s⁻¹", "24.0 m s⁻¹"),
                  correctIndex = 1,
                  hint = "Count the GAPS between crest 1, 2, 3, 4, and 5: how many complete wavelengths span them?",
                  explanation = "5 consecutive crests enclose (5 − 1) = 4 full wavelengths: 4λ = 2.4 m ⇒ λ = 0.60 m. Thus v = fλ = 10 × 0.60 = 6.0 m s⁻¹.",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides 2.4 by 5 crests (0.48 × 10 = 4.8 m/s), forgetting the fence-post rule (n − 1)λ!",
                      "Correct — 4λ = 2.4 m gives λ = 0.60 m, so v = 10 × 0.60 = 6.0 m s⁻¹.",
                      "Incorrect — treats 2.4 m as 2λ instead of 4λ.",
                      "Incorrect — uses the whole 2.4 m span as a single wavelength (2.4 × 10 = 24 m/s).",
                    ),
                ),
                MicroDrill(
                  prompt = "Which pair correctly lists ONE longitudinal wave followed by ONE electromagnetic transverse wave?",
                  options = listOf(
                    "Light wave and X-ray",
                    "Ultrasound in water and FM radio wave",
                    "Plucked guitar string wave and infrared ray",
                    "Seismic S-wave and sound in air",
                  ),
                  correctIndex = 1,
                  hint = "Ultrasound is high-frequency sound (mechanical longitudinal); FM radio is an EM wave.",
                  explanation = "Ultrasound is a sound wave (> 20 kHz), so it is longitudinal and mechanical. FM radio is part of the electromagnetic spectrum, hence transverse and able to cross vacuum.",
                  optionExplanations =
                    listOf(
                      "Incorrect — BOTH visible light and X-rays are transverse electromagnetic waves.",
                      "Correct — ultrasound propagates via compressions/rarefactions (longitudinal); radio is an EM transverse wave.",
                      "Incorrect — a plucked guitar string supports transverse mechanical waves, not longitudinal ones.",
                      "Incorrect — seismic S-waves are transverse (P-waves are longitudinal), and sound is longitudinal, reversing and mixing the pair.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Progressive Wave Equation, Phase Difference & Wave Graphs",
            explanation =
              "Two wave graphs look visually identical yet tell completely different stories—always check the **horizontal axis** first!\n" +
                "• **Displacement–Distance graph (`y vs x`)**: a frozen photograph of the entire rope at ONE instant. Peak height = **Amplitude A**; crest-to-crest distance = **Wavelength λ**.\n" +
                "• **Displacement–Time graph (`y vs t`)**: tracking ONE single particle as the wave sweeps past. Peak height = **Amplitude A**; crest-to-crest gap = **Period T** (so `f = 1/T`).\n\n" +
                "The **Progressive Wave Equation** unifies both x and t in one formula:\n" +
                "  y(x, t) = A sin(ωt − kx)  =  A sin(2πft − 2πx / λ)  =  A sin[2π(t/T − x/λ)]  =  A sin[(2π/λ)(vt − x)]\n" +
                "where:\n" +
                "• **A** = amplitude (same unit as y — watch cm vs m!)\n" +
                "• **ω = 2πf = 2π/T** = angular frequency (rad s⁻¹) — the coefficient multiplying **t**\n" +
                "• **k = 2π/λ** = wave number / propagation constant (rad m⁻¹) — the coefficient multiplying **x**\n" +
                "• **Wave speed**: simply `v = fλ = ω / k` = (coefficient of t) ÷ (coefficient of x)!\n" +
                "• **Travel direction (SIGN RULE)**: opposite signs between t and x (`ωt − kx` or `kx − ωt`) → travelling in **`+x` (positive / rightward)** direction! Same signs (`ωt + kx`) → travelling in **`−x` (negative / leftward)** direction!\n\n" +
                "Note: Do NOT confuse **wave velocity `v = fλ`** (constant speed of the crest forward) with **maximum particle velocity `v_max = ωA = 2πfA`** (peak sideways SHM speed of a particle passing through equilibrium).\n\n" +
                "**Phase Difference (`φ`)**: Two points separated along the wave by distance `Δx` vibrate out of step by angle:\n" +
                "  `φ = (2π / λ) Δx` radians  =  `(360° / λ) Δx` degrees.\n" +
                "For example, `Δx = λ` → `φ = 2π` (360°, in phase); `Δx = λ/2` → `φ = π` (180°, completely out of phase / anti-phase); `Δx = λ/4` → `φ = π/2` (90°, in quadrature).",
            keyFormula = "y = A \\sin\\!\\left(2\\pi f t - \\frac{2\\pi x}{\\lambda}\\right) = A\\sin(\\omega t - k x) \\quad|\\quad v = \\frac{\\omega}{k} \\quad|\\quad \\phi = \\frac{2\\pi \\Delta x}{\\lambda}",
            examTip =
              "If a WAEC equation factors 2π outside, e.g. y = 0.2 sin[2π(5t − 0.25x)], immediately read f = 5 Hz and 1/λ = 0.25 ⇒ λ = 4.0 m — DO NOT multiply inside by 2π twice!",
            mechanismWhyHow =
              "Why does (ωt − kx) move in the +x direction? Follow a single crest where the phase (ωt − kx) stays constant at π/2: as time t increases, x MUST also increase (`x = (ω/k)t + const`) to keep `ωt − kx` unchanged!",
            examIntelligence =
              "Sometimes examiners write `y = A sin(kx − ωt)` (x first, t second) or `cos(...)` instead of `sin(...)`. Never blindly take the first number as ω—ALWAYS match the coefficient attached to **`t`** with `2πf` and the coefficient attached to **`x`** with `2π/λ`!",
            recap =
              "Match coeff(t) = 2πf, coeff(x) = 2π/λ, v = ω/k. Minus sign between t and x means +x travel; plus means −x. Phase difference φ = (2π/λ)Δx.",
            keyDistinctions =
              listOf(
                "y vs x graph gives λ (wavelength); y vs t graph gives T (period) — check the x-axis label!",
                "Opposite signs (ωt − kx): wave moves in +x direction; Same signs (ωt + kx): wave moves in −x direction.",
                "Wave speed v = fλ = ω/k (forward crest speed) vs particle peak speed v_max = ωA (transverse oscillation).",
                "In phase: φ = 0, 2π, 4π (Δx = nλ) vs Anti-phase: φ = π, 3π (Δx = (n + ½)λ).",
              ),
            examTestAngles =
              listOf(
                "Extract A, f, T, λ, v, and propagation direction from y = A sin(at ± bx) or y = A sin[π(at − bx)].",
                "Calculate phase difference φ in radians or degrees between two points Δx apart (or find Δx given φ).",
                "Compute particle displacement y at a specific coordinate x and instant t.",
                "Write the wave equation given A, f, and v (or λ).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A progressive wave in SI units (metres and seconds) is described by y = 0.04 sin(40πt − 0.5πx). What are its frequency f, wavelength λ, and wave speed v?",
                  options = listOf(
                    "f = 40 Hz, λ = 0.5 m, v = 20 m s⁻¹",
                    "f = 20 Hz, λ = 4.0 m, v = 80 m s⁻¹",
                    "f = 20 Hz, λ = 2.0 m, v = 40 m s⁻¹",
                    "f = 80 Hz, λ = 4.0 m, v = 320 m s⁻¹",
                  ),
                  correctIndex = 1,
                  hint = "Compare directly with y = A sin(2πft − 2πx/λ), matching coefficients of t and x.",
                  explanation = "2πf = 40π ⇒ f = 20 Hz. 2π/λ = 0.5π ⇒ λ = 2 / 0.5 = 4.0 m. Wave speed v = fλ = 20 × 4.0 = 80 m s⁻¹ (equivalently ω/k = 40π / 0.5π = 80 m s⁻¹), travelling in the +x direction.",
                  optionExplanations =
                    listOf(
                      "Incorrect — reads raw coefficients 40 and 0.5 without equating to 2πf and 2π/λ.",
                      "Correct — f = 40π/(2π) = 20 Hz, λ = 2π/(0.5π) = 4.0 m, and v = 20 × 4.0 = 80 m s⁻¹.",
                      "Incorrect — computes λ = 1 / 0.5 = 2.0 m, forgetting the factor of 2 in 2π/λ.",
                      "Incorrect — multiplies 40 × 2 instead of dividing 40 by 2 when solving for f.",
                    ),
                ),
                MicroDrill(
                  prompt = "Two points on a progressive wave of wavelength 2.0 m are separated by a horizontal distance of 0.50 m. What is the phase difference between them?",
                  options = listOf("π/4 rad (45°)", "π/2 rad (90°)", "π rad (180°)", "2π rad (360°)"),
                  correctIndex = 1,
                  hint = "Use φ = (2π / λ) × Δx.",
                  explanation = "φ = (2π / 2.0) × 0.50 = π × 0.50 = π/2 rad = 90° (one quarter of a cycle).",
                  optionExplanations =
                    listOf(
                      "Incorrect — corresponds to Δx = λ/8 = 0.25 m.",
                      "Correct — 0.50 m is exactly one quarter of 2.0 m, giving φ = 2π/4 = π/2 rad (90°).",
                      "Incorrect — corresponds to half a wavelength Δx = 1.0 m (anti-phase).",
                      "Incorrect — corresponds to one full wavelength Δx = 2.0 m (in phase).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Properties of Waves: Ripple Tank, Interference & Polarization",
            explanation =
              "In the laboratory, a **ripple tank** (shallow glass-bottomed tray illuminated from above, viewed with a rotating **stroboscope** that 'freezes' motion when viewing frequency matches wave frequency) demonstrates the universal behaviours of waves:\n\n" +
                "1. **Reflection**: Bouncing of waves off a barrier. Angle of incidence equals angle of reflection (`i = r`). Speed **v**, frequency **f**, and wavelength **λ** remain **unchanged**. Reflection off a rigid/fixed barrier introduces a `π` (180°) phase reversal (crest reflects as trough).\n" +
                "2. **Refraction**: Change in speed and direction when a wave crosses obliquely into a medium of different optical density or water depth (e.g., over a submerged glass block in a ripple tank). Passing **deep → shallow water**: speed **v decreases**, wavelength **λ decreases**, wavefronts crowd closer and bend **toward the normal**, while **frequency f stays strictly CONSTANT**! Law: `v₁ / v₂ = λ₁ / λ₂ = sin i / sin r = n`.\n" +
                "3. **Diffraction**: Spreading (bending) of waves around the edges of obstacles or as they pass through a gap/aperture. Speed, f, and λ do NOT change. Diffraction is **most pronounced when gap width `a ≈ λ`** (circular spreading). If `a ≫ λ`, waves pass mostly straight with faint edge bending. *Why can you hear a teacher around a corridor corner but cannot see her?* Sound wavelengths (~0.5–1 m) match doorway widths (~0.9 m) so sound diffracts strongly, while visible light wavelengths (~5 × 10⁻⁷ m) are millions of times smaller!\n" +
                "4. **Superposition & Interference**: When two or more waves overlap at a point, the **resultant displacement equals the algebraic (vector) sum of their individual displacements**. To produce a **steady interference pattern**, sources must be **coherent** (same frequency, constant phase difference, and ideally similar amplitude):\n" +
                "   • **Constructive Interference** (crest + crest or trough + trough → maximum amplitude/loudness/brightness): path difference `Δx = nλ` (`n = 0, 1, 2, ...`, phase diff `0, 2π, 4π...`).\n" +
                "   • **Destructive Interference** (crest + trough → zero/minimum amplitude, quiet/dark node): path difference `Δx = (n + ½)λ` (`λ/2, 3λ/2, 5λ/2...`, phase diff `π, 3π...`).\n" +
                "5. **Polarization** (**ONLY Transverse Waves!**): Unpolarized light vibrates in ALL planes perpendicular to its ray. Passing it through a **Polaroid sheet** (polarizer) transmits only vibrations aligned with its transmission axis (plane-polarized). Rotating a second Polaroid (**analyser**) to 90° ('crossed Polaroids') cuts intensity to **ZERO**! Polarization can be produced by selective absorption (Polaroid/tourmaline), reflection (glare off wet roads/water at Brewster's angle), double refraction (calcite), and scattering. Uses: **Polaroid sunglasses** (kill horizontal road/water glare), **LCD displays**, **3D cinema glasses**, photoelastic stress testing, and **saccharimetry** (measuring sugar concentration). Longitudinal waves (sound) vibrate parallel to travel and **CANNOT be polarized**!",
            keyFormula = "\\frac{v_1}{v_2} = \\frac{\\lambda_1}{\\lambda_2} = \\frac{\\sin i}{\\sin r} \\quad|\\quad \\text{Constructive: } \\Delta x = n\\lambda \\quad|\\quad \\text{Destructive: } \\Delta x = \\left(n + \\tfrac{1}{2}\\right)\\lambda",
            examTip =
              "Memorise which quantity NEVER changes during reflection, refraction, OR diffraction: **FREQUENCY (f)**! In refraction, only v, λ, and direction change.",
            mechanismWhyHow =
              "A **stroboscope** freezes a ripple pattern because each slit flashes once per exact wave period (f_wave = n × f_slits), so every fresh crest lands exactly where the previous crest was when your eye opens.",
            examIntelligence =
              "Four properties occur in ALL waves (reflection, refraction, diffraction, interference); ONLY **polarization** separates transverse from longitudinal waves. That single distinction appears repeatedly in JAMB & WAEC!",
            recap =
              "Reflection/Diffraction: v, f, λ unchanged. Refraction (deep→shallow): f constant, v↓, λ↓. Diffraction peaks when gap ≈ λ. Interference needs coherent sources. Polarization works ONLY on transverse waves.",
            keyDistinctions =
              listOf(
                "All waves (transverse & longitudinal): reflect, refract, diffract, and interfere.",
                "Transverse waves ONLY: can be plane-polarized (sound cannot!).",
                "Deep → shallow water refraction: v decreases, λ decreases, f CONSTANT, bends toward normal.",
                "Constructive path diff = 0, λ, 2λ, 3λ (integer); Destructive path diff = 0.5λ, 1.5λ, 2.5λ (half-integer).",
              ),
            examTestAngles =
              listOf(
                "Compute new wavelength λ₂ when a wave changes speed across a boundary using v₁/λ₁ = v₂/λ₂.",
                "Predict whether a path difference (e.g. 1.5λ or 2.0λ) gives constructive or destructive interference.",
                "Compare diffraction through a narrow slit (a ≈ λ, semicircular waves) vs wide slit (a ≫ λ, flat waves).",
                "Explain why Polaroid sunglasses cut blinding road glare and why rotating crossed Polaroids blocks light completely.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Plane water waves of speed 0.60 m s⁻¹ and wavelength 0.12 m travel from a deep region into a shallow region where their speed drops to 0.40 m s⁻¹. Find the wavelength in the shallow water.",
                  options = listOf("0.06 m", "0.08 m", "0.12 m", "0.18 m"),
                  correctIndex = 1,
                  hint = "Frequency f stays constant across the boundary, so v₁ / λ₁ = v₂ / λ₂.",
                  explanation = "f = v₁ / λ₁ = 0.60 / 0.12 = 5.0 Hz. In shallow water, λ₂ = v₂ / f = 0.40 / 5.0 = 0.08 m (8.0 cm).",
                  optionExplanations =
                    listOf(
                      "Incorrect — halves λ₁ (0.12 / 2), which would require speed dropping to 0.30 m s⁻¹.",
                      "Correct — λ₂ = λ₁ × (v₂ / v₁) = 0.12 × (0.40 / 0.60) = 0.08 m.",
                      "Incorrect — assumes wavelength stays constant during refraction; FREQUENCY stays constant, not λ!",
                      "Incorrect — inverts the speed ratio: 0.12 × (0.60 / 0.40) = 0.18 m (waves slow down and shorten in shallow water!).",
                    ),
                ),
                MicroDrill(
                  prompt = "Two identical coherent loudspeakers emit sound of wavelength 0.40 m in phase. A student stands 2.20 m from one speaker and 2.80 m from the other. What does the student hear?",
                  options = listOf(
                    "Maximum loudness (constructive interference), because Δx = 1.5λ",
                    "Minimum loudness (destructive interference), because Δx = 1.5λ",
                    "Maximum loudness (constructive interference), because Δx = 0.60λ",
                    "No interference because sound is longitudinal",
                  ),
                  correctIndex = 1,
                  hint = "Compute path difference Δx = |2.80 − 2.20| and divide by λ = 0.40 m.",
                  explanation = "Δx = 2.80 − 2.20 = 0.60 m. In wavelengths: 0.60 / 0.40 = 1.5 = 3/2 (a half-integer multiple of λ!). Waves arrive in anti-phase (crest on trough / compression on rarefaction), causing destructive interference (quiet minimum).",
                  optionExplanations =
                    listOf(
                      "Incorrect — 1.5λ is a half-integer (n + ½)λ, which produces DESTRUCTIVE, not constructive, interference.",
                      "Correct — Δx = 0.60 m = 1.5λ gives destructive interference and a quiet minimum.",
                      "Incorrect — confuses metres (0.60 m) with number of wavelengths (0.60 / 0.40 = 1.5λ).",
                      "Incorrect — longitudinal sound waves DO interfere (only polarization is excluded!).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Sound Waves: Speed, Factors, Echoes, Reverberation & Ultrasound",
            explanation =
              "Sound is produced by **vibrating bodies** (vocal cords, tuning-fork prongs, drumheads) and travels as a **mechanical longitudinal wave** of compressions and rarefactions. The **Bell-Jar Vacuum Experiment** proves sound requires a medium: pumping air out makes a ringing electric bell suspended on rubber bands fade to total silence—yet you still SEE the hammer hitting the gong (proving light crosses vacuum!).\n\n" +
                "**Speed of Sound Across Media** (`v_solid > v_liquid > v_gas`): Stiff atomic bonds transmit compressions rapidly! Typical values: **Steel ≈ 5,000 m s⁻¹**, Glass ≈ 4,500 m s⁻¹, **Water ≈ 1,500 m s⁻¹**, **Dry air (0°C) ≈ 331 m s⁻¹** (**~340 m s⁻¹** at room temp 15–20°C; ~346 m s⁻¹ at 25°C).\n\n" +
                "**Factors Affecting Speed of Sound in Air** (`v = √(γRT / M)`):\n" +
                "• **Temperature**: Speed **INCREASES** with temperature: **`v ∝ √T`** (absolute **Kelvin** temperature! `v₁/v₂ = √(T₁/T₂)`), rising by roughly **+0.6 m s⁻¹ per °C** near room temperature.\n" +
                "• **Atmospheric Pressure**: **NO EFFECT** at constant temperature! Increasing P increases density ρ proportionally (`P/ρ = const` by Boyle's law), so speed is unchanged.\n" +
                "• **Humidity**: **INCREASES** speed slightly! Water vapour (`M = 18 g/mol`) is LESS dense than dry air (`N₂ = 28, O₂ = 32`), lowering total air density `ρ`.\n" +
                "• **Wind**: Shifts speed along ground by `v ± w cos θ` (faster downwind, slower upwind).\n" +
                "• **Frequency & Amplitude**: NO effect in normal air (all instruments in a band arrive in sync!).\n\n" +
                "**Why Sound Travels Farther at Night**: During sunny days, air near hot ground is warmer than air aloft, so sound travels faster near the ground and refracts **upward** away from listeners. At night, ground cools quickly (temperature inversion: cool air below, warmer air aloft), refracting sound **downward** back to distant listeners!\n\n" +
                "**Echoes, Sonar & Reverberation**:\n" +
                "• An **echo** is a distinct reflected sound heard after the original stops. Human persistence of hearing is **~0.1 s**, so minimum cliff distance in `340 m s⁻¹` air is `d_min = (340 × 0.1) / 2 = 17 m`. Because the pulse goes there AND back: **`d = v t / 2`** (`v = 2d / t`).\n" +
                "• **Between TWO cliffs** (echoes heard at `t₁` and `t₂`): total separation **`D = d₁ + d₂ = v(t₁ + t₂) / 2`**!\n" +
                "• **Reverberation**: multiple overlapping reflections (`t < 0.1 s`) blending inside a hall. Controlled using **sound-absorbing materials** (perforated acoustic tiles, thick curtains, carpets, soft cushions, wood panels).\n" +
                "• **Frequency Ranges**: **Infrasound** `< 20 Hz` (earthquakes, elephants); **Audible range** `20 Hz – 20,000 Hz (20 kHz)`; **Ultrasound** `> 20 kHz` (used in ship **SONAR** depth mapping `d = vt/2`, prenatal hospital scanning, bat/dolphin echolocation, metal weld flaw detection, ultrasonic cleaning).",
            keyFormula = "d = \\frac{v t}{2} \\quad|\\quad D_{\\text{2 cliffs}} = \\frac{v(t_1 + t_2)}{2} \\quad|\\quad \\frac{v_1}{v_2} = \\sqrt{\\frac{T_1}{T_2}} \\; (T\\text{ in K!})",
            examTip =
              "Thunder & Lightning shortcut: light arrives almost instantaneously (`3×10⁸ m/s`), while sound covers ~1 km every 3 seconds (`340 m/s`). If thunder rolls 6 s after lightning, storm distance `d = v × t` (ONE-WAY, NOT divided by 2!) = 340 × 6 = 2,040 m!",
            mechanismWhyHow =
              "Notice why an echo uses `d = vt/2` while lightning-to-thunder uses `d = vt`: an echo makes a **round trip** (you → cliff → you), whereas thunder travels **one way** (cloud → you)!",
            examIntelligence =
              "JAMB loves two counter-intuitive facts: (1) Doubling atmospheric pressure at constant T does **NOT** change sound speed in air; (2) Humid air transmits sound **FASTER** than dry air because water vapour molecules are lighter than nitrogen and oxygen!",
            recap =
              "Sound is mechanical longitudinal (no travel in vacuum). Fastest in solids. In air: v ∝ √T(K), increases slightly with humidity, INDEPENDENT of pressure. Echo d = vt/2 (min 17 m); two cliffs D = v(t₁+t₂)/2.",
            keyDistinctions =
              listOf(
                "Echo (round trip, d = vt/2, distinct reflection t ≥ 0.1 s) vs Thunder (one-way trip, d = vt).",
                "Echo (single clear repeat) vs Reverberation (prolonged overlapping reflections inside a hall).",
                "Temperature (v ∝ √T in Kelvin) & Humidity (v increases) vs Pressure at constant T (ZERO effect!).",
                "Infrasound (< 20 Hz) vs Audible (20 Hz–20 kHz) vs Ultrasound (> 20 kHz).",
              ),
            examTestAngles =
              listOf(
                "Calculate cliff distance or ocean depth via sonar pulse time using d = vt/2.",
                "Calculate total distance between two parallel cliffs from 1st and 2nd echo times t₁ and t₂.",
                "Find the temperature (in °C!) at which speed of sound doubles (T₂ = 4 T₁ in Kelvin!).",
                "Explain why sound travels farther at night or over calm water (downward atmospheric refraction).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "At a constant temperature of 27°C, the speed of sound in dry air is 340 m s⁻¹ at 1.0 atm. If the air pressure is doubled to 2.0 atm while keeping the temperature strictly at 27°C, what is the new speed of sound?",
                  options = listOf("170 m s⁻¹", "340 m s⁻¹", "481 m s⁻¹", "680 m s⁻¹"),
                  correctIndex = 1,
                  hint = "Recall v = √(γP/ρ). When P doubles at constant temperature, what happens to air density ρ?",
                  explanation = "By Boyle's law at constant T, doubling pressure P also doubles density ρ, so the ratio P/ρ (= RT/M) remains unchanged. Thus the speed of sound stays exactly 340 m s⁻¹!",
                  optionExplanations =
                    listOf(
                      "Incorrect — erroneously assumes speed is inversely proportional to pressure.",
                      "Correct — speed of sound in an ideal gas is independent of pressure at constant temperature.",
                      "Incorrect — computes 340 × √2 = 481 m/s, forgetting that density ρ doubles along with P!",
                      "Incorrect — assumes speed scales directly with pressure (2 × 340 = 680 m/s).",
                    ),
                ),
                MicroDrill(
                  prompt = "A hunter stands between two tall parallel vertical cliffs and fires a shot. She hears the first echo after 1.0 s and the second echo after 2.0 s. Taking sound speed as 340 m s⁻¹, how far apart are the two cliffs?",
                  options = listOf("170 m", "340 m", "510 m", "1,020 m"),
                  correctIndex = 2,
                  hint = "Find distance to each cliff separately using d = vt/2, then add d₁ + d₂.",
                  explanation = "Distance to nearer cliff d₁ = (340 × 1.0)/2 = 170 m. Distance to farther cliff d₂ = (340 × 2.0)/2 = 340 m. Total distance D = 170 + 340 = 510 m.",
                  optionExplanations =
                    listOf(
                      "Incorrect — gives only the distance to the nearer cliff (d₁ = 170 m), or the difference d₂ − d₁.",
                      "Incorrect — gives only the distance to the farther cliff (d₂ = 340 m).",
                      "Correct — D = v(t₁ + t₂)/2 = 340 × (1.0 + 2.0)/2 = 510 m.",
                      "Incorrect — forgets to divide the round-trip echo times by 2 (340 × 3.0 = 1,020 m).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Characteristics of Sound, Beats & The Doppler Effect",
            explanation =
              "A **musical note** originates from a regular, periodic vibration (clean repeating waveform), whereas **noise** comes from irregular, chaotic, non-periodic vibrations.\n\n" +
                "**Three Characteristics of a Musical Note** (know BOTH the ear's sensation AND the exact physical wave quantity!):\n" +
                "1. **Pitch** (shrillness vs deepness) → governed by **FREQUENCY (`f`)**. Higher frequency = higher pitch. Raising a note by **one octave** multiplies frequency by **2** (e.g., 256 Hz → 512 Hz; two octaves = 4×).\n" +
                "2. **Loudness** (subjective sensation) & **Intensity `I`** (objective energy per second per unit area, W m⁻²) → governed primarily by **AMPLITUDE (`I ∝ A²`)**! Doubling amplitude quadruples sound intensity. From a point source of power P radiating equally in all directions: **`I = P / (4πr²)`** (inverse-square law: `I ∝ 1/r²` — moving 3× farther drops intensity to 1/9!). Also increases with denser medium, larger vibrating surface area (soundboard), and resonance.\n" +
                "3. **Quality (Timbre)** → governed by **HARMONICS / OVERTONES** (number and relative strength of extra frequencies superposed on the fundamental, shaping the waveform). That is why middle C (256 Hz) at the same loudness sounds unmistakably different on a flute (pure sine, few overtones), guitar, piano, and violin!\n\n" +
                "**Acoustic Beats**: When two notes of nearly equal frequencies `f₁` and `f₂` sound together, they drift alternately in and out of phase, producing periodic swelling and fading of loudness (**beats**):\n" +
                "  **Beat frequency: `f_beat = |f₁ − f₂|`** (beats per second = Hz). Humans distinguish beats up to ~10 Hz. *Applications*: tuning musical instruments (adjust tension until beats vanish → `f₁ = f₂`) and finding unknown tuning-fork frequencies!\n" +
                "• **Wax vs Filing Rule (Essential JAMB Method!)**: If unknown fork X gives `b` beats/s with known fork `f₀`, then `f_X = f₀ + b` OR `f₀ − b`. To resolve which:\n" +
                "  – **Adding plasticine/wax** to prong increases inertia → **LOWERS** frequency.\n" +
                "  – **Filing** prong removes mass → **RAISES** frequency.\n" +
                "  Check which candidate shifts beat count in the observed direction!\n\n" +
                "**The Doppler Effect**: Apparent shift in observed frequency when a wave source and/or observer move relative to the medium. When distance is **closing** (ambulance approaching), wavefronts bunch up → shorter apparent `λ`, **higher pitch** (`f' > f`). When **separating** (ambulance passing away), wavefronts stretch → longer `λ`, **lower pitch** (`f' < f`).\n" +
                "  General formula: **`f' = f (v ± v_o) / (v ∓ v_s)`** (use upper signs for approach, lower signs for recession). Applications: police radar speed guns, medical Doppler ultrasound measuring blood-flow speed, weather radar, and astronomical **red-shift** (distant galaxies receding).",
            keyFormula = "I = \\frac{P}{4\\pi r^2} \\propto A^2 \\quad|\\quad f_{\\text{beat}} = |f_1 - f_2| \\quad|\\quad f' = f\\left(\\frac{v \\pm v_o}{v \\mp v_s}\\right)",
            examTip =
              "For beats wax/filing questions, ALWAYS draw the two candidate numbers on a mini number line around f₀ (e.g., 252 — 256 — 260), slide the candidate LEFT for wax (lower f) or RIGHT for filing (higher f), and check if its gap from f₀ shrinks or widens!",
            mechanismWhyHow =
              "Loudness is measured on the logarithmic **decibel (dB)** scale (`β = 10 log₁₀(I / I₀)`, where `I₀ = 10⁻¹² W m⁻²` threshold of hearing) because human ears respond logarithmically across 12 orders of magnitude (from a whisper ~20 dB to a jet engine ~130 dB pain threshold).",
            examIntelligence =
              "Never write 'Loudness depends on frequency' or 'Quality depends on amplitude' in WAEC Paper 2. The exact textbook pairing is: Pitch → Frequency; Loudness → Amplitude (and intensity); Quality/Timbre → Overtones/Harmonics!",
            recap =
              "Pitch↔f, Loudness↔A² (I ∝ 1/r²), Quality↔overtones. Beats: f_b = |f₁ − f₂|; wax lowers f, filing raises f. Doppler: approaching = higher f', receding = lower f'.",
            keyDistinctions =
              listOf(
                "Pitch (frequency f) vs Loudness (amplitude A / intensity I) vs Quality/Timbre (overtones/waveform).",
                "Intensity (objective, W m⁻², I ∝ A²/r²) vs Loudness (subjective physiological ear response, dB).",
                "Loading a tuning fork with WAX lowers its frequency; FILING a prong raises its frequency.",
                "Octave above f = 2f; musical unison = 1:1 ratio (0 beats/s).",
              ),
            examTestAngles =
              listOf(
                "Compute new sound intensity after moving to a new distance r₂ using I₁ r₁² = I₂ r₂².",
                "Determine exact unknown tuning-fork frequency from beat counts before and after loading with wax or filing.",
                "Calculate apparent frequency f' of an approaching/receding siren using Doppler's equation.",
                "Match oscilloscope waveforms of identical/different amplitude, period, and jaggedness to pitch, loudness, and timbre.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A small outdoor speaker radiates sound uniformly in all directions. At a distance of 2.0 m, the sound intensity is 1.6 W m⁻². Neglecting air absorption, what is the intensity at 8.0 m?",
                  options = listOf("0.10 W m⁻²", "0.20 W m⁻²", "0.40 W m⁻²", "0.80 W m⁻²"),
                  correctIndex = 0,
                  hint = "Use the inverse-square law I ∝ 1/r²: distance increases by a factor of 8.0 / 2.0 = 4.",
                  explanation = "I₂ = I₁ × (r₁ / r₂)² = 1.6 × (2.0 / 8.0)² = 1.6 × (1/4)² = 1.6 / 16 = 0.10 W m⁻².",
                  optionExplanations =
                    listOf(
                      "Correct — quadrupling distance reduces intensity by 4² = 16 times: 1.6 / 16 = 0.10 W m⁻².",
                      "Incorrect — divides by 8 instead of 4² = 16.",
                      "Incorrect — divides by 4 (uses 1/r instead of inverse-square 1/r²!).",
                      "Incorrect — only halves intensity.",
                    ),
                ),
                MicroDrill(
                  prompt = "An unknown tuning fork X produces 4 beats per second when sounded with a standard 256 Hz fork. When a tiny piece of wax is attached to fork X, the beat frequency drops to 2 beats per second. What was the original frequency of X?",
                  options = listOf("250 Hz", "252 Hz", "258 Hz", "260 Hz"),
                  correctIndex = 3,
                  hint = "Original X is either 256 − 4 = 252 Hz or 256 + 4 = 260 Hz. Wax LOWERS frequency—which candidate moves closer to 256 Hz when lowered?",
                  explanation = "Possible values: 252 Hz or 260 Hz. Adding wax increases mass and LOWERS X's frequency. If X were 252 Hz, lowering it (e.g., to 250 Hz) would INCREASE beats to 6/s. Since beats DROP to 2/s, X shifted from 260 Hz down to 258 Hz — so original f_X = 260 Hz!",
                  optionExplanations =
                    listOf(
                      "Incorrect — 250 Hz differs from 256 Hz by 6 Hz, not 4 Hz.",
                      "Incorrect — lowering 252 Hz with wax pushes it farther below 256 Hz, INCREASING beats instead of decreasing them.",
                      "Incorrect — 258 Hz is the frequency AFTER adding wax, not the original frequency!",
                      "Correct — 260 Hz gives 4 beats/s initially and drops to 258 Hz (2 beats/s) when waxed.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Stationary Waves in Stretched Strings & The Sonometer",
            explanation =
              "When two **identical progressive waves** of the same amplitude, frequency, and speed travel in **opposite directions** along the same line (for instance, a wave on a plucked guitar string reflecting off the fixed pegs), they superpose to form a **stationary (standing) wave**.\n\n" +
                "• **Nodes (N)**: permanent zero-displacement points (destructive interference).\n" +
                "• **Antinodes (A)**: maximum-displacement points (constructive interference).\n" +
                "• **Spacing Rules** (memorise!): Adjacent `N → N = λ/2`; Adjacent `A → A = λ/2`; Adjacent `N → A = λ/4`. So across **n consecutive nodes**, total span is **`(n − 1) × λ/2`**!\n\n" +
                "**Stretched String Fixed at Both Ends** (both ends MUST be Nodes!):\n" +
                "• **Fundamental (1st Harmonic, 1 loop, N–A–N)**: `L = λ₁ / 2 ⇒ λ₁ = 2L`, so `f₀ = v / (2L)`.\n" +
                "• **1st Overtone (2nd Harmonic, 2 loops, N–A–N–A–N)**: `L = λ₂ ⇒ f₁ = 2 f₀ = v / L`.\n" +
                "• **2nd Overtone (3rd Harmonic, 3 loops)**: `L = 3λ₃ / 2 ⇒ f₂ = 3 f₀ = 3v / (2L)`.\n" +
                "• **General nth Harmonic**: `f_n = n f₀ = n v / (2L)` (`n = 1, 2, 3, ...` — ALL integer harmonics present!).\n\n" +
                "**Wave Speed & Mersenne's Sonometer Formula**:\n" +
                "The transverse wave speed along a stretched wire of tension `T` (Newtons) and mass per unit length `μ = m / L` (kg m⁻¹) is **`v = √(T / μ)`**. Substituting into `f₀ = v / (2L)` gives:\n" +
                "  **`f₀ = (1 / 2L) √(T / μ)`**.\n" +
                "This yields the **Three Laws of Vibrating Strings** (verified on a **sonometer** using movable wooden bridges and a tiny inverted V-shaped **paper rider** that flies off when the wire hits resonance with a tuning fork!):\n" +
                "1. **Law of Length**: `f ∝ 1 / L` (at constant `T, μ`) → `f₁ L₁ = f₂ L₂`.\n" +
                "2. **Law of Tension**: `f ∝ √T` (at constant `L, μ`) → `f₁ / √T₁ = f₂ / √T₂`.\n" +
                "3. **Law of Mass (Linear Density)**: `f ∝ 1 / √μ` (at constant `L, T`). Since `μ = ρ A = ρ π d² / 4`, for wire of fixed density `ρ`, **`f ∝ 1 / d`** (thicker guitar bass strings produce lower pitch!).\n\n" +
                "*Note on the hollow wooden box* of a sonometer or acoustic guitar: the vibrating wire sets the wooden box and enclosed air into **forced vibrations** over a large surface area, dramatically boosting **loudness** without altering the pitch!",
            keyFormula = "f_n = \\frac{n}{2L}\\sqrt{\\frac{T}{\\mu}} \\; (n = 1, 2, 3\\dots) \\quad|\\quad v = \\sqrt{\\frac{T}{\\mu}} \\quad|\\quad \\text{N}\\to\\text{N} = \\frac{\\lambda}{2}",
            examTip =
              "Always check whether mass `m` given in a problem is the TOTAL mass of the wire (divide by L to get μ = m/L in kg m⁻¹!) or already linear density `μ` (in g/m or kg/m — remember 1 g/m = 10⁻³ kg/m!).",
            mechanismWhyHow =
              "Plucking a string right at its midpoint forces an antinode at `L/2`, suppressing even harmonics (which need a node at `L/2`) and producing a warm fundamental-rich tone. Plucking near the bridge excites high overtones, giving a brighter metallic twang!",
            examIntelligence =
              "Be careful with terminology: for a stretched string (and open pipe), **1st overtone = 2nd harmonic (`2f₀`)**, **2nd overtone = 3rd harmonic (`3f₀`)**, and in general **k-th overtone = (k + 1)-th harmonic**!",
            recap =
              "Standing wave: N→N = λ/2, N→A = λ/4. Stretched string supports ALL harmonics: f_n = (n/2L)√(T/μ). Sonometer box boosts loudness by forced vibrations; paper rider detects resonance.",
            keyDistinctions =
              listOf(
                "Adjacent nodes (N–N) = λ/2 (NOT λ!); node to next antinode (N–A) = λ/4.",
                "Stretched string harmonic count: 1st harmonic = f₀ (1 loop), 1st overtone = 2nd harmonic = 2f₀ (2 loops).",
                "Total mass m (kg) vs linear mass density μ = m/L (kg m⁻¹).",
                "Hollow guitar/sonometer box increases LOUDNESS (forced vibration of larger air mass), NOT pitch!",
              ),
            examTestAngles =
              listOf(
                "Compute wavelength λ from the distance spanning n consecutive nodes on a standing wave.",
                "Use proportional scaling (f ∝ √T / L) when both length and tension change simultaneously.",
                "Calculate fundamental frequency f₀ from wire length, total mass in grams, and hanging load mass M (T = Mg).",
                "Sketch a WAEC Paper 3 sonometer plot of f vs 1/L (straight line through origin, slope = ½√(T/μ)).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "On a stationary wave along a rope, the distance between the 1st node and the 5th consecutive node is 1.20 m. What is the wavelength λ of the wave?",
                  options = listOf("0.30 m", "0.48 m", "0.60 m", "2.40 m"),
                  correctIndex = 2,
                  hint = "Count the loops between Node 1 and Node 5: each loop (N → N) equals λ/2!",
                  explanation = "From the 1st node to the 5th node there are (5 − 1) = 4 loops. Each loop has length λ/2, so 4 × (λ/2) = 2λ = 1.20 m ⇒ λ = 0.60 m.",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides 1.20 by 4 loops giving the loop length (λ/2 = 0.30 m), forgetting to multiply by 2!",
                      "Incorrect — divides 2 × 1.20 by 5 nodes instead of (5 − 1) = 4 loops.",
                      "Correct — 4 loops = 2λ = 1.20 m ⇒ λ = 0.60 m.",
                      "Incorrect — treats 1.20 m as a single λ/2 loop instead of 4 loops.",
                    ),
                ),
                MicroDrill(
                  prompt = "A sonometer wire vibrates at a fundamental frequency of 150 Hz. If its vibrating length is HALVED and its tension is QUADRUPLED (same wire), what is its new fundamental frequency?",
                  options = listOf("150 Hz", "300 Hz", "600 Hz", "1,200 Hz"),
                  correctIndex = 2,
                  hint = "Apply f ∝ √T / L: halving L multiplies f by 2; quadrupling T multiplies f by √4 = 2.",
                  explanation = "f_new = f₀ × (L₁ / L₂) × √(T₂ / T₁) = 150 × (2) × √4 = 150 × 2 × 2 = 600 Hz.",
                  optionExplanations =
                    listOf(
                      "Incorrect — assumes the two changes cancel; BOTH shorter length AND tighter tension raise pitch!",
                      "Incorrect — accounts for only ONE of the two changes (forgets either L/2 or √4).",
                      "Correct — doubling from L/2 times doubling from √(4T) quadruples frequency: 4 × 150 = 600 Hz.",
                      "Incorrect — uses T linearly (4×) instead of √T (2×): 150 × 2 × 4 = 1,200 Hz!",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Air Columns in Pipes, End Correction & Resonance Tube Practical",
            explanation =
              "Blowing across bottles, flutes, trumpets, or organ pipes excites **longitudinal stationary sound waves** inside the trapped air column. At any **closed rigid end**, air molecules cannot move through the wall → **Displacement NODE (N)** (and pressure antinode). At any **open end**, air moves freely → **Displacement ANTINODE (A)** (pressure node).\n\n" +
                "1. **Closed Pipe (closed at ONE end, open at the other)**:\n" +
                "   • **Fundamental (1st harmonic)**: `L = λ₁ / 4 ⇒ f₀ = v / (4L)`.\n" +
                "   • **1st Overtone (3rd harmonic!)**: `L = 3λ₂ / 4 ⇒ f₁ = 3v / (4L) = 3 f₀`.\n" +
                "   • **2nd Overtone (5th harmonic!)**: `L = 5λ₃ / 4 ⇒ f₂ = 5v / (4L) = 5 f₀`.\n" +
                "   • **Rule**: Closed pipes produce **ODD harmonics ONLY** (`f₀, 3f₀, 5f₀, 7f₀...`)!\n\n" +
                "2. **Open Pipe (open at BOTH ends)**:\n" +
                "   • **Fundamental (1st harmonic)**: `L = λ₁ / 2 ⇒ f₀ = v / (2L)` — exactly **TWICE** the fundamental pitch of a closed pipe of equal length!\n" +
                "   • **1st Overtone (2nd harmonic)**: `L = λ₂ ⇒ f₁ = 2 f₀ = v / L`.\n" +
                "   • **2nd Overtone (3rd harmonic)**: `L = 3λ₃ / 2 ⇒ f₂ = 3 f₀`.\n" +
                "   • **Rule**: Open pipes produce **ALL integer harmonics** (`f₀, 2f₀, 3f₀, 4f₀...`), which gives open pipes (flute, recorder) a **richer, fuller tone quality** than closed pipes!\n" +
                "   • For an open pipe and closed pipe to emit the **SAME fundamental frequency**: `v/(2L_open) = v/(4L_closed) ⇒ L_open = 2 L_closed`.\n\n" +
                "3. **End Correction (`c`) & WAEC Paper 3 Resonance Tube Experiment**:\n" +
                "   Because air surges slightly beyond an open rim, the true antinode lies a small distance **`c ≈ 0.3 d`** (`d` = internal tube diameter) OUTSIDE the rim! (Closed pipe effective length = `L + c`; open pipe effective length = `L + 2c` since it has two open ends.)\n" +
                "   To measure speed of sound `v` in air using a vertical glass tube dipping into water (variable closed pipe) and a tuning fork of known frequency `f`:\n" +
                "   • **1st loudest resonance** (shortest air column `l₁`): **`l₁ + c = λ / 4`**.\n" +
                "   • **2nd loudest resonance** (raising tube to `l₂`): **`l₂ + c = 3λ / 4`**.\n" +
                "   • **Subtracting eliminates unknown `c`!**  `l₂ − l₁ = λ / 2  ⇒  λ = 2(l₂ − l₁)`  ⇒  **`v = 2 f (l₂ − l₁)`**!\n" +
                "   • Solving for **end correction `c`**: multiply first equation by 3 (`3l₁ + 3c = 3λ/4 = l₂ + c`) ⇒ **`c = (l₂ − 3l₁) / 2`**!\n\n" +
                "4. **Musical Instrument Families**: **Wind** (aerophones: flute, clarinet, kakaki, algaita, trumpet), **Stringed** (chordophones: guitar, violin, goje, molo), and **Percussion** (talking drum/*gangan*, bell, *ogene* gong, xylophone).",
            keyFormula = "f_{\\text{closed}} = \\frac{(2n-1)v}{4(L+c)} \\quad|\\quad f_{\\text{open}} = \\frac{nv}{2(L+2c)} \\quad|\\quad v = 2f(l_2 - l_1) \\quad|\\quad c = \\frac{l_2 - 3l_1}{2}",
            examTip =
              "If a closed pipe's fundamental is f₀, its **1st overtone is 3f₀** (NOT 2f₀!) and its **2nd overtone is 5f₀**. In an open pipe of the SAME length, fundamental is 2f₀ and 1st overtone is 4f₀!",
            mechanismWhyHow =
              "Notice that when pouring water into a tall empty bottle, the pitch steadily **RISES**: as the water level climbs, the trapped air column length `L` shrinks, so `f₀ = v / (4L)` increases continuously until full!",
            examIntelligence =
              "In WAEC Paper 3 resonance tube practicals, expect two precision marks for stating: (1) hold vibrating tuning fork prongs **vertically** right above the tube rim **without touching** the glass, (2) read the water **meniscus at eye level** to avoid parallax, and (3) locate resonance approaching from both longer and shorter lengths and average!",
            recap =
              "Closed pipe = odd harmonics (v/4L, 1st overtone = 3f₀). Open pipe = all harmonics (v/2L, richer quality). Resonance tube: v = 2f(l₂ − l₁) eliminates end correction; c = (l₂ − 3l₁)/2.",
            keyDistinctions =
              listOf(
                "Closed pipe (1 closed end): f₀ = v/4L, ODD harmonics only (1, 3, 5...), 1st overtone = 3f₀, effective length L + c.",
                "Open pipe (2 open ends): f₀ = v/2L, ALL harmonics (1, 2, 3...), 1st overtone = 2f₀, effective length L + 2c.",
                "Equal-length pipes: f_open = 2 × f_closed; Equal-fundamental pipes: L_open = 2 × L_closed.",
                "Paper 3 single resonance (v = 4fl₁) suffers end-correction error; two-resonance difference v = 2f(l₂ − l₁) cancels c!",
              ),
            examTestAngles =
              listOf(
                "Find fundamental, 1st overtone, and 2nd overtone of a closed or open organ pipe.",
                "Compute speed of sound v and end correction c from 1st and 2nd resonance tube lengths l₁ and l₂.",
                "Compare open vs closed pipe quality/timbre (open sounds richer because even harmonics are present).",
                "Interpret a closed-pipe standing-wave diagram (`N–A–N–A`) to identify harmonic number, λ, and f.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 500 Hz tuning fork produces the 1st resonance at air-column length l₁ = 16.0 cm and the 2nd resonance at l₂ = 50.0 cm in a vertical resonance tube. Calculate the speed of sound v and the end correction c.",
                  options = listOf(
                    "v = 320 m s⁻¹, c = 0.0 cm",
                    "v = 340 m s⁻¹, c = 1.0 cm",
                    "v = 340 m s⁻¹, c = 2.0 cm",
                    "v = 170 m s⁻¹, c = 1.0 cm",
                  ),
                  correctIndex = 1,
                  hint = "Use v = 2f(l₂ − l₁) with lengths in METRES, and c = (l₂ − 3l₁) / 2.",
                  explanation = "l₂ − l₁ = 50.0 − 16.0 = 34.0 cm = 0.34 m. v = 2 × 500 × 0.34 = 340 m s⁻¹. End correction c = (50.0 − 3 × 16.0) / 2 = (50.0 − 48.0) / 2 = 1.0 cm. Check: 16 + 1 = 17 cm = λ/4!",
                  optionExplanations =
                    listOf(
                      "Incorrect — uses v = 4fl₁ = 4 × 500 × 0.16 = 320 m/s, ignoring end correction c!",
                      "Correct — v = 2(500)(0.34) = 340 m s⁻¹ and c = (50 − 48)/2 = 1.0 cm.",
                      "Incorrect — forgets to divide (l₂ − 3l₁) = 2.0 cm by 2 when solving for c.",
                      "Incorrect — computes f(l₂ − l₁) = 170 m/s, forgetting that l₂ − l₁ = λ/2 (not λ)!",
                    ),
                ),
                MicroDrill(
                  prompt = "A closed organ pipe has a fundamental frequency of 170 Hz. What are its FIRST overtone and SECOND overtone respectively?",
                  options = listOf(
                    "340 Hz and 510 Hz",
                    "340 Hz and 680 Hz",
                    "510 Hz and 850 Hz",
                    "510 Hz and 1,020 Hz",
                  ),
                  correctIndex = 2,
                  hint = "A closed pipe emits ONLY odd harmonics: f₀, 3f₀, 5f₀, 7f₀...",
                  explanation = "For a closed pipe, odd harmonics only: fundamental = 170 Hz, 1st overtone (3rd harmonic) = 3 × 170 = 510 Hz, 2nd overtone (5th harmonic) = 5 × 170 = 850 Hz.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 2f₀ and 3f₀ apply to an OPEN pipe or stretched string, NOT a closed pipe!",
                      "Incorrect — picks even multiples 2f₀ and 4f₀ (which are forbidden in a closed pipe).",
                      "Correct — closed pipe overtones are 3f₀ = 510 Hz and 5f₀ = 850 Hz.",
                      "Incorrect — doubles 510 to 1,020 Hz (6f₀, an even harmonic) instead of taking 5f₀.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic10WavesSoundPractice.workedExamples,
      scenarios = PhysicsTopic10WavesSoundPractice.scenarios,
      misconceptions = PhysicsTopic10WavesSoundPractice.misconceptions,
      guidedPractice = PhysicsTopic10WavesSoundPractice.guidedPractice,
      masteryProject = PhysicsTopic10WavesSoundPractice.masteryProject,
      cheatSheet = PhysicsTopic10WavesSoundPractice.cheatSheet,
      labType = PracticalLabType.WAVE_OPTICS_BENCH,
      labBrief =
        "Explore all three interactive acoustics & wave benches below: (1) Closed vs Open Organ Pipe Standing Waves with air temperature speed control, (2) Sonometer Wire & Acoustic Beats Synthesizer, and (3) Progressive Wave Equation & Two-Cliff Echo / Sonar Bench.",
      exercises = PhysicsTopic10WavesSoundPractice.exercises,
    )
}
