package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 05:
 * Quadratics, Sum/Product of Roots & Polynomial Theorems (Mathematics Module 02).
 * Mapped explicitly to JAMB UTME Sec. 2.1 & WAEC WASSCE General Mathematics Sec. B.
 */
object MathTopic05Quadratics {

  val lesson: Lesson =
    Lesson(
      id = "math_05_quadratics_polynomials",
      moduleId = "math_mod_2",
      subjectId = "mathematics",
      title = "Quadratics, Sum/Product of Roots & Polynomial Theorems",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 2.1 • WAEC Sec. B Quadratics, Roots Symmetry & Polynomials",
      prerequisites =
        listOf(
          "Factorization of simple trinomials, square roots, and linear equation balancing",
          "Cartesian graph plotting and simultaneous substitutions from Topic 04",
        ),
      dependencySummary =
        "Underpins AP/GP root relations, Coordinate Geometry tangent/circle intersections, Calculus stationary point turning analysis (dy/dx = 0), and Physics projectile time-of-flight solutions.",
      learningOutcomes =
        listOf(
          "Solve any quadratic cleanly via ac-factoring, Completing the Square a(x − h)² + k, and the Quadratic Formula.",
          "Extract vertex coordinates (h, k), axis of symmetry x = −b/2a, and maximum/minimum extreme values immediately.",
          "Apply discriminant Δ = b² − 4ac to classify real, equal/tangent, and non-real roots plus curve–line tangency.",
          "Compute symmetric root powers (α² + β², 1/α + 1/β, α³ + β³) using Vieta shortcuts α + β = −b/a and αβ = c/a.",
          "Construct brand-new quadratic equations with transformed roots (2α, 1/α, α + 2) cleanly without solving radicals.",
          "Evaluate remainders via Remainder Theorem P(q/p), determine unknown factors, factorize cubics, and solve graphical/mixed curve–line systems.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 2.1 (Polynomials: Factor/Remainder Theorems, Quadratics, Symmetric Roots & Graph Intersection)",
          waecSection = "WAEC WASSCE General Mathematics Sec. B (Quadratic Equations, Completing the Square, Discriminant, Roots Symmetry & Polynomials)",
          jambObjectives =
            listOf(
              "Find remainders and unknown coefficients using Remainder and Factor Theorems including linear divisors (px − q).",
              "Factorize polynomials of degree ≤ 3 cleanly and solve quadratic & mixed linear–quadratic systems.",
              "Apply discriminant b² − 4ac to equal-root and tangent problems, and compute symmetric root expressions (α² + β², α³ + β³).",
              "Form new quadratic equations from transformed roots and locate parabola vertices / extreme values.",
            ),
          waecObjectives =
            listOf(
              "Express ax² + bx + c cleanly in completed-square form a(x − h)² + k to extract axis of symmetry and extreme value.",
              "Plot parabola graphs accurately over given domains, estimate roots, and superimpose straight lines y = mx + c to solve modified quadratics.",
              "Apply α + β = −b/a and αβ = c/a rigorously in Paper 2 theory proofs without computing explicit decimal roots.",
              "Solve two-unknown simultaneous factor/remainder polynomial conditions cleanly.",
            ),
          overlapSummary =
            "Both boards emphasize Δ = b² − 4ac tangent/equal-root parameters, Vieta root identities (α² + β², 1/α + 1/β, new-equation construction), non-monic Remainder Theorem P(q/p), completing the square vertices, and mixed curve–line intersections.",
          jambSpecificFocus =
            "High-speed Vieta shortcuts (α³ + β³, shifted roots α + 2), non-monic ac-factoring, recognizing ±k inside k² = 4ac, and rapid P(−a) sign flips under UTME timing.",
          waecSpecificFocus =
            "Paper 2 tabular curve plotting, subtracting Target = 0 from Plotted Curve to find exact straight lines y = mx + c, showing factored bracket extraction a[(x + b/2a)² − ...], and cubic factorization layout.",
          waecPracticalFocus =
            "Precision & Sign Discipline: Always divide by leading coefficient a in α + β = −b/a and αβ = c/a; keep both ± roots on unconstrained k² = N; always set divisor linear bracket equal to ZERO before plugging x into P(x)!",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 2.1: Polynomials, Quadratics & Roots Symmetry)",
              "WAEC WASSCE General Mathematics Syllabus (Section B: Algebraic Processes & Graph Work)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "MAN Senior Secondary Mathematics & Tuttuh-Adegun — Further Mathematics Foundations",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Completing the Square: a(x − h)² + k",
            definition = "Algebraic rewriting transforming ax² + bx + c into vertex form with axis of symmetry x = h = −b/(2a) and global vertex extreme k.",
            simpleMeaning = "Rewriting a quadratic into a squared bracket plus constant so the peak/bottom pops straight out!",
            examUsage = "Remember to multiply any subtracted (b/2a)² by leading coefficient 'a' before adding constant c!",
          ),
          VocabularyEntry(
            term = "Discriminant (Δ = b² − 4ac)",
            definition = "Expression inside the quadratic formula square root controlling root count: Δ > 0 (2 real), Δ = 0 (1 repeated tangent), Δ < 0 (no real roots).",
            simpleMeaning = "The quadratic 'weather forecast' telling you how many times a parabola cuts the x-axis.",
            examUsage = "Tangency between a line y = mx + c and curve ALSO reduces directly to Δ = 0!",
          ),
          VocabularyEntry(
            term = "Vieta's Root Relations (α + β, αβ)",
            definition = "Exact coefficient ratios tying roots α, β directly to ax² + bx + c = 0 via Sum α + β = −b/a and Product αβ = c/a.",
            simpleMeaning = "Read root totals and products straight from a, b, c without touching a square root!",
            examUsage = "Dividing BOTH −b and c by 'a' is compulsory whenever a ≠ 1!",
          ),
          VocabularyEntry(
            term = "Symmetric Function of Roots",
            definition = "Root expression unchanged when α and β swap places (e.g., α² + β², α³ + β³, 1/α + 1/β), always reducible to (α + β) and αβ.",
            simpleMeaning = "Mirror formulas built strictly out of Sum and Product blocks.",
            examUsage = "Memorize α² + β² = S² − 2P and α³ + β³ = S³ − 3PS!",
          ),
          VocabularyEntry(
            term = "Root Equation Builder: x² − Sx + P = 0",
            definition = "Standard monic quadratic formed from known root Sum S and Product P (cleared of fractions to obtain integer coefficients).",
            simpleMeaning = "Minus Sum times x, PLUS Product equals zero!",
            examUsage = "Sign check: S gets a MINUS sign, P keeps a PLUS sign!",
          ),
          VocabularyEntry(
            term = "Remainder Theorem",
            definition = "Polynomial theorem proving the remainder upon dividing P(x) by linear divisor (px − q) equals exact value P(q/p).",
            simpleMeaning = "Set the bottom divisor to zero to get x, then plug THAT x straight into P(x)!",
            examUsage = "Dividing by (2x + 3) plugs x = −3/2 (never +3/2!).",
          ),
          VocabularyEntry(
            term = "Factor Theorem",
            definition = "Special case of Remainder Theorem stating linear expression (px − q) divides P(x) with zero remainder if and only if P(q/p) = 0.",
            simpleMeaning = "Zero remainder means exact factor!",
            examUsage = "Used to unlock simultaneous constants (p, q) and first root of cubics.",
          ),
          VocabularyEntry(
            term = "Graphical Line Subtraction",
            definition = "WAEC graphical technique obtaining straight line y = mx + c by subtracting the target quadratic equation (= 0) from an already plotted parabola y = ax² + bx + c.",
            simpleMeaning = "Cancel the x² terms by subtracting so a ruler line intersects your plotted curve at the new roots!",
            examUsage = "Make sure the x² coefficient in Target = 0 matches the plotted curve BEFORE subtracting!",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Quadratic Solving Engine: ac-Factoring, Completing the Square & Formula",
            explanation =
              "Every quadratic `ax² + bx + c = 0` (`a ≠ 0`) represents a symmetric U-shaped (`a > 0`) or arch-shaped (`a < 0`) parabola. Choose the cleanest tool for the equation: **(1) Integer `ac`-Factoring**: multiply `a × c` and find two numbers multiplying to `ac` and adding to `b`, split `bx` into two pairs, and factor by grouping (e.g., `6x² − 7x − 3 = 0` splits `−7x` into `−9x + 2x`, factoring into `(3x + 1)(2x − 3) = 0`); **(2) Completing the Square**: factor `a` from the `x`-terms ONLY (`a(x² + (b/a)x) + c`), halve `(b/a)` to `b/(2a)`, add and subtract `(b/2a)²` inside the bracket, and multiply `a` cleanly outward; **(3) Quadratic Formula**: `x = (−b ± √(b² − 4ac)) / (2a)`, essential whenever roots are surds or decimals.",
            keyFormula = "x = \\frac{-b \\pm \\sqrt{b^2 - 4ac}}{2a}   |   ax^2 + bx + c = a\\!\\left(x + \\frac{b}{2a}\\right)^2 + \\left(c - \\frac{b^2}{4a}\\right)",
            mechanismWhyHow =
              "Why Completing the Square unlocks the Quadratic Formula: isolating a(x + b/2a)² = (b² − 4ac)/4a, dividing by a to get (x + b/2a)² = (b² − 4ac)/(4a²), and taking ±√ yields x = −b/2a ± √(b² − 4ac)/2a directly!",
            examTip =
              "Before factoring non-monic 6x² − 7x − 3 = 0, NEVER forget a = 6 when scanning factor pairs of ac = −18!",
            animationKey = "quadratic_completing_square",
            keyDistinctions =
              listOf(
                "Divide/factor out leading coefficient 'a' from ONLY the x² and x terms when Completing the Square—never drop 'a' outside!",
                "Check signs carefully in −b ± √(...) when b itself is negative (b = −5 gives −b = +5!).",
                "Zero Product Law applies ONLY when RHS = 0: never split (x − 2)(x − 3) = 6 into x − 2 = 6 or x − 3 = 6!",
              ),
            examTestAngles =
              listOf(
                "Factoring non-monic quadratics 6x² − 7x − 3 = 0 cleanly without formula arithmetic.",
                "Rewriting 2x² − 12x + 11 in completed-square vertex form 2(x − 3)² − 7.",
                "Spotting RHS ≠ 0 traps like (x + 1)(x − 4) = 6 by expanding first to x² − 3x − 10 = 0.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Solve the non-monic quadratic equation 6x² − 7x − 3 = 0.",
                  options = listOf(
                    "x = −1/3 or 3/2",
                    "x = 1/3 or −3/2",
                    "x = −9 or 2",
                    "x = 1/6 or −3",
                  ),
                  correctIndex = 0,
                  hint = "Split −7x into −9x + 2x (since (−9)(+2) = 6 × (−3) = −18), then group pairs cleanly!",
                  explanation = "6x² − 9x + 2x − 3 = 3x(2x − 3) + 1(2x − 3) = (3x + 1)(2x − 3) = 0 ⇒ x = −1/3 or 3/2.",
                  optionExplanations =
                    listOf(
                      "Correct! Both factors check cleanly: (3(−1/3)+1)=0 and (2(3/2)−3)=0.",
                      "Incorrect — reverses signs inside the linear brackets to (3x − 1)(2x + 3).",
                      "Incorrect — forgets to divide the ac-split numbers (−9 and +2) back by leading a = 6!",
                      "Incorrect — guesses fractions using denominator 6 directly without factoring.",
                    ),
                ),
                MicroDrill(
                  prompt = "Express y = 2x² − 12x + 11 in completed-square form a(x − h)² + k.",
                  options = listOf(
                    "2(x − 3)² − 7",
                    "2(x − 3)² + 2",
                    "2(x − 6)² − 25",
                    "(x − 3)² − 7",
                  ),
                  correctIndex = 0,
                  hint = "Factor 2 out of the first two terms ONLY: 2(x² − 6x) + 11 = 2[(x − 3)² − 9] + 11.",
                  explanation = "Distributing the outer 2 gives 2(x − 3)² − 2(9) + 11 = 2(x − 3)² − 18 + 11 = 2(x − 3)² − 7!",
                  optionExplanations =
                    listOf(
                      "Correct! Expanding 2(x² − 6x + 9) − 7 returns 2x² − 12x + 18 − 7 = 2x² − 12x + 11!",
                      "Incorrect — forgets to multiply −9 by outer leading 2 (computing −9 + 11 = +2 instead of −18 + 11 = −7)!",
                      "Incorrect — forgets to factor out 2 before taking half of −12.",
                      "Incorrect — drops outer leading coefficient 2 completely.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Vertex Turning Points, Axis of Symmetry & Extreme Values",
            explanation =
              "Once written in completed-square form `y = a(x − h)² + k`, the parabola's geometry is completely transparent: **(1)** Its **Axis of Symmetry** is vertical line `x = h = −b/(2a)` slicing the U-curve into two identical mirror halves; **(2)** If **`a > 0`**, parabola opens UPWARD, reaching an exact **MINIMUM value `y = k`** at `x = h` (and shoots up toward `+∞`); **(3)** If **`a < 0`**, parabola opens DOWNWARD like an arch, reaching an exact **MAXIMUM value `y = k`** at `x = h`! Because of mirror symmetry, any two points at identical height `y` (including the two roots `r₁` and `r₂`) satisfy **`(x₁ + x₂) / 2 = h`** — letting you deduce the turning point or missing x-intercept in seconds!",
            keyFormula = "\\text{Axis of Symmetry: } x = h = -\\frac{b}{2a} = \\frac{x_1 + x_2}{2}   |   \\text{Extreme Value: } y = f(h)",
            mechanismWhyHow =
              "Why x = −b/(2a) hits peak/bottom: because any real square (x − h)² ≥ 0 reaches its absolute smallest value 0 strictly when x = h, leaving y = a(0) + k = k!",
            examTip =
              "When asked ONLY for the maximum/minimum value of y = 5 + 4x − x², just compute axis x = −4 / (2×(−1)) = 2 and plug x = 2 directly into y = 5 + 8 − 4 = 9!",
            animationKey = "parabola_vertex_symmetry",
            keyDistinctions =
              listOf(
                "Minimum occurs ONLY when a > 0 (U-shape); Maximum occurs ONLY when a < 0 (inverted ∩-shape)!",
                "Pay attention to question wording: 'find the minimum VALUE of y' asks for y = k, while 'find x for which y is minimum' asks for x = h!",
                "Mirror symmetry gives instant check: if y(1) = y(5), the symmetry axis MUST sit at x = (1 + 5)/2 = 3.",
              ),
            examTestAngles =
              listOf(
                "Computing maximum value y_max and maximizing x of inverted quadratics y = 5 + 4x − x².",
                "Finding a missing root or turning point from equal-height points on a WAEC parabola table.",
                "Distinguishing x-coordinate of turning point (h) from extreme output value (k).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the maximum value of y = 5 + 4x − x² and the x-value where it occurs.",
                  options = listOf(
                    "Maximum y = 9 at x = 2",
                    "Maximum y = 5 at x = 0",
                    "Maximum y = 9 at x = −2",
                    "Minimum y = 1 at x = 2",
                  ),
                  correctIndex = 0,
                  hint = "Notice coefficient a = −1 < 0 and b = +4! Axis x = −b/(2a) = −4 / (−2) = +2.",
                  explanation = "Axis x = 2 ⇒ y_max = 5 + 4(2) − 2² = 5 + 8 − 4 = 9 (or y = 9 − (x − 2)²).",
                  optionExplanations =
                    listOf(
                      "Correct! Completing the square gives y = 9 − (x − 2)², peaking at y = 9 when x = 2!",
                      "Incorrect — reads the y-intercept c = 5 instead of the parabola vertex.",
                      "Incorrect — misses the negative sign on a = −1 in −b/(2a), giving x = −2 where y = −7!",
                      "Incorrect — mistakes a = −1 for an upward minimum bowl and miscalculates 5 + 4 − 4.",
                    ),
                ),
                MicroDrill(
                  prompt = "A symmetric parabola passes through (1, 7) and (5, 7) and crosses the x-axis at x = −1. What is its second x-intercept?",
                  options = listOf("x = 7", "x = 5", "x = 6", "x = 3"),
                  correctIndex = 0,
                  hint = "Because y(1) = y(5) = 7, the symmetry axis lies midway at h = (1 + 5)/2 = 3. Mirror x = −1 across x = 3!",
                  explanation = "Axis x = (1 + 5)/2 = 3. Since (−1 + r₂)/2 = 3 ⇒ −1 + r₂ = 6 ⇒ r₂ = 7.",
                  optionExplanations =
                    listOf(
                      "Correct! Distance from axis x = 3 to root −1 is 4 units left, so mirror root sits 4 units right at 3 + 4 = 7!",
                      "Incorrect — copies the second table coordinate x = 5 as a root despite y(5) = 7 ≠ 0.",
                      "Incorrect — forgets to subtract −1 when mirroring across x = 3.",
                      "Incorrect — reports the symmetry axis x = 3 itself instead of the opposite x-intercept.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Discriminant (Δ = b² − 4ac): Nature of Roots & Tangency",
            explanation =
              "Inside the quadratic formula, **`Δ = b² − 4ac`** completely decides the reality and count of solutions for `ax² + bx + c = 0` (`a ≠ 0`): **(1) `Δ > 0`** gives **two distinct real roots** (if `Δ` is a perfect square like `0, 1, 4, 9, 25...` with rational `a, b, c`, the roots are **rational** and factor cleanly; otherwise **irrational surds**); **(2) `Δ = 0`** gives **one repeated real root** (`x = −b/2a`, geometrically the parabola kisses the x-axis as a tangent); **(3) `Δ < 0`** gives **no real roots** (parabola lies completely above/below the x-axis). **Curve–Line Tangency Trick**: whenever a line `y = mx + c` touches a curve `y = ax² + px + q`, equate them into ONE quadratic in `x` and enforce **`Δ = 0`** (two distinct intersections ⇒ `Δ > 0`, no intersection ⇒ `Δ < 0`)!",
            keyFormula = "\\Delta = b^2 - 4ac:\\quad \\Delta > 0 \\text{ (2 real)}\\;|\\;\\Delta = 0 \\text{ (equal/tangent)}\\;|\\;\\Delta < 0 \\text{ (no real)}",
            mechanismWhyHow =
              "Why Δ = 0 creates tangency: when two intersection roots collide into one single point (r₁ = r₂), the secant line slicing the parabola at two points shrinks cleanly down into the exact tangent line touching once!",
            examTip =
              "Watch two classic traps: (1) 'Real roots' (WITHOUT 'distinct') means Δ ≥ 0, NOT just Δ > 0! (2) If k multiplies x² (e.g., kx² − 6x + 3 = 0), remember quadratic requires k ≠ 0!",
            animationKey = "discriminant_nature_of_roots",
            keyDistinctions =
              listOf(
                "'Equal / repeated / tangent roots' ⇒ Δ = 0; 'Two distinct real roots' ⇒ Δ > 0; 'Real roots' (unqualified) ⇒ Δ ≥ 0!",
                "Always check ± when solving k² = 36 ⇒ k = ±6 unless positive k is demanded.",
                "For tangent line y = mx + k meeting parabola, eliminate y FIRST before computing Δ = 0!",
              ),
            examTestAngles =
              listOf(
                "Solving unconstrained equal-root equations (x² − kx + 9 = 0 ⇒ k = ±6).",
                "Finding k for tangency between straight line y = 3x + k and curve y = x² + x + 5.",
                "Determining parameter ranges k where kx² − 6x + 3 = 0 has two distinct real roots (k < 3, k ≠ 0).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "For what value of k is the line y = 3x + k tangent to the curve y = x² + x + 5?",
                  options = listOf("k = 4", "k = 6", "k = −4", "k = 1"),
                  correctIndex = 0,
                  hint = "Set x² + x + 5 = 3x + k ⇒ x² − 2x + (5 − k) = 0, then enforce b² − 4ac = 0.",
                  explanation = "(−2)² − 4(1)(5 − k) = 0 ⇒ 4 − 20 + 4k = 0 ⇒ 4k = 16 ⇒ k = 4.",
                  optionExplanations =
                    listOf(
                      "Correct! Setting Δ = 0 yields k = 4, leaving (x − 1)² = 0 (single tangent contact at (1, 7)).",
                      "Incorrect — adds 3x + x = 4x instead of subtracting x − 3x = −2x.",
                      "Incorrect — drops minus sign when solving 4k = 16.",
                      "Incorrect — uses 4 − 5 + k = 0 (forgetting to multiply (5 − k) by 4 inside 4ac).",
                    ),
                ),
                MicroDrill(
                  prompt = "Find the set of non-zero k for which kx² − 6x + 3 = 0 has TWO DISTINCT real roots.",
                  options = listOf(
                    "k < 3 (k ≠ 0)",
                    "k ≤ 3 (k ≠ 0)",
                    "k > 3",
                    "k < 12 (k ≠ 0)",
                  ),
                  correctIndex = 0,
                  hint = "Two distinct real roots require STRICTLY Δ > 0: (−6)² − 4(k)(3) > 0.",
                  explanation = "36 − 12k > 0 ⇒ 36 > 12k ⇒ k < 3 (with k ≠ 0 so the equation stays quadratic).",
                  optionExplanations =
                    listOf(
                      "Correct! Strict Δ > 0 yields 12k < 36 ⇒ k < 3, with k ≠ 0 ensuring two genuine quadratic roots!",
                      "Incorrect — uses ≥ instead of strict >; at k = 3, equation has only ONE repeated root (Δ = 0).",
                      "Incorrect — flips the inequality direction while transposing −12k.",
                      "Incorrect — forgets coefficient c = 3 inside 4ac = 12k.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Vieta's Root Shortcuts (α + β, αβ) & Symmetric Root Identities",
            explanation =
              "If `α` and `β` are roots of `ax² + bx + c = 0`, dividing through by `a` gives `x² + (b/a)x + (c/a) = 0`, which MUST match `(x − α)(x − β) = x² − (α + β)x + αβ = 0`. Comparing coefficients produces **Vieta's Identities**: **`α + β = −b/a`** and **`αβ = c/a`**. Using these two numbers alone, you can evaluate ANY symmetric combination without ever computing decimal roots: **(1)** `α² + β² = (α + β)² − 2αβ`; **(2)** `1/α + 1/β = (α + β)/(αβ)`; **(3)** `(α − β)² = (α + β)² − 4αβ` ⇒ `|α − β| = √[(α + β)² − 4αβ]`; **(4)** `α³ + β³ = (α + β)³ − 3αβ(α + β)` = `(α + β)(α² − αβ + β²)`; **(5)** `α/β + β/α = (α² + β²)/(αβ)`!",
            keyFormula = "\\alpha + \\beta = -\\frac{b}{a},\\quad \\alpha\\beta = \\frac{c}{a}   |   \\alpha^3 + \\beta^3 = (\\alpha + \\beta)^3 - 3\\alpha\\beta(\\alpha + \\beta)",
            mechanismWhyHow =
              "Why α³ + β³ loses 3αβ(α + β): expanding the binomial cube (α + β)³ produces α³ + 3α²β + 3αβ² + β³ = (α³ + β³) + 3αβ(α + β), so subtracting 3αβ(α + β) isolates α³ + β³ instantaneously!",
            examTip =
              "Always check the leading term 'a' BEFORE computing α + β or αβ: in 3x² + 9x − 2 = 0, a = 3 so α + β = −3 (NOT −9!) and αβ = −2/3 (NOT −2!).",
            animationKey = "vieta_symmetric_identities",
            keyDistinctions =
              listOf(
                "NEVER omit leading 'a' divisor in −b/a and c/a when a ≠ 1.",
                "Notice − sign inside α + β = −b/a vs + sign inside αβ = c/a.",
                "Difference of roots |α − β| is symmetric in magnitude using √[(α + β)² − 4αβ] — do NOT confuse −4αβ with −2αβ!",
              ),
            examTestAngles =
              listOf(
                "Evaluating 1/α + 1/β or α/β + β/α cleanly from non-monic quadratics 3x² + 9x − 2 = 0.",
                "Computing higher symmetric sums α³ + β³ or (α − β)² from simple quadratics x² − 4x + 2 = 0.",
                "Finding unknown coefficient k given an extra root relation like α − β = 2 or β = 3α.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "If α and β are the roots of 3x² + 9x − 2 = 0, evaluate 1/α + 1/β.",
                  options = listOf("9/2", "−9/2", "−3", "2/9"),
                  correctIndex = 0,
                  hint = "Compute α + β = −9/3 = −3 and αβ = −2/3, then simplify (α + β) / (αβ).",
                  explanation = "(1/α) + (1/β) = (α + β)/(αβ) = (−3) ÷ (−2/3) = (−3) × (−3/2) = +9/2.",
                  optionExplanations =
                    listOf(
                      "Correct! Dividing two negatives (−3)/(−2/3) yields positive +9/2!",
                      "Incorrect — loses track of the minus sign in c/a = −2/3 (or −b/a = −3).",
                      "Incorrect — computes only α + β = −3 without dividing by αβ.",
                      "Incorrect — inverts the fraction upside down (αβ / (α + β)).",
                    ),
                ),
                MicroDrill(
                  prompt = "Given α and β are roots of x² − 4x + 2 = 0, find α³ + β³.",
                  options = listOf("40", "64", "48", "24"),
                  correctIndex = 0,
                  hint = "Use α³ + β³ = (α + β)³ − 3αβ(α + β) with Sum = 4 and Product = 2.",
                  explanation = "α + β = 4, αβ = 2 ⇒ 4³ − 3(2)(4) = 64 − 24 = 40.",
                  optionExplanations =
                    listOf(
                      "Correct! 64 − 24 = 40 matches exact root substitution cleanly.",
                      "Incorrect — equals (α + β)³ = 64, forgetting the −3αβ(α + β) term!",
                      "Incorrect — uses −2αβ(α + β) = −16 instead of −3αβ(α + β) = −24.",
                      "Incorrect — reports the subtracted piece 3αβ(α + β) = 24 as the final sum.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Forming New Quadratic Equations From Transformed Roots",
            explanation =
              "Once you know `α + β` and `αβ` from an old quadratic `ax² + bx + c = 0`, any brand-new quadratic whose roots are `m` and `n` follows ONE foolproof formula: **`x² − (New Sum)x + (New Product) = 0`**, clearing fractions at the end by multiplying through by the denominator LCM! Check three exam favorites: **(1) Scaled roots `kα, kβ`**: `New Sum = k(α + β)`, `New Prod = k²(αβ)`; **(2) Shifted roots `α + p, β + p`**: `New Sum = (α + β) + 2p`, `New Prod = αβ + p(α + β) + p²` (notice how `p` adds TWICE to the Sum and creates a middle cross-term in Product!); **(3) Reciprocal roots `1/α, 1/β`**: `New Sum = (α+β)/(αβ)`, `New Prod = 1/(αβ)` — shortcut: reversing the original coefficients turns `ax² + bx + c = 0` straight into **`cx² + bx + a = 0`**!",
            keyFormula = "x^2 - (m + n)x + mn = 0   |   \\text{Roots } \\frac{1}{\\alpha},\\frac{1}{\\beta} \\implies cx^2 + bx + a = 0",
            mechanismWhyHow =
              "Why cx² + bx + a = 0 always gives reciprocal roots 1/α, 1/β: dividing ax² + bx + c = 0 by x² yields a + b(1/x) + c(1/x)² = 0, showing immediately that u = 1/x satisfies cu² + bu + a = 0!",
            examTip =
              "Want a lightning cross-check for shifted/scaled root builders? Substitute u = transformed root back into the original quadratic (e.g., for roots α + 2, plug x = u − 2 into original ax² + bx + c = 0)!",
            animationKey = "transformed_roots_builder",
            keyDistinctions =
              listOf(
                "Sign pattern: x² − (Sum)x + (Product) = 0 (MINUS before Sum, PLUS before Product!).",
                "For scaled roots (kα, kβ), BOTH α and β pick up k so New Product = k² αβ (don't forget to square k!).",
                "For shifted roots (α + 2, β + 2), add +2 TWICE to get New Sum = α + β + 4 (not +2!).",
              ),
            examTestAngles =
              listOf(
                "Forming integer-coefficient quadratics for reciprocal roots 1/α, 1/β from 2x² − 5x + 3 = 0.",
                "Building equations for shifted roots (α + 2, β + 2) or squared roots (α², β²).",
                "Clearing rational denominators accurately at the final line of x² − Sx + P = 0.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "If α and β are roots of 2x² − 5x + 3 = 0, form the equation whose roots are 1/α and 1/β.",
                  options = listOf(
                    "3x² − 5x + 2 = 0",
                    "3x² + 5x + 2 = 0",
                    "2x² − 5x + 3 = 0",
                    "3x² − 10x + 4 = 0",
                  ),
                  correctIndex = 0,
                  hint = "Compute New Sum = (α + β)/(αβ) = (5/2)/(3/2) = 5/3 and New Prod = 1/(3/2) = 2/3, OR reverse coefficients (cx² + bx + a = 0)!",
                  explanation = "x² − (5/3)x + 2/3 = 0 multiplied by 3 produces 3x² − 5x + 2 = 0.",
                  optionExplanations =
                    listOf(
                      "Correct! Reversing (a, b, c) = (2, −5, 3) yields cx² + bx + a = 3x² − 5x + 2 = 0 cleanly!",
                      "Incorrect — flips the minus sign on −5x (making New Sum −5/3 instead of +5/3).",
                      "Incorrect — repeats the original equation unchanged.",
                      "Incorrect — clears fractions imperfectly or doubles coefficients needlessly.",
                    ),
                ),
                MicroDrill(
                  prompt = "If α and β are roots of x² − 3x − 1 = 0, find the equation with roots (α + 2) and (β + 2).",
                  options = listOf(
                    "x² − 7x + 9 = 0",
                    "x² − 5x + 1 = 0",
                    "x² − 7x + 3 = 0",
                    "x² + 7x + 9 = 0",
                  ),
                  correctIndex = 0,
                  hint = "New Sum = (α + β) + 4 = 3 + 4 = 7; New Prod = αβ + 2(α + β) + 4 = −1 + 6 + 4!",
                  explanation = "New Sum = 7 and New Prod = 9 give x² − 7x + 9 = 0.",
                  optionExplanations =
                    listOf(
                      "Correct! Sum = 3 + 4 = 7 and Product = (−1) + 2(3) + 4 = 9 ⇒ x² − 7x + 9 = 0.",
                      "Incorrect — forgets to add +2 to BOTH α and β, and drops cross-terms from (α+2)(β+2).",
                      "Incorrect — drops the 2(α + β) = 6 cross-term inside (α + 2)(β + 2) = αβ + 2(α+β) + 4.",
                      "Incorrect — drops the minus sign in x² − (Sum)x + Prod = 0.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Remainder & Factor Theorems + Stepwise Cubic Factorization",
            explanation =
              "Long division of high-degree polynomials is slow and error-prone. Because any polynomial `P(x)` divided by `(px − q)` obeys `P(x) = (px − q)·Q(x) + R`, setting `x = q/p` turns `(px − q) = 0`, wiping out the quotient `Q(x)` completely and proving the **Remainder Theorem**: **`R = P(q/p)`**! When **`P(q/p) = 0`**, the remainder vanishes and **Factor Theorem** guarantees `(px − q)` divides `P(x)` cleanly. To factorize any **cubic `P(x)`**: **(Step 1)** Test small integer divisors of the constant term (`±1, ±2, ±3...`) until finding `P(r) = 0` ⇒ first factor `(x − r)`; **(Step 2)** Extract quadratic cofactor `Q(x)` cleanly by synthetic division or coefficient matching `P(x) = (x − r)(ax² + mx + c)`; **(Step 3)** Factor `Q(x)` into two more linear brackets if `Δ ≥ 0`!",
            keyFormula = "P(x) \\div (px - q) \\implies \\text{Remainder} = P\\!\\left(\\frac{q}{p}\\right)   |   \\text{Factor} \\iff P\\!\\left(\\frac{q}{p}\\right) = 0",
            mechanismWhyHow =
              "Why setting linear divisor = 0 eliminates Q(x): regardless of how ugly the quotient Q(x) is, evaluating at the unique root x = q/p guarantees (p(q/p) − q)·Q(q/p) = 0 · Q = 0, leaving strictly Remainder R!",
            examTip =
              "Watch odd powers on negative x carefully: when evaluating P(−2) in x³ + ax² + bx − 6, (−2)³ = −8 (MINUS) while (−2)² = +4 (PLUS)!",
            animationKey = "remainder_factor_theorem",
            keyDistinctions =
              listOf(
                "Always equate divisor to ZERO: (x + 2) ⇒ x = −2; (2x − 1) ⇒ x = +1/2; (3x + 2) ⇒ x = −2/3.",
                "Divisible / factor / zero remainder all dictate setting P(q/p) = 0; nonzero remainder R sets P(q/p) = R.",
                "Divisors of constant term c₀ constrain integer rational roots (Rational Root Test: ±factors of c₀ ÷ factors of leading aₙ).",
              ),
            examTestAngles =
              listOf(
                "Evaluating remainder cleanly for non-monic divisor (2x − 1) on 4x³ − 2x + 1.",
                "Solving two linear equations simultaneously for (p, q) from one factor and one remainder.",
                "Complete 3-step cubic factorization P(x) = (x − r)(x − s)(x − t) in WAEC Paper 2.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate the remainder when P(x) = 4x³ − 2x + 1 is divided by (2x − 1).",
                  options = listOf("1/2", "1", "−1/2", "3/2"),
                  correctIndex = 0,
                  hint = "Solve 2x − 1 = 0 ⇒ x = 1/2, then compute 4(1/2)³ − 2(1/2) + 1 carefully.",
                  explanation = "P(1/2) = 4(1/8) − 1 + 1 = 1/2.",
                  optionExplanations =
                    listOf(
                      "Correct! Cubing 1/2 gives 1/8, so 4(1/8) − 1 + 1 = 1/2!",
                      "Incorrect — substitutes x = +1 instead of x = 1/2 (or drops 4/8).",
                      "Incorrect — plugs x = −1/2 (using divisor 2x + 1 instead of 2x − 1).",
                      "Incorrect — adds +1/2 + 1 while miscomputing −2(1/2).",
                    ),
                ),
                MicroDrill(
                  prompt = "Polynomial P(x) = x³ + px² + qx − 6 has (x − 1) as a factor and leaves remainder −12 when divided by (x + 2). Find p + q and p.",
                  options = listOf(
                    "p + q = 5, p = 2",
                    "p + q = 5, p = −2",
                    "p + q = 7, p = 3",
                    "p + q = −5, p = 2",
                  ),
                  correctIndex = 0,
                  hint = "P(1) = 1 + p + q − 6 = 0 gives p + q immediately! Then set P(−2) = −12 to get 2p − q = 1.",
                  explanation = "P(1) = 0 ⇒ p + q = 5. P(−2) = −8 + 4p − 2q − 6 = −12 ⇒ 4p − 2q = 2 ⇒ 2p − q = 1. Adding gives 3p = 6 ⇒ p = 2.",
                  optionExplanations =
                    listOf(
                      "Correct! Checking P(1) = 1+2+3−6 = 0 and P(−2) = −8+8−6−6 = −12 verifies both conditions!",
                      "Incorrect — evaluates (−2)³ = +8 or flips sign on 4p − 2q.",
                      "Incorrect — forgets to subtract constant −6 inside P(1) = 0.",
                      "Incorrect — moves +5 across the equals sign without reversing its sign.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Graphical Quadratic Intersection Lines & Mixed Linear–Quadratic Systems",
            explanation =
              "WAEC Paper 2 guarantees a graphical algebra question where you already plotted a curve like `y = 2x² − 3x − 5`, and then Part (c) asks: *\"Use your graph to solve `2x² − 5x − 2 = 0`.\"* Never plot a brand-new parabola! Simply **align the `x²` coefficients** and **subtract `(Target = 0)` from `(Plotted y = Curve)`**: `y − 0 = (2x² − 3x − 5) − (2x² − 5x − 2) = 2x − 3`! Plotting that single ruler line `y = 2x − 3` finds both roots immediately from the `x`-coordinates where line and parabola cross! Meanwhile, solving algebraic **Mixed Linear + Quadratic Systems** (e.g., line `y = x + 1` meeting circle `x² + y² = 25` or hyperbola `xy = 12`) isolates one variable from the linear equation and substitutes it into the curved equation to recover two matching `(x, y)` pairs.",
            keyFormula = "\\text{Line to Draw: } y = (\\text{Plotted } ax^2+bx+c) - (\\text{Target } ax^2+px+q)",
            mechanismWhyHow =
              "Why subtracting curves reveals straight line y = mx + c: when y = 2x² − 3x − 5 equals y = 2x − 3 at intersection points, moving (2x − 3) left yields 2x² − 5x − 2 = 0 — so their intersection x-values ARE exact solutions of the target equation!",
            examTip =
              "What if the target equation has a DIFFERENT x² coefficient (e.g., plotted y = 2x² − 3x − 5 vs target x² − 2x − 1 = 0)? Multiply the target by 2 FIRST (2x² − 4x − 2 = 0) BEFORE subtracting!",
            animationKey = "graphical_curve_line_intersection",
            keyDistinctions =
              listOf(
                "ALWAYS scale Target = 0 until its x² coefficient matches the plotted curve BEFORE subtracting!",
                "If subtracting cleanly cancels x², you get a linear straight line y = mx + c (if x² didn't cancel, you forgot to scale!).",
                "In mixed linear–quadratic systems, substitute from the LINEAR equation into the quadratic—and pair every x back into the linear equation for y!",
              ),
            examTestAngles =
              listOf(
                "Deriving exact straight line y = mx + c needed to solve a modified quadratic on an existing curve graph.",
                "Reading roots and vertex from a plotted parabola–line diagram schematic.",
                "Solving line + circle (y = x + 1, x² + y² = 25) or line + hyperbola systems algebraically.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Suppose parabola y = 2x² − 3x − 5 is already plotted. Which straight line must be drawn on the SAME axes to solve 2x² − 5x − 2 = 0?",
                  options = listOf(
                    "y = 2x − 3",
                    "y = −2x + 3",
                    "y = 2x − 7",
                    "y = −5x − 2",
                  ),
                  correctIndex = 0,
                  hint = "Subtract Target (2x² − 5x − 2 = 0) cleanly from Plotted Curve (y = 2x² − 3x − 5)!",
                  explanation = "y = (2x² − 3x − 5) − (2x² − 5x − 2) = 2x − 3 (check: 2x² − 3x − 5 = 2x − 3 ⇒ 2x² − 5x − 2 = 0!).",
                  optionExplanations =
                    listOf(
                      "Correct! Subtracting (−5x) from (−3x) gives +2x and (−2) from (−5) gives −3 ⇒ y = 2x − 3!",
                      "Incorrect — subtracts in the reverse order (Target − Curve = −y) instead of keeping +y on the left!",
                      "Incorrect — adds −5 + (−2) = −7 instead of subtracting −5 − (−2) = −3!",
                      "Incorrect — drops the plotted parabola completely and copies target linear terms.",
                    ),
                ),
                MicroDrill(
                  prompt = "If y = x² − x − 4 is already plotted, what straight line must be drawn to solve 2x² − 6x − 4 = 0 graphically?",
                  options = listOf(
                    "y = 2x − 2",
                    "y = 5x",
                    "y = x² + 5x",
                    "y = 2x + 2",
                  ),
                  correctIndex = 0,
                  hint = "Notice 2x² doesn't match x² yet! Divide 2x² − 6x − 4 = 0 by 2 FIRST to get x² − 3x − 2 = 0, THEN subtract from y = x² − x − 4.",
                  explanation = "Divide target by 2 ⇒ x² − 3x − 2 = 0. Subtracting from y = x² − x − 4 gives y = (−x + 3x) + (−4 + 2) = 2x − 2!",
                  optionExplanations =
                    listOf(
                      "Correct! Scaling target to x² − 3x − 2 = 0 first cancels x², leaving straight line y = 2x − 2!",
                      "Incorrect — forgets to match the x² coefficient by dividing by 2 first.",
                      "Incorrect — subtracts without canceling x², leaving a parabola instead of a ruler line!",
                      "Incorrect — reverses sign when subtracting −4 − (−2) = −2.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic05QuadraticsPractice.workedExamples,
      guidedPractice = MathTopic05QuadraticsPractice.guidedPractice,
      scenarios = MathTopic05QuadraticsPractice.scenarios,
      misconceptions = MathTopic05QuadraticsPractice.misconceptions,
      masteryProject = MathTopic05QuadraticsPractice.masteryProject,
      cheatSheet = MathTopic05QuadraticsPractice.cheatSheet,
      labType = PracticalLabType.QUADRATIC_TANGENT,
      labBrief =
        "Explore the 3-mode Quadratics & Polynomials Lab: steer parabola a, b, c to inspect live Δ = b²−4ac, vertex (h, k) & completed-square form; compare Vieta transformed curves (1/α, α+2); and sweep r across P(x) to detect exact Remainder = 0 factors!",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Desmos — Parabola Vertex, Roots & Line Tangency Plotter",
            provider = "Desmos",
            kind = "Interactive Graphing Tool",
            url = "https://www.desmos.com/calculator",
            description = "Slide a, b, c parameters to watch roots, vertex symmetry, discriminant, and tangent intersections live.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy — Quadratic Equations, Completing the Square & Polynomials",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/algebra/x2f8bb11595b61c86:quadratic-functions-equations",
            description = "Structured lessons covering quadratic vertex form, discriminant, and polynomial remainder theorems.",
          ),
        ),
      exercises = MathTopic05QuadraticsPractice.exercises,
    )
}
