package com.example.data.remote

import android.content.Context
import android.util.Log
import androidx.credentials.ClearCredentialStateRequest
import androidx.credentials.CredentialManager
import androidx.credentials.CustomCredential
import androidx.credentials.GetCredentialRequest
import androidx.credentials.exceptions.GetCredentialException
import com.example.R
import com.example.data.local.FontSizeScale
import com.example.data.local.LineSpacingScale
import com.example.data.local.ThemeMode
import com.example.data.local.ThemePalette
import com.example.data.local.ThemePreferences
import com.example.data.model.ExamAttempt
import com.example.data.model.LessonProgress
import com.example.data.model.Paper2AttemptEntity
import com.example.data.model.SpacedReviewCardEntity
import com.example.data.model.StudyNote
import com.example.data.model.UserProfile
import com.example.data.repository.MeritPrepRepository
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption
import com.google.android.libraries.identity.googleid.GoogleIdTokenCredential
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await
import org.json.JSONArray

data class GoogleUserSnapshot(
  val uid: String,
  val displayName: String,
  val email: String?,
)

data class CloudSyncResultSummary(
  val syncedProgressCount: Int,
  val syncedAttemptsCount: Int,
  val syncedNotesCount: Int,
  val syncedCardsCount: Int = 0,
  val syncedPaper2Count: Int = 0,
)

object MeritPrepCloudSync {
  private const val TAG = "MeritPrepCloudSync"

  fun currentGoogleUser(): GoogleUserSnapshot? {
    val user = runCatching { Firebase.auth.currentUser }.getOrNull() ?: return null
    return GoogleUserSnapshot(
      uid = user.uid,
      displayName = user.displayName?.takeIf { it.isNotBlank() } ?: "Scholar",
      email = user.email,
    )
  }

  fun observeAuthState(): Flow<GoogleUserSnapshot?> = callbackFlow {
    val auth = runCatching { Firebase.auth }.getOrNull()
    if (auth == null) {
      trySend(null)
      close()
      return@callbackFlow
    }
    val listener =
      FirebaseAuth.AuthStateListener { firebaseAuth ->
        val fbUser = firebaseAuth.currentUser
        trySend(
          fbUser?.let {
            GoogleUserSnapshot(
              uid = it.uid,
              displayName = it.displayName?.takeIf { n -> n.isNotBlank() } ?: "Scholar",
              email = it.email,
            )
          }
        )
      }
    auth.addAuthStateListener(listener)
    awaitClose { auth.removeAuthStateListener(listener) }
  }

  suspend fun signInWithGoogle(activityContext: Context): Result<GoogleUserSnapshot> {
    return try {
      val webClientId = activityContext.getString(R.string.default_web_client_id)
      val googleOption =
        GetSignInWithGoogleOption.Builder(webClientId)
          .build()
      val request = GetCredentialRequest.Builder().addCredentialOption(googleOption).build()
      val credentialManager = CredentialManager.create(activityContext)
      val response = credentialManager.getCredential(activityContext, request)
      val credential = response.credential
      if (credential is CustomCredential &&
        credential.type == GoogleIdTokenCredential.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL
      ) {
        val googleCred = GoogleIdTokenCredential.createFrom(credential.data)
        val firebaseCred = GoogleAuthProvider.getCredential(googleCred.idToken, null)
        val authResult = Firebase.auth.signInWithCredential(firebaseCred).await()
        val fbUser = authResult.user
          ?: return Result.failure(IllegalStateException("Google authentication completed without user handle"))
        Result.success(
          GoogleUserSnapshot(
            uid = fbUser.uid,
            displayName = fbUser.displayName?.takeIf { it.isNotBlank() } ?: "Scholar",
            email = fbUser.email,
          )
        )
      } else {
        Result.failure(IllegalStateException("Unexpected credential type received"))
      }
    } catch (e: CancellationException) {
      throw e
    } catch (e: GetCredentialException) {
      Log.w(TAG, "CredentialManager Google Sign-In canceled/failed", e)
      Result.failure(IllegalStateException(e.message ?: "Google Sign-In was canceled"))
    } catch (e: Exception) {
      Log.w(TAG, "Google Sign-In failed", e)
      Result.failure(e)
    }
  }

  suspend fun signOut(context: Context) {
    runCatching { Firebase.auth.signOut() }
    runCatching {
      CredentialManager.create(context).clearCredentialState(ClearCredentialStateRequest())
    }
  }

  suspend fun syncNow(
    context: Context,
    repository: MeritPrepRepository,
    localUserId: String,
  ): Result<CloudSyncResultSummary> {
    return try {
      val fbUser = Firebase.auth.currentUser
        ?: return Result.failure(IllegalStateException("Please sign in with Google before syncing."))
      val uid = fbUser.uid
      val db = FirebaseFirestore.getInstance(context.getString(R.string.firestore_database_id))
      val userDoc = db.collection("users").document(uid)

      // 1. Pull remote state first so multi-device progress is preserved cleanly
      val remoteProfileSnap = userDoc.get().await()
      val remoteProfile =
        if (remoteProfileSnap.exists()) {
          UserProfile(
            id = localUserId,
            userId = localUserId,
            displayName = remoteProfileSnap.getString("displayName") ?: "Scholar",
            targetExam = remoteProfileSnap.getString("targetExam") ?: "BOTH",
            targetScore = remoteProfileSnap.getLong("targetScore") ?: 320L,
            streakDays = remoteProfileSnap.getLong("streakDays") ?: 1L,
            totalXp = remoteProfileSnap.getLong("totalXp") ?: 0L,
            createdAt = remoteProfileSnap.getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis(),
            updatedAt = remoteProfileSnap.getTimestamp("updatedAt")?.toDate()?.time ?: System.currentTimeMillis(),
          )
        } else null

      val remoteProgressSnap = userDoc.collection("lessonProgress").get().await()
      val remoteProgressExistingIds = mutableSetOf<String>()
      val remoteProgress =
        remoteProgressSnap.documents.mapNotNull { doc ->
          val lessonId = doc.getString("lessonId") ?: return@mapNotNull null
          remoteProgressExistingIds += lessonId
          val rawSteps = doc.get("completedSteps") as? List<*>
          LessonProgress(
            id = "${localUserId}_$lessonId",
            userId = localUserId,
            lessonId = lessonId,
            subjectId = doc.getString("subjectId") ?: "",
            moduleId = doc.getString("moduleId") ?: "",
            completedSteps = rawSteps?.mapNotNull { it as? String }.orEmpty(),
            exerciseScore = doc.getLong("exerciseScore") ?: 0L,
            isCompleted = doc.getBoolean("isCompleted") ?: false,
            createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis(),
            updatedAt = doc.getTimestamp("updatedAt")?.toDate()?.time ?: System.currentTimeMillis(),
          )
        }

      val remoteAttemptsSnap = userDoc.collection("examAttempts").get().await()
      val remoteAttempts =
        remoteAttemptsSnap.documents.mapNotNull { doc ->
          val rawWeak = doc.get("weakTopics") as? List<*>
          ExamAttempt(
            id = doc.id,
            userId = localUserId,
            examType = doc.getString("examType") ?: "JAMB",
            subjectId = doc.getString("subjectId") ?: "",
            subjectTitle = doc.getString("subjectTitle") ?: "",
            correctCount = doc.getLong("correctCount") ?: 0L,
            totalQuestions = (doc.getLong("totalQuestions") ?: 1L).coerceAtLeast(1L),
            percentage = doc.getLong("percentage") ?: 0L,
            durationSeconds = doc.getLong("durationSeconds") ?: 0L,
            weakTopics = rawWeak?.mapNotNull { it as? String }.orEmpty(),
            createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis(),
          )
        }

      val remoteNotesSnap = userDoc.collection("studyNotes").get().await()
      val remoteNotesExistingIds = mutableSetOf<String>()
      val remoteNotes =
        remoteNotesSnap.documents.mapNotNull { doc ->
          remoteNotesExistingIds += doc.id
          StudyNote(
            id = doc.id,
            userId = localUserId,
            lessonId = doc.getString("lessonId") ?: "",
            subjectId = doc.getString("subjectId") ?: "",
            title = doc.getString("title") ?: "Note",
            content = doc.getString("content") ?: "",
            isBookmarked = doc.getBoolean("isBookmarked") ?: false,
            createdAt = doc.getTimestamp("createdAt")?.toDate()?.time ?: System.currentTimeMillis(),
            updatedAt = doc.getTimestamp("updatedAt")?.toDate()?.time ?: System.currentTimeMillis(),
            isDeleted = doc.getBoolean("isDeleted") ?: false,
            deletedAt = doc.getLong("deletedAt"),
          )
        }

      val remoteCardsSnap = userDoc.collection("spacedReviewCards").get().await()
      val remoteCardExistingKeys = mutableSetOf<String>()
      val remoteReviewCards =
        remoteCardsSnap.documents.mapNotNull { doc ->
          val qId = doc.getString("questionId") ?: doc.id
          remoteCardExistingKeys += qId
          SpacedReviewCardEntity(
            id = "${localUserId}_sr_$qId",
            userId = localUserId,
            subjectId = doc.getString("subjectId") ?: "general",
            lessonId = doc.getString("lessonId") ?: "general",
            questionId = qId,
            topic = doc.getString("topic") ?: "Review",
            prompt = doc.getString("prompt") ?: "",
            answer = doc.getString("answer") ?: "",
            explanation = doc.getString("explanation") ?: "",
            intervalDays = (doc.getLong("intervalDays") ?: 1L).toInt().coerceIn(1, 3650),
            easeFactor = (doc.getDouble("easeFactor") ?: 2.5).coerceIn(1.3, 4.0),
            repetitions = (doc.getLong("repetitions") ?: 0L).toInt().coerceIn(0, 1000),
            dueAtMillis = doc.getLong("dueAtMillis") ?: System.currentTimeMillis(),
            lastReviewedAtMillis = doc.getLong("lastReviewedAtMillis") ?: 0L,
            updatedAtMillis = doc.getTimestamp("updatedAt")?.toDate()?.time ?: System.currentTimeMillis(),
          )
        }

      val remotePaper2Snap = userDoc.collection("paper2Attempts").get().await()
      val remotePaper2ExistingIds = mutableSetOf<String>()
      val remotePaper2Attempts =
        remotePaper2Snap.documents.mapNotNull { doc ->
          val promptId = doc.getString("promptId") ?: doc.id
          remotePaper2ExistingIds += promptId
          Paper2AttemptEntity(
            id = "${localUserId}_$promptId",
            userId = localUserId,
            promptId = promptId,
            subjectId = doc.getString("subjectId") ?: "",
            topic = doc.getString("topic") ?: "WAEC",
            studentWorking = doc.getString("studentWorking") ?: "",
            checkedStepIndicesJson = doc.getString("checkedStepIndicesJson") ?: "[]",
            earnedMarks = (doc.getLong("earnedMarks") ?: 0L).toInt().coerceIn(0, 100),
            totalMarks = (doc.getLong("totalMarks") ?: 1L).toInt().coerceIn(1, 100),
            updatedAtMillis = doc.getTimestamp("updatedAt")?.toDate()?.time ?: System.currentTimeMillis(),
          )
        }

      val syncStateRef = userDoc.collection("syncState").document("preferences")
      val remoteSyncStateSnap = syncStateRef.get().await()
      val remoteSyncStateExists = remoteSyncStateSnap.exists()
      val remoteCompletedLabs =
        if (remoteSyncStateExists) {
          parseStringArrayJson(remoteSyncStateSnap.getString("completedLabIdsJson"))
        } else emptySet()
      val remotePlacementSubjects =
        if (remoteSyncStateExists) {
          (remoteSyncStateSnap.get("placementPassedSubjects") as? List<*>)
            ?.mapNotNull { it as? String }
            ?.toSet()
            .orEmpty()
        } else emptySet()
      val remotePreferences =
        if (remoteSyncStateExists) {
          val localPrefsUpdated =
            (remoteSyncStateSnap.getTimestamp("updatedAt")?.toDate()?.time ?: 0L) > 0L
          if (localPrefsUpdated) {
            ThemePreferences(
              themeMode = enumByNameOrDefault(remoteSyncStateSnap.getString("themeMode"), ThemeMode.SYSTEM),
              themePalette = enumByNameOrDefault(remoteSyncStateSnap.getString("themePalette"), ThemePalette.ROYAL_INDIGO),
              highContrastBoost = remoteSyncStateSnap.getBoolean("highContrastBoost") ?: false,
              useDynamicColor = remoteSyncStateSnap.getBoolean("useDynamicColor") ?: true,
              fontSizeScale = enumByNameOrDefault(remoteSyncStateSnap.getString("fontSizeScale"), FontSizeScale.STANDARD),
              lineSpacingScale = enumByNameOrDefault(remoteSyncStateSnap.getString("lineSpacingScale"), LineSpacingScale.STANDARD),
              boldEquations = remoteSyncStateSnap.getBoolean("boldEquations") ?: false,
              cbtSecondsPerQuestion = (remoteSyncStateSnap.getLong("cbtSecondsPerQuestion") ?: 60L).toInt().coerceIn(30, 120),
              cbtAutoAdvance = remoteSyncStateSnap.getBoolean("cbtAutoAdvance") ?: false,
              cbtShowCalculator = remoteSyncStateSnap.getBoolean("cbtShowCalculator") ?: true,
              shuffleOptionsOnRetry = remoteSyncStateSnap.getBoolean("shuffleOptionsOnRetry") ?: true,
              masteryPassPercent = (remoteSyncStateSnap.getLong("masteryPassPercent") ?: 80L).toInt().coerceIn(65, 95),
              dailyXpTarget = (remoteSyncStateSnap.getLong("dailyXpTarget") ?: 100L).toInt().coerceIn(50, 500),
              spacedReviewBatchSize = (remoteSyncStateSnap.getLong("spacedReviewBatchSize") ?: 10L).toInt().coerceIn(5, 30),
              ttsSpeechRate = (remoteSyncStateSnap.getDouble("ttsSpeechRate") ?: 0.96).toFloat().coerceIn(0.6f, 1.5f),
            )
          } else null
        } else null

      repository.applyMergedCloudBundle(
        userId = localUserId,
        remoteProfile = remoteProfile,
        remoteProgress = remoteProgress,
        remoteAttempts = remoteAttempts,
        remoteNotes = remoteNotes,
        remoteReviewCards = remoteReviewCards,
        remotePaper2Attempts = remotePaper2Attempts,
        remoteCompletedLabIds = remoteCompletedLabs,
        remotePlacementSubjects = remotePlacementSubjects,
        remotePreferences = remotePreferences,
      )

      // 2. Push merged local state back to Firestore adhering strictly to firestore.rules
      val mergedBundle = repository.exportUserBundle(localUserId)
      val profileToPush = mergedBundle.profile ?: UserProfile(displayName = fbUser.displayName ?: "Scholar")
      val safeTargetExam =
        when (profileToPush.targetExam.uppercase()) {
          "JAMB" -> "JAMB"
          "WAEC" -> "WAEC"
          "NECO" -> "NECO"
          "ALL" -> "ALL"
          else -> "BOTH"
        }
      if (remoteProfileSnap.exists()) {
        userDoc.update(
          mapOf(
            "displayName" to profileToPush.displayName.ifBlank { "Scholar" }.take(80),
            "targetExam" to safeTargetExam,
            "targetScore" to profileToPush.targetScore.coerceIn(160L, 400L),
            "streakDays" to profileToPush.streakDays.coerceIn(0L, 3650L),
            "totalXp" to profileToPush.totalXp.coerceIn(0L, 1_000_000L),
            "updatedAt" to FieldValue.serverTimestamp(),
          )
        ).await()
      } else {
        userDoc.set(
          mapOf(
            "userId" to uid,
            "displayName" to profileToPush.displayName.ifBlank { "Scholar" }.take(80),
            "targetExam" to safeTargetExam,
            "targetScore" to profileToPush.targetScore.coerceIn(160L, 400L),
            "streakDays" to profileToPush.streakDays.coerceIn(0L, 3650L),
            "totalXp" to profileToPush.totalXp.coerceIn(0L, 1_000_000L),
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp(),
          )
        ).await()
      }

      mergedBundle.progress.forEach { lp ->
        if (lp.lessonId.matches(VALID_ID_REGEX) && lp.subjectId.isNotBlank() && lp.moduleId.isNotBlank()) {
          val ref = userDoc.collection("lessonProgress").document(lp.lessonId)
          if (lp.lessonId in remoteProgressExistingIds) {
            ref.update(
              mapOf(
                "completedSteps" to lp.completedSteps.map { it.take(64) }.take(10),
                "exerciseScore" to lp.exerciseScore.coerceIn(0L, 100L),
                "isCompleted" to lp.isCompleted,
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          } else {
            ref.set(
              mapOf(
                "userId" to uid,
                "lessonId" to lp.lessonId,
                "subjectId" to lp.subjectId.take(64),
                "moduleId" to lp.moduleId.take(64),
                "completedSteps" to lp.completedSteps.map { it.take(64) }.take(10),
                "exerciseScore" to lp.exerciseScore.coerceIn(0L, 100L),
                "isCompleted" to lp.isCompleted,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          }
        }
      }

      val remoteAttemptIds = remoteAttempts.map { it.id }.toSet()
      mergedBundle.attempts.filter { it.id !in remoteAttemptIds && it.id.matches(VALID_ID_REGEX) }.forEach { att ->
        val safeBoard =
          when (att.examType.uppercase()) {
            "WAEC" -> "WAEC"
            "NECO" -> "NECO"
            "ALL" -> "ALL"
            else -> "JAMB"
          }
        val total = att.totalQuestions.coerceIn(1L, 200L)
        val correct = att.correctCount.coerceIn(0L, total)
        val payload =
          mapOf(
            "userId" to uid,
            "examType" to safeBoard,
            "subjectId" to att.subjectId.ifBlank { "general" }.take(64),
            "subjectTitle" to att.subjectTitle.ifBlank { "CBT Mock (${att.examType})" }.take(100),
            "correctCount" to correct,
            "totalQuestions" to total,
            "percentage" to ((correct * 100L) / total).coerceIn(0L, 100L),
            "durationSeconds" to att.durationSeconds.coerceIn(0L, 18000L),
            "weakTopics" to att.weakTopics.map { it.take(64) }.take(10),
            "createdAt" to FieldValue.serverTimestamp(),
          )
        userDoc.collection("examAttempts").document(att.id).set(payload).await()
      }

      mergedBundle.notes.forEach { note ->
        if (note.id.matches(VALID_ID_REGEX)) {
          val ref = userDoc.collection("studyNotes").document(note.id)
          val deletedAtVal =
            if (note.isDeleted) (note.deletedAt ?: System.currentTimeMillis()).coerceIn(0L, 4_102_444_800_000L)
            else null
          if (note.id in remoteNotesExistingIds) {
            val updateMap =
              mutableMapOf<String, Any>(
                "title" to note.title.ifBlank { "Formula Note" }.take(120),
                "content" to note.content.ifBlank { "Saved concept" }.take(2000),
                "isBookmarked" to note.isBookmarked,
                "isDeleted" to note.isDeleted,
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            if (deletedAtVal != null) {
              updateMap["deletedAt"] = deletedAtVal
            } else {
              updateMap["deletedAt"] = FieldValue.delete()
            }
            ref.update(updateMap).await()
          } else {
            val createMap =
              mutableMapOf<String, Any>(
                "userId" to uid,
                "lessonId" to note.lessonId.ifBlank { "general" }.take(128),
                "subjectId" to note.subjectId.ifBlank { "general" }.take(64),
                "title" to note.title.ifBlank { "Formula Note" }.take(120),
                "content" to note.content.ifBlank { "Saved concept" }.take(2000),
                "isBookmarked" to note.isBookmarked,
                "isDeleted" to note.isDeleted,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            if (deletedAtVal != null) {
              createMap["deletedAt"] = deletedAtVal
            }
            ref.set(createMap).await()
          }
        }
      }

      mergedBundle.reviewCards.forEach { card ->
        val cardKey = card.questionId
        if (cardKey.matches(VALID_ID_REGEX)) {
          val ref = userDoc.collection("spacedReviewCards").document(cardKey)
          val safeSubject = card.subjectId.ifBlank { "general" }.take(64)
          val safeLesson = card.lessonId.ifBlank { "general" }.take(128)
          val safeTopic = card.topic.ifBlank { "Review" }.take(120)
          val safePrompt = card.prompt.ifBlank { "Review item" }.take(2000)
          val safeAnswer = card.answer.ifBlank { "See solution" }.take(1000)
          val safeExplanation = card.explanation.take(4000)
          val safeInterval = card.intervalDays.coerceIn(1, 3650)
          val safeEase = card.easeFactor.coerceIn(1.3, 4.0)
          val safeReps = card.repetitions.coerceIn(0, 1000)
          val safeDue = card.dueAtMillis.coerceAtLeast(0L)
          val safeLast = card.lastReviewedAtMillis.coerceAtLeast(0L)
          if (cardKey in remoteCardExistingKeys) {
            ref.update(
              mapOf(
                "subjectId" to safeSubject,
                "lessonId" to safeLesson,
                "topic" to safeTopic,
                "prompt" to safePrompt,
                "answer" to safeAnswer,
                "explanation" to safeExplanation,
                "intervalDays" to safeInterval,
                "easeFactor" to safeEase,
                "repetitions" to safeReps,
                "dueAtMillis" to safeDue,
                "lastReviewedAtMillis" to safeLast,
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          } else {
            ref.set(
              mapOf(
                "userId" to uid,
                "subjectId" to safeSubject,
                "lessonId" to safeLesson,
                "questionId" to cardKey,
                "topic" to safeTopic,
                "prompt" to safePrompt,
                "answer" to safeAnswer,
                "explanation" to safeExplanation,
                "intervalDays" to safeInterval,
                "easeFactor" to safeEase,
                "repetitions" to safeReps,
                "dueAtMillis" to safeDue,
                "lastReviewedAtMillis" to safeLast,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          }
        }
      }

      mergedBundle.paper2Attempts.forEach { p2 ->
        if (p2.promptId.matches(VALID_ID_REGEX)) {
          val ref = userDoc.collection("paper2Attempts").document(p2.promptId)
          val safeTotal = p2.totalMarks.coerceIn(1, 100)
          val safeEarned = p2.earnedMarks.coerceIn(0, safeTotal)
          val safeJson = p2.checkedStepIndicesJson.take(512).ifBlank { "[]" }
          if (p2.promptId in remotePaper2ExistingIds) {
            ref.update(
              mapOf(
                "subjectId" to p2.subjectId.ifBlank { "general" }.take(64),
                "topic" to p2.topic.ifBlank { "WAEC" }.take(64),
                "studentWorking" to p2.studentWorking.take(4000),
                "checkedStepIndicesJson" to safeJson,
                "earnedMarks" to safeEarned,
                "totalMarks" to safeTotal,
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          } else {
            ref.set(
              mapOf(
                "userId" to uid,
                "promptId" to p2.promptId,
                "subjectId" to p2.subjectId.ifBlank { "general" }.take(64),
                "topic" to p2.topic.ifBlank { "WAEC" }.take(64),
                "studentWorking" to p2.studentWorking.take(4000),
                "checkedStepIndicesJson" to safeJson,
                "earnedMarks" to safeEarned,
                "totalMarks" to safeTotal,
                "createdAt" to FieldValue.serverTimestamp(),
                "updatedAt" to FieldValue.serverTimestamp(),
              )
            ).await()
          }
        }
      }

      val prefs = mergedBundle.preferences
      val labsJson =
        JSONArray((mergedBundle.completedLabIds + remoteCompletedLabs).toList())
          .toString()
          .take(16384)
      val placementList =
        (mergedBundle.placementPassedSubjects + remotePlacementSubjects)
          .map { it.take(64) }
          .filter { it.isNotBlank() }
          .take(10)
      if (remoteSyncStateExists) {
        syncStateRef.update(
          mapOf(
            "completedLabIdsJson" to labsJson,
            "placementPassedSubjects" to placementList,
            "themeMode" to prefs.themeMode.name,
            "themePalette" to prefs.themePalette.name,
            "highContrastBoost" to prefs.highContrastBoost,
            "useDynamicColor" to prefs.useDynamicColor,
            "fontSizeScale" to prefs.fontSizeScale.name,
            "lineSpacingScale" to prefs.lineSpacingScale.name,
            "boldEquations" to prefs.boldEquations,
            "cbtSecondsPerQuestion" to prefs.cbtSecondsPerQuestion.coerceIn(30, 120),
            "cbtAutoAdvance" to prefs.cbtAutoAdvance,
            "cbtShowCalculator" to prefs.cbtShowCalculator,
            "shuffleOptionsOnRetry" to prefs.shuffleOptionsOnRetry,
            "masteryPassPercent" to prefs.masteryPassPercent.coerceIn(65, 95),
            "dailyXpTarget" to prefs.dailyXpTarget.coerceIn(50, 500),
            "spacedReviewBatchSize" to prefs.spacedReviewBatchSize.coerceIn(5, 30),
            "ttsSpeechRate" to prefs.ttsSpeechRate.toDouble().coerceIn(0.6, 1.5),
            "updatedAt" to FieldValue.serverTimestamp(),
          )
        ).await()
      } else {
        syncStateRef.set(
          mapOf(
            "userId" to uid,
            "completedLabIdsJson" to labsJson,
            "placementPassedSubjects" to placementList,
            "themeMode" to prefs.themeMode.name,
            "themePalette" to prefs.themePalette.name,
            "highContrastBoost" to prefs.highContrastBoost,
            "useDynamicColor" to prefs.useDynamicColor,
            "fontSizeScale" to prefs.fontSizeScale.name,
            "lineSpacingScale" to prefs.lineSpacingScale.name,
            "boldEquations" to prefs.boldEquations,
            "cbtSecondsPerQuestion" to prefs.cbtSecondsPerQuestion.coerceIn(30, 120),
            "cbtAutoAdvance" to prefs.cbtAutoAdvance,
            "cbtShowCalculator" to prefs.cbtShowCalculator,
            "shuffleOptionsOnRetry" to prefs.shuffleOptionsOnRetry,
            "masteryPassPercent" to prefs.masteryPassPercent.coerceIn(65, 95),
            "dailyXpTarget" to prefs.dailyXpTarget.coerceIn(50, 500),
            "spacedReviewBatchSize" to prefs.spacedReviewBatchSize.coerceIn(5, 30),
            "ttsSpeechRate" to prefs.ttsSpeechRate.toDouble().coerceIn(0.6, 1.5),
            "createdAt" to FieldValue.serverTimestamp(),
            "updatedAt" to FieldValue.serverTimestamp(),
          )
        ).await()
      }

      Result.success(
        CloudSyncResultSummary(
          syncedProgressCount = mergedBundle.progress.size,
          syncedAttemptsCount = mergedBundle.attempts.size,
          syncedNotesCount = mergedBundle.notes.count { !it.isDeleted },
          syncedCardsCount = mergedBundle.reviewCards.size,
          syncedPaper2Count = mergedBundle.paper2Attempts.size,
        )
      )
    } catch (e: CancellationException) {
      throw e
    } catch (e: Exception) {
      Log.w(TAG, "Cloud sync failed", e)
      Result.failure(e)
    }
  }

  private fun parseStringArrayJson(raw: String?): Set<String> {
    if (raw.isNullOrBlank()) return emptySet()
    return runCatching {
      val arr = JSONArray(raw)
      buildSet {
        for (i in 0 until arr.length()) {
          val v = arr.optString(i, "")
          if (v.isNotBlank()) add(v)
        }
      }
    }.getOrDefault(emptySet())
  }

  private inline fun <reified T : Enum<T>> enumByNameOrDefault(name: String?, default: T): T {
    if (name.isNullOrBlank()) return default
    return enumValues<T>().firstOrNull { it.name == name } ?: default
  }

  private val VALID_ID_REGEX = Regex("^[a-zA-Z0-9_\\-]{1,128}$")
}
