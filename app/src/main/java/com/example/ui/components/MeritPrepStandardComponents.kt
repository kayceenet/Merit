package com.example.ui.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ExpandLess
import androidx.compose.material.icons.filled.ExpandMore
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.SyllabusAlignment
import com.example.ui.theme.semanticColors

/**
 * Expandable JAMB & WAEC syllabus traceability card rendered at the top of verified
 * MeritPrep 2.0 lessons. Collapses neatly by default so narrow phone screens stay focused
 * while exposing full board objectives, overlap, and WAEC theory/practical scope on tap.
 */
@Composable
fun SyllabusAlignmentCard(
  lessonId: String,
  alignment: SyllabusAlignment,
  modifier: Modifier = Modifier,
) {
  var expanded by remember(lessonId) { mutableStateOf(false) }
  val semantics = MaterialTheme.semanticColors

  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(14.dp))
        .background(MaterialTheme.colorScheme.surface)
        .border(1.2.dp, semantics.success.copy(alpha = 0.55f), RoundedCornerShape(14.dp))
        .padding(14.dp),
    verticalArrangement = Arrangement.spacedBy(8.dp),
  ) {
    Row(
      modifier =
        Modifier.fillMaxWidth()
          .minimumInteractiveComponentSize()
          .clickable { expanded = !expanded }
          .testTag("syllabus_alignment_toggle"),
      horizontalArrangement = Arrangement.SpaceBetween,
      verticalAlignment = Alignment.CenterVertically,
    ) {
      Column(modifier = Modifier.weight(1f).padding(end = 8.dp), verticalArrangement = Arrangement.spacedBy(3.dp)) {
        Row(
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
          Icon(
            imageVector = Icons.Filled.Verified,
            contentDescription = "Verified syllabus alignment",
            tint = semantics.success,
            modifier = Modifier.size(16.dp),
          )
          Text(
            text = alignment.qualityStatus.uppercase(),
            style = MaterialTheme.typography.labelSmall,
            color = semantics.success,
            fontWeight = FontWeight.Bold,
          )
        }
        Text(
          text = "${alignment.jambSection} • ${alignment.waecSection}",
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
          fontWeight = FontWeight.SemiBold,
        )
      }
      Surface(
        color = semantics.successContainer,
        shape = RoundedCornerShape(99.dp),
      ) {
        Row(
          modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp),
          verticalAlignment = Alignment.CenterVertically,
          horizontalArrangement = Arrangement.spacedBy(3.dp),
        ) {
          Text(
            text = if (expanded) "Hide Map" else "Syllabus Map",
            style = MaterialTheme.typography.labelSmall,
            color = semantics.onSuccessContainer,
            fontWeight = FontWeight.Bold,
          )
          Icon(
            imageVector = if (expanded) Icons.Filled.ExpandLess else Icons.Filled.ExpandMore,
            contentDescription = if (expanded) "Collapse syllabus alignment" else "Expand syllabus alignment",
            tint = semantics.onSuccessContainer,
            modifier = Modifier.size(15.dp),
          )
        }
      }
    }

    AnimatedVisibility(visible = expanded) {
      Column(
        modifier = Modifier.fillMaxWidth().padding(top = 4.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp),
      ) {
        HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

        if (alignment.jambObjectives.isNotEmpty()) {
          ObjectiveBulletSection(
            heading = "JAMB UTME OBJECTIVES",
            items = alignment.jambObjectives,
            accentColor = MaterialTheme.colorScheme.primary,
          )
        }
        if (alignment.waecObjectives.isNotEmpty()) {
          ObjectiveBulletSection(
            heading = "WAEC WASSCE OBJECTIVES",
            items = alignment.waecObjectives,
            accentColor = MaterialTheme.colorScheme.secondary,
          )
        }

        Surface(
          color = MaterialTheme.colorScheme.background,
          shape = RoundedCornerShape(10.dp),
          modifier =
            Modifier.fillMaxWidth()
              .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp)),
        ) {
          Column(
            modifier = Modifier.padding(10.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp),
          ) {
            ScientificText(
              text = "Shared Core (JAMB & WAEC Overlap): ${alignment.overlapSummary}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurface,
            )
            ScientificText(
              text = "JAMB Objective Emphasis: ${alignment.jambSpecificFocus}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.primary,
            )
            ScientificText(
              text = "WAEC Theory Emphasis: ${alignment.waecSpecificFocus}",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.secondary,
            )
            if (alignment.waecPracticalFocus.isNotBlank()) {
              ScientificText(
                text = "WAEC Practical / Paper 3: ${alignment.waecPracticalFocus}",
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }

        if (alignment.sourceReferences.isNotEmpty()) {
          Column(verticalArrangement = Arrangement.spacedBy(3.dp)) {
            Text(
              text = "REFERENCE BASIS",
              style = MaterialTheme.typography.labelSmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant,
              fontWeight = FontWeight.Bold,
            )
            alignment.sourceReferences.forEach { ref ->
              Text(
                text = "• $ref",
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant,
              )
            }
          }
        }
      }
    }
  }
}

@Composable
private fun ObjectiveBulletSection(
  heading: String,
  items: List<String>,
  accentColor: androidx.compose.ui.graphics.Color,
) {
  Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
    Text(
      text = heading,
      style = MaterialTheme.typography.labelSmall,
      color = accentColor,
      fontWeight = FontWeight.Bold,
    )
    items.forEach { item ->
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("•", color = accentColor, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
        ScientificText(
          text = item,
          style = MaterialTheme.typography.bodySmall,
          color = MaterialTheme.colorScheme.onSurface,
        )
      }
    }
  }
}

/**
 * Displays per-option rationales explaining why the correct choice holds and why each
 * distractor is wrong. Scales cleanly at large font sizes without horizontal clipping.
 */
@Composable
fun OptionRationalesBreakdown(
  options: List<String>,
  correctIndex: Int,
  optionExplanations: List<String>,
  modifier: Modifier = Modifier,
  selectedIndex: Int? = null,
) {
  if (optionExplanations.size != options.size || optionExplanations.isEmpty()) return
  val semantics = MaterialTheme.semanticColors

  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(10.dp))
        .background(MaterialTheme.colorScheme.background)
        .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(10.dp))
        .padding(10.dp),
    verticalArrangement = Arrangement.spacedBy(6.dp),
  ) {
    Text(
      text = "WHY EACH OPTION IS RIGHT OR WRONG",
      style = MaterialTheme.typography.labelSmall,
      color = MaterialTheme.colorScheme.primary,
      fontWeight = FontWeight.Bold,
    )
    optionExplanations.forEachIndexed { idx, rationale ->
      val isRight = idx == correctIndex
      val isPickedWrong = selectedIndex != null && selectedIndex == idx && !isRight
      val tint =
        when {
          isRight -> semantics.success
          isPickedWrong -> MaterialTheme.colorScheme.error
          else -> MaterialTheme.colorScheme.onSurfaceVariant
        }
      Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
        verticalAlignment = Alignment.Top,
      ) {
        Icon(
          imageVector = if (isRight) Icons.Filled.CheckCircle else Icons.Filled.Cancel,
          contentDescription = if (isRight) "Correct option explanation" else "Incorrect option explanation",
          tint = tint,
          modifier = Modifier.padding(top = 2.dp).size(14.dp),
        )
        ScientificText(
          text = "${'A' + idx} (${if (isRight) "Correct" else "Incorrect"}): $rationale",
          style = MaterialTheme.typography.bodySmall,
          color = if (isRight || isPickedWrong) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
          fontWeight = if (isRight) FontWeight.SemiBold else FontWeight.Normal,
        )
      }
    }
  }
}

/**
 * Compact vertical list block for key classifications, exceptions, distinctions, or exam test angles.
 */
@Composable
fun StructuredConceptListCard(
  heading: String,
  items: List<String>,
  containerColor: androidx.compose.ui.graphics.Color,
  borderColor: androidx.compose.ui.graphics.Color,
  headingColor: androidx.compose.ui.graphics.Color,
  textColor: androidx.compose.ui.graphics.Color,
  modifier: Modifier = Modifier,
) {
  if (items.isEmpty()) return
  Column(
    modifier =
      modifier
        .fillMaxWidth()
        .clip(RoundedCornerShape(10.dp))
        .background(containerColor)
        .border(1.dp, borderColor, RoundedCornerShape(10.dp))
        .padding(10.dp),
    verticalArrangement = Arrangement.spacedBy(5.dp),
  ) {
    Text(
      text = heading,
      style = MaterialTheme.typography.labelSmall,
      color = headingColor,
      fontWeight = FontWeight.Bold,
    )
    items.forEach { line ->
      Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
        Text("•", color = headingColor, fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
        ScientificText(
          text = line,
          style = MaterialTheme.typography.bodySmall,
          color = textColor,
        )
      }
    }
  }
}
