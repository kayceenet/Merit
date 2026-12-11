package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 07:
 * Matrices, Determinants, Inverses, Cramer's Rule & 2D Linear Transformations (Mathematics Module 03).
 * Mapped explicitly to JAMB UTME Sec. 2.8 & WAEC WASSCE Further / General Mathematics Sec. B.
 */
object MathTopic07Matrices {

  val lesson: Lesson =
    Lesson(
      id = "math_07_matrices_determinants",
      moduleId = "math_mod_3",
      subjectId = "mathematics",
      title = "Matrices, Determinants & Linear Transformations",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 2.8 • WAEC Matrices, Determinants & Linear Transformations",
      prerequisites =
        listOf(
          "Linear simultaneous equations and sign-balanced substitution from Topic 04",
          "Cartesian coordinate pairs (x, y) and geometric reflections/rotations",
        ),
      dependencySummary =
        "Powers linear simultaneous solving (Cramer's Rule), Coordinate Geometry polygon transformations, 3D computer graphics pipelines, and engineering structural equilibrium solvers.",
      learningOutcomes =
        listOf(
          "Classify matrix orders (R×C), special matrix types (I, O, Symmetric, Triangular), and execute transpose reversal (AB)ᵀ = BᵀAᵀ.",
          "Predict product dimensions (m×n)(n×p) → (m×p) and compute row-by-column products accurately without assuming AB = BA.",
          "Calculate 2×2 determinants (ad − bc), solve singular matrix equations (|A| = 0), and apply scaling law det(kA) = kⁿ det(A).",
          "Invert non-singular 2×2 matrices via Swap–Negate–Divide and solve one-sided equations AX = B cleanly via X = A⁻¹B.",
          "Evaluate 3×3 determinants using alternating (+, −, +) cofactors, zero-rich rows, and triangular diagonal products.",
          "Solve simultaneous linear systems via Cramer's Rule (x = D_x / D) and classify parallel vs coincident D = 0 systems.",
          "Construct 2D reflection, rotation, and composite transformation matrices M₂ · M₁ and scale geometric area by |det(M)|.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 2.8 (Matrices & Determinants: Algebra up to 3×3, Inverses, Systems & Transformations)",
          waecSection = "WAEC WASSCE General & Further Mathematics Sec. B (Matrices, Determinants, Cramer's Rule & Linear Transformations)",
          jambObjectives =
            listOf(
              "Add, subtract, scalar-multiply, and multiply compatible matrices up to 3×3 order.",
              "Evaluate 2×2 and 3×3 determinants and find unknown entries making matrices singular (|A| = 0).",
              "Compute 2×2 inverses and solve simultaneous systems via matrix inversion or Cramer's Rule.",
              "Apply 2×2 matrices to 2D reflections, rotations, enlargements, and area transformations.",
            ),
          waecObjectives =
            listOf(
              "Verify non-commutativity (AB ≠ BA) and transpose/inverse reversal laws ((AB)⁻¹ = B⁻¹A⁻¹, (AB)ᵀ = BᵀAᵀ).",
              "Prove step-by-step row-1 or zero-row cofactor expansion on 3×3 determinants with strict (+, −, +) sign discipline.",
              "Solve two-variable simultaneous equations rigorously with Cramer's Rule x = D_x / D, y = D_y / D.",
              "Determine composite transformation matrices (T₁ followed by T₂ ⇒ M = M₂M₁) and transformed polygon areas |det(M)|.",
            ),
          overlapSummary =
            "Both boards emphasize inner-dimension product conformity, row-by-column multiplication, 2×2 singular determinants (ad − bc = 0), Swap–Negate–Divide 2×2 inverses, det(kA) = kⁿ det(A), triangular/cofactor 3×3 determinants, Cramer's Rule, and 2D unit-basis transformation matrices.",
          jambSpecificFocus =
            "High-speed triangular determinant products, recognizing det(kA) = k² det(A) for 2×2 matrices, checking unit-basis images T(1, 0) & T(0, 1) without rote memorization, and instant |det(M)| area scaling.",
          waecSpecificFocus =
            "Full Paper 2 row-by-column intermediate arithmetic, explicit (+, −, +) minor expansion steps, showing A·A⁻¹ = I check, and left- vs right-side multiplication order in AX = B vs XA = B.",
          waecPracticalFocus =
            "Precision & Order Discipline: Always read dimensions Rows × Columns; never swap b ↔ c in 2×2 adjugates; raise scalar k to power n in det(kA) = kⁿ det(A); place the SECOND transformation matrix on the LEFT in composite M₂·M₁!",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 2.8: Matrices & Determinants)",
              "WAEC WASSCE General & Further Mathematics Syllabus (Matrices & Linear Transformations)",
              "Tuttuh-Adegun, M. R. — Further Mathematics Project Books 1–2",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Matrix Order (m × n)",
            definition = "Rectangular grid dimension written strictly as Rows (m) first by Columns (n) second.",
            simpleMeaning = "Always read ACROSS rows first, then DOWN columns ('R × C').",
            examUsage = "For A × B to exist, columns of A must match rows of B: (m×n) × (n×p) → (m×p)!",
          ),
          VocabularyEntry(
            term = "Transpose (Aᵀ) & Symmetric Matrix",
            definition = "Matrix formed by turning every row of A into a column; A is symmetric iff Aᵀ = A.",
            simpleMeaning = "Flip the table across its main top-left → bottom-right diagonal.",
            examUsage = "Watch product reversal: (AB)ᵀ = Bᵀ Aᵀ (never Aᵀ Bᵀ!).",
          ),
          VocabularyEntry(
            term = "Determinant (det(A) or |A|)",
            definition = "Scalar invariant ad − bc for 2×2 (measuring signed area scaling factor and invertibility).",
            simpleMeaning = "A single test number telling you whether a matrix scales area cleanly or collapses flat to zero!",
            examUsage = "Always remember det(kA) = kⁿ det(A) for an n×n matrix!",
          ),
          VocabularyEntry(
            term = "Singular vs Non-Singular Matrix",
            definition = "Square matrix with det(A) = 0 is Singular (non-invertible); det(A) ≠ 0 is Non-Singular (invertible).",
            simpleMeaning = "Singular = determinant is ZERO = CANNOT invert!",
            examUsage = "Whenever a prompt reads 'has no inverse' or 'is singular', immediately set det(A) = 0.",
          ),
          VocabularyEntry(
            term = "2×2 Inverse (A⁻¹)",
            definition = "Unique matrix satisfying A·A⁻¹ = I, given by (1/(ad − bc)) [[d, −b], [−c, a]].",
            simpleMeaning = "Swap a ↔ d, flip signs on b and c, divide every entry by det!",
            examUsage = "Solve AX = B on the LEFT: X = A⁻¹ B (not B A⁻¹!).",
          ),
          VocabularyEntry(
            term = "Cofactor Sign Grid (+, −, +)",
            definition = "Alternating sign pattern multiplying 2×2 minors across rows/columns of a 3×3 determinant.",
            simpleMeaning = "Row 1 ALWAYS multiplies by +, then −, then +!",
            examUsage = "Picking any row with zeros eliminates minors fast without altering |A|.",
          ),
          VocabularyEntry(
            term = "Cramer's Rule (x = D_x / D)",
            definition = "Determinant ratio solver replacing variable k's coefficient column in A with RHS constants to build D_k.",
            simpleMeaning = "Swap the x-column with the RHS answers, divide its det by D!",
            examUsage = "If D = 0 and D_x ≠ 0, parallel lines have NO solution.",
          ),
          VocabularyEntry(
            term = "2D Transformation Matrix M",
            definition = "2×2 matrix whose Col 1 is image T(1, 0) and Col 2 is image T(0, 1); scales area by |det(M)|.",
            simpleMeaning = "Track where (1,0) and (0,1) land — stand those coordinates vertically as Columns 1 & 2!",
            examUsage = "Apply P then Q writes M = Q · P (second matrix stands LEFT!).",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "Matrix Order, Special Types, Scalar Multiplication & Transpose (Aᵀ)",
            explanation =
              "A matrix is an `m × n` rectangular array written strictly **Rows × Columns**. Adding/subtracting requires **identical dimensions** and acts entry-by-entry. Scalar multiplication `kA` multiplies EVERY entry of `A` by `k`.\n\n" +
                "• **Key Matrix Classes**: Zero `O` (all 0s), Identity `I` (1s on main diagonal, 0s elsewhere — acts like `1` in matrix multiplication: `AI = IA = A`), Diagonal (non-diagonal entries 0), Triangular (zeros entirely above or below main diagonal), Symmetric (`Aᵀ = A`), Skew-Symmetric (`Aᵀ = −A`, forcing main diagonal = 0).\n" +
                "• **Transpose (`Aᵀ`)**: Swaps rows into columns. **Watch Product Reversal**: `(AB)ᵀ = Bᵀ Aᵀ` (NEVER `Aᵀ Bᵀ`!).",
            keyFormula = "(m \\times n)\\text{ order} \\quad | \\quad (A^T)^T = A \\quad | \\quad (AB)^T = B^T A^T",
            mechanismWhyHow =
              "Why does (AB)ᵀ reverse order to Bᵀ Aᵀ? Multiplying row i of A into column j of B produces entry (i, j) of AB; transposing moves it to position (j, i), which equals row j of Bᵀ dotted with column i of Aᵀ!",
            examTip =
              "If asked 'find a symmetric 2×2 matrix [[2, x], [5, 7]]', off-diagonal mirrors a₁₂ = a₂₁ immediately gives x = 5!",
            animationKey = "matrix_order_transpose",
            keyDistinctions =
              listOf(
                "Order m×n counts HORIZONTAL ROWS first, VERTICAL COLUMNS second (a 2×3 matrix has 2 rows, 3 columns).",
                "Symmetric matrix (Aᵀ = A) mirrors top-right = bottom-left vs Skew-Symmetric (Aᵀ = −A) flips sign AND forces zeros down the main diagonal.",
                "Scalar kA scales EVERY entry inside A (unlike determinants where one scalar pulls out per row!).",
              ),
            examTestAngles =
              listOf(
                "Solving entrywise equations involving kA + mB = C",
                "Predicting transpose order of (m×n) and applying (AB)ᵀ = BᵀAᵀ",
                "Finding unknown parameters making a 2×2 or 3×3 matrix symmetric",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Given 2[[x, 1], [3, y]] − [[2, 4], [−1, 5]] = [[6, −2], [7, 3]], compute x + y.",
                  options = listOf("8", "6", "12", "10"),
                  correctIndex = 0,
                  hint = "Multiply BOTH top-left and bottom-right entries by 2 BEFORE subtracting: 2x − 2 = 6 and 2y − 5 = 3.",
                  explanation = "2x = 8 ⇒ x = 4, and 2y = 8 ⇒ y = 4 ⇒ x + y = 4 + 4 = 8.",
                  optionExplanations =
                    listOf(
                      "Correct! x = 4 and y = 4 satisfy every single matrix slot, giving x + y = 8!",
                      "Incorrect — forgets to multiply x or y by scalar 2.",
                      "Incorrect — adds 6 + 2 wrongly or subtracts −(−1) incorrectly.",
                      "Incorrect — adds 2y + 5 instead of subtracting 5.",
                    ),
                ),
                MicroDrill(
                  prompt = "Matrix P is 2×3 and Q is 3×5. What is the order of the transposed product (PQ)ᵀ?",
                  options = listOf("5×2", "2×5", "3×3", "Undefined"),
                  correctIndex = 0,
                  hint = "First compute order of PQ via inner match (2×3)(3×5) → (2×5), then flip rows ↔ columns for transpose!",
                  explanation = "PQ has order 2×5 (inner 3 = 3 matches), so transposing (PQ)ᵀ flips dimensions to 5×2 (= QᵀPᵀ of (5×3)(3×2)).",
                  optionExplanations =
                    listOf(
                      "Correct! PQ is 2×5, so its transpose (PQ)ᵀ flips Rows ↔ Columns to 5×2!",
                      "Incorrect — reports the dimension of PQ instead of its transpose (PQ)ᵀ!",
                      "Incorrect — takes inner matched dimension 3 instead of outer dimensions.",
                      "Incorrect — inner dimensions 3 and 3 match cleanly, so product exists.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Matrix Multiplication Mechanics: Row-by-Column Conformity & Non-Commutativity",
            explanation =
              "Matrix multiplication `A × B` works ONLY when inner dimensions match: `(m × n) × (n × p) → (m × p)`. To compute entry `(i, j)` of `AB`, slide horizontally across **Row `i` of `A`** while diving vertically down **Column `j` of `B`**, multiplying pairs and summing: `∑ a_{ik} b_{kj}`!\n\n" +
                "• **Strict Non-Commutativity**: Generally `AB ≠ BA`! Even worse, `AB` can exist while `BA` is completely **undefined** (`(2×3)(3×4)` works, yet `(3×4)(2×3)` clashes `4 ≠ 2`!).\n" +
                "• **Algebraic Trap**: Because `AB ≠ BA`, never expand `(A + B)²` as `A² + 2AB + B²`! True expansion is `(A + B)(A + B) = A² + AB + BA + B²`!",
            keyFormula = "(m \\times n) \\times (n \\times p) = (m \\times p) \\quad | \\quad (AB)_{ij} = \\sum_{k=1}^{n} a_{ik} b_{kj}",
            mechanismWhyHow =
              "Why row-by-column dot products instead of entrywise multiplication? Matrix multiplication represents function composition of linear transformations: each column of B is an input vector whose transformed components sum across rows of A!",
            examTip =
              "Always write dimensions below every matrix letter BEFORE multiplying: (2×3)(3×4) — cross out matching inner 3s and circle outer 2×4!",
            animationKey = "matrix_row_col_dot",
            keyDistinctions =
              listOf(
                "Addition requires SAME sizes (m×n + m×n) vs Multiplication requires INNER MATCH (m×n)(n×p).",
                "Zero Product Failure in Matrices: AB = O does NOT force A = O or B = O (e.g., [[1,0],[0,0]] × [[0,0],[0,1]] = [[0,0],[0,0]])!",
                "Matrix algebra preserves distribution A(B + C) = AB + AC and associativity (AB)C = A(BC), ONLY commutativity AB = BA fails!",
              ),
            examTestAngles =
              listOf(
                "Predicting valid vs undefined dimension pairs in multi-matrix chains ABC",
                "Computing targeted entries (row i, col j) or 2×2 / 2×3 products rapidly",
                "Recognizing non-commutative expansions (A + B)² = A² + AB + BA + B²",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Matrices R (2×3), S (3×4), and T (2×4) are given. Which product expression is mathematically VALID?",
                  options = listOf("R · S", "S · R", "T · S", "R · T"),
                  correctIndex = 0,
                  hint = "Place dimensions side-by-side (m×n)(p×q) and test whether inner numbers n = p match!",
                  explanation = "R·S pairs (2×3)(3×4) → inner 3 = 3 matches cleanly (2×4); S·R (3×4)(2×3), T·S (2×4)(3×4), and R·T (2×3)(2×4) all clash!",
                  optionExplanations =
                    listOf(
                      "Correct! Inner dimensions 3 = 3 match cleanly, producing a 2×4 matrix!",
                      "Incorrect — (3×4)(2×3) has inner mismatch 4 ≠ 2!",
                      "Incorrect — (2×4)(3×4) has inner mismatch 4 ≠ 3!",
                      "Incorrect — (2×3)(2×4) has inner mismatch 3 ≠ 2!",
                    ),
                ),
                MicroDrill(
                  prompt = "If A = [[1, 2], [−1, 3]] and B = [[2, 0], [1, 4]], find the bottom-left entry of A · B.",
                  options = listOf("1", "−2", "−1", "5"),
                  correctIndex = 0,
                  hint = "Bottom-left sits in Row 2, Column 1 ⇒ dot Row 2 of A [−1, 3] with Column 1 of B [2, 1]!",
                  explanation = "(−1)(2) + (3)(1) = −2 + 3 = 1.",
                  optionExplanations =
                    listOf(
                      "Correct! (−1 × 2) + (3 × 1) = −2 + 3 = 1!",
                      "Incorrect — multiplies entrywise a₂₁ × b₂₁ = (−1)(1) or forgets +(3 × 1).",
                      "Incorrect — computes bottom-left of B · A instead of A · B: (1)(1) + (4)(−1) = −3 (or swaps signs).",
                      "Incorrect — sums magnitudes 2 + 3 = 5 ignoring the minus sign on −1.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "2×2 Determinants (ad − bc), Singularity & Determinant Scaling det(kA) = kⁿ det(A)",
            explanation =
              "For `A = [[a, b], [c, d]]`, the determinant `|A| = ad − bc` acts as both a **signed area multiplier** and an **invertibility gate**.\n\n" +
                "• **Singular (`|A| = 0`)**: Matrix squashes 2D space onto a 1D line or point — **NO inverse exists**! Set `ad − bc = 0` immediately whenever a question states `'singular'` or `'has no inverse'`.\n" +
                "• **Three High-Yield Determinant Laws**:\n" +
                "  1) **Multiplicative**: `det(AB) = det(A) · det(B)` and `det(Aᵀ) = det(A)`!\n" +
                "  2) **Reciprocal**: `det(A⁻¹) = 1 / det(A)`.\n" +
                "  3) **Scalar Power Law (TOP TRAP!)**: For an `n × n` matrix, **`det(kA) = kⁿ · det(A)`**! Because EVERY one of the `n` rows contains a factor `k`, pulling `k` out across `n` rows multiplies `k` `n` times (so for a `2×2` matrix, `det(3A) = 3² det(A) = 9 det(A)`, NEVER `3 det(A)`!).",
            keyFormula = "\\det\\begin{pmatrix}a & b\\\\ c & d\\end{pmatrix} = ad - bc \\quad | \\quad \\det(kA_{n\\times n}) = k^n \\det(A) \\quad | \\quad \\det(AB) = \\det(A)\\det(B)",
            mechanismWhyHow =
              "Why does det(kA) scale as kⁿ? Stretching x by k AND y by k on a 2D unit square increases its area by k × k = k²! Algebraically, factoring scalar k once from Row 1 and once from Row 2 pulls out k × k = k².",
            examTip =
              "Watch double negatives inside ad − bc: det([[4, −2], [3, 5]]) = 20 − (−6) = 26 (NOT 20 − 6 = 14)!",
            animationKey = "determinant_area_scale",
            keyDistinctions =
              listOf(
                "det(kA) = kⁿ det(A) (n = matrix order!) vs k·det(A) — NEVER forget exponent n!",
                "det(A + B) ≠ det(A) + det(B) in general — ALWAYS add matrices first before taking determinant!",
                "Singular (|A| = 0, zero inverse) vs Non-Singular (|A| ≠ 0, unique inverse exists).",
              ),
            examTestAngles =
              listOf(
                "Solving quadratic equations formed by setting det([[x, 3], [4, x − 1]]) = 0",
                "Evaluating det(2A) or det(3A) for 2×2 and 3×3 matrices using kⁿ det(A)",
                "Applying det(AB) = det(A)det(B) and det(A⁻¹) = 1/det(A) without computing matrix entries",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Find ALL values of x for which M = [[x, 2], [3, x − 1]] is singular.",
                  options = listOf("x = 3 or −2", "x = 3 only", "x = −3 or 2", "x = 6 or −1"),
                  correctIndex = 0,
                  hint = "Set ad − bc = x(x − 1) − 6 = 0 and solve the quadratic x² − x − 6 = 0.",
                  explanation = "x² − x − 6 = (x − 3)(x + 2) = 0 admits TWO values: x = 3 and x = −2.",
                  optionExplanations =
                    listOf(
                      "Correct! Both x = 3 (det = 6 − 6 = 0) and x = −2 (det = 6 − 6 = 0) make M singular!",
                      "Incorrect — drops the negative root x = −2 cleanly satisfying (−2)(−3) − 6 = 0!",
                      "Incorrect — factors x² − x − 6 with swapped signs.",
                      "Incorrect — fails to expand x(x − 1) properly.",
                    ),
                ),
                MicroDrill(
                  prompt = "If A and B are 2×2 matrices with det(A) = 5 and det(B) = −2, evaluate det(2A · B⁻¹).",
                  options = listOf("−10", "−5", "−20", "10"),
                  correctIndex = 0,
                  hint = "Use det(2A · B⁻¹) = det(2A) · det(B⁻¹) = (2² · det(A)) · (1 / det(B))!",
                  explanation = "det(2A) = 2² × 5 = 20; det(B⁻¹) = 1/(−2) = −1/2 ⇒ 20 × (−1/2) = −10!",
                  optionExplanations =
                    listOf(
                      "Correct! Exponent 2² = 4 times 5 ÷ (−2) = −10 cleanly!",
                      "Incorrect — uses 2¹ = 2 instead of 2² = 4 for a 2×2 matrix!",
                      "Incorrect — computes det(2A) = 20 correctly while dropping B⁻¹!",
                      "Incorrect — drops the minus sign from det(B) = −2.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "2×2 Matrix Inverse (A⁻¹) & Solving One-Sided Equations (AX = B)",
            explanation =
              "Whenever `|A| = ad − bc ≠ 0`, `A = [[a, b], [c, d]]` owns a unique inverse `A⁻¹` satisfying `A·A⁻¹ = A⁻¹·A = I`. Execute **Swap–Negate–Divide**:\n" +
                "  1) **Swap** main diagonal entries `a ↔ d`.\n" +
                "  2) **Negate** (flip signs only — DO NOT swap!) off-diagonal entries `−b, −c`.\n" +
                "  3) **Divide** ALL four entries by `|A| = ad − bc`.\n\n" +
                "• **Solving Matrix Equations Without Order Blunders**: To solve `A · X = B`, pre-multiply BOTH sides on the **LEFT** by `A⁻¹`: `X = A⁻¹ · B`. Conversely, `X · A = B` requires right-multiplication: `X = B · A⁻¹`!\n" +
                "• **Socks-and-Shoes Rule**: Inverting a product reverses order: **`(AB)⁻¹ = B⁻¹ A⁻¹`** (NEVER `A⁻¹ B⁻¹`!).",
            keyFormula = "A^{-1} = \\frac{1}{ad - bc}\\begin{pmatrix}d & -b\\\\ -c & a\\end{pmatrix} \\quad | \\quad AX = B \\implies X = A^{-1}B \\quad | \\quad (AB)^{-1} = B^{-1}A^{-1}",
            mechanismWhyHow =
              "Why does [[d, −b], [−c, a]] return Identity times (ad − bc)? Multiplying Row 1 [a, b] with Col 1 [d, −c] gives ad − bc, while Row 1 [a, b] with Col 2 [−b, a] gives −ab + ba = 0! Dividing by (ad − bc) normalizes diagonal entries cleanly to 1!",
            examTip =
              "Quick mental check on every WAEC 2×2 inverse: multiply ONLY Row 1 of A with Column 1 of your A⁻¹ — it MUST equal 1, and Row 1 with Column 2 MUST equal 0!",
            animationKey = "matrix_inverse_swap_negate",
            keyDistinctions =
              listOf(
                "Swap ONLY main diagonal (a ↔ d); keep off-diagonals b and c in their seats and negate (−b, −c)!",
                "Left vs Right Cancellation: AX = B ⇒ X = A⁻¹B vs XA = B ⇒ X = BA⁻¹!",
                "Inverse Reversal: (AB)⁻¹ = B⁻¹ A⁻¹, matching transpose reversal (AB)ᵀ = Bᵀ Aᵀ.",
              ),
            examTestAngles =
              listOf(
                "Finding A⁻¹ explicitly for 2×2 integer matrices (including negative determinants!)",
                "Solving matrix equation M·X = C via X = M⁻¹C",
                "Applying (PQ)⁻¹ = Q⁻¹ P⁻¹ in symbolic or numeric questions",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Compute the inverse P⁻¹ of matrix P = [[2, 5], [1, 3]].",
                  options = listOf(
                    "[[3, −5], [−1, 2]]",
                    "[[2, −5], [−1, 3]]",
                    "[[3, −1], [−5, 2]]",
                    "[[−3, 5], [1, −2]]",
                  ),
                  correctIndex = 0,
                  hint = "det(P) = 2(3) − 5(1) = +1; swap 2 ↔ 3 and flip signs on 5 and 1.",
                  explanation = "det(P) = 6 − 5 = 1 ⇒ P⁻¹ = (1/1)[[3, −5], [−1, 2]] = [[3, −5], [−1, 2]].",
                  optionExplanations =
                    listOf(
                      "Correct! Row 1 [2, 5] · Col 1 [3, −1] = 6 − 5 = 1 and Row 1 · Col 2 = −10 + 10 = 0!",
                      "Incorrect — negates b, c correctly yet forgets to swap main diagonal 2 ↔ 3.",
                      "Incorrect — transposes 5 and 1 instead of keeping them fixed!",
                      "Incorrect — flips sign of positive determinant +1 to −1.",
                    ),
                ),
                MicroDrill(
                  prompt = "If P and Q are invertible 2×2 matrices satisfying P·X·Q = I, express X cleanly in terms of P⁻¹ and Q⁻¹.",
                  options = listOf("X = P⁻¹ Q⁻¹", "X = Q⁻¹ P⁻¹", "X = P Q", "X = Q P"),
                  correctIndex = 0,
                  hint = "Peel P off the LEFT with P⁻¹·(...) ⇒ X·Q = P⁻¹; then peel Q off the RIGHT with (...)·Q⁻¹!",
                  explanation = "Pre-multiply LEFT by P⁻¹ → XQ = P⁻¹; post-multiply RIGHT by Q⁻¹ → X = P⁻¹ Q⁻¹ (equivalently (QP)⁻¹)!",
                  optionExplanations =
                    listOf(
                      "Correct! Checking P(P⁻¹Q⁻¹)Q = (PP⁻¹)(Q⁻¹Q) = I·I = I verifies exact cancellation!",
                      "Incorrect — note P(Q⁻¹P⁻¹)Q cannot simplify since Q⁻¹ sits trapped between P and P⁻¹!",
                      "Incorrect — reverses invertibility completely.",
                      "Incorrect — leaves matrices un-inverted.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "3×3 Determinants: Cofactor (+, −, +) Expansion, Zero Shortcuts & Row Rules",
            explanation =
              "To evaluate a `3×3` determinant `|A|`, expand along Row 1 (or better yet, **whichever row/column contains the most ZEROS!**) using the checkerboard sign pattern:\n" +
                "  Sign Matrix: `(+, −, +)` along Row 1 | `(−, +, −)` along Row 2 | `(+, −, +)` along Row 3.\n" +
                "Multiply each entry by its sign AND the `2×2` minor determinant left after crossing out its row and column:\n" +
                "  `|A| = +a₁₁(a₂₂a₃₃ − a₂₃a₃₂) − a₁₂(a₂₁a₃₃ − a₂₃a₃₁) + a₁₃(a₂₁a₃₂ − a₂₂a₃₁)`.\n\n" +
                "• **Speed Rules Saved for JAMB**:\n" +
                "  1) **Triangular / Diagonal Matrix**: If all entries below (or above) main diagonal are 0, **`|A| = a₁₁ · a₂₂ · a₃₃`** immediately!\n" +
                "  2) **Zero Determinant Shortcuts**: Any row/column of all zeros, OR two identical/proportional rows/columns ⇒ **`|A| = 0`** instantly!\n" +
                "  3) **Row Swap**: Swapping two rows/columns flips the sign of `|A|` (`×(−1)`).",
            keyFormula = "|A|_{3\\times 3} = +a_{11} M_{11} - a_{12} M_{12} + a_{13} M_{13} \\quad | \\quad \\text{Triangular: } \\det = a_{11}a_{22}a_{33}",
            mechanismWhyHow =
              "Why do proportional rows guarantee |A| = 0? Row vectors occupy the same 1D line/2D plane (linear dependence), collapsing the 3D parallelepiped's signed volume cleanly to zero!",
            examTip =
              "If a₁₂ is already negative (e.g., −2), write '− (−2)' explicitly on paper so it turns into +2 times minor M₁₂ cleanly!",
            animationKey = "matrix_3x3_cofactor_grid",
            keyDistinctions =
              listOf(
                "Row 1 alternating cofactor signs are ALWAYS (+, −, +) — Row 2 starts with MINUS (−, +, −)!",
                "Swapping two rows changes sign (−|A|), whereas adding k times Row i to Row j leaves |A| completely unchanged!",
                "Triangular determinant shortcut: multiply ONLY the main diagonal a₁₁ · a₂₂ · a₃₃ whenever one corner triangle is all zeros.",
              ),
            examTestAngles =
              listOf(
                "Full 3×3 determinant calculation with negative entries requiring −(−a₁₂)",
                "Zero-effort evaluation of upper/lower triangular or zero-filled 3×3 matrices",
                "Spotting proportional/identical rows giving det = 0 in under 5 seconds",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Evaluate the 3×3 determinant: det [[2, −1, 1], [0, 3, 2], [1, 0, 4]].",
                  options = listOf("19", "23", "−19", "25"),
                  correctIndex = 0,
                  hint = "Expand Row 1 with (+, −, +): +2(12 − 0) − (−1)(0 − 2) + 1(0 − 3).",
                  explanation = "2(12) + 1(−2) + 1(−3) = 24 − 2 − 3 = 19.",
                  optionExplanations =
                    listOf(
                      "Correct! Check alternating signs (+2, +1, +1): 24 − 2 − 3 = 19!",
                      "Incorrect — uses + on the middle cofactor or flips (0 − 2) to +2 (24 + 2 − 3 = 23)!",
                      "Incorrect — reverses determinant sign.",
                      "Incorrect — drops −3 and adds +1 instead of subtracting 3.",
                    ),
                ),
                MicroDrill(
                  prompt = "Without expanding all minors, find the value of det [[3, −5, 7], [2, 1, −4], [6, −10, 14]].",
                  options = listOf("0", "42", "−84", "14"),
                  correctIndex = 0,
                  hint = "Compare Row 3 [6, −10, 14] directly against Row 1 [3, −5, 7]!",
                  explanation = "Row 3 = 2 × Row 1 (proportional rows!). Because two rows are linearly dependent, the determinant equals 0 immediately.",
                  optionExplanations =
                    listOf(
                      "Correct! Whenever one row is a scalar multiple of another, det = 0 instantly!",
                      "Incorrect — multiplies main diagonal blindly without checking triangular zeros!",
                      "Incorrect — computes unrelated arbitrary combinations.",
                      "Incorrect — ignores proportional dependency across Row 1 and Row 3.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "Simultaneous Systems: Inverse Method (X = A⁻¹B) & Cramer's Rule",
            explanation =
              "Rewrite any `2×2` linear system `a₁x + b₁y = c₁`, `a₂x + b₂y = c₂` in matrix form `A·X = C`: `[[a₁, b₁], [a₂, b₂]] [[x], [y]] = [[c₁], [c₂]]`.\n\n" +
                "• **Cramer's Rule (Fastest Single-Variable Formula)**:\n" +
                "  1) Compute coefficient determinant `D = det([[a₁, b₁], [a₂, b₂]])`.\n" +
                "  2) Build `D_x` by replacing **Column 1 (x-coefficients)** with `[c₁, c₂]ᵀ`; build `D_y` by replacing **Column 2 (y-coefficients)** with `[c₁, c₂]ᵀ`.\n" +
                "  3) Whenever `D ≠ 0`: **`x = D_x / D`** and **`y = D_y / D`**!\n" +
                "• **Geometric Meaning of `D = 0`**:\n" +
                "  – `D = 0` with `D_x ≠ 0` (or `D_y ≠ 0`) ⇒ Parallel inconsistent lines (**NO solution**).\n" +
                "  – `D = D_x = D_y = 0` ⇒ Identical lines (**Infinitely many solutions**).",
            keyFormula = "x = \\frac{D_x}{D}, \\quad y = \\frac{D_y}{D} \\; (D \\neq 0) \\quad | \\quad D = \\det(A),\\; D_x = \\det\\begin{pmatrix}c_1 & b_1\\\\ c_2 & b_2\\end{pmatrix}",
            mechanismWhyHow =
              "Why does D_x / D recover x? Expanding X = A⁻¹C puts adjugate row 1 [b₂, −b₁] against [c₁, c₂], computing (c₁b₂ − b₁c₂)/D = det([[c₁, b₁], [c₂, b₂]])/D = D_x / D!",
            examTip =
              "Before building D, ALWAYS align variables neatly on the LHS in identical (x, y) column order and constants on the RHS!",
            animationKey = "cramer_determinant_swap",
            keyDistinctions =
              listOf(
                "To find x, replace Column 1 with RHS constants (leaving Column 2 intact); to find y, replace Column 2!",
                "D ≠ 0 guarantees ONE unique point intersection; D = 0 separates NO solution (D_x ≠ 0) from infinite solutions (D_x = D_y = 0).",
              ),
            examTestAngles =
              listOf(
                "Solving for a single variable x or y rapidly via Cramer's Rule D_k / D",
                "Finding constant k making a 2×2 system have 'no unique solution' (D = 0)",
                "Distinguishing no solution (parallel lines) from infinite solutions when D = 0",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Using Cramer's Rule on 2x + 3y = 13 and 4x − y = 5, evaluate D and D_x to find x.",
                  options = listOf(
                    "D = −14, D_x = −28 ⇒ x = 2",
                    "D = 10, D_x = 20 ⇒ x = 2",
                    "D = −14, D_x = −42 ⇒ x = 3",
                    "D = −14, D_x = 28 ⇒ x = −2",
                  ),
                  correctIndex = 0,
                  hint = "Compute D = 2(−1) − 3(4) and D_x = det([[13, 3], [5, −1]]) = 13(−1) − 3(5).",
                  explanation = "D = −2 − 12 = −14; D_x = −13 − 15 = −28 ⇒ x = (−28)/(−14) = 2 (matching 2(2)+3(3)=13).",
                  optionExplanations =
                    listOf(
                      "Correct! Both determinants check cleanly: −28 ÷ −14 = 2!",
                      "Incorrect — computes D = −2 + 12 = +10 (sign blunder in ad − bc!).",
                      "Incorrect — calculates D_y = 2(5) − 13(4) = −42 (y = 3) instead of D_x!",
                      "Incorrect — misses the negative sign inside 13(−1) − 3(5) = −28.",
                    ),
                ),
                MicroDrill(
                  prompt = "For which value of k does the system kx + 4y = 5 and 3x + 6y = 2 have NO unique solution?",
                  options = listOf("k = 2", "k = −2", "k = 8", "k = 12"),
                  correctIndex = 0,
                  hint = "No unique solution occurs precisely when coefficient determinant D = 6k − 12 = 0!",
                  explanation = "D = det([[k, 4], [3, 6]]) = 6k − 12 = 0 ⇒ k = 2 (lines 2x + 4y = 5 and 3x + 6y = 2 are parallel!).",
                  optionExplanations =
                    listOf(
                      "Correct! At k = 2, D = 0 while D_x = 30 − 8 = 22 ≠ 0, giving strictly parallel inconsistent lines!",
                      "Incorrect — adds 6k + 12 = 0 mistakenly.",
                      "Incorrect — matches ratios in wrong order (4/3 × 6 = 8).",
                      "Incorrect — forgets to divide 12 by 6.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "2D Linear Transformations, Composite Order (M₂·M₁) & Area Factor |det(M)|",
            explanation =
              "Any `2×2` matrix `M` transforms every 2D point `(x, y)` into `(x', y')` via `M · [x, y]ᵀ`. NEVER memorize 10 different matrices — use the **Unit Basis Columns Trick**:\n" +
                "  **Column 1 = Image of `(1, 0)`**,   **Column 2 = Image of `(0, 1)`**!\n" +
                "• **Rebuild Any Standard Matrix in 3 Seconds**:\n" +
                "  – Reflection in `x`-axis: `(1,0)→(1,0)`, `(0,1)→(0,−1)` ⇒ `[[1, 0], [0, −1]]`.\n" +
                "  – Reflection in `y = x`: `(1,0)→(0,1)`, `(0,1)→(1,0)` ⇒ `[[0, 1], [1, 0]]`.\n" +
                "  – `90°` Anticlockwise Rotation: `(1,0)→(0,1)`, `(0,1)→(−1,0)` ⇒ `[[0, −1], [1, 0]]`.\n" +
                "  – Enlargement scale `k` from origin: `[[k, 0], [0, k]]`.\n\n" +
                "• **Composite Transformation Reverse Order**: 'Transform `P` followed by `Q`' acts on `v` as `Q(P(v))`, so the single matrix is **`M = Q · P`** (second transformation stands LEFT!).\n" +
                "• **Area Scaling Law**: **`Area_image = |det(M)| × Area_object`** (ALWAYS take absolute value `|det|`!).",
            keyFormula = "M = \\Big[ T(1,0) \\;\\big|\\; T(0,1) \\Big] \\quad | \\quad P\\text{ then }Q \\implies M = QP \\quad | \\quad \\text{Area}' = |\\det(M)|\\cdot\\text{Area}",
            mechanismWhyHow =
              "Why do T(1,0) and T(0,1) alone determine the entire 2×2 matrix M? Any vector [x, y]ᵀ = x(1,0) + y(0,1); linearity distributes T([x, y]) = x·T(1,0) + y·T(0,1), which is literally Column 1 · x + Column 2 · y!",
            examTip =
              "For 'invariant point under M', set M[x, y]ᵀ = [x, y]ᵀ (meaning (M − I)[x, y]ᵀ = [0, 0]ᵀ) and solve! And NEVER output negative polygon areas — always use |det(M)|!",
            animationKey = "linear_transform_basis",
            keyDistinctions =
              listOf(
                "T(1, 0) fills COLUMN 1 vertically (NOT Row 1!) and T(0, 1) fills COLUMN 2!",
                "Composite Order: First P, then Q multiplies as Q × P (NOT P × Q!).",
                "Signed determinant < 0 signals orientation inversion (reflection), while |det(M)| scales geometric area positively.",
              ),
            examTestAngles =
              listOf(
                "Building a 2×2 matrix directly from images of (1, 0) and (0, 1)",
                "Evaluating composite matrices 'rotation followed by reflection' in exact Q · P order",
                "Finding transformed triangle/quadrilateral area via |det(M)| × original area",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A linear transformation T maps (1, 0) to (3, −1) and (0, 1) to (2, 4). What matrix represents T, and what is the image area of a unit square (Area = 1)?",
                  options = listOf(
                    "T = [[3, 2], [−1, 4]], Image Area = 14",
                    "T = [[3, −1], [2, 4]], Image Area = 14",
                    "T = [[3, 2], [−1, 4]], Image Area = 10",
                    "T = [[2, 3], [4, −1]], Image Area = 14",
                  ),
                  correctIndex = 0,
                  hint = "Stand T(1, 0) = [3, −1]ᵀ as Column 1 and T(0, 1) = [2, 4]ᵀ as Column 2; then take |det(T)|.",
                  explanation = "Column 1 = [3, −1]ᵀ and Column 2 = [2, 4]ᵀ give T = [[3, 2], [−1, 4]] with det(T) = 3(4) − 2(−1) = 12 + 2 = 14.",
                  optionExplanations =
                    listOf(
                      "Correct! Unit basis vectors occupy Columns 1 and 2, and |3(4) − 2(−1)| = 14!",
                      "Incorrect — places image vectors horizontally into ROWS (transpose Tᵀ) instead of vertical COLUMNS!",
                      "Incorrect — computes 12 − 2 = 10 forgetting double negative on −2(−1)!",
                      "Incorrect — swaps Column 1 and Column 2.",
                    ),
                ),
                MicroDrill(
                  prompt = "A shape of area 6 cm² is transformed by matrix M = [[1, 3], [2, 2]]. Compute the area of its image.",
                  options = listOf("24 cm²", "−24 cm²", "48 cm²", "4 cm²"),
                  correctIndex = 0,
                  hint = "Compute det(M) = 1(2) − 3(2) = −4, then multiply |det(M)| × 6.",
                  explanation = "|det(M)| = |2 − 6| = 4 ⇒ Image Area = 4 × 6 = 24 cm².",
                  optionExplanations =
                    listOf(
                      "Correct! Geometric area takes positive |−4| = 4, scaling 6 cm² to 24 cm²!",
                      "Incorrect — forgets absolute value bars |det(M)| and returns impossible negative area!",
                      "Incorrect — miscalculates det(M) as 8.",
                      "Incorrect — states scale factor |det(M)| = 4 without multiplying by object area 6 cm².",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic07MatricesPractice.workedExamples,
      guidedPractice = MathTopic07MatricesPractice.guidedPractice,
      scenarios = MathTopic07MatricesPractice.scenarios,
      misconceptions = MathTopic07MatricesPractice.misconceptions,
      masteryProject = MathTopic07MatricesPractice.masteryProject,
      cheatSheet = MathTopic07MatricesPractice.cheatSheet,
      labType = PracticalLabType.SEQUENCE_MATRIX_LAB,
      labBrief =
        "Explore the 3-mode Matrices & Transformations Lab: watch 2×2 determinants scale/collapse unit areas into parallelograms with live A⁻¹ adjugates, test Cramer's Rule unique vs parallel systems alongside 3×3 (+, −, +) cofactors, and animate 2D rotations/reflections!",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Khan Academy — Matrices, Determinants & Linear Transformations",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/precalculus/x9e81a4f98389efdf:matrices",
            description = "Step-by-step tutorials on matrix multiplication, determinants, inverses, and 2D transformations.",
          ),
          VerifiedExternalResource(
            title = "GeoGebra — 2×2 Matrix Transformation & Determinant Explorer",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Manipulate matrix columns visually to observe parallelogram area scaling and determinant flips.",
          ),
        ),
      exercises = MathTopic07MatricesPractice.exercises,
    )
}
