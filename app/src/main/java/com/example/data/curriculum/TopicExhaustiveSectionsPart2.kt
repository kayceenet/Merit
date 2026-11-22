package com.example.data.curriculum

/**
 * Syllabus-exhaustive concept extensions for remaining Physics (9), Mathematics (10), and Chemistry
 * (11) lessons so every STEM topic covers the complete JAMB, WAEC, and NECO syllabuses.
 */
object TopicExhaustiveSectionsPart2 {

  private fun block(
    heading: String,
    explanation: String,
    keyFormula: String?,
    examTip: String,
    mechanism: String,
    intel: String,
    recap: String,
    drillPrompt: String,
    drillOptions: List<String>,
    drillCorrect: Int,
    drillHint: String,
    drillExplanation: String,
  ) = ConceptBlock(
    heading = heading,
    explanation = explanation,
    keyFormula = keyFormula,
    examTip = examTip,
    mechanismWhyHow = mechanism,
    examIntelligence = intel,
    recap = recap,
    microDrills =
      listOf(
        MicroDrill(
          prompt = drillPrompt,
          options = drillOptions,
          correctIndex = drillCorrect,
          hint = drillHint,
          explanation = drillExplanation,
        )
      ),
  )

  val sections: Map<String, List<ConceptBlock>> =
    mapOf(
      // --- REMAINING PHYSICS (9) ---
      "phys_01_units" to listOf(
        block(
          "Experimental Errors, Random vs Systematic Uncertainty & Significant Figures",
          "Every laboratory reading carries measurement uncertainty. Random errors scatter readings irregularly around the mean and shrink when repeated trials are averaged; systematic errors (such as micrometer zero error or parallax) bias every value in one direction and require instrument recalibration. Final calculated outputs follow the fewest significant figures among multiplied inputs.",
          "\\text{Precision} \\neq \\text{Accuracy}   |   \\text{Vernier Least Count} = 1\\text{ MSD} - 1\\text{ VSD} = 0.01\\text{ cm}",
          "When reading meniscus levels in burettes or measuring cylinders, read the bottom tangent of water (concave) and top crown of mercury (convex) at eye level to eliminate parallax.",
          "Averaging five repeated oscillation trials shrinks random timing reaction scatter by factor 1/√n while leaving any fixed stopwatch zero offset intact.",
          "WAEC Paper 3 Alternative-to-Practical explicitly checks consistent decimal-place tabulation and significant figures in slope calculations.",
          "Average repeats to curb random scatter; recalibrate zero offset to fix systematic bias.",
          "A vernier caliper displays −0.03 cm when its jaws are closed tight. With a cylinder clamped, it reads 2.45 cm. Find the true diameter.",
          listOf("2.42 cm", "2.45 cm", "2.48 cm", "2.75 cm"),
          2,
          "True = Observed − (Signed Zero Error).",
          "2.45 − (−0.03) = 2.48 cm.",
        )
      ),
      "phys_02_vectors" to listOf(
        block(
          "Relative Velocity, Lami's Theorem & Three-Force Equilibrium",
          "When three coplanar concurrent forces hold a knot stationary, they close end-to-end into a closed force triangle obeying Lami's Theorem: each force divided by the sine of the angle opposite it remains equal. Relative velocity v_{AB} = v_A − v_B shifts reference frames by subtracting observer velocity vector B geometrically.",
          "\\frac{F_1}{\\sin\\alpha} = \\frac{F_2}{\\sin\\beta} = \\frac{F_3}{\\sin\\gamma}   |   \\vec{v}_{AB} = \\vec{v}_A - \\vec{v}_B",
          "For raindrops falling vertically at v_r hitting a cyclist moving horizontally at v_c, tilt the umbrella forward at tan θ = v_c / v_r into the apparent rain slant.",
          "Reversing an observer vector (-v_B) converts subtraction cleanly into vector parallelogram addition.",
          "JAMB combines relative velocity of overtaking trains moving in the same direction (subtract speeds) vs opposite directions (add speeds).",
          "Use closed triangles (Lami's Theorem) for 3-force static knots and v_A − v_B for relative motion.",
          "Car A travels North at 80 km/h while Car B travels South at 60 km/h along the same road. What is Car A's speed relative to Car B?",
          listOf("20 km/h", "70 km/h", "100 km/h", "140 km/h"),
          3,
          "Opposite directions add magnitudes: v_A − (−v_B).",
          "80 − (−60) = 140 km/h.",
        )
      ),
      "phys_03_kinematics" to listOf(
        block(
          "Free Fall Graphs, Terminal Velocity & Non-Uniform Fluid Drag",
          "In vacuum near Earth, objects drop with constant acceleration g ≈ 9.8 or 10 m/s² independent of mass. Inside air or viscous oil, fluid drag F_d grows rapidly with speed until upward drag plus fluid upthrust equals downward weight—net force vanishes and the sphere descends steadily at constant Terminal Velocity.",
          "\\text{At Terminal Velocity}: W = U + F_{\\text{drag}} \\implies a = 0",
          "Check the velocity-time graph of a skydiver or ball bearing dropping in glycerine: initial slope equals g, curves gently toward a flat horizontal plateau at terminal speed.",
          "Because net accelerating force (W − U − F_d) shrinks continuously as drag builds, acceleration drops asymptotically toward zero rather than stopping instantly.",
          "JAMB regularly contrasts vacuum fall (linear v-t line) against viscous liquid drop (concave-down curve leveling horizontally).",
          "Terminal velocity occurs when upward upthrust plus drag balance downward weight cleanly.",
          "A ball bearing falling through thick engine oil reaches constant terminal velocity. What is its net downward force at that instant?",
          listOf("mg downward", "Zero", "Equal to upthrust minus weight", "Twice its weight"),
          1,
          "Constant velocity implies zero acceleration (F_net = ma).",
          "At terminal velocity, acceleration a = 0 so resultant net force equals zero.",
        )
      ),
      "phys_05_work_machines" to listOf(
        block(
          "Screw Jack, Wheel-and-Axle & Power Efficiency Audits",
          "Rotating machines convert circular effort into heavy axial lift. For a screw jack of pitch p turned by a handle of length r, one full revolution moves the effort through circumference 2πr while lifting the load distance p, giving Velocity Ratio VR = 2πr / p. In a Wheel-and-Axle of radii R and r, VR = R / r, and gear trains obey VR = Teeth on Driven / Teeth on Driver.",
          "\\text{VR}_{\\text{screw}} = \\frac{2\\pi r}{p}   |   \\text{VR}_{\\text{gear}} = \\frac{N_{\\text{driven}}}{N_{\\text{driver}}}",
          "Friction in screw jacks is intentionally high (efficiency typically under 50%) so the raised car load stays locked without sliding backward when the handle is released.",
          "Energy conservation constrains output work L·d_L ≤ input effort work E·d_E strictly, capping real efficiency below 100%.",
          "WAEC Paper 1 pairs hydraulic press piston ratios A₂/A₁ with inclined plane VR = 1 / sin θ calculations.",
          "Screw VR = 2πr / pitch; gear VR = driven teeth / driver teeth; high screw friction prevents back-slip.",
          "A screw jack of pitch 0.4 cm is turned by a 28 cm handle (π ≈ 22/7). Calculate its Velocity Ratio.",
          listOf("70", "220", "440", "880"),
          2,
          "VR = 2πr / p = 2 × (22/7) × 28 / 0.4.",
          "Circumference = 2 × (22/7) × 28 = 176 cm; 176 / 0.4 = 440.",
        )
      ),
      "phys_09_calorimetry_heat_transfer" to listOf(
        block(
          "Newton's Cooling Law, Blackbody Emission & Vacuum Flask Insulation",
          "Warm bodies lose heat to surroundings via conduction (vibrational lattice contact), convection (buoyant density currents in fluids), and thermal radiation (infrared electromagnetic waves crossing vacuum at speed c). Matt black surfaces both emit and absorb infrared fastest, whereas polished silvered surfaces reflect radiation cleanly inside vacuum flasks.",
          "P_{\\text{rad}} = \\epsilon \\sigma A T^4   |   \\text{Heat Conduction } \\frac{Q}{t} = k A \\frac{\\Delta T}{L}",
          "Double glass walls with an evacuated gap stop conduction and convection simultaneously, while interior silvering curbs radiation.",
          "Cool air sinking off warm sea breezes at night (land breeze) demonstrates convection density circulation in coastal meteorology.",
          "JAMB tests explaining each component of the Dewar thermos flask (cork stopper stops convection/evaporation, vacuum stops conduction/convection, silver walls stop radiation).",
          "Silvered surfaces suppress radiation; vacuum stops conduction and convection.",
          "Why are the inner glass surfaces of a thermos vacuum flask silvered?",
          listOf("To increase thermal conduction through glass", "To reflect infrared radiant heat back inward or outward", "To accelerate water convection"),
          1,
          "Bright shiny surfaces are poor emitters and poor absorbers of thermal radiation.",
          "Silvered mirrors reflect infrared waves, cutting radiative heat exchange across the vacuum.",
        )
      ),
      "phys_10_waves_sound" to listOf(
        block(
          "Progressive Wave Equation, Polarization & Doppler Effect",
          "A travelling harmonic wave is described by y = A sin(ωt − kx) where ω = 2πf and wave number k = 2π/λ. Only transverse waves (light, electromagnetic) can be polarized into a single vibration plane—proving longitudinal sound waves cannot be polarized. When source and listener move relative to each other, observed pitch shifts via the Doppler Effect.",
          "y = A \\sin\\!\\left(2\\pi f t - \\frac{2\\pi x}{\\lambda}\\right)   |   v = \\frac{\\omega}{k} = f\\lambda",
          "To extract wavelength λ rapidly from a wave equation y = 5 sin(40πt − 0.2πx), equate k = 2π/λ = 0.2π → λ = 10 m.",
          "Polaroid filters block oscillations perpendicular to their transmission axis, extinguishing transverse light when two sheets are crossed at 90°.",
          "JAMB repeatedly asks which single wave property separates transverse from longitudinal waves cleanly (Polarization).",
          "Polarization proves transverse vibration; read f and λ directly from 2π(ft − x/λ).",
          "Given progressive wave y = 0.4 sin(100πt − 0.5πx) in SI units, find its wavelength λ.",
          listOf("0.5 m", "2.0 m", "4.0 m", "8.0 m"),
          2,
          "Compare coefficient of x with 2π/λ.",
          "2π/λ = 0.5π gives λ = 2 / 0.5 = 4.0 m.",
        )
      ),
      "phys_12_electrostatics_capacitors" to listOf(
        block(
          "Coulomb's Inverse-Square Law, Electric Potential & Dielectric Capacitors",
          "Point charges interact via Coulomb's Law F = k q₁q₂ / r², creating electric field strength E = F/q = V/d and scalar electric potential V = kQ/r. Parallel-plate capacitance C = ε₀ε_r A / d rises directly when plate area A widens, separation d narrows, or a dielectric insulator (relative permittivity ε_r > 1) fills the gap.",
          "F = \\frac{1}{4\\pi\\varepsilon_0}\\frac{q_1 q_2}{r^2}   |   C = \\frac{\\varepsilon_0 \\varepsilon_r A}{d}   |   U = \\frac{1}{2}CV^2",
          "Electric Field E is a vector (follow force signs), whereas Electric Potential V is a scalar summed algebraically with ± charge signs.",
          "Inserting a dielectric polarizes dipoles opposing the applied field, lowering potential V across isolated fixed charge Q and boosting capacitance C = Q/V.",
          "JAMB tests comparing field-free equipotential interior of hollow charged conductors against sharp lightning-rod charge concentration.",
          "E = V/d is vector force per charge; scalar potential adds ± terms; dielectrics boost capacitance ε_r×.",
          "If plate separation d of a parallel-plate air capacitor is halved while plate area A doubles, how does capacitance C change?",
          listOf("Halves", "Doubles", "Quadruples (4×)", "Stays constant"),
          2,
          "Use C ∝ A / d.",
          "Doubling A (×2) and halving d (÷ 0.5 = ×2) multiplies C by 2 × 2 = 4×.",
        )
      ),
      "phys_14_em_ac" to listOf(
        block(
          "RLC Series Resonance, Power Factor & Alternating Current Phasors",
          "In a series AC circuit containing resistance R, inductive reactance X_L = 2πfL, and capacitive reactance X_C = 1/(2πfC), net impedance Z = √(R² + (X_L − X_C)²). At resonant frequency f₀ = 1/(2π√LC), X_L cancels X_C so impedance reaches its minimum Z = R, current peaks, and real power P = I_rms V_rms cos φ uses power factor cos φ = R/Z.",
          "Z = \\sqrt{R^2 + (X_L - X_C)^2}   |   f_0 = \\frac{1}{2\\pi\\sqrt{LC}}   |   \\cos\\phi = \\frac{R}{Z}",
          "Inductors and capacitors store and return reactive energy cleanly without burning average heat; only pure resistance R dissipates real electrical power I²R.",
          "At resonance X_L = X_C means inductive voltage (+90°) and capacitive voltage (−90°) stay 180° out of phase and cancel neatly.",
          "WAEC asks for RMS current from peak amplitude I_rms = I₀/√2 and RLC impedance via right-triangle phasors.",
          "At RLC resonance X_L = X_C, Z = R minimum, current peaks, and power factor equals 1.",
          "An AC coil has R = 3 Ω and inductive reactance X_L = 4 Ω at 50 Hz. Calculate total circuit impedance Z.",
          listOf("1 Ω", "5 Ω", "7 Ω", "12 Ω"),
          1,
          "Combine orthogonal R and X_L via Pythagoras.",
          "Z = √(3² + 4²) = √25 = 5 Ω.",
        )
      ),
      "phys_16_nuclear" to listOf(
        block(
          "Alpha, Beta & Gamma Penetration, Detectors & Nuclear Energy Balance",
          "Unstable nuclei emit α (⁴₂He nuclei: +2e, strongly ionizing, stopped by paper), β⁻ (fast ⁰₋₁e electrons from neutron → proton conversion, stopped by few mm aluminium), or γ rays (high-energy photons, zero rest mass, attenuated only by thick lead/concrete). Geiger-Müller tubes count ionizing pulses while cloud chambers photograph particle tracks.",
          "{}^A_Z X \\xrightarrow{\\alpha} {}^{A-4}_{Z-2}Y + {}^4_2\\text{He}   |   {}^A_Z X \\xrightarrow{\\beta^-} {}^A_{Z+1}Y + {}^0_{-1}e",
          "In an electric or magnetic field, heavy α particles bend gently toward the negative plate while light β⁻ electrons deflect sharply toward the positive plate; neutral γ rays go straight.",
          "Gamma emission relieves excited nuclear energy states without altering nucleon mass number A or atomic proton count Z.",
          "WAEC pairs balanced multi-step decay chains (e.g., 2 α plus 1 β⁻ shifts) with peaceful tracer uses (Iodine-131 thyroid, Carbon-14 fossil dating).",
          "α drops A by 4, Z by 2; β⁻ lifts Z by 1; γ leaves A and Z intact; electric fields separate all three.",
          "Thorium-232 (Z = 90) emits one α particle followed by one β⁻ particle. Find final mass number A and atomic number Z.",
          listOf("A = 228, Z = 88", "A = 228, Z = 89", "A = 230, Z = 89", "A = 232, Z = 91"),
          1,
          "α subtracts (4, 2); β⁻ adds (0, +1).",
          "232 − 4 = 228; Z goes 90 − 2 + 1 = 89.",
        )
      ),

      // --- REMAINING MATHEMATICS (10) ---
      "math_03_sets_venn_functions" to listOf(
        block(
          "Surjective/Injective Mappings, Inverse Functions & 3-Set Identities",
          "A relation is a Function only if every domain input x maps to one unique output y. One-to-one (injective) functions pass the horizontal line test and possess well-defined inverses f⁻¹(x). For three sets A, B, C, inclusion-exclusion ensures each overlap n(A∩B∩C) is not over-counted when adding pairwise intersections.",
          "n(A\\cup B\\cup C) = n(A)+n(B)+n(C) - n(A\\cap B) - n(B\\cap C) - n(A\\cap C) + n(A\\cap B\\cap C)",
          "Always peel 3-circle Venn diagrams from the innermost triple center 'x' outward before writing single-region equations.",
          "Exchanging x and y in y = (ax + b)/(cx + d) and solving for y generates inverse f⁻¹(x), while excluding denominator zeros from the domain.",
          "JAMB tests finding excluded domain values (setting denominator = 0) and evaluating composite fg(2) inside-out.",
          "Verify uniqueness of image for functions, peel 3-circle Venn from center out, and exclude zero denominators.",
          "Given f(x) = 2x + 3 and g(x) = x², evaluate f(g(3)).",
          listOf("18", "21", "81", "84"),
          1,
          "Evaluate inner g(3) first, then feed into f.",
          "g(3) = 9, then f(9) = 2(9) + 3 = 21.",
        )
      ),
      "math_05_quadratics_polynomials" to listOf(
        block(
          "Completing the Square, Cubic Synthetic Division & Symmetric Identities",
          "Completing the square rewrites ax² + bx + c = 0 into vertex form a(x + b/2a)² + (c − b²/4a), revealing the exact turning point (−b/2a, c − b²/4a). For higher polynomials P(x), Remainder Theorem guarantees P(x) ÷ (x − k) leaves remainder P(k), and symmetric identities reduce α³ + β³ = (α + β)³ − 3αβ(α + β).",
          "\\alpha^2 + \\beta^2 = (\\alpha+\\beta)^2 - 2\\alpha\\beta   |   \\alpha^3 + \\beta^3 = (\\alpha+\\beta)^3 - 3\\alpha\\beta(\\alpha+\\beta)",
          "Constructing a new equation with roots 2α and 2β follows x² − (Sum of new roots)x + (Product of new roots) = 0 cleanly.",
          "Factoring out leading coefficient a inside completing-the-square prevents misplacing the vertical minimum or maximum coordinate.",
          "WAEC Paper 2 tests simultaneous remainder equations P(1) = 4 and P(−2) = −5 to uncover missing coefficients p and q.",
          "Use Vieta α+β = −b/a and αβ = c/a for symmetric powers; use P(k) directly for remainders.",
          "If α and β are roots of x² − 5x + 3 = 0, evaluate α² + β².",
          listOf("19", "25", "28", "31"),
          0,
          "Compute (α + β)² − 2αβ.",
          "α + β = 5, αβ = 3 → 5² − 2(3) = 25 − 6 = 19.",
        )
      ),
      "math_06_sequences_binary" to listOf(
        block(
          "Arithmetic & Geometric Means, Sum Ratios & Binary Operation Properties",
          "Between two numbers p and q, the Arithmetic Mean is (p + q)/2 while the Geometric Mean is √(pq). A binary operation * is commutative if a * b = b * a, associative if (a * b) * c = a * (b * c), and admits identity e when a * e = a = e * a across all elements.",
          "\\text{AM} = \\frac{p+q}{2},\\quad \\text{GM} = \\sqrt{pq}   |   S_\\infty = \\frac{a}{1-r} \\;(|r|<1)",
          "When checking a binary Cayley table for identity e, look for the row and column that mirror the header sequence identically.",
          "Taking differences of consecutive partial sums Sₙ − Sₙ₋₁ recovers any nth term Tₙ immediately even for non-standard sequences.",
          "JAMB combines identity element and inverse finding under non-standard rules such as a * b = a + b + ab.",
          "Solve a * e = a to locate identity e, then solve a * a⁻¹ = e to find inverse a⁻¹.",
          "Under binary operation a * b = a + b + 3ab on real numbers, find 2 * 4.",
          listOf("14", "24", "30", "32"),
          2,
          "Substitute a = 2 and b = 4 directly.",
          "2 + 4 + 3(2)(4) = 6 + 24 = 30.",
        )
      ),
      "math_07_matrices_determinants" to listOf(
        block(
          "Solving Linear Systems via Matrix Inverses & Cramer's Rule",
          "A linear system AX = B with non-singular 2×2 coefficient matrix A has unique solution X = A⁻¹B, or equivalently by Cramer's Rule replacing column j with vector B: x = Δₓ / Δ and y = Δᵧ / Δ. When determinant Δ = 0, the two lines stay parallel or coincident, yielding zero unique intersection.",
          "\\begin{pmatrix} a & b \\\\ c & d \\end{pmatrix}^{-1} = \\frac{1}{ad-bc}\\begin{pmatrix} d & -b \\\\ -c & a \\end{pmatrix}",
          "Check product dimensions carefully: (2×3) times (3×1) is valid and yields a (2×1) vector, whereas (3×1)(2×3) is undefined.",
          "Adjugate negation cancels off-diagonal components during A·A⁻¹ = I multiplication so unit identity diagonals remain.",
          "JAMB tests evaluating 3×3 determinants using first-row cofactor minors with (+, −, +) signs.",
          "A⁻¹ swaps main diagonal, negates off-diagonals, and divides by (ad − bc).",
          "Find the determinant of matrix [[5, 3], [2, 4]].",
          listOf("14", "17", "20", "26"),
          0,
          "det = (5×4) − (3×2).",
          "20 − 6 = 14.",
        )
      ),
      "math_08_polygons_parallels" to listOf(
        block(
          "Triangle Congruence, Similarity Area-Volume Scaling & Parallel Transversals",
          "Two triangles are congruent (SSS, SAS, ASA, RHS) with equal corresponding sides and angles, whereas similar triangles (AAA or proportional sides) share shape with linear ratio k. Scaling linear dimensions by k scales Areas by k² and Volumes by k³ cleanly.",
          "\\text{Exterior Angle} = \\frac{360^\\circ}{n}   |   \\frac{\\text{Area}_1}{\\text{Area}_2} = \\left(\\frac{L_1}{L_2}\\right)^2   |   \\frac{V_1}{V_2} = \\left(\\frac{L_1}{L_2}\\right)^3",
          "Parallel transversal Z-angles are Alternate Interior (equal), F-angles are Corresponding (equal), and C-angles are Co-interior (sum 180°).",
          "Area depends on product of two orthogonal length factors, automatically squaring every linear scale factor k.",
          "WAEC combines mid-segment parallel proportions inside triangles with ratio-of-areas calculations.",
          "Linear scale k → Area scales k² → Volume scales k³; regular polygon exterior = 360°/n.",
          "Two similar cones have radii in ratio 2 : 5. Find the ratio of their volumes.",
          listOf("2 : 5", "4 : 25", "8 : 125", "16 : 625"),
          2,
          "Cube the linear scale ratio.",
          "2³ : 5³ = 8 : 125.",
        )
      ),
      "math_09_circle_theorems_loci" to listOf(
        block(
          "Alternate Segment Theorem, Intersecting Chords & Fundamental Loci",
          "The angle between a tangent and a chord drawn from the point of contact equals the angle subtended by that chord in the alternate segment. When two chords AB and CD cross inside or externally via secants at P, PA·PB = PC·PD (or PT² for tangent PT). Standard loci include points equidistant from two fixed points (perpendicular bisector) or two crossing lines (angle bisectors).",
          "\\text{Tangent-Chord } = \\text{Alternate Segment Angle}   |   PA\\cdot PB = PT^2",
          "Two tangents drawn from an external point P to the same circle have strictly equal lengths PT₁ = PT₂ and form a kite with two 90° radii.",
          "Equal triangles sharing radius-tangent right angles prove symmetric external tangent lengths immediately.",
          "WAEC Paper 2 combines Alternate Segment angles with Cyclic Quadrilateral opposite sums inside one diagram.",
          "Tangent ⟂ radius = 90°; opposite cyclic angles sum 180°; locus equidistant from A, B is perpendicular bisector.",
          "Chord AB and chord CD intersect inside a circle at X. If AX = 6 cm, XB = 4 cm, and CX = 3 cm, find XD.",
          listOf("4.5 cm", "6.0 cm", "8.0 cm", "12.0 cm"),
          2,
          "Intersecting chords satisfy AX · XB = CX · XD.",
          "6 × 4 = 3 × XD → XD = 24 / 3 = 8.0 cm.",
        )
      ),
      "math_11_trig_bearings" to listOf(
        block(
          "Sine & Cosine Rules, Elevation/Depression & Exact Special-Angle Surds",
          "In non-right triangles, use Sine Rule a/sin A = b/sin B = c/sin C when given two angles and one side (or two sides + opposite angle), and Cosine Rule a² = b² + c² − 2bc cos A when given SAS (two sides + included angle) or all three sides SSS. Special angles 30°, 45°, 60° allow exact radical evaluation without calculators.",
          "\\cos 30^\\circ = \\sin 60^\\circ = \\frac{\\sqrt{3}}{2},\\; \\tan 60^\\circ = \\sqrt{3},\\; \\sin 45^\\circ = \\frac{\\sqrt{2}}{2}",
          "Angle of Elevation (looking UP from horizontal) between A and top B equals the Angle of Depression (looking DOWN from B to A) by alternate interior angles.",
          "Decomposing oblique triangles along vertical height lines derives both Cosine Rule (via Pythagoras) and Area = ½ab sin C cleanly.",
          "JAMB tests evaluating exact surd expressions like (sin 60° + cos 30°) / tan 45° without decimal rounding.",
          "SAS/SSS → Cosine Rule; SAA/SSA → Sine Rule; Depression angle = Elevation angle by alternate Z-angles.",
          "Evaluate exact value of sin 30° · cos 60° + sin² 45°.",
          listOf("0.25", "0.50", "0.75", "1.00"),
          2,
          "sin 30° = 1/2, cos 60° = 1/2, sin 45° = 1/√2.",
          "(1/2)(1/2) + (1/√2)² = 1/4 + 1/2 = 3/4 = 0.75.",
        )
      ),
      "math_12_coordinate_geometry" to listOf(
        block(
          "Dividing Line Segments Internally & Circle Equations in Coordinate Plane",
          "A point dividing segment AB in ratio m : n has coordinates ((mx₂ + nx₁)/(m+n), (my₂ + ny₁)/(m+n)). A circle with centre (h, k) and radius r satisfies (x − h)² + (y − k)² = r², or expanded general form x² + y² + 2gx + 2fy + c = 0 where centre is (−g, −f) and radius r = √(g² + f² − c).",
          "x^2 + y^2 + 2gx + 2fy + c = 0 \\implies \\text{Centre } (-g, -f),\\; r = \\sqrt{g^2+f^2-c}",
          "Divide coefficients of x and y by −2 directly to read circle centre (−g, −f) whenever equation starts with x² + y² (unit coefficients).",
          "Completing the square separately on x-terms and y-terms restores standard Pythagorean distance from centre to circle rim.",
          "JAMB tests finding circle centre & radius from general x² + y² − 6x + 8y − 11 = 0 cleanly.",
          "Centre = (−half x-coeff, −half y-coeff); check x² and y² coefficients equal 1 first.",
          "Find the centre of circle x² + y² − 6x + 8y − 11 = 0.",
          listOf("(−3, 4)", "(3, −4)", "(6, −8)", "(−6, 8)"),
          1,
          "Halve and negate (−6, +8).",
          "(x − 3)² + (y + 4)² = 36 → Centre (3, −4), radius 6.",
        )
      ),
      "math_14_perm_comb_prob" to listOf(
        block(
          "Conditional Probability Trees, Repeated Trials & Circular Arrangements",
          "When items are selected WITHOUT replacement, update both numerator and denominator along every subsequent branch of a probability tree. For arranging n distinct guests around a circular table where rotation looks identical, fix one seat to leave (n − 1)! distinct arrangements.",
          "P(\\text{at least 1}) = 1 - P(\\text{none})   |   \\text{Circular Permutations} = (n-1)!",
          "For 'identical letters' like MISSISSIPPI or BANANA, divide n! by factorials of every repeated letter count: BANANA = 6! / (3! 2!).",
          "Subtraction complement 1 − P(none) eliminates summing 5–6 multi-event combinations simultaneously.",
          "WAEC Paper 2 combines two-bag/three-ball without-replacement tree probabilities cleanly.",
          "Check without-replacement denominator drop; use 1 − P(none); circular seating uses (n − 1)!.",
          "In how many distinct ways can 5 prefects be seated around a circular conference table?",
          listOf("24", "60", "120", "720"),
          0,
          "Circular seating fixes one seat: (n − 1)!.",
          "(5 − 1)! = 4! = 24 ways.",
        )
      ),
      "math_15_statistics" to listOf(
        block(
          "Histogram Mode Estimation, Quartiles & Interquartile Range",
          "For grouped data, the Semi-Interquartile Range (Quartile Deviation) is (Q₃ − Q₁)/2 and removes extreme tail outliers. On a continuous frequency histogram of equal class widths, drawing diagonals from top corners of the tallest modal bar across to adjacent bars' top edges locates the exact grouped Mode on the horizontal axis.",
          "\\text{Semi-IQR} = \\frac{Q_3 - Q_1}{2}   |   \\text{Percentile Rank } k \\text{ at } \\frac{k}{100} N \\text{ on Ogive}",
          "Read Q₁ at N/4, Median Q₂ at N/2, and Q₃ at 3N/4 along the cumulative frequency vertical axis before dropping down to the Upper Class Boundary horizontal scale.",
          "Cumulative frequency ogives track monotonically non-decreasing totals bounded below each upper class boundary.",
          "WAEC Paper 2 grades cumulative frequency curve plotting precision within ±0.5 mark tolerance around quartiles.",
          "Plot cumulative frequencies strictly against Upper Class Boundaries; Semi-IQR = (Q₃ − Q₁)/2.",
          "In a cumulative distribution of N = 80 candidates, at which cumulative frequency value do you read the Upper Quartile Q₃?",
          listOf("20", "40", "60", "75"),
          2,
          "Upper quartile corresponds to 75% (3/4) of N.",
          "(3/4) × 80 = 60.",
        )
      ),

      // --- REMAINING CHEMISTRY (11) ---
      "chem_01_separation_kinetic" to listOf(
        block(
          "Paper Chromatography Retention Factor (R_f) & Brownian Gas Diffusion",
          "Paper chromatography separates dissolved ink pigments by differential partition between stationary paper moisture and moving mobile solvent: R_f = (Distance moved by dye spot) / (Distance moved by solvent front), strictly ≤ 1.0. Graham's kinetic diffusion also explains why lighter NH₃ gas travels farther down a glass tube to form a white NH₄Cl smoke ring closer to heavy HCl.",
          "R_f = \\frac{\\text{Solute Spot Travel}}{\\text{Solvent Front Travel}} \\le 1.0",
          "Always draw the chromatography starting baseline in graphite pencil—pen ink dissolves in the solvent and smears all colour bands.",
          "Keep initial baseline strictly ABOVE solvent dish level so sample spots migrate upward by capillary wicking instead of washing straight into the beaker.",
          "WAEC Paper 1/3 tests identifying pure single-spot chromatograms vs multi-spot mixtures and R_f fraction computation.",
          "Pencil baseline above solvent level; pure compound shows 1 crisp spot and constant R_f.",
          "A green leaf pigment travels 4.2 cm while the ethanol solvent front advances 6.0 cm. Calculate R_f.",
          listOf("0.42", "0.70", "1.43", "1.80"),
          1,
          "Divide spot travel by solvent front travel.",
          "4.2 / 6.0 = 0.70.",
        )
      ),
      "chem_02_atomic_orbitals" to listOf(
        block(
          "Mass Spectrometry Isotopes, Quantum Numbers & Transition Ions",
          "Mass spectrometry ionizes, accelerates, and deflects vapour atoms by mass-to-charge ratio (m/z) to measure relative isotopic abundances. Quantum numbers specify every electron's shell (n), subshell shape (l: s, p, d, f), orbital orientation (m_l), and spin (m_s = ±½). When d-block metals form cations, outer 4s electrons ALWAYS exit before inner 3d electrons.",
          "\\text{RAM} = \\sum (\\text{Isotope Mass}_i \\times \\text{Fractional Abundance}_i)",
          "Because 4s sits slightly higher in energy once 3d fills, Iron (Z = 26: [Ar] 3d⁶ 4s²) loses two 4s electrons first to give Fe²⁺ ([Ar] 3d⁶), then one 3d to give Fe³⁺ ([Ar] 3d⁵).",
          "Half-filled 3d⁵ stability explains why Fe³⁺ compounds stay exceptionally stable relative to Fe²⁺.",
          "JAMB tests Pauli Exclusion Principle (max 2 electrons of opposite spin per orbital) and isotopes having identical chemical reactions because valence electron counts match.",
          "Isotopes share chemical reactions; transition cations lose 4s electrons first.",
          "Naturally occurring Boron has 20% ¹⁰B and 80% ¹¹B. Calculate its Relative Atomic Mass.",
          listOf("10.2", "10.5", "10.8", "10.9"),
          2,
          "(10×0.20) + (11×0.80).",
          "2.0 + 8.8 = 10.8.",
        )
      ),
      "chem_04_stoichiometry_moles" to listOf(
        block(
          "Empirical vs Molecular Formula & Water of Crystallization",
          "Divide each element's percentage or gram mass by its atomic mass Ar, then divide all mole counts by the smallest quotient to obtain the simplest whole-number Empirical Formula. Multiplying Empirical Formula subscripts by n = (Molar Mass / Empirical Mass) yields the Molecular Formula. Hydrated salts (e.g., CuSO₄·5H₂O) lose fixed water moles upon heating to constant dry mass.",
          "n = \\frac{\\text{Relative Molecular Mass}}{\\text{Empirical Formula Mass}}",
          "When finding formula of hydrated Na₂CO₃·xH₂O from mass loss on heating, compute moles of anhydrous Na₂CO₃ remaining and moles of H₂O evaporated, then divide to get ratio 1 : x.",
          "Heating 'to constant mass' guarantees zero residual moisture remains trapped in the salt crystal lattice.",
          "WAEC Paper 2 structured problems regularly pair percentage composition combustion analysis with empirical-to-molecular scaling.",
          "Mass ÷ Ar → divide by smallest → scale to integer → multiply by MolarMass/EmpMass.",
          "An organic compound has empirical formula CH₂O (mass 30) and relative molecular mass 180. Identify its molecular formula.",
          listOf("C₂H₄O₂", "C₃H₆O₃", "C₆H₁₂O₆", "C₁₂H₂₂O₁₁"),
          2,
          "Find scaling factor n = 180 / 30.",
          "n = 6 → 6 × (CH₂O) = C₆H₁₂O₆ (Glucose).",
        )
      ),
      "chem_05_gas_laws" to listOf(
        block(
          "Dalton's Partial Pressures, Gay-Lussac Volume Ratios & Vapour Density",
          "Dalton's Law states total pressure of non-reacting gases equals the sum of partial pressures: P_i = X_i P_total where X_i is mole fraction. Gay-Lussac's Law of Combining Volumes shows reacting gases stand in small whole-number volume ratios matching equation stoichiometry. Vapour Density relates cleanly to Relative Molecular Mass via RMM = 2 × Vapour Density.",
          "\\text{RMM} = 2 \\times \\text{Vapour Density}   |   P_A = \\frac{n_A}{n_{\\text{total}}} P_{\\text{total}}",
          "Remember when collecting a gas 'over water', subtract Saturated Vapour Pressure of water at that temperature before applying gas laws to the dry gas pressure!",
          "Because 1 mole of any gas occupies 22.4 dm³ at STP while 1 mole H₂ = 2 g, molar mass strictly equals 2 × density ratio vs H₂.",
          "JAMB calculates residual gas volume after sparking 2CO + O₂ → 2CO₂ and passing through KOH (absorbs CO₂).",
          "RMM = 2 × Vapour Density; spark gas stoichiometry reads directly in volumes; subtract water SVP over water.",
          "Spark 30 cm³ of CO with 20 cm³ of O₂ (2CO + O₂ → 2CO₂). What total gas volume remains at original T and P?",
          listOf("15 cm³", "30 cm³", "35 cm³", "50 cm³"),
          2,
          "30 cm³ CO uses 15 cm³ O₂, leaving 5 cm³ unused O₂ + 30 cm³ CO₂ produced.",
          "Total remaining = 30 cm³ CO₂ + 5 cm³ excess O₂ = 35 cm³.",
        )
      ),
      "chem_07_thermochemistry" to listOf(
        block(
          "Gibbs Free Energy Spontaneity, Entropy & Born-Haber Energy Terms",
          "Entropy (S) measures randomness/disorder (Gas > Liquid > Solid, ΔS > 0 when solid dissolves or moles of gas increase). Reaction feasibility obeys Gibbs Free Energy ΔG = ΔH − TΔS: spontaneous forward processes require ΔG < 0. Standard Enthalpy of Neutralization between strong monoprotic acids and strong alkalis stays constant around −57.3 kJ/mol because net chemistry is strictly H⁺ + OH⁻ → H₂O.",
          "\\Delta G = \\Delta H - T\\Delta S < 0 \\;(\\text{Spontaneous})   |   \\Delta H_{\\text{neut}} \\approx -57.3\\text{ kJ/mol}",
          "Weak acids (CH₃COOH) yield slightly less negative ΔH_neut (e.g., −55.2 kJ/mol) because part of the energy is consumed ionizing weak covalent O−H bonds.",
          "Endothermic reactions (+ΔH) become spontaneous at high temperature T whenever positive entropy change +ΔS makes TΔS > ΔH.",
          "JAMB checks unit mismatch traps where ΔH is in kJ/mol while ΔS is given in J/(mol·K)—always convert ΔS ÷ 1000 first!",
          "ΔG < 0 determines spontaneity; convert ΔS from J to kJ before computing ΔH − TΔS.",
          "When solid NH₄NO₃ dissolves endothermically (ΔH > 0) spontaneously at 25°C, what must be true about entropy change ΔS?",
          listOf("ΔS < 0 (disorder decreases)", "ΔS > 0 and TΔS > ΔH", "ΔG > 0 at equilibrium", "ΔS = 0"),
          1,
          "For ΔG = ΔH − TΔS < 0 with ΔH > 0, TΔS must overcome ΔH.",
          "Dissolving crystalline solid into free aqueous ions raises disorder (ΔS > 0) enough that TΔS > ΔH.",
        )
      ),
      "chem_08_kinetics_equilibrium" to listOf(
        block(
          "Collision Theory, Maxwell-Boltzmann Curves & Equilibrium Law K_c",
          "Reactions proceed only when colliding particles exceed Activation Energy Eₐ with proper steric orientation. Raising temperature shifts the Maxwell-Boltzmann energy distribution rightward, multiplying particles above Eₐ exponentially; catalysts cut Eₐ horizontally. For reversible aA + bB ⇌ cC + dD, equilibrium constant K_c = [C]^c[D]^d / ([A]^a[B]^b) depends strictly on Temperature.",
          "K_c = \\frac{[\\text{Products}]^{\\text{coeffs}}}{[\\text{Reactants}]^{\\text{coeffs}}} \\;(\\text{Temperature dependent only})",
          "Adding an inert gas like Argon at constant total VOLUME leaves partial concentrations unchanged and produces zero equilibrium shift.",
          "Changing reactant concentration shifts equilibrium position instantaneously while K_c snaps back to its unchanged constant ratio.",
          "WAEC rates practical curves trace CaCO₃ + HCl CO₂ gas loss/volume vs time under marble chips vs powdered limestone.",
          "Only Temperature changes K_c; catalysts lower Eₐ equally forward & back; inert gas at fixed V causes zero shift.",
          "In Haber N₂ + 3H₂ ⇌ 2NH₃, adding powdered Iron catalyst doubles forward speed. What happens to K_c at fixed temperature?",
          listOf("Doubles", "Halves", "Remains unchanged", "Becomes negative"),
          2,
          "Catalysts never enter equilibrium thermodynamics.",
          "Iron lowers both forward and reverse activation energies equally, leaving K_c strictly constant.",
        )
      ),
      "chem_09_redox_cells" to listOf(
        block(
          "Oxidizing vs Reducing Tests, Disproportionation & Electrochemical Cells",
          "Strong oxidizing agents shift visible colour upon reduction: purple acidified KMnO₄ turns colourless, and orange acidified K₂Cr₂O₇ turns green (Cr⁶⁺ → Cr³⁺). Reducing agents include H₂S (deposits yellow sulfur), SO₂, and Fe²⁺. In disproportionation (e.g., Cl₂ + 2NaOH → NaCl + NaClO + H₂O), the same element simultaneously oxidizes and reduces.",
          "\\text{Standard Salt Bridge Cell}: \\text{Anode (Oxidation)} \\;||\\; \\text{Cathode (Reduction)}",
          "Acidified potassium iodide (KI) turns reddish-brown (free I₂ liberated, blue-black with starch) when exposed to any oxidizing agent.",
          "Salt bridges (KNO₃ or KCl agar) complete the internal ionic circuit and neutralize half-cell charge build-up without mixing solutions directly.",
          "JAMB tests reading half-cell EMF tables to judge which metal reduces another ion spontaneously (more negative E° reduces more positive E°).",
          "Purple MnO₄⁻ → colourless; Orange Cr₂O₇²⁻ → green; more negative E° metal acts as sacrificial anode.",
          "When SO₂ bubbles into orange acidified K₂Cr₂O₇ solution, what colour change occurs?",
          listOf("Orange turns green", "Colourless turns purple", "Yellow turns brick-red", "Blue turns white"),
          0,
          "SO₂ reduces Cr⁶⁺ (+6 orange) down to Cr³⁺ (+3).",
          "Orange dichromate(VI) reduces to green chromium(III) ions.",
        )
      ),
      "chem_10_electrolysis" to listOf(
        block(
          "Industrial Brine Cell, Electroplating & Rusting Sacrificial Protection",
          "Diaphragm/membrane chlor-alkali electrolysis of concentrated brine produces Cl₂ gas at the titanium anode, H₂ gas at the steel cathode, and commercial NaOH(aq) in the chamber. Electroplating connects the object to be coated (e.g., an iron spoon) strictly as the CATHODE inside a salt solution of the plating metal (e.g., AgNO₃) using pure plating metal as the active anode. Iron rusting requires BOTH moisture and O₂ and is halted by painting, galvanizing (Zn sacrificial anode), or cathodic protection.",
          "\\text{At Iron Spoon Cathode}: \\text{Ag}^+(aq) + e^- \\rightarrow \\text{Ag}(s)",
          "Even if zinc coating scratches off galvanized roofing sheets, Zinc (higher in electrochemical series) corrodes preferentially to shield exposed Iron!",
          "Tin plating fails once scratched because Iron sits above Tin—iron rusts faster near broken tin cans while scratched zinc still protects steel.",
          "WAEC Paper 1 tests comparing inert carbon anodes vs active copper anodes during aqueous CuSO₄ electrolysis.",
          "Object to electroplate = Cathode; Zn protects scratched iron sacrificially while Tin accelerates rust if scratched.",
          "To electroplate a brass key with silver using AgNO₃(aq), connect the brass key as:",
          listOf("The Anode", "The Cathode", "The Salt Bridge", "The Inert Electrolyte"),
          1,
          "Positive Ag⁺ cations migrate toward the negative electrode to deposit metal.",
          "Metal deposition occurs by reduction at the negative Cathode.",
        )
      ),
      "chem_11_nonmetals_water" to listOf(
        block(
          "Halogen Displacement Trends, Ozone, Acid Rain & Nitrogen Fertilizers",
          "Down Group VII (F₂ > Cl₂ > Br₂ > I₂), oxidizing power weakens because incoming electrons feel weaker nuclear attraction into larger shells. Hence Chlorine water displaces orange Bromine from KBr and dark brown/violet Iodine from KI. In environmental chemistry, SO₂ and NOₓ dissolve in rain to form acid rain (corroding limestone monuments), whereas CFCs catalyze stratospheric ozone O₃ depletion.",
          "\\text{Cl}_2(g) + 2\\text{Br}^-(aq) \\rightarrow 2\\text{Cl}^-(aq) + \\text{Br}_2(aq)",
          "Use damped red litmus + HCl stopper smoke test cleanly to confirm alkaline NH₃ gas (dense white NH₄Cl fumes).",
          "Hydrogen chloride HCl dissolves greedily in water to exhibit the spectacular fountain experiment due to massive negative flask pressure drop.",
          "JAMB tests comparing downward vs upward gas delivery collection against gas molar mass relative to air (~29 g/mol).",
          "More reactive Cl₂ displaces Br⁻/I⁻; dense heavier gases collect by upward delivery (downward displacement of air).",
          "Why does Chlorine gas turn damp blue litmus paper red and then rapidly bleach it white?",
          listOf("Cl₂ dissolves to acidic HCl and oxidizing HOCl", "Cl₂ is strongly alkaline like ammonia", "Litmus sublimes in cold gas", "Only water evaporates"),
          0,
          "Cl₂ + H₂O ⇌ HCl + HOCl (hypochlorous acid).",
          "HCl turns blue litmus red before HOCl oxidizes the dye permanently to colourless.",
        )
      ),
      "chem_12_metals_extraction" to listOf(
        block(
          "Alkali/Alkaline-Earth Trends, Iron Blast Furnace & Copper Refining",
          "Group I alkali metals (Na, K) react vigorously with cold water to liberate H₂ + alkaline MOH, store safely under paraffin oil, and form thermally stable carbonates (unlike CaCO₃ or CuCO₃ which decompose to metal oxide + CO₂ on heating, and Ag₂CO₃/HgCO₃ which yield free metal). Copper refined electrolytically puts impure blister copper at the Anode and deposits 99.99% pure copper onto pure thin cathode sheets, dropping precious gold/silver anode sludge.",
          "2\\text{NaNO}_3 \\xrightarrow{\\Delta} 2\\text{NaNO}_2 + \\text{O}_2   \\quad|\\quad   2\\text{Pb(NO}_3)_2 \\xrightarrow{\\Delta} 2\\text{PbO} + 4\\text{NO}_2 + \\text{O}_2",
          "Check thermal decomposition products of Group I nitrates (KNO₃/NaNO₃ give nitrite + O₂ ONLY, no brown NO₂ fumes!) vs heavy metal nitrates (brown NO₂ + O₂).",
          "Limestone CaCO₃ calcines inside the blast furnace into basic CaO to trap acidic silica sand (SiO₂) impurities as molten CaSiO₃ slag floating above pig iron.",
          "JAMB tests flame colours: Golden yellow (Na⁺), Lilac (K⁺), Brick-red (Ca²⁺), Blue-green (Cu²⁺).",
          "Group I nitrates yield nitrites + O₂ only; Group I carbonates resist Bunsen heat; impure Cu goes to anode.",
          "Heating which nitrate produces NO brown NO₂ gas—releasing only colourless O₂ and a pale nitrite residue?",
          listOf("Pb(NO₃)₂", "Cu(NO₃)₂", "KNO₃", "Zn(NO₃)₂"),
          2,
          "Reactive Group I alkali nitrates decompose only partially to nitrites.",
          "2KNO₃ → 2KNO₂ + O₂ (no brown NO₂ evolved).",
        )
      ),
      "chem_15_qualitative_nuclear" to listOf(
        block(
          "Anion Confirmatory Tests, Flame Signatures & Nuclear Isotopes",
          "Systematic anion identification begins with dilute HCl: effervescence turning limewater milky flags CO₃²⁻/HCO₃⁻, while pungent reducing SO₂ gas turning acidified K₂Cr₂O₇ orange-to-green flags SO₃²⁻. Acidified AgNO₃ distinguishes Cl⁻ (white AgCl soluble in NH₃), Br⁻ (cream AgBr sparingly soluble), and I⁻ (yellow AgI insoluble). Brown Ring Test (fresh FeSO₄ + conc. H₂SO₄ carefully slanted) confirms NO₃⁻.",
          "\\text{Halides with Ag}^+: \\text{AgCl (White)} \\;|\\; \\text{AgBr (Cream)} \\;|\\; \\text{AgI (Yellow)}",
          "Always acidify BaCl₂ tests with dilute HCl (or HNO₃) so carbonate BaCO₃ cannot masquerade as sulfate BaSO₄.",
          "Nitric acid destroys interfering carbonate/sulfite anions before silver ions precipitate pure insoluble silver halides.",
          "WAEC Paper 3 tests reporting exact flame test colours (Na yellow, K lilac, Ca brick-red, Cu green) alongside Brown Ring nitrate checks.",
          "Acidify before BaCl₂/AgNO₃; white/cream/yellow AgX grades Cl⁻/Br⁻/I⁻; Brown Ring confirms NO₃⁻.",
          "Adding acidified BaCl₂(aq) to an unknown salt yields a heavy white precipitate that remains insoluble in excess dilute HCl. Identify the anion.",
          listOf("CO₃²⁻", "SO₃²⁻", "SO₄²⁻", "NO₃⁻"),
          2,
          "Only Barium Sulfate resists dissolution in excess dilute acid.",
          "White BaSO₄ is insoluble in dilute HCl, confirming sulfate SO₄²⁻.",
        )
      ),
    )
}
