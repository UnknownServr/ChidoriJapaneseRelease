package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock

@Database(
    entities = [
        LevelEntity::class,
        UserEntity::class,
        ProgressEntity::class,
        ThemeEntity::class,
        TopicEntity::class,
        TopicContentEntity::class,
        WeaknessTagEntity::class,
        AttemptEntity::class,
        WeaknessEntity::class,
        WordBankEntity::class,
        ChatMessageEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun levelDao(): LevelDao
    abstract fun progressDao(): ProgressDao
    abstract fun themeDao(): ThemeDao
    abstract fun topicDao(): TopicDao
    abstract fun topicContentDao(): TopicContentDao
    abstract fun weaknessTagDao(): WeaknessTagDao
    abstract fun attemptDao(): AttemptDao
    abstract fun weaknessDao(): WeaknessDao
    abstract fun wordBankDao(): WordBankDao
    abstract fun chatMessageDao(): ChatMessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null
        private val seedMutex = Mutex()

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "chidori_japanese.db"
                ).fallbackToDestructiveMigration(true)
                 .build().also { INSTANCE = it }
            }
        }

        suspend fun ensureSeeded(db: AppDatabase) {
            seedMutex.withLock {
                if (db.themeDao().count() > 0) return

                db.levelDao().insertAll(CurriculumTaxonomy.levels)
                db.themeDao().insertAll(CurriculumTaxonomy.themes)
                db.weaknessTagDao().insertAll(CurriculumTaxonomy.weaknessTags)

                val allSeeds = CurriculumN5Data.topics + CurriculumN4Data.topics + CurriculumN3Data.topics
                val n5Size = CurriculumN5Data.topics.size
                val n4Size = CurriculumN4Data.topics.size
                val n3Size = CurriculumN3Data.topics.size

                val topicEntities = allSeeds.map { seed ->
                    val credit = when (seed.levId) {
                        1 -> 100.0 / n5Size
                        2 -> 100.0 / n4Size
                        else -> 100.0 / n3Size
                    }
                    TopicEntity(
                        topicId = seed.topicId,
                        themeId = seed.themeId,
                        levId = seed.levId,
                        topicTitle = seed.title,
                        progressCredit = credit,
                        orderIndex = seed.orderIndex,
                        hasDailyWords = seed.hasDailyWords,
                        isUnlocked = seed.orderIndex == 1 && seed.levId == 1,
                        isCompleted = false
                    )
                }
                db.topicDao().insertAll(topicEntities)

                val contentEntities = allSeeds.flatMap { seed ->
                    seed.contents.mapIndexed { idx, block ->
                        TopicContentEntity(
                            topicId = seed.topicId,
                            contentType = block.type,
                            textContent = block.text,
                            orderIndex = idx + 1
                        )
                    }
                }
                db.topicContentDao().insertAll(contentEntities)

                if (db.wordBankDao().count() == 0) {
                    db.wordBankDao().insertAll(WordBankSeedData.initialWords)
                }
            }
        }
    }
}
