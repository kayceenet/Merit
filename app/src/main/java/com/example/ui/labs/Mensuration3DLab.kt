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
import androidx.compose.ui.graphics.drawscope.Stroke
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
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class M3dLabMode(val tag: String, val label: String) {
  SOLIDS_FRUSTUM("m3d_lab_mode_solids", "Solids & Frustum"),
  SECTOR_FOLD("m3d_lab_mode_fold", "Sector ↔ Cone Net"),
  EARTH_LATITUDE("m3d_lab_mode_earth", "Earth Lat & Mer"),
}

private enum class M3dSolidType(val tag: String, val label: String) {
  CONE("m3d_lab_solid_cone", "Cone"),
  CYLINDER("m3d_lab_solid_cyl", "Cylinder"),
  SPHERE_HEMI("m3d_lab_solid_sphere", "Hemisphere"),
  FRUSTUM("m3d_lab_solid_frustum", "Frustum"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 10:
 * 1. 3D Solids & Conical Bucket Frustum (with Open-Top/Hollow vs Closed Solid TSA toggle)
 * 2. 2D Sector ↔ 3D Cone Net Folder (R_sector = slant l, r_base = (θ/360)R, h = √(l² − r²))
 * 3. Spherical Earth Latitude (r = R cos α) vs Meridian Great Circle Explorer
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun Mensuration3DLab() {
  var mode by remember { mutableStateOf(M3dLabMode.SOLIDS_FRUSTUM) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      M3dLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      M3dLabMode.SOLIDS_FRUSTUM -> SolidsAndFrustumMode()
      M3dLabMode.SECTOR_FOLD -> SectorToConeNetMode()
      M3dLabMode.EARTH_LATITUDE -> EarthLatitudeMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SolidsAndFrustumMode() {
  var solid by remember { mutableStateOf(M3dSolidType.CONE) }
  var openTop by remember { mutableStateOf(false) }
  var rBig by remember { mutableFloatStateOf(9f) }
  var rSmall by remember { mutableFloatStateOf(3f) }
  var hVal by remember { mutableFloatStateOf(8f) }

  val effectiveRSmall = rSmall.coerceAtMost(rBig - 1f).coerceAtLeast(1f)
  val slantCone = sqrt(rBig * rBig + hVal * hVal)
  val slantFrustum = sqrt(hVal * hVal + (rBig - effectiveRSmall) * (rBig - effectiveRSmall))

  val volume =
    when (solid) {
      M3dSolidType.CONE -> (1.0 / 3.0) * PI * rBig * rBig * hVal
      M3dSolidType.CYLINDER -> PI * rBig * rBig * hVal
      M3dSolidType.SPHERE_HEMI ->
        if (openTop) (4.0 / 3.0) * PI * rBig * rBig * rBig // Full sphere when toggled to Full Sphere vs Solid Hemisphere
        else (2.0 / 3.0) * PI * rBig * rBig * rBig
      M3dSolidType.FRUSTUM ->
        (1.0 / 3.0) * PI * hVal * (rBig * rBig + rBig * effectiveRSmall + effectiveRSmall * effectiveRSmall)
    }

  val tsa =
    when (solid) {
      M3dSolidType.CONE ->
        if (openTop) PI * rBig * slantCone
        else PI * rBig * (slantCone + rBig)
      M3dSolidType.CYLINDER ->
        if (openTop) 2.0 * PI * rBig * hVal + PI * rBig * rBig
        else 2.0 * PI * rBig * (rBig + hVal)
      M3dSolidType.SPHERE_HEMI ->
        if (openTop) 4.0 * PI * rBig * rBig // Full sphere surface
        else 3.0 * PI * rBig * rBig // Solid hemisphere TSA = 2πr² + πr² = 3πr²
      M3dSolidType.FRUSTUM -> {
        val curved = PI * slantFrustum * (rBig + effectiveRSmall)
        if (openTop) curved + PI * effectiveRSmall * effectiveRSmall
        else curved + PI * effectiveRSmall * effectiveRSmall + PI * rBig * rBig
      }
    }

  val openLabel =
    when (solid) {
      M3dSolidType.SPHERE_HEMI -> if (openTop) "Full Sphere (4πr²)" else "Solid Hemisphere (3πr²)"
      M3dSolidType.CONE -> if (openTop) "Open Hollow Cone (πrl)" else "Closed Solid Cone (πr(l+r))"
      M3dSolidType.CYLINDER -> if (openTop) "Open-Top Drum (2πrh+πr²)" else "Closed Tank (2πr(r+h))"
      M3dSolidType.FRUSTUM -> if (openTop) "Open Bucket (+πr² only)" else "Closed Frustum (+πR²+πr²)"
    }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceVariant.copy(alpha = 0.35f))
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("m3d_lab_solids_canvas")
  ) {
    val w = size.width
    val h = size.height
    val dashed = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    val cx = w * 0.48f
    val maxRx = w * 0.24f
    val scaleR = (rBig / 12f).coerceIn(0.45f, 1.05f)
    val rx = maxRx * scaleR
    val ry = 14f

    when (solid) {
      M3dSolidType.CONE -> {
        val baseY = h * 0.78f
        val topY = (baseY - h * 0.56f * (hVal / 16f).coerceIn(0.45f, 1.0f))
        val conePath = Path().apply {
          moveTo(cx, topY)
          lineTo(cx - rx, baseY)
          lineTo(cx + rx, baseY)
          close()
        }
        drawPath(conePath, primary.copy(alpha = 0.14f))
        drawOval(
          color = if (openTop) outline else primary,
          topLeft = Offset(cx - rx, baseY - ry * 0.6f),
          size = Size(rx * 2f, ry * 1.2f),
          style = Stroke(2.4f),
        )
        drawLine(ink, Offset(cx, topY), Offset(cx - rx, baseY), strokeWidth = 2.8f)
        drawLine(ink, Offset(cx, topY), Offset(cx + rx, baseY), strokeWidth = 2.8f)
        drawLine(errorColor, Offset(cx, topY), Offset(cx, baseY), strokeWidth = 2.2f, pathEffect = dashed)
        drawLine(secondary, Offset(cx, baseY), Offset(cx + rx, baseY), strokeWidth = 2.4f)
        drawLabel("h=${hVal.roundToInt()}", cx - 34f, (topY + baseY) / 2f, subStyle.copy(color = errorColor))
        drawLabel("l=${String.format(Locale.US, "%.1f", slantCone)}", cx + rx * 0.56f, (topY + baseY) / 2f - 12f, labelStyle.copy(color = primary))
        drawLabel("r=${rBig.roundToInt()}", cx + rx * 0.25f, baseY + 10f, subStyle.copy(color = secondary))
      }

      M3dSolidType.CYLINDER -> {
        val botY = h * 0.80f
        val topY = botY - h * 0.55f * (hVal / 16f).coerceIn(0.45f, 1.0f)
        drawRect(
          color = primary.copy(alpha = 0.12f),
          topLeft = Offset(cx - rx, topY),
          size = Size(rx * 2f, botY - topY),
        )
        drawLine(ink, Offset(cx - rx, topY), Offset(cx - rx, botY), strokeWidth = 2.8f)
        drawLine(ink, Offset(cx + rx, topY), Offset(cx + rx, botY), strokeWidth = 2.8f)
        drawOval(
          color = if (openTop) outline else primary,
          topLeft = Offset(cx - rx, topY - ry * 0.55f),
          size = Size(rx * 2f, ry * 1.1f),
          style = if (openTop) Stroke(2.2f, pathEffect = dashed) else Stroke(2.6f),
        )
        drawOval(
          color = primary,
          topLeft = Offset(cx - rx, botY - ry * 0.55f),
          size = Size(rx * 2f, ry * 1.1f),
          style = Stroke(2.6f),
        )
        drawLabel("r = ${rBig.roundToInt()} cm", cx - 22f, topY - 22f, subStyle.copy(color = primary))
        drawLabel("h = ${hVal.roundToInt()} cm", cx + rx + 10f, (topY + botY) / 2f, labelStyle.copy(color = errorColor))
        drawLabel(if (openTop) "OPEN TOP" else "SEALED LID", cx - 28f, topY - 5f, subStyle.copy(color = secondary))
      }

      M3dSolidType.SPHERE_HEMI -> {
        val radPx = (h * 0.34f * scaleR).coerceIn(32f, 58f)
        val center = Offset(cx, if (openTop) h * 0.50f else h * 0.62f)
        if (openTop) {
          drawCircle(primary.copy(alpha = 0.15f), radius = radPx, center = center)
          drawCircle(ink, radius = radPx, center = center, style = Stroke(2.8f))
          drawOval(
            color = primary,
            topLeft = Offset(center.x - radPx, center.y - radPx * 0.25f),
            size = Size(radPx * 2f, radPx * 0.5f),
            style = Stroke(2.0f, pathEffect = dashed),
          )
          drawLine(secondary, center, Offset(center.x + radPx, center.y), strokeWidth = 2.6f)
          drawLabel("Full Sphere r = ${rBig.roundToInt()}", cx - 54f, center.y + radPx + 8f, labelStyle.copy(color = primary))
        } else {
          drawArc(
            color = primary.copy(alpha = 0.20f),
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = true,
            topLeft = Offset(center.x - radPx, center.y - radPx),
            size = Size(radPx * 2f, radPx * 2f),
          )
          drawArc(
            color = ink,
            startAngle = 180f,
            sweepAngle = 180f,
            useCenter = false,
            topLeft = Offset(center.x - radPx, center.y - radPx),
            size = Size(radPx * 2f, radPx * 2f),
            style = Stroke(2.8f),
          )
          drawOval(
            color = secondary,
            topLeft = Offset(center.x - radPx, center.y - radPx * 0.24f),
            size = Size(radPx * 2f, radPx * 0.48f),
            style = Stroke(2.6f),
          )
          drawLabel("Dome 2πr² + Flat Base πr² = 3πr²", cx - 96f, center.y + radPx * 0.32f, labelStyle.copy(color = secondary))
        }
      }

      M3dSolidType.FRUSTUM -> {
        val topY = h * 0.18f
        val botY = h * 0.68f
        val apexY = h * 0.94f
        val rxSmall = rx * (effectiveRSmall / rBig)
        drawLine(outline, Offset(cx - rxSmall, botY), Offset(cx, apexY), strokeWidth = 1.6f, pathEffect = dashed)
        drawLine(outline, Offset(cx + rxSmall, botY), Offset(cx, apexY), strokeWidth = 1.6f, pathEffect = dashed)
        val path = Path().apply {
          moveTo(cx - rx, topY)
          lineTo(cx + rx, topY)
          lineTo(cx + rxSmall, botY)
          lineTo(cx - rxSmall, botY)
          close()
        }
        drawPath(path, primary.copy(alpha = 0.15f))
        drawOval(color = if (openTop) outline else primary, topLeft = Offset(cx - rx, topY - 7f), size = Size(rx * 2f, 14f), style = Stroke(2.4f))
        drawOval(color = secondary, topLeft = Offset(cx - rxSmall, botY - 5f), size = Size(rxSmall * 2f, 10f), style = Stroke(2.4f))
        drawLine(ink, Offset(cx - rx, topY), Offset(cx - rxSmall, botY), strokeWidth = 2.8f)
        drawLine(ink, Offset(cx + rx, topY), Offset(cx + rxSmall, botY), strokeWidth = 2.8f)
        drawLine(errorColor, Offset(cx, topY), Offset(cx, botY), strokeWidth = 2.0f, pathEffect = dashed)
        drawLabel("R=${rBig.roundToInt()}", cx + rx * 0.35f, topY - 18f, subStyle.copy(color = primary))
        drawLabel("r=${effectiveRSmall.roundToInt()}", cx + rxSmall + 6f, botY - 8f, subStyle.copy(color = secondary))
        drawLabel("H=${hVal.roundToInt()}", cx - 32f, (topY + botY) / 2f, subStyle.copy(color = errorColor))
        drawLabel("l=${String.format(Locale.US, "%.1f", slantFrustum)}", cx + rx * 0.72f, (topY + botY) / 2f, labelStyle.copy(color = tertiary))
      }
    }
  }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    M3dSolidType.entries.forEach { entry ->
      FilterChip(
        selected = solid == entry,
        onClick = { solid = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
    FilterChip(
      selected = openTop,
      onClick = { openTop = !openTop },
      label = { Text(openLabel) },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("m3d_lab_toggle_open"),
    )
  }

  LabMetricBanner(
    listOf(
      "Volume" to String.format(Locale.US, "%.1f cm³", volume),
      "Exposed TSA" to String.format(Locale.US, "%.1f cm²", tsa),
      "Slant l" to
        when (solid) {
          M3dSolidType.CONE -> String.format(Locale.US, "%.1f cm", slantCone)
          M3dSolidType.FRUSTUM -> String.format(Locale.US, "%.1f cm", slantFrustum)
          else -> "N/A"
        },
    )
  )

  LabeledLabSlider(
    label = if (solid == M3dSolidType.FRUSTUM) "Large Top Radius R" else "Radius r",
    valueText = "${rBig.roundToInt()} cm",
    value = rBig,
    onValueChange = { rBig = it },
    valueRange = 4f..14f,
  )
  if (solid == M3dSolidType.FRUSTUM) {
    LabeledLabSlider(
      label = "Small Base Radius r",
      valueText = "${effectiveRSmall.roundToInt()} cm",
      value = effectiveRSmall,
      onValueChange = { rSmall = it },
      valueRange = 1f..(rBig - 1f).coerceAtLeast(2f),
    )
  }
  if (solid != M3dSolidType.SPHERE_HEMI) {
    LabeledLabSlider(
      label = "Vertical Height H",
      valueText = "${hVal.roundToInt()} cm",
      value = hVal,
      onValueChange = { hVal = it },
      valueRange = 4f..18f,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun SectorToConeNetMode() {
  var thetaDeg by remember { mutableIntStateOf(216) }
  var radiusR by remember { mutableFloatStateOf(10f) }

  val coneR = (thetaDeg / 360.0) * radiusR
  val coneL = radiusR.toDouble()
  val coneH = sqrt((coneL * coneL - coneR * coneR).coerceAtLeast(0.0))
  val arcL = (thetaDeg / 360.0) * 2.0 * PI * radiusR
  val sectorPeri = arcL + 2.0 * radiusR
  val coneVol = (1.0 / 3.0) * PI * coneR * coneR * coneH
  val coneCsa = PI * coneR * coneL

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
        .testTag("m3d_lab_fold_canvas")
  ) {
    val w = size.width
    val h = size.height
    val dashed = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    // Left: Flat 2D Circular Sector
    val secCx = w * 0.27f
    val secCy = h * 0.52f
    val secPx = (h * 0.34f * (radiusR / 15f)).coerceIn(32f, 56f)
    val startAng = -90f - thetaDeg / 2f
    drawArc(
      color = primary.copy(alpha = 0.18f),
      startAngle = startAng,
      sweepAngle = thetaDeg.toFloat(),
      useCenter = true,
      topLeft = Offset(secCx - secPx, secCy - secPx),
      size = Size(secPx * 2f, secPx * 2f),
    )
    drawArc(
      color = primary,
      startAngle = startAng,
      sweepAngle = thetaDeg.toFloat(),
      useCenter = true,
      topLeft = Offset(secCx - secPx, secCy - secPx),
      size = Size(secPx * 2f, secPx * 2f),
      style = Stroke(2.6f),
    )
    drawLabel("2D Sector R=${radiusR.roundToInt()}", secCx - 46f, 10f, labelStyle.copy(color = primary))
    drawLabel("θ = $thetaDeg°", secCx - 22f, h - 22f, subStyle.copy(color = secondary))

    // Arrow to right
    drawLine(secondary, Offset(w * 0.50f, secCy), Offset(w * 0.56f, secCy), strokeWidth = 3f)
    drawLabel("Fold", w * 0.50f, secCy - 18f, subStyle.copy(color = secondary))

    // Right: Folded 3D Cone
    val coneCx = w * 0.76f
    val baseY = h * 0.78f
    val ratioR = (coneR / coneL).toFloat().coerceIn(0.15f, 0.92f)
    val ratioH = (coneH / coneL).toFloat().coerceIn(0.15f, 0.95f)
    val coneRx = (w * 0.16f) * ratioR
    val coneTopY = baseY - (h * 0.58f) * ratioH

    val conePath = Path().apply {
      moveTo(coneCx, coneTopY)
      lineTo(coneCx - coneRx, baseY)
      lineTo(coneCx + coneRx, baseY)
      close()
    }
    drawPath(conePath, secondary.copy(alpha = 0.16f))
    drawOval(
      color = secondary,
      topLeft = Offset(coneCx - coneRx, baseY - 7f),
      size = Size(coneRx * 2f, 14f),
      style = Stroke(2.4f),
    )
    drawLine(ink, Offset(coneCx, coneTopY), Offset(coneCx - coneRx, baseY), strokeWidth = 2.8f)
    drawLine(ink, Offset(coneCx, coneTopY), Offset(coneCx + coneRx, baseY), strokeWidth = 2.8f)
    drawLine(errorColor, Offset(coneCx, coneTopY), Offset(coneCx, baseY), strokeWidth = 2.0f, pathEffect = dashed)

    drawLabel("3D Cone (l=R=${radiusR.roundToInt()})", coneCx - 48f, 10f, labelStyle.copy(color = secondary))
    drawLabel("h=${String.format(Locale.US, "%.1f", coneH)}", coneCx - 30f, (coneTopY + baseY) / 2f, subStyle.copy(color = errorColor))
    drawLabel("r=${String.format(Locale.US, "%.1f", coneR)}", coneCx - 16f, baseY + 10f, labelStyle.copy(color = primary))
  }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = thetaDeg == 216 && abs(radiusR - 10f) < 0.2f,
      onClick = {
        thetaDeg = 216
        radiusR = 10f
      },
      label = { Text("216°, R=10 → 6-8-10") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("m3d_lab_preset_6810"),
    )
    FilterChip(
      selected = thetaDeg == 288 && abs(radiusR - 15f) < 0.2f,
      onClick = {
        thetaDeg = 288
        radiusR = 15f
      },
      label = { Text("288°, R=15 → 12-9-15") },
      modifier = Modifier.minimumInteractiveComponentSize(),
    )
  }

  LabMetricBanner(
    listOf(
      "Cone r & h" to String.format(Locale.US, "%.1f / %.1f cm", coneR, coneH),
      "Sector Perim" to String.format(Locale.US, "%.1f cm", sectorPeri),
      "Cone Vol / CSA" to String.format(Locale.US, "%.0f / %.0f", coneVol, coneCsa),
    )
  )

  LabeledLabSlider(
    label = "Sector Central Angle θ",
    valueText = "$thetaDeg°",
    value = thetaDeg.toFloat(),
    onValueChange = { thetaDeg = it.roundToInt() },
    valueRange = 60f..300f,
  )
  LabeledLabSlider(
    label = "Sector Radius R (= Slant l)",
    valueText = "${radiusR.roundToInt()} cm",
    value = radiusR,
    onValueChange = { radiusR = it },
    valueRange = 6f..15f,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EarthLatitudeMode() {
  var latDeg by remember { mutableIntStateOf(60) }
  var lonADeg by remember { mutableIntStateOf(25) }
  var lonBDeg by remember { mutableIntStateOf(38) }
  var oppositeHemispheres by remember { mutableStateOf(true) }

  val earthR = 6400.0
  val piApprox = 22.0 / 7.0
  val smallR = earthR * cos(latDeg * PI / 180.0)
  val deltaLambda =
    if (oppositeHemispheres) (lonADeg + lonBDeg).coerceAtMost(180)
    else abs(lonBDeg - lonADeg)
  val latDistance = (deltaLambda / 360.0) * 2.0 * piApprox * smallR
  val eqDistance = (deltaLambda / 360.0) * 2.0 * piApprox * earthR

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val errorColor = MaterialTheme.colorScheme.error
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val textMeasurer = rememberTextMeasurer()

  Canvas(
    modifier =
      Modifier.fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(14.dp))
        .background(surfaceVariant.copy(alpha = 0.35f))
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(14.dp))
        .testTag("m3d_lab_earth_canvas")
  ) {
    val w = size.width
    val h = size.height
    val dashed = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
    val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
    val subStyle = TextStyle(color = muted, fontSize = 10.sp)

    fun drawLabel(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
      drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
    }

    val cx = w * 0.35f
    val cy = h * 0.52f
    val globeR = h * 0.39f
    drawCircle(primary.copy(alpha = 0.08f), radius = globeR, center = Offset(cx, cy))
    drawCircle(ink, radius = globeR, center = Offset(cx, cy), style = Stroke(2.4f))

    // Polar Axis & Equator
    drawLine(outline, Offset(cx, cy - globeR), Offset(cx, cy + globeR), strokeWidth = 1.6f, pathEffect = dashed)
    drawOval(
      color = outline,
      topLeft = Offset(cx - globeR, cy - globeR * 0.16f),
      size = Size(globeR * 2f, globeR * 0.32f),
      style = Stroke(1.8f, pathEffect = dashed),
    )

    // Parallel of Latitude alpha N
    val latRad = latDeg * PI / 180.0
    val latY = cy - globeR * sin(latRad).toFloat()
    val latRx = globeR * cos(latRad).toFloat()
    drawOval(
      color = primary,
      topLeft = Offset(cx - latRx, latY - (latRx * 0.16f).coerceAtLeast(3f)),
      size = Size(latRx * 2f, (latRx * 0.32f).coerceAtLeast(6f)),
      style = Stroke(2.6f),
    )
    drawLine(secondary, Offset(cx, latY), Offset(cx + latRx, latY), strokeWidth = 2.6f)
    drawLine(errorColor, Offset(cx, cy), Offset(cx + latRx, latY), strokeWidth = 2.0f, pathEffect = dashed)

    drawLabel("N", cx - 4f, cy - globeR - 14f, subStyle)
    drawLabel("0° Eq", cx - globeR - 36f, cy - 6f, subStyle)
    drawLabel("r = R cos $latDeg°", cx + latRx + 6f, latY - 8f, labelStyle.copy(color = primary))

    val rx = w * 0.65f
    drawLabel("Earth R = 6,400 km", rx, h * 0.16f, labelStyle)
    drawLabel(if (oppositeHemispheres) "Opp: ADD Δλ = $deltaLambda°" else "Same: SUB Δλ = $deltaLambda°", rx, h * 0.36f, subStyle.copy(color = secondary))
    drawLabel("Small r = ${smallR.roundToInt()} km", rx, h * 0.56f, labelStyle.copy(color = primary))
    drawLabel("Meridian R = 6,400 km", rx, h * 0.74f, subStyle.copy(color = errorColor))
  }

  FilterChip(
    selected = oppositeHemispheres,
    onClick = { oppositeHemispheres = !oppositeHemispheres },
    label = {
      Text(
        if (oppositeHemispheres) "Opposite Sides (West & East → ADD Longitudes)"
        else "Same Side (Both East → SUBTRACT Longitudes)"
      )
    },
    modifier = Modifier.minimumInteractiveComponentSize().testTag("m3d_lab_earth_opp"),
  )

  LabMetricBanner(
    listOf(
      "Parallel Radius r" to "${smallR.roundToInt()} km",
      "Latitude Arc d" to "${latDistance.roundToInt()} km",
      "Equator Same Δλ" to "${eqDistance.roundToInt()} km",
    )
  )

  ScientificText(
    if (oppositeHemispheres) {
      "Stations (${latDeg}°N, ${lonADeg}°W) & (${latDeg}°N, ${lonBDeg}°E): Δλ = ${lonADeg}° + ${lonBDeg}° = $deltaLambda°."
    } else {
      "Stations (${latDeg}°N, ${lonADeg}°E) & (${latDeg}°N, ${lonBDeg}°E): Δλ = |${lonBDeg}° − ${lonADeg}°| = $deltaLambda°."
    },
    style = MaterialTheme.typography.bodySmall,
  )

  LabeledLabSlider(
    label = "Latitude α° N",
    valueText = "${latDeg}°N",
    value = latDeg.toFloat(),
    onValueChange = { latDeg = it.roundToInt() },
    valueRange = 0f..75f,
  )
  LabeledLabSlider(
    label = if (oppositeHemispheres) "Station A West Longitude" else "Station A East Longitude",
    valueText = "$lonADeg°",
    value = lonADeg.toFloat(),
    onValueChange = { lonADeg = it.roundToInt() },
    valueRange = 5f..60f,
  )
  LabeledLabSlider(
    label = "Station B East Longitude",
    valueText = "$lonBDeg°",
    value = lonBDeg.toFloat(),
    onValueChange = { lonBDeg = it.roundToInt() },
    valueRange = 5f..60f,
  )
}
