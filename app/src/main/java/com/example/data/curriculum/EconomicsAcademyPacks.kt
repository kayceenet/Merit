package com.example.data.curriculum

/**
 * Pedagogical spec registry for all 10 Economics lessons so AcademyCurriculumEnricher.allPacks
 * provides complete 96/96 structural parity alongside EconomicsCurriculum modules.
 */
object EconomicsAcademyPacks {

  private fun ecoSpec(lesson: Lesson): LessonAcademySpec {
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
          prompt = "Analyze equilibrium and marginal trade-offs for ${lesson.title}.",
          difficulty = "Standard",
          estimatedMinutes = 5,
          hints = listOf("State the governing definition.", "Show algebraic steps clearly."),
          expectedApproach = "Define variables and evaluate marginal ratios cleanly.",
          completeSolution = "Derived from textbook equilibrium definitions.",
        ),
      masteryProject = lesson.masteryProject
        ?: TopicMasteryProject(
          title = "${lesson.title} Policy Audit",
          format = "Economic Analysis",
          nigerianScenario = "Evaluate real household and firm decisions using ${lesson.title}.",
          stages = listOf("Identify variables", "Compute marginal rates", "Recommend policy"),
          rubricCriteria = listOf("Accurate definitions", "Clear calculations", "Balanced policy insight"),
          modelResponse = "Connects micro/macro mechanisms cleanly to Nigerian economic conditions.",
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
    EconomicsCurriculum.track.allLessons.associate { it.id to ecoSpec(it) }
  }
}
