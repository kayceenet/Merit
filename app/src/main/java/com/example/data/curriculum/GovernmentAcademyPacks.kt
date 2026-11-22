package com.example.data.curriculum

/**
 * Pedagogical spec registry for all 10 Government lessons so AcademyCurriculumEnricher.allPacks
 * provides complete 96/96 structural parity alongside GovernmentCurriculum modules.
 */
object GovernmentAcademyPacks {

  private fun govSpec(lesson: Lesson): LessonAcademySpec {
    val extra = lesson.concepts.drop(2)
    return LessonAcademySpec(
      prerequisites = lesson.prerequisites,
      dependencySummary = lesson.dependencySummary,
      vocabulary = lesson.vocabulary,
      mechanismNotes = lesson.concepts.take(2).map { it.mechanismWhyHow },
      examIntelligenceNotes = lesson.concepts.take(2).map { it.examIntelligence },
      recaps = lesson.concepts.take(2).map { it.recap },
      extraSections = extra,
      misconceptions = lesson.misconceptions,
      guidedPractice = lesson.guidedPractice
        ?: GuidedPracticeTask(
          prompt = "Evaluate the institutional checks and constitutional provisions in ${lesson.title}.",
          difficulty = "Standard",
          estimatedMinutes = 5,
          hints = listOf("Define key terms.", "Cite historical or constitutional provisions."),
          expectedApproach = "Compare constitutional provisions and practical governance checks.",
          completeSolution = "Grounded in standard Nigerian and comparative constitutional principles.",
        ),
      masteryProject = lesson.masteryProject
        ?: TopicMasteryProject(
          title = "${lesson.title} Governance Audit",
          format = "Constitutional Analysis",
          nigerianScenario = "Evaluate institutional safeguards under Nigerian civic governance.",
          stages = listOf("Identify constitutional provisions", "Check institutional balance", "Summarize safeguards"),
          rubricCriteria = listOf("Accurate definitions", "Verified historical dates", "Clear separation of powers"),
          modelResponse = "Connects constitutional text cleanly to civic accountability.",
        ),
      cheatSheet = lesson.cheatSheet
        ?: TopicCheatSheet(
          overview = lesson.title,
          symbolLegend = emptyList(),
          commonTraps = emptyList(),
          memoryAid = lesson.syllabusTag,
        ),
    )
  }

  val specs: Map<String, LessonAcademySpec> by lazy {
    GovernmentCurriculum.track.allLessons.associate { it.id to govSpec(it) }
  }
}
