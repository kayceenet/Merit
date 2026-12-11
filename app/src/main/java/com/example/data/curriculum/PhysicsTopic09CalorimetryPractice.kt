package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 9 (Specific & Latent Heat, Vapours & Heat Transfer).
 */
internal object PhysicsTopic09CalorimetryPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Electric Kettle Heating Time with Efficiency",
        examSource = "JAMB UTME-Style Worked Problem (Foundation)",
        problemStatement =
          "A 1.5 kW electric kettle heats 1.2 kg of water from 25°C to 100°C. If the kettle is 80% efficient and specific heat capacity of water is 4,200 J kg⁻¹ K⁻¹, calculate the time required in seconds and minutes.",
        steps =
          listOf(
            "Step 1 — List data in SI units: P = 1.5 kW = 1,500 W; m = 1.2 kg; Δθ = 100 − 25 = 75 K; c = 4,200 J kg⁻¹ K⁻¹; η = 0.80.",
            "Step 2 — Useful thermal energy gained by water (M1): Q_useful = m c Δθ = 1.2 × 4,200 × 75 = 378,000 J (378 kJ).",
            "Step 3 — Account for 80% efficiency (M1): η = Q_useful / (P × t) ⇒ P × t = Q_useful / 0.80 = 378,000 / 0.80 = 472,500 J.",
            "Step 4 — Solve for time t (A1): t = 472,500 / 1,500 = 315 s = 5 min 15 s.",
            "JAMB Rapid Check: Useful power = 0.80 × 1,500 = 1,200 W; t = (1.2 × 4,200 × 75) / 1,200 = 4.2 × 75 = 315 s!",
          ),
        finalAnswer = "315 s (5 minutes 15 seconds)",
        examinerTrap =
          "Multiplying useful heat by 0.80 instead of dividing! Inefficiency always makes a real kettle take LONGER than an ideal one (315 s > 252 s).",
      ),
      WorkedExample(
        title = "Method of Mixtures Including Copper Calorimeter",
        examSource = "WAEC WASSCE-Style Worked Problem (Core Paper 2)",
        problemStatement =
          "A heated 0.40 kg iron bolt (c_Fe = 450 J kg⁻¹ K⁻¹) at 140°C is dropped rapidly into 0.20 kg of water (c_w = 4,200 J kg⁻¹ K⁻¹) at 20°C inside a lagged 0.15 kg copper calorimeter (c_Cu = 400 J kg⁻¹ K⁻¹). Neglecting heat loss to the room, find (a) the final equilibrium temperature θ_f, and (b) the water equivalent of the calorimeter.",
        steps =
          listOf(
            "Step 1 — Write the conservation equation explicitly for WAEC M1 mark: Heat lost by iron = Heat gained by water + Heat gained by copper calorimeter.",
            "Step 2 — Evaluate each heat capacity C = mc: C_iron = 0.40 × 450 = 180 J K⁻¹; C_water = 0.20 × 4,200 = 840 J K⁻¹; C_cal = 0.15 × 400 = 60 J K⁻¹.",
            "Step 3 — Group total cold heat capacity: C_cold = 840 + 60 = 900 J K⁻¹.",
            "Step 4 — Equate (M1): 180(140 − θ_f) = 900(θ_f − 20). Divide both sides by 180: 140 − θ_f = 5(θ_f − 20) = 5θ_f − 100.",
            "Step 5 — Rearrange (A1): 240 = 6 θ_f ⇒ θ_f = 40°C. Verify: Lost = 180 × 100 = 18,000 J; Gained = 840 × 20 + 60 × 20 = 16,800 + 1,200 = 18,000 J ✓.",
            "Step 6 — (b) Water equivalent: m_e = (m_c c_c) / c_w = 60 / 4,200 = 0.0143 kg (14.3 g of water).",
          ),
        finalAnswer = "(a) θ_f = 40°C   |   (b) m_e = 14.3 g (0.0143 kg)",
        examinerTrap =
          "Dropping the calorimeter term (60 J K⁻¹) yields θ_f = 41.2°C and loses both method and accuracy marks on WAEC Paper 2.",
      ),
      WorkedExample(
        title = "Four-Stage Phase-Change Energy: Ice (−10°C) to Steam (100°C)",
        examSource = "JAMB / WAEC-Style Multi-Stage Problem",
        problemStatement =
          "Calculate the total thermal energy required to convert 0.10 kg (100 g) of ice at −10°C completely into dry steam at 100°C. (c_ice = 2,100 J kg⁻¹ K⁻¹; L_f = 3.36 × 10⁵ J kg⁻¹; c_w = 4,200 J kg⁻¹ K⁻¹; L_v = 2.26 × 10⁶ J kg⁻¹)",
        steps =
          listOf(
            "Step 1 — Stage 1 (Warm solid ice −10°C → 0°C): Q₁ = m c_ice Δθ = 0.10 × 2,100 × 10 = 2,100 J (2.1 kJ).",
            "Step 2 — Stage 2 (Melt ice at constant 0°C): Q₂ = m L_f = 0.10 × 336,000 = 33,600 J (33.6 kJ).",
            "Step 3 — Stage 3 (Warm liquid water 0°C → 100°C): Q₃ = m c_w Δθ = 0.10 × 4,200 × 100 = 42,000 J (42.0 kJ).",
            "Step 4 — Stage 4 (Boil water into steam at constant 100°C): Q₄ = m L_v = 0.10 × 2,260,000 = 226,000 J (226.0 kJ).",
            "Step 5 — Sum all four stages (A1): Q_total = 2,100 + 33,600 + 42,000 + 226,000 = 303,700 J = 303.7 kJ.",
            "Physical Insight: Boiling alone (226 kJ) consumes 74.4% of the entire energy budget!",
          ),
        finalAnswer = "303,700 J (303.7 kJ)",
        examinerTrap =
          "Using water's specific heat (4,200) for solid ice instead of c_ice (2,100), or jumping straight from −10°C to 100°C without the two latent plateaus.",
      ),
      WorkedExample(
        title = "Latent Heat Mixtures: Melting Ice & Condensing Steam",
        examSource = "WAEC WASSCE-Style Worked Problem (Distinction Tier)",
        problemStatement =
          "(a) 50 g of dry ice at 0°C is dropped into 350 g of warm water at 40°C in an insulated cup of negligible heat capacity. Find the final temperature θ_f. (b) In a separate experiment, 20 g of dry steam at 100°C condenses inside a calorimeter-plus-water system of total heat capacity 1,214 J K⁻¹, raising its temperature from 20°C to 60°C. Determine L_v. (c_w = 4,200 J kg⁻¹ K⁻¹, L_f = 336,000 J kg⁻¹)",
        steps =
          listOf(
            "Step 1 — (a) Ice MUST melt at 0°C AND its melted water must warm from 0°C to θ_f: m_i L_f + m_i c_w (θ_f − 0) = m_w c_w (40 − θ_f).",
            "Step 2 — Convert masses: m_i = 0.05 kg, m_w = 0.35 kg. Substitute: 0.05(336,000) + 0.05(4,200)θ_f = 0.35(4,200)(40 − θ_f).",
            "Step 3 — Fast algebraic trick: divide every term by 0.05 × 4,200 (= 210), noting 336,000 / 4,200 = 80: 80 + θ_f = 7(40 − θ_f) = 280 − 7θ_f.",
            "Step 4 — Solve: 8θ_f = 200 ⇒ θ_f = 25°C. Check: Gained = 16,800 + 5,250 = 22,050 J; Lost = 0.35 × 4,200 × 15 = 22,050 J ✓.",
            "Step 5 — (b) Condensing steam releases m_s L_v + m_s c_w (100 − 60) = C_total (60 − 20).",
            "Step 6 — Substitute m_s = 0.02 kg: 0.02 L_v + 0.02(4,200)(40) = 1,214 × 40 ⇒ 0.02 L_v + 3,360 = 48,560.",
            "Step 7 — 0.02 L_v = 45,200 ⇒ L_v = 45,200 / 0.02 = 2,260,000 J kg⁻¹ (2.26 × 10⁶ J kg⁻¹).",
          ),
        finalAnswer = "(a) θ_f = 25°C   |   (b) L_v = 2.26 × 10⁶ J kg⁻¹",
        examinerTrap =
          "Forgetting to warm melted ice (+m_i c_w θ_f) or forgetting to cool condensed steam (+m_s c_w (100 − θ_f)). Always verify heat lost = heat gained at the end!",
      ),
      WorkedExample(
        title = "Relative Humidity & Steady-State Window Conduction",
        examSource = "JAMB / WAEC-Style Two-Part Synthesis",
        problemStatement =
          "(a) On a humid Port Harcourt morning, room air is at 30°C (SVP = 32.0 mmHg) and dew begins forming on a chilled mirror at 24°C (SVP = 22.4 mmHg). Calculate the relative humidity. (b) An office window glass pane has area 1.5 m², thickness 5.0 mm, and thermal conductivity k = 0.80 W m⁻¹ K⁻¹. If outdoor air keeps its outer face at 36°C and AC keeps its inner face at 21°C, find the steady-state rate of heat conduction into the room.",
        steps =
          listOf(
            "Step 1 — (a) Identify numerator (SVP at dew point = 22.4 mmHg) and denominator (SVP at room temp = 32.0 mmHg).",
            "Step 2 — RH = (22.4 / 32.0) × 100% = 0.70 × 100% = 70%.",
            "Step 3 — (b) Convert thickness strictly to metres: L = 5.0 mm = 5.0 × 10⁻³ m = 0.005 m; Δθ = 36 − 21 = 15 K.",
            "Step 4 — Apply Fourier's steady-state formula: Q / t = k A Δθ / L = (0.80 × 1.5 × 15) / 0.005.",
            "Step 5 — Numerator = 18.0; divide by 0.005 (multiply by 200): Q / t = 3,600 W = 3.6 kW (explaining why large unshaded single-glazed glass walls overload air conditioners!).",
          ),
        finalAnswer = "(a) RH = 70%   |   (b) Q/t = 3,600 W (3.6 kW)",
        examinerTrap =
          "Dividing temperatures 24/30 = 80% instead of SVP values 22.4/32.0 = 70%, or leaving L = 5.0 mm without converting to 0.005 m!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A 1.0 kW (1,000 W) immersion heater is placed inside an aluminium pot of mass 0.40 kg (c_Al = 900 J kg⁻¹ K⁻¹) containing 0.80 kg of water (c_w = 4,200 J kg⁻¹ K⁻¹) at 25°C. Assuming negligible heat loss to the room, calculate the total heat required and the time taken to bring the water to 100°C and boil away 0.10 kg of it. (L_v = 2.26 × 10⁶ J kg⁻¹)",
      difficulty = "WAEC Paper 2 Standard",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1: Break total heat into THREE distinct parts — warming the water (0.80 kg), warming the aluminium pot (0.40 kg), and boiling ONLY 0.10 kg of the water!",
          "Hint 2: For the warming parts, Δθ = 100 − 25 = 75 K. For the boiling part, do NOT use 0.80 kg—only 0.10 kg changes state into steam.",
          "Hint 3: Once you sum Q_total = Q_water + Q_pot + Q_steam (in Joules), divide by P = 1,000 W to get time t in seconds, then convert to minutes and seconds.",
        ),
      expectedApproach =
        "Compute Q_water = m_w c_w Δθ, Q_pot = m_Al c_Al Δθ, and Q_steam = m_boiled L_v separately, sum to Q_total, and solve t = Q_total / P.",
      completeSolution =
        "1. Warm water (25°C → 100°C): Q₁ = 0.80 × 4,200 × 75 = 252,000 J (252 kJ).\n" +
          "2. Warm aluminium pot (25°C → 100°C): Q₂ = 0.40 × 900 × 75 = 27,000 J (27 kJ).\n" +
          "3. Boil away 0.10 kg of water at 100°C: Q₃ = 0.10 × 2,260,000 = 226,000 J (226 kJ).\n" +
          "4. Total thermal energy: Q_total = 252,000 + 27,000 + 226,000 = 505,000 J (505 kJ).\n" +
          "5. Heating time: t = Q_total / P = 505,000 / 1,000 = 505 s = 8 minutes 25 seconds.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Pot-in-Pot (Zeer) Evaporative Cooler in Northern Nigeria",
        industryDomain = "Agritech & Off-Grid Preservation",
        narrative =
          "Pioneered widely by Nigerian educator Mohammed Bah Abba, the pot-in-pot cooler places a smaller earthenware pot inside a larger porous clay pot, with wet sand packed in the gap. As water seeps outward through the porous clay and evaporates into dry Harmattan or Sahel air, escaping fast molecules absorb latent heat of vaporization (2.26 MJ kg⁻¹) from the inner chamber—extending tomato and pepper shelf life from 2 days to nearly 3 weeks without electricity!",
        examConnection =
          "Connects cooling by evaporation, surface area, dry low-RH air accelerating evaporation, and why the cooler works better in low-humidity Kano than saturated 90% RH coastal rainstorms.",
      ),
      RealLifeScenario(
        title = "Pressure Cooker vs Open Pot on Jos Plateau & Obudu",
        industryDomain = "Domestic Thermal Engineering",
        narrative =
          "Cooking dry honey beans in an open pot on the elevated Jos Plateau (~1,200 m above sea level) takes noticeably longer because lower atmospheric pressure drops water's boiling point to ~96°C. Sealing the beans inside a pressure cooker traps steam above the broth until pressure climbs near 1.8 atm, raising the boiling point to ~118°C and slashing cooking gas consumption by more than half.",
        examConnection =
          "Directly illustrates the boiling condition SVP = P_external and explains safety valves / rubber gaskets tested in JAMB & WAEC.",
      ),
      RealLifeScenario(
        title = "Vacuum Thermos Flask & Silver-Painted Petrol Tankers",
        industryDomain = "Insulation & Energy Transport",
        narrative =
          "Whether keeping hot kunu/tea piping hot on an early morning commute or keeping iced water chilled in gridlocked traffic, a Dewar vacuum flask combines evacuated double walls (zero conduction/convection), silvered inner glass (minimal infrared radiation), and a tight plastic/cork stopper (stops conduction, convection, and evaporation). Similarly, NNPC and independent fuel tankers are painted bright silver or white so solar radiation reflects off instead of vapourising volatile petrol.",
        examConnection =
          "Recurring WAEC Paper 2 diagram and short-essay topic pairing each physical layer with the exact mode of heat transfer it blocks.",
      ),
      RealLifeScenario(
        title = "Flat-Plate Solar Water Heaters for Clinics & Coastal Sea Breezes",
        industryDomain = "Renewable Energy & Meteorology",
        narrative =
          "Primary health centres in sunny belts across Abuja, Kaduna, and Enugu mount sloped flat-plate solar collectors for clean sterile hot water: a glass top admits short-wave sunlight while trapping re-emitted long-wave infrared (greenhouse effect), warming a dull-black copper absorber plate soldered to water tubes; heated water becomes less dense and rises automatically into an insulated overhead tank (thermosyphon convection). On a grander scale, coastal cities like Lagos enjoy daytime sea breezes because land warms faster than high-specific-heat ocean water.",
        examConnection =
          "Covers JAMB Sec. 13 solar collectors, greenhouse wavelength trapping, black-body absorption, conduction through copper, and fluid convection loops in one unified system.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Adding 273 converts a temperature change Δθ from °C to Kelvin (e.g., 20°C rise = 293 K rise).",
        whyStudentsBelieveIt = "Students over-apply the gas-law conversion T = θ + 273 to differences Δθ = θ₂ − θ₁.",
        correctUnderstanding = "One Celsius degree equals one Kelvin step: (θ₂ + 273) − (θ₁ + 273) = θ₂ − θ₁, so the 273 cancels completely! A 20°C rise is identically a 20 K rise.",
        avoidanceRule = "Add 273 ONLY for absolute temperature T (PV/T, Stefan's T⁴), NEVER for Δθ in Q = mcΔθ or ΔL = αLΔθ.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "During melting or boiling, the stove stops supplying heat because the thermometer stops rising.",
        whyStudentsBelieveIt = "Students equate 'heat entering' with 'temperature rising'.",
        correctUnderstanding = "Heat enters continuously on a flat plateau, but 100% of it goes into increasing intermolecular potential energy (breaking crystal/liquid bonds and doing expansion work) rather than average molecular kinetic energy.",
        avoidanceRule = "Always check the state: sloping segment = mcΔθ (KE changes); flat plateau = mL (PE changes, T constant).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Halving the volume of a closed vessel containing liquid water and saturated vapour doubles the vapour pressure.",
        whyStudentsBelieveIt = "Blindly applying Boyle's law (P₁V₁ = P₂V₂) to saturated vapours.",
        correctUnderstanding = "Boyle's law applies ONLY to fixed-mass dry/unsaturated gases. In a saturated vapour above its liquid, shrinking volume forces vapour to condense into liquid so pressure stays fixed at SVP(T)!",
        avoidanceRule = "Spot the word 'saturated' + 'constant temperature' + 'liquid present' → SVP stays UNCHANGED.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The vacuum inside a thermos flask stops heat loss by radiation, or dull black only absorbs well without emitting well.",
        whyStudentsBelieveIt = "Assuming vacuum blocks every kind of heat transfer, and thinking 'black keeps heat trapped'.",
        correctUnderstanding = "Electromagnetic infrared waves travel straight through vacuum at 3 × 10⁸ m s⁻¹! Silvered walls stop radiation; vacuum stops ONLY conduction and convection. By Kirchhoff's rule, dull black is BOTH the best absorber AND the best emitter.",
        avoidanceRule = "Match cleanly: Vacuum → Cond + Conv; Silvered faces → Radiation; Cork stopper → Cond + Conv + Evap.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Clinic Solar Water Heater & Vaccine Cold-Chain Thermal Audit",
      format = "Applied Thermal Engineering Brief (3 Quantitative & Design Checks)",
      nigerianScenario =
        "You are assisting a biomedical technician upgrading a primary health clinic outside Abuja. The clinic needs (1) a rooftop flat-plate solar collector heating 50 kg of water daily for maternity sterilisation, (2) passive ice-pack vaccine carrier boxes maintaining 0°C during power cuts and rural outreach trips, and (3) a verified material specification justifying every collector layer against WAEC heat-transfer principles.",
      stages =
        listOf(
          "Compute the daily thermal load Q = mcΔθ and heating duration for the 50 kg solar water heater tank.",
          "Calculate the latent-heat holdover time provided by 0.50 kg of dry 0°C ice packs buffering a vaccine box.",
          "Audit the flat-plate solar collector glass cover, dull-black copper absorber, rear fibreglass lagging, and elevated storage tank.",
        ),
      rubricCriteria =
        listOf(
          "Accurate conversion between Joules, megajoules, kilowatts, seconds, and hours/minutes.",
          "Proper separation of sensible heat (mcΔθ) for water warming from latent heat (mL_f) for vaccine buffering.",
          "Precise matching of conduction, convection, radiation, and greenhouse wavelength trapping to collector components.",
        ),
      modelResponse =
        "• Solar Thermal Load: Heating 50 kg of water from 24°C to 64°C (Δθ = 40 K) requires Q = 50 × 4,200 × 40 = 8,400,000 J = 8.4 MJ. With 2.0 kW (2,000 W) useful solar capture, heating time t = 8,400,000 / 2,000 = 4,200 s = 70 min (1 h 10 min).\n" +
          "• Vaccine Cold-Chain Holdover: 0.50 kg of ice at 0°C absorbs Q = m L_f = 0.50 × 336,000 = 168,000 J before fully melting at constant 0°C. With a steady heat leak of 4.0 W (4 J s⁻¹) through insulated walls, holdover time t = 168,000 / 4.0 = 42,000 s = 11 h 40 min.\n" +
          "• Collector Specification: Transparent glass transmits short-wavelength solar radiation and traps re-emitted long-wavelength far-IR (greenhouse effect) while stopping wind convection; dull-black absorber maximises radiation absorption; copper tubes conduct heat rapidly into water; fibreglass backing cuts downward conduction; elevated tank drives thermosyphon convection naturally without a pump.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_09_1",
            criterionTitle = "Solar Heater Thermal Load & Time",
            prompt =
              "The clinic's rooftop collector warms 50 kg of water (c = 4,200 J kg⁻¹ K⁻¹) from 24°C to 64°C at a useful thermal capture rate of 2.0 kW. Calculate the energy gained and time required.",
            options = listOf(
              "4.2 MJ in 35 minutes",
              "8.4 MJ in 70 minutes",
              "8.4 MJ in 42 minutes",
              "13.44 MJ in 112 minutes",
            ),
            correctIndex = 1,
            feedback = "Q = 50 × 4,200 × (64 − 24) = 8,400,000 J = 8.4 MJ; dividing by 2,000 W gives 4,200 s = 70 min (1 h 10 min).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_09_2",
            criterionTitle = "Vaccine Ice-Pack Latent Holdover",
            prompt =
              "An insulated vaccine carrier holds 0.50 kg of ice at 0°C (L_f = 3.36 × 10⁵ J kg⁻¹). If ambient heat leaks into the carrier at a steady rate of 4.0 W, how long can the ice keep the carrier pinned at 0°C before completely melting?",
            options = listOf(
              "4 h 40 min (16,800 s)",
              "8 h 20 min (30,000 s)",
              "11 h 40 min (42,000 s)",
              "23 h 20 min (84,000 s)",
            ),
            correctIndex = 2,
            feedback = "Q = m L_f = 0.50 × 336,000 = 168,000 J; t = 168,000 / 4.0 = 42,000 s = 11 h 40 min of constant 0°C protection.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_09_3",
            criterionTitle = "Flat-Plate Solar Collector Layer Audit",
            prompt =
              "Which component pairing correctly justifies how the clinic's flat-plate solar collector retains and transfers captured thermal energy?",
            options = listOf(
              "Shiny silver absorber plate (maximises emission) + open top (enhances wind convection)",
              "Transparent glass cover (traps long-wave IR via greenhouse effect) + dull-black copper absorber (high absorption & conduction) + rear insulation (cuts downward conduction)",
              "Plastic water pipes (highest conductivity) + storage tank placed below collector (forces hot water to sink)",
              "Double black glass cover (blocks visible sunlight) + vacuum pump on storage tank roof",
            ),
            correctIndex = 1,
            feedback = "Glass transmits short-wave sunlight while trapping re-emitted far-IR; dull-black copper absorbs and conducts heat efficiently; rear lagging stops conduction loss.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Calorimetry tracks energy conservation: sensible heat raises temperature (Q = mcΔθ, KE changes) while latent heat changes phase at constant temperature (Q = mL, PE changes). Boiling starts when SVP = P_ext; SVP depends ONLY on temperature. Heat travels by conduction (solids), convection (fluids), and infrared radiation (vacuum).",
      symbolLegend =
        listOf(
          "Q — Thermal energy transferred (J)",
          "c — Specific heat capacity (J kg⁻¹ K⁻¹); water = 4,200, ice = 2,100, Al ≈ 900, Cu ≈ 400",
          "C = mc — Heat capacity of whole object (J K⁻¹); water equivalent m_e = m_c c_c / c_w",
          "L_f, L_v — Specific latent heat (J kg⁻¹); ice L_f = 3.36 × 10⁵, steam L_v = 2.26 × 10⁶",
          "SVP — Saturated vapour pressure (mmHg or Pa); depends ONLY on T & liquid",
          "RH — Relative humidity = (SVP at dew point / SVP at air temp) × 100%",
          "k — Thermal conductivity (W m⁻¹ K⁻¹) in Q/t = k A (θ₂ − θ₁) / L",
        ),
      commonTraps =
        listOf(
          "Never add 273 to a temperature CHANGE Δθ (1°C step = 1 K step).",
          "Always convert mass to kg, time to seconds, power to Watts, thickness L to metres.",
          "In ice/steam mixtures, never forget melted-ice warming (+m_i c_w θ_f) or condensed-steam cooling (+m_s c_w (100 − θ_f)).",
          "Wet (unblotted) ice in Paper 3 UNDERESTIMATES L_f because extra water mass absorbs zero fusion heat.",
          "Saturated vapour above liquid does NOT obey Boyle's law — halving volume at constant T keeps SVP constant!",
          "Vacuum flask: vacuum blocks conduction & convection ONLY; silvered glass reflects radiation.",
        ),
      memoryAid =
        "SLOPE = mcΔθ (KE climbs) • FLAT = mL (PE climbs) • SALT & PRESSURE both widen water's liquid band (m.p. ↓, b.p. ↑) • SEA breeze = SUNNY day; LAND breeze = LATE night!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_09_1",
        topic = "Specific Heat Capacity",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Comprehension",
        question = "Which thermal property makes water especially effective as a coolant in automobile radiators?",
        options = listOf(
          "Low boiling point",
          "High specific heat capacity",
          "Low thermal conductivity",
          "Zero viscosity at high temperature",
        ),
        correctIndex = 1,
        hint = "Compare how many Joules 1 kg of water absorbs for each 1 K rise against metals or oils.",
        stepByStepSolution =
          "Water has an exceptionally high specific heat capacity (c = 4,200 J kg⁻¹ K⁻¹), allowing a relatively small mass circulating through the engine block to absorb massive thermal energy with only a modest temperature rise.",
        optionExplanations =
          listOf(
            "Incorrect — a low boiling point would cause premature boiling and dangerous vapour locks inside the engine.",
            "Correct — high c (4,200 J kg⁻¹ K⁻¹) lets water carry away huge heat loads per degree rise without overheating.",
            "Incorrect — low conductivity hinders heat pickup (circulation relies on forced convection to move heat away).",
            "Incorrect — water always retains finite viscosity; zero viscosity describes exotic superfluids near absolute zero.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 11 (Specific heat applications).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_2",
        topic = "Boiling & Pressure",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Comprehension",
        question = "Pure water boils at a temperature below 100°C near the summit of Mount Cameroon primarily because:",
        options = listOf(
          "Mountain air contains less oxygen",
          "Atmospheric pressure is lower at high altitude",
          "Acceleration due to gravity increases on mountains",
          "Specific heat capacity of water decreases with height",
        ),
        correctIndex = 1,
        hint = "Recall the exact physical condition for boiling: SVP = P_external.",
        stepByStepSolution =
          "A liquid boils when its saturated vapour pressure equals the external atmospheric pressure. At high altitude, atmospheric pressure drops below 760 mmHg, so water's SVP matches ambient pressure at a temperature below 100°C.",
        waecMarkingScheme = "A1: Lower atmospheric pressure at altitude reduces boiling point.",
        optionExplanations =
          listOf(
            "Incorrect — boiling depends on total ambient pressure over the liquid surface, not oxygen percentage.",
            "Correct — lower ambient pressure allows vapour bubbles to form at a lower SVP, hence lower boiling temperature.",
            "Incorrect — gravity actually decreases slightly with altitude, and pressure drop is the governing cause.",
            "Incorrect — specific heat capacity is a molecular property of water unaffected by altitude.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. II (Pressure effects on boiling).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_3",
        topic = "Latent Heat of Vaporization",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Comprehension",
        question = "Why does 1 g of steam at 100°C cause a far more severe burn to human skin than 1 g of boiling water at 100°C?",
        options = listOf(
          "Steam has a higher temperature than 100°C",
          "Steam releases its large latent heat of vaporization upon condensing on the skin",
          "Steam has a much higher specific heat capacity than liquid water",
          "Boiling water cannot conduct heat onto skin tissue",
        ),
        correctIndex = 1,
        hint = "Compare the heat released by 1 g condensing at 100°C (2,260 J) with cooling 1 g from 100°C to 37°C (~265 J).",
        stepByStepSolution =
          "Before cooling from 100°C to skin temperature (37°C), 1 g of steam must first condense into liquid water at 100°C—dumping an extra 2,260 J of latent heat of vaporization (L_v = 2.26 × 10⁶ J kg⁻¹) directly into the skin, nearly 9 times the cooling heat alone!",
        optionExplanations =
          listOf(
            "Incorrect — both are explicitly stated to be at the EXACT same temperature (100°C).",
            "Correct — condensing steam releases huge hidden L_v (2.26 MJ kg⁻¹) before cooling down just like 100°C water.",
            "Incorrect — steam actually has a LOWER specific heat capacity (~2,000 J kg⁻¹ K⁻¹) than liquid water (4,200 J kg⁻¹ K⁻¹).",
            "Incorrect — hot water readily transfers heat to skin and still causes serious scalds, just less energy per gram than steam.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 12 (Latent heat of vaporization).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_4",
        topic = "Vacuum Flask & Radiation",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Recall",
        question = "In a thermos (vacuum) flask, heat transfer specifically by RADIATION is minimized primarily by the:",
        options = listOf(
          "Evacuated space between the double walls",
          "Silvered inner surfaces of the glass walls",
          "Insulating cork or plastic stopper",
          "Rubber ring pad at the base",
        ),
        correctIndex = 1,
        hint = "Remember: infrared radiation crosses empty vacuum effortlessly!",
        stepByStepSolution =
          "Polished silvered glass walls are poor emitters and excellent reflectors of infrared electromagnetic waves, minimizing radiative transfer across the evacuated gap.",
        waecMarkingScheme = "A1: Silvered surfaces of the double-walled glass vessel.",
        optionExplanations =
          listOf(
            "Incorrect — vacuum eliminates conduction and convection ONLY; infrared radiation travels straight through vacuum!",
            "Correct — shiny silvered walls reflect infrared waves and emit negligibly, minimizing radiation.",
            "Incorrect — the stopper reduces conduction, prevents air convection currents, and stops evaporation at the mouth.",
            "Incorrect — cork/rubber support pads reduce conduction between the glass vessel and outer casing.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. II (Vacuum flask insulation).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_5",
        topic = "Calorimetry Calculation",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        question = "How much thermal energy is required to raise the temperature of 2.0 kg of aluminium (c = 900 J kg⁻¹ K⁻¹) from 20°C to 70°C?",
        options = listOf("36 kJ", "90 kJ", "126 kJ", "180 kJ"),
        correctIndex = 1,
        hint = "Apply Q = m c (θ₂ − θ₁) and express the answer in kilojoules.",
        stepByStepSolution =
          "Δθ = 70 − 20 = 50 K. Therefore Q = m c Δθ = 2.0 × 900 × 50 = 90,000 J = 90 kJ.",
        optionExplanations =
          listOf(
            "Incorrect — 2.0 × 900 × 20 = 36 kJ multiplies by the initial temperature 20°C instead of Δθ = 50°C.",
            "Correct — Q = 2.0 × 900 × (70 − 20) = 90,000 J = 90 kJ.",
            "Incorrect — 2.0 × 900 × 70 = 126 kJ uses final temperature 70°C without subtracting 20°C.",
            "Incorrect — doubles the correct energy (forgets to take difference properly or multiplies by 2 twice).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 11 (Q = mcΔθ calculations).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_6",
        topic = "Evaporation Factors",
        examType = "NECO",
        year = 2020,
        cognitiveLevel = "Comprehension",
        question = "Which environmental change SLOWS down the net rate of evaporation from an open tray of water?",
        options = listOf(
          "Increased wind speed blowing across the surface",
          "Higher liquid temperature",
          "Higher relative humidity of surrounding air",
          "Transferring the water into a wider, shallower tray",
        ),
        correctIndex = 2,
        hint = "When air above a liquid is already nearly saturated, many vapour molecules return to the liquid.",
        stepByStepSolution =
          "Evaporation slows when surrounding air has high relative humidity because the rate of vapour condensation back into the water nearly equals the rate of molecular escape.",
        optionExplanations =
          listOf(
            "Incorrect — wind sweeps away freshly escaped vapour molecules, speeding up net evaporation.",
            "Incorrect — higher temperature raises the fraction of fast surface molecules able to escape, increasing evaporation.",
            "Correct — damp, high-humidity air boosts back-condensation and sharply reduces net evaporation rate.",
            "Incorrect — a wider surface exposes more molecules to the air simultaneously, accelerating evaporation.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned with SSCE Thermal Physics (Factors affecting evaporation).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_7",
        topic = "Mechanical Equivalent of Heat",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        question = "Water falls freely through a vertical height of 126 m down a cliff. Assuming all its potential energy converts into heat retained by the water, calculate the temperature rise at the base. (g = 10 m s⁻², c = 4,200 J kg⁻¹ K⁻¹)",
        options = listOf("0.03°C", "0.30°C", "1.26°C", "3.00°C"),
        correctIndex = 1,
        hint = "Write mgh = mcΔθ and cancel mass m.",
        stepByStepSolution =
          "By conservation of energy: m g h = m c Δθ ⇒ Δθ = g h / c = (10 × 126) / 4,200 = 1,260 / 4,200 = 0.30 K = 0.30°C.",
        optionExplanations =
          listOf(
            "Incorrect — omits g = 10 m s⁻² (computes 126 / 4,200 = 0.03°C).",
            "Correct — Δθ = (10 × 126) / 4,200 = 0.30°C (mass cancels identically).",
            "Incorrect — divides 1,260 by 1,000 instead of 4,200.",
            "Incorrect — decimal-place shift multiplying 0.30 by 10.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 11 (Mechanical energy to heat).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_8",
        topic = "Method of Mixtures",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Application",
        question = "0.20 kg of an oil (c = 2,100 J kg⁻¹ K⁻¹) at 80°C is thoroughly mixed with 0.30 kg of water (c = 4,200 J kg⁻¹ K⁻¹) at 20°C in a well-insulated vessel of negligible heat capacity. Calculate the final steady temperature of the mixture.",
        options = listOf("30°C", "35°C", "44°C", "50°C"),
        correctIndex = 1,
        hint = "Set 0.20 × 2,100 × (80 − θ) = 0.30 × 4,200 × (θ − 20).",
        stepByStepSolution =
          "Heat capacity of oil = 0.20 × 2,100 = 420 J K⁻¹. Heat capacity of water = 0.30 × 4,200 = 1,260 J K⁻¹. Notice 1,260 / 420 = 3. Thus 80 − θ = 3(θ − 20) = 3θ − 60 ⇒ 4θ = 140 ⇒ θ = 35°C.",
        waecMarkingScheme = "M1: Equating heat lost to heat gained; M1: Correct substitution; A1: 35°C.",
        optionExplanations =
          listOf(
            "Incorrect — results from treating the heat capacity ratio as 5:1 instead of 3:1.",
            "Correct — check: 420(80 − 35) = 18,900 J lost equals 1,260(35 − 20) = 18,900 J gained.",
            "Incorrect — uses mass ratio 0.20 : 0.30 alone while forgetting water has DOUBLE the specific heat of oil!",
            "Incorrect — takes the unweighted mean (80 + 20)/2 = 50°C.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Sec. II (Method of mixtures calorimetry).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_9",
        topic = "Saturated Vapour Pressure",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Analysis",
        question = "A sealed cylinder fitted with a piston contains liquid water in equilibrium with its saturated vapour at 35°C, where SVP = 42 mmHg. The piston slowly compresses the vapour space to ONE-THIRD of its original volume at constant 35°C, with liquid water remaining. What is the new vapour pressure?",
        options = listOf("14 mmHg", "42 mmHg", "84 mmHg", "126 mmHg"),
        correctIndex = 1,
        hint = "Does SVP change when volume shrinks at constant temperature while liquid is present?",
        stepByStepSolution =
          "Saturated vapour in dynamic equilibrium with its own liquid does NOT obey Boyle's law. Compressing the volume to one-third at constant 35°C causes two-thirds of the vapour to condense back into liquid, holding the vapour pressure unchanged at exactly 42 mmHg.",
        optionExplanations =
          listOf(
            "Incorrect — divides 42 by 3, reversing even Boyle's law.",
            "Correct — SVP depends ONLY on temperature and nature of the liquid; it is independent of volume while liquid remains.",
            "Incorrect — doubles the pressure with no physical justification.",
            "Incorrect — classic Boyle's law trap (3 × 42 = 126 mmHg), which holds ONLY for dry/unsaturated gases!",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 12 (Saturated vs unsaturated vapour).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_10",
        topic = "Heating Curve & Latent Heat",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.HEATING_CURVE_LATENT,
        question = "The heating curve above shows temperature θ against heat energy supplied Q for 0.50 kg of pure ice initially at −20°C. Using plateau BC (21 kJ to 189 kJ at 0°C), calculate the specific latent heat of fusion L_f of ice.",
        options = listOf(
          "1.68 × 10⁵ J kg⁻¹",
          "3.36 × 10⁵ J kg⁻¹",
          "3.78 × 10⁵ J kg⁻¹",
          "4.20 × 10⁵ J kg⁻¹",
        ),
        correctIndex = 1,
        hint = "First subtract the start of the plateau from the end: ΔQ_BC = 189 kJ − 21 kJ, then divide by mass 0.50 kg!",
        stepByStepSolution =
          "From the graph, melting occurs along flat segment BC at 0°C.\nHeat absorbed during melting: ΔQ_BC = 189 kJ − 21 kJ = 168 kJ = 168,000 J.\nSpecific latent heat of fusion: L_f = ΔQ_BC / m = 168,000 / 0.50 = 336,000 J kg⁻¹ = 3.36 × 10⁵ J kg⁻¹.",
        waecMarkingScheme = "B1: ΔQ_BC = 189 − 21 = 168 kJ; M1: L_f = 168,000 / 0.50; A1: 3.36 × 10⁵ J kg⁻¹.",
        optionExplanations =
          listOf(
            "Incorrect — forgets to divide 168 kJ by mass 0.50 kg (treats m = 1 kg).",
            "Correct — (189 − 21) kJ = 168,000 J; dividing by 0.50 kg gives 3.36 × 10⁵ J kg⁻¹.",
            "Incorrect — uses cumulative reading 189 kJ without subtracting the 21 kJ spent warming ice from −20°C to 0°C!",
            "Incorrect — uses segment CD (399 − 189 = 210 kJ ÷ 0.50 = 4.20 × 10⁵), which is liquid warming, NOT melting!",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned with WAEC Sec. II (Heating curves & latent heat).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_11",
        topic = "Relative Humidity",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Application",
        question = "On a certain day when air temperature is 30°C (SVP = 32.0 mmHg), dew just begins to form on a cooled metallic can when its temperature falls to 21.5°C (SVP = 19.2 mmHg). What is the relative humidity of the air?",
        options = listOf("40.0%", "60.0%", "71.7%", "80.0%"),
        correctIndex = 1,
        hint = "RH = (SVP at dew point ÷ SVP at air temperature) × 100%.",
        stepByStepSolution =
          "RH = (SVP at 21.5°C / SVP at 30°C) × 100% = (19.2 / 32.0) × 100% = (192 / 320) × 100% = (3 / 5) × 100% = 60.0%.",
        optionExplanations =
          listOf(
            "Incorrect — computes the saturation deficit (32.0 − 19.2) / 32.0 = 40.0% instead of relative humidity.",
            "Correct — 19.2 / 32.0 = 0.60, giving 60.0% relative humidity.",
            "Incorrect — divides the temperatures directly: 21.5 / 30 × 100% = 71.7% (invalid — SVP is non-linear with T!).",
            "Incorrect — arithmetic misestimation of 19.2 / 32.0.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 12 (Dew point & relative humidity).",
      ),
      PracticeQuestion(
        id = "ex_phy_09_12",
        topic = "WAEC Paper 3 Error Analysis",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Synthesis",
        question = "In a Paper 3 method-of-mixtures experiment to measure the specific latent heat of fusion L_f of ice, a student adds WET (unblotted) ice directly from a melting dish into warm water. How does this error affect the calculated value of L_f?",
        options = listOf(
          "No effect, because the adhering water is also at 0°C",
          "L_f is OVERESTIMATED because wet ice absorbs extra heat when melting",
          "L_f is UNDERESTIMATED because the adhering liquid water adds to measured mass without absorbing latent heat of fusion",
          "L_f becomes negative because the water cools below 0°C",
        ),
        correctIndex = 2,
        hint = "Ask: does already-melted 0°C water stuck to the ice cube absorb L_f? Does it still get weighed as 'm_ice'?",
        stepByStepSolution =
          "Let m_measured = m_true_ice + m_wet_water. Only m_true_ice absorbs fusion heat L_f, although ALL of m_measured warms from 0°C to θ_f. The actual equation is m_true_ice L_f + m_measured c_w θ_f = Q_lost. Dividing by the inflated m_measured yields L_calc = (m_true_ice / m_measured) × L_f < L_f — so L_f is UNDERESTIMATED. That is why ice MUST be dried gently with blotting/filter paper!",
        waecMarkingScheme = "A1: Underestimated (smaller than true value); B1: Adhering 0°C water increases mass measured without absorbing latent heat of fusion.",
        optionExplanations =
          listOf(
            "Incorrect — even at 0°C, liquid water has already melted and absorbs ZERO latent heat of fusion.",
            "Incorrect — reverses the error direction; dividing by a larger denominator m_measured shrinks calculated L_f.",
            "Correct — measured mass is inflated by pre-melted water that skips fusion, yielding a smaller (underestimated) L_f.",
            "Incorrect — warm water dropping to an equilibrium θ_f > 0°C cannot cool below 0°C by mixing with 0°C ice.",
          ),
        sourceBasis = "Original WAEC Paper 3-style item aligned with WAEC Practical Calorimetry precautions.",
      ),
    )
}
