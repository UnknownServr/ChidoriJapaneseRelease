package com.example.data.local

object CurriculumN3Data {
    val topics: List<TopicSeed> = listOf(
        TopicSeed(
            topicId = 201, themeId = 4, levId = 3, title = "Keigo", orderIndex = 1, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine walking into a Japanese job interview (就職の面接) and suddenly, normal です / ます feels like showing up to a black-tie gala in a hoodie…"),
                ContentSeed("TEXT", "To survive business meetings, interviews, and customer service in Japan, you need 敬語, but don't let it intimidate you—Keigo is just a 2-Button Elevator! "),

                ContentSeed("HEADER", "The Golden Rule of Keigo"),
                ContentSeed("TEXT", "Before you snap any LEGO block together, ask ONE question: WHO is doing the verb?"),
                ContentSeed("EXAMPLE", "⬆\uFE0F 尊敬語 \n" +
                        "(Sonkeigo — Respectful Language)\n" +
                        "Lifts the OTHER person UP."),
                ContentSeed("TEXT", "Use ONLY for the boss, interviewer, teacher, or customer's actions!"),
                ContentSeed("EXAMPLE", "⬇\uFE0F 謙譲語\n" +
                        "(Kenjougo — Humble Language)\n" +
                        "Lowers YOURSELF DOWN."),
                ContentSeed("TEXT", "Use ONLY for YOUR OWN or your own company/family's) actions, and 丁寧語 / Teineigo—です / ます—is just the ground floor you already know…"),

                ContentSeed("HEADER", "Sonkeigo "),
                ContentSeed("EXAMPLE", "お + Verb (ます-stem) + になる / です"),
                ContentSeed("TEXT", "尊敬 mans respect, so 尊敬語 is the respectful form of Japanese honorific speech (keigo) used to elevate the actions, state, or belongings of the listener or a respected third party"),
                ContentSeed("EXAMPLE", "待つ\n" +
                        " (wait) \n" +
                        "⬇\uFE0F\n" +
                        "お待ちになる (you wait)"),
                ContentSeed("TEXT", "Or…"),
                ContentSeed("EXAMPLE", "持つ (have/hold)\n" +
                        "⬇\uFE0F\n" +
                        "お持ちですか (Do you have...?)"),
                ContentSeed("TEXT", "For example… "),
                ContentSeed("EXAMPLE", "作品はお持ちですか。\n" +
                        "(Do you have your portfolio/works with you?)"),

                ContentSeed("HEADER", "Kenjougo "),
                ContentSeed("EXAMPLE", "お + Verb (ます-stem) + する\n" +
                        "or\n" +
                        "ご + Kanji-Noun + する"),
                ContentSeed("TEXT", "謙譲 means to humble, so 謙譲語 is the humble form of Japanese honorific speech (keigo) used to lower your own actions or the actions of your in-group—to show respect to someone outside your group or of higher status…"),
                ContentSeed("EXAMPLE", "待つ (wait)\n" +
                        "⬇\uFE0F\n" +
                        "お待ちする \n" +
                        "(I humbly wait for you)"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "お待ちしてました。\n" +
                        "(I have been waiting for you)"),

                ContentSeed("HEADER", "In the real world…"),
                ContentSeed("TEXT", "So when it comes to real live, you might hear and use terms like these…"),
                ContentSeed("EXAMPLE", "いる / 行く / 来る \n" +
                        "(be/go/come)\n" +
                        "⬇\uFE0F\n" +
                        "いらっしゃる "),
                ContentSeed("EXAMPLE", "見る \n" +
                        "(see/look)\n" +
                        "⬇\uFE0F\n" +
                        "ご覧になる "),
                ContentSeed("EXAMPLE", "食べる / 飲む\n" +
                        "(eat/drink)\n" +
                        "⬇\uFE0F\n" +
                        "召し上がる"),
                ContentSeed("EXAMPLE", "言う\n" +
                        " (say)\n" +
                        "⬇\uFE0F\n" +
                        "おっしゃる"),
                ContentSeed("EXAMPLE", "する \n" +
                        "(do)\n" +
                        "⬇\uFE0F\n" +
                        "なさる "),

                ContentSeed("HEADER", "The Ultra-Polite Business Combos"),
                ContentSeed("TEXT", "If you’re humbly receiving someone's action…"),
                ContentSeed("EXAMPLE", "お/ご + Verb-stem + いただく"),
                ContentSeed("TEXT", "Like…"),
                ContentSeed("EXAMPLE", "ご紹介いただきました。\n" +
                        "(I had the honor of being introduced.)"),
                ContentSeed("TEXT", "But when you’re humbly requesting something, like permission or a favor…"),
                ContentSeed("EXAMPLE", "Causative (させて) + いただく"),
                ContentSeed("TEXT", "Like…"),
                ContentSeed("EXAMPLE", "それでは、始めさせていただきます。\n" +
                        "(Well then, please allow me to begin.)"),

                ContentSeed("HEADER", "There are more"),
                ContentSeed("TEXT", "If you really want to speak politely, I can’t provide you everything, but at least you may memorize these useful self-humbling verbs…"),
                ContentSeed("EXAMPLE", "知る (know)\n" +
                        "⬇\uFE0F\n" +
                        "存じる / 存じ上げる "),
                ContentSeed("EXAMPLE", "いる (be)\n" +
                        "⬇\uFE0F\n" +
                        "おる"),
                ContentSeed("EXAMPLE", "行く / 来る \n" +
                        "(go/come) \n" +
                        "⬇\uFE0F\n" +
                        "まいる "),
                ContentSeed("EXAMPLE", "見る \n" +
                        "(see/look) \n" +
                        "⬇\uFE0F\n" +
                        "拝見する"),
                ContentSeed("EXAMPLE", "言う \n" +
                        "(say) \n" +
                        "⬇\uFE0F\n" +
                        "申す"),

                ContentSeed("HEADER", "Use Correct Terms!"),
                ContentSeed("TEXT", "If you say…"),
                ContentSeed("EXAMPLE", "❌ 私がいらっしゃいます"),
                ContentSeed("TEXT", "Wrong! You just lifted yourself up like a boss, NEVER USE Sonkeigo on yourself, instead…"),
                ContentSeed("EXAMPLE", "✅ 私がまいります。"),
                ContentSeed("TEXT", "Correct! Lower yourself down, other way round…"),
                ContentSeed("EXAMPLE", "❌ 社長、ここでお待ちしますか。"),
                ContentSeed("TEXT", "Wrong! You just lowered the president, NEVER USE Kenjougo on someone in higher positions like your boss, your parents or even elders…"),
                ContentSeed("EXAMPLE", "✅ 社長、ここでお待ちになりますか。"),
                ContentSeed("TEXT", "Correct! Lift the president up!"),

                ContentSeed("HEADER", "When to use ご & お"),
                ContentSeed("TEXT", "Normally, the native Japanese words (和語), that usually 1 kanji with a 訓読み reading, or verb stems, you will use お, like..."),
                ContentSeed("EXAMPLE", "お名前 \n" +
                        "お仕事\n" +
                        "お手洗い\n" +
                        "お水"),
                ContentSeed("TEXT", "While the Chinese-origin words (漢語), that usually 2-kanji compound nouns, often する verbs, use the ご, like…"),
                ContentSeed("EXAMPLE", "ご紹介\n" +
                        "ご連絡\n" +
                        "ご確認 \n" +
                        "ご家族")
            )
        ),
        TopicSeed(
            topicId = 202, themeId = 4, levId = 3, title = "Causes", orderIndex = 2, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine one day a massive typhoon hits your city, a famous author writes a best-selling novel, you apply for a community garden online, and you notice that different countries celebrate New Year's differently…"),
                ContentSeed("TEXT", "In English, you'd need four different words like…"),
                ContentSeed("EXAMPLE", "\"due to,\"\n" +
                        "\"by,\"\n" +
                        "\"via,\" \n" +
                        "\"depending on\""),
                ContentSeed("TEXT", "But in Japanese, ALL four meanings onto one single Swiss-Army-knife LEGO block…"),
                ContentSeed("EXAMPLE", "～によって \n" +
                        "&\n" +
                        "～による"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "When you want to describe how, why, or by whom something happens…"),
                ContentSeed("EXAMPLE", "Noun + によって"),
                ContentSeed("TEXT", "But when you’re modifying a noun like \"a survey by internet\" or \"damage from rain\"…"),
                ContentSeed("EXAMPLE", "Noun + による + Noun"),
                ContentSeed("TEXT", "In formal announcements or newspapers, によって is often shortened to により, but anyways, let’s not confuse you with the usage and examples.."),

                ContentSeed("HEADER", "Cause / Reason"),
                ContentSeed("TEXT", "Used for events, accidents, natural disasters, or big changes, often neutral or formal news style…"),
                ContentSeed("EXAMPLE", "大雨による山崩れ \n" +
                        "(A landslide caused by heavy rain)"),
                ContentSeed("EXAMPLE", "事故によって電車が遅れました。\n" +
                        "(The train was delayed due to an accident.)"),

                ContentSeed("HEADER", "Method / Means"),
                ContentSeed("TEXT", "Used when explaining the tool, method, or system used to get something done…"),
                ContentSeed("EXAMPLE", "インターネットによるお申し込み \n" +
                        "(Applications via the internet)"),
                ContentSeed("EXAMPLE", "投票によって決まります。\n" +
                        "(It is decided by voting.)"),

                ContentSeed("HEADER", "Agent / Creator"),
                ContentSeed("TEXT", "Used with passive verbs to mark the creator, inventor, or writer of something famous or official, which is an upgraded from simple に..."),
                ContentSeed("EXAMPLE", "この本は有名な作家によって書かれました。\n" +
                        "(This book was written by a famous author.)"),
                ContentSeed("EXAMPLE", "電話はベルによって発明されました。\n" +
                        "(The telephone was invented by Bell.)"),

                ContentSeed("HEADER", "Variation / Factor"),
                ContentSeed("TEXT", "Used when the result changes based on the person, time, place, or situation…"),
                ContentSeed("EXAMPLE", "人によって、その楽しみ方はそれぞれだ。\n" +
                        "(Depending on the person, how they enjoy it varies.)"),
                ContentSeed("EXAMPLE", "季節によって、天気が変わります。\n" +
                        "(The weather changes depending on the season.)"),

                ContentSeed("HEADER", "Quick Trap "),
                ContentSeed("TEXT", "If you say…"),
                ContentSeed("EXAMPLE", "❌ 大雨によって山崩れ"),
                ContentSeed("TEXT", "Wrong! 山崩れ is a Noun, so you can't use て, instead…"),
                ContentSeed("EXAMPLE", "✅ 大雨による山崩れ"),
                ContentSeed("TEXT", "This is correct! る links straight to a Noun, or…"),
                ContentSeed("EXAMPLE", "✅ 大雨 に よって 山 が 崩れた "),
                ContentSeed("TEXT", "Also correct! て links to a Verb…")
            )
        ),
        TopicSeed(
            topicId = 203, themeId = 4, levId = 3, title = "About", orderIndex = 3, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "One day, you're sitting in a cozy Tokyo café with a friend, or preparing a big presentation for class and you want to talk, think, research, or write about a specific topic, in English you just drop the word \"about\" sentences like.."),
                ContentSeed("EXAMPLE", "\"talk about Japan,\"\n" +
                        "\"a book about science\""),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Just like によって, snap について straight onto a Noun zero extra glue, so when it comes before a verb…"),
                ContentSeed("EXAMPLE", "Noun + について"),
                ContentSeed("TEXT", "When it comes before a noun…"),
                ContentSeed("EXAMPLE", "Noun + についての + Noun"),
                ContentSeed("TEXT", "Again, let’s not confuse you with some examples…"),

                ContentSeed("HEADER", "Before a Verb"),
                ContentSeed("TEXT", "This rule only work when you’re describing the action like 研究する (research) or 話す (talk), for example…"),
                ContentSeed("EXAMPLE", "農園の活動について、詳しく説明します。\n" +
                        "(I will explain in detail about the community garden's activities.)"),

                ContentSeed("HEADER", "Before a Noun"),
                ContentSeed("TEXT", "As for this one, it works when you’re modifying a noun like 本 (book) or 質問 (question), for example…"),
                ContentSeed("EXAMPLE", "この図書館には、機械工学についての本がたくさんある。\n" +
                        "(This library has many books about mechanical engineering.)"),

                ContentSeed("HEADER", "Particles Combo "),
                ContentSeed("TEXT", "Yes, you can snap は or も right onto the end of について..."),
                ContentSeed("TEXT", "については = \"As for [topic]...\",  which is great for official announcements or web pages…"),
                ContentSeed("EXAMPLE", "今年度の求人情報については、ホームページをご覧ください。\n" +
                        "(As for this year's job openings, please check the homepage.)"),
                ContentSeed("TEXT", "についても = \"Also about [topic]...\""),
                ContentSeed("EXAMPLE", "安全面についても確認したほうがいい。\n" +
                        " (You should check about the safety aspect too.) "),

                ContentSeed("HEADER", "Broad Circling"),
                ContentSeed("TEXT", "So imagine this, one day, you're reading an official Japanese government notice, instead of a casual friend asking…"),
                ContentSeed("EXAMPLE", "\"Hey, let's talk about that..,\" "),
                ContentSeed("TEXT", "The writer needs to zoom out and frame a broad umbrella topic like…"),
                ContentSeed("EXAMPLE", "\"regarding the new safety regulations\" "),
                ContentSeed("TEXT", "You might probably see the words like…"),
                ContentSeed("EXAMPLE", "～に関して\n" +
                        "～に関する"),
                ContentSeed("TEXT", "In English, you upgrade the word “about” to…"),
                ContentSeed("EXAMPLE", "\"regarding / concerning / with respect to.\""),
                ContentSeed("TEXT", "In Japanese, you’ll be using ～に関して or ～に関する, but don’t worry, the formula are the same について, all you need to do be careful when it comes before nouns…"),
                ContentSeed("EXAMPLE", "Noun + に関する + Noun"),
                ContentSeed("TEXT", "Else, just use…"),
                ContentSeed("EXAMPLE", "Noun + に関して"),
                ContentSeed("TEXT", "Well it gives the same context like について, the only difference is ～に関して covers the topic and everything around it while ~について is a laser pointer on one specific thing…"),
                ContentSeed("EXAMPLE", "私の趣味について話します。\n" +
                        "(I'll talk about my hobby)"),
                ContentSeed("EXAMPLE", "環境問題に関する会議を開きます。\n" +
                        "(We will hold a meeting regarding environmental issues)"),

                ContentSeed("HEADER", "In Contrast"),
                ContentSeed("TEXT", "Imagine standing in a crowded Japanese office and you notice your manager is…"),
                ContentSeed("EXAMPLE", "super polite toward clients\n" +
                        "strict toward late employees"),
                ContentSeed("TEXT", "In English, you need completely different words for those two ideas…"),
                ContentSeed("EXAMPLE", "toward / against \n" +
                        "vs \n" +
                        "whereas / in contrast to"),
                ContentSeed("TEXT", "But in Japanese, you’ll be using…"),
                ContentSeed("EXAMPLE", "～に対して / ～に対する"),
                ContentSeed("TEXT", "And yes, the formulas are using the same logic, when it comes before a verb or adjectives…"),
                ContentSeed("EXAMPLE", "Noun + に対して\n" +
                        "\n" +
                        "彼女はだれに対しても親切です。\n" +
                        "(She is kind toward everyone.)"),
                ContentSeed("TEXT", "And when it comes before a noun…"),
                ContentSeed("EXAMPLE", "Noun + に対する + Noun\n" +
                        "\n" +
                        "町の計画に対する不満を言った。\n" +
                        "(Express the dissatisfaction toward the town's plan.)"),
                ContentSeed("TEXT", "At the same time, it is also used in a scale comparison, but remember, you need a の, like…"),
                ContentSeed("EXAMPLE", "Clause (Plain Form) \n" +
                        "+\n" +
                        "の\n" +
                        "+\n" +
                        "に対して"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "昼間は静かなのに対して、夜はにぎやかだ。\n" +
                        "(It's quiet during the day, whereas it's lively at night.)"),

                ContentSeed("HEADER", "The Ultimate Trio Showdown"),
                ContentSeed("EXAMPLE", "〜について\n" +
                        "(Spotlight—”About”)\n"),
                ContentSeed("EXAMPLE", "～に関して\n" +
                        "(Wide Umbrella—”Regarding”)\n"),
                ContentSeed("EXAMPLE", "～に対して\n" +
                        "(An Arrow or Scale—\"Toward\" or “In contrast to…”)\n")
            )
        ),
        TopicSeed(
            topicId = 206, themeId = 4, levId = 3, title = "Perspective & Standpoint", orderIndex = 6, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine a brand-new smartphone app hits the store, or a giant shopping mall opens in your town, for teenagers…"),
                ContentSeed("EXAMPLE", "It's super fun and exciting! "),
                ContentSeed("TEXT", "But for elderly people…"),
                ContentSeed("EXAMPLE", "It is confusing or noisy!"),
                ContentSeed("TEXT", "Same exact thing, completely different experience depending on whose shoes you're standing in, while in English, you say…"),
                ContentSeed("EXAMPLE", "\"for [someone]\" \n" +
                        "or \n" +
                        "\"from [someone's] point of view.\""),
                ContentSeed("TEXT", "In Japanese, all you need is ～にとって, if you want to express how something is viewed/felt from that person's standpoint…"),
                ContentSeed("EXAMPLE", "Noun + にとって"),
                ContentSeed("TEXT", "But when it comes to the context like \"As for for ~\" / \"For ~ as well\", use…"),
                ContentSeed("EXAMPLE", "Noun + にとっては"),
                ContentSeed("TEXT", "When it comes to modifying a noun, like saying \"an important day for me\"..."),
                ContentSeed("EXAMPLE", "Noun + にとっての + Noun"),
                ContentSeed("TEXT", "But remember, what comes after にとって MUST be an evaluation or judgment word, like.."),
                ContentSeed("EXAMPLE", "大切だ [important]\n" +
                        "難しい [difficult]\n" +
                        "便利だ [convenient]\n" +
                        "問題だ [a problem]\n" +
                        "いい [good]\n" +
                        "忘れられない [unforgettable]"),

                ContentSeed("HEADER", "For example…"),
                ContentSeed("TEXT", "When it comes to personal standpoint…"),
                ContentSeed("EXAMPLE", "今回の旅行は、私にとって忘れられない思い出になるだろう。\n" +
                        "(This trip will probably become an unforgettable memory for me.)"),
                ContentSeed("TEXT", "A group standpoint like a farmer…"),
                ContentSeed("EXAMPLE", "農家にとって、天候不順は深刻な問題だ。\n" +
                        "(For farmers, abnormal weather is a serious problem.)"),
                ContentSeed("TEXT", "You can also compare two POV using にとっても...にとっても…"),
                ContentSeed("EXAMPLE", "ネットショッピングは、消費者にとっても企業にとっても便利なシステムだ。\n" +
                        "(Online shopping is a convenient system for both consumers and companies.)"),

                ContentSeed("HEADER", "Golden Trap"),
                ContentSeed("TEXT", "Always remember, you CANNOT use attitude or preference words like…"),
                ContentSeed("EXAMPLE", "好き (like)\n" +
                        "嫌い (dislike)\n" +
                        "賛成 (agree)\n" +
                        "反対 (oppose)"),
                ContentSeed("TEXT", "after ～にとって..."),
                ContentSeed("EXAMPLE", "❌ 私にとって、この計画に反対だ。\n" +
                        "✅ 私は、この計画に反対だ。"),
                ContentSeed("TEXT", "Always, use は for agreeing, feeling or opposing…")
            )
        ),
        TopicSeed(
            topicId = 207, themeId = 4, levId = 3, title = "Roles & Capacities", orderIndex = 7, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine one day your friend is distributing tasks for the school festival, and they hand you a badge that says \"Team Leader” from now on for the entire event you're not just you but acting…"),
                ContentSeed("EXAMPLE", "\"as the team leader\""),
                ContentSeed("TEXT", "In English, you use the tiny two-letter word \"as\", like…"),
                ContentSeed("EXAMPLE", "\"as a leader\"\n" +
                        "\"as a souvenir\"\n" +
                        "\"as a student\""),
                ContentSeed("TEXT", "But in Japanese, you slap that exact same name-tag onto any noun using ～として..."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "If you want to state a role, capacity or identity, like “acting as…”, when it comes before a verb or a clause, you need to…"),
                ContentSeed("EXAMPLE", "Noun + として/としては / としても"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "彼はプロの歌手として活躍している\n" +
                        "(He is active as a professional singer)"),
                ContentSeed("TEXT", "But when it comes before a noun, like when you’re modifying the noun…"),
                ContentSeed("EXAMPLE", "Noun + としての + Noun"),
                ContentSeed("TEXT", "Think of として as wearing a hat or name-tag that tells everyone what role that person or thing is playing right now, you can state someone’s role…"),
                ContentSeed("EXAMPLE", "田中さんは留学生として日本に来ました。\n" +
                        "(Tanaka-san came to Japan as an international student.)"),
                ContentSeed("TEXT", "You can also state the purpose and usage of something…"),
                ContentSeed("EXAMPLE", "日本のお土産として、この抹茶チョコレートを買いました。\n" +
                        "(I bought this matcha chocolate as a souvenir from Japan.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "So both ～として and ～にとって appear right next to each other in N3 study notes, so keep their pictures separate…"),
                ContentSeed("TEXT", "～として = \uD83C\uDFF7\uFE0F Role Badge (\"acting as ~\" — states the official role, identity, or purpose)."),
                ContentSeed("EXAMPLE", "医者としてアドバイスをする。\n" +
                        "(Give advice as a doctor.)"),
                ContentSeed("TEXT", "～にとって = \uD83D\uDC5F Stand in Their Shoes (\"for / from 's point of view\" — evaluates how something feels to them)."),
                ContentSeed("EXAMPLE", "医者にとって、睡眠は大切だ。\n" +
                        "(For a doctor, sleep is important!)")
            )
        ),
        TopicSeed(
            topicId = 208, themeId = 4, levId = 3, title = "Formal Locations & Contexts", orderIndex = 8, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember the particle で that you learned in N5? Yes, it’s time for you to learn how to identify where or in what context an event or activity takes place using…"),
                ContentSeed("EXAMPLE", "〜において / 〜における"),
                ContentSeed("TEXT", "Imagine one day you’re going to a show in Shibuya, but Shibuya is wide and crowded, and you have no idea where it is, so you check the official ticket email or the giant LED billboard, it doesn't sound casually like…"),
                ContentSeed("EXAMPLE", "\"渋谷であります\""),
                ContentSeed("TEXT", "—it drops the official GPS pin like…"),
                ContentSeed("EXAMPLE", "渋谷ホールにおいて開催されます"),
                ContentSeed("TEXT", "In daily Japanese, you already know で that marks where an action happens. In formal Japanese, で puts on a tuxedo and upgrades to the \"Official GPS Pin\" LEGO block…"),
                ContentSeed("EXAMPLE", "～において\n" +
                        "～における"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "So, if you want to mark the formal place, time, or field or even the context, when it’s before a Verb / Clause…"),
                ContentSeed("EXAMPLE", "Noun + において"),
                ContentSeed("TEXT", "But when it’s modifying a noun…"),
                ContentSeed("EXAMPLE", "Noun + における + Noun"),
                ContentSeed("TEXT", "Let’s not confuse you with the proper examples, when you want to state the physical location…"),
                ContentSeed("EXAMPLE", "卒業式は、体育館において開かれます。\n" +
                        "(The graduation ceremony will be held in the gymnasium.)"),
                ContentSeed("EXAMPLE", "次のコンサートは、東京ドームにおいて行われます。\n" +
                        "(The next concert will be held at Tokyo Dome.)"),
                ContentSeed("TEXT", "When you’re stating the period and eras, like mentioning the year in history, news and report…"),
                ContentSeed("EXAMPLE", "2020年において、働き方が大きく変わりました。\n" +
                        "(In 2020, the way people work changed significantly.)"),
                ContentSeed("EXAMPLE", "現代における大きな問題は、環境問題だ。\n" +
                        "(A major issue in the modern era is environmental issues.)"),
                ContentSeed("TEXT", "When you’re abstracting the contexts and fields like Business, Society, Science…"),
                ContentSeed("EXAMPLE", "現代社会において、インターネットは必要不可欠です。\n" +
                        "(In modern society, the internet is indispensable.)"),
                ContentSeed("EXAMPLE", "医療の分野における技術が進歩しています。\n" +
                        "(Technology in the field of medicine is advancing.)"),

                ContentSeed("HEADER", "Quick Trap "),
                ContentSeed("TEXT", "〜において and the casual で they mean the exact same thing, so the ONLY difference that で may used in everyday speech…"),
                ContentSeed("EXAMPLE", "渋谷で友達に会った。\n" +
                        "(Met a friend at Shibuya.)"),
                ContentSeed("TEXT", "While において / における only use in formal writing, news, speeches, official event tickets, and academic papers…"),
                ContentSeed("EXAMPLE", "渋谷においてイベントが開催されます。\n" +
                        "(An event will be held at Shibuya.)")
            )
        ),
        TopicSeed(
            topicId = 213, themeId = 4, levId = 3, title = "Hearsay, Appearance & Conjecture", orderIndex = 13, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Your friend sends a message saying…"),
                ContentSeed("EXAMPLE", "“a new café has opened.”"),
                ContentSeed("TEXT", "You look at its photo, guess the cake tastes good, and then notice the café looks like a little European bakery. The kinds of “seems” are happening but in Japanese you have several different LEGO blocks for them."),
                ContentSeed("TEXT", "Do not treat…"),
                ContentSeed("EXAMPLE", "らしい\n" +
                        "そうだ\n" +
                        "っぽい\n" +
                        "みたいだ\n" +
                        "ようだ"),
                ContentSeed("TEXT", "as identical, some report information, some describe what your eyes suggest, and others express resemblance or a personal guess."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  HEARSAY / CHARACTER"),
                ContentSeed("EXAMPLE", "V-Plain / いA / なA stem / Noun\n" +
                        "+\n" +
                        "らしい"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "駅の近くに新しいカフェができたらしい。\n" +
                        "(Apparently, a new café has opened near the station.)\n" +
                        "\n" +
                        "彼は子どもらしい考え方をしている。\n" +
                        "(He has a childlike way of thinking.)"),
                ContentSeed("TEXT", "Formula 2:  HEARSAY"),
                ContentSeed("EXAMPLE", "V-Plain / いA  + そうだ\n" +
                        "なA / Noun + だそうだ"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "明日は雪が降るそうです。\n" +
                        "(I heard that it will snow tomorrow.)\n" +
                        "\n" +
                        "この店はとても静かだそうです。\n" +
                        "(I heard that this shop is very quiet.)\n" +
                        "\n" +
                        "彼は医者だそうです。\n" +
                        "(I heard that he is a doctor.)"),
                ContentSeed("TEXT", "Formula 4:  RESEMBLANCE"),
                ContentSeed("EXAMPLE", "V-Plain / いA / なA / Noun \n" +
                        "+\n" +
                        "みたいだ"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "あの雲は魚みたいだ。\n" +
                        "(That cloud looks like a fish.)\n" +
                        "\n" +
                        "彼女は元気みたいだ。\n" +
                        "(She seems to be well.)\n" +
                        "\n" +
                        "彼は何かを知っているみたいだ。\n" +
                        "(It seems that he knows something.)"),
                ContentSeed("TEXT", "Formula 5:  RESEMBLANCE"),
                ContentSeed("EXAMPLE", "V-Plain / いA  + ようだ  \n" +
                        "なA + なようだ\n" +
                        "Noun + のようだ"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "彼は何かを知っているようだ。\n" +
                        "(It seems that he knows something.)\n" +
                        "\n" +
                        "彼女は元気なようだ。\n" +
                        "(She seems to be well.)\n" +
                        "\n" +
                        "彼は学生のようだ。\n" +
                        "(He seems to be a student.)"),
                ContentSeed("TEXT", "Formula 6:  TENDENCY"),
                ContentSeed("EXAMPLE", "Noun / V-ます stem + っぽい\n" +
                        "\n" +
                        "彼は少し忘れっぽい。\n" +
                        "(He is a little forgetful.)\n" +
                        "\n" +
                        "この服は少し子供っぽい。\n" +
                        "(These clothes look a little childish.)"),

                ContentSeed("HEADER", "Further Add on"),
                ContentSeed("TEXT", "らしい can report something you have heard or express a conclusion that seems likely. It can also describe something typical of a person or thing…"),
                ContentSeed("EXAMPLE", "子どもらしい \n" +
                        "(“childlike / typical of a child”)."),
                ContentSeed("TEXT", "Attach it directly to a な-adjective stem or noun too…"),
                ContentSeed("EXAMPLE", "元気らしい\n" +
                        "(apparently well)\n" +
                        "\n" +
                        "学生らしい \n" +
                        "(apparently a student;)"),
                ContentSeed("TEXT", "Well the context decides the nuance, そうだ has TWO different forms, for the hearsay uses, when it comes to verb and い-adjectives…."),
                ContentSeed("EXAMPLE", "V-Plain / いA + そうだ"),
                ContentSeed("TEXT", "But when it comes to nouns and な-Adjectives"),
                ContentSeed("EXAMPLE", "なA / Noun + だそうだ"),
                ContentSeed("TEXT", "Appearance uses V-ます stem, いA without い, or なA without な like…"),
                ContentSeed("EXAMPLE", "雨が降りそうだ\n" +
                        "(Seemed about to rain)\n" +
                        "\n" +
                        "おいしそうだ \n" +
                        "(Looks delicious)\n" +
                        "\n" +
                        "元気そうだ\n" +
                        "(Looks energetic)"),
                ContentSeed("TEXT", "みたいだ is common in conversation and can mean “seems” or “like”, attach it directly to a noun or a な-adjective…"),
                ContentSeed("EXAMPLE", "魚みたいだ\n" +
                        "(look like a fish)\n" +
                        "\n" +
                        "元気みたいだ\n" +
                        "(seems to be energetic)"),
                ContentSeed("TEXT", "ようだ is often more careful or formal: use a plain form with verbs and い-adjectives…"),
                ContentSeed("EXAMPLE", "なA + なようだ\n" +
                        "Noun + のようだ"),
                ContentSeed("TEXT", "っぽい has the context of the “-ish” adjectives in English or “having a tendency”, it can describe a quality of an individual…"),
                ContentSeed("EXAMPLE", "子供っぽい\n" +
                        "(Childish)"),
                ContentSeed("TEXT", "or a repeated tendency…"),
                ContentSeed("EXAMPLE", "忘れっぽい\n" +
                        "(Forgetful)"),

                ContentSeed("HEADER", "More Examples"),
                ContentSeed("EXAMPLE", "天気予報によると、明日は雨が降るそうです。\n" +
                        "(According to the weather forecast, it will rain tomorrow.)"),
                ContentSeed("EXAMPLE", "空が暗くなってきた。雨が降りそうだ。\n" +
                        "(The sky is getting dark. It looks as though it will rain.)"),

                ContentSeed("HEADER", "Always Remember"),
                ContentSeed("TEXT", "Look carefully at the connection…"),
                ContentSeed("EXAMPLE", "雨が降るそうだ\n" +
                        "(I heard it will rain)"),
                ContentSeed("TEXT", "Is a hearsay, while…"),
                ContentSeed("EXAMPLE", "雨が降りそうだ\n" +
                        "(It looks as though it will rain)"),
                ContentSeed("TEXT", "Describe the appearance, but also remember…"),
                ContentSeed("EXAMPLE", "いい → よさそう\n" +
                        "ない → なさそう"),
                ContentSeed("TEXT", "みたいだ is usually more conversational and ようだ is often more formal or careful…"),
                ContentSeed("EXAMPLE", "HEARSAY:\n" +
                        "天気予報によると、明日は雨が降るそうです。\n" +
                        "(According to the forecast, I hear it will rain tomorrow.)\n" +
                        "\n" +
                        "APPEARANCE:\n" +
                        "空が暗い。雨が降りそうです。\n" +
                        "(The sky is dark. It looks as though it will rain.)")
            )
        ),
        TopicSeed(
            topicId = 209, themeId = 4, levId = 3, title = "Information Sources", orderIndex = 9, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine one day you're about to walk out the door without an umbrella, and your mom yells…"),
                ContentSeed("EXAMPLE", "\"Wait! According to the weather forecast, it's going to pour today!\" "),
                ContentSeed("TEXT", "In English, you just drop \"according to\" and then repeat what you heard, but in Japanese, you may just use ～によると / ～によれば…"),
                ContentSeed("TEXT", "Think of these expressions as a small “SOURCE” label, they tell the listener where the information came from, rather than claiming that the speaker discovered it personally…"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  Noun + によると + information"),
                ContentSeed("EXAMPLE", "天気予報によると、明日は雪が降るそうです。\n" +
                        "(According to the weather forecast, it will snow tomorrow.)"),
                ContentSeed("TEXT", "Formula 2:  Noun + によれば + information"),
                ContentSeed("EXAMPLE", "先生のお話によれば、試験は来月に延期されるそうです。\n" +
                        "(According to the teacher, the exam has been postponed until next month.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Both expressions mean “according to ...” and introduce information taken from a person, report, announcement, survey, forecast or other source."),
                ContentSeed("TEXT", "～によれば is often a little more formal or written, but the two are usually interchangeable. The statement after them may include そうだ, らしい or another expression that shows how the speaker received the information."),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "Do not mix up the source label ～によると with the cause or method marker ～によって. The first tells us WHERE the information came from; the second can tell us WHY or HOW something happened."),
                ContentSeed("EXAMPLE", "SOURCE:\n" +
                        "天気予報によると、明日は雨が降るそうです。\n" +
                        "(According to the weather forecast, it will rain tomorrow.)"),
                ContentSeed("EXAMPLE", "CAUSE:\n" +
                        "大雨によって、電車が止まりました。\n" +
                        "(The train stopped because of the heavy rain.)")
            )
        ),
        TopicSeed(
            topicId = 210, themeId = 4, levId = 3, title = "Basis & Evidence", orderIndex = 10, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine a judge making a decision, a scientist writing a report, or a teacher grading an assignment. A good conclusion should not come out of thin air - it needs something to stand on…"),
                ContentSeed("EXAMPLE", "～に基づいて"),
                ContentSeed("TEXT", "Which is the “foundation block”. It tells us that an action, decision, plan or conclusion is built on a particular rule, fact, record or piece of evidence…"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  Noun + に基づいて + Verb / Clause"),
                ContentSeed("EXAMPLE", "集めたデータに基づいて、結論を出しました。\n" +
                        "(We reached a conclusion based on the data we collected.)"),
                ContentSeed("TEXT", "Formula 2:  Noun + に基づく + Noun"),
                ContentSeed("EXAMPLE", "これは実際の経験に基づく物語です。\n" +
                        "(This is a story based on real experiences.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use ～に基づいて before an action or statement: “based on ...” while use ～に基づく before a noun: “a ... based on ...”. It is common in formal explanations, reports, rules and research."),
                ContentSeed("EXAMPLE", "これは事実に基づく物語です。\n" +
                        "(This is a story based on facts.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～に基づいて points to the basis or evidence used to make a decision. ～によると simply introduces what a source says. Compare: 報告書によると… (according to the report) vs. 報告書に基づいて… (based on the report)..."),
                ContentSeed("EXAMPLE", "ACCORDING TO:\n" +
                        "報告書によると、売上が増えています。\n" +
                        "(According to the report, sales are increasing.)"),
                ContentSeed("EXAMPLE", "BASED ON:\n" +
                        "報告書に基づいて、新しい計画を作りました。\n" +
                        "(We made a new plan based on the report.)")
            )
        ),
        TopicSeed(
            topicId = 211, themeId = 4, levId = 3, title = "Appropriate Responses", orderIndex = 11, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "A school does not give every student the same timetable, and a shop does not charge every customer the same amount, the response changes to fit the situation, ～に応じて is the “adjustable volume knob”. It means that an action, amount or response changes to match a need, condition, level or request."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  Noun + に応じて + Verb / Clause"),
                ContentSeed("EXAMPLE", "予算に応じて、旅行の計画を立てましょう。\n" +
                        "(Let us make the travel plan according to our budget.)"),
                ContentSeed("TEXT", "Formula 2:  Noun + に応じた + Noun"),
                ContentSeed("EXAMPLE", "年齢に応じた運動を選ぶことが大切です。"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it when the action or decision is adjusted to suit a particular condition or requirement, ～に応じた is used before a noun, such as “support suited to each person” or “a response according to the situation”."),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "Do not confuse “the result varies depending on X” with “we adjust our response to X”. ～によって often describes variation; ～に応じて focuses on an adjustment made to fit the condition."),
                ContentSeed("EXAMPLE", "VARIATION:\n" +
                        "人によって、好みが違います。\n" +
                        "(Preferences differ from person to person.)"),
                ContentSeed("EXAMPLE", "ADJUSTMENT:\n" +
                        "希望に応じて、内容を変更できます。\n" +
                        "(The content can be changed according to your request.)")
            )
        ),
        TopicSeed(
            topicId = 212, themeId = 4, levId = 3, title = "Scope & Duration", orderIndex = 12, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine a festival that fills an entire city, or a survey that takes place across the whole country for several months. You need a grammar pattern that stretches across the full range."),
                ContentSeed("TEXT", "～にわたって is the “stretching tape measure”. It shows that something covers a broad period, area, distance or range."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  Noun (period / area / range) + にわたって"),
                ContentSeed("EXAMPLE", "祭りは三日間にわたって行われました。\n" +
                        "(The festival was held over a period of three days.)"),
                ContentSeed("TEXT", "Formula 2:  Noun + にわたり + Verb / Clause"),
                ContentSeed("EXAMPLE", "この調査は全国にわたり実施されました。\n" +
                        "(This survey was conducted throughout the country.)"),
                ContentSeed("TEXT", "Formula 3:  Noun + にわたる + Noun"),
                ContentSeed("EXAMPLE", "長年にわたる研究の結果、新しい薬が開発された。\n" +
                        "(As a result of research conducted over many years, a new medicine was developed.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use ～にわたって when describing an event or situation that continues across a stated length of time or space, ～にわたる comes directly before a noun. This expression is common in news, reports and formal writing."),
                ContentSeed("EXAMPLE", "全国にわたる調査が行われています。\n" +
                        "(A survey covering the entire country is being conducted.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "The number or area after ～にわたって tells us the extent covered. It is not simply a point in time or a location. The textbook also uses ～を通じて for “throughout”; that is related, but this lesson focuses on the syllabus pattern ～にわたって."),
                ContentSeed("EXAMPLE", "SPAN OF TIME:\n" +
                        "会議は五時間にわたって続きました。\n" +
                        "(The meeting continued for five hours.)"),
                ContentSeed("EXAMPLE", "BEFORE A NOUN:\n" +
                        "五時間にわたる会議が開かれました。\n" +
                        "(A five-hour meeting was held.)")
            )
        ),
        TopicSeed(
            topicId = 214, themeId = 4, levId = 3, title = "Strong Expectation", orderIndex = 14, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "You checked the timetable, the ticket, and the station screen. The train should already be here. You are not guessing randomly - you have a reason to expect it."),
                ContentSeed("TEXT", "～はずだ is the “logical expectation stamp”. It expresses what the speaker expects to be true because of information, a schedule, a rule or a reasonable calculation."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + はずだ"),
                ContentSeed("EXAMPLE", "田中さんはもう家に着いたはずです。\n" +
                        "(Tanaka should have arrived home by now.)"),
                ContentSeed("TEXT", "Formula 2:  いA + はずだ"),
                ContentSeed("EXAMPLE", "この料理はおいしいはずです。\n" +
                        "(This dish should be delicious.)"),
                ContentSeed("TEXT", "Formula 3:  なA + な + はずだ"),
                ContentSeed("EXAMPLE", "田中さんは元気なはずです。\n" +
                        "(Tanaka should be well.)"),
                ContentSeed("TEXT", "Formula 4:  Noun + の + はずだ"),
                ContentSeed("EXAMPLE", "今日は祝日なので、銀行は休みのはずです。\n" +
                        "(Today is a public holiday, so the bank should be closed.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it when you believe something should be true based on what you know. It can express confidence, but it is still the speaker’s expectation rather than direct proof, the negative form ～はずがない means…"),
                ContentSeed("EXAMPLE", "“there is no way that ...”\n" +
                        "“cannot possibly be ...”"),
                ContentSeed("TEXT", "Like "),
                ContentSeed("EXAMPLE", "今日は祝日じゃありませんから、銀行は休みのはずがない。\n" +
                        "(Today is not a public holiday, so the bank shouldn't be closed.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～はずだ is stronger than a loose guess such as ～かもしれない, use it when you have a reason for the expectation, do not use it as a promise that something is guaranteed."),
                ContentSeed("EXAMPLE", "CORRECT:\n" +
                        "田中さんは元気なはずです。\n" +
                        "(Tanaka should be well.)"),
                ContentSeed("EXAMPLE", "COMMON MISTAKE:\n" +
                        "元気だはずです。"),
                ContentSeed("TEXT", "It’s wrong as you do not keep だ before はず, use な for a な-adjective")
            )
        ),
        TopicSeed(
            topicId = 215, themeId = 4, levId = 3, title = "Natural Conclusion", orderIndex = 15, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Your classmate tells you they have practised piano every day since childhood. Suddenly, their excellent performance makes perfect sense."),
                ContentSeed("TEXT", "～わけだ is the “aha, that explains it!” block, it presents a conclusion that naturally follows after the speaker understands the reason or situation."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + わけだ"),
                ContentSeed("EXAMPLE", "毎日練習していたんですね。上手になったわけだ。\n" +
                        "(So you practised every day. No wonder you have improved.)"),
                ContentSeed("TEXT", "Formula 2:  いA + わけだ"),
                ContentSeed("EXAMPLE", "この店は料理がおいしいわけだ。いつも客が多い。\n" +
                        "(No wonder this shop always has many customers; the food is delicious.)"),
                ContentSeed("TEXT", "Formula 3:  なA + な + わけだ"),
                ContentSeed("EXAMPLE", "彼女は毎日運動している。元気なわけだ。\n" +
                        "(She exercises every day. No wonder she is energetic.)"),
                ContentSeed("TEXT", "Formula 4:  Noun + な / である + わけだ"),
                ContentSeed("EXAMPLE", "銀行も休みなんだ。今日は祝日なわけだ。\n" +
                        "(The bank is closed too. So today must be a public holiday.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it when a fact or explanation makes the current situation understandable like…"),
                ContentSeed("EXAMPLE", "“no wonder ...”\n" +
                        "“that means ...”\n" +
                        "“so that is why ...”"),
                ContentSeed("TEXT", "It often appears after the speaker receives new information and connects it with something already known."),

                ContentSeed("HEADER", "More Examples"),
                ContentSeed("EXAMPLE", "毎日練習していたんですね。上手なわけだ。\n" +
                        "(So you practised every day. No wonder you are good at it.)"),
                ContentSeed("EXAMPLE", "電車が止まっていたのか。それで遅れたわけだ。\n" +
                        "(The train had stopped? That explains why it was late.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～わけだ presents a conclusion that makes sense while～わけではない is different, it softens or partially denies a statement “it does not mean that ...”"),
                ContentSeed("EXAMPLE", "NATURAL CONCLUSION\n" +
                        "毎日練習していたんですね。上手なわけだ。\n" +
                        "(You practised every day. No wonder you are good at it.)"),
                ContentSeed("EXAMPLE", "PARTIAL NEGATION\n" +
                        "毎日練習しているが、上手なわけではない。\n" +
                        "(I practise every day, but that does not mean I am good at it.)"),
                ContentSeed("TEXT", "See the difference?")
            )
        ),
        TopicSeed(
            topicId = 216, themeId = 4, levId = 3, title = "High Certainty Conviction", orderIndex = 16, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "You see your friend carrying a huge birthday cake, hear them whispering about a surprise, and notice everyone hiding decorations. You are almost certain a party is coming, ～に違いない is the “strong conviction stamp” that means…"),
                ContentSeed("EXAMPLE", "“must be” or “I am sure that ...”"),
                ContentSeed("TEXT", "based on the clues the speaker has noticed…"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + に違いない"),
                ContentSeed("EXAMPLE", "電気がついているから、兄は家にいるに違いない。\n" +
                        "(The light is on, so my older brother must be at home.)"),
                ContentSeed("TEXT", "Formula 2:  いA + に違いない"),
                ContentSeed("EXAMPLE", "この料理は見た目も香りもいい。きっとおいしいに違いない。\n" +
                        "(This dish looks and smells good. It must be delicious.)"),
                ContentSeed("TEXT", "Formula 3:  なA / Noun + に違いない"),
                ContentSeed("EXAMPLE", "彼女は白衣を着て、患者を診察している。医者に違いない。\n" +
                        "(She is wearing a white coat and examining patients. She must be a doctor.)"),
                ContentSeed("EXAMPLE", "彼は熱もなく、食欲も戻った。もう元気に違いない。\n" +
                        "(He no longer has a fever and his appetite has returned. He must be well now.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it when the speaker feels very sure about a conclusion, the conclusion may be based on evidence, clues or strong personal conviction, ～に相違ない is a more formal alternative with a similar meaning.."),
                ContentSeed("EXAMPLE", "部屋の電気がついているから、兄は家にいるに違いない。\n" +
                        "(The light is on, so my older brother must be at home.)"),
                ContentSeed("EXAMPLE", "この絵は有名な画家が描いたに違いない。\n" +
                        "(This painting must have been drawn by a famous artist.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～はずだ is an expectation based on what should be true; ～に違いない is a strong conclusion that the speaker is convinced is true. Both show confidence, but the feeling behind them is not exactly the same…"),
                ContentSeed("EXAMPLE", "EXPECTATION\n" +
                        "時刻表によると、電車はすぐ来るはずです。\n" +
                        "(According to the timetable, the train should arrive soon.)"),
                ContentSeed("EXAMPLE", "STRONG CONVICTION\n" +
                        "空が真っ暗だ。雨が降るに違いない。\n" +
                        "(The sky is completely dark. It must rain.)")
            )
        ),
        TopicSeed(
            topicId = 217, themeId = 4, levId = 3, title = "Partial Expression", orderIndex = 17, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "One day at school, a student said…"),
                ContentSeed("EXAMPLE", "“Everyone who studies for hours gets the highest mark.” "),
                ContentSeed("TEXT", "You know that is too absolute - effort matters, but it does not guarantee the same result for everyone, by using ～とは限らない is the “not always” safety brake. It stops a general statement from sounding like a rule with no exceptions."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + とは限らない"),
                ContentSeed("EXAMPLE", "毎日勉強しても、試験に合格するとは限らない。\n" +
                        "(Even if you study every day, it does not necessarily mean you will pass the exam.)"),
                ContentSeed("TEXT", "Formula 2:  いA + とは限らない"),
                ContentSeed("EXAMPLE", "値段が高い商品が、必ずしも品質がいいとは限らない。\n" +
                        "(Expensive products are not necessarily good quality.)"),
                ContentSeed("TEXT", "Formula 3:  なA / Noun + だ + ととは限らない"),
                ContentSeed("EXAMPLE", "この方法が便利だとは限らない。\n" +
                        "(This method is not necessarily convenient.)\n" +
                        "\n" +
                        "田中さんが先生だとは限らない。\n" +
                        "(Tanaka is not necessarily a teacher.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "So ～とは限らない means…"),
                ContentSeed("EXAMPLE", "“not necessarily ...”\n" +
                        "“not always ...”"),
                ContentSeed("TEXT", "Use it to show that something may be true in many cases but is not guaranteed in every case. it often appears with 必ずしも (“not necessarily”) to make the limitation clearer."),
                ContentSeed("EXAMPLE", "高い商品が、必ずしも品質がいいとは限らない。\n" +
                        "(Expensive products are not necessarily good quality.)\n" +
                        "\n" +
                        "日本に住んでいても、全員が日本語を話せるとは限らない。\n" +
                        "(Even if someone lives in Japan, it does not mean everyone can speak Japanese.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "This pattern does not mean the statement is always false. It means there can be exceptions…"),
                ContentSeed("EXAMPLE", "“Not always true” \n" +
                        "is different from \n" +
                        "“never true”."),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "NOT NECESSARILY\n" +
                        "高い商品が、必ずしも品質がいいとは限らない。\n" +
                        "(Expensive products are not necessarily good quality.)"),
                ContentSeed("EXAMPLE", "NOT ALWAYS FALSE\n" +
                        "この店は安いが、品質が悪いとは限らない。\n" +
                        "(This shop is cheap, but its quality is not necessarily poor.)")
            )
        ),
        TopicSeed(
            topicId = 218, themeId = 4, levId = 3, title = "Partial Negation & Clarification", orderIndex = 18, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Someone hears that you are studying Japanese and says…"),
                ContentSeed("EXAMPLE", "“So you want to become a translator?” "),
                ContentSeed("TEXT", "You need to clarify that the assumption is not completely correct, ～わけではない is the “not exactly” block. It denies the whole interpretation or softens a statement without necessarily saying the opposite is true."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + わけではない"),
                ContentSeed("EXAMPLE", "彼に会わないわけではないが、今日は時間がありません。\n" +
                        "(It is not that I will not meet him, but I do not have time today.)"),
                ContentSeed("TEXT", "Formula 2:  いA + わけではない"),
                ContentSeed("EXAMPLE", "この部屋は広いが、明るいわけではない。\n" +
                        "(This room is spacious, but that does not mean it is bright.)"),
                ContentSeed("TEXT", "Formula 3:  なA / Noun + な + わけではない"),
                ContentSeed("EXAMPLE", "今日は暇なわけではない。ただ、少し時間があるだけです。\n" +
                        "(It is not that I am free today. I just have a little time.)\n" +
                        "\n" +
                        "彼は医者なわけではない。\n" +
                        "(It is not that he is a doctor.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it to explain that a situation is not as simple or absolute as someone may think, it can mean…"),
                ContentSeed("EXAMPLE", "“it does not mean that ...”\n" +
                        "“not necessarily ...”\n" +
                        "“it is not that ...”"),
                ContentSeed("TEXT", "The speaker may accept part of the idea while denying the full interpretation."),
                ContentSeed("EXAMPLE", "日本の食べ物が嫌いなわけではない。ただ、辛い料理が苦手なんです。\n" +
                        "(It is not that I dislike Japanese food. I am just not good with spicy dishes.)"),
                ContentSeed("EXAMPLE", "毎日忙しいわけではありません。週末は時間があります。\n" +
                        "(It is not that I am busy every day. I have time on weekends.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～とは限らない says “not always / not necessarily true” while ～わけではない says “that does not mean ...” or “it is not exactly the case”, so when you’re giving…"),
                ContentSeed("EXAMPLE", "NOT EXACTLY\n" +
                        "日本料理が嫌いなわけではない。\n" +
                        "(It is not that I dislike Japanese food.)"),
                ContentSeed("EXAMPLE", "DIRECT STATEMENT\n" +
                        "日本料理が好きではない。\n" +
                        "(I do not like Japanese food.)")
            )
        ),
        TopicSeed(
            topicId = 219, themeId = 4, levId = 3, title = "Pretending & Appearances", orderIndex = 19, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine someone who did not hear the teacher but nods as if they understood everything. They are not actually confused by the lesson - they are acting as though they are fine…"),
                ContentSeed("EXAMPLE", "～ふりをする "),
                ContentSeed("TEXT", "is the “pretend costume”. It describes acting as if something is true when it is not, or behaving as though you have a particular feeling or condition…"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + ふりをする"),
                ContentSeed("EXAMPLE", "彼は寝たふりをして、返事をしなかった。\n" +
                        "(He pretended to be asleep and did not answer.)"),
                ContentSeed("TEXT", "Formula 2:  いA + ふりをする"),
                ContentSeed("EXAMPLE", "彼は忙しいふりをして、手伝わなかった。\n" +
                        "(He pretended to be busy and did not help.)"),
                ContentSeed("TEXT", "Formula 3:  なA + な + ふりをする"),
                ContentSeed("EXAMPLE", "疲れていたが、元気なふりをした。\n" +
                        "(I was tired, but I pretended to be energetic.)"),
                ContentSeed("TEXT", "Formula 4:  Noun + の + ふりをする"),
                ContentSeed("EXAMPLE", "子どもたちは先生のふりをして遊んでいた。\n" +
                        "(The children were playing while pretending to be teachers.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "It can describe pretending not to know, pretending to be asleep, or acting as if one has a particular role or feeling. the expression focuses on the behaviour someone shows to other people, not on whether the appearance is actually true."),
                ContentSeed("EXAMPLE", "彼は聞こえないふりをして、返事をしなかった。\n" +
                        "(He pretended not to hear and did not answer.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "～ふりをする means someone intentionally acts that way. ～ようだ or ～みたいだ describes how something appears to the speaker; it does not automatically mean that anyone is pretending…"),
                ContentSeed("EXAMPLE", "PRETENDING\n" +
                        "彼は寝たふりをしている。\n" +
                        "(He is pretending to be asleep.)"),
                ContentSeed("EXAMPLE", "APPEARANCE\n" +
                        "彼は寝ているようだ。\n" +
                        "(It seems that he is asleep.)")
            )
        ),
        TopicSeed(
            topicId = 220, themeId = 4, levId = 3, title = "Cause & Reason Nuances", orderIndex = 20, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "So one day you’ve passed an exam because your friend helped you study. On another day, you missed the bus because heavy rain slowed everything down. Both sentences explain a cause, but one is positive and the other is negative, ～おかげで and ～せいで both connect a cause to a result. Think of them as two opposite labels…"),
                ContentSeed("EXAMPLE", "“thanks to”\n" +
                        "\"because of (something bad)\""),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  Noun + の + おかげで / せいで"),
                ContentSeed("EXAMPLE", "友達のおかげで、宿題が早く終わりました。\n" +
                        "(Thanks to my friend, I finished my homework quickly.)\n" +
                        "\n" +
                        "大雨のせいで、試合が中止になった。\n" +
                        "(Because of the heavy rain, the match was cancelled.)"),
                ContentSeed("TEXT", "Formula 2:  V-Plain + おかげで / せいで"),
                ContentSeed("EXAMPLE", "毎日練習したおかげで、泳げるようになりました。\n" +
                        "(Thanks to practising every day, I became able to swim.)"),
                ContentSeed("TEXT", "Formula 3:  いA + おかげで / せいで"),
                ContentSeed("EXAMPLE", "天気がよかったおかげで、楽しい旅行になりました。\n" +
                        "(Thanks to the good weather, the trip was enjoyable.)"),
                ContentSeed("TEXT", "Formula 4:  なA + な + おかげで / せいで"),
                ContentSeed("EXAMPLE", "先生が親切なおかげで、安心して勉強できました。\n" +
                        "(Thanks to the teacher being kind, I was able to study with peace of mind.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "～おかげで introduces a helpful cause that leads to a good result. It may also be used sarcastically when the result is actually unwanted."),
                ContentSeed("TEXT", "～せいで introduces a cause blamed for a bad or inconvenient result. It often carries the speaker’s frustration or criticism."),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "Choose based on the speaker’s evaluation of the result, not simply whether the cause is a person or a thing. ～おかげで usually sounds grateful; ～せいで usually places blame…"),
                ContentSeed("EXAMPLE", "THANKS SOMEONE\n" +
                        "友達のおかげで、試験に合格しました。\n" +
                        "(Thanks to my friend, I passed the exam.)"),
                ContentSeed("EXAMPLE", "BLAMING SOMEONE\n" +
                        "友達のせいで、電車に乗り遅れました。\n" +
                        "(Because of my friend, I missed the train.)")
            )
        ),
        TopicSeed(
            topicId = 221, themeId = 4, levId = 3, title = "Risks & Possibilities", orderIndex = 21, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "A weather warning says…"),
                ContentSeed("EXAMPLE", "a river may overflow"),
                ContentSeed("TEXT", "or a doctor warns that…"),
                ContentSeed("EXAMPLE", "a symptom could become worse"),
                ContentSeed("TEXT", "The speaker is not celebrating a possibility, they are warning about a possible problem, ～おそれがある is the “warning light”. It means there is a risk or possibility that something undesirable may happen…"),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-辞書形 + おそれがある"),
                ContentSeed("EXAMPLE", "このまま雨が降り続くと、川があふれるおそれがあります。\n" +
                        "(If the rain continues like this, there is a risk that the river will overflow.)"),
                ContentSeed("TEXT", "Formula 2:  Noun + の + おそれがある"),
                ContentSeed("EXAMPLE", "地震のあと、津波のおそれがあるため、海岸に近づかないでください。\n" +
                        "(After the earthquake, there is a risk of a tsunami, so please stay away from the coast.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "Use it mainly for negative possibilities such as accidents, damage, illness, delays or other problems, it is common in formal notices, news reports, safety information and official warnings, like…"),
                ContentSeed("EXAMPLE", "台風のため、川の水位が上がるおそれがあります。\n" +
                        "(Because of the typhoon, there is a risk that the river level will rise.)"),
                ContentSeed("EXAMPLE", "このままでは、計画が失敗するおそれがある。\n" +
                        "(At this rate, there is a risk that the plan will fail.)"),

                ContentSeed("HEADER", "Quick Trap"),
                ContentSeed("TEXT", "〜おそれがある usually points to an undesirable possibility, as for a neutral possibility ～かもしれない is more general…"),
                ContentSeed("EXAMPLE", "GENERAL POSSIBILITY\n" +
                        "午後から雨が降るかもしれません。\n" +
                        "(It might rain from the afternoon.)"),
                ContentSeed("EXAMPLE", "WARNING / RISK\n" +
                        "大雨で川があふれるおそれがあります。\n" +
                        "(There is a risk that the river will overflow because of the heavy rain.)")
            )
        ),
        TopicSeed(
            topicId = 222, themeId = 4, levId = 3, title = "Unexpected Outcome", orderIndex = 22, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Yes yes yes, I know, throughout N5 and N4 you learned a lot of ways to express unexpected outcomes, but imagine this…"),
                ContentSeed("TEXT", "A concert is held even though it is raining heavily. The condition should have stopped the event, but the result happens anyway."),
                ContentSeed("TEXT", "By using ～にもかかわらず is the “despite the obstacle” block, it introduces a fact or condition that would normally make the next result surprising."),

                ContentSeed("HEADER", "Magic Formula"),
                ContentSeed("TEXT", "Formula 1:  V-Plain + にもかかわらず"),
                ContentSeed("EXAMPLE", "大雨が降っているにもかかわらず、試合は続けられた。\n" +
                        "(Despite the heavy rain, the match continued.)"),
                ContentSeed("TEXT", "Formula 2:  いA + にもかかわらず"),
                ContentSeed("EXAMPLE", "値段が高いにもかかわらず、この商品はよく売れている。\n" +
                        "(Despite its high price, this product sells well.)"),
                ContentSeed("TEXT", "Formula 3:  なA + である + にもかかわらず"),
                ContentSeed("EXAMPLE", "この町は不便であるにもかかわらず、観光客が多い。\n" +
                        "(Despite this town being inconvenient, it has many tourists.)"),
                ContentSeed("TEXT", "Formula 4:  Noun + である + にもかかわらず"),
                ContentSeed("EXAMPLE", "休日であるにもかかわらず、会社で仕事をした。\n" +
                        "(Despite it being a holiday, I worked at the office.)"),

                ContentSeed("HEADER", "How to Use It"),
                ContentSeed("TEXT", "It literally means “despite ...” or “in spite of ...”, the second part shows a result that goes against what might normally be expected, it has a formal tone and is common in reports, written explanations and careful speech."),
                ContentSeed("EXAMPLE", "大雨にもかかわらず、多くの人が会場に来ました。\n" +
                        "(Despite the heavy rain, many people came to the venue.)")
            )
        )
    )
}
