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
}
