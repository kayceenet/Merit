package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 13:
 * Calculus: Limits, Differentiation, Optimization, Integration, Area & Kinematics
 * (Mathematics Module 05 Opening Lesson).
 * Mapped explicitly to JAMB UTME Sec. 4.1–4.3 & WAEC WASSCE Differential and Integral Calculus.
 */
object MathTopic13Calculus {

  val lesson: Lesson =
    Lesson(
      id = "math_13_calculus",
      moduleId = "math_mod_5",
      subjectId = "mathematics",
      title = "Calculus: Differentiation, Optimization & Integration",
      durationMinutes = 54,
      syllabusTag = "JAMB Sec. 4.1–4.3 • WAEC Differential & Integral Calculus",
      prerequisites =
        listOf(
          "Negative and fractional indices (Topic 02) and algebraic factoring (Topic 05)",
          "Straight-line gradients m = −1/m_tan from Coordinate Geometry (Topic 12) and trig ratios (Topic 11)",
        ),
      dependencySummary =
        "Directly powers instantaneous physics rates (kinematics v = ds/dt, a = dv/dt, SHM, EM induction dΦ/dt) and marginal cost/profit optimization in Economics.",
      learningOutcomes =
        listOf(
          "Evaluate finite (0/0 factored and surd-rationalized), infinity (÷ highest power), and basic trigonometric limits.",
          "Differentiate polynomials, negative/fractional powers, and single-denominator algebraic expressions using First Principles and Power Rule.",
          "Apply Chain Rule, Product Rule, Quotient Rule, and standard trigonometric/exponential/logarithmic derivatives.",
          "Derive equations of tangents and normals, identify increasing/decreasing intervals, and compute small/percentage error approximations.",
          "Locate stationary points (dy/dx = 0), classify local maxima/minima/inflections via d²y/dx², and solve constrained optimization word problems.",
          "Evaluate indefinite integrals (reversing Chain & Trig rules) and determine integration constants +C from boundary conditions.",
          "Compute definite integrals, split signed vs unsigned area regions across x-intercepts, find area between curves, and solve kinematics s ↔ v ↔ a.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 4.1–4.3 (Limits, Differentiation, Applications & Integration)",
          waecSection = "WAEC WASSCE General & Further Mathematics Differential and Integral Calculus",
          jambObjectives =
            listOf(
              "Evaluate algebraic limits (including 0/0 factoring) and differentiate polynomials, fractional powers, and trig functions.",
              "Apply differentiation to tangent slopes, rates of change, maxima/minima turning points, and word optimization.",
              "Integrate polynomials and basic trig functions indefinitely (+C) and evaluate definite integrals for bounded area.",
            ),
          waecObjectives =
            listOf(
              "Demonstrate First Principles / Chain / Product / Quotient Rule steps cleanly in Paper 2 structured problems.",
              "Verify stationary points using the second-derivative test (d²y/dx²) and solve constrained cylinder/fencing optimization.",
              "Compute area bounded by curve & x-axis (splitting below-axis parts), area between two curves, and rectilinear kinematics s ↔ v ↔ a.",
            ),
          overlapSummary =
            "Both boards emphasize limits, Power/Chain/Product/Quotient derivatives, tangent/normal equations, stationary point classification (d²y/dx²), optimization, indefinite +C recovery, curve-bounded area, and kinematics.",
          jambSpecificFocus =
            "Fast 0/0 limits, rewriting 3/x² or √x cleanly before Power Rule, inner multiplier ×k in cos(kx)/(ax+b)ⁿ, and small percentage volume/area approximations.",
          waecSpecificFocus =
            "Multi-part Paper 2 problems linking dy/dx = 0 → d²y/dx² test → tangent/normal, constrained optimization h = V/(πr²), and area between a parabola and line.",
          waecPracticalFocus =
            "Three-Guardrail Calculus Protocol: (1) Rewrite roots/fractions to negative/fractional indices BEFORE differentiating or integrating; (2) Confirm (+) bowl = Minimum and (−) frown = Maximum on d²y/dx²; (3) Sketch roots inside [a, b] so negative below-axis integrals never cancel area.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Sections 4.1–4.3: Calculus)",
              "WAEC WASSCE General & Further Mathematics Syllabus (Differentiation & Integration)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Book 3)",
              "Tuttuh-Adegun, M. R. — Further Mathematics Project (Books 1–2)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Limit of a Function (lim x→a)",
            definition = "The exact target value f(x) approaches as x draws arbitrarily close to a; 0/0 indeterminate forms must be factored or rationalized first.",
            simpleMeaning = "Value the curve aims toward right beside x = a (even if a tiny hole sits at a).",
            examUsage = "Factor (x − a) top and bottom on 0/0 limits; divide by highest xⁿ on x → ∞ limits.",
          ),
          VocabularyEntry(
            term = "First Derivative (dy/dx)",
            definition = "Instantaneous rate of change or tangent gradient of y = f(x): lim(h→0) [f(x+h)−f(x)]/h.",
            simpleMeaning = "Speedometer of slope right at coordinate x.",
            examUsage = "Power Rule: d/dx(axⁿ) = naxⁿ⁻¹; derivative of any constant is 0.",
          ),
          VocabularyEntry(
            term = "Chain, Product & Quotient Rules",
            definition = "Composite derivative [f(g(x))]' = f'(g(x))·g'(x), product (uv)' = u'v + uv', and quotient (u/v)' = (v u' − u v')/v².",
            simpleMeaning = "Multiply by inner rate; pair derivatives cleanly on products and fractions.",
            examUsage = "Watch the MINUS sign order (v u' − u v') in Quotient Rule!",
          ),
          VocabularyEntry(
            term = "Tangent vs Normal",
            definition = "Tangent touches curve at P(x₁, y₁) with slope m_tan = dy/dx; Normal crosses P perpendicularly with slope m_norm = −1/m_tan.",
            simpleMeaning = "Tangent skims along the curve; Normal shoots 90° straight across it.",
            examUsage = "Horizontal tangent occurs where dy/dx = 0.",
          ),
          VocabularyEntry(
            term = "Stationary Point & Second Derivative",
            definition = "Curve point where dy/dx = 0; classified by curvature d²y/dx² (< 0 Maximum hill, > 0 Minimum valley, = 0 check sign flip for inflexion).",
            simpleMeaning = "Flat spot where slope hits zero.",
            examUsage = "Bowl up (+) = Minimum; Frown down (−) = Maximum.",
          ),
          VocabularyEntry(
            term = "Indefinite Integral (+C)",
            definition = "Reverse differentiation (antiderivative) ∫ f(x) dx = F(x) + C restoring any lost additive constant.",
            simpleMeaning = "Exact parent curve family recovered from slope.",
            examUsage = "Use ∫ axⁿ dx = axⁿ⁺¹/(n+1) + C (for n ≠ −1; n = −1 gives ln|x|).",
          ),
          VocabularyEntry(
            term = "Definite Integral & Curve Area",
            definition = "Evaluated difference ∫[a,b] f(x) dx = F(b) − F(a); measures net signed area unless split at x-intercepts.",
            simpleMeaning = "Exact shaded area trapped under or between curves.",
            examUsage = "For area between two curves, always integrate ∫ (Upper − Lower) dx.",
          ),
          VocabularyEntry(
            term = "Calculus Kinematics (s ↔ v ↔ a)",
            definition = "Differentiate displacement s(t) to get velocity v = ds/dt, and differentiate v(t) for acceleration a = dv/dt; integrate in reverse.",
            simpleMeaning = "Differentiate forward from position → speed → acceleration; integrate backward.",
            examUsage = "Instantaneously at rest means v(t) = 0; max velocity occurs where a = dv/dt = 0.",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Limits of Functions (0/0 Factoring, Surds & Infinity)",
            explanation =
              "Before differentiating anything cleanly, limits tell us where a function lands near a boundary or at huge x:\n\n" +
                "1. **Direct Substitution:** Whenever denominator ≠ 0 at `x = a`, simply plug `x = a` in.\n" +
                "2. **Removable 0/0 Indeterminate Hole (DO NOT QUIT!):**\n" +
                "   • Factor numerator & denominator (`x² − a²`, quadratics, `x³ − a³`) to cancel the matching `(x − a)` zero-factor BEFORE substituting `a`.\n" +
                "   • If surds appear (like `(√x − 2)/(x − 4)`), multiply top & bottom by conjugate `(√x + 2)` to cancel `(x − 4)` cleanly!\n" +
                "3. **Limits at Infinity (`x → ∞`):** Divide EVERY term top and bottom by the highest power of `x` in the denominator (every `k/xⁿ → 0`).\n" +
                "4. **Standard Trig Limit (Radians):** `lim(x → 0) [sin(kx) / x] = k`.",
            keyFormula =
              "\\lim_{x\\to a}\\frac{x^2-a^2}{x-a} = 2a   |   \\lim_{x\\to\\infty}\\frac{ax^n+\\dots}{bx^n+\\dots} = \\frac{a}{b}   |   \\lim_{x\\to 0}\\frac{\\sin kx}{x} = k",
            examTip =
              "Seeing `0/0` NEVER means 'Undefined' on a JAMB limit! Factor out `(x − a)` or conjugate-rationalize first — cancellation reveals the hidden finite limit!",
            mechanismWhyHow =
              "A limit asks what happens as x approaches a WITHOUT touching x = a itself. For x ≠ a, (x − a)/(x − a) equals 1 identically, removing the artificial hole so continuity takes over cleanly.",
            examIntelligence =
              "JAMB regularly tests quadratic/difference-of-squares 0/0 limits and `x → ∞` leading-coefficient ratios.",
            recap = "0/0 ⇒ factor or conjugate-cancel (x − a); x → ∞ ⇒ divide by highest xⁿ (same degree = ratio of leading coeffs).",
            animationKey = "calc_limits_hole_infinity",
            keyDistinctions =
              listOf(
                "0/0 is indeterminate (cancel & re-evaluate!), whereas nonzero/0 (like 5/0) diverges to ±∞ (undefined).",
                "For lim(x → ∞) of rational polynomial, if top degree < bottom degree, limit is 0; if equal degrees, ratio of leading coefficients.",
                "Trig limit sin(kx)/x → k requires angle x strictly in RADIANS!",
              ),
            examTestAngles =
              listOf(
                "Evaluating lim(x → 2) (x² − 4)/(x² − x − 2) by double factorization.",
                "Finding lim(x → ∞) (6x² − 5x + 1)/(2x² + 3x − 7) cleanly by dividing by x².",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate the limit: lim (x → 2) (x² − 4) / (x² − x − 2).",
                  options = listOf("4/3", "0", "2", "Undefined"),
                  correctIndex = 0,
                  hint = "Direct x = 2 gives 0/0. Factor numerator (x − 2)(x + 2) and denominator (x − 2)(x + 1), then cancel (x − 2)!",
                  explanation =
                    "Factoring yields [(x − 2)(x + 2)] / [(x − 2)(x + 1)]. Cancelling (x − 2) for x ≠ 2 gives (x + 2)/(x + 1). Evaluating at x = 2 yields (2 + 2)/(2 + 1) = 4/3.",
                  optionExplanations =
                    listOf(
                      "Correct! Cancelling (x − 2) turns (x + 2)/(x + 1) at x = 2 into 4/3.",
                      "0 plugs x = 2 into the numerator only without handling the 0 denominator.",
                      "2 ignores the factored denominator (x + 1) = 3 or takes 4/2.",
                      "Undefined quits prematurely at 0/0 without cancelling the common factor (x − 2)!",
                    ),
                ),
                MicroDrill(
                  prompt = "Evaluate the limit at infinity: lim (x → ∞) (6x² − 5x + 1) / (2x² + 3x − 7).",
                  options = listOf("−1/7", "0", "3", "6"),
                  correctIndex = 2,
                  hint = "Divide EVERY term in numerator and denominator by the highest power x², then send 1/x → 0!",
                  explanation =
                    "Dividing top and bottom by x² gives (6 − 5/x + 1/x²) / (2 + 3/x − 7/x²). As x → ∞, all k/x and k/x² terms vanish to 0, leaving 6 / 2 = 3.",
                  optionExplanations =
                    listOf(
                      "−1/7 wrongly takes the ratio of trailing constant terms (limit as x → 0, not x → ∞!).",
                      "0 applies only when numerator degree is strictly smaller than denominator degree.",
                      "Correct! Leading x² terms have equal degree, so limit equals leading ratio 6/2 = 3.",
                      "6 ignores dividing by the denominator leading coefficient 2.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "First Principles, Power Rule & Rewriting Fractional/Negative Indices",
            explanation =
              "Differentiation measures instantaneous rate of change `dy/dx = lim(h → 0) [f(x + h) − f(x)] / h`, yielding three bedrock rules:\n\n" +
                "1. **Power Rule:** `d/dx(a xⁿ) = n · a xⁿ⁻¹` ('Bring down exponent `n` to multiply, then subtract `1` from exponent!').\n" +
                "2. **Constants & Linear Terms:** `d/dx(c) = 0` (horizontal flat line has zero tilt); `d/dx(kx) = k`.\n" +
                "3. **Mandatory Index Rewrite Before Differentiating:**\n" +
                "   • Convert denominators (`3/x² → 3x⁻²`) and roots (`4√x → 4x^(1/2)`).\n" +
                "   • For fractional powers like `x⁻²`, subtracting `1` goes MORE negative (`−2 − 1 = −3`), NOT `−1`!\n" +
                "   • Split single-term denominators first: `(2x³ − 6x)/x = 2x² − 6` ⇒ derivative `4x` immediately!",
            keyFormula =
              "\\frac{dy}{dx} = \\lim_{h\\to 0}\\frac{f(x+h)-f(x)}{h}   |   \\frac{d}{dx}(ax^n) = nax^{n-1}   |   \\frac{d}{dx}(c) = 0",
            examTip =
              "Never differentiate top and bottom of `(2x³ − 6x)/x` separately! Divide each top term by `x` FIRST (`2x² − 6`), or else apply Quotient Rule!",
            mechanismWhyHow =
              "Expanding (x + h)ⁿ by Binomial Theorem produces xⁿ + n xⁿ⁻¹ h + O(h²). Subtracting f(x) = xⁿ kills xⁿ; dividing by h cancels h on the second term while leaving h factors on all higher terms, which vanish cleanly as h → 0!",
            examIntelligence =
              "JAMB frequently traps students on `-2 - 1 = -3` (not `-1`) when differentiating `3/x²` and on splitting algebraic denominators cleanly.",
            recap = "Rewrite k/xⁿ = kx⁻ⁿ & √x = x^(1/2) FIRST; bring power down & subtract 1 (−2−1 = −3); constant → 0.",
            animationKey = "calc_power_rule_indices",
            keyDistinctions =
              listOf(
                "d/dx(x⁻²) = −2x⁻³ (exponent becomes MORE negative −3, never −1!).",
                "d/dx(π²) = 0 because π is a constant, NOT a variable x!",
                "Single-term denominator (A + B)/xⁿ splits easily into Ax⁻ⁿ + Bx⁻ⁿ — faster and less error-prone than Quotient Rule.",
              ),
            examTestAngles =
              listOf(
                "Differentiating y = 3/x² − 4√x + 7 cleanly via negative and fractional exponents.",
                "Simplifying (2x³ − 6x)/x before evaluating dy/dx at x = 2.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Differentiate y = 3/x² − 4√x + 7 with respect to x (for x > 0).",
                  options = listOf("−6/x³ − 2/√x", "−6/x − 2√x", "−6/x³ − 2/√x + 7", "6/x³ − 2/√x"),
                  correctIndex = 0,
                  hint = "Rewrite first: y = 3x⁻² − 4x^(1/2) + 7. Subtract 1 from BOTH −2 and +½!",
                  explanation =
                    "y = 3x⁻² − 4x^(1/2) + 7 ⇒ dy/dx = 3(−2)x⁻³ − 4(½)x^(−1/2) + 0 = −6x⁻³ − 2x^(−1/2) = −6/x³ − 2/√x.",
                  optionExplanations =
                    listOf(
                      "Correct! Powers −2 and ½ reduce to −3 and −½, and constant 7 differentiates to 0.",
                      "−6/x adds +1 instead of subtracting −1 from exponent −2 (−2 + 1 = −1 mistake!).",
                      "Keeping +7 forgets that every constant term has zero derivative.",
                      "6/x³ drops the minus sign from bringing down exponent −2.",
                    ),
                ),
                MicroDrill(
                  prompt = "Given y = (2x³ − 6x) / x for x ≠ 0, calculate the gradient dy/dx at x = 2.",
                  options = listOf("2", "4", "8", "12"),
                  correctIndex = 2,
                  hint = "Divide each numerator term by x first: y = 2x² − 6, THEN differentiate and substitute x = 2!",
                  explanation =
                    "Simplifying: y = 2x³/x − 6x/x = 2x² − 6. Differentiating: dy/dx = 4x. Evaluating at x = 2 gives 4(2) = 8.",
                  optionExplanations =
                    listOf(
                      "2 calculates y(2) = 8 − 6 = 2 instead of derivative gradient dy/dx!",
                      "4 omits multiplying by x = 2 inside dy/dx = 4x (or takes constant 4).",
                      "Correct! Simplified y = 2x² − 6 ⇒ dy/dx = 4x ⇒ at x = 2, gradient = 8.",
                      "12 forgets to divide by x first and evaluates 6x²/1 − 6? No, leaves extra factor.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Chain, Product, Quotient Rules & Trig / Exponential Derivatives",
            explanation =
              "Compound expressions combine nested functions, products, and quotients through three structural rules plus standard trig twins:\n\n" +
                "1. **Chain Rule (Nested Brackets):** `d/dx[f(g(x))] = f'(g(x)) · g'(x)` — differentiate outer shell, keep inner intact, then **MULTIPLY by inner derivative**!\n" +
                "   • Example: `d/dx[(2x − 3)⁴] = 4(2x − 3)³ × 2 = 8(2x − 3)³`.\n" +
                "2. **Product Rule (`u · v`):** `d/dx(u v) = u' v + u v'`.\n" +
                "3. **Quotient Rule (`u / v`):** `d/dx(u / v) = (v u' − u v') / v²` ('Bottom times Top' minus Top times Bottom', all over Bottom²!).\n" +
                "4. **Trig, Exp & Log Derivatives (`x` in radians!):**\n" +
                "   • `d/dx[sin(kx)] = +k cos(kx)`   |   `d/dx[cos(kx)] = −k sin(kx)`   |   `d/dx[tan(kx)] = k sec²(kx)`\n" +
                "   • `d/dx(e^(kx)) = k e^(kx)`   |   `d/dx(ln(kx)) = 1 / x`.",
            keyFormula =
              "(uv)' = u'v + uv'   |   \\left(\\frac{u}{v}\\right)' = \\frac{vu' - uv'}{v^2}   |   \\frac{d}{dx}\\cos(kx) = -k\\sin(kx)",
            examTip =
              "Notice EVERY trig function starting with letter **C** (`cos`, `cot`, `cosec`) produces a **NEGATIVE** derivative! And never skip multiplying by inner derivative `k`!",
            mechanismWhyHow =
              "In a rectangle of changing sides u(x) and v(x), increasing x by δx adds two side strips u·δv + v·δu plus tiny corner δu·δv (which vanishes as δx → 0), proving Product Rule (uv)' = u'v + uv' visually!",
            examIntelligence =
              "JAMB heavily tests Chain Rule `(ax+b)ⁿ`, `x cos(kx)` Product Rule, and `C-negative` trig signs; WAEC tests Quotient Rule `(ax+b)/(cx+d)` simplification.",
            recap = "Chain × inner derivative; Product u'v + uv'; Quotient (vu' − uv')/v²; C-trig derivatives go NEGATIVE!",
            animationKey = "calc_chain_product_quotient",
            keyDistinctions =
              listOf(
                "Quotient Rule MUST keep v u' − u v' (Denominator-first!) — reversing to u v' − v u' flips the entire answer sign!",
                "In Product Rule x cos(2x), BOTH x and cos(2x) depend on x, so you CANNOT hold x fixed and only differentiate cos(2x)!",
                "d/dx(ln(5x)) = 5/(5x) = 1/x — the inner scalar 5 cancels out!",
              ),
            examTestAngles =
              listOf(
                "Differentiating nested powers like y = (2x − 3)⁴ cleanly via Chain Rule.",
                "Combining Product Rule and trig Chain Rule on y = x cos(2x).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Using the Chain Rule, differentiate y = (2x − 3)⁴ with respect to x.",
                  options = listOf("4(2x − 3)³", "8(2x − 3)³", "2(2x − 3)³", "8(2x − 3)⁴"),
                  correctIndex = 1,
                  hint = "Bring outer power 4 down to (2x − 3)³, THEN multiply by inner derivative d/dx(2x − 3) = 2!",
                  explanation =
                    "Let u = 2x − 3 (du/dx = 2) and y = u⁴ (dy/du = 4u³). Chain Rule: dy/dx = 4(2x − 3)³ × 2 = 8(2x − 3)³.",
                  optionExplanations =
                    listOf(
                      "4(2x − 3)³ forgets to multiply by the inner derivative d/dx(2x − 3) = 2!",
                      "Correct! 4(2x − 3)³ × 2 = 8(2x − 3)³.",
                      "2(2x − 3)³ forgets the outer exponent multiplier 4.",
                      "8(2x − 3)⁴ forgets to reduce the outer exponent from 4 down to 3.",
                    ),
                ),
                MicroDrill(
                  prompt = "Find dy/dx for the product y = x cos(2x).",
                  options = listOf(
                    "cos(2x) − 2x sin(2x)",
                    "cos(2x) + 2x sin(2x)",
                    "−2 sin(2x)",
                    "cos(2x) − x sin(2x)",
                  ),
                  correctIndex = 0,
                  hint = "Set u = x (u' = 1) and v = cos(2x) (v' = −2 sin(2x)), then evaluate u'v + uv'!",
                  explanation =
                    "Product Rule: dy/dx = (1)·cos(2x) + x·(−2 sin(2x)) = cos(2x) − 2x sin(2x).",
                  optionExplanations =
                    listOf(
                      "Correct! u'v + uv' gives cos(2x) + x(−2 sin(2x)) = cos(2x) − 2x sin(2x).",
                      "cos(2x) + 2x sin(2x) omits the negative sign on d/dx(cos 2x) = −2 sin(2x).",
                      "−2 sin(2x) drops the product variable x completely.",
                      "cos(2x) − x sin(2x) drops the inner Chain multiplier 2 on cos(2x).",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Tangents, Normals, Monotonicity & Small Approximate Changes",
            explanation =
              "Evaluating `dy/dx` at coordinate `x₁` bridges Calculus straight back into Coordinate Geometry:\n\n" +
                "1. **Tangent & Normal Lines at `P(x₁, y₁)`:**\n" +
                "   • **Tangent Slope:** `m_tan = dy/dx` evaluated at `x = x₁` ⇒ Tangent: `y − y₁ = m_tan(x − x₁)`.\n" +
                "   • **Normal Slope:** Perpendicular to tangent ⇒ **m_norm = −1 / m_tan** (if `m_tan ≠ 0`).\n" +
                "   • **Parallel Check:** Find where tangent runs parallel to `ax + by = c` by solving `dy/dx = −a/b`.\n" +
                "2. **Increasing vs Decreasing Intervals:** Curve rises (`Increasing`) where `dy/dx > 0`, and falls (`Decreasing`) where `dy/dx < 0`.\n" +
                "3. **Linear Small-Change & Percentage Error Formula:**\n" +
                "   For tiny increment `δx`, **δy ≈ (dy/dx) · δx**. For power law `Q = k xⁿ`, percentage change scales linearly by exponent `n`:\n" +
                "   **(δQ / Q) × 100% ≈ n × (δx / x × 100%)**!",
            keyFormula =
              "m_{\\text{norm}} = -\\frac{1}{m_{\\text{tan}}}   |   \\delta y \\approx \\frac{dy}{dx}\\,\\delta x   |   \\frac{\\delta Q}{Q} \\approx n\\frac{\\delta x}{x}",
            examTip =
              "Always plug `x₁` back into the ORIGINAL curve `y(x₁)` to grab `y₁` BEFORE building a tangent or normal line — do NOT use `m` as `y₁`!",
            mechanismWhyHow =
              "Zooming closely onto any smooth differentiable curve at P makes the curve indistinguishable from its straight tangent line of gradient dy/dx, so tiny step δx produces vertical change δy ≈ (dy/dx)·δx.",
            examIntelligence =
              "WAEC frequently tests finding the Normal equation (watching `-1/m`!) and sphere/cube percentage error `δV/V ≈ 3 δr/r`.",
            recap = "m_norm = −1/m_tan; plug x₁ into original y for y₁; small % error in xⁿ scales by ×n!",
            animationKey = "calc_tangent_normal_approx",
            keyDistinctions =
              listOf(
                "Normal slope is −1/m_tan, NEVER +m_tan (which is the tangent) or −m_tan!",
                "To compute percentage error of Q = 4/3 π r³, constant 4/3 π cancels out completely in δQ/Q ≈ 3 δr/r.",
                "If a tangent is parallel to the x-axis (horizontal), solve dy/dx = 0; if perpendicular to y = mx + c, solve dy/dx = −1/m.",
              ),
            examTestAngles =
              listOf(
                "Deriving the NORMAL line to parabola y = x² − 3x + 4 at point P(2, 2).",
                "Computing approximate % increase in sphere volume V = (4/3)πr³ when radius increases by 2%.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the equation of the NORMAL to the curve y = x² − 3x + 4 at the point P(2, 2).",
                  options = listOf("x − y = 0", "x + y − 4 = 0", "x + y + 4 = 0", "2x − y − 2 = 0"),
                  correctIndex = 1,
                  hint = "Find m_tan = dy/dx at x = 2 first, then flip negative reciprocal m_norm = −1/m_tan through P(2, 2)!",
                  explanation =
                    "Differentiating: dy/dx = 2x − 3. At x = 2, m_tan = 2(2) − 3 = +1, so Normal gradient m_norm = −1/1 = −1. Passing through (2, 2): y − 2 = −1(x − 2) ⇒ y − 2 = −x + 2 ⇒ x + y − 4 = 0.",
                  optionExplanations =
                    listOf(
                      "x − y = 0 uses m_tan = +1 (which is the TANGENT at P, not the Normal!).",
                      "Correct! m_norm = −1 through P(2, 2) gives x + y − 4 = 0.",
                      "x + y + 4 = 0 makes a sign error when shifting −x + 2 + 2 to the left side.",
                      "2x − y − 2 = 0 uses slope 2 instead of evaluating 2x − 3 at x = 2.",
                    ),
                ),
                MicroDrill(
                  prompt = "The radius r of a spherical balloon increases by 2%. Using calculus small-change approximation, find the percentage increase in its volume V = (4/3)πr³.",
                  options = listOf("2%", "4%", "6%", "8%"),
                  correctIndex = 2,
                  hint = "dV/dr = 4πr², so fractional change δV / V ≈ (4πr² δr) / (4/3 πr³) = 3 (δr / r)!",
                  explanation =
                    "δV ≈ (dV/dr) δr = 4πr² δr. Dividing by V = (4/3)πr³ cancels 4π and leaves δV/V ≈ 3 (δr/r) = 3 × 2% = 6%.",
                  optionExplanations =
                    listOf(
                      "2% applies no scaling exponent (would apply only to circumference C = 2πr).",
                      "4% multiplies 2% by 2 (which applies to surface area A = 4πr², NOT volume!).",
                      "Correct! Cubic power 3 in V = (4/3)πr³ triples percentage change: 3 × 2% = 6%.",
                      "8% cubes 2% (2³) instead of multiplying by exponent 3.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Stationary Points, Second-Derivative Test & Optimization Problems",
            explanation =
              "Peaks and valleys occur where instantaneous tilt vanishes (`dy/dx = 0`), forming the heart of JAMB/WAEC Optimization:\n\n" +
                "1. **Locating Stationary Points:** Solve `dy/dx = 0` for `x`, and compute `y` for full coordinates `(x, y)`.\n" +
                "2. **Second-Derivative Test (`d²y/dx²`):**\n" +
                "   • **d²y/dx² < 0 ⇒ Local MAXIMUM** (concave down hill; slope falling from + through 0 to −).\n" +
                "   • **d²y/dx² > 0 ⇒ Local MINIMUM** (concave up valley; slope climbing from − through 0 to +).\n" +
                "   • **d²y/dx² = 0 ⇒ Inconclusive!** Test sign of `dy/dx` slightly left and right of `x`: if slope keeps same sign (e.g. `y = x³` at `0`: `+ → 0 → +`), it is a **Horizontal Point of Inflexion**!\n" +
                "3. **3-Step Constrained Optimization Protocol (Fences, Boxes & Cylinders):**\n" +
                "   • **Step 1:** Write constraint linking two variables (e.g. `2x + L = 40` along a brick wall, or `V = πr²h`).\n" +
                "   • **Step 2:** Substitute to reduce target quantity (`A` or `S`) into a **SINGLE variable**!\n" +
                "   • **Step 3:** Solve `dQ/dx = 0`, confirm sign of `d²Q/dx²`, and return the requested final measurement!",
            keyFormula =
              "\\frac{dy}{dx} = 0   \\bullet   \\frac{d^2y}{dx^2} < 0 \\implies \\text{Max (Hill)}   \\bullet   \\frac{d^2y}{dx^2} > 0 \\implies \\text{Min (Valley)}",
            examTip =
              "Read carefully whether the exam asks for the **value of x** where Max/Min occurs, the **Max/Min y-value**, or the **coordinates (x, y)**!",
            mechanismWhyHow =
              "At a smooth hilltop, as you move left-to-right across the summit, gradient starts uphill (+), flattens to 0 at the top, and drops downhill (−) — so the rate of change of gradient (d²y/dx²) is strictly NEGATIVE!",
            examIntelligence =
              "Both JAMB and WAEC love 3-sided wall fencing (`2x + L = P`, giving `L = 2x` instead of square!), open-box cut-squares, and closed/open cylindrical containers.",
            recap = "dy/dx = 0 locates turns; y'' < 0 Max / y'' > 0 Min; eliminate 2nd variable BEFORE differentiating optimization!",
            animationKey = "calc_extrema_optimization",
            keyDistinctions =
              listOf(
                "d²y/dx² > 0 is MINIMUM (never Maximum!), and d²y/dx² < 0 is MAXIMUM.",
                "When y'' = 0 at dy/dx = 0 (e.g. y = x³ at x = 0), never assume max/min — check dy/dx sign on both sides.",
                "A 3-sided fence against an existing wall maximizes Area at L = 2x (rectangle, NOT square x = L!).",
              ),
            examTestAngles =
              listOf(
                "Locating and classifying BOTH turning points of cubic y = x³ − 3x² + 4.",
                "Maximizing area of a 3-sided rectangular pen along a wall using 40 m of wire mesh.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find and classify the stationary points of the cubic curve y = x³ − 3x² + 4.",
                  options = listOf(
                    "Max at (0, 4), Min at (2, 0)",
                    "Min at (0, 4), Max at (2, 0)",
                    "Max at (0, 0), Min at (2, 4)",
                    "Inflexion only at (1, 2)",
                  ),
                  correctIndex = 0,
                  hint = "Set dy/dx = 3x² − 6x = 0 to get x = 0 and x = 2, then test signs in d²y/dx² = 6x − 6!",
                  explanation =
                    "dy/dx = 3x(x − 2) = 0 ⇒ x = 0, 2. Second derivative y'' = 6x − 6: at x = 0, y'' = −6 < 0 ⇒ Max at (0, 4); at x = 2, y'' = +6 > 0 ⇒ Min at (2, 0).",
                  optionExplanations =
                    listOf(
                      "Correct! y''(0) = −6 < 0 gives Max (0, 4), and y''(2) = +6 > 0 gives Min (2, 0).",
                      "Swaps Maximum and Minimum by misreading d²y/dx² < 0 vs > 0!",
                      "Evaluates coordinates incorrectly (forgets +4 constant when computing y(0)).",
                      "(1, 2) is where d²y/dx² = 0 (inflection), NOT where gradient dy/dx = 0!",
                    ),
                ),
                MicroDrill(
                  prompt = "A farmer uses 40 m of wire fencing to enclose a rectangular garden along an existing brick wall (so wire spans 3 sides: two widths x and one length L). Find the maximum possible area.",
                  options = listOf("100 m²", "150 m²", "200 m²", "400 m²"),
                  correctIndex = 2,
                  hint = "Constraint: 2x + L = 40 ⇒ L = 40 − 2x. Maximize A(x) = x(40 − 2x) = 40x − 2x²!",
                  explanation =
                    "A(x) = 40x − 2x² ⇒ dA/dx = 40 − 4x = 0 ⇒ x = 10 m (checked d²A/dx² = −4 < 0 Max). Then L = 40 − 2(10) = 20 m ⇒ Max Area = 10 × 20 = 200 m².",
                  optionExplanations =
                    listOf(
                      "100 m² assumes all 4 sides need wire (2x + 2L = 40 ⇒ 10×10 square), ignoring the free brick wall!",
                      "150 m² uses suboptimal side dimensions (e.g. 5×30 or 15×10).",
                      "Correct! 3-sided optimum sets x = 10 m, L = 20 m ⇒ Area = 200 m².",
                      "400 m² skips dividing 40 by 4 and multiplies 20 × 20 directly.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Indefinite Integration (∫), Reverse Trig/Chain Rules & Finding +C",
            explanation =
              "Integration is exact anti-differentiation — running derivative rules backward while restoring the lost constant `+ C`:\n\n" +
                "1. **Integral Power Rule (`n ≠ −1`):** `∫ a xⁿ dx = a xⁿ⁺¹ / (n + 1) + C` ('Add 1 to power, divide by new power!').\n" +
                "   • **Special Case `n = −1`:** `∫ (1 / x) dx = ln|x| + C` (Power Rule would divide by `0`!).\n" +
                "2. **Rewrite Fractions & Brackets Before Integrating:** Split `(x³ + 4)/x² = x + 4x⁻²`, or expand `(2x + 1)²` first!\n" +
                "3. **Linear-Bracket & Trig Reverse Rules (DIVIDE by inner `k`!):**\n" +
                "   • `∫ (ax + b)ⁿ dx = (ax + b)ⁿ⁺¹ / [a(n + 1)] + C`\n" +
                "   • `∫ cos(kx) dx = +(1/k) sin(kx) + C`   |   `∫ sin(kx) dx = −(1/k) cos(kx) + C`\n" +
                "   • `∫ e^(kx) dx = (1/k) e^(kx) + C`\n" +
                "4. **Recovering `+ C`:** Plug a given coordinate `(x₁, y₁)` immediately into `y = F(x) + C` to lock the unique curve!",
            keyFormula =
              "\\int ax^n\\,dx = \\frac{ax^{n+1}}{n+1}+C\\;(n\\neq -1)   |   \\int \\cos(kx)\\,dx = \\frac{1}{k}\\sin(kx)+C   |   \\int \\sin(kx)\\,dx = -\\frac{1}{k}\\cos(kx)+C",
            examTip =
              "Notice the sign flip trap: Differentiating `sin → +cos`, whereas **Integrating `sin → −cos`** and **`cos → +sin`**! And integrating **DIVIDES** by `k` (differentiating multiplies by `k`)!",
            mechanismWhyHow =
              "Because d/dx(x³ + 5) = 3x² and d/dx(x³ − 99) = 3x² give the identical slope 3x², differentiating erases vertical constant height — so reversing it requires arbitrary constant +C until a boundary point (x₁, y₁) pins the height down.",
            examIntelligence =
              "JAMB loves trig integral `∫ cos(2x) dx` signs/fractions and integrating `4/x²` (`+4/x` after `-4 x⁻¹ / -1`); WAEC always tests finding `+C` from a point `(1, 3)`.",
            recap = "Add 1 & divide; divide by inner k; ∫sin(kx) = −(1/k)cos(kx); solve +C from (x₁, y₁).",
            animationKey = "calc_indefinite_integral_plus_c",
            keyDistinctions =
              listOf(
                "∫ (4/x²) dx = ∫ 4x⁻² dx = 4x⁻¹/(−1) + C = −4/x + C (watch subtracting negatives carefully when sign precedes it!).",
                "∫ sin(kx) dx carries a MINUS sign (−1/k cos kx), whereas ∫ cos(kx) dx is POSITIVE (+1/k sin kx).",
                "Never set C equal to y₁ without substituting x₁ into F(x₁) + C = y₁ first!",
              ),
            examTestAngles =
              listOf(
                "Integrating ∫ (6x² − 4/x² + cos 2x) dx term-by-term with exact signs and fractions.",
                "Recovering curve equation from dy/dx = 3x² − 4x passing through (1, 3).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate the indefinite integral: ∫ (6x² − 4/x² + cos 2x) dx.",
                  options = listOf(
                    "2x³ + 4/x + ½ sin(2x) + C",
                    "2x³ − 4/x + ½ sin(2x) + C",
                    "2x³ + 4/x − ½ sin(2x) + C",
                    "12x + 8/x³ − 2 sin(2x) + C",
                  ),
                  correctIndex = 0,
                  hint = "Integrate −4x⁻² as −4(x⁻¹ / −1) = +4/x, and remember ∫ cos(2x) dx = +½ sin(2x)!",
                  explanation =
                    "Term-by-term: ∫6x² dx = 6x³/3 = 2x³; ∫−4x⁻² dx = −4x⁻¹/(−1) = +4/x; ∫cos(2x) dx = +½ sin(2x). Adding +C yields 2x³ + 4/x + ½ sin(2x) + C.",
                  optionExplanations =
                    listOf(
                      "Correct! Dividing by (−1) turns −4/x² into +4/x, and ∫cos(2x) = +½ sin(2x).",
                      "−4/x forgets that exponent −1 in the denominator flips the sign of −4 into +4!",
                      "−½ sin(2x) puts a false minus sign on the integral of +cos(2x).",
                      "12x + 8/x³ − 2 sin(2x) differentiates the expression instead of integrating it!",
                    ),
                ),
                MicroDrill(
                  prompt = "A curve satisfies dy/dx = 3x² − 4x and passes through the point (1, 3). Find the equation of the curve.",
                  options = listOf(
                    "y = x³ − 2x² + 4",
                    "y = x³ − 2x² + 3",
                    "y = x³ − 4x² + 6",
                    "y = 6x − 4",
                  ),
                  correctIndex = 0,
                  hint = "Integrate first to obtain y = x³ − 2x² + C, then substitute x = 1, y = 3 to solve for C!",
                  explanation =
                    "y = ∫(3x² − 4x) dx = x³ − 2x² + C. Setting y = 3 at x = 1: 3 = 1³ − 2(1)² + C ⇒ 3 = −1 + C ⇒ C = 4 ⇒ y = x³ − 2x² + 4.",
                  optionExplanations =
                    listOf(
                      "Correct! y = x³ − 2x² + C with (1, 3) gives −1 + C = 3 ⇒ C = 4.",
                      "Plugs y = 3 directly as +C without evaluating 1 − 2 = −1 first!",
                      "Forgets to divide −4x² by new exponent 2 when integrating −4x.",
                      "6x − 4 computes the second derivative d²y/dx² instead of integrating!",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Definite Integrals, Signed vs Unsigned Area, Two Curves & Kinematics",
            explanation =
              "Definite integration turns anti-derivatives into exact bounded geometric areas and physics motion quantities:\n\n" +
                "1. **Definite Evaluation (`F(b) − F(a)`):** Notice `+C` cancels out identically between limits `a` and `b`.\n" +
                "2. **CRITICAL BELOW-AXIS AREA GUARDRAIL:**\n" +
                "   • A raw integral `∫[a,b] f(x) dx` adds regions ABOVE the x-axis as **(+)** and regions BELOW as **(−)**!\n" +
                "   • When asked for **TOTAL ENCLOSED AREA** on `[a, b]`, ALWAYS check if `f(x) = 0` inside `(a, b)`, split at the root `r`, and sum **|∫[a,r]| + |∫[r,b]|**!\n" +
                "3. **Area Trapped Between Two Curves:** Solve `y₁ = y₂` for intersections `a, b`, check which curve stays on top, then compute **∫[a, b] (y_upper − y_lower) dx**.\n" +
                "4. **Rectilinear Kinematics Cycle:**\n" +
                "   • Differentiating moves down: `s(t) → v = ds/dt → a = dv/dt`.\n" +
                "   • Integrating moves up (with initial conditions): `v(t) = ∫ a dt`, `s(t) = ∫ v dt`.",
            keyFormula =
              "\\int_a^b f(x)\\,dx = F(b) - F(a)   |   \\text{Area} = \\int_a^b (y_{\\text{top}} - y_{\\text{bot}})\\,dx   |   v = \\frac{ds}{dt},\\; a = \\frac{dv}{dt}",
            examTip =
              "Before taking ANY total area from `x = a` to `x = b`, quickly test whether `y` changes sign inside `(a, b)`! E.g. `y = x² − 4` crosses `0` at `x = 2`!",
            mechanismWhyHow =
              "Slicing the region from x = a to b into thin vertical rectangles of height y and width dx sums area ≈ ∑ y·dx → ∫ y dx; whenever y < 0 (below the axis), rectangle height y evaluates negative, requiring |...| splitting for physical area.",
            examIntelligence =
              "WAEC Paper 2 awards big marks for curve-between-line areas (like `y = 4x − x²` and `y = x`) and splitting below-axis areas; JAMB tests rectilinear `v(t) → a(t)` & `s(t)` together.",
            recap = "Split areas across roots where y = 0; Area between curves = ∫(Upper − Lower); Kinematics s ↔ v ↔ a.",
            animationKey = "calc_definite_area_kinematics",
            keyDistinctions =
              listOf(
                "Total geometric area on [0, 3] for y = x² − 4 is 16/3 + 7/3 = 23/3, NOT raw signed integral |−3| = 3!",
                "For area between curves y_top and y_bot, integrate (y_top − y_bot) — never integrate only y_top to the x-axis.",
                "In kinematics, velocity = 0 does NOT mean acceleration = 0 (at peak throw height, v = 0 while a = −g ≠ 0!).",
              ),
            examTestAngles =
              listOf(
                "Computing total unsigned area enclosed by y = x² − 4 and x-axis from x = 0 to x = 3 (split at x = 2!).",
                "Finding acceleration a(3) and displacement s(2) given v(t) = 3t² − 12t + 9 and s(0) = 5.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the TOTAL unsigned geometric area bounded between the curve y = x² − 4, the x-axis, and the lines x = 0 and x = 3.",
                  options = listOf("3 sq. units", "23/3 sq. units", "16/3 sq. units", "9/3 sq. units"),
                  correctIndex = 1,
                  hint = "y = x² − 4 crosses the x-axis at x = 2 inside [0, 3]! Split into negative piece [0, 2] and positive piece [2, 3], then add magnitudes!",
                  explanation =
                    "Antiderivative F(x) = x³/3 − 4x. On [0, 2] (below axis): F(2) − F(0) = (8/3 − 8) = −16/3 ⇒ Area₁ = 16/3. On [2, 3] (above axis): F(3) − F(2) = (9 − 12) − (−16/3) = −3 + 16/3 = +7/3. Total geometric area = 16/3 + 7/3 = 23/3 sq. units!",
                  optionExplanations =
                    listOf(
                      "3 sq. units (= |−3|) evaluates one unsplit raw integral F(3) − F(0), allowing negative below-axis area to cancel the positive piece!",
                      "Correct! Splitting at x-intercept x = 2 sums 16/3 + 7/3 = 23/3 square units.",
                      "16/3 sq. units computes ONLY the below-axis portion on [0, 2].",
                      "9/3 (= 3) also comes from failing to split at x = 2.",
                    ),
                ),
                MicroDrill(
                  prompt = "A particle moves with velocity v(t) = 3t² − 12t + 9 m/s from initial position s(0) = 5 m. Find its acceleration at t = 3 s and its displacement at t = 2 s.",
                  options = listOf(
                    "a = 6 m/s², s = 7 m",
                    "a = 6 m/s², s = 2 m",
                    "a = 0 m/s², s = 7 m",
                    "a = 18 m/s², s = 5 m",
                  ),
                  correctIndex = 0,
                  hint = "a(t) = dv/dt = 6t − 12; s(t) = ∫ v(t) dt + C where s(0) = 5 ⇒ C = 5!",
                  explanation =
                    "Differentiating: a(t) = 6t − 12 ⇒ a(3) = 18 − 12 = 6 m/s². Integrating: s(t) = t³ − 6t² + 9t + C; since s(0) = 5, C = 5 ⇒ s(2) = 8 − 24 + 18 + 5 = 7 m.",
                  optionExplanations =
                    listOf(
                      "Correct! a(3) = 6 m/s² and s(2) = (8 − 24 + 18) + 5 = 7 m.",
                      "s = 2 m omits initial position C = s(0) = 5 m when integrating velocity!",
                      "a = 0 checks v(3) = 0 (speed!) instead of acceleration a(3) = dv/dt = 6 m/s².",
                      "s = 5 m uses t = 0 initial position without integrating over 0..2 s.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic13CalculusPractice.workedExamples,
      guidedPractice = MathTopic13CalculusPractice.guidedPractice,
      scenarios = MathTopic13CalculusPractice.scenarios,
      misconceptions = MathTopic13CalculusPractice.misconceptions,
      labType = PracticalLabType.COORDINATE_CALCULUS_LAB,
      labBrief =
        "Explore the 3-mode Calculus Lab: slide x₀ along y = ax² + bx + c to trace tangent slope dy/dx & shaded area ∫y dx, optimize a 3-sided perimeter farm pen, and inspect s ↔ v ↔ a kinematics curves.",
      masteryProject = MathTopic13CalculusPractice.masteryProject,
      cheatSheet = MathTopic13CalculusPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Desmos Derivative Tangent & Integral Area Plotter",
            provider = "Desmos",
            kind = "Interactive Graphing Tool",
            url = "https://www.desmos.com/calculator",
            description = "Plot curves alongside d/dx tangent lines, second derivatives, and definite shaded integrals.",
          ),
          VerifiedExternalResource(
            title = "GeoGebra Differential & Integral Calculus Explorer",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Inspect secant-to-tangent limit convergence and area between intersecting curves interactively.",
          ),
          VerifiedExternalResource(
            title = "Differential & Integral Calculus Core",
            provider = "Khan Academy",
            kind = "Concept & Practice Guide",
            url = "https://www.khanacademy.org/math/calculus-1",
            description = "Step-by-step practice on limits, Chain/Product/Quotient rules, optimization, and definite integrals.",
          ),
        ),
      exercises = MathTopic13CalculusPractice.exercises,
    )
}
