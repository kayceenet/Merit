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
import kotlin.math.sqrt

private enum class QpLabMode(val tag: String, val label: String) {
  PARABOLA_VERTEX("qp_lab_mode_parabola", "Parabola & Vertex"),
  VIETA_TRANSFORMER("qp_lab_mode_vieta", "Vieta Root Builder"),
  REMAINDER_CUBIC("qp_lab_mode_remainder", "Remainder & Factor"),
}

private enum class VietaTransform(val tag: String, val label: String) {
  ORIGINAL("qp_lab_tr_orig", "Original (α, β)"),
  RECIPROCAL("qp_lab_tr_recip", "Reciprocal (1/α, 1/β)"),
  SHIFTED("qp_lab_tr_shift", "Shifted (α+2, β+2)"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 05:
 * 1. Parabola Roots, Axis of Symmetry & Discriminant Δ = b² − 4ac with concave/convex toggle
 * 2. Vieta Identities & Root Transformer comparing Original, Reciprocal, and Shifted equations
 * 3. Cubic Remainder & Factor Theorem Evaluator detecting P(r) = 0 exact roots live
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun QuadraticsPolynomialsLab() {
  var mode by remember { mutableStateOf(QpLabMode.PARABOLA_VERTEX) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      QpLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      QpLabMode.PARABOLA_VERTEX -> ParabolaVertexMode()
      QpLabMode.VIETA_TRANSFORMER -> VietaTransformerMode()
      QpLabMode.REMAINDER_CUBIC -> RemainderCubicMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ParabolaVertexMode() {
  var aSign by remember { mutableFloatStateOf(1f) }
  var b by remember { mutableFloatStateOf(-4f) }
  var c by remember { mutableFloatStateOf(3f) }

  val disc = b * b - 4f * aSign * c
  val vertexX = -b / (2f * aSign)
  val vertexY = aSign * vertexX * vertexX + b * vertexX + c
  val natureText =
    when {
      disc > 0.05f -> "2 Distinct Real Roots"
      abs(disc) <= 0.05f -> "1 Tangent Equal Root"
      else -> "No Real Roots (Δ < 0)"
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
        "Discriminant Δ" to String.format(Locale.US, "%.1f (%s)", disc, natureText.substringBefore(" ")),
        "Vertex (h, k)" to String.format(Locale.US, "(%.1f, %.1f)", vertexX, vertexY),
        "Sum / Prod" to String.format(Locale.US, "%.1f / %.1f", -b / aSign, c / aSign),
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = aSign > 0f,
        onClick = { aSign = 1f },
        label = { Text("a = +1 (Minimum U)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_a_pos"),
      )
      FilterChip(
        selected = aSign < 0f,
        onClick = { aSign = -1f },
        label = { Text("a = −1 (Maximum ∩)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_a_neg"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("qp_lab_parabola_canvas")
    ) {
      val midX = size.width / 2f
      val midY = size.height * 0.56f
      val pxPerX = size.width / 12f
      val pxPerY = size.height / 16f

      fun toPt(x: Float, y: Float): Offset = Offset(midX + x * pxPerX, midY - y * pxPerY)

      drawLine(outline, Offset(14f, midY), Offset(size.width - 14f, midY), strokeWidth = 2f)
      drawLine(outline, Offset(midX, 8f), Offset(midX, size.height - 8f), strokeWidth = 2f)

      // Axis of symmetry dashed line
      val symX = midX + vertexX * pxPerX
      drawLine(
        secondary.copy(alpha = 0.7f),
        start = Offset(symX, 8f),
        end = Offset(symX, size.height - 8f),
        strokeWidth = 2f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 6f)),
      )

      val path = Path()
      for (i in 0..48) {
        val x = -6f + i * 0.25f
        val y = aSign * x * x + b * x + c
        val pt = toPt(x, y.coerceIn(-7.5f, 8.5f))
        if (i == 0) path.moveTo(pt.x, pt.y) else path.lineTo(pt.x, pt.y)
      }
      drawPath(path, primary, style = Stroke(3.6f, cap = StrokeCap.Round))

      val vPt = toPt(vertexX, vertexY.coerceIn(-7.5f, 8.5f))
      drawCircle(danger, radius = 6.5f, center = vPt)

      if (disc >= 0f) {
        val sd = sqrt(disc)
        val r1 = (-b - sd) / (2f * aSign)
        val r2 = (-b + sd) / (2f * aSign)
        drawCircle(success, radius = 6f, center = toPt(r1, 0f))
        drawCircle(success, radius = 6f, center = toPt(r2, 0f))
      }

      val natureLbl = textMeasurer.measure(natureText, TextStyle(color = onSurface, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(natureLbl, topLeft = Offset(14f, 10f))
    }

    LabeledLabSlider(
      label = "Linear Coefficient b",
      valueText = String.format(Locale.US, "b = %.1f", b),
      value = b,
      onValueChange = { b = (it * 2f).roundToInt() / 2f },
      valueRange = -6f..6f,
    )
    LabeledLabSlider(
      label = "Constant Term c (y-intercept)",
      valueText = String.format(Locale.US, "c = %.1f", c),
      value = c,
      onValueChange = { c = (it * 2f).roundToInt() / 2f },
      valueRange = -5f..6f,
    )

    ScientificText(
      text =
        "Vertex Form: y = ${if (aSign > 0) "+" else "−"}(x ${if (-vertexX >= 0) "+" else "−"} ${String.format(Locale.US, "%.1f", abs(vertexX))})² ${if (vertexY >= 0) "+" else "−"} ${String.format(Locale.US, "%.1f", abs(vertexY))} | Extreme: ${if (aSign > 0) "Min" else "Max"} = ${String.format(Locale.US, "%.1f", vertexY)}.",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun VietaTransformerMode() {
  var useSecondPreset by remember { mutableStateOf(false) }
  var transform by remember { mutableStateOf(VietaTransform.RECIPROCAL) }

  // Preset 1: 2x^2 - 5x + 3 = 0 (a=2, b=-5, c=3 -> S=2.5, P=1.5)
  // Preset 2: x^2 - 3x - 1 = 0  (a=1, b=-3, c=-1 -> S=3.0, P=-1.0)
  val aCoeff = if (!useSecondPreset) 2f else 1f
  val bCoeff = if (!useSecondPreset) -5f else -3f
  val cCoeff = if (!useSecondPreset) 3f else -1f

  val sum = -bCoeff / aCoeff
  val prod = cCoeff / aCoeff
  val sumSquares = sum * sum - 2f * prod

  val newSum =
    when (transform) {
      VietaTransform.ORIGINAL -> sum
      VietaTransform.RECIPROCAL -> sum / prod
      VietaTransform.SHIFTED -> sum + 4f
    }
  val newProd =
    when (transform) {
      VietaTransform.ORIGINAL -> prod
      VietaTransform.RECIPROCAL -> 1f / prod
      VietaTransform.SHIFTED -> prod + 2f * sum + 4f
    }

  val equationString =
    when {
      !useSecondPreset && transform == VietaTransform.RECIPROCAL -> "3x² − 5x + 2 = 0"
      !useSecondPreset && transform == VietaTransform.SHIFTED -> "2x² − 13x + 21 = 0"
      useSecondPreset && transform == VietaTransform.RECIPROCAL -> "x² + 3x − 1 = 0"
      useSecondPreset && transform == VietaTransform.SHIFTED -> "x² − 7x + 9 = 0"
      !useSecondPreset -> "2x² − 5x + 3 = 0"
      else -> "x² − 3x − 1 = 0"
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "α + β / αβ" to String.format(Locale.US, "%.2f / %.2f", sum, prod),
        "α² + β²" to String.format(Locale.US, "%.2f", sumSquares),
        "Target Sum / Prod" to String.format(Locale.US, "%.2f / %.2f", newSum, newProd),
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      FilterChip(
        selected = !useSecondPreset,
        onClick = { useSecondPreset = false },
        label = { Text("2x² − 5x + 3 = 0") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_vieta_eq1"),
      )
      FilterChip(
        selected = useSecondPreset,
        onClick = { useSecondPreset = true },
        label = { Text("x² − 3x − 1 = 0") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_vieta_eq2"),
      )
      VietaTransform.entries.forEach { tr ->
        FilterChip(
          selected = transform == tr,
          onClick = { transform = tr },
          label = { Text(tr.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(tr.tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(165.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("qp_lab_vieta_canvas")
    ) {
      val midX = size.width * 0.44f
      val midY = size.height * 0.58f
      val pxPerX = size.width / 11f
      val pxPerY = size.height / 14f

      fun toPt(x: Float, y: Float): Offset = Offset(midX + x * pxPerX, midY - y * pxPerY)

      drawLine(outline, Offset(12f, midY), Offset(size.width - 12f, midY), strokeWidth = 2f)
      drawLine(outline, Offset(midX, 8f), Offset(midX, size.height - 8f), strokeWidth = 2f)

      // Original curve
      val origPath = Path()
      for (i in 0..48) {
        val x = -4f + i * 0.2f
        val y = aCoeff * x * x + bCoeff * x + cCoeff
        val pt = toPt(x, y.coerceIn(-6f, 7f))
        if (i == 0) origPath.moveTo(pt.x, pt.y) else origPath.lineTo(pt.x, pt.y)
      }
      drawPath(origPath, primary.copy(alpha = 0.45f), style = Stroke(2.5f))

      // Transformed monic curve y = x^2 - newSum*x + newProd
      val newPath = Path()
      for (i in 0..48) {
        val x = -4f + i * 0.2f
        val y = x * x - newSum * x + newProd
        val pt = toPt(x, y.coerceIn(-6f, 7f))
        if (i == 0) newPath.moveTo(pt.x, pt.y) else newPath.lineTo(pt.x, pt.y)
      }
      drawPath(newPath, secondary, style = Stroke(3.6f, cap = StrokeCap.Round))

      val eqLbl = textMeasurer.measure("Built: $equationString", TextStyle(color = secondary, fontSize = 12.sp, fontWeight = FontWeight.Bold))
      drawText(eqLbl, topLeft = Offset(14f, 10f))
    }

    ScientificText(
      text =
        "Builder: x² − (New Sum)x + (New Prod) = 0 gives $equationString (α² + β² = (α + β)² − 2αβ = ${String.format(Locale.US, "%.2f", sumSquares)}).",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RemainderCubicMode() {
  var useAltCubic by remember { mutableStateOf(false) }
  var testR by remember { mutableFloatStateOf(1f) }

  // Cubic A: x^3 - 2x^2 - 5x + 6 = (x+2)(x-1)(x-3) -> exact factors at r = -2, 1, 3
  // Cubic B: x^3 - 4x^2 + x + 6 = (x+1)(x-2)(x-3) -> exact factors at r = -1, 2, 3
  fun evalPoly(x: Float): Float =
    if (!useAltCubic) {
      x * x * x - 2f * x * x - 5f * x + 6f
    } else {
      x * x * x - 4f * x * x + x + 6f
    }

  val rem = evalPoly(testR)
  val isExactFactor = abs(rem) < 0.08f
  val divisorStr =
    if (abs(testR) < 0.05f) "x"
    else if (testR > 0f) "(x − ${String.format(Locale.US, "%.1f", testR)})"
    else "(x + ${String.format(Locale.US, "%.1f", abs(testR))})"

  val primary = MaterialTheme.colorScheme.primary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val danger = MaterialTheme.colorScheme.error
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Divisor" to divisorStr,
        "Remainder P(r)" to String.format(Locale.US, "%.2f", rem),
        "Verdict" to if (isExactFactor) "FACTOR (P = 0)!" else "Non-Zero Remainder",
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = !useAltCubic,
        onClick = { useAltCubic = false },
        label = { Text("x³ − 2x² − 5x + 6") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_poly_1"),
      )
      FilterChip(
        selected = useAltCubic,
        onClick = { useAltCubic = true },
        label = { Text("x³ − 4x² + x + 6") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("qp_lab_poly_2"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(170.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("qp_lab_remainder_canvas")
    ) {
      val midX = size.width * 0.45f
      val midY = size.height * 0.52f
      val pxPerX = size.width / 8f
      val pxPerY = size.height / 24f

      fun toPt(x: Float, y: Float): Offset = Offset(midX + x * pxPerX, midY - y * pxPerY)

      drawLine(outline, Offset(12f, midY), Offset(size.width - 12f, midY), strokeWidth = 2f)
      drawLine(outline, Offset(midX, 8f), Offset(midX, size.height - 8f), strokeWidth = 2f)

      val path = Path()
      for (i in 0..56) {
        val x = -3f + i * 0.125f
        val y = evalPoly(x)
        val pt = toPt(x, y.coerceIn(-11f, 11f))
        if (i == 0) path.moveTo(pt.x, pt.y) else path.lineTo(pt.x, pt.y)
      }
      drawPath(path, primary, style = Stroke(3.4f, cap = StrokeCap.Round))

      val activePt = toPt(testR, rem.coerceIn(-11f, 11f))
      val badgeColor = if (isExactFactor) success else danger
      drawLine(badgeColor, toPt(testR, 0f), activePt, strokeWidth = 3f, cap = StrokeCap.Round)
      drawCircle(badgeColor, radius = 6.5f, center = activePt)

      val lbl =
        textMeasurer.measure(
          if (isExactFactor) "P(${String.format(Locale.US, "%.1f", testR)}) = 0 -> EXACT FACTOR!" else "P(${String.format(Locale.US, "%.1f", testR)}) = ${String.format(Locale.US, "%.1f", rem)}",
          TextStyle(color = badgeColor, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(lbl, topLeft = Offset(14f, 10f))
    }

    LabeledLabSlider(
      label = "Slide Test Root r for Divisor $divisorStr",
      valueText = String.format(Locale.US, "r = %.1f (Remainder = %.2f)", testR, rem),
      value = testR,
      onValueChange = { testR = (it * 2f).roundToInt() / 2f },
      valueRange = -2.5f..3.5f,
    )
  }
}
