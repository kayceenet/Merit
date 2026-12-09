package com.example.data.curriculum

object PhysicsCurriculum {

  val track: SubjectTrack by lazy {
    SubjectTrack(
      id = "physics",
      title = "Physics Specialization",
      shortName = "Physics",
      subtitle = "16 Zero-to-A1 lessons covering Mechanics, Heat, Waves, Optics, Circuits & Nuclear Physics",
      modules = module1And2 + PhysicsCurriculumPart2.module3And4 + listOf(PhysicsCurriculumPart3.module5),
      pastQuestions = PhysicsCurriculumPart3.pastQuestions,
    )
  }

  val module1And2: List<CourseModule> =
    listOf(
      CourseModule(
        id = "phys_mod_1",
        subjectId = "physics",
        indexLabel = "Module 01",
        title = "Measurements, Vectors & Motion from Scratch",
        summary = "Start from zero: SI units, reading vernier/micrometers, arrows (vectors), motion graphs, projectiles, and Newton's laws.",
        lessons =
          listOf(
            PhysicsTopic01Units.lesson,
            PhysicsTopic02Vectors.lesson,
            PhysicsTopic03Kinematics.lesson,
            Lesson(
              id = "phys_04_newton_equilibrium",
              moduleId = "phys_mod_1",
              subjectId = "physics",
              title = "Newton's Laws, Momentum & Equilibrium",
              durationMinutes = 20,
              syllabusTag = "JAMB Sec. 2.4–2.6 • WAEC Forces & Moments",
              learningOutcomes =
                listOf(
                  "Apply Newton's 3 laws and conservation of linear momentum to collisions.",
                  "Solve balanced see-saw beam problems using clockwise = anticlockwise moments.",
                  "Identify stable, unstable, and neutral equilibrium centers of gravity.",
                ),
              concepts =
                listOf(
                  ConceptBlock(
                    heading = "Newton's Laws & Why Seatbelts Matter (Momentum)",
                    explanation =
                      "Objects are stubborn—a rolling ball keeps rolling unless friction stops it (1st Law: Inertia). Push a light shopping cart vs a heavy truck with the same push: the lighter one shoots forward faster (2nd Law: F = ma). When a cannon fires a cannonball forward, the cannon kicks backward equally hard (3rd Law & Momentum Conservation)!",
                    keyFormula = "F = ma = \\frac{m(v - u)}{t}   |   m_1 u_1 + m_2 u_2 = m_1 v_1 + m_2 v_2",
                    examTip =
                      "Momentum is ALWAYS conserved in explosions & collisions with no outside push, even when objects stick together!",
                  ),
                  ConceptBlock(
                    heading = "Equilibrium: No Sliding AND No Tipping Over",
                    explanation =
                      "Try sitting on a see-saw with an older cousin: you sit farther from the pivot to balance their heavier weight! That turning effect is Moment = Force × perpendicular distance. For total equilibrium, total Up force = Down force AND Sum of Clockwise Moments = Sum of Anticlockwise Moments.",
                    keyFormula = "\\Sigma F = 0   \\quad\\text{AND}\\quad   \\Sigma(\\text{Clockwise Moments}) = \\Sigma(\\text{Anticlockwise Moments})",
                    examTip =
                      "Uniform metre rules balance weight W right at the 50.0 cm midpoint! Wide bases and low centers of gravity make racing cars stable.",
                  ),
                ),
              workedExamples =
                listOf(
                  WorkedExample(
                    title = "Inelastic Coupling of Two Railway Wagons",
                    examSource = "JAMB UTME-Style Worked Problem",
                    problemStatement =
                      "A 4,000 kg truck moving at 6 m/s collides and sticks to a stationary 2,000 kg car. Find their shared speed afterward.",
                    steps =
                      listOf(
                        "Step 1 — Momentum before = (4,000 × 6) + (2,000 × 0) = 24,000 kg·m/s.",
                        "Step 2 — Combined mass = 4,000 + 2,000 = 6,000 kg.",
                        "Step 3 — v = 24,000 / 6,000 = 4.0 m/s.",
                      ),
                    finalAnswer = "4.0 m/s",
                    examinerTrap = "Don't equate kinetic energy in sticky (inelastic) collisions—some energy turns into crash heat and sound!",
                  ),
                  WorkedExample(
                    title = "Finding Unknown Weight on a Uniform Metre Rule",
                    examSource = "WAEC WASSCE-Style Worked Problem",
                    problemStatement =
                      "A uniform metre rule balances at the 40 cm mark when a 60 N mass hangs at the 10 cm mark. Find the weight W of the rule.",
                    steps =
                      listOf(
                        "Step 1 — Weight W of uniform rule acts at 50 cm (distance from pivot 40 cm = 10 cm clockwise).",
                        "Step 2 — 60 N hangs at 10 cm (distance from pivot 40 cm = 30 cm anticlockwise).",
                        "Step 3 — W × 10 = 60 × 30 => W = 1,800 / 10 = 180 N.",
                      ),
                    finalAnswer = "180 N",
                    examinerTrap = "Always measure distances FROM THE PIVOT, not from the 0 cm end of the ruler!",
                  ),
                ),
              scenarios =
                listOf(
                  RealLifeScenario(
                    title = "Car Crumple Zones & Airbags",
                    industryDomain = "Automotive Safety",
                    narrative =
                      "Airbags lengthen crash impact time t in F = Δp / t, drastically shrinking force F on the passenger's head.",
                    examConnection = "Explains impulse-momentum questions in WAEC/JAMB.",
                  ),
                ),
              labType = PracticalLabType.TORQUE_MACHINES_LAB,
              labBrief =
                "Balance the virtual lever beam below: move left and right masses and distances from the pivot until CW = ACW torque!",
              exercises =
                listOf(
                  PracticeQuestion(
                    id = "ex_phy_04_1",
                    topic = "Newton's Laws",
                    examType = "JAMB",
                    year = 2024,
                    question = "A 5 kg mass accelerates at 3 m/s² across a frictionless ice sheet. What net horizontal force acts on it?",
                    options = listOf("1.67 N", "8 N", "15 N", "45 N"),
                    correctIndex = 2,
                    hint = "Use F = ma.",
                    stepByStepSolution = "F = 5 × 3 = 15 N.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_04_2",
                    topic = "Recoil Momentum",
                    examType = "WAEC",
                    year = 2023,
                    question = "A 4 kg rifle fires a 0.02 kg bullet forward at 400 m/s. Find the rifle's recoil speed.",
                    options = listOf("0.5 m/s", "2.0 m/s", "4.0 m/s", "8.0 m/s"),
                    correctIndex = 1,
                    hint = "m_rifle v_rifle = m_bullet v_bullet.",
                    stepByStepSolution = "4 × v = 0.02 × 400 = 8 => v = 8 / 4 = 2.0 m/s.",
                    waecMarkingScheme = "M1: 4v = 8; A1: 2.0 m/s.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_04_3",
                    topic = "Moments",
                    examType = "JAMB",
                    year = 2022,
                    question = "A 30 N force is applied 0.4 m perpendicularly from a door hinge. Calculate the moment about the hinge.",
                    options = listOf("7.5 N·m", "12 N·m", "30.4 N·m", "75 N·m"),
                    correctIndex = 1,
                    hint = "Moment = Force × perpendicular distance.",
                    stepByStepSolution = "M = 30 × 0.4 = 12 N·m.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_04_4",
                    topic = "Stability",
                    examType = "WAEC",
                    year = 2021,
                    question = "A cone resting sideways on its curved slant surface is in:",
                    options = listOf("Stable equilibrium", "Unstable equilibrium", "Neutral equilibrium", "Dynamic imbalance"),
                    correctIndex = 2,
                    hint = "Does rolling it change the height of its center of gravity?",
                    stepByStepSolution = "Rolling a cone on its side keeps center-of-gravity height constant -> Neutral equilibrium.",
                    waecMarkingScheme = "A1: Neutral equilibrium.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_04_5",
                    topic = "Impulse",
                    examType = "JAMB",
                    year = 2025,
                    question = "A football of mass 0.5 kg initially at rest is kicked to 24 m/s in 0.04 s. Find the average kicking force.",
                    options = listOf("12 N", "120 N", "300 N", "600 N"),
                    correctIndex = 2,
                    hint = "F = m(v − u) / t.",
                    stepByStepSolution = "F = 0.5 × 24 / 0.04 = 12 / 0.04 = 300 N.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_04_6",
                    topic = "Couple",
                    examType = "NECO",
                    year = 2020,
                    question = "Two equal, opposite parallel forces separated by distance d form a:",
                    options = listOf("Resultant force", "Couple", "Centroid", "Upthrust"),
                    correctIndex = 1,
                    hint = "Used when turning a car steering wheel or water tap.",
                    stepByStepSolution = "Two equal opposite parallel forces not along the same line produce pure rotation called a Couple (Torque = F × d).",
                  ),
                ),
            ),
          ),
      ),
      CourseModule(
        id = "phys_mod_2",
        subjectId = "physics",
        indexLabel = "Module 02",
        title = "Work, Energy, Machines, SHM & Fluid Statics",
        summary = "Master energy conservation, levers/pulleys/inclines, simple harmonic oscillation, and fluid pressure/upthrust.",
        lessons =
          listOf(
            Lesson(
              id = "phys_05_work_machines",
              moduleId = "phys_mod_2",
              subjectId = "physics",
              title = "Work, Energy, Power & Simple Machines",
              durationMinutes = 20,
              syllabusTag = "JAMB Sec. 3.1–3.4 • WAEC Machines",
              learningOutcomes =
                listOf(
                  "Switch between Kinetic Energy (½mv²) and Potential Energy (mgh) cleanly.",
                  "Compute Mechanical Advantage (MA), Velocity Ratio (VR), and % Efficiency.",
                ),
              concepts =
                listOf(
                  ConceptBlock(
                    heading = "Energy Never Disappears—It Changes Outfit",
                    explanation =
                      "Lift a mango high up a tree and it stores height energy (Potential Energy = mgh). Let go and it speeds up as height energy trades seamlessly into motion energy (Kinetic Energy = ½mv²). Carrying a heavy bag horizontally without lifting? Physics says W = F·s·cos(90°) = 0 J of gravitational work!",
                    keyFormula = "W = F s \\cos\\theta   |   KE = \\frac{1}{2}mv^2   |   PE = mgh   |   P = \\frac{W}{t} = Fv",
                    examTip =
                      "Work requires movement IN the direction of force. No displacement = ZERO physics work!",
                  ),
                  ConceptBlock(
                    heading = "Machines Make Lifting Easier (MA, VR & Efficiency)",
                    explanation =
                      "A ramp or pulley lets you lift a heavy motorcycle using less muscle force—at the cost of pulling a longer distance! Mechanical Advantage (MA = Load / Effort) measures force boost; Velocity Ratio (VR = Effort distance / Load distance) is set by geometry (number of pulley ropes supporting load, or 1/sin θ on a ramp).",
                    keyFormula = "MA = \\frac{L}{E}   |   VR = \\frac{d_E}{d_L}   |   \\text{Efficiency } \\eta = \\frac{MA}{VR} \\times 100\\%",
                    examTip =
                      "Real machines ALWAYS have Efficiency < 100% because friction wastes part of your pull as heat! Inclined plane VR = 1 / sin θ; Hydraulic press VR = (R/r)².",
                  ),
                ),
              workedExamples =
                listOf(
                  WorkedExample(
                    title = "Pulley System Efficiency",
                    examSource = "WAEC WASSCE-Style Worked Problem",
                    problemStatement =
                      "A block-and-tackle pulley system with 4 ropes (VR = 4) lifts an 800 N engine using 250 N effort. Find MA and Efficiency.",
                    steps =
                      listOf(
                        "Step 1 — MA = Load / Effort = 800 / 250 = 3.2.",
                        "Step 2 — Efficiency = (MA / VR) × 100% = (3.2 / 4) × 100% = 80%.",
                      ),
                    finalAnswer = "MA = 3.2  |  Efficiency = 80%",
                    examinerTrap = "Never write Efficiency > 100%—if you get 125%, you swapped Load and Effort!",
                  ),
                  WorkedExample(
                    title = "Roller Coaster Speed Conservation",
                    examSource = "JAMB UTME-Style Worked Problem",
                    problemStatement =
                      "A 2 kg trolley slides from rest down a smooth 5 m high ramp (g = 10 m/s²). Find speed at bottom.",
                    steps =
                      listOf(
                        "Step 1 — Set PE_top = KE_bottom: mgh = ½mv² (mass m cancels!).",
                        "Step 2 — v = √(2gh) = √(2 × 10 × 5) = √100 = 10 m/s.",
                      ),
                    finalAnswer = "10 m/s",
                    examinerTrap = "Mass doesn't affect speed at the bottom on a frictionless ramp!",
                  ),
                ),
              scenarios =
                listOf(
                  RealLifeScenario(
                    title = "Wheelchair Ramps & Car Screw Jacks",
                    industryDomain = "Mechanical Accessibility",
                    narrative =
                      "Gentle wheelchair ramps have small angle θ, giving huge VR = 1/sin θ so little effort pushes a wheelchair upward.",
                    examConnection = "Directly models inclined plane MA/VR in WAEC.",
                  ),
                ),
              labType = PracticalLabType.TORQUE_MACHINES_LAB,
              labBrief =
                "Switch to the Machine Mode inside the Torque & Machines Bench to test inclined angle θ, pulley ropes VR, and friction efficiency!",
              exercises =
                listOf(
                  PracticeQuestion(
                    id = "ex_phy_05_1",
                    topic = "Work & Power",
                    examType = "JAMB",
                    year = 2024,
                    question = "A crane lifts a 400 kg steel beam vertically 15 m in 20 s (g = 10 m/s²). Calculate its output power.",
                    options = listOf("300 W", "3,000 W", "6,000 W", "60,000 W"),
                    correctIndex = 1,
                    hint = "P = mgh / t.",
                    stepByStepSolution = "P = (400 × 10 × 15) / 20 = 60,000 / 20 = 3,000 W (3 kW).",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_05_2",
                    topic = "Inclined Plane",
                    examType = "WAEC",
                    year = 2023,
                    question = "An ideal frictionless plane inclined at 30° to the horizontal has a Velocity Ratio of:",
                    options = listOf("0.5", "1.5", "2.0", "√3"),
                    correctIndex = 2,
                    hint = "VR = 1 / sin(30°).",
                    stepByStepSolution = "sin(30°) = 0.5 => VR = 1 / 0.5 = 2.0.",
                    waecMarkingScheme = "A1: 2.0.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_05_3",
                    topic = "Screw Jack",
                    examType = "JAMB",
                    year = 2022,
                    question = "A screw jack handle of length r = 35 cm lifts a car with screw pitch p = 0.5 cm (π = 22/7). Find its Velocity Ratio.",
                    options = listOf("220", "440", "70", "110"),
                    correctIndex = 1,
                    hint = "VR = 2πr / p.",
                    stepByStepSolution = "VR = (2 × 22/7 × 35) / 0.5 = 220 / 0.5 = 440.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_05_4",
                    topic = "Energy",
                    examType = "WAEC",
                    year = 2024,
                    question = "If the speed of a moving motorcycle is TRIPLED, its kinetic energy increases by a factor of:",
                    options = listOf("3", "6", "9", "12"),
                    correctIndex = 2,
                    hint = "KE ∝ v².",
                    stepByStepSolution = "3² = 9 times larger.",
                    waecMarkingScheme = "A1: 9.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_05_5",
                    topic = "Machine Efficiency",
                    examType = "JAMB",
                    year = 2021,
                    question = "A 5-pulley machine operates at 80% efficiency. How much effort lifts a 1,000 N crate?",
                    options = listOf("200 N", "250 N", "400 N", "160 N"),
                    correctIndex = 1,
                    hint = "MA = Efficiency × VR = 0.80 × 5 = 4; then Effort = Load / MA.",
                    stepByStepSolution = "MA = 0.8 × 5 = 4 => E = 1,000 / 4 = 250 N.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_05_6",
                    topic = "Power",
                    examType = "NECO",
                    year = 2020,
                    question = "A car engine exerts a constant forward force of 1,500 N while cruising at 20 m/s. What power is delivered?",
                    options = listOf("75 W", "3,000 W", "30,000 W", "15,000 W"),
                    correctIndex = 2,
                    hint = "P = Force × velocity.",
                    stepByStepSolution = "P = 1,500 × 20 = 30,000 W (30 kW).",
                  ),
                ),
            ),
            Lesson(
              id = "phys_06_shm_circular",
              moduleId = "phys_mod_2",
              subjectId = "physics",
              title = "Simple Harmonic Motion (SHM) & Circular Motion",
              durationMinutes = 18,
              syllabusTag = "JAMB Sec. 2.7–2.8 • WAEC Oscillations",
              learningOutcomes =
                listOf(
                  "Relate centripetal force mv²/r to circular tracks and satellites.",
                  "Calculate pendulum period T = 2π√(L/g) and max SHM speed ωA.",
                ),
              concepts =
                listOf(
                  ConceptBlock(
                    heading = "Circular Motion: Pulling Inward Keeps You Turning",
                    explanation =
                      "Swing a stone tied to a string around your head. Your hand pulls INWARD along the string—that inward pull is Centripetal Force! Let go, and the stone flies straight along a tangent, NOT radially outward.",
                    keyFormula = "F_c = \\frac{mv^2}{r} = m\\omega^2 r   |   v = \\omega r   |   \\omega = 2\\pi f",
                    examTip =
                      "Banking curved highways tilts the road inward so normal reaction helps provide centripetal force even on wet tarmac!",
                  ),
                  ConceptBlock(
                    heading = "Simple Harmonic Motion (SHM): Swing Back & Forth",
                    explanation =
                      "Watch a grandfather clock pendulum swing. At the extreme ends, velocity is ZERO and restoring force/acceleration is MAXIMUM. Passing straight through the middle, acceleration is ZERO and speed is MAXIMUM! Notice mass m does NOT change a pendulum's time period T—only length L and gravity g do!",
                    keyFormula = "a = -\\omega^2 x   |   T_{\\text{pendulum}} = 2\\pi\\sqrt{\\frac{L}{g}}   |   T_{\\text{spring}} = 2\\pi\\sqrt{\\frac{m}{k}}",
                    examTip =
                      "To DOUBLE a pendulum's period T, you must quadruple (4×) its length L, because T ∝ √L!",
                  ),
                ),
              workedExamples =
                listOf(
                  WorkedExample(
                    title = "Pendulum Clock Length Scaling",
                    examSource = "JAMB UTME-Style Worked Problem",
                    problemStatement =
                      "A simple pendulum has period 2.0 s when length is 1.0 m. What length gives period 4.0 s?",
                    steps =
                      listOf(
                        "Step 1 — T ∝ √L => T² ∝ L.",
                        "Step 2 — Doubling T (from 2 s to 4 s) multiplies L by 2² = 4.",
                        "Step 3 — L_new = 4 × 1.0 m = 4.0 m.",
                      ),
                    finalAnswer = "4.0 m",
                    examinerTrap = "Don't multiply length by 2—it scales as T²!",
                  ),
                  WorkedExample(
                    title = "Maximum Speed of Oscillating Piston",
                    examSource = "WAEC WASSCE-Style Worked Problem",
                    problemStatement =
                      "A particle in SHM oscillates with angular frequency ω = 10 rad/s and amplitude A = 0.05 m. Find maximum speed.",
                    steps =
                      listOf(
                        "Step 1 — Maximum speed occurs at center: v_max = ωA.",
                        "Step 2 — v_max = 10 × 0.05 = 0.50 m/s.",
                      ),
                    finalAnswer = "0.50 m/s",
                    examinerTrap = "Always convert amplitude A from cm to metres before multiplying!",
                  ),
                ),
              scenarios =
                listOf(
                  RealLifeScenario(
                    title = "Car Shock Absorbers & Damping",
                    industryDomain = "Vehicle Suspension",
                    narrative =
                      "Springs smooth bumps with SHM while hydraulic dampers stop the car from bouncing down the street for minutes afterward.",
                    examConnection = "Connects SHM spring equation T = 2π√(m/k) and energy damping.",
                  ),
                ),
              labType = PracticalLabType.SHM_FLUIDS_LAB,
              labBrief =
                "Adjust pendulum length L and gravity g in the Oscillating SHM Bench below to watch frequency f, period T, and center kinetic energy!",
              exercises =
                listOf(
                  PracticeQuestion(
                    id = "ex_phy_06_1",
                    topic = "Simple Pendulum",
                    examType = "JAMB",
                    year = 2024,
                    question = "Doubling the bob mass on a simple pendulum without changing its string length causes its period T to:",
                    options = listOf("Double", "Halve", "Remain unchanged", "Increase by √2"),
                    correctIndex = 2,
                    hint = "Does m appear in T = 2π√(L/g)?",
                    stepByStepSolution = "Period of a simple pendulum depends only on length L and gravity g, not bob mass.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_06_2",
                    topic = "SHM Position",
                    examType = "WAEC",
                    year = 2023,
                    question = "Where in Simple Harmonic Motion is acceleration MAXIMUM and velocity ZERO?",
                    options = listOf("At equilibrium center", "At extreme amplitudes", "Halfway out", "Everywhere constant"),
                    correctIndex = 1,
                    hint = "Where does the swing stop to turn around?",
                    stepByStepSolution = "At maximum displacement ±A, v = 0 and |a| = ω²A is maximum.",
                    waecMarkingScheme = "A1: Extreme ends / maximum displacement.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_06_3",
                    topic = "Circular Motion",
                    examType = "JAMB",
                    year = 2022,
                    question = "A 2 kg mass whirls in a horizontal circle of radius 0.5 m at 4 m/s. Find centripetal force.",
                    options = listOf("8 N", "16 N", "32 N", "64 N"),
                    correctIndex = 3,
                    hint = "F = mv² / r.",
                    stepByStepSolution = "F = 2 × 4² / 0.5 = 32 / 0.5 = 64 N.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_06_4",
                    topic = "Spring SHM",
                    examType = "JAMB",
                    year = 2025,
                    question = "If frequency of oscillation is 5 Hz, what is the angular frequency ω?",
                    options = listOf("5 rad/s", "10π rad/s", "2.5π rad/s", "20π rad/s"),
                    correctIndex = 1,
                    hint = "ω = 2πf.",
                    stepByStepSolution = "ω = 2π × 5 = 10π rad/s.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_06_5",
                    topic = "Pendulum Length",
                    examType = "WAEC",
                    year = 2021,
                    question = "To triple the time period of a simple pendulum, its length must be multiplied by:",
                    options = listOf("3", "6", "9", "√3"),
                    correctIndex = 2,
                    hint = "L ∝ T².",
                    stepByStepSolution = "3² = 9 times longer.",
                    waecMarkingScheme = "A1: 9.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_06_6",
                    topic = "SHM Acceleration",
                    examType = "NECO",
                    year = 2020,
                    question = "A body executes SHM with ω = 4 rad/s. Find acceleration when displacement x = 0.25 m.",
                    options = listOf("1 m/s²", "2 m/s²", "4 m/s²", "16 m/s²"),
                    correctIndex = 2,
                    hint = "|a| = ω²x.",
                    stepByStepSolution = "a = 4² × 0.25 = 16 × 0.25 = 4 m/s².",
                  ),
                ),
            ),
            Lesson(
              id = "phys_07_fluids_elasticity",
              moduleId = "phys_mod_2",
              subjectId = "physics",
              title = "Pressure, Upthrust, Archimedes, Elasticity & Viscosity",
              durationMinutes = 20,
              syllabusTag = "JAMB Sec. 3.5–4.3 • WAEC Hydrostatics",
              learningOutcomes =
                listOf(
                  "Calculate fluid pressure P = hρg and hydraulic press multiplication.",
                  "Apply Archimedes' Principle, Flotation, Hooke's Law, and Young's Modulus.",
                ),
              concepts =
                listOf(
                  ConceptBlock(
                    heading = "Why Broad Tires Don't Sink & Water Pushes Upward",
                    explanation =
                      "Pressing with a sharp thumbtack hurts more than pressing with your flat thumb because Pressure = Force ÷ Area. Under water, fluid squeezes harder the deeper you dive (P = hρg). Push a beach ball underwater and the water fights back upward with a lift equal to the weight of water shoved aside—that's Archimedes' Upthrust!",
                    keyFormula = "P = \\frac{F}{A} = h\\rho g   |   U = V\\rho_{\\text{fluid}}g = W_{\\text{air}} - W_{\\text{fluid}}   |   RD = \\frac{W_{\\text{air}}}{W_{\\text{air}} - W_{\\text{water}}}",
                    examTip =
                      "A floating ship displaces its OWN ENTIRE WEIGHT of water (Law of Flotation). That's why steel ships with hollow air spaces float!",
                  ),
                  ConceptBlock(
                    heading = "Hooke's Law, Surface Tension & Viscosity",
                    explanation =
                      "Pull a steel spring gently and stretch e grows neatly in step with load F (Hooke's Law: F = ke). Meanwhile water drops bead into spheres because surface molecules pull inward (Surface Tension—soap drops lower it!), and thick honey drips slowly because fluid layers drag against each other (Viscosity—heat lowers liquid viscosity!).",
                    keyFormula = "F = k e   |   E_{\\text{elastic}} = \\frac{1}{2} F e = \\frac{1}{2} k e^2   |   \\text{Stress} = \\frac{F}{A}, \\; \\text{Strain} = \\frac{e}{L}",
                    examTip =
                      "Heating liquid engine oil REDUCES viscosity (flows thinner), whereas heating a gas INCREASES viscosity! Hot water washes clothes better because heat & detergent slash surface tension.",
                  ),
                ),
              workedExamples =
                listOf(
                  WorkedExample(
                    title = "Relative Density via Archimedes Loss in Weight",
                    examSource = "JAMB UTME-Style Worked Problem",
                    problemStatement =
                      "A brass statue weighs 40 N in air and 35 N when completely dipped in water. Find its Relative Density.",
                    steps =
                      listOf(
                        "Step 1 — Upthrust in water = Weight loss = 40 − 35 = 5 N.",
                        "Step 2 — RD = Weight in air / Upthrust in water = 40 / 5 = 8.0.",
                      ),
                    finalAnswer = "8.0",
                    examinerTrap = "Relative density has NO units because Newtons divide out!",
                  ),
                  WorkedExample(
                    title = "Spring Elastic Potential Energy",
                    examSource = "WAEC WASSCE-Style Worked Problem",
                    problemStatement =
                      "A 20 N weight stretches a spring from 10.0 cm to 14.0 cm. Find work stored in the spring.",
                    steps =
                      listOf(
                        "Step 1 — Extension e = 14.0 − 10.0 = 4.0 cm = 0.04 m.",
                        "Step 2 — E = ½ F e = ½ × 20 × 0.04 = 0.40 J.",
                      ),
                    finalAnswer = "0.40 J",
                    examinerTrap = "Always subtract unstretched length from total length, AND convert cm to metres!",
                  ),
                ),
              scenarios =
                listOf(
                  RealLifeScenario(
                    title = "Hydraulic Car Brake Boosters",
                    industryDomain = "Mechanical Systems",
                    narrative =
                      "Pascal's Principle pushes tiny brake pedal force through incompressible oil onto wide caliper pistons stopping 2-ton SUVs effortlessly.",
                    examConnection = "Directly tests F₁/A₁ = F₂/A₂ in WAEC Hydrostatics.",
                  ),
                ),
              labType = PracticalLabType.SHM_FLUIDS_LAB,
              labBrief =
                "Switch to Archimedes Fluid Mode below: change object density vs liquid density to watch whether the block floats or sinks, and read live Upthrust!",
              exercises =
                listOf(
                  PracticeQuestion(
                    id = "ex_phy_07_1",
                    topic = "Hydrostatic Pressure",
                    examType = "JAMB",
                    year = 2024,
                    question = "Find the water pressure at the bottom of a 5 m deep swimming pool (ρ = 1,000 kg/m³, g = 10 m/s²).",
                    options = listOf("500 Pa", "5,000 Pa", "50,000 Pa", "500,000 Pa"),
                    correctIndex = 2,
                    hint = "P = hρg.",
                    stepByStepSolution = "P = 5 × 1,000 × 10 = 50,000 Pa.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_07_2",
                    topic = "Archimedes Principle",
                    examType = "WAEC",
                    year = 2023,
                    question = "An object weighs 12 N in air, 8 N in water, and 9 N in oil. Find the relative density of the oil.",
                    options = listOf("0.75", "1.33", "0.67", "1.50"),
                    correctIndex = 0,
                    hint = "RD_oil = Upthrust in oil / Upthrust in water.",
                    stepByStepSolution = "U_oil = 12 − 9 = 3 N; U_water = 12 − 8 = 4 N => RD = 3 / 4 = 0.75.",
                    waecMarkingScheme = "M1: 3/4; A1: 0.75.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_07_3",
                    topic = "Hooke's Law",
                    examType = "JAMB",
                    year = 2022,
                    question = "A spring of constant k = 500 N/m stretches by 0.04 m. Calculate the stored elastic energy.",
                    options = listOf("0.2 J", "0.4 J", "0.8 J", "10 J"),
                    correctIndex = 1,
                    hint = "E = ½ke².",
                    stepByStepSolution = "E = ½ × 500 × (0.04)² = 250 × 0.0016 = 0.40 J.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_07_4",
                    topic = "Surface Tension",
                    examType = "WAEC",
                    year = 2024,
                    question = "Which action lowers the surface tension of water so soap cleans greasy clothes effectively?",
                    options = listOf("Adding salt", "Adding detergent and heating", "Cooling to 0°C", "Increasing container depth"),
                    correctIndex = 1,
                    hint = "Soaps and higher temperatures weaken surface hydrogen bonds.",
                    stepByStepSolution = "Detergents and raising temperature reduce surface tension.",
                    waecMarkingScheme = "A1: Adding detergent and heating.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_07_5",
                    topic = "Pascal Hydraulic Press",
                    examType = "JAMB",
                    year = 2025,
                    question = "In a hydraulic lift, small piston area is 0.01 m² and large piston area is 0.50 m². A 40 N force on the small piston lifts what weight?",
                    options = listOf("200 N", "500 N", "2,000 N", "4,000 N"),
                    correctIndex = 2,
                    hint = "F₂ = F₁ × (A₂/A₁).",
                    stepByStepSolution = "F₂ = 40 × (0.50 / 0.01) = 40 × 50 = 2,000 N.",
                  ),
                  PracticeQuestion(
                    id = "ex_phy_07_6",
                    topic = "Flotation",
                    examType = "NECO",
                    year = 2021,
                    question = "An ice block of density 900 kg/m³ floats in water of density 1,000 kg/m³. What fraction is submerged?",
                    options = listOf("10%", "80%", "90%", "100%"),
                    correctIndex = 2,
                    hint = "Fraction submerged = ρ_object / ρ_liquid.",
                    stepByStepSolution = "900 / 1,000 = 0.90 = 90% submerged (10% visible above water).",
                  ),
                ),
            ),
          ),
      ),
    )
}
