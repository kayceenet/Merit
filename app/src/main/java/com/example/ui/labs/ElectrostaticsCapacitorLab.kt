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
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class ElectrostaticsLabMode(val tag: String, val label: String) {
  CAPACITOR_NETWORK("cap_lab_mode_network", "Series / Parallel C"),
  DIELECTRIC_PLATES("cap_lab_mode_plates", "Plates & Dielectric"),
  COULOMB_NULL("cap_lab_mode_coulomb", "Coulomb & Null Point"),
}

private enum class DielectricOption(val tag: String, val label: String, val er: Float) {
  AIR("cap_lab_diel_air", "Air (1.0)", 1.0f),
  PAPER("cap_lab_diel_paper", "Paper (3.5)", 3.5f),
  GLASS("cap_lab_diel_glass", "Glass (6.0)", 6.0f),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 12 (Electrostatics, Electric Fields & Capacitors):
 * 1. Series vs Parallel Capacitor Bench (live schematic, C_eq, Q_total, V₁/V₂ split & ½CV²)
 * 2. Parallel-Plate Dielectric & Connected-vs-Isolated Battery Trap Simulator (A, d, ε_r, V/Q lock)
 * 3. Coulomb's Law, Electric Field Vectors & Like-Charge Null Point Locator
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ElectrostaticsCapacitorLab() {
  var mode by remember { mutableStateOf(ElectrostaticsLabMode.CAPACITOR_NETWORK) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      ElectrostaticsLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      ElectrostaticsLabMode.CAPACITOR_NETWORK -> CapacitorNetworkMode()
      ElectrostaticsLabMode.DIELECTRIC_PLATES -> ParallelPlatesDielectricMode()
      ElectrostaticsLabMode.COULOMB_NULL -> CoulombAndNullPointMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CapacitorNetworkMode() {
  var isParallel by remember { mutableStateOf(true) }
  var c1 by remember { mutableFloatStateOf(6f) }
  var c2 by remember { mutableFloatStateOf(3f) }
  var voltage by remember { mutableFloatStateOf(12f) }

  val cEq = if (isParallel) c1 + c2 else (c1 * c2) / (c1 + c2)
  val qTotal = cEq * voltage
  val energyTotal = 0.5f * cEq * voltage * voltage
  val v1 = if (isParallel) voltage else qTotal / c1
  val v2 = if (isParallel) voltage else qTotal / c2
  val q1 = if (isParallel) c1 * voltage else qTotal
  val q2 = if (isParallel) c2 * voltage else qTotal

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isParallel,
      onClick = { isParallel = true },
      label = { Text("Parallel (C₁+C₂)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cap_lab_net_parallel"),
    )
    FilterChip(
      selected = !isParallel,
      onClick = { isParallel = false },
      label = { Text("Series (1/C₁+1/C₂)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cap_lab_net_series"),
    )
  }

  LabMetricBanner(
    listOf(
      "C_eq" to String.format(Locale.US, "%.2f μF", cEq),
      "Charge Q" to String.format(Locale.US, "%.1f μC", qTotal),
      "Energy U" to String.format(Locale.US, "%.0f μJ", energyTotal),
    )
  )

  ScientificText(
    text =
      if (isParallel) {
        String.format(
          Locale.US,
          "Same V = %.0f V across both  •  Q₁ = %.1f μC, Q₂ = %.1f μC",
          voltage,
          q1,
          q2,
        )
      } else {
        String.format(
          Locale.US,
          "Same Q = %.1f μC on both  •  V₁ = %.1f V, V₂ = %.1f V (smaller C holds larger V!)",
          qTotal,
          v1,
          v2,
        )
      },
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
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
        .testTag("cap_lab_network_canvas")
  ) {
    val w = size.width
    val h = size.height
    val leftX = w * 0.14f
    val rightX = w * 0.88f
    val topY = h * 0.22f
    val botY = h * 0.82f
    val midY = (topY + botY) * 0.5f
    val smallStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    // Battery on left vertical rail
    drawLine(labelColor, Offset(leftX, topY), Offset(leftX, midY - 8f), strokeWidth = 3f)
    drawLine(labelColor, Offset(leftX, midY + 8f), Offset(leftX, botY), strokeWidth = 3f)
    drawLine(primaryColor, Offset(leftX - 15f, midY - 8f), Offset(leftX + 15f, midY - 8f), strokeWidth = 4.2f)
    drawLine(labelColor, Offset(leftX - 8f, midY + 8f), Offset(leftX + 8f, midY + 8f), strokeWidth = 5.2f)
    val vTag = textMeasurer.measure("${voltage.roundToInt()} V", smallStyle.copy(color = primaryColor))
    drawText(vTag, topLeft = Offset((leftX - vTag.size.width - 10f).coerceAtLeast(6f), midY - vTag.size.height / 2f))

    fun drawCapPlates(cx: Float, cy: Float, col: Color) {
      val plateHalf = 16f
      val gap = 7f
      drawLine(col, Offset(cx - gap, cy - plateHalf), Offset(cx - gap, cy + plateHalf), strokeWidth = 4.2f)
      drawLine(col, Offset(cx + gap, cy - plateHalf), Offset(cx + gap, cy + plateHalf), strokeWidth = 4.2f)
    }

    if (isParallel) {
      val br1Y = h * 0.22f
      val br2Y = h * 0.56f
      val capX = w * 0.54f
      val splitX = w * 0.30f
      val joinX = rightX

      drawLine(labelColor, Offset(leftX, topY), Offset(splitX, br1Y), strokeWidth = 3f)
      drawLine(labelColor, Offset(splitX, br1Y), Offset(splitX, br2Y), strokeWidth = 3f)
      // Branch 1 (C₁)
      drawLine(labelColor, Offset(splitX, br1Y), Offset(capX - 7f, br1Y), strokeWidth = 2.6f)
      drawCapPlates(capX, br1Y, secondaryColor)
      drawLine(labelColor, Offset(capX + 7f, br1Y), Offset(joinX, br1Y), strokeWidth = 2.6f)
      val c1Info = textMeasurer.measure(
        String.format(Locale.US, "C₁=%.0fμF  (Q₁=%.0fμC)", c1, q1),
        smallStyle.copy(color = secondaryColor),
      )
      drawText(c1Info, topLeft = Offset((capX - c1Info.size.width / 2f).coerceIn(splitX, joinX - c1Info.size.width), br1Y - 34f))

      // Branch 2 (C₂)
      drawLine(labelColor, Offset(splitX, br2Y), Offset(capX - 7f, br2Y), strokeWidth = 2.6f)
      drawCapPlates(capX, br2Y, tertiaryColor)
      drawLine(labelColor, Offset(capX + 7f, br2Y), Offset(joinX, br2Y), strokeWidth = 2.6f)
      val c2Info = textMeasurer.measure(
        String.format(Locale.US, "C₂=%.0fμF  (Q₂=%.0fμC)", c2, q2),
        smallStyle.copy(color = tertiaryColor),
      )
      drawText(c2Info, topLeft = Offset((capX - c2Info.size.width / 2f).coerceIn(splitX, joinX - c2Info.size.width), br2Y + 19f))

      drawLine(labelColor, Offset(joinX, br1Y), Offset(joinX, botY), strokeWidth = 3f)
      drawLine(labelColor, Offset(leftX, botY), Offset(joinX, botY), strokeWidth = 3f)
    } else {
      val c1X = w * 0.40f
      val c2X = w * 0.68f
      drawLine(labelColor, Offset(leftX, topY), Offset(c1X - 7f, topY), strokeWidth = 3f)
      drawCapPlates(c1X, topY, secondaryColor)
      drawLine(labelColor, Offset(c1X + 7f, topY), Offset(c2X - 7f, topY), strokeWidth = 3f)
      drawCapPlates(c2X, topY, tertiaryColor)
      drawLine(labelColor, Offset(c2X + 7f, topY), Offset(rightX, topY), strokeWidth = 3f)
      drawLine(labelColor, Offset(rightX, topY), Offset(rightX, botY), strokeWidth = 3f)
      drawLine(labelColor, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 3f)

      val c1Top = textMeasurer.measure("C₁=${c1.roundToInt()}μF", smallStyle.copy(color = secondaryColor))
      val c1Bot = textMeasurer.measure(String.format(Locale.US, "V₁=%.1fV", v1), mutedStyle)
      drawText(c1Top, topLeft = Offset(c1X - c1Top.size.width / 2f, topY - 34f))
      drawText(c1Bot, topLeft = Offset(c1X - c1Bot.size.width / 2f, topY + 20f))

      val c2Top = textMeasurer.measure("C₂=${c2.roundToInt()}μF", smallStyle.copy(color = tertiaryColor))
      val c2Bot = textMeasurer.measure(String.format(Locale.US, "V₂=%.1fV", v2), mutedStyle)
      drawText(c2Top, topLeft = Offset(c2X - c2Top.size.width / 2f, topY - 34f))
      drawText(c2Bot, topLeft = Offset(c2X - c2Bot.size.width / 2f, topY + 20f))
    }

    val footer = textMeasurer.measure(
      String.format(Locale.US, "Total Q = %.1f μC  •  Energy U = ½ C_eq V² = %.0f μJ", qTotal, energyTotal),
      mutedStyle,
    )
    drawText(footer, topLeft = Offset(w * 0.22f, botY - 18f))
  }

  LabeledLabSlider(
    label = "Capacitor C_1",
    valueText = "${c1.roundToInt()} μF",
    value = c1,
    onValueChange = { c1 = it },
    valueRange = 1f..20f,
  )
  LabeledLabSlider(
    label = "Capacitor C_2",
    valueText = "${c2.roundToInt()} μF",
    value = c2,
    onValueChange = { c2 = it },
    valueRange = 1f..20f,
  )
  LabeledLabSlider(
    label = "DC Supply Voltage V",
    valueText = "${voltage.roundToInt()} V",
    value = voltage,
    onValueChange = { voltage = it },
    valueRange = 3f..24f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ParallelPlatesDielectricMode() {
  var dielectric by remember { mutableStateOf(DielectricOption.AIR) }
  var batteryConnected by remember { mutableStateOf(true) }
  var areaCm2 by remember { mutableFloatStateOf(50f) } // 20..100 cm²
  var gapMm by remember { mutableFloatStateOf(2f) } // 1..8 mm

  val eps0 = 8.85e-12
  val refVoltage = 12.0 // V
  val refAreaM2 = 50.0 * 1e-4
  val refGapM = 2.0 * 1e-3
  val qLocked = (eps0 * refAreaM2 / refGapM) * refVoltage // locked when disconnected (~265.5 pC)

  val areaM2 = areaCm2 * 1e-4
  val gapM = gapMm * 1e-3
  val cFarad = (dielectric.er * eps0 * areaM2) / gapM
  val cPf = (cFarad * 1e12).toFloat()

  val qCoulomb = if (batteryConnected) cFarad * refVoltage else qLocked
  val vPlate = if (batteryConnected) refVoltage else qCoulomb / cFarad
  val eKvPerM = ((vPlate / gapM) / 1000.0).toFloat()
  val qPc = (qCoulomb * 1e12).toFloat()
  val uPj = (0.5 * qCoulomb * vPlate * 1e12).toFloat()

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    DielectricOption.entries.forEach { option ->
      FilterChip(
        selected = dielectric == option,
        onClick = { dielectric = option },
        label = { Text(option.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(option.tag),
      )
    }
    FilterChip(
      selected = batteryConnected,
      onClick = { batteryConnected = !batteryConnected },
      label = { Text(if (batteryConnected) "Battery: CONNECTED (V=12V)" else "Battery: ISOLATED (Q const)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cap_lab_toggle_battery"),
    )
  }

  LabMetricBanner(
    listOf(
      "Cap C" to String.format(Locale.US, "%.0f pF", cPf),
      "Voltage V" to String.format(Locale.US, "%.1f V", vPlate),
      "Field E" to String.format(Locale.US, "%.1f kV/m", eKvPerM),
    )
  )

  ScientificText(
    text = String.format(
      Locale.US,
      "Stored Q = %.0f pC  •  Energy U = %.0f pJ  (%s)",
      qPc,
      uPj,
      if (batteryConnected) "V locked: Q & U scale with C" else "Q locked: V & U scale with 1/C",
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
        .height(210.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("cap_lab_plates_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cx = w * 0.56f
    val cy = h * 0.50f
    val plateW = (w * 0.24f) + ((areaCm2 - 20f) / 80f) * (w * 0.30f)
    val gapPx = 22f + ((gapMm - 1f) / 7f) * 62f
    val topPlateY = cy - gapPx * 0.5f
    val botPlateY = cy + gapPx * 0.5f
    val plateThick = 12f
    val leftEdge = cx - plateW * 0.5f
    val rightEdge = cx + plateW * 0.5f
    val smallStyle = TextStyle(color = labelColor, fontSize = 9.5.sp, fontWeight = FontWeight.SemiBold)

    // Dielectric slab fill
    if (dielectric != DielectricOption.AIR) {
      val slabColor = if (dielectric == DielectricOption.PAPER) tertiaryColor else secondaryColor
      drawRect(
        color = slabColor.copy(alpha = 0.22f),
        topLeft = Offset(leftEdge, topPlateY),
        size = Size(plateW, gapPx),
      )
      drawRect(
        color = slabColor.copy(alpha = 0.65f),
        topLeft = Offset(leftEdge, topPlateY),
        size = Size(plateW, gapPx),
        style = Stroke(1.6f),
      )
    }

    // Electric field lines inside gap
    val fieldArrows = (4 + ((eKvPerM / 3.0f).toInt())).coerceIn(3, 9)
    for (i in 1..fieldArrows) {
      val x = leftEdge + plateW * (i.toFloat() / (fieldArrows + 1))
      drawArrowSeg(Offset(x, topPlateY + 4f), Offset(x, botPlateY - 4f), primaryColor.copy(alpha = 0.65f), 1.8f)
    }

    // Top (+) and Bottom (−) plates
    drawRoundRect(
      color = primaryColor,
      topLeft = Offset(leftEdge, topPlateY - plateThick),
      size = Size(plateW, plateThick),
      cornerRadius = CornerRadius(4f, 4f),
    )
    drawRoundRect(
      color = secondaryColor,
      topLeft = Offset(leftEdge, botPlateY),
      size = Size(plateW, plateThick),
      cornerRadius = CornerRadius(4f, 4f),
    )

    val plusCount = ((qPc / 90f).roundToInt()).coerceIn(3, 8)
    for (i in 1..plusCount) {
      val px = leftEdge + plateW * (i.toFloat() / (plusCount + 1))
      val plusTxt = textMeasurer.measure("+", smallStyle.copy(color = errorColor))
      val minusTxt = textMeasurer.measure("−", smallStyle.copy(color = secondaryColor))
      drawText(plusTxt, topLeft = Offset(px - plusTxt.size.width / 2f, topPlateY - plateThick - plusTxt.size.height - 1f))
      drawText(minusTxt, topLeft = Offset(px - minusTxt.size.width / 2f, botPlateY + plateThick + 1f))
    }

    // Battery wires on left
    val batX = w * 0.14f
    drawLine(labelColor, Offset(batX, cy - 54f), Offset(batX, cy - 8f), 2.6f)
    drawLine(labelColor, Offset(batX, cy + 8f), Offset(batX, cy + 54f), 2.6f)
    drawLine(primaryColor, Offset(batX - 12f, cy - 8f), Offset(batX + 12f, cy - 8f), 3.8f)
    drawLine(labelColor, Offset(batX - 7f, cy + 8f), Offset(batX + 7f, cy + 8f), 4.6f)
    val batLabel = textMeasurer.measure(if (batteryConnected) "12 V" else "OPEN", smallStyle.copy(color = if (batteryConnected) primaryColor else errorColor))
    drawText(batLabel, topLeft = Offset(batX - batLabel.size.width / 2f, cy + 58f))

    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    if (batteryConnected) {
      drawLine(labelColor, Offset(batX, cy - 54f), Offset(leftEdge, topPlateY - plateThick * 0.5f), 2.4f)
      drawLine(labelColor, Offset(batX, cy + 54f), Offset(leftEdge, botPlateY + plateThick * 0.5f), 2.4f)
    } else {
      drawLine(errorColor.copy(alpha = 0.55f), Offset(batX, cy - 54f), Offset(batX + 24f, cy - 64f), 2.4f, pathEffect = dash)
      drawLine(errorColor.copy(alpha = 0.55f), Offset(batX, cy + 54f), Offset(batX + 24f, cy + 64f), 2.4f, pathEffect = dash)
    }

    val capHeader = textMeasurer.measure(
      "A = ${areaCm2.roundToInt()} cm²  •  d = ${gapMm.roundToInt()} mm  •  ε_r = ${dielectric.er}",
      smallStyle.copy(color = mutedColor),
    )
    drawText(capHeader, topLeft = Offset(w * 0.24f, 8f))
  }

  LabeledLabSlider(
    label = "Plate Area A",
    valueText = "${areaCm2.roundToInt()} cm²",
    value = areaCm2,
    onValueChange = { areaCm2 = it },
    valueRange = 20f..100f,
  )
  LabeledLabSlider(
    label = "Plate Separation d",
    valueText = "${gapMm.roundToInt()} mm",
    value = gapMm,
    onValueChange = { gapMm = it },
    valueRange = 1f..8f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CoulombAndNullPointMode() {
  var sameSign by remember { mutableStateOf(true) }
  var q1Uc by remember { mutableFloatStateOf(4f) }
  var q2Uc by remember { mutableFloatStateOf(9f) }
  var distM by remember { mutableFloatStateOf(0.50f) }

  val k = 9.0e9
  val forceN = (k * (q1Uc * 1e-6) * (q2Uc * 1e-6) / (distM * distM)).toFloat()
  val rMid = distM * 0.5
  val vMidKv =
    if (sameSign) {
      ((k * (q1Uc + q2Uc) * 1e-6 / rMid) / 1000.0).toFloat()
    } else {
      ((k * (q1Uc - q2Uc) * 1e-6 / rMid) / 1000.0).toFloat()
    }

  val nullFraction =
    if (sameSign) {
      1f / (1f + sqrt(q2Uc / q1Uc))
    } else {
      null
    }
  val nullDistFromQ1 = nullFraction?.let { it * distM }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = sameSign,
      onClick = { sameSign = true },
      label = { Text("Like (+q₁, +q₂)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cap_lab_coul_like"),
    )
    FilterChip(
      selected = !sameSign,
      onClick = { sameSign = false },
      label = { Text("Dipole (+q₁, −q₂)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cap_lab_coul_dipole"),
    )
  }

  LabMetricBanner(
    listOf(
      "Force F" to String.format(Locale.US, "%.2f N", forceN),
      "Midpoint V" to String.format(Locale.US, "%.0f kV", vMidKv),
      (if (sameSign) "Null x₁" else "Interaction") to
        (nullDistFromQ1?.let { String.format(Locale.US, "%.2f m", it) } ?: "Attract"),
    )
  )

  ScientificText(
    text =
      if (nullDistFromQ1 != null) {
        String.format(
          Locale.US,
          "E_net = 0 null point sits %.2f m from +q₁ (always closer to weaker charge!)",
          nullDistFromQ1,
        )
      } else {
        "Unlike charges ATTRACT — no null point exists between them (both E vectors point toward −q₂)!"
      },
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val onSecondaryColor = MaterialTheme.colorScheme.onSecondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val onErrorColor = MaterialTheme.colorScheme.onError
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
        .testTag("cap_lab_coulomb_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cy = h * 0.50f
    val span = (distM / 0.60f).coerceIn(0.32f, 1f) * (w * 0.62f)
    val x1 = w * 0.5f - span * 0.5f
    val x2 = w * 0.5f + span * 0.5f
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 6f), 0f)
    val smallStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val whiteLabel = smallStyle.copy(color = onErrorColor)

    // Joining axis
    drawLine(outlineColor, Offset(20f, cy), Offset(w - 20f, cy), 1.6f, pathEffect = dash)

    // Field/Force indicators
    val arrowLen = (24f + (forceN * 3.5f)).coerceIn(24f, 68f)
    if (sameSign) {
      // Repulsion outward
      drawArrowSeg(Offset(x1, cy), Offset((x1 - arrowLen).coerceAtLeast(10f), cy), tertiaryColor, 3f)
      drawArrowSeg(Offset(x2, cy), Offset((x2 + arrowLen).coerceAtMost(w - 10f), cy), tertiaryColor, 3f)
    } else {
      // Attraction inward + field lines curving from + to −
      drawArrowSeg(Offset(x1 + 18f, cy), Offset((x1 + 18f + arrowLen * 0.6f).coerceAtMost(x2 - 22f), cy), tertiaryColor, 3f)
      drawArrowSeg(Offset(x2 - 18f, cy), Offset((x2 - 18f - arrowLen * 0.6f).coerceAtLeast(x1 + 22f), cy), tertiaryColor, 3f)
      for (dy in listOf(-36f, 36f)) {
        val midCurve = Offset((x1 + x2) * 0.5f, cy + dy)
        drawLine(primaryColor.copy(alpha = 0.45f), Offset(x1, cy), midCurve, 1.6f)
        drawArrowSeg(midCurve, Offset(x2 - 14f, cy), primaryColor.copy(alpha = 0.45f), 1.6f)
      }
    }

    // Charge q₁ sphere (+ primary/error)
    val r1 = 15f + (q1Uc / 9f) * 8f
    drawCircle(errorColor, radius = r1, center = Offset(x1, cy))
    val q1Tag = textMeasurer.measure("+${q1Uc.roundToInt()}", whiteLabel)
    drawText(q1Tag, topLeft = Offset(x1 - q1Tag.size.width / 2f, cy - q1Tag.size.height / 2f))

    // Charge q₂ sphere (+ error OR − secondary)
    val r2 = 15f + (q2Uc / 9f) * 8f
    val q2Col = if (sameSign) errorColor else secondaryColor
    drawCircle(q2Col, radius = r2, center = Offset(x2, cy))
    val q2Sign = if (sameSign) "+" else "−"
    val q2Tag = textMeasurer.measure("$q2Sign${q2Uc.roundToInt()}", whiteLabel.copy(color = if (sameSign) onErrorColor else onSecondaryColor))
    drawText(q2Tag, topLeft = Offset(x2 - q2Tag.size.width / 2f, cy - q2Tag.size.height / 2f))

    // Null point pin when like-charged
    if (nullFraction != null) {
      val nx = x1 + span * nullFraction
      drawLine(successColor, Offset(nx, cy - 36f), Offset(nx, cy + 36f), 2.4f, pathEffect = dash)
      drawCircle(successColor, radius = 6f, center = Offset(nx, cy))
      val nLbl = textMeasurer.measure("E = 0 (${String.format(Locale.US, "%.2f m", nullDistFromQ1)})", smallStyle.copy(color = successColor))
      drawText(nLbl, topLeft = Offset((nx - nLbl.size.width / 2f).coerceIn(8f, w - nLbl.size.width - 8f), cy - 54f))
    }

    // Bottom separation bracket
    val brY = h * 0.84f
    drawLine(mutedColor, Offset(x1, brY), Offset(x2, brY), 1.8f)
    drawLine(mutedColor, Offset(x1, brY - 5f), Offset(x1, brY + 5f), 1.8f)
    drawLine(mutedColor, Offset(x2, brY - 5f), Offset(x2, brY + 5f), 1.8f)
    val rLbl = textMeasurer.measure(String.format(Locale.US, "r = %.2f m", distM), smallStyle.copy(color = mutedColor))
    drawText(rLbl, topLeft = Offset((x1 + x2) * 0.5f - rLbl.size.width / 2f, brY + 4f))
  }

  LabeledLabSlider(
    label = "Charge q_1",
    valueText = "+${q1Uc.roundToInt()} μC",
    value = q1Uc,
    onValueChange = { q1Uc = it },
    valueRange = 1f..9f,
  )
  LabeledLabSlider(
    label = if (sameSign) "Charge +q_2" else "Charge −q_2",
    valueText = "${if (sameSign) "+" else "−"}${q2Uc.roundToInt()} μC",
    value = q2Uc,
    onValueChange = { q2Uc = it },
    valueRange = 1f..9f,
  )
  LabeledLabSlider(
    label = "Separation r",
    valueText = String.format(Locale.US, "%.2f m", distM),
    value = distM,
    onValueChange = { distM = (it * 20f).roundToInt() / 20f },
    valueRange = 0.15f..0.60f,
  )
}

private fun DrawScope.drawArrowSeg(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float = 2.4f,
) {
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  val dx = (end.x - start.x).toDouble()
  val dy = (end.y - start.y).toDouble()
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
