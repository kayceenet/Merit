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
import kotlin.math.abs
import kotlin.math.max
import kotlin.math.pow
import kotlin.math.roundToInt

private enum class SbLabMode(val tag: String, val label: String) {
  AP_GP_PROGRESS("sb_lab_mode_apgp", "AP / GP & S∞"),
  BOUNCE_CONVERGENCE("sb_lab_mode_bounce", "Bouncing Ball S∞"),
  BINARY_CAYLEY("sb_lab_mode_binary", "Binary * & Cayley"),
}

private enum class BinaryPreset(val tag: String, val label: String) {
  MOD4_ADD("sb_lab_op_addmod4", "(a + b) mod 4"),
  CUSTOM_SHIFT("sb_lab_op_custom", "a + b + 3 (e = −3)"),
  NON_COMM("sb_lab_op_noncomm", "(a − b) mod 4"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 06:
 * 1. AP (+d) vs GP (×r) bar plot with cumulative partial sums and S∞ limit line when |r| < 1
 * 2. Bouncing Ball physical decay simulator contrasting single Drop 1 vs 2x Rebounds
 * 3. Binary Operation (*) & 4x4 Cayley table visual inspector checking closure, symmetry, and identity e
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SequencesBinaryLab() {
  var mode by remember { mutableStateOf(SbLabMode.AP_GP_PROGRESS) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      SbLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      SbLabMode.AP_GP_PROGRESS -> ApGpProgressionMode()
      SbLabMode.BOUNCE_CONVERGENCE -> BouncingBallInfiniteMode()
      SbLabMode.BINARY_CAYLEY -> BinaryCayleyMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ApGpProgressionMode() {
  var isGp by remember { mutableStateOf(true) }
  var step by remember { mutableFloatStateOf(0.5f) }
  var n by remember { mutableIntStateOf(6) }
  val a = if (isGp) 12f else 3f

  val terms =
    List(n) { idx ->
      if (!isGp) a + idx * step else a * step.pow(idx)
    }
  val sums =
    terms.runningFold(0f) { acc, v -> acc + v }.drop(1)
  val tn = terms.last()
  val sn = sums.last()
  val converges = isGp && abs(step) < 0.99f
  val sInfText =
    when {
      !isGp -> "Diverges (AP)"
      converges -> String.format(Locale.US, "%.2f", a / (1f - step))
      else -> "Diverges (|r| ≥ 1)"
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val danger = MaterialTheme.colorScheme.error
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Term T_${n}" to String.format(Locale.US, "%.2f", tn),
        "Sum S_${n}" to String.format(Locale.US, "%.2f", sn),
        "S∞ Limit" to sInfText,
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = !isGp,
        onClick = {
          isGp = false
          step = 4f
        },
        label = { Text("Arithmetic (+d)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("sb_lab_type_ap"),
      )
      FilterChip(
        selected = isGp,
        onClick = {
          isGp = true
          if (step > 2.0f) step = 0.5f
        },
        label = { Text("Geometric (×r)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("sb_lab_type_gp"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("sb_lab_apgp_canvas")
    ) {
      val left = 26f
      val right = size.width - 18f
      val top = 22f
      val bottom = size.height - 22f
      drawLine(outline, Offset(left, bottom), Offset(right, bottom), strokeWidth = 2f)
      drawLine(outline, Offset(left, top), Offset(left, bottom), strokeWidth = 2f)

      val sInfVal = if (converges) a / (1f - step) else sn
      val maxVal = max(max(sn, terms.maxOrNull() ?: 1f), sInfVal).coerceAtLeast(1f)
      val slotW = (right - left) / n.coerceAtLeast(1)

      if (converges) {
        val infY = bottom - (sInfVal / maxVal) * (bottom - top)
        drawLine(
          success,
          Offset(left, infY),
          Offset(right, infY),
          strokeWidth = 2.4f,
          pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
        )
        val lbl =
          textMeasurer.measure(
            "S∞ = ${String.format(Locale.US, "%.2f", sInfVal)} (|r| < 1)",
            TextStyle(color = success, fontSize = 11.sp, fontWeight = FontWeight.Bold),
          )
        drawText(lbl, topLeft = Offset(left + 6f, (infY - 16f).coerceAtLeast(4f)))
      } else {
        val lbl =
          textMeasurer.measure(
            if (isGp) "Divergent GP (|r| ≥ 1)" else "Linear AP Growth (+d)",
            TextStyle(color = danger, fontSize = 11.sp, fontWeight = FontWeight.Bold),
          )
        drawText(lbl, topLeft = Offset(left + 6f, 6f))
      }

      val sumPath = Path()
      terms.forEachIndexed { idx, v ->
        val bx = left + idx * slotW + slotW * 0.22f
        val barH = ((v / maxVal) * (bottom - top)).coerceIn(2f, bottom - top)
        drawRect(
          color = primary.copy(alpha = 0.72f),
          topLeft = Offset(bx, bottom - barH),
          size = Size(slotW * 0.45f, barH),
        )
        val sx = bx + slotW * 0.22f
        val sy = bottom - ((sums[idx] / maxVal) * (bottom - top)).coerceIn(2f, bottom - top)
        if (idx == 0) sumPath.moveTo(sx, sy) else sumPath.lineTo(sx, sy)
        drawCircle(secondary, 4.5f, Offset(sx, sy))
      }
      drawPath(sumPath, secondary, style = Stroke(3f, cap = StrokeCap.Round))
    }

    LabeledLabSlider(
      label = if (isGp) "Common Ratio r (a = 12)" else "Common Difference d (a = 3)",
      valueText = String.format(Locale.US, if (isGp) "r = %.2f" else "d = %.1f", step),
      value = step,
      onValueChange = {
        step = if (isGp) (it * 4f).roundToInt() / 4f else it.roundToInt().toFloat()
      },
      valueRange = if (isGp) 0.25f..2.0f else 1f..8f,
    )
    LabeledLabSlider(
      label = "Number of Plotted Terms n",
      valueText = "n = ${n}",
      value = n.toFloat(),
      onValueChange = { n = it.roundToInt().coerceIn(2, 8) },
      valueRange = 2f..8f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BouncingBallInfiniteMode() {
  var rebound by remember { mutableFloatStateOf(0.5f) }
  var bounces by remember { mutableIntStateOf(5) }
  val heightH = if (abs(rebound - 0.5f) < 0.05f) 12f else 10f

  var partialDist = heightH
  var curH = heightH
  for (i in 1..bounces) {
    curH *= rebound
    partialDist += 2f * curH
  }
  val totalInfDist = heightH * (1f + rebound) / (1f - rebound)

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Drop + ${bounces} Bounces" to String.format(Locale.US, "%.2f m", partialDist),
        "S∞ = H(1+r)/(1−r)" to String.format(Locale.US, "%.2f m", totalInfDist),
        "Naive H/(1−r)" to String.format(Locale.US, "%.2f m (Trap!)", heightH / (1f - rebound)),
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = abs(rebound - 0.5f) < 0.05f,
        onClick = { rebound = 0.5f },
        label = { Text("H = 12 m, r = 0.5 (→ 36 m)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("sb_lab_reb_half"),
      )
      FilterChip(
        selected = abs(rebound - 0.6f) < 0.05f,
        onClick = { rebound = 0.6f },
        label = { Text("H = 10 m, r = 0.6 (→ 40 m)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("sb_lab_reb_60"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(170.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("sb_lab_bounce_canvas")
    ) {
      val groundY = size.height - 20f
      val topY = 26f
      val leftX = 24f
      val spanW = size.width - 42f
      drawLine(outline, Offset(14f, groundY), Offset(size.width - 14f, groundY), strokeWidth = 2.5f)

      val stepW = spanW / (bounces + 1)
      // Drop 1: straight down once
      val x0 = leftX + stepW * 0.45f
      drawLine(primary, Offset(leftX, topY), Offset(x0, groundY), strokeWidth = 3.2f, cap = StrokeCap.Round)
      drawCircle(primary, 5f, Offset(leftX, topY))

      var startX = x0
      var peakH = heightH
      for (i in 1..bounces) {
        peakH *= rebound
        val frac = (peakH / heightH).coerceIn(0f, 1f)
        val peakY = groundY - frac * (groundY - topY)
        val midX = startX + stepW * 0.5f
        val endX = startX + stepW
        val arc = Path().apply {
          moveTo(startX, groundY)
          quadraticTo(midX, peakY - (groundY - peakY) * 0.55f, endX, groundY)
        }
        drawPath(arc, secondary, style = Stroke(3f, cap = StrokeCap.Round))
        drawCircle(success, 4f, Offset(midX, peakY))
        startX = endX
      }

      val lbl =
        textMeasurer.measure(
          "Drop 1 (×1) + Rebounds (×2 up & down) → S∞ = ${String.format(Locale.US, "%.1f m", totalInfDist)}",
          TextStyle(color = success, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(lbl, topLeft = Offset(14f, 6f))
    }

    LabeledLabSlider(
      label = "Observed Bounce Cycles",
      valueText = "${bounces} bounces tracked",
      value = bounces.toFloat(),
      onValueChange = { bounces = it.roundToInt().coerceIn(2, 7) },
      valueRange = 2f..7f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BinaryCayleyMode() {
  var preset by remember { mutableStateOf(BinaryPreset.MOD4_ADD) }

  val elems =
    when (preset) {
      BinaryPreset.MOD4_ADD -> listOf(0, 1, 2, 3)
      BinaryPreset.CUSTOM_SHIFT -> listOf(-6, -3, 0, 3)
      BinaryPreset.NON_COMM -> listOf(0, 1, 2, 3)
    }

  fun op(a: Int, b: Int): Int =
    when (preset) {
      BinaryPreset.MOD4_ADD -> ((a + b) % 4 + 4) % 4
      BinaryPreset.CUSTOM_SHIFT -> a + b + 3
      BinaryPreset.NON_COMM -> ((a - b) % 4 + 4) % 4
    }

  val isCommutative = preset != BinaryPreset.NON_COMM
  val identityStr =
    when (preset) {
      BinaryPreset.MOD4_ADD -> "e = 0"
      BinaryPreset.CUSTOM_SHIFT -> "e = −3"
      BinaryPreset.NON_COMM -> "None (0*1=3 ≠ 1)"
    }
  val diagStatus =
    when (preset) {
      BinaryPreset.MOD4_ADD -> "Closed & Symmetric"
      BinaryPreset.CUSTOM_SHIFT -> "Symmetric (Sampled ℝ)"
      BinaryPreset.NON_COMM -> "Asymmetric! (a*b ≠ b*a)"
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
        "Commutative?" to if (isCommutative) "YES" else "NO",
        "Identity e" to identityStr,
        "Table Audit" to diagStatus,
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      BinaryPreset.entries.forEach { p ->
        FilterChip(
          selected = preset == p,
          onClick = { preset = p },
          label = { Text(p.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(p.tag),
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
          .testTag("sb_lab_binary_canvas")
    ) {
      val tblLeft = 24f
      val tblTop = 14f
      val tblW = size.width - 48f
      val tblH = size.height - 28f
      val cellW = tblW / 5f
      val cellH = tblH / 5f

      for (r in 0..5) {
        val y = tblTop + r * cellH
        drawLine(outline.copy(alpha = 0.6f), Offset(tblLeft, y), Offset(tblLeft + tblW, y), strokeWidth = 1.5f)
      }
      for (c in 0..5) {
        val x = tblLeft + c * cellW
        drawLine(outline.copy(alpha = 0.6f), Offset(x, tblTop), Offset(x, tblTop + tblH), strokeWidth = 1.5f)
      }

      // Main diagonal symmetry guide across the 4x4 interior grid
      drawLine(
        color = (if (isCommutative) success else danger).copy(alpha = 0.55f),
        start = Offset(tblLeft + cellW, tblTop + cellH),
        end = Offset(tblLeft + tblW, tblTop + tblH),
        strokeWidth = 2.2f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f)),
      )

      val symHdr = textMeasurer.measure("*", TextStyle(color = secondary, fontSize = 13.sp, fontWeight = FontWeight.Bold))
      drawText(symHdr, topLeft = Offset(tblLeft + cellW * 0.42f, tblTop + 4f))

      elems.forEachIndexed { idx, v ->
        val txt = v.toString()
        val colHdr = textMeasurer.measure(txt, TextStyle(color = primary, fontSize = 12.sp, fontWeight = FontWeight.Bold))
        drawText(colHdr, topLeft = Offset(tblLeft + (idx + 1) * cellW + cellW * 0.34f, tblTop + 5f))
        drawText(colHdr, topLeft = Offset(tblLeft + cellW * 0.34f, tblTop + (idx + 1) * cellH + 5f))
      }

      elems.forEachIndexed { r, a ->
        elems.forEachIndexed { c, b ->
          val res = op(a, b)
          val idMatch = (preset == BinaryPreset.MOD4_ADD && (a == 0 || b == 0)) ||
            (preset == BinaryPreset.CUSTOM_SHIFT && (a == -3 || b == -3))
          val cellColor =
            when {
              !isCommutative && r != c -> danger
              idMatch -> success
              else -> onSurface
            }
          val m = textMeasurer.measure(res.toString(), TextStyle(color = cellColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold))
          drawText(m, topLeft = Offset(tblLeft + (c + 1) * cellW + cellW * 0.32f, tblTop + (r + 1) * cellH + 5f))
        }
      }
    }

    ScientificText(
      text =
        if (isCommutative) {
          "Notice every pair across the dashed diagonal matches identically (a * b = b * a), and the green row/column copies headers unchanged at identity ${identityStr}."
        } else {
          "Asymmetry alert: Row 0 Col 1 gives 0 − 1 = 3 mod 4, whereas Row 1 Col 0 gives 1 − 0 = 1 mod 4 — diagonal reflection fails, disproving commutativity!"
        },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
