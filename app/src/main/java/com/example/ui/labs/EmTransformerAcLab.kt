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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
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
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class EmAcMode(val tag: String, val label: String) {
  TRANSFORMER("em_lab_mode_transformer", "Transformer"),
  RLC_PHASOR("em_lab_mode_rlc", "RLC & Resonance"),
  MAGNET_FIELD("em_lab_mode_magnet", "B-Force & Dip δ"),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 14 (Electromagnetism, Transformers & A.C. Circuits):
 * 1. Step-Up / Step-Down Transformer with Ideal (100%) vs Practical (80%) efficiency & grid loss insight
 * 2. Series R–L–C AC Phasor Vector Triangle & Live I_rms vs Frequency Resonance Tuning Curve
 * 3. Magnetic Force on Current Wire (F = BIL sin θ) & Earth's Magnetic Dip Needle (tan δ = B_V / B_H)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun EmTransformerAcLab() {
  var mode by remember { mutableStateOf(EmAcMode.TRANSFORMER) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      EmAcMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      EmAcMode.TRANSFORMER -> TransformerBenchMode()
      EmAcMode.RLC_PHASOR -> RlcPhasorResonanceMode()
      EmAcMode.MAGNET_FIELD -> MagneticForceAndDipMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TransformerBenchMode() {
  var vp by remember { mutableFloatStateOf(240f) }
  var np by remember { mutableIntStateOf(600) }
  var ns by remember { mutableIntStateOf(60) }
  var pOutW by remember { mutableFloatStateOf(48f) }
  var isIdeal by remember { mutableStateOf(true) }

  val eff = if (isIdeal) 1.00f else 0.80f
  val vs = vp * (ns.toFloat() / np.toFloat())
  val iSec = pOutW / vs.coerceAtLeast(0.1f)
  val pInW = pOutW / eff
  val iPri = pInW / vp
  val kind = if (ns > np) "Step-Up" else if (ns < np) "Step-Down" else "1:1 Isolator"

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isIdeal,
      onClick = { isIdeal = true },
      label = { Text("Ideal (η = 100%)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_eff_ideal"),
    )
    FilterChip(
      selected = !isIdeal,
      onClick = { isIdeal = false },
      label = { Text("Practical (η = 80%)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_eff_80"),
    )
  }

  LabMetricBanner(
    listOf(
      "Output V_s" to String.format(Locale.US, "%.1f V (%s)", vs, kind),
      "Primary I_p" to String.format(Locale.US, "%.3f A", iPri),
      "Sec. I_s" to String.format(Locale.US, "%.2f A", iSec),
    )
  )

  ScientificText(
    text = String.format(
      Locale.US,
      "Turns Np:Ns = %d:%d  •  P_out = %.0f W  •  P_in = %.0f W (Core heat loss = %.0f W)",
      np,
      ns,
      pOutW,
      pInW,
      pInW - pOutW,
    ),
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(205.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("em_lab_transformer_canvas")
  ) {
    val w = size.width
    val h = size.height
    val coreL = w * 0.25f
    val coreR = w * 0.75f
    val coreTop = h * 0.20f
    val coreBot = h * 0.80f
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    // Laminated soft-iron rectangular window core
    drawRoundRect(
      color = outlineColor.copy(alpha = 0.28f),
      topLeft = Offset(coreL, coreTop),
      size = Size(coreR - coreL, coreBot - coreTop),
      cornerRadius = CornerRadius(10f, 10f),
    )
    drawRoundRect(
      color = outlineColor,
      topLeft = Offset(coreL, coreTop),
      size = Size(coreR - coreL, coreBot - coreTop),
      cornerRadius = CornerRadius(10f, 10f),
      style = Stroke(2.6f),
    )
    // Inner hollow window
    drawRoundRect(
      color = surfaceBg,
      topLeft = Offset(coreL + w * 0.11f, coreTop + h * 0.15f),
      size = Size(coreR - coreL - w * 0.22f, coreBot - coreTop - h * 0.30f),
      cornerRadius = CornerRadius(6f, 6f),
    )
    drawRoundRect(
      color = outlineColor,
      topLeft = Offset(coreL + w * 0.11f, coreTop + h * 0.15f),
      size = Size(coreR - coreL - w * 0.22f, coreBot - coreTop - h * 0.30f),
      cornerRadius = CornerRadius(6f, 6f),
      style = Stroke(2f),
    )

    // Lamination striations + AC magnetic flux loop
    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 5f), 0f)
    drawRoundRect(
      color = tertiaryColor.copy(alpha = 0.65f),
      topLeft = Offset(coreL + w * 0.055f, coreTop + h * 0.075f),
      size = Size(coreR - coreL - w * 0.11f, coreBot - coreTop - h * 0.15f),
      cornerRadius = CornerRadius(8f, 8f),
      style = Stroke(width = 2.2f, pathEffect = dash),
    )

    // Primary coil windings proportional to Np
    val pCoils = ((np / 120f).roundToInt()).coerceIn(3, 10)
    val sCoils = ((ns / 120f).roundToInt()).coerceIn(2, 10)
    val coilStartY = coreTop + 14f
    val coilSpan = (coreBot - coreTop - 28f)
    for (i in 0 until pCoils) {
      val cy = coilStartY + (i + 0.5f) * (coilSpan / pCoils)
      drawLine(primaryColor, Offset(coreL - 8f, cy), Offset(coreL + w * 0.11f + 6f, cy), 4f, StrokeCap.Round)
    }
    for (i in 0 until sCoils) {
      val cy = coilStartY + (i + 0.5f) * (coilSpan / sCoils)
      drawLine(secondaryColor, Offset(coreR - w * 0.11f - 6f, cy), Offset(coreR + 8f, cy), 4f, StrokeCap.Round)
    }

    val pTxt = textMeasurer.measure("V_p=${vp.roundToInt()}V\nN_p=$np", boldStyle.copy(color = primaryColor))
    val sTxt = textMeasurer.measure("V_s=${String.format(Locale.US, "%.1f", vs)}V\nN_s=$ns", boldStyle.copy(color = secondaryColor))
    val fTxt = textMeasurer.measure("AC Φ(t)", mutedStyle.copy(color = tertiaryColor, fontWeight = FontWeight.Bold))
    drawText(pTxt, topLeft = Offset(w * 0.04f, h * 0.36f))
    drawText(sTxt, topLeft = Offset(coreR + w * 0.04f, h * 0.36f))
    drawText(fTxt, topLeft = Offset(w * 0.5f - fTxt.size.width / 2f, coreTop - 17f))

    val botLbl = textMeasurer.measure(
      if (isIdeal) "Ideal: V_s/V_p = N_s/N_p = I_p/I_s" else "Practical 80%: P_in = P_out / 0.80  (Core heat = ${(pInW - pOutW).roundToInt()} W)",
      mutedStyle.copy(color = if (isIdeal) mutedColor else errorColor, fontWeight = FontWeight.Bold),
    )
    drawText(botLbl, topLeft = Offset((w * 0.5f - botLbl.size.width / 2f).coerceAtLeast(8f), h * 0.87f))
  }

  LabeledLabSlider(
    label = "Primary AC Voltage V_p",
    valueText = "${vp.roundToInt()} V",
    value = vp,
    onValueChange = { vp = (it / 10f).roundToInt() * 10f },
    valueRange = 110f..440f,
  )
  LabeledLabSlider(
    label = "Primary Turns N_p",
    valueText = "$np turns",
    value = np.toFloat(),
    onValueChange = { np = ((it / 50f).roundToInt() * 50) },
    valueRange = 100f..1200f,
  )
  LabeledLabSlider(
    label = "Secondary Turns N_s",
    valueText = "$ns turns",
    value = ns.toFloat(),
    onValueChange = { ns = ((it / 30f).roundToInt() * 30) },
    valueRange = 30f..1200f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RlcPhasorResonanceMode() {
  var resistance by remember { mutableFloatStateOf(30f) }
  var freqHz by remember { mutableFloatStateOf(50f) }
  var lMilliHenry by remember { mutableFloatStateOf(160f) } // ~0.16 H
  var cMicroFarad by remember { mutableFloatStateOf(40f) } // ~40 uF

  val lH = lMilliHenry * 1e-3f
  val cF = cMicroFarad * 1e-6f
  val twoPiF = (2.0 * PI * freqHz).toFloat()
  val xl = twoPiF * lH
  val xc = 1f / (twoPiF * cF)
  val netX = xl - xc
  val z = sqrt(resistance * resistance + netX * netX)
  val vSource = 120f
  val iRms = vSource / z
  val cosPhi = resistance / z
  val f0 = (1.0 / (2.0 * PI * sqrt((lH * cF).toDouble()))).toFloat()

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = abs(freqHz - f0) < 2.0f,
      onClick = { freqHz = f0.coerceIn(20f, 150f) },
      label = { Text(String.format(Locale.US, "Tune to f₀ (%.1f Hz)", f0)) },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_btn_resonate"),
    )
  }

  LabMetricBanner(
    listOf(
      "Z (Impedance)" to String.format(Locale.US, "%.1f Ω", z),
      "I_rms" to String.format(Locale.US, "%.2f A", iRms),
      "cos φ" to String.format(Locale.US, "%.2f", cosPhi),
    )
  )

  ScientificText(
    text = String.format(
      Locale.US,
      "X_L = %.1f Ω  •  X_C = %.1f Ω  •  f₀ = %.1f Hz  •  True Power = %.0f W",
      xl,
      xc,
      f0,
      iRms * iRms * resistance,
    ),
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val successColor = MaterialTheme.semanticColors.success
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("em_lab_rlc_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    // Left panel: Impedance / Phasor Triangle
    val ox = w * 0.08f
    val oy = h * 0.54f
    val maxScale = 140f
    val scalePx = (w * 0.30f) / maxScale
    val rPx = (resistance * scalePx).coerceAtLeast(18f)
    val netPx = (-netX * scalePx).coerceIn(-h * 0.34f, h * 0.34f) // up for inductive (XL > XC)

    drawLine(outlineColor, Offset(ox, h * 0.14f), Offset(ox, h * 0.86f), 1.5f)
    drawLine(outlineColor, Offset(ox, oy), Offset(ox + w * 0.35f, oy), 1.5f)

    // Vector R (horizontal) -> Net X (vertical) -> Hypotenuse Z
    drawEmArrow(Offset(ox, oy), Offset(ox + rPx, oy), primaryColor, 3.2f)
    drawEmArrow(Offset(ox + rPx, oy), Offset(ox + rPx, oy + netPx), secondaryColor, 2.8f)
    drawEmArrow(Offset(ox, oy), Offset(ox + rPx, oy + netPx), successColor, 3.4f)

    val rLbl = textMeasurer.measure("R", boldStyle.copy(color = primaryColor))
    val zLbl = textMeasurer.measure(String.format(Locale.US, "Z=%.0fΩ", z), boldStyle.copy(color = successColor))
    drawText(rLbl, topLeft = Offset(ox + rPx * 0.45f, oy + 6f))
    drawText(zLbl, topLeft = Offset(ox + rPx * 0.25f, oy + netPx * 0.55f - 16f))

    // Divider line
    drawLine(outlineColor.copy(alpha = 0.5f), Offset(w * 0.47f, h * 0.10f), Offset(w * 0.47f, h * 0.90f), 1.5f)

    // Right panel: Resonance Curve I_rms vs f (20 Hz to 150 Hz)
    val gxL = w * 0.53f
    val gxR = w * 0.95f
    val gyBot = h * 0.80f
    val gyTop = h * 0.18f
    drawLine(labelColor, Offset(gxL, gyTop), Offset(gxL, gyBot), 2f)
    drawLine(labelColor, Offset(gxL, gyBot), Offset(gxR, gyBot), 2f)

    val iMaxPossible = vSource / resistance
    val curvePath = Path()
    val steps = 40
    for (s in 0..steps) {
      val fSample = 20f + (130f * s / steps)
      val wS = (2.0 * PI * fSample).toFloat()
      val netS = wS * lH - 1f / (wS * cF)
      val zS = sqrt(resistance * resistance + netS * netS)
      val iSample = vSource / zS
      val px = gxL + (gxR - gxL) * ((fSample - 20f) / 130f)
      val py = gyBot - (gyBot - gyTop) * (iSample / iMaxPossible).coerceIn(0f, 1f)
      if (s == 0) curvePath.moveTo(px, py) else curvePath.lineTo(px, py)
    }
    drawPath(curvePath, tertiaryColor, style = Stroke(3f, cap = StrokeCap.Round))

    // Current frequency operating marker
    val curX = gxL + (gxR - gxL) * ((freqHz - 20f) / 130f).coerceIn(0f, 1f)
    val curY = gyBot - (gyBot - gyTop) * (iRms / iMaxPossible).coerceIn(0f, 1f)
    drawLine(successColor.copy(alpha = 0.5f), Offset(curX, gyBot), Offset(curX, curY), 2f)
    drawCircle(successColor, 6f, Offset(curX, curY))

    val curveTitle = textMeasurer.measure(String.format(Locale.US, "I vs f (f₀=%.1f Hz)", f0), boldStyle.copy(color = tertiaryColor))
    val fCurTxt = textMeasurer.measure("f=${freqHz.roundToInt()} Hz", mutedStyle.copy(color = successColor, fontWeight = FontWeight.Bold))
    drawText(curveTitle, topLeft = Offset(gxL + 8f, h * 0.05f))
    drawText(fCurTxt, topLeft = Offset((curX - 24f).coerceIn(gxL, gxR - 52f), gyBot + 6f))
  }

  LabeledLabSlider(
    label = "Supply Frequency f",
    valueText = String.format(Locale.US, "%.1f Hz", freqHz),
    value = freqHz,
    onValueChange = { freqHz = it.roundToInt().toFloat() },
    valueRange = 20f..150f,
  )
  LabeledLabSlider(
    label = "Series Resistance R",
    valueText = "${resistance.roundToInt()} Ω",
    value = resistance,
    onValueChange = { resistance = it.roundToInt().toFloat() },
    valueRange = 10f..80f,
  )
  LabeledLabSlider(
    label = "Inductance L",
    valueText = "${lMilliHenry.roundToInt()} mH",
    value = lMilliHenry,
    onValueChange = { lMilliHenry = ((it / 10f).roundToInt() * 10f) },
    valueRange = 60f..320f,
  )
  LabeledLabSlider(
    label = "Capacitance C",
    valueText = "${cMicroFarad.roundToInt()} μF",
    value = cMicroFarad,
    onValueChange = { cMicroFarad = ((it / 5f).roundToInt() * 5f) },
    valueRange = 15f..100f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MagneticForceAndDipMode() {
  var isBilForce by remember { mutableStateOf(true) }
  var bFieldT by remember { mutableFloatStateOf(0.50f) }
  var wireCurrent by remember { mutableFloatStateOf(4.0f) }
  var angleDeg by remember { mutableFloatStateOf(90f) }

  var dipDeg by remember { mutableFloatStateOf(15f) } // ~Nigeria low dip to 90 deg pole
  val totalEarthUt = 40f // 40 uT reference

  val forceN = bFieldT * wireCurrent * 0.50f * sin(angleDeg * PI.toFloat() / 180f) // fixed L = 0.50 m
  val bH = totalEarthUt * cos(dipDeg * PI.toFloat() / 180f)
  val bV = totalEarthUt * sin(dipDeg * PI.toFloat() / 180f)

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isBilForce,
      onClick = { isBilForce = true },
      label = { Text("Force F = BIL sin θ") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_sub_bil"),
    )
    FilterChip(
      selected = !isBilForce,
      onClick = { isBilForce = false },
      label = { Text("Earth Dip Angle δ") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_sub_earth"),
    )
    if (!isBilForce) {
      FilterChip(
        selected = dipDeg < 1f,
        onClick = { dipDeg = 0f },
        label = { Text("Mag. Equator (0°)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_earth_eq"),
      )
      FilterChip(
        selected = dipDeg > 89f,
        onClick = { dipDeg = 90f },
        label = { Text("Mag. Pole (90°)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("em_lab_earth_pole"),
      )
    }
  }

  if (isBilForce) {
    LabMetricBanner(
      listOf(
        "Length L" to "0.50 m",
        "Angle θ" to "${angleDeg.roundToInt()}°",
        "Force F" to String.format(Locale.US, "%.2f N", forceN),
      )
    )
  } else {
    LabMetricBanner(
      listOf(
        "Dip δ" to "${dipDeg.roundToInt()}°",
        "B_H (cos δ)" to String.format(Locale.US, "%.1f μT", bH),
        "B_V (sin δ)" to String.format(Locale.US, "%.1f μT", bV),
      )
    )
  }

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(205.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("em_lab_magnet_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    if (isBilForce) {
      val midY = h * 0.52f
      // Left N-pole, Right S-pole magnets
      drawRoundRect(errorColor.copy(alpha = 0.22f), Offset(w * 0.06f, h * 0.24f), Size(w * 0.14f, h * 0.56f), CornerRadius(8f, 8f))
      drawRoundRect(errorColor, Offset(w * 0.06f, h * 0.24f), Size(w * 0.14f, h * 0.56f), CornerRadius(8f, 8f), style = Stroke(2.2f))
      drawRoundRect(primaryColor.copy(alpha = 0.22f), Offset(w * 0.80f, h * 0.24f), Size(w * 0.14f, h * 0.56f), CornerRadius(8f, 8f))
      drawRoundRect(primaryColor, Offset(w * 0.80f, h * 0.24f), Size(w * 0.14f, h * 0.56f), CornerRadius(8f, 8f), style = Stroke(2.2f))

      val nTxt = textMeasurer.measure("N", boldStyle.copy(color = errorColor, fontSize = 14.sp))
      val sTxt = textMeasurer.measure("S", boldStyle.copy(color = primaryColor, fontSize = 14.sp))
      drawText(nTxt, topLeft = Offset(w * 0.12f, midY - 9f))
      drawText(sTxt, topLeft = Offset(w * 0.86f, midY - 9f))

      // Horizontal uniform B field lines N -> S
      for (by in listOf(h * 0.34f, h * 0.52f, h * 0.70f)) {
        drawEmArrow(Offset(w * 0.22f, by), Offset(w * 0.78f, by), outlineColor.copy(alpha = 0.85f), 2f)
      }

      // Copper wire tilted at angleDeg relative to horizontal B
      val cx = w * 0.50f
      val halfLen = 58f
      val rad = angleDeg * PI.toFloat() / 180f
      val p1 = Offset(cx - halfLen * cos(rad), midY + halfLen * sin(rad))
      val p2 = Offset(cx + halfLen * cos(rad), midY - halfLen * sin(rad))
      drawEmArrow(p1, p2, secondaryColor, 5f)

      // Resulting upward Motor Force arrow proportional to F
      if (forceN > 0.02f) {
        val fLen = 18f + (forceN / 4.0f).coerceIn(0f, 1f) * 46f
        drawEmArrow(Offset(cx, midY), Offset(cx, midY - fLen), successColor, 3.6f)
        val fLbl = textMeasurer.measure(String.format(Locale.US, "F = %.2f N (UP)", forceN), boldStyle.copy(color = successColor))
        drawText(fLbl, topLeft = Offset(cx - fLbl.size.width / 2f, (midY - fLen - 20f).coerceAtLeast(6f)))
      } else {
        val zeroLbl = textMeasurer.measure("F = 0 N (Wire parallel to B!)", boldStyle.copy(color = errorColor))
        drawText(zeroLbl, topLeft = Offset(cx - zeroLbl.size.width / 2f, h * 0.10f))
      }

      val bInfo = textMeasurer.measure(String.format(Locale.US, "B = %.2f T  →   |   I = %.1f A", bFieldT, wireCurrent), mutedStyle)
      drawText(bInfo, topLeft = Offset(w * 0.31f, h * 0.86f))
    } else {
      val cx = w * 0.36f
      val cy = h * 0.42f
      val rad = dipDeg * PI.toFloat() / 180f
      val len = 62f

      // Horizontal ground reference & vertical component triangle
      drawLine(outlineColor, Offset(cx - 80f, cy), Offset(cx + 120f, cy), 2f)
      drawLine(outlineColor, Offset(cx, cy - 26f), Offset(cx, cy + 84f), 1.5f)
      drawCircle(outlineColor, 48f, Offset(cx, cy), style = Stroke(1.8f))

      // Earth total field vector & components
      val tipX = cx + len * cos(rad)
      val tipY = cy + len * sin(rad)
      drawEmArrow(Offset(cx, cy), Offset(tipX, cy), primaryColor, 2.8f) // B_H
      drawEmArrow(Offset(tipX, cy), Offset(tipX, tipY), secondaryColor, 2.8f) // B_V
      drawEmArrow(Offset(cx, cy), Offset(tipX, tipY), errorColor, 4f) // Dip needle N-end
      drawLine(tertiaryColor, Offset(cx, cy), Offset(cx - len * 0.7f * cos(rad), cy - len * 0.7f * sin(rad)), 3.5f, StrokeCap.Round)
      drawCircle(labelColor, 5f, Offset(cx, cy))

      val hTxt = textMeasurer.measure(String.format(Locale.US, "B_H = %.1f μT", bH), boldStyle.copy(color = primaryColor))
      val vTxt = textMeasurer.measure(String.format(Locale.US, "B_V = %.1f μT", bV), boldStyle.copy(color = secondaryColor))
      val dTxt = textMeasurer.measure(
        String.format(Locale.US, "Dip δ = %d°\ntan δ = B_V / B_H", dipDeg.roundToInt()),
        boldStyle.copy(color = errorColor),
      )
      drawText(hTxt, topLeft = Offset(w * 0.58f, h * 0.22f))
      drawText(vTxt, topLeft = Offset(w * 0.58f, h * 0.40f))
      drawText(dTxt, topLeft = Offset(w * 0.58f, h * 0.58f))
    }
  }

  if (isBilForce) {
    LabeledLabSlider(
      label = "Magnetic Flux Density B",
      valueText = String.format(Locale.US, "%.2f T", bFieldT),
      value = bFieldT,
      onValueChange = { bFieldT = (it * 10f).roundToInt() / 10f },
      valueRange = 0.1f..1.2f,
    )
    LabeledLabSlider(
      label = "Wire Current I",
      valueText = String.format(Locale.US, "%.1f A", wireCurrent),
      value = wireCurrent,
      onValueChange = { wireCurrent = (it * 2f).roundToInt() / 2f },
      valueRange = 1.0f..8.0f,
    )
    LabeledLabSlider(
      label = "Angle θ with B-Field",
      valueText = "${angleDeg.roundToInt()}°",
      value = angleDeg,
      onValueChange = { angleDeg = ((it / 15f).roundToInt() * 15f) },
      valueRange = 0f..90f,
    )
  } else {
    LabeledLabSlider(
      label = "Geomagnetic Dip Angle δ",
      valueText = "${dipDeg.roundToInt()}°",
      value = dipDeg,
      onValueChange = { dipDeg = ((it / 5f).roundToInt() * 5f) },
      valueRange = 0f..90f,
    )
  }
}

private fun DrawScope.drawEmArrow(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float = 2.6f,
) {
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  val dx = (end.x - start.x).toDouble()
  val dy = (end.y - start.y).toDouble()
  if (dx * dx + dy * dy < 4.0) return
  val angle = atan2(dy, dx)
  val headLen = 8.5f
  val spread = 0.50
  drawLine(
    color,
    end,
    Offset(end.x - (headLen * cos(angle - spread)).toFloat(), end.y - (headLen * sin(angle - spread)).toFloat()),
    strokeWidth = strokeWidth,
    cap = StrokeCap.Round,
  )
  drawLine(
    color,
    end,
    Offset(end.x - (headLen * cos(angle + spread)).toFloat(), end.y - (headLen * sin(angle + spread)).toFloat()),
    strokeWidth = strokeWidth,
    cap = StrokeCap.Round,
  )
}
