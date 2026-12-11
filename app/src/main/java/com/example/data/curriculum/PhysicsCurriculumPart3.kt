package com.example.data.curriculum

object PhysicsCurriculumPart3 {

  val module5: CourseModule =
    CourseModule(
      id = "phys_mod_5",
      subjectId = "physics",
      indexLabel = "Module 05",
      title = "Electromagnetism, AC Circuits, Quantum & Nuclear Physics",
      summary = "Master magnetic forces, Faraday induction, transformers, RLC AC resonance, semiconductors, photoelectric effect & radioactivity.",
      lessons =
        listOf(
          PhysicsTopic14EmAc.lesson,
          PhysicsTopic15Quantum.lesson,
          PhysicsTopic16Nuclear.lesson,
        ),
    )

  val pastQuestions: List<PracticeQuestion> =
    listOf(
      PracticeQuestion("pq_phy_25_1", "Projectiles", "JAMB", 2025, "A ball is projected horizontally from a 45 m cliff at 20 m/s (g = 10 m/s²). How far from the cliff base does it land?", listOf("30 m", "45 m", "60 m", "90 m"), 2, "Find fall time t from 45 = ½(10)t², then x = 20t.", "t = √(90/10) = 3 s => x = 20 × 3 = 60 m."),
      PracticeQuestion("pq_phy_25_2", "Circuits", "WAEC", 2025, "Three 12 Ω resistors wired in parallel give a total effective resistance of:", listOf("4 Ω", "6 Ω", "12 Ω", "36 Ω"), 0, "Divide 12 Ω by 3 equal branches.", "R_eq = 12 / 3 = 4.0 Ω.", "A1: 4 Ω."),
      PracticeQuestion("pq_phy_24_1", "SHM", "JAMB", 2024, "If a pendulum clock ticks accurately on Earth (g = 9.8 m/s²), carrying it to the Moon (g = 1.6 m/s²) makes the clock:", listOf("Run faster", "Run slower (lose time)", "Keep exact time", "Stop oscillating"), 1, "T = 2π√(L/g) increases when g drops.", "Smaller g makes period T much longer so the clock ticks slower."),
      PracticeQuestion("pq_phy_24_2", "Optics", "WAEC", 2024, "Which optical instrument uses two convex lenses to form a magnified, inverted image of distant stars?", listOf("Simple magnifier", "Astronomical telescope", "Periscope", "Slide projector"), 1, "Objective forms small real image; eyepiece magnifies it.", "Astronomical refracting telescope uses objective + eyepiece convex lenses.", "A1: Astronomical telescope."),
      PracticeQuestion("pq_phy_23_1", "Equilibrium", "JAMB", 2023, "A uniform beam 4 m long weighing 200 N is pivoted at its center. A 300 N weight sits 1 m left of center. Where must a 150 N weight sit on the right to balance?", listOf("1.0 m", "1.5 m", "2.0 m", "2.5 m"), 2, "300 × 1 = 150 × d.", "d = 300 / 150 = 2.0 m from pivot."),
      PracticeQuestion("pq_phy_23_2", "Heat Capacity", "WAEC", 2023, "2 kg of metal cools from 90°C to 40°C while releasing 40,000 J. Find its specific heat capacity.", listOf("200 J/kg·K", "400 J/kg·K", "800 J/kg·K", "1,000 J/kg·K"), 1, "c = Q / (m Δθ).", "c = 40,000 / (2 × 50) = 400 J/kg·K.", "M1: 40000/(2×50); A1: 400 J/kg·K."),
      PracticeQuestion("pq_phy_22_1", "Fluid Pressure", "JAMB", 2022, "Calculate the gauge pressure at the bottom of a kerosene tank 2.5 m deep (ρ = 800 kg/m³, g = 10 m/s²).", listOf("2,000 Pa", "20,000 Pa", "25,000 Pa", "80,000 Pa"), 1, "P = h ρ g.", "P = 2.5 × 800 × 10 = 20,000 Pa."),
      PracticeQuestion("pq_phy_22_2", "Sound Harmonics", "WAEC", 2022, "Which note series is produced by an organ pipe CLOSED at one end?", listOf("Even harmonics only", "Odd harmonics only", "All whole-number harmonics", "Sub-harmonics"), 1, "Node at closed end, antinode at open end.", "Closed pipes resonate only at f₀, 3f₀, 5f₀ (odd harmonics).", "A1: Odd harmonics only."),
      PracticeQuestion("pq_phy_21_1", "Magnetism", "JAMB", 2021, "Heating a steel bar magnet above its Curie temperature or dropping it repeatedly:", listOf("Strengthens poles", "Demagnetizes it", "Reverses poles", "Makes it diamagnetic"), 1, "Heat/hammering scrambles aligned magnetic domains.", "Thermal agitation randomizes magnetic domain alignment."),
      PracticeQuestion("pq_phy_21_2", "Capacitors", "WAEC", 2021, "Two capacitors of 6 μF each are joined in PARALLEL across 10 V. Find total charge stored.", listOf("30 μC", "60 μC", "120 μC", "600 μC"), 2, "C_p = 6 + 6 = 12 μF; Q = C V.", "Q = 12 μF × 10 V = 120 μC.", "M1: C=12 μF; A1: 120 μC."),
      PracticeQuestion("pq_phy_20_1", "Transformers", "JAMB", 2020, "A transformer has 500 primary turns and 2,000 secondary turns. What output voltage comes from 120 V AC input?", listOf("30 V", "240 V", "480 V", "600 V"), 2, "V_s = V_p × (N_s / N_p).", "V_s = 120 × (2000/500) = 120 × 4 = 480 V."),
      PracticeQuestion("pq_phy_20_2", "Work & Machines", "WAEC", 2020, "An effort of 60 N raises a 180 N load using a machine of Velocity Ratio 4. Find Efficiency.", listOf("25%", "50%", "75%", "80%"), 2, "MA = 180/60 = 3; Eff = (3/4)×100%.", "Efficiency = 75%.", "M1: MA=3; A1: 75%."),
      PracticeQuestion("pq_phy_19_1", "Gas Laws", "JAMB", 2019, "A sealed rigid steel tank of gas is heated from 27°C to 327°C. Pressure becomes:", listOf("Half", "Double", "Triple", "Four times"), 1, "Convert 27°C→300 K and 327°C→600 K.", "T doubles in Kelvin -> P doubles."),
      PracticeQuestion("pq_phy_19_2", "Optics Refraction", "WAEC", 2019, "What causes a straight ruler dipped obliquely into clear water to appear bent at the surface?", listOf("Dispersion", "Refraction of light", "Interference", "Diffraction"), 1, "Speed change bends light leaving water.", "Light from submerged part refracts away from normal into air.", "A1: Refraction."),
      PracticeQuestion("pq_phy_18_1", "Radioactivity", "JAMB", 2018, "Which of these cannot be altered by extreme temperature, pressure, or chemical combination?", listOf("Reaction rate", "Radioactive half-life", "Gas pressure", "Electrical conductivity"), 1, "Decay happens deep inside the shielded nucleus.", "Half-life is a purely nuclear constant."),
      PracticeQuestion("pq_phy_18_2", "Kinetic Energy", "WAEC", 2018, "A 3 kg stone falls 20 m from rest (g = 10 m/s²). What kinetic energy does it strike ground with?", listOf("60 J", "300 J", "600 J", "1,200 J"), 2, "All initial mgh converts to KE.", "KE = mgh = 3 × 10 × 20 = 600 J.", "A1: 600 J."),
      PracticeQuestion("pq_phy_26_1", "Circular Motion", "JAMB", 2025, "A satellite orbits Earth steadily at constant speed. Which statement is true?", listOf("Acceleration is zero", "Net force points radially inward toward Earth's center", "Momentum is constant", "Centripetal force does positive work"), 1, "Direction changes constantly toward the circle center.", "Gravity pulls radially inward providing centripetal acceleration."),
      PracticeQuestion("pq_phy_26_2", "Photoelectric Effect", "WAEC", 2025, "The minimum frequency of light needed to eject electrons from a given metal surface is its:", listOf("Resonance frequency", "Fundamental frequency", "Threshold frequency", "Cut-off wavelength"), 2, "Corresponds to Work Function Φ = h f₀.", "Threshold frequency f₀.", "A1: Threshold frequency."),
      PracticeQuestion("pq_phy_24_3", "Dimensions", "JAMB", 2024, "Which physical quantity is dimensionless?", listOf("Force", "Refractive index", "Momentum", "Pressure"), 1, "Ratio of speed c in vacuum to speed v in medium.", "Refractive index n = c/v cancels all units."),
      PracticeQuestion("pq_phy_23_3", "Current Electricity", "WAEC", 2023, "A 60 W, 240 V lamp operates at normal rating. Calculate filament resistance.", listOf("4 Ω", "16 Ω", "960 Ω", "14,400 Ω"), 2, "R = V² / P.", "R = 240² / 60 = 57,600 / 60 = 960 Ω.", "M1: 240²/60; A1: 960 Ω."),
      PracticeQuestion("pq_phy_22_3", "Conduction", "JAMB", 2022, "Why does a tile floor feel colder to bare feet than a wooden rug at the same room temperature?", listOf("Tiles are actually colder", "Tiles conduct heat out of warm feet much faster than wood", "Wood radiates infrared heat", "Tiles evaporate moisture"), 1, "Thermal conductivity of ceramic beats wood.", "High thermal conductivity draws body heat away rapidly."),
      PracticeQuestion("pq_phy_21_3", "Electric Energy", "WAEC", 2021, "How much charge flows when a 2.5 A current runs for 4 minutes?", listOf("10 C", "100 C", "600 C", "1,000 C"), 2, "Q = I × t (convert 4 min to 240 s).", "Q = 2.5 × 240 = 600 C.", "M1: 2.5×240; A1: 600 C."),
      PracticeQuestion("pq_phy_19_3", "Electrostatics", "JAMB", 2019, "If charge +Q is moved perpendicular to an electric field line between equipotential points, work done is:", listOf("Positive maximum", "Negative", "Zero", "Infinite"), 2, "Equipotential means ΔV = 0.", "W = q ΔV = 0 J."),
      PracticeQuestion("pq_phy_18_3", "Electromagnetism", "WAEC", 2018, "Which device converts mechanical rotational energy directly into electrical energy?", listOf("Electric motor", "Transformer", "Dynamo / Generator", "Ammeter"), 2, "Coils spin inside a magnet via electromagnetic induction.", "A generator / dynamo.", "A1: Generator (Dynamo)."),
    )
}
