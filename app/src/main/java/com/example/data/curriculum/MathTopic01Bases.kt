package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 01:
 * Number Bases & Modular (Clock) Arithmetic (Mathematics Module 01 Opening Lesson).
 * Mapped explicitly to JAMB UTME Sec. 1.1 & WAEC WASSCE General Mathematics Sec. A.
 */
object MathTopic01Bases {

  val lesson: Lesson =
    Lesson(
      id = "math_01_bases_modular",
      moduleId = "math_mod_1",
      subjectId = "mathematics",
      title = "Number Bases & Modular (Clock) Arithmetic",
      durationMinutes = 45,
      syllabusTag = "JAMB Sec. 1.1 • WAEC Sec. A Number Bases & Modular Arithmetic",
      prerequisites =
        listOf(
          "Place values in ordinary decimal counting (units, tens, hundreds)",
          "Integer long division with quotients and remainders",
        ),
      dependencySummary =
        "Establishes positional radix notation and remainder arithmetic needed directly for Indices & Logarithms (Topic 02), Polynomial Equations (Topic 05), and Binary Digital Logic Gates.",
      learningOutcomes =
        listOf(
          "Explain base (radix) place values, validate digit bounds (0 ≤ digit < b), and expand integers/fractions into Base 10.",
          "Convert whole numbers and fractional decimals between Base 2, 4, 5, 8, 10, and 16 accurately, including direct Binary ↔ Octal ↔ Hex groupings.",
          "Perform addition, subtraction, multiplication, and division directly inside any non-decimal base without always reverting to Base 10.",
          "Form and solve unknown-base equations (linear and quadratic), screening roots cleanly against maximum digits present.",
          "Compute positive and negative modular residues (a ≡ r mod n), apply power-cycle shortcuts, complete Cayley tables (⊕_n, ⊗_n), and solve linear congruences.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 1.1 (Number Bases: operations in bases 2 to 10, conversion between bases including fractional parts) & Modular Arithmetic",
          waecSection = "WAEC WASSCE General Mathematics Sec. A (Number and Numeration: Number Bases 2–16, Operations, Unknown Bases & Modular Arithmetic Tables/Congruences)",
          jambObjectives =
            listOf(
              "Perform the four arithmetic operations (+, −, ×, ÷) in bases other than 10 (especially Base 2, Base 5, and Base 8).",
              "Convert numbers from one base to another via Base 10, including bicimal/base-b fractional expansions (e.g., 13.75₁₀ or 1101.11₂).",
              "Solve equations involving unknown bases such as 23_x + 14_x = 40₁₀ or 121_y = 49₁₀.",
              "Evaluate modular residues (including negative integers and high powers modulo n) and solve simple congruence equations ax ≡ b (mod n).",
            ),
          waecObjectives =
            listOf(
              "Expand base-b whole and fractional numerals into powers of b and perform repeated division/multiplication conversions accurately.",
              "Construct and interpret modular addition (⊕_n) and multiplication (⊗_n) Cayley tables and find modular inverses.",
              "Apply modular arithmetic to repeating cyclical schedules, market days, and remainder puzzles.",
              "Convert cleanly across Binary (Base 2), Octal (Base 8), and Hexadecimal (Base 16, digits A–F).",
            ),
          overlapSummary =
            "Both JAMB and WAEC test Base 10 ↔ Base b integer and fractional conversions, addition/subtraction with base-b carries/borrows, unknown-base equations, negative modular residues, and solving simple congruences mod n.",
          jambSpecificFocus =
            "Fast cross-base conversions (p → 10 → q), bicimal point expansions (2⁻¹, 2⁻²), finding largest valid base roots cleanly under time pressure, and reducing negative or product modulos before operating.",
          waecSpecificFocus =
            "Paper 2 tabular base-b multiplication and long division without calculators, filling missing cells in Modulo-n Cayley addition/multiplication tables, and solving cyclic calendar/shift word problems.",
          waecPracticalFocus =
            "Numerical Audit Discipline: Checking digit validity first (rejecting any root ≤ max digit printed), aligning columns strictly around the radix point, separating integer quotients from fractional parts, and verifying modular remainders stay in {0, 1, ..., n − 1}.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 1.1: Number Bases & Modular Arithmetic)",
              "WAEC WASSCE General Mathematics Syllabus (Section A: Number & Numeration)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "Tuttuh-Adegun, M. R. — Further Mathematics Project & MAN Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Base (Radix b)",
            definition = "Total count of distinct symbols {0, 1, ..., b − 1} used in a positional number system before carrying 1 bundle to the next left column.",
            simpleMeaning = "Bundle threshold: Base 10 bundles every 10; Base 2 bundles every 2; Base 5 bundles every 5.",
            examUsage = "Every digit printed in a valid base-b number MUST satisfy 0 ≤ digit < b!",
          ),
          VocabularyEntry(
            term = "Expanded (Place-Value) Form",
            definition = "Polynomial sum multiplying each digit by its corresponding base power bᵏ (decreasing from highest power down to b⁰ before the radix point).",
            simpleMeaning = "Unpacking each digit by multiplying by its column value (b⁰, b¹, b²...).",
            examUsage = "First line of almost EVERY unknown-base equation and Base p → Base 10 conversion!",
          ),
          VocabularyEntry(
            term = "Radix Point (Bicimal Point)",
            definition = "Separating dot between whole integer places (b⁰, b¹...) on the left and fractional places (b⁻¹, b⁻², ...) on the right.",
            simpleMeaning = "General name for the 'decimal point' when the base is not 10 (e.g., 101.11₂).",
            examUsage = "Right of the point represents b⁻¹ = 1/b, b⁻² = 1/b² — multiply fraction by b top-to-bottom!",
          ),
          VocabularyEntry(
            term = "Octal (Base 8) & Hexadecimal (Base 16)",
            definition = "Power-of-two computer bases: Octal uses {0–7} (3 binary bits per digit), while Hex uses {0–9, A=10, B=11, C=12, D=13, E=14, F=15} (4 binary bits per digit).",
            simpleMeaning = "Compact shorthand labels wrapping 3 bits (Octal) or 4 bits (Hex) cleanly.",
            examUsage = "Group binary bits from the radix point outward in 3s (Octal) or 4s (Hex) without touching Base 10!",
          ),
          VocabularyEntry(
            term = "Base-b Carry & Borrow",
            definition = "In base b, carrying moves 1 bundle of b to the next left column when column sum ≥ b; borrowing brings +b (NOT +10!) into the right column.",
            simpleMeaning = "Instead of trading tens, trade bundles of size b across columns.",
            examUsage = "When subtracting 24₅ from 41₅, borrowing 1 from '4' gives (5 + 1) − 4 = 2!",
          ),
          VocabularyEntry(
            term = "Congruence Modulo n (a ≡ r mod n)",
            definition = "Two integers a and r are congruent modulo n whenever their difference (a − r) is an exact multiple of n, meaning both leave the exact same remainder on division by n.",
            simpleMeaning = "Clock numbers landing on the exact same hour face after full loops of size n.",
            examUsage = "Standard least positive residue MUST satisfy 0 ≤ r < n!",
          ),
          VocabularyEntry(
            term = "Additive & Multiplicative Inverses mod n",
            definition = "Additive inverse (−a) satisfies a + (−a) ≡ 0 (mod n); Multiplicative inverse a⁻¹ satisfies a · a⁻¹ ≡ 1 (mod n) when gcd(a, n) = 1.",
            simpleMeaning = "Adding back to 0 mod n, or multiplying back to 1 mod n.",
            examUsage = "To solve 3x ≡ 2 (mod 5), note 3 × 2 = 6 ≡ 1 (mod 5), so multiply both sides by 2 → x ≡ 4!",
          ),
          VocabularyEntry(
            term = "Modulo Cayley Table (⊕_n, ⊗_n)",
            definition = "Square grid listing modular sums or products modulo n for every pair of residues {0, 1, ..., n − 1}.",
            simpleMeaning = "Multiplication/addition clock chart modulo n showing cycles and inverses at a glance.",
            examUsage = "Scan row a for entry '1' to read a's multiplicative inverse straight off the column header!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Place Values, Digit Bounds & Expanding Any Base b to Base 10",
            explanation =
              "**How Positional Bases Work**: Every digit inside a number carries a weight equal to **`digit × base^position`**. In everyday **Base 10**, columns represent `10² = 100`, `10¹ = 10`, `10⁰ = 1`. In general **Base `b`** (`Radix b`):\n" +
                "  **`(d_k ... d_2 d_1 d_0)_b = d_k b^k + ... + d_2 b^2 + d_1 b^1 + d_0 b^0`**.\n\n" +
                "**The Non-Negotiable Digit Rule (`0 ≤ d < b`)**: A valid numeral in Base `b` can ONLY contain digits strictly smaller than `b`:\n" +
                "• **Base 2 (Binary)**: `{0, 1}` ONLY (`102₂` is ILLEGAL!)\n" +
                "• **Base 5 (Quinary)**: `{0, 1, 2, 3, 4}` ONLY (`251₅` is ILLEGAL!)\n" +
                "• **Base 8 (Octal)**: `{0, 1, 2, 3, 4, 5, 6, 7}` ONLY\n" +
                "• **Base 16 (Hexadecimal)**: `{0–9, A=10, B=11, C=12, D=13, E=14, F=15}`.\n\n" +
                "**Fractional Places Right of the Radix Point**:\n" +
                "  **`(d_1 d_0 . f_1 f_2)_b = d_1 b^1 + d_0 b^0 + f_1 b⁻¹ + f_2 b⁻²`**.\n" +
                "Example (`1101.101₂ → Base 10`): `1(8) + 1(4) + 0(2) + 1(1) + 1(1/2) + 0(1/4) + 1(1/8) = 13 + 0.625 = 13.625₁₀`.",
            keyFormula = "(a_2 a_1 a_0 . f_1 f_2)_b = a_2 b^2 + a_1 b + a_0 + \\frac{f_1}{b} + \\frac{f_2}{b^2}, \\quad 0 \\le d_i < b",
            examTip =
              "Start labelling column powers from **`b⁰ = 1` IMMEDIATELY LEFT of the point/end** moving leftward (`0, 1, 2, 3...`), and **`b⁻¹, b⁻²`** moving rightward! Never label the units digit as `b¹`!",
            mechanismWhyHow =
              "Why can base-5 never print digit '5'? Because whenever 5 units accumulate in any column, they bundle immediately into 1 group of 5 in the left column, leaving 0 behind (written `10₅`, just as ten units write `10₁₀`)!",
            examIntelligence =
              "JAMB Sec. 1.1 opens regularly with binary/quinary/octal integer & bicimal expansion (`101.11₂ = ?`) or spotting impossible digits (`What is the smallest possible base for 342_b?` → max digit is `4`, so `b ≥ 5`).",
            recap =
              "Expand left of radix point by b⁰, b¹, b²... and right by b⁻¹, b⁻²... Valid digits satisfy 0 ≤ digit < b strictly.",
            keyDistinctions =
              listOf(
                "Minimum valid base for numeral e.g. 241_b equals (largest digit + 1) = 4 + 1 = 5 — NOT 4!",
                "Left-of-dot units column always has exponent b⁰ (= 1), whereas first right-of-dot digit has b⁻¹ (= 1/b).",
                "Hexadecimal letters A=10, B=11, C=12, D=13, E=14, F=15 stand for SINGLE digits in 16s/1s columns.",
              ),
            examTestAngles =
              listOf(
                "Convert a base-2, base-4, base-5, base-8, or hex numeral (including a fraction like 11.11₂) cleanly to Base 10.",
                "State the least possible base b for a printed mixed numeral such as 416_b (b ≥ 7).",
                "Spot which listed numeral is invalid in its stated base (e.g. 342₄ contains forbidden digit 4).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate the binary bicimal numeral 1011.11₂ completely in Base 10.",
                  options = listOf(
                    "11.25₁₀",
                    "11.75₁₀",
                    "13.75₁₀",
                    "11.11₁₀",
                  ),
                  correctIndex = 1,
                  hint = "Whole part: 8 + 0 + 2 + 1; Fractional part: 1×(1/2) + 1×(1/4)!",
                  explanation = "Left of the binary point: 1(2³) + 0(2²) + 1(2¹) + 1(2⁰) = 8 + 2 + 1 = 11. Right of the point: 1(2⁻¹) + 1(2⁻²) = 0.50 + 0.25 = 0.75 ⇒ 11.75₁₀.",
                  optionExplanations =
                    listOf(
                      "Incorrect — computes only 0.25 (2⁻²) and drops the 2⁻¹ = 0.50 place.",
                      "Correct — 8 + 2 + 1 + 0.5 + 0.25 = 11.75₁₀.",
                      "Incorrect — evaluates 1011₂ wrongly as 13 instead of 11.",
                      "Incorrect — copies '.11' as Base-10 hundredths instead of powers of 1/2.",
                    ),
                ),
                MicroDrill(
                  prompt = "A hexadecimal register stores 2B₁₆, while another numeral is printed as 346_k. What is 2B₁₆ in Base 10, and what is the SMALLEST valid integer base k for 346_k?",
                  options = listOf(
                    "2B₁₆ = 33₁₀; smallest k = 6",
                    "2B₁₆ = 43₁₀; smallest k = 7",
                    "2B₁₆ = 41₁₀; smallest k = 6",
                    "2B₁₆ = 43₁₀; smallest k = 8",
                  ),
                  correctIndex = 1,
                  hint = "Remember B = 11 in Hex (2 × 16 + 11), and every digit must be STRICTLY smaller than base k!",
                  explanation = "In Hexadecimal, 2B₁₆ = 2(16) + 11(1) = 32 + 11 = 43₁₀. In 346_k, the largest digit is 6, so k > 6 ⇒ smallest integer base is k = 7.",
                  optionExplanations =
                    listOf(
                      "Incorrect — treats B as 1 instead of 11, and forgets digit 6 is forbidden in Base 6.",
                      "Correct — 2(16) + 11 = 43₁₀ and max digit 6 requires base k ≥ 7.",
                      "Incorrect — uses B = 9 and allows digit 6 inside Base 6.",
                      "Incorrect — 8 is valid, yet 7 is already strictly greater than 6 and therefore smaller!",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Converting Base 10 Integers & Fractions into Any Base b",
            explanation =
              "**Two Opposite Directions Around the Radix Point**:\n\n" +
                "1. **Integer Part (`N₁₀ → Base b`) — Repeated Division (Read Remainders BOTTOM-UP ↑)**:\n" +
                "   Divide `N` repeatedly by `b`, recording quotient and remainder at each step until quotient hits `0`. Example (`75₁₀ → Base 5`):\n" +
                "   • `75 ÷ 5 = 15 rem 0`\n" +
                "   • `15 ÷ 5 = 3 rem 0`\n" +
                "   • `3 ÷ 5 = 0 rem 3`  ⇒ Reading **BOTTOM-UP**: **`300₅`**! (Check: `3 × 25 = 75` ✓).\n\n" +
                "2. **Fractional Part (`0.f₁₀ → Base b`) — Repeated Multiplication (Read Whole Parts TOP-DOWN ↓)**:\n" +
                "   Multiply ONLY the fractional part by `b` at each step, peel off the integer whole digit before the dot, and keep multiplying the remaining fraction! Example (`0.625₁₀ → Base 2`):\n" +
                "   • `0.625 × 2 = 1.25` → integer digit **`1`** (keep `0.25`)\n" +
                "   • `0.25 × 2 = 0.50` → integer digit **`0`** (keep `0.50`)\n" +
                "   • `0.50 × 2 = 1.00` → integer digit **`1`** (fraction hits `.00`, stop!)  ⇒ Reading **TOP-DOWN**: **`0.101₂`**!",
            keyFormula = "\\text{Whole } N \\div b \\;(\\text{remainders }\\uparrow)   \\quad | \\quad   \\text{Fraction } f \\times b \\;(\\text{whole digits }\\downarrow)",
            examTip =
              "Notice the arrow trap! Whole numbers go **BOTTOM-TO-TOP (`↑`)**; fractional parts after the point go **TOP-TO-BOTTOM (`↓`)**! And for quick Base-2 integers under 255, sum binary powers `128, 64, 32, 16, 8, 4, 2, 1`!",
            mechanismWhyHow =
              "Why do whole remainders read bottom-up whereas fractional integers read top-down? Dividing out b strips the smallest b⁰ units digit first (leaving largest bᵏ last); multiplying by b promotes the largest b⁻¹ halves digit past the decimal point first!",
            examIntelligence =
              "WAEC/JAMB love decimal conversions such as `23.75₁₀ → Base 2` (`10111.11₂`), `94₁₀ → Base 5` (`334₅`), and `189₁₀ → Base 8` (`275₈`). Always reverse-check your result in 5 seconds!",
            recap =
              "Divide integer repeatedly by b reading remainders bottom-up; multiply fraction repeatedly by b reading peeled integers top-down.",
            keyDistinctions =
              listOf(
                "Integer division reads remainders bottom-up (last remainder becomes leftmost most-significant digit).",
                "Fractional multiplication peels integer digits top-down (first carry becomes immediate .d₁ = b⁻¹ place).",
                "Remember Hex remainder mapping: 10→A, 11→B, 12→C, 13→D, 14→E, 15→F before ordering!",
              ),
            examTestAngles =
              listOf(
                "Convert a decimal number with fraction (e.g. 19.625₁₀) completely to binary.",
                "Convert Base 10 integers above 100 cleanly into Base 5, Base 8, or Base 16.",
                "Spot which repeated-division error reverses remainder order (writing 100010₂ instead of 010001₂).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Convert 29.375₁₀ completely into Binary (Base 2).",
                  options = listOf(
                    "11101.011₂",
                    "10111.110₂",
                    "11101.110₂",
                    "11011.011₂",
                  ),
                  correctIndex = 0,
                  hint = "29 = 16 + 8 + 4 + 0 + 1; for 0.375, compute ×2 = 0.75 (0), ×2 = 1.50 (1), ×2 = 1.00 (1) TOP-DOWN!",
                  explanation = "Integer: 29 = 16 + 8 + 4 + 1 = 11101₂. Fraction: 0.375×2 = 0.75 (0); 0.75×2 = 1.50 (1); 0.50×2 = 1.00 (1) ⇒ 0.011₂. Combined: 11101.011₂.",
                  optionExplanations =
                    listOf(
                      "Correct — 16+8+4+1 = 11101₂ and 0.375 = 1/4 + 1/8 = .011₂.",
                      "Incorrect — writes 23 (= 10111₂) and reverses fractional bits top-down vs bottom-up.",
                      "Incorrect — reads fractional digits backward (.110₂ = 0.75 instead of .011₂ = 0.375).",
                      "Incorrect — 11011₂ evaluates to 27 rather than 29.",
                    ),
                ),
                MicroDrill(
                  prompt = "Convert 205₁₀ directly into Hexadecimal (Base 16).",
                  options = listOf(
                    "C9₁₆",
                    "CD₁₆",
                    "DC₁₆",
                    "1213₁₆",
                  ),
                  correctIndex = 1,
                  hint = "Divide 205 by 16: quotient = 12 (remainder 13). Map 12 and 13 to A=10..F=15 letters!",
                  explanation = "205 ÷ 16 = 12 remainder 13. Next, 12 ÷ 16 = 0 remainder 12. Reading bottom-up: 12 = C, 13 = D ⇒ CD₁₆! (Check: 12×16 + 13 = 192 + 13 = 205).",
                  optionExplanations =
                    listOf(
                      "Incorrect — 12×16 + 9 = 201, missing 4.",
                      "Correct — 12(16) + 13 = 205, where 12→C and 13→D giving CD₁₆.",
                      "Incorrect — reads remainders top-down (D first) instead of bottom-up (C first).",
                      "Incorrect — leaves double-digit decimal remainders 12 and 13 unmapped into Hex letters.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Cross-Base Conversions (Base p → Base q) & Binary–Octal–Hex Shortcuts",
            explanation =
              "**General Route (`Base p → Base 10 → Base q`)**: Whenever bases `p` and `q` are unrelated (e.g., Base 5 → Base 8, or Base 4 → Base 3), NEVER attempt mental guesses! Expand from Base `p` into **Base 10** first, then divide repeatedly by **`q`**:\n" +
                "  Example (`234₅ → Base 8`): `2(25) + 3(5) + 4(1) = 69₁₀` → `69 ÷ 8 = 8 rem 5`, `8 ÷ 8 = 1 rem 0`, `1 ÷ 8 = 0 rem 1` ⇒ **`105₈`**!\n\n" +
                "**Speed Shortcut Between Powers of 2 (`Base 2 ↔ Base 8 ↔ Base 16`)**:\n" +
                "• **Binary ↔ Octal (`8 = 2³`)**: Group binary bits in **3s** outward from the point (pad outer missing slots with zeros!). E.g. `1101101₂` → `001 | 101 | 101` → `1 | 5 | 5` = **`155₈`**!\n" +
                "• **Binary ↔ Hexadecimal (`16 = 2⁴`)**: Group binary bits in **4s** outward from the point. E.g. `1101101₂` → `0110 | 1101` → `6 | 13(D)` = **`6D₁₆`**!",
            keyFormula = "\\text{Base } p \\xrightarrow{\\text{expand}} \\text{Base } 10 \\xrightarrow{\\div q} \\text{Base } q   |   3\\text{ bits} \\leftrightarrow 1\\text{ Octal}   |   4\\text{ bits} \\leftrightarrow 1\\text{ Hex}",
            examTip =
              "In Binary → Octal/Hex, **ALWAYS group from RIGHT TO LEFT** starting at the units end (pad leading zeros on the LEFT only — NEVER pad zeros on the right of an integer!). After a binary point, pad zeros on the RIGHT!",
            mechanismWhyHow =
              "Why do 3 binary bits form 1 Octal digit cleanly? Algebraically: d₅2⁵ + d₄2⁴ + d₃2³ + d₂2² + d₁2 + d₀ = (d₅2² + d₄2 + d₃)·8¹ + (d₂2² + d₁2 + d₀)·8⁰ — the binary polynomial factors automatically into exact powers of 8!",
            examIntelligence =
              "High-yield JAMB/WAEC time-savers: converting `342₅ → Base 2`, `1110101₂ → Base 8`, and `F3₁₆ → Base 2` (`1111 0011₂`) without wasting minutes multiplying large powers!",
            recap =
              "General p → q goes via Base 10 bridge. Binary ↔ Octal maps 3-bit blocks; Binary ↔ Hex maps 4-bit blocks outward from the radix point.",
            keyDistinctions =
              listOf(
                "Powers of 2 (2 ↔ 4 ↔ 8 ↔ 16) convert directly by bit-grouping, whereas unrelated bases (e.g. 5 ↔ 6) MUST pass through Base 10.",
                "Left-padding zeros on integers (`10110₂ → 010 110`) preserves value; adding trailing zeros multiplies by 2!",
                "Every Octal digit converts to EXACTLY 3 binary digits (keep leading zeros inside middle blocks: 5₈ → 101₂, 1₈ → 001₂).",
              ),
            examTestAngles =
              listOf(
                "Convert a numeral from Base 5 or Base 6 into Base 2 or Base 8 via the Base 10 bridge.",
                "Express a 7- or 8-bit binary string straight into Base 8 (Octal) or Base 16 (Hex).",
                "Expand Hexadecimal e.g. 3A₁₆ directly into 8-bit binary (`0011 1010₂`).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Convert 243₅ cleanly into Base 8 (Octal).",
                  options = listOf(
                    "73₈",
                    "109₈",
                    "111₈",
                    "67₈",
                  ),
                  correctIndex = 2,
                  hint = "Step 1: Expand 243₅ to Base 10 (2×25 + 4×5 + 3). Step 2: Divide that result repeatedly by 8!",
                  explanation = "243₅ = 2(25) + 4(5) + 3(1) = 50 + 20 + 3 = 73₁₀. Converting 73₁₀ to Base 8: 73 ÷ 8 = 9 rem 1; 9 ÷ 8 = 1 rem 1; 1 ÷ 8 = 0 rem 1 ⇒ 111₈.",
                  optionExplanations =
                    listOf(
                      "Incorrect — stops after finding 73 in Base 10 without dividing by 8.",
                      "Incorrect — contains illegal digit '9', which cannot exist in Base 8!",
                      "Correct — 243₅ = 73₁₀ = 64 + 8 + 1 = 111₈.",
                      "Incorrect — 67₈ equals 6(8)+7 = 55₁₀ rather than 73₁₀.",
                    ),
                ),
                MicroDrill(
                  prompt = "Using direct bit-grouping without Base 10, express binary 1011011₂ simultaneously in Octal (Base 8) and Hexadecimal (Base 16).",
                  options = listOf(
                    "133₈ and 5B₁₆",
                    "55₈ and B5₁₆",
                    "133₈ and 5C₁₆",
                    "233₈ and 5B₁₆",
                  ),
                  correctIndex = 0,
                  hint = "Octal (3-bit triples from right): 001 | 011 | 011. Hex (4-bit groups from right): 0101 | 1011!",
                  explanation = "In 3s from right: 001(=1), 011(=3), 011(=3) ⇒ 133₈. In 4s from right: 0101(=5), 1011(=8+2+1=11=B) ⇒ 5B₁₆.",
                  optionExplanations =
                    listOf(
                      "Correct — 001|011|011 gives 133₈ and 0101|1011 gives 5B₁₆.",
                      "Incorrect — groups left-to-right wrongly (truncating trailing bit).",
                      "Incorrect — 1011₂ equals 11 (B), whereas C equals 12 (1100₂).",
                      "Incorrect — misreads leading padded group 001₂ as 2 instead of 1.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Arithmetic Operations (+, −, ×, ÷) Inside Non-Decimal Bases",
            explanation =
              "Perform arithmetic **directly in Base `b`** whenever possible by remembering **every bundle of `b` carries `1` left**:\n\n" +
                "1. **Addition (`+`)**: Sum digits right-to-left. Whenever `sum ≥ b`, write **`sum mod b`** and carry **`sum ÷ b`** (`quotient`) left!\n" +
                "   Example (`234₅ + 143₅`): Units `4+3=7 = 1(5)+2` → write **`2`**, carry `1`; Fives `3+4+1=8 = 1(5)+3` → write **`3`**, carry `1`; 25s `2+1+1=4` ⇒ **`432₅`**.\n" +
                "2. **Subtraction (`−`)**: If top digit < bottom digit, **borrow `1` from the left column, which adds `+b` (NOT `+10`!)** to the current column!\n" +
                "   Example (`412₅ − 134₅`): Units `2 < 4` → borrow `1` (`0` left in 5s), `(5+2)−4 = 3`; Fives `0 < 3` → borrow `1` (`3` left in 25s), `(5+0)−3 = 2`; 25s `3−1 = 2` ⇒ **`223₅`**.\n" +
                "3. **Multiplication (`×`) & Long Division (`÷`)**:\n" +
                "   Multiply partial rows normally, then **immediately express each product in Base `b`** (divide by `b`!). E.g. in Base 6, `4 × 5 = 20 = 3(6) + 2` → write `2`, carry `3`! When dividing (`10010₂ ÷ 11₂ = 18 ÷ 3 = 6 = 110₂`), bring down 1 bit at a time checking binary subtraction.",
            keyFormula = "\\text{Sum } S \\ge b \\implies \\text{write } (S \\bmod b),\\; \\text{carry } \\lfloor S/b \\rfloor   |   \\text{Borrow } 1 \\text{ left } = +b",
            examTip =
              "To check subtraction/multiplication/division in 5 seconds during an MCQ exam: convert small operands into Base 10 (`1011₂ = 11`, `1110₂ = 14`), operate in Base 10 (`25`), and convert back (`11001₂`)! In WAEC Paper 2, show direct column carries/borrows for M1 marks!",
            mechanismWhyHow =
              "Why does borrowing 1 from the second column add +5 in Base 5 instead of +10? Because the second column stands for groups of 5¹ = 5! Trading one 5-coin gives five 1-coins cleanly.",
            examIntelligence =
              "JAMB & WAEC regularly test binary subtraction with chained borrows (`10010₂ − 1101₂`), base-5/base-6 multiplication (`34₅ × 23₅`), and binary division (`101010₂ ÷ 111₂`).",
            recap =
              "Carry multiples of b when sum/product ≥ b; borrow +b (never +10) on subtraction; verify fast via Base 10 when small.",
            keyDistinctions =
              listOf(
                "Borrowing in Base b adds b (e.g. +2 in binary, +5 in Base 5, +8 in Octal) — NEVER +10!",
                "Zero-chain borrow in Binary: borrowing across 1000₂ leaves 0 in the leftmost bit and turns intermediate 0s into 1s (and rightmost bit into 2 = 10₂).",
                "Product carry equals integer quotient ÷ b, NEVER automatically 'carry 1' (e.g. 4×5 = 20 = 3×6 + 2 carries 3 in Base 6!).",
              ),
            examTestAngles =
              listOf(
                "Add or subtract two 4-digit binary or base-5 numerals involving consecutive borrows.",
                "Multiply two two-digit numerals inside Base 5, Base 6, or Base 2 without Base-10 shortcuts.",
                "Divide one binary numeral by another (e.g. 11110₂ ÷ 101₂ = 110₂).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Subtract 134₅ from 412₅ directly in Base 5.",
                  options = listOf(
                    "278₅",
                    "223₅",
                    "233₅",
                    "323₅",
                  ),
                  correctIndex = 1,
                  hint = "Borrowing 1 from the left column adds +5 (NOT +10!): (5+2)−4 = 3, then (5+0)−3 = 2!",
                  explanation = "Rightmost: borrow 1 from '1' (becomes 0), (5 + 2) − 4 = 3. Middle: 0 < 3, so borrow 1 from '4' (becomes 3), (5 + 0) − 3 = 2. Leftmost: 3 − 1 = 2 ⇒ 223₅! Check in Base 10: 107 − 44 = 63 = 2(25)+2(5)+3.",
                  optionExplanations =
                    listOf(
                      "Incorrect — borrows 10 as in Base 10 and prints illegal digits 7 and 8 inside Base 5!",
                      "Correct — borrowing +5 in each needed column yields 223₅ cleanly.",
                      "Incorrect — miscomputes middle borrow as 6 − 3 = 3 instead of 5 − 3 = 2.",
                      "Incorrect — forgets to reduce the leftmost digit 4 down to 3 after borrowing.",
                    ),
                ),
                MicroDrill(
                  prompt = "Multiply 34₅ × 23₅ directly in Base 5.",
                  options = listOf(
                    "1422₅",
                    "1442₅",
                    "2002₅",
                    "782₅",
                  ),
                  correctIndex = 1,
                  hint = "Row 1 (3 × 34₅) = 212₅; Row 2 (20₅ × 34₅) = 1230₅; add both rows inside Base 5!",
                  explanation = "Row 1 (3 × 34₅): 3×4=12 = 2(5)+2 (write 2, carry 2); 3×3+2=11 = 2(5)+1 ⇒ 212₅. Row 2 (20₅ × 34₅): 2×4=8 = 1(5)+3; 2×3+1=7 = 1(5)+2 ⇒ 1230₅. Sum: 1230₅ + 212₅ = 1442₅! (Check: 19₁₀ × 13₁₀ = 247₁₀ = 125 + 100 + 20 + 2 = 1442₅).",
                  optionExplanations =
                    listOf(
                      "Incorrect — drops carry inside the 5s column during addition.",
                      "Correct — partial products 212₅ + 1230₅ sum cleanly to 1442₅ (= 247₁₀).",
                      "Incorrect — mistakenly carries 2+2=4 over into 5s bundle (which only occurs at sum ≥ 5!).",
                      "Incorrect — computes ordinary Base-10 product 34 × 23 = 782 instead of Base 5.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Solving Unknown-Base Equations & Root Validity Screening",
            explanation =
              "**Algebra Inside Base Notation**: Whenever an equation contains an unknown base subscript (`x`, `y`, `b`, or `n`), convert EVERY base numeral on both sides into its Base-10 polynomial expansion using powers of the base:\n\n" +
                "**Case A — Linear Unknown-Base Equation**:\n" +
                "  Solve `23_x + 14_x = 40₁₀`:\n" +
                "  • Expand: `(2x + 3) + (x + 4) = 40` ⇒ `3x + 7 = 40` ⇒ `3x = 33` ⇒ **`x = 11`**.\n\n" +
                "**Case B — Quadratic Unknown-Base Equation**:\n" +
                "  Solve `13_b × 12_b = 56₁₀` or `124_x = 52₁₀`:\n" +
                "  • `x² + 2x + 4 = 52` ⇒ `x² + 2x − 48 = 0` ⇒ `(x − 6)(x + 8) = 0` ⇒ `x = 6` or `x = −8`.\n\n" +
                "**CRITICAL ROOT SCREENING CHECK (TWO MANDATORY RULES)**:\n" +
                "1. Number bases must be **positive integers ≥ 2** (reject `−8`, `0`, `1`, fractions).\n" +
                "2. Base `x` MUST be **strictly greater than EVERY digit** in the question (`max digit = 4 < 6` ✓; if a root gave `x = 4` while digit `4` appeared, `x = 4` is INVALID!).",
            keyFormula = "\\text{Expand to Base } 10 \\implies \\text{Solve polynomial} \\implies \\text{Accept ONLY integer } b > \\max(\\text{digits})",
            examTip =
              "Before touching quadratic factoring on `121_y = 49₁₀`, look at `y² + 2y + 1 = 49`! Spot the perfect square `(y + 1)² = 49` ⇒ `y + 1 = 7` ⇒ **`y = 6`** in 3 seconds flat! And NEVER keep a negative root or a root `≤ max digit`!",
            mechanismWhyHow =
              "Why can solving a valid-looking base equation produce both a negative root and a positive integer root? Squaring or expanding turns discrete counting slots into continuous algebra over all real numbers ℝ, whereas physical bases exist only on integers b > max(digit)!",
            examIntelligence =
              "One of the highest-frequency JAMB & WAEC questions! Watch for `23_x + 14_x = 40₁₀`, `121_y = 49₁₀`, `13_b × 12_b = 56₁₀`, and missing bases between two non-decimal expressions like `24_x = 32_6`.",
            recap =
              "Expand all base terms into Base-10 polynomials in x, solve linearly or factor quadratically, then discard any non-integer, ≤1, negative, or ≤ max-digit root.",
            keyDistinctions =
              listOf(
                "Root x = 4 MUST be rejected if numeral 243_x appears (digit 4 forbids base 4).",
                "Notice when RHS is ALSO in another base (e.g. 24_x = 101₂): convert RHS 101₂ = 5₁₀ BEFORE solving 2x + 4 = ...!",
                "Check algebraic binomial expansion carefully: (y + 1)² = 121_y ONLY holds when leading coefficient is 1!",
              ),
            examTestAngles =
              listOf(
                "Solve linear unknown base equation involving two base-x terms adding to a decimal or binary target.",
                "Solve quadratic unknown base equation such as 124_x = 52₁₀ or 13_b × 12_b = 56₁₀.",
                "Identify why an algebraically valid root (e.g. −8 or 3) must be discarded cleanly in a digit-bound audit.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the valid number base x satisfying the equation 124_x = 52₁₀.",
                  options = listOf(
                    "x = 4",
                    "x = 6",
                    "x = 8",
                    "x = −8 or 6",
                  ),
                  correctIndex = 1,
                  hint = "Expand x² + 2x + 4 = 52, factor x² + 2x − 48 = 0, and reject negative roots!",
                  explanation = "x² + 2x + 4 = 52 ⇒ x² + 2x − 48 = 0 ⇒ (x − 6)(x + 8) = 0. Since a number base must be a positive integer strictly greater than the largest digit 4, discard −8 and keep x = 6 (Check: 36 + 12 + 4 = 52).",
                  optionExplanations =
                    listOf(
                      "Incorrect — both too small for equation (16+8+4=28 ≠ 52) and forbidden by digit 4.",
                      "Correct — (x − 6)(x + 8) = 0 gives x = 6, which exceeds largest digit 4.",
                      "Incorrect — reverses signs during factoring (+8 instead of +6).",
                      "Incorrect — fails to discard the invalid negative base −8.",
                    ),
                ),
                MicroDrill(
                  prompt = "Solve for the valid number base b if 13_b × 12_b = 56₁₀.",
                  options = listOf(
                    "b = 4",
                    "b = 5",
                    "b = 6",
                    "b = 10",
                  ),
                  correctIndex = 1,
                  hint = "Expand (b + 3)(b + 2) = 56 — or test consecutive factors of 56 = 8 × 7!",
                  explanation = "(b + 3)(b + 2) = 56 ⇒ b² + 5b − 50 = 0 ⇒ (b − 5)(b + 10) = 0 ⇒ b = 5 (since b > 3 and b > 0). Notice immediately: 8 × 7 = 56 when b = 5!",
                  optionExplanations =
                    listOf(
                      "Incorrect — b = 4 gives (4+3)(4+2) = 7 × 6 = 42 ≠ 56.",
                      "Correct — (5 + 3)(5 + 2) = 8 × 7 = 56₁₀ cleanly!",
                      "Incorrect — b = 6 gives 9 × 8 = 72 ≠ 56.",
                      "Incorrect — 13 × 12 = 156 ≠ 56.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Modular (Clock) Arithmetic: Positive/Negative Residues & Power Shortcuts",
            explanation =
              "**Clock Wrap-Around Remainder**: Think of an `n`-hour clock numbered `0, 1, 2, ..., n − 1`. By definition:\n" +
                "  **`a ≡ r (mod n)`**  iff  **`a = q n + r`**, where **`0 ≤ r < n`** (`r` is the **least non-negative residue**).\n\n" +
                "**Three Essential Modular Laws**:\n" +
                "1. **Reduce-First Rule (`+`, `−`, `×`)**: NEVER multiply huge integers first! Replace every term with its tiny mod-`n` residue BEFORE adding, subtracting, or multiplying:\n" +
                "   • `(47 × 38) mod 6`: `47 ≡ 5`, `38 ≡ 2` ⇒ `5 × 2 = 10 ≡ 4 (mod 6)`!\n" +
                "2. **Negative Integer Rule**: NEVER report a negative answer! Keep adding multiples of modulus `n` until landing inside `0 .. (n − 1)`:\n" +
                "   • `−26 (mod 7)`: `−26 + 4(7) = −26 + 28` = **`2 (mod 7)`** (Check: `−26 = (−4)×7 + 2` ✓).\n" +
                "3. **Large Power Cycle (`a^k mod n`)**: Find a small power `a^m ≡ 1 (mod n)` or `−1 (mod n)`!\n" +
                "   • `2⁵⁰ (mod 7)`: Since `2³ = 8 ≡ 1 (mod 7)`, write `2⁵⁰ = (2³)¹⁶ × 2² ≡ 1¹⁶ × 4` = **`4 (mod 7)`**!",
            keyFormula = "a \\equiv r \\pmod{n} \\iff a = qn + r,\\; 0 \\le r < n   |   (a\\cdot b)\\bmod n = [(a\\bmod n)(b\\bmod n)]\\bmod n",
            examTip =
              "Careful with negative remainders! If division gives `−26 ÷ 7 = −3 rem −5`, remember `−5` is NOT the standard residue — add `+7` to get **`+2 (mod 7)`**!",
            mechanismWhyHow =
              "Why can you replace 47 with 5 inside (47 × 38) mod 6? Writing 47 = 7(6) + 5 and 38 = 6(6) + 2 expands 47 × 38 = (multiple of 6) + (5 × 2), so every term with factor 6 vanishes completely modulo 6!",
            examIntelligence =
              "JAMB Sec. 1.1 & WAEC regularly feature negative residues like `(−17) mod 5` or `(−26) mod 7`, compound products like `47 × 38 (mod 6)`, and large powers `3²⁰ (mod 5)`.",
            recap =
              "Least residue r always lies in 0..(n−1). Reduce operands mod n BEFORE multiplying; shift negative values upward by +kn; collapse large powers via small cycles ending at ≡ 1 or ≡ −1.",
            keyDistinctions =
              listOf(
                "Least positive residue in mod 7 MUST belong to {0, 1, 2, 3, 4, 5, 6} — NEVER −5 or 7!",
                "−26 mod 7 equals +2 (since −26 = −4×7 + 2), NOT −5 and NOT +5.",
                "Always check mod-n powers by testing exponent 2, 3, 4 until residue hits 1 or n−1 (≡ −1).",
              ),
            examTestAngles =
              listOf(
                "Simplify a negative integer modulo n such as −26 (mod 7) or 5 − 23 (mod 6).",
                "Evaluate products/differences modulo n using pre-reduction rather than multiplying 3-digit numbers.",
                "Determine a high power residue such as 2⁵⁰ (mod 7) or 3²⁰ (mod 5) via power cycling.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the least non-negative residue of (−26) modulo 7.",
                  options = listOf(
                    "−5",
                    "2",
                    "5",
                    "6",
                  ),
                  correctIndex = 1,
                  hint = "Add multiples of 7 to −26 until the sum lands inside {0, 1, 2, 3, 4, 5, 6}!",
                  explanation = "Adding 4 × 7 = 28 to −26 gives −26 + 28 = 2 (equivalently −26 = (−4)×7 + 2), so (−26) ≡ 2 (mod 7).",
                  optionExplanations =
                    listOf(
                      "Incorrect — leaves a negative remainder instead of shifting into 0..6.",
                      "Correct — −26 + 28 = 2 lies cleanly inside {0, 1, 2, 3, 4, 5, 6}.",
                      "Incorrect — wraps 26 mod 7 = 5 positively without accounting for the minus sign!",
                      "Incorrect — −26 + 32 is not a multiple of 7 (6 ≡ −1 would correspond to −22).",
                    ),
                ),
                MicroDrill(
                  prompt = "Without using a calculator, evaluate BOTH  (47 × 38) (mod 6)  and  2⁵⁰ (mod 7).",
                  options = listOf(
                    "(47 × 38) ≡ 4 (mod 6) and 2⁵⁰ ≡ 4 (mod 7)",
                    "(47 × 38) ≡ 2 (mod 6) and 2⁵⁰ ≡ 1 (mod 7)",
                    "(47 × 38) ≡ 4 (mod 6) and 2⁵⁰ ≡ 2 (mod 7)",
                    "(47 × 38) ≡ 3 (mod 6) and 2⁵⁰ ≡ 4 (mod 7)",
                  ),
                  correctIndex = 0,
                  hint = "Reduce 47 ≡ 5, 38 ≡ 2 (mod 6) FIRST; and notice 2³ = 8 ≡ 1 (mod 7) so divide 50 by 3!",
                  explanation = "For (47 × 38) mod 6: 47 ≡ 5 and 38 ≡ 2 ⇒ 5 × 2 = 10 ≡ 4 (mod 6). For 2⁵⁰ mod 7: since 2³ = 8 ≡ 1 (mod 7) and 50 = 3(16) + 2, 2⁵⁰ = (2³)¹⁶ × 2² ≡ 1¹⁶ × 4 = 4 (mod 7).",
                  optionExplanations =
                    listOf(
                      "Correct — 5×2 = 10 ≡ 4 (mod 6) and (2³)¹⁶ × 2² ≡ 1 × 4 = 4 (mod 7).",
                      "Incorrect — miscomputes 10 mod 6 and uses remainder 0 instead of 2 when dividing 50 by 3.",
                      "Incorrect — leaves off one factor of 2 in 2².",
                      "Incorrect — assumes an odd number times an even number leaves odd remainder 3 mod 6.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Modular Cayley Tables (⊕_n, ⊗_n), Linear Congruences & Cycle Applications",
            explanation =
              "**Modular Tables (`⊕_n` and `⊗_n`)**: WAEC frequently tests square operation tables on `{0, 1, ..., n − 1}` (or `{1, 2, 3, 4}` under `⊗₅`). Every cell `(row a, col b)` displays **`(a + b) mod n`** or **`(a × b) mod n`**!\n" +
                "• **Additive Inverse of `a` (`mod n`)**: Find entry **`0`** in row `a` (`n − a` when `a > 0`).\n" +
                "• **Multiplicative Inverse of `a` (`a⁻¹ mod n`)**: Find entry **`1`** in row `a` of the `⊗_n` table!\n\n" +
                "**Solving Linear Congruences (`a x ≡ b mod n`)**:\n" +
                "  Solve **`3x ≡ 4 (mod 7)`**: Multiply both sides by `3⁻¹ mod 7` (`3 × 5 = 15 ≡ 1 mod 7`, so `5` is inverse!) ⇒ `x ≡ 4 × 5 = 20 ≡ 6 (mod 7)`. Or test `x ∈ {0..6}`! (Quick check: `3 × 6 = 18 = 2(7) + 4 ✓`).\n\n" +
                "**Cyclical Calendars & Work Rosters**: Igbo/Yoruba 4-day markets (`0=Eke, 1=Orie, 2=Afọ, 3=Nkwo`) or 7-day shift rosters obey `(Start + Days) mod cycle` cleanly!",
            keyFormula = "ax \\equiv b \\pmod{n} \\xrightarrow{\\times a^{-1}} x \\equiv (a^{-1} b) \\pmod{n}   |   \\text{Future Day} = (\\text{Start} + \\Delta) \\bmod N",
            examTip =
              "**NEVER divide both sides of a congruence casually** unless the divisor has zero common factor with `n` (`gcd(k, n) = 1`)! Instead, find the **multiplicative inverse `a⁻¹ mod n`** OR add multiples of `n` to the right side until `b + k n` divides cleanly by `a` (e.g. `3x ≡ 4 ≡ 4+14 = 18 (mod 7) ⇒ x = 6`)!",
            mechanismWhyHow =
              "Look why adding +kn solves 3x ≡ 4 (mod 7) effortlessly: adding 7 or 14 changes nothing modulo 7! Stepping 4 → 11 → 18 hits 18 (divisible by 3!) giving x = 18/3 = 6 instantly without even guessing inverses!",
            examIntelligence =
              "Top WAEC Paper 2 favorite: constructing/reading a mod-5 or mod-6 Cayley table, finding the truth set `{x : 4 ⊗₆ x = 2}` (watch for TWO solutions when `gcd(4,6)=2 > 1`: `x = 2` AND `x = 5`!), and market/weekday rotation word problems.",
            recap =
              "Read inverses directly from '0' (⊕_n) or '1' (⊗_n) inside Cayley rows; solve ax ≡ b (mod n) by multiplying by a⁻¹ or adding multiples of n to b until divisible by a.",
            keyDistinctions =
              listOf(
                "When modulus n is prime (like mod 5 or mod 7), every nonzero digit has a UNIQUE inverse and ax ≡ b has exactly 1 solution.",
                "When modulus n is composite (like mod 6), divisors sharing a factor with 6 (e.g. 2x ≡ 4 mod 6) can yield MULTIPLE solutions (x = 2 and x = 5!).",
                "For cycle calendars, index starting day at 0 and count forward strictly by Δ mod cycle length.",
              ),
            examTestAngles =
              listOf(
                "Solve linear congruence ax ≡ b (mod n) for least positive x (including multiple solutions in composite moduli).",
                "Read missing entries, identity elements, and inverses straight from a ⊕_n or ⊗_n Cayley table.",
                "Predict a market day, pump duty shift, or weekday N days after a given day.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find the least positive value of x satisfying the linear congruence 3x ≡ 4 (mod 7).",
                  options = listOf(
                    "x = 2",
                    "x = 5",
                    "x = 6",
                    "x = 4",
                  ),
                  correctIndex = 2,
                  hint = "Add multiples of 7 to 4 until 3 divides cleanly: 4 → 11 → 18! Divide 18 by 3.",
                  explanation = "Since 4 ≡ 4 + 14 = 18 (mod 7), 3x ≡ 18 (mod 7). Dividing both sides by 3 (valid since gcd(3, 7) = 1) gives x ≡ 6 (mod 7). Check: 3(6) = 18 = 2(7) + 4.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 3 × 2 = 6 ≡ 6 (mod 7), not 4.",
                      "Incorrect — 5 is the inverse of 3 (3 × 5 = 15 ≡ 1 mod 7), which solves 3x ≡ 1 rather than 3x ≡ 4.",
                      "Correct — 3 × 6 = 18 = 2(7) + 4 ≡ 4 (mod 7).",
                      "Incorrect — 3 × 4 = 12 ≡ 5 (mod 7), not 4.",
                    ),
                ),
                MicroDrill(
                  prompt = "An Enugu market follows the strict 4-day modulo-4 cycle: 0 = Eke, 1 = Orie, 2 = Afọ, 3 = Nkwo. If today is Orie (1), which market day falls EXACTLY 63 days from today?",
                  options = listOf(
                    "Eke (0)",
                    "Orie (1)",
                    "Afọ (2)",
                    "Nkwo (3)",
                  ),
                  correctIndex = 0,
                  hint = "Compute (1 + 63) mod 4 — or reduce 63 mod 4 = 3 first and add to 1!",
                  explanation = "(1 + 63) = 64 = 16 × 4 + 0 ≡ 0 (mod 4), which maps directly to Eke! Equivalently, 63 ≡ 3 (mod 4), so advancing 3 days past Orie (1 → 2 → 3 → 0) lands on Eke.",
                  optionExplanations =
                    listOf(
                      "Correct — (1 + 63) = 64 ≡ 0 (mod 4), landing cleanly on Eke!",
                      "Incorrect — landing back on Orie happens after multiples of 4 (e.g. 64 days), not 63 days.",
                      "Incorrect — Afọ corresponds to remainder 2 (1 + 65 days).",
                      "Incorrect — Nkwo would ignore today's start offset 1 (using 63 mod 4 = 3 instead of 1 + 63).",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic01BasesPractice.workedExamples,
      scenarios = MathTopic01BasesPractice.scenarios,
      misconceptions = MathTopic01BasesPractice.misconceptions,
      guidedPractice = MathTopic01BasesPractice.guidedPractice,
      masteryProject = MathTopic01BasesPractice.masteryProject,
      cheatSheet = MathTopic01BasesPractice.cheatSheet,
      labType = PracticalLabType.NUMBER_BASE_INDICES_LAB,
      labBrief =
        "Explore all three Number Systems benches below: (1) Interactive Base 2–16 Step-by-Step Division & Place-Value Converter, (2) Direct Base-b Addition/Subtraction/Multiplication Carry Bench, and (3) Interactive Modulo-n Clock Wheel & Congruence Inverse Solver!",
      exercises = MathTopic01BasesPractice.exercises,
    )
}
