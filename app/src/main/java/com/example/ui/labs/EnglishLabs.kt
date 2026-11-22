package com.example.ui.labs

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.VolumeUp
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.curriculum.PracticalLabType
import com.example.ui.components.ScientificText
import com.example.ui.components.rememberLessonTtsController
import com.example.ui.theme.semanticColors

@Composable
internal fun EnglishLabDispatcher(lessonId: String, labType: PracticalLabType) {
  when (labType) {
    PracticalLabType.PARTS_CLAUSES_LAB -> ClausesFunctionsLab(lessonId)
    PracticalLabType.SYNTAX_LEXIS_STUDIO -> ConcordTagsConditionalsLab(lessonId)
    PracticalLabType.LEXIS_IDIOMS_REGISTER_LAB -> IdiomsRegistersLab(lessonId)
    PracticalLabType.PHONETICS_CONSONANTS_LAB -> IpaVowelsConsonantsLab(lessonId)
    PracticalLabType.ORAL_ENGLISH_STRESS -> StressEmphaticLab()
    PracticalLabType.COMPREHENSION_ESSAY_LAB -> SummaryEssayFormatLab()
    else -> StressEmphaticLab()
  }
}

private data class EnglishInteractiveDrill(
  val chipLabel: String,
  val promptTitle: String,
  val promptBody: String,
  val question: String,
  val options: List<String>,
  val correctIndex: Int,
  val explanation: String,
  val spokenSample: String? = null,
)

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun InteractiveEnglishDrillBoard(
  labKey: String,
  metricLabel: String,
  drills: List<EnglishInteractiveDrill>,
  enableAudio: Boolean = false,
) {
  var activeIdx by remember(labKey) { mutableIntStateOf(0) }
  val selections = remember(labKey) { mutableStateMapOf<Int, Int>() }
  val verifiedCount = drills.indices.count { i -> selections[i] == drills[i].correctIndex }
  val current = drills[activeIdx.coerceIn(0, drills.lastIndex)]
  val picked = selections[activeIdx]
  val isRight = picked == current.correctIndex
  val semantics = MaterialTheme.semanticColors
  val ttsController = if (enableAudio) rememberLessonTtsController() else null
  val ttsKey = "eng_lab_${labKey}_$activeIdx"
  val isSpeaking = ttsController != null && ttsController.isSpeaking && ttsController.activeUtteranceKey == ttsKey

  Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
    LabMetricBanner(
      listOf(
        metricLabel to current.chipLabel,
        "Verified" to "$verifiedCount / ${drills.size}",
        "Status" to if (picked == null) "Select verdict" else if (isRight) "Verified ✓" else "Retry rule",
      )
    )

    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      drills.forEachIndexed { idx, item ->
        val solved = selections[idx] == item.correctIndex
        FilterChip(
          selected = activeIdx == idx,
          onClick = { activeIdx = idx },
          label = { Text(if (solved) "✓ ${item.chipLabel}" else item.chipLabel) },
          modifier = Modifier.testTag("eng_drill_tab_${labKey}_$idx"),
        )
      }
    }

    Surface(
      color = MaterialTheme.colorScheme.surface,
      shape = RoundedCornerShape(12.dp),
      modifier =
        Modifier.fillMaxWidth()
          .clip(RoundedCornerShape(12.dp))
          .border(1.dp, MaterialTheme.colorScheme.outlineVariant, RoundedCornerShape(12.dp)),
    ) {
      Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(current.promptTitle, style = MaterialTheme.typography.labelLarge, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        ScientificText(current.promptBody, style = MaterialTheme.typography.bodyMedium)
        Text(current.question, style = MaterialTheme.typography.labelMedium, fontWeight = FontWeight.SemiBold, color = MaterialTheme.colorScheme.onSurfaceVariant)

        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          current.options.forEachIndexed { optIdx, label ->
            val selected = picked == optIdx
            FilterChip(
              selected = selected,
              onClick = { selections[activeIdx] = optIdx },
              label = { Text(label) },
              colors =
                FilterChipDefaults.filterChipColors(
                  selectedContainerColor =
                    if (optIdx == current.correctIndex) semantics.successContainer else MaterialTheme.colorScheme.errorContainer,
                  selectedLabelColor =
                    if (optIdx == current.correctIndex) semantics.onSuccessContainer else MaterialTheme.colorScheme.onErrorContainer,
                ),
              modifier = Modifier.minimumInteractiveComponentSize().testTag("eng_drill_opt_${labKey}_${activeIdx}_$optIdx"),
            )
          }
        }

        if (picked != null) {
          Row(
            modifier =
              Modifier.fillMaxWidth()
                .clip(RoundedCornerShape(8.dp))
                .background(if (isRight) semantics.successContainer else MaterialTheme.colorScheme.errorContainer)
                .padding(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp),
          ) {
            if (isRight) {
              Icon(Icons.Filled.CheckCircle, contentDescription = "Verified", tint = semantics.success, modifier = Modifier.size(18.dp))
            }
            ScientificText(
              text = if (isRight) current.explanation else "Check rule: ${current.explanation}",
              style = MaterialTheme.typography.bodySmall,
              color = if (isRight) semantics.onSuccessContainer else MaterialTheme.colorScheme.onErrorContainer,
            )
          }
        }
      }
    }

    if (enableAudio && ttsController != null && current.spokenSample != null) {
      Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
        OutlinedButton(
          onClick = { ttsController.toggleSpeak(ttsKey, current.spokenSample) },
          modifier = Modifier.weight(1f).minimumInteractiveComponentSize().testTag("eng_tts_button_$labKey"),
        ) {
          Icon(
            imageVector = if (isSpeaking) Icons.Filled.Stop else Icons.AutoMirrored.Filled.VolumeUp,
            contentDescription = "Pronounce English sample",
            modifier = Modifier.size(18.dp),
          )
          Spacer(Modifier.width(6.dp))
          Text(if (isSpeaking) "Stop Audio" else "Hear Pronunciation (${ttsController.speechRate}×)")
        }
        OutlinedButton(
          onClick = { ttsController.cycleSpeed() },
          modifier = Modifier.minimumInteractiveComponentSize(),
        ) {
          Text("${ttsController.speechRate}×")
        }
      }
    }
  }
}

@Composable
private fun ClausesFunctionsLab(lessonId: String) {
  val drills =
    when (lessonId) {
      "eng_01_parts_affixes" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Uncountables",
            promptTitle = "Quantifier Selection",
            promptBody = "Select the accurate phrase: \"The laboratory needs ___ equipment before the practical starts.\"",
            question = "Which quantifier agrees with 'equipment' & 'information'?",
            options = listOf("much equipment", "many equipments", "several equipment"),
            correctIndex = 0,
            explanation = "Equipment, information, furniture, and advice are uncountable: take 'much / little' and singular verbs.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Affix Shift",
            promptTitle = "Derivational Morphology",
            promptBody = "Transform the noun 'Nation' into a Verb and an Adverb using WAEC affixes.",
            question = "Which suffix produces the finite VERB form?",
            options = listOf("-tion (nation)", "-ize (nationalize)", "-ly (nationally)"),
            correctIndex = 1,
            explanation = "-ize / -ise forms verbs (nationalize); -ly typically forms adverbs; -tion forms nouns.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Distributives",
            promptTitle = "Each / Every Concord",
            promptBody = "\"Each candidate ___ required to submit one passport photograph.\"",
            question = "Pick the agreeing finite auxiliary.",
            options = listOf("are", "is", "were"),
            correctIndex = 1,
            explanation = "Distributive determiners 'each' and 'every' enforce singular verb concord ('is / has').",
          ),
        )
      "eng_03_sentences_modifiers" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Modifier Trap",
            promptTitle = "Dangling Participle Repair",
            promptBody = "\"Walking hurriedly to class, a speeding bicycle splashed Ada.\"",
            question = "What makes this sentence grammatically faulty in WAEC?",
            options = listOf(
              "The bicycle appears to be walking (dangling modifier)",
              "'Hurriedly' cannot modify 'walking'",
              "Past tense 'splashed' is invalid",
            ),
            correctIndex = 0,
            explanation = "Fix: \"Walking hurriedly to class, Ada was splashed by a speeding bicycle\" so the opener introduces Ada.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Comma Splice",
            promptTitle = "Clause Boundary Repair",
            promptBody = "Faulty draft: \"He studied diligently, he passed UTME.\"",
            question = "Select the grammatically sound revision.",
            options = listOf(
              "He studied diligently; therefore, he passed UTME.",
              "He studied diligently, therefore he passed.",
              "Studied diligently, he passed UTME.",
            ),
            correctIndex = 0,
            explanation = "Two independent clauses require a semicolon before a conjunctive adverb ('; therefore,') or a coordinating conjunction.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Sentence Type",
            promptTitle = "Compound vs Complex",
            promptBody = "\"Although the rain poured heavily, the athletes completed the relay.\"",
            question = "Classify the sentence structure.",
            options = listOf("Simple sentence", "Compound sentence", "Complex sentence (Main + Subordinate)"),
            correctIndex = 2,
            explanation = "'Although the rain poured heavily' is a subordinate adverbial clause attached to a single main clause → Complex.",
          ),
        )
      else ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Subject Clause",
            promptTitle = "Clause Class & Function",
            promptBody = "Inspect: \"WHAT SHE TOLD THE PANEL\" surprised every examiner.",
            question = "Identify the clause type and grammatical function.",
            options = listOf(
              "Noun Clause — Subject of verb 'surprised'",
              "Adjectival Clause — Qualifies 'panel'",
              "Adverbial Clause of Time",
            ),
            correctIndex = 0,
            explanation = "IT-substitution works cleanly ('IT surprised every examiner') before the verb → Noun Clause, Subject.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Relative Clause",
            promptTitle = "Modifier Clause Role",
            promptBody = "Inspect: The prefect \"WHO FOUND THE LOST SCRIPT\" was commended.",
            question = "What grammatical role does the quoted clause perform?",
            options = listOf(
              "Noun Clause — Object",
              "Adjectival Clause — Qualifies 'The prefect'",
              "Adverbial Clause of Manner",
            ),
            correctIndex = 1,
            explanation = "Introduced by 'who' directly modifying the antecedent noun phrase 'The prefect' → Adjectival Clause.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Purpose Clause",
            promptTitle = "Subordinate Adverbial",
            promptBody = "Inspect: We revised all evening \"SO THAT WE MIGHT PASS CLEANLY\".",
            question = "Identify its adverbial classification.",
            options = listOf(
              "Adverbial Clause of Purpose (modifies 'revised')",
              "Adverbial Clause of Concession",
              "Noun Clause — Complement",
            ),
            correctIndex = 0,
            explanation = "'So that... might' signals purpose and modifies the verb 'revised'.",
          ),
        )
    }
  InteractiveEnglishDrillBoard(labKey = "clauses_$lessonId", metricLabel = "Target Drill", drills = drills)
}

@Composable
private fun ConcordTagsConditionalsLab(lessonId: String) {
  val drills =
    when (lessonId) {
      "eng_04_tenses_conditionals" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Since / For",
            promptTitle = "Present Perfect Bridge",
            promptBody = "\"Dr. Bello ___ at this teaching hospital since 2019.\"",
            question = "Choose the standard WAEC tense matching 'since 2019'.",
            options = listOf("works", "has been working", "had work"),
            correctIndex = 1,
            explanation = "'Since + point in time' connects past start to the present using Present Perfect / Perfect Continuous.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Type 2 Unreal",
            promptTitle = "Hypothetical Second Conditional",
            promptBody = "\"If I ___ the Minister of Education, I would equip every science lab.\"",
            question = "Select the formal counterfactual verb.",
            options = listOf("were", "am", "would be"),
            correctIndex = 0,
            explanation = "Formal Type 2 subjunctive uses 'were' across all subjects ('If I were... I would...').",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Type 3 Inverted",
            promptTitle = "Past Unreal Inversion",
            promptBody = "\"___ the earlier train, we would not have missed the opening address.\"",
            question = "Pick the correct conditional inversion without 'if'.",
            options = listOf("If we caught", "Had we caught", "Were we caught"),
            correctIndex = 1,
            explanation = "'Had we caught' equals 'If we had caught' in Type 3 past unreal sentences paired with 'would have + V₃'.",
          ),
        )
      "eng_05_subjunctive_passive" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "High Time",
            promptTitle = "Unreal Past Idiom",
            promptBody = "\"It is high time the committee ___ its final report.\"",
            question = "Which verb tense follows 'It is high time...'?",
            options = listOf("submitted (Simple Past V₂)", "submits (Present)", "will submit"),
            correctIndex = 0,
            explanation = "'It is high time + Subject' demands Simple Past V₂ to signal overdue action.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Mandative",
            promptTitle = "Board Demand Subjunctive",
            promptBody = "\"The Senate insisted that the bursar ___ present at the audit.\"",
            question = "Select the mandative subjunctive bare infinitive.",
            options = listOf("be", "is", "was"),
            correctIndex = 0,
            explanation = "Verbs of insistence ('insist that', 'recommend that') take the bare base form 'be'.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Passive Voice",
            promptTitle = "Continuous Transformation",
            promptBody = "Active: \"Tunde is drafting the communiqué.\" → Passive:",
            question = "Pick the exact tense-preserving passive transform.",
            options = listOf(
              "The communiqué is drafted by Tunde.",
              "The communiqué is being drafted by Tunde.",
              "The communiqué was being drafted by Tunde.",
            ),
            correctIndex = 1,
            explanation = "Present Continuous Active ('is drafting') transforms strictly to 'is being drafted'.",
          ),
        )
      "eng_07_tags_punctuation" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Semi-Negative",
            promptTitle = "Polarity-Flip Question Tag",
            promptBody = "\"She hardly misses morning assembly, ___?\"",
            question = "Select the grammatically matched question tag.",
            options = listOf("doesn't she?", "does she?", "isn't it?"),
            correctIndex = 1,
            explanation = "'Hardly/seldom/scarcely/rarely' make the clause negative → require POSITIVE tag 'does she?'.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "'I am' Tag",
            promptTitle = "Irregular Positive First-Person Tag",
            promptBody = "\"I am scheduled to lead the science quiz, ___?\"",
            question = "Choose the standard tag for positive 'I am...'.",
            options = listOf("amn't I?", "aren't I?", "isn't I?"),
            correctIndex = 1,
            explanation = "Standard English uses contracted 'aren't I?' for positive statements starting with 'I am'.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Let's Tag",
            promptTitle = "Inclusive Proposal Tag",
            promptBody = "\"Let's verify every calculation carefully, ___?\"",
            question = "Match the mandatory question tag for 'Let's...'.",
            options = listOf("will you?", "shall we?", "don't we?"),
            correctIndex = 1,
            explanation = "'Let's' (let us) always takes 'shall we?', whereas imperatives ('Close the door') take 'will you?'.",
          ),
        )
      else ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Parenthetical",
            promptTitle = "As Well As Trap",
            promptBody = "\"The coach, as well as his two assistants, ___ travelling to Abuja.\"",
            question = "Choose the agreeing verb with parenthetical commas.",
            options = listOf("is", "are", "were"),
            correctIndex = 0,
            explanation = "Words inside ', as well as ...,' do not pluralize the singular head noun 'The coach'.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Neither/Nor",
            promptTitle = "Proximity Concord Rule",
            promptBody = "\"Neither the headmistress nor her prefects ___ informed in advance.\"",
            question = "Align the verb with the closer subject after 'nor'.",
            options = listOf("was", "were", "has been"),
            correctIndex = 1,
            explanation = "In 'neither... nor' constructions, the verb agrees with the nearer noun phrase ('her prefects' → plural 'were').",
          ),
          EnglishInteractiveDrill(
            chipLabel = "The Number",
            promptTitle = "'The Number' vs 'A Number'",
            promptBody = "\"The number of candidates applying this term ___ risen sharply.\"",
            question = "Select singular or plural auxiliary.",
            options = listOf("has", "have", "are"),
            correctIndex = 0,
            explanation = "'The number of...' refers to one single statistical figure (singular 'has'), unlike 'A number of students have...'.",
          ),
        )
    }
  InteractiveEnglishDrillBoard(labKey = "syntax_$lessonId", metricLabel = "Syntax Focus", drills = drills)
}

@Composable
private fun IdiomsRegistersLab(lessonId: String) {
  val drills =
    when (lessonId) {
      "eng_08_synonyms_antonyms" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Word Class",
            promptTitle = "Substitution Class Integrity",
            promptBody = "Prompt: \"The principal handled the dispute MAGNANIMOUSLY.\" Nearest in meaning:",
            question = "Notice the -ly adverb ending before picking!",
            options = listOf("generously", "generous", "generosity"),
            correctIndex = 0,
            explanation = "Replacement options must match both lexical sense AND grammatical part of speech (adverb → adverb).",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Antonym Precision",
            promptTitle = "Exact Opposite in Meaning",
            promptBody = "\"The speaker gave a CANDID assessment.\" Choose exact antonym:",
            question = "Pick the opposite of 'candid' (frank/honest).",
            options = listOf("evasive / insincere", "loud", "educated"),
            correctIndex = 0,
            explanation = "Candidates lose marks picking vague words; match the exact semantic axis (candid ↔ evasive/deceitful).",
          ),
        )
      "eng_10_prepositions_confusables" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Collocations",
            promptTitle = "Congratulate & Prefer",
            promptBody = "Identify the error-free WAEC sentence:",
            question = "Spot standard prepositions with 'congratulate' and 'comprise'.",
            options = listOf(
              "The panel congratulated Ada ON her prize; the exam comprises three papers.",
              "The panel congratulated Ada FOR her prize; the exam comprises of three papers.",
              "She prefers physics THAN chemistry.",
            ),
            correctIndex = 0,
            explanation = "Always say 'congratulate ON', 'prefer ... TO', and 'comprise' with ZERO 'of' (unlike 'consists OF').",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Confusables",
            promptTitle = "Stationary vs Stationery",
            promptBody = "\"The clerk ordered fresh office ___ while the delivery van remained ___ at the gate.\"",
            question = "Slot both homophones accurately.",
            options = listOf("stationery ... stationary", "stationary ... stationery", "stationery ... stationery"),
            correctIndex = 0,
            explanation = "Think E for Envelopes/paper (stationery) and A for At rest (stationary).",
          ),
        )
      "eng_11_registers_cloze" ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "Courtroom",
            promptTitle = "Judicial Cloze Slot",
            promptBody = "\"After closing submissions, the ___ delivered a unanimous ___, acquitting the defendant.\"",
            question = "Pair matching courtroom register vocabulary.",
            options = listOf("magistrate ... verdict", "teller ... dividend", "surgeon ... scalpel"),
            correctIndex = 0,
            explanation = "Legal trials feature plaintiff/defendant, arraign, magistrate/judge, and verdict.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Aviation",
            promptTitle = "Airport & Flight Register",
            promptBody = "\"Ground engineers rolled the Airbus out of the ___ onto the ___.\"",
            question = "Catch the WAEC spelling trap ('hangar' vs 'hanger')!",
            options = listOf("hangar ... tarmac", "hanger ... ledger", "dock ... cockpit"),
            correctIndex = 0,
            explanation = "Aircraft shelter is spelled HANGAR (-ar), whereas a clothes rack is a hanger (-er).",
          ),
        )
      else ->
        listOf(
          EnglishInteractiveDrill(
            chipLabel = "White Elephant",
            promptTitle = "Idiomatic Interpretation",
            promptBody = "\"The abandoned sports stadium has become a WHITE ELEPHANT.\"",
            question = "Select the true idiomatic meaning.",
            options = listOf(
              "A costly, burdensome project yielding little practical value",
              "A rare albino zoo attraction",
              "A unanimous clean victory",
            ),
            correctIndex = 0,
            explanation = "Reject literal word traps in JAMB/WAEC idioms: 'white elephant' = expensive, useless asset.",
          ),
          EnglishInteractiveDrill(
            chipLabel = "Call vs Put Off",
            promptTitle = "Phrasal Verb Contrast",
            promptBody = "\"Heavy thunderstorms forced organizers to ___ the match till Saturday.\"",
            question = "Choose 'postpone' rather than 'cancel permanently'.",
            options = listOf("put off", "call off", "put up with"),
            correctIndex = 0,
            explanation = "'Put off' = postpone to a later date; 'call off' = cancel entirely; 'put up with' = tolerate.",
          ),
        )
    }
  InteractiveEnglishDrillBoard(labKey = "lexis_$lessonId", metricLabel = "Lexis Drill", drills = drills)
}

@Composable
private fun IpaVowelsConsonantsLab(lessonId: String) {
  val drills =
    if (lessonId == "eng_13_consonants_silent") {
      listOf(
        EnglishInteractiveDrill(
          chipLabel = "-ed /t/",
          promptTitle = "Past-Tense -ed Assimilation",
          promptBody = "Target: 'washed' /wɒʃt/ ends with voiceless /ʃ/ before -ed.",
          question = "Which word shares the EXACT final /t/ pronunciation?",
          options = listOf("packed", "landed", "begged"),
          correctIndex = 0,
          explanation = "Voiceless finals (/p, k, f, s, ʃ, tʃ/) trigger /t/ ('packed'); voiced finals give /d/; /t, d/ add syllable /ɪd/.",
          spokenSample = "washed. packed. versus wanted and begged.",
        ),
        EnglishInteractiveDrill(
          chipLabel = "/θ/ vs /ð/",
          promptTitle = "Dental Fricative Pair",
          promptBody = "Target consonant: voiceless /θ/ in 'think / bath'.",
          question = "Pick the word with VOICED /ð/ instead of voiceless /θ/:",
          options = listOf("author", "breathe", "cloth"),
          correctIndex = 1,
          explanation = "'breathe' (verb, with final e) uses voiced /ð/ (mouth vibrates), whereas 'breath' (noun) uses /θ/.",
          spokenSample = "think, bath, author. Versus voiced: breathe, they, mother.",
        ),
        EnglishInteractiveDrill(
          chipLabel = "Silent Letters",
          promptTitle = "Zero-Sound Consonants",
          promptBody = "Inspect JAMB classic 'corps' (army unit) and 'subtle'.",
          question = "Which letters are completely silent in 'corps'?",
          options = listOf("p and s (pronounced /kɔː/)", "r only", "None — rhymes with corpse"),
          correctIndex = 0,
          explanation = "Military 'corps' drops both p and s cleanly (homophone with 'core'), while 'subtle' drops b.",
          spokenSample = "army corps sounds like core. subtle drops b. sword drops w.",
        ),
      )
    } else {
      listOf(
        EnglishInteractiveDrill(
          chipLabel = "/iː/ vs /ɪ/",
          promptTitle = "Spelling Trap Minimal Pair",
          promptBody = "Anchor vowel: long /iː/ as in 'seat / key'.",
          question = "Pick the word that matches long /iː/ rather than short /ɪ/:",
          options = listOf("women", "quay", "village"),
          correctIndex = 1,
          explanation = "'quay' is pronounced /kiː/ (same vowel as seat/police), whereas 'women' (/wɪmɪn/) & 'village' carry short /ɪ/.",
          spokenSample = "Long vowel: seat, key, quay, police. Short vowel: women, sit, village.",
        ),
        EnglishInteractiveDrill(
          chipLabel = "/ɜː/ Central",
          promptTitle = "'w+or' & French Loan Trap",
          promptBody = "Anchor vowel: central long /ɜː/ as in 'bird'.",
          question = "Identify the word containing /ɜː/ despite tricky spelling:",
          options = listOf("short", "work / colonel", "cord"),
          correctIndex = 1,
          explanation = "After 'w', 'or' shifts to /ɜː/ ('work, word, world'), and 'colonel' is pronounced /kɜːnl/.",
          spokenSample = "bird, work, word, colonel, earn.",
        ),
        EnglishInteractiveDrill(
          chipLabel = "/eɪ/ vs /eə/",
          promptTitle = "Diphthong Contrast",
          promptBody = "Anchor diphthong: /eɪ/ as in 'late / break'.",
          question = "Which word contains /eɪ/ (not /eə/ like 'bear')?",
          options = listOf("steak / gauge", "heir", "swear"),
          correctIndex = 0,
          explanation = "'steak' & 'great' break the ea rule into /eɪ/, while 'bear, wear, heir' hold /eə/.",
          spokenSample = "great, break, steak, gauge. Versus: air, heir, bear.",
        ),
      )
    }
  InteractiveEnglishDrillBoard(labKey = "ipa_$lessonId", metricLabel = "Phonetics Lab", drills = drills, enableAudio = true)
}

@Composable
private fun StressEmphaticLab() {
  val drills =
    listOf(
      EnglishInteractiveDrill(
        chipLabel = "Noun / Verb",
        promptTitle = "Two-Syllable Stress Shift",
        promptBody = "Compare: \"The customs officer will check our EX-port\" vs \"Nigeria will ex-PORT cocoa.\"",
        question = "Which syllable carries primary stress when used as a VERB?",
        options = listOf("1st syllable (EX-port)", "2nd syllable (ex-PORT)"),
        correctIndex = 1,
        explanation = "Disyllabic noun/verb twins (CON-duct/con-DUCT, OB-ject/ob-JECT, EX-port/ex-PORT) stress 1st for Noun, 2nd for Verb.",
        spokenSample = "Noun: EXport, CONduct. Verb: exPORT, conDUCT.",
      ),
      EnglishInteractiveDrill(
        chipLabel = "-tion / -ic",
        promptTitle = "Penultimate Suffix Anchor",
        promptBody = "Test syllable count on 'pho-to-GRAPH-ic' and 're-con-ci-li-A-tion'.",
        question = "Select the correct stress placement for 'de-mo-CRAT-ic'.",
        options = listOf("DE-mo-crat-ic", "de-MO-crat-ic", "de-mo-CRAT-ic"),
        correctIndex = 2,
        explanation = "-ic and -tion/-sion suffixes always pull primary stress onto the syllable directly preceding the suffix.",
        spokenSample = "photographic. democratic. reconciliation.",
      ),
      EnglishInteractiveDrill(
        chipLabel = "-phy / -ty",
        promptTitle = "Antepenultimate (3rd From End)",
        promptBody = "Inspect nouns ending in -gy, -phy, -ty, -cy: 'bi-O-lo-gy', 'u-ni-VER-si-ty'.",
        question = "Which pattern correctly stresses 'de-MO-cra-cy'?",
        options = listOf("DE-mo-cra-cy", "de-MO-cra-cy", "de-mo-CRA-cy"),
        correctIndex = 1,
        explanation = "Count backward 3 syllables from the end (-cy → cra → MO): de-MO-cra-cy.",
        spokenSample = "biology. democracy. university. photography.",
      ),
      EnglishInteractiveDrill(
        chipLabel = "Emphatic",
        promptTitle = "JAMB Sentence Contrast Question",
        promptBody = "Statement: \"Ada bought a NEW textbook yesterday.\"",
        question = "Pick the exact question whose answer emphasizes NEW:",
        options = listOf(
          "Did Ada buy an OLD textbook yesterday?",
          "Did Bisi buy a new textbook yesterday?",
          "Did Ada sell a new textbook?",
        ),
        correctIndex = 0,
        explanation = "The matching JAMB question leaves every word unchanged EXCEPT contradicting ONLY the stressed CAPS word.",
        spokenSample = "Ada bought a NEW textbook yesterday. Question: Did Ada buy an OLD textbook yesterday?",
      ),
    )
  InteractiveEnglishDrillBoard(labKey = "stress", metricLabel = "Stress Rule", drills = drills, enableAudio = true)
}

@Composable
private fun SummaryEssayFormatLab() {
  val drills =
    listOf(
      EnglishInteractiveDrill(
        chipLabel = "Summary Rule",
        promptTitle = "Paraphrase vs Verbatim Lifting",
        promptBody = "Original: \"Unchecked bush burning strips pastureland of topsoil microbes.\"\nCompare candidate answers for ONE sentence.",
        question = "Which answer earns FULL WAEC summary marks without lifting penalty?",
        options = listOf(
          "Uncontrolled fires destroy beneficial organisms in farmland soil.",
          "Strips pastureland of topsoil microbes.",
          "Unchecked bush burning strips pastureland and topsoil microbes.",
        ),
        correctIndex = 0,
        explanation = "Full marks require a complete grammatical sentence phrased in your own clear words (no verbless fragments, no copied chunks).",
      ),
      EnglishInteractiveDrill(
        chipLabel = "Formal Letter",
        promptTitle = "Two-Address & Sign-Off Rule",
        promptBody = "Writing an official petition to the Honourable Commissioner for Health.",
        question = "Select the ONLY compliant WAEC salutation and closing combination.",
        options = listOf(
          "'Dear Sir/Madam,' + Heading + 'Yours faithfully,' + Signature + Full Name",
          "'Dear Commissioner,' + 'Yours sincerely,' + First Name",
          "'Yours faithfully,' (only first name)",
        ),
        correctIndex = 0,
        explanation = "WAEC formal scripts deduct marks if recipient address, formal heading, signature, or surname is omitted.",
      ),
      EnglishInteractiveDrill(
        chipLabel = "Informal Letter",
        promptTitle = "Single-Address Friendly Format",
        promptBody = "Writing to your elder cousin living in Kano about your WASSCE plans.",
        question = "Which closing adheres strictly to WAEC informal letter standards?",
        options = listOf(
          "Writer's Address ONLY + 'Dear Kemi,' + 'Yours sincerely,' + First Name",
          "2 Addresses + 'Yours faithfully,' + Signature + Surname",
          "Centered Title Heading in ALL CAPS",
        ),
        correctIndex = 0,
        explanation = "Informal letters skip recipient address, title headings, signatures, and surnames—keep 'Yours sincerely,' + first name.",
      ),
    )
  InteractiveEnglishDrillBoard(labKey = "essay", metricLabel = "WAEC Format", drills = drills)
}
