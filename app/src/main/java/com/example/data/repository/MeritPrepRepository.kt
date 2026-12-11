package com.example.data.repository

import android.content.Context
import com.example.data.curriculum.CourseModule
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.CurriculumEntityMapper
import com.example.data.curriculum.Lesson
import com.example.data.curriculum.PracticeQuestion
import com.example.data.local.CachedExamResultSnapshot
import com.example.data.local.FontSizeScale
import com.example.data.local.LineSpacingScale
import com.example.data.local.MeritPrepDao
import com.example.data.local.MeritPrepDatabase
import com.example.data.local.OfflinePreferencesRepository
import com.example.data.local.OfflineProgressSnapshot
import com.example.data.local.ThemeMode
import com.example.data.local.ThemePalette
import com.example.data.local.ThemePreferences
import com.example.data.model.ActiveCbtSessionEntity
import com.example.data.model.ClaimedXpEventEntity
import com.example.data.model.ExamAttempt
import com.example.data.model.LessonProgress
import com.example.data.model.Paper2AttemptEntity
import com.example.data.model.SpacedReviewCardEntity
import com.example.data.model.StudyNote
import com.example.data.model.UserProfile
import java.time.LocalDate
import java.util.UUID
import kotlin.math.roundToInt
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.flowOf
import org.json.JSONArray
import org.json.JSONObject

object SpacedRepetitionScheduler {
  const val DAY_MILLIS = 86_400_000L

  data class ScheduleOutcome(
    val repetitions: Int,
    val intervalDays: Int,
    val easeFactor: Double,
  )

  fun computeNext(
    repetitions: Int,
    intervalDays: Int,
    easeFactor: Double,
    quality: Int,
  ): ScheduleOutcome {
    return when (quality.coerceIn(0, 3)) {
      0 ->
        ScheduleOutcome(
          repetitions = 0,
          intervalDays = 1,
          easeFactor = (easeFactor - 0.25).coerceAtLeast(1.3),
        )
      1 ->
        ScheduleOutcome(
          repetitions = repetitions.coerceAtLeast(1),
          intervalDays = if (intervalDays <= 1) 2 else (intervalDays * 1.2).roundToInt().coerceAtLeast(2),
          easeFactor = (easeFactor - 0.1).coerceAtLeast(1.3),
        )
      2 -> {
        val nextReps = repetitions + 1
        val nextInterval =
          when (nextReps) {
            1 -> 1
            2 -> 3
            3 -> 7
            4 -> 14
            else -> (intervalDays * easeFactor).roundToInt().coerceIn(15, 60)
          }
        ScheduleOutcome(
          repetitions = nextReps,
          intervalDays = nextInterval,
          easeFactor = (easeFactor + 0.05).coerceAtMost(2.8),
        )
      }
      else -> {
        val nextReps = repetitions + 1
        val nextInterval =
          when (nextReps) {
            1 -> 3
            2 -> 7
            3 -> 14
            else -> (intervalDays * (easeFactor + 0.2)).roundToInt().coerceIn(21, 90)
          }
        ScheduleOutcome(
          repetitions = nextReps,
          intervalDays = nextInterval,
          easeFactor = (easeFactor + 0.15).coerceAtMost(3.0),
        )
      }
    }
  }

  fun previewNextIntervalDays(
    card: SpacedReviewCardEntity,
    quality: Int,
  ): Int =
    computeNext(
      repetitions = card.repetitions,
      intervalDays = card.intervalDays,
      easeFactor = card.easeFactor,
      quality = quality,
    ).intervalDays
}

data class UserSyncBundle(
  val profile: UserProfile?,
  val progress: List<LessonProgress>,
  val attempts: List<ExamAttempt>,
  val notes: List<StudyNote>,
  val reviewCards: List<SpacedReviewCardEntity> = emptyList(),
  val paper2Attempts: List<Paper2AttemptEntity> = emptyList(),
  val completedLabIds: Set<String> = emptySet(),
  val placementPassedSubjects: Set<String> = emptySet(),
  val preferences: ThemePreferences = ThemePreferences(),
)

class MeritPrepRepository(
  private val dao: MeritPrepDao,
  private val preferencesRepository: OfflinePreferencesRepository? = null,
) {

  constructor(context: Context) : this(
    dao = MeritPrepDatabase.getInstance(context).meritPrepDao(),
    preferencesRepository = OfflinePreferencesRepository(context),
  )

  val themePreferences: Flow<ThemePreferences> =
    preferencesRepository?.themePreferences ?: flowOf(ThemePreferences())

  val offlineSnapshot: Flow<OfflineProgressSnapshot> =
    preferencesRepository?.offlineSnapshot ?: flowOf(OfflineProgressSnapshot())

  suspend fun setThemeMode(mode: ThemeMode) {
    preferencesRepository?.setThemeMode(mode)
  }

  suspend fun toggleDarkTheme(currentlyDark: Boolean) {
    preferencesRepository?.toggleDarkTheme(currentlyDark)
  }

  suspend fun setThemePalette(palette: ThemePalette) {
    preferencesRepository?.setThemePalette(palette)
  }

  suspend fun setHighContrastBoost(enabled: Boolean) {
    preferencesRepository?.setHighContrastBoost(enabled)
  }

  suspend fun setUseDynamicColor(enabled: Boolean) {
    preferencesRepository?.setUseDynamicColor(enabled)
  }

  suspend fun setFontSizeScale(scale: FontSizeScale) {
    preferencesRepository?.setFontSizeScale(scale)
  }

  suspend fun setLineSpacingScale(scale: LineSpacingScale) {
    preferencesRepository?.setLineSpacingScale(scale)
  }

  suspend fun setBoldEquations(enabled: Boolean) {
    preferencesRepository?.setBoldEquations(enabled)
  }

  suspend fun setCbtSecondsPerQuestion(seconds: Int) {
    preferencesRepository?.setCbtSecondsPerQuestion(seconds)
  }

  suspend fun setCbtAutoAdvance(enabled: Boolean) {
    preferencesRepository?.setCbtAutoAdvance(enabled)
  }

  suspend fun setCbtShowCalculator(enabled: Boolean) {
    preferencesRepository?.setCbtShowCalculator(enabled)
  }

  suspend fun setShuffleOptionsOnRetry(enabled: Boolean) {
    preferencesRepository?.setShuffleOptionsOnRetry(enabled)
  }

  suspend fun setMasteryPassPercent(percent: Int) {
    preferencesRepository?.setMasteryPassPercent(percent)
  }

  suspend fun setDailyXpTarget(xpTarget: Int) {
    preferencesRepository?.setDailyXpTarget(xpTarget)
  }

  suspend fun setSpacedReviewBatchSize(batchSize: Int) {
    preferencesRepository?.setSpacedReviewBatchSize(batchSize)
  }

  suspend fun setTtsSpeechRate(rate: Float) {
    preferencesRepository?.setTtsSpeechRate(rate)
  }

  suspend fun recordPlacementPassed(subjectId: String) {
    preferencesRepository?.recordPlacementPassed(subjectId)
  }

  suspend fun seedCurriculumIfNeeded() {
    try {
      val storedVersion = preferencesRepository?.getCurriculumVersion() ?: CURRENT_CURRICULUM_VERSION
      val moduleCount = dao.getModuleCount()
      val chapterCount = dao.getChapterCount()
      val pqCount = dao.getPastQuestionCount()
      if (storedVersion == CURRENT_CURRICULUM_VERSION && moduleCount > 0 && chapterCount > 0 && pqCount > 0) {
        return
      }
      val expectedModules = CurriculumEntityMapper.buildModuleEntities()
      val expectedChapters = CurriculumEntityMapper.buildChapterEntities()
      val expectedQuestions = CurriculumEntityMapper.buildPastQuestionEntities()
      val needsRefresh =
        storedVersion != CURRENT_CURRICULUM_VERSION ||
          moduleCount != expectedModules.size ||
          chapterCount != expectedChapters.size ||
          pqCount != expectedQuestions.size

      if (needsRefresh) {
        dao.replaceCurriculum(expectedModules, expectedChapters, expectedQuestions)
        preferencesRepository?.setCurriculumVersion(CURRENT_CURRICULUM_VERSION)
      }
    } catch (e: CancellationException) {
      throw e
    } catch (_: Exception) {
      // Fallback safely if database initialization fails on first frame
    }
  }

  fun observeStructuredModules(): Flow<List<CourseModule>> =
    combine(dao.observeAllModules(), dao.observeAllChapters()) { modules, chapters ->
      if (modules.isEmpty() || chapters.isEmpty()) {
        CurriculumCatalog.tracks.flatMap { it.modules }
      } else {
        CurriculumEntityMapper.toDomainModules(modules, chapters)
      }
    }

  suspend fun fetchPastQuestionsForCbt(
    subjectId: String,
    examBoard: String,
  ): List<PracticeQuestion> {
    seedCurriculumIfNeeded()
    val fromDb =
      if (examBoard.equals("ALL", ignoreCase = true)) {
        dao.getPastQuestionsBySubject(subjectId)
      } else {
        dao.getPastQuestionsBySubjectAndBoard(subjectId, examBoard)
      }
    return if (fromDb.isNotEmpty()) {
      fromDb.map(CurriculumEntityMapper::toDomainQuestion)
    } else {
      CurriculumCatalog.pastQuestionsFor(subjectId, examBoard)
    }
  }

  fun observeProfile(userId: String): Flow<UserProfile?> = dao.observeProfile(userId)

  suspend fun ensureProfile(userId: String, displayName: String): Result<UserProfile> {
    return try {
      val existing = dao.getProfileOnce(userId)
      if (existing != null) {
        Result.success(existing)
      } else {
        val now = System.currentTimeMillis()
        val safeName = displayName.trim().ifBlank { "Scholar" }.take(80)
        val created =
          UserProfile(
            id = userId,
            userId = userId,
            displayName = safeName,
            targetExam = "BOTH",
            targetScore = 320L,
            streakDays = 1L,
            totalXp = 0L,
            createdAt = now,
            updatedAt = now,
          )
        dao.upsertProfile(created)
        Result.success(created)
      }
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  /**
   * Migrates pre-signin offline "local_scholar" data cleanly into the signed-in Google UID once,
   * then clears "local_scholar" rows so another account on the same device never inherits them.
   */
  suspend fun migrateLocalScholarToSignedInUser(
    targetUid: String,
    displayName: String = "Scholar",
  ): Result<Boolean> {
    if (targetUid.isBlank() || targetUid == UserProfile.DEFAULT_PROFILE_ID) {
      return Result.success(false)
    }
    return try {
      val sentinelKey = "${targetUid}_local_migration_done"
      if (dao.getClaimedXpEventOnce(sentinelKey) != null) {
        return Result.success(false)
      }

      val localId = UserProfile.DEFAULT_PROFILE_ID
      val localProfile = dao.getProfileOnce(localId)
      val localProgress = dao.getAllLessonProgressOnce(localId)
      val localAttempts = dao.getAllExamAttemptsOnce(localId)
      val localNotes = dao.getAllStudyNotesIncludingDeletedOnce(localId)
      val localCards = dao.getAllReviewCardsOnce(localId)
      val localPaper2 = dao.getAllPaper2AttemptsOnce(localId)
      val localClaims = dao.getAllClaimedXpEventsOnce(localId)
      val localCbt = dao.getActiveCbtSessionOnce(localId)

      val hasData =
        (localProfile != null && (localProfile.totalXp > 0L || localProfile.streakDays > 1L || localProfile.displayName != "Scholar")) ||
          localProgress.isNotEmpty() ||
          localAttempts.isNotEmpty() ||
          localNotes.isNotEmpty() ||
          localCards.isNotEmpty() ||
          localPaper2.isNotEmpty() ||
          localCbt != null

      val existingTarget = dao.getProfileOnce(targetUid)
      if (localProfile != null) {
        val now = System.currentTimeMillis()
        val mergedProfile =
          if (existingTarget == null) {
            localProfile.copy(
              id = targetUid,
              userId = targetUid,
              displayName =
                localProfile.displayName.takeIf { it.isNotBlank() && it != "Scholar" }
                  ?: displayName.ifBlank { "Scholar" }.take(80),
              updatedAt = now,
            )
          } else {
            existingTarget.copy(
              totalXp = maxOf(existingTarget.totalXp, localProfile.totalXp),
              streakDays = maxOf(existingTarget.streakDays, localProfile.streakDays),
              updatedAt = maxOf(existingTarget.updatedAt, localProfile.updatedAt),
            )
          }
        dao.upsertProfile(mergedProfile)
      } else {
        ensureProfile(targetUid, displayName)
      }

      val existingProgressMap = dao.getAllLessonProgressOnce(targetUid).associateBy { it.lessonId }
      localProgress.forEach { lp ->
        val prev = existingProgressMap[lp.lessonId]
        dao.upsertLessonProgress(
          LessonProgress(
            id = "${targetUid}_${lp.lessonId}",
            userId = targetUid,
            lessonId = lp.lessonId,
            subjectId = lp.subjectId,
            moduleId = lp.moduleId,
            completedSteps = ((prev?.completedSteps.orEmpty()) + lp.completedSteps).distinct().take(10),
            exerciseScore = maxOf(prev?.exerciseScore ?: 0L, lp.exerciseScore),
            isCompleted = (prev?.isCompleted == true) || lp.isCompleted,
            createdAt = minOf(prev?.createdAt ?: lp.createdAt, lp.createdAt),
            updatedAt = maxOf(prev?.updatedAt ?: 0L, lp.updatedAt),
          )
        )
      }

      val existingAttemptIds = dao.getAllExamAttemptsOnce(targetUid).map { it.id }.toSet()
      localAttempts.filter { it.id !in existingAttemptIds }.forEach { att ->
        dao.insertExamAttempt(att.copy(userId = targetUid))
      }

      val existingNotesMap = dao.getAllStudyNotesIncludingDeletedOnce(targetUid).associateBy { it.id }
      localNotes.forEach { note ->
        val prev = existingNotesMap[note.id]
        if (prev == null || note.updatedAt > prev.updatedAt) {
          dao.upsertStudyNote(note.copy(userId = targetUid))
        }
      }

      val existingCardMap = dao.getAllReviewCardsOnce(targetUid).associateBy { it.questionId }
      val migratedCards =
        localCards.mapNotNull { card ->
          val prev = existingCardMap[card.questionId]
          if (prev == null || card.updatedAtMillis > prev.updatedAtMillis) {
            card.copy(id = "${targetUid}_sr_${card.questionId}", userId = targetUid)
          } else null
        }
      if (migratedCards.isNotEmpty()) {
        dao.upsertReviewCards(migratedCards)
      }

      val existingPaper2Map = dao.getAllPaper2AttemptsOnce(targetUid).associateBy { it.promptId }
      localPaper2.forEach { p2 ->
        val prev = existingPaper2Map[p2.promptId]
        if (prev == null || p2.updatedAtMillis > prev.updatedAtMillis) {
          dao.upsertPaper2Attempt(p2.copy(id = "${targetUid}_${p2.promptId}", userId = targetUid))
        }
      }

      localClaims.forEach { claim ->
        val rekeyed =
          if (claim.key.startsWith("${localId}_")) {
            "${targetUid}_${claim.key.removePrefix("${localId}_")}"
          } else {
            "${targetUid}_${claim.key}"
          }
        val prev = dao.getClaimedXpEventOnce(rekeyed)
        if (prev == null || claim.awardAmount > prev.awardAmount) {
          dao.upsertClaimedXpEvent(
            claim.copy(key = rekeyed, userId = targetUid)
          )
        }
      }

      if (localCbt != null && dao.getActiveCbtSessionOnce(targetUid) == null) {
        dao.upsertActiveCbtSession(localCbt.copy(userId = targetUid))
      }

      // Clear migrated local_scholar tables so a subsequent user signing into this device stays isolated
      dao.deleteProfileForUser(localId)
      dao.deleteLessonProgressForUser(localId)
      dao.deleteExamAttemptsForUser(localId)
      dao.deleteStudyNotesForUser(localId)
      dao.deleteAllReviewCards(localId)
      dao.deletePaper2AttemptsForUser(localId)
      dao.deleteClaimedXpEventsForUser(localId)
      dao.clearActiveCbtSession(localId)

      dao.upsertClaimedXpEvent(
        ClaimedXpEventEntity(
          key = sentinelKey,
          userId = targetUid,
          awardAmount = 0L,
        )
      )
      Result.success(hasData)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun updateGoal(
    userId: String,
    displayName: String,
    targetExam: String,
    targetScore: Long,
  ): Result<Unit> {
    return try {
      val now = System.currentTimeMillis()
      val existing = dao.getProfileOnce(userId) ?: UserProfile(id = userId, userId = userId, createdAt = now)
      val safeName = displayName.trim().ifBlank { "Scholar" }.take(80)
      val safeExam = if (targetExam in listOf("ALL", "BOTH", "JAMB", "WAEC", "NECO")) targetExam else "BOTH"
      val safeScore = targetScore.coerceIn(160L, 400L)
      dao.upsertProfile(
        existing.copy(
          displayName = safeName,
          targetExam = safeExam,
          targetScore = safeScore,
          updatedAt = now,
        )
      )
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun awardXp(userId: String, xpDelta: Long, streakDays: Long): Result<Unit> {
    return try {
      val now = System.currentTimeMillis()
      val existing = dao.getProfileOnce(userId) ?: UserProfile(id = userId, userId = userId, createdAt = now)
      val safeDelta = xpDelta.coerceIn(0L, 5000L)
      val safeStreak = streakDays.coerceIn(0L, 3650L)
      val updatedXp = (existing.totalXp + safeDelta).coerceIn(0L, 1_000_000L)
      dao.upsertProfile(
        existing.copy(
          totalXp = updatedXp,
          streakDays = safeStreak,
          updatedAt = now,
        )
      )
      preferencesRepository?.recordLessonSnapshot(
        lessonId = "",
        isCompleted = false,
        totalXp = updatedXp,
        streakDays = safeStreak,
      )
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun recordXpWithAutoStreak(
    userId: String,
    xpDelta: Long,
    epochDay: Long = LocalDate.now().toEpochDay(),
  ): Result<Unit> {
    return try {
      val now = System.currentTimeMillis()
      val existing = dao.getProfileOnce(userId) ?: UserProfile(id = userId, userId = userId, createdAt = now)
      val safeDelta = xpDelta.coerceIn(0L, 5000L)
      val computedStreak =
        preferencesRepository?.recordDailyActivityXp(
          xpDelta = safeDelta,
          currentStreakFallback = existing.streakDays,
          epochDay = epochDay,
        )?.first ?: existing.streakDays.coerceAtLeast(1L)
      val updatedXp = (existing.totalXp + safeDelta).coerceIn(0L, 1_000_000L)
      dao.upsertProfile(
        existing.copy(
          totalXp = updatedXp,
          streakDays = computedStreak.coerceIn(1L, 3650L),
          updatedAt = now,
        )
      )
      preferencesRepository?.recordLessonSnapshot(
        lessonId = "",
        isCompleted = false,
        totalXp = updatedXp,
        streakDays = computedStreak,
      )
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  /**
   * Idempotent gamified lab XP reward: requires >= 60% mission accuracy and awards at most once
   * per (userId, lessonId, roundIndex) mission.
   */
  suspend fun awardGamifiedLabXp(
    userId: String,
    lessonId: String,
    roundIndex: Int,
    accuracyPct: Int,
    xpDelta: Long = 20L,
  ): Result<Boolean> {
    return try {
      if (accuracyPct < 60 || xpDelta <= 0L) {
        return Result.success(false)
      }
      val key = "${userId}_lab_${lessonId}_r${roundIndex}"
      if (dao.getClaimedXpEventOnce(key) != null) {
        return Result.success(false)
      }
      val safeDelta = xpDelta.coerceIn(1L, 100L)
      dao.upsertClaimedXpEvent(
        ClaimedXpEventEntity(
          key = key,
          userId = userId,
          awardAmount = safeDelta,
        )
      )
      recordXpWithAutoStreak(userId = userId, xpDelta = safeDelta)
      Result.success(true)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun recordCompletedLab(userId: String, labKey: String, xpDelta: Long = 25L): Result<Unit> {
    return try {
      preferencesRepository?.recordCompletedLab(labKey)
      val claimKey = "${userId}_lab_done_$labKey"
      if (xpDelta > 0L && dao.getClaimedXpEventOnce(claimKey) == null) {
        val safeDelta = xpDelta.coerceIn(1L, 100L)
        dao.upsertClaimedXpEvent(
          ClaimedXpEventEntity(
            key = claimKey,
            userId = userId,
            awardAmount = safeDelta,
          )
        )
        recordXpWithAutoStreak(userId = userId, xpDelta = safeDelta)
      }
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  // --- Paper 2 Theory Persistence ---

  fun observePaper2Attempts(userId: String): Flow<List<Paper2AttemptEntity>> =
    dao.observePaper2Attempts(userId)

  suspend fun savePaper2Attempt(
    userId: String,
    promptId: String,
    subjectId: String,
    examBoard: String,
    studentWorking: String,
    checkedRubricIndices: List<Int>,
    earnedMarks: Int,
    maxMarks: Int,
  ): Result<Unit> {
    return try {
      val now = System.currentTimeMillis()
      val safeMax = maxMarks.coerceAtLeast(1)
      val safeEarned = earnedMarks.coerceIn(0, safeMax)
      val indicesJson = JSONArray(checkedRubricIndices.distinct().sorted()).toString()
      dao.upsertPaper2Attempt(
        Paper2AttemptEntity(
          id = "${userId}_$promptId",
          userId = userId,
          promptId = promptId,
          subjectId = subjectId.take(64),
          topic = examBoard.take(64),
          studentWorking = studentWorking.take(4000),
          checkedStepIndicesJson = indicesJson,
          earnedMarks = safeEarned,
          totalMarks = safeMax,
          updatedAtMillis = now,
        )
      )
      val hasSubstantiveWorking = studentWorking.trim().length >= 15
      if (hasSubstantiveWorking && safeEarned > 0) {
        val targetReward = (15L + safeEarned * 2L).coerceAtMost(60L)
        val claimKey = "${userId}_paper2_$promptId"
        val previousClaim = dao.getClaimedXpEventOnce(claimKey)?.awardAmount ?: 0L
        val xpDelta = (targetReward - previousClaim).coerceAtLeast(0L)
        if (xpDelta > 0L) {
          dao.upsertClaimedXpEvent(
            ClaimedXpEventEntity(
              key = claimKey,
              userId = userId,
              awardAmount = previousClaim + xpDelta,
              claimedAtMillis = now,
            )
          )
          recordXpWithAutoStreak(userId = userId, xpDelta = xpDelta)
        }
      }
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  // --- Interrupted CBT Session Recovery ---

  fun observeActiveCbtSession(userId: String): Flow<ActiveCbtSessionEntity?> =
    dao.observeActiveCbtSession(userId)

  suspend fun getActiveCbtSessionOnce(userId: String): ActiveCbtSessionEntity? =
    dao.getActiveCbtSessionOnce(userId)

  suspend fun saveActiveCbtSession(session: ActiveCbtSessionEntity) {
    runCatching { dao.upsertActiveCbtSession(session) }
  }

  suspend fun clearActiveCbtSession(userId: String) {
    runCatching { dao.clearActiveCbtSession(userId) }
  }

  fun observeLessonProgress(userId: String): Flow<List<LessonProgress>> =
    dao.observeLessonProgress(userId)

  suspend fun saveLessonProgress(
    userId: String,
    lessonId: String,
    subjectId: String,
    moduleId: String,
    completedSteps: List<String>,
    exerciseScore: Long,
    isCompleted: Boolean,
  ): Result<Unit> {
    return try {
      val docId = "${userId}_$lessonId"
      val now = System.currentTimeMillis()
      val existing = dao.getLessonProgressOnce(docId)
      val boundedSteps = completedSteps.distinct().take(10)
      val boundedScore = exerciseScore.coerceIn(0L, 100L)
      dao.upsertLessonProgress(
        LessonProgress(
          id = docId,
          userId = userId,
          lessonId = lessonId,
          subjectId = subjectId.take(64),
          moduleId = moduleId.take(64),
          completedSteps = boundedSteps,
          exerciseScore = boundedScore,
          isCompleted = isCompleted,
          createdAt = existing?.createdAt ?: now,
          updatedAt = now,
        )
      )
      preferencesRepository?.recordLessonSnapshot(
        lessonId = lessonId,
        isCompleted = isCompleted,
      )
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  fun observeExamAttempts(userId: String): Flow<List<ExamAttempt>> = dao.observeExamAttempts(userId)

  suspend fun recordExamAttempt(
    userId: String,
    examType: String,
    subjectId: String,
    subjectTitle: String,
    correctCount: Long,
    totalQuestions: Long,
    durationSeconds: Long,
    weakTopics: List<String>,
  ): Result<String> {
    return try {
      val attemptId = "att_${UUID.randomUUID().toString().replace("-", "").take(20)}"
      val safeTotal = totalQuestions.coerceIn(1L, 200L)
      val safeCorrect = correctCount.coerceIn(0L, safeTotal)
      val percentage = ((safeCorrect * 100L) / safeTotal).coerceIn(0L, 100L)
      val safeExamType =
        when {
          examType.equals("WAEC", ignoreCase = true) -> "WAEC"
          examType.equals("NECO", ignoreCase = true) -> "NECO"
          examType.equals("ALL", ignoreCase = true) -> "ALL"
          else -> "JAMB"
        }
      val safeWeakTopics = weakTopics.distinct().map { it.take(64) }.take(10)
      val now = System.currentTimeMillis()
      val safeDuration = durationSeconds.coerceIn(0L, 18000L)

      dao.insertExamAttempt(
        ExamAttempt(
          id = attemptId,
          userId = userId,
          examType = safeExamType,
          subjectId = subjectId.take(64),
          subjectTitle = subjectTitle.take(100),
          correctCount = safeCorrect,
          totalQuestions = safeTotal,
          percentage = percentage,
          durationSeconds = safeDuration,
          weakTopics = safeWeakTopics,
          createdAt = now,
        )
      )
      preferencesRepository?.recordExamResultSnapshot(
        CachedExamResultSnapshot(
          subjectId = subjectId.take(64),
          subjectTitle = subjectTitle.take(100),
          examBoard = safeExamType,
          correctCount = safeCorrect.toInt(),
          totalQuestions = safeTotal.toInt(),
          percentage = percentage.toInt(),
          timeTakenSeconds = safeDuration.toInt(),
          timestampMs = now,
        )
      )
      Result.success(attemptId)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  fun observeStudyNotes(userId: String): Flow<List<StudyNote>> = dao.observeStudyNotes(userId)

  suspend fun createStudyNote(
    userId: String,
    lessonId: String,
    subjectId: String,
    title: String,
    content: String,
    isBookmarked: Boolean,
  ): Result<String> {
    return try {
      val noteId = "note_${UUID.randomUUID().toString().replace("-", "").take(20)}"
      val now = System.currentTimeMillis()
      val safeTitle = title.trim().ifBlank { "Revision Note" }.take(120)
      val safeContent = content.trim().ifBlank { "Key concept" }.take(2000)
      dao.upsertStudyNote(
        StudyNote(
          id = noteId,
          userId = userId,
          lessonId = lessonId.take(128),
          subjectId = subjectId.take(64),
          title = safeTitle,
          content = safeContent,
          isBookmarked = isBookmarked,
          createdAt = now,
          updatedAt = now,
          isDeleted = false,
          deletedAt = null,
        )
      )
      Result.success(noteId)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun updateStudyNote(
    userId: String,
    noteId: String,
    title: String,
    content: String,
    isBookmarked: Boolean,
  ): Result<Unit> {
    return try {
      val now = System.currentTimeMillis()
      val existing = dao.getStudyNoteOnce(noteId) ?: return Result.failure(IllegalStateException("Note not found"))
      val safeTitle = title.trim().ifBlank { "Revision Note" }.take(120)
      val safeContent = content.trim().ifBlank { "Key concept" }.take(2000)
      dao.upsertStudyNote(
        existing.copy(
          userId = userId,
          title = safeTitle,
          content = safeContent,
          isBookmarked = isBookmarked,
          updatedAt = now,
          isDeleted = false,
          deletedAt = null,
        )
      )
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun deleteStudyNote(userId: String, noteId: String): Result<Unit> {
    return try {
      dao.softDeleteStudyNote(userId, noteId, System.currentTimeMillis())
      Result.success(Unit)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  // --- Spaced Repetition Queue (SM-2 Scheduling on Day 1/3/7/14/30) ---

  fun observeDueReviewCards(
    userId: String,
    nowMillis: Long = System.currentTimeMillis(),
    limit: Int = 20,
  ): Flow<List<SpacedReviewCardEntity>> =
    dao.observeDueReviewCards(userId, nowMillis, limit.coerceIn(1, 50))

  fun observeAllReviewCards(userId: String): Flow<List<SpacedReviewCardEntity>> =
    dao.observeAllReviewCards(userId)

  suspend fun seedReviewCardFromQuestion(
    userId: String,
    subjectId: String,
    lessonId: String,
    question: PracticeQuestion,
    dueImmediately: Boolean = true,
  ) {
    val safeQId = sanitizeCardKey(question.id)
    val cardId = "${userId}_sr_$safeQId"
    val existing = dao.getReviewCardOnce(cardId)
    val now = System.currentTimeMillis()
    val correctOption =
      question.options.getOrElse(question.correctIndex) { "" }.ifBlank { "See solution" }
    val explanationText =
      if (question.stepByStepSolution.isNotBlank()) question.stepByStepSolution else question.hint
    if (existing == null) {
      dao.upsertReviewCard(
        SpacedReviewCardEntity(
          id = cardId,
          userId = userId,
          subjectId = subjectId.ifBlank { "general" }.take(64),
          lessonId = lessonId.ifBlank { "general" }.take(128),
          questionId = safeQId,
          topic = question.topic.ifBlank { "Review" }.take(120),
          prompt = question.question.ifBlank { "Recall question" }.take(2000),
          answer = correctOption.take(1000),
          explanation = explanationText.take(4000),
          intervalDays = 1,
          easeFactor = 2.5,
          repetitions = 0,
          dueAtMillis = if (dueImmediately) now else now + SpacedRepetitionScheduler.DAY_MILLIS,
          lastReviewedAtMillis = 0L,
          updatedAtMillis = now,
        )
      )
    } else if (dueImmediately) {
      dao.upsertReviewCard(
        existing.copy(
          intervalDays = 1,
          repetitions = 0,
          dueAtMillis = now,
          updatedAtMillis = now,
        )
      )
    }
  }

  suspend fun seedReviewCardsFromLesson(userId: String, lesson: Lesson) {
    val now = System.currentTimeMillis()
    lesson.exercises.take(2).forEachIndexed { idx, q ->
      val safeQId = sanitizeCardKey(q.id)
      val cardId = "${userId}_sr_$safeQId"
      if (dao.getReviewCardOnce(cardId) == null) {
        dao.upsertReviewCard(
          SpacedReviewCardEntity(
            id = cardId,
            userId = userId,
            subjectId = lesson.subjectId.ifBlank { "general" }.take(64),
            lessonId = lesson.id.take(128),
            questionId = safeQId,
            topic = lesson.title.ifBlank { "Review" }.take(120),
            prompt = q.question.ifBlank { "Recall question" }.take(2000),
            answer = q.options.getOrElse(q.correctIndex) { "" }.ifBlank { "See solution" }.take(1000),
            explanation = q.stepByStepSolution.take(4000),
            intervalDays = 1,
            easeFactor = 2.5,
            repetitions = 0,
            dueAtMillis = if (idx == 0) now else now + SpacedRepetitionScheduler.DAY_MILLIS,
            lastReviewedAtMillis = 0L,
            updatedAtMillis = now,
          )
        )
      }
    }

    // Seed up to 2 vocabulary cards from lesson glossary
    lesson.vocabulary.take(2).forEachIndexed { idx, vocab ->
      val safeKey = sanitizeCardKey("${lesson.id}_voc_${idx}_${vocab.term}")
      val cardId = "${userId}_sr_$safeKey"
      if (dao.getReviewCardOnce(cardId) == null) {
        dao.upsertReviewCard(
          SpacedReviewCardEntity(
            id = cardId,
            userId = userId,
            subjectId = lesson.subjectId.ifBlank { "general" }.take(64),
            lessonId = lesson.id.take(128),
            questionId = safeKey,
            topic = "${lesson.title} — Vocabulary".take(120),
            prompt = "Define '${vocab.term}' as used in ${lesson.title}".take(2000),
            answer = vocab.definition.ifBlank { vocab.simpleMeaning }.ifBlank { vocab.term }.take(1000),
            explanation = vocab.examUsage.ifBlank { vocab.simpleMeaning }.take(4000),
            intervalDays = 1,
            easeFactor = 2.5,
            repetitions = 0,
            dueAtMillis = now + ((idx + 1) * SpacedRepetitionScheduler.DAY_MILLIS),
            lastReviewedAtMillis = 0L,
            updatedAtMillis = now,
          )
        )
      }
    }

    // Seed up to 2 key formula/law cards from lesson concepts
    lesson.concepts
      .filter { !it.keyFormula.isNullOrBlank() }
      .take(2)
      .forEachIndexed { idx, concept ->
        val cleanHeading = concept.heading.replace(Regex("""^\d+\.\s+"""), "").trim()
        val safeKey = sanitizeCardKey("${lesson.id}_frm_${idx}_${cleanHeading}")
        val cardId = "${userId}_sr_$safeKey"
        if (dao.getReviewCardOnce(cardId) == null) {
          dao.upsertReviewCard(
            SpacedReviewCardEntity(
              id = cardId,
              userId = userId,
              subjectId = lesson.subjectId.ifBlank { "general" }.take(64),
              lessonId = lesson.id.take(128),
              questionId = safeKey,
              topic = "${lesson.title} — Formula".take(120),
              prompt = "State the key equation or rule for $cleanHeading".take(2000),
              answer = concept.keyFormula!!.take(1000),
              explanation = concept.explanation.ifBlank { concept.mechanismWhyHow }.take(4000),
              intervalDays = 1,
              easeFactor = 2.5,
              repetitions = 0,
              dueAtMillis = now + ((idx + 1) * SpacedRepetitionScheduler.DAY_MILLIS),
              lastReviewedAtMillis = 0L,
              updatedAtMillis = now,
            )
          )
        }
      }
  }

  /**
   * Quality: 0 = Forgot (reset 1 day), 1 = Hard (1-2 days), 2 = Good (Day 1->3->7->14->30 SM-2), 3 = Easy.
   */
  suspend fun rateSpacedReviewCard(
    cardId: String,
    quality: Int,
    nowMillis: Long = System.currentTimeMillis(),
  ): Result<SpacedReviewCardEntity> {
    return try {
      val card = dao.getReviewCardOnce(cardId) ?: return Result.failure(IllegalStateException("Card not found"))
      val outcome =
        SpacedRepetitionScheduler.computeNext(
          repetitions = card.repetitions,
          intervalDays = card.intervalDays,
          easeFactor = card.easeFactor,
          quality = quality,
        )
      val updated =
        card.copy(
          repetitions = outcome.repetitions,
          intervalDays = outcome.intervalDays,
          easeFactor = outcome.easeFactor,
          dueAtMillis = nowMillis + (outcome.intervalDays * SpacedRepetitionScheduler.DAY_MILLIS),
          lastReviewedAtMillis = nowMillis,
          updatedAtMillis = nowMillis,
        )
      dao.upsertReviewCard(updated)
      Result.success(updated)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  // --- Portable JSON Backup (SAF) & Cloud Merge ---

  suspend fun exportUserBundle(userId: String): UserSyncBundle {
    val snapshot = offlineSnapshot.first()
    val prefs = themePreferences.first()
    return UserSyncBundle(
      profile = dao.getProfileOnce(userId),
      progress = dao.getAllLessonProgressOnce(userId),
      attempts = dao.getAllExamAttemptsOnce(userId),
      notes = dao.getAllStudyNotesIncludingDeletedOnce(userId),
      reviewCards = dao.getAllReviewCardsOnce(userId),
      paper2Attempts = dao.getAllPaper2AttemptsOnce(userId),
      completedLabIds = snapshot.completedLabIds,
      placementPassedSubjects = snapshot.placementPassedSubjects,
      preferences = prefs,
    )
  }

  suspend fun applyMergedCloudBundle(
    userId: String,
    remoteProfile: UserProfile?,
    remoteProgress: List<LessonProgress>,
    remoteAttempts: List<ExamAttempt>,
    remoteNotes: List<StudyNote>,
    remoteReviewCards: List<SpacedReviewCardEntity> = emptyList(),
    remotePaper2Attempts: List<Paper2AttemptEntity> = emptyList(),
    remoteCompletedLabIds: Set<String> = emptySet(),
    remotePlacementSubjects: Set<String> = emptySet(),
    remotePreferences: ThemePreferences? = null,
  ) {
    val localProfile = dao.getProfileOnce(userId)
    if (remoteProfile != null) {
      val mergedProfile =
        if (localProfile == null) {
          remoteProfile.copy(id = userId, userId = userId)
        } else {
          localProfile.copy(
            displayName =
              if (remoteProfile.updatedAt > localProfile.updatedAt) remoteProfile.displayName
              else localProfile.displayName,
            totalXp = maxOf(localProfile.totalXp, remoteProfile.totalXp),
            streakDays = maxOf(localProfile.streakDays, remoteProfile.streakDays),
            targetScore =
              if (remoteProfile.updatedAt > localProfile.updatedAt) remoteProfile.targetScore
              else localProfile.targetScore,
            updatedAt = maxOf(localProfile.updatedAt, remoteProfile.updatedAt),
          )
        }
      dao.upsertProfile(mergedProfile)
    }

    val localProgressMap = dao.getAllLessonProgressOnce(userId).associateBy { it.lessonId }
    val completedIds = localProgressMap.values.filter { it.isCompleted }.map { it.lessonId }.toMutableSet()
    remoteProgress.forEach { remote ->
      val local = localProgressMap[remote.lessonId]
      val mergedSteps = ((local?.completedSteps.orEmpty()) + remote.completedSteps).distinct().take(10)
      val mergedScore = maxOf(local?.exerciseScore ?: 0L, remote.exerciseScore)
      val mergedDone = (local?.isCompleted == true) || remote.isCompleted
      if (mergedDone) completedIds.add(remote.lessonId)
      dao.upsertLessonProgress(
        LessonProgress(
          id = "${userId}_${remote.lessonId}",
          userId = userId,
          lessonId = remote.lessonId,
          subjectId = remote.subjectId.ifBlank { local?.subjectId.orEmpty() },
          moduleId = remote.moduleId.ifBlank { local?.moduleId.orEmpty() },
          completedSteps = mergedSteps,
          exerciseScore = mergedScore,
          isCompleted = mergedDone,
          createdAt = minOf(local?.createdAt ?: remote.createdAt, remote.createdAt),
          updatedAt = maxOf(local?.updatedAt ?: 0L, remote.updatedAt),
        )
      )
    }

    val localAttemptIds = dao.getAllExamAttemptsOnce(userId).map { it.id }.toSet()
    remoteAttempts.filter { it.id !in localAttemptIds }.forEach { remote ->
      dao.insertExamAttempt(remote.copy(userId = userId))
    }

    val localNotesMap = dao.getAllStudyNotesIncludingDeletedOnce(userId).associateBy { it.id }
    remoteNotes.forEach { remote ->
      val local = localNotesMap[remote.id]
      if (local == null || remote.updatedAt > local.updatedAt) {
        dao.upsertStudyNote(remote.copy(userId = userId))
      }
    }

    if (remoteReviewCards.isNotEmpty()) {
      val localCardMap = dao.getAllReviewCardsOnce(userId).associateBy { it.questionId }
      val toUpsert =
        remoteReviewCards.mapNotNull { remote ->
          val key = sanitizeCardKey(remote.questionId)
          val local = localCardMap[key] ?: localCardMap[remote.questionId]
          if (local == null || remote.updatedAtMillis > local.updatedAtMillis) {
            remote.copy(
              id = "${userId}_sr_$key",
              userId = userId,
              questionId = key,
            )
          } else null
        }
      if (toUpsert.isNotEmpty()) {
        dao.upsertReviewCards(toUpsert)
      }
    }

    if (remotePaper2Attempts.isNotEmpty()) {
      val localPaper2Map = dao.getAllPaper2AttemptsOnce(userId).associateBy { it.promptId }
      remotePaper2Attempts.forEach { remote ->
        val local = localPaper2Map[remote.promptId]
        if (local == null || remote.updatedAtMillis > local.updatedAtMillis) {
          dao.upsertPaper2Attempt(
            remote.copy(
              id = "${userId}_${remote.promptId}",
              userId = userId,
            )
          )
        }
      }
    }

    if (remoteCompletedLabIds.isNotEmpty()) {
      preferencesRepository?.syncCompletedLabs(remoteCompletedLabIds)
    }
    if (remotePlacementSubjects.isNotEmpty()) {
      val currentPlacements = offlineSnapshot.first().placementPassedSubjects
      preferencesRepository?.syncPlacementPassedSubjects(currentPlacements + remotePlacementSubjects)
    }
    if (remotePreferences != null) {
      setThemeMode(remotePreferences.themeMode)
      setThemePalette(remotePreferences.themePalette)
      setHighContrastBoost(remotePreferences.highContrastBoost)
      setUseDynamicColor(remotePreferences.useDynamicColor)
      setFontSizeScale(remotePreferences.fontSizeScale)
      setLineSpacingScale(remotePreferences.lineSpacingScale)
      setBoldEquations(remotePreferences.boldEquations)
      setCbtSecondsPerQuestion(remotePreferences.cbtSecondsPerQuestion)
      setCbtAutoAdvance(remotePreferences.cbtAutoAdvance)
      setCbtShowCalculator(remotePreferences.cbtShowCalculator)
      setShuffleOptionsOnRetry(remotePreferences.shuffleOptionsOnRetry)
      setMasteryPassPercent(remotePreferences.masteryPassPercent)
      setDailyXpTarget(remotePreferences.dailyXpTarget)
      setSpacedReviewBatchSize(remotePreferences.spacedReviewBatchSize)
      setTtsSpeechRate(remotePreferences.ttsSpeechRate)
    }

    val latestProfile = dao.getProfileOnce(userId)
    if (latestProfile != null) {
      preferencesRepository?.syncProgressIds(
        completedIds = completedIds,
        xp = latestProfile.totalXp,
        streakDays = latestProfile.streakDays,
      )
    }
  }

  suspend fun exportBackupJson(userId: String): Result<String> {
    return try {
      val profile = dao.getProfileOnce(userId)
      val progressList = dao.getAllLessonProgressOnce(userId)
      val attemptsList = dao.getAllExamAttemptsOnce(userId)
      val notesList = dao.getAllStudyNotesIncludingDeletedOnce(userId)
      val cardsList = dao.getAllReviewCardsOnce(userId)
      val paper2List = dao.getAllPaper2AttemptsOnce(userId)
      val snapshot = offlineSnapshot.first()
      val prefs = themePreferences.first()

      val root =
        JSONObject().apply {
          put("schemaVersion", 2)
          put("exportedAtMillis", System.currentTimeMillis())
          if (profile != null) {
            put(
              "profile",
              JSONObject().apply {
                put("displayName", profile.displayName)
                put("targetExam", profile.targetExam)
                put("targetScore", profile.targetScore)
                put("streakDays", profile.streakDays)
                put("totalXp", profile.totalXp)
              },
            )
          }
          put("placementPassedSubjects", JSONArray(snapshot.placementPassedSubjects.toList()))
          put("completedLabIds", JSONArray(snapshot.completedLabIds.toList()))
          put(
            "preferences",
            JSONObject().apply {
              put("themeMode", prefs.themeMode.name)
              put("themePalette", prefs.themePalette.name)
              put("highContrastBoost", prefs.highContrastBoost)
              put("useDynamicColor", prefs.useDynamicColor)
              put("fontSizeScale", prefs.fontSizeScale.name)
              put("lineSpacingScale", prefs.lineSpacingScale.name)
              put("boldEquations", prefs.boldEquations)
              put("cbtSecondsPerQuestion", prefs.cbtSecondsPerQuestion)
              put("cbtAutoAdvance", prefs.cbtAutoAdvance)
              put("cbtShowCalculator", prefs.cbtShowCalculator)
              put("shuffleOptionsOnRetry", prefs.shuffleOptionsOnRetry)
              put("masteryPassPercent", prefs.masteryPassPercent)
              put("dailyXpTarget", prefs.dailyXpTarget)
              put("spacedReviewBatchSize", prefs.spacedReviewBatchSize)
              put("ttsSpeechRate", prefs.ttsSpeechRate.toDouble())
            },
          )
          put(
            "lessonProgress",
            JSONArray().apply {
              progressList.forEach { lp ->
                put(
                  JSONObject().apply {
                    put("lessonId", lp.lessonId)
                    put("subjectId", lp.subjectId)
                    put("moduleId", lp.moduleId)
                    put("completedSteps", JSONArray(lp.completedSteps))
                    put("exerciseScore", lp.exerciseScore)
                    put("isCompleted", lp.isCompleted)
                    put("createdAt", lp.createdAt)
                    put("updatedAt", lp.updatedAt)
                  }
                )
              }
            },
          )
          put(
            "examAttempts",
            JSONArray().apply {
              attemptsList.forEach { att ->
                put(
                  JSONObject().apply {
                    put("id", att.id)
                    put("examType", att.examType)
                    put("subjectId", att.subjectId)
                    put("subjectTitle", att.subjectTitle)
                    put("correctCount", att.correctCount)
                    put("totalQuestions", att.totalQuestions)
                    put("percentage", att.percentage)
                    put("durationSeconds", att.durationSeconds)
                    put("weakTopics", JSONArray(att.weakTopics))
                    put("createdAt", att.createdAt)
                  }
                )
              }
            },
          )
          put(
            "studyNotes",
            JSONArray().apply {
              notesList.forEach { n ->
                put(
                  JSONObject().apply {
                    put("id", n.id)
                    put("lessonId", n.lessonId)
                    put("subjectId", n.subjectId)
                    put("title", n.title)
                    put("content", n.content)
                    put("isBookmarked", n.isBookmarked)
                    put("isDeleted", n.isDeleted)
                    if (n.deletedAt != null) put("deletedAt", n.deletedAt)
                    put("createdAt", n.createdAt)
                    put("updatedAt", n.updatedAt)
                  }
                )
              }
            },
          )
          put(
            "spacedReviewCards",
            JSONArray().apply {
              cardsList.forEach { c ->
                put(
                  JSONObject().apply {
                    put("id", c.id)
                    put("subjectId", c.subjectId)
                    put("lessonId", c.lessonId)
                    put("questionId", c.questionId)
                    put("topic", c.topic)
                    put("prompt", c.prompt)
                    put("answer", c.answer)
                    put("explanation", c.explanation)
                    put("intervalDays", c.intervalDays)
                    put("easeFactor", c.easeFactor)
                    put("repetitions", c.repetitions)
                    put("dueAtMillis", c.dueAtMillis)
                    put("lastReviewedAtMillis", c.lastReviewedAtMillis)
                    put("updatedAtMillis", c.updatedAtMillis)
                  }
                )
              }
            },
          )
          put(
            "paper2Attempts",
            JSONArray().apply {
              paper2List.forEach { p2 ->
                put(
                  JSONObject().apply {
                    put("promptId", p2.promptId)
                    put("subjectId", p2.subjectId)
                    put("topic", p2.topic)
                    put("studentWorking", p2.studentWorking)
                    put("checkedStepIndicesJson", p2.checkedStepIndicesJson)
                    put("earnedMarks", p2.earnedMarks)
                    put("totalMarks", p2.totalMarks)
                    put("updatedAtMillis", p2.updatedAtMillis)
                  }
                )
              }
            },
          )
        }
      Result.success(root.toString(2))
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  suspend fun importBackupJson(userId: String, rawJson: String): Result<Int> {
    return try {
      val root = JSONObject(rawJson)
      var restoredCount = 0
      val profileObj = root.optJSONObject("profile")
      if (profileObj != null) {
        val now = System.currentTimeMillis()
        val existing = dao.getProfileOnce(userId) ?: UserProfile(id = userId, userId = userId, createdAt = now)
        val merged =
          existing.copy(
            displayName = profileObj.optString("displayName", existing.displayName).take(80),
            targetExam = profileObj.optString("targetExam", existing.targetExam),
            targetScore = profileObj.optLong("targetScore", existing.targetScore).coerceIn(160L, 400L),
            streakDays = maxOf(existing.streakDays, profileObj.optLong("streakDays", 1L)),
            totalXp = maxOf(existing.totalXp, profileObj.optLong("totalXp", 0L)),
            updatedAt = now,
          )
        dao.upsertProfile(merged)
        restoredCount++
      }

      root.optJSONArray("placementPassedSubjects")?.let { arr ->
        val placement = (0 until arr.length()).mapNotNull { arr.optString(it).takeIf(String::isNotBlank) }.toSet()
        if (placement.isNotEmpty()) {
          preferencesRepository?.syncPlacementPassedSubjects(placement)
        }
      }

      root.optJSONArray("completedLabIds")?.let { arr ->
        val labs = (0 until arr.length()).mapNotNull { arr.optString(it).takeIf(String::isNotBlank) }.toSet()
        if (labs.isNotEmpty()) {
          preferencesRepository?.syncCompletedLabs(labs)
        }
      }

      root.optJSONObject("preferences")?.let { p ->
        ThemeMode.entries.find { it.name == p.optString("themeMode") }?.let { setThemeMode(it) }
        ThemePalette.entries.find { it.name == p.optString("themePalette") }?.let { setThemePalette(it) }
        if (p.has("highContrastBoost")) setHighContrastBoost(p.optBoolean("highContrastBoost"))
        if (p.has("useDynamicColor")) setUseDynamicColor(p.optBoolean("useDynamicColor"))
        FontSizeScale.entries.find { it.name == p.optString("fontSizeScale") }?.let { setFontSizeScale(it) }
        LineSpacingScale.entries.find { it.name == p.optString("lineSpacingScale") }?.let { setLineSpacingScale(it) }
        if (p.has("boldEquations")) setBoldEquations(p.optBoolean("boldEquations"))
        if (p.has("cbtSecondsPerQuestion")) setCbtSecondsPerQuestion(p.optInt("cbtSecondsPerQuestion", 60))
        if (p.has("cbtAutoAdvance")) setCbtAutoAdvance(p.optBoolean("cbtAutoAdvance"))
        if (p.has("cbtShowCalculator")) setCbtShowCalculator(p.optBoolean("cbtShowCalculator"))
        if (p.has("shuffleOptionsOnRetry")) setShuffleOptionsOnRetry(p.optBoolean("shuffleOptionsOnRetry"))
        if (p.has("masteryPassPercent")) setMasteryPassPercent(p.optInt("masteryPassPercent", 80))
        if (p.has("dailyXpTarget")) setDailyXpTarget(p.optInt("dailyXpTarget", 100))
        if (p.has("spacedReviewBatchSize")) setSpacedReviewBatchSize(p.optInt("spacedReviewBatchSize", 10))
        if (p.has("ttsSpeechRate")) setTtsSpeechRate(p.optDouble("ttsSpeechRate", 0.96).toFloat())
      }

      val completedIds = mutableSetOf<String>()
      root.optJSONArray("lessonProgress")?.let { arr ->
        for (i in 0 until arr.length()) {
          val obj = arr.optJSONObject(i) ?: continue
          val lessonId = obj.optString("lessonId")
          if (lessonId.isBlank()) continue
          val stepsArr = obj.optJSONArray("completedSteps")
          val steps =
            if (stepsArr != null) List(stepsArr.length()) { idx -> stepsArr.optString(idx) }.filter { it.isNotBlank() }
            else emptyList()
          val done = obj.optBoolean("isCompleted", false)
          if (done) completedIds.add(lessonId)
          dao.upsertLessonProgress(
            LessonProgress(
              id = "${userId}_$lessonId",
              userId = userId,
              lessonId = lessonId,
              subjectId = obj.optString("subjectId"),
              moduleId = obj.optString("moduleId"),
              completedSteps = steps,
              exerciseScore = obj.optLong("exerciseScore", 0L).coerceIn(0L, 100L),
              isCompleted = done,
              createdAt = obj.optLong("createdAt", System.currentTimeMillis()),
              updatedAt = obj.optLong("updatedAt", System.currentTimeMillis()),
            )
          )
          restoredCount++
        }
      }

      root.optJSONArray("examAttempts")?.let { arr ->
        for (i in 0 until arr.length()) {
          val obj = arr.optJSONObject(i) ?: continue
          val id = obj.optString("id").ifBlank { "att_imp_$i" }
          val weakArr = obj.optJSONArray("weakTopics")
          val weak =
            if (weakArr != null) List(weakArr.length()) { idx -> weakArr.optString(idx) }.filter { it.isNotBlank() }
            else emptyList()
          dao.insertExamAttempt(
            ExamAttempt(
              id = id,
              userId = userId,
              examType = obj.optString("examType", "JAMB"),
              subjectId = obj.optString("subjectId"),
              subjectTitle = obj.optString("subjectTitle"),
              correctCount = obj.optLong("correctCount", 0L),
              totalQuestions = obj.optLong("totalQuestions", 1L).coerceAtLeast(1L),
              percentage = obj.optLong("percentage", 0L),
              durationSeconds = obj.optLong("durationSeconds", 0L),
              weakTopics = weak,
              createdAt = obj.optLong("createdAt", System.currentTimeMillis()),
            )
          )
          restoredCount++
        }
      }

      root.optJSONArray("studyNotes")?.let { arr ->
        for (i in 0 until arr.length()) {
          val obj = arr.optJSONObject(i) ?: continue
          val id = obj.optString("id").ifBlank { "note_imp_$i" }
          val isDeleted = obj.optBoolean("isDeleted", false)
          val deletedAt = if (obj.has("deletedAt") && !obj.isNull("deletedAt")) obj.optLong("deletedAt") else null
          dao.upsertStudyNote(
            StudyNote(
              id = id,
              userId = userId,
              lessonId = obj.optString("lessonId"),
              subjectId = obj.optString("subjectId"),
              title = obj.optString("title", "Saved Note"),
              content = obj.optString("content", ""),
              isBookmarked = obj.optBoolean("isBookmarked", true),
              createdAt = obj.optLong("createdAt", System.currentTimeMillis()),
              updatedAt = obj.optLong("updatedAt", System.currentTimeMillis()),
              isDeleted = isDeleted,
              deletedAt = deletedAt,
            )
          )
          restoredCount++
        }
      }

      root.optJSONArray("spacedReviewCards")?.let { arr ->
        val restoredCards = mutableListOf<SpacedReviewCardEntity>()
        for (i in 0 until arr.length()) {
          val obj = arr.optJSONObject(i) ?: continue
          val qId = sanitizeCardKey(obj.optString("questionId").ifBlank { "q_$i" })
          restoredCards +=
            SpacedReviewCardEntity(
              id = "${userId}_sr_$qId",
              userId = userId,
              subjectId = obj.optString("subjectId"),
              lessonId = obj.optString("lessonId"),
              questionId = qId,
              topic = obj.optString("topic"),
              prompt = obj.optString("prompt"),
              answer = obj.optString("answer"),
              explanation = obj.optString("explanation"),
              intervalDays = obj.optInt("intervalDays", 1),
              easeFactor = obj.optDouble("easeFactor", 2.5),
              repetitions = obj.optInt("repetitions", 0),
              dueAtMillis = obj.optLong("dueAtMillis", System.currentTimeMillis()),
              lastReviewedAtMillis = obj.optLong("lastReviewedAtMillis", 0L),
              updatedAtMillis = obj.optLong("updatedAtMillis", System.currentTimeMillis()),
            )
        }
        if (restoredCards.isNotEmpty()) {
          dao.upsertReviewCards(restoredCards)
          restoredCount += restoredCards.size
        }
      }

      root.optJSONArray("paper2Attempts")?.let { arr ->
        for (i in 0 until arr.length()) {
          val obj = arr.optJSONObject(i) ?: continue
          val promptId = obj.optString("promptId")
          if (promptId.isBlank()) continue
          dao.upsertPaper2Attempt(
            Paper2AttemptEntity(
              id = "${userId}_$promptId",
              userId = userId,
              promptId = promptId,
              subjectId = obj.optString("subjectId"),
              topic = obj.optString("topic", obj.optString("examBoard", "WAEC")),
              studentWorking = obj.optString("studentWorking"),
              checkedStepIndicesJson = obj.optString("checkedStepIndicesJson", obj.optString("checkedIndicesCsv", "[]")),
              earnedMarks = obj.optInt("earnedMarks", 0),
              totalMarks = obj.optInt("totalMarks", obj.optInt("maxMarks", 1)).coerceAtLeast(1),
              updatedAtMillis = obj.optLong("updatedAtMillis", obj.optLong("updatedAt", System.currentTimeMillis())),
            )
          )
          restoredCount++
        }
      }

      val p = dao.getProfileOnce(userId)
      if (p != null) {
        preferencesRepository?.syncProgressIds(completedIds, p.totalXp, p.streakDays)
      }
      Result.success(restoredCount)
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Result.failure(e)
    }
  }

  private fun sanitizeCardKey(raw: String): String {
    val cleaned = raw.replace(INVALID_CARD_KEY_CHARS, "_").trim('_')
    return cleaned.ifBlank { "card_${raw.hashCode().toUInt()}" }.take(120)
  }

  internal companion object {
    const val CURRENT_CURRICULUM_VERSION = 41
    private const val DAY_MILLIS = SpacedRepetitionScheduler.DAY_MILLIS
    private val INVALID_CARD_KEY_CHARS = Regex("[^a-zA-Z0-9_\\-]")
  }
}
