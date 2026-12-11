package com.example.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.swipeUp
import com.example.data.curriculum.CurriculumCatalog
import com.example.data.curriculum.PracticalLabType
import com.example.data.curriculum.VerifiedResourceCatalog
import com.example.ui.components.ConceptSectionAnimationCard
import com.example.ui.components.OptionRationalesBreakdown
import com.example.ui.components.SyllabusAlignmentCard
import com.example.ui.labs.GamifiedVirtualLab
import com.example.ui.labs.PracticalLabWorkspace
import com.example.ui.theme.MeritPrepTheme
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class GamifiedLabAndConceptUiTest {

  @get:Rule val composeTestRule = createComposeRule()

  @Test
  fun `practical lab switches between bench, gamified challenge, and verified external portals`() {
    val sampleLesson = CurriculumCatalog.tracks.first().allLessons.first()
    val resources = VerifiedResourceCatalog.forLesson(sampleLesson)

    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = sampleLesson.id,
            labType = PracticalLabType.PROJECTILE_KINEMATICS,
            labBrief = sampleLesson.labBrief,
            externalResources = resources,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("lab_mode_bench").assertIsDisplayed()
    composeTestRule.onNodeWithTag("lab_mode_gamified").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("gamified_lab_hint_toggle").assertIsDisplayed()

    composeTestRule.onNodeWithTag("lab_mode_external").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("external_resource_open_0").assertIsDisplayed()
  }

  @Test
  fun `gamified lab submits trial and reveals next round progression`() {
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(
          modifier =
            Modifier.testTag("gamified_scroll")
              .verticalScroll(rememberScrollState()),
        ) {
          GamifiedVirtualLab(
            lessonId = "phys_04_projectiles",
            labType = PracticalLabType.PROJECTILE_KINEMATICS,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("gamified_scroll").performTouchInput { swipeUp() }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("gamified_lab_submit").assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("gamified_scroll").performTouchInput { swipeUp() }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("gamified_lab_next").assertIsDisplayed()
  }

  @Test
  fun `concept section animation card renders without crash`() {
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        ConceptSectionAnimationCard(
          lessonId = "phys_01_units",
          sectionIndex = 0,
          heading = "Micrometer Screw Gauge & Vernier Caliper",
          labType = PracticalLabType.MEASUREMENT_VECTOR_LAB,
        )
      }
    }
    composeTestRule.waitForIdle()
  }

  @Test
  fun `interactive english lab board and venn concept schematic render cleanly`() {
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = "eng_14_stress_rhyme",
            labType = PracticalLabType.ORAL_ENGLISH_STRESS,
            labBrief = "Interactive phonology & word stress diagnostic studio",
            externalResources = emptyList(),
          )
          ConceptSectionAnimationCard(
            lessonId = "math_02_sets_logic",
            sectionIndex = 0,
            heading = "Venn Diagrams & Two-Set De Morgan Laws",
            labType = PracticalLabType.SETS_VENN_LAB,
          )
        }
      }
    }
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("lab_mode_bench").assertIsDisplayed()
  }

  @Test
  fun `syllabus alignment card expands on tap and option rationales breakdown renders clearly`() {
    val phys01 = CurriculumCatalog.lessonById("phys_01_units")!!
    val alignment = requireNotNull(phys01.syllabusAlignment)
    val firstDrill = phys01.concepts.first().microDrills.first()

    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          SyllabusAlignmentCard(lessonId = phys01.id, alignment = alignment)
          OptionRationalesBreakdown(
            options = firstDrill.options,
            correctIndex = firstDrill.correctIndex,
            optionExplanations = firstDrill.optionExplanations,
            selectedIndex = (firstDrill.correctIndex + 1) % firstDrill.options.size,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("WHY EACH OPTION IS RIGHT OR WRONG").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("syllabus_alignment_toggle").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithText("JAMB UTME OBJECTIVES").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithText("WAEC WASSCE OBJECTIVES").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `dual measurement scale lab switches between micrometer vernier and closed-jaw zero check`() {
    val phys01 = CurriculumCatalog.lessonById("phys_01_units")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys01.id,
            labType = PracticalLabType.MEASUREMENT_VECTOR_LAB,
            labBrief = phys01.labBrief,
            externalResources = emptyList(),
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("lab_mode_micrometer").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("micrometer_scale_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("lab_toggle_zero_check").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("micrometer_scale_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("lab_mode_vernier").performScrollTo().assertIsDisplayed().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vernier_scale_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("lab_toggle_zero_check").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vernier_scale_canvas").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode vector resolution lab switches parallelogram resolution and river crossing cleanly`() {
    val phys02 = CurriculumCatalog.lessonById("phys_02_vectors")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys02.id,
            labType = PracticalLabType.MEASUREMENT_VECTOR_LAB,
            labBrief = phys02.labBrief,
            externalResources = emptyList(),
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_mode_parallelogram").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vec_lab_parallelogram_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vec_lab_toggle_equilibrant").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_parallelogram_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("vec_lab_mode_resolve").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_resolve_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vec_lab_toggle_ref_axis").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_resolve_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("vec_lab_mode_river").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_river_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vec_lab_toggle_river_mode").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vec_lab_river_canvas").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode kinematics projectile lab switches projectile vt graph and cliff drop cleanly`() {
    val phys03 = CurriculumCatalog.lessonById("phys_03_kinematics")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys03.id,
            labType = PracticalLabType.PROJECTILE_KINEMATICS,
            labBrief = phys03.labBrief,
            externalResources = emptyList(),
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("kin_lab_mode_projectile").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("kin_lab_projectile_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("kin_lab_toggle_complement").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("kin_lab_projectile_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("kin_lab_mode_vt_graph").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("kin_lab_vt_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("kin_lab_mode_cliff").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("kin_lab_cliff_canvas").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode forces momentum moments lab switches rule collision and incline cleanly`() {
    val phys04 = CurriculumCatalog.lessonById("phys_04_newton_equilibrium")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys04.id,
            labType = PracticalLabType.TORQUE_MACHINES_LAB,
            labBrief = phys04.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.MOMENTS_BEAM_BALANCE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("force_lab_mode_moments").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("force_lab_moments_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("force_lab_toggle_rule_weight").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("force_lab_auto_balance").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("force_lab_moments_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("force_lab_mode_collision").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("force_lab_collision_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("force_lab_toggle_elastic").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("force_lab_collision_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("force_lab_mode_incline").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("force_lab_incline_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_moments_beam_balance").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode work energy machines lab switches pulley energy track and vr explorer cleanly`() {
    val phys05 = CurriculumCatalog.lessonById("phys_05_work_machines")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys05.id,
            labType = PracticalLabType.TORQUE_MACHINES_LAB,
            labBrief = phys05.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.PULLEY_INCLINE_MACHINE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_mode_pulley").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("mach_lab_pulley_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("mach_lab_toggle_block_wt").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_pulley_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("mach_lab_mode_energy").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_energy_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("mach_lab_toggle_smooth").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_energy_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("mach_lab_mode_vr").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_vr_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("mach_vr_screw_jack").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_vr_hydraulic").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("mach_lab_vr_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_pulley_incline_machine").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode shm circular gravity lab switches pendulum spring and orbit modes cleanly`() {
    val phys06 = CurriculumCatalog.lessonById("phys_06_shm_circular")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys06.id,
            labType = PracticalLabType.SHM_FLUIDS_LAB,
            labBrief = phys06.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.PENDULUM_SHM_ENERGY,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_mode_pendulum").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("shm_lab_pendulum_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("shm_lab_gravity_moon").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_pendulum_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("shm_lab_mode_spring").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_spring_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("shm_lab_toggle_damping").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_spring_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("shm_lab_mode_orbit").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_orbit_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("shm_lab_sub_vertical").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("shm_lab_orbit_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("shm_lab_sub_satellite").performScrollTo().performClick()
    composeTestRule.waitForIdle()

    composeTestRule.onNodeWithTag("question_diagram_pendulum_shm_energy").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode fluids elasticity lab switches buoyancy u-tube hydraulic and hooke springs cleanly`() {
    val phys07 = CurriculumCatalog.lessonById("phys_07_fluids_elasticity")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys07.id,
            labType = PracticalLabType.SHM_FLUIDS_LAB,
            labBrief = phys07.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.ARCHIMEDES_SPRING_BALANCE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_mode_buoyancy").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("fluid_lab_buoyancy_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("fluid_lab_liquid_mercury").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_buoyancy_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("fluid_lab_mode_pressure").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_pressure_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("fluid_lab_sub_hydraulic").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_pressure_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("fluid_lab_mode_elastic").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_elastic_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("fluid_lab_spring_series").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("fluid_lab_elastic_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_archimedes_spring_balance").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode thermal expansion gas lab switches expansion gas piston and scale water cleanly`() {
    val phys08 = CurriculumCatalog.lessonById("phys_08_heat_expansion")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys08.id,
            labType = PracticalLabType.THERMAL_EXPANSION_CALORIMETRY,
            labBrief = phys08.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.CHARLES_LAW_GRAPH,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("therm_lab_mode_expansion").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("therm_lab_expansion_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("therm_lab_toggle_bimetal").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("therm_lab_expansion_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("therm_lab_mode_gas").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("therm_lab_gas_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("therm_lab_law_charles").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("therm_lab_gas_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("therm_lab_mode_scale").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("therm_lab_scale_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_charles_law_graph").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode calorimetry heat transfer lab switches curve mixtures and conduction humidity cleanly`() {
    val phys09 = CurriculumCatalog.lessonById("phys_09_calorimetry_heat_transfer")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys09.id,
            labType = PracticalLabType.THERMAL_EXPANSION_CALORIMETRY,
            labBrief = phys09.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.HEATING_CURVE_LATENT,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_mode_curve").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cal_lab_curve_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cal_lab_pressure_high").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_curve_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cal_lab_mode_mixture").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_mixture_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cal_lab_toggle_calorimeter").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_mixture_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cal_lab_mode_transfer").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_transfer_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cal_lab_sub_humidity").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cal_lab_transfer_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_heating_curve_latent").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode waves and sound lab switches pipes sonometer beats and echo cleanly`() {
    val phys10 = CurriculumCatalog.lessonById("phys_10_waves_sound")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys10.id,
            labType = PracticalLabType.WAVE_OPTICS_BENCH,
            labBrief = phys10.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.STANDING_WAVE_PIPE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_mode_pipe").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("wave_lab_pipe_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("wave_lab_pipe_open").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("wave_lab_harmonic_2").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_pipe_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("wave_lab_mode_string").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_string_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("wave_lab_sub_beats").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_string_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("wave_lab_mode_echo").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_echo_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("wave_lab_toggle_echo").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("wave_lab_echo_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_standing_wave_pipe").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode optics ray bench lab switches lens snell tir and eye defect modes cleanly`() {
    val phys11 = CurriculumCatalog.lessonById("phys_11_optics_lenses")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys11.id,
            labType = PracticalLabType.WAVE_OPTICS_BENCH,
            labBrief = phys11.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.CONVEX_LENS_RAYS,
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.GLASS_PRISM_DEVIATION,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_mode_lens").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("opt_lab_lens_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("opt_lab_lens_concave").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_lens_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("opt_lab_mode_snell").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_snell_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("opt_lab_med_diamond").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("opt_lab_toggle_dir").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_snell_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("opt_lab_mode_eye").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_eye_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("opt_lab_eye_myopia").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("opt_lab_toggle_glasses").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_eye_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("opt_lab_eye_hyper").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("opt_lab_eye_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_convex_lens_rays").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("question_diagram_glass_prism_deviation").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode electrostatics capacitor lab switches network plates dielectric and coulomb modes cleanly`() {
    val phys12 = CurriculumCatalog.lessonById("phys_12_electrostatics_capacitors")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys12.id,
            labType = PracticalLabType.ELECTROSTATIC_CAPACITOR_LAB,
            labBrief = phys12.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.CAPACITOR_MIXED_NETWORK,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_mode_network").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cap_lab_network_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cap_lab_net_series").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_network_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cap_lab_mode_plates").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_plates_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cap_lab_diel_glass").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("cap_lab_toggle_battery").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_plates_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cap_lab_mode_coulomb").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_coulomb_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cap_lab_coul_dipole").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cap_lab_coulomb_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_capacitor_mixed_network").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode current circuits lab switches dc emf meters bridge and electrolysis kwh modes cleanly`() {
    val phys13 = CurriculumCatalog.lessonById("phys_13_circuits_emf")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys13.id,
            labType = PracticalLabType.OHMS_CIRCUIT,
            labBrief = phys13.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.CIRCUIT_INTERNAL_RESISTANCE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_mode_circuit").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("dc_lab_circuit_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("dc_lab_cfg_parallel").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_circuit_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("dc_lab_mode_meters").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_meters_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("dc_lab_sub_bridge").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_meters_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("dc_lab_mode_electrolysis").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_electrolysis_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("dc_lab_metal_ag").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("dc_lab_sub_kwh").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("dc_lab_electrolysis_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_circuit_internal_resistance").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode em transformer ac lab switches transformer rlc phasor and magnetic dip modes cleanly`() {
    val phys14 = CurriculumCatalog.lessonById("phys_14_em_ac")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys14.id,
            labType = PracticalLabType.EM_TRANSFORMER_AC_LAB,
            labBrief = phys14.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.RLC_SERIES_AC_CIRCUIT,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_mode_transformer").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("em_lab_transformer_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("em_lab_eff_80").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_transformer_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("em_lab_mode_rlc").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_rlc_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("em_lab_btn_resonate").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_rlc_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("em_lab_mode_magnet").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_magnet_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("em_lab_sub_earth").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("em_lab_earth_eq").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("em_lab_magnet_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_rlc_series_ac_circuit").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode quantum electronics lab switches photoelectric rectifier and logic gate modes cleanly`() {
    val phys15 = CurriculumCatalog.lessonById("phys_15_quantum_electronics")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys15.id,
            labType = PracticalLabType.QUANTUM_NUCLEAR_LAB,
            labBrief = phys15.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.PHOTOELECTRIC_THRESHOLD_GRAPH,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_mode_photoelectric").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qe_lab_photo_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qe_lab_metal_zn").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("qe_lab_toggle_intensity").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_photo_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("qe_lab_mode_rectifier").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_rectifier_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qe_lab_rect_full").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("qe_lab_toggle_cap").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_rectifier_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("qe_lab_mode_logic").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_logic_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qe_lab_gate_nand").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("qe_lab_in_a").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qe_lab_logic_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_photoelectric_threshold_graph").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode radioactive decay nuclear lab switches decay radiation and reactor modes cleanly`() {
    val phys16 = CurriculumCatalog.lessonById("phys_16_nuclear")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = phys16.id,
            labType = PracticalLabType.QUANTUM_NUCLEAR_LAB,
            labBrief = phys16.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.HALF_LIFE_DECAY_CURVE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_mode_decay").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nuc_lab_decay_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nuc_lab_n0_2").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("nuc_lab_toggle_bg").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_decay_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("nuc_lab_mode_radiation").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_radiation_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nuc_lab_rad_beta").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("nuc_lab_shield_al").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_radiation_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("nuc_lab_mode_energy").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_energy_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nuc_lab_rxn_fusion").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nuc_lab_energy_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_half_life_decay_curve").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode number bases modular lab switches convert ops and mod clock modes cleanly`() {
    val math01 = CurriculumCatalog.lessonById("math_01_bases_modular")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math01.id,
            labType = PracticalLabType.NUMBER_BASE_INDICES_LAB,
            labBrief = math01.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.MODULAR_CLOCK_CAYLEY_WHEEL,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_mode_convert").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nb_lab_convert_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nb_lab_base_16").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("nb_lab_toggle_frac").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_convert_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("nb_lab_mode_ops").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_ops_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nb_lab_op_add").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("nb_lab_op_base_2").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_ops_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("nb_lab_mode_mod").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_mod_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("nb_lab_mod_5").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("nb_lab_mod_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_modular_clock_cayley_wheel").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode indices logs surds lab switches indices logs and conjugate finance modes cleanly`() {
    val math02 = CurriculumCatalog.lessonById("math_02_indices_logs_surds")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math02.id,
            labType = PracticalLabType.NUMBER_BASE_INDICES_LAB,
            labBrief = math02.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.EXPONENTIAL_LOG_INVERSE_GRAPH,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_mode_indices").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ils_lab_indices_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ils_lab_base_16_81").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("ils_lab_toggle_neg").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_indices_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("ils_lab_mode_logs").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_logs_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ils_lab_log_0072").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_logs_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("ils_lab_mode_surds").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_surds_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ils_lab_surd_5").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("ils_lab_sub_finance").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ils_lab_surds_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_exponential_log_inverse_graph").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode sets venn functions lab switches 2-set 3-set and function modes cleanly`() {
    val math03 = CurriculumCatalog.lessonById("math_03_sets_venn_functions")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math03.id,
            labType = PracticalLabType.SETS_VENN_LAB,
            labBrief = math03.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.THREE_SET_VENN_DIAGRAM,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_mode_2set").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("svf_lab_2set_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("svf_lab_reg_demorgan").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("svf_lab_toggle_neither").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_2set_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("svf_lab_mode_3set").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_3set_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("svf_lab_3set_x2").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("svf_lab_3set_x6").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("svf_lab_3set_exact2").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_3set_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("svf_lab_mode_func").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_func_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("svf_lab_map_1tomany").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("svf_lab_func_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_three_set_venn_diagram").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode variation inequality lp lab switches curves sign chart and polygon cleanly`() {
    val math04 = CurriculumCatalog.lessonById("math_04_linear_variation_ineq")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math04.id,
            labType = PracticalLabType.ALGEBRA_VARIATION_LAB,
            labBrief = math04.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.LINEAR_PROGRAMMING_FEASIBLE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_mode_variation").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vi_lab_variation_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vi_lab_var_inverse").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("vi_lab_var_partial").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_variation_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("vi_lab_mode_inequality").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_inequality_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vi_lab_ineq_outside").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("vi_lab_ineq_modulus").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_inequality_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("vi_lab_mode_lp").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_lp_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("vi_lab_lp_vC").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("vi_lab_lp_obj").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("vi_lab_lp_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_linear_programming_feasible").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode quadratics polynomials lab switches parabola vieta and remainder modes cleanly`() {
    val math05 = CurriculumCatalog.lessonById("math_05_quadratics_polynomials")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math05.id,
            labType = PracticalLabType.QUADRATIC_TANGENT,
            labBrief = math05.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.PARABOLA_INTERSECTION_LINE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_mode_parabola").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qp_lab_parabola_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qp_lab_a_neg").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_parabola_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("qp_lab_mode_vieta").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_vieta_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qp_lab_vieta_eq2").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("qp_lab_tr_shift").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_vieta_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("qp_lab_mode_remainder").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_remainder_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("qp_lab_poly_2").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("qp_lab_remainder_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_parabola_intersection_line").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode sequences binary lab switches apgp bounce and cayley modes cleanly`() {
    val math06 = CurriculumCatalog.lessonById("math_06_sequences_binary")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math06.id,
            labType = PracticalLabType.SEQUENCE_MATRIX_LAB,
            labBrief = math06.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.GP_CONVERGENCE_AND_CAYLEY,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_mode_apgp").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("sb_lab_apgp_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("sb_lab_type_ap").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_apgp_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("sb_lab_mode_bounce").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_bounce_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("sb_lab_reb_60").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_bounce_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("sb_lab_mode_binary").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_binary_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("sb_lab_op_noncomm").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("sb_lab_binary_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_gp_convergence_and_cayley").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode matrices determinants lab switches inv cramer and transform modes cleanly`() {
    val math07 = CurriculumCatalog.lessonById("math_07_matrices_determinants")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math07.id,
            labType = PracticalLabType.SEQUENCE_MATRIX_LAB,
            labBrief = math07.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.MATRIX_AREA_TRANSFORMATION,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_mode_inv").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("md_lab_inv_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("md_lab_preset_sing").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_inv_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("md_lab_mode_cramer").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_cramer_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("md_lab_sys_parallel").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("md_lab_show_3x3").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_cramer_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("md_lab_mode_trans").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_trans_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("md_lab_tr_comp").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("md_lab_trans_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_matrix_area_transformation").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode polygons parallels lab switches transversal polygon and similarity modes cleanly`() {
    val math08 = CurriculumCatalog.lessonById("math_08_polygons_parallels")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math08.id,
            labType = PracticalLabType.POLYGON_CIRCLE_THEOREM_LAB,
            labBrief = math08.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.SIMILAR_TRIANGLE_PARALLEL_BASE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_mode_trans").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("pp_lab_trans_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("pp_lab_rel_coint").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_trans_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("pp_lab_mode_poly").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_poly_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("pp_lab_poly_n10").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_poly_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("pp_lab_mode_sim").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_sim_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("pp_lab_sim_3d").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("pp_lab_sim_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_similar_triangle_parallel_base").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode circle theorems loci lab switches center tangent and loci modes cleanly`() {
    val math09 = CurriculumCatalog.lessonById("math_09_circle_theorems_loci")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math09.id,
            labType = PracticalLabType.POLYGON_CIRCLE_THEOREM_LAB,
            labBrief = math09.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.ALTERNATE_SEGMENT_AND_SECANT,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_mode_center").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ctl_lab_center_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ctl_lab_lock_semi").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_center_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("ctl_lab_mode_tangent").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_tangent_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ctl_lab_sub_power").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_tangent_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("ctl_lab_mode_loci").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_loci_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("ctl_lab_locus_perp").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("ctl_lab_loci_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_alternate_segment_and_secant").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode mensuration 3d lab switches solids fold and earth modes cleanly`() {
    val math10 = CurriculumCatalog.lessonById("math_10_mensuration_3d")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math10.id,
            labType = PracticalLabType.MENSURATION_3D_LAB,
            labBrief = math10.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.FRUSTUM_BUCKET_SLANT,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_mode_solids").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("m3d_lab_solids_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("m3d_lab_solid_frustum").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("m3d_lab_toggle_open").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_solids_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("m3d_lab_mode_fold").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_fold_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("m3d_lab_preset_6810").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_fold_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("m3d_lab_mode_earth").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_earth_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("m3d_lab_earth_opp").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("m3d_lab_earth_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_frustum_bucket_slant").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode trig and bearings lab switches cast triangle and navigation modes cleanly`() {
    val math11 = CurriculumCatalog.lessonById("math_11_trig_bearings")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math11.id,
            labType = PracticalLabType.TRIG_BEARING_LAB,
            labBrief = math11.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.BEARINGS_TWO_LEG_TRIANGLE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_mode_cast").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("tb_lab_cast_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("tb_lab_preset_150").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_cast_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("tb_lab_mode_tri").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_tri_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("tb_lab_preset_obtuse").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_tri_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("tb_lab_mode_bear").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_bear_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("tb_lab_preset_right_bear").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("tb_lab_bear_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_bearings_two_leg_triangle").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode coordinate geometry lab switches bisector ratio and circle modes cleanly`() {
    val math12 = CurriculumCatalog.lessonById("math_12_coordinate_geometry")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math12.id,
            labType = PracticalLabType.COORDINATE_CALCULUS_LAB,
            labBrief = math12.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.COORDINATE_CIRCLE_TANGENT_LINE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_mode_line").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cg_lab_line_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cg_lab_preset_bisector").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_line_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cg_lab_mode_ratio").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_ratio_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cg_lab_preset_2to3").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_ratio_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("cg_lab_mode_circle").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_circle_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("cg_lab_preset_circle345").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("cg_lab_circle_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_coordinate_circle_tangent_line").performScrollTo().assertIsDisplayed()
  }

  @Test
  fun `three-mode calculus studio lab switches tangent optimization and kinematics modes cleanly`() {
    val math13 = CurriculumCatalog.lessonById("math_13_calculus")!!
    composeTestRule.setContent {
      MeritPrepTheme(darkTheme = false, dynamicColor = false) {
        Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
          PracticalLabWorkspace(
            lessonId = math13.id,
            labType = PracticalLabType.COORDINATE_CALCULUS_LAB,
            labBrief = math13.labBrief,
            externalResources = emptyList(),
          )
          com.example.ui.components.QuestionDiagramCard(
            spec = com.example.data.curriculum.QuestionDiagramSpec.CALCULUS_AREA_TANGENT_CURVE,
          )
        }
      }
    }

    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_mode_tangent").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("calc_lab_tangent_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("calc_lab_preset_parabola").performScrollTo().performClick()
    composeTestRule.onNodeWithTag("calc_lab_toggle_curve").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_tangent_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("calc_lab_mode_opt").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_opt_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("calc_lab_preset_max40").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_opt_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("calc_lab_mode_kin").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_kin_canvas").performScrollTo().assertIsDisplayed()
    composeTestRule.onNodeWithTag("calc_lab_preset_rest3").performScrollTo().performClick()
    composeTestRule.waitForIdle()
    composeTestRule.onNodeWithTag("calc_lab_kin_canvas").performScrollTo().assertIsDisplayed()

    composeTestRule.onNodeWithTag("question_diagram_calculus_area_tangent_curve").performScrollTo().assertIsDisplayed()
  }
}
