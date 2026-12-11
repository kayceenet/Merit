package com.example.ui.labs

import androidx.compose.foundation.Canvas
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
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipRect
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
import kotlin.math.cos
import kotlin.math.max
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class MachinesLabMode {
  PULLEY_BENCH,
  ENERGY_TRACK,
  VR_EXPLORER,
}

private enum class VrMachineKind(val label: String) {
  INCLINE("Inclined Plane"),
  SCREW_JACK("Screw Jack"),
  HYDRAULIC("Hydraulic Press"),
}

/**
 * Three-mode interactive Work, Energy & Simple Machines Virtual Lab for phys_05_work_machines:
 * 1. Block-and-Tackle Pulley Bench (VR = 2..6, lower movable block weight toggle, friction & work bars)
 * 2. Roller-Track Energy Conservation Bench (scrubbable height with live PE + KE + Thermal Heat bars)
 * 3. Simple Machine VR Explorer (Inclined Plane, Screw Jack, Hydraulic Press geometry & effort solver)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun WorkEnergyMachinesLab() {
  var mode by remember { mutableStateOf(MachinesLabMode.PULLEY_BENCH) }

  // Mode 1: Block-and-tackle pulley bench
  var pulleyVr by remember { mutableIntStateOf(4) }
  var pulleyLoad by remember { mutableFloatStateOf(400f) }
  var includeLowerBlock by remember { mutableStateOf(true) }
  var extraFrictionN by remember { mutableFloatStateOf(20f) }

  // Mode 2: Roller-track energy conservation
  var trackHeight by remember { mutableFloatStateOf(10f) }
  var ballMass by remember { mutableFloatStateOf(4f) }
  var progress by remember { mutableFloatStateOf(0.55f) }
  var roughTrack by remember { mutableStateOf(true) }

  // Mode 3: VR explorer (incline, screw jack, hydraulic)
  var vrKind by remember { mutableStateOf(VrMachineKind.INCLINE) }
  var rampAngleDeg by remember { mutableFloatStateOf(30f) }
  var screwRadiusCm by remember { mutableFloatStateOf(35f) }
  var screwPitchCm by remember { mutableFloatStateOf(0.5f) }
  var hydRatio by remember { mutableFloatStateOf(5f) } // D / d
  var vrEfficiency by remember { mutableFloatStateOf(75f) }
  var vrLoad by remember { mutableFloatStateOf(1200f) }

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
        selected = mode == MachinesLabMode.PULLEY_BENCH,
        onClick = { mode = MachinesLabMode.PULLEY_BENCH },
        label = { Text("Pulley Rig") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_mode_pulley"),
      )
      FilterChip(
        selected = mode == MachinesLabMode.ENERGY_TRACK,
        onClick = { mode = MachinesLabMode.ENERGY_TRACK },
        label = { Text("PE ↔ KE Track") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_mode_energy"),
      )
      FilterChip(
        selected = mode == MachinesLabMode.VR_EXPLORER,
        onClick = { mode = MachinesLabMode.VR_EXPLORER },
        label = { Text("VR Explorer") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_mode_vr"),
      )
    }

    when (mode) {
      MachinesLabMode.PULLEY_BENCH -> {
        val blockWeight = if (includeLowerBlock) 40f else 0f
        val effort = (pulleyLoad + blockWeight) / pulleyVr.toFloat() + extraFrictionN
        val ma = pulleyLoad / effort.coerceAtLeast(1f)
        val effPct = ((ma / pulleyVr.toFloat()) * 100f).coerceIn(0f, 100f)
        val liftM = 2.0f
        val wOut = pulleyLoad * liftM
        val wIn = effort * (pulleyVr * liftM)
        val wBlock = blockWeight * liftM
        val wFric = (wIn - wOut - wBlock).coerceAtLeast(0f)

        LabMetricBanner(
          listOf(
            "Effort E" to String.format(Locale.US, "%.1f N", effort),
            "MA / VR" to String.format(Locale.US, "%.2f / %d", ma, pulleyVr),
            "Efficiency η" to String.format(Locale.US, "%.1f%%", effPct),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          listOf(2, 3, 4, 5, 6).forEach { n ->
            FilterChip(
              selected = pulleyVr == n,
              onClick = { pulleyVr = n },
              label = { Text("VR=$n") },
              modifier = Modifier.minimumInteractiveComponentSize(),
            )
          }
          FilterChip(
            selected = includeLowerBlock,
            onClick = { includeLowerBlock = !includeLowerBlock },
            label = { Text(if (includeLowerBlock) "Block Wt: 40 N" else "Light Block (0 N)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_toggle_block_wt"),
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
                    "Block-and-tackle pulley system with VR $pulleyVr lifting ${pulleyLoad.roundToInt()} N at ${effPct.roundToInt()} percent efficiency."
                }
                .testTag("mach_lab_pulley_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val rigX = w * 0.30f
              val ceilingY = 14f
              val topY = h * 0.24f
              val botY = h * 0.62f

              // Ceiling beam
              drawLine(onSurface, Offset(rigX - 58f, ceilingY), Offset(rigX + 58f, ceilingY), 4f)
              drawLine(onSurface, Offset(rigX, ceilingY), Offset(rigX, topY - 16f), 2.5f)

              // Upper fixed block sheaves (ceil(n/2)) and lower movable (floor(n/2))
              val upperCount = (pulleyVr + 1) / 2
              val lowerCount = pulleyVr / 2
              val topSpan = 40f
              for (i in 0 until upperCount) {
                val r = 16f - i * 2.5f
                val cx = if (upperCount == 1) rigX else rigX - topSpan / 2f + i * (topSpan / (upperCount - 1))
                drawCircle(primary.copy(alpha = 0.18f), r, Offset(cx, topY))
                drawCircle(primary, r, Offset(cx, topY), style = Stroke(2.2f))
              }
              for (i in 0 until lowerCount) {
                val r = 16f - i * 2.5f
                val cx = if (lowerCount == 1) rigX else rigX - topSpan / 2f + i * (topSpan / (lowerCount - 1))
                drawCircle(secondary.copy(alpha = 0.18f), r, Offset(cx, botY))
                drawCircle(secondary, r, Offset(cx, botY), style = Stroke(2.2f))
              }

              // Draw n supporting rope strands
              val strandSpan = 56f
              for (s in 0 until pulleyVr) {
                val sx = rigX - strandSpan / 2f + s * (strandSpan / max(pulleyVr - 1, 1))
                drawLine(onSurfaceVariant, Offset(sx, topY), Offset(sx, botY), 2.0f)
              }

              // Downward effort pull rope
              val effX = rigX + 46f
              drawLine(tertiary, Offset(rigX + strandSpan / 2f, topY - 4f), Offset(effX, topY + 10f), 2.4f)
              drawMachArrow(tertiary, Offset(effX, topY + 10f), Offset(effX, botY + 12f), 2.8f)
              drawMachText(
                textMeasurer,
                String.format(Locale.US, "E=%.0fN", effort),
                Offset(effX + 4f, (topY + botY) * 0.45f),
                tertiary,
                9.5f,
              )

              // Load box
              drawLine(onSurface, Offset(rigX, botY + 15f), Offset(rigX, botY + 25f), 2.5f)
              drawRect(secondary.copy(alpha = 0.24f), Offset(rigX - 30f, botY + 25f), Size(60f, 28f))
              drawRect(secondary, Offset(rigX - 30f, botY + 25f), Size(60f, 28f), style = Stroke(2.2f))
              drawMachText(textMeasurer, "${pulleyLoad.roundToInt()} N", Offset(rigX - 22f, botY + 32f), secondary, 10f)

              // Right-hand Work-Energy Accounting Bars (for 2.0 m vertical lift)
              val barLeft = w * 0.56f
              val barMaxW = (w - barLeft - 14f).coerceAtLeast(40f)
              val safeIn = max(wIn, 1f)
              drawMachText(textMeasurer, "2.0 m LIFT WORK AUDIT", Offset(barLeft, 12f), onSurface, 9.5f)

              // Input bar
              drawMachText(textMeasurer, String.format(Locale.US, "Input: %.0f J", wIn), Offset(barLeft, 34f), onSurfaceVariant, 9.5f)
              drawRect(outline.copy(alpha = 0.45f), Offset(barLeft, 50f), Size(barMaxW, 18f))

              // Useful output bar
              val outW = barMaxW * (wOut / safeIn).coerceIn(0f, 1f)
              drawMachText(textMeasurer, String.format(Locale.US, "Useful: %.0f J (%.0f%%)", wOut, effPct), Offset(barLeft, 78f), semantics.success, 9.5f)
              drawRect(semantics.success, Offset(barLeft, 94f), Size(outW, 18f))

              // Moving block dead-weight bar
              val blkW = barMaxW * (wBlock / safeIn).coerceIn(0f, 1f)
              drawMachText(textMeasurer, String.format(Locale.US, "Block wt: %.0f J", wBlock), Offset(barLeft, 122f), secondary, 9.5f)
              drawRect(secondary, Offset(barLeft, 138f), Size(blkW, 14f))

              // Friction heat bar
              val fricW = barMaxW * (wFric / safeIn).coerceIn(0f, 1f)
              drawMachText(textMeasurer, String.format(Locale.US, "Friction heat: %.0f J", wFric), Offset(barLeft, 160f), tertiary, 9.5f)
              drawRect(tertiary, Offset(barLeft, 176f), Size(fricW, 14f))
            }
          }
        }

        LabeledLabSlider("Load L", "${pulleyLoad.roundToInt()} N", pulleyLoad, { pulleyLoad = it }, 100f..1200f)
        LabeledLabSlider("Axle Friction Overhead", "${extraFrictionN.roundToInt()} N", extraFrictionN, { extraFrictionN = it }, 0f..60f)
        ScientificText(
          "Increase Load L while holding lower block weight at 40 N: watch efficiency η climb toward an upper limit as dead-weight share shrinks!",
          style = MaterialTheme.typography.bodySmall,
          color = onSurfaceVariant,
        )
      }

      MachinesLabMode.ENERGY_TRACK -> {
        val g = 10f
        val totalE = ballMass * g * trackHeight
        // Smooth descent curve y(p) = h * (1 - p)^1.4
        val curHeight = trackHeight * Math.pow((1.0 - progress).coerceIn(0.0, 1.0), 1.4).toFloat()
        val pe = ballMass * g * curHeight
        val heatLoss = if (roughTrack) totalE * 0.28f * progress else 0f
        val ke = (totalE - pe - heatLoss).coerceAtLeast(0f)
        val speed = sqrt((2f * ke / ballMass).coerceAtLeast(0f))

        LabMetricBanner(
          listOf(
            "PE / KE" to String.format(Locale.US, "%.0f / %.0f J", pe, ke),
            "Heat Loss" to String.format(Locale.US, "%.0f J", heatLoss),
            "Speed v" to String.format(Locale.US, "%.1f m/s", speed),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
          FilterChip(
            selected = !roughTrack,
            onClick = { roughTrack = false },
            label = { Text("Smooth (Ideal)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_toggle_smooth"),
          )
          FilterChip(
            selected = roughTrack,
            onClick = { roughTrack = true },
            label = { Text("Rough (Friction Heat)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_lab_toggle_friction"),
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
                    "Curved ramp showing potential energy, kinetic energy, and thermal friction heat summing to ${totalE.roundToInt()} Joules."
                }
                .testTag("mach_lab_energy_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val padL = 22f
              val trackW = w * 0.54f
              val baseY = h * 0.84f
              val topY = h * 0.18f

              // Draw curved track
              val path = Path()
              for (i in 0..32) {
                val p = i / 32f
                val x = padL + p * trackW
                val hFrac = Math.pow((1.0 - p), 1.4).toFloat()
                val y = baseY - hFrac * (baseY - topY) * (trackHeight / 15f).coerceIn(0.35f, 1f)
                if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
              }
              drawLine(outline, Offset(padL - 8f, baseY), Offset(padL + trackW + 12f, baseY), 2.5f)
              drawPath(path, onSurface, style = Stroke(3.4f, cap = StrokeCap.Round))

              // Ball position
              val bx = padL + progress * trackW
              val bhFrac = Math.pow((1.0 - progress).coerceIn(0.0, 1.0), 1.4).toFloat()
              val by = baseY - bhFrac * (baseY - topY) * (trackHeight / 15f).coerceIn(0.35f, 1f) - 10f
              drawCircle(primary, 10f, Offset(bx, by))
              drawMachText(
                textMeasurer,
                String.format(Locale.US, "h=%.1fm", curHeight),
                Offset((bx - 16f).coerceIn(4f, padL + trackW - 26f), (by - 24f).coerceAtLeast(4f)),
                primary,
                9.5f,
              )

              // Stacked Total Energy & individual vertical bars on right
              val barAreaX = w * 0.64f
              val barMaxH = h * 0.62f
              val barW = 24f
              val gap = 10f
              val safeTot = max(totalE, 1f)
              fun drawVBar(idx: Int, value: Float, color: Color, tag: String) {
                val x = barAreaX + idx * (barW + gap)
                val bh = barMaxH * (value / safeTot).coerceIn(0f, 1f)
                drawRect(outline.copy(alpha = 0.30f), Offset(x, baseY - barMaxH), Size(barW, barMaxH))
                drawRect(color, Offset(x, baseY - bh), Size(barW, bh))
                drawMachText(textMeasurer, tag, Offset(x + 2f, baseY + 4f), color, 9f)
              }
              drawVBar(0, pe, primary, "PE")
              drawVBar(1, ke, semantics.success, "KE")
              drawVBar(2, heatLoss, tertiary, "Heat")
              drawMachText(
                textMeasurer,
                String.format(Locale.US, "Total = %.0f J ✓", totalE),
                Offset(barAreaX, 10f),
                onSurface,
                9.5f,
              )
            }
          }
        }

        LabeledLabSlider("Track Progress", "${(progress * 100f).roundToInt()}%", progress, { progress = it }, 0f..1f)
        LabeledLabSlider("Starting Height h₀", String.format(Locale.US, "%.1f m", trackHeight), trackHeight, { trackHeight = it }, 4f..15f)
        LabeledLabSlider("Ball Mass m", "${ballMass.roundToInt()} kg", ballMass, { ballMass = it.roundToInt().toFloat() }, 1f..10f)
        ScientificText(
          "PE + KE + Heat ALWAYS equals ${totalE.roundToInt()} J. Toggle Smooth to verify arrival speed v = √(2gh) is independent of mass!",
          style = MaterialTheme.typography.bodySmall,
          color = onSurfaceVariant,
        )
      }

      MachinesLabMode.VR_EXPLORER -> {
        val vr =
          when (vrKind) {
            VrMachineKind.INCLINE -> 1f / sin(rampAngleDeg * PI.toFloat() / 180f).coerceAtLeast(0.05f)
            VrMachineKind.SCREW_JACK -> (2f * (22f / 7f) * screwRadiusCm) / screwPitchCm.coerceAtLeast(0.1f)
            VrMachineKind.HYDRAULIC -> hydRatio * hydRatio
          }
        val ma = (vrEfficiency / 100f) * vr
        val effort = vrLoad / ma.coerceAtLeast(0.01f)

        LabMetricBanner(
          listOf(
            "Velocity Ratio" to String.format(Locale.US, "%.1f", vr),
            "Mech Adv (MA)" to String.format(Locale.US, "%.1f", ma),
            "Effort E" to String.format(Locale.US, "%.1f N", effort),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          VrMachineKind.entries.forEach { kind ->
            FilterChip(
              selected = vrKind == kind,
              onClick = { vrKind = kind },
              label = { Text(kind.label) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag("mach_vr_${kind.name.lowercase()}"),
            )
          }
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
                .height(176.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription = "${vrKind.label} geometric schematic with Velocity Ratio ${String.format(Locale.US, "%.1f", vr)}."
                }
                .testTag("mach_lab_vr_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              when (vrKind) {
                VrMachineKind.INCLINE -> {
                  val rad = rampAngleDeg * PI.toFloat() / 180f
                  val p0 = Offset(w * 0.14f, h * 0.84f)
                  val len = w * 0.66f
                  val p1 = Offset(p0.x + len * cos(rad), p0.y)
                  val p2 = Offset(p1.x, (p0.y - len * sin(rad)).coerceAtLeast(22f))
                  val tri =
                    Path().apply {
                      moveTo(p0.x, p0.y)
                      lineTo(p1.x, p1.y)
                      lineTo(p2.x, p2.y)
                      close()
                    }
                  drawPath(tri, primary.copy(alpha = 0.16f))
                  drawPath(tri, primary, style = Stroke(2.6f))
                  drawMachText(
                    textMeasurer,
                    "VR = l / h = 1 / sin(${rampAngleDeg.roundToInt()}°) = ${String.format(Locale.US, "%.2f", vr)}",
                    Offset(12f, 10f),
                    primary,
                    10.5f,
                  )
                  drawMachText(textMeasurer, "h", Offset(p1.x + 8f, (p1.y + p2.y) * 0.5f), secondary, 11f)
                  drawMachText(textMeasurer, "θ = ${rampAngleDeg.roundToInt()}°", Offset(p0.x + 18f, p0.y - 20f), onSurface, 10f)
                }

                VrMachineKind.SCREW_JACK -> {
                  val cx = w * 0.42f
                  val baseY = h * 0.86f
                  // Screw column with threads
                  drawRect(primary.copy(alpha = 0.18f), Offset(cx - 18f, h * 0.30f), Size(36f, baseY - h * 0.30f))
                  drawRect(primary, Offset(cx - 18f, h * 0.30f), Size(36f, baseY - h * 0.30f), style = Stroke(2.4f))
                  val stepPx = (10f + screwPitchCm * 10f).coerceIn(10f, 22f)
                  var ty = h * 0.36f
                  while (ty < baseY - 6f) {
                    drawLine(onSurfaceVariant, Offset(cx - 18f, ty), Offset(cx + 18f, ty + 4f), 2f)
                    ty += stepPx
                  }
                  // Handle bar (radius r)
                  val barLen = (48f + screwRadiusCm * 1.4f).coerceAtMost(w - cx - 24f)
                  drawLine(secondary, Offset(cx, h * 0.30f), Offset(cx + barLen, h * 0.30f), 6f, cap = StrokeCap.Round)
                  drawMachArrow(tertiary, Offset(cx + barLen, h * 0.30f), Offset(cx + barLen, h * 0.52f), 2.8f)
                  drawMachText(
                    textMeasurer,
                    "VR = 2πr / p = ${String.format(Locale.US, "%.0f", vr)}" +
                      (if (vrEfficiency < 50f) "  (Self-Locking ✓)" else "  (May Unwind!)"),
                    Offset(12f, 8f),
                    if (vrEfficiency < 50f) semantics.success else tertiary,
                    10f,
                  )
                  drawMachText(textMeasurer, "r = ${screwRadiusCm.roundToInt()} cm", Offset(cx + 18f, h * 0.18f), secondary, 10f)
                  drawMachText(textMeasurer, "p=${String.format(Locale.US, "%.1f", screwPitchCm)}cm", Offset(cx - 82f, h * 0.56f), primary, 9.5f)
                }

                VrMachineKind.HYDRAULIC -> {
                  val baseY = h * 0.84f
                  val leftX = w * 0.20f
                  val rightX = w * 0.56f
                  val smallW = 28f
                  val bigW = (smallW * (hydRatio * 0.55f)).coerceIn(48f, w * 0.34f)
                  // Connecting fluid channel
                  drawRect(primary.copy(alpha = 0.22f), Offset(leftX, baseY - 26f), Size(rightX - leftX + bigW, 26f))
                  drawRect(primary.copy(alpha = 0.22f), Offset(leftX, h * 0.42f), Size(smallW, baseY - h * 0.42f))
                  drawRect(primary.copy(alpha = 0.22f), Offset(rightX, h * 0.48f), Size(bigW, baseY - h * 0.48f))
                  // Pistons
                  drawRect(tertiary, Offset(leftX, h * 0.38f), Size(smallW, 10f))
                  drawRect(secondary, Offset(rightX, h * 0.44f), Size(bigW, 12f))
                  drawMachArrow(tertiary, Offset(leftX + smallW / 2f, h * 0.16f), Offset(leftX + smallW / 2f, h * 0.36f), 2.8f)
                  drawMachArrow(secondary, Offset(rightX + bigW / 2f, h * 0.42f), Offset(rightX + bigW / 2f, h * 0.20f), 3.0f)
                  drawMachText(
                    textMeasurer,
                    "VR = (D/d)² = (${String.format(Locale.US, "%.0f", hydRatio)})² = ${String.format(Locale.US, "%.0f", vr)}",
                    Offset(12f, 8f),
                    primary,
                    10.5f,
                  )
                  drawMachText(textMeasurer, "E", Offset(leftX + 10f, h * 0.14f), tertiary, 10f)
                  drawMachText(textMeasurer, "Load L", Offset(rightX + bigW * 0.32f, h * 0.18f), secondary, 10f)
                }
              }
            }
          }
        }

        when (vrKind) {
          VrMachineKind.INCLINE ->
            LabeledLabSlider("Ramp Angle θ", "${rampAngleDeg.roundToInt()}°", rampAngleDeg, { rampAngleDeg = it }, 10f..60f)
          VrMachineKind.SCREW_JACK -> {
            LabeledLabSlider("Handle Radius r", "${screwRadiusCm.roundToInt()} cm", screwRadiusCm, { screwRadiusCm = it.roundToInt().toFloat() }, 14f..56f)
            LabeledLabSlider("Thread Pitch p", String.format(Locale.US, "%.1f cm", screwPitchCm), screwPitchCm, { screwPitchCm = (it * 10f).roundToInt() / 10f }, 0.2f..1.5f)
          }
          VrMachineKind.HYDRAULIC ->
            LabeledLabSlider("Diameter Ratio D / d", "${hydRatio.roundToInt()}×", hydRatio, { hydRatio = it.roundToInt().toFloat() }, 2f..10f)
        }
        LabeledLabSlider("Machine Efficiency η", "${vrEfficiency.roundToInt()}%", vrEfficiency, { vrEfficiency = it }, 20f..100f)
        LabeledLabSlider("Load L", "${vrLoad.roundToInt()} N", vrLoad, { vrLoad = it }, 200f..5000f)
      }
    }
  }
}

private fun DrawScope.drawMachArrow(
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
  drawLine(color, end, Offset(end.x - ux * 8f - uy * 5f, end.y - uy * 8f + ux * 5f), strokeWidth = strokeWidth, cap = StrokeCap.Round)
  drawLine(color, end, Offset(end.x - ux * 8f + uy * 5f, end.y - uy * 8f - ux * 5f), strokeWidth = strokeWidth, cap = StrokeCap.Round)
}

private fun DrawScope.drawMachText(
  textMeasurer: TextMeasurer,
  text: String,
  topLeft: Offset,
  color: Color,
  fontSizeSp: Float = 10f,
) {
  drawText(
    textMeasurer = textMeasurer,
    text = text,
    topLeft = topLeft,
    style = TextStyle(color = color, fontSize = fontSizeSp.sp, fontWeight = FontWeight.SemiBold),
  )
}
