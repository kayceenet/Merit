package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 02:
 * Fractions, Percentages, Indices, Logarithms & Surds (Mathematics Module 01).
 * Mapped explicitly to JAMB UTME Sec. 1.2–1.5 & WAEC WASSCE General Mathematics Sec. A.
 */
object MathTopic02Indices {

  val lesson: Lesson =
    Lesson(
      id = "math_02_indices_logs_surds",
      moduleId = "math_mod_1",
      subjectId = "mathematics",
      title = "Fractions, Percentages, Indices, Logs & Surds",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 1.2–1.5 • WAEC Sec. A Indices, Logs, Surds & Commercial Percentages",
      prerequisites =
        listOf(
          "Integer arithmetic, prime factorization, and LCM / HCF of whole numbers",
          "Number base place values (Topic 01) and basic linear/quadratic factoring",
        ),
      dependencySummary =
        "Powers Exponential & Logarithmic Equations, Variation Ratios, Coordinate/Calculus differentiation of negative and fractional powers (x⁻ⁿ, √x), and Chemistry pH / reaction rate logarithms.",
      learningOutcomes =
        listOf(
          "Simplify compound fractions in strict BODMAS order, convert recurring decimals to exact p/q ratios, and calculate percentage error against TRUE values.",
          "Solve reverse-percentage discount/VAT problems, profit/loss on Cost Price, compound interest, and reducing-balance depreciation accurately.",
          "Apply all seven Laws of Indices (zero, negative reciprocal, and root-first fractional powers a^(p/q) = (q√a)^p) to simplify expressions cleanly.",
          "Solve prime-base exponential equations and disguised exponential quadratics (u = a^x) without algebraic sign errors.",
          "Convert fluently between b^y = x and log_b(x) = y, execute change-of-base, evaluate table-free logs (given log 2, log 3), and screen log domain roots.",
          "Reduce surds cleanly, expand binomial surds, and rationalize denominators using conjugate pairs without losing middle cross-terms.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 1.2–1.5 (Fractions, Decimals, Approximations & Percentages; Indices; Logarithms; Surds)",
          waecSection = "WAEC WASSCE General Mathematics Sec. A (Fractions, Percentages, Ratio, Indices, Logarithms, Standard Form & Surds)",
          jambObjectives =
            listOf(
              "Perform four operations on fractions and recurring decimals; round to significant figures/decimal places and compute percentage error using the exact value.",
              "Solve commercial problems involving ratio, profit/loss %, VAT/discount reverse percentages, simple interest, compound interest, and depreciation.",
              "Apply laws of indices (negative, zero, fractional exponents) to simplify expressions and solve exponential equations including quadratic substitutions.",
              "Establish equivalence between indices and logarithms, apply product/quotient/power/base-change laws, and simplify/rationalize surds using conjugates.",
            ),
          waecObjectives =
            listOf(
              "Evaluate logarithms and anti-logarithms without calculator tables using given log₁₀ 2, log₁₀ 3, log₁₀ 7 (and log₁₀ 5 = 1 − log₁₀ 2).",
              "Compute numerical operations via characteristic and mantissa bar notation accurately in Paper 2.",
              "Solve logarithmic equations cleanly while screening candidate roots for positive argument domains.",
              "Prove surd equalities, extract coefficients of a + b√k after conjugate rationalization, and simplify nested surd sums.",
            ),
          overlapSummary =
            "Both JAMB and WAEC heavily test percentage error denominators, reverse percentages (VAT/discounts), fractional/negative indices, table-free logarithm decomposition, extraneous log roots, and conjugate rationalization.",
          jambSpecificFocus =
            "Fast mental prime-base conversion (8 = 2³, 9 = 3², 27 = 3³), disguised quadratics (2^(2x) − 6·2^x + 8 = 0), base-change ratios (log₄ 32), and quick conjugate sign/factor checks under UTME timing.",
          waecSpecificFocus =
            "Paper 2 full step-by-step compound fraction BODMAS layout, tabular characteristic/mantissa calculations, reverse-VAT commercial wording, and explicit domain justification when rejecting negative log roots.",
          waecPracticalFocus =
            "Precision & Screening Discipline: Divide % Error strictly by TRUE value (never measured); take the q-th root FIRST in a^(p/q) before raising to power p; always substitute quadratic log solutions back into every log bracket to verify argument > 0.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Sections 1.2–1.5: Fractions, Percentages, Indices, Logarithms & Surds)",
              "WAEC WASSCE General Mathematics Syllabus (Section A: Number & Numeration)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "MAN Senior Secondary Mathematics & Tuttuh-Adegun — Further Mathematics Foundations",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Percentage Error",
            definition = "Relative magnitude of measurement/rounding discrepancy expressed as |Approximate − Exact| / |Exact| × 100%.",
            simpleMeaning = "How wrong your approximation is compared to the TRUE exact value.",
            examUsage = "Denominator is ALWAYS the TRUE/EXACT value — dividing by the measured value is the top JAMB trap!",
          ),
          VocabularyEntry(
            term = "Reverse Percentage",
            definition = "Recovering the original 100% base price after a percentage markup (profit/VAT) or markdown (discount/depreciation) has already been applied.",
            simpleMeaning = "Dividing the final price by (1 + r) or (1 − r) instead of taking r% of the final price.",
            examUsage = "After 20% discount price is ₦12,000 → Original = 12,000 ÷ 0.80 = ₦15,000!",
          ),
          VocabularyEntry(
            term = "Negative & Fractional Index (a^(−p/q))",
            definition = "Combined reciprocal and root-power rule: a^(−p/q) = 1 / (q√a)^p = (1/a)^(p/q) for a > 0.",
            simpleMeaning = "Minus sign flips the fraction upside down; denominator q takes the q-th root; numerator p raises to power p.",
            examUsage = "Always take the q-th root FIRST (keeping intermediate numbers tiny) before raising to power p!",
          ),
          VocabularyEntry(
            term = "Logarithm (log_b x = y)",
            definition = "Unique exponent y to which a positive base b (b > 0, b ≠ 1) must be raised to obtain strictly positive argument x (b^y = x).",
            simpleMeaning = "Logarithms ask: 'What power on base b produces x?'",
            examUsage = "Argument x MUST be strictly > 0; reject any algebraic root giving log(0) or log(negative)!",
          ),
          VocabularyEntry(
            term = "Change of Base Identity",
            definition = "Universal conversion relating logs in different bases: log_a(x) = log_c(x) / log_c(a), with reciprocal special case log_a(b) · log_b(a) = 1.",
            simpleMeaning = "Switch any awkward log base into a friendly base (like 10 or prime 2/3) by dividing.",
            examUsage = "Useful whenever a question mixes log₄(x) with log₂(x): log₄(x) = (1/2) log₂(x)!",
          ),
          VocabularyEntry(
            term = "Characteristic & Mantissa",
            definition = "In base-10 log tables, the integer part (Characteristic = power of 10 in standard form, written with bar 2̄ for −2) plus non-negative fractional part (Mantissa, 0 ≤ m < 1).",
            simpleMeaning = "Bar number shows how far left the decimal shifted; positive decimal part comes from significant digits.",
            examUsage = "For 0.072 = 7.2 × 10⁻², characteristic is −2 (2̄) while mantissa is +0.8572 → 2̄.8572 = −1.1428!",
          ),
          VocabularyEntry(
            term = "Surd (Simple & Mixed)",
            definition = "Irrational root n√k (most commonly square root √k) of a positive rational number whose value cannot be written as an exact fraction.",
            simpleMeaning = "An exact un-rounded square root like √3 or 5√2 kept cleanly without messy decimals.",
            examUsage = "Factor out the largest perfect square inside √k first: √75 = √(25×3) = 5√3!",
          ),
          VocabularyEntry(
            term = "Binomial Conjugate (a ± √b)",
            definition = "Paired binomial expression flipping ONLY the sign between terms so their product invokes Difference of Two Squares (a + √b)(a − √b) = a² − b (strictly rational).",
            simpleMeaning = "Mirror-sign partner that cancels out all square roots in a denominator.",
            examUsage = "To rationalize k / (√p − √q), multiply BOTH numerator and denominator by (√p + √q)!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Fractions, BODMAS, Recurring Decimals & Percentage Error",
            explanation =
              "Multi-step fraction problems fail most often from skipping strict precedence: Brackets → Of/Orders → Division & Multiplication (left-to-right) → Addition & Subtraction. Always convert mixed numbers (e.g., 2 1/3 = 7/3) into improper fractions BEFORE multiplying or dividing — NEVER multiply whole parts separately from fraction parts! Every rational number either terminates or repeats infinitely: to convert a recurring decimal like 0.2̇7̇ = 0.2727... to exact p/q, assign x, shift by 10^k (where k = count of repeating digits), and subtract to cancel the infinite tail completely. Finally, in approximations and physical measurements, Percentage Error measures error relative to the TRUE exact value (never relative to the faulty measured reading).",
            keyFormula = "x = 0.\\overline{d_1 d_2} \\implies 100x - x = d_1 d_2   |   \\%\\text{Error} = \\frac{|\\text{Measured} - \\text{True}|}{|\\text{True}|} \\times 100\\%",
            mechanismWhyHow =
              "Why recurring subtraction works: multiplying by 10^k aligns the repeating decimal digits column-for-column underneath the original x, so subtraction annihilates infinitely many decimal places in one step. Why Percentage Error divides by True Value: if two students measure a 25.0 cm rod (one gets 24.5 cm, one gets 25.5 cm), both made the exact same 0.5 cm physical mistake — dividing by True 25.0 cm guarantees both get identical 2.0% error!",
            examTip =
              "Spot significant figures vs decimal places cleanly: leading zeros (0.00405) NEVER count as significant figures; trapped zeros (between 4 and 5) ALWAYS count → 3 s.f.!",
            animationKey = "fractions_percent_error",
            keyDistinctions =
              listOf(
                "Percentage Error denominator = TRUE / EXACT value (NOT the approximate or measured reading).",
                "Recurring decimal shift uses 10^k where k = repeating block length (e.g., 0.12̇3̇ has non-repeating '1' then 2 repeating digits '23': find 1000x − 10x = 990x!).",
                "Mixed number multiplication: MUST convert a b/c → (ac + b)/c before multiplying or inverting.",
                "Significant figures ignore leading zeros (0.003020 has 4 s.f.: 3, 0, 2, trailing 0 after decimal).",
              ),
            examTestAngles =
              listOf(
                "JAMB computes compound mixed-fraction ratios requiring clean LCM cancellation.",
                "WAEC checks % Error where BOTH the rounded value and exact value sit in options (e.g., 2.0% vs 2.04%).",
                "Recurring decimal conversions mixing a non-repeating prefix digit with repeating tail (e.g., 0.16̇ = 15/90 = 1/6).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Convert the recurring decimal 0.2̇7̇ (meaning 0.272727...) into a fraction in its lowest terms.",
                  options = listOf("3 / 11", "27 / 100", "3 / 10", "2 / 9"),
                  correctIndex = 0,
                  hint = "Set x = 0.2727..., multiply by 100, and compute 100x − x to cancel the repeating tail.",
                  explanation = "Two digits recur, so multiply by 100: 100x − x = 27 ⇒ 99x = 27 ⇒ x = 27/99 = 3/11.",
                  optionExplanations =
                    listOf(
                      "Correct! Letting x = 0.2727..., 100x = 27.2727..., subtracting gives 99x = 27, reducing cleanly by 9 to 3/11.",
                      "Incorrect — 27/100 equals the terminating decimal 0.2700..., dropping the infinite repeating tail.",
                      "Incorrect — 3/10 equals 0.30, which incorrectly rounds up and ignores the repeating period.",
                      "Incorrect — 2/9 equals 0.2222..., representing only the first digit '2' repeating.",
                    ),
                ),
                MicroDrill(
                  prompt = "A student measures the length of a steel rod as 24.5 cm instead of its true length 25.0 cm. Calculate the percentage error.",
                  options = listOf("2.0%", "2.04%", "0.5%", "5.0%"),
                  correctIndex = 0,
                  hint = "Divide the absolute error |24.5 − 25.0| strictly by the TRUE length 25.0 cm.",
                  explanation = "Error = |24.5 − 25.0| = 0.5 cm. Divide strictly by true length: (0.5 / 25.0) × 100% = 2.0%.",
                  optionExplanations =
                    listOf(
                      "Correct! Percentage error divides absolute error 0.5 cm by TRUE length 25.0 cm: (0.5 / 25.0) × 100% = 2.0%.",
                      "Incorrect — 2.04% comes from dividing 0.5 cm by the MEASURED reading 24.5 cm instead of the true value 25.0 cm.",
                      "Incorrect — 0.5 cm is the absolute measurement error, forgetting to divide by 25.0 and multiply by 100%.",
                      "Incorrect — 5.0% miscomputes the percentage scaling factor by 10 instead of 4.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Commercial Percentages: Reverse VAT/Discount, Profit, Compound Interest & Depreciation",
            explanation =
              "In Nigerian WAEC and JAMB business problems, prices scale via multipliers rather than flat additions. A profit of r% makes Selling Price SP = CP × (1 + r/100); a loss or discount of r% gives SP = CP × (1 − r/100); Nigerian VAT of 7.5% scales pre-tax price by 1.075. Whenever the question gives the FINAL price and asks for the ORIGINAL cost or pre-VAT price (Reverse Percentage), you MUST divide by that multiplier — never take r% of the inflated/discounted final amount! Furthermore, Simple Interest I = PRT/100 grows linearly on the initial Principal P alone, whereas Compound Interest A = P(1 + r/100)ⁿ (and Reducing-Balance Depreciation V = P(1 − r/100)ⁿ) updates its base after every period.",
            keyFormula = "\\text{Original} = \\frac{\\text{Final}}{1 \\pm \\frac{r}{100}}   |   A = P\\left(1 + \\frac{r}{100}\\right)^n   |   V_{\\text{dep}} = P\\left(1 - \\frac{r}{100}\\right)^n",
            mechanismWhyHow =
              "Why +20% followed by −20% does NOT return to 100%: the first +20% expands ₦100 to ₦120. The second −20% then takes 20% of the LARGER ₦120 base (₦24 off!), dropping to ₦96 — a permanent 4% loss! Sequential multipliers track shifting bases automatically (1.20 × 0.80 = 0.96).",
            examTip =
              "If compound interest is compounded HALF-YEARLY for 2 years at 10% p.a., halve the rate (5% per period) and double the periods (n = 4)!",
            animationKey = "compound_vs_reverse_pct",
            keyDistinctions =
              listOf(
                "Profit % and Loss % ALWAYS divide by Cost Price (CP) unless explicitly stated on Selling Price.",
                "Reverse Percentage (find CP or pre-VAT price from SP): DIVIDE by (1 ± r/100); never subtract r% from final price.",
                "Compound Interest total amount is A = P + CI (to get ONLY Interest CI, subtract P: CI = A − P!).",
                "Successive changes multiply decimal factors sequentially: (+a% then −b%) → (1 + a/100)(1 − b/100).",
              ),
            examTestAngles =
              listOf(
                "Nigerian 7.5% VAT reverse calculation ('VAT-inclusive receipt ₦430,000 → pre-VAT ₦400,000').",
                "Comparing 2-year Simple Interest vs Compound Interest difference on the same principal.",
                "Two successive discounts (e.g., 20% trade discount then 5% cash discount → 0.80 × 0.95 = 0.76, NOT 25%!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A generator is sold for ₦301,000 inclusive of 7.5% VAT. Find the original pre-VAT price.",
                  options = listOf("₦278,425", "₦280,000", "₦279,000", "₦323,575"),
                  correctIndex = 1,
                  hint = "A 7.5% VAT-inclusive price equals 1.075 × original price; divide 301,000 by 1.075.",
                  explanation = "Final VAT-inclusive price is 107.5% (1.075) of pre-VAT price: 301,000 ÷ 1.075 = ₦280,000.",
                  optionExplanations =
                    listOf(
                      "Incorrect — ₦278,425 wrongly subtracts 7.5% of the VAT-inclusive ₦301,000 instead of dividing by 1.075.",
                      "Correct! Dividing ₦301,000 by 1.075 recovers ₦280,000 (check: 280,000 + 7.5% × 280,000 = 280,000 + 21,000 = ₦301,000).",
                      "Incorrect — ₦279,000 is an arithmetic miscalculation of 301,000 ÷ 1.075.",
                      "Incorrect — ₦323,575 multiplies by 1.075 instead of dividing, inflating an already taxed total.",
                    ),
                ),
                MicroDrill(
                  prompt = "A trader marks up an item's price by 20%, then offers a 20% clearance discount on the new tag. What is the net percentage change from the original price?",
                  options = listOf("0% (no change)", "4% decrease", "4% increase", "2% decrease"),
                  correctIndex = 1,
                  hint = "Multiply the two sequential percentage multipliers: 1.20 × 0.80.",
                  explanation = "Multiply factors sequentially: 1.20 × 0.80 = 0.96, which equals 96% of original — a net 4% decrease.",
                  optionExplanations =
                    listOf(
                      "Incorrect — +20% and −20% act on DIFFERENT bases, so they never cancel back to original.",
                      "Correct! Sequential multipliers give 1.20 × 0.80 = 0.96 (a 4% drop below the original 1.00 base).",
                      "Incorrect — the larger inflated base loses 24% of original value during the 20% markdown, creating a net loss, not gain.",
                      "Incorrect — multiplying 1.20 × 0.80 produces 0.96 (4% decrease), not 0.98.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Seven Laws of Indices: Negative Reciprocals & Root-First Fractional Exponents",
            explanation =
              "Indices compress repeated multiplication into compact exponent arithmetic under one condition: bases must match before combining! For non-zero base a: (1) a^m · a^n = a^(m+n); (2) a^m / a^n = a^(m−n); (3) (a^m)^n = a^(mn); (4) (ab)^n = a^n b^n; (5) a^0 = 1; (6) negative exponent a^(−n) = 1/a^n (which flips fractions upside down: (a/b)^(−n) = (b/a)^n, WITHOUT changing the sign of the number!); and (7) fractional exponent a^(p/q) = (q√a)^p = q√(a^p). When evaluating rational powers mentally without a calculator, ALWAYS execute in strict 3-move order: (i) Flip if exponent is negative; (ii) Take the q-th root; (iii) Raise to power p.",
            keyFormula = "a^{-p/q} = \\left(\\frac{1}{\\sqrt[q]{a}}\\right)^p   |   \\left(\\frac{a}{b}\\right)^{-n} = \\left(\\frac{b}{a}\\right)^n",
            mechanismWhyHow =
              "Why a^0 = 1 and a^(−1) = 1/a follow automatically from division: a^n / a^n = 1, while the subtraction rule gives a^(n−n) = a^0, forcing a^0 = 1. Taking the q-th root BEFORE raising to power p works because roots and integer powers commute: 64^(2/3) = (³√64)² = 4² = 16 effortlessly, whereas computing ³√(64²) = ³√4096 invites huge arithmetic errors!",
            examTip =
              "Watch the bracket rule carefully: (−2)⁴ = +16, whereas −2⁴ = −(2⁴) = −16; and (3x)² = 9x², NOT 3x²!",
            animationKey = "indices_root_first_chain",
            keyDistinctions =
              listOf(
                "Negative index means RECIPROCAL (1/a^n), NEVER a negative answer sign (2⁻³ = +1/8, NOT −8!).",
                "Zero index rule: (anything non-zero)^0 = 1; only 0^0 is indeterminate.",
                "Distribute outer powers onto EVERY coefficient and variable inside brackets: (3x⁻² y³)² = 3² x⁻⁴ y⁶ = 9x⁻⁴ y⁶.",
                "Addition cannot combine indices: 2^x + 2^x = 2 · 2^x = 2^(x+1), NOT 2^(2x)!",
              ),
            examTestAngles =
              listOf(
                "JAMB classic negative fractional power evaluation on fractions like (16/81)^(−3/4) or (0.008)^(−2/3).",
                "Algebraic quotient cancellation involving negative exponents: (3x⁻² y³)² ÷ (9x⁻⁵ y⁴).",
                "Numeric product–quotient index simplifications: 12^n · 27^(n/3) ÷ 4^n factoring into primes 2 and 3.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate (16 / 81)^(−3/4) without a calculator.",
                  options = listOf("8 / 27", "27 / 8", "−27 / 8", "−8 / 27"),
                  correctIndex = 1,
                  hint = "Flip the fraction for the minus sign first → (81/16)^(3/4), then take fourth root before cubing.",
                  explanation = "Negative exponent flips the fraction to (81/16)^(3/4). Fourth root gives 3/2; cubing gives (3/2)³ = 27/8.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 8/27 misses the negative-exponent flip from 16/81 to 81/16.",
                      "Correct! Flip to (81/16)^(3/4), take fourth root → 3/2, then cube → 27/8.",
                      "Incorrect — a negative exponent creates a reciprocal flip, NOT a negative sign in front of the answer.",
                      "Incorrect — neither flips the fraction nor handles the negative exponent as a reciprocal.",
                    ),
                ),
                MicroDrill(
                  prompt = "Simplify (3x⁻² y³)² ÷ (9x⁻⁵ y⁴).",
                  options = listOf("xy²", "x⁻⁹ y²", "xy¹⁰", "x / (3y²)"),
                  correctIndex = 0,
                  hint = "Square BOTH coefficient 3 and the powers first (9x⁻⁴ y⁶), then subtract denominator powers on division.",
                  explanation = "Numerator becomes 9x⁻⁴ y⁶. Subtract powers on division: 9/9 = 1, x^(−4 − (−5)) = x¹, y^(6−4) = y² → xy².",
                  optionExplanations =
                    listOf(
                      "Correct! Squaring gives 9x⁻⁴ y⁶; dividing by 9x⁻⁵ y⁴ leaves 1 · x^(−4+5) · y^(6−4) = xy².",
                      "Incorrect — adds −4 + (−5) = −9 instead of subtracting exponents during division: (−4) − (−5) = +1.",
                      "Incorrect — adds 6 + 4 = 10 on y instead of subtracting y exponents on division.",
                      "Incorrect — forgets to square coefficient 3 inside (3x⁻²y³)² to 9, and mis-subtracts y powers.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Exponential Equations: Prime-Base Alignment & Disguised Quadratics",
            explanation =
              "Exponential equations appear in two flagship JAMB/WAEC forms. First, Single-Term Prime Alignment: when left and right sides are pure powers of related integers (such as 8^(x−1) = 4^(x+2) or 9^(2x−1) = 27^(x+1)), rewrite every base as powers of the smallest common prime (2, 3, or 5), multiply outer exponents across EVERY term inside brackets, and equate exponents because b^A = b^B ⇒ A = B (for b > 0, b ≠ 1). Second, Multi-Term Disguised Quadratics: when addition/subtraction links a²ˣ and a^x (such as 2^(2x) − 10·2^x + 16 = 0 or 3^(2x+1) − 28·3^x + 9 = 0), split off constants (3^(2x+1) = 3·(3^x)²), substitute u = a^x (remembering u > 0 ALWAYS!), solve the resulting quadratic for u, and convert positive u back into x!",
            keyFormula = "b^{f(x)} = b^{g(x)} \\implies f(x) = g(x)   |   a^{2x} + B\\,a^x + C = 0 \\xrightarrow{u = a^x > 0} u^2 + Bu + C = 0",
            mechanismWhyHow =
              "Why every real u = a^x must satisfy u > 0: raising any positive base (2, 3, 5, 10) to ANY real exponent (even negative exponents like 2⁻¹⁰ = 1/1024) ALWAYS outputs a strictly positive real number! Thus if solving a disguised quadratic yields u = 4 or u = −2, you MUST discard u = −2 cleanly because 2^x = −2 has NO real solution.",
            examTip =
              "If an exponential term has an added constant in its power (like 2^(x+2)), peel it off as 2² · 2^x = 4 · 2^x BEFORE substituting u = 2^x!",
            animationKey = "exponential_prime_quadratic",
            keyDistinctions =
              listOf(
                "Pure equation b^A = b^B equates A = B; multi-term sum equation uses quadratic substitution u = a^x.",
                "Always distribute prime-base powers across BOTH terms in the exponent: (2³)^(x−1) = 2^(3x−3), NOT 2^(3x−1)!",
                "Split 3^(2x+1) as 3¹ · (3^x)² = 3u², NOT (3u)²!",
                "Any negative quadratic root u ≤ 0 has NO real x solution because a^x > 0 everywhere.",
              ),
            examTestAngles =
              listOf(
                "JAMB equates powers across mixed bases (4, 8, 16, 32, 0.25, 0.125 → base 2; 9, 27, 81, 1/3 → base 3).",
                "Solve a^(2x) − p·a^x + q = 0 for sum/product of roots (e.g., x₁ + x₂ without even factoring if u₁u₂ = q/a).",
                "Simultaneous linear-exponential pair: 2^(x+y) = 16 and 3^(x−y) = 9 → system x+y=4, x−y=2.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Solve for x: 8^(x − 1) = 4^(x + 2).",
                  options = listOf("x = 3", "x = 5", "x = 7", "x = 1"),
                  correctIndex = 2,
                  hint = "Write 8 = 2³ and 4 = 2², multiply each outer power across BOTH terms in brackets, then equate exponents.",
                  explanation = "Rewrite in Base 2: 2^(3(x−1)) = 2^(2(x+2)) ⇒ 3x − 3 = 2x + 4 ⇒ x = 7 (check: 8⁶ = 2¹⁸ = 4⁹).",
                  optionExplanations =
                    listOf(
                      "Incorrect — x = 3 comes from forgetting to multiply the −1 inside 3(x − 1) or +2 inside 2(x + 2).",
                      "Incorrect — x = 5 results from solving 3x − 1 = 2x + 4 instead of distributing 3 across (x − 1).",
                      "Correct! Converting to base 2 gives 3(x − 1) = 2(x + 2) → 3x − 3 = 2x + 4 → x = 7.",
                      "Incorrect — check x = 1: LHS = 8⁰ = 1 while RHS = 4³ = 64.",
                    ),
                ),
                MicroDrill(
                  prompt = "Find all real values of x satisfying 2^(2x) − 10 · 2^x + 16 = 0.",
                  options = listOf("x = 1 or 3", "x = 2 or 8", "x = 1 or 2", "x = −1 or −3"),
                  correctIndex = 0,
                  hint = "Substitute u = 2^x to factor u² − 10u + 16 = 0, then solve 2^x = u for x!",
                  explanation = "Substitute u = 2^x: u² − 10u + 16 = 0 ⇒ (u − 2)(u − 8) = 0 ⇒ 2^x = 2 (x = 1) or 2^x = 8 (x = 3).",
                  optionExplanations =
                    listOf(
                      "Correct! Factoring u² − 10u + 16 = 0 gives u = 2 and u = 8, so 2^x = 2 ⇒ x = 1 and 2^x = 8 ⇒ x = 3.",
                      "Incorrect — u = 2 and u = 8 are values of 2^x (u), NOT the final values of x!",
                      "Incorrect — 2² = 4 ≠ 8, failing to solve 2^x = 8 correctly to x = 3.",
                      "Incorrect — 2^(−1) = 1/2 and 2^(−3) = 1/8, failing to satisfy the equation.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Logarithm Equivalence, Operational Laws, Change of Base & Graph Symmetry",
            explanation =
              "A logarithm is simply an inverse exponent: b^y = x ⟺ log_b(x) = y, defined strictly when argument x > 0 and base b > 0, b ≠ 1. Geometrically, the curve y = log_b(x) is the mirror reflection of y = b^x across the diagonal line y = x — swapping every point (u, v) into (v, u), turning horizontal asymptote y = 0 into vertical asymptote x = 0, and mapping (0, 1) onto (1, 0). Because logs represent exponents, multiplying arguments adds logs (log_b(MN) = log_b M + log_b N), dividing subtracts logs (log_b(M/N) = log_b M − log_b N), and powers drop out in front (log_b(M^k) = k log_b M). When bases differ, convert cleanly via Change of Base: log_a(x) = log_c(x) / log_c(a), including the power-base shortcut log_(a^k)(x) = (1/k) log_a(x).",
            keyFormula = "\\log_b(MN) = \\log_b M + \\log_b N   |   \\log_a x = \\frac{\\log_c x}{\\log_c a}   |   \\log_{a^k}(x) = \\frac{1}{k}\\log_a x",
            mechanismWhyHow =
              "Why log_(a^k)(b^m) = m/k · log_a(b): set y = log_(a^k)(b^m), meaning (a^k)^y = b^m, or a^(ky) = b^m. Taking log_a of both sides yields ky = m log_a(b), so y = (m/k) log_a(b)! That one shortcut evaluates log₉(27) = log_(3²)(3³) = 3/2 in under three seconds!",
            examTip =
              "Memorize the two fatal NON-LAWS: log(A + B) CANNOT split, and log A / log B is NOT log(A − B)!",
            animationKey = "log_inverse_mirror_laws",
            keyDistinctions =
              listOf(
                "Addition of logs combines by MULTIPLYING arguments: log A + log B = log(AB), never log(A + B).",
                "Quotient rule is log(A/B) = log A − log B; by contrast (log A)/(log B) equals log_B(A) by Change of Base!",
                "Zero & Unity identities: log_b(1) = 0, log_b(b) = 1, log_b(1/b) = −1, and b^(log_b x) = x.",
                "Base reciprocal symmetry: log_a(b) = 1 / log_b(a).",
              ),
            examTestAngles =
              listOf(
                "Evaluating mixed-base sums like log₉(27) + log₂(1/8) or log₄(32) − log₁₆(4).",
                "Spot-the-invalid-law conceptual MCQs targeting log(x + y) and (log x)/(log y).",
                "Reading mirror-symmetry points and domain limits (x > 0) off y = 2^x and y = log₂(x) plots.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate log₉(27) + log₂(1/8) without using tables.",
                  options = listOf("−3 / 2", "9 / 2", "−9 / 2", "3 / 2"),
                  correctIndex = 0,
                  hint = "Write log₉(27) = log_(3²)(3³) = 3/2, and rewrite 1/8 as 2⁻³.",
                  explanation = "log₉(27) = log_(3²)(3³) = 3/2, and log₂(2⁻³) = −3. Sum: 3/2 − 3 = −3/2.",
                  optionExplanations =
                    listOf(
                      "Correct! Since 9^(3/2) = 27 and 2⁻³ = 1/8, the sum is 3/2 + (−3) = −3/2.",
                      "Incorrect — adds +3 instead of −3 for log₂(1/8), forgetting reciprocal 1/8 = 2⁻³.",
                      "Incorrect — computes −3/2 − 3 instead of +3/2 − 3.",
                      "Incorrect — evaluates log₉(27) = 3/2 alone and omits log₂(1/8) = −3.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which identity is ALWAYS true for all positive numbers x, y and valid base b > 0, b ≠ 1?",
                  options = listOf(
                    "log_b(x + y) = log_b(x) + log_b(y)",
                    "log_b(x) / log_b(y) = log_b(x − y)",
                    "log_b(x²) = 2 log_b(x)",
                    "log_b(x) · log_b(y) = log_b(xy)",
                  ),
                  correctIndex = 2,
                  hint = "Recall the 3 valid operational laws: product → addition, quotient → subtraction, power → scalar coefficient.",
                  explanation = "By the power law, for positive x, log_b(x^k) = k log_b(x). Every other choice confuses sums, products, or ratios.",
                  optionExplanations =
                    listOf(
                      "Incorrect — sums inside a logarithm cannot be split apart into a sum of logs.",
                      "Incorrect — subtraction applies to log(x/y), NOT to the quotient of two separate logs (log x)/(log y).",
                      "Correct! Power law guarantees log_b(x²) = 2 log_b(x) cleanly for x > 0.",
                      "Incorrect — multiplying two logs does not equal log(xy); ADDING two logs equals log(xy).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Table-Free Log Evaluation, Bar Notation & Extraneous Root Screening",
            explanation =
              "WAEC and JAMB routinely provide log₁₀ 2 ≈ 0.3010 and log₁₀ 3 ≈ 0.4771 and ask you to evaluate logs of numbers containing 5 (such as log₁₀ 5, log₁₀ 15, or log₁₀ 45) WITHOUT giving log₁₀ 5! The secret is replacing every 5 with 10 / 2 so log₁₀ 5 = log₁₀ 10 − log₁₀ 2 = 1 − 0.3010 = 0.6990. For decimal fractions less than 1 (like 0.072 = 72 × 10⁻³), Paper 2 bar notation separates the negative integer power of 10 (characteristic, e.g., 2̄ for −2) from the strictly positive mantissa (+0.8572), whereas JAMB decimals sum them into a single signed decimal (−2 + 0.8572 = −1.1428). Finally, whenever solving equations like log_b(x − 1) + log_b(x + 1) = k, combining logs expands the algebraic domain temporarily; you MUST substitute candidate roots back into every original log bracket and reject any x making an argument ≤ 0.",
            keyFormula = "\\log_{10} 5 = 1 - \\log_{10} 2   |   \\log_b M + \\log_b N = k \\implies MN = b^k \\;(\\text{require } M>0, N>0)",
            mechanismWhyHow =
              "Why extraneous roots appear in log equations: log₂(x − 1) + log₂(x + 1) only exists when BOTH x > 1 AND x > −1 (so x > 1). Yet after multiplying into log₂(x² − 1), a negative value like x = −3 satisfies (−3)² − 1 = 8 > 0 even though BOTH original brackets (−3 − 1 = −4 and −3 + 1 = −2) were invalid negative numbers!",
            examTip =
              "Never write log₁₀(0.05) = −1.3010 directly until you expand: log(5 × 10⁻²) = 0.6990 − 2 = −1.3010 (or 2̄.6990 in bar form)!",
            animationKey = "table_free_log_domain",
            keyDistinctions =
              listOf(
                "Trick for 5: ALWAYS rewrite 5 = 10/2 so log₁₀ 5 = 1 − log₁₀ 2 (never guess log₁₀ 5 ≈ 0.5!).",
                "In bar notation 2̄.8572, ONLY the integer part '2' is negative (−2); the mantissa '+0.8572' stays positive (total = −1.1428).",
                "Extraneous root guard: test candidate x inside the ORIGINAL uncombined log arguments before boxing your answer.",
                "When converting bar logs ÷ 3 (e.g., 2̄.4000 ÷ 3), pad to a multiple of 3 first: (3̄ + 1.4000) ÷ 3 = 1̄.4667!",
              ),
            examTestAngles =
              listOf(
                "WAEC Paper 2 evaluation of log₁₀ 45, log₁₀ 0.072, or √(0.064 × 125) via characteristic/mantissa without tables.",
                "JAMB/WAEC quadratic log equations where one root is positive and the second negative root is an extraneous trap option.",
                "Evaluating log_x(81) = 4 requiring base constraints x > 0 and x ≠ 1 (rejecting x = −3).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Given log₁₀ 2 = 0.3010 and log₁₀ 3 = 0.4771, calculate log₁₀ 45 without tables.",
                  options = listOf("1.6532", "0.6532", "1.2552", "1.9542"),
                  correctIndex = 0,
                  hint = "Factorize 45 = 9 × 5 = 3² × (10 / 2) and use log₁₀ 10 = 1.",
                  explanation = "Write 45 = 3² × (10 / 2): log₁₀ 45 = 2 log₁₀ 3 + 1 − log₁₀ 2 = 0.9542 + 1 − 0.3010 = 1.6532.",
                  optionExplanations =
                    listOf(
                      "Correct! Using 45 = 9 × 5 = 3² × (10/2) gives 2(0.4771) + 1 − 0.3010 = 1.6532.",
                      "Incorrect — 0.6532 omits the characteristic +1 from log₁₀(10) = 1 (it would be log₁₀ 4.5, not log₁₀ 45).",
                      "Incorrect — 1.2552 equals log₁₀ 18 (log 2 + 2 log 3), not log₁₀ 45.",
                      "Incorrect — 1.9542 corresponds to log₁₀ 90 (adding instead of subtracting log₁₀ 2).",
                    ),
                ),
                MicroDrill(
                  prompt = "Solving log₂(x − 1) + log₂(x + 1) = 3 produces candidate roots x = 3 and x = −3. Which solution(s) are valid?",
                  options = listOf(
                    "Both x = 3 and x = −3",
                    "Only x = 3 (x = −3 creates negative log arguments)",
                    "Only x = −3",
                    "Neither root is valid",
                  ),
                  correctIndex = 1,
                  hint = "Substitute BOTH candidates directly into log₂(x − 1) to check if every argument stays > 0.",
                  explanation = "Substituting x = −3 into log₂(x − 1) gives log₂(−4), which is undefined over real numbers. Only x = 3 satisfies x > 1.",
                  optionExplanations =
                    listOf(
                      "Incorrect — (−3 − 1) = −4 ≤ 0 violates the strict domain x > 1 of the original equation.",
                      "Correct! Only x = 3 keeps both (x − 1) = 2 > 0 and (x + 1) = 4 > 0 defined; x = −3 is extraneous.",
                      "Incorrect — x = −3 fails the logarithm domain check immediately, while x = 3 checks: log₂ 2 + log₂ 4 = 1 + 2 = 3.",
                      "Incorrect — x = 3 satisfies log₂(2) + log₂(4) = 1 + 2 = 3 cleanly.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Surds: Square-Factor Reduction, Binomial Squaring, Conjugates & Irrational Equality",
            explanation =
              "A surd √n is simplest when n holds no perfect-square factor (4, 9, 16, 25, ...). Reduce radicals FIRST before adding or subtracting like surds: √75 + √27 = 5√3 + 3√3 = 8√3. NEVER distribute square roots over addition: √(a + b) ≠ √a + √b! When expanding binomial surds like (a + √b)², ALWAYS include the middle cross-term 2a√b. To eliminate irrational denominators cleanly, multiply numerator and denominator by the binomial conjugate (flip ONLY the sign joining the two terms): (p − √q)(p + √q) = p² − q, annihilating every middle radical cleanly. Finally, whenever rational and irrational terms equate (p + q√k = m + n√k for irrational √k and rational p, q, m, n), rational parts must equal rational parts (p = m) and surd coefficients must equal surd coefficients (q = n).",
            keyFormula = "\\frac{k}{a \\pm \\sqrt{b}} = \\frac{k(a \\mp \\sqrt{b})}{a^2 - b}   |   (a + \\sqrt{b})^2 = (a^2 + b) + 2a\\sqrt{b}",
            mechanismWhyHow =
              "Why conjugates remove square roots reliably: multiplying (√p + √q)(√p − √q) produces (√p)² − √(pq) + √(pq) − (√q)² = p − q. Because the cross-terms carry equal size and opposite signs, they cancel identically to zero, leaving purely rational numbers in the denominator!",
            examTip =
              "Simplify fractions by cancelling common numeric factors ONLY AFTER simplifying the entire denominator (a² − b) — never cancel an individual term across '+' or '−'!",
            animationKey = "surd_conjugate_cancellation",
            keyDistinctions =
              listOf(
                "Addition trap: √9 + √16 = 3 + 4 = 7, whereas √(9 + 16) = √25 = 5 — NEVER split √(a + b)!",
                "Binomial square trap: (2 + √3)² = 4 + 4√3 + 3 = 7 + 4√3 (NEVER 4 + 3 = 7!).",
                "Mixed surd back-conversion: a√b = √(a² b) (squaring a before pulling inside the radical).",
                "Conjugate of (√5 − 2√3) is (√5 + 2√3), yielding denominator 5 − 4(3) = −7 (watch the coefficient 2² = 4!).",
              ),
            examTestAngles =
              listOf(
                "Expressing k / (a − √b) or (√p + √q) / (√p − √q) in the form m + n√r to read m and n.",
                "Finding integer/rational a from (a + √5)² = 14 + 6√5 using both rational AND irrational part matching.",
                "Adding reciprocal conjugate fractions like 1/(√3 − √2) + 1/(√3 + √2) by rationalizing or taking direct product denominator.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Express (2 + √3) / (2 − √3) in simplified form p + q√3.",
                  options = listOf("7 + 4√3", "7 + 2√3", "1 + 4√3", "(7 + 4√3) / 7"),
                  correctIndex = 0,
                  hint = "Multiply top & bottom by conjugate (2 + √3) and keep the full middle term 2(2)(√3) when squaring.",
                  explanation = "Multiply top and bottom by (2 + √3): Numerator = (2 + √3)² = 4 + 4√3 + 3 = 7 + 4√3; Denominator = 4 − 3 = 1.",
                  optionExplanations =
                    listOf(
                      "Correct! Expanding (2 + √3)² = 4 + 2(2√3) + 3 = 7 + 4√3, divided by denominator 2² − 3 = 1.",
                      "Incorrect — 7 + 2√3 drops the factor of 2 in the middle binomial cross-term 2(2)(√3) = 4√3.",
                      "Incorrect — 1 + 4√3 wrongly subtracts 4 − 3 = 1 in the numerator instead of adding 4 + 3 = 7.",
                      "Incorrect — adds 4 + 3 = 7 in the denominator instead of using difference of squares 2² − (√3)² = 4 − 3 = 1.",
                    ),
                ),
                MicroDrill(
                  prompt = "Given (a + √5)² = 14 + 6√5 where a is an integer, find the value of a.",
                  options = listOf("a = 3", "a = 9", "a = ±3", "a = 6"),
                  correctIndex = 0,
                  hint = "Expand (a + √5)² = (a² + 5) + 2a√5 and match BOTH the rational constant and √5 coefficient!",
                  explanation = "Expand LHS: (a² + 5) + 2a√5 = 14 + 6√5. Matching irrational coefficients gives 2a = 6 ⇒ a = 3 (note a = −3 gives −6√5).",
                  optionExplanations =
                    listOf(
                      "Correct! Both a² + 5 = 14 (giving a = ±3) AND 2a = +6 must hold simultaneously, uniquely selecting a = 3.",
                      "Incorrect — 9 equals a², forgetting to take the square root.",
                      "Incorrect — a = −3 yields (−3 + √5)² = 14 − 6√5, failing the +6√5 sign on the RHS!",
                      "Incorrect — forgets to divide coefficient 6 by 2 from the 2a√5 middle term.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic02IndicesPractice.workedExamples,
      guidedPractice = MathTopic02IndicesPractice.guidedPractice,
      scenarios = MathTopic02IndicesPractice.scenarios,
      misconceptions = MathTopic02IndicesPractice.misconceptions,
      masteryProject = MathTopic02IndicesPractice.masteryProject,
      cheatSheet = MathTopic02IndicesPractice.cheatSheet,
      labType = PracticalLabType.NUMBER_BASE_INDICES_LAB,
      labBrief =
        "Explore the 3-mode Indices, Logarithms & Surds Lab: step root-first fractional powers a^(p/q) alongside y=b^x/log_b(x) curves, build table-free logs & test domain guards, and cancel surd conjugate cross-terms or reverse-VAT/compound growth.",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "PhET — Graphing Quadratics & Exponential Scaling Explorer",
            provider = "PhET Interactive Simulations",
            kind = "Interactive Simulation",
            url = "https://phet.colorado.edu/en/simulations/graphing-lines",
            description = "Explore coordinate intercepts, slopes, and functional mappings visually.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy — Exponents, Radicals & Logarithms Reference",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/algebra2/x2ec2f6f830c9fb89:logs",
            description = "Interactive guided practice on index-log conversion, base change, and domain screening.",
          ),
        ),
      exercises = MathTopic02IndicesPractice.exercises,
    )
}
