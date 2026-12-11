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
import androidx.compose.ui.geometry.Offset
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
import kotlin.math.abs
import kotlin.math.roundToInt

private enum class ViLabMode(val tag: String, val label: String) {
  VARIATION_CURVES("vi_lab_mode_variation", "Variation Curves"),
  INEQUALITY_SIGN_CHART("vi_lab_mode_inequality", "Inequality & Modulus"),
  LINEAR_PROGRAMMING("vi_lab_mode_lp", "LP Polygon & Profit"),
}

private enum class VariationKind(val tag: String, val label: String) {
  DIRECT("vi_lab_var_direct", "Direct (y = kx)"),
  INVERSE("vi_lab_var_inverse", "Inverse (y = k/x)"),
  PARTIAL("vi_lab_var_partial", "Partial (y = 4 + kx)"),
}

private enum class InequalityKind(val tag: String, val label: String) {
  BETWEEN("vi_lab_ineq_between", "(x−r₁)(x−r₂) < 0"),
  OUTSIDE("vi_lab_ineq_outside", "(x−r₁)(x−r₂) > 0"),
  MODULUS("vi_lab_ineq_modulus", "|x − 1| ≤ 3"),
}

private enum class LpCorner(val tag: String, val label: String, val x: Int, val y: Int) {
  A("vi_lab_lp_vA", "A(0, 6)", 0, 6),
  B("vi_lab_lp_vB", "B(4, 4)", 4, 4),
  C("vi_lab_lp_vC", "C(8, 0)", 8, 0),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 04:
 * 1. Direct (y = kx), Inverse (y = k/x), and Two-Constant Partial (y = a + bx) curves & constant tests
 * 2. Quadratic & Modulus Inequality Number-Line Sign Chart with interactive probe x
 * 3. Linear Programming Feasible Polygon corner evaluator comparing P₁ and P₂ objectives
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun VariationInequalityLab() {
  var mode by remember { mutableStateOf(ViLabMode.VARIATION_CURVES) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      ViLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      ViLabMode.VARIATION_CURVES -> VariationCurveMode()
      ViLabMode.INEQUALITY_SIGN_CHART -> InequalityNumberLineMode()
      ViLabMode.LINEAR_PROGRAMMING -> LinearProgrammingPolygonMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VariationCurveMode() {
  var kind by remember { mutableStateOf(VariationKind.DIRECT) }
  var k by remember { mutableFloatStateOf(4f) }
  var xVal by remember { mutableFloatStateOf(3f) }

  val yVal =
    when (kind) {
      VariationKind.DIRECT -> k * xVal
      VariationKind.INVERSE -> k / xVal
      VariationKind.PARTIAL -> 4f + k * xVal
    }

  val ratioOrProd =
    when (kind) {
      VariationKind.DIRECT -> String.format(Locale.US, "y/x = %.2f", yVal / xVal)
      VariationKind.INVERSE -> String.format(Locale.US, "x·y = %.2f", xVal * yVal)
      VariationKind.PARTIAL -> String.format(Locale.US, "y/x = %.2f (varies!)", yVal / xVal)
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Constant k" to String.format(Locale.US, "%.1f", k),
        "Point (x, y)" to String.format(Locale.US, "(%.1f, %.2f)", xVal, yVal),
        "Invariant Test" to ratioOrProd,
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      VariationKind.entries.forEach { v ->
        FilterChip(
          selected = kind == v,
          onClick = {
            kind = v
            k = if (v == VariationKind.INVERSE) 12f else 3f
          },
          label = { Text(v.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(v.tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("vi_lab_variation_canvas")
    ) {
      val padL = 34f
      val padB = 26f
      val padT = 18f
      val padR = 20f
      val plotW = size.width - padL - padR
      val plotH = size.height - padT - padB
      val xMax = 8f
      val yMax = 30f

      fun toPt(x: Float, y: Float): Offset =
        Offset(padL + (x / xMax) * plotW, padT + plotH - (y.coerceIn(0f, yMax) / yMax) * plotH)

      drawLine(outline, Offset(padL, padT), Offset(padL, padT + plotH), strokeWidth = 2.5f)
      drawLine(outline, Offset(padL, padT + plotH), Offset(padL + plotW, padT + plotH), strokeWidth = 2.5f)

      val curveColor =
        when (kind) {
          VariationKind.DIRECT -> primary
          VariationKind.INVERSE -> secondary
          VariationKind.PARTIAL -> tertiary
        }

      val path = Path()
      val steps = 48
      for (i in 0..steps) {
        val x = 0.45f + (xMax - 0.45f) * (i.toFloat() / steps)
        val y =
          when (kind) {
            VariationKind.DIRECT -> k * x
            VariationKind.INVERSE -> k / x
            VariationKind.PARTIAL -> 4f + k * x
          }
        val pt = toPt(x, y)
        if (i == 0) path.moveTo(pt.x, pt.y) else path.lineTo(pt.x, pt.y)
      }
      drawPath(path, curveColor, style = Stroke(3.6f, cap = StrokeCap.Round))

      if (kind == VariationKind.PARTIAL) {
        val interceptPt = toPt(0f, 4f)
        drawCircle(tertiary, radius = 5.5f, center = interceptPt)
        val intLabel = textMeasurer.measure("Base a = 4", TextStyle(color = tertiary, fontSize = 10.sp, fontWeight = FontWeight.Bold))
        drawText(intLabel, topLeft = Offset(interceptPt.x + 6f, interceptPt.y - 14f))
      }

      val activePt = toPt(xVal, yVal)
      drawLine(
        outline.copy(alpha = 0.55f),
        start = Offset(activePt.x, padT + plotH),
        end = activePt,
        strokeWidth = 2f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)),
      )
      drawCircle(curveColor, radius = 6.5f, center = activePt)

      val ptLabel =
        textMeasurer.measure(
          String.format(Locale.US, "(%.1f, %.1f)", xVal, yVal),
          TextStyle(color = onSurface, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(
        ptLabel,
        topLeft = Offset((activePt.x + 8f).coerceAtMost(size.width - ptLabel.size.width - 8f), (activePt.y - 18f).coerceAtLeast(4f)),
      )
    }

    LabeledLabSlider(
      label = "Variation Constant k",
      valueText = String.format(Locale.US, "%.1f", k),
      value = k,
      onValueChange = { k = (it * 2f).roundToInt() / 2f },
      valueRange = 1f..20f,
    )
    LabeledLabSlider(
      label = "Independent Input x",
      valueText = String.format(Locale.US, "%.1f", xVal),
      value = xVal,
      onValueChange = { xVal = (it * 2f).roundToInt() / 2f },
      valueRange = 1f..7.5f,
    )

    ScientificText(
      text =
        when (kind) {
          VariationKind.DIRECT ->
            "Direct y = kx passes through origin (0, 0) with fixed quotient y/x = k = ${String.format(Locale.US, "%.1f", k)}."
          VariationKind.INVERSE ->
            "Inverse y = k/x forms a hyperbola keeping product x·y = ${String.format(Locale.US, "%.1f", k)} constant while never crossing axes."
          VariationKind.PARTIAL ->
            "Partial y = 4 + kx has fixed vertical base a = 4, so ratio y/x changes with x — never apply single-constant ratios here!"
        },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InequalityNumberLineMode() {
  var kind by remember { mutableStateOf(InequalityKind.BETWEEN) }
  var probeX by remember { mutableFloatStateOf(0f) }

  // Roots (-2, +3) for quadratic; (-2, +4) for |x - 1| <= 3
  val leftBound = -2f
  val rightBound = if (kind == InequalityKind.MODULUS) 4f else 3f
  val probeSatisfies =
    when (kind) {
      InequalityKind.BETWEEN -> probeX > leftBound && probeX < rightBound
      InequalityKind.OUTSIDE -> probeX < leftBound || probeX > rightBound
      InequalityKind.MODULUS -> abs(probeX - 1f) <= 3f
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val success = MaterialTheme.semanticColors.success
  val danger = MaterialTheme.colorScheme.error
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Solution Set" to
          when (kind) {
            InequalityKind.BETWEEN -> "−2 < x < 3"
            InequalityKind.OUTSIDE -> "x < −2 or x > 3"
            InequalityKind.MODULUS -> "−2 ≤ x ≤ 4"
          },
        "Test Probe x" to String.format(Locale.US, "%.1f", probeX),
        "Status" to if (probeSatisfies) "TRUE (Valid)" else "FALSE (Outside)",
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      InequalityKind.entries.forEach { ik ->
        FilterChip(
          selected = kind == ik,
          onClick = { kind = ik },
          label = { Text(ik.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(ik.tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(150.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("vi_lab_inequality_canvas")
    ) {
      val minN = -5f
      val maxN = 6f
      val padX = 28f
      val lineY = size.height * 0.56f
      val span = size.width - padX * 2f

      fun xPos(v: Float): Float = padX + ((v - minN) / (maxN - minN)) * span

      drawLine(outline, Offset(padX, lineY), Offset(size.width - padX, lineY), strokeWidth = 2.5f)
      for (tick in -5..6) {
        val tx = xPos(tick.toFloat())
        drawLine(outline.copy(alpha = 0.6f), Offset(tx, lineY - 7f), Offset(tx, lineY + 7f), strokeWidth = 2f)
        val lbl = textMeasurer.measure("$tick", TextStyle(color = onSurface, fontSize = 10.sp))
        drawText(lbl, topLeft = Offset(tx - lbl.size.width / 2f, lineY + 12f))
      }

      val xL = xPos(leftBound)
      val xR = xPos(rightBound)
      val intervalColor = if (kind == InequalityKind.OUTSIDE) secondary else primary

      when (kind) {
        InequalityKind.BETWEEN -> {
          drawLine(intervalColor, Offset(xL, lineY), Offset(xR, lineY), strokeWidth = 8f)
          drawCircle(surfaceVariant, radius = 7f, center = Offset(xL, lineY))
          drawCircle(intervalColor, radius = 7f, center = Offset(xL, lineY), style = Stroke(3f))
          drawCircle(surfaceVariant, radius = 7f, center = Offset(xR, lineY))
          drawCircle(intervalColor, radius = 7f, center = Offset(xR, lineY), style = Stroke(3f))
        }
        InequalityKind.MODULUS -> {
          drawLine(intervalColor, Offset(xL, lineY), Offset(xR, lineY), strokeWidth = 8f)
          drawCircle(intervalColor, radius = 7.5f, center = Offset(xL, lineY))
          drawCircle(intervalColor, radius = 7.5f, center = Offset(xR, lineY))
        }
        InequalityKind.OUTSIDE -> {
          drawLine(intervalColor, Offset(padX, lineY), Offset(xL, lineY), strokeWidth = 8f)
          drawLine(intervalColor, Offset(xR, lineY), Offset(size.width - padX, lineY), strokeWidth = 8f)
          drawCircle(surfaceVariant, radius = 7f, center = Offset(xL, lineY))
          drawCircle(intervalColor, radius = 7f, center = Offset(xL, lineY), style = Stroke(3f))
          drawCircle(surfaceVariant, radius = 7f, center = Offset(xR, lineY))
          drawCircle(intervalColor, radius = 7f, center = Offset(xR, lineY), style = Stroke(3f))
        }
      }

      val pX = xPos(probeX)
      val pColor = if (probeSatisfies) success else danger
      drawLine(pColor, Offset(pX, lineY - 34f), Offset(pX, lineY), strokeWidth = 3f, cap = StrokeCap.Round)
      drawCircle(pColor, radius = 6.5f, center = Offset(pX, lineY - 34f))
      val probeLbl =
        textMeasurer.measure(
          String.format(Locale.US, "x=%.1f", probeX),
          TextStyle(color = pColor, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(probeLbl, topLeft = Offset((pX - probeLbl.size.width / 2f).coerceIn(6f, size.width - probeLbl.size.width - 6f), 10f))
    }

    LabeledLabSlider(
      label = "Slide Test Point x along Sign Chart",
      valueText = String.format(Locale.US, "x = %.1f (%s)", probeX, if (probeSatisfies) "True" else "False"),
      value = probeX,
      onValueChange = { probeX = (it * 2f).roundToInt() / 2f },
      valueRange = -4.5f..5.5f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LinearProgrammingPolygonMode() {
  var selectedCorner by remember { mutableStateOf(LpCorner.B) }
  var useProfit1 by remember { mutableStateOf(true) }

  // P1 = 300x + 500y (max 3200 at B); P2 = 600x + 200y (max 4800 at C)
  val profitValue =
    if (useProfit1) {
      300 * selectedCorner.x + 500 * selectedCorner.y
    } else {
      600 * selectedCorner.x + 200 * selectedCorner.y
    }

  val optimalCorner = if (useProfit1) LpCorner.B else LpCorner.C

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val success = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Tested Corner" to selectedCorner.label,
        "Profit P" to "₦$profitValue",
        "Global Max" to optimalCorner.label,
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      LpCorner.entries.forEach { corner ->
        FilterChip(
          selected = selectedCorner == corner,
          onClick = { selectedCorner = corner },
          label = { Text(corner.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(corner.tag),
        )
      }
      FilterChip(
        selected = !useProfit1,
        onClick = { useProfit1 = !useProfit1 },
        label = { Text(if (useProfit1) "Objective: 300x+500y" else "Objective: 600x+200y") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("vi_lab_lp_obj"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(190.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("vi_lab_lp_canvas")
    ) {
      val ox = 36f
      val oy = size.height - 26f
      val plotW = size.width - ox - 20f
      val plotH = size.height - 42f

      fun toPt(x: Float, y: Float): Offset = Offset(ox + (x / 12f) * plotW, oy - (y / 8.5f) * plotH)

      drawLine(outline, toPt(0f, 0f), toPt(12f, 0f), strokeWidth = 2.2f)
      drawLine(outline, toPt(0f, 0f), toPt(0f, 8.5f), strokeWidth = 2.2f)

      val poly =
        Path().apply {
          moveTo(toPt(0f, 0f).x, toPt(0f, 0f).y)
          lineTo(toPt(0f, 6f).x, toPt(0f, 6f).y)
          lineTo(toPt(4f, 4f).x, toPt(4f, 4f).y)
          lineTo(toPt(8f, 0f).x, toPt(8f, 0f).y)
          close()
        }
      drawPath(poly, primary.copy(alpha = 0.20f))
      drawPath(poly, primary, style = Stroke(2.5f))

      drawLine(secondary, toPt(0f, 8f), toPt(8f, 0f), strokeWidth = 2f)
      drawLine(tertiary, toPt(0f, 6f), toPt(12f, 0f), strokeWidth = 2f)

      // Highlight selected corner and iso-profit line through it
      val cPt = toPt(selectedCorner.x.toFloat(), selectedCorner.y.toFloat())
      val cxCoeff = if (useProfit1) 300f else 600f
      val cyCoeff = if (useProfit1) 500f else 200f
      val targetP = profitValue.toFloat()
      if (targetP > 0f) {
        val xInt = targetP / cxCoeff
        val yInt = targetP / cyCoeff
        drawLine(
          success,
          toPt(0f, yInt.coerceAtMost(8.5f)),
          toPt(xInt.coerceAtMost(12f), 0f),
          strokeWidth = 2.5f,
          pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
        )
      }

      LpCorner.entries.forEach { corner ->
        val pt = toPt(corner.x.toFloat(), corner.y.toFloat())
        val isSel = corner == selectedCorner
        drawCircle(if (isSel) success else primary, radius = if (isSel) 8f else 5f, center = pt)
        val lbl = textMeasurer.measure(corner.label, TextStyle(color = onSurface, fontSize = 10.sp, fontWeight = FontWeight.Bold))
        drawText(lbl, topLeft = Offset(pt.x + 6f, pt.y - 14f))
      }

      val statusTxt =
        textMeasurer.measure(
          "Selected ${selectedCorner.label} = ₦$profitValue",
          TextStyle(color = success, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(statusTxt, topLeft = Offset(size.width - statusTxt.size.width - 14f, 10f))
    }

    ScientificText(
      text =
        "Constraints: x + y ≤ 8, x + 2y ≤ 12, x, y ≥ 0. Shifting objective switches winner: P₁ = 300x + 500y maximizes at B(4, 4) = ₦3,200, while P₂ = 600x + 200y maximizes at C(8, 0) = ₦4,800!",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
