package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 03:
 * Sets, Venn Diagrams & Functions / Mapping (Mathematics Module 01 Closing Lesson).
 * Mapped explicitly to JAMB UTME Sec. 1.6 & 2.6 and WAEC WASSCE Sec. A/B.
 */
object MathTopic03Sets {

  val lesson: Lesson =
    Lesson(
      id = "math_03_sets_venn_functions",
      moduleId = "math_mod_1",
      subjectId = "mathematics",
      title = "Sets, Venn Diagrams & Functions / Mapping",
      durationMinutes = 48,
      syllabusTag = "JAMB Sec. 1.6 & 2.6 • WAEC Sets, Venn Diagrams & Mappings/Functions",
      prerequisites =
        listOf(
          "Linear equation solving and inequality intervals (number line bounds)",
          "Algebraic substitution, factoring, and denominator zero-exclusion rules",
        ),
      dependencySummary =
        "Set algebra (∪, ∩, ′) forms the exact sample-space foundation for Probability (Topic 14), while Domain Screening and Inverse/Composite Mappings underpin Quadratics, Variation (Topic 04), and Differential Calculus (Topic 13).",
      learningOutcomes =
        listOf(
          "Use roster, set-builder, subset (2ⁿ), proper subset (2ⁿ − 1), complement (A′), difference (A − B), and symmetric difference (A Δ B) notation accurately.",
          "Apply Set Algebra and De Morgan's Laws ((A ∪ B)′ = A′ ∩ B′) to simplify expressions and translate shaded 2-set or 3-set Venn regions.",
          "Solve 2-set and 3-set Venn diagram problems strictly from the INSIDE OUT without confusing 'A and B' with 'A and B only', plus calculate min/max overlap bounds.",
          "Classify mappings as 1-to-1 (injective), Many-to-One, Onto, or Bijective — and eliminate 1-to-Many relations cleanly via the rule every input has at most one image.",
          "Determine excluded domains over real numbers for rational, square-root, and combined rational-radical functions cleanly.",
          "Evaluate composite functions f(g(x)), solve backward functional equations like f(2x − 1) = 6x + 1, and derive inverses f⁻¹(x) including fractional linear mappings.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 1.6 (Sets: types, notation, Venn diagrams up to 3 sets) & Sec. 2.6 (Mappings and Functions: domain, range, composition, inverse)",
          waecSection = "WAEC WASSCE General Mathematics Sec. A (Set Theory & Venn Diagrams) & Sec. B (Relations, Mappings, Composite & Inverse Functions)",
          jambObjectives =
            listOf(
              "Identify types of sets (empty, finite, infinite, universal, equal, equivalent, disjoint, power sets 2ⁿ) and evaluate set operations (∪, ∩, ′, −, Δ).",
              "Apply De Morgan's laws and solve two-set and three-set Venn inclusion-exclusion problems cleanly under UTME timing.",
              "Distinguish valid functions (1-to-1 and many-to-one) from invalid one-to-many relations, and determine excluded domain values for rational/radical functions.",
              "Compute composite mappings f(g(x)) ≠ g(f(x)) and inverse functions f⁻¹(x) (both linear and fractional forms).",
            ),
          waecObjectives =
            listOf(
              "Draw, label, and shade Venn diagrams for 2-set and 3-set expressions, carefully interpreting 'only', 'neither', and 'at least/at most two' clauses.",
              "Construct inside-out algebraic equations in x = n(A ∩ B ∩ C) in Paper 2 full-working proofs.",
              "Use arrow diagrams to justify why a relation is one-to-one, onto, or bijective, and invert mappings cleanly by swapping x ↔ y.",
            ),
          overlapSummary =
            "Both JAMB and WAEC prioritize proper subsets (2ⁿ − 1), De Morgan's Laws, 2-set and 3-set inside-out Venn word problems, composite f(g(x)) evaluation, domain denominators ≠ 0, and inverse function derivation.",
          jambSpecificFocus =
            "Fast mental set counting (ignoring duplicate roster elements!), minimum/maximum overlap bounds max(0, A+B−U), spotting non-functions (1-to-many), backward substitutions f(ax+b)=..., and fractional inverses (ax+b)/(cx+d).",
          waecSpecificFocus =
            "Paper 2 clearly shaded 3-circle Venn diagrams showing M∩P−x inside pairwise petals, solving step-by-step for triple intersection x, and verifying domain/range exclusions.",
          waecPracticalFocus =
            "Set Counting & Function Screening Discipline: Strip duplicate elements before evaluating 2ⁿ; peel triple center x BEFORE writing any pairwise 'only' region; and check BOTH numerator radicals (≥ 0) AND denominators (≠ 0) simultaneously for algebraic domains.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 1.6: Sets & Section 2.6: Mappings/Functions)",
              "WAEC WASSCE General Mathematics Syllabus (Sets, Venn Diagrams & Functions)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (SS 1–3)",
              "Tuttuh-Adegun, M. R. — Further Mathematics Project (Mappings & Functions)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Cardinality n(A) & Power Set (2ⁿ)",
            definition = "Number of DISTINCT elements inside finite set A, yielding 2^n(A) total subsets and 2^n(A) − 1 proper subsets.",
            simpleMeaning = "Unique headcount in a set (repeated symbols count once!); every element is either IN or OUT of a subset (2 choices each).",
            examUsage = "Set {2, 3, 5, 3, 7} has cardinality 4 (NOT 5!) → 2⁴ = 16 subsets and 15 proper subsets!",
          ),
          VocabularyEntry(
            term = "Complement (A′) & Difference (A − B)",
            definition = "Complement A′ = {x ∈ U : x ∉ A} contains everything in Universal U outside A; Set Difference A − B = A ∩ B′ removes shared B elements.",
            simpleMeaning = "A′ means 'NOT A'; A − B means 'A ONLY (in A, not in B)'.",
            examUsage = "Symmetric Difference A Δ B = (A − B) ∪ (B − A) collects elements in A or B, excluding BOTH!",
          ),
          VocabularyEntry(
            term = "De Morgan's Laws",
            definition = "Complement duality inverting unions into intersections and vice versa: (A ∪ B)′ = A′ ∩ B′ and (A ∩ B)′ = A′ ∪ B′.",
            simpleMeaning = "Applying a prime 'outside' distributes the prime onto both sets AND flips the cup/cap symbol upside down!",
            examUsage = "Region A′ ∩ B′ equals everyone offering NEITHER A nor B: (A ∪ B)′!",
          ),
          VocabularyEntry(
            term = "Disjoint vs Mutually Exhaustive Sets",
            definition = "Disjoint sets share zero overlap (A ∩ B = ∅); Exhaustive sets cover the entire universal set together (A ∪ B = U, i.e., zero 'neither').",
            simpleMeaning = "Disjoint = circles don't touch; Exhaustive = everyone belongs to at least one circle.",
            examUsage = "If 'each student plays at least one sport', then n(neither) = 0, so n(A ∪ B) = n(U)!",
          ),
          VocabularyEntry(
            term = "Domain, Codomain & Range",
            definition = "Domain is all allowed inputs x; Codomain is the target set Y housing possible outputs; Range is the actual subset f(X) ⊆ Y hit by arrows.",
            simpleMeaning = "Allowed inputs (Domain) → target pool (Codomain) → values actually produced (Range).",
            examUsage = "Exclude any real x making a denominator 0, square root < 0, or logarithm argument ≤ 0!",
          ),
          VocabularyEntry(
            term = "Injective (1-to-1), Many-to-One & Bijective",
            definition = "Injective: distinct inputs map to distinct outputs; Many-to-One: multiple inputs share an output (still a valid function!); Bijective: both 1-to-1 AND Onto (Range = Codomain).",
            simpleMeaning = "Every input shoots ONE arrow: unique targets = 1-to-1; shared targets = Many-to-One; 1 input shooting TWO arrows = NOT a function!",
            examUsage = "Only BIJECTIVE (1-to-1 + Onto) mappings admit a full inverse function f⁻¹ without shrinking domains!",
          ),
          VocabularyEntry(
            term = "Composite Function f(g(x)) or (f ∘ g)(x)",
            definition = "Two-stage chained mapping evaluating inner g(x) first and feeding that output directly as the input of outer f.",
            simpleMeaning = "Apply the RIGHT-HAND (inner) machine first, then drop its result into the LEFT-HAND (outer) machine.",
            examUsage = "Order matters critically: f(g(x)) and g(f(x)) are generally DIFFERENT expressions!",
          ),
          VocabularyEntry(
            term = "Inverse Function f⁻¹(x)",
            definition = "Reversing mapping undoing f so f(f⁻¹(x)) = x and f⁻¹(f(x)) = x, found by setting y = f(x), swapping x ↔ y, and solving for y.",
            simpleMeaning = "The UNDO machine reversing outputs back into their exact original inputs — never confuse with 1/f(x)!",
            examUsage = "(f ∘ g)⁻¹(x) reverses order (shoes-and-socks rule): (f ∘ g)⁻¹ = g⁻¹ ∘ f⁻¹!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Set Notation, Duplicate Trapping, Subsets (2ⁿ) & Core Set Operations",
            explanation =
              "A set is an unordered collection of DISTINCT elements enclosed in braces `{...}`. Writing `{2, 3, 5, 3, 7}` contains the exact same 4 members as `{2, 3, 5, 7}` because repeats are ignored once counted! Empty set `{}` or `∅` has cardinality `0` (`{0}` has cardinality `1`, NOT empty!). For any finite set of `n` distinct elements, each element has 2 binary choices (included or excluded) inside a subset, generating `2ⁿ` total subsets. Subtracting the single non-proper subset equal to the set itself yields `2ⁿ − 1` PROPER subsets. Key operations inside universal set `U`: Union `A ∪ B` (in `A` or `B` or both), Intersection `A ∩ B` (in both), Complement `A′` (in `U` outside `A`), Difference `A − B = A ∩ B′` (in `A` only), and Symmetric Difference `A Δ B = (A − B) ∪ (B − A)` (in exactly one of `A` or `B`).",
            keyFormula = "\\text{Subsets} = 2^n   |   \\text{Proper Subsets} = 2^n - 1   |   A \\Delta B = (A - B) \\cup (B - A)",
            mechanismWhyHow =
              "Why Power Set has 2ⁿ members: imagine building a committee from n people. For each person independently you can vote YES (in) or NO (out) — multiplying 2 × 2 × ... × 2 across all n people produces 2ⁿ committees total (1 all-NO empty set ∅, plus 1 all-YES set A itself).",
            examTip =
              "Always sort and deduplicate `{...}` FIRST before computing n(A) or 2ⁿ; and remember ∅ ⊆ A is ALWAYS true for every set A!",
            animationKey = "sets_subsets_operations",
            keyDistinctions =
              listOf(
                "Duplicate elements count ONCE: cardinality of {2, 3, 5, 3, 7} is 4 (so 16 subsets, 15 proper subsets), NOT 5.",
                "∅ (empty set) vs {∅} (a box containing the empty set): n(∅) = 0 whereas n({∅}) = 1; similarly {0} has 1 element!",
                "Subset symbol '⊆' / '⊂' compares SET to SET ({2} ⊂ {1, 2}); Membership '∈' compares ELEMENT to SET (2 ∈ {1, 2}).",
                "Difference A − B is NOT commutative: A − B ≠ B − A unless A = B.",
              ),
            examTestAngles =
              listOf(
                "JAMB counts proper subsets (2ⁿ − 1) on set-builder intervals like {x ∈ ℤ : −1 ≤ x < 4} = {−1, 0, 1, 2, 3} (watch strict '<'!).",
                "Computing (A − B) ∪ (B − A) or verifying which statements like ∅ ∈ A vs ∅ ⊆ A hold.",
                "Finding Cartesian product size n(A × B) = n(A) · n(B).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "How many PROPER subsets does the set P = {2, 3, 5, 3, 7} possess?",
                  options = listOf("15", "31", "16", "8"),
                  correctIndex = 0,
                  hint = "Remember sets ignore duplicate listings! Count distinct elements of P first, then evaluate 2ⁿ − 1.",
                  explanation = "Distinct elements of P are {2, 3, 5, 7}, giving n(P) = 4. Total subsets = 2⁴ = 16; proper subsets exclude P itself: 16 − 1 = 15.",
                  optionExplanations =
                    listOf(
                      "Correct! Deduplicating '3' gives n(P) = 4 distinct items; proper subsets = 2⁴ − 1 = 16 − 1 = 15.",
                      "Incorrect — 31 evaluates 2⁵ − 1 by counting the repeated '3' twice instead of once.",
                      "Incorrect — 16 equals ALL subsets (2⁴), forgetting to exclude the set P itself for proper subsets.",
                      "Incorrect — 8 gives 2³, undercounting distinct elements of P.",
                    ),
                ),
                MicroDrill(
                  prompt = "Given A = {1, 2, 4, 6} and B = {2, 4, 5, 7}, evaluate the symmetric difference (A − B) ∪ (B − A).",
                  options = listOf("{1, 5, 6, 7}", "{2, 4}", "{1, 2, 4, 5, 6, 7}", "{1, 6}"),
                  correctIndex = 0,
                  hint = "A − B keeps elements in A missing from B; B − A keeps elements in B missing from A.",
                  explanation = "A − B = {1, 6} and B − A = {5, 7}. Their union excludes shared {2, 4}, leaving {1, 5, 6, 7}.",
                  optionExplanations =
                    listOf(
                      "Correct! Removing shared overlap {2, 4} leaves A-only {1, 6} united with B-only {5, 7} → {1, 5, 6, 7}.",
                      "Incorrect — {2, 4} is the intersection A ∩ B, which is the exact part excluded by symmetric difference!",
                      "Incorrect — {1, 2, 4, 5, 6, 7} is the full union A ∪ B.",
                      "Incorrect — {1, 6} finds A − B only and omits (B − A) = {5, 7}.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Set Algebra Laws, De Morgan's Duality & Interpreting Shaded Regions",
            explanation =
              "Complex set expressions collapse rapidly using Boolean Set Identities: Idempotent (`A ∪ A = A`, `A ∩ A = A`), Identity (`A ∪ ∅ = A`, `A ∩ U = A`), Complement (`A ∪ A′ = U`, `A ∩ A′ = ∅`, `(A′)′ = A`), Distributive (`A ∩ (B ∪ C) = (A ∩ B) ∪ (A ∩ C)`), Absorption (`A ∪ (A ∩ B) = A`), and **De Morgan's Laws**: `(A ∪ B)′ = A′ ∩ B′` and `(A ∩ B)′ = A′ ∪ B′`. In WAEC shaded-Venn questions, translate English phrases straight into intersection symbols using prime `′` for exclusion: `'inside P and Q, outside R'` translates literally into **`P ∩ Q ∩ R′`**; `'outside ALL circles'` translates into **`P′ ∩ Q′ ∩ R′ = (P ∪ Q ∪ R)′`**.",
            keyFormula = "(A \\cup B)' = A' \\cap B'   |   (A \\cap B)' = A' \\cup B'   |   P \\cap Q \\cap R' = \\text{'P and Q ONLY'}",
            mechanismWhyHow =
              "Why De Morgan flips ∪ ↔ ∩: if you failed BOTH Math AND English? Wait — saying 'you are NOT in (Math OR English)' means you take NEITHER Math NOR English (`M′ AND E′ = M′ ∩ E′`)! Flipping 'NOT' onto each individual statement converts OR (∪) directly into AND (∩).",
            examTip =
              "To check any shaded Venn expression quickly on an exam, mentally assign element numbers {1, 2, 3, ...} to the 4 or 8 zones and test both choices!",
            animationKey = "demorgan_shaded_regions",
            keyDistinctions =
              listOf(
                "De Morgan distributes complement ′ AND flips operator (∪ → ∩, ∩ → ∪): (A ∪ B)′ ≠ A′ ∪ B′!",
                "Shaded P ∩ Q covers BOTH the 2-way petal and the 3-way center; P ∩ Q ∩ R′ shades ONLY the 2-way outer petal.",
                "(P ∪ Q) ∩ R′ covers THREE regions (P only, Q only, and P∩Q only) — everything in P or Q excluding R.",
                "Absorption law: A ∪ (A ∩ B) simplifies directly to A (and A ∩ (A ∪ B) = A).",
              ),
            examTestAngles =
              listOf(
                "Evaluate (A ∪ B)′ or A′ ∩ B′ directly on finite integer rosters inside Universal set U.",
                "Match a shaded 2-circle or 3-circle Venn diagram to its algebraic expression (P ∩ Q ∩ R′ vs (P ∪ Q) ∩ R′).",
                "Simplify algebraic set expressions using distributive/absorption/De Morgan laws.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "If U = {1, 2, 3, 4, 5, 6, 7, 8}, P = {2, 4, 6, 8}, and Q = {1, 2, 3, 6}, find P′ ∩ Q′.",
                  options = listOf("{5, 7}", "{2, 6}", "{1, 3, 4, 5, 7, 8}", "{4, 8}"),
                  correctIndex = 0,
                  hint = "By De Morgan's Law, P′ ∩ Q′ = (P ∪ Q)′ — take all elements of U NOT present in P ∪ Q.",
                  explanation = "P ∪ Q = {1, 2, 3, 4, 6, 8}. Taking the complement inside U = {1..8} leaves {5, 7}.",
                  optionExplanations =
                    listOf(
                      "Correct! P ∪ Q contains 1, 2, 3, 4, 6, 8, leaving strictly {5, 7} inside (P ∪ Q)′ = P′ ∩ Q′.",
                      "Incorrect — {2, 6} equals the intersection P ∩ Q, not P′ ∩ Q′.",
                      "Incorrect — {1, 3, 4, 5, 7, 8} equals (P ∩ Q)′ = P′ ∪ Q′, using the wrong De Morgan operator.",
                      "Incorrect — {4, 8} equals P − Q = P ∩ Q′, missing the prime on P.",
                    ),
                ),
                MicroDrill(
                  prompt = "Which set expression describes students who offer Physics (P) AND Chemistry (C) ONLY, excluding Biology (B)?",
                  options = listOf("P ∩ C ∩ B′", "P ∩ C", "(P ∪ C) ∩ B′", "P ∩ C′ ∩ B′"),
                  correctIndex = 0,
                  hint = "Translate word by word: 'Physics AND Chemistry' → P ∩ C; 'excluding Biology' → intersect with B′.",
                  explanation = "Requiring P, requiring C, and excluding B combines directly by intersection as P ∩ C ∩ B′.",
                  optionExplanations =
                    listOf(
                      "Correct! P ∩ C ∩ B′ selects elements inside both P and C while strictly outside B.",
                      "Incorrect — P ∩ C also counts students offering all three subjects (P ∩ C ∩ B).",
                      "Incorrect — (P ∪ C) ∩ B′ includes students offering Physics alone and Chemistry alone.",
                      "Incorrect — P ∩ C′ ∩ B′ represents Physics ONLY (excluding both Chemistry and Biology).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Two-Set Venn Diagrams: Inside-Out Peeling & Overlap Bounds",
            explanation =
              "Adding circle sizes n(A) + n(B) double-counts everyone sitting in the shared lens A ∩ B, yielding the Inclusion-Exclusion Identity: `n(A ∪ B) = n(A) + n(B) − n(A ∩ B)`, where Total Universe `n(U) = n(A ∪ B) + n(neither)`. Whenever solving a 2-set survey, follow two strict steps: FIRST subtract `'neither'` from `n(U)` to lock `n(A ∪ B)`; SECOND compute the center `n(A ∩ B) = n(A) + n(B) − n(A ∪ B)` before subtracting to get `'A ONLY'` or `'B ONLY'`. When a question hides `neither` and asks for **minimum** or **maximum** overlap: `min n(A ∩ B) = max(0, n(A) + n(B) − n(U))` (occurring when `neither = 0`), whereas `max n(A ∩ B) = min(n(A), n(B))` (when the smaller set fits completely inside the larger set!).",
            keyFormula = "n(A \\cup B) = n(A) + n(B) - n(A \\cap B)   |   \\max\\big(0,\\, n(A)+n(B)-n(U)\\big) \\le n(A\\cap B) \\le \\min\\big(n(A), n(B)\\big)",
            mechanismWhyHow =
              "Why min overlap assumes neither = 0: stretching two fixed-size circles A and B as far apart as possible inside a box of size n(U) pushes their intersection down until the outer edges hit the wall n(U) — once A ∪ B fills all n(U), any leftover sum n(A) + n(B) − n(U) is forced to overlap!",
            examTip =
              "Read the final question phrase TWICE: did WAEC ask for 'offers Economics' (total circle 32) or 'offers Economics ONLY' (crescent 21)?",
            animationKey = "venn_two_set_bounds",
            keyDistinctions =
              listOf(
                "'Students taking Economics' = whole circle n(E) (Only-E + Both); 'Economics ONLY' = n(E) − n(E ∩ G).",
                "ALWAYS subtract 'neither' from n(U) BEFORE plugging into n(A) + n(B) − n(A ∪ B).",
                "Minimum overlap occurs when n(neither) = 0 (n(A∪B) maximized at n(U)); Maximum overlap occurs when smaller set is a subset of larger set.",
                "If n(A) + n(B) ≤ n(U), minimum possible overlap is 0 (sets could be disjoint!).",
              ),
            examTestAngles =
              listOf(
                "Finding 'Only A' or 'Only one subject' when 'k take neither' is included.",
                "Finding minimum AND maximum possible intersection n(A ∩ B) given n(U), n(A), n(B).",
                "Percentage Venn problems using n(U) = 100% (e.g., 70% pass Math, 65% pass English, 10% fail both → Union = 90%, Both = 45%).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a class of 55 students, 32 offer Economics, 28 offer Geography, and 6 offer neither. How many offer Economics ONLY?",
                  options = listOf("21", "11", "27", "17"),
                  correctIndex = 0,
                  hint = "Subtract the 6 'neither' students first to find n(E ∪ G) = 49, find Both, then subtract Both from 32!",
                  explanation = "Union = 55 − 6 = 49. Overlap Both = 32 + 28 − 49 = 11. Economics ONLY = 32 − 11 = 21.",
                  optionExplanations =
                    listOf(
                      "Correct! Union = 55 − 6 = 49 → Both = 60 − 49 = 11 → Economics ONLY = 32 − 11 = 21.",
                      "Incorrect — 11 is the overlap n(E ∩ G) (students offering BOTH), not Economics ONLY.",
                      "Incorrect — 27 uses total 55 without subtracting the 6 'neither' students (getting false Both = 5).",
                      "Incorrect — 17 equals 28 − 11, which is Geography ONLY rather than Economics ONLY.",
                    ),
                ),
                MicroDrill(
                  prompt = "In a cohort of 50 candidates, 35 passed Mathematics and 29 passed English. What is the MINIMUM possible number who passed BOTH?",
                  options = listOf("14", "6", "29", "0"),
                  correctIndex = 0,
                  hint = "Minimize overlap by maximizing the union to all 50 candidates: min n(M ∩ E) = n(M) + n(E) − n(U).",
                  explanation = "Since 35 + 29 = 64 exceeds 50, at least 64 − 50 = 14 candidates must lie in BOTH subjects (when 0 failed both).",
                  optionExplanations =
                    listOf(
                      "Correct! With n(M ∪ E) ≤ 50, min overlap = max(0, 35 + 29 − 50) = 14.",
                      "Incorrect — 6 simply subtracts 35 − 29, which measures neither minimum nor maximum overlap.",
                      "Incorrect — 29 is the MAXIMUM possible overlap (when every English passer also passed Mathematics).",
                      "Incorrect — 0 overlap would demand 35 + 29 = 64 distinct people inside a 50-person cohort, impossible!",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Three-Set Venn Diagrams: Inside-Out Peeling & The 'Exactly-Two' Trap",
            explanation =
              "For three intersecting sets A, B, and C, always build regions **strictly from the center outward**: let `x = n(A ∩ B ∩ C)` sit at the triple heart first. Each pairwise petal `'A and B only'` MUST subtract the triple center: `n(A ∩ B) − x`! Next, peel outward to each single crescent `'A only'` by subtracting ALL three inner pieces (`x` plus the two pairwise petals touching `A`). Summing every distinct region inside the box equals `n(U) − n(neither)`. Equivalently, use the clean Inclusion-Exclusion equation: `n(A ∪ B ∪ C) = n(A) + n(B) + n(C) − [n(A∩B) + n(A∩C) + n(B∩C)] + n(A∩B∩C)`. Notice the crucial distinction: `'takes A and B'` includes `x`, whereas `'takes EXACTLY TWO subjects'` adds ONLY the three 2-way petals `(n(A∩B)−x) + (n(A∩C)−x) + (n(B∩C)−x) = [sum of pairwise] − 3x`!",
            keyFormula = "n(A\\cup B\\cup C) = \\sum n(A) - \\sum n(A\\cap B) + n(A\\cap B\\cap C)   |   \\text{Exactly Two} = \\sum n(A\\cap B) - 3x",
            mechanismWhyHow =
              "Why 'Exactly Two' subtracts 3x (NOT x!): each pairwise overlap n(A∩B), n(A∩C), and n(B∩C) contains the triple heart x once. When adding all three pairwise totals together, triple-heart students get counted 3 separate times! Excluding them leaves ∑ pairwise − 3x.",
            examTip =
              "Whenever Paper 2 reads '10 take Maths and Physics ONLY', DO NOT subtract x — they already peeled off x for you!",
            animationKey = "venn_three_set_peeling",
            keyDistinctions =
              listOf(
                "'A and B' (= n(A∩B)) INCLUDES triple-center x; 'A and B ONLY' (= n(A∩B) − x) excludes C.",
                "Adding single circles: 7 regions (3 singles + 3 two-only petals + 1 triple x) + Neither = n(U) always provides an instant checksum!",
                "'Exactly Two' excludes x (sum − 3x); 'At Least Two' includes x once (sum − 2x).",
                "In Inclusion-Exclusion, signs alternate cleanly: + singles − pairs + triple.",
              ),
            examTestAngles =
              listOf(
                "Solving unknown triple intersection x = n(A ∩ B ∩ C) via alternating sums inside Paper 2 / UTME.",
                "Computing 'Exactly Two' or 'Only One' after finding x.",
                "Recognizing wording where pairwise values are ALREADY given as 'ONLY' (no − x subtraction!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "In a 42-student club (everyone in ≥ 1 group), 22 do Robotics, 19 do Coding, 17 do Chess; 7 do Robotics & Coding, 6 do Coding & Chess, and 5 do Robotics & Chess. How many do ALL THREE (x)?",
                  options = listOf("2", "4", "18", "16"),
                  correctIndex = 0,
                  hint = "Apply n(R ∪ C ∪ Ch) = n(R)+n(C)+n(Ch) − [n(R∩C)+n(C∩Ch)+n(R∩Ch)] + x with union = 42.",
                  explanation = "42 = (22 + 19 + 17) − (7 + 6 + 5) + x = 58 − 18 + x = 40 + x ⇒ x = 2.",
                  optionExplanations =
                    listOf(
                      "Correct! Inclusion-Exclusion gives 42 = 58 − 18 + x = 40 + x, solving directly to x = 2.",
                      "Incorrect — 4 confuses pairwise sums or subtracts inconsistently.",
                      "Incorrect — 18 is simply the raw sum of the three pairwise overlaps (7 + 6 + 5).",
                      "Incorrect — 16 equals 58 − 42 without adding/subtracting the pairwise intersections cleanly.",
                    ),
                ),
                MicroDrill(
                  prompt = "In the same 42-student club (x = 2, and pairwise overlaps are 7, 6, 5), how many students join EXACTLY TWO activities?",
                  options = listOf("12", "18", "16", "14"),
                  correctIndex = 0,
                  hint = "Peel x = 2 off EACH of the three pairwise overlaps separately before adding them!",
                  explanation = "Exact two-only petals are (7 − 2) + (6 − 2) + (5 − 2) = 5 + 4 + 3 = 12 students.",
                  optionExplanations =
                    listOf(
                      "Correct! Subtracting x = 2 three times (7−2 + 6−2 + 5−2) gives 5 + 4 + 3 = 12 taking strictly two activities.",
                      "Incorrect — 18 adds 7 + 6 + 5, triple-counting the 2 students who participate in all three.",
                      "Incorrect — 16 subtracts x = 2 only ONCE (18 − 2) instead of three times (18 − 3×2).",
                      "Incorrect — 14 finds 'at least two' (12 + 2 = 14) by including the triple-overlap group once.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Relations, Function Classification & Domain Restrictions Over Real Numbers",
            explanation =
              "A **relation** connects inputs from set `X` (Domain) to outputs in `Y` (Codomain), whereas a **function** enforces one golden rule: **every valid input `x ∈ X` produces EXACTLY ONE output `y ∈ Y`** (no branching!). Therefore, **One-to-One** (injective) and **Many-to-One** (e.g., `f(x) = x²` where both `−2` and `+2` hit `4`) ARE valid functions, while **One-to-Many** (one input firing two arrows, or failing the Vertical Line Test) is NEVER a function! When functions are defined algebraically over real numbers ℝ, three rules restrict allowed Domain inputs: (1) **Denominator `≠ 0`**; (2) **Square-root interior `≥ 0`**; (3) **Combined radical-in-denominator `> 0`** (since `√0 = 0` cannot sit in a denominator!).",
            keyFormula = "\\text{Valid Functions: } \\{1\\text{-to-}1,\\; \\text{Many-to-}1\\}   |   \\frac{\\sqrt{A(x)}}{B(x)} \\implies A(x) \\ge 0 \\text{ AND } B(x) \\neq 0",
            mechanismWhyHow =
              "Why Many-to-One is valid while One-to-Many fails: think of a calculator or vending machine. Pressing button 'x' must give ONE predictable output — two different buttons (−2 and +2 on x²) displaying '4' is totally consistent (Many-to-One!), whereas pressing button '1' and randomly receiving EITHER '4' OR '5' breaks determinism (One-to-Many = NOT a function!).",
            examTip =
              "A bijection (both 1-to-1 AND Onto) pairs every input with one unique output covering ALL of Y — ONLY bijective functions possess true inverses over the whole codomain!",
            animationKey = "mapping_types_domain",
            keyDistinctions =
              listOf(
                "One-to-One and Many-to-One ARE valid functions; One-to-Many is NOT a function.",
                "Codomain (entire target pool Y) vs Range (only target values actually hit by domain inputs).",
                "Zero numerator is COMPLETELY FINE (0 / 5 = 0)! Only ZERO DENOMINATOR (5 / 0) makes f(x) undefined!",
                "Inside √(A(x)), values making A(x) = 0 are ALLOWED (√0 = 0) ONLY if the radical sits in the numerator, NOT the denominator!",
              ),
            examTestAngles =
              listOf(
                "Spotting which set of ordered pairs or arrow diagram fails to be a function (duplicate x with different y!).",
                "Finding excluded x values of rational fractions like (x + 5)/(x² − 9) or finding real domains combining √(x − 2) and (x − 5).",
                "Computing the Range of f(x) = x² + 1 over a finite discrete domain like {−2, −1, 0, 1, 2}.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Which set of ordered pairs mapping X = {1, 2, 3} into Y = {4, 5} is NOT a valid function?",
                  options = listOf(
                    "{(1, 4), (2, 4), (3, 5)}",
                    "{(1, 4), (2, 5), (3, 4)}",
                    "{(1, 4), (1, 5), (2, 5), (3, 4)}",
                    "{(1, 5), (2, 5), (3, 5)}",
                  ),
                  correctIndex = 2,
                  hint = "A function forbids ONE input x from pairing with TWO different outputs y (one-to-many).",
                  explanation = "In {(1, 4), (1, 5), (2, 5), (3, 4)}, input x = 1 branches into two conflicting outputs (4 and 5), violating uniqueness.",
                  optionExplanations =
                    listOf(
                      "Incorrect — this is a valid Many-to-One function (each of 1, 2, 3 maps to one unambiguous image).",
                      "Incorrect — this is a valid Many-to-One function hitting both 4 and 5 (onto).",
                      "Correct! Input x = 1 tries to produce BOTH 4 and 5 (One-to-Many), so it is a relation but NOT a function.",
                      "Incorrect — mapping every input to 5 is a valid constant function (unique single output per input).",
                    ),
                ),
                MicroDrill(
                  prompt = "Determine the complete real domain of h(x) = √(x − 2) / (x − 5).",
                  options = listOf("x ≥ 2 and x ≠ 5", "x > 2 and x ≠ 5", "All real x ≠ 5", "x > 5"),
                  correctIndex = 0,
                  hint = "Check BOTH rules simultaneously: numerator inside square root needs ≥ 0, denominator needs ≠ 0.",
                  explanation = "√(x − 2) requires x − 2 ≥ 0 (so x ≥ 2, including x = 2 since √0 = 0 is valid in the numerator), while denominator (x − 5) forbids x = 5.",
                  optionExplanations =
                    listOf(
                      "Correct! x = 2 gives √0 / (−3) = 0 (defined!), while x < 2 gives negative under √ and x = 5 divides by zero.",
                      "Incorrect — needlessly excludes x = 2, even though √(2 − 2) / (2 − 5) = 0 / (−3) = 0 is completely defined.",
                      "Incorrect — forgets to guard √(x − 2) against negative numbers like x = 0.",
                      "Incorrect — overly restricts valid inputs between 2 ≤ x < 5.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Composite Functions (f ∘ g), Non-Commutativity & Backward Substitutions",
            explanation =
              "Composing `f` with `g`, written `(f ∘ g)(x)` or `f(g(x))`, chains two operations **strictly from inside out**: compute `u = g(x)` FIRST, then replace every `x` inside `f`'s rule with `u`! Changing order reverses results: `f(g(x))` and `g(f(x))` are almost never equal (non-commutative!). Even when a question skips writing `f(x)` explicitly and gives an expression like `f(2x − 1) = 6x + 1`, substitute `u = 2x − 1`, solve for `x = (u + 1)/2`, and plug back into `6x + 1` to recover the clean formula `f(x) = 3x + 4` (or, for a single target number like `f(5)`, simply solve `2x − 1 = 5 ⇒ x = 3` and evaluate `6(3) + 1 = 19`!).",
            keyFormula = "(f \\circ g)(x) = f\\big(g(x)\\big)   |   f\\big(ax + b\\big) = E(x) \\xrightarrow{u = ax + b,\\; x = (u-b)/a} f(u)",
            mechanismWhyHow =
              "Why g(f(x)) ≠ f(g(x)): 'doubling THEN adding 3' outputs 2x + 3, whereas 'adding 3 THEN doubling' outputs 2(x + 3) = 2x + 6! Putting on socks then shoes cannot equal putting on shoes then socks.",
            examTip =
              "For a numeric target like f(7) when given f(2x + 1) = 4x + 5, DO NOT plug 7 for x! Solve 2x + 1 = 7 (giving x = 3) and evaluate 4(3) + 5 = 17 in 5 seconds!",
            animationKey = "composite_machine_order",
            keyDistinctions =
              listOf(
                "Evaluate (f ∘ g)(x) RIGHT-TO-LEFT: g acts FIRST on x, then f acts on g(x).",
                "Notice f(g(x)) is NOT the product f(x) · g(x)!",
                "If question gives f(2x − 1) = ..., equate the inner bracket (2x − 1) to target input before substituting.",
                "To solve f(g(x)) = g(f(x)), form BOTH composite formulas separately and equate coefficients/roots.",
              ),
            examTestAngles =
              listOf(
                "Numeric evaluation of g(f(a)) vs f(g(a)) designed so wrong-order students hit a trap option.",
                "Deriving f(x) or a numeric f(k) from backward rule f(mx + c) = px + q.",
                "Finding algebraic values of x satisfying (f ∘ g)(x) = constant.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Given f(x) = x² − 1 and g(x) = 3x − 4, evaluate g(f(2)).",
                  options = listOf("5", "3", "2", "8"),
                  correctIndex = 0,
                  hint = "Start from the INNER bracket: calculate f(2) first, then feed that result into g(...).",
                  explanation = "Inner step: f(2) = 2² − 1 = 3. Outer step: g(3) = 3(3) − 4 = 5.",
                  optionExplanations =
                    listOf(
                      "Correct! f(2) = 3, then g(3) = 3(3) − 4 = 5.",
                      "Incorrect — 3 computes f(g(2)) backwards (g(2) = 2 ⇒ f(2) = 3), reversing composition order!",
                      "Incorrect — 2 evaluates g(2) alone without applying f.",
                      "Incorrect — 8 computes f(3) = 3² − 1 instead of g(3).",
                    ),
                ),
                MicroDrill(
                  prompt = "If f(2x − 1) = 6x + 1 for all real x, determine the formula for f(x).",
                  options = listOf("f(x) = 3x + 4", "f(x) = 3x − 2", "f(x) = 12x − 5", "f(x) = 3x + 1"),
                  correctIndex = 0,
                  hint = "Set u = 2x − 1 so x = (u + 1)/2, then substitute x into 6x + 1.",
                  explanation = "Letting u = 2x − 1 gives x = (u + 1)/2. Then f(u) = 6((u + 1)/2) + 1 = 3u + 3 + 1 = 3u + 4 ⇒ f(x) = 3x + 4.",
                  optionExplanations =
                    listOf(
                      "Correct! Substituting x = (u + 1)/2 yields 3(u + 1) + 1 = 3u + 4; quick check: f(2x − 1) = 3(2x − 1) + 4 = 6x + 1!",
                      "Incorrect — substitutes x = (u − 1)/2 with a sign error: 3(u − 1) + 1 = 3u − 2.",
                      "Incorrect — plugs 2x − 1 directly into 6x + 1 as 6(2x − 1) + 1 = 12x − 5.",
                      "Incorrect — forgets to distribute 3 onto +1 inside 3(u + 1) + 1.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Inverse Functions (f⁻¹), Fractional Linear Inverses & Shoes-and-Socks Composition",
            explanation =
              "The inverse function `f⁻¹(x)` completely reverses the action of a bijection `f(x)` (`f⁻¹(f(x)) = x`), geometrically reflecting `y = f(x)` across the diagonal mirror `y = x` (swapping every point `(a, b)` into `(b, a)`). To derive `f⁻¹(x)` algebraically: write `y = f(x)`, swap `x ↔ y` (or make `x` the subject in terms of `y`), solve cleanly for `y` by collecting `y`-terms on one side and factoring `y` out for fractions like `f(x) = (2x + 1)/(x − 3)`. Beware TWO classic inverse pitfalls: (1) `f⁻¹(x)` is NEVER the multiplicative reciprocal `1 / f(x)`; (2) inverting a composite flips order like taking off shoes then socks: **`(f ∘ g)⁻¹(x) = g⁻¹(f⁻¹(x))`**! Also note for any fraction `f(x) = (ax + b)/(cx + d)`, the excluded `x` of `f⁻¹` matches the horizontal asymptote `a/c` of `f`.",
            keyFormula = "y = \\frac{ax+b}{cx+d} \\implies f^{-1}(x) = \\frac{dx - b}{-cx + a}   |   (f \\circ g)^{-1} = g^{-1} \\circ f^{-1}",
            mechanismWhyHow =
              "Why fractional inversion collects y terms cleanly: setting y = (2x + 1)/(x − 3) clears denominator first to give y(x − 3) = 2x + 1 ⇒ xy − 2x = 3y + 1 ⇒ x(y − 2) = 3y + 1 ⇒ x = (3y + 1)/(y − 2). Notice how Domain(f) excludes x = 3 while Domain(f⁻¹) excludes x = 2 (the exact Range value f can never hit!).",
            examTip =
              "If a question ONLY asks for a number like f⁻¹(11) rather than a formula, just solve the forward equation f(x) = 11 directly for x — zero formula-rearranging errors!",
            animationKey = "inverse_bijection_reversal",
            keyDistinctions =
              listOf(
                "Function superscript −1 means REVERSE MAPPING (swap x ↔ y), NEVER reciprocal fraction 1 / f(x)!",
                "Excluded value of Domain(f⁻¹) equals Range restriction of f (for (2x+1)/(x−3), f⁻¹ excludes x = 2).",
                "Composite inverse reverses order: (f ∘ g)⁻¹(x) = g⁻¹(f⁻¹(x)), NOT f⁻¹(g⁻¹(x)).",
                "Self-inverse functions satisfy f(x) = f⁻¹(x) (e.g., f(x) = (x + 1)/(x − 1) or f(x) = 10 − x).",
              ),
            examTestAngles =
              listOf(
                "Inverting a rational linear fraction f(x) = (ax + b)/(cx + d) and identifying the new excluded value of x.",
                "Finding (f ∘ g)⁻¹(k) cleanly either by inverting composite formula or solving f(g(x)) = k.",
                "Solving self-inverse / point-reflection problems using f(a) = b ⇔ f⁻¹(b) = a.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "For f(x) = (2x + 1) / (x − 3) where x ≠ 3, find f⁻¹(x) and state its excluded x value.",
                  options = listOf(
                    "(3x + 1) / (x − 2), x ≠ 2",
                    "(3x − 1) / (x + 2), x ≠ −2",
                    "(x − 3) / (2x + 1), x ≠ −1/2",
                    "(3x + 1) / (x − 3), x ≠ 3",
                  ),
                  correctIndex = 0,
                  hint = "Set y = (2x + 1)/(x − 3), clear denominator y(x − 3) = 2x + 1, collect x terms on one side, and factor x out!",
                  explanation = "y(x − 3) = 2x + 1 ⇒ xy − 2x = 3y + 1 ⇒ x = (3y + 1)/(y − 2). Swapping gives f⁻¹(x) = (3x + 1)/(x − 2), valid for x ≠ 2.",
                  optionExplanations =
                    listOf(
                      "Correct! Gathering x terms yields x(y − 2) = 3y + 1 ⇒ f⁻¹(x) = (3x + 1)/(x − 2), undefined strictly at x = 2.",
                      "Incorrect — flips signs while moving −3y and 2x across the equals sign.",
                      "Incorrect — computes the multiplicative reciprocal 1/f(x) instead of the inverse mapping f⁻¹(x).",
                      "Incorrect — copies the original domain restriction x ≠ 3 instead of inspecting the new denominator (x − 2).",
                    ),
                ),
                MicroDrill(
                  prompt = "Let f(x) = 2x + 3 and g(x) = x − 5. Evaluate (f ∘ g)⁻¹(5).",
                  options = listOf("6", "3", "3.5", "−1"),
                  correctIndex = 0,
                  hint = "Either compute (f ∘ g)(x) = 2(x − 5) + 3 = 2x − 7 and solve 2x − 7 = 5, OR apply g⁻¹(f⁻¹(5))!",
                  explanation = "(f ∘ g)(x) = 2(x − 5) + 3 = 2x − 7. Setting 2x − 7 = 5 yields 2x = 12 ⇒ x = 6 (check: g(6)=1, f(1)=5).",
                  optionExplanations =
                    listOf(
                      "Correct! Solving (f ∘ g)(x) = 5 → 2x − 7 = 5 gives x = 6; equivalently g⁻¹(f⁻¹(5)) = g⁻¹(1) = 1 + 5 = 6!",
                      "Incorrect — 3 computes the FORWARD composite (f ∘ g)(5) = 2(5 − 5) + 3 = 3 instead of the inverse!",
                      "Incorrect — 3.5 applies inverses in the WRONG order f⁻¹(g⁻¹(5)) = f⁻¹(10) = 7/2 = 3.5!",
                      "Incorrect — −1 substitutes 5 wrongly while isolating x in f⁻¹.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic03SetsPractice.workedExamples,
      guidedPractice = MathTopic03SetsPractice.guidedPractice,
      scenarios = MathTopic03SetsPractice.scenarios,
      misconceptions = MathTopic03SetsPractice.misconceptions,
      masteryProject = MathTopic03SetsPractice.masteryProject,
      cheatSheet = MathTopic03SetsPractice.cheatSheet,
      labType = PracticalLabType.SETS_VENN_LAB,
      labBrief =
        "Explore the 3-mode Sets, Venn & Functions Lab: shade 2-set regions + 'Neither' bounds live, peel 3-set regions inside-out to inspect 'Only Two' petals, and run real-time Arrow Diagrams checking 1-to-1, Many-to-One, invalid 1-to-Many & inverse undo f⁻¹!",
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "PhET — Function Builder (Inputs, Operations & Inverse Undo)",
            provider = "PhET Interactive Simulations",
            kind = "Interactive Simulation",
            url = "https://phet.colorado.edu/en/simulations/function-builder",
            description = "Build multi-step composite functions and test reverse inverse operations interactively.",
          ),
          VerifiedExternalResource(
            title = "Khan Academy — Sets, Venn Diagrams & Functions Reference",
            provider = "Khan Academy",
            kind = "Concept Guide",
            url = "https://www.khanacademy.org/math/algebra/x2f8bb11595b61c86:functions",
            description = "Structured lessons covering function notation, domain/range restrictions, and inverses.",
          ),
        ),
      exercises = MathTopic03SetsPractice.exercises,
    )
}
