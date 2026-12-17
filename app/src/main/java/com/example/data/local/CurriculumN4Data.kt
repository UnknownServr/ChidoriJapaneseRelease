package com.example.data.local

object CurriculumN4Data {
    val topics: List<TopicSeed> = listOf(
        TopicSeed(
            topicId = 101, themeId = 3, levId = 2, title = "Potential Form", orderIndex = 1, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine this, your friend invited you to go to his party, and you want to say you’re available, what are you going to say? As we’ve learned in N5, we know “to go” is 行きます, what about…\n"),
                ContentSeed("EXAMPLE", "“could/can go”\n"),
                ContentSeed("TEXT", "From here, you’ll learn the potential form (可能形) which is one of the important topic might be applied in the upcoming topics later. But how do we know which magic button to press to turn an action word (verb) into a \"can do\" word? \n"),
                ContentSeed("TEXT", "If you remember the trick we learned in N5, similar things applied here as well…\n"),

                ContentSeed("HEADER", "Group 1: “ウ” Sound Swapping\n"),
                ContentSeed("TEXT", "These are verbs whose dictionary form ends in an “ウ\" sound to “エ”,  you just need to change that final \"u\" sound into an \"e\" sound, and add る (ru). For example…\n"),
                ContentSeed("EXAMPLE", "行く (to go) \n" +
                        "⬇\uFE0F\n" +
                        "行ける (can go) \n"),
                ContentSeed("TEXT", "If you want to speak politely, you can say…\n"),
                ContentSeed("EXAMPLE", "行けます\n"),
                ContentSeed("TEXT", "Right now, you learned how to express that you’re available to go to his party, may tell your friend…\n"),
                ContentSeed("EXAMPLE", " “ばい、行けますよ” \n" +
                        "(Yes, I’ll be going).\n"),
                ContentSeed("TEXT", "Other examples, given…\n"),
                ContentSeed("EXAMPLE", "読む (to read) \n" +
                        "⬇\uFE0F\n" +
                        "読める (can read)\n"),

                ContentSeed("HEADER", "Group 2: られる Verbs\n"),
                ContentSeed("TEXT", "These are verbs that end in -エる or -イる will be replaced using ~られる. You just need to chop off the る (ru) at the end, and stick られる (rareru) on it…\n"),
                ContentSeed("EXAMPLE", "食べる (to eat)\n" +
                        "⬇\uFE0F\n" +
                        " 食べられる (can eat)\n"),
                ContentSeed("TEXT", "If you’re at the party, and your friend has no idea if you’re lactose intolerant, he asks if you can eat the cake, you can say…\n"),
                ContentSeed("EXAMPLE", "はい、ケーキが食べられます \n" +
                        "(Yes, I can eat the cake) \n"),
                ContentSeed("TEXT", "The other examples like…\n"),
                ContentSeed("EXAMPLE", "見る (to see/watch) \n" +
                        "⬇\uFE0F\n" +
                        "見られる (can see/watch) \n"),
                ContentSeed("TEXT", "So to summarize the trick, basically you may follow the rules below…\n"),
                ContentSeed("TEXT", "く (ku) ➔ ける (keru) \n"),
                ContentSeed("EXAMPLE", "書く ➔ 書ける (can write)\n"),
                ContentSeed("TEXT", "ぐ (gu) ➔ げる (geru)\n"),
                ContentSeed("EXAMPLE", "泳ぐ ➔ 泳げる (can swim)\n"),
                ContentSeed("TEXT", "す (su) ➔ せる (seru) \n"),
                ContentSeed("EXAMPLE", "話す ➔ 話せる (can speak)\n"),
                ContentSeed("TEXT", "つ (tsu) ➔ てる (teru)\n"),
                ContentSeed("EXAMPLE", "待つ ➔ 待てる (can wait)\n"),
                ContentSeed("TEXT", "ぬ (nu) ➔ ねる (neru)\n"),
                ContentSeed("EXAMPLE", "死ぬ ➔ 死ねる (can die)\n"),
                ContentSeed("TEXT", "ぶ (bu) ➔ べる (beru)\n"),
                ContentSeed("EXAMPLE", "遊ぶ ➔ 遊べる (can play)\n"),
                ContentSeed("TEXT", "む (mu) ➔ める (meru)\n"),
                ContentSeed("EXAMPLE", "読む ➔ 読める (can read)\n"),
                ContentSeed("TEXT", "る (ru) ➔ れる (reru)\n"),
                ContentSeed("EXAMPLE", "乗る ➔ 乗れる (can ride)\n"),
                ContentSeed("TEXT", "う (u) ➔ える (eru)\n"),
                ContentSeed("EXAMPLE", "買う ➔ 買える (can buy)\n"),

                ContentSeed("HEADER", "Group 3: The 2 Super-Special Cases\n"),
                ContentSeed("TEXT", "But of course, there are certain outliers, which are する and 来る...\n"),
                ContentSeed("EXAMPLE", "する → できる\n" +
                        "来る → 来られる\n"),

                ContentSeed("HEADER", "One More Thing…\n"),
                ContentSeed("TEXT", "When you use the \"can do\" form, the particle を (wo) gets shy and turns into が (ga). Normally you’ll say \n"),
                ContentSeed("EXAMPLE", "ケーキを食べます\n" +
                        "(I eat the cake)\n"),
                ContentSeed("TEXT", "But when it comes to “You can eat the cake”...\n"),
                ContentSeed("EXAMPLE", "ケーキが食べられます\n" +
                        "(I can eat cake.) \n"),

                ContentSeed("HEADER", "Don’t Get Confused…\n"),
                ContentSeed("TEXT", "Look at the two sentences below carefully…\n"),
                ContentSeed("EXAMPLE", "学校へ行かない。\n" +
                        "(I don’t go to school.)\n" +
                        "\n" +
                        "学校へ行けない。\n" +
                        "(I can’t go to school)\n"),
                ContentSeed("TEXT", "See the difference? Both sentences tell not to go to school, but apparently one tells not going, which is personal willingness, while the second one brings out the passive context. \n")
            )
        ),
        TopicSeed(
            topicId = 102, themeId = 3, levId = 2, title = "Passive Form", orderIndex = 2, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you're standing on a crowded Tokyo rush-hour train, and someone steps right on your brand-new white sneakers, if you say…\n"),
                ContentSeed("EXAMPLE", "隣の人が私の足を踏みました。\n" +
                        "(The person next to me stepped on my foot.)\n"),
                ContentSeed("TEXT", "That sounds super neutral—like a security camera recording! It completely misses the…\n"),
                ContentSeed("EXAMPLE", "\"Ugh, I was the victim / I received that action!\" \n"),
                ContentSeed("TEXT", "Drama that Japanese speakers love to flip the camera angle onto the receiver of an action..\n"),
                ContentSeed("EXAMPLE", "(\"was [verb]-ed by someone\")\n"),

                ContentSeed("HEADER", "～れる / ～られる"),
                ContentSeed("TEXT", "Think of building the Passive Form as shifting the verb to the \"a\" sound (just like ない-form!)..."),

                ContentSeed("HEADER", "Group 1 (ウ-verbs)\n"),
                ContentSeed("TEXT", "Change final ウ ➔ ア + れる, but watch out for verbs ending in う — change う to わ + れる...\n"),
                ContentSeed("EXAMPLE", "踏む (step on) ➔ 踏まれる (be stepped on)\n" +
                        "叱る ( scold) ➔ 叱られる (be scolded)\n" +
                        "呼ぶ (call) ➔ 呼ばれる (be called)\n" +
                        "言う (say) ➔ 言われる (be said / told)\n"),

                ContentSeed("HEADER", "Group 2 (ル-verbs)\n"),
                ContentSeed("TEXT", "Drop る + られる, notice this looks identical to the Potential Form like 食べられる, but the context tells you which one it is…\n"),
                ContentSeed("EXAMPLE", "食べる (eat) ➔ 食べられる (be eaten)\n" +
                        "褒める (praise) ➔ 褒められる (be praised)\n" +
                        "見る (see) ➔ 見られる (be seen)\n"),

                ContentSeed("HEADER", "Group 3 (Irregulars)\n"),
                ContentSeed("EXAMPLE", "する (do) ➔ される\n" +
                        "来る (come) ➔ 来られる (korareru)\n"),
                ContentSeed("TEXT", "Once built, ALL Passive Verbs conjugate just like normal Group 2 verbs…\n"),
                ContentSeed("EXAMPLE", "叱られます\n" +
                        "叱られました\n" +
                        "叱られない\n"),

                ContentSeed("HEADER", "The Real-Life Use of Passive Form\n"),
                ContentSeed("TEXT", "The Receiver becomes the topic (は / が), and the Doer gets marked with に...\n"),
                ContentSeed("EXAMPLE", "[Receiver] は [Doer] に + Passive Verb\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "私は先生に褒められました。\n" +
                        "(I was praised by the teacher.)\n" +
                        "\n" +
                        "私は母に叱られました。\n" +
                        "(I was scolded by my mom.)\n"),
                ContentSeed("TEXT", "Even if an action wasn't done directly to your body, like rain falling, or a baby crying, if it bothered or inconvenienced you, Japanese put it in the Passive Form…\n"),
                ContentSeed("EXAMPLE", "帰る途中で、雨に降られました。\n" +
                        "(Literally: On my way home, I got drenched by the rain )\n" +
                        "\n" +
                        "隣の席の赤ちゃんに泣かれて、寝られませんでした。\n" +
                        "(The baby in the next seat cried on me, so I couldn't sleep!)\n"),
                ContentSeed("TEXT", "When talking about events, inventions, or rules where the specific person doesn't matter, often with によって for creators/authors…\n"),
                ContentSeed("EXAMPLE", "オリンピックは4年に1回開かれます。\n" +
                        "(The Olympics are held once every 4 years.)\n"),
                ContentSeed("EXAMPLE", "この本は世界中の人に読まれています。\n" +
                        "(This book is read by people all over the world.)\n"),
                ContentSeed("EXAMPLE", "この絵はピカソによって描かれました。\n" +
                        "(This painting was painted by Picasso.)\n"),

                ContentSeed("HEADER", "Cheat Sheet\n"),
                ContentSeed("TEXT", "Watch how Active flips into Passive:\n"),
                ContentSeed("EXAMPLE", "Active: \n" +
                        "先生が 私を 褒めました。\n" +
                        "(The teacher praised me.)\n" +
                        "\n" +
                        "Passive: \n" +
                        "私は 先生に 褒められました。\n" +
                        "(I was praised by the teacher.)\n"),

                )
        ),
        TopicSeed(
            topicId = 103, themeId = 3, levId = 2, title = "Causative Form", orderIndex = 3, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "One day, you went home early and your younger sister (いもうと) asked why’re you home this early today? The fact is the teacher told the students to go home early, but how’re you going to tell? So right now, you’ll be learning the Causative Form (使役形)...\n"),

                ContentSeed("HEADER", "Group 1: ア-せる\n"),
                ContentSeed("TEXT", "Remember how we slid right to \"E\" before? Now we slide one step to the left, to the \"a\" column and add せる (seru)...\n"),
                ContentSeed("TEXT", "く ➔ かせる \n"),
                ContentSeed("EXAMPLE", "書く ➔ 書かせる \n" +
                        "(make/let write)\n"),
                ContentSeed("TEXT", "す ➔ させる \n"),
                ContentSeed("EXAMPLE", "話す ➔ 話させる\n" +
                        "(make/let speak)\n"),
                ContentSeed("TEXT", "む ➔ ませる \n"),
                ContentSeed("EXAMPLE", "読む ➔ 読ませる\n" +
                        "(make/let read)\n"),
                ContentSeed("TEXT", "つ ➔ たせる \n"),
                ContentSeed("EXAMPLE", "待つ ➔ 待たせる \n" +
                        "(make/let wait)\n"),
                ContentSeed("TEXT", "る ➔ らせる \n"),
                ContentSeed("EXAMPLE", "帰る ➔ 帰らせる \n" +
                        "(make/let go home)\n"),
                ContentSeed("TEXT", "There’s a special catch for う, that う will be transformed to わせる, for example…\n"),
                ContentSeed("EXAMPLE", "買う ➔ 買わせる \n" +
                        "(make/let buy)\n"),

                ContentSeed("HEADER", "Group 2: Chop る + Add させる! \n"),
                ContentSeed("TEXT", "For the verbs in this group, just drop the る (ru) and stick させる (saseru) onto the end…\n"),
                ContentSeed("EXAMPLE", "食べる ➔ 食べさせる\n" +
                        "(make/let eat)\n"),
                ContentSeed("EXAMPLE", "見る ➔ 見させる\n" +
                        "(make/let watch)\n"),
                ContentSeed("EXAMPLE", "起きる ➔ 起きさせる\n" +
                        "(make/let wake up)\n"),

                ContentSeed("HEADER", "Group 3: The 2 Outliers\n"),
                ContentSeed("TEXT", "Of course there will always be two different cases like…\n"),
                ContentSeed("EXAMPLE", "する ➔ させる\n" +
                        "(make/let do)\n" +
                        "\n" +
                        "来る (kuru) ➔ 来させる\n" +
                        "(kosaseru — make/let come)\n"),

                ContentSeed("HEADER", "So, How’d You Reply?\n"),
                ContentSeed("TEXT", "Now you’ve learned the causative form, you may simply reply to your sister…\n"),
                ContentSeed("EXAMPLE", "先生は生徒を帰らせました。\n" +
                        "(The teacher made the student go home.) \n"),
                ContentSeed("TEXT", "Remember this, when there is NO object (no を), use を for the person, but when there IS an object (with を), use に for the person, because Japanese doesn't allow two を's in one sentence. For example, your sister complains to you…\n"),
                ContentSeed("EXAMPLE", "母は私に野菜を食べさせました。\n" +
                        "(Mom made me eat vegetables.) \n"),

                ContentSeed("HEADER", "So From Now You Know…\n"),
                ContentSeed("TEXT", "させる contains two meanings, the one is to “Make\" and \"Let\". The exact same word can mean \"make/force\" OR \"let/allow\" depending on whether the person wants to do it…\n"),
                ContentSeed("TEXT", "Force/Direction: \n"),
                ContentSeed("EXAMPLE", "先生 は 学生 に 作文 を 書かせました。\n" +
                        "(The teacher made the students write an essay.) \n"),
                ContentSeed("TEXT", "Permission: \n"),
                ContentSeed("EXAMPLE", "父 は 子供たち に 好きな 事 を させました。\n" +
                        "(Dad let his kids do the things they liked.) \n"),

                ContentSeed("HEADER", "The Golden Rule…\n"),
                ContentSeed("TEXT", "Never use this on someone higher than you elders, that's super rude, use ～てもらう / ～ていただく instead…\n"),
                ContentSeed("EXAMPLE", "写真を撮ってもらえますか？\n" +
                        "(Could you take a picture for me?)\n"),
                ContentSeed("EXAMPLE", "先生に作文を直していただきました。 \n" +
                        "(I had the teacher correct my composition.)\n"),
            )
        ),
        TopicSeed(
            topicId = 104, themeId = 3, levId = 2, title = "Past Experience", orderIndex = 4, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Here, your friend asked you if you ate ラーメン before? You’re going to tell “Yes, I ate the ラーメン”, but you can’t say…\n"),
                ContentSeed("EXAMPLE", "ラーメンを食べました。\n" +
                        "(I ate the ramen)\n"),

                ContentSeed("HEADER", "The Formula\n"),
                ContentSeed("TEXT", "Because from the sentence you’re telling you ate the ramen, not answering “You ate it before”. Instead, to share a memory or experience from your past , you attach ことがある to the た-form, which is the plain past form of the verb.\n"),
                ContentSeed("TEXT", "So you may tell your friend…\n"),
                ContentSeed("EXAMPLE", "ラーメン を 食べた ことがあります。\n" +
                        "(I have eaten ramen before.) \n"),

                ContentSeed("HEADER", "But What If \"I Have NEVER Done It\" \n"),
                ContentSeed("TEXT", "Your friend then asked you, “Have you eaten 納豆 before?\", and the fact is you never and not even once. But how are you going to express it? If you say…\n"),
                ContentSeed("EXAMPLE", "納豆を食べたことがありません\n" +
                        "(I have never eaten natto)\n"),
                ContentSeed("TEXT", "Yes, it is correct, just change あります to ありません. It has the same meaning,  but what about clarifying “Not even once?”. You may use  一度も (いちども)...\n"),
                ContentSeed("EXAMPLE", "私は一度もなっとうを食べたことがありません。\n" +
                        "(I have never eaten natto, not even once.) \n"),
                ContentSeed("TEXT", "Right here, 一度 means the “One time” or “Once”. So 一度も means \"even once\" or \"not even one time\". \n"),

                ContentSeed("HEADER", "Two Golden Rules \n"),
                ContentSeed("TEXT", "Don't use words like きのう (yesterday) or 先週 (last week) with ～たことがある. If you want to talk about last week, just use normal past tense (~ました). \n"),
                ContentSeed("EXAMPLE", "❌ 先週、富士山に登ったことがあります。\n"),
                ContentSeed("EXAMPLE", "⭕ 先週、富士山に登りました。\n" +
                        "(I climbed Mt. Fuji last week.)\n"),
                ContentSeed("TEXT", "Don't Put \"あります\" in the Past Tense! Because your life experience is still a memory you have right now, never say ～ことがありました \n"),
                ContentSeed("EXAMPLE", "❌ 新幹線に乗ったことがありました。\n"),
                ContentSeed("EXAMPLE", "⭕ 新幹線に乗ったことがあります。\n" +
                        "(I have ridden the Shinkansen.)\n")
            )
        ),
        TopicSeed(
            topicId = 105, themeId = 3, levId = 2, title = "Coherent", orderIndex = 5, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you have a great result, and your friend asks the secret behind it. Your reply is simple, the fact is you listened to music while you’re studying. Then you just reply…\n"),
                ContentSeed("EXAMPLE", "音楽を聴きました\n" +
                        "(I listened to music)\n"),
                ContentSeed("TEXT", "Your friend heard it and confused, what has listening to music had to do with studying?  To show that you are doing two actions at the exact same time (multitasking!), you glue them together using ～ながら!\n"),

                ContentSeed("HEADER", "The Magic Formula \n"),
                ContentSeed("TEXT", "Just remember…\n"),
                ContentSeed("EXAMPLE", "Verb 1 (ます-stem, drop ます) + ながら + Verb 2 \n"),
                ContentSeed("TEXT", "So you may reply to your friend…\n"),
                ContentSeed("EXAMPLE", "音楽を聴きながら、勉強します\n" +
                        "(I listened to music while studying)\n"),
                ContentSeed("TEXT", "Now, you realized it? — it expresses multitasking in your daily life. For example…\n"),
                ContentSeed("EXAMPLE", "ご飯を食べながら、テレビを見ます\n" +
                        "(I watch TV while eating dinner.) \n"),
                ContentSeed("EXAMPLE", "歩きながら、スマホを見ないでください\n" +
                        "(Please don't look at your smartphone while walking!) \n"),

                ContentSeed("HEADER", "Two Golden Rules to Remember! \n"),
                ContentSeed("TEXT", "The Verb 2 is always the main action you are focusing on, and Verb 1 with ながら is the background action happening at the same time. \n"),
                ContentSeed("EXAMPLE", "音楽を聴きながら、勉強します。\n" +
                        "(I study while listening to music.) \n"),
                ContentSeed("EXAMPLE", "勉強しながら、音楽を聴きます。\n" +
                        "(I listen to music while studying  \n"),
                ContentSeed("TEXT", "Both sentences show different goals. Just remember, the last verb in the sentence shows the main goal. Besides, both actions must be done by the same person. You can't say like…\n"),
                ContentSeed("EXAMPLE", "❌ 母が料理をしながら、父はテレビを見ています。 \n" +
                        "(Because Mom is cooking and Dad is watching TV) \n"),
                ContentSeed("TEXT", "One more thing, when it comes to する, it will be transformed to して. Hence in the sentence you will drop て, connect with  ながら → しながら。\n")
            )
        ),
        TopicSeed(
            topicId = 106, themeId = 3, levId = 2, title = "Listing Actions", orderIndex = 6, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "During an interview, your interviewer asked “What do you do during your weekend?”, so you want to tell…\n"),
                ContentSeed("EXAMPLE", "“I will go shopping, listening to music and watching the movie”\n"),
                ContentSeed("TEXT", "So you organized all the actions you’ll do and replied…\n"),
                ContentSeed("EXAMPLE", "買い物にスーパーへ行って、音楽を聴いて、映画を見ます。\n"),
                ContentSeed("TEXT", "But then you realized, it’s NOT asking about the sequence of what you’ll perform, the question asks what is the list of actions you’ll do. \n"),

                ContentSeed("HEADER", "Magical Formula…\n"),
                ContentSeed("TEXT", "To give a casual, mixed-up list of example activities, without caring about the order, and hinting that you might do other things too, you should use ～たり～たりします...\n"),
                ContentSeed("EXAMPLE", "Verb 1 (た-form) + り、Verb 2 (た-form) + り 、...... + たりします \n"),
                ContentSeed("TEXT", "So, based on the formula, now let's fix your interview answer so it sounds super natural…\n"),
                ContentSeed("EXAMPLE", "スーパーへ買い物に行ったり、音楽を聴いたり、映画を見たりします\n"),

                ContentSeed("HEADER", "Three Golden Rules to Remember…\n"),
                ContentSeed("TEXT", "Don't Forget the Boss \"します\" at the end, unlike ～て, you can't just end a sentence on ～たり. You always need します or しました for past tense, したいです for \"want to do\" at the very end to show the tense! \n"),
                ContentSeed("TEXT", "Watch Out for \"だり\", if the verb's た-form ends in だ (like 読んだ or 泳いだ), it becomes だり (読んだり, 泳いだり).\n"),
                ContentSeed("TEXT", "Order Doesn't Matter, even if you put \"watching a movie\" first and \"shopping\" second, the meaning stays the exact same it's just a grab-bag of examples!\n")
            )
        ),
        TopicSeed(
            topicId = 107, themeId = 3, levId = 2, title = "Normalizing Verb", orderIndex = 7, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you are playing a game of \"Two Truths and a Lie\" with your new classmates, and you want to tell them:\n"),
                ContentSeed("EXAMPLE", "\"I like walking around the lake.\" \n"),
                ContentSeed("TEXT", "So you grab the action word \"to walk\" (散歩します / 散歩する) and try to plug it into \"I like ~\" (~が好きです):\n"),
                ContentSeed("EXAMPLE", "❌ 散歩するが好きです。\n"),
                ContentSeed("TEXT", "But wait a second, why does that sound broken?! Because が is a picky eater, it ONLY pairs the nouns and NOT raw action words!\n"),

                ContentSeed("HEADER", "Magic Formula…\n"),
                ContentSeed("TEXT", "To feed an action word to が, を, or は, we need to pack that verb inside a \"Noun Lunchbox\"! That's called Nominalizing a Verb  using の  and こと...\n"),
                ContentSeed("EXAMPLE", "Verb (Dictionary Form) + の / こと\n"),
                ContentSeed("TEXT", "Now your sentence should be…\n"),
                ContentSeed("EXAMPLE", "私は散歩するのが好きです。\n" +
                        "(I like to go out for walk.) \n"),

                ContentSeed("HEADER", "の vs. こと, Which Lunchbox Do I Pick?\n"),
                ContentSeed("TEXT", "Both are the best choice and you can use either one. However, the super clear rules stated for when ONLY こと or ONLY の is allowed, let's check them out…\n"),

                ContentSeed("HEADER", "こと \n"),
                ContentSeed("TEXT", "Certain set grammar patterns are super loyal and ONLY accept こと. For example you want to talk about your hobby…\n"),
                ContentSeed("EXAMPLE", "私の趣味は本を読むことです。\n" +
                        "(My hobby is reading books.) \n"),
                ContentSeed("TEXT", "Or the things you can do…\n"),
                ContentSeed("EXAMPLE", "すしを作ることができます。\n" +
                        "(I can make sushi.) \n"),
                ContentSeed("TEXT", "Or you want to share your experience…\n"),
                ContentSeed("EXAMPLE", "アフリカへ行ったことがあります。\n" +
                        "(I have been to Africa.) \n"),
                ContentSeed("TEXT", "Or something you’ve decided to do…\n"),
                ContentSeed("EXAMPLE", "家へ帰ることにしました。\n" +
                        "(I/We decided to return home.) \n"),

                ContentSeed("HEADER", "の "),
                ContentSeed("TEXT", "Use の (and NEVER こと!) in the situation like when you want to talk about Time, Money, or Purpose, but here you’ll be using (～のに):\n"),
                ContentSeed("EXAMPLE", "歩くのに1時間かかりません。\n" +
                        "(It takes less than 1 hour to walk.)  \n"),
                ContentSeed("TEXT", "At the same time, it also uses right before \"Sense & Action\" verbs like…\n"),
                ContentSeed("EXAMPLE", "見る (see)\n" +
                        "聞く (hear)\n" +
                        "待つ (wait)\n" +
                        "手伝う (help)\n" +
                        "やめる (stop)\n" +
                        "忘れる (forget)\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "宿題を持ってくるのを忘れました。\n" +
                        "(I forgot to bring my homework.)\n"),
                ContentSeed("EXAMPLE", "太郎くんがあそんでいるのが見えます。\n" +
                        "(I can see Taro playing.)\n"),
                ContentSeed("EXAMPLE", "たばこを吸うのをやめた。\n" +
                        "(I quit smoking.)\n"),
                ContentSeed("TEXT", "When emphasizing a question with 「のは」:\n"),
                ContentSeed("EXAMPLE", "あそこにいるのはだれですか。\n" +
                        "(Who is the person over there?) \n"),
            )
        ),
        TopicSeed(
            topicId = 108, themeId = 3, levId = 2, title = "Transitive & Intransitive Verb", orderIndex = 8, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you walk into your classroom early in the morning and see the window wide open, with a cool breeze blowing in. \n"),
                ContentSeed("TEXT", "You didn't see who opened it, you just noticed the window was open! Now, if you want to tell your friend \"The window is open\", you might grab the verb…\n"),
                ContentSeed("EXAMPLE", "\"to open\" \n" +
                        "(開ける / akeru) \n"),
                ContentSeed("TEXT", "That’s what you learned in N5 and you’ll say…\n"),
                ContentSeed("EXAMPLE", "❌ まどを開けています\n"),
                ContentSeed("TEXT", "Why did that sound weird?! \n"),
                ContentSeed("TEXT", "Because in Japanese, action words split into two secret twins depending on whether a person is doing the action OR the thing is just happening by itself…\n"),

                ContentSeed("HEADER", "\"By Itself\" vs. \"Someone Does It\" \n"),
                ContentSeed("TEXT", "Think of every pair of twin verbs like a Ghost vs. a Human, Intransitive Verb (自動詞) will be \"Ghost / By Itself\" Verb while the Transitive Verb (他動詞) will be \"Human / Action\" Verb…\n"),

                ContentSeed("HEADER", "Intransitive Verb (自動詞)\n"),
                ContentSeed("TEXT", "So in a situation, ask yourself “Who does it? Nobody?” So the thing just moves or changes on its own, which will be using が...\n"),
                ContentSeed("EXAMPLE", "ドアが開く \n" +
                        "(The door opens.) \n"),

                ContentSeed("HEADER", "Transitive Verb (他動詞) \n"),
                ContentSeed("TEXT", "Here in this situation, ask yourself again, “Who does it? A person or animal?” if it actively does the action to an object, which will be using を...\n"),
                ContentSeed("EXAMPLE", "ドアを開ける \n" +
                        "(I open the door.) \n"),

                ContentSeed("HEADER", "What’s the Difference?\n"),
                ContentSeed("TEXT", "I know you might be confused. You might heard of 開く, but what is 開ける? Basically both means “to open” it’s just…\n"),
                ContentSeed("EXAMPLE", "開く = intransitive verb\n" +
                        "開ける = transitive verb\n"),
                ContentSeed("TEXT", "You might think that 開ける is a potential form, well — it is not, 開ける is a dictionary form for transitive “to open”, well there are more…\n"),
                ContentSeed("EXAMPLE", "ドアが開く (opens) \n" +
                        "\uD83C\uDD9A \n" +
                        "ドアを開ける (open something)\n"),
                ContentSeed("TEXT", "and…\n"),
                ContentSeed("EXAMPLE", "ドアが閉まる (closes) \n" +
                        "\uD83C\uDD9A \n" +
                        "ドアを閉める (close something)\n"),
                ContentSeed("TEXT", "and…\n"),
                ContentSeed("EXAMPLE", "電気が消える (goes out) \n" +
                        "\uD83C\uDD9A \n" +
                        "電気を消す (turn something off)\n"),
                ContentSeed("TEXT", "Lots of \"Human-performed\" verbs end in -eru like 開ける, 閉める, つける, while lots of “Ghost-performed\" verbs end in -aru like 閉まる, 始まる, 止まる.\n"),

                ContentSeed("HEADER", "Describing What You See…\n"),
                ContentSeed("TEXT", "Now, once the action is finished and you are looking at the result, which ending do you attach? Remember you learned ある and いる? You’ll be using the same concept here…\n"),

                ContentSeed("HEADER", "Intransitive (が) + ～ています \n"),
                ContentSeed("TEXT", "Use this when you simply look at something and report its current condition, no focus on who did it, it's just in that state…\n"),
                ContentSeed("EXAMPLE", "[Thing] + が + [Intransitive Verb て-form] + います\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "まどがわれてています\n" +
                        "(The window is broken.)\n"),

                ContentSeed("HEADER", "Transitive (を / が) + ～てあります \n"),
                ContentSeed("TEXT", "Use this when someone intentionally does something on purpose, usually to prepare for something and the result is still sitting there waiting…\n"),
                ContentSeed("EXAMPLE", "[Thing] + が（or を）+ [Transitive Verb て-form] + あります \n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "テーブルの上に花が飾ってあります。\n" +
                        "(Flowers have been arranged/decorated on the table)\n"),

                ContentSeed("HEADER", "Super-Easy Memory Trick! \n"),
                ContentSeed("EXAMPLE", "が + ～ています \n"),
                ContentSeed("TEXT", "The context is like\"Oh look, it's like that.\" Just reporting the scene!\n"),
                ContentSeed("EXAMPLE", "が/を + ～てあります\n"),
                ContentSeed("TEXT", "The context is like \"Aha! Somebody set this up on purpose!\" Prepared by a human!\n")

                )
        ),
        TopicSeed(
            topicId = 109, themeId = 3, levId = 2, title = "Regrets & Completion", orderIndex = 9, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you buy a giant box of your favorite chocolates to share with your friends tomorrow, you decide to eat just one while watching a movie… and suddenly, you look down and the box is completely empty! But wait, if you just tell your friend:\n"),
                ContentSeed("EXAMPLE", "❌ 全部食べました。\n" +
                        "(I ate all of it.)\n"),
                ContentSeed("TEXT", "It sounds plain and it misses the feeling of telling…\n"),
                ContentSeed("EXAMPLE", "\"Oops! It's completely gone!\" \n" +
                        "or \n" +
                        "\"Oh no, what did I do?!\"\n"),
                ContentSeed("TEXT", "Instead, you should use ～てしまう\n"),

                ContentSeed("HEADER", "The Magic Formula\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + しまう / しまいます (Past: しまった / しまいました)\n"),
                ContentSeed("TEXT", "So, based on the formula, you may tell your friend…\n"),
                ContentSeed("EXAMPLE", "全部 食べて しまう。\n" +
                        "(I ate all of it.)\n"),
                ContentSeed("TEXT", "Or you want to speak politely…\n"),
                ContentSeed("EXAMPLE", "全部 食べて しまいました。\n" +
                        "(I ate all of it.)\n"),
                ContentSeed("TEXT", "But, what exactly does it mean? There are two uses of it…\n"),

                ContentSeed("HEADER", "Expressing \"All Done / Completely Finished!\" \n"),
                ContentSeed("TEXT", "Use this when a big task or action that takes time is 100% finished, often earlier or faster than expected…\n"),
                ContentSeed("EXAMPLE", "忘れてしまう\n" +
                        "(Completely forgot)\n" +
                        "\n" +
                        "のんでしまう\n" +
                        "(Drank all of it)\n"),

                ContentSeed("HEADER", "Expressing “Oops! Accident / Regret!” \n"),
                ContentSeed("TEXT", "Use this when something unfortunate happens, you make a mistake, or you feel bad/troubled about what happened…\n"),
                ContentSeed("EXAMPLE", "財布 を なく してしまいました。\n" +
                        "(I lost my wallet)  \n" +
                        "\n" +
                        "バスが行ってしまった。\n" +
                        "(The bus already left without me) \n"),

                ContentSeed("HEADER", "Secret Casual Shortcut \n"),
                ContentSeed("TEXT", "If you watched Japanese anime or drama, you might sometime heard them say something ends with ちゃった or ちゃう, it’s actually the same usage of 〜てしまう, but it only suitable in casual conversation...\n"),
                ContentSeed("EXAMPLE", "食べてしまった ➔ 食べちゃった！ \n" +
                        "(I ate it all!)\n"),
                ContentSeed("EXAMPLE", "忘れてしまった ➔ 忘れちゃった！ \n" +
                        "(I totally forgot!)\n"),

                ContentSeed("HEADER", "One More Thing…\n"),
                ContentSeed("TEXT", "You might be confused ~てしまう and ~てしまった, what’s the difference? Why does both sound like past tense but yet there's a difference?\n"),

                ContentSeed("HEADER", "～てしまう (Present / Future)\n"),
                ContentSeed("TEXT", "Will sound like \"Will finish\" or \"End up doing\", so use this when the action hasn't happened yet or you are planning to finish something, or warning about a future mistake. You can express that you’re planning on something…\n"),
                ContentSeed("EXAMPLE", "今日この本を読んでしまう。\n" +
                        "(I will finish reading this book by the end of today)\n"),
                ContentSeed("TEXT", "Or you can warn someone about something in the future…\n"),
                ContentSeed("EXAMPLE", "明日遅刻してしまうよ。\n" +
                        "(You will end up being late tomorrow.)\n"),

                ContentSeed("HEADER", "～てしまった (Past) \n"),
                ContentSeed("TEXT", "Will sound like “Already finished\" or “Accidentally end up done\" something, so use this when the action hasn't happened yet or you are planning to finish something, or warning about a future mistake. You can describe a completed action…\n"),
                ContentSeed("EXAMPLE", "宿題を全部やってしまった。\n" +
                        "(I already finished doing all my homework)\n"),
                ContentSeed("TEXT", "Or you can express something you did and regretted…\n"),
                ContentSeed("EXAMPLE", "ケーキを全部食べてしまった。\n" +
                        "(I accidentally ate the whole cake.)\n")

            )
        ),
        TopicSeed(
            topicId = 110, themeId = 3, levId = 2, title = "Preparation & State Persistence", orderIndex = 10, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you are throwing an awesome birthday party at your house tonight! Before your friends arrive, you need to get everything ready. Then, once you finish setting everything up, your guests walk in and admire how the room looks…\n"),
                ContentSeed("TEXT", "If you just say: \n"),
                ContentSeed("EXAMPLE", "❌ 部屋を掃除します。\n" +
                        "(I clean the room.) \n" +
                        "\n" +
                        "❌ 机に花を飾りました。\n" +
                        "(I decorated flowers on the table.) \n"),
                ContentSeed("TEXT", "It doesn't show the \"getting ready in advance\" feeling or the \"look, it's already set up and waiting!”\n"),

                ContentSeed("HEADER", "～ておく (Action / Prep Power)\n"),
                ContentSeed("TEXT", "Think of ～ておく as the \"Before-Hand Helper\"! You are doing an action now so in the future-you have an easier time later…\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + おく / おきます \n"),
                ContentSeed("TEXT", "If you want to tell you're preparing something in advance…\n"),
                ContentSeed("EXAMPLE", "旅行に行く前に、ホテルを予約しておきます。\n" +
                        "(Before going on a trip, I book a hotel in advance.)\n"),
                ContentSeed("TEXT", "Doing something next time…\n"),
                ContentSeed("EXAMPLE", "資料を準備しておきます。 \n" +
                        "(I'll prepare the documents ahead of time by next time.)\n"),

                ContentSeed("HEADER", "What is ～おいて\n"),
                ContentSeed("TEXT", "Yes, おいて is the て-form of おく, you use おいて whenever you connect ～ておく to another grammar point, such as making a request or describing an ongoing state…\n"),
                ContentSeed("EXAMPLE", "そのままにしておいてください。\n" +
                        "(Please leave it as is.)\n"),
                ContentSeed("TEXT", "Just remember, when your action describe is using て-form, change your おく to おいて. From the sentence, it says して is the て-form of する, hence…\n"),
                ContentSeed("EXAMPLE", "そのままにして (as it was) \n" +
                        "+ \n" +
                        "おいて(leave it) \n" +
                        "+ \n" +
                        "ください (please)\n"),

                ContentSeed("HEADER", "～てある (Result / Picture Power) \n"),
                ContentSeed("TEXT", "You already used ～ておく to set up the party room, and now your friend walks in and looks around. How do we describe what we see? With ～てある...\n"),
                ContentSeed("EXAMPLE", "[Thing] \n" +
                        "+ \n" +
                        "が（or を）\n" +
                        "+ \n" +
                        "[Transitive Verb て-form] \n" +
                        "+ \n" +
                        "ある / あります \n"),
                ContentSeed("TEXT", "So based on the formula, you can tell your friend…\n"),
                ContentSeed("EXAMPLE", "いろいろ な 料理 が 作って あります。\n" +
                        "(Various dishes have been made and are sitting on the table!) \n"),

                ContentSeed("HEADER", "～ておく vs. ～てある \n"),
                ContentSeed("TEXT", "But what’s the difference? How’re you going to know which to use? Simply remember, use ～ておく, when you doing the action to get ready…\n"),
                ContentSeed("EXAMPLE", "ケーキを冷蔵庫に入れておきます\n" +
                        "(I'll chill the cake in the fridge before the guests come!)\n"),
                ContentSeed("TEXT", "Use ～てある when you looking at the finished result…\n"),
                ContentSeed("EXAMPLE", "冷蔵庫にケーキが入れてあります\n" +
                        "(Look, the cake is already chilled and waiting in the fridge!)\n")

            )
        ),
        TopicSeed(
            topicId = 111, themeId = 3, levId = 2, title = "Expressing Reasons", orderIndex = 11, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "I’m not going to hit around the bushes, since you’ve learned learned the ～から in N5 to express the reason. But in N4, you will learn how to use ので to express the reason. Why? You’ll see the difference…\n"),
                ContentSeed("TEXT", "Imagine you have a bad fever and need to ask your teacher or boss if you can go home early.  If you use ～から (kara), it can sometimes sound a little blunt or pushy, like…\n"),
                ContentSeed("EXAMPLE", " ねつがあるから、帰ります。\n" +
                        "\"I have a fever, so I'm leaving.\"\n"),
                ContentSeed("TEXT", "You’re not expressing the reason politely, you’re informing the reason and asking for understanding as the matter of course. \n"),

                ContentSeed("HEADER", "The Magic Formula\n"),
                ContentSeed("TEXT", "Just like ～から, ～ので attaches to the Dictionary Form, except for two super important outliers, they refuse to let だ touch ので, so だ transforms into な. But in general…\n"),
                ContentSeed("EXAMPLE", "[Reason] + ので、[Result]\n"),
                ContentSeed("TEXT", "So, you can answer your teacher…\n"),
                ContentSeed("EXAMPLE", "ねつあるので、帰ります。\n" +
                        "\"Since I have a fever, I’m leaving.\"\n"),

                ContentSeed("HEADER", "Two Outliers:\n"),
                ContentSeed("TEXT", "The two special cases are な-Adjectives and Nouns…\n"),

                ContentSeed("HEADER", "な-Adjectives\n"),
                ContentSeed("TEXT", "When it comes to な-Adjectives, you must drop だ ➔ な + ので...\n"),
                ContentSeed("EXAMPLE", "地下鉄は 便利な ので、いろいろなところへ行きます。\n" +
                        "(Since the subway is convenient, I go to many places.)\n"),

                ContentSeed("HEADER", "Nouns\n"),
                ContentSeed("TEXT", "Similar to the な-Adjectives, but instead of saying using ~だ, you must drop だ ➔ な + ので...\n"),
                ContentSeed("EXAMPLE", "今日は休みなので、動物園へ行きます。\n" +
                        "(Since today is a day off, I'm going to the zoo.) \n"),

                ContentSeed("HEADER", "～から vs. ～ので — Why Pick ので? \n"),
                ContentSeed("TEXT", "Simple reason is because using ので is more polite and soften your tone, and it also sound more natural when expressing the reason without the bossiness tone…\n"),
                ContentSeed("EXAMPLE", "ねつがあるから、帰ります。\n" +
                        "\"I have a fever, so I'm leaving.\"\n"),
                ContentSeed("TEXT", "vs"),
                ContentSeed("EXAMPLE", "ねつあるので、帰ります。\n" +
                        "\"Since I have a fever, I’m leaving.\"\n")

            )
        ),
        TopicSeed(
            topicId = 112, themeId = 3, levId = 2, title = "Unexpected Outcome", orderIndex = 12, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Well this topic will be quick and optional, but trust me I’m not wasting your time. Imagine you’re being accused of forgetting to bring the textbook, you can’t tell your teacher…\n"),
                ContentSeed("EXAMPLE", "もう持ってきました\n" +
                        "（I already brought it.)\n"),
                ContentSeed("TEXT", "Why does that feel incomplete? Because if you just say…\n"),
                ContentSeed("EXAMPLE", "\"I already brought it\""),
                ContentSeed("TEXT", "It misses the \"Even though I brought it\" feeling of shock, frustration, or disappointment! \n"),

                ContentSeed("HEADER", "The Magic Formula \n"),
                ContentSeed("TEXT", "～のに is the exact opposite of ～ので, and it follows the exact same LEGO rule, which is to attach it to the Plain Form (普通形) and turn だ into な for Nouns and な-adjectives. Let’s not confuse you with words, let’s take a look at the examples…\n"),

                ContentSeed("HEADER", "Plain Form (普通形)\n"),
                ContentSeed("EXAMPLE", "もう持って来た のに、先生に怒られました。\n" +
                        "(Even though I already brought it, I got scolded by the teacher!)\n"),

                ContentSeed("HEADER", "い-Adjectives (Plain Form) + のに:\n"),
                ContentSeed("EXAMPLE", "テストは難しかった のに、100点を取りました。\n" +
                        "(Even though the test was hard, I got 100 points!)\n"),

                ContentSeed("HEADER", "な-Adjectives (drop だ ➔ な) + のに:\n"),
                ContentSeed("EXAMPLE", "リンさんは歌が上手な のに、みんなの前で歌いません。\n" +
                        "(Even though Lin-san is good at singing, she won't sing in front of everyone.)\n"),

                ContentSeed("HEADER", "Nouns (drop だ ➔ な) + のに:\n"),
                ContentSeed("EXAMPLE", "もう3月な のに、とても寒いですね。\n" +
                        "(Even though it's already March, it's freezing cold!)\n"),

                ContentSeed("HEADER", "Golden Rules\n"),
                ContentSeed("TEXT", "Remember, using のに carries the emotions in the sentence. Unlike でも, ～のに always packs your personal feelings of surprise, regret, or annoyance like…\n"),
                ContentSeed("EXAMPLE", "もう持って来た のに\n"),
                ContentSeed("TEXT", "The emotional context be like…\n"),
                ContentSeed("EXAMPLE", "(Urgh, I remember I actually brought it, where is it???)\n"),
                ContentSeed("TEXT", "Besides, you don't put commands or requests after ～のに. Never end a ～のに sentence with…\n"),
                ContentSeed("EXAMPLE", "\"Please do ~\" (~てください) \n" +
                        "or \n" +
                        "\"Let's ~\" (~ましょう)\n"),
                ContentSeed("TEXT", "Just state the surprising fact that happened.\n"),

            )
        ),
        TopicSeed(
            topicId = 113, themeId = 3, levId = 2, title = "Expressing Opinion", orderIndex = 13, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re looking at the dark cloud, and you shout if you just shout…\n"),
                ContentSeed("EXAMPLE", "❌ 明日、雨が降ります。\n" +
                        "(Tomorrow, it will rain.) \n"),
                ContentSeed("TEXT", "But then the sun comes out, which makes you a liar.  But how’re you going to express your opinions or your thought on something?\n"),
                ContentSeed("TEXT", "To avoid sounding like a weather fortune-teller who made a promise, you wrap your thought inside a \"Thought Bubble\" using ～と思います.\n"),

                ContentSeed("HEADER", "The Magic Formula \n"),
                ContentSeed("TEXT", "Remember we learned と we’ve learned in N5? Think of と as a quotation mark (\" \") that catches your whole thought and hands it to 思います. \n"),
                ContentSeed("TEXT", "Inside that thought bubble, EVERYTHING must be in the Plain Form (普通形). There is no polite です or ます allowed inside the bubble and for Nouns and な-adjectives, don't forget to put だ back in!\n"),

                ContentSeed("HEADER", "Verbs + と思う:\n"),
                ContentSeed("TEXT", "In the verb, use the dictionary form + ～と思う...\n"),
                ContentSeed("EXAMPLE", "明日雨が降ると思います。\n" +
                        "(I think it will rain tomorrow.)\n"),

                ContentSeed("HEADER", "い-Adjectives + と思う:\n"),
                ContentSeed("TEXT", "Same formula works here, just add the い-Adjectives + と思う...\n"),
                ContentSeed("EXAMPLE", "日本の食べ物はおいしいと思います。\n" +
                        "(I think Japanese food is delicious.)\n"),

                ContentSeed("HEADER", "な-Adjectives + と思う:\n"),
                ContentSeed("TEXT", "But when it comes to な-Adjectives, drop the な and change it to な-Adjectives + だ + と思う...\n"),
                ContentSeed("EXAMPLE", "この町は静かだと思います。\n" +
                        "(I think this town is quiet.)\n"),

                ContentSeed("HEADER", "Nouns (keep だ!) + と思う:\n"),
                ContentSeed("TEXT", "Same as な-Adjectives, add the だ after the nouns + と思う...\n"),
                ContentSeed("EXAMPLE", "あの人は先生だと思います。\n" +
                        "(I think that person is a teacher.)\n"),

                ContentSeed("HEADER", "Three Superpowers of 「～と思います」\n"),
                ContentSeed("TEXT", "In your sentences, you can express your predicting or guessing…\n"),
                ContentSeed("EXAMPLE", "電車が遅れているので、会議に間に合わないと思います。\n" +
                        "(Since the train is delayed, I think I won't make it in time for the meeting.)\n"),
                ContentSeed("TEXT", "You may also sharing your personal opinion like we’ve been discussed:\n"),
                ContentSeed("EXAMPLE", "私はスマホはとても便利だと思います。\n" +
                        "(I think smartphones are very convenient.)\n"),
                ContentSeed("TEXT", "You may also asking what someone else thinks…\n"),
                ContentSeed("EXAMPLE", "日本の生活はどう思いますか。\n" +
                        "(What do you think about life in Japan?)\n"),
                ContentSeed("TEXT", "\n" +
                        "But watch it carefully, when you’re asking someone どう, you don’t need と, it makes the sentence weird and abnormal.\n"),

                ContentSeed("HEADER", "Golden Rules\n"),
                ContentSeed("TEXT", "When you want to express “I don’t think…” you don’t say something like…\n"),
                ContentSeed("EXAMPLE", "❌ ~と思いません"),
                ContentSeed("TEXT", "If you want to express \"I don't think …\", just use the…\n"),
                ContentSeed("EXAMPLE", "Negation Form +  ~と思います\n"),
                ContentSeed("TEXT", "When you’re using ~と思います, it only express your own opinion, if you want to express someone’s opinion, just use ~と思っています…\n"),
                ContentSeed("EXAMPLE", "[Person] は + [Someone’s Thought] + と思っています\n"),
                ContentSeed("TEXT", "Just like before, everything inside the thought bubble stays in the Plain Form (普通形), and keep だ for Nouns and な-adjectives! For example…\n"),
                ContentSeed("EXAMPLE", "田中さんは日本の生活は便利だと思っています。\n" +
                        "(Tanaka-san thinks life in Japan is convenient.)\n")

            )
        ),
        TopicSeed(
            topicId = 114, themeId = 3, levId = 2, title = "Expressing Question", orderIndex = 14, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember the you learned the Demonstratives & Directives in N5? And you’ve learned how to ask questions using \n"),
                ContentSeed("EXAMPLE", "どれ\n" +
                        "どこ\n" +
                        "どちら\n" +
                        "どの\n"),
                ContentSeed("TEXT", "These question words (疑問詞) are great when you want to ask a direct question like: \n"),
                ContentSeed("EXAMPLE", "トイレはどこですか。\n" +
                        "(Where is the restroom?)\n"),
                ContentSeed("TEXT", "BUT what happens when you want to put that question inside a bigger sentence like…\n"),
                ContentSeed("EXAMPLE", "\"I don't know where the restroom is\" \n" +
                        "or\n" +
                        " \"Please tell me which one is delicious\""),
                ContentSeed("TEXT", "If you just smash two sentences together…\n"),
                ContentSeed("EXAMPLE", "❌ トイレはどこですか知りません。 \n"),
                ContentSeed("TEXT", "That sounds like a robot glitching, now you’ll learn how 疑問詞 + か (Question Word ) and ～かどうか (\"whether or not\")\n"),

                ContentSeed("HEADER", "Question Word + か \n"),
                ContentSeed("TEXT", "Use this when your inside-question has a Question Word like…\n"),
                ContentSeed("EXAMPLE", "どこ = where \n" +
                        "だれ = who\n" +
                        "いつ = when\n" +
                        "何 = what\n" +
                        "どれ = which\n" +
                        "どう = how\n" +
                        "いくら = how much\n"),
                ContentSeed("TEXT", "Verbs / い-Adjectives (Plain Form) + か\n"),
                ContentSeed("EXAMPLE", "鈴木さんがいつ来るか知りません。\n" +
                        "(I don't know when Suzuki-san will come.) \n"),
                ContentSeed("TEXT", "Nouns / な-Adjectives (DROP だ! \uD83D\uDEA8) + か\n"),
                ContentSeed("EXAMPLE", "トイレがどこかわかりません。\n" +
                        "(I don't know where the restroom is.)\n"),
                ContentSeed("TEXT", "Notice that! Unlike 〜と思います, か is allergic to だ—so drop だ completely for Nouns and な-adjectives.\n"),

                ContentSeed("HEADER", "～かどうか (\"Whether or not / If\") \n"),
                ContentSeed("TEXT", "What if your inside-question is a Yes / No question, so it has NO question word like where or when, then you wrap the plain-form statement in ～かどうか! \n"),
                ContentSeed("TEXT", "Verbs / い-Adjectives (Plain Form) + かどうか\n"),
                ContentSeed("EXAMPLE", "このりんごが 甘い かどうか 食べてみます。\n" +
                        "(I'll try eating this apple to see if it's sweet or not.)\n"),
                ContentSeed("TEXT", "Nouns / な-Adjectives (DROP だ! \uD83D\uDEA8) + かどうか:\n"),
                ContentSeed("EXAMPLE", "その店が有名かどうか知りません。\n" +
                        "(I don't know if that shop is famous or not.)\n"),

                ContentSeed("HEADER", "Quick Cheat Sheet \n"),
                ContentSeed("TEXT", "Has a Question Word (どこ、 いつ、 だれ、 何、 どれ)? \n"),
                ContentSeed("EXAMPLE", "Use [Question Word] + ... + か\n"),
                ContentSeed("TEXT", "No Question Word (Yes/No choice)? \n"),
                ContentSeed("EXAMPLE", "Use ... + かどうか\n")
            )
        ),
        TopicSeed(
            topicId = 115, themeId = 3, levId = 2, title = "Making Requests", orderIndex = 15, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "You really need to pay 100% of your attention to this topic, this is the most important lesson you will apply if you’re communicating with real Japanese.\n"),
                ContentSeed("TEXT", "Imagine you’re visiting a museum and you found something interesting, but you’ve no idea if you can take pictures of it, if you just walk up to the museum guard and say: \n"),
                ContentSeed("EXAMPLE", "❌ 写真を撮ります。\n" +
                        "(I will take a picture.) \n"),
                ContentSeed("TEXT", "Whoa, slow down! From the sentence you’re informing you’ll take the picture instead of asking for permission, so how are you going to ask? To survive and shine in real-life Japan, you need two golden politeness tools…\n"),
                ContentSeed("EXAMPLE", "～てもいいですか \n" +
                        "(\"May I ~? / Is it okay if I ~?\") \n"),
                ContentSeed("EXAMPLE", "～ていただけませんか \n" +
                        "(\"Could you please ~ for me?\")\n"),

                ContentSeed("HEADER", "～てもいいですか\n"),
                ContentSeed("TEXT", "Think of ～てもいいですか as knocking politely on a door before opening it! You are asking…\n"),
                ContentSeed("EXAMPLE", "\"Even if I do [Action], is it good/okay?\"\n"),
                ContentSeed("TEXT", "That’s why the formula is…\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + もいいですか\n"),
                ContentSeed("TEXT", "So at the museum, you should ask…\n"),
                ContentSeed("EXAMPLE", "すみません、ここ で 写真 を 撮ってもいいですか。\n" +
                        "(Excuse me, may I take a photo here?) \n"),
                ContentSeed("TEXT", "Other than that, how’re you going to apply in daily life? Other examples…\n"),
                ContentSeed("EXAMPLE", "このペンを使ってもいいですか。\n" +
                        "(Is it okay if I use this pen?)\n" +
                        "\n" +
                        "窓を開けてもいいですか。\n" +
                        "(May I open the window?)\n"),

                ContentSeed("HEADER", "～ていただけませんか \n"),
                ContentSeed("TEXT", "You’ve learned ～てください, that's great for signs or teachers giving instructions. HOWEVER, when asking a stranger, a museum staff member, your boss, or your teacher for a favor, \n"),
                ContentSeed("EXAMPLE", "～てください \n"),
                ContentSeed("TEXT", "can sound a tiny bit direct, almost like a gentle command. So, apply this formula…\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + いただけませんか "),
                ContentSeed("TEXT", "So, in the same scenario, in the museum you want to ask someone to take a picture for you, you may ask the museum staff…\n"),
                ContentSeed("EXAMPLE", "すみません、写真を撮っていただけませんか。\n" +
                        "(Excuse me, could you please take a photo for me?)\n"),

                ContentSeed("HEADER", "Quick Cheat Sheet "),
                ContentSeed("TEXT", "I want permission to do the action, use…\n"),
                ContentSeed("EXAMPLE", "～てもいいですか\n"),
                ContentSeed("TEXT", " YOU (the other person) do/requesting the action…\n"),
                ContentSeed("EXAMPLE", "～ていただけませんか\n")
            )
        ),
        TopicSeed(
            topicId = 116, themeId = 3, levId = 2, title = "Giving Advice", orderIndex = 16, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine this, your Japanese cousin is playing the online game burning the midnight oil, and the fact is she has exam the next day, you want to tell her to better sleep early, so you tell her…\n"),
                ContentSeed("EXAMPLE", "寝てください\n" +
                        "(Go to sleep)\n"),
                ContentSeed("TEXT", "And she slammed the door and hated you forever. What was wrong?\n"),
                ContentSeed("TEXT", "Because your sentence sounds like a bossy parent barking an order! Nobody likes being bossed around, especially a cousin who's in the middle of an online game.\n"),

                ContentSeed("HEADER", "The Magic Formula \n"),
                ContentSeed("TEXT", "Here is the secret that surprises almost everyone, when advising someone TO DO something (Positive) use the Past Tense (た-form), but when advising someone NOT TO DO something (Negative) use the Present Negative (ない-form)...\n"),

                ContentSeed("HEADER", "\"You'd better DO ~\" (Positive Advice)\n"),
                ContentSeed("EXAMPLE", "Verb (た-form) + ほうがいいです\n"),
                ContentSeed("TEXT", "So, you may tell your cousin…\n"),
                ContentSeed("EXAMPLE", "明日試験があるから、早く寝たほうがいいよ。\n" +
                        "(Since you have an exam tomorrow, you'd better go to sleep early!)\n"),
                ContentSeed("TEXT", "From the sentence, you’re telling reason (~から) and tell her to better go to sleep early. But if she said she will sleep later, she’ll finish the homework before sleeping, you can apply the structure again…\n"),
                ContentSeed("EXAMPLE", "もう遅いので、早く宿題をしたほうがいいよ\n" +
                        "(Since it’s already late, you better complete the homework early.)\n"),

                ContentSeed("HEADER", "\"You'd better NOT DO ~\" (Negative Advice)\n"),
                ContentSeed("EXAMPLE", "Verb (ない-form) + ほうがいいです\n"),
                ContentSeed("TEXT", "From here, instead of telling your cousin better to do something, you can also change the way of speaking to…\n"),
                ContentSeed("EXAMPLE", "夜遅く まで ゲーム を しない ほうがいいよ。\n" +
                        "(It's better not to play games until late at night)\n"),
                ContentSeed("TEXT", "From the sentence, the context changed from giving advice on something “to do” to “not to do”.\n"),

                ContentSeed("HEADER", "Bonus Tone Control:"),
                ContentSeed("TEXT", "Notice how your cousin's mood changes depending on how you end the sentence…\n"),
                ContentSeed("EXAMPLE", "早く寝たほうがいいよ。\n" +
                        "(You'd better sleep early, y'know!)\n"),
                ContentSeed("TEXT", "Yes, you may speak in this way to your younger cousin, since you’re the elder cousin who cares about her. But what if she’s your elder cousin? Speaking in that way might seem rude, but instead, try to speak formally…\n"),
                ContentSeed("EXAMPLE", "早く寝たほうがいいです。\n" +
                        "(It is better to sleep early.\n"),

                ContentSeed("HEADER", "One More Thing\n"),
                ContentSeed("TEXT", "Be careful using ～ほうがいいです directly to a boss or teacher. Because it still carries a \"You should / I advise you to\" feeling, you should use this…\n"),
                ContentSeed("EXAMPLE", "Verb (たら-form) + いかがですか/どうですか\n"),
                ContentSeed("TEXT", "The vibe is literally like \"How about doing ~?\" or \"Why don't you ~?\" the difference between いかがですか and どうですか is when you use いかが instead of どう will promote the tone for extra respect…\n"),
                ContentSeed("EXAMPLE", "先生、少し休んだらいかがですか。\n" +
                        "(Teacher, how about taking a little rest?)\n"),
                ContentSeed("EXAMPLE", "部長、病院へ行ったらいかがですか。\n" +
                        "(Manager, why don't you go to the hospital?)\n")
            )
        ),
        TopicSeed(
            topicId = 117, themeId = 3, levId = 2, title = "Obligation", orderIndex = 17, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "This is another topic you need to pay more attention to, I know it’s a bit tongue twisting, but you’ll find it useful once you master the trick…\n"),
                ContentSeed("TEXT", "Imagine your friend asked you to go to karaoke after school, but the thing is you need to attend the part time shift, so you tell your friend…\n"),
                ContentSeed("EXAMPLE", "行けない、ごめんね\n" +
                        "(I can’t go, sorry)\n"),
                ContentSeed("TEXT", "Yes, the sentence is correct, but your friend feels like you’re rejecting him for something else not that important. So, what to do?\n"),
                ContentSeed("TEXT", "To save your friendship and prove you really don't have a choice, you show that an outside rule, schedule, or duty is forcing your hand.\n"),
                ContentSeed("TEXT", "In Japanese, we express \"must / have to\" using ～なければなりません which sound more formal and polite or its shorter, ～ないと when chatting with your friend!\n"),

                ContentSeed("HEADER", "Magic Formula\n"),
                ContentSeed("TEXT", "Don't let the tongue-twister scare you! Look at what ～なければなりません literally means in Japanese…\n"),
                ContentSeed("EXAMPLE", "If I do NOT do [Action] (~なければ~), \n" +
                        "it will NOT work / become okay (~なりません).\n"),
                ContentSeed("TEXT", "So how’re you going to say to your friend? You can tell…\n"),
                ContentSeed("EXAMPLE", "行かなければなりません、ごめん\n" +
                        "(I must go, sorry)\n"),
                ContentSeed("TEXT", "or"),
                ContentSeed("EXAMPLE", "行かないと、ごめん\n" +
                        "(I must go, sorry)\n"),
                ContentSeed("TEXT", "Be careful, do not use potential form (可能形) here. 可能形 (Potential Form) shows whether you have the skill or ability…\n"),
                ContentSeed("EXAMPLE", "\"can go\" / \"can speak\" ➔ 行ける / 話せる\n"),
                ContentSeed("TEXT", "But ～なければなりません (Obligation) shows the rule, duty, or schedule you are forced to do…\n"),
                ContentSeed("EXAMPLE", "\"must go\" / \"must study\" ➔ 行かなければなりません\n"),

                ContentSeed("HEADER", "Friendly Trick\n"),
                ContentSeed("TEXT", "I know ～なければなりません sounds difficult, but you must apply in formal speaking. As for the ～ないと, which was used when talking with friends, you may also use…\n"),
                ContentSeed("EXAMPLE", "～きゃ\n"),
                ContentSeed("TEXT", "Yes, it is a simple 拗音 to express something that you must or have to, for example…\n"),
                ContentSeed("EXAMPLE", "行かなきゃ\n" +
                        "(I must go)\n")
            )
        ),
        TopicSeed(
            topicId = 118, themeId = 3, levId = 2, title = "Ease & Difficulty", orderIndex = 18, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you just bought a brand-new pen, it glides across the paper like butter, if you just say…\n"),
                ContentSeed("EXAMPLE", "このペンはいいです。\n" +
                        "(This pen is good.)\n"),
                ContentSeed("TEXT", "That's a little vague! Why is the pen good? Because it's easy to write with! Why are chopsticks annoying? Because they're hard to eat with, all you need is to use the やすい to express the easy things and にくい to express difficult things…\n"),

                ContentSeed("HEADER", "やすい / にくい\n"),
                ContentSeed("EXAMPLE", "Verb (ます-stem) + やすい / にくい\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "書きます (write) \n" +
                        "⬇\uFE0F\n" +
                        " 書きやすい (easy to write with)\n" +
                        "書きにくい (hard to write with)\n"),
                ContentSeed("EXAMPLE", "食べます (eat) \n" +
                        "⬇\uFE0F\n" +
                        "食べやすい (easy to eat) \n" +
                        "食べにくい (hard to eat)\n"),
                ContentSeed("EXAMPLE", "使います (use) \n" +
                        "⬇\uFE0F\n" +
                        "使いやすい (easy to use)\n" +
                        "使いにくい (hard to use)\n"),

                ContentSeed("HEADER", "Golden Rule\n"),
                ContentSeed("TEXT", "Both will become い-Adjectives, once you attach やすい or にくい, the whole word acts just like a normal い-adjective (おいしい, 高い), so when it’s negative form…\n"),
                ContentSeed("EXAMPLE", "この靴は歩きやすくないです。\n" +
                        "(These shoes aren't easy to walk in.)\n"),
                ContentSeed("TEXT", "Or the past tense…\n"),
                ContentSeed("EXAMPLE", "先生の授業はとてもわかりやすかったです。\n" +
                        "(The teacher's class was very easy to understand!)\n"),
                ContentSeed("TEXT", "Or before a noun, you shall keep the い...\n"),
                ContentSeed("EXAMPLE", "これはとても使いやすいパソコンです。\n" +
                        "(This is a very easy-to-use laptop.)\n"),
                ContentSeed("TEXT", "Describing a Tool, Food, or Environment like \"Easy/Hard to [verb] with…\"...\n"),
                ContentSeed("EXAMPLE", "このペンは軽くて書きやすいです。\n" +
                        "(This pen is light and easy to write with.)\n" +
                        "\n" +
                        "ハイヒールは歩きにくいです。\n" +
                        "(High heels are hard to walk in.)\n")
            )
        ),
        TopicSeed(
            topicId = 119, themeId = 3, levId = 2, title = "Excessive Actions", orderIndex = 19, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you go to an all-you-can-eat sushi buffet and demolish 25 plates, now you can barely walk out the door…\n"),
                ContentSeed("EXAMPLE", "たくさん食べました。\n" +
                        "(I ate a lot.)\n"),
                ContentSeed("TEXT", "Yes, that’s true, but that only states the fact, it doesn't capture the \"Way too much! Over the limit!\" regret or shock, to express excessive actions or states (\"too [adjective] / [verb] too much\"), use ～すぎる...\n"),

                ContentSeed("HEADER", "Magic Formula\n"),
                ContentSeed("TEXT", "Think of ～すぎる as pushing a meter past 100%! Just like Appearance 〜そうです, you chop off the ending of the word so すぎる snaps straight onto the raw stem…\n"),

                ContentSeed("HEADER", "Verbs\n"),
                ContentSeed("TEXT", "As for the verb, use the ます-stem + すぎる which literally means something like \"Do [verb] too much\", for example…\n"),
                ContentSeed("EXAMPLE", "食べます + すぎる ➔ 食べすぎる \n" +
                        "(eat too much / overeat)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "昨日、ケーキを食べすぎました。\n" +
                        "(Yesterday, I ate too much cake.)\n"),

                ContentSeed("HEADER", "い-Adjectives\n"),
                ContentSeed("TEXT", "As for the い-Adjectives, drop the い  + すぎる which give the context of \"Too [adjective]\", for example…\n"),
                ContentSeed("EXAMPLE", "高い + すぎる ➔ 高すぎる\n" +
                        " (too expensive / too tall)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "このカバンは高すぎます。\n" +
                        "(This bag is too expensive!)\n"),
                ContentSeed("TEXT", "But there’s one thing you need to remember, when it comes to いい and ない…\n"),
                ContentSeed("EXAMPLE", "いい (good) \n" +
                        "⬇\uFE0F\n" +
                        "よすぎる (too good!) \n" +
                        "\n" +
                        "天気がよすぎます \n" +
                        "(The weather is almost too good!)\n"
                ),
                ContentSeed("EXAMPLE", "(not exist / none)\n" +
                        "⬇\uFE0F\n" +
                        "なさすぎる \n" +
                        "(way too little / none at all!)\n" +
                        "\n" +
                        "お金がなさすぎます\n" +
                        "(I have way too little money!)\n"
                ),

                ContentSeed("HEADER", "な-Adjectives\n"),
                ContentSeed("TEXT", "But when it comes to な-Adjectives, drop な / だ  + すぎる which gives the same context like \"Too [adjective]\"...\n"),
                ContentSeed("EXAMPLE", "静かな + すぎる ➔ 静かすぎる \n" +
                        "(too quiet)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "この町は夜になると静かすぎます。\n" +
                        "(This town is too quiet at night.)\n"),

                ContentSeed("HEADER", "Golden Rule"),
                ContentSeed("TEXT", "Once you snap すぎる onto a verb or adjective, the whole thing conjugates just like a standard Group 2…\n"),
                ContentSeed("EXAMPLE", "Polite Present: \n" +
                        "高すぎます \n" +
                        "(is too expensive)\n"),
                ContentSeed("EXAMPLE", "Polite Past: \n" +
                        "食べすぎました\n" +
                        "(ate too much)\n"),
                ContentSeed("EXAMPLE", "Polite Negative: \n" +
                        "甘すぎません \n" +
                        "(isn't too sweet)\n"),
                ContentSeed("EXAMPLE", "Casual Past: \n" +
                        "寝すぎた！\n" +
                        "(I overslept / slept too much!)\n"),

                ContentSeed("HEADER", "Real-Life Nuance Check\n"),
                ContentSeed("TEXT", "Usually, ～すぎる has a negative / \"went too far\" vibe, HOWEVER, in modern casual Japanese, young people use ～すぎる on positive adjectives to mean \"insanely / ridiculously\"...\n"),
                ContentSeed("EXAMPLE", "この猫、かわいすぎる！\n" +
                        "(This cat is way too cute / SO cute!!)\n"),
                ContentSeed("EXAMPLE", "今日のライブ、楽しすぎた！\n" +
                        "(Today's concert was insanely fun!)\n"),
                ContentSeed("TEXT", "So, stick to the standard \"excessive\" meaning on the JLPT N4 exam, and enjoy the hype slang in real life!\n")
            )
        ),
        TopicSeed(
            topicId = 120, themeId = 3, levId = 2, title = "Starting, Finishing & Continuing", orderIndex = 20, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you sit down with a massive 500-page manga, crack it open at 2:00 PM, stay glued to your chair all afternoon, and finally close the back cover at 6:00 PM…\n"),
                ContentSeed("TEXT", "Instead of using three separate clunky sentences, Japanese lets you snap Start, Continue, and Finish buttons directly onto the action verb itself…\n"),
                ContentSeed("TEXT", "To describe the beginning, continuation, or completion of an action, you have 3-Button Action Remote…\n"),
                ContentSeed("EXAMPLE", "～始める (Start) \n" +
                        "～続ける (Continue)\n" +
                        "～終わる (Finish)\n"),

                ContentSeed("HEADER", "Magic Formula\n"),
                ContentSeed("EXAMPLE", "Verb (ます-stem) \n" +
                        "+ \n" +
                        "始める / 続ける / 終わる\n"),
                ContentSeed("TEXT", "Just like ～やすい and ～すぎる, chop off ます from the polite verb and snap on the button you need, use ～始める when an action begins, especially something you control, or a natural shift starting up…\n"),
                ContentSeed("EXAMPLE", "食べます + 始める ➔ 食べ始める \n" +
                        "(start eating)\n"),
                ContentSeed("EXAMPLE", "走ります + 続ける ➔ 走り続ける \n" +
                        "(keep running)\n"),
                ContentSeed("EXAMPLE", "書きます + 終わる ➔ 書き終わる \n" +
                        "(finish writing)\n"),

                ContentSeed("HEADER", "Verb Group Check\n"),
                ContentSeed("TEXT", "Once snapped together, each button conjugates according to its own verb group, you need to watch out…\n"),
                ContentSeed("EXAMPLE", "～始める: \n" +
                        "始めます (to start)\n" +
                        "始めました (started)\n" +
                        "始めない (don’t start)\n"),
                ContentSeed("EXAMPLE", "～続ける: \n" +
                        "続けます (to continue)\n" +
                        "続けました (continued)\n" +
                        "続けない (don’t continuing)\n"),
                ContentSeed("EXAMPLE", "～終わる: \n" +
                        "終わります (to finish)\n" +
                        "終わりました (finished)\n" +
                        "終わらない (don’t finish)\n")
            )
        ),
        TopicSeed(
            topicId = 121, themeId = 3, levId = 2, title = "Action Progression", orderIndex = 21, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re standing at a train station watching a bullet train zoom away from you into the horizon and then watching the next train glide toward you right into the platform.\n"),
                ContentSeed("TEXT", "In Japanese いく (\"go\") and くる (\"come\") don't just move through space they also move through TIME, when you snap them onto a て-form verb, you are standing at NOW like a camera, just remember…\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + いく / くる\n"),

                ContentSeed("HEADER", "～てくる\n"),
                ContentSeed("EXAMPLE", "Coming from the past UP TO NOW\n" +
                        " (Past ➔ NOW ⬅\uFE0F)\n"),
                ContentSeed("TEXT", "Stand at NOW and look backward at the past. A change or action started earlier, gradually progressed, and reached the present moment, like the action gradually changing and reaching until now, but to speak politely use ~てきます…\n"),
                ContentSeed("EXAMPLE", "日本語 が 少し ずつわかってきました。\n" +
                        "(I have gradually come to understand Japanese!)\n"),
                ContentSeed("EXAMPLE", "お腹が空いてきました。\n" +
                        "(I'm starting to get hungry!)\n"),
                ContentSeed("TEXT", "Action or the action continuing up until NOW…\n"),
                ContentSeed("EXAMPLE", "ずっと 日本 で 日本語 を 勉強してきました。\n" +
                        "(I have been studying Japanese in Japan.)\n"),
                ContentSeed("TEXT", "～てくる also means \"go do something and come back\"...\n"),
                ContentSeed("EXAMPLE", "ちょっとコーヒーを買ってきます \n" +
                        "(I'll go buy coffee [and come right back])\n"),

                ContentSeed("HEADER", "～ていく \n"),
                ContentSeed("EXAMPLE", "Going from NOW INTO THE FUTURE \n" +
                        "(NOW ➔ Future ➡\uFE0F)\n"),
                ContentSeed("TEXT", "Stand at NOW and look forward to the future. A change or action starts right now or continues from now and moves forward into the future, like things gradual change moving into the future like…\n"),
                ContentSeed("EXAMPLE", "これからもっと寒くなっていくでしょう。\n" +
                        "(From now on, it will probably keep getting colder!)\n"),
                ContentSeed("TEXT", "Or the Action Continuing Into the Future…\n"),
                ContentSeed("EXAMPLE", "これからもずっと日本語を勉強していきます。\n" +
                        "(From now on, I will keep studying Japanese)\n"),
                ContentSeed("TEXT", "～ていく also means \"do something and go away / take along\"...\n"),
                ContentSeed("EXAMPLE", "傘を持っていきます\n" +
                        "(I'll take an umbrella [with me when I go]\n"),

                ContentSeed("HEADER", "Bonus Cheat Sheet\n"),
                ContentSeed("TEXT", "You just need to remember the time direction, if it’s from past to now, use ~てくる…\n"),
                ContentSeed("EXAMPLE", "雨が降ってきました。\n" +
                        "(It has started raining)\n"),
                ContentSeed("TEXT", "But when it’s from now to the future ~ている…\n"),
                ContentSeed("EXAMPLE", "これからも頑張っていきます。\n" +
                        "(I will keep working hard from now on!)\n")
            )
        ),
        TopicSeed(
            topicId = 122, themeId = 3, levId = 2, title = "Become", orderIndex = 22, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine when you first started learning Japanese, hiragana looked like alien squiggles and you couldn't read a single menu. \n"),
                ContentSeed("TEXT", "Now, after months of practice, you walk into a ramen shop in Tokyo and suddenly you can read the menu effortlessly! But if you just say:\n"),
                ContentSeed("EXAMPLE", "日本語のメニューが読めます。\n" +
                        "(I can read the Japanese menu.)\n"),
                ContentSeed("TEXT", "That only states a static fact right now, but it misses the cool backstory that you couldn't do before and over time you leveled up into being able to do it. \n"),
                ContentSeed("TEXT", "Think of ～ようになります as a Level-Up Progress Bar…\n"),
                ContentSeed("EXAMPLE", "0% ➔ 100%\n"),
                ContentSeed("TEXT", "Because なる describes a natural change over time, you pair it with non-controllable / state-change verbs…\n"),
                ContentSeed("EXAMPLE", "Potential Form (可能形) + ようになります\n"),
                ContentSeed("TEXT", "For example, you become “able to read”...\n"),
                ContentSeed("EXAMPLE", "Before (読めなかった) ➔ Now (読めるようになった)\n"),
                ContentSeed("EXAMPLE", "毎日練習して、漢字が読めるようになりました。\n" +
                        "(By practicing every day, I've become able to read kanji!)\n"),
                ContentSeed("TEXT", "But if you want to express the opposite, you need to be careful to see if it’s…\n"),

                ContentSeed("HEADER", "Lost abilities or states\n"),
                ContentSeed("TEXT", "When you want to express that you lost the ability that you used to have, use the potential negative…\n"),
                ContentSeed("EXAMPLE", "Potential Negative (〜えない / 〜られない) \n" +
                        "+ \n" +
                        "なくなる (drop い, add く)\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "漢字が読めなくなりました。\n" +
                        "(I became unable to read kanji.)\n"),

                ContentSeed("HEADER", "Changed habits or actions"),
                ContentSeed("TEXT", "Or you’re describing you’re changing the habit or the action that you used to…\n"),
                ContentSeed("EXAMPLE", "Plain Negative (ない-form) + ようになります\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "甘いものを食べないようになりました。\n" +
                        "(I stopped eating sweets.)\n"),

                ContentSeed("HEADER", "Quick rule of thumb\n"),
                ContentSeed("TEXT", "If the verb translates to \"can't [verb]\", like 読めない = can't read use…\n"),
                ContentSeed("EXAMPLE", "〜なくなる.\n"),
                ContentSeed("TEXT", "But if the verb translates to \"don't [verb]”, like 読まない = don't read, use…\n"),
                ContentSeed("EXAMPLE", "〜ないようになる\n"),

                ContentSeed("HEADER", "～なります vs ～ようになります\n"),
                ContentSeed("TEXT", "Why can't you just attach なります directly to a verb? Because in N5, you learned なります ONLY attaches to Adjectives and Nouns!\n"),
                ContentSeed("TEXT", "い-Adjective:\n" +
                        "You need to drop い, replace to く, connect to なります...\n"),
                ContentSeed("EXAMPLE", "寒くなります \n" +
                        "(become cold)\n"),
                ContentSeed("TEXT", "な-Adjective / Noun:\n" +
                        "You need to add + に + なります...\n"),
                ContentSeed("EXAMPLE", "上手になります\n" +
                        "(become skillful)\n"),
                ContentSeed("TEXT", "Verbs:\n" +
                        "You can’t attach verbs directly, you needs ように as a bridge to connect a verb to なります...\n"),
                ContentSeed("EXAMPLE", "❌ 日本語が話せるなります。\n" +
                        "\n" +
                        "✅ 日本語が話せるようになります。\n" +
                        "(Become able to speak Japanese!)\n"),
                ContentSeed("TEXT", "What if YOU intentionally try to make that change happen, like \"I try to eat vegetables every day\"? Just swap…\n"),
                ContentSeed("EXAMPLE", "なります [natural change] for します [intentional effort] \n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "毎日野菜を食べるようにしています\n" +
                        "(I make an effort to eat vegetables every day)\n")
            )
        ),
        TopicSeed(
            topicId = 123, themeId = 3, levId = 2, title = "Comparison", orderIndex = 23, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "So in a classroom your friend gathered at your desk discussing cats and dogs, some love dogs while some like cats, then they asked you…\n"),
                ContentSeed("EXAMPLE", "猫と犬、どちらが好き？\n" +
                        "(Cats and Dogs, which do you prefer?)\n"),
                ContentSeed("TEXT", "The fact is, you prefer foxes over either of the choices, so you say…\n"),
                ContentSeed("EXAMPLE", "狐が好き。\n" +
                        "(I like foxes)\n"),
                ContentSeed("TEXT", "Yes, the sentence is natural and correct, but the problem is — you’re out of the topic. If you just blurt out…\n"),
                ContentSeed("EXAMPLE", "\"I like foxes!\"\n"),
                ContentSeed("TEXT", "your classmates will look at you like you didn't hear the question! Instead, you want to connect your answer directly to their debate by saying..,\n"),
                ContentSeed("EXAMPLE", " \"I like foxes MORE THAN cats or dogs!\"\n"),

                ContentSeed("HEADER", "The Magic Formula\n"),
                ContentSeed("TEXT", "The first formula is to compare from both items, but always put the thing you prefer in the beginning of the sentence…\n"),
                ContentSeed("EXAMPLE", "[Winner A] は\n" +
                        " +\n" +
                        " [Benchmark B] より \n" +
                        "+\n" +
                        "[Adjective] です\n"),
                ContentSeed("TEXT", "So in the conversation, you might hear the dog lovers say…\n"),
                ContentSeed("EXAMPLE", "犬は猫よりかわいいです。\n" +
                        "(Dogs are cuter than cats.)\n"),
                ContentSeed("TEXT", "Ah, now you know who the dog lovers are. But you still need to express that foxes are cuter than either of them, you can actually break the formula by saying…\n"),
                ContentSeed("EXAMPLE", "私は犬や猫 より キツネが好きです。\n" +
                        "(I like foxes more than dogs or cats!)\n"),
                ContentSeed("TEXT", "Because より literally means “from” or you can understand it as “than”, so in most conversation you might heard people say…\n"),
                ContentSeed("EXAMPLE", "それより、......\n"),
                ContentSeed("TEXT", "Which literally means \"More importantly...\" or “Other than that…”, it give the vibe like “Anyways…” like…\n"),
                ContentSeed("EXAMPLE", "それより、どうして狐の方がもっと好き？\n" +
                        "(Anyway, why do you like foxes more? )\n"),
                ContentSeed("TEXT", "And now you unlocked another formula…\n"),
                ContentSeed("EXAMPLE", "[Winner A] \n" +
                        "+ \n" +
                        "の方 \n" +
                        "+ \n" +
                        "が \n" +
                        "+  \n" +
                        "[Adjective] です\n"),
                ContentSeed("TEXT", "Using this formula, you’re actually giving the focus only on the winner choice, for example the dog lovers might says…\n"),
                ContentSeed("EXAMPLE", "犬のほうが好きです。\n" +
                        "(I like dogs more)\n"),
                ContentSeed("TEXT", "He’s focusing on the dog as the winning choice, you may also combine it with より…\n"),
                ContentSeed("EXAMPLE", "[Loser B] より \n" +
                        "+\n" +
                        " [Winner A]の方が\n" +
                        " + \n" +
                        "[Adjective] です\n"),
                ContentSeed("TEXT", "By using this, you clarify your preferences, by giving the context that “compared to [Loser B], the [Winner A] is more [Adjective]”, for example…\n"),
                ContentSeed("EXAMPLE", "犬や猫より狐の方が可愛いです\n" +
                        "(The foxes is more cuter than dogs and cats)\n"),
                ContentSeed("TEXT", "Literally, の方 means \"the side of\" or \"the direction of”, but what if you want to tell that you always love on something? \n"),
                ContentSeed("EXAMPLE", "[Winner A] は + [Benchmark B] より + ずっと + [Adjective] です\n"),
                ContentSeed("TEXT", "For example, you can express your forever love to foxes by telling…\n"),
                ContentSeed("EXAMPLE", "狐 は 犬 や 猫 より ずっと 好きです\n" +
                        "(I like foxes much more than dogs or cats)\n"),

                ContentSeed("HEADER", "\"Not as ~ as ~\" (～ほど～ない)\n"),
                ContentSeed("TEXT", "What if you want to flip the sentence and say \"Dogs are NOT as cute as foxes\"? \n"),
                ContentSeed("EXAMPLE", "Swap より → ほど (hodo) + Negative Adjective\n"),
                ContentSeed("TEXT", "It will be something like…\n"),
                ContentSeed("EXAMPLE", "[Loser] は +  [Winner] + ほど + [Negative Adjective]\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "犬 は 狐 ほど 可愛くない です。\n" +
                        "(Dogs are not as cute as foxes.)\n" +
                        "\n" +
                        "犬 ほど 走らない\n" +
                        "(Doesn't run as much as a dog)\n"),
                ContentSeed("TEXT", "ほど means \"extent\" or \"degree\", so your sentence literally says “Dogs are not cute to the extent of foxes.” Let’s catch you up with these concepts…\n"),
                ContentSeed("TEXT", "い-Adjective \n"),
                ContentSeed("EXAMPLE", "昨日ほど高くない \n" +
                        "(not as expensive as yesterday)\n"),
                ContentSeed("TEXT", "な-Adjective\n"),
                ContentSeed("EXAMPLE", "狐ほど好きじゃない\n" +
                        " (don't like as much as foxes\n"),
                ContentSeed("TEXT", "Verb – Compare the ability \n"),
                ContentSeed("EXAMPLE", "犬 ほど走らない\n" +
                        "(Doesn't run as much as a dog)\n")
            )
        ),
        TopicSeed(
            topicId = 124, themeId = 3, levId = 2, title = "Requirement Condition", orderIndex = 24, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "One day you found your friend being upset as his result is not as good as yours, so you’re about to comfort him and say…\n"),
                ContentSeed("EXAMPLE", "練習すれば、上手になるよ \n" +
                        "(If you practiced, you’ll get better at it)\n"),
                ContentSeed("TEXT", "And congratulations, you made him more upset. Ouch! Why did it make your upset friend feel even worse?!  Because ～ば (-ba) is a strict logic / requirement gate! \n"),
                ContentSeed("TEXT", "Saying \"If you practice, you'll improve\" implies \"The ONLY reason you failed is because you didn't practice enough!\" which sounds like a cold lecture instead of a comforting hug, ～ば is the condition where…\n"),
                ContentSeed("EXAMPLE", "\"If [Requirement X] is met, then [Result Y] naturally happens\"\n"),

                ContentSeed("HEADER", "The Magic LEGO Formula\n"),
                ContentSeed("TEXT", "Think of ～ば as changing the ending vowel of any word into an \"e\" sound + ば...\n"),

                ContentSeed("HEADER", "Group 1 (ウ-verbs)\n"),
                ContentSeed("TEXT", "When it comes to ウ-verbs, just change the final u sound to エ + ば...\n"),
                ContentSeed("EXAMPLE", "行く (go) ➔ 行けば (if you go)\n" +
                        "飲む (drink) ➔ 飲めば (if you drink)\n" +
                        "話す (speak) ➔ 話せば (if you speak)\n"),

                ContentSeed("HEADER", "Group 2 (ル-verbs)\n"),
                ContentSeed("TEXT", "When it comes to ル-verbs, just drop る and add れば...\n"),
                ContentSeed("EXAMPLE", "食べる (eat) ➔ 食べれば (if you eat)\n" +
                        "見る (look) ➔ 見れば (if you look)\n"),

                ContentSeed("HEADER", "Group 3 (Irregulars):"),
                ContentSeed("TEXT", "Of course, there will always be two outliers as usual…\n"),
                ContentSeed("EXAMPLE", "する (do) ➔ すれば (if you do)\n" +
                        "来る (come) ➔ 来れば (if you come)\n"),

                ContentSeed("HEADER", "い-Adjectives\n"),
                ContentSeed("TEXT", "When it comes to い-Adjectives, just drop 「い」 + ければ...\n"),
                ContentSeed("EXAMPLE", "安い (cheap) ➔ 安ければ (if it's cheap)\n" +
                        "難しい (difficult) ➔ 難しければ (if it's difficult)\n"),
                ContentSeed("TEXT", "But watch out for いい (good)...\n"),
                ContentSeed("EXAMPLE", "いい ➔ よければ \n" +
                        "(if it's good / if you'd like)\n"),

                ContentSeed("HEADER", "Nouns & な-Adjectives"),
                ContentSeed("TEXT", "When it comes to Nouns & な-Adjectives just add 「なら」 or であれば...\n"),
                ContentSeed("EXAMPLE", "暇 (free time) ➔ 暇なら (if you have free time)\n" +
                        "雨 (rain) ➔ 雨であれば (if it's rain)\n"),

                ContentSeed("HEADER", "Negative \"If NOT ~\""),
                ContentSeed("TEXT", "When it comes to telling “if not” condition, drop 「い」 from ない + ければ..."),
                ContentSeed("EXAMPLE", "行かない (not go) ➔ 行かなければ (if you don't go)\n"),
                ContentSeed("TEXT", "Remember you learned ~なければなりません? That's the exact first half of 行かなければなりません that we just learned.\n"),

                ContentSeed("HEADER", "When Should You Use 「～ば」"),
                ContentSeed("TEXT", "It only applies on general rules and logic like \"If you do X, Y naturally happens\"..."),
                ContentSeed("EXAMPLE", "毎日練習すれば、上手になります。\n" +
                        "(If you practice every day, you will become good at it.)\n"),
                ContentSeed("TEXT", "When you applies it, it’s checking a condition like \"If it's something, I'll do something\"...\n"),
                ContentSeed("EXAMPLE", "安ければ、買います。\n" +
                        "(If it's cheap, I will buy it.)\n" +
                        "\n" +
                        "天気がよければ、散歩しましょう。\n" +
                        "(If the weather is good, let's take a walk!)\n"),
                ContentSeed("TEXT", "Sometimes, you can also apply it by asking for advice, like \"What should I do?\"...\n"),
                ContentSeed("EXAMPLE", "どこへ行けばいいですか。\n" +
                        "(Where should I go?)\n" +
                        "\n" +
                        "どうやって書けばいいですか。\n" +
                        "(How should I write it?)\n")
            )
        ),
        TopicSeed(
            topicId = 125, themeId = 3, levId = 2, title = "Sequential & Contextual Conditions", orderIndex = 25, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re waiting at the train station, texting your friend…\n"),
                ContentSeed("EXAMPLE", "\"Once I arrive at Shibuya, I'll call you!\" \n"),
                ContentSeed("TEXT", "How’re you going to express yourself? Remember how ～ば (-ba) was a strict logic gate that banned commands and time-order actions? Now meet its two super-flexible best friends…\n"),

                ContentSeed("HEADER", "「～たら」 \n"),
                ContentSeed("TEXT", "Think of ～たら as a domino chain! It’s like the first Action A happens, and AFTER Action B happens. Because it works for specific, one-time future events AND lets you make requests right after it, ～たら is the fist most common \"if / when\" in real-life Japanese…\n"),
                ContentSeed("EXAMPLE", "Past Tense た-form + ら\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "雨が降る (rain falls) ➔ 雨が降った + ら (If it’s raining)\n" +
                        "着く(arrive) ➔ 着いた + ら (If arrived)\n" +
                        "食べない (not eat) ➔ 食べなかった + ら (If I didn’t eat)\n"),
                ContentSeed("TEXT", "But when it comes to adjectives, change the adjective to past tense as well…\n"),
                ContentSeed("EXAMPLE", "安い (cheap) ➔ 安かった + ら (If it’s already cheap)\n"),
                ContentSeed("TEXT", "As for the Nouns & な-Adjectives, change everything to things that have already happened…\n"),
                ContentSeed("EXAMPLE", "休み (holiday) ➔ 休みだった + ら (If it’s already holiday)\n"),
                ContentSeed("TEXT", "So, based on your situation earlier, you can say…\n"),
                ContentSeed("EXAMPLE", "渋谷に着いたら、電話するよ\n" +
                        "(Once I arrive at Shibuya, I'll call you)\n"),

                ContentSeed("HEADER", "「～なら」\n"),
                ContentSeed("TEXT", "Think of ～なら like catching a ball your friend just threw at you in conversation and tossing back advice! Your friend mentions a plan, topic, or desire, and you reply…\n"),
                ContentSeed("EXAMPLE", " \"Oh! If that's the case / If you're going to do that, then...\"\n"),
                ContentSeed("TEXT", "So the concept is simple, just attach なら directly to the dictionary form and DROP だ for Nouns and な-adjectives…\n"),
                ContentSeed("EXAMPLE", "来週なら、暇です。\n" +
                        "(If it's next week, I'm free!)\n"),
                ContentSeed("EXAMPLE", "京都へ行くなら、新幹線が便利ですよ。\n" +
                        "(If you're going to Kyoto, the Shinkansen is convenient!)\n"),
                ContentSeed("EXAMPLE", "静かなら、そのカフェで勉強したいです。\n" +
                        "(If it's quiet, I want to study at that café.)\n"),

                ContentSeed("HEADER", "ば vs たら vs なら\n"),
                ContentSeed("TEXT", "Now you’ve learned three ways to express conditions, but now you need to differentiate when and how do you apply them…\n"),

                ContentSeed("HEADER", "～ば is a Logic Gate\n"),
                ContentSeed("EXAMPLE", "Condition ➔ Natural Result\n"),
                ContentSeed("TEXT","It’s best used for telling general rules and facts…\n"),
                ContentSeed("EXAMPLE", "練習すれば、上手になるよ \n" +
                        "(If you practiced, you’ll get better at it)\n"),

                ContentSeed("HEADER", "～たらis a Domino Chain"),
                ContentSeed("EXAMPLE", "Step 1 finishes ➔ Step 2 happens\n"),
                ContentSeed("TEXT", "It’s best describing the one-time future plans and requests or invitations…\n"),
                ContentSeed("EXAMPLE", "駅に着いたら、連絡します\n" +
                        "(Once I arrive at station, I'll let you know)\n"),

                ContentSeed("HEADER", "～なら is a Topic Bounce-Back\n"),
                ContentSeed("EXAMPLE", "Listener's topic ➔ Your advice\n"),
                ContentSeed("TEXT", "It is only used when you’re giving recommendations based on what someone just said…\n"),
                ContentSeed("EXAMPLE", "コンビニへ行くなら、牛乳を買ってください\n" +
                        "(If you're going to the convenience store, please buy me the milk)\n")
            )
        ),
        TopicSeed(
            topicId = 126, themeId = 3, levId = 2, title = "Ongoing & Scheduled Plans", orderIndex = 26, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine during the New Year family reunion, you’re telling your relatives that you're planning on going overseas for study, how're you going to tell? To show your ongoing plan, there’s another way to express it using ～つもり...\n"),
                ContentSeed("EXAMPLE", "[Verb Dictionary Form / ない-Form] + つもりです\n"),
                ContentSeed("TEXT", "This, is the most simplest way of telling your plan or you can simply understand it as “your intention”, for example…\n"),
                ContentSeed("EXAMPLE", "明日、日本へ行くつもりです。\n" +
                        "(I plan to go to Japan tomorrow.)\n" +
                        "\n" +
                        "今日はお酒を飲まないつもりです。\n" +
                        "(I don't intend to drink alcohol today.)\n"),

                ContentSeed("HEADER", "〜と思っています\n"),
                ContentSeed("TEXT", "Remember you learned 〜と思っています that was used to express someone’s thought? At the same time, you can use it to express your ongoing plan. \n"),
                ContentSeed("TEXT", "When you want to show that you've been thinking about something for a long time. It's not just a sudden idea right now, it's a steady plan or belief you've held onto…\n"),
                ContentSeed("TEXT", "Sudden thought right now (～と思います):\n"),
                ContentSeed("EXAMPLE", " あ、雨が降ると思います。\n" +
                        "(Oh, I think it's going to rain.)\n"),
                ContentSeed("TEXT", "Long-term plan / steady belief (～と思っています): \n"),
                ContentSeed("EXAMPLE", "来年、日本へ留学しようと思っています。\n" +
                        "(I've been planning to study abroad in Japan next year.)\n"),

                ContentSeed("HEADER", "Volitional Form (意向形)\n"),
                ContentSeed("TEXT", "But how exactly are you going to apply it? Look closely at the verb right before と思っています in your example, it's not normal Dictionary Form (留学する)—it changed into 留学しよう! That special \"Let's / Will do\" shape is called the…\n"),
                ContentSeed("EXAMPLE", "Volitional Form (意向形)\n"),
                ContentSeed("TEXT", "And snapping it onto ～と思っています is how you turn a simple thought into a steady and ongoing personal plan. If you watched the J-Drama or anime, you might’ve heard something like…\n"),
                ContentSeed("EXAMPLE", "行こうよ！\n" +
                        "(Let’s go!)\n"),
                ContentSeed("TEXT", "Yes, that’s the one. Think of the Volitional Form as the casual version of ～ましょう. To build it, we shift the ending sound to the…\n"),
                ContentSeed("EXAMPLE", "\"o\" column + う!\n"),

                ContentSeed("HEADER", "Group 1 (ウ-verbs)\n"),
                ContentSeed("TEXT", "Change the final ウ sound to オ + う!\n"),
                ContentSeed("EXAMPLE", "行く (go) ➔ 行こう (let's go / will go)\n" +
                        "買う (buy) ➔ 買おう (let's buy / will buy)\n" +
                        "話す (speak) ➔ 話そう (let's speak / will speak)\n"),

                ContentSeed("HEADER", "Group 2 (ル-verbs): \n"),
                ContentSeed("TEXT", "Drop る and snap on よう!\n"),
                ContentSeed("EXAMPLE", "食べる (eat) ➔ 食べよう (let's eat / will eat)\n" +
                        "始める (start) ➔ 始めよう (let's start / will start)\n"),

                ContentSeed("HEADER", "Group 3 (Irregulars):"),
                ContentSeed("EXAMPLE", "する (do) ➔ しよう\n" +
                        "来る (come) ➔ 来よう (koyō)\n"),

                ContentSeed("HEADER", "～と思っていますfor Ongoing Plans\n"),
                ContentSeed("EXAMPLE", "Verb (Volitional Form 意向形) + と思っています \n"),
                ContentSeed("TEXT", "When you combine your will/intention (意向形) with と思っています that have been holding that thought, you tell the listener…\n"),
                ContentSeed("EXAMPLE", "\"I've already made up my mind and have been planning to do this for a while!\"\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "夏休みに日本へ行こうと思っています。\n" +
                        "(I'm planning to go to Japan during summer vacation.)\n" +
                        "\n" +
                        "来月から毎日運動を始めようと思っています。\n" +
                        "(I'm planning to start exercising every day starting next month.)\n"),

                ContentSeed("HEADER", "～つもり vs ～と思っています\n"),
                ContentSeed("TEXT", "If you study closely and deeply on both, you’ll see the clear difference when using it…\n"),
                ContentSeed("EXAMPLE", "来年、日本へ留学するつもりです。\n" +
                        "(I'm intending to study abroad in Japan next year.)\n"),
                ContentSeed("TEXT", "By using ~つもり firm and determination in stating a clear, resolved decision which can sound a little too forceful if you're just casually chatting about weekend plans!\n"),
                ContentSeed("EXAMPLE", "来年、日本へ留学しようと思っています。\n" +
                        "(I've been planning to study abroad in Japan next year.)\n"),
                ContentSeed("TEXT", "If you use ~と思っています, it sound soft and natural when sharing your ongoing plans with friends, coworkers, or teachers without sounding rigid or overly decisive.\n"),

                ContentSeed("HEADER", "~予定です\n"),
                ContentSeed("TEXT", "The previous plan expressions are considered to be “ongoing” plans, but what if you’re expressing something that is confirmed? \n"),
                ContentSeed("EXAMPLE", "来年アメリカへ行く予定です。\n" +
                        "(I've decided to go to America next year.)\n"),
                ContentSeed("TEXT", "So, Think of 予定 (よてい) as a Noun meaning \"schedule / plan\". Because 予定 is a noun, anything attaching directly before it must follow Noun-modifying rules!\n"),

                ContentSeed("HEADER", "Dictionary Form + 予定です\n"),
                ContentSeed("TEXT", "When you uses 予定です, there should be no Volitional Form here, just the Dictionary Form…\n"),
                ContentSeed("EXAMPLE", "友達は来月日本に来る予定です。\n" +
                        "(My friend is scheduled to come to Japan next month.)\n"),

                ContentSeed("HEADER", "Nouns + の + 予定です\n"),
                ContentSeed("TEXT", "Since 予定 is a noun, we need to normalize the noun with の...\n"),
                ContentSeed("EXAMPLE", "出張は来週の予定です。\n" +
                        "(The business trip is scheduled for next week.)\n"),

                ContentSeed("HEADER", "But Remember…"),
                ContentSeed("TEXT", "Because ～つもりです sounds like a heavy personal vow, Japanese speakers use ～予定です WAY more often in polite workplace and daily updates, like telling your boss…"),
                ContentSeed("EXAMPLE", "来週東京へ出張する予定です\n" +
                        "(I am scheduled to go on a business trip to Tokyo next week)\n")
            )
        ),
        TopicSeed(
            topicId = 127, themeId = 3, levId = 2, title = "Personal Decisions", orderIndex = 27, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you're standing in front of a Japanese restaurant menu, staring at ramen vs. curry for ten minutes or you've been debating whether to wake up at 6 AM every morning to jog. \n"),
                ContentSeed("TEXT", "When you finally slam your hand on the table and say…\n"),
                ContentSeed("EXAMPLE", "\"Okay, I've decided! I'm going to do X!\" \n"),
                ContentSeed("TEXT", "And you aren't just thinking about it (～と思っています) or reading off a fixed company timetable (〜予定です) you are actively making a personal choice, by using the formula…\n"),
                ContentSeed("EXAMPLE", "Verb (辞書形) + ことにする\n"),

                ContentSeed("HEADER", "～ことにする\n"),
                ContentSeed("TEXT", "Think of こと as turning a verb action into a \"thing” and にする as \"to choose / make it my choice\" just like ordering at a restaurant…\n"),
                ContentSeed("EXAMPLE", " ラーメンにします \n" +
                        "(I'll choose ramen)\n"),
                ContentSeed("TEXT", "Or you can report the decision you’ve made…\n"),
                ContentSeed("EXAMPLE", "来年、日本へ留学することにしました。\n" +
                        "(I decided to study abroad in Japan next year!)\n"),
                ContentSeed("TEXT", "But if you’re telling the opposite, like telling things you decided NOT TO, just use the ない-form on the verb…\n"),
                ContentSeed("EXAMPLE", "Verb (ない-form) + ことにする\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "健康のために、あまり甘いものを食べないことにしました。\n" +
                        "(For my health, I decided not to eat too many sweets.)\n"),

                ContentSeed("HEADER", "One More Thing…\n"),
                ContentSeed("TEXT", "In real-life Japan, ～ことにする saves you from sounding arrogant or taking credit for rules you didn't make! Look at the difference between…\n"),
                ContentSeed("EXAMPLE", "する \n" +
                        "(I do/choose)\n" +
                        "\n" +
                        "なる\n" +
                        " (it becomes/was decided)\n"),

                ContentSeed("HEADER", "～ことになる\n"),
                ContentSeed("TEXT", " ～ことにする tells that YOU made the choice, it’s an active personal decision of \"I chose to ~\" but when you ～ことになる, you’re telling someone else, of the rules or even circumstances made the choice. It’s an external decision or outcome like telling \"It has been decided that ~ / It turns out that ~\"\n"),
                ContentSeed("EXAMPLE", "毎日日本語を勉強することにしました。\n" +
                        "(I decided to study Japanese every day.)\n"),
                ContentSeed("TEXT", "From the sentence, we can see that I decided to study, which I’m the choice maker who decided to study Japanese everyday. But when it comes to the circumstances that changes on me, I will be using ～ことにする...\n"),
                ContentSeed("EXAMPLE", "来月、東京へ転勤することになりました。\n" +
                        "(It's been decided that I'll transfer to Tokyo next month.)\n"),
                ContentSeed("TEXT", "From the sentence, you may understand it as the circumstance or an event that happened to me, made me need to transfer to Tokyo. \n"),

                ContentSeed("HEADER", "Cheat Sheet\n"),
                ContentSeed("TEXT", "Now you have the complete 4-piece N4 toolkit for talking about the future for the ongoing wish / idea in your head (\"I've been thinking of...\") use…\n"),
                ContentSeed("EXAMPLE", "～ようと思っています\n"),
                ContentSeed("TEXT", "Active personal choice (\"I decided to...\") use…\n"),
                ContentSeed("EXAMPLE", "～ことにします \n"),
                ContentSeed("TEXT", "Fixed schedule / calendar fact (\"I am scheduled to...\") use…\n"),
                ContentSeed("EXAMPLE", "～予定です\n"),
                ContentSeed("TEXT", "Outside rule / company decision (\"It was decided that...\") use…\n"),
                ContentSeed("EXAMPLE", "～ことになります\n")
            )
        ),
        TopicSeed(
            topicId = 128, themeId = 3, levId = 2, title = "Purposes", orderIndex = 28, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine your friend sees you eating plain instant noodles every single night instead of going out for sushi, and asks: \n"),
                ContentSeed("EXAMPLE", "\"Why are you saving every single yen?!\"\n"),
                ContentSeed("TEXT", "If you just say:\n"),
                ContentSeed("EXAMPLE", "家を買うので、貯金しています。\n" +
                        "(Because I will buy a house, I am saving money.) \n"),
                ContentSeed("TEXT", "That sounds like buying a house is a reason or excuse pushing you from behind, almost like \"Because I'm buying a house, I'm forced to save.\" Instead, buying a house is your big shining goal pulling you forward…\n"),

                ContentSeed("HEADER", "Magic Formula\n"),
                ContentSeed("TEXT", "Think of ため as a Noun meaning \"purpose / benefit / sake\". Just like 予定 from our last topic, because ため is a noun, anything attaching directly before it follows Noun-modifying rules!\n"),

                ContentSeed("HEADER", "Verbs + ために\n"),
                ContentSeed("TEXT", "When it comes to verb, always use dictionary form (辞書形) + ために, hence you can tell your friend…\n"),
                ContentSeed("EXAMPLE", "家を買うために、貯金しています。\n" +
                        "(I am saving money in order to buy a house.)\n"),

                ContentSeed("HEADER", "Nouns + の + ために\n"),
                ContentSeed("TEXT", "Since ため is a noun, when you put another noun in front of it, always the nouns with の...\n"),
                ContentSeed("EXAMPLE", "試験のために、新しい辞書を買いました。\n" +
                        "(I bought a new dictionary for the exam.)\n"),

                ContentSeed("HEADER", "Two Golden Rules\n"),
                ContentSeed("TEXT", "When using Verb + ために, the person doing the goal and the person doing the action MUST be the same person, for example…\n"),
                ContentSeed("EXAMPLE", "✅ 私は車を買うために、働いています。\n" +
                        "(I work in order for me to buy a car.)\n"),
                ContentSeed("TEXT", "In the sentence, the purpose focus on the same person, which is “I”, if you say…\n"),
                ContentSeed("EXAMPLE", "❌ 子どもが大学に入るために、親は働いています。\n" +
                        "(I work for the sake of my children)\n"),
                ContentSeed("TEXT", "The subjects are difference, when it's for someone else's benefit, use…\n"),
                ContentSeed("EXAMPLE", "Noun + のために \n"),
                ContentSeed("TEXT", "So it should be…\n"),
                ContentSeed("EXAMPLE", "子どものために、働いています\n" +
                        "(I work for the sake of my children)\n"),
                ContentSeed("TEXT", "Besides, Because ために is a conscious goal you aim for, you can ONLY use volitional (controllable) verbs before ために...\n"),
                ContentSeed("EXAMPLE", "日本語を話すために、練習します。\n" +
                        "(I practice in order to speak Japanese.)\n"),
                ContentSeed("TEXT", "Never passive/uncontrollable things like \"in order to be able to speak\" (Potential Form) or \"in order not to catch a cold\"!\n"),
                ContentSeed("EXAMPLE", "日本語を話すために、練習します。\n" +
                        "(I practice in order to speak Japanese.)\n"),
                ContentSeed("TEXT", "You should never say things like…\n"),
                ContentSeed("EXAMPLE", "❌ 日本語が話せるために、練習します。\n"),

                ContentSeed("HEADER", "Quick Cheat Sheet:\n"),
                ContentSeed("TEXT", "Using ～から / ～ので normally the reason pushing from behind…\n"),
                ContentSeed("EXAMPLE", "雨が降っているので、傘を持っていきます。\n" +
                        "(Because it's raining, I'm taking an umbrella.)\n"),
                ContentSeed("TEXT", "Using ～ために when your goal pulling you forward…\n"),
                ContentSeed("EXAMPLE", "日本へ行くために、お金を貯めています。\n" +
                        "(In order to go to Japan, I'm saving money.)\n")
            )
        ),
        TopicSeed(
            topicId = 129, themeId = 3, levId = 2, title = "Recent Completion", orderIndex = 29, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you just took a bite of a piping-hot takoyaki ball, it literally came off the grill 10 seconds ago, If you just say…\n"),
                ContentSeed("EXAMPLE", "ご飯を食べました\n" +
                        "(I ate a meal.)\n"),
                ContentSeed("TEXT", "That could mean 5 minutes ago or 5 hours ago, to show that an action just happened or still feels super fresh in your mind, use ～たばかり...\n"),

                ContentSeed("HEADER", "たばかり\n"),
                ContentSeed("EXAMPLE", "Verb (た-form) + ばかり\n"),
                ContentSeed("TEXT", "Yes, since you’re telling you’ve completed something, use past tense, just put your verb into the た-form and snap ばかり right onto the end…\n"),
                ContentSeed("EXAMPLE", "食べた + ばかり \n" +
                        "⬇\uFE0F\n" +
                        "食べたばかり (just ate)\n"),
                ContentSeed("EXAMPLE", "着いた + ばかり\n" +
                        "⬇\uFE0F\n" +
                        "着いたばかり (just arrived)\n"),
                ContentSeed("EXAMPLE", "買った + ばかり\n" +
                        "⬇\uFE0F\n" +
                        "買ったばかり (just bought)\n"),

                ContentSeed("HEADER", "Acts Like a Noun / な-Adjective\n"),
                ContentSeed("TEXT", "Look at how it connects to the rest of the sentence, it’s always at the end of the sentences…\n"),
                ContentSeed("EXAMPLE", "さっき昼ご飯を食べたばかりです。\n" +
                        "(I just ate lunch a little while ago.)\n"),
                ContentSeed("EXAMPLE", "日本に来たばかりです。\n" +
                        "(I just arrived in Japan.)\n"),
                ContentSeed("TEXT", "It can be placed before a noun that you just performed an action on it…\n"),
                ContentSeed("EXAMPLE", "これは昨日買ったばかりの靴です。\n" +
                        "(These are shoes that I just bought yesterday!)\n"),
                ContentSeed("TEXT", "Or you can connect between the clauses like…\n"),
                ContentSeed("EXAMPLE", "まだ始めたばかりなので、よくわかりません。\n" +
                        "(Since I just started, I don't understand well yet.)\n"),

                ContentSeed("HEADER", "たところ\n"),
                ContentSeed("TEXT", "But what if you just did it seconds ago? If you say things like…\n"),
                ContentSeed("EXAMPLE", "日本に来たばかりです。\n" +
                        "(I just arrived in Japan.)\n"),
                ContentSeed("TEXT", "You sound like you arrived in Japan for a long time, what if you want to express that you arrived literally right this second, for example…\n"),
                ContentSeed("EXAMPLE", "バスは今出たところです。\n" +
                        "(The bus just left right now!)\n"),
                ContentSeed("TEXT", "Using ~たところ will eventually specify that the action was not performed for too long ago, it just happened just for the seconds ago…\n")
                )
        ),
        TopicSeed(
            topicId = 130, themeId = 3, levId = 2, title = "Action Stages", orderIndex = 30, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember the ~たところ you’ve learned in previous topic? As you know any verbs ends with た indicates a past tense, in this topic, we will deeply study and discuss what ところ means and what does it stands for…\n"),
                ContentSeed("TEXT", "Imagine you’re cooking your favorite bowl of ramen, first you're about to boil the water, then you're right in the middle of slurping the noodles, and finally you just set down the empty bowl…\n"),
                ContentSeed("TEXT", "In Japanese, ところ (tokoro) acts like a Live Action Stopwatch! By swapping the verb form right in front of ところ, you pinpoint the exact stage of an action in real time…\n"),

                ContentSeed("HEADER", "Before"),
                ContentSeed("EXAMPLE", "Dictionary Form + ところ\n"),
                ContentSeed("TEXT", "You haven't started yet, literally seconds away from starting! Often paired with 今から or ちょうど / chōdo for example…\n"),
                ContentSeed("EXAMPLE", "食べます \n" +
                        "⬇\uFE0F\n" +
                        "食べる + ところ \n" +
                        "(about to eat)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "今から昼ご飯を食べるところです。\n" +
                        "(I'm about to eat lunch right now!)\n"),
                ContentSeed("TEXT", "Another example with ちょうど…\n"),
                ContentSeed("EXAMPLE", "出かけます ➔ 出かける + ところ \n" +
                        "(about to leave)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "ちょうど家を出かけるところでした。\n" +
                        "(I was just about to leave the house!)\n"),
                ContentSeed("TEXT", "Notice でした = \"was just about to\" when someone calls you, and remember ちょうど is not ちょっと, while ちょうどliterally means “just…” like…\n"),
                ContentSeed("EXAMPLE", "ちょうど家から出てきました\n" +
                        "(just went out from home)\n"),
                ContentSeed("EXAMPLE", "ちょうど座った\n" +
                        "(just sat down)\n"),

                ContentSeed("HEADER", "During\n"),
                ContentSeed("TEXT", "The action is happening right this second! Adding ところ makes normal ～ている sound way more \"live and in-progress\", great for saying \"Hold on, I'm busy doing X right now!...\n"),
                ContentSeed("EXAMPLE", "食べています \n" +
                        "⬇\uFE0F\n" +
                        "食べている + ところ\n" +
                        " (right in the middle of eating)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "今、晩ご飯を食べているところです。\n" +
                        "(I'm right in the middle of eating dinner!)\n"),

                ContentSeed("HEADER", "After\n"),
                ContentSeed("TEXT", "The action wrapped up literally moments ago, often paired with 今 or たった今 which means \"just now\"...\n"),
                ContentSeed("EXAMPLE", "食べた \n" +
                        "⬇\uFE0F\n" +
                        "食べた + ところ\n" +
                        "(just ate)\n" +
                        "\n" +
                        "たった今、宿題が終わったところです。\n" +
                        "(My homework just finished seconds ago!)\n"),
                ContentSeed("EXAMPLE", "着いた \n" +
                        "⬇\uFE0F\n" +
                        "着いた + ところ \n" +
                        "(just arrived)\n" +
                        "\n" +
                        "今、空港に着いたところです。\n" +
                        "(I just arrived at the airport!)\n"),

                ContentSeed("HEADER", "But Remember\n"),
                ContentSeed("TEXT", "Don't use ～ているところ for long-term states like living somewhere or knowing someone…\n"),
                ContentSeed("EXAMPLE", "❌ 東京に住んでいるところです. \n"),
                ContentSeed("TEXT", "Use it ONLY for active, live actions with a clear start and end.\n"),
            )
        ),
        TopicSeed(
            topicId = 131, themeId = 3, levId = 2, title = "Adding Reasons", orderIndex = 31, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re trying to convince your friend to check out a new ramen shop, if you only have one simple reason, you use ～から (because)...\n"),
                ContentSeed("EXAMPLE", "安いから、あの店が好きです。\n" +
                        "(Because it's cheap, I like that shop.)\n"),
                ContentSeed("TEXT", "Wait—what if you want to stack multiple reasons like building blocks…\n"),
                ContentSeed("EXAMPLE", "\"It's cheap”\n" +
                        "+\n" +
                        "“it's delicious”\n" +
                        "+\n" +
                        "“the staff are super friendly”\n" +
                        "⬇\uFE0F\n" +
                        "so I love it!\" \n"),
                ContentSeed("TEXT", "To stack reasons smoothly without sounding repetitive, the \"Reason-Stacking\" LEGO connector is ～し, and the way of using it is simple…\n"),
                ContentSeed("EXAMPLE", "Plain Form + し \n"),

                ContentSeed("HEADER", "Verbs (Plain Form) + し\n"),
                ContentSeed("EXAMPLE", "駅に近いし、値段も安いし、とても便利です。\n" +
                        "(It's close to the station, and the price is cheap, so it's super convenient!)\n"),

                ContentSeed("HEADER", "い-Adjectives\n"),
                ContentSeed("TEXT", "For the い-Adjectives, keep the い  + し\n"),
                ContentSeed("EXAMPLE", "このスマホは軽いし、カメラもきれいだし、最高です。\n" +
                        "(This smartphone is light and the camera is great, so it's the best!)\n"),

                ContentSeed("HEADER", "Nouns & な-Adjectives \n"),
                ContentSeed("TEXT", "For both of them, just keep だ  + し\n"),
                ContentSeed("EXAMPLE", "このスマホは軽いし、カメラもきれいだし、最高です。\n" +
                        "(This smartphone is light, and the camera is great, so it's the best!)\n"),
                ContentSeed("EXAMPLE", "今日は雨だし、寒いし、出かけたくないです。\n" +
                        "(Today it's rainy, and cold, so I don't want to go out.)\n"),
                ContentSeed("TEXT", "In polite conversations with teachers or bosses, you can also attach し to the ます / です form…\n"),
                ContentSeed("EXAMPLE", "安いし ➔ 安いですし\n" +
                        "(it’s cheap)\n" +
                        "\n" +
                        "雨だし ➔ 雨ですし\n" +
                        "(it’s raining)\n"),

                ContentSeed("HEADER", "Two Super Useful Ways\n"),
                ContentSeed("TEXT", "Notice how も (also / too) often teams up with ～し to make your list sound super natural…\n"),
                ContentSeed("EXAMPLE", "Reason 1 し、Reason 2 し、......Conclusion\n"),
                ContentSeed("TEXT", "Like… \n"),
                ContentSeed("EXAMPLE", "このアパートは広いし、駅にも近いし、ここに決めました。\n" +
                        "(This apartment is spacious, and close to the station too, so I decided on this one!)\n"),
                ContentSeed("TEXT", "But sometimes you don't even need a second し! Ending a sentence with ～し gently implies…\n"),
                ContentSeed("EXAMPLE", "\"Well, [Reason 1] is one reason (among others)...\"\n"),
                ContentSeed("TEXT", "Which is perfect for polite excuses or softening a refusal, it gives the vibe and context like..\n"),
                ContentSeed("EXAMPLE", "Friend: \n" +
                        "今夜、飲みに行かない？ \n" +
                        "(Wanna go out for drinks tonight?)\n" +
                        "\n" +
                        "You: \n" +
                        "ごめん、明日は早いし… \n" +
                        "(Sorry, I have an early morning tomorrow, so...)\n"),

                ContentSeed("HEADER", "「～し」 vs. 「～て / ～で」\n"),
                ContentSeed("TEXT", "～て / ～で is just connects qualities without automatically making them a \"reason\"...\n"),
                ContentSeed("EXAMPLE", "この 部屋 は 広くて きれい です\n" +
                        "(This room is spacious and clean)\n"),
                ContentSeed("TEXT", "～て / ～で gives the connected “reasons” while ～し will give a list that builds a case or excuse leading up to a result, opinion, or decision like…\n"),
                ContentSeed("EXAMPLE", "広いし、きれいだし、この部屋に住みたいです\n" +
                        "(It's spacious, AND clean, so I want to live in this room)\n")
            )
        ),
        TopicSeed(
            topicId = 132, themeId = 3, levId = 2, title = "Deadline", orderIndex = 32, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine your professor hands out an essay prompt and says…\n"),
                ContentSeed("EXAMPLE", "\"Turn this in by Friday at 5:00 PM!”\n"),
                ContentSeed("TEXT", "If you use まで, you’re accidentally saying you will sit there writing the essay nonstop from Monday morning until Friday at 5:00 PM without sleeping, to express a deadline a single one-time action that must be completed at or before a specific time use ～までに\n"),
                ContentSeed("EXAMPLE", "[Time / Event] + までに + [One-Time Action]\n"),
                ContentSeed("TEXT", "Even though に is the standard particle for this, but never put a second に after time words…\n"),
                ContentSeed("EXAMPLE", "❌5時にまでに\n" +
                        "✅5時までに\n"),

                ContentSeed("HEADER", "Verb (Dictionary Form) + までに\n"),
                ContentSeed("TEXT", "Always use the Dictionary Form of the verb, even if the deadline is in the future…\n"),
                ContentSeed("EXAMPLE", "授業が始まるまでに、宿題を終わらせます。\n" +
                        "(I will finish my homework by the time class starts)\n"),

                ContentSeed("HEADER", "Nouns + までに\n"),
                ContentSeed("TEXT", "Always remember this, when it comes to nouns always drop の, because normally in English we say “before something” not “before the something”, just like like に (at / to) or から (from) we’ve learned previously…\n"),
                ContentSeed("EXAMPLE", "❌夏休みのまでに、…\n" +
                        "(By the summer vacation, …)\n" + "✅夏休みまでに、…\n" +
                        "(By summer vacation, …)\n"),

                ContentSeed("HEADER", "～まで vs. ～までに\n"),
                ContentSeed("TEXT", "It’s not difficult as long as you remember, ～まで means \"Until ~\", which is a continuous action that keeps going nonstop up to the end…\n"),
                ContentSeed("EXAMPLE", "私は5時まで働きます。\n" +
                        "(I work until 5:00.)\n"),
                ContentSeed("TEXT", "From the sentence you know, you work until 5:00 and the next day repeat it again and again, while ～までに means \"By ~\" which is a one-time completion, it is done once anytime before the deadline…\n"),
                ContentSeed("EXAMPLE", "私は5時までに家に帰ります。\n" +
                        "(I will go home by 5:00.)\n"),
                ContentSeed("TEXT", "From here you see “go home by 5:00” and home is the end point of the action, you don’t go home again after you went home.\n")
            )
        ),
        TopicSeed(
            topicId = 133, themeId = 3, levId = 2, title = "No Obligation", orderIndex = 33, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Since ～なければなりません means “must do”, it’s time to teach you how to express “It’s okay if not doing”...\n"),
                ContentSeed("TEXT", "Imagine waking up in a panic thinking you're late for school, only to check your phone and realize it's a holiday on Monday, so…\n"),
                ContentSeed("EXAMPLE", "今日は学校へ行かなくてもいいよ\n" +
                        "“It's okay if you’re not going to school today.”\n"),
                ContentSeed("TEXT", "In Japanese, ～なくてもいい literally translates to…\n"),
                ContentSeed("EXAMPLE", "\"Even if you do NOT do [X], it is good/okay!\" \n" +
                        "⬇\uFE0F\n" +
                        " \"You don't have to do [X] / It's not necessary to do [X]!\"\n"),
                ContentSeed("TEXT", "Look how identical this is to ～なくてはいけない (must do) take the ない-form, chop off the final い, and snap on くてもいい, for example…\n"),
                ContentSeed("EXAMPLE", "急がなくてもいいです\t\n" +
                        "(don't have to hurry)\n"),
                ContentSeed("EXAMPLE", "安くなくてもいいです\n" +
                        "(doesn't have to be cheap)\n"),
                ContentSeed("EXAMPLE", "静かじゃなくてもいいです\n" +
                        "(doesn't have to be quiet) \n"),
                ContentSeed("EXAMPLE", "学生じゃなくてもいいです \n" +
                        "(doesn't have to be a student))\n"),

                ContentSeed("HEADER", "When to Use?\n"),
                ContentSeed("TEXT", "Imagine your friend came over for the first time, facing your family and new places he’s doesn’t know what to do, so may say something like…\n"),
                ContentSeed("EXAMPLE", "堅苦しく しなくてもいいよ。\n" +
                        "(You don’t have to be so formal.)\n"),
                ContentSeed("TEXT", "This helps someone to release the pressure, at the same time you also may use it when asking permission, for example…\n"),
                ContentSeed("EXAMPLE", "名前を書かなくてもいいですか。\n" +
                        "(Is it okay if I don't write my name?)\n")
            )
        ),
        TopicSeed(
            topicId = 134, themeId = 3, levId = 2, title = "Alternative Obligation", orderIndex = 34, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you have a huge Japanese test tomorrow morning, or you borrowed a library book that's due today, you look at the clock and realize…\n"),
                ContentSeed("EXAMPLE", "\"I have no choice—I MUST study / I HAVE TO return this!\"\n"),
                ContentSeed("TEXT", "In Japanese, ～なくてはいけない or its spoken shorcut, ～なくちゃ literally translates to…\n"),
                ContentSeed("EXAMPLE", "If I do NOT do [X], it won't go / it's no good!\"\n" +
                        "⬇\uFE0F\n" +
                        "\"I must / I have to do [X]!\"\n"),
                ContentSeed("TEXT", "But how’re you goingt to use it? Just take the ない-form (Negation form), chop off the final い, and snap on くてはいけない...\n"),
                ContentSeed("EXAMPLE", "行かない (Don’t go)\n" +
                        "⬇\uFE0F\n" +
                        "行かなくてはいけない \n" +
                        "(Must go)\n"),
                ContentSeed("EXAMPLE", "早くない (Not early)\n" +
                        "⬇\uFE0F\n" +
                        "早くなくてはいけない \n" +
                        "(must be early)\n"),
                ContentSeed("EXAMPLE", "静かじゃない (Not quiet)\n" +
                        "⬇\uFE0F\n" +
                        "静かじゃなくてはいけない \n" +
                        "(must be quiet))\n"),
                ContentSeed("TEXT", "I know you might be confused, why do I need to learn ～なくてはいけない (～なきゃ) and ～なくてはいけない (～なくちゃ)? What’s the difference? \n"),

                ContentSeed("HEADER", "Self Willingness\n"),
                ContentSeed("TEXT", "So basically, ～なくてはいけない emphasized a slightly softer or everyday personal obligation, like \"I really ought to / have to...\"...\n"),
                ContentSeed("EXAMPLE", "毎日野菜を食べなくてはいけません。\n" +
                        "(I have to / ought to eat vegetables every day.)\n"),

                ContentSeed("HEADER", "External Factor\n"),
                ContentSeed("TEXT", "While ～なければならない is slightly firmer or rule-like duty \"One must / It is necessary to...\" like following the rules and law...\n"),
                ContentSeed("EXAMPLE", "日本では左を走らなければなりません。\n" +
                        "(In Japan, you must drive on the left side of the road.)\n"),

            )
        ),
        TopicSeed(
            topicId = 135, themeId = 3, levId = 2, title = "Prohibition", orderIndex = 35, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine walking into a quiet Japanese museum or a traditional temple and seeing a bright red \"NO\" sign saying…\n"),
                ContentSeed("EXAMPLE", "ここで写真を撮ってはいけません。\n" +
                        "(You must not take photos here.)\n"),
                ContentSeed("TEXT", "Before that you learned \"must do\" (～なくてはいけない), but at the same time, there’s opposite obligation called ～てはいけない or politely ～てはいけません that literally means…\n"),
                ContentSeed("EXAMPLE", "\"If you do [X], it won't go / it's no good!\"\n" +
                        "⬇\uFE0F\n" +
                        "\"You must NOT do [X] / Doing [X] is forbidden!\" \n"),
                ContentSeed("TEXT", "As always, once you understand the truth, the confusion disappears completely, look at why ～なくてはいけない (must do) and ～てはいけない (must NOT do) look like twins…\n"),

                ContentSeed("HEADER", "～なくてはいけない\n"),
                ContentSeed("EXAMPLE", "If you DON'T do [X], it's no good\n" +
                        "⬇\uFE0F\n" +
                        "You MUST do [X]! ✅\n"),

                ContentSeed("HEADER", "～てはいけない\n"),
                ContentSeed("EXAMPLE", "If you DO [X], it's no good\n" +
                        "⬇\uFE0F\n" +
                        "You MUST NOT do [X]!\n"),
                ContentSeed("TEXT", "So the formula is actually simple…\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) \n" +
                        "+ \n" +
                        "はいけない / はいけません\n"),
                ContentSeed("TEXT", "いけない literally means \"cannot go / won't work / forbidden” as you can also break down the formula to…\n"),
                ContentSeed("EXAMPLE", "～て-Form + は (is) + いけない (forbidden)\n"),
                ContentSeed("TEXT", "Let’s not confuse you with an example that you might probably see in daily life…\n"),
                ContentSeed("EXAMPLE", "撮ってはいけません\tmust not take\n" +
                        "入ってはいけません\tmust not enter\n" +
                        "食べてはいけません\tmust not eat\n" +
                        "してはいけません\tmust not do\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "この 部屋 に 入って は いけません。\n" +
                        "(You must not enter this room.)\n"),
                ContentSeed("TEXT", "Notice the patterns that we do throughout most of the topic? Regardless the Adjectives & Nouns too, you always swap て for くて / で, for example…\n"),
                ContentSeed("EXAMPLE", "い-Adj: \n" +
                        "高くてはいけません \n" +
                        "(must not be expensive)\n"),
                ContentSeed("EXAMPLE", "な-Adj / Noun: \n" +
                        "静かではいけません \n" +
                        "(must not be quiet)\n"),
                ContentSeed("TEXT", "And always, there will be a spoken shortcut since Japanese also seek for efficiency while speaking, which…\n"),
                ContentSeed("EXAMPLE", "～てはいけない\n" +
                        "⬇\uFE0F\n" +
                        "～ちゃいけない\n"),
                ContentSeed("TEXT", "For example, \n"),
                ContentSeed("EXAMPLE", "ここで遊んじゃいけないよ！\n" +
                        "(You must not play here!)\n"),
                ContentSeed("TEXT", "So keep this in mind, whenever a Japanese tells you “something～てはいけない” or “something〜ちゃいけない” you should probably stop it immediately\n")
            )
        ),
        TopicSeed(//dui
            topicId = 136, themeId = 3, levId = 2, title = "Giving Instruction", orderIndex = 36, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine a Japanese mom calling out as her kid runs toward the front door without a jacket, but you don't want to sound like a screaming villain saying\n"),
                ContentSeed("EXAMPLE", "やめろ！ \n" +
                        "(Stop it!)\n"),
                ContentSeed("TEXT", "Nor do you want to sound like a polite hotel concierge asking a favor…\n"),
                ContentSeed("EXAMPLE", "～てください\n" +
                        "(Could you please...?)\n"),
                ContentSeed("TEXT", "So when you’re in authority that gives a firm, direct command, use ～なさい, this is one of the easiest LEGO snaps in all of Japanese! Just take the ます-stem and chop off ます, snap なさい right onto the end, for example…\n"),
                ContentSeed("EXAMPLE", "書きなさい (Write!)\n" +
                        "寝なさい (Go to sleep!)\n" +
                        "しなさい (Do it!)\n"),
                ContentSeed("TEXT", "Because ～なさい carries a \"top-down\" authority vibe, it shows up in three specific places, like parents giving children instruction…\n"),
                ContentSeed("EXAMPLE", "早く宿題をしなさい！\n" +
                        "(Do your homework right now!)\n" +
                        "\n" +
                        "野菜もちゃんと食べなさい。\n" +
                        "(Eat your vegetables properly too.)\n"),
                ContentSeed("TEXT", "Or when exam paper stating instruction…\n"),
                ContentSeed("EXAMPLE", "正しい答えを一つ選びなさい。\n" +
                        "(Choose one correct answer.)\n" +
                        "\n" +
                        "次の文を読みなさい。\n" +
                        "(Read the following sentence.)\n"),
                ContentSeed("TEXT", "So, do not use ～なさい to anyone greater than you like parents and teachers, instead be politely use ～ください...\n"),
                ContentSeed("EXAMPLE", "\uD83D\uDE05 座ってください。\n" +
                        "(Please sit down.)\n" +
                        "\n" +
                        "\uD83D\uDE21 座りなさい。\n" +
                        " (Sit down!)\n"),
                ContentSeed("TEXT", "～なさい has NO negative form, you NEVER say 食べないなさい, to tell a kid \"Don't do that!\", use ～てはいけません or ～ないで...\n"),
                ContentSeed("EXAMPLE", "これは食べてはいけませんよ。\n" +
                        "(You can’t eat that.)\n" +
                        "\n" +
                        "食べないで！\n" +
                        "(Don’t eat that!)\n")
            )
        ),
        TopicSeed(//dui
            topicId = 137, themeId = 3, levId = 2, title = "Concession", orderIndex = 37, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "So you’re stepping outside into a freezing pouring rainstorm and realizing your friend is still going for their morning jog anyway, when you connect two events with ～て, one leads logically to the next, so you may say…\n"),
                ContentSeed("EXAMPLE", "雨が降ったので、家にいました\n" +
                        "\"It rained, so I stayed home\"\n"),
                ContentSeed("TEXT", "To flip that expectation upside down and say \"EVEN IF [X] happens, [Y] still happens anyway!\", adds one magic particle — ～ても, and once you understand the concept and formula, you’ll find this topic easier than you imagine...\n"),
                ContentSeed("EXAMPLE", "…て-form + も、....\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "降っても\n" +
                        "(even if it rains)\n" +
                        "\n" +
                        "寝なくても \n" +
                        "(even if I don't sleep)\n" +
                        "\n" +
                        "高くても\n" +
                        "(even if it's expensive)\n" +
                        "\n" +
                        "便利でも\n" +
                        "(even if it's convenient)\n"),
                ContentSeed("TEXT", "Notice the rule? Whenever a て-form ends in て add も ➔ ～ても, but whenever it ends in で liek Nouns and な-Adjectives, add も ➔ ～でも, more examples like…\n"),
                ContentSeed("EXAMPLE", "何度説明しても、彼は分かりませんでした。\n" +
                        "(Even though I explained many times, he didn't understand.)\n" +
                        "\n" +
                        "薬を飲んでも、熱が下がりません。\n" +
                        "(Even though I took medicine, my fever won't go down.)\n")
            )
        ),
        TopicSeed(
            topicId = 138, themeId = 3, levId = 2, title = "During & Within a Period", orderIndex = 38, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re on a 3-hour bullet train ride from Tokyo to Kyoto…\n"),
                ContentSeed("EXAMPLE", "Scenario A: \n" +
                        "You put on your headphones and sleep the entire 3 hours from start to finish! \uD83D\uDE34\n" +
                        "\n" +
                        "Scenario B: \n" +
                        "At some point during those 3 hours, you buy a bento box from the snack cart! \uD83C\uDF71\n"),
                ContentSeed("TEXT", "To separate \"happening the whole time throughout a period\" from \"happening once at some point within a period\", use the magic particle に you mastered with まで vs. までに...\n"),
                ContentSeed("EXAMPLE", "～間 (あいだ)\n" +
                        "～間に (あいだに)\n"),

                ContentSeed("HEADER", "Noun\n"),
                ContentSeed("EXAMPLE", "Noun + の + 間(に)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "夏休みの間に...\n" +
                        "(during summer vacation)\n"),

                ContentSeed("HEADER", "Verb (～ている)\n"),
                ContentSeed("EXAMPLE", "～ている + 間(に) (No の!)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "寝ている間...\n" +
                        "(while sleeping)\n"),

                ContentSeed("HEADER", "Verb (State)\n"),
                ContentSeed("EXAMPLE", "いる / ある + 間(に) (No の!)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "日本にいる間に...\n" +
                        "(while in Japan)\n"),

                ContentSeed("HEADER", "い-Adjective\n"),
                ContentSeed("EXAMPLE", "～い + 間(に) (No の!)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "若い間...\n" +
                        "(while young)\n"),

                ContentSeed("HEADER", "な-Adjective\n"),
                ContentSeed("EXAMPLE", "～な + 間(に)\n"),
                ContentSeed("TEXT", "Like…\n"),
                ContentSeed("EXAMPLE", "暇な間に...\n" +
                        "(while free)\n"),
                ContentSeed("TEXT", "So, why の for Nouns? Because 間 is literally a noun meaning \"interval\", 夏休みの間 literally means \"the interval OF summer vacation\"…\n"),

                ContentSeed("HEADER", "～間 vs ～間に\n"),
                ContentSeed("TEXT", "When using ～間, the action or state continues nonstop from the beginning of the period all the way to the end…\n"),
                ContentSeed("EXAMPLE", "夏休みの間、ずっとアルバイトをしていました。\n" +
                        "(Throughout summer vacation, I was working a part-time job the whole time.)\n"),
                ContentSeed("EXAMPLE", "赤ちゃんが寝ている間、お母さんも寝ていました。\n" +
                        "(While the baby was sleeping, the mom was sleeping too)\n"),
                ContentSeed("TEXT", "While when  using ～間に, it is a one-time or shorter event happens somewhere inside that timeframe…\n"),
                ContentSeed("EXAMPLE", "夏休みの間に、富士山に登りたいです。\n" +
                        "(During summer vacation, I want to climb Mt. Fuji)\n"),
                ContentSeed("EXAMPLE", "赤ちゃんが寝ている間に、晩ご飯を作ります。\n" +
                        "(While the baby is sleeping, I'll make dinner)\n")

            )
        ),
        TopicSeed(
            topicId = 139, themeId = 3, levId = 2, title = "Goal", orderIndex = 39, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "So you are practicing Japanese speaking every day, because you want to reach that awesome state where Japanese just flows out of your mouth naturally, in our earlier lesson on ～ために, we hit a wall…\n"),
                ContentSeed("EXAMPLE", "❌ 日本語が話せるために、毎日練習しています。\n"),
                ContentSeed("TEXT", "Why did ために reject 話せる? Because ために only accepts 100% controllable actions, you can't force \"being able to speak\" with a single switch, you have to create the conditions so that it happens. Yes, we’ve learned in previous lesson ~ようになりました, and this where we focus on ~ように...\n"),

                ContentSeed("HEADER", "The Magic Formula\n"),
                ContentSeed("TEXT", "Think of ～ように as setting up a launchpad for a state, ability, or outcome that you can't directly force…\n"),
                ContentSeed("EXAMPLE", "Potential Form (可能形) + ように\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "日本語が話せるように、毎日練習しています。\n" +
                        "(Just to be able to speak Japanese, I practice it every day)\n"),
                ContentSeed("TEXT", "But when it comes to avoiding bad outcomes…\n"),
                ContentSeed("EXAMPLE", "Plain Negative (ない-form) + ように\n"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "風邪をひかないように、暖かくして寝ます。\n" +
                        "(I sleep warmly so that I don't catch a cold.)\n"),
                ContentSeed("TEXT", "Or you can use it as the description of when you're reaching a certain state…\n"),
                ContentSeed("EXAMPLE", "Non-Volitional Verb (Dictionary Form) + ように\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "後ろ の 人 に も 聞こえる ように、大きい 声 で 話します。\n" +
                        "(To let people in the back can also hear, I speak loudly)\n"),

                ContentSeed("HEADER", "～ために  vs ～ように\n"),
                ContentSeed("TEXT", "The main difference in between is that, ～ために never takes the negative statement, but the ～ように always accept it…\n"),
                ContentSeed("EXAMPLE", "❌忘れないために\n" +
                        "\n" +
                        "忘れないように \n" +
                        "(so that I don't forget)\n"),
                ContentSeed("TEXT", "Vice versa, ～ために takes the nouns, while ～ように does not…\n"),
                ContentSeed("EXAMPLE", "家族のために\n" +
                        "(for the family\n")
            )
        ),
        TopicSeed(
            topicId = 140, themeId = 3, levId = 2, title = "Giving & Receiving", orderIndex = 40, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine your friend is struggling to carry three giant boxes of manga up the stairs, so you jump in to help! Later, you want to brag or politely explain who helped whom, If you just say…\n"),
                ContentSeed("EXAMPLE", "私は友達の荷物を持ちました。\n" +
                        "(I carried my friend's luggage.)\n"),
                ContentSeed("TEXT", "That sounds like a dry police report! It completely misses the warmth, gratitude, and social direction of who did a favor for whom which is huge in Japanese culture.\n"),
                ContentSeed("TEXT", "To show favors flowing between people (\"doing something for someone\"), there will be 3 things you need to remember…\n"),

                ContentSeed("HEADER", "～てあげる"),
                ContentSeed("TEXT", "Use ～てあげる when you do something helpful for someone else…"),
                ContentSeed("EXAMPLE", "[Giver] は [Receiver] に + Verb (て-form) + あげます\n"),
                ContentSeed("TEXT", "For example, you help a friend as doing him a favor…\n"),
                ContentSeed("EXAMPLE", "私は友達に日本語を教えてあげました。\n" +
                        "(I taught Japanese to my friend)\n"),
                ContentSeed("TEXT", "Or you helped your brother on reading…\n"),
                ContentSeed("EXAMPLE", "弟に本を読んであげます。\n" +
                        "(I read a book to my little brother.)\n"),
                ContentSeed("TEXT", "NEVER say ～てあげますか or ～てあげますよ directly to a boss, teacher, or stranger. Why? Because あげる literally carries…\n"),
                ContentSeed("EXAMPLE", "\"looking down / granting a favor from above\" vibe\n"),
                ContentSeed("TEXT", "telling a teacher \"I'll carry your bag for you (~てあげます)\" sounds like \"Look how generous I am to help poor little you!\" instead, you can use 〜ましょうか...\n"),
                ContentSeed("EXAMPLE", "荷物を持ちましょうか。\n" +
                        "(Shall I carry your luggage?)\n"),

                ContentSeed("HEADER", "～てくれる & ～てもらう\n"),
                ContentSeed("TEXT", "Yes, both mean \"Someone did a favor for me\", but the ONLY difference is who is the star (subject) of the sentence…\n"),
                ContentSeed("TEXT", "～てくれる\n"),
                ContentSeed("EXAMPLE", "[Giver] が (私に) + Verb (て-form) + くれます\n"),
                ContentSeed("TEXT", "Think of くれる as a gift flying toward YOU or your inner circle/family, the giver is the subject (が / は), and you are feeling spontaneous gratitude for their kindness, for example…\n"),
                ContentSeed("EXAMPLE", "友達が日本語を教えてくれました。\n" +
                        "(My friend kindly taught me Japanese)\n"),
                ContentSeed("TEXT", "But keep this in mind, くれる can ONLY flow TOWARD you or your family, never from you to someone else, and never from one stranger to another stranger.\n"),
                ContentSeed("TEXT", "～てもらう\n"),
                ContentSeed("EXAMPLE", "[Receiver] は [Giver] に + Verb (て-form) + もらいます\n"),
                ContentSeed("TEXT", "Think of もらう as YOU actively receiving or asking for a favor from someone! YOU the Receiver are the subject (は), and the Giver is marked with に (or から), for example…\n"),
                ContentSeed("EXAMPLE", "先生に作文を直してもらいました。\n" +
                        "(I had the teacher correct my essay.)\n"),
                ContentSeed("TEXT", "When talking to or about a teacher or boss, you must…\n"),
                ContentSeed("EXAMPLE", "～てもらいました → ～ていただきました \n"),
                ContentSeed("TEXT", "Which make you sounds much more polite and respectful than ～てくれました, because it frames you as humbly receiving their guidance!\n"),

                )
        ),
        TopicSeed(
            topicId = 141, themeId = 3, levId = 2, title = "Appearance Observation", orderIndex = 41, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you're walking past a bakery in Tokyo and spot a strawberry shortcake in the display window…\n"),
                ContentSeed("EXAMPLE", "Fluffy cream, bright red berries, glistening glaze.\n"),
                ContentSeed("TEXT", " Or you look up at the sky and see giant pitch-black storm clouds rolling in. If you just say:\n"),
                ContentSeed("EXAMPLE", "このケーキはおいしいです。\n" +
                        "(This cake is delicious.)\n"),
                ContentSeed("TEXT", "Your friend will look at you funny and ask, \"Wait—did you already take a bite?!\" and the fact is you haven't tasted it yet, you're making a visual guess based on how it looks right now…\n"),

                ContentSeed("HEADER", "～そうです\n"),
                ContentSeed("TEXT", "So you probably have heard people say…\n"),
                ContentSeed("EXAMPLE", "そうですね\n"),
                ContentSeed("TEXT", "And yes, it literally means \"it is so\" or \"it is like that\", so when you’re going to express your observed features, you can think of this ～そうです as your eyeball radar…\n"),
                ContentSeed("TEXT", "You look at something with your own eyes and guess its state or what's about to happen next, to attach Appearance ～そうです, you chop off the final piece of the word so it snaps straight onto the raw stem…\n"),

                ContentSeed("HEADER", "い-Adjectives: \n"),
                ContentSeed("EXAMPLE", "Drop 「い」 + そうです\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "おいしい + そうです ➔ おいしそうです \n" +
                        "(looks delicious!)\n"),
                ContentSeed("TEXT", "But be careful to these outliers…\n"),
                ContentSeed("EXAMPLE", "いい (good) ➔ よさそうです \n" +
                        "(looks good!)\n" +
                        "\n" +
                        "ない (not exist / none) ➔ なさそうです \n" +
                        "(looks like there isn't any!)\n"),

                ContentSeed("HEADER", "な-Adjectives: "),
                ContentSeed("EXAMPLE", "Drop 「な / だ」 + そうです\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "元気な + そうです ➔ 元気そうです (looks energetic / healthy!)\n" +
                        "\n" +
                        "暇な + そうです ➔ 暇そうです \n" +
                        "(looks free / bored!)\n"),

                ContentSeed("HEADER", "Verbs: \n"),
                ContentSeed("TEXT", "Why verb appears here? Because you also can describe and tell the imminent action, or something “about to” happen…\n"),
                ContentSeed("EXAMPLE", " ます-stem + そうです\n"),
                ContentSeed("TEXT", "For example like…\n"),
                ContentSeed("EXAMPLE", "雨が降ります + そうです \n" +
                        "⬇\uFE0F\n" +
                        "雨が降りそうです \n" +
                        "(looks like it's about to rain!)\n"),
                ContentSeed("TEXT", "But remember, appearance ～そうです NEVER attaches directly to Nouns! For nouns like \"looks like a student,\" use みたいです instead, for example…\n"),
                ContentSeed("EXAMPLE", "あの人学生みたいです\n" +
                        "(That person look like a student)\n"),
                ContentSeed("TEXT", "Because Appearance ～そうです acts like a な-adjective, you can put it before a noun with な, like…\n"),
                ContentSeed("EXAMPLE", "おいしそうなケーキ \n" +
                        "(a delicious-looking cake)\n"),

                ContentSeed("HEADER", "Reported Speech\n"),
                ContentSeed("TEXT", "At this point, you need to stay focused. When you read the news, check the weather forecast, or hear gossip from a friend, you use ～そうです to report information you heard from another source, you don’t say…\n"),
                ContentSeed("EXAMPLE", "雨が降りそうです\n"),
                ContentSeed("TEXT", "Because from the sentence, it’s telling from your perspective that you found that it’s about to rain, not telling that you heard it’s about to rain…\n"),
                ContentSeed("TEXT", "But how’re you going to differentiate it? The simplest difference is, you’ll found everything in the sentence is the plain form…\n"),

                ContentSeed("HEADER", "Plain Verb + そうです\n"),
                ContentSeed("EXAMPLE", "明日雨が降るそうです。\n" +
                        "(I heard it will rain tomorrow)\n" +
                        "\n" +
                        "田中さんはもう帰ったそうです。\n" +
                        "(I heard Mr. Tanaka already went home.)\n"),

                ContentSeed("HEADER", "い-Adjectives "),
                ContentSeed("TEXT", "When you heard someone’s description on something, keep the い + そうです..."),
                ContentSeed("EXAMPLE", "その映画はとても面白いそうです。\n" +
                        "(I heard that movie is very interesting.)\n"),

                ContentSeed("HEADER", "な-Adjectives & Nouns \n"),
                ContentSeed("TEXT", "When it comes to な-Adjectives & Nouns, keep the だ + そうです...\n"),
                ContentSeed("EXAMPLE", "あの店はいつも賑やかだそうです。\n" +
                        "(I heard that shop is always lively.)\n" +
                        "\n" +
                        "来週の月曜日は休みだそうです。\n" +
                        "(I heard next Monday is a holiday.)\n")
            )
        ),
        TopicSeed(
            topicId = 142, themeId = 3, levId = 2, title = "Trying an Action", orderIndex = 42, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you’re at a festival and your friend hands you something sizzling on a grill that you’ve never seen before like natto toast, you probably heard your friend saying…\n"),
                ContentSeed("EXAMPLE", "食べてみよう\n"),
                ContentSeed("TEXT", "What’s he trying to say? And then he translated for you “Let’s try eating it / Let’s try it out”, then you know he’s asking you to give it a try…\n"),

                ContentSeed("HEADER", "～てみる\n"),
                ContentSeed("EXAMPLE", "Verb (て-form) + みる\n"),
                ContentSeed("TEXT", "Think of ～みる as 見る but right here it doesn’t mean “to see”, instead it’s in the context of \"Do [Action] and see what happens\", so basically…\n"),
                ContentSeed("EXAMPLE", "食べてみます\n" +
                        "(I'll try eating it)\n"),
                ContentSeed("EXAMPLE", "食べてみました\n" +
                        "(I tried eating it)\n"),
                ContentSeed("EXAMPLE", "食べてみてください \n" +
                        "(Please try eating it!)\n"),
                ContentSeed("EXAMPLE", "食べてみよう\n" +
                        "(Let's try eating it!)\n"),

                ContentSeed("HEADER", "～ようとする\n"),
                ContentSeed("TEXT", "But what if you’re struggling trying on something? みる will sound a bit casual and less impactful, which normally apply in the context of attempting to do it and couldn't, or you were right on the verge of starting when something interrupted you…"),
                ContentSeed("EXAMPLE", "Verb (Volitional Form 意向形) + とする\n"),
                ContentSeed("TEXT", "You can understand it better by breaking it down…\n"),
                ContentSeed("EXAMPLE", "Volitional Form (意向形) = The \"I will / Let's do it!\" energy\n" +
                        "\n" +
                        "とする = Reaching out, put intention into action!\n"),
                ContentSeed("TEXT", "So basically you put real effort into making an action happen, frequently followed by が or けど when it fails, for example…\n"),
                ContentSeed("EXAMPLE", "朝 早く 起きよう としました が、眠くて 起きられません でした。\n" +
                        "(I tried to wake up early in the morning, but I was so sleepy I couldn't!)\n"),
                ContentSeed("TEXT", "Or you’re at 99% launch, literally one second before the action happens when another event interrupts or coincides with it…\n"),
                ContentSeed("EXAMPLE", "家 を 出ようと した 時、雨 が 降り 出しました。\n" +
                        "(Just when I was about to leave the house, it started raining!)\n"),

                ContentSeed("HEADER", "～てみる vs. ～ようとする vs. ～ようにする\n"),
                ContentSeed("EXAMPLE", "納豆を食べてみました。\n" +
                        "(I tried eating natto)\n"),
                ContentSeed("TEXT", "When you use ～てみる, you’re doing an experiment or a sample just to see what happens.\n"),
                ContentSeed("EXAMPLE", "納豆 を 食べ ようとしました が、無理 で した。\n" +
                        "(I tried to eat natto, but it was impossible!)\n"),
                ContentSeed("TEXT", "But when you use ～ようとする, it is an attempt or \"about to” as you are putting effort in it but often failing.\n"),
                ContentSeed("EXAMPLE", "毎日 納豆 を 食べる ように しています。\n" +
                        "(I make an effort to eat natto every day.)\n"),
                ContentSeed("TEXT", "But when it comes to ～ようにする , you’re doing an habit effort that makes a consistent effort over time.\n")

            )
        ),
        TopicSeed(
            topicId = 143, themeId = 3, levId = 2, title = "Toss-Up Possibility", orderIndex = 43, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Imagine you're checking your bag five minutes before leaving for the airport and you looked our the window found the dark cloud, you think…\n"),
                ContentSeed("EXAMPLE", "“Perhaps, it’s about to rain.”\n"),
                ContentSeed("TEXT", "So you say…\n"),
                ContentSeed("EXAMPLE", "雨が降ります。\n" +
                        "(It will rain.)\n"),
                ContentSeed("TEXT", "You sound like a 100%-certain weather forecaster, what if you're only 30% to 50% sure? You want to leave room for doubt, hedge your guess, or soften a refusal politely?\n"),
                ContentSeed("TEXT", "When you aren't 100% sure, you're just making a 30% to 50% guess, use 〜かもしれない, or politely ～かもしれません...\n"),

                ContentSeed("HEADER", "Verbs + かもしれません\n"),
                ContentSeed("TEXT", "For the verb, you must use the plain form or dictionary form, for the Present tense or the Future Guess…\n"),
                ContentSeed("EXAMPLE", "午後から雨が降るかもしれません。\n" +
                        "(It might rain starting this afternoon.)\n"),
                ContentSeed("TEXT", "Or if it’s a negative statement…\n"),
                ContentSeed("EXAMPLE", "彼はパーティーに来ないかもしれません。\n" +
                        "(He might not come to the party.)\n"),
                ContentSeed("TEXT", "Or something that happened…\n"),
                ContentSeed("EXAMPLE", "もう空港に着いたかもしれません。\n" +
                        "(They might have arrived at the airport already.)\n"),

                ContentSeed("HEADER", "い-Adjectives \n"),
                ContentSeed("TEXT", "When it comes to い-Adjectives, keep the い + かもしれません...\n"),
                ContentSeed("EXAMPLE", "あの店は今日は忙しいかもしれません。\n" +
                        "(That shop might be busy today.)\n"),

                ContentSeed("HEADER", "Nouns & な-Adjectives\n"),
                ContentSeed("TEXT", "When it comes to nouns and  な-Adjectives, dropだ + かもしれません, for example the nouns…\n"),
                ContentSeed("EXAMPLE", "明日は雨かもしれません。\n" +
                        "(Tomorrow might be rain.)\n"),
                ContentSeed("TEXT", "And the な-Adjectives…\n"),
                ContentSeed("EXAMPLE", "その問題はちょっと大変かもしれません。\n" +
                        "(That problem might be a bit tough.)\n"),

                ContentSeed("HEADER", "～はずです\n"),
                ContentSeed("TEXT", "But what if you’re around 90% sure? Imagine your friend was supposed to take the 2:00 PM Shinkansen from Tokyo to Osaka, and it's now 4:45 PM. You know the ride takes 2 hours and 30 minutes, so you check your watch and say…\n"),
                ContentSeed("EXAMPLE", "友達はもう大阪に着いたかもしれません。\n" +
                        "(My friend should have arrived in Osaka already) \n"),
                ContentSeed("TEXT", "If you use ～かもしれません when you've literally done the math on the timetable, you sound way too doubtful, like…\n"),
                ContentSeed("EXAMPLE", "\"Well, maybe he arrived, maybe he got lost in space, who knows?\" \n"),
                ContentSeed("TEXT", "Think of はず as a Noun meaning \"logical expectation\". Because はず is a noun, anything attaching right before it follows Noun-modifying rules, just like 予定 and ため from earlier, for example…\n"),
                ContentSeed("EXAMPLE", "新幹線は2時間半かかるから、4時半に着くはずです。\n" +
                        "(Since the Shinkansen takes 2.5 hours, he should arrive at 4:30.)\n"),
                ContentSeed("TEXT", "But when it comes to adjectives…\n"),
                ContentSeed("EXAMPLE", "この店はいつも人気があるから、おいしいはずです。\n" +
                        "(Since this shop is always popular, it ought to be delicious.)\n"),
                ContentSeed("TEXT", "な-Adjectives…\n"),
                ContentSeed("EXAMPLE", "図書館だから、中は静かなはずです。\n" +
                        "(Since it's a library, it should be quiet inside.)\n"),
                ContentSeed("TEXT", "While nouns will need to be normalized using の...\n"),
                ContentSeed("EXAMPLE", "明日は日曜日だから、銀行は休みのはずです。\n" +
                        "(Since tomorrow is Sunday, the bank should be closed.)\n"),

                ContentSeed("HEADER", "Two Golden Rules\n"),
                ContentSeed("TEXT", "You can't just say 「明日雨が降るはずです」 out of thin air unless you just checked the weather radar or saw giant black clouds! Always pair はず with a reason or clue like ～から / ～ので...\n"),
                ContentSeed("EXAMPLE", "❌ 宝くじ（たからくじ）に当たるはずです。\n" +
                        "(I should win the lottery — no logical evidence!)\n" +
                        "\n" +
                        "✅ 昨日練習したから、今日は上手に弾けるはずです。\n" +
                        "(Since I practiced yesterday, I should be able to play well today.)\n"),
                ContentSeed("TEXT", "In English, \"should\" means both expectation and moral advice, but in  Japanese, ～はずです is ONLY for logical expectation, never for giving advice…\n"),
                ContentSeed("EXAMPLE", "❌ あなたはもっと勉強するはずです。\n"),
                ContentSeed("TEXT", "Sounds like \"I logically deduce that you will study\", NOT \"You ought to study\"\n"),
                ContentSeed("EXAMPLE", "✅ あなたはもっと勉強したほうがいいです。\n" +
                        "(You should study more)\n"),

                ContentSeed("HEADER", "～はずがありません\n"),
                ContentSeed("TEXT", "What if your certainty flips to 0% because the facts make it impossible? Just swap…\n"),
                ContentSeed("EXAMPLE", "です → がありません\n"),
                ContentSeed("TEXT", "For example…"),
                ContentSeed("EXAMPLE", "彼 は 日本 に 一度も 行った こと が ない から、日本語 が 話せる はずが ありません。\n" +
                        "(Since he has never been to Japan once, there's no way he can speak Japanese!)\n"),
                ContentSeed("TEXT", "It gives the context of like \"There's NO Way That's True!\" \n")

            )
        ),
        TopicSeed(
            topicId = 144, themeId = 3, levId = 2, title = "Logical Guess", orderIndex = 44, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Think of this, you step outside your front door in the morning and see wet pavement, dripping leaves, and puddles everywhere even though the sun is shining now, you didn't see it rain with your own eyes, and Mr. Tanaka hasn't told you…\n"),
                ContentSeed("EXAMPLE", "\"I caught a cold”\n"),
                ContentSeed("TEXT", "So you are playing detective, gathering clues with your senses like sight, sound, smell, touch and making a 70%–80% logical deduction…\n"),
                ContentSeed("EXAMPLE", "\"It seems like ~ / It looks like ~\"\n"),
                ContentSeed("TEXT", "To express sensory or evidence based conjectures, you can use ～ようです and twin ～みたいです.\n"),
                ContentSeed("TEXT", "Both mean \"it seems like / it appears that ~\" and both attach to Plain Form verbs and い-adjectives, but their glue changes for Nouns and な-adjectives…\n"),

                ContentSeed("HEADER", "～ようです\n"),
                ContentSeed("TEXT", "Think of よう as a Noun meaning \"appearance / state\", because it acts like a noun, it takes な and の, but when it comes to verb just keep it plain form...\n"),
                ContentSeed("EXAMPLE", "外が濡れているから、昨夜雨が降ったようです。\n" +
                        "(Since the outside is wet, it seems it rained last night.)\n"),
                ContentSeed("EXAMPLE", "このスープはちょっと辛いようです。\n" +
                        "(This soup seems a bit spicy.)\n"),
                ContentSeed("EXAMPLE", "田中さんは元気なようです。\n" +
                        "(Mr. Tanaka seems energetic/well.)\n"),

                ContentSeed("HEADER", "～みたいです"),
                ContentSeed("TEXT", "Think of みたい as a な-adjective sticker that slaps directly onto the Plain Form and DROPS だ for Nouns and な-adjectives, just like ～かもしれません...\n"),
                ContentSeed("EXAMPLE", "外が濡れているから、昨夜雨が降ったみたいです。\n" +
                        "(Since it’s wet outside, It seems it rained last night!)\n"),
                ContentSeed("EXAMPLE", "この料理はすごくおいしいみたいです。\n" +
                        "(This food seems really delicious!)\n"),
                ContentSeed("EXAMPLE", "田中さんは元気みたいです。\n" +
                        "(Ms, Tanaka seems well!)\n"),

                ContentSeed("HEADER", "～ようです vs ～みたいです vs ～そうです"),
                ContentSeed("TEXT", "The ～そうです that we learned earlier normally came from the pure first-glance visual…\n"),
                ContentSeed("EXAMPLE", "このケーキはおいしそうです。\n" +
                        "(This cake looks delicious!)\n"),
                ContentSeed("TEXT", "But for the ～ようです came from the sensory clues and reasoning, which connecting what you see, hear or smell…\n"),
                ContentSeed("EXAMPLE", "みんな並んでいるから、この店はおいしいようです。\n" +
                        "(Since everyone is lining up, this shop seems delicious.)\n"),
                ContentSeed("TEXT", "As for the ～みたいです also came from the sensory clues and reasoning, but it’s more casual than ～ようです, for example…\n"),
                ContentSeed("EXAMPLE", "みんな並んでいるから、この店はおいしいみたいです。\n" +
                        "(Everyone's lining up, so this shop seems delicious!)\n"),
                ContentSeed("TEXT", "～みたいです also doubles as \"like / just like a ~\" for similes…\n"),
                ContentSeed("EXAMPLE", "夢みたいです\n" +
                        "(It's like a dream!)\n" +
                        "\n" +
                        "or \n" +
                        "\n" +
                        "子どもみたいです \n" +
                        "(He acts like a child!)\n"),

                ContentSeed("HEADER", "In case you have no idea…\n"),
                ContentSeed("TEXT", "よう = 様(よう)\n"),
                ContentSeed("EXAMPLE", "Yes, in many grammar patterns, よう is written as 様 in kanji, you can understand 様 as the \"way,\" \"manner,\" \"appearance\" or \"state”\n")
            )
        ),
        TopicSeed(
            topicId = 145, themeId = 3, levId = 2, title = "Tone Expression II", orderIndex = 45, hasDailyWords = true,
            contents = listOf(
                ContentSeed("TEXT", "Remember these tone expressions you learned in N5?\n"),
                ContentSeed("EXAMPLE", "ね\n" +
                        "よ\n" +
                        "か\n" +
                        "よね\n"),
                ContentSeed("TEXT", "Now, we’ll be learning more advanced and more Japanese-like tone expression…\n"),

                ContentSeed("HEADER", "かな\n"),
                ContentSeed("TEXT", "Use かな when you are talking to yourself or wondering aloud without pressuring the other person for a strict answer, it gives a gentle and curious vibe like “I wonder…”…\n"),
                ContentSeed("EXAMPLE", "Plain Form (Drop だ) + かな\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "明日、雨が降るかな。\n" +
                        "(I wonder if it'll rain tomorrow...)\n"),

                ContentSeed("HEADER", "さ"),
                ContentSeed("TEXT", "さ is like a breezy, confident version of よ (\"Well, obviously / you know\"), it's also used mid-sentence like \"like...\" or \"you know...\" when telling a story…\n"),
                ContentSeed("EXAMPLE", "Plain Form (Keep だ) + さ\n"),
                ContentSeed("EXAMPLE", "そんなの、当たり前さ！\n" +
                        "(That's totally obvious!)\n"),
                ContentSeed("EXAMPLE", "大丈夫、きっとうまくいくさ。\n" +
                        "(Don't worry, it'll definitely go well.)\n"),

                ContentSeed("HEADER", "な"),
                ContentSeed("TEXT", "Think of な as the casual, heartfelt version of ね, you use it when you feel something strongly or when talking to yourself…\n"),
                ContentSeed("EXAMPLE", "Plain Form (Keep だ ) + な\n"),
                ContentSeed("TEXT", "Slightly masculine/casual when talking to others, but everyone uses なあ when sighing or wishing to themselves…\n"),
                ContentSeed("EXAMPLE", "日本へ行きたいな。\n" +
                        "(I really wanna go to Japan...)\n"),
                ContentSeed("EXAMPLE", "ここは本当に静かだなあ。\n" +
                        "(Wow, it's really quiet here...)\n"),

                ContentSeed("HEADER", "かしら\n"),
                ContentSeed("TEXT", "かしら means the exact same thing as かな (\"I wonder ~\"), just with a softer, classic feminine or gentle elder vibe. Yes Used mostly by women but in everyday modern speech, young women often use かな too…\n"),
                ContentSeed("EXAMPLE", "Plain Form (Drop だ) + かしら\n"),
                ContentSeed("TEXT", "For example…\n"),
                ContentSeed("EXAMPLE", "電車、間に合うかしら。\n" +
                        "(I wonder if we'll make it in time for the train...)\n"),

                ContentSeed("HEADER", "の\n"),
                ContentSeed("TEXT", "の is a superstar in daily Japanese! Depending on whether your tone rises or drops, it does two super useful functions, well it normally…\n"),
                ContentSeed("EXAMPLE", "Plain Form + の\n"),
                ContentSeed("TEXT", "But watch out for Nouns & な-adjectives, swap だ for な, like…\n"),
                ContentSeed("EXAMPLE", "学生なの？ \n" +
                        "(You’re a student?)\n" +
                        "\n" +
                        "暇なの？!\n" +
                        "(It’s a day off?!)\n"),

                ContentSeed("HEADER", "の - Raise your tone…\n"),
                ContentSeed("TEXT", "Sounds more friendly, making a curious question, which replaces か...\n"),
                ContentSeed("EXAMPLE", "もう食べたの？\n" +
                        " (You eat already?)\n"),

                ContentSeed("HEADER", "の - Drop your tone…\n"),
                ContentSeed("TEXT", "Sounds like a gentle explanation or telling reason, normally carries a soft feminine or childish vibe…\n"),
                ContentSeed("EXAMPLE", "頭が痛いの。\n" +
                        "(My head hurts)\n"),
            )
        ),
        TopicSeed(
            topicId = 146, themeId = 3, levId = 2, title = "Final Examination", orderIndex = 46, hasDailyWords = false,
            contents = listOf(
                ContentSeed("TEXT", "Congratulations completing the N4 topics, now let's test out your knowledge! All the best to you!!!")
            )
        )
    )
}
