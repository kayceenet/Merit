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
import kotlin.math.roundToInt

private enum class FluidLabMode {
  BUOYANCY_TANK,
  UTUBE_PRESS,
  HOOKE_SPRINGS,
}

private enum class PressureSubMode {
  U_TUBE,
  HYDRAULIC,
}

private enum class SpringArrangement(val label: String, val tag: String) {
  SINGLE("Single (k)", "fluid_lab_spring_single"),
  PARALLEL("Parallel (2k)", "fluid_lab_spring_parallel"),
  SERIES("Series (k/2)", "fluid_lab_spring_series"),
}

/**
 * Three-mode interactive Pressure, Upthrust, Flotation & Elasticity Virtual Lab for phys_07_fluids_elasticity:
 * 1. Archimedes Buoyancy Tank (material & liquid presets incl. mercury; floating waterline vs spring-balance reading)
 * 2. U-Tube Immiscible Liquids (h₁ρ₁ = h₂ρ₂) & Pascal Hydraulic Lift (F₂ = F₁(D/d)²)
 * 3. Hooke's Law Springs Lab (Single, Parallel 2k, Series k/2 with live F–e energy triangle area ½Fe)
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun FluidsElasticityLab() {
  var mode by remember { mutableStateOf(FluidLabMode.BUOYANCY_TANK) }

  // Mode 1: Buoyancy Tank (block volume 500 cm³ = 5.0e-4 m³, g = 10 m/s²)
  var solidDensity by remember { mutableFloatStateOf(7800f) }
  var fluidDensity by remember { mutableFloatStateOf(1000f) }

  // Mode 2: U-Tube & Hydraulic Press
  var pressureSub by remember { mutableStateOf(PressureSubMode.U_TUBE) }
  var waterColCm by remember { mutableFloatStateOf(12f) }
  var oilDensity by remember { mutableFloatStateOf(800f) }
  var hydInputF by remember { mutableFloatStateOf(50f) }
  var hydDiamRatio by remember { mutableFloatStateOf(5f) } // D / d

  // Mode 3: Hooke's Law Springs
  var arrangement by remember { mutableStateOf(SpringArrangement.SINGLE) }
  var baseK by remember { mutableFloatStateOf(200f) }
  var loadF by remember { mutableFloatStateOf(40f) }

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
        selected = mode == FluidLabMode.BUOYANCY_TANK,
        onClick = { mode = FluidLabMode.BUOYANCY_TANK },
        label = { Text("Buoyancy Tank") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_mode_buoyancy"),
      )
      FilterChip(
        selected = mode == FluidLabMode.UTUBE_PRESS,
        onClick = { mode = FluidLabMode.UTUBE_PRESS },
        label = { Text("U-Tube & Press") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_mode_pressure"),
      )
      FilterChip(
        selected = mode == FluidLabMode.HOOKE_SPRINGS,
        onClick = { mode = FluidLabMode.HOOKE_SPRINGS },
        label = { Text("Hooke Springs") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_mode_elastic"),
      )
    }

    when (mode) {
      FluidLabMode.BUOYANCY_TANK -> {
        val volM3 = 0.0005 // 500 cm³
        val g = 10.0
        val wAir = solidDensity * volM3 * g
        val floats = solidDensity <= fluidDensity
        val fracSub = (solidDensity / fluidDensity).coerceIn(0f, 1f)
        val upthrust = if (floats) wAir else fluidDensity * volM3 * g
        val apparentW = (wAir - upthrust).coerceAtLeast(0.0)
        val rdSolid = solidDensity / 1000f

        LabMetricBanner(
          listOf(
            "W_air (500 cm³)" to String.format(Locale.US, "%.1f N", wAir),
            "Upthrust U" to String.format(Locale.US, "%.1f N", upthrust),
            (if (floats) "Submerged" else "Apparent W") to
              (if (floats) "${(fracSub * 100f).roundToInt()}% (FLOATS)" else String.format(Locale.US, "%.1f N", apparentW)),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(selected = solidDensity in 650f..750f, onClick = { solidDensity = 700f }, label = { Text("Wood (700)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(selected = solidDensity in 860f..940f, onClick = { solidDensity = 900f }, label = { Text("Ice (900)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(selected = solidDensity in 2600f..2800f, onClick = { solidDensity = 2700f }, label = { Text("Alum (2700)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(selected = solidDensity > 7000f, onClick = { solidDensity = 7800f }, label = { Text("Steel (7800)") }, modifier = Modifier.minimumInteractiveComponentSize())
        }
        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(selected = fluidDensity in 750f..850f, onClick = { fluidDensity = 800f }, label = { Text("Oil (800)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(selected = fluidDensity in 990f..1010f, onClick = { fluidDensity = 1000f }, label = { Text("Water (1000)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(selected = fluidDensity in 1020f..1040f, onClick = { fluidDensity = 1030f }, label = { Text("Sea (1030)") }, modifier = Modifier.minimumInteractiveComponentSize())
          FilterChip(
            selected = fluidDensity > 10000f,
            onClick = { fluidDensity = 13600f },
            label = { Text("Mercury (13600)") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_liquid_mercury"),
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
                    "Archimedes buoyancy tank showing solid density ${solidDensity.roundToInt()} kg per cubic metre inside fluid density ${fluidDensity.roundToInt()} kg per cubic metre. ${if (floats) "Block floats with ${(fracSub * 100f).roundToInt()} percent submerged." else "Block sinks with apparent weight ${String.format(Locale.US, "%.1f", apparentW)} N."}"
                }
                .testTag("fluid_lab_buoyancy_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height

              // Tank geometry on left
              val tankL = w * 0.10f
              val tankR = w * 0.50f
              val tankTop = h * 0.24f
              val tankBot = h * 0.88f
              val liqY = h * 0.44f
              val liqColor =
                when {
                  fluidDensity > 10000f -> onSurfaceVariant.copy(alpha = 0.34f)
                  fluidDensity < 900f -> tertiary.copy(alpha = 0.28f)
                  else -> primary.copy(alpha = 0.24f)
                }

              drawRect(liqColor, Offset(tankL, liqY), Size(tankR - tankL, tankBot - liqY))
              drawLine(primary, Offset(tankL, liqY), Offset(tankR, liqY), strokeWidth = 2.2f)

              // Glass tank walls
              val tankPath =
                Path().apply {
                  moveTo(tankL, tankTop)
                  lineTo(tankL, tankBot)
                  lineTo(tankR, tankBot)
                  lineTo(tankR, tankTop)
                }
              drawPath(tankPath, onSurface, style = Stroke(2.6f))

              // Solid block position (floating straddles liqY; sinking hangs submerged on spring thread)
              val blkW = (tankR - tankL) * 0.42f
              val blkH = 44f
              val blkCx = (tankL + tankR) * 0.5f
              val blkTop =
                if (floats) {
                  liqY - blkH * (1f - fracSub)
                } else {
                  (liqY + (tankBot - liqY - blkH) * 0.55f)
                }

              if (!floats) {
                // Spring balance above tank holding submerged block
                drawRect(outline.copy(alpha = 0.5f), Offset(blkCx - 12f, 6f), Size(24f, 28f))
                drawRect(onSurface, Offset(blkCx - 12f, 6f), Size(24f, 28f), style = Stroke(1.6f))
                drawLine(onSurface, Offset(blkCx, 34f), Offset(blkCx, blkTop), strokeWidth = 2f)
                drawFluidText(textMeasurer, String.format(Locale.US, "%.1fN", apparentW), Offset(blkCx + 16f, 12f), secondary, 9.5f)
              } else {
                drawFluidText(textMeasurer, "FLOATING: U = W", Offset(tankL + 10f, 12f), semantics.success, 9.5f)
              }

              drawRect(secondary.copy(alpha = 0.65f), Offset(blkCx - blkW * 0.5f, blkTop), Size(blkW, blkH))
              drawRect(onSurface, Offset(blkCx - blkW * 0.5f, blkTop), Size(blkW, blkH), style = Stroke(2f))
              drawFluidText(textMeasurer, "${solidDensity.roundToInt()}", Offset(blkCx - 14f, blkTop + 14f), onSurface, 9.5f)

              // Force arrows (Upthrust green UP, Weight tertiary DOWN)
              val arrowLen = 28f
              drawLine(semantics.success, Offset(blkCx - blkW * 0.5f - 12f, blkTop + blkH), Offset(blkCx - blkW * 0.5f - 12f, blkTop + blkH - arrowLen), strokeWidth = 2.6f)
              drawFluidText(textMeasurer, "U", Offset(blkCx - blkW * 0.5f - 22f, blkTop + blkH - arrowLen - 2f), semantics.success, 9f)
              drawLine(tertiary, Offset(blkCx + blkW * 0.5f + 12f, blkTop), Offset(blkCx + blkW * 0.5f + 12f, blkTop + arrowLen), strokeWidth = 2.6f)
              drawFluidText(textMeasurer, "W", Offset(blkCx + blkW * 0.5f + 16f, blkTop + arrowLen - 10f), tertiary, 9f)

              // Right-hand audit summary
              val tx = w * 0.56f
              drawFluidText(textMeasurer, "ARCHIMEDES AUDIT", Offset(tx, 14f), onSurface, 9.5f)
              drawFluidText(textMeasurer, String.format(Locale.US, "ρ_solid = %.0f kg/m³", solidDensity), Offset(tx, 40f), onSurfaceVariant, 9.5f)
              drawFluidText(textMeasurer, String.format(Locale.US, "RD_solid = %.2f (no unit)", rdSolid), Offset(tx, 58f), primary, 9.5f)
              drawFluidText(textMeasurer, String.format(Locale.US, "ρ_fluid = %.0f kg/m³", fluidDensity), Offset(tx, 78f), onSurfaceVariant, 9.5f)
              drawFluidText(
                textMeasurer,
                if (floats) "Exposed: ${((1f - fracSub) * 100f).roundToInt()}% above" else "100% submerged",
                Offset(tx, 106f),
                if (floats) semantics.success else secondary,
                9.5f,
              )
              drawFluidText(
                textMeasurer,
                String.format(Locale.US, "V_disp = %.0f cm³", 500f * fracSub),
                Offset(tx, 128f),
                onSurfaceVariant,
                9.5f,
              )
              drawFluidText(textMeasurer, "Note: Steel FLOATS in", Offset(tx, 156f), tertiary, 8.8f)
              drawFluidText(textMeasurer, "Mercury (7800 < 13600)!", Offset(tx, 170f), tertiary, 8.8f)
            }
          }
        }

        ScientificText(
          "Select Steel (7800) and tap Mercury (13600): even solid steel floats with ~57% submerged because mercury is denser!",
          style = MaterialTheme.typography.bodySmall,
        )
      }

      FluidLabMode.UTUBE_PRESS -> {
        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          FilterChip(
            selected = pressureSub == PressureSubMode.U_TUBE,
            onClick = { pressureSub = PressureSubMode.U_TUBE },
            label = { Text("U-Tube Liquids") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_sub_utube"),
          )
          FilterChip(
            selected = pressureSub == PressureSubMode.HYDRAULIC,
            onClick = { pressureSub = PressureSubMode.HYDRAULIC },
            label = { Text("Hydraulic Press") },
            modifier = Modifier.minimumInteractiveComponentSize().testTag("fluid_lab_sub_hydraulic"),
          )
        }

        if (pressureSub == PressureSubMode.U_TUBE) {
          val oilColCm = waterColCm * (1000f / oilDensity.coerceAtLeast(400f))
          val pInterfacePa = (waterColCm / 100f) * 1000f * 10f

          LabMetricBanner(
            listOf(
              "h_water" to String.format(Locale.US, "%.1f cm", waterColCm),
              "h_oil (taller)" to String.format(Locale.US, "%.1f cm", oilColCm),
              "P_interface" to String.format(Locale.US, "%.0f Pa", pInterfacePa),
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
                  .height(196.dp)
                  .padding(8.dp)
                  .semantics {
                    contentDescription =
                      "U-tube immiscible liquid balance: water column ${String.format(Locale.US, "%.1f", waterColCm)} cm balancing oil column ${String.format(Locale.US, "%.1f", oilColCm)} cm of density ${oilDensity.roundToInt()} kg per cubic metre."
                  }
                  .testTag("fluid_lab_pressure_canvas"),
            ) {
              clipRect {
                val w = size.width
                val h = size.height
                val leftX = w * 0.22f
                val rightX = w * 0.44f
                val tubeW = 24f
                val topY = 18f
                val botY = h - 22f
                val interfaceY = botY - 28f
                val pxPerCm = ((interfaceY - topY - 10f) / 28f).coerceAtLeast(2f)
                val dash = PathEffect.dashPathEffect(floatArrayOf(5f, 5f), 0f)

                // Water bottom + left arm
                val waterTopY = (interfaceY - waterColCm * pxPerCm).coerceAtLeast(topY)
                val oilTopY = (interfaceY - oilColCm * pxPerCm).coerceAtLeast(topY)
                drawRect(primary.copy(alpha = 0.35f), Offset(leftX, botY - 20f), Size(rightX - leftX + tubeW, 20f))
                drawRect(primary.copy(alpha = 0.35f), Offset(leftX, waterTopY), Size(tubeW, botY - waterTopY))
                drawRect(primary.copy(alpha = 0.35f), Offset(rightX, interfaceY), Size(tubeW, botY - interfaceY))
                // Oil column right arm above interface
                drawRect(tertiary.copy(alpha = 0.45f), Offset(rightX, oilTopY), Size(tubeW, interfaceY - oilTopY))

                // U-tube outlines
                drawRect(onSurface, Offset(leftX, topY), Size(tubeW, botY - topY), style = Stroke(2f))
                drawRect(onSurface, Offset(rightX, topY), Size(tubeW, botY - topY), style = Stroke(2f))
                drawLine(onSurface, Offset(leftX, botY), Offset(rightX + tubeW, botY), strokeWidth = 2.4f)

                // Common interface dashed line
                drawLine(secondary, Offset(leftX - 18f, interfaceY), Offset(rightX + tubeW + 18f, interfaceY), strokeWidth = 1.8f, pathEffect = dash)
                drawFluidText(textMeasurer, "h_w", Offset(leftX - 28f, (waterTopY + interfaceY) * 0.5f - 6f), primary, 9.5f)
                drawFluidText(textMeasurer, "h_o", Offset(rightX + tubeW + 6f, (oilTopY + interfaceY) * 0.5f - 6f), tertiary, 9.5f)

                val tx = w * 0.60f
                drawFluidText(textMeasurer, "U-TUBE BALANCE", Offset(tx, 18f), onSurface, 9.5f)
                drawFluidText(textMeasurer, "h₁ ρ₁ = h₂ ρ₂", Offset(tx, 42f), primary, 10.5f)
                drawFluidText(textMeasurer, String.format(Locale.US, "Water: %.1f × 1000", waterColCm), Offset(tx, 70f), onSurfaceVariant, 9.2f)
                drawFluidText(textMeasurer, String.format(Locale.US, "Oil: %.1f × %.0f", oilColCm, oilDensity), Offset(tx, 90f), tertiary, 9.2f)
                drawFluidText(textMeasurer, "Lighter liquid ALWAYS", Offset(tx, 126f), secondary, 9f)
                drawFluidText(textMeasurer, "stands taller above", Offset(tx, 140f), secondary, 9f)
                drawFluidText(textMeasurer, "the common boundary!", Offset(tx, 154f), secondary, 9f)
              }
            }
          }

          LabeledLabSlider("Water Height h_w", String.format(Locale.US, "%.1f cm", waterColCm), waterColCm, { waterColCm = it }, 6f..18f)
          LabeledLabSlider("Oil Density ρ_oil", "${oilDensity.roundToInt()} kg/m³", oilDensity, { oilDensity = it }, 650f..950f)
        } else {
          val ratioSq = hydDiamRatio * hydDiamRatio
          val fOut = hydInputF * ratioSq
          LabMetricBanner(
            listOf(
              "D / d Ratio" to String.format(Locale.US, "%.1f×", hydDiamRatio),
              "VR = (D/d)²" to String.format(Locale.US, "%.1f×", ratioSq),
              "Ideal Load F₂" to String.format(Locale.US, "%.0f N", fOut),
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
                  .height(196.dp)
                  .padding(8.dp)
                  .semantics {
                    contentDescription =
                      "Pascal hydraulic press with diameter ratio ${String.format(Locale.US, "%.1f", hydDiamRatio)}, input force ${hydInputF.roundToInt()} N, lifting ideal output load ${fOut.roundToInt()} N."
                  }
                  .testTag("fluid_lab_pressure_canvas"),
            ) {
              clipRect {
                val w = size.width
                val h = size.height
                val baseY = h * 0.84f
                val leftW = 30f
                val rightW = (leftW * hydDiamRatio.coerceIn(1.8f, 4.2f)).coerceAtMost(w * 0.36f)
                val leftX = w * 0.16f
                val rightX = w * 0.46f
                val fluidTopL = h * 0.44f
                val fluidTopR = h * 0.40f

                // Enclosed incompressible oil
                drawRect(tertiary.copy(alpha = 0.30f), Offset(leftX, fluidTopL), Size(leftW, baseY - fluidTopL))
                drawRect(tertiary.copy(alpha = 0.30f), Offset(rightX, fluidTopR), Size(rightW, baseY - fluidTopR))
                drawRect(tertiary.copy(alpha = 0.30f), Offset(leftX, baseY - 26f), Size(rightX - leftX + rightW, 26f))

                // Pistons
                drawRect(primary, Offset(leftX, fluidTopL - 12f), Size(leftW, 12f))
                drawRect(semantics.success, Offset(rightX, fluidTopR - 14f), Size(rightW, 14f))

                // Labels
                drawFluidText(textMeasurer, "F₁ = ${hydInputF.roundToInt()} N ↓", Offset(leftX - 18f, fluidTopL - 36f), primary, 9.5f)
                drawFluidText(textMeasurer, "F₂ = ${fOut.roundToInt()} N ↑", Offset(rightX + 4f, fluidTopR - 38f), semantics.success, 10f)
                drawFluidText(textMeasurer, "Equal Pressure P = F₁/A₁ = F₂/A₂", Offset(leftX, baseY + 6f), onSurfaceVariant, 9.2f)
              }
            }
          }

          LabeledLabSlider("Input Force F₁", "${hydInputF.roundToInt()} N", hydInputF, { hydInputF = it }, 20f..200f)
          LabeledLabSlider("Diameter Ratio D / d", String.format(Locale.US, "%.1f", hydDiamRatio), hydDiamRatio, { hydDiamRatio = it }, 2f..8f)
        }
      }

      FluidLabMode.HOOKE_SPRINGS -> {
        val kEff =
          when (arrangement) {
            SpringArrangement.SINGLE -> baseK
            SpringArrangement.PARALLEL -> baseK * 2f
            SpringArrangement.SERIES -> baseK * 0.5f
          }
        val extM = loadF / kEff.coerceAtLeast(1f)
        val extCm = extM * 100f
        val energyJ = 0.5f * loadF * extM

        LabMetricBanner(
          listOf(
            "Effective k" to "${kEff.roundToInt()} N/m",
            "Extension e" to String.format(Locale.US, "%.1f cm", extCm),
            "Elastic E (½Fe)" to String.format(Locale.US, "%.2f J", energyJ),
          ),
        )

        FlowRow(
          modifier = Modifier.fillMaxWidth(),
          horizontalArrangement = Arrangement.spacedBy(8.dp),
          verticalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          SpringArrangement.entries.forEach { arr ->
            FilterChip(
              selected = arrangement == arr,
              onClick = { arrangement = arr },
              label = { Text(arr.label) },
              modifier = Modifier.minimumInteractiveComponentSize().testTag(arr.tag),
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
                .height(206.dp)
                .padding(8.dp)
                .semantics {
                  contentDescription =
                    "Hooke's law spring setup in ${arrangement.name} arrangement with effective stiffness ${kEff.roundToInt()} N per m, extension ${String.format(Locale.US, "%.1f", extCm)} cm, and stored energy ${String.format(Locale.US, "%.2f", energyJ)} J."
                }
                .testTag("fluid_lab_elastic_canvas"),
          ) {
            clipRect {
              val w = size.width
              val h = size.height
              val cx = w * 0.23f
              val ceilY = 18f
              drawLine(onSurface, Offset(cx - 42f, ceilY), Offset(cx + 42f, ceilY), strokeWidth = 3.5f)

              val maxDrawH = h - 68f
              val spLen = (52f + (extCm / 80f).coerceIn(0f, 1f) * (maxDrawH - 52f))

              fun drawCoil(x: Float, yStart: Float, yEnd: Float, tint: Color) {
                val p = Path()
                p.moveTo(x, yStart)
                val coils = 8
                for (i in 1..coils) {
                  val zx = x + if (i % 2 == 0) 7f else -7f
                  val zy = yStart + (i.toFloat() / (coils + 1)) * (yEnd - yStart)
                  p.lineTo(zx, zy)
                }
                p.lineTo(x, yEnd)
                drawPath(p, tint, style = Stroke(2.2f))
              }

              when (arrangement) {
                SpringArrangement.SINGLE -> drawCoil(cx, ceilY, ceilY + spLen, primary)
                SpringArrangement.PARALLEL -> {
                  drawCoil(cx - 16f, ceilY, ceilY + spLen, semantics.success)
                  drawCoil(cx + 16f, ceilY, ceilY + spLen, semantics.success)
                  drawLine(onSurface, Offset(cx - 22f, ceilY + spLen), Offset(cx + 22f, ceilY + spLen), strokeWidth = 3f)
                }
                SpringArrangement.SERIES -> {
                  val mid = ceilY + spLen * 0.5f
                  drawCoil(cx, ceilY, mid, tertiary)
                  drawCircle(onSurface, 3f, Offset(cx, mid))
                  drawCoil(cx, mid, ceilY + spLen, primary)
                }
              }

              // Hanging load block
              drawRect(secondary.copy(alpha = 0.7f), Offset(cx - 20f, ceilY + spLen), Size(40f, 24f))
              drawRect(onSurface, Offset(cx - 20f, ceilY + spLen), Size(40f, 24f), style = Stroke(1.8f))
              drawFluidText(textMeasurer, "${loadF.roundToInt()} N", Offset(cx - 14f, ceilY + spLen + 6f), onSurface, 9.2f)

              // Right-hand F vs e graph with shaded Area = ½Fe
              val gL = w * 0.52f
              val gR = w - 14f
              val gT = 28f
              val gB = h - 26f
              val gw = (gR - gL).coerceAtLeast(40f)
              val gh = (gB - gT).coerceAtLeast(40f)

              drawFluidText(textMeasurer, "F vs e (Area = ½Fe)", Offset(gL, 6f), onSurface, 9.5f)
              drawLine(onSurface, Offset(gL, gB), Offset(gR, gB), strokeWidth = 2f)
              drawLine(onSurface, Offset(gL, gB), Offset(gL, gT), strokeWidth = 2f)

              val maxEcm = 80f
              val maxLoad = 100f
              val px = gL + (extCm / maxEcm).coerceIn(0f, 1f) * gw
              val py = gB - (loadF / maxLoad).coerceIn(0f, 1f) * gh

              val tri =
                Path().apply {
                  moveTo(gL, gB)
                  lineTo(px, py)
                  lineTo(px, gB)
                  close()
                }
              drawPath(tri, primary.copy(alpha = 0.25f))
              drawLine(primary, Offset(gL, gB), Offset(px, py), strokeWidth = 2.6f)
              drawCircle(tertiary, 5f, Offset(px, py))

              drawFluidText(textMeasurer, String.format(Locale.US, "E=%.2fJ", energyJ), Offset((px - 22f).coerceIn(gL + 4f, gR - 48f), (py - 17f).coerceAtLeast(gT)), tertiary, 9f)
              drawFluidText(textMeasurer, "e (cm) →", Offset(gR - 44f, gB + 4f), onSurfaceVariant, 8.5f)
              drawFluidText(textMeasurer, "F (N)", Offset(gL + 4f, gT), onSurfaceVariant, 8.5f)
            }
          }
        }

        LabeledLabSlider("Applied Load F", "${loadF.roundToInt()} N", loadF, { loadF = it }, 10f..100f)
        LabeledLabSlider("Single Spring Constant k", "${baseK.roundToInt()} N/m", baseK, { baseK = it }, 100f..400f)
        ScientificText(
          "Flip from Parallel (2k) to Series (k/2) at the exact same load: extension jumps 4× larger (series is SOFTER)!",
          style = MaterialTheme.typography.bodySmall,
        )
      }
    }
  }
}

private fun DrawScope.drawFluidText(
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
