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
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextMeasurer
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
import kotlin.math.atan
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class ForcesLabMode {
  MOMENTS_RULE,
  COLLISION_BENCH,
  ROUGH_INCLINE,
}

/**
 * Three-mode interactive Dynamics, Momentum & Equilibrium Virtual Lab for phys_04_newton_equilibrium:
 * 1. Uniform 100 cm Metre-Rule Moments & Knife-Edge Balance (with toggleable rule weight at 50 cm)
 * 2. 1D Trolley Collision Bench (Perfectly Inelastic vs Elastic — live p & K.E. conservation bars)
 * 3. Rough Inclined Plane & Solid Friction Free-Body Bench (angle of repose θ_c = tan⁻¹(μ_s))
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ForcesMomentumMomentsLab() {
  var mode by remember { mutableStateOf(ForcesLabMode.MOMENTS_RULE) }

  // Mode 1: Uniform 100 cm metre rule moments
  var f1 by remember { mutableFloatStateOf(3.0f) }
  var x1 by remember { mutableFloatStateOf(20f) }
  var pivotX by remember { mutableFloatStateOf(40f) }
  var f2 by remember { mutableFloatStateOf(2.0f) }
  var x2 by remember { mutableFloatStateOf(60f) }
  var includeRuleWeight by remember { mutableStateOf(true) }
  val ruleWeight = if (includeRuleWeight) 2.0f else 0f // 200 g uniform wooden rule at 50 cm

  // Mode 2: 1D trolley collision
  var m1 by remember { mutableFloatStateOf(3.0f) }
  var u1 by remember { mutableFloatStateOf(6.0f) }
  var m2 by remember { mutableFloatStateOf(2.0f) }
  var u2 by remember { mutableFloatStateOf(-4.0f) }
  var elasticMode by remember { mutableStateOf(false) }

  // Mode 3: Rough inclined plane
  var inclineDeg by remember { mutableFloatStateOf(30f) }
  var blockMass by remember { mutableFloatStateOf(10f) }
  var muStatic by remember { mutableFloatStateOf(0.50f) }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val onSurfaceVariant = MaterialTheme.colorScheme.onSurfaceVariant
  val outline = MaterialTheme.colorScheme.outlineVariant
  val semantics = MaterialTheme.semanticColors
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      modifier = Modifier.fillMaxWidth(),
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
      FilterChip(
        selected = mode == ForcesLabMode.MOMENTS_RULE,
        onClick = { mode = ForcesLabMode.MOMENTS_RULE },
        label = { Text("Moments Rule") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_mode_moments"),
      )
      FilterChip(
        selected = mode == ForcesLabMode.COLLISION_BENCH,
        onClick = { mode = ForcesLabMode.COLLISION_BENCH },
        label = { Text("Collisions") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_mode_collision"),
      )
      FilterChip(
        selected = mode == ForcesLabMode.ROUGH_INCLINE,
        onClick = { mode = ForcesLabMode.ROUGH_INCLINE },
        label = { Text("Rough Ramp") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_mode_incline"),
      )
    }

    when (mode) {
      ForcesLabMode.MOMENTS_RULE -> {
        val d1 = x1 - pivotX // negative => ACW
        val d2 = x2 - pivotX // positive => CW
        val dRule = 50f - pivotX
        val signedTorqueNcm = f1 * d1 + f2 * d2 + ruleWeight * dRule
        val acwNcm =
          (if (d1 < 0) f1 * abs(d1) else 0f) +
            (if (d2 < 0) f2 * abs(d2) else 0f) +
            (if (dRule < 0) ruleWeight * abs(dRule) else 0f)
        val cwNcm =
          (if (d1 > 0) f1 * d1 else 0f) +
            (if (d2 > 0) f2 * d2 else 0f) +
            (if (dRule > 0) ruleWeight * dRule else 0f)
        val pivotReaction = f1 + f2 + ruleWeight
        val balanced = abs(signedTorqueNcm) <= 3.0f
        val tiltDeg = (signedTorqueNcm / 14f).coerceIn(-12f, 12f)
        val statusText =
          when {
            balanced -> "BALANCED ✓"
            signedTorqueNcm > 0 -> "TILTS CW"
            else -> "TILTS ACW"
          }

        LabMetricBanner(
          listOf(
            "ACW / CW" to String.format(Locale.US, "%.0f / %.0f N·cm", acwNcm, cwNcm),
            "Pivot R" to String.format(Locale.US, "%.1f N", pivotReaction),
            "State" to statusText,
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(
            selected = includeRuleWeight,
            onClick = { includeRuleWeight = !includeRuleWeight },
            label = { Text(if (includeRuleWeight) "Rule Wt: 2.0 N @ 50 cm" else "Light Rule (0 N)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_toggle_rule_weight"),
          )
          FilterChip(
            selected = balanced,
            onClick = {
              val denom = x2 - pivotX
              if (abs(denom) >= 2f) {
                val needed = (-(f1 * (x1 - pivotX) + ruleWeight * (50f - pivotX)) / denom).coerceIn(0f, 10f)
                f2 = (needed * 10f).roundToInt() / 10f
              }
            },
            label = { Text("Auto-Balance F₂") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_auto_balance"),
          )
        }

        Surface(
          shape = RoundedCornerShape(14.dp),
          color = surfaceVariant.copy(alpha = 0.45f),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, outline, RoundedCornerShape(14.dp))
              .clip(RoundedCornerShape(14.dp)),
        ) {
          Canvas(
            modifier =
              Modifier.fillMaxWidth()
                .height(196.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Uniform 100 cm metre rule pivoted at ${pivotX.roundToInt()} cm with forces F1 and F2. Status: $statusText."
                }
                .testTag("force_lab_moments_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val padX = 24f
              val ruleW = w - padX * 2f
              val ruleY = h * 0.46f
              fun cmToX(cm: Float): Float = padX + (cm / 100f) * ruleW
              val px = cmToX(pivotX)

              // Ground bench line
              drawLine(outline, Offset(10f, h * 0.86f), Offset(w - 10f, h * 0.86f), strokeWidth = 2.5f)

              // Fixed knife-edge fulcrum triangle
              val fulcrumColor = if (balanced) semantics.success else secondary
              val tri =
                Path().apply {
                  moveTo(px, ruleY + 8f)
                  lineTo(px - 16f, h * 0.86f)
                  lineTo(px + 16f, h * 0.86f)
                  close()
                }
              drawPath(tri, fulcrumColor.copy(alpha = 0.24f))
              drawPath(tri, fulcrumColor, style = Stroke(2.8f))

              // Upward pivot reaction arrow R
              drawArrow(
                color = fulcrumColor,
                start = Offset(px, ruleY - 12f),
                end = Offset(px, (ruleY - 56f).coerceAtLeast(16f)),
                strokeWidth = 3.2f,
              )
              drawLabLabel(
                textMeasurer,
                String.format(Locale.US, "R=%.1fN", pivotReaction),
                Offset((px - 28f).coerceIn(4f, w - 70f), 4f),
                fulcrumColor,
              )

              // Rotating metre rule + hanging forces
              rotate(degrees = tiltDeg, pivot = Offset(px, ruleY)) {
                drawRect(primary.copy(alpha = 0.16f), Offset(padX, ruleY - 7f), Size(ruleW, 14f))
                drawRect(onSurface, Offset(padX, ruleY - 7f), Size(ruleW, 14f), style = Stroke(2.2f))

                // Tick marks every 10 cm
                for (cm in 0..100 step 10) {
                  val tx = cmToX(cm.toFloat())
                  val tickH = if (cm % 50 == 0) 9f else 5f
                  drawLine(onSurfaceVariant, Offset(tx, ruleY - 7f), Offset(tx, ruleY - 7f + tickH), strokeWidth = 1.5f)
                }

                // F1 arrow
                if (f1 > 0.05f) {
                  val fx1 = cmToX(x1)
                  val len1 = 18f + f1 * 4.5f
                  drawArrow(primary, Offset(fx1, ruleY + 7f), Offset(fx1, ruleY + 7f + len1), 3.4f)
                  drawLabLabel(
                    textMeasurer,
                    String.format(Locale.US, "F₁=%.1fN", f1),
                    Offset((fx1 - 24f).coerceIn(2f, w - 66f), ruleY + 10f + len1),
                    primary,
                  )
                }

                // Uniform rule weight W at 50 cm
                if (includeRuleWeight) {
                  val cgX = cmToX(50f)
                  drawCircle(tertiary, radius = 4.5f, center = Offset(cgX, ruleY))
                  drawArrow(tertiary, Offset(cgX, ruleY + 7f), Offset(cgX, ruleY + 34f), 2.8f)
                  drawLabLabel(
                    textMeasurer,
                    "W=2N",
                    Offset((cgX - 18f).coerceIn(2f, w - 50f), ruleY + 36f),
                    tertiary,
                  )
                }

                // F2 arrow
                if (f2 > 0.05f) {
                  val fx2 = cmToX(x2)
                  val len2 = 18f + f2 * 4.5f
                  drawArrow(secondary, Offset(fx2, ruleY + 7f), Offset(fx2, ruleY + 7f + len2), 3.4f)
                  drawLabLabel(
                    textMeasurer,
                    String.format(Locale.US, "F₂=%.1fN", f2),
                    Offset((fx2 - 24f).coerceIn(2f, w - 66f), ruleY + 10f + len2),
                    secondary,
                  )
                }
              }

              // Pivot mark footer label
              drawLabLabel(
                textMeasurer,
                "Pivot ${pivotX.roundToInt()} cm  |  d₁=${abs(d1).roundToInt()} cm  |  d₂=${abs(d2).roundToInt()} cm",
                Offset(10f, h * 0.88f),
                onSurfaceVariant,
                fontSizeSp = 10f,
              )
            }
          }
        }

        LabeledLabSlider("Left Force F₁", String.format(Locale.US, "%.1f N", f1), f1, { f1 = it }, 0.5f..8.0f)
        LabeledLabSlider("F₁ Mark x₁", "${x1.roundToInt()} cm", x1, { x1 = it }, 5f..45f)
        LabeledLabSlider("Knife-Edge Pivot", "${pivotX.roundToInt()} cm", pivotX, { pivotX = it }, 25f..65f)
        LabeledLabSlider("Right Force F₂", String.format(Locale.US, "%.1f N", f2), f2, { f2 = it }, 0.0f..8.0f)
        LabeledLabSlider("F₂ Mark x₂", "${x2.roundToInt()} cm", x2, { x2 = it }, 55f..95f)
        ScientificText(
          "Signed net torque = ∑F(x − x_pivot) = ${String.format(Locale.US, "%+.1f", signedTorqueNcm)} N·cm. Toggle rule weight to see why uniform weight at 50 cm shifts balance!",
          color = if (balanced) semantics.success else onSurfaceVariant,
          style = MaterialTheme.typography.bodySmall,
        )
      }

      ForcesLabMode.COLLISION_BENCH -> {
        val pBefore = m1 * u1 + m2 * u2
        val keBefore = 0.5f * m1 * u1 * u1 + 0.5f * m2 * u2 * u2
        val v1: Float
        val v2: Float
        if (elasticMode) {
          v1 = ((m1 - m2) * u1 + 2f * m2 * u2) / (m1 + m2)
          v2 = ((m2 - m1) * u2 + 2f * m1 * u1) / (m1 + m2)
        } else {
          val vCommon = pBefore / (m1 + m2)
          v1 = vCommon
          v2 = vCommon
        }
        val pAfter = m1 * v1 + m2 * v2
        val keAfter = 0.5f * m1 * v1 * v1 + 0.5f * m2 * v2 * v2
        val keLost = (keBefore - keAfter).coerceAtLeast(0f)
        val keLostPct = if (keBefore > 0.01f) (keLost / keBefore) * 100f else 0f

        LabMetricBanner(
          listOf(
            "Total p (Before/After)" to String.format(Locale.US, "%+.1f / %+.1f", pBefore, pAfter),
            (if (elasticMode) "v₁' / v₂'" else "Common v'") to
              if (elasticMode) {
                String.format(Locale.US, "%+.1f / %+.1f m/s", v1, v2)
              } else {
                String.format(Locale.US, "%+.2f m/s", v1)
              },
            "K.E. Lost" to String.format(Locale.US, "%.1f J (%.0f%%)", keLost, keLostPct),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FilterChip(
            selected = !elasticMode,
            onClick = { elasticMode = false },
            label = { Text("Inelastic (Stick)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_toggle_inelastic"),
          )
          FilterChip(
            selected = elasticMode,
            onClick = { elasticMode = true },
            label = { Text("Elastic (Bounce)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("force_lab_toggle_elastic"),
          )
        }

        Surface(
          shape = RoundedCornerShape(14.dp),
          color = surfaceVariant.copy(alpha = 0.45f),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, outline, RoundedCornerShape(14.dp))
              .clip(RoundedCornerShape(14.dp)),
        ) {
          Canvas(
            modifier =
              Modifier.fillMaxWidth()
                .height(206.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "1D trolley collision diagram comparing momentum and kinetic energy before and after impact."
                }
                .testTag("force_lab_collision_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val track1Y = h * 0.25f
              val track2Y = h * 0.57f
              val maxSpeedScale = 4.5f

              // BEFORE track
              drawLabLabel(textMeasurer, "BEFORE", Offset(8f, 4f), onSurfaceVariant, 10f)
              drawLine(outline, Offset(12f, track1Y + 18f), Offset(w - 12f, track1Y + 18f), 2.5f)
              val b1x = w * 0.28f
              val b2x = w * 0.72f
              drawTrolley(b1x, track1Y, 34f + m1 * 3f, primary, textMeasurer, "${m1.roundToInt()}kg")
              drawTrolley(b2x, track1Y, 34f + m2 * 3f, secondary, textMeasurer, "${m2.roundToInt()}kg")
              if (abs(u1) > 0.2f) {
                drawArrow(primary, Offset(b1x, track1Y - 16f), Offset(b1x + u1 * maxSpeedScale, track1Y - 16f), 3f)
              }
              if (abs(u2) > 0.2f) {
                drawArrow(secondary, Offset(b2x, track1Y - 16f), Offset(b2x + u2 * maxSpeedScale, track1Y - 16f), 3f)
              }

              // AFTER track
              drawLabLabel(
                textMeasurer,
                if (elasticMode) "AFTER (ELASTIC)" else "AFTER (COALESCED)",
                Offset(8f, track2Y - 30f),
                onSurfaceVariant,
                10f,
              )
              drawLine(outline, Offset(12f, track2Y + 18f), Offset(w - 12f, track2Y + 18f), 2.5f)
              if (elasticMode) {
                val a1x = w * 0.28f
                val a2x = w * 0.72f
                drawTrolley(a1x, track2Y, 34f + m1 * 3f, primary, textMeasurer, String.format(Locale.US, "%+.1f", v1))
                drawTrolley(a2x, track2Y, 34f + m2 * 3f, secondary, textMeasurer, String.format(Locale.US, "%+.1f", v2))
                if (abs(v1) > 0.2f) {
                  drawArrow(primary, Offset(a1x, track2Y - 16f), Offset(a1x + v1 * maxSpeedScale, track2Y - 16f), 3f)
                }
                if (abs(v2) > 0.2f) {
                  drawArrow(secondary, Offset(a2x, track2Y - 16f), Offset(a2x + v2 * maxSpeedScale, track2Y - 16f), 3f)
                }
              } else {
                val cx = w * 0.50f
                val half1 = (30f + m1 * 2.5f) / 2f
                val half2 = (30f + m2 * 2.5f) / 2f
                drawTrolley(cx - half2, track2Y, half1 * 2f, primary, textMeasurer, "${m1.roundToInt()}kg")
                drawTrolley(cx + half1, track2Y, half2 * 2f, secondary, textMeasurer, "${m2.roundToInt()}kg")
                if (abs(v1) > 0.2f) {
                  drawArrow(tertiary, Offset(cx, track2Y - 16f), Offset(cx + v1 * maxSpeedScale * 1.4f, track2Y - 16f), 3.4f)
                }
              }

              // K.E. conservation bar comparison at bottom
              val barY = h * 0.78f
              val barW = w - 24f
              val safeMaxKe = max(keBefore, 1f)
              drawLabLabel(
                textMeasurer,
                String.format(Locale.US, "K.E. retained: %.0f / %.0f J  |  p conserved ✓", keAfter, keBefore),
                Offset(12f, barY - 16f),
                if (elasticMode) semantics.success else tertiary,
                10f,
              )
              drawRect(outline.copy(alpha = 0.45f), Offset(12f, barY), Size(barW, 16f))
              drawRect(
                if (elasticMode) semantics.success else primary,
                Offset(12f, barY),
                Size(barW * (keAfter / safeMaxKe).coerceIn(0f, 1f), 16f),
              )
            }
          }
        }

        LabeledLabSlider("Mass m₁", "${m1.roundToInt()} kg", m1, { m1 = it.roundToInt().toFloat() }, 1f..8f)
        LabeledLabSlider("Velocity u₁ (+Right)", String.format(Locale.US, "%+.0f m/s", u1), u1, { u1 = it.roundToInt().toFloat() }, -10f..10f)
        LabeledLabSlider("Mass m₂", "${m2.roundToInt()} kg", m2, { m2 = it.roundToInt().toFloat() }, 1f..8f)
        LabeledLabSlider("Velocity u₂ (−Left)", String.format(Locale.US, "%+.0f m/s", u2), u2, { u2 = it.roundToInt().toFloat() }, -10f..10f)
        ScientificText(
          "Total momentum p is conserved in BOTH modes. Notice how kinetic energy converts into heat & sound during sticky (inelastic) collisions!",
          style = MaterialTheme.typography.bodySmall,
          color = onSurfaceVariant,
        )
      }

      ForcesLabMode.ROUGH_INCLINE -> {
        val g = 10f
        val rad = inclineDeg * PI.toFloat() / 180f
        val weight = blockMass * g
        val wParallel = weight * sin(rad)
        val normalR = weight * cos(rad)
        val fLimit = muStatic * normalR
        val muKinetic = (muStatic * 0.80f)
        val slides = wParallel > fLimit + 0.05f
        val actualFriction = if (slides) muKinetic * normalR else wParallel
        val accel = if (slides) (wParallel - actualFriction) / blockMass else 0f
        val critDeg = (atan(muStatic.toDouble()) * 180.0 / PI).toFloat()

        LabMetricBanner(
          listOf(
            "mg sin θ / f_L" to String.format(Locale.US, "%.1f / %.1f N", wParallel, fLimit),
            "Actual f" to String.format(Locale.US, "%.1f N (%s)", actualFriction, if (slides) "kin" else "stat"),
            "Status" to if (slides) String.format(Locale.US, "SLIDES %.2f m/s²", accel) else "AT REST ✓",
          ),
        )

        Surface(
          shape = RoundedCornerShape(14.dp),
          color = surfaceVariant.copy(alpha = 0.45f),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, outline, RoundedCornerShape(14.dp))
              .clip(RoundedCornerShape(14.dp)),
        ) {
          Canvas(
            modifier =
              Modifier.fillMaxWidth()
                .height(206.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Free-body diagram of a ${blockMass.roundToInt()} kg block on a ${inclineDeg.roundToInt()} degree rough inclined ramp."
                }
                .testTag("force_lab_incline_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val baseLeft = Offset(w * 0.14f, h * 0.84f)
              val rampLen = w * 0.68f
              val baseRight = Offset(baseLeft.x + rampLen * cos(rad), baseLeft.y)
              val topPeak = Offset(baseRight.x, (baseLeft.y - rampLen * sin(rad)).coerceAtLeast(24f))

              // Ramp triangle
              val rampPath =
                Path().apply {
                  moveTo(baseLeft.x, baseLeft.y)
                  lineTo(baseRight.x, baseRight.y)
                  lineTo(topPeak.x, topPeak.y)
                  close()
                }
              drawPath(rampPath, outline.copy(alpha = 0.28f))
              drawPath(rampPath, onSurface, style = Stroke(2.5f))

              // Actual slope vector along drawn triangle (handles clamping near top)
              val dx = topPeak.x - baseLeft.x
              val dy = topPeak.y - baseLeft.y
              val drawnLen = kotlin.math.hypot(dx, dy).coerceAtLeast(1f)
              val ux = dx / drawnLen // unit up-slope
              val uy = dy / drawnLen
              val nx = uy // perpendicular UP out of slope (since uy < 0 -> wait: (-uy, ux) points up-left!)
              val ny = -ux
              val upNormX = uy
              val upNormY = -ux
              // Ensure normal points upward (negative y in Canvas)
              val perpX = if (upNormY < 0) upNormX else -upNormX
              val perpY = if (upNormY < 0) upNormY else -upNormY
              val drawnAngleDeg = (kotlin.math.atan2(dy.toDouble(), dx.toDouble()) * 180.0 / PI).toFloat()

              // Block centre halfway up slope
              val midX = baseLeft.x + dx * 0.52f + perpX * 16f
              val midY = baseLeft.y + dy * 0.52f + perpY * 16f
              val center = Offset(midX, midY)

              rotate(degrees = drawnAngleDeg, pivot = center) {
                drawRect(primary.copy(alpha = 0.22f), Offset(midX - 24f, midY - 15f), Size(48f, 30f))
                drawRect(primary, Offset(midX - 24f, midY - 15f), Size(48f, 30f), style = Stroke(2.6f))
              }

              // Normal reaction R (perpendicular out of slope)
              val rLen = 46f * cos(rad).coerceAtLeast(0.35f)
              drawArrow(secondary, center, Offset(midX + perpX * rLen, midY + perpY * rLen), 3.0f)
              drawLabLabel(textMeasurer, "R", Offset(midX + perpX * (rLen + 10f) - 6f, midY + perpY * (rLen + 10f) - 8f), secondary)

              // Weight mg straight down
              val wLen = 52f
              drawArrow(onSurface, center, Offset(midX, (midY + wLen).coerceAtMost(h - 14f)), 2.8f)
              drawLabLabel(textMeasurer, "mg", Offset(midX + 6f, (midY + wLen - 10f).coerceAtMost(h - 18f)), onSurface)

              // Down-slope mg sin θ dashed helper
              val downLen = 48f * sin(rad).coerceAtLeast(0.25f)
              drawLine(
                tertiary,
                center,
                Offset(midX - ux * downLen, midY - uy * downLen),
                strokeWidth = 2.6f,
                pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 4f)),
              )

              // Friction f up the slope
              val fLen = 48f * (actualFriction / weight.coerceAtLeast(1f)).coerceIn(0.15f, 0.9f)
              val fColor = if (slides) tertiary else semantics.success
              drawArrow(fColor, center, Offset(midX + ux * fLen, midY + uy * fLen), 3.0f)
              drawLabLabel(
                textMeasurer,
                if (slides) "f_k" else "f_s",
                Offset(midX + ux * (fLen + 8f), midY + uy * (fLen + 8f) - 10f),
                fColor,
              )

              // Angle & critical angle readout
              drawLabLabel(
                textMeasurer,
                String.format(Locale.US, "θ = %d°   |   θ_crit = tan⁻¹(μ_s) = %.1f°", inclineDeg.roundToInt(), critDeg),
                Offset(10f, 6f),
                if (slides) tertiary else semantics.success,
                10.5f,
              )
              // Reference unused local suppress check: nx/ny intentionally replaced by sign-verified perpX/perpY
              if (nx.isNaN() || ny.isNaN()) return@clipRect
            }
          }
        }

        LabeledLabSlider("Ramp Angle θ", "${inclineDeg.roundToInt()}°", inclineDeg, { inclineDeg = it }, 5f..60f)
        LabeledLabSlider("Block Mass m", "${blockMass.roundToInt()} kg", blockMass, { blockMass = it.roundToInt().toFloat() }, 2f..20f)
        LabeledLabSlider("Static Coeff μ_s", String.format(Locale.US, "%.2f (μ_k=%.2f)", muStatic, muStatic * 0.8f), muStatic, { muStatic = it }, 0.10f..0.90f)
        ScientificText(
          "Below θ_crit = ${String.format(Locale.US, "%.1f°", critDeg)}, static friction self-adjusts to equal mg sin θ (not μ_s R!). Notice θ_crit is independent of mass m.",
          style = MaterialTheme.typography.bodySmall,
          color = if (slides) tertiary else semantics.success,
        )
      }
    }
  }
}

private fun DrawScope.drawArrow(
  color: Color,
  start: Offset,
  end: Offset,
  strokeWidth: Float,
) {
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  val dx = end.x - start.x
  val dy = end.y - start.y
  val len = kotlin.math.hypot(dx, dy)
  if (len < 4f) return
  val ux = dx / len
  val uy = dy / len
  val head = 9f
  val wing = 5f
  drawLine(color, end, Offset(end.x - ux * head - uy * wing, end.y - uy * head + ux * wing), strokeWidth = strokeWidth, cap = StrokeCap.Round)
  drawLine(color, end, Offset(end.x - ux * head + uy * wing, end.y - uy * head - ux * wing), strokeWidth = strokeWidth, cap = StrokeCap.Round)
}

private fun DrawScope.drawTrolley(
  cx: Float,
  cy: Float,
  widthPx: Float,
  color: Color,
  textMeasurer: TextMeasurer,
  label: String,
) {
  val rectH = 26f
  drawRect(color.copy(alpha = 0.22f), Offset(cx - widthPx / 2f, cy - rectH / 2f), Size(widthPx, rectH))
  drawRect(color, Offset(cx - widthPx / 2f, cy - rectH / 2f), Size(widthPx, rectH), style = Stroke(2.4f))
  drawCircle(color, 4.5f, Offset(cx - widthPx * 0.28f, cy + rectH / 2f + 3f))
  drawCircle(color, 4.5f, Offset(cx + widthPx * 0.28f, cy + rectH / 2f + 3f))
  val measured =
    textMeasurer.measure(
      label,
      TextStyle(color = color, fontSize = 9.5.sp, fontWeight = FontWeight.Bold),
    )
  drawText(
    measured,
    topLeft = Offset(cx - measured.size.width / 2f, cy - measured.size.height / 2f),
  )
}

private fun DrawScope.drawLabLabel(
  textMeasurer: TextMeasurer,
  text: String,
  topLeft: Offset,
  color: Color,
  fontSizeSp: Float = 10.5f,
) {
  drawText(
    textMeasurer = textMeasurer,
    text = text,
    topLeft = topLeft,
    style = TextStyle(color = color, fontSize = fontSizeSp.sp, fontWeight = FontWeight.SemiBold),
  )
}
