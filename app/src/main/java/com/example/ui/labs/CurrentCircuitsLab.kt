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

private enum class DcLabMode(val tag: String, val label: String) {
  CIRCUITS("dc_lab_mode_circuit", "DC Circuit & EMF"),
  METERS_BRIDGE("dc_lab_mode_meters", "Meters & Bridge"),
  ELECTROLYSIS_KWH("dc_lab_mode_electrolysis", "Electrolysis & kWh"),
}

private enum class MeterSubMode(val tag: String, val label: String) {
  AMMETER("dc_lab_sub_ammeter", "Ammeter Shunt"),
  VOLTMETER("dc_lab_sub_voltmeter", "Voltmeter Multiplier"),
  METRE_BRIDGE("dc_lab_sub_bridge", "Metre Bridge"),
}

private enum class ElectrolyteMetal(val tag: String, val label: String, val zMgPerC: Float) {
  COPPER("dc_lab_metal_cu", "Cu (0.33 mg/C)", 0.33f),
  SILVER("dc_lab_metal_ag", "Ag (1.12 mg/C)", 1.12f),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 13 (Current Electricity, Meters & Electrolysis):
 * 1. Series / Parallel DC Circuit & Internal Resistance (terminal V, lost volts Ir, branch currents)
 * 2. Galvanometer Conversions (Parallel Shunt vs Series Multiplier) & 100 cm Metre Bridge Null Bench
 * 3. Faraday's Law Electrolysis Bath (m = ZIt, Cathode plating) & Prepaid DISCO kWh Utility Billing
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CurrentCircuitsLab() {
  var mode by remember { mutableStateOf(DcLabMode.CIRCUITS) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      DcLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      DcLabMode.CIRCUITS -> DcCircuitAndEmfMode()
      DcLabMode.METERS_BRIDGE -> MetersAndBridgeMode()
      DcLabMode.ELECTROLYSIS_KWH -> ElectrolysisAndKwhMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DcCircuitAndEmfMode() {
  var isSeries by remember { mutableStateOf(true) }
  var emf by remember { mutableFloatStateOf(12f) }
  var r1 by remember { mutableFloatStateOf(4f) }
  var r2 by remember { mutableFloatStateOf(4f) }
  var internalR by remember { mutableFloatStateOf(0.5f) }

  val rExt = if (isSeries) r1 + r2 else (r1 * r2) / (r1 + r2)
  val current = emf / (rExt + internalR)
  val terminalV = current * rExt
  val lostV = current * internalR
  val loadPower = current * terminalV
  val branchI1 = if (isSeries) current else terminalV / r1
  val branchI2 = if (isSeries) current else terminalV / r2

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isSeries,
      onClick = { isSeries = true },
      label = { Text("Series R₁+R₂") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("dc_lab_cfg_series"),
    )
    FilterChip(
      selected = !isSeries,
      onClick = { isSeries = false },
      label = { Text("Parallel R₁||R₂") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("dc_lab_cfg_parallel"),
    )
  }

  LabMetricBanner(
    listOf(
      "R_ext" to String.format(Locale.US, "%.2f Ω", rExt),
      "Current I" to String.format(Locale.US, "%.2f A", current),
      "Term V" to String.format(Locale.US, "%.2f V", terminalV),
    )
  )

  ScientificText(
    text = String.format(
      Locale.US,
      "Lost Volts Ir = %.2f V  •  Load Power P = %.1f W  •  %s",
      lostV,
      loadPower,
      if (isSeries) "Same I = %.2f A".format(Locale.US, current) else "I₁ = %.2f A, I₂ = %.2f A".format(Locale.US, branchI1, branchI2),
    ),
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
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
        .height(210.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("dc_lab_circuit_canvas")
  ) {
    val w = size.width
    val h = size.height
    val leftX = w * 0.14f
    val rightX = w * 0.88f
    val topY = h * 0.22f
    val botY = h * 0.72f
    val midY = (topY + botY) * 0.5f
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    // Dashed cell boundary (EMF + internal resistance r)
    drawRoundRect(
      color = primaryColor.copy(alpha = 0.07f),
      topLeft = Offset(leftX - 24f, midY - 34f),
      size = Size(48f, 68f),
      cornerRadius = CornerRadius(8f, 8f),
    )
    drawRoundRect(
      color = primaryColor.copy(alpha = 0.45f),
      topLeft = Offset(leftX - 24f, midY - 34f),
      size = Size(48f, 68f),
      cornerRadius = CornerRadius(8f, 8f),
      style = Stroke(width = 1.6f, pathEffect = dash),
    )
    drawLine(labelColor, Offset(leftX, topY), Offset(leftX, midY - 8f), 2.8f)
    drawLine(labelColor, Offset(leftX, midY + 8f), Offset(leftX, botY), 2.8f)
    drawLine(primaryColor, Offset(leftX - 14f, midY - 8f), Offset(leftX + 14f, midY - 8f), 4f)
    drawLine(labelColor, Offset(leftX - 7f, midY + 8f), Offset(leftX + 7f, midY + 8f), 5f)
    val cellTxt = textMeasurer.measure("E=${emf.roundToInt()}V", boldStyle.copy(color = primaryColor))
    val rTxt = textMeasurer.measure("r=${String.format(Locale.US, "%.1fΩ", internalR)}", mutedStyle.copy(color = errorColor))
    drawText(cellTxt, topLeft = Offset((leftX - cellTxt.size.width / 2f).coerceAtLeast(6f), midY - 50f))
    drawText(rTxt, topLeft = Offset((leftX - rTxt.size.width / 2f).coerceAtLeast(6f), midY + 37f))

    if (isSeries) {
      val r1X = w * 0.41f
      val r2X = w * 0.70f
      val boxW = w * 0.16f
      drawLine(labelColor, Offset(leftX, topY), Offset(r1X - boxW / 2f, topY), 2.8f)
      drawRect(secondaryColor.copy(alpha = 0.16f), Offset(r1X - boxW / 2f, topY - 11f), Size(boxW, 22f))
      drawRect(secondaryColor, Offset(r1X - boxW / 2f, topY - 11f), Size(boxW, 22f), style = Stroke(2.4f))
      drawLine(labelColor, Offset(r1X + boxW / 2f, topY), Offset(r2X - boxW / 2f, topY), 2.8f)
      drawRect(tertiaryColor.copy(alpha = 0.16f), Offset(r2X - boxW / 2f, topY - 11f), Size(boxW, 22f))
      drawRect(tertiaryColor, Offset(r2X - boxW / 2f, topY - 11f), Size(boxW, 22f), style = Stroke(2.4f))
      drawLine(labelColor, Offset(r2X + boxW / 2f, topY), Offset(rightX, topY), 2.8f)
      drawLine(labelColor, Offset(rightX, topY), Offset(rightX, botY), 2.8f)
      drawLine(labelColor, Offset(leftX, botY), Offset(rightX, botY), 2.8f)

      val l1 = textMeasurer.measure("R₁=${r1.roundToInt()}Ω", boldStyle.copy(color = secondaryColor))
      val l2 = textMeasurer.measure("R₂=${r2.roundToInt()}Ω", boldStyle.copy(color = tertiaryColor))
      val vDrop1 = textMeasurer.measure(String.format(Locale.US, "V₁=%.1fV", current * r1), mutedStyle)
      val vDrop2 = textMeasurer.measure(String.format(Locale.US, "V₂=%.1fV", current * r2), mutedStyle)
      drawText(l1, topLeft = Offset(r1X - l1.size.width / 2f, topY - 28f))
      drawText(vDrop1, topLeft = Offset(r1X - vDrop1.size.width / 2f, topY + 14f))
      drawText(l2, topLeft = Offset(r2X - l2.size.width / 2f, topY - 28f))
      drawText(vDrop2, topLeft = Offset(r2X - vDrop2.size.width / 2f, topY + 14f))
    } else {
      val splitX = w * 0.34f
      val resMidX = w * 0.60f
      val boxW = w * 0.18f
      val br1Y = h * 0.22f
      val br2Y = h * 0.50f

      drawLine(labelColor, Offset(leftX, topY), Offset(splitX, br1Y), 2.8f)
      drawLine(labelColor, Offset(splitX, br1Y), Offset(splitX, br2Y), 2.8f)

      drawLine(labelColor, Offset(splitX, br1Y), Offset(resMidX - boxW / 2f, br1Y), 2.5f)
      drawRect(secondaryColor.copy(alpha = 0.16f), Offset(resMidX - boxW / 2f, br1Y - 10f), Size(boxW, 20f))
      drawRect(secondaryColor, Offset(resMidX - boxW / 2f, br1Y - 10f), Size(boxW, 20f), style = Stroke(2.4f))
      drawLine(labelColor, Offset(resMidX + boxW / 2f, br1Y), Offset(rightX, br1Y), 2.5f)

      drawLine(labelColor, Offset(splitX, br2Y), Offset(resMidX - boxW / 2f, br2Y), 2.5f)
      drawRect(tertiaryColor.copy(alpha = 0.16f), Offset(resMidX - boxW / 2f, br2Y - 10f), Size(boxW, 20f))
      drawRect(tertiaryColor, Offset(resMidX - boxW / 2f, br2Y - 10f), Size(boxW, 20f), style = Stroke(2.4f))
      drawLine(labelColor, Offset(resMidX + boxW / 2f, br2Y), Offset(rightX, br2Y), 2.5f)

      drawLine(labelColor, Offset(rightX, br1Y), Offset(rightX, botY), 2.8f)
      drawLine(labelColor, Offset(leftX, botY), Offset(rightX, botY), 2.8f)

      val b1Txt = textMeasurer.measure(String.format(Locale.US, "R₁=%.0fΩ (%.2fA)", r1, branchI1), boldStyle.copy(color = secondaryColor))
      val b2Txt = textMeasurer.measure(String.format(Locale.US, "R₂=%.0fΩ (%.2fA)", r2, branchI2), boldStyle.copy(color = tertiaryColor))
      drawText(b1Txt, topLeft = Offset(resMidX - b1Txt.size.width / 2f, br1Y - 26f))
      drawText(b2Txt, topLeft = Offset(resMidX - b2Txt.size.width / 2f, br2Y + 13f))
    }

    // Current flow arrow on bottom return rail
    drawDcArrow(Offset(rightX - 40f, botY), Offset(leftX + 40f, botY), successColor, 2.6f)

    // Bottom Terminal V vs Lost Volts stacked bar
    val barX = w * 0.14f
    val barW = w * 0.74f
    val barY = h * 0.85f
    val termFrac = (terminalV / emf).coerceIn(0f, 1f)
    drawRoundRect(
      color = errorColor.copy(alpha = 0.25f),
      topLeft = Offset(barX, barY),
      size = Size(barW, 12f),
      cornerRadius = CornerRadius(6f, 6f),
    )
    drawRoundRect(
      color = successColor,
      topLeft = Offset(barX, barY),
      size = Size(barW * termFrac, 12f),
      cornerRadius = CornerRadius(6f, 6f),
    )
    val barLbl = textMeasurer.measure(
      String.format(Locale.US, "Terminal V = %.1f V  |  Lost Ir = %.1f V", terminalV, lostV),
      mutedStyle,
    )
    drawText(barLbl, topLeft = Offset(barX, barY - 15f))
  }

  LabeledLabSlider(
    label = "Battery EMF (E)",
    valueText = "${emf.roundToInt()} V",
    value = emf,
    onValueChange = { emf = it },
    valueRange = 3f..24f,
  )
  LabeledLabSlider(
    label = "Resistor R_1",
    valueText = "${r1.roundToInt()} Ω",
    value = r1,
    onValueChange = { r1 = it },
    valueRange = 1f..20f,
  )
  LabeledLabSlider(
    label = "Resistor R_2",
    valueText = "${r2.roundToInt()} Ω",
    value = r2,
    onValueChange = { r2 = it },
    valueRange = 1f..20f,
  )
  LabeledLabSlider(
    label = "Internal Resistance r",
    valueText = String.format(Locale.US, "%.1f Ω", internalR),
    value = internalR,
    onValueChange = { internalR = (it * 10f).roundToInt() / 10f },
    valueRange = 0.0f..3.0f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MetersAndBridgeMode() {
  var subMode by remember { mutableStateOf(MeterSubMode.AMMETER) }
  var targetI by remember { mutableFloatStateOf(5.0f) } // A
  var targetV by remember { mutableFloatStateOf(10.0f) } // V
  var knownR by remember { mutableFloatStateOf(12f) } // Ω
  var unknownX by remember { mutableFloatStateOf(8f) } // Ω

  // Fixed galvanometer specs: R_g = 20 Ω, I_g = 10 mA = 0.010 A
  val rg = 20f
  val ig = 0.010f
  val rShunt = (ig * rg) / (targetI - ig).coerceAtLeast(0.05f)
  val rMultiplier = (targetV / ig) - rg
  val balanceCm = 100f * unknownX / (unknownX + knownR)

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    MeterSubMode.entries.forEach { entry ->
      FilterChip(
        selected = subMode == entry,
        onClick = { subMode = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
  }

  when (subMode) {
    MeterSubMode.AMMETER -> {
      LabMetricBanner(
        listOf(
          "Coil (Rg, Ig)" to "20 Ω, 10 mA",
          "Shunt Rs" to String.format(Locale.US, "%.3f Ω", rShunt),
          "Bypass I" to String.format(Locale.US, "%.2f A", targetI - ig),
        )
      )
    }
    MeterSubMode.VOLTMETER -> {
      LabMetricBanner(
        listOf(
          "Coil (Rg, Ig)" to "20 Ω, 10 mA",
          "Multiplier Rm" to String.format(Locale.US, "%.0f Ω", rMultiplier),
          "Total R" to String.format(Locale.US, "%.0f Ω", rMultiplier + rg),
        )
      )
    }
    MeterSubMode.METRE_BRIDGE -> {
      LabMetricBanner(
        listOf(
          "Unknown X" to String.format(Locale.US, "%.1f Ω", unknownX),
          "Standard R" to String.format(Locale.US, "%.1f Ω", knownR),
          "Null Point l" to String.format(Locale.US, "%.1f cm", balanceCm),
        )
      )
    }
  }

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
        .height(205.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("dc_lab_meters_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    when (subMode) {
      MeterSubMode.AMMETER -> {
        val cy = h * 0.44f
        val leftX = w * 0.16f
        val rightX = w * 0.84f
        val splitX = w * 0.34f
        val joinX = w * 0.66f
        val topY = h * 0.28f
        val botY = h * 0.64f

        drawLine(labelColor, Offset(leftX, cy), Offset(splitX, cy), 3f)
        drawLine(labelColor, Offset(splitX, topY), Offset(splitX, botY), 3f)
        // Top branch: Galvanometer G
        drawLine(labelColor, Offset(splitX, topY), Offset(joinX, topY), 2.5f)
        drawCircle(primaryColor.copy(alpha = 0.18f), 19f, Offset((splitX + joinX) * 0.5f, topY))
        drawCircle(primaryColor, 19f, Offset((splitX + joinX) * 0.5f, topY), style = Stroke(2.6f))
        val gTxt = textMeasurer.measure("G (20Ω)", boldStyle.copy(color = primaryColor))
        drawText(gTxt, topLeft = Offset((splitX + joinX) * 0.5f - gTxt.size.width / 2f, topY - 36f))

        // Bottom branch: Low Parallel Shunt R_s
        val midX = (splitX + joinX) * 0.5f
        drawLine(labelColor, Offset(splitX, botY), Offset(midX - 38f, botY), 2.5f)
        drawRect(successColor.copy(alpha = 0.20f), Offset(midX - 38f, botY - 10f), Size(76f, 20f))
        drawRect(successColor, Offset(midX - 38f, botY - 10f), Size(76f, 20f), style = Stroke(2.6f))
        drawLine(labelColor, Offset(midX + 38f, botY), Offset(joinX, botY), 2.5f)
        val sTxt = textMeasurer.measure(String.format(Locale.US, "Shunt R_s=%.3fΩ (PARALLEL)", rShunt), boldStyle.copy(color = successColor))
        drawText(sTxt, topLeft = Offset(midX - sTxt.size.width / 2f, botY + 15f))

        drawLine(labelColor, Offset(joinX, topY), Offset(joinX, botY), 3f)
        drawLine(labelColor, Offset(joinX, cy), Offset(rightX, cy), 3f)
        drawDcArrow(Offset(leftX - 8f, cy), Offset(splitX - 8f, cy), tertiaryColor, 2.8f)

        val inTxt = textMeasurer.measure(String.format(Locale.US, "I_total = %.2f A", targetI), boldStyle.copy(color = tertiaryColor))
        drawText(inTxt, topLeft = Offset(leftX, cy + 16f))
      }

      MeterSubMode.VOLTMETER -> {
        val cy = h * 0.48f
        val leftX = w * 0.12f
        val rightX = w * 0.88f
        val gX = w * 0.34f
        val mX = w * 0.64f

        drawLine(labelColor, Offset(leftX, cy), Offset(gX - 20f, cy), 3f)
        drawCircle(primaryColor.copy(alpha = 0.18f), 20f, Offset(gX, cy))
        drawCircle(primaryColor, 20f, Offset(gX, cy), style = Stroke(2.6f))
        drawLine(labelColor, Offset(gX + 20f, cy), Offset(mX - 42f, cy), 3f)
        drawRect(secondaryColor.copy(alpha = 0.20f), Offset(mX - 42f, cy - 11f), Size(84f, 22f))
        drawRect(secondaryColor, Offset(mX - 42f, cy - 11f), Size(84f, 22f), style = Stroke(2.6f))
        drawLine(labelColor, Offset(mX + 42f, cy), Offset(rightX, cy), 3f)

        val gTop = textMeasurer.measure("G (20Ω)", boldStyle.copy(color = primaryColor))
        val mTop = textMeasurer.measure(String.format(Locale.US, "R_m = %.0f Ω (SERIES)", rMultiplier), boldStyle.copy(color = secondaryColor))
        val vBot = textMeasurer.measure(String.format(Locale.US, "Full Scale = %.0f V  (I_g = 10 mA)", targetV), mutedStyle)
        drawText(gTop, topLeft = Offset(gX - gTop.size.width / 2f, cy - 40f))
        drawText(mTop, topLeft = Offset(mX - mTop.size.width / 2f, cy - 30f))
        drawText(vBot, topLeft = Offset(w * 0.24f, cy + 32f))
      }

      MeterSubMode.METRE_BRIDGE -> {
        val leftX = w * 0.10f
        val rightX = w * 0.90f
        val wireY = h * 0.68f
        val topY = h * 0.24f
        val midX = w * 0.50f
        val jockeyX = leftX + (rightX - leftX) * (balanceCm / 100f)

        // Brass strips & gap resistors X (left), R (right)
        drawLine(labelColor, Offset(leftX, wireY), Offset(leftX, topY), 3f)
        drawLine(labelColor, Offset(leftX, topY), Offset(w * 0.23f, topY), 3f)
        drawRect(secondaryColor.copy(alpha = 0.20f), Offset(w * 0.23f, topY - 10f), Size(w * 0.16f, 20f))
        drawRect(secondaryColor, Offset(w * 0.23f, topY - 10f), Size(w * 0.16f, 20f), style = Stroke(2.4f))
        drawLine(labelColor, Offset(w * 0.39f, topY), Offset(w * 0.61f, topY), 3f)
        drawRect(tertiaryColor.copy(alpha = 0.20f), Offset(w * 0.61f, topY - 10f), Size(w * 0.16f, 20f))
        drawRect(tertiaryColor, Offset(w * 0.61f, topY - 10f), Size(w * 0.16f, 20f), style = Stroke(2.4f))
        drawLine(labelColor, Offset(w * 0.77f, topY), Offset(rightX, topY), 3f)
        drawLine(labelColor, Offset(rightX, topY), Offset(rightX, wireY), 3f)

        // 100 cm uniform slide wire
        drawLine(primaryColor, Offset(leftX, wireY), Offset(rightX, wireY), 4.5f)
        // Galvanometer & jockey
        drawLine(successColor, Offset(midX, topY), Offset(jockeyX, wireY), 2.2f)
        drawCircle(surfaceBg, 14f, Offset(midX, (topY + wireY) * 0.5f))
        drawCircle(successColor, 14f, Offset(midX, (topY + wireY) * 0.5f), style = Stroke(2.4f))
        drawCircle(successColor, 5.5f, Offset(jockeyX, wireY))

        val xTxt = textMeasurer.measure("X=${unknownX.roundToInt()}Ω", boldStyle.copy(color = secondaryColor))
        val rTxt = textMeasurer.measure("R=${knownR.roundToInt()}Ω", boldStyle.copy(color = tertiaryColor))
        val gZero = textMeasurer.measure("G=0", boldStyle.copy(color = successColor))
        val lTxt = textMeasurer.measure(String.format(Locale.US, "l = %.1f cm  |  (100−l) = %.1f cm", balanceCm, 100f - balanceCm), mutedStyle)
        drawText(xTxt, topLeft = Offset(w * 0.24f, topY - 26f))
        drawText(rTxt, topLeft = Offset(w * 0.62f, topY - 26f))
        drawText(gZero, topLeft = Offset(midX - gZero.size.width / 2f, (topY + wireY) * 0.5f - gZero.size.height / 2f))
        drawText(lTxt, topLeft = Offset(w * 0.22f, wireY + 14f))
      }
    }
  }

  when (subMode) {
    MeterSubMode.AMMETER -> {
      LabeledLabSlider(
        label = "Target Ammeter Range I_max",
        valueText = String.format(Locale.US, "%.2f A", targetI),
        value = targetI,
        onValueChange = { targetI = (it * 4f).roundToInt() / 4f },
        valueRange = 0.5f..10.0f,
      )
    }
    MeterSubMode.VOLTMETER -> {
      LabeledLabSlider(
        label = "Target Voltmeter Range V_max",
        valueText = String.format(Locale.US, "%.0f V", targetV),
        value = targetV,
        onValueChange = { targetV = it.roundToInt().toFloat() },
        valueRange = 1f..20f,
      )
    }
    MeterSubMode.METRE_BRIDGE -> {
      LabeledLabSlider(
        label = "Unknown Resistor X",
        valueText = "${unknownX.roundToInt()} Ω",
        value = unknownX,
        onValueChange = { unknownX = it.roundToInt().toFloat() },
        valueRange = 1f..20f,
      )
      LabeledLabSlider(
        label = "Standard Resistor R",
        valueText = "${knownR.roundToInt()} Ω",
        value = knownR,
        onValueChange = { knownR = it.roundToInt().toFloat() },
        valueRange = 1f..20f,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ElectrolysisAndKwhMode() {
  var isFaraday by remember { mutableStateOf(true) }
  var metal by remember { mutableStateOf(ElectrolyteMetal.COPPER) }
  var currentA by remember { mutableFloatStateOf(2.0f) }
  var timeMin by remember { mutableFloatStateOf(20f) }

  var watts by remember { mutableFloatStateOf(1500f) }
  var hoursPerDay by remember { mutableFloatStateOf(6f) }
  var tariffNaira by remember { mutableFloatStateOf(60f) }

  val qCoulombs = currentA * (timeMin * 60f)
  val massGrams = (metal.zMgPerC * 1e-3f) * qCoulombs

  val dailyKwh = (watts / 1000f) * hoursPerDay
  val bill30Days = dailyKwh * 30f * tariffNaira
  val mainsCurrent = watts / 240f
  val recommendedFuse =
    when {
      mainsCurrent < 2.5f -> "3 A"
      mainsCurrent < 4.5f -> "5 A"
      mainsCurrent < 12.0f -> "13 A"
      else -> "30 A"
    }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isFaraday,
      onClick = { isFaraday = true },
      label = { Text("Electrolysis (m = ZIt)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("dc_lab_sub_faraday"),
    )
    FilterChip(
      selected = !isFaraday,
      onClick = { isFaraday = false },
      label = { Text("Prepaid kWh Bill") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("dc_lab_sub_kwh"),
    )
    if (isFaraday) {
      ElectrolyteMetal.entries.forEach { m ->
        FilterChip(
          selected = metal == m,
          onClick = { metal = m },
          label = { Text(m.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(m.tag),
        )
      }
    }
  }

  if (isFaraday) {
    LabMetricBanner(
      listOf(
        "Charge Q" to String.format(Locale.US, "%.0f C", qCoulombs),
        "Plated m" to String.format(Locale.US, "%.2f g", massGrams),
        "Target" to "Cathode (−)",
      )
    )
  } else {
    LabMetricBanner(
      listOf(
        "Daily kWh" to String.format(Locale.US, "%.1f kWh", dailyKwh),
        "30-Day Bill" to String.format(Locale.US, "₦%,.0f", bill30Days),
        "240V Fuse" to recommendedFuse,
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
        .testTag("dc_lab_electrolysis_canvas")
  ) {
    val w = size.width
    val h = size.height
    val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.Medium)

    if (isFaraday) {
      val tankL = w * 0.16f
      val tankR = w * 0.84f
      val tankTop = h * 0.28f
      val tankBot = h * 0.86f
      val cathX = w * 0.30f
      val anodX = w * 0.70f

      // Aqueous electrolyte bath
      drawRect(primaryColor.copy(alpha = 0.14f), Offset(tankL, tankTop + 14f), Size(tankR - tankL, tankBot - tankTop - 14f))
      drawRect(outlineColor, Offset(tankL, tankTop), Size(tankR - tankL, tankBot - tankTop), style = Stroke(2.4f))

      // Electrodes + plating buildup on Cathode
      val plateThick = 12f + (massGrams * 2.5f).coerceIn(2f, 12f)
      drawRect(secondaryColor, Offset(cathX - plateThick * 0.5f, tankTop - 8f), Size(plateThick, h * 0.44f))
      drawRect(tertiaryColor, Offset(anodX - 6f, tankTop - 8f), Size(12f, h * 0.44f))

      // Battery bridge above tank
      drawLine(labelColor, Offset(cathX, tankTop - 8f), Offset(cathX, h * 0.10f), 2.4f)
      drawLine(labelColor, Offset(anodX, tankTop - 8f), Offset(anodX, h * 0.10f), 2.4f)
      drawLine(labelColor, Offset(cathX, h * 0.10f), Offset(anodX, h * 0.10f), 2.4f)

      // Migrating cation arrows toward Cathode (−)
      val sym = if (metal == ElectrolyteMetal.COPPER) "Cu²⁺" else "Ag⁺"
      for (ry in listOf(h * 0.46f, h * 0.64f)) {
        drawDcArrow(Offset(anodX - 24f, ry), Offset(cathX + 24f, ry), successColor, 2.4f)
        val ionTxt = textMeasurer.measure(sym, boldStyle.copy(color = successColor))
        drawText(ionTxt, topLeft = Offset((cathX + anodX) * 0.5f - ionTxt.size.width / 2f, ry - 18f))
      }

      val cLbl = textMeasurer.measure("CATHODE (−)", boldStyle.copy(color = secondaryColor))
      val aLbl = textMeasurer.measure("ANODE (+)", boldStyle.copy(color = tertiaryColor))
      val mLbl = textMeasurer.measure(String.format(Locale.US, "+%.2f g plated", massGrams), boldStyle.copy(color = successColor))
      drawText(cLbl, topLeft = Offset(cathX - cLbl.size.width / 2f, tankBot + 4f))
      drawText(aLbl, topLeft = Offset(anodX - aLbl.size.width / 2f, tankBot + 4f))
      drawText(mLbl, topLeft = Offset(w * 0.38f, h * 0.04f))
    } else {
      val pad = w * 0.12f
      val barW = w * 0.76f
      val utilFrac = (dailyKwh / 36f).coerceIn(0.05f, 1f)
      val fuseColor = if (mainsCurrent > 12f) errorColor else successColor

      // Meter energy bar
      val mBarY = h * 0.34f
      drawRoundRect(outlineColor.copy(alpha = 0.35f), Offset(pad, mBarY), Size(barW, 20f), CornerRadius(10f, 10f))
      drawRoundRect(primaryColor, Offset(pad, mBarY), Size(barW * utilFrac, 20f), CornerRadius(10f, 10f))

      val h1 = textMeasurer.measure(
        String.format(Locale.US, "Load: %.0f W  ×  %.0f h/day  =  %.1f kWh/day", watts, hoursPerDay, dailyKwh),
        boldStyle.copy(color = primaryColor),
      )
      val h2 = textMeasurer.measure(
        String.format(Locale.US, "30-Day Energy: %.0f kWh   •   Cost @ ₦%.0f/kWh: ₦%,.0f", dailyKwh * 30f, tariffNaira, bill30Days),
        boldStyle,
      )
      val h3 = textMeasurer.measure(
        String.format(Locale.US, "240 V Running Current I = %.2f A   ⇒   Safest Live-Wire Fuse: %s", mainsCurrent, recommendedFuse),
        mutedStyle.copy(color = fuseColor, fontWeight = FontWeight.Bold),
      )
      drawText(h1, topLeft = Offset(pad, h * 0.16f))
      drawText(h2, topLeft = Offset(pad, h * 0.56f))
      drawText(h3, topLeft = Offset(pad, h * 0.74f))
    }
  }

  if (isFaraday) {
    LabeledLabSlider(
      label = "Electrolysis Current I",
      valueText = String.format(Locale.US, "%.1f A", currentA),
      value = currentA,
      onValueChange = { currentA = (it * 2f).roundToInt() / 2f },
      valueRange = 0.5f..5.0f,
    )
    LabeledLabSlider(
      label = "Duration t",
      valueText = "${timeMin.roundToInt()} min (${(timeMin * 60f).roundToInt()} s)",
      value = timeMin,
      onValueChange = { timeMin = it.roundToInt().toFloat() },
      valueRange = 5f..60f,
    )
  } else {
    LabeledLabSlider(
      label = "Appliance Power Rating",
      valueText = "${watts.roundToInt()} W",
      value = watts,
      onValueChange = { watts = ((it / 100f).roundToInt() * 100f) },
      valueRange = 200f..3000f,
    )
    LabeledLabSlider(
      label = "Daily Usage Hours",
      valueText = "${hoursPerDay.roundToInt()} h/day",
      value = hoursPerDay,
      onValueChange = { hoursPerDay = it.roundToInt().toFloat() },
      valueRange = 1f..12f,
    )
    LabeledLabSlider(
      label = "DISCO Tariff",
      valueText = "₦${tariffNaira.roundToInt()}/kWh",
      value = tariffNaira,
      onValueChange = { tariffNaira = ((it / 5f).roundToInt() * 5f) },
      valueRange = 40f..120f,
    )
  }
}

private fun DrawScope.drawDcArrow(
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
