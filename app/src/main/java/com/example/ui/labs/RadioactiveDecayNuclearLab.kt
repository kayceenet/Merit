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
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class NuclearLabMode(val tag: String, val label: String) {
  HALF_LIFE_DECAY("nuc_lab_mode_decay", "Half-Life & Background"),
  RADIATION_CHAMBER("nuc_lab_mode_radiation", "α / β⁻ / γ Deflection"),
  NUCLEAR_ENERGY("nuc_lab_mode_energy", "Fission, Fusion & Δmc²"),
}

private enum class RadiationRay(val tag: String, val label: String, val chargeTxt: String) {
  ALPHA("nuc_lab_rad_alpha", "Alpha (⁴₂He)", "+2e (Heavy)"),
  BETA("nuc_lab_rad_beta", "Beta⁻ (⁰₋₁e)", "−1e (Light)"),
  GAMMA("nuc_lab_rad_gamma", "Gamma (γ)", "0 (Photon)"),
}

private enum class ShieldBarrier(val tag: String, val label: String) {
  PAPER("nuc_lab_shield_paper", "Thin Paper"),
  ALUMINIUM("nuc_lab_shield_al", "5 mm Aluminium"),
  THICK_LEAD("nuc_lab_shield_lead", "Thick Lead"),
}

private enum class NuclearReactionMode(val tag: String, val label: String) {
  FISSION("nuc_lab_rxn_fission", "U-235 Fission"),
  FUSION("nuc_lab_rxn_fusion", "D–T Solar Fusion"),
}

/**
 * Interactive 3-mode Canvas lab for Physics Topic 16 (Nuclear Physics & Radioactivity):
 * 1. Half-Life Exponential Decay Curve & Ambient Background Counter Protocol
 * 2. Magnetic Field Deflection & Absorber Shielding Bench for α, β⁻, γ Beams
 * 3. Fission Reactor (Moderator vs Control Rods), D–T Fusion & Mass-Defect ΔE = Δmc² Simulator
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun RadioactiveDecayNuclearLab() {
  var mode by remember { mutableStateOf(NuclearLabMode.HALF_LIFE_DECAY) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      NuclearLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      NuclearLabMode.HALF_LIFE_DECAY -> HalfLifeBackgroundMode()
      NuclearLabMode.RADIATION_CHAMBER -> RadiationFieldShieldMode()
      NuclearLabMode.NUCLEAR_ENERGY -> NuclearEnergyReactorMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun HalfLifeBackgroundMode() {
  var n0Index by remember { mutableStateOf(1) } // 400, 800, 1600
  val n0Options = listOf(400f, 800f, 1600f)
  val n0 = n0Options[n0Index]
  var halfLives by remember { mutableFloatStateOf(2.0f) }
  var includeBackground by remember { mutableStateOf(true) }
  val backgroundCpm = if (includeBackground) 40 else 0

  val remaining = n0 * 0.5f.pow(halfLives)
  val decayed = n0 - remaining
  val gmTotal = remaining + backgroundCpm

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val labelStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Medium)
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)

  LabMetricBanner(
    listOf(
      "Net Remaining" to "${remaining.roundToInt()} cpm",
      "Decayed Sample" to "${decayed.roundToInt()} cpm",
      "GM Meter Total" to "${gmTotal.roundToInt()} cpm",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    listOf("N₀ = 400", "N₀ = 800", "N₀ = 1600").forEachIndexed { idx, lbl ->
      FilterChip(
        selected = n0Index == idx,
        onClick = { n0Index = idx },
        label = { Text(lbl) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("nuc_lab_n0_$idx"),
      )
    }
    FilterChip(
      selected = includeBackground,
      onClick = { includeBackground = !includeBackground },
      label = { Text(if (includeBackground) "Background: +40 cpm ON" else "Background: 0 cpm") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("nuc_lab_toggle_bg"),
    )
  }

  LabeledLabSlider(
    label = "Elapsed Half-Lives (n = t / T_{1/2})",
    valueText = String.format(Locale.US, "%.1f t½", halfLives),
    value = halfLives,
    onValueChange = { halfLives = (it * 2f).roundToInt() / 2f },
    valueRange = 0f..5f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nuc_lab_decay_canvas"),
  ) {
    val w = size.width
    val h = size.height
    val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 5f), 0f)
    val axL = w * 0.14f
    val axR = w * 0.72f
    val axTop = h * 0.14f
    val axBot = h * 0.82f
    val plotW = axR - axL
    val plotH = axBot - axTop

    // Exponential decay axes
    drawLine(labelColor, Offset(axL, axTop), Offset(axL, axBot), 2.5f)
    drawLine(labelColor, Offset(axL, axBot), Offset(axR, axBot), 2.5f)

    // Constant background floor line if enabled
    val bgY = axBot - plotH * (backgroundCpm / n0)
    if (includeBackground) {
      drawLine(errorColor.copy(alpha = 0.7f), Offset(axL, bgY), Offset(axR, bgY), 2.0f, pathEffect = dash)
      val bgTag = textMeasurer.measure("Bg=40", TextStyle(color = errorColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
      drawText(bgTag, topLeft = Offset(axR - bgTag.size.width - 2f, bgY - bgTag.size.height - 2f))
    }

    // Net decay curve: N(n) = n0 * 0.5^n
    val curve = Path()
    for (i in 0..50) {
      val stepN = 5f * (i / 50f)
      val px = axL + plotW * (stepN / 5f)
      val py = axBot - plotH * 0.5f.pow(stepN)
      if (i == 0) curve.moveTo(px, py) else curve.lineTo(px, py)
    }
    drawPath(curve, primaryColor, style = Stroke(3.0f, cap = StrokeCap.Round))

    // Current selected point marker
    val curX = axL + plotW * (halfLives / 5f)
    val curY = axBot - plotH * 0.5f.pow(halfLives)
    drawLine(secondaryColor.copy(alpha = 0.5f), Offset(curX, axBot), Offset(curX, curY), 1.8f, pathEffect = dash)
    drawLine(secondaryColor.copy(alpha = 0.5f), Offset(axL, curY), Offset(curX, curY), 1.8f, pathEffect = dash)
    drawCircle(secondaryColor, 6.0f, Offset(curX, curY))

    val titleTxt = textMeasurer.measure("N(t) = N₀(½)ⁿ", boldStyle.copy(color = primaryColor))
    drawText(titleTxt, topLeft = Offset(axL + 6f, h * 0.04f))
    val xTxt = textMeasurer.measure("n (half-lives 0..5)", labelStyle.copy(color = mutedColor))
    drawText(xTxt, topLeft = Offset(axL + plotW * 0.25f, axBot + 5f))

    // Right panel: Remaining vs Decayed stacked sample bar
    val barX = w * 0.79f
    val barW = w * 0.14f
    val remFrac = 0.5f.pow(halfLives)
    val decH = plotH * (1f - remFrac)
    val remH = plotH * remFrac

    drawRect(
      color = tertiaryColor.copy(alpha = 0.28f),
      topLeft = Offset(barX, axTop),
      size = Size(barW, decH),
    )
    drawRect(
      color = primaryColor.copy(alpha = 0.85f),
      topLeft = Offset(barX, axTop + decH),
      size = Size(barW, remH),
    )
    drawRect(
      color = labelColor.copy(alpha = 0.6f),
      topLeft = Offset(barX, axTop),
      size = Size(barW, plotH),
      style = Stroke(1.8f),
    )
    val pctRem = (remFrac * 100f).roundToInt()
    val remLbl = textMeasurer.measure("Left $pctRem%", boldStyle.copy(color = primaryColor))
    drawText(remLbl, topLeft = Offset(barX - 6f, h * 0.04f))
    val decLbl = textMeasurer.measure("Dec ${100 - pctRem}%", TextStyle(color = tertiaryColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
    drawText(decLbl, topLeft = Offset(barX - 4f, axBot + 5f))
  }

  ScientificText(
    text = "Remaining N = ${n0.roundToInt()} × (1/2)^$halfLives = ${remaining.roundToInt()} cpm  |  GM Display = ${remaining.roundToInt()} + $backgroundCpm = ${gmTotal.roundToInt()} cpm (never halve ambient background!).",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RadiationFieldShieldMode() {
  var ray by remember { mutableStateOf(RadiationRay.ALPHA) }
  var barrier by remember { mutableStateOf(ShieldBarrier.PAPER) }

  val blocked =
    when (ray) {
      RadiationRay.ALPHA -> true
      RadiationRay.BETA -> barrier != ShieldBarrier.PAPER
      RadiationRay.GAMMA -> barrier == ShieldBarrier.THICK_LEAD
    }

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val mutedStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Radiation" to ray.label,
      "Charge" to ray.chargeTxt,
      "Absorber Result" to if (blocked) "BLOCKED" else "PENETRATES",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    RadiationRay.entries.forEach { entry ->
      FilterChip(
        selected = ray == entry,
        onClick = { ray = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
  }

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    ShieldBarrier.entries.forEach { entry ->
      FilterChip(
        selected = barrier == entry,
        onClick = { barrier = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
  }

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nuc_lab_radiation_canvas"),
  ) {
    val w = size.width
    val h = size.height
    val midY = h * 0.50f

    // Left: Lead collimator block
    drawRoundRect(
      color = secondaryColor.copy(alpha = 0.25f),
      topLeft = Offset(w * 0.04f, h * 0.34f),
      size = Size(w * 0.12f, h * 0.32f),
      cornerRadius = CornerRadius(6f, 6f),
    )
    drawRoundRect(
      color = secondaryColor,
      topLeft = Offset(w * 0.04f, h * 0.34f),
      size = Size(w * 0.12f, h * 0.32f),
      cornerRadius = CornerRadius(6f, 6f),
      style = Stroke(2.2f),
    )
    val srcLbl = textMeasurer.measure("Source", boldStyle.copy(color = secondaryColor))
    drawText(srcLbl, topLeft = Offset(w * 0.045f, h * 0.22f))

    // Center-Left: Magnetic Field B into page (× grid)
    val bLeft = w * 0.22f
    val bRight = w * 0.54f
    drawRect(
      color = primaryColor.copy(alpha = 0.07f),
      topLeft = Offset(bLeft, h * 0.14f),
      size = Size(bRight - bLeft, h * 0.72f),
    )
    drawRect(
      color = primaryColor.copy(alpha = 0.35f),
      topLeft = Offset(bLeft, h * 0.14f),
      size = Size(bRight - bLeft, h * 0.72f),
      style = Stroke(1.5f),
    )
    val bLbl = textMeasurer.measure("B-Field (× into page)", mutedStyle.copy(color = primaryColor, fontWeight = FontWeight.Bold))
    drawText(bLbl, topLeft = Offset(bLeft + 8f, h * 0.04f))
    for (col in 0..3) {
      for (row in 0..2) {
        val cx = bLeft + (bRight - bLeft) * (0.16f + col * 0.22f)
        val cy = h * (0.28f + row * 0.22f)
        drawLine(primaryColor.copy(alpha = 0.45f), Offset(cx - 4f, cy - 4f), Offset(cx + 4f, cy + 4f), 1.4f)
        drawLine(primaryColor.copy(alpha = 0.45f), Offset(cx - 4f, cy + 4f), Offset(cx + 4f, cy - 4f), 1.4f)
      }
    }

    // Beam collimator line to B-field entry
    val beamColor =
      when (ray) {
        RadiationRay.ALPHA -> errorColor
        RadiationRay.BETA -> tertiaryColor
        RadiationRay.GAMMA -> successColor
      }
    drawLine(beamColor, Offset(w * 0.16f, midY), Offset(bLeft, midY), 3.4f)

    // Ghost reference curves for comparison + active highlighted trajectory
    val ghostAlpha = Path().apply {
      moveTo(bLeft, midY)
      quadraticTo((bLeft + bRight) * 0.5f, midY - h * 0.04f, bRight, midY - h * 0.14f)
    }
    val ghostBeta = Path().apply {
      moveTo(bLeft, midY)
      quadraticTo((bLeft + bRight) * 0.45f, midY + h * 0.10f, bRight, midY + h * 0.32f)
    }
    val exitY =
      when (ray) {
        RadiationRay.ALPHA -> midY - h * 0.14f
        RadiationRay.BETA -> midY + h * 0.32f
        RadiationRay.GAMMA -> midY
      }
    drawPath(ghostAlpha, errorColor.copy(alpha = if (ray == RadiationRay.ALPHA) 1f else 0.22f), style = Stroke(if (ray == RadiationRay.ALPHA) 4f else 1.8f))
    drawPath(ghostBeta, tertiaryColor.copy(alpha = if (ray == RadiationRay.BETA) 1f else 0.22f), style = Stroke(if (ray == RadiationRay.BETA) 4f else 1.8f))
    drawLine(
      color = successColor.copy(alpha = if (ray == RadiationRay.GAMMA) 1f else 0.22f),
      start = Offset(bLeft, midY),
      end = Offset(bRight, midY),
      strokeWidth = if (ray == RadiationRay.GAMMA) 3.8f else 1.8f,
    )

    val aLbl = textMeasurer.measure("α (+2)", TextStyle(color = errorColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
    val gLbl = textMeasurer.measure("γ (0)", TextStyle(color = successColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
    val beLbl = textMeasurer.measure("β⁻ (−1)", TextStyle(color = tertiaryColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
    drawText(aLbl, topLeft = Offset(bRight - 36f, midY - h * 0.24f))
    drawText(gLbl, topLeft = Offset(bRight - 32f, midY - 14f))
    drawText(beLbl, topLeft = Offset(bRight - 42f, midY + h * 0.22f))

    // Right side: Shielding Absorber Wall & GM Counter Tube
    val shieldX = w * 0.67f
    val shieldW =
      when (barrier) {
        ShieldBarrier.PAPER -> 4f
        ShieldBarrier.ALUMINIUM -> 14f
        ShieldBarrier.THICK_LEAD -> 28f
      }
    drawLine(beamColor, Offset(bRight, exitY), Offset(shieldX, exitY), 3.4f)
    drawRect(
      color = secondaryColor.copy(alpha = 0.7f),
      topLeft = Offset(shieldX, h * 0.14f),
      size = Size(shieldW, h * 0.72f),
    )
    val bName = textMeasurer.measure(barrier.label, boldStyle)
    drawText(bName, topLeft = Offset(shieldX - 18f, h * 0.88f))

    // GM Tube detector on far right
    val gmX = w * 0.84f
    if (!blocked) {
      drawNucArrow(Offset(shieldX + shieldW, exitY), Offset(gmX, exitY), beamColor, 3.4f)
    }
    drawRoundRect(
      color = if (blocked) outlineColor.copy(alpha = 0.2f) else beamColor.copy(alpha = 0.22f),
      topLeft = Offset(gmX, h * 0.22f),
      size = Size(w * 0.12f, h * 0.56f),
      cornerRadius = CornerRadius(10f, 10f),
    )
    drawRoundRect(
      color = if (blocked) outlineColor else beamColor,
      topLeft = Offset(gmX, h * 0.22f),
      size = Size(w * 0.12f, h * 0.56f),
      cornerRadius = CornerRadius(10f, 10f),
      style = Stroke(2.2f),
    )
    val gmTxt = textMeasurer.measure(if (blocked) "GM: 0" else "GM: HIT!", boldStyle.copy(color = if (blocked) mutedColor else beamColor))
    drawText(gmTxt, topLeft = Offset(gmX + 4f, h * 0.45f))
  }

  val ruleNote =
    when (ray) {
      RadiationRay.ALPHA -> "Heavy +2 α curves slightly upward (Fleming LHR), packs maximum ionization, and stops cleanly at thin paper."
      RadiationRay.BETA -> "Light −1 β⁻ curves sharply downward in the opposite direction; penetrates paper but stops inside 5 mm Aluminium."
      RadiationRay.GAMMA -> "Uncharged γ photons travel dead straight through E/B fields and require thick high-density Lead to attenuate."
    }
  ScientificText(text = ruleNote, style = MaterialTheme.typography.bodySmall)
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun NuclearEnergyReactorMode() {
  var reaction by remember { mutableStateOf(NuclearReactionMode.FISSION) }
  var controlRodDepth by remember { mutableFloatStateOf(50f) } // 0% withdrawn -> 100% full scram
  var massDefectMg by remember { mutableFloatStateOf(2.0f) } // ×10⁻⁶ kg

  // ΔE = Δm c² with Δm in mg (10⁻⁶ kg), c² = 9×10¹⁶ → ΔE = mg * 9e10 J
  val energyGj = massDefectMg * 90f // 1e-6 * 9e16 = 9e10 J = 90 GJ per mg!
  val reactorState =
    when {
      controlRodDepth >= 70f -> "Subcritical (Shutdown)"
      controlRodDepth <= 30f -> "Supercritical Surge!"
      else -> "Critical Steady (1:1)"
    }

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val subStyle = TextStyle(color = labelColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Δm Annihilated" to String.format(Locale.US, "%.1f mg", massDefectMg),
      "Energy Δmc²" to String.format(Locale.US, "%.0f GJ", energyGj),
      if (reaction == NuclearReactionMode.FISSION) "Reactor State" to reactorState else "Plasma Temp" to "> 10⁸ K",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    NuclearReactionMode.entries.forEach { entry ->
      FilterChip(
        selected = reaction == entry,
        onClick = { reaction = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
  }

  LabeledLabSlider(
    label = "Mass Defect Δm (milligrams = ×10⁻⁶ kg)",
    valueText = String.format(Locale.US, "%.1f mg", massDefectMg),
    value = massDefectMg,
    onValueChange = { massDefectMg = (it * 2f).roundToInt() / 2f },
    valueRange = 0.5f..10.0f,
  )

  if (reaction == NuclearReactionMode.FISSION) {
    LabeledLabSlider(
      label = "Boron Control Rod Insertion (absorbs neutrons)",
      valueText = "${controlRodDepth.roundToInt()}%",
      value = controlRodDepth,
      onValueChange = { controlRodDepth = it.roundToInt().toFloat() },
      valueRange = 0f..100f,
    )
  }

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nuc_lab_energy_canvas"),
  ) {
    val w = size.width
    val h = size.height
    val cy = h * 0.52f

    if (reaction == NuclearReactionMode.FISSION) {
      // Left: Neutron striking U-235
      drawCircle(secondaryColor, 6f, Offset(w * 0.08f, cy))
      drawNucArrow(Offset(w * 0.10f, cy), Offset(w * 0.22f, cy), secondaryColor, 2.5f)
      drawCircle(primaryColor.copy(alpha = 0.25f), 26f, Offset(w * 0.30f, cy))
      drawCircle(primaryColor, 26f, Offset(w * 0.30f, cy), style = Stroke(2.5f))
      val uLbl = textMeasurer.measure("²³⁵U", boldStyle.copy(color = primaryColor))
      drawText(uLbl, topLeft = Offset(w * 0.27f, cy - 8f))

      // Control Rod slider & Moderator tank visual in middle
      val modX = w * 0.44f
      val rodH = (h * 0.65f) * (controlRodDepth / 100f)
      drawRect(
        color = tertiaryColor.copy(alpha = 0.14f),
        topLeft = Offset(modX, h * 0.16f),
        size = Size(w * 0.16f, h * 0.68f),
      )
      drawRect(
        color = errorColor.copy(alpha = 0.78f),
        topLeft = Offset(modX + w * 0.06f, h * 0.12f),
        size = Size(w * 0.04f, rodH),
      )
      val rodLbl = textMeasurer.measure("B Rod", TextStyle(color = errorColor, fontSize = 9.sp, fontWeight = FontWeight.Bold))
      drawText(rodLbl, topLeft = Offset(modX + w * 0.03f, h * 0.03f))
      val modLbl = textMeasurer.measure("Graphite", subStyle.copy(color = tertiaryColor, fontWeight = FontWeight.Bold))
      drawText(modLbl, topLeft = Offset(modX + 6f, h * 0.86f))

      // Daughter nuclei + outgoing neutrons surviving rod absorption
      val survivingNeutrons = if (controlRodDepth >= 70f) 0 else if (controlRodDepth <= 30f) 3 else 1
      drawCircle(successColor.copy(alpha = 0.25f), 19f, Offset(w * 0.74f, cy - 26f))
      drawCircle(successColor, 19f, Offset(w * 0.74f, cy - 26f), style = Stroke(2.2f))
      drawCircle(successColor.copy(alpha = 0.25f), 16f, Offset(w * 0.74f, cy + 28f))
      drawCircle(successColor, 16f, Offset(w * 0.74f, cy + 28f), style = Stroke(2.2f))
      val baTxt = textMeasurer.measure("Ba", boldStyle.copy(color = successColor))
      val krTxt = textMeasurer.measure("Kr", boldStyle.copy(color = successColor))
      drawText(baTxt, topLeft = Offset(w * 0.72f, cy - 33f))
      drawText(krTxt, topLeft = Offset(w * 0.72f, cy + 21f))

      for (nIdx in 0 until survivingNeutrons) {
        val ny = cy - 24f + nIdx * 24f
        drawNucArrow(Offset(w * 0.80f, ny), Offset(w * 0.93f, ny), secondaryColor, 2.2f)
      }
      val nInfo = textMeasurer.measure("$survivingNeutrons free n", boldStyle.copy(color = secondaryColor))
      drawText(nInfo, topLeft = Offset(w * 0.78f, h * 0.04f))
    } else {
      // D-T Fusion Plasma Merge Diagram
      drawCircle(primaryColor.copy(alpha = 0.24f), 20f, Offset(w * 0.16f, cy - 24f))
      drawCircle(primaryColor, 20f, Offset(w * 0.16f, cy - 24f), style = Stroke(2.4f))
      drawCircle(secondaryColor.copy(alpha = 0.24f), 22f, Offset(w * 0.16f, cy + 26f))
      drawCircle(secondaryColor, 22f, Offset(w * 0.16f, cy + 26f), style = Stroke(2.4f))
      drawText(textMeasurer.measure("²H", boldStyle.copy(color = primaryColor)), topLeft = Offset(w * 0.145f, cy - 31f))
      drawText(textMeasurer.measure("³H", boldStyle.copy(color = secondaryColor)), topLeft = Offset(w * 0.145f, cy + 19f))

      drawNucArrow(Offset(w * 0.23f, cy - 18f), Offset(w * 0.44f, cy - 4f), primaryColor, 2.5f)
      drawNucArrow(Offset(w * 0.23f, cy + 20f), Offset(w * 0.44f, cy + 4f), secondaryColor, 2.5f)

      // Starburst fusion core
      drawCircle(errorColor.copy(alpha = 0.20f), 32f, Offset(w * 0.52f, cy))
      drawCircle(errorColor, 26f, Offset(w * 0.52f, cy), style = Stroke(2.5f))
      drawText(textMeasurer.measure("10⁸ K", boldStyle.copy(color = errorColor)), topLeft = Offset(w * 0.485f, cy - 7f))

      // Outputs He-4 + neutron + 17.6 MeV
      drawNucArrow(Offset(w * 0.60f, cy - 6f), Offset(w * 0.75f, cy - 22f), successColor, 2.6f)
      drawNucArrow(Offset(w * 0.60f, cy + 6f), Offset(w * 0.78f, cy + 22f), tertiaryColor, 2.6f)
      drawCircle(successColor.copy(alpha = 0.25f), 22f, Offset(w * 0.83f, cy - 22f))
      drawCircle(successColor, 22f, Offset(w * 0.83f, cy - 22f), style = Stroke(2.4f))
      drawText(textMeasurer.measure("⁴He", boldStyle.copy(color = successColor)), topLeft = Offset(w * 0.805f, cy - 29f))
      drawText(textMeasurer.measure("+ ¹₀n + 17.6 MeV", boldStyle.copy(color = tertiaryColor)), topLeft = Offset(w * 0.68f, cy + 26f))
    }
  }

  ScientificText(
    text =
      if (reaction == NuclearReactionMode.FISSION)
        "²³⁵₉₂U + ¹₀n → ¹⁴¹₅₆Ba + ⁹²₃₆Kr + 3¹₀n  |  Graphite/D₂O slows neutrons; Boron/Cadmium rods absorb excess neutrons."
      else
        "²₁H + ³₁H → ⁴₂He + ¹₀n + 17.6 MeV  |  Requires ~10⁸ K plasma to overcome +1/+1 electrostatic repulsion.",
    style = MaterialTheme.typography.bodySmall,
  )
}

private fun DrawScope.drawNucArrow(
  start: Offset,
  end: Offset,
  color: Color,
  strokeWidth: Float = 2.5f,
) {
  drawLine(color, start, end, strokeWidth = strokeWidth, cap = StrokeCap.Round)
  val dx = (end.x - start.x).toDouble()
  val dy = (end.y - start.y).toDouble()
  if (dx * dx + dy * dy < 4.0) return
  val angle = kotlin.math.atan2(dy, dx)
  val headLen = 8f
  val spread = 0.50
  drawLine(
    color,
    end,
    Offset(end.x - (headLen * cos(angle - spread)).toFloat(), end.y - (headLen * sin(angle - spread)).toFloat()),
    strokeWidth = strokeWidth,
    cap = StrokeCap.Round,
  )
  drawLine(
    color,
    end,
    Offset(end.x - (headLen * cos(angle + spread)).toFloat(), end.y - (headLen * sin(angle + spread)).toFloat()),
    strokeWidth = strokeWidth,
    cap = StrokeCap.Round,
  )
}
