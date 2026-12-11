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
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.tan

private enum class PpLabMode(val tag: String, val label: String) {
  TRANSVERSAL("pp_lab_mode_trans", "Parallel Z/F/C"),
  POLYGON("pp_lab_mode_poly", "Polygon n-Gon"),
  SIMILARITY("pp_lab_mode_sim", "Similarity k / k² / k³"),
}

private enum class TransversalRelation(val tag: String, val label: String) {
  ALTERNATE_Z("pp_lab_rel_alt", "Z — Alternate (=)"),
  CORRESPONDING_F("pp_lab_rel_corr", "F — Corresponding (=)"),
  CO_INTERIOR_C("pp_lab_rel_coint", "C — Co-interior (180°)"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 08:
 * 1. Parallel Transversals (Z-alternate, F-corresponding, C-co-interior live angle tracing)
 * 2. Regular n-Gon Dissection showing (n − 2) triangulation, Interior + Exterior = 180°, Diagonals & Tessellation
 * 3. Nested DE ∥ BC Similarity & 3D Solid (k, k², k³) Proportionality Bench
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun PolygonsParallelsLab() {
  var mode by remember { mutableStateOf(PpLabMode.TRANSVERSAL) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      PpLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      PpLabMode.TRANSVERSAL -> TransversalMode()
      PpLabMode.POLYGON -> PolygonTriangulationMode()
      PpLabMode.SIMILARITY -> SimilarityScalingMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TransversalMode() {
  var relation by remember { mutableStateOf(TransversalRelation.ALTERNATE_Z) }
  var angleDeg by remember { mutableIntStateOf(62) }
  val suppDeg = 180 - angleDeg

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  val relSummary =
    when (relation) {
      TransversalRelation.ALTERNATE_Z -> "Z: α = β = ${angleDeg}° (Equal)"
      TransversalRelation.CORRESPONDING_F -> "F: α = β = ${angleDeg}° (Equal)"
      TransversalRelation.CO_INTERIOR_C -> "C: ${angleDeg}° + ${suppDeg}° = 180°"
    }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Active Angle θ" to "${angleDeg}°",
        "Supplement" to "${suppDeg}°",
        "Rule Check" to relSummary,
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      TransversalRelation.entries.forEach { rel ->
        FilterChip(
          selected = relation == rel,
          onClick = { relation = rel },
          label = { Text(rel.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(rel.tag),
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
          .testTag("pp_lab_trans_canvas")
    ) {
      val w = size.width
      val h = size.height
      val yTop = h * 0.32f
      val yBot = h * 0.72f
      val leftX = w * 0.08f
      val rightX = w * 0.92f
      val midY = (yTop + yBot) / 2f
      val cx = w * 0.50f

      val rad = angleDeg * PI / 180.0
      val slopeInv = if (absAngleClose90(angleDeg)) 0.0 else 1.0 / tan(rad)
      val dyHalf = (yBot - yTop) / 2f
      val topInter = Offset((cx + dyHalf * slopeInv).toFloat(), yTop)
      val botInter = Offset((cx - dyHalf * slopeInv).toFloat(), yBot)

      val tStart = Offset((cx - (midY - h * 0.10f) * -slopeInv).toFloat(), h * 0.10f)
      val tEnd = Offset((cx + (h * 0.92f - midY) * -slopeInv).toFloat(), h * 0.92f)

      // Base parallel lines
      drawLine(outline, Offset(leftX, yTop), Offset(rightX, yTop), strokeWidth = 3f)
      drawLine(outline, Offset(leftX, yBot), Offset(rightX, yBot), strokeWidth = 3f)
      // Parallel arrows
      fun drawArrow(ax: Float, ay: Float) {
        drawLine(primary, Offset(ax - 7f, ay - 5f), Offset(ax + 2f, ay), strokeWidth = 2.4f)
        drawLine(primary, Offset(ax - 7f, ay + 5f), Offset(ax + 2f, ay), strokeWidth = 2.4f)
      }
      drawArrow(w * 0.20f, yTop)
      drawArrow(w * 0.20f, yBot)

      // Transversal line
      drawLine(secondary, tStart, tEnd, strokeWidth = 3.5f, cap = StrokeCap.Round)

      val highlightCol =
        when (relation) {
          TransversalRelation.ALTERNATE_Z -> primary
          TransversalRelation.CORRESPONDING_F -> tertiary
          TransversalRelation.CO_INTERIOR_C -> success
        }

      // Highlight Z / F / C arm geometry
      when (relation) {
        TransversalRelation.ALTERNATE_Z -> {
          drawLine(highlightCol, Offset(leftX + 12f, yTop), topInter, strokeWidth = 5f)
          drawLine(highlightCol, topInter, botInter, strokeWidth = 5f)
          drawLine(highlightCol, botInter, Offset(rightX - 12f, yBot), strokeWidth = 5f)
          drawCircle(highlightCol, 6f, topInter)
          drawCircle(highlightCol, 6f, botInter)
        }
        TransversalRelation.CORRESPONDING_F -> {
          drawLine(highlightCol, topInter, Offset(rightX - 12f, yTop), strokeWidth = 5f)
          drawLine(highlightCol, botInter, Offset(rightX - 12f, yBot), strokeWidth = 5f)
          drawLine(highlightCol, tStart, Offset(botInter.x, yBot), strokeWidth = 5f)
          drawCircle(highlightCol, 6f, topInter)
          drawCircle(highlightCol, 6f, botInter)
        }
        TransversalRelation.CO_INTERIOR_C -> {
          drawLine(highlightCol, topInter, Offset(rightX - 12f, yTop), strokeWidth = 5f)
          drawLine(highlightCol, topInter, botInter, strokeWidth = 5f)
          drawLine(highlightCol, botInter, Offset(rightX - 12f, yBot), strokeWidth = 5f)
          drawCircle(highlightCol, 6f, topInter)
          drawCircle(highlightCol, 6f, botInter)
        }
      }

      val labelStyle = TextStyle(color = highlightCol, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      when (relation) {
        TransversalRelation.ALTERNATE_Z -> {
          drawText(textMeasurer, "${angleDeg}°", Offset(topInter.x - 34f, yTop + 6f), labelStyle)
          drawText(textMeasurer, "${angleDeg}°", Offset(botInter.x + 12f, yBot - 18f), labelStyle)
        }
        TransversalRelation.CORRESPONDING_F -> {
          drawText(textMeasurer, "${angleDeg}°", Offset(topInter.x + 14f, yTop + 6f), labelStyle)
          drawText(textMeasurer, "${angleDeg}°", Offset(botInter.x + 14f, yBot + 6f), labelStyle)
        }
        TransversalRelation.CO_INTERIOR_C -> {
          drawText(textMeasurer, "${suppDeg}°", Offset(topInter.x + 14f, yTop + 6f), labelStyle)
          drawText(textMeasurer, "${angleDeg}°", Offset(botInter.x + 14f, yBot - 18f), labelStyle)
        }
      }
    }

    ScientificText(
      "Parallel Tracks AB ∥ CD  •  ${relSummary}  •  Straight-line adjacent angle always supplements to 180°",
      style = MaterialTheme.typography.labelLarge,
    )

    LabeledLabSlider(
      label = "Transversal Acute / Obtuse Angle θ",
      valueText = "${angleDeg}° (Supplement = ${suppDeg}°)",
      value = angleDeg.toFloat(),
      onValueChange = { angleDeg = it.roundToInt().coerceIn(35, 145) },
      valueRange = 35f..145f,
    )
  }
}

private fun absAngleClose90(deg: Int): Boolean = kotlin.math.abs(deg - 90) <= 1

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun PolygonTriangulationMode() {
  var n by remember { mutableIntStateOf(6) }
  val triCount = n - 2
  val sumInt = triCount * 180
  val eachInt = sumInt / n.toFloat()
  val eachExt = 360f / n
  val diagonals = n * (n - 3) / 2
  val tessellates = 360 % (sumInt / n) == 0 && (sumInt % n == 0)

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val success = MaterialTheme.semanticColors.success
  val danger = MaterialTheme.colorScheme.error
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Sides / Diagonals" to "${n} / ${diagonals}",
        "Interior (1 / Sum)" to String.format(Locale.US, "%.1f° / %d°", eachInt, sumInt),
        "Exterior (360°/n)" to String.format(Locale.US, "%.1f°", eachExt),
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf(3 to "pp_lab_poly_n3", 6 to "pp_lab_poly_n6", 10 to "pp_lab_poly_n10").forEach { (sides, tag) ->
        FilterChip(
          selected = n == sides,
          onClick = { n = sides },
          label = {
            Text(
              when (sides) {
                3 -> "Triangle (3)"
                6 -> "Hexagon (6)"
                else -> "Decagon (10)"
              }
            )
          },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(178.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("pp_lab_poly_canvas")
    ) {
      val w = size.width
      val h = size.height
      val cx = w * 0.34f
      val cy = h * 0.52f
      val r = (h * 0.40f).coerceAtMost(w * 0.26f)
      val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)

      val pts =
        (0 until n).map { i ->
          val theta = -PI / 2.0 + 2.0 * PI * i / n
          Offset(cx + (r * cos(theta)).toFloat(), cy + (r * sin(theta)).toFloat())
        }

      // Draw polygon perimeter
      val polyPath =
        Path().apply {
          moveTo(pts[0].x, pts[0].y)
          for (i in 1 until n) lineTo(pts[i].x, pts[i].y)
          close()
        }
      drawPath(polyPath, primary.copy(alpha = 0.14f))
      drawPath(polyPath, primary, style = Stroke(3.0f))

      // Fan triangulation diagonals from vertex 0 showing (n - 2) triangles
      for (i in 2..n - 2) {
        drawLine(secondary, pts[0], pts[i], strokeWidth = 2.0f, pathEffect = dashed)
      }
      drawCircle(secondary, 6f, pts[0])

      // Extend last edge beyond vertex 0 to visualize exterior angle 360/n
      val prev = pts[n - 1]
      val dir = Offset(pts[0].x - prev.x, pts[0].y - prev.y)
      val extEnd = Offset(pts[0].x + dir.x * 0.45f, pts[0].y + dir.y * 0.45f)
      drawLine(tertiary, pts[0], extEnd, strokeWidth = 3.2f, cap = StrokeCap.Round)
      drawCircle(tertiary, 4.5f, extEnd)

      val infoX = w * 0.63f
      val bold = TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val sub = TextStyle(color = outline, fontSize = 10.sp, fontWeight = FontWeight.Medium)
      val statusCol = if (tessellates) success else danger
      drawText(textMeasurer, "${triCount} Fan Triangles × 180°", Offset(infoX, h * 0.18f), bold)
      drawText(textMeasurer, "Int + Ext = 180.0°", Offset(infoX, h * 0.38f), sub)
      drawText(
        textMeasurer,
        "Tessellates Alone? ${if (tessellates) "YES (360° ÷ Int exact)" else "NO (Gap leaves void)"}",
        Offset(infoX, h * 0.58f),
        TextStyle(color = statusCol, fontSize = 10.5.sp, fontWeight = FontWeight.Bold),
      )
      drawText(
        textMeasurer,
        "Right Angles = ${2 * n - 4} (2n − 4)",
        Offset(infoX, h * 0.76f),
        sub.copy(color = secondary),
      )
    }

    ScientificText(
      "Vertices n = ${n}  •  Triangles (n − 2) = ${triCount}  •  Diagonals n(n − 3)/2 = ${diagonals}  •  Ext = ${String.format(Locale.US, "%.1f°", eachExt)}",
      style = MaterialTheme.typography.labelLarge,
    )

    LabeledLabSlider(
      label = "Number of Regular Polygon Sides n",
      valueText = "${n} sides (Interior Sum = ${sumInt}°)",
      value = n.toFloat(),
      onValueChange = { n = it.roundToInt().coerceIn(3, 12) },
      valueRange = 3f..12f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SimilarityScalingMode() {
  var scaleK by remember { mutableFloatStateOf(2.0f) }
  var show3dSolid by remember { mutableStateOf(false) }

  val k2 = scaleK * scaleK
  val k3 = k2 * scaleK
  val topArea = 12f
  val wholeArea = topArea * k2
  val trapArea = wholeArea - topArea

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Length Scale k" to String.format(Locale.US, "%.1f×", scaleK),
        "Area Ratio k²" to String.format(Locale.US, "%.2f×", k2),
        if (show3dSolid) "Volume Ratio k³" to String.format(Locale.US, "%.2f×", k3)
        else "Trapezium Area" to String.format(Locale.US, "%.1f cm²", trapArea),
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      FilterChip(
        selected = !show3dSolid,
        onClick = { show3dSolid = false },
        label = { Text("Nested DE ∥ BC Cut") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("pp_lab_sim_nested"),
      )
      FilterChip(
        selected = show3dSolid,
        onClick = { show3dSolid = true },
        label = { Text("3D Solid Scaling (k, k², k³)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("pp_lab_sim_3d"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("pp_lab_sim_canvas")
    ) {
      val w = size.width
      val h = size.height
      val bold = TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val sub = TextStyle(color = outline, fontSize = 10.sp, fontWeight = FontWeight.Medium)

      if (!show3dSolid) {
        val frac = (1f / scaleK).coerceIn(0.25f, 0.85f)
        val pA = Offset(w * 0.28f, h * 0.12f)
        val pB = Offset(w * 0.08f, h * 0.88f)
        val pC = Offset(w * 0.52f, h * 0.88f)
        val pD = Offset(pA.x + (pB.x - pA.x) * frac, pA.y + (pB.y - pA.y) * frac)
        val pE = Offset(pA.x + (pC.x - pA.x) * frac, pA.y + (pC.y - pA.y) * frac)

        val trap =
          Path().apply {
            moveTo(pD.x, pD.y)
            lineTo(pE.x, pE.y)
            lineTo(pC.x, pC.y)
            lineTo(pB.x, pB.y)
            close()
          }
        drawPath(trap, secondary.copy(alpha = 0.20f))

        val tri =
          Path().apply {
            moveTo(pA.x, pA.y)
            lineTo(pD.x, pD.y)
            lineTo(pE.x, pE.y)
            close()
          }
        drawPath(tri, primary.copy(alpha = 0.24f))

        drawLine(outline, pA, pB, strokeWidth = 2.6f)
        drawLine(outline, pA, pC, strokeWidth = 2.6f)
        drawLine(primary, pD, pE, strokeWidth = 3.2f)
        drawLine(primary, pB, pC, strokeWidth = 3.2f)

        drawText(textMeasurer, "A", Offset(pA.x - 4f, pA.y - 16f), bold)
        drawText(textMeasurer, "D", Offset(pD.x - 16f, pD.y - 8f), bold)
        drawText(textMeasurer, "E", Offset(pE.x + 6f, pE.y - 8f), bold)
        drawText(textMeasurer, "B", Offset(pB.x - 14f, pB.y - 4f), sub)
        drawText(textMeasurer, "C", Offset(pC.x + 6f, pC.y - 4f), sub)

        val rx = w * 0.57f
        drawText(textMeasurer, "Top ΔADE = 12.0 cm²", Offset(rx, h * 0.18f), bold)
        drawText(
          textMeasurer,
          "Whole ΔABC = ${String.format(Locale.US, "%.1f cm² (×k²)", wholeArea)}",
          Offset(rx, h * 0.42f),
          bold.copy(color = secondary),
        )
        drawText(
          textMeasurer,
          "DBCE = ΔABC − ΔADE = ${String.format(Locale.US, "%.1f cm²", trapArea)}",
          Offset(rx, h * 0.66f),
          bold.copy(color = tertiary),
        )
      } else {
        // Horizontal proportional bar comparison for k, k², and k³
        val maxVal = 27f
        val barLeft = w * 0.30f
        val maxW = w * 0.62f
        val bars =
          listOf(
            Triple("1D Length (k)", scaleK, primary),
            Triple("2D Area (k²)", k2, secondary),
            Triple("3D Volume (k³)", k3, tertiary),
          )
        bars.forEachIndexed { idx, (name, value, col) ->
          val by = h * (0.20f + idx * 0.27f)
          val bw = (maxW * (value / maxVal)).coerceIn(8f, maxW)
          drawText(textMeasurer, name, Offset(w * 0.05f, by), bold.copy(color = col))
          drawRect(col.copy(alpha = 0.22f), Offset(barLeft, by - 2f), Size(maxW, 20f))
          drawRect(col, Offset(barLeft, by - 2f), Size(bw, 20f))
          drawText(
            textMeasurer,
            String.format(Locale.US, "%.2f×", value),
            Offset(barLeft + bw + 6f, by),
            sub.copy(color = col),
          )
        }
      }
    }

    ScientificText(
      if (!show3dSolid)
        "AB / AD = k = ${String.format(Locale.US, "%.1f", scaleK)}  ⇒  BC = ${String.format(Locale.US, "%.1f", scaleK)}·DE  •  Subtract Area(ΔABC) − Area(ΔADE) for DBCE!"
      else
        "If Area Ratio = ${String.format(Locale.US, "%.2f", k2)}, take √ FIRST to recover k = ${String.format(Locale.US, "%.1f", scaleK)}, then cube for Volume k³ = ${String.format(Locale.US, "%.2f", k3)}!",
      style = MaterialTheme.typography.labelLarge,
    )

    LabeledLabSlider(
      label = "Linear Similarity Scale Factor k (AB / AD)",
      valueText = String.format(Locale.US, "k = %.1f×", scaleK),
      value = scaleK,
      onValueChange = { scaleK = ((it * 2f).roundToInt() / 2f).coerceIn(1.5f, 3.0f) },
      valueRange = 1.5f..3.0f,
    )
  }
}
