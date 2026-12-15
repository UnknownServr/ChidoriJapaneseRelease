package com.example.ui.screens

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.ChatMessageEntity
import com.example.ui.components.AiBubbleWithBadge
import com.example.ui.components.AiSwirlBadge
import com.example.ui.components.ChidoriFloatingAskInput
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors

@Composable
fun AiChatScreen(
    messages: List<ChatMessageEntity>,
    isSending: Boolean,
    onMenuClick: () -> Unit,
    onSendMessage: (String) -> Unit,
    onClearChat: () -> Unit
) {
    val colors = LocalChidoriColors.current
    var input by remember { mutableStateOf("") }
    val listState = rememberLazyListState()

    LaunchedEffect(messages.size, isSending) {
        val target = (messages.size + if (isSending) 1 else 0) - 1
        if (target >= 0) {
            listState.animateScrollToItem(target)
        }
    }

    Scaffold(
        containerColor = MaterialTheme.colorScheme.background,
        topBar = {
            ChidoriTopAppBar(
                onMenuClick = onMenuClick,
                onClearChat = onClearChat
            )
        },
        bottomBar = {
            Box(
                modifier = Modifier
                    .fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                ChidoriFloatingAskInput(
                    value = input,
                    onValueChange = { input = it },
                    onSubmit = {
                        val query = input.trim()
                        if (query.isNotEmpty()) {
                            input = ""
                            onSendMessage(query)
                        }
                    },
                    enabled = !isSending,
                    modifier = Modifier
                        .padding(horizontal = 16.dp, vertical = 14.dp)
                        .widthIn(max = 620.dp)
                )
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp, vertical = 8.dp)
        ) {
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 620.dp)
                    .align(Alignment.Center),
                color = colors.cardGray.copy(alpha = 0.72f),
                shape = RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp, bottomStart = 18.dp, bottomEnd = 18.dp)
            ) {
                LazyColumn(
                    state = listState,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 16.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    if (messages.isEmpty()) {
                        item {
                            AiBubbleWithBadge(
                                text = "こんにちは！I'm Chidori, your Japanese study assistant. Ask me about Hiragana, Katakana, Kanji, grammar patterns, or verb conjugations!"
                            )
                        }
                    }

                    items(messages, key = { it.messageId }) { msg ->
                        if (msg.isUser) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                Surface(
                                    color = if (colors.isDark) Color(0xFF423939) else Color(0xFFDADADA),
                                    shape = RoundedCornerShape(
                                        topStart = 22.dp,
                                        topEnd = 4.dp,
                                        bottomStart = 22.dp,
                                        bottomEnd = 22.dp
                                    ),
                                    modifier = Modifier.widthIn(max = 300.dp)
                                ) {
                                    Text(
                                        text = msg.content,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        fontFamily = ChidoriRoundedFont,
                                        fontSize = 16.sp,
                                        lineHeight = 23.sp,
                                        modifier = Modifier.padding(horizontal = 18.dp, vertical = 12.dp)
                                    )
                                }
                            }
                        } else {
                            AiBubbleWithBadge(text = msg.content)
                        }
                    }

                    if (isSending) {
                        item {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                AiSwirlBadge(size = 34.dp)
                                Spacer(modifier = Modifier.width(10.dp))
                                Surface(
                                    color = ChidoriCrimson,
                                    shape = RoundedCornerShape(18.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        CircularProgressIndicator(
                                            color = Color.White,
                                            modifier = Modifier.size(16.dp),
                                            strokeWidth = 2.dp
                                        )
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(
                                            text = "Thinking...",
                                            color = Color.White,
                                            fontFamily = ChidoriRoundedFont,
                                            fontSize = 14.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                    item { Spacer(modifier = Modifier.height(16.dp)) }
                }
            }
        }
    }
}
