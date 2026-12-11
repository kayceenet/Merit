package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 04:
 * Variation, Change of Subject, Simultaneous Equations & Inequalities (Mathematics Module 02).
 * Mapped explicitly to JAMB UTME Sec. 2.2–2.5 & WAEC WASSCE General Mathematics Sec. B.
 */
object MathTopic04Variation {

  val lesson: Lesson =
    Lesson(
      id = "math_04_linear_variation_ineq",
      moduleId = "math_mod_2",
      subjectId = "mathematics",
      title = "Variation, Simultaneous Equations & Inequalities",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 2.2–2.5 • WAEC Sec. B Formulae, Variation, Simultaneous & Inequalities",
      prerequisites =
        listOf(
          "Linear equation balancing, fractions, square roots, and factoring quadratics",
          "Cartesian coordinates (x, y) and set notation from Module 01",
        ),
      dependencySummary =
        "Forms the algebraic engine behind Quadratics & Polynomials, AP/GP term equations, Linear Programming, Physics Ohm's/Boyle's/Newton's proportion laws, and Economics supply-demand equilibrium.",
      learningOutcomes =
        listOf(
          "Transpose formulae cleanly (Change of Subject), including equations containing roots, powers, fractions, and repeated target variables.",
          "Solve Direct, Inverse, Joint, and Two-Constant Partial Variation problems plus percentage-scaling ratio problems.",
          "Solve 2-variable linear simultaneous systems—including fractional/reciprocal substitutions (p = 1/x, q = 1/y) and word problems.",
          "Solve linear, compound, and modulus (|ax + b| < c) inequalities cleanly while strictly enforcing the negative-divisor flip rule.",
          "Construct critical-point sign charts to solve quadratic and rational inequalities without sign-flipping denominator errors.",
          "Graph 2-variable inequality constraints, shade feasible regions accurately, and maximize objectives at corner vertices.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 2.2–2.5 (Change of Subject, Variation, Inequalities & Linear Simultaneous Systems)",
          waecSection = "WAEC WASSCE General Mathematics Sec. B (Algebraic Formulae, Variation, Simultaneous Equations & Linear Programming)",
          jambObjectives =
            listOf(
              "Transform formulae cleanly by isolating repeated variables, clearing denominators, and inverting powers/radicals.",
              "Translate Direct, Inverse, Joint, and Partial variation statements into algebraic equations and compute percentage changes.",
              "Solve linear, compound, modulus, and quadratic inequalities algebraically and locate integer solution sets.",
              "Solve simultaneous linear equations (including 1/x, 1/y reciprocal systems and word applications).",
            ),
          waecObjectives =
            listOf(
              "Demonstrate stepwise formula transposition, factor extraction, and explicit simultaneous elimination working in Paper 2.",
              "Solve partial variation equations involving fixed and variable components and extract rates/intercepts clearly.",
              "Draw dashed (<, >) vs solid (≤, ≥) inequality boundary lines on Cartesian grids and identify feasible solution polygons.",
              "Apply vertex corner-point testing on Linear Programming polygons to optimize profit or minimize cost.",
            ),
          overlapSummary =
            "Both boards heavily test joint inverse-square scaling, two-constant partial variation systems, reciprocal 1/x simultaneous systems, negative-divisor inequality flips, quadratic root sign intervals, and Linear Programming feasible corners.",
          jambSpecificFocus =
            "Rapid percentage-change multipliers (e.g. Q +20%, R −36% in kQ/√R), fast determinant checks for zero-solution lines, modulus bounds |x − c| < r, and quick integer counting inside compound inequalities.",
          waecSpecificFocus =
            "Paper 2 tabular elimination labeling (1) & (2), showing factor-out steps in formula transposition, clear number-line circles (open vs closed), and full Linear Programming boundary graphing + corner table.",
          waecPracticalFocus =
            "Precision & Sign Discipline: Never multiply/divide an inequality by a negative number without flipping '<' ↔ '>'; never cross-multiply by an unknown expression like (x + 1) inside an inequality; always test (0, 0) cleanly before shading any 2D half-plane.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Sections 2.2–2.5: Change of Subject, Variation, Inequalities & Linear Systems)",
              "WAEC WASSCE General Mathematics Syllabus (Section B: Algebraic Processes)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "MAN Senior Secondary Mathematics & Past WASSCE Paper 2 Graphical Algebra Standards",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Change of Subject (Transposition)",
            definition = "Algebraic rearrangement isolating a specified target variable completely on one side with zero occurrences remaining on the opposite side.",
            simpleMeaning = "Rewriting a formula so the letter you want stands completely alone on the left.",
            examUsage = "When target x appears twice (fraction/bracket), gather all x-terms together and factor x out!",
          ),
          VocabularyEntry(
            term = "Constant of Proportionality (k)",
            definition = "Fixed numerical factor linking varying quantities once a proportionality statement (∝) is converted into an equality (=).",
            simpleMeaning = "The unchanging multiplier connecting x and y across every valid pair.",
            examUsage = "Always replace '∝' with '= k ×' FIRST, plug known numbers to pin k, then write the connecting law!",
          ),
          VocabularyEntry(
            term = "Partial Variation (y = a + bx)",
            definition = "Relationship combining two independent components—commonly a constant standing term (a) plus a variable term (bx)—requiring two data pairs to solve.",
            simpleMeaning = "Part fixed fee PLUS part variable charge, just like a Bolt fare or catering bill.",
            examUsage = "Never assume y/x is constant! Set up two simultaneous equations for constants a and b.",
          ),
          VocabularyEntry(
            term = "Simultaneous Linear System",
            definition = "Two equations linking two unknowns solved jointly via Elimination, Substitution, or Reciprocal Reduction (p = 1/x, q = 1/y) where lines intersect.",
            simpleMeaning = "Finding the single coordinate (x, y) that makes BOTH lines true at the exact same moment.",
            examUsage = "Parallel lines (a₁/a₂ = b₁/b₂ ≠ c₁/c₂) have NO solution!",
          ),
          VocabularyEntry(
            term = "Inequality Sign Flip Rule",
            definition = "Order-preserving algebra law stating that multiplying or dividing both sides by any strictly negative scalar reverses direction (< ↔ >, ≤ ↔ ≥).",
            simpleMeaning = "Flip the alligator mouth whenever you multiply or divide by a minus number!",
            examUsage = "Top trap in −2x > 6 ⇒ x < −3 and compound inequalities divided by −3.",
          ),
          VocabularyEntry(
            term = "Critical Points & Sign Chart",
            definition = "Zeros of a polynomial or denominator partitioning the real number line into test intervals of uniform algebraic sign.",
            simpleMeaning = "Boundary dots splitting the number line into + and − zones so you test each zone safely.",
            examUsage = "Essential for quadratics (x−2)(x−5) > 0 and rational inequalities (x−4)/(x+1) ≤ 0.",
          ),
          VocabularyEntry(
            term = "Modulus Inequality (|x − c| < r)",
            definition = "Absolute distance condition trapping x strictly within distance r of centre c: c − r < x < c + r (whereas > r splits into two outer wings).",
            simpleMeaning = "Values within ±r of a target centre (less than = inside band; greater than = outside wings).",
            examUsage = "Expand |2x − 1| > 5 into 2x − 1 < −5 OR 2x − 1 > 5 immediately.",
          ),
          VocabularyEntry(
            term = "Feasible Region & Corner Vertex",
            definition = "Convex polygon formed by intersecting 2D linear constraint half-planes whose extreme corner points contain the maximum/minimum objective value.",
            simpleMeaning = "The valid shaded shape on a Linear Programming graph — best profit always sits at a sharp corner!",
            examUsage = "Test P = ax + by at every vertex (O, A, B, C) cleanly rather than guessing!",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Change of Subject of Formulae: Denominators, Radicals & Factor Extraction",
            explanation =
              "Changing the subject of a formula means rearranging an equation to leave one chosen variable standing completely alone on the left-hand side (`x = ...`), with ZERO copies of `x` left on the right-hand side. Execute transformations in strict inverse onion-peeling order: **(1) Clear fractions** first by multiplying every term by the LCM denominator (e.g., `1/f = 1/u + 1/v` multiplied by `fuv` ⇒ `uv = fv + fu`); **(2) Eliminate outer roots/powers** symmetrically (`T = 2π√(L/g)` ⇒ divide by `2π` BEFORE squaring both sides ⇒ `T²/(4π²) = L/g`); **(3) Collect ALL terms containing the target letter onto ONE side** and everything else onto the other side; **(4) Factor out the target letter** (`u(v − f) = fv ⇒ u = fv/(v − f)`); and **(5) Note domain sign constraints**—take `±√` generally unless geometry/physics constrains radius `r > 0` or length `L > 0`.",
            keyFormula = "\\frac{1}{f} = \\frac{1}{u} + \\frac{1}{v} \\implies u = \\frac{fv}{v - f}   |   y = \\frac{ax+b}{cx-d} \\implies x = \\frac{dy+b}{cy-a}",
            mechanismWhyHow =
              "Why factoring works when x appears twice: in xy − 3x = 5y + 2, x is NOT stuck inside two separate terms—the distributive law collapses (y − 3)x = 5y + 2 into ONE factor x times a bracket free of x, allowing instant division!",
            examTip =
              "Once finished, do a 3-second sanity check: does your right-hand expression STILL contain the subject letter anywhere? If yes, you missed collecting a term!",
            animationKey = "formula_transposition_factor",
            keyDistinctions =
              listOf(
                "Squaring/cubing MUST happen ONLY after isolating the radical alone on one side (square BOTH sides completely, never term-by-term!).",
                "Repeated target variables inside numerators AND denominators MUST be cross-multiplied, grouped, and factored out cleanly.",
                "Retain positive principal root √(...) for physical radii/lengths, while recording ±√(...) for general unrestricted algebra.",
              ),
            examTestAngles =
              listOf(
                "Isolating x from rational equations y = (ax + b)/(cx − d) by collecting x terms.",
                "Making L or g the subject of pendulum T = 2π√(L/g) or kinetic/cone volume formulas.",
                "Reciprocal mirror equation 1/f = 1/u + 1/v rearranged without arithmetic LCD blunders.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Make object distance u the subject of the lens equation 1/f = 1/u + 1/v.",
                  options = listOf(
                    "u = fv / (v − f)",
                    "u = f − v",
                    "u = fv / (v + f)",
                    "u = (v − f) / fv",
                  ),
                  correctIndex = 0,
                  hint = "Isolate 1/u = 1/f − 1/v first, combine over common denominator fv, then flip BOTH fractions upside down!",
                  explanation = "1/u = 1/f − 1/v = (v − f) / (fv). Taking reciprocals of both sides gives u = fv / (v − f).",
                  optionExplanations =
                    listOf(
                      "Correct! Combining 1/f − 1/v into (v − f)/(fv) and inverting yields u = fv / (v − f).",
                      "Incorrect — illegally cancels reciprocals term-by-term (1/(f−v) ≠ 1/f − 1/v, let alone f − v!).",
                      "Incorrect — adds 1/f + 1/v instead of subtracting 1/v across the equals sign.",
                      "Incorrect — leaves the expression equal to 1/u without flipping upside down at the end!",
                    ),
                ),
                MicroDrill(
                  prompt = "Make x the subject of y = (4x − 1) / (2x + 3).",
                  options = listOf(
                    "x = (3y + 1) / (4 − 2y)",
                    "x = (3y − 1) / (2y + 4)",
                    "x = (2y + 3) / (4y − 1)",
                    "x = (3y + 1) / (2y − 4)",
                  ),
                  correctIndex = 0,
                  hint = "Clear denominator: y(2x + 3) = 4x − 1 ⇒ 2xy + 3y = 4x − 1. Gather x terms onto one side cleanly!",
                  explanation = "2xy + 3y = 4x − 1 ⇒ 3y + 1 = 4x − 2xy = x(4 − 2y) ⇒ x = (3y + 1) / (4 − 2y).",
                  optionExplanations =
                    listOf(
                      "Correct! Moving 2xy right and −1 left yields 3y + 1 = x(4 − 2y), giving x = (3y + 1)/(4 − 2y).",
                      "Incorrect — fails to flip signs on −1 and 2xy during transposition.",
                      "Incorrect — swaps the original numerator and denominator instead of isolating x.",
                      "Incorrect — reverses denominator sign (2y − 4) while keeping numerator +(3y + 1) (missing overall minus sign!).",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Direct & Inverse Variation + Non-Linear Powers & Percentage Scaling",
            explanation =
              "Variation expresses how changing one quantity shifts another. **Direct Variation (`y ∝ xⁿ`)** means `y = kxⁿ`: scaling `x` by factor `c` scales `y` by `cⁿ` (so linear direct `y = kx` ALWAYS passes through origin `(0, 0)` and keeps `y/x = k` constant). **Inverse Variation (`y ∝ 1/xᵐ`)** means `y = k / xᵐ` (or `y · xᵐ = k`): multiplying `x` by `c` DIVIDES `y` by `cᵐ` (its graph forms a rectangular hyperbola approaching axes without ever crossing `(0, 0)`). For JAMB **Percentage Change** questions without numerical `k`, convert every `%` increase/decrease into a **decimal multiplier** `(1 ± r)` — for example, increasing `a` by `20%` gives `1.20a`, while decreasing `b` by `20%` gives `0.80b`!",
            keyFormula = "y \\propto x^n \\implies \\frac{y_2}{y_1} = \\left(\\frac{x_2}{x_1}\\right)^n   |   y \\propto \\frac{1}{x^m} \\implies y_1 x_1^m = y_2 x_2^m",
            mechanismWhyHow =
              "Why constant k vanishes in scaling problems: if P = k a² / b, then P_new / P_old = [k(1.2a)² / (0.8b)] ÷ [k a² / b] = 1.2² / 0.8 = 1.44 / 0.80 = 1.80, proving an exact +80% increase regardless of initial units!",
            examTip =
              "Read powers and roots slowly: 'varies inversely as the SQUARE ROOT of x + 1' means y = k / √(x + 1), NOT k / x + 1!",
            animationKey = "direct_inverse_hyperbola_scaling",
            keyDistinctions =
              listOf(
                "Direct linear graph (y = kx) MUST pass cleanly through (0, 0) with constant quotient y/x = k.",
                "Inverse graph (y = k/x) keeps product x·y = k constant and NEVER touches either axis.",
                "Non-linear percentage changes MUST multiply decimal powers (1 + r)ⁿ — NEVER add or subtract raw % numbers!",
              ),
            examTestAngles =
              listOf(
                "Solving y = k/√(x + 1) or y = kx² given one pair (x₁, y₁) to evaluate a second state.",
                "Computing exact percentage increase/decrease when inputs rise by +20% and fall by −20%.",
                "Recognizing constant-product xy = k tables as inverse variation vs constant-ratio y/x = k tables as direct variation.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Quantity y varies inversely as √(x + 1). When x = 8, y = 4. Find y when x = 15.",
                  options = listOf("3", "2", "16/3", "12"),
                  correctIndex = 0,
                  hint = "Write y = k / √(x + 1). Plug x = 8, y = 4 to solve k = 4 × √9 = 12!",
                  explanation = "y = k / √(x + 1) ⇒ k = 4 × √(8 + 1) = 4 × 3 = 12. At x = 15: y = 12 / √16 = 12 / 4 = 3.",
                  optionExplanations =
                    listOf(
                      "Correct! Constant k = 4 × 3 = 12 gives y = 12 / √(15 + 1) = 12 / 4 = 3.",
                      "Incorrect — divides 12 / 6 or treats √(15 + 1) carelessly.",
                      "Incorrect — treats y as DIRECTLY proportional to √(x + 1) instead of inversely proportional: 4 × (4/3) = 16/3.",
                      "Incorrect — reports the proportionality constant k = 12 instead of final y = 3.",
                    ),
                ),
                MicroDrill(
                  prompt = "Suppose P varies directly as a² and inversely as b. If a increases by 20% and b decreases by 20%, P increases by:",
                  options = listOf("80%", "40%", "60%", "44%"),
                  correctIndex = 0,
                  hint = "Multiply scale factors inside P = k a² / b: P_new factor = (1.20)² / (0.80)!",
                  explanation = "(1.20)² / 0.80 = 1.44 / 0.80 = 1.80, which corresponds to an 80% increase over original P!",
                  optionExplanations =
                    listOf(
                      "Correct! 1.2² / 0.8 = 1.44 / 0.8 = 1.80 ⇒ (1.80 − 1) × 100% = +80%!",
                      "Incorrect — naively adds 20% + 20% = 40%, forgetting both the square a² and decimal division!",
                      "Incorrect — uses 2(20%) + 20% = 60% linear approximation instead of multiplying 1.44 ÷ 0.80.",
                      "Incorrect — computes only (1.20)² − 1 = 44% while ignoring the 20% drop in denominator b!",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Joint Variation vs Two-Constant Partial Variation Systems",
            explanation =
              "Exams love testing whether you can tell **Joint** apart from **Partial** variation in a word sentence. **Joint Variation** links three or more variables in ONE multiplicative product/quotient using **ONE constant `k`** (e.g., *'R varies directly as L and inversely as d²'* ⇒ `R = kL / d²`). **Partial Variation**, triggered by words like ***'partly constant and partly...'*** or ***'sum of two parts'***, ALWAYS needs **TWO independent constants `a` and `b`** added together (e.g., `y = a + bx`, `y = a + bx²`, or `y = ax + b/x`). Because `a` acts as a non-zero offset, you MUST plug two known observation pairs to create a 2×2 simultaneous system and solve for `a` and `b` before making predictions!",
            keyFormula = "\\text{Joint: } y = \\frac{kx}{z^2}\\quad (1\\text{ constant})   |   \\text{Partial: } y = a + bx\\text{ or }ax + \\frac{b}{x}\\quad (2\\text{ constants})",
            mechanismWhyHow =
              "Why two data points are mandatory for Partial Variation: one pair (x₁, y₁) leaves two unknowns a and b infinitely underdetermined. Only two distinct pairs fix the exact vertical intercept a and variable slope b simultaneously!",
            examTip =
              "Spot 'partly' IMMEDIATELY: underline it and write TWO constants (a + b...) before reading another word!",
            animationKey = "joint_vs_partial_two_constant",
            keyDistinctions =
              listOf(
                "Joint variation = MULTIPLYING factors with ONE constant k (k · X / Z).",
                "Partial variation = ADDING two terms with TWO distinct constants (a + bX or aX + b/X).",
                "Double check wording: 'partly constant' adds pure constant 'a', whereas 'partly varies as x and partly as x²' writes 'ax + bx²'!",
              ),
            examTestAngles =
              listOf(
                "Partial cost tariffs C = a + bn solved simultaneously from two usage bills.",
                "Hybrid algebraic partial variation y = ax + b/x where you solve two equations before finding y(4).",
                "Joint mechanics/physics scaling (volume V ∝ r²h, resistance R ∝ L/d²) across two objects.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "y is partly constant and partly varies as x². When x = 1, y = 7; when x = 3, y = 31. Find y when x = 2.",
                  options = listOf("16", "19", "13", "22"),
                  correctIndex = 0,
                  hint = "Write y = a + bx² (so at x=1: a + b = 7; at x=3: a + 9b = 31!). Solve for a and b first.",
                  explanation = "Subtracting (a + b = 7) from (a + 9b = 31) gives 8b = 24 ⇒ b = 3, a = 4. Thus y(2) = 4 + 3(2²) = 4 + 12 = 16.",
                  optionExplanations =
                    listOf(
                      "Correct! Solving a + b = 7 and a + 9b = 31 yields a = 4, b = 3, so y(2) = 4 + 3(4) = 16.",
                      "Incorrect — treats y = a + bx linearly instead of squaring x inside bx² (getting slope 12 and y(2) = 19).",
                      "Incorrect — forgets to square 2 inside 3x² (computing 4 + 3(2) = 10 or mishandling a = 7).",
                      "Incorrect — solves 8b = 24 poorly or mixes x = 3 with x = 2.",
                    ),
                ),
                MicroDrill(
                  prompt = "Cylinder volume V varies jointly as radius squared r² and height h. Cylinder A has r = 3, h = 4; Cylinder B has r = 6, h = 2. Find ratio V_B : V_A.",
                  options = listOf("2 : 1", "4 : 1", "1 : 1", "8 : 1"),
                  correctIndex = 0,
                  hint = "Set V = k r² h: V_B / V_A = (6/3)² × (2/4).",
                  explanation = "(6/3)² × (2/4) = 2² × (1/2) = 4 × 1/2 = 2, so V_B : V_A = 2 : 1.",
                  optionExplanations =
                    listOf(
                      "Correct! Doubling radius multiplies area by 2² = 4 while halving height divides by 2, giving net ratio 4/2 = 2 : 1!",
                      "Incorrect — ignores the height reduction from h = 4 down to h = 2.",
                      "Incorrect — forgets to square radius r (computing (6/3) × (2/4) = 1 : 1).",
                      "Incorrect — multiplies by 2 instead of 1/2 for the height ratio.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Simultaneous Linear Systems, Parallel Condition & Reciprocal Substitutions",
            explanation =
              "Two linear equations `a₁x + b₁y = c₁` and `a₂x + b₂y = c₂` normally cross at one unique point `(x, y)` solvable by **Elimination** (multiply rows to match LCM coefficients cleanly, then add opposite signs or subtract matching signs) or **Substitution** (when one coefficient is `±1`). Watch two special exam twists: **(1) Parallel / No-Solution Trap:** if `a₁/a₂ = b₁/b₂ ≠ c₁/c₂` (equivalently `a₁b₂ − a₂b₁ = 0`), lines share identical slope with different intercepts, giving **NO intersection**! **(2) Reciprocal Systems:** whenever unknowns sit in denominators (`4/x + 9/y = 5`), **NEVER clear `xy` denominators** (which creates nonlinear `xy` terms!)—instead substitute **`p = 1/x`** and **`q = 1/y`**, solve linearly for `p, q`, and **invert back** at the very end!",
            keyFormula = "\\frac{a_1}{a_2} = \\frac{b_1}{b_2} \\neq \\frac{c_1}{c_2} \\implies \\text{Parallel (No Solution)}   |   p = \\frac{1}{x},\\; q = \\frac{1}{y}",
            mechanismWhyHow =
              "Why p = 1/x avoids nonlinear xy traps: multiplying 4/x + 9/y = 5 by xy generates 4y + 9x = 5xy, turning simple linear elimination into messy quadratic substitution. Renaming 1/x as p keeps every step 100% linear!",
            examTip =
              "Right after finishing Elimination, spend 3 seconds plugging BOTH x and y into the OTHER equation to catch sign flips immediately!",
            animationKey = "simultaneous_elimination_parallel",
            keyDistinctions =
              listOf(
                "Unique solution requires non-zero determinant a₁b₂ − a₂b₁ ≠ 0 (intersecting slopes).",
                "Parallel lines (a₁b₂ = a₂b₁ with unmatched c ratio) have ZERO solutions; identical scalar multiples have INFINITE solutions.",
                "In reciprocal systems (1/x, 1/y), ALWAYS invert p and q back into x = 1/p, y = 1/q before picking an MCQ choice!",
              ),
            examTestAngles =
              listOf(
                "Finding constant k so kx + 3y = 7 and 4x + 6y = 5 have no simultaneous solution.",
                "Solving 3/x + 4/y = 5, 6/x − 2/y = 5 via p = 1/x, q = 1/y substitution.",
                "Setting up two-equation word problems (age differences, two-digit reversals 10t + u, coin/note totals).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "For what value of k does the system kx + 3y = 7 and 4x + 6y = 5 have NO solution?",
                  options = listOf("k = 2", "k = 8", "k = −2", "k = 12"),
                  correctIndex = 0,
                  hint = "Match x and y coefficient ratios for parallel slopes: k / 4 = 3 / 6 (while 7/5 is different).",
                  explanation = "Parallel lines require a₁b₂ − a₂b₁ = 0 ⇒ 6k − 12 = 0 ⇒ k = 2 (giving 2x + 3y = 7 vs 2x + 3y = 2.5).",
                  optionExplanations =
                    listOf(
                      "Correct! At k = 2, doubling eq. 1 produces 4x + 6y = 14 alongside 4x + 6y = 5 — parallel contradictory lines!",
                      "Incorrect — inverts the ratio k/3 = 4/6? No, 8 would make slope 8/3 vs 4/6 = 2/3 (intersecting lines!).",
                      "Incorrect — introduces an extraneous minus sign.",
                      "Incorrect — multiplies 4 × 3 instead of dividing (3/6) × 4.",
                    ),
                ),
                MicroDrill(
                  prompt = "If 4/x + 9/y = 5 and 6/x − 6/y = 1, determine the ordered pair (x, y).",
                  options = listOf("(2, 3)", "(1/2, 1/3)", "(3, 2)", "(4, 9)"),
                  correctIndex = 0,
                  hint = "Let p = 1/x and q = 1/y: solve 8p + 18q = 10 and 18p − 18q = 3, then invert p and q!",
                  explanation = "26p = 13 ⇒ p = 1/2 ⇒ x = 2; then 6(1/2) − 6q = 1 ⇒ q = 1/3 ⇒ y = 3.",
                  optionExplanations =
                    listOf(
                      "Correct! Checking x = 2, y = 3 directly gives 4/2 + 9/3 = 5 and 6/2 − 6/3 = 1!",
                      "Incorrect — forgets to invert p = 1/2 and q = 1/3 back into x and y!",
                      "Incorrect — swaps the solved values of x and y.",
                      "Incorrect — lifts numerators 4 and 9 directly without solving.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Linear, Compound & Modulus Inequalities (Negative Flip & Number Lines)",
            explanation =
              "Linear inequalities preserve direction under addition, subtraction, and positive multiplication/division—**ONLY multiplying or dividing by a negative number FLIPS `<` ↔ `>` and `≤` ↔ `≥`**! For **Compound Double Inequalities (`A ≤ f(x) < B`)**: when `x` sits ONLY in the middle (`−4 < 5 − 3x ≤ 14`), operate identically across all three parts (`−9 < −3x ≤ 9 ⇒ 3 > x ≥ −3`), flipping BOTH inequality symbols if dividing by negative; when `x` appears on multiple parts (`x − 1 < 2x + 3 ≤ x + 7`), split into two separate inequalities (`LEFT < MID` **AND** `MID ≤ RIGHT`) and take their **intersection**. For **Modulus Inequalities**: `|u| < r` pulls `u` strictly INSIDE (`−r < u < r`), while `|u| > r` pushes `u` OUTSIDE (`u < −r OR u > r`). On number lines, draw **open circles (`○`)** for `<, >` and **filled dots (`●`)** for `≤, ≥`.",
            keyFormula = "|u| \\le r \\iff -r \\le u \\le r   |   |u| > r \\iff u < -r \\text{ or } u > r",
            mechanismWhyHow =
              "Why negative multiplication reverses order: on the real number line, 2 < 5 sits to the left of 5; multiplying by −1 reflects across zero so −2 now sits to the RIGHT of −5 (−2 > −5)!",
            examTip =
              "Always test one integer INSIDE your final answer back in the original inequality — it catches missed negative flips 100% of the time!",
            animationKey = "inequality_flip_numberline",
            keyDistinctions =
              listOf(
                "Multiply/divide by negative ⇒ ALWAYS reverse BOTH signs in a compound inequality.",
                "Modulus '<' / '≤' yields ONE continuous sandwiched interval (AND); '>' / '≥' yields TWO disjoint rays (OR).",
                "Count integer solutions carefully with open '<' (excludes boundary) vs closed '≤' (includes boundary)!",
              ),
            examTestAngles =
              listOf(
                "Compound negative-coefficient linear bounds −4 ≤ 3 − 2x < 9 and listing valid integers.",
                "Modulus tolerance ranges |2x − 3| ≤ 5 or outside inequalities |2x − 1| > 5.",
                "Reading shaded number-line diagrams (open ○ vs filled ● dots) back into inequality notation.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the exact solution set of the compound inequality −4 ≤ 3 − 2x < 9.",
                  options = listOf(
                    "−3 < x ≤ 3.5",
                    "−3.5 ≤ x < 3",
                    "−3 ≤ x < 3.5",
                    "x < −3 or x ≥ 3.5",
                  ),
                  correctIndex = 0,
                  hint = "Subtract 3 across (−7 ≤ −2x < 6), then divide across by −2 AND flip BOTH signs!",
                  explanation = "−7 ≤ −2x < 6 ÷ (−2) ⇒ 3.5 ≥ x > −3, which writes cleanly in ascending order as −3 < x ≤ 3.5.",
                  optionExplanations =
                    listOf(
                      "Correct! Notice how the strict '< 9' becomes strict '> −3' while '−4 ≤' flips to '≤ 3.5'!",
                      "Incorrect — divides by −2 WITHOUT flipping the inequality signs (only swapped minus signs).",
                      "Incorrect — copies '≤' onto −3 and '<' onto 3.5 instead of reversing endpoints along with direction!",
                      "Incorrect — mistakenly treats a sandwiched linear bound as disjoint outer rays.",
                    ),
                ),
                MicroDrill(
                  prompt = "Solve the modulus inequality |2x − 3| ≤ 5.",
                  options = listOf(
                    "−1 ≤ x ≤ 4",
                    "x ≤ −1 or x ≥ 4",
                    "−4 ≤ x ≤ 1",
                    "1 ≤ x ≤ 4",
                  ),
                  correctIndex = 0,
                  hint = "Because of '≤', sandwich 2x − 3 between −5 and +5: −5 ≤ 2x − 3 ≤ 5.",
                  explanation = "Add 3 across: −2 ≤ 2x ≤ 8 ⇒ divide by +2 ⇒ −1 ≤ x ≤ 4.",
                  optionExplanations =
                    listOf(
                      "Correct! Both endpoints check cleanly: |2(−1)−3| = 5 and |2(4)−3| = 5, while x = 0 gives |−3| = 3 ≤ 5.",
                      "Incorrect — applies the outer-wing rule belonging to |2x − 3| ≥ 5.",
                      "Incorrect — moves +3 cleanly on one side while dropping sign on −5 + 3.",
                      "Incorrect — ignores the negative branch 2x − 3 ≥ −5 (solving only 0 ≤ 2x − 3 or wrong left bound).",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "Quadratic & Rational Inequalities (Critical-Point Sign Charts)",
            explanation =
              "To solve ANY quadratic inequality (`ax² + bx + c < 0` or `> 0`) without guessing: **(1)** Move every term to one side leaving `0` on the right; **(2)** Make sure leading coefficient **`a > 0`** (if `a < 0`, e.g., `6 + x − x² > 0`, multiply by `−1` and **flip** to `x² − x − 6 < 0`!); **(3)** Factor to obtain critical roots `r₁ < r₂`. For upward parabola (`a > 0`): **`< 0` traps `x` STRICTLY BETWEEN the roots (`r₁ < x < r₂`)**, whereas **`> 0` sends `x` OUTSIDE (`x < r₁` OR `x > r₂`)**. For **Rational Inequalities** like `(x − 4)/(x + 1) ≤ 0`, **NEVER cross-multiply by `(x + 1)`** (its sign switches across `x = −1`!); instead mark BOTH critical points (`x = −1` ALWAYS **open** since division by zero is forbidden, `x = 4` closed for `≤`) and test each interval!",
            keyFormula = "(x - r_1)(x - r_2) < 0 \\iff r_1 < x < r_2   |   \\frac{x - a}{x - b} \\le 0 \\;(\\text{never } x = b!)",
            mechanismWhyHow =
              "Why positive leading a makes intervals foolproof: when a > 0, graph y = a(x − r₁)(x − r₂) opens UPWARD like a U-bowl — it dips negative ONLY between the two x-intercepts and rises positive on both outer wings!",
            examTip =
              "Always check whether a rational denominator root was accidentally marked closed '≤' — denominators can NEVER equal zero, even with '≤' or '≥'!",
            animationKey = "quadratic_rational_sign_chart",
            keyDistinctions =
              listOf(
                "Multiply by −1 FIRST if x² coefficient is negative, flipping the inequality sign cleanly!",
                "Never write 'x > 3 and x > −2' or impossible '3 < x < −2' for outer wings — use 'x < r₁ OR x > r₂'.",
                "Denominator roots in rational inequalities are ALWAYS open exclusions (≠), even under '≤' or '≥'!",
              ),
            examTestAngles =
              listOf(
                "Quadratic inequalities written with negative leading x² term (e.g., 6 + x − x² > 0).",
                "Finding smallest/largest integer or integer count inside 2x² − 5x − 3 ≤ 0.",
                "Rational sign-chart inequalities (x − 4)/(x + 1) ≤ 0 testing open vs closed boundaries.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Solve the quadratic inequality 6 + x − x² > 0.",
                  options = listOf(
                    "−2 < x < 3",
                    "x < −2 or x > 3",
                    "−3 < x < 2",
                    "x < −3 or x > 2",
                  ),
                  correctIndex = 0,
                  hint = "Notice −x² is NEGATIVE! Multiply the entire inequality by −1 (flipping '>' to '<') to get x² − x − 6 < 0.",
                  explanation = "Multiply by −1: x² − x − 6 < 0 ⇒ (x − 3)(x + 2) < 0. Since '< 0', x sits BETWEEN −2 and 3: −2 < x < 3!",
                  optionExplanations =
                    listOf(
                      "Correct! Test x = 0: 6 + 0 − 0 = 6 > 0 (true!), confirming the sandwiched interval −2 < x < 3.",
                      "Incorrect — reads the original '>' sign WITHOUT noticing the negative −x² flipped the U-parabola upside down!",
                      "Incorrect — reverses root signs during factoring (x + 3)(x − 2).",
                      "Incorrect — both gets signs wrong AND uses the outside wings.",
                    ),
                ),
                MicroDrill(
                  prompt = "Solve the rational inequality (x − 4) / (x + 1) ≤ 0.",
                  options = listOf(
                    "−1 < x ≤ 4",
                    "−1 ≤ x ≤ 4",
                    "x ≤ 4",
                    "x < −1 or x ≥ 4",
                  ),
                  correctIndex = 0,
                  hint = "Critical points are x = −1 (denominator — NEVER allowed!) and x = 4 (numerator = 0 allowed!). Test x = 0.",
                  explanation = "Test x = 0: (−4)/(+1) = −4 ≤ 0 (true!). Exclude x = −1 (division by zero) and include x = 4 ⇒ −1 < x ≤ 4.",
                  optionExplanations =
                    listOf(
                      "Correct! Signs match inside (−1, 4], strictly excluding x = −1 so denominator (x + 1) never hits zero!",
                      "Incorrect — wrongly includes x = −1 via ≤, causing fatal division by zero (−5 / 0)!",
                      "Incorrect — illegally multiplies both sides by (x + 1), missing that x < −1 reverses sign to + / + > 0!",
                      "Incorrect — shades the outer positive intervals instead of the negative middle interval.",
                    ),
                ),
              ),
          ),

          ConceptBlock(
            heading = "2D Linear Inequalities & Linear Programming Feasible Polygons",
            explanation =
              "In WAEC Paper 2 and JAMB graphical algebra, a two-variable linear inequality `ax + by ≤ c` represents an entire **half-plane** on one side of boundary line `ax + by = c`. Build any 2D region in 3 exact steps: **(1)** Plot two intercepts of `ax + by = c` (`x = 0` and `y = 0`) and join with a **SOLID line** if `≤` or `≥`, or a **DASHED line** if strict `<` or `>`; **(2)** Pick test point **`(0, 0)`** (if line passes through `(0, 0)`, pick `(1, 0)` instead) and check whether `ax + by ≤ c` holds TRUE—keep the TRUE side (in WAEC, label clearly whether shaded region is *Wanted* or *Unwanted*); **(3)** When several constraints (`x ≥ 0`, `y ≥ 0`, budget, capacity) overlap, they enclose a convex **Feasible Polygon**. By the **Corner-Point Theorem**, the maximum or minimum of any linear profit/cost objective `P = px + qy` MUST occur at one of the polygon's **corner vertices**!",
            keyFormula = "P = px + qy \\text{ reaches } \\max/\\min \\text{ at a Feasible Corner Vertex } (x_i, y_i)",
            mechanismWhyHow =
              "Why corner vertices always win: shifting constant-profit parallel lines P = px + qy outward across a flat-sided convex polygon can last touch the region ONLY at an extreme vertex (or along one edge connecting two tied corners) — never solely in the strict interior!",
            examTip =
              "Need to read an inequality BACKWARD from a shaded graph? Compute slope m and y-intercept c for the boundary line first, then test (0, 0) inside your shaded region to lock '<' vs '>' and dashed vs solid!",
            animationKey = "linear_programming_feasible_polygon",
            keyDistinctions =
              listOf(
                "Strict (<, >) draws a DASHED boundary (points on line excluded); inclusive (≤, ≥) draws a SOLID boundary.",
                "Always find the interior intersection vertex algebraically (simultaneous equations) — don't eyeball decimals from rough sketches!",
                "If constraint requires integer items (e.g., bags/shirts), check integer grid points near a fractional corner if needed.",
              ),
            examTestAngles =
              listOf(
                "Checking whether a test point like (2, 1) or (0, 0) satisfies a system of 2–3 inequalities.",
                "Interpreting solid vs dashed line styles and reversed inequality symbols from a shaded graph.",
                "Finding corner vertices and maximizing P = px + qy over a shaded feasible polygon.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Which statement correctly describes the graph of 2x − 3y > 6?",
                  options = listOf(
                    "Dashed boundary 2x − 3y = 6; shade the region NOT containing (0, 0)",
                    "Solid boundary 2x − 3y = 6; shade the region NOT containing (0, 0)",
                    "Dashed boundary 2x − 3y = 6; shade the region CONTAINING (0, 0)",
                    "Solid boundary 2x − 3y = 6; shade the region CONTAINING (0, 0)",
                  ),
                  correctIndex = 0,
                  hint = "Check strict '>' (dashed vs solid) and plug test point (0, 0) into 2(0) − 3(0) > 6!",
                  explanation = "Strict '>' requires a DASHED boundary line, and testing (0, 0) gives 0 > 6 (FALSE), so the valid half-plane sits on the side AWAY from (0, 0).",
                  optionExplanations =
                    listOf(
                      "Correct! Strict '>' uses a dashed line, and 0 > 6 is FALSE so valid points lie on the opposite side from (0, 0).",
                      "Incorrect — solid lines belong strictly to inclusive inequalities (≥ or ≤).",
                      "Incorrect — assumes '>' always goes 'above' or includes (0, 0) without testing 0 > 6 = FALSE!",
                      "Incorrect — misses both the dashed boundary and the (0, 0) truth test.",
                    ),
                ),
                MicroDrill(
                  prompt = "Feasible polygon corners for constraints are O(0, 0), A(0, 6), B(4, 4), and C(8, 0). Maximize P = 400x + 250y.",
                  options = listOf(
                    "3,200 at C(8, 0)",
                    "2,600 at B(4, 4)",
                    "1,500 at A(0, 6)",
                    "4,000 at (8, 4)",
                  ),
                  correctIndex = 0,
                  hint = "Plug each of the four valid corners O, A, B, C into P = 400x + 250y and compare.",
                  explanation = "P(0,0)=0; P(0,6)=1,500; P(4,4)=1,600 + 1,000 = 2,600; P(8,0)=400(8)=3,200. Largest profit is 3,200 at C(8, 0)!",
                  optionExplanations =
                    listOf(
                      "Correct! Heavy x-weighting (400 vs 250) pulls the optimum all the way to horizontal extreme corner C(8, 0) = 3,200!",
                      "Incorrect — 2,600 at B(4, 4) is smaller than 3,200 at C(8, 0).",
                      "Incorrect — 1,500 at A(0, 6) is the lowest non-zero corner.",
                      "Incorrect — (8, 4) violates x + y ≤ 8 (infeasible outside the polygon!).",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic04VariationPractice.workedExamples,
      guidedPractice = MathTopic04VariationPractice.guidedPractice,
      scenarios = MathTopic04VariationPractice.scenarios,
      misconceptions = MathTopic04VariationPractice.misconceptions,
      masteryProject = MathTopic04VariationPractice.masteryProject,
      cheatSheet = MathTopic04VariationPractice.cheatSheet,
      labType = PracticalLabType.ALGEBRA_VARIATION_LAB,
      labBrief =
        "Explore the 3-mode Variation, Inequality & Linear Programming Lab: plot Direct vs Inverse vs Two-Constant Partial curves, slide quadratic/modulus roots along real-time sign number lines, and sweep profit objectives across feasible polygon corners!",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Desmos — Interactive Graphing Calculator (Variation & Inequalities)",
            provider = "Desmos",
            kind = "Interactive Graphing Tool",
            url = "https://www.desmos.com/calculator",
            description = "Plot direct lines y = kx, inverse hyperbolas y = k/x, partial intercepts, and shaded 2D Linear Programming polygons.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy — Inequalities, Simultaneous Systems & Variation",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/algebra",
            description = "Structured practice covering formula manipulation, compound inequalities, and systems of equations.",
          ),
        ),
      exercises = MathTopic04VariationPractice.exercises,
    )
}
