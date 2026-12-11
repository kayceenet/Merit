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
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.PracticalLabType
import com.example.ui.components.ScientificText
import com.example.ui.theme.semanticColors
import java.util.Locale
import kotlin.math.PI
import kotlin.math.abs
import kotlin.math.asin
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

@Composable
internal fun PhysicsLabDispatcher(lessonId: String, labType: PracticalLabType) {
  when (labType) {
    PracticalLabType.MEASUREMENT_VECTOR_LAB -> {
      if (lessonId == "phys_01_units") VernierMicrometerLab() else VectorParallelogramLab()
    }
    PracticalLabType.PROJECTILE_KINEMATICS -> ProjectileKinematicsLab()
    PracticalLabType.TORQUE_MACHINES_LAB -> {
      if (lessonId == "phys_05_work_machines") SimpleMachineEfficiencyLab() else MomentBalanceLab()
    }
    PracticalLabType.SHM_FLUIDS_LAB -> {
      if (lessonId == "phys_07_fluids_elasticity") ArchimedesBuoyancyLab() else PendulumShmLab()
    }
    PracticalLabType.THERMAL_EXPANSION_CALORIMETRY -> {
      if (lessonId == "phys_08_heat_expansion") LinearExpansionLab() else CalorimetryPhaseLab()
    }
    PracticalLabType.WAVE_OPTICS_BENCH -> {
      when (lessonId) {
        "phys_10_waves_sound" -> SoundHarmonicsPipeLab()
        else -> WaveOpticsBenchLab()
      }
    }
    PracticalLabType.ELECTROSTATIC_CAPACITOR_LAB -> CapacitorNetworkLab()
    PracticalLabType.OHMS_CIRCUIT -> OhmsCircuitLab()
    PracticalLabType.EM_TRANSFORMER_AC_LAB -> TransformerAcResonanceLab()
    PracticalLabType.QUANTUM_NUCLEAR_LAB -> {
      if (lessonId == "phys_16_nuclear") HalfLifeDecayLab() else PhotoelectricAndElectronicsLab()
    }
    else -> ProjectileKinematicsLab()
  }
}

@Composable
private fun VernierMicrometerLab() {
  MeasurementScaleLab()
}

@Composable
private fun VectorParallelogramLab() {
  VectorResolutionLab()
}

@Composable
private fun ProjectileKinematicsLab() {
  KinematicsProjectileLab()
}

@Composable
private fun MomentBalanceLab() {
  ForcesMomentumMomentsLab()
}

@Composable
private fun SimpleMachineEfficiencyLab() {
  WorkEnergyMachinesLab()
}

@Composable
private fun PendulumShmLab() {
  ShmCircularGravityLab()
}

@Composable
private fun ArchimedesBuoyancyLab() {
  FluidsElasticityLab()
}

@Composable
private fun LinearExpansionLab() {
  ThermalExpansionGasLab()
}

@Composable
private fun CalorimetryPhaseLab() {
  CalorimetryHeatTransferLab()
}

@Composable
private fun SoundHarmonicsPipeLab() {
  WavesAndSoundLab()
}

@Composable
private fun WaveOpticsBenchLab() {
  OpticsRayBenchLab()
}

@Composable
private fun CapacitorNetworkLab() {
  ElectrostaticsCapacitorLab()
}

@Composable
private fun OhmsCircuitLab() {
  CurrentCircuitsLab()
}

@Composable
private fun TransformerAcResonanceLab() {
  EmTransformerAcLab()
}

@Composable
private fun PhotoelectricAndElectronicsLab() {
  QuantumElectronicsLab()
}

@Composable
private fun HalfLifeDecayLab() {
  RadioactiveDecayNuclearLab()
}
