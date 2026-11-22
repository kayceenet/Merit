package com.example.data.curriculum

/**
 * Syllabus-exhaustive concept extensions for remaining Biology (12), English (13), Economics (8),
 * and Government (8) lessons so all 96/96 curriculum topics provide full JAMB/WAEC/NECO coverage.
 */
object TopicExhaustiveSectionsPart3 {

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
      // --- REMAINING BIOLOGY (12) ---
      "bio_01_diversity_microscopy" to listOf(
        block(
          "Diagnostic Invertebrate Phyla, Chordate Classes & Electron Resolution",
          "Animal classification separates Arthropoda (jointed limbs, chitin exoskeleton: Insects 3 body parts + 6 legs; Arachnids 2 parts + 8 legs; Crustaceans; Myriapods) from Mollusca (muscular foot, calcareous shell) and Annelida (metametric ring segments with chaetae). Electron microscopes substitute short-wavelength electron beams for light, reaching resolution ~0.2 nm to reveal ribosomes and membrane ultrastructure.",
          "\\text{Magnification} = \\frac{\\text{Drawing Length}}{\\text{Actual Specimen Size}}   |   1\\text{ mm} = 1000\\;\\mu\\text{m}",
          "Distinguish Insects (3 pairs of legs, compound eyes, wings) immediately from Spiders/Scorpions (Arachnids: 4 pairs of legs, zero antennae, simple eyes).",
          "Shorter de Broglie electron wavelength resolves two tiny adjacent ribosomes that blur together under longer optical photons.",
          "WAEC Paper 3 specimens regularly feature earthworms, locusts, prawns, or tilapia scales testing phylum and class adaptations.",
          "Count legs and body divisions for Arthropods; keep unit conversions (mm → μm) consistent.",
          "Which Arthropod class has two main body divisions (cephalothorax + abdomen), four pairs of walking legs, and NO antennae?",
          listOf("Insecta", "Arachnida", "Crustacea", "Diplopoda"),
          1,
          "Spiders and ticks belong to this 8-legged class.",
          "Arachnids possess 4 pairs of legs (8 legs), fused cephalothorax + abdomen, and no antennae.",
        )
      ),
      "bio_02_cells_osmosis" to listOf(
        block(
          "Specialized Tissues, Cell Organ Systems & Active Transport Pumps",
          "Multicellular organisms organize identical specialized cells into Tissues (xylem, blood, epithelium), tissues into Organs (leaf, heart, kidney), and organs into Systems. Unlike passive diffusion or osmosis down concentration gradients, Active Transport consumes mitochondrial ATP to pump root nitrate ions or nerve sodium-potassium ions uphill against steeper concentration gradients.",
          "\\text{Cell} \\rightarrow \\text{Tissue} \\rightarrow \\text{Organ} \\rightarrow \\text{Organ System} \\rightarrow \\text{Organism}",
          "Poisons like cyanide halt mitochondrial ATP synthesis, shutting down active mineral ion uptake instantly while passive diffusion continues.",
          "Root hair cells pack dense mitochondria specifically to drive continuous active transport of soil NO₃⁻ and Mg²⁺ ions.",
          "JAMB tests recognizing which structure belongs to the Organ level (Onion bulb, Hydra? Note: Hydra is organism; Heart/Leaf/Kidney = Organ; Blood/Xylem = Tissue).",
          "Active transport burns ATP uphill; classify single-organ structures cleanly from tissues.",
          "Which biological structure represents the TISSUE level of organization rather than an organ?",
          listOf("Kidney", "Leaf", "Xylem", "Hydra"),
          2,
          "Look for similar cells working together rather than multiple distinct tissues forming one structure.",
          "Xylem and blood are specialized Tissues; kidney and leaf are Organs; Hydra is a complete Organism.",
        )
      ),
      "bio_03_photosynthesis_respiration_enzymes" to listOf(
        block(
          "Leaf Cross-Section Adaptations, Stomata & Respiratory Quotient",
          "A dicot leaf blade maximizes photosynthesis through thin laminar light exposure, waxy cuticle waterproofing, transparent upper epidermis, tightly packed columnar palisade mesophyll packed with chloroplasts, and airy spongy mesophyll channels opening through guard-cell regulated stomata. Aerobic respiration burns hexose completely (RQ = CO₂/O₂ = 1.0), whereas anaerobic lactic acid/ethanol yields only 2 ATP.",
          "\\text{RQ} = \\frac{\\text{Moles CO}_2 \\text{ produced}}{\\text{Moles O}_2 \\text{ consumed}}   |   \\text{Carbohydrate RQ} = 1.0",
          "Testing a green leaf for starch boils it first in water (kills cells/softens), then in warm ethanol (water bath—never direct flame!) to strip green chlorophyll before iodine.",
          "Stomata swell open during daylight when guard cells pump K⁺ ions actively inward and absorb water by osmosis along uneven thick inner walls.",
          "WAEC Paper 2 checks boiling leaf in ethanol inside a water bath rather than directly over a Bunsen flame because alcohol is flammable.",
          "Palisade cells capture light; ethanol water bath removes chlorophyll safely before Iodine starch test.",
          "Why is a leaf boiled inside a tube of ethanol placed in a beaker of hot water rather than directly over a Bunsen flame during a starch test?",
          listOf("Ethanol is highly flammable and boils at 78°C", "Direct flame turns starch blue immediately", "Water evaporates starch out of leaves", "Iodine requires freezing"),
          0,
          "Ethanol catches fire easily near naked flames.",
          "Indirect hot water bath safely warms ethanol above 78°C without igniting alcohol vapour.",
        )
      ),
      "bio_05_transport_circulation" to listOf(
        block(
          "Blood Clotting Cascade, Lymphatic Drainage & Transpiration Factors",
          "At torn capillaries, damaged platelets release thromboplastin, converting soluble plasma prothrombin (with Ca²⁺ and Vitamin K) into thrombin, which polymerizes fibrinogen into an insoluble fibrin mesh trapping blood cells. Meanwhile, excess tissue fluid drains into blind-ended lymph vessels (lacteals and lymph nodes) returning filtered lymph to subclavian veins. In plants, transpiration pull rises faster under bright light, low humidity, warmth, and wind.",
          "\\text{Prothrombin} \\xrightarrow{\\text{Ca}^{2+},\\; \\text{Thromboplastin}} \\text{Thrombin} \\;\\;\\Longrightarrow\\;\\; \\text{Fibrinogen} \\rightarrow \\text{Insoluble Fibrin Clot}",
          "A Potometer actually measures rate of water UPTAKE by a cut leafy shoot—closely approximating transpiration loss because >95% evaporates through stomata.",
          "Cohesion-tension H-bonding holds continuous water columns unbroken inside narrow lignified xylem vessels from root to leaf.",
          "JAMB links Vitamin K deficiency to slow blood clotting and tests how humid polythene bags drop potometer bubble speed.",
          "Fibrinogen → Fibrin seals wounds; Lymph drains tissue fluid; Potometer tracks water uptake/transpiration.",
          "Which plasma protein converts into an insoluble fibrous mesh to trap red blood cells during clotting?",
          listOf("Haemoglobin", "Fibrinogen (forming Fibrin)", "Albumin", "Insulin"),
          1,
          "Look for the soluble precursor ending in '-ogen'.",
          "Soluble plasma fibrinogen converts into insoluble fibrin threads.",
        )
      ),
      "bio_06_respiration_excretion" to listOf(
        block(
          "Liver Deamination, Homeostasis Feedback & Plant Excretory By-Products",
          "Beyond purifying blood of urea in the kidneys, the mammalian liver regulates amino acid levels via Deamination (converting excess amino NH₂ groups into harmless Urea for kidney excretion and carbon skeletons to glycogen), detoxifies alcohol/drugs, stores iron/vitamins A/D, and produces bile. Plants excrete oxygen, CO₂, water vapour through stomata, and store harmless tannins, resins, and calcium oxalate crystals inside shed bark/leaves.",
          "\\text{Amino Acid} \\xrightarrow{\\text{Liver Deamination}} \\text{Ammonia} \\xrightarrow{\\text{Ornithine Cycle}} \\text{Urea CO(NH}_2)_2",
          "Unlike animals, plants recycle most nitrogenous wastes internally and excrete gaseous O₂/CO₂ plus stored bark tannins slowly without dedicated excretory kidneys.",
          "Counter-current exchange inside fish gill lamellae keeps water O₂ slightly higher than blood O₂ across the full capillary length, extracting >80% dissolved O₂.",
          "WAEC Paper 2 tests labeling Hepatic Portal Vein (brings absorbed nutrients from ileum directly to Liver) vs Renal Artery.",
          "Liver deaminates excess protein to urea; Hepatic Portal Vein links gut to liver; fish gills use counter-current flow.",
          "Through which blood vessel do absorbed glucose and amino acids travel straight from small intestine villi to the liver?",
          listOf("Renal Vein", "Pulmonary Artery", "Hepatic Portal Vein", "Dorsal Aorta"),
          2,
          "Connects digestive capillary bed to hepatic sinusoids.",
          "The Hepatic Portal Vein transports nutrient-rich gut blood directly into the liver.",
        )
      ),
      "bio_07_nervous_eye_ear" to listOf(
        block(
          "Action Potential, Synaptic Neurotransmitters & Cochlear Hearing Mechanics",
          "Nerve impulses travel along myelinated axons via rapid saltatory sodium-potassium depolarization jumps. Across microscopic synaptic clefts, electrical signals trigger presynaptic vesicles to release chemical neurotransmitters (e.g., acetylcholine) diffusing onto postsynaptic receptors—enforcing strict one-way transmission. In the inner ear, the snail-shaped Cochlea transduces fluid vibrations into auditory nerve signals while Semicircular Canals sense rotational balance.",
          "\\text{Sound Path}: \\text{Pinna} \\rightarrow \\text{Eardrum} \\rightarrow \\text{Ossicles (MIS)} \\rightarrow \\text{Oval Window} \\rightarrow \\text{Cochlea}",
          "The Eustachian tube connects middle ear to pharynx solely to equalize air pressure across the eardrum during altitude shifts—it plays zero role in amplifying sound.",
          "Three ossicles (Malleus, Incus, Stapes) leverage small oval-window area to amplify mechanical vibration force ~20× into cochlear fluid.",
          "JAMB tests distinguishing cones (bright colour vision, packed at fovea/yellow spot) from rods (dim monochrome rhodopsin vision).",
          "Synapses enforce one-way chemical firing; Cochlea = hearing; Semicircular canals = balance; Fovea = sharp colour.",
          "Which photoreceptor cells packed densely at the fovea centralis enable sharp daylight colour vision?",
          listOf("Rods", "Cones", "Bipolar cells", "Blind spot ganglion cells"),
          1,
          "Think 'C' for Colour.",
          "Cones resolve fine detail and red/green/blue wavelengths in bright daylight.",
        )
      ),
      "bio_08_hormones_skeleton_tropisms" to listOf(
        block(
          "Axial & Appendicular Skeleton, Joint Mechanics & Tropism Bioassays",
          "The human skeleton divides into Axial (skull, vertebral column—7 cervical, 12 thoracic, 5 lumbar, 5 fused sacral, 4 coccyx—plus ribs/sternum) and Appendicular (pectoral/pelvic girdles and limbs). Synovial joints reduce friction via hyaline articular cartilage and lubricating synovial fluid. Auxin (IAA) accumulates on the dark side of shoots (stimulating cell elongation toward light) yet inhibits elongation on the lower side of roots (driving positive geotropism downward).",
          "\\text{Vertebral Count}: C_7\\; T_{12}\\; L_5\\; S_5\\; Co_4   |   \\text{Biceps Contracts (Flexor)} \\leftrightarrow \\text{Triceps Relaxes}",
          "Check vertebra identification quickly: Atlas lacks centrum and nods yes; Axis carries the Odontoid peg for turning no; Thoracic bears a long backward-sloping neural spine for ribs.",
          "Same auxin concentration triggers opposing cell-wall loosening in stem vs root tissues due to differing sensitivity thresholds.",
          "WAEC Paper 3 tests identifying Atlas, Axis, Thoracic, and Lumbar vertebrae specimens alongside synovial elbow flexion.",
          "Atlas = nods yes; Axis = odontoid pivot; Lumbar = massive centrum; Auxin speeds stem growth but slows roots.",
          "Which cervical vertebra features an upward Odontoid peg that pivots inside the Atlas ring to let the head shake 'No'?",
          listOf("Atlas", "Axis", "Thoracic vertebra", "Lumbar vertebra"),
          1,
          "Second cervical vertebra acting as rotational pivot.",
          "The Axis carries the odontoid process upon which the Atlas rotates.",
        )
      ),
      "bio_09_reproduction_plants_humans" to listOf(
        block(
          "Seed Dispersal Mechanisms, Germination Physiology & Mammalian Placenta",
          "Seeds disperse to curb parent-offspring crowding via explosive dehiscence (cowpea pod), winged samaras/parachutes (tridax pappus, cotton), hooked burrs (Desmodium sticking to fur), buoyant fibrous husks (coconut), or fleshy edible pericarps (mango). Germination breaks dormancy under Water (activates enzymes), Oxygen (aerobic ATP), and Warmth—distinguishing epigeal cotyledon emergence (cowpea) from hypogeal underground cotyledons (maize).",
          "\\text{Epigeal (Cotyledons rise)}:\\text{ Cowpea, Castor}   \\quad|\\quad   \\text{Hypogeal (Stay below)}:\\text{ Maize, Pea}",
          "Light is NOT universally required for germination—most buried seeds germinate in total dark so long as moisture, oxygen, and suitable temperature exist.",
          "Water uptake swells the seed coat, activating amylase and protease enzymes to hydrolyse insoluble endosperm reserves into soluble glucose and amino acids.",
          "JAMB tests matching seed/fruit morphology (hairy pappus, wing, hook, explosive pod) directly to its dispersal agent.",
          "Germination needs Water + O₂ + Warmth; Maize is hypogeal while Cowpea is epigeal; Placenta diffuses without blood mixing.",
          "Which seed exhibits EPIGEAL germination where the hypocotyl hooks upward, pulling cotyledons above the soil surface?",
          listOf("Maize grain", "Cowpea / Groundnut", "Oil palm nut", "Coconut"),
          1,
          "Dicot legumes lift their two greening cotyledons into sunlight.",
          "Cowpea and castor oil elongate their hypocotyl to lift cotyledons above ground (epigeal).",
        )
      ),
      "bio_11_dna_variation_evolution" to listOf(
        block(
          "Genetic Engineering, Chromosome Mutations & Convergent vs Divergent Evolution",
          "Point mutations swap single DNA bases (e.g., GAG → GTG turning glutamic acid into valine in sickle-cell HbS), whereas chromosomal mutations alter chromosome structure or count (Down syndrome Trisomy-21). Homologous structures (pentadactyl limbs across bat wing, whale flipper, human arm) reveal Divergent evolution from a shared ancestor, whereas Analogous wings (butterfly vs bird) illustrate Convergent evolution toward similar flight demands.",
          "\\text{Homologous} = \\text{Same Origin, Divergent Function}   |   \\text{Analogous} = \\text{Different Origin, Convergent Function}",
          "Discontinuous variation (ABO blood groups, tongue rolling) yields discrete bars shaped strictly by genes; Continuous variation (height, yield) forms bell curves shaped by polygenes plus environment.",
          "Plasmid restriction-enzyme splicing transfers human insulin genes into E. coli bacteria for scalable recombinant therapeutic production.",
          "WAEC tests matching fossil stratigraphy, vestigial structures (human appendix, coccyx), and comparative pentadactyl anatomy cleanly.",
          "Point vs chromosome mutations; Homologous = shared ancestor; Discontinuous = discrete genetic traits.",
          "The pentadactyl forelimb bones shared by a bat wing, whale flipper, and human hand provide evolutionary evidence of:",
          listOf("Analogous convergent evolution", "Homologous divergent evolution from a common ancestor", "Lamarckian acquired traits", "Instantaneous abiotic mutation"),
          1,
          "Same underlying bone plan adapted for different environments.",
          "Shared skeletal anatomy modified across niches demonstrates homologous divergent evolution.",
        )
      ),
      "bio_13_biomes_adaptations" to listOf(
        block(
          "Behavioral Adaptations, Mimicry/Camouflage & Animal Osmoregulation",
          "Organisms survive extreme savanna heat or aquatic salinity via structural, physiological, and behavioural adaptations: desert kangaroo rats burrow nocturnally and excrete dry uric acid/concentrated urine; chameleons alter chromatophores for camouflage; harmless hoverflies adopt wasp striping (Batesian mimicry). Freshwater Amoeba use pulsing contractile vacuoles to expel continuous osmotic water inflow, whereas marine fishes drink seawater and excrete excess salt across gills.",
          "\\text{Freshwater Protozoa}: \\text{Contractile Vacuole} \\;(\\text{Expels Excess Hypotonic Water})",
          "Notice marine Amoeba lack active contractile vacuoles because surrounding seawater stays roughly isotonic with cytoplasm.",
          "Counter-current cooling in nasal turbinates and nocturnal burrowing cut evaporative water loss without draining ATP.",
          "JAMB compares aestivation (dry-season dormancy in mudfish/snails) cleanly against winter hibernation in temperate mammals.",
          "Freshwater amoeba pump water with contractile vacuoles; aestivation survives dry summer heat; desert kidneys conserve H₂O.",
          "Why does a freshwater Amoeba continually pulsate its contractile vacuole whereas a marine Amoeba barely uses one?",
          listOf(
            "Endosmosis continuously forces hypotonic pond water inward, requiring active expulsion",
            "It stores digestive enzymes for starch",
            "Freshwater lacks dissolved oxygen",
            "It drives pseudopodial locomotion directly",
          ),
          0,
          "Freshwater is dilute (hypotonic) relative to cytoplasm.",
          "Without continuous contractile vacuole expulsion, osmotic water entry would burst freshwater Amoeba.",
        )
      ),
      "bio_14_cycles_soil" to listOf(
        block(
          "Soil Profile Horizons, Mineral Conservation & Carbon-Water Balance",
          "Mature soil builds downward from Topsoil Horizon A (dark humus, dense root/earthworm activity), through Subsoil Horizon B (leached clay/iron minerals), Weathered Bedrock C, down to Solid Parent Rock D. Soil pH acidity drops under excess ammonium leaching and is corrected by agricultural slaked lime (Ca(OH)₂) or limestone. Burning fossil fuels and deforestation disrupt Carbon sink equilibrium, amplifying atmospheric CO₂ warming.",
          "\\%\\text{Soil Water} = \\frac{M_{\\text{fresh}} - M_{110^\\circ\\text{C}}}{M_{\\text{fresh}}}\\times 100\\%   |   \\%\\text{Humus} = \\frac{M_{\\text{dry}} - M_{\\text{ignited}}}{M_{\\text{dry}}}\\times 100\\%",
          "Heating soil at 105–110°C evaporates water cleanly without burning dark organic humus; strong red-hot crucible ignition burns off humus afterward.",
          "Earthworms aerate clay soils via burrows, drag surface leaf litter downward, and neutralize soil pH with calciferous casts.",
          "WAEC Paper 3 calculates percentage water, percentage air, and percentage humus mass changes directly from lab heating data.",
          "110°C dries water; red heat burns humus; Lime corrects acid soil; Carbon sinks balance deforestation.",
          "Heating 50 g of oven-dried sandy loam strongly inside an open crucible until glowing red drops its weight to 44 g. Calculate humus percentage.",
          listOf("6%", "12%", "15%", "88%"),
          1,
          "(50 − 44) / 50 × 100%.",
          "6 g humus burnt out of 50 g dry soil = 12%.",
        )
      ),
      "bio_15_microbes_vectors_conservation" to listOf(
        block(
          "Water Purification Biology, Immunity Specificity & Genetic Conservation",
          "Sewage oxidation ponds harness aerobic saprophytic bacteria and green algae: algae release O₂ via photosynthesis while bacteria oxidize organic waste without foul anaerobic methane. Active immunity builds long-lived memory B/T lymphocytes after infection or harmless antigen vaccines; Passive immunity injects pre-formed antibodies (maternal colostrum or anti-tetanus serum) giving instant short-lived defence without memory cells.",
          "\\text{Active Immunity}: \\text{Vaccination/Infection (Slow, Long Memory)} \\;|\\; \\text{Passive}: \\text{Antiserum/Breastmilk (Instant, Short)}",
          "Preserve endangered wildlife inside strict In-situ Game Reserves (Yankari, Kainji Lake, Okomu) and Ex-situ Seed/Gene Banks while enforcing closed hunting seasons.",
          "Booster vaccine doses trigger an amplified secondary immune response where memory B-cells divide rapidly before pathogens multiply.",
          "JAMB contrasts communicable bacterial diseases (Cholera: Vibrio cholerae; Tuberculosis; Typhoid) against viral (Polio, Measles, HIV) and protozoan (Malaria, Trypanosomiasis) infections.",
          "Active = memory cells + vaccine; Passive = instant ready antibodies; Algae+Bacteria clean aerobic sewage.",
          "Newborns receive instant short-term protection against infections through maternal colostrum antibodies. This exemplifies:",
          listOf("Artificial active immunity", "Natural passive immunity", "Cell-mediated autoimmune response", "Antibiotic prophylaxis"),
          1,
          "Ready-made antibodies transferred naturally without baby's immune cells producing them.",
          "Maternal antibodies via placenta or breastmilk represent natural passive immunity.",
        )
      ),

      // --- REMAINING ENGLISH (13) ---
      "eng_01_parts_affixes" to listOf(
        block(
          "Gerunds vs Participles, Inflectional Suffixes & Compound Countables",
          "A '-ing' verbal functioning as a noun is a Gerund ('Reading boosts comprehension'), whereas functioning as a modifier or progressive verb is a Participle ('The reading lamp', 'She is reading'). Compound nouns pluralize strictly their grammatical headword: 'passers-by', 'commanders-in-chief', 'fathers-in-law'—never the trailing preposition or modifier.",
          "\\text{Possessive Gerund Modifier}: \\text{Excuse } \\underline{\\text{my}} \\text{ coming late (Possessive pronoun before Gerund)}",
          "Use possessive pronouns ('my, his, their, Ngozi's') before gerund phrases ('I objected to HIS arriving late'), not object pronouns ('him') in formal WAEC usage.",
          "Adding derivational suffixes alters grammatical class (-ize → verb, -ment → noun, -ous → adjective) while inflectional '-s/-ed/-ing' preserves base word class.",
          "JAMB tests compound noun plurals ('mothers-in-law', 'editors-in-chief') and singular-form abstract nouns ('equipment', 'cutlery', 'stationery').",
          "Pluralize the head noun in compounds; place possessive determiners before gerunds.",
          "Select the standard plural form of 'step-brother' and 'commander-in-chief':",
          listOf("steps-brother; commanders-in-chiefs", "step-brothers; commanders-in-chief", "steps-brothers; commander-in-chiefs", "step-brother's; commanders-in-chief"),
          1,
          "Pluralize the core noun headword only.",
          "'brother' and 'commander' are the headwords: step-brothers, commanders-in-chief.",
        )
      ),
      "eng_02_clauses_functions" to listOf(
        block(
          "Non-Finite Phrases, Appositive Clauses & Nominalization Shifts",
          "A Clause always carries a finite verb showing tense/number agreement ('because he left early'), whereas a Phrase lacks any finite verb ('having left early', 'on the wooden desk'). Noun clauses also function in Apposition to an abstract noun ('The rumour THAT THE BRIDGE COLLAPSED proved false'), remaining replaceable cleanly with the noun without modifying it restrictively like an adjectival relative clause.",
          "\\text{Clause} = \\text{Subject} + \\text{Finite Verb}   \\quad|\\quad   \\text{Phrase} = \\text{No Finite Tense Verb}",
          "Test 'that'-clauses carefully: if 'which' can replace 'that' and refers back to an antecedent noun ('the car THAT hit the pole'), it is Adjectival; if 'that' introduces a complete fact explaining 'rumour/news/belief', it is a Noun Clause in Apposition.",
          "Nominalization compacts sprawling verb clauses into concise noun heads, strengthening academic summary precision.",
          "WAEC Paper 2 Comprehension regularly places an appositive or subject Noun Clause in underlined grammatical-function questions.",
          "Verify a finite verb before naming any Clause; distinguish Relative 'which/that' from Appositive 'that + full statement'.",
          "In 'The belief THAT HARD WORK PAYS motivated the finalist', identify the underlined structure:",
          listOf("Adjectival clause qualifying 'belief'", "Noun clause in apposition to 'the belief'", "Adverbial clause of reason", "Prepositional phrase"),
          1,
          "'that' cannot be replaced by 'which' here—it states the content OF the belief.",
          "A noun clause in apposition restates the content of the preceding abstract noun.",
        )
      ),
      "eng_04_tenses_conditionals" to listOf(
        block(
          "Mixed Conditionals, Future-in-the-Past & Bare Causative Patterns",
          "English sequence-of-tenses pairs past main reporting verbs ('He said / promised') with past modals ('would / could / might'), while Mixed Conditionals blend a past unreal cause with a present consequence ('If she had saved carefully [Type 3], she would own a clinic today [Type 2]'). Causative 'have/make/let someone DO' takes the bare infinitive, whereas 'get/force someone TO DO' requires 'to'.",
          "\\text{Mixed Unreal}: \\text{If } + \\text{had } V_3,\\; \\text{would } + V_1 \\text{ (now)}   \\quad|\\quad   \\text{Make/Let} + \\text{Object} + \\text{Bare } V_1",
          "Distinguish 'hardly had ... WHEN' and 'no sooner had ... THAN'—never swap 'when' and 'than' across these negative-inversion correlatives.",
          "Inversion after fronted 'Scarcely / Hardly / No sooner' triggers auxiliary-before-subject order ('No sooner had the bell rung than...').",
          "JAMB Structure tests 'No sooner ... than' vs 'Hardly ... when' and causative 'made us wait' annually.",
          "No sooner → than; Hardly/Scarcely → when; Make/Let take bare infinitives in active voice.",
          "Choose the accurate completion: 'No sooner had the invigilator entered the hall ___ the candidates fell silent.'",
          listOf("when", "than", "before", "that"),
          1,
          "Look at the comparative correlative '-er' in 'sooner'.",
          "'No sooner' pairs strictly with 'than'; 'Hardly/Scarcely' pair with 'when'.",
        )
      ),
      "eng_05_subjunctive_passive" to listOf(
        block(
          "Mandative Subjunctive Triggers & Reporting Exclamations/Commands",
          "Verbs and adjectives of recommendation or urgency ('insist, demand, suggest, propose, vital, essential + that') trigger the Mandative Subjunctive—using the bare uninflected base verb regardless of singular subject ('It is vital that he ATTEND'). When converting imperative commands into indirect speech, use 'ordered/advised/begged + Object + (not) TO-infinitive'.",
          "\\text{Suggest/Insist that } + \\text{Subject} + \\text{Base } V_1\\;(\\text{or should } + V_1)",
          "Never insert 'should' alongside another finite tense inflection—pick cleanly between bare subjunctive ('that she resign') or modal ('that she should resign').",
          "Direct exclamation marks convert into reported declarative nouns/adverbs ('She exclaimed with delight that...').",
          "JAMB tests distinguishing 'I wish I HAD studied' (past regret → had + V₃) from 'I wish I WERE taller' (present unreal → simple past/were).",
          "Mandative 'that' takes bare V₁; past wishes take 'had + V₃'; commands take 'told X to + V₁'.",
          "Choose the correct formal sentence: 'The Board of Governors insisted that the bursar ___ the audit immediately.'",
          listOf("submits", "submit", "submitted", "will submit"),
          1,
          "Mandative subjunctive after 'insisted that' requires bare base verb.",
          "Formal English retains base verb 'submit' after verbs of demand/insistence.",
        )
      ),
      "eng_06_concord" to listOf(
        block(
          "Fractions, Percentages, Collective Nouns & 'More Than One' Concord",
          "Expressions of fraction, percentage, or quantifier ('Half of, Some of, Two-thirds of, None of') take their verb number from the noun inside the 'of'-phrase ('Two-thirds of the CAKE IS gone' vs 'Two-thirds of the EGGS ARE cracked'). Collective nouns ('Committee, Jury, Family') take singular verbs when acting as one united body, yet plural verbs when individuals act separately ('The committee are divided in their opinions'). Counter-intuitively, 'More than one candidate' ALWAYS takes a singular verb ('More than one candidate HAS failed').",
          "\\text{Fraction of } [\\text{Noun}] \\implies \\text{Verb matches } [\\text{Noun}]   \\quad|\\quad   \\text{More than one } + \\text{Singular Verb}",
          "Keep fixed sums of money, distance, and time singular when treated as a single unit ('Five million naira IS enough'; 'Three hours IS too long').",
          "Plural pronouns inside 'their opinions' immediately signal individual division inside a collective noun.",
          "WAEC concord sections pair fraction-of-noun concord with single-unit time/distance/money traps cleanly.",
          "Match fractions to the 'of'-noun; treat single sums/distances as singular; 'More than one' takes singular.",
          "Select the accurate verb: 'Fifty percent of the confiscated rice ___ been distributed to flood victims.'",
          listOf("have", "has", "were", "are"),
          1,
          "'rice' inside 'of the confiscated rice' is uncountable singular.",
          "Because 'rice' is an uncountable mass noun, 'Fifty percent of the rice' takes singular 'has'.",
        )
      ),
      "eng_07_tags_punctuation" to listOf(
        block(
          "Compound Sentences, Colon vs Semicolon & Dash/Hyphen Precision",
          "Use a Hyphen to fuse compound modifiers sitting directly BEFORE a noun ('a well-written essay', 'a ten-year-old bridge'), yet omit the hyphen when placed predicatively after a linking verb ('The essay was well written'). Use a Colon solely after a complete independent clause to announce a list or explanation—never place a colon directly between a verb/preposition and its objects ('Her subjects are: Physics...' is wrong!).",
          "\\text{Pre-noun}: \\text{a ten-year plan}   \\quad|\\quad   \\text{Colon Rule}: \\text{Complete Clause} : \\text{List}",
          "Never use plural '-s' on hyphenated measure adjectives before a noun ('a five-man committee', 'a twenty-page booklet', NOT 'five-men').",
          "Consistent pairing of inverted commas, commas around non-restrictive appositives, and clean apostrophes guards WAEC Paper 2 Mechanical Accuracy marks.",
          "WAEC penalizes placing a colon right after 'such as:' or 'are:' and breaking singular hyphenated adjectives.",
          "Singular units inside pre-noun hyphens ('a five-man panel'); never interrupt verb-object with a colon.",
          "Which phrase shows accurate hyphenation and number agreement?",
          listOf("a three-hours delay", "a three-hour delay", "a three hour's delay", "three-hours's delay"),
          1,
          "Hyphenated measure modifiers before a noun drop plural '-s'.",
          "'a three-hour delay' acts as a single pre-modifying compound adjective.",
        )
      ),
      "eng_08_synonyms_antonyms" to listOf(
        block(
          "Semantic Gradation, Latin/Greek Roots & Register Polarity",
          "Strong lexical choices separate close synonyms by connotation and degree: 'frugal' carries positive prudent thrift whereas 'stingy/miserly' carries negative hoarding; 'notorious' means famously bad whereas 'renowned/eminent' means honourably famous. Dissecting roots ('bene-' good, 'mal-' bad, 'ambi-' both, 'equi-' equal, 'omni-' all, 'pseudo-' false) narrows unknown JAMB vocabulary rapidly.",
          "\\text{Root Audit}: \\text{Bene (good)} \\;|\\; \\text{Mal (bad)} \\;|\\; \\text{Ambi (both)} \\;|\\; \\text{Cred (believe)}",
          "Check structural contrast signals inside antonym sentences ('Rather than staying OBSTINATE, the union leader grew ___' flips negative to positive).",
          "Positive/negative polarity alignment eliminates 2–3 wrong JAMB options within seconds.",
          "WAEC & JAMB test distinguishing 'notorious/infamous' from 'famous', and 'incredible' (unbelievable) from 'credulous' (gullible).",
          "Match positive vs negative connotation alongside word class when picking synonyms or antonyms.",
          "OPPOSITE in meaning: 'Unlike his PARSIMONIOUS uncle, Kunle was ___ toward community charities.'",
          listOf("frugal", "generous", "miserly", "reluctant"),
          1,
          "Parsimonious = extremely stingy/unwilling to spend.",
          "Generous directly contrasts parsimonious.",
        )
      ),
      "eng_09_idioms_phrasal_verbs" to listOf(
        block(
          "Three-Word Phrasal Verbs, Fixed Similes & Formal Nigerian-Exam Idioms",
          "Three-word phrasal verbs ('look down on', 'put up with', 'make away with', 'do away with', 'come up with', 'stand up for') act as unbreakable units whose final preposition keeps objects after it ('put up with it'). Classic UTME idioms require recognizing figurative origins: 'cut one's coat according to one's cloth' (live within means), 'beat about the bush' (evade the issue), 'take the bull by the horns' (confront fearlessly).",
          "\\text{Verb} + \\text{Adverb} + \\text{Preposition} + \\text{Object} \\;(\\text{e.g., 'put up with noise'})",
          "Watch deceptive twins: 'break out' (start suddenly like fire/disease) vs 'break down' (fail/collapse) vs 'break in' (enter forcibly/interrupt).",
          "Distinguish idiomatic particle meanings by picturing core directional shift ('off' = cancellation/separation; 'through' = completion/survival).",
          "JAMB repeats phrasal twins 'called off' (cancelled), 'called on' (visited), 'put off' (postponed), 'turned down' (rejected).",
          "Keep 3-word phrasal verbs together; trace directional particle meaning cleanly.",
          "Select the accurate meaning: 'The villagers had to PUT UP WITH the noisy generator until grid power returned.'",
          listOf("repair immediately", "tolerate patiently", "switch off angrily", "export abroad"),
          1,
          "'put up with' expresses enduring an inconvenience.",
          "To put up with means to tolerate or endure something unpleasant.",
        )
      ),
      "eng_10_prepositions_confusables" to listOf(
        block(
          "Prepositional Verb Twins & Zero-Preposition Nigerian Traps",
          "Many verbs change meaning completely with preposition shifts: 'agree TO a proposal' vs 'agree WITH a person' vs 'agree ON a price'; 'die OF malaria' (disease) vs 'die FROM an injury/overwork' (external cause); 'angry WITH a person' vs 'angry AT/ABOUT a situation'. Strictly reject non-standard prepositions after transitive verbs: 'order food' (not order for), 'advocate reform' (not advocate for), 'request help' (not request for).",
          "\\text{Agree WITH person / TO plan}   \\quad|\\quad   \\text{Die OF disease / FROM wound}",
          "Test 'advocate' and 'request': as VERBS they take direct objects without 'for', whereas as NOUNS ('a request FOR help') they welcome 'for'.",
          "Categorizing 'agree/angry/die' pairings prevents mix-ups under rapid CBT timing.",
          "JAMB tests 'disappointed IN someone / AT an outcome', 'indebted TO', 'indifferent TO', and 'culpable OF' consistently.",
          "Verbs 'discuss, comprise, order, request' omit extra prepositions; 'agree WITH person / TO plan'.",
          "Choose the standard prepositional pairing: 'Several passengers died ___ smoke inhalation while escaping the blaze.'",
          listOf("of", "from", "with", "by"),
          1,
          "External accidents, wounds, and poisoning take 'from' rather than internal illness 'of'.",
          "'die from' pairs with external causes like wounds or smoke inhalation ('die of' pairs with diseases).",
        )
      ),
      "eng_11_registers_cloze" to listOf(
        block(
          "Aviation, Maritime, Judiciary & Agricultural Cloze Precision",
          "Cloze passages test interconnected collocation networks across specialized professions: Aviation (cockpit, altimeter, runway, fuselage, turbulence, airworthiness); Judiciary (litigation, plaintiff, defendant, cross-examine, acquittal, subpoena); Agriculture (arable, fallow, irrigation, fungicide, yield, husbandry). Grammar ties (preposition immediately after the gap, singular/plural determiner before the gap) eliminate half the options before checking field sense.",
          "\\text{Cloze Strategy}: \\text{Check Grammar Fit (POS/Tense)} \\;\\times\\; \\text{Domain Register Collocation}",
          "When two options match the field, check the word right AFTER the blank (e.g., if 'to' follows the blank, 'acquitted' fails because you are acquitted OF a charge, whereas 'sentenced' takes TO).",
          "Combining local syntactic cue inspection with domain vocabulary doubles cloze speed and accuracy.",
          "WAEC & JAMB test Courtroom, Hospital, Printing/Publishing, Stock Exchange, and Maritime registers.",
          "Match both grammatical collar words (prepositions, tense) and domain terminology simultaneously.",
          "In a banking cloze passage: 'Before approving the NGN 20M loan, the credit officer demanded land deeds as ____.' Select the best register word:",
          listOf("dividends", "collateral", "remittance", "tariff"),
          1,
          "Asset pledged as security against loan default.",
          "Collateral designates property pledged to secure repayment of a bank loan.",
        )
      ),
      "eng_12_vowels_diphthongs" to listOf(
        block(
          "Triphthongs, Nasalized & Schwa /ə/ Mastery in Unstressed Syllables",
          "English diphthongs glide smoothly inside one syllable (/eɪ, aɪ, ɔɪ, əʊ, aʊ, ɪə, eə, ʊə/), while adding central /ə/ creates triphthongs ('fire' /faɪə/, 'power' /paʊə/). In multi-syllable words, unstressed prefixes and suffixes reduce cleanly to neutral Schwa /ə/ ('a-BOUT' /əˈbaʊt/, 'DOC-tor' /ˈdɒktə/, 'FA-mous' /ˈfeɪməs/) rather than pronouncing full spelling vowels.",
          "\\text{Key IPA Contrast}: \\;/\\text{eə}/\\; (\\text{bear, heir, there}) \\;\\neq\\; /\\text{ɪə}/\\; (\\text{beer, here, weird})",
          "Watch 'ea' traps carefully: /iː/ ('seat, meat'), /e/ ('head, bread, weapon'), /eɪ/ ('great, break, steak'), and /ɪə/ ('hear, tear noun').",
          "Phonemic contrast pairs expose spelling interference common across regional English accents.",
          "WAEC Test of Orals tests 15 vowel-rhyme questions grouping 'heir/there/care' (/eə/) vs 'here/mere/pier' (/ɪə/).",
          "Judge vowel matches strictly by spoken IPA glide, never spelling; watch 'ea' 4-way splits.",
          "Which word contains the exact SAME vowel sound as the 'ea' in 'STEAK' (/eɪ/)?",
          listOf("weak", "bread", "great", "beard"),
          2,
          "Pick the rare 'ea' pronounced like 'day/late' /eɪ/.",
          "Steak, great, and break share diphthong /eɪ/ (weak = /iː/, bread = /e/, beard = /ɪə/).",
        )
      ),
      "eng_13_consonants_silent" to listOf(
        block(
          "Consonant Allomorphs (-s/-es), Affricates /tʃ, dʒ/ & Velar Nasal /ŋ/",
          "Third-person/plural '-s/-es' mirrors past '-ed' voicing assimilation: voiceless stems take /s/ ('cats, laughs, books'), voiced stems/vowels take /z/ ('dogs, boys, goes'), and sibilant roots (/s, z, ʃ, ʒ, tʃ, dʒ/) add syllable /ɪz/ ('buses, judges, washes'). Distinguish velar nasal /ŋ/ ('sing, anchor, tongue') without pronouncing a final hard /g/ except inside medial clusters ('finger' /ˈfɪŋɡə/ vs 'singer' /ˈsɪŋə/).",
          "\\text{-s Endings}: \\text{Voiceless}\\rightarrow /s/ \\;|\\; \\text{Voiced}\\rightarrow /z/ \\;|\\; \\text{Sibilant}\\rightarrow /ɪz/",
          "Remember '-ch-' varies by word origin: English native /tʃ/ ('church, watch'), French /ʃ/ ('machine, chef, champagne'), Greek scholarly /k/ ('chemist, chaos, stomach, monarch').",
          "Recognizing Greek vs French consonant borrowings resolves JAMB consonant-match traps reliably.",
          "WAEC Orals tests /tʃ/ vs /ʃ/ vs /k/ in 'ch' words alongside voiced /ʒ/ ('measure, treasure, beige, vision').",
          "Assimilate -s/-ed to stem voicing; split 'ch' into /tʃ/, /ʃ/, /k/; spot /ʒ/ in '-sure/-sion'.",
          "Which word has 'ch' pronounced /ʃ/ (as in 'shoe') rather than /tʃ/ or /k/?",
          listOf("chemist", "chapter", "brochure", "stomach"),
          2,
          "Look for the French loanword.",
          "'brochure' uses /ʃ/; chapter uses /tʃ/; chemist and stomach use /k/.",
        )
      ),
      "eng_14_stress_rhyme" to listOf(
        block(
          "Polysyllabic Suffix Shifts, Compound Nouns & Consonant-Vowel Linking Rhymes",
          "Compound Nouns carry primary stress on their FIRST element ('BLACKboard, FOOTball, POSTman, HOTdog'), whereas Compound Adjectives or Phrasal Verbs stress the SECOND ('well-KNOWN, clear-CUT, break DOWN'). Final '-ee, -eer, -ique, -esque' suffixes pull primary stress directly onto the final suffix syllable itself ('refer-EE, engin-EER, un-IQUE, pictur-ESQUE').",
          "\\text{Suffix Magnet}: -ee/-eer/-ique/-esque \\;(\\text{Final}) \\;|\\; -ic/-tion/-ian \\;(\\text{2nd last}) \\;|\\; -ty/-gy/-phy \\;(\\text{3rd last})",
          "For Rhyme questions in Test of Orals, match strictly from the LAST STRESSED VOWEL onward through final consonants—ignore silent prefixes or orthography ('wrestle / pestle' or 'queue / blue').",
          "Counting backward from the end of multisyllabic words handles 95% of WAEC/JAMB stress tables predictably.",
          "JAMB tests compound noun stress vs phrasal verb stress alongside final-stressed '-ee/-eer' words.",
          "Compound nouns stress 1st part; '-ee/-eer' stress final syllable; rhymes match from final stressed vowel.",
          "Which word carries primary stress on its FINAL syllable?",
          listOf("CAR-pen-ter", "e-co-NO-mic", "ref-e-REE", "de-MO-cra-cy"),
          2,
          "'-ee' acts as an end-stress suffix magnet.",
          "Words ending in '-ee' (referee, employee, trainee) take primary stress on the final syllable.",
        )
      ),

      // --- REMAINING ECONOMICS (8) ---
      "eco_01_scarcity_ppc" to listOf(
        block(
          "Positive vs Normative Economics & Opportunity Cost Concavity",
          "Positive economics states testable factual relationships ('Raising fuel excise raises transport fares') verified or refuted against real data, whereas Normative economics expresses value judgments containing 'ought / should / fair' ('Government should subsidize fuel'). Along a concave bowed-outward PPC, Opportunity Cost rises steadily per additional unit because land and skilled machinery specialize imperfectly between goods.",
          "\\text{Concave PPC}: \\text{Increasing MRT} \\quad|\\quad \\text{Straight-Line PPC}: \\text{Constant MRT}",
          "Spot normative questions quickly via value words like 'ought, should, equitable, desirable'.",
          "Specialized fertile alluvial soil converts inefficiently to chip manufacturing, accelerating sacrifice per extra chip along the PPC.",
          "JAMB distinguishes Positive descriptive economics from Normative prescriptive policy advice.",
          "Positive = testable fact; Normative = value 'should'; concave PPC shows rising opportunity cost.",
          "Which statement represents NORMATIVE economics rather than positive analysis?",
          listOf(
            "Inflation rose to 28% year-on-year in June",
            "Raising minimum wage increases small-shop payroll costs",
            "The government ought to cap electricity tariffs for low-income households",
            "A 10% fall in petrol supply increased pump prices",
          ),
          2,
          "Look for value prescription words ('ought / should').",
          "'ought to cap' expresses a moral/policy value judgment rather than an objective testable fact.",
        )
      ),
      "eco_03_supply_equilibrium" to listOf(
        block(
          "Price Elasticity of Supply (PES), Time Horizon & Minimum Wage Impacts",
          "Price Elasticity of Supply measures seller responsiveness (%ΔQs / %ΔP). Because factories cannot add machines overnight, Momentary/Market-period supply is near perfectly inelastic (vertical), Short-run supply stretches moderately via overtime shifts, and Long-run supply turns highly elastic as new plants enter. Minimum Price Floors above equilibrium (such as statutory minimum wages or agricultural price supports) create persistent excess supply (unemployment or unsold grain surpluses) unless government buys the surplus.",
          "\\text{PES} = \\frac{\\%\\Delta Q_s}{\\%\\Delta P} > 0   \\quad|\\quad   \\text{Binding Floor } P_{\\text{min}} > P_e \\implies Q_s > Q_d\\text{ (Surplus)}",
          "Agricultural perishables (fresh tomatoes) have inelastic short-run supply due to seasonal biological lag times.",
          "Storage warehousing and spare industrial capacity elevate PES by smoothing rapid output scaling.",
          "WAEC contrasts minimum floor surplus vs maximum ceiling rationing, black markets, and queues cleanly.",
          "Longer time horizon raises PES; binding price floors sit above P_e and generate surpluses.",
          "A government fixes a statutory Minimum Price Floor STRICTLY ABOVE current market equilibrium price Pe for cocoa. What market outcome follows?",
          listOf("Chronic excess demand (shortage)", "Excess supply (unsold cocoa surplus)", "Black market undercutting to zero", "Immediate supply curve disappearance"),
          1,
          "At higher forced price, farmers grow more while buyers demand less.",
          "Price above Pe makes Qs > Qd, leaving a surplus unless bought into buffer stocks.",
        )
      ),
      "eco_04_production_division" to listOf(
        block(
          "Malthusian Theory, Dependency Ratio & Localization of Industries",
          "Thomas Malthus warned that unchecked population grows geometrically (1, 2, 4, 8) while agricultural food grows arithmetically (1, 2, 3, 4), checked by famine/war (positive checks) or moral restraint (preventive checks), though modern green technology shifted food curves upward. Localization of Industries clusters related factories in industrial estates (e.g., Aba footwear, Nnewi auto parts) for skilled labour pools and shared power/transport, risking localized congestion if over-concentrated.",
          "\\text{Dependency Ratio} = \\frac{\\text{Pop } (<15) + \\text{Pop } (>64)}{\\text{Working Pop } (15\\text{–}64)} \\times 100\\%",
          "Separate internal Economies of Scale (enjoyed when ONE firm grows larger) from External Economies (enjoyed by ALL firms inside a concentrated industrial zone).",
          "High youth dependency ratios shift national spending toward schools and healthcare rather than industrial capital formation.",
          "WAEC compares Optimum Population (maximum per-capita income) against Under-population and Over-population cleanly.",
          "Optimum population maximizes output per head; Localization builds industrial clusters.",
          "Which industrial benefit is an EXTERNAL economy of scale gained by clustering auto-parts firms inside Nnewi?",
          listOf(
            "One giant firm hiring an in-house chief accountant",
            "Shared specialized repair workshops, feeder roads, and skilled apprentice pools across all cluster firms",
            "Internal automated assembly conveyor belt inside one factory",
            "Single-firm quantity bulk discount on its own tin cans",
          ),
          1,
          "External economies originate outside any single firm from regional concentration.",
          "Shared feeder services and regional labour pools reduce unit costs across every firm in the industrial cluster.",
        )
      ),
      "eco_05_costs_revenue" to listOf(
        block(
          "Long-Run Average Cost Envelope & Diseconomies of Scale",
          "In the long run ALL inputs (including factory land and machinery) turn variable, forming a smooth U-shaped Long-Run Average Cost (LRAC) envelope. Initially LRAC falls due to technical/managerial economies of scale, hits Minimum Efficient Scale at its flat base, and later slopes upward from Diseconomies of Scale (bureaucratic red tape, delayed decision chains, worker alienation). Also distinguish Accounting Profit (TR − Explicit outlays) from Economic Profit (TR − Explicit − Implicit opportunity costs).",
          "\\text{Economic Profit} = \\text{Total Revenue} - (\\text{Explicit Costs} + \\text{Implicit Opportunity Costs})",
          "Zero Economic Profit equals 'Normal Profit'—meaning the owner already earns as much as their next-best alternative job/capital use.",
          "Communication friction across excessive management layers turns Marginal Cost upward even in huge conglomerates.",
          "JAMB distinguishes explicit out-of-pocket wages/rent from implicit forgone owner salary or self-owned building rent.",
          "LRAC slopes down (economies) then up (diseconomies); Normal profit means zero economic profit.",
          "An entrepreneur earns NGN 1.2M accounting profit running a bakery in her own shop, skipping a NGN 1.2M salaried job offer elsewhere. Calculate her Economic Profit.",
          listOf("NGN 2.4M", "NGN 1.2M", "NGN 0 (Normal Profit)", "−NGN 1.2M"),
          2,
          "Subtract implicit foregone salary from accounting profit.",
          "1.2M − 1.2M = 0 Economic Profit (exact Normal Profit).",
        )
      ),
      "eco_07_national_income_multiplier" to listOf(
        block(
          "Three National Income Methods, Circular Flow Leakages & Injections",
          "National Income measures identical aggregate activity via three equivalent methods: Output (sum of Value Added across agriculture/industry/services to dodge double-counting), Income (Wages + Rent + Interest + Profit, excluding transfers), and Expenditure (C + I + G + X − M). In the Circular Flow of Income, equilibrium holds when total Injections (Investment I + Government Spending G + Exports X) match total Withdrawals/Leakages (Savings S + Taxes T + Imports M).",
          "\\text{Macro Equilibrium}: S + T + M = I + G + X   \\quad|\\quad   \\text{GNP} = \\text{GDP} + \\text{NFIA}",
          "Value Added equals Output Sales minus Intermediate Raw Material purchases at each production stage, eliminating flour-vs-bread double counting cleanly.",
          "When Leakages (S + T + M) exceed Injections (I + G + X), aggregate inventories pile up and national income contracts until savings shrink back to balance.",
          "WAEC Paper 2 checks converting Market Price GDP to Factor Cost (subtract Indirect Taxes, add Subsidies).",
          "Value Added prevents double-counting; S + T + M = I + G + X marks circular equilibrium; Factor Cost subtracts indirect taxes + adds subsidies.",
          "To convert National Income at Market Prices into National Income at Factor Cost, which adjustment is required?",
          listOf(
            "Add indirect taxes and subtract subsidies",
            "Subtract indirect taxes and add subsidies",
            "Add depreciation twice",
            "Multiply by population",
          ),
          1,
          "Indirect taxes inflate shop prices above factor earnings while subsidies lower them.",
          "Factor Cost = Market Price − Indirect Taxes + Subsidies.",
        )
      ),
      "eco_08_money_banking_inflation" to listOf(
        block(
          "Commercial vs Merchant/Development Banks, Liquidity Preference & Stock Exchange",
          "Unlike retail Commercial Banks (accept demand deposits, process cheques, issue short-term working loans), Development Banks (BOI, Bank of Agriculture) extend long-term concessionary capital for industry and farming, while the Stock Exchange (NGX) trades secondary corporate shares and government bonds to mobilize long-run equity. Keynes classified three Motives for Holding Cash: Transactions, Precautionary, and interest-sensitive Speculative Liquidity Preference.",
          "M = M_1 + M_2 \\quad|\\quad \\text{Real Wage} = \\frac{\\text{Nominal Wage}}{\\text{Price Index}}\\times 100",
          "Recall Stock Exchange deals strictly in second-hand existing shares/debentures (Primary vs Secondary Capital Market), whereas Money Market trades short-term bills (< 1 year).",
          "Higher nominal bond interest rates raise the opportunity cost of holding idle cash, shrinking Speculative cash balances.",
          "JAMB pairs Capital Market instruments (Equities, Long-term Bonds) against Money Market instruments (Treasury Bills, Commercial Paper).",
          "Money market < 1 yr bills; Capital market = long shares/bonds; Speculative cash falls as interest rises.",
          "Which financial institution trades long-term corporate shares and government bonds (> 1 year maturity) rather than short-term 91-day treasury bills?",
          listOf("Capital Market (Stock Exchange)", "Money Market", "Bureau de Change", "Microfinance Deposit Box"),
          0,
          "Matches long-term industrial capital formation.",
          "The Capital Market (Stock Exchange) channels long-term equity and debt securities.",
        )
      ),
      "eco_09_intl_trade_bop" to listOf(
        block(
          "Tariffs vs Quotas, Customs Unions (ECOWAS) & Fixed vs Floating FX",
          "Protectionist tools restrict imports through Tariffs (ad valorem or specific border taxes generating fiscal revenue) or Quotas (strict physical import ceilings yielding higher profit rents to licensed importers without state tax revenue). Economic integration progresses through Free Trade Area (internal tariffs zero) → Customs Union (common external tariff) → Common Market (free labour/capital mobility) → Economic Union (shared currency/monetary harmonization). Devaluation cures trade deficits only when Marshall-Lerner |PED_exports + PED_imports| > 1.",
          "\\text{Integration Ladder}: \\text{Free Trade Area} \\rightarrow \\text{Customs Union} \\rightarrow \\text{Common Market} \\rightarrow \\text{Economic Union}",
          "Notice Tariffs earn government customs revenue while Quotas cap import volume rigidly even if foreign producers slash prices.",
          "Cheaper domestic currency lowers foreign-currency export prices and lifts import prices, switching spending toward domestic substitutes when elasticities are strong.",
          "WAEC essays examine Balance of Payments disequilibria remedies: export diversification, tight credit, import substitution, and exchange realignment.",
          "Customs Union adds common external tariffs; Tariffs raise revenue while Quotas fix volume; Marshall-Lerner needs elastic trade.",
          "Which economic integration stage eliminates internal member tariffs AND enforces a unified Common External Tariff against non-members?",
          listOf("Free Trade Area", "Customs Union", "Bilateral Barter", "Preferential Port"),
          1,
          "Adds shared external tariff wall around zero-internal-tariff trade.",
          "A Customs Union pairs internal free trade with a Common External Tariff (CET).",
        )
      ),
      "eco_10_growth_development" to listOf(
        block(
          "Economic Planning Horizons, Petroleum Diversification & Debt Management",
          "Developing economies utilize Rolling, Annual, and Perspective National Plans to coordinate infrastructure, agricultural extension, and human capital against resource constraints. Over-reliance on a single export commodity (Dutch Disease from crude oil booms) squeezes non-oil manufacturing and exposes national budgets to global price shocks—requiring Sovereign Wealth stabilization funds, local refining value-addition, and agro-industrial diversification.",
          "\\text{Balanced Diversification} = \\text{Agro-Processing} + \\text{Power/Logistics} + \\text{Vocational Human Capital}",
          "Distinguish Fiscal Policy (Government budgets, taxes, deficits) executed by the Finance Ministry from Monetary Policy (MPR, OMO, CRR) executed by the Central Bank (CBN).",
          "Volatile commodity export earnings create pro-cyclical boom-bust deficits unless stabilized through sovereign reserve buffers and broad VAT/income tax bases.",
          "WAEC Paper 2 essays ask candidates to explain reasons why Nigerian agriculture still underperforms and outline structural diversification policies.",
          "Contrast Finance Ministry fiscal policy vs CBN monetary policy; broaden non-oil productivity and sovereign reserves.",
          "Why does heavy dependence on single-commodity crude oil export destabilize annual national budgets ('Dutch Disease')?",
          listOf(
            "Global oil price volatility swings fiscal revenue sharply and exchange-rate inflows crowd out non-oil farming/manufacturing",
            "Oil exports eliminate domestic imports completely",
            "Crude oil reduces human literacy automatically",
            "Agricultural output increases whenever global oil collapses",
          ),
          0,
          "Link commodity price shocks and currency appreciation to squeezed local manufacturing.",
          "Oil revenue volatility plus exchange appreciation crowds out agriculture and manufacturing competitiveness.",
        )
      ),

      // --- REMAINING GOVERNMENT (8) ---
      "gov_01_power_authority_state" to listOf(
        block(
          "Fascism, Totalitarianism, Feudalism & Confederal State Links",
          "Comparing political systems separates Constitutional Democracy (rule of law, multi-party alternation) from Totalitarianism (total ideological state absorption of media, faith, and economy), Fascism (ultranationalist dictatorial glorification), Feudalism (medieval hierarchy trading landed fiefs for military vassalage), and Confederations (loose league of sovereign states retaining central veto and exit rights, weak center). Modern Nigeria is a Federal Republic where states cannot unilaterally secede.",
          "\\text{Confederation}: \\text{Sovereign Members + Weak Center}   \\quad|\\quad   \\text{Federation}: \\text{Shared Sovereignty + Strong Center}",
          "Remember Power relies on sanction/coercion; Authority relies on rightful position; Influence relies on persuasion without formal sanction.",
          "Retention of sovereign veto power by member states explains why historical confederations often proved unstable during fiscal crises.",
          "JAMB tests comparing Unitary centralization (Britain, Ghana) vs Federal multi-tier power division (Nigeria, USA) vs Confederation.",
          "Federation shares constitutional sovereignty; Confederation leaves members sovereign; Feudalism = land-for-loyalty.",
          "In which system do component member states retain full sovereignty and the legal right to withdraw, leaving the central authority weak?",
          listOf("Unitary State", "Federal Republic", "Confederation", "Parliamentary Monarchy"),
          2,
          "Component units stay sovereign over a loose treaty union.",
          "A Confederation preserves member-state sovereignty with a weak coordinating center.",
        )
      ),
      "gov_02_constitutions_rule_law" to listOf(
        block(
          "Human Rights Limitations, Citizenship Acquisition & Fundamental Duties",
          "Under Nigeria's 1999 Constitution (Chapter III & IV), Citizenship is acquired by Birth (parent/grandparent indigenous to a Nigerian community), Registration (non-Nigerian spouse/Nigerian diaspora link meeting residency/oath rules), or Naturalization (foreigner completing long residency, good character, local integration, Presidential certificate). Fundamental Human Rights (Life, Liberty, Fair Hearing, Expression, Association) may be restricted lawfully during declared States of Emergency, court imprisonment, public health quarantine, or defamation laws.",
          "\\text{Nigerian Citizenship Modes}: \\text{Birth} \\;|\\; \\text{Registration} \\;|\\; \\text{Naturalization}",
          "Naturalized citizens (unlike citizens by Birth) can forfeit citizenship upon conviction for treason/serious crime within 7 years or active disloyalty.",
          "Balancing individual civil liberties against public security requires narrow judicial scrutiny under 'reasonably justifiable in a democratic society'.",
          "WAEC Paper 2 tests distinguishing Birth citizenship immunity against deportation from revocable Registration/Naturalization.",
          "Citizenship: Birth/Registration/Naturalization; Rights carry emergency, public health, and court-sentence limits.",
          "Which method of acquiring Nigerian citizenship CANNOT ordinarily be revoked by administrative decree?",
          listOf("Citizenship by Birth", "Citizenship by Naturalization", "Citizenship by Registration", "Honorary diplomatic visa"),
          0,
          "Rooted in parentage or indigenous ancestry inside Nigeria.",
          "Citizenship by Birth cannot be involuntarily deprived under Section 30 of the 1999 Constitution.",
        )
      ),
      "gov_03_organs_checks_balances" to listOf(
        block(
          "Bicameral vs Unicameral Legislatures, Delegated Legislation & Bills",
          "Nigerian federalism employs a Bicameral National Assembly: House of Representatives (360 population-weighted seats) plus Senate (109 seats: 3 per state + 1 FCT protecting smaller states). Bills progress through First Reading (title), Second Reading (general policy debate), Committee Stage (clause-by-clause scrutiny), Report Stage, Third Reading (final passage), Second Chamber concurrence, and Presidential Assent. Delegated Legislation empowers Ministers/Agencies to issue technical bye-laws/regulations under enabling Acts, supervised by Parliament and Judicial ultra-vires review.",
          "\\text{Bill Sequence}: 1\\text{st} \\rightarrow 2\\text{nd (Debate)} \\rightarrow \\text{Committee} \\rightarrow \\text{Report} \\rightarrow 3\\text{rd} \\rightarrow \\text{Assent}",
          "Notice Money/Appropriation Bills originate strictly from the Executive budget and go through House/Senate finance committees.",
          "Delegated legislation handles fast local emergencies and technical aviation/pharmacy regulations without paralyzing Parliament's timetable.",
          "JAMB tests the exact legislative bill stage where clause-by-clause amendments occur (Committee Stage) vs Second Reading debate.",
          "Senate balances equal state voices (3/state); Committee stage amends clauses; ultra vires curbs delegated abuse.",
          "At which parliamentary stage is a proposed legislative bill examined and amended clause-by-clause?",
          listOf("First Reading", "Second Reading", "Committee Stage", "Presidential Assent"),
          2,
          "Occurs right after general principle debate passes Second Reading.",
          "Standing committees scrutinize and amend every individual clause during Committee Stage.",
        )
      ),
      "gov_05_electoral_parties_opinion" to listOf(
        block(
          "Party Systems, Franchise Restrictions & Pressure Group Tactics",
          "Party systems classify as Zero-Party (military/non-partisan councils), One-Party (state monopoly), Two-Party (USA/UK classic alternation), or Multi-Party (broad coalition politics). Universal Adult Suffrage grants voting rights at age 18 irrespective of gender, wealth, or tribe, excluding minors, unpardoned convicts, non-citizens, and certified mental incapacity. Pressure Groups deploy lobbying, peaceful strikes, litigation, media campaigns, and boycotts to sway policy without seeking office.",
          "\\text{Suffrage Criterion (Nigeria)}: \\text{Citizen} + \\text{Age } \\ge 18 + \\text{INEC Registered} + \\text{Sound Mind}",
          "Gerrymandering manipulates constituency maps to skew winners without altering voter count, whereas Run-off Second Ballots force 50% + 1 absolute majority legitimacy.",
          "Competitive multi-party systems guard minority voices while raising coalition-building negotiation demands.",
          "JAMB distinguishes Anomic pressure groups (spontaneous street protests) from Associational groups (NLC, ASUU, NBA).",
          "Two-party stabilizes cabinets; Multi-party widens choice; Associational pressure groups lobby systematically.",
          "Which type of pressure group represents organized professional or labour bodies such as the Nigerian Bar Association (NBA) or NLC?",
          listOf("Anomic group", "Associational group", "Non-associational kinship group", "Military junta"),
          1,
          "Formal permanent membership organization with constitution and elected leadership.",
          "NBA, NLC, and NMA are classic Associational pressure groups.",
        )
      ),
      "gov_06_precolonial_indirect_rule" to listOf(
        block(
          "French Assimilation vs Association & Colonial Exploitation Mechanics",
          "Unlike British Indirect Rule (which governed pragmatically through Emirs/Obas/Warrant Chiefs toward eventual self-government), French colonial rule initially pursued Assimilation—treating African colonies (like Senegal's Four Communes: Dakar, Gorée, Rufisque, Saint-Louis) as overseas French departments expecting Africans to abandon indigenous customs for French language, Catholic law, and 'évolué' citizenship. Rising nationalist cost later forced France to shift toward Association, granting limited respect to local chiefs while retaining Paris supremacy.",
          "\\text{British Indirect Rule}: \\text{Native Treasuries/Chiefs}   \\quad|\\quad   \\text{French Assimilation}: \\text{Direct Paris Citizenship Model}",
          "Recall 'Loi Cadre' (1956) decentralized territorial assemblies across French West Africa prior to 1960 independence.",
          "Assimilation demanded high cultural-legal eligibility barriers, confining full citizenship strictly to Senegal's Four Communes while imposing 'Indigénat' forced-labour laws across rural subjects.",
          "WAEC Paper 2 essays frequently ask candidates to contrast British Indirect Rule with French Policy of Assimilation in West Africa.",
          "Indirect Rule kept native chiefs; French Assimilation imposed direct French law/culture before shifting to Association.",
          "Which four coastal Senegalese towns uniquely enjoyed direct French parliamentary representation and citizenship privileges under Assimilation?",
          listOf("Dakar, Gorée, Rufisque, and Saint-Louis", "Abidjan, Bamako, Niamey, and Conakry", "Lagos, Calabar, Bonny, and Abeokuta", "Accra, Kumasi, Tamale, and Sekondi"),
          0,
          "Known historically as the Four Communes of Senegal.",
          "Dakar, Gorée, Rufisque, and Saint-Louis held special Commune status.",
        )
      ),
      "gov_08_1979_1999_military_democ" to listOf(
        block(
          "1999 Fourth Republic Checks, Impeachment Rules & Electoral Tribunals",
          "Under Nigeria's 1999 Constitution, removing a President or Governor for 'gross misconduct' requires written notice signed by 1/3 of legislators, resolution by 2/3 to investigate, an independent 7-member panel appointed by the Chief Justice/Chief Judge, and final 2/3 legislative adoption of the panel's guilty report—barring courts from reviewing procedural correctness once constitutional steps run properly. Independent Election Petition Tribunals (with Appeal Court / Supreme Court finality for Presidential disputes) adjudicate post-election results.",
          "\\text{Impeachment Gate}: \\frac{1}{3}\\text{ Notice} \\rightarrow \\frac{2}{3}\\text{ Probe} \\rightarrow 7\\text{-Person CJN Panel} \\rightarrow \\frac{2}{3}\\text{ Removal}",
          "Notice that Presidential/Gubernatorial Section 308 Immunity shields officeholders from civil/criminal arrest WHILE IN OFFICE—it does NOT block legislative impeachment or civil election petitions.",
          "Requiring independent judicial panel fact-finding prevents purely partisan simple-majority legislative coups.",
          "JAMB tests Section 308 immunity limits (civil & criminal courts paused while serving, yet impeachment & election petitions proceed).",
          "Impeachment follows 1/3 → 2/3 → 7-person panel → 2/3; Section 308 never shields impeachment or election tribunals.",
          "Who appoints the seven-person investigative panel during legislative impeachment proceedings under the 1999 Nigerian Constitution?",
          listOf("Senate President alone", "The Chief Justice of Nigeria (or State Chief Judge)", "INEC Chairman", "Inspector-General of Police"),
          1,
          "Head of the Judiciary selects impartial non-partisan investigators.",
          "The Chief Justice of Nigeria (at federal level) or State Chief Judge appoints the 7-person panel.",
        )
      ),
      "gov_09_public_service_corporations" to listOf(
        block(
          "Civil Service Commission, EFCC/ICPC Oversight & Local Government Funding",
          "To shield career officials from ministerial favouritism, recruitment, promotion, and discipline sit under an independent Federal/State Civil Service Commission. Anti-corruption oversight pairs EFCC (economic/financial crimes enforcement) and ICPC (public sector corruption prevention) with the Code of Conduct Bureau (CCB asset declarations before and after office). Local Governments receive statutory Federation Account transfers plus State 10% internal allocations alongside tenement rates and market fees.",
          "\\text{Accountability Triad}: \\text{Civil Service Comm.} + \\text{Code of Conduct Bureau} + \\text{Ombudsman (PCC)}",
          "Distinguish Commercialization (parastatal operates like a profit firm while staying 100% state-owned) from Privatization (equity shares transferred to private citizens/firms).",
          "Public asset declarations before taking office create an auditable baseline preventing illicit self-enrichment.",
          "WAEC Paper 2 contrasts reasons why Public Corporations exist (natural monopolies, capital scale, strategic national security) against inefficiencies leading to privatization.",
          "Civil Service Commission guards merit; CCB audits assets; Commercialization keeps state ownership.",
          "Which statutory Nigerian agency strictly collects and verifies public officers' asset declarations upon assuming and leaving office?",
          listOf("Code of Conduct Bureau (CCB)", "Central Bank of Nigeria", "Corporate Affairs Commission", "National Boundary Commission"),
          0,
          "Constitutional asset-declaration watchdog established under the Fifth Schedule.",
          "The Code of Conduct Bureau enforces mandatory public-officer asset declarations.",
        )
      ),
      "gov_10_foreign_policy_ecowas_un" to listOf(
        block(
          "Commonwealth, OPEC, Non-Aligned Movement & New Economic Partnerships",
          "Beyond ECOWAS and UN organs, Nigeria belongs to the Commonwealth of Nations (former British territories promoting democracy, education scholarships, and trade), OPEC (coordinating crude production quotas to stabilize global prices), and the Non-Aligned Movement (formed at the 1955 Bandung spirit rejecting Cold War military bloc alignment). Regional peace missions via ECOMOG stabilized Liberia and Sierra Leone during the 1990s civil conflicts.",
          "\\text{Global Institutions}: \\text{ECOWAS (Abuja)} \\;|\\; \\text{AU (Addis Ababa)} \\;|\\; \\text{Commonwealth (London)} \\;|\\; \\text{OPEC (Vienna)}",
          "Verify headquarters accurately: OPEC sits in Vienna (Austria), ICJ sits in The Hague (Netherlands), and African Union replaced OAU in 2002 at Durban/Addis Ababa.",
          "Peacekeeping diplomacy anchors Nigeria's Africa-centred foreign policy doctrine established since independence.",
          "JAMB tests identifying ECOMOG peacekeeping theatre nations (Liberia, Sierra Leone) and UN Veto holders (USA, UK, France, Russia, China).",
          "OPEC = Vienna oil quotas; Commonwealth = former British crown ties; AU replaced OAU in 2002; ECOMOG kept regional peace.",
          "Which organization replaced the Organization of African Unity (OAU) in 2002 to deepen continental economic and security integration?",
          listOf("ECOWAS", "African Union (AU)", "Non-Aligned Movement", "Commonwealth Secretariat"),
          1,
          "Continental successor headquartered in Addis Ababa.",
          "The African Union (AU) formally succeeded the OAU in July 2002.",
        )
      ),
    )
}
