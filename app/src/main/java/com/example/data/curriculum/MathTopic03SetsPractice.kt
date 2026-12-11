package com.example.data.curriculum

/**
 * Practice bank, graded worked examples, Nigerian real-world applications, misconception analysis,
 * applied mastery project, and exam-style quiz for Mathematics Topic 03
 * (Sets, Venn Diagrams & Functions / Mapping).
 */
internal object MathTopic03SetsPractice {

  val workedExamples: List<WorkedExample> =
    listOf(
      WorkedExample(
        title = "Set-Builder Subsets (2ⁿ − 1), De Morgan's Law & Complement Check",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "Given Universal set U = {x ∈ ℤ : 1 ≤ x ≤ 8}, A = {prime numbers in U}, and B = {even numbers in U}, determine (a) how many proper subsets A has, and (b) list the elements of A′ ∩ B′.",
        steps =
          listOf(
            "Step 1 — List rosters carefully: U = {1, 2, 3, 4, 5, 6, 7, 8}; A = {2, 3, 5, 7} (recall 1 is NOT prime!); B = {2, 4, 6, 8}.",
            "Step 2 (a) — Cardinality n(A) = 4 ⇒ Total subsets = 2⁴ = 16 ⇒ Proper subsets = 2⁴ − 1 = 15.",
            "Step 3 (b) — Apply De Morgan: A′ ∩ B′ = (A ∪ B)′.",
            "Step 4 (b) — A ∪ B = {2, 3, 4, 5, 6, 7, 8}; complement inside U leaves strictly {1}.",
          ),
        finalAnswer = "(a) 15 proper subsets   |   (b) {1}",
        examinerTrap =
          "Remember 1 is NOT a prime number (and 2 IS the only even prime!); omitting 2 from A or falsely putting 1 in A ruins both parts.",
      ),
      WorkedExample(
        title = "Two-Set Class Survey & Minimum/Maximum Overlap Bounds",
        examSource = "WAEC WASSCE-Style Paper 2 Worked Problem",
        problemStatement =
          "In a class of 50 students, 32 offer Biology, 24 offer Chemistry, and 4 offer neither. (a) How many offer ONLY Biology? (b) If the 'neither' count were unknown, what are the minimum and maximum possible overlaps?",
        steps =
          listOf(
            "Step 1 (a) — Subtract the 4 students offering neither from the total: n(B ∪ C) = 50 − 4 = 46.",
            "Step 2 (a) — Overlap Both = n(B) + n(C) − n(B ∪ C) = 32 + 24 − 46 = 10 students.",
            "Step 3 (a) — Biology ONLY = n(B) − n(B ∩ C) = 32 − 10 = 22 students.",
            "Step 4 (b) — Without knowing 'neither': min overlap = max(0, 32 + 24 − 50) = 6 (when neither = 0); max overlap = min(32, 24) = 24 (if every Chemistry student also takes Biology).",
          ),
        finalAnswer = "(a) 22 Biology ONLY   |   (b) 6 ≤ n(B ∩ C) ≤ 24",
        examinerTrap =
          "Always peel out the 'neither' group BEFORE applying n(A) + n(B) − n(A ∪ B); and never report 'Both = 10' when the prompt asks for 'ONLY Biology'!",
      ),
      WorkedExample(
        title = "Three-Set Science Survey — Inside-Out Triple Peeling & Exactly Two",
        examSource = "WAEC WASSCE-Style Paper 2 Synthesis Problem",
        problemStatement =
          "Of 60 SS3 students surveyed on Math (M), Physics (P), and Chemistry (C): 32 take M, 28 take P, 26 take C; 14 take M & P, 12 take P & C, 10 take M & C, while 4 take none. Find (a) x = n(M ∩ P ∩ C), (b) how many take Physics ONLY, and (c) how many take EXACTLY TWO subjects.",
        steps =
          listOf(
            "Step 1 (a) — Compute students in at least one subject: n(M ∪ P ∪ C) = 60 − 4 = 56.",
            "Step 2 (a) — Inclusion-Exclusion: 56 = (32 + 28 + 26) − (14 + 12 + 10) + x = 86 − 36 + x = 50 + x ⇒ x = 6.",
            "Step 3 (b) — Peel P petals inside-out: n(M∩P only) = 14 − 6 = 8; n(P∩C only) = 12 − 6 = 6. Therefore Physics ONLY = 28 − (8 + 6 + 6) = 8.",
            "Step 4 (c) — Sum strictly two-subject petals: (14 − 6) + (12 − 6) + (10 − 6) = 8 + 6 + 4 = 18 students.",
          ),
        finalAnswer = "(a) x = 6   |   (b) 8 Physics ONLY   |   (c) 18 take exactly two",
        examinerTrap =
          "Never add 14 + 12 + 10 = 36 for 'exactly two' — every single pairwise number contains x = 6, so you must subtract x three times (36 − 3×6 = 18)!",
      ),
      WorkedExample(
        title = "Composite Function Order & Backward Algebraic Substitution",
        examSource = "JAMB UTME-Style Worked Problem",
        problemStatement =
          "(a) If f(x) = x² − 2x and g(x) = 3x − 1, evaluate f(g(1)) and g(f(1)), and (b) given f(2x + 1) = 4x + 5, find f(7).",
        steps =
          listOf(
            "Step 1 (a) — For f(g(1)): inner g(1) = 3(1) − 1 = 2 ⇒ outer f(2) = 2² − 2(2) = 0.",
            "Step 2 (a) — For g(f(1)): inner f(1) = 1² − 2(1) = −1 ⇒ outer g(−1) = 3(−1) − 1 = −4 (clearly f(g(1)) ≠ g(f(1))!).",
            "Step 3 (b) — To find f(7) from f(2x + 1) = 4x + 5, set inner bracket equal to 7: 2x + 1 = 7 ⇒ 2x = 6 ⇒ x = 3.",
            "Step 4 (b) — Plug x = 3 into RHS: f(7) = 4(3) + 5 = 17.",
          ),
        finalAnswer = "f(g(1)) = 0 ≠ g(f(1)) = −4   |   f(7) = 17",
        examinerTrap =
          "Do NOT substitute 7 for x in 4x + 5 — 7 is the value of (2x + 1), NOT x itself!",
      ),
      WorkedExample(
        title = "Fractional Linear Inverse f⁻¹(x), Domain Exclusions & (f ∘ g)⁻¹",
        examSource = "WAEC WASSCE / NECO SSCE-Style Worked Problem",
        problemStatement =
          "Let f(x) = (3x + 2) / (x − 4) for x ≠ 4, and g(x) = 2x − 1. (a) Find f⁻¹(x) and state its excluded domain value. (b) Evaluate (f ∘ g)⁻¹(5).",
        steps =
          listOf(
            "Step 1 (a) — Let y = (3x + 2)/(x − 4). Clear denominator: y(x − 4) = 3x + 2 ⇒ xy − 4y = 3x + 2.",
            "Step 2 (a) — Group x-terms on left: x(y − 3) = 4y + 2 ⇒ x = (4y + 2)/(y − 3). Hence f⁻¹(x) = (4x + 2)/(x − 3), valid for x ≠ 3.",
            "Step 3 (b) — Apply inverse-reversal rule (f ∘ g)⁻¹(5) = g⁻¹(f⁻¹(5)) — or solve f(g(x)) = 5 directly:",
            "Step 4 (b) — Compute f⁻¹(5) = (4(5) + 2)/(5 − 3) = 22 / 2 = 11. Now invert g(x) = 2x − 1 ⇒ g⁻¹(x) = (x + 1)/2 ⇒ g⁻¹(11) = (11 + 1)/2 = 6.",
          ),
        finalAnswer = "(a) f⁻¹(x) = (4x + 2)/(x − 3), x ≠ 3   |   (b) (f ∘ g)⁻¹(5) = 6",
        examinerTrap =
          "Forgetting to check g(6) = 11, f(11) = 35/7 = 5! Reversing order incorrectly to f⁻¹(g⁻¹(5)) would compute f⁻¹(3), which hits division by zero!",
      ),
    )

  val guidedPractice: GuidedPracticeTask =
    GuidedPracticeTask(
      prompt =
        "In a survey of 40 SS3 science students, 24 offer Biology, 20 offer Chemistry, and 5 offer neither. Also given h(x) = (2x − 3) / (x + 1), find (1) Biology ONLY, and (2) h⁻¹(1) together with the domain exclusion of h⁻¹.",
      difficulty = "JAMB / WAEC Foundation",
      estimatedMinutes = 8,
      hints =
        listOf(
          "Hint 1: Remove the 5 'neither' students first: n(B ∪ C) = 40 − 5 = 35, then compute n(B ∩ C) = 24 + 20 − 35.",
          "Hint 2: Subtract the overlap cleanly from 24 to isolate Biology ONLY.",
          "Hint 3: For h(x) = (2x − 3)/(x + 1), solve y(x + 1) = 2x − 3 for x in terms of y, read the new denominator = 0 for excluded x, and plug in x = 1!",
        ),
      expectedApproach =
        "Subtract neither → compute Venn overlap & crescent → invert fractional linear function y ↔ x → read excluded denominator & evaluate h⁻¹(1).",
      completeSolution =
        "1. Union = 40 − 5 = 35 ⇒ Both = 24 + 20 − 35 = 9 ⇒ Biology ONLY = 24 − 9 = 15 students.\n" +
          "2. y(x + 1) = 2x − 3 ⇒ xy − 2x = −y − 3 ⇒ x(y − 2) = −(y + 3) ⇒ h⁻¹(x) = (x + 3)/(2 − x), valid for x ≠ 2. Setting x = 1 gives h⁻¹(1) = 4/1 = 4 (check: h(4) = 5/5 = 1!).",
    )

  val scenarios: List<RealLifeScenario> =
    listOf(
      RealLifeScenario(
        title = "JAMB / University Cut-Off Subject Filtering & Elective Timetables",
        industryDomain = "Nigerian University Admissions & School Admin",
        narrative =
          "Nigerian university registrars filter thousands of JAMB applicants using exact Set Intersections (English ∩ Math ∩ Physics ∩ Chemistry), while secondary schools apply 3-set Venn inclusion-exclusion so Physics, Economics, and Further Maths exams never clash.",
        examConnection = "Direct real-world motivation for 3-set Venn overlaps, complements, and disjoint events.",
      ),
      RealLifeScenario(
        title = "SQL Database Queries & E-Commerce Product Recommendations",
        industryDomain = "Software Engineering & FinTech Data",
        narrative =
          "E-commerce platforms across Lagos match shoppers who viewed Power Banks (A) AND Solar Fans (B) NOT yet checked out (C′) via Boolean database set filters A ∩ B ∩ C′ millions of times per second.",
        examConnection = "Illustrates literally how Set Difference (A − B) and De Morgan's Laws optimize search queries.",
      ),
      RealLifeScenario(
        title = "₦-to-USD FX Converters & Meter Tariff Inverse Pipelines",
        industryDomain = "Digital Banking & Electricity Billing",
        narrative =
          "Prepaid electricity vending composes tariff functions (Naira → VAT deduction → kWh units: f(g(x))) and uses exact bijective inverse functions (kWh consumed → equivalent Naira recharge: (f ∘ g)⁻¹) for reverse auditing.",
        examConnection = "Shows why composition order f(g(x)) ≠ g(f(x)) and why only 1-to-1 onto mappings invert uniquely.",
      ),
      RealLifeScenario(
        title = "Cryptographic Bijections & Hash Table Domain Guards",
        industryDomain = "Cybersecurity & Telecom Routing",
        narrative =
          "Every NIN verification or bank token generator relies on strict functions where one ID NEVER branches to two conflicting records (no 1-to-Many!) and guards zero-denominators cleanly before runtime execution.",
        examConnection = "Reinforces function determinism (1-to-1 / Many-to-One vs invalid 1-to-Many) and domain restrictions.",
      ),
    )

  val misconceptions: List<MisconceptionAnalysis> =
    listOf(
      MisconceptionAnalysis(
        wrongBelief = "In a 3-set Venn problem, '14 offer Math and Physics' means the same region as '14 offer Math and Physics ONLY'.",
        whyStudentsBelieveIt = "In everyday speech 'A and B' often sounds exclusive, hiding the third circle C.",
        correctUnderstanding = "'A and B' denotes the ENTIRE lens A ∩ B INCLUDING the triple intersection x = n(A ∩ B ∩ C). 'A and B ONLY' equals n(A ∩ B) − x!",
        avoidanceRule = "Underline the word ONLY! No ONLY → subtract triple x; ONLY present → already excluded!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "f⁻¹(x) means the multiplicative reciprocal 1 / f(x), and (f ∘ g)⁻¹ = f⁻¹ ∘ g⁻¹.",
        whyStudentsBelieveIt = "In arithmetic and indices, exponent −1 means reciprocal (x⁻¹ = 1/x).",
        correctUnderstanding = "For functions, superscript −1 represents the REVERSE inverse mapping (swap x ↔ y, undo steps backwards), so (f ∘ g)⁻¹ = g⁻¹ ∘ f⁻¹!",
        avoidanceRule = "Think 'Undo Machine' (swap x and y) and 'Shoes off before Socks' for composite inverses!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "A Many-to-One mapping (such as f(x) = x², where −2 and +2 both give 4) is NOT a function.",
        whyStudentsBelieveIt = "Students confuse the test for a function (Vertical Line Test) with the test for an inverse (Horizontal Line Test / 1-to-1).",
        correctUnderstanding = "Many-to-One IS 100% a valid function because each single x produces only ONE y. Only ONE-to-MANY (one x shooting two arrows) fails to be a function!",
        avoidanceRule = "Check arrows leaving X: max 1 arrow out per x = VALID function; 2 arrows leaving one x = INVALID!",
      ),
      MisconceptionAnalysis(
        wrongBelief = "(A ∪ B)′ equals A′ ∪ B′, and the empty set ∅ has proper subsets or set {2, 3, 3} has 3 elements.",
        whyStudentsBelieveIt = "Distributing a minus-like prime symbol directly across brackets and reading element commas mechanically.",
        correctUnderstanding = "De Morgan's Law flips union ↔ intersection: (A ∪ B)′ = A′ ∩ B′; duplicates count once ({2, 3, 3} = {2, 3}, n = 2); and ∅ has 2⁰ = 1 subset (0 proper subsets).",
        avoidanceRule = "Prime flips ∪ ↔ ∩ cleanly; deduplicate sets BEFORE computing 2ⁿ!",
      ),
    )

  val masteryProject: TopicMasteryProject =
    TopicMasteryProject(
      title = "University STEM Admissions Filter & Tariff Mapping Audit",
      format = "Applied Set-Logic & Functional Routing Specification",
      nigerianScenario =
        "You are designing an admissions screening dashboard for 60 STEM applicants (evaluating 3-set Physics/Chemistry/Biology subject overlaps), automating rational tariff function domain checks, and auditing inverse fee-conversion formulas.",
      stages =
        listOf(
          "Peel triple overlaps outward to report exact two-subject-only counts cleanly.",
          "Derive linear and rational inverse mappings via x ↔ y reversal.",
          "Flag denominator zeros cleanly to prevent invalid real inputs.",
        ),
      rubricCriteria =
        listOf(
          "Subtracts triple center x before stating pairwise-only counts.",
          "Reverses multi-step operations in proper inverse order without using 1/f(x).",
          "Lists every excluded denominator root accurately in set-exclusion notation.",
        ),
      modelResponse =
        "Among 60 students with 15 taking P∩C and 8 taking all three sciences, P∩C ONLY equals 15 − 8 = 7. Inverting f(x) = (3x − 4)/2 gives f⁻¹(x) = (2x + 4)/3. Domain of g(x) = (x + 5)/(2x − 6) excludes x = 3.",
      verificationTasks =
        listOf(
          ProjectVerificationTask(
            id = "vp_math_03_1",
            criterionTitle = "Three-Set Venn Allocation",
            prompt = "In a survey of 60 students, 8 take all 3 sciences and 15 take Physics & Chemistry. How many take ONLY Physics & Chemistry (not Biology)?",
            options = listOf("7", "8", "15", "23"),
            correctIndex = 0,
            feedback = "Peel the triple overlap outward: n(P∩C only) = 15 − 8 = 7.",
          ),
          ProjectVerificationTask(
            id = "vp_math_03_2",
            criterionTitle = "Inverse Function Derivation",
            prompt = "Find f⁻¹(x) for linear function f(x) = (3x − 4) / 2.",
            options = listOf("(2x + 4) / 3", "(2x − 4) / 3", "(3x + 4) / 2", "(4x − 2) / 3"),
            correctIndex = 0,
            feedback = "Let y = (3x − 4)/2 → 2y + 4 = 3x → x = (2y + 4)/3, so f⁻¹(x) = (2x + 4)/3.",
          ),
          ProjectVerificationTask(
            id = "vp_math_03_3",
            criterionTitle = "Excluded Rational Domain",
            prompt = "What real x value must be excluded from the domain of g(x) = (x + 5) / (2x − 6)?",
            options = listOf("x = −5", "x = 0", "x = 3", "x = 6"),
            correctIndex = 2,
            feedback = "Setting denominator 2x − 6 = 0 excludes x = 3.",
          ),
        ),
    )

  val cheatSheet: TopicCheatSheet =
    TopicCheatSheet(
      overview = "Deduplicate before 2ⁿ (proper = 2ⁿ−1); De Morgan flips ∪↔∩; Peel 3-set center x outward; f(g(x)) goes right-to-left; f⁻¹ swaps x↔y.",
      symbolLegend =
        listOf(
          "Subsets = 2ⁿ; Proper = 2ⁿ − 1",
          "(A ∪ B)′ = A′ ∩ B′; (A ∩ B)′ = A′ ∪ B′",
          "n(A ∪ B) = n(A) + n(B) − n(A ∩ B)",
          "3-set Union = ∑A − ∑Pairs + Triple x",
          "Exactly Two = ∑Pairs − 3x",
          "Domain: Denom ≠ 0 & √arg ≥ 0",
          "1-to-1 & Many-to-1 = Valid; 1-to-Many ≠ Func",
          "(f ∘ g)⁻¹ = g⁻¹ ∘ f⁻¹",
        ),
      commonTraps =
        listOf(
          "Treating 'A and B' as 'A and B ONLY' in 3-set Venn problems",
          "Forgetting to subtract 'neither' from n(U) before solving circles",
          "Calling f⁻¹(x) the reciprocal 1/f(x) or confusing Many-to-One with One-to-Many",
          "Plugging a target constant k into x directly instead of setting inner bracket = k",
        ),
      memoryAid =
        "Deduplicate → De Morgan Flips → Peel Center x Outward → Functions Shoot Max One Arrow!",
    )

  val exercises: List<PracticeQuestion> =
    listOf(
      PracticeQuestion(
        id = "ex_math_03_1",
        topic = "Two-Set Inclusion-Exclusion",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.6 (Sets & Venn Diagrams)",
        cognitiveLevel = "Comprehension",
        question = "In a club of 40 members, 25 play tennis, 22 play chess, and every member plays at least one game. How many members play BOTH?",
        options = listOf("3", "7", "15", "18"),
        correctIndex = 1,
        hint = "Use n(T ∩ C) = n(T) + n(C) − n(T ∪ C) with n(T ∪ C) = 40 since nobody plays neither.",
        stepByStepSolution =
          "n(T ∪ C) = 40. Thus n(T ∩ C) = 25 + 22 − 40 = 47 − 40 = 7 play both.",
        optionExplanations =
          listOf(
            "Incorrect — 3 simply subtracts 25 − 22 instead of adding 25 + 22 − 40.",
            "Correct! 25 + 22 = 47 counts the overlap twice inside 40 members, so 47 − 40 = 7 play both.",
            "Incorrect — 15 equals 22 − 7, which is Chess ONLY rather than Both.",
            "Incorrect — 18 equals 25 − 7, which is Tennis ONLY rather than Both.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_2",
        topic = "Subsets & Power Set",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Set Theory)",
        cognitiveLevel = "Comprehension",
        question = "How many proper subsets does the set P = {2, 3, 5, 7} have?",
        options = listOf("8", "15", "16", "14"),
        correctIndex = 1,
        hint = "Total subsets equal 2ⁿ; proper subsets exclude the whole set P itself (2ⁿ − 1).",
        stepByStepSolution =
          "P has n = 4 distinct elements. Total subsets = 2⁴ = 16; proper subsets = 16 − 1 = 15.",
        optionExplanations =
          listOf(
            "Incorrect — 8 evaluates 2³, undercounting the 4 elements of P.",
            "Correct! Total subsets = 2⁴ = 16, and removing P itself leaves 16 − 1 = 15 proper subsets.",
            "Incorrect — 16 equals ALL subsets 2⁴, including P itself (which is NOT a proper subset).",
            "Incorrect — 14 subtracts both P and ∅, whereas the empty set ∅ IS a valid proper subset of any non-empty set.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_3",
        topic = "De Morgan Complement",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.6 (Set Operations)",
        cognitiveLevel = "Comprehension",
        question = "If U = {1, 2, 3, 4, 5, 6}, A = {1, 3, 5}, and B = {2, 3, 6}, find (A ∪ B)′.",
        options = listOf("{4}", "{3}", "{1, 2}", "{4, 5}"),
        correctIndex = 0,
        hint = "List A ∪ B first, then select every element of U NOT inside A ∪ B.",
        stepByStepSolution =
          "A ∪ B = {1, 2, 3, 5, 6}. Complement inside U = {1, 2, 3, 4, 5, 6} leaves strictly {4}.",
        optionExplanations =
          listOf(
            "Correct! Since A ∪ B covers {1, 2, 3, 5, 6}, the only element remaining in U is {4}.",
            "Incorrect — {3} is the intersection A ∩ B, not the complement of the union.",
            "Incorrect — {1, 2} omits 3, 5, 6 and belongs inside A ∪ B rather than its complement.",
            "Incorrect — 5 belongs to A (and therefore to A ∪ B), so 5 cannot lie in (A ∪ B)′.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_4",
        topic = "Composite Function Evaluation",
        examType = "JAMB",
        year = 2022,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.6 (Mappings & Functions)",
        cognitiveLevel = "Application",
        question = "If f(x) = x² + 1 and g(x) = 2x − 3, evaluate f(g(2)).",
        options = listOf("2", "5", "7", "10"),
        correctIndex = 0,
        hint = "Evaluate the inner function g(2) first, then substitute that integer into f(...).",
        stepByStepSolution =
          "g(2) = 2(2) − 3 = 1; then f(1) = 1² + 1 = 2.",
        optionExplanations =
          listOf(
            "Correct! Evaluating inside-out gives g(2) = 1, followed by f(1) = 1² + 1 = 2.",
            "Incorrect — 5 evaluates f(2) = 5 first instead of g(2) = 1.",
            "Incorrect — 7 computes g(f(2)) = g(5) = 2(5) − 3 = 7, reversing the composition order!",
            "Incorrect — 10 sums 2(5) rather than evaluating f(g(2)).",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_5",
        topic = "Universal Cardinality",
        examType = "WAEC",
        year = 2021,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. A (Venn Diagrams)",
        cognitiveLevel = "Comprehension",
        question = "Given n(P) = 18, n(Q) = 15, n(P ∩ Q) = 6, and n((P ∪ Q)′) = 3, find n(U).",
        options = listOf("27", "30", "33", "36"),
        correctIndex = 1,
        hint = "First calculate n(P ∪ Q) = 18 + 15 − 6, then add the 3 elements outside both sets.",
        stepByStepSolution =
          "n(P ∪ Q) = 18 + 15 − 6 = 27. Add 3 'neither' elements: n(U) = 27 + 3 = 30.",
        optionExplanations =
          listOf(
            "Incorrect — 27 is n(P ∪ Q) alone, forgetting to add the 3 elements outside P ∪ Q.",
            "Correct! Inclusion-Exclusion gives n(P ∪ Q) = 27, plus 3 outside gives n(U) = 30.",
            "Incorrect — 33 equals 18 + 15 (summing sets without subtracting overlap 6 or adding 3).",
            "Incorrect — 36 adds 18 + 15 + 3 without subtracting the double-counted overlap 6.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_6",
        topic = "Rational Function Domain",
        examType = "NECO",
        year = 2023,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (Functions)",
        cognitiveLevel = "Comprehension",
        question = "For what real values of x is f(x) = (x + 5) / (x² − 9) undefined?",
        options = listOf("x = −5", "x = 3 or x = −3", "x = 9", "x = 0"),
        correctIndex = 1,
        hint = "A rational fraction is undefined strictly when its denominator equals zero; solve x² − 9 = 0.",
        stepByStepSolution =
          "Setting denominator x² − 9 = 0 gives (x − 3)(x + 3) = 0 ⇒ x = 3 or x = −3.",
        optionExplanations =
          listOf(
            "Incorrect — x = −5 makes the NUMERATOR zero (0 / 16 = 0), which is completely valid and defined!",
            "Correct! Denominator x² − 9 factors to (x − 3)(x + 3) = 0, failing division by zero at BOTH x = 3 and x = −3.",
            "Incorrect — x = 9 yields 14 / 72, ignoring the square on x² − 9 = 0.",
            "Incorrect — x = 0 yields 5 / (−9), which is defined.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_7",
        topic = "Two-Set Overlap Bounds",
        examType = "JAMB",
        year = 2020,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 1.6 (Set Bounds)",
        cognitiveLevel = "Analysis",
        question = "In a survey of 50 shoppers, 34 buy rice and 28 buy beans. Find the MINIMUM possible number who buy BOTH.",
        options = listOf("12", "28", "6", "0"),
        correctIndex = 0,
        hint = "Minimum intersection occurs when n(R ∪ B) expands to all 50 shoppers: min = n(R) + n(B) − n(U).",
        stepByStepSolution =
          "Since n(R ∪ B) ≤ 50, n(R ∩ B) = n(R) + n(B) − n(R ∪ B) ≥ 34 + 28 − 50 = 62 − 50 = 12.",
        optionExplanations =
          listOf(
            "Correct! With at most 50 shoppers total, 34 + 28 − 50 = 12 is the smallest forced overlap (when nobody buys neither).",
            "Incorrect — 28 is the MAXIMUM possible overlap (when every bean shopper also buys rice).",
            "Incorrect — 6 equals 34 − 28, unrelated to minimum inclusion-exclusion overlap.",
            "Incorrect — 0 overlap is impossible because 34 + 28 = 62 > 50.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_8",
        topic = "Three-Set Venn Analysis",
        examType = "WAEC",
        year = 2022,
        sourceBasis = "Original WASSCE-calibrated diagram question aligned with WAEC Sec. A (Three-Set Venn)",
        cognitiveLevel = "Analysis",
        diagramSpec = QuestionDiagramSpec.THREE_SET_VENN_DIAGRAM,
        question =
          "In the 3-set survey diagram (`n(U)=60`, `M=32`, `P=28`, `C=26`, `M∩P=14`, `P∩C=12`, `M∩C=10`, `Neither=4`), determine the triple overlap x = n(M ∩ P ∩ C) and the number taking Physics ONLY.",
        options = listOf(
          "x = 6 and Physics ONLY = 8",
          "x = 6 and Physics ONLY = 14",
          "x = 4 and Physics ONLY = 10",
          "x = 8 and Physics ONLY = 6",
        ),
        correctIndex = 0,
        hint = "Set 60 − 4 = 56 = (32+28+26) − (14+12+10) + x to solve x, then peel (14−x) and (12−x) and x out of 28.",
        stepByStepSolution =
          "n(M ∪ P ∪ C) = 60 − 4 = 56 = 86 − 36 + x ⇒ x = 6. Then M∩P only = 14 − 6 = 8 and P∩C only = 12 − 6 = 6. Physics ONLY = 28 − (8 + 6 + 6) = 8.",
        optionExplanations =
          listOf(
            "Correct! Solving 56 = 50 + x gives x = 6, so P ONLY = 28 − (8 + 6 + 6) = 8.",
            "Incorrect — gets x = 6 right, but subtracts only pairwise overlaps inconsistently or leaves x inside Physics ONLY.",
            "Incorrect — forgets to subtract the 4 'neither' students when setting up 60 = 50 + x (wrongly obtaining x = 10 or mixing regions).",
            "Incorrect — reverses x = 6 and Physics ONLY = 8.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_9",
        topic = "Mapping & Function Validity",
        examType = "JAMB",
        year = 2019,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.6 (Mappings)",
        cognitiveLevel = "Comprehension",
        question = "Which statement about mappings from Domain X to Codomain Y is ALWAYS TRUE?",
        options = listOf(
          "A Many-to-One mapping is a valid function, whereas a One-to-Many relation is NOT a function.",
          "A One-to-Many mapping is a valid function, whereas a Many-to-One mapping is NOT a function.",
          "Every function must be onto (Range = Codomain) to be valid.",
          "A function has an inverse over Y even when two inputs map to the same output.",
        ),
        correctIndex = 0,
        hint = "A function simply forbids one input x from producing two conflicting outputs y.",
        stepByStepSolution =
          "Functions allow multiple inputs to share one output (Many-to-One, e.g., f(x) = x²), while forbidding a single input from branching into multiple outputs (One-to-Many).",
        optionExplanations =
          listOf(
            "Correct! Each input x maps to at most one output y in both 1-to-1 and Many-to-One mappings, whereas One-to-Many fails determinism.",
            "Incorrect — swaps the definition backwards: One-to-Many fails the vertical line / single-image test!",
            "Incorrect — functions need not be onto (into mappings like f(x) = x² into ℝ are valid functions).",
            "Incorrect — non-injective (Many-to-One) mappings cannot invert into a single-valued function across Y.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_10",
        topic = "Fractional Linear Inverse",
        examType = "WAEC",
        year = 2023,
        sourceBasis = "Original WASSCE-calibrated question aligned with WAEC Sec. B (Inverse Functions)",
        cognitiveLevel = "Application",
        question = "Find the inverse f⁻¹(x) of f(x) = (3x + 2) / (x − 4), stating the excluded x value.",
        options = listOf(
          "(4x + 2) / (x − 3), x ≠ 3",
          "(4x − 2) / (x + 3), x ≠ −3",
          "(x − 4) / (3x + 2), x ≠ −2/3",
          "(3x − 2) / (x + 4), x ≠ −4",
        ),
        correctIndex = 0,
        hint = "Set y = (3x + 2)/(x − 4), multiply out y(x − 4) = 3x + 2, gather x terms on one side, and factor x.",
        stepByStepSolution =
          "y(x − 4) = 3x + 2 ⇒ xy − 3x = 4y + 2 ⇒ x(y − 3) = 4y + 2 ⇒ f⁻¹(x) = (4x + 2)/(x − 3), undefined at x = 3.",
        optionExplanations =
          listOf(
            "Correct! Solving for x yields (4y + 2)/(y − 3), excluding denominator zero at x = 3.",
            "Incorrect — flips signs across the numerator and denominator during transposition.",
            "Incorrect — writes the algebraic reciprocal 1 / f(x) rather than the inverse mapping.",
            "Incorrect — fails to rearrange xy − 3x cleanly.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_11",
        topic = "Backward Functional Evaluation",
        examType = "JAMB",
        year = 2021,
        sourceBasis = "Original UTME-calibrated question aligned with JAMB Sec. 2.6 (Functions)",
        cognitiveLevel = "Application",
        question = "Given f(2x + 1) = 4x + 5 for all real x, find the value of f(7).",
        options = listOf("17", "33", "19", "14"),
        correctIndex = 0,
        hint = "Find the x value that turns the inner bracket (2x + 1) into 7, then substitute THAT x into 4x + 5.",
        stepByStepSolution =
          "Set 2x + 1 = 7 ⇒ 2x = 6 ⇒ x = 3. Plug x = 3 into 4x + 5: f(7) = 4(3) + 5 = 17.",
        optionExplanations =
          listOf(
            "Correct! 2x + 1 = 7 gives x = 3, and 4(3) + 5 = 17 (formula f(x) = 2x + 3 also gives f(7) = 17).",
            "Incorrect — 33 plugs 7 directly into 4(7) + 5 = 33 instead of solving 2x + 1 = 7 first!",
            "Incorrect — 19 miscomputes 2x − 1 = 7 ⇒ x = 4 and substitutes into 4x + 3 instead of solving 2x + 1 = 7.",
            "Incorrect — 14 substitutes x = 3 into 4x + 2.",
          ),
      ),
      PracticeQuestion(
        id = "ex_math_03_12",
        topic = "Combined Radical-Denominator Domain",
        examType = "NECO",
        year = 2020,
        sourceBasis = "Original NECO-calibrated question aligned with WAEC/NECO Sec. B (Function Domains)",
        cognitiveLevel = "Analysis",
        question = "Determine the domain over real numbers of k(x) = √(x − 3) / (x − 7).",
        options = listOf(
          "x ≥ 3 and x ≠ 7",
          "x > 3 and x ≠ 7",
          "x ≤ 3 and x ≠ 7",
          "x > 7",
        ),
        correctIndex = 0,
        hint = "Numerator square root allows ≥ 0 (so x = 3 is valid!), while denominator forbids x = 7.",
        stepByStepSolution =
          "For √(x − 3) to be real, x − 3 ≥ 0 ⇒ x ≥ 3. Since denominator (x − 7) ≠ 0, exclude x = 7 → {x ∈ ℝ : x ≥ 3, x ≠ 7}.",
        optionExplanations =
          listOf(
            "Correct! At x = 3, k(3) = √0 / (−4) = 0 is completely defined, while x < 3 yields imaginary roots and x = 7 divides by zero.",
            "Incorrect — excludes x = 3 unnecessarily because √(x − 3) sits in the numerator, not the denominator.",
            "Incorrect — reverses inequality direction x − 3 ≥ 0.",
            "Incorrect — discards valid real inputs across 3 ≤ x < 7.",
          ),
      ),
    )
}
