package com.example.ui.labs

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.PracticalLabType
import com.example.ui.components.ScientificText
import com.example.ui.theme.semanticColors
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt
import kotlin.math.tan

@Composable
internal fun MathLabDispatcher(lessonId: String, labType: PracticalLabType) {
  when (labType) {
    PracticalLabType.NUMBER_BASE_INDICES_LAB -> {
      if (lessonId == "math_01_bases_modular") NumberBaseModularLab() else IndicesLogSimulatorLab()
    }
    PracticalLabType.SETS_VENN_LAB -> VennDiagramLab()
    PracticalLabType.ALGEBRA_VARIATION_LAB -> VariationInequalityLab()
    PracticalLabType.QUADRATIC_TANGENT -> QuadraticRootsVertexLab()
    PracticalLabType.SEQUENCE_MATRIX_LAB -> {
      if (lessonId == "math_06_sequences_binary") ApGpProgressionLab() else MatrixDeterminantLab()
    }
    PracticalLabType.POLYGON_CIRCLE_THEOREM_LAB -> {
      if (lessonId == "math_08_polygons_parallels") PolygonAngleLab() else CircleTheoremWorkbenchLab()
    }
    PracticalLabType.MENSURATION_3D_LAB -> MensurationSolidsLab()
    PracticalLabType.TRIG_BEARING_LAB -> TrigBearingCompassLab()
    PracticalLabType.COORDINATE_CALCULUS_LAB -> {
      if (lessonId == "math_12_coordinate_geometry") CoordinateLineLab() else CalculusTangentAreaLab()
    }
    PracticalLabType.PROBABILITY_STATISTICS_LAB -> {
      if (lessonId == "math_14_perm_comb_prob") PermCombProbLab() else StatisticsDispersionLab()
    }
    else -> VennDiagramLab()
  }
}

@Composable
private fun NumberBaseModularLab() {
  NumberBasesModularLab()
}

@Composable
private fun IndicesLogSimulatorLab() {
  IndicesLogsSurdsLab()
}

@Composable
private fun VennDiagramLab() {
  SetsVennFunctionsLab()
}

@Composable
private fun QuadraticRootsVertexLab() {
  QuadraticsPolynomialsLab()
}

@Composable
private fun ApGpProgressionLab() {
  SequencesBinaryLab()
}

@Composable
private fun MatrixDeterminantLab() {
  MatricesDeterminantsLab()
}

@Composable
private fun PolygonAngleLab() {
  PolygonsParallelsLab()
}

@Composable
private fun CircleTheoremWorkbenchLab() {
  CircleTheoremsLociLab()
}

@Composable
private fun MensurationSolidsLab() {
  Mensuration3DLab()
}

@Composable
private fun TrigBearingCompassLab() {
  TrigBearingsLab()
}

@Composable
private fun CoordinateLineLab() {
  CoordinateGeomLab()
}

@Composable
private fun CalculusTangentAreaLab() {
  CalculusStudioLab()
}

@Composable
private fun PermCombProbLab() {
  var n by remember { mutableIntStateOf(6) }
  var r by remember { mutableIntStateOf(2) }
  val safeR = r.coerceAtMost(n)
  fun fact(k: Int): Long = if (k <= 1) 1L else (2..k).fold(1L) { acc, v -> acc * v }
  val nPr = fact(n) / fact(n - safeR)
  val nCr = nPr / fact(safeR)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "nPr (Order Matters)" to "$nPr",
        "nCr (Committee)" to "$nCr",
        "1-Draw Odds" to "1 / $nCr",
      )
    )
    LabeledLabSlider(
      label = "Total Available Items n",
      valueText = "n = $n",
      value = n.toFloat(),
      onValueChange = { n = it.roundToInt() },
      valueRange = 3f..9f,
    )
    LabeledLabSlider(
      label = "Number of Items Selected r",
      valueText = "r = $safeR",
      value = safeR.toFloat(),
      onValueChange = { r = it.roundToInt() },
      valueRange = 1f..n.toFloat(),
    )
  }
}

@Composable
private fun StatisticsDispersionLab() {
  var shift by remember { mutableIntStateOf(0) }
  var scale by remember { mutableIntStateOf(1) }
  val base = listOf(2, 4, 6, 8, 10)
  val data = base.map { it * scale + shift }
  val mean = data.average()
  val variance = data.map { (it - mean) * (it - mean) }.average()
  val sd = sqrt(variance)

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        "Mean x̄" to String.format("%.1f", mean),
        "Variance σ²" to String.format("%.1f", variance),
        "Std Dev σ" to String.format("%.2f", sd),
      )
    )
    Text("Data Set: ${data.joinToString(", ")}", style = MaterialTheme.typography.labelLarge)
    LabeledLabSlider(
      label = "Additive Shift (+k to every score — SD unchanged)",
      valueText = "+$shift",
      value = shift.toFloat(),
      onValueChange = { shift = it.roundToInt() },
      valueRange = 0f..10f,
    )
    LabeledLabSlider(
      label = "Scale Multiplier (×m to every score — scales SD)",
      valueText = "×$scale",
      value = scale.toFloat(),
      onValueChange = { scale = it.roundToInt() },
      valueRange = 1f..3f,
    )
  }
}
