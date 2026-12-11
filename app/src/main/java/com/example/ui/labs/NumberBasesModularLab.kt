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

private enum class NumberBaseLabMode(val tag: String, val label: String) {
  CONVERTER("nb_lab_mode_convert", "Base 2–16 Converter"),
  COLUMN_ARITHMETIC("nb_lab_mode_ops", "Column Ops & Borrow"),
  MODULAR_CLOCK("nb_lab_mode_mod", "Modulo n Clock"),
}

private enum class BaseArithmeticOp(val tag: String, val label: String, val symbol: String) {
  ADD("nb_lab_op_add", "Addition (+)", "+"),
  SUB("nb_lab_op_sub", "Subtraction (−)", "−"),
  MUL("nb_lab_op_mul", "Multiply (×)", "×"),
}

/**
 * Interactive 3-mode Canvas lab for Mathematics Topic 01 (Number Bases & Modular Arithmetic):
 * 1. Base 2–16 Positional Converter with Bottom-Up Remainder Stack & Weighted Digit Breakdown
 * 2. Direct Base-b Column Arithmetic (+, −, ×) highlighting base-b carries & +b borrows
 * 3. Interactive Modulo-n Clock Wheel supporting positive/negative shifts, loops, & residues
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun NumberBasesModularLab() {
  var mode by remember { mutableStateOf(NumberBaseLabMode.CONVERTER) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      NumberBaseLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      NumberBaseLabMode.CONVERTER -> BaseConverterMode()
      NumberBaseLabMode.COLUMN_ARITHMETIC -> BaseColumnOpsMode()
      NumberBaseLabMode.MODULAR_CLOCK -> ModularClockWheelMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BaseConverterMode() {
  var value10 by remember { mutableIntStateOf(45) }
  var targetBase by remember { mutableIntStateOf(2) }
  var addHalfFrac by remember { mutableStateOf(false) }

  val intInBase = value10.toString(targetBase).uppercase(Locale.US)
  val fracStr =
    if (!addHalfFrac) ""
    else when (targetBase) {
      2 -> ".1"
      4 -> ".2"
      8 -> ".4"
      16 -> ".8"
      else -> ".222..."
    }

  val divSteps = remember(value10, targetBase) {
    val rows = mutableListOf<Triple<Int, Int, Int>>() // dividend, quotient, remainder
    var cur = value10
    while (cur > 0 && rows.size < 8) {
      val q = cur / targetBase
      val r = cur % targetBase
      rows.add(Triple(cur, q, r))
      cur = q
    }
    rows
  }

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val subStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Base 10" to if (addHalfFrac) "$value10.5₁₀" else "$value10₁₀",
      "Base $targetBase" to "${intInBase}$fracStr($targetBase)",
      "Hex Equiv" to "${value10.toString(16).uppercase(Locale.US)}₁₆",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    listOf(2, 4, 5, 8, 16).forEach { b ->
      FilterChip(
        selected = targetBase == b,
        onClick = { targetBase = b },
        label = { Text("Base $b") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("nb_lab_base_$b"),
      )
    }
    FilterChip(
      selected = addHalfFrac,
      onClick = { addHalfFrac = !addHalfFrac },
      label = { Text(if (addHalfFrac) "+0.50 Frac ON" else "+0.50 Frac OFF") },
      modifier = Modifier.minimumInteractiveComponentSize().testTag("nb_lab_toggle_frac"),
    )
  }

  LabeledLabSlider(
    label = "Decimal Value N (Base 10)",
    valueText = "$value10",
    value = value10.toFloat(),
    onValueChange = { value10 = it.roundToInt() },
    valueRange = 5f..150f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nb_lab_convert_canvas"),
  ) {
    val w = size.width
    val h = size.height

    // Left column: Repeated division remainders stack (Bottom-Up arrow!)
    drawText(
      textMeasurer.measure("÷ $targetBase Steps (Read ↑)", boldStyle.copy(color = primaryColor)),
      topLeft = Offset(w * 0.04f, h * 0.05f),
    )
    divSteps.forEachIndexed { idx, (dividend, quotient, rem) ->
      val y = h * (0.17f + idx * 0.105f)
      val remHex = rem.toString(targetBase).uppercase(Locale.US)
      val stepTxt = "$dividend ÷ $targetBase = $quotient  rem $remHex"
      drawText(textMeasurer.measure(stepTxt, subStyle.copy(color = labelColor)), topLeft = Offset(w * 0.04f, y))
    }
    // Bottom-Up upward arrow indicator beside remainders
    drawBaseArrow(Offset(w * 0.45f, h * 0.85f), Offset(w * 0.45f, h * 0.17f), secondaryColor, 2.5f)
    drawText(
      textMeasurer.measure("↑", boldStyle.copy(color = secondaryColor)),
      topLeft = Offset(w * 0.465f, h * 0.45f),
    )

    // Right panel: Place-value column expansion blocks
    val rx = w * 0.52f
    drawText(
      textMeasurer.measure("Place Weights ($targetBase^k)", boldStyle.copy(color = tertiaryColor)),
      topLeft = Offset(rx, h * 0.05f),
    )
    val digits = intInBase.toList()
    val shownCount = digits.size.coerceAtMost(5)
    val slotW = (w * 0.44f) / shownCount.coerceAtLeast(1)
    for (i in 0 until shownCount) {
      val power = digits.size - 1 - i
      val digitChar = digits[i]
      val bx = rx + i * slotW
      val by = h * 0.22f
      drawRect(
        color = primaryColor.copy(alpha = 0.14f),
        topLeft = Offset(bx + 2f, by),
        size = Size(slotW - 4f, h * 0.42f),
      )
      drawRect(
        color = primaryColor,
        topLeft = Offset(bx + 2f, by),
        size = Size(slotW - 4f, h * 0.42f),
        style = Stroke(1.8f),
      )
      drawText(
        textMeasurer.measure("$digitChar", boldStyle.copy(color = primaryColor, fontSize = 13.sp)),
        topLeft = Offset(bx + slotW * 0.35f, by + h * 0.08f),
      )
      drawText(
        textMeasurer.measure("${targetBase}^$power", subStyle.copy(color = mutedColor)),
        topLeft = Offset(bx + 4f, by + h * 0.27f),
      )
    }

    val fracBanner =
      if (addHalfFrac) "0.5₁₀ × $targetBase → $fracStr ($targetBase)"
      else "All digits satisfy 0 ≤ d < $targetBase"
    drawText(
      textMeasurer.measure(fracBanner, boldStyle.copy(color = secondaryColor)),
      topLeft = Offset(rx, h * 0.74f),
    )
  }

  ScientificText(
    text = "Whole division remainders read BOTTOM-UP (↑); adding 0.5 multiplies top-down (×$targetBase) to give $fracStr.",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun BaseColumnOpsMode() {
  var base by remember { mutableIntStateOf(5) }
  var op by remember { mutableStateOf(BaseArithmeticOp.SUB) }
  var a10 by remember { mutableIntStateOf(32) }
  var b10 by remember { mutableIntStateOf(19) }

  val effectiveB = if (op == BaseArithmeticOp.SUB && b10 > a10) a10 - 1 else b10
  val result10 =
    when (op) {
      BaseArithmeticOp.ADD -> a10 + effectiveB
      BaseArithmeticOp.SUB -> (a10 - effectiveB).coerceAtLeast(0)
      BaseArithmeticOp.MUL -> a10 * effectiveB
    }
  val aStr = a10.toString(base).uppercase(Locale.US)
  val bStr = effectiveB.toString(base).uppercase(Locale.US)
  val resStr = result10.toString(base).uppercase(Locale.US)

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val successColor = MaterialTheme.semanticColors.success
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val bigStyle = TextStyle(color = labelColor, fontSize = 15.sp, fontWeight = FontWeight.Bold)
  val subStyle = TextStyle(color = mutedColor, fontSize = 10.sp)

  LabMetricBanner(
    listOf(
      "Operand A" to "$aStr($base) [$a10]",
      "Operand B" to "$bStr($base) [$effectiveB]",
      "Result" to "$resStr($base) [$result10]",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    BaseArithmeticOp.entries.forEach { entry ->
      FilterChip(
        selected = op == entry,
        onClick = { op = entry },
        label = { Text(entry.label) },
        modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
      )
    }
    listOf(2, 5, 8).forEach { b ->
      FilterChip(
        selected = base == b,
        onClick = { base = b },
        label = { Text("Base $b") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("nb_lab_op_base_$b"),
      )
    }
  }

  LabeledLabSlider(
    label = "First Number A (Base 10 equivalent)",
    valueText = "$aStr($base) = $a10₁₀",
    value = a10.toFloat(),
    onValueChange = { a10 = it.roundToInt() },
    valueRange = 12f..60f,
  )

  LabeledLabSlider(
    label = "Second Number B (Base 10 equivalent)",
    valueText = "$bStr($base) = $effectiveB₁₀",
    value = b10.toFloat(),
    onValueChange = { b10 = it.roundToInt() },
    valueRange = 4f..35f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(175.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nb_lab_ops_canvas"),
  ) {
    val w = size.width
    val h = size.height

    val colX = w * 0.16f
    drawText(textMeasurer.measure("Base-$base Column Alignment", subStyle.copy(color = primaryColor, fontWeight = FontWeight.Bold)), topLeft = Offset(colX, h * 0.07f))
    drawText(textMeasurer.measure("    ${aStr.padStart(5, ' ')}  ($base)", bigStyle), topLeft = Offset(colX, h * 0.24f))
    drawText(textMeasurer.measure("${op.symbol}   ${bStr.padStart(5, ' ')}  ($base)", bigStyle.copy(color = secondaryColor)), topLeft = Offset(colX, h * 0.42f))
    drawLine(labelColor, Offset(colX, h * 0.62f), Offset(w * 0.54f, h * 0.62f), 2.4f)
    drawText(textMeasurer.measure("=   ${resStr.padStart(5, ' ')}  ($base)", bigStyle.copy(color = successColor)), topLeft = Offset(colX, h * 0.67f))

    // Rule box on right
    val ruleText =
      when (op) {
        BaseArithmeticOp.ADD -> "Carry Rule:\nWhen sum ≥ $base,\nwrite (sum mod $base)\n& carry ⌊sum/$base⌋"
        BaseArithmeticOp.SUB -> "Borrow Rule:\nBorrowing 1 left\nadds +$base (NOT 10!)\nto right column."
        BaseArithmeticOp.MUL -> "Multiply Rule:\nSplit each product\nas q×$base + r;\nwrite r, carry q."
      }
    drawText(
      textMeasurer.measure(ruleText, subStyle.copy(color = tertiaryColor, fontWeight = FontWeight.SemiBold)),
      topLeft = Offset(w * 0.60f, h * 0.24f),
    )
  }

  ScientificText(
    text = "Cross-check: $a10 ${op.symbol} $effectiveB = $result10₁₀ = $resStr($base).",
    style = MaterialTheme.typography.bodySmall,
  )
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ModularClockWheelMode() {
  var modN by remember { mutableIntStateOf(7) }
  var startVal by remember { mutableFloatStateOf(3f) }
  var shiftVal by remember { mutableFloatStateOf(-17f) }

  val startInt = startVal.roundToInt()
  val shiftInt = shiftVal.roundToInt()
  val rawSum = startInt + shiftInt
  val residue = ((rawSum % modN) + modN) % modN

  val textMeasurer = rememberTextMeasurer()
  val primaryColor = MaterialTheme.colorScheme.primary
  val secondaryColor = MaterialTheme.colorScheme.secondary
  val tertiaryColor = MaterialTheme.colorScheme.tertiary
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val onPrimary = MaterialTheme.colorScheme.onPrimary
  val surfaceBg = MaterialTheme.colorScheme.background
  val outlineColor = MaterialTheme.colorScheme.outlineVariant
  val labelColor = MaterialTheme.colorScheme.onSurface
  val mutedColor = MaterialTheme.colorScheme.onSurfaceVariant
  val boldStyle = TextStyle(color = labelColor, fontSize = 10.sp, fontWeight = FontWeight.Bold)
  val subStyle = TextStyle(color = mutedColor, fontSize = 9.sp)

  LabMetricBanner(
    listOf(
      "Modulus n" to "mod $modN",
      "Raw Sum" to "$startInt + ($shiftInt) = $rawSum",
      "Residue r" to "$residue (mod $modN)",
    )
  )

  FlowRow(
    horizontalArrangement = Arrangement.spacedBy(8.dp),
    verticalArrangement = Arrangement.spacedBy(4.dp),
  ) {
    listOf(4, 5, 6, 7, 12).forEach { n ->
      FilterChip(
        selected = modN == n,
        onClick = { modN = n },
        label = { Text("mod $n") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("nb_lab_mod_$n"),
      )
    }
  }

  LabeledLabSlider(
    label = "Start Clock Position",
    valueText = "$startInt",
    value = startVal,
    onValueChange = { startVal = it.roundToInt().toFloat() },
    valueRange = 0f..11f,
  )

  LabeledLabSlider(
    label = "Clock Step Shift (Negative Moves Counter-Clockwise)",
    valueText = if (shiftInt >= 0) "+$shiftInt" else "$shiftInt",
    value = shiftVal,
    onValueChange = { shiftVal = it.roundToInt().toFloat() },
    valueRange = -24f..24f,
  )

  Canvas(
    modifier =
      Modifier
        .fillMaxWidth()
        .height(210.dp)
        .clip(RoundedCornerShape(12.dp))
        .background(surfaceBg)
        .border(1.dp, outlineColor, RoundedCornerShape(12.dp))
        .testTag("nb_lab_mod_canvas"),
  ) {
    val w = size.width
    val h = size.height
    val cx = w * 0.28f
    val cy = h * 0.52f
    val r = h * 0.36f

    drawCircle(primaryColor.copy(alpha = 0.08f), r, Offset(cx, cy))
    drawCircle(primaryColor, r, Offset(cx, cy), style = Stroke(2.4f))

    val startRes = ((startInt % modN) + modN) % modN
    for (k in 0 until modN) {
      val ang = (-PI / 2.0) + k * (2.0 * PI / modN)
      val pt = Offset(cx + (r * 0.78f * cos(ang)).toFloat(), cy + (r * 0.78f * sin(ang)).toFloat())
      val fillCol =
        when {
          k == residue -> successColor
          k == startRes -> secondaryColor
          else -> primaryColor.copy(alpha = 0.75f)
        }
      drawCircle(fillCol, if (k == residue || k == startRes) 12f else 9.5f, pt)
      val kTxt = textMeasurer.measure("$k", boldStyle.copy(color = onPrimary))
      drawText(kTxt, topLeft = Offset(pt.x - kTxt.size.width / 2f, pt.y - kTxt.size.height / 2f))
    }

    // Center clock hand pointing to landing residue
    val resAng = (-PI / 2.0) + residue * (2.0 * PI / modN)
    drawBaseArrow(
      Offset(cx, cy),
      Offset(cx + (r * 0.52f * cos(resAng)).toFloat(), cy + (r * 0.52f * sin(resAng)).toFloat()),
      successColor,
      3.0f,
    )

    // Right column: congruence explanation & 0..(n-1) residue domain bar
    val rx = w * 0.56f
    val wrapNote =
      if (rawSum < 0) "Negative Sum Wrap:\nAdd multiples of $modN\nuntil 0 ≤ r < $modN!"
      else "Clock Division:\n$rawSum = ${(rawSum - residue) / modN}×$modN + $residue"

    drawText(
      textMeasurer.measure("$rawSum ≡ $residue (mod $modN)", boldStyle.copy(color = successColor, fontSize = 12.sp)),
      topLeft = Offset(rx, h * 0.14f),
    )
    drawText(
      textMeasurer.measure(wrapNote, subStyle.copy(color = labelColor)),
      topLeft = Offset(rx, h * 0.34f),
    )
    drawText(
      textMeasurer.measure("Start pos: $startRes   |   Final: $residue", subStyle.copy(color = if (rawSum < 0) errorColor else tertiaryColor, fontWeight = FontWeight.Bold)),
      topLeft = Offset(rx, h * 0.74f),
    )
  }

  ScientificText(
    text = "Notice: $rawSum − $residue = ${rawSum - residue}, which divides evenly by $modN; standard residues always lie inside 0..${modN - 1}.",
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
