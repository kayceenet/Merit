package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Mathematics Topic 10:
 * Mensuration: Arcs, Sectors, Segments, Folding to Cones, Cylinders, Spheres, Frustums & Earth Geometry
 * (Mathematics Module 03 Closing Lesson).
 * Mapped explicitly to JAMB UTME Sec. 3.3 & WAEC WASSCE 2D/3D Mensuration and Latitude/Longitude.
 */
object MathTopic10Mensuration {

  val lesson: Lesson =
    Lesson(
      id = "math_10_mensuration_3d",
      moduleId = "math_mod_3",
      subjectId = "mathematics",
      title = "Mensuration: Arcs, Sectors, Cones, Spheres & Frustums",
      durationMinutes = 52,
      syllabusTag = "JAMB Sec. 3.3 • WAEC 2D/3D Mensuration & Earth Geometry",
      prerequisites =
        listOf(
          "Pythagoras' theorem and special right triangles (3-4-5, 5-12-13, 7-24-25)",
          "Circle perimeter 2πr, circle area πr², and similar-triangle side ratios from Topic 08",
        ),
      dependencySummary =
        "Closes Module 03 Geometry & Mensuration and connects directly to Trigonometry angles/segments (Topic 11) and Related-Rates / Cylindrical Optimization Calculus (Topic 13).",
      learningOutcomes =
        listOf(
          "Compute arc lengths, sector perimeters (L + 2r), sector areas, and chord segment areas using Sector − Triangle.",
          "Fold 2D circular sectors cleanly into 3D cones (R_sector = l_cone, r_base = (θ/360)R, h = √(l² − r²)) and unfold cones back into net angles.",
          "Distinguish open-top, open-pipe, hollow-shell, and closed-solid Total Surface Areas for prisms, cylinders, and pipes.",
          "Calculate volumes and curved/total surface areas of right cones, pyramids, spheres, and solid vs open hemispheres, and solve volume-recasting problems.",
          "Reconstruct truncated apex cones/pyramids using similar-triangle height ratios to compute exact Frustum volume and open bucket surface area.",
          "Calculate Great Circle (equator/meridian) and Small Circle (parallel of latitude r = R cos α) Earth distances and flight speeds.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Mathematics Sec. 3.3 (2D Lengths & Areas, 3D Solids, Frustums & Earth Latitude/Longitude)",
          waecSection = "WAEC WASSCE General Mathematics Sec. D (Plane & Solid Mensuration, Composite Solids & Spherical Earth Geometry)",
          jambObjectives =
            listOf(
              "Calculate perimeters and areas of sectors, segments, rings, and composite 2D figures.",
              "Determine curved surface area, total surface area, and volume of cylinders, cones, pyramids, spheres, hemispheres, and frustums.",
              "Solve sector-folded-to-cone dimensions, melting/recasting solid counts, and Great/Small Circle latitude distances.",
            ),
          waecObjectives =
            listOf(
              "Compute multi-step Paper 2 composite solid surface areas (open vs closed joins) and capacities in litres/m³ to 3 significant figures.",
              "Prove and apply similar-triangle apex reconstruction on conical and square-based pyramidal frustums.",
              "Draw clear meridian and parallel-of-latitude sketches to determine shortest spherical distances and average aircraft speeds.",
            ),
          overlapSummary =
            "Both JAMB and WAEC test sector/segment mensuration, folding a sector into a cone, vertical vs slant height (l² = r² + h²), open vs closed hemisphere/cylinder TSA, melting conservation, frustums, and Earth latitude r = R cos α.",
          jambSpecificFocus =
            "Rapid π cancellation in melting ratios, sector perimeter L + 2r traps, solid hemisphere 3πr² vs 2πr², and exact 60°/30° Earth latitude scaling.",
          waecSpecificFocus =
            "Paper 2 multi-mark composite silos/frustums (open-top buckets, frustum slant l = √(H² + (R−r)²)) and Earth-geometry travel time calculations to 3 s.f.",
          waecPracticalFocus =
            "Three-Guardrail Mensuration Check: (1) Halve any given DIAMETER into radius r immediately; (2) Keep VERTICAL height h strictly for Volume and SLANT height l strictly for Cone/Pyramid Curved Area; (3) Count ONLY exposed outside faces for Total Surface Area.",
          sourceReferences =
            listOf(
              "JAMB UTME Mathematics Syllabus (Section 3.3: Mensuration)",
              "WAEC WASSCE General Mathematics Syllabus (Plane & Solid Mensuration; Earth Geometry)",
              "Channon, J. B. et al. — New General Mathematics for Senior Secondary Schools (Books 2–3)",
              "MAN (Mathematical Association of Nigeria) — Senior Secondary Mathematics",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Sector Perimeter vs Arc Length",
            definition = "Arc length measures only the curved boundary L = (θ/360)·2πr, whereas full sector perimeter adds both straight radial edges: P = L + 2r.",
            simpleMeaning = "Crust length alone is Arc; crust PLUS two pizza cuts back to centre is Perimeter!",
            examUsage = "JAMB constantly supplies only sector radius and angle while asking for PERIMETER—always add 2r.",
          ),
          VocabularyEntry(
            term = "Circular Segment",
            definition = "Region trapped between a chord AB and its arc, equal to Sector Area minus ΔOAB Area: (θ/360)πr² − ½r² sin θ.",
            simpleMeaning = "Cut off the triangle corner from a pizza wedge and the leftover curved crust strip is the segment.",
            examUsage = "Set θ = 90° (sin 90° = 1) or θ = 60° (equilateral Δ) for fast segment calculations.",
          ),
          VocabularyEntry(
            term = "Slant Height (l) vs Vertical Height (h)",
            definition = "Perpendicular height h drops vertically from apex straight to base centre, whereas slant height l runs diagonally down the lateral cone wall: l² = r² + h².",
            simpleMeaning = "Lift straight up inside the tent for h; walk down the sloping canvas roof for l!",
            examUsage = "Cone Volume uses h (⅓πr²h); Cone Curved Area uses l (πrl).",
          ),
          VocabularyEntry(
            term = "Sector-to-Cone Seam Equivalence",
            definition = "Rolling a circular sector of radius R and central angle θ into a cone turns R into slant edge l and wraps curved arc (θ/360)·2πR into base circumference 2πr.",
            simpleMeaning = "Sector radius becomes the sloped cone side, NEVER the vertical height!",
            examUsage = "Direct bridge: r_cone = (θ/360)·R_sector, then h = √(R² − r²).",
          ),
          VocabularyEntry(
            term = "Solid Hemisphere vs Hollow Bowl",
            definition = "Half a sphere has curved dome area 2πr²; sealing it as a solid adds the flat circular cross-section +πr², giving TSA = 3πr².",
            simpleMeaning = "Half an orange skin is 2πr²; slice a solid melon and include the flat cut face to get 3πr².",
            examUsage = "Watch wording carefully: 'open hemispherical bowl' = 2πr², 'solid hemisphere' = 3πr².",
          ),
          VocabularyEntry(
            term = "Conical / Pyramidal Frustum",
            definition = "Lower truncated bucket solid formed when a smaller similar upper cone/pyramid is sliced off parallel to the base.",
            simpleMeaning = "Big cone minus the chopped-off top pointed cone!",
            examUsage = "Use similar triangles r/R = h_small/(h_small + H) to find removed apex height h_small cleanly.",
          ),
          VocabularyEntry(
            term = "Great Circle vs Small Circle (Latitude)",
            definition = "Earth Great Circles (Equator & all meridians) share full Earth radius R ≈ 6,400 km, whereas parallels of latitude α°N/S form Small Circles with shrunk radius r = R cos α.",
            simpleMeaning = "Walk North/South on full globe R; walk East/West along latitude α on a smaller horizontal ring R cos α.",
            examUsage = "Opposite sides (E & W, or N & S) ADD angles; same side SUBTRACT angles.",
          ),
          VocabularyEntry(
            term = "Composite External Faces",
            definition = "Combined solid TSA sums ONLY exposed outer boundaries, omitting internal circular joins where cone, cylinder, or hemisphere glue together.",
            simpleMeaning = "Paint only the outside of the welded tank—you cannot paint hidden internal joints!",
            examUsage = "Closed cylinder + cone silo has 1 base circle + 1 cylinder wall + 1 cone wall.",
          ),
        ),
      concepts =
        listOf(
          ConceptBlock(
            heading = "1. Arc Length, Sector Perimeter (L + 2r), Segments & Annular Rings",
            explanation =
              "Every measurement on a circular slice scales directly by its angular fraction θ/360 of a full 360° turn:\n\n" +
                "• **Arc Length (curved rim only):** L = (θ/360) × 2πr (or rθ in radians).\n" +
                "• **Perimeter of a Sector:** A sector is closed by the curved arc PLUS two straight radii back to the centre O, so P_sector = L + 2r.\n" +
                "• **Area of a Sector:** A_sector = (θ/360) × πr² = ½ r L (useful when L and r are given without θ!).\n" +
                "• **Area of a Minor Segment:** Join the chord AB across the ends of the sector. Subtracting ΔOAB leaves the curved cap:\n" +
                "  A_segment = A_sector − A_ΔOAB = (θ/360)πr² − ½r² sin θ.\n" +
                "• **Perimeter of a Segment:** Chord length AB (= 2r sin(θ/2)) + Arc length L.\n" +
                "• **Annular Ring (washer between concentric circles R > r):** A_ring = π(R² − r²) = π(R − r)(R + r) — using Difference of Two Squares avoids tedious decimal squaring!",
            keyFormula =
              "L = \\frac{\\theta}{360}\\cdot 2\\pi r   |   P_{\\text{sec}} = L + 2r   |   A_{\\text{seg}} = \\frac{\\theta}{360}\\pi r^2 - \\frac{1}{2}r^2\\sin\\theta",
            examTip =
              "If a problem asks for the PERIMETER of a sector and you stop at Arc Length L, your answer misses 2r! Circle the word PERIMETER vs ARC immediately.",
            mechanismWhyHow =
              "A central angle of θ° covers fraction θ/360 of the complete 360° rotation, so BOTH circumference 2πr and disc area πr² shrink proportionally by θ/360. Inside the sector wedge, radii OA = OB = r form two equal sides enclosing angle θ, giving exact triangle area ½ab sin C = ½r² sin θ.",
            examIntelligence =
              "JAMB regularly tests sector perimeter L + 2r, major segment area (= Full Circle − Minor Segment), and quick factoring of π(R² − r²) via (R−r)(R+r).",
            recap = "Arc = (θ/360)·2πr; Sector Perimeter = Arc + 2r; Segment Area = Sector − ½r² sin θ.",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Arc Length L (curved wire only) vs Sector Perimeter L + 2r (wire + two straight radial cuts).",
                "Sector (pizza slice touching centre O) vs Segment (crust slice cut off by a straight chord).",
                "Difference of Two Squares π(R − r)(R + r) solves annular rings rapidly without a calculator.",
              ),
            examTestAngles =
              listOf(
                "Finding θ in degrees given sector area and arc length via A_sector = ½rL to grab r first.",
                "Finding minor segment area at θ = 90° (½r² sin 90° = ½r²) or θ = 60° (equilateral Δ).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A circular sector has radius 14 cm and central angle 45°. Taking π = 22/7, what is the PERIMETER of the sector?",
                  options = listOf("11 cm", "25 cm", "39 cm", "77 cm"),
                  correctIndex = 2,
                  hint = "Compute arc length L = (45/360) × 2 × (22/7) × 14, then remember to add BOTH straight radii (2r)!",
                  explanation =
                    "Arc fraction = 45/360 = 1/8. Arc L = (1/8) × 2 × (22/7) × 14 = (1/8) × 88 = 11 cm. Because sector perimeter closes along both radii, P = 11 + 2(14) = 11 + 28 = 39 cm.",
                  optionExplanations =
                    listOf(
                      "11 cm is only the curved arc length L, forgetting the two straight radii (+ 28 cm).",
                      "25 cm adds only ONE radius (11 + 14) instead of two radii closing the sector at the centre.",
                      "Correct! Arc L = (1/8)×88 = 11 cm, and Perimeter = L + 2r = 11 + 2(14) = 39 cm.",
                      "77 cm is the sector AREA in cm² [(1/8)×(22/7)×196 = 77], not perimeter.",
                    ),
                ),
                MicroDrill(
                  prompt = "Calculate the area of the MINOR circular segment cut off by a chord subtending 90° at the centre of a circle of radius 7 cm (take π = 22/7).",
                  options = listOf("14.0 cm²", "24.5 cm²", "38.5 cm²", "63.0 cm²"),
                  correctIndex = 0,
                  hint = "Segment Area = Quadrant Sector Area − Right Triangle Area.",
                  explanation =
                    "Quarter-circle Sector Area = (90/360)×(22/7)×7² = (1/4)×154 = 38.5 cm². Right Triangle OAB Area = ½ × 7 × 7 × sin 90° = 24.5 cm². Subtracting gives Segment Area = 38.5 − 24.5 = 14.0 cm².",
                  optionExplanations =
                    listOf(
                      "Correct! Sector Area (38.5 cm²) − Right Triangle Area (24.5 cm²) = 14.0 cm².",
                      "24.5 cm² is the area of the inner triangle ΔOAB rather than the remaining curved segment.",
                      "38.5 cm² is the entire sector area before subtracting the triangle.",
                      "63.0 cm² mistakenly adds Sector + Triangle (38.5 + 24.5) instead of subtracting.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "2. Rolling a 2D Sector Into a 3D Cone (R_sector = Slant Height l)",
            explanation =
              "One of JAMB and WAEC's all-time favourite spatial tests folds a flat cardboard/metal sector of radius R and central angle θ into a hollow open-top cone:\n\n" +
                "1. **Straight Radii Join → Cone Slant Edge (l = R):** Joining the two cut edges of radius R forms the slanted side wall of the cone. Therefore **cone slant height l = sector radius R** (NEVER the vertical height h!).\n" +
                "2. **Curved Sector Arc → Cone Base Circumference (2πr):**\n" +
                "   2πr_cone = (θ/360) × 2πR  ⇒ dividing both sides by 2π yields the golden shortcut:\n" +
                "   **r_cone = (θ / 360) × R_sector**.\n" +
                "3. **Vertical Cone Height via Pythagoras:** h = √(l² − r²) = √(R² − r²).\n" +
                "4. **Cone Curved Surface Area = Sector Area:** Because paper neither stretches nor tears, CSA_cone = πrl = (θ/360)πR².\n" +
                "5. **Reverse Problem (Cone → Net Angle θ):** Unfolding a cone of base radius r and slant height l flattens into a sector of angle **θ = (r / l) × 360°**.",
            keyFormula =
              "l_{\\text{cone}} = R_{\\text{sec}},\\quad r_{\\text{cone}} = \\frac{\\theta}{360}R_{\\text{sec}},\\quad h = \\sqrt{l^2 - r^2},\\quad \\theta = \\frac{r}{l}\\times 360^\\circ",
            examTip =
              "Notice that 2π cancels completely on both sides! Base radius r is literally just the sector fraction (θ/360) multiplied by R!",
            mechanismWhyHow =
              "Bending flat paper is an isometry: arc length along the curved rim and radial edge length along the wall remain invariant. Only the vertical drop height h shrinks inside the 3D cone because the wall tilts inward from vertical by angle sin⁻¹(r/l).",
            examIntelligence =
              "Whenever you see a sector angle like 216° (= 3/5 of 360°), 288° (= 4/5 of 360°), or 144° (= 2/5 of 360°), expect a 3-4-5 or 6-8-10 Pythagorean triple for (r, h, l)!",
            recap = "Sector R → Cone slant l; r = (θ/360)R; h = √(l² − r²); Unfold θ = (r/l)·360°.",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Sector radius R turns into Cone SLANT edge l, NOT perpendicular height h.",
                "Base radius r = (θ/360) × R only when ALL edges meet seamlessly with zero overlap.",
                "When unfolding a cone given r and h, find l = √(r² + h²) FIRST before writing θ = (r/l)×360°.",
              ),
            examTestAngles =
              listOf(
                "Given 216° sector of radius 10 cm → r = 6 cm, l = 10 cm, vertical height h = 8 cm.",
                "Given cone r = 8 cm, h = 6 cm → find angle θ of the sector sheet that forms its curved wall (l = 10 ⇒ θ = 288°).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A semi-circular metal sheet (θ = 180°) of radius 20 cm is bent so its straight edges meet to form an open cone. What is the VERTICAL height h of the cone?",
                  options = listOf("10 cm", "10√3 cm", "20 cm", "10√5 cm"),
                  correctIndex = 1,
                  hint = "Here slant edge l = 20 cm and r = (180/360) × 20 = 10 cm. Now run Pythagoras!",
                  explanation =
                    "A semicircle has θ = 180°, so base radius r = (180/360) × 20 = 10 cm while slant height l = R = 20 cm. Vertical height h = √(l² − r²) = √(20² − 10²) = √300 = 10√3 cm.",
                  optionExplanations =
                    listOf(
                      "10 cm is the cone's BASE RADIUS r, not its vertical height h.",
                      "Correct! r = 10 cm and l = 20 cm give h = √(400 − 100) = √300 = 10√3 cm.",
                      "20 cm is the cone's SLANT height l (the semicircle radius), not the vertical height h.",
                      "10√5 cm comes from wrongly adding 20² + 10² instead of subtracting l² − r².",
                    ),
                ),
                MicroDrill(
                  prompt = "A hollow paper cone has base radius 9 cm and vertical height 12 cm. If it is cut along one slant edge and laid flat, what is the central angle θ of the resulting sector?",
                  options = listOf("144°", "216°", "240°", "270°"),
                  correctIndex = 1,
                  hint = "Find slant height l = √(9² + 12²) = 15 cm first, then θ = (r / l) × 360°.",
                  explanation =
                    "First compute slant height l = √(9² + 12²) = √225 = 15 cm (9-12-15 triple). Because arc 2πr = (θ/360)·2πl, sector angle θ = (9 / 15) × 360° = (3/5) × 360° = 216°.",
                  optionExplanations =
                    listOf(
                      "144° corresponds to 2/5 of 360° (from using h − r or wrong complement 360° − 216°).",
                      "Correct! Slant edge l = √(9²+12²) = 15 cm, so θ = (9/15) × 360° = 216°.",
                      "240° corresponds to 2/3 of 360° (from wrong ratio 10/15 or similar misread).",
                      "270° uses r/h = 9/12 = 3/4 instead of r/l = 9/15!",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "3. Prisms, Cylinders & Hollow Pipes: Open vs Closed Total Surface Area",
            explanation =
              "Any right prism (triangular prism, cuboid, I-beam, or circular cylinder) keeps an identical cross-section along its perpendicular length L:\n\n" +
                "• **General Right Prism Volume:** V = Area_cross-section × Length.\n" +
                "• **General Right Prism TSA:** TSA = 2 × Area_base + Perimeter_base × Length.\n" +
                "• **Cylinder — Three Surface Area Versions (READ THE TEXT CAREFULLY!):**\n" +
                "  1. **Open-ended Pipe / Hollow Sleeve** (curved wall only): A = 2πr h.\n" +
                "  2. **Open-top Water Drum / Cup** (1 flat bottom + curved wall): A = πr² + 2πr h.\n" +
                "  3. **Closed Solid Can / Sealed Tank** (top lid + bottom base + curved wall): TSA = 2πr² + 2πr h = 2πr(r + h).\n" +
                "• **Hollow Cylindrical Metal Pipe (outer R, inner r, length h):**\n" +
                "  Volume of metal = π(R² − r²)h. Exposed TSA (for thick pipe wall) = outer wall 2πRh + inner wall 2πrh + 2 annular end rings 2π(R² − r²).\n" +
                "• **Volume ↔ Capacity Conversions:** 1,000 cm³ = 1 litre; 1 m³ = 1,000 litres (multiply cm³ by 1/1,000, multiply m³ by 1,000).",
            keyFormula =
              "V_{\\text{cyl}} = \\pi r^2 h   |   \\text{TSA}_{\\text{closed}} = 2\\pi r(r + h)   |   \\text{TSA}_{\\text{open-top}} = \\pi r^2 + 2\\pi r h",
            examTip =
              "Every cylindrical surface area problem carries a 3-way trap: Closed (+2πr²), Open-Top (+πr²), or Open-Both-Ends (+0). Underline which type before substituting!",
            mechanismWhyHow =
              "Unrolling the curved wall of a cylinder along its height lays out a flat rectangle of width = base circumference (2πr) and height h, giving area 2πrh exactly. Adding circular caps seals one or both ends.",
            examIntelligence =
              "WAEC tests cylindrical bore-holes/gutters (open ends), water drums (open top, 1 m³ = 1,000 L), and metal pipes of thickness t = R − r.",
            recap = "Closed cylinder = 2πr(r + h); Open-top = πr² + 2πrh; Pipe metal V = π(R² − r²)h.",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Closed tank (2 circular lids: +2πr²) vs Open-top drum (1 base: +πr²) vs Tunnel/pipe (0 bases).",
                "Pipe thickness t = R − r ⇒ inner radius r = R − t (do NOT forget to subtract 2t from DIAMETER D!).",
                "1 m³ = 1,000,000 cm³ = 1,000 litres (never confuse 1 m³ with 100 litres!).",
              ),
            examTestAngles =
              listOf(
                "Given external diameter D and wall thickness t of a pipe, finding metal volume π(R² − r²)h.",
                "Finding cost of painting ONLY the inside/outside of an open-top cylindrical tank.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An OPEN-TOP cylindrical plastic water drum has base radius 7 cm and height 10 cm (π = 22/7). What is its total exterior surface area?",
                  options = listOf("440 cm²", "594 cm²", "748 cm²", "1,540 cm²"),
                  correctIndex = 1,
                  hint = "Open-top = 1 flat base circle (πr²) + 1 curved wall (2πrh), NOT 2 circles!",
                  explanation =
                    "Curved wall = 2πrh = 2 × (22/7) × 7 × 10 = 440 cm². Only ONE circular bottom is closed: πr² = (22/7) × 49 = 154 cm². Total exterior area = 440 + 154 = 594 cm².",
                  optionExplanations =
                    listOf(
                      "440 cm² is ONLY the curved side wall, missing the closed bottom base (+154 cm²).",
                      "Correct! Open-top exterior TSA = 2πrh + πr² = 440 + 154 = 594 cm².",
                      "748 cm² assumes a CLOSED cylinder with BOTH bottom and lid (440 + 308).",
                      "1,540 cm² is the cylinder's VOLUME πr²h in cm³, not surface area.",
                    ),
                ),
                MicroDrill(
                  prompt = "A hollow cylindrical steel pipe is 10 cm long with EXTERNAL diameter 10 cm and wall thickness 1 cm. Express the volume of steel in the pipe in terms of π.",
                  options = listOf("80π cm³", "90π cm³", "160π cm³", "250π cm³"),
                  correctIndex = 1,
                  hint = "Halve external diameter 10 cm → R = 5 cm. Inner radius r = R − thickness = 5 − 1 = 4 cm!",
                  explanation =
                    "External radius R = 10/2 = 5 cm; internal radius r = 5 − 1 = 4 cm. Volume of metal shell = π(R² − r²)h = π(5² − 4²)(10) = π(25 − 16)(10) = 90π cm³.",
                  optionExplanations =
                    listOf(
                      "80π results from setting inner diameter = 10 − 1 = 9 cm instead of subtracting thickness from BOTH walls (10 − 2 = 8 cm) or subtracting from radius R.",
                      "Correct! R = 5 cm, r = 5 − 1 = 4 cm, so V = π(25 − 16)(10) = 90π cm³.",
                      "160π is the interior empty bore volume πr²h = π(4²)(10), not the metal wall.",
                      "250π is the solid outer cylinder volume πR²h = π(5²)(10) without subtracting the hollow core.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "4. Cones, Right Pyramids & Melting / Recasting Conservation",
            explanation =
              "Any pointed pyramid or circular cone converging linearly from base area A_base to an apex of perpendicular height h holds strictly ONE-THIRD the volume of a prism/cylinder sharing identical base and height:\n\n" +
                "• **Right Circular Cone:** V = ⅓ π r² h  |  Curved CSA = π r l  |  Closed TSA = π r (l + r), where l = √(r² + h²).\n" +
                "• **Right Square / Rectangular Pyramid:** V = ⅓ A_base · h.\n" +
                "  CRITICAL PYRAMID DISTINCTION: A square pyramid has TWO different slant measurements from apex V:\n" +
                "  1. **Face Slant Height (s_face):** runs down the middle of a triangular wall to midpoint of base side b: s_face² = h² + (b/2)². Used for triangular face area = ½ b · s_face.\n" +
                "  2. **Slant Edge (e):** runs along a corner ridge to a base corner (half diagonal d/2 = b/√2): e² = h² + (b/√2)².\n" +
                "• **Melting & Recasting Law:** When wax, copper, or lead is melted and cast into new shapes (e.g., cylinder → N small cones/spheres), **Total Volume stays strictly conserved** (ignoring wastage) while surface area changes completely! Cancel π on both sides BEFORE converting π = 22/7 or 3.142.",
            keyFormula =
              "V_{\\text{cone}} = \\frac{1}{3}\\pi r^2 h,\\quad V_{\\text{pyramid}} = \\frac{1}{3}A_{\\text{base}}h   |   N = \\frac{V_{\\text{source}}}{V_{\\text{unit}}}",
            examTip =
              "Never multiply by 22/7 early in melting questions! Write V_big = N × V_small with π intact on both sides and cancel π immediately.",
            mechanismWhyHow =
              "Slicing a cube of side s into 3 identical oblique pyramids meeting at one vertex proves geometrically that each pyramid occupies strictly ⅓ of the prism's volume. Horizontal slices of a cone/pyramid shrink linearly in radius (scale k), so cross-sectional area shrinks as k², and integrating k² from 0 to 1 yields exact factor ⅓.",
            examIntelligence =
              "Both boards test right square pyramids where vertical height h is given and triangular face area needs s_face = √(h² + (b/2)²), plus equal-volume height ratios between cones, cylinders, and spheres.",
            recap = "Cone/Pyramid V = ⅓ A_base·h; TSA_closed cone = πr(l+r); melting conserves Volume (cancel π first!).",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Cone Volume uses perpendicular height h; Cone Curved Area πrl uses slant height l.",
                "In a square pyramid of side b, face slant height uses (b/2) from centre, whereas corner slant edge uses half-diagonal b/√2.",
                "Melting conserves TOTAL VOLUME, NEVER total surface area (many tiny spheres expose much more surface area than one large sphere).",
              ),
            examTestAngles =
              listOf(
                "Equal base radius & equal volume: πr²h_cyl = ⅓πr²h_cone ⇒ h_cyl : h_cone = 1 : 3.",
                "Finding TSA of a square pyramid (base b = 12 cm, vertical height h = 8 cm) → face height s = √(8² + 6²) = 10 cm → TSA = 144 + 4(½ × 12 × 10) = 384 cm².",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A right square-based pyramid has base side 12 cm and vertical height 8 cm. What is its TOTAL surface area?",
                  options = listOf("240 cm²", "336 cm²", "384 cm²", "528 cm²"),
                  correctIndex = 2,
                  hint = "Base area = 12². Each triangular face has slant height s = √(h² + (b/2)²) = √(8² + 6²).",
                  explanation =
                    "Distance from base centre to midpoint of a side is 12/2 = 6 cm. Face slant height s = √(8² + 6²) = 10 cm. Base area = 12² = 144 cm². Four triangular walls = 4 × (½ × 12 × 10) = 240 cm². Total Surface Area = 144 + 240 = 384 cm².",
                  optionExplanations =
                    listOf(
                      "240 cm² is ONLY the four slanted triangular faces (lateral area), omitting the 144 cm² square base.",
                      "336 cm² wrongly uses vertical height h = 8 cm as the triangle's face altitude: 144 + 4(½×12×8).",
                      "Correct! Face altitude s = √(8² + 6²) = 10 cm ⇒ TSA = 144 + 4(½×12×10) = 384 cm².",
                      "528 cm² forgets the ½ factor in triangle area ½bh (writing 144 + 4×12×8).",
                    ),
                ),
                MicroDrill(
                  prompt = "A solid cone and a solid cylinder have EQUAL base radii and EQUAL volumes. What is the ratio of the cone's vertical height to the cylinder's vertical height (h_cone : h_cyl)?",
                  options = listOf("1 : 3", "3 : 1", "2 : 3", "1 : 1"),
                  correctIndex = 1,
                  hint = "Equate V_cone = ⅓ π r² h_cone to V_cyl = π r² h_cyl and check order: h_cone : h_cyl!",
                  explanation =
                    "Equating volumes: (1/3)πr² h_cone = πr² h_cyl ⇒ (1/3) h_cone = h_cyl ⇒ h_cone = 3 h_cyl. Therefore h_cone : h_cyl = 3 : 1 (the cone must stand 3 times taller to hold the same volume!).",
                  optionExplanations =
                    listOf(
                      "1 : 3 reverses the requested order (giving h_cyl : h_cone instead of h_cone : h_cyl).",
                      "Correct! Because a cone holds ⅓ of a cylinder of equal height, matching volumes forces h_cone = 3 h_cyl (3 : 1).",
                      "2 : 3 relates cylinder vs sphere heights rather than cone vs cylinder.",
                      "1 : 1 equal heights would make the cone hold only ⅓ the cylinder's volume.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "5. Spheres, Hemispheres & Composite Solids (No Double-Counted Joins!)",
            explanation =
              "Spheres depend on ONLY ONE dimension — radius r:\n\n" +
                "• **Full Sphere:** Surface Area **A = 4πr²**  |  Volume **V = (4/3)πr³**.\n" +
                "• **Solid Hemisphere:** Half the volume **V = (2/3)πr³**, curved dome = **2πr²**, and exposed flat circular face = **+πr²** ⇒ **TSA_solid = 3πr²**.\n" +
                "• **Open Hemispherical Bowl:** Exposed area = **2πr²** (outside curved dome) or 4πr² if painting both inner and outer thin shell skins.\n" +
                "• **Composite 3D Solids (Silos, Capsules, Bullets, Ice-Cream Cones):**\n" +
                "  – **Volume Adds Straightforwardly:** V_total = V_part1 + V_part2.\n" +
                "  – **Surface Area NEVER Adds Internal Join Faces:** Imagine a cone welded directly onto the circular top of a cylinder of equal radius r, OR a capsule built from a cylinder capped at both ends by hemispheres. The flat internal circles sit INSIDE the solid and CANNOT be touched or painted!\n" +
                "    · Cylinder + Hemisphere Dome (closed bottom): TSA = πr² (bottom) + 2πrh (wall) + 2πr² (dome) = **3πr² + 2πrh**.\n" +
                "    · Cylinder + 2 Hemispherical End Caps (LPG bullet tank): TSA = 2πrh + 4πr².",
            keyFormula =
              "A_{\\text{sphere}} = 4\\pi r^2,\\quad V_{\\text{sphere}} = \\frac{4}{3}\\pi r^3   |   \\text{TSA}_{\\text{solid hemi}} = 3\\pi r^2",
            examTip =
              "On ANY composite solid (cylinder + cone, cone + hemisphere), ask yourself: 'If I dip the whole welded object into paint, which faces get wet?' Only those outer surfaces enter TSA!",
            mechanismWhyHow =
              "Archimedes proved a sphere of radius r fits snugly inside a cylinder of radius r and height 2r: both have identical curved lateral area 4πr² (= 2πr · 2r), while the sphere holds ⅔ of the cylinder's volume = ⅔(πr²·2r) = (4/3)πr³.",
            examIntelligence =
              "Both JAMB and WAEC love questions giving Sphere Surface Area = kπ and asking for Volume (solve 4πr² = kπ first!), plus welded capsule/ice-cream cone TSA traps where students accidentally include internal πr² circles.",
            recap = "Sphere A = 4πr², V = (4/3)πr³; Solid Hemi TSA = 3πr²; paint ONLY external surfaces on composites!",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Open hemispherical bowl (2πr²) vs Closed solid hemisphere (3πr² including flat cut disc).",
                "Composite volume = sum of parts; Composite TSA = sum of OUTER faces ONLY (never internal glue discs!).",
                "Doubling sphere radius r → 2r scales Surface Area by 2² = 4× and Volume by 2³ = 8×.",
              ),
            examTestAngles =
              listOf(
                "Given sphere surface area 100π cm², find r = 5 cm and hence V = (500/3)π cm³.",
                "Find total surface area of a solid composed of a cone (r = 6, h = 8 ⇒ l = 10) mounted flush on a solid hemisphere (r = 6): πrl + 2πr² = 60π + 72π = 132π cm² (NOT 3πr² + πrl!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A solid brass cylinder of radius 3 cm and height 10 cm is capped at ONE end by a hemispherical dome of radius 3 cm (flat bottom exposed). In terms of π, what is the TOTAL external surface area of the solid?",
                  options = listOf("69π cm²", "78π cm²", "87π cm²", "96π cm²"),
                  correctIndex = 2,
                  hint = "Exposed faces = flat circular bottom (πr²) + cylindrical wall (2πrh) + curved dome (2πr²). Do NOT add the hidden internal join circle!",
                  explanation =
                    "Exposed faces: flat base = π(3²) = 9π cm²; cylindrical wall = 2π(3)(10) = 60π cm²; hemispherical dome = 2π(3²) = 18π cm². Total TSA = 9π + 60π + 18π = 87π cm².",
                  optionExplanations =
                    listOf(
                      "69π leaves out the hemispherical dome entirely (flat base + cylinder wall only).",
                      "78π counts the cylinder's curved wall and dome (60π + 18π) while omitting the bottom circular base.",
                      "Correct! External TSA = bottom (9π) + wall (60π) + dome (18π) = 87π cm².",
                      "96π wrongly counts the internal welded circle between the cylinder and hemisphere (+9π).",
                    ),
                ),
                MicroDrill(
                  prompt = "A hollow thin hemispherical bowl has curved surface area 50π cm². If it were instead a SOLID brass hemisphere of the SAME radius, what would its Total Surface Area and Volume be?",
                  options = listOf(
                    "TSA = 75π cm², V = (250/3)π cm³",
                    "TSA = 50π cm², V = (250/3)π cm³",
                    "TSA = 75π cm², V = (500/3)π cm³",
                    "TSA = 100π cm², V = (125/3)π cm³",
                  ),
                  correctIndex = 0,
                  hint = "Curved bowl 2πr² = 50π ⇒ r = 5 cm. Solid hemisphere adds +πr² to get 3πr², and V = (2/3)πr³.",
                  explanation =
                    "From curved dome 2πr² = 50π ⇒ r² = 25 ⇒ r = 5 cm. Solid hemisphere TSA = 3πr² = 3π(25) = 75π cm². Volume = (2/3)π(5³) = (250/3)π cm³.",
                  optionExplanations =
                    listOf(
                      "Correct! r = 5 cm ⇒ solid TSA = 3π(25) = 75π cm² and hemisphere V = (2/3)π(125) = (250/3)π cm³.",
                      "50π forgets the flat circular cut face (+25π) on a solid hemisphere.",
                      "(500/3)π is the volume of a FULL sphere (4/3 πr³), twice the volume of a hemisphere.",
                      "100π cm² is the surface area of a full sphere, not a solid hemisphere.",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "6. Conical & Pyramidal Frustums (Similar-Triangle Apex Reconstruction)",
            explanation =
              "Cutting the pointed tip off a cone or pyramid parallel to its base produces a bucket-shaped **Frustum** with bottom/large radius R, top/small radius r, and vertical height H.\n\n" +
                "• **Method 1 — First-Principles Similar-Triangle Subtraction (WAEC Paper 2 Gold Standard):**\n" +
                "  1. Reconstruct the missing small upper cone of vertical height h_small sitting above the frustum:\n" +
                "     **h_small / (h_small + H) = r / R**  ⇒  solve cleanly for h_small = rH / (R − r).\n" +
                "  2. Full big cone height H_big = h_small + H, slant L_big = √(H_big² + R²).\n" +
                "  3. **Frustum Volume = V_big cone − V_small cone** = ⅓πR²H_big − ⅓πr²h_small.\n" +
                "• **Method 2 — Exact Algebraic Shortcut (JAMB Speed Check):**\n" +
                "  Factoring the difference gives:\n" +
                "  – **Conical Frustum Volume:** V = ⅓ π H (R² + Rr + r²).\n" +
                "  – **Pyramid Frustum Volume:** V = ⅓ H (A_big + √(A_big A_small) + A_small).\n" +
                "• **Frustum Slant Height & Bucket Surface Area:**\n" +
                "  Drop a vertical line from the rim to the wider base: radial step = R − r, vertical height = H ⇒ **l_frustum = √(H² + (R − r)²)**.\n" +
                "  – Curved Lateral Wall Area = **π l_frustum (R + r)**.\n" +
                "  – Open-top Bucket (narrow base r closed, wide top R open): **TSA = π l (R + r) + πr²**.",
            keyFormula =
              "\\frac{h_{\\text{small}}}{h_{\\text{small}} + H} = \\frac{r}{R}   |   V = \\frac{1}{3}\\pi H(R^2 + Rr + r^2),\\quad l = \\sqrt{H^2 + (R - r)^2}",
            examTip =
              "NEVER average the two radii as ((R+r)/2)² inside cylinder volume! A frustum is WIDER than an equal-height cylinder of radius (R+r)/2 — always include R² + Rr + r² or subtract V_big − V_small!",
            mechanismWhyHow =
              "Extending the slanted side walls upward meets at the original apex V, producing two nested right-angled cones whose scale factor is k = r/R. Because volume scales as k³, subtracting small cone from big cone yields (R³ − r³)/(R − r) = R² + Rr + r² automatically.",
            examIntelligence =
              "WAEC Paper 2 frequently prints a bucket or lampshade frustum with diameters 24 cm and 12 cm (remember to halve!) and asks for BOTH capacity in litres and open metal surface area.",
            recap = "Similar triangles h_small/(h_small+H) = r/R; Frustum V = ⅓πH(R²+Rr+r²); l = √(H²+(R−r)²).",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Correct factor (R² + Rr + r²) vs wrong 'average radius squared' [(R+r)/2]².",
                "For frustum slant height l, use RADIAL DIFFERENCE (R − r): l = √(H² + (R − r)²), while curved wall area uses RADIAL SUM (R + r): πl(R + r).",
                "Check which circular end of an open frustum is sealed (small bottom base +πr² for an upright bucket vs large bottom base +πR² for a cut hilltop mound).",
              ),
            examTestAngles =
              listOf(
                "Given radii R, r and height H, finding removed apex height h_small via r/R = h_small/(h_small + H).",
                "Square pyramid frustum (base sides 12 cm and 6 cm, vertical height H = 8 cm): V = ⅓(8)(144 + 72 + 36) = 672 cm³.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A conical frustum has top radius 6 cm, bottom radius 2 cm, and vertical height 6 cm. What is its exact volume in terms of π?",
                  options = listOf("96π cm³", "104π cm³", "120π cm³", "144π cm³"),
                  correctIndex = 1,
                  hint = "Find missing apex h_small from h_small/(h_small + 6) = 2/6 ⇒ h_small = 3 cm, OR plug R=6, r=2, H=6 into ⅓πH(R² + Rr + r²).",
                  explanation =
                    "Using V = ⅓πH(R² + Rr + r²) = ⅓π(6)(6² + 6·2 + 2²) = 2π(36 + 12 + 4) = 2π(52) = 104π cm³. (Check by subtraction: big height H_big = 3 + 6 = 9 ⇒ ⅓π(36)(9) − ⅓π(4)(3) = 108π − 4π = 104π cm³!)",
                  optionExplanations =
                    listOf(
                      "96π uses the wrong 'average radius' cylinder trick: π[(6+2)/2]²(6) = π(16)(6) = 96π!",
                      "Correct! ⅓π(6)(36 + 12 + 4) = 104π cm³.",
                      "120π uses the wrong difference term R² − Rr + r² or wrong height scaling.",
                      "144π adds Big Cone + Small Cone or uses cylinder R=6, r=2 wrongly.",
                    ),
                ),
                MicroDrill(
                  prompt = "An open-top conical bucket has circular top radius 9 cm, sealed flat bottom radius 3 cm, and vertical depth 8 cm. Taking TSA = wall + bottom circle, what is its exterior surface area in terms of π?",
                  options = listOf("120π cm²", "129π cm²", "153π cm²", "210π cm²"),
                  correctIndex = 1,
                  hint = "First compute slant wall l = √(8² + (9 − 3)²) = √(64 + 36) = 10 cm. Wall = πl(R+r), then add bottom πr² ONLY!",
                  explanation =
                    "Radial step R − r = 9 − 3 = 6 cm. Slant edge l = √(8² + 6²) = 10 cm. Curved bucket wall = π(10)(9 + 3) = 120π cm². Adding only the sealed circular bottom π(3²) = 9π cm² gives TSA = 120π + 9π = 129π cm².",
                  optionExplanations =
                    listOf(
                      "120π cm² is ONLY the curved lateral wall πl(R+r), forgetting the sealed flat bottom circle (+9π).",
                      "Correct! l = 10 cm ⇒ wall (120π) + flat bottom (9π) = 129π cm².",
                      "153π adds a wrong second end circle or swaps R²=81π instead of r²=9π.",
                      "210π closes BOTH ends (120π + 81π + 9π), turning an open bucket into a closed block!",
                    ),
                ),
              ),
          ),
          ConceptBlock(
            heading = "7. Spherical Earth Mensuration: Great Circles, Latitudes & Travel Speed",
            explanation =
              "WAEC Paper 2 and JAMB model Earth as a sphere of radius R = 6,400 km (occasionally 6,370 km — always read the stated value!):\n\n" +
                "1. **Great Circles (Full Earth Radius R = 6,400 km):**\n" +
                "   • **Equator (0°)** and **every Line of Longitude / Meridian** have centre at Earth's true centre O, so their radius equals full Earth radius **R**.\n" +
                "   • Distance North–South along a shared meridian (or East–West along Equator 0°):\n" +
                "     **d = (Δθ / 360) × 2πR**.\n" +
                "2. **Small Circles — Parallels of Latitude α°N or α°S (Shrunk Radius r = R cos α):**\n" +
                "   • Moving due East or West along latitude α°N/S circles Earth's spin axis at smaller horizontal radius **r = R cos α**.\n" +
                "   • Distance along parallel of latitude α°: **d = (Δλ / 360) × 2π(R cos α)**.\n" +
                "3. **Angular Difference Rule (Opposite ADD, Same SUBTRACT):**\n" +
                "   • Same side (e.g., 40°N and 15°N, OR 55°E and 20°E): Δθ = |θ₁ − θ₂|.\n" +
                "   • Opposite hemispheres (e.g., 25°W and 35°E, OR 42°N and 18°S): Δθ = θ₁ + θ₂ (take the shorter minor arc ≤ 180° if sum exceeds 180°!).\n" +
                "4. **Average Speed & Time:** Speed v = Total Distance / Time (km/h or knots, where 1 knot = 1 nautical mile/h = 1 minute of Great Circle arc/h).",
            keyFormula =
              "r_{\\text{lat}} = R\\cos\\alpha   |   d_{\\text{lat}} = \\frac{\\Delta\\lambda}{360}\\cdot 2\\pi R\\cos\\alpha   |   d_{\\text{GC}} = \\frac{\\Delta\\theta}{360}\\cdot 2\\pi R",
            examTip =
              "Never multiply by cos α when travelling DUE NORTH or DUE SOUTH along a meridian! Meridians are ALWAYS Great Circles using full radius R; ONLY East–West latitude arcs use R cos α!",
            mechanismWhyHow =
              "Dropping a horizontal slice through latitude α° cuts Earth parallel to the Equatorial plane. By alternate angles from Earth's centre O to the polar axis, the right triangle inside the globe has hypotenuse R and adjacent horizontal leg r = R cos α.",
            examIntelligence =
              "WAEC frequently tests 2-leg flights (A → B due East along latitude α, then B → C due South along longitude λ) and also asks why a 180°-apart meridian pair gives a shorter Great-Circle flight OVER THE NORTH POLE [Δθ = (90−α)+(90−α)] than flying along high latitude α!",
            recap = "Meridian/Equator = Great Circle R; Latitude α E–W = R cos α; Opposite N/S or E/W ADD, Same SUBTRACT.",
            animationKey = "sector_cone_fold",
            keyDistinctions =
              listOf(
                "Longitude / Equator distance uses FULL radius R; Latitude α° N/S distance uses SHRUNK radius R cos α.",
                "Latitude angle enters inside cos α, while Longitude difference gives fraction Δλ/360 — never swap α and Δλ!",
                "Opposite sides (N & S, or E & W) ADD angles; same side (both N, or both E) SUBTRACT angles.",
              ),
            examTestAngles =
              listOf(
                "Computing radius of parallel of latitude 60°N (r = 0.5R = 3,200 km) and E–W arc distance across Greenwich.",
                "Total time of a flight going East along latitude α then South along a meridian at constant speed v km/h.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Points A(60°N, 25°W) and B(60°N, 38°E) lie on Earth (R = 6,400 km, π = 22/7, cos 60° = 0.5). Calculate the distance between A and B measured along parallel of latitude 60°N.",
                  options = listOf("1,760 km", "3,520 km", "7,040 km", "2,400 km"),
                  correctIndex = 1,
                  hint = "A and B are West and East (opposite sides of 0°), so ADD longitudes: 25° + 38° = 63°. Multiply by r = R cos 60°!",
                  explanation =
                    "Longitude difference Δλ = 25° + 38° = 63° (opposite W & E). Latitude radius r = R cos 60° = 6,400 × 0.5 = 3,200 km. Arc distance d = (63/360) × 2 × (22/7) × 3,200 = (7/40) × (44/7) × 3,200 = (44/40) × 3,200 = 44 × 80 = 3,520 km.",
                  optionExplanations =
                    listOf(
                      "1,760 km is half of 3,520 km (forgetting the factor of 2 in 2πr).",
                      "Correct! Δλ = 25° + 38° = 63°, r = 3,200 km ⇒ d = (63/360)×2×(22/7)×3,200 = 3,520 km.",
                      "7,040 km forgets cos 60° = 0.5, treating parallel 60°N as a full Great Circle of radius 6,400 km!",
                      "2,400 km comes from wrong subtraction 38° − 25° = 13° instead of adding W + E.",
                    ),
                ),
                MicroDrill(
                  prompt = "An aircraft flies due SOUTH along meridian 38°E from Q(60°N, 38°E) to S(3°S, 38°E) over spherical Earth (R = 6,400 km, π = 22/7). If the flight takes 8 hours, what is its average speed?",
                  options = listOf("440 km/h", "720 km/h", "880 km/h", "920 km/h"),
                  correctIndex = 2,
                  hint = "Due South travels along a MERIDIAN (Great Circle, full R = 6,400 km—do NOT multiply by cos 60°!). Add 60°N + 3°S = 63°.",
                  explanation =
                    "Because Q and S share meridian 38°E, the path is a Great Circle of full radius R = 6,400 km with Δθ = 60° + 3° = 63° (opposite N & S). Distance d = (63/360) × 2 × (22/7) × 6,400 = (44/40) × 6,400 = 7,040 km. Speed = 7,040 / 8 = 880 km/h.",
                  optionExplanations =
                    listOf(
                      "440 km/h mistakenly multiplies a meridian (Great Circle) distance by cos 60° = 0.5!",
                      "720 km/h comes from subtracting 60° − 3° = 57° instead of adding across the Equator.",
                      "Correct! Great Circle meridian arc Δθ = 63°, d = 7,040 km, Speed = 7,040 / 8 = 880 km/h.",
                      "920 km/h uses an arithmetic error in circumference or division by 8.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = MathTopic10MensurationPractice.workedExamples,
      guidedPractice = MathTopic10MensurationPractice.guidedPractice,
      scenarios = MathTopic10MensurationPractice.scenarios,
      misconceptions = MathTopic10MensurationPractice.misconceptions,
      labType = PracticalLabType.MENSURATION_3D_LAB,
      labBrief =
        "Explore 3D Solids & Bucket Frustums (with Open/Closed TSA toggle), fold a 2D Circular Sector into a 3D Cone net (l = R), and measure Great-Circle vs Parallel-of-Latitude Earth distances.",
      masteryProject = MathTopic10MensurationPractice.masteryProject,
      cheatSheet = MathTopic10MensurationPractice.cheatSheet,
      externalResources =
        listOf(
          VerifiedExternalResource(
            title = "Desmos 3D Solids & Cross-Section Explorer",
            provider = "Desmos",
            kind = "Interactive 3D Geometry Tool",
            url = "https://www.desmos.com/3d",
            description = "Inspect cones, spheres, cylinders, and horizontal frustum slicing planes interactively in 3D space.",
          ),
          VerifiedExternalResource(
            title = "GeoGebra 3D Nets & Mensuration",
            provider = "GeoGebra",
            kind = "Interactive Geometry Tool",
            url = "https://www.geogebra.org",
            description = "Unfold sectors into cones and rotate cross-sections of cylinders, pyramids, and spheres.",
          ),
          VerifiedExternalResource(
            title = "Solid Geometry & Volume Review",
            provider = "Khan Academy",
            kind = "Concept & Practice Guide",
            url = "https://www.khanacademy.org/math/geometry",
            description = "Structured proofs and drills on sectors, Cavalieri cylinder-cone ratios, spheres, and frustums.",
          ),
        ),
      exercises = MathTopic10MensurationPractice.exercises,
    )
}
