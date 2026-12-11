package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 10
 * (Mensuration: Arcs, Sectors, Segments, Folding Cones, Cylinders, Spheres, Frustums & Earth Geometry).
 */
internal object MathTopic10MensurationPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Sector Perimeter (L + 2r) & Minor Circular Segment Area",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "A circular sector of radius 14 cm subtends a central angle of 90° at the centre O. Taking π = 22/7, calculate (a) the complete PERIMETER of the sector, and (b) the area of the MINOR SEGMENT cut off by the chord joining the ends of the arc.",
        steps =
          listOf(
            "Step 1 (a) — Find curved arc length: L = (90/360) × 2 × (22/7) × 14 = ¼ × 88 = 22 cm.",
            "Step 2 (a) — Add both straight radii closing the sector back to centre O: Perimeter = 22 + 2(14) = 50 cm.",
            "Step 3 (b) — Compute Sector Area: A_sec = ¼ × (22/7) × 14² = ¼ × 616 = 154 cm².",
            "Step 4 (b) — Subtract right triangle ΔOAB Area: A_Δ = ½ × 14 × 14 × sin 90° = 98 cm² ⇒ Minor Segment = 154 − 98 = 56 cm².",
          ),
        finalAnswer = "(a) Sector Perimeter = 50 cm   |   (b) Minor Segment Area = 56 cm²",
        examinerTrap =
          "Stopping at arc length 22 cm without adding 2r = 28 cm, OR forgetting to subtract the inner triangle ΔOAB when asked for Segment instead of Sector!",
      ),
      WorkedExample(
        title = "Folding a 2D Sector into a 3D Cone & Unfolding a Cone into a Net Angle",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) A sector of radius 10 cm and central angle 216° is bent to form a hollow cone. Calculate base radius r, vertical height h, and cone volume in terms of π. (b) Conversely, a cone of base radius 8 cm and vertical height 6 cm is slit along its seam and flattened. Find the central angle θ of the flat sector.",
        steps =
          listOf(
            "Step 1 (a) — Slant height of cone = sector radius: l = 10 cm. Base radius r = (216/360) × 10 = (3/5) × 10 = 6 cm.",
            "Step 2 (a) — Vertical height h = √(l² − r²) = √(10² − 6²) = √64 = 8 cm.",
            "Step 3 (a) — Volume = ⅓ π r² h = ⅓ π (6²)(8) = 96π cm³.",
            "Step 4 (b) — Find cone slant edge first: l = √(8² + 6²) = 10 cm ⇒ flat sector angle θ = (r / l) × 360° = (8 / 10) × 360° = 288°.",
          ),
        finalAnswer = "(a) r = 6 cm, h = 8 cm, V = 96π cm³   |   (b) Net angle θ = 288°",
        examinerTrap =
          "Setting sector radius R = vertical height h instead of slant height l, or plugging vertical height h into θ = (r/h)×360°!",
      ),
      WorkedExample(
        title = "Recasting Cylinders into Spheres & Composite Silo (Volume + External TSA)",
        examSource = "WAEC WASSCE-Style Composite Solids Problem",
        problemStatement =
          "(a) How many solid spheres of radius 3 cm can be cast by melting a solid brass cylinder of radius 6 cm and height 12 cm? (b) A closed grain silo is a cylinder of radius 7 m and height 10 m surmounted directly by a conical roof of vertical height 24 m. Taking π = 22/7, find its external painted surface area (including flat floor) and storage capacity in litres.",
        steps =
          listOf(
            "Step 1 (a) — Keep π symbolic so it cancels: V_cyl = π(6²)(12) = 432π cm³; V_sphere = (4/3)π(3³) = 36π cm³ ⇒ Count = 432π / 36π = 12 spheres.",
            "Step 2 (b) — Cone slant height l = √(7² + 24²) = √625 = 25 m (7-24-25 triple!).",
            "Step 3 (b) — External TSA (floor + cylinder wall + cone roof, omitting internal join circle) = π(49) + 2π(7)(10) + π(7)(25) = 49π + 140π + 175π = 364π = 364 × (22/7) = 1,144 m².",
            "Step 4 (b) — Volume = π(49)(10) + ⅓π(49)(24) = 490π + 392π = 882π = 882 × (22/7) = 2,772 m³ = 2,772,000 litres.",
          ),
        finalAnswer = "(a) 12 spheres   |   (b) TSA = 1,144 m², Capacity = 2,772,000 L",
        examinerTrap =
          "Adding the hidden internal circle between the cylinder top and cone base (+2πr²) to External TSA!",
      ),
      WorkedExample(
        title = "Conical Bucket Frustum: Similar-Triangle Apex Height, Volume & Open TSA",
        examSource = "JAMB / WAEC Core Frustum Synthesis",
        problemStatement =
          "An open-top conical metal bucket has circular top radius R = 9 cm, sealed flat base radius r = 3 cm, and vertical height H = 8 cm. Calculate (a) the removed small apex cone height h_small, (b) exact frustum volume in terms of π, and (c) external surface area of the open bucket in terms of π.",
        steps =
          listOf(
            "Step 1 (a) — By similar triangles extending down to apex V: h_small / (h_small + 8) = 3 / 9 = 1/3 ⇒ 3 h_small = h_small + 8 ⇒ h_small = 4 cm (so full cone height H_big = 12 cm).",
            "Step 2 (b) — Volume = V_big − V_small = ⅓π(9²)(12) − ⅓π(3²)(4) = 324π − 12π = 312π cm³. (Check shortcut: ⅓π(8)(81 + 27 + 9) = (8/3)π(117) = 312π cm³!)",
            "Step 3 (c) — Slant wall length l = √(H² + (R − r)²) = √(8² + 6²) = 10 cm.",
            "Step 4 (c) — Open-top bucket external TSA = Curved wall πl(R + r) + Sealed bottom πr² = π(10)(12) + π(9) = 129π cm².",
          ),
        finalAnswer = "(a) h_small = 4 cm   |   (b) V = 312π cm³   |   (c) Open TSA = 129π cm²",
        examinerTrap =
          "Squaring average radius (6 cm)² instead of (R² + Rr + r²), or adding top open disc π(9²) = 81π to an open-top bucket!",
      ),
      WorkedExample(
        title = "Earth Latitude (Small Circle) vs Meridian (Great Circle) Flight Time",
        examSource = "WAEC WASSCE-Style Earth Geometry Problem",
        problemStatement =
          "Take Earth as a sphere of radius R = 6,400 km and π = 22/7. Town P lies at (60°N, 25°W), town Q at (60°N, 38°E), and town S at (3°S, 38°E). Calculate (a) distance PQ along parallel of latitude 60°N, (b) distance QS along meridian 38°E, and (c) time taken to fly from Q to S at 880 km/h.",
        steps =
          listOf(
            "Step 1 (a) — P and Q are on opposite sides of Greenwich 0°: Δλ = 25° + 38° = 63°. Along parallel 60°N, circle radius r = R cos 60° = 6,400 × 0.5 = 3,200 km.",
            "Step 2 (a) — d_PQ = (63/360) × 2 × (22/7) × 3,200 = (7/40) × (44/7) × 3,200 = 44 × 80 = 3,520 km.",
            "Step 3 (b) — Q and S share meridian 38°E (a Great Circle of FULL radius R = 6,400 km!) across the Equator: Δθ = 60° + 3° = 63°.",
            "Step 4 (b) — d_QS = (63/360) × 2 × (22/7) × 6,400 = 44 × 160 = 7,040 km ⇒ (c) Flight time = 7,040 / 880 = 8.0 hours.",
          ),
        finalAnswer = "(a) PQ = 3,520 km   |   (b) QS = 7,040 km   |   (c) 8.0 hours",
        examinerTrap =
          "Multiplying meridian distance QS by cos 60°, or subtracting 38° − 25° = 13° instead of adding East + West across Greenwich 0°!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A flat circular zinc sheet sector of radius 10 cm and central angle 216° is folded cleanly into an open-top cone. Find (a) cone base radius r, (b) vertical cone height h, (c) cone volume in terms of π, and (d) how many identical small solid lead balls of radius 1 cm can be cast if a solid metal cone of those exact dimensions (r, h) is melted down!",
      difficulty = "JAMB / WAEC Core Synthesis",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Cone slant height l equals sector radius 10 cm; base radius r = (216/360) × 10 = 6 cm.",
          "Hint 2: Apply Pythagoras l² = r² + h² to find vertical height h = 8 cm, then V_cone = ⅓πr²h.",
          "Hint 3: Keep π unexpanded in V_cone = 96π cm³ and divide by V_ball = (4/3)π(1³)!",
        ),
      expectedApproach =
        "Equate sector arc to 2πr → Pythagoras for h → compute ⅓πr²h → conserve volume against (4/3)πr_ball³.",
      completeSolution =
        "(a) r = (216/360) × 10 = 6 cm (with slant l = 10 cm).\n" +
          "(b) h = √(10² − 6²) = 8 cm.\n" +
          "(c) V_cone = ⅓ π (6²)(8) = 96π cm³.\n" +
          "(d) V_ball = (4/3)π(1³) = (4/3)π cm³ ⇒ Count = 96π ÷ (4π/3) = 96 × 3 / 4 = 72 balls.",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Kano & Kaduna Cylindrical–Conical Grain Silos",
        industryDomain = "Agricultural Storage & Steel Fabrication",
        narrative =
          "Northern Nigerian agro-industrial depots store maize and millet in galvanized steel silos combining cylindrical bodies (2πrh sheet walls) with pitched conical roofs (πrl weather caps) sized for clean gravity drainage without exceeding steel cost budgets.",
        examConnection = "Tests composite volume sum alongside open/external TSA excluding the internal roof-to-cylinder ring.",
      ),
      RealLifeScenario(
        title = "Conical Sheet-Metal Hoppers & Industrial Bucket Frustums",
        industryDomain = "Mining, Cement & Packaging Engineering",
        narrative =
          "Cement hoppers at Obajana/Ewekoro and industrial paint buckets are fabricated as truncated conical frustums from calculated circular ring sectors before seam-welding.",
        examConnection = "Directly requires similar-triangle apex reconstruction (r/R = h/(h+H)) and frustum slant height √(H² + (R−r)²).",
      ),
      RealLifeScenario(
        title = "Nnamdi Azikiwe / MMIA Air-Route Planning Along Latitudes & Meridians",
        industryDomain = "Civil Aviation & Marine Navigation",
        narrative =
          "Dispatchers compute East–West fuel burns along horizontal parallels of latitude (where circle radius shrinks by cos α) versus true North–South Great-Circle tracks along meridians.",
        examConnection = "Matches WAEC Earth-geometry distance and aircraft cruising-speed calculations.",
      ),
      RealLifeScenario(
        title = "Port Harcourt LPG Bullet Tanks & Cylindrical–Hemispherical Vessels",
        industryDomain = "Petrochemical & Pressurized Storage",
        narrative =
          "Pressurized LPG cooking-gas 'bullet' tanks weld two hemispherical dome caps onto a long steel cylinder so internal stress distributes evenly—avoiding sharp corners.",
        examConnection = "Models capsule Volume (πr²h + (4/3)πr³) and painted Surface Area (2πrh + 4πr²).",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "When a sector of radius R folds into a cone, its vertical height h equals R.",
        whyStudentsBelieveIt = "Students see R drawn vertically downward from the apex in flat sector diagrams and copy it straight to vertical cone height.",
        correctUnderstanding = "The straight radii of the flat sector join along the slanted outer wall of the cone, so sector radius R = cone SLANT height l, and vertical height h = √(l² − r²) < R.",
        avoidanceRule = "Always write 'l = R_sector' BEFORE calculating r = (θ/360)R and Pythagoras h = √(l² − r²).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Total surface area of a solid hemisphere is simply half of a sphere's 4πr², i.e., 2πr².",
        whyStudentsBelieveIt = "Volume halves cleanly from (4/3)πr³ to (2/3)πr³, so students assume Total Surface Area halves identically too.",
        correctUnderstanding = "Cutting a solid sphere exposes a brand-new flat circular base (+πr²), making solid hemisphere TSA = 2πr² + πr² = 3πr²!",
        avoidanceRule = "Open thin bowl = 2πr²; Solid closed hemisphere = 3πr².",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Frustum volume equals cylinder volume using the average radius: π · ((R + r)/2)² · H.",
        whyStudentsBelieveIt = "The trapezium area rule averages parallel sides linearly, tempting learners to average radii inside πr²H.",
        correctUnderstanding = "Cross-sectional area depends on r², not r linearly, making the wider half dominate: V_frustum = ⅓πH(R² + Rr + r²) > π((R+r)/2)²H.",
        avoidanceRule = "Either subtract V_big − V_small via similar triangles or apply ⅓πH(R² + Rr + r²).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "All distances on Earth use shrunk radius r = R cos α, including North–South meridian trips.",
        whyStudentsBelieveIt = "Students memorize 'multiply by cos(latitude)' as a blanket Earth-geometry rule without checking travel direction.",
        correctUnderstanding = "ONLY East–West arcs along a parallel of latitude α° shrink to r = R cos α; EVERY North–South meridian and the Equator are full Great Circles with radius R!",
        avoidanceRule = "Ask 'Which coordinate is changing?': Latitude changing (N/S) ⇒ Great Circle R; Longitude changing at latitude α ⇒ Small Circle R cos α.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Agro-Industrial Grain Silo, Hopper Frustum & Dispatch Route Audit",
      format = "Applied Engineering Specification & Earth-Geometry Dispatch Check",
      nigerianScenario =
        "You are assisting a Kano agro-processing facility calibrating cylindrical grain silos with conical roofs, truncated bucket hoppers, and air-cargo flight planning along latitude 60°N.",
      stages =
        listOf(
          "Stage 1 — Sector Sheet Net Design: Determine cone base radius r from a folded 120° circular sheet of radius R = 15 cm.",
          "Stage 2 — Truncated Hopper Frustum Logic: Reconstruct removed apex height via similar triangles h_small / H_big = r_top / R_base before subtracting cone volumes.",
          "Stage 3 — Parallel-of-Latitude Earth Scaling: Compute shrunk parallel circle radius r = R cos α along latitude 60°N (R = 6,400 km).",
        ),
      rubricCriteria =
        listOf(
          "Applies r = (θ/360) × R_sector cleanly to relate sector net radius R to cone base radius r.",
          "Derives conical frustum volume by reconstructing upper similar cone height rather than averaging radii.",
          "Separates Great Circle meridians (R) from Small Circle parallels of latitude (r = R cos α).",
        ),
      modelResponse =
        "Stage 1: r = (120/360) × 15 = 5.0 cm (with slant wall l = 15 cm, h = √(225 − 25) = 10√2 cm).\n" +
          "Stage 2: Extend slant walls upward to apex V, solve h_small / (h_small + H) = r_top / R_base, and subtract small upper cone volume ⅓πr²h_small from full large cone volume ⅓πR²H_big.\n" +
          "Stage 3: Along parallel 60°N, circle radius shrinks to r = 6,400 × cos 60° = 3,200 km.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_10_1",
            criterionTitle = "Sector Folded Into Cone Radius",
            prompt = "A 120° circular metal sector of radius R = 15 cm folds into a cone. Find the base radius r of that cone.",
            options = listOf("3.0 cm", "5.0 cm", "7.5 cm", "10.0 cm"),
            correctIndex = 1,
            feedback = "Cone circumference 2πr matches sector arc (120/360)×2π(15), so r = 15/3 = 5.0 cm.",
          ),
          ProjectVerificationTask(
            id = "vp_math_10_2",
            criterionTitle = "Conical Frustum Volume Logic",
            prompt = "How is the volume of a truncated bucket frustum derived cleanly from full cone geometry?",
            options =
              listOf(
                "Multiply top area by slant length l",
                "Subtract volume of the removed upper small cone from the large original cone",
                "Average top and bottom radii and square",
                "Compute ½πr²h",
              ),
            correctIndex = 1,
            feedback = "Using similar triangles h_small / h_large = r_top / R_base gives exact large cone minus cut apex cone.",
          ),
          ProjectVerificationTask(
            id = "vp_math_10_3",
            criterionTitle = "Parallel-of-Latitude Earth Radius",
            prompt = "Find surface radius r of latitude 60° N on spherical Earth (R = 6,400 km, cos 60° = 0.5).",
            options = listOf("3,200 km", "5,543 km", "6,400 km", "12,800 km"),
            correctIndex = 0,
            feedback = "Parallel circle radius scales as r = R cos α = 6400 × 0.5 = 3,200 km.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Sector Perimeter = Arc + 2r; Sector→Cone R = l, r = (θ/360)R; Solid Hemi TSA = 3πr²; Frustum V = ⅓πH(R²+Rr+r²); Earth r_lat = R cos α.",
      symbolLegend =
        listOf(
          "Sector→Cone: R_sec = l, r = (θ/360)R",
          "Cone: l² = r² + h², CSA = πrl",
          "Frustum: l = √(H² + (R − r)²)",
          "Latitude α: r = R cos α (1 m³ = 1,000 L)",
        ),
      commonTraps =
        listOf(
          "Plugging slant height l into Cone Volume instead of vertical h",
          "Using 2πr² for CLOSED solid hemisphere TSA (must be 3πr²)",
          "Forgetting +2r on Sector Perimeter or halving DIAMETER into radius r",
          "Multiplying N–S Great Circle meridian flights by cos α",
        ),
      memoryAid = "Height h fills Volume; Slant l wraps Area; Solid Half-Ball is THREE πr²!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_10_1",
        topic = "Sector Perimeter Trap",
        examType = "JAMB",
        year = 2023,
        question = "Find the complete PERIMETER of a circular sector of radius 7 cm and central angle 90° (take π = 22/7).",
        options = listOf("11 cm", "25 cm", "38.5 cm", "52.5 cm"),
        correctIndex = 1,
        hint = "Perimeter of a sector = curved arc (90/360)×2πr PLUS two straight radii (2r).",
        stepByStepSolution = "Arc L = (1/4) × 2 × (22/7) × 7 = 11 cm. Perimeter = 11 + 2(7) = 25 cm.",
        waecMarkingScheme = "M1 for arc length 11 cm; A1 for Perimeter = 11 + 14 = 25 cm.",
        cognitiveLevel = "Application",
        remediationTip = "Never stop at arc length L when the question asks for perimeter—always add 2r.",
        optionExplanations =
          listOf(
            "11 cm is only the curved arc length L, leaving out both straight 7 cm radii.",
            "Correct! Arc L = 11 cm, so Sector Perimeter = 11 + 2(7) = 25 cm.",
            "38.5 cm is numerically the sector's AREA in cm², not its perimeter.",
            "52.5 cm adds area + 2r (38.5 + 14) instead of arc length + 2r.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_2",
        topic = "Circular Segment Area",
        examType = "WAEC",
        year = 2022,
        question = "A chord of a circle of radius 14 cm subtends 90° at the centre O. Taking π = 22/7, find the area of the MINOR segment.",
        options = listOf("56 cm²", "98 cm²", "154 cm²", "252 cm²"),
        correctIndex = 0,
        hint = "Minor Segment Area = Sector Area (¼πr²) − Right Triangle Area (½r² sin 90°).",
        stepByStepSolution = "Sector = ¼ × (22/7) × 196 = 154 cm². Triangle = ½ × 14 × 14 = 98 cm². Segment = 154 − 98 = 56 cm².",
        waecMarkingScheme = "M1 for 154 − 98; A1 for 56 cm².",
        cognitiveLevel = "Application",
        remediationTip = "Segment = Sector minus Triangle!",
        optionExplanations =
          listOf(
            "Correct! Quadrant sector (154 cm²) minus right triangle ΔOAB (98 cm²) = 56 cm².",
            "98 cm² is the area of the inner right triangle ΔOAB.",
            "154 cm² is the total quadrant sector area before subtracting the triangle.",
            "252 cm² mistakenly adds Sector + Triangle (154 + 98).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_3",
        topic = "Sector Folded Into Cone",
        examType = "JAMB",
        year = 2023,
        question = "A cardboard sector of radius 15 cm and central angle 288° is folded cleanly into a cone. Calculate the VERTICAL height h of the cone.",
        options = listOf("9 cm", "12 cm", "15 cm", "18 cm"),
        correctIndex = 0,
        hint = "Cone slant l = 15 cm and base radius r = (288/360) × 15 = 12 cm. Then h = √(l² − r²).",
        stepByStepSolution = "r = (4/5) × 15 = 12 cm; l = 15 cm ⇒ h = √(15² − 12²) = √81 = 9 cm.",
        waecMarkingScheme = "M1 for r = 12 cm; M1 for √(15² − 12²); A1 for 9 cm.",
        cognitiveLevel = "Analysis",
        remediationTip = "Sector radius R becomes cone SLANT edge l, never vertical height h.",
        optionExplanations =
          listOf(
            "Correct! r = (288/360)×15 = 12 cm, slant l = 15 cm, so h = √(15² − 12²) = 9 cm.",
            "12 cm is the cone's BASE RADIUS r, not its vertical height h.",
            "15 cm is the cone's SLANT height l (the sector radius).",
            "18 cm results from dividing or subtracting without Pythagoras (12 + 6 or similar error).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_4",
        topic = "Cone Unfolded Net Angle",
        examType = "WAEC",
        year = 2021,
        question = "A conical lampshade has base radius 5 cm and vertical height 12 cm. If it is cut along a slant edge and laid flat, what central angle θ does the sector subtend?",
        options = listOf("120°", "138.5° (to 1 d.p.)", "150°", "240°"),
        correctIndex = 1,
        hint = "Find slant height l = √(5² + 12²) = 13 cm first, then compute θ = (r / l) × 360°.",
        stepByStepSolution = "l = √(25 + 144) = 13 cm. θ = (5/13) × 360° = 1800 / 13 ≈ 138.46° ≈ 138.5°.",
        waecMarkingScheme = "M1 for l = 13 cm; M1 for (5/13)×360°; A1 for 138.5°.",
        cognitiveLevel = "Application",
        remediationTip = "Unfolding angle uses ratio r/l (base radius ÷ slant height), NOT r/h!",
        optionExplanations =
          listOf(
            "120° comes from approximating 5/13 as 1/3.",
            "Correct! Slant edge l = 13 cm, so θ = (5/13) × 360° ≈ 138.5°.",
            "150° wrongly computes (5/12) × 360° using vertical height h = 12 instead of slant l = 13!",
            "240° uses (12 − 5)/13 or complementary sector fraction.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_5",
        topic = "Open-Top Cylinder Surface Area",
        examType = "JAMB",
        year = 2022,
        question = "An open-top cylindrical steel tank has base DIAMETER 14 m and height 5 m (take π = 22/7). Calculate its total external surface area.",
        options = listOf("220 m²", "374 m²", "528 m²", "770 m²"),
        correctIndex = 1,
        hint = "Halve diameter 14 m → r = 7 m immediately! Open-top TSA = πr² (bottom only) + 2πrh (wall).",
        stepByStepSolution = "r = 7 m. Curved wall = 2×(22/7)×7×5 = 220 m². Bottom circle = (22/7)×49 = 154 m². Total = 374 m².",
        waecMarkingScheme = "M1 for r = 7 m; M1 for πr² + 2πrh; A1 for 374 m².",
        cognitiveLevel = "Application",
        remediationTip = "Always check 'diameter' vs 'radius' AND 'open-top' vs 'closed' before computing.",
        optionExplanations =
          listOf(
            "220 m² counts only the curved side wall 2πrh, leaving out the closed circular bottom.",
            "Correct! r = 7 m gives bottom πr² (154 m²) + wall 2πrh (220 m²) = 374 m².",
            "528 m² closes BOTH top and bottom ends (220 + 308), ignoring 'open-top'.",
            "770 m² equals the tank's volume πr²h in m³ instead of surface area.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_6",
        topic = "Melting & Recasting Solids",
        examType = "JAMB",
        year = 2023,
        question = "A solid sphere of radius 6 cm is melted and recast into identical solid cones each of base radius 3 cm and vertical height 6 cm. How many complete cones are produced?",
        options = listOf("8 cones", "12 cones", "16 cones", "24 cones"),
        correctIndex = 2,
        hint = "Equate V_sphere = (4/3)π(6³) to N × (1/3)π(3²)(6). Cancel π and 1/3 immediately!",
        stepByStepSolution = "V_sphere = (4/3)π(216) = 288π. V_cone = (1/3)π(9)(6) = 18π. N = 288π / 18π = 16 cones.",
        waecMarkingScheme = "M1 for 288π ÷ 18π; A1 for 16 cones.",
        cognitiveLevel = "Application",
        remediationTip = "Volume stays conserved across melting; cancel π before arithmetic.",
        optionExplanations =
          listOf(
            "8 cones omits the factor of 2 or uses 4×6 instead of 4×6³ in the numerator.",
            "12 cones confuses cylinder-to-cone ratios with sphere-to-cone volumes.",
            "Correct! V_sphere = 288π cm³ and each cone V_cone = 18π cm³, yielding 288/18 = 16 cones.",
            "24 cones uses V_sphere = 2πr³ or wrong cone radius² = 6.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_7",
        topic = "Solid Hemisphere TSA & Sphere Volume",
        examType = "WAEC",
        year = 2020,
        question = "A solid metal sphere has Total Surface Area 100π cm². If it is sliced cleanly in half into two identical solid hemispheres, what is the Total Surface Area and Volume of ONE solid hemisphere?",
        options = listOf(
          "TSA = 50π cm², V = (250/3)π cm³",
          "TSA = 75π cm², V = (250/3)π cm³",
          "TSA = 75π cm², V = (500/3)π cm³",
          "TSA = 100π cm², V = (250/3)π cm³",
        ),
        correctIndex = 1,
        hint = "Sphere 4πr² = 100π ⇒ r = 5 cm. Solid hemisphere TSA = 3πr², V = (2/3)πr³.",
        stepByStepSolution = "4πr² = 100π ⇒ r² = 25 ⇒ r = 5 cm. Solid hemisphere TSA = 3π(25) = 75π cm²; Volume = (2/3)π(125) = (250/3)π cm³.",
        waecMarkingScheme = "M1 for r = 5 cm; M1 for 3πr² = 75π; A1 for V = (250/3)π.",
        cognitiveLevel = "Analysis",
        remediationTip = "Slicing a solid ball exposes a flat πr² circle, boosting half-surface from 2πr² to 3πr²!",
        optionExplanations =
          listOf(
            "50π cm² omits the flat cut circular face (+25π cm²) of a solid hemisphere.",
            "Correct! r = 5 cm gives solid hemisphere TSA = 3π(25) = 75π cm² and V = (2/3)π(125) = (250/3)π cm³.",
            "(500/3)π cm³ is the volume of the FULL sphere rather than one hemisphere.",
            "100π cm² is the surface area of the entire sphere, not one hemisphere.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_8",
        topic = "Square Pyramid Surface Area",
        examType = "WAEC",
        year = 2022,
        question = "A right pyramid stands on a square base of side 10 cm with vertical height 12 cm. Calculate its TOTAL surface area.",
        options = listOf("260 cm²", "340 cm²", "360 cm²", "620 cm²"),
        correctIndex = 2,
        hint = "Distance from base centre to side midpoint = 10/2 = 5 cm. Slant height of each triangular face s = √(12² + 5²) = 13 cm!",
        stepByStepSolution = "Base area = 10² = 100 cm². Triangle face slant altitude s = √(12² + 5²) = 13 cm. 4 faces = 4×(½×10×13) = 260 cm². TSA = 100 + 260 = 360 cm².",
        waecMarkingScheme = "M1 for s = 13 cm; M1 for 4(½×10×13) + 100; A1 for 360 cm².",
        cognitiveLevel = "Analysis",
        remediationTip = "On a square pyramid of side b, triangular wall slant height is √(h² + (b/2)²).",
        optionExplanations =
          listOf(
            "260 cm² is ONLY the lateral area of the 4 triangular faces, omitting the 100 cm² square base.",
            "340 cm² plugs vertical height h = 12 directly as triangular face altitude: 100 + 4(½×10×12).",
            "Correct! Face altitude s = √(12² + 5²) = 13 cm ⇒ TSA = 100 + 4(½×10×13) = 360 cm².",
            "620 cm² forgets the ½ factor inside triangle area (100 + 4×10×13).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_9",
        topic = "Composite Capsule Volume & Capacity",
        examType = "NECO",
        year = 2021,
        question = "A petrol tank consists of a cylinder of radius 3 m and length 8 m with TWO identical hemispherical caps of radius 3 m sealed on both ends. Find the tank's total volume in terms of π.",
        options = listOf("72π m³", "90π m³", "108π m³", "144π m³"),
        correctIndex = 2,
        hint = "Two hemispheres of radius 3 m equal ONE full sphere (4/3)π(3³) = 36π m³! Add cylinder π(3²)(8).",
        stepByStepSolution = "V_cyl = π(3²)(8) = 72π m³. Two hemispheres = 1 sphere = (4/3)π(27) = 36π m³. Total = 72π + 36π = 108π m³.",
        waecMarkingScheme = "M1 for 72π + 36π; A1 for 108π m³.",
        cognitiveLevel = "Application",
        remediationTip = "Two matching hemispherical caps combine cleanly into one complete sphere!",
        optionExplanations =
          listOf(
            "72π m³ is ONLY the cylindrical middle section, leaving out both hemispherical caps.",
            "90π m³ adds only ONE hemisphere (+18π) instead of caps at BOTH ends (+36π).",
            "Correct! Cylinder (72π) + two hemispheres = 1 sphere (36π) ⇒ Total = 108π m³.",
            "144π m³ treats each cap as a full sphere (72π + 72π).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_10",
        topic = "Earth Latitude Radius & Arc Distance",
        examType = "JAMB",
        year = 2023,
        question = "On Earth (radius R = 6,400 km, π = 22/7), town X is (60°N, 15°W) and town Y is (60°N, 55°E). Find the circle radius of latitude 60°N and the distance XY along 60°N (cos 60° = 0.5).",
        options = listOf(
          "r = 6,400 km; XY = 7,822 km",
          "r = 3,200 km; XY = 3,911.1 km (to 1 d.p.)",
          "r = 3,200 km; XY = 2,235 km",
          "r = 5,543 km; XY = 6,775 km",
        ),
        correctIndex = 1,
        hint = "r = 6,400 × cos 60° = 3,200 km. Opposite E & W longitudes ADD: 15° + 55° = 70° ⇒ (70/360)×2π(3200).",
        stepByStepSolution = "r = 6400 × 0.5 = 3,200 km. Δλ = 15° + 55° = 70°. XY = (70/360)×2×(22/7)×3200 = (7/36)×(44/7)×3200 = 44×3200 / 36 = 35,200 / 9 = 3,911.1 km.",
        waecMarkingScheme = "M1 for r = 3,200 km and Δλ = 70°; A1 for 3,911.1 km.",
        cognitiveLevel = "Application",
        remediationTip = "Parallel radius shrinks by cos α; opposite W/E longitudes add across 0°.",
        optionExplanations =
          listOf(
            "Leaves out cos 60° = 0.5, falsely treating latitude 60°N as a full Great Circle.",
            "Correct! r = 3,200 km and Δλ = 15° + 55° = 70°, giving d = 35,200/9 = 3,911.1 km.",
            "Subtracts longitudes (55° − 15° = 40°) instead of adding opposite W and E sides.",
            "Multiplies by sin 60° ≈ 0.866 instead of cos 60° = 0.5!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_11",
        topic = "Hollow Pipe Metal Shell Volume",
        examType = "WAEC",
        year = 2021,
        question = "A hollow cylindrical copper pipe is 14 cm long with outer diameter 12 cm and inner diameter 8 cm. Taking π = 22/7, calculate the volume of copper used.",
        options = listOf("704 cm³", "880 cm³", "1,584 cm³", "3,520 cm³"),
        correctIndex = 1,
        hint = "Halve both diameters FIRST: R = 6 cm, r = 4 cm! Then V = π(R² − r²)h = π(6−4)(6+4)h.",
        stepByStepSolution = "R = 6 cm, r = 4 cm. V = (22/7) × (6² − 4²) × 14 = (22/7) × 20 × 14 = 22 × 20 × 2 = 880 cm³.",
        waecMarkingScheme = "M1 for R = 6, r = 4; M1 for π(R² − r²)h; A1 for 880 cm³.",
        cognitiveLevel = "Application",
        remediationTip = "Halve BOTH diameters before applying π(R² − r²)h!",
        optionExplanations =
          listOf(
            "704 cm³ equals the empty inner bore volume πr²h = (22/7)×16×14.",
            "Correct! R = 6, r = 4 ⇒ V = (22/7)×(36 − 16)×14 = 880 cm³.",
            "1,584 cm³ equals the solid outer cylinder volume πR²h = (22/7)×36×14.",
            "3,520 cm³ forgets to halve diameters, computing (22/7)×(12² − 8²)×14 (= 4 × 880)!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_10_12",
        topic = "Truncated Conical Frustum Volume & Slant",
        examType = "WAEC",
        year = 2023,
        question = "Refer to the frustum diagram shown: the open conical bucket has top radius R = 9 cm, sealed bottom radius r = 3 cm, and vertical depth H = 8 cm. What are its exact Frustum Volume V (in terms of π) and Slant Side Length l?",
        options = listOf(
          "V = 288π cm³, l = 10 cm",
          "V = 312π cm³, l = 10 cm",
          "V = 312π cm³, l = √73 cm",
          "V = 324π cm³, l = 10 cm",
        ),
        correctIndex = 1,
        hint = "Use V = ⅓πH(R² + Rr + r²) or similar triangles h_small = 4 cm, and l = √(H² + (R − r)²).",
        stepByStepSolution = "h_small/(h_small+8) = 3/9 ⇒ h_small = 4 cm (H_big = 12 cm). V = ⅓π(81)(12) − ⅓π(9)(4) = 324π − 12π = 312π cm³. Radial step R − r = 6 cm ⇒ l = √(8² + 6²) = 10 cm.",
        waecMarkingScheme = "M1 for h_small = 4 cm or formula ⅓π(8)(81+27+9); A1 for 312π cm³; A1 for l = 10 cm.",
        cognitiveLevel = "Synthesis",
        remediationTip = "Frustum volume never averages radii; slant l uses radial difference (R − r).",
        diagramSpec = QuestionDiagramSpec.FRUSTUM_BUCKET_SLANT,
        optionExplanations =
          listOf(
            "288π uses the false average-radius cylinder trick π[(9+3)/2]²(8) = 36×8π = 288π.",
            "Correct! V = 324π − 12π = 312π cm³ and l = √(8² + (9−3)²) = √(64+36) = 10 cm.",
            "√73 wrongly uses √(H² + r²) = √(64 + 9) instead of radial difference (R − r) = 6 cm!",
            "324π is the volume of the full uncut large cone before subtracting the small removed cone (−12π).",
          ),
      ),
    )
}
