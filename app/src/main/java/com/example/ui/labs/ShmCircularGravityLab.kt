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
import kotlin.math.cos
import kotlin.math.exp
import kotlin.math.min
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

private enum class ShmLabMode {
  PENDULUM,
  SPRING_SHM,
  ORBIT_LOOP,
}

private enum class PlanetGravity(val label: String, val g: Float, val tag: String) {
  EARTH("Earth (9.81)", 9.81f, "shm_lab_gravity_earth"),
  MOON("Moon (1.62)", 1.62f, "shm_lab_gravity_moon"),
  JUPITER("Jupiter (24.8)", 24.79f, "shm_lab_gravity_jupiter"),
}

private enum class OrbitSubMode {
  SATELLITE,
  VERTICAL_LOOP,
}

/**
 * Three-mode interactive SHM, Circular Motion & Universal Gravitation Virtual Lab for phys_06_shm_circular:
 * 1. Simple Pendulum Bench (Earth/Moon/Jupiter g, length L, bob mass m proving mass-independence, T² vs L slope plot)
 * 2. Spring SHM & Phasor Circle (reference circle linked to horizontal spring + sine/damped waveform + PE/KE bars)
 * 3. Orbit & Vertical Loop Bench (satellite altitude in R_E with g_h, v_orb, v_e & geostationary ref; vertical circle tensions)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ShmCircularGravityLab() {
  var mode by remember { mutableStateOf(ShmLabMode.PENDULUM) }

  // Mode 1: Simple Pendulum
  var planet by remember { mutableStateOf(PlanetGravity.EARTH) }
  var pendLengthM by remember { mutableFloatStateOf(1.00f) }
  var bobMassKg by remember { mutableFloatStateOf(0.50f) }
  var swingAngleDeg by remember { mutableFloatStateOf(8f) }

  // Mode 2: Spring SHM + Phasor
  var springMassKg by remember { mutableFloatStateOf(0.50f) }
  var springK by remember { mutableFloatStateOf(50f) }
  var springAmpM by remember { mutableFloatStateOf(0.10f) }
  var phaseDeg by remember { mutableFloatStateOf(45f) }
  var dampingOn by remember { mutableStateOf(false) }

  // Mode 3: Orbit / Vertical Loop
  var orbitSub by remember { mutableStateOf(OrbitSubMode.SATELLITE) }
  var altInRe by remember { mutableFloatStateOf(1.0f) } // h / R_E (0.05..6.0; GEO ~5.6)
  var loopMassKg by remember { mutableFloatStateOf(0.50f) }
  var loopRadiusM by remember { mutableFloatStateOf(1.0f) }
  var loopSpeedMs by remember { mutableFloatStateOf(5.0f) }

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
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
        selected = mode == ShmLabMode.PENDULUM,
        onClick = { mode = ShmLabMode.PENDULUM },
        label = { Text("Pendulum") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_mode_pendulum"),
      )
      FilterChip(
        selected = mode == ShmLabMode.SPRING_SHM,
        onClick = { mode = ShmLabMode.SPRING_SHM },
        label = { Text("Spring SHM") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_mode_spring"),
      )
      FilterChip(
        selected = mode == ShmLabMode.ORBIT_LOOP,
        onClick = { mode = ShmLabMode.ORBIT_LOOP },
        label = { Text("Orbit / Loop") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_mode_orbit"),
      )
    }

    when (mode) {
      ShmLabMode.PENDULUM -> {
        val g = planet.g.toDouble()
        val period = 2.0 * PI * sqrt(pendLengthM / g)
        val tSquared = period * period
        val slope = (4.0 * PI * PI) / g
        val t20 = period * 20.0

        LabMetricBanner(
          listOf(
            "Period T" to String.format(Locale.US, "%.2f s", period),
            "20 Swings (t₂₀)" to String.format(Locale.US, "%.1f s", t20),
            "Slope T²/L" to String.format(Locale.US, "%.2f s²/m", slope),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          PlanetGravity.entries.forEach { p ->
            FilterChip(
              selected = planet == p,
              onClick = { planet = p },
              label = { Text(p.label) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag(p.tag),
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
                .height(210.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Simple pendulum simulation on ${planet.name} with length ${String.format(Locale.US, "%.2f", pendLengthM)} m, bob mass ${String.format(Locale.US, "%.2f", bobMassKg)} kg, period ${String.format(Locale.US, "%.2f", period)} s, and T squared versus L graph."
                }
                .testTag("shm_lab_pendulum_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height

              // Left side: split cork & swinging pendulum bob
              val pivotX = w * 0.24f
              val pivotY = 22f
              drawLine(onSurface, Offset(pivotX - 36f, pivotY), Offset(pivotX + 36f, pivotY), strokeWidth = 4f)
              drawRect(secondary.copy(alpha = 0.55f), Offset(pivotX - 10f, pivotY), Size(20f, 9f))

              val minPx = h * 0.28f
              val maxPx = h * 0.72f
              val strPx = minPx + ((pendLengthM - 0.25f) / 2.25f).coerceIn(0f, 1f) * (maxPx - minPx)
              val dash = PathEffect.dashPathEffect(floatArrayOf(6f, 6f), 0f)

              // Vertical equilibrium dashed line
              drawLine(
                outline,
                Offset(pivotX, pivotY + 9f),
                Offset(pivotX, pivotY + strPx + 14f),
                strokeWidth = 1.6f,
                pathEffect = dash,
              )

              // Ghost swept arc (exaggerated gently for clarity)
              val visualDeg = (swingAngleDeg * 2.2f).coerceIn(8f, 34f)
              val rad = visualDeg * (PI.toFloat() / 180f)
              val arcPath = Path()
              for (i in -10..10) {
                val a = (i / 10f) * rad
                val px = pivotX + strPx * sin(a)
                val py = pivotY + 9f + strPx * cos(a)
                if (i == -10) arcPath.moveTo(px, py) else arcPath.lineTo(px, py)
              }
              drawPath(arcPath, primary.copy(alpha = 0.35f), style = Stroke(2f, pathEffect = dash))

              val bobX = pivotX + strPx * sin(rad)
              val bobY = pivotY + 9f + strPx * cos(rad)
              val bobRadius = 8f + ((bobMassKg - 0.1f) / 1.9f).coerceIn(0f, 1f) * 10f

              drawLine(onSurface, Offset(pivotX, pivotY + 9f), Offset(bobX, bobY), strokeWidth = 2.4f)
              drawCircle(primary.copy(alpha = 0.28f), bobRadius + 3f, Offset(bobX, bobY))
              drawCircle(primary, bobRadius, Offset(bobX, bobY))
              drawShmText(
                textMeasurer,
                String.format(Locale.US, "L=%.2fm", pendLengthM),
                Offset(pivotX - 42f, pivotY + strPx * 0.48f),
                onSurfaceVariant,
                9.5f,
              )
              drawShmText(
                textMeasurer,
                String.format(Locale.US, "m=%.1fkg", bobMassKg),
                Offset((bobX - 24f).coerceAtLeast(4f), (bobY + bobRadius + 4f).coerceAtMost(h - 16f)),
                primary,
                9.5f,
              )
              drawShmText(
                textMeasurer,
                "θ=${swingAngleDeg.roundToInt()}°",
                Offset(pivotX + 8f, pivotY + 14f),
                secondary,
                9f,
              )

              // Right side: mini WAEC Paper 3 graph (T² vs L)
              val gLeft = w * 0.54f
              val gRight = w - 14f
              val gTop = 28f
              val gBottom = h - 26f
              val gw = (gRight - gLeft).coerceAtLeast(40f)
              val gh = (gBottom - gTop).coerceAtLeast(40f)

              drawShmText(textMeasurer, "WAEC T² vs L PLOT", Offset(gLeft, 6f), onSurface, 9.5f)
              // Axes
              drawLine(onSurface, Offset(gLeft, gBottom), Offset(gRight, gBottom), strokeWidth = 2f)
              drawLine(onSurface, Offset(gLeft, gBottom), Offset(gLeft, gTop), strokeWidth = 2f)

              val maxL = 2.5f
              val maxT2 = (slope.toFloat() * maxL).coerceAtLeast(10f)

              // Reference Earth slope dashed line
              val earthSlope = (4.0 * PI * PI / 9.81).toFloat()
              val earthEndT2 = min(earthSlope * maxL, maxT2)
              val earthEndL = earthEndT2 / earthSlope
              drawLine(
                outline,
                Offset(gLeft, gBottom),
                Offset(gLeft + (earthEndL / maxL) * gw, gBottom - (earthEndT2 / maxT2) * gh),
                strokeWidth = 1.5f,
                pathEffect = dash,
              )

              // Active planet line
              val endY = gBottom - ((slope.toFloat() * maxL) / maxT2).coerceIn(0f, 1f) * gh
              drawLine(semantics.success, Offset(gLeft, gBottom), Offset(gRight, endY), strokeWidth = 2.8f, cap = StrokeCap.Round)

              // Current (L, T²) plotted point
              val ptX = gLeft + (pendLengthM / maxL).coerceIn(0f, 1f) * gw
              val ptY = gBottom - (tSquared.toFloat() / maxT2).coerceIn(0f, 1f) * gh
              drawLine(primary.copy(alpha = 0.5f), Offset(ptX, gBottom), Offset(ptX, ptY), strokeWidth = 1.2f, pathEffect = dash)
              drawLine(primary.copy(alpha = 0.5f), Offset(gLeft, ptY), Offset(ptX, ptY), strokeWidth = 1.2f, pathEffect = dash)
              drawCircle(tertiary, 5.5f, Offset(ptX, ptY))

              drawShmText(
                textMeasurer,
                String.format(Locale.US, "T²=%.2f", tSquared),
                Offset((ptX - 24f).coerceIn(gLeft + 2f, gRight - 52f), (ptY - 17f).coerceAtLeast(gTop)),
                tertiary,
                9f,
              )
              drawShmText(textMeasurer, "L (m) →", Offset(gRight - 42f, gBottom + 4f), onSurfaceVariant, 8.5f)
              drawShmText(textMeasurer, "T² (s²)", Offset(gLeft + 4f, gTop), onSurfaceVariant, 8.5f)
            }
          }
        }

        LabeledLabSlider("String Length L", String.format(Locale.US, "%.2f m", pendLengthM), pendLengthM, { pendLengthM = it }, 0.25f..2.50f)
        LabeledLabSlider("Bob Mass m (Test Independence!)", String.format(Locale.US, "%.2f kg", bobMassKg), bobMassKg, { bobMassKg = it }, 0.10f..2.00f)
        LabeledLabSlider("Small Release Angle θ", "${swingAngleDeg.roundToInt()}°", swingAngleDeg, { swingAngleDeg = it }, 3f..10f)
        ScientificText(
          "Slide Bob Mass m from 0.10 kg to 2.00 kg: notice Period T stays completely locked! Switch to Moon (1.62 m/s²) to see why pendulum clocks run ~2.46× slower.",
          style = MaterialTheme.typography.bodySmall,
        )
      }

      ShmLabMode.SPRING_SHM -> {
        val omega = sqrt(springK / springMassKg.toDouble())
        val period = (2.0 * PI) / omega
        val freq = 1.0 / period
        val phiRad = phaseDeg * (PI / 180.0)
        val decay = if (dampingOn) exp(-0.14 * (phiRad / (2.0 * PI)) * 3.0) else 1.0
        val effAmp = springAmpM * decay
        val x = effAmp * sin(phiRad)
        val vMag = omega * effAmp * abs(cos(phiRad))
        val eTotal = 0.5 * springK * springAmpM * springAmpM
        val pe = 0.5 * springK * x * x
        val ke = (0.5 * springK * effAmp * effAmp - pe).coerceAtLeast(0.0)
        val lost = (eTotal - pe - ke).coerceAtLeast(0.0)

        LabMetricBanner(
          listOf(
            "ω / T" to String.format(Locale.US, "%.1f rad/s • %.2fs", omega, period),
            "x (disp.)" to String.format(Locale.US, "%+.3f m", x),
            "Speed |v|" to String.format(Locale.US, "%.2f m/s", vMag),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(
            selected = dampingOn,
            onClick = { dampingOn = !dampingOn },
            label = { Text(if (dampingOn) "Damping: Light (Decay)" else "Damping: Undamped Ideal") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_toggle_damping"),
          )
          FilterChip(
            selected = abs(phaseDeg - 45f) < 2f,
            onClick = { phaseDeg = 45f },
            label = { Text("x = A/√2 (KE=PE)") },
            modifier = Modifier.minimumInteractiveComponentSize(),
          )
          FilterChip(
            selected = abs(phaseDeg - 30f) < 2f,
            onClick = { phaseDeg = 30f },
            label = { Text("x = A/2 (PE=¼E)") },
            modifier = Modifier.minimumInteractiveComponentSize(),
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
                .height(216.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Spring simple harmonic motion phasor circle, waveform graph, and kinetic versus potential energy bars. Frequency ${String.format(Locale.US, "%.2f", freq)} Hz, damping ${if (dampingOn) "enabled" else "off"}."
                }
                .testTag("shm_lab_spring_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val midY = h * 0.40f
              val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)

              // Left: Reference Phasor Circle linked to SHM y-projection
              val cRadius = min(w * 0.14f, h * 0.25f)
              val cx = cRadius + 16f
              drawCircle(outline, cRadius, Offset(cx, midY), style = Stroke(1.8f))
              drawLine(outline.copy(alpha = 0.5f), Offset(cx - cRadius - 6f, midY), Offset(cx + cRadius + 6f, midY), strokeWidth = 1.2f)
              val px = cx + (cRadius * decay.toFloat()) * cos(phiRad).toFloat()
              val py = midY - (cRadius * decay.toFloat()) * sin(phiRad).toFloat()
              drawLine(primary, Offset(cx, midY), Offset(px, py), strokeWidth = 2.4f)
              drawCircle(primary, 5f, Offset(px, py))
              drawShmText(textMeasurer, "PHASOR", Offset(cx - 22f, 6f), onSurface, 9f)

              // Middle: Vertical helical spring + oscillating block
              val spX = cx + cRadius + 24f
              val wallY = midY - cRadius - 14f
              drawLine(onSurface, Offset(spX - 12f, wallY), Offset(spX + 12f, wallY), strokeWidth = 3f)
              val springPath = Path()
              springPath.moveTo(spX, wallY)
              val coils = 8
              val spanY = (py - 8f - wallY).coerceAtLeast(16f)
              for (i in 1..coils) {
                val zigX = spX + if (i % 2 == 0) 6f else -6f
                val zigY = wallY + (i.toFloat() / (coils + 1)) * spanY
                springPath.lineTo(zigX, zigY)
              }
              springPath.lineTo(spX, py - 8f)
              drawPath(springPath, secondary, style = Stroke(2f))
              drawRect(secondary, Offset(spX - 10f, py - 8f), Size(20f, 16f))
              // Horizontal projection link from phasor dot to spring block
              drawLine(tertiary, Offset(px, py), Offset(spX - 10f, py), strokeWidth = 1.5f, pathEffect = dash)

              // Right: Sine wave (undamped or exponentially damped)
              val wLeft = spX + 24f
              val wRight = w - 12f
              val ww = (wRight - wLeft).coerceAtLeast(48f)
              drawLine(outline, Offset(wLeft, midY), Offset(wRight, midY), strokeWidth = 1.4f)
              drawShmText(
                textMeasurer,
                if (dampingOn) "DAMPED x(t)" else "x = A sin(ωt)",
                Offset(wLeft, 6f),
                onSurface,
                9f,
              )

              val wavePath = Path()
              val cycles = 2.0f
              val steps = 80
              for (i in 0..steps) {
                val frac = i.toFloat() / steps
                val angle = frac * cycles * 2.0 * PI
                val env = if (dampingOn) exp(-0.14 * frac * cycles * 3.0).toFloat() else 1f
                val wx = wLeft + frac * ww
                val wy = midY - cRadius * env * sin(angle).toFloat()
                if (i == 0) wavePath.moveTo(wx, wy) else wavePath.lineTo(wx, wy)
              }
              drawPath(wavePath, primary, style = Stroke(2.4f))

              val cursorFrac = (phaseDeg / 720f).coerceIn(0f, 1f)
              val curX = wLeft + cursorFrac * ww
              drawLine(tertiary, Offset(spX + 10f, py), Offset(curX, py), strokeWidth = 1.2f, pathEffect = dash)
              drawCircle(tertiary, 5f, Offset(curX, py))

              // Bottom Energy Split Bars (PE + KE + Heat)
              val barTop = h * 0.77f
              val barLeft = 14f
              val barMaxW = (w - 28f).coerceAtLeast(60f)
              val safeE = eTotal.coerceAtLeast(0.0001)
              val peW = (barMaxW * (pe / safeE)).toFloat().coerceIn(0f, barMaxW)
              val keW = (barMaxW * (ke / safeE)).toFloat().coerceIn(0f, barMaxW - peW)
              val heatW = (barMaxW * (lost / safeE)).toFloat().coerceIn(0f, barMaxW - peW - keW)

              val pePct = ((pe / safeE) * 100.0).roundToInt()
              val kePct = ((ke / safeE) * 100.0).roundToInt()
              drawShmText(
                textMeasurer,
                String.format(Locale.US, "ENERGY (E=%.3f J): PE %d%% • KE %d%%", eTotal, pePct, kePct),
                Offset(barLeft, barTop - 16f),
                onSurfaceVariant,
                9f,
              )
              drawRect(tertiary, Offset(barLeft, barTop), Size(peW, 18f))
              drawRect(semantics.success, Offset(barLeft + peW, barTop), Size(keW, 18f))
              if (heatW > 1f) {
                drawRect(outline, Offset(barLeft + peW + keW, barTop), Size(heatW, 18f))
              }
              drawRect(onSurface.copy(alpha = 0.4f), Offset(barLeft, barTop), Size(barMaxW, 18f), style = Stroke(1.2f))
            }
          }
        }

        LabeledLabSlider("Phase Angle ωt", "${phaseDeg.roundToInt()}°", phaseDeg, { phaseDeg = it }, 0f..720f)
        LabeledLabSlider("Spring Mass m", String.format(Locale.US, "%.2f kg", springMassKg), springMassKg, { springMassKg = it }, 0.20f..2.00f)
        LabeledLabSlider("Spring Stiffness k", "${springK.roundToInt()} N/m", springK, { springK = it }, 20f..200f)
        LabeledLabSlider("Amplitude A", "${(springAmpM * 100f).roundToInt()} cm", springAmpM, { springAmpM = it }, 0.04f..0.20f)
        ScientificText(
          "Tap the preset chips above! At 30° (x = A/2), PE is only 25% (¼E) and KE is 75%. Exact 50/50 split occurs at 45° (x = A/√2)!",
          style = MaterialTheme.typography.bodySmall,
        )
      }

      ShmLabMode.ORBIT_LOOP -> {
        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(
            selected = orbitSub == OrbitSubMode.SATELLITE,
            onClick = { orbitSub = OrbitSubMode.SATELLITE },
            label = { Text("Satellite & Escape") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_sub_satellite"),
          )
          FilterChip(
            selected = orbitSub == OrbitSubMode.VERTICAL_LOOP,
            onClick = { orbitSub = OrbitSubMode.VERTICAL_LOOP },
            label = { Text("Vertical Circle Loop") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("shm_lab_sub_vertical"),
          )
        }

        if (orbitSub == OrbitSubMode.SATELLITE) {
          // Earth constants: R_E = 6.37e6 m, g0 = 9.81 m/s²
          val rRatio = 1.0 + altInRe.toDouble() // r / R_E
          val g0 = 9.81
          val reKm = 6371.0
          val altKm = altInRe.toDouble() * reKm
          val gH = g0 / (rRatio * rRatio)
          val vOrbSurface = sqrt(g0 * reKm * 1000.0) / 1000.0 // ~7.91 km/s
          val vOrb = vOrbSurface / sqrt(rRatio)
          val vEscLocal = vOrb * sqrt(2.0)
          val periodHrs = (2.0 * PI * sqrt(rRatio * rRatio * rRatio * (reKm * 1000.0) / g0)) / 3600.0

          LabMetricBanner(
            listOf(
              "Local g_h" to String.format(Locale.US, "%.2f m/s²", gH),
              "v_orb / v_e" to String.format(Locale.US, "%.2f / %.2f km/s", vOrb, vEscLocal),
              "Period T" to String.format(Locale.US, "%.1f h", periodHrs),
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
                      "Earth satellite orbit visualizer at altitude ${String.format(Locale.US, "%.2f", altInRe)} Earth radii, local gravity ${String.format(Locale.US, "%.2f", gH)} metres per second squared, orbital speed ${String.format(Locale.US, "%.2f", vOrb)} km per s."
                  }
                  .testTag("shm_lab_orbit_canvas"),
            ) {
              clipRect {
                val w = size.width
                val h = size.height
                val cx = w * 0.34f
                val cy = h * 0.52f
                val maxOrbitPx = min(cx - 14f, h * 0.44f)
                val earthPx = maxOrbitPx / 7.2f // fits up to r = 7 R_E (h = 6 R_E)
                val satOrbitPx = (earthPx * rRatio.toFloat()).coerceAtMost(maxOrbitPx)
                val geoPx = (earthPx * 6.62f).coerceAtMost(maxOrbitPx) // NigComSat-1R ~35,800 km -> r ~6.62 R_E
                val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)

                // Geostationary reference ring (NigComSat-1R)
                drawCircle(tertiary.copy(alpha = 0.45f), geoPx, Offset(cx, cy), style = Stroke(1.3f, pathEffect = dash))
                // Active satellite orbit ring
                drawCircle(primary, satOrbitPx, Offset(cx, cy), style = Stroke(2.2f))
                // Earth body
                drawCircle(semantics.success.copy(alpha = 0.35f), earthPx, Offset(cx, cy))
                drawCircle(semantics.success, earthPx, Offset(cx, cy), style = Stroke(2f))
                drawShmText(textMeasurer, "E", Offset(cx - 4f, cy - 6f), onSurface, 9f)

                // Satellite dot + inward F_g arrow + tangent v arrow
                val satAngle = -PI / 4.0
                val sx = cx + satOrbitPx * cos(satAngle).toFloat()
                val sy = cy + satOrbitPx * sin(satAngle).toFloat()
                drawCircle(tertiary, 6f, Offset(sx, sy))
                // Inward gravity line toward centre
                drawLine(secondary, Offset(sx, sy), Offset(cx + earthPx * cos(satAngle).toFloat(), cy + earthPx * sin(satAngle).toFloat()), strokeWidth = 1.8f)

                // Right readout panel
                val tx = w * 0.62f
                drawShmText(textMeasurer, "INVERSE-SQUARE AUDIT", Offset(tx, 14f), onSurface, 9.5f)
                drawShmText(textMeasurer, String.format(Locale.US, "h = %.2f R_E (%.0f km)", altInRe, altKm), Offset(tx, 38f), onSurfaceVariant, 9.5f)
                drawShmText(textMeasurer, String.format(Locale.US, "r = R + h = %.2f R_E", rRatio), Offset(tx, 58f), primary, 10f)
                drawShmText(textMeasurer, String.format(Locale.US, "g_h / g₀ = 1 / %.2f²", rRatio), Offset(tx, 78f), onSurfaceVariant, 9.5f)
                drawShmText(textMeasurer, String.format(Locale.US, "  = %.1f%% of surface", (gH / g0) * 100.0), Offset(tx, 96f), secondary, 9.5f)
                drawShmText(textMeasurer, "Dashed ring: GEO (24h)", Offset(tx, 128f), tertiary, 9f)
                drawShmText(textMeasurer, "NigComSat-1R ≈ 5.6 R_E", Offset(tx, 144f), onSurfaceVariant, 8.8f)
                drawShmText(textMeasurer, "v_e = √2 × v_orb always!", Offset(tx, 168f), semantics.success, 9f)
              }
            }
          }

          FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            FilterChip(selected = abs(altInRe - 1.0f) < 0.08f, onClick = { altInRe = 1.0f }, label = { Text("h = R (g/4)") }, modifier = Modifier.minimumInteractiveComponentSize())
            FilterChip(selected = abs(altInRe - 2.0f) < 0.08f, onClick = { altInRe = 2.0f }, label = { Text("h = 2R (g/9)") }, modifier = Modifier.minimumInteractiveComponentSize())
            FilterChip(selected = abs(altInRe - 5.62f) < 0.12f, onClick = { altInRe = 5.62f }, label = { Text("NigComSat-1R (GEO)") }, modifier = Modifier.minimumInteractiveComponentSize())
          }
          LabeledLabSlider("Altitude h (in Earth Radii R_E)", String.format(Locale.US, "%.2f R_E", altInRe), altInRe, { altInRe = it }, 0.06f..6.00f)
        } else {
          // Vertical Circle Stone-on-String tensions (take g = 10 m/s² for textbook clarity)
          val g = 10.0
          val vMin = sqrt(g * loopRadiusM.toDouble())
          val weight = loopMassKg * g
          val fc = (loopMassKg * loopSpeedMs * loopSpeedMs) / loopRadiusM.toDouble()
          val tTop = fc - weight
          val tBot = fc + weight
          val isSlack = tTop < 0.0

          LabMetricBanner(
            listOf(
              "v_min Top" to String.format(Locale.US, "%.2f m/s", vMin),
              (if (isSlack) "Top State" else "T_top") to (if (isSlack) "SLACK!" else String.format(Locale.US, "%.1f N", tTop)),
              "T_bottom" to String.format(Locale.US, "%.1f N", tBot),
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
                      "Vertical circle loop tension diagram with radius ${String.format(Locale.US, "%.1f", loopRadiusM)} m, speed ${String.format(Locale.US, "%.1f", loopSpeedMs)} m per s, bottom tension ${String.format(Locale.US, "%.1f", tBot)} N."
                  }
                  .testTag("shm_lab_orbit_canvas"),
            ) {
              clipRect {
                val w = size.width
                val h = size.height
                val cx = w * 0.30f
                val cy = h * 0.50f
                val rPx = min(cx - 18f, h * 0.36f)
                drawCircle(outline, rPx, Offset(cx, cy), style = Stroke(2f))
                drawCircle(onSurface, 3.5f, Offset(cx, cy))

                // Top stone
                val topColor = if (isSlack) errorColor else primary
                drawLine(topColor, Offset(cx, cy), Offset(cx, cy - rPx), strokeWidth = 2.4f)
                drawCircle(topColor, 7f, Offset(cx, cy - rPx))
                drawShmText(textMeasurer, if (isSlack) "SLACK!" else "TOP", Offset(cx + 12f, cy - rPx - 8f), topColor, 9.5f)

                // Bottom stone
                drawLine(semantics.success, Offset(cx, cy), Offset(cx, cy + rPx), strokeWidth = 3f)
                drawCircle(semantics.success, 7f, Offset(cx, cy + rPx))
                drawShmText(textMeasurer, "BOT (MAX T)", Offset(cx + 12f, cy + rPx - 6f), semantics.success, 9.5f)

                val tx = w * 0.56f
                drawShmText(textMeasurer, "VERTICAL CIRCLE (g=10)", Offset(tx, 14f), onSurface, 9.5f)
                drawShmText(textMeasurer, String.format(Locale.US, "Weight mg = %.1f N", weight), Offset(tx, 42f), onSurfaceVariant, 9.5f)
                drawShmText(textMeasurer, String.format(Locale.US, "mv²/r = %.1f N", fc), Offset(tx, 64f), primary, 9.5f)
                drawShmText(
                  textMeasurer,
                  if (isSlack) "T_top < 0 (falls inward!)" else String.format(Locale.US, "T_top = mv²/r − mg = %.1f N", tTop),
                  Offset(tx, 92f),
                  topColor,
                  9.5f,
                )
                drawShmText(
                  textMeasurer,
                  String.format(Locale.US, "T_bot = mv²/r + mg = %.1f N", tBot),
                  Offset(tx, 118f),
                  semantics.success,
                  9.5f,
                )
                drawShmText(textMeasurer, "String snaps at BOTTOM!", Offset(tx, 152f), secondary, 9.2f)
              }
            }
          }

          LabeledLabSlider("Speed v", String.format(Locale.US, "%.1f m/s", loopSpeedMs), loopSpeedMs, { loopSpeedMs = it }, 1.5f..10.0f)
          LabeledLabSlider("String Radius r", String.format(Locale.US, "%.2f m", loopRadiusM), loopRadiusM, { loopRadiusM = it }, 0.50f..2.00f)
          LabeledLabSlider("Stone Mass m", String.format(Locale.US, "%.2f kg", loopMassKg), loopMassKg, { loopMassKg = it }, 0.20f..2.00f)
        }
      }
    }
  }
}

private fun DrawScope.drawShmText(
  measurer: TextMeasurer,
  text: String,
  topLeft: Offset,
  color: Color,
  fontSizeSp: Float,
) {
  val layout =
    measurer.measure(
      text = text,
      style = TextStyle(color = color, fontSize = fontSizeSp.sp, fontWeight = FontWeight.SemiBold),
    )
  drawText(textLayoutResult = layout, topLeft = topLeft)
}
