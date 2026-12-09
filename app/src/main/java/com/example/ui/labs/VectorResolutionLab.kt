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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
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
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ScientificText
import com.example.ui.theme.semanticColors
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class VectorLabMode {
  PARALLELOGRAM,
  RESOLUTION,
  RIVER_CROSSING,
}

/**
 * Three-mode interactive vector & force workbench for phys_02_vectors:
 * 1. Parallelogram & Equilibrant Sandbox (drag F₂ tip directly or use sliders)
 * 2. Orthogonal Resolution (live toggle between Horizontal vs Vertical reference angle)
 * 3. River Crossing Relative Velocity (Shortest Time vs Shortest Path zero-drift)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun VectorResolutionLab() {
  var mode by remember { mutableStateOf(VectorLabMode.PARALLELOGRAM) }

  // Mode 1: Parallelogram state
  var f1 by remember { mutableFloatStateOf(30f) }
  var f2 by remember { mutableFloatStateOf(40f) }
  var angleDeg by remember { mutableFloatStateOf(90f) }
  var showEquilibrant by remember { mutableStateOf(false) }

  // Mode 2: Resolution state
  var resForce by remember { mutableFloatStateOf(60f) }
  var resAngleDeg by remember { mutableFloatStateOf(30f) }
  var angleFromVertical by remember { mutableStateOf(false) }

  // Mode 3: River crossing state
  var boatSpeed by remember { mutableFloatStateOf(5f) }
  var currentSpeed by remember { mutableFloatStateOf(3f) }
  var riverWidth by remember { mutableFloatStateOf(240f) }
  var shortestPathMode by remember { mutableStateOf(false) }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outlineVariant
  val semantics = MaterialTheme.semanticColors

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      FilterChip(
        selected = mode == VectorLabMode.PARALLELOGRAM,
        onClick = { mode = VectorLabMode.PARALLELOGRAM },
        label = { Text("Parallelogram") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_mode_parallelogram"),
      )
      FilterChip(
        selected = mode == VectorLabMode.RESOLUTION,
        onClick = { mode = VectorLabMode.RESOLUTION },
        label = { Text("Resolution") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_mode_resolve"),
      )
      FilterChip(
        selected = mode == VectorLabMode.RIVER_CROSSING,
        onClick = { mode = VectorLabMode.RIVER_CROSSING },
        label = { Text("River Crossing") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_mode_river"),
      )
    }

    when (mode) {
      VectorLabMode.PARALLELOGRAM -> {
        val rad = angleDeg * PI / 180.0
        val rx = f1 + f2 * cos(rad)
        val ry = f2 * sin(rad)
        val resultant = hypot(rx, ry)
        val dirDeg = if (resultant < 1e-4) 0.0 else atan2(ry, rx) * 180.0 / PI
        val rMin = abs(f1 - f2)
        val rMax = f1 + f2

        FilterChip(
          selected = showEquilibrant,
          onClick = { showEquilibrant = !showEquilibrant },
          label = { Text(if (showEquilibrant) "Showing Equilibrant E = −R" else "Show Equilibrant (−R)") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_toggle_equilibrant"),
        )

        LabMetricBanner(
          listOf(
            "Resultant R" to String.format(Locale.US, "%.1f N", resultant),
            "Angle α to F₁" to String.format(Locale.US, "%.1f°", dirDeg),
            "Equilibrant" to String.format(Locale.US, "%.1f N (opp)", resultant),
          )
        )

        ParallelogramCanvas(
          f1 = f1,
          f2 = f2,
          angleDeg = angleDeg,
          showEquilibrant = showEquilibrant,
          onDragF2 = { newMag, newAng ->
            f2 = newMag
            angleDeg = newAng
          },
          primary = primary,
          secondary = secondary,
          resultantColor = semantics.success,
          equilibrantColor = errorColor,
          gridColor = outline,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          modifier =
            Modifier.fillMaxWidth()
              .height(205.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, outline, RoundedCornerShape(12.dp))
              .semantics {
                contentDescription =
                  "Parallelogram vector lab with F1 ${f1.roundToInt()} N, F2 ${f2.roundToInt()} N at ${angleDeg.roundToInt()} degrees, resultant ${String.format(Locale.US, "%.1f", resultant)} N"
              }
              .testTag("vec_lab_parallelogram_canvas"),
        )

        Text(
          text = "Tip: Drag the F₂ tip directly on the canvas or adjust sliders below.",
          style = MaterialTheme.typography.labelSmall,
          color = onSurfaceVariant,
        )

        LabeledLabSlider(
          label = "Force F₁ (along +x)",
          valueText = "${f1.roundToInt()} N",
          value = f1,
          onValueChange = { f1 = it.roundToInt().toFloat() },
          valueRange = 10f..60f,
        )
        LabeledLabSlider(
          label = "Force F₂ Magnitude",
          valueText = "${f2.roundToInt()} N",
          value = f2,
          onValueChange = { f2 = it.roundToInt().toFloat() },
          valueRange = 10f..60f,
        )
        LabeledLabSlider(
          label = "Angle θ Between Tails",
          valueText = "${angleDeg.roundToInt()}° (cos θ = ${String.format(Locale.US, "%+.2f", cos(rad))})",
          value = angleDeg,
          onValueChange = { angleDeg = it.roundToInt().toFloat() },
          valueRange = 0f..180f,
        )

        FormulaNoteCard(
          title = "PARALLELOGRAM COSINE CHECK",
          accent = primary,
          borderColor = outline,
        ) {
          ScientificText(
            text =
              "R = √(${f1.roundToInt()}² + ${f2.roundToInt()}² + 2(${f1.roundToInt()})(${f2.roundToInt()})cos ${angleDeg.roundToInt()}°) = ${String.format(Locale.US, "%.2f N", resultant)}",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text =
              "Valid resultant range: |F₁ − F₂| = ${rMin.roundToInt()} N (180°) ≤ R ≤ ${rMax.roundToInt()} N (0°).",
            style = MaterialTheme.typography.labelSmall,
            color = onSurfaceVariant,
          )
        }
      }

      VectorLabMode.RESOLUTION -> {
        val rad = resAngleDeg * PI / 180.0
        val fx = if (angleFromVertical) resForce * sin(rad) else resForce * cos(rad)
        val fy = if (angleFromVertical) resForce * cos(rad) else resForce * sin(rad)
        val wParallel = resForce * sin(rad)
        val wPerp = resForce * cos(rad)

        FilterChip(
          selected = angleFromVertical,
          onClick = { angleFromVertical = !angleFromVertical },
          label = {
            Text(
              if (angleFromVertical) "Angle from VERTICAL (φ)" else "Angle from HORIZONTAL (θ)",
            )
          },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_toggle_ref_axis"),
        )

        LabMetricBanner(
          listOf(
            "Horizontal Fₓ" to String.format(Locale.US, "%.1f N", fx),
            "Vertical Fᵧ" to String.format(Locale.US, "%.1f N", fy),
            "Check √(Fₓ²+Fᵧ²)" to String.format(Locale.US, "%.1f N", hypot(fx, fy)),
          )
        )

        ResolutionCanvas(
          force = resForce,
          angleDeg = resAngleDeg,
          angleFromVertical = angleFromVertical,
          primary = primary,
          secondary = secondary,
          accent = tertiary,
          gridColor = outline,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          modifier =
            Modifier.fillMaxWidth()
              .height(198.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, outline, RoundedCornerShape(12.dp))
              .semantics {
                contentDescription =
                  "Orthogonal resolution of ${resForce.roundToInt()} N at ${resAngleDeg.roundToInt()} degrees from ${if (angleFromVertical) "vertical" else "horizontal"}"
              }
              .testTag("vec_lab_resolve_canvas"),
        )

        LabeledLabSlider(
          label = "Applied Vector Magnitude F",
          valueText = "${resForce.roundToInt()} N",
          value = resForce,
          onValueChange = { resForce = it.roundToInt().toFloat() },
          valueRange = 10f..100f,
        )
        LabeledLabSlider(
          label = if (angleFromVertical) "Angle φ from VERTICAL" else "Angle θ from HORIZONTAL",
          valueText = "${resAngleDeg.roundToInt()}°",
          value = resAngleDeg,
          onValueChange = { resAngleDeg = it.roundToInt().toFloat() },
          valueRange = 0f..90f,
        )

        FormulaNoteCard(
          title = "ADJACENT = COS  •  OPPOSITE = SIN",
          accent = secondary,
          borderColor = outline,
        ) {
          if (angleFromVertical) {
            ScientificText(
              text =
                "Angle φ touches VERTICAL → Fₓ = F sin ${resAngleDeg.roundToInt()}° = ${String.format(Locale.US, "%.1f N", fx)}   |   Fᵧ = F cos ${resAngleDeg.roundToInt()}° = ${String.format(Locale.US, "%.1f N", fy)}",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
            )
          } else {
            ScientificText(
              text =
                "Angle θ touches HORIZONTAL → Fₓ = F cos ${resAngleDeg.roundToInt()}° = ${String.format(Locale.US, "%.1f N", fx)}   |   Fᵧ = F sin ${resAngleDeg.roundToInt()}° = ${String.format(Locale.US, "%.1f N", fy)}",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
            )
          }
          Text(
            text =
              "Inclined plane equivalent (weight W = ${resForce.roundToInt()} N on ${resAngleDeg.roundToInt()}° ramp): down-slope W∥ = ${String.format(Locale.US, "%.1f N", wParallel)}, normal W⊥ = ${String.format(Locale.US, "%.1f N", wPerp)}.",
            style = MaterialTheme.typography.labelSmall,
            color = onSurfaceVariant,
          )
        }
      }

      VectorLabMode.RIVER_CROSSING -> {
        val canCrossStraight = boatSpeed > currentSpeed
        val tShortest = riverWidth / boatSpeed
        val driftShortest = currentSpeed * tShortest
        val groundShortest = hypot(boatSpeed.toDouble(), currentSpeed.toDouble())
        val upstreamDeg =
          if (canCrossStraight) {
            asin((currentSpeed / boatSpeed).toDouble().coerceIn(-1.0, 1.0)) * 180.0 / PI
          } else {
            0.0
          }
        val netPerpStraight =
          if (canCrossStraight) sqrt((boatSpeed * boatSpeed - currentSpeed * currentSpeed).toDouble()) else 0.0
        val tStraight = if (canCrossStraight && netPerpStraight > 1e-4) riverWidth / netPerpStraight else 0.0

        FilterChip(
          selected = shortestPathMode,
          onClick = { shortestPathMode = !shortestPathMode },
          label = {
            Text(
              if (shortestPathMode) "Mode: Shortest Path (Zero Drift)" else "Mode: Shortest Time (Head North)",
            )
          },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("vec_lab_toggle_river_mode"),
        )

        LabMetricBanner(
          if (!shortestPathMode) {
            listOf(
              "Cross Time" to String.format(Locale.US, "%.1f s", tShortest),
              "Ground Speed" to String.format(Locale.US, "%.2f m/s", groundShortest),
              "East Drift" to String.format(Locale.US, "%.0f m", driftShortest),
            )
          } else if (canCrossStraight) {
            listOf(
              "Steer Upstream" to String.format(Locale.US, "%.1f° W", upstreamDeg),
              "Net v⊥" to String.format(Locale.US, "%.2f m/s", netPerpStraight),
              "Cross Time" to String.format(Locale.US, "%.1f s", tStraight),
            )
          } else {
            listOf(
              "Status" to "IMPOSSIBLE",
              "Reason" to "v_c ≥ v_b",
              "East Drift" to "Unavoidable",
            )
          }
        )

        RiverCrossingCanvas(
          boatSpeed = boatSpeed,
          currentSpeed = currentSpeed,
          shortestPathMode = shortestPathMode,
          canCrossStraight = canCrossStraight,
          upstreamDeg = upstreamDeg,
          waterTint = primary.copy(alpha = 0.11f),
          bankFill = surfaceVariant,
          boatColor = primary,
          currentColor = secondary,
          resultantColor = if (shortestPathMode && !canCrossStraight) errorColor else semantics.success,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          borderColor = outline,
          modifier =
            Modifier.fillMaxWidth()
              .height(196.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, outline, RoundedCornerShape(12.dp))
              .semantics {
                contentDescription =
                  "River crossing simulation with boat speed ${boatSpeed.roundToInt()} m/s and current ${currentSpeed.roundToInt()} m/s"
              }
              .testTag("vec_lab_river_canvas"),
        )

        LabeledLabSlider(
          label = "Boat Still-Water Speed (v_b)",
          valueText = String.format(Locale.US, "%.1f m/s", boatSpeed),
          value = boatSpeed,
          onValueChange = { boatSpeed = (it * 2f).roundToInt() / 2f },
          valueRange = 2f..12f,
        )
        LabeledLabSlider(
          label = "River Current Speed East (v_c)",
          valueText = String.format(Locale.US, "%.1f m/s", currentSpeed),
          value = currentSpeed,
          onValueChange = { currentSpeed = (it * 2f).roundToInt() / 2f },
          valueRange = 0f..10f,
        )
        LabeledLabSlider(
          label = "River Width (d)",
          valueText = "${riverWidth.roundToInt()} m",
          value = riverWidth,
          onValueChange = { riverWidth = (it / 20f).roundToInt() * 20f },
          valueRange = 60f..300f,
        )

        FormulaNoteCard(
          title = if (shortestPathMode) "SHORTEST PATH (ZERO DRIFT)" else "SHORTEST TIME CROSSING",
          accent = if (shortestPathMode && !canCrossStraight) errorColor else tertiary,
          borderColor = outline,
        ) {
          if (!shortestPathMode) {
            ScientificText(
              text =
                "t_min = d / v_b = ${riverWidth.roundToInt()} / ${String.format(Locale.US, "%.1f", boatSpeed)} = ${String.format(Locale.US, "%.1f s", tShortest)}   •   Drift = v_c · t_min = ${String.format(Locale.US, "%.0f m", driftShortest)} East.",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
            )
            Text(
              text = "Notice changing river current does NOT alter shortest crossing time—it only changes downstream drift!",
              style = MaterialTheme.typography.labelSmall,
              color = onSurfaceVariant,
            )
          } else if (canCrossStraight) {
            ScientificText(
              text =
                "sin θ = v_c / v_b = ${String.format(Locale.US, "%.2f", currentSpeed / boatSpeed)} ⇒ θ = ${String.format(Locale.US, "%.1f°", upstreamDeg)} W of N   •   v⊥ = √(v_b² − v_c²) = ${String.format(Locale.US, "%.2f m/s", netPerpStraight)}",
              style = MaterialTheme.typography.bodySmall,
              fontWeight = FontWeight.SemiBold,
            )
            Text(
              text =
                "Straight-across takes ${String.format(Locale.US, "%.1f s", tStraight - tShortest)} s longer than shortest-time mode because part of v_b cancels the current.",
              style = MaterialTheme.typography.labelSmall,
              color = onSurfaceVariant,
            )
          } else {
            ScientificText(
              text =
                "Since current v_c (${String.format(Locale.US, "%.1f", currentSpeed)}) ≥ boat speed v_b (${String.format(Locale.US, "%.1f", boatSpeed)}), sin θ = v_c/v_b ≥ 1 has NO valid angle. Increase v_b above v_c to cross straight across!",
              style = MaterialTheme.typography.bodySmall,
              color = errorColor,
              fontWeight = FontWeight.SemiBold,
            )
          }
        }
      }
    }
  }
}

@Composable
private fun FormulaNoteCard(
  title: String,
  accent: Color,
  borderColor: Color,
  content: @Composable () -> Unit,
) {
  Surface(
    color = MaterialTheme.colorScheme.background,
    shape = RoundedCornerShape(10.dp),
    modifier = Modifier.fillMaxWidth().border(1.dp, borderColor, RoundedCornerShape(10.dp)),
  ) {
    Column(
      modifier = Modifier.padding(10.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      Text(
        text = title,
        style = MaterialTheme.typography.labelSmall,
        color = accent,
        fontWeight = FontWeight.Bold,
      )
      content()
    }
  }
}

@Composable
private fun ParallelogramCanvas(
  f1: Float,
  f2: Float,
  angleDeg: Float,
  showEquilibrant: Boolean,
  onDragF2: (Float, Float) -> Unit,
  primary: Color,
  secondary: Color,
  resultantColor: Color,
  equilibrantColor: Color,
  gridColor: Color,
  inkColor: Color,
  mutedInk: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val captionStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp)

  fun originFor(w: Float, h: Float): Offset =
    if (showEquilibrant) Offset(w * 0.48f, h * 0.56f) else Offset(w * 0.36f, h * 0.78f)

  fun scaleFor(w: Float, h: Float): Float {
    val maxForce = 120f
    return if (showEquilibrant) {
      min(w * 0.42f, h * 0.40f) / 88f
    } else {
      min(w * 0.56f, h * 0.62f) / (maxForce * 0.78f)
    }
  }

  Canvas(
    modifier =
      modifier
        .pointerInput(showEquilibrant) {
          fun updateFromTouch(pos: Offset) {
            val origin = originFor(size.width.toFloat(), size.height.toFloat())
            val sc = scaleFor(size.width.toFloat(), size.height.toFloat())
            val dx = pos.x - origin.x
            val dy = origin.y - pos.y
            val newMag = (hypot(dx.toDouble(), dy.toDouble()).toFloat() / sc).roundToInt().coerceIn(10, 60).toFloat()
            val newAng = (atan2(dy.toDouble(), dx.toDouble()) * 180.0 / PI).roundToInt().coerceIn(0, 180).toFloat()
            onDragF2(newMag, newAng)
          }
          detectTapGestures { updateFromTouch(it) }
        }
        .pointerInput(showEquilibrant) {
          detectDragGestures { change, _ ->
            change.consume()
            val origin = originFor(size.width.toFloat(), size.height.toFloat())
            val sc = scaleFor(size.width.toFloat(), size.height.toFloat())
            val dx = change.position.x - origin.x
            val dy = origin.y - change.position.y
            val newMag = (hypot(dx.toDouble(), dy.toDouble()).toFloat() / sc).roundToInt().coerceIn(10, 60).toFloat()
            val newAng = (atan2(dy.toDouble(), dx.toDouble()) * 180.0 / PI).roundToInt().coerceIn(0, 180).toFloat()
            onDragF2(newMag, newAng)
          }
        }
  ) {
    val w = size.width
    val h = size.height
    val origin = originFor(w, h)
    val rad = angleDeg * PI / 180.0
    val sc = scaleFor(w, h)

    // Subtle axes
    drawLine(gridColor, Offset(12.dp.toPx(), origin.y), Offset(w - 12.dp.toPx(), origin.y), strokeWidth = 1.dp.toPx())
    drawLine(gridColor, Offset(origin.x, 22.dp.toPx()), Offset(origin.x, h - 12.dp.toPx()), strokeWidth = 1.dp.toPx())

    val title = textMeasurer.measure("PARALLELOGRAM LAW SANDBOX", style = captionStyle.copy(color = mutedInk, fontWeight = FontWeight.Bold))
    drawText(title, topLeft = Offset(10.dp.toPx(), 6.dp.toPx()))

    val p1 = Offset(origin.x + f1 * sc, origin.y)
    val p2 = Offset(origin.x + f2 * sc * cos(rad).toFloat(), origin.y - f2 * sc * sin(rad).toFloat())
    val pr = Offset(p1.x + (p2.x - origin.x), p2.y)
    val pe = Offset(origin.x - (pr.x - origin.x), origin.y - (pr.y - origin.y))

    clipRect(left = 4f, top = 4f, right = w - 4f, bottom = h - 4f) {
      // Dashed parallelogram completion sides
      val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
      drawLine(mutedInk.copy(alpha = 0.55f), p1, pr, strokeWidth = 1.3.dp.toPx(), pathEffect = dash)
      drawLine(mutedInk.copy(alpha = 0.55f), p2, pr, strokeWidth = 1.3.dp.toPx(), pathEffect = dash)

      // Angle arc θ between F₁ and F₂
      val arcRadius = min(28.dp.toPx(), min(f1, f2) * sc * 0.55f).coerceAtLeast(10f)
      drawArc(
        color = secondary.copy(alpha = 0.65f),
        startAngle = 0f,
        sweepAngle = -angleDeg,
        useCenter = false,
        topLeft = Offset(origin.x - arcRadius, origin.y - arcRadius),
        size = Size(arcRadius * 2f, arcRadius * 2f),
        style = Stroke(width = 1.6.dp.toPx()),
      )

      // Vectors F₁, F₂, R, and optional Equilibrant E
      drawVectorArrow(origin, p1, primary, 2.8.dp.toPx())
      drawVectorArrow(origin, p2, secondary, 2.8.dp.toPx())
      drawCircle(secondary.copy(alpha = 0.22f), radius = 11.dp.toPx(), center = p2)
      drawCircle(secondary, radius = 4.dp.toPx(), center = p2)

      if (hypot((pr.x - origin.x).toDouble(), (pr.y - origin.y).toDouble()) > 6.0) {
        drawVectorArrow(origin, pr, resultantColor, 3.2.dp.toPx())
      }
      if (showEquilibrant && hypot((pe.x - origin.x).toDouble(), (pe.y - origin.y).toDouble()) > 6.0) {
        drawVectorArrow(origin, pe, equilibrantColor, 2.5.dp.toPx(), dashed = true)
        val lblE = textMeasurer.measure("E = −R", style = labelStyle.copy(color = equilibrantColor))
        drawText(
          lblE,
          topLeft = Offset(
            (pe.x - lblE.size.width / 2f).coerceIn(6f, w - lblE.size.width - 6f),
            (pe.y + 4.dp.toPx()).coerceIn(6f, h - lblE.size.height - 4f),
          ),
        )
      }

      // Labels safely clamped inside bounds
      val lbl1 = textMeasurer.measure("F₁=${f1.roundToInt()}N", style = labelStyle.copy(color = primary))
      drawText(
        lbl1,
        topLeft = Offset(
          (p1.x - lbl1.size.width * 0.5f).coerceIn(6f, w - lbl1.size.width - 6f),
          (origin.y + 5.dp.toPx()).coerceIn(6f, h - lbl1.size.height - 4f),
        ),
      )
      val lbl2 = textMeasurer.measure("F₂=${f2.roundToInt()}N", style = labelStyle.copy(color = secondary))
      drawText(
        lbl2,
        topLeft = Offset(
          (p2.x - lbl2.size.width * 0.5f).coerceIn(6f, w - lbl2.size.width - 6f),
          (p2.y - lbl2.size.height - 7.dp.toPx()).coerceIn(20f, h - lbl2.size.height - 4f),
        ),
      )
      val rVal = hypot((f1 + f2 * cos(rad)), f2 * sin(rad))
      val lblR = textMeasurer.measure("R=${String.format(Locale.US, "%.1f", rVal)}N", style = labelStyle.copy(color = resultantColor))
      drawText(
        lblR,
        topLeft = Offset(
          (pr.x + 4.dp.toPx()).coerceIn(6f, w - lblR.size.width - 6f),
          (pr.y - lblR.size.height - 4.dp.toPx()).coerceIn(20f, h - lblR.size.height - 4f),
        ),
      )
      drawCircle(inkColor, radius = 3.5.dp.toPx(), center = origin)
    }
  }
}

@Composable
private fun ResolutionCanvas(
  force: Float,
  angleDeg: Float,
  angleFromVertical: Boolean,
  primary: Color,
  secondary: Color,
  accent: Color,
  gridColor: Color,
  inkColor: Color,
  mutedInk: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val captionStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val origin = Offset(w * 0.22f, h * 0.78f)
    val maxPx = min(w * 0.58f, h * 0.58f)
    val sc = maxPx / 100f

    val rad = angleDeg * PI / 180.0
    val fx = (if (angleFromVertical) force * sin(rad) else force * cos(rad)).toFloat()
    val fy = (if (angleFromVertical) force * cos(rad) else force * sin(rad)).toFloat()

    val tip = Offset(origin.x + fx * sc, origin.y - fy * sc)
    val xEnd = Offset(tip.x, origin.y)
    val yEnd = Offset(origin.x, tip.y)

    // Axes
    drawLine(gridColor, Offset(12.dp.toPx(), origin.y), Offset(w - 14.dp.toPx(), origin.y), strokeWidth = 1.2.dp.toPx())
    drawLine(gridColor, Offset(origin.x, 22.dp.toPx()), Offset(origin.x, h - 10.dp.toPx()), strokeWidth = 1.2.dp.toPx())

    val caption =
      textMeasurer.measure(
        if (angleFromVertical) "RESOLUTION (ANGLE MEASURED FROM VERTICAL)" else "RESOLUTION (ANGLE MEASURED FROM HORIZONTAL)",
        style = captionStyle.copy(color = mutedInk, fontWeight = FontWeight.Bold),
      )
    drawText(caption, topLeft = Offset(10.dp.toPx(), 6.dp.toPx()))

    // Dashed projection box
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 5f))
    drawLine(mutedInk.copy(alpha = 0.55f), xEnd, tip, strokeWidth = 1.2.dp.toPx(), pathEffect = dash)
    drawLine(mutedInk.copy(alpha = 0.55f), yEnd, tip, strokeWidth = 1.2.dp.toPx(), pathEffect = dash)

    // Active reference angle arc
    val arcR = (force * sc * 0.36f).coerceIn(16f, 34.dp.toPx())
    if (angleFromVertical) {
      drawArc(
        color = accent,
        startAngle = -90f,
        sweepAngle = angleDeg,
        useCenter = false,
        topLeft = Offset(origin.x - arcR, origin.y - arcR),
        size = Size(arcR * 2f, arcR * 2f),
        style = Stroke(2.dp.toPx()),
      )
    } else {
      drawArc(
        color = accent,
        startAngle = 0f,
        sweepAngle = -angleDeg,
        useCenter = false,
        topLeft = Offset(origin.x - arcR, origin.y - arcR),
        size = Size(arcR * 2f, arcR * 2f),
        style = Stroke(2.dp.toPx()),
      )
    }

    // Component arrows & diagonal resultant F
    if (fx > 0.5f) drawVectorArrow(origin, xEnd, primary, 2.7.dp.toPx())
    if (fy > 0.5f) drawVectorArrow(origin, yEnd, secondary, 2.7.dp.toPx())
    drawVectorArrow(origin, tip, accent, 3.2.dp.toPx())
    drawCircle(inkColor, radius = 3.5.dp.toPx(), center = origin)

    val lblFx = textMeasurer.measure("Fₓ = ${String.format(Locale.US, "%.1f", fx)} N", style = labelStyle.copy(color = primary))
    drawText(
      lblFx,
      topLeft = Offset(
        ((origin.x + xEnd.x) / 2f - lblFx.size.width / 2f).coerceIn(6f, w - lblFx.size.width - 6f),
        (origin.y + 5.dp.toPx()).coerceIn(6f, h - lblFx.size.height - 4f),
      ),
    )

    val lblFy = textMeasurer.measure("Fᵧ = ${String.format(Locale.US, "%.1f", fy)} N", style = labelStyle.copy(color = secondary))
    drawText(
      lblFy,
      topLeft = Offset(
        (origin.x - lblFy.size.width - 6.dp.toPx()).coerceIn(6f, w - lblFy.size.width - 6f),
        ((origin.y + yEnd.y) / 2f - lblFy.size.height / 2f).coerceIn(22f, h - lblFy.size.height - 6f),
      ),
    )

    val lblF = textMeasurer.measure("F = ${force.roundToInt()} N", style = labelStyle.copy(color = accent))
    drawText(
      lblF,
      topLeft = Offset(
        (tip.x + 6.dp.toPx()).coerceIn(6f, w - lblF.size.width - 6f),
        (tip.y - lblF.size.height - 2.dp.toPx()).coerceIn(22f, h - lblF.size.height - 6f),
      ),
    )
  }
}

@Composable
private fun RiverCrossingCanvas(
  boatSpeed: Float,
  currentSpeed: Float,
  shortestPathMode: Boolean,
  canCrossStraight: Boolean,
  upstreamDeg: Double,
  waterTint: Color,
  bankFill: Color,
  boatColor: Color,
  currentColor: Color,
  resultantColor: Color,
  inkColor: Color,
  mutedInk: Color,
  borderColor: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val captionStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val topBankBottom = h * 0.22f
    val bottomBankTop = h * 0.80f
    val riverH = bottomBankTop - topBankBottom

    // North & South riverbanks + water channel
    drawRect(bankFill, topLeft = Offset(0f, 0f), size = Size(w, topBankBottom))
    drawRect(waterTint, topLeft = Offset(0f, topBankBottom), size = Size(w, riverH))
    drawRect(bankFill, topLeft = Offset(0f, bottomBankTop), size = Size(w, h - bottomBankTop))
    drawLine(borderColor, Offset(0f, topBankBottom), Offset(w, topBankBottom), strokeWidth = 1.4.dp.toPx())
    drawLine(borderColor, Offset(0f, bottomBankTop), Offset(w, bottomBankTop), strokeWidth = 1.4.dp.toPx())

    val northLbl = textMeasurer.measure("NORTH BANK (TARGET JETTY)", style = captionStyle.copy(color = mutedInk, fontWeight = FontWeight.Bold))
    drawText(northLbl, topLeft = Offset(10.dp.toPx(), topBankBottom * 0.30f))

    val southLbl = textMeasurer.measure("SOUTH BANK (START)   •   Current → East", style = captionStyle.copy(color = mutedInk))
    drawText(southLbl, topLeft = Offset(10.dp.toPx(), bottomBankTop + (h - bottomBankTop) * 0.30f))

    // Ambient current flow arrows inside river
    if (currentSpeed > 0.1f) {
      val flowY1 = topBankBottom + riverH * 0.32f
      val flowY2 = topBankBottom + riverH * 0.68f
      for (frac in listOf(0.14f, 0.78f)) {
        val sx = w * frac
        val len = 24.dp.toPx() * (currentSpeed / 10f).coerceIn(0.35f, 1f)
        drawVectorArrow(Offset(sx, flowY1), Offset(sx + len, flowY1), currentColor.copy(alpha = 0.45f), 1.4.dp.toPx())
        drawVectorArrow(Offset(sx, flowY2), Offset(sx + len, flowY2), currentColor.copy(alpha = 0.45f), 1.4.dp.toPx())
      }
    }

    val start = Offset(w * 0.44f, bottomBankTop)
    val oppTarget = Offset(start.x, topBankBottom)
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
    drawLine(mutedInk.copy(alpha = 0.45f), start, oppTarget, strokeWidth = 1.dp.toPx(), pathEffect = dash)
    drawCircle(inkColor, radius = 4.dp.toPx(), center = oppTarget)

    clipRect(left = 4f, top = topBankBottom - 16f, right = w - 4f, bottom = bottomBankTop + 8f) {
      if (!shortestPathMode) {
        // Head straight North (v_b); current drifts East (v_c)
        val driftPx = (riverH * (currentSpeed / boatSpeed.coerceAtLeast(0.5f))).coerceAtMost(w * 0.44f)
        val land = Offset(start.x + driftPx, topBankBottom)
        drawVectorArrow(start, oppTarget, boatColor, 2.6.dp.toPx())
        if (driftPx > 6f) {
          drawVectorArrow(oppTarget, land, currentColor, 2.2.dp.toPx(), dashed = true)
        }
        drawVectorArrow(start, land, resultantColor, 3.0.dp.toPx())

        val lblB = textMeasurer.measure("v_b", style = labelStyle.copy(color = boatColor))
        drawText(lblB, topLeft = Offset(start.x - lblB.size.width - 5.dp.toPx(), topBankBottom + riverH * 0.45f))
        val lblR = textMeasurer.measure("Actual path", style = labelStyle.copy(color = resultantColor))
        drawText(
          lblR,
          topLeft = Offset(
            ((start.x + land.x) / 2f + 6.dp.toPx()).coerceIn(6f, w - lblR.size.width - 6f),
            topBankBottom + riverH * 0.46f,
          ),
        )
      } else if (canCrossStraight) {
        // Aim upstream at upstreamDeg so drift carries boat directly back to oppTarget
        val rad = upstreamDeg * PI / 180.0
        val headDx = (riverH * (sin(rad) / cos(rad).coerceAtLeast(0.25))).toFloat().coerceAtMost(w * 0.36f)
        val headingTip = Offset(start.x - headDx, topBankBottom)
        drawVectorArrow(start, headingTip, boatColor, 2.6.dp.toPx())
        if (headDx > 6f) {
          drawVectorArrow(headingTip, oppTarget, currentColor, 2.2.dp.toPx(), dashed = true)
        }
        drawVectorArrow(start, oppTarget, resultantColor, 3.1.dp.toPx())

        val lblH = textMeasurer.measure("Heading (${String.format(Locale.US, "%.0f°", upstreamDeg)} W)", style = labelStyle.copy(color = boatColor))
        drawText(
          lblH,
          topLeft = Offset(
            (headingTip.x - lblH.size.width * 0.4f).coerceIn(6f, w - lblH.size.width - 6f),
            topBankBottom + riverH * 0.48f,
          ),
        )
        val lblR = textMeasurer.measure("Zero drift", style = labelStyle.copy(color = resultantColor))
        drawText(
          lblR,
          topLeft = Offset(
            (oppTarget.x + 6.dp.toPx()).coerceIn(6f, w - lblR.size.width - 6f),
            topBankBottom + riverH * 0.36f,
          ),
        )
      } else {
        // Impossible case: v_c >= v_b
        val warn = textMeasurer.measure("v_c ≥ v_b : Cannot cancel current!", style = labelStyle.copy(color = resultantColor))
        drawText(warn, topLeft = Offset((w - warn.size.width) / 2f, topBankBottom + riverH * 0.42f))
      }
    }
    drawCircle(boatColor, radius = 4.5.dp.toPx(), center = start)
  }
}

private fun DrawScope.drawVectorArrow(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float,
  dashed: Boolean = false,
) {
  val dx = end.x - start.x
  val dy = end.y - start.y
  val len = hypot(dx.toDouble(), dy.toDouble()).toFloat()
  if (len < 1f) return
  drawLine(
    color = color,
    start = start,
    end = end,
    strokeWidth = strokeWidth,
    cap = StrokeCap.Round,
    pathEffect = if (dashed) PathEffect.dashPathEffect(floatArrayOf(9f, 6f)) else null,
  )
  val headLen = (strokeWidth * 3.4f).coerceIn(9f, min(16f, len * 0.45f))
  val angle = atan2(dy.toDouble(), dx.toDouble())
  val spread = 0.48
  val left =
    Offset(
      end.x - headLen * cos(angle - spread).toFloat(),
      end.y - headLen * sin(angle - spread).toFloat(),
    )
  val right =
    Offset(
      end.x - headLen * cos(angle + spread).toFloat(),
      end.y - headLen * sin(angle + spread).toFloat(),
    )
  drawLine(color, end, left, strokeWidth = strokeWidth * 0.85f, cap = StrokeCap.Round)
  drawLine(color, end, right, strokeWidth = strokeWidth * 0.85f, cap = StrokeCap.Round)
}
