package com.example.data.curriculum

/**
 * MeritPrep 2.0 verified lesson module for Physics Topic 11:
 * Optics: Mirrors, Refraction (TIR), Fibre Optics, Lenses & Eye Defects.
 * Completes Module 03 (Thermal Physics, Gas Laws, Waves & Optics) and closes the
 * Fibre Optics syllabus gap. Aligned with JAMB UTME (Sections 17–21) and WAEC WASSCE
 * (Section III: Light Waves & Optical Instruments + Paper 3 Optical Pin & Lens Practicals).
 */
object PhysicsTopic11Optics {

  val lesson: Lesson =
    Lesson(
      id = "phys_11_optics_lenses",
      moduleId = "phys_mod_3",
      subjectId = "physics",
      title = "Optics: Mirrors, Refraction (TIR), Lenses & Eye Defects",
      durationMinutes = 44,
      syllabusTag = "JAMB Sec. 17–21 • WAEC Sec. III Reflection, Refraction, Fibre Optics, Lenses & Vision",
      prerequisites = listOf("phys_01_units", "phys_10_waves_sound"),
      dependencySummary =
        "Extends transverse electromagnetic waves, reflection, refraction (frequency constant!), and wave speed v = fλ from Topic 10 to geometric rays, prisms, optical fibres, lenses, and the human eye.",
      learningOutcomes =
        listOf(
          "Explain rectilinear propagation of light through shadows, solar/lunar/annular eclipses, and calculate pinhole camera magnification (m = h_i/h_o = v/u).",
          "Apply the laws of reflection to plane mirrors (inclined-mirror image count, rotation 2θ, minimum height H/2) and spherical mirrors (1/u + 1/v = 1/f, f = R/2).",
          "Apply Snell's law, refractive index ratios (n = sin i / sin r = c/v = Real/Apparent depth), and vertical/lateral displacement in rectangular glass blocks.",
          "State conditions for Total Internal Reflection, calculate critical angle (sin c = n₂/n₁), and explain 45° glass prisms, mirages, and step-index optical fibres.",
          "Solve minimum-deviation triangular prism problems (n = sin[(A+D_m)/2]/sin(A/2)), explain ROYGBIV dispersion, pure spectra, additive/subtractive colours, and the EM spectrum.",
          "Solve thin-lens problems (convex & concave), compute optical power in dioptres (P = 1/f), diagnose and prescribe lenses for myopia/hypermetropia/astigmatism, and analyse microscopes & telescopes.",
        ),
      syllabusAlignment =
        SyllabusAlignment(
          jambSection = "JAMB UTME Physics Sec. 17 (Light Energy), Sec. 18 (Reflection), Sec. 19 (Refraction & Fibre Optics), Sec. 20 (Optical Instruments) & Sec. 21 (Dispersion & Colours)",
          waecSection = "WAEC WASSCE Physics Sec. III (Light Waves, Mirrors, Refraction, Prisms, Lenses, Optical Instruments, Colours & EM Spectrum) + Paper 3 Practical",
          jambObjectives =
            listOf(
              "Solve pinhole camera size/magnification problems and identify umbra, penumbra, solar, lunar, and annular eclipses.",
              "Calculate images formed by inclined plane mirrors (360°/θ − 1), mirror rotation (2θ), and curved-mirror parameters using 1/u + 1/v = 1/f.",
              "Apply Snell's law, real/apparent depth, critical angle, TIR prisms, mirages, and optical-fibre core–cladding principles.",
              "Evaluate minimum deviation in triangular prisms, dispersion of white light, additive RGB vs selective absorption, and full EM spectrum ordering.",
              "Compute image distance, magnification, and power (dioptres) of single and touching thin lenses; prescribe corrective lenses for eye defects and evaluate telescope/microscope magnifications.",
            ),
          waecObjectives =
            listOf(
              "Draw neat ray diagrams for concave/convex mirrors, glass blocks, 45° reflecting prisms, convex/concave lenses, and eye defect corrections.",
              "Define refractive index, critical angle, total internal reflection, principal focus, focal length, optical power, accommodation, and dispersion.",
              "Compare the human eye and lens camera systematically; distinguish simple microscope, compound microscope, astronomical telescope, and projector.",
              "Explain primary/secondary light colours, complementary pairs, coloured objects in coloured light, and production of a pure spectrum.",
            ),
          overlapSummary =
            "Both syllabuses rigorously examine plane/curved mirror laws, Snell's law, apparent depth, critical angle & TIR (including optical fibres), prism minimum deviation, convex/concave lens formula (1/u + 1/v = 1/f), dioptre power, dispersion, and eye defect corrections.",
          jambSpecificFocus =
            "Fast sign-convention mastery (Real Is Positive: concave mirror +f, convex mirror −f, convex lens +f, concave lens −f, virtual image −v), inclined-mirror count, upward vertical shift t(1 − 1/n), core–cladding sin c, colour under coloured light, and eye prescription power.",
          waecSpecificFocus =
            "Full labelled ray diagrams showing exact arrows on every ray and dashed lines for virtual rays/images, step-by-step substitution in 1/u + 1/v = 1/f with stated sign convention, comparison tables (eye vs camera), and advantages of 45° prisms over silvered mirrors.",
          waecPracticalFocus =
            "WAEC Paper 3 Optics Practicals: (1) Rectangular glass block optical pins (sin i vs sin r slope = n), (2) Triangular glass prism deviation curve (D vs i locating D_m), (3) Converging lens focal length (1/v vs 1/u intercepts = 1/f, uv vs u+v slope = f, m vs v, or Bessel displacement f = (D²−d²)/4D). Precautions: pins strictly vertical & ≥ 5 cm apart, sight base/feet of pins to eliminate parallax, sharp pencil tracing, screen adjusted for sharpest inverted image.",
          sourceReferences =
            listOf(
              "JAMB UTME Physics Syllabus (Sections 17–21: Light Energy, Optics, Fibre Optics & Dispersion)",
              "WAEC WASSCE Physics Syllabus (Section III: Light Waves & Optical Instruments + Paper 3 Practical Guide)",
              "Okeke, P. N. & Anyakoha, M. W. — Senior Secondary Physics (Light, Mirrors, Lenses & Optical Instruments)",
              "Abbott, A. F. — Ordinary Level Physics & Nelkon, M. — Principles of Physics (Geometrical Optics)",
            ),
        ),
      vocabulary =
        listOf(
          VocabularyEntry(
            term = "Umbra & Penumbra",
            definition = "Umbra is the dark central shadow region receiving NO light from the source; penumbra is the lighter partial shadow surrounding it when illuminated by an extended source.",
            simpleMeaning = "Umbra = total blackout core; penumbra = soft grey halo.",
            examUsage = "Point sources produce umbra only; extended sources (like the Sun) produce BOTH umbra and penumbra.",
          ),
          VocabularyEntry(
            term = "Lateral Inversion",
            definition = "The apparent left-to-right reversal of an image seen in a plane mirror (strictly a front-to-back reversal perpendicular to the mirror surface).",
            simpleMeaning = "Raising your right hand makes your mirror twin raise its left hand.",
            examUsage = "Explains why AMBULANCE is painted backwards on the bonnet so drivers read it normally in rear-view mirrors.",
          ),
          VocabularyEntry(
            term = "Refractive Index (n)",
            definition = "Ratio of sine of angle of incidence in air/vacuum to sine of angle of refraction in the medium, identically equal to c / v and Real Depth / Apparent Depth.",
            simpleMeaning = "Measure of how strongly a transparent material slows down and bends light.",
            examUsage = "Dimensionless (NO unit!). Always ≥ 1.00 relative to vacuum: water ≈ 1.33, crown glass ≈ 1.50, diamond ≈ 2.42.",
          ),
          VocabularyEntry(
            term = "Critical Angle (c)",
            definition = "The specific angle of incidence inside an optically denser medium for which the refracted ray grazes along the boundary at an angle of refraction r = 90°.",
            simpleMeaning = "The tipping-point angle right before light traps completely inside glass or water.",
            examUsage = "sin c = n₂ / n₁ (= 1/n into air). Exceeding c triggers Total Internal Reflection.",
          ),
          VocabularyEntry(
            term = "Optical Fibre",
            definition = "A hair-thin flexible silica strand featuring a high-index transparent core clad inside a lower-index layer that guides light pulses long distances via repeated Total Internal Reflection.",
            simpleMeaning = "A 'light pipe' carrying high-speed internet data or camera views around bends.",
            examUsage = "Requires n_core > n_cladding; far higher bandwidth and lower signal loss than copper cables.",
          ),
          VocabularyEntry(
            term = "Minimum Deviation (D_m)",
            definition = "The smallest total angular deflection undergone by a monochromatic ray passing through a triangular prism, occurring when the ray travels symmetrically (i₁ = i₂, r = A/2).",
            simpleMeaning = "The gentlest possible bend through a prism—used to measure n accurately.",
            examUsage = "n = sin[(A + D_m)/2] / sin(A/2).",
          ),
          VocabularyEntry(
            term = "Dioptre (D)",
            definition = "The SI unit of optical power of a lens, equal to the reciprocal of its focal length measured strictly in METRES (1 D = 1 m⁻¹).",
            simpleMeaning = "Optician's lens strength rating: positive for convex, negative for concave.",
            examUsage = "P = 1 / f(m) = 100 / f(cm). Convert cm to metres BEFORE taking the reciprocal!",
          ),
          VocabularyEntry(
            term = "Accommodation",
            definition = "The automatic adjustment of the human eye's crystalline lens focal length by ciliary muscles and suspensory ligaments to focus sharp images of objects at varying distances onto the retina.",
            simpleMeaning = "How your eye lens bulges for close reading and flattens for distant hills.",
            examUsage = "Key distinction from a camera, which focuses by moving a fixed-f glass lens forward/backward!",
          ),
        ),
      concepts =
        listOf(
          // ── CONCEPT BLOCK 1 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Rectilinear Propagation, Shadows, Eclipses & Pinhole Camera",
            explanation =
              "Light is visible electromagnetic energy (wavelength ≈ 400–700 nm, speed c = 3.0 × 10⁸ m s⁻¹ in vacuum). Objects are **luminous** (emit own light: Sun, LED, firefly, glowing filament) or **non-luminous** (reflect light: Moon, books, planets). Media are **transparent** (clear glass), **translucent** (frosted glass, oiled paper — scatters light), or **opaque** (wood, metal — blocks light).\n\n" +
                "**Rectilinear Propagation of Light**: Inside a uniform transparent medium, light travels in **straight lines** (demonstrated by aligning pinholes in three cardboard sheets—displacing the middle card blocks the candle flame completely!). A narrow path is a **ray**; a bundle of rays is a **beam** (**parallel** from distant stars/searchlight, **convergent** from a convex lens, **divergent** from a car bulb).\n\n" +
                "**Three Direct Proofs of Straight-Line Travel**:\n" +
                "1. **Shadows**: When an opaque obstacle intercepts a **point source**, it casts a sharp, uniformly dark **umbra** only. An **extended (broad) source** casts a dark central **umbra** bordered by a lighter partial shadow called the **penumbra**.\n" +
                "2. **Eclipses**:\n" +
                "   • **Solar Eclipse (Eclipse of the Sun — New Moon)**: Moon passes between Sun and Earth (S–M–E). Viewers inside Moon's umbra see a **total** solar eclipse; inside penumbra see a **partial** eclipse; when Moon is far from Earth (apogee) so its umbra stops short of Earth's surface, viewers directly under the tip see an **annular eclipse** (bright glowing 'ring of fire' around the dark Moon!).\n" +
                "   • **Lunar Eclipse (Eclipse of the Moon — Full Moon)**: Earth passes between Sun and Moon (S–E–M), casting Earth's huge shadow across the Moon (completely safe to view with naked eyes!).\n" +
                "3. **The Pinhole Camera**: A light-tight blackened box with a tiny aperture on one face and a translucent screen on the opposite face. Rays crossing straight through the hole form a **REAL, INVERTED** image.\n" +
                "   • **Linear Magnification**: **`m = h_i / h_o = v / u`** (`v` = camera box length / hole-to-screen distance; `u` = object-to-hole distance).\n" +
                "   • **Aperture Size Rule (Classic JAMB/WAEC question!)**: A **tiny pinhole** gives a **sharp but dim** image; enlarging the pinhole makes the image **brighter but BLURRED** because a wide hole acts like many overlapping pinholes shifted slightly apart! (If you make two pinholes side by side, you get TWO separate inverted images!) Making the box longer (`v` larger) or moving the object closer (`u` smaller) **enlarges** the image (and dims it over the larger screen area).",
            keyFormula = "m = \\frac{h_i}{h_o} = \\frac{v}{u}",
            examTip =
              "Solar eclipse order = **S–M–E** (New Moon); Lunar eclipse order = **S–E–M** (Full Moon). Remember an enlarged pinhole makes the image **brighter and blurred**, NOT sharper!",
            mechanismWhyHow =
              "Notice a pinhole camera requires NO focusing and has infinite depth of field because no lens bends rays at a single focal length—yet if the hole shrinks to microscopic size (~μm), wave diffraction eventually blurs the image!",
            examIntelligence =
              "Never confuse `v` (length of the pinhole camera box) with `u` (distance from the tree/building to the front hole). Also convert both to the SAME unit (metres or cm) before computing `h_i`!",
            recap =
              "Light travels straight (shadows, eclipses, pinhole camera). Point source = umbra only; extended = umbra + penumbra. Pinhole image is real & inverted; m = h_i/h_o = v/u; wide hole = bright & blurred.",
            keyDistinctions =
              listOf(
                "Solar eclipse (S–M–E, New Moon, narrow path, annular possible) vs Lunar eclipse (S–E–M, Full Moon, lasts longer, visible over half of Earth).",
                "Umbra (zero light, sharp dark core) vs Penumbra (partial light from extended source).",
                "Small pinhole (sharp, dim) vs Enlarged pinhole (blurred, bright) vs Two pinholes (two separate inverted images).",
                "Translucent (transmits diffused light, cannot see clearly through) vs Transparent (clear image transmission).",
              ),
            examTestAngles =
              listOf(
                "Compute image height h_i, object distance u, or camera box length v using h_i / h_o = v / u.",
                "Predict how image brightness, size, and sharpness change when widening the pinhole or lengthening the box.",
                "Distinguish annular solar eclipse from total solar eclipse and lunar eclipse.",
                "Identify luminous vs non-luminous objects (the Moon is NON-luminous!).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A 6.0 m tall flagpole stands 12.0 m directly in front of a pinhole camera whose length (pinhole to screen) is 20 cm (0.20 m). Calculate the height of the image formed on the screen.",
                  options = listOf("5.0 cm", "10.0 cm", "20.0 cm", "40.0 cm"),
                  correctIndex = 1,
                  hint = "Use h_i / h_o = v / u with all distances in consistent units.",
                  explanation = "h_i = h_o × (v / u) = 6.0 m × (0.20 m / 12.0 m) = 6.0 × (1 / 60) = 0.10 m = 10.0 cm (real and inverted).",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides by an extra factor of 2 (gives 5.0 cm).",
                      "Correct — h_i = 6.0 × (0.20 / 12.0) = 0.10 m = 10.0 cm.",
                      "Incorrect — echoes the camera box length 20 cm without multiplying by 6/12 = 0.5.",
                      "Incorrect — inverts the 6.0 / 12.0 ratio (20 × 2 = 40 cm).",
                    ),
                ),
                MicroDrill(
                  prompt = "What happens to the image formed on the screen of a pinhole camera if the diameter of the pinhole is accidentally doubled?",
                  options = listOf(
                    "It becomes sharper and brighter",
                    "It becomes dimmer and inverted upright",
                    "It becomes brighter but blurred (less sharp)",
                    "It doubles in height while staying equally sharp",
                  ),
                  correctIndex = 2,
                  hint = "A wider hole behaves like a cluster of many adjacent tiny pinholes letting more light through.",
                  explanation = "Doubling the hole area (4× more light) makes the image brighter, but each point on the object produces a circular disc of overlapping images, making the picture blurred (size stays governed by v/u).",
                  optionExplanations =
                    listOf(
                      "Incorrect — larger holes NEVER sharpen a pinhole image; sharpness gets worse.",
                      "Incorrect — more light enters (brighter, not dimmer), and the image remains inverted.",
                      "Correct — more light increases brightness while overlapping rays cause blurring.",
                      "Incorrect — image magnification depends on v / u, NOT on pinhole diameter.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 2 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Reflection at Plane & Spherical (Curved) Mirrors",
            explanation =
              "**Laws of Reflection**: (1) The incident ray, reflected ray, and normal at the point of incidence all lie in the same plane; (2) Angle of incidence equals angle of reflection (**`i = r`**, ALWAYS measured from the **NORMAL**, NOT the mirror surface! If glancing angle with mirror is `30°`, then `i = 90° − 30° = 60°`!). Smooth mirrors produce **regular (specular)** reflection; rough paper produces **diffuse** reflection (still obeys `i = r` at every microscopic facet!).\n\n" +
                "**Plane Mirror Image Properties**: (i) **Virtual** (cannot be caught on a screen), (ii) **Erect** (upright), (iii) **Same size** (`m = 1`), (iv) Same distance behind mirror as object is in front (`v = u`; if you walk `2 m/s` toward a mirror, your image approaches YOU at `4 m/s`!), (v) **Laterally inverted**.\n" +
                "• **Full-body view**: Minimum vertical mirror height = **`H / 2`** (independent of how far you stand!).\n" +
                "• **Mirror Rotation Rule**: Keeping the incident ray fixed, rotating a plane mirror through angle **`θ`** rotates the reflected ray through **`2θ`**! (Deviation by single mirror: `D = 180° − 2i = 2g`, where `g` is glancing angle.)\n" +
                "• **Two Inclined Plane Mirrors** at angle **`θ`**: number of images **`n = (360° / θ) − 1`** (when `360°/θ` is an exact integer; e.g., `90° → 3`, `60° → 5`, `45° → 7`, parallel `0° → ∞`!).\n\n" +
                "**Curved (Spherical) Mirrors**: Focal length **`f = R / 2`** (half the radius of curvature `R`).\n" +
                "• **Concave (Converging) Mirror (`f > 0`)**: converges parallel axial rays to real focus `F`. Real inverted images whenever `u > f` (beyond `C`: diminished; at `C`: same size; between `C` & `F`: magnified). When **`u < f`** (inside focus), gives a **VIRTUAL, ERECT, MAGNIFIED** image — ideal for **shaving, makeup, and dentist mirrors**! *Note*: wide spherical mirrors suffer **spherical aberration** (marginal rays miss `F`), fixed by using **parabolic** reflectors in car headlamps and searchlights.\n" +
                "• **Convex (Diverging) Mirror (`f < 0`)**: **ALWAYS** produces a **VIRTUAL, ERECT, DIMINISHED** image behind the mirror regardless of object distance, offering a much **wider field of view** — ideal for vehicle side-view and supermarket security mirrors!\n\n" +
                "**Mirror Equation (Real-Is-Positive Convention)**: Real object/image/focus = **POSITIVE (`+`)**; Virtual image/focus = **NEGATIVE (`−`)**:\n" +
                "  **`1 / u + 1 / v = 1 / f`**   |   **`m = v / u = h_i / h_o = f / (u − f) = (v − f) / f`**.",
            keyFormula = "n = \\frac{360^\\circ}{\\theta} - 1 \\quad|\\quad \\frac{1}{u} + \\frac{1}{v} = \\frac{1}{f} \\quad|\\quad f = \\frac{R}{2} \\quad|\\quad m = \\frac{v}{u}",
            examTip =
              "When reading angle of incidence, check whether the angle is measured from the **NORMAL** (`i`) or from the **MIRROR SURFACE** (`g` = glancing angle). Always take `i = 90° − g` first!",
            mechanismWhyHow =
              "Notice a simple shortcut in Real-Is-Positive: if a concave mirror gives a **virtual** image of magnification `m = 3`, write **`v = −3u`** (negative because virtual!) before substituting into `1/u + 1/v = 1/f`. If the image is **real**, write **`v = +3u`**!",
            examIntelligence =
              "Remember both plane-mirror classics: a `1.8 m` tall student needs only a `0.9 m` mirror to see head-to-toe, and placing an object between two mirrors inclined at `40°` produces `(360/40) − 1 = 8` distinct images.",
            recap =
              "i = r (from normal). Plane mirror: virtual, upright, same size, v = u, rotation 2θ, inclined n = 360/θ − 1, min height H/2. Concave (+f) magnifies virtually for u < f; Convex (−f) always upright & diminished (wide field).",
            keyDistinctions =
              listOf(
                "Angle of incidence i (to normal) vs glancing angle g (to mirror): i + g = 90°.",
                "Concave mirror (f > 0, converging: shaving/dentist mirror, headlamp reflector) vs Convex mirror (f < 0, diverging: car wing mirror).",
                "Parabolic reflector (zero spherical aberration, true parallel beam) vs wide spherical mirror (blurs marginal rays).",
                "Real image (v > 0, inverted, caught on screen) vs Virtual image (v < 0, erect, cannot fall on screen).",
              ),
            examTestAngles =
              listOf(
                "Find number of images formed by two mirrors at angle θ (or find θ given n images).",
                "Calculate angle through which reflected ray turns when a mirror rotates by θ (answer = 2θ).",
                "Solve 1/u + 1/v = 1/f for concave (real AND virtual u < f) and convex (f negative!) mirrors.",
                "Given a real or virtual magnification m and focal length f, solve for object distance u.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "How many images of a candle are visible when it is placed symmetrically between two vertical plane mirrors inclined at an angle of 40°?",
                  options = listOf("7", "8", "9", "10"),
                  correctIndex = 1,
                  hint = "Use n = (360° / θ) − 1.",
                  explanation = "n = (360° / 40°) − 1 = 9 − 1 = 8 images.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 7 images correspond to θ = 45° (360/45 − 1 = 7).",
                      "Correct — 360° / 40° = 9; subtracting the 1 original object gives 8 images.",
                      "Incorrect — forgets to subtract 1 (360/40 = 9 counts the actual candle too!).",
                      "Incorrect — adds 1 instead of subtracting 1.",
                    ),
                ),
                MicroDrill(
                  prompt = "A dentist holds a concave mirror of focal length 15 cm at a distance of 10 cm from a tooth. Find the image position and linear magnification.",
                  options = listOf(
                    "v = +6 cm (real), m = 0.6",
                    "v = +30 cm (real), m = 3.0",
                    "v = −30 cm (virtual, erect), m = 3.0",
                    "v = −6 cm (virtual, erect), m = 0.6",
                  ),
                  correctIndex = 2,
                  hint = "Here u = +10 cm < f = +15 cm; solve 1/v = 1/15 − 1/10 carefully!",
                  explanation = "1/v = 1/f − 1/u = 1/15 − 1/10 = (2 − 3)/30 = −1/30 ⇒ v = −30 cm (virtual, erect, 30 cm behind the mirror). Magnification m = |v/u| = 30 / 10 = 3.0×.",
                  optionExplanations =
                    listOf(
                      "Incorrect — adds 1/15 + 1/10 = 5/30 = 1/6 instead of subtracting 1/u!",
                      "Incorrect — drops the minus sign; when u < f, a concave mirror ALWAYS gives a VIRTUAL image behind the mirror.",
                      "Correct — 1/v = −1/30 ⇒ v = −30 cm (virtual, upright) and m = 3.0× magnified.",
                      "Incorrect — treats the concave mirror as a convex mirror (f = −15 cm ⇒ v = −6 cm).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 3 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Refraction, Snell's Law, Apparent Depth & Glass Block Practical",
            explanation =
              "**Refraction** is the bending (change in direction) of light when it crosses obliquely from one transparent medium into another of different optical density, caused by a **change in wave speed** (while **frequency f stays strictly CONSTANT!**). A ray entering **along the normal (`i = 0°`)** passes straight through **undeviated** (`r = 0°`), though its speed and wavelength still change.\n" +
                "• **Less dense → Denser** (e.g., air → water/glass): light **slows down** and bends **TOWARD the normal** (`r < i`).\n" +
                "• **Denser → Less dense** (e.g., glass/water → air): light **speeds up** and bends **AWAY from the normal** (`r > i`).\n\n" +
                "**Laws of Refraction (Snell's Law)**:\n" +
                "1. Incident ray, refracted ray, and normal at the point of incidence all lie in the same plane.\n" +
                "2. For a given pair of media and colour of light, **`sin i / sin r = constant = ₁n₂`**, written generally as **`n₁ sin i = n₂ sin r`**.\n\n" +
                "**Four Equivalent Forms of Absolute Refractive Index (`n`)**:\n" +
                "  **`n = sin i / sin r = c_air / v_medium = λ_air / λ_medium = Real Depth / Apparent Depth`**.\n" +
                "• **Reversibility of light**: `₂n₁ = 1 / ₁n₂` (so glass-to-air index = `1 / 1.5 = 2/3`).\n" +
                "• **Layered media**: `₁n₃ = ₁n₂ × ₂n₃ = n₃ / n₁` (e.g., water-to-glass `w_n_g = n_g / n_w = (3/2) / (4/3) = 9/8 = 1.125`!).\n\n" +
                "**Real Depth, Apparent Depth & Vertical Displacement**: Looking nearly straight down into a pool or glass block of real thickness `t`, rays from the bottom bend away from the normal exiting into air—making the floor appear **SHALLOWER**:\n" +
                "  `Apparent Depth = t / n`   |   **Upward vertical shift `d = Real − Apparent = t (1 − 1/n)`**!\n" +
                "Same refraction explains a bent pencil in a beaker of water, twinkling stars, and why the Sun remains visible for ~2 minutes after physically dropping below the horizon!\n\n" +
                "**Rectangular Glass Block (WAEC Paper 3 Optical Pin Practical)**: Passing through parallel opposite faces, the emergent ray exits **PARALLEL** to the original incident ray (**`e = i`**) — zero net angular deviation, only a sideways **lateral displacement** (which increases with thickness `t`, index `n`, and angle `i`). Plotting **`sin i` (y-axis) vs `sin r` (x-axis)** gives a straight line through the origin whose **slope = `n` (~1.5 for glass)**.",
            keyFormula = "n = \\frac{\\sin i}{\\sin r} = \\frac{c}{v} = \\frac{\\lambda_{\\text{air}}}{\\lambda_{\\text{med}}} = \\frac{\\text{Real Depth}}{\\text{Apparent Depth}} \\quad|\\quad d = t\\left(1 - \\frac{1}{n}\\right)",
            examTip =
              "Read carefully whether an exam asks for the **Apparent Depth (`t / n`)** OR how much the coin/pin appears **RAISED / DISPLACED (`t − t/n`)**! Both numbers almost always sit in the four MCQ options!",
            mechanismWhyHow =
              "Imagine a car's right front tyre rolling off smooth tarmac onto thick mud at an angle: the right tyre slows first while the left tyre still rolls fast on tarmac, pivoting the entire car **toward the normal**—the exact wavefront reason light bends entering glass!",
            examIntelligence =
              "WAEC Paper 3 precautions for the glass block pin experiment: (1) Place optical pins strictly **vertical**, (2) keep pin separation **`≥ 5 cm`** for accurate ray alignment, (3) align the **bottom/feet** of the pins (not heads) at eye level to avoid parallax, and (4) use a sharp pencil and avoid shifting the block after tracing its outline.",
            recap =
              "Air → glass slows down, bends toward normal (f constant, λ shrinks). n = sin i / sin r = c/v = Real/Apparent. Upward shift d = t(1 − 1/n). Glass block emergent ray is parallel (e = i), laterally shifted.",
            keyDistinctions =
              listOf(
                "Apparent depth (t / n, measured down from top surface) vs Vertical displacement (t − t/n, upward shift from bottom).",
                "Rectangular glass block (parallel faces → e = i, lateral shift, zero net deviation) vs Triangular prism (angled faces → net angular deviation D).",
                "Normal incidence (i = 0°): zero bending, yet speed v and wavelength λ STILL decrease inside glass!",
                "Water-to-glass index w_n_g = n_g / n_w (NOT n_w / n_g!).",
              ),
            examTestAngles =
              listOf(
                "Compute speed v or wavelength λ of light inside water/glass/diamond using n = c/v = λ_air/λ_med.",
                "Find apparent depth OR upward vertical displacement d = t(1 − 1/n) of a coin or ink dot under glass/water.",
                "Calculate composite refractive index from water into glass: w_n_g = n_g / n_w.",
                "Determine refractive index n from slope of a Paper 3 sin i vs sin r graph.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "Monochromatic light of wavelength 600 nm travels through air at 3.0 × 10⁸ m s⁻¹ and enters crown glass of refractive index 1.50. What are its speed and wavelength inside the glass?",
                  options = listOf(
                    "v = 4.5 × 10⁸ m s⁻¹, λ = 900 nm",
                    "v = 2.0 × 10⁸ m s⁻¹, λ = 400 nm",
                    "v = 2.0 × 10⁸ m s⁻¹, λ = 600 nm",
                    "v = 3.0 × 10⁸ m s⁻¹, λ = 400 nm",
                  ),
                  correctIndex = 1,
                  hint = "Both speed and wavelength divide by n = 1.50 (while frequency stays unchanged).",
                  explanation = "v = c / n = (3.0 × 10⁸) / 1.50 = 2.0 × 10⁸ m s⁻¹. Since f is constant, λ_glass = λ_air / n = 600 / 1.50 = 400 nm.",
                  optionExplanations =
                    listOf(
                      "Incorrect — multiplies by 1.50 (nothing can exceed speed of light c in vacuum!).",
                      "Correct — both speed and wavelength shrink by factor 1/n = 2/3.",
                      "Incorrect — leaves wavelength at 600 nm; FREQUENCY stays constant, not wavelength!",
                      "Incorrect — leaves speed unchanged at 3.0 × 10⁸ m s⁻¹ inside glass.",
                    ),
                ),
                MicroDrill(
                  prompt = "An ink mark on paper is viewed vertically downward through a flat rectangular glass block of thickness 9.0 cm and refractive index 1.5. By how much does the mark appear RAISED?",
                  options = listOf("3.0 cm", "4.5 cm", "6.0 cm", "13.5 cm"),
                  correctIndex = 0,
                  hint = "First find Apparent Depth = 9.0 / 1.5, then subtract from Real Depth 9.0 cm!",
                  explanation = "Apparent depth = t / n = 9.0 / 1.5 = 6.0 cm. Upward displacement d = 9.0 − 6.0 = 3.0 cm (or t(1 − 1/n) = 9.0 × 1/3 = 3.0 cm).",
                  optionExplanations =
                    listOf(
                      "Correct — the mark appears 6.0 cm deep, so it is raised upward by 9.0 − 6.0 = 3.0 cm.",
                      "Incorrect — halves the thickness 9.0 / 2 = 4.5 cm (would require n = 2.0).",
                      "Incorrect — classic trap! 6.0 cm is the APPARENT DEPTH from the top, not the upward displacement!",
                      "Incorrect — multiplies 9.0 × 1.5 = 13.5 cm (glass makes marks appear shallower, never deeper).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 4 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Total Internal Reflection (TIR), Prisms, Mirages & Fibre Optics",
            explanation =
              "When light leaves an optically **denser** medium (like glass, `n = 1.5`) toward a **less dense** medium (air, `n = 1.0`), it bends **away** from the normal (`r > i`). As `i` increases:\n" +
                "• For **`i < c`**: strong refracted ray exits + faint partially reflected ray inside.\n" +
                "• At **`i = c` (Critical Angle)**: refracted ray skims right along the surface at **`r = 90°`**. Applying Snell's law (`n₁ sin c = n₂ sin 90° = n₂`): **`sin c = n₂ / n₁`** (into air: **`sin c = 1 / n`**).\n" +
                "• For **`i > c`**: **ZERO refraction!** 100% of the light bounces back into the denser medium obeying `i = r` — **Total Internal Reflection (TIR)**!\n\n" +
                "**TWO MANDATORY CONDITIONS FOR TIR** (quote BOTH for full WAEC marks!):\n" +
                "1. Light must travel from an optically **DENSER** medium toward an optically **LESS DENSE** medium (`n₁ > n₂`).\n" +
                "2. The angle of incidence in the denser medium must **EXCEED the critical angle** (`i > c`).\n\n" +
                "**Typical Critical Angles in Air**: Water (`n = 1.33` → `c ≈ 48.8°`, creates a fish's overhead 97.6° 'Snell's window'); Crown glass (`n = 1.50` → **`c ≈ 41.8°`**); **Diamond** (`n = 2.42` → **`c ≈ 24.4°`** — cut facets trap light through multiple TIR bounces, causing brilliance & sparkle!).\n\n" +
                "**45°–90°–45° Totally Reflecting Glass Prisms**: Because glass has `c ≈ 42° < 45°`, a ray entering perpendicular to a face hits the hypotenuse at `45° > 42°` and turns **100% cleanly** by **`90°`** (prism periscope) or **`180°`** (prismatic binoculars, bicycle retro-reflectors). *Why better than silvered plane mirrors?* (1) **100% reflection** (no absorption loss), (2) **NO multiple ghost images** (thick silvered mirrors reflect faintly off the front glass too!), and (3) **no silver coating to peel or tarnish**.\n\n" +
                "**Mirages**: On a scorching Nigerian highway (or desert), hot tarmac warms the thin air layer directly above it. Hot air is less dense (slightly lower `n`) than cooler air higher up. Downward rays from the blue sky bend gradually away from the normal through cooler → warmer layers until `i > c`, experiencing TIR upward into a driver's eye—making the dry road shimmer like a puddle of water!\n\n" +
                "**Fibre Optics (Modern Telecommunications & Medicine)**:\n" +
                "An **optical fibre** is a flexible hair-thin silica strand made of:\n" +
                "• **High-index Core** (`n_core ≈ 1.50–1.60`) carrying modulated laser light pulses.\n" +
                "• **Lower-index Cladding** (`n_clad ≈ 1.44–1.48`, strictly `n_core > n_clad`!) protecting the boundary so TIR happens reliably even if the outside gets wet, dirty, or touches adjacent fibres.\n" +
                "• **Outer protective plastic jacket** guarding against mechanical damage and sharp kinks (bending tighter than minimum radius makes `i < c`, leaking light!).\n" +
                "• **Advantages over copper cables**: colossal bandwidth (terabits/s), ultra-low signal loss over tens of km, immune to electromagnetic interference (zero crosstalk), lightweight, and secure against tapping.\n" +
                "• **Applications**: High-speed broadband & undersea cables (e.g., MainOne, Glo-1, 2Africa landing in Lagos!), **medical endoscopes / fibrescopes** (viewing stomach/lungs without major surgery), decorative illumination, and surgical laser delivery.",
            keyFormula = "\\sin c = \\frac{n_2}{n_1} \\; (n_1 > n_2) \\quad|\\quad \\text{Into air: } \\sin c = \\frac{1}{n}",
            examTip =
              "TIR is **IMPOSSIBLE** when light travels from air into glass or air into water! Always verify `n_incident > n_transmitted` first!",
            mechanismWhyHow =
              "Inside a step-index optical fibre, cladding lowers the refractive-index step (`n_clad / n_core ≈ 0.90–0.96`), keeping `c` fairly large (~64°–74°) so only shallow axial rays propagate cleanly—minimising pulse-spreading (**modal dispersion**) across long internet links!",
            examIntelligence =
              "Both JAMB & WAEC test `sin c = n_clad / n_core` for glass–water or core–cladding interfaces, NOT just `1/n` into air! Always put the **SMALLER `n` on top** so `sin c ≤ 1`!",
            recap =
              "TIR needs: (1) denser → less dense (n₁ > n₂), (2) i > c. sin c = n₂/n₁. Explains diamond sparkle (c=24.4°), 45° glass prisms (100% reflection, no ghost images), highway mirages, and core–cladding optical fibres.",
            keyDistinctions =
              listOf(
                "Ordinary silvered mirror (~90% reflection, front-glass ghost image, tarnishes) vs 45° TIR glass prism (100% reflection, crisp single image, durable).",
                "Optical fibre CORE (higher n, carries light) vs CLADDING (lower n, enforces TIR & prevents crosstalk).",
                "Critical angle at glass–air (sin c = 1/n_g ≈ 42°) vs glass–water (sin c = n_w/n_g ≈ 63° — larger c!).",
                "Optical fibre (TIR of light, immune to EM noise, high bandwidth) vs Copper wire (electrons, ohmic heat loss, EM interference).",
              ),
            examTestAngles =
              listOf(
                "State the two necessary conditions for total internal reflection.",
                "Calculate sin c or critical angle c for glass–air, diamond–air, glass–water, or fibre core–cladding.",
                "Explain why an optical fibre has lower-index cladding and state two advantages over copper cables.",
                "Explain highway mirages using air density, refractive index gradient, and TIR.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A step-index optical fibre has a silica core of refractive index 1.60 surrounded by a glass cladding of refractive index 1.44. What is sin c for the critical angle at the core–cladding boundary?",
                  options = listOf("0.625", "0.694", "0.900", "1.111"),
                  correctIndex = 2,
                  hint = "Use sin c = n_cladding / n_core (remember sin c can NEVER exceed 1!).",
                  explanation = "At the core–cladding boundary (denser → less dense), n₁ sin c = n₂ sin 90° ⇒ sin c = 1.44 / 1.60 = 144 / 160 = 9 / 10 = 0.900 (c ≈ 64.2°).",
                  optionExplanations =
                    listOf(
                      "Incorrect — 1 / 1.60 = 0.625 gives the critical angle into AIR (n = 1.00), ignoring the cladding!",
                      "Incorrect — 1 / 1.44 = 0.694 gives cladding-to-air critical angle.",
                      "Correct — sin c = n_clad / n_core = 1.44 / 1.60 = 0.900.",
                      "Incorrect — inverts the ratio (1.60 / 1.44 = 1.111), which is mathematically impossible since |sin c| ≤ 1!",
                    ),
                ),
                MicroDrill(
                  prompt = "Why do high-quality prismatic binoculars and submarine periscopes use 45°–90°–45° glass prisms instead of ordinary silvered plane mirrors?",
                  options = listOf(
                    "Glass prisms have a critical angle of 60°, greater than 45°",
                    "Glass prisms give 100% reflection via TIR with no double ghost images and no silver coating to tarnish",
                    "Glass prisms magnify the distant object automatically by 10×",
                    "Plane mirrors cannot reflect visible light at 45°",
                  ),
                  correctIndex = 1,
                  hint = "Compare crown glass critical angle (~42°) against 45°, and recall reflection efficiency.",
                  explanation = "Crown glass has c ≈ 42° < 45°, so rays hit the hypotenuse above c and undergo 100% total internal reflection—producing bright, single ghost-free images with no metallic silver backing to degrade.",
                  optionExplanations =
                    listOf(
                      "Incorrect — if c were 60°, a 45° ray would NOT undergo TIR! Glass has c ≈ 42° (< 45°).",
                      "Correct — 100% TIR efficiency, zero front-surface ghost images, and no tarnishing silvering.",
                      "Incorrect — reflecting prisms simply fold/invert light paths without acting as magnifying lenses.",
                      "Incorrect — plane mirrors readily reflect at 45°, just with ~10% energy loss and faint ghost reflections.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 5 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Triangular Prisms, Minimum Deviation, Dispersion & Colours",
            explanation =
              "**Refraction Through a Triangular Prism** (refracting angle `A` at the apex): A monochromatic ray bends toward the **base** at BOTH faces! With entry angles `(i₁, r₁)` and exit angles `(r₂, i₂)`:\n" +
                "  **`A = r₁ + r₂`**   |   **Total Deviation `D = (i₁ + i₂) − A`**.\n" +
                "Plotting `D` vs `i₁` produces a U-shaped curve dipping to a unique **Minimum Deviation (`D_m`)** when light passes **symmetrically** (`i₁ = i₂`, `r₁ = r₂ = A/2`, parallel to base for an isosceles/equilateral prism). Substituting into Snell's law yields the gold-standard prism formula:\n" +
                "  **`n = sin[(A + D_m) / 2] / sin(A / 2)`**.\n" +
                "*(For a very thin small-angle prism, `sin θ ≈ θ`, simplifying to `D ≈ (n − 1) A`.)*\n\n" +
                "**Dispersion of White Light**: White light is a blend of seven spectral colours (**ROYGBIV**: Red, Orange, Yellow, Green, Blue, Indigo, Violet). Passing white light through a triangular prism splits it into a continuous spectrum (**dispersion**) because glass slows each wavelength slightly differently:\n" +
                "• **Red** = longest λ (~700 nm), **fastest** in glass, smallest `n`, deviated **LEAST**.\n" +
                "• **Violet** = shortest λ (~400 nm), **slowest** in glass, largest `n`, deviated **MOST**.\n" +
                "• **Impure vs Pure Spectrum**: A bare prism makes an *impure* spectrum (colours overlap). Adding a **narrow illuminated slit**, a **collimating convex lens** before the prism (slit at `F`), and a **focusing convex lens** after the prism produces a **pure spectrum** (clean non-overlapping colours on the screen!). Placing a second **inverted** prism behind the first **recombines** the spectrum back into white light. A **rainbow** forms when sunlight undergoes **refraction, dispersion, AND internal reflection** inside millions of raindrops!\n\n" +
                "**Colours of Light vs Objects (Additive vs Subtractive!)**:\n" +
                "• **Additive Mixing of LIGHT**:\n" +
                "  – **Primary light colours**: **Red (R), Green (G), Blue (B)** (`R + G + B = White`).\n" +
                "  – **Secondary light colours**: `R + G = Yellow`, `G + B = Cyan`, `R + B = Magenta`.\n" +
                "  – **Complementary colours** (any two summing to White): `Yellow + Blue`, `Cyan + Red`, `Magenta + Green`.\n" +
                "• **Subtractive Appearance of OPAQUE OBJECTS & FILTERS**: An opaque pigment reflects ONLY its own colour component(s) and **absorbs** all others! Example: a **white** object reflects all; a **black** object absorbs all; a **yellow** shirt reflects Red + Green — so under red light it looks **RED**, under green light it looks **GREEN**, and under pure blue light it looks **BLACK**!\n\n" +
                "**Full Electromagnetic (EM) Spectrum** (all transverse, speed `c = 3×10⁸ m s⁻¹` in vacuum, `E = hf`):\n" +
                "Longest λ / lowest f → **Radio** (broadcasting) → **Microwaves** (radar, cooking, satellites) → **Infrared** (night vision, remotes, heat) → **Visible (ROYGBIV)** → **Ultraviolet** (sterilisation, vitamin D, fluorescence) → **X-rays** (medical radiography, crystallography) → **Gamma rays** (radiotherapy, nuclear sterilisation) → shortest λ / highest f!",
            keyFormula = "n = \\frac{\\sin\\!\\left(\\frac{A + D_m}{2}\\right)}{\\sin\\!\\left(\\frac{A}{2}\\right)} \\quad|\\quad A = r_1 + r_2 \\quad|\\quad D = i_1 + i_2 - A",
            examTip =
              "Do NOT mix up art-class paint primaries (Red–Yellow–Blue) with Physics **LIGHT primaries (Red–Green–Blue = RGB)**! On screens & in JAMB Physics, `Red + Green = YELLOW`!",
            mechanismWhyHow =
              "Notice why a rainbow shows **Red on the outer top arc** and **Violet on the inner bottom arc** (primary bow): red exits higher droplets at ~42° while violet exits lower droplets at ~40° to reach the observer's eye.",
            examIntelligence =
              "Memorise the EM spectrum mnemonic: **R**ich **M**en **I**n **V**egas **U**se **X**pensive **G**adgets (Radio, Microwave, IR, Visible, UV, X-ray, Gamma — ascending frequency and photon energy; descending wavelength!).",
            recap =
              "Minimum deviation is symmetric: n = sin[(A+D_m)/2]/sin(A/2). Dispersion: Violet bends most, Red least. Pure spectrum needs slit + 2 lenses. Light primaries = RGB; objects appear black if illuminating light contains none of their reflected colours.",
            keyDistinctions =
              listOf(
                "Red light (longest λ, fastest in glass, deviates LEAST) vs Violet light (shortest λ, slowest in glass, deviates MOST).",
                "Pure spectrum (sharp separated colours via slit + 2 convex lenses) vs Impure spectrum (overlapping colours from bare prism).",
                "Additive light mixing (R+G=Yellow, R+G+B=White) vs Subtractive paint/pigment mixing (absorbs wavelengths; all mixed → dark/black).",
                "Complementary light pairs (Yellow+Blue, Cyan+Red, Magenta+Green) always sum to White.",
              ),
            examTestAngles =
              listOf(
                "Solve n = sin[(A + D_m)/2] / sin(A/2) for an equilateral (A = 60°) glass prism (or find D_m given n).",
                "Predict the colour of a red/yellow/cyan/magenta garment viewed under pure red, green, blue, or yellow light.",
                "List two instruments/components added to a triangular prism to obtain a pure spectrum.",
                "Arrange EM waves (e.g., X-rays, microwaves, UV, IR, radio) in order of increasing wavelength or frequency.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An equilateral triangular glass prism (A = 60°) produces a minimum deviation D_m = 60° for a ray of monochromatic light. Calculate the refractive index n of the glass.",
                  options = listOf("1.00", "1.41", "1.50", "1.73"),
                  correctIndex = 3,
                  hint = "Substitute A = 60° and D_m = 60° into n = sin[(A + D_m)/2] / sin(A/2).",
                  explanation = "n = sin[(60° + 60°)/2] / sin(60°/2) = sin 60° / sin 30° = (√3 / 2) / (1 / 2) = √3 ≈ 1.73.",
                  optionExplanations =
                    listOf(
                      "Incorrect — divides sin 60° / sin 60° = 1.00, forgetting to halve A to 30°.",
                      "Incorrect — √2 ≈ 1.41 corresponds to D_m = 30° (sin 45° / sin 30°), not D_m = 60°.",
                      "Incorrect — standard textbook crown glass value (~1.50), but NOT what D_m = 60° yields!",
                      "Correct — sin 60° / sin 30° = √3 ≈ 1.73.",
                    ),
                ),
                MicroDrill(
                  prompt = "A stage costume that looks bright MAGENTA in white daylight is illuminated with pure monochromatic GREEN stage light. What colour does the costume appear to the audience?",
                  options = listOf("White", "Yellow", "Cyan", "Black"),
                  correctIndex = 3,
                  hint = "Magenta = Red + Blue (it reflects Red & Blue and ABSORBS Green!).",
                  explanation = "A magenta surface reflects red and blue light while absorbing green. Under pure green light, all incoming light is absorbed and zero light reflects to the audience, so it appears BLACK!",
                  optionExplanations =
                    listOf(
                      "Incorrect — Magenta LIGHT + Green LIGHT adds to White, NOT a magenta pigment lit by green light!",
                      "Incorrect — Yellow reflects Red + Green; under green light yellow looks green, not yellow.",
                      "Incorrect — Cyan reflects Green + Blue.",
                      "Correct — selective absorption removes all green light, leaving the costume looking black.",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 6 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Thin Lenses: Ray Rules, Lens Formula, Power & Paper 3 Methods",
            explanation =
              "Thin lenses refract light at both curved surfaces. **Three Principal Ray Rules**: (1) Ray parallel to principal axis refracts through `F'` (or appears from `F` for concave); (2) Ray straight through optical centre `O` continues **undeviated**; (3) Ray passing through `F` emerges parallel to axis.\n\n" +
                "**Convex (Converging) Lens (`f > 0`) — All 6 Image Zones**:\n" +
                "• `u = ∞` → at `F'`, real, inverted, point-like (burning glass / distant star).\n" +
                "• `u > 2f` → between `F'` and `2F'`, real, inverted, **diminished** (camera, human eye).\n" +
                "• `u = 2f` → at `2F'`, real, inverted, **same size** (`m = 1`, photocopier; `u + v = 4f` is the **MINIMUM possible separation** between an object and a real screen image!).\n" +
                "• `f < u < 2f` → beyond `2F'`, real, inverted, **magnified** (projector, microscope objective).\n" +
                "• `u = f` → at `∞` (parallel beam: collimator / lighthouse).\n" +
                "• **`u < f`** → same side as object, **VIRTUAL, ERECT, MAGNIFIED** (**magnifying glass!**).\n\n" +
                "**Concave (Diverging) Lens (`f < 0`)**: For EVERY real object position, the image is **VIRTUAL, ERECT, DIMINISHED**, located between `O` and `F` on the SAME side as the object!\n\n" +
                "**Thin Lens Formula, Power & Combinations (Real-Is-Positive)**:\n" +
                "• **`1 / u + 1 / v = 1 / f`**   |   **`m = v / u = h_i / h_o = f / (u − f) = (v − f) / f`**.\n" +
                "• **Optical Power (Dioptres, D)**: **`P = 1 / f(m) = 100 / f(cm)`** (`+` for convex, `−` for concave).\n" +
                "• **Two Thin Lenses in Contact**: **`P_eq = P₁ + P₂`**   ⇒   **`1 / f_eq = 1 / f₁ + 1 / f₂`**!\n\n" +
                "**WAEC Paper 3 Focal-Length Determination Methods**:\n" +
                "1. **Quick distant-object estimate**: focus a distant window/tree onto a screen → `v ≈ f`.\n" +
                "2. **Graph of `1/v` vs `1/u`**: straight line of slope `−1`; both x- and y-intercepts = **`1/f`**.\n" +
                "3. **Graph of `uv` vs `(u + v)`**: straight line through origin; **slope = `f`** (from `uv = f(u + v)`!).\n" +
                "4. **Graph of `m` vs `v`** (or `v` vs `m`): `v = f m + f` → slope = `f`, vertical intercept = `f`.\n" +
                "5. **Bessel's Displacement Method** (fixed object–screen distance `D > 4f`): move lens by `d` between the two sharp image locations → **`f = (D² − d²) / (4D)`**!\n" +
                "6. **Plane-mirror no-parallax method**: flat mirror behind lens reflects parallel rays back through lens to coincide with the illuminated pin right at **`u = f`**.",
            keyFormula = "\\frac{1}{u} + \\frac{1}{v} = \\frac{1}{f} \\quad|\\quad P = \\frac{1}{f(\\text{m})} = \\frac{100}{f(\\text{cm})} \\quad|\\quad f_{\\text{Bessel}} = \\frac{D^2 - d^2}{4D}",
            examTip =
              "Can a convex lens of `f = 15 cm` form a sharp real image on a screen placed `50 cm` from the object? **NO!** The minimum object-to-screen distance for ANY real image is **`4f = 60 cm`**!",
            mechanismWhyHow =
              "What happens if you cover the **BOTTOM HALF** of a convex lens with black paper while projecting an image? You do **NOT** lose half the picture! The **ENTIRE** image stays intact, simply at **HALF the brightness**, because light from every part of the object passes through the remaining top half!",
            examIntelligence =
              "When solving `P = 1/f` in dioptres, remember to ALWAYS keep the sign (`+` convex, `−` concave) and convert `f` from cm to metres! For a concave lens, `f` is ALWAYS negative (`−f`).",
            recap =
              "Convex (+f) gives real inverted images for u > f (min screen gap = 4f) and virtual magnified for u < f. Concave (−f) always gives virtual erect diminished. P(D) = 1/f(m); touching lenses add powers P = P₁ + P₂.",
            keyDistinctions =
              listOf(
                "Convex lens (f > 0, converges, thicker centre) vs Concave lens (f < 0, diverges, thinner centre).",
                "u + v = 4f: minimum separation between real object and real image (occurs when u = v = 2f, m = 1).",
                "Half-covered convex lens: FULL image remains visible, only dimmer (50% brightness)!",
                "Chromatic aberration (prism-like colour fringes at lens edges; fixed by achromatic doublet) vs Spherical aberration.",
              ),
            examTestAngles =
              listOf(
                "Calculate v, m, and image nature for both convex (+f) and concave (−f) lenses.",
                "Find combined power P₁ + P₂ and equivalent focal length f_eq of two thin lenses touching.",
                "Use Bessel's displacement formula f = (D² − d²)/(4D) or state minimum real-image screen distance 4f.",
                "Extract focal length f from slope or intercepts of Paper 3 graphs (1/v vs 1/u, uv vs u+v, v vs m).",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "An object is placed 30 cm in front of a diverging (concave) lens of focal length 15 cm. Where is the image formed, and what is its magnification?",
                  options = listOf(
                    "v = +30 cm (real), m = 1.0",
                    "v = +10 cm (real), m = 1/3",
                    "v = −10 cm (virtual, erect), m = 1/3",
                    "v = −30 cm (virtual, erect), m = 1.0",
                  ),
                  correctIndex = 2,
                  hint = "A diverging lens has NEGATIVE focal length: f = −15 cm!",
                  explanation = "1/v = 1/f − 1/u = 1/(−15) − 1/30 = (−2 − 1)/30 = −3/30 = −1/10 ⇒ v = −10 cm (virtual, erect, 10 cm on same side as object). m = |v/u| = 10/30 = 1/3.",
                  optionExplanations =
                    listOf(
                      "Incorrect — uses f = +15 cm (convex lens!), getting v = +30 cm.",
                      "Incorrect — drops the negative sign; concave lenses NEVER form real images of real objects!",
                      "Correct — 1/v = −1/15 − 1/30 = −1/10 ⇒ v = −10 cm (virtual, erect) and m = 1/3.",
                      "Incorrect — miscomputes −1/15 − 1/30 as −1/30.",
                    ),
                ),
                MicroDrill(
                  prompt = "A thin convex lens of focal length 20 cm is placed directly in contact with a thin concave lens of focal length 50 cm. What is the combined optical power and equivalent lens nature?",
                  options = listOf(
                    "+7.0 D (converging)",
                    "+3.0 D (converging)",
                    "−3.0 D (diverging)",
                    "+0.03 D (converging)",
                  ),
                  correctIndex = 1,
                  hint = "Convert both focal lengths to metres (+0.20 m and −0.50 m), then add P = P₁ + P₂.",
                  explanation = "P₁ = 1 / (+0.20 m) = +5.0 D; P₂ = 1 / (−0.50 m) = −2.0 D. Combined P = +5.0 + (−2.0) = +3.0 D (positive ⇒ converging, f_eq = +33.3 cm).",
                  optionExplanations =
                    listOf(
                      "Incorrect — forgets the negative sign on the concave lens (+5.0 + 2.0 = +7.0 D).",
                      "Correct — P = +5.0 D − 2.0 D = +3.0 D (net converging).",
                      "Incorrect — reverses signs (−5.0 + 2.0 = −3.0 D).",
                      "Incorrect — forgets to convert cm to metres (1/20 − 1/50 = +0.03 cm⁻¹ ≠ dioptres!).",
                    ),
                ),
              ),
          ),

          // ── CONCEPT BLOCK 7 ────────────────────────────────────────────────────────
          ConceptBlock(
            heading = "Human Eye, Vision Defects & Optical Instruments",
            explanation =
              "**The Human Eye vs A Lens Camera**: Both form a **real, inverted, diminished** image (the brain flips the retina image upright!).\n" +
                "• **Retina** ↔ Film / CMOS sensor (light-sensitive screen)\n" +
                "• **Iris & Pupil** ↔ Diaphragm & Aperture (controls amount of entering light)\n" +
                "• **Crystalline lens** ↔ Glass camera lens\n" +
                "• **Choroid (black layer)** ↔ Blackened interior box (absorbs stray light, prevents internal reflections)\n" +
                "• **Eyelid** ↔ Shutter (controls exposure)\n" +
                "• **KEY DIFFERENCE — Focusing**: The eye alters **focal length `f`** via ciliary muscles (**accommodation**), keeping lens-to-retina distance fixed; a camera has a **fixed `f`** and shifts **image distance `v`**! A normal human eye focuses cleanly from **Near Point `D = 25 cm`** to **Far Point `= ∞`**.\n\n" +
                "**Common Eye Defects & Corrective Lenses**:\n" +
                "1. **Myopia (Short-sightedness)**: Sees near clearly; distant objects blurry. *Cause*: eyeball too long OR eye lens too thick/short focal length → parallel distant rays converge **IN FRONT of the retina**. *Correction*: **Concave (diverging) lens** (`−D`) taking `u = ∞` to virtual image at patient's far point (`v = −d_far`) ⇒ **`f = −d_far`**!\n" +
                "2. **Hypermetropia (Long-sightedness)**: Sees distant objects clearly; close reading blurry. *Cause*: eyeball too short OR eye lens too weak/long focal length → near rays converge **BEHIND the retina**. *Correction*: **Convex (converging) lens** (`+D`) taking a book at `u = +25 cm` to virtual image at patient's near point (`v = −d_near`) ⇒ **`1 / f = 1/25 − 1/d_near`**!\n" +
                "3. **Presbyopia**: Age-related stiffening of eye lens & weak ciliary muscles (loses accommodation) → corrected with **bifocal / progressive lenses**.\n" +
                "4. **Astigmatism**: Cornea/lens has uneven curvature across perpendicular planes (vertical lines sharp while horizontal lines blur) → corrected with a **cylindrical lens**.\n\n" +
                "**Key Optical Instruments**:\n" +
                "• **Simple Microscope (Magnifying Glass)**: 1 convex lens (`u < f`) → virtual, erect, magnified image. `M = 1 + D/f` (image at near point `D = 25 cm`); `M = D/f` (relaxed eye at `∞`).\n" +
                "• **Compound Microscope**: two short-focal-length convex lenses (**`f_o < f_e`**). Objective (`f_o < u < 2f_o`) produces a real, inverted, magnified intermediate image; eyepiece acts as a magnifier giving a **virtual, inverted, hugely magnified** final image. Total `M = m_o × m_e`.\n" +
                "• **Astronomical Telescope** (in **normal adjustment**, final image at `∞` for relaxed eye): **LONG-`f` objective + SHORT-`f` eyepiece (`f_o > f_e`)**! Final image is virtual & inverted. **Angular magnification `M = f_o / f_e`**; **Distance between lenses (tube length) `L = f_o + f_e`**!\n" +
                "• **Slide Projector**: convex projection lens (`f < u < 2f`) casts a **real, magnified** image on a screen (slides are inserted **upside down** so the inverted screen image looks right-side up!). A concave reflector + condenser lenses illuminate the slide uniformly.",
            keyFormula = "\\text{Myopia: } f = -d_{\\text{far}} \\quad|\\quad \\text{Hyper: } \\frac{1}{f} = \\frac{1}{25} - \\frac{1}{d_{\\text{near}}} \\quad|\\quad \\text{Telescope: } M = \\frac{f_o}{f_e},\\; L = f_o + f_e",
            examTip =
              "Easy lens swap check: **Compound Microscope** = **TWO short-`f` lenses (`f_o < f_e`)**; **Astronomical Telescope** = **LONG `f_o` + SHORT `f_e` (`f_o ≫ f_e`)** so `M = f_o / f_e` is huge!",
            mechanismWhyHow =
              "Notice that corrective spectacles do NOT magically push rays onto the retina directly inside an eyeball diagram formula—they create a **virtual image** sitting precisely inside the patient's own clear-focus window (`d_far` for myopia, `d_near` for hypermetropia), so the patient's eye then focuses it effortlessly!",
            examIntelligence =
              "In hypermetropia calculations, remember the virtual image sits on the SAME side as the book, so **`v = −d_near`** (negative!). Plugging `+d_near` gives a wildly wrong focal length!",
            recap =
              "Eye accommodates by varying f (camera varies v). Myopia (in front of retina) → concave (f = −d_far). Hypermetropia (behind retina) → convex (1/f = 1/25 − 1/d_near). Astigmatism → cylindrical. Telescope (normal adj.): M = f_o/f_e, L = f_o + f_e.",
            keyDistinctions =
              listOf(
                "Myopia (short-sight: rays focus IN FRONT of retina → Concave lens) vs Hypermetropia (long-sight: BEHIND retina → Convex lens).",
                "Astigmatism (uneven cornea → Cylindrical lens) vs Presbyopia (aging weak ciliary muscles → Bifocal lens).",
                "Compound microscope (f_o < f_e, both short) vs Astronomical telescope (f_o ≫ f_e, long objective, L = f_o + f_e).",
                "Astronomical telescope (inverted final image) vs Terrestrial (upright via 3rd erecting lens) vs Galilean (upright via concave eyepiece, L = f_o − f_e).",
              ),
            examTestAngles =
              listOf(
                "Calculate focal length and dioptre power needed to correct myopia (given far point) or hypermetropia (given near point).",
                "Match each eye part (retina, iris, choroid, ciliary muscle) to its camera counterpart.",
                "Calculate angular magnification M = f_o / f_e and lens separation L = f_o + f_e of a telescope in normal adjustment.",
                "Identify why slides are placed upside down in a projector and state final image nature in a compound microscope.",
              ),
            microDrills =
              listOf(
                MicroDrill(
                  prompt = "A long-sighted (hypermetropic) student cannot clearly read text closer than 100 cm. What focal length and optical power of spectacle lens enables comfortable reading at the normal near point of 25 cm?",
                  options = listOf(
                    "f = −33.3 cm (−3.0 D, concave)",
                    "f = +20.0 cm (+5.0 D, convex)",
                    "f = +33.3 cm (+3.0 D, convex)",
                    "f = +100 cm (+1.0 D, convex)",
                  ),
                  correctIndex = 2,
                  hint = "Use u = +25 cm and virtual image v = −100 cm in 1/f = 1/u + 1/v.",
                  explanation = "1/f = 1/25 + 1/(−100) = (4 − 1)/100 = +3/100 cm⁻¹ ⇒ f = +100/3 = +33.3 cm (+0.333 m). Power P = 100 / f(cm) = +3.0 D (convex lens).",
                  optionExplanations =
                    listOf(
                      "Incorrect — concave lenses correct myopia (short-sight), NOT hypermetropia!",
                      "Incorrect — adds 1/25 + 1/100 = 5/100 = 1/20, forgetting that v = −100 cm is VIRTUAL!",
                      "Correct — 1/f = 1/25 − 1/100 = +3/100 ⇒ f = +33.3 cm and P = +3.0 D (convex).",
                      "Incorrect — ignores u = 25 cm and uses 1/100 directly.",
                    ),
                ),
                MicroDrill(
                  prompt = "An astronomical telescope in normal adjustment uses an objective lens of focal length 80 cm and an eyepiece of focal length 4.0 cm. What are its angular magnification M and lens separation L?",
                  options = listOf(
                    "M = 20, L = 76 cm",
                    "M = 20, L = 84 cm",
                    "M = 0.05, L = 84 cm",
                    "M = 320, L = 84 cm",
                  ),
                  correctIndex = 1,
                  hint = "In normal adjustment (final image at ∞): M = f_o / f_e and L = f_o + f_e.",
                  explanation = "Angular magnification M = f_o / f_e = 80 / 4.0 = 20. Separation (tube length) L = f_o + f_e = 80 + 4.0 = 84 cm.",
                  optionExplanations =
                    listOf(
                      "Incorrect — 80 − 4 = 76 cm applies to a Galilean telescope (concave eyepiece), not an astronomical telescope!",
                      "Correct — M = 80 / 4 = 20 and tube length L = 80 + 4 = 84 cm.",
                      "Incorrect — inverts the magnification ratio (f_e / f_o = 4 / 80 = 0.05).",
                      "Incorrect — multiplies f_o × f_e = 320 instead of dividing.",
                    ),
                ),
              ),
          ),
        ),
      workedExamples = PhysicsTopic11OpticsPractice.workedExamples,
      scenarios = PhysicsTopic11OpticsPractice.scenarios,
      misconceptions = PhysicsTopic11OpticsPractice.misconceptions,
      guidedPractice = PhysicsTopic11OpticsPractice.guidedPractice,
      masteryProject = PhysicsTopic11OpticsPractice.masteryProject,
      cheatSheet = PhysicsTopic11OpticsPractice.cheatSheet,
      labType = PracticalLabType.WAVE_OPTICS_BENCH,
      labBrief =
        "Explore all three interactive optics benches below: (1) Convex & Concave Thin Lens Ray Tracer (real vs virtual rays + dioptres), (2) Snell's Law & Total Internal Reflection (water/glass/diamond critical angles), and (3) Human Eye Defects Simulator (toggle corrective concave/convex spectacles live!).",
      exercises = PhysicsTopic11OpticsPractice.exercises,
    )
}
