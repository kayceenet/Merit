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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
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
import kotlin.math.abs
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class OpticsLabMode(val tag: String, val label: String) {
  LENS_RAY("opt_lab_mode_lens", "Thin Lens Bench"),
  SNELL_TIR("opt_lab_mode_snell", "Snell's Law & TIR"),
  EYE_DEFECTS("opt_lab_mode_eye", "Eye Defects & Rx"),
}

private enum class OpticalMedium(val tag: String, val label: String, val n: Float) {
  WATER("opt_lab_med_water", "Water (1.33)", 1.33f),
  GLASS("opt_lab_med_glass", "Glass (1.50)", 1.50f),
  DIAMOND("opt_lab_med_diamond", "Diamond (2.42)", 2.42f),
}

private enum class EyeDefectKind(val tag: String, val label: String) {
  NORMAL("opt_lab_eye_normal", "Normal"),
  MYOPIA("opt_lab_eye_myopia", "Myopia"),
  HYPERMETROPIA("opt_lab_eye_hyper", "Hypermetropia"),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 11 (Optics: Mirrors, Refraction, TIR, Lenses & Eye Defects):
 * 1. Thin Lens Ray Tracer (Convex & Concave, real/virtual principal rays, magnification & dioptre power)
 * 2. Snell's Law & Total Internal Reflection (Water / Glass / Diamond, Air↔Dense toggle, live critical angle)
 * 3. Human Eye Defects & Spectacle Correction (Normal / Myopia / Hypermetropia with live prescription Rx)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun OpticsRayBenchLab() {
  var mode by remember { mutableStateOf(OpticsLabMode.LENS_RAY) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      OpticsLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      OpticsLabMode.LENS_RAY -> ThinLensBenchMode()
      OpticsLabMode.SNELL_TIR -> SnellAndTirMode()
      OpticsLabMode.EYE_DEFECTS -> EyeDefectsMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThinLensBenchMode() {
  var isConvex by remember { mutableStateOf(true) }
  var focalMag by remember { mutableFloatStateOf(15f) }
  var uDist by remember { mutableFloatStateOf(30f) }

  val signedF = if (isConvex) focalMag else -focalMag
  val powerD = 100f / signedF
  val isAtFocus = isConvex && abs(uDist - focalMag) < 0.8f
  val vDist = if (isAtFocus) Float.POSITIVE_INFINITY else (signedF * uDist) / (uDist - signedF)
  val mag = if (isAtFocus) Float.POSITIVE_INFINITY else abs(vDist / uDist)

  val imageSummary =
    when {
      !isConvex -> "Virtual, Upright & Diminished (Myopia / Peephole)"
      isAtFocus -> "Rays Parallel — Image at Infinity (Spotlight)"
      uDist > 2f * focalMag + 0.5f -> "Real, Inverted & Diminished (Camera / Eye)"
      abs(uDist - 2f * focalMag) <= 0.5f -> "Real, Inverted & Same Size (Photocopier)"
      uDist > focalMag -> "Real, Inverted & Magnified (Projector)"
      else -> "Virtual, Upright & Magnified (Magnifying Glass)"
    }

  val vLabel =
    if (isAtFocus) {
      "∞ (at F)"
    } else {
      val sign = if (vDist >= 0f) "+" else "−"
      String.format(Locale.US, "%s%.1f cm", sign, abs(vDist))
    }
  val fLabel = String.format(Locale.US, "%s%d cm", if (isConvex) "+" else "−", focalMag.roundToInt())
  val pLabel = String.format(Locale.US, "%s%.2f D", if (powerD >= 0f) "+" else "−", abs(powerD))

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isConvex,
      onClick = { isConvex = true },
      label = { Text("Convex (+f)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("opt_lab_lens_convex"),
    )
    FilterChip(
      selected = !isConvex,
      onClick = { isConvex = false },
      label = { Text("Concave (−f)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("opt_lab_lens_concave"),
    )
  }

  LabMetricBanner(
    listOf(
      "Focal f" to fLabel,
      "Image v" to vLabel,
      "Power P" to pLabel,
    )
  )

  val magText =
    if (isAtFocus) "∞" else String.format(Locale.US, "%.2f×", mag)
  ScientificText(
    text = "M = |v/u| = $magText  •  $imageSummary",
    style = MaterialTheme.typography.labelMedium,
    color = MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val successColor = MaterialTheme.semanticColors.success
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(215.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("opt_lab_lens_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.54f
    val maxCm = 62f
    val pxPerCm = (w * 0.46f) / maxCm
    val lensHalfH = h * 0.36f
    val objHeight = h * 0.20f
    val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
    val labelStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
    val smallMuted = TextStyle(color = mutedColor, fontSize = 9.sp, fontWeight = FontWeight.Medium)

    // Principal axis
    drawLine(outlineColor, Offset(14f, cy), Offset(w - 14f, cy), strokeWidth = 1.6f)

    // Lens body
    val lensPath = Path()
    if (isConvex) {
      val bulge = 14f
      lensPath.moveTo(cx, cy - lensHalfH)
      lensPath.quadraticTo(cx + bulge, cy, cx, cy + lensHalfH)
      lensPath.quadraticTo(cx - bulge, cy, cx, cy - lensHalfH)
      lensPath.close()
    } else {
      val edgeW = 11f
      val waist = 3f
      lensPath.moveTo(cx - edgeW, cy - lensHalfH)
      lensPath.lineTo(cx + edgeW, cy - lensHalfH)
      lensPath.quadraticTo(cx + waist, cy, cx + edgeW, cy + lensHalfH)
      lensPath.lineTo(cx - edgeW, cy + lensHalfH)
      lensPath.quadraticTo(cx - waist, cy, cx - edgeW, cy - lensHalfH)
      lensPath.close()
    }
    drawPath(lensPath, primaryColor.copy(alpha = 0.16f))
    drawPath(lensPath, primaryColor, style = Stroke(width = 2.4f))

    // Focus ticks: 2F, F, F', 2F'
    val ticks = listOf(-2f to "2F", -1f to "F", 1f to "F'", 2f to "2F'")
    ticks.forEach { (mult, name) ->
      val tx = cx + mult * focalMag * pxPerCm
      if (tx in 16f..(w - 16f)) {
        drawLine(mutedColor, Offset(tx, cy - 6f), Offset(tx, cy + 6f), strokeWidth = 1.6f)
        val measured = textMeasurer.measure(name, smallMuted)
        drawText(measured, topLeft = Offset(tx - measured.size.width / 2f, cy + 9f))
      }
    }
    val oText = textMeasurer.measure("O", smallMuted)
    drawText(oText, topLeft = Offset(cx - oText.size.width / 2f, cy + lensHalfH + 2f))

    // Object arrow (left of lens)
    val objX = (cx - uDist * pxPerCm).coerceIn(18f, cx - 12f)
    val objTip = Offset(objX, cy - objHeight)
    drawArrowSegment(Offset(objX, cy), objTip, primaryColor, strokeWidth = 3.2f)
    val objLabel = textMeasurer.measure("Obj", labelStyle.copy(color = primaryColor))
    drawText(objLabel, topLeft = Offset(objX - objLabel.size.width / 2f, objTip.y - objLabel.size.height - 2f))

    val hitParallel = Offset(cx, objTip.y)
    // Incident Ray 1 (parallel to axis)
    drawLine(tertiaryColor, objTip, hitParallel, strokeWidth = 2f)

    if (isConvex) {
      val fRightX = cx + focalMag * pxPerCm
      if (isAtFocus) {
        val slope = (cy - objTip.y) / (cx - objX)
        drawLine(tertiaryColor, hitParallel, Offset(w - 14f, hitParallel.y + slope * (w - 14f - cx)), strokeWidth = 2f)
        drawLine(secondaryColor, objTip, Offset(w - 14f, cy + slope * (w - 14f - cx)), strokeWidth = 2f)
        val infLabel = textMeasurer.measure("Parallel rays → ∞", labelStyle.copy(color = tertiaryColor))
        drawText(infLabel, topLeft = Offset(w - infLabel.size.width - 12f, 14f))
      } else if (vDist > 0f) {
        // Real inverted image on right
        val rawImgX = cx + vDist * pxPerCm
        val rawImgH = objHeight * (vDist / uDist)
        val clamped = rawImgX > w - 18f || rawImgH > h * 0.40f
        if (!clamped) {
          val imgTip = Offset(rawImgX, cy + rawImgH)
          drawLine(tertiaryColor, hitParallel, imgTip, strokeWidth = 2f)
          drawLine(secondaryColor, objTip, imgTip, strokeWidth = 2f)
          drawArrowSegment(Offset(rawImgX, cy), imgTip, successColor, strokeWidth = 3.2f)
          val imgLabel = textMeasurer.measure("Real", labelStyle.copy(color = successColor))
          drawText(
            imgLabel,
            topLeft = Offset(
              (rawImgX - imgLabel.size.width / 2f).coerceIn(10f, w - imgLabel.size.width - 10f),
              (imgTip.y + 3f).coerceAtMost(h - imgLabel.size.height - 4f),
            ),
          )
        } else {
          val slope1 = (cy - hitParallel.y) / (fRightX - cx)
          val slope2 = (cy - objTip.y) / (cx - objX)
          val endX = w - 14f
          drawLine(tertiaryColor, hitParallel, Offset(endX, (hitParallel.y + slope1 * (endX - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)
          drawLine(secondaryColor, objTip, Offset(endX, (cy + slope2 * (endX - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)
          val farTag = textMeasurer.measure("Real image off-scale →", labelStyle.copy(color = successColor))
          drawText(farTag, topLeft = Offset(w - farTag.size.width - 12f, 12f))
        }
      } else {
        // Virtual upright magnified image on left (u < f)
        val slope1 = (cy - hitParallel.y) / (fRightX - cx)
        val slope2 = (cy - objTip.y) / (cx - objX)
        drawLine(tertiaryColor, hitParallel, Offset(w - 14f, (hitParallel.y + slope1 * (w - 14f - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)
        drawLine(secondaryColor, objTip, Offset(w - 14f, (cy + slope2 * (w - 14f - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)

        val rawImgX = cx + vDist * pxPerCm // negative vDist => left of lens
        val rawImgH = objHeight * abs(vDist / uDist)
        val clamped = rawImgX < 18f || rawImgH > h * 0.42f
        if (!clamped) {
          val imgTip = Offset(rawImgX, cy - rawImgH)
          drawLine(tertiaryColor.copy(alpha = 0.7f), hitParallel, imgTip, strokeWidth = 1.6f, pathEffect = dash)
          drawLine(secondaryColor.copy(alpha = 0.7f), Offset(cx, cy), imgTip, strokeWidth = 1.6f, pathEffect = dash)
          drawArrowSegment(Offset(rawImgX, cy), imgTip, secondaryColor, strokeWidth = 2.8f, dashed = true)
          val imgLabel = textMeasurer.measure("Virtual", labelStyle.copy(color = secondaryColor))
          drawText(imgLabel, topLeft = Offset((rawImgX - imgLabel.size.width / 2f).coerceAtLeast(8f), (imgTip.y - imgLabel.size.height - 2f).coerceAtLeast(4f)))
        } else {
          drawLine(tertiaryColor.copy(alpha = 0.7f), hitParallel, Offset(18f, (hitParallel.y - slope1 * (cx - 18f)).coerceIn(8f, h - 8f)), strokeWidth = 1.6f, pathEffect = dash)
          drawLine(secondaryColor.copy(alpha = 0.7f), Offset(cx, cy), Offset(18f, (cy - slope2 * (cx - 18f)).coerceIn(8f, h - 8f)), strokeWidth = 1.6f, pathEffect = dash)
          val farTag = textMeasurer.measure("← Virtual (magnified)", labelStyle.copy(color = secondaryColor))
          drawText(farTag, topLeft = Offset(12f, 12f))
        }
      }
    } else {
      // Concave lens: always virtual, upright, diminished on left between F and O
      val fLeftX = cx - focalMag * pxPerCm
      val slope1 = (hitParallel.y - cy) / (cx - fLeftX)
      val endX = w - 14f
      drawLine(tertiaryColor, hitParallel, Offset(endX, (hitParallel.y + slope1 * (endX - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)
      // Dashed backward extension to left focus F
      drawLine(tertiaryColor.copy(alpha = 0.75f), hitParallel, Offset(fLeftX.coerceAtLeast(12f), cy), strokeWidth = 1.6f, pathEffect = dash)
      // Ray 2 straight through optical centre
      val slope2 = (cy - objTip.y) / (cx - objX)
      drawLine(secondaryColor, objTip, Offset(endX, (cy + slope2 * (endX - cx)).coerceIn(8f, h - 8f)), strokeWidth = 2f)

      val imgX = cx + vDist * pxPerCm // negative vDist => between F and O
      val imgH = objHeight * abs(vDist / uDist)
      val imgTip = Offset(imgX, cy - imgH)
      drawArrowSegment(Offset(imgX, cy), imgTip, secondaryColor, strokeWidth = 2.8f, dashed = true)
      val imgLabel = textMeasurer.measure("Virt", labelStyle.copy(color = secondaryColor))
      drawText(imgLabel, topLeft = Offset(imgX - imgLabel.size.width / 2f, (imgTip.y - imgLabel.size.height - 2f).coerceAtLeast(6f)))
    }

    // Legend chip top-left / top-right
    val topTag = textMeasurer.measure(if (isConvex) "CONVEX (+f)" else "CONCAVE (−f)", smallMuted)
    drawText(topTag, topLeft = Offset(cx - topTag.size.width / 2f, 6f))
  }

  LabeledLabSlider(
    label = "Focal Length |f|",
    valueText = "${focalMag.roundToInt()} cm",
    value = focalMag,
    onValueChange = { focalMag = it },
    valueRange = 10f..25f,
  )
  LabeledLabSlider(
    label = "Object Distance u",
    valueText = "${uDist.roundToInt()} cm",
    value = uDist,
    onValueChange = { uDist = it },
    valueRange = 6f..55f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SnellAndTirMode() {
  var medium by remember { mutableStateOf(OpticalMedium.GLASS) }
  var denseToAir by remember { mutableStateOf(true) }
  var incidentDeg by remember { mutableFloatStateOf(35f) }

  val n = medium.n
  val criticalDeg = Math.toDegrees(asin(1.0 / n.toDouble())).toFloat()
  val speedInMedium = 3.0f / n
  val iRad = incidentDeg * (PI / 180.0)

  val isGrazing = denseToAir && abs(incidentDeg - criticalDeg) <= 0.6f
  val sinR = if (denseToAir) n * sin(iRad) else sin(iRad) / n
  val isTir = denseToAir && !isGrazing && sinR > 1.0
  val refractedDeg =
    when {
      isTir -> incidentDeg
      isGrazing -> 90f
      else -> Math.toDegrees(asin(sinR.coerceIn(-1.0, 1.0))).toFloat()
    }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    OpticalMedium.entries.forEach { entry ->
      FilterChip(
        selected = medium == entry,
        onClick = { medium = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
    FilterChip(
      selected = denseToAir,
      onClick = { denseToAir = !denseToAir },
      label = { Text(if (denseToAir) "Dense → Air (TIR)" else "Air → Dense") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("opt_lab_toggle_dir"),
    )
  }

  LabMetricBanner(
    listOf(
      "Index n" to String.format(Locale.US, "%.2f", n),
      "Critical c" to String.format(Locale.US, "%.1f°", criticalDeg),
      "Speed v" to String.format(Locale.US, "%.2f×10⁸", speedInMedium),
    )
  )

  val statusLine =
    when {
      isTir ->
        String.format(
          Locale.US,
          "i = %.0f° > c (%.1f°)  •  TOTAL INTERNAL REFLECTION! (100%% reflected at %.0f°)",
          incidentDeg,
          criticalDeg,
          incidentDeg,
        )
      isGrazing ->
        String.format(
          Locale.US,
          "i ≈ c = %.1f°  •  Grazing ray runs along boundary (r = 90°)",
          criticalDeg,
        )
      denseToAir ->
        String.format(
          Locale.US,
          "Dense → Air: i = %.0f°  →  r = %.1f° (bends AWAY from normal)",
          incidentDeg,
          refractedDeg,
        )
      else ->
        String.format(
          Locale.US,
          "Air → Dense: i = %.0f°  →  r = %.1f° (bends TOWARD normal; TIR impossible)",
          incidentDeg,
          refractedDeg,
        )
    }

  ScientificText(
    text = statusLine,
    style = MaterialTheme.typography.labelMedium,
    color = if (isTir) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onSurfaceVariant,
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val onErrorColor = MaterialTheme.colorScheme.onError
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(215.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("opt_lab_snell_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cx = w * 0.5f
    val cy = h * 0.5f
    val rayLen = minOf(w * 0.42f, h * 0.44f)
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 6f), 0f)
    val smallStyle = TextStyle(color = mutedColor, fontSize = 10.sp, fontWeight = FontWeight.SemiBold)
    val rayLabelStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)

    // Upper medium = incident medium; lower medium = target medium
    if (denseToAir) {
      drawRect(primaryColor.copy(alpha = 0.14f), Offset.Zero, Size(w, cy))
      val topLbl = textMeasurer.measure("${medium.name} (n = ${String.format(Locale.US, "%.2f", n)})", smallStyle.copy(color = primaryColor))
      val botLbl = textMeasurer.measure("AIR (n = 1.00)", smallStyle)
      drawText(topLbl, topLeft = Offset(12f, 10f))
      drawText(botLbl, topLeft = Offset(12f, cy + 10f))
    } else {
      drawRect(primaryColor.copy(alpha = 0.14f), Offset(0f, cy), Size(w, cy))
      val topLbl = textMeasurer.measure("AIR (n = 1.00)", smallStyle)
      val botLbl = textMeasurer.measure("${medium.name} (n = ${String.format(Locale.US, "%.2f", n)})", smallStyle.copy(color = primaryColor))
      drawText(topLbl, topLeft = Offset(12f, 10f))
      drawText(botLbl, topLeft = Offset(12f, cy + 10f))
    }

    // Interface & normal
    drawLine(labelColor.copy(alpha = 0.55f), Offset(0f, cy), Offset(w, cy), strokeWidth = 2f)
    drawLine(mutedColor, Offset(cx, 12f), Offset(cx, h - 12f), strokeWidth = 1.4f, pathEffect = dash)
    val nLbl = textMeasurer.measure("Normal", smallStyle)
    drawText(nLbl, topLeft = Offset(cx + 5f, 10f))

    // Faint critical angle guide line when Dense → Air
    if (denseToAir) {
      val cRad = criticalDeg * (PI / 180.0)
      val critStart = Offset(cx - (rayLen * sin(cRad)).toFloat(), cy - (rayLen * cos(cRad)).toFloat())
      drawLine(errorColor.copy(alpha = 0.35f), critStart, Offset(cx, cy), strokeWidth = 1.4f, pathEffect = dash)
    }

    // Incident ray (top-left toward center)
    val incStart = Offset(cx - (rayLen * sin(iRad)).toFloat(), cy - (rayLen * cos(iRad)).toFloat())
    drawArrowSegment(incStart, Offset(cx, cy), primaryColor, strokeWidth = 3f)
    val iTag = textMeasurer.measure("i=${incidentDeg.roundToInt()}°", rayLabelStyle.copy(color = primaryColor))
    drawText(iTag, topLeft = Offset((incStart.x - 4f).coerceIn(8f, cx - iTag.size.width - 8f), (incStart.y + 4f).coerceAtLeast(24f)))

    when {
      isTir -> {
        val reflEnd = Offset(cx + (rayLen * sin(iRad)).toFloat(), cy - (rayLen * cos(iRad)).toFloat())
        drawArrowSegment(Offset(cx, cy), reflEnd, errorColor, strokeWidth = 3.2f)
        val badge = textMeasurer.measure("100% TIR (${incidentDeg.roundToInt()}°)", rayLabelStyle.copy(color = onErrorColor))
        val bx = (w - badge.size.width - 22f).coerceAtLeast(cx + 12f)
        val by = cy + 28f
        drawRoundRect(
          color = errorColor,
          topLeft = Offset(bx - 8f, by - 4f),
          size = Size(badge.size.width + 16f, badge.size.height + 8f),
          cornerRadius = CornerRadius(10f, 10f),
        )
        drawText(badge, topLeft = Offset(bx, by))
      }
      isGrazing -> {
        drawArrowSegment(Offset(cx, cy), Offset(w - 18f, cy), tertiaryColor, strokeWidth = 3.2f)
        val gTag = textMeasurer.measure("r = 90° (Grazing)", rayLabelStyle.copy(color = tertiaryColor))
        drawText(gTag, topLeft = Offset(cx + 18f, cy + 12f))
      }
      else -> {
        val rRad = refractedDeg * (PI / 180.0)
        val refEnd = Offset(cx + (rayLen * sin(rRad)).toFloat(), cy + (rayLen * cos(rRad)).toFloat())
        drawArrowSegment(Offset(cx, cy), refEnd, secondaryColor, strokeWidth = 3f)
        // Faint partial reflection in incident medium
        val faintEnd = Offset(cx + (rayLen * 0.72f * sin(iRad)).toFloat(), cy - (rayLen * 0.72f * cos(iRad)).toFloat())
        drawLine(primaryColor.copy(alpha = 0.25f), Offset(cx, cy), faintEnd, strokeWidth = 1.5f, pathEffect = dash)
        val rTag = textMeasurer.measure("r=${String.format(Locale.US, "%.1f°", refractedDeg)}", rayLabelStyle.copy(color = secondaryColor))
        drawText(
          rTag,
          topLeft = Offset(
            (refEnd.x - rTag.size.width * 0.4f).coerceIn(cx + 8f, w - rTag.size.width - 8f),
            (refEnd.y - rTag.size.height - 4f).coerceIn(cy + 10f, h - rTag.size.height - 6f),
          ),
        )
      }
    }
  }

  LabeledLabSlider(
    label = "Angle of Incidence i",
    valueText = "${incidentDeg.roundToInt()}°",
    value = incidentDeg,
    onValueChange = { incidentDeg = it },
    valueRange = 0f..80f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EyeDefectsMode() {
  var defect by remember { mutableStateOf(EyeDefectKind.MYOPIA) }
  var glassesOn by remember { mutableStateOf(false) }
  var farPointCm by remember { mutableFloatStateOf(50f) } // Myopia far point (25..200 cm)
  var nearPointCm by remember { mutableFloatStateOf(50f) } // Hypermetropia near point (35..150 cm)

  val rxFocalCm: Float? =
    when (defect) {
      EyeDefectKind.NORMAL -> null
      EyeDefectKind.MYOPIA -> -farPointCm
      EyeDefectKind.HYPERMETROPIA -> (25f * nearPointCm) / (nearPointCm - 25f)
    }
  val rxPowerD: Float = rxFocalCm?.let { 100f / it } ?: 0f

  val focalText =
    when {
      rxFocalCm == null -> "None"
      rxFocalCm > 0f -> String.format(Locale.US, "+%.1f cm", rxFocalCm)
      else -> String.format(Locale.US, "−%.0f cm", abs(rxFocalCm))
    }
  val powerText =
    when {
      defect == EyeDefectKind.NORMAL -> "0.00 D"
      rxPowerD > 0f -> String.format(Locale.US, "+%.2f D", rxPowerD)
      else -> String.format(Locale.US, "−%.2f D", abs(rxPowerD))
    }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    EyeDefectKind.entries.forEach { entry ->
      FilterChip(
        selected = defect == entry,
        onClick = { defect = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
    FilterChip(
      selected = glassesOn,
      onClick = { glassesOn = !glassesOn },
      label = { Text(if (glassesOn) "Glasses: ON" else "Glasses: OFF") },
      enabled = defect != EyeDefectKind.NORMAL,
      modifier = Modifier.minimumInteractiveComponentSize().testTag("opt_lab_toggle_glasses"),
    )
  }

  LabMetricBanner(
    listOf(
      "Vision" to defect.label,
      "Rx Lens f" to focalText,
      "Power P" to powerText,
    )
  )

  val clinicalNote =
    when (defect) {
      EyeDefectKind.NORMAL -> "Normal eye: parallel distant rays and 25 cm near rays focus cleanly on the retina."
      EyeDefectKind.MYOPIA ->
        if (glassesOn) {
          "Concave (diverging) spectacle lens spreads distant parallel rays so focus shifts back onto the retina."
        } else {
          "Short-sighted: eyeball too long / lens too strong — distant rays focus IN FRONT of the retina!"
        }
      EyeDefectKind.HYPERMETROPIA ->
        if (glassesOn) {
          "Convex (converging) spectacle lens pre-converges 25 cm reading rays onto the retina."
        } else {
          "Long-sighted: eyeball too short / lens too weak — close 25 cm rays focus BEHIND the retina!"
        }
    }

  ScientificText(
    text = clinicalNote,
    style = MaterialTheme.typography.labelMedium,
    color =
      if (defect == EyeDefectKind.NORMAL || glassesOn) {
        MaterialTheme.semanticColors.success
      } else {
        MaterialTheme.colorScheme.error
      },
  )

  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val successColor = MaterialTheme.semanticColors.success
  val errorColor = MaterialTheme.colorScheme.error
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val surfaceBg = MaterialTheme.colorScheme.surfaceContainerLowest
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(215.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(14.dp))
        .testTag("opt_lab_eye_canvas")
  ) {
    val w = size.width
    val h = size.height
    val cy = h * 0.52f
    val eyeRx = (w * 0.21f).coerceAtMost(96f)
    val eyeRy = h * 0.34f
    val eyeCx = w * 0.65f
    val eyeLensX = eyeCx - eyeRx * 0.68f
    val retinaX = eyeCx + eyeRx
    val specX = eyeLensX - 42f
    val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)
    val smallStyle = TextStyle(color = mutedColor, fontSize = 9.5.sp, fontWeight = FontWeight.SemiBold)

    // Principal axis
    drawLine(outlineColor, Offset(14f, cy), Offset(w - 14f, cy), strokeWidth = 1.2f)

    // Eyeball outer shape (elongated slightly for myopia, shortened for hypermetropia)
    val shapeRx =
      when (defect) {
        EyeDefectKind.MYOPIA -> eyeRx * 1.08f
        EyeDefectKind.HYPERMETROPIA -> eyeRx * 0.88f
        EyeDefectKind.NORMAL -> eyeRx
      }
    val actualRetinaX = eyeCx + shapeRx

    // Optic nerve stub
    drawLine(outlineColor, Offset(actualRetinaX - 2f, cy + 16f), Offset(w - 10f, cy + 22f), strokeWidth = 7f, cap = StrokeCap.Round)

    // Sclera oval
    drawOval(
      color = primaryColor.copy(alpha = 0.06f),
      topLeft = Offset(eyeCx - eyeRx, cy - eyeRy),
      size = Size(eyeRx + shapeRx, eyeRy * 2f),
    )
    drawOval(
      color = labelColor.copy(alpha = 0.55f),
      topLeft = Offset(eyeCx - eyeRx, cy - eyeRy),
      size = Size(eyeRx + shapeRx, eyeRy * 2f),
      style = Stroke(width = 2.4f),
    )

    // Retina arc highlight on back wall
    drawArc(
      color = tertiaryColor,
      startAngle = -58f,
      sweepAngle = 116f,
      useCenter = false,
      topLeft = Offset(eyeCx - eyeRx + 2f, cy - eyeRy + 2f),
      size = Size(eyeRx + shapeRx - 4f, eyeRy * 2f - 4f),
      style = Stroke(width = 3.5f, cap = StrokeCap.Round),
    )

    // Crystalline eye lens
    val lensH = eyeRy * 0.62f
    val eyeLensPath =
      Path().apply {
        moveTo(eyeLensX, cy - lensH)
        quadraticTo(eyeLensX + 12f, cy, eyeLensX, cy + lensH)
        quadraticTo(eyeLensX - 12f, cy, eyeLensX, cy - lensH)
        close()
      }
    drawPath(eyeLensPath, primaryColor.copy(alpha = 0.25f))
    drawPath(eyeLensPath, primaryColor, style = Stroke(width = 2f))

    // Spectacle lens (when ON and defect != NORMAL)
    val activeCorrection = glassesOn && defect != EyeDefectKind.NORMAL
    if (activeCorrection) {
      val sH = eyeRy * 0.72f
      val sPath = Path()
      if (defect == EyeDefectKind.MYOPIA) {
        sPath.moveTo(specX - 8f, cy - sH)
        sPath.lineTo(specX + 8f, cy - sH)
        sPath.quadraticTo(specX + 2f, cy, specX + 8f, cy + sH)
        sPath.lineTo(specX - 8f, cy + sH)
        sPath.quadraticTo(specX - 2f, cy, specX - 8f, cy - sH)
        sPath.close()
      } else {
        sPath.moveTo(specX, cy - sH)
        sPath.quadraticTo(specX + 10f, cy, specX, cy + sH)
        sPath.quadraticTo(specX - 10f, cy, specX, cy - sH)
        sPath.close()
      }
      drawPath(sPath, secondaryColor.copy(alpha = 0.24f))
      drawPath(sPath, secondaryColor, style = Stroke(width = 2.2f))
      val rxTag = textMeasurer.measure(if (defect == EyeDefectKind.MYOPIA) "Concave" else "Convex", smallStyle.copy(color = secondaryColor))
      drawText(rxTag, topLeft = Offset(specX - rxTag.size.width / 2f, cy - sH - rxTag.size.height - 3f))
    }

    // Ray bundle (top & bottom symmetric rays)
    val focalX =
      when {
        defect == EyeDefectKind.NORMAL || activeCorrection -> actualRetinaX
        defect == EyeDefectKind.MYOPIA -> {
          val severity = ((200f - farPointCm) / 175f).coerceIn(0.25f, 1f)
          actualRetinaX - shapeRx * (0.28f + 0.44f * severity)
        }
        else -> {
          val severity = ((nearPointCm - 35f) / 115f).coerceIn(0.25f, 1f)
          (actualRetinaX + 16f + 26f * severity).coerceAtMost(w - 10f)
        }
      }

    val rayColor = if (defect == EyeDefectKind.NORMAL || activeCorrection) successColor else errorColor
    val offsets = listOf(-1f, 1f)
    offsets.forEach { sign ->
      val yEye = cy + sign * (lensH * 0.62f)
      if (defect == EyeDefectKind.HYPERMETROPIA) {
        val nearObjX = 24f
        val ySpec = cy + sign * (lensH * 0.42f)
        if (activeCorrection) {
          drawLine(primaryColor, Offset(nearObjX, cy), Offset(specX, ySpec), strokeWidth = 2.2f)
          drawLine(secondaryColor, Offset(specX, ySpec), Offset(eyeLensX, yEye * 0.85f + cy * 0.15f), strokeWidth = 2.2f)
          drawLine(rayColor, Offset(eyeLensX, yEye * 0.85f + cy * 0.15f), Offset(focalX, cy), strokeWidth = 2.2f)
        } else {
          drawLine(primaryColor, Offset(nearObjX, cy), Offset(eyeLensX, yEye), strokeWidth = 2.2f)
          // Stop solid ray at retina wall, dashed beyond to virtual behind-retina focus
          val tRetina = (actualRetinaX - eyeLensX) / (focalX - eyeLensX)
          val yAtRetina = yEye + (cy - yEye) * tRetina
          drawLine(rayColor, Offset(eyeLensX, yEye), Offset(actualRetinaX, yAtRetina), strokeWidth = 2.2f)
          drawLine(rayColor.copy(alpha = 0.7f), Offset(actualRetinaX, yAtRetina), Offset(focalX, cy), strokeWidth = 1.6f, pathEffect = dash)
        }
      } else {
        // Distant parallel rays
        val yIn = cy + sign * (lensH * 0.48f)
        if (activeCorrection) {
          drawLine(primaryColor, Offset(16f, yIn), Offset(specX, yIn), strokeWidth = 2.2f)
          drawLine(secondaryColor, Offset(specX, yIn), Offset(eyeLensX, yEye), strokeWidth = 2.2f)
          drawLine(rayColor, Offset(eyeLensX, yEye), Offset(focalX, cy), strokeWidth = 2.2f)
        } else {
          drawLine(primaryColor, Offset(16f, yIn), Offset(eyeLensX, yIn), strokeWidth = 2.2f)
          drawLine(rayColor, Offset(eyeLensX, yIn), Offset(focalX, cy), strokeWidth = 2.2f)
          if (defect == EyeDefectKind.MYOPIA) {
            val slope = (cy - yIn) / (focalX - eyeLensX)
            val yBlur = cy + slope * (actualRetinaX - focalX)
            drawLine(rayColor.copy(alpha = 0.55f), Offset(focalX, cy), Offset(actualRetinaX, yBlur), strokeWidth = 1.5f, pathEffect = dash)
          }
        }
      }
    }

    if (defect == EyeDefectKind.HYPERMETROPIA) {
      drawCircle(primaryColor, radius = 4.5f, center = Offset(24f, cy))
      val nPt = textMeasurer.measure("25 cm", smallStyle.copy(color = primaryColor))
      drawText(nPt, topLeft = Offset(10f, cy + 10f))
    } else {
      val infTxt = textMeasurer.measure("From ∞", smallStyle.copy(color = primaryColor))
      drawText(infTxt, topLeft = Offset(14f, 14f))
    }

    // Focus dot
    drawCircle(rayColor, radius = 5f, center = Offset(focalX, cy))

    // Labels
    val retinaLbl = textMeasurer.measure("Retina", smallStyle.copy(color = tertiaryColor))
    drawText(retinaLbl, topLeft = Offset((retinaX - retinaLbl.size.width / 2f).coerceAtMost(w - retinaLbl.size.width - 8f), cy + eyeRy + 4f))

    val statusBadge =
      when {
        defect == EyeDefectKind.NORMAL || activeCorrection -> "Sharp on retina ✓"
        defect == EyeDefectKind.MYOPIA -> "Focus IN FRONT"
        else -> "Focus BEHIND"
      }
    val badgeMeasured = textMeasurer.measure(statusBadge, smallStyle.copy(color = rayColor, fontWeight = FontWeight.Bold))
    drawText(badgeMeasured, topLeft = Offset((eyeCx - badgeMeasured.size.width / 2f).coerceIn(10f, w - badgeMeasured.size.width - 10f), 10f))
  }

  when (defect) {
    EyeDefectKind.MYOPIA -> {
      LabeledLabSlider(
        label = "Patient's Far Point (F.P.)",
        valueText = "${farPointCm.roundToInt()} cm",
        value = farPointCm,
        onValueChange = { farPointCm = it },
        valueRange = 25f..200f,
      )
    }
    EyeDefectKind.HYPERMETROPIA -> {
      LabeledLabSlider(
        label = "Patient's Near Point (N.P.)",
        valueText = "${nearPointCm.roundToInt()} cm",
        value = nearPointCm,
        onValueChange = { nearPointCm = it },
        valueRange = 35f..150f,
      )
    }
    EyeDefectKind.NORMAL -> Unit
  }
}

private fun DrawScope.drawArrowSegment(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float = 2.6f,
  dashed: Boolean = false,
) {
  val effect = if (dashed) PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f) else null
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round, pathEffect = effect)
  val angle = atan2((end.y - start.y).toDouble(), (end.x - start.x).toDouble())
  val headLen = 9f
  val spread = 0.48
  val left = Offset(end.x - (headLen * cos(angle - spread)).toFloat(), end.y - (headLen * sin(angle - spread)).toFloat())
  val right = Offset(end.x - (headLen * cos(angle + spread)).toFloat(), end.y - (headLen * sin(angle + spread)).toFloat())
  drawLine(color, end, left, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  drawLine(color, end, right, strokeWidth = strokeWidth, cap = StrokeCap.Round)
}
