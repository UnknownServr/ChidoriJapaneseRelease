package com.example.data.local

data class PlacementQuestionItem(
    val index: Int,
    val levelLabel: String,
    val typeLabel: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val weaknessTag: String,
    val explanation: String
)

object CurriculumTaxonomy {
    val levels = listOf(
        LevelEntity(1, "JLPT N5"),
        LevelEntity(2, "JLPT N4"),
        LevelEntity(3, "JLPT N3")
    )

    val themes = listOf(
        ThemeEntity(1, "Kana & Writing Foundations"),
        ThemeEntity(2, "JLPT N5 Grammar & Core Expressions"),
        ThemeEntity(3, "JLPT N4 Intermediate Grammar"),
        ThemeEntity(4, "JLPT N3 Pre-Advanced Grammar")
    )

    val weaknessTags = listOf(
        WeaknessTagEntity(1, "N5_KANA"),
        WeaknessTagEntity(2, "N5_KANJI"),
        WeaknessTagEntity(3, "N5_PARTICLES"),
        WeaknessTagEntity(4, "N5_VERB_TE_FORM"),
        WeaknessTagEntity(5, "N5_VERB_CONJUGATION"),
        WeaknessTagEntity(6, "N5_ADJECTIVES"),
        WeaknessTagEntity(7, "N4_POTENTIAL_FORM"),
        WeaknessTagEntity(8, "N4_PASSIVE_CAUSATIVE"),
        WeaknessTagEntity(9, "N4_CONDITIONALS"),
        WeaknessTagEntity(10, "N4_GIVING_RECEIVING"),
        WeaknessTagEntity(11, "N3_KEIGO"),
        WeaknessTagEntity(12, "N3_MODAL_AUXILIARIES"),
        WeaknessTagEntity(13, "N3_CONNECTORS"),
        WeaknessTagEntity(14, "VOCABULARY"),
        WeaknessTagEntity(15, "READING_COMPREHENSION")
    )

    // Exact 5 Placement Quiz questions specified in Document II (pp. 31-33)
    val placementQuestions = listOf(
        PlacementQuestionItem(
            index = 0,
            levelLabel = "N5",
            typeLabel = "Vocabulary & Reading",
            question = "What is the meaning and pronunciation of 「さくら」?",
            options = listOf(
                "A) Samurai (Japanese Warrior)",
                "B) Sakura (Cherry Blossom)",
                "C) Sushi (Traditional Food)",
                "D) Sayonara (Goodbye)"
            ),
            correctIndex = 1,
            weaknessTag = "N5_KANA",
            explanation = "「さくら」 is read sa-ku-ra in Hiragana and means cherry blossom."
        ),
        PlacementQuestionItem(
            index = 1,
            levelLabel = "N5",
            typeLabel = "Fill in the Blanks",
            question = "わたしは 毎朝 5時（　）起きます。",
            options = listOf(
                "A) を",
                "B) で",
                "C) に",
                "D) へ"
            ),
            correctIndex = 2,
            weaknessTag = "N5_PARTICLES",
            explanation = "The particle に marks specific points in time (5時に = at 5 o'clock)."
        ),
        PlacementQuestionItem(
            index = 2,
            levelLabel = "N5/N4",
            typeLabel = "Grammar Checking",
            question = "Which is the correct て-form (te-form) for the verb 「買う」 (kau - to buy)?",
            options = listOf(
                "A) かいて",
                "B) かって",
                "C) かんで",
                "D) かえて"
            ),
            correctIndex = 1,
            weaknessTag = "N5_VERB_TE_FORM",
            explanation = "Godan verbs ending in う (like 買う) change to って in the て-form: 買う -> 買って (かって)."
        ),
        PlacementQuestionItem(
            index = 3,
            levelLabel = "N4",
            typeLabel = "Fill in the Blanks",
            question = "すみません、日本語が あまり（　）熟練していません。",
            options = listOf(
                "A) 話します",
                "B) 話せません",
                "C) 話せます",
                "D) 話しません"
            ),
            correctIndex = 1,
            weaknessTag = "N4_POTENTIAL_FORM",
            explanation = "「あまり〜ない」 requires the negative form, and expressing inability uses potential negative: 話せません (cannot speak)."
        ),
        PlacementQuestionItem(
            index = 4,
            levelLabel = "N3",
            typeLabel = "Fill in the Blanks",
            question = "約束したのだから、絶対に行く（　）。",
            options = listOf(
                "A) わけだ",
                "B) べきだ",
                "C) ものだ",
                "D) はずだ"
            ),
            correctIndex = 1,
            weaknessTag = "N3_MODAL_AUXILIARIES",
            explanation = "「〜べきだ」 expresses moral or social duty ('ought to / should'): since you made a promise, you should definitely go."
        )
    )
}

object WordBankSeedData {
    val initialWords = listOf(
        // N5 Words (matching Word_Bank, Word_Content_Verb, Word_Content_Adj, Word_Content_Nouns screenshots)
        WordBankEntity(
            levId = 1, topicId = 17, savedDate = "2026-01-01",
            dictionaryForm = "行く",
            translation = "to go",
            meaning = "To move toward a destination away from the speaker. Godan verb with an irregular て-form.",
            romanized = "iku",
            partOfSpeech = "Verb",
            politeForm = "行きます",
            teForm = "行って",
            potentialForm = "行けます",
            negationForm = "行かない",
            potentialNegationForm = "行けない",
            pastTense = "行った",
            negationPt = "行かなかった",
            adverbial = "None",
            example = "学校に行く\nI go to school."
        ),
        WordBankEntity(
            levId = 1, topicId = 17, savedDate = "2026-01-01",
            dictionaryForm = "食べる",
            translation = "to eat",
            meaning = "To consume food. An Ichidan (Ru-Verb) whose stem drops る directly.",
            romanized = "taberu",
            partOfSpeech = "Verb",
            politeForm = "食べます",
            teForm = "食べて",
            potentialForm = "食べられます",
            negationForm = "食べない",
            potentialNegationForm = "食べられない",
            pastTense = "食べた",
            negationPt = "食べなかった",
            adverbial = "None",
            example = "朝ご飯を食べます。\nI eat breakfast."
        ),
        WordBankEntity(
            levId = 1, topicId = 17, savedDate = "2026-01-01",
            dictionaryForm = "書く",
            translation = "to write",
            meaning = "To write characters, letters, or sentences on paper. Godan verb ending in く.",
            romanized = "kaku",
            partOfSpeech = "Verb",
            politeForm = "書きます",
            teForm = "書いて",
            potentialForm = "書けます",
            negationForm = "書かない",
            potentialNegationForm = "書けない",
            pastTense = "書いた",
            negationPt = "書かなかった",
            adverbial = "None",
            example = "手紙を書きます。\nI write a letter."
        ),
        WordBankEntity(
            levId = 1, topicId = 22, savedDate = "2026-01-01",
            dictionaryForm = "遅い",
            translation = "slow / late",
            meaning = "Moving or operating, or designed to do so, only at a low speed; not quick or fast.",
            romanized = "osoi",
            partOfSpeech = "Adjective",
            politeForm = "None",
            teForm = "遅くて",
            potentialForm = "None",
            negationForm = "遅くない",
            potentialNegationForm = "None",
            pastTense = "遅かった",
            negationPt = "遅くなかった",
            adverbial = "遅く",
            example = "もう遅いので、寝ます\nSince it's already late, I'm going to sleep."
        ),
        WordBankEntity(
            levId = 1, topicId = 26, savedDate = "2026-01-01",
            dictionaryForm = "図書館（としょかん）",
            translation = "Library",
            meaning = "A building or room containing collections of books and study resources for reading and borrowing.",
            romanized = "toshokan",
            partOfSpeech = "Noun",
            example = "図書館で日本語を勉強します。\nI study Japanese at the library."
        ),
        WordBankEntity(
            levId = 1, topicId = 27, savedDate = "2026-01-01",
            dictionaryForm = "友達（ともだち）",
            translation = "Friend",
            meaning = "A person whom one knows and with whom one has a bond of mutual affection.",
            romanized = "tomodachi",
            partOfSpeech = "Noun",
            example = "友達と映画を見た\nI watched a movie with friends."
        ),
        // N4 starter words
        WordBankEntity(
            levId = 2, topicId = 101, savedDate = "2026-01-01",
            dictionaryForm = "話す",
            translation = "to speak / talk",
            meaning = "To communicate using spoken language. Godan verb ending in す.",
            romanized = "hanasu",
            partOfSpeech = "Verb",
            politeForm = "話します",
            teForm = "話して",
            potentialForm = "話せます",
            negationForm = "話さない",
            potentialNegationForm = "話せない",
            pastTense = "話した",
            negationPt = "話さなかった",
            adverbial = "None",
            example = "日本語が話せます。\nI can speak Japanese."
        ),
        WordBankEntity(
            levId = 2, topicId = 123, savedDate = "2026-01-01",
            dictionaryForm = "将来（しょうらい）",
            translation = "Future",
            meaning = "The time yet to come; one's future plans or career.",
            romanized = "shourai",
            partOfSpeech = "Noun",
            example = "将来、日本へ行こうと思っています。\nIn the future, I am thinking of going to Japan."
        ),
        // N3 starter words
        WordBankEntity(
            levId = 3, topicId = 223, savedDate = "2026-01-01",
            dictionaryForm = "約束（やくそく）",
            translation = "Promise / Appointment",
            meaning = "An assurance that one will do a particular thing or meet at an agreed time.",
            romanized = "yakusoku",
            partOfSpeech = "Noun",
            example = "約束したのだから、絶対に行くべきだ。\nSince you promised, you definitely ought to go."
        ),
        WordBankEntity(
            levId = 3, topicId = 201, savedDate = "2026-01-01",
            dictionaryForm = "召し上がる",
            translation = "to eat / drink (Honorific)",
            meaning = "Sonkeigo (respectful) equivalent of 食べる and 飲む used for guests, customers, or superiors.",
            romanized = "meshiagaru",
            partOfSpeech = "Verb",
            politeForm = "召し上がります",
            teForm = "召し上がって",
            potentialForm = "召し上がれます",
            negationForm = "召し上がらない",
            potentialNegationForm = "None",
            pastTense = "召し上がった",
            negationPt = "召し上がらなかった",
            adverbial = "None",
            example = "どうぞ温かいうちに召し上がってください。\nPlease enjoy it while it is warm."
        )
    )
}
