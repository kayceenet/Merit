package com.example.ui.viewmodel

import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.PracticeQuestion
import com.example.data.model.ExamAttempt
import kotlin.math.roundToInt

enum class CbtExamStage {
  SETUP,
  RUNNING,
  SUMMARY,
}

data class ComboSubjectBreakdown(
  val subjectId: String,
  val subjectName: String,
  val correctCount: Int,
  val totalQuestions: Int,
  val scaledOutOf100: Int,
)

data class QuestionReviewItem(
  val questionIndex: Int,
  val question: PracticeQuestion,
  val selectedOptionIndex: Int?,
  val timeSpentSeconds: Int,
  val subjectId: String = "",
) {
  val isCorrect: Boolean
    get() = selectedOptionIndex != null && selectedOptionIndex == question.correctIndex

  val isUnanswered: Boolean
    get() = selectedOptionIndex == null
}

data class ExamResultSummary(
  val examBoard: String,
  val subjectId: String,
  val subjectTitle: String,
  val correctCount: Int,
  val wrongCount: Int,
  val unansweredCount: Int,
  val totalQuestions: Int,
  val percentage: Int,
  val timeTakenSeconds: Int,
  val totalAllowedSeconds: Int,
  val xpEarned: Long,
  val weakTopics: List<String>,
  val reviewItems: List<QuestionReviewItem>,
  val isUtmeCombo: Boolean = false,
  val utmeAggregateOutOf400: Int? = null,
  val comboBreakdowns: List<ComboSubjectBreakdown> = emptyList(),
)

data class CbtExamState(
  val stage: CbtExamStage = CbtExamStage.SETUP,
  val selectedSubjectId: String = CurriculumCatalog.tracks.first().id,
  val selectedExamBoard: String = "JAMB",
  val selectedQuestionLimit: Int = 15,
  val isUtmeComboMode: Boolean = false,
  val selectedComboElectives: List<String> = listOf("mathematics", "physics", "chemistry"),
  val comboQuestionSubjects: List<String> = emptyList(),
  val comboSubjectTabs: List<String> = emptyList(),
  val activeComboSubjectTab: String? = null,
  val questions: List<PracticeQuestion> = emptyList(),
  val currentIndex: Int = 0,
  val selectedAnswers: Map<Int, Int> = emptyMap(),
  val eliminatedOptions: Map<Int, Set<Int>> = emptyMap(),
  val flaggedQuestions: Set<Int> = emptySet(),
  val perQuestionSeconds: Map<Int, Int> = emptyMap(),
  val remainingSeconds: Int = 300,
  val elapsedSeconds: Int = 0,
  val totalAllowedSeconds: Int = 300,
  val isTimerPaused: Boolean = false,
  val isLoadingQuestions: Boolean = false,
  val resultSummary: ExamResultSummary? = null,
)

/**
 * Calibrates a 0–400 UTME aggregate solely from real logged CBT attempts.
 * Returns null until at least one mock has been completed (no synthetic baseline floor).
 */
fun computeProjectedUtmeScore(attempts: List<ExamAttempt>): Int? {
  if (attempts.isEmpty()) return null
  val latestCombo = attempts.firstOrNull { it.subjectId == "utme_combo" && it.totalQuestions >= 40 }
  val perSubjectAvg =
    attempts
      .filter { it.subjectId.isNotBlank() && it.subjectId != "utme_combo" && it.subjectId != "ALL" }
      .groupBy { it.subjectId }
      .mapValues { (_, list) -> list.map { it.percentage.toDouble() }.average() }

  val rawScore =
    when {
      latestCombo != null && perSubjectAvg.isEmpty() -> latestCombo.percentage * 4.0
      perSubjectAvg.isNotEmpty() -> {
        val englishAvg = perSubjectAvg["english"]
        val electiveAvgs = perSubjectAvg.filterKeys { it != "english" }.values.sortedDescending().take(3)
        val combinedSubjectProjection =
          if (englishAvg != null && electiveAvgs.isNotEmpty()) {
            englishAvg + (electiveAvgs.average() * 3.0)
          } else {
            perSubjectAvg.values.average() * 4.0
          }
        if (latestCombo != null) {
          ((latestCombo.percentage * 4.0) * 0.6) + (combinedSubjectProjection * 0.4)
        } else {
          combinedSubjectProjection
        }
      }
      else -> attempts.map { it.percentage.toDouble() }.average() * 4.0
    }
  return rawScore.roundToInt().coerceIn(0, 400)
}

