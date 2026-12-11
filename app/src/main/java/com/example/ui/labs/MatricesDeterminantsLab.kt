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
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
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

private enum class MdLabMode(val tag: String, val label: String) {
  DET_INVERSE("md_lab_mode_inv", "2×2 Det & Inverse"),
  CRAMER_3X3("md_lab_mode_cramer", "Cramer & 3×3 Signs"),
  TRANSFORM_2D("md_lab_mode_trans", "2D Transform & Area"),
}

private enum class TransformPreset(
  val tag: String,
  val label: String,
  val m00: Float,
  val m01: Float,
  val m10: Float,
  val m11: Float,
) {
  ROT_90("md_lab_tr_rot90", "Rotate 90° CCW", 0f, -1f, 1f, 0f),
  REF_YX("md_lab_tr_refy", "Reflect y = x", 0f, 1f, 1f, 0f),
  SHEAR_SCALE("md_lab_tr_shear", "Shear [[2,1],[0,3]]", 2f, 1f, 0f, 3f),
  COMP_BOTH("md_lab_tr_comp", "90° THEN y=x (Q·P)", 1f, 0f, 0f, -1f),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 07:
 * 1. 2x2 Determinant, Invertibility & Adjugate A⁻¹ with real-time parallelogram area geometry
 * 2. Cramer's Rule unique vs parallel line solver + 3x3 alternating (+, −, +) cofactor visual
 * 3. 2D Linear Transformation Visualizer plotting basis columns T(1,0) & T(0,1) + |det(M)| area
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun MatricesDeterminantsLab() {
  var mode by remember { mutableStateOf(MdLabMode.DET_INVERSE) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      MdLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      MdLabMode.DET_INVERSE -> DeterminantInverseMode()
      MdLabMode.CRAMER_3X3 -> CramerAnd3x3Mode()
      MdLabMode.TRANSFORM_2D -> Transform2DMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun DeterminantInverseMode() {
  var a by remember { mutableIntStateOf(3) }
  var b by remember { mutableIntStateOf(1) }
  var c by remember { mutableIntStateOf(1) }
  var d by remember { mutableIntStateOf(2) }

  val det = a * d - b * c
  val invLabel =
    if (det != 0) "1/${det} [[${d}, ${-b}], [${-c}, ${a}]]" else "NONE (Collapsed to 1D!)"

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
        "Matrix A" to "[[${a}, ${b}], [${c}, ${d}]]",
        "det = ad − bc" to "${det}",
        "Inverse A⁻¹" to invLabel,
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = det != 0,
        onClick = {
          a = 3; b = 1; c = 1; d = 2
        },
        label = { Text("Invertible [[3,1],[1,2]]") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("md_lab_preset_inv"),
      )
      FilterChip(
        selected = det == 0,
        onClick = {
          a = 4; b = 2; c = 2; d = 1
        },
        label = { Text("Singular [[4,2],[2,1]] (det=0)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("md_lab_preset_sing"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("md_lab_inv_canvas")
    ) {
      val ox = size.width * 0.28f
      val oy = size.height * 0.64f
      val pxPerUnit = size.height / 9f
      fun toPt(x: Float, y: Float): Offset = Offset(ox + x * pxPerUnit, oy - y * pxPerUnit)

      drawLine(outline, Offset(14f, oy), Offset(size.width - 14f, oy), strokeWidth = 2f)
      drawLine(outline, Offset(ox, 10f), Offset(ox, size.height - 10f), strokeWidth = 2f)

      // Unit square [0,1]^2
      val unitPath = Path().apply {
        val u0 = toPt(0f, 0f)
        val u1 = toPt(1f, 0f)
        val u2 = toPt(1f, 1f)
        val u3 = toPt(0f, 1f)
        moveTo(u0.x, u0.y); lineTo(u1.x, u1.y); lineTo(u2.x, u2.y); lineTo(u3.x, u3.y); close()
      }
      drawPath(unitPath, primary.copy(alpha = 0.25f))
      drawPath(unitPath, primary, style = Stroke(2f))

      // Transformed parallelogram formed by Col1(a,c) and Col2(b,d)
      val imgColor = if (det != 0) success else danger
      val p0 = toPt(0f, 0f)
      val p1 = toPt(a.toFloat(), c.toFloat())
      val p2 = toPt((a + b).toFloat(), (c + d).toFloat())
      val p3 = toPt(b.toFloat(), d.toFloat())
      val imgPath = Path().apply {
        moveTo(p0.x, p0.y); lineTo(p1.x, p1.y); lineTo(p2.x, p2.y); lineTo(p3.x, p3.y); close()
      }
      drawPath(imgPath, imgColor.copy(alpha = 0.20f))
      drawPath(imgPath, imgColor, style = Stroke(3f, cap = StrokeCap.Round))
      drawCircle(secondary, 4.5f, p1)
      drawCircle(secondary, 4.5f, p3)

      val statusLbl =
        textMeasurer.measure(
          if (det == 0) "SINGULAR (det = 0): Cols parallel → Area collapses to 0!" else "|det(A)| = ${abs(det)} → Scaled Parallelogram Invertible",
          TextStyle(color = imgColor, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(statusLbl, topLeft = Offset(14f, 8f))
    }

    LabeledLabSlider(
      label = "Top-Left Entry a (Col 1 = [${a}, ${c}])",
      valueText = "a = ${a}",
      value = a.toFloat(),
      onValueChange = { a = it.roundToInt().coerceIn(-3, 5) },
      valueRange = -3f..5f,
    )
    LabeledLabSlider(
      label = "Top-Right Entry b (Col 2 = [${b}, ${d}])",
      valueText = "b = ${b}",
      value = b.toFloat(),
      onValueChange = { b = it.roundToInt().coerceIn(-3, 5) },
      valueRange = -3f..5f,
    )
    LabeledLabSlider(
      label = "Bottom-Right Entry d",
      valueText = "d = ${d}",
      value = d.toFloat(),
      onValueChange = { d = it.roundToInt().coerceIn(-3, 5) },
      valueRange = -3f..5f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CramerAnd3x3Mode() {
  var isParallel by remember { mutableStateOf(false) }
  var showCofactor3x3 by remember { mutableStateOf(false) }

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
      if (!showCofactor3x3) {
        if (!isParallel) {
          listOf(
            "System D" to "det = 5 ≠ 0",
            "Cramer D_x / D_y" to "5 / 15",
            "Solution" to "(x = 1, y = 3)",
          )
        } else {
          listOf(
            "System D" to "det = 0 (Parallel!)",
            "Cramer D_x" to "det = 3 ≠ 0",
            "Solution" to "NONE (Parallel lines)",
          )
        }
      } else {
        listOf(
          "Row 1 Signs" to "(+, −, +)",
          "Row 2 Signs" to "(−, +, −)",
          "Triangular Det" to "Product a₁₁·a₂₂·a₃₃",
        )
      }
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      FilterChip(
        selected = !showCofactor3x3 && !isParallel,
        onClick = { showCofactor3x3 = false; isParallel = false },
        label = { Text("Unique D=5 (2x+y=5, x+3y=10)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("md_lab_sys_unique"),
      )
      FilterChip(
        selected = !showCofactor3x3 && isParallel,
        onClick = { showCofactor3x3 = false; isParallel = true },
        label = { Text("Parallel D=0 (2x+y=4, 4x+2y=5)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("md_lab_sys_parallel"),
      )
      FilterChip(
        selected = showCofactor3x3,
        onClick = { showCofactor3x3 = true },
        label = { Text("3×3 Cofactor Signs") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("md_lab_show_3x3"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(170.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("md_lab_cramer_canvas")
    ) {
      if (!showCofactor3x3) {
        val midX = size.width * 0.25f
        val midY = size.height * 0.78f
        val px = size.width / 8f
        val py = size.height / 7f
        fun toPt(x: Float, y: Float): Offset = Offset(midX + x * px, midY - y * py)

        drawLine(outline, Offset(12f, midY), Offset(size.width - 12f, midY), strokeWidth = 2f)
        drawLine(outline, Offset(midX, 10f), Offset(midX, size.height - 10f), strokeWidth = 2f)

        if (!isParallel) {
          // 2x + y = 5 -> (0,5) to (2.5,0)
          drawLine(primary, toPt(-0.5f, 6f), toPt(3f, -1f), strokeWidth = 3f)
          // x + 3y = 10 -> (-1, 3.67) to (4, 2)
          drawLine(secondary, toPt(-1f, 3.67f), toPt(4.5f, 1.83f), strokeWidth = 3f)
          val pt = toPt(1f, 3f)
          drawCircle(success, 6f, pt)
          val lbl = textMeasurer.measure("Intersect (1, 3)", TextStyle(color = success, fontSize = 11.sp, fontWeight = FontWeight.Bold))
          drawText(lbl, topLeft = Offset(pt.x + 8f, pt.y - 14f))
        } else {
          // 2x + y = 4 vs 2x + y = 2.5
          drawLine(primary, toPt(-0.5f, 5f), toPt(2.5f, -1f), strokeWidth = 3f)
          drawLine(danger, toPt(-0.5f, 3.5f), toPt(2.2f, -1.9f), strokeWidth = 3f)
          val lbl = textMeasurer.measure("D = 0, D_x ≠ 0 → Parallel (No Solution)", TextStyle(color = danger, fontSize = 11.sp, fontWeight = FontWeight.Bold))
          drawText(lbl, topLeft = Offset(size.width * 0.36f, 16f))
        }
      } else {
        // Draw 3x3 checkerboard cofactor sign grid
        val left = size.width * 0.22f
        val top = 22f
        val gridW = size.width * 0.56f
        val gridH = size.height - 44f
        val cw = gridW / 3f
        val ch = gridH / 3f
        val signs = listOf(listOf("+", "−", "+"), listOf("−", "+", "−"), listOf("+", "−", "+"))
        for (r in 0..3) {
          drawLine(outline, Offset(left, top + r * ch), Offset(left + gridW, top + r * ch), strokeWidth = 1.6f)
        }
        for (c in 0..3) {
          drawLine(outline, Offset(left + c * cw, top), Offset(left + c * cw, top + gridH), strokeWidth = 1.6f)
        }
        for (r in 0..2) {
          for (c in 0..2) {
            val s = signs[r][c]
            val col = if (s == "+") success else danger
            val m = textMeasurer.measure(s, TextStyle(color = col, fontSize = 16.sp, fontWeight = FontWeight.Bold))
            drawText(m, topLeft = Offset(left + c * cw + cw * 0.42f, top + r * ch + ch * 0.22f))
          }
        }
        val cap = textMeasurer.measure("Checkerboard Cofactor Signs", TextStyle(color = onSurface, fontSize = 11.sp, fontWeight = FontWeight.Bold))
        drawText(cap, topLeft = Offset(left + 12f, 4f))
      }
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun Transform2DMode() {
  var preset by remember { mutableStateOf(TransformPreset.ROT_90) }

  val det = preset.m00 * preset.m11 - preset.m01 * preset.m10
  val areaScale = abs(det)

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
        "Col 1 T(1,0)" to "(${preset.m00.roundToInt()}, ${preset.m10.roundToInt()})",
        "Col 2 T(0,1)" to "(${preset.m01.roundToInt()}, ${preset.m11.roundToInt()})",
        "Area Scale |det|" to String.format(Locale.US, "%.0f (det = %.0f)", areaScale, det),
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      TransformPreset.entries.forEach { p ->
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
          .testTag("md_lab_trans_canvas")
    ) {
      val ox = size.width * 0.42f
      val oy = size.height * 0.62f
      val px = size.height / 7.5f
      fun toPt(x: Float, y: Float): Offset = Offset(ox + x * px, oy - y * px)
      fun map(x: Float, y: Float): Offset =
        toPt(preset.m00 * x + preset.m01 * y, preset.m10 * x + preset.m11 * y)

      drawLine(outline, Offset(14f, oy), Offset(size.width - 14f, oy), strokeWidth = 2f)
      drawLine(outline, Offset(ox, 10f), Offset(ox, size.height - 10f), strokeWidth = 2f)

      // Original triangle (0,0), (1,0), (0,1) [Area = 0.5]
      val origPath = Path().apply {
        val a0 = toPt(0f, 0f)
        val a1 = toPt(1f, 0f)
        val a2 = toPt(0f, 1f)
        moveTo(a0.x, a0.y); lineTo(a1.x, a1.y); lineTo(a2.x, a2.y); close()
      }
      drawPath(origPath, primary.copy(alpha = 0.25f))
      drawPath(origPath, primary, style = Stroke(2.2f))

      // Transformed triangle
      val imgColor = if (det < 0f) danger else success
      val imgPath = Path().apply {
        val t0 = map(0f, 0f)
        val t1 = map(1f, 0f)
        val t2 = map(0f, 1f)
        moveTo(t0.x, t0.y); lineTo(t1.x, t1.y); lineTo(t2.x, t2.y); close()
      }
      drawPath(imgPath, imgColor.copy(alpha = 0.24f))
      drawPath(imgPath, imgColor, style = Stroke(3f, cap = StrokeCap.Round))

      drawCircle(secondary, 5f, map(1f, 0f))
      drawCircle(secondary, 5f, map(0f, 1f))
      val lbl =
        textMeasurer.measure(
          "Matrix M = [[${preset.m00.roundToInt()}, ${preset.m01.roundToInt()}], [${preset.m10.roundToInt()}, ${preset.m11.roundToInt()}]]",
          TextStyle(color = imgColor, fontSize = 11.sp, fontWeight = FontWeight.Bold),
        )
      drawText(lbl, topLeft = Offset(14f, 8f))
    }

    ScientificText(
      text =
        "Remember: Column 1 records where unit vector (1, 0) lands, Column 2 records where (0, 1) lands, and Area' = |det(M)| × Area (negative det flips orientation!).",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}
