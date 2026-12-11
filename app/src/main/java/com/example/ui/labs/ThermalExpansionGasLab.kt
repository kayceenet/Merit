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
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class ThermalLabMode {
  EXPANSION,
  GAS_PISTON,
  SCALE_WATER,
}

private enum class GasLawKind(val label: String, val tag: String) {
  BOYLE("Boyle (Const T)", "therm_lab_law_boyle"),
  CHARLES("Charles (Const P)", "therm_lab_law_charles"),
  PRESSURE("Pressure (Const V)", "therm_lab_law_pressure"),
}

/**
 * Three-mode interactive Thermal Expansion, Kinetic Gas Laws & Thermometry Lab for phys_08_heat_expansion:
 * 1. Solid Linear Expansion & Bimetallic Strip Thermostat (Steel/Brass/Aluminium rails + curved bimetal toggle)
 * 2. Ideal Gas Piston Simulator (Boyle's, Charles' & Pressure Laws with live Kelvin conversion & molecule dots)
 * 3. Uncalibrated Thermometer Interpolation (°C/K/°F) + Water 0–10°C Anomalous Density Peak (4°C)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun ThermalExpansionGasLab() {
  var mode by remember { mutableStateOf(ThermalLabMode.EXPANSION) }

  // Mode 1: Expansion & Bimetallic Strip
  var materialIdx by remember { mutableIntStateOf(0) }
  var l0Meters by remember { mutableFloatStateOf(20f) }
  var deltaT by remember { mutableFloatStateOf(50f) }
  var showBimetal by remember { mutableStateOf(false) }

  // Mode 2: Ideal Gas Piston (baseline: P0 = 2.0 atm, V0 = 300 cm³, θ0 = 27°C = 300 K)
  var gasLaw by remember { mutableStateOf(GasLawKind.BOYLE) }
  var boylePressure by remember { mutableFloatStateOf(2.0f) } // atm
  var gasTempC by remember { mutableFloatStateOf(27f) } // -50..227°C

  // Mode 3: Thermometer Calibration & Water Density
  var l0Cm by remember { mutableFloatStateOf(4f) }
  var l100Cm by remember { mutableFloatStateOf(24f) }
  var sampleTempC by remember { mutableFloatStateOf(40f) }
  var waterTempC by remember { mutableFloatStateOf(4f) }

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
        selected = mode == ThermalLabMode.EXPANSION,
        onClick = { mode = ThermalLabMode.EXPANSION },
        label = { Text("Expansion & Strip") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("therm_lab_mode_expansion"),
      )
      FilterChip(
        selected = mode == ThermalLabMode.GAS_PISTON,
        onClick = { mode = ThermalLabMode.GAS_PISTON },
        label = { Text("Gas Piston (PV/T)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("therm_lab_mode_gas"),
      )
      FilterChip(
        selected = mode == ThermalLabMode.SCALE_WATER,
        onClick = { mode = ThermalLabMode.SCALE_WATER },
        label = { Text("Scale & 4°C Water") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("therm_lab_mode_scale"),
      )
    }

    when (mode) {
      ThermalLabMode.EXPANSION -> {
        val names = listOf("Steel", "Brass", "Aluminium")
        val alphas = listOf(1.2e-5, 1.9e-5, 2.4e-5)
        val alpha = alphas[materialIdx]
        val deltaLmm = l0Meters * alpha * deltaT * 1000.0
        val gamma = 3.0 * alpha

        LabMetricBanner(
          listOf(
            "α (linear)" to String.format(Locale.US, "%.1e /K", alpha),
            "γ = 3α" to String.format(Locale.US, "%.1e /K", gamma),
            "ΔL Gain" to String.format(Locale.US, "%.1f mm", deltaLmm),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          names.forEachIndexed { idx, name ->
            FilterChip(
              selected = !showBimetal && materialIdx == idx,
              onClick = {
                showBimetal = false
                materialIdx = idx
              },
              label = { Text(name) },
              modifier = Modifier.minimumInteractiveComponentSize(),
            )
          }
          FilterChip(
            selected = showBimetal,
            onClick = { showBimetal = !showBimetal },
            label = { Text(if (showBimetal) "Bimetallic: ON" else "Bimetallic Strip") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("therm_lab_toggle_bimetal"),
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
                .height(198.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    if (showBimetal) {
                      "Brass on top of steel bimetallic strip heated by ${deltaT.roundToInt()} Kelvin, bending downward toward the steel side because brass has higher linear expansivity."
                    } else {
                      "${names[materialIdx]} railway bar of length ${l0Meters.roundToInt()} m heated by ${deltaT.roundToInt()} K expanding by ${String.format(Locale.US, "%.1f", deltaLmm)} mm."
                    }
                }
                .testTag("therm_lab_expansion_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)

              if (!showBimetal) {
                val leftWall = 26f
                val barY = h * 0.44f
                val barH = 34f
                val baseW = w * 0.56f
                val gainPx = ((deltaLmm.toFloat() / 60f) * (w * 0.24f)).coerceIn(2f, w * 0.25f)
                val nextRailX = leftWall + baseW + w * 0.22f
                val buckled = (leftWall + baseW + gainPx) >= nextRailX

                drawThermText(
                  textMeasurer,
                  "${names[materialIdx].uppercase(Locale.US)} RAIL EXPANSION (EXAGGERATED)",
                  Offset(leftWall, 14f),
                  onSurface,
                  9.5f,
                )
                // Rigid abutment wall
                drawRect(outline, Offset(12f, barY - 14f), Size(14f, barH + 28f))
                // Original bar length L0
                drawRect(primary.copy(alpha = 0.45f), Offset(leftWall, barY), Size(baseW, barH))
                drawRect(primary, Offset(leftWall, barY), Size(baseW, barH), style = Stroke(2f))
                // Added expansion ΔL highlight
                val gainColor = if (buckled) errorColor else tertiary
                drawRect(gainColor.copy(alpha = 0.65f), Offset(leftWall + baseW, barY), Size(gainPx, barH))
                drawLine(onSurface, Offset(leftWall + baseW, barY - 10f), Offset(leftWall + baseW, barY + barH + 10f), strokeWidth = 1.4f, pathEffect = dash)

                // Next adjacent rail end
                drawRect(outline.copy(alpha = 0.7f), Offset(nextRailX, barY), Size(w - nextRailX - 10f, barH))
                drawThermText(textMeasurer, "L₀ = ${l0Meters.roundToInt()} m", Offset(leftWall + baseW * 0.35f, barY + 10f), onSurface, 9.5f)
                drawThermText(
                  textMeasurer,
                  String.format(Locale.US, "+ΔL = %.1f mm", deltaLmm),
                  Offset(leftWall + baseW - 14f, barY - 26f),
                  gainColor,
                  9.5f,
                )
                drawThermText(
                  textMeasurer,
                  if (buckled) "⚠ GAP CLOSED — THERMAL BUCKLING!" else "✓ Expansion gap absorbs growth safely",
                  Offset(leftWall, barY + barH + 22f),
                  if (buckled) errorColor else semantics.success,
                  9.5f,
                )
                drawThermText(
                  textMeasurer,
                  String.format(Locale.US, "Note: β = 2α = %.1e /K  •  γ = 3α = %.1e /K", 2 * alpha, gamma),
                  Offset(leftWall, h - 22f),
                  onSurfaceVariant,
                  8.8f,
                )
              } else {
                // Curved Brass (top, higher α) + Steel (bottom, lower α) bimetallic strip thermostat
                val clampX = 34f
                val midY = h * 0.36f
                val spanX = w * 0.62f
                val bendPx = ((deltaT / 200f) * (h * 0.42f)).coerceIn(4f, h * 0.45f)
                val openContact = deltaT >= 90f

                drawThermText(textMeasurer, "BRASS (TOP, α=1.9e-5) + STEEL (BOTTOM, α=1.2e-5)", Offset(16f, 10f), onSurface, 9f)
                drawRect(outline, Offset(14f, midY - 18f), Size(20f, 44f))

                val brassPath = Path().apply {
                  moveTo(clampX, midY - 6f)
                  quadraticTo(clampX + spanX * 0.55f, midY - 6f, clampX + spanX, midY - 6f + bendPx)
                }
                val steelPath = Path().apply {
                  moveTo(clampX, midY + 4f)
                  quadraticTo(clampX + spanX * 0.55f, midY + 4f, clampX + spanX, midY + 4f + bendPx)
                }
                drawPath(brassPath, tertiary, style = Stroke(8f, cap = StrokeCap.Round))
                drawPath(steelPath, primary, style = Stroke(8f, cap = StrokeCap.Round))

                // Fixed electrical contact terminal above free end
                val contactX = clampX + spanX + 6f
                val contactY = midY + 12f
                drawCircle(if (openContact) errorColor else semantics.success, 6f, Offset(contactX, contactY))
                drawThermText(
                  textMeasurer,
                  if (openContact) "CIRCUIT OPEN (OFF)" else "CONTACT CLOSED (ON)",
                  Offset(clampX + spanX * 0.48f, contactY - 24f),
                  if (openContact) errorColor else semantics.success,
                  9.2f,
                )
                drawThermText(
                  textMeasurer,
                  "Heated: Brass expands MORE → bends DOWN toward Steel!",
                  Offset(16f, h - 22f),
                  secondary,
                  9f,
                )
              }
            }
          }
        }

        LabeledLabSlider("Temperature Rise Δθ", "${deltaT.roundToInt()} K (°C)", deltaT, { deltaT = it }, 10f..200f)
        if (!showBimetal) {
          LabeledLabSlider("Original Rail Length L₀", "${l0Meters.roundToInt()} m", l0Meters, { l0Meters = it }, 5f..50f)
        }
      }

      ThermalLabMode.GAS_PISTON -> {
        val t0 = 300.0 // 27°C
        val p0 = 2.0 // atm
        val v0 = 300.0 // cm³
        val curT = gasTempC.toDouble() + 273.0
        val curP: Double
        val curV: Double
        when (gasLaw) {
          GasLawKind.BOYLE -> {
            curP = boylePressure.toDouble()
            curV = (p0 * v0) / curP
          }
          GasLawKind.CHARLES -> {
            curP = p0
            curV = v0 * (curT / t0)
          }
          GasLawKind.PRESSURE -> {
            curV = v0
            curP = p0 * (curT / t0)
          }
        }
        val displayT = if (gasLaw == GasLawKind.BOYLE) t0 else curT

        LabMetricBanner(
          listOf(
            "Pressure P" to String.format(Locale.US, "%.2f atm", curP),
            "Volume V" to String.format(Locale.US, "%.0f cm³", curV),
            "Temp T (K)" to String.format(Locale.US, "%.0f K (%.0f°C)", displayT, displayT - 273.0),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          GasLawKind.entries.forEach { kind ->
            FilterChip(
              selected = gasLaw == kind,
              onClick = { gasLaw = kind },
              label = { Text(kind.label) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag(kind.tag),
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
                .height(198.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Ideal gas piston illustrating ${gasLaw.label}: pressure ${String.format(Locale.US, "%.2f", curP)} atm, volume ${curV.roundToInt()} cubic cm, Kelvin temperature ${displayT.roundToInt()} K."
                }
                .testTag("therm_lab_gas_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val cylL = 22f
              val cylR = w * 0.48f
              val cylT = 22f
              val cylB = h - 22f
              val cylH = cylB - cylT
              val volFrac = (curV / 600.0).toFloat().coerceIn(0.18f, 0.92f)
              val gasTop = cylB - cylH * volFrac

              // Trapped gas tint
              val gasTint =
                when {
                  displayT > 380 -> tertiary.copy(alpha = 0.30f)
                  displayT < 260 -> primary.copy(alpha = 0.25f)
                  else -> semantics.success.copy(alpha = 0.20f)
                }
              drawRect(gasTint, Offset(cylL, gasTop), Size(cylR - cylL, cylB - gasTop))

              // Deterministic pseudo-random kinetic gas molecules inside chamber
              val molCount = 16
              for (i in 0 until molCount) {
                val fx = (0.12f + 0.76f * ((i * 37 + 13) % 100) / 100f)
                val fy = (0.12f + 0.76f * ((i * 61 + 29) % 100) / 100f)
                val mx = cylL + fx * (cylR - cylL)
                val my = gasTop + fy * (cylB - gasTop)
                val angle = i * 1.15f
                val arrowL = (4f + (displayT.toFloat() - 200f) / 35f).coerceIn(4f, 14f)
                drawLine(primary.copy(alpha = 0.6f), Offset(mx, my), Offset(mx + arrowL * cos(angle), my + arrowL * sin(angle)), strokeWidth = 1.4f)
                drawCircle(primary, 3.5f, Offset(mx, my))
              }

              // Movable piston head & rod
              drawRect(secondary, Offset(cylL, gasTop - 10f), Size(cylR - cylL, 10f))
              drawLine(onSurface, Offset((cylL + cylR) * 0.5f, gasTop - 10f), Offset((cylL + cylR) * 0.5f, 6f), strokeWidth = 3f)

              // Cylinder walls
              val walls = Path().apply {
                moveTo(cylL, cylT)
                lineTo(cylL, cylB)
                lineTo(cylR, cylB)
                lineTo(cylR, cylT)
              }
              drawPath(walls, onSurface, style = Stroke(2.6f))

              // Right-hand law invariant audit
              val tx = w * 0.54f
              val pvOverT = (curP * curV) / displayT
              drawThermText(textMeasurer, "GENERAL GAS INVARIANT", Offset(tx, 16f), onSurface, 9.2f)
              drawThermText(textMeasurer, String.format(Locale.US, "PV / T = %.2f (const!)", pvOverT), Offset(tx, 42f), semantics.success, 10f)
              drawThermText(textMeasurer, "Baseline: 2.0 atm, 300 cm³", Offset(tx, 72f), onSurfaceVariant, 8.8f)
              drawThermText(textMeasurer, "at 27°C = 300 K", Offset(tx, 86f), onSurfaceVariant, 8.8f)
              val note =
                when (gasLaw) {
                  GasLawKind.BOYLE -> "P × V = 600 atm·cm³"
                  GasLawKind.CHARLES -> "V / T = 1.00 cm³/K"
                  GasLawKind.PRESSURE -> "P / T = 0.0067 atm/K"
                }
              drawThermText(textMeasurer, note, Offset(tx, 114f), primary, 9.5f)
              drawThermText(textMeasurer, "Always use T = °C + 273!", Offset(tx, 148f), tertiary, 9f)
            }
          }
        }

        if (gasLaw == GasLawKind.BOYLE) {
          LabeledLabSlider("Applied Pressure P", String.format(Locale.US, "%.1f atm", boylePressure), boylePressure, { boylePressure = it }, 1.0f..6.0f)
        } else {
          LabeledLabSlider("Gas Temperature θ", "${gasTempC.roundToInt()} °C (${(gasTempC + 273f).roundToInt()} K)", gasTempC, { gasTempC = it }, -23f..227f)
        }
      }

      ThermalLabMode.SCALE_WATER -> {
        val span = (l100Cm - l0Cm).coerceAtLeast(10f)
        val threadCm = l0Cm + (sampleTempC / 100f) * span
        val tempK = sampleTempC + 273f
        val tempF = sampleTempC * 1.8f + 32f
        // Smooth approximation around 4°C peak (1000.0 kg/m³ at 4°C)
        val rhoWater = 1000.0 - 0.008 * (waterTempC - 4f) * (waterTempC - 4f)

        LabMetricBanner(
          listOf(
            "Thread l_θ" to String.format(Locale.US, "%.1f cm", threadCm),
            "°C / K / °F" to String.format(Locale.US, "%.0f°C • %.0fK • %.0f°F", sampleTempC, tempK, tempF),
            "ρ_H₂O(${waterTempC.roundToInt()}°C)" to String.format(Locale.US, "%.2f kg/m³", rhoWater),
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
                .height(198.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Mercury thermometer reading ${String.format(Locale.US, "%.1f", threadCm)} cm at ${sampleTempC.roundToInt()} degrees Celsius, alongside water anomalous density curve peaking at 4 degrees Celsius."
                }
                .testTag("therm_lab_scale_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val dash = PathEffect.dashPathEffect(floatArrayOf(4f, 4f), 0f)

              // Left: Vertical uncalibrated mercury thermometer
              val bx = w * 0.19f
              val stemTop = 26f
              val stemBot = h - 38f
              val stemH = stemBot - stemTop
              val fillFrac = (sampleTempC / 100f).coerceIn(0f, 1f)
              val fillY = stemBot - fillFrac * stemH

              drawThermText(textMeasurer, "CALIBRATION", Offset(bx - 30f, 6f), onSurface, 9f)
              drawRect(outline.copy(alpha = 0.25f), Offset(bx - 6f, stemTop), Size(12f, stemH))
              drawRect(errorColor.copy(alpha = 0.78f), Offset(bx - 4f, fillY), Size(8f, stemBot - fillY))
              drawRect(onSurface, Offset(bx - 6f, stemTop), Size(12f, stemH), style = Stroke(1.6f))
              drawCircle(errorColor, 13f, Offset(bx, stemBot + 10f))
              drawCircle(onSurface, 13f, Offset(bx, stemBot + 10f), style = Stroke(1.6f))

              drawThermText(textMeasurer, "100° (${l100Cm.roundToInt()}cm)", Offset(bx + 12f, stemTop - 4f), onSurfaceVariant, 8.5f)
              drawThermText(textMeasurer, "0° (${l0Cm.roundToInt()}cm)", Offset(bx + 12f, stemBot - 10f), onSurfaceVariant, 8.5f)
              drawLine(tertiary, Offset(bx - 16f, fillY), Offset(bx + 16f, fillY), strokeWidth = 1.6f, pathEffect = dash)
              drawThermText(textMeasurer, "${sampleTempC.roundToInt()}°C", Offset(bx - 44f, fillY - 7f), tertiary, 9f)

              // Right: Anomalous density curve of water (0°C to 10°C peaking at 4°C)
              val gL = w * 0.50f
              val gR = w - 14f
              val gT = 28f
              val gB = h - 28f
              val gw = (gR - gL).coerceAtLeast(48f)
              val gh = (gB - gT).coerceAtLeast(48f)

              drawThermText(textMeasurer, "WATER DENSITY PEAK (4°C)", Offset(gL, 6f), onSurface, 9f)
              drawLine(onSurface, Offset(gL, gB), Offset(gR, gB), strokeWidth = 2f)
              drawLine(onSurface, Offset(gL, gB), Offset(gL, gT), strokeWidth = 2f)

              fun xOfT(t: Float) = gL + (t / 10f) * gw
              fun yOfRho(r: Double) = gB - (((r - 999.65) / 0.40).toFloat().coerceIn(0f, 1f)) * gh

              val curve = Path()
              for (i in 0..40) {
                val tc = i * 0.25f
                val r = 1000.0 - 0.008 * (tc - 4f) * (tc - 4f)
                val cx = xOfT(tc)
                val cy = yOfRho(r)
                if (i == 0) curve.moveTo(cx, cy) else curve.lineTo(cx, cy)
              }
              drawPath(curve, primary, style = Stroke(2.6f))

              val peakX = xOfT(4f)
              val peakY = yOfRho(1000.0)
              drawLine(semantics.success, Offset(peakX, gB), Offset(peakX, peakY), strokeWidth = 1.4f, pathEffect = dash)
              drawCircle(semantics.success, 4.5f, Offset(peakX, peakY))
              drawThermText(textMeasurer, "MAX 4°C", Offset(peakX - 18f, peakY - 14f), semantics.success, 8.5f)

              val curX = xOfT(waterTempC)
              val curY = yOfRho(rhoWater)
              drawCircle(tertiary, 5.5f, Offset(curX, curY))
              drawThermText(textMeasurer, "0°", Offset(gL - 3f, gB + 4f), onSurfaceVariant, 8.5f)
              drawThermText(textMeasurer, "4°", Offset(peakX - 4f, gB + 4f), semantics.success, 8.5f)
              drawThermText(textMeasurer, "10°C", Offset(gR - 22f, gB + 4f), onSurfaceVariant, 8.5f)
            }
          }
        }

        LabeledLabSlider("Sample Bath Temp θ", "${sampleTempC.roundToInt()} °C", sampleTempC, { sampleTempC = it }, 0f..100f)
        LabeledLabSlider("Water Curve Temp", "${waterTempC.roundToInt()} °C", waterTempC, { waterTempC = it }, 0f..10f)
        ScientificText(
          "Watch ρ_H₂O climb as water warms from 0°C → 4°C (contracts!), peak at 1,000.00 kg/m³ at 4°C, then drop above 4°C!",
          style = MaterialTheme.typography.bodySmall,
        )
      }
    }
  }
}

private fun DrawScope.drawThermText(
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
