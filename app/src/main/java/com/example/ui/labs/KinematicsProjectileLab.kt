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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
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
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class KinematicsLabMode {
  PROJECTILE,
  VT_TRAPEZIUM,
  CLIFF_DROP,
}

/**
 * Three-mode interactive Kinematics & Projectile Virtual Lab for phys_03_kinematics:
 * 1. Oblique Projectile Launcher (with complementary angle 90° − θ overlay & peak speed marker)
 * 2. Three-Stage Velocity-Time (v–t) Trapezium (live slope & shaded area calculator)
 * 3. Horizontal Cliff Launch vs Simultaneous Free Fall (strobe-dot proof of independent axes)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun KinematicsProjectileLab() {
  var mode by remember { mutableStateOf(KinematicsLabMode.PROJECTILE) }

  // Mode 1: Oblique projectile
  var speed by remember { mutableFloatStateOf(30f) }
  var angleDeg by remember { mutableFloatStateOf(30f) }
  var gravity by remember { mutableFloatStateOf(10f) }
  var showComplement by remember { mutableStateOf(true) }

  // Mode 2: Velocity-time trapezium
  var vMax by remember { mutableFloatStateOf(20f) }
  var tAccel by remember { mutableFloatStateOf(4f) }
  var tCruise by remember { mutableFloatStateOf(6f) }
  var tBrake by remember { mutableFloatStateOf(5f) }

  // Mode 3: Horizontal cliff drop
  var cliffHeight by remember { mutableFloatStateOf(45f) }
  var cliffSpeed by remember { mutableFloatStateOf(20f) }
  var cliffGravity by remember { mutableFloatStateOf(10f) }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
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
        selected = mode == KinematicsLabMode.PROJECTILE,
        onClick = { mode = KinematicsLabMode.PROJECTILE },
        label = { Text("Projectile") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("kin_lab_mode_projectile"),
      )
      FilterChip(
        selected = mode == KinematicsLabMode.VT_TRAPEZIUM,
        onClick = { mode = KinematicsLabMode.VT_TRAPEZIUM },
        label = { Text("v–t Graph") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("kin_lab_mode_vt_graph"),
      )
      FilterChip(
        selected = mode == KinematicsLabMode.CLIFF_DROP,
        onClick = { mode = KinematicsLabMode.CLIFF_DROP },
        label = { Text("Cliff Drop") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("kin_lab_mode_cliff"),
      )
    }

    when (mode) {
      KinematicsLabMode.PROJECTILE -> {
        val rad = angleDeg * PI / 180.0
        val ux = speed * cos(rad)
        val uy = speed * sin(rad)
        val flightTime = (2.0 * uy) / gravity
        val maxHeight = (uy * uy) / (2.0 * gravity)
        val range = (speed * speed * sin(2.0 * rad)) / gravity
        val compAngle = 90f - angleDeg
        val compRad = compAngle * PI / 180.0
        val compHeight = (speed * sin(compRad) * speed * sin(compRad)) / (2.0 * gravity)
        val compTime = (2.0 * speed * sin(compRad)) / gravity

        FilterChip(
          selected = showComplement,
          onClick = { showComplement = !showComplement },
          label = {
            Text(
              if (showComplement) "Comparing ${angleDeg.roundToInt()}° & ${compAngle.roundToInt()}°" else "Compare (90° − θ) Equal Range",
            )
          },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("kin_lab_toggle_complement"),
        )

        LabMetricBanner(
          listOf(
            "Max Height H" to String.format(Locale.US, "%.1f m", maxHeight),
            "Range R" to String.format(Locale.US, "%.1f m", range),
            "Time T" to String.format(Locale.US, "%.2f s", flightTime),
          )
        )

        ObliqueProjectileCanvas(
          speed = speed,
          angleDeg = angleDeg,
          gravity = gravity,
          showComplement = showComplement,
          onAim = { newU, newAng ->
            speed = newU
            angleDeg = newAng
          },
          primary = primary,
          complementColor = secondary,
          peakColor = semantics.success,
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
                  "Projectile trajectory at ${speed.roundToInt()} m/s and ${angleDeg.roundToInt()} degrees, range ${String.format(Locale.US, "%.1f", range)} metres"
              }
              .testTag("kin_lab_projectile_canvas"),
        )

        Text(
          text = "Tip: Drag on the canvas to aim launch speed & angle, or use sliders below.",
          style = MaterialTheme.typography.labelSmall,
          color = onSurfaceVariant,
        )

        LabeledLabSlider(
          label = "Initial Launch Speed u",
          valueText = "${speed.roundToInt()} m/s",
          value = speed,
          onValueChange = { speed = it.roundToInt().toFloat() },
          valueRange = 10f..60f,
        )
        LabeledLabSlider(
          label = "Projection Angle θ",
          valueText = "${angleDeg.roundToInt()}° (uₓ=${String.format(Locale.US, "%.1f", ux)}, uᵧ=${String.format(Locale.US, "%.1f", uy)})",
          value = angleDeg,
          onValueChange = { angleDeg = it.roundToInt().toFloat() },
          valueRange = 10f..80f,
        )
        LabeledLabSlider(
          label = "Gravity g (Earth ≈ 9.8–10, Moon ≈ 1.6)",
          valueText = String.format(Locale.US, "%.1f m/s²", gravity),
          value = gravity,
          onValueChange = { gravity = (it * 10f).roundToInt() / 10f },
          valueRange = 1.6f..12.0f,
        )

        KinematicsNoteCard(title = "PEAK & RANGE DIAGNOSTICS", accent = primary, borderColor = outline) {
          ScientificText(
            text =
              "Peak speed v_peak = u cos ${angleDeg.roundToInt()}° = ${String.format(Locale.US, "%.1f m/s", ux)} (NOT zero!)   •   Ratio R / H = ${if (maxHeight > 1e-3) String.format(Locale.US, "%.2f", range / maxHeight) else "—"}",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
          )
          if (showComplement && abs(angleDeg - 45f) > 0.5f) {
            Text(
              text =
                "Complementary ${compAngle.roundToInt()}° hits the EXACT same range (${String.format(Locale.US, "%.1f m", range)}) with H = ${String.format(Locale.US, "%.1f m", compHeight)} and T = ${String.format(Locale.US, "%.2f s", compTime)}.",
              style = MaterialTheme.typography.labelSmall,
              color = onSurfaceVariant,
            )
          } else {
            Text(
              text = "At θ = 45°, horizontal range peaks at R_max = u²/g = 4H!",
              style = MaterialTheme.typography.labelSmall,
              color = onSurfaceVariant,
            )
          }
        }
      }

      KinematicsLabMode.VT_TRAPEZIUM -> {
        val accel = vMax / tAccel
        val decel = vMax / tBrake
        val s1 = 0.5f * tAccel * vMax
        val s2 = tCruise * vMax
        val s3 = 0.5f * tBrake * vMax
        val totalT = tAccel + tCruise + tBrake
        val totalS = s1 + s2 + s3
        val avgSpeed = totalS / totalT

        LabMetricBanner(
          listOf(
            "Accel (+a)" to String.format(Locale.US, "%.2f m/s²", accel),
            "Retard. (d)" to String.format(Locale.US, "%.2f m/s²", decel),
            "Total Dist." to String.format(Locale.US, "%.0f m", totalS),
          )
        )

        VelocityTimeTrapeziumCanvas(
          vMax = vMax,
          tAccel = tAccel,
          tCruise = tCruise,
          tBrake = tBrake,
          accelColor = primary,
          cruiseColor = semantics.success,
          brakeColor = tertiary,
          gridColor = outline,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          modifier =
            Modifier.fillMaxWidth()
              .height(200.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, outline, RoundedCornerShape(12.dp))
              .semantics {
                contentDescription =
                  "Velocity-time trapezium graph with peak ${vMax.roundToInt()} m/s and total distance ${totalS.roundToInt()} metres"
              }
              .testTag("kin_lab_vt_canvas"),
        )

        LabeledLabSlider(
          label = "Peak Cruise Velocity v_max",
          valueText = "${vMax.roundToInt()} m/s",
          value = vMax,
          onValueChange = { vMax = it.roundToInt().toFloat() },
          valueRange = 5f..40f,
        )
        LabeledLabSlider(
          label = "Acceleration Time t₁",
          valueText = "${tAccel.roundToInt()} s (s₁ = ${s1.roundToInt()} m)",
          value = tAccel,
          onValueChange = { tAccel = it.roundToInt().toFloat() },
          valueRange = 2f..12f,
        )
        LabeledLabSlider(
          label = "Constant-Velocity Cruise t₂",
          valueText = "${tCruise.roundToInt()} s (s₂ = ${s2.roundToInt()} m)",
          value = tCruise,
          onValueChange = { tCruise = it.roundToInt().toFloat() },
          valueRange = 0f..16f,
        )
        LabeledLabSlider(
          label = "Uniform Braking Time t₃",
          valueText = "${tBrake.roundToInt()} s (s₃ = ${s3.roundToInt()} m)",
          value = tBrake,
          onValueChange = { tBrake = it.roundToInt().toFloat() },
          valueRange = 2f..12f,
        )

        KinematicsNoteCard(title = "TRAPEZIUM AREA FORMULA", accent = semantics.success, borderColor = outline) {
          ScientificText(
            text =
              "s = ½(${tCruise.roundToInt()} + ${totalT.roundToInt()}) × ${vMax.roundToInt()} = ${String.format(Locale.US, "%.1f m", totalS)}   •   Avg Speed = ${String.format(Locale.US, "%.1f m/s", avgSpeed)}",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text = "Pieces: ${s1.roundToInt()} m (triangle) + ${s2.roundToInt()} m (rectangle) + ${s3.roundToInt()} m (triangle) = ${totalS.roundToInt()} m.",
            style = MaterialTheme.typography.labelSmall,
            color = onSurfaceVariant,
          )
        }
      }

      KinematicsLabMode.CLIFF_DROP -> {
        val fallTime = sqrt((2.0 * cliffHeight) / cliffGravity)
        val range = cliffSpeed * fallTime
        val vyImpact = cliffGravity * fallTime
        val vImpact = hypot(cliffSpeed.toDouble(), vyImpact)

        LabMetricBanner(
          listOf(
            "Fall Time t" to String.format(Locale.US, "%.2f s", fallTime),
            "Horiz. Range" to String.format(Locale.US, "%.1f m", range),
            "Impact Speed" to String.format(Locale.US, "%.1f m/s", vImpact),
          )
        )

        CliffDropStrobeCanvas(
          cliffHeight = cliffHeight,
          cliffSpeed = cliffSpeed,
          fallTime = fallTime,
          range = range,
          cliffFill = surfaceVariant,
          dropColor = secondary,
          launchColor = primary,
          guideColor = outline,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          modifier =
            Modifier.fillMaxWidth()
              .height(200.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, outline, RoundedCornerShape(12.dp))
              .semantics {
                contentDescription =
                  "Simultaneous free-fall and horizontal cliff projection from ${cliffHeight.roundToInt()} metres at ${cliffSpeed.roundToInt()} m/s"
              }
              .testTag("kin_lab_cliff_canvas"),
        )

        LabeledLabSlider(
          label = "Cliff / Release Height h",
          valueText = "${cliffHeight.roundToInt()} m",
          value = cliffHeight,
          onValueChange = { cliffHeight = (it / 5f).roundToInt() * 5f },
          valueRange = 5f..125f,
        )
        LabeledLabSlider(
          label = "Horizontal Launch Speed uₓ",
          valueText = "${cliffSpeed.roundToInt()} m/s",
          value = cliffSpeed,
          onValueChange = { cliffSpeed = it.roundToInt().toFloat() },
          valueRange = 5f..50f,
        )
        LabeledLabSlider(
          label = "Gravitational Acceleration g",
          valueText = String.format(Locale.US, "%.1f m/s²", cliffGravity),
          value = cliffGravity,
          onValueChange = { cliffGravity = (it * 10f).roundToInt() / 10f },
          valueRange = 1.6f..12.0f,
        )

        KinematicsNoteCard(title = "INDEPENDENCE OF VERTICAL & HORIZONTAL AXES", accent = secondary, borderColor = outline) {
          ScientificText(
            text =
              "Both balls land at t = √(2h/g) = ${String.format(Locale.US, "%.2f s", fallTime)}! Notice the horizontal dashed strobe lines align at every equal time slice.",
            style = MaterialTheme.typography.bodySmall,
            fontWeight = FontWeight.SemiBold,
          )
          Text(
            text =
              "Slide uₓ back and forth: range R = uₓ·t changes, while fall time t stays completely unchanged!",
            style = MaterialTheme.typography.labelSmall,
            color = onSurfaceVariant,
          )
        }
      }
    }
  }
}

@Composable
private fun KinematicsNoteCard(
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
    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
      Text(title, style = MaterialTheme.typography.labelSmall, color = accent, fontWeight = FontWeight.Bold)
      content()
    }
  }
}

@Composable
private fun ObliqueProjectileCanvas(
  speed: Float,
  angleDeg: Float,
  gravity: Float,
  showComplement: Boolean,
  onAim: (Float, Float) -> Unit,
  primary: Color,
  complementColor: Color,
  peakColor: Color,
  gridColor: Color,
  inkColor: Color,
  mutedInk: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

  Canvas(
    modifier =
      modifier
        .pointerInput(Unit) {
          fun applyAim(pos: Offset) {
            val padX = 24f
            val xFrac = ((pos.x - padX) / (size.width - 2 * padX).coerceAtLeast(1f)).coerceIn(0f, 1f)
            val yFrac = ((size.height * 0.84f - pos.y) / (size.height * 0.68f).coerceAtLeast(1f)).coerceIn(0f, 1f)
            val newSpeed = (10f + xFrac * 50f).roundToInt().coerceIn(10, 60).toFloat()
            val newAng = (10f + yFrac * 70f).roundToInt().coerceIn(10, 80).toFloat()
            onAim(newSpeed, newAng)
          }
          detectTapGestures { applyAim(it) }
        }
        .pointerInput(Unit) {
          detectDragGestures { change, _ ->
            change.consume()
            val padX = 24f
            val xFrac = ((change.position.x - padX) / (size.width - 2 * padX).coerceAtLeast(1f)).coerceIn(0f, 1f)
            val yFrac = ((size.height * 0.84f - change.position.y) / (size.height * 0.68f).coerceAtLeast(1f)).coerceIn(0f, 1f)
            val newSpeed = (10f + xFrac * 50f).roundToInt().coerceIn(10, 60).toFloat()
            val newAng = (10f + yFrac * 70f).roundToInt().coerceIn(10, 80).toFloat()
            onAim(newSpeed, newAng)
          }
        }
  ) {
    val w = size.width
    val h = size.height
    val originX = w * 0.08f
    val rightX = w * 0.94f
    val groundY = h * 0.83f
    val topPadY = h * 0.16f
    val usableW = (rightX - originX).coerceAtLeast(20f)
    val usableH = (groundY - topPadY).coerceAtLeast(20f)

    // Header & ground line
    val title = textMeasurer.measure("OBLIQUE PROJECTILE BENCH (VACUUM)", style = labelStyle.copy(color = mutedInk))
    drawText(title, topLeft = Offset(originX, 6.dp.toPx()))
    drawLine(gridColor, Offset(originX - 8.dp.toPx(), groundY), Offset(rightX + 4.dp.toPx(), groundY), strokeWidth = 2.dp.toPx())
    drawLine(gridColor, Offset(originX, topPadY), Offset(originX, groundY), strokeWidth = 1.2.dp.toPx())

    val rad = angleDeg * PI / 180.0
    val range = (speed * speed * sin(2.0 * rad)) / gravity
    val maxH = (speed * sin(rad) * speed * sin(rad)) / (2.0 * gravity)
    val compAngle = 90f - angleDeg
    val compRad = compAngle * PI / 180.0
    val compH = (speed * sin(compRad) * speed * sin(compRad)) / (2.0 * gravity)

    // Dynamic auto-scaling viewport so every trajectory (even on Moon g=1.6!) fits cleanly inside canvas
    val maxPlotX = max(range.toFloat() * 1.12f, 25f)
    val maxPlotY = max((if (showComplement) max(maxH, compH) else maxH).toFloat() * 1.22f, 10f)
    val sx = usableW / maxPlotX
    val sy = usableH / maxPlotY

    clipRect(left = originX - 6f, top = topPadY - 12f, right = rightX + 10f, bottom = groundY + 24f) {
      // Optional complementary angle (90° − θ) dashed trajectory
      if (showComplement && abs(angleDeg - 45f) > 0.5f) {
        val compT = (2.0 * speed * sin(compRad)) / gravity
        val compPath =
          Path().apply {
            moveTo(originX, groundY)
            for (i in 1..48) {
              val t = compT * i / 48.0
              val x = originX + (speed * cos(compRad) * t).toFloat() * sx
              val y = groundY - (speed * sin(compRad) * t - 0.5 * gravity * t * t).toFloat().coerceAtLeast(0f) * sy
              lineTo(x, y)
            }
          }
        drawPath(
          compPath,
          complementColor.copy(alpha = 0.72f),
          style = Stroke(width = 2.1.dp.toPx(), pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 7f))),
        )
        val cPeakX = originX + (range * 0.5).toFloat() * sx
        val cPeakY = groundY - compH.toFloat() * sy
        val cLbl = textMeasurer.measure("${compAngle.roundToInt()}° (H=${String.format(Locale.US, "%.0f", compH)}m)", style = labelStyle.copy(color = complementColor))
        drawText(
          cLbl,
          topLeft = Offset(
            (cPeakX - cLbl.size.width / 2f).coerceIn(originX, w - cLbl.size.width - 4f),
            (cPeakY - cLbl.size.height - 2.dp.toPx()).coerceIn(topPadY - 4f, groundY - cLbl.size.height - 4f),
          ),
        )
      }

      // Main trajectory
      val tFlight = (2.0 * speed * sin(rad)) / gravity
      val mainPath =
        Path().apply {
          moveTo(originX, groundY)
          for (i in 1..48) {
            val t = tFlight * i / 48.0
            val x = originX + (speed * cos(rad) * t).toFloat() * sx
            val y = groundY - (speed * sin(rad) * t - 0.5 * gravity * t * t).toFloat().coerceAtLeast(0f) * sy
            lineTo(x, y)
          }
        }
      drawPath(mainPath, primary, style = Stroke(width = 3.dp.toPx(), cap = StrokeCap.Round))

      // Peak marker + horizontal velocity indicator u cos θ
      val peakX = originX + (range * 0.5).toFloat() * sx
      val peakY = groundY - maxH.toFloat() * sy
      drawLine(
        peakColor.copy(alpha = 0.45f),
        Offset(peakX, peakY),
        Offset(peakX, groundY),
        strokeWidth = 1.1.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(5f, 5f)),
      )
      drawLine(peakColor, Offset(peakX, peakY), Offset((peakX + 26.dp.toPx()).coerceAtMost(rightX), peakY), strokeWidth = 2.2.dp.toPx(), cap = StrokeCap.Round)
      drawCircle(peakColor, radius = 4.8.dp.toPx(), center = Offset(peakX, peakY))

      val pLbl = textMeasurer.measure("${angleDeg.roundToInt()}° peak", style = labelStyle.copy(color = peakColor))
      drawText(
        pLbl,
        topLeft = Offset(
          (peakX + 6.dp.toPx()).coerceIn(originX, w - pLbl.size.width - 4f),
          (peakY - pLbl.size.height - 3.dp.toPx()).coerceIn(topPadY - 2f, groundY - pLbl.size.height - 4f),
        ),
      )

      // Landing marker & range caption
      val landX = originX + range.toFloat() * sx
      drawCircle(primary, radius = 4.5.dp.toPx(), center = Offset(landX, groundY))
      val rLbl = textMeasurer.measure("R = ${String.format(Locale.US, "%.1f m", range)}", style = labelStyle.copy(color = inkColor))
      drawText(
        rLbl,
        topLeft = Offset(
          (landX - rLbl.size.width * 0.85f).coerceIn(originX, w - rLbl.size.width - 6f),
          groundY + 4.dp.toPx(),
        ),
      )
    }
    drawCircle(inkColor, radius = 4.dp.toPx(), center = Offset(originX, groundY))
  }
}

@Composable
private fun VelocityTimeTrapeziumCanvas(
  vMax: Float,
  tAccel: Float,
  tCruise: Float,
  tBrake: Float,
  accelColor: Color,
  cruiseColor: Color,
  brakeColor: Color,
  gridColor: Color,
  inkColor: Color,
  mutedInk: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val leftX = w * 0.12f
    val rightX = w * 0.94f
    val bottomY = h * 0.82f
    val topY = h * 0.20f
    val totalT = (tAccel + tCruise + tBrake).coerceAtLeast(1f)
    val sx = (rightX - leftX) / totalT
    val sy = (bottomY - topY) / max(vMax * 1.12f, 10f)

    val x1 = leftX + tAccel * sx
    val x2 = x1 + tCruise * sx
    val x3 = x2 + tBrake * sx
    val vy = bottomY - vMax * sy

    val title = textMeasurer.measure("VELOCITY–TIME (v–t) TRAPEZIUM • AREA = DISTANCE", style = labelStyle.copy(color = mutedInk))
    drawText(title, topLeft = Offset(leftX, 6.dp.toPx()))

    // Shaded area 1: acceleration triangle
    val p1 = Path().apply {
      moveTo(leftX, bottomY)
      lineTo(x1, vy)
      lineTo(x1, bottomY)
      close()
    }
    drawPath(p1, accelColor.copy(alpha = 0.22f))

    // Shaded area 2: cruise rectangle
    if (tCruise > 0f) {
      drawRect(cruiseColor.copy(alpha = 0.20f), topLeft = Offset(x1, vy), size = Size(x2 - x1, bottomY - vy))
    }

    // Shaded area 3: braking triangle
    val p3 = Path().apply {
      moveTo(x2, bottomY)
      lineTo(x2, vy)
      lineTo(x3, bottomY)
      close()
    }
    drawPath(p3, brakeColor.copy(alpha = 0.22f))

    // Top profile outline
    drawLine(accelColor, Offset(leftX, bottomY), Offset(x1, vy), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    if (tCruise > 0f) {
      drawLine(cruiseColor, Offset(x1, vy), Offset(x2, vy), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)
    }
    drawLine(brakeColor, Offset(x2, vy), Offset(x3, bottomY), strokeWidth = 3.dp.toPx(), cap = StrokeCap.Round)

    // Vertical dashed dividers
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f))
    drawLine(gridColor, Offset(x1, vy), Offset(x1, bottomY), strokeWidth = 1.2.dp.toPx(), pathEffect = dash)
    if (tCruise > 0f) {
      drawLine(gridColor, Offset(x2, vy), Offset(x2, bottomY), strokeWidth = 1.2.dp.toPx(), pathEffect = dash)
    }

    // Axes
    drawLine(inkColor, Offset(leftX, topY - 4.dp.toPx()), Offset(leftX, bottomY), strokeWidth = 1.6.dp.toPx())
    drawLine(inkColor, Offset(leftX, bottomY), Offset(rightX + 4.dp.toPx(), bottomY), strokeWidth = 1.6.dp.toPx())

    // Y-axis peak velocity label
    val vLbl = textMeasurer.measure("${vMax.roundToInt()}", style = labelStyle.copy(color = inkColor))
    drawText(vLbl, topLeft = Offset((leftX - vLbl.size.width - 5.dp.toPx()).coerceAtLeast(2f), vy - vLbl.size.height / 2f))

    // Zone area labels
    val s1 = (0.5f * tAccel * vMax).roundToInt()
    val s2 = (tCruise * vMax).roundToInt()
    val s3 = (0.5f * tBrake * vMax).roundToInt()
    val l1 = textMeasurer.measure("${s1}m", style = labelStyle.copy(color = accelColor))
    drawText(l1, topLeft = Offset((leftX + x1) * 0.52f - l1.size.width / 2f, bottomY - (bottomY - vy) * 0.34f))
    if (tCruise > 0f) {
      val l2 = textMeasurer.measure("${s2}m", style = labelStyle.copy(color = cruiseColor))
      drawText(l2, topLeft = Offset((x1 + x2) * 0.5f - l2.size.width / 2f, bottomY - (bottomY - vy) * 0.55f))
    }
    val l3 = textMeasurer.measure("${s3}m", style = labelStyle.copy(color = brakeColor))
    drawText(l3, topLeft = Offset((x2 + x3) * 0.48f - l3.size.width / 2f, bottomY - (bottomY - vy) * 0.34f))

    // X-axis tick labels
    listOf(0 to leftX, tAccel.roundToInt() to x1, (tAccel + tCruise).roundToInt() to x2, totalT.roundToInt() to x3)
      .distinctBy { it.first }
      .forEach { (sec, px) ->
        val tLbl = textMeasurer.measure("${sec}s", style = labelStyle.copy(color = mutedInk))
        drawText(tLbl, topLeft = Offset((px - tLbl.size.width / 2f).coerceIn(2f, w - tLbl.size.width - 2f), bottomY + 4.dp.toPx()))
      }
  }
}

@Composable
private fun CliffDropStrobeCanvas(
  cliffHeight: Float,
  cliffSpeed: Float,
  fallTime: Double,
  range: Double,
  cliffFill: Color,
  dropColor: Color,
  launchColor: Color,
  guideColor: Color,
  inkColor: Color,
  mutedInk: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val cliffRightX = w * 0.19f
    val groundY = h * 0.84f
    val cliffTopY = h * 0.22f
    val rightX = w * 0.92f
    val dropH = groundY - cliffTopY

    val title = textMeasurer.measure("STROBE TEST: DROPPED vs HORIZONTAL LAUNCH", style = labelStyle.copy(color = mutedInk))
    drawText(title, topLeft = Offset(10.dp.toPx(), 6.dp.toPx()))

    // Cliff block & ground
    drawRect(cliffFill, topLeft = Offset(0f, cliffTopY), size = Size(cliffRightX, dropH))
    drawLine(inkColor, Offset(0f, cliffTopY), Offset(cliffRightX, cliffTopY), strokeWidth = 1.8.dp.toPx())
    drawLine(inkColor, Offset(cliffRightX, cliffTopY), Offset(cliffRightX, groundY), strokeWidth = 1.8.dp.toPx())
    drawLine(inkColor, Offset(0f, groundY), Offset(w, groundY), strokeWidth = 2.dp.toPx())

    val hLbl = textMeasurer.measure("h=${cliffHeight.roundToInt()}m", style = labelStyle.copy(color = inkColor))
    drawText(hLbl, topLeft = Offset(6.dp.toPx(), (cliffTopY + groundY) / 2f - hLbl.size.height / 2f))

    val dropX = cliffRightX + 10.dp.toPx()
    val maxSpanX = (rightX - dropX).coerceAtLeast(30f)
    val sx = maxSpanX / max(range.toFloat() * 1.06f, 20f)
    val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f))

    // Smooth parabolic curve for launched ball
    val path =
      Path().apply {
        moveTo(dropX, cliffTopY)
        for (i in 1..40) {
          val frac = i / 40f
          val x = dropX + (range.toFloat() * frac) * sx
          val y = cliffTopY + dropH * (frac * frac)
          lineTo(x, y)
        }
      }
    drawPath(path, launchColor, style = Stroke(width = 2.4.dp.toPx(), cap = StrokeCap.Round))
    drawLine(dropColor.copy(alpha = 0.6f), Offset(dropX, cliffTopY), Offset(dropX, groundY), strokeWidth = 1.6.dp.toPx())

    // Strobe dots at equal time slices (0, 0.25T, 0.5T, 0.75T, 1.0T) proving identical vertical drop!
    for (step in 0..4) {
      val frac = step / 4f
      val y = cliffTopY + dropH * (frac * frac)
      val xLaunched = dropX + (range.toFloat() * frac) * sx
      if (step in 1..3) {
        drawLine(guideColor, Offset(dropX, y), Offset(xLaunched, y), strokeWidth = 1.dp.toPx(), pathEffect = dash)
      }
      drawCircle(dropColor, radius = 4.2.dp.toPx(), center = Offset(dropX, y))
      drawCircle(launchColor, radius = 4.2.dp.toPx(), center = Offset(xLaunched, y))
    }

    val legendD = textMeasurer.measure("Drop (uₓ=0)", style = labelStyle.copy(color = dropColor))
    drawText(legendD, topLeft = Offset(dropX - 4.dp.toPx(), groundY + 4.dp.toPx()))
    val landX = dropX + range.toFloat() * sx
    val legendL = textMeasurer.measure("R=${String.format(Locale.US, "%.0f", range)}m (t=${String.format(Locale.US, "%.1f", fallTime)}s)", style = labelStyle.copy(color = launchColor))
    drawText(
      legendL,
      topLeft = Offset(
        (landX - legendL.size.width * 0.85f).coerceIn(dropX + legendD.size.width + 8f, w - legendL.size.width - 4f),
        groundY + 4.dp.toPx(),
      ),
    )
    val speedTag = textMeasurer.measure("uₓ=${cliffSpeed.roundToInt()} m/s →", style = labelStyle.copy(color = launchColor))
    drawText(speedTag, topLeft = Offset(dropX + 6.dp.toPx(), cliffTopY - speedTag.size.height - 2.dp.toPx()))
  }
}
