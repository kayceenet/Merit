package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 12:
 * Coordinate Geometry: Midpoints, Ratio Division, Gradients, Perpendicular Bisectors, Angles & Circles
 * (Mathematics Module 04 Closing Lesson).
 * Mapped explicitly to JAMB UTME Sec. 3.4 & WAEC WASSCE Coordinate Geometry.
 */
object MathTopic12CoordGeom {

  val lesson: Lesson =
    Lesson(
      id = "math_12_coordinate_geometry",
      moduleId = "math_mod_4",
      subjectId = "mathematics",
      title = "Coordinate Geometry: Midpoints, Gradients & Circles",
      durationMinutes = 52,
      syllabusTag = "JAMB Sec. 3.4 • WAEC Coordinate Geometry",
      prerequisites =
        listOf(
          "Pythagoras' theorem and quadratic equation solving (Topic 05)",
          "Linear simultaneous equations (Topic 04) and basic trigonometry tan θ slopes (Topic 11)",
        ),
      dependencySummary =
        "Directly links geometric straight lines and circle tangents to instantaneous derivative slopes m = dy/dx and stationary points in Differential Calculus (Topic 13).",
      learningOutcomes =
        listOf(
          "Compute Euclidean distances, midpoints, missing endpoints, collinearity, and polygon vertex coordinates.",
          "Divide line segments internally and externally in a given ratio m : n and determine triangle centroids.",
          "Calculate gradients m = Δy/Δx = tan θ and test parallel (m₁ = m₂) vs perpendicular (m₁m₂ = −1) straight lines.",
          "Form straight-line equations in slope-intercept, point-gradient, two-point, and double-intercept forms, including perpendicular bisectors.",
          "Find the acute angle between two lines and the shortest perpendicular distance from a point to a line.",
          "Convert between centre-radius and general circle forms (handling leading coefficients k ≠ 1) and test point positions.",
          "Derive tangents, normals, and external tangent lengths for circles, and classify secant, tangent, and non-intersecting lines.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 3.4 (Coordinate Geometry: Lines, Gradients, Distance, Midpoint & Circles)",
          waecSection = "WAEC WASSCE General & Further Mathematics Coordinate Geometry (Straight Lines, Bisectors & Circles)",
          jambObjectives =
            listOf(
              "Determine distance between two points, midpoint, gradient, parallel/perpendicular conditions, and collinearity.",
              "Find equations of straight lines (including perpendicular bisectors) and acute angles between lines.",
              "Determine centre and radius of a circle from standard or general equations and solve tangent problems.",
            ),
          waecObjectives =
            listOf(
              "Prove triangle/quadrilateral properties (right-angled, parallelogram, rhombus) via gradients and distances.",
              "Divide line segments in ratio m : n and compute perpendicular point-to-line distances.",
              "Deduce circle equations from diameter endpoints, normalize non-unit coefficients, and write tangent/normal equations.",
            ),
          overlapSummary =
            "Both JAMB and WAEC examine distance, midpoint, internal ratio division, m₁ = m₂ vs m₁m₂ = −1, perpendicular bisectors, circle centre/radius extraction, and tangent perpendicularity to radii.",
          jambSpecificFocus =
            "Rapid parameter questions (parallel k, missing endpoint from distance/midpoint, angle tan α, and traps starting circles with 2x² + 2y² or 3x² + 3y²).",
          waecSpecificFocus =
            "Paper 2 multi-step derivations awarding M1/A1 marks for explicit perpendicular bisector working, intersection points, and tangent/normal equations at touchpoint P.",
          waecPracticalFocus =
            "Three-Guardrail Coordinate Protocol: (1) Lock consistent subtraction order (Point 2 − Point 1) on top and bottom of slopes; (2) Divide by leading coefficient of x² and y² BEFORE extracting circle centre (−g, −f); (3) Check perpendicular bisectors use BOTH Midpoint AND −1/m.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 3.4: Coordinate Geometry)",
              "WAEC WASSCE General Mathematics Syllabus (Coordinate Geometry of Straight Lines & Circles)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Books 2–3)",
              "MAN (Mathematical Association of Nigeria) — Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Gradient (m = Rise / Run)",
            definition = "Measure of steepness of a straight line: m = (y₂ − y₁)/(x₂ − x₁) = tan θ, where θ is anticlockwise inclination from +x-axis.",
            simpleMeaning = "Vertical climb per 1 horizontal step right.",
            examUsage = "Parallel lines share m₁ = m₂; perpendicular lines satisfy m₁ · m₂ = −1.",
          ),
          VocabularyEntry(
            term = "Midpoint & Diagonal Bisection",
            definition = "Exact centre pin of segment AB: M = ((x₁ + x₂)/2, (y₁ + y₂)/2); in parallelograms, diagonals AC and BD share the identical midpoint.",
            simpleMeaning = "Average of both x's and both y's.",
            examUsage = "Find missing corner D of parallelogram ABCD instantly via D = A + C − B!",
          ),
          VocabularyEntry(
            term = "Internal Section Ratio (m : n)",
            definition = "Point P splitting AB internally with AP : PB = m : n has coordinates ((nx₁ + mx₂)/(m + n), (ny₁ + my₂)/(m + n)).",
            simpleMeaning = "Weight each endpoint by the FAR segment ratio (n times A + m times B).",
            examUsage = "Verify point sits closer to B when m > n; midpoint is simply m = n = 1.",
          ),
          VocabularyEntry(
            term = "Perpendicular Bisector",
            definition = "Line cutting segment AB at 90° strictly through its midpoint — the locus of all points equidistant from A and B.",
            simpleMeaning = "Combine Midpoint M + flipped negative reciprocal gradient −1/m_AB.",
            examUsage = "High-frequency WAEC Paper 2 question; also locates circle circumcentres.",
          ),
          VocabularyEntry(
            term = "Acute Angle Between Lines (tan α)",
            definition = "For lines of gradients m₁ and m₂ (m₁m₂ ≠ −1), acute intersection angle satisfies tan α = |(m₁ − m₂)/(1 + m₁m₂)|.",
            simpleMeaning = "Takes absolute value so tan α ≥ 0 gives the acute angle (0° ≤ α < 90°).",
            examUsage = "When denominator 1 + m₁m₂ = 0, the lines meet at 90°.",
          ),
          VocabularyEntry(
            term = "Point-to-Line Distance",
            definition = "Shortest perpendicular drop from external point (x₀, y₀) to line ax + by + c = 0: d = |ax₀ + by₀ + c| / √(a² + b²).",
            simpleMeaning = "Plug point into line equation, take magnitude, divide by √(a² + b²).",
            examUsage = "Setting distance from Circle Centre (a, b) equal to radius r proves tangency cleanly!",
          ),
          VocabularyEntry(
            term = "General Circle Equation",
            definition = "Expanded circle x² + y² + 2gx + 2fy + c = 0 (with unit leading coefficients!) having centre (−g, −f) and radius √(g² + f² − c).",
            simpleMeaning = "Divide by x² coefficient first, then halve and negate x, y coefficients for Centre.",
            examUsage = "Check g² + f² − c > 0 for a real circle; divide 2x² + 2y²... by 2 first!",
          ),
          VocabularyEntry(
            term = "Circle Tangent vs Normal",
            definition = "At boundary point P(x₁, y₁), the Normal runs along radius CP, while the Tangent runs perpendicular to radius CP (m_tan = −1/m_CP).",
            simpleMeaning = "Normal points through circle centre; Tangent grazes circumference at 90°.",
            examUsage = "External tangent length from Q(x₀, y₀) equals √(CQ² − r²).",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Euclidean Distance, Midpoints, Collinearity & Polygon Proofs",
            explanation =
              "Cartesian coordinates translate every geometric triangle or quadrilateral into exact arithmetic:\n\n" +
                "• **Euclidean Distance:** Placing `A(x₁, y₁)` and `B(x₂, y₂)` builds horizontal leg `Δx = x₂ − x₁` and vertical leg `Δy = y₂ − y₁`:\n" +
                "  **d = √[(x₂ − x₁)² + (y₂ − y₁)²]**.\n" +
                "• **Midpoint & Reverse Endpoint:** `M = ((x₁ + x₂)/2, (y₁ + y₂)/2)`. Given `A` and midpoint `M`, recover opposite endpoint `B = 2M − A` directly.\n" +
                "• **Parallelogram 4th Vertex Shortcut:** In ordered parallelogram `ABCD`, diagonals `AC` and `BD` bisect each other at the exact same midpoint, so **A + C = B + D ⇒ D = A + C − B**.\n" +
                "• **Collinearity:** Points `A, B, C` lie on ONE straight line if and only if **m_AB = m_BC** (and share point `B`).",
            keyFormula =
              "d = \\sqrt{(x_2-x_1)^2 + (y_2-y_1)^2},\\quad M = \\left(\\frac{x_1+x_2}{2},\\frac{y_1+y_2}{2}\\right),\\quad D = A + C - B",
            examTip =
              "When distance equations give `(y − 3)² = 64`, NEVER drop the negative square root! Always take **±8** first, then filter by any quadrant or sign constraint (`k < 0`).",
            mechanismWhyHow =
              "Dropping perpendiculars from A and B parallel to the x- and y-axes forms a right triangle whose legs are |x₂ − x₁| and |y₂ − y₁|; Pythagoras immediately yields d², while averaging coordinates linearly places M equidistant along both axes.",
            examIntelligence =
              "JAMB loves solving unknown coordinate `k` from a distance `d = 10` (Watch out for TWO roots!) or computing the fourth vertex `D` of a parallelogram.",
            recap = "d² = Δx² + Δy² (keep ± roots!); Midpoint averages; Parallelogram opposite corners satisfy A + C = B + D.",
            animationKey = "coord_distance_midpoint",
            keyDistinctions =
              listOf(
                "Squaring kills signs in distance d², so a distance equation (k − 3)² = 64 yields TWO valid coordinates unless restricted.",
                "In parallelogram PQRS (cyclic order!), opposite diagonals are PR and QS ⇒ S = P + R − Q (NEVER P + Q − R!).",
                "Three points can form an isosceles triangle (AB = BC) even if not collinear — check equal slopes m_AB = m_BC for collinearity.",
              ),
            examTestAngles =
              listOf(
                "Solving k < 0 when distance between (−2, 3) and (4, k) equals 10 units.",
                "Deducing missing 4th vertex S of parallelogram PQRS using diagonal midpoint matching.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Vertices P(1, 2), Q(5, 4), and R(7, 9) form three consecutive corners of parallelogram PQRS. Find vertex S.",
                  options = listOf("(3, 7)", "(11, 11)", "(−1, −3)", "(3, 5)"),
                  correctIndex = 0,
                  hint = "Diagonals PR and QS share the same midpoint, so P + R = Q + S ⇒ S = P + R − Q!",
                  explanation =
                    "In parallelogram PQRS, diagonals PR and QS bisect each other: (P + R)/2 = (Q + S)/2 ⇒ S = P + R − Q = (1 + 7 − 5, 2 + 9 − 4) = (3, 7).",
                  optionExplanations =
                    listOf(
                      "Correct! Midpoint of PR is (4, 5.5), matching midpoint of QS for S(3, 7).",
                      "(11, 11) computes Q + R − P, placing the 4th corner on the opposite side!",
                      "(−1, −3) computes P + Q − R, also matching the wrong diagonal.",
                      "(3, 5) subtracts 9 − 4 wrongly inside the y-coordinate.",
                    ),
                ),
                MicroDrill(
                  prompt = "The distance between A(−2, 3) and B(4, k) is 10 units, and k < 0. What is the exact value of k?",
                  options = listOf("11", "−1", "−5", "−11"),
                  correctIndex = 2,
                  hint = "(4 − (−2))² + (k − 3)² = 10² ⇒ 36 + (k − 3)² = 100 ⇒ k − 3 = ±8!",
                  explanation =
                    "Using Pythagoras: 6² + (k − 3)² = 100 ⇒ (k − 3)² = 64 ⇒ k − 3 = +8 (k = 11) or k − 3 = −8 (k = −5). Given k < 0, the required value is k = −5.",
                  optionExplanations =
                    listOf(
                      "11 is the positive solution from k − 3 = +8, violating the condition k < 0.",
                      "−1 miscalculates √64 = 4 (giving 3 − 4 = −1) or forgets 6² = 36.",
                      "Correct! Taking k − 3 = −8 yields k = 3 − 8 = −5 (< 0).",
                      "−11 flips the sign of +11 rather than solving k − 3 = −8.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Internal & External Section Ratios and Triangle Centroid",
            explanation =
              "Not every division point sits halfway (`1 : 1`). Whenever a line segment `AB` is cut in ratio `m : n`:\n\n" +
                "1. **Internal Division (`AP : PB = m : n`):**\n" +
                "   **P = ((n x₁ + m x₂)/(m + n), (n y₁ + m y₂)/(m + n))**.\n" +
                "   Notice the **Cross-Weight Law**: ratio piece `m` lies adjacent to `A`, so it pulls toward `B(x₂, y₂)`, while piece `n` multiplies `A(x₁, y₁)`!\n" +
                "2. **External Division (`AQ : QB = m : n`, outside segment `AB`):**\n" +
                "   **Q = ((m x₂ − n x₁)/(m − n), (m y₂ − n y₁)/(m − n))** (`m ≠ n`).\n" +
                "3. **Triangle Centroid (`G`):**\n" +
                "   Medians intersect at `G = ((x₁ + x₂ + x₃)/3, (y₁ + y₂ + y₃)/3)`, which internally divides every vertex-to-midpoint median in ratio **2 : 1**!",
            keyFormula =
              "P_{\\text{int}} = \\left(\\frac{nx_1 + mx_2}{m+n},\\;\\frac{ny_1 + my_2}{m+n}\\right),\\quad G = \\left(\\frac{x_1+x_2+x_3}{3},\\;\\frac{y_1+y_2+y_3}{3}\\right)",
            examTip =
              "Always sanity-check your answer! If `AP : PB = 2 : 3`, point `P` sits CLOSER to `A` than `B` (`2/5` of the way from `A` to `B`), so B cannot pull it past the midpoint!",
            mechanismWhyHow =
              "Moving from A to B shifts x by Δx = x₂ − x₁. Travelling fraction m/(m+n) of that displacement gives x_P = x₁ + m(x₂ − x₁)/(m + n) = [(m+n)x₁ + mx₂ − mx₁]/(m+n) = (nx₁ + mx₂)/(m+n)!",
            examIntelligence =
              "WAEC/Further Maths tests internal ratio division (`2:3`, `3:4`) and centroid coordinates; swapping `m` and `n` is the #1 distractor across MCQ banks.",
            recap = "Cross weights: n multiplies A(x₁,y₁) and m multiplies B(x₂,y₂); Centroid averages all 3 vertices ÷ 3.",
            animationKey = "coord_ratio_division",
            keyDistinctions =
              listOf(
                "Cross-weighting puts n on Point 1 (A) and m on Point 2 (B) — never multiply A by m!",
                "External division subtracts `(m x₂ − n x₁)/(m − n)` whereas internal division adds `(nx₁ + mx₂)/(m + n)`.",
                "Centroid divides by 3 (mean of 3 corners), NOT by 2 (midpoint of 2 corners).",
              ),
            examTestAngles =
              listOf(
                "Dividing segment from A(−2, 5) to B(8, −5) internally in ratio 2 : 3.",
                "Finding centroid G of ΔABC given all 3 corners, or finding missing corner C given centroid G and A, B.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Point P divides the line segment joining A(−2, 5) to B(8, −5) internally in the ratio 2 : 3. Find the coordinates of P.",
                  options = listOf("(2, 1)", "(4, −1)", "(3, 0)", "(1, 2)"),
                  correctIndex = 0,
                  hint = "Cross weights: multiply A(−2, 5) by 3 and B(8, −5) by 2, then divide both sums by (2 + 3) = 5!",
                  explanation =
                    "x_P = (3(−2) + 2(8)) / (2 + 3) = (−6 + 16) / 5 = 10/5 = 2; y_P = (3(5) + 2(−5)) / 5 = (15 − 10) / 5 = 5/5 = 1 ⇒ P(2, 1).",
                  optionExplanations =
                    listOf(
                      "Correct! Weighted cross-average gives ((−6+16)/5, (15−10)/5) = (2, 1).",
                      "(4, −1) swaps the ratio weights — applying m = 2 to A and n = 3 to B!",
                      "(3, 0) ignores the 2:3 ratio and computes the 1:1 midpoint instead.",
                      "(1, 2) reverses the x and y coordinates of P.",
                    ),
                ),
                MicroDrill(
                  prompt = "Triangle ABC has vertices A(1, 4), B(5, −2), and C(6, 7). What are the coordinates of its centroid G?",
                  options = listOf("(6, 4.5)", "(3, 4)", "(4, 3)", "(5, 3)"),
                  correctIndex = 2,
                  hint = "Centroid G averages all three vertex coordinates: sum all x's ÷ 3 and sum all y's ÷ 3!",
                  explanation =
                    "x_G = (1 + 5 + 6)/3 = 12/3 = 4; y_G = (4 + (−2) + 7)/3 = 9/3 = 3 ⇒ G(4, 3).",
                  optionExplanations =
                    listOf(
                      "(6, 4.5) divides the coordinate totals by 2 instead of 3 vertices!",
                      "(3, 4) swaps the x and y coordinates.",
                      "Correct! Mean of vertices = (12/3, 9/3) = (4, 3).",
                      "(5, 3) misadds 1 + 5 + 6 as 15 instead of 12.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Gradients (m = Δy/Δx = tan θ), Parallel & Perpendicular Rules",
            explanation =
              "Gradient measures both steepness and tilt direction on the Cartesian plane:\n\n" +
                "• **Slope & Inclination Link:** For any two distinct points `(x₁, y₁)` and `(x₂, y₂)`:\n" +
                "  **m = (y₂ − y₁) / (x₂ − x₁) = tan θ** (where `θ` is measured anticlockwise from the positive x-axis).\n" +
                "• **Reading General Lines (`ax + by + c = 0`):** Isolate `y` FIRST: `y = (−a/b)x − c/b`, revealing **m = −a/b** and **y-intercept = −c/b**!\n" +
                "• **Horizontal vs Vertical:** Horizontal `y = k` has `m = 0`; Vertical `x = k` has **undefined** gradient (and every horizontal line is perpendicular to every vertical line!).\n" +
                "• **Parallel vs Perpendicular Criterion:**\n" +
                "  – **Parallel (`L₁ ∥ L₂`):** Identical slopes ⇒ **m₁ = m₂** (equivalent ratios `a₁/b₁ = a₂/b₂`).\n" +
                "  – **Perpendicular (`L₁ ⊥ L₂`):** **m₁ · m₂ = −1 ⇒ m₂ = −1/m₁** (flip BOTH fraction AND sign!).",
            keyFormula =
              "m = \\frac{y_2-y_1}{x_2-x_1} = \\tan\\theta   |   \\text{Parallel: } m_1 = m_2   |   \\text{Perp: } m_1 m_2 = -1",
            examTip =
              "Never pull slope `a` straight from `ax + by + c = 0`! Rearrange into `y = mx + c` (or use `−a/b`) — e.g. `4x + 6y = 15` has slope `−4/6 = −2/3`, NOT `+4`!",
            mechanismWhyHow =
              "Rotating a triangle with horizontal run `a` and vertical rise `b` (slope `b/a`) anticlockwise by 90° sends the run upward (`+a`) and the rise leftward (`−b`), turning the new slope into `a / (−b) = −a/b`, whose product with `b/a` is identically `−1`.",
            examIntelligence =
              "JAMB tests reading inclination `θ = 30°/45°/60°` from equations like `√3 y − x = 6`, plus unknown coefficient `k` making two general lines parallel or perpendicular.",
            recap = "y = mx + c BEFORE reading m; m = tan θ; Parallel keeps m, Perpendicular flips −1/m.",
            animationKey = "coord_gradient_parallel_perp",
            keyDistinctions =
              listOf(
                "Vertical line x = 4 has undefined slope, NOT zero slope (horizontal y = 4 has m = 0).",
                "Slope is Δy / Δx (Rise OVER Run) — never invert to Δx / Δy!",
                "Perpendicular requires negative reciprocal (−1/m), not merely negative (−m) or positive reciprocal (+1/m).",
              ),
            examTestAngles =
              listOf(
                "Finding gradient of a line perpendicular to 4x + 6y − 15 = 0.",
                "Finding angle of inclination θ with +x-axis of line √3 y − x = 6.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the gradient of any straight line that is PERPENDICULAR to 4x + 6y − 15 = 0.",
                  options = listOf("−2/3", "+2/3", "+3/2", "−3/2"),
                  correctIndex = 2,
                  hint = "First rewrite 6y = −4x + 15 to find m₁ = −2/3, then take negative reciprocal −1/m₁!",
                  explanation =
                    "Rearranging: 6y = −4x + 15 ⇒ y = (−2/3)x + 5/2, so m₁ = −2/3. Negative reciprocal m₂ = −1/(−2/3) = +3/2.",
                  optionExplanations =
                    listOf(
                      "−2/3 is the gradient of a PARALLEL line (m₁), before flipping perpendicular!",
                      "+2/3 negates m₁ without inverting numerator and denominator.",
                      "Correct! m₁ = −4/6 = −2/3 flips sign and fraction to m₂ = +3/2.",
                      "−3/2 inverts the fraction 2/3 without negating the minus sign.",
                    ),
                ),
                MicroDrill(
                  prompt = "What acute angle θ does the straight line √3 y − x = 6 make with the positive x-axis?",
                  options = listOf("30°", "45°", "60°", "150°"),
                  correctIndex = 0,
                  hint = "Rearrange into y = mx + c to isolate slope m = tan θ cleanly!",
                  explanation =
                    "Rewrite √3 y = x + 6 ⇒ y = (1/√3)x + 6/√3. Thus gradient m = tan θ = 1/√3 ⇒ acute inclination angle θ = 30°.",
                  optionExplanations =
                    listOf(
                      "Correct! Slope m = 1/√3 corresponds to special angle tan 30° = 1/√3.",
                      "45° would require m = tan 45° = 1 (equal coefficients of x and y).",
                      "60° misreads y = √3 x instead of dividing by √3 (tan 60° = √3).",
                      "150° corresponds to a NEGATIVE slope m = −1/√3 (e.g., √3 y + x = 6).",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Straight-Line Equations, Intercept Forms & Perpendicular Bisectors",
            explanation =
              "Select whichever standard straight-line equation matches the given clues cleanly:\n\n" +
                "1. **Gradient-Intercept Form:** `y = mx + c` (best when slope `m` and y-intercept `(0, c)` are known).\n" +
                "2. **Point-Gradient Form:** `y − y₁ = m(x − x₁)` (universal JAMB/WAEC builder for ANY point + slope!).\n" +
                "3. **Double-Intercept Form:** `x/a + y/b = 1` (line cuts x-axis at `(a, 0)` and y-axis at `(0, b)`, framing an axis triangle of area **½ |a b|**).\n" +
                "4. **Perpendicular Bisector of Segment AB (Two-Key Method):**\n" +
                "   • **Key 1 (Bisector):** Compute **Midpoint M** of `AB` — the line MUST pass through `M`!\n" +
                "   • **Key 2 (Perpendicular):** Compute `m_AB`, then flip sign & fraction to **m_perp = −1/m_AB**.\n" +
                "   • Plug `(M, m_perp)` into `y − y_M = m_perp(x − x_M)`.\n" +
                "• **Intersections:** Equate two lines simultaneously to find their unique junction `(x₀, y₀)`.",
            keyFormula =
              "y - y_1 = m(x - x_1)   |   \\frac{x}{a} + \\frac{y}{b} = 1   |   \\text{Bisector uses } (M_{AB},\\; -1/m_{AB})",
            examTip =
              "Check your finished equation in 2 seconds by plugging BOTH coordinates of the required point (e.g. midpoint `M`) back into `Ax + By + C = 0` to verify it equals zero!",
            mechanismWhyHow =
              "Any point P(x, y) lying on the perpendicular bisector of AB satisfies equidistant condition PA² = PB². Expanding (x − x₁)² + (y − y₁)² = (x − x₂)² + (y − y₂)² cancels ALL quadratic x² and y² terms cleanly, collapsing directly into the linear equation through Midpoint M with slope −1/m_AB!",
            examIntelligence =
              "WAEC Paper 2 frequently chains 'Find the perpendicular bisector of AB' directly into 'Find where it cuts line L₂ or the y-axis'.",
            recap = "Point + slope → y−y₁ = m(x−x₁); Double intercept x/a + y/b = 1; Bisector MUST use Midpoint M AND −1/m.",
            animationKey = "coord_line_equations_bisector",
            keyDistinctions =
              listOf(
                "A perpendicular bisector passes through MIDPOINT M, NEVER through endpoint A or B!",
                "In double-intercept x/a + y/b = 1, minus y-intercept (0, −6) keeps the minus sign: x/a − y/6 = 1.",
                "Triangle area bounded by a line and the coordinate axes uses magnitudes ½|x-int × y-int| (always positive!).",
              ),
            examTestAngles =
              listOf(
                "Deriving equation of the perpendicular bisector of A(1, 3) and B(5, −1).",
                "Forming line cutting x-axis at (4, 0) and y-axis at (0, −6) plus area of triangle formed with axes.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the equation of the perpendicular bisector of the segment joining A(1, 3) and B(5, −1).",
                  options = listOf("x + y − 4 = 0", "x − y + 2 = 0", "x − y − 2 = 0", "x − y − 4 = 0"),
                  correctIndex = 2,
                  hint = "Find Midpoint M = (3, 1) and m_AB = (−1 − 3)/(5 − 1) = −1 ⇒ m_perp = +1!",
                  explanation =
                    "Midpoint M = ((1 + 5)/2, (3 − 1)/2) = (3, 1). Slope m_AB = −4/4 = −1 ⇒ m_perp = +1. Using y − 1 = 1(x − 3) gives y = x − 2 ⇒ x − y − 2 = 0.",
                  optionExplanations =
                    listOf(
                      "x + y − 4 = 0 keeps m_AB = −1 instead of taking perpendicular slope m_perp = +1 (it's the line AB itself!).",
                      "x − y + 2 = 0 builds the perpendicular through endpoint A(1, 3) instead of Midpoint M(3, 1).",
                      "Correct! Midpoint (3, 1) satisfies 3 − 1 − 2 = 0 and gradient +1 is perpendicular to −1.",
                      "x − y − 4 = 0 makes a sign error expanding y − 1 = x + 3.",
                    ),
                ),
                MicroDrill(
                  prompt = "A straight line cuts the x-axis at (4, 0) and the y-axis at (0, −6). Find its equation and the area of the triangle formed with the axes.",
                  options = listOf(
                    "3x + 2y = 12, Area = 12",
                    "3x − 2y = 12, Area = 12",
                    "2x − 3y = 12, Area = 12",
                    "3x − 2y = 12, Area = 24",
                  ),
                  correctIndex = 1,
                  hint = "Use double-intercept form x/a + y/b = 1 with a = 4 and b = −6; Area = ½ × base × height = ½(4)(6)!",
                  explanation =
                    "Substitute a = 4, b = −6: x/4 + y/(−6) = 1. Multiplying through by 12 gives 3x − 2y = 12 (check: x = 4, y = 0 ⇒ 12 ✓; x = 0, y = −6 ⇒ 12 ✓). Area = ½ × 4 × 6 = 12 square units.",
                  optionExplanations =
                    listOf(
                      "3x + 2y = 12 uses y-intercept +6 instead of −6.",
                      "Correct! x/4 − y/6 = 1 clears to 3x − 2y = 12, and ½(4)(6) = 12.",
                      "2x − 3y = 12 swaps the x- and y-intercepts (putting 6 on x and −4 on y).",
                      "Area = 24 forgets the ½ factor in triangle area ½ × base × height.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Angle Between Two Lines, Point-to-Line Distance & Shoelace Area",
            explanation =
              "Further coordinate metrics measure exact angles, gaps, and enclosed polygon areas without plotting to scale:\n\n" +
                "• **Acute Angle `α` Between Lines (`m₁, m₂`):**\n" +
                "  **tan α = |(m₁ − m₂) / (1 + m₁ m₂)|**\n" +
                "  – If `1 + m₁ m₂ = 0`, lines meet at **90°**; if `m₁ − m₂ = 0`, angle is **0°** (parallel).\n" +
                "• **Perpendicular Distance from Point `(x₀, y₀)` to Line `ax + by + c = 0`:**\n" +
                "  **d = |a x₀ + b y₀ + c| / √(a² + b²)**\n" +
                "  (Warning: move ALL terms to one side `ax + by + c = 0` first, and divide by √(a² + b²)!)\n" +
                "• **Distance Between Two Parallel Lines:** Align `ax + by + c₁ = 0` and `ax + by + c₂ = 0` with identical `(a, b)`, then **d = |c₁ − c₂| / √(a² + b²)**.\n" +
                "• **Shoelace Triangle Area:** Area = **½ |x₁(y₂ − y₃) + x₂(y₃ − y₁) + x₃(y₁ − y₂)|** (equals `0` when collinear!).",
            keyFormula =
              "\\tan\\alpha = \\left|\\frac{m_1-m_2}{1+m_1 m_2}\\right|   |   d = \\frac{|ax_0+by_0+c|}{\\sqrt{a^2+b^2}}",
            examTip =
              "When finding distance between `3x + 4y = 5` and `6x + 8y = 30`, scale the second line by ÷2 (`3x + 4y − 15 = 0`) so BOTH share exact `(3, 4)` before computing `|−5 − (−15)| / 5 = 2`!",
            mechanismWhyHow =
              "Because inclination angles θ₁ and θ₂ satisfy tan θ₁ = m₁ and tan θ₂ = m₂, the angle between lines α = |θ₁ − θ₂| immediately invokes compound tangent formula tan(θ₁ − θ₂) = (tan θ₁ − tan θ₂)/(1 + tan θ₁ tan θ₂) = (m₁ − m₂)/(1 + m₁m₂).",
            examIntelligence =
              "JAMB loves pairs giving special tangents like `tan α = 1` (`45°`) or `1/√3` (`30°`); WAEC uses point-to-line distance both directly and to prove circle tangency (`d(C, line) = r`).",
            recap = "tan α = |(m₁−m₂)/(1+m₁m₂)|; Point-to-line = |ax₀+by₀+c|/√(a²+b²); equalize (a, b) before parallel line distance!",
            animationKey = "coord_angle_between_lines",
            keyDistinctions =
              listOf(
                "Always take absolute value |...| in tan α so you return the ACUTE angle (≤ 90°), not obtuse 180° − α.",
                "In d = |ax₀ + by₀ + c|/√(a² + b²), NEVER omit the denominator √(a² + b²)!",
                "Check signs carefully when both negative coefficients and negative coordinates multiply (e.g., −4(−1) = +4).",
              ),
            examTestAngles =
              listOf(
                "Finding acute angle between y = 3x − 1 and y = ½x + 4 (tan α = 1 ⇒ 45°).",
                "Computing perpendicular distance from P(2, −1) to line 3x − 4y + 5 = 0.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the acute angle between the two straight lines y = 3x − 1 and y = ½x + 4.",
                  options = listOf("30°", "45°", "60°", "90°"),
                  correctIndex = 1,
                  hint = "Substitute m₁ = 3 and m₂ = ½ into tan α = |(m₁ − m₂)/(1 + m₁m₂)|!",
                  explanation =
                    "tan α = |(3 − 0.5) / (1 + 3(0.5))| = |2.5 / 2.5| = 1 ⇒ α = tan⁻¹(1) = 45°.",
                  optionExplanations =
                    listOf(
                      "30° comes from tan α = 1/√3 rather than 1.",
                      "Correct! Numerator 2.5 equals denominator 2.5, giving tan α = 1 ⇒ 45°.",
                      "60° corresponds to tan α = √3 rather than 1.",
                      "90° occurs only when m₁m₂ = −1 (here 3 × ½ = +1.5 ≠ −1).",
                    ),
                ),
                MicroDrill(
                  prompt = "Calculate the shortest perpendicular distance from point P(2, −1) to the straight line 3x − 4y + 5 = 0.",
                  options = listOf("7/5 units", "1 unit", "3 units", "15 units"),
                  correctIndex = 2,
                  hint = "Plug x₀ = 2, y₀ = −1 carefully into |3x₀ − 4y₀ + 5| / √(3² + (−4)²). Watch −4(−1) = +4!",
                  explanation =
                    "d = |3(2) − 4(−1) + 5| / √(3² + (−4)²) = |6 + 4 + 5| / √25 = 15 / 5 = 3 units.",
                  optionExplanations =
                    listOf(
                      "7/5 comes from writing −4(−1) = −4 instead of +4 in |6 − 4 + 5| = 7.",
                      "1 unit makes multiple sign flips inside the numerator.",
                      "Correct! |6 + 4 + 5| / 5 = 15 / 5 = 3 units.",
                      "15 units computes only the numerator |ax₀ + by₀ + c|, forgetting to divide by √(3² + 4²) = 5.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Equations of a Circle (Standard, General, Diameter) & Point Classification",
            explanation =
              "A circle is the locus of all points `(x, y)` staying exact distance `r` from fixed centre `(a, b)`:\n\n" +
                "1. **Standard Centre-Radius Form:** **(x − a)² + (y − b)² = r²**.\n" +
                "2. **Diameter Form (Endpoints `A(x₁, y₁)` and `B(x₂, y₂)`):**\n" +
                "   Centre = `Midpoint(A, B)` and `r = ½|AB|`, OR direct Thales perpendicular form:\n" +
                "   **(x − x₁)(x − x₂) + (y − y₁)(y − y₂) = 0**.\n" +
                "3. **General Form (`x² + y² + 2gx + 2fy + c = 0`):**\n" +
                "   • **MANDATORY STEP 0:** If equation begins with `k x² + k y² + ...` (`k ≠ 1`), **DIVIDE EVERY TERM BY `k` FIRST**!\n" +
                "   • **Centre = (−g, −f)** (HALVE coefficients of `x, y` AND FLIP THEIR SIGNS!).\n" +
                "   • **Radius r = √(g² + f² − c)** (real circle requires `g² + f² − c > 0`).\n" +
                "4. **Point vs Circle Classification:** Compare `d² = (x₀ − a)² + (y₀ − b)²` against `r²`: `< r²` Inside, `= r²` On circle, `> r²` Outside. (Also: touching `x`-axis `⇒ r = |b|`; touching `y`-axis `⇒ r = |a|`.)",
            keyFormula =
              "(x-a)^2 + (y-b)^2 = r^2   |   x^2+y^2+2gx+2fy+c=0 \\implies C(-g,-f),\\; r = \\sqrt{g^2+f^2-c}",
            examTip =
              "The #1 trap in JAMB & NECO circle questions is starting with `2x² + 2y²` or `3x² + 3y²`! Circle `÷k` in bright ink BEFORE reading `(−g, −f)` or `√(g² + f² − c)`!",
            mechanismWhyHow =
              "Expanding (x − a)² + (y − b)² = r² gives x² + y² − 2ax − 2by + (a² + b² − r²) = 0. Matching term-by-term with 2gx + 2fy + c forces g = −a (so centre a = −g), f = −b (so b = −f), and c = a² + b² − r² = g² + f² − r² ⇒ r² = g² + f² − c.",
            examIntelligence =
              "Expect non-unit coefficient traps (`2x² + 2y²...`), circles formed on diameter `AB`, and finding whether a coordinate sits inside, on, or outside a circle.",
            recap = "Divide by coeff of x² first; Centre (−g, −f); r = √(g²+f²−c); compare (x−a)²+(y−b)² with r².",
            animationKey = "coord_circle_standard_general",
            keyDistinctions =
              listOf(
                "A valid circle MUST have EQUAL coefficients of x² and y² and ZERO xy term!",
                "Wait on signs inside radius: r = √(g² + f² − c) — subtracting negative c turns −(−11) into +11!",
                "Standard form (x + 2)² + (y − 5)² = 16 has centre (−2, +5) and radius √16 = 4 (not +2, −5 or r = 16!).",
              ),
            examTestAngles =
              listOf(
                "Extracting centre & radius from 2x² + 2y² − 12x + 8y + 8 = 0.",
                "Building circle on diameter A(−1, 2) to B(5, 10) and classifying external/interior point T(4, 10).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the centre and radius of the circle 2x² + 2y² − 12x + 8y + 8 = 0.",
                  options = listOf(
                    "Centre (6, −4), r = 2√11",
                    "Centre (−3, 2), r = 3",
                    "Centre (3, −2), r = 3",
                    "Centre (3, −2), r = √17",
                  ),
                  correctIndex = 2,
                  hint = "Divide EVERY term by 2 FIRST to normalize to x² + y² − 6x + 4y + 4 = 0!",
                  explanation =
                    "Dividing by 2 gives x² + y² − 6x + 4y + 4 = 0, so g = −3, f = 2, c = 4. Centre = (−g, −f) = (3, −2), and r = √((−3)² + 2² − 4) = √(9 + 4 − 4) = √9 = 3.",
                  optionExplanations =
                    listOf(
                      "Centre (6, −4) forgets to divide the equation by leading coefficient 2 before halving!",
                      "Centre (−3, 2) forgets to negate g and f when reading (−g, −f).",
                      "Correct! Dividing by 2 yields x² + y² − 6x + 4y + 4 = 0 ⇒ Centre (3, −2), r = 3.",
                      "√17 adds +4 instead of subtracting +4 inside r = √(g² + f² − c).",
                    ),
                ),
                MicroDrill(
                  prompt = "A circle has diameter endpoints A(−1, 2) and B(5, 10). Write its equation and classify whether point T(4, 10) lies inside, on, or outside the circle.",
                  options = listOf(
                    "(x − 2)² + (y − 6)² = 25; T lies INSIDE",
                    "(x − 2)² + (y − 6)² = 25; T lies OUTSIDE",
                    "(x − 2)² + (y − 6)² = 100; T lies INSIDE",
                    "(x + 2)² + (y + 6)² = 25; T lies ON circle",
                  ),
                  correctIndex = 0,
                  hint = "Centre = Midpoint(A, B) = (2, 6); Diameter = √(6² + 8²) = 10 ⇒ Radius r = 5 (r² = 25). Test (4−2)² + (10−6)²!",
                  explanation =
                    "Centre = ((−1+5)/2, (2+10)/2) = (2, 6). Diameter |AB| = √(6² + 8²) = 10 ⇒ radius r = 5 (r² = 25). Circle: (x − 2)² + (y − 6)² = 25. At T(4, 10): (4 − 2)² + (10 − 6)² = 4 + 16 = 20 < 25, so T lies strictly INSIDE.",
                  optionExplanations =
                    listOf(
                      "Correct! C(2, 6), r = 5 ⇒ r² = 25; CT² = 2² + 4² = 20 < 25 ⇒ strictly INSIDE.",
                      "CT² = 20 < 25 means T sits closer than radius 5 to centre C, not outside.",
                      "r² = 100 wrongly uses the DIAMETER (10²) instead of the RADIUS (5² = 25)!",
                      "(x + 2)² + (y + 6)² flips the signs of centre (2, 6).",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Tangents, Normals, External Tangent Length & Line–Circle Intersections",
            explanation =
              "Straight lines interact with a circle in three classic ways — cutting at two points (secant), grazing at one point (tangent), or missing completely:\n\n" +
                "1. **Tangent & Normal at Boundary Point `P(x₁, y₁)`:**\n" +
                "   • **Normal:** Connects Centre `C(a, b)` straight through `P(x₁, y₁)` with slope `m_CP = (y₁ − b)/(x₁ − a)`.\n" +
                "   • **Tangent:** Strictly perpendicular to radius `CP` at `P` ⇒ **m_tan = −1 / m_CP**!\n" +
                "   • **Instant `T₁ = 0` Formula (for general circle `x² + y² + 2gx + 2fy + c = 0`):** Replace `x² → xx₁`, `y² → yy₁`, `2x → (x + x₁)`, `2y → (y + y₁)`:\n" +
                "     **xx₁ + yy₁ + g(x + x₁) + f(y + y₁) + c = 0**.\n" +
                "2. **Tangent Length `L` from External Point `Q(x₀, y₀)`:**\n" +
                "   Because `∠CPQ = 90°`, right ΔCPQ satisfies **L = √(CQ² − r²)** = **√(x₀² + y₀² + 2gx₀ + 2fy₀ + c)** (after normalizing `x² + y²` to 1!).\n" +
                "3. **Line–Circle Condition & Chord Length:** Substitute linear equation into circle ⇒ quadratic `Δ = B² − 4AD`: `Δ > 0` (2 secant cuts), `Δ = 0` (1 tangent point), `Δ < 0` (no hit). Equally, a line is tangent iff `perpendicular distance from Centre = r`!",
            keyFormula =
              "m_{\\text{tan}} = -\\frac{x_1-a}{y_1-b}   |   xx_1 + yy_1 + g(x+x_1) + f(y+y_1) + c = 0   |   L_{\\text{tan}} = \\sqrt{CQ^2 - r^2}",
            examTip =
              "When finding tangent length `L` from `Q(x₀, y₀)` to `x² + y² + 2gx + 2fy + c = 0`, you don't even need centre or radius — just plug `(x₀, y₀)` into the normalized left-hand side and take `√(...)`!",
            mechanismWhyHow =
              "By Circle Theorem 5, a radius drawn to the point of contact meets the tangent at 90°. Therefore any external point Q forms a right-angled triangle CPQ whose hypotenuse is segment CQ from centre to Q, making tangent length PQ = √(CQ² − r²) unconditionally.",
            examIntelligence =
              "WAEC Paper 2 awards 6–8 marks for deriving the tangent vs normal at boundary point `P(x₁, y₁)`; JAMB loves fast external tangent lengths (`5-12-13` style!) and finding parameter `c` making `y = mx + c` tangent to a circle.",
            recap = "Tangent ⊥ radius CP at P; Normal goes through C & P; External Tangent = √(CQ² − r²); Line tangent ⇔ d(C, line) = r.",
            animationKey = "coord_circle_tangent_intersections",
            keyDistinctions =
              listOf(
                "T₁ = 0 shortcut gives the TANGENT line directly — check you normalized 2x²+2y² to 1 first!",
                "Tangent runs through boundary point P(x₁, y₁) ONLY (never through Centre C!); Normal runs through BOTH C and P.",
                "External tangent length is √(CQ² − r²), NEVER √(CQ² + r²) — hypotenuse is CQ, NOT the tangent!",
              ),
            examTestAngles =
              listOf(
                "Finding tangent equation to x² + y² − 4x + 2y − 20 = 0 at boundary point P(5, 3).",
                "Computing exact length of tangent from Q(7, 4) to circle x² + y² − 2x + 4y − 4 = 0.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the equation of the TANGENT to the circle x² + y² − 4x + 2y − 20 = 0 at the boundary point P(5, 3).",
                  options = listOf("4x − 3y − 11 = 0", "3x + 4y − 27 = 0", "3x − 4y − 3 = 0", "3x + 4y − 2 = 0"),
                  correctIndex = 1,
                  hint = "Centre C = (2, −1), so radius slope m_CP = (3 − (−1))/(5 − 2) = 4/3. Tangent slope is −3/4 through P(5, 3)!",
                  explanation =
                    "Centre C = (2, −1). Gradient of radius CP is m_CP = (3 + 1)/(5 − 2) = 4/3 ⇒ tangent slope m_tan = −3/4. Passing through P(5, 3): y − 3 = (−3/4)(x − 5) ⇒ 4y − 12 = −3x + 15 ⇒ 3x + 4y − 27 = 0.",
                  optionExplanations =
                    listOf(
                      "4x − 3y − 11 = 0 is the NORMAL line connecting C(2, −1) to P(5, 3), not the tangent!",
                      "Correct! m_tan = −3/4 through P(5, 3) yields 3x + 4y − 27 = 0.",
                      "3x − 4y − 3 = 0 omits the minus sign on the tangent slope (using +3/4 instead of −3/4).",
                      "3x + 4y − 2 = 0 passes through Centre C(2, −1) instead of boundary point P(5, 3).",
                    ),
                ),
                MicroDrill(
                  prompt = "Calculate the exact length of the tangent drawn from external point Q(7, 4) to the circle x² + y² − 2x + 4y − 4 = 0.",
                  options = listOf("3", "3√7", "6√2", "9"),
                  correctIndex = 1,
                  hint = "Find Centre C(1, −2) and r² = 9, then apply L = √(CQ² − r²), or evaluate √(7² + 4² − 2(7) + 4(4) − 4)!",
                  explanation =
                    "Centre C = (1, −2) and r² = 1² + (−2)² − (−4) = 9 (r = 3). Distance CQ² = (7 − 1)² + (4 − (−2))² = 36 + 36 = 72. Tangent length L = √(72 − 9) = √63 = √(9 × 7) = 3√7.",
                  optionExplanations =
                    listOf(
                      "3 is the radius r of the circle itself, not the external tangent segment from Q.",
                      "Correct! L = √(CQ² − r²) = √(72 − 9) = √63 = 3√7.",
                      "6√2 (= √72) computes full centre-to-point distance CQ without subtracting r²!",
                      "9 adds CQ² + r² = 72 + 9 = 81 instead of subtracting r² from hypotenuse CQ².",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic12CoordGeomPractice.workedExamples,
      guidedPractice = MathTopic12CoordGeomPractice.guidedPractice,
      scenarios = MathTopic12CoordGeomPractice.scenarios,
      misconceptions = MathTopic12CoordGeomPractice.misconceptions,
      labType = PracticalLabType.COORDINATE_CALCULUS_LAB,
      labBrief =
        "Explore the 3-mode Coordinate Geometry Lab: drag endpoints to plot perpendicular bisectors, slide internal ratio divisions m:n, and trace circle tangents, normals & point-inside/outside tests.",
      masteryProject = MathTopic12CoordGeomPractice.masteryProject,
      cheatSheet = MathTopic12CoordGeomPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Desmos Coordinate Plane, Lines & Circle Explorer",
            provider = "Desmos",
            kind = "Interactive Graphing Tool",
            url = "https://www.desmos.com/calculator",
            description = "Plot perpendicular bisectors, general circle equations, and boundary tangent lines interactively.",
          ),
          VerifiedExternalResource(
            title = "GeoGebra Geometry & Analytic Coordinate Workbench",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Construct segments, internal ratio divisions, and tangent-radius perpendiculars visually.",
          ),
          VerifiedExternalResource(
            title = "Analytic Geometry, Slope, Distance & Circles",
            provider = "Khan Academy",
            kind = "Concept & Practice Guide",
            url = "https://www.khanacademy.org/math/geometry/hs-geo-analytic-geometry",
            description = "Complete walkthroughs on distance, ratio division, parallel/perpendicular lines, and expanded circles.",
          ),
        ),
      exercises = MathTopic12CoordGeomPractice.exercises,
    )
}
