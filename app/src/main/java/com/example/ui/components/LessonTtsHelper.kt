package com.example.ui.components

import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import com.example.data.curriculum.ConceptBlock
import com.example.data.curriculum.Lesson
import com.example.data.curriculum.LessonPillar
import com.example.data.curriculum.WorkedExample
import java.util.Locale
import java.util.UUID

@Stable
class LessonTtsController {
  var isReady by mutableStateOf(false)
    internal set

  var isSpeaking by mutableStateOf(false)
    internal set

  var isPaused by mutableStateOf(false)
    internal set

  var activeUtteranceKey by mutableStateOf<String?>(null)
    internal set

  var speechRate by mutableFloatStateOf(0.96f)
    private set

  private var tts: TextToSpeech? = null
  private val mainHandler = Handler(Looper.getMainLooper())
  private var activeChunks: List<String> = emptyList()
  private var currentChunkIndex: Int = 0
  private var currentSessionToken: String = ""

  internal fun attach(engine: TextToSpeech?) {
    tts = engine
  }

  fun updateSpeechRate(rate: Float) {
    val clamped = rate.coerceIn(0.65f, 1.6f)
    if (kotlin.math.abs(speechRate - clamped) < 0.005f) return
    speechRate = clamped
    runCatching { tts?.setSpeechRate(speechRate) }
    if (isSpeaking && !isPaused && activeChunks.isNotEmpty()) {
      enqueueChunksFrom(currentChunkIndex)
    }
  }

  fun cycleSpeed(onRateChanged: (Float) -> Unit = {}) {
    val next =
      when {
        speechRate < 0.88f -> 0.96f
        speechRate < 1.06f -> 1.15f
        speechRate < 1.24f -> 1.30f
        else -> 0.80f
      }
    updateSpeechRate(next)
    onRateChanged(next)
  }

  fun toggleSpeak(utteranceKey: String, rawText: String) {
    if ((isSpeaking || isPaused) && activeUtteranceKey == utteranceKey) {
      stop()
      return
    }
    speak(utteranceKey, rawText)
  }

  fun togglePauseResume() {
    when {
      isSpeaking -> pause()
      isPaused -> resume()
    }
  }

  fun pause() {
    if (!isSpeaking || activeChunks.isEmpty()) return
    isPaused = true
    isSpeaking = false
    runCatching { tts?.stop() }
  }

  fun resume() {
    if (!isPaused || activeChunks.isEmpty()) return
    isPaused = false
    isSpeaking = true
    enqueueChunksFrom(currentChunkIndex.coerceIn(0, activeChunks.lastIndex))
  }

  fun speak(utteranceKey: String, rawText: String) {
    if (tts == null || !isReady) return
    val spoken = LessonSpeechFormatter.prepareForSpeech(rawText)
    if (spoken.isBlank()) return

    activeUtteranceKey = utteranceKey
    activeChunks = chunkSpeechText(spoken, maxLen = 1400)
    currentChunkIndex = 0
    isPaused = false
    isSpeaking = true
    enqueueChunksFrom(0)
  }

  private fun enqueueChunksFrom(startIdx: Int) {
    val engine = tts ?: return
    if (!isReady || activeChunks.isEmpty()) return
    val token = "utme_tts_${UUID.randomUUID().toString().take(8)}"
    currentSessionToken = token
    runCatching {
      engine.setSpeechRate(speechRate)
      for (idx in startIdx until activeChunks.size) {
        val queueMode = if (idx == startIdx) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
        val chunkId = "${token}_chunk_$idx"
        engine.speak(activeChunks[idx], queueMode, null, chunkId)
      }
    }.onFailure {
      isSpeaking = false
      isPaused = false
      activeUtteranceKey = null
      activeChunks = emptyList()
      currentSessionToken = ""
    }
  }

  fun stop() {
    isSpeaking = false
    isPaused = false
    activeUtteranceKey = null
    activeChunks = emptyList()
    currentChunkIndex = 0
    currentSessionToken = ""
    runCatching { tts?.stop() }
  }

  internal fun onUtteranceStarted(utteranceId: String?) {
    if (utteranceId == null) return
    val parts = utteranceId.split("_chunk_")
    if (parts.size == 2 && parts[0] == currentSessionToken) {
      val idx = parts[1].toIntOrNull() ?: return
      mainHandler.post { currentChunkIndex = idx }
    }
  }

  internal fun onUtteranceFinished(utteranceId: String?) {
    if (utteranceId == null) return
    val parts = utteranceId.split("_chunk_")
    if (parts.size != 2 || parts[0] != currentSessionToken) return
    val idx = parts[1].toIntOrNull() ?: return
    mainHandler.post {
      if (isPaused || parts[0] != currentSessionToken) return@post
      if (idx >= activeChunks.lastIndex) {
        isSpeaking = false
        isPaused = false
        activeUtteranceKey = null
        activeChunks = emptyList()
        currentChunkIndex = 0
        currentSessionToken = ""
      }
    }
  }

  private fun chunkSpeechText(text: String, maxLen: Int): List<String> {
    if (text.length <= maxLen) return listOf(text)
    val result = mutableListOf<String>()
    var remaining = text
    while (remaining.length > maxLen) {
      val splitAt =
        remaining.lastIndexOf('.', maxLen).takeIf { it > maxLen / 2 }
          ?: remaining.lastIndexOf(' ', maxLen).takeIf { it > maxLen / 2 }
          ?: maxLen
      result += remaining.substring(0, splitAt + 1).trim()
      remaining = remaining.substring(splitAt + 1).trim()
    }
    if (remaining.isNotEmpty()) result += remaining
    return result
  }
}

@Composable
fun rememberLessonTtsController(): LessonTtsController {
  val context = LocalContext.current
  val controller = remember { LessonTtsController() }

  DisposableEffect(context) {
    var localEngine: TextToSpeech? = null
    runCatching {
      localEngine =
        TextToSpeech(context.applicationContext) { status ->
          if (status == TextToSpeech.SUCCESS) {
            val engine = localEngine
            if (engine != null) {
              val localeRes = engine.setLanguage(Locale.UK)
              if (localeRes == TextToSpeech.LANG_MISSING_DATA ||
                localeRes == TextToSpeech.LANG_NOT_SUPPORTED
              ) {
                engine.setLanguage(Locale.getDefault())
              }
              engine.setOnUtteranceProgressListener(
                object : UtteranceProgressListener() {
                  override fun onStart(utteranceId: String?) {
                    controller.onUtteranceStarted(utteranceId)
                  }

                  override fun onDone(utteranceId: String?) {
                    controller.onUtteranceFinished(utteranceId)
                  }

                  @Deprecated("Deprecated in Java")
                  override fun onError(utteranceId: String?) {
                    controller.onUtteranceFinished(utteranceId)
                  }

                  override fun onError(utteranceId: String?, errorCode: Int) {
                    controller.onUtteranceFinished(utteranceId)
                  }
                }
              )
              controller.isReady = true
            }
          }
        }
      controller.attach(localEngine)
    }

    onDispose {
      controller.stop()
      runCatching { localEngine?.shutdown() }
      controller.attach(null)
    }
  }

  return controller
}

object LessonSpeechFormatter {

  fun prepareForSpeech(raw: String): String {
    if (raw.isBlank()) return ""
    // Convert LaTeX fractions into natural spoken "numerator over denominator" prior to slash normalization
    var pre = replaceFracsForSpeech(raw)
    var s = ScientificNotationEngine.normalizeMarkup(pre)
    s = s.replace(Regex("""\^\{2\}"""), " squared")
    s = s.replace(Regex("""\^\{3\}"""), " cubed")
    s = s.replace(Regex("""\^\{([^}]+)\}"""), " to the power of $1")
    // Separate multi-element chemical formulas around subscripts (e.g., H_{2}O -> H 2 O, CO_{2} -> C O 2)
    s = s.replace(Regex("""([A-Za-z])_\{([^}]+)\}(?=[A-Za-z])"""), "$1 $2 ")
    s = s.replace(Regex("""_\{([^}]+)\}"""), " $1")
    s = s.replace(Regex("""√\(([^)]+)\)"""), "square root of $1")
    s = s.replace("√", "square root of ")
    s = s.replace(Regex("""\b(\d+(?:\.\d+)?)\s*K\b"""), "$1 Kelvin")
    s =
      s.replace("⇌", " is in equilibrium with ")
        .replace("⇔", " if and only if ")
        .replace("⇒", " implies ")
        .replace("→", " yields ")
        .replace("←", " from ")
        .replace("≥", " is greater than or equal to ")
        .replace("≤", " is less than or equal to ")
        .replace("≠", " is not equal to ")
        .replace("≈", " is approximately equal to ")
        .replace("≡", " is identical to ")
        .replace("∝", " is proportional to ")
        .replace("∈", " is in ")
        .replace("∉", " is not in ")
        .replace("⊆", " is a subset of or equal to ")
        .replace("⊂", " is a subset of ")
        .replace("∪", " union ")
        .replace("∩", " intersection ")
        .replace("∅", " empty set ")
        .replace("∀", " for all ")
        .replace("∃", " there exists ")
        .replace("∴", " therefore ")
        .replace("∵", " because ")
        .replace("⊥", " is perpendicular to ")
        .replace("∠", " angle ")
        .replace("∫", " integral of ")
        .replace("∑", " sum of ")
        .replace("Σ", " sum of ")
        .replace("∞", " infinity ")
        .replace("×", " times ")
        .replace("÷", " divided by ")
        .replace("±", " plus or minus ")
        .replace("Δ", " delta ")
        .replace("α", " alpha ")
        .replace("β", " beta ")
        .replace("γ", " gamma ")
        .replace("δ", " delta ")
        .replace("ε", " epsilon ")
        .replace("θ", " theta ")
        .replace("π", " pi ")
        .replace("λ", " lambda ")
        .replace("η", " eta ")
        .replace("ρ", " rho ")
        .replace("σ", " sigma ")
        .replace("τ", " tau ")
        .replace("φ", " phi ")
        .replace("ω", " omega ")
        .replace("μ", " micro ")
        .replace("Ω", " ohms ")
        .replace("°C", " degrees Celsius ")
        .replace("°K", " Kelvin ")
        .replace("°", " degrees ")
        .replace("•", ". ")
        .replace("|", ". ")
    s = s.replace(Regex("""\s{2,}"""), " ")
    return s.trim()
  }

  private fun replaceFracsForSpeech(input: String): String {
    var current = input
    var guard = 0
    while (current.contains("\\frac{") && guard < 8) {
      guard++
      val sb = StringBuilder()
      var i = 0
      var changed = false
      while (i < current.length) {
        if (current.startsWith("\\frac{", i)) {
          val numClose = findBraceEnd(current, i + 5)
          if (numClose != -1 && numClose + 1 < current.length && current[numClose + 1] == '{') {
            val denClose = findBraceEnd(current, numClose + 1)
            if (denClose != -1) {
              val num = current.substring(i + 6, numClose).trim()
              val den = current.substring(numClose + 2, denClose).trim()
              sb.append(" $num over $den ")
              i = denClose + 1
              changed = true
              continue
            }
          }
        }
        sb.append(current[i])
        i++
      }
      current = sb.toString()
      if (!changed) break
    }
    return current
  }

  private fun findBraceEnd(text: String, openIdx: Int): Int {
    var depth = 0
    for (i in openIdx until text.length) {
      when (text[i]) {
        '{' -> depth++
        '}' -> {
          depth--
          if (depth == 0) return i
        }
      }
    }
    return -1
  }

  fun buildConceptSpeechText(block: ConceptBlock): String =
    buildString {
      append(block.heading).append(". ")
      append(block.explanation).append(". ")
      if (block.mechanismWhyHow.isNotBlank()) {
        append("Mechanism: ").append(block.mechanismWhyHow).append(". ")
      }
      if (!block.keyFormula.isNullOrBlank()) {
        append("Key formula: ").append(block.keyFormula).append(". ")
      }
      if (block.examTip.isNotBlank()) {
        append("Examiner tip: ").append(block.examTip).append(". ")
      }
      if (block.recap.isNotBlank()) {
        append(block.recap).append(".")
      }
    }

  fun buildExampleSpeechText(example: WorkedExample): String =
    buildString {
      append(example.title).append(". ")
      append("Problem: ").append(example.problemStatement).append(". ")
      if (example.steps.isNotEmpty()) {
        append("Steps: ")
        example.steps.forEach { step -> append(step).append(". ") }
      }
      append("Final answer: ").append(example.finalAnswer).append(". ")
      if (example.examinerTrap.isNotBlank()) {
        append("Avoid this trap: ").append(example.examinerTrap).append(".")
      }
    }

  fun buildPillarSpeechText(lesson: Lesson, pillar: LessonPillar): String =
    when (pillar) {
      LessonPillar.CONCEPT ->
        buildString {
          append(lesson.title).append(". Concepts and theory. ")
          if (lesson.learningOutcomes.isNotEmpty()) {
            append("Learning outcomes: ").append(lesson.learningOutcomes.joinToString(". ")).append(". ")
          }
          if (lesson.vocabulary.isNotEmpty()) {
            append("Key terms: ")
            lesson.vocabulary.forEach { entry ->
              append(entry.term).append(": ").append(entry.simpleMeaning).append(". ")
            }
          }
          lesson.concepts.forEachIndexed { idx, block ->
            append("Section ").append(idx + 1).append(": ").append(buildConceptSpeechText(block)).append(" ")
          }
        }

      LessonPillar.EXAMPLES ->
        buildString {
          append(lesson.title).append(". Worked examples. ")
          lesson.workedExamples.forEachIndexed { idx, ex ->
            append("Example ").append(idx + 1).append(": ").append(buildExampleSpeechText(ex)).append(" ")
          }
          lesson.guidedPractice?.let { task ->
            append("Guided practice: ").append(task.prompt).append(". ")
            append("Expected strategy: ").append(task.expectedApproach).append(".")
          }
        }

      LessonPillar.SCENARIO ->
        buildString {
          append(lesson.title).append(". Applications and revision notes. ")
          lesson.scenarios.forEach { sc ->
            append(sc.title).append(". ").append(sc.narrative).append(". ")
            append("Exam connection: ").append(sc.examConnection).append(". ")
          }
          lesson.misconceptions.forEach { misc ->
            append("Common misconception: ").append(misc.wrongBelief).append(". ")
            append("Correct understanding: ").append(misc.correctUnderstanding).append(". ")
          }
          lesson.cheatSheet?.let { cheat ->
            append("Summary: ").append(cheat.overview).append(". ")
            if (cheat.memoryAid.isNotBlank()) {
              append("Memory anchor: ").append(cheat.memoryAid).append(".")
            }
          }
        }

      LessonPillar.LAB ->
        buildString {
          append(lesson.title).append(". Virtual laboratory. ")
          append(lesson.labType.title).append(". ")
          append(lesson.labType.subtitle).append(". ")
          append(lesson.labBrief)
        }

      LessonPillar.PROJECT ->
        buildString {
          append(lesson.title).append(". Applied project. ")
          lesson.masteryProject?.let { proj ->
            append(proj.title).append(". ")
            append(proj.nigerianScenario).append(". ")
            if (proj.stages.isNotEmpty()) {
              append("Workflow: ").append(proj.stages.joinToString(". ")).append(".")
            }
          }
        }

      LessonPillar.EXERCISE ->
        buildString {
          append(lesson.title).append(". Mastery quiz. ")
          append("Complete the objective questions below with full working to unlock the next topic.")
        }
    }
}
