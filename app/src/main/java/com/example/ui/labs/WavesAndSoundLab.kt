package com.example.ui.labs

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ScientificText
import com.example.ui.theme.semanticColors
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class WaveLabMode(val tag: String, val label: String) {
  ORGAN_PIPE("wave_lab_mode_pipe", "Organ Pipes"),
  STRING_BEATS("wave_lab_mode_string", "Sonometer & Beats"),
  WAVE_ECHO("wave_lab_mode_echo", "Wave Eq & Echo"),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 10 (Waves, Standing Harmonics, Sound & Resonance):
 * 1. Closed vs Open Organ Pipe standing waves (1st/2nd/3rd mode + live air-temperature sound speed)
 * 2. Sonometer stretched wire (Mersenne's laws) & Acoustic Beats waveform synthesizer
 * 3. Progressive Wave Equation y = A sin(ωt − kx) & Two-Cliff Echo / Sonar Bench
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun WavesAndSoundLab() {
  var mode by remember { mutableStateOf(WaveLabMode.ORGAN_PIPE) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      WaveLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      WaveLabMode.ORGAN_PIPE -> OrganPipeMode()
      WaveLabMode.STRING_BEATS -> SonometerAndBeatsMode()
      WaveLabMode.WAVE_ECHO -> ProgressiveWaveAndEchoMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OrganPipeMode() {
  var isClosed by remember { mutableStateOf(true) }
  var modeIndex by remember { mutableIntStateOf(1) } // 1 = fundamental, 2 = 1st overtone, 3 = 2nd overtone
  var pipeLenM by remember { mutableFloatStateOf(0.75f) }
  var airTempC by remember { mutableFloatStateOf(20f) }

  val vSound = 331.4f * sqrt((airTempC + 273.15f) / 273.15f)
  val harmonicNum = if (isClosed) (2 * modeIndex - 1) else modeIndex
  val f0 = if (isClosed) vSound / (4f * pipeLenM) else vSound / (2f * pipeLenM)
  val freq = harmonicNum * f0
  val wavelength = vSound / freq

  val overtoneTitle =
    when (modeIndex) {
      1 -> "Fundamental (1st harm.)"
      2 -> if (isClosed) "1st Overtone (3rd harm.)" else "1st Overtone (2nd harm.)"
      else -> if (isClosed) "2nd Overtone (5th harm.)" else "2nd Overtone (3rd harm.)"
    }

  val textMeasurer = rememberTextMeasurer()
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)

  LabMetricBanner(
    listOf(
      "Frequency f" to String.format(Locale.US, "%.1f Hz", freq),
      "Wavelength λ" to String.format(Locale.US, "%.2f m", wavelength),
      "Speed v(${airTempC.roundToInt()}°C)" to "${vSound.roundToInt()} m/s",
    )
  )

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    FilterChip(
      selected = isClosed,
      onClick = { isClosed = true },
      label = { Text("Closed Pipe (Odd)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_pipe_closed"),
    )
    FilterChip(
      selected = !isClosed,
      onClick = { isClosed = false },
      label = { Text("Open Pipe (All)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_pipe_open"),
    )
  }

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    listOf(1 to "f₀ (Fund.)", 2 to if (isClosed) "3f₀ (1st OT)" else "2f₀ (1st OT)", 3 to if (isClosed) "5f₀ (2nd OT)" else "3f₀ (2nd OT)")
      .forEach { (idx, lbl) ->
        FilterChip(
          selected = modeIndex == idx,
          onClick = { modeIndex = idx },
          label = { Text(lbl) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_harmonic_$idx"),
        )
      }
  }

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(190.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("wave_lab_pipe_canvas")
  ) {
    val w = size.width
    val h = size.height
    val dashed = PathEffect.dashPathEffect(floatArrayOf(7f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    val maxPipeW = w * 0.76f
    val pipeW = maxPipeW * (pipeLenM / 1.50f).coerceIn(0.38f, 1.0f)
    val pipeL = (w - pipeW) * 0.5f
    val pipeR = pipeL + pipeW
    val pipeTop = h * 0.28f
    val pipeBot = h * 0.72f
    val midY = (pipeTop + pipeBot) * 0.5f
    val amp = (pipeBot - pipeTop) * 0.40f

    drawRect(primary.copy(alpha = 0.10f), Offset(pipeL, pipeTop), Size(pipeW, pipeBot - pipeTop))
    drawLine(ink, Offset(pipeL, pipeTop), Offset(pipeR, pipeTop), strokeWidth = 3.2f)
    drawLine(ink, Offset(pipeL, pipeBot), Offset(pipeR, pipeBot), strokeWidth = 3.2f)
    if (isClosed) {
      drawLine(ink, Offset(pipeL, pipeTop - 4f), Offset(pipeL, pipeBot + 4f), strokeWidth = 6f)
    }
    drawLine(muted.copy(alpha = 0.45f), Offset(pipeL, midY), Offset(pipeR, midY), 1.1f, pathEffect = dashed)

    val upper = Path()
    val lower = Path()
    val steps = 80
    for (i in 0..steps) {
      val u = i.toFloat() / steps
      val x = pipeL + u * pipeW
      val waveVal =
        if (isClosed) {
          // Node at left (u=0), Antinode at right (u=1)
          sin(u * harmonicNum * (PI.toFloat() / 2f))
        } else {
          // Antinode at both ends (u=0 and u=1)
          cos(u * harmonicNum * PI.toFloat())
        }
      val dy = amp * waveVal
      if (i == 0) {
        upper.moveTo(x, midY - dy)
        lower.moveTo(x, midY + dy)
      } else {
        upper.lineTo(x, midY - dy)
        lower.lineTo(x, midY + dy)
      }
    }
    drawPath(upper, primary, style = Stroke(3f, cap = StrokeCap.Round))
    drawPath(lower, secondary, style = Stroke(2.4f, pathEffect = dashed, cap = StrokeCap.Round))

    // Draw Nodes (red) & Antinodes (green)
    if (isClosed) {
      for (k in 0 until modeIndex) {
        val uNode = (2f * k) / harmonicNum
        val nx = pipeL + uNode * pipeW
        drawCircle(errorColor, 4.8f, Offset(nx, midY))
        drawText(textMeasurer, "N", Offset(nx - 4f, pipeTop - 16f), labelStyle.copy(color = errorColor))
      }
      for (k in 0 until modeIndex) {
        val uAnti = (2f * k + 1f) / harmonicNum
        val ax = pipeL + uAnti * pipeW
        drawCircle(successColor, 4.5f, Offset(ax, midY - amp))
        drawText(textMeasurer, "A", Offset(ax - 4f, pipeTop - 16f), labelStyle.copy(color = successColor))
      }
    } else {
      for (k in 0..harmonicNum) {
        val uAnti = k.toFloat() / harmonicNum
        val ax = pipeL + uAnti * pipeW
        drawCircle(successColor, 4.5f, Offset(ax, midY - amp))
        drawText(textMeasurer, "A", Offset(ax - 4f, pipeTop - 16f), labelStyle.copy(color = successColor))
      }
      for (k in 0 until harmonicNum) {
        val uNode = (k + 0.5f) / harmonicNum
        val nx = pipeL + uNode * pipeW
        drawCircle(errorColor, 4.8f, Offset(nx, midY))
        drawText(textMeasurer, "N", Offset(nx - 4f, pipeTop - 16f), labelStyle.copy(color = errorColor))
      }
    }

    drawText(textMeasurer, overtoneTitle, Offset(w * 0.06f, 6f), labelStyle.copy(color = tertiary))
    val lenFormula = if (isClosed) "L = ${harmonicNum}λ/4" else "L = ${harmonicNum}λ/2"
    drawText(
      textMeasurer,
      "${if (isClosed) "Closed–Open" else "Open–Open"} • L = ${String.format(Locale.US, "%.2f m", pipeLenM)} ($lenFormula)",
      Offset((pipeL).coerceAtLeast(10f), pipeBot + 8f),
      subStyle,
    )
  }

  LabeledLabSlider(
    label = "Air Column Length L",
    valueText = String.format(Locale.US, "%.2f m", pipeLenM),
    value = pipeLenM,
    onValueChange = { pipeLenM = it },
    valueRange = 0.25f..1.50f,
  )
  LabeledLabSlider(
    label = "Room Air Temperature θ (v ∝ √T)",
    valueText = "${airTempC.roundToInt()} °C",
    value = airTempC,
    onValueChange = { airTempC = it },
    valueRange = 0f..45f,
  )
  ScientificText(
    "Switch Closed ↔ Open at the same L: open pipe fundamental doubles (v/2L vs v/4L) and unlocks even harmonics!",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SonometerAndBeatsMode() {
  var subMode by remember { mutableIntStateOf(0) } // 0 = Sonometer, 1 = Beats
  var stringLen by remember { mutableFloatStateOf(0.50f) }
  var tensionN by remember { mutableFloatStateOf(100f) }
  var loops by remember { mutableIntStateOf(1) }

  var f1 by remember { mutableFloatStateOf(256f) }
  var f2 by remember { mutableFloatStateOf(260f) }

  val textMeasurer = rememberTextMeasurer()
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val onErrorColor = MaterialTheme.colorScheme.onError
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    FilterChip(
      selected = subMode == 0,
      onClick = { subMode = 0 },
      label = { Text("Sonometer Wire") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_sub_sonometer"),
    )
    FilterChip(
      selected = subMode == 1,
      onClick = { subMode = 1 },
      label = { Text("Acoustic Beats") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_sub_beats"),
    )
  }

  if (subMode == 0) {
    val mu = 0.0025f // 2.5 g/m steel wire -> nice fast integer √(100/0.0025) = 200 m/s
    val vWire = sqrt(tensionN / mu)
    val f0 = vWire / (2f * stringLen)
    val fN = loops * f0

    LabMetricBanner(
      listOf(
        "Frequency f_$loops" to "${fN.roundToInt()} Hz",
        "Wave Speed v" to "${vWire.roundToInt()} m/s",
        "Linear μ" to "2.5 g/m",
      )
    )
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      (1..4).forEach { n ->
        FilterChip(
          selected = loops == n,
          onClick = { loops = n },
          label = { Text("$n ${if (n == 1) "Loop (f₀)" else "Loops (${n}f₀)"}") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_loop_$n"),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(185.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(surfaceBg)
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
          .testTag("wave_lab_string_canvas")
    ) {
      val w = size.width
      val h = size.height
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

      // Wooden hollow sonometer resonance box
      val boxL = w * 0.08f
      val boxR = w * 0.80f
      val boxTop = h * 0.56f
      val boxBot = h * 0.84f
      drawRoundRect(tertiary.copy(alpha = 0.22f), Offset(boxL, boxTop), Size(boxR - boxL, boxBot - boxTop), CornerRadius(8f, 8f))
      drawRoundRect(ink, Offset(boxL, boxTop), Size(boxR - boxL, boxBot - boxTop), CornerRadius(8f, 8f), style = Stroke(1.8f))
      drawCircle(ink.copy(alpha = 0.35f), 11f, Offset((boxL + boxR) * 0.5f, (boxTop + boxBot) * 0.5f))

      // Two movable bridges separated proportionally to stringLen (0.30..1.00 m)
      val wireY = h * 0.36f
      val maxSpan = (boxR - boxL) * 0.84f
      val span = maxSpan * (stringLen / 1.0f).coerceIn(0.32f, 1.0f)
      val br1X = boxL + (boxR - boxL - span) * 0.5f
      val br2X = br1X + span

      // Triangles for bridges
      listOf(br1X, br2X).forEach { bx ->
        val tri =
          Path().apply {
            moveTo(bx, wireY)
            lineTo(bx - 7f, boxTop)
            lineTo(bx + 7f, boxTop)
            close()
          }
        drawPath(tri, secondary)
      }

      // Pulley & hanging load mass creating tension T
      val pulleyX = boxR + 10f
      drawLine(ink, Offset(br2X, wireY), Offset(pulleyX, wireY), 2f)
      drawCircle(muted, 8f, Offset(pulleyX, wireY + 8f), style = Stroke(2.2f))
      drawLine(ink, Offset(pulleyX + 8f, wireY + 8f), Offset(pulleyX + 8f, h * 0.62f), 2f)
      drawRoundRect(errorColor.copy(alpha = 0.85f), Offset(pulleyX - 6f, h * 0.62f), Size(28f, 26f), CornerRadius(4f, 4f))
      drawText(textMeasurer, "${tensionN.roundToInt()}N", Offset(pulleyX - 4f, h * 0.66f), labelStyle.copy(color = onErrorColor))

      // Standing wave envelope between br1X and br2X
      val amp = 24f
      val up = Path()
      val dn = Path()
      for (i in 0..80) {
        val u = i.toFloat() / 80f
        val x = br1X + u * span
        val dy = amp * sin(u * loops * PI.toFloat())
        if (i == 0) {
          up.moveTo(x, wireY - dy)
          dn.moveTo(x, wireY + dy)
        } else {
          up.lineTo(x, wireY - dy)
          dn.lineTo(x, wireY + dy)
        }
      }
      drawPath(up, primary, style = Stroke(2.8f, cap = StrokeCap.Round))
      drawPath(dn, secondary, style = Stroke(2.2f, pathEffect = dashed, cap = StrokeCap.Round))

      for (k in 0..loops) {
        drawCircle(errorColor, 4.2f, Offset(br1X + (k.toFloat() / loops) * span, wireY))
      }

      drawText(textMeasurer, "f = (n/2L)√(T/μ) = ${fN.roundToInt()} Hz", Offset(boxL, 8f), labelStyle)
      drawText(textMeasurer, "Hollow Resonance Box (Forced Vibrations)", Offset(boxL + 10f, boxBot + 5f), subStyle)
    }

    LabeledLabSlider(
      label = "Vibrating Wire Length L",
      valueText = String.format(Locale.US, "%.2f m", stringLen),
      value = stringLen,
      onValueChange = { stringLen = it },
      valueRange = 0.30f..1.00f,
    )
    LabeledLabSlider(
      label = "Wire Tension T",
      valueText = "${tensionN.roundToInt()} N",
      value = tensionN,
      onValueChange = { tensionN = it },
      valueRange = 16f..196f,
    )
  } else {
    val beatFreq = abs(f1 - f2)
    val avgFreq = (f1 + f2) * 0.5f

    LabMetricBanner(
      listOf(
        "Fork f₁" to "${f1.roundToInt()} Hz",
        "Fork f₂" to "${f2.roundToInt()} Hz",
        "Beats |f₁−f₂|" to "${beatFreq.roundToInt()} Hz",
      )
    )

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(185.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(surfaceBg)
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
          .testTag("wave_lab_string_canvas")
    ) {
      val w = size.width
      val h = size.height
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

      val gL = w * 0.06f
      val gR = w * 0.94f
      val midY = h * 0.54f
      val maxAmp = h * 0.32f
      drawLine(muted.copy(alpha = 0.5f), Offset(gL, midY), Offset(gR, midY), 1.2f)

      // Show a 1.0-second visual window using scaled visual carrier so beats show crystal clear
      val wavePath = Path()
      val envTop = Path()
      val envBot = Path()
      val samples = 240
      val visualCarrier = 28f // legible carrier oscillations across 1 s window
      val beatCycles = beatFreq.coerceAtMost(14f)
      for (i in 0..samples) {
        val t = i.toFloat() / samples // 0..1 s
        val x = gL + t * (gR - gL)
        val env = cos(PI.toFloat() * beatCycles * t)
        val y = maxAmp * env * sin(2f * PI.toFloat() * visualCarrier * t)
        val absEnv = maxAmp * abs(env)
        if (i == 0) {
          wavePath.moveTo(x, midY - y)
          envTop.moveTo(x, midY - absEnv)
          envBot.moveTo(x, midY + absEnv)
        } else {
          wavePath.lineTo(x, midY - y)
          envTop.lineTo(x, midY - absEnv)
          envBot.lineTo(x, midY + absEnv)
        }
      }
      drawPath(wavePath, primary, style = Stroke(1.8f))
      drawPath(envTop, errorColor, style = Stroke(2.2f, pathEffect = dashed))
      drawPath(envBot, errorColor, style = Stroke(2.2f, pathEffect = dashed))

      val status = if (beatFreq < 0.5f) "In Unison (0 beats/s — Tuned!)" else "${beatFreq.roundToInt()} loud swells in 1.0 s (pitch ≈ ${avgFreq.roundToInt()} Hz)"
      drawText(textMeasurer, status, Offset(gL, 8f), labelStyle.copy(color = tertiary))
      drawText(textMeasurer, "t = 0.0 s", Offset(gL, h - 18f), subStyle)
      drawText(textMeasurer, "t = 1.0 s", Offset(gR - 44f, h - 18f), subStyle)
    }

    LabeledLabSlider(
      label = "Standard Tuning Fork f₁",
      valueText = "${f1.roundToInt()} Hz",
      value = f1,
      onValueChange = { f1 = it.roundToInt().toFloat() },
      valueRange = 248f..268f,
    )
    LabeledLabSlider(
      label = "Second Tuning Fork f₂ (simulate wax ↓ / file ↑)",
      valueText = "${f2.roundToInt()} Hz",
      value = f2,
      onValueChange = { f2 = it.roundToInt().toFloat() },
      valueRange = 248f..268f,
    )
  }
  ScientificText(
    "On the beats bench, lower f₂ by 2 Hz (wax) to see when beat rate rises vs falls!",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ProgressiveWaveAndEchoMode() {
  var showEcho by remember { mutableStateOf(false) }
  var ampCm by remember { mutableFloatStateOf(2.0f) }
  var lambdaM by remember { mutableFloatStateOf(4.0f) }
  var freqHz by remember { mutableFloatStateOf(10f) }

  var d1M by remember { mutableFloatStateOf(170f) }
  var d2M by remember { mutableFloatStateOf(340f) }

  val textMeasurer = rememberTextMeasurer()
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    FilterChip(
      selected = !showEcho,
      onClick = { showEcho = false },
      label = { Text("y = A sin(ωt − kx)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_toggle_prog"),
    )
    FilterChip(
      selected = showEcho,
      onClick = { showEcho = true },
      label = { Text("Two-Cliff Echo Bench") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("wave_lab_toggle_echo"),
    )
  }

  if (!showEcho) {
    val speed = freqHz * lambdaM
    val omegaCoeff = 2f * freqHz // times π
    val kCoeff = 2f / lambdaM // times π

    LabMetricBanner(
      listOf(
        "Speed v = fλ" to String.format(Locale.US, "%.1f m/s", speed),
        "Period T" to String.format(Locale.US, "%.2f s", 1f / freqHz),
        "Wave No. k" to String.format(Locale.US, "%.2fπ rad/m", kCoeff),
      )
    )

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(185.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(surfaceBg)
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
          .testTag("wave_lab_echo_canvas")
    ) {
      val w = size.width
      val h = size.height
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

      val gL = w * 0.10f
      val gR = w * 0.94f
      val midY = h * 0.54f
      val maxAmpPx = h * 0.30f * (ampCm / 3.0f)
      val maxX = 12f // 0..12 m horizontal window

      drawLine(ink, Offset(gL, midY), Offset(gR, midY), 1.8f)
      drawLine(ink, Offset(gL, h * 0.18f), Offset(gL, h * 0.88f), 1.8f)

      val wavePath = Path()
      val steps = 120
      for (i in 0..steps) {
        val xM = (i.toFloat() / steps) * maxX
        val px = gL + (xM / maxX) * (gR - gL)
        val py = midY - maxAmpPx * sin(2f * PI.toFloat() * xM / lambdaM)
        if (i == 0) wavePath.moveTo(px, py) else wavePath.lineTo(px, py)
      }
      drawPath(wavePath, primary, style = Stroke(3f, cap = StrokeCap.Round))

      // Highlight one full wavelength λ from crest 1 (λ/4) to crest 2 (5λ/4) if visible, else 0..λ
      val xStart = gL
      val xLam = gL + (lambdaM / maxX) * (gR - gL)
      val lamY = midY - maxAmpPx - 12f
      drawLine(secondary, Offset(xStart, lamY), Offset(xLam.coerceAtMost(gR), lamY), 2f)
      drawCircle(secondary, 4f, Offset(xStart, midY))
      if (xLam <= gR) {
        drawCircle(secondary, 4f, Offset(xLam, midY))
        drawLine(secondary.copy(alpha = 0.5f), Offset(xLam, midY), Offset(xLam, lamY), 1.2f, pathEffect = dashed)
      }
      drawText(textMeasurer, "λ = ${String.format(Locale.US, "%.1f m", lambdaM)}", Offset(xStart + 10f, lamY - 14f), labelStyle.copy(color = secondary))

      // Mark Amplitude A at first crest x = λ/4
      val crestX = gL + (lambdaM * 0.25f / maxX) * (gR - gL)
      if (crestX < gR) {
        drawLine(errorColor, Offset(crestX, midY), Offset(crestX, midY - maxAmpPx), 2.2f)
        drawText(textMeasurer, "A", Offset(crestX + 4f, midY - maxAmpPx * 0.6f), labelStyle.copy(color = errorColor))
      }

      drawText(
        textMeasurer,
        "y = ${String.format(Locale.US, "%.1f", ampCm)} sin(${omegaCoeff.roundToInt()}πt − ${String.format(Locale.US, "%.2f", kCoeff)}πx)  [+x]",
        Offset(gL + 4f, 6f),
        labelStyle.copy(color = tertiary),
      )
      drawText(textMeasurer, "x (0 → 12 m)", Offset(gR - 64f, h - 18f), subStyle)
    }

    LabeledLabSlider(
      label = "Amplitude A",
      valueText = String.format(Locale.US, "%.1f cm", ampCm),
      value = ampCm,
      onValueChange = { ampCm = it },
      valueRange = 0.5f..3.0f,
    )
    LabeledLabSlider(
      label = "Wavelength λ",
      valueText = String.format(Locale.US, "%.1f m", lambdaM),
      value = lambdaM,
      onValueChange = { lambdaM = it },
      valueRange = 2.0f..8.0f,
    )
    LabeledLabSlider(
      label = "Frequency f",
      valueText = "${freqHz.roundToInt()} Hz",
      value = freqHz,
      onValueChange = { freqHz = it.roundToInt().toFloat() },
      valueRange = 2f..20f,
    )
  } else {
    val vAir = 340f
    val t1 = (2f * d1M) / vAir
    val t2 = (2f * d2M) / vAir
    val totalD = d1M + d2M
    val distinct1 = d1M >= 17f

    LabMetricBanner(
      listOf(
        "Echo t₁ (Left)" to String.format(Locale.US, "%.2f s", t1),
        "Echo t₂ (Right)" to String.format(Locale.US, "%.2f s", t2),
        "Total D" to "${totalD.roundToInt()} m",
      )
    )

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(185.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(surfaceBg)
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
          .testTag("wave_lab_echo_canvas")
    ) {
      val w = size.width
      val h = size.height
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

      val groundY = h * 0.78f
      val leftCliffX = w * 0.12f
      val rightCliffX = w * 0.88f
      val frac = (d1M / totalD.coerceAtLeast(1f)).coerceIn(0.14f, 0.86f)
      val personX = leftCliffX + frac * (rightCliffX - leftCliffX)

      // Cliffs
      drawRect(muted.copy(alpha = 0.55f), Offset(w * 0.04f, h * 0.22f), Size(leftCliffX - w * 0.04f, groundY - h * 0.22f))
      drawRect(muted.copy(alpha = 0.55f), Offset(rightCliffX, h * 0.22f), Size(w * 0.08f, groundY - h * 0.22f))
      drawLine(ink, Offset(w * 0.04f, groundY), Offset(w * 0.96f, groundY), 2.2f)

      // Observer
      drawCircle(primary, 6.5f, Offset(personX, groundY - 26f))
      drawLine(primary, Offset(personX, groundY - 20f), Offset(personX, groundY), 3f)

      // Left round-trip rays (d1)
      drawLine(successColor, Offset(personX - 6f, groundY - 36f), Offset(leftCliffX, groundY - 36f), 2.2f)
      drawLine(successColor, Offset(leftCliffX, groundY - 26f), Offset(personX - 6f, groundY - 26f), 2.0f, pathEffect = dashed)
      // Right round-trip rays (d2)
      drawLine(secondary, Offset(personX + 6f, groundY - 46f), Offset(rightCliffX, groundY - 46f), 2.2f)
      drawLine(secondary, Offset(rightCliffX, groundY - 36f), Offset(personX + 6f, groundY - 36f), 2.0f, pathEffect = dashed)

      drawText(textMeasurer, "d₁=${d1M.roundToInt()}m", Offset((leftCliffX + personX) * 0.5f - 20f, groundY - 54f), subStyle.copy(color = successColor))
      drawText(textMeasurer, "d₂=${d2M.roundToInt()}m", Offset((rightCliffX + personX) * 0.5f - 20f, groundY - 64f), subStyle.copy(color = secondary))
      drawText(
        textMeasurer,
        "D = v(t₁ + t₂)/2 = ${totalD.roundToInt()} m   (v = 340 m/s)",
        Offset(w * 0.14f, 10f),
        labelStyle.copy(color = tertiary),
      )
      drawText(
        textMeasurer,
        if (distinct1) "Left echo clear (≥ 17 m)" else "Left < 17 m (Reverberation!)",
        Offset(w * 0.14f, groundY + 8f),
        subStyle.copy(color = if (distinct1) successColor else errorColor),
      )
    }

    LabeledLabSlider(
      label = "Distance to Left Cliff d₁ (min echo = 17 m)",
      valueText = "${d1M.roundToInt()} m",
      value = d1M,
      onValueChange = { d1M = it },
      valueRange = 10f..400f,
    )
    LabeledLabSlider(
      label = "Distance to Right Cliff d₂",
      valueText = "${d2M.roundToInt()} m",
      value = d2M,
      onValueChange = { d2M = it },
      valueRange = 50f..500f,
    )
  }
}
