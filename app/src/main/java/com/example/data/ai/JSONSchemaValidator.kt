package com.example.data.ai

import com.squareup.moshi.Moshi
import com.squareup.moshi.Types
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

object JSONSchemaValidator {

    private val moshi: Moshi by lazy {
        Moshi.Builder().addLast(KotlinJsonAdapterFactory()).build()
    }

    private val mapAdapter by lazy {
        val type = Types.newParameterizedType(Map::class.java, String::class.java, Any::class.java)
        moshi.adapter<Map<String, Any?>>(type)
    }

    fun stripMarkdownFences(raw: String): String {
        val trimmed = raw.trim()
        if (!trimmed.startsWith("```")) return trimmed
        val firstNewLine = trimmed.indexOf('\n')
        val body = if (firstNewLine != -1) trimmed.substring(firstNewLine + 1) else trimmed.removePrefix("```")
        return body.removeSuffix("```").trim()
    }

    @Suppress("UNCHECKED_CAST")
    fun validateAndParseQuiz(rawJson: String): List<QuizQuestion>? {
        return try {
            val cleaned = stripMarkdownFences(rawJson)
            val root = mapAdapter.fromJson(cleaned) ?: return null
            val array = root["questions"] as? List<*> ?: return null
            if (array.isEmpty()) return null

            val list = mutableListOf<QuizQuestion>()
            array.forEachIndexed { i, item ->
                val obj = item as? Map<*, *> ?: return@forEachIndexed
                val qTypeRaw = (obj["question_type"] as? String)?.trim() ?: (obj["type"] as? String)?.trim().orEmpty()
                val qInstruction = (obj["question_instruction"] as? String)?.trim().orEmpty()
                val qStem = (obj["question_stem"] as? String)?.trim().orEmpty()
                val legacyQuestion = (obj["question"] as? String)?.trim().orEmpty()
                val legacyPassage = (obj["passage"] as? String)?.trim()

                val questionText = when {
                    qInstruction.isNotEmpty() && qStem.isNotEmpty() -> "$qInstruction\n\n$qStem"
                    qInstruction.isNotEmpty() -> qInstruction
                    qStem.isNotEmpty() -> qStem
                    else -> legacyQuestion.ifEmpty { "Question ${i + 1}" }
                }

                val passageText = if (qTypeRaw.equals("READING_COMPREHENSION", ignoreCase = true) || qTypeRaw.equals("Reading", ignoreCase = true)) {
                    qStem.ifEmpty { legacyPassage }
                } else {
                    legacyPassage
                }

                val type = when {
                    qTypeRaw.equals("FILL_IN_THE_BLANK", ignoreCase = true) || qTypeRaw.equals("FILL_IN_THE_BLANKS", ignoreCase = true) -> "Fill in the Blanks"
                    qTypeRaw.equals("GRAMMAR_CHECKING", ignoreCase = true) -> "Grammar Checking"
                    qTypeRaw.equals("READING_COMPREHENSION", ignoreCase = true) -> "Reading"
                    else -> qTypeRaw.ifEmpty { "Multiple Choices" }
                }

                val optionsRaw = obj["options"] as? List<*> ?: return@forEachIndexed
                val opts = optionsRaw.map { (it as? String)?.trim().orEmpty() }.filter { it.isNotEmpty() }
                if (opts.size < 4) return@forEachIndexed
                val options = opts.take(4)

                val correctIndex = ((obj["correct_option_index"] as? Number) ?: (obj["correctIndex"] as? Number))?.toInt()?.coerceIn(0, 3) ?: 0
                val explanation = (obj["explanation"] as? String)?.trim().orEmpty().ifEmpty { "Refer to the TRY! Japanese and JLPT curriculum." }
                val weaknessTag = (obj["skill_tag"] as? String)?.trim() ?: (obj["weaknessTag"] as? String)?.trim().orEmpty().ifEmpty { "GRAMMAR" }

                list += QuizQuestion(
                    id = i + 1,
                    type = type,
                    question = questionText,
                    passage = passageText,
                    options = options,
                    correctIndex = correctIndex,
                    explanation = explanation,
                    weaknessTag = weaknessTag.ifEmpty { "GRAMMAR" }
                )
            }
            if (list.isEmpty()) null else list
        } catch (_: Exception) {
            null
        }
    }

    fun validateAndParseDailyWords(rawJson: String): List<DailyWordDto>? {
        return try {
            val cleaned = stripMarkdownFences(rawJson)
            val root = mapAdapter.fromJson(cleaned) ?: return null
            val array = root["words"] as? List<*> ?: return null
            if (array.isEmpty()) return null

            val list = mutableListOf<DailyWordDto>()
            array.forEach { item ->
                val obj = item as? Map<*, *> ?: return null
                val dict = (obj["dictionaryForm"] as? String)?.trim().orEmpty()
                val trans = (obj["translation"] as? String)?.trim().orEmpty()
                val meaning = (obj["meaning"] as? String)?.trim().orEmpty()
                val romanized = (obj["romanized"] as? String)?.trim().orEmpty()
                val pos = (obj["partOfSpeech"] as? String)?.trim().orEmpty().ifEmpty { "Word" }
                val example = (obj["example"] as? String)?.trim().orEmpty()
                if (dict.isEmpty() || trans.isEmpty() || romanized.isEmpty()) return null

                fun optForm(key: String): String =
                    (obj[key] as? String)?.trim()?.ifEmpty { "None" } ?: "None"

                list += DailyWordDto(
                    dictionaryForm = dict,
                    translation = trans,
                    meaning = meaning.ifEmpty { trans },
                    romanized = romanized,
                    partOfSpeech = pos,
                    politeForm = optForm("politeForm"),
                    teForm = optForm("teForm"),
                    potentialForm = optForm("potentialForm"),
                    negationForm = optForm("negationForm"),
                    potentialNegationForm = optForm("potentialNegationForm"),
                    pastTense = optForm("pastTense"),
                    negationPt = optForm("negationPt"),
                    adverbial = optForm("adverbial"),
                    example = example.ifEmpty { dict }
                )
            }
            list
        } catch (_: Exception) {
            null
        }
    }

    fun validateAndParsePlacementDiagnosis(
        rawJson: String,
        fallbackLevelId: Int
    ): PlacementDiagnosisResult? {
        return try {
            val cleaned = stripMarkdownFences(rawJson)
            val root = mapAdapter.fromJson(cleaned) ?: return null
            val probsRaw = root["problems"] as? List<*> ?: return null
            val tagsRaw = root["tagNames"] as? List<*>
            val levelId = ((root["recommendedLevelId"] as? Number)?.toInt() ?: fallbackLevelId).coerceIn(1, 3)

            val problems = probsRaw.mapNotNull { (it as? String)?.trim()?.takeIf { s -> s.isNotEmpty() } }
            val tags = tagsRaw?.mapNotNull { (it as? String)?.trim()?.takeIf { s -> s.isNotEmpty() } } ?: emptyList()

            if (problems.isEmpty()) return null
            PlacementDiagnosisResult(
                problems = problems,
                tagNames = tags,
                recommendedLevelId = levelId
            )
        } catch (_: Exception) {
            null
        }
    }

    fun validateAndParseReadingQuiz(rawJson: String): ReadingPassageQuiz? {
        return try {
            val cleaned = stripMarkdownFences(rawJson)
            val root = mapAdapter.fromJson(cleaned) ?: return null
            val title = (root["title"] as? String)?.trim().orEmpty().ifEmpty { "私の一日" }
            val passage = (root["passage"] as? String)?.trim().orEmpty()
            if (passage.isEmpty()) return null

            val questions = validateAndParseQuiz(rawJson) ?: return null
            if (questions.isEmpty()) return null
            ReadingPassageQuiz(title = title, passage = passage, questions = questions.take(8))
        } catch (_: Exception) {
            null
        }
    }
}
