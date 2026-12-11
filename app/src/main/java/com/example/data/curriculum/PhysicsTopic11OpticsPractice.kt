package com.example.data.curriculum

/**
 * Worked examples, guided practice, Nigerian context scenarios, misconceptions,
 * applied mastery project, cheat sheet, and 12 original exam-style Mastery Quiz items
 * for Physics Topic 11 (Optics: Mirrors, Refraction (TIR), Fibre Optics, Lenses & Eye Defects).
 */
internal object PhysicsTopic11OpticsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Inclined Plane Mirrors, Mirror Rotation & Concave Mirror Formula",
        examSource = "JAMB UTME-Style Multi-Part Worked Problem (Foundation)",
        problemStatement =
          "(a) Two plane mirrors are inclined at an angle θ = 60° to each other with a candle placed symmetrically between them. How many images are formed? (b) A single plane mirror reflecting a fixed laser ray is rotated through 12°. Through what angle does the reflected ray turn? (c) An object 3.0 cm tall sits 18 cm in front of a concave mirror of radius of curvature R = 24 cm. Find the image distance v, magnification m, image height h_i, and nature.",
        steps =
          listOf(
            "Step 1 — (a) Inclined plane mirror formula: N = (360° / θ) − 1 = (360° / 60°) − 1 = 6 − 1 = 5 images.",
            "Step 2 — (b) When a plane mirror rotates through θ while the incident ray stays fixed, the reflected ray turns through 2θ = 2 × 12° = 24°.",
            "Step 3 — (c) Focal length of concave mirror (Real Is Positive): f = R / 2 = 24 / 2 = +12 cm.",
            "Step 4 — Mirror equation (M1): 1 / v = 1 / f − 1 / u = 1 / 12 − 1 / 18 = (3 − 2) / 36 = 1 / 36 ⇒ v = +36 cm (real, inverted, 36 cm in front of the mirror).",
            "Step 5 — Magnification m = v / u = 36 / 18 = 2.0; image height h_i = m × h_o = 2.0 × 3.0 = 6.0 cm (magnified).",
          ),
        finalAnswer = "(a) 5 images  |  (b) 24°  |  (c) v = +36 cm (real, inverted), m = 2.0, h_i = 6.0 cm",
        examinerTrap =
          "Plugging radius of curvature R = 24 cm directly as focal length f instead of halving (f = R/2 = 12 cm), or forgetting to subtract 1 in 360°/θ − 1!",
      ),
      WorkedExample(
        title = "Apparent Depth, Vertical Displacement & Snell's Law in Glass",
        examSource = "WAEC WASSCE-Style Worked Problem (Core)",
        problemStatement =
          "(a) A coin rests at the bottom of a clear swimming pool 2.0 m deep (n_water = 4/3). Calculate its apparent depth and how far it appears raised when viewed normally from above. (b) A ray of light enters a rectangular glass block (n_glass = 1.50) from air at an angle of incidence i = 30°. Calculate the angle of refraction r and the speed of light inside the glass (c = 3.0 × 10⁸ m s⁻¹).",
        steps =
          listOf(
            "Step 1 — (a) Real/Apparent depth law: n = Real Depth / Apparent Depth ⇒ Apparent Depth = 2.0 / (4/3) = 2.0 × 0.75 = 1.50 m.",
            "Step 2 — Vertical displacement (apparent rise): d = Real − Apparent = 2.0 − 1.50 = 0.50 m (check: t(1 − 1/n) = 2.0 × 1/4 = 0.50 m ✓).",
            "Step 3 — (b) Apply Snell's law (M1): n = sin i / sin r ⇒ sin r = sin 30° / 1.50 = 0.50 / 1.50 = 1/3 ≈ 0.3333.",
            "Step 4 — Take inverse sine (A1): r = sin⁻¹(0.3333) ≈ 19.5° (bends toward the normal, so r < i ✓).",
            "Step 5 — Speed of light in glass: v = c / n = (3.0 × 10⁸) / 1.50 = 2.0 × 10⁸ m s⁻¹ (frequency stays unchanged!).",
          ),
        finalAnswer = "(a) Apparent depth = 1.50 m, raised by 0.50 m  |  (b) r = 19.5°, v = 2.0 × 10⁸ m s⁻¹",
        examinerTrap =
          "Reporting apparent depth (1.50 m) when the question asks for vertical displacement ('appears raised by' = 0.50 m)!",
      ),
      WorkedExample(
        title = "Optical Fibre Core–Cladding TIR & Minimum Deviation in a Prism",
        examSource = "WAEC WASSCE Paper 2 Worked Problem (Core–Distinction)",
        problemStatement =
          "(a) A step-index optical fibre has a glass core of refractive index n₁ = 1.50 surrounded by cladding of refractive index n₂ = 1.20. Calculate the critical angle at the core–cladding boundary and compare it with a bare glass–air boundary (n_air = 1.00). (b) A ray passes symmetrically through an equilateral glass prism (A = 60°) producing a minimum deviation D_m = 30°. Determine the refractive index of the glass and the angles i and r inside the prism.",
        steps =
          listOf(
            "Step 1 — (a) Core–cladding TIR critical angle (dense core → less-dense cladding): sin c = n₂ / n₁ = 1.20 / 1.50 = 0.80 ⇒ c = sin⁻¹(0.80) ≈ 53.1°.",
            "Step 2 — Bare glass–air critical angle: sin c_air = 1.00 / 1.50 = 0.6667 ⇒ c_air ≈ 41.8°. Adding cladding raises c from 41.8° to 53.1° while protecting the core surface from scratches and moisture.",
            "Step 3 — (b) Minimum deviation prism formula (M1): n = sin[(A + D_m)/2] / sin(A / 2).",
            "Step 4 — Substitute A = 60° and D_m = 30°: n = sin[(60° + 30°)/2] / sin(60°/2) = sin 45° / sin 30° = (√2 / 2) / (1 / 2) = √2 ≈ 1.414.",
            "Step 5 — At symmetric minimum deviation: r₁ = r₂ = A / 2 = 30° and i = e = (A + D_m)/2 = 45° (check: D_m = 2i − A = 90° − 60° = 30° ✓).",
          ),
        finalAnswer = "(a) c_fibre = 53.1° (vs 41.8° in air)  |  (b) n = √2 ≈ 1.414, i = 45°, r = 30°",
        examinerTrap =
          "Using sin c = 1 / n_core = 1 / 1.50 inside a clad optical fibre instead of the ratio n_clad / n_core!",
      ),
      WorkedExample(
        title = "Convex Lens: Real vs Virtual Images & Touching Lens Power",
        examSource = "JAMB UTME-Style Comprehensive Worked Problem",
        problemStatement =
          "A thin converging (convex) lens has focal length f = +10 cm. (a) Find the image position v and magnification m when an object stands 30 cm from the lens. (b) Repeat when the object is moved inside the focus to 6.0 cm (magnifying glass). (c) Calculate the lens power P₁ in dioptres, then find the combined power and focal length when it touches a diverging lens of power P₂ = −4.0 D.",
        steps =
          listOf(
            "Step 1 — (a) For u = +30 cm, f = +10 cm: 1 / v = 1 / 10 − 1 / 30 = (3 − 1) / 30 = 2 / 30 = 1 / 15 ⇒ v = +15 cm (real, inverted, opposite side). Magnification m = 15 / 30 = 0.5.",
            "Step 2 — (b) For u = +6.0 cm, f = +10 cm: 1 / v = 1 / 10 − 1 / 6 = (3 − 5) / 30 = −2 / 30 = −1 / 15 ⇒ v = −15 cm (virtual, upright, same side as object). Magnification m = |−15| / 6.0 = 2.5.",
            "Step 3 — (c) Convert focal length to METRES first: f₁ = +10 cm = +0.10 m ⇒ P₁ = 1 / f₁ = 1 / 0.10 = +10.0 D.",
            "Step 4 — Touching thin lenses add power algebraically: P_total = P₁ + P₂ = +10.0 + (−4.0) = +6.0 D (still converging!).",
            "Step 5 — Combined focal length: f_total = 1 / P_total = 1 / 6.0 m = 100 / 6.0 ≈ +16.7 cm.",
          ),
        finalAnswer = "(a) v = +15 cm, m = 0.5 (real)  |  (b) v = −15 cm, m = 2.5 (virtual)  |  (c) P = +6.0 D, f = +16.7 cm",
        examinerTrap =
          "Forgetting to convert cm to metres before computing P = 1 / f (giving +0.1 D instead of +10.0 D)!",
      ),
      WorkedExample(
        title = "Prescribing Spectacle Lenses for Myopia & Hypermetropia",
        examSource = "WAEC WASSCE Paper 2 Distinction Problem",
        problemStatement =
          "(a) A short-sighted (myopic) student cannot see objects clearly beyond 50 cm (far point = 50 cm). Determine the type, focal length, and optical power of spectacles needed to view distant stars (u = ∞). (b) A long-sighted (hypermetropic) reader has a near point of 50 cm. Find the type, focal length, and power of reading glasses enabling clear reading at the standard near point of 25 cm.",
        steps =
          listOf(
            "Step 1 — (a) Myopia: the lens must form a VIRTUAL image of distant objects (u = ∞) at the student's far point (v = −50 cm, negative because virtual on object side!).",
            "Step 2 — Lens equation (M1): 1 / f = 1 / u + 1 / v = 1 / ∞ + 1 / (−50) = 0 − 1 / 50 ⇒ f = −50 cm = −0.50 m.",
            "Step 3 — Power (A1): P = 1 / (−0.50) = −2.0 D. Negative sign confirms a CONCAVE (diverging) lens.",
            "Step 4 — (b) Hypermetropia: to read a book at u = +25 cm, the lens must form a VIRTUAL image at the reader's own near point v = −50 cm.",
            "Step 5 — Lens equation (M1): 1 / f = 1 / 25 + 1 / (−50) = (2 − 1) / 50 = +1 / 50 ⇒ f = +50 cm = +0.50 m ⇒ P = 1 / (+0.50) = +2.0 D. Positive sign confirms a CONVEX (converging) lens.",
          ),
        finalAnswer = "(a) Concave: f = −50 cm, P = −2.0 D   |   (b) Convex: f = +50 cm, P = +2.0 D",
        examinerTrap =
          "Substituting positive v = +50 cm instead of negative v = −50 cm in hypermetropia (which wrongly yields 1/25 + 1/50 = 3/50 ⇒ f = 16.7 cm)!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "In a WAEC Paper 3 optical bench experiment, a convex lens casts a sharp REAL image 3 times the height of an illuminated wire gauze (m = 3.0) onto a white screen placed D = 80 cm from the gauze. Calculate (a) the object distance u and image distance v, (b) the focal length f and power P (in dioptres) of the lens, and (c) verify f using Bessel's conjugate displacement formula f = (D² − d²) / (4D) when the lens is slid to its second sharp position.",
      difficulty = "WAEC Paper 2 / Paper 3 Standard",
      estimatedMinutes = 6,
      hints =
        listOf(
          "Hint 1: Since m = v / u = 3, express v = 3u and substitute into total screen distance u + v = 80 cm.",
          "Hint 2: Plug u and v into 1/f = 1/u + 1/v, then convert f from cm to metres to find P = 1 / f.",
          "Hint 3: By reversibility of light, the second sharp position swaps u and v, so the lens shift distance is d = v − u.",
        ),
      expectedApproach =
        "Solve simultaneous equations v = 3u and u + v = 80 cm, evaluate f via the thin-lens equation and P = 100/f(cm), then cross-check with Bessel's displacement formula.",
      completeSolution =
        "(a) From m = v / u = 3 ⇒ v = 3u. Total separation: u + v = u + 3u = 4u = 80 cm ⇒ u = 20 cm and v = 3 × 20 = 60 cm.\n" +
          "(b) Thin-lens equation: 1/f = 1/20 + 1/60 = (3 + 1)/60 = 4/60 = 1/15 ⇒ f = +15.0 cm (= +0.15 m). Optical power P = 1 / 0.15 = +6.67 D.\n" +
          "(c) Second sharp image occurs at u' = 60 cm, v' = 20 cm (same size separation), so lens shift d = 60 − 20 = 40 cm. Bessel check: f = (D² − d²) / (4D) = (80² − 40²) / (4 × 80) = (6,400 − 1,600) / 320 = 4,800 / 320 = 15.0 cm ✓!",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "Undersea Fibre-Optic Cables in Lagos & Hospital Endoscopes",
        industryDomain = "Telecommunications & Biomedical Optics",
        narrative =
          "High-speed broadband reaching Nigeria lands along Victoria Island and Lekki through submarine fibre-optic cables such as MainOne, Glo-1, and 2Africa. Inside hair-thin ultra-pure silica glass cores (n_core ≈ 1.48–1.50) wrapped in slightly lower-index cladding (n_clad ≈ 1.46), infrared laser pulses strike the boundary steeper than the critical angle and bounce thousands of kilometres via Total Internal Reflection with almost zero loss and total immunity to lightning interference. The exact same flexible TIR fibre bundles let surgeons view inside the stomach via medical endoscopes without major incisions.",
        examConnection =
          "Directly covers JAMB Sec. 19 Fibre Optics & TIR: sin c = n_clad / n_core, core denser than cladding, advantages over copper cables (bandwidth, low attenuation, EMI immunity).",
      ),
      RealLifeScenario(
        title = "Shimmering Road Mirages on the Lagos–Ibadan & Abuja Expressways",
        industryDomain = "Atmospheric Optics & Road Safety",
        narrative =
          "Driving down hot black asphalt at midday under intense Nigerian sun, motorists frequently spot a flickering 'pool of water' reflecting distant vehicles ahead—yet the puddle vanishes as you approach! Superheated road air expands, becoming less dense with a slightly lower refractive index than cooler air layers above. Downward-travelling sky rays bend progressively away from the normal at successive warmer layers until angle of incidence exceeds the critical angle, triggering upward Total Internal Reflection into the driver's eye—creating an inverted virtual image of the sky!",
        examConnection =
          "Classic WAEC Paper 2 essay asking candidates to explain mirage formation with a labelled ray diagram showing continuous refraction + TIR.",
      ),
      RealLifeScenario(
        title = "School Eye-Screening Clinics & Prism Periscopes / Binoculars",
        industryDomain = "Optometry & Optical Instruments",
        narrative =
          "During secondary-school vision screenings across Nigeria, optometrists measure students' far points and near points before prescribing lenses in dioptres (P = 1/f). A student squinting at the whiteboard (myopia) receives negative-power concave lenses, whereas an older teacher holding textbooks at arm's length (hypermetropia/presbyopia) receives positive-power convex lenses. Meanwhile, naval periscopes and field binoculars replace silvered mirrors with 45°–90°–45° crown-glass TIR prisms (c ≈ 41.8° < 45°) to achieve crisp ~100% reflection free from ghost double images and humid coastal tarnishing.",
        examConnection =
          "Unifies eye defect ray diagrams, dioptre power calculations, and why 45° glass TIR prisms outperform silvered plane mirrors.",
      ),
      RealLifeScenario(
        title = "Vehicle Wing Mirrors, 'AMBULANCE' Lettering & Parabolic Headlamps",
        industryDomain = "Automotive Safety Engineering",
        narrative =
          "Look at three clever mirror principles working together on every Nigerian road: (1) side-view wing mirrors are CONVEX so they always form upright, diminished virtual images giving a sweeping wide field of view (hence the warning 'objects in mirror are closer than they appear'); (2) 'ECNALUBMA' is painted backwards on ambulance bonnets so lateral inversion in the driver's plane rear-view mirror flips it cleanly into 'AMBULANCE'; and (3) headlamp bulbs sit strictly at the principal focus F of a concave parabolic reflector to project an intense parallel beam down dark highways without spherical aberration.",
        examConnection =
          "Maps directly to JAMB/WAEC qualitative applications of plane, concave (parabolic), and convex mirrors.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "Virtual images cannot be seen with the eye or photographed.",
        whyStudentsBelieveIt = "Misinterpreting 'virtual' as 'imaginary' or 'invisible' because virtual images cannot be caught on a screen.",
        correctUnderstanding = "You see a virtual image every morning in your bathroom mirror and through a magnifying glass! Your eye's convex lens (or a camera lens) takes the diverging rays that merely appear to come from the virtual image and focuses them into a REAL image on your retina/sensor. 'Virtual' simply means rays do not physically pass through the image point, so a white paper screen placed there shows nothing.",
        avoidanceRule = "Real = caught on a screen (inverted); Virtual = viewed through optics/eye only (upright), never on a screen.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Total Internal Reflection occurs whenever light crosses ANY boundary at a large angle (even from air into glass).",
        whyStudentsBelieveIt = "Focusing only on 'i > c' and forgetting the mandatory optical-density direction condition.",
        correctUnderstanding = "When light travels from AIR (n = 1.0) into GLASS (n = 1.5), it bends TOWARD the normal (r < i). Even at i = 90° grazing incidence, r reaches only ~41.8° inside glass—so it can NEVER exceed 90°! TIR strictly requires TWO conditions: (1) light must travel from an optically DENSER medium toward a LESS dense medium (n₁ > n₂), AND (2) i > c.",
        avoidanceRule = "No TIR from Air → Glass! Always verify Dense → Less-dense FIRST before checking i > c.",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Covering the bottom half of a convex lens with black paper cuts off the bottom half of the image on the screen.",
        whyStudentsBelieveIt = "Thinking top rays only make the top of the image and bottom rays only make the bottom.",
        correctUnderstanding = "Every single point on the object sends millions of light rays through EVERY part of the entire lens. Blocking half the lens still allows rays from the entire object (top AND bottom) to pass through the uncovered half and focus into the COMPLETE, FULL image—only HALF as bright (dimmer)!",
        avoidanceRule = "Half-covered lens = FULL image, HALF brightness (never half an image!).",
      ),
      MisconceptionAnalysis(
        wrongBelief = "Mixing red and green light produces brown/muddy paint colour (just like mixing red and green poster paint).",
        whyStudentsBelieveIt = "Confusing ADDITIVE light mixing (screens/stage lamps) with SUBTRACTIVE pigment mixing (paints/inks).",
        correctUnderstanding = "For LIGHT (additive primaries Red, Green, Blue): Red + Green = YELLOW, Red + Blue = MAGENTA, Green + Blue = CYAN, and R + G + B = WHITE! Paints work by SUBTRACTING (absorbing) wavelengths: a red pigment absorbs green, while a green pigment absorbs red—so mixing them absorbs nearly all light and looks dark brown/black.",
        avoidanceRule = "Light ADDS (R+G=Yellow, R+G+B=White); Pigments/Filters SUBTRACT (absorb other wavelengths).",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "Lagos Fibre-Optic Landing Station, Eye Clinic & Security Optics Audit",
      format = "Applied Optics Engineering & Clinical Investigation (3 Verified Checks)",
      nigerianScenario =
        "You are consulting on a three-part optical engineering brief in Lagos: (1) verifying critical angle and pulse propagation speed for a step-index silica optical fibre linking Lekki to Ikeja, (2) writing the exact spectacle lens prescription for a short-sighted SS3 candidate at a school vision clinic, and (3) selecting optimal mirrors and prisms for a warehouse blind-corner safety mirror and a coastal marine periscope.",
      stages =
        listOf(
          "Compute sin c, critical angle, and infrared laser speed inside the clad optical fibre core.",
          "Determine corrective lens type, focal length, and dioptre power from a patient's far-point reading.",
          "Justify convex mirrors vs 45°–90°–45° TIR glass prisms for rugged, high-clarity field optics.",
        ),
      rubricCriteria =
        listOf(
          "Correct ratio sin c = n_clad / n_core (not 1 / n_core) and speed v = c / n_core.",
          "Accurate Real-Is-Positive sign convention (negative virtual far point v = −40 cm ⇒ concave negative power).",
          "Sound physical justification comparing field of view, upright image, ghost-image elimination, and 100% TIR reflectivity.",
        ),
      modelResponse =
        "• Optical Fibre Link: With n_core = 1.50 and n_clad = 1.35, TIR critical angle obeys sin c = n_clad / n_core = 1.35 / 1.50 = 0.90 (c ≈ 64.2°). Pulse speed inside the glass core is v = c / n_core = (3.0 × 10⁸) / 1.50 = 2.0 × 10⁸ m s⁻¹ (frequency remains unchanged).\n" +
          "• School Eye Clinic: A myopic candidate with far point 40 cm requires a virtual image of distant objects (u = ∞) at v = −40 cm. Using 1/f = 1/∞ + 1/(−40) gives f = −40 cm = −0.40 m, so P = 1 / (−0.40) = −2.5 D (concave / diverging lens).\n" +
          "• Warehouse & Marine Periscope: Fit a CONVEX mirror at the blind corner (always upright, diminished, wide field of view). Inside the marine periscope, use 45°–90°–45° glass TIR prisms (since 45° > c ≈ 41.8°): they deliver ~100% reflection, avoid front/back surface ghost double images, and never tarnish in salty coastal air.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_phys_11_1",
            criterionTitle = "Optical Fibre Critical Angle & Core Speed",
            prompt =
              "The Lekki–Ikeja step-index fibre has glass core refractive index n_core = 1.50 and cladding refractive index n_clad = 1.35 (c = 3.0 × 10⁸ m s⁻¹). What are sin c at the core–cladding boundary and the light speed v inside the core?",
            options = listOf(
              "sin c = 0.67, v = 2.0 × 10⁸ m s⁻¹",
              "sin c = 0.90, v = 2.0 × 10⁸ m s⁻¹",
              "sin c = 0.90, v = 4.5 × 10⁸ m s⁻¹",
              "sin c = 1.11, v = 2.22 × 10⁸ m s⁻¹",
            ),
            correctIndex = 1,
            feedback = "sin c = n_clad / n_core = 1.35 / 1.50 = 0.90 (c ≈ 64.2°), and pulse speed in core is v = (3.0 × 10⁸) / 1.50 = 2.0 × 10⁸ m s⁻¹.",
          ),
          ProjectVerificationTask(
            id = "vp_phys_11_2",
            criterionTitle = "Myopic Student Spectacle Prescription",
            prompt =
              "An SS3 student diagnosed with myopia has a far point of 40 cm (cannot see the distant board clearly beyond 40 cm). Which spectacle lens restores sharp distant vision?",
            options = listOf(
              "Convex lens, f = +40 cm, P = +2.5 D",
              "Concave lens, f = −40 cm, P = −2.5 D",
              "Concave lens, f = −40 cm, P = −0.025 D",
              "Cylindrical lens, f = +25 cm, P = +4.0 D",
            ),
            correctIndex = 1,
            feedback = "Distant object u = ∞ must form a virtual image at v = −40 cm: f = −40 cm = −0.40 m, giving P = 1 / (−0.40) = −2.5 D (concave lens).",
          ),
          ProjectVerificationTask(
            id = "vp_phys_11_3",
            criterionTitle = "Blind-Corner Mirror & Periscope Optics Selection",
            prompt =
              "Which optical combination gives the warehouse blind corner an upright wide-angle view AND gives the coastal marine periscope crisp ~100% reflection free of silver tarnishing or ghost double images?",
            options = listOf(
              "Concave corner mirror + thin plane mirrors in the periscope",
              "Convex corner mirror + 45°–90°–45° glass TIR prisms in the periscope",
              "Plane corner mirror + concave lenses in the periscope",
              "Convex corner mirror + ordinary back-silvered glass mirrors in the periscope",
            ),
            correctIndex = 1,
            feedback = "Convex mirrors always give upright wide-angle views, and 45°–90°–45° glass prisms reflect via 100% TIR (45° > 41.8°) with no ghost images or silvering corrosion.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview =
        "Light travels in straight lines at c = 3.0 × 10⁸ m s⁻¹ in vacuum (frequency f NEVER changes on refraction!). Under Real-Is-Positive: concave mirrors & convex lenses have +f; convex mirrors & concave lenses have −f; real images have +v (inverted), virtual images have −v (upright). TIR needs Dense → Less-dense AND i > c.",
      symbolLegend =
        listOf(
          "m = h_i / h_o = v / u — Linear magnification (pinhole, mirrors & lenses)",
          "N = (360° / θ) − 1 — Images between inclined plane mirrors; rotation turns ray by 2θ",
          "1/u + 1/v = 1/f — Universal mirror & thin-lens equation (f = R/2 for mirrors)",
          "n = sin i / sin r = c / v = λ_air / λ_med = Real / Apparent depth",
          "sin c = n₂ / n₁ (or 1/n in air) — Critical angle for Total Internal Reflection (n₁ > n₂)",
          "n = sin[(A + D_m)/2] / sin(A/2) — Triangular prism at minimum deviation",
          "P = 1 / f(m) = 100 / f(cm) — Optical power in Dioptres (D); touching: P = P₁ + P₂",
          "f = (D² − d²) / (4D) — Bessel's Paper 3 conjugate lens displacement formula",
        ),
      commonTraps =
        listOf(
          "Remember f = R / 2 for spherical mirrors — never plug radius R as f!",
          "Vertical displacement ('appears raised by') = Real − Apparent = t(1 − 1/n), NOT Apparent depth!",
          "TIR is IMPOSSIBLE from air into glass; always check n₁ > n₂ first!",
          "Convert focal length to METRES before computing lens power P = 1 / f!",
          "In eye prescriptions, v at the patient's far/near point is NEGATIVE (virtual image)!",
          "Violet bends MOST (shortest λ, highest n); Red bends LEAST in a glass prism!",
        ),
      memoryAid =
        "MYOPIA = Near-sighted (Short) → Focus IN FRONT → CONCAVE (−D) • HYPERMETROPIA = Far-sighted (Long) → Focus BEHIND → CONVEX (+D) • RICH MEN IN VENUS USE X-RAY GUNS (EM spectrum λ ↓, f ↑)!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_phy_11_1",
        topic = "Eye Defects",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Recall",
        question =
          "Short-sightedness (myopia), a vision defect in which parallel rays from distant objects focus in front of the retina, is corrected by wearing spectacles made of a:",
        options =
          listOf(
            "Convex (converging) lens",
            "Concave (diverging) lens",
            "Cylindrical lens",
            "Plane glass plate",
          ),
        correctIndex = 1,
        hint = "The myopic eye converges light too strongly — pick the lens that gently spreads incoming parallel rays.",
        stepByStepSolution =
          "In myopia, the eyeball is too long or the eye lens has too short a focal length, focusing distant light in front of the retina. A concave (diverging) lens of negative power slightly diverges the incoming rays before they enter the eye so the image shifts cleanly back onto the retina.",
        optionExplanations =
          listOf(
            "Incorrect — a convex lens converges rays even further forward; it corrects hypermetropia (long-sightedness).",
            "Correct — a concave (diverging) lens diverges incoming parallel rays so they focus cleanly onto the retina.",
            "Incorrect — a cylindrical lens corrects astigmatism (uneven corneal curvature), not simple myopia.",
            "Incorrect — a flat glass plate has zero optical power (P = 0 D) and cannot shift the focal plane.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 20 (Human Eye & Defects of Vision).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_2",
        topic = "Critical Angle & TIR",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Application",
        question =
          "A dense optical glass block has an absolute refractive index n = 2.0. Calculate its critical angle in air.",
        options = listOf("30°", "42°", "45°", "60°"),
        correctIndex = 0,
        hint = "Apply sin c = 1 / n for a dense medium bordering air.",
        stepByStepSolution =
          "At the critical angle c (ray heading from glass into air, r = 90°):\nsin c = 1 / n = 1 / 2.0 = 0.50 ⇒ c = sin⁻¹(0.50) = 30°.",
        waecMarkingScheme = "M1: sin c = 1 / n = 0.5; A1: c = 30°.",
        optionExplanations =
          listOf(
            "Correct — sin c = 1 / 2.0 = 0.5, and sin⁻¹(0.5) = 30°.",
            "Incorrect — 42° is the critical angle of ordinary crown glass (n ≈ 1.5), not n = 2.0.",
            "Incorrect — sin 45° ≈ 0.707 corresponds to n = √2 ≈ 1.41, not 2.0.",
            "Incorrect — confuses cosine with sine (cos 60° = 0.5, whereas sin 60° = 0.866).",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. III (Critical Angle & TIR).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_3",
        topic = "Curved Mirrors",
        examType = "JAMB",
        year = 2022,
        cognitiveLevel = "Comprehension",
        question =
          "Why are convex mirrors preferred over plane or concave mirrors as vehicle side-view driving mirrors?",
        options =
          listOf(
            "They produce magnified real images of distant trucks",
            "They form an upright image with a wider field of view",
            "They focus parallel headlamp beams into a sharp point",
            "They completely eliminate lateral inversion",
          ),
        correctIndex = 1,
        hint = "Recall the image produced by a convex mirror for ANY object distance.",
        stepByStepSolution =
          "For every real object position, a convex mirror produces a virtual, UPRIGHT, and diminished image — packing a much wider panorama (wider field of view) of trailing lanes into a compact mirror housing.",
        optionExplanations =
          listOf(
            "Incorrect — convex mirrors ALWAYS diminish images and never form real images of real objects.",
            "Correct — every object appears upright and diminished, giving drivers a significantly wider field of view.",
            "Incorrect — converging parallel rays to a real focus is the function of a concave mirror, not convex.",
            "Incorrect — convex mirrors still laterally invert left and right, just like plane mirrors.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 18 (Spherical Mirror Applications).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_4",
        topic = "Lens Power",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        question =
          "Calculate the optical power (in dioptres) of a thin convex lens whose focal length is +25 cm.",
        options = listOf("+0.04 D", "+2.5 D", "+4.0 D", "+25.0 D"),
        correctIndex = 2,
        hint = "Convert focal length strictly from centimetres to METRES before computing P = 1 / f.",
        stepByStepSolution =
          "Convert focal length to metres: f = +25 cm = +0.25 m.\nOptical power P = 1 / f = 1 / (+0.25) = +4.0 D (dioptres).",
        optionExplanations =
          listOf(
            "Incorrect — forgets to convert cm to metres (computes 1 / 25 = 0.04 instead of 1 / 0.25).",
            "Incorrect — shifts decimal point incorrectly (25 / 10 = 2.5).",
            "Correct — f = +0.25 m ⇒ P = 1 / 0.25 = +4.0 D.",
            "Incorrect — reports the focal length in cm directly instead of taking its reciprocal in metres.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 19 (Power of a Lens in Dioptres).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_5",
        topic = "Dispersion of Light",
        examType = "WAEC",
        year = 2021,
        cognitiveLevel = "Recall",
        question =
          "When a narrow beam of white light passes through a triangular glass prism to form a visible spectrum, which colour is deviated (bent) the MOST?",
        options = listOf("Red", "Yellow", "Green", "Violet"),
        correctIndex = 3,
        hint = "Shorter visible wavelengths travel slower in glass and therefore experience a higher refractive index.",
        stepByStepSolution =
          "Across ROYGBIV, violet has the shortest wavelength (and highest frequency), so it slows down the most inside glass (highest n_glass) and suffers the largest angle of deviation toward the prism base. Red bends the least.",
        waecMarkingScheme = "A1: Violet.",
        optionExplanations =
          listOf(
            "Incorrect — red has the longest visible wavelength, travels fastest in glass, and deviates the LEAST.",
            "Incorrect — yellow sits near the middle of the visible spectrum with intermediate deviation.",
            "Incorrect — green is deviated more than red and yellow, but noticeably less than blue, indigo, and violet.",
            "Correct — violet has the shortest wavelength and highest refractive index in glass, so it deviates MOST.",
          ),
        sourceBasis = "Original WAEC WASSCE-style item aligned with WAEC Physics Sec. III (Dispersion & Pure Spectrum).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_6",
        topic = "Mirror Formula",
        examType = "NECO",
        year = 2020,
        cognitiveLevel = "Application",
        question =
          "A concave mirror of focal length 12 cm forms a sharp real image 24 cm in front of the mirror. How far is the object from the mirror?",
        options = listOf("8.0 cm", "12.0 cm", "24.0 cm", "36.0 cm"),
        correctIndex = 2,
        hint = "Use 1/u + 1/v = 1/f with f = +12 cm and v = +24 cm (notice v = 2f!).",
        stepByStepSolution =
          "Under Real Is Positive, f = +12 cm and v = +24 cm (real):\n1/u = 1/f − 1/v = 1/12 − 1/24 = (2 − 1)/24 = 1/24 ⇒ u = 24.0 cm (object sits right at the centre of curvature C, giving a same-size real inverted image).",
        optionExplanations =
          listOf(
            "Incorrect — adds reciprocals instead of subtracting (1/12 + 1/24 = 3/24 ⇒ 8.0 cm).",
            "Incorrect — an object at f = 12 cm sends parallel rays forming an image at infinity, not 24 cm.",
            "Correct — 1/u = 1/12 − 1/24 = 1/24 ⇒ u = 24.0 cm (at C = 2f).",
            "Incorrect — wrongly adds f + v = 12 + 24 = 36 cm.",
          ),
        sourceBasis = "Original NECO SSCE-style item aligned with SSCE Physics (Spherical Mirror Equation).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_7",
        topic = "Plane Mirror Rotation",
        examType = "JAMB",
        year = 2023,
        cognitiveLevel = "Application",
        question =
          "A ray of light strikes a plane mirror along a fixed direction. If the mirror is rotated through an angle of 18° about an axis perpendicular to the plane of incidence, through what angle does the reflected ray rotate?",
        options = listOf("9°", "18°", "36°", "54°"),
        correctIndex = 2,
        hint = "Rotating the mirror rotates its normal by θ, changing BOTH i and r by θ.",
        stepByStepSolution =
          "Rotating a plane mirror by θ tilts the normal by θ, so the angle of incidence shifts by θ and the angle of reflection also shifts by θ. Total deflection of the reflected ray = 2θ = 2 × 18° = 36°.",
        optionExplanations =
          listOf(
            "Incorrect — halves the rotation angle (18° / 2 = 9°) instead of doubling it.",
            "Incorrect — gives the rotation of the normal line only (18°), forgetting that the reflected ray shifts relative to the new normal too.",
            "Correct — reflected ray rotates through twice the mirror's angle: 2 × 18° = 36°.",
            "Incorrect — triples the angle (3 × 18° = 54°).",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 18 (Reflection at Plane Surfaces).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_8",
        topic = "Thin Lens Equation",
        examType = "WAEC",
        year = 2022,
        cognitiveLevel = "Analysis",
        question =
          "The ray diagram shows an object placed beyond 2F in front of a convex lens of focal length f = +12 cm. If the object distance is u = 36 cm, calculate the image distance v and magnification m.",
        options =
          listOf(
            "v = +9.0 cm, m = 0.25 (real, diminished)",
            "v = +18.0 cm, m = 0.50 (real, inverted, diminished)",
            "v = −18.0 cm, m = 0.50 (virtual, upright, diminished)",
            "v = +24.0 cm, m = 0.67 (real, inverted, diminished)",
          ),
        correctIndex = 1,
        hint = "Apply 1/v = 1/f − 1/u with f = +12 cm and u = +36 cm; check that v lies between F' (12 cm) and 2F' (24 cm) as sketched.",
        stepByStepSolution =
          "Using 1/v = 1/f − 1/u = 1/12 − 1/36 = (3 − 1)/36 = 2/36 = 1/18 ⇒ v = +18.0 cm (between F' = 12 cm and 2F' = 24 cm, confirming the diagram!).\nPositive v denotes a REAL, inverted image.\nMagnification m = v / u = 18.0 / 36.0 = 0.50 (diminished).",
        waecMarkingScheme = "M1: 1/v = 1/12 − 1/36; A1: v = +18.0 cm (real, inverted); A1: m = 0.50.",
        diagramSpec = QuestionDiagramSpec.CONVEX_LENS_RAYS,
        optionExplanations =
          listOf(
            "Incorrect — adds 1/12 + 1/36 = 4/36 ⇒ 9.0 cm instead of subtracting 1/u.",
            "Correct — 1/v = 2/36 ⇒ v = +18.0 cm (between F' and 2F'), real & inverted, with m = 18/36 = 0.50.",
            "Incorrect — assigns a negative sign to v, yet a convex lens with u > f always produces a REAL (+v) inverted image.",
            "Incorrect — simply subtracts u − f = 36 − 12 = 24 cm instead of working with reciprocals.",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned with WAEC Physics Sec. III (Thin Converging Lenses).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_9",
        topic = "Fibre Optics & TIR",
        examType = "JAMB",
        year = 2020,
        cognitiveLevel = "Comprehension",
        question =
          "For laser data pulses to stay trapped inside a step-index optical fibre by Total Internal Reflection, which TWO conditions must hold simultaneously at the core–cladding interface?",
        options =
          listOf(
            "Light travels from a higher-index core toward a lower-index cladding, and i > c",
            "Light travels from a lower-index core toward a higher-index cladding, and i > c",
            "Light travels from a higher-index core toward a lower-index cladding, and i < c",
            "Core and cladding have identical refractive indices, and i = 90°",
          ),
        correctIndex = 0,
        hint = "TIR requires light attempting to speed up on leaving a denser medium at a steep angle beyond c.",
        stepByStepSolution =
          "Total Internal Reflection strictly requires: (1) light moving from an optically denser medium toward a less dense medium (n_core > n_clad), AND (2) angle of incidence i inside the core strictly GREATER than the critical angle c (where sin c = n_clad / n_core).",
        optionExplanations =
          listOf(
            "Correct — both mandatory TIR conditions are satisfied: n_core > n_clad AND angle of incidence i > c.",
            "Incorrect — if n_core < n_clad, rays bend toward the normal and leak out into the cladding regardless of angle.",
            "Incorrect — when i < c, the ray escapes via ordinary refraction into the cladding instead of undergoing TIR.",
            "Incorrect — equal refractive indices eliminate any optical boundary, so rays travel straight out unguided.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 19 (Total Internal Reflection & Fibre Optics).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_10",
        topic = "Prism Minimum Deviation",
        examType = "WAEC",
        year = 2023,
        cognitiveLevel = "Analysis",
        question =
          "In the equilateral glass prism diagram (refracting angle A = 60°), a monochromatic ray traverses symmetrically at minimum deviation D_m = 30° (i = e = 45°, r = 30°). Determine the refractive index n of the glass.",
        options = listOf("1.22", "1.41", "1.50", "1.73"),
        correctIndex = 1,
        hint = "Use n = sin[(A + D_m)/2] / sin(A/2) = sin 45° / sin 30°.",
        stepByStepSolution =
          "At minimum deviation:\nn = sin[(A + D_m)/2] / sin(A/2) = sin[(60° + 30°)/2] / sin(60°/2) = sin 45° / sin 30° = (√2 / 2) / (1 / 2) = √2 ≈ 1.41.",
        waecMarkingScheme = "M1: n = sin[(60°+30°)/2] / sin(30°) = sin 45° / sin 30°; A1: n = √2 ≈ 1.41.",
        diagramSpec = QuestionDiagramSpec.GLASS_PRISM_DEVIATION,
        optionExplanations =
          listOf(
            "Incorrect — computes sin 60° / sin 45° ≈ 1.22 instead of sin 45° / sin 30°.",
            "Correct — sin 45° / sin 30° = 0.7071 / 0.5000 = √2 ≈ 1.41.",
            "Incorrect — memorised textbook value for crown glass (which would give D_m ≈ 37°, not 30°!).",
            "Incorrect — computes sin 60° / sin 30° = √3 ≈ 1.73, substituting A directly instead of (A + D_m)/2.",
          ),
        sourceBasis = "Original WAEC WASSCE-style diagram item aligned with WAEC Physics Sec. III & Paper 3 (Triangular Prism Refraction).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_11",
        topic = "Optical Instruments",
        examType = "JAMB",
        year = 2021,
        cognitiveLevel = "Application",
        question =
          "An astronomical refracting telescope is set in normal adjustment (final image at infinity) using an objective lens of focal length 60 cm and an eyepiece of focal length 5.0 cm. Find its angular magnification M and the distance L between the two lenses.",
        options =
          listOf(
            "M = 12, L = 55 cm",
            "M = 55, L = 65 cm",
            "M = 12, L = 65 cm",
            "M = 300, L = 65 cm",
          ),
        correctIndex = 2,
        hint = "In normal adjustment of an astronomical telescope (two convex lenses): M = f_o / f_e and L = f_o + f_e.",
        stepByStepSolution =
          "Angular magnification M = f_o / f_e = 60 / 5.0 = 12.\nSeparation (tube length) L = f_o + f_e = 60 + 5.0 = 65 cm (the principal foci coincide between the lenses).",
        optionExplanations =
          listOf(
            "Incorrect — L = f_o − f_e = 55 cm applies to a Galilean telescope (concave eyepiece), not an astronomical telescope.",
            "Incorrect — subtracts 60 − 5 = 55 instead of dividing 60 / 5 for angular magnification.",
            "Correct — M = 60 / 5 = 12 and lens separation L = 60 + 5 = 65 cm.",
            "Incorrect — multiplies f_o × f_e = 300 instead of taking the ratio f_o / f_e.",
          ),
        sourceBasis = "Original JAMB UTME-style item aligned with JAMB Physics Sec. 20 (Astronomical Telescope).",
      ),
      PracticeQuestion(
        id = "ex_phy_11_12",
        topic = "Real & Apparent Depth",
        examType = "WAEC",
        year = 2020,
        cognitiveLevel = "Analysis",
        question =
          "A flat optical pin sits underneath a transparent rectangular glass slab of thickness 12.0 cm and refractive index 1.50. When viewed vertically from above, by how much does the pin appear RAISED (vertical displacement)?",
        options = listOf("4.0 cm", "6.0 cm", "8.0 cm", "18.0 cm"),
        correctIndex = 0,
        hint = "First find apparent depth = Real / n, THEN subtract it from 12.0 cm!",
        stepByStepSolution =
          "Apparent depth = Real depth / n = 12.0 / 1.50 = 8.0 cm.\nVertical displacement (distance raised) = Real − Apparent = 12.0 − 8.0 = 4.0 cm.\n(Direct shortcut: d = t(1 − 1/n) = 12.0 × (1 − 2/3) = 4.0 cm.)",
        waecMarkingScheme = "M1: Apparent depth = 12.0 / 1.5 = 8.0 cm; A1: Raised by 12.0 − 8.0 = 4.0 cm.",
        optionExplanations =
          listOf(
            "Correct — apparent depth is 8.0 cm, so the pin appears raised by 12.0 − 8.0 = 4.0 cm.",
            "Incorrect — divides the thickness by 2 instead of applying t(1 − 1/n).",
            "Incorrect — classic examiner trap! 8.0 cm is the APPARENT DEPTH from the top surface, NOT the vertical displacement!",
            "Incorrect — multiplies 12.0 × 1.5 = 18.0 cm (making the glass appear deeper instead of shallower).",
          ),
        sourceBasis = "Original WAEC WASSCE-style practical item aligned with WAEC Paper 3 (Apparent Depth by No-Parallax Method).",
      ),
    )
}
