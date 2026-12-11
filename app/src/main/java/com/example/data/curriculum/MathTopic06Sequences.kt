package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 06:
 * Sequences (AP & GP), Convergent Infinite Series, Sigma Notation & Binary Operations (Mathematics Module 02).
 * Mapped explicitly to JAMB UTME Sec. 2.5 & 2.7 and WAEC WASSCE General Mathematics Sec. A/B.
 */
object MathTopic06Sequences {

  val lesson: Lesson =
    Lesson(
      id = "math_06_sequences_binary",
      moduleId = "math_mod_2",
      subjectId = "mathematics",
      title = "Sequences (AP & GP) and Binary Operations",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 2.5 & 2.7 • WAEC Sec. A/B Progressions, Sigma & Binary Operations",
      prerequisites =
        listOf(
          "Linear equation solving, simultaneous elimination, and basic exponent laws",
          "Substitution into quadratic identities and inequalities from Topics 04–05",
        ),
      dependencySummary =
        "Directly supports financial compound depreciation/interest models, Calculus infinite Taylor series & recurrence approximations, Physics rebound decay energy calculations, and University Abstract Algebra group structures.",
      learningOutcomes =
        listOf(
          "Determine nth terms Tₙ = a + (n − 1)d, inclusive term counts, and consecutive middle terms of Arithmetic Progressions (AP).",
          "Evaluate AP partial sums Sₙ cleanly and extract any single term Tₙ = Sₙ − Sₙ₋₁ directly from an algebraic sum formula.",
          "Solve Geometric Progression (GP) problems using division ratio elimination (T_p / T_q = r^(p−q)) including negative ratio roots (±r) and geometric means.",
          "Test GP convergence (|r| < 1), compute Sum to Infinity S∞ = a/(1 − r), and solve bouncing-ball double-rebound total distance and recurring decimal problems.",
          "Evaluate mixed AP–GP bridge conditions and non-zero-start Sigma notations ∑_{k=m}^{N} using Top − Bottom + 1 term counting.",
          "Audit binary operations (*) and Cayley tables for closure, commutativity, associativity, universal identity e (a * e = a), inverses a⁻¹, and table equations.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 2.5 (Progressions: AP, GP, Means, S∞) & Sec. 2.7 (Binary Operations: Closure, Properties, Identity, Inverse)",
          waecSection = "WAEC WASSCE General Mathematics Sec. A/B (Sequences & Series: AP, GP, Sigma & Algebraic Binary Operations / Cayley Tables)",
          jambObjectives =
            listOf(
              "Compute nth terms, means, partial sums Sₙ, and Sum to Infinity S∞ = a/(1 − r) for |r| < 1.",
              "Solve word problems on salary increments, compound depreciation, and infinite bouncing-ball travel distance.",
              "Verify closure, commutativity, associativity, identity element e, and inverse element a⁻¹ for custom algebraic binary rules (*).",
              "Determine elements, inverses, and unknown x solutions directly from modular or symbolic Cayley tables.",
            ),
          waecObjectives =
            listOf(
              "Derive and apply simultaneous linear equations in (a, d) for AP and ratio division equations in (a, r) for GP.",
              "Recover single sequence terms Tₙ via Tₙ = Sₙ − Sₙ₋₁ and analyze AP/GP combined consecutive-term relations.",
              "Prove or disprove commutativity and associativity rigorously (algebraically and via explicit numeric counterexamples) in Paper 2 theory.",
              "Determine universal identity e (independent of operands) and state excluded domain elements lacking inverses.",
            ),
          overlapSummary =
            "Both syllabuses heavily examine Tₙ and Sₙ formulas for AP/GP, convergent infinite GP condition |r| < 1 with S∞ = a/(1 − r), consecutive AP (2T₂ = T₁ + T₃) and GP (T₂² = T₁T₃) bridges, algebraic binary operations finding identity e BEFORE inverse a⁻¹, and Cayley table completion/equations.",
          jambSpecificFocus =
            "High-speed non-adjacent AP steps d = (T_p − T_q)/(p − q), bouncing-ball shortcut H(1+r)/(1−r), recognizing non-standard identities (e ≠ 0), and single-step counterexamples eliminating wrong operation properties.",
          waecSpecificFocus =
            "Full Paper 2 simultaneous proof working for AP/GP unknowns, double-sided identity verification (a * e = e * a = a) for non-commutative rules, explicit exclusion notes (e.g., x ≠ 1 has inverse; x = 1 has none), and full Cayley table justifications.",
          waecPracticalFocus =
            "Precision & Boundary Discipline: Always verify |r| < 1 strictly before invoking S∞; NEVER subtract GP terms (divide T_p/T_q!); always add +1 when counting inclusive terms (N − m + 1); ALWAYS compute binary identity e BEFORE solving for any inverse a⁻¹!",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Sections 2.5 & 2.7: Progressions & Binary Operations)",
              "WAEC WASSCE General Mathematics Syllabus (Section A/B: Sequences, Series & Binary Operations)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "MAN Senior Secondary Mathematics & Tuttuh-Adegun — Further Mathematics Book 1",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Arithmetic Progression (AP)",
            definition = "Sequence where each consecutive term shifts by adding constant common difference d: Tₙ = a + (n − 1)d.",
            simpleMeaning = "Steady adding or subtracting (+d) step-by-step on every single turn.",
            examUsage = "Use d = (T_p − T_q)/(p − q) immediately when given two distant terms!",
          ),
          VocabularyEntry(
            term = "Arithmetic Mean",
            definition = "Middle value M = (p + q)/2 ensuring p, M, q share an equal difference d (satisfying 2T₂ = T₁ + T₃).",
            simpleMeaning = "Simply the ordinary halfway average of the outer two terms!",
            examUsage = "Set 2(Middle) = First + Third to solve unknown algebraic AP terms in seconds.",
          ),
          VocabularyEntry(
            term = "Geometric Progression (GP)",
            definition = "Sequence where each consecutive term multiplies by constant common ratio r: Tₙ = ar^(n−1).",
            simpleMeaning = "Steady multiplying or dividing (×r) at every step instead of adding.",
            examUsage = "ALWAYS divide T_p / T_q = r^(p−q); watch ±r when (p − q) is even!",
          ),
          VocabularyEntry(
            term = "Sum to Infinity (S∞)",
            definition = "Finite limiting sum a / (1 − r) of an infinite GP guaranteed to exist strictly when −1 < r < 1 (|r| < 1).",
            simpleMeaning = "Shrinking fractional terms get tiny so fast that adding them forever hits a fixed ceiling!",
            examUsage = "Check |r| < 1 first! If r = 2 or r = −1, S∞ does NOT exist (diverges).",
          ),
          VocabularyEntry(
            term = "Partial-Sum Term Recovery (Tₙ = Sₙ − Sₙ₋₁)",
            definition = "Universal identity recovering the isolated n-th term of ANY series from consecutive cumulative totals Sₙ and Sₙ₋₁ (with T₁ = S₁).",
            simpleMeaning = "Total after Day n minus Total after Day (n − 1) leaves ONLY Day n!",
            examUsage = "Standard WAEC trick whenever a question gives an algebraic formula for Sₙ instead of Tₙ.",
          ),
          VocabularyEntry(
            term = "Binary Operation (*)",
            definition = "Well-defined rule mapping every ordered pair (a, b) from set S into a single unique output a * b.",
            simpleMeaning = "A custom machine taking two numbers (left first, right second) and outputting one answer.",
            examUsage = "Test Closure (inside S?), Commutative (a*b = b*a?), and Associative ((a*b)*c = a*(b*c)?).",
          ),
          VocabularyEntry(
            term = "Identity Element (e)",
            definition = "Unique constant element inside set S leaving every element a completely unchanged: a * e = a AND e * a = a.",
            simpleMeaning = "The 'do-nothing' neutral number under * (MUST be a fixed constant free of 'a'!).",
            examUsage = "Solve a * e = a FIRST before touching any inverse; e = −3 for x+y+3, e = 2 for xy/2!",
          ),
          VocabularyEntry(
            term = "Inverse Element (a⁻¹) & Cayley Table",
            definition = "Partner element a⁻¹ returning exact identity (a * a⁻¹ = e = a⁻¹ * a); displayed neatly across rows/columns of a Cayley grid.",
            simpleMeaning = "The 'undo' partner bringing you back to identity e.",
            examUsage = "Symmetry across the main top-left→bottom-right diagonal proves commutativity visually!",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Arithmetic Progressions (AP): Common Difference d, Tₙ & Inclusive Counting",
            explanation =
              "An Arithmetic Progression (AP) advances by ADDING a fixed constant difference `d = T₂ − T₁` at every single step: `a, a + d, a + 2d, ...`. Because term 1 needs zero copies of `d`, the n-th term is always `Tₙ = a + (n − 1)d` — notice `(n − 1)`, NOT `n`!\n\n" +
                "• **Speed Jump Rule**: Given ANY two non-adjacent terms `T_p` and `T_q`, subtract them directly (`T_p − T_q = (p − q)d`) to extract `d = (T_p − T_q)/(p − q)` without writing simultaneous equations.\n" +
                "• **Inclusive Counting Trap**: Asking 'How many terms are in 17, 21, 25, ..., 81?' is NOT `(81 − 17)/4 = 16`! Divide to find 16 steps/gaps, then ADD 1 for both boundary endpoints: `n = ((L − First)/d) + 1 = 17` terms.\n" +
                "• **Three Consecutive Terms**: Whenever algebraic expressions `A, B, C` form consecutive AP terms, their step gaps match: `B − A = C − B ⇒ 2B = A + C`!",
            keyFormula = "T_n = a + (n - 1)d \\quad | \\quad d = \\frac{T_p - T_q}{p - q} \\quad | \\quad n_{\\text{inclusive}} = \\frac{L - a}{d} + 1 \\quad | \\quad 2T_2 = T_1 + T_3",
            mechanismWhyHow =
              "Why (n − 1) instead of n? Counting n fence posts from Term 1 to Term n spans exactly (n − 1) equal jumps of length d: a + (n − 1)d. Conversely, dividing distance (L − a) by d counts only gaps, so always add +1 to recover the post count!",
            examTip =
              "When WAEC/JAMB asks 'Which term of 85, 81, 77, ... is first negative?', set a + (n − 1)d < 0 and take the NEXT integer UP!",
            animationKey = "ap_step_ladder",
            keyDistinctions =
              listOf(
                "Increasing AP (d > 0) vs Decreasing AP (d < 0, e.g., 20, 17, 14 has d = −3, NEVER +3!) vs Constant AP (d = 0).",
                "AP terms step additively (NEXT − PREVIOUS = T₂ − T₁ = d); never compute T₁ − T₂ backwards or divide AP terms.",
                "Never drop '+ 1' when counting inclusive integers or sequence terms between First and Last.",
              ),
            examTestAngles =
              listOf(
                "Finding T_n or d from two distant terms T_4 and T_9 without solving messy simultaneous equations",
                "Solving algebraic unknown x in three consecutive AP terms via 2T₂ = T₁ + T₃",
                "Counting how many multiples of k lie strictly or inclusively between A and B",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find how many terms are in the decreasing Arithmetic Progression: 50, 46, 42, ..., 6.",
                  options = listOf("12 terms", "11 terms", "13 terms", "10 terms"),
                  correctIndex = 0,
                  hint = "Read d = 46 − 50 = −4 carefully, then use n = ((6 − 50)/(−4)) + 1 (always add +1 for endpoints!).",
                  explanation = "Using Tₙ = 50 + (n − 1)(−4) = 6 gives −4(n − 1) = −44 ⇒ n − 1 = 11 ⇒ n = 12 inclusive terms.",
                  optionExplanations =
                    listOf(
                      "Correct! 44 / 4 = 11 step gaps plus 1 starting term gives 12 terms total!",
                      "Incorrect — computes (50 − 6)/4 = 11 gaps without adding +1 for the boundary endpoint.",
                      "Incorrect — shifts by two endpoints instead of one.",
                      "Incorrect — miscalculates 44 ÷ 4.",
                    ),
                ),
                MicroDrill(
                  prompt = "If (2k − 1), (3k + 2), and (6k − 1) are three consecutive terms of an AP, calculate k.",
                  options = listOf("k = 3", "k = 2", "k = 4", "k = −3"),
                  correctIndex = 0,
                  hint = "Apply 2(Middle) = First + Third: 2(3k + 2) = (2k − 1) + (6k − 1).",
                  explanation = "6k + 4 = 8k − 2 ⇒ 6 = 2k ⇒ k = 3 (producing AP: 5, 11, 17 with d = +6).",
                  optionExplanations =
                    listOf(
                      "Correct! Checking k = 3 gives 5, 11, 17 — equal step +6!",
                      "Incorrect — testing k = 2 yields 3, 8, 11 (differences +5 and +3 fail!).",
                      "Incorrect — leaves sign error on −1 + (−1) = −2.",
                      "Incorrect — reverses signs solving 6k − 8k = −2 − 4.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "AP Partial Sums (Sₙ), Symmetry Pairing & Recovering Tₙ = Sₙ − Sₙ₋₁",
            explanation =
              "Carl Gauss summed `1 + 2 + ... + 100` in seconds by pairing First + Last repeatedly: `(1 + 100)`, `(2 + 99)`, ... yielding `n/2` identical pairs!\n\n" +
                "• **Two AP Sum Formulas**: (1) When Last term `L` is known: `Sₙ = (n/2)(a + L)`; (2) Coefficient form: `Sₙ = (n/2)[2a + (n − 1)d]`.\n" +
                "• **Golden Term-Recovery Rule**: Because `Sₙ = T₁ + ... + Tₙ₋₁ + Tₙ` and `Sₙ₋₁ = T₁ + ... + Tₙ₋₁`, subtracting cancels all prior terms cleanly, leaving the universal theorem for ANY series: **`Tₙ = Sₙ − Sₙ₋₁`** (for `n ≥ 2`), with **`T₁ = S₁`**!\n" +
                "• **Recognizing APs from Sₙ**: Expanding `Sₙ` yields `(d/2)n² + (a − d/2)n` — any quadratic `An² + Bn` without a constant term defines an AP with `d = 2A`!",
            keyFormula = "S_n = \\frac{n}{2}(a + L) = \\frac{n}{2}[2a + (n-1)d] \\quad | \\quad T_n = S_n - S_{n-1},\\; T_1 = S_1",
            mechanismWhyHow =
              "Why does Sₙ − Sₙ₋₁ isolate Tₙ for EVERY sequence (AP, GP, or custom)? Sₙ sums Positions 1 through n while Sₙ₋₁ sums Positions 1 through (n − 1); their difference leaves solely Position n!",
            examTip =
              "If a problem says 'Sum of first n terms is 2n² + 3n', compute T₅ fast in 5 seconds via S₅ − S₄ instead of solving for a and d first! Never plug n = 5 into Sₙ and announce that as T₅!",
            animationKey = "ap_gauss_pairing",
            keyDistinctions =
              listOf(
                "Sₙ = Total cumulative sum of ALL first n terms vs Tₙ = ONE isolated value sitting at position n!",
                "Never replace (n − 1)d by nd inside Sₙ = (n/2)[2a + (n − 1)d].",
                "If Sₙ = An² + Bn + C carries a non-zero constant C, Tₙ = Sₙ − Sₙ₋₁ applies for n ≥ 2 while T₁ = S₁ specifically!",
              ),
            examTestAngles =
              listOf(
                "Salary or step savings multi-year cumulative AP sum Sₙ",
                "Recovering T_n or common difference d from an algebraic Sₙ = An² + Bn expression",
                "Finding minimum n required for cumulative Sₙ to exceed a target threshold or maximize positive sum",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A technician earns NGN 150,000 in Year 1 and receives an annual increment of NGN 20,000 each year. What cumulative salary has she earned in 6 years?",
                  options = listOf("NGN 1,200,000", "NGN 1,020,000", "NGN 1,500,000", "NGN 900,000"),
                  correctIndex = 0,
                  hint = "Use S₆ = (6/2)[2(150,000) + (6 − 1)(20,000)].",
                  explanation = "S₆ = 3[300,000 + 5(20,000)] = 3[300,000 + 100,000] = 3 × 400,000 = NGN 1,200,000.",
                  optionExplanations =
                    listOf(
                      "Correct! Year 6 pays NGN 250,000; average NGN 200,000 × 6 years = NGN 1,200,000!",
                      "Incorrect — skips multiplying the increment by (n − 1) cleanly or stops at Year 5.",
                      "Incorrect — mistakes Year 6 single salary (250,000 × 6) for average salary.",
                      "Incorrect — computes 6 × baseline 150,000 ignoring all annual raises.",
                    ),
                ),
                MicroDrill(
                  prompt = "The sum of the first n terms of an AP is given by Sₙ = 3n² − 2n. What is the 4th term T₄?",
                  options = listOf("19", "40", "21", "13"),
                  correctIndex = 0,
                  hint = "Use T₄ = S₄ − S₃ (do NOT output S₄ alone!).",
                  explanation = "S₄ = 3(16) − 8 = 40 and S₃ = 3(9) − 6 = 21 ⇒ T₄ = 40 − 21 = 19.",
                  optionExplanations =
                    listOf(
                      "Correct! T₄ = S₄ − S₃ = 40 − 21 = 19!",
                      "Incorrect — outputs total cumulative sum S₄ = 40 instead of isolated term T₄.",
                      "Incorrect — stops at computing S₃ = 21.",
                      "Incorrect — evaluates T₃ (21 − 8 = 13) instead of T₄.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Geometric Progressions (GP): Common Ratio r, Division Elimination & Means",
            explanation =
              "A Geometric Progression (GP) advances by MULTIPLYING by a fixed non-zero common ratio `r = T₂ / T₁ = T_{k+1} / T_k`: `a, ar, ar², ...`. Thus the n-th term is `Tₙ = ar^(n−1)`.\n\n" +
                "• **Ratio Division Rule (NEVER Subtract!)**: Given `T_p` and `T_q`, DIVIDE them so `'a'` cancels cleanly: `T_p / T_q = r^(p−q)`.\n" +
                "• **Even-Power Sign Trap**: If `T₄ / T₂ = r² = 9`, BOTH `r = +3` AND `r = −3` satisfy the algebra (forming alternating GP `2, −6, 18, −54`)! Only reject `−r` when 'positive terms' is explicitly stated!\n" +
                "• **Geometric Mean**: Between positive numbers `p` and `q`, geometric mean `G = √(pq)` because `p/G = G/q ⇒ G² = pq` (three consecutive GP terms `A, B, C` verify `B² = AC`). Inserting `k` geometric means creates `(k + 2)` total terms with `B = A · r^(k+1)`!",
            keyFormula = "T_n = a r^{n-1} \\quad | \\quad r = \\frac{T_2}{T_1},\\; \\frac{T_p}{T_q} = r^{p-q} \\quad | \\quad B^2 = AC \\implies G = \\sqrt{AC}",
            mechanismWhyHow =
              "Why does division eliminate 'a' while subtraction fails? In T_p = ar^(p−1) and T_q = ar^(q−1), 'a' is a common multiplicative factor, NOT an additive term — dividing cancels a/a = 1 cleanly and subtracts exponents via index laws!",
            examTip =
              "When inserting 3 geometric means between 2 and 162, total terms n = 3 + 2 = 5, so 162 = 2 · r⁴ ⇒ r⁴ = 81 ⇒ r = ±3! And remember asset p% decay per completed year gives value V₀(1 − p/100)ᵗ!",
            animationKey = "gp_ratio_tree",
            keyDistinctions =
              listOf(
                "AP subtracts (T_p − T_q = (p − q)d) vs GP DIVIDES (T_p / T_q = r^(p−q))!",
                "Arithmetic Mean of (4, 36) is (4+36)/2 = 20 vs Geometric Mean √(4×36) = 12!",
                "Percentage annual depreciation p% means r = 1 − p/100 (e.g., losing 15%/yr keeps r = 0.85!).",
              ),
            examTestAngles =
              listOf(
                "Finding r and a via T_p / T_q = r^(p−q) (watch ±r on even powers)",
                "Consecutive algebraic GP condition T₂² = T₁T₃ solving for unknown x",
                "Inserting k geometric means or computing reducing-balance depreciation V₀(1 − p%)ᵗ",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a GP of positive terms, T₂ = 12 and T₄ = 108. Calculate the first term a.",
                  options = listOf("4", "3", "36", "6"),
                  correctIndex = 0,
                  hint = "Divide T₄ / T₂ = r² = 108 / 12 = 9, choose positive r = 3, then use ar = 12.",
                  explanation = "r² = 108/12 = 9 ⇒ r = 3 (positive terms). From T₂ = ar = 12, 3a = 12 ⇒ a = 4.",
                  optionExplanations =
                    listOf(
                      "Correct! Sequence is 4, 12, 36, 108 (r = 3, a = 4)!",
                      "Incorrect — outputs common ratio r = 3 instead of first term a = 4.",
                      "Incorrect — outputs third term T₃ = 36.",
                      "Incorrect — divides 108 by 12 wrongly or guesses a = 6.",
                    ),
                ),
                MicroDrill(
                  prompt = "If (x − 2), x, and (x + 3) are three consecutive terms of a Geometric Progression, find x.",
                  options = listOf("6", "−6", "3", "9"),
                  correctIndex = 0,
                  hint = "Use GP ratio equality T₂² = T₁ · T₃ ⇒ x² = (x − 2)(x + 3).",
                  explanation = "x² = x² + x − 6 ⇒ 0 = x − 6 ⇒ x = 6 (forming GP: 4, 6, 9 with ratio r = 3/2).",
                  optionExplanations =
                    listOf(
                      "Correct! Check: 6/4 = 3/2 and 9/6 = 3/2 — valid GP!",
                      "Incorrect — reverses constant sign on −6 when expanding (x − 2)(x + 3).",
                      "Incorrect — applies AP average 2x = (x−2) + (x+3) instead of GP product!",
                      "Incorrect — outputs the third term (6 + 3 = 9) instead of x.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Finite GP Sums (Sₙ), Convergent Sum to Infinity (S∞) & Bouncing Balls",
            explanation =
              "Multiplying `Sₙ = a + ar + ... + ar^(n−1)` by `r` and subtracting telescopes all interior terms cleanly, giving `Sₙ = a(rⁿ − 1)/(r − 1)` (clean when `|r| > 1`) and `Sₙ = a(1 − rⁿ)/(1 − r)` (clean when `|r| < 1`).\n\n" +
                "• **Convergence Law (`|r| < 1`)**: Strictly when `−1 < r < 1`, raising fractions to power `n` drives `rⁿ → 0`, converging to **`S∞ = a / (1 − r)`**! Outside `−1 < r < 1` (including `r = ±1`), the series DIVERGES.\n" +
                "• **Bouncing-Ball Total Distance Mastery**: Drop height `H` travels DOWN ONCE (`H`). Every rebound climbs AND falls back down (`×2`!): `Total = H + 2[Hr/(1 − r)] = H(1 + r)/(1 − r)`!\n" +
                "• **Recurring Decimals**: Convert `0.272727...` directly via `S∞ = 0.27 / (1 − 0.01) = 27/99 = 3/11`!",
            keyFormula = "S_n = \\frac{a(1 - r^n)}{1 - r} \\quad | \\quad |r| < 1 \\implies S_\\infty = \\frac{a}{1 - r} \\quad | \\quad D_{\\text{bounce}} = H + \\frac{2Hr}{1 - r}",
            mechanismWhyHow =
              "Why does r = 1/2 shrink infinitely fast? After k bounces, remaining height r^k falls exponentially (1/2, 1/4, 1/8, ...): the geometric series never reaches infinity because each added piece cuts remaining distance to S∞ in half!",
            examTip =
              "Do NOT plug r ≥ 1 or r ≤ −1 into a/(1 − r) — always check |r| < 1 first! On inequality questions asking when 1 + (2x − 1) + (2x − 1)² + ... converges, solve strict open interval −1 < 2x − 1 < 1!",
            animationKey = "gp_infinity_limit",
            keyDistinctions =
              listOf(
                "Strict |r| < 1 (−1 < r < 1) vs divergent |r| ≥ 1 (r = ±1 NEVER converges!).",
                "'Total vertical distance travelled' by a bouncing ball doubles rebounds (H + 2Hr/(1−r)) vs 'sum of rebound heights' (Hr/(1−r))!",
                "Watch sign on negative ratio inside S∞: r = −1/3 yields denominator 1 − (−1/3) = 4/3, NEVER 2/3!",
              ),
            examTestAngles =
              listOf(
                "Computing S∞ cleanly with fractional or alternating negative ratios (r < 0)",
                "Solving convergence interval |r(x)| < 1 for algebraic infinite GP expressions",
                "Solving H + 2Hr/(1 − r) bouncing-ball word problems and recurring decimal conversions",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "For what range of x does the infinite geometric series 1 + (x − 2) + (x − 2)² + ... converge?",
                  options = listOf("1 < x < 3", "−1 < x < 1", "x < 3", "1 ≤ x ≤ 3"),
                  correctIndex = 0,
                  hint = "Identify ratio r = x − 2 and enforce strict convergence inequality |r| < 1 (−1 < x − 2 < 1).",
                  explanation = "Adding 2 across −1 < x − 2 < 1 yields strict open interval 1 < x < 3.",
                  optionExplanations =
                    listOf(
                      "Correct! Any x strictly between 1 and 3 makes |x − 2| < 1 so powers decay to zero!",
                      "Incorrect — forgets to add +2 across −1 < x − 2 < 1 (giving −1 < x < 1 instead).",
                      "Incorrect — leaves out the lower boundary −1 < x − 2 (for instance x = 0 gives r = −2, diverging!).",
                      "Incorrect — includes endpoints x = 1 (r = −1) and x = 3 (r = +1), both of which fail to converge!",
                    ),
                ),
                MicroDrill(
                  prompt = "Evaluate the sum to infinity of the alternating GP: 9 − 3 + 1 − 1/3 + ...",
                  options = listOf("27/4", "27/2", "6", "9/2"),
                  correctIndex = 0,
                  hint = "Watch sign on r = −3/9 = −1/3, so 1 − r = 1 − (−1/3) = 4/3!",
                  explanation = "a = 9, r = −1/3 (|r| < 1). S∞ = 9 / (1 − (−1/3)) = 9 / (4/3) = 27/4.",
                  optionExplanations =
                    listOf(
                      "Correct! Dividing 9 by (1 + 1/3 = 4/3) yields 9 × 3/4 = 27/4!",
                      "Incorrect — uses 1 − 1/3 = 2/3 ignoring the negative sign on r = −1/3!",
                      "Incorrect — stops at 9 − 3 = 6.",
                      "Incorrect — halves 9 blindly.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Mixed AP–GP Bridges & Shifted Sigma Notation (∑) Mastery",
            explanation =
              "Upper-tier WAEC and JAMB questions frequently bridge AP, GP, and Sigma notation (`∑`) inside one crisp puzzle:\n\n" +
                "• **Mixed AP–GP Bridge**: If `T₁, T₂, T₅` of an AP (`d ≠ 0`) form three consecutive terms of a GP, rewrite all three solely in `(a, d)`: `T₁ = a`, `T₂ = a + d`, `T₅ = a + 4d`. Then enforce GP ratio equality `(a + d)² = a(a + 4d)` and reject trivial `d = 0` when distinct/non-constant terms are specified!\n\n" +
                "• **Decoding Shifted Sigma Notation (`∑_{k=m}^{N} f(k)`)**:\n" +
                "  1) Count terms via INCLUSIVE boundary rule: **`n = N − m + 1`** (so `k = 2` to `6` contains `6 − 2 + 1 = 5` terms, NEVER `4`!).\n" +
                "  2) Identify series family: Linear `Ak + B` is ALWAYS an **AP** (`First = Am + B`, `Last = AN + B` ⇒ `S = (n/2)(First + Last)`). Exponential `c · b^k` is ALWAYS a **GP** (`First = c · b^m`, `ratio = b`)!",
            keyFormula = "\\sum_{k=m}^{N} f(k) \\text{ has } n = N - m + 1 \\text{ terms} \\quad | \\quad \\text{AP: } S = \\frac{n}{2}[f(m) + f(N)]",
            mechanismWhyHow =
              "Why does any linear expression Ak + B inside ∑ always sum via (n/2)(First + Last)? Incrementing k by +1 raises Ak + B by exactly constant step +A, guaranteeing constant common difference d = A!",
            examTip =
              "For ∑_{k=0}^{4} 3(2^k), count n = 4 − 0 + 1 = 5 terms starting at a = 3(2⁰) = 3 with r = 2 ⇒ S = 3(2⁵ − 1)/(2 − 1) = 93! Always plug the bottom limit k = m for First term!",
            animationKey = "sigma_ap_gp_bridge",
            keyDistinctions =
              listOf(
                "Linear inside ∑(Ak + B) = Arithmetic Progression (multiply n × average) vs Exponential inside ∑(c · b^k) = Geometric Progression!",
                "Non-constant AP implies d ≠ 0, so discard trivial d = 0 solution when bridging AP and GP.",
                "Always use Top − Bottom + 1 for inclusive Sigma term count (never assume starting index k = 1).",
              ),
            examTestAngles =
              listOf(
                "Three selected AP terms (e.g., T₁, T₂, T₅ or T₁, T₃, T₉) forming consecutive GP terms",
                "Linear Sigma sums starting at non-1 indices (k = 0, 2, or 3)",
                "Geometric Sigma sums starting at k = 0 or k = 2",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate ∑ from k = 2 to k = 6 of (5k − 3).",
                  options = listOf("85", "68", "105", "90"),
                  correctIndex = 0,
                  hint = "Term count n = 6 − 2 + 1 = 5; First (k=2) = 7; Last (k=6) = 27; multiply (5/2)(7 + 27).",
                  explanation = "Linear 5k − 3 is an AP with 5 terms: First = 5(2) − 3 = 7, Last = 5(6) − 3 = 27 ⇒ S = (5/2)(34) = 85.",
                  optionExplanations =
                    listOf(
                      "Correct! 7 + 12 + 17 + 22 + 27 = 5 × 17 = 85!",
                      "Incorrect — computes n = 6 − 2 = 4 terms (4/2 × 34 = 68), dropping k = 2!",
                      "Incorrect — starts from k = 1 incorrectly (giving 6 terms).",
                      "Incorrect — miscomputes 5 × 17.",
                    ),
                ),
                MicroDrill(
                  prompt = "If the 1st, 3rd, and 9th terms of a non-constant AP with first term a = 1 form a GP, find common difference d.",
                  options = listOf("1", "2", "3", "−1"),
                  correctIndex = 0,
                  hint = "Write T₁ = 1, T₃ = 1 + 2d, T₉ = 1 + 8d and solve (1 + 2d)² = 1(1 + 8d) with d ≠ 0.",
                  explanation = "1 + 4d + 4d² = 1 + 8d ⇒ 4d² − 4d = 0 ⇒ 4d(d − 1) = 0 ⇒ d = 1 (non-constant excludes d = 0).",
                  optionExplanations =
                    listOf(
                      "Correct! d = 1 gives T₁ = 1, T₃ = 3, T₉ = 9 — a valid GP with r = 3!",
                      "Incorrect — testing d = 2 gives 1, 5, 17 (25 ≠ 17!).",
                      "Incorrect — outputs the GP common ratio r = 3 instead of AP difference d = 1.",
                      "Incorrect — reverses sign in 4d² − 4d = 0.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Binary Operations (*): Closure, Commutativity, Associativity & Cayley Grids",
            explanation =
              "A binary operation (`*`) on set `S` maps every ordered pair `(a, b) ∈ S × S` to one result `a * b`. Master the three core structural properties:\n\n" +
                "1) **CLOSURE**: Does `a * b` ALWAYS belong back inside set `S`? (`a * b = a − b` fails on positive integers `ℕ` since `2 − 5 = −3 ∉ ℕ`; `(a+b)/(a−b)` fails on `ℝ` when `a = b` due to division by zero!)\n" +
                "2) **COMMUTATIVITY**: Does swapping operands leave outputs identical (`a * b = b * a`)? On a Cayley grid, check visual mirror symmetry across the main top-left → bottom-right diagonal!\n" +
                "3) **ASSOCIATIVITY**: Does regrouping brackets leave outputs identical (`(a * b) * c = a * (b * c)`)? CAUTION: Commutativity does NOT imply associativity — `a * b = (a + b)/2` IS commutative, yet FAILS associativity (`(2 * 6) * 10 = 7 ≠ 2 * (6 * 10) = 5`)!",
            keyFormula = "\\text{Commutative: } a * b = b * a \\quad | \\quad \\text{Associative: } (a * b) * c = a * (b * c)",
            mechanismWhyHow =
              "Why does one numeric counterexample disprove commutativity or associativity immediately? Because universal algebraic laws claim 'for ALL a, b, c in S' — exhibiting even ONE failing triple destroys the universal claim!",
            examTip =
              "Fastest way to check closure on a finite Cayley table: verify every interior cell sits inside the set header list S! Fast commutativity check: fold the square grid along its top-left → bottom-right diagonal!",
            animationKey = "binary_cayley_properties",
            keyDistinctions =
              listOf(
                "One single numeric counterexample disproves Commutativity or Associativity, whereas proving them requires general algebraic equivalence.",
                "Commutative ≠ Associative: averaging (a+b)/2 is commutative yet NOT associative!",
                "Zero-denominator singularities (e.g., 1/(a − b)) violate Closure on full ℝ unless excluded explicitly.",
              ),
            examTestAngles =
              listOf(
                "Identifying which binary rule fails closure on ℕ, ℤ, or ℝ",
                "Using concrete numeric triples like (2, 6, 10) to prove or disprove associativity",
                "Diagnosing commutativity & closure off a finite Cayley grid",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Which binary operation fails CLOSURE on the set of positive integers ℕ = {1, 2, 3, ...}?",
                  options = listOf(
                    "a * b = a − b",
                    "a * b = a + b + 2",
                    "a * b = 2ab",
                    "a * b = a^b",
                  ),
                  correctIndex = 0,
                  hint = "Pick a = 2 and b = 5 inside ℕ and test whether each output stays a positive integer!",
                  explanation = "With a = 2, b = 5 ∈ ℕ, a − b = −3 ∉ ℕ, breaking closure immediately; sums, products, and positive powers of natural numbers stay in ℕ.",
                  optionExplanations =
                    listOf(
                      "Correct! Whenever b ≥ a, a − b ≤ 0 falls outside ℕ!",
                      "Incorrect — adding positive integers and +2 always stays positive.",
                      "Incorrect — multiplying positive integers by 2 remains a positive integer.",
                      "Incorrect — any positive integer raised to a positive integer exponent stays in ℕ.",
                    ),
                ),
                MicroDrill(
                  prompt = "For a * b = (a + b)/2 on ℝ, evaluate (2 * 6) * 10 vs 2 * (6 * 10) to decide whether * is associative.",
                  options = listOf(
                    "7 ≠ 5, so NOT associative",
                    "Both equal 6, so associative",
                    "Both equal 7, so associative",
                    "7 ≠ 8, so associative only for evens",
                  ),
                  correctIndex = 0,
                  hint = "Compute left-grouped (4 * 10) = 7 and compare against right-grouped (2 * 8) = 5.",
                  explanation = "(2 * 6) * 10 = 4 * 10 = 7, whereas 2 * (6 * 10) = 2 * 8 = 5. Because 7 ≠ 5, * is NOT associative (even though it IS commutative!).",
                  optionExplanations =
                    listOf(
                      "Correct! One counterexample (7 ≠ 5) proves averaging is NOT associative!",
                      "Incorrect — arithmetic average gives 7 on left grouping and 5 on right grouping, never 6.",
                      "Incorrect — 2 * (6 * 10) = (2 + 8)/2 = 5, not 7.",
                      "Incorrect — partial agreement never fixes associativity across a set.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Identity Element (e), Inverses (a⁻¹) & Solving Binary Equations",
            explanation =
              "The single most tested binary-operation workflow in JAMB and WAEC demands STRICT sequencing:\n\n" +
                "1) **STEP 1 — FIND IDENTITY `e` FIRST**: Solve `a * e = a` (and `e * a = a` when non-commutative). **CRITICAL CHECK**: `e` MUST simplify to a **SINGLE CONSTANT independent of `a`**! (`a + b − 5` yields constant `e = +5`, whereas `2a + 2b − 3` yields `e = (3 − a)/2` which varies with `a` — so NO identity exists!)\n\n" +
                "2) **STEP 2 — FIND INVERSE `a⁻¹` SECOND**: Solve `a * x = e` using the EXACT `e` from Step 1 (NEVER assume `e = 0` or `e = 1`!). Check denominator exclusions: under `a * b = a + b + 2ab` (`e = 0`), `a⁻¹ = −a/(1 + 2a)`, meaning `a = −1/2` has NO inverse!\n\n" +
                "3) **STEP 3 — CAYLEY LOOKUP & EQUATIONS**: Identity `e` is the row AND column copying headers unchanged. Solve nested equations like `(p * x) * q = r` from the **OUTSIDE IN**!",
            keyFormula = "a * e = e * a = a \\;(\\text{constant } e!) \\quad \\xrightarrow{\\text{then}} \\quad a * a^{-1} = e",
            mechanismWhyHow =
              "Why must identity e come strictly before inverse a⁻¹? Because an element's inverse is defined ONLY relative to identity ('undoes a back to e') — without knowing e first, setting a * x = 0 solves the wrong equation whenever e ≠ 0!",
            examTip =
              "On custom JAMB inverse problems ('find inverse of 4 under x * y = xy/3'), find e = 3 first (via 1*e = 1 ⇒ e/3 = 1), then solve 4x/3 = 3 ⇒ x = 9/4 in 15 seconds!",
            animationKey = "binary_identity_inverse_flow",
            keyDistinctions =
              listOf(
                "Zero is NOT automatically identity (x * y = x + y − 4 has e = +4), and 1 is NOT automatically identity (xy/3 has e = 3)!",
                "Inverse uniqueness: When * is associative with identity e, every valid inverse is unique; elements causing division-by-zero lack an inverse.",
                "If solving a * e = a leaves operand 'a' inside e, declare immediately that NO universal identity exists!",
              ),
            examTestAngles =
              listOf(
                "Finding non-zero / non-unit identity e and inverse a⁻¹ under a*b = a+b+kab or kab",
                "Identifying which single real number lacks an inverse (zero-denominator test)",
                "Peeling nested Cayley table equations (p * x) * q = r from outside in",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "On ℝ \\ {−1/2}, a binary operation is defined by a * b = a + b + 2ab. Find the inverse of 3.",
                  options = listOf("−3/7", "3/7", "−1/2", "−3"),
                  correctIndex = 0,
                  hint = "First solve a * e = a ⇒ e(1 + 2a) = 0 ⇒ e = 0; then solve 3 * x = 0.",
                  explanation = "Identity is e = 0. Solving 3 + x + 6x = 0 gives 7x = −3 ⇒ x = −3/7.",
                  optionExplanations =
                    listOf(
                      "Correct! Check: 3 + (−3/7) + 2(3)(−3/7) = (21 − 3 − 18)/7 = 0 = e!",
                      "Incorrect — drops the minus sign when moving 3 across '='.",
                      "Incorrect — gives the excluded element with no inverse (−1/2) rather than 3⁻¹.",
                      "Incorrect — forgets the 2(3)x = 6x term.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which element of ℝ has NO inverse under the binary operation x * y = x + y + xy (which has identity e = 0)?",
                  options = listOf("−1", "0", "1", "2"),
                  correctIndex = 0,
                  hint = "Solve x + x⁻¹(1 + x) = 0 for x⁻¹ = −x/(1 + x) and see which x makes the denominator vanish!",
                  explanation = "General inverse formula is x⁻¹ = −x/(1 + x). At x = −1, denominator 1 + (−1) = 0 (indeed −1 * y = −1 + y − y = −1 ≠ 0 for EVERY y!).",
                  optionExplanations =
                    listOf(
                      "Correct! (−1) * y collapses to −1 identically regardless of y, so no y can ever yield 0!",
                      "Incorrect — 0 is its own inverse (0 * 0 = 0 = e).",
                      "Incorrect — inverse of 1 is −1/2 (1 − 1/2 − 1/2 = 0).",
                      "Incorrect — inverse of 2 is −2/3 (2 − 2/3 − 4/3 = 0).",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic06SequencesPractice.workedExamples,
      guidedPractice = MathTopic06SequencesPractice.guidedPractice,
      scenarios = MathTopic06SequencesPractice.scenarios,
      misconceptions = MathTopic06SequencesPractice.misconceptions,
      masteryProject = MathTopic06SequencesPractice.masteryProject,
      cheatSheet = MathTopic06SequencesPractice.cheatSheet,
      labType = PracticalLabType.SEQUENCE_MATRIX_LAB,
      labBrief =
        "Explore AP/GP bar progressions with live S∞ convergence bounds, simulate double-rebound bouncing balls, and inspect binary Cayley table symmetry and identity elements!",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Khan Academy — Arithmetic & Geometric Series",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/precalculus/x9e81a4f98389efdf:series",
            description = "Visual proof walkthroughs of AP/GP sums, infinite convergence |r| < 1, and sigma notation.",
          ),
          VerifiedExternalResource(
            title = "GeoGebra — Arithmetic & Geometric Series Explorer",
            provider = "GeoGebra",
            kind = "Interactive Graphing Tool",
            url = "https://www.geogebra.org",
            description = "Interactive sequences and geometric convergence visualization alongside algebraic table models.",
          ),
        ),
      exercises = MathTopic06SequencesPractice.exercises,
    )
}
