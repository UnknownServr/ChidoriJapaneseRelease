package com.example.data.ai

import android.util.Log
import com.google.ai.client.generativeai.GenerativeModel
import com.google.ai.client.generativeai.type.Schema
import com.google.ai.client.generativeai.type.content
import com.google.ai.client.generativeai.type.generationConfig
import com.example.BuildConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.withTimeout

class GeminiAPIService {

    companion object {
        private const val MODEL_NAME = "gemini-2.5-flash"
        private const val REQUEST_TIMEOUT_MS = 120_000L
    }

    suspend fun generateStructuredJson(
        systemPrompt: String,
        userPrompt: String,
        schema: Schema<*>
    ): Result<String> {
        return try {
            val model = GenerativeModel(
                modelName = MODEL_NAME,
                apiKey = BuildConfig.GEMINI_API_KEY,
                generationConfig = generationConfig {
                    temperature = 0.1f
                    responseMimeType = "application/json"
                    responseSchema = schema
                },
                systemInstruction = content { text(systemPrompt) }
            )
            val response = withTimeout(REQUEST_TIMEOUT_MS) {
                model.generateContent(userPrompt)
            }
            val text = response.text?.trim()
            if (text.isNullOrEmpty()) {
                Result.failure(IllegalStateException("Empty Gemini response"))
            } else {
                Result.success(text)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("GeminiAPIService", "Error calling generateStructuredJson: ${e.message}", e)
            Result.failure(e)
        }
    }

    suspend fun generateText(
        systemPrompt: String,
        userPrompt: String
    ): Result<String> {
        return try {
            val model = GenerativeModel(
                modelName = MODEL_NAME,
                apiKey = BuildConfig.GEMINI_API_KEY,
                generationConfig = generationConfig {
                    temperature = 0.6f
                },
                systemInstruction = content { text(systemPrompt) }
            )
            val response = withTimeout(REQUEST_TIMEOUT_MS) {
                model.generateContent(userPrompt)
            }
            val text = response.text?.trim()
            if (text.isNullOrEmpty()) {
                Result.failure(IllegalStateException("Empty Gemini response"))
            } else {
                Result.success(text)
            }
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e("GeminiAPIService", "Error calling generateText: ${e.message}", e)
            Result.failure(e)
        }
    }

    val quizSchema: Schema<*> by lazy {
        Schema.obj(
            "quiz",
            "Quiz response schema",
            Schema.arr(
                "questions",
                "List of questions",
                Schema.obj(
                    "question_item",
                    "A quiz question item",
                    Schema.int("question_number", "Question number"),
                    Schema.str("question_type", "Question type"),
                    Schema.str("skill_tag", "Skill tag"),
                    Schema.str("question_instruction", "Question instruction"),
                    Schema.str("question_stem", "Question stem"),
                    Schema.arr("options", "Options", Schema.str("option", "Option choice")),
                    Schema.int("correct_option_index", "Correct option index"),
                    Schema.str("explanation", "Explanation")
                )
            )
        )
    }

    val readingQuizSchema: Schema<*> by lazy {
        Schema.obj(
            "reading_quiz",
            "Reading quiz response schema",
            Schema.str("title", "Passage title in Japanese"),
            Schema.str("passage", "Reading paragraph passage in Japanese"),
            Schema.arr(
                "questions",
                "List of 8 reading comprehension questions",
                Schema.obj(
                    "question_item",
                    "A reading question item",
                    Schema.int("question_number", "Question number"),
                    Schema.str("question_type", "Question type"),
                    Schema.str("skill_tag", "Skill tag"),
                    Schema.str("question_instruction", "Question instruction"),
                    Schema.str("question_stem", "Question stem"),
                    Schema.arr("options", "Options", Schema.str("option", "Option choice")),
                    Schema.int("correct_option_index", "Correct option index"),
                    Schema.str("explanation", "Explanation")
                )
            )
        )
    }

    val dailyWordsSchema: Schema<*> by lazy {
        Schema.obj(
            "daily_words",
            "Daily words response schema",
            Schema.arr(
                "words",
                "List of words",
                Schema.obj(
                    "word_item",
                    "A daily word item",
                    Schema.str("dictionaryForm", "Dictionary form"),
                    Schema.str("translation", "Translation"),
                    Schema.str("meaning", "Meaning"),
                    Schema.str("romanized", "Romanized"),
                    Schema.str("partOfSpeech", "Part of speech"),
                    Schema.str("politeForm", "Polite form"),
                    Schema.str("teForm", "Te form"),
                    Schema.str("potentialForm", "Potential form"),
                    Schema.str("negationForm", "Negation form"),
                    Schema.str("potentialNegationForm", "Potential negation form"),
                    Schema.str("pastTense", "Past tense"),
                    Schema.str("negationPt", "Negation past"),
                    Schema.str("adverbial", "Adverbial"),
                    Schema.str("example", "Example")
                )
            )
        )
    }

    val placementDiagnosisSchema: Schema<*> by lazy {
        Schema.obj(
            "placement_diagnosis",
            "Placement diagnosis schema",
            Schema.arr("problems", "Problems", Schema.str("problem", "Problem description")),
            Schema.arr("tagNames", "Tag names", Schema.str("tag", "Tag name")),
            Schema.int("recommendedLevelId", "Recommended level id")
        )
    }
}
