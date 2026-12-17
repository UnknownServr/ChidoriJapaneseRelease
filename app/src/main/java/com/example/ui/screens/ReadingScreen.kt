package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriPinkContainer
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.ChidoriSuccessDark
import com.example.ui.theme.LocalChidoriColors
import com.example.ui.viewmodel.ReadingStage
import com.example.ui.viewmodel.ReadingState

@Composable
fun ReadingScreen(
    state: ReadingState,
    onMenuClick: () -> Unit,
    onStartQuiz: () -> Unit,
    onSelectOption: (Int, Int) -> Unit,
    onNextQuestion: () -> Unit,
    onPreviousQuestion: () -> Unit,
    onSubmitQuiz: () -> Unit,
    onResetQuiz: () -> Unit
) {
    val colors = LocalChidoriColors.current
    val scrollState = rememberScrollState()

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
                when (state.stage) {
                    ReadingStage.INTRO -> {
                        Text(
                            text = "Reading",
                            color = ChidoriCrimson,
                            fontFamily = ChidoriHandFont,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Text(
                            text = "You'll be given a short paragraph. Read and understand it, then answer the 8 questions within the 1:30 time limit, would you try your best to complete the task?",
                            color = colors.mutedText,
                            fontFamily = ChidoriHandFont,
                            fontSize = 15.sp,
                            lineHeight = 20.sp
                        )

                        Spacer(modifier = Modifier.height(28.dp))

                        if (state.isLoading) {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(60.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    CircularProgressIndicator(
                                        color = ChidoriCrimson,
                                        modifier = Modifier.size(24.dp)
                                    )
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Text(
                                        text = "Generating reading passage with AI...",
                                        color = colors.mutedText,
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 16.sp
                                    )
                                }
                            }
                        } else {
                            ChidoriPrimaryButton(
                                text = "I'll Try My Best",
                                onClick = onStartQuiz,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }

                        if (state.error != null) {
                            Spacer(modifier = Modifier.height(16.dp))
                            Text(
                                text = state.error,
                                color = MaterialTheme.colorScheme.error,
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 14.sp
                            )
                        }
                    }

                    ReadingStage.QUIZ -> {
                        val quiz = state.readingQuiz
                        val questions = quiz?.questions ?: emptyList()
                        val totalQuestions = questions.size
                        val currentIndex = state.currentIndex.coerceIn(0, (totalQuestions - 1).coerceAtLeast(0))
                        val currentQuestion = questions.getOrNull(currentIndex)

                        Text(
                            text = "Reading",
                            color = ChidoriCrimson,
                            fontFamily = ChidoriHandFont,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = "You'll be given a short paragraph, read it and understand it before answering the questions...",
                            color = colors.mutedText,
                            fontFamily = ChidoriHandFont,
                            fontSize = 13.sp,
                            lineHeight = 18.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Reading Passage Card (Grey outer box with darker grey border)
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
                                Text(
                                    text = quiz?.title ?: "私の一日",
                                    color = ChidoriCrimson,
                                    fontFamily = ChidoriHandFont,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(vertical = 4.dp),
                                    textAlign = TextAlign.Center
                                )

                                Spacer(modifier = Modifier.height(6.dp))

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(12.dp),
                                    color = MaterialTheme.colorScheme.surface
                                ) {
                                    Text(
                                        text = quiz?.passage ?: "",
                                        color = ChidoriCrimson,
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 16.sp,
                                        lineHeight = 24.sp,
                                        modifier = Modifier.padding(14.dp)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Text(
                            text = "You'll need to answer $totalQuestions questions...",
                            color = colors.mutedText,
                            fontFamily = ChidoriHandFont,
                            fontSize = 13.sp
                        )

                        Spacer(modifier = Modifier.height(16.dp))

                        // Question Index Counter
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                text = "問",
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = " : ",
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${currentIndex + 1}",
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 20.sp,
                                fontWeight = FontWeight.Bold,
                                color = ChidoriCrimson
                            )
                            Text(
                                text = "/$totalQuestions",
                                fontFamily = ChidoriRoundedFont,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        if (currentQuestion != null) {
                            Text(
                                text = currentQuestion.question,
                                fontFamily = ChidoriHandFont,
                                fontSize = 19.sp,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // 4 Option Buttons (Coral red styled buttons)
                            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                currentQuestion.options.forEachIndexed { optIdx, optText ->
                                    val isSelected = state.selectedAnswers[currentIndex] == optIdx
                                    val btnColor = if (isSelected) ChidoriCrimson else ChidoriCoral

                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { onSelectOption(currentIndex, optIdx) },
                                        shape = RoundedCornerShape(16.dp),
                                        color = btnColor,
                                        shadowElevation = 3.dp
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 14.dp, horizontal = 16.dp),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = optText,
                                                color = Color.White,
                                                fontFamily = ChidoriHandFont,
                                                fontSize = 18.sp,
                                                fontWeight = FontWeight.Bold,
                                                textAlign = TextAlign.Center
                                            )
                                        }
                                    }
                                }
                            }

                            Spacer(modifier = Modifier.height(24.dp))

                            // Bottom Navigation Links (Previous & I'm Not Sure / Next / Submit)
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Row(
                                    modifier = Modifier
                                        .clickable(enabled = currentIndex > 0) { onPreviousQuestion() }
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                        contentDescription = "Previous",
                                        tint = if (currentIndex > 0) colors.mutedText else Color.Transparent,
                                        modifier = Modifier.size(18.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "Previous",
                                        color = if (currentIndex > 0) colors.mutedText else Color.Transparent,
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                }

                                val isLastQuestion = currentIndex >= totalQuestions - 1
                                val isSelected = state.selectedAnswers.containsKey(currentIndex)

                                Row(
                                    modifier = Modifier
                                        .clickable {
                                            if (isLastQuestion) {
                                                onSubmitQuiz()
                                            } else {
                                                onNextQuestion()
                                            }
                                        }
                                        .padding(8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = if (isLastQuestion) "Submit Quiz" else if (isSelected) "Next Question" else "I'm Not Sure",
                                        color = if (isLastQuestion || isSelected) ChidoriCrimson else colors.mutedText,
                                        fontFamily = ChidoriHandFont,
                                        fontSize = 16.sp,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                        contentDescription = "Next",
                                        tint = if (isLastQuestion || isSelected) ChidoriCrimson else colors.mutedText,
                                        modifier = Modifier.size(18.dp)
                                    )
                                }
                            }
                        }
                    }

                    ReadingStage.RESULT -> {
                        Text(
                            text = "Reading Result",
                            color = ChidoriCrimson,
                            fontFamily = ChidoriHandFont,
                            fontSize = 28.sp,
                            fontWeight = FontWeight.Bold
                        )

                        Spacer(modifier = Modifier.height(24.dp))

                        // Donut Circular Progress Ring
                        val animatedTarget = (state.resultScorePercent / 100f).coerceIn(0f, 1f)
                        val animatedProgress by animateFloatAsState(
                            targetValue = animatedTarget,
                            animationSpec = tween(durationMillis = 1000),
                            label = "ReadingScoreProgress"
                        )

                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(160.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Canvas(modifier = Modifier.size(150.dp)) {
                                val strokeWidth = 18.dp.toPx()
                                // Background ring (Pink)
                                drawArc(
                                    color = ChidoriPinkContainer,
                                    startAngle = 0f,
                                    sweepAngle = 360f,
                                    useCenter = false,
                                    style = Stroke(width = strokeWidth)
                                )
                                // Active Progress Arc (Crimson)
                                drawArc(
                                    color = ChidoriCrimson,
                                    startAngle = -90f,
                                    sweepAngle = animatedProgress * 360f,
                                    useCenter = false,
                                    style = Stroke(width = strokeWidth, cap = StrokeCap.Round)
                                )
                            }
                            Text(
                                text = "${state.resultScorePercent}%",
                                fontFamily = ChidoriHandFont,
                                fontSize = 34.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        // Total Answer Line
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "Total Answer",
                                fontFamily = ChidoriHandFont,
                                fontSize = 17.sp,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "${state.resultCorrectCount}/${state.resultTotalCount}",
                                fontFamily = ChidoriHandFont,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Bold,
                                color = ChidoriCrimson
                            )
                        }

                        Spacer(modifier = Modifier.height(16.dp))

                        // Your Current Problem Section
                        if (state.resultProblems.isNotEmpty()) {
                            Text(
                                text = "Your Current Problem:",
                                fontFamily = ChidoriHandFont,
                                fontSize = 17.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            state.resultProblems.forEach { prob ->
                                Text(
                                    text = "• $prob",
                                    color = ChidoriCrimson,
                                    fontFamily = ChidoriHandFont,
                                    fontSize = 15.sp,
                                    modifier = Modifier.padding(start = 12.dp, top = 2.dp, bottom = 2.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(20.dp))
                        }

                        // Explanation Section
                        Text(
                            text = "Explanation:",
                            fontFamily = ChidoriHandFont,
                            fontSize = 17.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface
                        )

                        Spacer(modifier = Modifier.height(10.dp))

                        val questions = state.readingQuiz?.questions ?: emptyList()
                        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
                            questions.forEachIndexed { qIdx, q ->
                                val selectedOptIdx = state.selectedAnswers[qIdx]
                                val isCorrect = selectedOptIdx == q.correctIndex

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = RoundedCornerShape(16.dp),
                                    color = containerBgColor,
                                    border = BorderStroke(2.dp, containerBorderColor)
                                ) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(14.dp)
                                    ) {
                                        Text(
                                            text = "問: ${qIdx + 1}",
                                            fontFamily = ChidoriRoundedFont,
                                            fontSize = 18.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )

                                        Spacer(modifier = Modifier.height(6.dp))

                                        Text(
                                            text = q.question,
                                            fontFamily = ChidoriHandFont,
                                            fontSize = 17.sp,
                                            color = MaterialTheme.colorScheme.onSurface
                                        )

                                        Spacer(modifier = Modifier.height(10.dp))

                                        // If selected option was wrong, show red badge
                                        if (selectedOptIdx != null && !isCorrect) {
                                            val wrongText = q.options.getOrNull(selectedOptIdx) ?: ""
                                            Surface(
                                                modifier = Modifier
                                                    .fillMaxWidth()
                                                    .padding(bottom = 8.dp),
                                                shape = RoundedCornerShape(12.dp),
                                                color = Color(0xFFFF5A5A)
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 14.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Icon(
                                                        imageVector = Icons.Default.Close,
                                                        contentDescription = "Wrong",
                                                        tint = Color.White,
                                                        modifier = Modifier.size(18.dp)
                                                    )
                                                    Spacer(modifier = Modifier.width(8.dp))
                                                    Text(
                                                        text = wrongText,
                                                        color = Color.White,
                                                        fontFamily = ChidoriHandFont,
                                                        fontSize = 16.sp,
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                        }

                                        // Correct option green badge
                                        val correctText = q.options.getOrNull(q.correctIndex) ?: ""
                                        Surface(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(12.dp),
                                            color = ChidoriSuccessDark
                                        ) {
                                            Row(
                                                modifier = Modifier.padding(vertical = 10.dp, horizontal = 14.dp),
                                                verticalAlignment = Alignment.CenterVertically
                                            ) {
                                                Icon(
                                                    imageVector = Icons.Default.Check,
                                                    contentDescription = "Correct",
                                                    tint = Color.White,
                                                    modifier = Modifier.size(18.dp)
                                                )
                                                Spacer(modifier = Modifier.width(8.dp))
                                                Text(
                                                    text = correctText,
                                                    color = Color.White,
                                                    fontFamily = ChidoriHandFont,
                                                    fontSize = 16.sp,
                                                    fontWeight = FontWeight.Bold
                                                )
                                            }
                                        }

                                        Spacer(modifier = Modifier.height(10.dp))

                                        // White inner explanation card
                                        Surface(
                                            modifier = Modifier.fillMaxWidth(),
                                            shape = RoundedCornerShape(12.dp),
                                            color = MaterialTheme.colorScheme.surface
                                        ) {
                                            Text(
                                                text = q.explanation,
                                                color = MaterialTheme.colorScheme.onSurface,
                                                fontFamily = ChidoriHandFont,
                                                fontSize = 15.sp,
                                                lineHeight = 21.sp,
                                                modifier = Modifier.padding(14.dp)
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(28.dp))

                        ChidoriPrimaryButton(
                            text = "Try Another Topic",
                            onClick = onResetQuiz,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }

                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}
