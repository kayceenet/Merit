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
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class IndicesLogsLabMode(val tag: String, val label: String) {
  FRACTIONAL_INDICES("ils_lab_mode_indices", "Root-First Indices"),
  LOG_EVALUATOR("ils_lab_mode_logs", "Table-Free Logs & Domain"),
  SURD_FINANCE("ils_lab_mode_surds", "Conjugate Surds & VAT"),
}

private data class IndexBaseOption(
  val id: String,
  val tag: String,
  val baseNum: Int,
  val baseDen: Int,
  val rootOrder: Int,
  val rootNum: Int,
  val rootDen: Int,
)

private data class LogTargetPreset(
  val id: String,
  val tag: String,
  val label: String,
  val factorDesc: String,
  val valueStr: String,
  val barNotation: String?,
  val components: List<Pair<String, Float>>,
)

/**
 * Interactive 3-mode Canvas lab for Mathematics Topic 02 (Fractions, Percentages, Indices, Logs & Surds):
 * 1. Root-First Negative/Fractional Index Pipeline + y = 2^x vs log2(x) Inverse Curves
 * 2. Table-Free Logarithm Prime-Component Decomposer & Extraneous Root Domain Guard
 * 3. Conjugate Surd Cross-Term Canceller & Reverse-VAT / Reducing Depreciation Comparator
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun IndicesLogsSurdsLab() {
  var mode by remember { mutableStateOf(IndicesLogsLabMode.FRACTIONAL_INDICES) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      IndicesLogsLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      IndicesLogsLabMode.FRACTIONAL_INDICES -> RootFirstIndicesMode()
      IndicesLogsLabMode.LOG_EVALUATOR -> TableFreeLogsDomainMode()
      IndicesLogsLabMode.SURD_FINANCE -> ConjugateSurdsFinanceMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RootFirstIndicesMode() {
  val baseOptions = remember {
    listOf(
      IndexBaseOption("8", "ils_lab_base_8", 8, 1, 3, 2, 1),
      IndexBaseOption("16", "ils_lab_base_16", 16, 1, 4, 2, 1),
      IndexBaseOption("27/8", "ils_lab_base_27_8", 27, 8, 3, 3, 2),
      IndexBaseOption("16/81", "ils_lab_base_16_81", 16, 81, 4, 2, 3),
    )
  }
  var selectedBaseId by remember { mutableStateOf("27/8") }
  var isNegativeExp by remember { mutableStateOf(true) }
  var powerMag by remember { mutableFloatStateOf(2f) }

  val baseOpt = baseOptions.first { it.id == selectedBaseId }
  val pMag = powerMag.roundToInt().coerceIn(1, 3)
  val signedP = if (isNegativeExp) -pMag else pMag

  // After negative flip:
  val postFlipNum = if (isNegativeExp) baseOpt.baseDen else baseOpt.baseNum
  val postFlipDen = if (isNegativeExp) baseOpt.baseNum else baseOpt.baseDen
  val rootN = if (isNegativeExp) baseOpt.rootDen else baseOpt.rootNum
  val rootD = if (isNegativeExp) baseOpt.rootNum else baseOpt.rootDen
  val finalNum = rootN.toDouble().pow(pMag).roundToInt()
  val finalDen = rootD.toDouble().pow(pMag).roundToInt()

  val baseDisplay = if (baseOpt.baseDen == 1) "${baseOpt.baseNum}" else "(${baseOpt.baseNum}/${baseOpt.baseDen})"
  val postFlipStr = if (postFlipDen == 1) "$postFlipNum" else "$postFlipNum/$postFlipDen"
  val rootStr = if (rootD == 1) "$rootN" else "$rootN/$rootD"
  val finalStr = if (finalDen == 1) "$finalNum" else "$finalNum / $finalDen"

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val successColor = MaterialTheme.semanticColors.success
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val subStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Expression" to "$baseDisplay^($signedP/${baseOpt.rootOrder})",
      "Root First" to "$rootStr",
      "Final Value" to finalStr,
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    baseOptions.forEach { opt ->
      FilterChip(
        selected = selectedBaseId == opt.id,
        onClick = { selectedBaseId = opt.id },
        label = { Text(opt.id) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(opt.tag),
      )
    }
    FilterChip(
      selected = isNegativeExp,
      onClick = { isNegativeExp = !isNegativeExp },
      label = { Text(if (isNegativeExp) "Sign: Negative (−)" else "Sign: Positive (+)") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("ils_lab_toggle_neg"),
    )
  }

  LabeledLabSlider(
    label = "Numerator Power Magnitude |p|",
    valueText = "Exponent = $signedP/${baseOpt.rootOrder}",
    value = powerMag,
    onValueChange = { powerMag = it.roundToInt().toFloat() },
    valueRange = 1f..3f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("ils_lab_indices_canvas"),
  ) {
    val w = size.width
    val h = size.height

    // 3-step pipeline cards across top half
    val boxY = h * 0.14f
    val boxH = h * 0.34f
    val boxW = w * 0.27f
    val x1 = w * 0.04f
    val x2 = w * 0.365f
    val x3 = w * 0.69f

    fun drawStepBox(x: Float, color: Color, title: String, content: String) {
      drawRect(color.copy(alpha = 0.12f), Offset(x, boxY), Size(boxW, boxH))
      drawRect(color, Offset(x, boxY), Size(boxW, boxH), style = Stroke(2f))
      drawText(textMeasurer.measure(title, subStyle.copy(color = color, fontWeight = FontWeight.Bold)), topLeft = Offset(x + 6f, boxY + 5f))
      drawText(textMeasurer.measure(content, boldStyle.copy(color = labelColor, fontSize = 11.sp)), topLeft = Offset(x + 6f, boxY + boxH * 0.45f))
    }

    drawStepBox(
      x1,
      primaryColor,
      if (isNegativeExp) "1. Flip Reciprocal" else "1. Positive Base",
      if (isNegativeExp) "→ ($postFlipStr)^($pMag/${baseOpt.rootOrder})" else "→ $baseDisplay^($pMag/${baseOpt.rootOrder})",
    )
    drawBaseArrow(Offset(x1 + boxW + 2f, boxY + boxH / 2f), Offset(x2 - 2f, boxY + boxH / 2f), mutedColor, 2f)

    drawStepBox(
      x2,
      secondaryColor,
      "2. ${baseOpt.rootOrder}th-Root First",
      "→ ($rootStr)^$pMag",
    )
    drawBaseArrow(Offset(x2 + boxW + 2f, boxY + boxH / 2f), Offset(x3 - 2f, boxY + boxH / 2f), mutedColor, 2f)

    drawStepBox(
      x3,
      successColor,
      "3. Raise to ^$pMag",
      "= $finalStr",
    )

    // Bottom section: Mini Inverse Pair (y = 2^x vs y = log2(x) mirror check)
    val gyTop = h * 0.56f
    val gyBot = h * 0.92f
    drawLine(outlineColor, Offset(w * 0.05f, gyTop - 4f), Offset(w * 0.95f, gyTop - 4f), 1.4f)
    drawText(
      textMeasurer.measure("Inverse Equivalence Check: b^y = x  ⇔  log_b(x) = y", boldStyle.copy(color = tertiaryColor)),
      topLeft = Offset(w * 0.05f, gyTop + 4f),
    )
    drawText(
      textMeasurer.measure("Example: 2^3 = 8  ⇔  log₂(8) = 3   |   2^(−2) = 0.25  ⇔  log₂(0.25) = −2", subStyle.copy(color = labelColor)),
      topLeft = Offset(w * 0.05f, gyBot - 22f),
    )
  }

  ScientificText(
    text = "Always Flip (if negative), take the ${baseOpt.rootOrder}th-root FIRST ($rootStr), then raise to power $pMag → $finalStr.",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TableFreeLogsDomainMode() {
  val presets = remember {
    listOf(
      LogTargetPreset(
        "18", "ils_lab_log_18", "log₁₀(18)", "18 = 2 × 3²", "1.2552", null,
        listOf("log₂(2)=0.301" to 0.3010f, "2·log 3=0.954" to 0.9542f),
      ),
      LogTargetPreset(
        "45", "ils_lab_log_45", "log₁₀(45)", "45 = 3² × (10/2)", "1.6532", null,
        listOf("2·log 3=0.954" to 0.9542f, "+log 10=1.000" to 1.000f, "−log 2=−0.301" to -0.3010f),
      ),
      LogTargetPreset(
        "5", "ils_lab_log_5", "log₁₀(5)", "5 = 10 / 2", "0.6990", null,
        listOf("log 10=1.000" to 1.000f, "−log 2=−0.301" to -0.3010f),
      ),
      LogTargetPreset(
        "0.072", "ils_lab_log_0072", "log₁₀(0.072)", "72 × 10⁻³ = 2³·3²·10⁻³", "−1.1428", "2̄.8572",
        listOf("3·log 2=0.903" to 0.9030f, "2·log 3=0.954" to 0.9542f, "−3 (10⁻³)" to -3.0f),
      ),
    )
  }
  var selectedId by remember { mutableStateOf("45") }
  var testX by remember { mutableFloatStateOf(3f) }

  val preset = presets.first { it.id == selectedId }
  val xVal = testX.roundToInt()
  val arg1 = xVal - 1
  val arg2 = xVal + 1
  val domainValid = arg1 > 0 && arg2 > 0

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
  val subStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Target" to preset.label,
      "Prime Split" to preset.factorDesc,
      "Decimal Value" to (preset.barNotation?.let { "$it (${preset.valueStr})" } ?: preset.valueStr),
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    presets.forEach { p ->
      FilterChip(
        selected = selectedId == p.id,
        onClick = { selectedId = p.id },
        label = { Text(p.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(p.tag),
      )
    }
  }

  LabeledLabSlider(
    label = "Domain Guard Candidate x for log₂(x−1) + log₂(x+1)",
    valueText = if (domainValid) "x = $xVal (VALID: args $arg1, $arg2 > 0)" else "x = $xVal (REJECTED: arg ≤ 0!)",
    value = testX,
    onValueChange = { testX = it.roundToInt().toFloat() },
    valueRange = -4f..5f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("ils_lab_logs_canvas"),
  ) {
    val w = size.width
    val h = size.height

    drawText(
      textMeasurer.measure("Prime Decomposition (${preset.factorDesc})", boldStyle.copy(color = primaryColor)),
      topLeft = Offset(w * 0.04f, h * 0.05f),
    )
    preset.components.forEachIndexed { idx, (compLabel, mag) ->
      val y = h * (0.18f + idx * 0.13f)
      val barColor = if (mag >= 0f) secondaryColor else errorColor
      val barW = (kotlin.math.abs(mag) / 3.0f).coerceIn(0.08f, 1.0f) * (w * 0.42f)
      drawRect(barColor.copy(alpha = 0.22f), Offset(w * 0.46f, y), Size(barW, h * 0.09f))
      drawRect(barColor, Offset(w * 0.46f, y), Size(barW, h * 0.09f), style = Stroke(1.6f))
      drawText(textMeasurer.measure(compLabel, subStyle.copy(color = labelColor)), topLeft = Offset(w * 0.04f, y))
    }

    // Bottom Domain Guard Alert Box
    val guardY = h * 0.63f
    val guardColor = if (domainValid) successColor else errorColor
    drawRect(guardColor.copy(alpha = 0.12f), Offset(w * 0.04f, guardY), Size(w * 0.92f, h * 0.30f))
    drawRect(guardColor, Offset(w * 0.04f, guardY), Size(w * 0.92f, h * 0.30f), style = Stroke(2f))
    val guardHeader =
      if (domainValid) "DOMAIN CHECK PASSED (x = $xVal): log₂($arg1) + log₂($arg2) defined!"
      else "EXTRANEOUS ROOT ALERT (x = $xVal): log₂($arg1) or log₂($arg2) is UNDEFINED (≤ 0)!"
    drawText(
      textMeasurer.measure(guardHeader, boldStyle.copy(color = guardColor)),
      topLeft = Offset(w * 0.07f, guardY + 10f),
    )
    drawText(
      textMeasurer.measure("Note: Only x = 3 solves log₂(x−1) + log₂(x+1) = 3; x = −3 must be rejected.", subStyle.copy(color = mutedColor)),
      topLeft = Offset(w * 0.07f, guardY + 34f),
    )
  }

  ScientificText(
    text = "Table-free secret: replace every 5 with 10/2 so log₁₀(5) = 1 − 0.3010 = 0.6990; always test candidate x in uncombined logs.",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ConjugateSurdsFinanceMode() {
  var isSurdView by remember { mutableStateOf(true) }
  var surdRadicand by remember { mutableIntStateOf(3) }
  var denomMinus by remember { mutableStateOf(true) }
  var vatInclusiveNaira by remember { mutableFloatStateOf(430f) } // in thousands (₦430k)
  var depYears by remember { mutableFloatStateOf(2f) }

  val aInt = 2
  val denomDiff = aInt * aInt - surdRadicand // 4 - 2 = 2, 4 - 3 = 1, 4 - 5 = -1
  val conjSign = if (denomMinus) "+" else "−"
  val origSign = if (denomMinus) "−" else "+"

  val vatK = vatInclusiveNaira.roundToInt()
  val preVatTrue = (vatK / 1.075f)
  val wrongDirectSub = (vatK * 0.925f)
  val yr = depYears.roundToInt()
  val depVal = preVatTrue * 0.80f.pow(yr)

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
  val subStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    if (isSurdView) {
      listOf(
        "Fraction" to "1 / ($aInt $origSign √$surdRadicand)",
        "Conjugate" to "($aInt $conjSign √$surdRadicand)",
        "Rational Denom" to "$denomDiff",
      )
    } else {
      listOf(
        "VAT-Incl Total" to "₦${vatK}k",
        "True Pre-VAT" to String.format(Locale.US, "₦%.1fk", preVatTrue),
        "After $yr yr (20% dep)" to String.format(Locale.US, "₦%.1fk", depVal),
      )
    }
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    FilterChip(
      selected = isSurdView,
      onClick = { isSurdView = true },
      label = { Text("Conjugate Surds") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("ils_lab_sub_surd"),
    )
    FilterChip(
      selected = !isSurdView,
      onClick = { isSurdView = false },
      label = { Text("Reverse VAT & Depreciation") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("ils_lab_sub_finance"),
    )
    if (isSurdView) {
      listOf(2, 3, 5).forEach { r ->
        FilterChip(
          selected = surdRadicand == r,
          onClick = { surdRadicand = r },
          label = { Text("√$r") },
          modifier = Modifier.minimumInteractiveComponentSize().testTag("ils_lab_surd_$r"),
        )
      }
      FilterChip(
        selected = denomMinus,
        onClick = { denomMinus = !denomMinus },
        label = { Text("Denom: ($aInt $origSign √$surdRadicand)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("ils_lab_conj_toggle"),
      )
    }
  }

  if (!isSurdView) {
    LabeledLabSlider(
      label = "POS Receipt Total (7.5% VAT-Inclusive, ₦ Thousands)",
      valueText = "₦${vatK}k",
      value = vatInclusiveNaira,
      onValueChange = { vatInclusiveNaira = it.roundToInt().toFloat() },
      valueRange = 107f..538f,
    )
    LabeledLabSlider(
      label = "Depreciation Horizon (20% p.a. Reducing Balance)",
      valueText = "$yr Years",
      value = depYears,
      onValueChange = { depYears = it.roundToInt().toFloat() },
      valueRange = 1f..5f,
    )
  }

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(195.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("ils_lab_surds_canvas"),
  ) {
    val w = size.width
    val h = size.height

    if (isSurdView) {
      drawText(
        textMeasurer.measure("Difference of Squares Tile Cancellation: ($aInt − √$surdRadicand)($aInt + √$surdRadicand)", boldStyle.copy(color = primaryColor)),
        topLeft = Offset(w * 0.05f, h * 0.06f),
      )
      val tileW = w * 0.41f
      val tileH = h * 0.25f
      val leftX = w * 0.06f
      val rightX = w * 0.52f
      val row1Y = h * 0.23f
      val row2Y = h * 0.54f

      // Top-left: a^2 = 4 (rational)
      drawRect(successColor.copy(alpha = 0.14f), Offset(leftX, row1Y), Size(tileW, tileH))
      drawRect(successColor, Offset(leftX, row1Y), Size(tileW, tileH), style = Stroke(1.8f))
      drawText(textMeasurer.measure("$aInt × $aInt = ${aInt * aInt}", boldStyle.copy(color = successColor)), topLeft = Offset(leftX + 10f, row1Y + 14f))

      // Top-right: +2√r (cancels!)
      drawRect(errorColor.copy(alpha = 0.12f), Offset(rightX, row1Y), Size(tileW, tileH))
      drawRect(errorColor, Offset(rightX, row1Y), Size(tileW, tileH), style = Stroke(1.6f))
      drawText(textMeasurer.measure("+${aInt}√$surdRadicand  (CANCELS)", subStyle.copy(color = errorColor)), topLeft = Offset(rightX + 8f, row1Y + 14f))

      // Bottom-left: -2√r (cancels!)
      drawRect(errorColor.copy(alpha = 0.12f), Offset(leftX, row2Y), Size(tileW, tileH))
      drawRect(errorColor, Offset(leftX, row2Y), Size(tileW, tileH), style = Stroke(1.6f))
      drawText(textMeasurer.measure("−${aInt}√$surdRadicand  (CANCELS)", subStyle.copy(color = errorColor)), topLeft = Offset(leftX + 8f, row2Y + 14f))

      // Bottom-right: -r
      drawRect(successColor.copy(alpha = 0.14f), Offset(rightX, row2Y), Size(tileW, tileH))
      drawRect(successColor, Offset(rightX, row2Y), Size(tileW, tileH), style = Stroke(1.8f))
      drawText(textMeasurer.measure("−(√$surdRadicand)² = −$surdRadicand", boldStyle.copy(color = successColor)), topLeft = Offset(rightX + 10f, row2Y + 14f))

      drawText(
        textMeasurer.measure("Rational Denominator Result: ${aInt * aInt} − $surdRadicand = $denomDiff", boldStyle.copy(color = primaryColor)),
        topLeft = Offset(w * 0.06f, h * 0.85f),
      )
    } else {
      // Bar comparison: True pre-VAT vs Wrong 7.5% direct deduction + Depreciation Decay Curve
      drawText(
        textMeasurer.measure("Reverse VAT Audit vs 20% Reducing-Balance Curve", boldStyle.copy(color = primaryColor)),
        topLeft = Offset(w * 0.04f, h * 0.06f),
      )
      val barX = w * 0.04f
      val maxBarW = w * 0.42f
      val trueBarW = (preVatTrue / 540f).coerceIn(0.1f, 1f) * maxBarW
      val wrongBarW = (wrongDirectSub / 540f).coerceIn(0.1f, 1f) * maxBarW

      drawText(textMeasurer.measure("True ÷1.075: ₦${String.format(Locale.US, "%.1f", preVatTrue)}k", subStyle.copy(color = successColor)), topLeft = Offset(barX, h * 0.22f))
      drawRect(successColor.copy(alpha = 0.25f), Offset(barX, h * 0.31f), Size(trueBarW, h * 0.12f))
      drawRect(successColor, Offset(barX, h * 0.31f), Size(trueBarW, h * 0.12f), style = Stroke(1.6f))

      drawText(textMeasurer.measure("Wrong ×0.925: ₦${String.format(Locale.US, "%.1f", wrongDirectSub)}k", subStyle.copy(color = errorColor)), topLeft = Offset(barX, h * 0.50f))
      drawRect(errorColor.copy(alpha = 0.25f), Offset(barX, h * 0.59f), Size(wrongBarW, h * 0.12f))
      drawRect(errorColor, Offset(barX, h * 0.59f), Size(wrongBarW, h * 0.12f), style = Stroke(1.6f))

      // Right pane: Reducing balance curve over 0..5 yrs
      val gxL = w * 0.56f
      val gxR = w * 0.94f
      val gyTop = h * 0.24f
      val gyBot = h * 0.82f
      drawLine(mutedColor, Offset(gxL, gyTop), Offset(gxL, gyBot), 1.6f)
      drawLine(mutedColor, Offset(gxL, gyBot), Offset(gxR, gyBot), 1.6f)

      val depPath = Path()
      val linPath = Path()
      for (i in 0..5) {
        val px = gxL + (i / 5f) * (gxR - gxL)
        val depFrac = 0.80f.pow(i)
        val linFrac = (1f - 0.20f * i).coerceAtLeast(0f)
        val pyDep = gyBot - depFrac * (gyBot - gyTop)
        val pyLin = gyBot - linFrac * (gyBot - gyTop)
        if (i == 0) {
          depPath.moveTo(px, pyDep)
          linPath.moveTo(px, pyLin)
        } else {
          depPath.lineTo(px, pyDep)
          linPath.lineTo(px, pyLin)
        }
      }
      drawPath(linPath, errorColor.copy(alpha = 0.7f), style = Stroke(2f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(6f, 5f), 0f)))
      drawPath(depPath, tertiaryColor, style = Stroke(3f))
      val selPx = gxL + (yr / 5f) * (gxR - gxL)
      val selPy = gyBot - (0.80f.pow(yr)) * (gyBot - gyTop)
      drawCircle(successColor, 5.5f, Offset(selPx, selPy))
      drawText(textMeasurer.measure("0.8^$yr = ${String.format(Locale.US, "%.2f", 0.80f.pow(yr))}P", subStyle.copy(color = tertiaryColor, fontWeight = FontWeight.Bold)), topLeft = Offset(gxL + 4f, gyTop - 2f))
    }
  }

  ScientificText(
    text =
      if (isSurdView) "Conjugate ($aInt $conjSign √$surdRadicand) eliminates the middle radical cross-terms completely, leaving denominator $denomDiff."
      else "True pre-VAT divides by 1.075 (₦${String.format(Locale.US, "%.1f", preVatTrue)}k), NOT subtracting 7.5%; reducing balance keeps 0.8^$yr of asset value.",
    style = MaterialTheme.typography.bodySmall,
  )
}

private fun DrawScope.drawBaseArrow(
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
  val headLen = 7f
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
