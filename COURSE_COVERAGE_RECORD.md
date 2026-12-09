# MeritPrep 2.0 — Permanent Syllabus Coverage & Quality Record

This file tracks honest, verifiable compliance with the **MeritPrep 2.0 Permanent Course Development and Quality Standard** across all subjects and lessons.

> **Status Definitions**
> - `Verified (MP 2.0)`: All 6 pillars completed to full textbook-independent teaching depth; JAMB & WAEC syllabus objectives mapped with overlap vs board-specific treatment; immediate Concept Checks inside **every** concept section with per-option right/wrong explanations; progressively challenging worked examples; functional interactive Virtual Lab; verified Applied Project checks; expanded exam-style Quiz bank (zero fabricated official past-question claims); compiled and unit-tested.
> - `Legacy Baseline`: Pre-existing draft lesson in the repository. **Not** yet audited or upgraded to MeritPrep 2.0 depth; lacks complete per-section concept checks with per-option distractor rationales and/or full syllabus objective traceability.

---

## Global Summary (Last Updated: 2026-12-08)

| Subject | Track ID | Lessons in App | Verified (MP 2.0) | Legacy Baseline | Syllabus Status |
|---|---|---:|---:|---:|---|
| Physics | `physics` | 16 | **4** (`phys_01_units`, `phys_02_vectors`, `phys_03_kinematics`, `phys_04_newton_equilibrium`) | 12 | In Progress (Module 01 Complete!) |
| Mathematics | `mathematics` | 15 | 0 | 15 | Pending |
| Chemistry | `chemistry` | 15 | 0 | 15 | Pending |
| Biology | `biology` | 15 | 0 | 15 | Pending |
| Use of English | `english` | 15 | 0 | 15 | Pending |
| Economics | `economics` | 10 | 0 | 10 | Pending |
| Government | `government` | 10 | 0 | 10 | Pending |
| **Total** | **7 subjects** | **96** | **4** | **92** | **4 / 96 Verified** |

**Current Verified Resume Point for `CONTINUE`:**
- **Last Completed:** `phys_04_newton_equilibrium` — *Newton's Laws, Momentum, Friction & Equilibrium* (Physics, Module 01 — Module 01 4/4 Complete!)
- **Next Scheduled:** `phys_05_work_machines` — *Work, Energy, Power & Simple Machines* (Physics, Module 02)

*(When the user provides a specific subject, textbook, or PDF source, prioritize that subject/source and mark source-derived vs supplementary explanations explicitly.)*

---

## Quality Gate Checklist (Applied Before Marking Any Lesson `Verified (MP 2.0)`)

1. Explicit `SyllabusAlignment` mapping JAMB objectives, WAEC objectives, overlap, JAMB-specific focus, WAEC theory/practical focus, and verified reference sources.
2. Complete beginner-to-exam teaching depth in `concepts`: definitions, principles/mechanisms, multi-stage breakdowns, equations/conversions, `keyDistinctions` (classifications/exceptions), misconceptions, and `examTestAngles`.
3. Immediate Concept Check (`MicroDrill`) attached to **every** concept block (zero unassessed concept blocks, zero duplicate drills).
4. Per-option distractor rationales (`optionExplanations` matching `options.size`) on every Concept Check and Mastery Quiz item explaining why the correct answer is right **and** why each alternative is wrong.
5. Honest examination labeling: original questions labeled `JAMB UTME-Style Practice` / `WAEC WASSCE-Style Practice` / `NECO SSCE-Style Practice` — never falsely claimed as verbatim official past questions and never assigned fake future years.
6. Progressively challenging `workedExamples` (distinguishing JAMB rapid method vs WAEC Paper 2 M1/A1 method marks) + 3-hint `GuidedPracticeTask`.
7. Meaningful interactive `Virtual Lab` (visual Canvas + manipulable variables + hypothesis protocol + 3 seeded gamified rounds + verified HTTPS external portals).
8. Authentic `Applied Project` with workflow, rubric, 3 bespoke multi-step verification tasks, and gated model solution.
9. Expanded `exercises` quiz bank covering recall, numerical calculation, interpretation/diagram, error/practical, and higher-order synthesis.
10. Automated verification in `CurriculumAndSpeechFormatTest` + passing `:app:testDebugUnitTest` + passing `compile_applet`.

---

## Subject-by-Subject Lesson Register

### 1. Physics (`physics` — 16 Lessons)
- [x] **`phys_01_units`** — *SI Units, Precision Tools, Errors & Dimensions* — **Verified (MP 2.0)**
  - *JAMB Alignment:* Sec. 1 (Measurements and Units): length, area, volume, mass, weight, time, fundamental/derived quantities, metric prefixes, instruments & least counts, errors & significant figures, dimensions.
  - *WAEC Alignment:* Sec. I (Concepts of Matter / Fundamental & Derived Quantities, Measurement of Length/Mass/Weight/Time/Volume, Errors, Precision vs Accuracy, Dimensional Analysis) + Paper 3 Practical scale-reading & decimal-place tabulation.
  - *Implemented:* 7 comprehensive concept blocks (`keyDistinctions` + `examTestAngles`), 13 non-repeating inline Concept Checks with per-option right/wrong rationales, 5 progressively graded worked examples, 3-hint guided practice, 4 real-world scenarios, 4 misconceptions, upgraded dual-instrument **Canvas Micrometer + Vernier Caliper Virtual Lab** (with closed-jaw zero-error toggle & SI standard-form conversion), Kano conductor QC applied project (3 bespoke checks), 12 original exam-style Mastery Quiz questions with per-option rationales & `VERNIER_MICROMETER_SCALE` diagram items.
- [x] **`phys_02_vectors`** — *Scalars, Vectors & Force Resolution* — **Verified (MP 2.0)**
  - *JAMB Alignment:* Sec. 2 (Scalars, Vectors & Relative Velocity): scalar vs vector classification, graphical/analytical resultant addition, subtraction & velocity change, orthogonal/inclined-plane resolution, component summation, relative velocity, river crossing, crosswinds, equilibrant & Lami's theorem.
  - *WAEC Alignment:* Sec. I (Scalars & Vectors, Representation, Triangle/Parallelogram/Polygon Laws, Resolution, Concurrent Equilibrium) + Paper 3 Force-Board Practical verification & parallax precautions.
  - *Implemented:* 7 comprehensive concept blocks (`keyDistinctions` + `examTestAngles`), 13 non-repeating inline Concept Checks with per-option right/wrong rationales, 5 progressively graded worked examples (incl. Q2 bearing & Lami verification), 3-hint drone crosswind guided practice, 4 Nigerian real-world scenarios, 4 misconceptions, upgraded **3-mode interactive Canvas Vector Lab** (*Parallelogram + Equilibrant, Orthogonal Resolution with Horizontal/Vertical axis toggle, River Crossing shortest-time vs shortest-path*), Apapa port crane-sling safety audit project (3 bespoke checks), 12 original exam-style Mastery Quiz questions (fake 2024/2025 years removed) with per-option rationales & `BEARING_COMPASS_TRIANGLE` diagram item.
- [x] **`phys_03_kinematics`** — *Motion Graphs, SUVAT Equations & Projectiles* — **Verified (MP 2.0)**
  - *JAMB Alignment:* Sec. 3 (Motion, Equations of Motion & Projectiles): types/causes of motion, average speed (harmonic mean), s–t/v–t/a–t graphs, SUVAT & n-th second distance, stopping distance & pursuit, vertical free fall, horizontal & oblique projectiles, complementary angles & R_max = 4H.
  - *WAEC Alignment:* Sec. I (Rectilinear Acceleration, Free Fall & Projectiles) + Paper 3 Ticker-Tape Timer & Free-Fall `h vs t²` (`g = 2 × slope`) determination.
  - *Implemented:* 7 comprehensive concept blocks (`keyDistinctions` + `examTestAngles`), 14 non-repeating inline Concept Checks with per-option right/wrong rationales, 5 progressively graded worked examples (trapezium, pursuit, cliff quadratic, horizontal relief drop, full oblique synthesis), 3-hint shot-put guided practice, 4 Nigerian scenarios, 4 misconceptions, upgraded **3-mode interactive Canvas Kinematics Lab** (*Oblique Projectile + complementary angle overlay, 3-stage v–t Trapezium area/slope lab, simultaneous Cliff Drop strobe test*), Kogi school-zone braking & airdrop project (3 bespoke checks), 12 original exam-style Mastery Quiz questions (fake 2024/2025 years removed) with per-option rationales & `PROJECTILE_TRAJECTORY` diagram item.
- [x] **`phys_04_newton_equilibrium`** — *Newton's Laws, Momentum, Friction & Equilibrium* — **Verified (MP 2.0)**
  - *JAMB Alignment:* Sec. 2.4–2.6 (Dynamics, Linear Momentum, Solid Friction & Equilibrium): contact vs field forces, inertia, F = ma = Δp/t, rebound impulse & F–t graphs, apparent weight in lifts, 3rd-law action–reaction pairs, Atwood pulleys, elastic vs inelastic collisions, recoil & rockets, static (self-adjusting)/limiting/kinetic friction, inclined planes (tan θ_c = μ_s), moments, couples, uniform/two-support beams, tipping limits, C.G. & stability.
  - *WAEC Alignment:* Sec. I (Forces, Momentum Conservation, Friction, Moments, Centre of Gravity & Stability) + Paper 3 knife-edge uniform metre-rule practical (`d vs 1/m`, `M_r = S/a`) & irregular lamina plumb-line experiment.
  - *Implemented:* 7 comprehensive concept blocks (`keyDistinctions` + `examTestAngles`), 14 non-repeating inline Concept Checks with per-option right/wrong rationales, 5 progressively graded worked examples (rebound impulse/F–t area, lift & Atwood pulley, head-on collision + K.E. loss, rough inclined plane, overhanging two-support tipping beam), 3-hint metre-rule guided practice, 4 Nigerian scenarios, 4 misconceptions, upgraded **3-mode interactive Canvas Dynamics & Equilibrium Lab** (*Uniform 100 cm Metre-Rule with rule weight toggle & auto-balance, 1D Inelastic vs Elastic Collision Bench tracking p & K.E., Rough Inclined Plane FBD with critical angle of repose*), Onitsha timber-bridge & crash-barrier project (3 bespoke checks), 12 original exam-style Mastery Quiz questions (fake 2024/2025 years removed) with per-option rationales & new `MOMENTS_BEAM_BALANCE` vector diagram schematic.
- [ ] `phys_05_work_machines` — Legacy Baseline *(Next up on `CONTINUE`)*
- [ ] `phys_06_shm_circular` — Legacy Baseline
- [ ] `phys_07_fluids_elasticity` — Legacy Baseline
- [ ] `phys_08_heat_expansion` — Legacy Baseline
- [ ] `phys_09_calorimetry_heat_transfer` — Legacy Baseline
- [ ] `phys_10_waves_sound` — Legacy Baseline
- [ ] `phys_11_optics_lenses` — Legacy Baseline
- [ ] `phys_12_electrostatics_capacitors` — Legacy Baseline
- [ ] `phys_13_circuits_emf` — Legacy Baseline
- [ ] `phys_14_em_ac` — Legacy Baseline
- [ ] `phys_15_quantum_electronics` — Legacy Baseline
- [ ] `phys_16_nuclear` — Legacy Baseline

*(Additional syllabus gap note to audit during Physics sequence: verify complete treatment of Molecular/Kinetic Theory & Gas Laws, Magnetism & Earth's Magnetic Field, Electrolysis/Conduction through Liquids & Gases, Introductory Electronics/Semiconductors/Logic Gates, and Solar Collectors/Fibre Optics against latest JAMB/WAEC syllabuses.)*

### 2. Mathematics (`mathematics` — 15 Lessons)
- [ ] `math_01_bases_modular` through `math_15_statistics` — Legacy Baseline (0/15 Verified)

### 3. Chemistry (`chemistry` — 15 Lessons)
- [ ] `chem_01_separation_kinetic` through `chem_15_qualitative_nuclear` — Legacy Baseline (0/15 Verified)

### 4. Biology (`biology` — 15 Lessons)
- [ ] `bio_01_diversity_microscopy` through `bio_15_microbes_vectors_conservation` — Legacy Baseline (0/15 Verified)

### 5. Use of English (`english` — 15 Lessons)
- [ ] `eng_01_parts_affixes` through `eng_15_comprehension_essay` — Legacy Baseline (0/15 Verified)

### 6. Economics (`economics` — 10 Lessons)
- [ ] `eco_01_scarcity_ppc` through `eco_10_growth_development` — Legacy Baseline (0/10 Verified)

### 7. Government (`government` — 10 Lessons)
- [ ] `gov_01_power_authority_state` through `gov_10_foreign_policy_ecowas_un` — Legacy Baseline (0/10 Verified)

---

## Global Integrity Note (Original vs Official Past Questions)
- All in-app objective and theory items are **original exam-style practice questions** written to mirror JAMB UTME, WAEC WASSCE, and NECO SSCE syllabus demands and difficulty tiers.
- UI badges render `JAMB UTME-Style Practice`, `WAEC WASSCE-Style Practice`, and `NECO SSCE-Style Practice` without claiming verbatim official past-paper attribution.
- Legacy `"past-question"` phrasing in `metadata.json` description and empty-pool status messages has been replaced with accurate exam-style wording.
