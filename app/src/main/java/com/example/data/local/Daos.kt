package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

data class WeaknessWithTag(
    val weaknessId: Int,
    val userId: Int,
    val tagId: Int,
    val tagName: String,
    val weaknessContent: String,
    val isMastered: Boolean,
    val wrongAttempt: Int,
    val correctAttempt: Int
)

@Dao
interface UserDao {
    @Query("SELECT * FROM user LIMIT 1")
    fun observeUser(): Flow<UserEntity?>

    @Query("SELECT * FROM user LIMIT 1")
    suspend fun getUser(): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Update
    suspend fun updateUser(user: UserEntity)
}

@Dao
interface LevelDao {
    @Query("SELECT * FROM level ORDER BY lev_id ASC")
    fun observeAllLevels(): Flow<List<LevelEntity>>

    @Query("SELECT * FROM level ORDER BY lev_id ASC")
    suspend fun getAllLevels(): List<LevelEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(levels: List<LevelEntity>)
}

@Dao
interface ProgressDao {
    @Query("SELECT * FROM progress WHERE user_id = :userId ORDER BY lev_id ASC")
    fun observeProgress(userId: Int): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM progress WHERE user_id = :userId ORDER BY lev_id ASC")
    suspend fun getProgressForUser(userId: Int): List<ProgressEntity>

    @Query("SELECT * FROM progress WHERE user_id = :userId AND lev_id = :levId LIMIT 1")
    suspend fun getProgressForLevel(userId: Int, levId: Int): ProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<ProgressEntity>)

    @Update
    suspend fun updateProgress(progress: ProgressEntity)
}

@Dao
interface ThemeDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(themes: List<ThemeEntity>)

    @Query("SELECT COUNT(*) FROM theme")
    suspend fun count(): Int
}

@Dao
interface TopicDao {
    @Query("SELECT * FROM topic WHERE lev_id = :levId ORDER BY order_index ASC")
    fun observeTopicsByLevel(levId: Int): Flow<List<TopicEntity>>

    @Query("SELECT * FROM topic WHERE lev_id = :levId ORDER BY order_index ASC")
    suspend fun getTopicsByLevel(levId: Int): List<TopicEntity>

    @Query("SELECT * FROM topic WHERE topic_id = :topicId LIMIT 1")
    suspend fun getTopicById(topicId: Int): TopicEntity?

    @Query("SELECT * FROM topic ORDER BY lev_id ASC, order_index ASC")
    suspend fun getAllTopics(): List<TopicEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(topics: List<TopicEntity>)

    @Update
    suspend fun updateTopic(topic: TopicEntity)

    @Update
    suspend fun updateTopics(topics: List<TopicEntity>)
}

@Dao
interface TopicContentDao {
    @Query("SELECT * FROM topic_content WHERE topic_id = :topicId ORDER BY order_index ASC")
    suspend fun getContentsForTopic(topicId: Int): List<TopicContentEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(contents: List<TopicContentEntity>)

    @Query("SELECT COUNT(*) FROM topic_content")
    suspend fun count(): Int
}

@Dao
interface WeaknessTagDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(tags: List<WeaknessTagEntity>)

    @Query("SELECT * FROM weakness_tag ORDER BY tag_id ASC")
    suspend fun getAllTags(): List<WeaknessTagEntity>

    @Query("SELECT * FROM weakness_tag WHERE tag_name = :tagName LIMIT 1")
    suspend fun getByName(tagName: String): WeaknessTagEntity?
}

@Dao
interface AttemptDao {
    @Query("SELECT * FROM attempt WHERE user_id = :userId ORDER BY attempted_at DESC")
    fun observeAttempts(userId: Int): Flow<List<AttemptEntity>>

    @Query("SELECT * FROM attempt WHERE user_id = :userId ORDER BY attempted_at DESC")
    suspend fun getAttempts(userId: Int): List<AttemptEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAttempt(attempt: AttemptEntity): Long
}

@Dao
interface WeaknessDao {
    @Query(
        """
        SELECT w.weakness_id AS weaknessId,
               w.user_id AS userId,
               w.tag_id AS tagId,
               wt.tag_name AS tagName,
               w.weakness_content AS weaknessContent,
               w.is_mastered AS isMastered,
               w.wrong_attempt AS wrongAttempt,
               w.correct_attempt AS correctAttempt
        FROM weakness w
        INNER JOIN weakness_tag wt ON w.tag_id = wt.tag_id
        WHERE w.user_id = :userId
        ORDER BY w.is_mastered ASC, w.wrong_attempt DESC, w.weakness_id DESC
        """
    )
    fun observeWeaknessesWithTag(userId: Int): Flow<List<WeaknessWithTag>>

    @Query(
        """
        SELECT w.weakness_id AS weaknessId,
               w.user_id AS userId,
               w.tag_id AS tagId,
               wt.tag_name AS tagName,
               w.weakness_content AS weaknessContent,
               w.is_mastered AS isMastered,
               w.wrong_attempt AS wrongAttempt,
               w.correct_attempt AS correctAttempt
        FROM weakness w
        INNER JOIN weakness_tag wt ON w.tag_id = wt.tag_id
        WHERE w.user_id = :userId
        ORDER BY w.is_mastered ASC, w.wrong_attempt DESC, w.weakness_id DESC
        """
    )
    suspend fun getWeaknessesWithTag(userId: Int): List<WeaknessWithTag>

    @Query("SELECT * FROM weakness WHERE user_id = :userId AND tag_id = :tagId AND weakness_content = :content LIMIT 1")
    suspend fun findMatching(userId: Int, tagId: Int, content: String): WeaknessEntity?

    @Query("SELECT * FROM weakness WHERE user_id = :userId AND tag_id = :tagId LIMIT 1")
    suspend fun findByTag(userId: Int, tagId: Int): WeaknessEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeakness(weakness: WeaknessEntity): Long

    @Update
    suspend fun updateWeakness(weakness: WeaknessEntity)
}

@Dao
interface WordBankDao {
    @Query("SELECT * FROM word_bank ORDER BY lev_id ASC, word_id DESC")
    fun observeAllWords(): Flow<List<WordBankEntity>>

    @Query("SELECT * FROM word_bank ORDER BY lev_id ASC, word_id DESC")
    suspend fun getAllWords(): List<WordBankEntity>

    @Query("SELECT * FROM word_bank WHERE lev_id = :levId ORDER BY word_id DESC")
    suspend fun getWordsByLevel(levId: Int): List<WordBankEntity>

    @Query("SELECT * FROM word_bank WHERE topic_id = :topicId AND saved_date = :dateStr ORDER BY word_id DESC")
    suspend fun getDailyWordsForTopicAndDate(topicId: Int, dateStr: String): List<WordBankEntity>

    @Query("SELECT * FROM word_bank WHERE topic_id = :topicId ORDER BY word_id DESC LIMIT 5")
    suspend fun getWordsForTopic(topicId: Int): List<WordBankEntity>

    @Query("SELECT * FROM word_bank WHERE dictionary_form = :dictionaryForm LIMIT 1")
    suspend fun findByDictionaryForm(dictionaryForm: String): WordBankEntity?

    @Query("SELECT * FROM word_bank WHERE word_id = :wordId LIMIT 1")
    suspend fun getWordById(wordId: Int): WordBankEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWord(word: WordBankEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(words: List<WordBankEntity>)

    @Query("DELETE FROM word_bank WHERE word_id = :wordId")
    suspend fun deleteWord(wordId: Int)

    @Query("SELECT COUNT(*) FROM word_bank")
    suspend fun count(): Int
}

@Dao
interface ChatMessageDao {
    @Query("SELECT * FROM chat_message ORDER BY created_at ASC, message_id ASC")
    fun observeAllMessages(): Flow<List<ChatMessageEntity>>

    @Query("SELECT * FROM (SELECT * FROM chat_message ORDER BY created_at DESC, message_id DESC LIMIT 20) ORDER BY created_at ASC, message_id ASC")
    suspend fun getRecentMessagesAsc(): List<ChatMessageEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMessage(message: ChatMessageEntity): Long

    @Query("DELETE FROM chat_message")
    suspend fun clearAll()
}
