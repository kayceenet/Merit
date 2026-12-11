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
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class QuantumLabMode(val tag: String, val label: String) {
  PHOTOELECTRIC("qe_lab_mode_photoelectric", "Photoelectric"),
  DIODE_RECTIFIER("qe_lab_mode_rectifier", "Diode & Rectifier"),
  LOGIC_GATES("qe_lab_mode_logic", "Logic Gates"),
}

private enum class PhotoMetal(val tag: String, val label: String, val phiEv: Float) {
  CESIUM("qe_lab_metal_cs", "Cesium (2.1 eV)", 2.10f),
  SODIUM("qe_lab_metal_na", "Sodium (2.4 eV)", 2.40f),
  ZINC("qe_lab_metal_zn", "Zinc (4.3 eV)", 4.30f),
}

private enum class RectifierCircuitMode(val tag: String, val label: String) {
  FORWARD_BIAS("qe_lab_bias_fwd", "DC Forward"),
  REVERSE_BIAS("qe_lab_bias_rev", "DC Reverse"),
  HALF_WAVE("qe_lab_rect_half", "Half-Wave AC"),
  FULL_BRIDGE("qe_lab_rect_full", "4-Diode Bridge"),
}

private enum class LogicGateType(val tag: String, val label: String) {
  AND("qe_lab_gate_and", "AND"),
  OR("qe_lab_gate_or", "OR"),
  NAND("qe_lab_gate_nand", "NAND"),
  NOR("qe_lab_gate_nor", "NOR"),
  XOR("qe_lab_gate_xor", "XOR"),
  NOT("qe_lab_gate_not", "NOT"),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 15 (Modern Physics & Electronics):
 * 1. Photoelectric Emission Chamber & KE_max vs Frequency f Plot (threshold f0 & brightness invariance)
 * 2. p–n Junction Depletion Layer (Forward vs Reverse) & Half/Full-Wave CRO Rectifier + Smoothing Cap
 * 3. Digital Logic Gate Simulator (AND, OR, NAND, NOR, XOR, NOT) with Live Schematic & Truth Table
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun QuantumElectronicsLab() {
  var mode by remember { mutableStateOf(QuantumLabMode.PHOTOELECTRIC) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      QuantumLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      QuantumLabMode.PHOTOELECTRIC -> PhotoelectricBenchMode()
      QuantumLabMode.DIODE_RECTIFIER -> DiodeRectifierMode()
      QuantumLabMode.LOGIC_GATES -> DigitalLogicGateMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PhotoelectricBenchMode() {
  var metal by remember { mutableStateOf(PhotoMetal.CESIUM) }
  var freq14 by remember { mutableFloatStateOf(8.0f) } // ×10^14 Hz
  var highIntensity by remember { mutableStateOf(false) }

  // h = 4.136e-15 eV·s → hf(eV) = 0.4136 * freq14
  val hEv14 = 0.4136f
  val photonEv = hEv14 * freq14
  val f0 = metal.phiEv / hEv14
  val emits = photonEv > metal.phiEv
  val keMax = (photonEv - metal.phiEv).coerceAtLeast(0f)

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    PhotoMetal.entries.forEach { m ->
      FilterChip(
        selected = metal == m,
        onClick = { metal = m },
        label = { Text(m.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(m.tag),
      )
    }
    FilterChip(
      selected = highIntensity,
      onClick = { highIntensity = !highIntensity },
      label = { Text(if (highIntensity) "High Intensity (3×)" else "Standard Intensity (1×)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("qe_lab_toggle_intensity"),
    )
  }

  LabMetricBanner(
    listOf(
      "Photon hf" to String.format(Locale.US, "%.2f eV", photonEv),
      "f₀ (Cut-off)" to String.format(Locale.US, "%.2f×10¹⁴", f0),
      "KE_max / V_s" to if (emits) String.format(Locale.US, "%.2f eV", keMax) else "0 (Blocked)",
    )
  )

  ScientificText(
    text =
      if (emits) {
        String.format(
          Locale.US,
          "Electrons EMITTED!  •  V_s = %.2f V  •  Photocurrent: %s (Intensity affects count, NEVER KE_max!)",
          keMax,
          if (highIntensity) "3× High Flow" else "1× Normal",
        )
      } else {
        String.format(
          Locale.US,
          "ZERO Emission (hf = %.2f eV < Φ = %.2f eV) — even 3× Intensity yields ZERO electrons!",
          photonEv,
          metal.phiEv,
        )
      },
    style = MaterialTheme.typography.labelMedium,
    color = if (emits) MaterialTheme.semanticColors.success else MaterialTheme.colorScheme.error,
  )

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
        .testTag("qe_lab_photo_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    // Left panel: Photocell tube + Metal target plate + Incident Photons + Emitted Electrons
    val plateX = w * 0.14f
    val colX = w * 0.42f
    drawRoundRect(outlineColor, Offset(w * 0.06f, h * 0.14f), Size(w * 0.40f, h * 0.72f), CornerRadius(14f, 14f), style = Stroke(2f))
    drawRect(secondaryColor, Offset(plateX, h * 0.24f), Size(10f, h * 0.52f))
    drawRect(tertiaryColor, Offset(colX, h * 0.30f), Size(8f, h * 0.40f))

    // Incident photon arrows hitting metal plate (count scales with intensity)
    val rayCount = if (highIntensity) 4 else 2
    val beamColor = if (freq14 > 9.5f) tertiaryColor else if (freq14 > 6.5f) primaryColor else errorColor
    for (i in 0 until rayCount) {
      val ry = h * (0.28f + i * 0.14f)
      drawQeArrow(Offset(w * 0.34f, ry - 18f), Offset(plateX + 12f, ry), beamColor, 2.5f)
    }

    if (emits) {
      val eCount = if (highIntensity) 4 else 2
      for (i in 0 until eCount) {
        val ey = h * (0.32f + i * 0.12f)
        drawQeArrow(Offset(plateX + 14f, ey), Offset(colX - 8f, ey), successColor, 2.4f)
        drawCircle(successColor, 4f, Offset(plateX + 26f + i * 9f, ey))
      }
      val eTxt = textMeasurer.measure("e⁻ ejected!", boldStyle.copy(color = successColor))
      drawText(eTxt, topLeft = Offset(w * 0.17f, h * 0.76f))
    } else {
      val noTxt = textMeasurer.measure("0 e⁻ (f < f₀)", boldStyle.copy(color = errorColor))
      drawText(noTxt, topLeft = Offset(w * 0.17f, h * 0.76f))
    }

    // Divider
    drawLine(outlineColor.copy(alpha = 0.45f), Offset(w * 0.49f, h * 0.10f), Offset(w * 0.49f, h * 0.90f), 1.5f)

    // Right panel: KE_max (eV) vs Frequency f (4..14 ×10^14 Hz)
    val gxL = w * 0.55f
    val gxR = w * 0.94f
    val gyZero = h * 0.78f
    val gyTop = h * 0.16f
    drawLine(labelColor, Offset(gxL, gyTop), Offset(gxL, gyZero + 14f), 2f)
    drawLine(labelColor, Offset(gxL, gyZero), Offset(gxR, gyZero), 2f)

    val fStartX = gxL + (gxR - gxL) * ((f0 - 4f) / 10f).coerceIn(0f, 1f)
    val maxKe14 = (hEv14 * 14f - metal.phiEv).coerceAtLeast(0.5f)
    val maxScaleY = 4.0f
    val fEndY = gyZero - (gyZero - gyTop) * (maxKe14 / maxScaleY).coerceIn(0f, 1f)
    drawLine(primaryColor, Offset(fStartX, gyZero), Offset(gxR, fEndY), 3f)
    drawCircle(secondaryColor, 4.5f, Offset(fStartX, gyZero))

    // Current f marker
    val curX = gxL + (gxR - gxL) * ((freq14 - 4f) / 10f).coerceIn(0f, 1f)
    val curY = gyZero - (gyZero - gyTop) * (keMax / maxScaleY).coerceIn(0f, 1f)
    drawCircle(if (emits) successColor else errorColor, 6f, Offset(curX, curY))

    val gTitle = textMeasurer.measure("KE_max vs f (Slope = h)", boldStyle.copy(color = primaryColor))
    val f0Lbl = textMeasurer.measure(String.format(Locale.US, "f₀=%.1f", f0), mutedStyle.copy(color = secondaryColor, fontWeight = FontWeight.Bold))
    drawText(gTitle, topLeft = Offset(gxL + 4f, h * 0.04f))
    drawText(f0Lbl, topLeft = Offset((fStartX - 14f).coerceIn(gxL, gxR - 36f), gyZero + 4f))
  }

  LabeledLabSlider(
    label = "Incident Frequency f",
    valueText = String.format(Locale.US, "%.1f × 10¹⁴ Hz", freq14),
    value = freq14,
    onValueChange = { freq14 = (it * 2f).roundToInt() / 2f },
    valueRange = 4.0f..14.0f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DiodeRectifierMode() {
  var circuitMode by remember { mutableStateOf(RectifierCircuitMode.FORWARD_BIAS) }
  var smoothingCap by remember { mutableStateOf(false) }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    RectifierCircuitMode.entries.forEach { entry ->
      FilterChip(
        selected = circuitMode == entry,
        onClick = { circuitMode = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
    if (circuitMode == RectifierCircuitMode.HALF_WAVE || circuitMode == RectifierCircuitMode.FULL_BRIDGE) {
      FilterChip(
        selected = smoothingCap,
        onClick = { smoothingCap = !smoothingCap },
        label = { Text(if (smoothingCap) "Smoothing Cap: ON" else "Smoothing Cap: OFF") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qe_lab_toggle_cap"),
      )
    }
  }

  when (circuitMode) {
    RectifierCircuitMode.FORWARD_BIAS ->
      LabMetricBanner(listOf("Bias" to "Forward (+ to p)", "Barrier" to "Narrow (~0.7 V)", "Current" to "HIGH (Conducts)"))
    RectifierCircuitMode.REVERSE_BIAS ->
      LabMetricBanner(listOf("Bias" to "Reverse (+ to n)", "Barrier" to "Wide Depletion", "Current" to "0 mA (Blocked)"))
    RectifierCircuitMode.HALF_WAVE ->
      LabMetricBanner(listOf("Diodes" to "1 Diode", "Ripple f" to "50 Hz (1× f_in)", "Output" to if (smoothingCap) "Smoothed DC" else "Half-Pulse DC"))
    RectifierCircuitMode.FULL_BRIDGE ->
      LabMetricBanner(listOf("Diodes" to "4-Diode Bridge", "Ripple f" to "100 Hz (2× f_in)", "Output" to if (smoothingCap) "Steady Charger DC" else "Full-Pulse DC"))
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
        .testTag("qe_lab_rectifier_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    if (circuitMode == RectifierCircuitMode.FORWARD_BIAS || circuitMode == RectifierCircuitMode.REVERSE_BIAS) {
      val isFwd = circuitMode == RectifierCircuitMode.FORWARD_BIAS
      val barL = w * 0.16f
      val barR = w * 0.84f
      val barTop = h * 0.28f
      val barH = h * 0.42f
      val midX = w * 0.50f
      val depHalfW = if (isFwd) 10f else 48f

      // P-region & N-region blocks
      drawRect(primaryColor.copy(alpha = 0.16f), Offset(barL, barTop), Size(midX - depHalfW - barL, barH))
      drawRect(secondaryColor.copy(alpha = 0.16f), Offset(midX + depHalfW, barTop), Size(barR - midX - depHalfW, barH))
      // Central Depletion Layer
      drawRect(errorColor.copy(alpha = 0.18f), Offset(midX - depHalfW, barTop), Size(depHalfW * 2f, barH))
      drawRect(outlineColor, Offset(barL, barTop), Size(barR - barL, barH), style = Stroke(2.4f))

      val pLbl = textMeasurer.measure("P-Type (Holes +)", boldStyle.copy(color = primaryColor))
      val nLbl = textMeasurer.measure("N-Type (Electrons −)", boldStyle.copy(color = secondaryColor))
      val depLbl = textMeasurer.measure(
        if (isFwd) "Thin Depletion (V > 0.7 V → FLOW!)" else "Widened Depletion Layer (BLOCKS CURRENT)",
        boldStyle.copy(color = if (isFwd) successColor else errorColor),
      )
      drawText(pLbl, topLeft = Offset(barL + 10f, barTop + 12f))
      drawText(nLbl, topLeft = Offset(barR - nLbl.size.width - 10f, barTop + 12f))
      drawText(depLbl, topLeft = Offset((midX - depLbl.size.width / 2f).coerceAtLeast(8f), barTop + barH + 14f))

      if (isFwd) {
        drawQeArrow(Offset(w * 0.25f, barTop + barH * 0.62f), Offset(w * 0.75f, barTop + barH * 0.62f), successColor, 3.2f)
      }
      val batTxt = textMeasurer.measure(
        if (isFwd) "Battery: (+) to P-anode  |  (−) to N-cathode" else "Battery: (−) to P-anode  |  (+) to N-cathode",
        mutedStyle,
      )
      drawText(batTxt, topLeft = Offset((w * 0.5f - batTxt.size.width / 2f).coerceAtLeast(8f), h * 0.10f))
    } else {
      // CRO Oscilloscope Waveform: Dashed Input AC vs Solid Rectified Output
      val gxL = w * 0.10f
      val gxR = w * 0.90f
      val midY = h * 0.58f
      val amp = h * 0.34f
      val isFull = circuitMode == RectifierCircuitMode.FULL_BRIDGE

      drawLine(outlineColor, Offset(gxL, h * 0.16f), Offset(gxL, h * 0.88f), 2f)
      drawLine(outlineColor, Offset(gxL, midY), Offset(gxR, midY), 2f)

      val acPath = Path()
      val dcPath = Path()
      val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val steps = 80
      for (i in 0..steps) {
        val tFrac = i.toFloat() / steps
        val x = gxL + (gxR - gxL) * tFrac
        val s = sin(tFrac * 4.0 * PI).toFloat() // 2 full AC cycles
        val yAc = midY - amp * s
        val rectVal = if (isFull) abs(s) else s.coerceAtLeast(0f)
        val finalVal = if (smoothingCap) (0.76f + 0.24f * rectVal).coerceAtLeast(rectVal) else rectVal
        val yDc = midY - amp * finalVal
        if (i == 0) {
          acPath.moveTo(x, yAc)
          dcPath.moveTo(x, yDc)
        } else {
          acPath.lineTo(x, yAc)
          dcPath.lineTo(x, yDc)
        }
      }
      drawPath(acPath, outlineColor, style = Stroke(1.8f, pathEffect = dash))
      drawPath(dcPath, successColor, style = Stroke(3.4f, cap = StrokeCap.Round))

      val titleLbl = textMeasurer.measure(
        if (isFull) "4-Diode Bridge CRO Trace (100 Hz Ripple)" else "Single-Diode Half-Wave CRO Trace (50 Hz)",
        boldStyle.copy(color = tertiaryColor),
      )
      val capLbl = textMeasurer.measure(
        if (smoothingCap) "Parallel Capacitor holds DC level near peak!" else "Zero reverse conduction — DC pulses above 0 V",
        mutedStyle.copy(color = successColor, fontWeight = FontWeight.Bold),
      )
      drawText(titleLbl, topLeft = Offset(gxL, h * 0.04f))
      drawText(capLbl, topLeft = Offset(gxL + 8f, h * 0.82f))
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DigitalLogicGateMode() {
  var gate by remember { mutableStateOf(LogicGateType.AND) }
  var inA by remember { mutableStateOf(false) }
  var inB by remember { mutableStateOf(true) }

  fun eval(g: LogicGateType, a: Boolean, b: Boolean): Boolean =
    when (g) {
      LogicGateType.AND -> a && b
      LogicGateType.OR -> a || b
      LogicGateType.NAND -> !(a && b)
      LogicGateType.NOR -> !(a || b)
      LogicGateType.XOR -> a != b
      LogicGateType.NOT -> !a
    }

  val outY = eval(gate, inA, inB)

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(6.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    LogicGateType.entries.forEach { g ->
      FilterChip(
        selected = gate == g,
        onClick = { gate = g },
        label = { Text(g.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(g.tag),
      )
    }
  }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = inA,
      onClick = { inA = !inA },
      label = { Text("Input A = ${if (inA) 1 else 0}") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("qe_lab_in_a"),
    )
    if (gate != LogicGateType.NOT) {
      FilterChip(
        selected = inB,
        onClick = { inB = !inB },
        label = { Text("Input B = ${if (inB) 1 else 0}") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qe_lab_in_b"),
      )
    }
  }

  LabMetricBanner(
    listOf(
      "Gate" to gate.label,
      "Inputs" to if (gate == LogicGateType.NOT) "A=${if (inA) 1 else 0}" else "A=${if (inA) 1 else 0}, B=${if (inB) 1 else 0}",
      "Output Y" to if (outY) "1 (HIGH)" else "0 (LOW)",
    )
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val successColor = MaterialTheme.semanticColors.success
  val errorColor = MaterialTheme.colorScheme.error
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val onSuccess = MaterialTheme.colorScheme.onPrimary
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(195.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("qe_lab_logic_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    // Left panel: Schematic gate box + live HIGH/LOW input & LED output indicator
    val gateL = w * 0.18f
    val gateR = w * 0.42f
    val cy = h * 0.48f
    val pinAY = if (gate == LogicGateType.NOT) cy else h * 0.36f
    val pinBY = h * 0.60f

    drawLine(if (inA) successColor else outlineColor, Offset(w * 0.05f, pinAY), Offset(gateL, pinAY), 3.4f)
    if (gate != LogicGateType.NOT) {
      drawLine(if (inB) successColor else outlineColor, Offset(w * 0.05f, pinBY), Offset(gateL, pinBY), 3.4f)
    }

    drawRoundRect(
      color = primaryColor.copy(alpha = 0.14f),
      topLeft = Offset(gateL, h * 0.24f),
      size = Size(gateR - gateL, h * 0.48f),
      cornerRadius = CornerRadius(12f, 12f),
    )
    drawRoundRect(
      color = primaryColor,
      topLeft = Offset(gateL, h * 0.24f),
      size = Size(gateR - gateL, h * 0.48f),
      cornerRadius = CornerRadius(12f, 12f),
      style = Stroke(2.6f),
    )
    val gCenterTxt = textMeasurer.measure(gate.label, boldStyle.copy(color = primaryColor, fontSize = 13.sp))
    drawText(gCenterTxt, topLeft = Offset((gateL + gateR) * 0.5f - gCenterTxt.size.width / 2f, cy - gCenterTxt.size.height / 2f))

    // Output wire & LED indicator
    val hasBubble = gate == LogicGateType.NAND || gate == LogicGateType.NOR || gate == LogicGateType.NOT
    val wireStartX = if (hasBubble) gateR + 11f else gateR
    if (hasBubble) {
      drawCircle(surfaceBg, 5.5f, Offset(gateR + 5.5f, cy))
      drawCircle(primaryColor, 5.5f, Offset(gateR + 5.5f, cy), style = Stroke(2.4f))
    }
    drawLine(if (outY) successColor else outlineColor, Offset(wireStartX, cy), Offset(w * 0.52f, cy), 3.4f)
    drawCircle(if (outY) successColor else errorColor.copy(alpha = 0.25f), 14f, Offset(w * 0.55f, cy))
    drawCircle(if (outY) successColor else outlineColor, 14f, Offset(w * 0.55f, cy), style = Stroke(2.2f))

    val yInCircle = textMeasurer.measure(
      if (outY) "1" else "0",
      boldStyle.copy(color = if (outY) onSuccess else labelColor, fontSize = 11.sp),
    )
    drawText(yInCircle, topLeft = Offset(w * 0.55f - yInCircle.size.width / 2f, cy - yInCircle.size.height / 2f))

    val aLbl = textMeasurer.measure("A=${if (inA) 1 else 0}", boldStyle.copy(color = if (inA) successColor else mutedColor))
    drawText(aLbl, topLeft = Offset(w * 0.05f, pinAY - 16f))
    if (gate != LogicGateType.NOT) {
      val bLbl = textMeasurer.measure("B=${if (inB) 1 else 0}", boldStyle.copy(color = if (inB) successColor else mutedColor))
      drawText(bLbl, topLeft = Offset(w * 0.05f, pinBY + 4f))
    }

    // Right panel: Live Truth Table with active row highlighted
    val tx = w * 0.64f
    val header = textMeasurer.measure(if (gate == LogicGateType.NOT) "A  |  Y" else "A  B  |  Y", boldStyle.copy(color = primaryColor))
    drawText(header, topLeft = Offset(tx, h * 0.10f))

    val rows =
      if (gate == LogicGateType.NOT) listOf(false to false, true to false)
      else listOf(false to false, false to true, true to false, true to true)
    rows.forEachIndexed { idx, (ra, rb) ->
      val ry = h * (0.28f + idx * 0.16f)
      val rowOut = eval(gate, ra, rb)
      val active = if (gate == LogicGateType.NOT) ra == inA else (ra == inA && rb == inB)
      if (active) {
        drawRoundRect(
          color = successColor.copy(alpha = 0.22f),
          topLeft = Offset(tx - 6f, ry - 2f),
          size = Size(w * 0.31f, h * 0.14f),
          cornerRadius = CornerRadius(6f, 6f),
        )
      }
      val rowStr =
        if (gate == LogicGateType.NOT) "${if (ra) 1 else 0}  |  ${if (rowOut) 1 else 0}"
        else "${if (ra) 1 else 0}  ${if (rb) 1 else 0}  |  ${if (rowOut) 1 else 0}"
      val rTxt = textMeasurer.measure(
        rowStr,
        if (active) boldStyle.copy(color = successColor) else mutedStyle,
      )
      drawText(rTxt, topLeft = Offset(tx, ry))
    }
  }
}

private fun DrawScope.drawQeArrow(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float = 2.5f,
) {
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  val dx = (end.x - start.x).toDouble()
  val dy = (end.y - start.y).toDouble()
  if (dx * dx + dy * dy < 4.0) return
  val angle = kotlin.math.atan2(dy, dx)
  val headLen = 8f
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
