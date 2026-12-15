package com.example.ui.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.ui.components.ChidoriLogo
import com.example.ui.components.ChidoriOptionPill
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.viewmodel.OnboardingDraft
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(
    isDbReady: Boolean,
    hasRegisteredUser: Boolean,
    hasPlacementScore: Boolean,
    onContinue: (String) -> Unit
) {
    LaunchedEffect(isDbReady, hasRegisteredUser, hasPlacementScore) {
        if (!isDbReady) return@LaunchedEffect
        delay(1200)
        val destination = when {
            !hasRegisteredUser -> "signup_name"
            !hasPlacementScore -> "placement_intro"
            else -> "home"
        }
        onContinue(destination)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        ChidoriLogo(compact = false, modifier = Modifier.align(Alignment.Center))

        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 36.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Canvas(modifier = Modifier.size(32.dp)) {
                    val w = size.width
                    val h = size.height
                    val star = Path().apply {
                        moveTo(w * 0.5f, 0f)
                        quadraticTo(w * 0.55f, h * 0.45f, w, h * 0.5f)
                        quadraticTo(w * 0.55f, h * 0.55f, w * 0.5f, h)
                        quadraticTo(w * 0.45f, h * 0.55f, 0f, h * 0.5f)
                        quadraticTo(w * 0.45f, h * 0.45f, w * 0.5f, 0f)
                        close()
                    }
                    drawPath(star, color = ChidoriCrimson)
                }
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = "Gemini",
                    color = ChidoriCrimson,
                    fontFamily = ChidoriHandFont,
                    fontSize = 30.sp
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = "Powered by Gemini AI",
                color = ChidoriCrimson,
                fontFamily = ChidoriRoundedFont,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
fun SignupUsernameScreen(
    draft: OnboardingDraft,
    onUsernameChange: (String) -> Unit,
    onNext: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Welcome to ")
                    withStyle(SpanStyle(color = ChidoriCrimson)) { append("Chidori") }
                    append("...\n        How can I address you?")
                },
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 27.sp,
                lineHeight = 35.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(28.dp))

            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(54.dp)
                    .border(2.5.dp, ChidoriCrimson, RoundedCornerShape(18.dp)),
                shape = RoundedCornerShape(18.dp),
                color = MaterialTheme.colorScheme.surface
            ) {
                Box(
                    modifier = Modifier.fillMaxSize().padding(horizontal = 18.dp),
                    contentAlignment = Alignment.CenterStart
                ) {
                    if (draft.username.isEmpty()) {
                        Text(
                            text = "your username...",
                            color = ChidoriCrimson.copy(alpha = 0.55f),
                            fontFamily = ChidoriHandFont,
                            fontSize = 20.sp
                        )
                    }
                    BasicTextField(
                        value = draft.username,
                        onValueChange = onUsernameChange,
                        singleLine = true,
                        textStyle = TextStyle(
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 18.sp
                        ),
                        cursorBrush = SolidColor(ChidoriCrimson),
                        modifier = Modifier.fillMaxWidth().testTag("username_input")
                    )
                }
            }

            if (draft.errorMessage != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = draft.errorMessage,
                    color = ChidoriCrimson,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(26.dp))

            ChidoriPrimaryButton(
                text = "NEXT",
                enabled = draft.username.isNotBlank(),
                onClick = onNext,
                modifier = Modifier.fillMaxWidth().testTag("signup_name_next")
            )
        }
    }
}

@Composable
fun SignupBirthdayScreen(
    draft: OnboardingDraft,
    onBirthdayChange: (Int?, Int?, Int?) -> Unit,
    onNext: () -> Unit
) {
    val years = remember { (1960..2020).reversed().toList() }
    val months = remember { (1..12).toList() }
    val days = remember { (1..31).toList() }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Hi there, ")
                    withStyle(SpanStyle(color = ChidoriCrimson)) { append(draft.username.ifBlank { "Friend" }) }
                    append(" !!!\n        When's your birthday?")
                },
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 27.sp,
                lineHeight = 35.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(34.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                UnderlineDropdown(
                    label = draft.birthYear?.toString() ?: "Year",
                    isPlaceholder = draft.birthYear == null,
                    options = years.map { it.toString() },
                    onSelected = { idx -> onBirthdayChange(years[idx], draft.birthMonth, draft.birthDay) },
                    modifier = Modifier.weight(1.25f).testTag("birth_year_dropdown")
                )
                UnderlineDropdown(
                    label = draft.birthMonth?.let { monthShortName(it) } ?: "Month",
                    isPlaceholder = draft.birthMonth == null,
                    options = months.map { monthShortName(it) },
                    onSelected = { idx -> onBirthdayChange(draft.birthYear, months[idx], draft.birthDay) },
                    modifier = Modifier.weight(1f).testTag("birth_month_dropdown")
                )
                UnderlineDropdown(
                    label = draft.birthDay?.toString() ?: "Day",
                    isPlaceholder = draft.birthDay == null,
                    options = days.map { it.toString() },
                    onSelected = { idx -> onBirthdayChange(draft.birthYear, draft.birthMonth, days[idx]) },
                    modifier = Modifier.weight(0.9f).testTag("birth_day_dropdown")
                )
            }

            if (draft.errorMessage != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = draft.errorMessage,
                    color = ChidoriCrimson,
                    fontFamily = ChidoriRoundedFont,
                    fontSize = 13.sp
                )
            }

            Spacer(modifier = Modifier.height(30.dp))

            ChidoriPrimaryButton(
                text = "NEXT",
                enabled = draft.birthYear != null && draft.birthMonth != null && draft.birthDay != null,
                onClick = onNext,
                modifier = Modifier.fillMaxWidth().testTag("signup_birthday_next")
            )
        }
    }
}

@Composable
private fun UnderlineDropdown(
    label: String,
    isPlaceholder: Boolean,
    options: List<String>,
    onSelected: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var expanded by remember { mutableStateOf(false) }

    Box(modifier = modifier) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .clickable { expanded = true }
                .padding(vertical = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = label,
                    color = if (isPlaceholder) Color(0xFFB5B5B5) else MaterialTheme.colorScheme.onBackground,
                    fontFamily = ChidoriHandFont,
                    fontSize = 19.sp
                )
                Icon(
                    imageVector = Icons.Default.ArrowDropDown,
                    contentDescription = "Select",
                    tint = Color(0xFFCCCCCC)
                )
            }
            Spacer(modifier = Modifier.height(4.dp))
            HorizontalDivider(thickness = 2.5.dp, color = ChidoriCrimson)
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEachIndexed { idx, opt ->
                DropdownMenuItem(
                    text = {
                        Text(
                            text = opt,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 15.sp
                        )
                    },
                    onClick = {
                        expanded = false
                        onSelected(idx)
                    }
                )
            }
        }
    }
}

private fun monthShortName(month: Int): String = when (month) {
    1 -> "Jan"
    2 -> "Feb"
    3 -> "Mar"
    4 -> "Apr"
    5 -> "May"
    6 -> "Jun"
    7 -> "Jul"
    8 -> "Aug"
    9 -> "Sep"
    10 -> "Oct"
    11 -> "Nov"
    else -> "Dec"
}

@Composable
fun SignupEducationScreen(
    draft: OnboardingDraft,
    onSelectEdu: (String) -> Unit,
    onSubmit: () -> Unit
) {
    val options = listOf(
        "Primary School Student",
        "Secondary School Student",
        "College Student",
        "Graduated"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "May I know if you're currently...",
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 27.sp,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(28.dp))

            options.forEachIndexed { idx, opt ->
                ChidoriOptionPill(
                    text = opt,
                    selected = draft.eduLev == opt,
                    onClick = { onSelectEdu(opt) },
                    modifier = Modifier.testTag("edu_option_$idx")
                )
                Spacer(modifier = Modifier.height(14.dp))
            }

            Spacer(modifier = Modifier.height(16.dp))

            ChidoriPrimaryButton(
                text = "NEXT",
                enabled = draft.eduLev.isNotBlank(),
                onClick = onSubmit,
                modifier = Modifier.fillMaxWidth().testTag("signup_edu_next")
            )
        }
    }
}

@Composable
fun PlacementIntroScreen(
    onTakeQuiz: () -> Unit
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .padding(horizontal = 32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            modifier = Modifier.widthIn(max = 460.dp).fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = buildAnnotatedString {
                    append("Before we start the ")
                    withStyle(SpanStyle(color = ChidoriCrimson, fontSize = 34.sp)) { append("Lesson") }
                    append(",\n        Let's have ")
                    withStyle(SpanStyle(color = ChidoriCrimson, fontSize = 34.sp)) { append("Something Fun") }
                    append(".")
                },
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = ChidoriHandFont,
                fontSize = 24.sp,
                lineHeight = 36.sp,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(28.dp))

            ChidoriPrimaryButton(
                text = "TAKE QUIZ",
                onClick = onTakeQuiz,
                modifier = Modifier.fillMaxWidth().testTag("placement_intro_take_quiz")
            )
        }
    }
}
