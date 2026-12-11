package com.example.ui.labs

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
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
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ScientificText
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class TbLabMode(val tag: String, val label: String) {
  CAST_UNIT("tb_lab_mode_cast", "CAST Unit Circle"),
  COSINE_SINE("tb_lab_mode_tri", "Cosine & Sine Rules"),
  BEARINGS_NAV("tb_lab_mode_bear", "2-Leg Bearings"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 11:
 * 1. CAST Unit Circle (drag/slide 0°–359° standard angle, reference α & sin/cos/tan signs)
 * 2. Acute vs Obtuse Non-Right Triangle Solver (Cosine Rule −2ab cos C sign flip + Area ½ab sin C)
 * 3. Two-Leg 3-Figure Bearing Navigator (Parallel North lines, back-bearing, ΔOAB & return bearing)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TrigBearingsLab() {
  var mode by remember { mutableStateOf(TbLabMode.CAST_UNIT) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      TbLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      TbLabMode.CAST_UNIT -> CastUnitCircleMode()
      TbLabMode.COSINE_SINE -> CosineSineRuleMode()
      TbLabMode.BEARINGS_NAV -> TwoLegBearingsMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CastUnitCircleMode() {
  var angleDeg by remember { mutableIntStateOf(150) }
  val rad = angleDeg * PI / 180.0
  val sinV = sin(rad)
  val cosV = cos(rad)
  val tanStr = if (abs(cosV) < 0.02) "Undef" else String.format(Locale.US, "%.2f", sinV / cosV)
  val quadrant =
    when {
      angleDeg < 90 -> "Q1 (All +)"
      angleDeg < 180 -> "Q2 (Sin +)"
      angleDeg < 270 -> "Q3 (Tan +)"
      else -> "Q4 (Cos +)"
    }
  val refAlpha =
    when {
      angleDeg <= 90 -> angleDeg
      angleDeg <= 180 -> 180 - angleDeg
      angleDeg <= 270 -> angleDeg - 180
      else -> 360 - angleDeg
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outlineVariant
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceVariant.copy(alpha = 0.35f))
        .border(1.dp, outline, RoundedCornerShape(14.dp))
        .pointerInput(Unit) {
          fun angleFrom(pos: Offset): Int {
            val cx = size.width * 0.36f
            val cy = size.height * 0.52f
            val raw = (atan2((cy - pos.y).toDouble(), (pos.x - cx).toDouble()) * 180.0 / PI).roundToInt()
            return ((raw % 360) + 360) % 360
          }
          detectTapGestures { angleDeg = angleFrom(it) }
        }
        .pointerInput(Unit) {
          detectDragGestures { change, _ ->
            change.consume()
            val cx = size.width * 0.36f
            val cy = size.height * 0.52f
            val raw = (atan2((cy - change.position.y).toDouble(), (change.position.x - cx).toDouble()) * 180.0 / PI).roundToInt()
            angleDeg = ((raw % 360) + 360) % 360
          }
        }
        .testTag("tb_lab_cast_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cx = w * 0.36f
    val cy = h * 0.52f
    val r = h * 0.38f
    val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    drawCircle(outline, radius = r, center = Offset(cx, cy), style = Stroke(2.4f))
    drawLine(outline, Offset(cx - r - 10f, cy), Offset(cx + r + 10f, cy), strokeWidth = 1.6f)
    drawLine(outline, Offset(cx, cy - r - 10f), Offset(cx, cy + r + 10f), strokeWidth = 1.6f)

    // CAST quadrant letters
    drawLabel("A+", cx + r * 0.42f, cy - r * 0.58f, subStyle.copy(color = primary))
    drawLabel("S+", cx - r * 0.65f, cy - r * 0.58f, subStyle.copy(color = secondary))
    drawLabel("T+", cx - r * 0.65f, cy + r * 0.35f, subStyle.copy(color = secondary))
    drawLabel("C+", cx + r * 0.42f, cy + r * 0.35f, subStyle.copy(color = primary))

    val px = cx + r * cos(rad).toFloat()
    val py = cy - r * sin(rad).toFloat()
    drawLine(secondary, Offset(px, cy), Offset(px, py), strokeWidth = 2.0f, pathEffect = dashed)
    drawLine(errorColor, Offset(cx, cy), Offset(px, cy), strokeWidth = 2.4f)
    drawLine(primary, Offset(cx, cy), Offset(px, py), strokeWidth = 3.2f, cap = StrokeCap.Round)
    drawCircle(primary, radius = 6f, center = Offset(px, py))

    val rx = w * 0.63f
    drawLabel("Standard θ = $angleDeg°", rx, h * 0.14f, labelStyle.copy(color = primary))
    drawLabel(quadrant, rx, h * 0.34f, labelStyle.copy(color = secondary))
    drawLabel("Acute Ref α = $refAlpha°", rx, h * 0.54f, subStyle)
    drawLabel("x=cosθ (${if (cosV >= 0) "+" else "−"}), y=sinθ (${if (sinV >= 0) "+" else "−"})", rx, h * 0.72f, subStyle.copy(color = errorColor))
  }

  FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
    FilterChip(
      selected = angleDeg == 150,
      onClick = { angleDeg = 150 },
      label = { Text("150° Q2 (cos=−√3/2)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("tb_lab_preset_150"),
    )
    FilterChip(
      selected = angleDeg == 240,
      onClick = { angleDeg = 240 },
      label = { Text("240° Q3 (tan=+√3)") },
      modifier = Modifier.minimumInteractiveComponentSize(),
    )
  }

  LabMetricBanner(
    listOf(
      "sin θ" to String.format(Locale.US, "%.2f", sinV),
      "cos θ" to String.format(Locale.US, "%.2f", cosV),
      "tan θ" to tanStr,
    )
  )

  LabeledLabSlider(
    label = "Standard Anticlockwise Angle θ",
    valueText = "$angleDeg° ($quadrant)",
    value = angleDeg.toFloat(),
    onValueChange = { angleDeg = it.roundToInt() },
    valueRange = 0f..359f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CosineSineRuleMode() {
  var sideA by remember { mutableFloatStateOf(5f) }
  var sideB by remember { mutableFloatStateOf(8f) }
  var angleC by remember { mutableIntStateOf(120) }

  val cRad = angleC * PI / 180.0
  val cosC = cos(cRad)
  val sideC = sqrt((sideA * sideA + sideB * sideB - 2.0 * sideA * sideB * cosC).coerceAtLeast(0.0))
  val area = 0.5 * sideA * sideB * sin(cRad)
  val circumR = if (sin(cRad) > 0.05) sideC / (2.0 * sin(cRad)) else 0.0

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceVariant.copy(alpha = 0.35f))
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("tb_lab_tri_canvas")
  ) {
    val w = size.width
    val h = size.height
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    val scale = (h * 0.058f)
    val baseOrigin = Offset(w * 0.25f, h * 0.78f)
    val ptA = Offset(baseOrigin.x + sideB * scale, baseOrigin.y)
    // Angle C at baseOrigin going upward-left when obtuse (>90°) or upward-right (<90°)
    val ptB = Offset(baseOrigin.x + sideA * scale * cos(cRad).toFloat(), baseOrigin.y - sideA * scale * sin(cRad).toFloat())

    val triPath = Path().apply {
      moveTo(baseOrigin.x, baseOrigin.y)
      lineTo(ptA.x, ptA.y)
      lineTo(ptB.x, ptB.y)
      close()
    }
    drawPath(triPath, primary.copy(alpha = 0.14f))
    drawLine(primary, baseOrigin, ptA, strokeWidth = 2.8f)
    drawLine(secondary, baseOrigin, ptB, strokeWidth = 2.8f)
    drawLine(errorColor, ptA, ptB, strokeWidth = 2.8f)

    listOf(baseOrigin, ptA, ptB).forEach { drawCircle(ink, 4.5f, it) }
    drawLabel("C ($angleC°)", baseOrigin.x - 16f, baseOrigin.y + 4f, labelStyle.copy(color = secondary))
    drawLabel("a=${sideA.roundToInt()}", (baseOrigin.x + ptB.x) / 2f - 24f, (baseOrigin.y + ptB.y) / 2f, subStyle.copy(color = secondary))
    drawLabel("b=${sideB.roundToInt()}", (baseOrigin.x + ptA.x) / 2f - 10f, baseOrigin.y + 6f, subStyle.copy(color = primary))
    drawLabel("c=${String.format(Locale.US, "%.1f", sideC)}", (ptA.x + ptB.x) / 2f + 6f, (ptA.y + ptB.y) / 2f - 14f, labelStyle.copy(color = errorColor))

    val rx = w * 0.62f
    drawLabel(if (angleC > 90) "Obtuse: cos C < 0 (ADDS!)" else if (angleC == 90) "Right Δ (Pythagoras)" else "Acute: cos C > 0", rx, h * 0.16f, labelStyle.copy(color = errorColor))
    drawLabel("cos $angleC° = ${String.format(Locale.US, "%.2f", cosC)}", rx, h * 0.38f, subStyle)
    drawLabel("c = √(a²+b²−2ab cos C)", rx, h * 0.58f, subStyle.copy(color = primary))
    drawLabel("Sine 2R = c / sin C", rx, h * 0.76f, subStyle.copy(color = secondary))
  }

  FilterChip(
    selected = angleC == 120 && sideA.roundToInt() == 3 && sideB.roundToInt() == 5,
    onClick = {
      sideA = 3f
      sideB = 5f
      angleC = 120
    },
    label = { Text("3-5-7 Obtuse Preset (120°)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("tb_lab_preset_obtuse"),
  )

  LabMetricBanner(
    listOf(
      "Opposite c" to String.format(Locale.US, "%.2f cm", sideC),
      "Area ½ab sin C" to String.format(Locale.US, "%.1f cm²", area),
      "Circumradius R" to String.format(Locale.US, "%.2f", circumR),
    )
  )

  LabeledLabSlider(label = "Enclosed Angle ∠C", valueText = "$angleC°", value = angleC.toFloat(), onValueChange = { angleC = it.roundToInt() }, valueRange = 30f..150f)
  LabeledLabSlider(label = "Adjacent Side a", valueText = "${sideA.roundToInt()} cm", value = sideA, onValueChange = { sideA = it }, valueRange = 3f..9f)
  LabeledLabSlider(label = "Adjacent Side b", valueText = "${sideB.roundToInt()} cm", value = sideB, onValueChange = { sideB = it }, valueRange = 3f..10f)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TwoLegBearingsMode() {
  var bear1 by remember { mutableIntStateOf(40) }
  var bear2 by remember { mutableIntStateOf(130) }
  var dist1 by remember { mutableFloatStateOf(12f) }
  var dist2 by remember { mutableFloatStateOf(16f) }

  val back1 = (bear1 + 180) % 360
  val diffRaw = abs(back1 - bear2)
  val interiorAngle = if (diffRaw > 180) 360 - diffRaw else diffRaw

  val b1Rad = bear1 * PI / 180.0
  val b2Rad = bear2 * PI / 180.0
  // East (+x), North (+y)
  val eTotal = dist1 * sin(b1Rad) + dist2 * sin(b2Rad)
  val nTotal = dist1 * cos(b1Rad) + dist2 * cos(b2Rad)
  val netDist = sqrt(eTotal * eTotal + nTotal * nTotal)
  val netBearingRaw = (atan2(eTotal, nTotal) * 180.0 / PI).roundToInt()
  val netBearing = ((netBearingRaw % 360) + 360) % 360

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceVariant.copy(alpha = 0.35f))
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("tb_lab_bear_canvas")
  ) {
    val w = size.width
    val h = size.height
    val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    val pO = Offset(w * 0.28f, h * 0.56f)
    val scale = 2.6f
    val pA = Offset(pO.x + (dist1 * sin(b1Rad)).toFloat() * scale, pO.y - (dist1 * cos(b1Rad)).toFloat() * scale)
    val pB = Offset(pA.x + (dist2 * sin(b2Rad)).toFloat() * scale, pA.y - (dist2 * cos(b2Rad)).toFloat() * scale)

    // Parallel North lines at O and A
    drawLine(muted, Offset(pO.x, pO.y + 18f), Offset(pO.x, pO.y - 44f), strokeWidth = 1.5f, pathEffect = dashed)
    drawLine(muted, Offset(pA.x, pA.y + 18f), Offset(pA.x, pA.y - 44f), strokeWidth = 1.5f, pathEffect = dashed)

    drawLine(primary, pO, pA, strokeWidth = 3.0f)
    drawLine(secondary, pA, pB, strokeWidth = 3.0f)
    drawLine(errorColor, pO, pB, strokeWidth = 2.4f, pathEffect = dashed)

    listOf(pO, pA, pB).forEach { drawCircle(ink, 4.5f, it) }
    drawLabel("O", pO.x - 14f, pO.y + 2f, labelStyle)
    drawLabel("A", pA.x + 5f, pA.y - 14f, labelStyle.copy(color = primary))
    drawLabel("B", pB.x + 5f, pB.y - 4f, labelStyle.copy(color = errorColor))
    drawLabel("N↑", pO.x - 8f, pO.y - 56f, subStyle)
    drawLabel("N↑", pA.x - 8f, pA.y - 56f, subStyle)

    val rx = w * 0.62f
    drawLabel("Back A→O = ${String.format("%03d°", back1)}", rx, h * 0.16f, labelStyle.copy(color = primary))
    drawLabel("Interior ∠OAB = $interiorAngle°", rx, h * 0.36f, labelStyle.copy(color = secondary))
    drawLabel("Distance OB = ${String.format(Locale.US, "%.1f km", netDist)}", rx, h * 0.56f, labelStyle.copy(color = errorColor))
    drawLabel("Bearing O→B = ${String.format("%03d°", netBearing)}", rx, h * 0.74f, subStyle)
  }

  FilterChip(
    selected = bear1 == 40 && bear2 == 130,
    onClick = {
      bear1 = 40
      bear2 = 130
      dist1 = 12f
      dist2 = 16f
    },
    label = { Text("12-16-20 Right Bearing (040° → 130°)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("tb_lab_preset_right_bear"),
  )

  LabMetricBanner(
    listOf(
      "Interior ∠OAB" to "$interiorAngle°",
      "Direct OB" to String.format(Locale.US, "%.1f km", netDist),
      "Bearing O→B" to String.format("%03d°", netBearing),
    )
  )

  ScientificText(
    "At turning point A, Back-bearing(A→O) = ${String.format("%03d°", back1)} vs Leg 2 = ${String.format("%03d°", bear2)} ⇒ ∠OAB = $interiorAngle°.",
    style = MaterialTheme.typography.bodySmall,
  )

  LabeledLabSlider(label = "Leg 1 Bearing (O→A)", valueText = String.format("%03d°", bear1), value = bear1.toFloat(), onValueChange = { bear1 = it.roundToInt() }, valueRange = 0f..355f)
  LabeledLabSlider(label = "Leg 2 Bearing (A→B)", valueText = String.format("%03d°", bear2), value = bear2.toFloat(), onValueChange = { bear2 = it.roundToInt() }, valueRange = 0f..355f)
}
