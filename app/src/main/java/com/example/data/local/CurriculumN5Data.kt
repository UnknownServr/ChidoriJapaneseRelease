package com.example.data.local

object CurriculumN5Data {
    val topics: List<TopicSeed> = listOf(
        TopicSeed(
            topicId = 1, themeId = 1, levId = 1, title = "Japanese Writing System", orderIndex = 1, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "The Japanese writing system combines three distinct scripts:"),
                ContentSeed("EXAMPLE", "• Hiragana (平仮名)\n• Katakana (片仮名)\n• Kanji (漢字)"),
                ContentSeed("TEXT", "Understanding how they work together is your first essential step toward JLPT N5 proficiency."),
                ContentSeed("HEADER", "The Gojūon (五十音) System:"),
                ContentSeed("TEXT", "The Gojūon, literally fifty sounds, is the traditional ordering table for Japanese phonetic syllables (kana). Unlike the English alphabet, which separates consonants and vowels, Japanese characters represent entire syllables while a\nconsonant paired with a vowel, plus standalone vowels and the nasal sound n."),
                ContentSeed("EXAMPLE", "Vowel: あ (a) \nConsonant: か (Ka) \nNasal Sound: ん (n)"),

                ContentSeed("HEADER", "Hiragana (平仮名) — The Grammatical Backbone"),
                ContentSeed("TEXT", "Hiragana characters have smooth, curved strokes. It is the first script you must master because every Japanese sentence relies on it. Its primary function includes:"),
                ContentSeed("HEADER", "Grammatical Element: "),
                ContentSeed("TEXT", "Particles like は, が, を, に, で and verb/adjective endings いきます (to go) おおきい (big)."),
                ContentSeed("EXAMPLE", "いきます (to go)\nおおきい (big)"),

                ContentSeed("HEADER", "Native Japanese Word: "),
                ContentSeed("TEXT", "Words without kanji or words whose kanji are too advanced for N5"),
                ContentSeed("EXAMPLE", "いつも (Always)\nとても (Very)\nたくさん (Many)"),

                ContentSeed("HEADER", "Furigana: "),
                ContentSeed("TEXT", "Small hiragana written above kanji to show pronunciation"),
                ContentSeed("EXAMPLE", "うえの =上野 (Ueno)\nでんしじしょ = 電子辞書 (DenShiJiSho)"),

                ContentSeed("HEADER", "Katakana (片仮名) — Loanwords & Emphasis"),
                ContentSeed("TEXT", "Katakana characters have sharp, angular, straight strokes. While they represent the exact same sounds as Hiragana,they serve completely different roles in a sentence. Its primary function includes:"),
                ContentSeed("HEADER", "Foreign loanwords (外来語 Gairaigo): "),
                ContentSeed("TEXT", "Words borrowed from English and other languages"),
                ContentSeed("EXAMPLE", "テレビ (TeReBi) = TV\nコーヒー (KōHī) = coffee\nインターネット (InTaNetTo)= internet\nケーキ (KeKi) = cake"),

                ContentSeed("HEADER", "Foreign names & places: "),
                ContentSeed("TEXT", "Non-Japanese people and countries"),
                ContentSeed("EXAMPLE", "スミス (Sumisu) = Smith\nベトナム (Betonamu) = Vietnam\nニューヨーク (Nyūyōku) = New York"),

                ContentSeed("HEADER", "Onomatopoeia & Emphasis: "),
                ContentSeed("TEXT", "Sound effects, animal noises, or words highlighted for visual impact"),
                ContentSeed("EXAMPLE", "ワンワン (wan-wan) = dog barking\nキラキラ (kira-kira) = sparkling"),

                ContentSeed("HEADER", "Kanji (漢字) — Meaning-Carrying Characters"),
                ContentSeed("TEXT", "Kanji are logographic characters adapted from Chinese. Instead of representing a single sound, each Kanji carries core meaning and usually has multiple pronunciations depending on context. Its primary function includes:"),

                ContentSeed("HEADER", "Core vocabulary stems: "),
                ContentSeed("TEXT", "Nouns, verb stems, and adjective stems"),
                ContentSeed("EXAMPLE", "日本 = Japan\n学生 = student\n行きます = to go\n新しい = new"),
                ContentSeed("TEXT", "Visual clarity: "),
                ContentSeed("TEXT", "Japanese does not use spaces between words. Mixing Kanji with Hiragana and Katakana allows readers to instantly spot where one word ends and the next begins."),
                ContentSeed("EXAMPLE", "学校に行きます。\n(I go to school.)"),
                ContentSeed("TEXT", "Distinguishing homophones: "),
                ContentSeed("TEXT", "Japanese has many words that sound identical in Hiragana"),
                ContentSeed("EXAMPLE", "はし = 箸 (HaShi)\nはし = 橋 (HaShi)\nはし = 端(HaShi)"),
                ContentSeed("TEXT", "Kanji immediately clarifies the intended meaning."),

                ContentSeed("HEADER", "Onyomi (音読み): Sound Reading"),
                ContentSeed("TEXT", "Chinese-derived readings, predominantly used when Kanji are combined into compound words. Usually short with one or two syllables, in dictionaries Onyomi is traditionally written in Katakana."),
                ContentSeed("EXAMPLE", "銀行 (gin-kō) — bank)\n日曜日 (nichi-yōbi — Sunday)\n新幹線 (shin-kansen — bullet train)"),
                ContentSeed("TEXT", "Most commonly used in compound words 熟語 (JuKuGo) made of two or more Kanji combined together without Hiragana in between."),

                ContentSeed("HEADER", "Kunyomi (訓読み): Meaning Reading"),
                ContentSeed("TEXT", "Native Japanese readings, predominantly used when a Kanji stands alone or is followed by Hiragana endings. Often longer than Onyomi and frequently paired with Okurigana (送り仮名). In dictionaries, Kunyomi is traditionally written in Hiragana."),
                ContentSeed("EXAMPLE", "行きます (i-kimasu — to go)\n新しい (atara-shii — new)\n食べます (ta-bemasu — to eat)")
            )
        ),
        TopicSeed(
            topicId = 2, themeId = 1, levId = 1, title = "Dakuon & Sokuon", orderIndex = 2, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "Dakuon and Sokuon are the two essential sound rules you need so you don't misread or mispronounce the words…"),

                ContentSeed("HEADER", "Dakuon (濁音)\n"),
                ContentSeed("TEXT", "When you add two tiny quotation-like dashes (゛, called tenten) to the top-right corner of four specific consonant rows (K, S, T, H), your vocal cords vibrate and turn crisp, voiceless sounds into deeper, voiced sounds…\n"),
                ContentSeed("EXAMPLE", "か (ka)  → が (ga)"),

                ContentSeed("HEADER", "Handakuon (半濁音) \n"),
                ContentSeed("TEXT", "When you add a tiny circle (゜, called maru) to the top-right corner—and this ONLY ever goes on the H-row, the airy H sound pops into a crisp P…\n"),
                ContentSeed("EXAMPLE", "は (ha) → ぱ (pa)"),

                ContentSeed("HEADER", "Sokuon (促音) \n"),
                ContentSeed("TEXT", "When a small っ or Katakana ッ appears before a consonant, you do not pronounce \"tsu.\" Instead, it acts like a tiny dramatic pause, one full rhythmic beat that doubles the consonant sound right after it…\n"),
                ContentSeed("EXAMPLE", "いって\n" +
                        "(to go)\n" +
                        "かって\n" +
                        "(to buy)")
            )
        ),
        TopicSeed(
            topicId = 3, themeId = 1, levId = 1, title = "あ-Row", orderIndex = 3, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "あ"),
                ContentSeed("EXAMPLE", "Pronunciation : A \n Hiragana: あ \n Katagana: ア \n Kanji Example : \n会う (あう) = to meet"),

                ContentSeed("HEADER", "い"),
                ContentSeed("EXAMPLE", "Pronunciation : Yi/Yee \n Hiragana: い \n Katagana: イ \n Kanji Example : \n家 (いえ) = home/house"),

                ContentSeed("HEADER", "う"),
                ContentSeed("EXAMPLE", "Pronunciation : Uu/Wu \n Hiragana: う \n Katagana: ウ \n Kanji Example : \n上 (うえ) = upward/up"),

                ContentSeed("HEADER", "え"),
                ContentSeed("EXAMPLE", "Pronunciation : Eh \n Hiragana: え \n Katagana: エ \n Kanji Example : \n映画 (えいが) = movie"),

                ContentSeed("HEADER", "お"),
                ContentSeed("EXAMPLE", "Pronunciation : O \n Hiragana: お  \nKatagana: オ \n Kanji Example : \n青 (あお) = green/blue")
            )
        ),
        TopicSeed(
            topicId = 4, themeId = 1, levId = 1, title = "か-Row", orderIndex = 4, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "か"),
                ContentSeed("EXAMPLE", "Pronunciation : ka \n Hiragana: か \n Katagana: カ \n Dakuon: が ガ (Ga) \n Kanji Example : \n書く (かく) = to write"),

                ContentSeed("HEADER", "き"),
                ContentSeed("EXAMPLE", "Pronunciation : ki \n Hiragana: き \n Katagana: キ \n Dakuon: ぎ ギ　(Gi) \n Kanji Example : \n聞く (きく) = to hear/listen"),

                ContentSeed("HEADER", "く"),
                ContentSeed("EXAMPLE", "Pronunciation : ku \n Hiragana: く \n Katagana: ク \n Dakuon: ぐ グ (Gu) \n Kanji Example : \n来る (くる) = come"),

                ContentSeed("HEADER", "け"),
                ContentSeed("EXAMPLE", "Pronunciation : keh \n Hiragana: け \n Katagana: ケ \n Dakuon: げ　ゲ (Geh) \n Kanji Example : \n今朝 (けさ) = today"),

                ContentSeed("HEADER", "こ"),
                ContentSeed("EXAMPLE", "Pronunciation : ko \n Hiragana: こ \n Katagana: コ \n Dakuon: ご　ゴ　(Go) \n Kanji Example : \n声 (こえ) = sound/voice")
            )
        ),
        TopicSeed(
            topicId = 5, themeId = 1, levId = 1, title = "さ-Row", orderIndex = 5, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "さ"),
                ContentSeed("EXAMPLE", "Pronunciation : sa \n Hiragana: さ \n Katagana: サ \n Dakuon: ざ　ザ　(Za) \n Kanji Example : \n魚 (さかな) = Fish"),

                ContentSeed("HEADER", "し"),
                ContentSeed("EXAMPLE", "Pronunciation : shi \n Hiragana: し \n Katagana: シ \n Dakuon: じ　ジ　(Ji) \n Kanji Example : \n白 (しろ) = white"),

                ContentSeed("HEADER", "す"),
                ContentSeed("EXAMPLE", "Pronunciation : su \n Hiragana: す \n Katagana: ス \n Dakuon: ず　ズ　(Zu) \n Kanji Example : \nする = to do"),

                ContentSeed("HEADER", "せ"),
                ContentSeed("EXAMPLE", "Pronunciation : seh \n Hiragana: せ \n Katagana: セ \n Dakuon: ぜ　ゼ　(Zeh) \n Kanji Example : \n先生 (せんせい) = teacher/doctor"),

                ContentSeed("HEADER", "そ"),
                ContentSeed("EXAMPLE", "Pronunciation : so \n Hiragana: そ \n Katagana: ソ \n Dakuon: ぞ　ゾ　(Zo) \n Kanji Example : \nそこ = there")
            )
        ),
        TopicSeed(
            topicId = 6, themeId = 1, levId = 1, title = "た-Row", orderIndex = 6, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "た"),
                ContentSeed("EXAMPLE", "Pronunciation : ta \n Hiragana: た \n Katagana: タ \n Dakuon:　だ　ダ　(da) \n Kanji Example : \n食べる (たべる) = to eat"),

                ContentSeed("HEADER", "ち"),
                ContentSeed("EXAMPLE", "Pronunciation : chi \n Hiragana: ち \n Katagana: チ \n Dakuon: ぢ　ヂ　(di) \n Kanji Example : \n小さい (ちいさい) = small"),

                ContentSeed("HEADER", "つ"),
                ContentSeed("EXAMPLE", "Pronunciation : tsu \n Hiragana: つ \n Katagana: ツ \n Dakuon: づ　ヅ　(du) \n Kanji Example : \n月 (つき) = moon/luna"),

                ContentSeed("HEADER", "て"),
                ContentSeed("EXAMPLE", "Pronunciation : teh \n Hiragana: て \n Katagana: テ \n Dakuon: で　デ　(deh) \n Kanji Example : \n手 (て) = hand"),

                ContentSeed("HEADER", "と"),
                ContentSeed("EXAMPLE", "Pronunciation : to \n Hiragana: と \n Katagana: ト \n Dakuon: ど　ド　(do) \n Kanji Example : \n友達 (ともだち) = friend")
            )
        ),
        TopicSeed(
            topicId = 7, themeId = 1, levId = 1, title = "な-Row", orderIndex = 7, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "な"),
                ContentSeed("EXAMPLE", "Pronunciation : na \n Hiragana: な \n Katagana: ナ \n Kanji Example : \n何 (なに) = what"),

                ContentSeed("HEADER", "に"),
                ContentSeed("EXAMPLE", "Pronunciation : ni \n Hiragana: に \n Katagana: 二 \n Kanji Example : \n日本 (にほん/にっぽん) = Japan"),

                ContentSeed("HEADER", "ぬ"),
                ContentSeed("EXAMPLE", "Pronunciation : nu \n Hiragana: ぬ \n Katagana: ヌ \n Kanji Example : \n犬 (いぬ) = Dog"),

                ContentSeed("HEADER", "ね"),
                ContentSeed("EXAMPLE", "Pronunciation : neh \n Hiragana: ね \n Katagana: ネ \n Kanji Example : \n寝る (ねる) = sleep"),

                ContentSeed("HEADER", "の"),
                ContentSeed("EXAMPLE", "Pronunciation : no \n Hiragana: の \n Katagana: ノ \n Kanji Example : \n飲む (のむ) = drink")
            )
        ),
        TopicSeed(
            topicId = 8, themeId = 1, levId = 1, title = "は-Row", orderIndex = 8, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "は"),
                ContentSeed("EXAMPLE", "Pronunciation : ha \n Hiragana: は \n Katagana: ハ \n Dakuon: ば　バ　(ba) \n Handakuon: ぱ　パ (pa) \n Kanji Example : \n早い (はやい) = Early"),

                ContentSeed("HEADER", "ひ"),
                ContentSeed("EXAMPLE", "Pronunciation : hee \n Hiragana: ひ \n Katagana: ヒ \n Dakuon: び　ビ　(bi) \n Handakuon: ぴ　ピ (pi) \n Kanji Example : \n向日葵 (ひまわり) = sunflower"),

                ContentSeed("HEADER", "ふ"),
                ContentSeed("EXAMPLE", "Pronunciation : fu/hu \n Hiragana: ふ \n Katagana: フ \n Dakuon: ぶ　ブ　(bu) \n Handakuon: ぷ　プ (pu) \n Kanji Example : \n降る (ふる) = drop"),

                ContentSeed("HEADER", "へ"),
                ContentSeed("EXAMPLE", "Pronunciation : heh \n Hiragana: へ \n Katagana: へ \n Dakuon: べ　(be) \n Handakuon: ぺ (pe) \n Kanji Example : \n部屋 (へや) = room"),

                ContentSeed("HEADER", "ほ"),
                ContentSeed("EXAMPLE", "Pronunciation : ho \n Hiragana: ほ \n Katagana: ホ \n Dakuon: ぼ　ボ　(bo) \n Handakuon: ぽ　ポ (po) \n Kanji Example : \n本 (ほん) = book")
            )
        ),
        TopicSeed(
            topicId = 9, themeId = 1, levId = 1, title = "ま-Row", orderIndex = 9, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "ま"),
                ContentSeed("EXAMPLE", "Pronunciation : ma \n Hiragana: ま \n Katagana: マ \n Kanji Example : \n負け (まけ) = lose"),

                ContentSeed("HEADER", "み"),
                ContentSeed("EXAMPLE", "Pronunciation : mi \n Hiragana: み \n Katagana: ミ \n Kanji Example : \n見る (みる) = to see"),

                ContentSeed("HEADER", "む"),
                ContentSeed("EXAMPLE", "Pronunciation : mu \n Hiragana: む \n Katagana: ム \n Kanji Example : \n虫 (むし) = insect"),

                ContentSeed("HEADER", "め"),
                ContentSeed("EXAMPLE", "Pronunciation : meh \n Hiragana: め \n Katagana: メ \n Kanji Example : \n目 (め) = eyes"),

                ContentSeed("HEADER", "も"),
                ContentSeed("EXAMPLE", "Pronunciation : mo \n Hiragana: も \n Katagana: モ \n Kanji Example : 森 (もり) = forest")
            )
        ),
        TopicSeed(
            topicId = 10, themeId = 1, levId = 1, title = "や-Row", orderIndex = 10, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "や"),
                ContentSeed("EXAMPLE", "Pronunciation : ya \n Hiragana: や \n Katagana: ヤ \n Kanji Example : \n山 (やま) = mountain"),

                ContentSeed("HEADER", "ゆ"),
                ContentSeed("EXAMPLE", "Pronunciation : yu \n Hiragana: ゆ \n Katagana: ユ \n Kanji Example : \n百合 (ゆり) = lily"),

                ContentSeed("HEADER", "よ"),
                ContentSeed("EXAMPLE", "Pronunciation : yo \n Hiragana: よ \n Katagana: ヨ \n Kanji Example : \n読む (よむ) = read")
            )
        ),
        TopicSeed(
            topicId = 11, themeId = 1, levId = 1, title = "ら-Row", orderIndex = 11, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "ら"),
                ContentSeed("EXAMPLE", "Pronunciation : ra \n Hiragana: ら \n Katagana: ラ \n Kanji Example : \n来年 (らいねん) = next year"),

                ContentSeed("HEADER", "り"),
                ContentSeed("EXAMPLE", "Pronunciation : ri \n Hiragana: り \n Katagana: リ \n Kanji Example : \nりんご = apple"),

                ContentSeed("HEADER", "る"),
                ContentSeed("EXAMPLE", "Pronunciation : ru \n Hiragana: る \n Katagana: ル \n Kanji Example : \n車 (くるま) = car"),

                ContentSeed("HEADER", "れ"),
                ContentSeed("EXAMPLE", "Pronunciation : reh \n Hiragana: れ \n Katagana: レ \n Kanji Example : \n嬉しい (うれしい) = happy"),

                ContentSeed("HEADER", "ろ"),
                ContentSeed("EXAMPLE", "Pronunciation : ro \n Hiragana: ろ \n Katagana: ロ \n Kanji Example : \n六 (そく) = six")
            )
        ),
        TopicSeed(
            topicId = 12, themeId = 1, levId = 1, title = "わ-Row", orderIndex = 12, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "わ"),
                ContentSeed("EXAMPLE", "Pronunciation : wa \n Hiragana: わ \n Katagana: ワ \n Kanji Example : \n分かる (わかる) = to understand"),

                ContentSeed("HEADER", "を"),
                ContentSeed("EXAMPLE", "Pronunciation : wo \n Hiragana: を \n Katagana: ヲ \n In modern standard Japanese, no regular words start with を because it is used strictly as a grammar particle."),
                ContentSeed("EXAMPLE", "りんごを食べる = I eat the apple")
            )
        ),
        TopicSeed(
            topicId = 13, themeId = 1, levId = 1, title = "ん-Row", orderIndex = 13, hasDailyWords = false,
            contents = listOf(
                ContentSeed("HEADER", "ん"),
                ContentSeed("EXAMPLE", "Pronunciation : n \n Hiragana: ん \n Katagana: ン \n Kanji Example : \n運動 (うんどう) = excersice"),

                ContentSeed("TEXT", "And yes, that’s all of the 五十音, but If you really paid attention throughout the lesson, you’ll realise several katakana looked alike…\n"),
                ContentSeed("EXAMPLE", "そ → ソ\n" +
                        "し → シ\n" +
                        "ん → ン\n" +
                        "つ → ツ"),
                ContentSeed("TEXT", "To differentiate ソ (so), シ (shi), ン (n), and ツ (tsu) in Katakana, group them into two pairs based on stroke direction and alignment. This is the most common problem faced by every single beginner as well, all you need to do is to compare the characteristics of each…\n"),

                ContentSeed("HEADER", "ソ (so) vs. ツ (tsu)\n"),
                ContentSeed("TEXT", "In this pair, the short strokes sit side-by-side at the top, and the long sweep pulls downward from top to bottom.\n"),
                ContentSeed("EXAMPLE", "___\n" +
                        "ソ "),
                ContentSeed("TEXT", "1 short drop on the left + 1 long sweep pulling down-left from the top right. \n"),
                ContentSeed("TEXT", "Think of そ (hiragana so) — the top part of そ has a single downward slant\n"),
                ContentSeed("EXAMPLE", "___ \n" +
                        "ツ "),
                ContentSeed("TEXT", "2 short drops side-by-side at the top + 1 long sweep pulling down-left from the top right. \n"),
                ContentSeed("TEXT", "Think of つ (hiragana tsu) — picture three raindrops falling straight down into a bowl. \n"),

                ContentSeed("HEADER", "ン (n) vs. シ (shi) \n"),
                ContentSeed("TEXT", "In this pair, the short strokes stack vertically on the left, and the long sweep flicks upward from bottom-left to top-right.\n"),
                ContentSeed("EXAMPLE", "|ン "),
                ContentSeed("TEXT", "1 short dash on the top-left + 1 long sweep flicking up-right from the bottom. \n"),
                ContentSeed("TEXT", "Think of ん (hiragana n) — starts high on the left and sweeps up at the end. \n"),
                ContentSeed("EXAMPLE", "|シ"),
                ContentSeed("TEXT", "2 short dashes stacked vertically on the left + 1 long sweep flicking up-right from the bottom. \n"),
                ContentSeed("TEXT", "Think of し (hiragana shi) — a smiley face looking to the right, ending with an upward hook like し. \n"),

                ContentSeed("HEADER", "ン (n) vs ソ (so)\n"),
                ContentSeed("TEXT", "Zooming in specifically on ソ (so) vs. ン (n): both have 2 strokes, which is why they trip up almost every learner when reading printed fonts.\n"),
                ContentSeed("EXAMPLE", "|ン"),
                ContentSeed("TEXT", "Left-aligned\n"),
                ContentSeed("TEXT", "Think of it as a dot, going up a steeper slope\n"),
                ContentSeed("EXAMPLE", "___\n" +
                        "ソ"),
                ContentSeed("TEXT", "Top-aligned \n"),
                ContentSeed("TEXT", "This of it as a do coming down from steeper slope \n"),

                ContentSeed("HEADER", "め vs ぬ\n"),
                ContentSeed("TEXT", "Not just the katagana, this hiragana also confuses many beginners as well…\n"),
                ContentSeed("EXAMPLE", "め vs ぬ"),
                ContentSeed("TEXT", "There’s only the visual difference between them…\n"),
                ContentSeed("TEXT", "- ぬ (nu) has a loop like a pigtail. Ends with a small curl/loop at the bottom right.\n"),
                ContentSeed("TEXT", "- め (me) has no loop bug a clean sweep. Sweeps smoothly down and finishes with an open curve\n")
            )
        ),
        TopicSeed(
            topicId = 14, themeId = 1, levId = 1, title = "Yō-on (拗音)", orderIndex = 14, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "拗音 Yō-on are contracted or blended syllables in Japanese formed by combining an -i column kana き, し, ち, に, ひ, み,り, plus their Dakuon/Handakuon counterparts ぎ, じ, び, ぴ) with a small ゃ (ya), ゅ (yu), or ょ (yo) (or Katakana ャ, ュ, ョ)."),
                ContentSeed("HEADER", "Daase Yō-on (清音 / Seion):"),
                ContentSeed("TEXT", "Writing the second character half-size completely changes the pronunciation and meaning."),
                ContentSeed("EXAMPLE", "き(ki) + や(ya) = きゃ (kya)\nち(chi) + よ(yo) = ちょ(cho)"),
                ContentSeed("HEADER", "Dakuon Yō-on (濁音 / Voiced):"),
                ContentSeed("TEXT", "Adding ゛ (Dakuon) or ゜ (Handakuon) to き, し, ひ creates the remaining Yōon combinations."),
                ContentSeed("EXAMPLE", "ぎ(gi) + や(ya) = ぎゃ (gya)\nぴ(pi) + や(ya) = ぴゃ(pya)")
            )
        ),
        TopicSeed(
            topicId = 15, themeId = 2, levId = 1, title = "Basic Pronouns", orderIndex = 15, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Japanese pronouns, 代名詞 (Daimeishi) and name suffixes, 接尾語 (Setsubigo) change depending on your gender, age and social relationship with the listener. In natural Japanese, especially at the JLPT N5 level, people often avoid second and third-person pronouns by calling someone by their role or suffix."),
                ContentSeed("HEADER", "Referring to Yourself (I / Me)"),
                ContentSeed("TEXT", "There are several ways in Japanese to refer to yourself. Many beginner would eventually start with 私(Watashi), which is standard way to refer to yourself. This will be carried out throughout the upcoming lessons."),
                ContentSeed("EXAMPLE", "私 (わたし) \n polite to use by both men and women in polite speech"),
                ContentSeed("EXAMPLE", "僕 (ぼく) \n  casual and humble mostly used by boys and young men"),
                ContentSeed("EXAMPLE", "俺 (おれ) \n  very casual which used by men with close friends or family but never in polite situations"),
                ContentSeed("EXAMPLE", "あたし \n soft, casual version of watashi, used by women and girls"),
                ContentSeed("HEADER", "Referring to You (You)"),
                ContentSeed("TEXT", "There are several ways in Japanese to refer to the second-person. Many beginner would eventually start with あなた\n(Anata), which is standard way to refer to the third-person. This will be carried out throughout the upcoming lessons."),
                ContentSeed("EXAMPLE", "あなた \n  polite way to refer “You” though rarely used when you know the person's name"),
                ContentSeed("EXAMPLE", "君 (きみ) \n  casual \"you\"; used toward close friends, juniors, or younger people"),
                ContentSeed("HEADER", "Referring to Him, Her, and They (Third Person)"),
                ContentSeed("TEXT", "There are several ways in Japanese to refer to the third-person. Many beginner would start learning with 彼(Kare) and\n彼女(Kanojo), which is standard way to refer to him and her respectively. This will be carried out throughout the\nupcoming lessons."),
                ContentSeed("EXAMPLE", "彼(かれ) \n  he / him"),
                ContentSeed("EXAMPLE", "彼女(かのじょ): she / her"),
                ContentSeed("EXAMPLE", "彼ら \n  they / them — used for an all-male or mixed-gender group"),
                ContentSeed("EXAMPLE", "彼女たち \n  they / them — used for an all-female group"),
                ContentSeed("EXAMPLE", "あの人 (ひと) \n  that person — natural everyday way to say \"he/she\""),
                ContentSeed("HEADER", "Plural & Name Suffixes (接尾語 / Setsubigo)"),
                ContentSeed("TEXT", "〜たち: pluralizer added to people/pronouns to mean \"and others / group\""),
                ContentSeed("EXAMPLE", "私たち = we/us \n 学生たち = The students (Them, the students)"),
                ContentSeed("TEXT", "〜さん: standard polite title for Mr./Ms./Mrs. used for both men and women and never attached to your own name"),
                ContentSeed("EXAMPLE", "田中さん　= Mr Tanaka / Ms Tanaka"),
                ContentSeed("TEXT", "〜様 (さま): very respectful/formal title used for customers, guests, or in business letters"),
                ContentSeed("EXAMPLE", "田中様　= Sir Tanaka / Lady Tanaka (More formal with respect"),
                ContentSeed("TEXT", "〜ちゃん: affectionate, cute suffix used for babies, young children, pets, or close female friends"),
                ContentSeed("EXAMPLE", "田中ちゃん　\n 夢子ちゃん"),
                ContentSeed("TEXT", "〜くん: friendly/casual suffix used for boys, younger males, or male classmates/juniors"),
                ContentSeed("EXAMPLE", "田中くん \n 桐人くん"),
                ContentSeed("TEXT", "〜先生 (せんせい): respectful title used for teachers, doctors, lawyers, and instructors"),
                ContentSeed("EXAMPLE", "田中先生　= teacher Tanaka")

            )
        ),
        TopicSeed(
            topicId = 16, themeId = 2, levId = 1, title = "Basic Sentence Structure", orderIndex = 16, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "If you think of Japanese sentences like building blocks…\n"),
                ContentSeed("EXAMPLE", "Noun + は + Noun + です "),
                ContentSeed("TEXT", "is your starter kit. Once you master how to snap these blocks together, and how to flip them into negative and question forms, you can…\n"),
                ContentSeed("EXAMPLE", "introduce yourself\n" +
                        "identify objects\n" +
                        "talk about your job\n" +
                        "ask basic questions"),
                ContentSeed("TEXT", "anywhere in Japan…\n"),

                ContentSeed("HEADER", "The Master Blueprint (Noun₁ は Noun₂ です)\n"),
                ContentSeed("TEXT", "In Japanese, the verb or \"to be\" marker (です) always sits at the very end of the sentence, acting like a period that adds politeness. Meanwhile, は (pronounced wa when used as a particle!) acts like a flag pointing to your topic…\n"),
                ContentSeed("EXAMPLE", "私は ABKの 学生です。\n" +
                        "(I am a student at ABK)"),

                ContentSeed("HEADER", "Just Keep This In Mind\n"),
                ContentSeed("TEXT", "Japanese follows a…\n"),
                ContentSeed("EXAMPLE", "Subject – Object – Verb \n" +
                        "(SOV) "),
                ContentSeed("TEXT", "Sentence structure, meaning the main verb always comes at the very end of the sentence\n")
            )
        ),
        TopicSeed(
            topicId = 17, themeId = 2, levId = 1, title = "は vs が", orderIndex = 17, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, particles, 助詞 (Joshi) are placed after words to show their grammatical role in a sentence. Choosing between は (wa) and が (ga) depends on whether you are…"),
                ContentSeed("EXAMPLE", "• introducing a general topic?\n• identifying new information?\n• describing part of a whole?\n• asking a question?"),

                ContentSeed("HEADER", "Topic & Contrast Marker: は (wa)"),
                ContentSeed("TEXT", "There are two main ways to use は, it sets the stage for what the sentence is about and can also highlight contrast. The first is to refer to the Topic of Sentence."),
                ContentSeed("EXAMPLE", "私は学生です\n(I am a student)"),
                ContentSeed("TEXT", "From here it emphasises and describes the entire topic of the sentence telling that “I” as the center of the topic is a “student”. Hence は is generally used to describe and state out a topic or certain criteria, another example…"),
                ContentSeed("EXAMPLE", "カメラは かばんの中に あります\n(The camera is inside the bag)"),
                ContentSeed("TEXT", "It states that the カメラ (camera), which is the center of the topic is IN the かばん (bag)."),

                ContentSeed("HEADER", "Subject, Existence & Attribute Marker: が (ga)"),
                ContentSeed("TEXT", "While は marks the broad topic, が spotlights specific subjects, existence, desires, and detailed descriptions. It also marks who or what performs an action, especially when introducing new information, such as…"),
                ContentSeed("EXAMPLE", "きのう、友達が 来ました\n(Yesterday, a friend came over.)"),
                ContentSeed("TEXT", "From the sentence we know that,きのう (yesterday), the subject 友達 (a friend) came over, which is an action. The subject’s action is being described connected using が. Another way is to express the desire and feelings…"),
                ContentSeed("EXAMPLE", "私は 犬が 好きです\n(I like dogs.)"),

                ContentSeed("HEADER", "Question Word (疑問詞 / Gimonshi):"),
                ContentSeed("TEXT", "Whether you use は or が in a question depends on where the question word sits, and the answer must always mirror the same particle. To describe something and respond to the question, this form will be used…"),
                ContentSeed("EXAMPLE", "～は 疑問詞 + か"),
                ContentSeed("TEXT", "は will be used when the question word comes after the particle. For example…"),
                ContentSeed("EXAMPLE", "A: あ人は だれですか？\n(A: Who is that person?) \n\n B: あの人は高橋さんです。\n(B: That person is Mr. Takahashi.)"),
                ContentSeed("TEXT", "From here we can see that A asked who’s the teacher, while B answered by saying あの人 (that person) + は (is) 高橋さん (Mr. Takahashi). But at the same time, when the question word comes before the particle, this form will be used…"),
                ContentSeed("EXAMPLE", "A: どの人が田中さんですか？\n(A: Which person is Mr. Tanaka?) \n\n B: あの人が田中さんです。\n (B: That person is Mr. Tanaka.)"),
                ContentSeed("TEXT", "From the question asked from A, A would like to know which person is Mr. Tanaka. So B answered the specific\nquestion with the specified answer using が to point out the person who named Ms. Tanaka."),

                ContentSeed("HEADER", "Special Grammar Rules"),
                ContentSeed("TEXT", "Never use は inside a verb clause that describes a noun; always use が (or の), such as…"),
                ContentSeed("EXAMPLE", "母は、私が つくったりょうりを食べました。\n(My mother ate the food that I made)"),
                ContentSeed("TEXT", "But in friendly or casual daily conversation, both は and が are often dropped when the meaning is clear, such as…"),
                ContentSeed("EXAMPLE", "私（は）、ケーキ（が）たべたい\n(I want to eat cake)"),
                ContentSeed("TEXT", "You may understand…"),
                ContentSeed("EXAMPLE", "は as “as for…” that mark the topic in a sentence"),
                ContentSeed("EXAMPLE", "が as a “spotlight” that marks the specific things being described")
            )
        ),
        TopicSeed(
            topicId = 18, themeId = 2, levId = 1, title = "を", orderIndex = 18, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, the particle を (o) is placed directly after a noun to connect that noun to a verb. Let’s introduce two primary ways to use を:"),
                ContentSeed("HEADER", "Direct Object Marker (Marking What Receives an Action)"),
                ContentSeed("TEXT", "The most common use of を is to mark the direct object of an action verb—showing what you eat, drink, buy, read, watch, or do."),
                ContentSeed("EXAMPLE", "私は パン を たべます\n(I eat bread)"),
                ContentSeed("TEXT", "From the sentence, we can see that 私 (I), the person and the object パン (bread), with a action I’m performing on the bread, which connected with “を” たべます (eating)."),

                ContentSeed("HEADER", "Point of Departure / Leaving a Place"),
                ContentSeed("TEXT", "In certain condition also shows that を is used with movement verbs like でます (leave / exit) to mark the specific place you are leaving from. For example…"),
                ContentSeed("EXAMPLE", "まいあさ、ななじに いえ を でます\n(Every morning, I leave the house at 7 o'clock)"),
                ContentSeed("TEXT", "From the sentence, いえ (house) is the place where I would go out from, which I connected を with でます (leave), the action I performed."),

                ContentSeed("HEADER", "Important Grammar Rules for 「を」 in N5"),
                ContentSeed("TEXT", "「ほしいです」 and 「好きです」 use 「が」, not「を」. Because ほしいです (want something) and 好きです (like) are adjectives rather than action verbs, you must mark the noun with が, such as…"),
                ContentSeed("EXAMPLE", "私は あたらしい パソコンが ほしいです\n(I want a new PC)\n私は この ほんが 好きです\n(I like this book)."),
                ContentSeed("TEXT", "On the other hand,「〜たいです」 , use 「が」 or 「を」When expressing a desire to do an action…"),
                ContentSeed("EXAMPLE", "Verb-ます + たいです"),
                ContentSeed("TEXT", "You can use either が or を, such as…"),
                ContentSeed("EXAMPLE", "何が 食べたいですか？\n(What do you want to eat?)"),
                ContentSeed("TEXT", "From here, the sentence uses が to emphasise “what” the listener would like to eat. But there’s an exception when を can be omitted…"),
                ContentSeed("EXAMPLE", "日曜日、何を したいですか？\n(What do you want to do on Sunday?)."),
                ContentSeed("TEXT", "From here, the is used because します (to do) is an action verb.")
            )
        ),
        TopicSeed(
            topicId = 19, themeId = 2, levId = 1, title = "Counting", orderIndex = 19, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, you cannot just put a bare number before a noun, you can't say \"three apples\" directly. Instead, you attach a counter suffix (助数詞 / josūshi) right after the number depending on the shape or type of thing you are counting…"),

                ContentSeed("HEADER", "Counting People\n"),
                ContentSeed("TEXT", "When counting people, numbers 3 and up are completely regular (さんにん, よにん, note よ instead of yon), but 1 person and 2 people use special native Japanese words!\n"),
                ContentSeed("EXAMPLE", "1 person = ひとり NOT ichinin!\n" +
                        "2 people = ふたり NOT ninin!\n" +
                        "…"),

                ContentSeed("HEADER", "Counting General Objects\n"),
                ContentSeed("TEXT", "If you ever forget the specific counter for an object, like apples, chairs, bags, or abstract things like questions, use the native Japanese ~つ counter! It works from 1 to 10 and ends with a small っ up to 9…\n"),
                ContentSeed("EXAMPLE", "1 = ひとつ\n" +
                        "2 = ふたつ\n" +
                        "…"),

                ContentSeed("HEADER", "Flat, thin things\n"),
                ContentSeed("TEXT", "When it comes to anything flat and thin, use ~まい(~枚)..."),
                ContentSeed("EXAMPLE", "(いちまい)\n" +
                        "(にまい)\n" +
                        "(さんまい)\n" +
                        "(よんまい)\n" +
                        "…"),

                ContentSeed("HEADER", "Machines & vehicles\n"),
                ContentSeed("TEXT", "When it comes to any vehicle and machines, use ~だい(~台)..."),
                ContentSeed("EXAMPLE", "いちだい\n" +
                        "にだい\n" +
                        "さんだい\n" +
                        "よんだい\n" +
                        "…"),

                ContentSeed("HEADER", "Bound books & notebooks\n"),
                ContentSeed("TEXT", "As for the things like books or anything that look like books, use ～さつ(~冊)..."),
                ContentSeed("EXAMPLE", "いっさつ\n" +
                        "にさつ\n" +
                        "さんさつ\n" +
                        "よんさつ\n" +
                        "…"),

                ContentSeed("HEADER", "Small round/compact objects\n"),
                ContentSeed("TEXT", "As for the things that are rounded or compacted like apples or erasers, use ～こ(~個)..."),
                ContentSeed("EXAMPLE", "いっこ\t\n" +
                        "にこ\n" +
                        "さんこ\t\n" +
                        "よんこ\n" +
                        "…"),

                ContentSeed("HEADER", "Long, cylindrical things\n"),
                ContentSeed("TEXT", "As for the things that are rounded or compacted like apples or erasers, use ～ほん(~本)..."),
                ContentSeed("EXAMPLE", "いっぽん\n" +
                        "にほん\n" +
                        "さんぼん\n" +
                        "よんほん\n" +
                        "…"),

                ContentSeed("HEADER", "Cups & glasses of drink\n"),
                ContentSeed("TEXT", "As for anything that is contained in a cup or in a glass, use ～はい(~杯)...\n"),
                ContentSeed("EXAMPLE", "いっぱい\n" +
                        "にはい\n" +
                        "さんばい\n" +
                        "よんはい\n" +
                        "…"),
                ContentSeed("TEXT", "Notice the Sokuon / Dakuon / Handakuon rules we just learned?! Counters starting with…\n"),
                ContentSeed("EXAMPLE", "S (さつ)\n" +
                        "K (こ)\n" +
                        "H (ほん, はい) "),
                ContentSeed("TEXT", "Always to turn 1, 6, 8, 10 into double consonants (いっ〜, ろっ〜, はっ〜, じゅっ〜), and H (ほん, はい) pops into P (いっぽん) or voices into B (さんぼん, なんぼん)!\n"),

                ContentSeed("HEADER", "Where Does the Counter Go in a Sentence?\n"),
                ContentSeed("TEXT", "Put the [Number + Counter] right before the verb (no particle needed after the counter!)...\n"),
                ContentSeed("EXAMPLE", "私は 毎朝、パンを 2まい 食べます。 \n" +
                        "(Every morning, I eat 2 slices of bread.)"),
                ContentSeed("EXAMPLE", "つくえの 上に 本が 3さつ あります。\n" +
                        " (There are 3 books on the desk.)")
            )
        ),
        TopicSeed(
            topicId = 20, themeId = 2, levId = 1, title = "Dates", orderIndex = 20, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Just like with people (ひとり, ふたり), Japanese dates mix standard Sino-Japanese numbers with special native Japanese readings for the first 10 days of the month, so this is a classic N5 test favorite…\n"),

                ContentSeed("HEADER", "Months of the Year (~月)\n"),
                ContentSeed("TEXT", "Months are super easy to say! Just take the regular number 1–12 and add がつ. Only three months have special readings...\n"),
                ContentSeed("EXAMPLE", "1月 (Jan) = いちがつ\n" +
                        "2月 (Feb) = にがつ\n" +
                        "3月 (Mar) = さんがつ\n" +
                        "4月 (Apr)= しがつ \n" +
                        "7月 (Jul) = しちがつ\n" +
                        "9月 (Sep) = くがつ\n" +
                        "…"),

                ContentSeed("HEADER", "Days of the Month (~日)\n"),
                ContentSeed("TEXT", "This is where the real workout happens! Days 1 through 10 (plus 14, 20, and 24) use special native readings (mostly ending in ~か). All other days simply take…\n"),
                ContentSeed("EXAMPLE", "Regular Number + にち (nichi)"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "1日    ついたち\n" +
                        "2日\tふつか\n" +
                        "3日\tみっか\n" +
                        "…"),
                ContentSeed("TEXT", "14日 and 24日 borrow…\n"),
                ContentSeed("EXAMPLE", "よっか\n" +
                        " (じゅうよっか, にじゅうよっか)"),
                ContentSeed("TEXT", "17日 / 27日 use…\n"),
                ContentSeed("EXAMPLE", "しち (じゅうしちにち)"),
                ContentSeed("TEXT", "19日 / 29日 use… \n"),
                ContentSeed("EXAMPLE", "く (じゅうくにち)"),
                ContentSeed("TEXT", "And 20日 is completely unique…\n"),
                ContentSeed("EXAMPLE", "はつか!"),

                ContentSeed("HEADER", "Weeks"),
                ContentSeed("TEXT", "For the weeks, in Japanese uses 週間 (しゅうかん), watch out for Sokuon (small っ) on 1, 8, and 10 weeks (いっ〜, はっ〜, じゅっ〜) because しゅう starts with an S sound…\n"),
                ContentSeed("EXAMPLE", "1 week    いっしゅうかん (1週間)\n" +
                        "2 weeks      にしゅうかん (2週間)\n" +
                        "3 weeks  さんしゅうかん (3週間)\n" +
                        "4 weeks  よんしゅうかん (4週間)"),
                ContentSeed("TEXT", "Though if you want to express the exact day like Monday to Sunday, in Japanese, all seven days of the week end with 曜日 (ようび), which means \"day of the week,\" preceded by a specific kanji representing a celestial body or element…\n"),
                ContentSeed("EXAMPLE", "Monday = 月曜日 (げつようび)\n" +
                        "Tuesday = 火曜日 (かようび)\n" +
                        "Wednesday = 水曜日 (すいようび)\n" +
                        "Thursday = 木曜日 (もくようび)\n" +
                        "Friday = 金曜日 (きんようび)\n" +
                        "Saturday = 土曜日 (どようび)\n" +
                        "Sunday = 日曜日 (にちようび)"),

                ContentSeed("HEADER", "Putting It Together\n"),
                ContentSeed("TEXT", "In Japanese, dates always go from biggest unit to smallest unit: Month + Day…\n"),
                ContentSeed("EXAMPLE", "8月15日 = はちがつ じゅうごにち"),
                ContentSeed("TEXT", "When stating today's date…\n"),
                ContentSeed("EXAMPLE", "今日は 5月5日 (ごがつ いつか) 子供の日です。\n" +
                        " (Today is May 5th, Children's Day.)"),
                ContentSeed("TEXT", "When an action happens on a specific date, attach the time particle に...\n"),
                ContentSeed("EXAMPLE", "8月15日に まんがの てんらん会を 見に 行きませんか。\n" +
                        "(Won't you go see the manga exhibition on August 15th?)")

            )
        ),
        TopicSeed(
            topicId = 21, themeId = 2, levId = 1, title = "Time", orderIndex = 21, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember those classic N5 number blocks we just mastered? \n"),
                ContentSeed("EXAMPLE", "Counting apples (~つ)\n" +
                        "Calendar dates (~日)\n" +
                        "Days of the week (~曜日)"),
                ContentSeed("TEXT", "They are essential, because in real life whether you're catching the last Shinkansen to Tokyo, meeting a friend at 8:00 sharp in front of Ueno Station, or racing against a ticking timer, the Japanese time is built by snapping together…\n"),
                ContentSeed("EXAMPLE", "hours (~時)\n" +
                        "minutes (~分)\n" +
                        "seconds (~秒)"),
                ContentSeed("TEXT", "with a few sneaky sound-change twists…\n"),

                ContentSeed("HEADER", "Clock Time (~時 / ~じ) & Duration (~時間 / ~じかん)\n"),
                ContentSeed("TEXT", "Hours are super clean! Just attach ~じ for clock time or じかん (jikan) for a length of time. Only three numbers have special readings (4, 7, 9)...\n"),
                ContentSeed("EXAMPLE", "1 = いちじ (1:00)/いちじかん (1 hr)\n" +
                        "2 = にじ (2:00)/にじかん (2 hrs)\n" +
                        "3 = さんじ (3:00)/さんじかん (3 hrs)\n" +
                        "…"),
                ContentSeed("TEXT", "Half past (~半 / han): Add はん right after the hour…\n"),
                ContentSeed("EXAMPLE", "9時半 \n" +
                        "(9:30)"),
                ContentSeed("TEXT", "AM / PM will be put ごぜん (AM) or ごご (PM) before the hour…\n"),
                ContentSeed("EXAMPLE", "ごぜん 9じ \n" +
                        "(9:00 AM)"),

                ContentSeed("HEADER", "Minutes (~分 / ~ふん) \n"),
                ContentSeed("TEXT", "Remember our Sokuon (small っ) and Handakuon (゜ P-sound) lesson? Minutes are their favorite playground! Because 分 starts with an F/H sound (ふん), certain numbers force it to pop into ぷん...\n"),
                ContentSeed("EXAMPLE", "1分\tいっぷん\n" +
                        "2分\tにふん\n" +
                        "3分\tさんぷん\n" +
                        "…"),
                ContentSeed("TEXT", "Just like ~時間, you can optionally add かん (間) to emphasize duration…\n"),
                ContentSeed("EXAMPLE", "10分間 = \"for 10 minutes\""),
                ContentSeed("TEXT", "though 10分 alone works for both clock minutes and duration!\n"),

                ContentSeed("HEADER", "Seconds (~秒 / ~びょう) \n"),
                ContentSeed("TEXT", "While N5 focuses mainly on hours and minutes, knowing seconds (~秒 / ~~びょう) completes your clock toolkit—and it is 100% regular with zero sound changes!\n"),
                ContentSeed("EXAMPLE", "1 second: いちびょう (1秒)\n" +
                        "2 seconds: にびょう (2秒)\n" +
                        "3 seconds: さんびょう (3秒)\n" +
                        "4 seconds: よんびょう (4秒)\n" +
                        "5 seconds: ごびょう (5秒)\n" +
                        "6 seconds: ろくびょう (6秒)")
            )
        ),
        TopicSeed(
            topicId = 22, themeId = 2, levId = 1, title = "Demonstratives & Directive", orderIndex = 22, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you are walking around Tokyo or shopping at an electronics store—knowing how to point and ask \"Where is this?\" or \"Which one is that?\" is an absolute superpower! To choose the right word, you just need to ask yourself: "),
                ContentSeed("EXAMPLE", "Where is the object or place in relation to me (the speaker) and you (the listener)? Don’t worry, there will be an easy and interesting way to remember with a magic grid:"),
                ContentSeed("TEXT", "Don’t worry, there will be an easy and interesting way to remember with a magic grid:"),
                ContentSeed("EXAMPLE", "こ/そ/あ/ど + れ / こ/の/ちら"),

                ContentSeed("HEADER", "Something Near The Speaker - こ"),
                ContentSeed("TEXT", "これ: This — Standalone object"),
                ContentSeed("EXAMPLE", "これは だれの かばんですか。\n(Whose bag is this?)"),
                ContentSeed("TEXT", "この: This — Before a Noun"),
                ContentSeed("EXAMPLE", "じゃあ、この 電子辞書と ケースを ください。"),
                ContentSeed("TEXT", "(Well then, please give me this electronic dictionary and case.)\nここ: Here — Place near the speaker"),
                ContentSeed("EXAMPLE", "ここが 上野ですね。\n(Here is Ueno, isn't it?)"),
                ContentSeed("TEXT", "こちら/こっち: This way / here — Polite / casual place or direction near the speaker"),
                ContentSeed("EXAMPLE", "こちらは 鈴木さんです。\n(This is Mr. Suzuki.)"),

                ContentSeed("HEADER", "Something Near The Listener - そ"),
                ContentSeed("TEXT", "それ: That — Standalone object"),
                ContentSeed("EXAMPLE", "それは 田中さんの かばんです。\n(That is Mr. Tanaka's bag.)"),
                ContentSeed("TEXT", "その: That — Before a Noun"),
                ContentSeed("EXAMPLE", "その 辞書、どこで 買いましたか。\n(Where did you buy that dictionary?)"),
                ContentSeed("TEXT", "そこ: There — Place near the listener"),
                ContentSeed("EXAMPLE", "そこに 何か ありますか。\n(Is there anything there?)"),
                ContentSeed("TEXT", "そこ/そっち: That way / there — Polite / casual place or direction near the listener"),
                ContentSeed("EXAMPLE", "もしもし、今、そちらは 雨が 降っていますか。\n(Hello, is it raining over there right now?)"),

                ContentSeed("HEADER", "Something Far from Both — あ "),
                ContentSeed("TEXT", "あれ: That — Standalone object over far distance"),
                ContentSeed("EXAMPLE", "あれは 日本の 車ですか。\n(Is that over there a Japanese car?)"),
                ContentSeed("TEXT", "あの: That — Before a noun over far distance"),
                ContentSeed("EXAMPLE", "あの 人は だれですか。\n(Who is that person over there?)"),
                ContentSeed("TEXT", "あそこ: Over there — Place far from both"),
                ContentSeed("EXAMPLE", "ほら、あそこに 鳥が いますよ。\n(Look, there's a bird over there!)"),
                ContentSeed("HEADER", "あちら/あっち: That way over there — Polite / casual place or direction far from both"),
                ContentSeed("TEXT", "あちらです。どうぞ。\n(It is over there / that way. Please go ahead.)"),

                ContentSeed("HEADER", "Asking Question — ど "),
                ContentSeed("TEXT", "どれ？: Which? — Standalone object"),
                ContentSeed("EXAMPLE", "どれが 伊藤さんの 車ですか。\n(Which is Mr. Ito's car?)"),
                ContentSeed("TEXT", "どの？: Which? — Before a noun"),
                ContentSeed("EXAMPLE", "どの 人が 田中さんですか。\n(Which person is Mr. Tanaka?)"),
                ContentSeed("TEXT", "どこ？: Where? — Place"),
                ContentSeed("EXAMPLE", "ゆうびんきょくは どこですか。\n(Where is the post office?)"),
                ContentSeed("TEXT", "こちら/どっち？: Which way / where? — Polite / casual place or direction"),
                ContentSeed("EXAMPLE", "それは どこの シャツですか。\n(Where is that shirt from?)"),
                ContentSeed("TEXT", "There are other basic words that points the direction which are commonly used in Japanese daily conversation,,,"),

                ContentSeed("HEADER", "Basic directions & positions:"),
                ContentSeed("TEXT", "上 (うえ) = on/above\n下 (した) = under/below\n中 (なか) = inside\n外 (そと) = outside\n前 (まえ) = in front\nうしろ = behind\n右 (みぎ) = right\n左 (ひだり) = left"),

                ContentSeed("HEADER", "Proximity & between:"),
                ContentSeed("TEXT", "となり = next to\nそば = beside/near\nちかく = near/vicinity"),
                ContentSeed("TEXT", "〜と 〜の あいだ = between ~ and ~"),
                ContentSeed("TEXT", "むこう = over there / across"),

                ContentSeed("HEADER", "Compass directions:"),
                ContentSeed("TEXT", "北 (きた) = north\n南 (みなみ) = south\n東 (ひがし) = east\n西 (にし) = west")
            )
        ),
        TopicSeed(
            topicId = 23, themeId = 2, levId = 1, title = "に vs で vs へ", orderIndex = 23, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Attention here, this topic is very important…"),
                ContentSeed("EXAMPLE", "• に (ni)\n• で (de)\n• へ (e)"),
                ContentSeed("TEXT", "…are the most commonly used 助詞 (Joshi) that often relate to locations, movement, or time. You need to learn how to distinguish them based on whether you are showing…"),
                ContentSeed("EXAMPLE", "• destination/direction?\n• static location of existence?\n• place where an action happens?\n• specific time?\n• means/tool.?"),

                ContentSeed("HEADER", "Direction & Destination"),
                ContentSeed("TEXT", "Both へ and に are used with movement verbs like 行きます (go), 来ます (come), and 帰ります (return), but also giving each a distinct role."),
                ContentSeed("TEXT", "へ (e) — The most polite way of describing the direction of movement, emphasizes heading toward a destination, such as…"),
                ContentSeed("EXAMPLE", "家へ 帰ります\n(I return home)"),
                ContentSeed("TEXT", "に (ni) — marks the specific destination you go or come to, including when stating your purpose for going, such as"),
                ContentSeed("EXAMPLE", "パーティーに 行きますか\n(Are you going to the party?)\nor\nコンビニへ 本 を 買いに 行きます\n(I go to the convenience store to buy a book)"),

                ContentSeed("HEADER", "Location of Existence vs. Location of Action"),
                ContentSeed("TEXT", "に (ni) and で (de) are one of the most important contrasts in N5 grammar, に marks where something or someone exists, while で marks where an action takes place. "),
                ContentSeed("TEXT", "に — shows where a person, animal, or thing is located, such as…"),
                ContentSeed("EXAMPLE", "つくえの 上に 本が あります\n(There is a book on the desk)\n or \nあそこに 山田さんが います\n(Mr. Yamada is over there)"),
                ContentSeed("TEXT", "で (de) — shows the place where someone performs an activity (studying, eating, buying, playing), such as…"),
                ContentSeed("EXAMPLE", "部屋で 勉強します\n(I study in my room)\nor\nあのみせで コートを 買いました\n(I bought a coat at that store)"),

                ContentSeed("HEADER", "Other Key Uses of に (ni) vs. で (de)"),
                ContentSeed("TEXT", "Beyond location and destination there are also three more essential uses for に..."),
                ContentSeed("TEXT", "Specific point in time: attached to exact times, days, and dates, such as…\n"),
                ContentSeed("EXAMPLE", "今朝、7時に 起きました \n" +
                        "(This morning, I woke up at 7 o'clock) \n" +
                        "\n" +
                        "or \n" +
                        "\n" +
                        "8月15日に まんがの てんらん会を 見に 行きませんか \n" +
                        "(Won't you go see the manga exhibition on August 15th?) "),
                ContentSeed("TEXT", "Boarding vehicles (N + に + 乗ります): marks the vehicle you get onto, such as…\n"),
                ContentSeed("EXAMPLE", "バスに 乗ります \n" +
                        "(I get on the bus) \n" +
                        "\n" +
                        "or \n" +
                        "\n" +
                        "森下駅まで 行って、地下鉄に 乗りました \n" +
                        "(I went to Morishita Station and got on the subway) "),
                ContentSeed("TEXT", "Target/Recipient of an action: marks the person you meet, ask, or receive something from, such as…\n"),
                ContentSeed("EXAMPLE", "先生に 聞きます \n" +
                        "(I ask the teacher)\n" +
                        "\n" +
                        "or\n" +
                        "\n" +
                        "兄に チケットを 2まい もらいました \n" +
                        "(I received two tickets from my older brother) ")
            )
        ),
        TopicSeed(
            topicId = 24, themeId = 2, levId = 1, title = "と", orderIndex = 24, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, the particle と (to) is placed after a noun to connect items together or to show who you do an action with. At the JLPT N5 level, there are two main uses for と, along with an important quotation/naming pattern (〜という〜)."),

                ContentSeed("HEADER", "Connecting Nouns Exhaustively (\"And\")"),
                ContentSeed("TEXT", "When listing nouns, と connects items as a complete, exhaustive list, meaning \"A and B,\" and nothing else implied…"),
                ContentSeed("EXAMPLE", "本とペンを 買いました\n(I bought a book and a pen)"),
                ContentSeed("TEXT", "From the sentence we know that a book and a pen was bought, the item listed using と. But at the same time, と also\njoins two objects, for example…"),
                ContentSeed("EXAMPLE", "レストランと 病院の 間\n(Between the restaurant and the hospital)"),

                ContentSeed("HEADER", "Doing an Action Together (\"With\")"),
                ContentSeed("TEXT", "When placed after a person or animal, と shows the partner with whom you perform an action. The first would be the accompaniment, for example…"),
                ContentSeed("EXAMPLE", "私は友達と...\n(I’m with my friend…)"),
                ContentSeed("TEXT", "From here, と joins the event between me and my friend, so if someone asks me…"),
                ContentSeed("EXAMPLE", "だれと ご飯を 食べますか ？\n(Who do you eat with?)"),
                ContentSeed("TEXT", "I can just simply reply…"),
                ContentSeed("EXAMPLE", "私は友達と ご飯をたべました。\n(I had my meal with my friend…)"),
                ContentSeed("TEXT", "Related Pattern「A という B」 (Called / Named) と also appears inside the set expression 「A という B」, which is used to introduce the name of a person, place, or thing that the listener (or speaker) is not familiar with. For example you want to introduce someone…"),
                ContentSeed("EXAMPLE", "あの人は「平澤」という ところです\n(The person over there is \"Hirazawa\")"),
                ContentSeed("TEXT", "Another way of using と is another most common way to express what you heard from the speaker, which is と言いまし た for example…"),
                ContentSeed("EXAMPLE", "先生は「明日は休みです」と言いました。\n(The teacher said “Tomorrow is holiday”)"),
                ContentSeed("TEXT", "In the sentence, 言う means “ to say/tell”, 言いました is “already told”. Hence, と in the sentence is ]to refer to what the 先生 (teacher) said, or simply refer it as the sentence was said by teacher.")
            )
        ),
        TopicSeed(
            topicId = 25, themeId = 2, levId = 1, title = "Additional Particles", orderIndex = 25, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember those classic N5 particle building blocks we tackled earlier…\n"),
                ContentSeed("EXAMPLE", "は and が "),
                ContentSeed("TEXT", "Which set the stage and shining spotlights on your sentences? They give you the basic skeleton, but in real life Japanese speakers snap on a set of high utility \"modifier particles\" to add extras, give non-exhaustive examples, offer choices, and set strict limits…\n"),

                ContentSeed("HEADER", "も — \"Also / Too\"\n"),
                ContentSeed("TEXT", "Think of も as a \"me too!\" sticker that replaces は, が, or を when the same statement applies to an additional person or thing…\n"),
                ContentSeed("EXAMPLE", "Noun + も..."),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "パンダも いますよ。 \n" +
                        "(There are pandas too, you know!)"),
                ContentSeed("TEXT", "Attach も to a question word + negative verb to mean \"not at all / nobody / nowhere\" …\n"),
                ContentSeed("EXAMPLE", "公園に だれも いません \n" +
                        "(There is nobody in the park.)"),

                ContentSeed("HEADER", "や — \"And ~, “\n"),
                ContentSeed("TEXT", "When listing items, と (and) lists everything completely…\n"),
                ContentSeed("EXAMPLE", "AとB = A and B, nothing else"),
                ContentSeed("TEXT", "When you just want to name a few examples out of many, snap in や, often paired with など " + '"' + "etc." + '"' + " at the end of the list, for example…\n"),
                ContentSeed("EXAMPLE", "Noun A + や + Noun B + (など)"),
                ContentSeed("EXAMPLE", "お菓子や お酒などを 買いました。 \n" +
                        "(I bought snacks, alcohol, and things like that.)"),

                ContentSeed("HEADER", "か— \"Or\"\n"),
                ContentSeed("TEXT", "You already know か at the end of a sentence turns it into a question (ありますか。). When you put か between two nouns, it turns into \"or\"...\n"),
                ContentSeed("EXAMPLE", "Noun A + か + Noun B"),
                ContentSeed("TEXT", "For example, \n"),
                ContentSeed("EXAMPLE", "朝ご飯は パンか ご飯を 食べます。\n" +
                        " (For breakfast, I eat bread or rice.)"),

                ContentSeed("HEADER", "だけ — \"Only / Just\" "),
                ContentSeed("TEXT", "When you want to draw a strict boundary around a quantity, time, or item \"nothing more than this!\" attach だけ right after a noun or number + counter…"),
                ContentSeed("EXAMPLE", "Noun / Counter + だけ"),
                ContentSeed("TEXT", "For example, \n"),
                ContentSeed("EXAMPLE", "りんごを 1つだけ 買いました。\n" +
                        "(I bought only 1 apple.)")
            )
        ),
        TopicSeed(
            topicId = 26, themeId = 2, levId = 1, title = "Possession & Relationship", orderIndex = 26, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember those classic N5 particle building blocks we just mastered? Japanese speakers rely on one single, super-glue particle to link two nouns together…\n"),
                ContentSeed("EXAMPLE", "の"),

                ContentSeed("HEADER", "Ownership & Possession\n"),
                ContentSeed("TEXT", "The most famous job of の is showing who owns what. Just put the owner first, snap on の, and put the item second…\n"),
                ContentSeed("EXAMPLE", "Owner (Noun 1) + の + Thing (Noun 2)"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "これは 私の 本です。 \n" +
                        "(This is my book.)"),

                ContentSeed("HEADER", "Category, Material, Origin & Affiliation"),
                ContentSeed("TEXT", "Here is where English uses adjectives or prepositions like \"a Japanese car\", \"a paper cup\", \"a student of ABK\", while Japanese simply snaps two nouns together with の, for example…\n"),
                ContentSeed("EXAMPLE", "あれは 日本の 車ですか。 \n" +
                        "(Is that a Japanese car?)"),
                ContentSeed("EXAMPLE", "紙の コップと 100円の ノートを 買いました。\n" +
                        "(I bought a paper cup and a 100-yen notebook.)"),

                ContentSeed("HEADER", "Dropping the Second Noun\n"),
                ContentSeed("TEXT", "There’s a huge conversational lifesaver, when both people already know what noun you are talking about like umbrella, car, or dictionary, you drop the second noun and let の stand in as \"one\"...\n"),
                ContentSeed("EXAMPLE", "Noun 1 + の + Noun 2 → Noun 1 + の"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "A: これは だれの ペンですか。 \n" +
                        "(Whose pen is this?)\n" +
                        "\n" +
                        "B: 先生のです。 \n" +
                        "(It's the teacher's [pen].)"),
                ContentSeed("TEXT", "You can even attach の after い-adjectives and な-adjectives to mean \"the [adjective] one\"...\n"),
                ContentSeed("EXAMPLE", "この 黒いの = \"this black one\"\n" +
                        "もっと 安いの = \"a cheaper one\"\n" +
                        "じょうぶなの = \"a sturdy one\""),

                ContentSeed("HEADER", "Classic Trap Alert\n"),
                ContentSeed("TEXT", "Never put の between an い-adjective and a noun! Only Nouns use の before another noun like な-adjectives use な, and い-adjectives attach directly…\n"),
                ContentSeed("EXAMPLE", "❌ 大きいの かばん\n" +
                        "⭕ 大きい かばん \n" +
                        "(a big bag)"),
                ContentSeed("TEXT", "Don’t worry, as for the adjectives, we will discuss further more in the topics later…\n")

            )
        ),
        TopicSeed(
            topicId = 27, themeId = 2, levId = 1, title = "Question Words", orderIndex = 27, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine this, you learned how to express your name, you would like to know what’s your friend’s name, what’re you going to say? Remember you learned these?\n"),
                ContentSeed("EXAMPLE", "どこ\n" +
                        "どちら\n" +
                        "どれ\n" +
                        "…"),
                ContentSeed("TEXT", "Yes, these are the question words, but of course, you need more to master asking questions…\n"),

                ContentSeed("HEADER", "Question Words Stay in Place\n"),
                ContentSeed("TEXT", "Unlike English, where you yank question words to the very front of the sentence…\n"),
                ContentSeed("EXAMPLE", "\"What is this?\"\n" +
                        "\"How much is it?\""),
                ContentSeed("TEXT", "In Japanese, you just drop the question word right into the exact spot where the answer goes, and tack か onto the end of the sentence, like…\n"),
                ContentSeed("EXAMPLE", "Not Questioning: テストは 来週の木曜日 です。\n" +
                        "(The test is next Thursday.)"),
                ContentSeed("EXAMPLE", "Question: テストは いつ ですか。 \n" +
                        "(When is the test?)"),

                ContentSeed("HEADER", "何 (なに / なん)\tWhat\n"),
                ContentSeed("EXAMPLE", "A: それは 何の ざっしですか。\n" +
                        " (What kind of magazine is that?)\n" +
                        "\n" +
                        "B: 車の ざっしです。 \n" +
                        "(It's a car magazine.)"),

                ContentSeed("HEADER", "誰 (だれ) Who\n"),
                ContentSeed("TEXT", "Or you can use どなた for more polite tone… \n"),
                ContentSeed("EXAMPLE", "A: あの 方は どなたですか。\n" +
                        " (Who is that person? )\n" +
                        "\n" +
                        "B: 西川さんです。 \n" +
                        "(It's Mr. Nishikawa.)"),

                ContentSeed("HEADER", "いつ When\n"),
                ContentSeed("EXAMPLE", "A: これは いくらですか。\n" +
                        " (How much is this?)\n" +
                        "\n" +
                        "B: 350円です。"),

                ContentSeed("HEADER", "いくら\tHow much\n"),
                ContentSeed("EXAMPLE", "A: これは いくらですか。\n" +
                        " (How much is this?)\n" +
                        "\n" +
                        "B: 350円です。")
            )
        ),
        TopicSeed(
            topicId = 28, themeId = 2, levId = 1, title = "Action Forms", orderIndex = 28, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Right here, we will deeply talk about the verbs. 動詞 (Dōshi) change their endings to show tense (present/future/past) and politeness. ます-form is a polite way to express the verb, which is the standard polite way to talk about daily habits, actions and future plans."),

                ContentSeed("HEADER", "The 4 Basic Polite Verb Endings (ます-form)"),
                ContentSeed("TEXT", "The original form of the word is called 辞書形 (JiShoKei), also known as dictionary form. All you need to learn is is changing the dictionary form to the action form with the tricks below…"),

                ContentSeed("HEADER", "〜ます (Present / Future Affirmative): "),
                ContentSeed("TEXT", "used for habits and future actions, such as…"),
                ContentSeed("EXAMPLE", "毎朝、コーヒーを 飲みます \n (Every morning, I drink coffee)"),

                ContentSeed("HEADER", "〜ません (Present / Future Negative): "),
                ContentSeed("TEXT", "used when you do not or will not do an action, such as…"),
                ContentSeed("EXAMPLE", "いいえ、行きません\n (No, I will not go)\n"),

                ContentSeed("HEADER", "〜ました (Past Affirmative):"),
                ContentSeed("TEXT", "used for completed actions in the past, such as…\n"),
                ContentSeed("EXAMPLE", "きのう 買いました\n(I bought it yesterday)"),

                ContentSeed("HEADER", "〜ませんでした (Past Negative):"),
                ContentSeed("TEXT", "used when you did not do an action in the past, such as…"),
                ContentSeed("EXAMPLE", "いいえ、見ませんでした \n (No, I did not watch it)\n"),

                ContentSeed("HEADER", "\"イ-ます\" Verbs"),
                ContentSeed("TEXT", "Most verbs that have an \"i\" sound (い, き, ぎ, し, ち, に, び, み, り) right before ます..."),
                ContentSeed("EXAMPLE", "う → い + ます: いう → いいます (say) "),
                ContentSeed("EXAMPLE", "く → き + ます: かく → かきます (write) "),
                ContentSeed("EXAMPLE", "ぐ → ぎ + ます: ぬぐ → ぬぎます (take off)"),
                ContentSeed("EXAMPLE", "す → し + ます: はなす → はなします (speak)"),
                ContentSeed("EXAMPLE", "つ → ち + ます: たつ → たちます (stand)"),
                ContentSeed("EXAMPLE", "ぬ → に + ます: しぬ → しにます (die)"),
                ContentSeed("EXAMPLE", "ぶ → び + ます: あそぶ → あそびます (play)"),
                ContentSeed("EXAMPLE", "む → み + ます: よむ → よみます (read)"),
                ContentSeed("EXAMPLE", "る → り + ます: かえる → かえります (return home)"),

                ContentSeed("HEADER", "\"エ-ます\" Verbs"),
                ContentSeed("TEXT", "All Group 2 verbs end in 「る」 in their dictionary form (preceded by an e or i sound). You do not change any rows—just drop る and replace it with ます:"),
                ContentSeed("EXAMPLE", "「〜える」: たべる → たべます (eat) "),
                ContentSeed("EXAMPLE", "「〜いる」: おきる → おきます (wake up)"),

                ContentSeed("HEADER", "Irregular Verbs"),
                ContentSeed("TEXT", "There are only two irregular verbs along with Noun + します action verbs…"),
                ContentSeed("EXAMPLE", "くる → きます (come)"),
                ContentSeed("EXAMPLE", "する → します (do)"),
                ContentSeed("TEXT", "including Noun + する verbs like…"),
                ContentSeed("EXAMPLE", "べんきょうする → べんきょうします (study)"),
                ContentSeed("TEXT", "You don’t need to memorize all of the verbs, you will get used to it once you practice more in the upcoming lessons, all\nyou need is the concept of how the word changes. So next time if you come across an uncertain word, ask yourself…"),
                ContentSeed("EXAMPLE", "Does it end in る? "),
                ContentSeed("EXAMPLE", "Does it end in くる or する? → Change to きます or します."),
                ContentSeed("EXAMPLE", "Does it end in anything other than る (う, く, ぐ, す, つ, ぬ, ぶ, む)?")
            )
        ),
        TopicSeed(
            topicId = 29, themeId = 2, levId = 1, title = "Ongoing Actions & States", orderIndex = 29, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "When you want to describe an action that is happening right now, or a state of being that continues over time, Japanese uses the ~ていらっしゃる / ~ている form…"),
                ContentSeed("EXAMPLE", "V-て + います"),
                ContentSeed("HEADER", "Current Continuous Actions"),
                ContentSeed("TEXT", "Showing what someone is doing at this exact moment…"),
                ContentSeed("EXAMPLE", "いま、本を 読んで います。\n(I am reading a book right now.)")
            )
        ),
        TopicSeed(
            topicId = 30, themeId = 2, levId = 1, title = "Frequency & Degree", orderIndex = 30, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Expressing how often you do something or to what degree you possess a quality relies on frequency adverbs like いつも (always), とても (very), and あまり (not very)."),
                ContentSeed("HEADER", "Common Frequency Adverbs"),
                ContentSeed("TEXT", "Always, sometimes, and never…"),
                ContentSeed("EXAMPLE", "いつも (always)\nときどき (sometimes)\nあまり + 否定 (not very)")
            )
        ),
        TopicSeed(
            topicId = 31, themeId = 2, levId = 1, title = "Negation Form", orderIndex = 31, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, the ない-form (ない形) is the plain negative form of a verb, used to say that someone does not or will not do an action…\n"),
                ContentSeed("EXAMPLE", "たべます  → たべない\n(will eat → don't eat)\n"),
                ContentSeed("EXAMPLE", "ない-form make negative requests (〜ない) but also to make you speak politely when you ask someone not to do something, you must learn to say ~でください. But don’t worry, the ない-form directly from the 辞書形 using three rules based on the verb group.\n"),

                ContentSeed("HEADER", "\"イ-ます\" Verbs"),
                ContentSeed("TEXT", "Shift the final \"u\" sound down to the \"a\" sound in the same hiragana row and attach ない — with one crucial exception: verbs ending in う change to わ (not あ) before ない."),
                ContentSeed("EXAMPLE", "う → わない: いう → いわない (not say) "),
                ContentSeed("EXAMPLE", "く → かない: かく → かかない (not write)"),
                ContentSeed("EXAMPLE", "ぐ → がない: ぬぐ → ぬがない (not take off) "),
                ContentSeed("EXAMPLE", "す → さない: はなす → はなさない (not speak)"),
                ContentSeed("EXAMPLE", "つ → たない: たつ → たたない (not stand)"),
                ContentSeed("EXAMPLE", "ぬ → なない: しぬ → しなない (not die)"),
                ContentSeed("EXAMPLE", "ぶ → ばない: あそぶ → あそばない (not play) "),
                ContentSeed("EXAMPLE", "む → まない: よむ → よまない (not read)"),
                ContentSeed("EXAMPLE", "る → らない: かえる → かえらない (not return) "),

                ContentSeed("HEADER", "\"エ-ます\" Verbs"),
                ContentSeed("EXAMPLE", "たべる → たべない (not eat)"),
                ContentSeed("EXAMPLE", "ねる → ねない (not sleep)"),
                ContentSeed("EXAMPLE", "おきる → おきない (not wake up)"),
                ContentSeed("EXAMPLE", "みる → みない (not see/watch)"),
                ContentSeed("EXAMPLE", "あびる → あびない (not take a shower)"),

                ContentSeed("HEADER", "Irregular Verbs"),
                ContentSeed("EXAMPLE", "くる → こない (not come)"),
                ContentSeed("EXAMPLE", "する → しない (not do)"),

                ContentSeed("HEADER", "But when it comes to あります"),
                ContentSeed("TEXT", "Plain negative form of あります which means exist or have is simply ない not あらない which sound rediculous. Or if you want to be polite, just say ありません. So keep in mind…\n"),
                ContentSeed("EXAMPLE", "~あります → ~ない / ~ありません"),
                ContentSeed("TEXT", "But don’t worry, we will talk about this later…\n"),

                ContentSeed("HEADER", "When Asking Someone Not To"),
                ContentSeed("TEXT", "To ask someone not to do something, often paired with the particle は or が for contrast…\n"),
                ContentSeed("EXAMPLE", "ここで およがないでください \n (Please do not swim here) "),
                ContentSeed("TEXT", "or"),
                ContentSeed("EXAMPLE", "本は見ないでください \n (Please do not look at your book) "),
                ContentSeed("TEXT", "But when speaking casually with friends or family instead of polite 〜ません, for example…\n"),
                ContentSeed("EXAMPLE", "行きません (polite) → 行かない (plain/casual) "),

                ContentSeed("HEADER", "Sometimes it’s an invitation:\n"),
                ContentSeed("TEXT", "Used with rising intonation in casual speech to invite a friend to do something…\n"),
                ContentSeed("EXAMPLE", "公園で おべんとう、食べない? \n (Won't you eat a bento at the park?)"),
                ContentSeed("TEXT", "From here, you’re not being told “not to eat at the park near the station”, you’re being invited to eat together with the park. \n")
            )
        ),
        TopicSeed(
            topicId = 32, themeId = 2, levId = 1, title = "Past Tense", orderIndex = 32, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, expressing events that have already happened relies on two plain past forms…"),
                ContentSeed("EXAMPLE", "The た-form (た形) → for past affirmative actions\n The なかった-form → for past negative actions\n"),

                ContentSeed("HEADER", "How to Conjugate into the た-form \n"),
                ContentSeed("TEXT", "〜う / 〜つ / 〜る → 〜った\n"),
                ContentSeed("EXAMPLE", "いう → いった (said) \n" +
                        "たつ → たった (stood)\n" +
                        "かえる → かえった (returned)\n" +
                        "もつ → もった (held)"),
                ContentSeed("TEXT", "〜む / 〜ぶ / 〜ぬ → 〜んだ\n"),
                ContentSeed("EXAMPLE", "あそぶ → あそんだ (played)\n" +
                        "しぬ → しんだ (died) \n" +
                        "よぶ → よんだ (called)"),
                ContentSeed("TEXT", "〜く → 〜いた\n"),
                ContentSeed("EXAMPLE", "" +
                        "かく → かいた (wrote)\n" +
                        "あるく → あるいた (walked)\n" +
                        "\n"
                ),
                ContentSeed("TEXT", " Of course the exception we’ve been talking about: いく (to go) → いった (went)\n"),
                ContentSeed("TEXT", "〜ぐ → 〜いだ\n"),
                ContentSeed("EXAMPLE", "ぬぐ → ぬいだ (took off)"),
                ContentSeed("TEXT", "〜す → 〜した\n"),
                ContentSeed("EXAMPLE", "はなす → はなした (spoke)"),
                ContentSeed("TEXT", "~る → ~た \n"),
                ContentSeed("EXAMPLE", " たべる → たべた (ate)\n" +
                        "おりる → おりた (got off)\n" +
                        "いる → いた (existed) "),

                ContentSeed("TEXT", "But of course, there will be irregular forms like…\n"),
                ContentSeed("EXAMPLE", "くる → きた (came)\n" +
                        "する → した (did)"),
                ContentSeed("TEXT", "So based on what we learned previously, any verbs that end with ~する, will just be simply changed to ~した. For example…\n"),
                ContentSeed("EXAMPLE", "勉強する (study) → 勉強した (studied)"),

                ContentSeed("HEADER", "How to Conjugate into the なかった-form \n"),
                ContentSeed("TEXT", "To form the plain past negative なかった-form, take the verb's ない-form and change the final 〜い to 〜かっ, replacing polite 〜ませんでした. For example…\n"),
                ContentSeed("EXAMPLE", "いかない → いかなかった (didn’t go) "),
                ContentSeed("EXAMPLE", "たべない → たべなかった (didn’t eat) "),
                ContentSeed("EXAMPLE", "こない → こなかった (didn’tcome)"),
                ContentSeed("EXAMPLE", "しない → しなかった (did not do) "),
                ContentSeed("EXAMPLE", "ありませんでした → なかった (didn’t exist / didn’t have) "),

                ContentSeed("HEADER", "Important Grammar Rule: \n"),
                ContentSeed("TEXT", "Past Tense with Nouns and Adjectives but when speaking casually about the past without verbs or plain past forms for adjectives and nouns…\n"),
                ContentSeed("TEXT", "い-adjectives: \n"),
                ContentSeed("EXAMPLE", "おおきかったです → おおきかった (was big) \n" +
                        "おおきくなかったです → おおきくなかった (was not big)"),
                ContentSeed("TEXT", "な-adjectives: \n"),
                ContentSeed("EXAMPLE", "しずかでした → しずかだった (was quiet) \n" +
                        "しずかじゃありませんでした → しずかじゃなかった (was not quiet)"),
                ContentSeed("TEXT", "Nouns"),
                ContentSeed("EXAMPLE", "あめでした → あめだった (was rain) \n" +
                        "あめじゃありませんでした → あめじゃなかった (was not rain)")
                )
        ),
        TopicSeed(
            topicId = 33, themeId = 2, levId = 1, title = "Existence", orderIndex = 33, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, describing whether something or someone exists and stating where they are located requires choosingbetween two different verbs. This chapter will be simple if you firstly understand the purpose of each…"),
                ContentSeed("EXAMPLE", "あります (arimasu): For non-living things, places, and events\n います (imasu): For living things, people and animals"),
                ContentSeed("TEXT", "There are four patterns depending on whether you are introducing what is in a place or stating where a specific thing/person is located:"),
                ContentSeed("TEXT", "Pattern 1: Place + に + Thing + が + あります, used when describing what exists in a location, such as…\n"),
                ContentSeed("EXAMPLE", "れいぞうこの 中に 牛乳や たまごなどが あります \n" +
                        "(Inside the refrigerator, there is milk, eggs, etc.) "),
                ContentSeed("TEXT", "Pattern 2: Place + に + Person / Animal + が + います, used when stating who or what animal is in a location, such as…\n"),
                ContentSeed("EXAMPLE","あそこに 山田さんが います \n" +
                        "(Mr. Yamada is over there) "),
                ContentSeed("TEXT", "Pattern 3: Thing + は + Place + に + あります, used when the object is already the topic and you want to state its location, such as…\n"),
                ContentSeed("EXAMPLE", "A: カメラは どこに ありますか?\n (A: Where is the camera?) \n\n B: かばんの 中に あります。\n(B: It is inside the bag.) "),
                ContentSeed("TEXT", "Pattern 4: Person / Animal + は + Place + に + います, used when the person or animal is the topic and you want to state where they are, such as…\n"),
                ContentSeed("EXAMPLE", "A: 山田さんは どこに いますか?\n (A: Where is Mr. Yamada?) \n\n  B: あそこに います。 \n\n(B: He is over there.) \n \n"),

                ContentSeed("HEADER", "What if You Wanna Say Don’t Have?\n"),
                ContentSeed("EXAMPLE", "あります → ありません (polite negative) / ない (plain negative"),
                ContentSeed("EXAMPLE", "います → いません (polite negative) / いない (plain negative) "),

                ContentSeed("HEADER", "What if You Wanna Say It’s Already There?\n"),
                ContentSeed("EXAMPLE", "あります → あった (plain past) / なかった (plain past negative) "),
                ContentSeed("EXAMPLE", "います → いた (plain past) / いなかった (plain past negative) "),

                ContentSeed("HEADER", "When it Comes To Essential Location\n"),
                ContentSeed("TEXT", "To describe exact positions with あります and います, place の after the reference object…\n"),
                ContentSeed("TEXT", "Basic directions & positions: \n"),
                ContentSeed("EXAMPLE", "つくえの 上に 本が あります \n" +
                        "(There is a book on the desk) "),
                ContentSeed("TEXT", "Proximity & between: \n"),
                ContentSeed("EXAMPLE", "車のそばに 犬が います \n" +
                        "(There is a dog beside the car) "),
                ContentSeed("TEXT", "Compass directions: \n"),
                ContentSeed("EXAMPLE", "大阪の 北に 京都が あります \n" +
                        "(To the north of Osaka is Kyoto) "),

                ContentSeed("HEADER", "Polite Variations That You Must Know\n"),
                ContentSeed("TEXT", "Imagine when asking a shop clerk if an item is in stock, you say…\n"),
                ContentSeed("EXAMPLE", "電子辞書、ありますか。\n" +
                        "(Do you have electronic dictionaries? )"),
                ContentSeed("TEXT", "The clerk replies politely using ございます, you probably hear them say…\n"),
                ContentSeed("EXAMPLE", "はい、ございます。\n" +
                        "(Yes, we have them)"),
                ContentSeed("TEXT", "ございます is the most common way of speaking when communicating with the guest, even though あります can be understood well, yet polite way of speaking delights the customers. \n"),

                ContentSeed("HEADER", "One More Thing…\n"),
                ContentSeed("TEXT", "I might being talkative, but you need to be careful when you use it with に and で. But in short. always use に for the location where something/someone exists…\n"),
                ContentSeed("EXAMPLE", "教室に います\n" +
                        "(In the classroom)"),
                ContentSeed("TEXT", "Never で which is only for where an action takes place. Because when you use で, a certain action must be performed like study or reading.\n")
            )
        ),
        TopicSeed(
            topicId = 34, themeId = 2, levId = 1, title = "Desire", orderIndex = 34, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, expressing what you want depends on whether you are asking for a physical object (noun) or expressing a wish to do an action (verb). From here, you will learn how to use 〜がほしいです and 〜たいです correctly…\n"),

                ContentSeed("HEADER", "Wanting a Thing (Noun): 〜がほしいです\n"),
                ContentSeed("TEXT", "When you want to express that you want something like an object, just stick to this formula…\n"),
                ContentSeed("EXAMPLE", "N + が + ほしいです "),
                ContentSeed("TEXT", "For example, \n"),
                ContentSeed("EXAMPLE", "私は 新しい パソコンが ほしいです \n" +
                        "(I want a new PC) "),
                ContentSeed("TEXT", "Just remember, never use with verbs. Do not attach がほしいです to an action.\n"),

                ContentSeed("HEADER", "Wanting to Do an Action (Verb): 〜たいです\n"),
                ContentSeed("TEXT", "When you want to express that you want to do something like an action to perform, stick to this formula…\n"),
                ContentSeed("EXAMPLE", "V-ます + たいです"),
                ContentSeed("TEXT", "For example,\n"),
                ContentSeed("EXAMPLE", " のみます → のみたいです\n\n" +
                        "私は ミルクが 飲みたいです \n(I want to drink milk) "),
                ContentSeed("TEXT", "By using the particles が or 를 with 〜たいです, you can mark the object of the action with either が or を...\n"),
                ContentSeed("EXAMPLE", "まんがが 読みたいです\n" +
                        "(I want to reading the comic)"),
                ContentSeed("EXAMPLE", " 映画を 見たいです \n" +
                        "(I want to watch movie)"),

                ContentSeed("HEADER", "Conjugating Both Like い-Adjectives\n"),
                ContentSeed("TEXT", "Both ほしい and 〜たい conjugate in the exact same way as an い-adjective. To express the affirmation, you should use…\n"),
                ContentSeed("EXAMPLE", "~ほしいです\n" +
                        "~たいです"),
                ContentSeed("TEXT", "But when it comes to past negatives, you should use ほしくないです/ほしくありません or 〜たくないです/〜たくありません..\n"),
                ContentSeed("EXAMPLE", "まんががほしくないです\n" +
                        "(I don’t want to have the comic)"),
                ContentSeed("EXAMPLE", "まんがが 読みたくありません\n" +
                        "(I don’t want to read the comic)"),
                ContentSeed("TEXT", "When you want to describe something that already wanted, use the past affirmative like ほしかったです  and  〜たかったです...\n"),
                ContentSeed("EXAMPLE", "まんががほしかったです\n" +
                        "(I always want to have the comic)"),
                ContentSeed("EXAMPLE", "まんがが 読みたかったです\n" +
                        "(I always want to read the comic)"),
                ContentSeed("TEXT", "But when you want to describe something that you never wanted, normally to express regrets, use the past negative like ほしくなかったです/ほしくありませんでした and 〜たくなかったです/〜たくありませんでした...\n"),
                ContentSeed("EXAMPLE", "まんががほしくありませんでした\n" +
                        "(I never wanted to have the comic)"),
                ContentSeed("EXAMPLE", "まんがが 読みたくありませんでした\n" +
                        "(I never wanted to read the comic)"),

                ContentSeed("HEADER", "4 Crucial Grammar & Politeness Rules\n"),
                ContentSeed("TEXT", "Use these forms for your own wishes—do not use them to state another person's desire. \n"),
                ContentSeed("TEXT", "Past tense (ほしかったです / 〜たかったです) expresses regret. Often used when you wanted something or wanted to do something in the past, but couldn't get it or do it. \n"),
                ContentSeed("TEXT", "Be careful with direct negatives (ほしくないです / 〜たくないです). Saying \"I don't want it\" or \"I don't want to do it\" directly sounds like a strong refusal and can be rude when declining an offer. \n"),
                ContentSeed("TEXT", "Never ever ask a superior or guest 〜がほしいですか or 〜たいですか. Directly asking \"Do you want...?\" can sound rude. \n")
            )
        ),
        TopicSeed(
            topicId = 35, themeId = 2, levId = 1, title = "Expressing Reason", orderIndex = 35, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine your friend invites you to play video games after school, and you want to turn them down nicely because you have a ton of homework tonight. If you just say:\n"),
                ContentSeed("EXAMPLE", "❌ 宿題があります。遊べません。\n" +
                        "(I have homework. I can't play.)"),
                ContentSeed("TEXT", "It sounds like two choppy, disconnected robot sentences. To glue your reason directly to your result, you use the magic \"because\" glue: \n"),
                ContentSeed("EXAMPLE", "～から"),

                ContentSeed("HEADER", "The Magic Formula\n"),
                ContentSeed("EXAMPLE", "[Reason] + から、[Result]"),
                ContentSeed("TEXT", "So if you want to tell your friend the exact reason, you may say…\n"),
                ContentSeed("EXAMPLE", "宿題がありますから、遊べません。\n" +
                        "(Because there is an exam, I’m going to study tonight.)"),
                ContentSeed("TEXT", "This is the most easiest way to express reason in N5, you can also use it in different situation…\n"),
                ContentSeed("EXAMPLE", "試験がありますから、今晩は勉強します。\n" +
                        "(Because there is an exam, I’m going to study tonight.) "),
                ContentSeed("EXAMPLE", "明日は休みですから、早く起きません。\n" +
                        "(Because tomorrow is a holiday, I’m not waking up early.) "),
                ContentSeed("TEXT", "But what is the actual meaning of から?\n"),

                ContentSeed("HEADER", "What is から?\n"),
                ContentSeed("TEXT", "If you watched Japanese anime or drama, or overheard their conversation, you might’ve heard…\n"),
                ContentSeed("EXAMPLE", "駅から帰ります\n" +
                        "(going home from the station)"),
                ContentSeed("TEXT", "The sentence using から to tell where’d the speaker going home from, but not expressing the reason. Because から literally means “from” or you can actually understand it as “since”...\n"),
                ContentSeed("EXAMPLE", "休みですから、学校へいきません。\n" +
                        "(Since it is holiday, I’m not going to school.)")
            )
        ),
        TopicSeed(
            topicId = 36, themeId = 2, levId = 1, title = "Time Expressions & Duration", orderIndex = 36, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Time expressions help anchor when events happen or how long they take. In N5, you'll learn words like まいにち (every day), けさ (this morning), and いま (now)."),
                ContentSeed("HEADER", "Common Time Expressions"),
                ContentSeed("TEXT", "Past, present, and future time markers…"),
                ContentSeed("EXAMPLE", "きのう (yesterday)\nきょう (today)\nあした (tomorrow)")
            )
        ),
        TopicSeed(
            topicId = 37, themeId = 2, levId = 1, title = "But/However", orderIndex = 37, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "Imagine your friend bakes you a giant, gorgeous chocolate cake. You take a bite and it tastes amazing, so you want to say…\n"),
                ContentSeed("EXAMPLE", " \"It's super delicious! However, I'm on a diet...\""),
                ContentSeed("TEXT", "Think of でも at the very beginning of a sentence like a traffic U-turn sign! You say one thing, stop with a period (。), and then start your next sentence with でも to flip the direction!\n"),
                ContentSeed("EXAMPLE", "[Your statement]。 でも、[Opposite / Surprising statement]"),
                ContentSeed("TEXT", "So for example, you want to reply to your friend…\n"),
                ContentSeed("EXAMPLE", "すごく美味しい！でも、ダイエット中なんだよね……\n" +
                        " (It's super delicious! However, I'm on a diet…)"),
                ContentSeed("TEXT", "Easy right? Let’s take a look at the other examples…\n"),
                ContentSeed("EXAMPLE", "今日は雨が降っています。でも、買い物に行きます。\n" +
                        "(It's raining today. But, I'm going shopping.)"),

                ContentSeed("HEADER", "There Are Others\n"),
                ContentSeed("TEXT", "Since you learned ~でも to connect the opposite statement, there are more ways to express “however/but” to make your tone more casual or formal…"),

                ContentSeed("HEADER", "～けど"),
                ContentSeed("TEXT", "Casual & friendly and used in everyday speech with friends or family. Attached directly to the end of the first clause to connect two halves into one sentence…\n"),
                ContentSeed("EXAMPLE", "[Your statement]けど、[Opposite / Surprising statement]"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "このケーキは高いけど、とてもおいしいです。\n" +
                        " (This cake is expensive, but it's very delicious.)"),

                ContentSeed("HEADER", "だが & しかし"),
                ContentSeed("TEXT", "Formal, serious or dramatic, normally used in novels, essays, news articles, and speeches, rarely used in casual conversation…\n"),
                ContentSeed("EXAMPLE", "[Your statement]。 だが/しかし、[Opposite / Surprising statement]"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "テストは難しかった。だが、合格した。 \n" +
                        "(The test was difficult. However, I passed.) "),

                ContentSeed("HEADER", "～が"),
                ContentSeed("TEXT", "This is the polite standard used in polite conversation, presentations, and formal writing…\n"),
                ContentSeed("EXAMPLE", "[Your statement]が、[Opposite / Surprising statement]"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "ハノイは東京よりずっと小さいですが、たくさん湖があります。\n" +
                        " (Hanoi is much smaller than Tokyo, but there are many lakes.) ")
            )
        ),
        TopicSeed(
            topicId = 38, themeId = 2, levId = 1, title = "Sequence & Order", orderIndex = 38, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "When describing the order of events or chronological sequences, words like それから (and then), 最初に (first), and 最後に (finally) are essential."),
                ContentSeed("HEADER", "Sequential Transition Words"),
                ContentSeed("TEXT", "Connecting clauses and ordering steps…"),
                ContentSeed("EXAMPLE", "さいしょに (first)\nそれから (then)\nさいごに (finally)")
            )
        ),
        TopicSeed(
            topicId = 39, themeId = 2, levId = 1, title = "Adjectives & Description", orderIndex = 39, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "You must have heard of the word…\n"),
                ContentSeed("EXAMPLE", "可愛い(かわいい)\n" +
                        "Kawaii"),
                ContentSeed("TEXT", "And yes, this is an adjective with the meaning of “cute” in Japanese. In Japanese, there are two common adjectives group:\n"),
                ContentSeed("TEXT", "い-adjectives (い形容詞): End in い \n"),
                ContentSeed("EXAMPLE", "たかい (High/expensive)\n" +
                        "よわい (Weak)\n" +
                        "とおい (Far)"),
                ContentSeed("TEXT", "な-adjectives (な形容詞): Do not end in い, but take な before a noun \n"),
                ContentSeed("EXAMPLE", "きれい (pretty)\n" +
                        "げんき (energetic)\n" +
                        "べんり (convinient)"),
                ContentSeed("TEXT", "Not—just—it—! In Japanese, the past tense concept also applied to adjectives. Like what was learned in your own languages, to express…\n"),
                ContentSeed("EXAMPLE", "“the book was expensive”"),
                ContentSeed("TEXT", " the “expensive book” has become something in the past. To fully understand how to apply, there are certain rules…\n"),

                ContentSeed("HEADER", "Present (affirmation): ~est\n"),
                ContentSeed("TEXT", "Uses ~です\n"),
                ContentSeed("EXAMPLE", "鈴木さんは しんせつです \n" +
                        "(Mr. Suzuki is kind) "),
                ContentSeed("TEXT", "This also applied to い-adjectives…\n"),
                ContentSeed("EXAMPLE", "富士山は きれいです \n" +
                        "(Mt. Fuji is pretty) "),

                ContentSeed("HEADER", "Present (negative):"),
                ContentSeed("TEXT", "Uses ~じゃないです  or  ~ではありません\n"),
                ContentSeed("EXAMPLE", "私のまちは便利ではありません 。\n" +
                        " (My town is inconvenient)"),
                ContentSeed("TEXT", "But when it comes to い-adjectives, you should use 〜くないです or / 〜くありません...\n"),
                ContentSeed("EXAMPLE", "この くるま は大きくありません \n" +
                        "(This car is not big) "),

                ContentSeed("HEADER", "Past (affirmation):"),
                ContentSeed("TEXT", "~でした  or ~だった\n"),
                ContentSeed("EXAMPLE", "きのうの 晩は しずかでした\n" +
                        "(Last night was quiet) "),
                ContentSeed("TEXT", "But when it comes to い-adjectives, you should drop the い and replace with 〜かったです or 〜かった...\n"),
                ContentSeed("EXAMPLE", "きのうは 楽しかったです \n" +
                        "(Yesterday was fun) "),

                ContentSeed("HEADER", "Past (negative):"),
                ContentSeed("TEXT", "~じゃなかったです or  ~じゃなかった\n"),
                ContentSeed("EXAMPLE", "きのうの 晩は しずかじゃなかったです\n" +
                        "(Last night was not quiet) "),
                ContentSeed("TEXT", "But when it comes to い-adjectives, you should drop the い and replace with〜くなかったです or 〜くなかった ...\n"),
                ContentSeed("EXAMPLE", "高くなかったです \n" +
                        "(It wasn't expensive) "),

                ContentSeed("HEADER", "Important Rule Reminder \n"),
                ContentSeed("TEXT", "Never add だ after an い-adjective in plain form like 大きい, never say 大きいだ, and never add の before a noun, say 大きい かばん, never 大きいのかばん\n")
            )
        ),
        TopicSeed(
            topicId = 40, themeId = 2, levId = 1, title = "Become", orderIndex = 40, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Expressing changes in state or transforming into something new utilizes the become construction: changing い-adjectives to ~く なる and な-adjectives/nouns to ~に なる."),
                ContentSeed("HEADER", "Transforming Adjectives & Nouns"),
                ContentSeed("TEXT", "How to say 'becomes [adjective/noun]'…"),
                ContentSeed("EXAMPLE", "さむく なる (becomes cold)\nげんきに なる (becomes healthy)")
            )
        ),
        TopicSeed(
            topicId = 41, themeId = 2, levId = 1, title = "Approximation", orderIndex = 41, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, expressing approximate amounts or rough estimates is primarily by using 〜くらい / 〜ぐらい and だいたい, whereas not very or not much would be using あまり. \n"),

                ContentSeed("HEADER", "Approximately — くらい \n"),
                ContentSeed("TEXT", "Attached right after a specific quantity, price, or length of time to show the number is an estimate rather than exact.\n"),
                ContentSeed("EXAMPLE", "りんごを ごこ くらい 買いました \n" +
                        "(I bought about 5 apples) "),
                ContentSeed("EXAMPLE", "毎日 2時間 ぐらい 勉強します \n" +
                        "(I study for about 2 hours every day) "),

                ContentSeed("HEADER", "Roughly — だいたい \n"),
                ContentSeed("TEXT", "Acts as an adverb placed before what you are describing to show an overall approximation or majority, without needing a specific counter. It can also be paired with くらい for an extra-rough number estimate.\n"),
                ContentSeed("EXAMPLE", "しゅくだい は だいたい おわりました \n" +
                        "(My homework is mostly finished) "),
                ContentSeed("EXAMPLE", "全部で だいたい 3,000円ぐらいです \n" +
                        "(In total, it is roughly about 3,000 yen)"),

                ContentSeed("HEADER", "Not Very — あまり \n"),
                ContentSeed("TEXT", "Acts as a negative-polarity adverb placed before an adjective or verb, never means \"approximately\" but it always softens a negative statement.\n"),
                ContentSeed("EXAMPLE", "この へや は あまり ひろくないです \n" +
                        "(This room is not very spacious) "),
                ContentSeed("EXAMPLE", "きのうは あまり 寝ませんでした \n" +
                        "(Yesterday, I did not sleep very much) "),

                ContentSeed("HEADER", "How to use it?\n"),
                ContentSeed("TEXT", "Ask yourself, do you have a specific number or time span (30分, 5枚, 1,000円)? \n"),
                ContentSeed("EXAMPLE", "Put くらい ight after it."),
                ContentSeed("TEXT", "Or are you saying something is \"mostly done\" or \"roughly understood\"? \n"),
                ContentSeed("EXAMPLE", "Put だいたい before the verb/phrase."),
                ContentSeed("TEXT", "Or is the sentence negative (〜ません / 〜ない) and you mean \"not very / not much\"? \n"),
                ContentSeed("EXAMPLE", "Put あまり before the verb or adjective. ")
            )
        ),
        TopicSeed(
            topicId = 42, themeId = 2, levId = 1, title = "Connecting Actions", orderIndex = 42, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Throughout the lessons, I believe you noticed the words like…\n"),
                ContentSeed("EXAMPLE", "行く\n" +
                        "行って"),
                ContentSeed("TEXT", "And yes, it is one of the complicated topics in Japanese. In Japanese, the て-form (て形) is the essential connector used to link multiple actions together in chronological order…\n"),
                ContentSeed("EXAMPLE", "ご飯を食べて、水を飲んで、学校に行きます\n" +
                        "(I eat a meal, drink water, and go to school)"),

                ContentSeed("HEADER", "て形"),
                ContentSeed("TEXT", "But don’t worry, there are certain rules for verbs, you have to notice the certain ending of the word, for example…\n"),
                ContentSeed("TEXT", "う, つ, る → って \n"),
                ContentSeed("EXAMPLE", "買う → 買って (buy)\n" +
                        "待つ → 待って (wait)\n" +
                        "帰り → 帰って (return home)"),

                ContentSeed("TEXT", " む, ぶ, ぬ→ んで:\n"),
                ContentSeed("EXAMPLE", "飲む → 飲んで (drink)\n" +
                        "遊ぶ → 遊んで (play)\n" +
                        "死ぬ → 死んで (die)"),

                ContentSeed("TEXT", "く → いて: \n"),
                ContentSeed("EXAMPLE", "書く → 書いて (write)\n" +
                        "聞く → 聞いて (listen / ask)\n" +
                        "行く → 行って (go)"),

                ContentSeed("TEXT", "ぐ → いde:\n"),
                ContentSeed("EXAMPLE", "急ぐ → 急いで (hurry)\n" +
                        "脱ぐ → 脱いで (take off)"),

                ContentSeed("TEXT", "す → して:"),
                ContentSeed("EXAMPLE", "話す → 話して (speak)\n" +
                        "消す → 消して (turn off)"),

                ContentSeed("TEXT", "Even though る will be changed to って, there are some verbs that will simply connect with て, for example…\n"),
                ContentSeed("EXAMPLE", "食べる → 食べて (eat)"),
                ContentSeed("EXAMPLE", "寝る → 寝て (sleep)"),
                ContentSeed("EXAMPLE", "起きる → 起きて (wake up)"),
                ContentSeed("EXAMPLE", "見る → 見て (see / watch)"),
                ContentSeed("EXAMPLE", "借りる → 借りて (borrow)"),

                ContentSeed("TEXT", "But of course, there are certain exceptions like…\n"),
                ContentSeed("EXAMPLE", "来る（くる） → 来て（きて） (come)"),
                ContentSeed("EXAMPLE", "する → して (do) / 勉強する → 勉強して (study)"),

                ContentSeed("HEADER", "Connecting Sequential Actions \n"),
                ContentSeed("TEXT", "Once you know the て-form of the verb, you may simply connect the action, for example…\n"),
                ContentSeed("EXAMPLE", "ご飯を 食べて、水を 飲んで、学校に 行って、本を読みます \n (I eat a meal, drink water, go to school and read the book) "),
                ContentSeed("TEXT", "The actions must happen in the exact order listed, you cannot reverse the order without changing the meaning. Never put past tense on the earlier verbs, never say…\n"),
                ContentSeed("EXAMPLE", "食べましたて、行きました..."),
                ContentSeed("TEXT", "The final verb sets the tense for every て-form verb before it. \n")
            )
        ),
        TopicSeed(
            topicId = 43, themeId = 2, levId = 1, title = "Tone Expression I", orderIndex = 43, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "In Japanese, sentence-ending particles (終助詞 — shūjoshi) sit at the very end of a sentence to show the speaker's attitude, emotion, or relationship to the listener's knowledge. They are used across every chapter to turn flat statements into natural conversation.\n"),

                ContentSeed("HEADER", "か — Question & Confirmation \n"),
                ContentSeed("TEXT", "Attaches to the end of a polite sentence (〜ですか / 〜ますか) to mark a question, confirmation, or choice. For example…\n"),
                ContentSeed("EXAMPLE", "お名前は 何ですか?\n" +
                        "(What is your name?) "),
                ContentSeed("EXAMPLE", "スミスさんですか?\n" +
                        "(You're Mr. Smith?) "),

                ContentSeed("HEADER", "ね — Seeking Agreement or Empathy\n"),
                ContentSeed("TEXT", "Used when the speaker assumes the listener shares the same feeling or already knows the information, inviting agreement. It gives a context of asking the listener \"Right? / Isn't it?\" to agree to the speaker's statement. \n"),
                ContentSeed("EXAMPLE", "今日は 暑いですね \n" +
                        "(It's hot today, isn't it?) "),
                ContentSeed("EXAMPLE", "そうですね\n" +
                        "(That's right….) "),

                ContentSeed("HEADER", "よ — Giving New Information, Advice, or Emphasis \n"),
                ContentSeed("TEXT", "Used when the speaker knows something the listener does not know, or wants to gently urge, warn, or reassure the listener. It gives a context of expressing to the listener \"You know / I'm telling you\" to inform certain criteria…\n"),
                ContentSeed("EXAMPLE", "ねこは 木の 上に いますよ \n" +
                        "(The cat is up in the tree, you know!) "),
                ContentSeed("EXAMPLE", "とても 親切な 人でしたよ \n" +
                        "(She was a very kind person, I tell you!) "),

                ContentSeed("HEADER", "よね — Checking / Confirming Something You Think Is True \n"),
                ContentSeed("TEXT", "Combines よ (speaker's belief) + ね (seeking confirmation). Used when you are fairly sure about a fact or memory, and want the listener to double-check or confirm it with you. It gives a context of expressing to the listener \"Right? / Don't you think?\" on confirming certain feelings and events…\n"),
                ContentSeed("EXAMPLE", "あしたは 休みですよね\n" +
                        " (Tomorrow is a holiday, right?) "),
                ContentSeed("EXAMPLE", "田中さんは もう 帰りましたよね \n" +
                        "(Mr. Tanaka already went home, right?) ")
            )
        ),
        TopicSeed(
            topicId = 44, themeId = 2, levId = 1, title = "Basic Communication", orderIndex = 44, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "When you go to Japan for an interview, you are asked to briefly introduce yourself. You probably asked…\n"),
                ContentSeed("EXAMPLE", "“What do I do?”"),
                ContentSeed("TEXT", "It’s very common to have such a problem as a language beginner, but all you need to do is calm down and start building sentences in your head…\n"),

                ContentSeed("HEADER", "Opening & Closing Greetings\n"),
                ContentSeed("TEXT", "Every Japanese self-introduction opens with a polite greeting and closes with a phrase asking for the listener's goodwill. To start a polite opening, usually Japanese people start with these phrases…\n"),
                ContentSeed("EXAMPLE", "こんにちは \"Nice to meet you.\" "),
                ContentSeed("EXAMPLE", "はじめまして \"It’s my first time seeing you\" "),
                ContentSeed("EXAMPLE", "どうぞ よろしく おねがいします \"Pleased to meet you / Please treat me well.\" "),

                ContentSeed("HEADER", "Name, Nationality & Occupation\n"),
                ContentSeed("TEXT", "Use the core pattern Topic + は + Noun + です to state your name, country, and job or school. This is where you apply what we’ve learned…\n"),
                ContentSeed("EXAMPLE", "私は [full name]\n" +
                        "(I am [full name])"),
                ContentSeed("EXAMPLE", "[full name] といいます\n" +
                        "(I am called [full name])"),
                ContentSeed("TEXT", "If you want to mention your nationality, you may just simply say, for example…\n"),
                ContentSeed("EXAMPLE", "マレーシア人です  \n" +
                        "(I am Malaysian.)"),
                ContentSeed("EXAMPLE", "日本人です  \n" +
                        "(I am Japanese.)"),
                ContentSeed("TEXT", "Or if you want to mention your occupation or role, you may say…\n"),
                ContentSeed("EXAMPLE", "今は学生です。 \n" +
                        "(I am currently a student.)"),
                ContentSeed("EXAMPLE", "トヨタの会社員です。\n" +
                        "(I am a company employee of Toyota.)"),

                ContentSeed("HEADER", "Talking About Hobbies & Interests\n"),
                ContentSeed("TEXT", "To share what you like or what your hobby is, combine が with 好きです (like) or use 趣味（しゅみ） (hobby).\n"),
                ContentSeed("TEXT", "Using Noun + が 好きです: \n"),
                ContentSeed("EXAMPLE", "私は音楽が 好きです。 \n" +
                        "\"I like music.\" "),
                ContentSeed("TEXT", "Using 趣味は Noun です: \n"),
                ContentSeed("EXAMPLE", "趣味はりょこうです。\n" +
                        "(My hobby is traveling.)"),
                ContentSeed("TEXT", "Using 趣味は V-辞書形 + ことです: \n"),
                ContentSeed("EXAMPLE", "趣味は 料理を 作る ことです。 \n" +
                        "(My hobby is cooking.) "),

                ContentSeed("HEADER", "Other Common Speaking Habits\n"),
                ContentSeed("TEXT", "If you watched Japanese drama or anime, definitely you heard the terms like おはようございます or おつかれさまでした, these terms are polite and commonly used daily in Japan. \n"),
                ContentSeed("TEXT", "おはようございます:\n"),
                ContentSeed("EXAMPLE", "It literally means “it is early”, but it is normally used as “good morning” "),
                ContentSeed("TEXT", "おつかれさまでした:\n"),
                ContentSeed("EXAMPLE", "The literal meaning could be translated to \"You have become honorable fatigue.\", so when you’re appreciating someone’s effort, you may say it which sounds like \"Thank you for your hard work,\" or \"You must be tired.\""),
                ContentSeed("TEXT", "こんばんわ:\n"),
                ContentSeed("EXAMPLE", "This is a quite commonly used term, which literally means \"Tonight, as for...\" or \"As for this evening...\", but of course it is being used to sound like saying “good evening”"),
                ContentSeed("TEXT", "はい:\n"),
                ContentSeed("EXAMPLE", "This is the standard, polite word for \"yes.\" in Japanese, but of course it is used to show agreement and affirmation towards the speaker."),
                ContentSeed("TEXT", "もしもし:\n"),
                ContentSeed("EXAMPLE", "This is the standard Japanese phrase used to say \"hello\" when answering or speaking on the telephone."),

                ContentSeed("TEXT", "Of course there are more, we will explore the rest of them in the upcoming topics.\n")
            )
        ),
        TopicSeed(
            topicId = 45, themeId = 2, levId = 1, title = "Places & Directions", orderIndex = 45, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "You might ask yourself, “I’ve learned this much grammar, but how do I apply them when I speak?” or “Could I understand what the native speaker says during the communication?”, the answer is…\n"),
                ContentSeed("EXAMPLE", "“Not without practice”."),
                ContentSeed("TEXT", "In real life, to talk about places, directions, and transportation you shall combine the exact particles, existence verbs, adjectives, and て-form connectors you have already mastered into four practical conversation blocks. Let’s give you a situation…\n"),

                ContentSeed("HEADER", "Asking Where a Place Is & Describing Its Location\n"),
                ContentSeed("TEXT", "If you’re going to the station and you have no idea where it is. You want to ask to a gentleman next to you, where (どこ) is the station (駅) that is near (近い) you…\n"),
                ContentSeed("EXAMPLE", "すみません、近くの駅は どこですか。 \n" +
                        "(Excuse me, where is the post office?) "),
                ContentSeed("TEXT", "The gentleman was happy that someone could speak in his language, so he replied…\n"),
                ContentSeed("EXAMPLE", "駅の前にあります。 \n" +
                        "(The post office is in front of the station.) "),

                ContentSeed("HEADER", "Going Places & Transportation \n"),
                ContentSeed("TEXT", "After knowing the location of the station, you thanked the gentlemen and arrived at the station. But when you were aboard, you heard the driver ask…\n"),
                ContentSeed("EXAMPLE", "どこに行きますか？\n" +
                        "(Where would you like to go?)"),
                ContentSeed("TEXT", "At this point, you are going to school (学校), which you are heading to the location (に/へ), so you say…\n"),
                ContentSeed("EXAMPLE", "学校に行きます\n" +
                        "(I’m going to school)"),
                ContentSeed("TEXT", "Once the driver understands your drop down location, he starts driving the bus and you find yourself a seat, enjoying the view. Congratulations, you’re now heading to the school by Japanese communication. \n"),

                ContentSeed("HEADER", "Describe What’ve You Done\n"),
                ContentSeed("TEXT", "Now, you arrived at school, the teacher asked what you have done this morning, and she specified you must be specific when describing. At the moment, you start to recall…\n"),
                ContentSeed("EXAMPLE", "“I woke up (起こす) at six”\n" +
                        "“I brushed (みがいて) my teeth (は).”\n" +
                        "“I had my breakfast (あさごはん)”\n" +
                        "“I talked (はなす) to a person.\"\n" +
                        "“I walked (あるく) to the station (えき)”\n" +
                        "“I arrived (つく) at school by bus (バス)”"),
                ContentSeed("TEXT", "But then you realized, you can’t separate the series of actions into awkward sentences, you say…\n"),
                ContentSeed("EXAMPLE", "私 は ろく じ に おきて、\n" +
                        "は を みがいて、あさごはん を たべて、\n" +
                        "ひと と はなして、えき に あるいて、\n" +
                        "バス で 学校 に つきました"),
                ContentSeed("TEXT", "Then, the class applauded and you sat back down. Congratulations, you just used the word and grammar you learned to make the teacher understand what’ve completed this morning.\n"),

                ContentSeed("HEADER", "Describing a Town or Place (Adjectives & Desire)\n"),
                ContentSeed("TEXT", "But then, during the lunch hour, your classmate asked about your town you’re living in (住んでいる)…\n"),
                ContentSeed("EXAMPLE", "あなたが住んでいる町はどうですか？\n" +
                        "(How’s the town you’re living in look like?)"),
                ContentSeed("TEXT", "From here, you start to think about the town (町). It was pretty (綺麗な) temples (寺) and it is not really convenient (便利ではありません) so you say…\n"),
                ContentSeed("EXAMPLE", "私の町は綺麗な寺たくさんありますよ、しかしあまり便利ではありません\n" +
                        "(My town have a lot of pretty temples, however it is not very convenient)"),
                ContentSeed("TEXT", "Congratulations, you made friends at lunch hour through the basic Japanese you learned.  There are other situations that you should practice, but giving you all of the situations isn’t the best solution. \n")
            )
        ),
        TopicSeed(
            topicId = 46, themeId = 2, levId = 1, title = "Final Examination", orderIndex = 46, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "We’ve been through all the basic topics that you should know in JLPT N5, which include:\n"),
                ContentSeed("EXAMPLE",
                    "Japanese Writing System\n" +
                        "Dakuon & Sokuon\n" +
                        "五十音" +
                        "Yōon (拗音) \n" +
                        "Basic Pronunciation \n" +
                        "Basic Sentence Structure \n" +
                        "Counting\n" +
                        "Dates\n" +
                        "Time\n" +
                        "Demonstratives & Directives \n" +
                        "は vs が\n" +
                        "を\n" +
                        "に vs で vs へ\n" +
                        "と\n" +
                        "Additional Particles \n" +
                        "Possession & Relationships \n" +
                        "Question Words \n" +
                        "Action Forms \n" +
                        "Ongoing Actions & States \n" +
                        "Frequency & Degree \n" +
                        "Negation Form\n" +
                        "Past Tense\n" +
                        "Existence\n" +
                        "Desire\n" +
                        "Express Reason\n" +
                        "Time Expressions & Duration\n" +
                        "But/However\n" +
                        "Sequence & Order \n" +
                        "Adjectives & Description \n" +
                        "Become\n" +
                        "Approximation\n" +
                        "Connecting Actions\n" +
                        "Tone Expression I\n" +
                        "Basic Communication\n" +
                        "Places & Directions\n"
                ),
                ContentSeed("TEXT", "And now, you will be tested by the final examination to prove that you’ve mastered everything we’ve been through. Good luck and all the best to you!\n")
            )
        )
    )
}
