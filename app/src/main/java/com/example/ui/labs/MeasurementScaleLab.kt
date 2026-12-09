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
import androidx.compose.runtime.mutableIntStateOf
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
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ScientificText
import com.example.ui.theme.semanticColors
import java.util.Locale
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.roundToInt

private enum class PrecisionInstrument {
  MICROMETER,
  VERNIER,
}

/**
 * Dual-instrument precision measurement virtual bench for phys_01_units:
 * - Micrometer Screw Gauge (pitch 0.5 mm, 50 circular divisions, LC = 0.01 mm)
 * - Vernier Caliper (10 vernier divisions = 9 main mm, LC = 0.01 cm)
 * Supports Closed-Jaw Zero-Error inspection reproducing exact WAEC/JAMB sign rules.
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun MeasurementScaleLab() {
  var instrument by remember { mutableStateOf(PrecisionInstrument.MICROMETER) }
  var closedJawCheck by remember { mutableStateOf(false) }

  // Micrometer state (mm)
  var sleeveMm by remember { mutableFloatStateOf(3.5f) }
  var thimbleDiv by remember { mutableIntStateOf(28) }
  var microZeroErrorMm by remember { mutableFloatStateOf(0.03f) }

  // Vernier state (cm)
  var vernierMainMm by remember { mutableIntStateOf(24) } // 2.4 cm (0.1 cm steps)
  var vernierDiv by remember { mutableIntStateOf(7) } // 0..9 (x 0.01 cm)
  var vernierZeroErrorDiv by remember { mutableIntStateOf(-3) } // -8..+8 (x 0.01 cm)

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val errorColor = MaterialTheme.colorScheme.error
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val surfaceColor = MaterialTheme.colorScheme.surface
  val onSurface = MaterialTheme.colorScheme.onSurface
  val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val semantics = MaterialTheme.semanticColors

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      FilterChip(
        selected = instrument == PrecisionInstrument.MICROMETER,
        onClick = { instrument = PrecisionInstrument.MICROMETER },
        label = { Text("Micrometer (0.01 mm)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("lab_mode_micrometer"),
      )
      FilterChip(
        selected = instrument == PrecisionInstrument.VERNIER,
        onClick = { instrument = PrecisionInstrument.VERNIER },
        label = { Text("Vernier (0.01 cm)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("lab_mode_vernier"),
      )
      FilterChip(
        selected = closedJawCheck,
        onClick = { closedJawCheck = !closedJawCheck },
        label = { Text(if (closedJawCheck) "Jaws Closed (Zero Check)" else "Check Zero Error") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("lab_toggle_zero_check"),
      )
    }

    when (instrument) {
      PrecisionInstrument.MICROMETER -> {
        val observed = sleeveMm + thimbleDiv * 0.01f
        val trueReading = observed - microZeroErrorMm
        val zeroDivSigned = (microZeroErrorMm * 100f).roundToInt()
        val siMetres = trueReading / 1000.0
        val desc =
          if (closedJawCheck) {
            "Micrometer closed-jaw zero error check showing ${String.format(Locale.US, "%+.2f mm", microZeroErrorMm)}"
          } else {
            "Micrometer scale showing sleeve ${String.format(Locale.US, "%.1f mm", sleeveMm)} and thimble division $thimbleDiv"
          }

        LabMetricBanner(
          if (closedJawCheck) {
            listOf(
              "Jaw State" to "CLOSED",
              "Zero Error (e₀)" to String.format(Locale.US, "%+.2f mm", microZeroErrorMm),
              "Correction" to String.format(Locale.US, "%+.2f mm", -microZeroErrorMm),
            )
          } else {
            listOf(
              "Observed" to String.format(Locale.US, "%.2f mm", observed),
              "Zero Error" to String.format(Locale.US, "%+.2f mm", microZeroErrorMm),
              "True Reading" to String.format(Locale.US, "%.2f mm", trueReading),
            )
          }
        )

        MicrometerScaleCanvas(
          sleeveMm = sleeveMm,
          thimbleDiv = thimbleDiv,
          zeroErrorDiv = zeroDivSigned,
          closedJawCheck = closedJawCheck,
          accentColor = primary,
          highlightColor = if (closedJawCheck && zeroDivSigned != 0) errorColor else semantics.success,
          barrelFill = surfaceVariant,
          thimbleFill = surfaceColor,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          borderColor = outline,
          modifier =
            Modifier.fillMaxWidth()
              .height(178.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
              .semantics { contentDescription = desc }
              .testTag("micrometer_scale_canvas"),
        )

        if (!closedJawCheck) {
          LabeledLabSlider(
            label = "Main Sleeve Reading (0.5 mm steps)",
            valueText = String.format(Locale.US, "%.1f mm", sleeveMm),
            value = sleeveMm,
            onValueChange = { sleeveMm = (it * 2f).roundToInt() / 2f },
            valueRange = 0f..10f,
          )
          LabeledLabSlider(
            label = "Thimble Circular Scale (×0.01 mm)",
            valueText = "$thimbleDiv div (${String.format(Locale.US, "%.2f mm", thimbleDiv * 0.01f)})",
            value = thimbleDiv.toFloat(),
            onValueChange = { thimbleDiv = it.roundToInt().coerceIn(0, 49) },
            valueRange = 0f..49f,
          )
        }
        LabeledLabSlider(
          label = "Instrument Zero Error (e₀)",
          valueText = String.format(Locale.US, "%+.2f mm", microZeroErrorMm),
          value = microZeroErrorMm,
          onValueChange = { microZeroErrorMm = (it * 100f).roundToInt() / 100f },
          valueRange = -0.10f..0.10f,
        )

        Surface(
          color = MaterialTheme.colorScheme.background,
          shape = RoundedCornerShape(10.dp),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp)),
        ) {
          Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = if (closedJawCheck) "ZERO-ERROR INSPECTION RULE" else "LIVE SCALE CALCULATION & SI UNIT",
              style = MaterialTheme.typography.labelSmall,
              color = primary,
              fontWeight = FontWeight.Bold,
            )
            if (closedJawCheck) {
              val ruleText =
                when {
                  zeroDivSigned > 0 ->
                    "Thimble 0 lies $zeroDivSigned div BELOW the datum line -> positive error e₀ = +${String.format(Locale.US, "%.2f", microZeroErrorMm)} mm. Subtract from observed readings."
                  zeroDivSigned < 0 ->
                    "Thimble 0 lies ${abs(zeroDivSigned)} div ABOVE the datum line (division ${50 + zeroDivSigned} aligns) -> negative error e₀ = ${String.format(Locale.US, "%.2f", microZeroErrorMm)} mm. Add ${String.format(Locale.US, "%.2f", abs(microZeroErrorMm))} mm to observed readings."
                  else ->
                    "Thimble 0 aligns exactly with the sleeve datum line -> zero error e₀ = 0.00 mm (no correction needed)."
                }
              ScientificText(ruleText, style = MaterialTheme.typography.bodySmall)
            } else {
              ScientificText(
                text =
                  "Observed = ${String.format(Locale.US, "%.1f", sleeveMm)} + ($thimbleDiv × 0.01) = ${String.format(Locale.US, "%.2f mm", observed)}",
                style = MaterialTheme.typography.bodySmall,
              )
              ScientificText(
                text =
                  "True = ${String.format(Locale.US, "%.2f", observed)} − (${String.format(Locale.US, "%+.2f", microZeroErrorMm)}) = ${String.format(Locale.US, "%.2f mm", trueReading)} = ${formatSiMetres(siMetres)}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = "WAEC Paper 3 rule: Record every micrometer reading to 2 d.p. in mm (e.g., 4.00 mm, not 4 mm).",
                style = MaterialTheme.typography.labelSmall,
                color = onSurfaceVariant,
              )
            }
          }
        }
      }

      PrecisionInstrument.VERNIER -> {
        val mainCm = vernierMainMm * 0.1f
        val observedCm = mainCm + vernierDiv * 0.01f
        val zeroErrorCm = vernierZeroErrorDiv * 0.01f
        val trueCm = observedCm - zeroErrorCm
        val siMetres = trueCm / 100.0
        val desc =
          if (closedJawCheck) {
            "Vernier caliper closed-jaw zero error check showing ${String.format(Locale.US, "%+.2f cm", zeroErrorCm)}"
          } else {
            "Vernier caliper scale showing main ${String.format(Locale.US, "%.1f cm", mainCm)} and coinciding division $vernierDiv"
          }

        LabMetricBanner(
          if (closedJawCheck) {
            listOf(
              "Jaw State" to "CLOSED",
              "Zero Error (e₀)" to String.format(Locale.US, "%+.2f cm", zeroErrorCm),
              "Correction" to String.format(Locale.US, "%+.2f cm", -zeroErrorCm),
            )
          } else {
            listOf(
              "Observed" to String.format(Locale.US, "%.2f cm", observedCm),
              "Zero Error" to String.format(Locale.US, "%+.2f cm", zeroErrorCm),
              "True Length" to String.format(Locale.US, "%.2f cm", trueCm),
            )
          }
        )

        VernierScaleCanvas(
          mainMm = vernierMainMm,
          vernierDiv = vernierDiv,
          zeroErrorDiv = vernierZeroErrorDiv,
          closedJawCheck = closedJawCheck,
          accentColor = secondary,
          highlightColor = if (closedJawCheck && vernierZeroErrorDiv != 0) errorColor else semantics.success,
          beamFill = surfaceVariant,
          sliderFill = surfaceColor,
          inkColor = onSurface,
          mutedInk = onSurfaceVariant,
          borderColor = outline,
          modifier =
            Modifier.fillMaxWidth()
              .height(178.dp)
              .clip(RoundedCornerShape(12.dp))
              .background(MaterialTheme.colorScheme.background)
              .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
              .semantics { contentDescription = desc }
              .testTag("vernier_scale_canvas"),
        )

        if (!closedJawCheck) {
          LabeledLabSlider(
            label = "Main Scale Mark Before Vernier 0 (0.1 cm)",
            valueText = String.format(Locale.US, "%.1f cm", mainCm),
            value = vernierMainMm.toFloat(),
            onValueChange = { vernierMainMm = it.roundToInt().coerceIn(0, 60) },
            valueRange = 0f..60f,
          )
          LabeledLabSlider(
            label = "Coinciding Vernier Division (×0.01 cm)",
            valueText = "$vernierDiv div (${String.format(Locale.US, "%.2f cm", vernierDiv * 0.01f)})",
            value = vernierDiv.toFloat(),
            onValueChange = { vernierDiv = it.roundToInt().coerceIn(0, 9) },
            valueRange = 0f..9f,
          )
        }
        LabeledLabSlider(
          label = "Instrument Zero Error (e₀)",
          valueText = String.format(Locale.US, "%+.2f cm", zeroErrorCm),
          value = vernierZeroErrorDiv.toFloat(),
          onValueChange = { vernierZeroErrorDiv = it.roundToInt().coerceIn(-8, 8) },
          valueRange = -8f..8f,
        )

        Surface(
          color = MaterialTheme.colorScheme.background,
          shape = RoundedCornerShape(10.dp),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp)),
        ) {
          Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
          ) {
            Text(
              text = if (closedJawCheck) "ZERO-ERROR INSPECTION RULE" else "LIVE SCALE CALCULATION & SI UNIT",
              style = MaterialTheme.typography.labelSmall,
              color = secondary,
              fontWeight = FontWeight.Bold,
            )
            if (closedJawCheck) {
              val ruleText =
                when {
                  vernierZeroErrorDiv > 0 ->
                    "Vernier 0 lies RIGHT of main 0 and vernier mark $vernierZeroErrorDiv coincides -> e₀ = +${String.format(Locale.US, "%.2f", zeroErrorCm)} cm. Subtract from observed."
                  vernierZeroErrorDiv < 0 -> {
                    val coinciding = 10 + vernierZeroErrorDiv
                    "Vernier 0 lies LEFT of main 0 and vernier mark $coinciding coincides -> e₀ = −(10 − $coinciding) × 0.01 = ${String.format(Locale.US, "%.2f", zeroErrorCm)} cm. Add ${String.format(Locale.US, "%.2f", abs(zeroErrorCm))} cm."
                  }
                  else ->
                    "Vernier 0 aligns exactly with main scale 0 -> zero error e₀ = 0.00 cm."
                }
              ScientificText(ruleText, style = MaterialTheme.typography.bodySmall)
            } else {
              ScientificText(
                text =
                  "Observed = ${String.format(Locale.US, "%.1f", mainCm)} + ($vernierDiv × 0.01) = ${String.format(Locale.US, "%.2f cm", observedCm)}",
                style = MaterialTheme.typography.bodySmall,
              )
              ScientificText(
                text =
                  "True = ${String.format(Locale.US, "%.2f", observedCm)} − (${String.format(Locale.US, "%+.2f", zeroErrorCm)}) = ${String.format(Locale.US, "%.2f cm", trueCm)} = ${formatSiMetres(siMetres)}",
                style = MaterialTheme.typography.bodySmall,
                fontWeight = FontWeight.SemiBold,
              )
              Text(
                text = "Notice 10 vernier divisions = 9 mm (0.9 cm), so only division $vernierDiv lines up directly with a main-scale tick.",
                style = MaterialTheme.typography.labelSmall,
                color = onSurfaceVariant,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun MicrometerScaleCanvas(
  sleeveMm: Float,
  thimbleDiv: Int,
  zeroErrorDiv: Int,
  closedJawCheck: Boolean,
  accentColor: Color,
  highlightColor: Color,
  barrelFill: Color,
  thimbleFill: Color,
  inkColor: Color,
  mutedInk: Color,
  borderColor: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp)
  val tagStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val datumY = h * 0.54f
    val sleeveLeft = w * 0.06f
    val sleeveTop = datumY - h * 0.21f
    val sleeveHeight = h * 0.42f

    val effectiveSleeveMm = if (closedJawCheck) 0f else sleeveMm
    val alignedDiv =
      if (closedJawCheck) {
        ((zeroErrorDiv % 50) + 50) % 50
      } else {
        thimbleDiv
      }

    // Thimble front edge positioned smoothly along available sleeve width
    val zeroX = sleeveLeft + w * 0.08f
    val pxPerMm = (w * 0.44f) / 10.5f
    val thimbleEdgeX = (zeroX + effectiveSleeveMm * pxPerMm + 4.dp.toPx()).coerceIn(zeroX + 3.dp.toPx(), w * 0.62f)
    val thimbleBevelW = w * 0.065f
    val thimbleBodyRight = w * 0.94f
    val thimbleTop = datumY - h * 0.36f
    val thimbleHeight = h * 0.72f

    // Header caption inside canvas
    val titleText =
      if (closedJawCheck) "MICROMETER — CLOSED-JAW ZERO CHECK" else "MICROMETER SLEEVE & THIMBLE (LC = 0.01 mm)"
    val measuredTitle = textMeasurer.measure(titleText, style = tagStyle.copy(color = mutedInk))
    drawText(measuredTitle, topLeft = Offset(sleeveLeft, h * 0.06f))

    // Draw fixed sleeve barrel clipped to the left of the thimble edge
    drawRect(
      color = barrelFill,
      topLeft = Offset(sleeveLeft, sleeveTop),
      size = Size(thimbleEdgeX - sleeveLeft, sleeveHeight),
    )
    drawRect(
      color = borderColor,
      topLeft = Offset(sleeveLeft, sleeveTop),
      size = Size(thimbleEdgeX - sleeveLeft, sleeveHeight),
      style = Stroke(width = 1.4.dp.toPx()),
    )

    // Horizontal datum line across sleeve
    drawLine(
      color = accentColor,
      start = Offset(sleeveLeft + 6.dp.toPx(), datumY),
      end = Offset(thimbleEdgeX + thimbleBevelW * 0.95f, datumY),
      strokeWidth = 2.dp.toPx(),
    )

    clipRect(left = sleeveLeft, top = sleeveTop, right = thimbleEdgeX, bottom = sleeveTop + sleeveHeight) {
      for (mm in 0..10) {
        val x = zeroX + mm * pxPerMm
        val isMajor = mm % 5 == 0
        val upperLen = if (isMajor) sleeveHeight * 0.34f else sleeveHeight * 0.22f
        drawLine(
          color = inkColor,
          start = Offset(x, datumY),
          end = Offset(x, datumY - upperLen),
          strokeWidth = if (isMajor) 1.8.dp.toPx() else 1.2.dp.toPx(),
        )
        if (isMajor) {
          val lbl = textMeasurer.measure("$mm", style = labelStyle.copy(color = inkColor, fontWeight = FontWeight.Bold))
          drawText(
            lbl,
            topLeft = Offset(x - lbl.size.width / 2f, datumY - upperLen - lbl.size.height - 1.dp.toPx()),
          )
        }
        // Lower 0.5 mm half-millimetre tick
        if (mm < 10) {
          val halfX = x + pxPerMm * 0.5f
          val isLastHalfVisible = !closedJawCheck && abs((mm + 0.5f) - sleeveMm) < 0.01f
          drawLine(
            color = if (isLastHalfVisible) highlightColor else inkColor.copy(alpha = 0.85f),
            start = Offset(halfX, datumY),
            end = Offset(halfX, datumY + sleeveHeight * 0.26f),
            strokeWidth = if (isLastHalfVisible) 2.2.dp.toPx() else 1.1.dp.toPx(),
          )
        }
      }
    }

    // Bevelled left cone of rotating thimble
    val bevelPath =
      Path().apply {
        moveTo(thimbleEdgeX, sleeveTop - 2.dp.toPx())
        lineTo(thimbleEdgeX + thimbleBevelW, thimbleTop)
        lineTo(thimbleEdgeX + thimbleBevelW, thimbleTop + thimbleHeight)
        lineTo(thimbleEdgeX, sleeveTop + sleeveHeight + 2.dp.toPx())
        close()
      }
    drawPath(bevelPath, color = thimbleFill)
    drawPath(bevelPath, color = borderColor, style = Stroke(width = 1.4.dp.toPx()))

    // Main rotating thimble cylinder
    val bodyLeft = thimbleEdgeX + thimbleBevelW
    drawRect(
      color = thimbleFill,
      topLeft = Offset(bodyLeft, thimbleTop),
      size = Size((thimbleBodyRight - bodyLeft).coerceAtLeast(24f), thimbleHeight),
    )
    drawRect(
      color = borderColor,
      topLeft = Offset(bodyLeft, thimbleTop),
      size = Size((thimbleBodyRight - bodyLeft).coerceAtLeast(24f), thimbleHeight),
      style = Stroke(width = 1.4.dp.toPx()),
    )

    // Circular thimble divisions (WAEC convention: numbers increase going UPWARD;
    // positive zero error puts 0 BELOW datum, negative zero error puts 0 ABOVE datum)
    val divSpacing = (thimbleHeight * 0.44f) / 7f
    clipRect(left = bodyLeft, top = thimbleTop + 2.dp.toPx(), right = thimbleBodyRight, bottom = thimbleTop + thimbleHeight - 2.dp.toPx()) {
      for (delta in -7..7) {
        val divNum = ((alignedDiv + delta) % 50 + 50) % 50
        val y = datumY - delta * divSpacing
        val isAligned = delta == 0
        val isZeroMark = divNum == 0
        val isFive = divNum % 5 == 0
        val tickLen =
          when {
            isAligned -> (thimbleBodyRight - bodyLeft) * 0.44f
            isFive -> (thimbleBodyRight - bodyLeft) * 0.34f
            else -> (thimbleBodyRight - bodyLeft) * 0.21f
          }
        val tickColor =
          when {
            isAligned -> highlightColor
            closedJawCheck && isZeroMark -> accentColor
            else -> inkColor
          }
        drawLine(
          color = tickColor,
          start = Offset(bodyLeft, y),
          end = Offset(bodyLeft + tickLen, y),
          strokeWidth = if (isAligned || (closedJawCheck && isZeroMark)) 2.4.dp.toPx() else 1.1.dp.toPx(),
        )
        if (isFive || isAligned) {
          val text = if (closedJawCheck && isZeroMark) "0 (ref)" else "$divNum"
          val lbl =
            textMeasurer.measure(
              text,
              style =
                labelStyle.copy(
                  color = tickColor,
                  fontWeight = if (isAligned || isZeroMark) FontWeight.Bold else FontWeight.Normal,
                ),
            )
          drawText(lbl, topLeft = Offset(bodyLeft + tickLen + 4.dp.toPx(), y - lbl.size.height / 2f))
        }
      }
    }

    // Small footer annotation
    val footer =
      if (closedJawCheck) {
        when {
          zeroErrorDiv > 0 -> "0 is $zeroErrorDiv div BELOW datum (+${String.format(Locale.US, "%.2f", zeroErrorDiv * 0.01f)} mm)"
          zeroErrorDiv < 0 -> "0 is ${abs(zeroErrorDiv)} div ABOVE datum (${String.format(Locale.US, "%.2f", zeroErrorDiv * 0.01f)} mm)"
          else -> "0 aligns with datum (0.00 mm)"
        }
      } else {
        "Upper = 1.0 mm  •  Lower = 0.5 mm  •  Aligned thimble = $alignedDiv"
      }
    val measuredFooter = textMeasurer.measure(footer, style = labelStyle.copy(color = mutedInk))
    drawText(measuredFooter, topLeft = Offset(sleeveLeft, h - measuredFooter.size.height - 6.dp.toPx()))
  }
}

@Composable
private fun VernierScaleCanvas(
  mainMm: Int,
  vernierDiv: Int,
  zeroErrorDiv: Int,
  closedJawCheck: Boolean,
  accentColor: Color,
  highlightColor: Color,
  beamFill: Color,
  sliderFill: Color,
  inkColor: Color,
  mutedInk: Color,
  borderColor: Color,
  modifier: Modifier = Modifier,
) {
  val textMeasurer = rememberTextMeasurer()
  val labelStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 10.sp)
  val tagStyle = MaterialTheme.typography.labelSmall.copy(fontSize = 9.5.sp, fontWeight = FontWeight.Bold)

  Canvas(modifier = modifier) {
    val w = size.width
    val h = size.height
    val marginX = w * 0.06f
    val innerW = w - 2f * marginX

    val beamTop = h * 0.24f
    val beamH = h * 0.26f
    val splitY = beamTop + beamH
    val vernierH = h * 0.27f

    // Exact observed position in mm (1 cm = 10 mm)
    val vernierZeroPosMm =
      if (closedJawCheck) {
        zeroErrorDiv * 0.1f
      } else {
        mainMm + vernierDiv * 0.1f
      }

    val coincidingMark =
      if (closedJawCheck) {
        when {
          zeroErrorDiv > 0 -> zeroErrorDiv
          zeroErrorDiv < 0 -> 10 + zeroErrorDiv
          else -> 0
        }
      } else {
        vernierDiv
      }

    // Zoomed viewport spanning ~16 mm so 0.1 mm vernier offset is visually readable on narrow phones
    val windowSpanMm = 16.0f
    val windowStartMm =
      if (closedJawCheck) {
        -2.5f
      } else {
        (mainMm - 3).toFloat()
      }
    val pxPerMm = innerW / windowSpanMm
    fun mmToX(mm: Float): Float = marginX + (mm - windowStartMm) * pxPerMm

    val titleText =
      if (closedJawCheck) "VERNIER CALIPER — CLOSED-JAW ZERO CHECK" else "VERNIER CALIPER ZOOMED SCALE (10 VSD = 9 mm)"
    val measuredTitle = textMeasurer.measure(titleText, style = tagStyle.copy(color = mutedInk))
    drawText(measuredTitle, topLeft = Offset(marginX, h * 0.06f))

    // Fixed main scale beam (cm)
    drawRect(color = beamFill, topLeft = Offset(marginX, beamTop), size = Size(innerW, beamH))
    drawRect(color = borderColor, topLeft = Offset(marginX, beamTop), size = Size(innerW, beamH), style = Stroke(1.3.dp.toPx()))

    clipRect(left = marginX, top = beamTop, right = marginX + innerW, bottom = splitY) {
      val firstTick = floor(windowStartMm).toInt().coerceAtLeast(0)
      val lastTick = (windowStartMm + windowSpanMm).toInt() + 1
      for (mm in firstTick..lastTick) {
        val x = mmToX(mm.toFloat())
        val isCm = mm % 10 == 0
        val isHalfCm = mm % 5 == 0
        val tickH =
          when {
            isCm -> beamH * 0.56f
            isHalfCm -> beamH * 0.42f
            else -> beamH * 0.28f
          }
        val isZeroRef = closedJawCheck && mm == 0
        drawLine(
          color = if (isZeroRef) accentColor else inkColor,
          start = Offset(x, splitY),
          end = Offset(x, splitY - tickH),
          strokeWidth = if (isCm || isZeroRef) 2.dp.toPx() else 1.1.dp.toPx(),
        )
        if (isCm || isHalfCm) {
          val cmLabel = if (isCm) "${mm / 10} cm" else String.format(Locale.US, "%.1f", mm / 10f)
          val lbl =
            textMeasurer.measure(
              cmLabel,
              style = labelStyle.copy(color = if (isZeroRef) accentColor else inkColor, fontWeight = if (isCm) FontWeight.Bold else FontWeight.Normal),
            )
          drawText(lbl, topLeft = Offset(x - lbl.size.width / 2f, beamTop + 3.dp.toPx()))
        }
      }
    }

    // Sliding vernier carriage (10 divisions = 9.0 mm -> each VSD = 0.9 mm)
    val vernierLeftX = (mmToX(vernierZeroPosMm) - 0.8f * pxPerMm).coerceAtLeast(marginX)
    val vernierRightX = (mmToX(vernierZeroPosMm + 9.0f) + 0.8f * pxPerMm).coerceAtMost(marginX + innerW)
    drawRect(
      color = sliderFill,
      topLeft = Offset(vernierLeftX, splitY),
      size = Size((vernierRightX - vernierLeftX).coerceAtLeast(24f), vernierH),
    )
    drawRect(
      color = borderColor,
      topLeft = Offset(vernierLeftX, splitY),
      size = Size((vernierRightX - vernierLeftX).coerceAtLeast(24f), vernierH),
      style = Stroke(1.3.dp.toPx()),
    )

    clipRect(left = marginX, top = splitY, right = marginX + innerW, bottom = splitY + vernierH) {
      for (k in 0..10) {
        val x = mmToX(vernierZeroPosMm + k * 0.9f)
        val isCoinciding = k == coincidingMark
        val isZero = k == 0
        val isFive = k % 5 == 0
        val tickH =
          when {
            isCoinciding -> vernierH * 0.56f
            isFive -> vernierH * 0.46f
            else -> vernierH * 0.32f
          }
        val tickColor =
          when {
            isCoinciding -> highlightColor
            isZero -> accentColor
            else -> inkColor
          }
        drawLine(
          color = tickColor,
          start = Offset(x, splitY),
          end = Offset(x, splitY + tickH),
          strokeWidth = if (isCoinciding || isZero) 2.3.dp.toPx() else 1.1.dp.toPx(),
        )
        if (k % 2 == 0 || isCoinciding || k == 5) {
          val lbl =
            textMeasurer.measure(
              "$k",
              style = labelStyle.copy(color = tickColor, fontWeight = if (isCoinciding || isZero) FontWeight.Bold else FontWeight.Normal),
            )
          drawText(lbl, topLeft = Offset(x - lbl.size.width / 2f, splitY + vernierH - lbl.size.height - 2.dp.toPx()))
        }
      }
    }

    // Vertical dashed alignment indicator on the exact coinciding division
    val alignX = mmToX(vernierZeroPosMm + coincidingMark * 0.9f)
    if (alignX in marginX..(marginX + innerW)) {
      drawLine(
        color = highlightColor,
        start = Offset(alignX, beamTop - 4.dp.toPx()),
        end = Offset(alignX, splitY + vernierH + 5.dp.toPx()),
        strokeWidth = 1.6.dp.toPx(),
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f)),
      )
    }

    val footer =
      if (closedJawCheck) {
        when {
          zeroErrorDiv > 0 -> "Vernier 0 is RIGHT of main 0 • Mark $coincidingMark coincides (+${String.format(Locale.US, "%.2f", zeroErrorDiv * 0.01f)} cm)"
          zeroErrorDiv < 0 -> "Vernier 0 is LEFT of main 0 • Mark $coincidingMark coincides (${String.format(Locale.US, "%.2f", zeroErrorDiv * 0.01f)} cm)"
          else -> "Vernier 0 coincides with main 0 (0.00 cm)"
        }
      } else {
        "Dashed guide: vernier mark $vernierDiv coincides with main ${String.format(Locale.US, "%.1f cm", (mainMm + vernierDiv) / 10f)}"
      }
    val measuredFooter = textMeasurer.measure(footer, style = labelStyle.copy(color = mutedInk))
    drawText(measuredFooter, topLeft = Offset(marginX, h - measuredFooter.size.height - 6.dp.toPx()))
  }
}

private fun formatSiMetres(valueMetres: Double): String {
  if (abs(valueMetres) < 1e-9) return "0.00 m"
  val exp = floor(kotlin.math.log10(abs(valueMetres))).toInt()
  val mantissa = valueMetres / Math.pow(10.0, exp.toDouble())
  return String.format(Locale.US, "%.3f × 10^%d m", mantissa, exp)
}
