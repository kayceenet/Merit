package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 08:
 * Parallel Lines, Triangles, Quadrilaterals, Polygons, Congruence & Similarity Scaling (Mathematics Module 03).
 * Mapped explicitly to JAMB UTME Sec. 3.1 & WAEC WASSCE Plane Geometry.
 */
object MathTopic08Polygons {

  val lesson: Lesson =
    Lesson(
      id = "math_08_polygons_parallels",
      moduleId = "math_mod_3",
      subjectId = "mathematics",
      title = "Parallel Lines, Triangles & Polygon Angles",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 3.1 • WAEC Euclidean Plane Geometry",
      prerequisites =
        listOf(
          "Solving single-variable linear equations cleanly from Topic 04",
          "Basic ratios, square roots, and cube powers for k, k², and k³ scaling",
        ),
      dependencySummary =
        "Directly unlocks Circle Theorems & Loci (Topic 09), 3D Frustum Similarity Mensuration (Topic 10), Bearings & Sine/Cosine Geometry (Topic 11), and Coordinate Line Parallel/Perpendicular Slopes (Topic 12).",
      learningOutcomes =
        listOf(
          "Identify Z-alternate, F-corresponding, and C-co-interior transversal angles and construct auxiliary parallel rays across bent 'elbow' vertices.",
          "Apply triangle 180° angle sum, Exterior Angle Theorem (Ext = Opp₁ + Opp₂), isosceles base symmetry, triangle inequality |a−b| < c < a+b, and the Midpoint Theorem.",
          "Compute convex polygon interior sums (n−2)×180° = (2n−4)×90°, exterior sum 360°, regular vertex ratios, diagonal counts n(n−3)/2, and tessellation eligibility.",
          "Contrast exact side, angle, and diagonal symmetry properties across Parallelogram, Rhombus, Rectangle, Square, Trapezium, and Kite.",
          "Distinguish valid triangle congruence criteria (SSS, SAS, ASA/AAS, RHS) from non-congruent tests (AAA similarity only, SSA ambiguous trap).",
          "Solve nested parallel-base similarity ΔADE ~ ΔABC using full-side ratio AD/(AD + DB) and transform linear (k), area (k²), and volume (k³) ratios.",
          "Write rigorous WAEC Paper 2 two-stage geometric angle proofs stating explicit bracketed geometric reasons.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 3.1 (Euclidean Geometry: Lines, Angles, Triangles, Polygons, Congruence & Similarity)",
          waecSection = "WAEC WASSCE General Mathematics Sec. C (Plane Geometry: Parallel Lines, Triangles, Quadrilaterals, Polygons & Intercept/Similarity Proofs)",
          jambObjectives =
            listOf(
              "Determine missing angles on intersecting lines, parallel transversals, triangles, and special quadrilaterals.",
              "Calculate regular and irregular polygon side counts, interior/exterior angle sums, and total diagonals.",
              "Apply triangle congruence, intercept proportions, and similarity length/area/volume scaling ratios.",
            ),
          waecObjectives =
            listOf(
              "Prove angle relationships cleanly in Paper 2 with explicit named reasons (alt. ∠s, corr. ∠s, co-int. ∠s, ext. ∠ of Δ).",
              "Construct auxiliary parallel lines through interior/reflex bend vertices to resolve multi-segment transversal puzzles.",
              "Verify geometric properties of parallelogram, rhombus, rectangle, square, kite, and trapezium including diagonal perpendicularity.",
              "Deduce areas of split trapeziums and volumes of similar solids via k, k², and k³ scaling.",
            ),
          overlapSummary =
            "Both boards emphasize Z/F/C transversal angles, exterior = 360°/n side-count shortcut, (n − 2) × 180° irregular sums, triangle exterior/isosceles rules, SSS/SAS/ASA/RHS congruence validity, and DE ∥ BC similarity area scaling.",
          jambSpecificFocus =
            "Rapid 360° / (180° − int) side counts, linear vertex ratios (Int = k · Ext), integer triangle-inequality bounds, tessellation checks (n = 3, 4, 6), and Area ↔ Volume (√ then cube) speed traps.",
          waecSpecificFocus =
            "Paper 2 formal geometric proofs naming explicit parallel reasons, auxiliary line constructions at elbow joints, and full-side similarity subtraction for trapezium Area(DBCE).",
          waecPracticalFocus =
            "Structural & Scaling Discipline: Always distinguish exterior angle (sum 360°) from interior angle ((n−2)180°), never use AD/DB for base DE/BC, and ALWAYS convert Area ratio k² back to linear k via √ BEFORE cubing to Volume k³!",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 3.1: Euclidean Geometry)",
              "WAEC WASSCE General Mathematics Syllabus (Section C: Plane Geometry)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Books 1–3)",
              "MAN (Mathematical Association of Nigeria) — Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Transversal (Z, F, C Angles)",
            definition = "Straight line intersecting two parallel lines, producing equal Alternate (Z), equal Corresponding (F), and supplementary Co-interior (C = 180°) pairs.",
            simpleMeaning = "Z-angles match inside bends, F-angles slide identically down the track, C-angles cuddle to make 180°!",
            examUsage = "For a bent zig-zag joint between parallel rails, draw an extra parallel ray straight through the bend!",
          ),
          VocabularyEntry(
            term = "Exterior Angle of Triangle/Polygon",
            definition = "Angle between any side and the straight extension of its adjacent side (always equal to 180° − adjacent interior angle).",
            simpleMeaning = "Continue one wall straight out — the outside turn angle plus inside corner always equals 180°.",
            examUsage = "In triangles, Exterior Angle = Sum of TWO OPPOSITE interior angles; across ANY convex polygon, all exterior turns sum to 360°!",
          ),
          VocabularyEntry(
            term = "Triangle Inequality (|a − b| < c < a + b)",
            definition = "Condition guaranteeing three positive side lengths close into a non-degenerate triangle with positive area.",
            simpleMeaning = "Any two sides added together MUST strictly beat the third side (equality just flattens onto a line!).",
            examUsage = "Used to count integer side lengths between (max − min) and (max + min).",
          ),
          VocabularyEntry(
            term = "Midpoint Theorem",
            definition = "Segment joining the midpoints of two sides of any triangle is strictly parallel to the third side and exactly half its length.",
            simpleMeaning = "Halfway down both legs makes a parallel bridge half as wide as the floor.",
            examUsage = "Connecting all 3 midpoints cuts any triangle into 4 identical smaller triangles each ¼ of original area!",
          ),
          VocabularyEntry(
            term = "Tessellation",
            definition = "Edge-to-edge tiling of a flat plane using congruent polygons with zero gaps or overlaps around every vertex (angles sum to 360°).",
            simpleMeaning = "Corners meeting at a dot must add to an exact 360° circle.",
            examUsage = "Among regular polygons, ONLY Triangle (60°), Square (90°), and Hexagon (120°) tessellate alone!",
          ),
          VocabularyEntry(
            term = "Congruent (≡) vs Similar (~)",
            definition = "Congruent shapes share identical size and shape (SSS, SAS, ASA/AAS, RHS); Similar shapes share identical angles with all sides multiplied by uniform scale k.",
            simpleMeaning = "Congruent = exact twins; Similar = perfect zoomed photo (same angles, scaled lengths).",
            examUsage = "Watch AAA (similarity only!) and SSA (invalid ambiguous congruence trap!).",
          ),
          VocabularyEntry(
            term = "Scale Factor Triad (k, k², k³)",
            definition = "Multiplying every 1D length of a figure by k automatically multiplies 2D area by k² and 3D volume/mass by k³.",
            simpleMeaning = "Length × k → Area × k² → Volume × k³.",
            examUsage = "Given Area ratio first? Take √ to find k BEFORE cubing k³ for Volume!",
          ),
          VocabularyEntry(
            term = "Diagonals Count n(n − 3)/2",
            definition = "Total non-edge segments linking non-adjacent vertices inside an n-sided polygon.",
            simpleMeaning = "Each of n corners connects to (n−3) non-neighbor corners; divide by 2 so A→B isn't double-counted as B→A.",
            examUsage = "Triangle has 0 diagonals; hexagon has 9; decagon has 35.",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Angle Fundamentals, Parallel Transversals (Z, F, C) & Auxiliary Elbow Lines",
            explanation =
              "Two lines are **complementary** if they sum to `90°`, **supplementary** if they sum to `180°` (straight line), sum to `360°` around any full point, and create equal **vertically opposite** corners where two straight lines cross (`×`).\n\n" +
                "When a single straight **transversal** slices across two parallel tracks (`AB ∥ CD` marked with matching chevron arrows):\n" +
                "• **Z-Angles (Alternate Interior/Exterior)**: Sit on opposite sides of the cutting line inside a `Z` or backward `Z` — **strictly EQUAL**.\n" +
                "• **F-Angles (Corresponding)**: Sit in matching corners underneath/above parallel rails — **strictly EQUAL**.\n" +
                "• **C-Angles (Co-interior / Allied)**: Sit tucked INSIDE the same `C` or `U` pocket between the rails — **SUPPLEMENTARY (sum = 180°)**!\n" +
                "• **Auxiliary Elbow Trick**: If a brace bends inside parallel rails at vertex `T`, draw a dashed line `TX ∥ AB ∥ CD` straight through `T` to split the bent joint into two clean Z or C pairs!",
            keyFormula = "\\text{Alt (Z)} = \\text{Equal} \\quad | \\quad \\text{Corr (F)} = \\text{Equal} \\quad | \\quad \\text{Co-int (C)} = 180^\\circ",
            mechanismWhyHow =
              "Why do F-angles stay identical and force C-angles to 180°? Translating the lower track along the straight transversal maps its angle directly onto the upper track (F equality); pairing that angle with its straight-line neighbor turns F into C, giving 180°!",
            examTip =
              "NEVER assume two lines are parallel just because they 'look parallel' in a diagram — check for arrow chevrons (>>) or explicit AB ∥ CD text first!",
            animationKey = "parallel_zfc_transversal",
            keyDistinctions =
              listOf(
                "Z (Alternate) and F (Corresponding) angles are EQUAL vs C (Co-interior) angles SUM TO 180° (equal only when transversal hits at 90°!).",
                "Bent/zig-zag transversals between parallel tracks NEVER obey single-step Z-rules — draw an auxiliary parallel ray through every bend vertex!",
                "Vertically opposite angles equal ONLY when both arms are continuous straight lines (never bent!).",
              ),
            examTestAngles =
              listOf(
                "Algebraic co-interior equations (ax + b)° + (cx + d)° = 180° between parallel girders",
                "Auxiliary-line elbow angle puzzles between horizontal/vertical parallel tracks",
                "Distinguishing alternate vs corresponding vs co-interior angle pairs on slanted polygons",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Two parallel rails are crossed by a diagonal brace forming co-interior angles (4x − 15)° and (2x + 45)°. Find x.",
                  options = listOf("25°", "30°", "20°", "35°"),
                  correctIndex = 0,
                  hint = "Co-interior C-angles between parallel rails ALWAYS add up to 180°!",
                  explanation = "(4x − 15) + (2x + 45) = 180 ⇒ 6x + 30 = 180 ⇒ 6x = 150 ⇒ x = 25°.",
                  optionExplanations =
                    listOf(
                      "Correct! At x = 25°, angles are 85° and 95°, adding cleanly to 85° + 95° = 180°!",
                      "Incorrect — solves 6x = 180 forgetting to subtract +30 from 180!",
                      "Incorrect — sets the two angles equal (4x − 15 = 2x + 45) instead of supplementary (= 180°)!",
                      "Incorrect — mis-subtracts 150 ÷ 6 carelessly.",
                    ),
                ),
                MicroDrill(
                  prompt = "Parallel walls AB ∥ CD run vertically. An interior joint V bends right between them making top angle ∠BAV = 35° and bottom angle ∠DCV = 48° (both opening toward the same side as B and D). Find ∠AVC.",
                  options = listOf("83°", "97°", "13°", "277°"),
                  correctIndex = 0,
                  hint = "Draw vertical auxiliary rail VX ∥ AB ∥ CD through bend vertex V and add the two Z-alternate angles!",
                  explanation = "∠AVX = 35° (alt. ∠s) and ∠CVX = 48° (alt. ∠s) ⇒ ∠AVC = 35° + 48° = 83°.",
                  optionExplanations =
                    listOf(
                      "Correct! Splitting ∠AVC with auxiliary vertical line VX gives 35° + 48° = 83°!",
                      "Incorrect — subtracts 83° from 180° unnecessarily (uses supplementary instead of dual Z-alternate).",
                      "Incorrect — takes the difference 48° − 35° = 13° instead of adding both Z-angles!",
                      "Incorrect — gives the reflex outside angle 360° − 83° = 277°.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Triangles: Exterior Angle Theorem, Isosceles Symmetry, Inequality & Midpoint Theorem",
            explanation =
              "Interior angles of ANY Euclidean triangle sum to `180°`. Extending one side produces an **Exterior Angle** equal strictly to the **SUM of the TWO opposite interior angles** (`∠ext = ∠A + ∠B`) — faster than computing the third angle via `180°` first!\n\n" +
                "• **Isosceles Symmetry**: Equal sides (`AB = AC`) sit strictly opposite equal base angles (`∠C = ∠B`). Always check whether the given angle is a **BASE** angle or the **VERTEX** angle (`180° − 2b`).\n" +
                "• **Triangle Inequality**: Any side `c` of a real triangle MUST sit strictly between the difference and sum of the other two: `|a − b| < c < a + b`.\n" +
                "• **Midpoint Theorem**: Joining midpoints `M` and `N` of sides `AB` and `AC` creates `MN ∥ BC` with `MN = ½ BC`, splitting off a top triangle of perimeter `½ Perimeter(ABC)` and **Area `¼ Area(ABC)`**!",
            keyFormula = "\\angle_{\\text{ext}} = \\angle_1 + \\angle_2 \\quad | \\quad |a - b| < c < a + b \\quad | \\quad MN = \\tfrac{1}{2}BC",
            mechanismWhyHow =
              "Why does Exterior Angle equal Opp₁ + Opp₂? Both (Third Interior + Ext) AND (Third Interior + Opp₁ + Opp₂) equal 180°; subtracting the shared Third Interior leaves Ext = Opp₁ + Opp₂ identically!",
            examTip =
              "When WAEC says 'one angle of an isosceles triangle is 50°' without naming whether it is base or vertex, TWO cases exist (50°, 50°, 80° OR 50°, 65°, 65°) — check the diagram ticks!",
            animationKey = "triangle_ext_inequality",
            keyDistinctions =
              listOf(
                "Strict triangle inequality |a − b| < c < a + b EXCLUDES endpoints (3, 4, 7 has zero area and is NOT a triangle!).",
                "Midpoint triangle MNP (joining all 3 side midpoints) has ½ perimeter yet ¼ AREA of the full triangle (k² = (½)² = ¼)!",
                "Equilateral triangles force all 3 angles = 60° whereas right-angled isosceles triangles fix angles at 45°–45°–90°.",
              ),
            examTestAngles =
              listOf(
                "Algebraic exterior-angle equations linking x inside and outside triangles",
                "Counting possible integer third sides using |a − b| < c < a + b",
                "Finding Midpoint-theorem lengths and ¼ area partitions inside ΔABC",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Two rods of lengths 5 cm and 9 cm are hinged together. How many distinct INTEGER third rod lengths can close them into a valid triangle?",
                  options = listOf("9", "10", "8", "11"),
                  correctIndex = 0,
                  hint = "Apply 9 − 5 < c < 9 + 5 strictly, then count integers from 5 up to 13 inclusive!",
                  explanation = "4 < c < 14 permits integers c ∈ {5, 6, 7, 8, 9, 10, 11, 12, 13}: 13 − 5 + 1 = 9 valid lengths!",
                  optionExplanations =
                    listOf(
                      "Correct! Strict bounds 4 < c < 14 give 9 integers (5 through 13)!",
                      "Incorrect — computes 14 − 4 = 10 forgetting to exclude BOTH boundary endpoints 4 and 14!",
                      "Incorrect — miscounts integers between 5 and 13 without adding 1.",
                      "Incorrect — includes both degenerate boundaries 4 and 14 (4..14 gives 11).",
                    ),
                ),
                MicroDrill(
                  prompt = "Points M and N are the midpoints of sides PQ and PR of triangle PQR (area = 48 cm²). What is the area of the upper triangle PMN?",
                  options = listOf("12 cm²", "24 cm²", "16 cm²", "6 cm²"),
                  correctIndex = 0,
                  hint = "By the Midpoint Theorem, ΔPMN ~ ΔPQR with linear scale factor ½ — square ½ to find area ratio!",
                  explanation = "Linear ratio = ½ ⇒ Area ratio = (½)² = ¼ ⇒ Area(ΔPMN) = 48 × ¼ = 12 cm².",
                  optionExplanations =
                    listOf(
                      "Correct! Half base AND half height scale area by (½)² = ¼ ⇒ 48 ÷ 4 = 12 cm²!",
                      "Incorrect — multiplies 48 by linear ratio ½ instead of area ratio ¼!",
                      "Incorrect — divides 48 by 3 (triangle vertex count) instead of 4.",
                      "Incorrect — divides 48 by 8.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Polygons: Interior Sum (n − 2)×180°, Constant Exterior 360°, Ratios & Diagonals",
            explanation =
              "Drawing diagonals from ONE corner of an `n`-sided polygon splits it into **`(n − 2)` triangles**, giving:\n" +
                "• **Interior Sum**: `(n − 2) × 180° = (2n − 4) × 90°` (watch WAEC wording asking for `'number of right angles' = 2n − 4`!).\n" +
                "• **Constant Exterior Sum**: Walking around the perimeter of ANY convex polygon (regular OR irregular!) completes ONE full turn = **`360°`**!\n" +
                "• **Regular Polygon Rapid Rules**: All `n` exterior angles equal `360° / n`; each interior equals `180° − 360° / n`.\n" +
                "• **Diagonals & Tessellation**: Total diagonals = `n(n − 3)/2`. A regular polygon tiles flat (tessellates) ONLY when `360°` divides evenly by one interior angle (`n = 3, 4, 6`).",
            keyFormula = "S_{\\text{int}} = (n - 2)\\cdot 180^\\circ \\quad | \\quad S_{\\text{ext}} = 360^\\circ \\quad | \\quad D = \\frac{n(n - 3)}{2}",
            mechanismWhyHow =
              "Why do ALL convex exterior angles sum to 360° even when sides and angles are completely uneven? Turning at each corner sums the exact net heading change required to return your walking compass smoothly to its starting direction—one 360° revolution!",
            examTip =
              "Whenever a regular polygon problem gives an Interior : Exterior ratio (say 7 : 2), NEVER touch (n − 2)180°! Set 7k + 2k = 180° ⇒ k = 20° ⇒ Ext = 40° ⇒ n = 360°/40° = 9 in 4 seconds!",
            animationKey = "polygon_triangulation_ext",
            keyDistinctions =
              listOf(
                "Irregular polygons CAN still use Interior Sum (n−2)180° and Exterior Sum 360°, yet CANNOT divide sums by n (angles are unequal!).",
                "Right-angles count in interior sum is (2n − 4), NOT (n − 2) (each 180° holds TWO 90° right angles!).",
                "Number of diagonals n(n − 3)/2 uses (n − 3) because a vertex cannot draw diagonals to itself or its two neighbors.",
              ),
            examTestAngles =
              listOf(
                "Finding sides n from Interior : Exterior angle ratio or degree difference",
                "Solving irregular algebraic interior/exterior sums for unknown x",
                "Evaluating right-angle multiples (2n − 4) or inverse diagonal count n(n − 3)/2",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Each interior angle of a regular polygon exceeds its exterior angle by 108°. How many sides does the polygon have?",
                  options = listOf("10", "8", "12", "5"),
                  correctIndex = 0,
                  hint = "Let exterior = e ⇒ interior = e + 108°; use Int + Ext = 180° to find e, then n = 360°/e!",
                  explanation = "(e + 108°) + e = 180° ⇒ 2e = 72° ⇒ e = 36° ⇒ n = 360° / 36° = 10 sides (decagon).",
                  optionExplanations =
                    listOf(
                      "Correct! Exterior = 36° and Interior = 144° (difference 108°), giving n = 360° / 36° = 10!",
                      "Incorrect — yields exterior 45° and interior 135° (difference 90°, not 108°).",
                      "Incorrect — yields exterior 30° and interior 150° (difference 120°).",
                      "Incorrect — takes n = 5 (pentagon has interior 108° itself, NOT difference 108°!).",
                    ),
                ),
                MicroDrill(
                  prompt = "Express the sum of the interior angles of a heptagon (7 sides) as a number of RIGHT ANGLES (90°).",
                  options = listOf("10 right angles", "5 right angles", "14 right angles", "9 right angles"),
                  correctIndex = 0,
                  hint = "Use (2n − 4) right angles since each straight 180° angle holds TWO 90° angles!",
                  explanation = "(n − 2) × 180° = (7 − 2) × 2 right angles = 5 × 2 = 10 right angles (= 900°).",
                  optionExplanations =
                    listOf(
                      "Correct! 5 × 180° = 900° = 10 × 90° = 10 right angles!",
                      "Incorrect — counts straight 180° angles (n − 2 = 5) instead of 90° right angles (2n − 4 = 10)!",
                      "Incorrect — computes 2n = 14 without subtracting 4.",
                      "Incorrect — confuses heptagon (7) with nonagon/sum 900.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Special Quadrilaterals: Side, Angle & Diagonal Symmetry Hierarchy",
            explanation =
              "Every quadrilateral has interior sum `360°`, yet JAMB & WAEC test precise **diagonal distinctions** separating the six standard shapes:\n" +
                "• **Parallelogram**: Opposite sides `∥` and equal; opposite angles equal; diagonals **bisect each other** (NOT equal, NOT `90°`, do NOT bisect corners).\n" +
                "• **Rectangle**: Parallelogram with `90°` corners ⇒ diagonals are **EQUAL** and bisect each other (still NOT `90°`!).\n" +
                "• **Rhombus**: Parallelogram with 4 **EQUAL** sides ⇒ diagonals intersect at **`90°`**, bisect each other, AND **bisect all corner angles**!\n" +
                "• **Square**: Inherits EVERY property (equal sides + `90°` corners + equal diagonals bisecting at `90°` and bisecting corners at `45°`).\n" +
                "• **Kite**: Two pairs of adjacent equal sides ⇒ diagonals cross at **`90°`**, yet ONLY the symmetry axis bisects the cross-diagonal and symmetric end angles.\n" +
                "• **Trapezium**: Exactly ONE pair of parallel sides (`AB ∥ DC`) ⇒ co-interior angles along EACH non-parallel leg sum to `180°`!",
            keyFormula = "\\text{Co-int along Trapezium Leg} = 180^\\circ \\quad | \\quad \\text{Rhombus Area} = \\tfrac{1}{2} d_1 d_2",
            mechanismWhyHow =
              "Why do Rhombus diagonals always cross at 90° while Rectangle diagonals don't? In a rhombus, equal adjacent sides place every diagonal vertex equidistant from both endpoints of the other diagonal—forcing it onto the perpendicular bisector!",
            examTip =
              "Memorize the 3-question Diagonal Matrix: (1) Equal diagonals? Rectangle, Square. (2) Cross at 90°? Rhombus, Square, Kite. (3) Bisect corner angles? Rhombus, Square!",
            animationKey = "quadrilateral_diagonals",
            keyDistinctions =
              listOf(
                "Rhombus vs Kite: BOTH have 90° crossing diagonals, yet Rhombus diagonals bisect EACH OTHER while Kite has ONE diagonal bisected!",
                "Parallelogram vs Trapezium: Parallelogram locks BOTH opposite pairs parallel; Trapezium locks ONLY ONE pair parallel (so opposite angles are NOT necessarily equal!).",
                "Given rhombus diagonals d₁ and d₂, half-diagonals form 4 congruent right triangles giving side s = √((d₁/2)² + (d₂/2)²).",
              ),
            examTestAngles =
              listOf(
                "True/False elimination on diagonal perpendicularity, equality, and corner bisection",
                "Calculating rhombus perimeter or corner angles from intersecting diagonals",
                "Solving co-interior angle pairs along legs of a non-isosceles trapezium",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "The diagonals of a rhombus measure 12 cm and 16 cm. What is the perimeter of the rhombus?",
                  options = listOf("40 cm", "20 cm", "56 cm", "80 cm"),
                  correctIndex = 0,
                  hint = "Rhombus diagonals bisect each other at 90°! Take halves (6 cm and 8 cm) and apply Pythagoras for one side!",
                  explanation = "Half-diagonals = 6 cm and 8 cm ⇒ side s = √(6² + 8²) = √100 = 10 cm ⇒ Perimeter = 4 × 10 = 40 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Each 6–8–10 right quadrant triangle gives side 10 cm, so 4 equal sides give 40 cm!",
                      "Incorrect — computes side √(12² + 16²) = 20 cm using FULL diagonals instead of half-diagonals (or forgets ×4)!",
                      "Incorrect — adds 2(12 + 16) = 56 cm treating diagonals as outer sides.",
                      "Incorrect — multiplies 20 cm full-hypotenuse × 4 = 80 cm.",
                    ),
                ),
                MicroDrill(
                  prompt = "In trapezium PQRS where PQ ∥ SR, ∠QPS = 104° and ∠PQR = 70°. Compute ∠PSR + ∠QRS.",
                  options = listOf("186°", "174°", "104°", "140°"),
                  correctIndex = 0,
                  hint = "Use C-co-interior pairs along EACH non-parallel leg independently: ∠P + ∠S = 180° and ∠Q + ∠R = 180°!",
                  explanation = "∠PSR = 180° − 104° = 76°, and ∠QRS = 180° − 70° = 110° ⇒ 76° + 110° = 186° (also 360° − 174° = 186°).",
                  optionExplanations =
                    listOf(
                      "Correct! Co-interior leg pairs yield 76° + 110° = 186° (matching quadrilateral sum 174° + 186° = 360°)!",
                      "Incorrect — reports ∠QPS + ∠PQR = 104° + 70° = 174° instead of ∠PSR + ∠QRS.",
                      "Incorrect — assumes opposite angles in a general trapezium are equal.",
                      "Incorrect — doubles 70° falsely.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Triangle Congruence Rules (SSS, SAS, ASA, RHS) vs Invalid SSA & AAA Traps",
            explanation =
              "Two triangles are **congruent** (`ΔABC ≡ ΔXYZ`) when rigid motion overlays one onto the other identically, preserving **strict letter correspondence** (`A↔X, B↔Y, C↔Z`). Only **4 valid tests** lock shape and size uniquely:\n" +
                "1) **SSS**: All 3 pairs of sides match.\n" +
                "2) **SAS**: Two sides AND the **strictly included angle** between them match.\n" +
                "3) **ASA / AAS**: Any two angles AND one corresponding side match (since two angles determine the third via `180°`!).\n" +
                "4) **RHS**: Right angle (`90°`), **Hypotenuse** (opposite `90°`), and one other side match.\n\n" +
                "• **Two Famous Traps**: **AAA** guarantees **Similarity ONLY** (same shape, any zoom factor!). **SSA** (angle NOT between the two equal sides) is **INVALID** because the far side can swing across to hit the base at two distinct points!",
            keyFormula = "\\text{Valid Congruence: } SSS,\\; SAS\\;(\\text{incl.}),\\; ASA/AAS,\\; RHS \\quad | \\quad \\text{Invalid: } AAA,\\; SSA",
            mechanismWhyHow =
              "Why does RHS work when general SSA fails? At 90°, Pythagoras c² = a² + b² uniquely locks the missing third leg b = √(c² − a²) to a single positive length, eliminating the ambiguous swing point!",
            examTip =
              "Before claiming RHS, verify BOTH triangles explicitly have a 90° angle AND that the equal long side actually sits OPPOSITE 90° (hypotenuse) rather than adjacent!",
            animationKey = "triangle_congruence_tests",
            keyDistinctions =
              listOf(
                "SAS requires the angle strictly AT the junction vertex of the two equal sides vs SSA places it outside (ambiguous!).",
                "AAS IS valid congruence (because 180° − ∠A − ∠B pins down the third angle into ASA), whereas AAA fails congruence.",
                "In congruence notation ΔABC ≡ ΔDFE, vertex order dictates matching edges: AB = DF, BC = FE, ∠B = ∠F!",
              ),
            examTestAngles =
              listOf(
                "Identifying the missing piece needed to turn a partial match into SAS or RHS",
                "Spotting why an SSA or AAA diagram cannot guarantee congruence",
                "Reading matching lengths/angles directly from letter order ΔPQR ≡ ΔMKL",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Given ΔABC ≡ ΔRPQ with AB = 7 cm, ∠A = 40°, and ∠C = 65°, find length RP and angle ∠Q.",
                  options = listOf(
                    "RP = 7 cm and ∠Q = 65°",
                    "RP = 7 cm and ∠Q = 75°",
                    "PQ = 7 cm and ∠Q = 40°",
                    "RP = 7 cm and ∠Q = 40°",
                  ),
                  correctIndex = 0,
                  hint = "Match exact letter slots from ΔABC ≡ ΔRPQ: A ↔ R, B ↔ P, and C ↔ Q!",
                  explanation = "Positions (1,2) match AB ↔ RP = 7 cm, and position (3) matches ∠C ↔ ∠Q = 65°!",
                  optionExplanations =
                    listOf(
                      "Correct! Letter order A→R, B→P, C→Q gives RP = AB = 7 cm and ∠Q = ∠C = 65°!",
                      "Incorrect — computes missing ∠B = 75° (which matches ∠P, not ∠Q!).",
                      "Incorrect — misaligns AB with PQ instead of first-two letters RP.",
                      "Incorrect — matches ∠Q with ∠A instead of third vertex ∠C.",
                    ),
                ),
                MicroDrill(
                  prompt = "In triangles ABC and DEF, AB = DE, BC = EF, and ∠B = 90° = ∠E. Which congruence condition directly proves ΔABC ≡ ΔDEF?",
                  options = listOf("SAS (or RHS not needed since legs match)", "AAA", "SSA", "Intercept Theorem"),
                  correctIndex = 0,
                  hint = "Sides AB and BC MEET at vertex B where the equal 90° angle sits!",
                  explanation = "Because ∠B = 90° is strictly included between legs AB and BC, SAS proves congruence directly (RHS needs the hypotenuse AC = DF!).",
                  optionExplanations =
                    listOf(
                      "Correct! Equal legs flanking the included 90° vertex satisfy SAS immediately!",
                      "Incorrect — only one angle pair (90°) is given, not three.",
                      "Incorrect — ∠B sits BETWEEN AB and BC, so it is SAS, not SSA.",
                      "Incorrect — Intercept Theorem governs parallel proportional segments, not triangle congruence.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Similarity, Nested Parallel Cuts (DE ∥ BC) & 1D–2D–3D Scaling (k, k², k³)",
            explanation =
              "Triangles are **similar** (`ΔADE ~ ΔABC`) if all 3 pairs of angles match (`AAA` — only 2 angles needed!). Whenever `DE ∥ BC` cuts sides `AB` and `AC` inside `ΔABC`, F-corresponding angles make `ΔADE ~ ΔABC`, yielding TWO distinct equations:\n" +
                "• **Side-Segment Ratio (Intercept Theorem)**: `AD / DB = AE / EC` (valid ONLY along the two side rails!).\n" +
                "• **Full-Triangle Similarity (Mandatory for Base `DE` & Area!)**: `DE / BC = AD / AB = AD / (AD + DB)`!\n\n" +
                "• **Dimensional Scaling Triad**: Whenever linear scale is `k = L₂ / L₁`:\n" +
                "  **Length Ratio `= k`**   ⇒   **Area Ratio `= k²`**   ⇒   **Volume / Mass Ratio (uniform density) `= k³`**!\n" +
                "• **Non-Similar Equal-Height Exception**: Two adjacent triangles sharing one apex height inside a larger triangle scale area linearly with **base ratio `b₁ : b₂`** (NOT `k²`)!",
            keyFormula = "\\frac{DE}{BC} = \\frac{AD}{AD + DB} \\quad | \\quad L \\propto k,\\; A \\propto k^2,\\; V \\propto k^3",
            mechanismWhyHow =
              "Why do side segments follow AD/DB = AE/EC yet bases DE/BC require full AD/(AD+DB)? Cross-multiplying AD/(AD+DB) = AE/(AE+EC) cancels the identical top product AD·AE and reveals AD/DB = AE/EC—whereas base DE belongs to the whole triangle ΔADE whose side from apex A ends at D, not B!",
            examTip =
              "Given an Area ratio first (e.g., 4 : 9), ALWAYS drop down through √ to linear k (2 : 3) BEFORE jumping up to Volume k³ (8 : 27)!",
            animationKey = "similarity_k_k2_k3",
            keyDistinctions =
              listOf(
                "Parallel base DE/BC uses AD/(AD + DB) vs side-leg segments use AD/DB (Intercept Theorem).",
                "Area(lower trapezium DBCE) = Area(whole ΔABC) − Area(top ΔADE); trapezium is NOT similar to ΔADE!",
                "Shared-vertex triangles with different bases on one line scale area as b₁ : b₂ (1D height unchanged!), NOT b₁² : b₂²!",
              ),
            examTestAngles =
              listOf(
                "Nested parallel-base DE ∥ BC length and trapezium subtraction area questions",
                "Bridging 2D Area ↔ 1D Length ↔ 3D Volume/Mass scale ratios (e.g., bottles, cones, statues)",
                "Architectural map scale conversion from cm² to ground m² or hectares (k² factor!)",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In ΔPQR, line ST ∥ QR cuts PQ at S and PR at T with PS = 3 cm, SQ = 6 cm, and QR = 18 cm. Find the length of ST.",
                  options = listOf("6 cm", "9 cm", "12 cm", "4.5 cm"),
                  correctIndex = 0,
                  hint = "Full side PQ = PS + SQ = 3 + 6 = 9 cm! Use ST / QR = PS / PQ.",
                  explanation = "ΔPST ~ ΔPQR ⇒ ST / 18 = 3 / (3 + 6) = 3 / 9 = 1/3 ⇒ ST = 18 / 3 = 6 cm!",
                  optionExplanations =
                    listOf(
                      "Correct! Using full side PQ = 9 cm gives k = 3/9 = 1/3 ⇒ ST = 18 × 1/3 = 6 cm!",
                      "Incorrect — divides using segment ratio PS/SQ = 3/6 = 1/2 (18/2 = 9 cm — classic WAEC trap!).",
                      "Incorrect — takes complementary leg ratio 6/9 instead of 3/9.",
                      "Incorrect — divides twice.",
                    ),
                ),
                MicroDrill(
                  prompt = "An estate blueprint uses linear scale 1 : 500. A rectangular garden covers 12 cm² on the blueprint. What is its actual ground area in m²?",
                  options = listOf("300 m²", "60 m²", "3,000 m²", "6 m²"),
                  correctIndex = 0,
                  hint = "1 cm represents 500 cm = 5 m linearly, so 1 cm² on the map represents 5² = 25 m² on the ground!",
                  explanation = "Linear scale 1 cm → 5 m ⇒ Area scale 1 cm² → 5² = 25 m² ⇒ Ground area = 12 × 25 = 300 m².",
                  optionExplanations =
                    listOf(
                      "Correct! Squaring 5 m per cm gives 25 m²/cm² ⇒ 12 × 25 = 300 m²!",
                      "Incorrect — multiplies linearly by 5 m (12 × 5 = 60 m²) instead of squaring k² = 25!",
                      "Incorrect — misplaces decimal factor by ×10.",
                      "Incorrect — divides 12 by 2 or confuses cm-to-m conversions.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "WAEC Paper 2 Formal Angle Proofs, Auxiliary Constructions & Composite Polygons",
            explanation =
              "In WAEC WASSCE Paper 2 Theory Section B, numerical answers WITHOUT valid bracketed geometric reasons lose crucial Method (`M1`) marks! Follow the strict **3-Step Formal Proof Discipline**:\n" +
                "1) **State Auxiliary Constructions Explicitly**: e.g., `'Produce line PQ to R'` or `'Draw VX ∥ AB'`.\n" +
                "2) **One Angle Step Per Line With Named Reason**: Write exact standard abbreviations: `(alt. ∠s, AB ∥ CD)`, `(corr. ∠s, DE ∥ BC)`, `(co-int. ∠s add to 180°, PS ∥ QR)`, `(ext. ∠ of ΔABC)`, `(base ∠s of isos. Δ)`, `(opp. ∠s of parallelogram)`.\n" +
                "3) **Composite Multi-Shape Chains**: Most hard WAEC diagrams weld a regular polygon edge to an isosceles triangle or embed a rhombus inside parallel lines — solve the regular polygon vertex FIRST, transfer into the triangle via `180°` straight-line or `360°` point sums, then finish with base-angle equality!",
            keyFormula = "\\text{Statement } \\angle = \\dots \\quad (\\text{Named Geometric Reason, Parallel Condition})",
            mechanismWhyHow =
              "Why does WAEC insist on naming reasons like (alt. ∠s, AB ∥ CD)? Because an equal number could come from a false visual coincidence—linking your equation explicitly to parallel arrows or equal-side ticks proves deductive logic!",
            examTip =
              "Whenever a regular polygon shares an outer edge with a triangle or another polygon, remember BOTH polygons share the exact same edge length — automatically creating an ISOSCELES triangle!",
            animationKey = "waec_formal_proof_chain",
            keyDistinctions =
              listOf(
                "Writing simply 'parallel lines' earns 0 reason marks vs naming exact relation 'alt. ∠s, AB ∥ CD' or 'co-int. ∠s, AB ∥ CD' earns full M1!",
                "Sharing a side between a square (90°) and regular hexagon (120°) around a vertex leaves 360° − 90° − 120° = 150° inside an automatically isosceles wedge (equal sides!) with base angles 15° each!",
                "Always cross-check final composite angles around a point (360°) or triangle (180°) to catch arithmetic slips instantly.",
              ),
            examTestAngles =
              listOf(
                "Stepwise composite polygon + shared-side isosceles triangle vertex puzzles",
                "Matching valid geometric theorem reasons across WAEC Paper 2 proof blanks",
                "Multi-parallel / triangle interior x-solving requiring straight-line + exterior chains",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A square (90° corner) and a regular hexagon (120° corner) sit edge-to-edge on flat ground, sharing one vertical side and forming an open V-notch above that shared side. Joining their outer top tips closes a triangle in the notch. Find the size of each BASE angle of that notch triangle.",
                  options = listOf("15°", "30°", "75°", "21°"),
                  correctIndex = 0,
                  hint = "Notice all edges of BOTH regular polygons are equal, making the notch triangle ISOSCELES! First find the notch vertex angle = 360° − (90° + 120°).",
                  explanation = "Vertex angle at shared point = 360° − 90° − 120° = 150°; equal polygon edges make notch isosceles ⇒ each base angle = (180° − 150°)/2 = 15°!",
                  optionExplanations =
                    listOf(
                      "Correct! Notch angle = 150° between equal sides leaves (180° − 150°)/2 = 15° per base angle!",
                      "Incorrect — computes remaining angle inside a 180° half-turn or forgets to divide 30° by 2!",
                      "Incorrect — divides 150° by 2 as if notch vertex were base.",
                      "Incorrect — confuses hexagon angle (120°) with pentagon (108°).",
                    ),
                ),
                MicroDrill(
                  prompt = "In a WAEC Paper 2 proof where ray AB ∥ ray CD and line segment BC cuts both forming ∠ABC = 62° and ∠BCD = 62°, which explicit reason justifies ∠BCD = ∠ABC?",
                  options = listOf(
                    "Alternate angles (alt. ∠s, AB ∥ CD)",
                    "Co-interior angles (co-int. ∠s, AB ∥ CD)",
                    "Vertically opposite angles (vert. opp. ∠s)",
                    "Angle in the same segment",
                  ),
                  correctIndex = 0,
                  hint = "Trace A → B → C → D with your finger: those three segments form a clear 'Z' corner!",
                  explanation = "Segment BC connects points B and C diagonally across parallel tracks AB and CD, placing ∠ABC and ∠BCD on opposite sides of transversal BC inside a Z — Alternate angles!",
                  optionExplanations =
                    listOf(
                      "Correct! Tracing A–B–C–D forms a classic Z-pattern between AB ∥ CD, so alt. ∠s are equal!",
                      "Incorrect — co-interior C-angles sit on the SAME side of BC and sum to 180° rather than being equal.",
                      "Incorrect — vertically opposite angles occur where two straight lines cross at ONE single vertex, not at distinct B and C.",
                      "Incorrect — 'same segment' is a Circle Theorem reason, not a parallel-line transversal reason.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic08PolygonsPractice.workedExamples,
      guidedPractice = MathTopic08PolygonsPractice.guidedPractice,
      scenarios = MathTopic08PolygonsPractice.scenarios,
      misconceptions = MathTopic08PolygonsPractice.misconceptions,
      labType = PracticalLabType.POLYGON_CIRCLE_THEOREM_LAB,
      labBrief =
        "Explore Parallel Z/F/C transversal geometry, visually dissect regular n-gons into (n − 2) triangles with exterior angles (360°/n), and inspect nested DE ∥ BC similarity with k, k², and k³ scaling.",
      masteryProject = MathTopic08PolygonsPractice.masteryProject,
      cheatSheet = MathTopic08PolygonsPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "GeoGebra Geometry & Polygon Transversal Workbench",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Manipulate parallel transversals, polygon vertex angles, and similar triangles interactively.",
          ),
          VerifiedExternalResource(
            title = "Desmos Geometry Constructions",
            provider = "Desmos",
            kind = "Interactive Geometry Tool",
            url = "https://www.desmos.com/geometry",
            description = "Construct parallel lines, triangle angle sums, congruence tests, and regular polygon tilings.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy High School Geometry",
            provider = "Khan Academy",
            kind = "Guided Video & Practice",
            url = "https://www.khanacademy.org/math/geometry",
            description = "Step-by-step explanations and visual exercises for parallel lines, congruence, and similarity.",
          ),
        ),
      exercises = MathTopic08PolygonsPractice.exercises,
    )
}
