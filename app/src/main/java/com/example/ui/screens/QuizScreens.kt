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
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.ai.QuizMode
import com.example.data.ai.QuizResultSummary
import com.example.data.ai.QuizWrongReview
import com.example.ui.components.ChidoriBackButton
import com.example.ui.components.ChidoriOptionPill
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.components.ChidoriRingChart
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.ChidoriSuccessGreen
import com.example.ui.theme.LocalChidoriColors
import com.example.ui.viewmodel.QuizSessionState

@Composable
fun QuizQuestionScreen(
    state: QuizSessionState,
    onExit: () -> Unit,
    onSelectOption: (Int) -> Unit,
    onPrevious: () -> Unit,
    onNotSure: () -> Unit,
    onSubmit: () -> Unit
) {
    val colors = LocalChidoriColors.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 24.dp, vertical = 10.dp)
    ) {
        ChidoriBackButton(
            onClick = onExit,
            label = if (state.mode == QuizMode.PLACEMENT) null else "Exit"
        )

        if (state.isLoading || state.isSubmitting) {
            Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    CircularProgressIndicator(color = ChidoriCrimson)
                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = if (state.isSubmitting) "Analyzing your performance..." else "Generating personalized quiz...",
                        color = ChidoriCrimson,
                        fontFamily = ChidoriHandFont,
                        fontSize = 20.sp
                    )
                }
            }
            return
        }

        val question = state.questions.getOrNull(state.currentIndex)
        if (question == null) {
            Box(modifier = Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                    Text(
                        text = state.error ?: "No quiz questions available.",
                        color = ChidoriCrimson,
                        fontFamily = ChidoriRoundedFont,
                        fontSize = 16.sp,
                        textAlign = TextAlign.Center
                    )
                    Spacer(modifier = Modifier.height(18.dp))
                    ChidoriPrimaryButton(
                        text = "GO BACK",
                        onClick = onExit,
                        modifier = Modifier.widthIn(max = 160.dp)
                    )
                }
            }
            return
        }

        val total = state.questions.size
        val selectedOption = state.selectedAnswers[state.currentIndex]
        val isLast = state.currentIndex == total - 1

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .widthIn(max = 580.dp)
                .align(Alignment.CenterHorizontally)
        ) {
            Spacer(modifier = Modifier.height(12.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "問\t\t\t: ",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 20.sp
                )
                Text(
                    text = "${state.currentIndex + 1}/$total",
                    color = ChidoriCrimson,
                    fontFamily = ChidoriRoundedFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = "タイプ\t: ",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 20.sp
                )
                Text(
                    text = question.type,
                    color = ChidoriCrimson,
                    fontFamily = ChidoriRoundedFont,
                    fontWeight = FontWeight.Bold,
                    fontSize = 20.sp
                )
            }

            Spacer(modifier = Modifier.height(22.dp))

            Text(
                text = question.question,
                color = if (question.passage != null) ChidoriCrimson else MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriRoundedFont,
                fontSize = 18.sp,
                lineHeight = 27.sp,
                textAlign = if (question.passage == null) TextAlign.Center else TextAlign.Start,
                modifier = Modifier.fillMaxWidth()
            )

            if (!question.passage.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(14.dp))
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    color = colors.cardGray,
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        text = question.passage,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontFamily = ChidoriRoundedFont,
                        fontSize = 16.sp,
                        lineHeight = 25.sp,
                        modifier = Modifier.padding(18.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            question.options.forEachIndexed { optIdx, optText ->
                ChidoriOptionPill(
                    text = optText,
                    selected = selectedOption == optIdx,
                    onClick = { onSelectOption(optIdx) },
                    modifier = Modifier.testTag("quiz_option_$optIdx")
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            if (isLast && selectedOption != null) {
                Spacer(modifier = Modifier.height(8.dp))
                ChidoriPrimaryButton(
                    text = "SUBMIT",
                    onClick = onSubmit,
                    modifier = Modifier.fillMaxWidth().testTag("quiz_submit_button")
                )
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                if (state.currentIndex > 0) {
                    Row(
                        modifier = Modifier
                            .clip(RoundedCornerShape(10.dp))
                            .clickable(onClick = onPrevious)
                            .padding(8.dp)
                            .testTag("quiz_previous_button"),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Previous question",
                            tint = Color(0xFF9E9E9E),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "Previous",
                            color = Color(0xFF9E9E9E),
                            fontFamily = ChidoriHandFont,
                            fontSize = 18.sp,
                            textDecoration = TextDecoration.Underline
                        )
                    }
                } else {
                    Spacer(modifier = Modifier.width(1.dp))
                }

                Row(
                    modifier = Modifier
                        .clip(RoundedCornerShape(10.dp))
                        .clickable(onClick = onNotSure)
                        .padding(8.dp)
                        .testTag("quiz_not_sure_button"),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (isLast) "Skip & Submit" else "I'm Not Sure",
                        color = Color(0xFF9E9E9E),
                        fontFamily = ChidoriHandFont,
                        fontSize = 18.sp,
                        textDecoration = TextDecoration.Underline
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = "Skip question",
                        tint = Color(0xFF9E9E9E),
                        modifier = Modifier.size(22.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(24.dp))
        }
    }
}

@Composable
fun QuizResultScreen(
    result: QuizResultSummary,
    hasNextTopic: Boolean,
    onPrimaryAction: () -> Unit
) {
    val showGreen = result.mode != QuizMode.PLACEMENT && result.passed
    val actionLabel = when {
        result.mode == QuizMode.PLACEMENT -> "START LESSON"
        result.mode == QuizMode.REMEDIAL -> "Back to Profile"
        result.passed && hasNextTopic -> "Next Topic"
        result.passed -> "Continue"
        else -> "Try Again"
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 28.dp, vertical = 24.dp)
            .widthIn(max = 580.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Your Result:",
            color = MaterialTheme.colorScheme.onBackground,
            fontFamily = ChidoriHandFont,
            fontSize = 26.sp,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(18.dp))

        ChidoriRingChart(
            percentage = result.scorePercent,
            passedGreen = showGreen,
            size = 188.dp,
            centerTextSize = 44
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(
                text = "Total Answer",
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 21.sp
            )
            Text(
                text = "${result.correctCount}/${result.totalCount}",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 21.sp
            )
        }

        if (result.mode == QuizMode.PLACEMENT || result.skippedCount > 0) {
            Spacer(modifier = Modifier.height(8.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = "Total Skipped",
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = ChidoriHandFont,
                    fontSize = 21.sp
                )
                Text(
                    text = "${result.skippedCount}/${result.totalCount}",
                    color = ChidoriCrimson,
                    fontFamily = ChidoriHandFont,
                    fontSize = 21.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Your Current Problem:",
            color = MaterialTheme.colorScheme.onBackground,
            fontFamily = ChidoriHandFont,
            fontSize = 21.sp,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(6.dp))
        result.problems.forEach { prob ->
            Text(
                text = "• $prob",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 18.sp,
                lineHeight = 24.sp,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 12.dp, bottom = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        ChidoriPrimaryButton(
            text = actionLabel,
            onClick = onPrimaryAction,
            modifier = Modifier.fillMaxWidth().testTag("quiz_result_primary_action")
        )

        if (result.mode != QuizMode.PLACEMENT && result.wrongReviews.isNotEmpty()) {
            Spacer(modifier = Modifier.height(26.dp))
            Text(
                text = "Explanation:",
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 22.sp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(12.dp))
            result.wrongReviews.forEach { review ->
                WrongAnswerExplanationCard(review)
                Spacer(modifier = Modifier.height(14.dp))
            }
        }

        Spacer(modifier = Modifier.height(28.dp))
    }
}

@Composable
private fun WrongAnswerExplanationCard(review: QuizWrongReview) {
    val colors = LocalChidoriColors.current
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = colors.cardGray,
        shape = RoundedCornerShape(18.dp)
    ) {
        Column(modifier = Modifier.padding(18.dp)) {
            Text(
                text = "問: ${review.questionNumber}",
                color = MaterialTheme.colorScheme.onSurface,
                fontFamily = ChidoriRoundedFont,
                fontWeight = FontWeight.Bold,
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = review.question,
                color = MaterialTheme.colorScheme.onSurface,
                fontFamily = ChidoriRoundedFont,
                fontSize = 15.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(14.dp))

            // Wrong chosen answer row
            ResourceCardWrong(review)
        }
    }
}

@Composable
private fun ResourceCardWrong(review: QuizWrongReview) {
    Column {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = ChidoriCoral,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Close, contentDescription = "Incorrect choice", tint = Color.White)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = review.selectedOption ?: "Skipped",
                    color = Color.White,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(10.dp))

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = ChidoriSuccessGreen,
            shape = RoundedCornerShape(16.dp)
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(Icons.Default.Check, contentDescription = "Correct choice", tint = Color.White)
                Spacer(modifier = Modifier.width(12.dp))
                Text(
                    text = review.correctOption,
                    color = Color.White,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 15.sp
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

InfoCardExplanation(review.explanation)
    }
}

@Composable
private fun InfoCardExplanation(explanation: String) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        color = Color.White,
        shape = RoundedCornerShape(14.dp)
    ) {
        Text(
            text = explanation,
            color = Color(0xFF333333),
            fontFamily = ChidoriRoundedFont,
            fontSize = 14.sp,
            lineHeight = 21.sp,
            modifier = Modifier.padding(14.dp)
        )
    }
}
