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
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class CgLabMode(val tag: String, val label: String) {
  LINE_BISECTOR("cg_lab_mode_line", "Lines & Bisector"),
  RATIO_SECTION("cg_lab_mode_ratio", "Section Ratio m:n"),
  CIRCLE_TANGENT("cg_lab_mode_circle", "Circle & Tangent"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 12:
 * 1. Line Geometry & Perpendicular Bisector (interactive A/B touch grid, slope, midpoint & 90° bisector)
 * 2. Internal Section Ratio m:n & Centroid Split (cross-weights nA + mB vs midpoint)
 * 3. Circle Centre-Radius, Expanded Form & Boundary Tangent/Normal Explorer
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun CoordinateGeomLab() {
  var mode by remember { mutableStateOf(CgLabMode.LINE_BISECTOR) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      CgLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      CgLabMode.LINE_BISECTOR -> LineBisectorMode()
      CgLabMode.RATIO_SECTION -> RatioSectionMode()
      CgLabMode.CIRCLE_TANGENT -> CircleTangentMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun LineBisectorMode() {
  var x1 by remember { mutableFloatStateOf(-1f) }
  var y1 by remember { mutableFloatStateOf(5f) }
  var x2 by remember { mutableFloatStateOf(5f) }
  var y2 by remember { mutableFloatStateOf(1f) }

  val dx = x2 - x1
  val dy = y2 - y1
  val midX = (x1 + x2) / 2f
  val midY = (y1 + y2) / 2f
  val dist = sqrt(dx * dx + dy * dy)
  val mStr = if (abs(dx) < 0.05f) "Undef" else String.format(Locale.US, "%.2f", dy / dx)
  val perpStr =
    when {
      abs(dx) < 0.05f -> "0.00"
      abs(dy) < 0.05f -> "Undef"
      else -> String.format(Locale.US, "%.2f", -dx / dy)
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
          fun snapB(pos: Offset) {
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val plotTop = size.height * 0.10f
            val plotH = size.height * 0.80f
            x2 = (((pos.x - plotLeft) / plotW) * 12f - 4f).roundToInt().coerceIn(-3, 7).toFloat()
            y2 = (7f - ((pos.y - plotTop) / plotH) * 12f).roundToInt().coerceIn(-4, 6).toFloat()
          }
          detectTapGestures { snapB(it) }
        }
        .pointerInput(Unit) {
          detectDragGestures { change, _ ->
            change.consume()
            val plotLeft = size.width * 0.06f
            val plotW = size.width * 0.52f
            val plotTop = size.height * 0.10f
            val plotH = size.height * 0.80f
            x2 = (((change.position.x - plotLeft) / plotW) * 12f - 4f).roundToInt().coerceIn(-3, 7).toFloat()
            y2 = (7f - ((change.position.y - plotTop) / plotH) * 12f).roundToInt().coerceIn(-4, 6).toFloat()
          }
        }
        .testTag("cg_lab_line_canvas")
  ) {
    val w = size.width
    val h = size.height
    val plotLeft = w * 0.06f
    val plotW = w * 0.52f
    val plotTop = h * 0.10f
    val plotH = h * 0.80f
    fun toPt(x: Float, y: Float): Offset =
      Offset(plotLeft + ((x + 4f) / 12f) * plotW, plotTop + ((7f - y) / 12f) * plotH)

    val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    drawLine(muted, toPt(-4f, 0f), toPt(8f, 0f), strokeWidth = 1.6f)
    drawLine(muted, toPt(0f, -5f), toPt(0f, 7f), strokeWidth = 1.6f)

    val pA = toPt(x1, y1)
    val pB = toPt(x2, y2)
    val pM = toPt(midX, midY)

    // Rise/Run guide & segment AB
    drawLine(outline, pA, Offset(pB.x, pA.y), strokeWidth = 1.4f, pathEffect = dashed)
    drawLine(outline, Offset(pB.x, pA.y), pB, strokeWidth = 1.4f, pathEffect = dashed)
    drawLine(primary, pA, pB, strokeWidth = 3.2f, cap = StrokeCap.Round)

    // Perpendicular bisector direction in screen coords
    val segLenPx = hypot((pB.x - pA.x).toDouble(), (pB.y - pA.y).toDouble()).toFloat().coerceAtLeast(1f)
    val ux = -(pB.y - pA.y) / segLenPx
    val uy = (pB.x - pA.x) / segLenPx
    drawLine(
      errorColor,
      Offset(pM.x - ux * 54f, pM.y - uy * 54f),
      Offset(pM.x + ux * 54f, pM.y + uy * 54f),
      strokeWidth = 2.4f,
      pathEffect = dashed,
    )

    drawCircle(primary, 5.5f, pA)
    drawCircle(secondary, 6f, pB)
    drawCircle(errorColor, 4.8f, pM)

    drawLabel("A", pA.x - 12f, pA.y - 16f, labelStyle.copy(color = primary))
    drawLabel("B", pB.x + 6f, pB.y - 10f, labelStyle.copy(color = secondary))
    drawLabel("M", pM.x + 5f, pM.y + 3f, labelStyle.copy(color = errorColor))

    val rx = w * 0.62f
    drawLabel("Midpoint M(${String.format(Locale.US, "%.1f", midX)}, ${String.format(Locale.US, "%.1f", midY)})", rx, h * 0.14f, labelStyle.copy(color = errorColor))
    drawLabel("Slope m_AB = $mStr", rx, h * 0.34f, subStyle.copy(color = primary))
    drawLabel("Perp m⊥ = $perpStr", rx, h * 0.54f, subStyle.copy(color = secondary))
    drawLabel("|AB| = ${String.format(Locale.US, "%.2f", dist)}", rx, h * 0.74f, labelStyle)
  }

  Text(
    "Tip: Tap or drag on the grid to move B, or load the perpendicular bisector preset.",
    style = MaterialTheme.typography.labelSmall,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  FilterChip(
    selected = x1.roundToInt() == -1 && y1.roundToInt() == 5 && x2.roundToInt() == 5 && y2.roundToInt() == 1,
    onClick = {
      x1 = -1f
      y1 = 5f
      x2 = 5f
      y2 = 1f
    },
    label = { Text("Bisector Preset A(−1,5) → B(5,1)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("cg_lab_preset_bisector"),
  )

  LabMetricBanner(
    listOf(
      "Slope m" to mStr,
      "Perp m⊥" to perpStr,
      "Distance" to String.format(Locale.US, "%.2f", dist),
    )
  )

  LabeledLabSlider(label = "Endpoint B Horizontal x₂", valueText = "x₂ = ${x2.roundToInt()}", value = x2, onValueChange = { x2 = it.roundToInt().toFloat() }, valueRange = -3f..7f)
  LabeledLabSlider(label = "Endpoint B Vertical y₂", valueText = "y₂ = ${y2.roundToInt()}", value = y2, onValueChange = { y2 = it.roundToInt().toFloat() }, valueRange = -4f..6f)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RatioSectionMode() {
  var mPart by remember { mutableIntStateOf(2) }
  var nPart by remember { mutableIntStateOf(3) }

  // Fixed endpoints A(-2, 5) to B(8, -5)
  val ax = -2f
  val ay = 5f
  val bx = 8f
  val by = -5f
  val sum = (mPart + nPart).toFloat()
  val px = (nPart * ax + mPart * bx) / sum
  val py = (nPart * ay + mPart * by) / sum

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
        .testTag("cg_lab_ratio_canvas")
  ) {
    val w = size.width
    val h = size.height
    val plotLeft = w * 0.06f
    val plotW = w * 0.52f
    val plotTop = h * 0.12f
    val plotH = h * 0.76f
    fun toPt(x: Float, y: Float): Offset =
      Offset(plotLeft + ((x + 4f) / 14f) * plotW, plotTop + ((7f - y) / 14f) * plotH)

    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    drawLine(muted, toPt(-4f, 0f), toPt(10f, 0f), strokeWidth = 1.6f)
    drawLine(muted, toPt(0f, -7f), toPt(0f, 7f), strokeWidth = 1.6f)

    val pA = toPt(ax, ay)
    val pB = toPt(bx, by)
    val pP = toPt(px, py)
    val pMid = toPt((ax + bx) / 2f, (ay + by) / 2f)

    drawLine(primary, pA, pP, strokeWidth = 3.6f, cap = StrokeCap.Round)
    drawLine(secondary, pP, pB, strokeWidth = 3.6f, cap = StrokeCap.Round)
    drawCircle(ink, 4.5f, pA)
    drawCircle(ink, 4.5f, pB)
    drawCircle(muted, 4f, pMid)
    drawCircle(errorColor, 6.5f, pP)

    drawLabel("A(-2,5)", pA.x - 10f, pA.y - 16f, subStyle.copy(color = primary))
    drawLabel("B(8,-5)", pB.x - 16f, pB.y + 4f, subStyle.copy(color = secondary))
    drawLabel("P", pP.x + 8f, pP.y - 10f, labelStyle.copy(color = errorColor))

    val rx = w * 0.61f
    drawLabel("Ratio AP:PB = $mPart:$nPart", rx, h * 0.14f, labelStyle.copy(color = primary))
    drawLabel("P = (${String.format(Locale.US, "%.1f", px)}, ${String.format(Locale.US, "%.1f", py)})", rx, h * 0.34f, labelStyle.copy(color = errorColor))
    drawLabel("Cross: ($nPart·A + $mPart·B)/${mPart + nPart}", rx, h * 0.56f, subStyle)
    drawLabel("Midpoint (1:1) = (3, 0)", rx, h * 0.74f, subStyle.copy(color = secondary))
  }

  FilterChip(
    selected = mPart == 2 && nPart == 3,
    onClick = {
      mPart = 2
      nPart = 3
    },
    label = { Text("2 : 3 Cross-Weight Preset → P(2, 1)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("cg_lab_preset_2to3"),
  )

  LabMetricBanner(
    listOf(
      "Division Point P" to "(${String.format(Locale.US, "%.1f", px)}, ${String.format(Locale.US, "%.1f", py)})",
      "Ratio m : n" to "$mPart : $nPart",
      "Weight on A / B" to "n=$nPart on A, m=$mPart on B",
    )
  )

  LabeledLabSlider(label = "Left Segment Share m (pulls toward B)", valueText = "m = $mPart", value = mPart.toFloat(), onValueChange = { mPart = it.roundToInt() }, valueRange = 1f..5f)
  LabeledLabSlider(label = "Right Segment Share n (pulls toward A)", valueText = "n = $nPart", value = nPart.toFloat(), onValueChange = { nPart = it.roundToInt() }, valueRange = 1f..5f)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun CircleTangentMode() {
  var centerA by remember { mutableIntStateOf(2) }
  var centerB by remember { mutableIntStateOf(-1) }
  var radius by remember { mutableIntStateOf(5) }
  var thetaDeg by remember { mutableIntStateOf(53) } // ~ (5,3) for C(2,-1), r=5

  val rad = thetaDeg * PI / 180.0
  val px = centerA + radius * cos(rad)
  val py = centerB + radius * sin(rad)
  val cConst = centerA * centerA + centerB * centerB - radius * radius

  val mRadiusDx = px - centerA
  val mRadiusDy = py - centerB
  val mNormStr = if (abs(mRadiusDx) < 0.05) "Undef" else String.format(Locale.US, "%.2f", mRadiusDy / mRadiusDx)
  val mTanStr = if (abs(mRadiusDy) < 0.05) "Undef" else String.format(Locale.US, "%.2f", -mRadiusDx / mRadiusDy)

  // External test point Q(10, 3) comparison
  val qx = 8
  val qy = 5
  val cqSq = (qx - centerA) * (qx - centerA) + (qy - centerB) * (qy - centerB)
  val rSq = radius * radius
  val qStatus =
    when {
      cqSq < rSq -> "Inside ($cqSq < $rSq)"
      cqSq == rSq -> "On Circle ($cqSq = $rSq)"
      else -> "Outside, L=${String.format(Locale.US, "%.1f", sqrt((cqSq - rSq).toDouble()))}"
    }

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
        .testTag("cg_lab_circle_canvas")
  ) {
    val w = size.width
    val h = size.height
    val plotLeft = w * 0.06f
    val plotW = w * 0.52f
    val plotTop = h * 0.08f
    val plotH = h * 0.84f
    fun toPt(x: Float, y: Float): Offset =
      Offset(plotLeft + ((x + 6f) / 16f) * plotW, plotTop + ((8f - y) / 16f) * plotH)

    val dashed = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    drawLine(muted, toPt(-6f, 0f), toPt(10f, 0f), strokeWidth = 1.6f)
    drawLine(muted, toPt(0f, -8f), toPt(0f, 8f), strokeWidth = 1.6f)

    val pC = toPt(centerA.toFloat(), centerB.toFloat())
    val pEdge = toPt(centerA.toFloat() + radius.toFloat(), centerB.toFloat())
    val rPx = abs(pEdge.x - pC.x)

    drawCircle(primary.copy(alpha = 0.10f), radius = rPx, center = pC)
    drawCircle(primary, radius = rPx, center = pC, style = Stroke(2.6f))

    val pTouch = toPt(px.toFloat(), py.toFloat())
    drawLine(secondary, pC, pTouch, strokeWidth = 2.6f, pathEffect = dashed)

    val tDirX = -sin(rad).toFloat()
    val tDirY = -cos(rad).toFloat() // screen y flipped vs math +y
    drawLine(
      errorColor,
      Offset(pTouch.x - tDirX * 48f, pTouch.y - tDirY * 48f),
      Offset(pTouch.x + tDirX * 48f, pTouch.y + tDirY * 48f),
      strokeWidth = 3.0f,
    )

    drawCircle(ink, 4.5f, pC)
    drawCircle(errorColor, 5f, pTouch)
    drawCircle(secondary, 4.2f, toPt(qx.toFloat(), qy.toFloat()))

    drawLabel("C($centerA,$centerB)", pC.x - 16f, pC.y + 4f, labelStyle.copy(color = primary))
    drawLabel("P", pTouch.x + 6f, pTouch.y - 14f, labelStyle.copy(color = errorColor))
    drawLabel("Q(8,5)", toPt(qx.toFloat(), qy.toFloat()).x - 14f, toPt(qx.toFloat(), qy.toFloat()).y - 16f, subStyle.copy(color = secondary))

    val rx = w * 0.61f
    drawLabel("(x−$centerA)²+(y−$centerB)²=${radius * radius}", rx, h * 0.12f, labelStyle.copy(color = primary))
    drawLabel("g=${-centerA}, f=${-centerB}, c=$cConst", rx, h * 0.34f, subStyle)
    drawLabel("m_norm=$mNormStr, m_tan=$mTanStr", rx, h * 0.54f, subStyle.copy(color = errorColor))
    drawLabel("Q(8,5): $qStatus", rx, h * 0.74f, subStyle.copy(color = secondary))
  }

  FilterChip(
    selected = centerA == 2 && centerB == -1 && radius == 5 && thetaDeg == 53,
    onClick = {
      centerA = 2
      centerB = -1
      radius = 5
      thetaDeg = 53
    },
    label = { Text("3-4-5 Circle Preset C(2, −1), r = 5, P ≈ (5, 3)") },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("cg_lab_preset_circle345"),
  )

  LabMetricBanner(
    listOf(
      "Normal Slope" to mNormStr,
      "Tangent Slope" to mTanStr,
      "Test Q(8,5)" to qStatus,
    )
  )

  ScientificText(
    "Expanded General Form: x² + y² ${if (-2 * centerA >= 0) "+ ${-2 * centerA}" else "− ${2 * centerA}"}x ${if (-2 * centerB >= 0) "+ ${-2 * centerB}" else "− ${2 * centerB}"}y ${if (cConst >= 0) "+ $cConst" else "− ${abs(cConst)}"} = 0",
    style = MaterialTheme.typography.bodySmall,
  )

  LabeledLabSlider(label = "Circle Radius r", valueText = "r = $radius", value = radius.toFloat(), onValueChange = { radius = it.roundToInt() }, valueRange = 2f..6f)
  LabeledLabSlider(label = "Boundary Touch Angle θ", valueText = "$thetaDeg°", value = thetaDeg.toFloat(), onValueChange = { thetaDeg = it.roundToInt() }, valueRange = 0f..355f)
}
