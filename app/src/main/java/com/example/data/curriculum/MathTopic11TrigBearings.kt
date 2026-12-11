package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 11:
 * Trigonometry, Special Angles, CAST Quadrants, Elevation/Depression, Sine & Cosine Rules & 3-Figure Bearings
 * (Mathematics Module 04 Opening Lesson).
 * Mapped explicitly to JAMB UTME Sec. 3.5 & WAEC WASSCE Trigonometry and Bearings.
 */
object MathTopic11TrigBearings {

  val lesson: Lesson =
    Lesson(
      id = "math_11_trig_bearings",
      moduleId = "math_mod_4",
      subjectId = "mathematics",
      title = "Trigonometry, Sine/Cosine Rules & 3-Figure Bearings",
      durationMinutes = 52,
      syllabusTag = "JAMB Sec. 3.5 • WAEC Trigonometry & Bearings",
      prerequisites =
        listOf(
          "Alternate, corresponding, and co-interior parallel-line angles from Topic 08",
          "Pythagoras' theorem, surd rationalization (Topic 02), and quadratic equation solving (Topic 05)",
        ),
      dependencySummary =
        "Directly unlocks vector resolution and projectiles (Physics Topics 02 & 03), coordinate line gradients m = tan θ (Topic 12), and calculus derivatives/integrals of sin x & cos x (Topic 13).",
      learningOutcomes =
        listOf(
          "Apply right-triangle ratios (SOHCAHTOA), reciprocal ratios (cosec, sec, cot), Pythagorean identities, and complementary pairs without a calculator.",
          "Evaluate exact surd expressions using Special Angles (0°, 30°, 45°, 60°, 90°).",
          "Determine trig signs and exact angles across all 4 quadrants using the CAST rule and associated acute angles for equations in 0° ≤ θ ≤ 360°.",
          "Interpret sine, cosine, and tangent graphs (amplitude, period, asymptotes, max/min bounds).",
          "Solve single- and two-observer horizontal-plane Angles of Elevation and Depression problems cleanly.",
          "Select between Sine Rule (including ambiguous SSA case), Cosine Rule (SAS/SSS including obtuse sign flips), and Area ½ab sin C.",
          "Plot 3-figure compass bearings clockwise from True North, calculate back-bearings (±180°), and solve multi-leg navigation journeys.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 3.5 (Trigonometric Ratios, Identities, Graphs, Triangles & Bearings)",
          waecSection = "WAEC WASSCE General Mathematics Sec. E (Trigonometry, Sine/Cosine Rules, Elevation/Depression & Bearings)",
          jambObjectives =
            listOf(
              "Evaluate exact sine, cosine, tangent, cosec, sec, and cot ratios using special angles and Pythagorean triples.",
              "Solve trigonometric equations over 0° ≤ θ ≤ 360° using CAST quadrant reference angles and complementary relations.",
              "Apply Sine Rule, Cosine Rule, and ½ab sin C to triangles, elevation/depression setups, and 3-figure bearings.",
            ),
          waecObjectives =
            listOf(
              "Draw neat labelled sketches of vertical/horizontal elevation-depression triangles and multi-leg North-line bearing diagrams.",
              "Prove simple trigonometric identities and tabulate/plot y = a sin bx + c or cos graphs for Paper 2.",
              "Deduce multi-stage distances and final 3-figure bearings using parallel North lines, Cosine Rule, and Sine Rule to 3 significant figures.",
            ),
          overlapSummary =
            "Both boards test SOHCAHTOA, exact 30°/45°/60° surds, CAST quadrants, sin²θ + cos²θ = 1, elevation/depression from horizontal, Sine/Cosine Rules, triangle area ½ab sin C, and 3-figure bearings.",
          jambSpecificFocus =
            "Calculator-free surd combinations, complementary pairs sin α = cos(90° − α), disguised quadratic trig roots, wave period/amplitude limits, and acute/obtuse quadrant traps.",
          waecSpecificFocus =
            "12-mark Paper 2 multi-leg bearing & elevation-depression sketches awarding explicit method marks for parallel North-line angle proofs and obtuse −2bc cos A sign handling.",
          waecPracticalFocus =
            "Three-Guardrail Trig Protocol: (1) Draw HORIZONTAL eye-lines before marking any elevation or depression angle; (2) Sketch vertical North↑ arrows at BOTH stations of every bearing leg; (3) Evaluate cos A with its CAST quadrant sign BEFORE subtracting 2bc cos A.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 3.5: Trigonometry)",
              "WAEC WASSCE General Mathematics Syllabus (Trigonometry, Sine & Cosine Rules, Bearings)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Books 2–3)",
              "MAN (Mathematical Association of Nigeria) — Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Reciprocal Ratios (cosec, sec, cot)",
            definition = "Multiplicative inverses of sine, cosine, and tangent: cosec θ = 1/sin θ, sec θ = 1/cos θ, and cot θ = 1/tan θ = cos θ / sin θ.",
            simpleMeaning = "Flip Opp/Hyp to get Hyp/Opp — watch the third letter: coseC → Sin, seC → Cos, coT → Tan!",
            examUsage = "Dividing sin²θ + cos²θ = 1 by cos²θ gives 1 + tan²θ = sec²θ immediately.",
          ),
          VocabularyEntry(
            term = "Special Angles (30°, 45°, 60°)",
            definition = "Exact calculator-free surd values derived from 1-1-√2 isosceles and 1-√3-2 half-equilateral triangles.",
            simpleMeaning = "Exact square-root fractions examiners assume you know by heart without touching a calculator.",
            examUsage = "sin 30° = cos 60° = ½; sin 45° = cos 45° = 1/√2 = √2/2; sin 60° = cos 30° = √3/2.",
          ),
          VocabularyEntry(
            term = "CAST Quadrant Rule & Reference Angle α",
            definition = "Standard sign map across Quadrants 1→4 moving anticlockwise: Q1 All (+), Q2 Sine (+), Q3 Tan (+), Q4 Cosine (+), linking any angle θ to acute reference α.",
            simpleMeaning = "Tells you which trig ratio stays POSITIVE in each quarter of the compass wheel.",
            examUsage = "For obtuse angles (90° < θ < 180°, Q2), cos θ and tan θ MUST be negative!",
          ),
          VocabularyEntry(
            term = "Complementary Co-Functions",
            definition = "In any right triangle, the two acute angles sum to 90°, making sin θ = cos(90° − θ) and tan θ = cot(90° − θ).",
            simpleMeaning = "'Co-sine' literally means 'sine of the complement angle (90° − θ)'.",
            examUsage = "Whenever sin A = cos B with acute A, B, immediately write A + B = 90°!",
          ),
          VocabularyEntry(
            term = "Angles of Elevation & Depression",
            definition = "Angle between a HORIZONTAL eye-level line and a line of sight angled upward (elevation) or downward (depression).",
            simpleMeaning = "Look straight horizontally first, then tilt head UP (elevation) or DOWN (depression).",
            examUsage = "Never measure depression downward from the vertical wall! Elevation = Depression by Z-alternate angles.",
          ),
          VocabularyEntry(
            term = "Sine Rule vs Cosine Rule",
            definition = "Sine Rule links opposite side–angle pairs (a/sin A = b/sin B = c/sin C); Cosine Rule links three sides and one enclosed angle (a² = b² + c² − 2bc cos A).",
            simpleMeaning = "Hold an angle & opposite side? Sine Rule! Trapped SAS corner or all SSS sides? Cosine Rule!",
            examUsage = "At obtuse angle A > 90°, cos A < 0 turns −2bc cos A into POSITIVE addition!",
          ),
          VocabularyEntry(
            term = "Three-Figure Bearing",
            definition = "Directional heading measured strictly CLOCKWISE from True North (000°) and written with three digits (e.g., 008°, 045°, 225°).",
            simpleMeaning = "Stand at the 'FROM' spot, face North (12 o'clock), turn clockwise, pad leading zero below 100°.",
            examUsage = "Back-bearing from B to A equals Forward Bearing (A to B) ± 180°.",
          ),
          VocabularyEntry(
            term = "Ambiguous Case (SSA)",
            definition = "When given acute angle A, adjacent side b, and shorter opposite side a (b sin A < a < b), swinging side a hits baseline twice, yielding two valid triangles (B and 180° − B).",
            simpleMeaning = "Short swinging compass leg can form either an acute or an obtuse corner B.",
            examUsage = "Check whether 180° − B + A < 180° before discarding the obtuse Sine Rule angle!",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "1. SOHCAHTOA, Reciprocal Ratios, Pythagorean Identities & Complementary Pairs",
            explanation =
              "In any right-angled triangle containing acute angle θ:\n\n" +
                "• **Primary Ratios (SOH-CAH-TOA):** sin θ = Opp/Hyp, cos θ = Adj/Hyp, tan θ = Opp/Adj = sin θ / cos θ.\n" +
                "• **Reciprocal Ratios (look at the 3rd letter!):**\n" +
                "  – **cosec θ** = 1/sin θ = Hyp/Opp (3rd letter **s** → sin)\n" +
                "  – **sec θ** = 1/cos θ = Hyp/Adj (3rd letter **c** → cos)\n" +
                "  – **cot θ** = 1/tan θ = Adj/Opp = cos θ / sin θ (3rd letter **t** → tan)\n" +
                "• **Pythagorean Identities (valid for ALL θ):**\n" +
                "  1. **sin² θ + cos² θ = 1** (dividing x² + y² = r² by r²)\n" +
                "  2. **1 + tan² θ = sec² θ** (divide #1 by cos² θ)\n" +
                "  3. **1 + cot² θ = cosec² θ** (divide #1 by sin² θ)\n" +
                "• **Complementary Rule:** Since acute corners sum to 90°, **sin α = cos(90° − α)** and **sec α = cosec(90° − α)**.",
            keyFormula =
              "\\sin^2\\theta + \\cos^2\\theta = 1,\\quad 1 + \\tan^2\\theta = \\sec^2\\theta,\\quad \\sin\\alpha = \\cos(90^\\circ - \\alpha)",
            examTip =
              "Given sin θ = 5/13 or tan θ = 8/15, sketch a tiny right triangle with classic triples (3-4-5, 5-12-13, 8-15-17, 7-24-25) to read ALL 6 ratios in 5 seconds — then apply the quadrant sign!",
            mechanismWhyHow =
              "By Pythagoras on a right triangle with legs (Opp, Adj) and hypotenuse (Hyp): Opp² + Adj² = Hyp². Dividing both sides by Hyp² yields (Opp/Hyp)² + (Adj/Hyp)² = 1, proving sin²θ + cos²θ = 1 unconditionally for every angle.",
            examIntelligence =
              "JAMB regularly packs multi-term fractions like (sin θ − cos θ)/(tan θ + 1) from a single ratio plus an obtuse constraint, or equates sin(3x − 15°) = cos(x + 25°).",
            recap = "cosec/sec/cot follow 3rd letter; sin²θ + cos²θ = 1; sin α = cos β ⇒ α + β = 90° (acute).",
            animationKey = "cast_unit_circle",
            keyDistinctions =
              listOf(
                "3rd-letter rule prevents flipping sec θ (= 1/cos θ, NOT 1/sin θ) and cosec θ (= 1/sin θ).",
                "sin² θ means (sin θ)², NEVER sin(θ²)!",
                "Checking whether θ is obtuse (90° < θ < 180°) flips cos θ, tan θ, sec θ, and cot θ to NEGATIVE!",
              ),
            examTestAngles =
              listOf(
                "Given sin θ = 5/13 with 90° < θ < 180°, compute 2 cos θ − tan θ using a 5-12-13 Q2 sketch.",
                "Solve sin(3x − 15°) = cos(x + 25°) cleanly by setting (3x − 15°) + (x + 25°) = 90°.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "If sin θ = 5/13 and θ is OBTUSE (90° < θ < 180°), what is the exact value of sec θ + tan θ?",
                  options = listOf("+2/3", "−2/3", "−3/2", "17/12"),
                  correctIndex = 2,
                  hint = "5-12-13 triangle gives adjacent 12. In Quadrant 2 (obtuse), BOTH cos θ and tan θ are NEGATIVE!",
                  explanation =
                    "From a 5-12-13 right triangle, |cos θ| = 12/13 and |tan θ| = 5/12. Because θ is obtuse (Q2), cos θ = −12/13 (so sec θ = −13/12) and tan θ = −5/12. Adding: sec θ + tan θ = (−13/12) + (−5/12) = −18/12 = −3/2.",
                  optionExplanations =
                    listOf(
                      "+2/3 wrongly takes cos and tan positive or inverts (−12/13) and subtracts.",
                      "−2/3 comes from inverting −18/12 upside down to −12/18.",
                      "Correct! In Q2, sec θ = −13/12 and tan θ = −5/12, summing to −18/12 = −3/2.",
                      "17/12 adds magnitudes 13/12 + 5/12 falsely or picks wrong numerator.",
                    ),
                ),
                MicroDrill(
                  prompt = "Given that sin(3x − 15°) = cos(x + 25°) where both angles are acute, find the value of x.",
                  options = listOf("10°", "20°", "30°", "40°"),
                  correctIndex = 1,
                  hint = "When sin α = cos β for acute angles, α and β are complementary: α + β = 90°!",
                  explanation =
                    "By co-function identity sin α = cos(90° − α), set (3x − 15°) + (x + 25°) = 90°. Simplifying: 4x + 10° = 90° ⇒ 4x = 80° ⇒ x = 20°. Check: sin 45° = cos 45°!",
                  optionExplanations =
                    listOf(
                      "10° comes from setting 3x − 15 = x + 25 wrongly (and still mis-solving 2x = 40).",
                      "Correct! (3x − 15°) + (x + 25°) = 90° ⇒ 4x = 80° ⇒ x = 20°.",
                      "30° comes from equating to 180° or dropping the −15° term.",
                      "40° solves 2x = 80° instead of dividing by 4x.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "2. Exact Special Angles (0°, 30°, 45°, 60°, 90°) & Surd Simplification",
            explanation =
              "Both JAMB UTME (without scientific trig tables) and WAEC Paper 1 demand exact calculator-free surds from two master reference triangles:\n\n" +
                "1. **45° Triangle (cut a 1×1 square diagonally):** Legs 1 and 1, hypotenuse **√2** ⇒ sin 45° = cos 45° = **1/√2 = √2/2**, tan 45° = **1**.\n" +
                "2. **30°–60° Triangle (cut an equilateral 2-2-2 triangle in half):** Hypotenuse **2**, short leg opposite 30° = **1**, altitude opposite 60° = **√3** ⇒\n" +
                "   • sin 30° = cos 60° = **1/2**\n" +
                "   • sin 60° = cos 30° = **√3/2**\n" +
                "   • tan 30° = **1/√3 = √3/3**, tan 60° = **√3**\n" +
                "3. **Axis Boundaries:** sin 0° = 0, cos 0° = 1, tan 0° = 0  |  sin 90° = 1, cos 90° = 0, tan 90° = undefined.\n" +
                "• **Rationalizing Trig Surds:** Combine exact fractions first, then rationalize denominators via (a − b)(a + b) conjugates.",
            keyFormula =
              "\\sin 30^\\circ = \\cos 60^\\circ = \\frac{1}{2},\\; \\sin 45^\\circ = \\frac{\\sqrt{2}}{2},\\; \\cos 30^\\circ = \\sin 60^\\circ = \\frac{\\sqrt{3}}{2},\\; \\tan 60^\\circ = \\sqrt{3}",
            examTip =
              "Quick finger memory for sin(0°, 30°, 45°, 60°, 90°): write √0/2, √1/2, √2/2, √3/2, √4/2! Cosine runs in exact reverse!",
            mechanismWhyHow =
              "Bisecting an equilateral triangle of side 2 splits its base 2 cleanly into 1 + 1 and creates a vertical perpendicular height √(2² − 1²) = √3, locking exact irrational ratios √3/2 and 1/√3 purely by Euclid and Pythagoras.",
            examIntelligence =
              "Expect rationalized compound expressions like (1 − tan 30°)/(1 + tan 30°) = 2 − √3, plus elevation word problems ending in h = 10(√3 + 1) m.",
            recap = "sin(0,30,45,60,90) = √(0..4)/2; cos reverses; tan 60° = √3, tan 30° = 1/√3.",
            animationKey = "cast_unit_circle",
            keyDistinctions =
              listOf(
                "tan 30° = 1/√3 (< 1) whereas tan 60° = √3 (> 1) — never swap them!",
                "1/√2 and √2/2 are algebraically identical; rationalize 1/√2 whenever JAMB options show √2/2.",
                "Square √3/2 cleanly: (sin 60°)² = (√3/2)² = 3/4 (not √3/4 or 3/2!).",
              ),
            examTestAngles =
              listOf(
                "Evaluating surd fractions like (cos 30° · tan 60°) + sin² 45° cleanly without decimals.",
                "Leaving exact answer of a 30°/60° ramp or tower in form a√3 + b.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Without using tables or a calculator, simplify completely: (cos 30° × tan 60°) + sin² 45°.",
                  options = listOf("3/2", "2", "(√3 + 1)/2", "7/4"),
                  correctIndex = 1,
                  hint = "cos 30° = √3/2, tan 60° = √3, and sin 45° = 1/√2 ⇒ sin² 45° = 1/2!",
                  explanation =
                    "Substitute exact values: cos 30° × tan 60° = (√3/2) × √3 = 3/2. And sin² 45° = (1/√2)² = 1/2. Adding them gives 3/2 + 1/2 = 4/2 = 2.",
                  optionExplanations =
                    listOf(
                      "3/2 is only the first term (cos 30° × tan 60°), leaving out + sin² 45°.",
                      "Correct! (√3/2)(√3) + (1/√2)² = 3/2 + 1/2 = 2.",
                      "(√3 + 1)/2 replaces multiplication with addition or uses wrong fractions.",
                      "7/4 forgets to square 1/√2 cleanly or replaces sin²45° with 1/4.",
                    ),
                ),
                MicroDrill(
                  prompt = "Simplify and rationalize cleanly: (1 − tan 30°) / (1 + tan 30°).",
                  options = listOf("2 − √3", "2 + √3", "√3 − 1", "(3 − √3)/2"),
                  correctIndex = 0,
                  hint = "Substitute tan 30° = 1/√3, clear √3 across top & bottom to get (√3 − 1)/(√3 + 1), then multiply by conjugate (√3 − 1)!",
                  explanation =
                    "Replace tan 30° = 1/√3: fraction becomes (1 − 1/√3)/(1 + 1/√3) = (√3 − 1)/(√3 + 1). Multiply top and bottom by conjugate (√3 − 1): (√3 − 1)² / (3 − 1) = (4 − 2√3) / 2 = 2 − √3.",
                  optionExplanations =
                    listOf(
                      "Correct! (√3 − 1)² / (3 − 1) = (4 − 2√3)/2 = 2 − √3.",
                      "2 + √3 results from multiplying by (√3 + 1) instead of the numerator conjugate (√3 − 1).",
                      "√3 − 1 misses dividing by (3 − 1) = 2 or forgets middle term −2√3.",
                      "(3 − √3)/2 mis-rationalizes the difference of squares denominator.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "3. The Unit Circle, CAST Quadrant Signs & Solving Trig Equations (0° ≤ θ ≤ 360°)",
            explanation =
              "Moving anticlockwise from the positive East axis (`0°`) around a radius-1 Unit Circle locates any angle θ with horizontal coordinate **x = cos θ** and vertical height **y = sin θ**:\n\n" +
                "• **The CAST Sign Map:**\n" +
                "  – **Q1 (0° < θ < 90°):** **A**ll positive (`θ = α`).\n" +
                "  – **Q2 (90° < θ < 180°):** **S**ine & cosec positive; cos, tan NEGATIVE (`θ = 180° − α`).\n" +
                "  – **Q3 (180° < θ < 270°):** **T**an & cot positive; sin, cos NEGATIVE (`θ = 180° + α`).\n" +
                "  – **Q4 (270° < θ < 360°):** **C**os & sec positive; sin, tan NEGATIVE (`θ = 360° − α`).\n" +
                "• **Solving Basic Trig Equations (Find ALL Roots in 0° ≤ θ ≤ 360°!):**\n" +
                "  1. Isolate the trig ratio (e.g., `2 cos θ + 1 = 0 ⇒ cos θ = −½`).\n" +
                "  2. Ignore the minus sign briefly to find **acute reference α** (`cos α = +½ ⇒ α = 60°`).\n" +
                "  3. Use the minus sign + CAST to pick BOTH matching quadrants: cos negative → Q2 & Q3 ⇒ **θ = 180° − 60° = 120°** and **θ = 180° + 60° = 240°**.\n" +
                "• **Negative & Reflex Symmetry:** sin(−θ) = −sin θ, cos(−θ) = cos θ (even function!), tan(−θ) = −tan θ.",
            keyFormula =
              "\\text{Q1: }\\alpha\\;(\\text{All}+) \\;\\bullet\\; \\text{Q2: }180^\\circ-\\alpha\\;(\\text{Sin}+) \\;\\bullet\\; \\text{Q3: }180^\\circ+\\alpha\\;(\\text{Tan}+) \\;\\bullet\\; \\text{Q4: }360^\\circ-\\alpha\\;(\\text{Cos}+)",
            examTip =
              "NEVER press inverse trig on a NEGATIVE number and blindly accept one calculator angle! Strip the sign first to grab acute α, then construct EVERY quadrant match from CAST.",
            mechanismWhyHow =
              "Rotating into Q2 flips x negative while y stays positive (so cos < 0, sin > 0). In Q3 both x and y turn negative (so tan = y/x turns positive). Because horizontal and vertical symmetries mirror the same reference triangle into all 4 quadrants, |trig θ| = trig α always.",
            examIntelligence =
              "WAEC tests full solution sets in 0° ≤ θ ≤ 360° and quadratic trig equations like 2 sin²θ − sin θ − 1 = 0; JAMB loves evaluating cos 150°, tan 240°, or sin 315° cleanly.",
            recap = "Strip sign → find acute α → apply Q2 (180−α), Q3 (180+α), Q4 (360−α) via CAST!",
            animationKey = "cast_unit_circle",
            keyDistinctions =
              listOf(
                "Reference angle α is ALWAYS measured from the HORIZONTAL axis (180° or 360°), NEVER from vertical 90° or 270°!",
                "cos(−60°) = +cos 60° = +½ (even symmetry in Q4), whereas sin(−60°) = −sin 60° = −√3/2.",
                "If a quadratic factors to sin θ = 2, REJECT that factor because |sin θ| ≤ 1 always!",
              ),
            examTestAngles =
              listOf(
                "Evaluating cos 150° − sin 240° + tan 315° without a calculator.",
                "Solving 2 cos²θ + cos θ − 1 = 0 for all valid θ in 0° ≤ θ ≤ 360°.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find ALL values of θ in the range 0° ≤ θ ≤ 360° satisfying 2 cos θ + 1 = 0.",
                  options = listOf("60° and 300°", "120° and 240°", "150° and 210°", "120° and 300°"),
                  correctIndex = 1,
                  hint = "cos θ = −½. Acute reference angle α where cos α = +½ is 60°. Cosine is NEGATIVE in Q2 and Q3!",
                  explanation =
                    "Rearranging gives cos θ = −1/2. Acute reference angle is α = cos⁻¹(1/2) = 60°. Cosine is negative in Quadrant 2 (180° − 60° = 120°) and Quadrant 3 (180° + 60° = 240°).",
                  optionExplanations =
                    listOf(
                      "60° and 300° solve cos θ = +1/2 (Q1 and Q4), missing the negative sign.",
                      "Correct! Reference α = 60° placed in negative-cosine quadrants Q2 & Q3 gives 120° and 240°.",
                      "150° and 210° use α = 30° (which satisfies cos θ = −√3/2, not −1/2).",
                      "120° and 300° mix one negative cosine (Q2) with one positive cosine (Q4)!",
                    ),
                ),
                MicroDrill(
                  prompt = "Without a calculator, evaluate: tan 225° + cos 120° − sin 210°.",
                  options = listOf("−1", "0", "1", "2"),
                  correctIndex = 2,
                  hint = "Convert each via CAST: 225° = 180° + 45° (Q3, Tan+); 120° = 180° − 60° (Q2, Cos−); 210° = 180° + 30° (Q3, Sin−).",
                  explanation =
                    "tan 225° = +tan 45° = +1 (Q3). cos 120° = −cos 60° = −½ (Q2). sin 210° = −sin 30° = −½ (Q3). Combining carefully: 1 + (−½) − (−½) = 1 − ½ + ½ = 1.",
                  optionExplanations =
                    listOf(
                      "−1 results from getting both signs backwards or turning tan 225° negative.",
                      "0 forgets the double negative − (−½) = +½ on sin 210° (computing 1 − ½ − ½ = 0)!",
                      "Correct! (+1) + (−½) − (−½) = 1.",
                      "2 wrongly treats cos 120° as +½ instead of −½.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "4. Trigonometric Graphs (y = a sin bx + c), Periods, Maxima & Intersections",
            explanation =
              "Exam papers test both reading transformed trig waves and solving intersections graphically:\n\n" +
                "• **Standard Wave Shapes (0° → 360°):**\n" +
                "  – **y = sin x:** Starts at `(0, 0)`, peaks `+1` at `90°`, crosses `0` at `180°`, bottoms `−1` at `270°`, returns `0` at `360°`. Continuous smooth wave.\n" +
                "  – **y = cos x:** Starts at peak `(0, 1)`, crosses `0` at `90°`, bottoms `−1` at `180°`, crosses `0` at `270°`, ends `+1` at `360°`.\n" +
                "  – **y = tan x:** Period is **180°** (repeats twice in `0°..360°`!) and shoots to ±∞ across **vertical asymptotes at x = 90° and 270°**.\n" +
                "• **Transformations on y = a sin(bx) + c (or cos):**\n" +
                "  – **Amplitude = |a|** (half the peak-to-trough swing).\n" +
                "  – **Period = 360° / b** for sine & cosine (**180° / b** for tangent) — notice larger `b` COMPRESSES waves horizontally!\n" +
                "  – **Bounds (Min / Max):** Since `−1 ≤ cos(bx) ≤ +1`, function `y = c + a cos(bx)` oscillates strictly between **c − |a|** and **c + |a|**!",
            keyFormula =
              "\\text{Amplitude} = |a|,\\quad \\text{Period}_{\\sin,\\cos} = \\frac{360^\\circ}{b},\\quad \\text{Period}_{\\tan} = \\frac{180^\\circ}{b},\\quad c - |a| \\le y \\le c + |a|",
            examTip =
              "Whenever JAMB asks for the MAXIMUM of a function like 5 − 3 sin x, set sin x = −1 (not +1!) because subtracting a negative −3(−1) = +3 yields max 5 + 3 = 8!",
            mechanismWhyHow =
              "Replacing x with bx causes the argument bx to complete one full 360° cycle as soon as x reaches 360°/b, fitting b full waves inside 0°..360° and multiplying solution count by b.",
            examIntelligence =
              "WAEC Paper 2 plots y = 2 sin x − cos 2x on graph paper and reads intersections with straight lines; JAMB tests amplitude/period extraction and minimum/maximum bounds of 5 − 3 cos 2x.",
            recap = "Period = 360°/b (tan: 180°/b); Range = c ± |a|; minus sign turns trough into peak!",
            animationKey = "cast_unit_circle",
            keyDistinctions =
              listOf(
                "tan x period is 180°, NOT 360°; asymptotes sit at odd multiples of 90°.",
                "When finding MAX of (k − a sin x) with a > 0, choose sin x = −1 (not +1!).",
                "Dividing amplitude by frequency mistake: amplitude is |a| (never multiplied/divided by b).",
              ),
            examTestAngles =
              listOf(
                "Determining exact minimum and maximum values plus period of y = 7 − 4 cos(3x).",
                "Finding ALL roots of sin(2x) = 1/2 in 0° ≤ x ≤ 180° (solve 2x = 30°, 150° first, THEN divide by 2 ⇒ 15°, 75°!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "State the exact PERIOD and MAXIMUM value of the function y = 7 − 4 cos(3x) as x varies over real angles.",
                  options = listOf(
                    "Period = 120°, Max = 3",
                    "Period = 120°, Max = 11",
                    "Period = 1080°, Max = 11",
                    "Period = 180°, Max = 11",
                  ),
                  correctIndex = 1,
                  hint = "Period = 360° / 3. For maximum y in 7 − 4 cos(3x), make cos(3x) as NEGATIVE as possible (−1)!",
                  explanation =
                    "Frequency multiplier b = 3 shrinks the period to 360° / 3 = 120°. Because −1 ≤ cos(3x) ≤ +1, setting cos(3x) = −1 gives Maximum y = 7 − 4(−1) = 7 + 4 = 11 (while Minimum = 7 − 4(1) = 3).",
                  optionExplanations =
                    listOf(
                      "3 is the MINIMUM value (when cos 3x = +1), not the maximum!",
                      "Correct! Period = 360°/3 = 120°, and Max y occurs at cos 3x = −1: 7 − 4(−1) = 11.",
                      "1080° multiplies 360° × 3 instead of dividing 360° / 3.",
                      "180° applies the tangent period formula (180°/b) or halves 360° wrongly.",
                    ),
                ),
                MicroDrill(
                  prompt = "Find ALL solutions of sin(2x) = 1/2 for 0° ≤ x ≤ 180°.",
                  options = listOf("15° only", "30° and 150°", "15° and 75°", "15°, 75°, 195°, 255°"),
                  correctIndex = 2,
                  hint = "Double the search interval first! 0° ≤ x ≤ 180° means 0° ≤ 2x ≤ 360°. Find 2x, THEN halve!",
                  explanation =
                    "Multiplying bounds by 2 gives 0° ≤ 2x ≤ 360°. Where sin(2x) = +½ (Q1 & Q2), 2x = 30° or 2x = 150°. Dividing both by 2 yields x = 15° and x = 75°.",
                  optionExplanations =
                    listOf(
                      "15° misses the Quadrant-2 angle 2x = 150° → x = 75°!",
                      "30° and 150° are values of 2x before dividing by 2 to solve for x.",
                      "Correct! 2x ∈ {30°, 150°} inside 0° ≤ 2x ≤ 360° gives x = 15° and 75°.",
                      "195° and 255° exceed the specified interval 0° ≤ x ≤ 180°.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "5. Angles of Elevation & Depression & Multi-Observer Right Triangles",
            explanation =
              "Vertical towers, cliffs, flagpoles, and eye-heights create stacked right triangles governed by one iron rule:\n\n" +
                "• **Horizontal Eye-Line Symmetry:** BOTH Elevation (looking up) and Depression (looking down) are measured strictly from the **HORIZONTAL**.\n" +
                "  If an observer on a roof looks down at depression θ to a boat, a sailor on the boat looks up at the roof at the EXACT SAME elevation θ (Z-alternate interior angles between parallel horizontal lines).\n" +
                "• **Two-Observer Walking Problem (Cliff/Tower of height h):**\n" +
                "  From distance `x` away, angle of elevation is `60°` (so `tan 60° = h / x`). Stepping back `d` metres along level ground lowers elevation to `30°` (`tan 30° = h / (x + d)`).\n" +
                "  Solve cleanly by expressing `x = h / tan 60°` and `x + d = h / tan 30°`, then subtracting: **d = h(cot 30° − cot 60°)**.\n" +
                "• **Eye-Height Offset Guardrail:** If a surveyor `1.6 m` tall measures an elevation angle from eye level, ADD `+ 1.6 m` to the vertical triangle leg to obtain total ground-to-top height!",
            keyFormula =
              "\\text{Elev}(B\\to T) = \\text{Depr}(T\\to B),\\quad d = h\\left(\\frac{1}{\\tan\\alpha} - \\frac{1}{\\tan\\beta}\\right),\\quad H_{\\text{total}} = H_{\\text{eye}} + d_{\\text{horiz}}\\tan\\theta",
            examTip =
              "In 30°–60° two-station cliff questions, remember ΔBCT is isosceles with obtuse ∠ = 120° and base angles 30°, so slant sightline CT equals walking distance d automatically — giving **h = d sin 60° = d√3/2** in one line!",
            mechanismWhyHow =
              "Drawing two parallel horizontal lines (ground level and clifftop eye level) cuts the diagonal line of sight as a transversal, forcing alternate interior angles equal so angle of elevation equals angle of depression.",
            examIntelligence =
              "WAEC frequently adds either observer height (1.5 m/1.8 m) OR two boats on OPPOSITE sides vs the SAME side of a cliff/lighthouse.",
            recap = "Measure BOTH Elevation & Depression from HORIZONTAL; check Same vs Opposite sides + eye height!",
            animationKey = "sine_cosine_triangle",
            keyDistinctions =
              listOf(
                "Angles of elevation/depression lie against the HORIZONTAL, NEVER against the vertical tower wall (complimentary angle 90° − θ).",
                "Two cars on the SAME side of a building use d = x_far − x_near (subtract horizontal bases); on OPPOSITE sides use d = x₁ + x₂ (add bases)!",
                "Add observer eye height whenever 'standing at distance...' gives observer height > 0.",
              ),
            examTestAngles =
              listOf(
                "Walking d metres closer changes elevation from 30° to 60°: compute tower height h.",
                "Two ships seen from a 60 m lighthouse top at depressions 30° and 45°: find distance between ships (both same side vs opposite sides).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Walking 20√3 m directly toward a vertical mast on level ground increases its angle of elevation from 30° to 60° (ignore eye height). What is the height of the mast?",
                  options = listOf("10 m", "20 m", "30 m", "40 m"),
                  correctIndex = 2,
                  hint = "Let closer distance = x. At 60°, h = x√3 ⇒ x = h/√3. At 30°, h = (x + 20√3)/√3 ⇒ h√3 = x + 20√3!",
                  explanation =
                    "From right triangles: x = h / tan 60° = h / √3, and x + 20√3 = h / tan 30° = h√3. Subtracting gives h√3 − h/√3 = 20√3 ⇒ (2h)/√3 = 20√3 ⇒ 2h = 20×3 = 60 ⇒ h = 30 m.",
                  optionExplanations =
                    listOf(
                      "10 m forgets to multiply √3 × √3 = 3 or divides by 3 instead of multiplying.",
                      "20 m treats 20√3 × sin 30° wrongly or confuses closer leg x = 10√3 with height.",
                      "Correct! h(√3 − 1/√3) = (2h/√3) = 20√3 ⇒ 2h = 60 ⇒ h = 30 m.",
                      "40 m multiplies 20 × 2 directly without handling the √3 factor.",
                    ),
                ),
                MicroDrill(
                  prompt = "From the top of a vertical cliff 60 m above the sea, the angle of depression of a canoe is 30° (angle measured from horizontal). How far is the canoe from the FOOT of the cliff?",
                  options = listOf("20√3 m", "30√3 m", "60√3 m", "120 m"),
                  correctIndex = 2,
                  hint = "Depression 30° from horizontal equals elevation 30° at the canoe! Opposite = 60 m, Adjacent = x.",
                  explanation =
                    "By alternate angles, the elevation angle at the canoe is 30°. In the right triangle, tan 30° = 60 / x ⇒ 1/√3 = 60 / x ⇒ x = 60√3 m.",
                  optionExplanations =
                    listOf(
                      "20√3 m is 60/√3 (= 60 tan 30°), flipping Opposite and Adjacent!",
                      "30√3 m halves 60 instead of using tangent.",
                      "Correct! x = 60 / tan 30° = 60 / (1/√3) = 60√3 m.",
                      "120 m is the SLANT distance from clifftop to canoe (hypotenuse = 60 / sin 30°), not distance from the foot.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "6. Sine Rule (Ambiguous SSA), Cosine Rule (Obtuse Sign Flip) & Area ½ab sin C",
            explanation =
              "Whenever a triangle has NO 90° angle, pick the exact tool from what you know:\n\n" +
                "1. **Sine Rule (need ONE matched side-and-opposite-angle pair):**\n" +
                "   **a / sin A = b / sin B = c / sin C = 2R** (where R is the circumcircle radius of ΔABC).\n" +
                "   • **Ambiguous SSA Check:** Given acute angle A, side a opposite A, and adjacent side b with **b sin A < a < b**, equation `sin B = (b sin A)/a` permits BOTH an acute angle `B₁` AND its obtuse supplement `B₂ = 180° − B₁` (check `A + B₂ < 180°`).\n" +
                "2. **Cosine Rule (NO opposite pair: holds SAS or all SSS sides):**\n" +
                "   • **To find missing side `a` (SAS):** a² = b² + c² − 2bc cos A.\n" +
                "   • **To find angle `A` (SSS):** cos A = (b² + c² − a²) / (2bc).\n" +
                "   • **CRITICAL OBTUSE RULE:** When enclosed angle `A` > 90°, **cos A is NEGATIVE**! Subtracting negative `− 2bc(−|cos A|)` flips the term into **ADDITION (+)**, making the opposite side longer!\n" +
                "3. **General Triangle Area:** Area = **½ a b sin C** (uses two sides + enclosed angle between them!).",
            keyFormula =
              "\\frac{a}{\\sin A} = \\frac{b}{\\sin B} = 2R   |   a^2 = b^2 + c^2 - 2bc\\cos A   |   \\text{Area} = \\frac{1}{2}ab\\sin C",
            examTip =
              "To find the LARGEST angle of an SSS triangle, ALWAYS apply Cosine Rule opposite the LONGEST side! If b² + c² < a², cos A turns negative automatically, revealing an obtuse angle > 90°.",
            mechanismWhyHow =
              "Dropping altitude h = b sin C inside any oblique triangle splits it cleanly into two right triangles: Pythagoras yields a² = (b sin C)² + (c − b cos C)² = b² + c² − 2bc cos C, while area ½ base × height immediately equals ½ a b sin C.",
            examIntelligence =
              "Both JAMB and WAEC test `cos 120° = −½` inside Cosine Rule, finding the largest angle of `3, 5, 7` (120°!), and finding triangle area when height is missing (`½ab sin C`).",
            recap = "Opposite pair → Sine Rule; SAS/SSS → Cosine Rule; Obtuse cos(180°−α) = −cos α FLIPS minus to PLUS!",
            animationKey = "sine_cosine_triangle",
            keyDistinctions =
              listOf(
                "SAS formula a² = b² + c² − 2bc cos A adds (+) when A > 90° because cos A < 0.",
                "In ½ab sin C, C MUST be the angle trapped BETWEEN sides a and b — never a remote corner!",
                "Check ambiguous case whenever solving for an angle opposite a LONGER side than the given-angle's side.",
              ),
            examTestAngles =
              listOf(
                "Finding side c and Area of ΔABC with a = 5 cm, b = 8 cm, enclosed ∠C = 120°.",
                "Finding largest angle of a triangle with sides 3 cm, 5 cm, and 7 cm without a calculator.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In ΔABC, side b = 5 cm, side c = 8 cm, and the enclosed angle ∠A = 120°. What is the exact length of side a?",
                  options = listOf("7 cm", "√49 cm", "√129 cm", "13 cm"),
                  correctIndex = 2,
                  hint = "Because ∠A = 120° is obtuse, cos 120° = −½! Substitute into a² = b² + c² − 2bc cos A carefully.",
                  explanation =
                    "Cosine Rule: a² = 5² + 8² − 2(5)(8) cos 120° = 25 + 64 − 80(−½) = 89 + 40 = 129. Thus a = √129 cm.",
                  optionExplanations =
                    listOf(
                      "7 cm comes from forgetting the minus sign on cos 120° (using +½, giving 89 − 40 = 49 ⇒ 7).",
                      "√49 cm (= 7 cm) computes 25 + 64 − 40 instead of 25 + 64 + 40.",
                      "Correct! cos 120° = −½ flips −2(5)(8)(−½) into +40, so a² = 89 + 40 = 129 ⇒ a = √129 cm.",
                      "13 cm merely sums the two adjacent sides 5 + 8 (violating triangle inequality).",
                    ),
                ),
                MicroDrill(
                  prompt = "A triangle has sides of length 3 cm, 5 cm, and 7 cm. What is the size of its LARGEST interior angle?",
                  options = listOf("60°", "90°", "120°", "150°"),
                  correctIndex = 2,
                  hint = "Largest angle sits opposite the LONGEST side (c = 7 cm). Use cos C = (a² + b² − c²)/(2ab)!",
                  explanation =
                    "Let c = 7, a = 3, b = 5. By Cosine Rule: cos C = (3² + 5² − 7²) / (2 × 3 × 5) = (9 + 25 − 49) / 30 = −15 / 30 = −1/2. In a triangle (0° < C < 180°), cos C = −1/2 ⇒ C = 120°.",
                  optionExplanations =
                    listOf(
                      "60° corresponds to cos C = +1/2, missing the minus sign in 34 − 49 = −15!",
                      "90° would require 3² + 5² = 34 = 7² (= 49), which fails Pythagoras.",
                      "Correct! cos C = (9 + 25 − 49)/30 = −1/2 ⇒ obtuse largest angle C = 120°.",
                      "150° corresponds to cos C = −√3/2 ≈ −0.866 rather than −0.5.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "7. Three-Figure Bearings, Compass Directions & Multi-Leg Survey Journeys",
            explanation =
              "True Bearings follow three strict navigation laws in JAMB & WAEC:\n\n" +
                "1. **Always Measure CLOCKWISE from TRUE NORTH (`000°`) with 3 Digits:**\n" +
                "   • North = `000°`, East = `090°`, South = `180°`, West = `270°`.\n" +
                "   • Compass conversions: `N 35° E` = **035°**; `S 35° E` = 180° − 35° = **145°**; `S 35° W` = 180° + 35° = **215°**; `N 35° W` = 360° − 35° = **325°**.\n" +
                "2. **Back-Bearing Law (`Bearing of A FROM B`):**\n" +
                "   Draw a North line at B parallel to North at A. By alternate/co-interior angles:\n" +
                "   • If forward bearing `A→B < 180°`, **Back-Bearing = Forward + 180°**.\n" +
                "   • If forward bearing `A→B ≥ 180°`, **Back-Bearing = Forward − 180°**.\n" +
                "3. **Multi-Leg Paper 2 Solving Method (`A → B → C`):**\n" +
                "   • Step 1: Sketch vertical `N↑` arrows at BOTH A and B.\n" +
                "   • Step 2: Find the internal triangle corner `∠ABC` using `(Back-bearing of B→A)` and `(Forward bearing B→C)`.\n" +
                "   • Step 3: Solve distance `AC` via Cosine Rule (or Pythagoras if `∠ABC = 90°`) and small corner `∠BAC` via Sine Rule.\n" +
                "   • Step 4: Turn clockwise/anticlockwise from A's original forward bearing `A→B` to obtain bearing `C from A`!",
            keyFormula =
              "\\text{Back}(B\\to A) = \\text{Fwd}(A\\to B) \\pm 180^\\circ   |   \\angle ABC = |\\text{Back}(B\\to A) - \\text{Fwd}(B\\to C)|",
            examTip =
              "Read the word **'FROM'** carefully! 'Bearing of P FROM Q' puts the North cross at **Q**, NOT P — reversing 'from P' vs 'from Q' makes your answer off by 180°!",
            mechanismWhyHow =
              "All true North lines point parallel across a survey chart. Extending any leg backward reverses direction by one straight line (180°), guaranteeing the exact ±180° rule and creating alternate Z-angles at every intermediate vertex.",
            examIntelligence =
              "WAEC loves bearings that look oblique at first (like 040° then 130°, or 055° then 325°) whose back-bearing subtraction secretly reveals an exact 90° right triangle (`180°+40°−130° = 90°` or `235°−...`)!",
            recap = "North↑ clockwise 3 digits; anchor North at FROM point; Back = Fwd ± 180°; sketch North at every corner.",
            animationKey = "sine_cosine_triangle",
            keyDistinctions =
              listOf(
                "'Bearing of A FROM B' means stand at B looking toward A (North cross at B!), NOT stand at A.",
                "N θ W wraps backward from 360° (360° − θ), whereas S θ E subtracts from 180° (180° − θ).",
                "Double-check interior triangle angle ∠ABC never exceeds 180° (if |Diff| > 180°, take 360° − |Diff|!).",
              ),
            examTestAngles =
              listOf(
                "Converting compass direction S 38° E (from A to B) into the 3-figure bearing of A from B (322°).",
                "Two-leg trip where interior angle = 90° or 120°: find straight-line return distance and 3-figure return bearing.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Point B lies on a compass bearing of S 38° E from point A. What is the 3-figure bearing of A FROM B?",
                  options = listOf("038°", "142°", "218°", "322°"),
                  correctIndex = 3,
                  hint = "First convert S 38° E into 3-figure forward bearing (180° − 38° = 142°). Since 142° < 180°, add 180° for the back-bearing!",
                  explanation =
                    "Forward bearing of B from A = S 38° E = 180° − 38° = 142°. Because 142° < 180°, Back-bearing of A from B = 142° + 180° = 322° (equivalently N 38° W = 360° − 38° = 322°).",
                  optionExplanations =
                    listOf(
                      "038° is the N 38° E direction rather than the reversed N 38° W back-bearing.",
                      "142° is the forward bearing of B from A instead of A from B!",
                      "218° computes 180° + 38° (S 38° W) instead of 360° − 38° (N 38° W).",
                      "Correct! Forward B from A = 142°, so back-bearing A from B = 142° + 180° = 322°.",
                    ),
                ),
                MicroDrill(
                  prompt = "A survey team walks 8 km from O to A on bearing 035°, then turns and walks 6 km from A to B on bearing 125°. Find the straight distance OB and the interior angle ∠OAB.",
                  options = listOf(
                    "∠OAB = 145°, OB = 12 km",
                    "∠OAB = 90°, OB = 10 km",
                    "∠OAB = 60°, OB = √52 km",
                    "∠OAB = 90°, OB = 14 km",
                  ),
                  correctIndex = 1,
                  hint = "At corner A, back-bearing of O from A = 035° + 180° = 215°. Subtract leg AB bearing 125° to see ∠OAB!",
                  explanation =
                    "Back-bearing of O from A = 035° + 180° = 215°. Bearing of B from A is 125°. Interior angle ∠OAB = 215° − 125° = 90°! By Pythagoras on right ΔOAB: OB = √(8² + 6²) = 10 km.",
                  optionExplanations =
                    listOf(
                      "145° wrongly computes 180° − 035° without subtracting the second bearing 125°.",
                      "Correct! Back-bearing 215° − 125° = 90°, giving a 6-8-10 right triangle with OB = 10 km.",
                      "60° ignores parallel North lines or subtracts bearings incorrectly.",
                      "14 km adds 8 + 6 along a straight line instead of computing hypotenuse √(8² + 6²) = 10 km.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic11TrigBearingsPractice.workedExamples,
      guidedPractice = MathTopic11TrigBearingsPractice.guidedPractice,
      scenarios = MathTopic11TrigBearingsPractice.scenarios,
      misconceptions = MathTopic11TrigBearingsPractice.misconceptions,
      labType = PracticalLabType.TRIG_BEARING_LAB,
      labBrief =
        "Explore the 3-mode Trigonometry & Bearings Lab: rotate the CAST Unit Circle (0°–359°), solve acute vs obtuse Cosine Rule triangles, and plot 2-leg 3-Figure Navigation Bearings.",
      masteryProject = MathTopic11TrigBearingsPractice.masteryProject,
      cheatSheet = MathTopic11TrigBearingsPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "GeoGebra Unit Circle, Sine/Cosine Rules & Bearings",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Compare unit-circle CAST signs with sine/cosine wave graphs and construct 3-figure bearing triangles.",
          ),
          VerifiedExternalResource(
            title = "Desmos Trig Wave & Equation Plotter",
            provider = "Desmos",
            kind = "Interactive Graphing Tool",
            url = "https://www.desmos.com/calculator",
            description = "Graph y = a sin(bx) + c, visualize periods and asymptotes, and verify solutions in 0° ≤ x ≤ 360°.",
          ),
          VerifiedExternalResource(
            title = "Trigonometry, Identities & Non-Right Triangles",
            provider = "Khan Academy",
            kind = "Concept & Practice Guide",
            url = "https://www.khanacademy.org/math/trigonometry",
            description = "Step-by-step proofs and practice on special triangles, unit circle symmetry, Sine Rule, and Cosine Rule.",
          ),
        ),
      exercises = MathTopic11TrigBearingsPractice.exercises,
    )
}
