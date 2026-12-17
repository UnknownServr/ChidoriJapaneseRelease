package com.example.ui.screens

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.components.FormattedMarkdownText
import com.example.ui.components.calculateWordCount
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors
import com.example.ui.viewmodel.WritingSessionState

@Composable
fun WritingScreen(
    state: WritingSessionState,
    onMenuClick: () -> Unit,
    onTextChange: (String) -> Unit,
    onSubmit: () -> Unit,
    onRefreshTopic: () -> Unit
) {
    val colors = LocalChidoriColors.current
    val scrollState = rememberScrollState()
    val wordCount = calculateWordCount(state.text)

    val containerBgColor = if (colors.isDark) Color(0xFF2D2525) else Color(0xFFD8D8D8)
    val containerBorderColor = if (colors.isDark) Color(0xFF4A4444) else Color(0xFFB0B0B0)

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            ChidoriTopAppBar(onMenuClick = onMenuClick)
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .verticalScroll(scrollState)
                    .padding(horizontal = 24.dp, vertical = 12.dp)
                    .widthIn(max = 620.dp),
                horizontalAlignment = Alignment.Start
            ) {
                Text(
                    text = "You may practice building sentence and Japanese writing skills here, AI will check if it's correct, today's question is...",
                    color = colors.mutedText,
                    fontFamily = ChidoriHandFont,
                    fontSize = 15.sp,
                    lineHeight = 20.sp
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Topic & Text Input Card (Grey box with darker grey outline)
                Surface(
                    modifier = Modifier
                        .fillMaxWidth()
                        .border(2.dp, containerBorderColor, RoundedCornerShape(16.dp)),
                    shape = RoundedCornerShape(16.dp),
                    color = containerBgColor
                ) {
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(12.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = if (state.isTopicLoading) "Generating topic..." else state.writingTopic,
                                color = MaterialTheme.colorScheme.onSurface,
                                fontFamily = ChidoriHandFont,
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier
                                    .weight(1f)
                                    .padding(vertical = 4.dp),
                                textAlign = TextAlign.Center
                            )
                            IconButton(
                                onClick = onRefreshTopic,
                                enabled = !state.isTopicLoading,
                                modifier = Modifier.size(32.dp)
                            ) {
                                if (state.isTopicLoading) {
                                    CircularProgressIndicator(
                                        color = ChidoriCrimson,
                                        modifier = Modifier.size(18.dp),
                                        strokeWidth = 2.dp
                                    )
                                } else {
                                    Icon(
                                        imageVector = Icons.Default.Refresh,
                                        contentDescription = "New Topic",
                                        tint = ChidoriCrimson,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Box(
                                modifier = Modifier
                                    .fillMaxSize()
                                    .padding(14.dp)
                            ) {
                                if (state.text.isEmpty()) {
                                    Text(
                                        text = "Type Anything... \"私は学生です。\"",
                                        color = ChidoriCoral.copy(alpha = 0.6f),
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 18.sp
                                    )
                                }
                                BasicTextField(
                                    value = state.text,
                                    onValueChange = onTextChange,
                                    enabled = !state.isLoading,
                                    textStyle = TextStyle(
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontFamily = ChidoriRoundedFont,
                                        fontSize = 18.sp,
                                        lineHeight = 26.sp
                                    ),
                                    cursorBrush = SolidColor(ChidoriCrimson),
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .testTag("writing_input_field")
                                )
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(6.dp))

                Text(
                    text = "$wordCount words",
                    color = colors.mutedText,
                    fontFamily = ChidoriHandFont,
                    fontSize = 13.sp,
                    modifier = Modifier.align(Alignment.End)
                )

                Spacer(modifier = Modifier.height(16.dp))

                ChidoriPrimaryButton(
                    text = if (state.isLoading) "Checking..." else "Check For Me",
                    onClick = onSubmit,
                    enabled = !state.isLoading && state.text.isNotBlank(),
                    modifier = Modifier.fillMaxWidth()
                )

                if (state.isLoading || state.feedback != null || state.error != null) {
                    Spacer(modifier = Modifier.height(24.dp))

                    Text(
                        text = "This is the feedback from AI...",
                        color = colors.mutedText,
                        fontFamily = ChidoriHandFont,
                        fontSize = 15.sp
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // AI Response Card (Grey box with darker grey outline matching top card)
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .border(2.dp, containerBorderColor, RoundedCornerShape(16.dp)),
                        shape = RoundedCornerShape(16.dp),
                        color = containerBgColor
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(12.dp)
                        ) {
                            Surface(
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(12.dp),
                                color = MaterialTheme.colorScheme.surface
                            ) {
                                when {
                                    state.isLoading -> {
                                        Column(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(20.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            CircularProgressIndicator(color = ChidoriCrimson)
                                            Spacer(modifier = Modifier.height(16.dp))
                                            Text(
                                                text = "Analyzing your writing with Chidori AI...\n(Retrying automatically, timeout 30s)",
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontFamily = ChidoriHandFont,
                                                fontSize = 16.sp,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                    state.error != null -> {
                                        Text(
                                            text = state.error,
                                            color = MaterialTheme.colorScheme.error,
                                            fontFamily = ChidoriRoundedFont,
                                            fontSize = 15.sp,
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                    state.feedback != null -> {
                                        FormattedMarkdownText(
                                            text = state.feedback,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(16.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}
