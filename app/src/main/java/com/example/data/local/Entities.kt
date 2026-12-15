package com.example.data.local

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "level")
data class LevelEntity(
    @PrimaryKey @ColumnInfo(name = "lev_id") val levId: Int,
    @ColumnInfo(name = "lev_name") val levName: String
)

@Entity(
    tableName = "user",
    foreignKeys = [
        ForeignKey(
            entity = LevelEntity::class,
            parentColumns = ["lev_id"],
            childColumns = ["lev_id"],
            onDelete = ForeignKey.RESTRICT
        )
    ],
    indices = [Index("lev_id")]
)
data class UserEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "user_id") val userId: Int = 0,
    @ColumnInfo(name = "username") val username: String,
    @ColumnInfo(name = "birth_year") val birthYear: Int,
    @ColumnInfo(name = "birth_month") val birthMonth: Int,
    @ColumnInfo(name = "birth_day") val birthDay: Int,
    @ColumnInfo(name = "edu_lev") val eduLev: String,
    @ColumnInfo(name = "placement_quiz_score") val placementQuizScore: Int,
    @ColumnInfo(name = "role") val role: String = "student",
    @ColumnInfo(name = "previous_mastery") val previousMastery: Double? = null,
    @ColumnInfo(name = "last_assessed_at") val lastAssessedAt: Long? = null,
    @ColumnInfo(name = "lev_id") val levId: Int
)

@Entity(
    tableName = "progress",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["user_id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = LevelEntity::class,
            parentColumns = ["lev_id"],
            childColumns = ["lev_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("user_id"), Index("lev_id")]
)
data class ProgressEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "progress_id") val progressId: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "lev_id") val levId: Int,
    @ColumnInfo(name = "progress_percentage") val progressPercentage: Double,
    @ColumnInfo(name = "is_unlocked") val isUnlocked: Boolean
)

@Entity(tableName = "theme")
data class ThemeEntity(
    @PrimaryKey @ColumnInfo(name = "theme_id") val themeId: Int,
    @ColumnInfo(name = "theme_name") val themeName: String
)

@Entity(
    tableName = "topic",
    foreignKeys = [
        ForeignKey(
            entity = ThemeEntity::class,
            parentColumns = ["theme_id"],
            childColumns = ["theme_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = LevelEntity::class,
            parentColumns = ["lev_id"],
            childColumns = ["lev_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("theme_id"), Index("lev_id")]
)
data class TopicEntity(
    @PrimaryKey @ColumnInfo(name = "topic_id") val topicId: Int,
    @ColumnInfo(name = "theme_id") val themeId: Int,
    @ColumnInfo(name = "lev_id") val levId: Int,
    @ColumnInfo(name = "topic_title") val topicTitle: String,
    @ColumnInfo(name = "progress_credit") val progressCredit: Double,
    @ColumnInfo(name = "order_index") val orderIndex: Int,
    @ColumnInfo(name = "has_daily_words") val hasDailyWords: Boolean = true,
    @ColumnInfo(name = "is_unlocked") val isUnlocked: Boolean = false,
    @ColumnInfo(name = "is_completed") val isCompleted: Boolean = false
)

@Entity(
    tableName = "topic_content",
    foreignKeys = [
        ForeignKey(
            entity = TopicEntity::class,
            parentColumns = ["topic_id"],
            childColumns = ["topic_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("topic_id")]
)
data class TopicContentEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "content_id") val contentId: Int = 0,
    @ColumnInfo(name = "topic_id") val topicId: Int,
    @ColumnInfo(name = "content_type") val contentType: String, // "HEADER", "TEXT", "EXAMPLE"
    @ColumnInfo(name = "text_content") val textContent: String,
    @ColumnInfo(name = "order_index") val orderIndex: Int
)

@Entity(tableName = "weakness_tag")
data class WeaknessTagEntity(
    @PrimaryKey @ColumnInfo(name = "tag_id") val tagId: Int,
    @ColumnInfo(name = "tag_name") val tagName: String
)

@Entity(
    tableName = "attempt",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["user_id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = TopicEntity::class,
            parentColumns = ["topic_id"],
            childColumns = ["topic_id"],
            onDelete = ForeignKey.SET_NULL
        )
    ],
    indices = [Index("user_id"), Index("topic_id")]
)
data class AttemptEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "attempt_id") val attemptId: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "topic_id") val topicId: Int?,
    @ColumnInfo(name = "quiz_type") val quizType: String, // "PLACEMENT", "MILESTONE", "REMEDIAL"
    @ColumnInfo(name = "score") val score: Int,
    @ColumnInfo(name = "total_questions") val totalQuestions: Int,
    @ColumnInfo(name = "skipped_count") val skippedCount: Int = 0,
    @ColumnInfo(name = "status") val status: Boolean,
    @ColumnInfo(name = "attempted_at") val attemptedAt: Long
)

@Entity(
    tableName = "weakness",
    foreignKeys = [
        ForeignKey(
            entity = UserEntity::class,
            parentColumns = ["user_id"],
            childColumns = ["user_id"],
            onDelete = ForeignKey.CASCADE
        ),
        ForeignKey(
            entity = WeaknessTagEntity::class,
            parentColumns = ["tag_id"],
            childColumns = ["tag_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("user_id"), Index("tag_id")]
)
data class WeaknessEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "weakness_id") val weaknessId: Int = 0,
    @ColumnInfo(name = "user_id") val userId: Int,
    @ColumnInfo(name = "tag_id") val tagId: Int,
    @ColumnInfo(name = "weakness_content") val weaknessContent: String,
    @ColumnInfo(name = "is_mastered") val isMastered: Boolean = false,
    @ColumnInfo(name = "wrong_attempt") val wrongAttempt: Int = 1,
    @ColumnInfo(name = "correct_attempt") val correctAttempt: Int = 0
)

@Entity(
    tableName = "word_bank",
    foreignKeys = [
        ForeignKey(
            entity = LevelEntity::class,
            parentColumns = ["lev_id"],
            childColumns = ["lev_id"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("lev_id"), Index("topic_id")]
)
data class WordBankEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "word_id") val wordId: Int = 0,
    @ColumnInfo(name = "lev_id") val levId: Int,
    @ColumnInfo(name = "topic_id") val topicId: Int? = null,
    @ColumnInfo(name = "saved_date") val savedDate: String? = null,
    @ColumnInfo(name = "dictionary_form") val dictionaryForm: String,
    @ColumnInfo(name = "translation") val translation: String,
    @ColumnInfo(name = "meaning") val meaning: String,
    @ColumnInfo(name = "romanized") val romanized: String,
    @ColumnInfo(name = "part_of_speech") val partOfSpeech: String = "Word", // "Noun", "Verb", "Adjective", "Word"
    @ColumnInfo(name = "polite_form") val politeForm: String = "None",
    @ColumnInfo(name = "te_form") val teForm: String = "None",
    @ColumnInfo(name = "potential_form") val potentialForm: String = "None",
    @ColumnInfo(name = "negation_form") val negationForm: String = "None",
    @ColumnInfo(name = "potential_negation_form") val potentialNegationForm: String = "None",
    @ColumnInfo(name = "past_tense") val pastTense: String = "None",
    @ColumnInfo(name = "negation_pt") val negationPt: String = "None",
    @ColumnInfo(name = "adverbial") val adverbial: String = "None",
    @ColumnInfo(name = "example") val example: String
)

@Entity(tableName = "chat_message")
data class ChatMessageEntity(
    @PrimaryKey(autoGenerate = true) @ColumnInfo(name = "message_id") val messageId: Int = 0,
    @ColumnInfo(name = "is_user") val isUser: Boolean,
    @ColumnInfo(name = "content") val content: String,
    @ColumnInfo(name = "created_at") val createdAt: Long
)
