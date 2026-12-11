package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 11
 * (Trigonometry, Special Angles, CAST Quadrants, Elevation/Depression, Sine & Cosine Rules & Bearings).
 */
internal object MathTopic11TrigBearingsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Calculator-Free CAST Identities & Obtuse Triple Evaluation",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) Given that cos θ = −12/13 and θ lies in the third quadrant (180° < θ < 270°), find the exact value of (sin θ − tan θ). (b) Evaluate without a calculator: sin 30° cos 60° + tan 45° cos 120°.",
        steps =
          listOf(
            "Step 1 (a) — Build a 5-12-13 right triangle: |cos θ| = 12/13 ⇒ |sin θ| = 5/13 and |tan θ| = 5/12.",
            "Step 2 (a) — Apply Quadrant 3 CAST signs (Tan +, while Sin −): sin θ = −5/13 and tan θ = +5/12.",
            "Step 3 (a) — Compute sin θ − tan θ = −5/13 − 5/12 = (−60 − 65) / 156 = −125/156.",
            "Step 4 (b) — Substitute special angles & Q2 cos 120° = −cos 60° = −½: (½)(½) + (1)(−½) = ¼ − ½ = −¼.",
          ),
        finalAnswer = "(a) −125/156   |   (b) −1/4",
        examinerTrap =
          "Forgetting that sin θ is NEGATIVE in Quadrant 3 while tan θ is POSITIVE, or treating cos 120° as +½!",
      ),
      WorkedExample(
        title = "Solving Trigonometric Equations & Wave Transformations (0° ≤ x ≤ 360°)",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "(a) Solve 2 sin²θ + sin θ − 1 = 0 for ALL angles in 0° ≤ θ ≤ 360°. (b) State the amplitude, period, and minimum value of y = 4 − 3 sin(2x).",
        steps =
          listOf(
            "Step 1 (a) — Factor as a quadratic in s = sin θ: (2 sin θ − 1)(sin θ + 1) = 0.",
            "Step 2 (a) — Branch 1: sin θ = +½ ⇒ acute α = 30° in Q1 & Q2 ⇒ θ = 30°, 150°.",
            "Step 3 (a) — Branch 2: sin θ = −1 ⇒ vertical bottom of unit circle ⇒ θ = 270°. Full solution set: 30°, 150°, 270°.",
            "Step 4 (b) — Amplitude = |−3| = 3; Period = 360° / 2 = 180°; Minimum occurs at sin(2x) = +1 ⇒ y_min = 4 − 3(1) = 1.",
          ),
        finalAnswer = "(a) θ ∈ {30°, 150°, 270°}   |   (b) Amp = 3, Period = 180°, Min = 1",
        examinerTrap =
          "Dropping 150° or 270° from the 0°..360° range, or flipping minimum/maximum when coefficient −3 is negative!",
      ),
      WorkedExample(
        title = "Two-Station Angle of Elevation With Observer Eye Height",
        examSource = "WAEC WASSCE-Style Elevation & Depression Problem",
        problemStatement =
          "A surveyor 1.5 m tall stands on level ground at P and observes the top T of a vertical radio mast at angle of elevation 30°. Walking 20√3 m horizontally straight toward the mast to Q, the angle of elevation rises to 60°. Calculate the total height of the mast above ground.",
        steps =
          listOf(
            "Step 1 — Draw horizontal eye line 1.5 m above ground; let h be the height of mast top T ABOVE eye level, and x = horizontal distance from Q to mast.",
            "Step 2 — From Q: tan 60° = h / x ⇒ √3 = h / x ⇒ x = h / √3.",
            "Step 3 — From P: tan 30° = h / (x + 20√3) ⇒ 1/√3 = h / (x + 20√3) ⇒ x + 20√3 = h√3.",
            "Step 4 — Substitute x = h/√3: (h√3 − h/√3) = 20√3 ⇒ 2h / √3 = 20√3 ⇒ h = 30 m. Add eye height: Total mast height = 30 + 1.5 = 31.5 m.",
          ),
        finalAnswer = "31.5 m above ground",
        examinerTrap =
          "Stopping at h = 30 m without adding the surveyor's 1.5 m eye height!",
      ),
      WorkedExample(
        title = "Obtuse Cosine Rule, Sine Rule & Area ½ab sin C in ΔXYZ",
        examSource = "JAMB / WAEC Non-Right Triangle Problem",
        problemStatement =
          "In ΔXYZ, side x = 7 cm, side y = 8 cm, and enclosed angle ∠Z = 120°. Without a calculator, calculate (a) exact side z, (b) exact area of ΔXYZ, and (c) exact value of sin X.",
        steps =
          listOf(
            "Step 1 (a) — Apply Cosine Rule noting cos 120° = −cos 60° = −½: z² = 7² + 8² − 2(7)(8)(−½) = 49 + 64 + 56 = 169.",
            "Step 2 (a) — Take positive square root: z = √169 = 13 cm (exact 7-8-13 obtuse triangle!).",
            "Step 3 (b) — Area = ½ x y sin Z = ½ (7)(8)(sin 120°) = 28 × (√3/2) = 14√3 cm².",
            "Step 4 (c) — Apply Sine Rule: sin X / 7 = sin 120° / 13 ⇒ sin X = 7(√3/2) / 13 = (7√3) / 26.",
          ),
        finalAnswer = "(a) z = 13 cm   |   (b) Area = 14√3 cm²   |   (c) sin X = (7√3)/26",
        examinerTrap =
          "Subtracting 56 instead of adding +56 in z² = 49 + 64 − 2(7)(8)cos 120° (which produces fake √57)!",
      ),
      WorkedExample(
        title = "Two-Leg Coastal Bearing Journey With Back-Bearing & Return Course",
        examSource = "WAEC WASSCE-Style Paper 2 Full Bearings Problem",
        problemStatement =
          "A trawler leaves jetty O and sails 12 km to A on bearing 040°. From A, it turns and sails 16 km to buoy B on bearing 130°. Calculate (a) back-bearing of O from A, (b) direct distance OB, and (c) the 3-figure bearing of B from O (given tan⁻¹(4/3) ≈ 53.1°).",
        steps =
          listOf(
            "Step 1 (a) — Draw parallel North arrows at O and A. Because 040° < 180°, Back-bearing of O from A = 040° + 180° = 220°.",
            "Step 2 (b) — At A, line AO points along 220° and leg AB heads along 130°. Therefore interior ∠OAB = 220° − 130° = 90°!",
            "Step 3 (b) — By Pythagoras on right ΔOAB: OB = √(12² + 16²) = √(144 + 256) = √400 = 20 km (scaled 3-4-5 triple!).",
            "Step 4 (c) — Inside ΔOAB, tan ∠AOB = Opp / Adj = 16 / 12 = 4/3 ⇒ ∠AOB ≈ 53.1°. Turning clockwise past OA (040°), Bearing of B from O = 040° + 53.1° = 093.1° (≈ 093°).",
          ),
        finalAnswer = "(a) 220°   |   (b) OB = 20 km   |   (c) 093° (or 093.1°)",
        examinerTrap =
          "Plugging raw bearing 130° or 130° − 40° blindly without drawing parallel North lines at BOTH O and A first!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "A Nigerian Navy patrol boat leaves port O and sails 6 km on bearing 030° to beacon A, then turns and sails 8 km on bearing 120° to station B. Draw parallel North lines at O and A to find: (a) Back-bearing of O from A, (b) interior angle ∠OAB, (c) straight-line return distance OB, and (d) 3-figure bearing of B from O (use tan⁻¹(4/3) ≈ 53.1°).",
      difficulty = "JAMB / WAEC Core Bearings Synthesis",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Because 030° < 180°, Back-bearing of O from A is 030° + 180° = 210°.",
          "Hint 2: Compare AO (210°) with AB (120°) at point A: ∠OAB = 210° − 120° = 90° (right triangle!).",
          "Hint 3: OB = √(6² + 8²) = 10 km; clockwise from OA adds tan⁻¹(8/6) = 53.1° onto 030°.",
        ),
      expectedApproach =
        "Parallel North lines → Back-bearing 210° → interior 90° → Pythagoras OB = 10 km → clockwise bearing 030° + 53.1°.",
      completeSolution =
        "(a) Back-bearing O from A = 030° + 180° = 210°.\n" +
          "(b) Interior ∠OAB = 210° − 120° = 90°.\n" +
          "(c) Right ΔOAB ⇒ OB = √(6² + 8²) = 10 km.\n" +
          "(d) tan ∠AOB = 8/6 = 4/3 ⇒ ∠AOB ≈ 53.1° ⇒ Bearing of B from O = 030° + 53.1° = 083.1° (≈ 083°).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Bonny–Port Harcourt Maritime Shipping Channels & Back-Bearings",
        industryDomain = "Maritime Pilotage & Coastguard Navigation",
        narrative =
          "Harbour pilots guiding LNG tankers along the Bonny River estuary log 3-figure headings clockwise from True North (000°–359°) and immediately pair every leg with its ±180° reciprocal return heading before turning buoys.",
        examConnection = "Directly mirrors two-leg bearing vector sketches and back-bearing deductions.",
      ),
      RealLifeScenario(
        title = "Aso Rock / GSM Mast Height Surveying by Theodolite",
        industryDomain = "Land Surveying & Civil Construction",
        narrative =
          "When rocky terrain prevents measuring directly to the base of a telecom mast or cliff, surveyors step back a known baseline d between two horizontal stations and solve h from the change in elevation angle.",
        examConnection = "Applies two-station elevation subtraction d = h(cot α − cot β) and eye-height correction.",
      ),
      RealLifeScenario(
        title = "Offshore Helicopter Rescue Triangle Routing (Lagos / Escravos)",
        industryDomain = "Aviation Dispatch & Search-and-Rescue",
        narrative =
          "When crosswinds divert a rescue helicopter onto a second non-perpendicular leg, dispatchers compute direct fuel-saving return range via obtuse Cosine Rule and return bearing via Sine Rule.",
        examConnection = "Models obtuse −2bc cos A Cosine Rule sign flips and bearing additions.",
      ),
      RealLifeScenario(
        title = "TCN 50 Hz Alternating-Current Sinusoidal Waveforms",
        industryDomain = "Electrical Engineering & Power Systems",
        narrative =
          "Alternating grid voltage V(t) = V₀ sin(ωt) oscillates symmetrically above and below zero across four quadrant phases, matching trig wave amplitude, frequency scaling, and multiple phase crossings.",
        examConnection = "Connects amplitude/period transformations of y = a sin(bx) + c to real AC waveforms.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Angle of depression from a cliff top is measured downward from the vertical cliff wall.",
        whyStudentsBelieveIt = "The tower stands vertically straight down in front of the student, tempting them to place the angle between wall and sightline.",
        correctUnderstanding = "BOTH angles of elevation and depression are measured strictly from a HORIZONTAL line! Depression from cliff top equals Elevation from sea level by Z-alternate angles.",
        avoidanceRule = "Always sketch a dashed horizontal eye-level line FIRST before labelling any angle of depression.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "In Cosine Rule a² = b² + c² − 2bc cos A, you ALWAYS subtract 2bc|cos A| regardless of whether A is obtuse.",
        whyStudentsBelieveIt = "Seeing the minus sign printed in the formula makes students ignore the negative sign inside cos(120°) = −0.5.",
        correctUnderstanding = "For obtuse angles (90° < A < 180°), cos A is NEGATIVE by CAST Q2, so −2bc(cos A) multiplies two negatives into a POSITIVE addition!",
        avoidanceRule = "Write cos 120° = −½ in parentheses BEFORE evaluating the −2bc term.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The back-bearing of A from B is simply 360° − Forward Bearing.",
        whyStudentsBelieveIt = "Students confuse reversing a direction (half-turn = 180°) with reflecting/completing a full circle (360°).",
        correctUnderstanding = "Reversing a straight arrow reverses by 180° (a straight line), so Back-Bearing = Forward ± 180° (add if < 180°, subtract if ≥ 180°).",
        avoidanceRule = "North-South straight line = 180° flip; check opposite compass quadrant (NE 040° ↔ SW 220°).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "The period of y = sin(3x) is 3 × 360° = 1080°, and maximum of 5 − 2 cos x is 5 + 2 = 7 only at cos x = +1.",
        whyStudentsBelieveIt = "Learners multiply the number 3 outside instead of noticing horizontal compression, and plug +1 blindly for maxima.",
        correctUnderstanding = "Multiplying x by 3 packs 3 waves into 360°, shrinking Period to 360°/3 = 120°; for 5 − 2 cos x, max value occurs when cos x = −1 ⇒ 5 − 2(−1) = 7.",
        avoidanceRule = "Period = 360° / b (divide by b!); test BOTH trig extremes +1 and −1.",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Bonny Offshore Rescue Helicopter Navigation & Trig Calibration Audit",
      format = "Applied Survey, Sine/Cosine Rule & 3-Figure Flight-Dispatch Check",
      nigerianScenario =
        "You are calibrating compass dispatch logs for an offshore rescue helicopter flying two legs off the Niger Delta coast, verifying calculator-free CAST values and 3-figure headings.",
      stages =
        listOf(
          "Stage 1 — Opposite-Pair Triangle Solver: Apply exact special-angle Sine Rule ratios cleanly without decimals.",
          "Stage 2 — CAST Second-Quadrant Evaluation: Compute non-calculator exact obtuse trig values with strict Quadrant 2 signs.",
          "Stage 3 — Multi-Leg Compass Navigation: Track North-clockwise 3-figure headings across orthogonal East/South legs.",
        ),
      rubricCriteria =
        listOf(
          "Selects Sine Rule cleanly when holding an opposite angle–side pair and rationalizes special-angle surds accurately.",
          "Applies Quadrant 2 CAST negative sign strictly to cos θ for 90° < θ < 180°.",
          "Expresses final compass headings clockwise from True North using 3 digits.",
        ),
      modelResponse =
        "Stage 1: Given a = 10 cm, ∠A = 30°, ∠B = 45°, Sine Rule gives b = (10 sin 45°)/sin 30° = [10(√2/2)] / (1/2) = 10√2 cm.\n" +
          "Stage 2: cos 150° sits in Quadrant 2 (reference α = 180° − 150° = 30°), where cosine is negative ⇒ cos 150° = −cos 30° = −√3/2.\n" +
          "Stage 3: Travelling 12 km East (090°) then equal 12 km South (180°) lands along South-East halfway at 090° + 45° = 135°.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_11_1",
            criterionTitle = "Sine Rule Ambiguity & Selection",
            prompt = "In triangle ABC, a = 10 cm, ∠A = 30°, and ∠B = 45°. Find exact side b.",
            options = listOf("10√2 cm", "5√2 cm", "20 cm", "10√3 cm"),
            correctIndex = 0,
            feedback = "b = (a sin 45°) / sin 30° = [10(√2/2)] / (1/2) = 10√2 cm.",
          ),
          ProjectVerificationTask(
            id = "vp_math_11_2",
            criterionTitle = "Non-Calculator CAST Exact Value",
            prompt = "Evaluate cos 150° without calculator using second-quadrant CAST signs.",
            options = listOf("+√3/2", "−√3/2", "−1/2", "+1/2"),
            correctIndex = 1,
            feedback = "In Quadrant II, cosine is negative: cos 150° = −cos 30° = −√3/2.",
          ),
          ProjectVerificationTask(
            id = "vp_math_11_3",
            criterionTitle = "Three-Figure Aviation Bearing",
            prompt = "A ship sails 12 km East from O, then 12 km South. Express the straight-line bearing from O cleanly.",
            options = listOf("045°", "135°", "225°", "315°"),
            correctIndex = 1,
            feedback = "East (090°) + 45° Southward in equal legs puts target along South-East = 135°.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "SOH-CAH-TOA + sin²θ+cos²θ=1; Special 30/45/60°; CAST Q2(180−α) Q3(180+α) Q4(360−α); Sine pair; Cosine SAS/SSS; Bearings CW from North.",
      symbolLegend =
        listOf(
          "sin(30,45,60°) = ½, √2/2, √3/2",
          "cos 120° = −½ (flips Cosine − to +!)",
          "Area = ½ab sin C; Period = 360°/b",
          "Back Bearing = Fwd ± 180°",
        ),
      commonTraps =
        listOf(
          "Measuring depression from vertical tower instead of HORIZONTAL",
          "Forgetting −2bc(cos 120°) turns into POSITIVE addition (+bc)",
          "Measuring from TO station instead of FROM station on bearings",
          "Using 180° as period for sin/cos (that is ONLY for tan x!)",
        ),
      memoryAid = "CAST All-Students-Take-Chemistry; Clockwise From North in 3 Digits!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_11_1",
        topic = "CAST Identity & Obtuse Triple",
        examType = "JAMB",
        year = 2023,
        question = "If sin θ = 5/13 and θ is OBTUSE (90° < θ < 180°), find the exact value of (cos θ + tan θ).",
        options = listOf("−209/156", "−79/156", "+209/156", "−17/13"),
        correctIndex = 0,
        hint = "Use a 5-12-13 right triangle with Quadrant 2 negative signs: cos θ = −12/13 and tan θ = −5/12.",
        stepByStepSolution = "In Q2 (obtuse), cos θ = −12/13 and tan θ = −5/12. Adding: (−144 − 65)/156 = −209/156.",
        waecMarkingScheme = "M1 for cos θ = −12/13 and tan θ = −5/12; A1 for −209/156.",
        cognitiveLevel = "Application",
        remediationTip = "Keep BOTH cos θ and tan θ negative in Quadrant 2!",
        optionExplanations =
          listOf(
            "Correct! Q2 gives cos θ = −12/13 and tan θ = −5/12, summing to (−144 − 65)/156 = −209/156.",
            "−79/156 forgets that tan θ is ALSO negative in Q2, computing −12/13 + 5/12 = −79/156.",
            "+209/156 takes both cos θ and tan θ as positive (valid only in Quadrant 1, not obtuse!).",
            "−17/13 wrongly adds numerators (−12 − 5)/13 without taking a common denominator 156.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_2",
        topic = "Special Angles Without Calculator",
        examType = "JAMB",
        year = 2022,
        question = "Evaluate without using tables: (sin 60° cos 30° + sin 30° cos 60°) / tan² 60°.",
        options = listOf("1/3", "1", "√3/3", "2/3"),
        correctIndex = 0,
        hint = "Numerator = (√3/2)(√3/2) + (½)(½) = 3/4 + 1/4 = 1; denominator tan² 60° = (√3)² = 3!",
        stepByStepSolution = "(3/4 + 1/4) / 3 = 1 / 3.",
        waecMarkingScheme = "M1 for 3/4 + 1/4 = 1; M1 for tan²60° = 3; A1 for 1/3.",
        cognitiveLevel = "Application",
        remediationTip = "Notice sin²60° + cos²60° = 1 also simplifies the numerator immediately!",
        optionExplanations =
          listOf(
            "Correct! Numerator equals 3/4 + 1/4 = 1 and denominator (√3)² = 3, giving 1/3.",
            "1 leaves out dividing by tan² 60° = 3.",
            "√3/3 forgets to square tan 60° = √3 in the denominator.",
            "2/3 comes from computing √3/2 × √3/2 wrongly or halving incorrectly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_3",
        topic = "Complementary Co-Functions",
        examType = "JAMB",
        year = 2021,
        question = "If cos(2x + 12°) = sin(x + 18°) for acute angles, evaluate tan(3x).",
        options = listOf("1/√3", "1", "√3", "√3/2"),
        correctIndex = 2,
        hint = "cos α = sin β (acute) ⇒ α + β = 90°. Solve for x first, then evaluate tan(3x)!",
        stepByStepSolution = "(2x + 12°) + (x + 18°) = 90° ⇒ 3x + 30° = 90° ⇒ 3x = 60° ⇒ tan(60°) = √3.",
        waecMarkingScheme = "M1 for 3x = 60°; A1 for tan 60° = √3.",
        cognitiveLevel = "Application",
        remediationTip = "Co-functions equate complements summing to 90°, not equal arguments!",
        optionExplanations =
          listOf(
            "1/√3 is tan 30° (or value of tan 20° mistake), whereas 3x = 60° gives tan 60°.",
            "1 is tan 45°; 3x equals 60°, not 45°.",
            "Correct! 3x + 30° = 90° ⇒ 3x = 60°, and exact tan 60° = √3.",
            "√3/2 is sin 60° (or cos 30°), not tan 60°.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_4",
        topic = "CAST Trig Equations in [0°, 360°]",
        examType = "WAEC",
        year = 2023,
        question = "Find ALL values of θ in 0° ≤ θ ≤ 360° satisfying 2 cos θ + √3 = 0.",
        options = listOf("30° and 330°", "120° and 240°", "150° and 210°", "150° and 330°"),
        correctIndex = 2,
        hint = "cos θ = −√3/2 ⇒ acute reference α = 30°. Cosine is NEGATIVE in Quadrants 2 (180−α) and 3 (180+α).",
        stepByStepSolution = "cos θ = −√3/2 ⇒ α = 30° ⇒ Q2 = 180° − 30° = 150° and Q3 = 180° + 30° = 210°.",
        waecMarkingScheme = "M1 for cos θ = −√3/2 (α = 30°); A1 for 150°, A1 for 210°.",
        cognitiveLevel = "Application",
        remediationTip = "Always place acute α into BOTH quadrants selected by CAST!",
        optionExplanations =
          listOf(
            "30° and 330° satisfy cos θ = +√3/2 (Q1 and Q4), ignoring the minus sign.",
            "120° and 240° use reference α = 60° (cos θ = −1/2) instead of α = 30°.",
            "Correct! α = 30° placed in negative-cosine Q2 & Q3 yields 150° and 210°.",
            "150° and 330° mix one negative-cosine angle (Q2) with one positive-cosine angle (Q4).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_5",
        topic = "Trig Graph Period & Bounds",
        examType = "JAMB",
        year = 2022,
        question = "State the PERIOD and MINIMUM value of the curve y = 6 − 5 cos(4x).",
        options = listOf(
          "Period = 90°, Minimum = 1",
          "Period = 90°, Minimum = 11",
          "Period = 45°, Minimum = 1",
          "Period = 1440°, Minimum = −5",
        ),
        correctIndex = 0,
        hint = "Period = 360° / 4. Minimum of 6 − 5 cos(4x) happens when cos(4x) reaches its HIGHEST value +1!",
        stepByStepSolution = "Period = 360° / 4 = 90°. Minimum y occurs when cos(4x) = +1: y_min = 6 − 5(1) = 1.",
        waecMarkingScheme = "A1 for Period = 90°; A1 for Minimum = 1.",
        cognitiveLevel = "Comprehension",
        remediationTip = "Horizontal multiplier b divides 360°; subtracting a cosine reverses max/min endpoints.",
        optionExplanations =
          listOf(
            "Correct! Period = 360°/4 = 90°, and setting cos(4x) = +1 minimizes 6 − 5(1) = 1.",
            "11 is the MAXIMUM value (at cos 4x = −1: 6 − 5(−1) = 11), not the minimum.",
            "45° divides 180° instead of 360° (tangent rule applied wrongly to cosine).",
            "1440° multiplies 360° × 4 instead of dividing by 4.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_6",
        topic = "Elevation With Observer Eye Height",
        examType = "WAEC",
        year = 2020,
        question = "A surveyor 1.4 m tall stands 20√3 m from the foot of a vertical mast and measures the top's angle of elevation as 30°. Calculate the total height of the mast above ground.",
        options = listOf("20.0 m", "21.4 m", "60.0 m", "61.4 m"),
        correctIndex = 1,
        hint = "Height above eyes = 20√3 × tan 30° = 20 m. Now remember to add observer eye height 1.4 m!",
        stepByStepSolution = "Vertical leg above eye level = 20√3 × (1/√3) = 20 m. Total mast height = 20 + 1.4 = 21.4 m.",
        waecMarkingScheme = "M1 for 20√3 × tan 30° = 20 m; M1 for + 1.4; A1 for 21.4 m.",
        cognitiveLevel = "Application",
        remediationTip = "Never forget the observer's eye height above level ground!",
        optionExplanations =
          listOf(
            "20.0 m is only the height ABOVE the surveyor's eyes, leaving out the 1.4 m eye level.",
            "Correct! 20√3 × (1/√3) = 20 m above eye level ⇒ 20 + 1.4 = 21.4 m total.",
            "60.0 m multiplies by tan 60° = √3 instead of tan 30° = 1/√3.",
            "61.4 m uses √3 instead of 1/√3 before adding 1.4 m.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_7",
        topic = "Two-Boat Depression Separation",
        examType = "WAEC",
        year = 2022,
        question = "From the top of a 30 m cliff, two buoys on OPPOSITE sides of the cliff are seen at angles of depression 30° and 45°. Find the exact distance between the two buoys.",
        options = listOf("30(√3 − 1) m", "30(√3 + 1) m", "10√3 + 30 m", "60 m"),
        correctIndex = 1,
        hint = "Opposite sides ⇒ ADD horizontal bases! Boat 1: 30/tan 30° = 30√3 m; Boat 2: 30/tan 45° = 30 m.",
        stepByStepSolution = "x₁ = 30 / (1/√3) = 30√3 m; x₂ = 30 / 1 = 30 m. Opposite sides add: 30√3 + 30 = 30(√3 + 1) m.",
        waecMarkingScheme = "M1 for 30√3 and 30; M1 for adding opposite bases; A1 for 30(√3+1) m.",
        cognitiveLevel = "Analysis",
        remediationTip = "Check 'OPPOSITE sides' (add x₁ + x₂) vs 'SAME side' (subtract x₁ − x₂)!",
        optionExplanations =
          listOf(
            "30(√3 − 1) m subtracts the bases, which holds only when both buoys sit on the SAME side of the cliff.",
            "Correct! Opposite sides sum horizontal legs: 30√3 + 30 = 30(√3 + 1) m.",
            "10√3 + 30 m uses 30 tan 30° = 10√3 instead of 30 / tan 30° = 30√3.",
            "60 m approximates √3 wrongly as 1.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_8",
        topic = "Sine Rule Exact Ratio",
        examType = "NECO",
        year = 2021,
        question = "In ΔPQR, p = 12 cm, ∠P = 30°, and ∠Q = 45°. Calculate the exact length of side q.",
        options = listOf("6√2 cm", "12√2 cm", "12√3 cm", "24 cm"),
        correctIndex = 1,
        hint = "Apply Sine Rule q / sin 45° = 12 / sin 30° using sin 45° = √2/2 and sin 30° = 1/2.",
        stepByStepSolution = "q = 12 × (√2/2) / (1/2) = 12√2 cm.",
        waecMarkingScheme = "M1 for q/sin 45° = 12/sin 30°; A1 for 12√2 cm.",
        cognitiveLevel = "Application",
        remediationTip = "Pair every side with the sine of its strictly OPPOSITE angle.",
        optionExplanations =
          listOf(
            "6√2 cm forgets dividing by sin 30° = 1/2 (evaluating 12 × √2/2 only).",
            "Correct! q = [12 × (√2/2)] / (1/2) = 12√2 cm.",
            "12√3 cm uses sin 60° = √3/2 instead of sin 45° = √2/2.",
            "24 cm replaces sin 45° with 1 (giving 12 / 0.5 = 24 cm).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_9",
        topic = "Obtuse Cosine Rule Sign Flip",
        examType = "JAMB",
        year = 2023,
        question = "In ΔABC, a = 5 cm, b = 3 cm, and enclosed angle ∠C = 120°. Find the exact length of side c.",
        options = listOf("√19 cm", "4 cm", "7 cm", "8 cm"),
        correctIndex = 2,
        hint = "Remember cos 120° = −1/2 is NEGATIVE! Plug into c² = 5² + 3² − 2(5)(3) cos 120°.",
        stepByStepSolution = "c² = 25 + 9 − 2(5)(3)(−½) = 34 + 15 = 49 ⇒ c = 7 cm.",
        waecMarkingScheme = "M1 for cos 120° = −0.5; M1 for 25 + 9 + 15 = 49; A1 for 7 cm.",
        cognitiveLevel = "Application",
        remediationTip = "Negative cosine turns −2ab cos C into PLUS when C > 90°!",
        optionExplanations =
          listOf(
            "√19 cm forgets the minus sign on cos 120° (computing 25 + 9 − 15 = 19).",
            "4 cm wrongly subtracts or assumes a 3-4-5 right triangle with hypotenuse 5.",
            "Correct! cos 120° = −1/2 ⇒ c² = 25 + 9 + 15 = 49 ⇒ c = 7 cm.",
            "8 cm adds adjacent sides 5 + 3 directly (degenerate straight line).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_10",
        topic = "Ambiguous SSA Triangle Count",
        examType = "JAMB",
        year = 2022,
        question = "How many DISTINCT triangles ΔABC can be drawn with ∠A = 30°, side b = 10 cm, and opposite side a = 6 cm?",
        options = listOf(
          "0 triangles (impossible)",
          "1 unique right triangle",
          "2 triangles (one acute B, one obtuse B)",
          "Infinitely many triangles",
        ),
        correctIndex = 2,
        hint = "Compare side a = 6 cm against perpendicular altitude b sin A = 10 sin 30° = 5 cm AND against b = 10 cm!",
        stepByStepSolution = "Altitude h = b sin 30° = 5 cm. Since h = 5 < a = 6 < b = 10, side a swings to cut the baseline TWICE (at acute B₁ and obtuse B₂ = 180° − B₁) ⇒ 2 distinct triangles!",
        waecMarkingScheme = "M1 for h = 5 cm < 6 < 10; A1 for 2 distinct triangles.",
        cognitiveLevel = "Analysis",
        remediationTip = "Whenever b sin A < a < b with acute A, SSA produces the Ambiguous Two-Triangle Case!",
        optionExplanations =
          listOf(
            "Impossible happens only if a < b sin A (i.e., a < 5 cm here).",
            "A single right triangle occurs only when a = b sin A = 5 cm, or a unique oblique when a ≥ b = 10 cm.",
            "Correct! Because 5 < 6 < 10 (b sin A < a < b), side a makes 2 distinct valid triangles.",
            "Fixed A, b, and a allow at most 2 intersection points on the ray, never infinitely many.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_11",
        topic = "Compass & 3-Figure Back Bearing",
        examType = "JAMB",
        year = 2020,
        question = "If town Y lies on a compass direction of N 52° W from town X, what is the 3-figure bearing of X FROM Y?",
        options = listOf("052°", "128°", "232°", "308°"),
        correctIndex = 1,
        hint = "N 52° W = 360° − 52° = 308° (bearing of Y from X). Now subtract 180° for the back-bearing of X from Y!",
        stepByStepSolution = "Bearing(Y from X) = 360° − 52° = 308°. Since 308° ≥ 180°, Bearing(X from Y) = 308° − 180° = 128° (equivalently S 52° E).",
        waecMarkingScheme = "M1 for 308°; A1 for 308° − 180° = 128°.",
        cognitiveLevel = "Application",
        remediationTip = "Check opposite compass quadrant: N 52° W reversed is always S 52° E = 180° − 52° = 128°!",
        optionExplanations =
          listOf(
            "052° is N 52° E rather than the reversed S 52° E heading.",
            "Correct! Forward N 52° W = 308°, so back-bearing = 308° − 180° = 128°.",
            "232° adds 180° + 52° (S 52° W) instead of subtracting 52° from 180°.",
            "308° is the forward bearing of Y from X, not X from Y!",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_11_12",
        topic = "Two-Leg Bearing Navigation Triangle",
        examType = "WAEC",
        year = 2023,
        question = "Refer to the two-leg navigation schematic: a trawler sails 12 km from O to P on bearing 040°, then 16 km from P to Q on bearing 130°. Using tan⁻¹(4/3) ≈ 53.1°, find the straight distance OQ and the 3-figure bearing of Q from O.",
        options = listOf(
          "OQ = 20 km, bearing = 053.1°",
          "OQ = 20 km, bearing = 093.1°",
          "OQ = 28 km, bearing = 093.1°",
          "OQ = 20 km, bearing = 130°",
        ),
        correctIndex = 1,
        hint = "Back-bearing O from P = 040° + 180° = 220° ⇒ interior ∠OPQ = 220° − 130° = 90°! Add ∠POQ = 53.1° clockwise past 040°.",
        stepByStepSolution = "At P, back-bearing PO = 220°, so ∠OPQ = 220° − 130° = 90°. Right ΔOPQ gives OQ = √(12² + 16²) = 20 km. tan∠POQ = 16/12 = 4/3 ⇒ 53.1°. Bearing(Q from O) = 040° + 53.1° = 093.1°.",
        waecMarkingScheme = "M1 for ∠OPQ = 90°; A1 for OQ = 20 km; M1+A1 for 040° + 53.1° = 093.1°.",
        cognitiveLevel = "Synthesis",
        remediationTip = "Add interior triangle angle clockwise onto leg 1's bearing when Q turns clockwise past OP!",
        diagramSpec = QuestionDiagramSpec.BEARINGS_TWO_LEG_TRIANGLE,
        optionExplanations =
          listOf(
            "053.1° omits the initial 040° direction of leg OP before turning clockwise by 53.1°!",
            "Correct! ∠OPQ = 220° − 130° = 90° ⇒ OQ = 20 km and bearing = 040° + 53.1° = 093.1°.",
            "28 km merely adds leg lengths 12 + 16 instead of using Pythagoras hypotenuse 20 km.",
            "130° copies the second leg's bearing instead of the resultant bearing from O.",
          ),
      ),
    )
}
