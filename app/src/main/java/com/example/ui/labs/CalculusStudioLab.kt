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
import androidx.compose.ui.geometry.Size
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
import java.util.Locale
import kotlin.math.abs
import kotlin.math.roundToInt

private enum class CalcLabMode(val tag: String, val label: String) {
  TANGENT_AREA("calc_lab_mode_tangent", "Tangent & ∫ Area"),
  OPT_FENCE("calc_lab_mode_opt", "Max Pen dA/dx=0"),
  KINEMATICS("calc_lab_mode_kin", "Kinematics s↔v↔a"),
}

/**
 * Interactive 3-mode Canvas studio for Mathematics Topic 13 (Calculus):
 * 1. Tangent/Normal Slope & Definite Integral Area under curve y = f(x)
 * 2. Constrained 3-Sided Wall Perimeter Area Optimization (dA/dx = 0 & d²A/dx² < 0)
 * 3. Rectilinear Velocity-Acceleration-Displacement Kinematics (signed vs unsigned distance)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CalculusStudioLab() {
  var mode by remember { mutableStateOf(CalcLabMode.TANGENT_AREA) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      CalcLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      CalcLabMode.TANGENT_AREA -> TangentAndIntegralMode()
      CalcLabMode.OPT_FENCE -> OptimizationFenceMode()
      CalcLabMode.KINEMATICS -> KinematicsCalculusMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TangentAndIntegralMode() {
  var useCapParabola by remember { mutableStateOf(true) } // true: y = 4x - x^2; false: y = 0.5 x^2
  var x0 by remember { mutableFloatStateOf(1.5f) }

  val y0 = if (useCapParabola) 4f * x0 - x0 * x0 else 0.5f * x0 * x0
  val slope = if (useCapParabola) 4f - 2f * x0 else x0
  val area = if (useCapParabola) 2f * x0 * x0 - (x0 * x0 * x0) / 3f else (x0 * x0 * x0) / 6f
  val normSlopeStr =
    if (abs(slope) < 0.05f) "Undef (Vert.)" else String.format(Locale.US, "%.2f", -1f / slope)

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
          fun snapX(pos: Offset) {
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val raw = ((pos.x - plotLeft) / plotW) * 4.5f - 0.3f
            x0 = (raw * 2f).roundToInt().coerceIn(1, 7) / 2f
          }
          detectTapGestures { snapX(it) }
        }
        .pointerInput(Unit) {
          detectDragGestures { change, _ ->
            change.consume()
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val raw = ((change.position.x - plotLeft) / plotW) * 4.5f - 0.3f
            x0 = (raw * 2f).roundToInt().coerceIn(1, 7) / 2f
          }
        }
        .testTag("calc_lab_tangent_canvas")
  ) {
    val w = size.width
    val h = size.height
    val plotLeft = w * 0.06f
    val plotW = w * 0.52f
    val plotTop = h * 0.10f
    val plotH = h * 0.80f
    val yMax = if (useCapParabola) 5.0f else 8.0f

    fun toPt(x: Float, y: Float): Offset =
      Offset(
        plotLeft + ((x + 0.3f) / 4.5f) * plotW,
        plotTop + ((yMax - y) / (yMax + 0.8f)) * plotH,
      )

    fun fn(x: Float): Float = if (useCapParabola) 4f * x - x * x else 0.5f * x * x

    val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    drawLine(muted, toPt(-0.3f, 0f), toPt(4.2f, 0f), strokeWidth = 1.6f)
    drawLine(muted, toPt(0f, -0.5f), toPt(0f, yMax), strokeWidth = 1.6f)

    // Shaded integral from 0 to x0
    val shade =
      Path().apply {
        val origin = toPt(0f, 0f)
        moveTo(origin.x, origin.y)
        for (i in 0..24) {
          val xi = x0 * (i / 24f)
          val p = toPt(xi, fn(xi))
          lineTo(p.x, p.y)
        }
        val endBase = toPt(x0, 0f)
        lineTo(endBase.x, endBase.y)
        close()
      }
    drawPath(shade, primary.copy(alpha = 0.22f))

    // Curve
    val curve =
      Path().apply {
        for (i in 0..42) {
          val xi = -0.1f + 4.1f * (i / 42f)
          val yi = fn(xi)
          val pt = toPt(xi, yi)
          if (i == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
        }
      }
    drawPath(curve, primary, style = Stroke(2.8f, cap = StrokeCap.Round))

    // Tangent line at (x0, y0)
    val tSpan = 0.9f
    val pT1 = toPt(x0 - tSpan, y0 - slope * tSpan)
    val pT2 = toPt(x0 + tSpan, y0 + slope * tSpan)
    drawLine(errorColor, pT1, pT2, strokeWidth = 2.6f, cap = StrokeCap.Round)

    // Vertical guide down to x0
    val pPt = toPt(x0, y0)
    drawLine(secondary, toPt(x0, 0f), pPt, strokeWidth = 1.8f, pathEffect = dashed)
    drawCircle(errorColor, 5.5f, pPt)
    drawLabel("P", pPt.x + 6f, pPt.y - 16f, labelStyle.copy(color = errorColor))

    val rx = w * 0.62f
    val eqTxt = if (useCapParabola) "y = 4x − x²" else "y = ½x²"
    drawLabel(eqTxt, rx, h * 0.12f, labelStyle.copy(color = primary))
    drawLabel("x₀=${String.format(Locale.US, "%.1f", x0)}, y₀=${String.format(Locale.US, "%.2f", y0)}", rx, h * 0.32f, subStyle)
    drawLabel("Tangent m = ${String.format(Locale.US, "%.2f", slope)}", rx, h * 0.52f, labelStyle.copy(color = errorColor))
    drawLabel("∫₀ˣ⁰ y dx = ${String.format(Locale.US, "%.2f", area)}", rx, h * 0.72f, labelStyle.copy(color = secondary))
  }

  Text(
    "Tip: Tap or drag horizontally along the graph to slide x₀ and watch dy/dx and shaded ∫ area update live.",
    style = MaterialTheme.typography.labelSmall,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = useCapParabola && abs(x0 - 2.0f) < 0.05f,
      onClick = {
        useCapParabola = true
        x0 = 2.0f
      },
      label = { Text("Stationary Peak Preset (y=4x−x², x₀=2)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("calc_lab_preset_parabola"),
    )
    FilterChip(
      selected = !useCapParabola,
      onClick = { useCapParabola = !useCapParabola },
      label = { Text(if (useCapParabola) "Switch to y = ½x²" else "Switch to y = 4x − x²") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("calc_lab_toggle_curve"),
    )
  }

  LabMetricBanner(
    listOf(
      "Point (x₀, y₀)" to String.format(Locale.US, "(%.1f, %.2f)", x0, y0),
      "m_tan | m_norm" to "${String.format(Locale.US, "%.2f", slope)} | $normSlopeStr",
      "Area ∫₀ˣ⁰ y dx" to String.format(Locale.US, "%.2f sq.u", area),
    )
  )

  LabeledLabSlider(
    label = "Inspection Coordinate x₀",
    valueText = String.format(Locale.US, "x₀ = %.1f", x0),
    value = x0,
    onValueChange = { x0 = (it * 2f).roundToInt() / 2f },
    valueRange = 0.5f..3.5f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun OptimizationFenceMode() {
  var totalWire by remember { mutableIntStateOf(60) } // P = 2x + L
  var sideX by remember { mutableFloatStateOf(15f) }

  val maxAllowedX = (totalWire / 2f - 2f).coerceAtLeast(4f)
  val clampedX = sideX.coerceIn(2f, maxAllowedX)
  val lengthL = totalWire - 2f * clampedX
  val area = clampedX * lengthL
  val slopeDA = totalWire - 4f * clampedX
  val optX = totalWire / 4f
  val optArea = optX * (totalWire - 2f * optX)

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
        .testTag("calc_lab_opt_canvas")
  ) {
    val w = size.width
    val h = size.height
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)
    val dashed = PathEffect.dashPathEffect(floatArrayOf(5f, 4f), 0f)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    // Left mini panel: brick wall + 3-sided rectangle pen
    val wallY = h * 0.22f
    val penLeft = w * 0.05f
    val penMaxW = w * 0.26f
    val penMaxH = h * 0.62f
    drawLine(ink, Offset(penLeft - 6f, wallY), Offset(penLeft + penMaxW + 6f, wallY), strokeWidth = 4.0f)
    drawLabel("Brick Wall", penLeft + 10f, wallY - 16f, subStyle)

    val drawW = (lengthL / totalWire.toFloat()) * penMaxW * 1.15f
    val drawH = (clampedX / (totalWire / 2f)) * penMaxH
    val boxLeft = penLeft + (penMaxW - drawW) / 2f

    drawRect(
      color = primary.copy(alpha = 0.16f),
      topLeft = Offset(boxLeft, wallY),
      size = Size(drawW, drawH),
    )
    // 3 wire sides (Left, Bottom, Right)
    drawLine(primary, Offset(boxLeft, wallY), Offset(boxLeft, wallY + drawH), strokeWidth = 2.8f)
    drawLine(primary, Offset(boxLeft + drawW, wallY), Offset(boxLeft + drawW, wallY + drawH), strokeWidth = 2.8f)
    drawLine(secondary, Offset(boxLeft, wallY + drawH), Offset(boxLeft + drawW, wallY + drawH), strokeWidth = 3.0f)
    drawLabel("x=${clampedX.roundToInt()}", boxLeft - 2f, wallY + drawH * 0.4f, subStyle.copy(color = primary))
    drawLabel("L=${lengthL.roundToInt()}m", boxLeft + drawW * 0.25f, wallY + drawH + 3f, subStyle.copy(color = secondary))

    // Middle panel: Area parabola A(x) = x(P - 2x)
    val gxLeft = w * 0.36f
    val gxW = w * 0.28f
    val gyTop = h * 0.14f
    val gyH = h * 0.72f
    fun gx(x: Float) = gxLeft + (x / (totalWire / 2f)) * gxW
    fun gy(a: Float) = gyTop + gyH - (a / (optArea * 1.15f)) * gyH

    drawLine(muted, Offset(gxLeft, gyTop + gyH), Offset(gxLeft + gxW, gyTop + gyH), strokeWidth = 1.5f)
    val aPath =
      Path().apply {
        for (i in 0..30) {
          val xi = (totalWire / 2f) * (i / 30f)
          val ai = xi * (totalWire - 2f * xi)
          val px = gx(xi)
          val py = gy(ai)
          if (i == 0) moveTo(px, py) else lineTo(px, py)
        }
      }
    drawPath(aPath, primary, style = Stroke(2.4f))

    // Peak horizontal tangent dA/dx = 0
    val pPeak = Offset(gx(optX), gy(optArea))
    drawLine(secondary, Offset(pPeak.x - 20f, pPeak.y), Offset(pPeak.x + 20f, pPeak.y), strokeWidth = 1.8f, pathEffect = dashed)
    drawCircle(secondary, 4f, pPeak)

    // Current (x, A) point
    val pCur = Offset(gx(clampedX), gy(area))
    drawCircle(errorColor, 5.5f, pCur)

    val rx = w * 0.67f
    drawLabel("A(x) = ${totalWire}x − 2x²", rx, h * 0.14f, labelStyle.copy(color = primary))
    drawLabel("A = ${area.roundToInt()} m²", rx, h * 0.34f, labelStyle.copy(color = errorColor))
    drawLabel("dA/dx = ${String.format(Locale.US, "%+.0f", slopeDA)}", rx, h * 0.54f, subStyle)
    drawLabel("Peak: x=${optX.roundToInt()}m, L=${(2f * optX).roundToInt()}m", rx, h * 0.74f, subStyle.copy(color = secondary))
  }

  FilterChip(
    selected = totalWire == 40 && abs(clampedX - 10f) < 0.6f,
    onClick = {
      totalWire = 40
      sideX = 10f
    },
    label = { Text("40 m Wire Peak Preset (x=10m, L=20m → 200m²)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("calc_lab_preset_max40"),
  )

  LabMetricBanner(
    listOf(
      "Width × Length" to "${clampedX.roundToInt()} m × ${lengthL.roundToInt()} m",
      "Enclosed Area" to "${area.roundToInt()} m² (Max ${optArea.roundToInt()})",
      "Rate dA/dx" to String.format(Locale.US, "%+.0f m", slopeDA),
    )
  )

  LabeledLabSlider(
    label = "Pen Width Perpendicular to Wall (x)",
    valueText = "x = ${clampedX.roundToInt()} m",
    value = clampedX,
    onValueChange = { sideX = it.roundToInt().toFloat() },
    valueRange = 2f..maxAllowedX,
  )
  LabeledLabSlider(
    label = "Total Wire Mesh Budget P = 2x + L",
    valueText = "P = $totalWire m",
    value = totalWire.toFloat(),
    onValueChange = { totalWire = (it / 10f).roundToInt() * 10 },
    valueRange = 40f..80f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun KinematicsCalculusMode() {
  // Velocity v(t) = 3t^2 - 12t + 9 m/s; s(t) = t^3 - 6t^2 + 9t; a(t) = 6t - 12
  // Turning rest instants at t = 1 s (s = 4 m max) and t = 3 s (s = 0 m min, total dist = 8 m)
  var tSec by remember { mutableFloatStateOf(1.0f) }

  fun vel(t: Float) = 3f * t * t - 12f * t + 9f
  fun acc(t: Float) = 6f * t - 12f
  fun disp(t: Float) = t * t * t - 6f * t * t + 9f * t

  val vNow = vel(tSec)
  val aNow = acc(tSec)
  val sNet = disp(tSec)
  // Piecewise positive total distance covered from 0..tSec splitting at roots 1 and 3:
  val distTotal =
    when {
      tSec <= 1f -> disp(tSec)
      tSec <= 3f -> disp(1f) + abs(disp(tSec) - disp(1f))
      else -> disp(1f) + abs(disp(3f) - disp(1f)) + abs(disp(tSec) - disp(3f))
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
          fun snapT(pos: Offset) {
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val raw = ((pos.x - plotLeft) / plotW) * 4.0f
            tSec = (raw * 4f).roundToInt().coerceIn(0, 16) / 4f
          }
          detectTapGestures { snapT(it) }
        }
        .pointerInput(Unit) {
          detectDragGestures { change, _ ->
            change.consume()
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val raw = ((change.position.x - plotLeft) / plotW) * 4.0f
            tSec = (raw * 4f).roundToInt().coerceIn(0, 16) / 4f
          }
        }
        .testTag("calc_lab_kin_canvas")
  ) {
    val w = size.width
    val h = size.height
    val plotLeft = w * 0.06f
    val plotW = w * 0.52f
    val plotTop = h * 0.12f
    val plotH = h * 0.76f
    fun toPt(t: Float, v: Float): Offset =
      Offset(plotLeft + (t / 4.0f) * plotW, plotTop + ((10f - v) / 14f) * plotH)

    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    // Time axis v = 0 and Velocity axis t = 0
    drawLine(muted, toPt(0f, 0f), toPt(4.0f, 0f), strokeWidth = 1.6f)
    drawLine(muted, toPt(0f, -4f), toPt(0f, 10f), strokeWidth = 1.6f)

    // Shaded signed lobes from 0..tSec (positive lobe primary, below-axis reverse lobe errorColor)
    if (tSec > 0.01f) {
      val posLimit = tSec.coerceAtMost(1f)
      val posLobe =
        Path().apply {
          val o = toPt(0f, 0f)
          moveTo(o.x, o.y)
          for (i in 0..16) {
            val ti = posLimit * (i / 16f)
            val p = toPt(ti, vel(ti))
            lineTo(p.x, p.y)
          }
          lineTo(toPt(posLimit, 0f).x, toPt(posLimit, 0f).y)
          close()
        }
      drawPath(posLobe, primary.copy(alpha = 0.22f))

      if (tSec > 1f) {
        val negLimit = tSec.coerceAtMost(3f)
        val negLobe =
          Path().apply {
            val startP = toPt(1f, 0f)
            moveTo(startP.x, startP.y)
            for (i in 0..20) {
              val ti = 1f + (negLimit - 1f) * (i / 20f)
              val p = toPt(ti, vel(ti))
              lineTo(p.x, p.y)
            }
            lineTo(toPt(negLimit, 0f).x, toPt(negLimit, 0f).y)
            close()
          }
        drawPath(negLobe, errorColor.copy(alpha = 0.22f))
      }

      if (tSec > 3f) {
        val tailLobe =
          Path().apply {
            val startP = toPt(3f, 0f)
            moveTo(startP.x, startP.y)
            for (i in 0..16) {
              val ti = 3f + (tSec - 3f) * (i / 16f)
              val p = toPt(ti, vel(ti))
              lineTo(p.x, p.y)
            }
            lineTo(toPt(tSec, 0f).x, toPt(tSec, 0f).y)
            close()
          }
        drawPath(tailLobe, primary.copy(alpha = 0.22f))
      }
    }

    // Velocity curve v(t) = 3t^2 - 12t + 9
    val vPath =
      Path().apply {
        for (i in 0..40) {
          val ti = 4.0f * (i / 40f)
          val p = toPt(ti, vel(ti))
          if (i == 0) moveTo(p.x, p.y) else lineTo(p.x, p.y)
        }
      }
    drawPath(vPath, primary, style = Stroke(2.8f, cap = StrokeCap.Round))

    // Rest roots & current instant dot
    drawCircle(ink, 4.0f, toPt(1f, 0f))
    drawCircle(ink, 4.0f, toPt(3f, 0f))
    val pCur = toPt(tSec, vNow)
    drawCircle(errorColor, 5.5f, pCur)

    drawLabel("t=1", toPt(1f, 0f).x - 8f, toPt(1f, 0f).y - 16f, subStyle)
    drawLabel("t=3", toPt(3f, 0f).x - 8f, toPt(3f, 0f).y - 16f, subStyle)
    drawLabel("v(t)=3t²−12t+9", plotLeft + 10f, plotTop - 2f, subStyle.copy(color = primary))

    val rx = w * 0.62f
    drawLabel("t = ${String.format(Locale.US, "%.2f", tSec)} s", rx, h * 0.14f, labelStyle.copy(color = errorColor))
    drawLabel("v(t) = ${String.format(Locale.US, "%.2f", vNow)} m/s", rx, h * 0.34f, subStyle.copy(color = primary))
    drawLabel("a = dv/dt = ${String.format(Locale.US, "%+.1f", aNow)}", rx, h * 0.54f, subStyle.copy(color = secondary))
    drawLabel("Net s=${String.format(Locale.US, "%.2f", sNet)}m | Dist=${String.format(Locale.US, "%.2f", distTotal)}m", rx, h * 0.74f, subStyle)
  }

  FilterChip(
    selected = abs(tSec - 3.0f) < 0.05f,
    onClick = { tSec = 3.0f },
    label = { Text("2nd Rest Root Preset (t=3.0s: Net s=0m, Dist=8m)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("calc_lab_preset_rest3"),
  )

  LabMetricBanner(
    listOf(
      "Velocity v(t)" to String.format(Locale.US, "%.2f m/s", vNow),
      "Accel a = dv/dt" to String.format(Locale.US, "%+.1f m/s²", aNow),
      "Net s vs Dist" to "${String.format(Locale.US, "%.2f", sNet)} vs ${String.format(Locale.US, "%.2f", distTotal)} m",
    )
  )

  LabeledLabSlider(
    label = "Elapsed Time t (seconds)",
    valueText = String.format(Locale.US, "t = %.2f s", tSec),
    value = tSec,
    onValueChange = { tSec = (it * 4f).roundToInt() / 4f },
    valueRange = 0f..4.0f,
  )
}
