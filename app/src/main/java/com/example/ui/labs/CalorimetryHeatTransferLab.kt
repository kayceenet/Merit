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
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.graphics.Brush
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
import kotlin.math.exp
import kotlin.math.roundToInt

private enum class CalLabMode(val tag: String, val label: String) {
  HEATING_CURVE("cal_lab_mode_curve", "Heating Curve"),
  MIXTURES("cal_lab_mode_mixture", "Mixtures Bench"),
  HEAT_TRANSFER("cal_lab_mode_transfer", "Conduction & RH"),
}

private enum class PressurePreset(val tag: String, val label: String, val bpC: Float, val atmLabel: String) {
  MOUNTAIN("cal_lab_pressure_low", "Mountain (90°C)", 90f, "0.7 atm"),
  SEA_LEVEL("cal_lab_pressure_std", "1 atm (100°C)", 100f, "1.0 atm"),
  COOKER("cal_lab_pressure_high", "Cooker (120°C)", 120f, "2.0 atm"),
}

private enum class SolidMetal(val tag: String, val label: String, val cJkgK: Float, val kWmK: Float) {
  COPPER("cal_lab_mat_copper", "Copper", 400f, 390f),
  ALUMINIUM("cal_lab_mat_aluminium", "Aluminium", 900f, 210f),
  IRON("cal_lab_mat_iron", "Iron", 450f, 55f),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 9 (Specific & Latent Heat, Vapours & Heat Transfer):
 * 1. Phase Heating Curve (ice -> water -> steam with pressure-shifted boiling points & KE/PE readout)
 * 2. Method of Mixtures Calorimeter (lagged cup diagram, metal block, calorimeter toggle & energy bars)
 * 3. Heat Transfer & Humidity (Fourier steady-state conduction bar vs Dew-Point RH & Thermos barrier)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CalorimetryHeatTransferLab() {
  var mode by remember { mutableStateOf(CalLabMode.HEATING_CURVE) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      CalLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      CalLabMode.HEATING_CURVE -> HeatingCurveMode()
      CalLabMode.MIXTURES -> MixturesCalorimeterMode()
      CalLabMode.HEAT_TRANSFER -> ConductionAndHumidityMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HeatingCurveMode() {
  var massKg by remember { mutableFloatStateOf(0.5f) }
  var heatKj by remember { mutableFloatStateOf(240f) }
  var pressure by remember { mutableStateOf(PressurePreset.SEA_LEVEL) }

  // Physical constants (kJ/kg and kJ/kg·K)
  val cIce = 2.1f
  val lf = 336f
  val cWater = 4.2f
  val lv = 2260f
  val cSteam = 2.0f
  val bp = pressure.bpC

  val q1 = massKg * cIce * 20f // -20 -> 0
  val q2 = q1 + massKg * lf // melt at 0
  val q3 = q2 + massKg * cWater * bp // 0 -> bp
  val q4 = q3 + massKg * lv // boil at bp
  val qMax = q4 + massKg * cSteam * 30f // bp -> bp + 30

  val clampedQ = heatKj.coerceIn(0f, qMax)
  val currentTemp =
    when {
      clampedQ <= q1 -> -20f + (clampedQ / (massKg * cIce))
      clampedQ <= q2 -> 0f
      clampedQ <= q3 -> (clampedQ - q2) / (massKg * cWater)
      clampedQ <= q4 -> bp
      else -> bp + (clampedQ - q4) / (massKg * cSteam)
    }

  val stageLabel =
    when {
      clampedQ < q1 -> "Solid Ice Warming (KE ↑)"
      clampedQ <= q2 -> "Melting Plateau 0°C (PE ↑, KE flat)"
      clampedQ < q3 -> "Liquid Water Warming (KE ↑)"
      clampedQ <= q4 -> "Boiling Plateau ${bp.roundToInt()}°C (PE ↑, KE flat)"
      else -> "Steam Superheating (KE ↑)"
    }

  val textMeasurer = rememberTextMeasurer()
  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.35f)

  LabMetricBanner(
    listOf(
      "Heat Q" to "${clampedQ.roundToInt()} kJ",
      "Temp θ" to String.format(Locale.US, "%.1f °C", currentTemp),
      "Boiling Pt" to "${bp.roundToInt()} °C (${pressure.atmLabel})",
    )
  )

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    PressurePreset.entries.forEach { preset ->
      FilterChip(
        selected = pressure == preset,
        onClick = { pressure = preset },
        label = { Text(preset.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(preset.tag),
      )
    }
  }

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("cal_lab_curve_canvas")
  ) {
    val w = size.width
    val h = size.height
    val gL = w * 0.14f
    val gR = w * 0.94f
    val gT = h * 0.14f
    val gB = h * 0.80f
    val gw = gR - gL
    val gh = gB - gT
    val dashed = PathEffect.dashPathEffect(floatArrayOf(7f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    // Use fixed max scale so changing mass visually stretches/shrinks plateaus
    val maxPlotQ = (qMax * 1.04f).coerceAtLeast(100f)
    fun xOf(q: Float): Float = gL + (q / maxPlotQ) * gw
    fun yOf(t: Float): Float = gB - ((t + 30f) / 190f) * gh

    // Axes & 0°C / bp reference lines
    drawLine(ink, Offset(gL, gB), Offset(gR, gB), strokeWidth = 2f)
    drawLine(ink, Offset(gL, gB), Offset(gL, gT), strokeWidth = 2f)
    drawLine(muted.copy(alpha = 0.45f), Offset(gL, yOf(0f)), Offset(gR, yOf(0f)), 1f, pathEffect = dashed)
    drawLine(errorColor.copy(alpha = 0.35f), Offset(gL, yOf(bp)), Offset(gR, yOf(bp)), 1f, pathEffect = dashed)

    // Shaded latent heat bands (melting and boiling)
    drawRect(secondary.copy(alpha = 0.13f), Offset(xOf(q1), yOf(0f)), Size(xOf(q2) - xOf(q1), gB - yOf(0f)))
    drawRect(errorColor.copy(alpha = 0.10f), Offset(xOf(q3), yOf(bp)), Size(xOf(q4) - xOf(q3), gB - yOf(bp)))

    val p0 = Offset(xOf(0f), yOf(-20f))
    val p1 = Offset(xOf(q1), yOf(0f))
    val p2 = Offset(xOf(q2), yOf(0f))
    val p3 = Offset(xOf(q3), yOf(bp))
    val p4 = Offset(xOf(q4), yOf(bp))
    val p5 = Offset(xOf(qMax), yOf(bp + 30f))

    val fullPath =
      Path().apply {
        moveTo(p0.x, p0.y)
        lineTo(p1.x, p1.y)
        lineTo(p2.x, p2.y)
        lineTo(p3.x, p3.y)
        lineTo(p4.x, p4.y)
        lineTo(p5.x, p5.y)
      }
    drawPath(fullPath, muted.copy(alpha = 0.45f), style = Stroke(3f, cap = StrokeCap.Round))

    // Active traced path up to clampedQ
    val activePt = Offset(xOf(clampedQ), yOf(currentTemp))
    val activePath =
      Path().apply {
        moveTo(p0.x, p0.y)
        if (clampedQ > q1) lineTo(p1.x, p1.y)
        if (clampedQ > q2) lineTo(p2.x, p2.y)
        if (clampedQ > q3) lineTo(p3.x, p3.y)
        if (clampedQ > q4) lineTo(p4.x, p4.y)
        lineTo(activePt.x, activePt.y)
      }
    val activeColor =
      when {
        clampedQ in q1..q2 -> secondary
        clampedQ in q3..q4 -> errorColor
        else -> primary
      }
    drawPath(activePath, activeColor, style = Stroke(4.5f, cap = StrokeCap.Round))

    // Dropper lines & pulsing point
    drawLine(activeColor.copy(alpha = 0.6f), Offset(activePt.x, gB), activePt, 1.4f, pathEffect = dashed)
    drawCircle(activeColor.copy(alpha = 0.24f), 11f, activePt)
    drawCircle(activeColor, 5.8f, activePt)

    drawText(textMeasurer, "θ (°C)", Offset(6f, gT - 6f), subStyle)
    drawText(textMeasurer, "${bp.roundToInt()}", Offset(gL - 26f, yOf(bp) - 6f), subStyle)
    drawText(textMeasurer, "0", Offset(gL - 14f, yOf(0f) - 6f), subStyle)
    drawText(textMeasurer, "−20", Offset(gL - 26f, yOf(-20f) - 4f), subStyle)

    drawText(textMeasurer, "L_f", Offset((p1.x + p2.x) * 0.5f - 8f, yOf(0f) - 15f), labelStyle)
    drawText(
      textMeasurer,
      "L_v (${(q4 - q3).roundToInt()} kJ)",
      Offset((p3.x + p4.x) * 0.5f - 28f, yOf(bp) - 16f),
      labelStyle,
    )
    drawText(textMeasurer, "${q2.roundToInt()}", Offset(p2.x - 10f, gB + 4f), subStyle)
    drawText(textMeasurer, "${q3.roundToInt()}", Offset(p3.x - 10f, gB + 4f), subStyle)
    drawText(textMeasurer, "${q4.roundToInt()} kJ", Offset((p4.x - 18f).coerceAtMost(gR - 36f), gB + 4f), subStyle)
    drawText(textMeasurer, stageLabel, Offset(gL + 8f, 6f), labelStyle.copy(color = tertiary))
  }

  LabeledLabSlider(
    label = "Heat Supplied Q (0 → ${qMax.roundToInt()} kJ)",
    valueText = "${clampedQ.roundToInt()} kJ",
    value = clampedQ,
    onValueChange = { heatKj = it },
    valueRange = 0f..qMax,
  )
  LabeledLabSlider(
    label = "Sample Mass m (ice → water → steam)",
    valueText = String.format(Locale.US, "%.2f kg", massKg),
    value = massKg,
    onValueChange = { newM ->
      val ratio = if (qMax > 0f) clampedQ / qMax else 0f
      massKg = newM
      val newQMax = newM * (cIce * 20f + lf + cWater * bp + lv + cSteam * 30f)
      heatKj = ratio * newQMax
    },
    valueRange = 0.20f..1.00f,
  )
  ScientificText(
    "Notice L_v = 2,260 kJ/kg is 6.7× wider than L_f = 336 kJ/kg! Raising pressure lifts boiling point from 90°C (mountain) to 120°C (pressure cooker).",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun MixturesCalorimeterMode() {
  var metal by remember { mutableStateOf(SolidMetal.IRON) }
  var includeCalorimeter by remember { mutableStateOf(true) }
  var metalMass by remember { mutableFloatStateOf(0.40f) }
  var metalTemp by remember { mutableFloatStateOf(140f) }
  var waterMass by remember { mutableFloatStateOf(0.20f) }

  val waterTemp = 20f
  val cWater = 4200f
  val cCal = if (includeCalorimeter) 0.15f * 400f else 0f // 150 g copper cup = 60 J/K
  val cMetalTotal = metalMass * metal.cJkgK
  val cWaterTotal = waterMass * cWater
  val thetaF = (cMetalTotal * metalTemp + (cWaterTotal + cCal) * waterTemp) / (cMetalTotal + cWaterTotal + cCal)

  val heatLostKj = cMetalTotal * (metalTemp - thetaF) / 1000f
  val heatWaterKj = cWaterTotal * (thetaF - waterTemp) / 1000f
  val heatCalKj = cCal * (thetaF - waterTemp) / 1000f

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
      "Equilibrium θ_f" to String.format(Locale.US, "%.1f °C", thetaF),
      "Heat Lost" to String.format(Locale.US, "%.2f kJ", heatLostKj),
      "Calorimeter C" to if (includeCalorimeter) "60 J/K" else "Ignored",
    )
  )

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
    SolidMetal.entries.forEach { m ->
      FilterChip(
        selected = metal == m,
        onClick = { metal = m },
        label = { Text("${m.label} (${m.cJkgK.roundToInt()})") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(m.tag),
      )
    }
    FilterChip(
      selected = includeCalorimeter,
      onClick = { includeCalorimeter = !includeCalorimeter },
      label = { Text(if (includeCalorimeter) "Copper Cup: ON" else "Copper Cup: OFF") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cal_lab_toggle_calorimeter"),
    )
  }

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(205.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("cal_lab_mixture_canvas")
  ) {
    val w = size.width
    val h = size.height
    val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    // Left half: cross-section of lagged copper calorimeter
    val cupCx = w * 0.27f
    val outerW = w * 0.36f
    val outerTop = h * 0.24f
    val outerBot = h * 0.86f
    val innerW = outerW * 0.72f
    val innerTop = outerTop + 8f
    val innerBot = outerBot - 14f

    // Outer jacket + cotton wool lagging
    drawRoundRect(
      color = muted.copy(alpha = 0.20f),
      topLeft = Offset(cupCx - outerW * 0.5f, outerTop),
      size = Size(outerW, outerBot - outerTop),
      cornerRadius = CornerRadius(10f, 10f),
    )
    drawRoundRect(
      color = ink,
      topLeft = Offset(cupCx - outerW * 0.5f, outerTop),
      size = Size(outerW, outerBot - outerTop),
      cornerRadius = CornerRadius(10f, 10f),
      style = Stroke(1.8f),
    )

    // Water fill inside inner copper cup
    val waterFrac = (waterMass / 1.0f).coerceIn(0.32f, 0.82f)
    val waterH = (innerBot - innerTop) * waterFrac
    drawRect(
      color = primary.copy(alpha = 0.32f),
      topLeft = Offset(cupCx - innerW * 0.5f, innerBot - waterH),
      size = Size(innerW, waterH),
    )

    // Inner copper calorimeter wall
    val cupPath =
      Path().apply {
        moveTo(cupCx - innerW * 0.5f, innerTop)
        lineTo(cupCx - innerW * 0.5f, innerBot)
        lineTo(cupCx + innerW * 0.5f, innerBot)
        lineTo(cupCx + innerW * 0.5f, innerTop)
      }
    val cupStroke = if (includeCalorimeter) secondary else muted.copy(alpha = 0.5f)
    drawPath(cupPath, cupStroke, style = Stroke(if (includeCalorimeter) 4f else 1.5f))

    // Lid
    drawRect(
      color = tertiary.copy(alpha = 0.45f),
      topLeft = Offset(cupCx - outerW * 0.52f, outerTop - 6f),
      size = Size(outerW * 1.04f, 8f),
    )

    // Submerged metal block
    val blockW = innerW * 0.36f
    val blockH = 26f + metalMass * 22f
    drawRoundRect(
      color = errorColor.copy(alpha = 0.72f),
      topLeft = Offset(cupCx - blockW * 0.65f, innerBot - blockH - 4f),
      size = Size(blockW, blockH),
      cornerRadius = CornerRadius(4f, 4f),
    )

    // Thermometer rising through lid
    val thermX = cupCx + innerW * 0.24f
    val thermTop = h * 0.06f
    val thermBot = innerBot - 10f
    drawLine(ink, Offset(thermX, thermTop), Offset(thermX, thermBot), strokeWidth = 5f, cap = StrokeCap.Round)
    val mercuryFrac = ((thetaF - 15f) / 110f).coerceIn(0.15f, 0.92f)
    val mercY = thermBot - (thermBot - thermTop) * mercuryFrac
    drawLine(errorColor, Offset(thermX, mercY), Offset(thermX, thermBot), strokeWidth = 2.8f, cap = StrokeCap.Round)
    drawCircle(errorColor, 5f, Offset(thermX, thermBot))

    drawText(textMeasurer, "θ_f=${String.format(Locale.US, "%.1f°C", thetaF)}", Offset(thermX + 8f, thermTop), labelStyle)
    drawText(textMeasurer, "Lagged Calorimeter", Offset(cupCx - 48f, outerBot + 5f), subStyle)

    // Right half: Energy balance bar chart (Heat Lost vs Heat Gained)
    val barBaseY = h * 0.80f
    val barMaxH = h * 0.54f
    val maxBarKj = heatLostKj.coerceAtLeast(1f) * 1.15f
    val barW = w * 0.12f
    val bar1X = w * 0.58f
    val bar2X = w * 0.76f

    drawLine(ink, Offset(w * 0.53f, barBaseY), Offset(w * 0.94f, barBaseY), strokeWidth = 1.8f)

    // Bar 1: Heat Lost by hot metal
    val hLost = (heatLostKj / maxBarKj) * barMaxH
    drawRect(errorColor.copy(alpha = 0.78f), Offset(bar1X, barBaseY - hLost), Size(barW, hLost))

    // Bar 2: Stacked Heat Gained (water + copper cup)
    val hWater = (heatWaterKj / maxBarKj) * barMaxH
    val hCup = (heatCalKj / maxBarKj) * barMaxH
    drawRect(primary.copy(alpha = 0.82f), Offset(bar2X, barBaseY - hWater), Size(barW, hWater))
    if (includeCalorimeter && hCup > 1f) {
      drawRect(secondary, Offset(bar2X, barBaseY - hWater - hCup), Size(barW, hCup))
    }

    drawText(textMeasurer, "Heat Balance (kJ)", Offset(w * 0.57f, h * 0.08f), labelStyle)
    drawText(
      textMeasurer,
      String.format(Locale.US, "%.1f", heatLostKj),
      Offset(bar1X + 2f, barBaseY - hLost - 14f),
      subStyle.copy(color = errorColor, fontWeight = FontWeight.Bold),
    )
    drawText(
      textMeasurer,
      String.format(Locale.US, "%.1f", heatWaterKj + heatCalKj),
      Offset(bar2X + 2f, barBaseY - hWater - hCup - 14f),
      subStyle.copy(color = successColor, fontWeight = FontWeight.Bold),
    )
    drawText(textMeasurer, "Lost", Offset(bar1X + 4f, barBaseY + 4f), subStyle)
    drawText(textMeasurer, "Gained", Offset(bar2X, barBaseY + 4f), subStyle)
    if (includeCalorimeter) {
      drawText(
        textMeasurer,
        "Cup: ${String.format(Locale.US, "%.2f", heatCalKj)} kJ",
        Offset(w * 0.56f, barBaseY + 18f),
        subStyle.copy(color = secondary),
      )
    }
  }

  LabeledLabSlider(
    label = "Hot ${metal.label} Mass m_s",
    valueText = String.format(Locale.US, "%.2f kg", metalMass),
    value = metalMass,
    onValueChange = { metalMass = it },
    valueRange = 0.10f..0.80f,
  )
  LabeledLabSlider(
    label = "Hot ${metal.label} Initial Temp θ_s",
    valueText = "${metalTemp.roundToInt()} °C",
    value = metalTemp,
    onValueChange = { metalTemp = it },
    valueRange = 50f..180f,
  )
  LabeledLabSlider(
    label = "Cold Water Mass m_w (at 20°C)",
    valueText = String.format(Locale.US, "%.2f kg", waterMass),
    value = waterMass,
    onValueChange = { waterMass = it },
    valueRange = 0.15f..0.80f,
  )
  ScientificText(
    "Toggle Copper Cup OFF/ON to see why ignoring the calorimeter's heat capacity shifts θ_f upward slightly!",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConductionAndHumidityMode() {
  var subMode by remember { mutableIntStateOf(0) } // 0 = Fourier Conduction, 1 = Dew Point & Thermos
  var metal by remember { mutableStateOf(SolidMetal.COPPER) }
  var hotTemp by remember { mutableFloatStateOf(100f) }
  var rodLenM by remember { mutableFloatStateOf(0.50f) }

  var airTemp by remember { mutableFloatStateOf(30f) }
  var dewPoint by remember { mutableFloatStateOf(20f) }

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
      selected = subMode == 0,
      onClick = { subMode = 0 },
      label = { Text("Fourier Conduction Bar") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cal_lab_sub_conduction"),
    )
    FilterChip(
      selected = subMode == 1,
      onClick = { subMode = 1 },
      label = { Text("Dew-Point RH & Thermos") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("cal_lab_sub_humidity"),
    )
  }

  if (subMode == 0) {
    val coldTemp = 20f
    val areaM2 = 4.0e-4f // 4.0 cm²
    val deltaT = hotTemp - coldTemp
    val grad = deltaT / rodLenM
    val powerW = metal.kWmK * areaM2 * deltaT / rodLenM

    LabMetricBanner(
      listOf(
        "Heat Rate Q/t" to String.format(Locale.US, "%.2f W", powerW),
        "Temp Gradient" to "${grad.roundToInt()} K/m",
        "k (${metal.label})" to "${metal.kWmK.roundToInt()} W/m·K",
      )
    )
    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      SolidMetal.entries.forEach { m ->
        FilterChip(
          selected = metal == m,
          onClick = { metal = m },
          label = { Text("${m.label} (k=${m.kWmK.roundToInt()})") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("cond_${m.tag}"),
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
          .testTag("cal_lab_transfer_canvas")
    ) {
      val w = size.width
      val h = size.height
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)

      val barL = w * 0.16f
      val maxBarW = w * 0.68f
      val drawW = maxBarW * (rodLenM / 1.0f).coerceIn(0.35f, 1.0f)
      val barR = barL + drawW
      val barTop = h * 0.16f
      val barH = 34f

      // Lagged heat-conduction rod with thermal gradient brush
      drawRoundRect(
        brush = Brush.horizontalGradient(listOf(errorColor, tertiary, primary), startX = barL, endX = barR),
        topLeft = Offset(barL, barTop),
        size = Size(drawW, barH),
        cornerRadius = CornerRadius(6f, 6f),
      )
      drawRoundRect(
        color = ink,
        topLeft = Offset(barL, barTop),
        size = Size(drawW, barH),
        cornerRadius = CornerRadius(6f, 6f),
        style = Stroke(2f),
      )
      // Heat source & cold sink blocks
      drawRect(errorColor.copy(alpha = 0.85f), Offset(barL - 18f, barTop - 6f), Size(18f, barH + 12f))
      drawRect(primary.copy(alpha = 0.85f), Offset(barR, barTop - 6f), Size(18f, barH + 12f))
      drawText(textMeasurer, "${hotTemp.roundToInt()}°C", Offset(barL - 22f, barTop - 22f), labelStyle)
      drawText(textMeasurer, "20°C", Offset(barR - 4f, barTop - 22f), labelStyle)
      drawText(textMeasurer, "L = ${String.format(Locale.US, "%.2f m", rodLenM)}  →  Q/t = ${String.format(Locale.US, "%.2f W", powerW)}", Offset(barL, barTop + barH + 4f), subStyle)

      // Linear temperature gradient graph below lagged rod
      val gTop = h * 0.54f
      val gBot = h * 0.88f
      drawLine(ink, Offset(barL, gBot), Offset(barL + maxBarW, gBot), 1.6f)
      drawLine(ink, Offset(barL, gBot), Offset(barL, gTop), 1.6f)
      val yHot = gBot - ((hotTemp - 10f) / 150f) * (gBot - gTop)
      val yCold = gBot - ((coldTemp - 10f) / 150f) * (gBot - gTop)
      drawLine(errorColor, Offset(barL, yHot), Offset(barR, yCold), 3f, cap = StrokeCap.Round)
      drawCircle(errorColor, 4.5f, Offset(barL, yHot))
      drawCircle(primary, 4.5f, Offset(barR, yCold))
      drawText(textMeasurer, "Steady linear gradient (lagged bar)", Offset(barL + 6f, gTop - 2f), subStyle)
    }

    LabeledLabSlider(
      label = "Hot End Temperature θ₂ (Cold end = 20°C)",
      valueText = "${hotTemp.roundToInt()} °C",
      value = hotTemp,
      onValueChange = { hotTemp = it },
      valueRange = 40f..150f,
    )
    LabeledLabSlider(
      label = "Lagged Rod Length L (Area A = 4.0 cm²)",
      valueText = String.format(Locale.US, "%.2f m", rodLenM),
      value = rodLenM,
      onValueChange = { rodLenM = it },
      valueRange = 0.25f..1.00f,
    )
    ScientificText(
      "Steady-state Fourier law: Q/t = kA(θ₂ − θ₁)/L. Halving rod length L doubles heat flow rate!",
      style = MaterialTheme.typography.bodySmall,
    )
  } else {
    val clampedDew = dewPoint.coerceAtMost(airTemp)
    val svpAir = svpMmHg(airTemp)
    val svpDew = svpMmHg(clampedDew)
    val rhPct = ((svpDew / svpAir) * 100f).coerceIn(0f, 100f)
    val comfortTag =
      when {
        rhPct < 35f -> "Dry (Harmattan-like)"
        rhPct <= 65f -> "Comfortable"
        else -> "Humid (Slow sweat evap.)"
      }

    LabMetricBanner(
      listOf(
        "SVP(Dew)" to String.format(Locale.US, "%.1f mmHg", svpDew),
        "SVP(Air)" to String.format(Locale.US, "%.1f mmHg", svpAir),
        "Rel. Humidity" to String.format(Locale.US, "%.0f%%", rhPct),
      )
    )

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(190.dp)
          .clip(RoundedCornerShape(14.dp))
          .background(surfaceBg)
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
          .testTag("cal_lab_transfer_canvas")
    ) {
      val w = size.width
      val h = size.height
      val labelStyle = TextStyle(color = ink, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 9.sp, fontWeight = FontWeight.Medium)
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)

      // Left side: SVP exponential curve (0..45°C)
      val gL = w * 0.10f
      val gR = w * 0.56f
      val gT = h * 0.16f
      val gB = h * 0.80f
      fun xOfT(t: Float): Float = gL + (t / 45f) * (gR - gL)
      fun yOfP(p: Float): Float = gB - (p / 75f) * (gB - gT)

      drawLine(ink, Offset(gL, gB), Offset(gR, gB), 1.8f)
      drawLine(ink, Offset(gL, gB), Offset(gL, gT), 1.8f)

      val svpPath =
        Path().apply {
          for (t in 0..45) {
            val pt = Offset(xOfT(t.toFloat()), yOfP(svpMmHg(t.toFloat())))
            if (t == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
          }
        }
      drawPath(svpPath, primary, style = Stroke(2.8f, cap = StrokeCap.Round))

      val pDew = Offset(xOfT(clampedDew), yOfP(svpDew))
      val pAir = Offset(xOfT(airTemp), yOfP(svpAir))
      drawLine(secondary, Offset(gL, pDew.y), pDew, 1.3f, pathEffect = dashed)
      drawLine(errorColor, Offset(gL, pAir.y), pAir, 1.3f, pathEffect = dashed)
      drawCircle(secondary, 5f, pDew)
      drawCircle(errorColor, 5f, pAir)
      drawText(textMeasurer, "SVP vs T (mmHg)", Offset(gL, 6f), labelStyle)
      drawText(textMeasurer, "Dew ${clampedDew.roundToInt()}°C", Offset(gL + 4f, gB + 4f), subStyle.copy(color = secondary))
      drawText(textMeasurer, "Air ${airTemp.roundToInt()}°C", Offset(gR - 44f, gB + 4f), subStyle.copy(color = errorColor))

      // Right side: Mini Thermos Flask barrier schematic
      val fx = w * 0.78f
      val fw = w * 0.24f
      val ft = h * 0.24f
      val fb = h * 0.82f
      drawRoundRect(muted.copy(alpha = 0.22f), Offset(fx - fw * 0.5f, ft), Size(fw, fb - ft), CornerRadius(12f, 12f))
      drawRoundRect(ink, Offset(fx - fw * 0.5f, ft), Size(fw, fb - ft), CornerRadius(12f, 12f), style = Stroke(2f))
      // Inner silvered vessel
      val iw = fw * 0.68f
      drawRoundRect(secondary.copy(alpha = 0.28f), Offset(fx - iw * 0.5f, ft + 8f), Size(iw, fb - ft - 16f), CornerRadius(8f, 8f))
      drawRoundRect(tertiary, Offset(fx - iw * 0.5f, ft + 8f), Size(iw, fb - ft - 16f), CornerRadius(8f, 8f), style = Stroke(2.4f))
      // Cork stopper
      drawRect(successColor.copy(alpha = 0.75f), Offset(fx - iw * 0.34f, ft - 8f), Size(iw * 0.68f, 14f))
      drawText(textMeasurer, "Thermos Layers", Offset(fx - 38f, 6f), labelStyle)
      drawText(textMeasurer, "Cork: Evap", Offset(fx - 24f, ft - 22f), subStyle)
      drawText(textMeasurer, "Vac + Silver", Offset(fx - 26f, fb + 4f), subStyle)
    }

    LabeledLabSlider(
      label = "Room Air Temperature θ_air",
      valueText = "${airTemp.roundToInt()} °C",
      value = airTemp,
      onValueChange = {
        airTemp = it
        if (dewPoint > it) dewPoint = it
      },
      valueRange = 15f..42f,
    )
    LabeledLabSlider(
      label = "Dew Point Temperature θ_dew",
      valueText = "${clampedDew.roundToInt()} °C",
      value = clampedDew,
      onValueChange = { dewPoint = it.coerceAtMost(airTemp) },
      valueRange = 5f..airTemp,
    )
    ScientificText(
      "Status: $comfortTag — RH = (${String.format(Locale.US, "%.1f", svpDew)} ÷ ${String.format(Locale.US, "%.1f", svpAir)}) × 100% = ${String.format(Locale.US, "%.0f%%", rhPct)}. Note SVP climbs exponentially with T!",
      style = MaterialTheme.typography.bodySmall,
    )
  }
}

/** Magnus-Tetens saturation vapour pressure approximation for liquid water in mmHg. */
private fun svpMmHg(tempC: Float): Float {
  val kPa = 0.61078f * exp((17.27f * tempC) / (tempC + 237.3f))
  return kPa * 7.50062f
}
