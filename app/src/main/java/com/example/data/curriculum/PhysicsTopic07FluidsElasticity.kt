package com.example.data.curriculum

/**
 * Authoritative MeritPrep 2.0 lesson for Physics Module 02, Topic 7 (completes Module 02):
 * Solid & Hydrostatic Pressure, Barometers, Pascal's Principle, U-Tube Manometers & Siphons,
 * Density & Relative Density, Archimedes' Principle, Law of Flotation & Hydrometers,
 * Elasticity, Hooke's Law, Stress–Strain Curves & Young's Modulus, Cohesion/Adhesion,
 * Surface Tension & Capillarity, Viscosity, Terminal Velocity & Paper 3 Spring Practical.
 *
 * Syllabus basis: JAMB UTME Physics Sec. 5 (Elasticity), Sec. 6 (Pressure), Sec. 7 (Liquids at Rest),
 * & Molecular Properties (Surface Tension, Capillarity, Viscosity) + WAEC WASSCE Physics Sec. I / Paper 3.
 */
object PhysicsTopic07FluidsElasticity {

  val lesson: Lesson by lazy {
    Lesson(
      id = "phys_07_fluids_elasticity",
      moduleId = "phys_mod_2",
      subjectId = "physics",
      title = "Pressure, Upthrust, Archimedes, Elasticity & Viscosity",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 5–7 • WAEC Hydrostatics, Elasticity & Fluids",
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 5 (Elasticity), Sec. 6 (Pressure), Sec. 7 (Liquids at Rest) & Surface/Viscous Properties",
          waecSection = "WAEC WASSCE Physics Sec. I (Properties of Matter: Pressure, Upthrust, Flotation, Elasticity, Surface Tension, Capillarity & Viscosity)",
          jambObjectives =
            listOf(
              "Define pressure (P = F/A), compute max/min pressures exerted by solids, calculate fluid pressure P = hρg, gauge vs absolute pressure, and read barometers/manometers.",
              "Apply Pascal's Principle to hydraulic presses and brakes (F₁/A₁ = F₂/A₂), balance immiscible liquids in U-tubes (h₁ρ₁ = h₂ρ₂), and explain siphons, syringes, and pumps.",
              "Calculate density and relative density (solids, liquids, mixtures, RD bottle); apply Archimedes' Principle (U = V_sub ρ_f g = W_air − W_fluid) and Law of Flotation (fraction submerged = ρ_s / ρ_f).",
              "State and apply Hooke's Law (F = ke), elastic energy (½Fe = ½ke²), series vs parallel spring constants, tensile stress, tensile strain, and Young's modulus (Y = FL/Ae).",
              "Explain cohesion vs adhesion, surface tension (ways to reduce it), meniscus shapes, capillarity (h ∝ 1/r), viscosity (liquid vs gas temperature trends), Stokes' law, and terminal velocity.",
            ),
          waecObjectives =
            listOf(
              "Explain why mercury is preferred over water in a simple barometer (height 0.76 m vs 10.3 m) and state how a siphon fails in a vacuum.",
              "Account for ships floating (hollow hull reduces average density), Plimsoll lines (fresh vs salty sea water), submarines (ballast tanks), and hydrometer design features (inverted scale).",
              "Sketch and fully label the load–extension / stress–strain graph for a ductile metal wire (proportionality limit, elastic limit, yield point, UTS, breaking point).",
              "Distinguish solid friction from fluid viscosity, sketch the velocity–time graph of a sphere reaching terminal velocity in a viscous oil, and write the force balance W = U + F_v.",
              "Execute Paper 3 experiments: Hooke's law spiral spring (plot F vs e ⇒ slope k), Eureka displacement can, and spring-balance determination of relative density of a solid and liquid.",
            ),
          overlapSummary =
            "Both JAMB and WAEC extensively test P = hρg, Pascal's hydraulic press, U-tube h₁ρ₁ = h₂ρ₂, Archimedes weight-loss RD formulas, flotation fraction (ρ_s/ρ_f), Hooke's law & elastic energy ½ke², Young's modulus, detergent/heat lowering surface tension, concave water vs convex mercury menisci, and terminal velocity W = U + F_v.",
          jambSpecificFocus =
            "High-speed traps: cm² → m² (×10⁻⁴!) and mm² → m² (×10⁻⁶!), absolute pressure = P_atm + hρg, max block pressure uses SMALLEST face area, RD has NO units, springs in SERIES give SMALLER k (softer!), heating liquids LOWERS viscosity while heating gases RAISES it, and ice melting in water leaves water level UNCHANGED.",
          waecSpecificFocus =
            "Formal definitions (pressure, Pascal's law, Archimedes' principle, flotation, elastic limit, yield point, Young's modulus, surface tension, viscosity, terminal velocity), labelled stress–strain & terminal-velocity graphs, hydrometer calibration explanation, and molecular explanations of capillarity.",
          waecPracticalFocus =
            "Paper 3 spiral spring (record unstretched pointer reading l₀, add slotted masses gently below elastic limit, wait for oscillation to stop, avoid parallax using eye-level pointer/mirror scale, calculate e = l − l₀, plot F vs e ⇒ slope k) and Archimedes relative-density practical.",
          sourceReferences =
            listOf(
              "Official JAMB UTME Physics Syllabus — Elasticity, Pressure, Liquids at Rest & Molecular Properties of Matter",
              "Official WAEC WASSCE Physics Syllabus — Section I (Hydrostatics, Elasticity, Surface Tension & Viscosity) & Paper 3 Practical Guidelines",
              "Standard SS1–SS3 Physics reference scope (New School Physics / Senior Secondary Physics); all quiz items are original exam-style practice questions.",
            ),
          qualityStatus = "Verified (MeritPrep 2.0)",
        ),
      prerequisites =
        listOf(
          "Metric area/volume unit conversions (cm² → m², cm³ → m³) from Topic 1",
          "Newton's Laws, balanced forces & solid friction from Topic 4",
          "Mechanical work, elastic energy (½ke²) & hydraulic press VR = (D/d)² from Topic 5",
        ),
      dependencySummary =
        "Hydrostatic pressure and mercury barometer columns underpin Boyle's/Gas Laws and boiling-point pressure shifts in Thermal Physics (Topics 8–9), while elastic restoring force and intermolecular cohesion govern mechanical wave speed in Topic 10.",
      learningOutcomes =
        listOf(
          "Calculate solid pressure extremes, hydrostatic gauge/absolute pressure (P = hρg), and Torricellian barometer column heights.",
          "Solve Pascal hydraulic lift problems, U-tube immiscible liquid densities, and open-tube manometer gas pressures.",
          "Determine densities and relative densities of solids, liquids, and mixtures using Archimedes' weight-loss relations and RD bottles.",
          "Predict floating vs sinking, submerged/exposed volume fractions, Plimsoll line shifts, and hydrometer/balloon buoyancy.",
          "Apply Hooke's law, series/parallel spring combinations, elastic energy (½Fe = ½ke²), stress, strain, and Young's modulus.",
          "Explain cohesion vs adhesion, wetting, concave/convex menisci, capillarity, and factors changing surface tension.",
          "Contrast viscosity in liquids vs gases, analyze terminal velocity (W = U + F_v), and execute Paper 3 Hooke's law experiments.",
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Pressure (P)",
            definition = "The normal (perpendicular) force acting per unit cross-sectional area: P = F / A. SI unit: Pascal (1 Pa = 1 N/m²); scalar quantity.",
            simpleMeaning = "How concentrated a push is — sharp knives squeeze the same force onto a tiny edge.",
            examUsage = "For maximum solid pressure divide weight by SMALLEST face area; for minimum divide by LARGEST face!",
          ),
          VocabularyEntry(
            term = "Pascal's Principle",
            definition = "Pressure applied to any point of a completely enclosed, incompressible fluid is transmitted equally and undiminished to every part of the fluid and the walls of its container.",
            simpleMeaning = "Squeeze hydraulic oil anywhere and the exact same N/m² arrives everywhere else.",
            examUsage = "Basis of hydraulic brakes, car lifts, and presses: F₁ / A₁ = F₂ / A₂.",
          ),
          VocabularyEntry(
            term = "Upthrust (Buoyant Force, U)",
            definition = "The net upward force exerted by a fluid on a body partially or wholly immersed in it, arising because fluid pressure increases with depth (P_bottom > P_top).",
            simpleMeaning = "The upward 'lift' water gives you in a swimming pool.",
            examUsage = "Always equals the weight of fluid displaced: U = V_sub ρ_fluid g = W_air − W_fluid.",
          ),
          VocabularyEntry(
            term = "Relative Density (RD)",
            definition = "The ratio of the density (or mass/weight of a fixed volume) of a substance to the density (or mass/weight of an equal volume) of pure water at 4°C.",
            simpleMeaning = "How many times heavier a substance is compared to the same volume of water.",
            examUsage = "Pure DIMENSIONLESS number (NO units!). Multiply RD by 1,000 to get kg/m³ (or by 1 for g/cm³).",
          ),
          VocabularyEntry(
            term = "Young's Modulus (Y)",
            definition = "The ratio of tensile stress (F/A) to tensile strain (e/L) within the elastic proportionality region of a material: Y = (F L) / (A e). SI unit: Pa (N/m²).",
            simpleMeaning = "Intrinsic stiffness of a material itself (steel has much higher Y than copper or rubber).",
            examUsage = "Independent of wire length or thickness — depends ONLY on material (and temperature)!",
          ),
          VocabularyEntry(
            term = "Surface Tension (γ)",
            definition = "The force acting along the surface of a liquid per unit length perpendicular to an imaginary line drawn on the surface (γ = F / l, N/m), making the surface behave like a stretched elastic skin.",
            simpleMeaning = "Inward molecular pull that curls water drops into round beads and holds pond skaters up.",
            examUsage = "Reduced by adding soap/detergent, alcohol, camphor, OR raising temperature!",
          ),
          VocabularyEntry(
            term = "Capillarity",
            definition = "The spontaneous rise or fall (depression) of a liquid inside a very narrow-bore tube due to the interplay of adhesion, cohesion, and surface tension.",
            simpleMeaning = "How water climbs up blotting paper, kerosene wicks, and plant root soil pores.",
            examUsage = "Height h ∝ 1 / r (narrower tube → higher rise for water, deeper drop for mercury!).",
          ),
          VocabularyEntry(
            term = "Terminal Velocity (v_t)",
            definition = "The constant maximum downward velocity reached by a body falling through a viscous fluid when upward upthrust plus viscous drag exactly balances downward weight: W = U + F_v.",
            simpleMeaning = "Steady cruising fall speed once drag stops a falling ball or raindrop from accelerating further.",
            examUsage = "At terminal velocity, NET FORCE = 0 and ACCELERATION = 0 (not velocity = 0!).",
          ),
        ),
      concepts = conceptBlocks,
      workedExamples = PhysicsTopic07FluidsElasticityPractice.workedExamples,
      guidedPractice = PhysicsTopic07FluidsElasticityPractice.guidedPractice,
      scenarios = PhysicsTopic07FluidsElasticityPractice.scenarios,
      misconceptions = PhysicsTopic07FluidsElasticityPractice.misconceptions,
      labType = PracticalLabType.SHM_FLUIDS_LAB,
      labBrief =
        "Investigate 3 fluid & elasticity benches: (1) Archimedes Buoyancy Tank (spring-balance air vs submerged readings & floating waterline), (2) U-Tube Immiscible Liquids & Hydraulic Press, and (3) Hooke's Law Series/Parallel Springs with live F–e energy area.",
      masteryProject = PhysicsTopic07FluidsElasticityPractice.masteryProject,
      cheatSheet = PhysicsTopic07FluidsElasticityPractice.cheatSheet,
      exercises = PhysicsTopic07FluidsElasticityPractice.exercises,
    )
  }

  private val conceptBlocks: List<ConceptBlock> =
    listOf(
      // ── 1. SOLID, HYDROSTATIC & ATMOSPHERIC PRESSURE ─────────────────────────
      ConceptBlock(
        heading = "Solid, Hydrostatic & Atmospheric Pressure (Barometers)",
        explanation =
          "**Pressure** measures how concentrated a perpendicular (normal) force is over an area: **P = F / A** (SI unit: **Pascal, 1 Pa = 1 N/m²**; also `1 kPa = 10³ Pa`, `1 bar = 10⁵ Pa`). Although force is a vector, **pressure is a SCALAR quantity** acting equally in all directions at a point inside a fluid.\n\n" +
            "**1. Solid Pressure (Maximum vs Minimum):** A rectangular brick of weight W and sides a < b < c exerts:\n" +
            "• **Maximum pressure** when resting on its **SMALLEST face** (`A_min = a × b`). *Applications:* sharp knives, nails, syringe needles, thumbtacks.\n" +
            "• **Minimum pressure** when resting on its **LARGEST face** (`A_max = b × c`). *Applications:* broad tractor tyres, caterpillar tank tracks, wide house foundations, camel feet.\n\n" +
            "**2. Hydrostatic Pressure in a Liquid at Rest:** Consider a vertical liquid column of depth **h**, cross-section **A**, and density **ρ**. Its weight is `W = mg = (ρAh)g`, so:\n" +
            "• **P = W / A = h ρ g** (gauge pressure — notice cross-sectional area **A cancels out**!).\n" +
            "• **5 Golden Rules of Liquid Pressure:** (i) Increases linearly with depth h (dam walls are built **thickest at the base**!); (ii) Directly proportional to liquid density ρ; (iii) Equal at all points on the **same horizontal level** inside the same continuous liquid; (iv) Acts **perpendicularly** to every container wall; (v) **Independent of vessel shape or total liquid volume** (*Hydrostatic Paradox*!).\n" +
            "• **Total (Absolute) Pressure underwater:** **P_abs = P_atm + h ρ g** (always read carefully whether the question asks for *water/gauge pressure only* or *total pressure*!).\n\n" +
            "**3. Atmospheric Pressure & Barometers:** Standard atmospheric pressure at sea level supports a **760 mm (0.76 m) vertical mercury column**: `P_atm = 0.76 × 13,600 × 9.81 ≈ 1.013 × 10⁵ Pa` (`≈ 10⁵ Pa`).\n" +
            "• In **Torricelli's Simple Mercury Barometer**, the empty space above the mercury is the **Torricellian vacuum** (tilting the tube changes slanted length, NOT the **vertical height 760 mm**!). If air leaks inside, trapped air pushes the mercury **DOWN** (`h < 760 mm`).\n" +
            "• *Why Mercury beats Water:* Mercury is 13.6× denser (`0.76 m` tube vs an impractical **`10.3 m` water tube**!), opaque/shiny (easy to read), non-wetting (doesn't cling to glass), and has negligible vapour pressure.\n" +
            "• **Aneroid Barometer** uses an evacuated corrugated metal capsule (no liquid — portable!) and doubles as an aircraft **altimeter** because atmospheric pressure drops with altitude.",
        keyFormula = "P = \\frac{F}{A} \\; (\\text{Pa}) \\quad | \\quad P_{\\text{gauge}} = h\\rho g \\quad | \\quad P_{\\text{abs}} = P_{\\text{atm}} + h\\rho g",
        keyDistinctions =
          listOf(
            "Area conversion trap: 1 cm² = 10⁻⁴ m² (NOT 10⁻²!), and 1 mm² = 10⁻⁶ m² (NOT 10⁻³!). Always divide cm² by 10,000!",
            "Tilting a barometer tube leaves the VERTICAL height h = 760 mm unchanged (as long as top stays above 760 mm); raising it up a mountain DECREASES h because air pressure drops!",
            "Gauge pressure = hρg (excess above atmosphere); Absolute (total) pressure = P_atm + hρg.",
            "Dam wall thickness increases toward the bottom solely because P = hρg rises with vertical depth h — NOT because of the reservoir's surface area or length!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Find P_max and P_min of a rectangular block of given mass and cm dimensions (convert cm → m first!).",
            "WAEC Objective: Why three oddly shaped vessels filled to identical vertical height h have identical base pressure (Hydrostatic Paradox).",
            "WAEC Theory: List 3 advantages of mercury over water as a barometric liquid; compute minimum water barometer height (~10.3 m).",
            "JAMB Objective: What happens to vertical height h when a mercury barometer tube is (a) tilted, (b) replaced by a wider tube, or (c) leaks a bubble of air.",
          ),
        examTip =
          "Tilting or widening a mercury barometer NEVER changes vertical height h (still 760 mmHg). Only altitude/weather changes or leaked air in the vacuum can alter h!",
        recap =
          "P = F/A (max on smallest face). Liquid P = hρg depends only on vertical depth h, density ρ, and g — never container shape. Sea-level P_atm = 760 mmHg ≈ 1.01 × 10⁵ Pa.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A solid concrete block weighing 120 N measures 0.50 m × 0.40 m × 0.20 m. What is the MAXIMUM pressure it can exert on a flat floor?",
              options = listOf("600 Pa", "1,200 Pa", "1,500 Pa", "3,000 Pa"),
              correctIndex = 2,
              hint = "Maximum pressure occurs when the block rests on its SMALLEST face area: A_min = 0.40 × 0.20 m².",
              explanation = "Smallest face area A_min = 0.40 × 0.20 = 0.08 m². Maximum pressure P_max = F / A_min = 120 / 0.08 = 1,500 Pa.",
              optionExplanations =
                listOf(
                  "600 Pa (= 120 / 0.20) is the MINIMUM pressure (resting on the LARGEST face 0.50 × 0.40 = 0.20 m²!).",
                  "1,200 Pa (= 120 / 0.10) uses the middle face 0.50 × 0.20 = 0.10 m².",
                  "Correct: resting on the smallest face (0.40 × 0.20 = 0.08 m²) gives P_max = 120 / 0.08 = 1,500 Pa.",
                  "3,000 Pa divides by 0.04 m² instead of 0.08 m².",
                ),
            ),
            MicroDrill(
              prompt = "If a simple mercury barometer tube standing vertically at sea level (reading 760 mm) is tilted slightly at 30° to the vertical without letting air enter, the VERTICAL height of the mercury column above the trough:",
              options =
                listOf(
                  "Increases above 760 mm",
                  "Decreases to 760 cos 30° mm",
                  "Remains exactly 760 mm",
                  "Drops immediately to zero",
                ),
              correctIndex = 2,
              hint = "Hydrostatic pressure P = hρg depends on the VERTICAL height h, not the slanted tube length l!",
              explanation = "Slanted length l increases (l = 760 / cos 30°), so the mercury rises farther along the glass, keeping its VERTICAL height h = l cos 30° strictly equal to 760 mm!",
              optionExplanations =
                listOf(
                  "The SLANTED length along the tube increases, NOT the vertical height!",
                  "760 cos 30° wrongly keeps slanted length constant instead of vertical pressure balance.",
                  "Correct: because P_atm = hρg is unchanged, vertical height h stays 760 mm.",
                  "The column only drops if the top glass breaks open to atmosphere.",
                ),
            ),
          ),
      ),

      // ── 2. PASCAL'S PRINCIPLE, U-TUBES, MANOMETERS & SIPHONS ─────────────────
      ConceptBlock(
        heading = "Pascal's Principle, U-Tubes, Manometers & Siphons",
        explanation =
          "**1. Pascal's Principle (Transmission of Fluid Pressure):** Because liquids are virtually **incompressible**, pressure applied to any point of a closed liquid is transmitted **equally in all directions** throughout the fluid:\n" +
            "• **P₁ = P₂ ⇒ F₁ / A₁ = F₂ / A₂ ⇒ F₂ = F₁ (A₂ / A₁) = F₁ (R / r)² = F₁ (D / d)²**\n" +
            "• *Energy Check:* Liquids conserve volume (`A₁ d₁ = A₂ d₂`), so pressing the small piston down a large distance d₁ lifts the wide piston a tiny distance d₂ — force multiplies, **work never does** (`F₁ d₁ = F₂ d₂` ideally)!\n" +
            "• *Why remove air bubbles from car brake fluid ('bleeding brakes')?* Air is **compressible** — trapped air bubbles absorb pedal motion giving 'spongy' failed brakes!\n\n" +
            "**2. Open-Tube U-Tube Manometer (Measuring Gas Pressure):** One arm connects to a gas cylinder, the other opens to atmosphere (`P_atm`):\n" +
            "• If the liquid stands **higher by h on the OPEN side**: `P_gas = P_atm + h ρ g` (or `H + h` in cmHg!).\n" +
            "• If the liquid stands **higher by h on the GAS side**: `P_gas = P_atm − h ρ g` (gas pressure is *below* atmosphere!).\n\n" +
            "**3. Measuring Liquid Density — U-Tube & Hare's Apparatus:**\n" +
            "• **Immiscible liquids (e.g. oil & water) in a U-Tube:** Draw the horizontal line through the **interface (boundary)** separating the two liquids. Pressures at the same level in the lower liquid are equal:\n" +
            "  **h₁ ρ₁ g = h₂ ρ₂ g ⇒ h₁ ρ₁ = h₂ ρ₂ ⇒ ρ₁ / ρ₂ = h₂ / h₁** (denser liquid always has the **SHORTER** column!).\n" +
            "• **Miscible liquids (e.g. methylated spirit & water) — Hare's Apparatus:** Two inverted glass tubes dip into separate beakers and meet at a common suction T-piece above. Atmospheric pressure pushes both up to heights h₁, h₂ against the same reduced internal pressure `P`: `P_atm − P = h₁ρ₁g = h₂ρ₂g` ⇒ **ρ₁ / ρ₂ = h₂ / h₁** (exact same ratio, zero mixing!).\n\n" +
            "**4. Siphon, Syringe & Lift Pump:**\n" +
            "• A **siphon** transfers liquid from a higher tank to a lower one over a rim using **atmospheric pressure + hydrostatic pressure difference** (`ΔP = Δh ρ g`). **3 mandatory conditions:** (i) Tube starts completely **filled** with liquid; (ii) Exit mouth MUST be **lower** than the upper reservoir's surface; (iii) Peak crest height above the upper surface MUST be **less than the barometric limit** (`< 10.3 m` for water, `< 0.76 m` for mercury!). **Fails completely in a vacuum!**\n" +
            "• A **common lift pump** likewise relies on atmospheric pressure and cannot raise water above **~10 m** (practical limit ~9 m due to valve leakage/vapour pressure).",
        keyFormula = "\\frac{F_1}{A_1} = \\frac{F_2}{A_2} \\quad | \\quad h_1 \\rho_1 = h_2 \\rho_2 \\quad | \\quad P_{\\text{gas}} = P_{\\text{atm}} \\pm h\\rho g",
        keyDistinctions =
          listOf(
            "U-tube is for IMMISCIBLE liquids (oil + water); Hare's apparatus is for MISCIBLE liquids (alcohol + water) that would dissolve into each other inside a U-tube!",
            "In a U-tube, ALWAYS measure heights h₁ and h₂ from the COMMON INTERFACE (lower boundary), NEVER from the curved bottom of the glass tube!",
            "Notice denser liquid = SHORTER height (ρ ∝ 1/h): water (1,000) stands lower than oil (800) above their boundary.",
            "Siphons stop the instant the two liquid surfaces reach the SAME horizontal level (Δh = 0), OR if placed in a vacuum (P_atm = 0)!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Hydraulic press given piston DIAMETERS (square the ratio D²/d²!) rather than areas.",
            "WAEC Objective: Read gas supply pressure in cmHg or Pa from an open-tube mercury manometer.",
            "JAMB Objective: Compute oil density from two column heights in a U-tube or Hare's apparatus (h₁ρ₁ = h₂ρ₂).",
            "WAEC Theory: Explain why a siphon refuses to work in a vacuum or when exit spout rises above source water level.",
          ),
        examTip =
          "Quick sanity check for U-tube / Hare's problems: lighter oil ALWAYS has the TALLER column! If your answer makes oil denser than water when oil stands taller, flip your fraction!",
        recap =
          "Pascal transmits pressure equally: F₂/F₁ = (D/d)². U-tube (immiscible) & Hare's (miscible) obey h₁ρ₁ = h₂ρ₂. Siphons need P_atm, a full tube, and exit below source level.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "Water (density 1,000 kg/m³) and an unknown immiscible oil are poured into a U-tube. Above the common interface, the water column is 12 cm high while the oil column is 15 cm high. What is the density of the oil?",
              options = listOf("600 kg/m³", "800 kg/m³", "1,250 kg/m³", "1,500 kg/m³"),
              correctIndex = 1,
              hint = "Equate pressure at the common interface: h_oil ρ_oil = h_water ρ_water.",
              explanation = "ρ_oil = (h_water / h_oil) × ρ_water = (12 / 15) × 1,000 = 0.80 × 1,000 = 800 kg/m³.",
              optionExplanations =
                listOf(
                  "600 kg/m³ miscalculates the ratio 12/15.",
                  "Correct: taller oil column (15 cm vs 12 cm) means LESS dense oil: (12/15) × 1,000 = 800 kg/m³.",
                  "1,250 kg/m³ flips the fraction to (15/12) × 1,000 — oil taller than water cannot be denser than water!",
                  "1,500 kg/m³ multiplies 15 × 100 erroneously.",
                ),
            ),
            MicroDrill(
              prompt = "An open-tube mercury manometer is connected to a laboratory gas tap when atmospheric pressure is 76 cmHg. The mercury surface in the OPEN arm stands 14 cm HIGHER than in the arm attached to the gas tap. What is the absolute pressure of the gas?",
              options = listOf("14 cmHg", "62 cmHg", "76 cmHg", "90 cmHg"),
              correctIndex = 3,
              hint = "The gas pushes mercury DOWN its own side and UP the open side — so is P_gas greater or less than P_atm?",
              explanation = "Since the open arm is higher by 14 cm, the gas pressure exceeds atmospheric pressure: P_gas = P_atm + h = 76 + 14 = 90 cmHg.",
              optionExplanations =
                listOf(
                  "14 cmHg is only the GAUGE (excess) pressure above atmosphere, not absolute pressure.",
                  "62 cmHg (= 76 − 14) applies when mercury is 14 cm higher on the GAS side (partial vacuum).",
                  "76 cmHg would require both arms to sit at identical height.",
                  "Correct: P_gas = 76 + 14 = 90 cmHg.",
                ),
            ),
          ),
      ),

      // ── 3. DENSITY, RELATIVE DENSITY & ARCHIMEDES' PRINCIPLE ─────────────────
      ConceptBlock(
        heading = "Density, Relative Density & Archimedes' Principle (Upthrust)",
        explanation =
          "**1. Density & Mixtures:** Density is mass per unit volume: **ρ = m / V** (SI: `kg/m³`). Crucial conversion: **`1 g/cm³ = 1,000 kg/m³`** (pure water at 4°C = `1.0 g/cm³ = 1,000 kg/m³`; mercury = `13.6 g/cm³ = 13,600 kg/m³`).\n" +
            "• **Density of a Mixture / Alloy:** Always divide **TOTAL mass** by **TOTAL volume**: **ρ_mix = (m₁ + m₂) / (V₁ + V₂)**! Never take the simple average `½(ρ₁ + ρ₂)` unless equal *volumes* are mixed!\n" +
            "• **Relative Density (RD / Specific Gravity):** `RD = ρ_substance / ρ_water` — **NO UNITS!** Using a **Relative Density (Density) Bottle**: if empty bottle = `m₁`, bottle + liquid = `m₂`, bottle + water = `m₃`, then **RD_liquid = (m₂ − m₁) / (m₃ − m₁)**.\n\n" +
            "**2. Physical Origin of Upthrust:** Submerge a block of height `L` and cross-section `A` vertically inside a liquid of density `ρ_f`. Bottom depth `h₂ = h₁ + L` experiences **greater fluid pressure** than the top face `h₁`:\n" +
            "• Net upward force **U = (P₂ − P₁) A = (h₂ − h₁) ρ_f g A = (L A) ρ_f g = V_sub ρ_f g**!\n" +
            "• Since `V_sub ρ_f` is the **mass of displaced fluid**, **`U = weight of fluid displaced`!**\n\n" +
            "**3. Archimedes' Principle (Formal WAEC Statement):** *When a body is wholly or partially immersed in a fluid (liquid or gas), it experiences an upward force (upthrust) equal to the weight of the fluid it displaces.*\n" +
            "• **Apparent Loss in Weight:** `U = W_air − W_fluid` (so apparent weight read on a spring balance = `W_air − U`).\n" +
            "• **Three Essential Relative Density Formulas (Wholly Immersed Solid):**\n" +
            "  1. **RD of heavy solid:** `RD_solid = W_air / (W_air − W_water) = W_air / U_water`\n" +
            "  2. **RD of unknown liquid:** `RD_liquid = (W_air − W_liquid) / (W_air − W_water) = U_liquid / U_water`\n" +
            "  3. **Insoluble LIGHT solid (e.g. cork, floats on water):** Tie a heavy metal **sinker** below it! `U_cork = (W_cork in air + W_sinker in water) − W_both in water`, then `RD_cork = W_cork / U_cork`.",
        keyFormula = "U = V_{\\text{sub}}\\rho_f g = W_{\\text{air}} - W_f \\quad | \\quad \\text{RD}_{\\text{solid}} = \\frac{W_{\\text{air}}}{W_{\\text{air}} - W_w} \\quad | \\quad \\text{RD}_{\\text{liq}} = \\frac{W_{\\text{air}} - W_{\\text{liq}}}{W_{\\text{air}} - W_w}",
        keyDistinctions =
          listOf(
            "Upthrust on a FULLY submerged rigid block is INDEPENDENT of depth! Going deeper raises BOTH P_top and P_bottom by the exact same amount, leaving ΔP = Lρg unchanged!",
            "Upthrust depends on DISPLACED VOLUME V_sub and FLUID density ρ_f — NOT on the solid's weight or density! Identical-volume steel and aluminium blocks submerged in water feel the EXACT SAME upthrust!",
            "If you dip a heavy weight hanging on a spring balance into a beaker sitting on a scale pan: spring balance reading DROPS by U, while pan scale reading RISES by +U (Newton's 3rd Law!).",
            "Granular solid RD bottle formula (mass of sand added = m₂ − m₁, topped with water = m₃, full water = m₄): RD = (m₂ − m₁) / [(m₄ − m₁) − (m₃ − m₂)].",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Compare upthrust on two equal-volume spheres of different materials (e.g. lead vs aluminium) fully immersed in water (IDENTICAL upthrust!).",
            "WAEC Objective: Given W_air, W_water, and W_oil, compute (a) object volume V = U_w / (ρ_w g), (b) RD of solid, and (c) RD of oil.",
            "JAMB Objective: Alloy/mixture density combining two masses with different densities (find V₁ = m₁/ρ₁ and V₂ = m₂/ρ₂ first!).",
            "WAEC Paper 3: Eureka (overflow/displacement) can experiment verifying U = weight of displaced water collected.",
          ),
        examTip =
          "Always watch that 'equal-mass vs equal-volume' mixture trap and that 'deeper fully submerged block' trap — once completely underwater, upthrust stops growing with depth!",
        recap =
          "Upthrust U = V_sub ρ_f g = W_air − W_fluid (constant once fully submerged!). RD_solid = W_air / U_water; RD_liquid = U_liquid / U_water (both dimensionless!).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A solid metal cylinder weighs 30 N in air and 24 N when completely submerged in pure water (ρ = 1,000 kg/m³, g = 10 m/s²). What is its Relative Density and its volume?",
              options =
                listOf(
                  "RD = 4.0, V = 600 cm³",
                  "RD = 5.0, V = 600 cm³",
                  "RD = 5.0, V = 2,400 cm³",
                  "RD = 1.25, V = 300 cm³",
                ),
              correctIndex = 1,
              hint = "First find upthrust U = 30 − 24 = 6 N. Then RD = W_air / U and V = U / (ρ_w g).",
              explanation = "U = 30 − 24 = 6.0 N. RD = 30 / 6.0 = 5.0. Volume V = U / (ρ_w g) = 6.0 / (1,000 × 10) = 6.0 × 10⁻⁴ m³ = 600 cm³.",
              optionExplanations =
                listOf(
                  "RD = 4.0 divides W_water (24) by U (6) instead of W_air (30) by U!",
                  "Correct: U = 6 N ⇒ RD = 30 / 6 = 5.0 and V = 6 / 10,000 m³ = 600 cm³.",
                  "2,400 cm³ uses apparent weight 24 N instead of upthrust 6 N for volume!",
                  "1.25 divides 30 / 24 directly without subtracting to get upthrust!",
                ),
            ),
            MicroDrill(
              prompt = "Two solid spheres of EQUAL VOLUME — one made of lead (11,300 kg/m³) and one made of aluminium (2,700 kg/m³) — are both completely submerged in a tank of water. Compare the upthrust acting on them:",
              options =
                listOf(
                  "Lead feels over 4 times more upthrust because it is denser",
                  "Aluminium feels greater upthrust because it is lighter",
                  "Both experience the EXACT SAME upthrust",
                  "Upthrust increases continuously as each sinks deeper",
                ),
              correctIndex = 2,
              hint = "Look at U = V_sub × ρ_fluid × g. Does solid density appear anywhere?",
              explanation = "Because both spheres have equal volume V and are completely submerged in the same water (ρ_f), they displace the exact same volume and weight of water — so upthrust is IDENTICAL on both!",
              optionExplanations =
                listOf(
                  "Lead has greater WEIGHT, not greater upthrust — solid density does not appear in U = Vρ_f g!",
                  "Aluminium sinks more slowly only because its weight is smaller, not because upthrust is larger.",
                  "Correct: identical displaced volume of identical liquid ⇒ identical upthrust!",
                  "Once fully submerged in an incompressible liquid, upthrust stays constant at all depths.",
                ),
            ),
          ),
      ),

      // ── 4. LAW OF FLOTATION, SHIPS, HYDROMETERS & BALLOONS ───────────────────
      ConceptBlock(
        heading = "Law of Flotation, Ships, Submarines, Hydrometers & Balloons",
        explanation =
          "**1. Three Buoyancy Outcomes (Compare Average Density `ρ_obj` vs Fluid `ρ_f`):**\n" +
            "• **`ρ_obj > ρ_f` (`W > U_max`):** Body **SINKS** to the bottom (`a = (W − U)/m`).\n" +
            "• **`ρ_obj = ρ_f` (`W = U_max`):** **Neutral buoyancy** — floats completely submerged anywhere inside the fluid (e.g. hovering submarine or fish adjusting its swim bladder!).\n" +
            "• **`ρ_obj < ρ_f`:** Body rises and **FLOATS partially submerged** until `U = W`.\n\n" +
            "**2. Principle (Law) of Flotation:** *A floating body displaces its OWN ENTIRE WEIGHT of the fluid in which it floats:*\n" +
            "• **`W_object = U = W_displaced fluid`** ⇒ **`ρ_obj V_total g = ρ_f V_sub g`**\n" +
            "• **Fraction submerged:** **`V_sub / V_total = ρ_obj / ρ_f`** (also `= RD_obj / RD_f`!)\n" +
            "• **Fraction ABOVE surface (exposed):** **`V_above / V_total = 1 − (ρ_obj / ρ_f)`**\n" +
            "• *Maximum cargo a raft/log can carry before sinking:* Add cargo weight `W_extra = U_max − W_raft = (ρ_f − ρ_raft) V_total g`!\n\n" +
            "**3. Four Classic Applications Tested in JAMB & WAEC:**\n" +
            "• **Steel Ships & Plimsoll Lines:** Solid steel (`7,800 kg/m³`) sinks, yet a ship's huge hollow air-filled hull makes its **average density `< 1,000 kg/m³`**. Sailing from a **freshwater river** (`1,000`) into **salty sea water** (`1,030`) keeps the ship's weight identical, so it needs *less* displaced volume and **RISES HIGHER** in the sea! **Plimsoll lines** painted on the hull mark safe maximum loading drafts for tropical/winter/fresh/salt waters.\n" +
            "• **Submarines:** Pump water *into* **ballast tanks** to raise average density (`> ρ_sea`) and dive; blow water *out* with compressed air to lower average density and surface.\n" +
            "• **Practical Hydrometer** (measures liquid RD directly — e.g. car battery acid or milk lactometer):\n" +
            "  1. **Weighted bulb (lead shot/mercury)** at the bottom → keeps it floating **upright** (low C.G.!).\n" +
            "  2. **Wide hollow glass bulb** → provides large **buoyancy** (upthrust).\n" +
            "  3. **Narrow graduated stem** → boosts **sensitivity** (tiny density change makes stem dip visibly far!).\n" +
            "  4. **Inverted, non-uniform scale:** **HIGHEST density marks sit at the BOTTOM** of the stem (in denser liquid it floats higher!).\n" +
            "• **Hot-Air / Hydrogen / Helium Balloons:** Displace cooler, denser outside air (`ρ_air > ρ_gas`). **Net upward lift = `U − W_total = (ρ_air − ρ_gas) V g − W_envelope_cargo`**.",
        keyFormula = "\\frac{V_{\\text{sub}}}{V_{\\text{total}}} = \\frac{\\rho_{\\text{obj}}}{\\rho_{\\text{fluid}}} \\quad | \\quad F_{\\text{lift}} = (\\rho_{\\text{air}} - \\rho_{\\text{gas}})Vg - W_{\\text{payload}}",
        keyDistinctions =
          listOf(
            "Floating ice cube melting in a glass of PURE water: the water level stays EXACTLY THE SAME! (Ice displaces a weight of water equal to its own weight, so its meltwater fills the exact submerged cavity!)",
            "Same ship moving from river (fresh water) → ocean (salt water): UPTHRUST STAYS EQUAL to the ship's weight — only the SUBMERGED VOLUME decreases so the ship rides higher!",
            "Hydrometer scale reads UPWARD from HIGH density (bottom) to LOW density (top) — the exact opposite of a thermometer!",
            "A balloon stops rising at high altitude because surrounding air density ρ_air drops until U = W_total.",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given ρ_block and ρ_liquid, ask for fraction ABOVE surface (read carefully: 1 − ρ_s/ρ_f, NOT ρ_s/ρ_f!).",
            "WAEC Objective: Match each part of a hydrometer (lead shot, wide bulb, narrow stem) to its exact physical purpose.",
            "JAMB Objective: Calculate extra cargo mass a floating wooden block can carry before its top edge is flush with water.",
            "WAEC Theory: Explain why a solid iron nail sinks while a massive steel ocean tanker floats.",
          ),
        examTip =
          "Always underline whether a flotation question asks for fraction **SUBMERGED** (`ρ_s/ρ_f`) or fraction **ABOVE** (`1 − ρ_s/ρ_f`) — examiners love offering BOTH numbers in options A and C!",
        recap =
          "Floating: W = U, so fraction submerged = ρ_s / ρ_f. Ships ride higher in salt water (same upthrust = weight!). Hydrometers have narrow stems (sensitivity) and inverted scales (high RD at bottom).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A rectangular wooden block of density 650 kg/m³ floats freely in freshwater of density 1,000 kg/m³. What percentage of the block's volume remains ABOVE the water surface?",
              options = listOf("35%", "50%", "65%", "85%"),
              correctIndex = 0,
              hint = "First find fraction SUBMERGED = 650 / 1,000 = 0.65, then subtract from 1.00!",
              explanation = "Fraction submerged = 650 / 1,000 = 65%. Therefore percentage exposed ABOVE the surface = 100% − 65% = 35%.",
              optionExplanations =
                listOf(
                  "Correct: 65% sits underwater, leaving 100% − 65% = 35% exposed above the surface.",
                  "50% would require wood density of 500 kg/m³.",
                  "65% is the fraction SUBMERGED underwater — classic 'above vs below' trap!",
                  "85% has no basis in 650/1,000.",
                ),
            ),
            MicroDrill(
              prompt = "Why is the graduated glass stem of a practical hydrometer intentionally made very NARROW?",
              options =
                listOf(
                  "To lower the centre of gravity so the instrument floats upright",
                  "To increase sensitivity so small liquid density changes produce large reading shifts",
                  "To maximize the total upthrust force on the hydrometer",
                  "To make the glass scale read linearly from low density at the bottom",
                ),
              correctIndex = 1,
              hint = "A tiny change in displaced volume ΔV = A × Δh gives a BIG Δh when cross-section A is tiny!",
              explanation = "Because ΔV = A Δh, making stem area A very narrow produces a large, easily readable vertical shift Δh for small differences in liquid density — maximizing sensitivity!",
              optionExplanations =
                listOf(
                  "Lowering C.G. for upright floating is the job of the heavy LEAD SHOT at the bottom, not the stem!",
                  "Correct: narrow stem area A magnifies Δh = ΔV / A, giving high sensitivity.",
                  "Large buoyancy/upthrust is provided by the WIDE hollow lower bulb.",
                  "Hydrometer scales are non-uniform and have HIGH density at the bottom (inverted!).",
                ),
            ),
          ),
      ),

      // ── 5. ELASTICITY, HOOKE'S LAW, STRESS–STRAIN & YOUNG'S MODULUS ──────────
      ConceptBlock(
        heading = "Elasticity, Hooke's Law, Stress–Strain & Young's Modulus",
        explanation =
          "**Elasticity** is the property of a material that enables it to regain its original size and shape once the deforming force is removed.\n\n" +
            "**1. Hooke's Law:** *Provided the elastic limit (limit of proportionality) is not exceeded, the extension e produced in an elastic wire or spring is directly proportional to the applied tensile force (load) F:*\n" +
            "• **F = k e** where **k** is the **force (spring) constant** (`N/m`, equal to the **slope** of `F vs e`!). *Watch:* `e = l_new − l_0` (ALWAYS subtract original unstretched length `l_0`!).\n" +
            "• **Work Done / Elastic Potential Energy Stored** (= triangular **area under F–e graph**):\n" +
            "  **E = ½ F e = ½ k e² = F² / (2k)** (Joules, with `e` in **metres**!).\n\n" +
            "**2. Springs in Series vs Parallel** *(mirror image of resistors — same rule as capacitors!)*:\n" +
            "• **Parallel** (side-by-side sharing load F, same extension e): **k_p = k₁ + k₂** (STIFFER — stretches less!).\n" +
            "• **Series** (end-to-end, same force F through each, extensions add `e = e₁ + e₂`): **1 / k_s = 1 / k₁ + 1 / k₂** (`k_s = k₁k₂ / (k₁ + k₂)` — SOFTER — stretches more!). *Two identical springs k in series give `k/2`; in parallel give `2k`!*\n\n" +
            "**3. Load–Extension / Stress–Strain Graph (Ductile Metal Wire, e.g. Copper/Mild Steel):**\n" +
            "• **O → P (Limit of Proportionality):** Straight line — strictly obeys Hooke's Law.\n" +
            "• **E (Elastic Limit):** Maximum load beyond which wire will NOT return to `l_0` (stays permanently stretched!).\n" +
            "• **Y (Yield Point):** Sudden **large plastic extension** for tiny/zero extra force — internal crystal planes slip permanently!\n" +
            "• **U (Ultimate Tensile Strength / Max Load):** Peak stress the wire can endure before local necking starts.\n" +
            "• **B (Breaking / Fracture Point):** Wire snaps!\n" +
            "• *Material contrast:* **Brittle** (glass, cast iron) snaps right near E with no plastic stretch; **Rubber/elastomers** show nonlinear curved stretch and a **hysteresis loop** (heat lost each cycle).\n\n" +
            "**4. Tensile Stress, Strain & Young's Modulus (Y):**\n" +
            "• **Tensile Stress:** `σ = F / A` (`N/m²` or `Pa` — same unit as pressure!).\n" +
            "• **Tensile Strain:** `ε = e / L` (**NO units** — ratio of two lengths!).\n" +
            "• **Young's Modulus:** **Y = Stress / Strain = (F / A) / (e / L) = (F L) / (A e)** (`Pa`).\n" +
            "• **Elastic energy per unit volume (energy density):** `u = ½ × Stress × Strain` (`J/m³`).",
        keyFormula = "F = k e \\; | \\; E = \\frac{1}{2}Fe = \\frac{1}{2}ke^2 \\; | \\; Y = \\frac{F L}{A e} \\; | \\; k_p = k_1+k_2, \\; \\frac{1}{k_s} = \\frac{1}{k_1}+\\frac{1}{k_2}",
        keyDistinctions =
          listOf(
            "Spring constant k depends on geometry (cutting a uniform spring in HALF DOUBLES its stiffness to 2k!), whereas Young's modulus Y is an intrinsic constant of the MATERIAL alone!",
            "Total length l vs extension e: if 10 N stretches a spring to 14 cm and 20 N stretches it to 18 cm, ΔF = 10 N produces Δe = 4 cm ⇒ unstretched length l₀ = 10 cm (NOT 0!) and k = 10 / 0.04 = 250 N/m!",
            "Elastic hysteresis: a rubber band's unloading curve lies BELOW its loading curve — the enclosed loop area equals energy converted to HEAT inside the rubber!",
            "If you double a wire's radius r (A = πr² → 4A) at the same load and length, extension e drops to ONE-QUARTER (e/4)!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: Given two TOTAL lengths at two loads (l₁ at F₁, l₂ at F₂), find unstretched length l₀ or new length at F₃.",
            "WAEC Theory: Sketch a labelled force–extension graph for copper wire up to fracture and distinguish elastic vs plastic deformation.",
            "JAMB Objective: Compare effective stiffness or extension of identical springs joined in series vs parallel.",
            "WAEC Objective: Calculate Young's modulus Y given load (N), original length (m), cross-sectional area (mm² → ×10⁻⁶ m²!), and extension (mm → ×10⁻³ m!).",
          ),
        examTip =
          "For springs: remember **P = Plus** (`k_parallel = k₁ + k₂`). And NEVER forget `1 mm² = 10⁻⁶ m²` inside Young's modulus `Y = FL / (Ae)`!",
        recap =
          "Hooke: F = ke, E = ½Fe = ½ke². Parallel adds k; Series adds 1/k. Young's modulus Y = FL/(Ae) [Pa]; strain e/L is dimensionless. Yield point Y starts sudden plastic flow.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A light helical spring has a total length of 15.0 cm when supporting a 10 N load and 19.0 cm when supporting a 30 N load (within the elastic limit). What is the spring's unstretched (natural) length l₀?",
              options = listOf("10.0 cm", "11.0 cm", "13.0 cm", "14.0 cm"),
              correctIndex = 2,
              hint = "An extra load ΔF = 30 − 10 = 20 N produces extra extension Δe = 19.0 − 15.0 = 4.0 cm. How much does 10 N alone stretch it?",
              explanation = "ΔF = 20 N gives Δe = 4.0 cm ⇒ 10 N stretches the spring by 2.0 cm. Subtracting from total length at 10 N: l₀ = 15.0 − 2.0 = 13.0 cm! (Check at 30 N: 13.0 + 6.0 = 19.0 cm ✓.)",
              optionExplanations =
                listOf(
                  "10.0 cm assumes 10 N stretched the spring by 5.0 cm (which would make 30 N give 25.0 cm, not 19.0 cm!).",
                  "11.0 cm subtracts 4.0 cm (the extension for 20 N!) instead of 2.0 cm (the extension for 10 N!).",
                  "Correct: 20 N → 4.0 cm, so 10 N → 2.0 cm ⇒ l₀ = 15.0 − 2.0 = 13.0 cm.",
                  "14.0 cm subtracts only 1.0 cm erroneously.",
                ),
            ),
            MicroDrill(
              prompt = "A steel wire of length 2.0 m and cross-sectional area 1.0 × 10⁻⁶ m² carries a tensile load of 200 N. If Young's modulus of steel is 2.0 × 10¹¹ Pa, calculate the wire's extension e.",
              options = listOf("0.5 mm", "1.0 mm", "2.0 mm", "4.0 mm"),
              correctIndex = 2,
              hint = "Rearrange Y = FL / (Ae) to get e = FL / (AY), then convert metres to millimetres (×1,000).",
              explanation = "e = (200 × 2.0) / (1.0 × 10⁻⁶ × 2.0 × 10¹¹) = 400 / (2.0 × 10⁵) = 2.0 × 10⁻³ m = 2.0 mm.",
              optionExplanations =
                listOf(
                  "0.5 mm divides incorrectly by 4.",
                  "1.0 mm drops the factor L = 2.0 m from the numerator!",
                  "Correct: e = 400 / 200,000 = 0.002 m = 2.0 mm.",
                  "4.0 mm doubles the correct extension erroneously.",
                ),
            ),
          ),
      ),

      // ── 6. COHESION, ADHESION, SURFACE TENSION & CAPILLARITY ─────────────────
      ConceptBlock(
        heading = "Cohesion, Adhesion, Surface Tension & Capillarity",
        explanation =
          "**1. Intermolecular Forces:**\n" +
            "• **Cohesion (Cohesive force):** Attractive force between molecules of the **SAME** substance (e.g. water–water, mercury–mercury).\n" +
            "• **Adhesion (Adhesive force):** Attractive force between molecules of **DIFFERENT** substances (e.g. water–glass, ink–paper, glue–wood).\n\n" +
            "**2. Molecular Origin of Surface Tension (`γ = F / l`, SI: `N/m`):**\n" +
            "• A molecule deep inside a liquid is pulled **equally in all directions** by neighbours → **net force = 0**.\n" +
            "• A molecule right on the **free surface** has neighbours below and sideways, but almost none above → experiences a **net INWARD pull**! Thus the surface spontaneously shrinks to the **minimum possible area** (which is why tiny falling raindrops and dew form **spheres**!).\n" +
            "• *Everyday observations:* Pond skaters (water striders) walking on water, a dry greased steel needle floating gently on water, waterproof canvas tents/umbrellas resisting drizzle until you touch the inside (breaking surface tension!), brush bristles clinging together when pulled out of water.\n" +
            "• **Ways to REDUCE Water's Surface Tension:** (1) Add **soap or detergent** (*surfactant* — lowers `γ`, helps water wet & lift grease!); (2) **Heat** the water (higher kinetic energy weakens intermolecular bonds!); (3) Add **alcohol, camphor, or oil** (*camphor boat zips around because camphor lowers `γ` behind it!*). *(Note: dissolved pure inorganic salt slightly raises water's surface tension!)*\n\n" +
            "**3. Meniscus Shapes, Wetting & Capillarity (`h ∝ 1 / r`):**\n" +
            "• **Water in clean glass (`Adhesion > Cohesion`):** Water **WETS** glass, curves UP at the wall forming a **CONCAVE meniscus** (angle of contact `θ < 90°`), and **RISES** inside a narrow capillary tube!\n" +
            "• **Mercury in glass (`Cohesion > Adhesion`):** Mercury does **NOT wet** glass, curves DOWN at the wall forming a **CONVEX meniscus** (angle of contact `θ > 90°`), and is **DEPRESSED** (falls BELOW outside level!) inside a narrow capillary tube!\n" +
            "• **Bore Radius Rule:** Capillary height/depression is **inversely proportional to tube radius (`h ∝ 1 / r`)** — the narrower the tube, the higher water climbs (or deeper mercury drops!).\n" +
            "• *Practical capillarity:* Kerosene climbing a lantern wick, ink soaking into blotting paper, water rising through soil pores (farmers plough/mulch topsoil to *break* capillary tubes and conserve soil moisture!).",
        keyFormula = "\\gamma = \\frac{F}{l} \\; (\\text{N/m}) \\quad | \\quad h = \\frac{2\\gamma \\cos\\theta}{\\rho g r} \\implies h \\propto \\frac{1}{r}",
        keyDistinctions =
          listOf(
            "Water–Glass: Adhesion > Cohesion → Wets glass → CONCAVE meniscus → Capillary RISE. Mercury–Glass: Cohesion > Adhesion → Does NOT wet glass → CONVEX meniscus → Capillary DEPRESSION!",
            "Why a steel needle floats on water: SURFACE TENSION supports it (even though steel is 7.8× denser than water!). Add one drop of liquid soap ⇒ needle immediately SINKS because surface tension collapses!",
            "Hot soapy water cleans greasy clothes much better than cold plain water because BOTH heating AND detergent sharply lower surface tension!",
            "Reading glass cylinders: read the BOTTOM of a concave water meniscus and the TOP of a convex mercury meniscus at eye level!",
          ),
        examTestAngles =
          listOf(
            "JAMB Objective: What happens when a drop of detergent is placed next to a needle floating on pure water (needle sinks as surface tension drops).",
            "WAEC Objective: Match mercury in glass to convex meniscus, cohesion > adhesion, and capillary depression.",
            "JAMB Objective: Three capillary tubes of different diameters dipped in water — rank which shows the highest rise (narrowest tube!).",
            "WAEC Theory: Explain why farmers loosen/harrow topsoil during the dry season (breaks narrow capillary channels, curbing upward water loss by evaporation).",
          ),
        examTip =
          "Memory hook: **'CO-hesion = CO-workers (same substance); AD-hesion = AD-hesive tape (two different things)!'** And **'Water climbs a CONCAVE cave; Mercury makes a CONVEX hump!'**",
        recap =
          "Surface tension pulls surface inward (minimizes area → spherical drops); reduced by heat, detergent, alcohol & camphor. Narrower bore ⇒ larger capillary rise (water) or drop (mercury).",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A clean, dry greased steel needle floats horizontally on calm water in a bowl. When a drop of liquid detergent is gently added to the water, the needle sinks immediately because detergent:",
              options =
                listOf(
                  "Increases the density of the steel needle",
                  "Decreases the density of water sharply below steel",
                  "Reduces the surface tension of the water supporting the needle",
                  "Reverses Archimedes' upthrust downward",
                ),
              correctIndex = 2,
              hint = "Steel (7,800 kg/m³) cannot float by Archimedes' buoyancy alone — what film held it up?",
              explanation = "The needle was held up by water's elastic-like surface tension film. Detergent molecules break hydrogen bonds at the surface, drastically lowering surface tension so the film gives way and the needle sinks!",
              optionExplanations =
                listOf(
                  "Soap cannot alter the internal density of solid steel.",
                  "Water is already far less dense than steel (1,000 vs 7,800 kg/m³) before soap is added.",
                  "Correct: detergent lowers surface tension γ, collapsing the supporting surface film.",
                  "Upthrust always acts vertically upward, never downward.",
                ),
            ),
            MicroDrill(
              prompt = "When three clean glass capillary tubes of radii 0.5 mm, 1.0 mm, and 2.0 mm are stood vertically in a basin of mercury, in which tube is the mercury surface DEPRESSED the FARTHEST below the outside basin level?",
              options =
                listOf(
                  "The 0.5 mm radius tube (narrowest)",
                  "The 1.0 mm radius tube",
                  "The 2.0 mm radius tube (widest)",
                  "All three remain at the exact same level as the basin",
                ),
              correctIndex = 0,
              hint = "Both capillary rise (water) AND capillary depression (mercury) obey |h| ∝ 1 / r!",
              explanation = "For mercury in glass, cohesion > adhesion causes capillary depression whose magnitude is inversely proportional to radius (|h| ∝ 1/r). Thus the narrowest tube (0.5 mm) suffers the deepest drop!",
              optionExplanations =
                listOf(
                  "Correct: narrower bore r ⇒ larger 1/r ⇒ greatest capillary depression.",
                  "1.0 mm drops only half as far as the 0.5 mm tube.",
                  "2.0 mm drops only one-quarter as far as the 0.5 mm tube.",
                  "Mercury exhibits strong capillary depression in narrow glass tubes, never flat level.",
                ),
            ),
          ),
      ),

      // ── 7. VISCOSITY, TERMINAL VELOCITY & PAPER 3 PRACTICALS ─────────────────
      ConceptBlock(
        heading = "Viscosity, Terminal Velocity & Paper 3 Practicals",
        explanation =
          "**1. Viscosity (Internal Fluid Friction):** Viscosity is the internal friction opposing relative sliding between adjacent layers of a moving fluid (or opposing an object moving through it). **More viscous:** honey, glycerine, engine oil, palm oil; **Less viscous:** water, kerosene, petrol, air.\n" +
            "• **Effect of Temperature (CRITICAL EXAM CONTRAST!):**\n" +
            "  – **In LIQUIDS:** Increasing temperature **DECREASES** viscosity (weakens cohesive intermolecular bonds — heated palm oil or engine oil flows much *thinner*!).\n" +
            "  – **In GASES:** Increasing temperature **INCREASES** viscosity (faster gas molecules collide and exchange momentum between layers more frequently!).\n" +
            "• **Solid Friction vs Viscosity:** (i) Solid friction depends on **normal reaction R** and is nearly **independent of area and speed**; (ii) Viscosity is **independent of normal reaction**, **depends on surface area** and **increases directly with velocity v** (`F_v = 0` when `v = 0`!). *Both oppose relative motion and dissipate mechanical energy as heat!*\n" +
            "• **Applications:** Lubricating engine oils (chosen with optimal viscosity index so heat doesn't thin them away!), hydraulic shock absorbers, streamlining cars/aircraft/fish to minimize turbulent drag.\n\n" +
            "**2. Terminal Velocity & Stokes' Law:** Drop a small smooth steel ball bearing from rest into a tall jar of viscous glycerine. Three vertical forces act:\n" +
            "• **Downward:** Weight `W = mg` (constant).\n" +
            "• **Upward:** Upthrust `U = V ρ_f g` (constant once submerged) + Viscous drag `F_v = 6 π η r v` (**Stokes' Law** — grows as speed `v` increases!).\n" +
            "• **Stages of Fall:**\n" +
            "  1. *At release (`v = 0`):* `F_v = 0` ⇒ maximum downward acceleration `a = (W − U)/m`.\n" +
            "  2. *As speed rises:* `F_v` grows ⇒ net force `W − U − F_v` shrinks ⇒ **acceleration decreases** (the `v–t` graph rises with a *flattening* slope!).\n" +
            "  3. *At **Terminal Velocity `v_t`** :* Upward forces balance weight: **`W = U + F_v`** ⇒ **Net Force = 0, Acceleration = 0** ⇒ sphere falls at **constant speed `v_t`** (`v–t` curve is **horizontal**!). *(Note: raindrops & skydivers with open parachutes also reach terminal velocity!)*\n\n" +
            "**3. WAEC Paper 3 Hooke's Law Spiral Spring Practical:**\n" +
            "• Clamp a retort stand firmly; attach a horizontal **pointer pin** to the bottom of the spring beside a vertical metre rule. Record initial zero reading **l₀**.\n" +
            "• Hang slotted masses gently (`50 g, 100 g, 150 g, ...` — stay **within elastic limit**!). Calculate extension **`e = l − l₀`** (convert cm → m and mass g → kg → weight `F = mg`).\n" +
            "• Plot **F (N) vs e (m)** → straight line through origin with **slope = k (spring constant, N/m)**. *Area under triangle = stored elastic energy `½Fe`!*\n" +
            "• **Precautions (past tense!):** (1) Avoided parallax error when reading the pointer on the metre rule; (2) Waited for the spring to come to complete rest before taking each reading; (3) Kept applied loads strictly within the elastic limit; (4) Added and removed masses gently without jerking; (5) Verified pointer returned to `l₀` on unloading.",
        keyFormula = "W = U + F_v \\; (a = 0) \\quad | \\quad F_v = 6\\pi \\eta r v \\quad | \\quad \\text{Slope}(F \\text{ vs } e) = k",
        keyDistinctions =
          listOf(
            "Temperature & viscosity: LIQUIDS get LESS viscous (runnier) when heated; GASES get MORE viscous when heated!",
            "Falling sphere at terminal velocity does NOT stop (v ≠ 0)! Its ACCELERATION is zero (a = 0), so velocity stays CONSTANT at v_t!",
            "When a skydiver OPENS a parachute, upward air drag momentarily EXCEEDS weight (F_d > W), causing upward deceleration until a new, much LOWER terminal velocity is reached!",
            "Axis-swap alert in Paper 3 Hooke's law: if extension e is plotted vertically against F horizontally, slope = 1/k ⇒ k = 1 / slope!",
          ),
        examTestAngles =
          listOf(
            "WAEC Objective: Identify the exact force balance at terminal velocity (W − U − F_v = 0, i.e. W = U + F_v).",
            "JAMB Objective: Recognize the correct v–t curve for a ball bearing dropped into glycerine (starts steep from origin, curves over, becomes horizontal!).",
            "WAEC Theory: State 2 similarities and 2 differences between solid friction and fluid viscosity.",
            "JAMB Objective: Effect of heating palm oil vs heating oxygen gas on viscosity.",
          ),
        examTip =
          "For ANY terminal velocity question, immediately write **`W = U + F_v`**. Given any two of W, U, and F_v (e.g. W = 0.50 N, U = 0.12 N), solve instantly: `F_v = 0.50 − 0.12 = 0.38 N`!",
        recap =
          "Heating cuts liquid viscosity but raises gas viscosity. At terminal velocity, W = U + F_v (net F = 0, a = 0, constant v_t). Paper 3 spring: read pointer at rest, plot F vs e ⇒ slope k.",
        microDrills =
          listOf(
            MicroDrill(
              prompt = "A small steel sphere of weight 0.85 N falls through a tall cylinder of engine oil at its constant terminal velocity. If the constant upthrust of the oil on the sphere is 0.15 N, what is the magnitude of the viscous drag force F_v?",
              options = listOf("0.15 N", "0.70 N", "0.85 N", "1.00 N"),
              correctIndex = 1,
              hint = "At terminal velocity, acceleration is zero so downward weight balances upward upthrust + viscous drag: W = U + F_v.",
              explanation = "W = U + F_v ⇒ F_v = W − U = 0.85 − 0.15 = 0.70 N upward.",
              optionExplanations =
                listOf(
                  "0.15 N equals upthrust alone, ignoring the force balance.",
                  "Correct: F_v = W − U = 0.85 − 0.15 = 0.70 N.",
                  "0.85 N ignores the upward buoyant upthrust U = 0.15 N!",
                  "1.00 N adds W + U instead of subtracting!",
                ),
            ),
            MicroDrill(
              prompt = "How does viscosity differ from dry solid sliding friction?",
              options =
                listOf(
                  "Viscosity does NOT oppose relative motion",
                  "Viscosity depends on fluid speed and surface area, and is independent of normal reaction",
                  "Viscosity never converts kinetic energy into heat",
                  "Viscosity acts only between two rough metal blocks",
                ),
              correctIndex = 1,
              hint = "Recall F_v = 6πηrv (grows with speed v!) versus dry solid friction f_k = μ_k R.",
              explanation = "Unlike solid friction (which depends on normal reaction R and is nearly independent of speed and contact area), viscous drag depends strongly on velocity and surface area, and is independent of normal reaction!",
              optionExplanations =
                listOf(
                  "Both solid friction and viscosity oppose relative motion (that's a similarity!).",
                  "Correct: viscous drag scales with speed and area, independent of normal reaction R.",
                  "Both dissipate mechanical energy as thermal heat (another similarity!).",
                  "Viscosity occurs inside fluids (liquids & gases), not dry solid surfaces.",
                ),
            ),
          ),
      ),
    )
}
