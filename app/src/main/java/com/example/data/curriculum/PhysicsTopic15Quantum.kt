package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 15:
 * Photoelectric Effect, Bohr Atom, X-Rays & Semiconductors / Electronics.
 * Closes the Introductory Electronics, Semiconductors & Logic Gates syllabus gap against
 * JAMB UTME (Sections 30–31) and WAEC WASSCE (Section V).
 */
object PhysicsTopic15Quantum {

  val lesson: Lesson =
    Lesson(
      id = "phys_15_quantum_electronics",
      moduleId = "phys_mod_5",
      subjectId = "physics",
      title = "Photoelectric Effect, Bohr Atom, X-Rays & Semiconductors",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 30–31 • WAEC Sec. V Modern Physics & Introductory Electronics",
      prerequisites = listOf("phys_10_waves_sound", "phys_13_circuits_emf", "phys_14_em_ac"),
      dependencySummary =
        "Unifies wave frequency f = c/λ (Topic 10) and DC circuit currents (Topic 13) with Einstein photons, Bohr atomic levels, Coolidge X-rays, semiconductor p-n diode rectifiers, transistors, and binary logic gates.",
      learningOutcomes =
        listOf(
          "Apply Planck's photon energy (E = hf = hc/λ) and Einstein's photoelectric equation (hf = Φ + KE_max = Φ + eV_s), including KE_max vs f threshold graphs.",
          "Compute Bohr hydrogen transitions (ΔE = E_u − E_l = hf), contrast emission vs absorption line spectra, and explain thermionic emission and the CRO.",
          "Describe X-ray tube production, distinguish X-ray hardness (anode voltage) vs intensity (filament current), and compute De Broglie wavelength λ = h/(mv).",
          "Classify conductors, insulators, and semiconductors by band gap and temperature trend, and contrast n-type (Group V) vs p-type (Group III) doping.",
          "Trace p–n junction forward/reverse bias, compare half-wave vs 4-diode full-wave bridge rectification + capacitor smoothing, and identify Zener/LED/PV roles.",
          "Analyze BJT transistor current gain (I_E = I_B + I_C; β = I_C / I_B) and evaluate truth tables for NOT, AND, OR, NAND, NOR, and XOR digital logic gates.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 30 (Elementary Modern Physics: Bohr Atom, Spectra, Photoelectric Effect, Thermionic Emission, X-Rays & Duality) & Sec. 31 (Introductory Electronics: Semiconductors, Diodes, Transistors & Logic Gates)",
          waecSection = "WAEC WASSCE Physics Sec. V (Atomic/Quantum Physics, Wave-Particle Duality, Semiconductors & Basic Electronics)",
          jambObjectives =
            listOf(
              "Solve Einstein photoelectric problems (hf = Φ + ½mv²_max = Φ + eV_s) using 1 eV = 1.6 × 10⁻¹⁹ J and interpret KE_max vs frequency graphs.",
              "Calculate photon frequencies/wavelengths from Bohr energy-level transitions (ΔE = E₂ − E₁) and distinguish continuous, line emission, and absorption spectra.",
              "Explain thermionic emission, cathode-ray tubes (CRO), X-ray cutoff wavelength (eV = hc/λ_min), hardness vs intensity controls, and De Broglie wavelength λ = h/(mv).",
              "Distinguish p-type vs n-type extrinsic semiconductors, negative temperature coefficient of resistance, p–n junction diodes, rectification, and transistors.",
              "Evaluate logic levels and complete truth tables for AND, OR, NOT, NAND, NOR, and XOR logic gates.",
            ),
          waecObjectives =
            listOf(
              "State experimental laws of photoelectric emission and explain why wave theory failed to account for threshold frequency f₀ and instant emission.",
              "Draw labelled Coolidge X-ray tube schematics, Bohr energy-level transition arrows, and half/full-wave rectifier + capacitor smoothing waveforms.",
              "Explain majority vs minority charge carriers in forward- and reverse-biased p–n diodes and basic BJT current equations (I_E = I_B + I_C).",
              "Recognize ANSI/IEEE logic gate symbols and construct truth tables for single and two-gate combinations.",
            ),
          overlapSummary =
            "Both JAMB and WAEC prioritize Einstein's photoelectric equation & KE_max–f graph (slope = h, intercept = f₀), eV ↔ Joule conversions, Bohr ΔE = hf transitions, X-ray hardness vs intensity, n-type vs p-type doping, half/full-wave diode rectification, and standard digital logic gate truth tables.",
          jambSpecificFocus =
            "Fast numerical conversions between eV, Volts stopping potential V_s, and Joules (1.6×10⁻¹⁹), De Broglie λ = h/(mv), diode rectification output ripple frequency (f vs 2f), transistor current ratio I_C/I_B, and logic gate Boolean evaluations.",
          waecSpecificFocus =
            "Paper 2 explanations of why intensity increases photocurrent while frequency controls KE_max, why doped silicon remains electrically neutral, Zener/bridge-rectifier sketches, and structured truth tables for combined logic gates.",
          waecPracticalFocus =
            "WAEC Paper 3 & Laboratory Optics/Electronics Awareness: Plotting stopping potential V_s or KE_max against optical filter frequency f to measure Planck's constant h (slope = h/e) and threshold f₀; checking diode polarity safely using a multimeter ohmmeter/continuity range (forward low R, reverse ∞ R) plus current-limiting protective resistor.",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 30 & 31: Modern Physics & Introductory Electronics)",
              "WAEC WASSCE Physics Syllabus (Section V: Quantum Physics, X-Rays & Semiconductors/Electronics)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Quantum Physics & Electronics)",
              "Abbott, A. F. & Nelkon, M. — Principles of Physics (Atomic Spectra, X-Rays & Semiconductors)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Work Function (Φ) & Threshold Frequency (f₀)",
            definition = "Work function Φ = h f₀ is the minimum photon energy required to liberate a surface electron from a metal; f₀ is the minimum light frequency below which zero photoelectrons escape regardless of intensity.",
            simpleMeaning = "Exact escape toll price (Φ) and minimum light colour pitch (f₀) for electron ejection.",
            examUsage = "Fixed property of the metal ONLY — independent of beam brightness or intensity!",
          ),
          VocabularyEntry(
            term = "Stopping Potential (V_s)",
            definition = "Negative retarding voltage just sufficient to halt the fastest escaping photoelectrons (e V_s = KE_max = h f − Φ).",
            simpleMeaning = "Exact reverse push voltage measuring fastest electron kinetic energy.",
            examUsage = "If KE_max = 2.4 eV, stopping voltage V_s = 2.4 V immediately!",
          ),
          VocabularyEntry(
            term = "Thermionic Emission",
            definition = "Release of free conduction electrons from a heated metal filament surface inside a vacuum tube once thermal energy overcomes the surface barrier.",
            simpleMeaning = "Boiling electrons off a hot cathode wire in vacuum (used in CROs & X-ray tubes).",
            examUsage = "Photoelectric uses light photons; Thermionic uses heat!",
          ),
          VocabularyEntry(
            term = "De Broglie Wavelength (λ = h/mv)",
            definition = "Matter-wave wavelength associated with any moving particle of momentum p = m v, verified experimentally by electron beam diffraction.",
            simpleMeaning = "Wavy nature of moving electrons and matter particles.",
            examUsage = "Doubling particle momentum halves its De Broglie wavelength λ!",
          ),
          VocabularyEntry(
            term = "n-Type & p-Type Doping",
            definition = "Lacing pure Silicon (Group IV) with Group V Pentavalent donors (P, As → n-type, majority electrons) or Group III Trivalent acceptors (B, Ga, In → p-type, majority holes).",
            simpleMeaning = "Controlled impurity seeding to multiply charge carriers cleanly.",
            examUsage = "Both n-type and p-type crystals remain strictly electrically NEUTRAL overall!",
          ),
          VocabularyEntry(
            term = "Depletion Layer & Rectification",
            definition = "Insulating zone swept free of mobile carriers at a p–n junction (`~0.7 V` barrier in Si). A diode conducts on Forward Bias (+ to p) and blocks Reverse Bias (+ to n), converting AC into DC (Rectification).",
            simpleMeaning = "One-way electrical check valve turning wall AC into charger DC.",
            examUsage = "4-diode Bridge rectifier flips both half-cycles → ripple frequency doubles (50 Hz → 100 Hz)!",
          ),
          VocabularyEntry(
            term = "Transistor Current Gain (β)",
            definition = "Ratio of Collector current to tiny Base control current in a BJT (`β = I_C / I_B`), with total Emitter current `I_E = I_B + I_C`.",
            simpleMeaning = "Electronic current lever letting milliamps at Base switch Amps at Collector.",
            examUsage = "Since I_B is very small, collector current I_C ≈ I_E.",
          ),
          VocabularyEntry(
            term = "Universal Logic Gates (NAND & NOR)",
            definition = "Digital gates whose combinations alone can construct every other Boolean gate (NOT, AND, OR, XOR). Wiring both inputs of a NAND gate together creates a NOT inverter.",
            simpleMeaning = "All-purpose building-block logic chips inside every microchip.",
            examUsage = "NAND = NOT(A·B) gives 0 ONLY when all inputs are 1; NOR = NOT(A+B) gives 1 ONLY when all inputs are 0!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Planck Quanta & The Photoelectric Effect (hf = Φ + KE_max = Φ + eV_s)",
            explanation =
              "**Light as Energy Packets (Photons)**: Classical wave theory failed completely to explain why dazzling red light ejects zero electrons from zinc whereas faint ultraviolet light ejects them instantaneously! Planck and Einstein showed light travels in discrete energy bundles called **photons**:\n" +
                "  **`E = h f = h c / λ`**   (`h = 6.63 × 10⁻³⁴ J s`, `c = 3.0 × 10⁸ m/s`, `1 eV = 1.6 × 10⁻¹⁹ J`).\n\n" +
                "**Einstein's Photoelectric Equation (One-to-One Collision)**: Each photon surrenders ALL its energy `h f` to a single electron. First the electron pays the metal's escape toll (**Work Function `Φ = h f₀ = h c / λ₀`**); any surplus becomes maximum kinetic energy (**`KE_max = ½ m v_max² = e V_s`**):\n" +
                "  **`h f = Φ + KE_max`**  ⇒  **`KE_max = h f − Φ`**.\n" +
                "• **Five Laws of Photoelectric Emission**:\n" +
                "  1. Emission happens only if **`f ≥ f₀`** (equivalently **`λ ≤ λ₀`**!).\n" +
                "  2. Emission is **instantaneous** (`< 10⁻⁹ s`) even in ultra-dim light once `f > f₀`.\n" +
                "  3. Above `f₀`, **Brightness / Intensity** increases the **NUMBER** of photons per second ⇒ raises **Photoelectric Current** ONLY, **NEVER** increasing `KE_max` or stopping potential `V_s`!\n" +
                "  4. Only raising **Frequency `f`** (or shortening `λ`) increases **`KE_max`** and **`V_s`**.\n" +
                "  5. **Stopping Potential (`V_s`)** depends only on `f` and metal `Φ`, never on intensity.\n\n" +
                "**Graphical Exam Signature (`KE_max` vs `f`)**: Plotting `KE_max = h f − Φ` yields a straight line with **universal slope = Planck's constant `h`** (or **`h/e`** if plotting `V_s` vs `f`!), x-axis intercept = threshold frequency `f₀`, and negative y-intercept = `−Φ`. **Every metal produces PARALLEL lines with identical slope `h`!**",
            keyFormula = "E = hf = \\frac{hc}{\\lambda}   |   hf = \\Phi + KE_{\\max} = \\Phi + eV_s   |   f_0 = \\frac{\\Phi}{h}",
            examTip =
              "Keep the two golden controls separate: **INTENSITY (`brightness`) → PHOTOCURRENT (count of electrons)**; **FREQUENCY (`colour/pitch`) → MAX KINETIC ENERGY (`KE_max` & `V_s`)**! And remember **shorter wavelength `λ` means HIGHER energy (`E = hc/λ`)**, so emission happens when **`λ < λ₀`**, NOT `λ > λ₀`!",
            mechanismWhyHow =
              "Why do electrons escape with various kinetic energies from `0` up to `KE_max`? Electrons sitting deeper inside the crystal lose extra energy in atomic collisions on their way out, whereas surface electrons pay only `Φ` and retain full `KE_max = hf − Φ`!",
            examIntelligence =
              "Top-tested JAMB/WAEC Modern Physics area: unit conversions `eV ↔ J`, threshold `f₀` from `Φ/h`, reading slope `h` & intercept `−Φ` on `KE_max vs f` graphs, and predicting effects of brighter dim-blue vs bright-red beams.",
            recap =
              "One photon hits one electron: hf = Φ + KE_max = Φ + eV_s. Requires f > f₀ (or λ < λ₀). Frequency controls KE_max & V_s; Intensity controls electron count (current). KE_max vs f slope equals Planck's constant h for every metal.",
            keyDistinctions =
              listOf(
                "Increasing Light Intensity (more photons/s ⇒ higher current, SAME KE_max) vs Increasing Frequency f (more energy/photon ⇒ higher KE_max & V_s).",
                "Threshold Condition: Frequency f ≥ f₀ (greater than f₀) vs Wavelength λ ≤ λ₀ (shorter than λ₀!).",
                "KE_max vs f graph slope = h (Joules/Hz) vs V_s vs f graph slope = h/e (Volts/Hz).",
              ),
            examTestAngles =
              listOf(
                "Convert Photon energy E = hf or hc/λ into eV and subtract Work Function Φ to find KE_max and V_s.",
                "Extract threshold frequency f₀, work function Φ, and Planck's constant h directly from a KE_max vs f graph.",
                "Identify why changing brightness leaves stopping voltage V_s unchanged.",
                "Predict whether light of wavelength 400 nm vs 650 nm ejects electrons given λ₀.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Photons of energy 4.5 eV strike a potassium surface whose work function is Φ = 2.3 eV. If the beam brightness is then DOUBLED at the same wavelength, what happens to the stopping potential V_s?",
                  options = listOf(
                    "V_s stays strictly unchanged at 2.2 V while photocurrent doubles",
                    "V_s doubles to 4.4 V while photocurrent stays constant",
                    "V_s drops to 1.1 V because photons share energy",
                    "V_s becomes zero because double intensity cancels work function",
                  ),
                  correctIndex = 0,
                  hint = "Find KE_max = hf − Φ in eV first to read V_s; then remember brightness changes photon COUNT, not individual photon energy hf!",
                  explanation = "KE_max = 4.5 − 2.3 = 2.2 eV, so stopping potential V_s = 2.2 V. Doubling brightness doubles the rate of arriving photons (doubling photocurrent) without changing each photon's energy 4.5 eV, leaving V_s unchanged at 2.2 V.",
                  optionExplanations =
                    listOf(
                      "Correct — eV_s = 4.5 − 2.3 = 2.2 eV gives V_s = 2.2 V, unaffected by intensity.",
                      "Incorrect — intensity multiplies current, never individual electron kinetic energy or stopping voltage.",
                      "Incorrect — photons do not divide their energy among electrons.",
                      "Incorrect — higher intensity above threshold increases electron emission rate.",
                    ),
                ),
                MicroDrill(
                  prompt = "A certain metal has threshold frequency f₀ = 5.0 × 10¹⁴ Hz. Given Planck's constant h = 6.63 × 10⁻³⁴ J s and e = 1.60 × 10⁻¹⁹ C, calculate its work function Φ in Joules and in electron-volts (eV).",
                  options = listOf(
                    "3.32 × 10⁻¹⁹ J (2.07 eV)",
                    "1.33 × 10⁻⁴⁸ J (8.3 × 10⁻³⁰ eV)",
                    "3.32 × 10⁻¹⁹ J (0.48 eV)",
                    "6.63 × 10⁻¹⁹ J (4.14 eV)",
                  ),
                  correctIndex = 0,
                  hint = "Multiply Φ = h × f₀ in Joules first; then divide Joules by e = 1.60 × 10⁻¹⁹ to convert to eV!",
                  explanation = "Φ = h f₀ = (6.63 × 10⁻³⁴) × (5.0 × 10¹⁴) = 3.315 × 10⁻¹⁹ ≈ 3.32 × 10⁻¹⁹ J. Dividing by 1.60 × 10⁻¹⁹ J/eV gives 3.315 / 1.60 ≈ 2.07 eV.",
                  optionExplanations =
                    listOf(
                      "Correct — Φ = 6.63×10⁻³⁴ × 5.0×10¹⁴ = 3.32 × 10⁻¹⁹ J = 2.07 eV.",
                      "Incorrect — divides h by f₀ instead of multiplying h × f₀.",
                      "Incorrect — divides 1.60 by 3.32 inverted instead of Joules ÷ e.",
                      "Incorrect — multiplies by 10 × 10¹⁴ Hz instead of 5.0 × 10¹⁴ Hz.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Bohr Energy Levels, Atomic Spectra, Thermionic Emission & CRO",
            explanation =
              "**Bohr's Quantized Atom**: Niels Bohr proposed that atomic electrons occupy discrete allowed energy levels (**Ground state `E₁`** lowest/most negative, excited states `E₂, E₃...`, **Ionisation level `0 eV`**). An atom radiates or absorbs light **ONLY during a quantum jump between two rungs**:\n" +
                "  **`ΔE = E_upper − E_lower = h f = h c / λ`**.\n" +
                "  - **Downward transition (`E_upper → E_lower`)**: emits a sharp photon (**Line Emission Spectrum** — bright coloured lines on a black background, unique atomic fingerprint!).\n" +
                "  - **Upward transition (`E_lower → E_upper`)**: absorbs an exact matching photon from white light (**Line Absorption Spectrum** — dark Fraunhofer lines crossing a rainbow spectrum).\n" +
                "  - **Continuous Spectrum**: hot glowing solids/liquids/dense filament bulbs emitting all wavelengths continuously.\n\n" +
                "**Thermionic Emission & The Cathode Ray Oscilloscope (CRO)**:\n" +
                "• **Thermionic Emission**: Heating a tungsten or barium-oxide-coated cathode boils electrons off its surface into a vacuum. Accelerating them across anode voltage `V_a` imparts kinetic energy **`½ m v² = e V_a`** (used in TV picture tubes, X-ray tubes, and **CRO**).\n" +
                "• **Cathode Ray Properties**: Negatively charged fast electrons; travel in straight lines casting sharp Maltesian-cross shadows; spin a light mica paddle wheel (carry momentum); deflected toward `+` electric plate & bent perpendicularly by magnetic fields; trigger green glow on zinc sulphide fluorescent screens.\n" +
                "• **CRO Three Main Sections**: (1) **Electron Gun** (heated cathode, control grid brightness knob, focusing anode, accelerating anode); (2) **Deflection System** (**Y-plates** take input signal voltage vertically; **X-plates** driven by internal sawtooth time-base sweep horizontally); (3) **Fluorescent Screen** (displays voltage vs time waveforms & measures peak voltage, frequency, and short phase/time intervals!).",
            keyFormula = "\\Delta E = E_{\\text{upper}} - E_{\\text{lower}} = hf = \\frac{hc}{\\lambda}   |   \\frac{1}{2} m v^2 = e V_a",
            examTip =
              "For a **4-level atom (`n = 4`)**, how many distinct emission lines can electrons produce? **`n(n − 1) / 2 = 4 × 3 / 2 = 6` lines**! And remember: **Y-plates** move the CRO spot UP/DOWN (signal voltage), while **X-plates** sweep LEFT/RIGHT (time-base)!",
            mechanismWhyHow =
              "Why is the ground-state energy of hydrogen written negatively (`−13.6 eV`)? Zero energy (`0 eV`) marks a free electron just torn away from the proton; bound electrons sit lower inside an electrostatic potential well and need `+13.6 eV` added to escape (ionisation potential = `13.6 V`)!",
            examIntelligence =
              "JAMB & WAEC test `ΔE = E₂ − E₁` photon frequency/wavelength, counting `n(n−1)/2` transitions, contrasting continuous/emission/absorption spectra, cathode-ray particle properties, and identifying the CRO grid (brightness) vs Y-plates (voltage amplitude).",
            recap =
              "Bohr transition ΔE = E_u − E_l = hf = hc/λ (negative levels = bound; 0 = ionised). Hot filament emission gives cathode rays (½mv² = eV_a): electrons cast shadows, turn paddle wheels, and bend in E & B fields inside a CRO.",
            keyDistinctions =
              listOf(
                "Thermionic Emission (heat boils electrons off hot filament) vs Photoelectric Emission (high-frequency light knocks electrons off cold metal).",
                "Line Emission Spectrum (low-pressure excited gas → bright lines on dark background) vs Continuous Spectrum (hot glowing solid → unbroken rainbow).",
                "CRO Control Grid (controls beam brightness) vs Y-Plates (vertical input signal) vs X-Plates (horizontal time-base sweep).",
              ),
            examTestAngles =
              listOf(
                "Calculate photon energy/wavelength or minimum frequency from an energy-level diagram transition.",
                "Count maximum possible spectral emission lines from excited level n via n(n − 1)/2.",
                "Find electron speed v = √(2eV/m) leaving a cathode-ray anode gun.",
                "Contrast properties of cathode rays (particles with mass & −e charge) against X-rays (neutral EM waves).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An atom has ground state E₁ = −10.4 eV and excited levels E₂ = −5.6 eV and E₃ = −2.4 eV. What is the SHORTEST possible emission wavelength/highest photon energy when electrons drop between these three levels?",
                  options = listOf(
                    "3.2 eV (E₃ → E₂ transition)",
                    "4.8 eV (E₂ → E₁ transition)",
                    "8.0 eV (E₃ → E₁ transition)",
                    "12.8 eV (E₃ + E₁ sum)",
                  ),
                  correctIndex = 2,
                  hint = "Higher photon energy ΔE = hc/λ gives SHORTER wavelength λ — pick the LARGEST vertical drop ΔE = E_upper − E_lower!",
                  explanation = "The maximum energy drop among {−10.4, −5.6, −2.4} eV is from E₃ down directly to ground state E₁: ΔE_max = (−2.4) − (−10.4) = +8.0 eV, producing the highest frequency and shortest wavelength photon.",
                  optionExplanations =
                    listOf(
                      "Incorrect — (−2.4) − (−5.6) = 3.2 eV gives the LONGEST wavelength (smallest ΔE), not the shortest!",
                      "Incorrect — (−5.6) − (−10.4) = 4.8 eV is smaller than the direct E₃ → E₁ jump.",
                      "Correct — largest jump E₃ → E₁ releases (−2.4) − (−10.4) = 8.0 eV.",
                      "Incorrect — transition photon energy is difference E_u − E_l, never |E₃| + |E₁|.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which statement correctly pairs a Cathode Ray Oscilloscope (CRO) component with its function, and identifies one proof that cathode rays are charged particles rather than electromagnetic waves?",
                  options = listOf(
                    "Control grid sweeps time left-to-right; cathode rays pass undeflected through magnetic fields",
                    "Y-plates apply the vertical signal voltage; cathode rays are deflected by electric and magnetic fields",
                    "X-plates brighten the trace; cathode rays travel at exact speed of light in vacuum",
                    "Filament anode heats the screen directly; cathode rays carry zero momentum",
                  ),
                  correctIndex = 1,
                  hint = "Grid controls intensity, X-plates drive horizontal time-base, Y-plates display vertical voltage; remember charged particles bend in E and B fields!",
                  explanation = "Y-plates deflect the electron beam vertically in proportion to the input signal voltage (while X-plates provide the horizontal time sweep and control grid adjusts brightness). Unlike neutral light/X-rays, cathode rays are fast electrons that deflect in electric and magnetic fields and rotate light paddle wheels.",
                  optionExplanations =
                    listOf(
                      "Incorrect — X-plates handle time-base sweep, and cathode rays deflect strongly in B fields.",
                      "Correct — Y-plates display vertical input p.d., and deflection in E/B fields proves negative charge.",
                      "Incorrect — grid adjusts brightness, and cathode rays move slower than c (since they have mass!).",
                      "Incorrect — electrons collide with phosphor after acceleration and carry kinetic momentum m v.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "X-Ray Tubes, Hardness vs Intensity & Wave-Particle Duality",
            explanation =
              "**How X-Rays Are Produced (Inverse Photoelectric Effect!)**: Inside an evacuated Coolidge glass tube:\n" +
                "1. A low-voltage **filament heater current** boils off electrons by **thermionic emission**.\n" +
                "2. An ultra-high **anode accelerating voltage (`V ≈ 20 kV–100 kV`)** slams these fast electrons into a high-melting-point **Tungsten (W) or Molybdenum target** embedded in a **water-cooled Copper block**.\n" +
                "3. Over **99% of electron kinetic energy turns into target HEAT** (hence copper cooling fins/oil!); `< 1%` turns into short-wavelength **X-ray electromagnetic photons** (`λ ~ 10⁻¹¹ – 10⁻⁹ m`).\n\n" +
                "**Golden X-Ray Tube Control Rule (Exam Favourite!)**:\n" +
                "• **X-Ray INTENSITY** (total number of X-rays per second / brightness on X-ray film) is controlled **ONLY by the FILAMENT HEATER CURRENT** (controls electrons boiled off/s!).\n" +
                "• **X-Ray HARDNESS / PENETRATING POWER** (shortest wavelength `λ_min` & highest photon energy) is controlled **ONLY by the ANODE ACCELERATING VOLTAGE `V`** via:\n" +
                "  **`e V = h f_max = h c / λ_min`**  ⇒  Higher `kV` produces **shorter `λ_min`** (**Hard X-rays** penetrate deep bone/metal; **Soft X-rays** penetrate flesh only).\n" +
                "• **Two X-Ray Spectra**: Continuous **Bremsstrahlung** braking radiation (sharp minimum cutoff `λ_min`) + sharp **Characteristic K_α/K_β peaks** (unique to target metal atom jumps).\n\n" +
                "**Wave-Particle Duality & Heisenberg Uncertainty**:\n" +
                "• **Light acts as waves** in interference/diffraction/polarisation, and as **particles (photons)** in photoelectric emission, X-ray cutoff, and **Compton scattering** (`p = h/λ`).\n" +
                "• **Matter acts as waves (De Broglie)**: Any particle of mass `m` and speed `v` carries wavelength **`λ_dB = h / (m v) = h / √(2 m e V)`** (proven by Davisson–Germer **electron diffraction** rings — electron microscopes beat optical limits because faster electrons have tiny `λ_dB`!). **Heisenberg Uncertainty Principle** states `Δx · Δp ≥ h / (4π)` (you cannot pin down both exact position and exact momentum simultaneously).",
            keyFormula = "eV = hf_{\\max} = \\frac{hc}{\\lambda_{\\min}}   |   \\lambda_{\\text{dB}} = \\frac{h}{m v} = \\frac{h}{\\sqrt{2meV}}",
            examTip =
              "Memorize the two independent knobs on an X-ray machine: **Filament Current → INTENSITY (quantity)**; **Anode Voltage kV → HARDNESS / Penetration / `λ_min` (quality)**! And why water-cool the copper anode? Because **~99%** of electron energy heats the target!",
            mechanismWhyHow =
              "Why is there a sharp cutoff `λ_min` in X-ray emission regardless of target metal? The most energetic photon an X-ray tube can possibly create happens when one incoming electron dumps 100% of its kinetic energy `eV` into a SINGLE photon (`hf_max = eV`); even breaking in steps cannot exceed `eV`!",
            examIntelligence =
              "JAMB & WAEC frequently ask: `λ_min = hc/(eV)`, why ~99% heat requires copper cooling + Tungsten target, filament vs anode voltage controls, and `λ_dB = h/(mv)` for electrons/bullets.",
            recap =
              "X-rays convert high-speed electron KE into EM photons (eV = hf_max = hc/λ_min) + 99% target heat. Filament current sets Intensity; Anode kV sets Hardness. Moving particles carry De Broglie wave λ = h/(mv) shown by electron diffraction.",
            keyDistinctions =
              listOf(
                "X-Ray Filament Current (adjusts intensity / number of X-rays per second) vs Anode High Voltage V (adjusts penetration / hardness / cutoff λ_min).",
                "Photoelectric Effect (Photon → Electron emitted) vs X-Ray Bremsstrahlung (Fast Electron → Photon emitted).",
                "Wave evidence (interference, diffraction, electron diffraction) vs Particle evidence (photoelectric effect, Compton scattering).",
              ),
            examTestAngles =
              listOf(
                "Compute minimum X-ray wavelength λ_min = hc/(eV) for a given hospital anode kV.",
                "Identify how raising filament heating current vs raising anode kV changes X-ray beam properties.",
                "Explain roles of Tungsten target (high melting point & atomic number) and Copper block + fins (rapid heat removal).",
                "Calculate De Broglie wavelength λ = h/(mv) and identify electron diffraction as matter-wave proof.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A hospital X-ray tube operates at an anode accelerating voltage of 50 kV (5.0 × 10⁴ V). If the technician increases the FILAMENT heating current while keeping anode voltage at 50 kV, what changes, and what is the minimum X-ray wavelength λ_min? (h = 6.63 × 10⁻³⁴ J s, c = 3.0 × 10⁸ m/s, e = 1.60 × 10⁻¹⁹ C)",
                  options = listOf(
                    "Hardness increases; λ_min = 2.49 × 10⁻⁹ m",
                    "Intensity (beam strength) increases at unchanged hardness; λ_min = 2.49 × 10⁻¹¹ m",
                    "Both hardness and λ_min double; λ_min = 4.98 × 10⁻¹¹ m",
                    "Penetration drops to zero; λ_min = 1.24 × 10⁻¹⁰ m",
                  ),
                  correctIndex = 1,
                  hint = "Filament current changes ONLY electron emission rate (Intensity); calculate λ_min = (h c) / (e V) carefully with V = 50,000 V!",
                  explanation = "Increasing filament current boils off more electrons per second, raising X-ray INTENSITY without altering electron impact energy (50 keV), so hardness stays unchanged. Cutoff λ_min = (h c) / (e V) = (6.63×10⁻³⁴ × 3.0×10⁸) / (1.60×10⁻¹⁹ × 5.0×10⁴) = (1.989×10⁻²⁵) / (8.0×10⁻¹⁵) = 2.49 × 10⁻¹¹ m.",
                  optionExplanations =
                    listOf(
                      "Incorrect — filament current controls intensity (not hardness) and misplaces power-of-10 exponent by 100×.",
                      "Correct — filament current raises intensity at fixed hardness, and hc/(eV) = 2.49 × 10⁻¹¹ m.",
                      "Incorrect — neither hardness nor λ_min changes when anode voltage stays fixed at 50 kV.",
                      "Incorrect — raising filament current increases intensity rather than halting X-rays.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which experimental observation directly confirms Louis de Broglie's hypothesis that material particles such as electrons possess wave-like properties (λ = h / mv)?",
                  options = listOf(
                    "Electrons casting a sharp shadow behind a Maltese cross in a cathode-ray tube",
                    "A monoenergetic beam of electrons producing concentric interference/diffraction rings through a thin crystal foil",
                    "High-intensity red light failing to eject electrons from a zinc plate",
                    "X-rays passing straight through a strong magnetic field undeflected",
                  ),
                  correctIndex = 1,
                  hint = "Which phenomenon belongs EXCLUSIVELY to waves (and not particles travelling in straight lines)?",
                  explanation = "Interference and diffraction rings (Davisson–Germer / G. P. Thomson experiment) occur ONLY for waves; observing bright/dark concentric diffraction rings from an electron beam proves matter-wave wavelength λ = h/(mv).",
                  optionExplanations =
                    listOf(
                      "Incorrect — sharp shadows indicate straight-line rays rather than wave diffraction interference.",
                      "Correct — crystal diffraction interference rings by electrons directly confirm de Broglie matter waves.",
                      "Incorrect — photoelectric failure of red light demonstrates the PARTICLE (photon) nature of light, not electron waves.",
                      "Incorrect — straight passage in B simply confirms X-rays are uncharged EM waves.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Energy Bands, Intrinsic Silicon & Extrinsic Doping (n-Type vs p-Type)",
            explanation =
              "**Conductors, Semiconductors & Insulators**: Electrons in solids occupy the lower **Valence Band** or higher mobile **Conduction Band**, separated by a **Forbidden Energy Gap (`E_g`)**:\n" +
                "• **Metals** (`Cu, Al`): Bands overlap (`E_g = 0`) → huge sea of free electrons. Heating increases lattice collisions, so resistance **RISES** (**Positive Temp Coefficient**).\n" +
                "• **Insulators** (`glass, diamond, rubber`): Huge `E_g > 5 eV` → virtually zero conduction electrons.\n" +
                "• **Semiconductors** (**Silicon `E_g ≈ 1.1 eV`**, **Germanium `E_g ≈ 0.7 eV`**): Narrow gap! At 0 K it insulates; warming breaks covalent bonds creating **free negative electrons AND positive holes** equally (`n_e = n_h` in **Intrinsic** pure crystals). Therefore, **warming a pure semiconductor CAUSES ITS RESISTANCE TO DROP SHARPLY (Negative Temperature Coefficient — NTC!)**.\n\n" +
                "**Extrinsic Doping (Adding ~1 impurity atom per 10⁶ Si atoms)**:\n" +
                "1. **n-Type Semiconductor (Donor Doping)**: Replace a few Group IV Silicon atoms (`4` valence e⁻) with **Group V Pentavalent atoms** (`5` valence e⁻: **Phosphorus `P`, Arsenic `As`, Antimony `Sb`**). Four electrons form Si covalent bonds; the **5th electron** becomes a mobile conduction electron!\n" +
                "   • **Majority carriers = Electrons (`−`)**; **Minority carriers = Holes (`+`)**.\n" +
                "2. **p-Type Semiconductor (Acceptor Doping)**: Replace Silicon with **Group III Trivalent atoms** (`3` valence e⁻: **Boron `B`, Indium `In`, Gallium `Ga`, Aluminium `Al`**). Only 3 bonds fill, leaving an electron vacancy (**positive Hole**) that neighbour electrons hop into!\n" +
                "   • **Majority carriers = Holes (`+`)**; **Minority carriers = Electrons (`−`)**.\n" +
                "• **CRITICAL CHARGE TRAP**: Every donor/acceptor atom brings an equal nuclear proton count alongside its electrons — therefore **BOTH `n`-type AND `p`-type semiconductor bars are STRICTLY ELECTRICALLY NEUTRAL OVERALL (`Net Charge = 0`)**!",
            keyFormula = "\\text{Intrinsic: } n_e = n_h   |   \\text{n-type: Group V (P, As, Sb)}   |   \\text{p-type: Group III (B, Ga, In, Al)}",
            examTip =
              "Two unfailing exam checks: (1) **Net charge** of an `n`-type or `p`-type semiconductor crystal is **ZERO (neutral)** — 'n' stands for negative majority *carriers*, NOT negative net bar charge! (2) Heating **pure Silicon LOWERS resistance**, whereas heating **Copper RAISES resistance**!",
            mechanismWhyHow =
              "Why does adding just 1 Phosphorus atom per million Silicon atoms increase conductivity by more than 10,000×? Pure Si has very few thermally broken bonds at room temperature (~10¹⁰/cm³), whereas 1 ppm P immediately injects ~5×10¹⁶ free conduction electrons per cm³ without waiting for thermal heat!",
            examIntelligence =
              "JAMB Sec. 31 & WAEC Sec. V test: identifying Group V vs Group III dopants, majority vs minority carriers in n/p types, neutral net crystal charge, and temperature–resistance contrast between metals and semiconductors.",
            recap =
              "Semiconductors have narrow gap (~1 eV) and Negative Temperature Coefficient (warmer = lower R). n-type (Group V donors P/As → majority electrons); p-type (Group III acceptors B/In/Ga → majority holes). Both crystals remain electrically NEUTRAL.",
            keyDistinctions =
              listOf(
                "Heating effect: Metal wire (Resistance RISES with T) vs Intrinsic Semiconductor (Resistance DROPS as thermal e–h pairs form).",
                "n-Type Silicon (Group V donor, majority electrons, minority holes) vs p-Type Silicon (Group III acceptor, majority holes, minority electrons).",
                "Majority mobile carrier sign vs Whole doped crystal net charge (strictly NEUTRAL = 0 C!).",
              ),
            examTestAngles =
              listOf(
                "Name the exact group valency (Group III vs Group V) and element examples for p-type vs n-type doping.",
                "Predict net electric charge on an isolated bar of n-type germanium or p-type silicon (neutral!).",
                "Contrast resistance vs temperature curves for a copper filament vs a silicon thermistor.",
                "Identify majority and minority carriers in intrinsic, p-type, and n-type semiconductors.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Pure silicon (Group IV) is lightly doped with Phosphorus (Group V) to produce an n-type semiconductor. Identify (i) its majority and minority charge carriers, and (ii) the net overall electric charge on the isolated n-type silicon bar.",
                  options = listOf(
                    "(i) Majority electrons, minority holes; (ii) Negatively charged overall",
                    "(i) Majority electrons, minority holes; (ii) Electrically neutral (zero net charge)",
                    "(i) Majority holes, minority electrons; (ii) Positively charged overall",
                    "(i) Equal electrons and holes; (ii) Electrically neutral",
                  ),
                  correctIndex = 1,
                  hint = "Group V donors supply extra mobile conduction electrons (making electrons the majority), and every neutral Phosphorus atom added has equal protons and electrons!",
                  explanation = "Pentavalent Phosphorus donates an extra conduction electron per atom, so electrons are majority carriers and thermally created holes are minority carriers. Because neutral P atoms were added to neutral Si atoms, total protons still equal total electrons—net crystal charge is strictly ZERO (neutral)!",
                  optionExplanations =
                    listOf(
                      "Incorrect — confuses negative majority carrier type with net electrostatic charge of the neutral crystal.",
                      "Correct — Group V donor gives majority electrons, minority holes, and zero net crystal charge.",
                      "Incorrect — describes p-type majority holes and wrongly assumes net charge.",
                      "Incorrect — equal electrons and holes holds only for UNDOPED intrinsic silicon.",
                    ),
                ),
                MicroDrill(
                  prompt = "A copper coil and a pure intrinsic germanium rod sit side-by-side at 25 °C and are then warmed gently to 85 °C. How do their electrical resistances change and why?",
                  options = listOf(
                    "Copper resistance decreases; Germanium resistance increases",
                    "Copper resistance increases (stronger lattice vibration scattering); Germanium resistance decreases (more covalent electron–hole pairs released)",
                    "Both increase linearly with Kelvin temperature",
                    "Copper resistance increases; Germanium stays infinite until 1,000 °C",
                  ),
                  correctIndex = 1,
                  hint = "Metals already have abundant free electrons so heat only scatters them; semiconductors sit across a small ~0.7 eV gap where heat frees exponentially more carriers!",
                  explanation = "In Copper, thermal agitation increases electron-ion collisions, raising resistance. In intrinsic Germanium (E_g ≈ 0.7 eV), warming breaks many more covalent bonds, multiplying free electron–hole carrier density rapidly so resistance DROPS.",
                  optionExplanations =
                    listOf(
                      "Incorrect — completely reverses the temperature-coefficient behaviour of metals vs semiconductors.",
                      "Correct — metals show positive temperature coefficient (R rises), semiconductors show negative temperature coefficient (R drops).",
                      "Incorrect — semiconductors drop sharply in resistance as T increases.",
                      "Incorrect — Germanium's narrow 0.7 eV band gap already breaks bonds freely at modest warming.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "p–n Junction Diodes, Zener Voltage Regulation & AC-to-DC Rectification",
            explanation =
              "**Inside a p–n Junction**: Joining p-type and n-type silicon creates a central **Depletion Layer** empty of mobile carriers where diffused ions form an internal **barrier potential (`~0.7 V` for Si, `~0.3 V` for Ge)**:\n" +
                "• **Forward Bias (`+` terminal to `p`-anode, `−` terminal to `n`-cathode)**: External push squeezes majority carriers *against* the barrier → depletion layer narrows → once `V > 0.7 V`, **large forward current surges easily** (low resistance!).\n" +
                "• **Reverse Bias (`+` terminal to `n`-cathode, `−` terminal to `p`-anode)**: External field pulls carriers *away* from the junction → depletion layer widens → **blocks current (`R ≈ ∞`)** aside from microamp minority leakage until breakdown.\n\n" +
                "**Special Purpose Diodes**:\n" +
                "• **Zener Diode**: Designed to operate safely in sharp **reverse breakdown** at a precise voltage `V_Z` (e.g. `5.1 V`), used as a **DC voltage regulator**.\n" +
                "• **LED (Light-Emitting Diode)** & **Photodiode / Solar PV Cell**: LED emits visible photons under forward bias (`e⁻ + hole` recombination); Solar PV cells absorb sunlight to split electron–hole pairs creating DC EMF.\n\n" +
                "**AC-to-DC Rectification & Capacitor Filtering**:\n" +
                "1. **Half-Wave Rectifier (1 Diode)**: Passes positive AC half-cycles only, clipping negative halves completely → pulsating DC at original frequency **`f_out = f_in` (`50 Hz`)**.\n" +
                "2. **Full-Wave Rectifier (4-Diode Bridge OR 2-Diode Centre-Tap Transformer)**: Redirects *both* positive and negative half-cycles in the same direction through the load → doubles ripple frequency (**`f_out = 2 f_in` = `100 Hz`**!).\n" +
                "3. **Smoothing Filter**: Wiring a large **electrolytic capacitor in PARALLEL** across the DC load resistor charges up at wave peaks and slowly feeds current across gaps, turning bumpy pulses into **smooth steady DC** (exact stage inside every Nigerian laptop/phone charger!).",
            keyFormula = "\\text{Si Knee } \\approx 0.7\\text{ V}   |   \\text{Half-wave } f_{\\text{ripple}} = f   |   \\text{Full-wave Bridge } f_{\\text{ripple}} = 2 f",
            examTip =
              "Spot diode arrow direction instantly: the **Triangle Arrow points `P → N`** showing conventional current flow ONLY under **Forward Bias**! And a smoothing capacitor goes strictly **IN PARALLEL** across the output resistor, **NEVER** in series (series C would block DC output completely!).",
            mechanismWhyHow =
              "Why does a 4-diode bridge always deliver current in the SAME direction through the load resistor? During the positive half-cycle, two opposite bridge diodes conduct forward (`top → load → bottom`); during the negative half-cycle, the *other* diagonal pair conducts forward through the exact same top-to-bottom path across the load!",
            examIntelligence =
              "WAEC and JAMB test identifying forward vs reverse bias diagrams, half-wave vs full-wave bridge oscilloscope traces, ripple frequency doubling (`50 Hz → 100 Hz`), Zener reverse-bias regulation, and parallel capacitor smoothing.",
            recap =
              "Forward bias (+ to p, − to n) shrinks depletion layer → conducts past 0.7 V; Reverse bias widens it → blocks. 1 diode = half-wave (50 Hz); 4-diode bridge = full-wave (100 Hz); parallel capacitor smooths pulses into steady DC; Zener regulates in reverse breakdown.",
            keyDistinctions =
              listOf(
                "Forward Bias (+ to p, − to n → narrow depletion layer, high current) vs Reverse Bias (+ to n, − to p → wide depletion layer, blocks current).",
                "Half-wave rectifier (1 diode, loses negative half, ripple f) vs Full-wave bridge (4 diodes, flips negative half, ripple 2f).",
                "Regular rectifier diode (must NOT break down in reverse) vs Zener diode (engineered to regulate voltage inside reverse breakdown!).",
                "Solar Cell / LED polarity: LED emits photons when forward biased; Zener regulates when reverse biased.",
              ),
            examTestAngles =
              listOf(
                "Determine whether a diode shown in a battery-resistor circuit is forward biased or reverse biased and compute R_load current (ignoring/including 0.7 V knee).",
                "Sketch or identify oscilloscope waveforms before rectification, after half-wave, after full-wave bridge, and after parallel capacitor smoothing.",
                "Identify diode types matching roles: voltage stabilization (Zener), AC→DC rectification (p–n junction), optical display (LED), solar energy (PV).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 50 Hz AC mains transformer feeds a 4-diode full-wave bridge rectifier connected to a load resistor. What happens to (i) the output waveform's ripple frequency, and (ii) the output ripple when a large electrolytic capacitor is connected in PARALLEL with the load?",
                  options = listOf(
                    "(i) Ripple stays at 25 Hz; (ii) Capacitor blocks DC output to zero",
                    "(i) Ripple doubles to 100 Hz; (ii) Capacitor smooths pulses into nearly steady DC",
                    "(i) Ripple stays at 50 Hz; (ii) Capacitor inverts polarity every cycle",
                    "(i) Ripple drops to 0 Hz automatically; (ii) Capacitor decreases average DC voltage to zero",
                  ),
                  correctIndex = 1,
                  hint = "A full-wave bridge flips every negative half-cycle upward, placing two positive humps inside every 1/50 s cycle!",
                  explanation = "Flipping negative half-cycles positive puts 2 positive pulses in each original cycle, doubling ripple frequency from 50 Hz to 100 Hz. A parallel smoothing capacitor stores charge at each crest and discharges gently between crests, producing smooth DC.",
                  optionExplanations =
                    listOf(
                      "Incorrect — ripple doubles rather than halving, and a parallel capacitor preserves DC across the load.",
                      "Correct — full-wave bridge doubles ripple frequency (50 Hz → 100 Hz) and parallel C filters dips into steady DC.",
                      "Incorrect — 50 Hz ripple belongs to single-diode half-wave rectification only.",
                      "Incorrect — pure full-wave output before smoothing is strongly pulsating (not 0 Hz ripple).",
                    ),
                ),
                MicroDrill(
                  prompt = "Which combination of special semiconductor diodes matches these three tasks: (1) protecting a 5 V phone rail via steady reverse-breakdown voltage regulation, (2) glowing as a status indicator, and (3) converting sunlight directly to DC power?",
                  options = listOf(
                    "(1) Zener diode (reverse biased), (2) LED (forward biased), (3) Solar photovoltaic cell",
                    "(1) LED (reverse biased), (2) Zener diode (forward biased), (3) Thermistor",
                    "(1) Standard Si diode (forward biased), (2) Photodiode (reverse biased), (3) Transformer",
                    "(1) Zener diode (forward biased), (2) LDR, (3) Full-wave bridge",
                  ),
                  correctIndex = 0,
                  hint = "Check biasing polarity carefully: Zener stabilizes voltage in REVERSE breakdown, whereas LEDs emit light in FORWARD bias!",
                  explanation = "A Zener diode clamps voltage steadily when operated in reverse breakdown; an LED emits light when forward-biased; a photovoltaic solar p–n junction converts photons into DC electricity.",
                  optionExplanations =
                    listOf(
                      "Correct — Zener regulates in reverse breakdown, LED glows forward-biased, and PV cells convert light to DC.",
                      "Incorrect — reverses Zener and LED functions and confuses thermistor (heat sensor) with solar PV.",
                      "Incorrect — standard rectifier diode is not a voltage stabilizer and a transformer needs AC.",
                      "Incorrect — forward-biased Zener behaves just like an ordinary 0.7 V diode instead of regulating at V_Z.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Bipolar Junction Transistors (NPN / PNP): Amplifier & Sensor Switch",
            explanation =
              "**BJT Architecture (`Emitter – Base – Collector`)**: A Bipolar Junction Transistor sandwiches one semiconductor type between two of the opposite type (**NPN** or **PNP**). Its three regions have strictly distinct engineering specs:\n" +
                "1. **Emitter (`E`, shown with arrow!)**: Heavily doped to inject abundant majority carriers (arrow points **`N` direction**: out of E in **NPN**, into E in **PNP**).\n" +
                "2. **Base (`B`)**: **Ultra-thin and lightly doped** so >95% of carriers injected from E cross straight through B into the Collector rather than recombining!\n" +
                "3. **Collector (`C`)**: Moderately doped with **largest physical area** to collect carriers and dissipate heat.\n\n" +
                "**Active Amplifier Bias & Current Laws**: For a transistor to amplify cleanly, the **Base–Emitter (B–E) junction MUST be Forward Biased** (`~0.7 V` on for Si), while the **Base–Collector (B–C) junction MUST be Reverse Biased**!\n" +
                "• **Current Conservation**: **`I_E = I_B + I_C`** (always exact!).\n" +
                "• **Current Gain (`β` or `h_FE`)**: **`β = I_C / I_B`** (typically `50–200`) and **`α = I_C / I_E ≈ 0.98–0.99`**. Changing microamp Base current `I_B` controls huge milliamp Collector current `I_C`!\n" +
                "• **Two Primary Uses**: (1) **Linear Voltage/Current Amplifier** (in Common-Emitter configuration, output collector voltage is **180° inverted** relative to input base signal!); (2) **Electronic Switch** (driving a relay or streetlamp automatically with an **LDR** light-dependent resistor — when darkness increases LDR resistance, voltage divider pushes `V_BE > 0.7 V` and switches the LED/lamp ON!).",
            keyFormula = "I_E = I_B + I_C   |   \\beta = \\frac{I_C}{I_B}   |   \\alpha = \\frac{I_C}{I_E}",
            examTip =
              "Verify transistor type by the **Emitter Arrow**: **N-P-N → Not Pointing iN** (arrow points OUTWARD on Emitter)! And remember the Base is **ultra-thin and lightly doped**, while normal active operation keeps **B–E Forward** and **B–C Reverse**!",
            mechanismWhyHow =
              "Why can't we get a functioning transistor simply by soldering two separate diodes back-to-back? Without a single crystal whose middle Base layer is ultra-thin (micrometres wide!), carriers would recombine inside the Base wire immediately instead of sweeping into the reverse-biased Collector!",
            examIntelligence =
              "Covers JAMB Sec. 31 transistor structure & bias questions cleanly: `I_E = I_B + I_C`, `β = I_C/I_B`, thin lightly doped Base vs large Collector, NPN vs PNP arrow test, and Common-Emitter `180°` phase shift.",
            recap =
              "BJT = E (heavily doped, arrow shows conventional current), B (thin, lightly doped), C (largest). Active mode: B–E forward, B–C reverse. Laws: I_E = I_B + I_C and β = I_C / I_B. Acts as electronic switch (with LDR/thermistor) or 180°-inverting amplifier.",
            keyDistinctions =
              listOf(
                "NPN symbol (Emitter arrow points OUT — 'Not Pointing iN') vs PNP symbol (Emitter arrow points IN).",
                "Base layer (ultra-thin, lightly doped) vs Emitter (heavily doped) vs Collector (largest area for heat dissipation).",
                "Active bias: Base–Emitter FORWARD biased vs Base–Collector REVERSE biased.",
              ),
            examTestAngles =
              listOf(
                "Solve for I_E, I_B, I_C, or current gain β = I_C / I_B given any two quantities.",
                "Identify correct forward/reverse biasing across B–E and B–C junctions for amplification.",
                "Explain why Base must be very thin and lightly doped, and distinguish NPN vs PNP schematic symbols.",
                "Analyze an automatic night-lamp switch combining an LDR voltage divider and an NPN transistor.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An NPN silicon transistor operating in its active amplifier region has a tiny Base current I_B = 40 μA (0.040 mA) and Emitter current I_E = 4.04 mA. Calculate its Collector current I_C and current gain β.",
                  options = listOf(
                    "I_C = 4.08 mA and β = 102",
                    "I_C = 4.00 mA and β = 100",
                    "I_C = 4.00 mA and β = 0.010",
                    "I_C = 1.00 mA and β = 25",
                  ),
                  correctIndex = 1,
                  hint = "Remember I_E = I_B + I_C so I_C = I_E − I_B (keep both in mA!); then β = I_C / I_B!",
                  explanation = "From I_E = I_B + I_C: I_C = 4.04 − 0.040 = 4.00 mA. Current gain β = I_C / I_B = 4.00 mA / 0.040 mA = 100.",
                  optionExplanations =
                    listOf(
                      "Incorrect — adds I_B + I_E instead of subtracting I_E − I_B.",
                      "Correct — I_C = 4.04 − 0.04 = 4.00 mA and β = 4.00 / 0.040 = 100.",
                      "Incorrect — inverts β as I_B / I_C instead of I_C / I_B.",
                      "Incorrect — misplaces decimal places when converting 40 μA to mA.",
                    ),
                ),
                MicroDrill(
                  prompt = "Why is the central Base region of a bipolar junction transistor manufactured ultra-thin and lightly doped, and how are its two junctions biased during normal linear amplification?",
                  options = listOf(
                    "Thin/lightly doped so almost all emitter carriers pass straight to the collector without recombining; B–E Forward, B–C Reverse",
                    "Thin/lightly doped to block all current flow; B–E Reverse, B–C Forward",
                    "Thin/lightly doped to increase base heating; Both B–E and B–C Reverse biased",
                    "Heavily doped to trap minority carriers; Both B–E and B–C Forward biased",
                  ),
                  correctIndex = 0,
                  hint = "A working amplifier needs charge carriers injected cleanly across B–E (Forward) and swept across B to C (Reverse) with minimal Base loss!",
                  explanation = "Making the Base ultra-thin and lightly doped minimizes carrier recombination inside the Base so ~99% reach the Collector. Linear amplification requires Forward-biasing B–E (injecting carriers) and Reverse-biasing B–C (sweeping them to output).",
                  optionExplanations =
                    listOf(
                      "Correct — thin, lightly doped Base ensures high collector transfer with B–E Forward and B–C Reverse.",
                      "Incorrect — reverses active bias conditions completely.",
                      "Incorrect — reverse-biasing B–E cuts the transistor OFF so no amplification occurs.",
                      "Incorrect — forward-biasing both junctions puts the transistor into saturation rather than linear amplification.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 (CLOSES DIGITAL LOGIC GATES GAP!) ───────────────────────
          ConceptBlock(
            heading = "Digital Electronics & Logic Gates (NOT, AND, OR, NAND, NOR, XOR)",
            explanation =
              "**Binary Logic States**: Unlike continuous analog waves, **digital electronics** uses two discrete voltage states: **`1` (`HIGH` / True / ~5 V)** and **`0` (`LOW` / False / ~0 V)**. Logic gates combine inputs according to strict **Boolean Algebra** summarized in **Truth Tables**:\n\n" +
                "**The 6 Essential Logic Gates (`Inputs A, B → Output Y`)**:\n" +
                "1. **NOT (Inverter, `Y = Ā`)**: Triangle with small circle (inversion bubble) at tip. Flips single input: `0 → 1`, `1 → 0`.\n" +
                "2. **AND (`Y = A · B`)**: Flat back, D-shaped nose. Output **`1` ONLY when ALL inputs are `1`** (`00→0, 01→0, 10→0, 11→1`).\n" +
                "3. **OR (`Y = A + B`)**: Curved back, pointed nose. Output **`1` when AT LEAST ONE input is `1`** (`00→0, 01→1, 10→1, 11→1`).\n" +
                "4. **NAND (`Y = ¬(A · B)`)** *(Universal Gate)*: AND + bubble. Inverted AND: output **`0` ONLY when ALL inputs are `1`** (`00→1, 01→1, 10→1, 11→0`). Wiring inputs A and B together on a NAND gate turns it into a **NOT inverter**!\n" +
                "5. **NOR (`Y = ¬(A + B)`)** *(Universal Gate)*: OR + bubble. Inverted OR: output **`1` ONLY when ALL inputs are `0`** (`00→1, 01→0, 10→0, 11→0`).\n" +
                "6. **XOR (`Exclusive-OR`, `Y = A ⊕ B`)**: OR with double curved back. Output **`1` ONLY when inputs DIFFER** (`00→0, 01→1, 10→1, 11→0`).\n\n" +
                "**Evaluating Cascaded Gate Circuits**: Trace binary signals strictly left-to-right stage by stage! Example: `(A AND B)` feeding into a `NOT` gate equals a `NAND` gate; feeding `A = 1, B = 0` into `A → NOT → P` and `(P AND B) → Y` yields `P = 0` and `Y = 0 · 0 = 0`.",
            keyFormula = "\\text{NAND: } Y = \\overline{A\\cdot B}   |   \\text{NOR: } Y = \\overline{A+B}   |   \\text{XOR: } Y = A\\oplus B",
            examTip =
              "Quick Truth-Table Signatures (`2 inputs`): **`AND`** = `0,0,0,1` | **`NAND`** = `1,1,1,0` | **`OR`** = `0,1,1,1` | **`NOR`** = `1,0,0,0` | **`XOR`** = `0,1,1,0`! Look carefully for the **tiny circle bubble (`o`)** at a gate's tip — it flips the gate to `NAND` or `NOR`!",
            mechanismWhyHow =
              "Why are `NAND` and `NOR` called Universal Gates inside microchip fabrication? Combining simple NAND gates alone reproduces NOT (`tie inputs`), AND (`NAND + NOT`), OR (`invert inputs then NAND`), and XOR—letting chipmakers manufacture billions of identical transistors reliably!",
            examIntelligence =
              "Closes the JAMB Sec. 31 Digital Logic syllabus slot cleanly: expect identifying symbol shapes, completing 4-row truth tables, evaluating `NAND`/`NOR`/`XOR` outputs for `A=1, B=1`, and solving 2-stage combinational security-alarm circuits!",
            recap =
              "AND = 1 iff all 1. OR = 1 if any 1. Bubble inverts: NAND = 0 iff all 1; NOR = 1 iff all 0. XOR = 1 iff inputs differ. NAND & NOR are universal gates; trace combined gates strictly left-to-right.",
            keyDistinctions =
              listOf(
                "OR gate (outputs 1 for A=1, B=1) vs Exclusive-OR / XOR gate (outputs 0 when both inputs are 1!).",
                "NAND gate (0 ONLY when both inputs = 1) vs NOR gate (1 ONLY when both inputs = 0).",
                "AND symbol (flat input edge) vs OR symbol (curved concave input edge) + Inversion bubble 'o'.",
              ),
            examTestAngles =
              listOf(
                "Identify which logic gate matches a given 4-row truth table (00, 01, 10, 11).",
                "Evaluate final output Y of a 2-gate or 3-gate combination (e.g., Inverter + AND, or OR + NOR).",
                "Recognize NAND and NOR as universal gates and verify NOT conversion by joining inputs.",
                "Design or verify a practical 2-sensor interlock (e.g., lift moves only when Door Closed=1 AND Not Overloaded=1).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A two-input logic gate produces output Y = 1 ONLY when A = 0 and B = 0, and outputs Y = 0 for (0,1), (1,0), and (1,1). Which single standard gate does this truth table describe?",
                  options = listOf("NAND gate", "NOR gate", "XOR gate", "AND gate"),
                  correctIndex = 1,
                  hint = "Compare the 4-row output column (1, 0, 0, 0) against OR's table (0, 1, 1, 1)!",
                  explanation = "An OR gate gives (0, 1, 1, 1). Inverting every output yields (1, 0, 0, 0) — which is a NOR gate (NOT-OR), producing HIGH (1) strictly when both inputs are LOW (0).",
                  optionExplanations =
                    listOf(
                      "Incorrect — NAND outputs (1, 1, 1, 0), giving 0 ONLY when both inputs are 1.",
                      "Correct — NOR = NOT(A + B) yields (1, 0, 0, 0), outputting 1 exclusively at (0, 0).",
                      "Incorrect — XOR outputs (0, 1, 1, 0), giving 1 only when inputs differ.",
                      "Incorrect — AND outputs (0, 0, 0, 1), giving 1 exclusively at (1, 1).",
                    ),
                ),
                MicroDrill(
                  prompt = "In a digital lift-safety circuit, Door-Closed sensor A = 1 and Overload sensor B = 1 (overloaded). Sensor B passes through a NOT gate first into pin 2 of a 2-input AND gate, while A connects directly to pin 1. What are the NOT-gate output and the final AND-gate output Y?",
                  options = listOf(
                    "NOT output = 1; Final Y = 1 (lift moves)",
                    "NOT output = 0; Final Y = 0 (lift blocked)",
                    "NOT output = 1; Final Y = 0 (lift blocked)",
                    "NOT output = 0; Final Y = 1 (lift moves)",
                  ),
                  correctIndex = 1,
                  hint = "Evaluate step-by-step left to right: B = 1 enters NOT → B̄ = 0; then combine A = 1 and B̄ = 0 in AND!",
                  explanation = "Since Overload B = 1 enters the NOT inverter, pin 2 receives B̄ = 0. Combining A = 1 and B̄ = 0 inside the AND gate yields Y = 1 · 0 = 0 (safety interlock blocks lift while overloaded!).",
                  optionExplanations =
                    listOf(
                      "Incorrect — forgets to invert B = 1 through the NOT gate.",
                      "Correct — NOT(1) = 0, then AND(1, 0) = 0 cleanly blocks the lift!",
                      "Incorrect — NOT(1) cannot equal 1.",
                      "Incorrect — AND(1, 0) outputs 0 rather than 1.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic15QuantumPractice.workedExamples,
      scenarios = PhysicsTopic15QuantumPractice.scenarios,
      misconceptions = PhysicsTopic15QuantumPractice.misconceptions,
      guidedPractice = PhysicsTopic15QuantumPractice.guidedPractice,
      masteryProject = PhysicsTopic15QuantumPractice.masteryProject,
      cheatSheet = PhysicsTopic15QuantumPractice.cheatSheet,
      labType = PracticalLabType.QUANTUM_NUCLEAR_LAB,
      labBrief =
        "Explore all three Modern Physics & Electronics benches below: (1) Photoelectric Threshold & KE_max vs f Simulator, (2) p–n Junction Diode Bias & Half/Full-Wave Bridge CRO Rectifier, and (3) Digital Logic Gate Simulator & Live Truth Table!",
      exercises = PhysicsTopic15QuantumPractice.exercises,
    )
}
