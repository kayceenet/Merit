package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 9:
 * Specific & Latent Heat, Vapours & Heat Transfer (incl. Solar Collectors).
 * Aligned with official JAMB UTME (Sections 11–13) and WAEC WASSCE (Section II Thermal Physics
 * + Paper 3 Practical Calorimetry & Cooling Curves).
 */
object PhysicsTopic09Calorimetry {

  val lesson: Lesson =
    Lesson(
      id = "phys_09_calorimetry_heat_transfer",
      moduleId = "phys_mod_3",
      subjectId = "physics",
      title = "Specific & Latent Heat, Vapours & Heat Transfer",
      durationMinutes = 40,
      syllabusTag = "JAMB Sec. 11–13 • WAEC Sec. II Calorimetry, Vapours, Heat Transfer & Solar Collectors",
      prerequisites = listOf("phys_05_work_machines", "phys_08_heat_expansion"),
      dependencySummary =
        "Builds on electrical/mechanical energy conservation (W = Pt = mgh = ½mv²) from Topic 5 and temperature scales, Kelvin differences (Δθ in °C = ΔT in K), and kinetic theory from Topic 8.",
      learningOutcomes =
        listOf(
          "Distinguish heat capacity (C = mc) from specific heat capacity (c) and calculate heat transfer using Q = mcΔθ, Q = IVt, and mechanical energy conversion.",
          "Determine specific heat capacity by the method of mixtures, electrical method, and continuous-flow calorimeter, including calorimeter water equivalent and WAEC cooling precautions.",
          "Define specific latent heat of fusion (L_f) and vaporization (L_v), interpret flat plateaus on heating/cooling curves in terms of potential vs kinetic energy, and solve multi-stage phase-change problems.",
          "Explain and predict the effects of pressure and dissolved impurities on melting points (including regelation of ice) and boiling points (pressure cookers vs high altitude).",
          "Contrast evaporation with boiling, explain cooling by evaporation, distinguish unsaturated vs saturated vapour pressure (SVP), and compute relative humidity from dew-point SVP.",
          "Compare conduction, convection, and radiation by mechanism, compute steady-state heat flux Q/t = kAΔθ/L, explain land/sea breezes, vacuum flask design, greenhouse effect, and flat-plate solar collectors.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 11 (Quantity of Heat), Sec. 12 (Change of State & Vapours) & Sec. 13 (Heat Transfer & Solar Collectors)",
          waecSection = "WAEC WASSCE Physics Sec. II (Heat Capacity, Latent Heat, Evaporation/Boiling, Humidity, Modes of Heat Transfer & Solar Energy) + Paper 3 Practical",
          jambObjectives =
            listOf(
              "Differentiate heat capacity from specific heat capacity and compute heat lost/gained in mixtures, electrical heaters, and waterfalls.",
              "Interpret heating/cooling curves and calculate energy during melting, freezing, boiling, and condensation (Q = mL).",
              "Determine effects of pressure and impurities on melting and boiling points, including regelation and pressure cookers.",
              "Distinguish evaporation from boiling and unsaturated from saturated vapours; verify that SVP depends only on temperature.",
              "Compute relative humidity using SVP at dew point and air temperature, and relate humidity to mist, fog, dew, rain, and comfort.",
              "Differentiate conduction, convection, and radiation; evaluate thermal conductivity Q/t = kAΔθ/L, surface emission/absorption, thermos flask parts, greenhouse effect, and solar collectors.",
            ),
          waecObjectives =
            listOf(
              "Define heat capacity, specific heat capacity, specific latent heat of fusion and vaporization with correct SI units.",
              "Describe method of mixtures and electrical experiments for c, L_f, and L_v with labelled apparatus, equations, and cooling-loss precautions.",
              "State Newton's law of cooling and sketch/interpret naphthalene cooling curves showing supercooling.",
              "Explain mechanisms of heat transfer in solids, fluids, and vacuum, including land/sea breezes, ventilation, Leslie's cube, vacuum flask, and flat-plate solar heaters.",
            ),
          overlapSummary =
            "Both syllabuses heavily test Q = mcΔθ, Q = mL, method of mixtures with calorimeter heat capacity, boiling-point pressure shifts, SVP vs relative humidity calculations, and thermos flask component roles.",
          jambSpecificFocus =
            "Rapid 45-second numerical calculations (waterfall Δθ = gh/c, multi-stage ice→steam totals, RH percentages, Q/t = kAΔθ/L) and classic conceptual traps (SVP stays constant when volume shrinks at constant T; temperature stays flat during phase change; steam vs water burns).",
          waecSpecificFocus =
            "Structured Paper 2 definitions (quoting 'unit mass = 1 kg' and '1 K temperature rise' or 'without change in temperature'), full method-of-mixtures equations showing calorimeter terms explicitly (M1/A1 marks), labelled diagrams of steam trap, vacuum flask, and flat-plate solar collector.",
          waecPracticalFocus =
            "WAEC Paper 3 Calorimetry & Cooling Curve practicals: blotting ice dry before adding to warm water (wet ice underestimates L_f), shaking hot-water droplets off heated metal solids, quick transfer, gentle continuous stirring, lagging the calorimeter with cotton wool, closing the lid, and plotting θ vs time to read freezing plateau or cooling gradients.",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 11–13: Quantity of Heat, Change of State, Vapours & Heat Transfer)",
              "WAEC WASSCE Physics Syllabus (Section II: Thermal Physics & Solar Energy + Paper 3 Practical Guide)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Calorimetry, Vapours & Heat Transfer chapters)",
              "Abbott, A. F. — Ordinary Level Physics & Nelkon, M. — Principles of Physics (Heat Capacity, Latent Heat & Radiation)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Specific Heat Capacity (c)",
            definition = "Quantity of thermal energy required to raise the temperature of unit mass (1 kg) of a substance by 1 K (or 1°C) without change of state.",
            simpleMeaning = "How stubbornly 1 kg of a material resists warming up.",
            examUsage = "SI unit: J kg⁻¹ K⁻¹. Water = 4,200 J kg⁻¹ K⁻¹ (huge!), copper ≈ 400 J kg⁻¹ K⁻¹.",
          ),
          VocabularyEntry(
            term = "Heat Capacity (C = mc)",
            definition = "Quantity of thermal energy required to raise the temperature of the entire mass of a body by 1 K (or 1°C).",
            simpleMeaning = "Thermal inertia of a whole specific object (depends on both mass and material).",
            examUsage = "SI unit: J K⁻¹ (note NO 'kg⁻¹'). A large copper pot has a bigger C than a tiny copper coin, though both share the same c.",
          ),
          VocabularyEntry(
            term = "Specific Latent Heat (L_f / L_v)",
            definition = "Thermal energy required to change unit mass (1 kg) of a substance completely from solid to liquid (L_f) or liquid to vapour (L_v) at constant temperature.",
            simpleMeaning = "Hidden energy spent breaking molecular bonds instead of raising the thermometer.",
            examUsage = "SI unit: J kg⁻¹ (NO 'K⁻¹' because Δθ = 0!). Ice L_f ≈ 3.36 × 10⁵ J kg⁻¹; steam L_v ≈ 2.26 × 10⁶ J kg⁻¹.",
          ),
          VocabularyEntry(
            term = "Regelation",
            definition = "The phenomenon in which ice melts under increased pressure (since pressure lowers its melting point) and refreezes once the pressure is released.",
            simpleMeaning = "Press ice → it melts; lift the squeeze → it freezes solid again.",
            examUsage = "Explains a weighted copper wire cutting cleanly through an ice block while leaving it intact in one piece.",
          ),
          VocabularyEntry(
            term = "Saturated Vapour Pressure (SVP)",
            definition = "The pressure exerted by a vapour when it is in dynamic equilibrium with its own liquid in a closed space at a given temperature.",
            simpleMeaning = "Maximum possible vapour pressure at that temperature—air above the liquid is 'full'.",
            examUsage = "Depends ONLY on temperature and liquid identity; independent of volume while liquid remains!",
          ),
          VocabularyEntry(
            term = "Dew Point",
            definition = "The temperature to which a given sample of air must be cooled at constant pressure so that the water vapour already present just saturates it and begins condensing.",
            simpleMeaning = "The chill temperature where invisible air moisture turns into tiny droplets.",
            examUsage = "Used directly in RH = (SVP at dew point / SVP at room temperature) × 100%.",
          ),
          VocabularyEntry(
            term = "Thermal Conductivity (k)",
            definition = "Rate of steady-state heat transfer per unit cross-sectional area per unit temperature gradient across a material: k = (Q/t) · L / (A Δθ).",
            simpleMeaning = "How quickly a solid conducts heat from its hot end to its cold end.",
            examUsage = "SI unit: W m⁻¹ K⁻¹ (or J s⁻¹ m⁻¹ K⁻¹). High in copper/silver; tiny in glass, wood, wool, and air.",
          ),
          VocabularyEntry(
            term = "Water Equivalent (m_e)",
            definition = "The mass of water that would absorb or release the exact same amount of heat as a given calorimeter for the same temperature change: m_e = m_c c_c / c_w.",
            simpleMeaning = "Pretending a metal calorimeter cup is replaced by an extra dollop of water.",
            examUsage = "Lets you write total cold heat capacity simply as (m_w + m_e) c_w.",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Quantity of Heat, Heat Capacity & Specific Heat Capacity",
            explanation =
              "When thermal energy Q enters a body without melting or boiling it, the temperature rises by Δθ. Experiments show Q is directly proportional to the mass m of the body, the temperature change Δθ, and depends on the material itself: Q = m c Δθ.\n\n" +
                "Because one Celsius degree has the exact same size as one Kelvin step, a temperature CHANGE of 25°C equals 25 K identically—NEVER add 273 to Δθ! If an object warms from 20°C to 45°C, Δθ = 45 − 20 = 25°C = 25 K.\n\n" +
                "Two quantities sound almost alike in exam papers and must never be swapped:\n" +
                "1. Heat Capacity (Thermal Capacity), C = Q / Δθ = m c (unit: J K⁻¹). It applies to a specific whole object (e.g., an entire 150 g copper calorimeter: C = 0.15 × 400 = 60 J K⁻¹). Doubling the mass doubles C.\n" +
                "2. Specific Heat Capacity, c = Q / (m Δθ) (unit: J kg⁻¹ K⁻¹). It applies to 1 kg of the substance itself—an intensive property independent of mass or shape.\n\n" +
                "Energy supplied into Q = m c Δθ frequently comes from electricity (immersion heater or kettle: Q = P t = I V t = I² R t = V² t / R, with t strictly in SECONDS, multiplied by efficiency η if losses exist) or from mechanical energy (falling water at a waterfall converting mgh into heat: mgh = mcΔθ ⇒ Δθ = gh / c; or a moving bullet stopping in a block: ½mv² = mcΔθ ⇒ Δθ = v² / 2c). Notice mass m cancels completely in pure waterfall and impact heating!",
            keyFormula = "Q = m c \\Delta\\theta = C \\Delta\\theta \\quad|\\quad Q_{\\text{elec}} = P t = I V t = I^2 R t \\quad|\\quad \\Delta\\theta_{\\text{fall}} = \\frac{g h}{c}",
            examTip =
              "Water's unusually high specific heat capacity (4,200 J kg⁻¹ K⁻¹ — over 10× copper!) explains why it cools car radiators efficiently, fills hot-water bottles, and keeps coastal cities like Lagos milder in daily temperature swings than inland Kano.",
            mechanismWhyHow =
              "Hydrogen bonds between polar H₂O molecules absorb extra energy into rotational, vibrational, and bond-stretching modes before raising average translational speed (temperature). By contrast, heavy metal atoms like copper or lead have fewer moles per kg, so the same Joules jump their temperature much higher.",
            examIntelligence =
              "JAMB frequently traps candidates with units: giving mass in grams (divide by 1,000), power in kW (multiply by 1,000), or time in minutes (multiply by 60). In waterfall problems where mass is NOT stated, candidates panic—write mgh = mcΔθ and cancel m immediately!",
            recap =
              "C = mc (whole body, J K⁻¹) vs c = Q/(mΔθ) (per kg, J kg⁻¹ K⁻¹). Always use kg, seconds, Watts, and direct difference Δθ = θ₂ − θ₁ (never add 273 to Δθ).",
            keyDistinctions =
              listOf(
                "Heat capacity C = mc (J K⁻¹): extensive, doubles if you double the mass of the same metal.",
                "Specific heat capacity c (J kg⁻¹ K⁻¹): intensive, identical for a 10 g copper coin and a 10 kg copper ingot.",
                "Absolute temperature T = θ + 273 K vs temperature CHANGE ΔT = Δθ (no +273!).",
                "High c (water = 4,200 J/kg·K): warms slowly and cools slowly; low c (mercury = 140, copper = 400): warms fast and cools fast.",
              ),
            examTestAngles =
              listOf(
                "Convert P (kW) and t (min) to calculate Q = ηPt = mcΔθ.",
                "Find the temperature rise at the bottom of a waterfall of height h using Δθ = gh/c without being given mass.",
                "Given a linear temperature-vs-time graph for a constant-power heater P, extract c from slope = Δθ/Δt = P/(mc).",
                "Identify why coastal climates have smaller diurnal temperature range than desert interiors.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "What is the heat capacity (thermal capacity) of a 2.5 kg block of copper if the specific heat capacity of copper is 400 J kg⁻¹ K⁻¹?",
                  options = listOf("160 J K⁻¹", "400 J K⁻¹", "1,000 J K⁻¹", "1,000 J kg⁻¹ K⁻¹"),
                  correctIndex = 2,
                  hint = "Use C = m × c and pay close attention to the SI unit of heat capacity.",
                  explanation = "Heat capacity C = m c = 2.5 kg × 400 J kg⁻¹ K⁻¹ = 1,000 J K⁻¹.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 400 / 2.5 = 160 divides instead of multiplying mass by specific heat capacity.",
                      "Incorrect — 400 is the specific heat capacity per 1 kg, not the heat capacity of the whole 2.5 kg block.",
                      "Correct — C = m c = 2.5 × 400 = 1,000 J K⁻¹ (kilograms cancel cleanly).",
                      "Incorrect — the numerical value is right, but J kg⁻¹ K⁻¹ is the unit of SPECIFIC heat capacity, not heat capacity.",
                    ),
                ),
                MicroDrill(
                  prompt = "Water plunges 84 m down a waterfall. Assuming all gravitational potential energy converts into internal energy of the water (g = 10 m s⁻², c = 4,200 J kg⁻¹ K⁻¹), find the temperature rise at the base.",
                  options = listOf("0.02°C", "0.20°C", "0.50°C", "2.00°C"),
                  correctIndex = 1,
                  hint = "Equate mgh = mcΔθ so mass m cancels out.",
                  explanation = "mgh = mcΔθ ⇒ Δθ = gh / c = (10 × 84) / 4,200 = 840 / 4,200 = 0.20 K = 0.20°C.",
                  optionExplanations =
                    listOf(
                      "Incorrect — misplaces the decimal point by a factor of 10 (forgetting g = 10 m s⁻²).",
                      "Correct — Δθ = gh / c = (10 × 84) / 4,200 = 0.20°C; notice mass cancels identically.",
                      "Incorrect — equals 4,200 / (10 × 84) inverted incorrectly (actually 5.0, then divided by 10).",
                      "Incorrect — 8,400 / 4,200 = 2.00°C multiplies g = 10 twice.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Measuring Specific Heat Capacity: Mixtures, Electrical & Cooling Rules",
            explanation =
              "In an insulated system with no net heat exchange with the room, the Principle of Calorimetry (conservation of energy) states:\n" +
                "Heat lost by hot body(ies) = Heat gained by cold body(ies) + Heat gained by calorimeter & stirrer.\n\n" +
                "1. Method of Mixtures (Solids & Liquids): A metal solid of mass m_s is heated to θ_s (e.g., in boiling water at 100°C or a steam jacket), transferred RAPIDLY into a lagged copper calorimeter (mass m_c, specific heat c_c) holding cold water (mass m_w, specific heat c_w) at θ_w, stirred gently, and the steady maximum mixture temperature θ_f is recorded:\n" +
                "m_s c_s (θ_s − θ_f) = m_w c_w (θ_f − θ_w) + m_c c_c (θ_f − θ_w).\n" +
                "Notice: if a problem quotes the calorimeter's water equivalent m_e = m_c c_c / c_w, simply add m_e to m_w: (m_w + m_e) c_w (θ_f − θ_w).\n\n" +
                "2. Direct Electrical Method (Metal Block): A cylindrical block has TWO drilled holes—one for an immersion heater, one for a thermometer. A few drops of lubricating oil (or glycerol) are poured into each hole to displace trapped air and ensure tight thermal contact! Supply power P = IV for time t: IVt = mc(θ₂ − θ₁).\n\n" +
                "3. Continuous-Flow Calorimeter (Callendar & Barnes): Liquid flows steadily past a heating coil until inlet θ₁ and outlet θ₂ stay strictly constant. Because apparatus temperature stops changing, the calorimeter's heat capacity does NOT appear in the equation! Running a SECOND flow rate with the SAME θ₁ and θ₂ cancels room heat loss h completely: (I₁V₁ − I₂V₂) = (m₁ − m₂) c (θ₂ − θ₁).\n\n" +
                "4. Newton's Law of Cooling & Precautions: For small excess temperature above the surroundings (typically ≤ 30 K) under steady draught, rate of cooling ∝ (θ − θ_room). To compensate for room losses without tedious calculus (Rumford's cooling correction), pre-cool the water about half the expected Δθ BELOW room temperature so heat gained in the first half balances heat lost in the second half.",
            keyFormula = "m_s c_s (\\theta_s - \\theta_f) = (m_w c_w + m_c c_c)(\\theta_f - \\theta_w) \\quad|\\quad m_e = \\frac{m_c c_c}{c_w}",
            examTip =
              "Memorise the top 4 WAEC Paper 3 calorimetry precautions: (1) Lag calorimeter with cotton wool inside an outer jacket, (2) polish the outer copper surface, (3) transfer the hot solid quickly after shaking off water droplets, and (4) stir gently and continuously while covering with a lid.",
            mechanismWhyHow =
              "If unlagged hot mixtures lose energy H_loss to room air, the measured θ_f is lower than the ideal value. In method of mixtures, plugging a too-low θ_f makes (θ_f − θ_w) too small and (θ_s − θ_f) too large, so the calculated c_s comes out LOWER than the true value. In direct electrical heating, heat lost to air makes Δθ too small, so c = IVt/(mΔθ) comes out HIGHER than true value!",
            examIntelligence =
              "WAEC loves asking WHY oil is put in thermometer holes (improves thermal contact by eliminating insulating air), WHY the continuous-flow method beats mixtures for liquids (accurate even without knowing calorimeter C, eliminates heat loss by repeating at two flow rates), and predicting whether a missing lagging jacket over- or under-estimates c.",
            recap =
              "Equate hot heat lost to BOTH water AND calorimeter heat gained. Oil in block holes eliminates air gaps; continuous-flow eliminates calorimeter heat capacity and heat loss.",
            keyDistinctions =
              listOf(
                "Heat loss to room in Method of Mixtures → measured θ_f too LOW → calculated c_solid is UNDERESTIMATED.",
                "Heat loss to room in Electrical Block Heating → measured Δθ too SMALL → calculated c_block is OVERESTIMATED.",
                "Method of Mixtures uses thermometer equilibrium; Continuous-Flow reaches steady state so calorimeter C cancels out.",
                "Newton's Law of Cooling holds under forced/steady draught for small excess temp (θ − θ_room); plotting θ vs t gives a decaying exponential curve.",
              ),
            examTestAngles =
              listOf(
                "Solve for final equilibrium temperature θ_f when a hot metal enters cold water plus a copper calorimeter.",
                "Use water equivalent m_e to find unknown specific heat capacity of an oil replacing water.",
                "State two advantages of the Callendar–Barnes continuous-flow calorimeter over the method of mixtures.",
                "Match each calorimeter feature (cotton wool, lid, polished wall, stirrer) to the specific error it prevents.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 0.50 kg metal cylinder (c = 420 J kg⁻¹ K⁻¹) at 100°C is dropped into 0.20 kg of water (c = 4,200 J kg⁻¹ K⁻¹) at 20°C in a well-insulated cup of negligible heat capacity. Find the final equilibrium temperature.",
                  options = listOf("32°C", "36°C", "40°C", "60°C"),
                  correctIndex = 1,
                  hint = "Set 0.50 × 420 × (100 − θ) = 0.20 × 4,200 × (θ − 20) and simplify the ratio first.",
                  explanation = "210(100 − θ) = 840(θ − 20). Divide both sides by 210: 100 − θ = 4(θ − 20) = 4θ − 80 ⇒ 5θ = 180 ⇒ θ = 36°C.",
                  optionExplanations =
                    listOf(
                      "Incorrect — results from arithmetic error 160 / 5 instead of 180 / 5.",
                      "Correct — 210(100 − 36) = 13,440 J lost equals 840(36 − 20) = 13,440 J gained.",
                      "Incorrect — treats the heat capacity ratio as 3:1 instead of 4:1.",
                      "Incorrect — takes the plain average (100 + 20)/2 = 60°C, ignoring that water has 4× the heat capacity here.",
                    ),
                ),
                MicroDrill(
                  prompt = "In the direct electrical measurement of the specific heat capacity of an aluminium block, why are a few drops of oil poured into the holes holding the heater and thermometer?",
                  options = listOf(
                    "To lubricate the block so it expands faster",
                    "To increase the heat capacity of the block",
                    "To displace trapped air and improve thermal contact",
                    "To lower the melting point of aluminium",
                  ),
                  correctIndex = 2,
                  hint = "Trapped air is a very poor conductor of heat.",
                  explanation = "Air gaps around the heater and thermometer bulb act as thermal insulators. Oil displaces the air and conducts heat quickly into the metal and thermometer bulb.",
                  optionExplanations =
                    listOf(
                      "Incorrect — thermal expansion is not the objective; reliable heat transfer to the bulb is.",
                      "Incorrect — a few drops of oil have negligible mass and are NOT added to increase C.",
                      "Correct — oil fills microscopic air pockets, ensuring rapid, accurate thermal contact.",
                      "Incorrect — surface oil does not alter the bulk melting point (660°C) of aluminium.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Change of State, Latent Heat & Heating/Cooling Curves",
            explanation =
              "When you heat ice at −20°C steadily inside a beaker, the thermometer does NOT climb continuously. Instead, it follows a classic staircase **heating curve**:\n" +
                "• Segment AB (Solid warming): −20°C → 0°C. Slope = P / (m c_ice). Heat added raises average molecular kinetic energy (Q₁ = m c_ice Δθ).\n" +
                "• Segment BC (Melting / Fusion plateau at 0°C): Flat horizontal line! Temperature freezes at 0°C until the very last crystal of ice melts. Q₂ = m L_f.\n" +
                "• Segment CD (Liquid warming): 0°C → 100°C. Slope = P / (m c_w) — notice CD is LESS steep than AB because c_water (4,200) is twice c_ice (2,100)!\n" +
                "• Segment DE (Boiling / Vaporization plateau at 100°C): Much LONGER flat line at 100°C! Q₄ = m L_v.\n" +
                "• Segment EF (Steam superheating): Above 100°C, gaseous steam temperature climbs again (Q₅ = m c_steam Δθ).\n\n" +
                "Where does the 'hidden' (Latent) heat go on flat plateaus? It does NOT increase average molecular kinetic energy (that is why temperature stays constant!). Instead, it increases **intermolecular potential energy** by weakening/breaking cohesive bonds holding molecules together.\n\n" +
                "Why is L_v of water (2.26 × 10⁶ J kg⁻¹) nearly **6.7 times larger** than L_f of ice (3.36 × 10⁵ J kg⁻¹)? During melting, bonds are only partially loosened so molecules slide over one another at nearly the same spacing. During boiling, molecules must be **completely separated** against strong intermolecular forces AND pushed outward doing external work PΔV against atmospheric pressure (~1,600× volume expansion!).\n\n" +
                "Other key phase changes: **Sublimation** turns a solid straight into vapour without passing through liquid (camphor, iodine crystals, solid CO₂ 'dry ice', ammonium chloride, naphthalene). On a liquid **cooling curve** (e.g., molten naphthalene), the curve may dip slightly below the freezing point before jumping back to the horizontal plateau—that temporary dip is **supercooling** caused by delayed crystal nucleation.\n\n" +
                "Experimental determinations:\n" +
                "• L_f (Mixtures): Add DRY ice (blotted with filter paper!) at 0°C to warm water: m_i L_f + m_i c_w (θ_f − 0) = (m_w c_w + m_c c_c)(θ_w − θ_f). Always remember the second term m_i c_w θ_f — melted ice ALSO warms up from 0°C to θ_f!\n" +
                "• L_v (Steam method): Pass dry steam at 100°C through a **steam trap** (to remove pre-condensed water droplets) into cold water: m_s L_v + m_s c_w (100 − θ_f) = (m_w c_w + m_c c_c)(θ_f − θ_w).",
            keyFormula = "Q = m L_f \\; (\\text{melt/freeze}) \\quad|\\quad Q = m L_v \\; (\\text{boil/condense}) \\quad|\\quad \\text{Slope} = \\frac{P}{m c}",
            examTip =
              "Steam at 100°C causes far more severe scalds than boiling water at 100°C because before cooling down from 100°C to skin temperature (~37°C), EVERY kilogram of condensing steam dumps an extra 2,260,000 J of latent heat of vaporization onto the skin!",
            mechanismWhyHow =
              "On a constant-power heating graph (θ vs t), a shorter plateau means smaller mL, and a steeper sloping segment means smaller mc. Because ice has c = 2,100 and water has c = 4,200 J kg⁻¹ K⁻¹, ice warms twice as steeply per second as the exact same mass of liquid water!",
            examIntelligence =
              "The #1 WAEC Paper 2 mistake in ice/steam mixture problems is forgetting the warming of melted ice (m_i c_w θ_f) or the cooling of condensed steam (m_s c_w (100 − θ_f)). Always trace every gram from its starting state AND starting temperature to the final mixture temperature θ_f!",
            recap =
              "Flat plateau = phase change at constant T (KE constant, PE increases). Remember L_v ≫ L_f, dry ice with blotting paper, use a steam trap for L_v, and never drop the warming/cooling term after phase change.",
            keyDistinctions =
              listOf(
                "Sensible heat (Q = mcΔθ): raises average molecular KE → thermometer reading changes.",
                "Latent heat (Q = mL): raises molecular PE (breaks bonds) → thermometer reading stays constant.",
                "Fusion L_f (3.36 × 10⁵ J/kg): solid ↔ liquid partial bond loosening; Vaporization L_v (2.26 × 10⁶ J/kg): full separation + expansion work PΔV.",
                "Sublimation (solid → gas directly, e.g., dry ice, iodine, camphor) vs Evaporation (liquid → gas at surface).",
              ),
            examTestAngles =
              listOf(
                "Read plateau start/end values (t or Q) off a heating curve to compute L_f or L_v.",
                "Identify which segment represents solid + liquid coexisting (plateau BC) or liquid + vapour (plateau DE).",
                "Solve full 3- or 4-stage ice → water → steam energy totals without missing any step.",
                "Explain why wet (unblotted) ice underestimates L_f and why a steam trap is required for L_v.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "While pure ice melts steadily at 0°C on a stove, what happens to the average kinetic energy and intermolecular potential energy of its H₂O molecules?",
                  options = listOf(
                    "Both kinetic energy and potential energy increase",
                    "Kinetic energy increases; potential energy stays constant",
                    "Kinetic energy stays constant; potential energy increases",
                    "Both kinetic energy and potential energy stay constant",
                  ),
                  correctIndex = 2,
                  hint = "Temperature measures average molecular kinetic energy—does the thermometer change during melting?",
                  explanation = "Because temperature stays fixed at 0°C, average molecular kinetic energy stays constant. Absorbed latent heat goes into breaking rigid crystal bonds, raising intermolecular potential energy.",
                  optionExplanations =
                    listOf(
                      "Incorrect — if average KE increased, the temperature would rise above 0°C during melting.",
                      "Incorrect — that describes warming a single phase (e.g., liquid water from 10°C to 50°C), not melting.",
                      "Correct — constant temperature means constant average KE; latent heat increases molecular PE.",
                      "Incorrect — energy is continuously supplied by the stove, so internal energy (specifically PE) must increase.",
                    ),
                ),
                MicroDrill(
                  prompt = "A 500 W immersion heater operates inside water already boiling at 100°C for 226 s. Neglecting heat losses, what mass of steam is produced? (L_v = 2.26 × 10⁶ J kg⁻¹)",
                  options = listOf("0.02 kg (20 g)", "0.05 kg (50 g)", "0.20 kg (200 g)", "0.50 kg (500 g)"),
                  correctIndex = 1,
                  hint = "Set P × t = m × L_v and solve for m.",
                  explanation = "Q = P t = 500 × 226 = 113,000 J. Then m = Q / L_v = 113,000 / 2,260,000 = 0.05 kg (50 g).",
                  optionExplanations =
                    listOf(
                      "Incorrect — confuses 226 / 11,300 instead of 500 × 226 / 2,260,000.",
                      "Correct — (500 × 226) / (2.26 × 10⁶) = (500 × 10⁻⁴) = 0.05 kg = 50 g.",
                      "Incorrect — off by a factor of 4 (misdividing 2.26 by 0.5).",
                      "Incorrect — slips one power of ten (500 × 10⁻³ instead of 500 × 10⁻⁴).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Effect of Pressure & Impurities on Melting and Boiling Points",
            explanation =
              "The textbook values 0°C and 100°C apply ONLY to **pure** water at **standard atmospheric pressure** (760 mmHg = 1.013 × 10⁵ Pa). Changing either external pressure or purity shifts both phase-change temperatures predictably.\n\n" +
                "1. Boiling Point & External Pressure: A liquid boils when its **saturated vapour pressure (SVP) equals the external atmospheric pressure** above it, allowing vapour bubbles to grow inside the bulk liquid without being crushed.\n" +
                "• **Increasing pressure RAISES boiling point**: In a **pressure cooker**, a tight rubber gasket traps steam above the water, pushing pressure above 1 atm (typically ~1.8–2 atm). Water then boils around 115–120°C instead of 100°C, transferring heat much faster so tough beans, beef, and grains cook in half the time and use less fuel.\n" +
                "• **Decreasing pressure LOWERS boiling point**: High on Mount Cameroon, Jos Plateau, or Obudu Mountain, air pressure is below 760 mmHg, so water boils below 100°C—boiling an egg or beans takes LONGER in an open pot! In Franklin's classic flask demo, stoppering a flask of just-boiled water, inverting it, and pouring **cold water** over the base condenses the trapped steam, drops pressure dramatically, and makes the warm water (~70°C) **boil vigorously again**! Vacuum evaporation also concentrates milk/sugar syrups at low temperature without burning.\n\n" +
                "2. Melting Point & External Pressure (depends on expansion on freezing!):\n" +
                "• Substances that **EXPAND on freezing / CONTRACT on melting** (water/ice, bismuth, cast iron, antimony): Increasing pressure helps them contract into the denser liquid state, so **increased pressure LOWERS the melting point** (~0.007°C per atm for ice). This produces **regelation**: when a weighted fine copper wire rests across a block of ice, high pressure (`P = F/A`) melts the ice beneath the wire; water flows around the wire, releases latent heat conducted through the copper, and refreezes above it—cutting right through while leaving the block in one solid piece! (Cotton string fails because cotton conducts heat poorly.)\n" +
                "• Substances that **CONTRACT on freezing / EXPAND on melting** (paraffin wax, most metals like copper, gold): Increasing pressure opposes expansion into liquid, so **increased pressure RAISES the melting point**.\n\n" +
                "3. Effect of Dissolved Impurities (Non-volatile solutes like table salt NaCl):\n" +
                "• Impurities **LOWER the freezing / melting point** (and spread melting over a temperature range rather than a sharp point—which is why sharp m.p. tests check chemical purity!). Applications: ice + salt **freezing mixtures** (down to −21°C for ice-cream makers) and scattering salt on icy roads in temperate winters.\n" +
                "• Non-volatile dissolved impurities **RAISE the boiling point** above 100°C because solute ions occupy surface sites, reducing vapour escape and requiring higher temperature for SVP to match 760 mmHg.",
            keyFormula = "\\text{Boiling Condition: } \\text{SVP}(\\theta_b) = P_{\\text{external}}",
            examTip =
              "Quick memory table for PURE WATER: Impurities WIDEN the liquid range (m.p. goes DOWN < 0°C, b.p. goes UP > 100°C)! Higher pressure ALSO widens water's liquid range (m.p. of ice goes DOWN < 0°C, b.p. goes UP > 100°C)!",
            mechanismWhyHow =
              "Le Chatelier's principle from Chemistry confirms both pressure rules cleanly: squeezing a system favours whichever phase occupies LESS volume. For ice ↔ water, liquid water is denser (less volume at 0°C), so pressure favours melting. For liquid ↔ vapour, liquid is far denser, so pressure opposes boiling and demands a higher temperature.",
            examIntelligence =
              "Why must a **copper** wire (not nylon or cotton string) be used in the regelation demo? Examiners award a full mark for stating that copper is a **good conductor of heat**, transferring latent heat released by refreezing water above the wire down to melt fresh ice beneath it!",
            recap =
              "Boiling happens when SVP = P_ext. High P raises b.p. (pressure cooker); low P lowers b.p. (mountain). High P lowers m.p. of ice (regelation) but raises m.p. of wax. Dissolved salt lowers m.p. and raises b.p.",
            keyDistinctions =
              listOf(
                "Pressure cooker (higher P) → water boils > 100°C → cooks faster.",
                "High altitude (lower P) → water boils < 100°C → food cooks slower in open pot.",
                "Water/bismuth/cast iron (expand on freezing): higher P LOWERS melting point.",
                "Paraffin wax/most metals (contract on freezing): higher P RAISES melting point.",
                "Added salt impurity: ALWAYS lowers freezing point (< 0°C) AND raises boiling point (> 100°C) of water.",
              ),
            examTestAngles =
              listOf(
                "Explain Franklin's flask experiment (why pouring cold water on an inverted stoppered flask makes warm water boil again).",
                "Distinguish why copper wire cuts faster through ice than iron wire or cotton string in regelation.",
                "Predict boiling/freezing point shifts when salt is dissolved in water before calibrating a thermometer (always use steam above boiling water, NOT the water itself, for UFP!).",
                "Contrast pressure effects on ice vs paraffin wax melting points.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A thin weighted copper wire slowly passes completely through a block of ice resting between two stools, yet the block remains in one solid piece afterward. This demonstrates:",
                  options = listOf(
                    "Sublimation caused by friction heating",
                    "Regelation, because pressure lowers the melting point of ice",
                    "Anomalous expansion raising the boiling point of water",
                    "Convection melting ice uniformly from the centre",
                  ),
                  correctIndex = 1,
                  hint = "Ice contracts when it melts into water; high pressure beneath the thin wire shifts its melting point downward.",
                  explanation = "High pressure directly beneath the fine wire lowers ice's melting point so it melts. The displaced water moves above the wire where pressure returns to normal and refreezes (regelation), releasing latent heat conducted back down through the copper wire.",
                  optionExplanations =
                    listOf(
                      "Incorrect — sublimation skips the liquid phase; here ice explicitly melts to liquid water and refreezes.",
                      "Correct — pressure-induced melting followed by refreezing when pressure is removed is regelation.",
                      "Incorrect — this involves melting point around 0°C, not boiling point at 100°C.",
                      "Incorrect — convection plays no role in a thin wire cutting through solid ice.",
                    ),
                ),
                MicroDrill(
                  prompt = "A flask of pure water is boiled, removed from the flame, tightly stoppered, inverted, and cooled by pouring cold water over its upturned base. The water inside starts boiling again because:",
                  options = listOf(
                    "Cold water transfers latent heat into the flask",
                    "Glass contracts and squeezes the water to higher pressure",
                    "Trapped steam condenses, lowering pressure inside the flask and reducing the boiling point",
                    "Cold water introduces impurities that lower the boiling point",
                  ),
                  correctIndex = 2,
                  hint = "What happens to the steam trapped above the hot water when the outer glass is chilled?",
                  explanation = "Chilling the flask condenses the steam vapour above the liquid, creating a partial vacuum (much lower internal pressure). Because boiling occurs when SVP = external pressure, the lowered pressure drops the boiling point below the water's current temperature.",
                  optionExplanations =
                    listOf(
                      "Incorrect — heat flows FROM the hotter flask TO the cold water, never into the hotter flask.",
                      "Incorrect — higher pressure would RAISE the boiling point and suppress boiling, not restart it.",
                      "Correct — condensation reduces internal vapour pressure, lowering the boiling point so warm water boils vigorously.",
                      "Incorrect — the flask is stoppered (no water enters), and dissolved impurities RAISE rather than lower boiling point.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Evaporation, Boiling, Saturated Vapour Pressure & Relative Humidity",
            explanation =
              "Both evaporation and boiling convert liquid into vapour, yet they differ sharply:\n" +
                "• **Evaporation** occurs at **ANY temperature** below boiling, happens **only at the free liquid surface**, involves **no bubbles**, needs no external burner (causes **cooling**), and its rate rises with higher temperature, larger surface area, wind/draught, lower pressure, lower humidity, and higher volatility (e.g., methylated spirit vs water).\n" +
                "• **Boiling** occurs at a **fixed temperature** (for a fixed pressure), takes place **throughout the entire bulk** of the liquid, forms vigorous **vapour bubbles**, maintains constant temperature using an external heat source, and is unaffected by surface area or wind.\n\n" +
                "Cooling by Evaporation: Molecules inside a liquid have a wide spread of kinetic energies. Only the fastest, most energetic molecules at the surface overcome intermolecular attraction and escape. Left behind are slower molecules—so the **average kinetic energy falls**, lowering the temperature! Everyday uses: sweating, spirit swab feeling icy before an injection, porous clay water pots (*randa* / *zeer* pot-in-pot coolers across Northern Nigeria), and **refrigerators / air conditioners** (volatile refrigerant evaporates inside evaporator coils, absorbing latent heat from food/room; the compressor then squeezes and condenses it in rear black cooling fins, dumping heat outside).\n\n" +
                "Vapours & Saturated Vapour Pressure (SVP):\n" +
                "• **Unsaturated vapour**: not in contact with its own liquid (or evaporation > condensation). Approximately obeys Boyle's and Charles' laws.\n" +
                "• **Saturated vapour**: enclosed above its own liquid in **dynamic equilibrium** (rate of evaporation = rate of condensation). Its pressure is called the **Saturated Vapour Pressure (SVP)**.\n" +
                "• **Golden Exam Law**: SVP increases steeply (exponentially) with temperature and depends on the liquid's nature—it is **completely INDEPENDENT of container volume** so long as some liquid remains! Compressing a saturated vapour at constant temperature simply condenses extra vapour into liquid while pressure stays stuck at SVP (so it does NOT obey Boyle's law!).\n\n" +
                "Humidity & Weather Phenomena:\n" +
                "• **Dew Point**: temperature at which existing atmospheric water vapour just becomes saturated and condenses.\n" +
                "• **Relative Humidity (RH)** expresses how close air is to saturation (0%–100%). Measured with a **wet-and-dry bulb hygrometer** (or Regnault's/Daniell's dew-point hygrometer). In dry Harmattan air, fast evaporation cools the wet bulb strongly → **LARGE temperature difference** = **LOW RH**. On a muggy Lagos morning, wet bulb barely cools → **SMALL difference** = **HIGH RH** (0 difference = 100% RH, saturation!).\n" +
                "• **Dew** forms on cool grass/car roofs chilled below dew point; **mist** (visibility > 1 km) and denser **fog** (visibility < 1 km) form near ground around dust/smoke nuclei; **clouds** form high aloft by rising moist air cooling; **rain** falls when droplets coalesce and grow too heavy; **frost/hail** involve freezing below 0°C.",
            keyFormula = "\\text{RH} = \\frac{\\text{SVP at Dew Point}}{\\text{SVP at Air Temp}} \\times 100\\% = \\frac{m_{\\text{present}}}{m_{\\text{sat}}} \\times 100\\%",
            examTip =
              "If a JAMB question says a closed cylinder contains water AND saturated vapour at 40°C and the volume is halved at constant temperature, DO NOT double the pressure! The vapour pressure stays EQUAL to the SVP at 40°C!",
            mechanismWhyHow =
              "Why does humid weather at 32°C in Port Harcourt feel far hotter than dry 35°C Harmattan in Kano? At high RH (~85%), air near your skin is nearly saturated, drastically slowing sweat evaporation—your body loses its main evaporative latent-heat cooling pathway!",
            examIntelligence =
              "Check which SVP goes in the NUMERATOR of RH: ALWAYS the smaller one (SVP at the LOWER dew point temperature), NEVER the larger air-temperature SVP! Relative humidity cannot exceed 100% in standard exam calculations.",
            recap =
              "Evaporation = surface, any T, causes cooling. Boiling = bulk, fixed T (SVP = P_ext). SVP depends ONLY on T (not volume!). RH = (SVP_dew / SVP_air) × 100%. Large wet–dry bulb gap = dry air (low RH).",
            keyDistinctions =
              listOf(
                "Evaporation (surface, any T, silent, cools liquid) vs Boiling (entire bulk, fixed T, bubbles, steady T with burner).",
                "Unsaturated vapour (no equilibrium liquid; roughly obeys gas laws) vs Saturated vapour (dynamic equilibrium with liquid; independent of volume).",
                "Mist (lighter suspension, visibility > 1 km) vs Fog (denser ground cloud, visibility < 1 km).",
                "Large wet-and-dry bulb reading difference → fast evaporation → LOW relative humidity (dry air); small difference → HIGH RH.",
              ),
            examTestAngles =
              listOf(
                "Predict new pressure when volume of a saturated vapour (+ liquid) is halved or doubled at constant temperature.",
                "Calculate RH% given SVP table values at air temperature and dew point (or find mass of vapour per m³).",
                "Interpret wet-and-dry bulb thermometer readings (e.g., dry = 30°C, wet = 29°C vs dry = 30°C, wet = 20°C).",
                "Explain how a porous clay water pot or refrigerator evaporator coil produces cooling.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A closed cylinder contains liquid water in equilibrium with its saturated vapour at 40°C (SVP = 55 mmHg). The piston halves the space above the liquid while keeping temperature strictly at 40°C. What is the new vapour pressure?",
                  options = listOf("27.5 mmHg", "55 mmHg", "110 mmHg", "220 mmHg"),
                  correctIndex = 1,
                  hint = "Does a saturated vapour in contact with its liquid obey Boyle's law?",
                  explanation = "Compressing a saturated vapour at constant temperature forces excess vapour to condense into liquid so dynamic equilibrium holds at the EXACT same SVP (55 mmHg). SVP depends only on temperature!",
                  optionExplanations =
                    listOf(
                      "Incorrect — halves the pressure instead of recognizing equilibrium independence of volume.",
                      "Correct — SVP is strictly a function of temperature (and liquid identity), so it remains 55 mmHg.",
                      "Incorrect — classic Boyle's law trap (P₂ = 2P₁), valid ONLY for dry/unsaturated gases, NOT saturated vapours!",
                      "Incorrect — quadruples pressure with no physical basis.",
                    ),
                ),
                MicroDrill(
                  prompt = "The SVP of water at room temperature (30°C) is 31.5 mmHg and at the dew point (15°C) is 12.6 mmHg. Calculate the relative humidity of the room air.",
                  options = listOf("25%", "40%", "50%", "60%"),
                  correctIndex = 1,
                  hint = "RH = (SVP at dew point ÷ SVP at room temperature) × 100%.",
                  explanation = "RH = (12.6 / 31.5) × 100% = (126 / 315) × 100% = (2 / 5) × 100% = 40%.",
                  optionExplanations =
                    listOf(
                      "Incorrect — arises from misestimating 12.6 / 31.5 ≈ 1/4 instead of 2/5.",
                      "Correct — 12.6 ÷ 31.5 = 0.40, giving 40% relative humidity.",
                      "Incorrect — uses the ratio of temperatures 15°C / 30°C = 50%! NEVER divide temperatures directly in RH!",
                      "Incorrect — computes (31.5 − 12.6) / 31.5 = 60% (the saturation deficit instead of RH).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Conduction & Convection: Mechanisms, Rates & Natural Systems",
            explanation =
              "Heat flows spontaneously from higher to lower temperature by three modes. The first two—conduction and convection—strictly REQUIRE a material medium (neither can cross empty vacuum!).\n\n" +
                "1. **Thermal Conduction** (dominant in solids): Transfer of thermal energy through a medium without bulk movement of the medium itself.\n" +
                "• In **non-metals** (wood, glass, plastic, rubber): heated atoms vibrate more strongly and pass kinetic energy sluggishly to neighbours through interatomic bonds (**lattice vibrations**). Low conductivity → good insulators (lagging).\n" +
                "• In **metals** (silver, copper, aluminium, iron): alongside lattice vibrations, vast clouds of **free (delocalised) mobile electrons** gain KE at the hot end, zip rapidly through the crystal, and collide with cool ions—making metals conduct hundreds of times faster!\n" +
                "• **Steady-State Conduction Rate (Fourier's Law)**: Along a well-lagged bar of cross-sectional area A, length L, thermal conductivity k (W m⁻¹ K⁻¹), and end temperatures θ₂ > θ₁:\n" +
                "Rate of heat flow  Q / t = k A (θ₂ − θ₁) / L,  where (θ₂ − θ₁) / L is the **temperature gradient** (K m⁻¹).\n" +
                "• **Classic Demos**: Ingen-Hausz apparatus (wax-coated rods of Cu, Al, Fe, glass dipped in hot water—wax melts farthest along copper); **water as a poor conductor** (ice cube weighted with wire gauze sits at the bottom of a tilted test tube while water at the top boils freely!). Why do bathroom floor tiles feel colder than a woven rug at the exact same 26°C room temperature? Tiles have much higher k, so they conduct heat OUT of your warmer 37°C bare feet much faster!\n\n" +
                "2. **Thermal Convection** (liquids and gases ONLY): Transfer of heat by the **actual bulk circulation (convection currents)** of a heated fluid.\n" +
                "• **Mechanism**: Heating a fluid at the bottom makes it expand → volume increases for the same mass → **density decreases** → warmer, less dense fluid rises (buoyancy) while cooler, denser fluid sinks to replace it, setting up a continuous loop.\n" +
                "• **Lab Demo**: Drop a crystal of purple potassium permanganate (KMnO₄) at the bottom of a beaker of water and heat gently beneath it—bright purple plumes spiral up the warm centre and descend down the cooler walls.\n" +
                "• **Everyday & Meteorological Applications**:\n" +
                "  – **Sea Breeze (Daytime)**: Land has a lower specific heat capacity than seawater, so sunlight warms land faster. Warm air rises above land; cooler, denser air sweeps inland FROM THE SEA toward land.\n" +
                "  – **Land Breeze (Night-time)**: At night, land radiates and cools faster than the ocean. Warmer air now rises over the sea; cooler air flows outward FROM THE LAND toward sea.\n" +
                "  – **Engineering**: Electric kettle heating elements sit at the **bottom** (so rising warm water heats the whole kettle); air-conditioner indoor units and freezer coils sit **high** (so sinking cold dense air cools the entire room/fridge); smoke rises up factory chimneys; domestic hot-water systems circulate via convection; ventilation grilles near ceilings exhaust warm stale air.",
            keyFormula = "\\frac{Q}{t} = \\frac{k A (\\theta_2 - \\theta_1)}{L} \\quad|\\quad \\text{Temp Gradient} = \\frac{\\theta_2 - \\theta_1}{L}",
            examTip =
              "In sea/land breeze questions, winds are ALWAYS named after where they COME FROM: Sea breeze blows Sea → Land (DAY); Land breeze blows Land → Sea (NIGHT)!",
            mechanismWhyHow =
              "Notice why trapped air inside woollen sweaters, duvets, feathered birds, fibreglass loft lagging, and double-glazed windows is such a superb insulator: still air has tiny thermal conductivity k ≈ 0.025 W m⁻¹ K⁻¹, AND dividing it into tiny pockets stops convection currents from circulating!",
            examIntelligence =
              "When using Q/t = kAΔθ/L, convert thickness L from mm or cm to metres (1 mm = 10⁻³ m) and area A from cm² to m² (1 cm² = 10⁻⁴ m²). Also note: for an UNLAGGED bar, heat leaks out the sides, so the temperature gradient is steeper near the hot end than the cold end!",
            recap =
              "Conduction = lattice vibrations + free electrons (metals), no bulk motion; Q/t = kAΔθ/L. Convection = bulk fluid loops driven by density decrease on heating (fluids only). Sea breeze = day; Land breeze = night.",
            keyDistinctions =
              listOf(
                "Metals conduct chiefly via free mobile electrons; non-metals conduct slowly via lattice vibrations only.",
                "Lagged bar (steady state): uniform temperature gradient (straight θ vs x line); unlagged bar: steeper slope near hot end.",
                "Conduction occurs in solids (best), poorly in liquids/gases; Convection occurs in liquids & gases ONLY (impossible in solids).",
                "Heaters/kettle elements go at the BOTTOM; AC vents/freezer coils go at the TOP.",
              ),
            examTestAngles =
              listOf(
                "Calculate heat conduction rate Q/t (Watts) or total heat Q conducted in t seconds using Q/t = kAΔθ/L.",
                "Explain why ice weighted at the bottom of a test tube stays unmelted while the top boils (poor conduction + warm water cannot sink).",
                "Explain why bare feet feel colder on ceramic tiles than on a carpet at the same room temperature.",
                "Trace daytime sea breeze vs night-time land breeze using specific heat capacity and air density.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A lagged metal rod (k = 200 W m⁻¹ K⁻¹) of cross-sectional area 2.0 × 10⁻⁴ m² and length 0.50 m has its ends maintained at 100°C and 20°C. Calculate the steady-state rate of heat flow along the rod.",
                  options = listOf("1.6 W", "3.2 W", "6.4 W", "16.0 W"),
                  correctIndex = 2,
                  hint = "Apply Q/t = k A (θ₂ − θ₁) / L.",
                  explanation = "Q/t = 200 × (2.0 × 10⁻⁴) × (100 − 20) / 0.50 = (200 × 2.0 × 10⁻⁴ × 80) / 0.50 = 3.2 / 0.50 = 6.4 W.",
                  optionExplanations =
                    listOf(
                      "Incorrect — multiplies by 0.50 instead of dividing by length L = 0.50 m.",
                      "Incorrect — forgets to divide by L = 0.50 m (leaves numerator 3.2).",
                      "Correct — (200 × 2.0 × 10⁻⁴ × 80) / 0.50 = 6.4 J s⁻¹ = 6.4 W.",
                      "Incorrect — uses 200 × 100 × 2.0 × 10⁻⁴ / 0.25 erroneously.",
                    ),
                ),
                MicroDrill(
                  prompt = "During a hot sunny afternoon on Lagos Bar Beach, why does a cool sea breeze blow from the ocean onto the shore?",
                  options = listOf(
                    "Seawater warms faster than sand, so hot air rushes inland",
                    "Land has lower specific heat capacity and warms faster; warm air rises over land while cooler, denser air flows in from the sea",
                    "Ocean waves push surface air horizontally onto the beach",
                    "Earth's gravity pulls colder salt air sideways toward land",
                  ),
                  correctIndex = 1,
                  hint = "Compare the specific heat capacity of land/sand (~800 J/kg·K) with seawater (~4,200 J/kg·K).",
                  explanation = "Land warms much faster than water in sunlight. Air over the warm land expands, becomes less dense, and rises; cooler, denser air over the sea moves inland along the ground to replace it—a daytime sea breeze.",
                  optionExplanations =
                    listOf(
                      "Incorrect — water has a MUCH higher specific heat capacity than sand, so land warms faster during the day.",
                      "Correct — classic daytime convection loop driven by differential heating of land and sea.",
                      "Incorrect — wave drag cannot sustain steady coastal wind reversals between day and night.",
                      "Incorrect — gravity acts vertically downward; horizontal flow is driven by thermal pressure differences.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Thermal Radiation, Vacuum Flask, Greenhouse Effect & Solar Collectors",
            explanation =
              "How does the Sun's heat cross 150 million kilometres of empty outer space to warm Earth? Neither conduction nor convection can operate without molecules! The third mode is **Thermal Radiation**—heat transmitted as **infrared electromagnetic waves** travelling at the speed of light (c = 3.0 × 10⁸ m s⁻¹). Like visible light, infrared waves travel in straight lines, obey laws of reflection and refraction, require NO medium, and can be detected by a blackened thermopile, bolometer, or infrared thermometer.\n\n" +
                "1. **Surface Nature (Kirchhoff's Rule & Leslie's Cube)**:\n" +
                "• **Dull, rough, matte BLACK surfaces** are the **best absorbers AND best emitters** of radiant heat (and poorest reflectors).\n" +
                "• **Polished, smooth, shiny SILVER / WHITE surfaces** are the **best reflectors** of radiant heat (and WORST absorbers AND worst emitters!).\n" +
                "• *Practical Designs*: Petrol tankers, roofs, and summer garments in Nigeria are painted **white or silver** to reflect solar radiation; electric teapots/kettles have shiny outsides to retain warmth (poor emitters); car radiator fins, refrigerator rear condenser coils, and solar-absorber plates are painted **dull black** to emit or absorb maximum infrared.\n\n" +
                "2. **The Vacuum (Dewar / Thermos) Flask** — suppresses ALL three modes simultaneously (keeps hot tea hot AND iced water cold!):\n" +
                "• **Evacuated space (vacuum)** between double glass walls → eliminates **conduction and convection**.\n" +
                "• **Silvered inner facing surfaces** of the double glass wall → greatly reduces **radiation** (poor emitter on hot side, good reflector on facing side).\n" +
                "• **Insulating plastic/cork stopper & cap** → minimizes **conduction**, stops **convection currents** above the liquid, and prevents **evaporation**.\n" +
                "• **Thin glass walls & cork/rubber support pads** → glass and cork are poor conductors, restricting conduction paths to the outer protective casing.\n\n" +
                "3. **The Greenhouse Effect**: Solar radiation arrives primarily as **short-wavelength** visible and near-infrared light, which passes easily through transparent glass (or Earth's atmospheric CO₂, H₂O vapour, and CH₄). Soil, plants, and benches absorb this energy, warm up, and re-emit **long-wavelength far-infrared** radiation. Glass (and greenhouse gases) absorb/reflect long-wavelength IR, trapping thermal energy inside—warming botanical greenhouses and keeping Earth habitable (though excess fossil-fuel CO₂ drives global warming).\n\n" +
                "4. **Solar Energy Collectors (Renewable Thermal Systems)**:\n" +
                "• **Flat-Plate Solar Collector** (used for hospital/domestic water heating across sunny regions): consists of (i) a **transparent glass cover** (creates greenhouse effect + stops convective wind cooling), (ii) a **dull-black metal absorber plate** (maximises absorption), (iii) **blackened copper pipes** soldered to the plate (high conductivity transfers heat into circulating water), (iv) **foam/fibreglass insulating backing & sides** (prevents downward conduction loss), and (v) an elevated **insulated storage tank** driving automatic **thermosyphon convection**.\n" +
                "• **Parabolic (Focusing) Solar Concentrator**: shiny curved mirror focuses parallel sun rays to a single focal point for high-temperature solar cooking or steam generation. **Solar stills** use evaporation + condensation under sloped glass to produce clean distilled water.",
            keyFormula = "P_{\\text{rad}} = e \\sigma A T^4 \\; (\\text{Stefan–Boltzmann: } T \\text{ in Kelvin!}) \\quad|\\quad \\eta_{\\text{solar}} = \\frac{m c \\Delta\\theta}{I_{\\text{solar}} A t} \\times 100\\%",
            examTip =
              "Good absorbers are ALWAYS good emitters! Never fall for 'black only absorbs well'—if you pour boiling water into a black can and a shiny silver can in a dark cool room, the BLACK can cools FASTER!",
            mechanismWhyHow =
              "Notice the same physics explains why a vacuum flask works BOTH ways: for iced water inside on a 35°C afternoon, the vacuum blocks inward conduction/convection and the silvered outer face reflects external room infrared waves away before they reach the cold drink!",
            examIntelligence =
              "JAMB Sec. 13 and WAEC explicitly include the **flat-plate solar collector** and **thermos flask**. On WAEC Paper 2, when asked to explain the vacuum flask, ALWAYS pair each structural part with the EXACT heat-transfer mode it reduces—mentioning 'vacuum stops radiation' is an instant zero!",
            recap =
              "Radiation = IR waves in vacuum. Dull black = best absorber & emitter; shiny silver = best reflector (worst emitter). Thermos: vacuum → cond/conv, silver → radiation, cork stopper → cond/conv/evap. Flat-plate solar collector pairs glass greenhouse cover + dull-black plate + copper tubes + insulated back.",
            keyDistinctions =
              listOf(
                "Vacuum inside thermos stops conduction & convection ONLY — it does NOT stop radiation!",
                "Silvered walls inside thermos stop radiation (they do NOT stop conduction).",
                "Short-wavelength visible/near-IR sunlight PASSES through glass; long-wavelength far-IR re-emitted inside is TRAPPED by glass.",
                "Flat-plate solar collector (low/medium temp water heating, no tracking needed) vs Parabolic concentrator (high temp focal spot, tracks Sun).",
              ),
            examTestAngles =
              listOf(
                "Match each component of a labelled vacuum flask diagram to conduction, convection, radiation, or evaporation.",
                "Compare cooling curves of dull-black vs polished-silver identical cans containing hot water (Leslie's cube).",
                "Explain why glass in a greenhouse or flat-plate solar collector traps heat (wavelength difference!).",
                "Compute efficiency or water temperature rise in a flat-plate solar collector given solar irradiance I (W m⁻²) and area A.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Two identical metal cans—one painted dull matte black and the other polished shiny silver—are filled with equal masses of hot water at 80°C and placed in a shaded 25°C room. Which cools faster, and why?",
                  options = listOf(
                    "The shiny silver can, because silver conducts heat better",
                    "The dull black can, because dull black surfaces are better emitters of infrared radiation",
                    "Both cool at the exact same rate because radiation only matters in sunlight",
                    "The shiny silver can, because shiny surfaces emit heat faster than they absorb",
                  ),
                  correctIndex = 1,
                  hint = "A good absorber of thermal radiation is also a good emitter!",
                  explanation = "By Kirchhoff's rule, dull matte black surfaces are the best absorbers AND best emitters of infrared radiation. With identical temperature, mass, and room air, the black can radiates energy faster and cools more quickly.",
                  optionExplanations =
                    listOf(
                      "Incorrect — the paint/polish changes surface emissivity (radiation); polished silver is a POOR emitter.",
                      "Correct — dull black emits infrared radiation much faster than polished silver at the same 80°C.",
                      "Incorrect — every object above 0 K continuously emits thermal radiation, even in total darkness.",
                      "Incorrect — shiny surfaces are BOTH poor absorbers and poor emitters (they are good reflectors).",
                    ),
                ),
                MicroDrill(
                  prompt = "In a flat-plate solar water heater, what is the primary purpose of the transparent glass cover mounted above the dull-black absorber plate?",
                  options = listOf(
                    "To reflect sunlight back into the atmosphere before it heats the water",
                    "To transmit short-wavelength solar radiation in while trapping re-emitted long-wavelength infrared heat and reducing convective wind loss",
                    "To cool the copper tubes by rapid conduction",
                    "To convert infrared rays directly into alternating electrical current",
                  ),
                  correctIndex = 1,
                  hint = "Think of how a botanical greenhouse traps solar energy.",
                  explanation = "Glass lets incoming short-wavelength visible/near-IR sunlight reach the black absorber plate, blocks re-emitted long-wavelength far-IR radiation from escaping (greenhouse effect), and shields the warm plate from wind convection.",
                  optionExplanations =
                    listOf(
                      "Incorrect — the collector must TRANSMIT sunlight in, not reflect it away.",
                      "Correct — combines the glass greenhouse effect with reduced convective loss to ambient wind.",
                      "Incorrect — glass is a poor thermal conductor and is meant to RETAIN heat, not cool the tubes.",
                      "Incorrect — photovoltaic (PV) silicon panels generate DC electricity; a flat-plate solar collector produces thermal hot water.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic09CalorimetryPractice.workedExamples,
      scenarios = PhysicsTopic09CalorimetryPractice.scenarios,
      misconceptions = PhysicsTopic09CalorimetryPractice.misconceptions,
      guidedPractice = PhysicsTopic09CalorimetryPractice.guidedPractice,
      masteryProject = PhysicsTopic09CalorimetryPractice.masteryProject,
      cheatSheet = PhysicsTopic09CalorimetryPractice.cheatSheet,
      labType = PracticalLabType.THERMAL_EXPANSION_CALORIMETRY,
      labBrief =
        "Explore all three calorimetry & heat transfer benches below: (1) Phase Heating Curve with pressure-cooker vs mountain boiling points, (2) Method of Mixtures Calorimeter with live Heat Lost = Heat Gained bars and calorimeter toggle, and (3) Fourier Conduction Bar + Dew-Point Relative Humidity & Vacuum Flask barrier inspector.",
      exercises = PhysicsTopic09CalorimetryPractice.exercises,
    )
}
