package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.selection.SelectionContainer
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import com.example.util.DeveloperConfig
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ProgressEntity
import com.example.data.local.WordBankEntity
import com.example.ui.components.ChidoriBackButton
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors
import com.example.util.ExternalSearchHelper

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun WordBankScreen(
    words: List<WordBankEntity>,
    progressList: List<ProgressEntity>,
    onMenuClick: () -> Unit,
    onSelectWord: (Int) -> Unit,
    onTestMe: () -> Unit
) {
    val colors = LocalChidoriColors.current
    var query by remember { mutableStateOf("") }

    val filtered = remember(words, query) {
        val q = query.trim().lowercase()
        if (q.isEmpty()) words
        else words.filter {
            it.dictionaryForm.lowercase().contains(q) ||
                it.translation.lowercase().contains(q) ||
                it.romanized.lowercase().contains(q)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        ChidoriTopAppBar(onMenuClick = onMenuClick)

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 24.dp)
                .widthIn(max = 580.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Spacer(modifier = Modifier.height(10.dp))

            // Crimson-outlined Search Bar
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
                    .border(3.dp, ChidoriCrimson, RoundedCornerShape(25.dp)),
                shape = RoundedCornerShape(25.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(modifier = Modifier.weight(1f)) {
                        if (query.isEmpty()) {
                            Text(
                                text = "Search...",
                                color = ChidoriCrimson.copy(alpha = 0.55f),
                                fontFamily = ChidoriHandFont,
                                fontSize = 19.sp
                            )
                        }
                        BasicTextField(
                            value = query,
                            onValueChange = { query = it },
                            singleLine = true,
                            textStyle = TextStyle(
                                color = MaterialTheme.colorScheme.onSurface,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 16.sp
                            ),
                            cursorBrush = SolidColor(ChidoriCrimson),
                            modifier = Modifier.fillMaxWidth().testTag("word_bank_search")
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search vocabulary",
                        tint = ChidoriCrimson,
                        modifier = Modifier.size(26.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            val levelSections = listOf(1 to "N5言葉", 2 to "N4言葉", 3 to "N3言葉")
            levelSections.forEach { (levId, title) ->
                val isUnlocked = if (!DeveloperConfig.alllock) true else (progressList.find { it.levId == levId }?.isUnlocked ?: (levId == 1))
                val levelWords = filtered.filter { it.levId == levId }

                if (!isUnlocked) {
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp),
                        color = colors.lockedSurface,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = title,
                                color = Color.White,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 20.sp
                            )
                            Icon(
                                imageVector = Icons.Outlined.Lock,
                                contentDescription = "$title locked",
                                tint = Color.White
                            )
                        }
                    }
                } else {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = colors.pinkContainer,
                        shape = RoundedCornerShape(16.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = title,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 21.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            HorizontalDivider(color = ChidoriCrimson, thickness = 2.dp)
                            Spacer(modifier = Modifier.height(12.dp))

                            if (levelWords.isEmpty()) {
                                Text(
                                    text = "No matching words saved yet.",
                                    color = ChidoriCrimson.copy(alpha = 0.7f),
                                    fontFamily = ChidoriRoundedFont,
                                    fontSize = 14.sp
                                )
                            } else {
                                FlowRow(
                                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                                    verticalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    levelWords.forEach { word ->
                                        Surface(
                                            modifier = Modifier
                                                .clip(RoundedCornerShape(14.dp))
                                                .clickable { onSelectWord(word.wordId) }
                                                .testTag("word_chip_${word.wordId}"),
                                            color = ChidoriCrimson,
                                            shape = RoundedCornerShape(14.dp)
                                        ) {
                                            Text(
                                                text = word.dictionaryForm,
                                                color = Color.White,
                                                fontFamily = ChidoriRoundedFont,
                                                fontSize = 15.sp,
                                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                Spacer(modifier = Modifier.height(14.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            ChidoriPrimaryButton(
                text = "Test Me",
                onClick = onTestMe,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun WordDetailScreen(
    word: WordBankEntity?,
    onBack: () -> Unit,
    onDelete: (Int) -> Unit,
    onAskAiForWord: (String) -> Unit
) {
    val colors = LocalChidoriColors.current
    val context = LocalContext.current
    var showDeleteConfirm by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            ChidoriBackButton(onClick = onBack)
            if (word != null) {
                IconButton(
                    onClick = { showDeleteConfirm = true },
                    modifier = Modifier.size(48.dp).testTag("delete_word_button")
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Delete word",
                        tint = ChidoriCrimson,
                        modifier = Modifier.size(28.dp)
                    )
                }
            }
        }

        if (word == null) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Text("Word not found.", fontFamily = ChidoriRoundedFont)
            }
            return
        }

        SelectionContainer {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .widthIn(max = 580.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.cardGray,
                    shape = RoundedCornerShape(18.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp)) {
                        Text(
                            text = word.dictionaryForm,
                            color = ChidoriCrimson,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 28.sp,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Translation", fontFamily = ChidoriHandFont, fontSize = 20.sp)
                            Text(
                                word.translation,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 17.sp
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text("Romanized", fontFamily = ChidoriHandFont, fontSize = 20.sp)
                            Text(
                                word.romanized,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 17.sp
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Text("Meaning", fontFamily = ChidoriHandFont, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = word.meaning,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 15.sp,
                                lineHeight = 22.sp,
                                modifier = Modifier.padding(14.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(14.dp))
                        Text("Example", fontFamily = ChidoriHandFont, fontSize = 20.sp)
                        Spacer(modifier = Modifier.height(6.dp))
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text(
                                text = word.example,
                                color = ChidoriCrimson,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 16.sp,
                                textAlign = TextAlign.Center,
                                lineHeight = 24.sp,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceEvenly
                        ) {
                            TextButton(onClick = { ExternalSearchHelper.openGoogleSearch(context, word.dictionaryForm) }) {
                                Text("Ask Google", color = ChidoriCrimson, fontFamily = ChidoriRoundedFont)
                            }
                            TextButton(onClick = { ExternalSearchHelper.openYouTubeSearch(context, word.dictionaryForm) }) {
                                Text("Ask YouTube", color = ChidoriCrimson, fontFamily = ChidoriRoundedFont)
                            }
                            TextButton(onClick = { onAskAiForWord("Explain the word 「${word.dictionaryForm}」 (${word.romanized}) with usage examples.") }) {
                                Text("Ask AI", color = ChidoriCrimson, fontFamily = ChidoriRoundedFont, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }

                // Conjugation "Different Forms" card (for Verbs / Adjectives with non-None values)
                val forms = listOf(
                    "て-Form" to word.teForm,
                    "Adverbial" to word.adverbial,
                    "Polite Form" to word.politeForm,
                    "Potential Form" to word.potentialForm,
                    "Negation Form" to word.negationForm,
                    "Potential Negation" to word.potentialNegationForm,
                    "Past Tense" to word.pastTense,
                    "Past Negation" to word.negationPt
                ).filter { it.second.isNotBlank() && !it.second.equals("None", ignoreCase = true) }

                if (forms.isNotEmpty()) {
                    Spacer(modifier = Modifier.height(20.dp))
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        color = colors.cardGray,
                        shape = RoundedCornerShape(18.dp)
                    ) {
                        Column(modifier = Modifier.padding(20.dp)) {
                            Text(
                                text = "Different Forms",
                                color = ChidoriCrimson,
                                fontFamily = ChidoriHandFont,
                                fontSize = 26.sp
                            )
                            Spacer(modifier = Modifier.height(12.dp))
                            forms.forEach { (label, formValue) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 5.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = label,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 18.sp,
                                        modifier = Modifier.weight(1f)
                                    )
                                    Surface(
                                        modifier = Modifier.weight(1.25f),
                                        color = MaterialTheme.colorScheme.surface,
                                        shape = RoundedCornerShape(10.dp)
                                    ) {
                                        Text(
                                            text = formValue,
                                            color = ChidoriCrimson,
                                            fontFamily = ChidoriRoundedFont,
                                            fontSize = 15.sp,
                                            textAlign = TextAlign.End,
                                            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(28.dp))
            }
        }
    }

    if (showDeleteConfirm && word != null) {
        AlertDialog(
            onDismissRequest = { showDeleteConfirm = false },
            title = { Text("Delete Word?", fontFamily = ChidoriHandFont, color = ChidoriCrimson) },
            text = { Text("Remove 「${word.dictionaryForm}」 from your Word Bank?", fontFamily = ChidoriRoundedFont) },
            confirmButton = {
                TextButton(
                    onClick = {
                        showDeleteConfirm = false
                        onDelete(word.wordId)
                    },
                    modifier = Modifier.testTag("confirm_delete_word")
                ) {
                    Text("Delete", color = ChidoriCrimson, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteConfirm = false }) {
                    Text("Cancel")
                }
            }
        )
    }
}
