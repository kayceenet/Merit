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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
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
import com.example.ui.theme.semanticColors
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class CtlLabMode(val tag: String, val label: String) {
  CENTER_CYCLIC("ctl_lab_mode_center", "Centre 2θ & Cyclic"),
  TANGENT_POWER("ctl_lab_mode_tangent", "Alt Seg & Chords"),
  LOCI("ctl_lab_mode_loci", "4 Standard Loci"),
}

private enum class LocusPreset(val tag: String, val label: String) {
  CIRCLE("ctl_lab_locus_circle", "1 Pt: Circle"),
  PERP_BISECTOR("ctl_lab_locus_perp", "2 Pts: ⊥ Bisector"),
  ANGLE_BISECTOR("ctl_lab_locus_angle", "2 Lines: ∠ Bisector"),
  PARALLEL_RAILS("ctl_lab_locus_rails", "Track: ∥ Rails"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 09:
 * 1. Central Angle = 2x Circumference, Semicircle 90° Lock & Cyclic Quadrilateral Opposite = 180°
 * 2. Tangent–Chord Alternate Segment Equalities + Internal Crossing Chords Power AX·XB = CX·XD
 * 3. Geometric Loci Visualizer (Circle, Perpendicular Bisector, Angle Bisector, Parallel Rails)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CircleTheoremsLociLab() {
  var mode by remember { mutableStateOf(CtlLabMode.CENTER_CYCLIC) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      CtlLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      CtlLabMode.CENTER_CYCLIC -> CenterAndCyclicMode()
      CtlLabMode.TANGENT_POWER -> TangentAndChordPowerMode()
      CtlLabMode.LOCI -> GeometricLociMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CenterAndCyclicMode() {
  var circAngleDeg by remember { mutableIntStateOf(48) }
  var showCyclicOpposite by remember { mutableStateOf(true) }
  var semiLock by remember { mutableStateOf(false) }

  val effectiveCirc = if (semiLock) 90 else circAngleDeg
  val centerAngle = effectiveCirc * 2
  val cyclicOpp = 180 - effectiveCirc

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Rim ∠ACB" to "${effectiveCirc}°",
        "Centre ∠AOB = 2θ" to "${centerAngle}°",
        "Cyclic Opp ∠ADB" to "${cyclicOpp}°",
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = !semiLock,
        onClick = { semiLock = false },
        label = { Text("Minor Arc Chord") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ctl_lab_preset_chord"),
      )
      FilterChip(
        selected = semiLock,
        onClick = { semiLock = true },
        label = { Text("Diameter (Semicircle 90°)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ctl_lab_lock_semi"),
      )
      FilterChip(
        selected = showCyclicOpposite,
        onClick = { showCyclicOpposite = !showCyclicOpposite },
        label = { Text(if (showCyclicOpposite) "Hide Cyclic Opp D" else "Show Cyclic Opp D") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ctl_lab_toggle_cyclic"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(174.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("ctl_lab_center_canvas")
          .pointerInput(semiLock) {
            detectTapGestures { pos ->
              if (!semiLock) {
                val frac = ((pos.x - size.width * 0.25f) / (size.width * 0.5f).coerceAtLeast(1f)).coerceIn(0f, 1f)
                circAngleDeg = (25 + (frac * 55f).roundToInt()).coerceIn(25, 80)
              }
            }
          }
          .pointerInput(semiLock) {
            detectDragGestures { change, _ ->
              change.consume()
              if (!semiLock) {
                val frac = ((change.position.x - size.width * 0.25f) / (size.width * 0.5f).coerceAtLeast(1f)).coerceIn(0f, 1f)
                circAngleDeg = (25 + (frac * 55f).roundToInt()).coerceIn(25, 80)
              }
            }
          }
    ) {
      val cx = size.width * 0.36f
      val cy = size.height * 0.52f
      val r = size.height * 0.41f
      val center = Offset(cx, cy)

      drawCircle(outline, radius = r, center = center, style = Stroke(3.2f))

      val halfCentralRad = (centerAngle / 2.0) * PI / 180.0
      val leftPt =
        if (semiLock) Offset(cx - r, cy)
        else Offset(cx - (r * sin(halfCentralRad)).toFloat(), cy + (r * cos(halfCentralRad)).toFloat())
      val rightPt =
        if (semiLock) Offset(cx + r, cy)
        else Offset(cx + (r * sin(halfCentralRad)).toFloat(), cy + (r * cos(halfCentralRad)).toFloat())
      val topPt = Offset(cx + ((effectiveCirc - 50) * 1.1f).coerceIn(-r * 0.5f, r * 0.5f), cy - r * 0.90f)
      val oppPt = Offset(cx, cy + r)

      // Radii from center O
      drawLine(tertiary, center, leftPt, strokeWidth = 3.2f)
      drawLine(tertiary, center, rightPt, strokeWidth = 3.2f)
      drawCircle(tertiary, 5f, center)

      // Circumference lines to C
      drawLine(primary, leftPt, topPt, strokeWidth = 3.2f)
      drawLine(primary, rightPt, topPt, strokeWidth = 3.2f)
      drawCircle(primary, 6f, topPt)

      if (showCyclicOpposite && !semiLock) {
        val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
        drawLine(secondary, leftPt, oppPt, strokeWidth = 2.6f, pathEffect = dashed)
        drawLine(secondary, rightPt, oppPt, strokeWidth = 2.6f, pathEffect = dashed)
        drawCircle(secondary, 5.5f, oppPt)
      }

      val bold = TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val sub = TextStyle(color = tertiary, fontSize = 10.sp, fontWeight = FontWeight.Bold)
      drawText(textMeasurer, "C (${effectiveCirc}°)", Offset(topPt.x - 16f, topPt.y - 16f), bold)
      drawText(textMeasurer, "O (${centerAngle}°)", Offset(center.x + 8f, center.y - 6f), sub)
      if (showCyclicOpposite && !semiLock) {
        drawText(textMeasurer, "D (${cyclicOpp}°)", Offset(oppPt.x + 8f, oppPt.y - 12f), sub.copy(color = secondary))
      }

      val rx = size.width * 0.65f
      drawText(textMeasurer, "Major ∠C = ½(Centre)", Offset(rx, size.height * 0.20f), bold)
      drawText(
        textMeasurer,
        "Sum ∠C + ∠D = ${effectiveCirc + cyclicOpp}°",
        Offset(rx, size.height * 0.44f),
        sub.copy(color = secondary),
      )
      drawText(
        textMeasurer,
        if (semiLock) "Diameter ⇒ ∠C = 90°" else "Minor arc pairs REFLEX",
        Offset(rx, size.height * 0.68f),
        sub,
      )
    }

    if (!semiLock) {
      LabeledLabSlider(
        label = "Circumference Angle θ (Major Arc C)",
        valueText = "${circAngleDeg}° (Centre = ${centerAngle}°)",
        value = circAngleDeg.toFloat(),
        onValueChange = { circAngleDeg = it.roundToInt().coerceIn(25, 80) },
        valueRange = 25f..80f,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TangentAndChordPowerMode() {
  var showChordPower by remember { mutableStateOf(false) }
  var altSegDeg by remember { mutableIntStateOf(64) }
  var axLen by remember { mutableIntStateOf(6) }

  val targetProduct = 24
  val xbLen = targetProduct / axLen.toFloat()

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      if (!showChordPower) {
        listOf(
          "Tan-Chord ∠QPY" to "${altSegDeg}°",
          "Alt Seg ∠PRQ" to "${altSegDeg}°",
          "Equal Pair?" to "IDENTICAL",
        )
      } else {
        listOf(
          "AX / XB" to "${axLen} / ${String.format(java.util.Locale.US, "%.1f", xbLen)}",
          "CX × XD" to "4 × 6 = 24",
          "AX × XB" to "${axLen} × ${String.format(java.util.Locale.US, "%.1f", xbLen)} = 24",
        )
      }
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = !showChordPower,
        onClick = { showChordPower = false },
        label = { Text("Alternate Segment Theorem") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ctl_lab_sub_altseg"),
      )
      FilterChip(
        selected = showChordPower,
        onClick = { showChordPower = true },
        label = { Text("Crossing Chords AX·XB = CX·XD") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ctl_lab_sub_power"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(172.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("ctl_lab_tangent_canvas")
    ) {
      val w = size.width
      val h = size.height
      val cx = w * 0.34f
      val cy = h * 0.46f
      val r = h * 0.38f
      val bold = TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val sub = TextStyle(color = secondary, fontSize = 10.sp, fontWeight = FontWeight.Bold)

      drawCircle(outline, radius = r, center = Offset(cx, cy), style = Stroke(3.0f))

      if (!showChordPower) {
        val pP = Offset(cx, cy + r)
        drawLine(secondary, Offset(w * 0.08f, pP.y), Offset(w * 0.60f, pP.y), strokeWidth = 3.2f)
        val qAngle = -(90.0 - altSegDeg) * 2.0 + 90.0
        val pQ = Offset(cx + (r * cos(Math.toRadians(qAngle - 90.0))).toFloat(), cy + (r * sin(Math.toRadians(qAngle - 90.0))).toFloat())
        val pR = Offset(cx - r * 0.72f, cy - r * 0.68f)

        drawLine(primary, pP, pQ, strokeWidth = 3.0f)
        drawLine(primary, pQ, pR, strokeWidth = 2.6f)
        drawLine(primary, pR, pP, strokeWidth = 2.6f)
        listOf(pP, pQ, pR).forEach { drawCircle(primary, 4.5f, it) }

        drawText(textMeasurer, "P", Offset(pP.x - 4f, pP.y + 3f), bold)
        drawText(textMeasurer, "${altSegDeg}°", Offset(pP.x + 20f, pP.y - 16f), sub)
        drawText(textMeasurer, "R (${altSegDeg}°)", Offset(pR.x - 16f, pR.y - 14f), sub)
        drawText(textMeasurer, "Q", Offset(pQ.x + 6f, pQ.y - 6f), bold)

        val rx = w * 0.64f
        drawText(textMeasurer, "Tangent–Chord = ${altSegDeg}°", Offset(rx, h * 0.22f), sub)
        drawText(textMeasurer, "Opposite Rim ∠R = ${altSegDeg}°", Offset(rx, h * 0.44f), bold)
        drawText(textMeasurer, "Straight Tan Sum = 180°", Offset(rx, h * 0.68f), sub.copy(color = tertiary))
      } else {
        // Crossing chords inside circle
        val pA = Offset(cx - r * 0.85f, cy + r * 0.30f)
        val pB = Offset(cx + r * 0.88f, cy - r * 0.34f)
        val frac = ((axLen - 2f) / 10f).coerceIn(0.15f, 0.85f)
        val pX = Offset(pA.x + (pB.x - pA.x) * frac, pA.y + (pB.y - pA.y) * frac)
        val pC = Offset(pX.x - r * 0.32f, cy - r * 0.80f)
        val pD = Offset(pX.x + r * 0.36f, cy + r * 0.84f)

        drawLine(primary, pA, pB, strokeWidth = 3.2f)
        drawLine(secondary, pC, pD, strokeWidth = 3.2f)
        drawCircle(tertiary, 5.5f, pX)

        drawText(textMeasurer, "A", Offset(pA.x - 14f, pA.y), bold)
        drawText(textMeasurer, "B", Offset(pB.x + 6f, pB.y - 8f), bold)
        drawText(textMeasurer, "X", Offset(pX.x + 6f, pX.y + 4f), sub.copy(color = tertiary))
        drawText(textMeasurer, "C", Offset(pC.x - 12f, pC.y - 12f), sub)
        drawText(textMeasurer, "D", Offset(pD.x + 4f, pD.y - 4f), sub)

        val rx = w * 0.64f
        drawText(textMeasurer, "Inside Crossing Power:", Offset(rx, h * 0.20f), bold)
        drawText(textMeasurer, "AX·XB = ${axLen} × ${String.format(java.util.Locale.US, "%.1f", xbLen)}", Offset(rx, h * 0.42f), bold)
        drawText(textMeasurer, "CX·XD = 4 × 6 = 24.0", Offset(rx, h * 0.64f), sub)
      }
    }

    if (!showChordPower) {
      LabeledLabSlider(
        label = "Tangent–Chord Angle ∠QPY",
        valueText = "${altSegDeg}° (Opposite Segment ∠R = ${altSegDeg}°)",
        value = altSegDeg.toFloat(),
        onValueChange = { altSegDeg = it.roundToInt().coerceIn(32, 78) },
        valueRange = 32f..78f,
      )
    } else {
      LabeledLabSlider(
        label = "Segment Length AX (Constant Product = 24)",
        valueText = "AX = ${axLen} ⇒ XB = ${String.format(java.util.Locale.US, "%.1f", xbLen)}",
        value = axLen.toFloat(),
        onValueChange = { axLen = it.roundToInt().coerceIn(2, 12) },
        valueRange = 2f..12f,
      )
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GeometricLociMode() {
  var locus by remember { mutableStateOf(LocusPreset.CIRCLE) }
  var distD by remember { mutableIntStateOf(4) }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  val ruleEquation =
    when (locus) {
      LocusPreset.CIRCLE -> "|PA| = ${distD} cm → Circle (A, ${distD} cm)"
      LocusPreset.PERP_BISECTOR -> "|PA| = |PB| → ⊥ Bisector of AB"
      LocusPreset.ANGLE_BISECTOR -> "Equidistant from AB & AC → ∠ Bisector"
      LocusPreset.PARALLEL_RAILS -> "Distance ${distD} cm from track → Two ∥ Rails"
    }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Condition" to locus.label,
        "Parameter d/r" to "${distD} cm",
        "Resulting Path" to ruleEquation,
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      LocusPreset.entries.forEach { entry ->
        FilterChip(
          selected = locus == entry,
          onClick = { locus = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(172.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("ctl_lab_loci_canvas")
    ) {
      val w = size.width
      val h = size.height
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
      val bold = TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val sub = TextStyle(color = secondary, fontSize = 10.sp, fontWeight = FontWeight.Medium)

      when (locus) {
        LocusPreset.CIRCLE -> {
          val c = Offset(w * 0.34f, h * 0.50f)
          val pxR = (h * 0.14f + distD * h * 0.045f).coerceAtMost(h * 0.42f)
          drawCircle(primary, radius = pxR, center = c, style = Stroke(3.2f))
          drawCircle(secondary, 5.5f, c)
          drawLine(secondary, c, Offset(c.x + pxR, c.y), strokeWidth = 2.2f, pathEffect = dashed)
          drawText(textMeasurer, "A", Offset(c.x - 14f, c.y - 6f), sub)
          drawText(textMeasurer, "r = ${distD} cm", Offset(c.x + pxR * 0.35f, c.y - 16f), bold)
        }
        LocusPreset.PERP_BISECTOR -> {
          val pA = Offset(w * 0.18f, h * 0.52f)
          val pB = Offset(w * 0.52f, h * 0.52f)
          val mid = Offset((pA.x + pB.x) / 2f, pA.y)
          drawLine(outline, pA, pB, strokeWidth = 3.0f)
          drawLine(primary, Offset(mid.x, h * 0.12f), Offset(mid.x, h * 0.90f), strokeWidth = 3.4f)
          drawCircle(secondary, 5.5f, pA)
          drawCircle(secondary, 5.5f, pB)
          drawText(textMeasurer, "A", Offset(pA.x - 14f, pA.y + 4f), sub)
          drawText(textMeasurer, "B", Offset(pB.x + 6f, pB.y + 4f), sub)
          drawText(textMeasurer, "|PA| = |PB|", Offset(mid.x + 8f, h * 0.18f), bold)
        }
        LocusPreset.ANGLE_BISECTOR -> {
          val o = Offset(w * 0.16f, h * 0.78f)
          val top = Offset(w * 0.48f, h * 0.16f)
          val bot = Offset(w * 0.56f, h * 0.78f)
          val mid = Offset(w * 0.54f, h * 0.42f)
          drawLine(outline, o, top, strokeWidth = 3.0f)
          drawLine(outline, o, bot, strokeWidth = 3.0f)
          drawLine(success, o, mid, strokeWidth = 3.4f, pathEffect = dashed)
          drawText(textMeasurer, "A", Offset(o.x - 12f, o.y + 4f), sub)
          drawText(textMeasurer, "B", Offset(top.x + 4f, top.y), sub)
          drawText(textMeasurer, "C", Offset(bot.x + 4f, bot.y), sub)
          drawText(textMeasurer, "Bisector", Offset(mid.x - 10f, mid.y - 16f), bold.copy(color = success))
        }
        LocusPreset.PARALLEL_RAILS -> {
          val y0 = h * 0.50f
          val off = (h * 0.08f + distD * h * 0.032f).coerceAtMost(h * 0.34f)
          val lx = w * 0.14f
          val rx = w * 0.54f
          drawLine(outline, Offset(lx, y0), Offset(rx, y0), strokeWidth = 3.2f)
          drawLine(primary, Offset(lx, y0 - off), Offset(rx, y0 - off), strokeWidth = 2.8f, pathEffect = dashed)
          drawLine(primary, Offset(lx, y0 + off), Offset(rx, y0 + off), strokeWidth = 2.8f, pathEffect = dashed)
          drawText(textMeasurer, "+${distD} cm", Offset(lx + 6f, y0 - off - 16f), bold)
          drawText(textMeasurer, "−${distD} cm", Offset(lx + 6f, y0 + off + 4f), bold)
        }
      }

      val infoX = w * 0.62f
      drawText(textMeasurer, "Locus Rule:", Offset(infoX, h * 0.22f), bold)
      drawText(textMeasurer, locus.label, Offset(infoX, h * 0.44f), sub.copy(color = tertiary))
      drawText(textMeasurer, "Param = ${distD} cm", Offset(infoX, h * 0.66f), sub)
    }

    ScientificText(ruleEquation, style = MaterialTheme.typography.labelLarge)

    LabeledLabSlider(
      label = "Locus Distance / Radius Parameter d",
      valueText = "${distD} cm",
      value = distD.toFloat(),
      onValueChange = { distD = it.roundToInt().coerceIn(2, 7) },
      valueRange = 2f..7f,
    )
  }
}
