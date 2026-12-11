package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 09:
 * Circle Theorems, Chord Symmetry, Tangents, Alternate Segment, Intersecting Chords & Loci (Mathematics Module 03).
 * Mapped explicitly to JAMB UTME Sec. 3.2 & WAEC WASSCE Circle Geometry & Loci.
 */
object MathTopic09CircleLoci {

  val lesson: Lesson =
    Lesson(
      id = "math_09_circle_theorems_loci",
      moduleId = "math_mod_3",
      subjectId = "mathematics",
      title = "Circle Theorems & Loci Constructions",
      durationMinutes = 50,
      syllabusTag = "JAMB Sec. 3.2 • WAEC Circle Geometry & Loci",
      prerequisites =
        listOf(
          "Isosceles triangle base-angle symmetry and angle-sum theorems from Topic 08",
          "Pythagoras' theorem and quadratic factoring for secant/chord lengths",
        ),
      dependencySummary =
        "Unlocks sector/arc mensuration in Topic 10, navigation bearing tangents in Topic 11, and Cartesian circle equations (x−h)² + (y−k)² = r² in Topic 12.",
      learningOutcomes =
        listOf(
          "Apply Perpendicular Bisector of a Chord symmetry (r² = d² + (L/2)²) and compute distances between parallel chords on same vs opposite sides of centre O.",
          "Relate Central Angle = 2 × Circumference Angle carefully matching minor vs reflex arcs, including the 90° Semicircle Theorem.",
          "Deduce equal angles in the same segment and apply Cyclic Quadrilateral rules (Opp = 180°, Exterior = Opp Interior).",
          "Use Radius ⊥ Tangent (90°) and two-tangent equality (TA = TB) to solve tangent-kite angles and horizon distances.",
          "Prove and compute angles using the Alternate Segment Theorem and solve chord/secant intersections via AX·XB = CX·XD and PT² = PA·PB.",
          "Describe all 4 fundamental geometric loci (Circle, Perpendicular Bisector, Angle Bisector, Parallel Rails) plus compound region intersections.",
          "Construct standard compass-and-straightedge angles (60°, 90°, 45°, 75°, 105°) and compose formal WAEC Paper 2 circle proofs.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 3.2 (Euclidean Circle Theorems, Tangents, Intersecting Chords & Loci)",
          waecSection = "WAEC WASSCE General Mathematics Sec. C (Circle Theorems, Tangents, Loci & Ruler-Compass Constructions)",
          jambObjectives =
            listOf(
              "Calculate chord lengths, radius-distance gaps (same vs opposite sides of O), and central/circumference angles.",
              "Apply semicircle, same-segment, cyclic quadrilateral, radius-tangent, and alternate-segment theorems.",
              "Determine internal chord & external tangent-secant products and identify single or intersecting geometric loci.",
            ),
          waecObjectives =
            listOf(
              "Write formal Paper 2 step-by-step proofs naming exact circle theorem reasons for each angle deduction.",
              "Construct accurate perpendicular bisectors, angle bisectors, 60°/90°/75°/105° angles, and shaded bounded loci regions.",
              "Prove equal tangents from an external point (TA = TB) and deduce cyclic tangent-kite supplementarity.",
            ),
          overlapSummary =
            "Both boards test centre-perpendicular chord bisection, Centre = 2×Circumference (minor vs reflex arc guard), Semicircle 90°, Same Segment, Cyclic Opposite = 180°, Tangent ⊥ Radius, Alternate Segment, Intersecting Chords, and standard Loci.",
          jambSpecificFocus =
            "Parallel chords two-case gaps (d₁ ± d₂), reflex central angles on minor arcs, cyclic exterior shortcut (Ext = Opp Int), whole-secant PT² = PA·PB, and compound loci inequalities.",
          waecSpecificFocus =
            "Paper 2 bracketed theorem reasons on multi-step cyclic diagrams plus precision straightedge-and-compasses constructions without protractor.",
          waecPracticalFocus =
            "Arc & Endpoint Discipline: Always trace which arc (minor vs major) faces O vs rim C; anchor external secants from P as Near × WHOLE; verify all 4 cyclic vertices sit strictly ON the circumference!",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 3.2: Circle Geometry & Loci)",
              "WAEC WASSCE General Mathematics Syllabus (Circle Theorems & Geometric Constructions)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Books 2–3)",
              "MAN (Mathematical Association of Nigeria) — Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Chord Perpendicular Bisector",
            definition = "Line from circle centre O perpendicular to chord AB cuts AB into two equal halves AM = MB = L/2.",
            simpleMeaning = "Drop 90° from the center onto any chord and it slices the chord cleanly in half!",
            examUsage = "Forms right triangle OMA giving r² = d² + (L/2)² immediately.",
          ),
          VocabularyEntry(
            term = "Major vs Minor Arc",
            definition = "Longer (> 180°) vs shorter (< 180°) portion of a circumference split by chord AB.",
            simpleMeaning = "Minor = short rim; Major = long rim!",
            examUsage = "Central ∠AOB < 180° doubles circumference angles standing on the MAJOR arc, while REFLEX ∠AOB doubles angles on the MINOR arc!",
          ),
          VocabularyEntry(
            term = "Cyclic Quadrilateral",
            definition = "Four-sided polygon whose vertices ALL sit directly on the circumference of a single circle.",
            simpleMeaning = "Every single corner touches the circular rim — opposite corners always sum to 180°.",
            examUsage = "Exterior angle at ANY corner equals the opposite interior angle automatically.",
          ),
          VocabularyEntry(
            term = "Tangent & Normal Radius",
            definition = "Line touching a circle at exactly one contact point P, sitting strictly perpendicular (90°) to radius OP.",
            simpleMeaning = "A tangent grazes the circle rim at 90° to its wheel spoke.",
            examUsage = "Two tangents from external point T have equal lengths TA = TB and form kite ∠AOB + ∠ATB = 180°.",
          ),
          VocabularyEntry(
            term = "Alternate Segment Theorem",
            definition = "Angle between a tangent and a chord drawn at contact point P equals the circumference angle subtended by that chord in the opposite segment.",
            simpleMeaning = "Tangent-to-chord angle matches the far corner inside the triangle leaning on that chord!",
            examUsage = "Look straight across the chord into the triangle's far rim vertex — never add to 90° blindly.",
          ),
          VocabularyEntry(
            term = "Power of a Point (Secant / Chord)",
            definition = "Invariant segment product PA·PB = PC·PD for any line through P cutting the circle at A and B (degenerating to PT² when tangent).",
            simpleMeaning = "Inside crossings multiply pieces; outside secants multiply Near × FULL line back to P!",
            examUsage = "Always expand PB = PA + AB before solving PT² = PA·PB.",
          ),
          VocabularyEntry(
            term = "Geometric Locus",
            definition = "Set of ALL points satisfying one or more strict geometric distance/angle conditions.",
            simpleMeaning = "The path or shaded zone traced by a moving point obeying fixed distance rules.",
            examUsage = "2 fixed points → Perpendicular Bisector; 2 crossing lines → Angle Bisectors.",
          ),
          VocabularyEntry(
            term = "Bisection & 60° Compass Constructions",
            definition = "Euclidean straightedge-and-compasses procedures building exact 60° equilateral arcs and halving angles or chords cleanly.",
            simpleMeaning = "Never use a protractor in WAEC constructions — keep visible compass arcs clean!",
            examUsage = "Build 75° by bisecting the 30° gap between 60° and 90°.",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Chord Symmetry From Centre O & Parallel Chord Distance Cases",
            explanation =
              "A straight line joining circle centre `O` to the **midpoint `M`** of chord `AB` meets `AB` at **`90°`** (conversely, dropping `OM ⊥ AB` bisects `AB` so `AM = MB = L/2`). Equal chords lie **equidistant from `O`**, and diameter `2r` is the longest possible chord.\n\n" +
                "• **Pythagoras Engine**: Triangle `ΔOMA` always gives `r² = d² + (L/2)²`, linking radius `r`, chord length `L`, and centre distance `d`.\n" +
                "• **Two Parallel Chords Trap**: Given two parallel chords of distances `d₁` and `d₂` from `O`, ALWAYS check WHICH side of `O` they sit on:\n" +
                "  1) **Opposite sides of `O`**: Perpendicular gap `= d₁ + d₂`!\n" +
                "  2) **Same side of `O`**: Perpendicular gap `= |d₁ − d₂|`!",
            keyFormula = "r^2 = d^2 + \\left(\\frac{L}{2}\\right)^2 \\quad | \\quad \\text{Gap} = d_1 + d_2\\; (\\text{opp}) \\;\\text{or}\\; |d_1 - d_2|\\; (\\text{same})",
            mechanismWhyHow =
              "Why must the perpendicular from O bisect every chord AB? Triangles ΔOMA and ΔOMB share right angle 90°, hypotenuse OA = OB = r, and common leg OM — satisfying RHS congruence identically so AM = MB!",
            examTip =
              "When JAMB asks 'find the possible distances between parallel chords of 16 cm and 12 cm in radius 10 cm' without stating side, BOTH 6 + 8 = 14 cm AND 8 − 6 = 2 cm are valid!",
            animationKey = "chord_center_bisection",
            keyDistinctions =
              listOf(
                "Parallel chords on OPPOSITE sides add distances (d₁ + d₂) vs chords on the SAME side subtract distances (|d₁ − d₂|).",
                "Always halve full chord length L BEFORE squaring in r² = d² + (L/2)²!",
                "Intersection of perpendicular bisectors of ANY two non-parallel chords pinpoints exact circle centre O.",
              ),
            examTestAngles =
              listOf(
                "Finding radius r, chord length L, or distance d from centre via Pythagoras triples (3–4–5, 5–12–13, 8–15–17)",
                "Parallel chord gaps across same vs opposite sides of O",
                "Finding bridge archway height / sagitta (r − d) given horizontal span L and radius r",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A chord of length 30 cm lies 8 cm from the centre of a circle. Find the diameter of the circle.",
                  options = listOf("34 cm", "17 cm", "68 cm", "38 cm"),
                  correctIndex = 0,
                  hint = "Halve the chord first (30/2 = 15 cm), solve radius r = √(15² + 8²), and DOUBLE radius for DIAMETER!",
                  explanation = "Half-chord = 15 cm ⇒ r = √(15² + 8²) = √(225 + 64) = √289 = 17 cm ⇒ Diameter = 2 × 17 = 34 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Radius r = 17 cm gives diameter 2r = 34 cm cleanly!",
                      "Incorrect — reports RADIUS (17 cm) instead of DIAMETER (2r = 34 cm)!",
                      "Incorrect — uses full chord 30 instead of half-chord 15 (√(900+64) ≠ 34, or doubles 34).",
                      "Incorrect — simply adds 30 + 8 = 38 instead of using Pythagoras.",
                    ),
                ),
                MicroDrill(
                  prompt = "Two parallel chords of lengths 24 cm and 10 cm lie on the SAME side of the centre of a circle of radius 13 cm. What is their perpendicular distance apart?",
                  options = listOf("7 cm", "17 cm", "12 cm", "5 cm"),
                  correctIndex = 0,
                  hint = "SAME side of centre O subtracts distances: d₁ = √(13² − 12²) = 5 cm and d₂ = √(13² − 5²) = 12 cm!",
                  explanation = "From centre O, d₁ = 5 cm and d₂ = 12 cm; since both chords lie on the SAME side, Gap = 12 − 5 = 7 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Both chords lie on the same side of O, so distance = 12 − 5 = 7 cm!",
                      "Incorrect — adds 12 + 5 = 17 cm (valid ONLY on OPPOSITE sides of O!).",
                      "Incorrect — reports d₂ = 12 cm alone.",
                      "Incorrect — reports d₁ = 5 cm alone.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Angle at Centre (2θ), Semicircle 90° & Reflex Arc Guard",
            explanation =
              "An angle subtended by an arc `AB` at centre `O` is strictly **TWICE** the angle subtended by that **SAME arc** at any circumference point `C` (`∠AOB = 2∠ACB`).\n\n" +
                "• **Reflex vs Minor Guardrail**: If `C` lies on the **MAJOR** arc, pair `∠ACB` with **minor** `∠AOB`. If `D` sits on the **MINOR** arc, its central angle is **REFLEX `∠AOB = 360° − minor ∠AOB`**!\n" +
                "• **Semicircle Theorem (90° Special Case)**: When `AB` passes straight through `O` (Diameter = `180°` central angle), circumference angle `∠ACB = ½ × 180° = 90°` automatically!\n" +
                "• **Hidden Radii Trick**: Notice `OA = OB = OC = r` turns `ΔOAB` and `ΔOBC` into **isosceles triangles** (`∠OAB = ∠OBA`) — WAEC hides these without drawing equal-length tick marks!",
            keyFormula = "\\angle_{\\text{centre}} = 2\\angle_{\\text{circ}} \\quad | \\quad \\angle_{\\text{semicircle}} = 90^\\circ \\quad | \\quad OA = OB = r",
            mechanismWhyHow =
              "Why does ∠AOB always equal 2∠ACB? Drawing diameter CO produced to D splits ΔOAC and ΔOBC into two isosceles triangles (OA=OC=OB=r), whose exterior angles at O equal 2∠OCA and 2∠OCB—summing cleanly to 2∠ACB!",
            examTip =
              "Spot centre O FIRST in any circle diagram! Mark every segment touching O as EQUAL radius r (= isosceles base angles!) and mark any chord straight through O with a 90° square!",
            animationKey = "center_angle_semicircle",
            keyDistinctions =
              listOf(
                "Minor central angle (< 180°) doubles rim angles on the MAJOR arc vs REFLEX central angle (> 180°) doubles rim angles on the MINOR arc!",
                "Diameter through centre O ALWAYS creates 90° on circumference vs arbitrary chords do NOT create 90° unless proven perpendicular.",
                "Adding one radius OC inside ΔABC often solves 'impossible' rim problems instantly via equal base angles!",
              ),
            examTestAngles =
              listOf(
                "Finding minor central angle or reflex angle given a minor-arc or major-arc rim angle",
                "Semicircle 90° diameter combined with external secant or parallel chords",
                "Using invisible equal radii OA = OB inside ΔOAB to transfer angles around O",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a circle with centre O, chord PQ subtends central ∠POQ = 136°, and point M sits on the MINOR arc PQ. Find ∠PMQ.",
                  options = listOf("112°", "68°", "224°", "44°"),
                  correctIndex = 0,
                  hint = "Point M sits on the MINOR arc facing O, so pair ∠PMQ with REFLEX ∠POQ = 360° − 136° = 224°!",
                  explanation = "Reflex ∠POQ = 360° − 136° = 224° ⇒ ∠PMQ = ½ × 224° = 112° (verifiable via cyclic sum 68° + 112° = 180°)!",
                  optionExplanations =
                    listOf(
                      "Correct! Minor-arc vertex M receives half of reflex 224°, giving exact 112°!",
                      "Incorrect — halves minor 136° = 68° (which sits on the MAJOR arc, NOT minor arc M!).",
                      "Incorrect — stops at reflex central angle 224° without dividing by 2.",
                      "Incorrect — computes (180° − 136°) without dividing or checking circle arc.",
                    ),
                ),
                MicroDrill(
                  prompt = "AB is a diameter of circle centre O, and point C sits on the rim with ∠CAB = 28°. Radius OC is drawn. Calculate ∠OCB.",
                  options = listOf("62°", "28°", "56°", "90°"),
                  correctIndex = 0,
                  hint = "Notice OA = OC = r makes ΔOAC isosceles (∠OCA = 28°), AND ∠ACB = 90° because AB is a diameter!",
                  explanation = "∠ACB = 90° (semicircle) and ∠OCA = ∠OAC = 28° (OA = OC = r) ⇒ ∠OCB = 90° − 28° = 62°!",
                  optionExplanations =
                    listOf(
                      "Correct! Semicircle 90° minus isosceles ∠OCA = 28° leaves ∠OCB = 62°!",
                      "Incorrect — reports ∠OCA = 28° instead of ∠OCB.",
                      "Incorrect — doubles 28° to central ∠BOC = 56° instead of finding rim angle ∠OCB.",
                      "Incorrect — treats ∠OCB as the whole 90° semicircle angle.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Angles in Same Segment & Cyclic Quadrilateral Dual Rules",
            explanation =
              "• **Angles in the Same Segment ('Bow-Tie' Rule)**: Any two rim vertices `C` and `D` sitting on the SAME side of chord `AB` subtend strictly **EQUAL angles**: `∠ACB = ∠ADB`!\n" +
                "• **Cyclic Quadrilateral (All 4 Corners ON Circumference!)**:\n" +
                "  1) **Opposite Interior Rule**: Opposite angles sum to **`180°`** (`∠A + ∠C = 180°`, `∠B + ∠D = 180°`).\n" +
                "  2) **Exterior Angle Shortcut**: Extending side `BC` to `E` makes exterior `∠DCE` equal directly to **Opposite Interior `∠A`**!\n" +
                "  3) **Converse Cyclic Test**: If any 4-sided shape has opposite angles summing to `180°` (or equal angles on one base), a circle passes cleanly through all 4 vertices!",
            keyFormula = "\\angle_{1} = \\angle_{2}\\;(\\text{same seg.}) \\quad | \\quad \\angle A + \\angle C = 180^\\circ \\quad | \\quad \\text{Ext} = \\text{Opp Int}",
            mechanismWhyHow =
              "Why do opposite cyclic angles always total 180°? Two opposite corners A and C face opposite minor and major arcs whose central angles sum cleanly to one complete circle 360°; dividing by 2 gives ∠A + ∠C = 360°/2 = 180°!",
            examTip =
              "Check EVERY vertex of a 4-sided shape touches the rim before applying Cyclic Opposites = 180°! Notice cyclic diagonals form two distinct 'bow-tie' equal-angle pairs at once!",
            animationKey = "cyclic_quad_same_segment",
            keyDistinctions =
              listOf(
                "All 4 corners MUST touch the circle perimeter to be Cyclic (arrowhead OACB with vertex O at centre is NOT cyclic!).",
                "Exterior angle of cyclic quad = OPPOSITE interior angle (not adjacent!) — fastest 1-step UTME shortcut.",
                "Combining Parallel Chords AD ∥ BC inside a circle forces an ISOSCELES trapezium (equal sides AB = DC and equal base angles!).",
              ),
            examTestAngles =
              listOf(
                "Bow-tie equal-angle transfers across crossing chords AC & BD inside cyclic quadrilaterals",
                "Exterior cyclic angle equations linking outside triangles to opposite interior corners",
                "Parallel lines inside a circle (AB ∥ DC) forcing co-interior 180° AND cyclic opposite 180° simultaneously",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In cyclic quadrilateral PQRS, diagonal QS makes ∠SQP = 32° while ∠QPS = 112°. Calculate ∠PRS.",
                  options = listOf("32°", "68°", "112°", "40°"),
                  correctIndex = 0,
                  hint = "Look at chord PS! Both ∠SQP and ∠PRS stand on chord PS in the exact same segment!",
                  explanation = "Both ∠SQP and ∠PRS subtend the SAME chord PS in the same segment ⇒ ∠PRS = ∠SQP = 32° immediately!",
                  optionExplanations =
                    listOf(
                      "Correct! Both ∠PQS and ∠PRS stand on chord PS in the same segment, forcing equality 32°!",
                      "Incorrect — takes opposite supplementary 180° − 112° = 68° (which equals whole ∠QRS, not ∠PRS!).",
                      "Incorrect — copies ∠QPS = 112°.",
                      "Incorrect — subtracts 112° − 72° unnecessarily.",
                    ),
                ),
                MicroDrill(
                  prompt = "Four points A, B, C, D sit consecutively around a circle, with AB ∥ DC and ∠DAB = 105°. Calculate ∠ADC.",
                  options = listOf("75°", "105°", "150°", "90°"),
                  correctIndex = 0,
                  hint = "Since AB ∥ DC, angles ∠DAB and ∠ADC sit as C-co-interior angles along leg AD (summing to 180°)!",
                  explanation = "Co-interior ∠ADC = 180° − 105° = 75° (and by cyclic opps ∠BCD = 180° − 105° = 75°, proving cyclic trapezium ABCD is isosceles!).",
                  optionExplanations =
                    listOf(
                      "Correct! Co-interior C-angle along AD gives 180° − 105° = 75°!",
                      "Incorrect — assumes opposite base angles ∠DAB and ∠ADC equal instead of supplementary (= 180°).",
                      "Incorrect — doubles 75° falsely.",
                      "Incorrect — treats leg AD as perpendicular.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Tangents: Radius ⊥ Tangent (90°), Two-Tangent Symmetry (TA = TB) & Tangent Kite",
            explanation =
              "• **Radius Meets Tangent at `90°`**: Radius `OP` drawn straight to contact point `P` always hits the tangent at an exact right angle (`∠OPT = 90°`), locking Pythagoras `OT² = r² + PT²`!\n" +
                "• **Two Equal Tangents (`TA = TB`)**: From ANY external point `T`, the two tangent segments touching a circle have **strictly EQUAL length (`TA = TB`)**, making `ΔTAB` **isosceles** (`∠TAB = ∠TBA = (180° − ∠ATB)/2`)!\n" +
                "• **Tangent Kite `O–A–T–B`**: Because `∠OAT = ∠OBT = 90°`, opposite angles sum to `180°`, making `O–A–T–B` **cyclic** and forcing **`∠AOB + ∠ATB = 180°`**, while line `OT` bisects both `∠ATB` and `∠AOB`!",
            keyFormula = "\\angle OPT = 90^\\circ \\quad | \\quad TA = TB \\quad | \\quad \\angle AOB + \\angle ATB = 180^\\circ",
            mechanismWhyHow =
              "Why do external tangents TA and TB always have identical length? Right triangles ΔOAT and ΔOBT share hypotenuse OT and equal radii OA = OB = r, proving ΔOAT ≡ ΔOBT by RHS congruence ⇒ TA = TB and ∠AOT = ∠BOT!",
            examTip =
              "Spotted two tangents TA and TB from outside T? Immediately mark (1) TA = TB, (2) two 90° corners at A & B, and (3) central ∠AOB = 180° − ∠ATB!",
            animationKey = "tangent_kite_symmetry",
            keyDistinctions =
              listOf(
                "Radius-to-tangent angle is ALWAYS 90° vs chord-to-tangent angle is NOT 90° (it follows Alternate Segment Theorem instead!).",
                "In two-tangent kite OATB, central angle ∠AOB is SUPPLEMENTARY to ∠ATB (= 180° − ∠ATB), NOT equal!",
                "Tangent–tangent perimeter trick: Perimeter of triangle ΔPQR circumscribed about a circle equals 2 × tangent length from outer vertex!",
              ),
            examTestAngles =
              listOf(
                "Computing external tangent length PT or centre distance OT via 90° Pythagoras",
                "Finding major/minor circumference angles from external two-tangent angle ∠ATB via 180° kite sum",
                "Solving base angles inside isosceles tangent triangle ΔTAB or radius triangle ΔOAB",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Tangents PT and QT touch circle centre O (radius 9 cm) at P and Q. If distance OT = 15 cm, calculate the TOTAL perimeter of kite OPTQ.",
                  options = listOf("42 cm", "24 cm", "30 cm", "48 cm"),
                  correctIndex = 0,
                  hint = "Compute tangent PT = √(15² − 9²) first, remember QT = PT, and add the two radii OP + OQ + PT + QT!",
                  explanation = "PT = √(225 − 81) = √144 = 12 cm ⇒ QT = 12 cm ⇒ Perimeter = 9 + 9 + 12 + 12 = 42 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Two 9 cm radii plus two 12 cm tangents sum cleanly to 18 + 24 = 42 cm!",
                      "Incorrect — computes only the sum of two tangents 12 + 12 = 24 cm omitting the two radii.",
                      "Incorrect — adds 9 + 12 + 15? (perimeter of half-triangle ΔOPT is 36 cm, not kite!).",
                      "Incorrect — adds central diagonal OT unnecessarily.",
                    ),
                ),
                MicroDrill(
                  prompt = "Tangents TA and TB touch circle centre O at A and B with ∠ATB = 68°. Point C lies on the MAJOR arc AB. Find circumference angle ∠ACB.",
                  options = listOf("56°", "68°", "112°", "34°"),
                  correctIndex = 0,
                  hint = "Use kite sum ∠AOB = 180° − 68° = 112° FIRST, then halve central ∠AOB for major-arc ∠ACB!",
                  explanation = "∠AOB = 180° − 68° = 112° ⇒ ∠ACB = ½ × 112° = 56°!",
                  optionExplanations =
                    listOf(
                      "Correct! Central ∠AOB = 112° halves cleanly to major-arc ∠ACB = 56°!",
                      "Incorrect — assumes ∠ACB = ∠ATB (wrong; 180° − 68° gives central ∠AOB first!).",
                      "Incorrect — stops at central ∠AOB = 112° without halving to circumference.",
                      "Incorrect — halves ∠ATB directly instead of 180° − ∠ATB.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Alternate Segment Theorem & Power of a Point (Chords, Secants & PT²)",
            explanation =
              "• **Alternate Segment Theorem**: If straight tangent `TPY` touches a circle at `P` with inscribed `ΔPQR`, the angle tucked between tangent and chord (`∠QPY`) equals **the far interior angle subtended by chord `PQ` in the opposite segment (`∠PRQ`)**!\n" +
                "• **Power of a Point (Three Exact Product Laws)**:\n" +
                "  1) **Internal Crossing Chords**: `AX · XB = CX · XD` (pieces meet INSIDE at `X`).\n" +
                "  2) **External Secants**: `PA · PB = PC · PD`, where `PB = PA + AB` is the **WHOLE** distance from `P`!\n" +
                "  3) **External Tangent + Secant**: Moving `C, D` together into tangent `T` gives **`PT² = PA · PB = PA(PA + AB)`**!",
            keyFormula = "\\angle_{\\text{tan-chord}} = \\angle_{\\text{alt. seg.}} \\quad | \\quad AX\\cdot XB = CX\\cdot XD \\quad | \\quad PT^2 = PA\\cdot PB",
            mechanismWhyHow =
              "Why does PT² equal PA · PB? Joining TA and TB forms triangles ΔPTA and ΔPBT sharing corner ∠P while ∠PTA = ∠PBT by the Alternate Segment Theorem — forcing ΔPTA ~ ΔPBT (AAA) ⇒ PT/PB = PA/PT ⇒ PT² = PA·PB cleanly!",
            examTip =
              "For Alternate Segment, cover the chord with your hand — the tangent angle OUTSIDE touches ONE side of the chord, and its equal twin sits at the triangle corner OPPOSITE that chord!",
            animationKey = "alternate_segment_secant",
            keyDistinctions =
              listOf(
                "Internal crossing chords multiply TWO pieces (AX × XB) vs external secants multiply OUTSIDE piece × WHOLE line (PA × (PA + AB))!",
                "Tangent–chord angle equals the OPPOSITE segment angle (NOT 90° − angle unless chord is a diameter!).",
                "In PT² = PA · (PA + AB), expanding yields a quadratic when PA is the unknown external piece!",
              ),
            examTestAngles =
              listOf(
                "Finding missing angles inside inscribed ΔPQR sandwiched against straight tangent TPY",
                "Solving chord segment AB inside external Tangent–Secant PT² = PA(PA + AB)",
                "Quadratic internal chord equation x(S − x) = a · b inside crossing chords",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Two external secants PAB and PCD drawn from point P cut a circle such that PA = 4 cm, chord AB = 5 cm, and PC = 3 cm. Find internal chord length CD.",
                  options = listOf("9 cm", "12 cm", "15 cm", "8 cm"),
                  correctIndex = 0,
                  hint = "Calculate WHOLE secant PB = PA + AB = 4 + 5 = 9 cm FIRST! Then use PA · PB = PC · PD and subtract PC from PD.",
                  explanation = "Whole PB = 4 + 5 = 9 cm ⇒ 4 × 9 = 3 × PD ⇒ PD = 36/3 = 12 cm ⇒ Chord CD = PD − PC = 12 − 3 = 9 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Whole secant PD = 12 cm minus external PC = 3 cm leaves chord CD = 9 cm!",
                      "Incorrect — reports WHOLE secant PD = 12 cm without subtracting external segment PC = 3 cm!",
                      "Incorrect — arithmetic slip adding PA · AB.",
                      "Incorrect — computes PA·AB = 4×5 wrongly instead of PA·(PA+AB).",
                    ),
                ),
                MicroDrill(
                  prompt = "Line TPY is tangent at P to circle PQR. If ∠QPR = 50° and chord PR = chord PQ (making ∠PQR = ∠PRQ), compute tangent-chord angle ∠QPY.",
                  options = listOf("65°", "50°", "130°", "75°"),
                  correctIndex = 0,
                  hint = "Find equal base angles inside isosceles ΔPQR first, then equate ∠QPY = ∠PRQ via Alternate Segment Theorem!",
                  explanation = "Since PQ = PR, ∠PRQ = (180° − 50°)/2 = 65°. By Alternate Segment Theorem, ∠QPY = ∠PRQ = 65°!",
                  optionExplanations =
                    listOf(
                      "Correct! Isosceles rim angle ∠PRQ = 65° equals tangent-chord ∠QPY immediately!",
                      "Incorrect — copies apex angle ∠QPR = 50° instead of opposite alternate-segment angle ∠PRQ!",
                      "Incorrect — forgets to divide 130° by 2.",
                      "Incorrect — mis-subtracts 180° − 50°.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "The 5 Standard Loci, Compound Shaded Regions & Ruler-Compass Constructions",
            explanation =
              "Every Euclidean Locus translates a distance rule into an exact geometric path:\n" +
                "1) **Fixed distance `r` from 1 fixed point `O`**: **Circle** `(O, r)` (`< r` interior; `≥ r` outside).\n" +
                "2) **Equidistant from 2 fixed points `A, B` (`|PA| = |PB|`)**: **Perpendicular Bisector** of segment `AB` (`|PA| < |PB|` picks the `A`-side half-plane!).\n" +
                "3) **Equidistant from 2 intersecting lines `AB, AC`**: **Pair of Angle Bisectors** splitting `∠BAC` (and its supplement!).\n" +
                "4) **Fixed distance `d` from straight track `l`**: **Two Parallel Rails** (`d` either side — plus **semicircle end-caps** around `A` and `B` if `AB` is a finite bounded segment!).\n" +
                "5) **Constant `90°` Subtended Angle on `AB` (`∠APB = 90°`)**: **Circle on Diameter `AB`** (Thales Semicircle Locus!).\n\n" +
                "• **Compass-Only Angle Building Blocks**: Bisecting `180° → 90° → 45° → 22.5°`; constructing equilateral arc **`60°` → bisect `30°` → bisect `15°`**; combine **`60° + 15° = 75°`** and **`90° + 15° = 105°`** with ALL construction arcs visible!",
            keyFormula = "|PA|=r \\to \\text{Circle} \\quad | \\quad |PA|=|PB| \\to \\perp\\text{Bisector} \\quad | \\quad \\angle APB=90^\\circ \\to \\text{Diameter Circle}",
            mechanismWhyHow =
              "Why does bisecting between 60° and 90° build exact 75°? Equilateral arcs establish an exact 60° ray and perpendicular bisection locks an exact 90° ray; bisecting the intervening 30° wedge creates two identical 15° sectors adding 60° + 15° = 75° without ever touching a protractor!",
            examTip =
              "Whenever WAEC says 'a goat is tethered to the side of a straight 10 m wall' OR 'distance d from finite segment AB', draw TWO parallel rails PLUS semicircle caps around BOTH endpoints A and B!",
            animationKey = "geometric_loci_constructions",
            keyDistinctions =
              listOf(
                "Finite segment AB distance locus closes BOTH ends with semicircle end-caps (stadium shape!) vs infinite line yields parallel infinite rails only.",
                "Closer to A than B (|PA| < |PB|) shades everything on A's side of the perpendicular bisector of AB!",
                "Never erase pencil compass intersection arcs in WAEC Practical Constructions — examiners inspect the X-crossings directly for accuracy!",
              ),
            examTestAngles =
              listOf(
                "Identifying standard loci from real-world Nigerian borehole/mast/fence descriptions",
                "Interpreting compound inequality shaded regions inside triangles/rectangles (e.g. PA ≤ 5 cm AND PB < PA)",
                "Selecting valid compass-and-straightedge construction steps for 45°, 60°, 75°, 105°",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Points A and B are 8 cm apart. What is the locus of all points P in the plane such that ∠APB = 90°?",
                  options = listOf(
                    "A circle with diameter AB (excluding endpoints A and B)",
                    "The perpendicular bisector of segment AB",
                    "Two lines parallel to AB spaced 4 cm apart",
                    "A circle centred at A of radius 8 cm",
                  ),
                  correctIndex = 0,
                  hint = "Think backward from Circle Theorem #2: WHICH shape guarantees ∠APB = 90° from any rim point P?",
                  explanation = "By the converse of the Semicircle Theorem, every point P on the circle having AB as diameter subtends exact ∠APB = 90°!",
                  optionExplanations =
                    listOf(
                      "Correct! Converse of the Angle in a Semicircle Theorem produces exact diameter-circle AB!",
                      "Incorrect — perpendicular bisector guarantees PA = PB (isosceles), NOT right angle 90°!",
                      "Incorrect — parallel lines keep constant perpendicular height from AB, varying angle ∠APB.",
                      "Incorrect — circle (A, 8 cm) keeps PA = 8 cm without fixing ∠APB = 90°.",
                    ),
                ),
                MicroDrill(
                  prompt = "How is a 105° angle constructed cleanly using only compasses and a straightedge at vertex O?",
                  options = listOf(
                    "Construct 90° and 120° at O, then bisect the 30° angle between them",
                    "Construct 60° and 90° at O, then add 45° separately",
                    "Bisect a 180° straight angle once",
                    "Draw two perpendicular lines and take their exterior supplement",
                  ),
                  correctIndex = 0,
                  hint = "Check 90° + ½(120° − 90°) = 90° + 15°!",
                  explanation = "Construct 60° (twice for 120°) and 90° perpendicular at O; bisecting the 30° gap between 90° and 120° gives 90° + 15° = 105°!",
                  optionExplanations =
                    listOf(
                      "Correct! Bisecting between compass-exact 90° and 120° hits exact 105° cleanly!",
                      "Incorrect — bisecting 60°–90° builds 75°, not 105° (and adding 45° gives 135°!).",
                      "Incorrect — bisecting 180° yields 90°.",
                      "Incorrect — exterior supplement of 90° is still 90°.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "WAEC Paper 2 Formal Circle Proofs & Multi-Theorem Chains",
            explanation =
              "High-scoring WAEC Section B circle proofs rarely rely on a single theorem — they chain **3 to 4 theorems consecutively**, awarding `1 Method mark` per valid step + bracketed reason:\n" +
                "• **Standard WAEC Proof Checklist (Scan In Order!)**:\n" +
                "  1) **Look for `O` (Centre)**: Mark equal radii (`OA = OB = r`), diameter `90°`, and `Centre = 2×Rim`.\n" +
                "  2) **Count 4-Corner Rim Loops**: Apply `Opp = 180°` and `Bow-Tie =` on shared chords.\n" +
                "  3) **Check Parallel Arrows (`>>`)**: Apply Z/F/C transversal angles inside the circle.\n" +
                "  4) **Check Grazing Tangents**: Mark `Radius ⊥ Tangent = 90°`, `TA = TB`, and Alternate Segment equals!\n\n" +
                "• **Auxiliary Radius/Chord Rule**: Whenever a diagram looks stuck (only 1 or 2 angles given!), joining a missing **diameter** or **chord** creates an instant cyclic quad or semicircle `90°`!",
            keyFormula = "\\text{1) Radii } OA=OB \\;\\to\\; \\text{2) Diameter } 90^\\circ \\;\\to\\; \\text{3) Cyclic } 180^\\circ \\;\\to\\; \\text{4) Tangent Alt. Seg.}",
            mechanismWhyHow =
              "Why does joining an unmarked auxiliary chord unlock stuck WAEC proofs? Because circle theorems link edges that actually exist on paper—adding a single chord creates closed inscribed triangles (180°) or cyclic quadrilaterals so angle theorems can transfer across!",
            examTip =
              "Write the exact theorem phrase inside brackets beside EVERY step in Paper 2: e.g. '(∠ in semicircle)', '(opp. ∠s of cyclic quad)', '(angles in same seg.)', '(alt. seg. theorem)'!",
            animationKey = "waec_circle_proof_strategy",
            keyDistinctions =
              listOf(
                "Writing 'circle theorem' earns ZERO reason credit vs naming the exact relation ('opp. ∠s of cyclic quad') earns full WAEC proof marks!",
                "Never mark Tangent ⊥ Chord as 90° unless the chord explicitly passes straight through centre O!",
                "When proving three points P, Q, R are collinear through a double-circle contact, prove the two adjacent angles sum to exactly 180°!",
              ),
            examTestAngles =
              listOf(
                "Combined centre-O + tangent-90° + alternate-segment 3-step deduction chains",
                "Collinearity proofs across touching circles by showing ∠1 + ∠2 = 180°",
                "Finding interior triangle angles after drawing one auxiliary cyclic chord",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Diameter AB of circle centre O extends straight outside to T, and tangent TP touches the circle at P. If ∠PTA = 36°, find circumference angle ∠PAB.",
                  options = listOf("27°", "54°", "36°", "63°"),
                  correctIndex = 0,
                  hint = "Draw auxiliary radius OP! Since ∠OPT = 90°, find central ∠POT inside ΔOPT, then use exterior ∠POT = 2∠PAB (or isosceles ΔOPA)!",
                  explanation = "In ΔOPT, ∠OPT = 90° ⇒ ∠POT = 180° − 90° − 36° = 54°. Because OA = OP = r, exterior angle ∠POT = ∠OPA + ∠OAP = 2∠PAB ⇒ ∠PAB = 54° / 2 = 27°!",
                  optionExplanations =
                    listOf(
                      "Correct! Radius OP gives ∠POT = 54°, and isosceles ΔOAP halves 54° cleanly to ∠PAB = 27°!",
                      "Incorrect — stops after finding central ∠POT = 54° without halving to rim angle ∠PAB!",
                      "Incorrect — copies ∠PTA = 36° directly.",
                      "Incorrect — sets ∠PAB = 90° − 27° = 63° (which equals ∠PBA, NOT ∠PAB!).",
                    ),
                ),
                MicroDrill(
                  prompt = "To prove that two touching circles sharing tangent PQ at contact point T make points A–T–B strictly collinear across chords AT and BT, what final condition must you establish?",
                  options = listOf(
                    "∠ATB = 180° (adjacent angles on line AB sum to 180°)",
                    "AT = BT (equal chord lengths)",
                    "∠ATQ = 90° regardless of chord direction",
                    "The two circles share identical radii",
                  ),
                  correctIndex = 0,
                  hint = "Three distinct points A, T, B lie on a SINGLE straight line if and only if the angle formed at middle point T equals a straight half-turn!",
                  explanation = "Proving ∠ATQ + ∠BTQ + any middle angle sums to 180° (straight angle ∠ATB = 180°) guarantees A, T, and B lie strictly collinear!",
                  optionExplanations =
                    listOf(
                      "Correct! Proving ∠ATB = 180° rigorously establishes collinearity of A, T, and B!",
                      "Incorrect — equal lengths AT = BT can bend at any V-angle without being straight!",
                      "Incorrect — chord AT only hits tangent at 90° if AT happens to be a diameter.",
                      "Incorrect — touching circles of completely different radii still allow collinear chords.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic09CircleLociPractice.workedExamples,
      guidedPractice = MathTopic09CircleLociPractice.guidedPractice,
      scenarios = MathTopic09CircleLociPractice.scenarios,
      misconceptions = MathTopic09CircleLociPractice.misconceptions,
      labType = PracticalLabType.POLYGON_CIRCLE_THEOREM_LAB,
      labBrief =
        "Explore Centre Angle 2θ, Semicircle 90° & Cyclic Opposites, test Tangent–Chord Alternate Segment & Intersecting Chord Power AX·XB = CX·XD, and visualize all 4 fundamental Loci!",
      masteryProject = MathTopic09CircleLociPractice.masteryProject,
      cheatSheet = MathTopic09CircleLociPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "GeoGebra Geometry & Circle Theorems",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Drag chord and tangent vertices interactively to verify central, cyclic, and alternate-segment rules.",
          ),
          VerifiedExternalResource(
            title = "Desmos Geometry Constructions",
            provider = "Desmos",
            kind = "Interactive Geometry Tool",
            url = "https://www.desmos.com/geometry",
            description = "Construct perpendicular bisectors, angle bisectors, tangent kites, and bounded loci regions.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy Circles & Constructions",
            provider = "Khan Academy",
            kind = "Guided Video & Practice",
            url = "https://www.khanacademy.org/math/geometry",
            description = "In-depth circle properties, inscribed angles, secant theorems, and compass constructions.",
          ),
        ),
      exercises = MathTopic09CircleLociPractice.exercises,
    )
}
