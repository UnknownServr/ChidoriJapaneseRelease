package com.example.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.PlayCircleOutline
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.TopicContentEntity
import com.example.data.local.WordBankEntity
import com.example.ui.components.FormattedMarkdownText
import com.example.ui.components.AiSwirlBadge
import com.example.ui.components.ChidoriBackButton
import com.example.ui.components.ChidoriFloatingAskInput
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors
import com.example.ui.viewmodel.LessonUiState
import com.example.util.ChidoriTextToSpeech
import com.example.util.ExternalSearchHelper

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScreen(
    state: LessonUiState,
    onBack: () -> Unit,
    onRefreshDailyWords: () -> Unit,
    onOpenWordBank: () -> Unit,
    onSelectWord: (Int) -> Unit,
    onTakeQuiz: () -> Unit,
    onAskAi: (String) -> Unit,
    onDismissInlineAi: () -> Unit
) {
    val context = LocalContext.current
    val colors = LocalChidoriColors.current
    var askInput by remember { mutableStateOf("") }
    var selectedTextForLookup by remember { mutableStateOf<String?>(null) }
    var editableLookupTerm by remember { mutableStateOf("") }

    val tts = remember { ChidoriTextToSpeech(context) }
    DisposableEffect(Unit) {
        onDispose {
            tts.shutdown()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Column(modifier = Modifier.fillMaxSize()) {
            Spacer(modifier = Modifier.height(6.dp))
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                ChidoriBackButton(onClick = onBack)
                Spacer(modifier = Modifier.weight(1f))
                Text(
                    text = "Highlight or long-press any word for options",
                    color = colors.mutedText,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 11.sp
                )
            }

            if (state.isLoading || state.topic == null) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator(color = ChidoriCrimson)
                }
            } else {
                SelectionContainer {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(horizontal = 24.dp)
                            .widthIn(max = 620.dp)
                            .align(Alignment.CenterHorizontally)
                    ) {
                        Text(
                            text = state.topic.topicTitle,
                            color = ChidoriCrimson,
                            fontFamily = ChidoriRoundedFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 26.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        val topicId = state.topic.topicId
                        state.contents.forEach { block ->
                            val showAudio = when {
                                block.contentType != "HEADER" -> false
                                topicId in 2..11 -> true
                                topicId == 12 -> block.textContent.trim() == "ん"
                                else -> false
                            }

                            LessonContentBlock(
                                block = block,
                                isGojuunRowTopic = showAudio,
                                onSpeak = { tts.speak(it) },
                                onLookupClick = { snippet ->
                                    val defaultPhrase = extractHighlightCandidate(snippet)
                                    editableLookupTerm = defaultPhrase
                                    selectedTextForLookup = snippet
                                }
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                        }

                        if (state.topic.hasDailyWords) {
                            Spacer(modifier = Modifier.height(8.dp))
                            DailyWordCard(
                                words = state.dailyWords,
                                isLoading = state.isDailyWordsLoading,
                                onRefresh = onRefreshDailyWords,
                                onWordClick = onSelectWord,
                                onViewWordBank = onOpenWordBank
                            )
                            Spacer(modifier = Modifier.height(20.dp))
                        }

                        Text(
                            text = "Well, that’s all for the topic, let’s test your understanding?",
                            color = MaterialTheme.colorScheme.onBackground,
                            fontFamily = ChidoriHandFont,
                            fontSize = 21.sp,
                            lineHeight = 28.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        ChidoriPrimaryButton(
                            text = "TAKE QUIZ",
                            onClick = onTakeQuiz,
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 16.dp)
                                .testTag("lesson_take_quiz")
                        )

                        Spacer(modifier = Modifier.height(110.dp))
                    }
                }
            }
        }

        // Inline Floating AI Bubble Card (matches Topic_Screen_7613a87c.png)
        if (state.inlineAiQuery != null) {
            Box(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(start = 20.dp, end = 20.dp, bottom = 92.dp)
                    .widthIn(max = 580.dp)
            ) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 18.dp)
                        .shadow(8.dp, RoundedCornerShape(22.dp)),
                    color = ChidoriCrimson,
                    shape = RoundedCornerShape(22.dp)
                ) {
                    Column(
                        modifier = Modifier.padding(start = 20.dp, end = 16.dp, top = 22.dp, bottom = 18.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = state.inlineAiQuery,
                                color = Color.White.copy(alpha = 0.85f),
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 12.sp,
                                maxLines = 1,
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = onDismissInlineAi,
                                modifier = Modifier.size(32.dp).testTag("dismiss_inline_ai")
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Close,
                                    contentDescription = "Close AI explanation",
                                    tint = Color.White,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        if (state.isInlineAiLoading) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                CircularProgressIndicator(
                                    color = Color.White,
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Chidori is thinking...",
                                    color = Color.White,
                                    fontFamily = ChidoriRoundedFont,
                                    fontSize = 14.sp
                                )
                            }
                        } else {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .heightIn(max = 280.dp)
                                    .verticalScroll(rememberScrollState())
                            ) {
                                FormattedMarkdownText(
                                    text = state.inlineAiResponse.orEmpty(),
                                    color = Color.White
                                )
                            }
                        }
                    }
                }
                AiSwirlBadge(
                    size = 40.dp,
                    modifier = Modifier.align(Alignment.TopStart)
                )
            }
        }

        // Floating "Ask me anything" bottom capsule
        ChidoriFloatingAskInput(
            value = askInput,
            onValueChange = { askInput = it },
            onSubmit = {
                val query = askInput.trim()
                if (query.isNotEmpty()) {
                    askInput = ""
                    onAskAi(query)
                }
            },
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(horizontal = 18.dp, vertical = 14.dp)
                .widthIn(max = 580.dp)
        )
    }

    // Highlight / Lookup Popup Option Panel (matching user reference image)
    if (selectedTextForLookup != null) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.25f))
                .clickable(
                    indication = null,
                    interactionSource = remember { MutableInteractionSource() }
                ) { selectedTextForLookup = null },
            contentAlignment = Alignment.Center
        ) {
            Surface(
                modifier = Modifier
                    .padding(horizontal = 24.dp)
                    .widthIn(max = 165.dp)
                    .shadow(12.dp, RoundedCornerShape(14.dp))
                    .border(1.dp, Color.LightGray.copy(alpha = 0.4f), RoundedCornerShape(14.dp)),
                color = Color.White,
                shape = RoundedCornerShape(14.dp)
            ) {
                Column(
                    modifier = Modifier.padding(vertical = 4.dp, horizontal = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    LookupMenuRow(
                        label = "Listen Audio",
                        icon = Icons.Default.VolumeUp,
                        textColor = ChidoriCrimson,
                        onClick = {
                            val term = editableLookupTerm.trim()
                            selectedTextForLookup = null
                            if (term.isNotEmpty()) {
                                tts.speak(term)
                            }
                        }
                    )
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
                    LookupMenuRow(
                        label = "Ask Google",
                        icon = Icons.Default.Search,
                        textColor = ChidoriCrimson,
                        onClick = {
                            ExternalSearchHelper.openGoogleSearch(context, editableLookupTerm)
                            selectedTextForLookup = null
                        }
                    )
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
                    LookupMenuRow(
                        label = "Ask YouTube",
                        icon = Icons.Default.PlayCircleOutline,
                        textColor = ChidoriCrimson,
                        onClick = {
                            ExternalSearchHelper.openYouTubeSearch(context, editableLookupTerm)
                            selectedTextForLookup = null
                        }
                    )
                    HorizontalDivider(color = Color.LightGray.copy(alpha = 0.4f), thickness = 1.dp)
                    LookupMenuRow(
                        label = "Ask AI",
                        icon = Icons.Default.AutoAwesome,
                        textColor = ChidoriCrimson,
                        onClick = {
                            val term = editableLookupTerm.trim()
                            selectedTextForLookup = null
                            if (term.isNotEmpty()) {
                                onAskAi("Explain \"$term\" in Japanese grammar and meaning.")
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonContentBlock(
    block: TopicContentEntity,
    isGojuunRowTopic: Boolean,
    onSpeak: (String) -> Unit,
    onLookupClick: (String) -> Unit
) {
    val colors = LocalChidoriColors.current
    when (block.contentType) {
        "HEADER" -> {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .pointerInput(block.textContent) {
                        detectTapGestures(onLongPress = { onLookupClick(block.textContent) })
                    }
                    .padding(top = 12.dp, bottom = 4.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = block.textContent,
                    color = ChidoriCrimson,
                    fontFamily = ChidoriRoundedFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 21.sp,
                    textAlign = TextAlign.Start,
                    modifier = Modifier.weight(1f)
                )
                if (isGojuunRowTopic) {
                    IconButton(
                        onClick = { onSpeak(block.textContent) },
                        modifier = Modifier.size(36.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Pronounce audio",
                            tint = ChidoriCrimson,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
        }
        "EXAMPLE" -> {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .pointerInput(block.textContent) {
                        detectTapGestures(onLongPress = { onLookupClick(block.textContent) })
                    }
                    .clip(RoundedCornerShape(16.dp)),
                color = colors.cardGray,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(horizontal = 18.dp, vertical = 14.dp)) {
                    block.textContent.lines().forEachIndexed { idx, line ->
                        if (idx > 0) Spacer(modifier = Modifier.height(6.dp))
                        ExampleLineContent(line)
                    }
                }
            }
        }
        "TABLE_TABS" -> {
            val tabs = remember(block.textContent) { parseTableTabs(block.textContent) }
            var selectedTabIndex by remember { mutableIntStateOf(0) }

            if (tabs.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(18.dp)),
                    color = colors.cardGray,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            tabs.forEachIndexed { index, tab ->
                                val isSelected = index == selectedTabIndex
                                Surface(
                                    modifier = Modifier
                                        .clip(RoundedCornerShape(12.dp))
                                        .clickable { selectedTabIndex = index },
                                    color = if (isSelected) ChidoriCrimson else MaterialTheme.colorScheme.surface,
                                    shape = RoundedCornerShape(12.dp)
                                ) {
                                    Text(
                                        text = tab.title,
                                        color = if (isSelected) Color.White else MaterialTheme.colorScheme.onSurface,
                                        fontFamily = ChidoriRoundedFont,
                                        fontSize = 13.sp,
                                        fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Medium,
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        val activeTab = tabs.getOrNull(selectedTabIndex)
                        if (activeTab != null) {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                activeTab.rows.forEach { row ->
                                    val parts = row.split("\t")
                                    if (parts.size >= 2) {
                                        Row(
                                            modifier = Modifier.fillMaxWidth(),
                                            horizontalArrangement = Arrangement.SpaceBetween,
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text(
                                                text = parts[0],
                                                color = ChidoriCrimson,
                                                fontFamily = ChidoriRoundedFont,
                                                fontSize = 15.sp,
                                                fontWeight = FontWeight.Bold,
                                                modifier = Modifier.weight(1f)
                                            )
                                            Spacer(modifier = Modifier.width(12.dp))
                                            Text(
                                                text = parts.drop(1).joinToString(" | "),
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontFamily = ChidoriRoundedFont,
                                                fontSize = 15.sp,
                                                textAlign = TextAlign.End,
                                                modifier = Modifier.weight(1.3f)
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = row,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            fontFamily = ChidoriRoundedFont,
                                            fontSize = 15.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        else -> {
            Text(
                text = block.textContent,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriRoundedFont,
                fontSize = 16.sp,
                lineHeight = 25.sp,
                textAlign = TextAlign.Justify,
                modifier = Modifier
                    .fillMaxWidth()
                    .pointerInput(block.textContent) {
                        detectTapGestures(onLongPress = { onLookupClick(block.textContent) })
                    }
                    .padding(vertical = 4.dp)
            )
        }
    }
}

@Composable
private fun ExampleLineContent(line: String) {
    val cleanLine = line.trim()
        .removePrefix("-")
        .removePrefix("•")
        .removePrefix("●")
        .trim()
    if (cleanLine.isEmpty()) return

    val tabParts = cleanLine.split("\t")
    if (tabParts.size == 2) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = tabParts[0].trim(),
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = tabParts[1].trim(),
                color = MaterialTheme.colorScheme.onSurface,
                fontFamily = ChidoriRoundedFont,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
        }
    } else if (tabParts.size >= 3) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = tabParts[0].trim(),
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
            Text(
                text = tabParts[1].trim(),
                color = MaterialTheme.colorScheme.onSurface,
                fontFamily = ChidoriRoundedFont,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(0.6f)
            )
            Text(
                text = tabParts.drop(2).joinToString(" ").trim(),
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.weight(1f)
            )
        }
    } else if (cleanLine.contains("-->") || cleanLine.contains("->") || cleanLine.contains("→")) {
        val delim = if (cleanLine.contains("-->")) "-->" else if (cleanLine.contains("->")) "->" else "→"
        val parts = cleanLine.split(delim, limit = 2)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = parts[0].trim(),
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = delim,
                color = MaterialTheme.colorScheme.onSurface,
                fontFamily = ChidoriRoundedFont,
                fontSize = 15.sp,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = parts.getOrNull(1)?.trim().orEmpty(),
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp,
                textAlign = TextAlign.Center
            )
        }
    } else {
        val hasJp = cleanLine.any { it in '\u3040'..'\u309F' || it in '\u30A0'..'\u30FF' || it in '\u4E00'..'\u9FFF' }
        Text(
            text = cleanLine,
            color = if (hasJp) ChidoriCrimson else MaterialTheme.colorScheme.onSurface,
            fontFamily = ChidoriRoundedFont,
            fontWeight = if (hasJp) FontWeight.Medium else FontWeight.Normal,
            fontSize = 16.sp,
            lineHeight = 24.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth()
        )
    }
}


@Composable
private fun DailyWordCard(
    words: List<WordBankEntity>,
    isLoading: Boolean,
    onRefresh: () -> Unit,
    onWordClick: (Int) -> Unit,
    onViewWordBank: () -> Unit
) {
    val colors = LocalChidoriColors.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colors.pinkContainer,
        shape = RoundedCornerShape(18.dp),
        shadowElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "DAILY WORD",
                    color = ChidoriCrimson,
                    fontFamily = ChidoriHandFont,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold
                )
                IconButton(
                    onClick = onRefresh,
                    enabled = !isLoading,
                    modifier = Modifier.size(48.dp).testTag("refresh_daily_words")
                ) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Generate fresh Daily Words",
                        tint = ChidoriCrimson
                    )
                }
            }

            HorizontalDivider(color = ChidoriCrimson, thickness = 1.5.dp)
            Spacer(modifier = Modifier.height(8.dp))

            Row(modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp)) {
                Text("Word", color = ChidoriCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1.1f))
                Text("Romanji", color = ChidoriCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1f))
                Text("Meaning", color = ChidoriCrimson, fontWeight = FontWeight.Bold, fontSize = 13.sp, modifier = Modifier.weight(1.2f))
            }

            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxWidth().padding(vertical = 20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = ChidoriCrimson, modifier = Modifier.size(28.dp))
                }
            } else if (words.isEmpty()) {
                Text(
                    text = "Tap refresh to generate 5 vocabulary words for this lesson.",
                    color = MaterialTheme.colorScheme.onSurface,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            } else {
                words.forEach { word ->
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 3.dp)
                            .clip(RoundedCornerShape(10.dp))
                            .clickable { onWordClick(word.wordId) }
                            .testTag("daily_word_row_${word.wordId}"),
                        color = Color.White.copy(alpha = 0.85f),
                        shape = RoundedCornerShape(10.dp)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = word.dictionaryForm,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                modifier = Modifier.weight(1.1f)
                            )
                            Text(
                                text = word.romanized,
                                color = Color(0xFF333333),
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 13.sp,
                                modifier = Modifier.weight(1f)
                            )
                            Text(
                                text = word.translation,
                                color = Color(0xFF333333),
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 13.sp,
                                modifier = Modifier.weight(1.2f)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = onViewWordBank,
                colors = ButtonDefaults.buttonColors(containerColor = ChidoriCrimson, contentColor = Color.White),
                shape = RoundedCornerShape(14.dp),
                modifier = Modifier.fillMaxWidth().height(48.dp).testTag("view_word_bank_from_lesson")
            ) {
                Text("VIEW WORD BANK", fontFamily = ChidoriHandFont, fontSize = 17.sp)
            }
        }
    }
}

@Composable
private fun LookupMenuRow(
    label: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    textColor: Color = ChidoriCrimson,
    onClick: () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(8.dp))
            .clickable(onClick = onClick)
            .padding(vertical = 6.dp, horizontal = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Icon(
            imageVector = icon,
            contentDescription = label,
            tint = textColor,
            modifier = Modifier.size(18.dp)
        )
        Spacer(modifier = Modifier.width(10.dp))
        Text(
            text = label,
            color = textColor,
            fontFamily = ChidoriHandFont,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

private data class TableTabData(
    val title: String,
    val rows: List<String>
)

private fun parseTableTabs(rawText: String): List<TableTabData> {
    val sections = rawText.split("[TAB]").filter { it.isNotBlank() }
    return sections.map { sec ->
        val lines = sec.trim().lines().filter { it.isNotBlank() }
        val title = lines.firstOrNull().orEmpty()
        val rows = if (lines.size > 1) lines.drop(1) else emptyList()
        TableTabData(title = title, rows = rows)
    }
}

private fun extractHighlightCandidate(snippet: String): String {
    val jpRegex = Regex("[\\u3040-\\u30FF\\u4E00-\\u9FFFー〜]+")
    val match = jpRegex.find(snippet)
    return match?.value ?: snippet.lines().firstOrNull()?.take(36)?.trim().orEmpty()
}
