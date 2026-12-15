package com.example.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.outlined.Lock
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import com.example.util.DeveloperConfig
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.local.LevelEntity
import com.example.data.local.ProgressEntity
import com.example.data.local.TopicEntity
import com.example.ui.components.ChidoriBackButton
import com.example.ui.components.ChidoriProgressBar
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.components.ShimenawaEmblem
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors

@Composable
fun HomeScreen(
    activeLevelId: Int,
    levels: List<LevelEntity>,
    progressList: List<ProgressEntity>,
    onMenuClick: () -> Unit,
    onSelectLevel: (Int) -> Unit
) {
    val activeProgress = progressList.find { it.levId == activeLevelId }?.progressPercentage ?: 0.0
    val activeShortCode = when (activeLevelId) {
        2 -> "N4"
        3 -> "N3"
        else -> "N5"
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
                .padding(horizontal = 32.dp)
                .widthIn(max = 560.dp)
                .align(Alignment.CenterHorizontally),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            ShimenawaEmblem(levelLabel = activeShortCode, size = 210.dp)

            Spacer(modifier = Modifier.height(14.dp))

            ChidoriProgressBar(percentage = activeProgress)

            Spacer(modifier = Modifier.height(30.dp))

            val displayLevels = if (levels.isNotEmpty()) {
                levels
            } else {
                listOf(LevelEntity(1, "JLPT N5"), LevelEntity(2, "JLPT N4"), LevelEntity(3, "JLPT N3"))
            }

            displayLevels.forEach { level ->
                val isUnlocked = if (!DeveloperConfig.alllock) true else (progressList.find { it.levId == level.levId }?.isUnlocked
                    ?: (level.levId == 1))
                LevelCardButton(
                    levelName = level.levName,
                    isUnlocked = isUnlocked,
                    onClick = { if (isUnlocked) onSelectLevel(level.levId) },
                    modifier = Modifier.testTag("level_card_${level.levId}")
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }
}

@Composable
private fun LevelCardButton(
    levelName: String,
    isUnlocked: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val colors = LocalChidoriColors.current
    val bgColor = if (isUnlocked) ChidoriCoral else colors.lockedSurface

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(72.dp)
            .shadow(if (isUnlocked) 5.dp else 2.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = isUnlocked, onClick = onClick),
        color = bgColor,
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 24.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = levelName,
                color = Color.White,
                fontFamily = ChidoriRoundedFont,
                fontSize = 26.sp,
                fontWeight = FontWeight.Normal
            )
            Icon(
                imageVector = if (isUnlocked) Icons.AutoMirrored.Filled.ArrowForward else Icons.Outlined.Lock,
                contentDescription = if (isUnlocked) "Open $levelName" else "$levelName locked",
                tint = Color.White,
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Composable
fun TopicListScreen(
    levId: Int,
    levelName: String,
    progressPercentage: Double,
    topics: List<TopicEntity>,
    onBack: () -> Unit,
    onSelectTopic: (TopicEntity) -> Unit
) {
    val shortLevel = when (levId) {
        2 -> "N4"
        3 -> "N3"
        else -> "N5"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp)
    ) {
        Spacer(modifier = Modifier.height(8.dp))
        ChidoriBackButton(onClick = onBack)

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            ShimenawaEmblem(levelLabel = shortLevel, size = 78.dp)
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = levelName,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 22.sp
                )
                Spacer(modifier = Modifier.height(6.dp))
                ChidoriProgressBar(percentage = progressPercentage)
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp)
                .align(Alignment.CenterHorizontally),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(topics, key = { it.topicId }) { topic ->
                val topicUnlocked = if (!DeveloperConfig.alllock) true else topic.isUnlocked
                TopicRowCard(
                    topic = topic.copy(isUnlocked = topicUnlocked),
                    onClick = { if (topicUnlocked) onSelectTopic(topic) }
                )
            }
            item { Spacer(modifier = Modifier.height(24.dp)) }
        }
    }
}

@Composable
private fun TopicRowCard(
    topic: TopicEntity,
    onClick: () -> Unit
) {
    val colors = LocalChidoriColors.current
    val bgColor = if (topic.isUnlocked) ChidoriCoral else colors.lockedSurface

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .height(64.dp)
            .shadow(if (topic.isUnlocked) 4.dp else 1.dp, RoundedCornerShape(18.dp))
            .clip(RoundedCornerShape(18.dp))
            .clickable(enabled = topic.isUnlocked, onClick = onClick)
            .testTag("topic_card_${topic.topicId}"),
        color = bgColor,
        shape = RoundedCornerShape(18.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = topic.topicTitle,
                color = Color.White,
                fontFamily = ChidoriHandFont,
                fontSize = 21.sp,
                maxLines = 1,
                modifier = Modifier.weight(1f)
            )
            Spacer(modifier = Modifier.width(8.dp))
            if (!topic.isUnlocked) {
                Icon(
                    imageVector = Icons.Outlined.Lock,
                    contentDescription = "Locked topic",
                    tint = Color.White.copy(alpha = 0.75f),
                    modifier = Modifier.size(22.dp)
                )
            } else if (topic.isCompleted) {
                Icon(
                    imageVector = Icons.Default.Check,
                    contentDescription = "Completed topic",
                    tint = Color.White,
                    modifier = Modifier.size(24.dp)
                )
            }
        }
    }
}
