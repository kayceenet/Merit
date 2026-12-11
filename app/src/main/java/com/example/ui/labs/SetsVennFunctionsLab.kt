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
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathOperation
import androidx.compose.ui.graphics.StrokeCap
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
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

private enum class SvfLabMode(val tag: String, val label: String) {
  TWO_SET_DEMORGAN("svf_lab_mode_2set", "2-Set & De Morgan"),
  THREE_SET_PEELER("svf_lab_mode_3set", "3-Set Peeler"),
  FUNCTIONS_MAPPING("svf_lab_mode_func", "Mapping & Inverse"),
}

private enum class TwoSetHighlight(val tag: String, val label: String) {
  ONLY_A("svf_lab_reg_only_a", "A ONLY (A − B)"),
  BOTH("svf_lab_reg_both", "Both (A ∩ B)"),
  DEMORGAN("svf_lab_reg_demorgan", "(A ∪ B)′ = A′ ∩ B′"),
}

private enum class MappingKind(val tag: String, val label: String) {
  ONE_TO_ONE("svf_lab_map_1to1", "1-to-1 Bijection"),
  MANY_TO_ONE("svf_lab_map_many1", "Many-to-1 (x² − 1)"),
  ONE_TO_MANY("svf_lab_map_1tomany", "1-to-Many (Not Function)"),
}

/**
 * Interactive 3-mode Canvas laboratory for Mathematics Topic 03:
 * 1. Two-Set Venn & De Morgan Region Highlighter with Inclusion-Exclusion and 'Neither' toggle
 * 2. Three-Set Inside-Out Peeler showing all 7 distinct sub-regions + Exactly-Two petal audit
 * 3. Mapping Arrow Diagram (1-to-1, Many-to-1, 1-to-Many violation) + Composite & Inverse Pipeline
 */
@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun SetsVennFunctionsLab() {
  var mode by remember { mutableStateOf(SvfLabMode.TWO_SET_DEMORGAN) }

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      SvfLabMode.entries.forEach { entry ->
        FilterChip(
          selected = mode == entry,
          onClick = { mode = entry },
          label = { Text(entry.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(entry.tag),
        )
      }
    }

    when (mode) {
      SvfLabMode.TWO_SET_DEMORGAN -> TwoSetDeMorganMode()
      SvfLabMode.THREE_SET_PEELER -> ThreeSetPeelerMode()
      SvfLabMode.FUNCTIONS_MAPPING -> FunctionsMappingMode()
    }
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun TwoSetDeMorganMode() {
  var nA by remember { mutableIntStateOf(30) }
  var nB by remember { mutableIntStateOf(24) }
  var rawOverlap by remember { mutableIntStateOf(10) }
  var hasNeither by remember { mutableStateOf(true) }
  var highlight by remember { mutableStateOf(TwoSetHighlight.ONLY_A) }

  val maxOverlap = minOf(nA, nB)
  val overlap = rawOverlap.coerceIn(0, maxOverlap)
  val aOnly = nA - overlap
  val bOnly = nB - overlap
  val union = aOnly + overlap + bOnly
  val neither = if (hasNeither) 6 else 0
  val nU = union + neither

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val onSurface = MaterialTheme.colorScheme.onSurface
  val success = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "n(U) / Union" to "$nU / $union",
        "A only / B only" to "$aOnly / $bOnly",
        "Neither (A∪B)′" to "$neither",
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      TwoSetHighlight.entries.forEach { reg ->
        FilterChip(
          selected = highlight == reg,
          onClick = { highlight = reg },
          label = { Text(reg.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(reg.tag),
        )
      }
      FilterChip(
        selected = hasNeither,
        onClick = { hasNeither = !hasNeither },
        label = { Text(if (hasNeither) "Neither = 6" else "Neither = 0") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("svf_lab_toggle_neither"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(175.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("svf_lab_2set_canvas")
    ) {
      val pad = 16f
      val boxW = size.width - pad * 2f
      val boxH = size.height - pad * 2f
      val r = size.height * 0.33f
      val centerA = Offset(size.width * 0.39f, size.height * 0.54f)
      val centerB = Offset(size.width * 0.61f, size.height * 0.54f)

      val circleA = Path().apply { addOval(androidx.compose.ui.geometry.Rect(centerA.x - r, centerA.y - r, centerA.x + r, centerA.y + r)) }
      val circleB = Path().apply { addOval(androidx.compose.ui.geometry.Rect(centerB.x - r, centerB.y - r, centerB.x + r, centerB.y + r)) }
      val rectU = Path().apply { addRoundRect(androidx.compose.ui.geometry.RoundRect(pad, pad, pad + boxW, pad + boxH, CornerRadius(12f, 12f))) }

      when (highlight) {
        TwoSetHighlight.ONLY_A -> {
          val onlyAPath = Path.combine(PathOperation.Difference, circleA, circleB)
          drawPath(onlyAPath, color = primary.copy(alpha = 0.34f))
        }
        TwoSetHighlight.BOTH -> {
          val bothPath = Path.combine(PathOperation.Intersect, circleA, circleB)
          drawPath(bothPath, color = success.copy(alpha = 0.38f))
        }
        TwoSetHighlight.DEMORGAN -> {
          val unionPath = Path.combine(PathOperation.Union, circleA, circleB)
          val outsidePath = Path.combine(PathOperation.Difference, rectU, unionPath)
          drawPath(outsidePath, color = tertiary.copy(alpha = 0.32f))
        }
      }

      drawRoundRect(
        color = outline,
        topLeft = Offset(pad, pad),
        size = Size(boxW, boxH),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(width = 2.5f),
      )
      drawCircle(primary, radius = r, center = centerA, style = Stroke(3.2f))
      drawCircle(secondary, radius = r, center = centerB, style = Stroke(3.2f))

      val uText = textMeasurer.measure("U = $nU", TextStyle(color = onSurface, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(uText, topLeft = Offset(pad + 10f, pad + 8f))

      val aLabel = textMeasurer.measure("A ($nA)", TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(aLabel, topLeft = Offset(centerA.x - r * 0.45f, centerA.y - r - 18f))

      val bLabel = textMeasurer.measure("B ($nB)", TextStyle(color = secondary, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(bLabel, topLeft = Offset(centerB.x - 8f, centerB.y - r - 18f))

      val leftCount = textMeasurer.measure("$aOnly", TextStyle(color = onSurface, fontSize = 14.sp, fontWeight = FontWeight.Bold))
      drawText(leftCount, topLeft = Offset(centerA.x - r * 0.48f, centerA.y - leftCount.size.height / 2f))

      val midX = (centerA.x + centerB.x) / 2f
      val midCount = textMeasurer.measure("$overlap", TextStyle(color = success, fontSize = 14.sp, fontWeight = FontWeight.Bold))
      drawText(midCount, topLeft = Offset(midX - midCount.size.width / 2f, centerA.y - midCount.size.height / 2f))

      val rightCount = textMeasurer.measure("$bOnly", TextStyle(color = onSurface, fontSize = 14.sp, fontWeight = FontWeight.Bold))
      drawText(rightCount, topLeft = Offset(centerB.x + r * 0.30f, centerB.y - rightCount.size.height / 2f))

      val outCount = textMeasurer.measure("Outside: $neither", TextStyle(color = tertiary, fontSize = 11.sp, fontWeight = FontWeight.SemiBold))
      drawText(outCount, topLeft = Offset(pad + boxW - outCount.size.width - 10f, pad + boxH - outCount.size.height - 8f))
    }

    LabeledLabSlider(
      label = "Set A Size n(A)",
      valueText = "$nA elements",
      value = nA.toFloat(),
      onValueChange = { nA = it.roundToInt() },
      valueRange = 8f..40f,
    )
    LabeledLabSlider(
      label = "Set B Size n(B)",
      valueText = "$nB elements",
      value = nB.toFloat(),
      onValueChange = { nB = it.roundToInt() },
      valueRange = 8f..40f,
    )
    LabeledLabSlider(
      label = "Intersection Overlap n(A ∩ B)",
      valueText = "$overlap (Union = $union)",
      value = overlap.toFloat(),
      onValueChange = { rawOverlap = it.roundToInt() },
      valueRange = 0f..maxOverlap.toFloat().coerceAtLeast(1f),
    )

    ScientificText(
      text =
        when (highlight) {
          TwoSetHighlight.ONLY_A ->
            "Region A ONLY = n(A) − n(A∩B) = $nA − $overlap = $aOnly. Minimum possible overlap when n(U) is fixed = max(0, n(A)+n(B)−n(U))."
          TwoSetHighlight.BOTH ->
            "Inclusion-Exclusion: n(A ∪ B) = n(A) + n(B) − n(A ∩ B) = $nA + $nB − $overlap = $union."
          TwoSetHighlight.DEMORGAN ->
            "De Morgan's Law: (A ∪ B)′ = A′ ∩ B′ = n(U) − n(A ∪ B) = $nU − $union = $neither outside both circles."
        },
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ThreeSetPeelerMode() {
  var tripleX by remember { mutableIntStateOf(6) }
  var highlightExactTwo by remember { mutableStateOf(false) }

  // Fixed WAEC survey framework: n(U)=60, M=32, P=28, C=26, M∩P=14, P∩C=12, M∩C=10
  val nU = 60
  val nM = 32
  val nP = 28
  val nC = 26
  val mpPair = 14
  val pcPair = 12
  val mcPair = 10

  val mpOnly = mpPair - tripleX
  val pcOnly = pcPair - tripleX
  val mcOnly = mcPair - tripleX
  val mOnly = nM - (mpOnly + mcOnly + tripleX)
  val pOnly = nP - (mpOnly + pcOnly + tripleX)
  val cOnly = nC - (mcOnly + pcOnly + tripleX)
  val exactTwoSum = mpOnly + pcOnly + mcOnly
  val union = mOnly + pOnly + cOnly + exactTwoSum + tripleX
  val neither = nU - union

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val outline = MaterialTheme.colorScheme.outline
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val onSurface = MaterialTheme.colorScheme.onSurface
  val highlightPetal = MaterialTheme.semanticColors.coralAccent
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Triple x" to "$tripleX",
        "Exactly Two" to "$exactTwoSum",
        "M / P / C only" to "$mOnly / $pOnly / $cOnly",
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      FilterChip(
        selected = tripleX == 2,
        onClick = { tripleX = 2 },
        label = { Text("Triple x = 2") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("svf_lab_3set_x2"),
      )
      FilterChip(
        selected = tripleX == 6,
        onClick = { tripleX = 6 },
        label = { Text("Triple x = 6 (WAEC)") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("svf_lab_3set_x6"),
      )
      FilterChip(
        selected = highlightExactTwo,
        onClick = { highlightExactTwo = !highlightExactTwo },
        label = { Text("Highlight Exactly-Two Petals") },
        modifier = Modifier.minimumInteractiveComponentSize().testTag("svf_lab_3set_exact2"),
      )
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(210.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("svf_lab_3set_canvas")
    ) {
      val pad = 12f
      drawRoundRect(
        color = outline,
        topLeft = Offset(pad, pad),
        size = Size(size.width - pad * 2f, size.height - pad * 2f),
        cornerRadius = CornerRadius(12f, 12f),
        style = Stroke(width = 2.2f),
      )

      val cx = size.width * 0.50f
      val cy = size.height * 0.52f
      val r = size.height * 0.27f
      val cM = Offset(cx - r * 0.56f, cy - r * 0.34f)
      val cP = Offset(cx + r * 0.56f, cy - r * 0.34f)
      val cC = Offset(cx, cy + r * 0.55f)

      if (highlightExactTwo) {
        val pM = Path().apply { addOval(androidx.compose.ui.geometry.Rect(cM.x - r, cM.y - r, cM.x + r, cM.y + r)) }
        val pP = Path().apply { addOval(androidx.compose.ui.geometry.Rect(cP.x - r, cP.y - r, cP.x + r, cP.y + r)) }
        val pC = Path().apply { addOval(androidx.compose.ui.geometry.Rect(cC.x - r, cC.y - r, cC.x + r, cC.y + r)) }
        val triple = Path.combine(PathOperation.Intersect, Path.combine(PathOperation.Intersect, pM, pP), pC)
        val mpPetal = Path.combine(PathOperation.Difference, Path.combine(PathOperation.Intersect, pM, pP), triple)
        val pcPetal = Path.combine(PathOperation.Difference, Path.combine(PathOperation.Intersect, pP, pC), triple)
        val mcPetal = Path.combine(PathOperation.Difference, Path.combine(PathOperation.Intersect, pM, pC), triple)
        drawPath(mpPetal, color = highlightPetal.copy(alpha = 0.42f))
        drawPath(pcPetal, color = highlightPetal.copy(alpha = 0.42f))
        drawPath(mcPetal, color = highlightPetal.copy(alpha = 0.42f))
      } else {
        drawCircle(primary.copy(alpha = 0.14f), radius = r, center = cM)
        drawCircle(secondary.copy(alpha = 0.14f), radius = r, center = cP)
        drawCircle(tertiary.copy(alpha = 0.14f), radius = r, center = cC)
      }

      drawCircle(primary, radius = r, center = cM, style = Stroke(3f))
      drawCircle(secondary, radius = r, center = cP, style = Stroke(3f))
      drawCircle(tertiary, radius = r, center = cC, style = Stroke(3f))

      fun drawBadge(text: String, pos: Offset, color: Color = onSurface, bold: Boolean = true) {
        val res =
          textMeasurer.measure(
            text,
            TextStyle(color = color, fontSize = 11.sp, fontWeight = if (bold) FontWeight.Bold else FontWeight.Medium),
          )
        drawText(res, topLeft = Offset(pos.x - res.size.width / 2f, pos.y - res.size.height / 2f))
      }

      drawBadge("U = $nU", Offset(pad + 34f, pad + 14f))
      drawBadge("M ($nM)", Offset(cM.x - r * 0.78f, cM.y - r * 0.85f), color = primary)
      drawBadge("P ($nP)", Offset(cP.x + r * 0.78f, cP.y - r * 0.85f), color = secondary)
      drawBadge("C ($nC)", Offset(cC.x + r * 0.92f, cC.y + r * 0.72f), color = tertiary)

      // Outer solo regions
      drawBadge("$mOnly", Offset(cM.x - r * 0.36f, cM.y - r * 0.16f))
      drawBadge("$pOnly", Offset(cP.x + r * 0.36f, cP.y - r * 0.16f))
      drawBadge("$cOnly", Offset(cC.x, cC.y + r * 0.40f))

      // Three strictly two-subject petals
      val petalColor = if (highlightExactTwo) highlightPetal else onSurface
      drawBadge("$mpOnly", Offset(cx, cM.y - r * 0.18f), color = petalColor)
      drawBadge("$mcOnly", Offset(cx - r * 0.40f, cy + r * 0.16f), color = petalColor)
      drawBadge("$pcOnly", Offset(cx + r * 0.40f, cy + r * 0.16f), color = petalColor)

      // Triple center
      drawBadge("x=$tripleX", Offset(cx, cy - r * 0.04f), color = primary)
      drawBadge("Neither: $neither", Offset(size.width - pad - 48f, size.height - pad - 14f), color = tertiary)
    }

    ScientificText(
      text =
        "Inside-Out Peeling: Pairwise overlaps given as (14, 12, 10) include the center x = $tripleX. Subtracting x gives strict two-subject petals ($mpOnly + $pcOnly + $mcOnly = $exactTwoSum) and Union = $union (Neither = $neither).",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
  }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun FunctionsMappingMode() {
  var kind by remember { mutableStateOf(MappingKind.ONE_TO_ONE) }
  var xVal by remember { mutableFloatStateOf(2f) }

  val xInt = xVal.roundToInt()
  val gOut = xInt + 1           // g(x) = x + 1
  val fOfG = 2 * gOut - 3       // f(u) = 2u - 3 => f(g(x)) = 2x - 1
  val invCheck = ((fOfG + 3) / 2) - 1

  val primary = MaterialTheme.colorScheme.primary
  val secondary = MaterialTheme.colorScheme.secondary
  val surfaceVariant = MaterialTheme.colorScheme.surfaceVariant
  val outline = MaterialTheme.colorScheme.outline
  val onSurface = MaterialTheme.colorScheme.onSurface
  val success = MaterialTheme.semanticColors.success
  val danger = MaterialTheme.colorScheme.error
  val textMeasurer = rememberTextMeasurer()

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Status" to if (kind == MappingKind.ONE_TO_MANY) "INVALID Relation" else "VALID Function",
        "Invertible?" to if (kind == MappingKind.ONE_TO_ONE) "Yes (Bijective)" else "No (Not 1-to-1)",
        (if (kind == MappingKind.ONE_TO_ONE) "f(g($xInt)) -> (f∘g)⁻¹" else "Rule") to
          if (kind == MappingKind.ONE_TO_ONE) "$fOfG -> $invCheck" else kind.label,
      )
    )

    FlowRow(
      horizontalArrangement = Arrangement.spacedBy(8.dp),
      verticalArrangement = Arrangement.spacedBy(4.dp),
    ) {
      MappingKind.entries.forEach { k ->
        FilterChip(
          selected = kind == k,
          onClick = { kind = k },
          label = { Text(k.label) },
          modifier = Modifier.minimumInteractiveComponentSize().testTag(k.tag),
        )
      }
    }

    Canvas(
      modifier =
        Modifier.fillMaxWidth()
          .height(185.dp)
          .clip(RoundedCornerShape(12.dp))
          .background(surfaceVariant.copy(alpha = 0.25f))
          .border(1.dp, outline.copy(alpha = 0.35f), RoundedCornerShape(12.dp))
          .testTag("svf_lab_func_canvas")
    ) {
      val domCx = size.width * 0.22f
      val codCx = size.width * 0.78f
      val ovalW = size.width * 0.22f
      val ovalH = size.height * 0.72f
      val topY = (size.height - ovalH) / 2f + 8f

      drawOval(
        color = primary.copy(alpha = 0.12f),
        topLeft = Offset(domCx - ovalW / 2f, topY),
        size = Size(ovalW, ovalH),
      )
      drawOval(
        color = primary,
        topLeft = Offset(domCx - ovalW / 2f, topY),
        size = Size(ovalW, ovalH),
        style = Stroke(2.5f),
      )

      val rightColor = if (kind == MappingKind.ONE_TO_MANY) danger else secondary
      drawOval(
        color = rightColor.copy(alpha = 0.12f),
        topLeft = Offset(codCx - ovalW / 2f, topY),
        size = Size(ovalW, ovalH),
      )
      drawOval(
        color = rightColor,
        topLeft = Offset(codCx - ovalW / 2f, topY),
        size = Size(ovalW, ovalH),
        style = Stroke(2.5f),
      )

      val domHeader = textMeasurer.measure("Domain X", TextStyle(color = primary, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(domHeader, topLeft = Offset(domCx - domHeader.size.width / 2f, 4f))
      val codHeader = textMeasurer.measure("Codomain Y", TextStyle(color = rightColor, fontSize = 11.sp, fontWeight = FontWeight.Bold))
      drawText(codHeader, topLeft = Offset(codCx - codHeader.size.width / 2f, 4f))

      val domainLabels: List<String>
      val codomainLabels: List<String>
      val arrows: List<Pair<Int, Int>>

      when (kind) {
        MappingKind.ONE_TO_ONE -> {
          domainLabels = listOf("-1", "0", "1", "2")
          codomainLabels = listOf("-3", "-1", "1", "3")
          arrows = listOf(0 to 0, 1 to 1, 2 to 2, 3 to 3)
        }
        MappingKind.MANY_TO_ONE -> {
          domainLabels = listOf("-2", "-1", "1", "2")
          codomainLabels = listOf("0", "3", "5")
          arrows = listOf(0 to 1, 3 to 1, 1 to 0, 2 to 0)
        }
        MappingKind.ONE_TO_MANY -> {
          domainLabels = listOf("1", "4", "9")
          codomainLabels = listOf("-2", "+2", "-3", "+3")
          arrows = listOf(1 to 0, 1 to 1, 2 to 2, 2 to 3)
        }
      }

      fun itemY(idx: Int, total: Int): Float =
        topY + ovalH * ((idx + 1f) / (total + 1f))

      domainLabels.forEachIndexed { idx, txt ->
        val y = itemY(idx, domainLabels.size)
        val m = textMeasurer.measure(txt, TextStyle(color = onSurface, fontSize = 12.sp, fontWeight = FontWeight.Bold))
        drawText(m, topLeft = Offset(domCx - m.size.width / 2f, y - m.size.height / 2f))
        drawCircle(primary, radius = 4.5f, center = Offset(domCx + ovalW * 0.34f, y))
      }

      codomainLabels.forEachIndexed { idx, txt ->
        val y = itemY(idx, codomainLabels.size)
        val m = textMeasurer.measure(txt, TextStyle(color = onSurface, fontSize = 12.sp, fontWeight = FontWeight.Bold))
        drawText(m, topLeft = Offset(codCx - m.size.width / 2f, y - m.size.height / 2f))
        drawCircle(rightColor, radius = 4.5f, center = Offset(codCx - ovalW * 0.34f, y))
      }

      val startX = domCx + ovalW * 0.36f
      val endX = codCx - ovalW * 0.36f
      arrows.forEach { (fromIdx, toIdx) ->
        val y1 = itemY(fromIdx, domainLabels.size)
        val y2 = itemY(toIdx, codomainLabels.size)
        val arrowColor = if (kind == MappingKind.ONE_TO_MANY) danger else success
        drawLine(arrowColor, start = Offset(startX, y1), end = Offset(endX, y2), strokeWidth = 3f, cap = StrokeCap.Round)
        val angle = kotlin.math.atan2((y2 - y1).toDouble(), (endX - startX).toDouble())
        val head = 10f
        drawLine(
          arrowColor,
          start = Offset(endX, y2),
          end = Offset(endX - (head * cos(angle - 0.45)).toFloat(), y2 - (head * sin(angle - 0.45)).toFloat()),
          strokeWidth = 3f,
          cap = StrokeCap.Round,
        )
        drawLine(
          arrowColor,
          start = Offset(endX, y2),
          end = Offset(endX - (head * cos(angle + 0.45)).toFloat(), y2 - (head * sin(angle + 0.45)).toFloat()),
          strokeWidth = 3f,
          cap = StrokeCap.Round,
        )
      }
    }

    if (kind == MappingKind.ONE_TO_ONE) {
      LabeledLabSlider(
        label = "Composite Input x -> g(x)=x+1 -> f(u)=2u−3",
        valueText = "x = $xInt -> u = $gOut -> f(g($xInt)) = $fOfG",
        value = xVal,
        onValueChange = { xVal = it.roundToInt().toFloat() },
        valueRange = -2f..4f,
      )
    }

    ScientificText(
      text =
        when (kind) {
          MappingKind.ONE_TO_ONE ->
            "Composite pipeline: (f∘g)($xInt) = 2($xInt+1)−3 = $fOfG. Inverse reversal (f∘g)⁻¹($fOfG) = g⁻¹(f⁻¹($fOfG)) = g⁻¹($gOut) = $invCheck = x!"
          MappingKind.MANY_TO_ONE ->
            "Many-to-One (e.g., f(x) = x² − 1): Valid function because each input produces ONE unique output, though NOT invertible on ℝ without restricting x ≥ 0."
          MappingKind.ONE_TO_MANY ->
            "ALERT — One-to-Many (e.g., ±√x): Input x = 4 splits into two conflicting outputs (−2 and +2), failing the definition of a function!"
        },
      style = MaterialTheme.typography.bodySmall,
      color =
        if (kind == MappingKind.ONE_TO_MANY) {
          MaterialTheme.colorScheme.error
        } else {
          MaterialTheme.colorScheme.onSurfaceVariant
        },
    )
  }
}
