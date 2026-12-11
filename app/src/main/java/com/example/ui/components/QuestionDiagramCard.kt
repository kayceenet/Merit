package com.example.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.curriculum.QuestionDiagramSpec
import com.example.ui.theme.semanticColors
import kotlin.math.cos
import kotlin.math.sin

/**
 * Clean, theme-aware vector schematic card attached to JAMB/WAEC/NECO diagram questions so candidates
 * inspect labeled circuits, ray optics, curves, bearings, Punnett grids, and supply/demand shifts
 * natively offline.
 */
@Composable
fun QuestionDiagramCard(
  spec: QuestionDiagramSpec,
  modifier: Modifier = Modifier,
) {
  val primary = MaterialTheme.colorScheme.primary
  val onPrimary = MaterialTheme.colorScheme.onPrimary
  val secondary = MaterialTheme.colorScheme.secondary
  val onSecondary = MaterialTheme.colorScheme.onSecondary
  val tertiary = MaterialTheme.colorScheme.tertiary
  val ink = MaterialTheme.colorScheme.onSurface
  val muted = MaterialTheme.colorScheme.onSurfaceVariant
  val errorColor = MaterialTheme.colorScheme.error
  val successColor = MaterialTheme.semanticColors.success
  val textMeasurer = rememberTextMeasurer()

  val caption =
    when (spec) {
      QuestionDiagramSpec.OHMIC_SERIES_PARALLEL_CIRCUIT ->
        "Schematic: 12 V DC Source → 4 Ω Series → Parallel Branch (6 Ω || 6 Ω)"
      QuestionDiagramSpec.PROJECTILE_TRAJECTORY ->
        "Schematic: Parabolic Launch (u = 40 m/s, θ = 30°, Range R & Peak H)"
      QuestionDiagramSpec.CONVEX_LENS_RAYS ->
        "Schematic: Converging Convex Lens Ray Diagram (Object beyond 2F)"
      QuestionDiagramSpec.CIRCLE_THEOREM_CHORD ->
        "Schematic: Circle Center O (∠AOB = 108°) & Circumference Angle ∠ACB"
      QuestionDiagramSpec.BEARING_COMPASS_TRIANGLE ->
        "Schematic: Right Displacement Triangle (6 km North, 8 km East)"
      QuestionDiagramSpec.SUPPLY_DEMAND_TAX_SHIFT ->
        "Schematic: Specific Indirect Tax Shifts Supply Left (S₁ → S₂)"
      QuestionDiagramSpec.TITRATION_PH_CURVE ->
        "Schematic: Strong Acid–Strong Base Titration Curve (Eq. at 25.0 cm³)"
      QuestionDiagramSpec.ENZYME_TEMP_CURVE ->
        "Schematic: Enzyme Reaction Rate vs. Temperature (°C)"
      QuestionDiagramSpec.PUNNETT_GENETICS_GRID ->
        "Schematic: Monohybrid Punnett Matrix (Bb × Bb)"
      QuestionDiagramSpec.VERNIER_MICROMETER_SCALE ->
        "Schematic: Micrometer Screw Gauge Sleeve (4.5 mm) + Thimble (22 div)"
      QuestionDiagramSpec.MOMENTS_BEAM_BALANCE ->
        "Schematic: Uniform 100 cm Metre Rule (1.0 N at 20 cm, Pivot at 40 cm, W at 50 cm)"
      QuestionDiagramSpec.PULLEY_INCLINE_MACHINE ->
        "Schematic: 4-Rope Block-and-Tackle Pulley System (L = 600 N, E = 200 N)"
      QuestionDiagramSpec.PENDULUM_SHM_ENERGY ->
        "Schematic: Simple Pendulum Swing (L = 1.0 m, Extremes A & B, Centre O, h = 0.20 m)"
      QuestionDiagramSpec.ARCHIMEDES_SPRING_BALANCE ->
        "Schematic: Spring Balance Readings — Air (12 N), Water (8 N), Unknown Oil (9 N)"
      QuestionDiagramSpec.CHARLES_LAW_GRAPH ->
        "Graph: Charles' Law Volume vs Temperature (θ = −273°C intercept, 300 cm³ at 27°C)"
      QuestionDiagramSpec.HEATING_CURVE_LATENT ->
        "Graph: Heating Curve for 0.50 kg Ice (AB: −20→0°C, BC: 21→189 kJ, CD: 189→399 kJ)"
      QuestionDiagramSpec.STANDING_WAVE_PIPE ->
        "Schematic: Closed Organ Pipe (L = 0.75 m, First Overtone / 3rd Harmonic, v = 330 m/s)"
      QuestionDiagramSpec.GLASS_PRISM_DEVIATION ->
        "Schematic: Equilateral Glass Prism (A = 60°, Symmetric Minimum Deviation D_m = 30°)"
      QuestionDiagramSpec.CAPACITOR_MIXED_NETWORK ->
        "Schematic: 12 V DC Source → (6 μF || 6 μF Parallel Branch) in Series with 4 μF Capacitor"
      QuestionDiagramSpec.CIRCUIT_INTERNAL_RESISTANCE ->
        "Schematic: Cell (E = 15 V, r = 1.0 Ω) → 2.0 Ω Series → Parallel Branch (6.0 Ω || 3.0 Ω)"
      QuestionDiagramSpec.RLC_SERIES_AC_CIRCUIT ->
        "Schematic: 200 V rms (50 Hz) AC Source → Series R = 30 Ω, X_L = 50 Ω, X_C = 10 Ω"
      QuestionDiagramSpec.PHOTOELECTRIC_THRESHOLD_GRAPH ->
        "Graph: Photoelectron KE_max (eV) vs Frequency f (×10¹⁴ Hz) — f₀ = 5.0 × 10¹⁴ Hz, Slope = h"
      QuestionDiagramSpec.HALF_LIFE_DECAY_CURVE ->
        "Graph: Radioactive Sample Activity A (counts/min) vs Time t (hours), Background = 0 cpm"
      QuestionDiagramSpec.MODULAR_CLOCK_CAYLEY_WHEEL ->
        "Diagram: Modulo-5 Cycle Wheel (0–4) & Partial Multiplication (⊗₅) Table"
      QuestionDiagramSpec.EXPONENTIAL_LOG_INVERSE_GRAPH ->
        "Graph: Inverse Pair y = 2^x and y = log₂(x) Reflected Across Mirror Line y = x"
      QuestionDiagramSpec.THREE_SET_VENN_DIAGRAM ->
        "Diagram: Three-Set Venn Survey — n(U)=60, M(32), P(28), C(26), Neither=4"
      QuestionDiagramSpec.LINEAR_PROGRAMMING_FEASIBLE ->
        "Graph: Feasible Region for x + y ≤ 8, x + 2y ≤ 12, x ≥ 0, y ≥ 0 (Vertices O, A, B, C)"
      QuestionDiagramSpec.PARABOLA_INTERSECTION_LINE ->
        "Graph: Curve y = x² − 2x − 3, Vertex V(1, −4), Roots (−1, 0), (3, 0) & Line y = 2x − 3"
      QuestionDiagramSpec.GP_CONVERGENCE_AND_CAYLEY ->
        "Schematic: Converging GP (a = 12, r = 1/3 → S∞ = 18) & Custom Binary Operation (*) Cayley Table"
      QuestionDiagramSpec.MATRIX_AREA_TRANSFORMATION ->
        "Schematic: Linear Matrix M = [[2, 1], [0, 3]] Mapping Unit Square [0,1]² → Parallelogram (Area Scale = |det(M)| = 6)"
      QuestionDiagramSpec.SIMILAR_TRIANGLE_PARALLEL_BASE ->
        "Schematic: Triangle ABC with Parallel Cut DE ∥ BC (AD = 4 cm, DB = 2 cm, DE = 6 cm, Area(ΔADE) = 16 cm²)"
      QuestionDiagramSpec.ALTERNATE_SEGMENT_AND_SECANT ->
        "Schematic: Inscribed ΔPQR With Straight Tangent T–P–Y at P (∠QPY = 68°, ∠PQR = 54°)"
      QuestionDiagramSpec.FRUSTUM_BUCKET_SLANT ->
        "Schematic: Open Truncated Conical Frustum (Top R = 9 cm, Base r = 3 cm, Height H = 8 cm)"
      QuestionDiagramSpec.BEARINGS_TWO_LEG_TRIANGLE ->
        "Schematic: Two-Leg Navigation (O→P: 12 km at 040°, then P→Q: 16 km at 130° with Parallel North Lines)"
      QuestionDiagramSpec.COORDINATE_CIRCLE_TANGENT_LINE ->
        "Schematic: Circle Centre C(2, −1), Radius r = 5 & Perpendicular Tangent Touching P(5, 3)"
      QuestionDiagramSpec.CALCULUS_AREA_TANGENT_CURVE ->
        "Graph: Shaded Region Bounded by Curve y = 4x − x² and Straight Line y = x on [0, 3]"
    }

  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(12.dp))
        .background(MaterialTheme.colorScheme.background)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp))
        .padding(10.dp)
        .testTag("question_diagram_${spec.name.lowercase()}"),
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    Text(
      text = caption,
      style = MaterialTheme.typography.labelSmall,
      color = primary,
      fontWeight = FontWeight.Bold,
    )
    Canvas(modifier = Modifier.fillMaxWidth().height(136.dp)) {
      val w = size.width
      val h = size.height
      val labelStyle = TextStyle(color = ink, fontSize = 11.sp, fontWeight = FontWeight.Bold)
      val subStyle = TextStyle(color = muted, fontSize = 10.sp, fontWeight = FontWeight.Medium)
      val dashed = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)

      fun label(txt: String, x: Float, y: Float, style: TextStyle = labelStyle) {
        drawText(textMeasurer = textMeasurer, text = txt, topLeft = Offset(x, y), style = style)
      }

      when (spec) {
        QuestionDiagramSpec.OHMIC_SERIES_PARALLEL_CIRCUIT -> {
          val topY = h * 0.25f
          val botY = h * 0.80f
          val leftX = w * 0.12f
          val rightX = w * 0.88f
          val midTopY = h * 0.42f
          val midBotY = h * 0.64f
          // Outer rails & Battery
          drawLine(ink, Offset(leftX, topY), Offset(leftX, h * 0.47f), strokeWidth = 4f)
          drawLine(ink, Offset(leftX, h * 0.56f), Offset(leftX, botY), strokeWidth = 4f)
          drawLine(primary, Offset(leftX - 16f, h * 0.47f), Offset(leftX + 16f, h * 0.47f), strokeWidth = 5f)
          drawLine(ink, Offset(leftX - 9f, h * 0.56f), Offset(leftX + 9f, h * 0.56f), strokeWidth = 6f)
          label("12V", leftX - 36f, h * 0.44f)
          // Top wire to 4 ohm series resistor
          drawLine(ink, Offset(leftX, topY), Offset(w * 0.28f, topY), strokeWidth = 4f)
          drawRect(primary.copy(alpha = 0.2f), Offset(w * 0.28f, topY - 11f), Size(w * 0.16f, 22f))
          drawRect(primary, Offset(w * 0.28f, topY - 11f), Size(w * 0.16f, 22f), style = Stroke(3f))
          label("4 Ω", w * 0.33f, topY - 28f)
          drawLine(ink, Offset(w * 0.44f, topY), Offset(w * 0.55f, topY), strokeWidth = 4f)
          // Parallel split
          drawLine(ink, Offset(w * 0.55f, midTopY), Offset(w * 0.55f, midBotY), strokeWidth = 4f)
          drawLine(ink, Offset(w * 0.55f, topY), Offset(w * 0.55f, midBotY), strokeWidth = 3f)
          drawLine(ink, Offset(w * 0.55f, midTopY), Offset(w * 0.62f, midTopY), strokeWidth = 3f)
          drawRect(secondary, Offset(w * 0.62f, midTopY - 10f), Size(w * 0.16f, 20f), style = Stroke(3f))
          label("6 Ω", w * 0.67f, midTopY - 26f)
          drawLine(ink, Offset(w * 0.78f, midTopY), Offset(rightX, midTopY), strokeWidth = 3f)
          drawLine(ink, Offset(w * 0.55f, midBotY), Offset(w * 0.62f, midBotY), strokeWidth = 3f)
          drawRect(secondary, Offset(w * 0.62f, midBotY - 10f), Size(w * 0.16f, 20f), style = Stroke(3f))
          label("6 Ω", w * 0.67f, midBotY + 12f)
          drawLine(ink, Offset(w * 0.78f, midBotY), Offset(rightX, midBotY), strokeWidth = 3f)
          drawLine(ink, Offset(rightX, midTopY), Offset(rightX, botY), strokeWidth = 4f)
          drawLine(ink, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 4f)
        }

        QuestionDiagramSpec.PROJECTILE_TRAJECTORY -> {
          val groundY = h * 0.82f
          val startX = w * 0.10f
          val endX = w * 0.88f
          drawLine(muted, Offset(startX, groundY), Offset(endX, groundY), strokeWidth = 3f)
          val arc =
            Path().apply {
              moveTo(startX, groundY)
              quadraticTo((startX + endX) / 2f, h * 0.04f, endX - 24f, groundY)
            }
          drawPath(arc, color = primary, style = Stroke(width = 5f, cap = StrokeCap.Round))
          // Velocity vector
          drawLine(errorColor, Offset(startX, groundY), Offset(startX + w * 0.17f, h * 0.34f), strokeWidth = 4f)
          label("u = 40 m/s", startX + 8f, h * 0.25f)
          label("θ = 30°", startX + 38f, groundY - 22f, subStyle)
          label("Range R = ?", (startX + endX) / 2f - 30f, groundY + 4f)
        }

        QuestionDiagramSpec.CONVEX_LENS_RAYS -> {
          val axisY = h * 0.55f
          val lensX = w * 0.55f
          val objX = w * 0.18f
          drawLine(muted, Offset(w * 0.05f, axisY), Offset(w * 0.95f, axisY), strokeWidth = 2f)
          drawOval(primary, Offset(lensX - 10f, h * 0.12f), Size(20f, h * 0.80f), style = Stroke(4f))
          // Object > 2F
          drawLine(ink, Offset(objX, axisY), Offset(objX, h * 0.26f), strokeWidth = 5f)
          label("Object (>2F)", objX - 22f, axisY + 6f, subStyle)
          label("F", w * 0.38f, axisY + 6f, subStyle)
          label("F'", w * 0.72f, axisY + 6f, subStyle)
          // Principal ray 1: parallel then through F'
          val focusX = w * 0.72f
          val imgX = w * 0.80f
          val imgTopY = h * 0.71f
          drawLine(secondary, Offset(objX, h * 0.26f), Offset(lensX, h * 0.26f), strokeWidth = 3f)
          drawLine(secondary, Offset(lensX, h * 0.26f), Offset(imgX, imgTopY), strokeWidth = 3f)
          // Ray 2: straight through optical center
          drawLine(errorColor, Offset(objX, h * 0.26f), Offset(imgX, imgTopY), strokeWidth = 2.5f)
          drawLine(successColor, Offset(imgX, axisY), Offset(imgX, imgTopY), strokeWidth = 5f)
          label("Image", imgX - 14f, axisY - 20f, subStyle)
          label("2F'", w * 0.88f, axisY + 6f, subStyle)
          drawCircle(muted, radius = 4f, center = Offset(focusX, axisY))
        }

        QuestionDiagramSpec.CIRCLE_THEOREM_CHORD -> {
          val cx = w * 0.50f
          val cy = h * 0.52f
          val r = h * 0.42f
          drawCircle(ink, radius = r, center = Offset(cx, cy), style = Stroke(3.5f))
          val pO = Offset(cx, cy)
          val pC = Offset(cx + r * cos(Math.toRadians(-72.0)).toFloat(), cy + r * sin(Math.toRadians(-72.0)).toFloat())
          val pA = Offset(cx + r * cos(Math.toRadians(145.0)).toFloat(), cy + r * sin(Math.toRadians(145.0)).toFloat())
          val pB = Offset(cx + r * cos(Math.toRadians(37.0)).toFloat(), cy + r * sin(Math.toRadians(37.0)).toFloat())
          drawLine(primary, pO, pA, strokeWidth = 3.5f)
          drawLine(primary, pO, pB, strokeWidth = 3.5f)
          drawLine(secondary, pC, pA, strokeWidth = 3f)
          drawLine(secondary, pC, pB, strokeWidth = 3f)
          drawCircle(ink, 4f, pO)
          label("O (108°)", cx - 22f, cy + 4f)
          label("C (?)", pC.x + 6f, pC.y - 12f)
          label("A", pA.x - 16f, pA.y)
          label("B", pB.x + 8f, pB.y)
        }

        QuestionDiagramSpec.BEARING_COMPASS_TRIANGLE -> {
          val ax = w * 0.30f
          val ay = h * 0.82f
          val bx = w * 0.30f
          val by = h * 0.22f
          val cx = w * 0.72f
          val cy = h * 0.22f
          drawLine(muted, Offset(ax, h * 0.08f), Offset(ax, h * 0.88f), strokeWidth = 2f, pathEffect = dashed)
          drawLine(ink, Offset(ax, ay), Offset(bx, by), strokeWidth = 4f)
          drawLine(ink, Offset(bx, by), Offset(cx, cy), strokeWidth = 4f)
          drawLine(primary, Offset(ax, ay), Offset(cx, cy), strokeWidth = 4f)
          label("6 km N", ax - 54f, h * 0.48f)
          label("8 km E", w * 0.47f, by - 18f)
          label("θ", ax + 10f, ay - 28f)
        }

        QuestionDiagramSpec.SUPPLY_DEMAND_TAX_SHIFT -> {
          val leftX = w * 0.16f
          val rightX = w * 0.86f
          val topY = h * 0.12f
          val botY = h * 0.84f
          drawLine(ink, Offset(leftX, topY), Offset(leftX, botY), strokeWidth = 3f)
          drawLine(ink, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 3f)
          // Demand D
          drawLine(primary, Offset(w * 0.24f, h * 0.20f), Offset(w * 0.80f, h * 0.76f), strokeWidth = 4f)
          label("D", w * 0.81f, h * 0.70f)
          // S1
          drawLine(secondary, Offset(w * 0.30f, h * 0.76f), Offset(w * 0.82f, h * 0.24f), strokeWidth = 4f)
          label("S₁", w * 0.82f, h * 0.18f)
          // Shifted S2 (up/left)
          drawLine(errorColor, Offset(w * 0.22f, h * 0.62f), Offset(w * 0.66f, h * 0.16f), strokeWidth = 4f)
          label("S₂ (Tax)", w * 0.60f, h * 0.08f)
        }

        QuestionDiagramSpec.TITRATION_PH_CURVE -> {
          val leftX = w * 0.14f
          val botY = h * 0.84f
          drawLine(ink, Offset(leftX, h * 0.10f), Offset(leftX, botY), strokeWidth = 3f)
          drawLine(ink, Offset(leftX, botY), Offset(w * 0.90f, botY), strokeWidth = 3f)
          val eqX = w * 0.52f
          drawLine(muted, Offset(eqX, h * 0.14f), Offset(eqX, botY), strokeWidth = 2f, pathEffect = dashed)
          val curve =
            Path().apply {
              moveTo(leftX + 6f, h * 0.76f)
              lineTo(eqX - 18f, h * 0.72f)
              lineTo(eqX, h * 0.48f)
              lineTo(eqX + 18f, h * 0.20f)
              lineTo(w * 0.86f, h * 0.16f)
            }
          drawPath(curve, primary, style = Stroke(width = 4.5f, cap = StrokeCap.Round))
          label("pH 7", leftX - 4f, h * 0.42f, subStyle)
          label("25.0 cm³", eqX - 24f, botY + 2f, subStyle)
        }

        QuestionDiagramSpec.ENZYME_TEMP_CURVE -> {
          val leftX = w * 0.14f
          val botY = h * 0.84f
          drawLine(ink, Offset(leftX, h * 0.12f), Offset(leftX, botY), strokeWidth = 3f)
          drawLine(ink, Offset(leftX, botY), Offset(w * 0.88f, botY), strokeWidth = 3f)
          val curve =
            Path().apply {
              moveTo(leftX, botY)
              quadraticTo(w * 0.42f, h * 0.48f, w * 0.54f, h * 0.18f)
              quadraticTo(w * 0.68f, h * 0.22f, w * 0.78f, botY)
            }
          drawPath(curve, secondary, style = Stroke(width = 4.5f, cap = StrokeCap.Round))
          label("38°C Opt", w * 0.45f, h * 0.04f, subStyle)
          label("Denatured (>45°C)", w * 0.62f, h * 0.56f, subStyle)
        }

        QuestionDiagramSpec.PUNNETT_GENETICS_GRID -> {
          val gx = w * 0.34f
          val gy = h * 0.22f
          val cellW = w * 0.16f
          val cellH = h * 0.34f
          drawRect(ink, Offset(gx, gy), Size(cellW * 2, cellH * 2), style = Stroke(3f))
          drawLine(ink, Offset(gx + cellW, gy), Offset(gx + cellW, gy + cellH * 2), strokeWidth = 2.5f)
          drawLine(ink, Offset(gx, gy + cellH), Offset(gx + cellW * 2, gy + cellH), strokeWidth = 2.5f)
          label("B", gx + cellW * 0.42f, gy - 20f)
          label("b", gx + cellW * 1.42f, gy - 20f)
          label("B", gx - 20f, gy + cellH * 0.30f)
          label("b", gx - 20f, gy + cellH * 1.30f)
          label("BB", gx + cellW * 0.32f, gy + cellH * 0.30f)
          label("Bb", gx + cellW * 1.32f, gy + cellH * 0.30f)
          label("Bb", gx + cellW * 0.32f, gy + cellH * 1.30f)
          label("bb", gx + cellW * 1.32f, gy + cellH * 1.30f)
        }

        QuestionDiagramSpec.VERNIER_MICROMETER_SCALE -> {
          val yMid = h * 0.50f
          // Sleeve
          drawRect(primary.copy(alpha = 0.12f), Offset(w * 0.12f, yMid - 22f), Size(w * 0.46f, 44f))
          drawRect(ink, Offset(w * 0.12f, yMid - 22f), Size(w * 0.46f, 44f), style = Stroke(3f))
          drawLine(ink, Offset(w * 0.12f, yMid), Offset(w * 0.58f, yMid), strokeWidth = 3f)
          for (i in 0..4) {
            val tickX = w * 0.18f + i * (w * 0.08f)
            drawLine(ink, Offset(tickX, yMid - 14f), Offset(tickX, yMid), strokeWidth = 2.5f)
            drawLine(ink, Offset(tickX + w * 0.04f, yMid), Offset(tickX + w * 0.04f, yMid + 12f), strokeWidth = 2f)
          }
          // Rotating Thimble
          drawRect(secondary.copy(alpha = 0.14f), Offset(w * 0.58f, yMid - 34f), Size(w * 0.24f, 68f))
          drawRect(secondary, Offset(w * 0.58f, yMid - 34f), Size(w * 0.24f, 68f), style = Stroke(3f))
          label("4.5 mm sleeve", w * 0.18f, yMid + 28f, subStyle)
          label("22 div", w * 0.62f, yMid - 8f)
        }

        QuestionDiagramSpec.MOMENTS_BEAM_BALANCE -> {
          val beamY = h * 0.42f
          val leftX = w * 0.08f
          val beamW = w * 0.84f
          fun cmToX(cm: Float): Float = leftX + (cm / 100f) * beamW

          // Uniform metre rule bar
          drawRect(primary.copy(alpha = 0.14f), Offset(leftX, beamY - 7f), Size(beamW, 14f))
          drawRect(ink, Offset(leftX, beamY - 7f), Size(beamW, 14f), style = Stroke(2.5f))

          // Knife-edge pivot triangle at 40 cm
          val pivotX = cmToX(40f)
          val pivotPath =
            Path().apply {
              moveTo(pivotX, beamY + 7f)
              lineTo(pivotX - 12f, beamY + 32f)
              lineTo(pivotX + 12f, beamY + 32f)
              close()
            }
          drawPath(pivotPath, secondary.copy(alpha = 0.25f))
          drawPath(pivotPath, secondary, style = Stroke(2.5f))
          drawLine(ink, Offset(pivotX - 18f, beamY + 32f), Offset(pivotX + 18f, beamY + 32f), strokeWidth = 2.5f)

          // Upward reaction arrow R at 40 cm
          drawLine(secondary, Offset(pivotX, beamY - 8f), Offset(pivotX, beamY - 32f), strokeWidth = 2.8f)
          drawLine(secondary, Offset(pivotX, beamY - 32f), Offset(pivotX - 5f, beamY - 24f), strokeWidth = 2.5f)
          drawLine(secondary, Offset(pivotX, beamY - 32f), Offset(pivotX + 5f, beamY - 24f), strokeWidth = 2.5f)
          label("R", pivotX + 5f, beamY - 36f)

          // 1.0 N hanging load at 20 cm
          val loadX = cmToX(20f)
          drawLine(primary, Offset(loadX, beamY + 7f), Offset(loadX, beamY + 42f), strokeWidth = 2.8f)
          drawLine(primary, Offset(loadX, beamY + 42f), Offset(loadX - 5f, beamY + 34f), strokeWidth = 2.5f)
          drawLine(primary, Offset(loadX, beamY + 42f), Offset(loadX + 5f, beamY + 34f), strokeWidth = 2.5f)
          label("1.0 N", loadX - 16f, beamY + 46f)

          // Rule weight W at 50 cm midpoint
          val cgX = cmToX(50f)
          drawLine(tertiary, Offset(cgX, beamY + 7f), Offset(cgX, beamY + 42f), strokeWidth = 2.8f)
          drawLine(tertiary, Offset(cgX, beamY + 42f), Offset(cgX - 5f, beamY + 34f), strokeWidth = 2.5f)
          drawLine(tertiary, Offset(cgX, beamY + 42f), Offset(cgX + 5f, beamY + 34f), strokeWidth = 2.5f)
          label("W", cgX - 5f, beamY + 46f)

          // Ruler scale tick labels
          label("0", leftX - 4f, beamY - 22f, subStyle)
          label("20 cm", loadX - 16f, beamY - 22f, subStyle)
          label("40", pivotX - 8f, beamY + 35f, subStyle)
          label("50 cm", cgX - 6f, beamY - 22f, subStyle)
          label("100", leftX + beamW - 18f, beamY - 22f, subStyle)
        }

        QuestionDiagramSpec.PULLEY_INCLINE_MACHINE -> {
          val cx = w * 0.42f
          val beamY = h * 0.12f
          // Rigid ceiling support
          drawLine(ink, Offset(cx - 56f, beamY), Offset(cx + 56f, beamY), strokeWidth = 3.5f)
          // Upper fixed block frame (2 sheaves)
          val topY = h * 0.28f
          drawLine(ink, Offset(cx, beamY), Offset(cx, topY - 14f), strokeWidth = 2.5f)
          drawCircle(primary.copy(alpha = 0.16f), 15f, Offset(cx - 12f, topY))
          drawCircle(primary, 15f, Offset(cx - 12f, topY), style = Stroke(2.4f))
          drawCircle(primary.copy(alpha = 0.12f), 11f, Offset(cx + 12f, topY))
          drawCircle(primary, 11f, Offset(cx + 12f, topY), style = Stroke(2.2f))

          // Lower movable block frame (2 sheaves)
          val botY = h * 0.62f
          drawCircle(secondary.copy(alpha = 0.16f), 15f, Offset(cx - 12f, botY))
          drawCircle(secondary, 15f, Offset(cx - 12f, botY), style = Stroke(2.4f))
          drawCircle(secondary.copy(alpha = 0.12f), 11f, Offset(cx + 12f, botY))
          drawCircle(secondary, 11f, Offset(cx + 12f, botY), style = Stroke(2.2f))

          // 4 supporting rope strands between upper and lower blocks
          val strands = listOf(cx - 26f, cx - 8f, cx + 8f, cx + 22f)
          strands.forEach { sx ->
            drawLine(ink, Offset(sx, topY), Offset(sx, botY), strokeWidth = 2.1f)
          }

          // Load block hanging from lower pulley
          drawLine(ink, Offset(cx, botY + 14f), Offset(cx, botY + 24f), strokeWidth = 2.5f)
          drawRect(secondary.copy(alpha = 0.22f), Offset(cx - 28f, botY + 24f), Size(56f, 22f))
          drawRect(secondary, Offset(cx - 28f, botY + 24f), Size(56f, 22f), style = Stroke(2.2f))
          label("L = 600 N", cx - 25f, botY + 28f)

          // Effort rope coming off outer top pulley to the right
          val effX = cx + 62f
          drawLine(tertiary, Offset(cx + 22f, topY - 4f), Offset(effX, topY + 10f), strokeWidth = 2.6f)
          drawLine(tertiary, Offset(effX, topY + 10f), Offset(effX, botY + 18f), strokeWidth = 2.8f)
          drawLine(tertiary, Offset(effX, botY + 18f), Offset(effX - 6f, botY + 8f), strokeWidth = 2.5f)
          drawLine(tertiary, Offset(effX, botY + 18f), Offset(effX + 6f, botY + 8f), strokeWidth = 2.5f)
          label("E = 200 N", effX + 6f, h * 0.48f)
          label("4 ropes", cx - 88f, h * 0.42f, subStyle)
          label("(VR = 4)", cx - 88f, h * 0.54f, subStyle)
        }

        QuestionDiagramSpec.PENDULUM_SHM_ENERGY -> {
          val pivotX = w * 0.50f
          val pivotY = h * 0.12f
          val rodLen = h * 0.66f
          val swingRad = 0.56f // ~32° visual clarity

          // Split-cork ceiling support
          drawLine(ink, Offset(pivotX - 48f, pivotY), Offset(pivotX + 48f, pivotY), strokeWidth = 3.5f)
          drawRect(primary.copy(alpha = 0.3f), Offset(pivotX - 10f, pivotY - 4f), Size(20f, 8f))

          val centerBob = Offset(pivotX, pivotY + rodLen)
          val leftBob = Offset(pivotX - rodLen * sin(swingRad), pivotY + rodLen * cos(swingRad))
          val rightBob = Offset(pivotX + rodLen * sin(swingRad), pivotY + rodLen * cos(swingRad))

          // Equilibrium vertical dashed line & arc path
          drawLine(muted, Offset(pivotX, pivotY), centerBob, strokeWidth = 2f, pathEffect = dashed)
          val arcPath =
            Path().apply {
              for (i in -16..16) {
                val a = swingRad * (i / 16f)
                val px = pivotX + rodLen * sin(a)
                val py = pivotY + rodLen * cos(a)
                if (i == -16) moveTo(px, py) else lineTo(px, py)
              }
            }
          drawPath(arcPath, secondary, style = Stroke(2f, pathEffect = dashed))

          // Strings to extremes A and B
          drawLine(ink, Offset(pivotX, pivotY), leftBob, strokeWidth = 2.4f)
          drawLine(ink, Offset(pivotX, pivotY), rightBob, strokeWidth = 2f, pathEffect = dashed)

          // Height difference h horizontal marker
          drawLine(tertiary, Offset(leftBob.x, leftBob.y), Offset(rightBob.x + 26f, leftBob.y), strokeWidth = 1.6f, pathEffect = dashed)
          drawLine(tertiary, Offset(centerBob.x, centerBob.y), Offset(rightBob.x + 26f, centerBob.y), strokeWidth = 1.6f, pathEffect = dashed)
          drawLine(tertiary, Offset(rightBob.x + 18f, leftBob.y), Offset(rightBob.x + 18f, centerBob.y), strokeWidth = 2.6f)
          label("h = 0.20 m", rightBob.x + 24f, (leftBob.y + centerBob.y) * 0.5f - 8f)

          // Bobs at A, O, B
          drawCircle(primary, 10f, leftBob)
          drawCircle(successColor.copy(alpha = 0.32f), 10f, centerBob)
          drawCircle(successColor, 10f, centerBob, style = Stroke(2.4f))
          drawCircle(primary.copy(alpha = 0.30f), 10f, rightBob)
          drawCircle(primary, 10f, rightBob, style = Stroke(2f))

          label("A (v=0)", leftBob.x - 42f, leftBob.y - 18f)
          label("O (v_max)", centerBob.x - 24f, centerBob.y + 12f)
          label("B (v=0)", rightBob.x - 10f, rightBob.y - 22f)
          label("L = 1.0 m", pivotX - 66f, pivotY + rodLen * 0.38f, subStyle)
        }

        QuestionDiagramSpec.ARCHIMEDES_SPRING_BALANCE -> {
          val stations =
            listOf(
              Triple("In Air", "12 N", Color.Transparent),
              Triple("In Water", "8 N", primary.copy(alpha = 0.22f)),
              Triple("In Oil", "9 N", tertiary.copy(alpha = 0.24f)),
            )
          val colW = w / 3f
          val barTop = h * 0.08f
          val scaleH = h * 0.24f
          val beakerTop = h * 0.48f
          val beakerBottom = h * 0.84f
          val beakerW = (colW * 0.62f).coerceAtMost(90f)

          stations.forEachIndexed { idx, (titleText, reading, liquidTint) ->
            val cx = colW * idx + colW * 0.5f

            // Support hook & spring balance casing
            drawLine(ink, Offset(cx - 18f, barTop), Offset(cx + 18f, barTop), strokeWidth = 3f)
            drawRect(muted.copy(alpha = 0.16f), Offset(cx - 14f, barTop + 3f), Size(28f, scaleH))
            drawRect(ink, Offset(cx - 14f, barTop + 3f), Size(28f, scaleH), style = Stroke(1.8f))
            // Pointer notch reflecting reading (12N lowest, 8N highest)
            val frac = when (idx) { 0 -> 0.78f; 1 -> 0.38f; else -> 0.50f }
            val ptrY = barTop + 6f + (scaleH - 12f) * frac
            drawLine(secondary, Offset(cx - 10f, ptrY), Offset(cx + 10f, ptrY), strokeWidth = 3f)
            label(reading, cx + 16f, barTop + scaleH * 0.28f)

            // Hanging thread & solid metal block
            val blockTop = h * 0.60f
            val blockSize = Size(26f, 24f)
            drawLine(ink, Offset(cx, barTop + 3f + scaleH), Offset(cx, blockTop), strokeWidth = 2f)

            if (idx > 0) {
              // Liquid fill inside beaker
              val liqTop = h * 0.54f
              drawRect(
                liquidTint,
                Offset(cx - beakerW * 0.5f, liqTop),
                Size(beakerW, beakerBottom - liqTop),
              )
              drawLine(
                if (idx == 1) primary else tertiary,
                Offset(cx - beakerW * 0.5f, liqTop),
                Offset(cx + beakerW * 0.5f, liqTop),
                strokeWidth = 2f,
              )
              // U-shaped glass beaker walls
              val beakerPath =
                Path().apply {
                  moveTo(cx - beakerW * 0.5f, beakerTop)
                  lineTo(cx - beakerW * 0.5f, beakerBottom)
                  lineTo(cx + beakerW * 0.5f, beakerBottom)
                  lineTo(cx + beakerW * 0.5f, beakerTop)
                }
              drawPath(beakerPath, ink, style = Stroke(2.2f))

              // Upward upthrust indicator arrow on block side
              val arrowX = cx - 20f
              drawLine(successColor, Offset(arrowX, blockTop + 20f), Offset(arrowX, blockTop + 2f), strokeWidth = 2.4f)
              drawLine(successColor, Offset(arrowX, blockTop + 2f), Offset(arrowX - 4f, blockTop + 7f), strokeWidth = 2f)
              drawLine(successColor, Offset(arrowX, blockTop + 2f), Offset(arrowX + 4f, blockTop + 7f), strokeWidth = 2f)
            }

            // Metal block
            drawRect(secondary.copy(alpha = 0.72f), Offset(cx - blockSize.width * 0.5f, blockTop), blockSize)
            drawRect(ink, Offset(cx - blockSize.width * 0.5f, blockTop), blockSize, style = Stroke(1.8f))

            label(titleText, cx - 22f, beakerBottom + 6f, subStyle)
          }
        }

        QuestionDiagramSpec.CHARLES_LAW_GRAPH -> {
          val gL = w * 0.12f
          val gR = w * 0.90f
          val gT = h * 0.14f
          val gB = h * 0.78f
          val gw = gR - gL
          val gh = gB - gT

          // Horizontal axis spans -300°C to +160°C (total 460°C)
          fun xOfC(c: Float): Float = gL + ((c + 300f) / 460f) * gw
          // Vertical axis spans 0 to 460 cm³
          fun yOfV(v: Float): Float = gB - (v / 460f) * gh

          val axis0X = xOfC(0f)
          // X-axis (V = 0) and Y-axis (θ = 0°C)
          drawLine(ink, Offset(gL, gB), Offset(gR, gB), strokeWidth = 2.2f)
          drawLine(ink, Offset(axis0X, gB), Offset(axis0X, gT), strokeWidth = 2.2f)

          val absZeroPt = Offset(xOfC(-273f), yOfV(0f))
          val icePt = Offset(axis0X, yOfV(273f))
          val pt1 = Offset(xOfC(27f), yOfV(300f))
          val pt2 = Offset(xOfC(127f), yOfV(400f))

          // Extrapolated dashed line from -273°C to 0°C
          drawLine(secondary, absZeroPt, icePt, strokeWidth = 2.4f, pathEffect = dashed)
          // Experimental solid line from 0°C through 27°C and 127°C
          drawLine(primary, icePt, pt2, strokeWidth = 3f, cap = StrokeCap.Round)

          // Dropper guide lines for (27°C, 300 cm³) and (127°C, V₂ = ?)
          drawLine(muted, Offset(pt1.x, gB), pt1, strokeWidth = 1.4f, pathEffect = dashed)
          drawLine(muted, Offset(axis0X, pt1.y), pt1, strokeWidth = 1.4f, pathEffect = dashed)
          drawLine(tertiary, Offset(pt2.x, gB), pt2, strokeWidth = 1.4f, pathEffect = dashed)
          drawLine(tertiary, Offset(axis0X, pt2.y), pt2, strokeWidth = 1.4f, pathEffect = dashed)

          drawCircle(secondary, 5.5f, absZeroPt)
          drawCircle(primary, 6f, pt1)
          drawCircle(tertiary, 6f, pt2)

          label("V (cm³)", axis0X - 42f, gT - 4f, subStyle)
          label("θ (°C) →", gR - 44f, gB + 8f, subStyle)
          label("−273°C", absZeroPt.x - 16f, gB + 6f)
          label("(0 K)", absZeroPt.x - 10f, gB + 20f, subStyle)
          label("0", axis0X - 4f, gB + 6f, subStyle)
          label("27", pt1.x - 7f, gB + 6f)
          label("127", pt2.x - 11f, gB + 6f)
          label("300", axis0X - 28f, pt1.y - 7f)
          label("V₂ = ?", axis0X - 38f, pt2.y - 8f)
        }

        QuestionDiagramSpec.HEATING_CURVE_LATENT -> {
          val gL = w * 0.14f
          val gR = w * 0.92f
          val gT = h * 0.12f
          val gB = h * 0.80f
          val gw = gR - gL
          val gh = gB - gT

          // Q spans 0 to 460 kJ; θ spans -30°C to +120°C (150°C total)
          fun xOfQ(q: Float): Float = gL + (q / 460f) * gw
          fun yOfT(t: Float): Float = gB - ((t + 30f) / 150f) * gh

          val zeroCY = yOfT(0f)
          val ptA = Offset(xOfQ(0f), yOfT(-20f))
          val ptB = Offset(xOfQ(21f), zeroCY)
          val ptC = Offset(xOfQ(189f), zeroCY)
          val ptD = Offset(xOfQ(399f), yOfT(100f))
          val ptE = Offset(xOfQ(455f), yOfT(100f))

          // Axes (vertical θ-axis and horizontal bottom Q-axis + faint 0°C baseline)
          drawLine(ink, Offset(gL, gB), Offset(gR, gB), strokeWidth = 2.2f)
          drawLine(ink, Offset(gL, gB), Offset(gL, gT), strokeWidth = 2.2f)
          drawLine(muted.copy(alpha = 0.5f), Offset(gL, zeroCY), Offset(gR, zeroCY), strokeWidth = 1.1f, pathEffect = dashed)

          // Shaded melting plateau band under BC
          drawRect(
            color = secondary.copy(alpha = 0.14f),
            topLeft = Offset(ptB.x, zeroCY),
            size = Size(ptC.x - ptB.x, gB - zeroCY),
          )

          // Dropper lines for B (21), C (189), D (399) and 100°C horizontal guide
          drawLine(muted, Offset(ptB.x, gB), ptB, strokeWidth = 1.2f, pathEffect = dashed)
          drawLine(secondary, Offset(ptC.x, gB), ptC, strokeWidth = 1.4f, pathEffect = dashed)
          drawLine(tertiary, Offset(ptD.x, gB), ptD, strokeWidth = 1.2f, pathEffect = dashed)
          drawLine(muted, Offset(gL, ptD.y), ptD, strokeWidth = 1.2f, pathEffect = dashed)

          // Heating curve segments
          drawLine(primary, ptA, ptB, strokeWidth = 3f, cap = StrokeCap.Round)
          drawLine(secondary, ptB, ptC, strokeWidth = 3.5f, cap = StrokeCap.Round)
          drawLine(primary, ptC, ptD, strokeWidth = 3f, cap = StrokeCap.Round)
          drawLine(errorColor, ptD, ptE, strokeWidth = 3f, pathEffect = dashed)

          listOf(ptA to primary, ptB to secondary, ptC to secondary, ptD to tertiary).forEach { (pt, col) ->
            drawCircle(col, 4.8f, pt)
          }

          label("θ (°C)", 4f, gT - 4f, subStyle)
          label("100", gL - 26f, ptD.y - 7f, subStyle)
          label("0", gL - 14f, zeroCY - 7f, subStyle)
          label("−20", gL - 26f, ptA.y - 5f, subStyle)

          label("A", ptA.x + 4f, ptA.y - 2f, subStyle)
          label("B", ptB.x - 2f, ptB.y - 16f)
          label("C", ptC.x - 4f, ptC.y - 16f)
          label("D", ptD.x - 6f, ptD.y - 16f)
          label("E", ptE.x - 6f, ptE.y - 16f, subStyle)
          label("Melting (L_f)", (ptB.x + ptC.x) * 0.5f - 30f, zeroCY - 16f, subStyle)

          label("21", ptB.x - 7f, gB + 5f, subStyle)
          label("189", ptC.x - 11f, gB + 5f)
          label("399", ptD.x - 11f, gB + 5f, subStyle)
          label("Q (kJ) →", gR - 46f, gB + 16f, subStyle)
        }

        QuestionDiagramSpec.STANDING_WAVE_PIPE -> {
          // Horizontal closed organ pipe: left end CLOSED (Node), right end OPEN (Antinode)
          // First overtone (3rd harmonic): L = 3λ/4 -> N at x=0, A at L/3, N at 2L/3, A at L
          val pipeL = w * 0.14f
          val pipeR = w * 0.84f
          val pipeW = pipeR - pipeL
          val pipeTop = h * 0.24f
          val pipeBot = h * 0.68f
          val midY = (pipeTop + pipeBot) * 0.5f
          val amp = (pipeBot - pipeTop) * 0.40f

          // Light interior fill
          drawRect(primary.copy(alpha = 0.08f), Offset(pipeL, pipeTop), Size(pipeW, pipeBot - pipeTop))

          // Pipe walls (top, bottom, and sealed left wall; right end open)
          drawLine(ink, Offset(pipeL, pipeTop), Offset(pipeR, pipeTop), strokeWidth = 3f)
          drawLine(ink, Offset(pipeL, pipeBot), Offset(pipeR, pipeBot), strokeWidth = 3f)
          drawLine(ink, Offset(pipeL, pipeTop - 3f), Offset(pipeL, pipeBot + 3f), strokeWidth = 5f)

          // Centre equilibrium line
          drawLine(muted.copy(alpha = 0.5f), Offset(pipeL, midY), Offset(pipeR, midY), strokeWidth = 1f, pathEffect = dashed)

          // Standing wave positive & negative envelopes: y = ±amp * sin(3π/2 * u)
          val upperPath = Path()
          val lowerPath = Path()
          val steps = 60
          for (i in 0..steps) {
            val u = i.toFloat() / steps
            val x = pipeL + u * pipeW
            val dy = amp * sin(u * 1.5f * Math.PI.toFloat())
            if (i == 0) {
              upperPath.moveTo(x, midY - dy)
              lowerPath.moveTo(x, midY + dy)
            } else {
              upperPath.lineTo(x, midY - dy)
              lowerPath.lineTo(x, midY + dy)
            }
          }
          drawPath(upperPath, primary, style = Stroke(2.8f, cap = StrokeCap.Round))
          drawPath(lowerPath, secondary, style = Stroke(2.4f, pathEffect = dashed, cap = StrokeCap.Round))

          // Nodes (u = 0, 2/3) & Antinodes (u = 1/3, 1)
          val n1X = pipeL
          val a1X = pipeL + pipeW / 3f
          val n2X = pipeL + (2f * pipeW) / 3f
          val a2X = pipeR

          drawCircle(errorColor, 5f, Offset(n1X, midY))
          drawCircle(errorColor, 5f, Offset(n2X, midY))
          drawCircle(successColor, 4.5f, Offset(a1X, midY - amp))
          drawCircle(successColor, 4.5f, Offset(a2X, midY + amp))

          label("N", n1X - 4f, pipeTop - 16f, labelStyle.copy(color = errorColor))
          label("A", a1X - 4f, pipeTop - 16f, labelStyle.copy(color = successColor))
          label("N", n2X - 4f, pipeTop - 16f, labelStyle.copy(color = errorColor))
          label("A", a2X - 4f, pipeTop - 16f, labelStyle.copy(color = successColor))

          label("Closed", pipeL - 20f, pipeBot + 4f, subStyle)
          label("Open", pipeR - 14f, pipeBot + 4f, subStyle)

          // Dimension bracket for L = 0.75 m = 3λ/4
          val brY = h * 0.84f
          drawLine(tertiary, Offset(pipeL, brY), Offset(pipeR, brY), strokeWidth = 1.8f)
          drawLine(tertiary, Offset(pipeL, brY - 5f), Offset(pipeL, brY + 5f), strokeWidth = 1.8f)
          drawLine(tertiary, Offset(pipeR, brY - 5f), Offset(pipeR, brY + 5f), strokeWidth = 1.8f)
          label("L = 0.75 m  (3λ/4)", pipeL + pipeW * 0.30f, brY + 4f, labelStyle.copy(color = tertiary))
        }

        QuestionDiagramSpec.GLASS_PRISM_DEVIATION -> {
          val cx = w * 0.50f
          val topY = h * 0.14f
          val baseY = h * 0.84f
          val halfBase = w * 0.21f

          val apex = Offset(cx, topY)
          val bl = Offset(cx - halfBase, baseY)
          val br = Offset(cx + halfBase, baseY)

          val prismPath =
            Path().apply {
              moveTo(apex.x, apex.y)
              lineTo(bl.x, bl.y)
              lineTo(br.x, br.y)
              close()
            }
          drawPath(prismPath, primary.copy(alpha = 0.12f))
          drawPath(prismPath, ink, style = Stroke(2.6f))

          // Symmetric internal ray parallel to base at 58% down from apex
          val frac = 0.58f
          val pIn = Offset(cx - halfBase * frac, topY + (baseY - topY) * frac)
          val pOut = Offset(cx + halfBase * frac, pIn.y)

          // Incident ray entering upward toward pIn and emergent ray exiting downward from pOut
          val rayStart = Offset(w * 0.12f, pIn.y + h * 0.24f)
          val rayEnd = Offset(w * 0.88f, pOut.y + h * 0.24f)

          // Dashed extensions meeting directly above centre to display D_m = 30°
          val dxIn = pIn.x - rayStart.x
          val dyIn = pIn.y - rayStart.y
          val extMid = Offset(cx, pIn.y + dyIn * ((cx - pIn.x) / dxIn))
          val extRight = Offset(cx + (cx - pIn.x) * 1.45f, pIn.y + dyIn * (((cx - pIn.x) * 2.45f) / dxIn))

          drawLine(muted.copy(alpha = 0.65f), pIn, extRight, strokeWidth = 1.4f, pathEffect = dashed)
          drawLine(muted.copy(alpha = 0.65f), pOut, extMid, strokeWidth = 1.4f, pathEffect = dashed)

          // Normals at entry and exit faces (short dashed ticks)
          drawLine(muted, Offset(pIn.x - 16f, pIn.y - 10f), Offset(pIn.x + 16f, pIn.y + 10f), 1.2f, pathEffect = dashed)
          drawLine(muted, Offset(pOut.x - 16f, pOut.y + 10f), Offset(pOut.x + 16f, pOut.y - 10f), 1.2f, pathEffect = dashed)

          // Actual light ray path
          drawLine(errorColor, rayStart, pIn, strokeWidth = 3f, cap = StrokeCap.Round)
          drawLine(secondary, pIn, pOut, strokeWidth = 3f, cap = StrokeCap.Round)
          drawLine(errorColor, pOut, rayEnd, strokeWidth = 3f, cap = StrokeCap.Round)
          drawCircle(tertiary, 4.2f, extMid)

          label("A = 60°", cx - 22f, topY - 12f, labelStyle.copy(color = primary))
          label("D_m = 30°", extMid.x + 8f, extMid.y - 10f, labelStyle.copy(color = tertiary))
          label("i = 45°", pIn.x - 46f, pIn.y + 6f, subStyle)
          label("e = 45°", pOut.x + 12f, pOut.y + 6f, subStyle)
          label("r = 30°", cx - 18f, pIn.y + 4f, subStyle.copy(color = secondary))
          label("Glass Prism (n = ?)", cx - 44f, baseY + 4f, subStyle)
        }

        QuestionDiagramSpec.CAPACITOR_MIXED_NETWORK -> {
          val topY = h * 0.28f
          val botY = h * 0.80f
          val leftX = w * 0.12f
          val splitX = w * 0.27f
          val joinX = w * 0.56f
          val rightX = w * 0.88f
          val parTopY = h * 0.16f
          val parBotY = h * 0.42f

          // Outer rails & 12 V battery
          drawLine(ink, Offset(leftX, topY), Offset(leftX, h * 0.48f), strokeWidth = 3.5f)
          drawLine(ink, Offset(leftX, h * 0.57f), Offset(leftX, botY), strokeWidth = 3.5f)
          drawLine(primary, Offset(leftX - 15f, h * 0.48f), Offset(leftX + 15f, h * 0.48f), strokeWidth = 4.5f)
          drawLine(ink, Offset(leftX - 8f, h * 0.57f), Offset(leftX + 8f, h * 0.57f), strokeWidth = 5.5f)
          label("12 V", leftX - 36f, h * 0.46f, labelStyle.copy(color = primary))

          // Top feed to parallel split
          drawLine(ink, Offset(leftX, topY), Offset(splitX, topY), strokeWidth = 3.5f)
          drawLine(ink, Offset(splitX, parTopY), Offset(splitX, parBotY), strokeWidth = 3f)

          fun drawCapSymbol(cxCap: Float, cyCap: Float, capColor: Color) {
            val plateHalf = 12f
            val gap = 6f
            drawLine(capColor, Offset(cxCap - gap, cyCap - plateHalf), Offset(cxCap - gap, cyCap + plateHalf), strokeWidth = 4f)
            drawLine(capColor, Offset(cxCap + gap, cyCap - plateHalf), Offset(cxCap + gap, cyCap + plateHalf), strokeWidth = 4f)
          }

          // Upper parallel branch: 6 μF
          val parMidX = (splitX + joinX) * 0.5f
          drawLine(ink, Offset(splitX, parTopY), Offset(parMidX - 6f, parTopY), strokeWidth = 2.8f)
          drawCapSymbol(parMidX, parTopY, secondary)
          drawLine(ink, Offset(parMidX + 6f, parTopY), Offset(joinX, parTopY), strokeWidth = 2.8f)
          label("6 μF", parMidX - 14f, parTopY - 22f, subStyle.copy(color = secondary, fontWeight = FontWeight.Bold))

          // Lower parallel branch: 6 μF
          drawLine(ink, Offset(splitX, parBotY), Offset(parMidX - 6f, parBotY), strokeWidth = 2.8f)
          drawCapSymbol(parMidX, parBotY, secondary)
          drawLine(ink, Offset(parMidX + 6f, parBotY), Offset(joinX, parBotY), strokeWidth = 2.8f)
          label("6 μF", parMidX - 14f, parBotY + 13f, subStyle.copy(color = secondary, fontWeight = FontWeight.Bold))

          // Rejoin & series 4 μF capacitor
          drawLine(ink, Offset(joinX, parTopY), Offset(joinX, parBotY), strokeWidth = 3f)
          val serMidX = (joinX + rightX) * 0.5f
          drawLine(ink, Offset(joinX, topY), Offset(serMidX - 6f, topY), strokeWidth = 3.5f)
          drawCapSymbol(serMidX, topY, tertiary)
          drawLine(ink, Offset(serMidX + 6f, topY), Offset(rightX, topY), strokeWidth = 3.5f)
          label("4 μF", serMidX - 14f, topY - 27f, labelStyle.copy(color = tertiary))

          // Right & bottom return rails
          drawLine(ink, Offset(rightX, topY), Offset(rightX, botY), strokeWidth = 3.5f)
          drawLine(ink, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 3.5f)
          label("Q_total = ?   |   V across 4 μF = ?", w * 0.30f, botY - 20f, subStyle)
        }

        QuestionDiagramSpec.CIRCUIT_INTERNAL_RESISTANCE -> {
          val topY = h * 0.28f
          val botY = h * 0.80f
          val leftX = w * 0.13f
          val splitX = w * 0.56f
          val rightX = w * 0.88f
          val parTopY = h * 0.16f
          val parBotY = h * 0.42f

          // Dashed real-cell enclosure (EMF + internal resistance)
          drawRoundRect(
            color = primary.copy(alpha = 0.08f),
            topLeft = Offset(leftX - 24f, h * 0.32f),
            size = Size(52f, h * 0.40f),
            cornerRadius = androidx.compose.ui.geometry.CornerRadius(8f, 8f),
          )
          drawLine(ink, Offset(leftX, topY), Offset(leftX, h * 0.42f), strokeWidth = 3.2f)
          drawLine(ink, Offset(leftX, h * 0.52f), Offset(leftX, botY), strokeWidth = 3.2f)
          drawLine(primary, Offset(leftX - 14f, h * 0.42f), Offset(leftX + 14f, h * 0.42f), strokeWidth = 4.2f)
          drawLine(ink, Offset(leftX - 7f, h * 0.52f), Offset(leftX + 7f, h * 0.52f), strokeWidth = 5.2f)
          label("15 V", leftX - 42f, h * 0.38f, labelStyle.copy(color = primary))
          label("r=1Ω", leftX - 42f, h * 0.52f, subStyle.copy(color = errorColor, fontWeight = FontWeight.Bold))

          // 2.0 ohm series resistor on top rail
          drawLine(ink, Offset(leftX, topY), Offset(w * 0.30f, topY), strokeWidth = 3.2f)
          drawRect(primary.copy(alpha = 0.16f), Offset(w * 0.30f, topY - 10f), Size(w * 0.14f, 20f))
          drawRect(primary, Offset(w * 0.30f, topY - 10f), Size(w * 0.14f, 20f), style = Stroke(2.6f))
          label("2.0 Ω", w * 0.32f, topY - 26f, labelStyle.copy(color = primary))
          drawLine(ink, Offset(w * 0.44f, topY), Offset(splitX, topY), strokeWidth = 3.2f)

          // Parallel branch (6.0 Ω || 3.0 Ω)
          drawLine(ink, Offset(splitX, parTopY), Offset(splitX, parBotY), strokeWidth = 2.8f)
          drawLine(ink, Offset(splitX, parTopY), Offset(w * 0.65f, parTopY), strokeWidth = 2.6f)
          drawRect(secondary, Offset(w * 0.65f, parTopY - 9f), Size(w * 0.14f, 18f), style = Stroke(2.6f))
          label("6.0 Ω", w * 0.67f, parTopY - 22f, subStyle.copy(color = secondary, fontWeight = FontWeight.Bold))
          drawLine(ink, Offset(w * 0.79f, parTopY), Offset(rightX, parTopY), strokeWidth = 2.6f)

          drawLine(ink, Offset(splitX, parBotY), Offset(w * 0.65f, parBotY), strokeWidth = 2.6f)
          drawRect(tertiary, Offset(w * 0.65f, parBotY - 9f), Size(w * 0.14f, 18f), style = Stroke(2.6f))
          label("3.0 Ω", w * 0.67f, parBotY + 11f, subStyle.copy(color = tertiary, fontWeight = FontWeight.Bold))
          drawLine(ink, Offset(w * 0.79f, parBotY), Offset(rightX, parBotY), strokeWidth = 2.6f)

          drawLine(ink, Offset(rightX, parTopY), Offset(rightX, botY), strokeWidth = 3.2f)
          drawLine(ink, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 3.2f)
          label("Total I = ?   |   Terminal V = ?", w * 0.32f, botY - 20f, subStyle)
        }

        QuestionDiagramSpec.RLC_SERIES_AC_CIRCUIT -> {
          val topY = h * 0.34f
          val botY = h * 0.78f
          val leftX = w * 0.14f
          val rightX = w * 0.88f

          // AC ~ source symbol on left vertical rail
          val acCy = (topY + botY) * 0.5f
          drawLine(ink, Offset(leftX, topY), Offset(leftX, acCy - 18f), strokeWidth = 3f)
          drawLine(ink, Offset(leftX, acCy + 18f), Offset(leftX, botY), strokeWidth = 3f)
          drawCircle(primary.copy(alpha = 0.14f), 18f, Offset(leftX, acCy))
          drawCircle(primary, 18f, Offset(leftX, acCy), style = Stroke(2.8f))
          label("~", leftX - 4f, acCy - 9f, labelStyle.copy(color = primary, fontSize = 14.sp))
          label("200V rms", leftX - 46f, acCy - 36f, subStyle.copy(color = primary, fontWeight = FontWeight.Bold))
          label("50 Hz", leftX - 38f, acCy + 22f, subStyle)

          // Top series rail: R (left), Inductor L (center), Capacitor C (right)
          val rStart = w * 0.24f
          val rEnd = w * 0.38f
          drawLine(ink, Offset(leftX, topY), Offset(rStart, topY), strokeWidth = 3f)
          drawRect(primary.copy(alpha = 0.16f), Offset(rStart, topY - 9f), Size(rEnd - rStart, 18f))
          drawRect(primary, Offset(rStart, topY - 9f), Size(rEnd - rStart, 18f), style = Stroke(2.5f))
          label("R=30 Ω", rStart + 2f, topY - 27f, labelStyle.copy(color = primary))

          // Inductor humps
          val lStart = w * 0.46f
          val humpW = (w * 0.18f) / 3f
          drawLine(ink, Offset(rEnd, topY), Offset(lStart, topY), strokeWidth = 3f)
          for (i in 0 until 3) {
            val hx = lStart + i * humpW
            drawArc(
              color = secondary,
              startAngle = 180f,
              sweepAngle = 180f,
              useCenter = false,
              topLeft = Offset(hx, topY - humpW * 0.5f),
              size = Size(humpW, humpW),
              style = Stroke(2.8f),
            )
          }
          val lEnd = lStart + humpW * 3f
          label("X_L=50 Ω", lStart - 2f, topY - 27f, labelStyle.copy(color = secondary))

          // Capacitor plates
          val cMid = w * 0.76f
          drawLine(ink, Offset(lEnd, topY), Offset(cMid - 6f, topY), strokeWidth = 3f)
          drawLine(tertiary, Offset(cMid - 6f, topY - 12f), Offset(cMid - 6f, topY + 12f), strokeWidth = 4f)
          drawLine(tertiary, Offset(cMid + 6f, topY - 12f), Offset(cMid + 6f, topY + 12f), strokeWidth = 4f)
          drawLine(ink, Offset(cMid + 6f, topY), Offset(rightX, topY), strokeWidth = 3f)
          label("X_C=10 Ω", cMid - 22f, topY - 27f, labelStyle.copy(color = tertiary))

          // Right & bottom return rails
          drawLine(ink, Offset(rightX, topY), Offset(rightX, botY), strokeWidth = 3f)
          drawLine(ink, Offset(leftX, botY), Offset(rightX, botY), strokeWidth = 3f)
          label("Z = ?   |   I_rms = ?   |   Power P = ?", w * 0.30f, botY - 20f, subStyle)
        }

        QuestionDiagramSpec.PHOTOELECTRIC_THRESHOLD_GRAPH -> {
          val dash = PathEffect.dashPathEffect(floatArrayOf(8f, 6f), 0f)
          val axL = w * 0.16f
          val axR = w * 0.90f
          val axTop = h * 0.12f
          val axBot = h * 0.88f
          val zeroY = h * 0.56f

          // Vertical KE axis & horizontal zero-KE frequency axis
          drawLine(ink, Offset(axL, axTop), Offset(axL, axBot), strokeWidth = 2.6f)
          drawLine(ink, Offset(axL, zeroY), Offset(axR, zeroY), strokeWidth = 2.6f)

          // Threshold intercept f0 at x = w * 0.44f, upper point (10, 2.07 eV) at x = w * 0.72f
          val f0X = w * 0.44f
          val p2X = w * 0.76f
          val p2Y = h * 0.22f
          val negY = zeroY + (zeroY - p2Y) * ((f0X - axL) / (p2X - f0X))

          // Dashed negative extrapolation to y-intercept (-Φ)
          drawLine(
            color = primary.copy(alpha = 0.65f),
            start = Offset(axL, negY.coerceAtMost(axBot - 4f)),
            end = Offset(f0X, zeroY),
            strokeWidth = 2.4f,
            pathEffect = dash,
          )
          // Solid line above f0
          drawLine(primary, Offset(f0X, zeroY), Offset(p2X, p2Y), strokeWidth = 3.2f)
          drawCircle(secondary, 4.5f, Offset(f0X, zeroY))
          drawCircle(tertiary, 4.5f, Offset(p2X, p2Y))
          drawLine(ink.copy(alpha = 0.35f), Offset(p2X, zeroY), Offset(p2X, p2Y), strokeWidth = 1.6f, pathEffect = dash)
          drawLine(ink.copy(alpha = 0.35f), Offset(axL, p2Y), Offset(p2X, p2Y), strokeWidth = 1.6f, pathEffect = dash)

          label("KE_max", axL + 6f, axTop - 2f, labelStyle)
          label("f (×10¹⁴ Hz)", axR - 72f, zeroY + 6f, subStyle)
          label("f₀ = 5.0", f0X - 18f, zeroY + 6f, subStyle.copy(color = secondary, fontWeight = FontWeight.Bold))
          label("10.0", p2X - 12f, zeroY + 6f, subStyle.copy(color = tertiary, fontWeight = FontWeight.Bold))
          label("2.07 eV", axL - 44f, p2Y - 6f, subStyle.copy(color = tertiary, fontWeight = FontWeight.Bold))
          label("−Φ", axL - 22f, negY.coerceAtMost(axBot - 16f), labelStyle.copy(color = primary))
        }

        QuestionDiagramSpec.HALF_LIFE_DECAY_CURVE -> {
          val dash = PathEffect.dashPathEffect(floatArrayOf(7f, 5f), 0f)
          val axL = w * 0.16f
          val axR = w * 0.90f
          val axTop = h * 0.12f
          val axBot = h * 0.84f
          val plotW = axR - axL
          val plotH = axBot - axTop

          // Axes
          drawLine(ink, Offset(axL, axTop), Offset(axL, axBot), strokeWidth = 2.6f)
          drawLine(ink, Offset(axL, axBot), Offset(axR, axBot), strokeWidth = 2.6f)

          // Smooth exponential decay curve N = 800 * (1/2)^(t / 6) over t = 0..20 h
          val maxT = 20f
          val path = Path()
          for (i in 0..40) {
            val t = maxT * (i / 40f)
            val frac = Math.pow(0.5, (t / 6.0)).toFloat()
            val px = axL + plotW * (t / maxT)
            val py = axBot - plotH * frac
            if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
          }
          drawPath(path, color = primary, style = Stroke(width = 3.2f, cap = StrokeCap.Round))

          // Key points at t = 0, 6, 12, 18 h -> 800, 400, 200, 100
          val ticks = listOf(0f to "800", 6f to "400", 12f to "200", 18f to "100")
          ticks.forEachIndexed { idx, (tVal, yTxt) ->
            val frac = Math.pow(0.5, (tVal / 6.0)).toFloat()
            val px = axL + plotW * (tVal / maxT)
            val py = axBot - plotH * frac
            if (idx > 0) {
              drawLine(ink.copy(alpha = 0.35f), Offset(axL, py), Offset(px, py), strokeWidth = 1.5f, pathEffect = dash)
              drawLine(ink.copy(alpha = 0.35f), Offset(px, py), Offset(px, axBot), strokeWidth = 1.5f, pathEffect = dash)
            }
            drawCircle(if (idx == 0) primary else secondary, 4.2f, Offset(px, py))
            label(yTxt, axL - 30f, py - 7f, subStyle.copy(color = if (idx == 0) primary else secondary, fontWeight = FontWeight.Bold))
            if (idx > 0) {
              label("${tVal.toInt()}", px - 7f, axBot + 4f, subStyle.copy(color = secondary, fontWeight = FontWeight.Bold))
            }
          }

          label("0", axL - 10f, axBot + 4f, subStyle)
          label("A (counts/min)", axL + 6f, axTop - 4f, labelStyle)
          label("Time t (h)", axR - 58f, axBot + 16f, subStyle)
          label("T_½ = ?   |   A(24 h) = ?", w * 0.44f, h * 0.16f, subStyle.copy(color = tertiary, fontWeight = FontWeight.Bold))
        }

        QuestionDiagramSpec.MODULAR_CLOCK_CAYLEY_WHEEL -> {
          val cx = w * 0.22f
          val cy = h * 0.52f
          val r = h * 0.34f
          drawCircle(primary.copy(alpha = 0.08f), r, Offset(cx, cy))
          drawCircle(primary, r, Offset(cx, cy), style = Stroke(2.4f))

          // 5 residues clockwise starting from 12 o'clock (-PI/2)
          val coords = (0..4).map { k ->
            val ang = (-Math.PI / 2.0) + k * (2.0 * Math.PI / 5.0)
            Offset(cx + (r * 0.78f * cos(ang)).toFloat(), cy + (r * 0.78f * sin(ang)).toFloat())
          }
          coords.forEachIndexed { idx, pt ->
            drawCircle(if (idx == 0) secondary else primary, 11f, pt)
            val txtColor = if (idx == 0) onSecondary else onPrimary
            label("$idx", pt.x - 4f, pt.y - 7f, labelStyle.copy(color = txtColor))
          }
          label("mod 5", cx - 18f, cy - 7f, subStyle.copy(color = primary, fontWeight = FontWeight.Bold))

          // Right side: compact ⊗₅ table for 1..4 with unknown entries p at (2,3) and q at (3,4)
          val tx = w * 0.48f
          val ty = h * 0.10f
          val cw = w * 0.095f
          val ch = h * 0.165f
          val headers = listOf("⊗₅", "1", "2", "3", "4")
          headers.forEachIndexed { c, hTxt ->
            label(hTxt, tx + c * cw + 8f, ty, labelStyle.copy(color = primary))
          }
          val rows =
            listOf(
              listOf("1", "1", "2", "3", "4"),
              listOf("2", "2", "4", "p", "3"),
              listOf("3", "3", "1", "4", "q"),
              listOf("4", "4", "3", "2", "1"),
            )
          rows.forEachIndexed { rIdx, rowVals ->
            val ry = ty + (rIdx + 1) * ch
            drawLine(ink.copy(alpha = 0.18f), Offset(tx, ry - 2f), Offset(tx + cw * 5f, ry - 2f), 1.2f)
            rowVals.forEachIndexed { cIdx, cell ->
              val isUnknown = cell == "p" || cell == "q"
              val style =
                when {
                  isUnknown -> labelStyle.copy(color = errorColor, fontWeight = FontWeight.Bold)
                  cIdx == 0 -> labelStyle.copy(color = primary)
                  else -> subStyle
                }
              label(cell, tx + cIdx * cw + 8f, ry + 2f, style)
            }
          }
        }

        QuestionDiagramSpec.EXPONENTIAL_LOG_INVERSE_GRAPH -> {
          // Coordinate box covering x in [-2, 8], y in [-2, 8]
          val ox = w * 0.25f
          val oy = h * 0.74f
          val sx = w * 0.068f
          val sy = h * 0.082f
          fun toPt(x: Float, y: Float): Offset = Offset(ox + x * sx, oy - y * sy)

          // Axes
          drawLine(ink.copy(alpha = 0.55f), toPt(-2.4f, 0f), toPt(8.2f, 0f), 1.8f)
          drawLine(ink.copy(alpha = 0.55f), toPt(0f, -2.5f), toPt(0f, 8.2f), 1.8f)

          // Dashed mirror line y = x
          drawLine(
            color = muted.copy(alpha = 0.75f),
            start = toPt(-2.0f, -2.0f),
            end = toPt(7.6f, 7.6f),
            strokeWidth = 2f,
            pathEffect = dashed,
          )
          label("y = x", toPt(5.7f, 6.2f).x, toPt(5.7f, 6.2f).y, subStyle)

          // y = 2^x curve (x from -2.0 to 3.0)
          val expPath = Path()
          for (i in 0..40) {
            val xv = -2.0f + i * (5.0f / 40f)
            val yv = Math.pow(2.0, xv.toDouble()).toFloat()
            val pt = toPt(xv, yv)
            if (i == 0) expPath.moveTo(pt.x, pt.y) else expPath.lineTo(pt.x, pt.y)
          }
          drawPath(expPath, primary, style = Stroke(3.2f))

          // y = log2(x) curve (x from 0.25 to 8.0)
          val logPath = Path()
          for (i in 0..45) {
            val xv = 0.25f + i * (7.75f / 45f)
            val yv = (Math.log(xv.toDouble()) / Math.log(2.0)).toFloat()
            val pt = toPt(xv, yv)
            if (i == 0) logPath.moveTo(pt.x, pt.y) else logPath.lineTo(pt.x, pt.y)
          }
          drawPath(logPath, secondary, style = Stroke(3.2f))

          // Key points (0, 1), (1, 0), P(3, a), Q(b, -2)
          val p01 = toPt(0f, 1f)
          val p10 = toPt(1f, 0f)
          val pP = toPt(3f, 8f)
          val pQ = toPt(0.25f, -2f)
          drawCircle(primary, 4.5f, p01)
          drawCircle(secondary, 4.5f, p10)
          drawCircle(tertiary, 5.5f, pP)
          drawCircle(errorColor, 5.5f, pQ)

          label("(0,1)", p01.x - 32f, p01.y - 12f, subStyle.copy(color = primary))
          label("(1,0)", p10.x + 2f, p10.y + 4f, subStyle.copy(color = secondary))
          label("P(3, a)", pP.x + 6f, pP.y - 4f, labelStyle.copy(color = tertiary))
          label("Q(b, −2)", pQ.x + 8f, pQ.y - 8f, labelStyle.copy(color = errorColor))
          label("y = 2^x", w * 0.03f, h * 0.14f, labelStyle.copy(color = primary))
          label("y = log₂(x)", w * 0.67f, h * 0.56f, labelStyle.copy(color = secondary))
        }

        QuestionDiagramSpec.THREE_SET_VENN_DIAGRAM -> {
          // Outer Universal rectangle U = 60
          val padX = w * 0.06f
          val padY = h * 0.08f
          val rectW = w * 0.60f
          val rectH = h * 0.84f
          drawRect(ink.copy(alpha = 0.6f), Offset(padX, padY), Size(rectW, rectH), style = Stroke(2.2f))

          val r = h * 0.25f
          val mCenter = Offset(padX + rectW * 0.38f, padY + rectH * 0.39f)
          val pCenter = Offset(padX + rectW * 0.62f, padY + rectH * 0.39f)
          val cCenter = Offset(padX + rectW * 0.50f, padY + rectH * 0.63f)

          drawCircle(primary.copy(alpha = 0.12f), r, mCenter)
          drawCircle(primary, r, mCenter, style = Stroke(2.4f))
          drawCircle(secondary.copy(alpha = 0.12f), r, pCenter)
          drawCircle(secondary, r, pCenter, style = Stroke(2.4f))
          drawCircle(tertiary.copy(alpha = 0.12f), r, cCenter)
          drawCircle(tertiary, r, cCenter, style = Stroke(2.4f))

          label("M", mCenter.x - r + 4f, mCenter.y - r + 4f, labelStyle.copy(color = primary))
          label("P", pCenter.x + r - 14f, pCenter.y - r + 4f, labelStyle.copy(color = secondary))
          label("C", cCenter.x - 4f, cCenter.y + r - 16f, labelStyle.copy(color = tertiary))
          label("x", cCenter.x - 4f, (mCenter.y + cCenter.y) * 0.5f - 10f, labelStyle.copy(color = errorColor))
          label("Neither = 4", padX + 6f, padY + rectH - 18f, subStyle)

          // Right summary legend
          val lx = w * 0.69f
          label("n(U) = 60", lx, h * 0.10f, labelStyle.copy(color = primary))
          label("M=32, P=28, C=26", lx, h * 0.30f, subStyle)
          label("M∩P=14, P∩C=12", lx, h * 0.50f, subStyle)
          label("M∩C=10, x=M∩P∩C", lx, h * 0.70f, subStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.LINEAR_PROGRAMMING_FEASIBLE -> {
          val ox = w * 0.10f
          val oy = h * 0.84f
          val plotW = w * 0.56f
          val plotH = h * 0.72f
          fun toPt(x: Float, y: Float): Offset = Offset(ox + (x / 12f) * plotW, oy - (y / 9f) * plotH)

          // Coordinate axes
          drawLine(ink.copy(alpha = 0.7f), toPt(0f, 0f), toPt(12f, 0f), strokeWidth = 2f)
          drawLine(ink.copy(alpha = 0.7f), toPt(0f, 0f), toPt(0f, 9f), strokeWidth = 2f)

          // Shaded feasible polygon O(0,0) -> A(0,6) -> B(4,4) -> C(8,0)
          val poly =
            Path().apply {
              moveTo(toPt(0f, 0f).x, toPt(0f, 0f).y)
              lineTo(toPt(0f, 6f).x, toPt(0f, 6f).y)
              lineTo(toPt(4f, 4f).x, toPt(4f, 4f).y)
              lineTo(toPt(8f, 0f).x, toPt(8f, 0f).y)
              close()
            }
          drawPath(poly, primary.copy(alpha = 0.22f))
          drawPath(poly, primary, style = Stroke(2.4f))

          // Boundary lines extending to intercepts
          drawLine(secondary, toPt(0f, 8f), toPt(8f, 0f), strokeWidth = 2.2f)
          drawLine(tertiary, toPt(0f, 6f), toPt(12f, 0f), strokeWidth = 2.2f)

          // Corner dots
          val pO = toPt(0f, 0f)
          val pA = toPt(0f, 6f)
          val pB = toPt(4f, 4f)
          val pC = toPt(8f, 0f)
          listOf(pO, pA, pB, pC).forEach { drawCircle(errorColor, 4.5f, it) }

          label("O(0,0)", pO.x + 4f, pO.y + 4f, subStyle)
          label("A(0,6)", pA.x + 6f, pA.y - 14f, labelStyle.copy(color = tertiary))
          label("B(4,4)", pB.x + 6f, pB.y - 12f, labelStyle.copy(color = errorColor))
          label("C(8,0)", pC.x - 10f, pC.y + 4f, labelStyle.copy(color = secondary))
          label("x+y=8", toPt(1.5f, 7.2f).x, toPt(1.5f, 7.2f).y, subStyle.copy(color = secondary))
          label("x+2y=12", toPt(8.2f, 2.2f).x, toPt(8.2f, 2.2f).y, subStyle.copy(color = tertiary))

          // Legend on right side
          val lx = w * 0.70f
          label("Constraints:", lx, h * 0.12f, labelStyle.copy(color = primary))
          label("x + y ≤ 8", lx, h * 0.30f, subStyle.copy(color = secondary))
          label("x + 2y ≤ 12", lx, h * 0.48f, subStyle.copy(color = tertiary))
          label("x ≥ 0, y ≥ 0", lx, h * 0.66f, subStyle)
        }

        QuestionDiagramSpec.PARABOLA_INTERSECTION_LINE -> {
          val ox = w * 0.08f
          val plotW = w * 0.60f
          val padY = h * 0.08f
          val plotH = h * 0.84f
          fun toPt(x: Float, y: Float): Offset =
            Offset(ox + ((x + 2f) / 7f) * plotW, padY + ((6f - y) / 11f) * plotH)

          // Axes x in [-2, 5], y in [-5, 6]
          drawLine(ink.copy(alpha = 0.7f), toPt(-2f, 0f), toPt(5f, 0f), strokeWidth = 2f)
          drawLine(ink.copy(alpha = 0.7f), toPt(0f, -5f), toPt(0f, 6f), strokeWidth = 2f)

          // Parabola y = x^2 - 2x - 3 for x in [-1.5, 4.2]
          val para = Path()
          for (i in 0..46) {
            val x = -1.5f + i * 0.125f
            val y = x * x - 2f * x - 3f
            val pt = toPt(x, y.coerceIn(-5f, 6f))
            if (i == 0) para.moveTo(pt.x, pt.y) else para.lineTo(pt.x, pt.y)
          }
          drawPath(para, primary, style = Stroke(2.8f, cap = StrokeCap.Round))

          // Straight line y = 2x - 3 passing through (0, -3) and (4, 5)
          drawLine(
            secondary,
            toPt(-0.8f, -4.6f),
            toPt(4.4f, 5.8f),
            strokeWidth = 2.2f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f)),
          )

          // Highlight Vertex (1,-4), Roots (-1,0) & (3,0), and Intersections (0,-3) & (4,5)
          val pV = toPt(1f, -4f)
          val pR1 = toPt(-1f, 0f)
          val pR2 = toPt(3f, 0f)
          val pI1 = toPt(0f, -3f)
          val pI2 = toPt(4f, 5f)
          drawCircle(errorColor, 4.8f, pV)
          listOf(pR1, pR2).forEach { drawCircle(primary, 4.2f, it) }
          listOf(pI1, pI2).forEach { drawCircle(tertiary, 4.8f, it) }

          label("(-1,0)", pR1.x - 32f, pR1.y - 16f, subStyle.copy(color = primary))
          label("(3,0)", pR2.x + 6f, pR2.y + 4f, subStyle.copy(color = primary))
          label("V(1,−4)", pV.x + 6f, pV.y + 2f, labelStyle.copy(color = errorColor))
          label("(0,−3)", pI1.x + 6f, pI1.y - 10f, subStyle.copy(color = tertiary))
          label("(4,5)", pI2.x - 32f, pI2.y - 4f, labelStyle.copy(color = tertiary))

          val lx = w * 0.71f
          label("Curve:", lx, h * 0.12f, labelStyle.copy(color = primary))
          label("y = x² − 2x − 3", lx, h * 0.28f, subStyle)
          label("Line:", lx, h * 0.48f, labelStyle.copy(color = secondary))
          label("y = 2x − 3", lx, h * 0.64f, subStyle)
        }

        QuestionDiagramSpec.GP_CONVERGENCE_AND_CAYLEY -> {
          // Left pane: GP Convergence bars & cumulative S_n approaching S_inf = 18
          val plotLeft = w * 0.05f
          val plotRight = w * 0.48f
          val plotTop = h * 0.16f
          val plotBot = h * 0.84f
          drawLine(ink, Offset(plotLeft, plotBot), Offset(plotRight, plotBot), strokeWidth = 2f)
          drawLine(ink, Offset(plotLeft, plotTop), Offset(plotLeft, plotBot), strokeWidth = 2f)

          val terms = listOf(12f, 4f, 4f / 3f, 4f / 9f)
          val sums = listOf(12f, 16f, 17.33f, 17.78f)
          val barW = (plotRight - plotLeft) / 5.5f
          terms.forEachIndexed { idx, v ->
            val bx = plotLeft + barW * (idx + 0.55f)
            val topY = plotBot - (v / 18f) * (plotBot - plotTop)
            drawRect(
              color = primary.copy(alpha = 0.75f),
              topLeft = Offset(bx, topY),
              size = Size(barW * 0.55f, plotBot - topY),
            )
          }
          // Cumulative S_n polyline + dashed S_inf = 18 limit
          val infY = plotTop
          drawLine(errorColor, Offset(plotLeft, infY), Offset(plotRight, infY), strokeWidth = 2f, pathEffect = dashed)
          val sumPath = Path()
          sums.forEachIndexed { idx, sv ->
            val sx = plotLeft + barW * (idx + 0.82f)
            val sy = plotBot - (sv / 18f) * (plotBot - plotTop)
            if (idx == 0) sumPath.moveTo(sx, sy) else sumPath.lineTo(sx, sy)
            drawCircle(secondary, 3.6f, Offset(sx, sy))
          }
          drawPath(sumPath, secondary, style = Stroke(2.4f))
          label("S∞ = 18", plotRight - 42f, infY - 12f, labelStyle.copy(color = errorColor))
          label("T₁=12  T₂=4  T₃=4/3", plotLeft + 4f, plotBot + 3f, subStyle)

          // Right pane: 3x3 Cayley Table over {1, 2, 3} with identity row/col e = 2
          val tblLeft = w * 0.56f
          val tblTop = h * 0.14f
          val cellW = (w * 0.39f) / 4f
          val cellH = (h * 0.74f) / 4f
          val headers = listOf("*", "1", "2", "3")
          val rows =
            listOf(
              listOf("1", "3", "1", "2"),
              listOf("2", "1", "2", "3"),
              listOf("3", "2", "3", "1"),
            )
          for (r in 0..4) {
            val y = tblTop + r * cellH
            drawLine(muted.copy(alpha = 0.65f), Offset(tblLeft, y), Offset(tblLeft + 4f * cellW, y), strokeWidth = 1.4f)
          }
          for (c in 0..4) {
            val x = tblLeft + c * cellW
            drawLine(muted.copy(alpha = 0.65f), Offset(x, tblTop), Offset(x, tblTop + 4f * cellH), strokeWidth = 1.4f)
          }
          headers.forEachIndexed { c, hTxt ->
            label(hTxt, tblLeft + c * cellW + cellW * 0.34f, tblTop + 2f, labelStyle.copy(color = primary))
          }
          rows.forEachIndexed { r, vals ->
            val ry = tblTop + (r + 1) * cellH + 2f
            vals.forEachIndexed { c, txt ->
              val col =
                when {
                  c == 0 -> primary
                  r == 1 || c == 2 -> tertiary
                  else -> ink
                }
              label(txt, tblLeft + c * cellW + cellW * 0.34f, ry, labelStyle.copy(color = col))
            }
          }
          label("Cayley (*) Table", tblLeft + 4f, h * 0.01f, subStyle.copy(color = secondary))
        }

        QuestionDiagramSpec.MATRIX_AREA_TRANSFORMATION -> {
          val ox = w * 0.14f
          val oy = h * 0.84f
          val pxPerX = w * 0.13f
          val pxPerY = h * 0.21f
          fun toPt(x: Float, y: Float): Offset = Offset(ox + x * pxPerX, oy - y * pxPerY)

          // Axes
          drawLine(ink, Offset(w * 0.06f, oy), Offset(w * 0.68f, oy), strokeWidth = 2f)
          drawLine(ink, Offset(ox, h * 0.10f), Offset(ox, h * 0.90f), strokeWidth = 2f)

          // Transformed parallelogram: (0,0)->(2,0)->(3,3)->(1,3)
          val imgPath = Path().apply {
            val p0 = toPt(0f, 0f)
            val p1 = toPt(2f, 0f)
            val p2 = toPt(3f, 3f)
            val p3 = toPt(1f, 3f)
            moveTo(p0.x, p0.y)
            lineTo(p1.x, p1.y)
            lineTo(p2.x, p2.y)
            lineTo(p3.x, p3.y)
            close()
          }
          drawPath(imgPath, secondary.copy(alpha = 0.18f))
          drawPath(imgPath, secondary, style = Stroke(2.6f))

          // Original unit square: (0,0)->(1,0)->(1,1)->(0,1)
          val unitPath = Path().apply {
            val u0 = toPt(0f, 0f)
            val u1 = toPt(1f, 0f)
            val u2 = toPt(1f, 1f)
            val u3 = toPt(0f, 1f)
            moveTo(u0.x, u0.y)
            lineTo(u1.x, u1.y)
            lineTo(u2.x, u2.y)
            lineTo(u3.x, u3.y)
            close()
          }
          drawPath(unitPath, primary.copy(alpha = 0.28f))
          drawPath(unitPath, primary, style = Stroke(2.2f))

          listOf(toPt(2f, 0f), toPt(3f, 3f), toPt(1f, 3f)).forEach { pt ->
            drawCircle(secondary, 4f, pt)
          }
          label("(0,0)", ox - 28f, oy + 4f, subStyle)
          label("(2,0)", toPt(2f, 0f).x - 10f, toPt(2f, 0f).y + 4f, subStyle.copy(color = secondary))
          label("(1,3)", toPt(1f, 3f).x - 24f, toPt(1f, 3f).y - 14f, labelStyle.copy(color = secondary))
          label("(3,3)", toPt(3f, 3f).x + 6f, toPt(3f, 3f).y - 6f, labelStyle.copy(color = secondary))

          val rx = w * 0.69f
          label("M = [[2, 1],", rx, h * 0.18f, labelStyle.copy(color = secondary))
          label("     [0, 3]]", rx, h * 0.34f, labelStyle.copy(color = secondary))
          label("Unit Area = 1", rx, h * 0.56f, subStyle.copy(color = primary))
          label("det(M) = 6", rx, h * 0.72f, labelStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.SIMILAR_TRIANGLE_PARALLEL_BASE -> {
          val pA = Offset(w * 0.28f, h * 0.12f)
          val pB = Offset(w * 0.10f, h * 0.86f)
          val pC = Offset(w * 0.56f, h * 0.86f)
          val t = 4f / 6f
          val pD = Offset(pA.x + (pB.x - pA.x) * t, pA.y + (pB.y - pA.y) * t)
          val pE = Offset(pA.x + (pC.x - pA.x) * t, pA.y + (pC.y - pA.y) * t)

          // Shaded Trapezium DBCE
          val trapPath = Path().apply {
            moveTo(pD.x, pD.y)
            lineTo(pE.x, pE.y)
            lineTo(pC.x, pC.y)
            lineTo(pB.x, pB.y)
            close()
          }
          drawPath(trapPath, secondary.copy(alpha = 0.18f))

          // Shaded Upper Triangle ADE
          val triTopPath = Path().apply {
            moveTo(pA.x, pA.y)
            lineTo(pD.x, pD.y)
            lineTo(pE.x, pE.y)
            close()
          }
          drawPath(triTopPath, primary.copy(alpha = 0.22f))

          // Triangle outline & parallel cut
          drawLine(ink, pA, pB, strokeWidth = 2.6f)
          drawLine(ink, pA, pC, strokeWidth = 2.6f)
          drawLine(primary, pB, pC, strokeWidth = 3.0f)
          drawLine(primary, pD, pE, strokeWidth = 3.0f)

          // Parallel arrow chevrons on DE & BC
          fun drawChevron(mid: Offset) {
            drawLine(primary, Offset(mid.x - 5f, mid.y - 4f), Offset(mid.x + 2f, mid.y), strokeWidth = 2.2f)
            drawLine(primary, Offset(mid.x - 5f, mid.y + 4f), Offset(mid.x + 2f, mid.y), strokeWidth = 2.2f)
          }
          drawChevron(Offset((pD.x + pE.x) / 2f, pD.y))
          drawChevron(Offset((pB.x + pC.x) / 2f, pB.y))

          label("A", pA.x - 5f, pA.y - 16f, labelStyle)
          label("D", pD.x - 16f, pD.y - 8f, labelStyle.copy(color = primary))
          label("E", pE.x + 6f, pE.y - 8f, labelStyle.copy(color = primary))
          label("B", pB.x - 16f, pB.y - 4f, labelStyle)
          label("C", pC.x + 6f, pC.y - 4f, labelStyle)
          label("4", (pA.x + pD.x) / 2f - 18f, (pA.y + pD.y) / 2f - 6f, subStyle)
          label("2", (pD.x + pB.x) / 2f - 18f, (pD.y + pB.y) / 2f - 6f, subStyle.copy(color = secondary))
          label("6", (pD.x + pE.x) / 2f - 6f, pD.y - 16f, subStyle.copy(color = primary))

          val rx = w * 0.63f
          label("DE ∥ BC", rx, h * 0.16f, labelStyle.copy(color = primary))
          label("AD = 4, DB = 2", rx, h * 0.34f, subStyle)
          label("Area(ΔADE) = 16", rx, h * 0.54f, labelStyle.copy(color = primary))
          label("Area(DBCE) = ?", rx, h * 0.72f, labelStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.ALTERNATE_SEGMENT_AND_SECANT -> {
          val cx = w * 0.34f
          val cy = h * 0.45f
          val r = h * 0.36f
          drawCircle(ink, radius = r, center = Offset(cx, cy), style = Stroke(2.8f))

          // Bottom tangent touch point P and tangent line T-P-Y
          val pP = Offset(cx, cy + r)
          drawLine(secondary, Offset(w * 0.08f, pP.y), Offset(w * 0.60f, pP.y), strokeWidth = 3.2f)

          // Inscribed triangle PQR vertices
          val pQ = Offset(cx + r * cos(Math.toRadians(-12.0)).toFloat(), cy + r * sin(Math.toRadians(-12.0)).toFloat())
          val pR = Offset(cx + r * cos(Math.toRadians(-138.0)).toFloat(), cy + r * sin(Math.toRadians(-138.0)).toFloat())

          drawLine(primary, pP, pQ, strokeWidth = 2.8f)
          drawLine(primary, pQ, pR, strokeWidth = 2.6f)
          drawLine(primary, pR, pP, strokeWidth = 2.8f)

          listOf(pP, pQ, pR).forEach { drawCircle(primary, 4f, it) }

          label("T", w * 0.08f, pP.y + 3f, labelStyle.copy(color = secondary))
          label("P", pP.x - 4f, pP.y + 3f, labelStyle)
          label("Y", w * 0.58f, pP.y + 3f, labelStyle.copy(color = secondary))
          label("Q", pQ.x + 6f, pQ.y - 8f, labelStyle)
          label("R", pR.x - 16f, pR.y - 10f, labelStyle)
          label("68°", pP.x + 22f, pP.y - 18f, labelStyle.copy(color = secondary))
          label("54°", pQ.x - 30f, pQ.y + 2f, labelStyle.copy(color = primary))
          label("?", pP.x - 6f, pP.y - 36f, labelStyle.copy(color = errorColor))

          val rx = w * 0.64f
          label("Tangent T–P–Y", rx, h * 0.16f, labelStyle.copy(color = secondary))
          label("∠QPY = 68°", rx, h * 0.36f, subStyle.copy(color = secondary))
          label("∠PQR = 54°", rx, h * 0.54f, subStyle.copy(color = primary))
          label("Find ∠QPR = ?", rx, h * 0.72f, labelStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.FRUSTUM_BUCKET_SLANT -> {
          val cx = w * 0.33f
          val topY = h * 0.16f
          val botY = h * 0.70f
          val apexY = h * 0.94f
          val rxTop = w * 0.20f
          val rxBot = rxTop * (3f / 9f)

          // Dashed extended original cone apex lines
          drawLine(muted, Offset(cx - rxBot, botY), Offset(cx, apexY), strokeWidth = 1.6f, pathEffect = dashed)
          drawLine(muted, Offset(cx + rxBot, botY), Offset(cx, apexY), strokeWidth = 1.6f, pathEffect = dashed)
          drawCircle(muted, 3f, Offset(cx, apexY))

          // Shaded frustum trapezoid cross-section
          val frustumPath = Path().apply {
            moveTo(cx - rxTop, topY)
            lineTo(cx + rxTop, topY)
            lineTo(cx + rxBot, botY)
            lineTo(cx - rxBot, botY)
            close()
          }
          drawPath(frustumPath, primary.copy(alpha = 0.14f))

          // Oblique top and bottom ellipses
          drawOval(
            color = primary,
            topLeft = Offset(cx - rxTop, topY - 8f),
            size = Size(rxTop * 2f, 16f),
            style = Stroke(2.2f),
          )
          drawOval(
            color = secondary,
            topLeft = Offset(cx - rxBot, botY - 5f),
            size = Size(rxBot * 2f, 10f),
            style = Stroke(2.2f),
          )

          // Slanted walls & centre axis
          drawLine(ink, Offset(cx - rxTop, topY), Offset(cx - rxBot, botY), strokeWidth = 2.8f)
          drawLine(ink, Offset(cx + rxTop, topY), Offset(cx + rxBot, botY), strokeWidth = 2.8f)
          drawLine(errorColor, Offset(cx, topY), Offset(cx, botY), strokeWidth = 2.0f, pathEffect = dashed)

          label("R = 9", cx + 6f, topY - 16f, subStyle.copy(color = primary))
          label("r = 3", cx + rxBot + 6f, botY - 8f, subStyle.copy(color = secondary))
          label("H = 8", cx - 34f, (topY + botY) / 2f - 8f, subStyle.copy(color = errorColor))
          label("V", cx - 12f, apexY - 10f, subStyle)

          val rx = w * 0.61f
          label("Conical Frustum", rx, h * 0.14f, labelStyle.copy(color = primary))
          label("R = 9 cm, r = 3 cm", rx, h * 0.34f, subStyle)
          label("Vertical H = 8 cm", rx, h * 0.52f, subStyle.copy(color = errorColor))
          label("Find Volume & l = ?", rx, h * 0.72f, labelStyle.copy(color = secondary))
        }

        QuestionDiagramSpec.BEARINGS_TWO_LEG_TRIANGLE -> {
          val pO = Offset(w * 0.16f, h * 0.72f)
          val pP = Offset(w * 0.34f, h * 0.24f)
          val pQ = Offset(w * 0.54f, h * 0.68f)

          // Parallel North reference lines at O and P
          drawLine(muted, Offset(pO.x, pO.y + 18f), Offset(pO.x, pO.y - 54f), strokeWidth = 1.6f, pathEffect = dashed)
          drawLine(muted, Offset(pP.x, pP.y + 40f), Offset(pP.x, pP.y - 26f), strokeWidth = 1.6f, pathEffect = dashed)

          // Navigation triangle O -> P -> Q -> O
          drawLine(primary, pO, pP, strokeWidth = 3.0f)
          drawLine(secondary, pP, pQ, strokeWidth = 3.0f)
          drawLine(errorColor, pO, pQ, strokeWidth = 2.6f, pathEffect = dashed)

          listOf(pO, pP, pQ).forEach { drawCircle(ink, 4f, it) }

          label("N↑", pO.x - 8f, pO.y - 68f, subStyle)
          label("N↑", pP.x - 8f, pP.y - 38f, subStyle)
          label("O", pO.x - 14f, pO.y + 4f, labelStyle)
          label("P (90°)", pP.x + 8f, pP.y - 6f, labelStyle.copy(color = secondary))
          label("Q", pQ.x + 6f, pQ.y + 2f, labelStyle)
          label("040°", pO.x + 3f, pO.y - 38f, subStyle.copy(color = primary))
          label("12 km", (pO.x + pP.x) / 2f - 36f, (pO.y + pP.y) / 2f - 6f, subStyle.copy(color = primary))
          label("16 km", (pP.x + pQ.x) / 2f + 6f, (pP.y + pQ.y) / 2f - 10f, subStyle.copy(color = secondary))

          val rx = w * 0.62f
          label("Leg 1: 12 km @ 040°", rx, h * 0.14f, labelStyle.copy(color = primary))
          label("Leg 2: 16 km @ 130°", rx, h * 0.34f, subStyle.copy(color = secondary))
          label("Back OP = 220° ⇒ 90°", rx, h * 0.54f, subStyle)
          label("Find OQ & Bearing = ?", rx, h * 0.74f, labelStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.COORDINATE_CIRCLE_TANGENT_LINE -> {
          // Coordinate axes x in [-4, 8], y in [-7, 5] mapped into left 58%
          val plotLeft = w * 0.06f
          val plotW = w * 0.52f
          val plotTop = h * 0.10f
          val plotH = h * 0.80f
          fun toPt(x: Float, y: Float): Offset =
            Offset(plotLeft + ((x + 4f) / 12f) * plotW, plotTop + ((5f - y) / 12f) * plotH)

          drawLine(muted, toPt(-4f, 0f), toPt(8f, 0f), strokeWidth = 1.6f)
          drawLine(muted, toPt(0f, -7f), toPt(0f, 5f), strokeWidth = 1.6f)

          val pC = toPt(2f, -1f)
          val pP = toPt(5f, 3f)
          val rPx = kotlin.math.hypot((pP.x - pC.x).toDouble(), (pP.y - pC.y).toDouble()).toFloat()

          drawCircle(primary.copy(alpha = 0.08f), radius = rPx, center = pC)
          drawCircle(primary, radius = rPx, center = pC, style = Stroke(2.4f))

          // Radius CP and Tangent 3x + 4y = 27 at P(5, 3) -> points (1, 6) & (9, 0) clipped to plot
          drawLine(secondary, pC, pP, strokeWidth = 2.6f, pathEffect = dashed)
          drawLine(errorColor, toPt(1.5f, 5.625f), toPt(7.8f, 0.9f), strokeWidth = 3.0f)

          // Perpendicular corner marker at P
          drawCircle(ink, 4.2f, pC)
          drawCircle(errorColor, 4.8f, pP)

          label("x", toPt(7.5f, 0f).x, toPt(7.5f, 0f).y + 2f, subStyle)
          label("y", toPt(0f, 4.8f).x + 4f, toPt(0f, 4.8f).y - 6f, subStyle)
          label("C(2,−1)", pC.x - 16f, pC.y + 6f, labelStyle.copy(color = primary))
          label("P(5,3)", pP.x + 6f, pP.y - 16f, labelStyle.copy(color = errorColor))
          label("90°", pP.x - 24f, pP.y - 4f, subStyle.copy(color = secondary))
          label("r=5", (pC.x + pP.x) / 2f - 22f, (pC.y + pP.y) / 2f - 8f, subStyle.copy(color = secondary))

          val rx = w * 0.62f
          label("Centre C(2, −1)", rx, h * 0.14f, labelStyle.copy(color = primary))
          label("Radius r = 5", rx, h * 0.34f, subStyle.copy(color = secondary))
          label("Touches P(5, 3)", rx, h * 0.54f, labelStyle.copy(color = errorColor))
          label("Find Tangent Eq. = ?", rx, h * 0.74f, labelStyle.copy(color = errorColor))
        }

        QuestionDiagramSpec.CALCULUS_AREA_TANGENT_CURVE -> {
          // Axes x in [-0.5, 4.5], y in [-0.5, 4.8] mapped into left 58%
          val plotLeft = w * 0.06f
          val plotW = w * 0.52f
          val plotTop = h * 0.08f
          val plotH = h * 0.84f
          fun toPt(x: Float, y: Float): Offset =
            Offset(plotLeft + ((x + 0.5f) / 5.0f) * plotW, plotTop + ((4.8f - y) / 5.3f) * plotH)

          drawLine(muted, toPt(-0.5f, 0f), toPt(4.4f, 0f), strokeWidth = 1.6f)
          drawLine(muted, toPt(0f, -0.5f), toPt(0f, 4.6f), strokeWidth = 1.6f)

          // Shaded region between upper parabola y = 4x - x^2 and lower line y = x on [0, 3]
          val shadePath =
            Path().apply {
              moveTo(toPt(0f, 0f).x, toPt(0f, 0f).y)
              for (step in 1..24) {
                val x = 3f * step / 24f
                val y = 4f * x - x * x
                val pt = toPt(x, y)
                lineTo(pt.x, pt.y)
              }
              lineTo(toPt(0f, 0f).x, toPt(0f, 0f).y)
              close()
            }
          drawPath(shadePath, primary.copy(alpha = 0.22f))

          // Parabola y = 4x - x^2 across [-0.2, 4.2]
          val curvePath =
            Path().apply {
              for (step in 0..44) {
                val x = -0.2f + 4.4f * (step / 44f)
                val y = 4f * x - x * x
                val pt = toPt(x, y)
                if (step == 0) moveTo(pt.x, pt.y) else lineTo(pt.x, pt.y)
              }
            }
          drawPath(curvePath, primary, style = Stroke(2.8f))

          // Straight line y = x
          drawLine(secondary, toPt(-0.3f, -0.3f), toPt(4.1f, 4.1f), strokeWidth = 2.4f)

          // Key intersections (0, 0), (3, 3) and vertex (2, 4)
          val p0 = toPt(0f, 0f)
          val p3 = toPt(3f, 3f)
          val pPeak = toPt(2f, 4f)
          drawCircle(ink, 4.2f, p0)
          drawCircle(errorColor, 4.8f, p3)
          drawCircle(primary, 4.0f, pPeak)

          label("x", toPt(4.25f, 0f).x, toPt(4.25f, 0f).y + 2f, subStyle)
          label("y", toPt(0f, 4.65f).x + 4f, toPt(0f, 4.65f).y - 4f, subStyle)
          label("(0,0)", p0.x + 2f, p0.y + 3f, subStyle)
          label("(3,3)", p3.x + 5f, p3.y - 12f, labelStyle.copy(color = errorColor))
          label("Peak(2,4)", pPeak.x - 22f, pPeak.y - 15f, subStyle.copy(color = primary))

          val rx = w * 0.62f
          label("Enclosed Area", rx, h * 0.14f, labelStyle.copy(color = primary))
          label("Upper: y = 4x − x²", rx, h * 0.34f, subStyle.copy(color = primary))
          label("Lower: y = x", rx, h * 0.54f, subStyle.copy(color = secondary))
          label("Bounds [0, 3]: Area = ?", rx, h * 0.74f, labelStyle.copy(color = errorColor))
        }
      }
    }
  }
}
