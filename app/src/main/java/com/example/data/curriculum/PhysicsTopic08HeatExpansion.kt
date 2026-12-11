package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 03, Topic 8:
 * Temperature Scales, Thermometry & Calibration, Solid Thermal Expansion (Linear, Area, Volume),
 * Liquid Expansion (Real vs Apparent) & Anomalous Expansion of Water, Molecular Kinetic Theory
 * of Matter, Gas Laws (Boyle's, Charles', Pressure), General & Ideal Gas Equations & Paper 3.
 *
 * Closes the official JAMB & WAEC syllabus gap for Molecular / Kinetic Theory & Gas Laws.
 * Syllabus basis: JAMB UTME Physics Sec. 8–10 (Temperature, Thermal Expansion & Gas Laws) +
 * WAEC WASSCE Physics Sec. II (Thermal Physics) & Kinetic Theory of Matter.
 */
object PhysicsTopic08HeatExpansion {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_08_heat_expansion",
      moduleId = "phys_mod_3",
      subjectId = "physics",
      title = "Temperature Scales, Thermal Expansion & Gas Laws",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 8–10 • WAEC Thermometry, Expansion & Gas Laws",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 8–10 (Temperature & Its Measurement, Thermal Expansion, Kinetic Theory & Gas Laws)",
          waecSection = "WAEC WASSCE Physics Sec. II (Heat Energy: Temperature, Thermometers, Expansion, Kinetic Theory & Ideal Gas Laws)",
          jambObjectives =
            listOf(
              "Distinguish heat from temperature; convert seamlessly between Celsius, Kelvin (T = θ + 273), and Fahrenheit (F = 9/5 C + 32); calibrate ungraduated/faulty thermometers.",
              "Identify thermometric properties and operating ranges of liquid-in-glass (mercury/alcohol/clinical), gas, resistance, thermocouple, and pyrometer thermometers.",
              "Calculate linear (ΔL = αL₁Δθ), superficial (β = 2α), and cubic (γ = 3α) thermal expansion of solids; explain bimetallic strips, gaps, shrink-fitting, and pendulum clock drift.",
              "Relate real and apparent cubic expansivities of liquids (γ_r = γ_a + γ_g); explain anomalous expansion of water (0°C–4°C, max density at 4°C) and aquatic survival.",
              "Apply kinetic theory assumptions (Brownian motion, diffusion) and solve Boyle's, Charles', Pressure, General Gas (PV/T = const), Ideal Gas (PV = nRT), and partial pressure problems.",
            ),
          waecObjectives =
            listOf(
              "Define lower (ice) and upper (steam) fixed points, stating why pure melting ice and steam (not boiling water!) are required in a hypsometer at 760 mmHg.",
              "Compare mercury and alcohol as thermometric liquids and explain clinical thermometer design features (constriction, narrow bore, thin bulb, 35–42°C range).",
              "Explain why a heated metal plate with a hole expands outward (hole grows larger!) and why liquid inside a heated glass flask briefly dips before rising.",
              "Sketch and interpret Boyle's (P vs V, P vs 1/V), Charles' (V vs θ cutting at −273°C, V vs T), Pressure-law, and water density/volume vs temperature curves.",
              "Describe Paper 3 trapped-air capillary experiments verifying Boyle's & Charles' laws and state why real gases deviate from ideal behaviour at high P and low T.",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily test uncalibrated thermometer interpolation, mercury vs alcohol, α : β : γ = 1 : 2 : 3, bimetallic strip bending direction, γ_r = γ_a + γ_g, water's maximum density at 4°C, Kelvin conversion (T = °C + 273), Boyle's/Charles'/Pressure/General Gas calculations, and Brownian motion evidence.",
          jambSpecificFocus =
            "Rapid traps: subtracting X₀ from BOTH numerator and denominator in calibration, using Celsius instead of Kelvin in Gas Laws (always add 273!), bimetallic strip bends toward the LOWER-α metal when heated, glass container expansion γ_g = 3α_glass (multiply by 3!), and °C = °F at −40°.",
          waecSpecificFocus =
            "Formal definitions (temperature, fixed points, linear/cubic/real/apparent expansivity, absolute zero, Boyle's & Charles' laws), labelled graphs (water density peaking at 4°C, Charles' law intercept at −273°C), kinetic theory explanations of each gas law, and everyday consequences of expansion.",
          waecPracticalFocus =
            "Paper 3 calibration of thermometers & trapped-air capillary tube Charles'/Boyle's law verification (dry uniform-bore tube, constant stirring of water bath, reading meniscus bottom at eye level, waiting for thermal equilibrium before recording column length).",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Temperature & Its Measurement, Thermal Expansion, Molecular Kinetic Theory & Gas Laws",
              "Official WAEC WASSCE Physics Syllabus — Section II (Thermal Physics) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "Significant figures & metric length/volume conversions from Topic 1",
          "Hydrostatic & mercury-column pressure (760 mmHg ≈ 1.01 × 10⁵ Pa) from Topic 7",
          "Kinetic energy (½mv²) from Topic 5 and pendulum period T = 2π√(L/g) from Topic 6",
        ),
      dependencySummary =
        "Directly feeds into Calorimetry, Specific/Latent Heat & Heat Transfer (Topic 9), speed of sound dependence on √T (Topic 10), and temperature resistance coefficients in Electricity (Topic 13).",
      learningOutcomes =
        listOf(
          "Distinguish heat energy from temperature and convert accurately between °C, K, and °F scales.",
          "Determine unknown temperatures using linear interpolation on uncalibrated or faulty thermometers.",
          "Select the appropriate thermometer type (mercury, alcohol, clinical, resistance, thermocouple, gas, pyrometer) for any measurement task.",
          "Compute linear, area, and volume thermal expansions of solids and real vs apparent expansion of liquids.",
          "Explain water's anomalous expansion (0°C–4°C) and how it sustains aquatic life under frozen lakes.",
          "Connect microscopic Kinetic Theory (Brownian motion, diffusion, elastic collisions) to gas pressure and temperature.",
          "Solve Boyle's, Charles', Pressure, General Gas Law, capillary mercury-pellet, and Ideal Gas (PV = nRT) problems.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Temperature (T / θ)",
            definition = "The degree of hotness or coldness of a body; microscopically, a measure of the average random translational kinetic energy of its molecules. SI unit: Kelvin (K).",
            simpleMeaning = "What decides which WAY heat flows — always from higher temperature to lower temperature.",
            examUsage = "Unlike heat (Joules), temperature is an INTENSIVE property (independent of mass!).",
          ),
          VocabularyEntry(
            term = "Fundamental Interval",
            definition = "The difference between the Upper Fixed Point (steam point, 100°C) and Lower Fixed Point (ice point, 0°C) on a thermometer at standard atmospheric pressure (760 mmHg).",
            simpleMeaning = "The full 100-degree ruler span used to divide a Celsius thermometer evenly.",
            examUsage = "Equals X₁₀₀ − X₀ in θ = [(X_θ − X₀)/(X₁₀₀ − X₀)] × 100.",
          ),
          VocabularyEntry(
            term = "Thermometric Property",
            definition = "A physical property of a substance that changes continuously, measurably, and preferably linearly with temperature (e.g. liquid volume, gas pressure, resistance, e.m.f.).",
            simpleMeaning = "The observable 'clue' inside a thermometer that moves as temperature changes.",
            examUsage = "WAEC loves matching each thermometer type to its exact thermometric property!",
          ),
          VocabularyEntry(
            term = "Linear Expansivity (α)",
            definition = "The fractional increase in length per unit original length per Kelvin (or °C) rise in temperature: α = ΔL / (L₁ Δθ). SI unit: K⁻¹.",
            simpleMeaning = "How eagerly a 1 m bar stretches for every 1°C rise in temperature.",
            examUsage = "Area expansivity β = 2α and Volume (cubic) expansivity γ = 3α!",
          ),
          VocabularyEntry(
            term = "Real vs Apparent Expansivity (γ_r, γ_a)",
            definition = "Real expansivity γ_r is a liquid's true volume expansion ignoring vessel expansion; apparent expansivity γ_a is what you observe inside an expanding glass container: γ_r = γ_a + γ_vessel.",
            simpleMeaning = "True overflow plus the extra room created when the glass jar itself grew bigger.",
            examUsage = "Remember γ_vessel = 3 α_glass — never add α directly to γ_a without multiplying by 3!",
          ),
          VocabularyEntry(
            term = "Anomalous Expansion of Water",
            definition = "Water's unusual contraction in volume (and rise in density) when warmed from 0°C to 4°C, reaching its MAXIMUM density (1,000 kg/m³) at 4°C before expanding normally above 4°C.",
            simpleMeaning = "Why ice floats on water and deep lake bottoms stay at liquid 4°C in winter.",
            examUsage = "Classic JAMB fact: MINIMUM volume and MAXIMUM density both occur at 4°C!",
          ),
          VocabularyEntry(
            term = "Absolute Zero (0 K)",
            definition = "The lowest theoretically attainable temperature (0 K = −273.15°C ≈ −273°C) at which an ideal gas extrapolates to zero volume/pressure and minimum molecular kinetic energy.",
            simpleMeaning = "The true bottom of the temperature scale — negative Kelvin numbers cannot exist!",
            examUsage = "Charles' & Pressure law Celsius lines always extrapolate backward to −273°C.",
          ),
          VocabularyEntry(
            term = "Brownian Motion",
            definition = "The ceaseless, erratic, zig-zag motion of microscopic suspended particles (such as smoke specks in air or pollen grains in water) caused by uneven bombardment by invisible fast fluid molecules.",
            simpleMeaning = "Microscopic proof that air and water molecules are constantly zooming around!",
            examUsage = "Heating speeds up Brownian jitter because fluid molecules move faster at higher T.",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic08HeatExpansionPractice.workedExamples,
      guidedPractice = PhysicsTopic08HeatExpansionPractice.guidedPractice,
      scenarios = PhysicsTopic08HeatExpansionPractice.scenarios,
      misconceptions = PhysicsTopic08HeatExpansionPractice.misconceptions,
      labType = PracticalLabType.THERMAL_EXPANSION_CALORIMETRY,
      labBrief =
        "Explore 3 interactive thermal & gas benches: (1) Solid Linear Expansion & Bimetallic Strip Thermostat, (2) Ideal Gas Piston (Boyle's, Charles' & Pressure Laws with Kelvin lock), and (3) Thermometer Calibration (°C/K/°F) & Water 4°C Density Curve.",
      masteryProject = PhysicsTopic08HeatExpansionPractice.masteryProject,
      cheatSheet = PhysicsTopic08HeatExpansionPractice.cheatSheet,
      exercises = PhysicsTopic08HeatExpansionPractice.exercises,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // ── 1. HEAT VS TEMPERATURE, FIXED POINTS & SCALES ────────────────────────
      ConceptBlock(
        heading = "Heat vs Temperature, Fixed Points & Scale Conversions",
        explanation =
          "**1. Heat vs Temperature (Never Confuse Them!):**\n" +
            "• **Heat (Q):** Form of **thermal energy** in transit from a hotter body to a colder one (SI unit: **Joule, J**; *extensive* — depends on mass, material & temperature; measured with a *calorimeter*). A warm bathtub holds FAR more heat than a white-hot spark!\n" +
            "• **Temperature (T / θ):** Degree of hotness/coldness; measures the **average random translational kinetic energy** of individual molecules (SI unit: **Kelvin, K**; *intensive* — independent of mass; measured with a *thermometer*).\n" +
            "• **Zeroth Law of Thermodynamics:** If body A is in thermal equilibrium with C, and B is in thermal equilibrium with C, then A and B are at the exact **same temperature** (the logical basis of every thermometer!).\n\n" +
            "**2. Fixed Points (at Standard Pressure 760 mmHg):**\n" +
            "• **Lower Fixed Point (Ice Point = 0°C = 273 K = 32°F):** Temperature of **pure melting ice** at 760 mmHg. *(Pure ice is mandatory because dissolved salt/impurities LOWER the freezing point below 0°C!)*\n" +
            "• **Upper Fixed Point (Steam Point = 100°C = 373 K = 212°F):** Temperature of **steam just above pure boiling water** at 760 mmHg (measured inside a double-walled **hypsometer**). *(Bulb sits in STEAM, NOT inside boiling water, because dissolved impurities raise water's boiling point while rising steam condenses pure at 100°C!)*\n\n" +
            "**3. Exact Scale Conversions & Faulty/Uncalibrated Thermometers:**\n" +
            "• **Celsius ↔ Kelvin:** **`T(K) = θ(°C) + 273`** (exact: `+ 273.15`). *Crucial:* A **temperature CHANGE** is identical in both scales (**`Δ1°C = Δ1 K`** — do NOT add 273 to `Δθ`!).\n" +
            "• **Celsius ↔ Fahrenheit:** **`F = (9/5) C + 32`** and **`C = (5/9)(F − 32)`** (fundamental interval = `212 − 32 = 180°F`). The two scales read the **EXACT SAME number at `−40°`** (`−40°C = −40°F`)!\n" +
            "• **Linear Interpolation (Uncalibrated / Faulty Thermometer):** If a thermometric property reads `X₀` at 0°C, `X₁₀₀` at 100°C, and `X_θ` at unknown `θ`:\n" +
            "  **`θ(°C) = [(X_θ − X₀) / (X₁₀₀ − X₀)] × 100`** *(works for length l, resistance R, pressure P, or e.m.f. E, or even a misprinted scale reading e.g. `2°` in ice and `98°` in steam!)*",
        keyFormula = "T = \\theta + 273 \\quad | \\quad F = \\frac{9}{5}C + 32 \\quad | \\quad \\theta = \\frac{X_\\theta - X_0}{X_{100} - X_0} \\times 100^{\\circ}\\text{C}",
        keyDistinctions =
          listOf(
            "Temperature VALUE vs CHANGE: 20°C = 293 K, yet a temperature RISE from 20°C to 50°C is Δθ = 30°C = 30 K (NEVER 303 K!)!",
            "In a hypsometer (upper fixed point), impurities raise water's boiling point above 100°C — placing the bulb in STEAM ensures accurate 100°C at 760 mmHg!",
            "Lowering atmospheric pressure (e.g. Jos plateau / mountain top) LOWERS the steam point below 100°C; increasing pressure (pressure cooker) RAISES it above 100°C!",
            "On a faulty thermometer reading 4° in melting ice and 96° in steam, fundamental interval is 96 − 4 = 92 divisions (NOT 100!).",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Uncalibrated thermometer gives X₀, X₁₀₀, and X_θ (or asks for X_θ given θ!).",
            "WAEC Objective: Convert a clinical fever temperature (e.g. 37°C → 98.6°F, or 40°C → 104°F) or prove −40°C = −40°F.",
            "WAEC Theory: Give two reasons why pure melting ice and steam (rather than tap water) are used when marking fixed points.",
            "JAMB Objective: Faulty thermometer reads −2°C at ice point and 103°C at steam point — find true temperature when it reads 40°C!",
          ),
        examTip =
          "Whenever a question mentions a **temperature difference/rise** (e.g. 'heated through 45°C'), `Δθ = 45 K` straight away! Only add 273 to **individual** temperatures inside Gas Laws!",
        recap =
          "Heat = energy in transit (J); Temperature = average molecular KE (K). Fixed points use pure melting ice (0°C) and pure steam (100°C) at 760 mmHg. Linear calibration: θ = [(X − X₀)/(X₁₀₀ − X₀)] × 100.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A faulty mercury thermometer incorrectly reads 2.0°C in pure melting ice and 98.0°C in pure steam at standard atmospheric pressure. What is the TRUE Celsius temperature when this thermometer reads 50.0°C?",
              options = listOf("48.0°C", "50.0°C", "52.0°C", "54.0°C"),
              correctIndex = 1,
              hint = "Plug X₀ = 2.0, X₁₀₀ = 98.0, and X_θ = 50.0 into θ = [(X_θ − X₀) / (X₁₀₀ − X₀)] × 100.",
              explanation = "Fundamental interval = 98.0 − 2.0 = 96.0 divisions. θ = [(50.0 − 2.0) / 96.0] × 100 = (48.0 / 96.0) × 100 = 50.0°C (exact midpoint because errors +2 and −2 are symmetric!).",
              optionExplanations =
                listOf(
                  "48.0°C subtracts 2.0 from 50.0 without scaling by the shrunk 96.0-division span!",
                  "Correct: (50 − 2) / (98 − 2) × 100 = (48 / 96) × 100 = 50.0°C.",
                  "52.0°C adds 2.0 instead of dividing by 96.0.",
                  "54.0°C over-corrects the scale error.",
                ),
            ),
            MicroDrill(
              prompt = "During determination of the Upper Fixed Point (100°C) using a hypsometer, why is the thermometer bulb suspended in STEAM above the boiling water rather than dipped directly into the boiling liquid?",
              options =
                listOf(
                  "Steam has higher heat capacity than liquid water",
                  "Dissolved impurities raise the boiling point of water, whereas pure steam remains at 100°C (at 760 mmHg)",
                  "Glass thermometer bulbs shatter instantly inside boiling water",
                  "Steam pressure is always zero inside a hypsometer",
                ),
              correctIndex = 1,
              hint = "What effect do dissolved mineral salts in tap water have on boiling point?",
              explanation = "Non-volatile dissolved impurities elevate liquid water's boiling point above 100°C, but the vapour escaping above the liquid is pure steam condensing right at 100°C (provided pressure is 760 mmHg)!",
              optionExplanations =
                listOf(
                  "Liquid water actually has a higher specific heat capacity than steam.",
                  "Correct: suspended bulb avoids impurity-induced superheating of the boiling liquid.",
                  "Standard lab mercury thermometers measure well above 100°C (up to ~110°C or 357°C).",
                  "A hypsometer vents to atmosphere so internal steam pressure equals atmospheric pressure (~760 mmHg).",
                ),
            ),
          ),
      ),

      // ── 2. THERMOMETRIC PROPERTIES & TYPES OF THERMOMETERS ───────────────────
      ConceptBlock(
        heading = "Thermometric Properties & Types of Thermometers",
        explanation =
          "Every thermometer translates temperature into a measurable **thermometric property**. Memorize this complete JAMB/WAEC comparison:\n\n" +
            "**1. Master Thermometer Matrix:**\n" +
            "• **Liquid-in-Glass (Mercury / Alcohol):** *Property:* **Volume (length) of liquid column**. Cheap, portable, direct reading.\n" +
            "• **Clinical Thermometer (Mercury):** Short range **35°C – 42°C** (human normal body = **37.0°C = 98.6°F**), fine precision (`0.1°C`), **narrow bore** (high sensitivity), **thin-walled bulb** (quick response), **triangular magnifying stem**, and a **constriction (kink)** right above the bulb so mercury **cannot run back** when removed from the patient's mouth! *Reset by shaking; NEVER sterilize in boiling water (100°C bursts the bulb — use methylated spirit/antiseptic!).*\n" +
            "• **Six's Maximum & Minimum Thermometer:** Uses alcohol (expands) + mercury U-thread pushing tiny **steel indices** to record day's highest & lowest weather temperatures (reset with a **magnet**!).\n" +
            "• **Constant-Volume Gas Thermometer:** *Property:* **Pressure of fixed gas mass at constant V**. Extremely accurate (standard used to calibrate others!); very bulky.\n" +
            "• **Platinum Resistance Thermometer:** *Property:* **Electrical resistance of platinum wire**. Very wide range (`−200°C to +1,200°C`), very accurate, slow response.\n" +
            "• **Thermocouple (Seebeck Effect):** *Property:* **Thermoelectric e.m.f. (mV)** between two dissimilar metal junctions (e.g. copper–constantan) at different temperatures. Tiny heat capacity → ideal for **RAPIDLY changing temperatures** & **point spots** (engine cylinders, molten alloys!).\n" +
            "• **Optical / Radiation Pyrometer:** *Property:* **Infrared / visible thermal radiation intensity**. Measures glowing furnace temperatures (`> 1,000°C`) **without touching**!\n\n" +
            "**2. Mercury vs Alcohol as Thermometric Liquids:**\n" +
            "• **Mercury (`−39°C` to `+357°C`):** Shiny/opaque (easy to see), high conductivity (fast response), uniform expansion, **does NOT wet glass** (convex meniscus), high boiling point. *Weakness:* freezes at `−39°C` (useless in polar winters!) & toxic.\n" +
            "• **Alcohol (`−115°C` to `+78°C`):** Very **low freezing point (`−115°C` — ideal for Arctic/Antarctic weather!)**, expands **~6× more** than mercury (more sensitive!). *Weaknesses:* boils at only **`78°C`** (cannot measure boiling water!), colourless (must be dyed red/blue!), **wets glass** (clings to bore!).\n" +
            "• *Why is WATER NEVER used in a thermometer?* (1) Freezes at `0°C`, boils at `100°C` (narrow); (2) **Anomalous expansion** between `0°C` and `4°C` (non-uniform!); (3) Wets glass, colourless, high specific heat capacity (slow!).",
        keyFormula = "\\text{Hg: } -39^{\\circ}\\text{C} \\to 357^{\\circ}\\text{C} \\quad | \\quad \\text{Alcohol: } -115^{\\circ}\\text{C} \\to 78^{\\circ}\\text{C} \\quad | \\quad \\text{Clinical: } 35\\text{–}42^{\\circ}\\text{C}",
        keyDistinctions =
          listOf(
            "Three thermometer design words: SENSITIVITY (large mm shift per °C → NARROW bore + LARGE bulb + high-γ liquid); RESPONSIVENESS (reacts fast → THIN glass bulb + SMALL bulb + good conductor); RANGE (wide °C span → WIDE bore or LONG stem).",
            "Clinical thermometer sterilization trap: NEVER boil it! 100°C far exceeds its 42°C limit and over-expands the mercury, bursting the glass!",
            "Thermocouple wins every JAMB question asking for 'rapidly varying temperature' or 'tiny localized hot spot' because of its tiny junction mass / low heat capacity!",
            "Alcohol wins 'very cold polar climate (−60°C)'; Mercury wins 'boiling water (100°C)'; Pyrometer wins 'blast furnace (1,600°C) without contact'!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Match each thermometer (thermocouple, gas, resistance, pyrometer) to its thermometric property.",
            "WAEC Objective: Explain why water is unsuitable as a thermometric liquid (anomalous expansion 0–4°C + wets glass + narrow range).",
            "WAEC Theory: Explain how making a capillary bore narrower affects sensitivity vs range.",
            "JAMB Objective: Identify the function of the constriction (kink) in a clinical thermometer.",
          ),
        examTip =
          "Whenever a question asks for **fast-changing temperatures** → **Thermocouple**. **Extremely cold (−80°C)** → **Alcohol**. **Extremely hot furnace** → **Pyrometer**. **Calibrating standard** → **Constant-volume gas thermometer**!",
        recap =
          "Mercury covers −39°C to 357°C; Alcohol covers −115°C to 78°C. Clinical thermometers (35–42°C) have a constriction to stop backflow. Thermocouples measure rapid temperature swings via e.m.f.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Which thermometer is BEST suited for measuring the rapidly fluctuating temperature inside a tiny spark-plug region of a running petrol engine?",
              options =
                listOf(
                  "Alcohol-in-glass thermometer",
                  "Clinical mercury thermometer",
                  "Constant-volume gas thermometer",
                  "Thermocouple thermometer",
                ),
              correctIndex = 3,
              hint = "Think of which sensor has an extremely tiny thermal mass (low heat capacity) and produces an instant electrical signal.",
              explanation = "A thermocouple has a microscopic two-metal junction with negligible heat capacity and generates an instantaneous thermoelectric e.m.f., making it ideal for tiny hot spots and rapidly varying temperatures!",
              optionExplanations =
                listOf(
                  "Alcohol boils away at 78°C and responds far too slowly.",
                  "Clinical thermometers cover only 35–42°C and would shatter immediately.",
                  "Constant-volume gas thermometers are accurate standards, yet large, bulky, and slow to track rapid changes.",
                  "Correct: thermocouple junctions react rapidly over high temperatures via Seebeck e.m.f.",
                ),
            ),
            MicroDrill(
              prompt = "To increase the SENSITIVITY (longer movement per 1°C rise) of a mercury-in-glass thermometer, a manufacturer should use:",
              options =
                listOf(
                  "A wider capillary bore and a smaller glass bulb",
                  "A narrower capillary bore and a larger glass bulb",
                  "Thicker glass walls around the bulb",
                  "Water instead of mercury",
                ),
              correctIndex = 1,
              hint = "Volume expansion ΔV = γ V₀ Δθ drives shift Δl = ΔV / A_bore. How do you maximize Δl?",
              explanation = "From Δl = (γ V₀ Δθ) / A_bore, a LARGER bulb volume V₀ expands more, and forcing it into a NARROWER bore area A_bore magnifies the length change Δl per degree!",
              optionExplanations =
                listOf(
                  "Wider bore + smaller bulb gives tiny Δl (LOW sensitivity, though wider range!).",
                  "Correct: narrower capillary bore + larger bulb produces maximum mm displacement per °C.",
                  "Thicker glass walls merely slow down thermal response time (worse responsiveness).",
                  "Water exhibits anomalous expansion from 0–4°C and is unusable in thermometers.",
                ),
            ),
          ),
      ),

      // ── 3. SOLID THERMAL EXPANSION (LINEAR, AREA, VOLUME) ────────────────────
      ConceptBlock(
        heading = "Linear, Area & Volume Expansion of Solids + Bimetallic Strips",
        explanation =
          "**Why Solids Expand on Heating:** Solid atoms vibrate inside an **asymmetric** interatomic energy well. Absorbing heat raises vibration amplitude, pushing atoms **slightly farther apart on average** — so **EVERY linear dimension grows**!\n\n" +
            "**1. The Three Solid Expansivities (`α : β : γ = 1 : 2 : 3`):**\n" +
            "• **Linear Expansivity (`α`, unit `K⁻¹` or `°C⁻¹`):** `ΔL = L₂ − L₁ = α L₁ Δθ` ⇒ **`L₂ = L₁ (1 + α Δθ)`**.\n" +
            "• **Area / Superficial Expansivity (`β = 2α`):** `ΔA = β A₁ Δθ = 2α A₁ Δθ` ⇒ **`A₂ = A₁ (1 + 2α Δθ)`**.\n" +
            "  *Why `β ≈ 2α`?* A square of side L grows to `L²(1 + αΔθ)² = L²(1 + 2αΔθ + α²Δθ²)`. Because `α ~ 10⁻⁵`, `α² ~ 10⁻¹⁰` is negligible!\n" +
            "• **Volume / Cubic Expansivity (`γ = 3α`):** `ΔV = γ V₁ Δθ = 3α V₁ Δθ` ⇒ **`V₂ = V₁ (1 + 3α Δθ)`**.\n" +
            "• **Thermal Stress / Force** (if a heated bar of length L, area A, Young's modulus Y is clamped rigid): strain `= α Δθ` ⇒ **`F = Y A α Δθ`** (enormous — buckles steel railway rails!).\n\n" +
            "**2. Key Engineering Applications & Consequences:**\n" +
            "• **Expansion Gaps & Bridge Rollers:** Small gaps between railway rails, comb-shaped joints + **steel rollers** under one end of long bridges (e.g. Third Mainland Bridge, Lagos!) let concrete/steel expand freely in afternoon heat without buckling!\n" +
            "• **Sagging Overhead Power Cables:** Strung with slight **slack (sag)** during hot weather so cold-night contraction cannot snap poles or wires.\n" +
            "• **Cracking Thick Glass Tumblers:** Pouring boiling water heats the inner wall first; poor conduction keeps the outer wall cool, creating uneven stress → cracks! **Pyrex (borosilicate) glass** survives because its `α` is extremely **LOW**!\n" +
            "• **Bimetallic Strip (`Brass α ≈ 1.9×10⁻⁵ > Steel α ≈ 1.2×10⁻⁵`):** Two equal strips riveted together:\n" +
            "  – When **HEATED:** Brass expands MORE (forms the longer OUTER arc) → strip bends **TOWARD the STEEL (lower-α) side**!\n" +
            "  – When **COOLED:** Brass contracts MORE → bends **TOWARD the BRASS (higher-α) side**!\n" +
            "  – *Uses:* Thermostats (pressing irons, electric kettles, ovens, fridges), fire alarms, car indicator flashers, compensated watch balance wheels.\n" +
            "• **Hot Riveting & Shrink-Fitting:** Red-hot steel rivets cool and contract violently, clamping ship plates airtight. Metal ring tyres heated to expand slip over axles, then grip tightly on cooling.\n" +
            "• **Pendulum Clocks:** In hot weather, brass pendulum rod **lengthens** → larger period `T = 2π√(L/g)` → clock swings slower and **LOSES time**! (High-precision clocks use **Invar** — `α ≈ 10⁻⁶ K⁻¹`!)",
        keyFormula = "\\Delta L = \\alpha L_1 \\Delta\\theta \\quad | \\quad \\beta = 2\\alpha \\quad | \\quad \\gamma = 3\\alpha \\quad | \\quad F_{\\text{thermal}} = Y A \\alpha \\Delta\\theta",
        keyDistinctions =
          listOf(
            "Heated metal plate with a circular HOLE (or metal ring/washer): the hole EXPANDS (grows LARGER!) at the EXACT same rate β = 2α as the surrounding solid — imagine zooming a photograph!",
            "Bimetallic strip rule: Heated ⇒ curves with LARGER-α metal on the OUTSIDE (convex), bending TOWARD smaller-α metal (concave)!",
            "Watch γ = 3α (NOT α³!!): if α = 1.2 × 10⁻⁵ K⁻¹, then β = 2.4 × 10⁻⁵ K⁻¹ and γ = 3.6 × 10⁻⁵ K⁻¹!",
            "Hot weather makes a pendulum clock run SLOW (loses time); cold weather shrinks L so it runs FAST (gains time)!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Calculate ΔL or final length L₂ of a steel rail/bridge span given α, L₁, θ₁, θ₂ (watch mm vs m!).",
            "WAEC Objective: Given linear expansivity α, ask for area expansivity (2α) or cubic expansivity (3α) — watch out for α² and α³ distractors!",
            "JAMB Objective: Predict which way a heated brass–iron bimetallic strip bends.",
            "WAEC Objective: What happens to the diameter of a hole drilled inside a brass disc when the disc is heated uniformly (INCREASES!).",
          ),
        examTip =
          "Picture a heated brass washer like enlarging a photo on your phone — **every part gets bigger**, including the hole in the middle!",
        recap =
          "ΔL = αL₁Δθ; β = 2α; γ = 3α (never α³!). Holes expand like solid metal. Heated bimetallic strips bend toward the lower-α metal (steel/invar).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A flat brass plate contains a circular hole of area 50.0 cm² at 20°C. If the plate is heated uniformly in an oven to 120°C (take brass linear expansivity α = 2.0 × 10⁻⁵ K⁻¹), what happens to the hole's area?",
              options =
                listOf(
                  "Decreases by 0.20 cm² because metal expands inward",
                  "Remains unchanged at 50.0 cm²",
                  "Increases by 0.10 cm² to 50.10 cm²",
                  "Increases by 0.20 cm² to 50.20 cm²",
                ),
              correctIndex = 3,
              hint = "A hole expands outward with superficial expansivity β = 2α! Compute ΔA = (2α) A₁ Δθ.",
              explanation = "Heating enlarges the hole just like a solid brass disc: β = 2α = 4.0 × 10⁻⁵ K⁻¹; Δθ = 100 K ⇒ ΔA = 4.0×10⁻⁵ × 50.0 × 100 = +0.20 cm² ⇒ A₂ = 50.20 cm²!",
              optionExplanations =
                listOf(
                  "Classic misconception: uniform heating expands the circumference outward, making the hole LARGER, never smaller!",
                  "The hole must expand with the surrounding crystal lattice.",
                  "0.10 cm² uses linear α instead of area expansivity β = 2α!",
                  "Correct: ΔA = (2 × 2.0×10⁻⁵) × 50.0 × 100 = +0.20 cm² ⇒ 50.20 cm².",
                ),
            ),
            MicroDrill(
              prompt = "A flat copper cube has linear expansivity α = 1.7 × 10⁻⁵ K⁻¹. What is its cubic (volume) expansivity γ?",
              options =
                listOf(
                  "1.7 × 10⁻⁵ K⁻¹",
                  "3.4 × 10⁻⁵ K⁻¹",
                  "5.1 × 10⁻⁵ K⁻¹",
                  "4.9 × 10⁻¹⁵ K⁻¹",
                ),
              correctIndex = 2,
              hint = "Use γ = 3α (multiply α by 3, do NOT cube it!).",
              explanation = "γ = 3α = 3 × (1.7 × 10⁻⁵) = 5.1 × 10⁻⁵ K⁻¹.",
              optionExplanations =
                listOf(
                  "1.7 × 10⁻⁵ K⁻¹ is the linear expansivity α itself.",
                  "3.4 × 10⁻⁵ K⁻¹ (= 2α) is the area (superficial) expansivity β!",
                  "Correct: γ = 3α = 5.1 × 10⁻⁵ K⁻¹.",
                  "4.9 × 10⁻¹⁵ wrongly CUBES α (α³) instead of multiplying by 3!",
                ),
            ),
          ),
      ),

      // ── 4. LIQUID EXPANSION & ANOMALOUS EXPANSION OF WATER ───────────────────
      ConceptBlock(
        heading = "Expansion of Liquids & Anomalous Expansion of Water",
        explanation =
          "**1. Real vs Apparent Cubic Expansivity of Liquids:**\n" +
            "Because liquids have no fixed shape, they have **ONLY cubic (volume) expansivity** (typically ~10× larger than solids!). Whenever you heat a liquid inside a glass flask, the **flask ALSO expands**:\n" +
            "• **Initial Dip Observation:** Gently heat a round-bottom flask completely filled with coloured water and fitted with a narrow glass tube. The water column **FIRST DROPS SLIGHTLY** (glass absorbs heat first and expands!), **THEN RISES SHARPLY** (water heats up and expands much faster than glass!).\n" +
            "• **Golden Liquid Expansion Equation:**\n" +
            "  **`γ_real = γ_apparent + γ_container = γ_apparent + 3 α_glass`**\n" +
            "  – `γ_apparent = (Volume expelled / overflow) / (Original volume × Δθ)` (also `= mass expelled / (mass remaining × Δθ)` in a density bottle!).\n" +
            "• **Effect on Density:** As a liquid (or solid) expands on heating, its mass stays constant while volume grows `V₂ = V₁(1 + γΔθ)`, so **density DECREASES**: **`ρ₂ = ρ₁ / (1 + γΔθ)`**.\n\n" +
            "**2. Anomalous (Unusual) Expansion of Water (`0°C → 4°C`):**\n" +
            "Most liquids expand steadily as temperature rises. **Pure water is a life-saving exception between `0°C` and `4°C`:**\n" +
            "• At **0°C**, ice melts into water still containing open, cage-like **hydrogen-bonded clusters** (lots of empty space → ice density is only **`917 kg/m³`**, so ice **FLOATS**!).\n" +
            "• Warming from **`0°C → 4°C`**: hydrogen-bonded cages collapse inward faster than thermal vibration pushes molecules apart → **VOLUME CONTRACTS (shrinks!)** and **DENSITY INCREASES!**\n" +
            "• At **`4°C`**: water achieves its **MINIMUM VOLUME** and **MAXIMUM DENSITY (`1,000 kg/m³ = 1.00 g/cm³`)**!\n" +
            "• Above **`4°C` (`4°C → 100°C`)**: normal thermal expansion dominates → volume grows and density falls.\n\n" +
            "**3. Hope's Apparatus & Real-World Consequences:**\n" +
            "• **Biological Survival in Frozen Lakes:** As winter air chills a pond, surface water cools to **4°C**, becomes **densest**, and **SINKS** to the bottom. Once the whole pond hits 4°C, further cooling (`3°C, 2°C, 1°C, 0°C`) creates *lighter* water that stays on TOP and freezes into an insulating ice sheet — leaving liquid **4°C water at the bottom** so fish & aquatic plants survive!\n" +
            "• **Bursting Water Pipes & Glass Bottles in Freezers:** Water freezing into ice expands by **~9% in volume**, generating immense pressure that splits iron pipes, car radiators (use antifreeze!), sealed glass bottles, and mountain rocks (*frost weathering*!).",
        keyFormula = "\\gamma_{\\text{real}} = \\gamma_{\\text{apparent}} + \\gamma_{\\text{vessel}} = \\gamma_{\\text{apparent}} + 3\\alpha_{\\text{glass}} \\quad | \\quad \\rho_{\\max}(\\text{H}_2\\text{O}) \\text{ at } 4^{\\circ}\\text{C}",
        keyDistinctions =
          listOf(
            "γ_real is ALWAYS GREATER than γ_apparent (for a positively expanding container): γ_r = γ_a + 3α_glass!",
            "Liquid water at 4°C: Density graph is an INVERTED-U peaking at 4°C; Volume graph is a U-SHAPE bottoming out at 4°C!",
            "Never confuse α_glass with γ_glass: if α_glass = 9 × 10⁻⁶ K⁻¹, then γ_glass = 3 × 9 × 10⁻⁶ = 2.7 × 10⁻⁵ K⁻¹!",
            "Density bottle formula: γ_app = (mass overflowed) / (mass REMAINING × Δθ) — NOT total initial mass in the denominator!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given γ_apparent (or overflow volume) and linear expansivity α_glass, find γ_real (multiply α by 3!).",
            "WAEC Objective: Identify the correct Volume vs Temp (U-dip at 4°C) or Density vs Temp (peak at 4°C) sketch for water.",
            "WAEC Theory: Explain why ponds in temperate countries freeze from the TOP downward and give the temperature at the bottom (~4°C).",
            "JAMB Objective: Why water in a narrow tube above a heated glass flask momentarily drops before rising.",
          ),
        examTip =
          "Watch the sneaky unit trick: problems often give **`γ_app`** in `10⁻⁴` and **`α_glass`** in `10⁻⁶` or `10⁻⁵`! Convert BOTH to the same power of ten (AND multiply `α_glass` by 3!) before adding!",
        recap =
          "γ_real = γ_apparent + 3α_glass. Water contracts from 0°C to 4°C, hitting MINIMUM volume & MAXIMUM density (1,000 kg/m³) at 4°C — keeping lake bottoms unfrozen for fish.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A liquid has an apparent cubic expansivity γ_a = 1.50 × 10⁻⁴ K⁻¹ inside a glass vessel whose LINEAR expansivity is α_g = 1.0 × 10⁻⁵ K⁻¹. What is the REAL (absolute) cubic expansivity γ_r of the liquid?",
              options =
                listOf(
                  "1.20 × 10⁻⁴ K⁻¹",
                  "1.60 × 10⁻⁴ K⁻¹",
                  "1.80 × 10⁻⁴ K⁻¹",
                  "4.50 × 10⁻⁴ K⁻¹",
                ),
              correctIndex = 2,
              hint = "Convert α_g into cubic expansivity γ_g = 3 α_g first, then add γ_r = γ_a + γ_g!",
              explanation = "γ_g = 3 α_g = 3 × 1.0 × 10⁻⁵ = 3.0 × 10⁻⁵ = 0.30 × 10⁻⁴ K⁻¹. Therefore γ_r = (1.50 + 0.30) × 10⁻⁴ = 1.80 × 10⁻⁴ K⁻¹.",
              optionExplanations =
                listOf(
                  "1.20 × 10⁻⁴ subtracts γ_g instead of adding it — real expansion exceeds apparent!",
                  "1.60 × 10⁻⁴ forgets to multiply α_g by 3 (adds 0.10 instead of 0.30)!",
                  "Correct: γ_r = 1.50 × 10⁻⁴ + 3(1.0 × 10⁻⁵) = 1.80 × 10⁻⁴ K⁻¹.",
                  "4.50 × 10⁻⁴ wrongly multiplies γ_a itself by 3.",
                ),
            ),
            MicroDrill(
              prompt = "A sealed sample of pure liquid water at 0°C is warmed steadily to 10°C. How does its VOLUME behave?",
              options =
                listOf(
                  "Increases steadily throughout from 0°C to 10°C",
                  "Decreases steadily throughout from 0°C to 10°C",
                  "Decreases from 0°C to 4°C, then increases from 4°C to 10°C",
                  "Increases from 0°C to 4°C, then decreases from 4°C to 10°C",
                ),
              correctIndex = 2,
              hint = "Water reaches its MAXIMUM density (hence MINIMUM volume!) at 4°C.",
              explanation = "Between 0°C and 4°C water exhibits anomalous contraction (volume drops to a minimum at 4°C). Above 4°C it expands normally as temperature rises to 10°C.",
              optionExplanations =
                listOf(
                  "Steady expansion applies to normal liquids like mercury or alcohol, not water below 4°C.",
                  "Water stops contracting at 4°C and expands above 4°C.",
                  "Correct: volume dips to its minimum at 4°C, then expands from 4°C to 10°C.",
                  "That describes DENSITY (rises to peak at 4°C, then falls), NOT volume!",
                ),
            ),
          ),
      ),

      // ── 5. MOLECULAR / KINETIC THEORY OF MATTER ──────────────────────────────
      ConceptBlock(
        heading = "Molecular Kinetic Theory of Matter, States & Brownian Motion",
        explanation =
          "**1. Core Postulates of the Kinetic Theory (Ideal Gas):**\n" +
            "1. All matter consists of tiny discrete particles (**atoms/molecules**) in **continuous, random motion**.\n" +
            "2. Gas molecules occupy **negligible volume** compared to the total volume of their container (mostly empty space!).\n" +
            "3. **No intermolecular attractive/repulsive forces** act between ideal gas molecules except during brief collisions.\n" +
            "4. All collisions (molecule–molecule and molecule–wall) are **perfectly ELASTIC** (total KE conserved!). **Gas pressure** equals the steady rate of momentum change per unit wall area from countless molecular impacts!\n" +
            "5. The **average translational kinetic energy** of gas molecules is **directly proportional to the ABSOLUTE (Kelvin) temperature T** (`KE_avg ∝ T`, independent of gas identity!).\n\n" +
            "**2. Experimental Evidence for the Kinetic Theory:**\n" +
            "• **Brownian Motion (Robert Brown, 1827):** Viewing illuminated smoke particles in a **smoke cell** under a microscope reveals bright specks executing **erratic, random zig-zag jitter**. *Why?* Invisible, tiny, fast-moving **air molecules** bombard each smoke speck unevenly from different sides! *(Note: you see the SMOKE particles, NOT the air molecules themselves!)*\n" +
            "• **Diffusion:** Spontaneous net spreading of particles from high to low concentration until uniform (e.g. perfume across a room, dense brown `Br₂` gas diffusing UP into air, purple `KMnO₄` crystal spreading in water). Fastest in **gases** (big gaps, fast speeds), slower in liquids, negligible in solids. **Lighter molecules & higher temperatures diffuse FASTER!**\n" +
            "• **Osmosis:** Net diffusion of *solvent* (water) molecules across a semi-permeable membrane from dilute to concentrated solution.\n\n" +
            "**3. Microscopic Comparison of Matter States & Crystals:**\n" +
            "• **Solids:** Tightly packed, strong forces, vibrate about **fixed mean positions** → fixed shape & fixed volume, virtually incompressible.\n" +
            "  – *Crystalline solids* (NaCl, diamond, quartz, metals): orderly repeating 3D lattice, **sharp melting point**.\n" +
            "  – *Amorphous (non-crystalline) solids* (glass, wax, rubber, plastics): disordered random structure, **soften gradually** over a range (no sharp melting point!).\n" +
            "• **Liquids:** Close together, moderate forces, slide/roll past neighbours → fixed volume, takes container shape.\n" +
            "• **Gases:** Far apart, negligible forces, rapid free straight-line flight → no fixed shape/volume, highly compressible.",
        keyFormula = "\\overline{E}_k = \\frac{3}{2} k_B T \\propto T(\\text{K}) \\quad | \\quad P = \\frac{1}{3}\\rho \\overline{c^2}",
        keyDistinctions =
          listOf(
            "In a smoke-cell experiment, you observe SMOKE SPECKS (not air molecules!), pushed by UNEQUAL random collisions from invisible air molecules!",
            "At the SAME temperature T, light hydrogen (H₂) and heavy oxygen (O₂) molecules have the EXACT SAME average kinetic energy — therefore lighter H₂ must move MUCH FASTER (½mv² equal)!",
            "Crystalline solid = sharp melting point & regular geometric shape; Amorphous solid (glass, plastic, candle wax) = NO sharp melting point!",
            "Gas molecules still move when pressure is constant — heating makes them collide HARDER and faster!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: State what causes the bright zig-zag dots in a smoke-cell Brownian motion experiment.",
            "WAEC Objective: Distinguish crystalline (NaCl, ice, copper) from amorphous (glass, sulphur/plastic, wax) solids.",
            "JAMB Objective: Compare average kinetic energy of two different gases at the SAME temperature (EQUAL!).",
            "WAEC Theory: Explain gas pressure microscopically using Newton's 2nd law (rate of change of momentum of elastic wall collisions).",
          ),
        examTip =
          "Whenever a JAMB question mentions **two different gases at the same temperature**, remember: **Same T ⇒ Same average KE** (always!). Lighter gas simply moves *faster*!",
        recap =
          "Gas pressure comes from elastic molecular impacts on walls. Average molecular KE ∝ Kelvin T. Brownian motion & diffusion prove random motion. Crystalline solids have sharp melting points; amorphous ones don't.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A sample of light helium gas and a sample of heavy carbon dioxide gas are kept in separate jars at the EXACT same temperature of 300 K. Compare their molecules:",
              options =
                listOf(
                  "CO₂ molecules have greater average kinetic energy because they are heavier",
                  "Helium molecules have greater average kinetic energy because they move faster",
                  "Both gases have the SAME average translational kinetic energy, though helium moves faster",
                  "Both gases have the exact same average molecular speed",
                ),
              correctIndex = 2,
              hint = "According to Kinetic Theory, average translational KE depends ONLY on absolute temperature T!",
              explanation = "At 300 K, both gases share the exact same average translational KE (= 3/2 k_B T). Since KE = ½mv² and helium has much smaller mass m, helium molecules must have a much higher average speed v!",
              optionExplanations =
                listOf(
                  "Average KE depends strictly on Kelvin temperature T, not molecular mass!",
                  "Moving faster merely compensates for helium's tiny mass — ½mv² stays equal!",
                  "Correct: same T ⇒ identical average KE; smaller mass ⇒ higher speed for helium.",
                  "Equal speeds with unequal masses would give different kinetic energies (different temperatures!).",
                ),
            ),
            MicroDrill(
              prompt = "Which property best distinguishes a CRYSTALLINE solid (such as common salt) from an AMORPHOUS solid (such as glass or candle wax)?",
              options =
                listOf(
                  "Crystalline solids are always transparent liquids at room temperature",
                  "Crystalline solids possess a regular repeating particle lattice and a SHARP melting point",
                  "Amorphous solids have stronger metallic conductivity",
                  "Amorphous solids have higher density than every metal",
                ),
              correctIndex = 1,
              hint = "Think of how ice melts abruptly at 0°C versus how glass or wax softens slowly when heated.",
              explanation = "Crystalline solids have orderly long-range 3D lattices so all bonds break at one definite sharp melting temperature, whereas amorphous solids have disordered arrangements and soften gradually over a wide range.",
              optionExplanations =
                listOf(
                  "Solids are neither liquids nor always transparent.",
                  "Correct: orderly lattice + definite sharp melting point characterize crystals.",
                  "Glass and wax are electrical insulators, not metallic conductors.",
                  "Amorphous plastics/wax are much less dense than metals.",
                ),
            ),
          ),
      ),

      // ── 6. THE THREE GAS LAWS (BOYLE'S, CHARLES' & PRESSURE LAW) ─────────────
      ConceptBlock(
        heading = "Boyle's, Charles' & Pressure Laws (Graphs & Absolute Zero)",
        explanation =
          "**CRITICAL RULE:** In **Charles' Law** and **Pressure Law**, temperature **MUST BE IN KELVIN (`T = θ + 273`)**! Never divide by Celsius!\n\n" +
            "**1. Boyle's Law (Constant Temperature & Mass — Isothermal):**\n" +
            "• *Statement:* The volume V of a fixed mass of gas is **inversely proportional** to its pressure P at constant temperature:\n" +
            "  **`P ∝ 1/V ⇒ P V = constant ⇒ P₁ V₁ = P₂ V₂`**\n" +
            "• *Kinetic explanation:* Halving V at constant T keeps molecular speed unchanged, yet packs twice as many molecules per m³ → **twice as many wall collisions per second** → double pressure!\n" +
            "• *Graphs:* `P vs V` = smooth curve (**rectangular hyperbola**); `P vs 1/V` = **straight line through origin**; `PV vs P` = **flat horizontal line**!\n\n" +
            "**2. Charles' Law (Constant Pressure & Mass — Isobaric):**\n" +
            "• *Statement:* The volume V of a fixed mass of gas is **directly proportional** to its **absolute (Kelvin) temperature T** at constant pressure (equivalently, expands by `1/273` of its `0°C` volume per `1°C` rise!):\n" +
            "  **`V ∝ T(K) ⇒ V₁ / T₁ = V₂ / T₂`**   *(and `V_θ = V₀(1 + θ/273)` ⇒ cubic expansivity **`γ_p = 1/273 ≈ 3.66 × 10⁻³ K⁻¹`**!)*\n" +
            "• *Kinetic explanation:* Heating raises molecular speed; to keep collision pressure constant, container walls must expand to larger volume V.\n" +
            "• *Graphs:* `V vs T(K)` = straight line **through origin `(0 K, 0)`**; `V vs θ(°C)` = straight line extrapolating backward to **`θ = −273°C`** (**Absolute Zero**!).\n\n" +
            "**3. Pressure / Gay-Lussac's Law (Constant Volume & Mass — Isochoric):**\n" +
            "• *Statement:* The pressure P of a fixed mass of gas is **directly proportional** to its **absolute (Kelvin) temperature T** at constant volume:\n" +
            "  **`P ∝ T(K) ⇒ P₁ / T₁ = P₂ / T₂`**\n" +
            "• *Kinetic explanation:* In a rigid container (fixed V), heating makes molecules hit the walls **faster AND more frequently** → higher pressure! *Explains why car tyres get harder / burst on hot afternoon highways and why aerosol cans warn 'Do Not Incinerate'!*",
        keyFormula = "P_1 V_1 = P_2 V_2 \\; (\\text{Boyle}) \\quad | \\quad \\frac{V_1}{T_1} = \\frac{V_2}{T_2} \\; (\\text{Charles}) \\quad | \\quad \\frac{P_1}{T_1} = \\frac{P_2}{T_2} \\; (\\text{Pressure})",
        keyDistinctions =
          listOf(
            "DOUBLING °C does NOT double volume! Heating a gas from 27°C (300 K) to 54°C (327 K) increases volume by only 9% (327/300), NOT 100%! To DOUBLE volume from 27°C, heat to 600 K = 327°C!",
            "Boyle's Law allows ANY consistent pressure unit (Pa, kPa, atm, cmHg, mmHg) as long as P₁ and P₂ match — and same for V₁, V₂!",
            "Cubic expansivity γ_p (and pressure coefficient β_v) of ALL ideal gases equals 1/273 K⁻¹ ≈ 3.66 × 10⁻³ K⁻¹!",
            "For an air bubble rising from the bottom of a lake at constant temperature: water pressure drops (P_abs = P_atm + hρg → P_atm), so bubble VOLUME INCREASES!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: 'A gas at 27°C doubles in volume at constant pressure — find new temperature in °C!' (300 K × 2 = 600 K = 327°C, NOT 54°C!).",
            "WAEC Objective: Identify the straight-line graph for Boyle's law (P vs 1/V through origin!) vs hyperbola (P vs V).",
            "JAMB Objective: Air bubble volume doubles/triples as it rises from lake bottom to surface (find depth h using P_atm = H ρ_w g ≈ 10 m water!).",
            "WAEC Theory: Extrapolate a Charles' law V vs θ(°C) plot back to −273°C to define Absolute Zero.",
          ),
        examTip =
          "Instant Kelvin trick for JAMB favourite temperatures: **`0°C = 273 K`**, **`27°C = 300 K`**, **`77°C = 350 K`**, **`127°C = 400 K`**, **`227°C = 500 K`**, **`327°C = 600 K`**!",
        recap =
          "Boyle (const T): P₁V₁ = P₂V₂ (P vs 1/V linear). Charles (const P): V₁/T₁ = V₂/T₂. Pressure (const V): P₁/T₁ = P₂/T₂. Always use KELVIN (T = °C + 273)!",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A fixed mass of dry gas at 27°C is heated at constant pressure until its volume DOUBLES. What is its new temperature in degrees Celsius?",
              options = listOf("54°C", "273°C", "327°C", "600°C"),
              correctIndex = 2,
              hint = "Convert 27°C to Kelvin first (27 + 273 = 300 K), double it to get T₂ in Kelvin, then subtract 273 to return to °C!",
              explanation = "T₁ = 27 + 273 = 300 K. Doubling volume at constant P doubles Kelvin temperature: T₂ = 2 × 300 = 600 K. Convert back to Celsius: θ₂ = 600 − 273 = 327°C!",
              optionExplanations =
                listOf(
                  "54°C (= 2 × 27) is the #1 JAMB trap — doubling Celsius instead of Kelvin!",
                  "273°C (= 546 K) is less than 600 K.",
                  "Correct: T₂ = 2 × 300 K = 600 K ⇒ 600 − 273 = 327°C.",
                  "600 is the answer in KELVIN (600 K), before subtracting 273 for °C!",
                ),
            ),
            MicroDrill(
              prompt = "Which graph is a STRAIGHT LINE passing directly through the origin for a fixed mass of an ideal gas obeying Boyle's Law at constant temperature?",
              options =
                listOf(
                  "Pressure P plotted against Volume V",
                  "Pressure P plotted against 1 / V",
                  "Product PV plotted against Volume V",
                  "Volume V plotted against Celsius temperature θ",
                ),
              correctIndex = 1,
              hint = "Compare P = k · (1/V) with the straight-line equation y = m x + 0!",
              explanation = "From PV = k ⇒ P = k(1/V), plotting P against 1/V produces a straight line passing cleanly through the origin with slope k = PV.",
              optionExplanations =
                listOf(
                  "P vs V is a curved rectangular hyperbola that never touches either axis.",
                  "Correct: P ∝ 1/V yields a straight line through the origin.",
                  "PV vs V is a flat horizontal line (constant y = k), NOT through the origin!",
                  "V vs θ(°C) is Charles' law and cuts the horizontal axis at −273°C, not the origin.",
                ),
            ),
          ),
      ),

      // ── 7. GENERAL GAS LAW, IDEAL GAS EQUATION & PAPER 3 PRACTICALS ──────────
      ConceptBlock(
        heading = "General Gas Law, Ideal Gas Equation, Real Gases & Paper 3",
        explanation =
          "**1. Combined (General) Gas Law:** Combining Boyle's, Charles', and Pressure laws for a fixed mass of gas:\n" +
            "• **`(P₁ V₁) / T₁ = (P₂ V₂) / T₂`** *(with T₁, T₂ strictly in **Kelvin**!)*\n" +
            "• **Standard Temperature & Pressure (S.T.P.):** `T = 0°C = 273 K` and `P = 760 mmHg = 1 atm = 1.013 × 10⁵ Pa`.\n\n" +
            "**2. Universal Ideal Gas Equation:** For `n` moles of ideal gas:\n" +
            "• **`P V = n R T`** (where molar gas constant **`R = 8.31 J mol⁻¹ K⁻¹`** — MUST use SI units: `P` in **Pa**, `V` in **m³**, `T` in **K**! Recall `1 m³ = 1,000 L = 10⁶ cm³`!).\n" +
            "• **Dalton's Law of Partial Pressures** *(gas collected over water)*: Total pressure equals dry gas pressure plus saturated water vapour pressure (SVP): **`P_dry = P_total − SVP`**!\n\n" +
            "**3. Capillary Tube Trapped-Air Mercury Pellet Problems (Boyle's Law Classic!):**\n" +
            "Suppose a uniform narrow glass tube traps dry air behind a mercury thread of length **`x` cm** (atmospheric pressure `= H` cmHg, usually `76 cmHg`). At constant T, since tube area is uniform, `V ∝ l` (`P₁ l₁ = P₂ l₂`):\n" +
            "• **Horizontal tube:** `P = H` (weight of mercury supported by glass wall!).\n" +
            "• **Vertical, open end UP:** mercury presses DOWN onto trapped air → **`P = H + x`** (air column is *shortest*!).\n" +
            "• **Vertical, open end DOWN (inverted):** mercury pulls DOWN away from trapped air → **`P = H − x`** (air column is *longest*!).\n\n" +
            "**4. Real Gases vs Ideal Gases:** No real gas obeys `PV = nRT` perfectly everywhere. Real gases behave most like ideal gases at **HIGH temperature** (fast molecules ignore weak attractions) and **LOW pressure** (wide spacing makes molecular size negligible!). They deviate strongly (and liquefy!) at **LOW temperature & HIGH pressure**.\n\n" +
            "**5. WAEC Paper 3 Charles' Law Practical (Conc. H₂SO₄ Index in Capillary Tube):**\n" +
            "• A tiny bead of **concentrated H₂SO₄** (both traps air AND **dries** it so no water vapour ruins the law!) moves along a uniform capillary tube inside a stirred water bath.\n" +
            "• Record air-column length `l` at `10°C` intervals from `20°C` to `80°C`. Plot **`l` vs `θ(°C)`** → straight line whose backward x-intercept gives **Absolute Zero (`≈ −273°C`)**!\n" +
            "• **Precautions (past tense!):** (1) Stirred the water bath gently and continuously for uniform temperature; (2) Used concentrated H₂SO₄ index to keep trapped air dry; (3) Allowed steady temperature equilibrium before reading each length; (4) Avoided parallax error when reading ruler & thermometer at eye level; (5) Kept trapped air column fully submerged beneath the water surface.",
        keyFormula = "\\frac{P_1 V_1}{T_1} = \\frac{P_2 V_2}{T_2} \\quad | \\quad P V = n R T \\quad | \\quad P_{\\text{tube}} = H \\pm x",
        keyDistinctions =
          listOf(
            "In PV = nRT with R = 8.31 J/(mol·K), convert cm³ → m³ (÷ 10⁶), litres → m³ (÷ 1,000), and atm → Pa (× 1.01 × 10⁵)!",
            "Trapped-air tube: Horizontal = H; Open end UP = H + x (squeezed shorter!); Open end DOWN = H − x (stretched longer!).",
            "Conc. H₂SO₄ droplet in a Charles' law capillary tube plays TWO roles: (1) movable frictionless pointer/index, AND (2) drying agent absorbing moisture!",
            "Real gases approach ideal behaviour at HIGH T and LOW P — NOT low T and high P!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: General gas law problem converting volume at (P₁, °C) to S.T.P. (760 mmHg, 273 K).",
            "WAEC Objective: Trapped-air column sealed by mercury pellet rotated from horizontal to vertical open-end up or down.",
            "JAMB Objective: Conditions under which a real gas obeys the ideal gas equation most closely (high T, low P).",
            "WAEC Practical/Objective: Subtract saturated vapour pressure (SVP) before applying Boyle's/General Gas Law to gas collected over water!",
          ),
        examTip =
          "For a vertical trapped-air tube, picture the mercury plug like a heavy coin: **open end UP** → coin *squashes* the air underneath (**`H + x`**); **open end DOWN** → coin *hangs* off the air, pulling pressure down (**`H − x`**)!",
        recap =
          "PV/T = const; PV = nRT (SI units!). Collected over water: P_dry = P_total − SVP. Trapped tube: H (flat), H+x (up), H−x (down). Real gases act ideal at HIGH T & LOW P.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A uniform glass capillary tube closed at one end traps a 20 cm column of dry air behind a 16 cm thread of mercury when held HORIZONTALLY (atmospheric pressure H = 76 cmHg). When turned vertically with its OPEN END DOWNWARD at constant temperature, the pressure of the trapped air becomes:",
              options = listOf("16 cmHg", "60 cmHg", "76 cmHg", "92 cmHg"),
              correctIndex = 1,
              hint = "With the open end pointing DOWN, mercury's weight pulls AWAY from the trapped air above it: P = H − x!",
              explanation = "Atmosphere pushes UP with H = 76 cmHg supporting both the trapped air P and the 16 cm mercury column: P + 16 = 76 ⇒ P = 76 − 16 = 60 cmHg (so the air column stretches LONGER!).",
              optionExplanations =
                listOf(
                  "16 cmHg is merely the pressure of the mercury thread alone.",
                  "Correct: open end downward ⇒ P = H − x = 76 − 16 = 60 cmHg.",
                  "76 cmHg is the trapped air pressure when the tube lies HORIZONTALLY.",
                  "92 cmHg (= 76 + 16) is the pressure when the tube stands vertically with its OPEN END UPWARD!",
                ),
            ),
            MicroDrill(
              prompt = "Under which pair of physical conditions does a REAL gas (such as nitrogen or carbon dioxide) behave most closely like an IDEAL gas?",
              options =
                listOf(
                  "Low temperature and high pressure",
                  "High temperature and low pressure",
                  "Low temperature and low pressure",
                  "High temperature and very high pressure",
                ),
              correctIndex = 1,
              hint = "When are molecules farthest apart (tiny volume share) and moving too fast for intermolecular attractions to matter?",
              explanation = "At LOW pressure molecules are widely spaced (negligible molecular volume), and at HIGH temperature their high kinetic energy easily overcomes weak intermolecular attractions!",
              optionExplanations =
                listOf(
                  "Low T and high P cause the LARGEST deviations — real gases even liquefy there!",
                  "Correct: high temperature + low pressure minimize both molecular volume and attraction effects.",
                  "At low temperature, slow molecules feel noticeable intermolecular attractions.",
                  "At very high pressure, molecules crowd so tightly that their own volume is no longer negligible.",
                ),
            ),
          ),
      ),
    )
}
