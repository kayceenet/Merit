package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 01, Topic 1:
 * Measurements, Fundamental & Derived Quantities, SI Units, Precision Instruments,
 * Experimental Errors, and Dimensional Analysis.
 *
 * Syllabus basis: JAMB UTME Physics Section 1 & WAEC WASSCE Physics Section I / Paper 3 Practical.
 */
object PhysicsTopic01Units {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_01_units",
      moduleId = "phys_mod_1",
      subjectId = "physics",
      title = "SI Units, Precision Tools, Errors & Dimensions",
      durationMinutes = 35,
      syllabusTag = "JAMB Sec. 1 • WAEC Sec. I & Paper 3 Practical",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 1 (Measurements & Units)",
          waecSection = "WAEC WASSCE Physics Sec. I (Concepts of Matter & Measurement)",
          jambObjectives =
            listOf(
              "Identify the seven fundamental physical quantities and their SI base units, and distinguish them from derived and dimensionless quantities.",
              "Convert accurately between metric prefixes, standard form, areas, volumes, densities, and speeds.",
              "Select suitable instruments for length, mass, weight, volume, and time and compute readings with zero-error correction.",
              "Estimate measurement uncertainties, identify error types, and apply significant figure rules.",
              "Determine dimensions of physical quantities, check equation homogeneity, and derive simple physical relationships.",
            ),
          waecObjectives =
            listOf(
              "Define fundamental and derived quantities/units with SI symbols and base-unit equivalents.",
              "Describe the structure, least count, reading procedure, and precautions for metre rule, vernier caliper, micrometer screw gauge, balances, measuring cylinder, Eureka can, stopwatch, and ticker-tape timer.",
              "Distinguish between mass and weight (definitions, instruments, SI units, variation with location).",
              "Contrast accuracy with precision and random with systematic errors; propagate percentage uncertainties.",
              "Apply dimensional analysis to test validity of equations, derive expressions, and state its limitations.",
            ),
          overlapSummary =
            "Both JAMB and WAEC test the 7 SI base units, derived units, vernier/micrometer scale reading with signed zero error, mass vs weight, error types, and [M][L][T] dimensional analysis.",
          jambSpecificFocus =
            "Rapid 40–60 s discrimination of derived vs base lists, identical-dimension pairs (e.g. Work vs Torque), negative zero-error traps, compound unit conversions, and percentage error powers.",
          waecSpecificFocus =
            "Structured Paper 2 derivations (e.g. deducing [G] or T = k√(l/g)), clear tabular comparisons of mass vs weight, full labelled diagrams, and stating limitations of dimensional analysis.",
          waecPracticalFocus =
            "Paper 3 requires reading real/simulated vernier & micrometer scales, quoting readings to consistent decimal places (e.g. 2 d.p. in cm for vernier, 2 d.p. in mm for micrometer), recording valid precautions against parallax/zero error, and keeping 3 s.f. in slopes.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Section 1: Measurements and Units",
              "Official WAEC WASSCE Physics Syllabus — Section I & Paper 3 Practical Guidelines",
              "BIPM SI Brochure (9th ed.) base-unit definitions and metric prefix conventions",
              "Standard SS1–SS3 Physics reference treatment (New School Physics / Senior Secondary Physics scope); all practice items are original exam-style questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "Powers of ten and scientific notation (a × 10ⁿ where 1 ≤ a < 10)",
          "Laws of indices: xᵃ · xᵇ = xᵃ⁺ᵇ, xᵃ / xᵇ = xᵃ⁻ᵇ, (xᵃ)ᵇ = xᵃᵇ",
          "Solving two linear simultaneous equations in two unknowns",
        ),
      dependencySummary =
        "Every quantitative topic in Physics—from Kinematics and Gas Laws to Electricity and Nuclear Decay—depends on expressing inputs in coherent SI units, reading laboratory scales with known uncertainty, and checking equations for dimensional consistency.",
      learningOutcomes =
        listOf(
          "Classify any physical quantity as fundamental, derived, or dimensionless and express its SI unit in base form.",
          "Convert fluently across metric prefixes, squared areas, cubed volumes, density (g/cm³ ↔ kg/m³), and speed (km/h ↔ m/s).",
          "Read metre rules, vernier calipers (0.01 cm), and micrometer screw gauges (0.01 mm) and correct both positive and negative zero errors.",
          "Select the proper instrument for mass, weight, regular/irregular volume, and time, including ticker-tape timer intervals.",
          "Distinguish accuracy from precision, random from systematic errors, apply significant figures, and propagate percentage uncertainties.",
          "Use dimensional analysis to check equation homogeneity, derive formulas such as T = k√(l/g), and state the limitations of the method.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Physical Quantity",
            definition = "Any measurable property of a body, substance, or phenomenon expressed as a numerical magnitude multiplied by a standard unit.",
            simpleMeaning = "A property you can measure with an instrument—always written as a number plus a unit (e.g. 4.5 kg, not just 4.5).",
            examUsage = "WAEC Paper 2 penalizes naked numbers lacking units in final answers (A1 mark).",
          ),
          VocabularyEntry(
            term = "Fundamental (Base) Quantity",
            definition = "An independent physical quantity defined by an international standard that cannot be expressed in terms of simpler physical quantities.",
            simpleMeaning = "One of the 7 core building blocks of the SI system (m, kg, s, A, K, mol, cd).",
            examUsage = "JAMB mixes one base quantity into derived options (or vice versa) to test strict recall.",
          ),
          VocabularyEntry(
            term = "Derived Quantity",
            definition = "A physical quantity obtained by combining two or more fundamental quantities through multiplication or division according to a physical law.",
            simpleMeaning = "A quantity built from base units, such as speed (m/s), force (kg·m/s²), or pressure (kg·m⁻¹·s⁻²).",
            examUsage = "Examiners ask candidates to unpack named units like newton, joule, watt, volt, or pascal into kg, m, s, and A.",
          ),
          VocabularyEntry(
            term = "Least Count (Smallest Reading)",
            definition = "The smallest change in a physical quantity that a measuring instrument can reliably resolve without guessing between graduations.",
            simpleMeaning = "The size of one single step on an instrument's finest scale.",
            examUsage = "Metre rule = 1 mm (0.1 cm), Vernier caliper = 0.1 mm (0.01 cm), Micrometer = 0.01 mm (0.001 cm).",
          ),
          VocabularyEntry(
            term = "Zero Error (e₀)",
            definition = "A systematic non-zero scale reading displayed by an instrument when its measuring faces are fully closed or no load is applied.",
            simpleMeaning = "A built-in offset showing the scale does not start cleanly at 0.00.",
            examUsage = "Always apply True Reading = Observed − (Signed Zero Error). Positive subtracts; negative adds.",
          ),
          VocabularyEntry(
            term = "Parallax Error",
            definition = "An apparent shift in the position of a pointer, mark, or liquid meniscus against a scale caused by viewing obliquely rather than perpendicularly.",
            simpleMeaning = "Misreading a scale because your eye is tilted to one side instead of straight across.",
            examUsage = "Standard WAEC practical precaution: 'I ensured my eye was vertically opposite / at right angles to the mark when reading.'",
          ),
          VocabularyEntry(
            term = "Accuracy vs Precision",
            definition = "Accuracy is closeness of a measured value to the true accepted value; precision is the degree of agreement (reproducibility) among repeated measurements.",
            simpleMeaning = "Accurate = hits the true bullseye; Precise = repeated shots cluster tightly together (even if off-centre).",
            examUsage = "A micrometer with uncorrected +0.50 mm zero error is highly precise but inaccurate.",
          ),
          VocabularyEntry(
            term = "Dimensional Homogeneity",
            definition = "The principle that every additive term on both sides of any physically valid equation must possess the exact same dimensional formula.",
            simpleMeaning = "You can only equate, add, or subtract quantities that share the same physical dimensions.",
            examUsage = "Used in WAEC/JAMB to verify formulas like v² = u² + 2as or find unknown constants inside equations.",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic01UnitsPractice.workedExamples,
      scenarios = PhysicsTopic01UnitsPractice.scenarios,
      labType = PracticalLabType.MEASUREMENT_VECTOR_LAB,
      labBrief =
        "Switch between the Micrometer Screw Gauge (0.01 mm) and Vernier Caliper (0.01 cm) benches below. Inspect the closed-jaw zero-error view, align scale marks live, and verify True Reading = Observed − (±e₀).",
      exercises = PhysicsTopic01UnitsPractice.exercises,
      misconceptions = PhysicsTopic01UnitsPractice.misconceptions,
      guidedPractice = PhysicsTopic01UnitsPractice.guidedPractice,
      masteryProject = PhysicsTopic01UnitsPractice.masteryProject,
      cheatSheet = PhysicsTopic01UnitsPractice.cheatSheet,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // 1/7: Fundamental, Derived & Dimensionless Quantities
      ConceptBlock(
        heading = "Fundamental, Derived & Dimensionless SI Quantities",
        explanation =
          "Physics describes nature quantitatively using measurements made of two inseparable parts: a numerical value (magnitude) and a standard unit (e.g. 5.0 m). To prevent confusion across countries and laboratories, scientists adopted the Système International d'Unités (SI). The SI rests on exactly seven independent fundamental (base) quantities: (1) Length l — metre (m), (2) Mass m — kilogram (kg), (3) Time t — second (s), (4) Electric current I — ampere (A), (5) Thermodynamic temperature T — kelvin (K), (6) Amount of substance n — mole (mol), and (7) Luminous intensity I_v — candela (cd). Notice that electric charge (coulomb = A·s) and weight (newton = kg·m·s⁻²) are NOT fundamental—they are derived. Derived quantities are constructed by multiplying or dividing base quantities via defining equations: speed = distance/time (m·s⁻¹), acceleration = Δv/t (m·s⁻²), force = ma (kg·m·s⁻² = N), pressure = F/A (kg·m⁻¹·s⁻² = Pa), work/energy = Fd (kg·m²·s⁻² = J), and power = W/t (kg·m²·s⁻³ = W). Finally, a ratio of two identical quantities cancels all units to give a dimensionless quantity, such as relative density, strain, refractive index, efficiency, and coefficient of friction.",
        keyFormula =
          "1\\text{ N} = 1\\text{ kg}\\cdot\\text{m}\\cdot\\text{s}^{-2}   |   1\\text{ Pa} = 1\\text{ kg}\\cdot\\text{m}^{-1}\\cdot\\text{s}^{-2}   |   1\\text{ J} = 1\\text{ kg}\\cdot\\text{m}^{2}\\cdot\\text{s}^{-2}   |   1\\text{ W} = 1\\text{ kg}\\cdot\\text{m}^{2}\\cdot\\text{s}^{-3}",
        mechanismWhyHow =
          "Because the SI is coherent, multiplying or dividing base units produces derived units with a numerical factor of exactly 1—for instance, 1 N = 1 kg × 1 m/s² requires no extra conversion constant. Unit symbols honouring scientists begin with a capital letter (N, J, W, Pa, A, K), while the full written unit names stay lowercase (newton, joule, watt, kelvin).",
        keyDistinctions =
          listOf(
            "Temperature SI base unit is kelvin (K), NOT degree Celsius (°C) — and never write °K.",
            "Electric current (ampere, A) is fundamental; electric charge (coulomb, C = A·s), voltage (V), and resistance (Ω) are derived.",
            "Mass (kilogram, kg) is fundamental (and is the only base unit whose name already carries a prefix 'kilo'); weight (N) is a derived force.",
            "Plane angle (radian = arc length / radius) and solid angle (steradian = area / r²) are dimensionless supplementary units with named ratios.",
            "Pure dimensionless ratios without units: relative density, tensile strain (e/L), refractive index (sin i / sin r), coefficient of friction (μ), mechanical advantage, and velocity ratio.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Pick the single list containing ONLY fundamental (or ONLY derived) quantities, often planting 'electric charge', 'area', 'volume', or 'weight' as traps.",
            "WAEC Objective: Express a named unit such as newton-second (N·s), watt (W), or volt (V = J/C = kg·m²·s⁻³·A⁻¹) in terms of base units.",
            "WAEC Theory (Paper 2): Define fundamental and derived quantities and give three examples of each with their SI units and symbols.",
          ),
        examTip =
          "Spot unit-vs-quantity confusion: 'kelvin' is a UNIT, whereas 'thermodynamic temperature' is the QUANTITY. Examiners slip unit names into quantity lists!",
        recap =
          "7 base quantities (m, kg, s, A, K, mol, cd) build every derived unit; ratios of identical quantities are dimensionless.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which set contains ONLY fundamental SI physical quantities?",
              options =
                listOf(
                  "Mass, Weight, Time",
                  "Length, Mass, Electric current",
                  "Electric charge, Temperature, Length",
                  "Volume, Time, Amount of substance",
                ),
              correctIndex = 1,
              hint = "Check each item against the 7 SI base quantities: length, mass, time, current, temperature, amount of substance, luminous intensity.",
              explanation = "Length (m), mass (kg), and electric current (A) are three of the seven independent SI base quantities.",
              optionExplanations =
                listOf(
                  "Weight (W = mg, unit N) is a derived gravitational force, not a fundamental quantity.",
                  "All three—length (m), mass (kg), and electric current (A)—are official SI base quantities.",
                  "Electric charge (Q = It, unit C = A·s) is derived from current and time.",
                  "Volume (L³, unit m³) is derived from length cubed.",
                ),
            ),
            MicroDrill(
              prompt = "Which of the following physical quantities is completely dimensionless (has no SI base unit)?",
              options =
                listOf(
                  "Density",
                  "Relative density",
                  "Surface tension",
                  "Impulse",
                ),
              correctIndex = 1,
              hint = "Look for a ratio comparing two quantities of the exact same kind.",
              explanation = "Relative density = (density of substance) / (density of water), so kg·m⁻³ cancels kg·m⁻³.",
              optionExplanations =
                listOf(
                  "Density = mass/volume has unit kg·m⁻³ and dimensions M L⁻³.",
                  "Relative density divides one density by another density, cancelling all units cleanly.",
                  "Surface tension = force/length has unit N·m⁻¹ (kg·s⁻²) and dimensions M T⁻².",
                  "Impulse = force × time has unit N·s (kg·m·s⁻¹) and dimensions M L T⁻¹.",
                ),
            ),
          ),
      ),

      // 2/7: Metric Prefixes, Standard Form & Compound Unit Conversions
      ConceptBlock(
        heading = "Metric Prefixes, Standard Form & Unit Conversions",
        explanation =
          "Measurements in Physics span extremes—from the diameter of an atomic nucleus (≈ 10⁻¹⁵ m) to the distance from Earth to the Sun (≈ 1.5 × 10¹¹ m). Writing strings of zeros invites calculation errors, so we express values in standard form (a × 10ⁿ, where 1 ≤ a < 10) or attach metric prefixes representing exact powers of 10. Key sub-multiples: deci (d, 10⁻¹), centi (c, 10⁻²), milli (m, 10⁻³), micro (μ, 10⁻⁶), nano (n, 10⁻⁹), pico (p, 10⁻¹²). Key multiples: kilo (k, 10³), mega (M, 10⁶), giga (G, 10⁹), tera (T, 10¹²). When converting squared areas or cubed volumes, you MUST raise the linear conversion factor to the same power: since 1 m = 100 cm = 10² cm, squaring gives 1 m² = (10² cm)² = 10⁴ cm² (so 1 cm² = 10⁻⁴ m²), and cubing gives 1 m³ = (10² cm)³ = 10⁶ cm³ (so 1 cm³ = 10⁻⁶ m³). For compound units, convert numerator and denominator independently using factor-label cancellation.",
        keyFormula =
          "1\\text{ cm}^{2} = 10^{-4}\\text{ m}^{2}   |   1\\text{ cm}^{3} = 10^{-6}\\text{ m}^{3}   |   1\\text{ g/cm}^{3} = 1000\\text{ kg/m}^{3}   |   1\\text{ m/s} = 3.6\\text{ km/h}",
        mechanismWhyHow =
          "Consider density: 1 g/cm³ = (10⁻³ kg) / (10⁻⁶ m³) = 10⁻³⁻⁽⁻⁶⁾ kg/m³ = 10³ kg/m³ = 1000 kg/m³. Consider speed: 1 km/h = (1000 m) / (3600 s) = 1 / 3.6 m/s. Factor-label multiplication guarantees you never divide when you should multiply.",
        keyDistinctions =
          listOf(
            "Case sensitivity matters strictly: m = milli (10⁻³) while M = mega (10⁶); p = pico (10⁻¹²) while P = peta (10¹⁵).",
            "1 litre (L) = 1 dm³ = 1000 cm³ = 10⁻³ m³ (so 1 m³ holds 1000 litres, not 100).",
            "Area trap: 1 mm² = (10⁻³ m)² = 10⁻⁶ m² (NOT 10⁻³ m²). Essential for wire cross-sections in Young's modulus and resistivity!",
            "Volume trap: 1 mm³ = (10⁻³ m)³ = 10⁻⁹ m³.",
            "Converting from a smaller unit (cm) to a larger unit (m) always yields a SMALLER number; larger to smaller yields a LARGER number.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Convert mm² wire area to m², cm³ fluid volume to m³, μF capacitors to F, or km/h car speeds to m/s inside kinematics/density calculations.",
            "WAEC Objective: Identify equivalent powers of ten for micro, nano, mega, and giga (e.g. 2.5 MHz = 2.5 × 10⁶ Hz; 500 nm = 5.0 × 10⁻⁷ m).",
            "Hidden Multi-Step Trap: Giving density in g/cm³ and height in cm while asking for pressure P = ρgh in pascals (N/m²).",
          ),
        examTip =
          "Before plugging numbers into P = ρgh, F = ma, or R = ρL/A, rewrite EVERY quantity in m, kg, and s with powers of 10 on one scratch line.",
        recap =
          "Square the linear factor for area, cube it for volume; ×1000 takes g/cm³ to kg/m³, and ÷3.6 takes km/h to m/s.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A rectangular copper strip has cross-sectional area 2.5 cm². What is this area in SI square metres (m²)?",
              options =
                listOf(
                  "2.5 × 10⁻² m²",
                  "2.5 × 10⁻⁴ m²",
                  "2.5 × 10⁻⁶ m²",
                  "2.5 × 10⁴ m²",
                ),
              correctIndex = 1,
              hint = "Since 1 cm = 10⁻² m, square both sides to obtain 1 cm² in m².",
              explanation = "1 cm² = (10⁻² m)² = 10⁻⁴ m², so 2.5 cm² = 2.5 × 10⁻⁴ m².",
              optionExplanations =
                listOf(
                  "Applies the linear conversion 10⁻² without squaring for area.",
                  "Squares 10⁻² to get 10⁻⁴ m² per cm², giving 2.5 × 10⁻⁴ m².",
                  "Uses 10⁻⁶, which is the conversion factor for volume (cm³ → m³) or mm² → m².",
                  "Multiplies instead of dividing, making a tiny strip larger than a football pitch.",
                ),
            ),
            MicroDrill(
              prompt = "An express bus travels along the Lagos–Ibadan Expressway at 108 km/h. What is its speed in m/s?",
              options =
                listOf(
                  "18 m/s",
                  "25 m/s",
                  "30 m/s",
                  "388.8 m/s",
                ),
              correctIndex = 2,
              hint = "Convert 1 km = 1000 m and 1 h = 3600 s (or divide by 3.6).",
              explanation = "108 km/h = (108 × 1000 m) / 3600 s = 108 / 3.6 = 30 m/s.",
              optionExplanations =
                listOf(
                  "Corresponds to 64.8 km/h (18 × 3.6 = 64.8), dividing by 6 instead of 3.6.",
                  "Corresponds to 90 km/h (25 × 3.6 = 90), not 108 km/h.",
                  "108 ÷ 3.6 = 30 m/s (check: 30 × 3600 s = 108,000 m = 108 km).",
                  "Multiplies 108 × 3.6 instead of dividing—reversing the conversion direction.",
                ),
            ),
          ),
      ),

      // 3/7: Measuring Length — Metre Rule, Vernier Caliper & Micrometer Screw Gauge
      ConceptBlock(
        heading = "Measuring Length: Metre Rule, Vernier Caliper & Micrometer",
        explanation =
          "Selecting a length instrument balances range (how long the object is) against least count (how finely it must be read). A steel tape measures rooms/fields (up to 30 m, ±1 mm). A metre rule measures bench objects (up to 100 cm, least count 0.1 cm = 1 mm); if the 0.0 cm end is worn away, start at e.g. 1.0 cm and subtract 1.0 cm from the final reading. A Vernier Caliper (range ≈ 0–15 cm, least count 0.01 cm = 0.1 mm) combines a fixed main scale (1 MSD = 0.1 cm) with a sliding 10-division vernier scale spanning 0.9 cm (1 VSD = 0.09 cm), so 1 MSD − 1 VSD = 0.01 cm. Its lower outside jaws measure external diameters, upper inside jaws measure internal pipe/tube bores, and its thin rear stem measures hole depths. A Micrometer Screw Gauge (range ≈ 0–25 mm, least count 0.01 mm = 0.001 cm) is used for thin wires, sheet metal, coins, and paper stacks. Turning the thimble one complete revolution moves the spindle by one pitch (0.5 mm). With 50 equal circular thimble divisions, one thimble division advances 0.5 mm / 50 = 0.01 mm. Always tighten using the friction ratchet stop so soft copper wires are not crushed. Before reading either instrument, close the jaws gently to inspect for zero error e₀.",
        keyFormula =
          "\\text{LC}_{\\text{vernier}} = 1\\text{ MSD} - 1\\text{ VSD} = 0.01\\text{ cm}   |   \\text{LC}_{\\text{micro}} = \\frac{\\text{Pitch}}{N} = \\frac{0.5\\text{ mm}}{50} = 0.01\\text{ mm}   |   \\text{True} = \\text{Observed} - (\\pm e_{0})",
        mechanismWhyHow =
          "Reading a Micrometer in 3 Stages: (1) Read the last visible millimetre mark on the upper sleeve AND check whether a 0.5 mm half-mark appears between it and the thimble edge (missing the 0.5 mm mark is the #1 student error!). (2) Read the thimble division aligned with the horizontal datum line and multiply by 0.01 mm. (3) Sum sleeve + thimble to get Observed Reading, then subtract signed zero error (±e₀). For closed jaws: if the thimble zero lies BELOW the datum line (or vernier zero lies RIGHT of main zero), zero error is POSITIVE (+e₀, subtract it). If thimble zero lies ABOVE the datum line (or vernier zero lies LEFT of main zero), zero error is NEGATIVE (−e₀, subtract a negative = add it).",
        keyDistinctions =
          listOf(
            "Metre rule: LC = 0.1 cm (1 mm) | Vernier caliper: LC = 0.01 cm (0.1 mm) | Micrometer: LC = 0.001 cm (0.01 mm).",
            "Vernier caliper has THREE measuring features: external jaws (outer diameter), internal jaws (inner bore), and depth probe (recess depth).",
            "Micrometer ratchet stop ensures constant, gentle clamping force so spindle threads and thin specimens are not deformed.",
            "When measuring the thickness of a single sheet of paper, stack 100 sheets, measure total thickness with a micrometer, and divide by 100 to slash percentage error.",
            "Watch units! Vernier problems are usually given in cm (2 d.p.); Micrometer problems are usually given in mm (2 d.p.) — convert 10 mm = 1 cm carefully.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Read a drawn vernier or micrometer scale, compute corrected reading with negative zero error, or calculate least count of a modified vernier/micrometer (e.g. pitch 1.0 mm with 100 divisions).",
            "WAEC Practical (Paper 3): Record diameter of a wire at 3 different places and in two perpendicular directions (to check uniformity/ovalness), then average to 2 d.p. in mm.",
            "WAEC Theory: Match objects (wire gauge, test-tube internal diameter, football field, textbook length) to the single most appropriate instrument.",
          ),
        examTip =
          "Check the lower sleeve track of every micrometer diagram! If a half-mark shows after 3 mm, the sleeve reading is 3.5 mm, NOT 3.0 mm.",
        recap =
          "Micrometer is 10× finer than Vernier and 100× finer than a metre rule; always subtract signed zero error with parentheses.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A micrometer screw gauge has a negative zero error of −0.02 mm. Clamped on a steel pin, the sleeve shows 3.5 mm and thimble division 42 aligns with the datum line. What is the true pin diameter?",
              options =
                listOf(
                  "3.40 mm",
                  "3.90 mm",
                  "3.92 mm",
                  "3.94 mm",
                ),
              correctIndex = 3,
              hint = "First find Observed = 3.5 + (42 × 0.01), then compute Observed − (−0.02).",
              explanation = "Observed = 3.5 + 0.42 = 3.92 mm. True = 3.92 − (−0.02) = 3.92 + 0.02 = 3.94 mm.",
              optionExplanations =
                listOf(
                  "Ignores the visible 0.5 mm half-mark on the sleeve and also subtracts 0.02 incorrectly.",
                  "Subtracts 0.02 from 3.92 mm (treating negative zero error as positive).",
                  "Gives only the uncorrected observed reading (3.5 + 0.42 = 3.92 mm) without applying zero error.",
                  "Correctly computes 3.5 + 0.42 = 3.92 mm, then subtracts −0.02 mm to add 0.02 mm → 3.94 mm.",
                ),
            ),
            MicroDrill(
              prompt = "Which part of a vernier caliper is specifically designed to measure the internal diameter of a narrow glass test tube?",
              options =
                listOf(
                  "Lower external jaws",
                  "Upper internal jaws",
                  "Rear depth probe (tail)",
                  "Ratchet stop knob",
                ),
              correctIndex = 1,
              hint = "Think of the two smaller outward-facing prongs at the top of the caliper.",
              explanation = "The upper (inside) jaws fit inside a hollow cylinder and slide outward until they touch opposite inner walls.",
              optionExplanations =
                listOf(
                  "The lower external jaws clasp the outside of objects to measure outer diameter or thickness.",
                  "The upper internal jaws open outward inside pipes, rings, or test tubes to measure inner bore diameter.",
                  "The rear sliding stem (tail) measures the depth of a cavity or beaker, not its diameter.",
                  "A ratchet stop belongs to a micrometer screw gauge, not a vernier caliper.",
                ),
            ),
          ),
      ),

      // 4/7: Measuring Mass, Weight, Volume & Time
      ConceptBlock(
        heading = "Measuring Mass, Weight, Volume & Time",
        explanation =
          "Beyond length, JAMB and WAEC require complete command of mass, weight, volume, and time measurements. MASS (m, kg) is the quantity of matter in a body—and also measures its inertia (resistance to acceleration). It is a scalar measured by comparing against standard masses on a beam balance, chemical balance, lever balance, or calibrated digital top-pan balance. Because local gravity g pulls equally on both pans of a beam balance, a beam balance gives the same mass reading on the Moon as on Earth! WEIGHT (W = mg, N) is the gravitational force pulling a body toward a planet's centre. It is a vector measured by a spring balance (Hooke's law extension e ∝ W) and varies with latitude, altitude, and planet (on the Moon g ≈ 1.67 m/s², roughly g_Earth/6). VOLUME (m³) of regular solids is computed from formulas (cuboid lbh, cylinder πr²h, sphere 4/3 πr³). For an irregular solid that sinks and does not dissolve in water, use liquid displacement: partially fill a measuring cylinder (V₁), gently submerge the solid on a fine thread (V₂), so V = V₂ − V₁; for large irregular solids, use a Eureka (overflow) can. If the solid floats (like cork), tie a denser sinker underneath, record (sinker + water) volume first, then (sinker + cork + water). TIME (s) is measured by a stopwatch/stop-clock (human reaction time ≈ 0.1–0.2 s, reduced by timing 20 pendulum oscillations and dividing by 20), heartbeat/sandglass (historical), quartz oscillator, atomic clock (most accurate), or a laboratory ticker-tape timer connected to 50 Hz AC mains (producing 50 dots per second, so 1 dot-space = 1/50 s = 0.02 s).",
        keyFormula =
          "W = m g   |   V_{\\text{irregular}} = V_{2} - V_{1}   |   T = \\frac{t_{N}}{N}   |   \\Delta t_{\\text{tick}} = \\frac{1}{f} = \\frac{1}{50\\text{ Hz}} = 0.02\\text{ s}",
        mechanismWhyHow =
          "Liquid meniscus curvature depends on adhesion vs cohesion: water adheres more strongly to glass than to itself, forming a concave (U-shaped) meniscus—read the BOTTOM tangent at eye level. Mercury coheres more strongly to itself than to glass, forming a convex (dome-shaped) meniscus—read the TOP crown at eye level.",
        keyDistinctions =
          listOf(
            "Mass: scalar | unit kg | invariant anywhere | measured with beam/chemical/lever balance | never zero for matter.",
            "Weight: vector (downward) | unit N | varies with g (higher at poles than equator, zero in deep space) | measured with spring balance.",
            "Irregular soluble solid (e.g. rock salt): displace a liquid in which it does NOT dissolve (e.g. kerosene or paraffin oil), never water!",
            "Ticker-tape trap: 11 consecutive dots contain ONLY 10 time intervals (dot-spaces = number of dots − 1).",
            "Timing pendulum period: time 20 complete oscillations (t₂₀) from the centre equilibrium mark (fastest speed, sharpest passing instant) and divide by 20.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Find the mass and weight of an astronaut transported from Earth (g = 10 m/s²) to the Moon (g = 10/6 m/s²).",
            "WAEC Theory: Construct a 4-point comparison table distinguishing mass from weight; describe step-by-step how to find the volume of an irregular floating cork using a sinker.",
            "JAMB / WAEC Practical: Calculate speed from a 50 Hz ticker tape spanning 5 or 10 dot-spaces, or read a concave water meniscus inside a measuring cylinder.",
          ),
        examTip =
          "A beam balance measures MASS (independent of g); a spring balance measures WEIGHT (changes if g changes).",
        recap =
          "Mass is invariant (kg, beam balance), weight varies with g (N, spring balance), irregular solids use displacement, and 50 Hz ticks equal 0.02 s per space.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "An astronaut has a mass of 60 kg on Earth (g = 10 m/s²). On the Moon, where gravitational field strength is one-sixth of Earth's, what are the astronaut's mass and weight respectively?",
              options =
                listOf(
                  "10 kg and 100 N",
                  "60 kg and 100 N",
                  "60 kg and 600 N",
                  "10 kg and 600 N",
                ),
              correctIndex = 1,
              hint = "Mass does not depend on local gravity; weight W = mg scales directly with g.",
              explanation = "Mass remains constant at 60 kg anywhere. Earth weight = 60 × 10 = 600 N, so Moon weight = 600 / 6 = 100 N.",
              optionExplanations =
                listOf(
                  "Incorrectly divides mass by 6—quantity of matter does not vanish when travelling to the Moon.",
                  "Mass stays invariant at 60 kg, while weight drops by 1/6 from 600 N to 100 N.",
                  "Keeps Earth's weight (600 N) unchanged even though Moon's gravity is 6× weaker.",
                  "Swaps the physical rules—incorrectly altering mass while keeping weight constant.",
                ),
            ),
            MicroDrill(
              prompt = "A laboratory ticker-tape timer operates on 50 Hz AC mains. What total time elapses between the 1st dot and the 11th dot printed on the moving tape?",
              options =
                listOf(
                  "0.02 s",
                  "0.20 s",
                  "0.22 s",
                  "0.50 s",
                ),
              correctIndex = 1,
              hint = "Count the number of dot-spaces (intervals) between dot 1 and dot 11, then multiply by 1/50 s.",
              explanation = "Between dot 1 and dot 11 there are (11 − 1) = 10 intervals. Each interval takes 1/50 = 0.02 s, so total time = 10 × 0.02 = 0.20 s.",
              optionExplanations =
                listOf(
                  "Gives the time for only a single dot-space (1/50 s), not 10 spaces.",
                  "11 dots span 10 intervals: 10 × 0.02 s = 0.20 s.",
                  "Fencepost error—multiplies 11 dots × 0.02 s instead of 10 spaces × 0.02 s.",
                  "Confuses 50 Hz frequency directly with 0.50 s.",
                ),
            ),
          ),
      ),

      // 5/7: Accuracy, Precision, Errors, Uncertainty Propagation & Significant Figures
      ConceptBlock(
        heading = "Accuracy, Precision, Errors & Significant Figures",
        explanation =
          "Every laboratory measurement carries finite uncertainty—no physical reading is infinitely exact. We distinguish two core qualities: ACCURACY (how close a reading is to the true accepted value) and PRECISION (how tightly repeated readings cluster together, also reflecting instrument resolution). Experimental errors fall into two main classes: (1) RANDOM ERRORS cause unpredictable scatter above and below the mean (due to hand reaction time, fluctuating draughts, or estimating between divisions); they reduce precision and are minimized by repeating trials and averaging (uncertainty shrinks as 1/√n). (2) SYSTEMATIC ERRORS shift every single reading consistently in one direction (due to zero error, worn ruler ends, miscalibrated scales, or consistent oblique parallax); they ruin accuracy and CANNOT be removed by averaging—only by recalibrating, correcting mathematically, or improving technique. For a single reading on an analogue scale, estimated absolute uncertainty is typically ±(½ least count) or ±(1 least count) depending on convention. When combining measurements, uncertainties ALWAYS ADD (never subtract!): for sums/differences (Z = A ± B), absolute errors add (ΔZ = ΔA + ΔB); for products/quotients/powers (Z = k Aᵃ Bᵇ / Cᶜ), fractional/percentage errors add weighted by the absolute exponents!",
        keyFormula =
          "\\%\\text{Error} = \\frac{\\Delta x}{x} \\times 100\\%   |   Z = k\\frac{A^{a} B^{b}}{C^{c}} \\implies \\frac{\\Delta Z}{Z} = |a|\\frac{\\Delta A}{A} + |b|\\frac{\\Delta B}{B} + |c|\\frac{\\Delta C}{C}",
        mechanismWhyHow =
          "Why do errors add even in division or subtraction? Because we compute the WORST-CASE bound: if A is accidentally too high by +ΔA while C is too low by −ΔC, the quotient A/C shoots above its true value by both fractional errors combined. Similarly, in a cube V = L³, a small 1% overestimate in side length L compounds across length, breadth, and height to produce ≈ 3% error in volume.",
        keyDistinctions =
          listOf(
            "Significant Figures Rule 1: All non-zero digits (1–9) and trapped zeros between them are significant (e.g. 405 → 3 s.f.).",
            "Significant Figures Rule 2: Leading zeros before the first non-zero digit are ONLY placeholders, NOT significant (e.g. 0.0042 → 2 s.f.).",
            "Significant Figures Rule 3: Trailing zeros AFTER a decimal point ARE significant (e.g. 0.004050 → 4 s.f.; 2.50 → 3 s.f.).",
            "Multiplication/Division rounding: keep the FEWEST significant figures among inputs. Addition/Subtraction rounding: keep the FEWEST decimal places.",
            "WAEC Paper 3 tabulation rule: every entry in a single measured column must share identical decimal places matching the instrument (e.g. 2.40 cm, 2.50 cm—never 2.4 next to 2.52).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given percentage errors in radius r and length h (e.g. density ρ = m/(πr²h) or volume V = 4/3 πr³), find maximum percentage error.",
            "JAMB / WAEC Objective: Count significant figures in decimals like 0.004050 or identify whether an error is random or systematic.",
            "WAEC Practical (Paper 3): Compute percentage error = |measured − true| / true × 100%, quote consistent d.p. in tables, and evaluate slope with Δy/Δx triangle spanning >50% of the line.",
          ),
        examTip =
          "In percentage error propagation, ignore pure constants like π, 2, or 4/3, and NEVER subtract the denominator's error—ALWAYS add |exponent| × (% error)!",
        recap =
          "Average repeats to reduce random scatter; fix zero/parallax error for systematic bias; add weighted percentage errors for powers and quotients.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "The side length L of a metal cube is measured with a maximum percentage uncertainty of 2%. What is the maximum percentage uncertainty in its calculated volume V = L³?",
              options =
                listOf(
                  "2%",
                  "4%",
                  "6%",
                  "8%",
                ),
              correctIndex = 2,
              hint = "For a power relation V = Lⁿ, %ΔV = n × (%ΔL).",
              explanation = "Since V = L³, the exponent is 3, so maximum percentage uncertainty = 3 × 2% = 6%.",
              optionExplanations =
                listOf(
                  "Forgets to multiply by the exponent 3 of the cubic relationship.",
                  "Uses exponent 2 (which gives surface area uncertainty A = 6L², 2 × 2% = 4%).",
                  "Multiplies exponent 3 by 2% uncertainty in L to obtain 6%.",
                  "Incorrectly cubes the percentage (2³ = 8%) instead of multiplying 3 × 2%.",
                ),
            ),
            MicroDrill(
              prompt = "How many significant figures are in the recorded length 0.004050 m?",
              options =
                listOf(
                  "2",
                  "3",
                  "4",
                  "6",
                ),
              correctIndex = 2,
              hint = "Leading zeros only locate the decimal point; trapped zeros and trailing zeros after a decimal are significant.",
              explanation = "Ignoring the three leading zeros (0.00), the digits 4, 0, 5, and the trailing 0 are all significant → 4 s.f. (4.050 × 10⁻³ m).",
              optionExplanations =
                listOf(
                  "Counts only the non-zero digits 4 and 5, ignoring valid trapped and measured trailing zeros.",
                  "Counts 4, 0, 5 but misses the trailing zero after the decimal point (which records measurement precision).",
                  "Correctly identifies 4, 0, 5, and trailing 0 as the 4 significant digits.",
                  "Erroneously includes leading placeholder zeros after the decimal point.",
                ),
            ),
          ),
      ),

      // 6/7: Dimensional Analysis — Equations, Homogeneity & Deriving Relations
      ConceptBlock(
        heading = "Dimensional Analysis: Homogeneity & Formula Derivation",
        explanation =
          "The dimension of a physical quantity expresses how it depends on the fundamental quantities using square brackets: Mass [M], Length [L], Time [T], Current [I], and Temperature [Θ]. Pure numbers (½, 2, π, e) are dimensionless ([1] = M⁰L⁰T⁰). Dimensional analysis performs three essential tasks: (1) Finding SI base units directly from a physical law—for instance, Newton's gravitation F = Gm₁m₂/r² gives [G] = [F][r²]/[m²] = (MLT⁻²)(L²)/M² = M⁻¹L³T⁻², immediately yielding SI unit m³·kg⁻¹·s⁻². (2) Checking dimensional homogeneity—every separate term connected by +, −, or = must share identical dimensions. In s = ut + ½at², [s] = L, [ut] = (LT⁻¹)(T) = L, and [½at²] = (LT⁻²)(T²) = L, confirming homogeneity. (3) Deriving relations between variables—suppose simple pendulum period T depends on length l, mass m, and gravity g: write T = k lᵃ mᵇ gᶜ, substitute [M⁰L⁰T¹] = Lᵃ Mᵇ (LT⁻²)ᶜ = Mᵇ Lᵃ⁺ᶜ T⁻²ᶜ, and equate exponents of M, L, and T separately (b = 0, −2c = 1 → c = −½, a + c = 0 → a = +½), proving T = k√(l/g) and showing period is independent of bob mass m!",
        keyFormula =
          "[G] = M^{-1} L^{3} T^{-2}   |   [\\text{Pressure}] = [\\text{Stress}] = [E] = M L^{-1} T^{-2}   |   [\\eta] = M L^{-1} T^{-1}   |   [h] = M L^{2} T^{-1}",
        mechanismWhyHow =
          "Equating exponents works because [M], [L], and [T] are mathematically independent basis dimensions—no power of length can ever manufacture mass or time. Therefore, MᵃLᵇTᶜ = MˣLʸTᶻ forces a = x, b = y, and c = z simultaneously.",
        keyDistinctions =
          listOf(
            "Identical-Dimension Pair 1 (M L² T⁻²): Work, Kinetic Energy, Potential Energy, Heat Energy, and Torque (Moment of a force).",
            "Identical-Dimension Pair 2 (M L T⁻¹): Linear Momentum (mv) and Impulse (FΔt).",
            "Identical-Dimension Pair 3 (M L⁻¹ T⁻²): Pressure (F/A), Tensile Stress (F/A), Young's Modulus (E), and Energy Density (E/V).",
            "Identical-Dimension Pair 4 (T⁻¹): Frequency (f), Angular Velocity (ω), Velocity Gradient (dv/dx), and Decay Constant (λ).",
            "Identical-Dimension Pair 5 (M T⁻²): Surface Tension (F/L) and Spring Force Constant (k = F/e).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Match two quantities with identical dimensions, or find [x] and [y] in a formula like v = x + yt or P = a/V².",
            "WAEC Theory (Paper 2): Derive the dimensional formula of G, Young's modulus, viscosity η, or Planck's constant h (E = hf); verify s = ut + ½at² or v² = u² + 2as; derive T = k√(l/g) step-by-step.",
            "Synthesis Trap: Checking whether a formula with an incorrect constant (e.g. s = ut + 3at²) is 'dimensionally correct'—YES, it IS dimensionally homogeneous even though physically wrong!",
          ),
        examTip =
          "Memorize [F] = M L T⁻² by heart! Nearly every mechanics dimension pops out in 3 seconds from F: Work = F·L, Power = F·L/T, Pressure = F/L², Impulse = F·T, Surface tension = F/L.",
        recap =
          "Check every additive term for identical [M][L][T] exponents; solve simultaneous exponent equations to derive power-law formulas.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which pair of physical quantities shares the exact same dimensional formula M L² T⁻²?",
              options =
                listOf(
                  "Power and Force",
                  "Work done and Torque (moment of force)",
                  "Impulse and Pressure",
                  "Momentum and Kinetic Energy",
                ),
              correctIndex = 1,
              hint = "Compute [Force] × [Distance] for each candidate.",
              explanation = "Both Work (W = F·d) and Torque (τ = F·r) multiply Force (M L T⁻²) by Length (L) to give M L² T⁻².",
              optionExplanations =
                listOf(
                  "Power is M L² T⁻³ while Force is M L T⁻²—different powers of both L and T.",
                  "Work (J = N·m) and Torque (N·m) both evaluate to (M L T⁻²)(L) = M L² T⁻².",
                  "Impulse is M L T⁻¹ while Pressure is M L⁻¹ T⁻²—completely different dimensions.",
                  "Momentum is M L T⁻¹ while Kinetic Energy is M L² T⁻²—differ by one power of velocity (L T⁻¹).",
                ),
            ),
            MicroDrill(
              prompt = "Stokes' law for viscous drag on a falling sphere is F = 6πηrv, where r is radius and v is speed. What are the dimensions of coefficient of viscosity η?",
              options =
                listOf(
                  "M L T⁻¹",
                  "M L⁻¹ T⁻¹",
                  "M L⁻¹ T⁻²",
                  "M L² T⁻¹",
                ),
              correctIndex = 1,
              hint = "Drop the dimensionless constant 6π, rearrange η = F / (r v), and substitute [F] = M L T⁻².",
              explanation = "[η] = [F] / ([r][v]) = (M L T⁻²) / (L · L T⁻¹) = (M L T⁻²) / (L² T⁻¹) = M L⁻¹ T⁻¹.",
              optionExplanations =
                listOf(
                  "That is linear momentum / impulse (M L T⁻¹); forgets to divide by L².",
                  "Dividing M L T⁻² by L² T⁻¹ gives L¹⁻² = L⁻¹ and T⁻²⁻⁽⁻¹⁾ = T⁻¹ → M L⁻¹ T⁻¹.",
                  "That is pressure / stress (M L⁻¹ T⁻²); forgets the T⁻¹ inside speed v.",
                  "That is angular momentum / Planck's constant (M L² T⁻¹); multiplies by L instead of dividing.",
                ),
            ),
          ),
      ),

      // 7/7: Limitations of Dimensional Analysis & Practical Verification
      ConceptBlock(
        heading = "Limitations of Dimensional Analysis & WAEC Practical Standards",
        explanation =
          "Dimensional analysis is a powerful consistency filter, but examiners explicitly test what it CANNOT do. Five strict limitations apply: (1) It CANNOT determine pure dimensionless numerical constants (it yields T = k√(l/g) or KE = k m v², leaving k = 2π or k = ½ to experiment or calculus). (2) A dimensionally consistent equation may still be PHYSICALLY WRONG (for example, s = ut + 5at² passes homogeneity yet fails experimentally; conversely, any dimensionally inconsistent equation is GUARANTEED wrong!). (3) It CANNOT derive equations containing trigonometric (sin θ, cos θ), logarithmic (ln x), or exponential (e⁻λᵗ) functions—though their arguments (θ, x, λt) must themselves be dimensionless! (4) It CANNOT derive multi-term additive equations (like s = ut + ½at²) from scratch in one product term. (5) For mechanical systems using only [M], [L], and [T], it yields at most 3 simultaneous equations, so it CANNOT uniquely solve when a quantity depends on more than 3 independent variables; nor can it tell whether a quantity is a scalar or vector (Work and Torque share M L² T⁻²). In WAEC Paper 3 practical reports, always complement scale accuracy with clear precautions written in the past tense ('I avoided parallax error by...'), consistent column decimal places, large right-angled slope triangles, and realistic unit labels on both graph axes.",
        keyFormula =
          "\\text{Dimensionally Invalid} \\implies \\text{Definitely Wrong}   |   \\text{Dimensionally Valid} \\implies \\text{Possibly Correct (check } k \\text{)}",
        mechanismWhyHow =
          "Because every transcendental function—such as eˣ = 1 + x + x²/2! + …—adds different powers of x, homogeneity forces x, x², x³… to all share the same dimension as 1, meaning the exponent x MUST be dimensionless (e.g. in radioactive decay N = N₀ e⁻λᵗ, [λt] = 1 so [λ] = T⁻¹).",
        keyDistinctions =
          listOf(
            "Valid WAEC precaution: 'I ensured the jaws were cleaned and closed to record and correct zero error' (specific, past-tense, tied to the instrument).",
            "Invalid WAEC precaution: 'I took readings carefully' or 'I wore a lab coat' (too vague — scores 0 marks).",
            "Graph scale rule: choose simple multiples (1, 2, 5, 10 units per 2 cm square) so plotted points cover at least half of both axes.",
            "In exponential decay N = N₀ e⁻λᵗ or SHM x = A sin(ωt), both λt and ωt are dimensionless (M⁰L⁰T⁰).",
          ),
        examTestAngles =
          listOf(
            "WAEC Theory (Paper 2): 'State three limitations of dimensional analysis' (3–4 marks, standard high-frequency question).",
            "JAMB Objective: Given x = A sin(ωt + φ), deduce the dimension of ω (must be T⁻¹ so ωt is dimensionless).",
            "WAEC Practical (Paper 3): State two precautions taken while using a vernier caliper, micrometer, or pendulum stopwatch.",
          ),
        examTip =
          "Write the classic logic asymmetry clearly: 'Dimensionally wrong ⇒ certainly wrong; dimensionally right ⇒ NOT necessarily right.'",
        recap =
          "Dimensional analysis cannot find pure constants (½, 2π), trig/exp/log forms, additive terms, >3-variable formulas, or scalar-vs-vector nature.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A student uses dimensional analysis to investigate a simple pendulum and obtains T = k √(l / g). Which of the following CANNOT be determined by dimensional analysis alone?",
              options =
                listOf(
                  "That period T is independent of bob mass m",
                  "That the exponent of length l is +½",
                  "That the numerical constant k equals 2π",
                  "That the exponent of g is −½",
                ),
              correctIndex = 2,
              hint = "What is the dimension of the pure number 2π?",
              explanation = "Because 2π is dimensionless ([2π] = M⁰L⁰T⁰), dimensional equations are insensitive to any pure numerical constant k—it must be found experimentally or via calculus.",
              optionExplanations =
                listOf(
                  "Equating powers of M gives b = 0, so dimensional analysis successfully proves T is independent of bob mass m.",
                  "Equating powers of L gives a + c = 0 → a = +½, determined cleanly by dimensional analysis.",
                  "Pure numbers carry zero dimensions, so dimensional analysis cannot distinguish k = 1, k = ½, or k = 2π.",
                  "Equating powers of T gives −2c = 1 → c = −½, determined cleanly by dimensional analysis.",
                ),
            ),
          ),
      ),
    )
}
