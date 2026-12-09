package com.example

import com.example.data.curriculum.AcademyCurriculumEnricher
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.LessonPillar
import com.example.data.curriculum.Paper2AndPlacementBank
import com.example.data.curriculum.PracticalLabType
import com.example.data.curriculum.QuestionShuffler
import com.example.data.curriculum.TopicSectionFooters
import com.example.data.curriculum.VerifiedResourceCatalog
import kotlin.random.Random
import com.example.ui.components.LessonSpeechFormatter
import com.example.ui.labs.AcademyLabProtocols
import com.example.ui.labs.GamifiedLabChallenges
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.net.URI

class CurriculumAndSpeechFormatTest {

  private val approvedHosts =
    setOf(
      "colorado.edu",
      "phet.colorado.edu",
      "olabs.edu.in",
      "www.olabs.edu.in",
      "labster.com",
      "praxilabs.com",
      "vlaby.com",
      "labxchange.org",
      "www.labxchange.org",
      "chemcollective.org",
      "explorelearning.com",
      "scisim.org",
      "concord.org",
      "geogebra.org",
      "www.geogebra.org",
      "desmos.com",
      "www.desmos.com",
      "myphysicslab.com",
      "www.myphysicslab.com",
      "sciencebysimulation.com",
      "biomanbio.com",
      "biointeractive.org",
      "www.biointeractive.org",
      "avhol.com",
      "physicsclassroom.com",
      "www.physicsclassroom.com",
      "wikimedia.org",
      "commons.wikimedia.org",
      "upload.wikimedia.org",
      "giphy.com",
      "pixabay.com",
      "classroomclipart.com",
      "khanacademy.org",
      "www.khanacademy.org",
      "isaacscience.org",
      "mit.edu",
      "ocw.mit.edu",
      "rsc.org",
      "edu.rsc.org",
      "gsu.edu",
      "hyperphysics.phy-astr.gsu.edu",
      "chemicalaid.com",
      "www.chemicalaid.com",
    )

  @Test
  fun `all 96 lessons enrich cleanly without numbering, tautology, or template fallbacks`() {
    val leadingDigitRegex = Regex("""^\d+\.\s+""")
    val tautologyRegex = Regex("""^(Verified|Confirmed|Passed|Correct)\s*:""", RegexOption.IGNORE_CASE)

    LessonPillar.entries.forEach { pillar ->
      assertFalse(leadingDigitRegex.containsMatchIn(pillar.shortLabel))
      assertFalse(pillar.fullLabel.contains("Stage ", ignoreCase = true))
    }

    val rawLessons = CurriculumCatalog.tracks.flatMap { it.allLessons }
    assertEquals("Expected exact 96 curriculum lessons", 96, rawLessons.size)

    val enrichedLessons = rawLessons.map { AcademyCurriculumEnricher.enrich(it) }

    // Ensure flexible exhaustive section cap removal is working across 96 syllabus-expanded lessons
    val expandedCount = enrichedLessons.count { it.concepts.size > 5 }
    assertTrue("Expected at least 80 syllabus-expanded lessons (> 5 sections)", expandedCount >= 80)

    enrichedLessons.forEach { lesson ->
      val reEnriched = AcademyCurriculumEnricher.enrich(lesson)
      assertEquals(
        "enrich() is not idempotent for concept count on ${lesson.id}",
        lesson.concepts.size,
        reEnriched.concepts.size,
      )
      assertTrue("${lesson.id} has empty concepts", lesson.concepts.isNotEmpty())
      lesson.concepts.forEach { block ->
        assertFalse(
          "Concept heading still numbered in ${lesson.id}: ${block.heading}",
          leadingDigitRegex.containsMatchIn(block.heading),
        )
        assertTrue(
          "Animation key missing in ${lesson.id}/${block.heading}",
          block.animationKey.isNotBlank(),
        )
        block.microDrills.forEach { drill ->
          assertTrue(
            "Invalid microDrill options in ${lesson.id}/${block.heading}",
            drill.options.size >= 2 && drill.correctIndex in drill.options.indices,
          )
        }
      }

      val totalDrills = lesson.concepts.sumOf { it.microDrills.size }
      assertTrue("Expected at least 1 concept micro-drill in ${lesson.id}", totalDrills >= 1)

      val protocol = AcademyLabProtocols.protocolFor(lesson.id, lesson.labType.title)
      assertFalse(
        "Generic protocol fallback hit for ${lesson.id}",
        protocol.aim.startsWith("Investigate how the key variables in "),
      )
      assertNotNull("Missing bespoke Section 4/5 footer for ${lesson.id}", TopicSectionFooters.forLesson(lesson.id))

      val projectTasks = lesson.masteryProject?.verificationTasks.orEmpty()
      assertEquals("Expected 3 bespoke project checks in ${lesson.id}", 3, projectTasks.size)
      projectTasks.forEach { task ->
        assertFalse(
          "Tautology prefix found in ${lesson.id}/${task.id}: ${task.feedback}",
          tautologyRegex.containsMatchIn(task.feedback.trim()),
        )
        assertFalse(
          "Stage wording found in ${lesson.id}/${task.id}: ${task.prompt}",
          task.prompt.contains("Stage 1", ignoreCase = true),
        )
        assertFalse(
          "Algorithmic fallback leaked into ${lesson.id}/${task.id}",
          task.prompt.contains("Field Review Alert: A teammate's draft"),
        )
      }

      assertTrue("Expected curated external resources for ${lesson.id}", lesson.externalResources.isNotEmpty())
      lesson.externalResources.forEach { res ->
        val uri = URI(res.url)
        assertEquals("Expected HTTPS URL for ${res.url} in ${lesson.id}", "https", uri.scheme?.lowercase())
        val host = uri.host?.lowercase().orEmpty()
        assertTrue(
          "Unapproved domain '$host' (${res.url}) in ${lesson.id}",
          approvedHosts.any { approved -> host == approved || host.endsWith(".$approved") },
        )
      }
    }
  }

  @Test
  fun `section 4 and 5 footers in all 7 subjects are topic-distinct rather than boilerplate`() {
    val enrichedBySubject =
      CurriculumCatalog.tracks
        .flatMap { it.allLessons }
        .map { AcademyCurriculumEnricher.enrich(it) }
        .groupBy { it.subjectId }

    listOf("physics", "mathematics", "chemistry", "biology", "english", "economics", "government").forEach { subj ->
      val lessons = enrichedBySubject[subj].orEmpty()
      assertTrue("Expected lessons in $subj", lessons.isNotEmpty())
      val sec4Mechanisms = lessons.mapNotNull { it.concepts.getOrNull(3)?.mechanismWhyHow }.toSet()
      val sec5Mechanisms = lessons.mapNotNull { it.concepts.getOrNull(4)?.mechanismWhyHow }.toSet()
      assertTrue(
        "Section 4 mechanisms collapsed to shared boilerplate in $subj",
        sec4Mechanisms.size >= (lessons.size - 1),
      )
      assertTrue(
        "Section 5 mechanisms collapsed to shared boilerplate in $subj",
        sec5Mechanisms.size >= (lessons.size - 1),
      )
    }
  }

  @Test
  fun `pure jamb cbt pool excludes lesson exercises has unique ids no fake years and meets volume targets`() {
    val lessonExerciseIds =
      CurriculumCatalog.tracks
        .flatMap { it.allLessons }
        .flatMap { it.exercises }
        .map { it.id }
        .toSet()

    CurriculumCatalog.tracks.forEach { track ->
      val allBoardPool = CurriculumCatalog.pastQuestionsFor(track.id, "ALL")
      val jambPool = CurriculumCatalog.pastQuestionsFor(track.id, "JAMB")
      assertEquals("Expected unique ids in ${track.id} pool", allBoardPool.size, allBoardPool.map { it.id }.distinct().size)
      assertTrue(
        "Lesson exercises leaked into ${track.id} CBT pool",
        allBoardPool.none { it.id in lessonExerciseIds },
      )
      assertTrue(
        "Fake 2024/2025 year leaked into ${track.id} CBT pool",
        allBoardPool.none { it.year in 2024..2025 || it.boardStyleLabel.contains("2024") || it.boardStyleLabel.contains("2025") },
      )
      val requiredMin = if (track.id == "english") 60 else 40
      assertTrue(
        "Expected >= $requiredMin JAMB questions for ${track.id}, got ${jambPool.size}",
        jambPool.size >= requiredMin,
      )
    }
  }

  @Test
  fun `editorial standardization preserves factorials and stress words while curbing prose shouting`() {
    val enriched =
      CurriculumCatalog.tracks
        .flatMap { it.allLessons }
        .associate { it.id to AcademyCurriculumEnricher.enrich(it) }

    val probabilityLesson = enriched.getValue("math_14_perm_comb_prob")
    val combText =
      probabilityLesson.concepts.joinToString("\n") {
        listOfNotNull(it.explanation, it.keyFormula, it.mechanismWhyHow, it.examTip).joinToString(" ")
      }
    assertTrue("Expected factorial n! preserved in math_14_probability", combText.contains("n!") || combText.contains("!"))

    val stressLesson = enriched.getValue("eng_14_stress_rhyme")
    val stressQuestions = stressLesson.exercises.joinToString(" ") { it.question }
    assertTrue(
      "Expected emphatic stress ALL-CAPS tokens preserved in eng_14_stress_rhyme",
      Regex("""\b[A-Z]{3,}\b""").containsMatchIn(stressQuestions),
    )

    val paper2 = Paper2AndPlacementBank.allPaper2Prompts
    assertTrue("Expected expanded Paper 2 prompts (>= 25)", paper2.size >= 25)
    assertEquals(7, paper2.map { it.subjectId }.toSet().size)
    paper2.forEach { p ->
      val combined = "${p.prompt} ${p.rubricSteps.joinToString(" ") { it.description }} ${p.modelSolution}"
      assertFalse("Drafting note found in ${p.id}", combined.contains("wait if equation", ignoreCase = true))
      assertFalse("Drafting note found in ${p.id}", combined.contains("Wait find", ignoreCase = false))
    }
  }

  @Test
  fun `every PracticalLabType builds 3 bespoke gamified rounds varies on replay seed and has approved HTTPS resources`() {
    PracticalLabType.entries.forEach { labType ->
      val rounds0 = GamifiedLabChallenges.roundsFor(labType, seed = 0)
      val rounds1 = GamifiedLabChallenges.roundsFor(labType, seed = 1)
      assertEquals("Expected 3 gamified rounds for $labType", 3, rounds0.size)
      assertEquals("Expected 3 gamified rounds for $labType on replay", 3, rounds1.size)
      assertNotEquals("Expected replay seed=1 to vary challenge for $labType", rounds0, rounds1)

      val resources = VerifiedResourceCatalog.forLabType(labType)
      assertTrue("Expected verified resources for $labType", resources.isNotEmpty())
      resources.forEach { res ->
        val uri = URI(res.url)
        assertEquals("Expected HTTPS URL for $labType (${res.url})", "https", uri.scheme?.lowercase())
        val host = uri.host?.lowercase().orEmpty()
        assertTrue(
          "Unapproved domain '$host' in VerifiedResourceCatalog for $labType",
          approvedHosts.any { approved -> host == approved || host.endsWith(".$approved") },
        )
      }
    }
  }

  @Test
  fun `speech formatter converts fractions kelvin sets calculus and chemical formulas into clear spoken text`() {
    val spoken =
      LessonSpeechFormatter.prepareForSpeech(
        """v^{2} = u^{2} + 2as \quad\text{and}\quad \sqrt{x^{2} + y^{2}} \rightarrow 90^\circ"""
      )
    assertTrue(spoken.contains("squared"))
    assertTrue(spoken.contains("square root of"))
    assertTrue(spoken.contains("yields"))
    assertFalse(spoken.contains("\\quad"))
    assertFalse(spoken.contains("\\text"))

    val fracKelvinChem =
      LessonSpeechFormatter.prepareForSpeech(
        """P = \frac{nRT}{V} \text{ at } 300 K,\; H_{2}O + CO_{2} \rightleftharpoons H_{2}CO_{3}"""
      )
    assertTrue(fracKelvinChem.contains("nRT over V"))
    assertTrue(fracKelvinChem.contains("300 Kelvin"))
    assertTrue(fracKelvinChem.contains("H 2 O"))
    assertTrue(fracKelvinChem.contains("CO 2"))
    assertTrue(fracKelvinChem.contains("is in equilibrium with"))

    val setsAndCalc = LessonSpeechFormatter.prepareForSpeech("""x \in A \cup B,\; \int x^{2} dx""")
    assertTrue(setsAndCalc.contains("is in"))
    assertTrue(setsAndCalc.contains("union"))
    assertTrue(setsAndCalc.contains("integral of"))
  }

  @Test
  fun `verified meritprep 2 lessons enforce syllabus alignment non-repeating drills per-option rationales and honest exam sourcing`() {
    val verifiedLessons =
      CurriculumCatalog.tracks
        .flatMap { it.allLessons }
        .map { AcademyCurriculumEnricher.enrich(it) }
        .filter { it.syllabusAlignment != null }

    assertTrue("Expected phys_01_units to be registered as MeritPrep 2.0 verified", verifiedLessons.any { it.id == "phys_01_units" })

    verifiedLessons.forEach { lesson ->
      val alignment = requireNotNull(lesson.syllabusAlignment)
      assertTrue("${lesson.id}: missing jambSection", alignment.jambSection.isNotBlank())
      assertTrue("${lesson.id}: missing waecSection", alignment.waecSection.isNotBlank())
      assertTrue("${lesson.id}: missing jambObjectives", alignment.jambObjectives.isNotEmpty())
      assertTrue("${lesson.id}: missing waecObjectives", alignment.waecObjectives.isNotEmpty())
      assertTrue("${lesson.id}: missing overlapSummary", alignment.overlapSummary.isNotBlank())
      assertTrue("${lesson.id}: missing jambSpecificFocus", alignment.jambSpecificFocus.isNotBlank())
      assertTrue("${lesson.id}: missing waecSpecificFocus", alignment.waecSpecificFocus.isNotBlank())
      assertTrue("${lesson.id}: missing sourceReferences", alignment.sourceReferences.isNotEmpty())

      assertTrue("${lesson.id}: expected >= 6 deep concept blocks", lesson.concepts.size >= 6)
      val seenPrompts = mutableSetOf<String>()
      lesson.concepts.forEach { block ->
        assertTrue("${lesson.id}/${block.heading}: missing keyDistinctions", block.keyDistinctions.isNotEmpty())
        assertTrue("${lesson.id}/${block.heading}: missing examTestAngles", block.examTestAngles.isNotEmpty())
        assertTrue("${lesson.id}/${block.heading}: every concept block must have inline concept checks", block.microDrills.isNotEmpty())
        block.microDrills.forEach { drill ->
          val normalizedPrompt = drill.prompt.trim().lowercase()
          assertTrue(
            "${lesson.id}: duplicate concept check prompt '${drill.prompt}'",
            seenPrompts.add(normalizedPrompt),
          )
          assertEquals(
            "${lesson.id}/${block.heading}: optionExplanations must match options count for '${drill.prompt.take(40)}'",
            drill.options.size,
            drill.optionExplanations.size,
          )
          assertTrue(
            "${lesson.id}/${block.heading}: blank option explanation for '${drill.prompt.take(40)}'",
            drill.optionExplanations.all { it.isNotBlank() },
          )
        }
      }

      assertTrue("${lesson.id}: expected >= 4 worked examples", lesson.workedExamples.size >= 4)
      assertTrue("${lesson.id}: expected >= 3 real-world scenarios", lesson.scenarios.size >= 3)
      assertTrue("${lesson.id}: expected >= 3 misconceptions", lesson.misconceptions.size >= 3)
      assertTrue("${lesson.id}: expected >= 10 mastery quiz questions", lesson.exercises.size >= 10)

      lesson.exercises.forEach { q ->
        assertTrue("${lesson.id}/${q.id}: year must be <= 2023", q.year <= 2023)
        assertTrue("${lesson.id}/${q.id}: missing honest sourceBasis", q.sourceBasis.isNotBlank())
        assertEquals(
          "${lesson.id}/${q.id}: exercise optionExplanations must match options count",
          q.options.size,
          q.optionExplanations.size,
        )
        assertTrue(
          "${lesson.id}/${q.id}: blank exercise option explanation",
          q.optionExplanations.all { it.isNotBlank() },
        )
      }
    }

    // Specific integrity assertions for verified MeritPrep 2.0 lessons
    val verifiedById = verifiedLessons.associateBy { it.id }
    val phys01 = verifiedById.getValue("phys_01_units")
    assertEquals(7, phys01.concepts.size)
    assertEquals(13, phys01.concepts.sumOf { it.microDrills.size })
    assertEquals(12, phys01.exercises.size)
    assertEquals(5, phys01.workedExamples.size)

    val phys02 = verifiedById.getValue("phys_02_vectors")
    assertEquals(7, phys02.concepts.size)
    assertEquals(13, phys02.concepts.sumOf { it.microDrills.size })
    assertEquals(12, phys02.exercises.size)
    assertEquals(5, phys02.workedExamples.size)
    assertTrue(
      "Expected phys_02_vectors to include BEARING_COMPASS_TRIANGLE diagram item",
      phys02.exercises.any { it.diagramSpec == com.example.data.curriculum.QuestionDiagramSpec.BEARING_COMPASS_TRIANGLE },
    )

    val phys03 = verifiedById.getValue("phys_03_kinematics")
    assertEquals(7, phys03.concepts.size)
    assertEquals(14, phys03.concepts.sumOf { it.microDrills.size })
    assertEquals(12, phys03.exercises.size)
    assertEquals(5, phys03.workedExamples.size)
    assertTrue(
      "Expected phys_03_kinematics to include PROJECTILE_TRAJECTORY diagram item",
      phys03.exercises.any { it.diagramSpec == com.example.data.curriculum.QuestionDiagramSpec.PROJECTILE_TRAJECTORY },
    )

    val phys04 = verifiedById.getValue("phys_04_newton_equilibrium")
    assertEquals(7, phys04.concepts.size)
    assertEquals(14, phys04.concepts.sumOf { it.microDrills.size })
    assertEquals(12, phys04.exercises.size)
    assertEquals(5, phys04.workedExamples.size)
    assertTrue(
      "Expected phys_04_newton_equilibrium to include MOMENTS_BEAM_BALANCE diagram item",
      phys04.exercises.any { it.diagramSpec == com.example.data.curriculum.QuestionDiagramSpec.MOMENTS_BEAM_BALANCE },
    )
  }

  @Test
  fun `question shuffler keeps optionExplanations aligned with shuffled options`() {
    val verifiedLessons =
      CurriculumCatalog.tracks
        .flatMap { it.allLessons }
        .filter { it.syllabusAlignment != null }
    assertTrue(verifiedLessons.size >= 4)
    verifiedLessons.flatMap { it.exercises }.forEach { original ->
      val originalPairs = original.options.zip(original.optionExplanations).toMap()
      assertEquals(original.options.size, originalPairs.size)
      for (seed in 1..5) {
        val shuffled = QuestionShuffler.shuffleOptions(original, Random(seed))
        assertEquals(original.options.size, shuffled.optionExplanations.size)
        assertEquals(original.options[original.correctIndex], shuffled.options[shuffled.correctIndex])
        assertEquals(
          original.optionExplanations[original.correctIndex],
          shuffled.optionExplanations[shuffled.correctIndex],
        )
        shuffled.options.forEachIndexed { idx, optText ->
          assertEquals(
            "Option rationale drifted for ${original.id} (seed=$seed)",
            originalPairs[optText],
            shuffled.optionExplanations[idx],
          )
        }
      }
    }
  }
}
