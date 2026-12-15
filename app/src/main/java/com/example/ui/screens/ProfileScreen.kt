package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.outlined.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.data.local.ProgressEntity
import com.example.data.local.UserEntity
import com.example.data.local.WeaknessWithTag
import com.example.data.preferences.UserPreferences
import com.example.data.repository.PerformanceAnalytics
import com.example.ui.components.ChidoriPrimaryButton
import com.example.ui.components.ChidoriProgressBar
import com.example.ui.components.ChidoriRingChart
import com.example.ui.components.ChidoriTopAppBar
import com.example.ui.components.KitsuneAvatar
import com.example.ui.components.ShimenawaEmblem
import com.example.ui.theme.ChidoriCoral
import com.example.ui.theme.ChidoriCrimson
import com.example.ui.theme.ChidoriHandFont
import com.example.ui.theme.ChidoriRoundedFont
import com.example.ui.theme.LocalChidoriColors
import java.util.Calendar
import kotlin.math.roundToInt

@Composable
fun ProfileScreen(
    user: UserEntity?,
    progressList: List<ProgressEntity>,
    weaknesses: List<WeaknessWithTag>,
    analytics: PerformanceAnalytics?,
    preferences: UserPreferences,
    onMenuClick: () -> Unit,
    onContinueLesson: (Int) -> Unit,
    onStartRemedialQuiz: () -> Unit,
    onUpdateProfile: (username: String, eduLev: String) -> Unit,
    onToggleTheme: (Boolean) -> Unit,
    onToggleNotifications: (Boolean) -> Unit,
    onSelectReminderTime: (hour: Int, minute: Int) -> Unit
) {
    val colors = LocalChidoriColors.current
    val context = LocalContext.current
    var showEditProfileDialog by remember { mutableStateOf(false) }
    var showTimePickerDialog by remember { mutableStateOf(false) }
    var infoDialogTitle by remember { mutableStateOf<String?>(null) }
    var infoDialogBody by remember { mutableStateOf("") }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        onToggleNotifications(granted)
    }

    val currentYear = remember { Calendar.getInstance().get(Calendar.YEAR) }
    val age = user?.let { (currentYear - it.birthYear).coerceAtLeast(5) } ?: 20
    val levId = user?.levId ?: 1
    val shortLevel = when (levId) {
        2 -> "N4"
        3 -> "N3"
        else -> "N5"
    }
    val levelProgress = progressList.find { it.levId == levId }?.progressPercentage ?: 0.0
    val activeWeaknesses = weaknesses.filter { !it.isMastered }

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
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = "Your Profile",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 26.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Profile Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.cardGray,
                shape = RoundedCornerShape(16.dp)
            ) {
                Box(modifier = Modifier.padding(20.dp)) {
                    IconButton(
                        onClick = { showEditProfileDialog = true },
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .size(48.dp)
                            .testTag("edit_profile_button")
                    ) {
                        Icon(
                            imageVector = Icons.Outlined.Edit,
                            contentDescription = "Edit profile",
                            tint = Color.White
                        )
                    }

                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        KitsuneAvatar(size = 96.dp)
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = user?.username ?: "Student",
                            color = ChidoriCrimson,
                            fontFamily = ChidoriHandFont,
                            fontSize = 26.sp,
                            textDecoration = TextDecoration.Underline
                        )
                        Spacer(modifier = Modifier.height(14.dp))

                        ProfileInfoRow("Age", age.toString())
                        ProfileInfoRow("Education Level", simplifyEduLabel(user?.eduLev.orEmpty()))
                        ProfileInfoRow("JLPT Level", shortLevel)
                        ProfileInfoRow("Placement Quiz Score", "${user?.placementQuizScore ?: 0}%")
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "Your Progress",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 26.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Progress & Longitudinal Performance Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.cardGray,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(
                    modifier = Modifier.padding(20.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    ShimenawaEmblem(levelLabel = shortLevel, size = 165.dp)
                    Spacer(modifier = Modifier.height(8.dp))
                    ChidoriProgressBar(percentage = levelProgress)
                    Spacer(modifier = Modifier.height(6.dp))
                    Box(modifier = Modifier.fillMaxWidth(), contentAlignment = Alignment.CenterEnd) {
                        Text(
                            text = "Continue Lesson >>>",
                            color = Color.White,
                            fontFamily = ChidoriHandFont,
                            fontSize = 18.sp,
                            modifier = Modifier
                                .clickable { onContinueLesson(levId) }
                                .padding(vertical = 4.dp)
                                .testTag("continue_lesson_link")
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "Your Performance:",
                        color = MaterialTheme.colorScheme.onSurface,
                        fontFamily = ChidoriHandFont,
                        fontSize = 20.sp,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        val masteryNowInt = (analytics?.masteryRatePercent ?: (user?.placementQuizScore?.toDouble() ?: 0.0)).roundToInt()
                        ChidoriRingChart(
                            percentage = masteryNowInt,
                            passedGreen = masteryNowInt >= 80,
                            size = 110.dp,
                            centerTextSize = 26
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "From Chidori:",
                                color = ChidoriCrimson,
                                fontFamily = ChidoriHandFont,
                                fontSize = 14.sp
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Surface(
                                color = MaterialTheme.colorScheme.surface,
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = analytics?.encouragingMessage
                                        ?: "Keep going! Practice consistently to improve your mastery rate.",
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontFamily = ChidoriRoundedFont,
                                    fontSize = 12.sp,
                                    lineHeight = 18.sp,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        val beforePct = (analytics?.previousMasteryPercent ?: (user?.placementQuizScore?.toDouble() ?: 0.0)).roundToInt()
                        val nowPct = (analytics?.masteryRatePercent ?: (user?.placementQuizScore?.toDouble() ?: 0.0)).roundToInt()
                        Text(
                            text = "Before (${analytics?.beforeDateLabel ?: "--"}): $beforePct%",
                            color = colors.mutedText,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 12.sp
                        )
                        Text(
                            text = "Now (${analytics?.nowDateLabel ?: "--"}): $nowPct%",
                            color = ChidoriCrimson,
                            fontFamily = ChidoriRoundedFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "Weakness Spotted",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 26.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            // Weakness Spotted Card
            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.cardGray,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = "All weaknesses are identified by Gemini AI",
                        color = colors.mutedText,
                        fontFamily = ChidoriRoundedFont,
                        fontSize = 12.sp
                    )
                    Spacer(modifier = Modifier.height(10.dp))

                    if (activeWeaknesses.isEmpty()) {
                        Text(
                            text = "No active weaknesses spotted right now! Take a quiz or tap TEST ME for targeted practice.",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 14.sp
                        )
                    } else {
                        val grouped = activeWeaknesses.groupBy { it.tagName }
                        grouped.forEach { (tagName, items) ->
                            Surface(
                                color = ChidoriCoral,
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(
                                    text = tagName.replace('_', ' '),
                                    color = Color.White,
                                    fontFamily = ChidoriRoundedFont,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            items.forEach { w ->
                                Text(
                                    text = "• ${w.weaknessContent}",
                                    color = ChidoriCrimson,
                                    fontFamily = ChidoriRoundedFont,
                                    fontSize = 14.sp,
                                    modifier = Modifier.padding(start = 8.dp, bottom = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    ChidoriPrimaryButton(
                        text = "TEST ME",
                        onClick = onStartRemedialQuiz,
                        modifier = Modifier.fillMaxWidth().testTag("profile_test_me_button")
                    )
                }
            }

            Spacer(modifier = Modifier.height(22.dp))
            Text(
                text = "User Preference",
                color = ChidoriCrimson,
                fontFamily = ChidoriHandFont,
                fontSize = 26.sp
            )
            Spacer(modifier = Modifier.height(8.dp))

            Surface(
                modifier = Modifier.fillMaxWidth(),
                color = colors.cardGray,
                shape = RoundedCornerShape(16.dp)
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Theme Mode (${if (preferences.isDarkTheme) "Dark" else "Light"})",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriHandFont,
                            fontSize = 19.sp
                        )
                        Switch(
                            checked = preferences.isDarkTheme,
                            onCheckedChange = onToggleTheme,
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = ChidoriCrimson),
                            modifier = Modifier.testTag("theme_mode_switch")
                        )
                    }

                    HorizontalDivider(color = Color.White.copy(alpha = 0.5f), modifier = Modifier.padding(vertical = 8.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Study Notification",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriHandFont,
                            fontSize = 19.sp
                        )
                        Switch(
                            checked = preferences.notificationsEnabled,
                            onCheckedChange = { enable ->
                                if (enable && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                                    val hasPerm = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.POST_NOTIFICATIONS
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (hasPerm) {
                                        onToggleNotifications(true)
                                    } else {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    }
                                } else {
                                    onToggleNotifications(enable)
                                }
                            },
                            colors = SwitchDefaults.colors(checkedThumbColor = Color.White, checkedTrackColor = ChidoriCrimson),
                            modifier = Modifier.testTag("notification_switch")
                        )
                    }

                    HorizontalDivider(color = Color.White.copy(alpha = 0.5f), modifier = Modifier.padding(vertical = 8.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { showTimePickerDialog = true }
                            .padding(vertical = 6.dp)
                            .testTag("reminder_hour_row"),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Reminder Time",
                            color = MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriHandFont,
                            fontSize = 19.sp
                        )
                        Text(
                            text = formatReminderTime(preferences.reminderHour, preferences.reminderMinute),
                            color = ChidoriCrimson,
                            fontFamily = ChidoriHandFont,
                            fontSize = 19.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                TextButton(onClick = {
                    infoDialogTitle = "Terms & Condition"
                    infoDialogBody = "Chidori Japanese provides JLPT N5-N3 self-study lessons, quizzes, and Gemini AI explanations for educational purposes."
                }) {
                    Text("Terms & Condition", color = colors.mutedText, fontSize = 12.sp)
                }
                TextButton(onClick = {
                    infoDialogTitle = "Privacy & Safety"
                    infoDialogBody = "Your personal details (username, birthday, education level) and learning history remain strictly on your device in local Room storage. Only anonymized topic context is sent to Gemini AI (PDPA Act 709 compliant)."
                }) {
                    Text("Privacy & Safety", color = colors.mutedText, fontSize = 12.sp)
                }
                TextButton(onClick = {
                    infoDialogTitle = "About Us"
                    infoDialogBody = "Chidori Japanese (千鳥) is an adaptive JLPT N5-N3 learning analytics platform powered by Gemini AI and structured 80% mastery gates."
                }) {
                    Text("About Us", color = colors.mutedText, fontSize = 12.sp)
                }
            }

            Spacer(modifier = Modifier.height(28.dp))
        }
    }

    if (showEditProfileDialog) {
        val eduOptions = listOf(
            "Primary School Student",
            "Secondary School Student",
            "College Student",
            "Graduated"
        )
        var usernameInput by remember { mutableStateOf(user?.username.orEmpty()) }
        var selectedEdu by remember { mutableStateOf(user?.eduLev.orEmpty().ifEmpty { eduOptions[2] }) }
        var eduDropdownExpanded by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showEditProfileDialog = false },
            title = {
                Text(
                    text = "Edit Profile",
                    fontFamily = ChidoriHandFont,
                    color = ChidoriCrimson,
                    fontSize = 22.sp
                )
            },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    Text(
                        text = "Username",
                        fontFamily = ChidoriHandFont,
                        color = ChidoriCrimson,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    OutlinedTextField(
                        value = usernameInput,
                        onValueChange = { usernameInput = it },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("edit_username_field"),
                        textStyle = TextStyle(
                            fontFamily = ChidoriRoundedFont,
                            fontSize = 16.sp,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    Text(
                        text = "Education Level",
                        fontFamily = ChidoriHandFont,
                        color = ChidoriCrimson,
                        fontSize = 16.sp
                    )
                    Spacer(modifier = Modifier.height(4.dp))

                    Box(modifier = Modifier.fillMaxWidth()) {
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clickable { eduDropdownExpanded = true }
                                .border(1.dp, Color(0xFFD0D0D0), RoundedCornerShape(8.dp)),
                            shape = RoundedCornerShape(8.dp),
                            color = MaterialTheme.colorScheme.surface
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 12.dp, vertical = 14.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = selectedEdu,
                                    fontFamily = ChidoriRoundedFont,
                                    fontSize = 15.sp,
                                    color = MaterialTheme.colorScheme.onSurface
                                )
                                Icon(
                                    imageVector = Icons.Default.ArrowDropDown,
                                    contentDescription = "Dropdown",
                                    tint = ChidoriCrimson
                                )
                            }
                        }

                        DropdownMenu(
                            expanded = eduDropdownExpanded,
                            onDismissRequest = { eduDropdownExpanded = false }
                        ) {
                            eduOptions.forEach { opt ->
                                DropdownMenuItem(
                                    text = { Text(opt, fontFamily = ChidoriRoundedFont) },
                                    onClick = {
                                        selectedEdu = opt
                                        eduDropdownExpanded = false
                                    }
                                )
                            }
                        }
                    }
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    onUpdateProfile(usernameInput, selectedEdu)
                    showEditProfileDialog = false
                }) {
                    Text("Save", color = ChidoriCrimson, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditProfileDialog = false }) {
                    Text("Cancel")
                }
            }
        )
    }

    if (showTimePickerDialog) {
        ReminderTimePickerDialog(
            initialHour24 = preferences.reminderHour,
            initialMinute = preferences.reminderMinute,
            onDismiss = { showTimePickerDialog = false },
            onConfirm = { hr24, min ->
                onSelectReminderTime(hr24, min)
                showTimePickerDialog = false
            }
        )
    }

    if (infoDialogTitle != null) {
        AlertDialog(
            onDismissRequest = { infoDialogTitle = null },
            title = { Text(infoDialogTitle.orEmpty(), fontFamily = ChidoriHandFont, color = ChidoriCrimson) },
            text = { Text(infoDialogBody, fontFamily = ChidoriRoundedFont, fontSize = 14.sp) },
            confirmButton = {
                TextButton(onClick = { infoDialogTitle = null }) {
                    Text("Close", color = ChidoriCrimson)
                }
            }
        )
    }
}

@Composable
private fun ReminderTimePickerDialog(
    initialHour24: Int,
    initialMinute: Int,
    onDismiss: () -> Unit,
    onConfirm: (hour24: Int, minute: Int) -> Unit
) {
    var isPm by remember { mutableStateOf(initialHour24 >= 12) }
    var selectedHour12 by remember {
        mutableStateOf(when (val h = initialHour24 % 12) { 0 -> 12; else -> h })
    }
    var selectedMinute by remember { mutableStateOf(initialMinute.coerceIn(0, 59)) }

    val hoursList = remember { (1..12).toList() }
    val minutesList = remember { (0..59).toList() }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(
                text = "Select Reminder Time",
                fontFamily = ChidoriHandFont,
                color = ChidoriCrimson,
                fontSize = 22.sp
            )
        },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // AM / PM Segmented Toggle
                Row(
                    modifier = Modifier.padding(vertical = 8.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Surface(
                        modifier = Modifier
                            .clickable { isPm = false }
                            .padding(end = 6.dp),
                        shape = RoundedCornerShape(12.dp),
                        color = if (!isPm) ChidoriCrimson else Color.LightGray.copy(alpha = 0.4f)
                    ) {
                        Text(
                            text = "AM",
                            color = if (!isPm) Color.White else MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriRoundedFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }
                    Surface(
                        modifier = Modifier.clickable { isPm = true },
                        shape = RoundedCornerShape(12.dp),
                        color = if (isPm) ChidoriCrimson else Color.LightGray.copy(alpha = 0.4f)
                    ) {
                        Text(
                            text = "PM",
                            color = if (isPm) Color.White else MaterialTheme.colorScheme.onSurface,
                            fontFamily = ChidoriRoundedFont,
                            fontWeight = FontWeight.Bold,
                            fontSize = 15.sp,
                            modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Hour Picker Column
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Hour", fontFamily = ChidoriHandFont, color = ChidoriCrimson, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            modifier = Modifier
                                .height(130.dp)
                                .width(75.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, Color(0xFFD0D0D0))
                        ) {
                            LazyColumn(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(hoursList) { hr ->
                                    val isSelected = hr == selectedHour12
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedHour12 = hr }
                                            .background(if (isSelected) ChidoriCoral.copy(alpha = 0.3f) else Color.Transparent)
                                            .padding(vertical = 6.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = String.format(java.util.Locale.US, "%02d", hr),
                                            color = if (isSelected) ChidoriCrimson else MaterialTheme.colorScheme.onSurface,
                                            fontFamily = ChidoriRoundedFont,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            fontSize = 18.sp
                                        )
                                    }
                                }
                            }
                        }
                    }

                    Text(":", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = ChidoriCrimson)

                    // Minute Picker Column
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("Minute", fontFamily = ChidoriHandFont, color = ChidoriCrimson, fontSize = 16.sp)
                        Spacer(modifier = Modifier.height(4.dp))
                        Surface(
                            modifier = Modifier
                                .height(130.dp)
                                .width(75.dp),
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, Color(0xFFD0D0D0))
                        ) {
                            LazyColumn(
                                horizontalAlignment = Alignment.CenterHorizontally,
                                modifier = Modifier.fillMaxSize()
                            ) {
                                items(minutesList) { min ->
                                    val isSelected = min == selectedMinute
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clickable { selectedMinute = min }
                                            .background(if (isSelected) ChidoriCoral.copy(alpha = 0.3f) else Color.Transparent)
                                            .padding(vertical = 6.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = String.format(java.util.Locale.US, "%02d", min),
                                            color = if (isSelected) ChidoriCrimson else MaterialTheme.colorScheme.onSurface,
                                            fontFamily = ChidoriRoundedFont,
                                            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
                                            fontSize = 18.sp
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))
                val previewStr = formatReminderTime(
                    hour = when {
                        isPm && selectedHour12 < 12 -> selectedHour12 + 12
                        !isPm && selectedHour12 == 12 -> 0
                        else -> selectedHour12
                    },
                    minute = selectedMinute
                )
                Text(
                    text = "Selected: $previewStr",
                    fontFamily = ChidoriHandFont,
                    color = ChidoriCrimson,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        },
        confirmButton = {
            TextButton(onClick = {
                val hour24 = when {
                    isPm && selectedHour12 < 12 -> selectedHour12 + 12
                    !isPm && selectedHour12 == 12 -> 0
                    else -> selectedHour12
                }
                onConfirm(hour24, selectedMinute)
            }) {
                Text("Save", color = ChidoriCrimson, fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text("Cancel")
            }
        }
    )
}

@Composable
private fun ProfileInfoRow(label: String, value: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 3.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = label,
            color = ChidoriCrimson,
            fontFamily = ChidoriHandFont,
            fontSize = 18.sp
        )
        Text(
            text = value,
            color = LocalChidoriColors.current.mutedText,
            fontFamily = ChidoriHandFont,
            fontSize = 18.sp
        )
    }
}

private fun simplifyEduLabel(raw: String): String = when {
    raw.contains("Primary") -> "Primary"
    raw.contains("Secondary") -> "Secondary"
    raw.contains("College") -> "College"
    raw.isBlank() -> "Student"
    else -> raw
}

private fun formatReminderTime(hour: Int, minute: Int): String {
    val amPm = if (hour >= 12) "PM" else "AM"
    val h12 = when (val h = hour % 12) {
        0 -> 12
        else -> h
    }
    val hStr = String.format(java.util.Locale.US, "%02d", h12)
    val mStr = String.format(java.util.Locale.US, "%02d", minute.coerceIn(0, 59))
    return "$hStr:$mStr $amPm"
}
